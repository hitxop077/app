package androidx.compose.ui.scrollcapture;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GU39Hcg {
    public final Function2 aXYSYCVY;
    public float eLbhX59K;
    public final int eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public MY3jR(Continuation<? super MY3jR> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GU39Hcg.this.ivfTYNl(0.0f, this);
        }
    }

    public GU39Hcg(int i10, Function2 function2) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = function2;
    }

    public final float aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final Object dUI84(float f10, Continuation continuation) {
        Object objIvfTYNl = ivfTYNl(f10 - this.eLbhX59K, continuation);
        return objIvfTYNl == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIvfTYNl : Unit.INSTANCE;
    }

    public final int eLbhX59K(int i10) {
        return RangesKt.coerceIn(i10 - MathKt.roundToInt(this.eLbhX59K), 0, this.eszJ2B0a);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object ivfTYNl(float f10, Continuation continuation) {
        MY3jR mY3jR;
        GU39Hcg gU39Hcg;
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
        Object objInvoke = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objInvoke);
            Function2 function2 = this.aXYSYCVY;
            Float fBoxFloat = Boxing.boxFloat(f10);
            mY3jR.L$0 = this;
            mY3jR.label = 1;
            objInvoke = function2.invoke(fBoxFloat, mY3jR);
            if (objInvoke == coroutine_suspended) {
                return coroutine_suspended;
            }
            gU39Hcg = this;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            gU39Hcg = (GU39Hcg) mY3jR.L$0;
            ResultKt.throwOnFailure(objInvoke);
        }
        gU39Hcg.eLbhX59K += ((Number) objInvoke).floatValue();
        return Unit.INSTANCE;
    }

    public final Object osx7Pl0E(int i10, int i11, Continuation continuation) {
        if (i10 > i11) {
            throw new IllegalArgumentException(("Expected min=" + i10 + " ≤ max=" + i11).toString());
        }
        int i12 = i11 - i10;
        int i13 = this.eszJ2B0a;
        if (i12 > i13) {
            throw new IllegalArgumentException(("Expected range (" + i12 + ") to be ≤ viewportSize=" + this.eszJ2B0a).toString());
        }
        float f10 = i10;
        float f11 = this.eLbhX59K;
        if (f10 >= f11 && i11 <= i13 + f11) {
            return Unit.INSTANCE;
        }
        if (f10 >= f11) {
            i10 = i11 - i13;
        }
        Object objDUI84 = dUI84(i10, continuation);
        return objDUI84 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDUI84 : Unit.INSTANCE;
    }

    public final void zDWsfFRp() {
        this.eLbhX59K = 0.0f;
    }
}
