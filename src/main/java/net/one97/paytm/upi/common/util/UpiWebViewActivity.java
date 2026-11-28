package net.one97.paytm.upi.common.util;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.google.android.material.appbar.AppBarLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.activity.PaytmActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\b\u0007*\u0001\u0012\u0018\u0000 \u00162\u00020\u0001:\u0001\u0017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\u0003R\u0018\u0010\r\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, d2 = {"Lnet/one97/paytm/upi/common/util/UpiWebViewActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "Landroid/webkit/WebView;", "njNibPNp", "Landroid/webkit/WebView;", "mWebView", "", "vo5p9AUA", "Ljava/lang/String;", "mUrl", "net/one97/paytm/upi/common/util/UpiWebViewActivity$AAnYcst", "gmzPK", "Lnet/one97/paytm/upi/common/util/UpiWebViewActivity$AAnYcst;", "mWebViewClient", "zYD7SXW6", "MY3jR", "paytmupi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiWebViewActivity extends PaytmActivity {

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final AAnYcst mWebViewClient = new AAnYcst();

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public WebView mWebView;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public String mUrl;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends WebViewClient {
        public AAnYcst() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(url, "url");
            View viewFindViewById = UpiWebViewActivity.this.findViewById(net.one97.paytm.upi.Bv3FS.webview_load_indicator);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.ProgressBar");
            ((ProgressBar) viewFindViewById).setVisibility(8);
            super.onPageFinished(view, url);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView view, String str, Bitmap bitmap) {
            Intrinsics.checkNotNullParameter(view, "view");
            View viewFindViewById = UpiWebViewActivity.this.findViewById(net.one97.paytm.upi.Bv3FS.webview_load_indicator);
            Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.ProgressBar");
            ((ProgressBar) viewFindViewById).setVisibility(0);
            super.onPageStarted(view, str, bitmap);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView view, int i10, String description, String failingUrl) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(failingUrl, "failingUrl");
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.upi.common.util.UpiWebViewActivity$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void aXYSYCVY(Companion companion, Activity activity, String str, Boolean bool, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                bool = Boolean.FALSE;
            }
            companion.eszJ2B0a(activity, str, bool);
        }

        public final void eszJ2B0a(Activity activity, String url, Boolean bool) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(url, "url");
            Intent intent = new Intent(activity, (Class<?>) UpiWebViewActivity.class);
            intent.putExtra("url", url);
            intent.putExtra("show_toolbar", bool);
            activity.startActivity(intent);
        }

        public Companion() {
        }
    }

    public static final void kbvYIwF(UpiWebViewActivity upiWebViewActivity, View view) {
        upiWebViewActivity.onBackPressed();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        WebView webView = this.mWebView;
        Intrinsics.checkNotNull(webView);
        if (!webView.canGoBack()) {
            finish();
            return;
        }
        WebView webView2 = this.mWebView;
        Intrinsics.checkNotNull(webView2);
        webView2.goBack();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        String stringExtra;
        WebSettings settings;
        WebSettings settings2;
        super.onCreate(savedInstanceState);
        setContentView(net.one97.paytm.upi.SFMiYa.activity_upi_web_view);
        boolean booleanExtra = getIntent().getBooleanExtra("show_toolbar", false);
        AppBarLayout appBarLayout = (AppBarLayout) findViewById(net.one97.paytm.upi.Bv3FS.appBarLayout);
        ImageView imageView = (ImageView) findViewById(net.one97.paytm.upi.Bv3FS.backArrow);
        if (booleanExtra) {
            Intrinsics.checkNotNull(appBarLayout);
            net.one97.paytm.pluginupi.common.utils.ZKBAd.osx7Pl0E(appBarLayout);
        } else {
            Intrinsics.checkNotNull(appBarLayout);
            net.one97.paytm.pluginupi.common.utils.ZKBAd.eszJ2B0a(appBarLayout);
        }
        this.mUrl = getIntent().getStringExtra("url");
        View viewFindViewById = findViewById(net.one97.paytm.upi.Bv3FS.payment_webview);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.webkit.WebView");
        WebView webView = (WebView) viewFindViewById;
        this.mWebView = webView;
        if (webView != null) {
            webView.setWebViewClient(this.mWebViewClient);
        }
        WebView webView2 = this.mWebView;
        if (webView2 != null && (settings2 = webView2.getSettings()) != null) {
            settings2.setJavaScriptEnabled(true);
        }
        WebView webView3 = this.mWebView;
        if (webView3 != null && (settings = webView3.getSettings()) != null) {
            settings.setDomStorageEnabled(true);
        }
        String stringExtra2 = getIntent().getStringExtra("url");
        Intent intent = getIntent();
        Boolean boolValueOf = null;
        if (intent != null && (stringExtra = intent.getStringExtra("url")) != null) {
            boolValueOf = Boolean.valueOf(StringsKt.contains$default((CharSequence) stringExtra, (CharSequence) ".pdf", false, 2, (Object) null));
        }
        if (boolValueOf != null && boolValueOf.booleanValue()) {
            stringExtra2 = "https://docs.google.com/gview?embedded=true&url=" + stringExtra2;
        }
        WebView webView4 = this.mWebView;
        if (webView4 != null) {
            Intrinsics.checkNotNull(stringExtra2);
            webView4.loadUrl(stringExtra2);
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.upi.common.util.EY5bX
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UpiWebViewActivity.kbvYIwF(this.njNibPNp, view);
            }
        });
    }
}
