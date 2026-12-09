# Closed testing: 12 testers for 14 days

Google requires new **personal** developer accounts to run a closed test
with **at least 12 testers, opted in, for at least 14 days in a row**
before you can apply for production (the public Play Store). The 14 days
start once 12 people have actually opted in. Signing up isn't enough.

## 1. Collect testers

You need each tester's **Gmail / Google account email** (the one
signed in on their Android phone). Android only, since iPhones can't
test a Play app.

Tip: the people from the REKO survey who ticked "Ja, jag vill testa
appen" are ideal. Aim for 15–20, so that a few dropping out doesn't
push you under 12.

Fill in `testers.csv` in this folder (one email per line, no header).
Play Console accepts that file directly.

## 2. Set up the test in Play Console

1. **Test and release → Testing → Closed testing → Create track**
   (or use the default "Closed testing - Alpha" track).
2. **Testers** tab → **Create email list** → name it `eklo-testare` →
   upload `testers.csv` (or paste the emails) → save → tick the list.
3. **Feedback URL or email:** `info@eklo.se`
4. **Releases** tab → **Create new release** → upload
   `1-app-bundle/app-release.aab` → paste the release notes → **Next** →
   **Save and publish** (send for review).
5. After review (usually a few hours to 2 days), copy the **"Join on the
   web"** opt-in link from the Testers tab and send it to everyone.

## 3. Message to send testers (Swedish)

```
Hej!

Tack för att du vill testa eklo 💚

1. Öppna den här länken på din Android-telefon (med samma Google-konto som jag har lagt till):
   [OPT-IN-LÄNK]
2. Tryck "Bli testare" och sedan "Ladda ned från Google Play".
3. Installera appen och använd den gärna några gånger under de närmaste två veckorna.

Viktigt: avinstallera inte appen och lämna inte testet under de första 14 dagarna. Google kräver att minst 12 testare är med hela perioden innan appen får släppas.

Hittar du något som inte fungerar, eller har du en idé? Svara på det här mejlet eller skriv till info@eklo.se.

Tack!
/Axel
```

## 4. After 14 days

Play Console → **Dashboard → Apply for production**. Google asks a few
questions about the test (how many testers, what feedback you got, what
you changed). Answer honestly. It helps to note feedback as you get it.

## ⚠️ Before you send out the opt-in link

The app loads **https://eklo.se**. Until that domain is live, testers
only see the "Ingen anslutning" page, so get eklo.se connected first.
