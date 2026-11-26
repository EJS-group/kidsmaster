# Fix Spelling Sound Playback

The spelling functionality is currently failing for Birds, Fruits, and Vegetables because it incorrectly assumes every category follows the `name.mp3` -> `name1.mp3` naming convention for word pronunciations.

## Proposed Changes

### [MODIFY] [SoundUtils.kt](file:///G:/app/d/app/src/main/java/com/example/myapplication/SoundUtils.kt)
- Update `playSpelling` to use a more robust way of finding the word pronunciation sound file.
- Add logic to handle different naming conventions per category:
    - **Animals**: Use `name1.mp3` (where `name.mp3` is the animal sound).
    - **Birds**: Use `name.mp3` (where `name1.mp3` is the bird sound).
    - **Fruits/Vegetables/Shapes**: Use the `soundPath` directly as it already points to the word pronunciation.
- Support both `.mp3` and `.wav` extensions.
- Add a check to verify if the file exists before attempting to play it.

### [MODIFY] [OnboardingScreens.kt](file:///G:/app/d/app/src/main/java/com/example/myapplication/OnboardingScreens.kt)
- Update the `previewItems` list to ensure all items have correct paths and that the UI correctly reflects the data.
- Fix the next/previous navigation which was reported as not working in previous steps (already partially addressed but will verify).

## Verification Plan

### Manual Verification
- Deploy to emulator.
- Go to the Onboarding Preview screen.
- Test "SOUND" and "SPELLING" for Animals (Lion).
- Navigate to "BIRDS" and test "SOUND" and "SPELLING" for Parrot.
- Navigate to "FRUITS" and test "SOUND" and "SPELLING" for Apple.
- Navigate to "VEGETABLES" and test "SOUND" and "SPELLING" for Carrot.
- Verify that the word pronunciation plays correctly after the letters are spelled out.
