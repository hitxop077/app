package Ms;

/* JADX INFO: loaded from: classes5.dex */
public class N1vNRFSd extends RFQ3AA8 {
    public final byte[] fdmP9GD;
    public final byte[] gmzPK;
    public final byte[] vskcqLTQ;
    public final byte[] xINpNt2d;
    public final byte[] zYD7SXW6;

    public N1vNRFSd(LNd998w lNd998w, byte[] bArr) {
        super(true, lNd998w);
        MY3jR mY3jREszJ2B0a = lNd998w.eszJ2B0a();
        this.gmzPK = wt.MY3jR.c1pvtY(bArr, 0, mY3jREszJ2B0a.zDWsfFRp());
        int iZDWsfFRp = mY3jREszJ2B0a.zDWsfFRp();
        this.fdmP9GD = wt.MY3jR.c1pvtY(bArr, iZDWsfFRp, (mY3jREszJ2B0a.eLbhX59K() + iZDWsfFRp) - 32);
        int iELbhX59K = iZDWsfFRp + (mY3jREszJ2B0a.eLbhX59K() - 32);
        int i10 = iELbhX59K + 32;
        this.vskcqLTQ = wt.MY3jR.c1pvtY(bArr, iELbhX59K, i10);
        int i11 = iELbhX59K + 64;
        this.zYD7SXW6 = wt.MY3jR.c1pvtY(bArr, i10, i11);
        this.xINpNt2d = wt.MY3jR.c1pvtY(bArr, i11, iELbhX59K + 96);
    }

    public XbU7b eLbhX59K() {
        return new XbU7b(aXYSYCVY(), this.fdmP9GD, this.vskcqLTQ);
    }

    public byte[] getEncoded() {
        return wt.MY3jR.rtsRj(new byte[][]{this.gmzPK, this.fdmP9GD, this.vskcqLTQ, this.zYD7SXW6, this.xINpNt2d});
    }
}
