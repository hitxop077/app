package androidx.compose.animation.core;

import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class PNhZ1c {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AAnYcst(Continuation<? super AAnYcst> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PNhZ1c.eLbhX59K(null, null, 0L, null, this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg extends Lambda implements Function1 {
        public static final GU39Hcg INSTANCE = new GU39Hcg();

        public GU39Hcg() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.animation.core.GU39Hcg) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.animation.core.GU39Hcg gU39Hcg) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW extends Lambda implements Function1 {
        final /* synthetic */ Function1<Long, Object> $onFrame;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public HicDZW(Function1<? super Long, Object> function1) {
            super(1);
            this.$onFrame = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).longValue());
        }

        public final Object invoke(long j10) {
            return this.$onFrame.invoke(Long.valueOf(j10));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function1 {
        final /* synthetic */ androidx.compose.animation.core.LNd998w $animation;
        final /* synthetic */ Function1<androidx.compose.animation.core.GU39Hcg, Unit> $block;
        final /* synthetic */ float $durationScale;
        final /* synthetic */ Object $initialValue;
        final /* synthetic */ Gyx10a $initialVelocityVector;
        final /* synthetic */ Ref.ObjectRef<androidx.compose.animation.core.GU39Hcg> $lateInitScope;
        final /* synthetic */ Lx1jI $this_animate;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function0 {
            final /* synthetic */ Lx1jI $this_animate;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(Lx1jI lx1jI) {
                super(0);
                this.$this_animate = lx1jI;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m49invoke() {
                this.$this_animate.ceTXybVl(false);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m49invoke();
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public LNd998w(Ref.ObjectRef<androidx.compose.animation.core.GU39Hcg> objectRef, Object obj, androidx.compose.animation.core.LNd998w lNd998w, Gyx10a gyx10a, Lx1jI lx1jI, float f10, Function1<? super androidx.compose.animation.core.GU39Hcg, Unit> function1) {
            super(1);
            this.$lateInitScope = objectRef;
            this.$initialValue = obj;
            this.$animation = lNd998w;
            this.$initialVelocityVector = gyx10a;
            this.$this_animate = lx1jI;
            this.$durationScale = f10;
            this.$block = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Number) obj).longValue());
            return Unit.INSTANCE;
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [T, androidx.compose.animation.core.GU39Hcg] */
        public final void invoke(long j10) {
            Ref.ObjectRef<androidx.compose.animation.core.GU39Hcg> objectRef = this.$lateInitScope;
            ?? gU39Hcg = new androidx.compose.animation.core.GU39Hcg(this.$initialValue, this.$animation.zDWsfFRp(), this.$initialVelocityVector, j10, this.$animation.osx7Pl0E(), j10, true, new MY3jR(this.$this_animate));
            PNhZ1c.uTIfLNK0(gU39Hcg, j10, this.$durationScale, this.$animation, this.$this_animate, this.$block);
            objectRef.element = gU39Hcg;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ Function2<Object, Object, Unit> $block;
        final /* synthetic */ Wg91SLQ $typeConverter;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(Function2<Object, Object, Unit> function2, Wg91SLQ wg91SLQ) {
            super(1);
            this.$block = function2;
            this.$typeConverter = wg91SLQ;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.animation.core.GU39Hcg) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.animation.core.GU39Hcg gU39Hcg) {
            this.$block.invoke(gU39Hcg.ivfTYNl(), this.$typeConverter.aXYSYCVY().invoke(gU39Hcg.dUI84()));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function0 {
        final /* synthetic */ Lx1jI $this_animate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public N1vNRFSd(Lx1jI lx1jI) {
            super(0);
            this.$this_animate = lx1jI;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m50invoke() {
            this.$this_animate.ceTXybVl(false);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m50invoke();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        public static final RFQ3AA8 INSTANCE = new RFQ3AA8();

        public RFQ3AA8() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.animation.core.GU39Hcg) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.animation.core.GU39Hcg gU39Hcg) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends Lambda implements Function1 {
        public static final W7Cnq5 INSTANCE = new W7Cnq5();

        public W7Cnq5() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.animation.core.GU39Hcg) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.animation.core.GU39Hcg gU39Hcg) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function1 {
        final /* synthetic */ androidx.compose.animation.core.LNd998w $animation;
        final /* synthetic */ Function1<androidx.compose.animation.core.GU39Hcg, Unit> $block;
        final /* synthetic */ float $durationScale;
        final /* synthetic */ Ref.ObjectRef<androidx.compose.animation.core.GU39Hcg> $lateInitScope;
        final /* synthetic */ Lx1jI $this_animate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public XbU7b(Ref.ObjectRef<androidx.compose.animation.core.GU39Hcg> objectRef, float f10, androidx.compose.animation.core.LNd998w lNd998w, Lx1jI lx1jI, Function1<? super androidx.compose.animation.core.GU39Hcg, Unit> function1) {
            super(1);
            this.$lateInitScope = objectRef;
            this.$durationScale = f10;
            this.$animation = lNd998w;
            this.$this_animate = lx1jI;
            this.$block = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke(((Number) obj).longValue());
            return Unit.INSTANCE;
        }

        public final void invoke(long j10) {
            androidx.compose.animation.core.GU39Hcg gU39Hcg = this.$lateInitScope.element;
            Intrinsics.checkNotNull(gU39Hcg);
            PNhZ1c.uTIfLNK0(gU39Hcg, j10, this.$durationScale, this.$animation, this.$this_animate, this.$block);
        }
    }

    public static final Object aXYSYCVY(float f10, float f11, float f12, androidx.compose.animation.core.HicDZW hicDZW, Function2 function2, Continuation continuation) {
        Object objZDWsfFRp = zDWsfFRp(FjjWA4N.rjljd6i(FloatCompanionObject.INSTANCE), Boxing.boxFloat(f10), Boxing.boxFloat(f11), Boxing.boxFloat(f12), hicDZW, function2, continuation);
        return objZDWsfFRp == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objZDWsfFRp : Unit.INSTANCE;
    }

    public static final Object dUI84(Lx1jI lx1jI, RkdvoZ rkdvoZ, boolean z10, Function1 function1, Continuation continuation) {
        Object objELbhX59K = eLbhX59K(lx1jI, new LksRT6(rkdvoZ, lx1jI.sMxPLer(), lx1jI.getValue(), lx1jI.gA0EO()), z10 ? lx1jI.yxejkub() : Long.MIN_VALUE, function1, continuation);
        return objELbhX59K == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objELbhX59K : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:60:0x0140  */
    /* JADX WARN: Code duplicated, block: B:63:0x0149  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [T, androidx.compose.animation.core.GU39Hcg] */
    public static final Object eLbhX59K(Lx1jI lx1jI, androidx.compose.animation.core.LNd998w lNd998w, long j10, Function1 function1, Continuation continuation) {
        AAnYcst aAnYcst;
        Ref.ObjectRef objectRef;
        Lx1jI lx1jI2;
        Lx1jI lx1jI3;
        Ref.ObjectRef objectRef2;
        Function1 function2;
        androidx.compose.animation.core.GU39Hcg gU39Hcg;
        androidx.compose.animation.core.GU39Hcg gU39Hcg2;
        XbU7b xbU7b;
        androidx.compose.animation.core.LNd998w lNd998w2 = lNd998w;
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
        AAnYcst aAnYcst2 = aAnYcst;
        Object obj = aAnYcst2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = aAnYcst2.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            Object objIvfTYNl = lNd998w2.ivfTYNl(0L);
            Gyx10a gyx10aDUI84 = lNd998w2.dUI84(0L);
            objectRef = new Ref.ObjectRef();
            if (j10 == Long.MIN_VALUE) {
                try {
                    lx1jI2 = lx1jI;
                    try {
                        LNd998w lNd998w3 = new LNd998w(objectRef, objIvfTYNl, lNd998w2, gyx10aDUI84, lx1jI2, uYRSwDm(aAnYcst2.get$context()), function1);
                        objectRef2 = objectRef;
                        try {
                            aAnYcst2.L$0 = lx1jI2;
                            aAnYcst2.L$1 = lNd998w2;
                            aAnYcst2.L$2 = function1;
                            aAnYcst2.L$3 = objectRef2;
                            aAnYcst2.label = 1;
                            if (qLLw0g(lNd998w2, lNd998w3, aAnYcst2) != coroutine_suspended) {
                                lx1jI3 = lx1jI2;
                                function2 = function1;
                                objectRef = objectRef2;
                            }
                            return coroutine_suspended;
                        } catch (CancellationException e10) {
                            e = e10;
                            lx1jI3 = lx1jI2;
                            objectRef = objectRef2;
                            gU39Hcg = (androidx.compose.animation.core.GU39Hcg) objectRef.element;
                            if (gU39Hcg != null) {
                                gU39Hcg.qLLw0g(false);
                            }
                            gU39Hcg2 = (androidx.compose.animation.core.GU39Hcg) objectRef.element;
                            if (gU39Hcg2 != null && gU39Hcg2.eLbhX59K() == lx1jI3.yxejkub()) {
                                lx1jI3.ceTXybVl(false);
                            }
                            throw e;
                        }
                    } catch (CancellationException e11) {
                        e = e11;
                        lx1jI3 = lx1jI2;
                        gU39Hcg = (androidx.compose.animation.core.GU39Hcg) objectRef.element;
                        if (gU39Hcg != null) {
                            gU39Hcg.qLLw0g(false);
                        }
                        gU39Hcg2 = (androidx.compose.animation.core.GU39Hcg) objectRef.element;
                        if (gU39Hcg2 != null) {
                            lx1jI3.ceTXybVl(false);
                        }
                        throw e;
                    }
                } catch (CancellationException e12) {
                    e = e12;
                    lx1jI2 = lx1jI;
                }
            } else {
                objectRef2 = objectRef;
                try {
                    ?? gU39Hcg3 = new androidx.compose.animation.core.GU39Hcg(objIvfTYNl, lNd998w2.zDWsfFRp(), gyx10aDUI84, j10, lNd998w2.osx7Pl0E(), j10, true, new N1vNRFSd(lx1jI));
                    uTIfLNK0(gU39Hcg3, j10, uYRSwDm(aAnYcst2.get$context()), lNd998w2, lx1jI, function1);
                    objectRef2.element = gU39Hcg3;
                    lx1jI3 = lx1jI;
                    lNd998w2 = lNd998w;
                    function2 = function1;
                    objectRef = objectRef2;
                } catch (CancellationException e13) {
                    e = e13;
                    lx1jI3 = lx1jI;
                    objectRef = objectRef2;
                    gU39Hcg = (androidx.compose.animation.core.GU39Hcg) objectRef.element;
                    if (gU39Hcg != null) {
                        gU39Hcg.qLLw0g(false);
                    }
                    gU39Hcg2 = (androidx.compose.animation.core.GU39Hcg) objectRef.element;
                    if (gU39Hcg2 != null) {
                        lx1jI3.ceTXybVl(false);
                    }
                    throw e;
                }
            }
        } else {
            if (i11 != 1 && i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            objectRef = (Ref.ObjectRef) aAnYcst2.L$3;
            function2 = (Function1) aAnYcst2.L$2;
            lNd998w2 = (androidx.compose.animation.core.LNd998w) aAnYcst2.L$1;
            lx1jI3 = (Lx1jI) aAnYcst2.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (CancellationException e14) {
                e = e14;
                gU39Hcg = (androidx.compose.animation.core.GU39Hcg) objectRef.element;
                if (gU39Hcg != null) {
                    gU39Hcg.qLLw0g(false);
                }
                gU39Hcg2 = (androidx.compose.animation.core.GU39Hcg) objectRef.element;
                if (gU39Hcg2 != null) {
                    lx1jI3.ceTXybVl(false);
                }
                throw e;
            }
        }
        do {
            T t10 = objectRef.element;
            Intrinsics.checkNotNull(t10);
            if (!((androidx.compose.animation.core.GU39Hcg) t10).oZ7qYn()) {
                return Unit.INSTANCE;
            }
            Ref.ObjectRef objectRef3 = objectRef;
            Function1 function3 = function2;
            androidx.compose.animation.core.LNd998w lNd998w4 = lNd998w2;
            Lx1jI lx1jI4 = lx1jI3;
            try {
                xbU7b = new XbU7b(objectRef3, uYRSwDm(aAnYcst2.get$context()), lNd998w4, lx1jI4, function3);
                objectRef = objectRef3;
                lNd998w2 = lNd998w4;
                lx1jI3 = lx1jI4;
                function2 = function3;
                aAnYcst2.L$0 = lx1jI3;
                aAnYcst2.L$1 = lNd998w2;
                aAnYcst2.L$2 = function2;
                aAnYcst2.L$3 = objectRef;
                aAnYcst2.label = 2;
            } catch (CancellationException e15) {
                e = e15;
                objectRef = objectRef3;
                lx1jI3 = lx1jI4;
                gU39Hcg = (androidx.compose.animation.core.GU39Hcg) objectRef.element;
                if (gU39Hcg != null) {
                    gU39Hcg.qLLw0g(false);
                }
                gU39Hcg2 = (androidx.compose.animation.core.GU39Hcg) objectRef.element;
                if (gU39Hcg2 != null) {
                    lx1jI3.ceTXybVl(false);
                }
                throw e;
            }
        } while (qLLw0g(lNd998w2, xbU7b, aAnYcst2) != coroutine_suspended);
        return coroutine_suspended;
    }

    public static /* synthetic */ Object ivfTYNl(float f10, float f11, float f12, androidx.compose.animation.core.HicDZW hicDZW, Function2 function2, Continuation continuation, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            f12 = 0.0f;
        }
        if ((i10 & 8) != 0) {
            hicDZW = JQAVH.q1ORKN(0.0f, 0.0f, null, 7, null);
        }
        return aXYSYCVY(f10, f11, f12, hicDZW, function2, continuation);
    }

    public static /* synthetic */ Object oZ7qYn(Lx1jI lx1jI, RkdvoZ rkdvoZ, boolean z10, Function1 function1, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            function1 = W7Cnq5.INSTANCE;
        }
        return dUI84(lx1jI, rkdvoZ, z10, function1, continuation);
    }

    public static /* synthetic */ Object osx7Pl0E(Lx1jI lx1jI, androidx.compose.animation.core.LNd998w lNd998w, long j10, Function1 function1, Continuation continuation, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = Long.MIN_VALUE;
        }
        long j11 = j10;
        if ((i10 & 4) != 0) {
            function1 = RFQ3AA8.INSTANCE;
        }
        return eLbhX59K(lx1jI, lNd998w, j11, function1, continuation);
    }

    public static final void q1ORKN(androidx.compose.animation.core.GU39Hcg gU39Hcg, long j10, long j11, androidx.compose.animation.core.LNd998w lNd998w, Lx1jI lx1jI, Function1 function1) {
        gU39Hcg.zPJpxWz(j10);
        gU39Hcg.q1ORKN(lNd998w.ivfTYNl(j11));
        gU39Hcg.uTIfLNK0(lNd998w.dUI84(j11));
        if (lNd998w.aXYSYCVY(j11)) {
            gU39Hcg.rjljd6i(gU39Hcg.eLbhX59K());
            gU39Hcg.qLLw0g(false);
        }
        yxejkub(gU39Hcg, lx1jI);
        function1.invoke(gU39Hcg);
    }

    public static final Object qLLw0g(androidx.compose.animation.core.LNd998w lNd998w, Function1 function1, Continuation continuation) {
        return lNd998w.eszJ2B0a() ? UjGBKKw.eszJ2B0a(function1, continuation) : androidx.compose.runtime.FtRxP0tp.eLbhX59K(new HicDZW(function1), continuation);
    }

    public static final Object rjljd6i(Lx1jI lx1jI, Object obj, androidx.compose.animation.core.HicDZW hicDZW, boolean z10, Function1 function1, Continuation continuation) {
        Object objELbhX59K = eLbhX59K(lx1jI, new VaiTyLF(hicDZW, lx1jI.sMxPLer(), lx1jI.getValue(), obj, lx1jI.gA0EO()), z10 ? lx1jI.yxejkub() : Long.MIN_VALUE, function1, continuation);
        return objELbhX59K == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objELbhX59K : Unit.INSTANCE;
    }

    public static final void uTIfLNK0(androidx.compose.animation.core.GU39Hcg gU39Hcg, long j10, float f10, androidx.compose.animation.core.LNd998w lNd998w, Lx1jI lx1jI, Function1 function1) {
        q1ORKN(gU39Hcg, j10, f10 == 0.0f ? lNd998w.eLbhX59K() : (long) ((j10 - gU39Hcg.zDWsfFRp()) / f10), lNd998w, lx1jI, function1);
    }

    public static final float uYRSwDm(CoroutineContext coroutineContext) {
        androidx.compose.ui.VVpVRy vVpVRy = (androidx.compose.ui.VVpVRy) coroutineContext.get(androidx.compose.ui.VVpVRy.zDWsfFRp);
        float fJdF33N = vVpVRy != null ? vVpVRy.jdF33N() : 1.0f;
        if (!(fJdF33N >= 0.0f)) {
            AL02fFI.aXYSYCVY("negative scale factor");
        }
        return fJdF33N;
    }

    public static final void yxejkub(androidx.compose.animation.core.GU39Hcg gU39Hcg, Lx1jI lx1jI) {
        lx1jI.d3penA(gU39Hcg.ivfTYNl());
        NUIvmoc.osx7Pl0E(lx1jI.gA0EO(), gU39Hcg.dUI84());
        lx1jI.z3luKc(gU39Hcg.aXYSYCVY());
        lx1jI.egsKh(gU39Hcg.eLbhX59K());
        lx1jI.ceTXybVl(gU39Hcg.oZ7qYn());
    }

    public static final Object zDWsfFRp(Wg91SLQ wg91SLQ, Object obj, Object obj2, Object obj3, androidx.compose.animation.core.HicDZW hicDZW, Function2 function2, Continuation continuation) {
        Gyx10a gyx10aDUI84;
        if (obj3 == null || (gyx10aDUI84 = (Gyx10a) wg91SLQ.eszJ2B0a().invoke(obj3)) == null) {
            gyx10aDUI84 = NUIvmoc.dUI84((Gyx10a) wg91SLQ.eszJ2B0a().invoke(obj));
        }
        Gyx10a gyx10a = gyx10aDUI84;
        Object objOsx7Pl0E = osx7Pl0E(new Lx1jI(wg91SLQ, obj, gyx10a, 0L, 0L, false, 56, null), new VaiTyLF(hicDZW, wg91SLQ, obj, obj2, gyx10a), 0L, new MY3jR(function2, wg91SLQ), continuation, 2, null);
        return objOsx7Pl0E == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objOsx7Pl0E : Unit.INSTANCE;
    }

    public static /* synthetic */ Object zPJpxWz(Lx1jI lx1jI, Object obj, androidx.compose.animation.core.HicDZW hicDZW, boolean z10, Function1 function1, Continuation continuation, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            hicDZW = JQAVH.q1ORKN(0.0f, 0.0f, null, 7, null);
        }
        androidx.compose.animation.core.HicDZW hicDZW2 = hicDZW;
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        boolean z11 = z10;
        if ((i10 & 8) != 0) {
            function1 = GU39Hcg.INSTANCE;
        }
        return rjljd6i(lx1jI, obj, hicDZW2, z11, function1, continuation);
    }
}
