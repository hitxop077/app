package androidx.compose.material3.internal;

import androidx.compose.foundation.ZQB7k;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.BcXKTU;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.IvVqPzQ;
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
    public final FjjWA4N dUI84;
    public final androidx.compose.animation.core.HicDZW eLbhX59K;
    public final Function1 eszJ2B0a;
    public final Function1 zDWsfFRp;
    public final SFMiYa ivfTYNl = new SFMiYa();
    public final androidx.compose.foundation.gestures.XR9Xco osx7Pl0E = new GU39Hcg();
    public final QwG7ExJ oZ7qYn = SvaBAkIt.ivfTYNl(new JQAVH());
    public final QwG7ExJ rjljd6i = SvaBAkIt.ivfTYNl(new W7Cnq5());
    public final BcXKTU zPJpxWz = IvVqPzQ.eszJ2B0a(Float.NaN);
    public final QwG7ExJ qLLw0g = SvaBAkIt.zDWsfFRp(SvaBAkIt.oyaOvpOs(), new HicDZW());
    public final BcXKTU q1ORKN = IvVqPzQ.eszJ2B0a(0.0f);
    public final FjjWA4N uTIfLNK0 = AWBQ0Hz.ivfTYNl(null, null, 2, null);
    public final FjjWA4N uYRSwDm = AWBQ0Hz.ivfTYNl(androidx.compose.material3.internal.RFQ3AA8.dUI84(), null, 2, null);
    public final androidx.compose.material3.internal.AAnYcst yxejkub = new XbU7b();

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
                androidx.compose.material3.internal.AAnYcst.aXYSYCVY(this.eszJ2B0a.yxejkub, this.eszJ2B0a.mK94T(f10), 0.0f, 2, null);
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
            public final Object invoke(androidx.compose.material3.internal.AAnYcst aAnYcst, androidx.compose.material3.internal.GU39Hcg gU39Hcg, Continuation<? super Unit> continuation) {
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
        public Object aXYSYCVY(ZQB7k zQB7k, Function2 function2, Continuation continuation) throws Throwable {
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
            float fIvfTYNl = LNd998w.this.yxejkub().ivfTYNl(LNd998w.this.rtsRj());
            float fIvfTYNl2 = LNd998w.this.yxejkub().ivfTYNl(LNd998w.this.rJCQt16()) - fIvfTYNl;
            float fAbs = Math.abs(fIvfTYNl2);
            float f10 = 1.0f;
            if (!Float.isNaN(fAbs) && fAbs > 1.0E-6f) {
                float fETQUrp = (LNd998w.this.eTQUrp() - fIvfTYNl) / fIvfTYNl2;
                if (fETQUrp < 1.0E-6f) {
                    f10 = 0.0f;
                } else if (fETQUrp <= 0.999999f) {
                    f10 = fETQUrp;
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
            Object objOyaOvpOs = LNd998w.this.oyaOvpOs();
            if (objOyaOvpOs != null) {
                return objOyaOvpOs;
            }
            LNd998w lNd998w = LNd998w.this;
            float fSMxPLer = lNd998w.sMxPLer();
            return !Float.isNaN(fSMxPLer) ? lNd998w.q1ORKN(fSMxPLer, lNd998w.rtsRj(), 0.0f) : lNd998w.rtsRj();
        }
    }

    /* JADX INFO: renamed from: androidx.compose.material3.internal.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0479LNd998w extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C0479LNd998w(Continuation<? super C0479LNd998w> continuation) {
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
            m171invoke();
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m171invoke() {
            androidx.compose.material3.internal.AAnYcst aAnYcst = LNd998w.this.yxejkub;
            LNd998w lNd998w = LNd998w.this;
            Object obj = this.$targetValue;
            float fIvfTYNl = lNd998w.yxejkub().ivfTYNl(obj);
            if (!Float.isNaN(fIvfTYNl)) {
                androidx.compose.material3.internal.AAnYcst.aXYSYCVY(aAnYcst, fIvfTYNl, 0.0f, 2, null);
                lNd998w.jdF33N(null);
            }
            lNd998w.wtGiK9b(obj);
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
        final /* synthetic */ Function4<androidx.compose.material3.internal.AAnYcst, androidx.compose.material3.internal.GU39Hcg, Object, Continuation<? super Unit>, Object> $block;
        final /* synthetic */ Object $targetValue;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ Function4<androidx.compose.material3.internal.AAnYcst, androidx.compose.material3.internal.GU39Hcg, Object, Continuation<? super Unit>, Object> $block;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ LNd998w this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AAnYcst(Function4<? super androidx.compose.material3.internal.AAnYcst, ? super androidx.compose.material3.internal.GU39Hcg, Object, ? super Continuation<? super Unit>, ? extends Object> function4, LNd998w lNd998w, Continuation<? super AAnYcst> continuation) {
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
                    androidx.compose.material3.internal.GU39Hcg gU39Hcg = (androidx.compose.material3.internal.GU39Hcg) pair.component1();
                    Object objComponent2 = pair.component2();
                    Function4<androidx.compose.material3.internal.AAnYcst, androidx.compose.material3.internal.GU39Hcg, Object, Continuation<? super Unit>, Object> function4 = this.$block;
                    androidx.compose.material3.internal.AAnYcst aAnYcst = this.this$0.yxejkub;
                    this.label = 1;
                    if (function4.invoke(aAnYcst, gU39Hcg, objComponent2, this) == coroutine_suspended) {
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
            public final Object invoke(Pair<? extends androidx.compose.material3.internal.GU39Hcg, Object> pair, Continuation<? super Unit> continuation) {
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
            public final Pair<androidx.compose.material3.internal.GU39Hcg, Object> invoke() {
                return TuplesKt.to(this.this$0.yxejkub(), this.this$0.c1pvtY());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public N1vNRFSd(Object obj, Function4<? super androidx.compose.material3.internal.AAnYcst, ? super androidx.compose.material3.internal.GU39Hcg, Object, ? super Continuation<? super Unit>, ? extends Object> function4, Continuation<? super N1vNRFSd> continuation) {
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
                LNd998w.this.jdF33N(this.$targetValue);
                MY3jR mY3jR = new MY3jR(LNd998w.this);
                AAnYcst aAnYcst = new AAnYcst(this.$block, LNd998w.this, null);
                this.label = 1;
                if (androidx.compose.material3.internal.RFQ3AA8.oZ7qYn(mY3jR, aAnYcst, this) == coroutine_suspended) {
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
        final /* synthetic */ Function3<androidx.compose.material3.internal.AAnYcst, androidx.compose.material3.internal.GU39Hcg, Continuation<? super Unit>, Object> $block;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ Function3<androidx.compose.material3.internal.AAnYcst, androidx.compose.material3.internal.GU39Hcg, Continuation<? super Unit>, Object> $block;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ LNd998w this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AAnYcst(Function3<? super androidx.compose.material3.internal.AAnYcst, ? super androidx.compose.material3.internal.GU39Hcg, ? super Continuation<? super Unit>, ? extends Object> function3, LNd998w lNd998w, Continuation<? super AAnYcst> continuation) {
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
            public final Object invoke(androidx.compose.material3.internal.GU39Hcg gU39Hcg, Continuation<? super Unit> continuation) {
                return ((AAnYcst) create(gU39Hcg, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    androidx.compose.material3.internal.GU39Hcg gU39Hcg = (androidx.compose.material3.internal.GU39Hcg) this.L$0;
                    Function3<androidx.compose.material3.internal.AAnYcst, androidx.compose.material3.internal.GU39Hcg, Continuation<? super Unit>, Object> function3 = this.$block;
                    androidx.compose.material3.internal.AAnYcst aAnYcst = this.this$0.yxejkub;
                    this.label = 1;
                    if (function3.invoke(aAnYcst, gU39Hcg, this) == coroutine_suspended) {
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
            public final androidx.compose.material3.internal.GU39Hcg invoke() {
                return this.this$0.yxejkub();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RFQ3AA8(Function3<? super androidx.compose.material3.internal.AAnYcst, ? super androidx.compose.material3.internal.GU39Hcg, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super RFQ3AA8> continuation) {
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
                if (androidx.compose.material3.internal.RFQ3AA8.oZ7qYn(mY3jR, aAnYcst, this) == coroutine_suspended) {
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
            Object objOyaOvpOs = LNd998w.this.oyaOvpOs();
            if (objOyaOvpOs != null) {
                return objOyaOvpOs;
            }
            LNd998w lNd998w = LNd998w.this;
            float fSMxPLer = lNd998w.sMxPLer();
            return !Float.isNaN(fSMxPLer) ? lNd998w.uTIfLNK0(fSMxPLer, lNd998w.rtsRj()) : lNd998w.rtsRj();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements androidx.compose.material3.internal.AAnYcst {
        public XbU7b() {
        }

        @Override // androidx.compose.material3.internal.AAnYcst
        public void eszJ2B0a(float f10, float f11) {
            LNd998w.this.fk0tr(f10);
            LNd998w.this.gA0EO(f11);
        }
    }

    public LNd998w(Object obj, Function1 function1, Function0 function0, androidx.compose.animation.core.HicDZW hicDZW, Function1 function2) {
        this.eszJ2B0a = function1;
        this.aXYSYCVY = function0;
        this.eLbhX59K = hicDZW;
        this.zDWsfFRp = function2;
        this.dUI84 = AWBQ0Hz.ivfTYNl(obj, null, 2, null);
    }

    public static /* synthetic */ Object qLLw0g(LNd998w lNd998w, Object obj, ZQB7k zQB7k, Function4 function4, Continuation continuation, int i10, Object obj2) throws Throwable {
        if ((i10 & 2) != 0) {
            zQB7k = ZQB7k.Default;
        }
        return lNd998w.zPJpxWz(obj, zQB7k, function4, continuation);
    }

    public final float bsO5Vo() {
        return this.q1ORKN.eszJ2B0a();
    }

    public final Object c1pvtY() {
        return this.oZ7qYn.getValue();
    }

    public final void ceTXybVl(androidx.compose.material3.internal.GU39Hcg gU39Hcg, Object obj) {
        if (Intrinsics.areEqual(yxejkub(), gU39Hcg)) {
            return;
        }
        nyeBEo(gU39Hcg);
        if (egsKh(obj)) {
            return;
        }
        jdF33N(obj);
    }

    public final boolean eImdmIyv() {
        return oyaOvpOs() != null;
    }

    public final float eTQUrp() {
        if (Float.isNaN(sMxPLer())) {
            throw new IllegalStateException("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        }
        return sMxPLer();
    }

    public final boolean egsKh(Object obj) {
        return this.ivfTYNl.ivfTYNl(new Lx1jI(obj));
    }

    public final void fk0tr(float f10) {
        this.zPJpxWz.mTWLV(f10);
    }

    public final void gA0EO(float f10) {
        this.q1ORKN.mTWLV(f10);
    }

    public final Function1 jAM6dcNA() {
        return this.zDWsfFRp;
    }

    public final void jdF33N(Object obj) {
        this.uTIfLNK0.setValue(obj);
    }

    public final float mK94T(float f10) {
        return RangesKt.coerceIn((Float.isNaN(sMxPLer()) ? 0.0f : sMxPLer()) + f10, yxejkub().zDWsfFRp(), yxejkub().osx7Pl0E());
    }

    public final androidx.compose.animation.core.HicDZW mTWLV() {
        return this.eLbhX59K;
    }

    public final androidx.compose.foundation.gestures.XR9Xco n84TFkA9() {
        return this.osx7Pl0E;
    }

    public final void nyeBEo(androidx.compose.material3.internal.GU39Hcg gU39Hcg) {
        this.uYRSwDm.setValue(gU39Hcg);
    }

    public final Object oyaOvpOs() {
        return this.uTIfLNK0.getValue();
    }

    public final Object q1ORKN(float f10, Object obj, float f11) {
        androidx.compose.material3.internal.GU39Hcg gU39HcgYxejkub = yxejkub();
        float fIvfTYNl = gU39HcgYxejkub.ivfTYNl(obj);
        float fFloatValue = ((Number) this.aXYSYCVY.invoke()).floatValue();
        if (fIvfTYNl != f10 && !Float.isNaN(fIvfTYNl)) {
            if (fIvfTYNl < f10) {
                if (f11 >= fFloatValue) {
                    Object objEszJ2B0a = gU39HcgYxejkub.eszJ2B0a(f10, true);
                    Intrinsics.checkNotNull(objEszJ2B0a);
                    return objEszJ2B0a;
                }
                Object objEszJ2B0a2 = gU39HcgYxejkub.eszJ2B0a(f10, true);
                Intrinsics.checkNotNull(objEszJ2B0a2);
                if (f10 >= Math.abs(fIvfTYNl + Math.abs(((Number) this.eszJ2B0a.invoke(Float.valueOf(Math.abs(gU39HcgYxejkub.ivfTYNl(objEszJ2B0a2) - fIvfTYNl)))).floatValue()))) {
                    return objEszJ2B0a2;
                }
            } else {
                if (f11 <= (-fFloatValue)) {
                    Object objEszJ2B0a3 = gU39HcgYxejkub.eszJ2B0a(f10, false);
                    Intrinsics.checkNotNull(objEszJ2B0a3);
                    return objEszJ2B0a3;
                }
                Object objEszJ2B0a4 = gU39HcgYxejkub.eszJ2B0a(f10, false);
                Intrinsics.checkNotNull(objEszJ2B0a4);
                float fAbs = Math.abs(fIvfTYNl - Math.abs(((Number) this.eszJ2B0a.invoke(Float.valueOf(Math.abs(fIvfTYNl - gU39HcgYxejkub.ivfTYNl(objEszJ2B0a4))))).floatValue()));
                if (f10 >= 0.0f ? f10 <= fAbs : Math.abs(f10) >= fAbs) {
                    return objEszJ2B0a4;
                }
            }
        }
        return obj;
    }

    public final Object rJCQt16() {
        return this.rjljd6i.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object rjljd6i(ZQB7k zQB7k, Function3 function3, Continuation continuation) throws Throwable {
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
                objAXYSYCVY2 = lNd998w.yxejkub().aXYSYCVY(lNd998w.sMxPLer());
                if (objAXYSYCVY2 != null && Math.abs(lNd998w.sMxPLer() - lNd998w.yxejkub().ivfTYNl(objAXYSYCVY2)) <= 0.5f && ((Boolean) lNd998w.zDWsfFRp.invoke(objAXYSYCVY2)).booleanValue()) {
                    lNd998w.wtGiK9b(objAXYSYCVY2);
                }
                return Unit.INSTANCE;
            } catch (Throwable th2) {
                th = th2;
                objAXYSYCVY = lNd998w.yxejkub().aXYSYCVY(lNd998w.sMxPLer());
                if (objAXYSYCVY != null) {
                    lNd998w.wtGiK9b(objAXYSYCVY);
                }
                throw th;
            }
        }
        ResultKt.throwOnFailure(obj);
        try {
            SFMiYa sFMiYa = this.ivfTYNl;
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(function3, null);
            aAnYcst.L$0 = this;
            aAnYcst.label = 1;
            if (sFMiYa.zDWsfFRp(zQB7k, rfq3aa8, aAnYcst) == coroutine_suspended) {
                return coroutine_suspended;
            }
            lNd998w = this;
            objAXYSYCVY2 = lNd998w.yxejkub().aXYSYCVY(lNd998w.sMxPLer());
            if (objAXYSYCVY2 != null) {
                lNd998w.wtGiK9b(objAXYSYCVY2);
            }
            return Unit.INSTANCE;
        } catch (Throwable th3) {
            th = th3;
            lNd998w = this;
            objAXYSYCVY = lNd998w.yxejkub().aXYSYCVY(lNd998w.sMxPLer());
            if (objAXYSYCVY != null && Math.abs(lNd998w.sMxPLer() - lNd998w.yxejkub().ivfTYNl(objAXYSYCVY)) <= 0.5f && ((Boolean) lNd998w.zDWsfFRp.invoke(objAXYSYCVY)).booleanValue()) {
                lNd998w.wtGiK9b(objAXYSYCVY);
            }
            throw th;
        }
    }

    public final Object rtsRj() {
        return this.dUI84.getValue();
    }

    public final float sMxPLer() {
        return this.zPJpxWz.eszJ2B0a();
    }

    public final Object uTIfLNK0(float f10, Object obj) {
        androidx.compose.material3.internal.GU39Hcg gU39HcgYxejkub = yxejkub();
        float fIvfTYNl = gU39HcgYxejkub.ivfTYNl(obj);
        if (fIvfTYNl != f10 && !Float.isNaN(fIvfTYNl)) {
            if (fIvfTYNl < f10) {
                Object objEszJ2B0a = gU39HcgYxejkub.eszJ2B0a(f10, true);
                if (objEszJ2B0a != null) {
                    return objEszJ2B0a;
                }
            } else {
                Object objEszJ2B0a2 = gU39HcgYxejkub.eszJ2B0a(f10, false);
                if (objEszJ2B0a2 != null) {
                    return objEszJ2B0a2;
                }
            }
        }
        return obj;
    }

    public final float uYRSwDm(float f10) {
        float fMK94T = mK94T(f10);
        float fSMxPLer = Float.isNaN(sMxPLer()) ? 0.0f : sMxPLer();
        fk0tr(fMK94T);
        return fMK94T - fSMxPLer;
    }

    public final void wtGiK9b(Object obj) {
        this.dUI84.setValue(obj);
    }

    public final androidx.compose.material3.internal.GU39Hcg yxejkub() {
        return (androidx.compose.material3.internal.GU39Hcg) this.uYRSwDm.getValue();
    }

    public final Object z3luKc(float f10, Continuation continuation) throws Throwable {
        Object objRtsRj = rtsRj();
        Object objQ1ORKN = q1ORKN(eTQUrp(), objRtsRj, f10);
        if (((Boolean) this.zDWsfFRp.invoke(objQ1ORKN)).booleanValue()) {
            Object objZDWsfFRp = androidx.compose.material3.internal.RFQ3AA8.zDWsfFRp(this, objQ1ORKN, f10, continuation);
            return objZDWsfFRp == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZDWsfFRp : Unit.INSTANCE;
        }
        Object objZDWsfFRp2 = androidx.compose.material3.internal.RFQ3AA8.zDWsfFRp(this, objRtsRj, f10, continuation);
        return objZDWsfFRp2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZDWsfFRp2 : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zPJpxWz(Object obj, ZQB7k zQB7k, Function4 function4, Continuation continuation) throws Throwable {
        C0479LNd998w c0479LNd998w;
        LNd998w lNd998w;
        Object objAXYSYCVY;
        Object objAXYSYCVY2;
        if (continuation instanceof C0479LNd998w) {
            c0479LNd998w = (C0479LNd998w) continuation;
            int i10 = c0479LNd998w.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                c0479LNd998w.label = i10 - Integer.MIN_VALUE;
            } else {
                c0479LNd998w = new C0479LNd998w(continuation);
            }
        } else {
            c0479LNd998w = new C0479LNd998w(continuation);
        }
        Object obj2 = c0479LNd998w.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = c0479LNd998w.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj2);
            if (yxejkub().eLbhX59K(obj)) {
                try {
                    SFMiYa sFMiYa = this.ivfTYNl;
                    N1vNRFSd n1vNRFSd = new N1vNRFSd(obj, function4, null);
                    c0479LNd998w.L$0 = this;
                    c0479LNd998w.label = 1;
                    if (sFMiYa.zDWsfFRp(zQB7k, n1vNRFSd, c0479LNd998w) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    lNd998w = this;
                    lNd998w.jdF33N(null);
                    objAXYSYCVY2 = lNd998w.yxejkub().aXYSYCVY(lNd998w.sMxPLer());
                    if (objAXYSYCVY2 != null) {
                        lNd998w.wtGiK9b(objAXYSYCVY2);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    lNd998w = this;
                    lNd998w.jdF33N(null);
                    objAXYSYCVY = lNd998w.yxejkub().aXYSYCVY(lNd998w.sMxPLer());
                    if (objAXYSYCVY != null) {
                        lNd998w.wtGiK9b(objAXYSYCVY);
                    }
                    throw th;
                }
            } else {
                wtGiK9b(obj);
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            lNd998w = (LNd998w) c0479LNd998w.L$0;
            try {
                ResultKt.throwOnFailure(obj2);
                lNd998w.jdF33N(null);
                objAXYSYCVY2 = lNd998w.yxejkub().aXYSYCVY(lNd998w.sMxPLer());
                if (objAXYSYCVY2 != null && Math.abs(lNd998w.sMxPLer() - lNd998w.yxejkub().ivfTYNl(objAXYSYCVY2)) <= 0.5f && ((Boolean) lNd998w.zDWsfFRp.invoke(objAXYSYCVY2)).booleanValue()) {
                    lNd998w.wtGiK9b(objAXYSYCVY2);
                }
            } catch (Throwable th3) {
                th = th3;
                lNd998w.jdF33N(null);
                objAXYSYCVY = lNd998w.yxejkub().aXYSYCVY(lNd998w.sMxPLer());
                if (objAXYSYCVY != null && Math.abs(lNd998w.sMxPLer() - lNd998w.yxejkub().ivfTYNl(objAXYSYCVY)) <= 0.5f && ((Boolean) lNd998w.zDWsfFRp.invoke(objAXYSYCVY)).booleanValue()) {
                    lNd998w.wtGiK9b(objAXYSYCVY);
                }
                throw th;
            }
        }
        return Unit.INSTANCE;
    }
}
