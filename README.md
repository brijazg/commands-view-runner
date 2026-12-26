# Commands View Runner

**Commands View Runner** is an Android dashboard for organizing and tracking project workflows in one place.

## Features
- Workflow panels for Extract, Clone, Install, Scripts and App Changes
- Testing and Updates & Releases tracking
- Quick progress notes
- Blue/dark interface
- Local-only tracking: notes are currently kept in app memory and are not synced to a server

## Build a free Android debug APK
The GitHub Actions workflow builds the debug APK on every push to `main`, and can also be started manually.

1. Open [GitHub Actions](https://github.com/brijazg/commands-view-runner/actions).
2. Select **Android debug APK**.
3. Open the latest successful run.
4. Download the `commands-view-runner-debug-apk` artifact.

The APK is a **debug/test build**, not a signed Google Play release. A separate release-signing setup and store checks are required before Play Store publication.

## Safety and scope
This version is a project tracking dashboard. It does not execute arbitrary shell commands, run scripts on the device, or modify other applications.

**Version:** 0.0.1

**Copyright:** © 2026 brijazg-apps
