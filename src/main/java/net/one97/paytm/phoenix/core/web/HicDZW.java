package net.one97.paytm.phoenix.core.web;

import android.content.Context;
import android.os.Bundle;
import android.webkit.WebView;
import com.paytm.sprint.sdk.analytics.SprintAnalyticsParams;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.phoenix.provider.PhoenixAppUtilityProvider;
import net.one97.paytm.phoenix.util.PGzD6265;
import net.one97.paytm.phoenix.util.PhoenixCommonUtils;
import net.one97.paytm.phoenix.util.TPlO3;
import net.one97.paytm.phoenix.util.YcaGN;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class HicDZW {
    public final net.one97.paytm.phoenix.domainLayer.MY3jR aXYSYCVY;
    public final Context eLbhX59K;
    public final WebView eszJ2B0a;
    public final String ivfTYNl;
    public final Xi.LNd998w zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        int label;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$5(HicDZW hicDZW, String str) {
            hicDZW.eszJ2B0a.evaluateJavascript(str, null);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HicDZW.this.new MY3jR(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws JSONException {
            JSONObject defaultParams;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            PhoenixAppUtilityProvider phoenixAppUtilityProvider = (PhoenixAppUtilityProvider) HicDZW.this.zDWsfFRp.aXYSYCVY(PhoenixAppUtilityProvider.class.getName());
            String strJNLC3lHE = HicDZW.this.aXYSYCVY.q1ORKN().jNLC3lHE();
            String versionName = null;
            Zi.SFMiYa sFMiYa = strJNLC3lHE != null ? new Zi.SFMiYa(strJNLC3lHE) : null;
            JSONObject jSONObject = new JSONObject();
            HicDZW hicDZW = HicDZW.this;
            JSONObject jSONObject2 = new JSONObject();
            Si.MY3jR.rJCQt16(jSONObject2, hicDZW.aXYSYCVY.q1ORKN().f4bPf());
            PhoenixCommonUtils phoenixCommonUtils = PhoenixCommonUtils.eszJ2B0a;
            Bundle bundleYxejkub = hicDZW.aXYSYCVY.yxejkub();
            if (bundleYxejkub == null) {
                bundleYxejkub = p4g65ppv.LNd998w.eszJ2B0a();
            }
            phoenixCommonUtils.zDWsfFRp(bundleYxejkub, jSONObject2);
            Bundle bundleQLLw0g = hicDZW.aXYSYCVY.qLLw0g();
            bundleQLLw0g.remove("ContainerTempPluginProviderKey");
            bundleQLLw0g.remove("Phoenix SDK Params");
            bundleQLLw0g.remove("sParams");
            bundleQLLw0g.remove("url_asset_path");
            bundleQLLw0g.remove(SprintAnalyticsParams.ERROR_TYPE);
            bundleQLLw0g.remove("phoenixLaunchAnalytics");
            phoenixCommonUtils.zDWsfFRp(bundleQLLw0g, jSONObject2);
            Unit unit = Unit.INSTANCE;
            jSONObject.put("startupParams", jSONObject2);
            if (sFMiYa != null) {
                jSONObject.put("params", sFMiYa.oyaOvpOs());
                jSONObject.put("path", sFMiYa.rtsRj());
            }
            jSONObject.put("aid", hicDZW.aXYSYCVY.q1ORKN().fk0tr());
            if (phoenixAppUtilityProvider != null) {
                Context applicationContext = hicDZW.eLbhX59K.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                defaultParams = phoenixAppUtilityProvider.getDefaultParams(applicationContext);
            } else {
                defaultParams = null;
            }
            Si.MY3jR.jAM6dcNA(jSONObject, defaultParams);
            try {
                Result.Companion companion = Result.INSTANCE;
                if (phoenixAppUtilityProvider != null) {
                    Context applicationContext2 = hicDZW.eLbhX59K.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                    versionName = phoenixAppUtilityProvider.getVersionName(applicationContext2);
                }
                Result.m429constructorimpl(jSONObject.put("appVersion", versionName));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m429constructorimpl(ResultKt.createFailure(th2));
            }
            jSONObject.put("h5Version", net.one97.paytm.phoenix.util.XbU7b.eszJ2B0a.eszJ2B0a());
            jSONObject.put("theme", hicDZW.aXYSYCVY.q1ORKN().oG3PNj() ? SFConstants.UI_TYPE_DARK : "light");
            final String str = "window.phoenixConfig = " + jSONObject + ";";
            WebView webView = HicDZW.this.eszJ2B0a;
            final HicDZW hicDZW2 = HicDZW.this;
            return Boxing.boxBoolean(webView.post(new Runnable() { // from class: net.one97.paytm.phoenix.core.web.GU39Hcg
                @Override // java.lang.Runnable
                public final void run() {
                    HicDZW.MY3jR.invokeSuspend$lambda$5(hicDZW2, str);
                }
            }));
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Boolean> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public HicDZW(WebView webView, net.one97.paytm.phoenix.domainLayer.MY3jR phoenixContainerMediator, Context context, Xi.LNd998w phoenixProvidersRepository) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(phoenixContainerMediator, "phoenixContainerMediator");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(phoenixProvidersRepository, "phoenixProvidersRepository");
        this.eszJ2B0a = webView;
        this.aXYSYCVY = phoenixContainerMediator;
        this.eLbhX59K = context;
        this.zDWsfFRp = phoenixProvidersRepository;
        this.ivfTYNl = "PhoenixScriptLoader";
    }

    public static final void oZ7qYn(HicDZW hicDZW, String str) {
        YcaGN ycaGN = YcaGN.eszJ2B0a;
        ycaGN.eszJ2B0a(hicDZW.ivfTYNl, "Actual javascript load started");
        hicDZW.eszJ2B0a.loadUrl("javascript:" + str);
        ycaGN.eszJ2B0a(hicDZW.ivfTYNl, "Actual javascript load completed");
    }

    public final void dUI84(final String javascript) {
        Intrinsics.checkNotNullParameter(javascript, "javascript");
        if (javascript.length() > 0) {
            this.eszJ2B0a.post(new Runnable() { // from class: net.one97.paytm.phoenix.core.web.W7Cnq5
                @Override // java.lang.Runnable
                public final void run() {
                    HicDZW.oZ7qYn(this.njNibPNp, javascript);
                }
            });
        }
    }

    public final Object osx7Pl0E(Continuation continuation) {
        Object objDUI84 = kotlinx.coroutines.HicDZW.dUI84(Q5YIo.aXYSYCVY(), new MY3jR(null), continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public final boolean rjljd6i(Fi.RFQ3AA8 bridgeContext) {
        int i10;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        if (Xi.AAnYcst.eszJ2B0a.zPJpxWz() && PGzD6265.eszJ2B0a.eszJ2B0a(TPlO3.CONSOLE_LOGS_STATUS)) {
            YcaGN.eszJ2B0a.eszJ2B0a(this.ivfTYNl, "loadStartTimeScripts : Debug phoenix script (with console logs)");
            i10 = net.one97.paytm.phoenix.Jg4Z0Io9.phoenix_android_debug;
        } else {
            YcaGN.eszJ2B0a.eszJ2B0a(this.ivfTYNl, "loadStartTimeScripts : Production phoenix script (without console logs)");
            i10 = net.one97.paytm.phoenix.Jg4Z0Io9.phoenix_android;
        }
        Context context = this.eszJ2B0a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        dUI84(PhoenixCommonUtils.yiLiUsMh(context, i10));
        zPJpxWz(bridgeContext, this.aXYSYCVY.qLLw0g());
        return true;
    }

    public final boolean zPJpxWz(Fi.RFQ3AA8 bridgeContext, Bundle bundleClone) {
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(bundleClone, "bundleClone");
        JSONObject jSONObject = new JSONObject();
        for (String str : bundleClone.keySet()) {
            try {
                jSONObject.put(str, bundleClone.get(str));
            } catch (JSONException e10) {
                YcaGN.eszJ2B0a.aXYSYCVY(this.ivfTYNl, String.valueOf(e10.getMessage()));
            }
        }
        bridgeContext.osx7Pl0E(jSONObject);
        return true;
    }

    public /* synthetic */ HicDZW(WebView webView, net.one97.paytm.phoenix.domainLayer.MY3jR mY3jR, Context context, Xi.LNd998w lNd998w, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(webView, mY3jR, context, (i10 & 8) != 0 ? Xi.LNd998w.eszJ2B0a : lNd998w);
    }
}
