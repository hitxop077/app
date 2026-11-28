package androidx.compose.foundation.lazy.layout;

import androidx.compose.ui.node.MCUSO;
import androidx.compose.ui.node.OhhnIqrf;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class UjGBKKw extends androidx.compose.ui.JQAVH.RFQ3AA8 implements OhhnIqrf {
    public RNKsLmd cOkM2;
    public final Function1 kEFka3 = new AAnYcst();
    public boolean lw3QOa;
    public Function1 nhkrxQ;
    public androidx.compose.ui.semantics.GU39Hcg qLTwSRg;
    public androidx.compose.foundation.gestures.AliKj1I sRtu3PUY;
    public Function0 xnFvJEz;
    public boolean ytgMq;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function1 {
        public AAnYcst() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Integer invoke(Object obj) {
            JmXmcSi jmXmcSi = (JmXmcSi) UjGBKKw.this.xnFvJEz.invoke();
            int itemCount = jmXmcSi.getItemCount();
            int i10 = 0;
            while (i10 < itemCount) {
                if (Intrinsics.areEqual(jmXmcSi.getKey(i10), obj)) {
                    return Integer.valueOf(i10);
                }
                i10++;
            }
            i10 = -1;
            return Integer.valueOf(i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function0 {
        public LNd998w() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(UjGBKKw.this.cOkM2.zDWsfFRp());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function0 {
        public MY3jR() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(UjGBKKw.this.cOkM2.osx7Pl0E() - UjGBKKw.this.cOkM2.eszJ2B0a());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function1 {

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends SuspendLambda implements Function2 {
            final /* synthetic */ int $index;
            int label;
            final /* synthetic */ UjGBKKw this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MY3jR(UjGBKKw ujGBKKw, int i10, Continuation<? super MY3jR> continuation) {
                super(2, continuation);
                this.this$0 = ujGBKKw;
                this.$index = i10;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new MY3jR(this.this$0, this.$index, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i10 = this.label;
                if (i10 == 0) {
                    ResultKt.throwOnFailure(obj);
                    RNKsLmd rNKsLmd = this.this$0.cOkM2;
                    int i11 = this.$index;
                    this.label = 1;
                    if (rNKsLmd.aXYSYCVY(i11, this) == coroutine_suspended) {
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
            public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
                return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public N1vNRFSd() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).intValue());
        }

        public final Boolean invoke(int i10) {
            JmXmcSi jmXmcSi = (JmXmcSi) UjGBKKw.this.xnFvJEz.invoke();
            if (i10 >= 0 && i10 < jmXmcSi.getItemCount()) {
                kotlinx.coroutines.Lx1jI.zDWsfFRp(UjGBKKw.this.lAA5v0F(), null, null, new MY3jR(UjGBKKw.this, i10, null), 3, null);
                return Boolean.TRUE;
            }
            throw new IllegalArgumentException(("Can't scroll to index " + i10 + ", it is out of bounds [0, " + jmXmcSi.getItemCount() + ')').toString());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function0 {
        public RFQ3AA8() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(UjGBKKw.this.cOkM2.eLbhX59K());
        }
    }

    public UjGBKKw(Function0 function0, RNKsLmd rNKsLmd, androidx.compose.foundation.gestures.AliKj1I aliKj1I, boolean z10, boolean z11) {
        this.xnFvJEz = function0;
        this.cOkM2 = rNKsLmd;
        this.sRtu3PUY = aliKj1I;
        this.ytgMq = z10;
        this.lw3QOa = z11;
        mtvoSHYx();
    }

    private final boolean mpAwBV() {
        return this.sRtu3PUY == androidx.compose.foundation.gestures.AliKj1I.Vertical;
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public boolean dQccS3() {
        return false;
    }

    public final void mtvoSHYx() {
        this.qLTwSRg = new androidx.compose.ui.semantics.GU39Hcg(new RFQ3AA8(), new LNd998w(), this.lw3QOa);
        this.nhkrxQ = this.ytgMq ? new N1vNRFSd() : null;
    }

    @Override // androidx.compose.ui.node.OhhnIqrf
    public void pYrsb(androidx.compose.ui.semantics.XR9Xco xR9Xco) {
        androidx.compose.ui.semantics.AXWzg4r.aB0u11(xR9Xco, true);
        androidx.compose.ui.semantics.AXWzg4r.n84TFkA9(xR9Xco, this.kEFka3);
        if (mpAwBV()) {
            androidx.compose.ui.semantics.GU39Hcg gU39Hcg = this.qLTwSRg;
            if (gU39Hcg == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scrollAxisRange");
                gU39Hcg = null;
            }
            androidx.compose.ui.semantics.AXWzg4r.pv6OM(xR9Xco, gU39Hcg);
        } else {
            androidx.compose.ui.semantics.GU39Hcg gU39Hcg2 = this.qLTwSRg;
            if (gU39Hcg2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scrollAxisRange");
                gU39Hcg2 = null;
            }
            androidx.compose.ui.semantics.AXWzg4r.pXVfQS(xR9Xco, gU39Hcg2);
        }
        Function1 function1 = this.nhkrxQ;
        if (function1 != null) {
            androidx.compose.ui.semantics.AXWzg4r.bzHsCEa(xR9Xco, null, function1, 1, null);
        }
        androidx.compose.ui.semantics.AXWzg4r.rJCQt16(xR9Xco, null, new MY3jR(), 1, null);
        androidx.compose.ui.semantics.AXWzg4r.kOOHmYh(xR9Xco, ygu2r());
    }

    public final androidx.compose.ui.semantics.AAnYcst ygu2r() {
        return this.cOkM2.ivfTYNl();
    }

    public final void ytuWpJ(Function0 function0, RNKsLmd rNKsLmd, androidx.compose.foundation.gestures.AliKj1I aliKj1I, boolean z10, boolean z11) {
        this.xnFvJEz = function0;
        this.cOkM2 = rNKsLmd;
        if (this.sRtu3PUY != aliKj1I) {
            this.sRtu3PUY = aliKj1I;
            MCUSO.aXYSYCVY(this);
        }
        if (this.ytgMq == z10 && this.lw3QOa == z11) {
            return;
        }
        this.ytgMq = z10;
        this.lw3QOa = z11;
        mtvoSHYx();
        MCUSO.aXYSYCVY(this);
    }
}
