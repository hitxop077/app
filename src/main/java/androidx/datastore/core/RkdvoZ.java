package androidx.datastore.core;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class RkdvoZ {
    public final p349lb.MY3jR eszJ2B0a = p349lb.W7Cnq5.aXYSYCVY(false, 1, null);
    public final kotlinx.coroutines.H8UuVVi aXYSYCVY = kotlinx.coroutines.RkdvoZ.aXYSYCVY(null, 1, null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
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
            return RkdvoZ.this.eLbhX59K(this);
        }
    }

    public abstract Object aXYSYCVY(Continuation continuation);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object eLbhX59K(Continuation continuation) throws Throwable {
        MY3jR mY3jR;
        p349lb.MY3jR mY3jR2;
        RkdvoZ rkdvoZ;
        p349lb.MY3jR mY3jR3;
        Throwable th2;
        RkdvoZ rkdvoZ2;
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
        try {
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.aXYSYCVY.yxejkub()) {
                    return Unit.INSTANCE;
                }
                mY3jR2 = this.eszJ2B0a;
                mY3jR.L$0 = this;
                mY3jR.L$1 = mY3jR2;
                mY3jR.label = 1;
                if (mY3jR2.osx7Pl0E(null, mY3jR) != coroutine_suspended) {
                    rkdvoZ = this;
                }
                return coroutine_suspended;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                mY3jR3 = (p349lb.MY3jR) mY3jR.L$1;
                rkdvoZ2 = (RkdvoZ) mY3jR.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    kotlinx.coroutines.H8UuVVi h8UuVVi = rkdvoZ2.aXYSYCVY;
                    Unit unit = Unit.INSTANCE;
                    h8UuVVi.uYRSwDm(unit);
                    mY3jR3.dUI84(null);
                    return unit;
                } catch (Throwable th3) {
                    th2 = th3;
                    mY3jR3.dUI84(null);
                    throw th2;
                }
            }
            p349lb.MY3jR mY3jR4 = (p349lb.MY3jR) mY3jR.L$1;
            rkdvoZ = (RkdvoZ) mY3jR.L$0;
            ResultKt.throwOnFailure(obj);
            mY3jR2 = mY3jR4;
            if (rkdvoZ.aXYSYCVY.yxejkub()) {
                Unit unit2 = Unit.INSTANCE;
                mY3jR2.dUI84(null);
                return unit2;
            }
            mY3jR.L$0 = rkdvoZ;
            mY3jR.L$1 = mY3jR2;
            mY3jR.label = 2;
            if (rkdvoZ.aXYSYCVY(mY3jR) != coroutine_suspended) {
                mY3jR3 = mY3jR2;
                rkdvoZ2 = rkdvoZ;
                kotlinx.coroutines.H8UuVVi h8UuVVi2 = rkdvoZ2.aXYSYCVY;
                Unit unit3 = Unit.INSTANCE;
                h8UuVVi2.uYRSwDm(unit3);
                mY3jR3.dUI84(null);
                return unit3;
            }
            return coroutine_suspended;
        } catch (Throwable th4) {
            mY3jR3 = mY3jR2;
            th2 = th4;
            mY3jR3.dUI84(null);
            throw th2;
        }
    }

    public final Object eszJ2B0a(Continuation continuation) {
        Object objRjljd6i = this.aXYSYCVY.rjljd6i(continuation);
        return objRjljd6i == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRjljd6i : Unit.INSTANCE;
    }
}
