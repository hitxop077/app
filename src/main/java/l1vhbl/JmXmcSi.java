package l1vhbl;

import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JmXmcSi implements XR9Xco {
    public final long[] aXYSYCVY;
    public final long eLbhX59K;
    public final long[] eszJ2B0a;
    public final boolean zDWsfFRp;

    public JmXmcSi(long[] jArr, long[] jArr2, long j10) {
        t3jmd7k.MY3jR.eszJ2B0a(jArr.length == jArr2.length);
        int length = jArr2.length;
        boolean z10 = length > 0;
        this.zDWsfFRp = z10;
        if (!z10 || jArr2[0] <= 0) {
            this.eszJ2B0a = jArr;
            this.aXYSYCVY = jArr2;
        } else {
            int i10 = length + 1;
            long[] jArr3 = new long[i10];
            this.eszJ2B0a = jArr3;
            long[] jArr4 = new long[i10];
            this.aXYSYCVY = jArr4;
            System.arraycopy(jArr, 0, jArr3, 1, length);
            System.arraycopy(jArr2, 0, jArr4, 1, length);
        }
        this.eLbhX59K = j10;
    }

    @Override // l1vhbl.XR9Xco
    public XR9Xco.MY3jR eLbhX59K(long j10) {
        if (!this.zDWsfFRp) {
            return new XR9Xco.MY3jR(H8UuVVi.eLbhX59K);
        }
        int iRjljd6i = YcaGN.rjljd6i(this.aXYSYCVY, j10, true, true);
        H8UuVVi h8UuVVi = new H8UuVVi(this.aXYSYCVY[iRjljd6i], this.eszJ2B0a[iRjljd6i]);
        if (h8UuVVi.eszJ2B0a == j10 || iRjljd6i == this.aXYSYCVY.length - 1) {
            return new XR9Xco.MY3jR(h8UuVVi);
        }
        int i10 = iRjljd6i + 1;
        return new XR9Xco.MY3jR(h8UuVVi, new H8UuVVi(this.aXYSYCVY[i10], this.eszJ2B0a[i10]));
    }

    @Override // l1vhbl.XR9Xco
    public long rjljd6i() {
        return this.eLbhX59K;
    }

    @Override // l1vhbl.XR9Xco
    public boolean zDWsfFRp() {
        return this.zDWsfFRp;
    }
}
