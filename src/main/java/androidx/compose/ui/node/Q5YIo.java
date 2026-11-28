package androidx.compose.ui.node;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Q5YIo {
    public static final Q5YIo eszJ2B0a = new Q5YIo();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements androidx.compose.ui.layout.QChIE25g {
        public final N1vNRFSd gmzPK;
        public final androidx.compose.ui.layout.Gyx10a njNibPNp;
        public final LNd998w vo5p9AUA;

        public AAnYcst(androidx.compose.ui.layout.Gyx10a gyx10a, LNd998w lNd998w, N1vNRFSd n1vNRFSd) {
            this.njNibPNp = gyx10a;
            this.vo5p9AUA = lNd998w;
            this.gmzPK = n1vNRFSd;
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
        public androidx.compose.ui.layout.CuakH3s9 pIeOLUO0(long j10) {
            if (this.gmzPK == N1vNRFSd.Width) {
                return new RFQ3AA8(this.vo5p9AUA == LNd998w.Max ? this.njNibPNp.ax4dV(fxz8mb.AAnYcst.qLLw0g(j10)) : this.njNibPNp.zgyCN88q(fxz8mb.AAnYcst.qLLw0g(j10)), fxz8mb.AAnYcst.dUI84(j10) ? fxz8mb.AAnYcst.qLLw0g(j10) : 32767);
            }
            return new RFQ3AA8(fxz8mb.AAnYcst.oZ7qYn(j10) ? fxz8mb.AAnYcst.q1ORKN(j10) : 32767, this.vo5p9AUA == LNd998w.Max ? this.njNibPNp.gOqrBax(fxz8mb.AAnYcst.q1ORKN(j10)) : this.njNibPNp.oFBLnx7(fxz8mb.AAnYcst.q1ORKN(j10)));
        }

        @Override // androidx.compose.ui.layout.Gyx10a
        public int zgyCN88q(int i10) {
            return this.njNibPNp.zgyCN88q(i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum LNd998w {
        Min,
        Max
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        androidx.compose.ui.layout.O0DWnU eszJ2B0a(androidx.compose.ui.layout.XbU7b xbU7b, androidx.compose.ui.layout.QChIE25g qChIE25g, long j10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum N1vNRFSd {
        Width,
        Height
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface XbU7b {
        androidx.compose.ui.layout.O0DWnU osx7Pl0E(androidx.compose.ui.layout.QLaNltKD qLaNltKD, androidx.compose.ui.layout.QChIE25g qChIE25g, long j10);
    }

    public final int aXYSYCVY(XbU7b xbU7b, androidx.compose.ui.layout.NUIvmoc nUIvmoc, androidx.compose.ui.layout.Gyx10a gyx10a, int i10) {
        return xbU7b.osx7Pl0E(new androidx.compose.ui.layout.JmXmcSi(nUIvmoc, nUIvmoc.getLayoutDirection()), new AAnYcst(gyx10a, LNd998w.Max, N1vNRFSd.Height), fxz8mb.RFQ3AA8.aXYSYCVY(0, i10, 0, 0, 13, null)).getHeight();
    }

    public final int dUI84(MY3jR mY3jR, androidx.compose.ui.layout.RFQ3AA8 rfq3aa8, androidx.compose.ui.layout.Gyx10a gyx10a, int i10) {
        return mY3jR.eszJ2B0a(new androidx.compose.ui.layout.LNd998w(rfq3aa8, rfq3aa8.getLayoutDirection()), new AAnYcst(gyx10a, LNd998w.Min, N1vNRFSd.Width), fxz8mb.RFQ3AA8.aXYSYCVY(0, 0, 0, i10, 7, null)).getWidth();
    }

    public final int eLbhX59K(MY3jR mY3jR, androidx.compose.ui.layout.RFQ3AA8 rfq3aa8, androidx.compose.ui.layout.Gyx10a gyx10a, int i10) {
        return mY3jR.eszJ2B0a(new androidx.compose.ui.layout.LNd998w(rfq3aa8, rfq3aa8.getLayoutDirection()), new AAnYcst(gyx10a, LNd998w.Max, N1vNRFSd.Width), fxz8mb.RFQ3AA8.aXYSYCVY(0, 0, 0, i10, 7, null)).getWidth();
    }

    public final int eszJ2B0a(MY3jR mY3jR, androidx.compose.ui.layout.RFQ3AA8 rfq3aa8, androidx.compose.ui.layout.Gyx10a gyx10a, int i10) {
        return mY3jR.eszJ2B0a(new androidx.compose.ui.layout.LNd998w(rfq3aa8, rfq3aa8.getLayoutDirection()), new AAnYcst(gyx10a, LNd998w.Max, N1vNRFSd.Height), fxz8mb.RFQ3AA8.aXYSYCVY(0, i10, 0, 0, 13, null)).getHeight();
    }

    public final int ivfTYNl(MY3jR mY3jR, androidx.compose.ui.layout.RFQ3AA8 rfq3aa8, androidx.compose.ui.layout.Gyx10a gyx10a, int i10) {
        return mY3jR.eszJ2B0a(new androidx.compose.ui.layout.LNd998w(rfq3aa8, rfq3aa8.getLayoutDirection()), new AAnYcst(gyx10a, LNd998w.Min, N1vNRFSd.Height), fxz8mb.RFQ3AA8.aXYSYCVY(0, i10, 0, 0, 13, null)).getHeight();
    }

    public final int oZ7qYn(XbU7b xbU7b, androidx.compose.ui.layout.NUIvmoc nUIvmoc, androidx.compose.ui.layout.Gyx10a gyx10a, int i10) {
        return xbU7b.osx7Pl0E(new androidx.compose.ui.layout.JmXmcSi(nUIvmoc, nUIvmoc.getLayoutDirection()), new AAnYcst(gyx10a, LNd998w.Min, N1vNRFSd.Width), fxz8mb.RFQ3AA8.aXYSYCVY(0, 0, 0, i10, 7, null)).getWidth();
    }

    public final int osx7Pl0E(XbU7b xbU7b, androidx.compose.ui.layout.NUIvmoc nUIvmoc, androidx.compose.ui.layout.Gyx10a gyx10a, int i10) {
        return xbU7b.osx7Pl0E(new androidx.compose.ui.layout.JmXmcSi(nUIvmoc, nUIvmoc.getLayoutDirection()), new AAnYcst(gyx10a, LNd998w.Min, N1vNRFSd.Height), fxz8mb.RFQ3AA8.aXYSYCVY(0, i10, 0, 0, 13, null)).getHeight();
    }

    public final int zDWsfFRp(XbU7b xbU7b, androidx.compose.ui.layout.NUIvmoc nUIvmoc, androidx.compose.ui.layout.Gyx10a gyx10a, int i10) {
        return xbU7b.osx7Pl0E(new androidx.compose.ui.layout.JmXmcSi(nUIvmoc, nUIvmoc.getLayoutDirection()), new AAnYcst(gyx10a, LNd998w.Max, N1vNRFSd.Width), fxz8mb.RFQ3AA8.aXYSYCVY(0, 0, 0, i10, 7, null)).getWidth();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends androidx.compose.ui.layout.CuakH3s9 {
        public RFQ3AA8(int i10, int i11) {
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
