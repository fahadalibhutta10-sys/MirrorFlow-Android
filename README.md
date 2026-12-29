# MirrorFlow

Neon-dark Android starter for Google Cast device discovery and session connection.

## Build the APK
1. Open the repository's **Actions** tab.
2. Select **Build MirrorFlow APK**.
3. Choose **Run workflow** (or push a commit to `main`).
4. Open the completed run and download the `MirrorFlow-debug-apk` artifact.
5. Extract the artifact ZIP and install `app-debug.apk` on your Android phone.

## Requirements
- Android 6.0+ (API 23)
- Google Play services on the phone
- Phone and Google Cast receiver on the same Wi-Fi

## Current functionality and limitations
This initial build provides the neon-dark MirrorFlow dashboard and Google Cast SDK discovery/session connection using the Default Media Receiver.

It is **not yet a complete phone-screen mirroring or media-player implementation**. Chromecast support does not universally expose third-party full-phone screen mirroring or internal phone audio. Those features require additional compatible transport/receiver support and device testing. Do not treat this starter build as full mirroring.

## App details
- App name: MirrorFlow
- Application ID: `com.zahid.mirrorflow`
- Minimum Android: 6.0
- Credit: Made by Zahid
