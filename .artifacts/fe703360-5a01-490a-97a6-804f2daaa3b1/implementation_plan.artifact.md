# Implementation Plan - App Onboarding Flow

The goal is to add an onboarding sequence that appears when the app starts. The flow will consist of a "How to Play" instruction screen, followed by a preview of the "Animals" game screen, and finally landing on the "Home" screen.

## User Review Required

> [!NOTE]
> I will implement two new screens:
> 1.  **HowToPlayScreen**: Matches the first image provided (tutorial steps).
> 2.  **OnboardingPreviewScreen**: Matches the second image provided (Lion game preview).
> The app will start with the tutorial, move to the preview, and then to the home screen.

## Proposed Changes

### [Component] Onboarding Screens

#### [NEW] [OnboardingScreens.kt](file:///G:/app/d/app/src/main/java/com/example/myapplication/OnboardingScreens.kt)
- **`HowToPlayScreen`**:
    - Display "HOW TO PLAY" title.
    - List 4 interactive steps with icons.
    - Display the Lion character.
    - Add a "Tips" section.
    - Add a "GOT IT!" button to navigate forward.
- **`OnboardingPreviewScreen`**:
    - Replicate the "Animals" game view with a wooden title board.
    - Show the Lion card with "Sound" and "Spelling" buttons.
    - Add a "Next" or "Home" interaction to finish onboarding.

### [Component] Navigation

#### [MODIFY] [NavGraph.kt](file:///G:/app/d/app/src/main/java/com/example/myapplication/NavGraph.kt)
- Change `startDestination` from `"home"` to `"onboarding_how_to_play"`.
- Add routes for `"onboarding_how_to_play"` and `"onboarding_preview"`.
- Chain the navigation: `OnboardingHowToPlay` -> `OnboardingPreview` -> `Home`.

## Verification Plan

### Automated Tests
- Run `./gradlew :app:assembleDebug` to ensure compilation.

### Manual Verification
- Launch the app in the emulator.
- Verify the "How to Play" screen appears first.
- Click "GOT IT!" and verify it moves to the Lion preview.
- Move from the preview to the Home screen and ensure all categories are still functional.
