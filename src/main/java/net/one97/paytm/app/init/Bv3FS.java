package net.one97.paytm.app.init;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.VX4rr;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.homepage.helper.Jg4Z0Io9;
import net.one97.paytm.utils.IGWlX;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Bv3FS {
    public final QLaNltKD aXYSYCVY;
    public D7.RFQ3AA8 eLbhX59K;
    public final CJRJarvisApplication eszJ2B0a;
    public D7.RFQ3AA8 ivfTYNl;
    public D7.RFQ3AA8 zDWsfFRp;
    public static final MY3jR osx7Pl0E = new MY3jR(null);
    public static final int dUI84 = 8;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ String $launchType;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(String str, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$launchType = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return Bv3FS.this.new AAnYcst(this.$launchType, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (VX4rr.aXYSYCVY(10000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (Bv3FS.this.eLbhX59K != null) {
                Ac.HicDZW.zDWsfFRp(new Exception("TASK_INFO: launchType=" + this.$launchType + "," + Bv3FS.this.eszJ2B0a.getRecordTaskInfo()));
                Bv3FS.this.eszJ2B0a.setRecordTaskInfo(null);
            }
            Bv3FS.this.osx7Pl0E();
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

    public Bv3FS(CJRJarvisApplication app2, QLaNltKD scope) {
        Intrinsics.checkNotNullParameter(app2, "app");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.eszJ2B0a = app2;
        this.aXYSYCVY = scope;
    }

    public final void dUI84(String flowName) {
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        D7.RFQ3AA8 rfq3aa8 = this.ivfTYNl;
        if (rfq3aa8 != null) {
            rfq3aa8.aXYSYCVY("preRenderFlow", flowName);
            rfq3aa8.eszJ2B0a(true);
        }
        this.ivfTYNl = null;
    }

    public final void eLbhX59K(String flowName, String launchType) {
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        Intrinsics.checkNotNullParameter(launchType, "launchType");
        D7.RFQ3AA8 rfq3aa8 = this.eLbhX59K;
        if (rfq3aa8 != null) {
            rfq3aa8.aXYSYCVY("launchFlow", flowName);
        }
        zPJpxWz(launchType);
    }

    public final void ivfTYNl(String launchType) {
        Intrinsics.checkNotNullParameter(launchType, "launchType");
        kotlinx.coroutines.Lx1jI.zDWsfFRp(this.aXYSYCVY, Q5YIo.eLbhX59K(), null, new AAnYcst(launchType, null), 2, null);
    }

    public final D7.RFQ3AA8 oZ7qYn(boolean z10) {
        if (z10) {
            return null;
        }
        D7.RFQ3AA8.MY3jR mY3jR = D7.RFQ3AA8.rjljd6i;
        D7.MY3jR mY3jR2 = D7.MY3jR.FIREBASE;
        D7.RFQ3AA8 rfq3aa8AXYSYCVY = mY3jR.aXYSYCVY(new D7.GU39Hcg("launch_trace", "launch_on_create", CollectionsKt.listOf(mY3jR2), "/"));
        rfq3aa8AXYSYCVY.uTIfLNK0("application_onCreate");
        D7.RFQ3AA8 rfq3aa8AXYSYCVY2 = mY3jR.aXYSYCVY(new D7.GU39Hcg("launch_trace", "home_launch_flow", CollectionsKt.listOf((Object[]) new D7.MY3jR[]{D7.MY3jR.PULSE, D7.MY3jR.HAWKEYE}), "/"));
        this.zDWsfFRp = rfq3aa8AXYSYCVY2;
        if (rfq3aa8AXYSYCVY2 != null) {
            rfq3aa8AXYSYCVY2.uYRSwDm("app_init_to_before_activity_init", 2000L);
        }
        D7.RFQ3AA8 rfq3aa8AXYSYCVY3 = mY3jR.aXYSYCVY(new D7.GU39Hcg("launch_trace", "launch_app_ready", CollectionsKt.listOf(mY3jR2), "/"));
        this.eLbhX59K = rfq3aa8AXYSYCVY3;
        if (rfq3aa8AXYSYCVY3 != null) {
            rfq3aa8AXYSYCVY3.uTIfLNK0("appLaunch_appReady");
        }
        D7.RFQ3AA8 rfq3aa8AXYSYCVY4 = mY3jR.aXYSYCVY(new D7.GU39Hcg("launch_trace", "launch_pre_render", CollectionsKt.listOf(mY3jR2), "/"));
        this.ivfTYNl = rfq3aa8AXYSYCVY4;
        if (rfq3aa8AXYSYCVY4 != null) {
            rfq3aa8AXYSYCVY4.uTIfLNK0("appLaunch_preRender");
        }
        return rfq3aa8AXYSYCVY;
    }

    public final void osx7Pl0E() {
        zDWsfFRp();
        this.ivfTYNl = null;
        if (this.eszJ2B0a.getIsBackgroundLaunch()) {
            return;
        }
        Jg4Z0Io9.eszJ2B0a.jdF33N().eszJ2B0a(new net.one97.paytm.homepage.helper.RFQ3AA8(net.one97.paytm.homepage.helper.LNd998w.CANCEL_HOME_NETWORK_TRACE, new Object[0]));
    }

    public final void q1ORKN() {
        Vb.AAnYcst aAnYcstOsx7Pl0E;
        if (this.eszJ2B0a.isAppManagerInitialized() && (aAnYcstOsx7Pl0E = this.eszJ2B0a.getAppManager().osx7Pl0E()) != null) {
            aAnYcstOsx7Pl0E.rtsRj(false);
        }
        p563se.W7Cnq5.ivfTYNl();
        C6.AAnYcst.aXYSYCVY.eLbhX59K();
        p066c2.MY3jR.eLbhX59K();
        com.paytm.notification.GU39Hcg.aXYSYCVY.osx7Pl0E();
    }

    public final void qLLw0g(D7.RFQ3AA8 rfq3aa8, String launchType) {
        Intrinsics.checkNotNullParameter(launchType, "launchType");
        if (rfq3aa8 != null) {
            rfq3aa8.aXYSYCVY("launchType", launchType);
            rfq3aa8.eszJ2B0a(true);
        }
    }

    public final void rjljd6i() {
        D7.RFQ3AA8 rfq3aa8 = this.zDWsfFRp;
        if (rfq3aa8 != null) {
            IGWlX.eszJ2B0a.eszJ2B0a(rfq3aa8);
            rfq3aa8.eszJ2B0a(true);
        }
        this.zDWsfFRp = null;
    }

    public final void zDWsfFRp() {
        this.eLbhX59K = null;
        q1ORKN();
    }

    public final void zPJpxWz(String launchType) {
        Intrinsics.checkNotNullParameter(launchType, "launchType");
        D7.RFQ3AA8 rfq3aa8 = this.eLbhX59K;
        if (rfq3aa8 != null) {
            rfq3aa8.aXYSYCVY("launchType", launchType);
            rfq3aa8.eszJ2B0a(true);
        }
        this.eLbhX59K = null;
        q1ORKN();
    }
}
