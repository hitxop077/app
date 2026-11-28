package net.one97.paytm.phoenix.core.web;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebStorage;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import net.one97.paytm.phoenix.PhoenixManager;
import net.one97.paytm.phoenix.api.H5Event;
import net.one97.paytm.phoenix.data.AlertDialogDetails;
import net.one97.paytm.phoenix.provider.PhoenixDomainControlPermissionProvider;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import net.one97.paytm.phoenix.util.YcaGN;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class NUIvmoc extends WebChromeClient {
    public final Pi.MY3jR aXYSYCVY;
    public FragmentActivity dUI84;
    public final Ji.MY3jR eLbhX59K;
    public final WebView eszJ2B0a;
    public WebChromeClient.CustomViewCallback ivfTYNl;
    public final Lazy oZ7qYn;
    public int osx7Pl0E;
    public final Lazy rjljd6i;
    public View zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class AAnYcst extends WebViewClient {
        public final /* synthetic */ NUIvmoc aXYSYCVY;
        public final /* synthetic */ Dialog eLbhX59K;
        public final /* synthetic */ LottieAnimationView eszJ2B0a;

        public AAnYcst(LottieAnimationView lottieAnimationView, NUIvmoc nUIvmoc, Dialog dialog) {
            this.eszJ2B0a = lottieAnimationView;
            this.aXYSYCVY = nUIvmoc;
            this.eLbhX59K = dialog;
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            YcaGN.eszJ2B0a.eszJ2B0a("PhoenixWebChromeClient--MultiWindow", "onPageFinished. URL: " + str);
            super.onPageFinished(webView, str);
            LottieAnimationView lottieAnimationView = this.eszJ2B0a;
            if (lottieAnimationView != null) {
                lottieAnimationView.cancelAnimation();
            }
            this.eszJ2B0a.setVisibility(8);
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            YcaGN.eszJ2B0a.eszJ2B0a("PhoenixWebChromeClient--MultiWindow", "onPageStarted. URL: " + str);
            super.onPageStarted(webView, str, bitmap);
            LottieAnimationView lottieAnimationView = this.eszJ2B0a;
            if (lottieAnimationView != null) {
                lottieAnimationView.playAnimation();
            }
            LottieAnimationView lottieAnimationView2 = this.eszJ2B0a;
            if (lottieAnimationView2 != null) {
                lottieAnimationView2.setVisibility(0);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            YcaGN ycaGN = YcaGN.eszJ2B0a;
            ycaGN.eszJ2B0a("PhoenixWebChromeClient--MultiWindow", "onReceivedError: url: " + (webResourceRequest != null ? webResourceRequest.getUrl() : null));
            ycaGN.eszJ2B0a("PhoenixWebChromeClient--MultiWindow", "onReceivedError: errorCode: " + (webResourceError != null ? Integer.valueOf(webResourceError.getErrorCode()) : null));
            ycaGN.eszJ2B0a("PhoenixWebChromeClient--MultiWindow", "onReceivedError: errorDescription: " + ((Object) (webResourceError != null ? webResourceError.getDescription() : null)));
            super.onReceivedError(webView, webResourceRequest, webResourceError);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            Uri url;
            YcaGN ycaGN = YcaGN.eszJ2B0a;
            String string = null;
            ycaGN.eszJ2B0a("PhoenixWebChromeClient--MultiWindow", "shouldOverrideUrlLoading. URL: " + (webResourceRequest != null ? webResourceRequest.getUrl() : null));
            if (webResourceRequest != null && (url = webResourceRequest.getUrl()) != null) {
                string = url.toString();
            }
            ycaGN.eszJ2B0a("PhoenixWebChromeClient", "request.url: " + string);
            if (string == null || !new Regex("^(?:https?://)?(?:www\\.)?(?:youtube\\.com|youtu\\.be)/.*").matches(string)) {
                return PhoenixCommonUtils.eszJ2B0a.wZvYQ(string, this.aXYSYCVY.uTIfLNK0().fk0tr(), (PhoenixDomainControlPermissionProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixDomainControlPermissionProvider.class.getName()), this.aXYSYCVY.qLLw0g().q1ORKN().getContainerActivity());
            }
            FragmentActivity fragmentActivity = this.aXYSYCVY.dUI84;
            if (fragmentActivity != null) {
                Si.MY3jR.yxejkub(fragmentActivity, string);
            }
            Si.MY3jR.aXYSYCVY(this.eLbhX59K, this.aXYSYCVY.dUI84);
            ycaGN.eszJ2B0a("PhoenixWebChromeClient--MultiWindow", "youtube regex matches, dismiss the dialog");
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public interface MY3jR {
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class RFQ3AA8 extends WebChromeClient {
        public final /* synthetic */ NUIvmoc aXYSYCVY;
        public final /* synthetic */ Dialog eszJ2B0a;

        public RFQ3AA8(Dialog dialog, NUIvmoc nUIvmoc) {
            this.eszJ2B0a = dialog;
            this.aXYSYCVY = nUIvmoc;
        }

        @Override // android.webkit.WebChromeClient
        public void onCloseWindow(WebView webView) {
            YcaGN.eszJ2B0a.eszJ2B0a("PhoenixWebChromeClient--MultiWindow", "onCloseWindow");
            Si.MY3jR.aXYSYCVY(this.eszJ2B0a, this.aXYSYCVY.dUI84);
        }
    }

    public NUIvmoc(WebView webView, Pi.MY3jR archServiceProviderImpl, Ji.MY3jR phoenixWebViewLifecycle) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(archServiceProviderImpl, "archServiceProviderImpl");
        Intrinsics.checkNotNullParameter(phoenixWebViewLifecycle, "phoenixWebViewLifecycle");
        this.eszJ2B0a = webView;
        this.aXYSYCVY = archServiceProviderImpl;
        this.eLbhX59K = phoenixWebViewLifecycle;
        this.dUI84 = archServiceProviderImpl.q1ORKN().getContainerActivity();
        this.oZ7qYn = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.core.web.Lx1jI
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NUIvmoc.oyaOvpOs(this.njNibPNp);
            }
        });
        this.rjljd6i = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.core.web.Bv3FS
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NUIvmoc.zPJpxWz(this.njNibPNp);
            }
        });
    }

    public static final Unit jAM6dcNA(JsResult jsResult) {
        if (jsResult != null) {
            jsResult.confirm();
        }
        return Unit.INSTANCE;
    }

    public static final Unit mTWLV(JsResult jsResult) {
        if (jsResult != null) {
            jsResult.cancel();
        }
        return Unit.INSTANCE;
    }

    public static final Yi.O5Z56VT6.MY3jR oyaOvpOs(NUIvmoc nUIvmoc) {
        return nUIvmoc.aXYSYCVY.dUI84().q1ORKN();
    }

    public static final Unit rJCQt16(JsResult jsResult) {
        if (jsResult != null) {
            jsResult.cancel();
        }
        return Unit.INSTANCE;
    }

    public static final void rtsRj(NUIvmoc nUIvmoc) {
        nUIvmoc.aXYSYCVY.oZ7qYn().osx7Pl0E().deleteObservers();
        nUIvmoc.aXYSYCVY.dUI84().myMyVU("onReceivedTitle");
        nUIvmoc.aXYSYCVY.dUI84().oyaOvpOs("onReceivedTitle");
    }

    public static final Unit uYRSwDm(JsResult jsResult) {
        if (jsResult != null) {
            jsResult.confirm();
        }
        return Unit.INSTANCE;
    }

    public static final Unit yxejkub(JsResult jsResult) {
        if (jsResult != null) {
            jsResult.cancel();
        }
        return Unit.INSTANCE;
    }

    public static final String zPJpxWz(NUIvmoc nUIvmoc) {
        String strWZvYQ = nUIvmoc.uTIfLNK0().wZvYQ();
        return strWZvYQ == null ? "" : strWZvYQ;
    }

    @Override // android.webkit.WebChromeClient
    public Bitmap getDefaultVideoPoster() {
        YcaGN.eszJ2B0a.eszJ2B0a("getDefaultVideoPoster", "getDefaultVideoPoster called");
        return Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
    }

    @Override // android.webkit.WebChromeClient
    public void getVisitedHistory(ValueCallback valueCallback) {
        super.getVisitedHistory(valueCallback);
    }

    public final void n84TFkA9(WebView webView) {
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setSupportMultipleWindows(true);
        settings.setUseWideViewPort(false);
    }

    @Override // android.webkit.WebChromeClient
    public void onCloseWindow(WebView webView) {
        YcaGN.eszJ2B0a.eszJ2B0a("MultiWindow", "onCloseWindow WebView:" + webView);
        this.aXYSYCVY.dUI84().rtsRj(true);
        super.onCloseWindow(webView);
    }

    @Override // android.webkit.WebChromeClient
    public void onConsoleMessage(String str, int i10, String str2) {
        super.onConsoleMessage(str, i10, str2);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onCreateWindow(WebView webView, boolean z10, boolean z11, Message message) {
        try {
            YcaGN.eszJ2B0a.eszJ2B0a("PhoenixWebChromeClient--MultiWindow", "onCreateWindow WebView:" + webView + " | isDialog:" + z10 + " | isUserGesture:" + z11 + " | resultMsg:" + message);
            if (this.dUI84 == null) {
                return false;
            }
            FragmentActivity fragmentActivity = this.dUI84;
            Intrinsics.checkNotNull(fragmentActivity);
            WebView webView2 = new WebView(fragmentActivity);
            n84TFkA9(webView2);
            FragmentActivity fragmentActivity2 = this.dUI84;
            Intrinsics.checkNotNull(fragmentActivity2);
            if (!fragmentActivity2.isFinishing()) {
                FragmentActivity fragmentActivity3 = this.dUI84;
                Intrinsics.checkNotNull(fragmentActivity3);
                Dialog dialog = new Dialog(fragmentActivity3, net.one97.paytm.phoenix.H8UuVVi.MyMultiWindowDialogTheme);
                dialog.setContentView(net.one97.paytm.phoenix.JmXmcSi.layout_multiwindow_dialog);
                RelativeLayout relativeLayout = (RelativeLayout) dialog.findViewById(net.one97.paytm.phoenix.AXWzg4r.layout_webview_multiwindow);
                LottieAnimationView lottieAnimationView = (LottieAnimationView) dialog.findViewById(net.one97.paytm.phoenix.AXWzg4r.lottie_animation);
                relativeLayout.addView(webView2, new LinearLayout.LayoutParams(-1, -1));
                if (lottieAnimationView != null) {
                    lottieAnimationView.setAnimation("Payments-Loader.json");
                }
                if (lottieAnimationView != null) {
                    lottieAnimationView.loop(true);
                }
                dialog.show();
                webView2.setWebViewClient(new AAnYcst(lottieAnimationView, this, dialog));
                webView2.setWebChromeClient(new RFQ3AA8(dialog, this));
            }
            Object obj = message != null ? message.obj : null;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.webkit.WebView.WebViewTransport");
            ((WebView.WebViewTransport) obj).setWebView(webView2);
            message.sendToTarget();
            return true;
        } catch (Exception e10) {
            YcaGN.eszJ2B0a.eszJ2B0a("MultiWindow", "onCreateWindow:" + e10);
            return false;
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onExceededDatabaseQuota(String str, String str2, long j10, long j11, long j12, WebStorage.QuotaUpdater quotaUpdater) {
        super.onExceededDatabaseQuota(str, str2, j10, j11, j12, quotaUpdater);
    }

    @Override // android.webkit.WebChromeClient
    public void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        if (callback != null) {
            callback.invoke(str, true, false);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onHideCustomView() {
        Window window;
        View decorView;
        Window window2;
        YcaGN.eszJ2B0a.eszJ2B0a("PhoenixWebChromeClient--CustomView", "onHideCustomView");
        this.aXYSYCVY.dUI84().osx7Pl0E(false);
        FragmentActivity fragmentActivity = this.dUI84;
        View decorView2 = (fragmentActivity == null || (window2 = fragmentActivity.getWindow()) == null) ? null : window2.getDecorView();
        Intrinsics.checkNotNull(decorView2, "null cannot be cast to non-null type android.widget.FrameLayout");
        ((FrameLayout) decorView2).removeView(this.zDWsfFRp);
        this.zDWsfFRp = null;
        FragmentActivity fragmentActivity2 = this.dUI84;
        if (fragmentActivity2 != null && (window = fragmentActivity2.getWindow()) != null && (decorView = window.getDecorView()) != null) {
            decorView.setSystemUiVisibility(this.osx7Pl0E);
        }
        WebChromeClient.CustomViewCallback customViewCallback = this.ivfTYNl;
        if (customViewCallback != null) {
            customViewCallback.onCustomViewHidden();
        }
        this.ivfTYNl = null;
        this.eszJ2B0a.clearFocus();
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsAlert(WebView webView, String str, String str2, final JsResult jsResult) {
        if (str2 == null) {
            return true;
        }
        this.aXYSYCVY.dUI84().z3luKc(new AlertDialogDetails(null, str2, null, null, false, false, new Function0() { // from class: net.one97.paytm.phoenix.core.web.VI3TfJlk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NUIvmoc.uYRSwDm(jsResult);
            }
        }, false, null, new Function0() { // from class: net.one97.paytm.phoenix.core.web.Gyx10a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NUIvmoc.yxejkub(jsResult);
            }
        }, 445, null));
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsBeforeUnload(WebView webView, String str, String str2, JsResult jsResult) {
        return super.onJsBeforeUnload(webView, str, str2, jsResult);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsConfirm(WebView webView, String str, String str2, final JsResult jsResult) {
        String string;
        String string2;
        net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84 = this.aXYSYCVY.dUI84();
        String str3 = str2 == null ? "" : str2;
        String str4 = uTIfLNK0().wtGiK9b() + " says:";
        FragmentActivity containerActivity = this.aXYSYCVY.q1ORKN().getContainerActivity();
        if (containerActivity == null || (string = containerActivity.getString(net.one97.paytm.phoenix.XR9Xco.f3991ok)) == null) {
            string = "OK";
        }
        String str5 = string;
        FragmentActivity containerActivity2 = this.aXYSYCVY.q1ORKN().getContainerActivity();
        if (containerActivity2 == null || (string2 = containerActivity2.getString(net.one97.paytm.phoenix.XR9Xco.cancel)) == null) {
            string2 = "Cancel";
        }
        mY3jRDUI84.z3luKc(new AlertDialogDetails(str4, str3, str5, string2, false, false, new Function0() { // from class: net.one97.paytm.phoenix.core.web.VVpVRy
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NUIvmoc.jAM6dcNA(jsResult);
            }
        }, true, new Function0() { // from class: net.one97.paytm.phoenix.core.web.SFMiYa
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NUIvmoc.mTWLV(jsResult);
            }
        }, new Function0() { // from class: net.one97.paytm.phoenix.core.web.U080F
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NUIvmoc.rJCQt16(jsResult);
            }
        }, 48, null));
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        return super.onJsPrompt(webView, str, str2, str3, jsPromptResult);
    }

    @Override // android.webkit.WebChromeClient
    public void onPermissionRequest(PermissionRequest permissionRequest) {
        if (permissionRequest == null) {
            super.onPermissionRequest(permissionRequest);
        } else {
            permissionRequest.grant(permissionRequest.getResources());
            YcaGN.eszJ2B0a.aXYSYCVY("onPermissionRequest", "Permission Granted");
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
        super.onPermissionRequestCanceled(permissionRequest);
        YcaGN.eszJ2B0a.aXYSYCVY("onPermissionRequestCanceled", "Permission Denied");
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i10) {
        YcaGN.eszJ2B0a.ivfTYNl("PhoenixWebChromeClient", "onProgressChanged: " + i10);
        Ji.MY3jR mY3jR = this.eLbhX59K;
        if (mY3jR != null) {
            mY3jR.oZ7qYn(i10);
        }
        super.onProgressChanged(webView, i10);
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedIcon(WebView webView, Bitmap bitmap) {
        super.onReceivedIcon(webView, bitmap);
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedTitle(WebView webView, String str) throws JSONException {
        Intent intent;
        Bundle extras;
        super.onReceivedTitle(webView, str);
        if (!uTIfLNK0().sxIF4R1()) {
            uTIfLNK0().e0iijGfH(true);
            PhoenixCommonUtils.eszJ2B0a.gGesuy64("onReceivedTitle");
            if (webView != null) {
                webView.postDelayed(new Runnable() { // from class: net.one97.paytm.phoenix.core.web.JQAVH
                    @Override // java.lang.Runnable
                    public final void run() {
                        NUIvmoc.rtsRj(this.njNibPNp);
                    }
                }, 10L);
            }
        }
        FragmentActivity fragmentActivity = this.dUI84;
        String string = (fragmentActivity == null || (intent = fragmentActivity.getIntent()) == null || (extras = intent.getExtras()) == null) ? null : extras.getString("appIconUrl");
        YcaGN.eszJ2B0a.eszJ2B0a("onReceivedTitle", "onReceivedTitle title: " + str + " default title: " + q1ORKN() + " title bar app icon: " + string);
        if (TextUtils.isEmpty(string) && TextUtils.isEmpty(q1ORKN())) {
            if (!Intrinsics.areEqual(uTIfLNK0().e13FQ6(), Boolean.TRUE)) {
                if (uTIfLNK0().gA0EO()) {
                    str = "Paytm";
                } else if (uTIfLNK0().gA0EO()) {
                    str = null;
                }
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("title", str);
            jSONObject.put("isResultRequired", false);
            if (this.dUI84 != null) {
                net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.eszJ2B0a().aXYSYCVY(new H5Event("setTitle", p497q7.SFMiYa.CST_CTA_CALL_ACTION, jSONObject, null, false, 24, null), this.aXYSYCVY);
            }
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedTouchIconUrl(WebView webView, String str, boolean z10) {
        super.onReceivedTouchIconUrl(webView, str, z10);
    }

    @Override // android.webkit.WebChromeClient
    public void onRequestFocus(WebView webView) {
        super.onRequestFocus(webView);
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        Window window;
        View decorView;
        Window window2;
        Window window3;
        Window window4;
        View decorView2;
        YcaGN.eszJ2B0a.eszJ2B0a("PhoenixWebChromeClient--CustomView", "onShowCustomView");
        if (this.zDWsfFRp != null) {
            onHideCustomView();
            return;
        }
        this.zDWsfFRp = view;
        FragmentActivity fragmentActivity = this.dUI84;
        if (fragmentActivity != null && (window4 = fragmentActivity.getWindow()) != null && (decorView2 = window4.getDecorView()) != null) {
            decorView2.getSystemUiVisibility();
        }
        this.ivfTYNl = customViewCallback;
        FragmentActivity fragmentActivity2 = this.dUI84;
        View decorView3 = (fragmentActivity2 == null || (window3 = fragmentActivity2.getWindow()) == null) ? null : window3.getDecorView();
        Intrinsics.checkNotNull(decorView3, "null cannot be cast to non-null type android.widget.FrameLayout");
        ((FrameLayout) decorView3).addView(this.zDWsfFRp, new FrameLayout.LayoutParams(-1, -1));
        if (Build.VERSION.SDK_INT >= 30) {
            FragmentActivity fragmentActivity3 = this.dUI84;
            if (fragmentActivity3 != null && (window2 = fragmentActivity3.getWindow()) != null) {
                window2.setDecorFitsSystemWindows(false);
            }
        } else {
            FragmentActivity fragmentActivity4 = this.dUI84;
            if (fragmentActivity4 != null && (window = fragmentActivity4.getWindow()) != null && (decorView = window.getDecorView()) != null) {
                decorView.setSystemUiVisibility(3846);
            }
        }
        this.aXYSYCVY.dUI84().osx7Pl0E(true);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        PhoenixManager.INSTANCE.getPhoenixOnShowFileChooser();
        if (this.dUI84 != null) {
            return new net.one97.paytm.phoenix.manager.N1vNRFSd(this.aXYSYCVY.q1ORKN(), this.aXYSYCVY.dUI84(), fileChooserParams, this.aXYSYCVY.eszJ2B0a(), valueCallback, this.aXYSYCVY.eLbhX59K(), null, 64, null).rjljd6i();
        }
        return false;
    }

    public final String q1ORKN() {
        return (String) this.rjljd6i.getValue();
    }

    public final Pi.MY3jR qLLw0g() {
        return this.aXYSYCVY;
    }

    public final Yi.O5Z56VT6.MY3jR uTIfLNK0() {
        return (Yi.O5Z56VT6.MY3jR) this.oZ7qYn.getValue();
    }

    @Override // android.webkit.WebChromeClient
    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        return super.onConsoleMessage(consoleMessage);
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(View view, int i10, WebChromeClient.CustomViewCallback customViewCallback) {
        super.onShowCustomView(view, i10, customViewCallback);
    }
}
