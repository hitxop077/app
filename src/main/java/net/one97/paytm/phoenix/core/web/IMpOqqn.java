package net.one97.paytm.phoenix.core.web;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.os.Message;
import android.view.KeyEvent;
import android.webkit.ClientCertRequest;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SafeBrowsingResponse;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.analytics.PhoenixLaunchAnalytics;
import net.one97.paytm.phoenix.data.UrlRedirectionData;
import net.one97.paytm.phoenix.provider.PhoenixFirebaseTracingProvider;
import net.one97.paytm.phoenix.util.O0DWnU;
import net.one97.paytm.phoenix.util.PGzD6265;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import net.one97.paytm.phoenix.util.PhoenixConfigUtils;
import net.one97.paytm.phoenix.util.TPlO3;
import net.one97.paytm.phoenix.util.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class IMpOqqn extends WebViewClient {
    public final PhoenixLaunchAnalytics aXYSYCVY;
    public boolean dUI84;
    public final Ji.MY3jR eLbhX59K;
    public final Pi.MY3jR eszJ2B0a;
    public boolean ivfTYNl;
    public long oZ7qYn;
    public boolean osx7Pl0E;
    public final Lazy q1ORKN;
    public final O5Z56VT6 qLLw0g;
    public long rjljd6i;
    public final Lazy uTIfLNK0;
    public final Lazy uYRSwDm;
    public final String zDWsfFRp;
    public long zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ SslError $error;
        final /* synthetic */ SslErrorHandler $handler;
        final /* synthetic */ WebView $view;
        /* synthetic */ boolean Z$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(SslError sslError, WebView webView, SslErrorHandler sslErrorHandler, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$error = sslError;
            this.$view = webView;
            this.$handler = sslErrorHandler;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AAnYcst aAnYcst = IMpOqqn.this.new AAnYcst(this.$error, this.$view, this.$handler, continuation);
            aAnYcst.Z$0 = ((Boolean) obj).booleanValue();
            return aAnYcst;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return invoke(((Boolean) obj).booleanValue(), (Continuation<? super Unit>) obj2);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            boolean z10 = this.Z$0;
            YcaGN ycaGN = YcaGN.eszJ2B0a;
            String str = IMpOqqn.this.zDWsfFRp;
            SslError sslError = this.$error;
            ycaGN.eszJ2B0a(str, "onReceivedSslError: canProceed: " + z10 + ", url: " + (sslError != null ? sslError.getUrl() : null));
            IMpOqqn.this.yxejkub(this.$view, this.$handler, this.$error);
            return Unit.INSTANCE;
        }

        public final Object invoke(boolean z10, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(Boolean.valueOf(z10), continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class MY3jR extends SuspendLambda implements Function3 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke(((Boolean) obj).booleanValue(), ((Boolean) obj2).booleanValue(), (Continuation<? super Boolean>) obj3);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Boxing.boxBoolean(this.Z$0 && !this.Z$1);
        }

        public final Object invoke(boolean z10, boolean z11, Continuation<? super Boolean> continuation) {
            MY3jR mY3jR = new MY3jR(continuation);
            mY3jR.Z$0 = z10;
            mY3jR.Z$1 = z11;
            return mY3jR.invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class RFQ3AA8 implements kotlinx.coroutines.flow.HicDZW {
        public final /* synthetic */ kotlinx.coroutines.flow.HicDZW njNibPNp;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements kotlinx.coroutines.flow.JQAVH {
            public final /* synthetic */ kotlinx.coroutines.flow.JQAVH njNibPNp;

            /* JADX INFO: renamed from: net.one97.paytm.phoenix.core.web.IMpOqqn$RFQ3AA8$MY3jR$MY3jR, reason: collision with other inner class name */
            public static final class C1828MY3jR extends ContinuationImpl {
                Object L$0;
                Object L$1;
                int label;
                /* synthetic */ Object result;

                public C1828MY3jR(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return MY3jR.this.emit(null, this);
                }
            }

            public MY3jR(kotlinx.coroutines.flow.JQAVH jqavh) {
                this.njNibPNp = jqavh;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.JQAVH
            public final Object emit(Object obj, Continuation continuation) {
                C1828MY3jR c1828MY3jR;
                if (continuation instanceof C1828MY3jR) {
                    c1828MY3jR = (C1828MY3jR) continuation;
                    int i10 = c1828MY3jR.label;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c1828MY3jR.label = i10 - Integer.MIN_VALUE;
                    } else {
                        c1828MY3jR = new C1828MY3jR(continuation);
                    }
                } else {
                    c1828MY3jR = new C1828MY3jR(continuation);
                }
                Object obj2 = c1828MY3jR.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i11 = c1828MY3jR.label;
                if (i11 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    kotlinx.coroutines.flow.JQAVH jqavh = this.njNibPNp;
                    if (((Boolean) obj).booleanValue()) {
                        c1828MY3jR.label = 1;
                        if (jqavh.emit(obj, c1828MY3jR) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj2);
                }
                return Unit.INSTANCE;
            }
        }

        public RFQ3AA8(kotlinx.coroutines.flow.HicDZW hicDZW) {
            this.njNibPNp = hicDZW;
        }

        @Override // kotlinx.coroutines.flow.HicDZW
        public Object collect(kotlinx.coroutines.flow.JQAVH jqavh, Continuation continuation) {
            Object objCollect = this.njNibPNp.collect(new MY3jR(jqavh), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    public IMpOqqn(Pi.MY3jR archServiceProviderImpl, PhoenixLaunchAnalytics phoenixLaunchAnalytics, Ji.MY3jR webViewLifecycleHandler) {
        Intrinsics.checkNotNullParameter(archServiceProviderImpl, "archServiceProviderImpl");
        Intrinsics.checkNotNullParameter(phoenixLaunchAnalytics, "phoenixLaunchAnalytics");
        Intrinsics.checkNotNullParameter(webViewLifecycleHandler, "webViewLifecycleHandler");
        this.eszJ2B0a = archServiceProviderImpl;
        this.aXYSYCVY = phoenixLaunchAnalytics;
        this.eLbhX59K = webViewLifecycleHandler;
        this.zDWsfFRp = IMpOqqn.class.getSimpleName() + "Url Redirection";
        this.ivfTYNl = true;
        this.osx7Pl0E = true;
        this.qLLw0g = new O5Z56VT6();
        this.q1ORKN = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.core.web.Jg4Z0Io9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return IMpOqqn.uYRSwDm(this.njNibPNp);
            }
        });
        this.uTIfLNK0 = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.core.web.XR9Xco
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return IMpOqqn.q1ORKN(this.njNibPNp);
            }
        });
        this.uYRSwDm = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.phoenix.core.web.H8UuVVi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return IMpOqqn.bsO5Vo(this.njNibPNp);
            }
        });
    }

    public static final net.one97.paytm.phoenix.error.AXWzg4r bsO5Vo(IMpOqqn iMpOqqn) {
        return new net.one97.paytm.phoenix.error.AXWzg4r(iMpOqqn.eszJ2B0a);
    }

    public static final Unit mTWLV(IMpOqqn iMpOqqn, WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        iMpOqqn.sMxPLer(webView, sslErrorHandler, sslError);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ void n84TFkA9(IMpOqqn iMpOqqn, int i10, Integer num, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 4;
        }
        iMpOqqn.oyaOvpOs(i10, num, str);
    }

    public static final androidx.lifecycle.O5Z56VT6 q1ORKN(IMpOqqn iMpOqqn) {
        FragmentActivity containerActivity = iMpOqqn.eszJ2B0a.q1ORKN().getContainerActivity();
        if (containerActivity != null) {
            return androidx.lifecycle.IMpOqqn.eszJ2B0a(containerActivity);
        }
        return null;
    }

    public static final void uTIfLNK0(IMpOqqn iMpOqqn) {
        iMpOqqn.eszJ2B0a.oZ7qYn().osx7Pl0E().deleteObservers();
        iMpOqqn.eszJ2B0a.dUI84().myMyVU("onPageFinished");
        iMpOqqn.eszJ2B0a.dUI84().oyaOvpOs("onPageFinished");
    }

    public static final Yi.O5Z56VT6.MY3jR uYRSwDm(IMpOqqn iMpOqqn) {
        return iMpOqqn.eszJ2B0a.dUI84().q1ORKN();
    }

    @Override // android.webkit.WebViewClient
    public void doUpdateVisitedHistory(WebView webView, String str, boolean z10) {
        super.doUpdateVisitedHistory(webView, str, z10);
    }

    public final void jAM6dcNA() {
        this.qLLw0g.eLbhX59K();
    }

    public final boolean oZ7qYn(int i10, String str, String str2) {
        if (!PGzD6265.eszJ2B0a.eszJ2B0a(TPlO3.HIDE_LIGHTHOUSE_ERROR_STATUS)) {
            return false;
        }
        if (Intrinsics.areEqual(str2, "chrome://terms/") && Intrinsics.areEqual(str, "net::ERR_INVALID_URL")) {
            return true;
        }
        Xi.AAnYcst aAnYcst = Xi.AAnYcst.eszJ2B0a;
        return aAnYcst.zPJpxWz() && aAnYcst.osx7Pl0E();
    }

    @Override // android.webkit.WebViewClient
    public void onFormResubmission(WebView webView, Message message, Message message2) {
        super.onFormResubmission(webView, message, message2);
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        super.onLoadResource(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageCommitVisible(WebView webView, String str) {
        super.onPageCommitVisible(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        Context context;
        String url = str;
        super.onPageFinished(webView, str);
        PhoenixFirebaseTracingProvider phoenixFirebaseTracingProvider = (PhoenixFirebaseTracingProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixFirebaseTracingProvider.class.getName());
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        ycaGN.ivfTYNl(this.zDWsfFRp, "onPageFinished: " + url);
        this.rjljd6i = System.currentTimeMillis() - this.oZ7qYn;
        if (webView != null) {
            this.eLbhX59K.eLbhX59K();
        }
        if (!zPJpxWz().h50zL1N() && webView != null) {
            webView.setVisibility(0);
        }
        if (!zPJpxWz().sxIF4R1()) {
            zPJpxWz().e0iijGfH(true);
            PhoenixCommonUtils.eszJ2B0a.gGesuy64("onPageFinished");
            if (webView != null) {
                webView.postDelayed(new Runnable() { // from class: net.one97.paytm.phoenix.core.web.LksRT6
                    @Override // java.lang.Runnable
                    public final void run() {
                        IMpOqqn.uTIfLNK0(this.njNibPNp);
                    }
                }, 10L);
            }
        }
        if (this.osx7Pl0E) {
            if (phoenixFirebaseTracingProvider != null) {
                phoenixFirebaseTracingProvider.stopOnPageStartedToOnPageFinishTrace(zPJpxWz().fk0tr());
            }
            HashMap mapQ1ORKN = PhoenixCommonUtils.eszJ2B0a.q1ORKN("Page Load Finished", zPJpxWz().wtGiK9b(), zPJpxWz().nyeBEo(), zPJpxWz().fk0tr(), zPJpxWz().kOOHmYh(), webView != null ? webView.getUrl() : null, zPJpxWz().aNB31q());
            if (webView != null && (context = webView.getContext()) != null) {
                O0DWnU.eszJ2B0a.eszJ2B0a(mapQ1ORKN, context);
            }
            mapQ1ORKN.put("responseTime", String.valueOf(this.rjljd6i));
            O0DWnU.eszJ2B0a.aXYSYCVY(mapQ1ORKN);
            this.aXYSYCVY.fk0tr();
            if (!this.eszJ2B0a.dUI84().oZ7qYn().yxejkub()) {
                this.aXYSYCVY.mK94T();
            }
        }
        this.osx7Pl0E = false;
        if (!this.dUI84 && !zPJpxWz().h50zL1N() && !zPJpxWz().pwNLHN6()) {
            this.dUI84 = true;
            net.one97.paytm.phoenix.domainLayer.MY3jR mY3jRDUI84 = this.eszJ2B0a.dUI84();
            if (url == null) {
                url = webView != null ? webView.getUrl() : null;
            }
            mY3jRDUI84.c1pvtY(url);
        }
        ycaGN.eszJ2B0a("Domain whitelisting", "webview url on page finished  url: " + (webView != null ? webView.getUrl() : null));
        if (webView != null) {
            this.qLLw0g.eszJ2B0a(webView);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        Ji.MY3jR mY3jR;
        PhoenixLaunchAnalytics phoenixLaunchAnalytics;
        Context context;
        super.onPageStarted(webView, str, bitmap);
        PhoenixFirebaseTracingProvider phoenixFirebaseTracingProvider = (PhoenixFirebaseTracingProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixFirebaseTracingProvider.class.getName());
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        ycaGN.ivfTYNl(this.zDWsfFRp, "onPageStarted: " + str);
        this.qLLw0g.aXYSYCVY();
        if (phoenixFirebaseTracingProvider != null) {
            phoenixFirebaseTracingProvider.setV2AppDetailsApiStatus("NA");
        }
        if (phoenixFirebaseTracingProvider != null) {
            phoenixFirebaseTracingProvider.stopPhoenixActivityToWebPageStartTrace(str, zPJpxWz().jdF33N());
        }
        this.oZ7qYn = System.currentTimeMillis();
        zPJpxWz().e0iijGfH(false);
        if (this.ivfTYNl) {
            if (phoenixFirebaseTracingProvider != null) {
                phoenixFirebaseTracingProvider.startOnPageStartedToOnPageFinishTrace();
            }
            HashMap mapQ1ORKN = PhoenixCommonUtils.eszJ2B0a.q1ORKN("Page Load Started", zPJpxWz().wtGiK9b(), zPJpxWz().nyeBEo(), zPJpxWz().fk0tr(), zPJpxWz().kOOHmYh(), webView != null ? webView.getUrl() : null, zPJpxWz().aNB31q());
            if (webView != null && (context = webView.getContext()) != null) {
                O0DWnU.eszJ2B0a.eszJ2B0a(mapQ1ORKN, context);
            }
            if (this.zPJpxWz != 0) {
                mapQ1ORKN.put("responseTime", String.valueOf(System.currentTimeMillis() - this.zPJpxWz));
            }
            ycaGN.ivfTYNl(this.zDWsfFRp, "webViewloadUrlToStartedTime: " + (System.currentTimeMillis() - this.zPJpxWz));
            O0DWnU.eszJ2B0a.aXYSYCVY(mapQ1ORKN);
            if (str != null && (phoenixLaunchAnalytics = this.aXYSYCVY) != null) {
                phoenixLaunchAnalytics.htsFy(str);
            }
            PhoenixLaunchAnalytics phoenixLaunchAnalytics2 = this.aXYSYCVY;
            if (phoenixLaunchAnalytics2 != null) {
                phoenixLaunchAnalytics2.egsKh();
            }
        }
        this.ivfTYNl = false;
        if (webView != null && (mY3jR = this.eLbhX59K) != null) {
            mY3jR.zDWsfFRp();
        }
        UrlRedirectionData urlRedirectionDataGGesuy64 = zPJpxWz().gGesuy64();
        if (urlRedirectionDataGGesuy64 != null) {
            urlRedirectionDataGGesuy64.setCurrentUrl(webView != null ? webView.getUrl() : null);
        }
        ycaGN.eszJ2B0a("Domain whitelisting", "webview url on page started  url: " + (webView != null ? webView.getUrl() : null));
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedClientCertRequest(WebView webView, ClientCertRequest clientCertRequest) {
        super.onReceivedClientCertRequest(webView, clientCertRequest);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i10, String str, String str2) {
        YcaGN.eszJ2B0a.eszJ2B0a(this.zDWsfFRp, "onReceivedError: code: " + i10 + ", desc: " + str + ", url: " + str2);
        this.eLbhX59K.ivfTYNl();
        if (str2 != null) {
            this.eszJ2B0a.dUI84().n84TFkA9(str2);
        }
        if (!oZ7qYn(i10, str, str2)) {
            n84TFkA9(this, 0, Integer.valueOf(i10), str, 1, null);
            return;
        }
        Toast.makeText(this.eszJ2B0a.q1ORKN().ca3iT(), "Error Bypassed: " + str, 0).show();
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        super.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        if (webResourceRequest != null && webResourceRequest.isForMainFrame()) {
            PhoenixFirebaseTracingProvider phoenixFirebaseTracingProvider = (PhoenixFirebaseTracingProvider) Xi.LNd998w.eszJ2B0a.aXYSYCVY(PhoenixFirebaseTracingProvider.class.getName());
            if (phoenixFirebaseTracingProvider != null) {
                phoenixFirebaseTracingProvider.putAttributeErrorCode(webResourceResponse != null ? Integer.valueOf(webResourceResponse.getStatusCode()) : null);
            }
            if (webResourceResponse != null && webResourceResponse.getStatusCode() == 404) {
                oyaOvpOs(4, 404, "404 Not Found");
            }
        }
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedLoginRequest(WebView webView, String str, String str2, String str3) {
        super.onReceivedLoginRequest(webView, str, str2, str3);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        String url;
        net.one97.paytm.phoenix.N1vNRFSd n1vNRFSdELbhX59K;
        this.eLbhX59K.ivfTYNl();
        YcaGN.eszJ2B0a.eszJ2B0a(this.zDWsfFRp, "onReceivedSslError: " + (sslError != null ? Integer.valueOf(sslError.getPrimaryError()) : null) + " " + (sslError != null ? sslError.getUrl() : null));
        if (sslError != null && (url = sslError.getUrl()) != null && (n1vNRFSdELbhX59K = this.eszJ2B0a.eLbhX59K()) != null) {
            n1vNRFSdELbhX59K.aXYSYCVY(url);
        }
        androidx.lifecycle.O5Z56VT6 o5z56vt6Rjljd6i = rjljd6i();
        if (o5z56vt6Rjljd6i != null) {
            kotlinx.coroutines.flow.Lx1jI.ydGaB1bU(kotlinx.coroutines.flow.Lx1jI.rrOpSI(new RFQ3AA8(kotlinx.coroutines.flow.Lx1jI.ceTXybVl(qLLw0g().ivfTYNl(), qLLw0g().osx7Pl0E(), new MY3jR(null))), new AAnYcst(sslError, webView, sslErrorHandler, null)), o5z56vt6Rjljd6i);
        }
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a("MultiWindow", "onRenderProcessGone: view " + webView);
        if (Build.VERSION.SDK_INT >= 26) {
            ycaGN.eszJ2B0a("MultiWindow", "onRenderProcessGone: detail " + (renderProcessGoneDetail != null ? Boolean.valueOf(renderProcessGoneDetail.didCrash()) : null) + "  : " + renderProcessGoneDetail);
            PhoenixLaunchAnalytics phoenixLaunchAnalytics = this.aXYSYCVY;
            boolean z10 = false;
            if (renderProcessGoneDetail != null && renderProcessGoneDetail.didCrash()) {
                z10 = true;
            }
            phoenixLaunchAnalytics.myMyVU(z10);
        }
        return super.onRenderProcessGone(webView, renderProcessGoneDetail);
    }

    @Override // android.webkit.WebViewClient
    public void onSafeBrowsingHit(WebView webView, WebResourceRequest webResourceRequest, int i10, SafeBrowsingResponse safeBrowsingResponse) {
        Uri url;
        Uri.Builder builderBuildUpon;
        Uri.Builder builderClearQuery;
        Uri.Builder builderFragment;
        Uri uriBuild;
        try {
            Result.Companion companion = Result.INSTANCE;
            HashMap mapQ1ORKN = PhoenixCommonUtils.eszJ2B0a.q1ORKN("webViewSafeBrowsingHit", zPJpxWz().wtGiK9b(), zPJpxWz().eTQUrp(), zPJpxWz().fk0tr(), zPJpxWz().kOOHmYh(), (webResourceRequest == null || (url = webResourceRequest.getUrl()) == null || (builderBuildUpon = url.buildUpon()) == null || (builderClearQuery = builderBuildUpon.clearQuery()) == null || (builderFragment = builderClearQuery.fragment(null)) == null || (uriBuild = builderFragment.build()) == null) ? null : uriBuild.toString(), zPJpxWz().aNB31q());
            mapQ1ORKN.put("eventType", "webViewSafeBrowsingHit");
            mapQ1ORKN.put("verticalName", "H5");
            mapQ1ORKN.put("customMessage", rtsRj(i10));
            mapQ1ORKN.put("customMessage2", "mainFrame=" + (webResourceRequest != null ? Boolean.valueOf(webResourceRequest.isForMainFrame()) : null));
            O0DWnU.eszJ2B0a.aXYSYCVY(mapQ1ORKN);
            Result.m429constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        super.onSafeBrowsingHit(webView, webResourceRequest, i10, safeBrowsingResponse);
    }

    @Override // android.webkit.WebViewClient
    public void onScaleChanged(WebView webView, float f10, float f11) {
        super.onScaleChanged(webView, f10, f11);
    }

    @Override // android.webkit.WebViewClient
    public void onTooManyRedirects(WebView webView, Message message, Message message2) {
        super.onTooManyRedirects(webView, message, message2);
    }

    @Override // android.webkit.WebViewClient
    public void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
        super.onUnhandledKeyEvent(webView, keyEvent);
    }

    public final void oyaOvpOs(int i10, Integer num, String str) {
        Fi.JQAVH jqavhAXYSYCVY = net.one97.paytm.phoenix.core.RFQ3AA8.eszJ2B0a.aXYSYCVY();
        String name = PhoenixFirebaseTracingProvider.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        PhoenixFirebaseTracingProvider phoenixFirebaseTracingProvider = (PhoenixFirebaseTracingProvider) jqavhAXYSYCVY.eszJ2B0a(name);
        if (phoenixFirebaseTracingProvider != null) {
            phoenixFirebaseTracingProvider.putAttributeErrorCode(num);
        }
        YcaGN.eszJ2B0a.eszJ2B0a(this.zDWsfFRp, "showErrorPage: " + str);
        if (StringsKt.equals(str, "net::ERR_INTERNET_DISCONNECTED", true)) {
            this.eszJ2B0a.dUI84().zDWsfFRp(new net.one97.paytm.phoenix.error.MY3jR(5, null, null, null, 14, null));
        } else {
            this.eszJ2B0a.dUI84().zDWsfFRp(new net.one97.paytm.phoenix.error.MY3jR(i10, Integer.valueOf(num != null ? num.intValue() : 0), str, null, 8, null));
        }
    }

    public final net.one97.paytm.phoenix.error.AXWzg4r qLLw0g() {
        return (net.one97.paytm.phoenix.error.AXWzg4r) this.uYRSwDm.getValue();
    }

    public final void rJCQt16() {
        this.zPJpxWz = System.currentTimeMillis();
    }

    public final androidx.lifecycle.O5Z56VT6 rjljd6i() {
        return (androidx.lifecycle.O5Z56VT6) this.uTIfLNK0.getValue();
    }

    public final String rtsRj(int i10) {
        if (i10 == 0) {
            return "UNKNOWN";
        }
        if (i10 == 1) {
            return "MALWARE";
        }
        if (i10 == 2) {
            return "PHISHING";
        }
        if (i10 == 3) {
            return "UNWANTED_SOFTWARE";
        }
        if (i10 == 4) {
            return "BILLING";
        }
        return "UNKNOWN_" + i10;
    }

    public final void sMxPLer(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
        YcaGN.eszJ2B0a.eszJ2B0a(this.zDWsfFRp, "onReceivedSslError:} legacy " + (sslError != null ? Integer.valueOf(sslError.getPrimaryError()) : null) + " " + (sslError != null ? sslError.getUrl() : null));
        oyaOvpOs(8, sslError != null ? Integer.valueOf(sslError.getPrimaryError()) : null, (String) zPJpxWz().rE2D9ww().get(sslError != null ? Integer.valueOf(sslError.getPrimaryError()) : null));
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        return super.shouldInterceptRequest(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        return super.shouldOverrideKeyEvent(webView, keyEvent);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return super.shouldOverrideUrlLoading(webView, str);
    }

    public final void yxejkub(final WebView webView, final SslErrorHandler sslErrorHandler, final SslError sslError) {
        if (!PhoenixConfigUtils.eszJ2B0a.uTIfLNK0()) {
            qLLw0g().oZ7qYn(sslErrorHandler, sslError, new Function0() { // from class: net.one97.paytm.phoenix.core.web.RkdvoZ
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return IMpOqqn.mTWLV(this.njNibPNp, webView, sslErrorHandler, sslError);
                }
            });
        } else {
            YcaGN.eszJ2B0a.eszJ2B0a(this.zDWsfFRp, "SSL Error handling is turned off from GTM");
            sMxPLer(webView, sslErrorHandler, sslError);
        }
    }

    public final Yi.O5Z56VT6.MY3jR zPJpxWz() {
        return (Yi.O5Z56VT6.MY3jR) this.q1ORKN.getValue();
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        WebResourceResponse webResourceResponseOsx7Pl0E = new net.one97.paytm.phoenix.urlRedirection.MY3jR(webResourceRequest, webView != null ? webView.getContext() : null, zPJpxWz()).osx7Pl0E();
        return webResourceResponseOsx7Pl0E != null ? webResourceResponseOsx7Pl0E : super.shouldInterceptRequest(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Uri url;
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a(this.zDWsfFRp, "shouldOverrideUrlLoading: " + ((webResourceRequest == null || (url = webResourceRequest.getUrl()) == null) ? null : url.toString()) + " " + (webResourceRequest != null ? webResourceRequest.getRequestHeaders() : null));
        boolean zQ1ORKN = new net.one97.paytm.phoenix.urlRedirection.RFQ3AA8(webView, webResourceRequest, this.eszJ2B0a).q1ORKN();
        ycaGN.eszJ2B0a(this.zDWsfFRp, "shouldOverrideUrlLoading: shouldRedirectUrl: " + zQ1ORKN);
        return zQ1ORKN;
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        String string;
        String string2;
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        String str = this.zDWsfFRp;
        CharSequence description = webResourceError != null ? webResourceError.getDescription() : null;
        ycaGN.eszJ2B0a(str, "onReceivedError: " + ((Object) description) + " " + (webResourceError != null ? Integer.valueOf(webResourceError.getErrorCode()) : null) + " " + (webResourceRequest != null ? Boolean.valueOf(webResourceRequest.isForMainFrame()) : null));
        if (webResourceRequest != null && webResourceRequest.isForMainFrame() && webResourceError != null) {
            zPJpxWz().g6RGH0(true);
            Uri url = webResourceRequest.getUrl();
            String str2 = "";
            if (url == null || (string = url.toString()) == null) {
                string = "";
            }
            CharSequence description2 = webResourceError.getDescription();
            if (description2 != null && (string2 = description2.toString()) != null) {
                str2 = string2;
            }
            onReceivedError(webView, webResourceError.getErrorCode(), str2, string);
            return;
        }
        String str3 = this.zDWsfFRp;
        CharSequence description3 = webResourceError != null ? webResourceError.getDescription() : null;
        ycaGN.eszJ2B0a(str3, "onReceivedError: " + ((Object) description3) + " " + (webResourceError != null ? Integer.valueOf(webResourceError.getErrorCode()) : null) + " " + (webResourceRequest != null ? Boolean.valueOf(webResourceRequest.isForMainFrame()) : null));
    }
}
