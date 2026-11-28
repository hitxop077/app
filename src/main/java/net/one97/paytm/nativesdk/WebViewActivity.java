package net.one97.paytm.nativesdk;

import android.app.DownloadManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.URLUtil;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.appcompat.widget.AppCompatImageView;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.view.activity.ThemedPaytmActivity;
import net.one97.paytm.nativesdk.databinding.ActivityNativeWebViewBinding;
import net.one97.paytm.nativesdk.orflow.promo.utils.Constants;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000K\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\b\u0004*\u0001-\b\u0007\u0018\u0000 /2\u00020\u0001:\u0001/B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0014J\u0010\u0010$\u001a\u00020!2\u0006\u0010%\u001a\u00020&H\u0002J\u0012\u0010'\u001a\u00020\u00102\b\u0010(\u001a\u0004\u0018\u00010\u0006H\u0002J\b\u0010)\u001a\u00020!H\u0002J\"\u0010*\u001a\u00020!2\b\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u0006H\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u00020\u0006X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u0010\u0010,\u001a\u00020-X\u0082\u0004¢\u0006\u0004\n\u0002\u0010.¨\u00060"}, d2 = {"Lnet/one97/paytm/nativesdk/WebViewActivity;", "Lnet/one97/paytm/nativesdk/common/view/activity/ThemedPaytmActivity;", "<init>", "()V", "disallowedWebViewSchemes", "", "", "mimetype", "contentDisposition", "url", "webUrl", "getWebUrl", "()Ljava/lang/String;", "setWebUrl", "(Ljava/lang/String;)V", "showCrossButton", "", "getShowCrossButton", "()Z", "setShowCrossButton", "(Z)V", "enableWebSettings", "getEnableWebSettings", "setEnableWebSettings", "binding", "Lnet/one97/paytm/nativesdk/databinding/ActivityNativeWebViewBinding;", "postData", "", "getPostData", "()[B", "setPostData", "([B)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "applyWebViewActivityFileAccessLocks", "settings", "Landroid/webkit/WebSettings;", "isAllowedWebViewActivityUrl", "urlString", "initWebView", Item.CTA_URL_TYPE_DOWNLOAD, p497q7.SFMiYa.KEY_CONTACT_MIMETYPE, "webViewClient", "net/one97/paytm/nativesdk/WebViewActivity$webViewClient$1", "Lnet/one97/paytm/nativesdk/WebViewActivity$webViewClient$1;", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WebViewActivity extends ThemedPaytmActivity {
    public static final String ENABLE_WEB_SETTINGS = "enable_web_settings";
    public static final String POST_DATA = "post_data";
    public static final String SHOW_CROSS_BUTTON = "show_cross_button";
    private ActivityNativeWebViewBinding binding;
    private String contentDisposition;
    private String mimetype;
    private byte[] postData;
    private boolean showCrossButton;
    private String url;
    public String webUrl;
    public static final int $stable = 8;
    private final Set<String> disallowedWebViewSchemes = SetsKt.setOf((Object[]) new String[]{"file", "content", "javascript", "jar", "vbscript"});
    private boolean enableWebSettings = true;
    private final WebViewActivity$webViewClient$1 webViewClient = new WebViewClient() { // from class: net.one97.paytm.nativesdk.WebViewActivity$webViewClient$1
        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            super.onPageFinished(view, url);
            ActivityNativeWebViewBinding activityNativeWebViewBinding = this.this$0.binding;
            if (activityNativeWebViewBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityNativeWebViewBinding = null;
            }
            activityNativeWebViewBinding.webviewLoadIndicator.setVisibility(8);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            super.onPageStarted(view, url, favicon);
            ActivityNativeWebViewBinding activityNativeWebViewBinding = this.this$0.binding;
            if (activityNativeWebViewBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityNativeWebViewBinding = null;
            }
            activityNativeWebViewBinding.webviewLoadIndicator.setVisibility(0);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
            Uri url;
            return !this.this$0.isAllowedWebViewActivityUrl((request == null || (url = request.getUrl()) == null) ? null : url.toString());
        }
    };

    private final void applyWebViewActivityFileAccessLocks(WebSettings settings) {
        settings.setAllowFileAccess(false);
        settings.setAllowContentAccess(false);
        if (Build.VERSION.SDK_INT < 30) {
            settings.setAllowFileAccessFromFileURLs(false);
            settings.setAllowUniversalAccessFromFileURLs(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void download(String url, String contentDisposition, String mimeType) {
        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(url));
        request.allowScanningByMediaScanner();
        request.setNotificationVisibility(1);
        request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, URLUtil.guessFileName(url, contentDisposition, mimeType));
        Object systemService = getSystemService(Item.CTA_URL_TYPE_DOWNLOAD);
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.DownloadManager");
        ((DownloadManager) systemService).enqueue(request);
    }

    private final void initWebView() {
        ActivityNativeWebViewBinding activityNativeWebViewBinding = null;
        if (this.enableWebSettings) {
            ActivityNativeWebViewBinding activityNativeWebViewBinding2 = this.binding;
            if (activityNativeWebViewBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityNativeWebViewBinding2 = null;
            }
            WebSettings settings = activityNativeWebViewBinding2.webView.getSettings();
            settings.setJavaScriptEnabled(true);
            settings.setDomStorageEnabled(true);
        }
        ActivityNativeWebViewBinding activityNativeWebViewBinding3 = this.binding;
        if (activityNativeWebViewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNativeWebViewBinding3 = null;
        }
        WebSettings settings2 = activityNativeWebViewBinding3.webView.getSettings();
        Intrinsics.checkNotNullExpressionValue(settings2, "getSettings(...)");
        applyWebViewActivityFileAccessLocks(settings2);
        ActivityNativeWebViewBinding activityNativeWebViewBinding4 = this.binding;
        if (activityNativeWebViewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNativeWebViewBinding4 = null;
        }
        WebView webView = activityNativeWebViewBinding4.webView;
        webView.setWebViewClient(this.webViewClient);
        if (isAllowedWebViewActivityUrl(getWebUrl())) {
            if (this.postData != null) {
                String webUrl = getWebUrl();
                byte[] bArr = this.postData;
                Intrinsics.checkNotNull(bArr);
                webView.postUrl(webUrl, bArr);
            } else {
                webView.loadUrl(getWebUrl());
            }
        }
        ActivityNativeWebViewBinding activityNativeWebViewBinding5 = this.binding;
        if (activityNativeWebViewBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNativeWebViewBinding5 = null;
        }
        activityNativeWebViewBinding5.webView.setDownloadListener(new DownloadListener() { // from class: net.one97.paytm.nativesdk.ZKBAd
            @Override // android.webkit.DownloadListener
            public final void onDownloadStart(String str, String str2, String str3, String str4, long j10) {
                WebViewActivity.initWebView$lambda$2(this.eszJ2B0a, str, str2, str3, str4, j10);
            }
        });
        if (this.showCrossButton) {
            ActivityNativeWebViewBinding activityNativeWebViewBinding6 = this.binding;
            if (activityNativeWebViewBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityNativeWebViewBinding = activityNativeWebViewBinding6;
            }
            AppCompatImageView appCompatImageView = activityNativeWebViewBinding.crossButton;
            Intrinsics.checkNotNull(appCompatImageView);
            ExtensionsKt.visible(appCompatImageView);
            appCompatImageView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.EY5bX
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.njNibPNp.finish();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initWebView$lambda$2(final WebViewActivity webViewActivity, final String str, String str2, final String str3, final String str4, long j10) {
        if (Build.VERSION.SDK_INT >= 29) {
            Intrinsics.checkNotNull(str3);
            Intrinsics.checkNotNull(str4);
            webViewActivity.download(str, str3, str4);
        } else if (com.paytm.utility.permission.VVpVRy.eLbhX59K(webViewActivity, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            Intrinsics.checkNotNull(str3);
            Intrinsics.checkNotNull(str4);
            webViewActivity.download(str, str3, str4);
        } else {
            webViewActivity.url = str;
            webViewActivity.contentDisposition = str3;
            webViewActivity.mimetype = str4;
            com.paytm.utility.permission.VVpVRy.osx7Pl0E(webViewActivity, "android.permission.WRITE_EXTERNAL_STORAGE", com.paytm.utility.permission.VVpVRy.MY3jR.FILE, "payment_gateway", SDKConstants.EVENT_SCREEN_TNC, SDKConstants.EVENT_SCREEN_TNC, new com.paytm.utility.permission.JQAVH() { // from class: net.one97.paytm.nativesdk.WebViewActivity$initWebView$3$1
                @Override // com.paytm.utility.permission.JQAVH
                public void onGranted(Context context, ArrayList<String> grantedPermissions) {
                    String str5;
                    String str6;
                    String str7 = str;
                    if (str7 == null || (str5 = str3) == null || (str6 = str4) == null) {
                        return;
                    }
                    webViewActivity.download(str7, str6, str5);
                }

                @Override // com.paytm.utility.permission.JQAVH
                public void onReturnFromSettings(List<String> grantedPermissions, List<String> deniedPermissions) {
                    String str5;
                    String str6;
                    String str7;
                    if (grantedPermissions == null || grantedPermissions.isEmpty() || (str5 = str) == null || (str6 = str3) == null || (str7 = str4) == null) {
                        return;
                    }
                    webViewActivity.download(str5, str7, str6);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isAllowedWebViewActivityUrl(String urlString) {
        Uri uri;
        String scheme;
        String host;
        if (urlString != null && !StringsKt.isBlank(urlString) && (scheme = (uri = Uri.parse(StringsKt.trim((CharSequence) urlString).toString())).getScheme()) != null) {
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = scheme.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase == null || this.disallowedWebViewSchemes.contains(lowerCase)) {
                return false;
            }
            if (Intrinsics.areEqual(lowerCase, "about") && StringsKt.equals("blank", uri.getSchemeSpecificPart(), true)) {
                return true;
            }
            if ((Intrinsics.areEqual(lowerCase, "https") || Intrinsics.areEqual(lowerCase, "http")) && (host = uri.getHost()) != null) {
                Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                String lowerCase2 = host.toLowerCase(ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (lowerCase2 != null && lowerCase2.length() > 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean getEnableWebSettings() {
        return this.enableWebSettings;
    }

    public final byte[] getPostData() {
        return this.postData;
    }

    public final boolean getShowCrossButton() {
        return this.showCrossButton;
    }

    public final String getWebUrl() {
        String str = this.webUrl;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("webUrl");
        return null;
    }

    @Override // net.one97.paytm.nativesdk.common.view.activity.ThemedPaytmActivity, net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityNativeWebViewBinding activityNativeWebViewBindingInflate = ActivityNativeWebViewBinding.inflate(getLayoutInflater());
        this.binding = activityNativeWebViewBindingInflate;
        byte[] bytes = null;
        if (activityNativeWebViewBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityNativeWebViewBindingInflate = null;
        }
        setContentView(activityNativeWebViewBindingInflate.getRoot());
        String stringExtra = getIntent().getStringExtra(Constants.WEB_URL);
        if (stringExtra == null) {
            stringExtra = "";
        }
        setWebUrl(stringExtra);
        this.showCrossButton = getIntent().getBooleanExtra("show_cross_button", true);
        this.enableWebSettings = getIntent().getBooleanExtra(ENABLE_WEB_SETTINGS, true);
        String stringExtra2 = getIntent().getStringExtra(POST_DATA);
        if (ExtensionsKt.isNotNullNotBlank(stringExtra2)) {
            if (stringExtra2 != null) {
                bytes = stringExtra2.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            }
            this.postData = bytes;
        }
        initWebView();
    }

    public final void setEnableWebSettings(boolean z10) {
        this.enableWebSettings = z10;
    }

    public final void setPostData(byte[] bArr) {
        this.postData = bArr;
    }

    public final void setShowCrossButton(boolean z10) {
        this.showCrossButton = z10;
    }

    public final void setWebUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.webUrl = str;
    }
}
