package androidx.compose.foundation.layout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class YcaGN extends Kuh1mAB7 {
    public boolean cOkM2;
    public FsJiNjAN xnFvJEz;

    public YcaGN(FsJiNjAN fsJiNjAN, boolean z10) {
        this.xnFvJEz = fsJiNjAN;
        this.cOkM2 = z10;
    }

    @Override // androidx.compose.foundation.layout.Kuh1mAB7
    public boolean aJzbOa5L() {
        return this.cOkM2;
    }

    @Override // androidx.compose.foundation.layout.Kuh1mAB7, androidx.compose.ui.node.PGzD6265
    public int eImdmIyv(androidx.compose.ui.layout.NUIvmoc nUIvmoc, androidx.compose.ui.layout.Gyx10a gyx10a, int i10) {
        return this.xnFvJEz == FsJiNjAN.Min ? gyx10a.oFBLnx7(i10) : gyx10a.gOqrBax(i10);
    }

    @Override // androidx.compose.foundation.layout.Kuh1mAB7, androidx.compose.ui.node.PGzD6265
    public int gA0EO(androidx.compose.ui.layout.NUIvmoc nUIvmoc, androidx.compose.ui.layout.Gyx10a gyx10a, int i10) {
        return this.xnFvJEz == FsJiNjAN.Min ? gyx10a.oFBLnx7(i10) : gyx10a.gOqrBax(i10);
    }

    @Override // androidx.compose.foundation.layout.Kuh1mAB7
    public long mbqfW(androidx.compose.ui.layout.QLaNltKD qLaNltKD, androidx.compose.ui.layout.QChIE25g qChIE25g, long j10) {
        int iOFBLnx7 = this.xnFvJEz == FsJiNjAN.Min ? qChIE25g.oFBLnx7(fxz8mb.AAnYcst.q1ORKN(j10)) : qChIE25g.gOqrBax(fxz8mb.AAnYcst.q1ORKN(j10));
        if (iOFBLnx7 < 0) {
            iOFBLnx7 = 0;
        }
        return fxz8mb.AAnYcst.aXYSYCVY.zDWsfFRp(iOFBLnx7);
    }

    public final void mpAwBV(FsJiNjAN fsJiNjAN) {
        this.xnFvJEz = fsJiNjAN;
    }

    public void ygu2r(boolean z10) {
        this.cOkM2 = z10;
    }
}
