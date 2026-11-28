package com.travel.train.activity;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.view.WindowInsetsController;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatTextView;
import com.paytmmoney.lite.mod.util.PMConstants;
import com.travel.train.CJRTrainBaseActivity;
import com.travel.train.databinding.PreTActivityTravelEmbedWebViewLayoutBinding;
import com.travel.train.helper.CJRSmsReceiver;
import com.travel.train.model.SmsItem;
import com.travel.train.utils.CJRTrainUtils;
import com.travel.train.view.CustomBannerView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 C2\u00020\u00012\u00020\u0002:\u0003DEFB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\u0004J\u0017\u0010\f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u0004J\u000f\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u000f\u0010\u0010\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0004J\u000f\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u0019\u0010\u0013\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0013\u0010\rJ\u000f\u0010\u0014\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0004J\u0019\u0010\u0017\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001b\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\u001d\u0010\u0004R\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010%\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010(\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010*\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010'R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00100\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010'R\u0018\u00102\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010'R\u0018\u00104\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010'R\u0018\u00106\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010'R\u0018\u00108\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010'R\u0018\u0010:\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010'R\u0018\u0010<\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010'R\u0018\u0010>\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010'R\u0018\u0010B\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006G"}, d2 = {"Lcom/travel/train/activity/AJRTravelEmbedWebView;", "Lcom/travel/train/CJRTrainBaseActivity;", "LL9/AAnYcst;", "<init>", "()V", "", "iKLSkMU1", "lMYBjm1Z", "setStatusBarProperties", "dUMDR3", "", "eventAction", "fUgw8K", "(Ljava/lang/String;)V", "fuOP47Cb", "j22Ow9vN", "e6J7pX", "initWebView", "title", "vuQglJb", "wF4dOnYr", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "from", "msgBody", "onSmsReceived", "(Ljava/lang/String;Ljava/lang/String;)V", "onDestroy", "Lcom/travel/train/databinding/PreTActivityTravelEmbedWebViewLayoutBinding;", "njNibPNp", "Lcom/travel/train/databinding/PreTActivityTravelEmbedWebViewLayoutBinding;", "binding", "Landroid/widget/ProgressBar;", "vo5p9AUA", "Landroid/widget/ProgressBar;", "progressBar", "gmzPK", "Ljava/lang/String;", PMConstants.WEBVIEW_URL, "zYD7SXW6", PMConstants.WEBVIEW_TITLE, "Landroid/webkit/WebView;", "xINpNt2d", "Landroid/webkit/WebView;", "webView", "fdmP9GD", "jsUrl", "vskcqLTQ", "category", "pz7TsV", "jsToInject", "dNE3s", "sourcePage", "i2VlO", "irctcUserIdScript", "zigsCJW", "passwordScript", "ca3iT", "irctcUserId", "bBHqyf", "irctcPassword", "Lcom/travel/train/helper/CJRSmsReceiver;", "xnFvJEz", "Lcom/travel/train/helper/CJRSmsReceiver;", "smsReceiver", "cOkM2", "MY3jR", "AAnYcst", "RFQ3AA8", "train_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AJRTravelEmbedWebView extends CJRTrainBaseActivity implements L9.AAnYcst {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public String irctcPassword;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public String irctcUserId;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public String sourcePage;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public String jsUrl;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public String webViewUrl;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public String irctcUserIdScript;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public PreTActivityTravelEmbedWebViewLayoutBinding binding;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public String jsToInject;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public ProgressBar progressBar;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public String category;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public WebView webView;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public CJRSmsReceiver smsReceiver;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public String webViewTitle;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public String passwordScript;

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst extends WebViewClient {
        public AAnYcst() {
        }

        public static final void aXYSYCVY(AJRTravelEmbedWebView aJRTravelEmbedWebView, WebView webView, String str) {
            aJRTravelEmbedWebView.fUgw8K("train_irctc_login_form_autofill_from_sms_loaded");
            String str2 = aJRTravelEmbedWebView.irctcUserIdScript;
            if (str2 == null || StringsKt.isBlank(str2)) {
                str2 = null;
            }
            if (str2 != null) {
                webView.evaluateJavascript("window.__IRCTC_USER_ID__ = " + JSONObject.quote(aJRTravelEmbedWebView.irctcUserId) + ";", null);
                webView.evaluateJavascript(str2, null);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(final WebView view, String url) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(url, "url");
            super.onPageFinished(view, url);
            AJRTravelEmbedWebView.this.vuQglJb(view.getTitle());
            String str = AJRTravelEmbedWebView.this.jsToInject;
            if (str != null) {
                final AJRTravelEmbedWebView aJRTravelEmbedWebView = AJRTravelEmbedWebView.this;
                try {
                    view.evaluateJavascript(str, new ValueCallback() { // from class: com.travel.train.activity.ZQB7k
                        @Override // android.webkit.ValueCallback
                        public final void onReceiveValue(Object obj) {
                            AJRTravelEmbedWebView.AAnYcst.aXYSYCVY(aJRTravelEmbedWebView, view, (String) obj);
                        }
                    });
                } catch (Exception e10) {
                    String unused = aJRTravelEmbedWebView.category;
                    e10.getMessage();
                    com.travel.train.utils.SFMiYa.eszJ2B0a().logHawkeyeEvent(aJRTravelEmbedWebView, p497q7.SFMiYa.CST_HELPLINE_LABEL_TRAINS, SDKConstants.EventType.ApiLog, "travel_web_view", "jsScriptLoad", "Error injecting category: " + aJRTravelEmbedWebView.category + " JS Script: " + e10.getMessage() + " for url: " + url);
                }
            }
            ProgressBar progressBar = AJRTravelEmbedWebView.this.progressBar;
            if (progressBar != null) {
                com.travel.train.utils.NUIvmoc.eszJ2B0a.eLbhX59K(progressBar);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            String unused = AJRTravelEmbedWebView.this.category;
            if (webResourceError != null) {
                webResourceError.getErrorCode();
            }
            Objects.toString(webResourceError != null ? webResourceError.getDescription() : null);
            L9.LNd998w lNd998wEszJ2B0a = com.travel.train.utils.SFMiYa.eszJ2B0a();
            AJRTravelEmbedWebView aJRTravelEmbedWebView = AJRTravelEmbedWebView.this;
            lNd998wEszJ2B0a.logHawkeyeEvent(aJRTravelEmbedWebView, p497q7.SFMiYa.CST_HELPLINE_LABEL_TRAINS, SDKConstants.EventType.ApiLog, "travel_web_view", "jsScriptLoad", "Error loading page for category: " + aJRTravelEmbedWebView.category + " JS Script with error code: " + (webResourceError != null ? Integer.valueOf(webResourceError.getErrorCode()) : null) + " and description: " + ((Object) (webResourceError != null ? webResourceError.getDescription() : null)));
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            if (webResourceRequest != null) {
                try {
                    AJRTravelEmbedWebView aJRTravelEmbedWebView = AJRTravelEmbedWebView.this;
                    Uri url = webResourceRequest.getUrl();
                    if (url == null) {
                        return false;
                    }
                    String string = url.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    if (StringsKt.startsWith$default(string, p497q7.SFMiYa.CALL_URI_CONSTANT_PREFIX, false, 2, (Object) null)) {
                        aJRTravelEmbedWebView.startActivity(new Intent("android.intent.action.DIAL", url));
                        return true;
                    }
                    String string2 = url.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    if (StringsKt.contains$default((CharSequence) string2, (CharSequence) "paytmmp", false, 2, (Object) null)) {
                        com.travel.train.utils.SFMiYa.eszJ2B0a().handleDeeplink(aJRTravelEmbedWebView, url.toString(), new Bundle());
                        return true;
                    }
                    if (webView != null) {
                        webView.loadUrl(url.toString());
                    }
                    return true;
                } catch (Exception e10) {
                    e10.getMessage();
                }
            }
            return false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        int label;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return AJRTravelEmbedWebView.this.new LNd998w(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    ProgressBar progressBar = AJRTravelEmbedWebView.this.progressBar;
                    if (progressBar != null) {
                        com.travel.train.utils.NUIvmoc.eszJ2B0a.uYRSwDm(progressBar);
                    }
                    com.travel.train.utils.Bv3FS bv3FS = com.travel.train.utils.Bv3FS.eszJ2B0a;
                    AJRTravelEmbedWebView aJRTravelEmbedWebView = AJRTravelEmbedWebView.this;
                    String str = aJRTravelEmbedWebView.category;
                    Intrinsics.checkNotNull(str);
                    String str2 = AJRTravelEmbedWebView.this.jsUrl;
                    Intrinsics.checkNotNull(str2);
                    this.label = 1;
                    obj = bv3FS.eszJ2B0a(aJRTravelEmbedWebView, str, str2, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                String str3 = (String) obj;
                if (str3 != null) {
                    AJRTravelEmbedWebView aJRTravelEmbedWebView2 = AJRTravelEmbedWebView.this;
                    JSONObject jSONObject = new JSONObject(str3);
                    aJRTravelEmbedWebView2.webViewTitle = jSONObject.optString("title");
                    aJRTravelEmbedWebView2.webViewUrl = jSONObject.optString("url");
                    aJRTravelEmbedWebView2.jsToInject = jSONObject.optString("script");
                    aJRTravelEmbedWebView2.irctcUserIdScript = jSONObject.optString("irctcUserIdScript");
                    aJRTravelEmbedWebView2.passwordScript = jSONObject.optString("passwordScript");
                    String str4 = aJRTravelEmbedWebView2.webViewUrl;
                    if (str4 != null && str4.length() != 0) {
                        aJRTravelEmbedWebView2.initWebView();
                    }
                    aJRTravelEmbedWebView2.finish();
                    return Unit.INSTANCE;
                }
            } catch (Exception e10) {
                String unused = AJRTravelEmbedWebView.this.category;
                e10.getMessage();
                L9.LNd998w lNd998wEszJ2B0a = com.travel.train.utils.SFMiYa.eszJ2B0a();
                if (lNd998wEszJ2B0a != null) {
                    AJRTravelEmbedWebView aJRTravelEmbedWebView3 = AJRTravelEmbedWebView.this;
                    lNd998wEszJ2B0a.logHawkeyeEvent(aJRTravelEmbedWebView3, p497q7.SFMiYa.CST_HELPLINE_LABEL_TRAINS, SDKConstants.EventType.ApiLog, "travel_web_view", "jsScriptLoad", "Error while downloading category: " + aJRTravelEmbedWebView3.category + " JS Script: " + e10.getMessage());
                }
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends com.paytm.utility.permission.JQAVH {
        public N1vNRFSd() {
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onDenied(Context context, ArrayList deniedPermissions) {
            Intrinsics.checkNotNullParameter(deniedPermissions, "deniedPermissions");
            super.onDenied(context, deniedPermissions);
            if (deniedPermissions.contains("android.permission.READ_SMS")) {
                AJRTravelEmbedWebView.this.fUgw8K("train_irctc_login_form_autofill_from_sms_permission_denied");
            }
        }

        @Override // com.paytm.utility.permission.JQAVH
        public void onGranted(Context context, ArrayList grantedPermissions) {
            Intrinsics.checkNotNullParameter(grantedPermissions, "grantedPermissions");
            if (grantedPermissions.contains("android.permission.READ_SMS")) {
                AJRTravelEmbedWebView.this.fUgw8K("train_irctc_login_form_autofill_from_sms_permission_granted");
                AJRTravelEmbedWebView.this.fuOP47Cb();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 {
        public RFQ3AA8() {
        }

        public static final void aXYSYCVY(boolean z10, AJRTravelEmbedWebView aJRTravelEmbedWebView) {
            PreTActivityTravelEmbedWebViewLayoutBinding preTActivityTravelEmbedWebViewLayoutBinding = null;
            if (z10) {
                com.travel.train.utils.NUIvmoc nUIvmoc = com.travel.train.utils.NUIvmoc.eszJ2B0a;
                PreTActivityTravelEmbedWebViewLayoutBinding preTActivityTravelEmbedWebViewLayoutBinding2 = aJRTravelEmbedWebView.binding;
                if (preTActivityTravelEmbedWebViewLayoutBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    preTActivityTravelEmbedWebViewLayoutBinding = preTActivityTravelEmbedWebViewLayoutBinding2;
                }
                nUIvmoc.uYRSwDm(preTActivityTravelEmbedWebViewLayoutBinding.groupTrainIrctcDetails);
                return;
            }
            com.travel.train.utils.NUIvmoc nUIvmoc2 = com.travel.train.utils.NUIvmoc.eszJ2B0a;
            PreTActivityTravelEmbedWebViewLayoutBinding preTActivityTravelEmbedWebViewLayoutBinding3 = aJRTravelEmbedWebView.binding;
            if (preTActivityTravelEmbedWebViewLayoutBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                preTActivityTravelEmbedWebViewLayoutBinding = preTActivityTravelEmbedWebViewLayoutBinding3;
            }
            nUIvmoc2.eLbhX59K(preTActivityTravelEmbedWebViewLayoutBinding.groupTrainIrctcDetails);
        }

        @JavascriptInterface
        public final void closeWebview() {
            AJRTravelEmbedWebView.this.finish();
        }

        @JavascriptInterface
        public final void pushEvents(String str) {
            if (str != null) {
                try {
                    if (str.length() == 0) {
                        return;
                    }
                    JSONObject jSONObject = new JSONObject(str);
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Iterator<String> itKeys = jSONObject.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                    AJRTravelEmbedWebView aJRTravelEmbedWebView = AJRTravelEmbedWebView.this;
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        Object objOpt = jSONObject.opt(next);
                        if (Intrinsics.areEqual(objOpt, "$source_page$")) {
                            objOpt = aJRTravelEmbedWebView.sourcePage;
                        }
                        linkedHashMap.put(next, objOpt);
                    }
                    CJRTrainUtils.z3luKc(AJRTravelEmbedWebView.this, linkedHashMap);
                } catch (Exception e10) {
                    e10.getMessage();
                }
            }
        }

        @JavascriptInterface
        public final void showOrHideIrctcOptions(final boolean z10) {
            final AJRTravelEmbedWebView aJRTravelEmbedWebView = AJRTravelEmbedWebView.this;
            aJRTravelEmbedWebView.runOnUiThread(new Runnable() { // from class: com.travel.train.activity.AL02fFI
                @Override // java.lang.Runnable
                public final void run() {
                    AJRTravelEmbedWebView.RFQ3AA8.aXYSYCVY(z10, aJRTravelEmbedWebView);
                }
            });
        }
    }

    private final void e6J7pX() {
        com.paytm.utility.permission.VVpVRy.osx7Pl0E(this, "android.permission.READ_SMS", com.paytm.utility.permission.VVpVRy.MY3jR.SMS, p497q7.SFMiYa.ORDER_TYPE_TRAVEL, "AJRTravelEmbedWebView", "train_runtime_permission", new N1vNRFSd());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void fuOP47Cb() {
        SmsItem smsItemEszJ2B0a = com.travel.train.utils.XbU7b.eszJ2B0a.eszJ2B0a(this);
        PreTActivityTravelEmbedWebViewLayoutBinding preTActivityTravelEmbedWebViewLayoutBinding = null;
        if (smsItemEszJ2B0a == null) {
            fUgw8K("train_irctc_login_form_autofill_from_sms_failed");
            PreTActivityTravelEmbedWebViewLayoutBinding preTActivityTravelEmbedWebViewLayoutBinding2 = this.binding;
            if (preTActivityTravelEmbedWebViewLayoutBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                preTActivityTravelEmbedWebViewLayoutBinding = preTActivityTravelEmbedWebViewLayoutBinding2;
            }
            CustomBannerView customBannerView = preTActivityTravelEmbedWebViewLayoutBinding.customBanner;
            String string = getString(F9.W7Cnq5.irctc_password_autofill_error_message);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            customBannerView.qLLw0g(this, string);
            return;
        }
        String strJdF33N = CJRTrainUtils.jdF33N(smsItemEszJ2B0a.getAddress(), smsItemEszJ2B0a.getBody());
        if (TextUtils.isEmpty(strJdF33N)) {
            fUgw8K("train_irctc_login_form_autofill_from_sms_failed");
            PreTActivityTravelEmbedWebViewLayoutBinding preTActivityTravelEmbedWebViewLayoutBinding3 = this.binding;
            if (preTActivityTravelEmbedWebViewLayoutBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                preTActivityTravelEmbedWebViewLayoutBinding = preTActivityTravelEmbedWebViewLayoutBinding3;
            }
            CustomBannerView customBannerView2 = preTActivityTravelEmbedWebViewLayoutBinding.customBanner;
            String string2 = getString(F9.W7Cnq5.irctc_password_autofill_error_message);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            customBannerView2.qLLw0g(this, string2);
            return;
        }
        String str = this.passwordScript;
        if (str == null || StringsKt.isBlank(str)) {
            str = null;
        }
        if (str != null) {
            fUgw8K("train_irctc_login_form_autofill_from_sms_success");
            this.irctcPassword = strJdF33N;
            String str2 = "window.__IRCTC_PASSWORD__ = " + JSONObject.quote(strJdF33N) + ";";
            WebView webView = this.webView;
            if (webView != null) {
                webView.evaluateJavascript(str2, null);
            }
            WebView webView2 = this.webView;
            if (webView2 != null) {
                webView2.evaluateJavascript(str, new ValueCallback() { // from class: com.travel.train.activity.ZTkvew3
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        AJRTravelEmbedWebView.rpQQ1bZ(this.eszJ2B0a, (String) obj);
                    }
                });
            }
        }
    }

    private final void j22Ow9vN() {
        AJRTravelEmbedWebView aJRTravelEmbedWebView;
        if (isFinishing() || this.smsReceiver != null || !com.paytm.utility.permission.VVpVRy.eLbhX59K(this, "android.permission.READ_SMS")) {
            return;
        }
        try {
            CJRSmsReceiver cJRSmsReceiver = new CJRSmsReceiver();
            cJRSmsReceiver.eszJ2B0a(this);
            IntentFilter intentFilter = new IntentFilter("android.provider.Telephony.SMS_RECEIVED");
            intentFilter.setPriority(1000);
            try {
                if (Build.VERSION.SDK_INT >= 26) {
                    aJRTravelEmbedWebView = this;
                    aJRTravelEmbedWebView.registerReceiver(cJRSmsReceiver, intentFilter, "android.permission.RECEIVE_SMS", null, 2);
                } else {
                    aJRTravelEmbedWebView = this;
                    registerReceiver(cJRSmsReceiver, intentFilter, "android.permission.RECEIVE_SMS", null);
                }
                aJRTravelEmbedWebView.smsReceiver = cJRSmsReceiver;
                p497q7.Lx1jI.cSLNcU("SmsReceiver", AJRTravelEmbedWebView.class.getSimpleName() + " : register");
            } catch (Exception e10) {
                e = e10;
                if (p497q7.Lx1jI.jAM6dcNA) {
                    e.getMessage();
                }
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    private final void lMYBjm1Z() {
        setStatusBarProperties();
        PreTActivityTravelEmbedWebViewLayoutBinding preTActivityTravelEmbedWebViewLayoutBinding = this.binding;
        if (preTActivityTravelEmbedWebViewLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            preTActivityTravelEmbedWebViewLayoutBinding = null;
        }
        preTActivityTravelEmbedWebViewLayoutBinding.flWebviewContent.addView(getLayoutInflater().inflate(F9.XbU7b.pre_t_layout_web_view, (ViewGroup) null));
        this.progressBar = (ProgressBar) preTActivityTravelEmbedWebViewLayoutBinding.flWebviewContent.findViewById(F9.N1vNRFSd.pb_loader);
        this.webView = (WebView) preTActivityTravelEmbedWebViewLayoutBinding.flWebviewContent.findViewById(F9.N1vNRFSd.webview_content);
    }

    public static final void pJRO5(AJRTravelEmbedWebView aJRTravelEmbedWebView) {
        try {
            WebView webView = aJRTravelEmbedWebView.webView;
            if (webView != null) {
                webView.destroy();
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static final Unit pLwVUFgf(AJRTravelEmbedWebView aJRTravelEmbedWebView) {
        aJRTravelEmbedWebView.j22Ow9vN();
        aJRTravelEmbedWebView.fUgw8K("train_irctc_login_form_forgot_generate_password_clicked");
        String element = com.travel.train.utils.SFMiYa.eszJ2B0a().getAppManagerStringValue("irctcForgotPasswordDeeplink", "");
        String str = aJRTravelEmbedWebView.irctcUserId;
        if (str == null || StringsKt.isBlank(str)) {
            str = null;
        }
        if (str != null) {
            Intrinsics.checkNotNullExpressionValue(element, "element");
            element = CJRTrainUtils.zDWsfFRp(element, MapsKt.mapOf(TuplesKt.to("irctcUserId", str)));
        }
        com.travel.train.utils.SFMiYa.eszJ2B0a().handleDeeplink(aJRTravelEmbedWebView, element, null);
        return Unit.INSTANCE;
    }

    public static final Unit rIHX3(AJRTravelEmbedWebView aJRTravelEmbedWebView) {
        aJRTravelEmbedWebView.fUgw8K("train_irctc_login_form_autofill_from_sms_clicked");
        if (com.paytm.utility.permission.VVpVRy.eLbhX59K(aJRTravelEmbedWebView, "android.permission.READ_SMS")) {
            aJRTravelEmbedWebView.fuOP47Cb();
        } else {
            aJRTravelEmbedWebView.e6J7pX();
        }
        return Unit.INSTANCE;
    }

    public static final Unit rVVCuD(AJRTravelEmbedWebView aJRTravelEmbedWebView) {
        aJRTravelEmbedWebView.fUgw8K("train_irctc_login_form_forgot_user_id_clicked");
        String element = com.travel.train.utils.SFMiYa.eszJ2B0a().getAppManagerStringValue("irctcForgotUserIdDeeplink", "");
        String str = aJRTravelEmbedWebView.irctcUserId;
        if (str == null || StringsKt.isBlank(str)) {
            str = null;
        }
        if (str != null) {
            Intrinsics.checkNotNullExpressionValue(element, "element");
            element = CJRTrainUtils.zDWsfFRp(element, MapsKt.mapOf(TuplesKt.to("irctcUserId", str)));
        }
        com.travel.train.utils.SFMiYa.eszJ2B0a().handleDeeplink(aJRTravelEmbedWebView, element, null);
        return Unit.INSTANCE;
    }

    public static final void rpQQ1bZ(AJRTravelEmbedWebView aJRTravelEmbedWebView, String str) {
        PreTActivityTravelEmbedWebViewLayoutBinding preTActivityTravelEmbedWebViewLayoutBinding = aJRTravelEmbedWebView.binding;
        if (preTActivityTravelEmbedWebViewLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            preTActivityTravelEmbedWebViewLayoutBinding = null;
        }
        CustomBannerView customBannerView = preTActivityTravelEmbedWebViewLayoutBinding.customBanner;
        String string = aJRTravelEmbedWebView.getString(F9.W7Cnq5.irctc_password_autofill_success_message);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        customBannerView.zPJpxWz(aJRTravelEmbedWebView, string);
    }

    private final void setStatusBarProperties() {
        if (Build.VERSION.SDK_INT < 30) {
            getWindow().getDecorView().setSystemUiVisibility(8448);
            return;
        }
        WindowInsetsController insetsController = getWindow().getInsetsController();
        if (insetsController != null) {
            insetsController.setSystemBarsAppearance(8, 8);
        }
    }

    public static final void t6vEnjR(AJRTravelEmbedWebView aJRTravelEmbedWebView, String str) {
        PreTActivityTravelEmbedWebViewLayoutBinding preTActivityTravelEmbedWebViewLayoutBinding = aJRTravelEmbedWebView.binding;
        if (preTActivityTravelEmbedWebViewLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            preTActivityTravelEmbedWebViewLayoutBinding = null;
        }
        CustomBannerView customBannerView = preTActivityTravelEmbedWebViewLayoutBinding.customBanner;
        String string = aJRTravelEmbedWebView.getString(F9.W7Cnq5.irctc_password_autofill_success_message);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        customBannerView.zPJpxWz(aJRTravelEmbedWebView, string);
    }

    public static final Unit utI2b6(AJRTravelEmbedWebView aJRTravelEmbedWebView) {
        aJRTravelEmbedWebView.getOnBackPressedDispatcher().q1ORKN();
        return Unit.INSTANCE;
    }

    private final void wF4dOnYr() {
        CJRSmsReceiver cJRSmsReceiver = this.smsReceiver;
        if (cJRSmsReceiver == null) {
            return;
        }
        try {
            unregisterReceiver(cJRSmsReceiver);
            cJRSmsReceiver.eszJ2B0a(null);
            p497q7.Lx1jI.cSLNcU("SmsReceiver", AJRTravelEmbedWebView.class.getSimpleName() + " : unregister");
        } catch (Exception e10) {
            if (p497q7.Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        } finally {
            this.smsReceiver = null;
        }
    }

    public final void dUMDR3() {
        PreTActivityTravelEmbedWebViewLayoutBinding preTActivityTravelEmbedWebViewLayoutBinding = this.binding;
        if (preTActivityTravelEmbedWebViewLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            preTActivityTravelEmbedWebViewLayoutBinding = null;
        }
        com.travel.train.utils.NUIvmoc nUIvmoc = com.travel.train.utils.NUIvmoc.eszJ2B0a;
        nUIvmoc.osx7Pl0E(preTActivityTravelEmbedWebViewLayoutBinding.includeTravelToolbar.ivArrow, new Function0() { // from class: com.travel.train.activity.CWlPQz9u
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AJRTravelEmbedWebView.utI2b6(this.njNibPNp);
            }
        });
        nUIvmoc.osx7Pl0E(preTActivityTravelEmbedWebViewLayoutBinding.clAutofillIrctcPassword, new Function0() { // from class: com.travel.train.activity.BgOcqi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AJRTravelEmbedWebView.rIHX3(this.njNibPNp);
            }
        });
        nUIvmoc.osx7Pl0E(preTActivityTravelEmbedWebViewLayoutBinding.tvForgetIrctcId, new Function0() { // from class: com.travel.train.activity.FsJiNjAN
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AJRTravelEmbedWebView.rVVCuD(this.njNibPNp);
            }
        });
        nUIvmoc.osx7Pl0E(preTActivityTravelEmbedWebViewLayoutBinding.tvGenerateNewPassword, new Function0() { // from class: com.travel.train.activity.Kuh1mAB7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AJRTravelEmbedWebView.pLwVUFgf(this.njNibPNp);
            }
        });
    }

    public final void fUgw8K(String eventAction) {
        CJRTrainUtils.ceTXybVl("train_traveller_details", null, null, null, null, null, this.sourcePage, eventAction, "/trains/traveller-details", this, null);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0029  */
    public final void iKLSkMU1() {
        String deeplink;
        Intent intent = getIntent();
        Serializable serializableExtra = intent != null ? intent.getSerializableExtra("extra_home_data") : null;
        CJRHomePageItem cJRHomePageItem = serializableExtra instanceof CJRHomePageItem ? (CJRHomePageItem) serializableExtra : null;
        if (cJRHomePageItem == null) {
            return;
        }
        String url = cJRHomePageItem.getURL();
        if (url == null) {
            deeplink = cJRHomePageItem.getDeeplink();
        } else {
            deeplink = url.length() > 0 ? url : null;
            if (deeplink == null) {
                deeplink = cJRHomePageItem.getDeeplink();
            }
        }
        if (deeplink == null || deeplink.length() == 0) {
            return;
        }
        Uri uri = Uri.parse(deeplink);
        String queryParameter = uri.getQueryParameter("cat");
        this.category = queryParameter;
        if (queryParameter != null && queryParameter.length() != 0) {
            L9.LNd998w lNd998wEszJ2B0a = com.travel.train.utils.SFMiYa.eszJ2B0a();
            if (lNd998wEszJ2B0a == null) {
                return;
            } else {
                this.jsUrl = lNd998wEszJ2B0a.getAppManagerStringValue(this.category, "");
            }
        }
        this.sourcePage = uri.getQueryParameter("source_page");
        this.irctcUserId = uri.getQueryParameter("irctcUserId");
    }

    public final void initWebView() {
        WebView webView = this.webView;
        if (webView != null) {
            WebSettings settings = webView.getSettings();
            settings.setBuiltInZoomControls(true);
            settings.setJavaScriptEnabled(true);
            settings.setDomStorageEnabled(true);
            settings.setTextZoom(100);
            settings.setCacheMode(2);
            settings.setMixedContentMode(0);
            settings.setLoadWithOverviewMode(true);
            settings.setMediaPlaybackRequiresUserGesture(false);
            webView.addJavascriptInterface(new RFQ3AA8(), "AndroidBridge");
            webView.setWebViewClient(new AAnYcst());
            webView.setLayerType(2, null);
            String str = this.webViewUrl;
            Intrinsics.checkNotNull(str);
            webView.loadUrl(str);
        }
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        PreTActivityTravelEmbedWebViewLayoutBinding preTActivityTravelEmbedWebViewLayoutBindingInflate = PreTActivityTravelEmbedWebViewLayoutBinding.inflate(getLayoutInflater());
        this.binding = preTActivityTravelEmbedWebViewLayoutBindingInflate;
        if (preTActivityTravelEmbedWebViewLayoutBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            preTActivityTravelEmbedWebViewLayoutBindingInflate = null;
        }
        setContentView(preTActivityTravelEmbedWebViewLayoutBindingInflate.getRoot());
        iKLSkMU1();
        String str = this.jsUrl;
        if (str == null || str.length() == 0) {
            finish();
            return;
        }
        lMYBjm1Z();
        dUMDR3();
        kotlinx.coroutines.Lx1jI.zDWsfFRp(kotlinx.coroutines.YcaGN.eszJ2B0a(Q5YIo.eLbhX59K()), null, null, new LNd998w(null), 3, null);
    }

    @Override // net.one97.paytm.activity.PaytmActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        WebView webView = this.webView;
        if (webView != null) {
            webView.postDelayed(new Runnable() { // from class: com.travel.train.activity.YcaGN
                @Override // java.lang.Runnable
                public final void run() {
                    AJRTravelEmbedWebView.pJRO5(this.njNibPNp);
                }
            }, 1000L);
        }
        wF4dOnYr();
        super.onDestroy();
    }

    @Override // L9.AAnYcst
    public void onSmsReceived(String from, String msgBody) {
        String strJdF33N = CJRTrainUtils.jdF33N(from, msgBody);
        PreTActivityTravelEmbedWebViewLayoutBinding preTActivityTravelEmbedWebViewLayoutBinding = null;
        if (TextUtils.isEmpty(strJdF33N)) {
            fUgw8K("train_irctc_login_form_autofill_from_sms_failed");
            PreTActivityTravelEmbedWebViewLayoutBinding preTActivityTravelEmbedWebViewLayoutBinding2 = this.binding;
            if (preTActivityTravelEmbedWebViewLayoutBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                preTActivityTravelEmbedWebViewLayoutBinding = preTActivityTravelEmbedWebViewLayoutBinding2;
            }
            CustomBannerView customBannerView = preTActivityTravelEmbedWebViewLayoutBinding.customBanner;
            String string = getString(F9.W7Cnq5.irctc_password_autofill_error_message);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            customBannerView.qLLw0g(this, string);
            return;
        }
        String str = this.passwordScript;
        if (str == null || StringsKt.isBlank(str)) {
            str = null;
        }
        if (str != null) {
            fUgw8K("train_irctc_login_form_autofill_from_sms_success");
            this.irctcPassword = strJdF33N;
            String str2 = "window.__IRCTC_PASSWORD__ = " + JSONObject.quote(strJdF33N) + ";";
            WebView webView = this.webView;
            if (webView != null) {
                webView.evaluateJavascript(str2, null);
            }
            WebView webView2 = this.webView;
            if (webView2 != null) {
                webView2.evaluateJavascript(str, new ValueCallback() { // from class: com.travel.train.activity.ECK8f
                    @Override // android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        AJRTravelEmbedWebView.t6vEnjR(this.eszJ2B0a, (String) obj);
                    }
                });
            }
        }
    }

    public final void vuQglJb(String title) {
        PreTActivityTravelEmbedWebViewLayoutBinding preTActivityTravelEmbedWebViewLayoutBinding = this.binding;
        if (preTActivityTravelEmbedWebViewLayoutBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            preTActivityTravelEmbedWebViewLayoutBinding = null;
        }
        AppCompatTextView appCompatTextView = preTActivityTravelEmbedWebViewLayoutBinding.includeTravelToolbar.tvTitle;
        String str = this.webViewTitle;
        if (str != null && !StringsKt.isBlank(str)) {
            title = this.webViewTitle;
        }
        appCompatTextView.setText(title);
    }
}
