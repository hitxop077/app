package androidx.compose.animation;

import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.ui.layout.CuakH3s9;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class FsJiNjAN extends EY5bX {
    public androidx.compose.ui.RFQ3AA8 cOkM2;
    public boolean qLTwSRg;
    public Function2 sRtu3PUY;
    public androidx.compose.animation.core.HicDZW xnFvJEz;
    public long ytgMq = Bv3FS.eLbhX59K();
    public long lw3QOa = fxz8mb.RFQ3AA8.aXYSYCVY(0, 0, 0, 0, 15, null);
    public final FjjWA4N kEFka3 = AWBQ0Hz.ivfTYNl(null, null, 2, null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends SuspendLambda implements Function2 {
        final /* synthetic */ long $targetSize;
        final /* synthetic */ MY3jR $this_apply;
        int label;
        final /* synthetic */ FsJiNjAN this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AAnYcst(MY3jR mY3jR, long j10, FsJiNjAN fsJiNjAN, Continuation<? super AAnYcst> continuation) {
            super(2, continuation);
            this.$this_apply = mY3jR;
            this.$targetSize = j10;
            this.this$0 = fsJiNjAN;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AAnYcst(this.$this_apply, this.$targetSize, this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AAnYcst aAnYcst;
            Function2 function2YtuWpJ;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                androidx.compose.animation.core.MY3jR mY3jREszJ2B0a = this.$this_apply.eszJ2B0a();
                fxz8mb.NUIvmoc nUIvmocAXYSYCVY = fxz8mb.NUIvmoc.aXYSYCVY(this.$targetSize);
                androidx.compose.animation.core.HicDZW hicDZWMpAwBV = this.this$0.mpAwBV();
                this.label = 1;
                aAnYcst = this;
                obj = androidx.compose.animation.core.MY3jR.osx7Pl0E(mY3jREszJ2B0a, nUIvmocAXYSYCVY, hicDZWMpAwBV, null, null, aAnYcst, 12, null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                aAnYcst = this;
            }
            androidx.compose.animation.core.W7Cnq5 w7Cnq5 = (androidx.compose.animation.core.W7Cnq5) obj;
            if (w7Cnq5.eszJ2B0a() == androidx.compose.animation.core.N1vNRFSd.Finished && (function2YtuWpJ = aAnYcst.this$0.ytuWpJ()) != null) {
                function2YtuWpJ.invoke(fxz8mb.NUIvmoc.aXYSYCVY(aAnYcst.$this_apply.aXYSYCVY()), w7Cnq5.aXYSYCVY().getValue());
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((AAnYcst) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public long aXYSYCVY;
        public final androidx.compose.animation.core.MY3jR eszJ2B0a;

        public /* synthetic */ MY3jR(androidx.compose.animation.core.MY3jR mY3jR, long j10, DefaultConstructorMarker defaultConstructorMarker) {
            this(mY3jR, j10);
        }

        public final long aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public final void eLbhX59K(long j10) {
            this.aXYSYCVY = j10;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && fxz8mb.NUIvmoc.ivfTYNl(this.aXYSYCVY, mY3jR.aXYSYCVY);
        }

        public final androidx.compose.animation.core.MY3jR eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return (this.eszJ2B0a.hashCode() * 31) + fxz8mb.NUIvmoc.oZ7qYn(this.aXYSYCVY);
        }

        public String toString() {
            return "AnimData(anim=" + this.eszJ2B0a + ", startSize=" + ((Object) fxz8mb.NUIvmoc.rjljd6i(this.aXYSYCVY)) + ')';
        }

        public MY3jR(androidx.compose.animation.core.MY3jR mY3jR, long j10) {
            this.eszJ2B0a = mY3jR;
            this.aXYSYCVY = j10;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function1 {
        final /* synthetic */ int $height;
        final /* synthetic */ long $measuredSize;
        final /* synthetic */ CuakH3s9 $placeable;
        final /* synthetic */ androidx.compose.ui.layout.QLaNltKD $this_measure;
        final /* synthetic */ int $width;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RFQ3AA8(long j10, int i10, int i11, androidx.compose.ui.layout.QLaNltKD qLaNltKD, CuakH3s9 cuakH3s9) {
            super(1);
            this.$measuredSize = j10;
            this.$width = i10;
            this.$height = i11;
            this.$this_measure = qLaNltKD;
            this.$placeable = cuakH3s9;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((CuakH3s9.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(CuakH3s9.MY3jR mY3jR) {
            CuakH3s9.MY3jR.qLLw0g(mY3jR, this.$placeable, FsJiNjAN.this.aJzbOa5L().eszJ2B0a(this.$measuredSize, fxz8mb.O5Z56VT6.eszJ2B0a(this.$width, this.$height), this.$this_measure.getLayoutDirection()), 0.0f, 2, null);
        }
    }

    public FsJiNjAN(androidx.compose.animation.core.HicDZW hicDZW, androidx.compose.ui.RFQ3AA8 rfq3aa8, Function2 function2) {
        this.xnFvJEz = hicDZW;
        this.cOkM2 = rfq3aa8;
        this.sRtu3PUY = function2;
    }

    private final void rFPiQv6(long j10) {
        this.lw3QOa = j10;
        this.qLTwSRg = true;
    }

    public final androidx.compose.ui.RFQ3AA8 aJzbOa5L() {
        return this.cOkM2;
    }

    public final void j7Fl83(androidx.compose.animation.core.HicDZW hicDZW) {
        this.xnFvJEz = hicDZW;
    }

    public final long lfkSI(long j10) {
        return this.qLTwSRg ? this.lw3QOa : j10;
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public void m8rcW6() {
        super.m8rcW6();
        this.ytgMq = Bv3FS.eLbhX59K();
        this.qLTwSRg = false;
    }

    public final long mbqfW(long j10) {
        MY3jR mY3jRYgu2r = ygu2r();
        if (mY3jRYgu2r != null) {
            boolean z10 = (fxz8mb.NUIvmoc.ivfTYNl(j10, ((fxz8mb.NUIvmoc) mY3jRYgu2r.eszJ2B0a().uYRSwDm()).zPJpxWz()) || mY3jRYgu2r.eszJ2B0a().rJCQt16()) ? false : true;
            if (!fxz8mb.NUIvmoc.ivfTYNl(j10, ((fxz8mb.NUIvmoc) mY3jRYgu2r.eszJ2B0a().q1ORKN()).zPJpxWz()) || z10) {
                mY3jRYgu2r.eLbhX59K(((fxz8mb.NUIvmoc) mY3jRYgu2r.eszJ2B0a().uYRSwDm()).zPJpxWz());
                kotlinx.coroutines.Lx1jI.zDWsfFRp(lAA5v0F(), null, null, new AAnYcst(mY3jRYgu2r, j10, this, null), 3, null);
            }
        } else {
            mY3jRYgu2r = new MY3jR(new androidx.compose.animation.core.MY3jR(fxz8mb.NUIvmoc.aXYSYCVY(j10), androidx.compose.animation.core.FjjWA4N.oZ7qYn(fxz8mb.NUIvmoc.aXYSYCVY), fxz8mb.NUIvmoc.aXYSYCVY(fxz8mb.O5Z56VT6.eszJ2B0a(1, 1)), null, 8, null), j10, null);
        }
        xtQACAHT(mY3jRYgu2r);
        return ((fxz8mb.NUIvmoc) mY3jRYgu2r.eszJ2B0a().uYRSwDm()).zPJpxWz();
    }

    public final androidx.compose.animation.core.HicDZW mpAwBV() {
        return this.xnFvJEz;
    }

    public final void mtvoSHYx(androidx.compose.ui.RFQ3AA8 rfq3aa8) {
        this.cOkM2 = rfq3aa8;
    }

    @Override // androidx.compose.ui.JQAVH.RFQ3AA8
    public void nTsRtF9() {
        super.nTsRtF9();
        xtQACAHT(null);
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public androidx.compose.ui.layout.O0DWnU osx7Pl0E(androidx.compose.ui.layout.QLaNltKD qLaNltKD, androidx.compose.ui.layout.QChIE25g qChIE25g, long j10) {
        CuakH3s9 cuakH3s9PIeOLUO0;
        long jOsx7Pl0E;
        if (qLaNltKD.nCkWf()) {
            rFPiQv6(j10);
            cuakH3s9PIeOLUO0 = qChIE25g.pIeOLUO0(j10);
        } else {
            cuakH3s9PIeOLUO0 = qChIE25g.pIeOLUO0(lfkSI(j10));
        }
        CuakH3s9 cuakH3s9 = cuakH3s9PIeOLUO0;
        long jEszJ2B0a = fxz8mb.O5Z56VT6.eszJ2B0a(cuakH3s9.yeAakhkZ(), cuakH3s9.sxIF4R1());
        if (qLaNltKD.nCkWf()) {
            this.ytgMq = jEszJ2B0a;
            jOsx7Pl0E = jEszJ2B0a;
        } else {
            jOsx7Pl0E = fxz8mb.RFQ3AA8.osx7Pl0E(j10, mbqfW(Bv3FS.zDWsfFRp(this.ytgMq) ? this.ytgMq : jEszJ2B0a));
        }
        int iDUI84 = fxz8mb.NUIvmoc.dUI84(jOsx7Pl0E);
        int iOsx7Pl0E = fxz8mb.NUIvmoc.osx7Pl0E(jOsx7Pl0E);
        return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(qLaNltKD, iDUI84, iOsx7Pl0E, null, new RFQ3AA8(jEszJ2B0a, iDUI84, iOsx7Pl0E, qLaNltKD, cuakH3s9), 4, null);
    }

    public final void xtQACAHT(MY3jR mY3jR) {
        this.kEFka3.setValue(mY3jR);
    }

    public final MY3jR ygu2r() {
        return (MY3jR) this.kEFka3.getValue();
    }

    public final Function2 ytuWpJ() {
        return this.sRtu3PUY;
    }

    public final void ywA25jds(Function2 function2) {
        this.sRtu3PUY = function2;
    }
}
