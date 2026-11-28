package com.paytmmoney.lite.mod;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.B7egvu;
import androidx.core.view.HTDmd;
import androidx.core.view.RNKsLmd;
import androidx.core.view.ZIAa4n;
import androidx.fragment.app.FragmentManager;
import com.google.gson.Gson;
import com.paytmmoney.lite.mod.databinding.PmPaymentWebivewBinding;
import com.paytmmoney.lite.mod.util.PMConstants;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u00011B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010 \u001a\u00020!H\u0002J\u0012\u0010\"\u001a\u00020!2\b\u0010#\u001a\u0004\u0018\u00010$H\u0014J\b\u0010%\u001a\u00020\u0012H\u0002J\b\u0010&\u001a\u00020!H\u0002J\u001c\u0010'\u001a\u00020!2\u0006\u0010(\u001a\u00020\u000f2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0012H\u0002J\b\u0010)\u001a\u00020!H\u0002J\b\u0010*\u001a\u00020!H\u0016J\u0012\u0010+\u001a\u00020!2\b\u0010,\u001a\u0004\u0018\u00010-H\u0014J\b\u0010.\u001a\u00020\u000fH\u0016J\b\u0010/\u001a\u00020!H\u0002J\b\u00100\u001a\u00020!H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u001d\u0010\u0006\u001a\u0004\u0018\u00010\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u0013\u001a\u0004\u0018\u00010\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u0014\u0010\tR\u001d\u0010\u0016\u001a\u0004\u0018\u00010\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u000b\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001a\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u000b\u001a\u0004\b\u001b\u0010\u0018R\u001d\u0010\u001d\u001a\u0004\u0018\u00010\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u000b\u001a\u0004\b\u001e\u0010\u0018¨\u00062"}, d2 = {"Lcom/paytmmoney/lite/mod/PaymentWebview;", "Landroidx/appcompat/app/AppCompatActivity;", "Lcom/paytmmoney/lite/mod/DialogFragment$TransactionProcess;", "()V", "binding", "Lcom/paytmmoney/lite/mod/databinding/PmPaymentWebivewBinding;", "coachMarkJson", "", "getCoachMarkJson", "()Ljava/lang/Object;", "coachMarkJson$delegate", "Lkotlin/Lazy;", "dialogFragment", "Lcom/paytmmoney/lite/mod/DialogFragment;", "isInsetsLogged", "", "isShownCoachMark", "mUrl", "", "params", "getParams", "params$delegate", PMConstants.REDIRECTION_URL, "getRedirectionUrl", "()Ljava/lang/String;", "redirectionUrl$delegate", "txnId", "getTxnId", "txnId$delegate", PMConstants.WEBVIEW_TYPE, "getWebViewType", "webViewType$delegate", "applyEdgeToEdgeInsets", "", "attachBaseContext", "newBase", "Landroid/content/Context;", "getCDSLFormBody", "getData", "handleRedirectLogic", PMConstants.IS_TRANSACTION_DONE, "loadUrlWebView", "onBackPressed", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onSupportNavigateUp", "setUpTitle", "stopTransactionClicked", "WebViewType", "pmlite-android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PaymentWebview extends AppCompatActivity implements DialogFragment.TransactionProcess {
    private PmPaymentWebivewBinding binding;
    private DialogFragment dialogFragment;
    private boolean isInsetsLogged;
    private boolean isShownCoachMark;

    /* JADX INFO: renamed from: redirectionUrl$delegate, reason: from kotlin metadata */
    private final Lazy redirectionUrl = LazyKt.lazy(new Function0<String>() { // from class: com.paytmmoney.lite.mod.PaymentWebview$redirectionUrl$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Intent intent = this.this$0.getIntent();
            if (intent != null) {
                return intent.getStringExtra(PMConstants.REDIRECTION_URL);
            }
            return null;
        }
    });

    /* JADX INFO: renamed from: webViewType$delegate, reason: from kotlin metadata */
    private final Lazy webViewType = LazyKt.lazy(new Function0<String>() { // from class: com.paytmmoney.lite.mod.PaymentWebview$webViewType$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Intent intent = this.this$0.getIntent();
            if (intent != null) {
                return intent.getStringExtra(PMConstants.WEBVIEW_TYPE);
            }
            return null;
        }
    });

    /* JADX INFO: renamed from: txnId$delegate, reason: from kotlin metadata */
    private final Lazy txnId = LazyKt.lazy(new Function0<String>() { // from class: com.paytmmoney.lite.mod.PaymentWebview$txnId$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String stringExtra;
            Intent intent = this.this$0.getIntent();
            return (intent == null || (stringExtra = intent.getStringExtra("txnId")) == null) ? "" : stringExtra;
        }
    });

    /* JADX INFO: renamed from: params$delegate, reason: from kotlin metadata */
    private final Lazy params = LazyKt.lazy(new Function0<Object>() { // from class: com.paytmmoney.lite.mod.PaymentWebview$params$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Bundle extras;
            Intent intent = this.this$0.getIntent();
            if (intent == null || (extras = intent.getExtras()) == null) {
                return null;
            }
            return extras.get(PMConstants.PARAM);
        }
    });
    private String mUrl = "";

    /* JADX INFO: renamed from: coachMarkJson$delegate, reason: from kotlin metadata */
    private final Lazy coachMarkJson = LazyKt.lazy(new Function0<Object>() { // from class: com.paytmmoney.lite.mod.PaymentWebview$coachMarkJson$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Bundle extras;
            Intent intent = this.this$0.getIntent();
            if (intent == null || (extras = intent.getExtras()) == null) {
                return null;
            }
            return extras.get(PMConstants.COACHMARK);
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/paytmmoney/lite/mod/PaymentWebview$WebViewType;", "", "type", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "VIEWONLY", "PAYMENTWEBVIEWREDIRECT", "ESIGN", "CDSL", "PAYMENTSDK", "pmlite-android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public enum WebViewType {
        VIEWONLY("viewOnly"),
        PAYMENTWEBVIEWREDIRECT("PaymentWebviewRedirect"),
        ESIGN("Esign"),
        CDSL("CDSL"),
        PAYMENTSDK("PaymentSDK");

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
        private final String type;

        WebViewType(String str) {
            this.type = str;
        }

        public static EnumEntries<WebViewType> getEntries() {
            return $ENTRIES;
        }

        public final String getType() {
            return this.type;
        }
    }

    private final void applyEdgeToEdgeInsets() {
        PmPaymentWebivewBinding pmPaymentWebivewBinding = this.binding;
        PmPaymentWebivewBinding pmPaymentWebivewBinding2 = null;
        if (pmPaymentWebivewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            pmPaymentWebivewBinding = null;
        }
        B7egvu.oG3PNj(pmPaymentWebivewBinding.getRoot(), new RNKsLmd() { // from class: com.paytmmoney.lite.mod.LNd998w
            @Override // androidx.core.view.RNKsLmd
            public final HTDmd onApplyWindowInsets(View view, HTDmd hTDmd) {
                return PaymentWebview.applyEdgeToEdgeInsets$lambda$0(this.njNibPNp, view, hTDmd);
            }
        });
        PmPaymentWebivewBinding pmPaymentWebivewBinding3 = this.binding;
        if (pmPaymentWebivewBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            pmPaymentWebivewBinding2 = pmPaymentWebivewBinding3;
        }
        B7egvu.e13FQ6(pmPaymentWebivewBinding2.getRoot());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final HTDmd applyEdgeToEdgeInsets$lambda$0(PaymentWebview this$0, View v10, HTDmd insets) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(v10, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        xg1i86h.N1vNRFSd n1vNRFSdOsx7Pl0E = insets.osx7Pl0E(HTDmd.VI3TfJlk.oZ7qYn());
        Intrinsics.checkNotNullExpressionValue(n1vNRFSdOsx7Pl0E, "getInsets(...)");
        xg1i86h.N1vNRFSd n1vNRFSdOsx7Pl0E2 = insets.osx7Pl0E(HTDmd.VI3TfJlk.aXYSYCVY());
        Intrinsics.checkNotNullExpressionValue(n1vNRFSdOsx7Pl0E2, "getInsets(...)");
        xg1i86h.N1vNRFSd n1vNRFSdOsx7Pl0E3 = insets.osx7Pl0E(HTDmd.VI3TfJlk.eLbhX59K());
        Intrinsics.checkNotNullExpressionValue(n1vNRFSdOsx7Pl0E3, "getInsets(...)");
        int iMax = Math.max(n1vNRFSdOsx7Pl0E.aXYSYCVY, n1vNRFSdOsx7Pl0E2.aXYSYCVY);
        int iMax2 = Math.max(Math.max(n1vNRFSdOsx7Pl0E.zDWsfFRp, n1vNRFSdOsx7Pl0E2.zDWsfFRp), n1vNRFSdOsx7Pl0E3.zDWsfFRp);
        int iMax3 = Math.max(n1vNRFSdOsx7Pl0E.eszJ2B0a, n1vNRFSdOsx7Pl0E2.eszJ2B0a);
        int iMax4 = Math.max(n1vNRFSdOsx7Pl0E.eLbhX59K, n1vNRFSdOsx7Pl0E2.eLbhX59K);
        PmPaymentWebivewBinding pmPaymentWebivewBinding = this$0.binding;
        PmPaymentWebivewBinding pmPaymentWebivewBinding2 = null;
        if (pmPaymentWebivewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            pmPaymentWebivewBinding = null;
        }
        boolean z10 = pmPaymentWebivewBinding.toolbar.getVisibility() == 0;
        v10.setPadding(iMax3, z10 ? 0 : iMax, iMax4, 0);
        if (z10) {
            PmPaymentWebivewBinding pmPaymentWebivewBinding3 = this$0.binding;
            if (pmPaymentWebivewBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                pmPaymentWebivewBinding3 = null;
            }
            Toolbar toolbar = pmPaymentWebivewBinding3.toolbar;
            Intrinsics.checkNotNullExpressionValue(toolbar, "toolbar");
            toolbar.setPadding(toolbar.getPaddingLeft(), iMax, toolbar.getPaddingRight(), toolbar.getPaddingBottom());
        }
        PmPaymentWebivewBinding pmPaymentWebivewBinding4 = this$0.binding;
        if (pmPaymentWebivewBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            pmPaymentWebivewBinding4 = null;
        }
        FrameLayout paymentWebViewContainer = pmPaymentWebivewBinding4.paymentWebViewContainer;
        Intrinsics.checkNotNullExpressionValue(paymentWebViewContainer, "paymentWebViewContainer");
        paymentWebViewContainer.setPadding(paymentWebViewContainer.getPaddingLeft(), paymentWebViewContainer.getPaddingTop(), paymentWebViewContainer.getPaddingRight(), iMax2);
        PmPaymentWebivewBinding pmPaymentWebivewBinding5 = this$0.binding;
        if (pmPaymentWebivewBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            pmPaymentWebivewBinding2 = pmPaymentWebivewBinding5;
        }
        WebView paymentWebView = pmPaymentWebivewBinding2.paymentWebView;
        Intrinsics.checkNotNullExpressionValue(paymentWebView, "paymentWebView");
        paymentWebView.setPadding(0, 0, 0, 0);
        v10.requestLayout();
        if (!this$0.isInsetsLogged) {
            this$0.isInsetsLogged = true;
        }
        return insets;
    }

    private final String getCDSLFormBody() {
        StringBuilder sb2 = new StringBuilder();
        Object objFromJson = new Gson().fromJson(String.valueOf(getParams()), (Class<Object>) HashMap.class);
        Intrinsics.checkNotNull(objFromJson, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
        boolean z10 = true;
        for (Map.Entry entry : ((HashMap) objFromJson).entrySet()) {
            if (z10) {
                sb2.append(((String) entry.getKey()) + '=');
                z10 = false;
            } else {
                sb2.append(Typography.amp + ((String) entry.getKey()) + '=');
            }
            sb2.append(URLEncoder.encode((String) entry.getValue(), "UTF-8"));
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getCoachMarkJson() {
        return this.coachMarkJson.getValue();
    }

    private final void getData() {
        this.mUrl = getIntent().getStringExtra(PMConstants.WEBVIEW_URL);
    }

    private final Object getParams() {
        return this.params.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getRedirectionUrl() {
        return (String) this.redirectionUrl.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getTxnId() {
        return (String) this.txnId.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getWebViewType() {
        return (String) this.webViewType.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleRedirectLogic(boolean isTransactionDone, String redirectionUrl) throws JSONException {
        Intent intent = new Intent();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(PMConstants.IS_TRANSACTION_DONE, isTransactionDone);
        if (StringsKt.equals$default(getWebViewType(), WebViewType.ESIGN.getType(), false, 2, null)) {
            jSONObject.put(PMConstants.ESIGN_REDIRECTION_URL, redirectionUrl);
        }
        intent.putExtra("payload", jSONObject.toString());
        setResult(-1, intent);
        finish();
    }

    public static /* synthetic */ void handleRedirectLogic$default(PaymentWebview paymentWebview, boolean z10, String str, int i10, Object obj) throws JSONException {
        if ((i10 & 2) != 0) {
            str = "";
        }
        paymentWebview.handleRedirectLogic(z10, str);
    }

    private final void loadUrlWebView() {
        getData();
        setUpTitle();
        PmPaymentWebivewBinding pmPaymentWebivewBinding = this.binding;
        PmPaymentWebivewBinding pmPaymentWebivewBinding2 = null;
        if (pmPaymentWebivewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            pmPaymentWebivewBinding = null;
        }
        pmPaymentWebivewBinding.progressBar.setVisibility(0);
        if (!TextUtils.isEmpty(this.mUrl) && this.mUrl != null) {
            if (StringsKt.equals$default(getWebViewType(), WebViewType.CDSL.getType(), false, 2, null)) {
                PmPaymentWebivewBinding pmPaymentWebivewBinding3 = this.binding;
                if (pmPaymentWebivewBinding3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    pmPaymentWebivewBinding3 = null;
                }
                WebView webView = pmPaymentWebivewBinding3.paymentWebView;
                String str = this.mUrl;
                Intrinsics.checkNotNull(str);
                byte[] bytes = getCDSLFormBody().getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                webView.postUrl(str, bytes);
            } else {
                PmPaymentWebivewBinding pmPaymentWebivewBinding4 = this.binding;
                if (pmPaymentWebivewBinding4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    pmPaymentWebivewBinding4 = null;
                }
                WebView webView2 = pmPaymentWebivewBinding4.paymentWebView;
                String str2 = this.mUrl;
                Intrinsics.checkNotNull(str2);
                webView2.loadUrl(str2);
            }
        }
        PmPaymentWebivewBinding pmPaymentWebivewBinding5 = this.binding;
        if (pmPaymentWebivewBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            pmPaymentWebivewBinding5 = null;
        }
        pmPaymentWebivewBinding5.paymentWebView.getSettings().setJavaScriptEnabled(true);
        PmPaymentWebivewBinding pmPaymentWebivewBinding6 = this.binding;
        if (pmPaymentWebivewBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            pmPaymentWebivewBinding6 = null;
        }
        pmPaymentWebivewBinding6.paymentWebView.getSettings().setDomStorageEnabled(true);
        PmPaymentWebivewBinding pmPaymentWebivewBinding7 = this.binding;
        if (pmPaymentWebivewBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            pmPaymentWebivewBinding2 = pmPaymentWebivewBinding7;
        }
        pmPaymentWebivewBinding2.paymentWebView.setWebViewClient(new WebViewClient() { // from class: com.paytmmoney.lite.mod.PaymentWebview.loadUrlWebView.1
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView view, String url) throws JSONException {
                boolean zAreEqual;
                super.onPageFinished(view, url);
                PmPaymentWebivewBinding pmPaymentWebivewBinding8 = PaymentWebview.this.binding;
                if (pmPaymentWebivewBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    pmPaymentWebivewBinding8 = null;
                }
                pmPaymentWebivewBinding8.progressBar.setVisibility(8);
                String redirectionUrl = PaymentWebview.this.getRedirectionUrl();
                if (!StringsKt.equals$default(PaymentWebview.this.getWebViewType(), WebViewType.VIEWONLY.getType(), false, 2, null)) {
                    if (redirectionUrl != null) {
                        zAreEqual = Intrinsics.areEqual(url != null ? Boolean.valueOf(StringsKt.startsWith(url, redirectionUrl, true)) : null, Boolean.TRUE);
                    } else {
                        zAreEqual = false;
                    }
                    if (zAreEqual) {
                        PaymentWebview.this.handleRedirectLogic(true, url);
                    }
                }
                if (PaymentWebview.this.isShownCoachMark || PaymentWebview.this.getCoachMarkJson() == null) {
                    return;
                }
                JSONObject jSONObject = new JSONObject(String.valueOf(PaymentWebview.this.getCoachMarkJson()));
                String strOptString = jSONObject.optString(PMConstants.URLPATHFORCOACHMARK, "");
                String strOptString2 = jSONObject.optString(PMConstants.H5DEEPLINK, "");
                if (strOptString == null || StringsKt.isBlank(strOptString)) {
                    return;
                }
                if (strOptString2 == null || StringsKt.isBlank(strOptString2)) {
                    return;
                }
                Intrinsics.checkNotNull(strOptString);
                if (Intrinsics.areEqual(url != null ? Boolean.valueOf(StringsKt.startsWith(url, strOptString, true)) : null, Boolean.TRUE)) {
                    PaymentWebview.this.isShownCoachMark = true;
                    PaytmMoneyManager.INSTANCE.openH5Deeplink(PaymentWebview.this, strOptString2);
                }
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView view, String url, Bitmap favicon) {
                super.onPageStarted(view, url, favicon);
                PmPaymentWebivewBinding pmPaymentWebivewBinding8 = PaymentWebview.this.binding;
                if (pmPaymentWebivewBinding8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    pmPaymentWebivewBinding8 = null;
                }
                pmPaymentWebivewBinding8.progressBar.setVisibility(0);
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
                super.onReceivedError(view, request, error);
                PaytmMoneyManager paytmMoneyManager = PaytmMoneyManager.INSTANCE;
                PaymentWebview paymentWebview = PaymentWebview.this;
                String strValueOf = String.valueOf(request != null ? request.getUrl() : null);
                String strValueOf2 = String.valueOf(error != null ? error.getDescription() : null);
                String txnId = PaymentWebview.this.getTxnId();
                Intrinsics.checkNotNullExpressionValue(txnId, "access$getTxnId(...)");
                paytmMoneyManager.sendPulseEvent(paymentWebview, "Paytm_stocks_generic_webview", "pg_webview", "On_Error", strValueOf, strValueOf2, txnId);
            }
        });
    }

    private final void setUpTitle() {
        String stringExtra = getIntent().getStringExtra(PMConstants.WEBVIEW_TITLE);
        if (stringExtra != null) {
            PmPaymentWebivewBinding pmPaymentWebivewBinding = this.binding;
            if (pmPaymentWebivewBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                pmPaymentWebivewBinding = null;
            }
            pmPaymentWebivewBinding.toolbar.setVisibility(0);
            setTitle(stringExtra);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context newBase) {
        super.attachBaseContext(newBase);
        ssvz6b3.MY3jR.eszJ2B0a(this);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        PaytmMoneyManager paytmMoneyManager = PaytmMoneyManager.INSTANCE;
        String txnId = getTxnId();
        Intrinsics.checkNotNullExpressionValue(txnId, "<get-txnId>(...)");
        paytmMoneyManager.sendPulseEvent(this, "Paytm_stocks_generic_webview", "pg_webview", "back_pressed", "", "", txnId);
        DialogFragment dialogFragment = null;
        if (!StringsKt.equals$default(getWebViewType(), WebViewType.PAYMENTWEBVIEWREDIRECT.getType(), false, 2, null)) {
            super.onBackPressed();
            return;
        }
        if (this.dialogFragment == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogFragment");
        }
        DialogFragment dialogFragment2 = this.dialogFragment;
        if (dialogFragment2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogFragment");
            dialogFragment2 = null;
        }
        if (dialogFragment2.isAdded()) {
            return;
        }
        DialogFragment dialogFragment3 = this.dialogFragment;
        if (dialogFragment3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dialogFragment");
        } else {
            dialogFragment = dialogFragment3;
        }
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        dialogFragment.show(supportFragmentManager, DialogFragment.class.getName());
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ZIAa4n.eLbhX59K(getWindow(), false);
        PmPaymentWebivewBinding pmPaymentWebivewBindingInflate = PmPaymentWebivewBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(pmPaymentWebivewBindingInflate, "inflate(...)");
        this.binding = pmPaymentWebivewBindingInflate;
        if (pmPaymentWebivewBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            pmPaymentWebivewBindingInflate = null;
        }
        setContentView(pmPaymentWebivewBindingInflate.getRoot());
        PmPaymentWebivewBinding pmPaymentWebivewBinding = this.binding;
        if (pmPaymentWebivewBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            pmPaymentWebivewBinding = null;
        }
        setSupportActionBar(pmPaymentWebivewBinding.toolbar);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.sMxPLer(true);
        }
        ActionBar supportActionBar2 = getSupportActionBar();
        if (supportActionBar2 != null) {
            supportActionBar2.eImdmIyv(true);
        }
        this.dialogFragment = DialogFragment.INSTANCE.newInstance(null);
        loadUrlWebView();
        applyEdgeToEdgeInsets();
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }

    @Override // com.paytmmoney.lite.mod.DialogFragment.TransactionProcess
    public void stopTransactionClicked() throws JSONException {
        handleRedirectLogic$default(this, false, null, 2, null);
    }
}
