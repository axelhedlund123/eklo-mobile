# Release notes: version 1.0 (versionCode 1)

Paste into the **"Release notes"** box when you create the release.
Play wants them wrapped in language tags, exactly like this:

```
<sv-SE>
Första versionen av eklo! Hitta en hämtplats nära dig, handla direkt från lokala producenter, betala i appen och hämta vid nästa utlämning.
</sv-SE>
<en-US>
The first version of eklo! Find a pickup place near you, buy straight from local producers, pay in the app and pick up at the next pickup.
</en-US>
```

**Release name:** `1.0 (1)` (Play fills this in from the bundle. Keep it.)

## The file

`app-release.aab` in this folder, built 9 December 2026 (loads https://www.eklo.se):

| | |
|---|---|
| App ID | `se.eklo.app` |
| Version | 1.0 (versionCode 1) |
| Target API | 36 (Android 16) |
| Min API | 24 (Android 7.0) |
| Signed with | the upload key (`C:\Users\axelh\eklo-signing\eklo-upload.jks`) |

Every new upload needs a **higher versionCode** (2, 3, ...). Change
`versionCode` and `versionName` in `eklo-mobile/android/app/build.gradle`
and rebuild with `cd android; .\gradlew.bat bundleRelease`.
