# Implementation Plan - Fix App Update Logic

The user reports that the "Update your application" dialog shows up when no update is available (False Positive) and fails to show up when an update is available (False Negative). This indicates that the current logic in `MainActivity` relies too heavily on `UpdateAvailability.UPDATE_AVAILABLE` without verifying the version code or handling potential task failures.

## Proposed Changes

### [Component: Build Configuration]

#### [MODIFY] [app/build.gradle.kts](file:///G:/app/d/app/build.gradle.kts)
- Enable `buildConfig = true` in `buildFeatures` to allow accessing `BuildConfig.VERSION_CODE` in the code. This is necessary for manual version comparison.

### [Component: Main Activity]

#### [MODIFY] [MainActivity.kt](file:///G:/app/d/app/src/main/java/com/example/myapplication/MainActivity.kt)
- **Enhanced `checkForUpdate`**:
    - Add `addOnFailureListener` to log errors if the Play Store update task fails.
    - Explicitly compare `appUpdateInfo.availableVersionCode()` with `BuildConfig.VERSION_CODE`.
    - Check if at least one update type (IMMEDIATE or FLEXIBLE) is allowed before showing the dialog.
    - Add `Log` statements to help diagnose the state returned by Google Play Services.
- **Improved `onResume`**:
    - Ensure it handles all relevant update states (downloaded, in progress) correctly.

## Verification Plan

### Automated Tests
- Run existing `AppUpdateTest.kt` to ensure standard flows still work.
- Add a new test case to `AppUpdateTest.kt` that simulates a version code match (no update) and verifies that the dialog would not be shown.

### Manual Verification
- The user will need to test this in an environment connected to Google Play Services (e.g., an internal testing track).
- Verify via Logcat that `checkForUpdate` correctly identifies the current and available version codes.
- Ensure the dialog only appears when `availableVersionCode > currentVersionCode`.
