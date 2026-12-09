import type { CapacitorConfig } from "@capacitor/cli";

// eklo-mobile is deliberately a thin native shell, not a second copy of the
// app: server.url points the WebView straight at the live production site
// (the eklo-application code everyone already uses in a browser), so there
// is exactly one place the real UI/logic lives. webDir still needs to exist
// (Capacitor's native templates expect it even in remote-url mode) -- it
// holds only the offline/error page (errorPath), never the real app.
const config: CapacitorConfig = {
  // Permanent once uploaded to Google Play / App Store -- never change it.
  appId: "se.eklo.app",
  appName: "eklo",
  webDir: "www",

  // Lets the website tell it's running inside the app (e.g. to send Google
  // sign-in out to the system browser, since Google blocks OAuth inside
  // embedded WebViews). Check for "ekloApp/" in navigator.userAgent or the
  // User-Agent request header.
  appendUserAgent: "ekloApp/1.0",

  server: {
    // www.eklo.se is the canonical host (eklo.se redirects to it).
    url: "https://www.eklo.se",
    cleartext: false,
    androidScheme: "https",
    // Navigation to any host other than server.url's opens in the external
    // browser. www.eklo.se is listed so a Vercel redirect between the apex
    // and www domains stays inside the app instead of bouncing out.
    allowNavigation: ["eklo.se", "www.eklo.se"],
    // Shown when the site can't load (offline, DNS failure, ...).
    errorPath: "index.html",
  },

  plugins: {
    SplashScreen: {
      launchShowDuration: 0,
    },
    // Show push notifications even while the app is open. Registration and
    // tap handling live in the website (eklo-application's
    // AppPushRegistration), which reaches this plugin through the bridge.
    PushNotifications: {
      presentationOptions: ["badge", "sound", "alert"],
    },
  },
};

export default config;
