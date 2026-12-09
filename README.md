# eklo-mobile

A thin native shell around the live site (`https://eklo.se`), built with
[Capacitor](https://capacitorjs.com/) 8. This is **not** a second copy of
the app -- `capacitor.config.ts`'s `server.url` points the WebView straight
at the live site, so `eklo-application` stays the one place the real
UI/logic/backend lives. The `android/` and `ios/` folders are just the
native wrapper (app icon, splash screen, push notifications, status bar)
that lets that same site be listed on Google Play and the App Store.

**App ID: `se.eklo.app`** -- permanent once uploaded to either store.
Never change it after the first upload.

## How it behaves

- Loads `https://eklo.se`. Links to `eklo.se` / `www.eklo.se` stay in the
  app; any other host opens in the external browser.
- If the site can't load (no internet), it shows `www/index.html`
  (`server.errorPath`), a small "Ingen anslutning" page with a retry button.
- Appends `ekloApp/1.0` to the WebView's user agent, so the website can
  detect it's running inside the app (needed for Google sign-in, which
  Google blocks inside embedded WebViews).

## Icons and splash

Sources live in `assets/` (generated from `eklo-application`'s
`public/eklo-logo.png`, a 512px image, so slightly soft at the largest
sizes -- swap in a 1024px+ original when one exists). Regenerate every
size with:

```
npx capacitor-assets generate --android --iconBackgroundColor "#1fb173" --iconBackgroundColorDark "#1fb173" --splashBackgroundColor "#1fb173" --splashBackgroundColorDark "#1fb173"
```

`store/play/` holds everything for the Google Play listing (texts, graphics, Data safety answers, closed-test guide) -- start with `store/play/START HÄR.md`. The built `.aab` itself is not committed.

## Status

- [x] Capacitor core + config, pointing at `https://www.eklo.se`
- [x] Android native project (`android/`), targets API 36
- [x] iOS native project (`ios/`): bundle ID se.eklo.app, icons, `se.eklo.app://` URL scheme -- not built yet (needs Apple account + cloud Mac build)
- [x] App icon + splash screen
- [x] Android build tooling on this machine (JDK 21 + Android SDK 36)
- [x] Upload keystore + signed release build (`.aab`) -- `cd android; .\gradlew.bat bundleRelease`
- [ ] Google Play: closed test with 12+ testers for 14 days (required for
      new personal developer accounts before production)
- [ ] Play listing: screenshots, feature graphic, description, Data
      safety form, content rating
- [x] Push notifications on Android: Firebase project eklo-d0a61 (`android/app/google-services.json`, gitignored), sent via Courier. Registration/tap handling live in the web app (`AppPushRegistration`).
- [x] Google sign-in via system browser + `se.eklo.app://auth` link back into the app
- [ ] iOS: Apple Developer account, cloud macOS build (e.g. Codemagic)

## Commands

```
npm run sync          # re-copy config/plugins into android/ and ios/ after a config change
npm run open:android  # open the Android project in Android Studio
npm run open:ios      # open the iOS project in Xcode (macOS only)
```

## Why a separate repo

It has its own build/release lifecycle (store review cycles, native
signing, its own version numbers) that has nothing to do with the web
app's `sandbox`/`main` branches, and nothing here touches the web app's
code or database.

## iOS: still to do (needs the Apple Developer account)

- Handle `se.eklo.app://auth` in `AppDelegate.swift` the same way
  Android's `MainActivity` does (load `/api/auth/app-session?...`).
- Sign in with Apple -- required by App Store rules because the app
  offers Google sign-in (needs an Apple Services ID + web-side flow).
- Push notifications: enable the Push capability, upload an APNs key to
  Firebase.
- Cloud macOS build + signing (e.g. Codemagic with an App Store Connect
  API key), App Store Connect listing, iPhone screenshots.
