# Answers for Play Console's "App content" and "App details"

Play Console → your app → **Policy → App content** (Policy and programs →
App content). Each section below matches one card on that page. The
answers are based on what the eklo code actually does as of
9 December 2026. If the app changes (for example push notifications are
added), some answers change too. See "Update later" at the bottom.

---

## App details  (Grow → Store presence → Store settings)

| Field | Answer |
|---|---|
| App category | **Shopping** |
| Tags | Shopping, Groceries, Food & drink (pick what's offered) |
| Contact email | **info@eklo.se** |
| Phone | Leave empty |
| Website | **https://eklo.se** |
| External marketing | Allowed (default) |

---

## Privacy policy

```
https://eklo.se/privacy
```

---

## App access

Choose **"All or some functionality in my app is restricted"**, because
ordering, the account pages and the producer dashboard need a login.

Add one set of instructions:

| Field | Answer |
|---|---|
| Name | Customer test account |
| Username / email | *(create a customer account on eklo.se for Google's reviewers, e.g. `playreview@eklo.se`)* |
| Password | *(that account's password)* |
| Any other information | `Sign in with email and password (not Google). Browsing and the cart work without an account. To place an order, choose a pickup place first. The app is in Swedish.` |

> ⚠️ Create this account **on the live site (eklo.se)** before you submit,
> and don't delete it. Reviewers must be able to sign in at any time.

---

## Ads

**No, my app does not contain ads.**

---

## Content rating

Start the questionnaire, enter **info@eklo.se**, and pick the category
**"All other app types"**. (It's not a game, and it isn't social media,
news or a reference app.)

| Question | Answer | Why |
|---|---|---|
| Violence | No | |
| Fear / horror | No | |
| Sexuality / nudity | No | |
| Language (swearing) | No | |
| Controlled substances (drugs, alcohol, tobacco) | No | No product categories for alcohol or tobacco |
| Crude humour | No | |
| Gambling (real or simulated) | No | |
| Users can interact / communicate with each other | **Yes** | In-app messages to producers and public product/store reviews |
| Users can share personal information with others | **Yes** | People can write things in messages and reviews |
| Shares the user's current location with other users | No | |
| Purchases of digital goods | No | Only physical goods (food) |
| Unrestricted internet access / web browser | No | |

Expected result: roughly **PEGI 3 / Everyone**, possibly with an
"Users interact" notice.

---

## Target audience and content

| Question | Answer |
|---|---|
| Target age groups | **18 and over** (recommended, see below) |
| Could the app unintentionally appeal to children? | **No** |

Why 18+ rather than 13+: the app takes card payments and lets people set
up shops and receive money through Stripe. Choosing any group under 18
brings extra Play requirements and reviews for apps used by teenagers.
The privacy policy's "not aimed at children under 13" still holds: it's
the legal minimum, not the target audience.

---

## News apps

**No.**

---

## COVID-19 contact tracing and status apps

**My app is not a publicly available COVID-19 contact tracing or status app.**

---

## Data safety

### Overview questions

| Question | Answer |
|---|---|
| Does your app collect or share any of the required user data types? | **Yes** |
| Is all of the user data collected by your app encrypted in transit? | **Yes** (HTTPS everywhere) |
| Which ways can users request that their data is deleted? | **"Users can request that data be deleted" (in-app)** and give the URL below |
| Account deletion URL | **https://eklo.se/delete-account** |
| Do you provide a way for users to request that *some* data is deleted without deleting their account? | **Yes** (they can remove favourites, reviews, profile photo, phone number themselves) |

Account creation: **"My app allows users to create an account"** with
**username and password** and **OAuth (Sign in with Google)**.

### Data types

For each type: **Collected? / Shared? / Ephemeral? / Required or optional / Purposes**.

"Shared" in Google's sense = sent to a third party that isn't your own
service provider. Stripe, Vercel, Neon, Courier etc. are *service
providers*, so they don't count as sharing. **Producers do count**:
they receive the customer's name, contact details and order.

| Data type (Play's name) | Collected | Shared | Ephemeral | Required? | Purposes |
|---|---|---|---|---|---|
| **Personal info → Name** | Yes | **Yes** (producers) | No | Required | App functionality, Account management |
| **Personal info → Email address** | Yes | **Yes** (producers) | No | Required | App functionality, Account management, Developer communications |
| **Personal info → Phone number** | Yes | **Yes** (producers) | No | Optional | App functionality |
| **Personal info → User IDs** | Yes | No | No | Required | App functionality, Account management, Fraud prevention/security |
| **Personal info → Other info** | Yes | No | No | Optional | App functionality *(producers' business details, collected via Stripe)* |
| **Financial info → User payment info** | Yes | No | No | Required for purchases | App functionality, Fraud prevention/security *(card details go straight to Stripe)* |
| **Financial info → Purchase history** | Yes | **Yes** (producers) | No | Required | App functionality |
| **Financial info → Other financial info** | Yes | No | No | Optional | App functionality *(producers' bank account, via Stripe)* |
| **Location → Approximate location** | Yes | No | **Yes** | Required (automatic) | App functionality *(IP address used once to sort pickup places nearest-first, not stored)* |
| **Messages → Other in-app messages** | Yes | No | No | Optional | App functionality |
| **Photos and videos → Photos** | Yes | No | No | Optional | App functionality *(profile picture, producers' product photos)* |
| **App activity → App interactions** | Yes | No | No | Required (automatic) | Analytics *(anonymous page-view statistics)* |
| **App activity → Other user-generated content** | Yes | No | No | Optional | App functionality *(product and store reviews)* |

**Not collected:** precise location, contacts, calendar, files and docs,
audio, health and fitness, web browsing history, installed apps, app
info and performance (crash logs, diagnostics), device or other IDs.

---

## Government apps

**No.**

## Financial features

**My app doesn't provide any financial features.** (Paying for physical
goods through Stripe isn't a "financial feature" in Play's sense.)

## Health apps

**My app does not have any health features.**

---

## Update later

| When this happens | Update this |
|---|---|
| Push notifications are added (Firebase) | Data safety: add **Device or other IDs** (collected, not shared, App functionality). Privacy policy: add Firebase/Google as a provider. |
| Sign in with Apple is added (iOS) | Data safety: add it to the account-creation methods. Privacy policy: add Apple. |
| Crash reporting or analytics SDKs are added | Data safety: **App info and performance**. |
