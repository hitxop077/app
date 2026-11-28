package androidx.compose.animation.core;

import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.QwG7ExJ;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR {
    public static final int uTIfLNK0 = 8;
    public final Object aXYSYCVY;
    public final ZQB7k dUI84;
    public final String eLbhX59K;
    public final Wg91SLQ eszJ2B0a;
    public final androidx.compose.runtime.FjjWA4N ivfTYNl;
    public final CuakH3s9 oZ7qYn;
    public final androidx.compose.runtime.FjjWA4N osx7Pl0E;
    public Gyx10a q1ORKN;
    public Gyx10a qLLw0g;
    public final Gyx10a rjljd6i;
    public final Lx1jI zDWsfFRp;
    public final Gyx10a zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function1 {
        final /* synthetic */ Object $targetValue;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(Object obj, Continuation<? super AAnYcst> continuation) {
            super(1, continuation);
            this.$targetValue = obj;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return MY3jR.this.new AAnYcst(this.$targetValue, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MY3jR.this.rjljd6i();
            Object objOZ7qYn = MY3jR.this.oZ7qYn(this.$targetValue);
            MY3jR.this.zPJpxWz().d3penA(objOZ7qYn);
            MY3jR.this.oyaOvpOs(objOZ7qYn);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: androidx.compose.animation.core.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0317MY3jR extends SuspendLambda implements Function1 {
        final /* synthetic */ LNd998w $animation;
        final /* synthetic */ Function1<MY3jR, Unit> $block;
        final /* synthetic */ Object $initialVelocity;
        final /* synthetic */ long $startTime;
        Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: androidx.compose.animation.core.MY3jR$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0318MY3jR extends Lambda implements Function1 {
            final /* synthetic */ Function1<MY3jR, Unit> $block;
            final /* synthetic */ Ref.BooleanRef $clampingNeeded;
            final /* synthetic */ Lx1jI $endState;
            final /* synthetic */ MY3jR this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C0318MY3jR(MY3jR mY3jR, Lx1jI lx1jI, Function1<? super MY3jR, Unit> function1, Ref.BooleanRef booleanRef) {
                super(1);
                this.this$0 = mY3jR;
                this.$endState = lx1jI;
                this.$block = function1;
                this.$clampingNeeded = booleanRef;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((GU39Hcg) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(GU39Hcg gU39Hcg) {
                PNhZ1c.yxejkub(gU39Hcg, this.this$0.zPJpxWz());
                Object objOZ7qYn = this.this$0.oZ7qYn(gU39Hcg.ivfTYNl());
                if (Intrinsics.areEqual(objOZ7qYn, gU39Hcg.ivfTYNl())) {
                    Function1<MY3jR, Unit> function1 = this.$block;
                    if (function1 != null) {
                        function1.invoke(this.this$0);
                        return;
                    }
                    return;
                }
                this.this$0.zPJpxWz().d3penA(objOZ7qYn);
                this.$endState.d3penA(objOZ7qYn);
                Function1<MY3jR, Unit> function2 = this.$block;
                if (function2 != null) {
                    function2.invoke(this.this$0);
                }
                gU39Hcg.eszJ2B0a();
                this.$clampingNeeded.element = true;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C0317MY3jR(Object obj, LNd998w lNd998w, long j10, Function1<? super MY3jR, Unit> function1, Continuation<? super C0317MY3jR> continuation) {
            super(1, continuation);
            this.$initialVelocity = obj;
            this.$animation = lNd998w;
            this.$startTime = j10;
            this.$block = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return MY3jR.this.new C0317MY3jR(this.$initialVelocity, this.$animation, this.$startTime, this.$block, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Lx1jI lx1jI;
            Ref.BooleanRef booleanRef;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            try {
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    MY3jR.this.zPJpxWz().f4bPf((Gyx10a) MY3jR.this.uTIfLNK0().eszJ2B0a().invoke(this.$initialVelocity));
                    MY3jR.this.oyaOvpOs(this.$animation.osx7Pl0E());
                    MY3jR.this.rtsRj(true);
                    Lx1jI lx1jIOZ7qYn = Bv3FS.oZ7qYn(MY3jR.this.zPJpxWz(), null, null, 0L, Long.MIN_VALUE, false, 23, null);
                    Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
                    LNd998w lNd998w = this.$animation;
                    long j10 = this.$startTime;
                    C0318MY3jR c0318MY3jR = new C0318MY3jR(MY3jR.this, lx1jIOZ7qYn, this.$block, booleanRef2);
                    this.L$0 = lx1jIOZ7qYn;
                    this.L$1 = booleanRef2;
                    this.label = 1;
                    if (PNhZ1c.eLbhX59K(lx1jIOZ7qYn, lNd998w, j10, c0318MY3jR, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    lx1jI = lx1jIOZ7qYn;
                    booleanRef = booleanRef2;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    booleanRef = (Ref.BooleanRef) this.L$1;
                    lx1jI = (Lx1jI) this.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                N1vNRFSd n1vNRFSd = booleanRef.element ? N1vNRFSd.BoundReached : N1vNRFSd.Finished;
                MY3jR.this.rjljd6i();
                return new W7Cnq5(lx1jI, n1vNRFSd);
            } catch (CancellationException e10) {
                MY3jR.this.rjljd6i();
                throw e10;
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super W7Cnq5> continuation) {
            return ((C0317MY3jR) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function1 {
        int label;

        public RFQ3AA8(Continuation<? super RFQ3AA8> continuation) {
            super(1, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return MY3jR.this.new RFQ3AA8(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            MY3jR.this.rjljd6i();
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public MY3jR(Object obj, Wg91SLQ wg91SLQ, Object obj2, String str) {
        this.eszJ2B0a = wg91SLQ;
        this.aXYSYCVY = obj2;
        this.eLbhX59K = str;
        this.zDWsfFRp = new Lx1jI(wg91SLQ, obj, null, 0L, 0L, false, 60, null);
        this.ivfTYNl = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
        this.osx7Pl0E = AWBQ0Hz.ivfTYNl(obj, null, 2, null);
        this.dUI84 = new ZQB7k();
        this.oZ7qYn = new CuakH3s9(0.0f, 0.0f, obj2, 3, null);
        Gyx10a gyx10aMTWLV = mTWLV();
        Gyx10a gyx10a = gyx10aMTWLV instanceof VVpVRy ? androidx.compose.animation.core.AAnYcst.ivfTYNl : gyx10aMTWLV instanceof SFMiYa ? androidx.compose.animation.core.AAnYcst.osx7Pl0E : gyx10aMTWLV instanceof U080F ? androidx.compose.animation.core.AAnYcst.dUI84 : androidx.compose.animation.core.AAnYcst.oZ7qYn;
        Intrinsics.checkNotNull(gyx10a, "null cannot be cast to non-null type V of androidx.compose.animation.core.Animatable");
        this.rjljd6i = gyx10a;
        Gyx10a gyx10aMTWLV2 = mTWLV();
        Gyx10a gyx10a2 = gyx10aMTWLV2 instanceof VVpVRy ? androidx.compose.animation.core.AAnYcst.eszJ2B0a : gyx10aMTWLV2 instanceof SFMiYa ? androidx.compose.animation.core.AAnYcst.aXYSYCVY : gyx10aMTWLV2 instanceof U080F ? androidx.compose.animation.core.AAnYcst.eLbhX59K : androidx.compose.animation.core.AAnYcst.zDWsfFRp;
        Intrinsics.checkNotNull(gyx10a2, "null cannot be cast to non-null type V of androidx.compose.animation.core.Animatable");
        this.zPJpxWz = gyx10a2;
        this.qLLw0g = gyx10a;
        this.q1ORKN = gyx10a2;
    }

    public static /* synthetic */ Object osx7Pl0E(MY3jR mY3jR, Object obj, HicDZW hicDZW, Object obj2, Function1 function1, Continuation continuation, int i10, Object obj3) {
        if ((i10 & 2) != 0) {
            hicDZW = mY3jR.oZ7qYn;
        }
        HicDZW hicDZW2 = hicDZW;
        if ((i10 & 4) != 0) {
            obj2 = mY3jR.yxejkub();
        }
        Object obj4 = obj2;
        if ((i10 & 8) != 0) {
            function1 = null;
        }
        return mY3jR.ivfTYNl(obj, hicDZW2, obj4, function1, continuation);
    }

    public final Object bsO5Vo(Continuation continuation) {
        Object objIvfTYNl = ZQB7k.ivfTYNl(this.dUI84, null, new RFQ3AA8(null), continuation, 1, null);
        return objIvfTYNl == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIvfTYNl : Unit.INSTANCE;
    }

    public final QwG7ExJ dUI84() {
        return this.zDWsfFRp;
    }

    public final Object ivfTYNl(Object obj, HicDZW hicDZW, Object obj2, Function1 function1, Continuation continuation) {
        return jAM6dcNA(XbU7b.eszJ2B0a(hicDZW, this.eszJ2B0a, uYRSwDm(), obj, obj2), obj2, function1, continuation);
    }

    public final Object jAM6dcNA(LNd998w lNd998w, Object obj, Function1 function1, Continuation continuation) {
        return ZQB7k.ivfTYNl(this.dUI84, null, new C0317MY3jR(obj, lNd998w, this.zDWsfFRp.yxejkub(), function1, null), continuation, 1, null);
    }

    public final Gyx10a mTWLV() {
        return this.zDWsfFRp.gA0EO();
    }

    public final Object n84TFkA9(Object obj, Continuation continuation) {
        Object objIvfTYNl = ZQB7k.ivfTYNl(this.dUI84, null, new AAnYcst(obj, null), continuation, 1, null);
        return objIvfTYNl == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIvfTYNl : Unit.INSTANCE;
    }

    public final Object oZ7qYn(Object obj) {
        if (Intrinsics.areEqual(this.qLLw0g, this.rjljd6i) && Intrinsics.areEqual(this.q1ORKN, this.zPJpxWz)) {
            return obj;
        }
        Gyx10a gyx10a = (Gyx10a) this.eszJ2B0a.eszJ2B0a().invoke(obj);
        int iAXYSYCVY = gyx10a.aXYSYCVY();
        boolean z10 = false;
        for (int i10 = 0; i10 < iAXYSYCVY; i10++) {
            if (gyx10a.eszJ2B0a(i10) < this.qLLw0g.eszJ2B0a(i10) || gyx10a.eszJ2B0a(i10) > this.q1ORKN.eszJ2B0a(i10)) {
                gyx10a.ivfTYNl(i10, RangesKt.coerceIn(gyx10a.eszJ2B0a(i10), this.qLLw0g.eszJ2B0a(i10), this.q1ORKN.eszJ2B0a(i10)));
                z10 = true;
            }
        }
        return z10 ? this.eszJ2B0a.aXYSYCVY().invoke(gyx10a) : obj;
    }

    public final void oyaOvpOs(Object obj) {
        this.osx7Pl0E.setValue(obj);
    }

    public final Object q1ORKN() {
        return this.osx7Pl0E.getValue();
    }

    public final String qLLw0g() {
        return this.eLbhX59K;
    }

    public final boolean rJCQt16() {
        return ((Boolean) this.ivfTYNl.getValue()).booleanValue();
    }

    public final void rjljd6i() {
        Lx1jI lx1jI = this.zDWsfFRp;
        lx1jI.gA0EO().zDWsfFRp();
        lx1jI.egsKh(Long.MIN_VALUE);
        rtsRj(false);
    }

    public final void rtsRj(boolean z10) {
        this.ivfTYNl.setValue(Boolean.valueOf(z10));
    }

    public final Wg91SLQ uTIfLNK0() {
        return this.eszJ2B0a;
    }

    public final Object uYRSwDm() {
        return this.zDWsfFRp.getValue();
    }

    public final Object yxejkub() {
        return this.eszJ2B0a.aXYSYCVY().invoke(mTWLV());
    }

    public final Lx1jI zPJpxWz() {
        return this.zDWsfFRp;
    }

    public /* synthetic */ MY3jR(Object obj, Wg91SLQ wg91SLQ, Object obj2, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, wg91SLQ, (i10 & 4) != 0 ? null : obj2, (i10 & 8) != 0 ? "Animatable" : str);
    }
}
