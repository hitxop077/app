package p269io.ktor.client.plugins;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.LongCompanionObject;
import kotlinx.coroutines.FtzTzIH2;
import kotlinx.coroutines.IDClkQ0;
import kotlinx.coroutines.O0DWnU;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.VX4rr;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p269io.ktor.client.plugins.api.HicDZW;
import p269io.ktor.client.plugins.api.LNd998w;
import p269io.ktor.client.plugins.api.Lx1jI;
import p317ka.N1vNRFSd;
import p409na.FsJiNjAN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class RNKsLmd {
    public static final ku.RFQ3AA8 eszJ2B0a = p621ua.MY3jR.eszJ2B0a("io.ktor.client.plugins.HttpTimeout");
    public static final p269io.ktor.client.plugins.api.AAnYcst aXYSYCVY = HicDZW.aXYSYCVY("HttpTimeout", MY3jR.INSTANCE, new Function1() { // from class: io.ktor.client.plugins.Qq2TyU2J
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return RNKsLmd.zDWsfFRp((LNd998w) obj);
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function3 {
        final /* synthetic */ Long $connectTimeoutMillis;
        final /* synthetic */ Long $requestTimeoutMillis;
        final /* synthetic */ Long $socketTimeoutMillis;
        private /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Long l10, Long l11, Long l12, Continuation<? super AAnYcst> continuation) {
            super(3, continuation);
            this.$requestTimeoutMillis = l10;
            this.$connectTimeoutMillis = l11;
            this.$socketTimeoutMillis = l12;
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Lx1jI.MY3jR mY3jR, p317ka.LNd998w lNd998w, Continuation<? super p269io.ktor.client.call.AAnYcst> continuation) {
            AAnYcst aAnYcst = new AAnYcst(this.$requestTimeoutMillis, this.$connectTimeoutMillis, this.$socketTimeoutMillis, continuation);
            aAnYcst.L$0 = mY3jR;
            aAnYcst.L$1 = lNd998w;
            return aAnYcst.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            ResultKt.throwOnFailure(obj);
            Lx1jI.MY3jR mY3jR = (Lx1jI.MY3jR) this.L$0;
            p317ka.LNd998w lNd998w = (p317ka.LNd998w) this.L$1;
            boolean zUTIfLNK0 = RNKsLmd.uTIfLNK0(lNd998w);
            ZKBAd zKBAd = ZKBAd.eszJ2B0a;
            EY5bX eY5bX = (EY5bX) lNd998w.dUI84(zKBAd);
            if (eY5bX == null && RNKsLmd.ivfTYNl(this.$requestTimeoutMillis, this.$connectTimeoutMillis, this.$socketTimeoutMillis, zUTIfLNK0)) {
                EY5bX eY5bX2 = new EY5bX(null, null, null, 7, null);
                lNd998w.uTIfLNK0(zKBAd, eY5bX2);
                eY5bX = eY5bX2;
            }
            if (eY5bX != null) {
                Long l10 = this.$connectTimeoutMillis;
                Long l11 = this.$socketTimeoutMillis;
                Long l12 = this.$requestTimeoutMillis;
                Long lAXYSYCVY = eY5bX.aXYSYCVY();
                if (lAXYSYCVY != null) {
                    l10 = lAXYSYCVY;
                }
                eY5bX.ivfTYNl(l10);
                Long lZDWsfFRp = eY5bX.zDWsfFRp();
                if (lZDWsfFRp != null) {
                    l11 = lZDWsfFRp;
                }
                eY5bX.dUI84(l11);
                if (zUTIfLNK0) {
                    Long lELbhX59K = eY5bX.eLbhX59K();
                    if (lELbhX59K != null) {
                        l12 = lELbhX59K;
                    }
                    eY5bX.osx7Pl0E(l12);
                    RNKsLmd.zPJpxWz(mY3jR, lNd998w, eY5bX.eLbhX59K());
                }
            }
            this.L$0 = null;
            this.label = 1;
            Object objEszJ2B0a = mY3jR.eszJ2B0a(lNd998w, this);
            return objEszJ2B0a == coroutine_suspended ? coroutine_suspended : objEszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR extends AdaptedFunctionReference implements Function0 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(0, EY5bX.class, "<init>", "<init>(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final EY5bX invoke() {
            return new EY5bX(null, null, null, 7, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ IDClkQ0 $executionContext;
        final /* synthetic */ p317ka.LNd998w $request;
        final /* synthetic */ Long $requestTimeout;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Long l10, p317ka.LNd998w lNd998w, IDClkQ0 iDClkQ0, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$requestTimeout = l10;
            this.$request = lNd998w;
            this.$executionContext = iDClkQ0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new RFQ3AA8(this.$requestTimeout, this.$request, this.$executionContext, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                long jLongValue = this.$requestTimeout.longValue();
                this.label = 1;
                if (VX4rr.aXYSYCVY(jLongValue, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ItX6BnZf itX6BnZf = new ItX6BnZf(this.$request);
            ku.RFQ3AA8 rfq3aa8 = RNKsLmd.eszJ2B0a;
            p317ka.LNd998w lNd998w = this.$request;
            if (p621ua.AAnYcst.eszJ2B0a(rfq3aa8)) {
                rfq3aa8.trace("Request timeout: " + lNd998w.zPJpxWz());
            }
            IDClkQ0 iDClkQ0 = this.$executionContext;
            String message = itX6BnZf.getMessage();
            Intrinsics.checkNotNull(message);
            FtzTzIH2.zDWsfFRp(iDClkQ0, message, itX6BnZf);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final p225ha.MY3jR eLbhX59K(N1vNRFSd request, Throwable th2) {
        Object objAXYSYCVY;
        Intrinsics.checkNotNullParameter(request, "request");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Connect timeout has expired [url=");
        sb2.append(request.oZ7qYn());
        sb2.append(", connect_timeout=");
        EY5bX eY5bX = (EY5bX) request.eLbhX59K(ZKBAd.eszJ2B0a);
        if (eY5bX == null || (objAXYSYCVY = eY5bX.aXYSYCVY()) == null) {
            objAXYSYCVY = SDKConstants.UNKNOWN;
        }
        sb2.append(objAXYSYCVY);
        sb2.append(" ms]");
        return new p225ha.MY3jR(sb2.toString(), th2);
    }

    public static final boolean ivfTYNl(Long l10, Long l11, Long l12, boolean z10) {
        return ((!z10 || l10 == null) && l11 == null && l12 == null) ? false : true;
    }

    public static final int q1ORKN(long j10) {
        if (j10 == LongCompanionObject.MAX_VALUE) {
            return 0;
        }
        if (j10 < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return j10 > 2147483647L ? IntCompanionObject.MAX_VALUE : (int) j10;
    }

    public static final Unit qLLw0g(IDClkQ0 iDClkQ0, Throwable th2) {
        IDClkQ0.MY3jR.eszJ2B0a(iDClkQ0, null, 1, null);
        return Unit.INSTANCE;
    }

    public static final boolean uTIfLNK0(p317ka.LNd998w lNd998w) {
        if (FsJiNjAN.aXYSYCVY(lNd998w.zPJpxWz().yxejkub())) {
            return false;
        }
        lNd998w.ivfTYNl();
        lNd998w.ivfTYNl();
        return true;
    }

    public static final Unit zDWsfFRp(LNd998w createClientPlugin) {
        Intrinsics.checkNotNullParameter(createClientPlugin, "$this$createClientPlugin");
        createClientPlugin.osx7Pl0E(Lx1jI.eszJ2B0a, new AAnYcst(((EY5bX) createClientPlugin.ivfTYNl()).eLbhX59K(), ((EY5bX) createClientPlugin.ivfTYNl()).aXYSYCVY(), ((EY5bX) createClientPlugin.ivfTYNl()).zDWsfFRp(), null));
        return Unit.INSTANCE;
    }

    public static final void zPJpxWz(QLaNltKD qLaNltKD, p317ka.LNd998w lNd998w, Long l10) {
        if (l10 == null || l10.longValue() == LongCompanionObject.MAX_VALUE) {
            return;
        }
        final IDClkQ0 iDClkQ0ZDWsfFRp = kotlinx.coroutines.Lx1jI.zDWsfFRp(qLaNltKD, new O0DWnU("request-timeout"), null, new RFQ3AA8(l10, lNd998w, lNd998w.oZ7qYn(), null), 2, null);
        lNd998w.oZ7qYn().q1ORKN(new Function1() { // from class: io.ktor.client.plugins.AfGFIA
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RNKsLmd.qLLw0g(iDClkQ0ZDWsfFRp, (Throwable) obj);
            }
        });
    }
}
