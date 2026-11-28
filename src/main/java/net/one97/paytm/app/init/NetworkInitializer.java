package net.one97.paytm.app.init;

import android.widget.Toast;
import com.paytm.network.CJRVolley;
import com.paytm.network.download.FileDownloadManager;
import com.paytm.network.utils.CJRNetworkConstants;
import com.paytm.network.utils.NetworkModule;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.utils.CPitRVD;
import net.one97.paytm.utils.S9Hj6Bxi;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class NetworkInitializer {
    public final QLaNltKD aXYSYCVY;
    public final String eLbhX59K;
    public final CJRJarvisApplication eszJ2B0a;
    public static final MY3jR zDWsfFRp = new MY3jR(null);
    public static final int ivfTYNl = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ GTMLoader $gtm;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(GTMLoader gTMLoader, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$gtm = gTMLoader;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$gtm, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            NetworkModule.setDynamicUriMap(this.$gtm.m7KrVcu());
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        int label;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NetworkInitializer.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            NetworkModule.setGaid(net.one97.paytm.utils.RFQ3AA8.aXYSYCVY(NetworkInitializer.this.eszJ2B0a));
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public NetworkInitializer(CJRJarvisApplication app2, QLaNltKD scope) {
        Intrinsics.checkNotNullParameter(app2, "app");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.eszJ2B0a = app2;
        this.aXYSYCVY = scope;
        this.eLbhX59K = "CJRJarvisApplication";
    }

    public final void eLbhX59K(String str) {
        if (p480pl.MY3jR.zPJpxWz()) {
            NetworkModule.setSSLPinningConfig(this.eszJ2B0a.getApplicationContext(), str);
            return;
        }
        if (!p480pl.MY3jR.oZ7qYn()) {
            NetworkModule.setSSLPinningConfig(this.eszJ2B0a.getApplicationContext(), str);
        } else if (CPitRVD.eszJ2B0a.eszJ2B0a(this.eszJ2B0a).qLLw0g("sslPinning", false, false)) {
            Toast.makeText(this.eszJ2B0a, "SSL Pinning is OFF in LaunchTime release build", 0).show();
        } else {
            Toast.makeText(this.eszJ2B0a, "SSL Pinning is ON in LaunchTime release build", 0).show();
            NetworkModule.setSSLPinningConfig(this.eszJ2B0a.getApplicationContext(), str);
        }
    }

    public final void ivfTYNl() {
        Ai.MY3jR mY3jR = Ai.MY3jR.APPLICATION_ON_CREATE;
        GTMLoader gTMLoaderPGHyP = GTMLoader.pGHyP();
        NetworkModule.setIsHybridStackEnabled(gTMLoaderPGHyP.mK94T("isHybridStackEnabled", false));
        NetworkModule.setEnableNetworkBanner(gTMLoaderPGHyP.mK94T("home_show_no_network", true));
        NetworkModule.setOldNwBnr(gTMLoaderPGHyP.pIeOLUO0("nwBnrType", 0));
        NetworkModule.setNwSTBNRTime(gTMLoaderPGHyP.r5PETn("nwSTBNRTime", SFMiYa.ANIM_VIEWPAGER_DELAY));
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.aXYSYCVY, Q5YIo.aXYSYCVY(), null, new AAnYcst(gTMLoaderPGHyP, null), 2, null);
        NetworkModule.setNetworkStackUsed(CJRNetworkConstants.KEY_OKHTTP_STACK);
        NetworkModule.setNetworkThreadCount(gTMLoaderPGHyP.pIeOLUO0("networkThreadCount", 8));
        NetworkModule.setReservedNetworkThreadCount(gTMLoaderPGHyP.pIeOLUO0("networkReservedThreadCount", 2));
        NetworkModule.setTLS13(gTMLoaderPGHyP.mK94T("tls13", false));
        String strMO2eijT = gTMLoaderPGHyP.mO2eijT(CJRJarvisApplication.KEY_SSL_PINNING_CONFIG_V2);
        NetworkModule.setIsHttp2Enabled(true, this.eszJ2B0a.getApplicationContext());
        NetworkModule.setNoNetworkCacheEnabled(gTMLoaderPGHyP.mK94T("noNetworkCache", false));
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.aXYSYCVY, net.one97.paytm.utils.LNd998w.eszJ2B0a.eszJ2B0a(), null, new RFQ3AA8(null), 2, null);
        NetworkModule.setBackgroundLaunch(this.eszJ2B0a.getIsBackgroundLaunch());
        NetworkModule.setEagerInitEnabled(gTMLoaderPGHyP.rFPiQv6());
        NetworkModule.setCustomResolver(gTMLoaderPGHyP.mK94T("customResolver", false));
        String strKHUok5hr = gTMLoaderPGHyP.kHUok5hr("customResolverList", "");
        Intrinsics.checkNotNullExpressionValue(strKHUok5hr, "getString(...)");
        List listSplit$default = StringsKt.split$default((CharSequence) strKHUok5hr, new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it2 = listSplit$default.iterator();
        while (it2.hasNext()) {
            arrayList.add(StringsKt.trim((CharSequence) it2.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        if (!arrayList2.isEmpty()) {
            NetworkModule.setFallbackResolvers(arrayList2);
        }
        boolean zOZ7qYn = p480pl.MY3jR.oZ7qYn();
        NetworkModule.setLaunchJenkiBuild(zOZ7qYn);
        if (zOZ7qYn) {
            NetworkModule.setIsResponseIntercepted(Boolean.valueOf(p480pl.MY3jR.yxejkub()), p480pl.MY3jR.aXYSYCVY());
            NetworkModule.setAutomationUrl(gTMLoaderPGHyP.kHUok5hr("networkQaAutomationUrlKey", "https://network-interceptor.mypaytm.com"));
        }
        Intrinsics.checkNotNull(strMO2eijT);
        eLbhX59K(strMO2eijT);
        NetworkModule.setHttp3Enabled(gTMLoaderPGHyP.mK94T("isCronetH3Enabled", true));
        NetworkModule.setCronetEnabled(gTMLoaderPGHyP.mK94T("isCronetEnabled", true));
        NetworkModule.setIsRequestPersistence(gTMLoaderPGHyP.mK94T("reqStPer", false));
        NetworkModule.setUserAgent(S9Hj6Bxi.eszJ2B0a.zDWsfFRp(this.eszJ2B0a));
        CJRVolley.init(this.eszJ2B0a);
        FileDownloadManager fileDownloadManager = FileDownloadManager.INSTANCE;
        fileDownloadManager.setFileDownloadMaxLengthSize(10000000L);
        fileDownloadManager.init(CJRJarvisApplication.INSTANCE.aXYSYCVY(), null);
    }

    public final void zDWsfFRp() {
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.aXYSYCVY, Q5YIo.aXYSYCVY(), null, new NetworkInitializer$executeOnWorkerThread$1(this, null), 2, null);
    }
}
