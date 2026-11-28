package l1vhbl;

import t3jmd7k.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AAnYcst {
    public static void aXYSYCVY(long j10, ZKBAd zKBAd, LksRT6[] lksRT6Arr) {
        long j11;
        int iJdF33N = zKBAd.jdF33N();
        if ((iJdF33N & 64) != 0) {
            zKBAd.sVizei(1);
            int i10 = (iJdF33N & 31) * 3;
            int iIvfTYNl = zKBAd.ivfTYNl();
            int length = lksRT6Arr.length;
            int i11 = 0;
            while (i11 < length) {
                LksRT6 lksRT6 = lksRT6Arr[i11];
                zKBAd.fIz14cTt(iIvfTYNl);
                lksRT6.eLbhX59K(zKBAd, i10);
                if (j10 != -9223372036854775807L) {
                    j11 = j10;
                    lksRT6.osx7Pl0E(j11, 1, i10, 0, null);
                } else {
                    j11 = j10;
                }
                i11++;
                j10 = j11;
            }
        }
    }

    public static int eLbhX59K(ZKBAd zKBAd) {
        int i10 = 0;
        while (zKBAd.eszJ2B0a() != 0) {
            int iJdF33N = zKBAd.jdF33N();
            i10 += iJdF33N;
            if (iJdF33N != 255) {
                return i10;
            }
        }
        return -1;
    }

    public static void eszJ2B0a(long j10, ZKBAd zKBAd, LksRT6[] lksRT6Arr) {
        while (true) {
            if (zKBAd.eszJ2B0a() <= 1) {
                return;
            }
            int iELbhX59K = eLbhX59K(zKBAd);
            int iELbhX59K2 = eLbhX59K(zKBAd);
            int iIvfTYNl = zKBAd.ivfTYNl() + iELbhX59K2;
            if (iELbhX59K2 == -1 || iELbhX59K2 > zKBAd.eszJ2B0a()) {
                t3jmd7k.O5Z56VT6.rjljd6i("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                iIvfTYNl = zKBAd.osx7Pl0E();
            } else if (iELbhX59K == 4 && iELbhX59K2 >= 8) {
                int iJdF33N = zKBAd.jdF33N();
                int iD3penA = zKBAd.d3penA();
                int iUYRSwDm = iD3penA == 49 ? zKBAd.uYRSwDm() : 0;
                int iJdF33N2 = zKBAd.jdF33N();
                if (iD3penA == 47) {
                    zKBAd.sVizei(1);
                }
                boolean z10 = iJdF33N == 181 && (iD3penA == 49 || iD3penA == 47) && iJdF33N2 == 3;
                if (iD3penA == 49) {
                    z10 &= iUYRSwDm == 1195456820;
                }
                if (z10) {
                    aXYSYCVY(j10, zKBAd, lksRT6Arr);
                }
            }
            zKBAd.fIz14cTt(iIvfTYNl);
        }
    }
}
