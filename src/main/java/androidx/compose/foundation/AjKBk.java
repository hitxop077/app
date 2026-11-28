package androidx.compose.foundation;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AjKBk extends androidx.compose.ui.JQAVH.RFQ3AA8 implements androidx.compose.ui.node.PGzD6265 {
    public boolean cOkM2;
    public boolean sRtu3PUY;
    public CPitRVD xnFvJEz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ androidx.compose.ui.layout.CuakH3s9 $placeable;
        final /* synthetic */ int $side;

        /* JADX INFO: renamed from: androidx.compose.foundation.AjKBk$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C0323MY3jR extends Lambda implements Function1 {
            final /* synthetic */ androidx.compose.ui.layout.CuakH3s9 $placeable;
            final /* synthetic */ int $xOffset;
            final /* synthetic */ int $yOffset;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0323MY3jR(androidx.compose.ui.layout.CuakH3s9 cuakH3s9, int i10, int i11) {
                super(1);
                this.$placeable = cuakH3s9;
                this.$xOffset = i10;
                this.$yOffset = i11;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.compose.ui.layout.CuakH3s9.MY3jR) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.layout.CuakH3s9.MY3jR mY3jR) {
                androidx.compose.ui.layout.CuakH3s9.MY3jR.rJCQt16(mY3jR, this.$placeable, this.$xOffset, this.$yOffset, 0.0f, null, 12, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(int i10, androidx.compose.ui.layout.CuakH3s9 cuakH3s9) {
            super(1);
            this.$side = i10;
            this.$placeable = cuakH3s9;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.ui.layout.CuakH3s9.MY3jR) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.ui.layout.CuakH3s9.MY3jR mY3jR) {
            int iCoerceIn = RangesKt.coerceIn(AjKBk.this.mbqfW().yxejkub(), 0, this.$side);
            int i10 = AjKBk.this.aJzbOa5L() ? iCoerceIn - this.$side : -iCoerceIn;
            mY3jR.nyeBEo(new C0323MY3jR(this.$placeable, AjKBk.this.ygu2r() ? 0 : i10, AjKBk.this.ygu2r() ? i10 : 0));
        }
    }

    public AjKBk(CPitRVD cPitRVD, boolean z10, boolean z11) {
        this.xnFvJEz = cPitRVD;
        this.cOkM2 = z10;
        this.sRtu3PUY = z11;
    }

    public final boolean aJzbOa5L() {
        return this.cOkM2;
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public int bsO5Vo(androidx.compose.ui.layout.NUIvmoc nUIvmoc, androidx.compose.ui.layout.Gyx10a gyx10a, int i10) {
        return this.sRtu3PUY ? gyx10a.ax4dV(IntCompanionObject.MAX_VALUE) : gyx10a.ax4dV(i10);
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public int eImdmIyv(androidx.compose.ui.layout.NUIvmoc nUIvmoc, androidx.compose.ui.layout.Gyx10a gyx10a, int i10) {
        return this.sRtu3PUY ? gyx10a.gOqrBax(i10) : gyx10a.gOqrBax(IntCompanionObject.MAX_VALUE);
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public int gA0EO(androidx.compose.ui.layout.NUIvmoc nUIvmoc, androidx.compose.ui.layout.Gyx10a gyx10a, int i10) {
        return this.sRtu3PUY ? gyx10a.oFBLnx7(i10) : gyx10a.oFBLnx7(IntCompanionObject.MAX_VALUE);
    }

    public final CPitRVD mbqfW() {
        return this.xnFvJEz;
    }

    public final void mpAwBV(boolean z10) {
        this.cOkM2 = z10;
    }

    public final void mtvoSHYx(boolean z10) {
        this.sRtu3PUY = z10;
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public androidx.compose.ui.layout.O0DWnU osx7Pl0E(androidx.compose.ui.layout.QLaNltKD qLaNltKD, androidx.compose.ui.layout.QChIE25g qChIE25g, long j10) {
        VVpVRy.eszJ2B0a(j10, this.sRtu3PUY ? androidx.compose.foundation.gestures.AliKj1I.Vertical : androidx.compose.foundation.gestures.AliKj1I.Horizontal);
        boolean z10 = this.sRtu3PUY;
        int iQ1ORKN = IntCompanionObject.MAX_VALUE;
        int iQLLw0g = z10 ? Integer.MAX_VALUE : fxz8mb.AAnYcst.qLLw0g(j10);
        if (this.sRtu3PUY) {
            iQ1ORKN = fxz8mb.AAnYcst.q1ORKN(j10);
        }
        androidx.compose.ui.layout.CuakH3s9 cuakH3s9PIeOLUO0 = qChIE25g.pIeOLUO0(fxz8mb.AAnYcst.zDWsfFRp(j10, 0, iQ1ORKN, 0, iQLLw0g, 5, null));
        int iCoerceAtMost = RangesKt.coerceAtMost(cuakH3s9PIeOLUO0.yeAakhkZ(), fxz8mb.AAnYcst.q1ORKN(j10));
        int iCoerceAtMost2 = RangesKt.coerceAtMost(cuakH3s9PIeOLUO0.sxIF4R1(), fxz8mb.AAnYcst.qLLw0g(j10));
        int iSxIF4R1 = cuakH3s9PIeOLUO0.sxIF4R1() - iCoerceAtMost2;
        int iYeAakhkZ = cuakH3s9PIeOLUO0.yeAakhkZ() - iCoerceAtMost;
        if (!this.sRtu3PUY) {
            iSxIF4R1 = iYeAakhkZ;
        }
        this.xnFvJEz.rJCQt16(iSxIF4R1);
        this.xnFvJEz.rtsRj(this.sRtu3PUY ? iCoerceAtMost2 : iCoerceAtMost);
        return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(qLaNltKD, iCoerceAtMost, iCoerceAtMost2, null, new MY3jR(iSxIF4R1, cuakH3s9PIeOLUO0), 4, null);
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public int oyaOvpOs(androidx.compose.ui.layout.NUIvmoc nUIvmoc, androidx.compose.ui.layout.Gyx10a gyx10a, int i10) {
        return this.sRtu3PUY ? gyx10a.zgyCN88q(IntCompanionObject.MAX_VALUE) : gyx10a.zgyCN88q(i10);
    }

    public final boolean ygu2r() {
        return this.sRtu3PUY;
    }

    public final void ytuWpJ(CPitRVD cPitRVD) {
        this.xnFvJEz = cPitRVD;
    }
}
