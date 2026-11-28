package l1vhbl;

import t3jmd7k.YcaGN;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class VI3TfJlk implements XR9Xco {
    public final long aXYSYCVY;
    public final Gyx10a eszJ2B0a;

    public VI3TfJlk(Gyx10a gyx10a, long j10) {
        this.eszJ2B0a = gyx10a;
        this.aXYSYCVY = j10;
    }

    @Override // l1vhbl.XR9Xco
    public XR9Xco.MY3jR eLbhX59K(long j10) {
        t3jmd7k.MY3jR.oZ7qYn(this.eszJ2B0a.qLLw0g);
        Gyx10a gyx10a = this.eszJ2B0a;
        Gyx10a.MY3jR mY3jR = gyx10a.qLLw0g;
        long[] jArr = mY3jR.eszJ2B0a;
        long[] jArr2 = mY3jR.aXYSYCVY;
        int iRjljd6i = YcaGN.rjljd6i(jArr, gyx10a.rjljd6i(j10), true, false);
        H8UuVVi h8UuVViEszJ2B0a = eszJ2B0a(iRjljd6i == -1 ? 0L : jArr[iRjljd6i], iRjljd6i != -1 ? jArr2[iRjljd6i] : 0L);
        if (h8UuVViEszJ2B0a.eszJ2B0a == j10 || iRjljd6i == jArr.length - 1) {
            return new XR9Xco.MY3jR(h8UuVViEszJ2B0a);
        }
        int i10 = iRjljd6i + 1;
        return new XR9Xco.MY3jR(h8UuVViEszJ2B0a, eszJ2B0a(jArr[i10], jArr2[i10]));
    }

    public final H8UuVVi eszJ2B0a(long j10, long j11) {
        return new H8UuVVi((j10 * 1000000) / ((long) this.eszJ2B0a.ivfTYNl), this.aXYSYCVY + j11);
    }

    @Override // l1vhbl.XR9Xco
    public long rjljd6i() {
        return this.eszJ2B0a.osx7Pl0E();
    }

    @Override // l1vhbl.XR9Xco
    public boolean zDWsfFRp() {
        return true;
    }
}
