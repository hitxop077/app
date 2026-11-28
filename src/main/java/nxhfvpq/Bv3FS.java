package nxhfvpq;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class Bv3FS extends VVpVRy {
    @Override // nxhfvpq.N1vNRFSd
    public void dUI84(olb60wb.LNd998w lNd998w, boolean z10) {
        super.dUI84(lNd998w, z10);
        if (this.jQ1un5PA > 0) {
            N1vNRFSd n1vNRFSd = this.rxiMtKDl[0];
            n1vNRFSd.u4hrVG5i();
            LNd998w.AAnYcst aAnYcst = LNd998w.AAnYcst.LEFT;
            n1vNRFSd.zPJpxWz(aAnYcst, this, aAnYcst);
            LNd998w.AAnYcst aAnYcst2 = LNd998w.AAnYcst.RIGHT;
            n1vNRFSd.zPJpxWz(aAnYcst2, this, aAnYcst2);
            LNd998w.AAnYcst aAnYcst3 = LNd998w.AAnYcst.TOP;
            n1vNRFSd.zPJpxWz(aAnYcst3, this, aAnYcst3);
            LNd998w.AAnYcst aAnYcst4 = LNd998w.AAnYcst.BOTTOM;
            n1vNRFSd.zPJpxWz(aAnYcst4, this, aAnYcst4);
        }
    }

    @Override // nxhfvpq.VVpVRy
    public void n40GqHTQ(int i10, int i11, int i12, int i13) {
        int iWsnPLH = wsnPLH() + mdZSo();
        int iPRC4y = pRC4y() + q621agW();
        if (this.jQ1un5PA > 0) {
            iWsnPLH += this.rxiMtKDl[0].akPTh9t();
            iPRC4y += this.rxiMtKDl[0].mK94T();
        }
        int iMax = Math.max(myMyVU(), iWsnPLH);
        int iMax2 = Math.max(f4bPf(), iPRC4y);
        if (i10 != 1073741824) {
            if (i10 == Integer.MIN_VALUE) {
                i11 = Math.min(iMax, i11);
            } else {
                i11 = i10 == 0 ? iMax : 0;
            }
        }
        if (i12 != 1073741824) {
            if (i12 == Integer.MIN_VALUE) {
                i13 = Math.min(iMax2, i13);
            } else {
                i13 = i12 == 0 ? iMax2 : 0;
            }
        }
        hk3cm(i11, i13);
        tF6en9aP(i11);
        tV9jQB5(i13);
        vZ7b2(this.jQ1un5PA > 0);
    }
}
