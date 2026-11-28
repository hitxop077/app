package com.google.androidbrowserhelper.trusted;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.Toast;
import com.paytm.network.utils.RedirectTrail;
import fc6oya3h.RFQ3AA8;
import hirp4pk.XbU7b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import net.one97.paytm.oauth.utils.Oyh.RMYshdd;
import vtiwnr1.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class WebViewFallbackActivity extends Activity {
    public static final String xINpNt2d = "WebViewFallbackActivity";
    public WebView gmzPK;
    public Uri njNibPNp;
    public int vo5p9AUA;
    public List zYD7SXW6 = new ArrayList();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends WebChromeClient {
        public int aXYSYCVY;
        public View eszJ2B0a;

        public AAnYcst() {
        }

        @Override // android.webkit.WebChromeClient
        public void onHideCustomView() {
            if (this.eszJ2B0a == null) {
                return;
            }
            WebViewFallbackActivity.this.getWindow().clearFlags(RedirectTrail.MAX_SERIALIZED_LEN);
            ((ViewGroup) this.eszJ2B0a.getParent()).removeView(this.eszJ2B0a);
            this.eszJ2B0a = null;
            WebViewFallbackActivity.this.setRequestedOrientation(this.aXYSYCVY);
        }

        @Override // android.webkit.WebChromeClient
        public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
            if (this.eszJ2B0a != null) {
                onHideCustomView();
            }
            this.eszJ2B0a = view;
            this.aXYSYCVY = WebViewFallbackActivity.this.getRequestedOrientation();
            WebViewFallbackActivity.this.getWindow().addFlags(RedirectTrail.MAX_SERIALIZED_LEN);
            WebViewFallbackActivity.this.getWindow().addContentView(this.eszJ2B0a, new FrameLayout.LayoutParams(-1, -1, 17));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends WebViewClient {
        public MY3jR() {
        }

        public final boolean aXYSYCVY(Uri uri) {
            Uri uri2 = WebViewFallbackActivity.this.njNibPNp;
            if (!"data".equals(uri.getScheme()) && !eLbhX59K(uri, uri2) && !eszJ2B0a(uri)) {
                try {
                    new N1vNRFSd.C2304N1vNRFSd().uYRSwDm(WebViewFallbackActivity.this.vo5p9AUA).eszJ2B0a().eLbhX59K(WebViewFallbackActivity.this, uri);
                    return true;
                } catch (ActivityNotFoundException unused) {
                    String unused2 = WebViewFallbackActivity.xINpNt2d;
                    String.format("ActivityNotFoundException while launching '%s'", uri);
                }
            }
            return false;
        }

        public final boolean eLbhX59K(Uri uri, Uri uri2) {
            return uri.getScheme().equalsIgnoreCase(uri2.getScheme()) && uri.getHost().equalsIgnoreCase(uri2.getHost()) && uri.getPort() == uri2.getPort();
        }

        public final boolean eszJ2B0a(Uri uri) {
            Iterator it2 = WebViewFallbackActivity.this.zYD7SXW6.iterator();
            while (it2.hasNext()) {
                if (eLbhX59K((Uri) it2.next(), uri)) {
                    return true;
                }
            }
            return false;
        }

        @Override // android.webkit.WebViewClient
        public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
            ViewGroup viewGroup = (ViewGroup) webView.getParent();
            viewGroup.removeView(webView);
            webView.destroy();
            WebViewFallbackActivity.this.gmzPK = new WebView(webView.getContext());
            WebViewFallbackActivity.this.gmzPK.setWebViewClient(this);
            WebViewFallbackActivity.qLLw0g(WebViewFallbackActivity.this.gmzPK.getSettings());
            viewGroup.addView(WebViewFallbackActivity.this.gmzPK);
            Toast.makeText(webView.getContext(), "Recovering from crash", 1).show();
            WebViewFallbackActivity.this.gmzPK.loadUrl(WebViewFallbackActivity.this.njNibPNp.toString());
            return true;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            return aXYSYCVY(Uri.parse(str));
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            return aXYSYCVY(webResourceRequest.getUrl());
        }
    }

    public static Intent oZ7qYn(Context context, Uri uri, XbU7b xbU7b) {
        Intent intent = new Intent(context, (Class<?>) WebViewFallbackActivity.class);
        intent.putExtra("com.google.browser.examples.twawebviewfallback.WebViewFallbackActivity.LAUNCH_URL", uri);
        intent.putExtra("com.google.browser.examples.twawebviewfallback.WebViewFallbackActivity.KEY_STATUS_BAR_COLOR", RFQ3AA8.eLbhX59K(context, xbU7b.aXYSYCVY));
        intent.putExtra("com.google.browser.examples.twawebviewfallback.WebViewFallbackActivity.KEY_NAVIGATION_BAR_COLOR", RFQ3AA8.eLbhX59K(context, xbU7b.zDWsfFRp));
        if (xbU7b.q1ORKN != null) {
            intent.putStringArrayListExtra("com.google.browser.examples.twawebviewfallback.WebViewFallbackActivity.KEY_EXTRA_ORIGINS", new ArrayList<>(xbU7b.q1ORKN));
        }
        return intent;
    }

    public static void qLLw0g(WebSettings webSettings) {
        webSettings.setJavaScriptEnabled(true);
        webSettings.setDomStorageEnabled(true);
        webSettings.setDatabaseEnabled(true);
        webSettings.setMediaPlaybackRequiresUserGesture(false);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (i10 != 4 || !this.gmzPK.canGoBack()) {
            return super.onKeyDown(i10, keyEvent);
        }
        this.gmzPK.goBack();
        return true;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        WebView webView = this.gmzPK;
        if (webView != null) {
            webView.onPause();
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        WebView webView = this.gmzPK;
        if (webView != null) {
            webView.onResume();
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        WebView webView = this.gmzPK;
        if (webView != null) {
            webView.saveState(bundle);
        }
    }

    public final WebChromeClient rjljd6i() {
        return new AAnYcst();
    }

    public final WebViewClient zPJpxWz() {
        return new MY3jR();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        ArrayList<String> stringArrayListExtra;
        super.onCreate(bundle);
        Uri uri = (Uri) getIntent().getParcelableExtra("com.google.browser.examples.twawebviewfallback.WebViewFallbackActivity.LAUNCH_URL");
        this.njNibPNp = uri;
        String scheme = uri.getScheme();
        String str = RMYshdd.eBUaO;
        if (str.equals(scheme)) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 <= 34 && getIntent().hasExtra("com.google.browser.examples.twawebviewfallback.WebViewFallbackActivity.KEY_NAVIGATION_BAR_COLOR")) {
                getWindow().setNavigationBarColor(getIntent().getIntExtra("com.google.browser.examples.twawebviewfallback.WebViewFallbackActivity.KEY_NAVIGATION_BAR_COLOR", 0));
            }
            if (getIntent().hasExtra("com.google.browser.examples.twawebviewfallback.WebViewFallbackActivity.KEY_STATUS_BAR_COLOR")) {
                this.vo5p9AUA = getIntent().getIntExtra("com.google.browser.examples.twawebviewfallback.WebViewFallbackActivity.KEY_STATUS_BAR_COLOR", 0);
                if (i10 <= 34) {
                    getWindow().setStatusBarColor(this.vo5p9AUA);
                }
            } else if (i10 <= 34) {
                this.vo5p9AUA = getWindow().getStatusBarColor();
            } else {
                this.vo5p9AUA = -1;
            }
            if (getIntent().hasExtra("com.google.browser.examples.twawebviewfallback.WebViewFallbackActivity.KEY_EXTRA_ORIGINS") && (stringArrayListExtra = getIntent().getStringArrayListExtra("com.google.browser.examples.twawebviewfallback.WebViewFallbackActivity.KEY_EXTRA_ORIGINS")) != null) {
                Iterator<String> it2 = stringArrayListExtra.iterator();
                while (it2.hasNext()) {
                    Uri uri2 = Uri.parse(it2.next());
                    if (str.equalsIgnoreCase(uri2.getScheme())) {
                        this.zYD7SXW6.add(uri2);
                    }
                }
            }
            WebView webView = new WebView(this);
            this.gmzPK = webView;
            webView.setWebViewClient(zPJpxWz());
            this.gmzPK.setWebChromeClient(rjljd6i());
            qLLw0g(this.gmzPK.getSettings());
            setContentView(this.gmzPK, new ViewGroup.LayoutParams(-1, -1));
            if (bundle != null) {
                this.gmzPK.restoreState(bundle);
                return;
            }
            HashMap map = new HashMap();
            map.put("Referer", "android-app://" + getPackageName() + "/");
            this.gmzPK.loadUrl(this.njNibPNp.toString(), map);
            return;
        }
        throw new IllegalArgumentException("launchUrl scheme must be 'https'");
    }
}
