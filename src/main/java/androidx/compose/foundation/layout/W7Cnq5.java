package androidx.compose.foundation.layout;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class W7Cnq5 extends androidx.compose.ui.JQAVH.RFQ3AA8 implements androidx.compose.ui.node.PGzD6265 {
    public boolean cOkM2;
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

    public W7Cnq5(float f10, boolean z10) {
        this.xnFvJEz = f10;
        this.cOkM2 = z10;
    }

    public static /* synthetic */ long lfkSI(W7Cnq5 w7Cnq5, long j10, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return w7Cnq5.rFPiQv6(j10, z10);
    }

    public static /* synthetic */ long xtQACAHT(W7Cnq5 w7Cnq5, long j10, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return w7Cnq5.mtvoSHYx(j10, z10);
    }

    public static /* synthetic */ long ytuWpJ(W7Cnq5 w7Cnq5, long j10, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return w7Cnq5.mpAwBV(j10, z10);
    }

    public static /* synthetic */ long ywA25jds(W7Cnq5 w7Cnq5, long j10, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return w7Cnq5.j7Fl83(j10, z10);
    }

    public final void aJzbOa5L(float f10) {
        this.xnFvJEz = f10;
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public int bsO5Vo(androidx.compose.ui.layout.NUIvmoc nUIvmoc, androidx.compose.ui.layout.Gyx10a gyx10a, int i10) {
        return i10 != Integer.MAX_VALUE ? Math.round(i10 * this.xnFvJEz) : gyx10a.ax4dV(i10);
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public int eImdmIyv(androidx.compose.ui.layout.NUIvmoc nUIvmoc, androidx.compose.ui.layout.Gyx10a gyx10a, int i10) {
        return i10 != Integer.MAX_VALUE ? Math.round(i10 / this.xnFvJEz) : gyx10a.gOqrBax(i10);
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public int gA0EO(androidx.compose.ui.layout.NUIvmoc nUIvmoc, androidx.compose.ui.layout.Gyx10a gyx10a, int i10) {
        return i10 != Integer.MAX_VALUE ? Math.round(i10 / this.xnFvJEz) : gyx10a.oFBLnx7(i10);
    }

    public final long j7Fl83(long j10, boolean z10) {
        int iUTIfLNK0 = fxz8mb.AAnYcst.uTIfLNK0(j10);
        int iRound = Math.round(iUTIfLNK0 * this.xnFvJEz);
        if (iRound > 0) {
            long jEszJ2B0a = fxz8mb.O5Z56VT6.eszJ2B0a(iRound, iUTIfLNK0);
            if (!z10 || fxz8mb.RFQ3AA8.uTIfLNK0(j10, jEszJ2B0a)) {
                return jEszJ2B0a;
            }
        }
        return fxz8mb.NUIvmoc.aXYSYCVY.eszJ2B0a();
    }

    public final long mbqfW(long j10) {
        if (this.cOkM2) {
            long jYtuWpJ = ytuWpJ(this, j10, false, 1, null);
            fxz8mb.NUIvmoc.MY3jR mY3jR = fxz8mb.NUIvmoc.aXYSYCVY;
            if (!fxz8mb.NUIvmoc.ivfTYNl(jYtuWpJ, mY3jR.eszJ2B0a())) {
                return jYtuWpJ;
            }
            long jXtQACAHT = xtQACAHT(this, j10, false, 1, null);
            if (!fxz8mb.NUIvmoc.ivfTYNl(jXtQACAHT, mY3jR.eszJ2B0a())) {
                return jXtQACAHT;
            }
            long jYwA25jds = ywA25jds(this, j10, false, 1, null);
            if (!fxz8mb.NUIvmoc.ivfTYNl(jYwA25jds, mY3jR.eszJ2B0a())) {
                return jYwA25jds;
            }
            long jLfkSI = lfkSI(this, j10, false, 1, null);
            if (!fxz8mb.NUIvmoc.ivfTYNl(jLfkSI, mY3jR.eszJ2B0a())) {
                return jLfkSI;
            }
            long jMpAwBV = mpAwBV(j10, false);
            if (!fxz8mb.NUIvmoc.ivfTYNl(jMpAwBV, mY3jR.eszJ2B0a())) {
                return jMpAwBV;
            }
            long jMtvoSHYx = mtvoSHYx(j10, false);
            if (!fxz8mb.NUIvmoc.ivfTYNl(jMtvoSHYx, mY3jR.eszJ2B0a())) {
                return jMtvoSHYx;
            }
            long jJ7Fl83 = j7Fl83(j10, false);
            if (!fxz8mb.NUIvmoc.ivfTYNl(jJ7Fl83, mY3jR.eszJ2B0a())) {
                return jJ7Fl83;
            }
            long jRFPiQv6 = rFPiQv6(j10, false);
            if (!fxz8mb.NUIvmoc.ivfTYNl(jRFPiQv6, mY3jR.eszJ2B0a())) {
                return jRFPiQv6;
            }
        } else {
            long jXtQACAHT2 = xtQACAHT(this, j10, false, 1, null);
            fxz8mb.NUIvmoc.MY3jR mY3jR2 = fxz8mb.NUIvmoc.aXYSYCVY;
            if (!fxz8mb.NUIvmoc.ivfTYNl(jXtQACAHT2, mY3jR2.eszJ2B0a())) {
                return jXtQACAHT2;
            }
            long jYtuWpJ2 = ytuWpJ(this, j10, false, 1, null);
            if (!fxz8mb.NUIvmoc.ivfTYNl(jYtuWpJ2, mY3jR2.eszJ2B0a())) {
                return jYtuWpJ2;
            }
            long jLfkSI2 = lfkSI(this, j10, false, 1, null);
            if (!fxz8mb.NUIvmoc.ivfTYNl(jLfkSI2, mY3jR2.eszJ2B0a())) {
                return jLfkSI2;
            }
            long jYwA25jds2 = ywA25jds(this, j10, false, 1, null);
            if (!fxz8mb.NUIvmoc.ivfTYNl(jYwA25jds2, mY3jR2.eszJ2B0a())) {
                return jYwA25jds2;
            }
            long jMtvoSHYx2 = mtvoSHYx(j10, false);
            if (!fxz8mb.NUIvmoc.ivfTYNl(jMtvoSHYx2, mY3jR2.eszJ2B0a())) {
                return jMtvoSHYx2;
            }
            long jMpAwBV2 = mpAwBV(j10, false);
            if (!fxz8mb.NUIvmoc.ivfTYNl(jMpAwBV2, mY3jR2.eszJ2B0a())) {
                return jMpAwBV2;
            }
            long jRFPiQv7 = rFPiQv6(j10, false);
            if (!fxz8mb.NUIvmoc.ivfTYNl(jRFPiQv7, mY3jR2.eszJ2B0a())) {
                return jRFPiQv7;
            }
            long jJ7Fl84 = j7Fl83(j10, false);
            if (!fxz8mb.NUIvmoc.ivfTYNl(jJ7Fl84, mY3jR2.eszJ2B0a())) {
                return jJ7Fl84;
            }
        }
        return fxz8mb.NUIvmoc.aXYSYCVY.eszJ2B0a();
    }

    public final long mpAwBV(long j10, boolean z10) {
        int iRound;
        int iQLLw0g = fxz8mb.AAnYcst.qLLw0g(j10);
        if (iQLLw0g != Integer.MAX_VALUE && (iRound = Math.round(iQLLw0g * this.xnFvJEz)) > 0) {
            long jEszJ2B0a = fxz8mb.O5Z56VT6.eszJ2B0a(iRound, iQLLw0g);
            if (!z10 || fxz8mb.RFQ3AA8.uTIfLNK0(j10, jEszJ2B0a)) {
                return jEszJ2B0a;
            }
        }
        return fxz8mb.NUIvmoc.aXYSYCVY.eszJ2B0a();
    }

    public final long mtvoSHYx(long j10, boolean z10) {
        int iRound;
        int iQ1ORKN = fxz8mb.AAnYcst.q1ORKN(j10);
        if (iQ1ORKN != Integer.MAX_VALUE && (iRound = Math.round(iQ1ORKN / this.xnFvJEz)) > 0) {
            long jEszJ2B0a = fxz8mb.O5Z56VT6.eszJ2B0a(iQ1ORKN, iRound);
            if (!z10 || fxz8mb.RFQ3AA8.uTIfLNK0(j10, jEszJ2B0a)) {
                return jEszJ2B0a;
            }
        }
        return fxz8mb.NUIvmoc.aXYSYCVY.eszJ2B0a();
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public androidx.compose.ui.layout.O0DWnU osx7Pl0E(androidx.compose.ui.layout.QLaNltKD qLaNltKD, androidx.compose.ui.layout.QChIE25g qChIE25g, long j10) {
        long jMbqfW = mbqfW(j10);
        if (!fxz8mb.NUIvmoc.ivfTYNl(jMbqfW, fxz8mb.NUIvmoc.aXYSYCVY.eszJ2B0a())) {
            j10 = fxz8mb.AAnYcst.aXYSYCVY.eLbhX59K(fxz8mb.NUIvmoc.dUI84(jMbqfW), fxz8mb.NUIvmoc.osx7Pl0E(jMbqfW));
        }
        androidx.compose.ui.layout.CuakH3s9 cuakH3s9PIeOLUO0 = qChIE25g.pIeOLUO0(j10);
        return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(qLaNltKD, cuakH3s9PIeOLUO0.yeAakhkZ(), cuakH3s9PIeOLUO0.sxIF4R1(), null, new MY3jR(cuakH3s9PIeOLUO0), 4, null);
    }

    @Override // androidx.compose.ui.node.PGzD6265
    public int oyaOvpOs(androidx.compose.ui.layout.NUIvmoc nUIvmoc, androidx.compose.ui.layout.Gyx10a gyx10a, int i10) {
        return i10 != Integer.MAX_VALUE ? Math.round(i10 * this.xnFvJEz) : gyx10a.zgyCN88q(i10);
    }

    public final long rFPiQv6(long j10, boolean z10) {
        int iUYRSwDm = fxz8mb.AAnYcst.uYRSwDm(j10);
        int iRound = Math.round(iUYRSwDm / this.xnFvJEz);
        if (iRound > 0) {
            long jEszJ2B0a = fxz8mb.O5Z56VT6.eszJ2B0a(iUYRSwDm, iRound);
            if (!z10 || fxz8mb.RFQ3AA8.uTIfLNK0(j10, jEszJ2B0a)) {
                return jEszJ2B0a;
            }
        }
        return fxz8mb.NUIvmoc.aXYSYCVY.eszJ2B0a();
    }

    public final void ygu2r(boolean z10) {
        this.cOkM2 = z10;
    }
}
