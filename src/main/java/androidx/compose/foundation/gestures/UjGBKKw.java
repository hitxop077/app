package androidx.compose.foundation.gestures;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class UjGBKKw implements androidx.compose.ui.input.nestedscroll.MY3jR {
    public final QLaNltKD njNibPNp;
    public boolean vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        long J$0;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UjGBKKw.this.mo76onPostFlingRZ2iAVY(0L, 0L, this);
        }
    }

    public UjGBKKw(QLaNltKD qLaNltKD, boolean z10) {
        this.njNibPNp = qLaNltKD;
        this.vo5p9AUA = z10;
    }

    public final void eszJ2B0a(boolean z10) {
        this.vo5p9AUA = z10;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.ui.input.nestedscroll.MY3jR
    /* JADX INFO: renamed from: onPostFling-RZ2iAVY, reason: not valid java name */
    public Object mo76onPostFlingRZ2iAVY(long j10, long j11, Continuation continuation) {
        MY3jR mY3jR;
        long jEszJ2B0a;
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
        Object objUYRSwDm = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objUYRSwDm);
            if (this.vo5p9AUA) {
                QLaNltKD qLaNltKD = this.njNibPNp;
                mY3jR.J$0 = j11;
                mY3jR.label = 1;
                objUYRSwDm = qLaNltKD.uYRSwDm(j11, mY3jR);
                if (objUYRSwDm == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                jEszJ2B0a = fxz8mb.LksRT6.aXYSYCVY.eszJ2B0a();
            }
            return fxz8mb.LksRT6.aXYSYCVY(jEszJ2B0a);
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        j11 = mY3jR.J$0;
        ResultKt.throwOnFailure(objUYRSwDm);
        jEszJ2B0a = fxz8mb.LksRT6.qLLw0g(j11, ((fxz8mb.LksRT6) objUYRSwDm).yxejkub());
        return fxz8mb.LksRT6.aXYSYCVY(jEszJ2B0a);
    }

    @Override // androidx.compose.ui.input.nestedscroll.MY3jR
    /* JADX INFO: renamed from: onPostScroll-DzOQY0M, reason: not valid java name */
    public long mo77onPostScrollDzOQY0M(long j10, long j11, int i10) {
        return this.vo5p9AUA ? this.njNibPNp.jAM6dcNA(j11) : fu36n3.W7Cnq5.aXYSYCVY.eLbhX59K();
    }
}
