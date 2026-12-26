# Commands View Runner

**Commands View Runner** is a blue-themed Android workspace for organizing and tracking project workflows in one place.

## Features
- Workflow panels for Extract, Clone, Install, Scripts and App Changes
- Testing and Updates & Releases tracking
- Quick progress notes
- Refreshed navy / electric-blue / cyan interface
- Custom terminal-and-play launcher icon
- Local-only tracking: notes are currently kept in app memory and are not synced to a server

## Android builds with Codemagic

The repository includes two Codemagic workflows in `codemagic.yaml`:

- `android-debug` creates a debug APK for device testing.
- `android-playstore` creates a signed Android App Bundle (AAB) for Google Play.

### Google Play signing setup

Before running `android-playstore`, add an Android keystore in Codemagic under **Team settings → codemagic.yaml settings → Code signing identities → Android keystores**. Set its reference name to exactly:

`commands-view-runner-upload-key`

The keystore reference must match the value in `codemagic.yaml`. Keep a secure backup of the keystore and its passwords; do not commit them to this public repository. All future updates to the same Play app must use the same upload key unless you complete Google's key-reset process.

Then open the app in Codemagic, select the `android-playstore` workflow on branch `main`, and start the build. Download the `.aab` from build artifacts after the workflow succeeds.

## App identity

- Package: `app.brijazg.commandsviewrunner`
- Version: `0.1.0` (version code 2)
- Minimum Android: 6.0 (API 23)
- Target Android: API 35

## Safety and scope

This version is a project tracking dashboard. It does not execute arbitrary shell commands, run scripts on the device, or modify other applications.

**Copyright:** © 2026 brijazg-apps. All rights reserved.
