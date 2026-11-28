package com.paytmmoney.lite.mod;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import com.paytmmoney.lite.mod.databinding.PmGenericWebviewBinding;
import com.paytmmoney.lite.mod.util.PMConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0014J\u0012\u0010\u000e\u001a\u00020\u000b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002J\u0012\u0010\u000f\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0014J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/paytmmoney/lite/mod/GenericWebView;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "Lcom/paytmmoney/lite/mod/databinding/PmGenericWebviewBinding;", "toolbar", "Landroidx/appcompat/widget/Toolbar;", PMConstants.WEBVIEW_TITLE, "", PMConstants.WEBVIEW_URL, "attachBaseContext", "", "newBase", "Landroid/content/Context;", "initWebViewSetup", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onOptionsItemSelected", "", TooltipItemAddressModel.TYPE_ITEM, "Landroid/view/MenuItem;", "pmlite-android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class GenericWebView extends AppCompatActivity {
    private PmGenericWebviewBinding binding;
    private Toolbar toolbar;
    private String webViewUrl = "";
    private String webViewTitle = "";

    private final void initWebViewSetup(String webViewUrl) {
        PmGenericWebviewBinding pmGenericWebviewBinding = this.binding;
        PmGenericWebviewBinding pmGenericWebviewBinding2 = null;
        if (pmGenericWebviewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            pmGenericWebviewBinding = null;
        }
        pmGenericWebviewBinding.genericWebView.getSettings().setJavaScriptEnabled(true);
        PmGenericWebviewBinding pmGenericWebviewBinding3 = this.binding;
        if (pmGenericWebviewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            pmGenericWebviewBinding3 = null;
        }
        pmGenericWebviewBinding3.genericWebView.setWebViewClient(new WebViewClient() { // from class: com.paytmmoney.lite.mod.GenericWebView.initWebViewSetup.1
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView view, String url) {
                PmGenericWebviewBinding pmGenericWebviewBinding4 = GenericWebView.this.binding;
                if (pmGenericWebviewBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    pmGenericWebviewBinding4 = null;
                }
                pmGenericWebviewBinding4.genericWebViewProgress.setVisibility(8);
                super.onPageFinished(view, url);
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                if (url != null && StringsKt.startsWith$default(url, p497q7.SFMiYa.EMAIL_URI_PREFIX_FOR_INTENT, false, 2, (Object) null)) {
                    Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse(url));
                    if (intent.resolveActivity(GenericWebView.this.getPackageManager()) == null) {
                        return true;
                    }
                    GenericWebView.this.startActivity(intent);
                    return true;
                }
                if (url == null || !StringsKt.startsWith$default(url, p497q7.SFMiYa.CALL_URI_CONSTANT_PREFIX, false, 2, (Object) null)) {
                    if (url == null || view == null) {
                        return true;
                    }
                    view.loadUrl(url);
                    return true;
                }
                Intent intent2 = new Intent("android.intent.action.DIAL", Uri.parse(url));
                if (intent2.resolveActivity(GenericWebView.this.getPackageManager()) == null) {
                    return true;
                }
                GenericWebView.this.startActivity(intent2);
                return true;
            }
        });
        PmGenericWebviewBinding pmGenericWebviewBinding4 = this.binding;
        if (pmGenericWebviewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            pmGenericWebviewBinding4 = null;
        }
        pmGenericWebviewBinding4.genericWebView.setWebChromeClient(new WebChromeClient());
        PmGenericWebviewBinding pmGenericWebviewBinding5 = this.binding;
        if (pmGenericWebviewBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            pmGenericWebviewBinding2 = pmGenericWebviewBinding5;
        }
        WebView webView = pmGenericWebviewBinding2.genericWebView;
        if (webViewUrl == null) {
            webViewUrl = "";
        }
        webView.loadUrl(webViewUrl);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        super.attachBaseContext(newBase);
        ssvz6b3.MY3jR.eszJ2B0a(this);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        PmGenericWebviewBinding pmGenericWebviewBindingInflate = PmGenericWebviewBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(pmGenericWebviewBindingInflate, "inflate(...)");
        this.binding = pmGenericWebviewBindingInflate;
        PmGenericWebviewBinding pmGenericWebviewBinding = null;
        if (pmGenericWebviewBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            pmGenericWebviewBindingInflate = null;
        }
        setContentView(pmGenericWebviewBindingInflate.getRoot());
        PmGenericWebviewBinding pmGenericWebviewBinding2 = this.binding;
        if (pmGenericWebviewBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            pmGenericWebviewBinding = pmGenericWebviewBinding2;
        }
        this.toolbar = pmGenericWebviewBinding.toolbar;
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            if (extras.get("webview_url") != null) {
                Object obj = extras.get("webview_url");
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                this.webViewUrl = (String) obj;
            }
            if (extras.get(PMConstants.WEBVIEW_TITLE) != null) {
                Object obj2 = extras.get(PMConstants.WEBVIEW_TITLE);
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                this.webViewTitle = (String) obj2;
            }
            initWebViewSetup(this.webViewUrl);
        }
        Toolbar toolbar = this.toolbar;
        if (toolbar != null) {
            setSupportActionBar(toolbar);
            ActionBar supportActionBar = getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.f4bPf(this.webViewTitle);
            }
            ActionBar supportActionBar2 = getSupportActionBar();
            if (supportActionBar2 != null) {
                supportActionBar2.sMxPLer(true);
            }
            ActionBar supportActionBar3 = getSupportActionBar();
            if (supportActionBar3 != null) {
                supportActionBar3.gA0EO(true);
            }
            invalidateOptionsMenu();
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == 16908332) {
            finish();
        }
        return super.onOptionsItemSelected(item);
    }
}
