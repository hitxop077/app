package net.one97.paytm.perf.macro;

import android.content.Context;
import androidx.profileinstaller.LNd998w;
import com.paytm.network.CJRCommonNetworkCall;
import kh5243.N1vNRFSd;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.HicDZW;
import kotlinx.coroutines.Lx1jI;
import kotlinx.coroutines.Q5YIo;
import kotlinx.coroutines.QLaNltKD;
import kotlinx.coroutines.UjGBKKw;
import kotlinx.coroutines.YcaGN;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.utils.CPitRVD;
import net.one97.paytm.utils.PI2oT3rO;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR {
    public final String eszJ2B0a = "last_version_baseline";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ Ref.IntRef $status;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Ref.IntRef intRef, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$status = intRef;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$status, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
            Ref.IntRef intRef;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                Ref.IntRef intRef2 = this.$status;
                N1vNRFSd n1vNRFSdEszJ2B0a = LNd998w.eszJ2B0a();
                Intrinsics.checkNotNullExpressionValue(n1vNRFSdEszJ2B0a, "getCompilationStatusAsync(...)");
                this.L$0 = intRef2;
                this.label = 1;
                Object objEszJ2B0a = androidx.concurrent.futures.N1vNRFSd.eszJ2B0a(n1vNRFSdEszJ2B0a, this);
                if (objEszJ2B0a == coroutine_suspended) {
                    return coroutine_suspended;
                }
                intRef = intRef2;
                obj = objEszJ2B0a;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                intRef = (Ref.IntRef) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            intRef.element = ((LNd998w.RFQ3AA8) obj).eszJ2B0a();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: net.one97.paytm.perf.macro.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1814MY3jR extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C1814MY3jR(Continuation<? super C1814MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MY3jR.this.eLbhX59K(null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(Context context, Continuation<? super RFQ3AA8> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MY3jR.this.new RFQ3AA8(this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                MY3jR mY3jR = MY3jR.this;
                Context context = this.$context;
                this.label = 1;
                if (mY3jR.eLbhX59K(context, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final String aXYSYCVY(Context context) {
        CPitRVD.MY3jR mY3jR = CPitRVD.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        String strSMxPLer = C6.AAnYcst.sMxPLer(mY3jR.eszJ2B0a(applicationContext), this.eszJ2B0a, "NA", false, 4, null);
        return strSMxPLer == null ? "NA" : strSMxPLer;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object eLbhX59K(Context context, Continuation continuation) {
        C1814MY3jR c1814MY3jR;
        MY3jR mY3jR;
        Context context2;
        Ref.IntRef intRef;
        if (continuation instanceof C1814MY3jR) {
            c1814MY3jR = (C1814MY3jR) continuation;
            int i10 = c1814MY3jR.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c1814MY3jR.label = i10 - Integer.MIN_VALUE;
            } else {
                c1814MY3jR = new C1814MY3jR(continuation);
            }
        } else {
            c1814MY3jR = new C1814MY3jR(continuation);
        }
        Object obj = c1814MY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c1814MY3jR.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.IntRef intRef2 = new Ref.IntRef();
            intRef2.element = -1;
            UjGBKKw ujGBKKwAXYSYCVY = Q5YIo.aXYSYCVY();
            AAnYcst aAnYcst = new AAnYcst(intRef2, null);
            c1814MY3jR.L$0 = this;
            c1814MY3jR.L$1 = context;
            c1814MY3jR.L$2 = intRef2;
            c1814MY3jR.label = 1;
            if (HicDZW.dUI84(ujGBKKwAXYSYCVY, aAnYcst, c1814MY3jR) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mY3jR = this;
            context2 = context;
            intRef = intRef2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            intRef = (Ref.IntRef) c1814MY3jR.L$2;
            context2 = (Context) c1814MY3jR.L$1;
            mY3jR = (MY3jR) c1814MY3jR.L$0;
            ResultKt.throwOnFailure(obj);
        }
        PI2oT3rO.N1vNRFSd n1vNRFSd = new PI2oT3rO.N1vNRFSd();
        n1vNRFSd.tV9jQB5("baseline_prof");
        int i12 = intRef.element;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i12);
        n1vNRFSd.pIeOLUO0(sb2.toString());
        n1vNRFSd.cNOKsX(mY3jR.aXYSYCVY(context2));
        n1vNRFSd.u4hrVG5i("10.86.13");
        n1vNRFSd.vBYu1(CJRCommonNetworkCall.VerticalId.JARVIS.toString());
        PI2oT3rO.qLLw0g(n1vNRFSd, PI2oT3rO.RFQ3AA8.LocalError.stringValue, CJRJarvisApplication.INSTANCE.aXYSYCVY());
        CPitRVD.eszJ2B0a.eszJ2B0a(context2).wtGiK9b(mY3jR.eszJ2B0a, "10.86.13", false);
        return Unit.INSTANCE;
    }

    public final boolean ivfTYNl(Context context) {
        return !Intrinsics.areEqual(aXYSYCVY(context), "10.86.13");
    }

    public final void zDWsfFRp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (ivfTYNl(context)) {
            Lx1jI.zDWsfFRp(YcaGN.eszJ2B0a(Q5YIo.aXYSYCVY()), null, null, new RFQ3AA8(context, null), 3, null);
        }
    }
}
