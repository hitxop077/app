package androidx.compose.foundation.layout;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MCUSO extends androidx.compose.ui.JQAVH.RFQ3AA8 implements androidx.compose.ui.node.PGzD6265 {
    public float cOkM2;
    public float xnFvJEz;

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

    public /* synthetic */ MCUSO(float f10, float f11, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11);
    }

    public final void aJzbOa5L(float f10) {
        this.xnFvJEz = f10;
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public int bsO5Vo(androidx.compose.ui.layout.NUIvmoc nUIvmoc, androidx.compose.ui.layout.Gyx10a gyx10a, int i10) {
        return RangesKt.coerceAtLeast(gyx10a.ax4dV(i10), !fxz8mb.GU39Hcg.uTIfLNK0(this.xnFvJEz, fxz8mb.GU39Hcg.vo5p9AUA.eLbhX59K()) ? nUIvmoc.e0iijGfH(this.xnFvJEz) : 0);
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public int eImdmIyv(androidx.compose.ui.layout.NUIvmoc nUIvmoc, androidx.compose.ui.layout.Gyx10a gyx10a, int i10) {
        return RangesKt.coerceAtLeast(gyx10a.gOqrBax(i10), !fxz8mb.GU39Hcg.uTIfLNK0(this.cOkM2, fxz8mb.GU39Hcg.vo5p9AUA.eLbhX59K()) ? nUIvmoc.e0iijGfH(this.cOkM2) : 0);
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public int gA0EO(androidx.compose.ui.layout.NUIvmoc nUIvmoc, androidx.compose.ui.layout.Gyx10a gyx10a, int i10) {
        return RangesKt.coerceAtLeast(gyx10a.oFBLnx7(i10), !fxz8mb.GU39Hcg.uTIfLNK0(this.cOkM2, fxz8mb.GU39Hcg.vo5p9AUA.eLbhX59K()) ? nUIvmoc.e0iijGfH(this.cOkM2) : 0);
    }

    public final void mbqfW(float f10) {
        this.cOkM2 = f10;
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public androidx.compose.ui.layout.O0DWnU osx7Pl0E(androidx.compose.ui.layout.QLaNltKD qLaNltKD, androidx.compose.ui.layout.QChIE25g qChIE25g, long j10) {
        float f10 = this.xnFvJEz;
        fxz8mb.GU39Hcg.MY3jR mY3jR = fxz8mb.GU39Hcg.vo5p9AUA;
        androidx.compose.ui.layout.CuakH3s9 cuakH3s9PIeOLUO0 = qChIE25g.pIeOLUO0(fxz8mb.RFQ3AA8.eszJ2B0a((fxz8mb.GU39Hcg.uTIfLNK0(f10, mY3jR.eLbhX59K()) || fxz8mb.AAnYcst.uYRSwDm(j10) != 0) ? fxz8mb.AAnYcst.uYRSwDm(j10) : RangesKt.coerceAtLeast(RangesKt.coerceAtMost(qLaNltKD.e0iijGfH(this.xnFvJEz), fxz8mb.AAnYcst.q1ORKN(j10)), 0), fxz8mb.AAnYcst.q1ORKN(j10), (fxz8mb.GU39Hcg.uTIfLNK0(this.cOkM2, mY3jR.eLbhX59K()) || fxz8mb.AAnYcst.uTIfLNK0(j10) != 0) ? fxz8mb.AAnYcst.uTIfLNK0(j10) : RangesKt.coerceAtLeast(RangesKt.coerceAtMost(qLaNltKD.e0iijGfH(this.cOkM2), fxz8mb.AAnYcst.qLLw0g(j10)), 0), fxz8mb.AAnYcst.qLLw0g(j10)));
        return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(qLaNltKD, cuakH3s9PIeOLUO0.yeAakhkZ(), cuakH3s9PIeOLUO0.sxIF4R1(), null, new MY3jR(cuakH3s9PIeOLUO0), 4, null);
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public int oyaOvpOs(androidx.compose.ui.layout.NUIvmoc nUIvmoc, androidx.compose.ui.layout.Gyx10a gyx10a, int i10) {
        return RangesKt.coerceAtLeast(gyx10a.zgyCN88q(i10), !fxz8mb.GU39Hcg.uTIfLNK0(this.xnFvJEz, fxz8mb.GU39Hcg.vo5p9AUA.eLbhX59K()) ? nUIvmoc.e0iijGfH(this.xnFvJEz) : 0);
    }

    public MCUSO(float f10, float f11) {
        this.xnFvJEz = f10;
        this.cOkM2 = f11;
    }
}
