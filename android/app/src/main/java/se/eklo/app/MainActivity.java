package se.eklo.app;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.getcapacitor.BridgeActivity;

public class MainActivity extends BridgeActivity {

    /**
     * Finishes an in-app Google sign-in. Google blocks OAuth inside
     * WebViews, so the website (eklo-application, see its lib/app-auth.ts)
     * runs the Google round trip in the phone's browser, which then opens
     * se.eklo.app://auth?token=... (or ?error=...). This loads
     * {server.url}/api/auth/app-session with that same query inside the
     * app's WebView, so the session cookie lands in the app.
     */
    private static final String AUTH_SCHEME = "se.eklo.app";
    private static final String AUTH_HOST = "auth";

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Cold start: the app was closed when the browser opened the link.
        handleAuthLink(getIntent());
    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        // Warm start: the app was in the background (launchMode singleTask).
        handleAuthLink(intent);
    }

    private void handleAuthLink(Intent intent) {
        if (intent == null || !Intent.ACTION_VIEW.equals(intent.getAction())) return;
        Uri data = intent.getData();
        if (data == null || !AUTH_SCHEME.equals(data.getScheme()) || !AUTH_HOST.equals(data.getHost())) {
            return;
        }
        // Handle each link once -- not again if the activity is recreated.
        intent.setData(null);

        if (getBridge() == null || getBridge().getWebView() == null) return;
        String site = getBridge().getServerUrl();
        if (site == null || site.isEmpty()) return;
        if (site.endsWith("/")) site = site.substring(0, site.length() - 1);

        String query = data.getEncodedQuery();
        String url = site + "/api/auth/app-session" + (query != null ? "?" + query : "");
        getBridge().getWebView().loadUrl(url);
    }
}
