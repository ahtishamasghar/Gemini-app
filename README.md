# Gemini Web

Gemini Web is a small, independent Android launcher for [Gemini](https://gemini.google.com/). It opens the website in a browser Custom Tab, using the browser's existing sign-in session and cookies. This project is not affiliated with or endorsed by Google.

## Requirements

- Android 6.0 (API 23) or newer, including Android 10.
- Chrome or another enabled browser with Custom Tabs support and an internet connection.
- To build: JDK 17, Android SDK Platform 35, and Android SDK Build Tools 35.0.0. Android Studio can install the SDK components.

## Build and install

Clone the repository, configure the Android SDK using Android Studio or `ANDROID_HOME`, then run:

```sh
./gradlew :app:assembleDebug
./gradlew :app:testDebugUnitTest :app:lintDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

On Windows, use `gradlew.bat` instead of `./gradlew`. The debug APK is signed with the standard local debug key; use your own signing configuration for a release. You can also download `gemini-web.apk` from a successful **Android debug APK** GitHub Actions run. The workflow runs on pushes to `main` and can be started manually.

## Using the app

Open Gemini Web; it launches Gemini automatically. Chrome is preferred, with other Custom Tabs browsers tried if needed. If no compatible browser is available, install or enable one and tap **Open Gemini**. Returning from the browser shows a button to reopen it.

Sign-in, website navigation, file selection, uploads, downloads, and network error pages are handled by the browser and website. Their availability depends on the browser, device, network and Google account. The app asks the browser to hide the page title and collapse its URL bar when scrolling, but browser UI and security indicators remain under the browser's control; fullscreen is not promised. If a page fails to load, use the browser's retry controls or check your connection.

## Privacy and security

The app opens only the HTTPS Gemini URL initially and does not use a WebView, API key, backend, analytics, or Android permissions. It does not receive, intercept, or store Google credentials. The selected browser manages subsequent navigation, cookies, authentication and transport security according to its own policies.

## Device verification

A physical device or Android emulator with a supported browser and Google account is needed to verify browser selection and fallback, sign-in and existing session reuse, file uploads and downloads, network error recovery, the splash screen, and appearance on Android 6 and Android 10. These behaviors also depend on the installed browser version and Google service availability.
