# Implementation Plan - Custom Update Notification Dialog

The user wants a custom "New version available" notification dialog that matches a specific design (large icon, clear title/description, and an action button). I will implement this as a Compose-based modal that triggers when an update is detected by the `AppUpdateManager`.

## User Review Required

> [!NOTE]
> This dialog will act as a custom "bridge" to the official Google Play update flow. When the user clicks the action button, the app will then trigger the standard Play Store update process.

## Proposed Changes

### UI Components

#### [NEW] [UpdateDialog.kt](file:///G:/app/d/app/src/main/java/com/example/myapplication/UpdateDialog.kt)
- Create a `UpdateDialog` composable with:
    - App icon at the top.
    - Title: "Update your application to the latest version".
    - Description: "A new version of our app is available in the Play Store. Please update now to get all the latest features."
    - Primary button: "UPDATE NOW".
    - Close button in the top right.

### Core Logic

#### [MODIFY] [MainActivity.kt](file:///G:/app/d/app/src/main/java/com/example/myapplication/MainActivity.kt)
- Add a `mutableStateOf` to track whether the custom update dialog should be shown.
- Update `checkForUpdate()` to set this state to `true` instead of immediately calling `startUpdateFlowForResult`.
- Pass a callback to the `AppNavGraph` or handle it directly in `setContent` to show the dialog.

## Verification Plan

### Automated Tests
- Run `gradle_build("app:assembleDebug")` to ensure compilation.

### Manual Verification
- Since I cannot easily simulate `UPDATE_AVAILABLE` on the local device without a real Play Store version, I will verify the dialog's UI by temporarily forcing its state to `true` in a preview or during app launch.
