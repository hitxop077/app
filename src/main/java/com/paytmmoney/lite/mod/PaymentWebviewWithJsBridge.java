package com.paytmmoney.lite.mod;

import android.app.DownloadManager;
import android.content.BroadcastReceiver;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.JavascriptInterface;
import android.webkit.URLUtil;
import android.webkit.ValueCallback;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.Toast;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.B7egvu;
import androidx.core.view.HTDmd;
import androidx.core.view.RNKsLmd;
import androidx.core.view.ZIAa4n;
import androidx.fragment.app.FragmentManager;
import com.google.gson.Gson;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.HawkEyeUtils;
import com.paytmmoney.lite.mod.databinding.PmPaymentWebivewBinding;
import com.paytmmoney.lite.mod.util.PMConstants;
import java.io.File;
import java.io.OutputStream;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\b\u0010\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f*\u0001\u0018\u0018\u0000 H2\u00020\u00012\u00020\u0002:\u0004HIJKB\u0005¢\u0006\u0002\u0010\u0003J\b\u0010'\u001a\u00020(H\u0002J\u0012\u0010)\u001a\u00020(2\b\u0010*\u001a\u0004\u0018\u00010+H\u0014J\b\u0010,\u001a\u00020\u0015H\u0002J\b\u0010-\u001a\u00020(H\u0002J(\u0010.\u001a\u00020(2\u0006\u0010/\u001a\u00020\u00152\u0006\u00100\u001a\u00020\u00152\u0006\u00101\u001a\u00020\u00152\u0006\u00102\u001a\u00020\u0015H\u0002J\u0018\u00103\u001a\u00020(2\u0006\u00104\u001a\u00020\u00152\u0006\u00105\u001a\u000206H\u0002J\u001c\u00107\u001a\u00020(2\u0006\u00108\u001a\u00020\u00122\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0015H\u0002J\b\u00109\u001a\u00020(H\u0002J\b\u0010:\u001a\u00020(H\u0016J\u0012\u0010;\u001a\u00020(2\b\u0010<\u001a\u0004\u0018\u00010=H\u0014J\b\u0010>\u001a\u00020(H\u0014J\u0010\u0010?\u001a\u00020(2\u0006\u0010@\u001a\u00020=H\u0014J\b\u0010A\u001a\u00020\u0012H\u0016J\b\u0010B\u001a\u00020(H\u0002J\u0018\u0010C\u001a\u00020(2\u0006\u0010D\u001a\u00020\u00152\u0006\u0010E\u001a\u00020\u0015H\u0002J\b\u0010F\u001a\u00020(H\u0002J\b\u0010G\u001a\u00020(H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u001d\u0010\u0006\u001a\u0004\u0018\u00010\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0019R\u001d\u0010\u001a\u001a\u0004\u0018\u00010\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u000b\u001a\u0004\b\u001b\u0010\tR\u001d\u0010\u001d\u001a\u0004\u0018\u00010\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u000b\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010!\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u000b\u001a\u0004\b\"\u0010\u001fR\u001d\u0010$\u001a\u0004\u0018\u00010\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\u000b\u001a\u0004\b%\u0010\u001f¨\u0006L"}, d2 = {"Lcom/paytmmoney/lite/mod/PaymentWebviewWithJsBridge;", "Landroidx/appcompat/app/AppCompatActivity;", "Lcom/paytmmoney/lite/mod/DialogFragment$TransactionProcess;", "()V", "binding", "Lcom/paytmmoney/lite/mod/databinding/PmPaymentWebivewBinding;", "coachMarkJson", "", "getCoachMarkJson", "()Ljava/lang/Object;", "coachMarkJson$delegate", "Lkotlin/Lazy;", "dialogFragment", "Lcom/paytmmoney/lite/mod/DialogFragment;", "downloadId", "", "Ljava/lang/Long;", "isInsetsLogged", "", "isShownCoachMark", "mCopyButtonHideJs", "", "mUrl", "onDownloadComplete", "com/paytmmoney/lite/mod/PaymentWebviewWithJsBridge$onDownloadComplete$1", "Lcom/paytmmoney/lite/mod/PaymentWebviewWithJsBridge$onDownloadComplete$1;", "params", "getParams", "params$delegate", PMConstants.REDIRECTION_URL, "getRedirectionUrl", "()Ljava/lang/String;", "redirectionUrl$delegate", "txnId", "getTxnId", "txnId$delegate", PMConstants.WEBVIEW_TYPE, "getWebViewType", "webViewType$delegate", "applyEdgeToEdgeInsets", "", "attachBaseContext", "newBase", "Landroid/content/Context;", "getCDSLFormBody", "getData", "handleHttpDownload", "url", "userAgent", "contentDisposition", p497q7.SFMiYa.KEY_CONTACT_MIMETYPE, "handleMfcEvent", "type", "json", "Lorg/json/JSONObject;", "handleRedirectLogic", PMConstants.IS_TRANSACTION_DONE, "loadUrlWebView", "onBackPressed", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onSaveInstanceState", "outState", "onSupportNavigateUp", "registerDownloadReceiver", "saveBase64ImageToGallery", "base64Data", "filename", "setUpTitle", "stopTransactionClicked", "Companion", "ReactNativeWebViewBridge", "WebAppInterface", "WebViewType", "pmlite-android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PaymentWebviewWithJsBridge extends AppCompatActivity implements DialogFragment.TransactionProcess {
    private static final String JS_BRIDGE_NAME = "AndroidBridge";
    private static final String KEY_DOWNLOAD_ID = "key_download_id_payment_webview_js";
    private static final String MFC_BRIDGE_NAME = "ReactNativeWebView";
    private PmPaymentWebivewBinding binding;
    private DialogFragment dialogFragment;
    private Long downloadId;
    private boolean isInsetsLogged;
    private boolean isShownCoachMark;
    private String mCopyButtonHideJs;

    /* JADX INFO: renamed from: redirectionUrl$delegate, reason: from kotlin metadata */
    private final Lazy redirectionUrl = LazyKt.lazy(new Function0<String>() { // from class: com.paytmmoney.lite.mod.PaymentWebviewWithJsBridge$redirectionUrl$2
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
    private final Lazy webViewType = LazyKt.lazy(new Function0<String>() { // from class: com.paytmmoney.lite.mod.PaymentWebviewWithJsBridge$webViewType$2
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
    private final Lazy txnId = LazyKt.lazy(new Function0<String>() { // from class: com.paytmmoney.lite.mod.PaymentWebviewWithJsBridge$txnId$2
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
    private final Lazy params = LazyKt.lazy(new Function0<Object>() { // from class: com.paytmmoney.lite.mod.PaymentWebviewWithJsBridge$params$2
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
    private final Lazy coachMarkJson = LazyKt.lazy(new Function0<Object>() { // from class: com.paytmmoney.lite.mod.PaymentWebviewWithJsBridge$coachMarkJson$2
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
    private final PaymentWebviewWithJsBridge$onDownloadComplete$1 onDownloadComplete = new BroadcastReceiver() { // from class: com.paytmmoney.lite.mod.PaymentWebviewWithJsBridge$onDownloadComplete$1
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Long l10;
            Intrinsics.checkNotNullParameter(intent, "intent");
            long longExtra = intent.getLongExtra("extra_download_id", -1L);
            if (this.this$0.downloadId == null || (l10 = this.this$0.downloadId) == null || l10.longValue() != longExtra) {
                return;
            }
            Toast.makeText(this.this$0, "File downloaded successfully", 0).show();
        }
    };

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/paytmmoney/lite/mod/PaymentWebviewWithJsBridge$ReactNativeWebViewBridge;", "", "(Lcom/paytmmoney/lite/mod/PaymentWebviewWithJsBridge;)V", "postMessage", "", "messageJson", "", "pmlite-android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class ReactNativeWebViewBridge {
        public ReactNativeWebViewBridge() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void postMessage$lambda$1$lambda$0(PaymentWebviewWithJsBridge this$0, String str, JSONObject json) throws JSONException {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(json, "$json");
            Intrinsics.checkNotNull(str);
            this$0.handleMfcEvent(str, json);
        }

        @JavascriptInterface
        public final void postMessage(String messageJson) {
            Object objM429constructorimpl;
            Intrinsics.checkNotNullParameter(messageJson, "messageJson");
            final PaymentWebviewWithJsBridge paymentWebviewWithJsBridge = PaymentWebviewWithJsBridge.this;
            try {
                Result.Companion companion = Result.INSTANCE;
                final JSONObject jSONObject = new JSONObject(messageJson);
                final String strOptString = jSONObject.optString("type");
                paymentWebviewWithJsBridge.runOnUiThread(new Runnable() { // from class: com.paytmmoney.lite.mod.Lx1jI
                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        PaymentWebviewWithJsBridge.ReactNativeWebViewBridge.postMessage$lambda$1$lambda$0(paymentWebviewWithJsBridge, strOptString, jSONObject);
                    }
                });
                objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
            if (thM432exceptionOrNullimpl != null) {
                thM432exceptionOrNullimpl.getMessage();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J \u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0007¨\u0006\u000b"}, d2 = {"Lcom/paytmmoney/lite/mod/PaymentWebviewWithJsBridge$WebAppInterface;", "", "(Lcom/paytmmoney/lite/mod/PaymentWebviewWithJsBridge;)V", "copyToClipboard", "", "text", "", "downloadBlobFile", "base64Data", p497q7.SFMiYa.KEY_CONTACT_MIMETYPE, HawkEyeUtils.FILE_NAME, "pmlite-android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class WebAppInterface {
        public WebAppInterface() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void copyToClipboard$lambda$0(PaymentWebviewWithJsBridge this$0, String text) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(text, "$text");
            Object systemService = this$0.getSystemService("clipboard");
            ClipboardManager clipboardManager = systemService instanceof ClipboardManager ? (ClipboardManager) systemService : null;
            if (clipboardManager != null) {
                clipboardManager.setPrimaryClip(ClipData.newPlainText("Clipboard", text));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void downloadBlobFile$lambda$5(WebAppInterface this$0, String base64Data, String fileName, String mimeType, PaymentWebviewWithJsBridge this$1) {
            Object objM429constructorimpl;
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(base64Data, "$base64Data");
            Intrinsics.checkNotNullParameter(fileName, "$fileName");
            Intrinsics.checkNotNullParameter(mimeType, "$mimeType");
            Intrinsics.checkNotNullParameter(this$1, "this$1");
            try {
                Result.Companion companion = Result.INSTANCE;
                byte[] bArrDecode = Base64.decode(base64Data, 0);
                String str = StringsKt.isBlank(fileName) ? Item.CTA_URL_TYPE_DOWNLOAD : fileName;
                File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), str);
                Intrinsics.checkNotNull(bArrDecode);
                FilesKt.writeBytes(file, bArrDecode);
                if (StringsKt.isBlank(mimeType)) {
                    mimeType = "application/octet-stream";
                }
                String str2 = mimeType;
                Object systemService = this$1.getSystemService(Item.CTA_URL_TYPE_DOWNLOAD);
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.DownloadManager");
                ((DownloadManager) systemService).addCompletedDownload(str, str, true, str2, file.getAbsolutePath(), file.length(), true);
                Toast.makeText(this$1, str + " downloaded", 0).show();
                objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
            if (thM432exceptionOrNullimpl != null) {
                thM432exceptionOrNullimpl.getMessage();
                Toast.makeText(this$1, "File download failed.", 0).show();
            }
        }

        @JavascriptInterface
        public final void copyToClipboard(final String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            text.length();
            final PaymentWebviewWithJsBridge paymentWebviewWithJsBridge = PaymentWebviewWithJsBridge.this;
            paymentWebviewWithJsBridge.runOnUiThread(new Runnable() { // from class: com.paytmmoney.lite.mod.VVpVRy
                @Override // java.lang.Runnable
                public final void run() {
                    PaymentWebviewWithJsBridge.WebAppInterface.copyToClipboard$lambda$0(paymentWebviewWithJsBridge, text);
                }
            });
        }

        @JavascriptInterface
        public final void downloadBlobFile(final String base64Data, final String mimeType, final String fileName) {
            Intrinsics.checkNotNullParameter(base64Data, "base64Data");
            Intrinsics.checkNotNullParameter(mimeType, "mimeType");
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            final PaymentWebviewWithJsBridge paymentWebviewWithJsBridge = PaymentWebviewWithJsBridge.this;
            paymentWebviewWithJsBridge.runOnUiThread(new Runnable() { // from class: com.paytmmoney.lite.mod.Bv3FS
                @Override // java.lang.Runnable
                public final void run() {
                    PaymentWebviewWithJsBridge.WebAppInterface.downloadBlobFile$lambda$5(this.njNibPNp, base64Data, fileName, mimeType, paymentWebviewWithJsBridge);
                }
            });
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/paytmmoney/lite/mod/PaymentWebviewWithJsBridge$WebViewType;", "", "type", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "VIEWONLY", "PAYMENTWEBVIEWREDIRECT", "ESIGN", "CDSL", "PAYMENTSDK", "pmlite-android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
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
        B7egvu.oG3PNj(pmPaymentWebivewBinding.getRoot(), new RNKsLmd() { // from class: com.paytmmoney.lite.mod.HicDZW
            @Override // androidx.core.view.RNKsLmd
            public final HTDmd onApplyWindowInsets(View view, HTDmd hTDmd) {
                return PaymentWebviewWithJsBridge.applyEdgeToEdgeInsets$lambda$2(this.njNibPNp, view, hTDmd);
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
    public static final HTDmd applyEdgeToEdgeInsets$lambda$2(PaymentWebviewWithJsBridge this$0, View v10, HTDmd insets) {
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
        this.mCopyButtonHideJs = getIntent().getStringExtra(PMConstants.COPY_BUTTON_HIDE_JS);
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

    private final void handleHttpDownload(String url, String userAgent, String contentDisposition, String mimeType) {
        Object objM429constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            Object systemService = getSystemService(Item.CTA_URL_TYPE_DOWNLOAD);
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.DownloadManager");
            String strGuessFileName = URLUtil.guessFileName(url, contentDisposition, mimeType);
            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(url));
            request.setTitle(strGuessFileName);
            request.addRequestHeader("User-Agent", userAgent);
            request.setNotificationVisibility(1);
            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, strGuessFileName);
            this.downloadId = Long.valueOf(((DownloadManager) systemService).enqueue(request));
            objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (thM432exceptionOrNullimpl != null) {
            thM432exceptionOrNullimpl.getMessage();
            Toast.makeText(this, "Download failed. Please try again.", 0).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void handleMfcEvent(String type, JSONObject json) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        switch (type.hashCode()) {
            case -1529891197:
                if (type.equals("mfc-cas-download") && (jSONObjectOptJSONObject = json.optJSONObject("data")) != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("base64", "");
                    String strOptString2 = jSONObjectOptJSONObject.optString("filename", "mfc-cas-qr.png");
                    Intrinsics.checkNotNull(strOptString);
                    if (strOptString.length() > 0) {
                        Intrinsics.checkNotNull(strOptString2);
                        saveBase64ImageToGallery(strOptString, strOptString2);
                        return;
                    }
                    return;
                }
                return;
            case -981255901:
                if (!type.equals("MFC_FLOW_BACK")) {
                    return;
                }
                break;
            case 737812276:
                if (type.equals("mfc-cas-complete")) {
                    String redirectionUrl = getRedirectionUrl();
                    if (redirectionUrl == null || StringsKt.isBlank(redirectionUrl)) {
                        redirectionUrl = null;
                    }
                    handleRedirectLogic(true, redirectionUrl);
                    return;
                }
                return;
            case 1430160750:
                if (!type.equals("MFC_FLOW_NOT_NOW")) {
                    return;
                }
                break;
            default:
                return;
        }
        finish();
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

    public static /* synthetic */ void handleRedirectLogic$default(PaymentWebviewWithJsBridge paymentWebviewWithJsBridge, boolean z10, String str, int i10, Object obj) throws JSONException {
        if ((i10 & 2) != 0) {
            str = "";
        }
        paymentWebviewWithJsBridge.handleRedirectLogic(z10, str);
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
            pmPaymentWebivewBinding7 = null;
        }
        pmPaymentWebivewBinding7.paymentWebView.addJavascriptInterface(new WebAppInterface(), JS_BRIDGE_NAME);
        PmPaymentWebivewBinding pmPaymentWebivewBinding8 = this.binding;
        if (pmPaymentWebivewBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            pmPaymentWebivewBinding8 = null;
        }
        pmPaymentWebivewBinding8.paymentWebView.addJavascriptInterface(new ReactNativeWebViewBridge(), MFC_BRIDGE_NAME);
        PmPaymentWebivewBinding pmPaymentWebivewBinding9 = this.binding;
        if (pmPaymentWebivewBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            pmPaymentWebivewBinding9 = null;
        }
        pmPaymentWebivewBinding9.paymentWebView.setDownloadListener(new DownloadListener() { // from class: com.paytmmoney.lite.mod.XbU7b
            @Override // android.webkit.DownloadListener
            public final void onDownloadStart(String str3, String str4, String str5, String str6, long j10) {
                PaymentWebviewWithJsBridge.loadUrlWebView$lambda$6(this.eszJ2B0a, str3, str4, str5, str6, j10);
            }
        });
        PmPaymentWebivewBinding pmPaymentWebivewBinding10 = this.binding;
        if (pmPaymentWebivewBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            pmPaymentWebivewBinding2 = pmPaymentWebivewBinding10;
        }
        pmPaymentWebivewBinding2.paymentWebView.setWebViewClient(new AnonymousClass2());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void loadUrlWebView$lambda$6(PaymentWebviewWithJsBridge this$0, String str, String str2, String str3, String str4, long j10) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNull(str);
        Intrinsics.checkNotNull(str2);
        Intrinsics.checkNotNull(str3);
        Intrinsics.checkNotNull(str4);
        this$0.handleHttpDownload(str, str2, str3, str4);
    }

    private final void registerDownloadReceiver() {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.DOWNLOAD_COMPLETE");
        if (Build.VERSION.SDK_INT >= 33) {
            registerReceiver(this.onDownloadComplete, intentFilter, 4);
        } else {
            registerReceiver(this.onDownloadComplete, intentFilter);
        }
    }

    private final void saveBase64ImageToGallery(final String base64Data, final String filename) {
        new Thread(new Runnable() { // from class: com.paytmmoney.lite.mod.JQAVH
            @Override // java.lang.Runnable
            public final void run() {
                PaymentWebviewWithJsBridge.saveBase64ImageToGallery$lambda$23(this.njNibPNp, base64Data, filename);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void saveBase64ImageToGallery$lambda$23(final PaymentWebviewWithJsBridge this$0, String base64Data, final String filename) {
        Object objM429constructorimpl;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(base64Data, "$base64Data");
        Intrinsics.checkNotNullParameter(filename, "$filename");
        try {
            Result.Companion companion = Result.INSTANCE;
            byte[] bArrDecode = Base64.decode(base64Data, 0);
            if (StringsKt.isBlank(filename)) {
                filename = "mfc-cas-qr.png";
            }
            String str = StringsKt.endsWith(filename, ".png", true) ? "image/png" : "image/jpeg";
            if (Build.VERSION.SDK_INT >= 29) {
                ContentValues contentValues = new ContentValues();
                contentValues.put("_display_name", filename);
                contentValues.put("mime_type", str);
                contentValues.put("relative_path", Environment.DIRECTORY_PICTURES + "/MFC");
                contentValues.put("is_pending", (Integer) 1);
                Uri uriInsert = this$0.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                if (uriInsert != null) {
                    OutputStream outputStreamOpenOutputStream = this$0.getContentResolver().openOutputStream(uriInsert);
                    if (outputStreamOpenOutputStream != null) {
                        try {
                            outputStreamOpenOutputStream.write(bArrDecode);
                            Unit unit = Unit.INSTANCE;
                            CloseableKt.closeFinally(outputStreamOpenOutputStream, null);
                        } catch (Throwable th2) {
                            try {
                                throw th2;
                            } catch (Throwable th3) {
                                CloseableKt.closeFinally(outputStreamOpenOutputStream, th2);
                                throw th3;
                            }
                        }
                    }
                    contentValues.clear();
                    contentValues.put("is_pending", (Integer) 0);
                    this$0.getContentResolver().update(uriInsert, contentValues, null, null);
                }
            } else {
                File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "MFC");
                file.mkdirs();
                File file2 = new File(file, filename);
                Intrinsics.checkNotNull(bArrDecode);
                FilesKt.writeBytes(file2, bArrDecode);
                Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
                intent.setData(Uri.fromFile(new File(file, filename)));
                this$0.sendBroadcast(intent);
            }
            this$0.runOnUiThread(new Runnable() { // from class: com.paytmmoney.lite.mod.W7Cnq5
                @Override // java.lang.Runnable
                public final void run() {
                    PaymentWebviewWithJsBridge.saveBase64ImageToGallery$lambda$23$lambda$20$lambda$19(this.njNibPNp, filename);
                }
            });
            objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th4) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th4));
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (thM432exceptionOrNullimpl != null) {
            thM432exceptionOrNullimpl.getMessage();
            this$0.runOnUiThread(new Runnable() { // from class: com.paytmmoney.lite.mod.GU39Hcg
                @Override // java.lang.Runnable
                public final void run() {
                    PaymentWebviewWithJsBridge.saveBase64ImageToGallery$lambda$23$lambda$22$lambda$21(this.njNibPNp);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void saveBase64ImageToGallery$lambda$23$lambda$20$lambda$19(PaymentWebviewWithJsBridge this$0, String safeFileName) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(safeFileName, "$safeFileName");
        Toast.makeText(this$0, safeFileName + " saved to gallery", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void saveBase64ImageToGallery$lambda$23$lambda$22$lambda$21(PaymentWebviewWithJsBridge this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Toast.makeText(this$0, "Failed to save file.", 0).show();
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
        if (savedInstanceState != null) {
            Long lValueOf = Long.valueOf(savedInstanceState.getLong(KEY_DOWNLOAD_ID, -1L));
            this.downloadId = lValueOf.longValue() != -1 ? lValueOf : null;
        }
        registerDownloadReceiver();
        loadUrlWebView();
        applyEdgeToEdgeInsets();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        Object objM429constructorimpl;
        super.onDestroy();
        try {
            Result.Companion companion = Result.INSTANCE;
            unregisterReceiver(this.onDownloadComplete);
            objM429constructorimpl = Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM432exceptionOrNullimpl = Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (thM432exceptionOrNullimpl != null) {
            thM432exceptionOrNullimpl.getMessage();
        }
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        Long l10 = this.downloadId;
        if (l10 != null) {
            outState.putLong(KEY_DOWNLOAD_ID, l10.longValue());
        }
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

    /* JADX INFO: renamed from: com.paytmmoney.lite.mod.PaymentWebviewWithJsBridge$loadUrlWebView$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0016J&\u0010\b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J&\u0010\u000b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0017¨\u0006\u0010"}, d2 = {"com/paytmmoney/lite/mod/PaymentWebviewWithJsBridge$loadUrlWebView$2", "Landroid/webkit/WebViewClient;", "onPageFinished", "", SFConstants.VIEW, "Landroid/webkit/WebView;", "url", "", "onPageStarted", "favicon", "Landroid/graphics/Bitmap;", "onReceivedError", "request", "Landroid/webkit/WebResourceRequest;", AddMoneyConstants.THIRD_PARTY_ERROR, "Landroid/webkit/WebResourceError;", "pmlite-android_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class AnonymousClass2 extends WebViewClient {
        public AnonymousClass2() {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView view, String url) throws JSONException {
            boolean zAreEqual;
            super.onPageFinished(view, url);
            PmPaymentWebivewBinding pmPaymentWebivewBinding = PaymentWebviewWithJsBridge.this.binding;
            if (pmPaymentWebivewBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                pmPaymentWebivewBinding = null;
            }
            pmPaymentWebivewBinding.progressBar.setVisibility(8);
            String redirectionUrl = PaymentWebviewWithJsBridge.this.getRedirectionUrl();
            if (!StringsKt.equals$default(PaymentWebviewWithJsBridge.this.getWebViewType(), WebViewType.VIEWONLY.getType(), false, 2, null)) {
                if (redirectionUrl != null) {
                    zAreEqual = Intrinsics.areEqual(url != null ? Boolean.valueOf(StringsKt.startsWith(url, redirectionUrl, true)) : null, Boolean.TRUE);
                } else {
                    zAreEqual = false;
                }
                if (zAreEqual) {
                    PaymentWebviewWithJsBridge.this.handleRedirectLogic(true, url);
                }
            }
            if (!PaymentWebviewWithJsBridge.this.isShownCoachMark && PaymentWebviewWithJsBridge.this.getCoachMarkJson() != null) {
                JSONObject jSONObject = new JSONObject(String.valueOf(PaymentWebviewWithJsBridge.this.getCoachMarkJson()));
                String strOptString = jSONObject.optString(PMConstants.URLPATHFORCOACHMARK, "");
                String strOptString2 = jSONObject.optString(PMConstants.H5DEEPLINK, "");
                if (!(strOptString == null || StringsKt.isBlank(strOptString))) {
                    if (!(strOptString2 == null || StringsKt.isBlank(strOptString2))) {
                        Intrinsics.checkNotNull(strOptString);
                        if (Intrinsics.areEqual(url != null ? Boolean.valueOf(StringsKt.startsWith(url, strOptString, true)) : null, Boolean.TRUE)) {
                            PaymentWebviewWithJsBridge.this.isShownCoachMark = true;
                            PaytmMoneyManager.INSTANCE.openH5Deeplink(PaymentWebviewWithJsBridge.this, strOptString2);
                        }
                    }
                }
            }
            String str = PaymentWebviewWithJsBridge.this.mCopyButtonHideJs;
            if ((str == null || str.length() == 0) || view == null) {
                return;
            }
            String str2 = PaymentWebviewWithJsBridge.this.mCopyButtonHideJs;
            Intrinsics.checkNotNull(str2);
            view.evaluateJavascript(str2, new ValueCallback() { // from class: com.paytmmoney.lite.mod.SFMiYa
                @Override // android.webkit.ValueCallback
                public final void onReceiveValue(Object obj) {
                    PaymentWebviewWithJsBridge.AnonymousClass2.onPageFinished$lambda$2((String) obj);
                }
            });
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView view, String url, Bitmap favicon) {
            super.onPageStarted(view, url, favicon);
            PmPaymentWebivewBinding pmPaymentWebivewBinding = PaymentWebviewWithJsBridge.this.binding;
            if (pmPaymentWebivewBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                pmPaymentWebivewBinding = null;
            }
            pmPaymentWebivewBinding.progressBar.setVisibility(0);
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView view, WebResourceRequest request, WebResourceError error) {
            super.onReceivedError(view, request, error);
            PaytmMoneyManager paytmMoneyManager = PaytmMoneyManager.INSTANCE;
            PaymentWebviewWithJsBridge paymentWebviewWithJsBridge = PaymentWebviewWithJsBridge.this;
            String strValueOf = String.valueOf(request != null ? request.getUrl() : null);
            String strValueOf2 = String.valueOf(error != null ? error.getDescription() : null);
            String txnId = PaymentWebviewWithJsBridge.this.getTxnId();
            Intrinsics.checkNotNullExpressionValue(txnId, "access$getTxnId(...)");
            paytmMoneyManager.sendPulseEvent(paymentWebviewWithJsBridge, "Paytm_stocks_generic_webview", "pg_webview", "On_Error", strValueOf, strValueOf2, txnId);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void onPageFinished$lambda$2(String str) {
        }
    }
}
