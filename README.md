# Mhima Beats 💗
Consent-first Android companion app starter with a pink/purple theme.

## Included now
- Native Android project and GitHub Actions debug APK workflow
- Study timer saved locally
- Android Usage Access settings shortcut and daily usage summary
- Android step-counter sensor check/reading (device sensor dependent)
- Local two-player Tic Tac Toe
- Privacy notice and no-ad UI

## Important status
This is a coded starter project, **not a fully connected production app yet**. Pairing code/QR, account authentication, remote sync, shared partner dashboard, quiz game, robust daily step baseline, and complete consent/revocation backend still need implementation and testing. Live cross-phone sharing is not enabled in this version.

## Build
Push the project to GitHub. Open Actions, run “Build Mhima Beats APK” or wait for a push build. Download the `Mhima-Beats-debug-apk` artifact from the successful workflow run.

## Permissions & privacy
Usage stats require the user to manually grant Usage Access in Android Settings. Step counting depends on the phone having a step-counter sensor and permission rules for that Android version. Never share personal activity until both paired users explicitly opt in.
