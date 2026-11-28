package p726xs;

import Cs.GU39Hcg;
import Cs.RFQ3AA8;
import Cs.SFMiYa;
import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ZKBAd {
    public static final int[] eszJ2B0a = {-977, -2, -1, -1, -1, -1, -1, -1};
    public static final int[] aXYSYCVY = {954529, 1954, 1, 0, 0, 0, 0, 0, -1954, -3, -1, -1, -1, -1, -1, -1};
    public static final int[] eLbhX59K = {-954529, -1955, -2, -1, -1, -1, -1, -1, 1953, 2};

    public static void aXYSYCVY(int[] iArr, int[] iArr2) {
        if (SFMiYa.sMxPLer(8, iArr, iArr2) != 0 || (iArr2[7] == -1 && GU39Hcg.rtsRj(iArr2, eszJ2B0a))) {
            SFMiYa.aXYSYCVY(8, 977, iArr2);
        }
    }

    public static void dUI84(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        GU39Hcg.eImdmIyv(iArr, iArr2, iArr4);
        q1ORKN(iArr4, iArr3);
    }

    public static int[] eLbhX59K(BigInteger bigInteger) {
        int[] iArrMTWLV = GU39Hcg.mTWLV(bigInteger);
        if (iArrMTWLV[7] == -1) {
            int[] iArr = eszJ2B0a;
            if (GU39Hcg.rtsRj(iArrMTWLV, iArr)) {
                GU39Hcg.f4bPf(iArr, iArrMTWLV);
            }
        }
        return iArrMTWLV;
    }

    public static void eszJ2B0a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (GU39Hcg.eszJ2B0a(iArr, iArr2, iArr3) != 0 || (iArr3[7] == -1 && GU39Hcg.rtsRj(iArr3, eszJ2B0a))) {
            SFMiYa.aXYSYCVY(8, 977, iArr3);
        }
    }

    public static int ivfTYNl(int[] iArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 8; i11++) {
            i10 |= iArr[i11];
        }
        return (((i10 >>> 1) | (i10 & 1)) - 1) >> 31;
    }

    public static void jAM6dcNA(int[] iArr, int[] iArr2) {
        if (SFMiYa.sgXstV(8, iArr, 0, iArr2) != 0 || (iArr2[7] == -1 && GU39Hcg.rtsRj(iArr2, eszJ2B0a))) {
            SFMiYa.aXYSYCVY(8, 977, iArr2);
        }
    }

    public static void mTWLV(int[] iArr, int i10, int[] iArr2, int[] iArr3) {
        GU39Hcg.z3luKc(iArr, iArr3);
        while (true) {
            q1ORKN(iArr3, iArr2);
            i10--;
            if (i10 <= 0) {
                return;
            } else {
                GU39Hcg.z3luKc(iArr2, iArr3);
            }
        }
    }

    public static void oZ7qYn(int[] iArr, int[] iArr2, int[] iArr3) {
        if (GU39Hcg.jdF33N(iArr, iArr2, iArr3) != 0 || (iArr3[15] == -1 && SFMiYa.n84TFkA9(16, iArr3, aXYSYCVY))) {
            int[] iArr4 = eLbhX59K;
            if (SFMiYa.ivfTYNl(iArr4.length, iArr4, iArr3) != 0) {
                SFMiYa.c1pvtY(16, iArr3, iArr4.length);
            }
        }
    }

    public static void osx7Pl0E(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrQLLw0g = GU39Hcg.qLLw0g();
        GU39Hcg.eImdmIyv(iArr, iArr2, iArrQLLw0g);
        q1ORKN(iArrQLLw0g, iArr3);
    }

    public static void q1ORKN(int[] iArr, int[] iArr2) {
        if (GU39Hcg.nyeBEo(977, GU39Hcg.eTQUrp(977, iArr, 8, iArr, 0, iArr2, 0), iArr2, 0) != 0 || (iArr2[7] == -1 && GU39Hcg.rtsRj(iArr2, eszJ2B0a))) {
            SFMiYa.aXYSYCVY(8, 977, iArr2);
        }
    }

    public static void qLLw0g(SecureRandom secureRandom, int[] iArr) {
        do {
            zPJpxWz(secureRandom, iArr);
        } while (ivfTYNl(iArr) != 0);
    }

    public static void rJCQt16(int[] iArr, int[] iArr2, int[] iArr3) {
        if (GU39Hcg.ceTXybVl(iArr, iArr2, iArr3) != 0) {
            SFMiYa.hOK23P5(8, 977, iArr3);
        }
    }

    public static void rjljd6i(int[] iArr, int[] iArr2) {
        if (ivfTYNl(iArr) == 0) {
            GU39Hcg.ceTXybVl(eszJ2B0a, iArr, iArr2);
        } else {
            int[] iArr3 = eszJ2B0a;
            GU39Hcg.ceTXybVl(iArr3, iArr3, iArr2);
        }
    }

    public static void uTIfLNK0(int i10, int[] iArr) {
        if ((i10 == 0 || GU39Hcg.wtGiK9b(977, i10, iArr, 0) == 0) && !(iArr[7] == -1 && GU39Hcg.rtsRj(iArr, eszJ2B0a))) {
            return;
        }
        SFMiYa.aXYSYCVY(8, 977, iArr);
    }

    public static void uYRSwDm(int[] iArr, int[] iArr2) {
        int[] iArrQLLw0g = GU39Hcg.qLLw0g();
        GU39Hcg.z3luKc(iArr, iArrQLLw0g);
        q1ORKN(iArrQLLw0g, iArr2);
    }

    public static void yxejkub(int[] iArr, int[] iArr2, int[] iArr3) {
        GU39Hcg.z3luKc(iArr, iArr3);
        q1ORKN(iArr3, iArr2);
    }

    public static void zDWsfFRp(int[] iArr, int[] iArr2) {
        RFQ3AA8.aXYSYCVY(eszJ2B0a, iArr, iArr2);
    }

    public static void zPJpxWz(SecureRandom secureRandom, int[] iArr) {
        byte[] bArr = new byte[32];
        do {
            secureRandom.nextBytes(bArr);
            wt.SFMiYa.yxejkub(bArr, 0, iArr, 0, 8);
        } while (SFMiYa.nyeBEo(8, iArr, eszJ2B0a) == 0);
    }
}
