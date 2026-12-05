# MISHJA OS Lite 0.6 — Android Studio project

This is a native Android starter app project using Kotlin and Jetpack Compose.
It has a hacker-inspired black/crimson interface, with a forest-green Wilderness
screen and green PICKLE JAR toolkit styling.

## Build an APK
1. Install Android Studio on a computer.
2. Open this project folder (`MISHJA_OS_Lite_06`) in Android Studio.
3. Allow Gradle sync to complete and install the Android SDK platform 35 if prompted.
4. Choose Build > Build Bundle(s) / APK(s) > Build APK(s).
5. Android Studio will show the generated APK location.

For a debug APK, the usual output path is:
`app/build/outputs/apk/debug/app-debug.apk`

## Important limitations
This is a native app prototype, not a custom ROM. The phone, camera, SMS, file
manager, hardware toggles, live system stats, Bluetooth/NFC/IR functions and AI
are simulated or represented by safe UI previews. Browser and Maps open external
web pages. The Wilderness screen is a curated offline guide, not an offline
language model. Do not rely on this prototype for emergency decisions.

## Device
The project targets Android 8.0+ (API 26+) and uses compile/target SDK 35.
It is suitable as a starting point for testing on a Samsung S24. It does not
replace One UI or install a ROM.
