package com.mhimabeats.app

import android.app.Activity
import android.app.usage.UsageStatsManager
import android.content.Context
import android.content.Intent
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity(), SensorEventListener {
    private lateinit var root: LinearLayout
    private lateinit var studyLabel: TextView
    private lateinit var stepsLabel: TextView
    private var studying = false
    private var studyStart = 0L
    private var studyMillis = 0L
    private var steps = 0
    private var stepSensor: Sensor? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = getSharedPreferences("mhima", MODE_PRIVATE)
        studyMillis = prefs.getLong("study_ms", 0L)
        root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(32, 36, 32, 24)
            gravity = Gravity.CENTER_HORIZONTAL
        }
        setContentView(root)
        text("💗 Mhima Beats", 30)
        text("Two Phones, One Special Connection", 16)
        text("Pairing & sharing require both people’s permission.", 14)
        button("Pair with friend / partner") {
            dialog("Pairing setup", "This starter includes the pairing screen flow placeholder. To enable live cross-phone pairing, connect your own Firebase project and add its configuration.")
        }
        button("Enable app usage access") {
            startActivity(Intent(Settings.ACTION_USAGE_ACCESS_SETTINGS))
        }
        button("Show today's screen time") { showUsage() }
        studyLabel = text("Study: not started", 18)
        button("Start / Stop study") {
            if (!studying) { studying = true; studyStart = System.currentTimeMillis(); studyLabel.text = "Study running ⏱️" }
            else {
                studying = false; studyMillis += System.currentTimeMillis() - studyStart
                prefs.edit().putLong("study_ms", studyMillis).apply()
                studyLabel.text = "Today's study: ${format(studyMillis)}"
            }
        }
        button("Reset today's study time") {
            studyMillis = 0L; prefs.edit().putLong("study_ms", 0L).apply()
            studyLabel.text = "Study: 0 min"
        }
        stepsLabel = text("Steps: sensor checking…", 18)
        setupSteps()
        button("Tic Tac Toe (local two-player)") { startActivity(Intent(this, TicTacToeActivity::class.java)) }
        button("Privacy / disconnect") {
            dialog("Privacy controls", "No activity is shared with another phone in this starter. Live sharing only starts after pairing and mutual consent are implemented with your backend. You can revoke Android usage access in Settings.")
        }
        text("No ads • Pink & purple • Consent-first privacy", 13)
    }

    private fun text(s: String, size: Int): TextView = TextView(this).also {
        it.text = s; it.textSize = size.toFloat(); it.setPadding(0, 12, 0, 12); root.addView(it)
    }
    private fun button(s: String, action: () -> Unit) = Button(this).also {
        it.text = s; it.setOnClickListener { action() }; root.addView(it)
    }
    private fun dialog(title: String, msg: String) = androidx.appcompat.app.AlertDialog.Builder(this)
        .setTitle(title).setMessage(msg).setPositiveButton("OK", null).show()
    private fun format(ms: Long): String {
        val mins = ms / 60000
        return "${mins / 60} hr ${mins % 60} min"
    }
    private fun showUsage() {
        val usm = getSystemService(Context.USAGE_STATS_SERVICE) as UsageStatsManager
        val end = System.currentTimeMillis()
        val start = end - 24 * 60 * 60 * 1000
        val stats = usm.queryUsageStats(UsageStatsManager.INTERVAL_DAILY, start, end)
        val total = stats?.sumOf { it.totalTimeInForeground } ?: 0L
        dialog("Today's phone use", "Usage access must be enabled in Android Settings. Estimated total foreground app time: ${format(total)}.")
    }
    private fun setupSteps() {
        val sm = getSystemService(Context.SENSOR_SERVICE) as SensorManager
        stepSensor = sm.getDefaultSensor(Sensor.TYPE_STEP_COUNTER)
        if (stepSensor == null) stepsLabel.text = "Steps: phone step sensor unavailable"
        else { sm.registerListener(this, stepSensor, SensorManager.SENSOR_DELAY_NORMAL); stepsLabel.text = "Steps sensor ready (daily baseline resets need implementation)" }
    }
    override fun onSensorChanged(event: SensorEvent?) {
        if (event?.sensor?.type == Sensor.TYPE_STEP_COUNTER) {
            steps = event.values[0].toInt()
            stepsLabel.text = "Steps since sensor reboot: $steps"
        }
    }
    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
    override fun onDestroy() { super.onDestroy(); (getSystemService(Context.SENSOR_SERVICE) as SensorManager).unregisterListener(this) }
}
