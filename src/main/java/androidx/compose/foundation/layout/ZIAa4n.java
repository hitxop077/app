package androidx.compose.foundation.layout;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ZIAa4n extends androidx.compose.ui.JQAVH.RFQ3AA8 implements androidx.compose.ui.node.PGzD6265 {
    public float cOkM2;
    public boolean lw3QOa;
    public float sRtu3PUY;
    public float xnFvJEz;
    public float ytgMq;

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

    public /* synthetic */ ZIAa4n(float f10, float f11, float f12, float f13, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, f12, f13, z10);
    }

    public final void aJzbOa5L(boolean z10) {
        this.lw3QOa = z10;
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public int bsO5Vo(androidx.compose.ui.layout.NUIvmoc nUIvmoc, androidx.compose.ui.layout.Gyx10a gyx10a, int i10) {
        long jMbqfW = mbqfW(nUIvmoc);
        return fxz8mb.AAnYcst.zPJpxWz(jMbqfW) ? fxz8mb.AAnYcst.q1ORKN(jMbqfW) : fxz8mb.RFQ3AA8.rjljd6i(jMbqfW, gyx10a.ax4dV(i10));
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public int eImdmIyv(androidx.compose.ui.layout.NUIvmoc nUIvmoc, androidx.compose.ui.layout.Gyx10a gyx10a, int i10) {
        long jMbqfW = mbqfW(nUIvmoc);
        return fxz8mb.AAnYcst.rjljd6i(jMbqfW) ? fxz8mb.AAnYcst.qLLw0g(jMbqfW) : fxz8mb.RFQ3AA8.oZ7qYn(jMbqfW, gyx10a.gOqrBax(i10));
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public int gA0EO(androidx.compose.ui.layout.NUIvmoc nUIvmoc, androidx.compose.ui.layout.Gyx10a gyx10a, int i10) {
        long jMbqfW = mbqfW(nUIvmoc);
        return fxz8mb.AAnYcst.rjljd6i(jMbqfW) ? fxz8mb.AAnYcst.qLLw0g(jMbqfW) : fxz8mb.RFQ3AA8.oZ7qYn(jMbqfW, gyx10a.oFBLnx7(i10));
    }

    public final long mbqfW(fxz8mb.LNd998w lNd998w) {
        int iCoerceAtLeast;
        int iCoerceAtLeast2;
        float f10 = this.sRtu3PUY;
        fxz8mb.GU39Hcg.MY3jR mY3jR = fxz8mb.GU39Hcg.vo5p9AUA;
        int i10 = 0;
        int iCoerceAtLeast3 = !fxz8mb.GU39Hcg.uTIfLNK0(f10, mY3jR.eLbhX59K()) ? RangesKt.coerceAtLeast(lNd998w.e0iijGfH(this.sRtu3PUY), 0) : Integer.MAX_VALUE;
        int iCoerceAtLeast4 = !fxz8mb.GU39Hcg.uTIfLNK0(this.ytgMq, mY3jR.eLbhX59K()) ? RangesKt.coerceAtLeast(lNd998w.e0iijGfH(this.ytgMq), 0) : Integer.MAX_VALUE;
        if (fxz8mb.GU39Hcg.uTIfLNK0(this.xnFvJEz, mY3jR.eLbhX59K()) || (iCoerceAtLeast = RangesKt.coerceAtLeast(RangesKt.coerceAtMost(lNd998w.e0iijGfH(this.xnFvJEz), iCoerceAtLeast3), 0)) == Integer.MAX_VALUE) {
            iCoerceAtLeast = 0;
        }
        if (!fxz8mb.GU39Hcg.uTIfLNK0(this.cOkM2, mY3jR.eLbhX59K()) && (iCoerceAtLeast2 = RangesKt.coerceAtLeast(RangesKt.coerceAtMost(lNd998w.e0iijGfH(this.cOkM2), iCoerceAtLeast4), 0)) != Integer.MAX_VALUE) {
            i10 = iCoerceAtLeast2;
        }
        return fxz8mb.RFQ3AA8.eszJ2B0a(iCoerceAtLeast, iCoerceAtLeast3, i10, iCoerceAtLeast4);
    }

    public final void mpAwBV(float f10) {
        this.sRtu3PUY = f10;
    }

    public final void mtvoSHYx(float f10) {
        this.xnFvJEz = f10;
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public androidx.compose.ui.layout.O0DWnU osx7Pl0E(androidx.compose.ui.layout.QLaNltKD qLaNltKD, androidx.compose.ui.layout.QChIE25g qChIE25g, long j10) {
        long jEszJ2B0a;
        long jMbqfW = mbqfW(qLaNltKD);
        if (this.lw3QOa) {
            jEszJ2B0a = fxz8mb.RFQ3AA8.dUI84(j10, jMbqfW);
        } else {
            float f10 = this.xnFvJEz;
            fxz8mb.GU39Hcg.MY3jR mY3jR = fxz8mb.GU39Hcg.vo5p9AUA;
            jEszJ2B0a = fxz8mb.RFQ3AA8.eszJ2B0a(!fxz8mb.GU39Hcg.uTIfLNK0(f10, mY3jR.eLbhX59K()) ? fxz8mb.AAnYcst.uYRSwDm(jMbqfW) : RangesKt.coerceAtMost(fxz8mb.AAnYcst.uYRSwDm(j10), fxz8mb.AAnYcst.q1ORKN(jMbqfW)), !fxz8mb.GU39Hcg.uTIfLNK0(this.sRtu3PUY, mY3jR.eLbhX59K()) ? fxz8mb.AAnYcst.q1ORKN(jMbqfW) : RangesKt.coerceAtLeast(fxz8mb.AAnYcst.q1ORKN(j10), fxz8mb.AAnYcst.uYRSwDm(jMbqfW)), !fxz8mb.GU39Hcg.uTIfLNK0(this.cOkM2, mY3jR.eLbhX59K()) ? fxz8mb.AAnYcst.uTIfLNK0(jMbqfW) : RangesKt.coerceAtMost(fxz8mb.AAnYcst.uTIfLNK0(j10), fxz8mb.AAnYcst.qLLw0g(jMbqfW)), !fxz8mb.GU39Hcg.uTIfLNK0(this.ytgMq, mY3jR.eLbhX59K()) ? fxz8mb.AAnYcst.qLLw0g(jMbqfW) : RangesKt.coerceAtLeast(fxz8mb.AAnYcst.qLLw0g(j10), fxz8mb.AAnYcst.uTIfLNK0(jMbqfW)));
        }
        androidx.compose.ui.layout.CuakH3s9 cuakH3s9PIeOLUO0 = qChIE25g.pIeOLUO0(jEszJ2B0a);
        return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(qLaNltKD, cuakH3s9PIeOLUO0.yeAakhkZ(), cuakH3s9PIeOLUO0.sxIF4R1(), null, new MY3jR(cuakH3s9PIeOLUO0), 4, null);
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public int oyaOvpOs(androidx.compose.ui.layout.NUIvmoc nUIvmoc, androidx.compose.ui.layout.Gyx10a gyx10a, int i10) {
        long jMbqfW = mbqfW(nUIvmoc);
        return fxz8mb.AAnYcst.zPJpxWz(jMbqfW) ? fxz8mb.AAnYcst.q1ORKN(jMbqfW) : fxz8mb.RFQ3AA8.rjljd6i(jMbqfW, gyx10a.zgyCN88q(i10));
    }

    public final void ygu2r(float f10) {
        this.ytgMq = f10;
    }

    public final void ytuWpJ(float f10) {
        this.cOkM2 = f10;
    }

    public ZIAa4n(float f10, float f11, float f12, float f13, boolean z10) {
        this.xnFvJEz = f10;
        this.cOkM2 = f11;
        this.sRtu3PUY = f12;
        this.ytgMq = f13;
        this.lw3QOa = z10;
    }
}
