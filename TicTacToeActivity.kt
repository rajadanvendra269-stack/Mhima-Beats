package com.mhimabeats.app

import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.GridLayout
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class TicTacToeActivity : AppCompatActivity() {
    private val board = Array(9) { "" }
    private var turn = "X"
    private lateinit var status: TextView
    private lateinit var cells: Array<Button>
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val layout = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; gravity = Gravity.CENTER; setPadding(24,24,24,24) }
        status = TextView(this).apply { text = "Tic Tac Toe • X's turn"; textSize = 22f }
        layout.addView(status)
        val grid = GridLayout(this).apply { columnCount = 3 }
        cells = Array(9) { i -> Button(this).apply {
            text = ""; textSize = 28f
            setOnClickListener { if (board[i].isEmpty() && winner() == null) {
                board[i] = turn; text = turn
                val w = winner()
                if (w != null) status.text = if (w == "Draw") "Draw! Restart to play again" else "$w wins!"
                else { turn = if (turn == "X") "O" else "X"; status.text = "$turn's turn" }
            } }
            grid.addView(this, GridLayout.LayoutParams().apply { width = 100; height = 100 })
        } }
        layout.addView(grid)
        layout.addView(Button(this).apply { text = "Restart"; setOnClickListener { board.fill(""); cells.forEach { it.text = "" }; turn = "X"; status.text = "Tic Tac Toe • X's turn" } })
        setContentView(layout)
    }
    private fun winner(): String? {
        val lines = listOf(listOf(0,1,2),listOf(3,4,5),listOf(6,7,8),listOf(0,3,6),listOf(1,4,7),listOf(2,5,8),listOf(0,4,8),listOf(2,4,6))
        lines.forEach { if (board[it[0]].isNotEmpty() && board[it[0]] == board[it[1]] && board[it[1]] == board[it[2]]) return board[it[0]] }
        return if (board.all { it.isNotEmpty() }) "Draw" else null
    }
}
