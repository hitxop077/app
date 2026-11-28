package androidx.compose.foundation.gestures;

import androidx.compose.foundation.VX4rr;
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
public final class N1vNRFSd {
    public static final AAnYcst mTWLV = new AAnYcst(null);
    public final Function0 aXYSYCVY;
    public final FjjWA4N dUI84;
    public final androidx.compose.animation.core.HicDZW eLbhX59K;
    public final Function1 eszJ2B0a;
    public final Function1 ivfTYNl;
    public final FjjWA4N oZ7qYn;
    public final VX4rr osx7Pl0E;
    public final BcXKTU q1ORKN;
    public final QwG7ExJ qLLw0g;
    public final QwG7ExJ rjljd6i;
    public final FjjWA4N uTIfLNK0;
    public final FjjWA4N uYRSwDm;
    public final XbU7b yxejkub;
    public final androidx.compose.animation.core.RkdvoZ zDWsfFRp;
    public final BcXKTU zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends Lambda implements Function0 {
        public GU39Hcg() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            Object objRJCQt16 = N1vNRFSd.this.rJCQt16();
            if (objRJCQt16 != null) {
                return objRJCQt16;
            }
            N1vNRFSd n1vNRFSd = N1vNRFSd.this;
            if (Float.isNaN(n1vNRFSd.rtsRj())) {
                return n1vNRFSd.yxejkub();
            }
            Object objAXYSYCVY = n1vNRFSd.uTIfLNK0().aXYSYCVY(n1vNRFSd.rtsRj());
            return objAXYSYCVY == null ? n1vNRFSd.yxejkub() : objAXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public LNd998w(Continuation<? super LNd998w> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return N1vNRFSd.this.rjljd6i(null, null, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(Object obj) {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.gestures.N1vNRFSd$N1vNRFSd, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0338N1vNRFSd extends SuspendLambda implements Function1 {
        final /* synthetic */ Function4<androidx.compose.foundation.gestures.AAnYcst, O5Z56VT6, Object, Continuation<? super Unit>, Object> $block;
        final /* synthetic */ Object $targetValue;
        int label;

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.N1vNRFSd$N1vNRFSd$AAnYcst */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ Function4<androidx.compose.foundation.gestures.AAnYcst, O5Z56VT6, Object, Continuation<? super Unit>, Object> $block;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ N1vNRFSd this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AAnYcst(Function4<? super androidx.compose.foundation.gestures.AAnYcst, ? super O5Z56VT6, Object, ? super Continuation<? super Unit>, ? extends Object> function4, N1vNRFSd n1vNRFSd, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.$block = function4;
                this.this$0 = n1vNRFSd;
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
                    O5Z56VT6 o5z56vt6 = (O5Z56VT6) pair.component1();
                    Object objComponent2 = pair.component2();
                    Function4<androidx.compose.foundation.gestures.AAnYcst, O5Z56VT6, Object, Continuation<? super Unit>, Object> function4 = this.$block;
                    XbU7b xbU7b = this.this$0.yxejkub;
                    this.label = 1;
                    if (function4.invoke(xbU7b, o5z56vt6, objComponent2, this) == coroutine_suspended) {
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
            public final Object invoke(Pair<? extends O5Z56VT6, Object> pair, Continuation<? super Unit> continuation) {
                return ((AAnYcst) create(pair, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.N1vNRFSd$N1vNRFSd$MY3jR */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function0 {
            final /* synthetic */ N1vNRFSd this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(N1vNRFSd n1vNRFSd) {
                super(0);
                this.this$0 = n1vNRFSd;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Pair<O5Z56VT6, Object> invoke() {
                return TuplesKt.to(this.this$0.uTIfLNK0(), this.this$0.bsO5Vo());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C0338N1vNRFSd(Object obj, Function4<? super androidx.compose.foundation.gestures.AAnYcst, ? super O5Z56VT6, Object, ? super Continuation<? super Unit>, ? extends Object> function4, Continuation<? super C0338N1vNRFSd> continuation) {
            super(1, continuation);
            this.$targetValue = obj;
            this.$block = function4;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return N1vNRFSd.this.new C0338N1vNRFSd(this.$targetValue, this.$block, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                N1vNRFSd.this.nyeBEo(this.$targetValue);
                MY3jR mY3jR = new MY3jR(N1vNRFSd.this);
                AAnYcst aAnYcst = new AAnYcst(this.$block, N1vNRFSd.this, null);
                this.label = 1;
                if (androidx.compose.foundation.gestures.RFQ3AA8.jAM6dcNA(mY3jR, aAnYcst, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            if (((Boolean) N1vNRFSd.this.uYRSwDm().invoke(this.$targetValue)).booleanValue()) {
                N1vNRFSd.this.yxejkub.eszJ2B0a(N1vNRFSd.this.uTIfLNK0().ivfTYNl(this.$targetValue), N1vNRFSd.this.jAM6dcNA());
                N1vNRFSd.this.gA0EO(this.$targetValue);
                N1vNRFSd.this.eTQUrp(this.$targetValue);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super Unit> continuation) {
            return ((C0338N1vNRFSd) create(continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends SuspendLambda implements Function1 {
        final /* synthetic */ Function3<androidx.compose.foundation.gestures.AAnYcst, O5Z56VT6, Continuation<? super Unit>, Object> $block;
        int label;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends SuspendLambda implements Function2 {
            final /* synthetic */ Function3<androidx.compose.foundation.gestures.AAnYcst, O5Z56VT6, Continuation<? super Unit>, Object> $block;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ N1vNRFSd this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AAnYcst(Function3<? super androidx.compose.foundation.gestures.AAnYcst, ? super O5Z56VT6, ? super Continuation<? super Unit>, ? extends Object> function3, N1vNRFSd n1vNRFSd, Continuation<? super AAnYcst> continuation) {
                super(2, continuation);
                this.$block = function3;
                this.this$0 = n1vNRFSd;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AAnYcst aAnYcst = new AAnYcst(this.$block, this.this$0, continuation);
                aAnYcst.L$0 = obj;
                return aAnYcst;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(O5Z56VT6 o5z56vt6, Continuation<? super Unit> continuation) {
                return ((AAnYcst) create(o5z56vt6, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    O5Z56VT6 o5z56vt6 = (O5Z56VT6) this.L$0;
                    Function3<androidx.compose.foundation.gestures.AAnYcst, O5Z56VT6, Continuation<? super Unit>, Object> function3 = this.$block;
                    XbU7b xbU7b = this.this$0.yxejkub;
                    this.label = 1;
                    if (function3.invoke(xbU7b, o5z56vt6, this) == coroutine_suspended) {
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
            final /* synthetic */ N1vNRFSd this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(N1vNRFSd n1vNRFSd) {
                super(0);
                this.this$0 = n1vNRFSd;
            }

            @Override // kotlin.jvm.functions.Function0
            public final O5Z56VT6 invoke() {
                return this.this$0.uTIfLNK0();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RFQ3AA8(Function3<? super androidx.compose.foundation.gestures.AAnYcst, ? super O5Z56VT6, ? super Continuation<? super Unit>, ? extends Object> function3, Continuation<? super RFQ3AA8> continuation) {
            super(1, continuation);
            this.$block = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return N1vNRFSd.this.new RFQ3AA8(this.$block, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                MY3jR mY3jR = new MY3jR(N1vNRFSd.this);
                AAnYcst aAnYcst = new AAnYcst(this.$block, N1vNRFSd.this, null);
                this.label = 1;
                if (androidx.compose.foundation.gestures.RFQ3AA8.jAM6dcNA(mY3jR, aAnYcst, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Object objAXYSYCVY = N1vNRFSd.this.uTIfLNK0().aXYSYCVY(N1vNRFSd.this.rtsRj());
            if (objAXYSYCVY != null) {
                if (Math.abs(N1vNRFSd.this.rtsRj() - N1vNRFSd.this.uTIfLNK0().ivfTYNl(objAXYSYCVY)) < 0.5f && ((Boolean) N1vNRFSd.this.uYRSwDm().invoke(objAXYSYCVY)).booleanValue()) {
                    N1vNRFSd.this.gA0EO(objAXYSYCVY);
                    N1vNRFSd.this.eTQUrp(objAXYSYCVY);
                }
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
        public final Float invoke() {
            float fIvfTYNl = N1vNRFSd.this.uTIfLNK0().ivfTYNl(N1vNRFSd.this.oyaOvpOs());
            float fIvfTYNl2 = N1vNRFSd.this.uTIfLNK0().ivfTYNl(N1vNRFSd.this.bsO5Vo()) - fIvfTYNl;
            float fAbs = Math.abs(fIvfTYNl2);
            float f10 = 1.0f;
            if (!Float.isNaN(fAbs) && fAbs > 1.0E-6f) {
                float fEImdmIyv = (N1vNRFSd.this.eImdmIyv() - fIvfTYNl) / fIvfTYNl2;
                if (fEImdmIyv < 1.0E-6f) {
                    f10 = 0.0f;
                } else if (fEImdmIyv <= 0.999999f) {
                    f10 = fEImdmIyv;
                }
            }
            return Float.valueOf(f10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements androidx.compose.foundation.gestures.AAnYcst {
        public Object aXYSYCVY;
        public float eLbhX59K = Float.NaN;
        public Object eszJ2B0a;

        public XbU7b() {
        }

        public final void eLbhX59K(boolean z10) {
            if (N1vNRFSd.this.rtsRj() == N1vNRFSd.this.uTIfLNK0().ivfTYNl(N1vNRFSd.this.yxejkub())) {
                Object objEszJ2B0a = N1vNRFSd.this.uTIfLNK0().eszJ2B0a(N1vNRFSd.this.rtsRj() + (z10 ? 1.0f : -1.0f), z10);
                if (objEszJ2B0a == null) {
                    objEszJ2B0a = N1vNRFSd.this.yxejkub();
                }
                if (z10) {
                    this.eszJ2B0a = N1vNRFSd.this.yxejkub();
                    this.aXYSYCVY = objEszJ2B0a;
                } else {
                    this.eszJ2B0a = objEszJ2B0a;
                    this.aXYSYCVY = N1vNRFSd.this.yxejkub();
                }
            } else {
                Object objEszJ2B0a2 = N1vNRFSd.this.uTIfLNK0().eszJ2B0a(N1vNRFSd.this.rtsRj(), false);
                if (objEszJ2B0a2 == null) {
                    objEszJ2B0a2 = N1vNRFSd.this.yxejkub();
                }
                Object objEszJ2B0a3 = N1vNRFSd.this.uTIfLNK0().eszJ2B0a(N1vNRFSd.this.rtsRj(), true);
                if (objEszJ2B0a3 == null) {
                    objEszJ2B0a3 = N1vNRFSd.this.yxejkub();
                }
                this.eszJ2B0a = objEszJ2B0a2;
                this.aXYSYCVY = objEszJ2B0a3;
            }
            O5Z56VT6 o5z56vt6UTIfLNK0 = N1vNRFSd.this.uTIfLNK0();
            Object obj = this.eszJ2B0a;
            Intrinsics.checkNotNull(obj);
            float fIvfTYNl = o5z56vt6UTIfLNK0.ivfTYNl(obj);
            O5Z56VT6 o5z56vt6UTIfLNK1 = N1vNRFSd.this.uTIfLNK0();
            Object obj2 = this.aXYSYCVY;
            Intrinsics.checkNotNull(obj2);
            this.eLbhX59K = Math.abs(fIvfTYNl - o5z56vt6UTIfLNK1.ivfTYNl(obj2));
        }

        @Override // androidx.compose.foundation.gestures.AAnYcst
        public void eszJ2B0a(float f10, float f11) {
            float fRtsRj = N1vNRFSd.this.rtsRj();
            N1vNRFSd.this.jdF33N(f10);
            N1vNRFSd.this.wtGiK9b(f11);
            if (Float.isNaN(fRtsRj)) {
                return;
            }
            zDWsfFRp(f10 >= fRtsRj);
        }

        public final void zDWsfFRp(boolean z10) {
            eLbhX59K(z10);
            if (Math.abs(N1vNRFSd.this.rtsRj() - N1vNRFSd.this.uTIfLNK0().ivfTYNl(N1vNRFSd.this.yxejkub())) >= this.eLbhX59K / 2.0f) {
                Object objYxejkub = z10 ? this.aXYSYCVY : this.eszJ2B0a;
                if (objYxejkub == null) {
                    objYxejkub = N1vNRFSd.this.yxejkub();
                }
                if (((Boolean) N1vNRFSd.this.uYRSwDm().invoke(objYxejkub)).booleanValue()) {
                    N1vNRFSd.this.eTQUrp(objYxejkub);
                }
            }
        }
    }

    public N1vNRFSd(Object obj, Function1 function1, Function0 function0, androidx.compose.animation.core.HicDZW hicDZW, androidx.compose.animation.core.RkdvoZ rkdvoZ, Function1 function2) {
        this.eszJ2B0a = function1;
        this.aXYSYCVY = function0;
        this.eLbhX59K = hicDZW;
        this.zDWsfFRp = rkdvoZ;
        this.ivfTYNl = function2;
        this.osx7Pl0E = new VX4rr();
        this.dUI84 = AWBQ0Hz.ivfTYNl(obj, null, 2, null);
        this.oZ7qYn = AWBQ0Hz.ivfTYNl(obj, null, 2, null);
        this.rjljd6i = SvaBAkIt.ivfTYNl(new GU39Hcg());
        this.zPJpxWz = IvVqPzQ.eszJ2B0a(Float.NaN);
        this.qLLw0g = SvaBAkIt.zDWsfFRp(SvaBAkIt.oyaOvpOs(), new W7Cnq5());
        this.q1ORKN = IvVqPzQ.eszJ2B0a(0.0f);
        this.uTIfLNK0 = AWBQ0Hz.ivfTYNl(null, null, 2, null);
        this.uYRSwDm = AWBQ0Hz.ivfTYNl(androidx.compose.foundation.gestures.RFQ3AA8.yxejkub(), null, 2, null);
        this.yxejkub = new XbU7b();
    }

    public static /* synthetic */ void ceTXybVl(N1vNRFSd n1vNRFSd, O5Z56VT6 o5z56vt6, Object obj, int i10, Object obj2) {
        if ((i10 & 2) != 0 && (Float.isNaN(n1vNRFSd.rtsRj()) || (obj = o5z56vt6.aXYSYCVY(n1vNRFSd.rtsRj())) == null)) {
            obj = n1vNRFSd.bsO5Vo();
        }
        n1vNRFSd.egsKh(o5z56vt6, obj);
    }

    public static /* synthetic */ Object qLLw0g(N1vNRFSd n1vNRFSd, Object obj, ZQB7k zQB7k, Function4 function4, Continuation continuation, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            zQB7k = ZQB7k.Default;
        }
        return n1vNRFSd.rjljd6i(obj, zQB7k, function4, continuation);
    }

    public static /* synthetic */ Object zPJpxWz(N1vNRFSd n1vNRFSd, ZQB7k zQB7k, Function3 function3, Continuation continuation, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            zQB7k = ZQB7k.Default;
        }
        return n1vNRFSd.oZ7qYn(zQB7k, function3, continuation);
    }

    public final Object bsO5Vo() {
        return this.rjljd6i.getValue();
    }

    public final float c1pvtY(float f10) {
        return RangesKt.coerceIn((Float.isNaN(rtsRj()) ? 0.0f : rtsRj()) + f10, uTIfLNK0().zDWsfFRp(), uTIfLNK0().osx7Pl0E());
    }

    public final float eImdmIyv() {
        if (Float.isNaN(rtsRj())) {
            throw new IllegalStateException("The offset was read before being initialized. Did you access the offset in a phase before layout, like effects or composition?");
        }
        return rtsRj();
    }

    public final void eTQUrp(Object obj) {
        this.dUI84.setValue(obj);
    }

    public final void egsKh(O5Z56VT6 o5z56vt6, Object obj) {
        if (Intrinsics.areEqual(uTIfLNK0(), o5z56vt6)) {
            return;
        }
        mK94T(o5z56vt6);
        if (z3luKc(obj)) {
            return;
        }
        nyeBEo(obj);
    }

    public final Object fk0tr(float f10, Continuation continuation) {
        Object objYxejkub = yxejkub();
        Object objQ1ORKN = q1ORKN(eImdmIyv(), objYxejkub, f10);
        return ((Boolean) this.ivfTYNl.invoke(objQ1ORKN)).booleanValue() ? androidx.compose.foundation.gestures.RFQ3AA8.uTIfLNK0(this, objQ1ORKN, f10, continuation) : androidx.compose.foundation.gestures.RFQ3AA8.uTIfLNK0(this, objYxejkub, f10, continuation);
    }

    public final void gA0EO(Object obj) {
        this.oZ7qYn.setValue(obj);
    }

    public final float jAM6dcNA() {
        return this.q1ORKN.eszJ2B0a();
    }

    public final void jdF33N(float f10) {
        this.zPJpxWz.mTWLV(f10);
    }

    public final void mK94T(O5Z56VT6 o5z56vt6) {
        this.uYRSwDm.setValue(o5z56vt6);
    }

    public final androidx.compose.animation.core.RkdvoZ mTWLV() {
        return this.zDWsfFRp;
    }

    public final androidx.compose.animation.core.HicDZW n84TFkA9() {
        return this.eLbhX59K;
    }

    public final void nyeBEo(Object obj) {
        this.uTIfLNK0.setValue(obj);
    }

    public final Object oZ7qYn(ZQB7k zQB7k, Function3 function3, Continuation continuation) {
        Object objZDWsfFRp = this.osx7Pl0E.zDWsfFRp(zQB7k, new RFQ3AA8(function3, null), continuation);
        return objZDWsfFRp == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZDWsfFRp : Unit.INSTANCE;
    }

    public final Object oyaOvpOs() {
        return this.oZ7qYn.getValue();
    }

    public final Object q1ORKN(float f10, Object obj, float f11) {
        O5Z56VT6 o5z56vt6UTIfLNK0 = uTIfLNK0();
        float fIvfTYNl = o5z56vt6UTIfLNK0.ivfTYNl(obj);
        float fFloatValue = ((Number) this.aXYSYCVY.invoke()).floatValue();
        if (fIvfTYNl != f10 && !Float.isNaN(fIvfTYNl)) {
            if (Math.abs(f11) >= Math.abs(fFloatValue)) {
                Object objEszJ2B0a = o5z56vt6UTIfLNK0.eszJ2B0a(f10, Math.signum(f11) > 0.0f);
                Intrinsics.checkNotNull(objEszJ2B0a);
                return objEszJ2B0a;
            }
            Object objEszJ2B0a2 = o5z56vt6UTIfLNK0.eszJ2B0a(f10, f10 - fIvfTYNl > 0.0f);
            Intrinsics.checkNotNull(objEszJ2B0a2);
            if (Math.abs(fIvfTYNl - f10) > Math.abs(((Number) this.eszJ2B0a.invoke(Float.valueOf(Math.abs(fIvfTYNl - o5z56vt6UTIfLNK0.ivfTYNl(objEszJ2B0a2))))).floatValue())) {
                return objEszJ2B0a2;
            }
        }
        return obj;
    }

    public final Object rJCQt16() {
        return this.uTIfLNK0.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object rjljd6i(Object obj, ZQB7k zQB7k, Function4 function4, Continuation continuation) throws Throwable {
        LNd998w lNd998w;
        N1vNRFSd n1vNRFSd;
        if (continuation instanceof LNd998w) {
            lNd998w = (LNd998w) continuation;
            int i10 = lNd998w.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                lNd998w.label = i10 - Integer.MIN_VALUE;
            } else {
                lNd998w = new LNd998w(continuation);
            }
        } else {
            lNd998w = new LNd998w(continuation);
        }
        Object obj2 = lNd998w.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = lNd998w.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj2);
            if (uTIfLNK0().eLbhX59K(obj)) {
                try {
                    VX4rr vX4rr = this.osx7Pl0E;
                    C0338N1vNRFSd c0338N1vNRFSd = new C0338N1vNRFSd(obj, function4, null);
                    lNd998w.L$0 = this;
                    lNd998w.label = 1;
                    if (vX4rr.zDWsfFRp(zQB7k, c0338N1vNRFSd, lNd998w) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    n1vNRFSd = this;
                    n1vNRFSd.nyeBEo(null);
                } catch (Throwable th2) {
                    th = th2;
                    n1vNRFSd = this;
                    n1vNRFSd.nyeBEo(null);
                    throw th;
                }
            } else if (((Boolean) this.ivfTYNl.invoke(obj)).booleanValue()) {
                gA0EO(obj);
                eTQUrp(obj);
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n1vNRFSd = (N1vNRFSd) lNd998w.L$0;
            try {
                ResultKt.throwOnFailure(obj2);
                n1vNRFSd.nyeBEo(null);
            } catch (Throwable th3) {
                th = th3;
                n1vNRFSd.nyeBEo(null);
                throw th;
            }
        }
        return Unit.INSTANCE;
    }

    public final float rtsRj() {
        return this.zPJpxWz.eszJ2B0a();
    }

    public final boolean sMxPLer() {
        return rJCQt16() != null;
    }

    public final O5Z56VT6 uTIfLNK0() {
        return (O5Z56VT6) this.uYRSwDm.getValue();
    }

    public final Function1 uYRSwDm() {
        return this.ivfTYNl;
    }

    public final void wtGiK9b(float f10) {
        this.q1ORKN.mTWLV(f10);
    }

    public final Object yxejkub() {
        return this.dUI84.getValue();
    }

    public final boolean z3luKc(Object obj) {
        VX4rr vX4rr = this.osx7Pl0E;
        boolean zDUI84 = vX4rr.dUI84();
        if (!zDUI84) {
            return zDUI84;
        }
        try {
            XbU7b xbU7b = this.yxejkub;
            float fIvfTYNl = uTIfLNK0().ivfTYNl(obj);
            if (!Float.isNaN(fIvfTYNl)) {
                androidx.compose.foundation.gestures.AAnYcst.aXYSYCVY(xbU7b, fIvfTYNl, 0.0f, 2, null);
                nyeBEo(null);
            }
            eTQUrp(obj);
            gA0EO(obj);
            return zDUI84;
        } finally {
            vX4rr.rjljd6i();
        }
    }

    public /* synthetic */ N1vNRFSd(Object obj, O5Z56VT6 o5z56vt6, Function1 function1, Function0 function0, androidx.compose.animation.core.HicDZW hicDZW, androidx.compose.animation.core.RkdvoZ rkdvoZ, Function1 function2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(obj, o5z56vt6, function1, function0, hicDZW, rkdvoZ, (i10 & 64) != 0 ? MY3jR.INSTANCE : function2);
    }

    public N1vNRFSd(Object obj, O5Z56VT6 o5z56vt6, Function1 function1, Function0 function0, androidx.compose.animation.core.HicDZW hicDZW, androidx.compose.animation.core.RkdvoZ rkdvoZ, Function1 function2) {
        this(obj, function1, function0, hicDZW, rkdvoZ, function2);
        mK94T(o5z56vt6);
        z3luKc(obj);
    }
}
