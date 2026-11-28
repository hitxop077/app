package androidx.compose.foundation.gestures.snapping;

import androidx.compose.animation.core.PGzD6265;
import androidx.compose.animation.core.RkdvoZ;
import androidx.compose.foundation.gestures.CWlPQz9u;
import androidx.compose.foundation.gestures.I1KGSb0S;
import androidx.compose.foundation.gestures.Qq2TyU2J;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.QLaNltKD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GU39Hcg implements CWlPQz9u {
    public final RkdvoZ aXYSYCVY;
    public final androidx.compose.animation.core.HicDZW eLbhX59K;
    public final JQAVH eszJ2B0a;
    public androidx.compose.ui.VVpVRy zDWsfFRp = I1KGSb0S.ivfTYNl();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ float $initialVelocity;
        final /* synthetic */ Function1<Float, Unit> $onRemainingScrollOffsetUpdate;
        final /* synthetic */ Qq2TyU2J $this_fling;
        Object L$0;
        int label;

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.snapping.GU39Hcg$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0347AAnYcst extends Lambda implements Function1 {
            final /* synthetic */ Function1<Float, Unit> $onRemainingScrollOffsetUpdate;
            final /* synthetic */ Ref.FloatRef $remainingScrollOffset;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0347AAnYcst(Ref.FloatRef floatRef, Function1<? super Float, Unit> function1) {
                super(1);
                this.$remainingScrollOffset = floatRef;
                this.$onRemainingScrollOffsetUpdate = function1;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float f10) {
                Ref.FloatRef floatRef = this.$remainingScrollOffset;
                float f11 = floatRef.element - f10;
                floatRef.element = f11;
                this.$onRemainingScrollOffsetUpdate.invoke(Float.valueOf(f11));
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function1 {
            final /* synthetic */ Function1<Float, Unit> $onRemainingScrollOffsetUpdate;
            final /* synthetic */ Ref.FloatRef $remainingScrollOffset;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public MY3jR(Ref.FloatRef floatRef, Function1<? super Float, Unit> function1) {
                super(1);
                this.$remainingScrollOffset = floatRef;
                this.$onRemainingScrollOffsetUpdate = function1;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).floatValue());
                return Unit.INSTANCE;
            }

            public final void invoke(float f10) {
                Ref.FloatRef floatRef = this.$remainingScrollOffset;
                float f11 = floatRef.element - f10;
                floatRef.element = f11;
                this.$onRemainingScrollOffsetUpdate.invoke(Float.valueOf(f11));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(float f10, Function1<? super Float, Unit> function1, Qq2TyU2J qq2TyU2J, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$initialVelocity = f10;
            this.$onRemainingScrollOffsetUpdate = function1;
            this.$this_fling = qq2TyU2J;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return GU39Hcg.this.new AAnYcst(this.$initialVelocity, this.$onRemainingScrollOffsetUpdate, this.$this_fling, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Ref.FloatRef floatRef;
            Object objQ1ORKN;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                float fAXYSYCVY = GU39Hcg.this.eszJ2B0a.aXYSYCVY(this.$initialVelocity, PGzD6265.eszJ2B0a(GU39Hcg.this.aXYSYCVY, 0.0f, this.$initialVelocity));
                if (Float.isNaN(fAXYSYCVY)) {
                    throw new IllegalStateException("calculateApproachOffset returned NaN. Please use a valid value.");
                }
                floatRef = new Ref.FloatRef();
                float fAbs = Math.abs(fAXYSYCVY) * Math.signum(this.$initialVelocity);
                floatRef.element = fAbs;
                this.$onRemainingScrollOffsetUpdate.invoke(Boxing.boxFloat(fAbs));
                GU39Hcg gU39Hcg = GU39Hcg.this;
                Qq2TyU2J qq2TyU2J = this.$this_fling;
                float f10 = floatRef.element;
                float f11 = this.$initialVelocity;
                C0347AAnYcst c0347AAnYcst = new C0347AAnYcst(floatRef, this.$onRemainingScrollOffsetUpdate);
                this.L$0 = floatRef;
                this.label = 1;
                objQ1ORKN = gU39Hcg.q1ORKN(qq2TyU2J, f10, f11, c0347AAnYcst, this);
                if (objQ1ORKN != coroutine_suspended) {
                }
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            Ref.FloatRef floatRef2 = (Ref.FloatRef) this.L$0;
            ResultKt.throwOnFailure(obj);
            floatRef = floatRef2;
            objQ1ORKN = obj;
            androidx.compose.animation.core.Lx1jI lx1jI = (androidx.compose.animation.core.Lx1jI) objQ1ORKN;
            float fEszJ2B0a = GU39Hcg.this.eszJ2B0a.eszJ2B0a(((Number) lx1jI.jdF33N()).floatValue());
            if (Float.isNaN(fEszJ2B0a)) {
                throw new IllegalStateException("calculateSnapOffset returned NaN. Please use a valid value.");
            }
            floatRef.element = fEszJ2B0a;
            Qq2TyU2J qq2TyU2J2 = this.$this_fling;
            androidx.compose.animation.core.Lx1jI lx1jIDUI84 = androidx.compose.animation.core.Bv3FS.dUI84(lx1jI, 0.0f, 0.0f, 0L, 0L, false, 30, null);
            androidx.compose.animation.core.HicDZW hicDZW = GU39Hcg.this.eLbhX59K;
            MY3jR mY3jR = new MY3jR(floatRef, this.$onRemainingScrollOffsetUpdate);
            this.L$0 = null;
            this.label = 2;
            Object objOZ7qYn = HicDZW.oZ7qYn(qq2TyU2J2, fEszJ2B0a, fEszJ2B0a, lx1jIDUI84, hicDZW, mY3jR, this);
            return objOZ7qYn == coroutine_suspended ? coroutine_suspended : objOZ7qYn;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(QLaNltKD qLaNltKD, Continuation<? super androidx.compose.foundation.gestures.snapping.MY3jR> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GU39Hcg.this.q1ORKN(null, 0.0f, 0.0f, null, this);
        }
    }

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
            return GU39Hcg.this.rjljd6i(null, 0.0f, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GU39Hcg.this.aXYSYCVY(null, 0.0f, null, this);
        }
    }

    public GU39Hcg(JQAVH jqavh, RkdvoZ rkdvoZ, androidx.compose.animation.core.HicDZW hicDZW) {
        this.eszJ2B0a = jqavh;
        this.aXYSYCVY = rkdvoZ;
        this.eLbhX59K = hicDZW;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.foundation.gestures.CWlPQz9u
    public Object aXYSYCVY(Qq2TyU2J qq2TyU2J, float f10, Function1 function1, Continuation continuation) {
        RFQ3AA8 rfq3aa8;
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
        Object objRjljd6i = rfq3aa8.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = rfq3aa8.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objRjljd6i);
            rfq3aa8.label = 1;
            objRjljd6i = rjljd6i(qq2TyU2J, f10, function1, rfq3aa8);
            if (objRjljd6i == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objRjljd6i);
        }
        androidx.compose.foundation.gestures.snapping.MY3jR mY3jR = (androidx.compose.foundation.gestures.snapping.MY3jR) objRjljd6i;
        return Boxing.boxFloat(((Number) mY3jR.eszJ2B0a()).floatValue() != 0.0f ? ((Number) mY3jR.aXYSYCVY().jdF33N()).floatValue() : 0.0f);
    }

    public boolean equals(Object obj) {
        if (obj instanceof GU39Hcg) {
            GU39Hcg gU39Hcg = (GU39Hcg) obj;
            if (Intrinsics.areEqual(gU39Hcg.eLbhX59K, this.eLbhX59K) && Intrinsics.areEqual(gU39Hcg.aXYSYCVY, this.aXYSYCVY) && Intrinsics.areEqual(gU39Hcg.eszJ2B0a, this.eszJ2B0a)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.eLbhX59K.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eszJ2B0a.hashCode();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object q1ORKN(Qq2TyU2J qq2TyU2J, float f10, float f11, Function1 function1, Continuation continuation) {
        LNd998w lNd998w;
        GU39Hcg gU39Hcg;
        if (continuation instanceof LNd998w) {
            lNd998w = (LNd998w) continuation;
            int i10 = lNd998w.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lNd998w.label = i10 - Integer.MIN_VALUE;
                gU39Hcg = this;
            } else {
                gU39Hcg = this;
                lNd998w = gU39Hcg.new LNd998w(continuation);
            }
        } else {
            gU39Hcg = this;
            lNd998w = gU39Hcg.new LNd998w(continuation);
        }
        LNd998w lNd998w2 = lNd998w;
        Object objQLLw0g = lNd998w2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lNd998w2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objQLLw0g);
            if (Math.abs(f10) == 0.0f || Math.abs(f11) == 0.0f) {
                return androidx.compose.animation.core.Bv3FS.eLbhX59K(f10, f11, 0L, 0L, false, 28, null);
            }
            lNd998w2.label = 1;
            objQLLw0g = gU39Hcg.qLLw0g(qq2TyU2J, f10, f11, function1, lNd998w2);
            if (objQLLw0g == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objQLLw0g);
        }
        return ((androidx.compose.foundation.gestures.snapping.MY3jR) objQLLw0g).eLbhX59K();
    }

    public final Object qLLw0g(Qq2TyU2J qq2TyU2J, float f10, float f11, Function1 function1, Continuation continuation) {
        return HicDZW.rjljd6i(qq2TyU2J, f10, f11, zPJpxWz(f10, f11) ? new androidx.compose.foundation.gestures.snapping.RFQ3AA8(this.aXYSYCVY) : new VVpVRy(this.eLbhX59K), function1, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object rjljd6i(Qq2TyU2J qq2TyU2J, float f10, Function1 function1, Continuation continuation) {
        MY3jR mY3jR;
        Function1 function2;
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
        Object objDUI84 = mY3jR.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = mY3jR.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(objDUI84);
            androidx.compose.ui.VVpVRy vVpVRy = this.zDWsfFRp;
            AAnYcst aAnYcst = new AAnYcst(f10, function1, qq2TyU2J, null);
            mY3jR.L$0 = function1;
            mY3jR.label = 1;
            objDUI84 = kotlinx.coroutines.HicDZW.dUI84(vVpVRy, aAnYcst, mY3jR);
            if (objDUI84 == coroutine_suspended) {
                return coroutine_suspended;
            }
            function2 = function1;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            function2 = (Function1) mY3jR.L$0;
            ResultKt.throwOnFailure(objDUI84);
        }
        androidx.compose.foundation.gestures.snapping.MY3jR mY3jR2 = (androidx.compose.foundation.gestures.snapping.MY3jR) objDUI84;
        function2.invoke(Boxing.boxFloat(0.0f));
        return mY3jR2;
    }

    public final boolean zPJpxWz(float f10, float f11) {
        return Math.abs(PGzD6265.eszJ2B0a(this.aXYSYCVY, 0.0f, f11)) >= Math.abs(f10);
    }
}
