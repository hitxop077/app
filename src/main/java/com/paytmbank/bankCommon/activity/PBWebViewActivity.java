package com.paytmbank.bankCommon.activity;

import G8.Gyx10a;
import G8.O0DWnU;
import G8.QLaNltKD;
import G8.UjGBKKw;
import G8.UvR31Td;
import G8.YcaGN;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import androidx.appcompat.app.ActionBar;
import com.paytmbank.bankCommon.activity.PBWebViewActivity;
import com.paytmbank.paymentsBank.utils.PaymentsBankHelper;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import fc6oya3h.RFQ3AA8;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.activity.PaytmActivity;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p497q7.Lx1jI;
import p497q7.VX4rr;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 '2\u00060\u0001j\u0002`\u0002:\u0001'B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0014J\u0012\u0010\u000b\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u0014J\b\u0010\u000e\u001a\u00020\bH\u0014J\b\u0010\u000f\u001a\u00020\bH\u0014J\b\u0010\u0010\u001a\u00020\bH\u0014J\b\u0010\u0011\u001a\u00020\bH\u0016J\b\u0010\u0012\u001a\u00020\bH\u0014J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J+\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00192\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016¢\u0006\u0002\u0010\u001fJ\b\u0010 \u001a\u00020\bH\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010#\u001a\u00020$8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, d2 = {"Lcom/paytmbank/bankCommon/activity/PBWebViewActivity;", "Lnet/one97/paytm/activity/PaytmActivity;", "Lcom/paytmbank/paymentsBank/pblibalias/BankBaseActivity;", "<init>", "()V", "mWebView", "Landroid/webkit/WebView;", "attachBaseContext", "", "newBase", "Landroid/content/Context;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onStart", "onStop", "onResume", "onBackPressed", "onPause", "onOptionsItemSelected", "", TooltipItemAddressModel.TYPE_ITEM, "Landroid/view/MenuItem;", "onRequestPermissionsResult", CJRWalletConstants.REQUEST_CODE, "", "permissions", "", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "showWriteExternalStorageAlertDialog", "mWebViewClient", "Landroid/webkit/WebViewClient;", "onActivityResultData", "Landroid/content/Intent;", "getOnActivityResultData", "()Landroid/content/Intent;", "Companion", "paymentsbank_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PBWebViewActivity extends PaytmActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = PBWebViewActivity.class.getSimpleName();
    private WebView mWebView;
    private final WebViewClient mWebViewClient = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005R\u001b\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\b¨\u0006\u0010"}, d2 = {"Lcom/paytmbank/bankCommon/activity/PBWebViewActivity$Companion;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "kotlin.jvm.PlatformType", "getTAG", "()Ljava/lang/String;", "Ljava/lang/String;", "launchWebPage", "", "context", "Landroid/content/Context;", "url", "title", "paymentsbank_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String getTAG() {
            return PBWebViewActivity.TAG;
        }

        public final void launchWebPage(Context context, String url, String title) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) PBWebViewActivity.class);
            intent.putExtra("url", url);
            intent.putExtra("title", title);
            context.startActivity(intent);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends WebViewClient {
        public MY3jR() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(url, "url");
            View viewFindViewById = PBWebViewActivity.this.findViewById(O0DWnU.webview_load_indicator);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            ((ProgressBar) viewFindViewById).setVisibility(8);
            super.onPageFinished(view, url);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(favicon, "favicon");
            View viewFindViewById = PBWebViewActivity.this.findViewById(O0DWnU.webview_load_indicator);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            ((ProgressBar) viewFindViewById).setVisibility(0);
            super.onPageStarted(view, url, favicon);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView view, int i10, String description, String failingUrl) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(failingUrl, "failingUrl");
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView view, String url) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(url, "url");
            if (Lx1jI.m9CVKvQy(PBWebViewActivity.this, url) || !StringsKt.startsWith$default(url, "market://", false, 2, (Object) null)) {
                return super.shouldOverrideUrlLoading(view, url);
            }
            PBWebViewActivity.this.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(url)));
            return true;
        }
    }

    private final Intent getOnActivityResultData() {
        Bundle bundle = new Bundle();
        bundle.putAll(getIntent().getExtras());
        Intent intentPutExtras = new Intent().putExtras(bundle);
        Intrinsics.checkNotNullExpressionValue(intentPutExtras, "putExtras(...)");
        return intentPutExtras;
    }

    private final void showWriteExternalStorageAlertDialog() {
        try {
            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setMessage(getResources().getString(YcaGN.write_to_sdcard_permission_alert_msg));
            builder.setPositiveButton(getResources().getString(YcaGN.action_settings), new DialogInterface.OnClickListener() { // from class: S7.MY3jR
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    PBWebViewActivity.showWriteExternalStorageAlertDialog$lambda$0(this.njNibPNp, dialogInterface, i10);
                }
            });
            builder.setNegativeButton(getResources().getString(YcaGN.cancel), new DialogInterface.OnClickListener() { // from class: S7.AAnYcst
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    PBWebViewActivity.showWriteExternalStorageAlertDialog$lambda$1(dialogInterface, i10);
                }
            });
            builder.show();
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showWriteExternalStorageAlertDialog$lambda$0(PBWebViewActivity pBWebViewActivity, DialogInterface dialogInterface, int i10) {
        VX4rr.rjljd6i(pBWebViewActivity);
        pBWebViewActivity.finish();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        Intrinsics.checkNotNullParameter(newBase, "newBase");
        if (PaymentsBankHelper.isNullInstance()) {
            super.attachBaseContext(newBase);
        } else {
            super.attachBaseContext(PaymentsBankHelper.getImplListener().getBaseContext(newBase));
            ssvz6b3.MY3jR.eszJ2B0a(this);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        setResult(0, getOnActivityResultData());
        WebView webView = this.mWebView;
        Boolean boolValueOf = webView != null ? Boolean.valueOf(webView.canGoBack()) : null;
        Intrinsics.checkNotNull(boolValueOf);
        if (!boolValueOf.booleanValue()) {
            super.onBackPressed();
            return;
        }
        WebView webView2 = this.mWebView;
        if (webView2 != null) {
            webView2.goBack();
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        WebView webView;
        WebSettings settings;
        WebSettings settings2;
        super.onCreate(savedInstanceState);
        setContentView(QLaNltKD.pb_activity_web_view);
        Gyx10a.eszJ2B0a.aXYSYCVY(this, RFQ3AA8.eLbhX59K(this, UjGBKKw.app_theme_color), true);
        WebView webView2 = (WebView) findViewById(O0DWnU.payment_webview);
        this.mWebView = webView2;
        if (webView2 != null) {
            webView2.setWebViewClient(this.mWebViewClient);
        }
        WebView webView3 = this.mWebView;
        if (webView3 != null && (settings2 = webView3.getSettings()) != null) {
            settings2.setBuiltInZoomControls(true);
        }
        WebView webView4 = this.mWebView;
        if (webView4 != null && (settings = webView4.getSettings()) != null) {
            settings.setDomStorageEnabled(true);
        }
        WebView webView5 = this.mWebView;
        if (webView5 != null) {
            webView5.requestFocus(130);
        }
        String stringExtra = getIntent().getStringExtra("url");
        if (!TextUtils.isEmpty(stringExtra) && (webView = this.mWebView) != null) {
            Intrinsics.checkNotNull(stringExtra);
            webView.loadUrl(stringExtra);
        }
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            int i10 = UvR31Td.pb_no_home_icon;
            supportActionBar.fk0tr(i10);
            supportActionBar.z3luKc(i10);
            String stringExtra2 = getIntent().getStringExtra("title");
            if (!TextUtils.isEmpty(stringExtra2)) {
                supportActionBar.f4bPf(stringExtra2);
            }
            supportActionBar.sMxPLer(true);
            supportActionBar.gA0EO(true);
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() != O0DWnU.home) {
            return true;
        }
        onBackPressed();
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        Lx1jI.n84TFkA9();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        Intrinsics.checkNotNullParameter(grantResults, "grantResults");
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode != 56 || VX4rr.q1ORKN(grantResults) || VX4rr.qLLw0g(permissions, grantResults, "android.permission.WRITE_EXTERNAL_STORAGE", this) == 1) {
            return;
        }
        showWriteExternalStorageAlertDialog();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showWriteExternalStorageAlertDialog$lambda$1(DialogInterface dialogInterface, int i10) {
    }
}
