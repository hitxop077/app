package j5fm6f;

import l1vhbl.H8UuVVi;
import l1vhbl.XR9Xco;
import q57uv07c.QLaNltKD;
import t3jmd7k.O5Z56VT6;
import t3jmd7k.YcaGN;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class HicDZW implements W7Cnq5 {
    public final int aXYSYCVY;
    public final long eLbhX59K;
    public final long eszJ2B0a;
    public final long ivfTYNl;
    public final long[] osx7Pl0E;
    public final long zDWsfFRp;

    public HicDZW(long j10, int i10, long j11) {
        this(j10, i10, j11, -1L, null);
    }

    public static HicDZW eszJ2B0a(long j10, long j11, QLaNltKD.MY3jR mY3jR, ZKBAd zKBAd) {
        int iEgsKh;
        int i10 = mY3jR.dUI84;
        int i11 = mY3jR.zDWsfFRp;
        int iUYRSwDm = zKBAd.uYRSwDm();
        if ((iUYRSwDm & 1) != 1 || (iEgsKh = zKBAd.egsKh()) == 0) {
            return null;
        }
        long jNZaGFW = YcaGN.nZaGFW(iEgsKh, ((long) i10) * 1000000, i11);
        if ((iUYRSwDm & 6) != 6) {
            return new HicDZW(j11, mY3jR.eLbhX59K, jNZaGFW);
        }
        long jFk0tr = zKBAd.fk0tr();
        long[] jArr = new long[100];
        for (int i12 = 0; i12 < 100; i12++) {
            jArr[i12] = zKBAd.jdF33N();
        }
        if (j10 != -1) {
            long j12 = j11 + jFk0tr;
            if (j10 != j12) {
                StringBuilder sb2 = new StringBuilder(67);
                sb2.append("XING data size mismatch: ");
                sb2.append(j10);
                sb2.append(", ");
                sb2.append(j12);
                O5Z56VT6.rjljd6i("XingSeeker", sb2.toString());
            }
        }
        return new HicDZW(j11, mY3jR.eLbhX59K, jNZaGFW, jFk0tr, jArr);
    }

    public final long aXYSYCVY(int i10) {
        return (this.eLbhX59K * ((long) i10)) / 100;
    }

    @Override // j5fm6f.W7Cnq5
    public long dUI84() {
        return this.ivfTYNl;
    }

    @Override // l1vhbl.XR9Xco
    public XR9Xco.MY3jR eLbhX59K(long j10) {
        if (!zDWsfFRp()) {
            return new XR9Xco.MY3jR(new H8UuVVi(0L, this.eszJ2B0a + ((long) this.aXYSYCVY)));
        }
        long jRJCQt16 = YcaGN.rJCQt16(j10, 0L, this.eLbhX59K);
        double d10 = (jRJCQt16 * 100.0d) / this.eLbhX59K;
        double d11 = 0.0d;
        if (d10 > 0.0d) {
            if (d10 >= 100.0d) {
                d11 = 256.0d;
            } else {
                int i10 = (int) d10;
                long[] jArr = (long[]) t3jmd7k.MY3jR.oZ7qYn(this.osx7Pl0E);
                double d12 = jArr[i10];
                d11 = d12 + ((d10 - ((double) i10)) * ((i10 == 99 ? 256.0d : jArr[i10 + 1]) - d12));
            }
        }
        return new XR9Xco.MY3jR(new H8UuVVi(jRJCQt16, this.eszJ2B0a + YcaGN.rJCQt16(Math.round((d11 / 256.0d) * this.zDWsfFRp), this.aXYSYCVY, this.zDWsfFRp - 1)));
    }

    @Override // j5fm6f.W7Cnq5
    public long oZ7qYn(long j10) {
        long j11 = j10 - this.eszJ2B0a;
        if (!zDWsfFRp() || j11 <= this.aXYSYCVY) {
            return 0L;
        }
        long[] jArr = (long[]) t3jmd7k.MY3jR.oZ7qYn(this.osx7Pl0E);
        double d10 = (j11 * 256.0d) / this.zDWsfFRp;
        int iRjljd6i = YcaGN.rjljd6i(jArr, (long) d10, true, true);
        long jAXYSYCVY = aXYSYCVY(iRjljd6i);
        long j12 = jArr[iRjljd6i];
        int i10 = iRjljd6i + 1;
        long jAXYSYCVY2 = aXYSYCVY(i10);
        long j13 = iRjljd6i == 99 ? 256L : jArr[i10];
        return jAXYSYCVY + Math.round((j12 == j13 ? 0.0d : (d10 - j12) / (j13 - j12)) * (jAXYSYCVY2 - jAXYSYCVY));
    }

    @Override // l1vhbl.XR9Xco
    public long rjljd6i() {
        return this.eLbhX59K;
    }

    @Override // l1vhbl.XR9Xco
    public boolean zDWsfFRp() {
        return this.osx7Pl0E != null;
    }

    public HicDZW(long j10, int i10, long j11, long j12, long[] jArr) {
        this.eszJ2B0a = j10;
        this.aXYSYCVY = i10;
        this.eLbhX59K = j11;
        this.osx7Pl0E = jArr;
        this.zDWsfFRp = j12;
        this.ivfTYNl = j12 != -1 ? j10 + j12 : -1L;
    }
}
