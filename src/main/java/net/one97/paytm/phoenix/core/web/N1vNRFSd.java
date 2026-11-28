package net.one97.paytm.phoenix.core.web;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.WebSettings;
import android.webkit.WebView;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.orflow.promo.utils.Constants;
import net.one97.paytm.phoenix.PhoenixManager;
import net.one97.paytm.phoenix.analytics.PhoenixLaunchAnalytics;
import net.one97.paytm.phoenix.data.WebPdfModel;
import net.one97.paytm.phoenix.helper.PhoenixDownloadManagerHelper;
import net.one97.paytm.phoenix.provider.PhoenixAnalyticsEventProvider;
import net.one97.paytm.phoenix.util.CWlPQz9u;
import net.one97.paytm.phoenix.util.O0DWnU;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import net.one97.paytm.phoenix.util.PhoenixConfigUtils;
import net.one97.paytm.phoenix.util.UvR31Td;
import net.one97.paytm.phoenix.util.YcaGN;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class N1vNRFSd implements androidx.lifecycle.N1vNRFSd {
    public final Lazy dNE3s;
    public final Xi.LNd998w fdmP9GD;
    public final net.one97.paytm.phoenix.domainLayer.RFQ3AA8 gmzPK;
    public final Lazy i2VlO;
    public final PhoenixLaunchAnalytics njNibPNp;
    public IMpOqqn pz7TsV;
    public final WebView vo5p9AUA;
    public boolean vskcqLTQ;
    public final Pi.MY3jR xINpNt2d;
    public final Ji.MY3jR zYD7SXW6;

    public N1vNRFSd(PhoenixLaunchAnalytics phoenixLaunchAnalytics, WebView webView, net.one97.paytm.phoenix.domainLayer.RFQ3AA8 phoenixContainerMediator, Ji.MY3jR phoenixWebViewLifecycle, Pi.MY3jR phoenixArchServiceProviderImpl, Xi.LNd998w phoenixProvidersRepository) {
        Intrinsics.checkNotNullParameter(phoenixLaunchAnalytics, "phoenixLaunchAnalytics");
        Intrinsics.checkNotNullParameter(phoenixContainerMediator, "phoenixContainerMediator");
        Intrinsics.checkNotNullParameter(phoenixWebViewLifecycle, "phoenixWebViewLifecycle");
        Intrinsics.checkNotNullParameter(phoenixArchServiceProviderImpl, "phoenixArchServiceProviderImpl");
        Intrinsics.checkNotNullParameter(phoenixProvidersRepository, "phoenixProvidersRepository");
        this.njNibPNp = phoenixLaunchAnalytics;
        this.vo5p9AUA = webView;
        this.gmzPK = phoenixContainerMediator;
        this.zYD7SXW6 = phoenixWebViewLifecycle;
        this.xINpNt2d = phoenixArchServiceProviderImpl;
        this.fdmP9GD = phoenixProvidersRepository;
        this.dNE3s = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.core.web.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return N1vNRFSd.sMxPLer(this.njNibPNp);
            }
        });
        this.i2VlO = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.core.web.AAnYcst
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return N1vNRFSd.c1pvtY();
            }
        });
    }

    public static final Si.GU39Hcg c1pvtY() {
        return new Si.GU39Hcg();
    }

    public static final void jdF33N(N1vNRFSd n1vNRFSd, String str, String str2, String str3, String str4, long j10) throws JSONException {
        PhoenixDownloadManagerHelper phoenixDownloadManagerHelper = new PhoenixDownloadManagerHelper(n1vNRFSd.xINpNt2d);
        Intrinsics.checkNotNull(str);
        Intrinsics.checkNotNull(str4);
        phoenixDownloadManagerHelper.rJCQt16(str, str4);
    }

    public static final Yi.O5Z56VT6.MY3jR sMxPLer(N1vNRFSd n1vNRFSd) {
        return n1vNRFSd.gmzPK.q1ORKN();
    }

    public static final boolean z3luKc(View view) {
        return true;
    }

    private final void zPJpxWz() {
        WebView webViewRJCQt16;
        WebView webViewRJCQt17;
        if (rJCQt16() == null || !uTIfLNK0().bJd1xA() || (webViewRJCQt16 = rJCQt16()) == null || !webViewRJCQt16.hasFocus() || (webViewRJCQt17 = rJCQt16()) == null) {
            return;
        }
        webViewRJCQt17.clearFocus();
    }

    public void bsO5Vo(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        WebView webViewRJCQt16 = rJCQt16();
        mTWLV().rJCQt16();
        if (webViewRJCQt16 != null) {
            webViewRJCQt16.loadUrl(url);
        }
    }

    public final void ceTXybVl() {
        nyeBEo(new IMpOqqn(this.xINpNt2d, yxejkub(), this.zYD7SXW6));
        WebView webViewRJCQt16 = rJCQt16();
        if (webViewRJCQt16 != null) {
            webViewRJCQt16.setWebViewClient(mTWLV());
        }
    }

    public final void d3penA(boolean z10) {
        if (z10) {
            WebView webViewRJCQt16 = rJCQt16();
            if (webViewRJCQt16 != null) {
                webViewRJCQt16.setVisibility(0);
                return;
            }
            return;
        }
        WebView webViewRJCQt17 = rJCQt16();
        if (webViewRJCQt17 != null) {
            webViewRJCQt17.setVisibility(8);
        }
    }

    public final void dUI84() {
        Map mapAXYSYCVY = net.one97.paytm.phoenix.util.AXWzg4r.eszJ2B0a.aXYSYCVY();
        if (mapAXYSYCVY != null) {
            for (Map.Entry entry : mapAXYSYCVY.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                WebView webViewRJCQt16 = rJCQt16();
                if (webViewRJCQt16 != null) {
                    webViewRJCQt16.addJavascriptInterface(value, str);
                }
            }
        }
    }

    public final void eImdmIyv() {
        if (rJCQt16() == null) {
            return;
        }
        YcaGN.eszJ2B0a.eszJ2B0a("PhoenixListenerBridge", "web view bridge destroyed");
        if (!ysf3a8.N1vNRFSd.eszJ2B0a("WEB_MESSAGE_LISTENER") || !Xi.AAnYcst.eszJ2B0a.oZ7qYn()) {
            WebView webViewRJCQt16 = rJCQt16();
            if (webViewRJCQt16 != null) {
                webViewRJCQt16.removeJavascriptInterface("PhoenixNativeBridge");
                return;
            }
            return;
        }
        try {
            WebView webViewRJCQt17 = rJCQt16();
            if (webViewRJCQt17 != null) {
                ysf3a8.LNd998w.oZ7qYn(webViewRJCQt17, "PhoenixListenerBridge");
                Unit unit = Unit.INSTANCE;
            }
        } catch (Exception unused) {
            WebView webViewRJCQt18 = rJCQt16();
            if (webViewRJCQt18 != null) {
                webViewRJCQt18.removeJavascriptInterface("PhoenixNativeBridge");
                Unit unit2 = Unit.INSTANCE;
            }
        }
    }

    public final void eTQUrp(boolean z10) {
        WebSettings settings;
        WebView webViewRJCQt16 = rJCQt16();
        if (webViewRJCQt16 == null || (settings = webViewRJCQt16.getSettings()) == null) {
            return;
        }
        settings.setMediaPlaybackRequiresUserGesture(z10);
    }

    public final void egsKh() {
        WebView webViewRJCQt16 = rJCQt16();
        if (webViewRJCQt16 != null) {
            webViewRJCQt16.setWebChromeClient(new NUIvmoc(webViewRJCQt16, this.xINpNt2d, this.zYD7SXW6));
        }
    }

    public final void fk0tr() {
        WebView webViewRJCQt16;
        d3penA(true);
        WebView webViewRJCQt17 = rJCQt16();
        if (webViewRJCQt17 != null) {
            webViewRJCQt17.setFilterTouchesWhenObscured(true);
        }
        if (uTIfLNK0().bJd1xA() && (webViewRJCQt16 = rJCQt16()) != null) {
            webViewRJCQt16.requestFocus(SFConstants.STATIC_COMBO_48_RATIO_WIDTH);
        }
        if (uTIfLNK0().oqgjooY()) {
            WebView webViewRJCQt18 = rJCQt16();
            if (webViewRJCQt18 != null) {
                webViewRJCQt18.setOnLongClickListener(new View.OnLongClickListener() { // from class: net.one97.paytm.phoenix.core.web.RFQ3AA8
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        return N1vNRFSd.z3luKc(view);
                    }
                });
            }
            WebView webViewRJCQt19 = rJCQt16();
            if (webViewRJCQt19 != null) {
                webViewRJCQt19.setLongClickable(false);
            }
        }
    }

    public final Integer jAM6dcNA() {
        WebView webViewRJCQt16 = rJCQt16();
        if (webViewRJCQt16 != null) {
            return Integer.valueOf(webViewRJCQt16.getVisibility());
        }
        return null;
    }

    public final void mK94T() {
        WebView webViewRJCQt16;
        WebView webViewRJCQt17 = rJCQt16();
        if (webViewRJCQt17 == null || webViewRJCQt17.getVisibility() != 0 || (webViewRJCQt16 = rJCQt16()) == null) {
            return;
        }
        webViewRJCQt16.scrollTo(0, 0);
    }

    public final IMpOqqn mTWLV() {
        IMpOqqn iMpOqqn = this.pz7TsV;
        if (iMpOqqn != null) {
            return iMpOqqn;
        }
        Intrinsics.throwUninitializedPropertyAccessException("phoenixWebViewClient");
        return null;
    }

    public final void n84TFkA9() {
        if (rJCQt16() == null) {
            return;
        }
        if (uTIfLNK0().akPTh9t()) {
            uTIfLNK0().e0iijGfH(true);
            return;
        }
        if (!Xi.AAnYcst.eszJ2B0a.oZ7qYn()) {
            osx7Pl0E();
            yxejkub().oqgjooY(false, "ENABLED_FROM_FIREBASE_FALSE");
            YcaGN.eszJ2B0a.eszJ2B0a("PhoenixListenerBridge", "WebMessageListener is not supported from Firebase");
            return;
        }
        if (!ysf3a8.N1vNRFSd.eszJ2B0a("WEB_MESSAGE_LISTENER")) {
            osx7Pl0E();
            yxejkub().oqgjooY(false, "ENABLED_FROM_FIREBASE_TRUE_IS_FEATURE_SUPPORTED_FALSE");
            YcaGN.eszJ2B0a.eszJ2B0a("PhoenixListenerBridge", "WebMessageListener is not supported. Feature not enabled");
            return;
        }
        try {
            WebView webViewRJCQt16 = rJCQt16();
            if (webViewRJCQt16 != null) {
                ysf3a8.LNd998w.eszJ2B0a(webViewRJCQt16, "PhoenixListenerBridge", SetsKt.setOf(ku.XbU7b.ANY_MARKER), new AXWzg4r(this.xINpNt2d, uYRSwDm(), null, 4, null));
            }
            yxejkub().oqgjooY(true, "ENABLED_FROM_FIREBASE_TRUE_IS_FEATURE_SUPPORTED_TRUE");
            YcaGN.eszJ2B0a.eszJ2B0a("PhoenixListenerBridge", "WebMessageListener is supported");
        } catch (Throwable th2) {
            osx7Pl0E();
            yxejkub().oqgjooY(false, "ENABLED_FROM_FIREBASE_TRUE_IS_FEATURE_SUPPORTED_TRUE_EXCEPTION_" + th2.getMessage());
            PhoenixAnalyticsEventProvider phoenixAnalyticsEventProvider = (PhoenixAnalyticsEventProvider) this.fdmP9GD.aXYSYCVY(PhoenixAnalyticsEventProvider.class.getName());
            if (phoenixAnalyticsEventProvider != null) {
                phoenixAnalyticsEventProvider.paytmCrashlyticsLogException(th2);
            }
            YcaGN.eszJ2B0a.eszJ2B0a("PhoenixListenerBridge", "WebMessageListener is not supported: " + th2.getMessage());
        }
    }

    public final void nyeBEo(IMpOqqn iMpOqqn) {
        Intrinsics.checkNotNullParameter(iMpOqqn, "<set-?>");
        this.pz7TsV = iMpOqqn;
    }

    public final boolean oZ7qYn() {
        YcaGN.eszJ2B0a.eszJ2B0a("PhoenixContainerWebViewHelper", "third party cookie is enabled: " + uTIfLNK0().mK94T());
        if (!uTIfLNK0().mK94T()) {
            return false;
        }
        CookieManager.getInstance().setAcceptThirdPartyCookies(rJCQt16(), true);
        return true;
    }

    @Override // androidx.lifecycle.N1vNRFSd
    public void onDestroy(androidx.lifecycle.RkdvoZ owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onDestroy(owner);
        zPJpxWz();
        qLLw0g();
        eImdmIyv();
        WebView webViewRJCQt16 = rJCQt16();
        ViewParent parent = webViewRJCQt16 != null ? webViewRJCQt16.getParent() : null;
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(rJCQt16());
        }
        WebView webViewRJCQt17 = rJCQt16();
        if (webViewRJCQt17 != null) {
            webViewRJCQt17.destroy();
        }
        uYRSwDm().eszJ2B0a();
    }

    @Override // androidx.lifecycle.N1vNRFSd
    public void onPause(androidx.lifecycle.RkdvoZ owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onPause(owner);
    }

    @Override // androidx.lifecycle.N1vNRFSd
    public void onResume(androidx.lifecycle.RkdvoZ owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onResume(owner);
    }

    public final void osx7Pl0E() {
        WebView webViewRJCQt16 = rJCQt16();
        if (webViewRJCQt16 != null) {
            webViewRJCQt16.addJavascriptInterface(new PhoenixJavascriptInterface(this.xINpNt2d), "PhoenixNativeBridge");
        }
    }

    public final void oyaOvpOs() {
        WebSettings settings;
        egsKh();
        ceTXybVl();
        fk0tr();
        n84TFkA9();
        WebView webViewRJCQt16 = rJCQt16();
        if (webViewRJCQt16 != null && (settings = webViewRJCQt16.getSettings()) != null) {
            rjljd6i(settings);
        }
        wtGiK9b();
        this.vskcqLTQ = true;
        oZ7qYn();
        dUI84();
    }

    public final void q1ORKN(WebPdfModel webPdfModel) {
        Intrinsics.checkNotNullParameter(webPdfModel, "webPdfModel");
        WebView webViewRJCQt16 = rJCQt16();
        if (webViewRJCQt16 != null) {
            xkbswm.AAnYcst.eszJ2B0a.eszJ2B0a(webViewRJCQt16, webPdfModel.getDirectory(), webPdfModel.getFileName(), webPdfModel.getCallback());
        }
    }

    public final void qLLw0g() {
        WebView webViewRJCQt16;
        if (net.one97.paytm.phoenix.util.AXWzg4r.eszJ2B0a.zDWsfFRp() || (webViewRJCQt16 = rJCQt16()) == null) {
            return;
        }
        webViewRJCQt16.clearCache(true);
    }

    public WebView rJCQt16() {
        return this.vo5p9AUA;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0129  */
    /* JADX WARN: Code duplicated, block: B:23:0x0139  */
    /* JADX WARN: Code duplicated, block: B:25:0x0187  */
    /* JADX WARN: Code duplicated, block: B:26:0x018c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0197  */
    /* JADX WARN: Code duplicated, block: B:32:0x019c  */
    /* JADX WARN: Instruction removed from duplicated block: B:23:0x0139, please report this as an issue */
    public final void rjljd6i(WebSettings webSettings) throws Throwable {
        Exception exc;
        String userAgentString;
        HashMap mapUTIfLNK0;
        String message;
        String message2;
        HashMap mapUTIfLNK1;
        Context contextCa3iT = this.xINpNt2d.q1ORKN().ca3iT();
        if (contextCa3iT == null) {
            return;
        }
        webSettings.setMediaPlaybackRequiresUserGesture(uTIfLNK0().pfHToxF());
        boolean zYxejkub = PhoenixConfigUtils.eszJ2B0a.yxejkub("user_agent_instrumentation");
        try {
            webSettings.setUserAgentString(webSettings.getUserAgentString() + (" AppContainer/10.5.10 AppContainer PhoenixContainer/" + net.one97.paytm.phoenix.util.XbU7b.eszJ2B0a.eszJ2B0a()));
            webSettings.setJavaScriptEnabled(true);
            if (zYxejkub) {
                String userAgentString2 = webSettings.getUserAgentString();
                Intrinsics.checkNotNull(userAgentString2);
                if (!StringsKt.contains$default((CharSequence) userAgentString2, (CharSequence) "PhoenixContainer", false, 2, (Object) null)) {
                    webSettings.setUserAgentString(userAgentString2 + " AppContainer/10.5.10 AppContainer PhoenixContainer");
                    mapUTIfLNK1 = PhoenixCommonUtils.uTIfLNK0(PhoenixCommonUtils.eszJ2B0a, "Phoenix_UserAgent", uTIfLNK0().wtGiK9b(), "", uTIfLNK0().fk0tr(), uTIfLNK0().sgXstV(), null, uTIfLNK0().aNB31q(), 32, null);
                    mapUTIfLNK1.put("customMessage", webSettings.getUserAgentString());
                    mapUTIfLNK1.put("errorMessage", "user agent from finally block");
                    O0DWnU.eszJ2B0a.aXYSYCVY(mapUTIfLNK1);
                    YcaGN.eszJ2B0a.aXYSYCVY("WebViewHelper", "new user agent set inside finally");
                }
            }
        } catch (Exception e10) {
            exc = e10;
            if (zYxejkub) {
                try {
                    HashMap mapUTIfLNK2 = PhoenixCommonUtils.uTIfLNK0(PhoenixCommonUtils.eszJ2B0a, "Phoenix_UserAgent", uTIfLNK0().wtGiK9b(), "", uTIfLNK0().fk0tr(), uTIfLNK0().sgXstV(), null, uTIfLNK0().aNB31q(), 32, null);
                    mapUTIfLNK2.put("customMessage", webSettings.getUserAgentString());
                    mapUTIfLNK2.put("errorMessage", exc.getMessage());
                    O0DWnU.eszJ2B0a.aXYSYCVY(mapUTIfLNK2);
                    YcaGN.eszJ2B0a.eLbhX59K("WebViewHelper", "exception detail", exc);
                } catch (Throwable th2) {
                    th = th2;
                    if (zYxejkub) {
                        userAgentString = webSettings.getUserAgentString();
                        Intrinsics.checkNotNull(userAgentString);
                        if (!StringsKt.contains$default((CharSequence) userAgentString, (CharSequence) "PhoenixContainer", false, 2, (Object) null)) {
                            webSettings.setUserAgentString(userAgentString + " AppContainer/10.5.10 AppContainer PhoenixContainer");
                            mapUTIfLNK0 = PhoenixCommonUtils.uTIfLNK0(PhoenixCommonUtils.eszJ2B0a, "Phoenix_UserAgent", uTIfLNK0().wtGiK9b(), "", uTIfLNK0().fk0tr(), uTIfLNK0().sgXstV(), null, uTIfLNK0().aNB31q(), 32, null);
                            mapUTIfLNK0.put("customMessage", webSettings.getUserAgentString());
                            mapUTIfLNK0.put("errorMessage", "user agent from finally block");
                            if (exc != null) {
                                message = exc.getMessage();
                            } else {
                                message = null;
                            }
                            if (message != null && message.length() != 0) {
                                if (exc != null) {
                                    message2 = exc.getMessage();
                                } else {
                                    message2 = null;
                                }
                                mapUTIfLNK0.put("customMessage1", message2);
                            }
                            O0DWnU.eszJ2B0a.aXYSYCVY(mapUTIfLNK0);
                            YcaGN.eszJ2B0a.aXYSYCVY("WebViewHelper", "new user agent set inside finally");
                        }
                    }
                    throw th;
                }
            }
            if (zYxejkub) {
                String userAgentString3 = webSettings.getUserAgentString();
                Intrinsics.checkNotNull(userAgentString3);
                if (!StringsKt.contains$default((CharSequence) userAgentString3, (CharSequence) "PhoenixContainer", false, 2, (Object) null)) {
                    webSettings.setUserAgentString(userAgentString3 + " AppContainer/10.5.10 AppContainer PhoenixContainer");
                    mapUTIfLNK1 = PhoenixCommonUtils.uTIfLNK0(PhoenixCommonUtils.eszJ2B0a, "Phoenix_UserAgent", uTIfLNK0().wtGiK9b(), "", uTIfLNK0().fk0tr(), uTIfLNK0().sgXstV(), null, uTIfLNK0().aNB31q(), 32, null);
                    mapUTIfLNK1.put("customMessage", webSettings.getUserAgentString());
                    mapUTIfLNK1.put("errorMessage", "user agent from finally block");
                    String message3 = exc.getMessage();
                    if (message3 != null && message3.length() != 0) {
                        mapUTIfLNK1.put("customMessage1", exc.getMessage());
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            exc = null;
            if (zYxejkub) {
                userAgentString = webSettings.getUserAgentString();
                Intrinsics.checkNotNull(userAgentString);
                if (!StringsKt.contains$default((CharSequence) userAgentString, (CharSequence) "PhoenixContainer", false, 2, (Object) null)) {
                    webSettings.setUserAgentString(userAgentString + " AppContainer/10.5.10 AppContainer PhoenixContainer");
                    mapUTIfLNK0 = PhoenixCommonUtils.uTIfLNK0(PhoenixCommonUtils.eszJ2B0a, "Phoenix_UserAgent", uTIfLNK0().wtGiK9b(), "", uTIfLNK0().fk0tr(), uTIfLNK0().sgXstV(), null, uTIfLNK0().aNB31q(), 32, null);
                    mapUTIfLNK0.put("customMessage", webSettings.getUserAgentString());
                    mapUTIfLNK0.put("errorMessage", "user agent from finally block");
                    if (exc != null) {
                        message = exc.getMessage();
                    } else {
                        message = null;
                    }
                    if (message != null) {
                        if (exc != null) {
                            message2 = exc.getMessage();
                        } else {
                            message2 = null;
                        }
                        mapUTIfLNK0.put("customMessage1", message2);
                    }
                    O0DWnU.eszJ2B0a.aXYSYCVY(mapUTIfLNK0);
                    YcaGN.eszJ2B0a.aXYSYCVY("WebViewHelper", "new user agent set inside finally");
                }
            }
            throw th;
        }
        webSettings.setDefaultTextEncodingName(Constants.PROTOCOL_CHARSET);
        webSettings.setSupportMultipleWindows(uTIfLNK0().ax4dV());
        webSettings.setJavaScriptCanOpenWindowsAutomatically(true);
        webSettings.setSavePassword(false);
        webSettings.setSaveFormData(false);
        webSettings.setLoadsImagesAutomatically(true);
        webSettings.setDomStorageEnabled(true);
        webSettings.setAllowFileAccess(true);
        String str = UvR31Td.osx7Pl0E(contextCa3iT) + "/phoenix_container";
        webSettings.setDatabaseEnabled(true);
        webSettings.getUserAgentString();
        webSettings.setCacheMode(CWlPQz9u.aXYSYCVY(contextCa3iT) == CWlPQz9u.MY3jR.NETWORK_NO_CONNECTION ? 1 : -1);
        webSettings.setBuiltInZoomControls(true);
        webSettings.setSupportZoom(true);
        webSettings.setLoadWithOverviewMode(true);
        webSettings.setUseWideViewPort(true);
        webSettings.setGeolocationEnabled(true);
        webSettings.setGeolocationDatabasePath(str + "/geolocation");
        webSettings.setMediaPlaybackRequiresUserGesture(false);
        webSettings.setDisplayZoomControls(false);
        webSettings.setTextSize(WebSettings.TextSize.NORMAL);
        if (Xi.AAnYcst.eszJ2B0a.zPJpxWz() || PhoenixManager.INSTANCE.isUatEnvironment$phoenix_release()) {
            webSettings.setMixedContentMode(0);
        }
    }

    public final boolean rtsRj() {
        return this.vskcqLTQ;
    }

    public final Yi.O5Z56VT6.MY3jR uTIfLNK0() {
        return (Yi.O5Z56VT6.MY3jR) this.dNE3s.getValue();
    }

    public final Si.GU39Hcg uYRSwDm() {
        return (Si.GU39Hcg) this.i2VlO.getValue();
    }

    public final void wtGiK9b() {
        WebView webViewRJCQt16 = rJCQt16();
        if (webViewRJCQt16 != null) {
            webViewRJCQt16.setDownloadListener(new DownloadListener() { // from class: net.one97.paytm.phoenix.core.web.LNd998w
                @Override // android.webkit.DownloadListener
                public final void onDownloadStart(String str, String str2, String str3, String str4, long j10) throws JSONException {
                    N1vNRFSd.jdF33N(this.eszJ2B0a, str, str2, str3, str4, j10);
                }
            });
        }
    }

    public PhoenixLaunchAnalytics yxejkub() {
        return this.njNibPNp;
    }

    public /* synthetic */ N1vNRFSd(PhoenixLaunchAnalytics phoenixLaunchAnalytics, WebView webView, net.one97.paytm.phoenix.domainLayer.RFQ3AA8 rfq3aa8, Ji.MY3jR mY3jR, Pi.MY3jR mY3jR2, Xi.LNd998w lNd998w, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(phoenixLaunchAnalytics, webView, rfq3aa8, mY3jR, mY3jR2, (i10 & 32) != 0 ? Xi.LNd998w.eszJ2B0a : lNd998w);
    }
}
