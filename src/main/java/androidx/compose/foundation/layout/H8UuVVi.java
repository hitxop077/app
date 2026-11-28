package androidx.compose.foundation.layout;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class H8UuVVi extends androidx.compose.ui.JQAVH.RFQ3AA8 implements androidx.compose.ui.node.PGzD6265 {
    public float cOkM2;
    public Jg4Z0Io9 xnFvJEz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ androidx.compose.ui.layout.CuakH3s9 $placeable;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(androidx.compose.ui.layout.CuakH3s9 cuakH3s9) {
            super(1);
            this.$placeable = cuakH3s9;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.layout.CuakH3s9.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.layout.CuakH3s9.MY3jR mY3jR) {
            androidx.compose.ui.layout.CuakH3s9.MY3jR.uTIfLNK0(mY3jR, this.$placeable, 0, 0, 0.0f, 4, null);
        }
    }

    public H8UuVVi(Jg4Z0Io9 jg4Z0Io9, float f10) {
        this.xnFvJEz = jg4Z0Io9;
        this.cOkM2 = f10;
    }

    public final void aJzbOa5L(float f10) {
        this.cOkM2 = f10;
    }

    public final void mbqfW(Jg4Z0Io9 jg4Z0Io9) {
        this.xnFvJEz = jg4Z0Io9;
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public androidx.compose.ui.layout.O0DWnU osx7Pl0E(androidx.compose.ui.layout.QLaNltKD qLaNltKD, androidx.compose.ui.layout.QChIE25g qChIE25g, long j10) {
        int iUYRSwDm;
        int iQ1ORKN;
        int iQLLw0g;
        int iCoerceIn;
        if (!fxz8mb.AAnYcst.oZ7qYn(j10) || this.xnFvJEz == Jg4Z0Io9.Vertical) {
            iUYRSwDm = fxz8mb.AAnYcst.uYRSwDm(j10);
            iQ1ORKN = fxz8mb.AAnYcst.q1ORKN(j10);
        } else {
            iUYRSwDm = RangesKt.coerceIn(Math.round(fxz8mb.AAnYcst.q1ORKN(j10) * this.cOkM2), fxz8mb.AAnYcst.uYRSwDm(j10), fxz8mb.AAnYcst.q1ORKN(j10));
            iQ1ORKN = iUYRSwDm;
        }
        if (!fxz8mb.AAnYcst.dUI84(j10) || this.xnFvJEz == Jg4Z0Io9.Horizontal) {
            int iUTIfLNK0 = fxz8mb.AAnYcst.uTIfLNK0(j10);
            iQLLw0g = fxz8mb.AAnYcst.qLLw0g(j10);
            iCoerceIn = iUTIfLNK0;
        } else {
            iCoerceIn = RangesKt.coerceIn(Math.round(fxz8mb.AAnYcst.qLLw0g(j10) * this.cOkM2), fxz8mb.AAnYcst.uTIfLNK0(j10), fxz8mb.AAnYcst.qLLw0g(j10));
            iQLLw0g = iCoerceIn;
        }
        androidx.compose.ui.layout.CuakH3s9 cuakH3s9PIeOLUO0 = qChIE25g.pIeOLUO0(fxz8mb.RFQ3AA8.eszJ2B0a(iUYRSwDm, iQ1ORKN, iCoerceIn, iQLLw0g));
        return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(qLaNltKD, cuakH3s9PIeOLUO0.yeAakhkZ(), cuakH3s9PIeOLUO0.sxIF4R1(), null, new MY3jR(cuakH3s9PIeOLUO0), 4, null);
    }
}
