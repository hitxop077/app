package androidx.compose.material;

import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w {
    public static final MY3jR mTWLV = new MY3jR(null);
    public final Function0 aXYSYCVY;
    public final androidx.compose.runtime.FjjWA4N dUI84;
    public final androidx.compose.animation.core.HicDZW eLbhX59K;
    public final Function1 eszJ2B0a;
    public final Function1 zDWsfFRp;
    public final ECK8f ivfTYNl = new ECK8f();
    public final androidx.compose.foundation.gestures.XR9Xco osx7Pl0E = new GU39Hcg();
    public final QwG7ExJ oZ7qYn = SvaBAkIt.ivfTYNl(new JQAVH());
    public final QwG7ExJ rjljd6i = SvaBAkIt.ivfTYNl(new W7Cnq5());
    public final androidx.compose.runtime.BcXKTU zPJpxWz = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(Float.NaN);
    public final QwG7ExJ qLLw0g = SvaBAkIt.zDWsfFRp(SvaBAkIt.oyaOvpOs(), new HicDZW());
    public final androidx.compose.runtime.BcXKTU q1ORKN = androidx.compose.runtime.IvVqPzQ.eszJ2B0a(0.0f);
    public final androidx.compose.runtime.FjjWA4N uTIfLNK0 = AWBQ0Hz.ivfTYNl(null, null, 2, null);
    public final androidx.compose.runtime.FjjWA4N uYRSwDm = AWBQ0Hz.ivfTYNl(androidx.compose.material.RFQ3AA8.oZ7qYn(), null, 2, null);
    public final androidx.compose.material.AAnYcst yxejkub = new XbU7b();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LNd998w.this.rjljd6i(null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements androidx.compose.foundation.gestures.XR9Xco {
        public final AAnYcst eszJ2B0a;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements androidx.compose.foundation.gestures.NUIvmoc {
            public final /* synthetic */ LNd998w eszJ2B0a;

            public AAnYcst(LNd998w lNd998w) {
                this.eszJ2B0a = lNd998w;
            }

            @Override // androidx.compose.foundation.gestures.NUIvmoc
            public void eszJ2B0a(float f10) {
                androidx.compose.material.AAnYcst.aXYSYCVY(this.eszJ2B0a.yxejkub, this.eszJ2B0a.eImdmIyv(f10), 0.0f, 2, null);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function3 {
            final /* synthetic */ Function2<androidx.compose.foundation.gestures.NUIvmoc, Continuation<? super Unit>, Object> $block;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Function2 function2, Continuation continuation) {
                super(3, continuation);
                this.$block = function2;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(androidx.compose.material.AAnYcst aAnYcst, RkdvoZ rkdvoZ, Continuation<? super Unit> continuation) {
                return GU39Hcg.this.new MY3jR(this.$block, continuation).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    AAnYcst aAnYcst = GU39Hcg.this.eszJ2B0a;
                    Function2<androidx.compose.foundation.gestures.NUIvmoc, Continuation<? super Unit>, Object> function2 = this.$block;
                    this.label = 1;
                    if (function2.invoke(aAnYcst, this) == coroutine_suspended) {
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
        }

        public GU39Hcg() {
            this.eszJ2B0a = new AAnYcst(LNd998w.this);
        }

        @Override // androidx.compose.foundation.gestures.XR9Xco
        public Object aXYSYCVY(androidx.compose.foundation.ZQB7k zQB7k, Function2 function2, Continuation continuation) throws Throwable {
            Object objRjljd6i = LNd998w.this.rjljd6i(zQB7k, new MY3jR(function2, null), continuation);
            return objRjljd6i == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRjljd6i : Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends Lambda implements Function0 {
        public HicDZW() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            float fIvfTYNl = LNd998w.this.uYRSwDm().ivfTYNl(LNd998w.this.jAM6dcNA());
            float fIvfTYNl2 = LNd998w.this.uYRSwDm().ivfTYNl(LNd998w.this.mTWLV()) - fIvfTYNl;
            float fAbs = Math.abs(fIvfTYNl2);
            float f10 = 1.0f;
            if (!Float.isNaN(fAbs) && fAbs > 1.0E-6f) {
                float fMK94T = (LNd998w.this.mK94T() - fIvfTYNl) / fIvfTYNl2;
                if (fMK94T < 1.0E-6f) {
                    f10 = 0.0f;
                } else if (fMK94T <= 0.999999f) {
                    f10 = fMK94T;
                }
            }
            return Float.valueOf(f10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH extends Lambda implements Function0 {
        public JQAVH() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Object objRtsRj = LNd998w.this.rtsRj();
            if (objRtsRj != null) {
                return objRtsRj;
            }
            LNd998w lNd998w = LNd998w.this;
            float fBsO5Vo = lNd998w.bsO5Vo();
            return !Float.isNaN(fBsO5Vo) ? lNd998w.q1ORKN(fBsO5Vo, lNd998w.jAM6dcNA(), 0.0f) : lNd998w.jAM6dcNA();
        }
    }

    /* JADX INFO: renamed from: androidx.compose.material.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0443LNd998w extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C0443LNd998w(Continuation<? super C0443LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LNd998w.this.zPJpxWz(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI extends Lambda implements Function0 {
        final /* synthetic */ Object $targetValue;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Lx1jI(Object obj) {
            super(0);
            this.$targetValue = obj;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m145invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m145invoke() {
            androidx.compose.material.AAnYcst aAnYcst = LNd998w.this.yxejkub;
            LNd998w lNd998w = LNd998w.this;
            Object obj = this.$targetValue;
            float fIvfTYNl = lNd998w.uYRSwDm().ivfTYNl(obj);
            if (!Float.isNaN(fIvfTYNl)) {
                androidx.compose.material.AAnYcst.aXYSYCVY(aAnYcst, fIvfTYNl, 0.0f, 2, null);
                lNd998w.wtGiK9b(null);
            }
            lNd998w.nyeBEo(obj);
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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends SuspendLambda implements Function1 {
        final /* synthetic */ Function4<androidx.compose.material.AAnYcst, RkdvoZ, Object, Continuation<? super Unit>, Object> $block;
        final /* synthetic */ Object $targetValue;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ Function4<androidx.compose.material.AAnYcst, RkdvoZ, Object, Continuation<? super Unit>, Object> $block;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ LNd998w this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AAnYcst(Function4<? super androidx.compose.material.AAnYcst, ? super RkdvoZ, Object, ? super Continuation<? super Unit>, ? extends Object> function4, LNd998w lNd998w, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.$block = function4;
                this.this$0 = lNd998w;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AAnYcst aAnYcst = new AAnYcst(this.$block, this.this$0, continuation);
                aAnYcst.L$0 = obj;
                return aAnYcst;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    Pair pair = (Pair) this.L$0;
                    RkdvoZ rkdvoZ = (RkdvoZ) pair.component1();
                    Object objComponent2 = pair.component2();
                    Function4<androidx.compose.material.AAnYcst, RkdvoZ, Object, Continuation<? super Unit>, Object> function4 = this.$block;
                    androidx.compose.material.AAnYcst aAnYcst = this.this$0.yxejkub;
                    this.label = 1;
                    if (function4.invoke(aAnYcst, rkdvoZ, objComponent2, this) == coroutine_suspended) {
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
            public final Object invoke(Pair<? extends RkdvoZ, Object> pair, Continuation<? super Unit> continuation) {
                return ((AAnYcst) create(pair, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function0 {
            final /* synthetic */ LNd998w this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(LNd998w lNd998w) {
                super(0);
                this.this$0 = lNd998w;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Pair<RkdvoZ, Object> invoke() {
                return TuplesKt.to(this.this$0.uYRSwDm(), this.this$0.sMxPLer());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public N1vNRFSd(Object obj, Function4<? super androidx.compose.material.AAnYcst, ? super RkdvoZ, Object, ? super Continuation<? super Unit>, ? extends Object> function4, Continuation<? super N1vNRFSd> continuation) {
            super(1, continuation);
            this.$targetValue = obj;
            this.$block = function4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return LNd998w.this.new N1vNRFSd(this.$targetValue, this.$block, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                LNd998w.this.wtGiK9b(this.$targetValue);
                MY3jR mY3jR = new MY3jR(LNd998w.this);
                AAnYcst aAnYcst = new AAnYcst(this.$block, LNd998w.this, null);
                this.label = 1;
                if (androidx.compose.material.RFQ3AA8.rjljd6i(mY3jR, aAnYcst, this) == coroutine_suspended) {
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

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((N1vNRFSd) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function1 {
        final /* synthetic */ Function3<androidx.compose.material.AAnYcst, RkdvoZ, Continuation<? super Unit>, Object> $block;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ Function3<androidx.compose.material.AAnYcst, RkdvoZ, Continuation<? super Unit>, Object> $block;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ LNd998w this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AAnYcst(Function3<? super androidx.compose.material.AAnYcst, ? super RkdvoZ, ? super Continuation<? super Unit>, ? extends Object> function3, LNd998w lNd998w, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.$block = function3;
                this.this$0 = lNd998w;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AAnYcst aAnYcst = new AAnYcst(this.$block, this.this$0, continuation);
                aAnYcst.L$0 = obj;
                return aAnYcst;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(RkdvoZ rkdvoZ, Continuation<? super Unit> continuation) {
                return ((AAnYcst) create(rkdvoZ, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    RkdvoZ rkdvoZ = (RkdvoZ) this.L$0;
                    Function3<androidx.compose.material.AAnYcst, RkdvoZ, Continuation<? super Unit>, Object> function3 = this.$block;
                    androidx.compose.material.AAnYcst aAnYcst = this.this$0.yxejkub;
                    this.label = 1;
                    if (function3.invoke(aAnYcst, rkdvoZ, this) == coroutine_suspended) {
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
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function0 {
            final /* synthetic */ LNd998w this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(LNd998w lNd998w) {
                super(0);
                this.this$0 = lNd998w;
            }

            @Override // kotlin.jvm.functions.Function0
            public final RkdvoZ invoke() {
                return this.this$0.uYRSwDm();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RFQ3AA8(Function3<? super androidx.compose.material.AAnYcst, ? super RkdvoZ, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super RFQ3AA8> continuation) {
            super(1, continuation);
            this.$block = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return LNd998w.this.new RFQ3AA8(this.$block, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                MY3jR mY3jR = new MY3jR(LNd998w.this);
                AAnYcst aAnYcst = new AAnYcst(this.$block, LNd998w.this, null);
                this.label = 1;
                if (androidx.compose.material.RFQ3AA8.rjljd6i(mY3jR, aAnYcst, this) == coroutine_suspended) {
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

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((RFQ3AA8) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends Lambda implements Function0 {
        public W7Cnq5() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Object objRtsRj = LNd998w.this.rtsRj();
            if (objRtsRj != null) {
                return objRtsRj;
            }
            LNd998w lNd998w = LNd998w.this;
            float fBsO5Vo = lNd998w.bsO5Vo();
            return !Float.isNaN(fBsO5Vo) ? lNd998w.uTIfLNK0(fBsO5Vo, lNd998w.jAM6dcNA()) : lNd998w.jAM6dcNA();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements androidx.compose.material.AAnYcst {
        public XbU7b() {
        }

        @Override // androidx.compose.material.AAnYcst
        public void eszJ2B0a(float f10, float f11) {
            LNd998w.this.gA0EO(f10);
            LNd998w.this.jdF33N(f11);
        }
    }

    public LNd998w(Object obj, Function1 function1, Function0 function0, androidx.compose.animation.core.HicDZW hicDZW, Function1 function2) {
        this.eszJ2B0a = function1;
        this.aXYSYCVY = function0;
        this.eLbhX59K = hicDZW;
        this.zDWsfFRp = function2;
        this.dUI84 = AWBQ0Hz.ivfTYNl(obj, null, 2, null);
    }

    public static /* synthetic */ void ceTXybVl(LNd998w lNd998w, RkdvoZ rkdvoZ, Object obj, int i10, Object obj2) {
        if ((i10 & 2) != 0 && (Float.isNaN(lNd998w.bsO5Vo()) || (obj = rkdvoZ.aXYSYCVY(lNd998w.bsO5Vo())) == null)) {
            obj = lNd998w.sMxPLer();
        }
        lNd998w.egsKh(rkdvoZ, obj);
    }

    public static /* synthetic */ Object qLLw0g(LNd998w lNd998w, Object obj, androidx.compose.foundation.ZQB7k zQB7k, Function4 function4, Continuation continuation, int i10, Object obj2) throws Throwable {
        if ((i10 & 2) != 0) {
            zQB7k = androidx.compose.foundation.ZQB7k.Default;
        }
        return lNd998w.zPJpxWz(obj, zQB7k, function4, continuation);
    }

    public final float bsO5Vo() {
        return this.zPJpxWz.eszJ2B0a();
    }

    public final boolean c1pvtY() {
        return rtsRj() != null;
    }

    public final float eImdmIyv(float f10) {
        return RangesKt.coerceIn((Float.isNaN(bsO5Vo()) ? 0.0f : bsO5Vo()) + f10, uYRSwDm().zDWsfFRp(), uYRSwDm().osx7Pl0E());
    }

    public final void eTQUrp(RkdvoZ rkdvoZ) {
        this.uYRSwDm.setValue(rkdvoZ);
    }

    public final void egsKh(RkdvoZ rkdvoZ, Object obj) {
        if (Intrinsics.areEqual(uYRSwDm(), rkdvoZ)) {
            return;
        }
        eTQUrp(rkdvoZ);
        if (z3luKc(obj)) {
            return;
        }
        wtGiK9b(obj);
    }

    public final Object fk0tr(float f10, Continuation continuation) throws Throwable {
        Object objJAM6dcNA = jAM6dcNA();
        Object objQ1ORKN = q1ORKN(mK94T(), objJAM6dcNA, f10);
        if (((Boolean) this.zDWsfFRp.invoke(objQ1ORKN)).booleanValue()) {
            Object objOsx7Pl0E = androidx.compose.material.RFQ3AA8.osx7Pl0E(this, objQ1ORKN, f10, continuation);
            return objOsx7Pl0E == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOsx7Pl0E : Unit.INSTANCE;
        }
        Object objOsx7Pl0E2 = androidx.compose.material.RFQ3AA8.osx7Pl0E(this, objJAM6dcNA, f10, continuation);
        return objOsx7Pl0E2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOsx7Pl0E2 : Unit.INSTANCE;
    }

    public final void gA0EO(float f10) {
        this.zPJpxWz.mTWLV(f10);
    }

    public final Object jAM6dcNA() {
        return this.dUI84.getValue();
    }

    public final void jdF33N(float f10) {
        this.q1ORKN.mTWLV(f10);
    }

    public final float mK94T() {
        if (Float.isNaN(bsO5Vo())) {
            throw new IllegalStateException("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        }
        return bsO5Vo();
    }

    public final Object mTWLV() {
        return this.rjljd6i.getValue();
    }

    public final float n84TFkA9() {
        return this.q1ORKN.eszJ2B0a();
    }

    public final void nyeBEo(Object obj) {
        this.dUI84.setValue(obj);
    }

    public final androidx.compose.foundation.gestures.XR9Xco oyaOvpOs() {
        return this.osx7Pl0E;
    }

    public final Object q1ORKN(float f10, Object obj, float f11) {
        RkdvoZ rkdvoZUYRSwDm = uYRSwDm();
        float fIvfTYNl = rkdvoZUYRSwDm.ivfTYNl(obj);
        float fFloatValue = ((Number) this.aXYSYCVY.invoke()).floatValue();
        if (fIvfTYNl != f10 && !Float.isNaN(fIvfTYNl)) {
            if (fIvfTYNl < f10) {
                if (f11 >= fFloatValue) {
                    Object objEszJ2B0a = rkdvoZUYRSwDm.eszJ2B0a(f10, true);
                    Intrinsics.checkNotNull(objEszJ2B0a);
                    return objEszJ2B0a;
                }
                Object objEszJ2B0a2 = rkdvoZUYRSwDm.eszJ2B0a(f10, true);
                Intrinsics.checkNotNull(objEszJ2B0a2);
                if (f10 >= Math.abs(fIvfTYNl + Math.abs(((Number) this.eszJ2B0a.invoke(Float.valueOf(Math.abs(rkdvoZUYRSwDm.ivfTYNl(objEszJ2B0a2) - fIvfTYNl)))).floatValue()))) {
                    return objEszJ2B0a2;
                }
            } else {
                if (f11 <= (-fFloatValue)) {
                    Object objEszJ2B0a3 = rkdvoZUYRSwDm.eszJ2B0a(f10, false);
                    Intrinsics.checkNotNull(objEszJ2B0a3);
                    return objEszJ2B0a3;
                }
                Object objEszJ2B0a4 = rkdvoZUYRSwDm.eszJ2B0a(f10, false);
                Intrinsics.checkNotNull(objEszJ2B0a4);
                float fAbs = Math.abs(fIvfTYNl - Math.abs(((Number) this.eszJ2B0a.invoke(Float.valueOf(Math.abs(fIvfTYNl - rkdvoZUYRSwDm.ivfTYNl(objEszJ2B0a4))))).floatValue()));
                if (f10 >= 0.0f ? f10 <= fAbs : Math.abs(f10) >= fAbs) {
                    return objEszJ2B0a4;
                }
            }
        }
        return obj;
    }

    public final Function1 rJCQt16() {
        return this.zDWsfFRp;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object rjljd6i(androidx.compose.foundation.ZQB7k zQB7k, Function3 function3, Continuation continuation) throws Throwable {
        AAnYcst aAnYcst;
        LNd998w lNd998w;
        Object objAXYSYCVY;
        Object objAXYSYCVY2;
        if (continuation instanceof AAnYcst) {
            aAnYcst = (AAnYcst) continuation;
            int i10 = aAnYcst.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aAnYcst.label = i10 - Integer.MIN_VALUE;
            } else {
                aAnYcst = new AAnYcst(continuation);
            }
        } else {
            aAnYcst = new AAnYcst(continuation);
        }
        Object obj = aAnYcst.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst.label;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            lNd998w = (LNd998w) aAnYcst.L$0;
            try {
                ResultKt.throwOnFailure(obj);
                objAXYSYCVY2 = lNd998w.uYRSwDm().aXYSYCVY(lNd998w.bsO5Vo());
                if (objAXYSYCVY2 != null && Math.abs(lNd998w.bsO5Vo() - lNd998w.uYRSwDm().ivfTYNl(objAXYSYCVY2)) <= 0.5f && ((Boolean) lNd998w.zDWsfFRp.invoke(objAXYSYCVY2)).booleanValue()) {
                    lNd998w.nyeBEo(objAXYSYCVY2);
                }
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                th = th2;
                objAXYSYCVY = lNd998w.uYRSwDm().aXYSYCVY(lNd998w.bsO5Vo());
                if (objAXYSYCVY != null) {
                    lNd998w.nyeBEo(objAXYSYCVY);
                }
                throw th;
            }
        }
        ResultKt.throwOnFailure(obj);
        try {
            ECK8f eCK8f = this.ivfTYNl;
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(function3, null);
            aAnYcst.L$0 = this;
            aAnYcst.label = 1;
            if (eCK8f.zDWsfFRp(zQB7k, rfq3aa8, aAnYcst) == coroutine_suspended) {
                return coroutine_suspended;
            }
            lNd998w = this;
            objAXYSYCVY2 = lNd998w.uYRSwDm().aXYSYCVY(lNd998w.bsO5Vo());
            if (objAXYSYCVY2 != null) {
                lNd998w.nyeBEo(objAXYSYCVY2);
            }
            return Unit.INSTANCE;
        } catch (Throwable th3) {
            th = th3;
            lNd998w = this;
            objAXYSYCVY = lNd998w.uYRSwDm().aXYSYCVY(lNd998w.bsO5Vo());
            if (objAXYSYCVY != null && Math.abs(lNd998w.bsO5Vo() - lNd998w.uYRSwDm().ivfTYNl(objAXYSYCVY)) <= 0.5f && ((Boolean) lNd998w.zDWsfFRp.invoke(objAXYSYCVY)).booleanValue()) {
                lNd998w.nyeBEo(objAXYSYCVY);
            }
            throw th;
        }
    }

    public final Object rtsRj() {
        return this.uTIfLNK0.getValue();
    }

    public final Object sMxPLer() {
        return this.oZ7qYn.getValue();
    }

    public final Object uTIfLNK0(float f10, Object obj) {
        RkdvoZ rkdvoZUYRSwDm = uYRSwDm();
        float fIvfTYNl = rkdvoZUYRSwDm.ivfTYNl(obj);
        if (fIvfTYNl != f10 && !Float.isNaN(fIvfTYNl)) {
            if (fIvfTYNl < f10) {
                Object objEszJ2B0a = rkdvoZUYRSwDm.eszJ2B0a(f10, true);
                if (objEszJ2B0a != null) {
                    return objEszJ2B0a;
                }
            } else {
                Object objEszJ2B0a2 = rkdvoZUYRSwDm.eszJ2B0a(f10, false);
                if (objEszJ2B0a2 != null) {
                    return objEszJ2B0a2;
                }
            }
        }
        return obj;
    }

    public final RkdvoZ uYRSwDm() {
        return (RkdvoZ) this.uYRSwDm.getValue();
    }

    public final void wtGiK9b(Object obj) {
        this.uTIfLNK0.setValue(obj);
    }

    public final androidx.compose.animation.core.HicDZW yxejkub() {
        return this.eLbhX59K;
    }

    public final boolean z3luKc(Object obj) {
        return this.ivfTYNl.ivfTYNl(new Lx1jI(obj));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zPJpxWz(Object obj, androidx.compose.foundation.ZQB7k zQB7k, Function4 function4, Continuation continuation) throws Throwable {
        C0443LNd998w c0443LNd998w;
        LNd998w lNd998w;
        Object objAXYSYCVY;
        Object objAXYSYCVY2;
        if (continuation instanceof C0443LNd998w) {
            c0443LNd998w = (C0443LNd998w) continuation;
            int i10 = c0443LNd998w.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0443LNd998w.label = i10 - Integer.MIN_VALUE;
            } else {
                c0443LNd998w = new C0443LNd998w(continuation);
            }
        } else {
            c0443LNd998w = new C0443LNd998w(continuation);
        }
        Object obj2 = c0443LNd998w.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c0443LNd998w.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj2);
            if (uYRSwDm().eLbhX59K(obj)) {
                try {
                    ECK8f eCK8f = this.ivfTYNl;
                    N1vNRFSd n1vNRFSd = new N1vNRFSd(obj, function4, null);
                    c0443LNd998w.L$0 = this;
                    c0443LNd998w.label = 1;
                    if (eCK8f.zDWsfFRp(zQB7k, n1vNRFSd, c0443LNd998w) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    lNd998w = this;
                    lNd998w.wtGiK9b(null);
                    objAXYSYCVY2 = lNd998w.uYRSwDm().aXYSYCVY(lNd998w.bsO5Vo());
                    if (objAXYSYCVY2 != null) {
                        lNd998w.nyeBEo(objAXYSYCVY2);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    lNd998w = this;
                    lNd998w.wtGiK9b(null);
                    objAXYSYCVY = lNd998w.uYRSwDm().aXYSYCVY(lNd998w.bsO5Vo());
                    if (objAXYSYCVY != null) {
                        lNd998w.nyeBEo(objAXYSYCVY);
                    }
                    throw th;
                }
            } else {
                nyeBEo(obj);
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            lNd998w = (LNd998w) c0443LNd998w.L$0;
            try {
                ResultKt.throwOnFailure(obj2);
                lNd998w.wtGiK9b(null);
                objAXYSYCVY2 = lNd998w.uYRSwDm().aXYSYCVY(lNd998w.bsO5Vo());
                if (objAXYSYCVY2 != null && Math.abs(lNd998w.bsO5Vo() - lNd998w.uYRSwDm().ivfTYNl(objAXYSYCVY2)) <= 0.5f && ((Boolean) lNd998w.zDWsfFRp.invoke(objAXYSYCVY2)).booleanValue()) {
                    lNd998w.nyeBEo(objAXYSYCVY2);
                }
            } catch (Throwable th3) {
                th = th3;
                lNd998w.wtGiK9b(null);
                objAXYSYCVY = lNd998w.uYRSwDm().aXYSYCVY(lNd998w.bsO5Vo());
                if (objAXYSYCVY != null && Math.abs(lNd998w.bsO5Vo() - lNd998w.uYRSwDm().ivfTYNl(objAXYSYCVY)) <= 0.5f && ((Boolean) lNd998w.zDWsfFRp.invoke(objAXYSYCVY)).booleanValue()) {
                    lNd998w.nyeBEo(objAXYSYCVY);
                }
                throw th;
            }
        }
        return Unit.INSTANCE;
    }
}
