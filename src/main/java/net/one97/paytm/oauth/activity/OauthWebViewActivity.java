package net.one97.paytm.oauth.activity;

import Ac.HicDZW;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.appcompat.widget.Toolbar;
import com.airbnb.lottie.LottieAnimationView;
import net.one97.paytm.oauth.utils.OAuthUtils;
import p261ig.Gyx10a;
import p261ig.VI3TfJlk;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class OauthWebViewActivity extends OAuthBaseActivity {
    public WebView fdmP9GD;
    public LottieAnimationView xINpNt2d;
    public String gmzPK = "";
    public String zYD7SXW6 = "";
    public WebViewClient vskcqLTQ = new AAnYcst();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends WebViewClient {
        public AAnYcst() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            OAuthUtils.akPTh9t(OauthWebViewActivity.this.xINpNt2d);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            OAuthUtils.wZvYQ(OauthWebViewActivity.this.xINpNt2d);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            OauthWebViewActivity.this.finish();
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        try {
            setContentView(Gyx10a.activity_oauth_web_view);
        } catch (Exception e10) {
            HicDZW.zDWsfFRp(e10);
        }
        this.fdmP9GD = (WebView) findViewById(VI3TfJlk.oauth_webview);
        this.xINpNt2d = (LottieAnimationView) findViewById(VI3TfJlk.lottie_web_loader);
        Toolbar toolbar = (Toolbar) findViewById(VI3TfJlk.toolbar);
        if (toolbar != null) {
            setSupportActionBar(toolbar);
            toolbar.setNavigationOnClickListener(new MY3jR());
        }
        if (getSupportActionBar() != null) {
            getSupportActionBar().sMxPLer(true);
        }
        if (getIntent() != null && getIntent().hasExtra("webview_url")) {
            String stringExtra = getIntent().getStringExtra("webview_url");
            this.gmzPK = stringExtra;
            if (TextUtils.isEmpty(stringExtra)) {
                finish();
            }
            String stringExtra2 = getIntent().getStringExtra("webview_title");
            this.zYD7SXW6 = stringExtra2;
            if (!TextUtils.isEmpty(stringExtra2) && getSupportActionBar() != null) {
                getSupportActionBar().f4bPf(this.zYD7SXW6);
            }
        }
        this.fdmP9GD.getSettings().setJavaScriptEnabled(true);
        this.fdmP9GD.loadUrl(this.gmzPK);
        this.fdmP9GD.setWebViewClient(this.vskcqLTQ);
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        onBackPressed();
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        OAuthUtils.akPTh9t(this.xINpNt2d);
    }
}
