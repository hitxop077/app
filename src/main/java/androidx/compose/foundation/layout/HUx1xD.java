package androidx.compose.foundation.layout;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class HUx1xD extends androidx.compose.ui.JQAVH.RFQ3AA8 implements androidx.compose.ui.node.PGzD6265 {
    public boolean cOkM2;
    public Function2 sRtu3PUY;
    public Jg4Z0Io9 xnFvJEz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ androidx.compose.ui.layout.CuakH3s9 $placeable;
        final /* synthetic */ androidx.compose.ui.layout.QLaNltKD $this_measure;
        final /* synthetic */ int $wrapperHeight;
        final /* synthetic */ int $wrapperWidth;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(int i10, androidx.compose.ui.layout.CuakH3s9 cuakH3s9, int i11, androidx.compose.ui.layout.QLaNltKD qLaNltKD) {
            super(1);
            this.$wrapperWidth = i10;
            this.$placeable = cuakH3s9;
            this.$wrapperHeight = i11;
            this.$this_measure = qLaNltKD;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.layout.CuakH3s9.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.layout.CuakH3s9.MY3jR mY3jR) {
            androidx.compose.ui.layout.CuakH3s9.MY3jR.qLLw0g(mY3jR, this.$placeable, ((fxz8mb.SFMiYa) HUx1xD.this.mbqfW().invoke(fxz8mb.NUIvmoc.aXYSYCVY(fxz8mb.O5Z56VT6.eszJ2B0a(this.$wrapperWidth - this.$placeable.yeAakhkZ(), this.$wrapperHeight - this.$placeable.sxIF4R1())), this.$this_measure.getLayoutDirection())).rJCQt16(), 0.0f, 2, null);
        }
    }

    public HUx1xD(Jg4Z0Io9 jg4Z0Io9, boolean z10, Function2 function2) {
        this.xnFvJEz = jg4Z0Io9;
        this.cOkM2 = z10;
        this.sRtu3PUY = function2;
    }

    public final void aJzbOa5L(Function2 function2) {
        this.sRtu3PUY = function2;
    }

    public final Function2 mbqfW() {
        return this.sRtu3PUY;
    }

    public final void mpAwBV(boolean z10) {
        this.cOkM2 = z10;
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public androidx.compose.ui.layout.O0DWnU osx7Pl0E(androidx.compose.ui.layout.QLaNltKD qLaNltKD, androidx.compose.ui.layout.QChIE25g qChIE25g, long j10) {
        Jg4Z0Io9 jg4Z0Io9 = this.xnFvJEz;
        Jg4Z0Io9 jg4Z0Io10 = Jg4Z0Io9.Vertical;
        int iUYRSwDm = jg4Z0Io9 != jg4Z0Io10 ? 0 : fxz8mb.AAnYcst.uYRSwDm(j10);
        Jg4Z0Io9 jg4Z0Io11 = this.xnFvJEz;
        Jg4Z0Io9 jg4Z0Io12 = Jg4Z0Io9.Horizontal;
        int iUTIfLNK0 = jg4Z0Io11 == jg4Z0Io12 ? fxz8mb.AAnYcst.uTIfLNK0(j10) : 0;
        Jg4Z0Io9 jg4Z0Io13 = this.xnFvJEz;
        int iQLLw0g = IntCompanionObject.MAX_VALUE;
        int iQ1ORKN = (jg4Z0Io13 == jg4Z0Io10 || !this.cOkM2) ? fxz8mb.AAnYcst.q1ORKN(j10) : Integer.MAX_VALUE;
        if (this.xnFvJEz == jg4Z0Io12 || !this.cOkM2) {
            iQLLw0g = fxz8mb.AAnYcst.qLLw0g(j10);
        }
        androidx.compose.ui.layout.CuakH3s9 cuakH3s9PIeOLUO0 = qChIE25g.pIeOLUO0(fxz8mb.RFQ3AA8.eszJ2B0a(iUYRSwDm, iQ1ORKN, iUTIfLNK0, iQLLw0g));
        int iCoerceIn = RangesKt.coerceIn(cuakH3s9PIeOLUO0.yeAakhkZ(), fxz8mb.AAnYcst.uYRSwDm(j10), fxz8mb.AAnYcst.q1ORKN(j10));
        int iCoerceIn2 = RangesKt.coerceIn(cuakH3s9PIeOLUO0.sxIF4R1(), fxz8mb.AAnYcst.uTIfLNK0(j10), fxz8mb.AAnYcst.qLLw0g(j10));
        return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(qLaNltKD, iCoerceIn, iCoerceIn2, null, new MY3jR(iCoerceIn, cuakH3s9PIeOLUO0, iCoerceIn2, qLaNltKD), 4, null);
    }

    public final void ygu2r(Jg4Z0Io9 jg4Z0Io9) {
        this.xnFvJEz = jg4Z0Io9;
    }
}
