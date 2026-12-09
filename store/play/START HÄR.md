# eklo på Google Play: start here

Everything needed to put eklo on Google Play, in the order Play Console
asks for it. Each step says which file in this folder to use.

| Folder | What's in it |
|---|---|
| `1-app-bundle/` | `app-release.aab` (the app itself) + release notes |
| `2-store-listing/` | App name, short and full description (Swedish + English) |
| `3-graphics/` | App icon, feature graphic, phone screenshots |
| `4-app-content/` | Answers for every "App content" form (Data safety, content rating …) |
| `5-closed-testing/` | How to run the 12-tester / 14-day test, message to testers |

---

## Before you start: check these off

- [x] **eklo.se is live** (it redirects to www.eklo.se, which the app
      loads directly).
- [ ] **`sandbox` is merged into `main`**, so production (www.eklo.se)
      gets the privacy page, the delete-account page, the account
      deletion fix and in-app Google sign-in. Until then they only exist
      on the demo site.
- [ ] **https://eklo.se/privacy** and **https://eklo.se/delete-account**
      open in a browser (after the merge above).
- [ ] **Google sign-in:** in Google Cloud Console → APIs & Services →
      Credentials → your OAuth client, add
      `https://www.eklo.se/api/auth/google/callback` as an authorized
      redirect URI (with **www**, the host the site actually runs on).
- [ ] **Reviewer account:** create a customer account on eklo.se for
      Google's reviewers (see `4-app-content/app-content-answers.md` → App access).
- [ ] **The upload key is backed up.** `C:\Users\axelh\eklo-signing\`
      (both files) in a password manager or private cloud drive. It is
      deliberately **not** in this folder.
- [ ] **Vercel: the demo→live link.** `PEER_ENV_URL` must be
      `https://www.eklo.se` in whichever environment serves
      eklo-demo.vercel.app, then redeploy *that* deployment. Check: sign
      in on the demo site, open the account menu, and hover "Gå till live".

---

## Step by step in Play Console

### 1. Create the app
**Home → Create app**
- App name: `eklo – lokal mat`
- Default language: **Swedish – sv-SE**
- App or game: **App**
- Free or paid: **Free**
- Tick the declarations → **Create app**

### 2. App content
**Policy → App content.** Go through every card using
`4-app-content/app-content-answers.md`: privacy policy, app access, ads,
content rating, target audience, news, COVID-19, Data safety, government
apps, financial features, health.

### 3. Store settings
**Grow → Store presence → Store settings**: category **Shopping**,
email **info@eklo.se**, website **https://eklo.se**
(also in `app-content-answers.md` → App details).

### 4. Store listing
**Grow → Store presence → Main store listing**
- Texts: copy from `2-store-listing/store-listing-sv.md`
- App icon: `3-graphics/icon-512.png`
- Feature graphic: `3-graphics/feature-graphic-1024x500.png`
- Phone screenshots: everything in `3-graphics/screenshots/`, in number order
- Optional English version: `2-store-listing/store-listing-en.md`

### 5. Closed test
Follow `5-closed-testing/closed-testing.md`. When you create the first
release:
- Upload `1-app-bundle/app-release.aab`
- When asked about **app signing**, choose **"Let Google manage and
  protect your app signing key"** (the default, recommended)
- Release notes: from `1-app-bundle/release-notes.md`

### 6. After 14 days with 12+ testers
**Dashboard → Apply for production.**

---

## Good to know

- **The screenshots are placeholders.** They were taken from the demo
  site with its sample producers. Once eklo.se has real producers, ask
  Claude to retake them from the live site.
- **New version later?** Raise `versionCode` in
  `eklo-mobile/android/app/build.gradle`, rebuild, upload the new `.aab`.
  Every upload needs a higher number than the last.
- **Lost upload key?** Play Console → Test and release → App integrity
  → request an upload key reset. That's why the backup matters.
- The source of everything here (except the `.aab`) lives in the
  `eklo-mobile` repo under `store/play/`.
