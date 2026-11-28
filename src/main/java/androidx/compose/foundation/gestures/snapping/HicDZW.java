package androidx.compose.foundation.gestures.snapping;

import androidx.compose.animation.core.PNhZ1c;
import androidx.compose.animation.core.RkdvoZ;
import androidx.compose.foundation.gestures.CWlPQz9u;
import androidx.compose.foundation.gestures.Qq2TyU2J;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class HicDZW {
    public static final float eszJ2B0a = fxz8mb.GU39Hcg.qLLw0g(400);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        final /* synthetic */ Function1<Float, Unit> $onAnimationStep;
        final /* synthetic */ Ref.FloatRef $previousValue;
        final /* synthetic */ float $targetOffset;
        final /* synthetic */ Qq2TyU2J $this_animateDecay;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(float f10, Ref.FloatRef floatRef, Qq2TyU2J qq2TyU2J, Function1<? super Float, Unit> function1) {
            super(1);
            this.$targetOffset = f10;
            this.$previousValue = floatRef;
            this.$this_animateDecay = qq2TyU2J;
            this.$onAnimationStep = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.animation.core.GU39Hcg) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.animation.core.GU39Hcg gU39Hcg) {
            if (Math.abs(((Number) gU39Hcg.ivfTYNl()).floatValue()) < Math.abs(this.$targetOffset)) {
                HicDZW.dUI84(gU39Hcg, this.$this_animateDecay, this.$onAnimationStep, ((Number) gU39Hcg.ivfTYNl()).floatValue() - this.$previousValue.element);
                this.$previousValue.element = ((Number) gU39Hcg.ivfTYNl()).floatValue();
                return;
            }
            float fZPJpxWz = HicDZW.zPJpxWz(((Number) gU39Hcg.ivfTYNl()).floatValue(), this.$targetOffset);
            HicDZW.dUI84(gU39Hcg, this.$this_animateDecay, this.$onAnimationStep, fZPJpxWz - this.$previousValue.element);
            gU39Hcg.eszJ2B0a();
            this.$previousValue.element = fZPJpxWz;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function1 {
        final /* synthetic */ float $cancelOffset;
        final /* synthetic */ Ref.FloatRef $consumedUpToNow;
        final /* synthetic */ Function1<Float, Unit> $onAnimationStep;
        final /* synthetic */ Qq2TyU2J $this_animateWithTarget;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public LNd998w(float f10, Ref.FloatRef floatRef, Qq2TyU2J qq2TyU2J, Function1<? super Float, Unit> function1) {
            super(1);
            this.$cancelOffset = f10;
            this.$consumedUpToNow = floatRef;
            this.$this_animateWithTarget = qq2TyU2J;
            this.$onAnimationStep = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.animation.core.GU39Hcg) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.animation.core.GU39Hcg gU39Hcg) {
            float fZPJpxWz = HicDZW.zPJpxWz(((Number) gU39Hcg.ivfTYNl()).floatValue(), this.$cancelOffset);
            float f10 = fZPJpxWz - this.$consumedUpToNow.element;
            float fEszJ2B0a = this.$this_animateWithTarget.eszJ2B0a(f10);
            this.$onAnimationStep.invoke(Float.valueOf(fEszJ2B0a));
            if (Math.abs(f10 - fEszJ2B0a) > 0.5f || fZPJpxWz != ((Number) gU39Hcg.ivfTYNl()).floatValue()) {
                gU39Hcg.eszJ2B0a();
            }
            this.$consumedUpToNow.element += fEszJ2B0a;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ContinuationImpl {
        float F$0;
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
            return HicDZW.osx7Pl0E(null, 0.0f, null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        float F$0;
        float F$1;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HicDZW.oZ7qYn(null, 0.0f, 0.0f, null, null, null, this);
        }
    }

    public static final void dUI84(androidx.compose.animation.core.GU39Hcg gU39Hcg, Qq2TyU2J qq2TyU2J, Function1 function1, float f10) {
        float fEszJ2B0a = qq2TyU2J.eszJ2B0a(f10);
        function1.invoke(Float.valueOf(fEszJ2B0a));
        if (Math.abs(f10 - fEszJ2B0a) > 0.5f) {
            gU39Hcg.eszJ2B0a();
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public static final Object oZ7qYn(Qq2TyU2J qq2TyU2J, float f10, float f11, androidx.compose.animation.core.Lx1jI lx1jI, androidx.compose.animation.core.HicDZW hicDZW, Function1 function1, Continuation continuation) {
        RFQ3AA8 rfq3aa8;
        float f12;
        androidx.compose.animation.core.Lx1jI lx1jI2;
        Ref.FloatRef floatRef;
        float f13;
        if (continuation instanceof RFQ3AA8) {
            rfq3aa8 = (RFQ3AA8) continuation;
            int i10 = rfq3aa8.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                rfq3aa8.label = i10 - Integer.MIN_VALUE;
            } else {
                rfq3aa8 = new RFQ3AA8(continuation);
            }
        } else {
            rfq3aa8 = new RFQ3AA8(continuation);
        }
        RFQ3AA8 rfq3aa9 = rfq3aa8;
        Object obj = rfq3aa9.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa9.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            Ref.FloatRef floatRef2 = new Ref.FloatRef();
            float fFloatValue = ((Number) lx1jI.jdF33N()).floatValue();
            Float fBoxFloat = Boxing.boxFloat(f10);
            boolean z10 = ((Number) lx1jI.jdF33N()).floatValue() == 0.0f;
            LNd998w lNd998w = new LNd998w(f11, floatRef2, qq2TyU2J, function1);
            rfq3aa9.L$0 = lx1jI;
            rfq3aa9.L$1 = floatRef2;
            f12 = f10;
            rfq3aa9.F$0 = f12;
            rfq3aa9.F$1 = fFloatValue;
            rfq3aa9.label = 1;
            if (PNhZ1c.rjljd6i(lx1jI, fBoxFloat, hicDZW, !z10, lNd998w, rfq3aa9) == coroutine_suspended) {
                return coroutine_suspended;
            }
            lx1jI2 = lx1jI;
            floatRef = floatRef2;
            f13 = fFloatValue;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f13 = rfq3aa9.F$1;
            float f14 = rfq3aa9.F$0;
            floatRef = (Ref.FloatRef) rfq3aa9.L$1;
            androidx.compose.animation.core.Lx1jI lx1jI3 = (androidx.compose.animation.core.Lx1jI) rfq3aa9.L$0;
            ResultKt.throwOnFailure(obj);
            f12 = f14;
            lx1jI2 = lx1jI3;
        }
        return new androidx.compose.foundation.gestures.snapping.MY3jR(Boxing.boxFloat(f12 - floatRef.element), androidx.compose.animation.core.Bv3FS.dUI84(lx1jI2, 0.0f, zPJpxWz(((Number) lx1jI2.jdF33N()).floatValue(), f13), 0L, 0L, false, 29, null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object osx7Pl0E(Qq2TyU2J qq2TyU2J, float f10, androidx.compose.animation.core.Lx1jI lx1jI, RkdvoZ rkdvoZ, Function1 function1, Continuation continuation) {
        MY3jR mY3jR;
        Ref.FloatRef floatRef;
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
            Ref.FloatRef floatRef2 = new Ref.FloatRef();
            boolean z10 = ((Number) lx1jI.jdF33N()).floatValue() == 0.0f;
            AAnYcst aAnYcst = new AAnYcst(f10, floatRef2, qq2TyU2J, function1);
            mY3jR.L$0 = lx1jI;
            mY3jR.L$1 = floatRef2;
            mY3jR.F$0 = f10;
            mY3jR.label = 1;
            if (PNhZ1c.dUI84(lx1jI, rkdvoZ, !z10, aAnYcst, mY3jR) == coroutine_suspended) {
                return coroutine_suspended;
            }
            floatRef = floatRef2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f10 = mY3jR.F$0;
            floatRef = (Ref.FloatRef) mY3jR.L$1;
            lx1jI = (androidx.compose.animation.core.Lx1jI) mY3jR.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return new androidx.compose.foundation.gestures.snapping.MY3jR(Boxing.boxFloat(f10 - floatRef.element), lx1jI);
    }

    public static final CWlPQz9u q1ORKN(JQAVH jqavh, RkdvoZ rkdvoZ, androidx.compose.animation.core.HicDZW hicDZW) {
        return new GU39Hcg(jqavh, rkdvoZ, hicDZW);
    }

    public static final float qLLw0g() {
        return eszJ2B0a;
    }

    public static final Object rjljd6i(Qq2TyU2J qq2TyU2J, float f10, float f11, androidx.compose.foundation.gestures.snapping.AAnYcst aAnYcst, Function1 function1, Continuation continuation) {
        return aAnYcst.eszJ2B0a(qq2TyU2J, Boxing.boxFloat(f10), Boxing.boxFloat(f11), function1, continuation);
    }

    public static final float zPJpxWz(float f10, float f11) {
        if (f11 == 0.0f) {
            return 0.0f;
        }
        return f11 > 0.0f ? RangesKt.coerceAtMost(f10, f11) : RangesKt.coerceAtLeast(f10, f11);
    }
}
