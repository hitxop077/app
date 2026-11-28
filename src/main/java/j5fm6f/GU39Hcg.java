package j5fm6f;

import l1vhbl.H8UuVVi;
import l1vhbl.XR9Xco;
import q57uv07c.QLaNltKD;
import t3jmd7k.O5Z56VT6;
import t3jmd7k.YcaGN;
import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GU39Hcg implements W7Cnq5 {
    public final long[] aXYSYCVY;
    public final long eLbhX59K;
    public final long[] eszJ2B0a;
    public final long zDWsfFRp;

    public GU39Hcg(long[] jArr, long[] jArr2, long j10, long j11) {
        this.eszJ2B0a = jArr;
        this.aXYSYCVY = jArr2;
        this.eLbhX59K = j10;
        this.zDWsfFRp = j11;
    }

    public static GU39Hcg eszJ2B0a(long j10, long j11, QLaNltKD.MY3jR mY3jR, ZKBAd zKBAd) {
        int iJdF33N;
        zKBAd.sVizei(10);
        int iUYRSwDm = zKBAd.uYRSwDm();
        GU39Hcg gU39Hcg = null;
        if (iUYRSwDm <= 0) {
            return null;
        }
        int i10 = mY3jR.zDWsfFRp;
        long jNZaGFW = YcaGN.nZaGFW(iUYRSwDm, ((long) (i10 >= 32000 ? 1152 : 576)) * 1000000, i10);
        int iD3penA = zKBAd.d3penA();
        int iD3penA2 = zKBAd.d3penA();
        int iD3penA3 = zKBAd.d3penA();
        zKBAd.sVizei(2);
        long j12 = j11 + ((long) mY3jR.eLbhX59K);
        long[] jArr = new long[iD3penA];
        long[] jArr2 = new long[iD3penA];
        int i11 = 0;
        long j13 = j11;
        while (i11 < iD3penA) {
            GU39Hcg gU39Hcg2 = gU39Hcg;
            int i12 = iD3penA2;
            long[] jArr3 = jArr;
            jArr3[i11] = (((long) i11) * jNZaGFW) / ((long) iD3penA);
            jArr2[i11] = Math.max(j13, j12);
            if (iD3penA3 == 1) {
                iJdF33N = zKBAd.jdF33N();
            } else if (iD3penA3 == 2) {
                iJdF33N = zKBAd.d3penA();
            } else if (iD3penA3 == 3) {
                iJdF33N = zKBAd.z3luKc();
            } else {
                if (iD3penA3 != 4) {
                    return gU39Hcg2;
                }
                iJdF33N = zKBAd.egsKh();
            }
            j13 += (long) (iJdF33N * i12);
            i11++;
            gU39Hcg = gU39Hcg2;
            iD3penA2 = i12;
            jArr = jArr3;
        }
        long[] jArr4 = jArr;
        if (j10 != -1 && j10 != j13) {
            StringBuilder sb2 = new StringBuilder(67);
            sb2.append("VBRI data size mismatch: ");
            sb2.append(j10);
            sb2.append(", ");
            sb2.append(j13);
            O5Z56VT6.rjljd6i("VbriSeeker", sb2.toString());
        }
        return new GU39Hcg(jArr4, jArr2, jNZaGFW, j13);
    }

    @Override // j5fm6f.W7Cnq5
    public long dUI84() {
        return this.zDWsfFRp;
    }

    @Override // l1vhbl.XR9Xco
    public XR9Xco.MY3jR eLbhX59K(long j10) {
        int iRjljd6i = YcaGN.rjljd6i(this.eszJ2B0a, j10, true, true);
        H8UuVVi h8UuVVi = new H8UuVVi(this.eszJ2B0a[iRjljd6i], this.aXYSYCVY[iRjljd6i]);
        if (h8UuVVi.eszJ2B0a >= j10 || iRjljd6i == this.eszJ2B0a.length - 1) {
            return new XR9Xco.MY3jR(h8UuVVi);
        }
        int i10 = iRjljd6i + 1;
        return new XR9Xco.MY3jR(h8UuVVi, new H8UuVVi(this.eszJ2B0a[i10], this.aXYSYCVY[i10]));
    }

    @Override // j5fm6f.W7Cnq5
    public long oZ7qYn(long j10) {
        return this.eszJ2B0a[YcaGN.rjljd6i(this.aXYSYCVY, j10, true, true)];
    }

    @Override // l1vhbl.XR9Xco
    public long rjljd6i() {
        return this.eLbhX59K;
    }

    @Override // l1vhbl.XR9Xco
    public boolean zDWsfFRp() {
        return true;
    }
}
