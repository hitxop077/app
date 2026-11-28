package net.one97.paytm.pps;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.widget.Toast;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.S104V;
import kotlinx.coroutines.YcaGN;
import kotlinx.coroutines.flow.Qq2TyU2J;
import net.one97.paytm.R;
import net.one97.paytm.app.CJRJarvisApplication;
import org.json.JSONException;
import p021ai.protectt.app.security.auth.AuthFlows;
import p021ai.protectt.app.security.main.AppProtecttInteractor;
import p021ai.protectt.app.security.main.AppProtecttInteractorContract;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.ClientInfo;
import p021ai.protectt.app.security.shouldnotobfuscated.dto.Response;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Bv3FS {
    public static volatile Context ivfTYNl;
    public static volatile Gyx10a osx7Pl0E;
    public static IDClkQ0 zDWsfFRp;
    public static Qq2TyU2J zPJpxWz;
    public static final Bv3FS eszJ2B0a = new Bv3FS();
    public static final AtomicBoolean aXYSYCVY = new AtomicBoolean(false);
    public static volatile QLaNltKD eLbhX59K = YcaGN.eszJ2B0a(S104V.aXYSYCVY(null, 1, null).plus(Q5YIo.aXYSYCVY()));
    public static Function0 dUI84 = new Function0() { // from class: net.one97.paytm.pps.GU39Hcg
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Bv3FS.c1pvtY();
        }
    };
    public static Function0 oZ7qYn = new Function0() { // from class: net.one97.paytm.pps.HicDZW
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Bv3FS.eImdmIyv();
        }
    };
    public static Function2 rjljd6i = new Function2() { // from class: net.one97.paytm.pps.JQAVH
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return Bv3FS.bsO5Vo(((Long) obj).longValue(), ((Long) obj2).longValue());
        }
    };
    public static final int qLLw0g = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        int label;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Bv3FS.eszJ2B0a.jAM6dcNA();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Unit unit, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(unit, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $appContext;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Context context, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$appContext = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$appContext, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Bv3FS bv3FS = Bv3FS.eszJ2B0a;
            Context context = this.$appContext;
            Intrinsics.checkNotNull(context);
            bv3FS.uTIfLNK0(context);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements AppProtecttInteractorContract.EventNotified {
        public final /* synthetic */ PGzD6265 eszJ2B0a;

        public RFQ3AA8(PGzD6265 pGzD6265) {
            this.eszJ2B0a = pGzD6265;
        }

        @Override // ai.protectt.app.security.main.AppProtecttInteractorContract.EventNotified
        public void initEvents(int i10) {
            this.eszJ2B0a.eszJ2B0a(i10);
        }

        @Override // ai.protectt.app.security.main.AppProtecttInteractorContract.EventNotified
        public void onEvents(Response response) {
            Intrinsics.checkNotNullParameter(response, "response");
            response.getVulnerabilityCode();
            response.getVulnerabilityActionRequired();
            response.getVulnerabilityTitle();
            response.getStatus();
            PGzD6265 pGzD6265 = this.eszJ2B0a;
            Integer vulnerabilityCode = response.getVulnerabilityCode();
            pGzD6265.aXYSYCVY(vulnerabilityCode != null ? vulnerabilityCode.intValue() : 0);
        }

        @Override // ai.protectt.app.security.main.AppProtecttInteractorContract.EventNotified
        public void userActionForEvent(String action, Response response) throws JSONException {
            Intrinsics.checkNotNullParameter(action, "action");
            Intrinsics.checkNotNullParameter(response, "response");
            response.getVulnerabilityCode();
            response.getVulnerabilityActionRequired();
            response.getVulnerabilityTitle();
            NUIvmoc.eszJ2B0a.rtsRj(action, response);
        }
    }

    public static final Unit bsO5Vo(final long j10, final long j11) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: net.one97.paytm.pps.Lx1jI
            @Override // java.lang.Runnable
            public final void run() {
                Bv3FS.sMxPLer(j10, j11);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit c1pvtY() {
        Jg4Z0Io9.eszJ2B0a.fk0tr();
        return Unit.INSTANCE;
    }

    public static final Unit eImdmIyv() {
        Jg4Z0Io9.c1pvtY();
        return Unit.INSTANCE;
    }

    public static final void sMxPLer(long j10, long j11) {
        Toast.makeText(CJRJarvisApplication.INSTANCE.aXYSYCVY(), "i2ats=" + j10 + "ms\na2ats=" + j11 + "ms", 1).show();
    }

    public final void dUI84() {
        Gyx10a gyx10a = osx7Pl0E;
        if (gyx10a != null) {
            gyx10a.eLbhX59K();
        }
        osx7Pl0E = null;
    }

    public final void jAM6dcNA() {
        dUI84.invoke();
        Gyx10a gyx10a = osx7Pl0E;
        if (gyx10a == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jAXYSYCVY = gyx10a.aXYSYCVY();
        long j10 = jAXYSYCVY > 0 ? jCurrentTimeMillis - jAXYSYCVY : 0L;
        gyx10a.zDWsfFRp(j10);
        n84TFkA9(j10, jAXYSYCVY, jCurrentTimeMillis);
        long jAXYSYCVY2 = Bi.LNd998w.eszJ2B0a.aXYSYCVY();
        oyaOvpOs(jAXYSYCVY2 > 0 ? jCurrentTimeMillis - jAXYSYCVY2 : 0L, jAXYSYCVY2, jCurrentTimeMillis);
        dUI84();
        Context context = ivfTYNl;
        if (context == null || p497q7.LNd998w.iQPti(context)) {
            return;
        }
        oZ7qYn.invoke();
    }

    public final void mTWLV(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(eLbhX59K, null, null, new MY3jR(context.getApplicationContext(), null), 3, null);
    }

    public final void n84TFkA9(long j10, long j11, long j12) {
        VI3TfJlk.eszJ2B0a.dUI84(j11, j12, j10);
        XR9Xco.eLbhX59K("Protectt init cycle complete (" + j10 + "ms) → triggering signer warm-up");
    }

    public final Gyx10a oZ7qYn() {
        Gyx10a gyx10a = osx7Pl0E;
        if (gyx10a != null) {
            return gyx10a;
        }
        Gyx10a gyx10a2 = new Gyx10a();
        osx7Pl0E = gyx10a2;
        return gyx10a2;
    }

    public final ClientInfo osx7Pl0E(IMpOqqn iMpOqqn) {
        boolean zEquals = StringsKt.equals("prod", "prod", true);
        ClientInfo clientInfo = new ClientInfo();
        clientInfo.setPackageName(iMpOqqn.rjljd6i());
        clientInfo.setAppName(iMpOqqn.ivfTYNl());
        clientInfo.setChannelLicenseKey(zEquals ? iMpOqqn.osx7Pl0E() : iMpOqqn.dUI84());
        clientInfo.setClientId(zEquals ? iMpOqqn.zPJpxWz() : iMpOqqn.eszJ2B0a());
        clientInfo.setChannelId(eszJ2B0a.zPJpxWz(iMpOqqn));
        clientInfo.setPassword(zEquals ? iMpOqqn.zDWsfFRp() : iMpOqqn.oZ7qYn());
        clientInfo.setMainAppVersionCode("722046");
        clientInfo.setAppVersionName("10.86.13");
        return clientInfo;
    }

    public final void oyaOvpOs(long j10, long j11, long j12) {
        VI3TfJlk.eszJ2B0a.ivfTYNl(j11, j12, j10);
        XR9Xco.eLbhX59K("Protect init cycle complete (" + j10 + "ms) → triggering signer warm-up");
    }

    public final long q1ORKN() {
        Gyx10a gyx10a = osx7Pl0E;
        if (gyx10a != null) {
            return gyx10a.aXYSYCVY();
        }
        return 0L;
    }

    public final long qLLw0g() {
        Gyx10a gyx10a = osx7Pl0E;
        if (gyx10a != null) {
            return gyx10a.eszJ2B0a();
        }
        return 0L;
    }

    public final void rJCQt16() {
        osx7Pl0E = new Gyx10a();
        Qq2TyU2J eventd = zPJpxWz;
        if (eventd == null) {
            eventd = AppProtecttInteractor.INSTANCE.getEventd();
        }
        IDClkQ0 iDClkQ0 = zDWsfFRp;
        if (iDClkQ0 != null) {
            IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        }
        zDWsfFRp = kotlinx.coroutines.flow.Lx1jI.ydGaB1bU(kotlinx.coroutines.flow.Lx1jI.rrOpSI(kotlinx.coroutines.flow.Lx1jI.oqgjooY(eventd, 1), new AAnYcst(null)), eLbhX59K);
    }

    public final int rjljd6i(CJRJarvisApplication app2) {
        Intrinsics.checkNotNullParameter(app2, "app");
        return zPJpxWz(new LNd998w(app2));
    }

    public final void rtsRj() {
        AppProtecttInteractor.INSTANCE.getInstance().recevieEventCallback(new RFQ3AA8(AliKj1I.eszJ2B0a.eszJ2B0a()));
    }

    public final void uTIfLNK0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type net.one97.paytm.app.CJRJarvisApplication");
        CJRJarvisApplication cJRJarvisApplication = (CJRJarvisApplication) applicationContext;
        uYRSwDm(cJRJarvisApplication, new LNd998w(cJRJarvisApplication));
    }

    public final void uYRSwDm(Application application, IMpOqqn host) {
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(host, "host");
        if (aXYSYCVY.compareAndSet(false, true)) {
            ivfTYNl = application;
            yxejkub(application, host);
        }
    }

    public final void yxejkub(Application application, IMpOqqn iMpOqqn) {
        NUIvmoc.eszJ2B0a.uYRSwDm();
        AppProtecttInteractor.Companion companion = AppProtecttInteractor.INSTANCE;
        companion.authCollector(new AuthFlows(PBIDGenerator.INSTANCE.eszJ2B0a().q1ORKN(application)));
        companion.registerCallbackActivities(application, application);
        companion.setClientInfo(osx7Pl0E(iMpOqqn));
        rtsRj();
        rJCQt16();
        companion.addRuleIds(15000L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        oZ7qYn().ivfTYNl(jCurrentTimeMillis);
        VI3TfJlk.eszJ2B0a.rjljd6i(jCurrentTimeMillis);
        new AppProtecttInteractor(application).initAppProtectt("AJRMainActivity", R.layout.ap_layout_new_bottom_sheet, R.mipmap.ic_launcher, 0, "release", 2, "prod", "2026-11-04 17:59:13");
        q1ORKN();
        String strPGHyP = p497q7.Lx1jI.pGHyP(application);
        if (TextUtils.isEmpty(strPGHyP)) {
            return;
        }
        Intrinsics.checkNotNull(strPGHyP);
        companion.updateCustRefIdAPI(strPGHyP);
    }

    public final int zPJpxWz(IMpOqqn host) {
        Intrinsics.checkNotNullParameter(host, "host");
        return StringsKt.equals("prod", "prod", true) ? host.aXYSYCVY() : host.eLbhX59K();
    }
}
