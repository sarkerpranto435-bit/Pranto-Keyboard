# Pranto Keyboard (Android source project)

This is an Android Studio project for a basic Bengali-character to Banglish input-method keyboard.

## Build
1. Open this folder in Android Studio.
2. Let Gradle sync (Android Gradle Plugin 8.7.3; JDK 17; Android SDK 35).
3. Choose Build > Build APK(s).
4. Install the generated APK on your Android phone.
5. Open Pranto Keyboard, enable it in Android keyboard settings, then select it from the keyboard picker.

## Notes
- This is a starter keyboard, not a full phonetic transliteration engine. It transliterates individual Bengali characters, so word-level spellings may need improvement.
- The app has no network permission and does not send typed text anywhere.
