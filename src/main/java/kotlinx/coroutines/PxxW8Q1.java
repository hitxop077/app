package kotlinx.coroutines;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class PxxW8Q1 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PxxW8Q1.ivfTYNl(0L, null, this);
        }
    }

    public static final Object aXYSYCVY(GAJbYy gAJbYy, Function2 function2) {
        FtzTzIH2.q1ORKN(gAJbYy, VX4rr.eLbhX59K(gAJbYy.zYD7SXW6.get$context()).rJCQt16(gAJbYy.xINpNt2d, gAJbYy, gAJbYy.get$context()));
        return p287jb.AAnYcst.ivfTYNl(gAJbYy, gAJbYy, function2);
    }

    public static final Object eLbhX59K(long j10, Function2 function2, Continuation continuation) {
        if (j10 <= 0) {
            throw new LV4CzgpJ("Timed out immediately");
        }
        Object objAXYSYCVY = aXYSYCVY(new GAJbYy(j10, continuation), function2);
        if (objAXYSYCVY == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return objAXYSYCVY;
    }

    public static final LV4CzgpJ eszJ2B0a(long j10, AL02fFI aL02fFI, IDClkQ0 iDClkQ0) {
        return new LV4CzgpJ("Timed out waiting for " + j10 + " ms", iDClkQ0);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, kotlinx.coroutines.GAJbYy] */
    public static final Object ivfTYNl(long j10, Function2 function2, Continuation continuation) {
        MY3jR mY3jR;
        Ref.ObjectRef objectRef;
        if (continuation instanceof MY3jR) {
            mY3jR = (MY3jR) continuation;
            int i10 = mY3jR.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                mY3jR.label = i10 - Integer.MIN_VALUE;
            } else {
                mY3jR = new MY3jR(continuation);
            }
        } else {
            mY3jR = new MY3jR(continuation);
        }
        Object obj = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            if (j10 <= 0) {
                return null;
            }
            Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
            try {
                mY3jR.L$0 = function2;
                mY3jR.L$1 = objectRef2;
                mY3jR.J$0 = j10;
                mY3jR.label = 1;
                ?? gAJbYy = new GAJbYy(j10, mY3jR);
                objectRef2.element = gAJbYy;
                Object objAXYSYCVY = aXYSYCVY(gAJbYy, function2);
                if (objAXYSYCVY == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended(mY3jR);
                }
                return objAXYSYCVY == coroutine_suspended ? coroutine_suspended : objAXYSYCVY;
            } catch (LV4CzgpJ e10) {
                e = e10;
                objectRef = objectRef2;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) mY3jR.L$1;
            try {
                ResultKt.throwOnFailure(obj);
                return obj;
            } catch (LV4CzgpJ e11) {
                e = e11;
            }
        }
        if (e.coroutine == objectRef.element) {
            return null;
        }
        throw e;
    }

    public static final Object zDWsfFRp(long j10, Function2 function2, Continuation continuation) {
        return eLbhX59K(VX4rr.zDWsfFRp(j10), function2, continuation);
    }
}
