# Commands View Runner

**Commands View Runner** is an Android dashboard for organizing and tracking project workflows in one place.

## Features
- Workflow panels for Extract, Clone, Install, Scripts and App Changes
- Testing and Updates & Releases tracking
- Quick progress notes
- Blue/dark interface
- Local-only tracking: notes are currently kept in app memory and are not synced to a server

## Android debug APK with Codemagic
A Codemagic pipeline is configured in `codemagic.yaml`.

1. Open [Codemagic](https://codemagic.io/apps) and sign in.
2. Add the GitHub repository `brijazg/commands-view-runner`.
3. Select the `android-debug` workflow.
4. Start a build and download the APK from the build artifacts when it succeeds.

GitHub Actions is not the active build route because the connected GitHub account currently reports a billing lock that prevents jobs from starting.

The APK is a **debug/test build**, not a signed Google Play release. A separate release-signing setup and store checks are required before Play Store publication.

## Safety and scope
This version is a project tracking dashboard. It does not execute arbitrary shell commands, run scripts on the device, or modify other applications.

**Version:** 0.0.1

**Copyright:** © 2026 brijazg-apps
