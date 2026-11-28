package androidx.compose.ui.layout;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class CWlPQz9u {
    public static final CWlPQz9u eszJ2B0a = new CWlPQz9u();

    /* JADX INFO: compiled from: Obfuscated */
    public enum LNd998w {
        Width,
        Height
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements QChIE25g {
        public final LNd998w gmzPK;
        public final Gyx10a njNibPNp;
        public final RFQ3AA8 vo5p9AUA;

        public MY3jR(Gyx10a gyx10a, RFQ3AA8 rfq3aa8, LNd998w lNd998w) {
            this.njNibPNp = gyx10a;
            this.vo5p9AUA = rfq3aa8;
            this.gmzPK = lNd998w;
        }

        @Override // androidx.compose.ui.layout.Gyx10a
        public int ax4dV(int i10) {
            return this.njNibPNp.ax4dV(i10);
        }

        @Override // androidx.compose.ui.layout.Gyx10a
        public int gOqrBax(int i10) {
            return this.njNibPNp.gOqrBax(i10);
        }

        @Override // androidx.compose.ui.layout.Gyx10a
        public int oFBLnx7(int i10) {
            return this.njNibPNp.oFBLnx7(i10);
        }

        @Override // androidx.compose.ui.layout.Gyx10a
        public Object osx7Pl0E() {
            return this.njNibPNp.osx7Pl0E();
        }

        @Override // androidx.compose.ui.layout.QChIE25g
        public CuakH3s9 pIeOLUO0(long j10) {
            if (this.gmzPK == LNd998w.Width) {
                return new AAnYcst(this.vo5p9AUA == RFQ3AA8.Max ? this.njNibPNp.ax4dV(fxz8mb.AAnYcst.qLLw0g(j10)) : this.njNibPNp.zgyCN88q(fxz8mb.AAnYcst.qLLw0g(j10)), fxz8mb.AAnYcst.dUI84(j10) ? fxz8mb.AAnYcst.qLLw0g(j10) : 32767);
            }
            return new AAnYcst(fxz8mb.AAnYcst.oZ7qYn(j10) ? fxz8mb.AAnYcst.q1ORKN(j10) : 32767, this.vo5p9AUA == RFQ3AA8.Max ? this.njNibPNp.gOqrBax(fxz8mb.AAnYcst.q1ORKN(j10)) : this.njNibPNp.oFBLnx7(fxz8mb.AAnYcst.q1ORKN(j10)));
        }

        @Override // androidx.compose.ui.layout.Gyx10a
        public int zgyCN88q(int i10) {
            return this.njNibPNp.zgyCN88q(i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum RFQ3AA8 {
        Min,
        Max
    }

    public final int aXYSYCVY(AliKj1I aliKj1I, NUIvmoc nUIvmoc, Gyx10a gyx10a, int i10) {
        return aliKj1I.osx7Pl0E(new JmXmcSi(nUIvmoc, nUIvmoc.getLayoutDirection()), new MY3jR(gyx10a, RFQ3AA8.Max, LNd998w.Width), fxz8mb.RFQ3AA8.aXYSYCVY(0, 0, 0, i10, 7, null)).getWidth();
    }

    public final int eLbhX59K(AliKj1I aliKj1I, NUIvmoc nUIvmoc, Gyx10a gyx10a, int i10) {
        return aliKj1I.osx7Pl0E(new JmXmcSi(nUIvmoc, nUIvmoc.getLayoutDirection()), new MY3jR(gyx10a, RFQ3AA8.Min, LNd998w.Height), fxz8mb.RFQ3AA8.aXYSYCVY(0, i10, 0, 0, 13, null)).getHeight();
    }

    public final int eszJ2B0a(AliKj1I aliKj1I, NUIvmoc nUIvmoc, Gyx10a gyx10a, int i10) {
        return aliKj1I.osx7Pl0E(new JmXmcSi(nUIvmoc, nUIvmoc.getLayoutDirection()), new MY3jR(gyx10a, RFQ3AA8.Max, LNd998w.Height), fxz8mb.RFQ3AA8.aXYSYCVY(0, i10, 0, 0, 13, null)).getHeight();
    }

    public final int zDWsfFRp(AliKj1I aliKj1I, NUIvmoc nUIvmoc, Gyx10a gyx10a, int i10) {
        return aliKj1I.osx7Pl0E(new JmXmcSi(nUIvmoc, nUIvmoc.getLayoutDirection()), new MY3jR(gyx10a, RFQ3AA8.Min, LNd998w.Width), fxz8mb.RFQ3AA8.aXYSYCVY(0, 0, 0, i10, 7, null)).getWidth();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends CuakH3s9 {
        public AAnYcst(int i10, int i11) {
            iQJlO(fxz8mb.O5Z56VT6.eszJ2B0a(i10, i11));
        }

        @Override // androidx.compose.ui.layout.YcaGN
        public int cNOKsX(androidx.compose.ui.layout.MY3jR mY3jR) {
            return Integer.MIN_VALUE;
        }

        @Override // androidx.compose.ui.layout.CuakH3s9
        public void k3b39g5(long j10, float f10, Function1 function1) {
        }
    }
}
