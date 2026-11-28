package androidx.compose.foundation.layout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ECK8f extends Kuh1mAB7 {
    public boolean cOkM2;
    public FsJiNjAN xnFvJEz;

    public ECK8f(FsJiNjAN fsJiNjAN, boolean z10) {
        this.xnFvJEz = fsJiNjAN;
        this.cOkM2 = z10;
    }

    @Override // androidx.compose.foundation.layout.Kuh1mAB7
    public boolean aJzbOa5L() {
        return this.cOkM2;
    }

    @Override // androidx.compose.foundation.layout.Kuh1mAB7, androidx.compose.ui.node.PGzD6265
    public int bsO5Vo(androidx.compose.ui.layout.NUIvmoc nUIvmoc, androidx.compose.ui.layout.Gyx10a gyx10a, int i10) {
        return this.xnFvJEz == FsJiNjAN.Min ? gyx10a.zgyCN88q(i10) : gyx10a.ax4dV(i10);
    }

    @Override // androidx.compose.foundation.layout.Kuh1mAB7
    public long mbqfW(androidx.compose.ui.layout.QLaNltKD qLaNltKD, androidx.compose.ui.layout.QChIE25g qChIE25g, long j10) {
        int iZgyCN88q = this.xnFvJEz == FsJiNjAN.Min ? qChIE25g.zgyCN88q(fxz8mb.AAnYcst.qLLw0g(j10)) : qChIE25g.ax4dV(fxz8mb.AAnYcst.qLLw0g(j10));
        if (iZgyCN88q < 0) {
            iZgyCN88q = 0;
        }
        return fxz8mb.AAnYcst.aXYSYCVY.ivfTYNl(iZgyCN88q);
    }

    public final void mpAwBV(FsJiNjAN fsJiNjAN) {
        this.xnFvJEz = fsJiNjAN;
    }

    @Override // androidx.compose.foundation.layout.Kuh1mAB7, androidx.compose.ui.node.PGzD6265
    public int oyaOvpOs(androidx.compose.ui.layout.NUIvmoc nUIvmoc, androidx.compose.ui.layout.Gyx10a gyx10a, int i10) {
        return this.xnFvJEz == FsJiNjAN.Min ? gyx10a.zgyCN88q(i10) : gyx10a.ax4dV(i10);
    }

    public void ygu2r(boolean z10) {
        this.cOkM2 = z10;
    }
}
