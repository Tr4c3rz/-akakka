# Quest 2D Example

A tiny native Android app intended to run as a 2D panel/window on Meta Quest.
It has a counter, a reset button, and does not need an account or internet access.

## Build an APK with Android Studio
1. Install Android Studio and the Android SDK Platform 35.
2. Open this folder as an existing project.
3. Let Gradle sync, then choose **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
4. The APK will be at `app/build/outputs/apk/debug/app-debug.apk`.

## Build with GitHub Actions
1. Create a GitHub repository and upload the contents of this folder.
2. Open the repository's **Actions** tab.
3. Run **Build Quest APK** (or push to the `main` branch).
4. Download the `Quest2DExample-debug-apk` artifact from the completed workflow.

## Install on Quest
Enable Developer Mode, connect the headset to a computer with USB, allow USB debugging in the headset, then install the APK using SideQuest or Android Debug Bridge (`adb install app-debug.apk`). It should appear in the headset's app library under unknown sources. Quest firmware and sideloading settings can affect availability.
