package p726xs;

import Cs.N1vNRFSd;
import Cs.RFQ3AA8;
import Cs.SFMiYa;
import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Bv3FS {
    public static final int[] eszJ2B0a = {-21389, -2, -1, -1, -1};
    public static final int[] aXYSYCVY = {457489321, 42778, 1, 0, 0, -42778, -3, -1, -1, -1};
    public static final int[] eLbhX59K = {-457489321, -42779, -2, -1, -1, 42777, 2};

    public static void aXYSYCVY(int[] iArr, int[] iArr2) {
        if (SFMiYa.sMxPLer(5, iArr, iArr2) != 0 || (iArr2[4] == -1 && N1vNRFSd.rjljd6i(iArr2, eszJ2B0a))) {
            SFMiYa.aXYSYCVY(5, 21389, iArr2);
        }
    }

    public static void dUI84(int[] iArr, int[] iArr2, int[] iArr3) {
        if (N1vNRFSd.mTWLV(iArr, iArr2, iArr3) != 0 || (iArr3[9] == -1 && SFMiYa.n84TFkA9(10, iArr3, aXYSYCVY))) {
            int[] iArr4 = eLbhX59K;
            if (SFMiYa.ivfTYNl(iArr4.length, iArr4, iArr3) != 0) {
                SFMiYa.c1pvtY(10, iArr3, iArr4.length);
            }
        }
    }

    public static int[] eLbhX59K(BigInteger bigInteger) {
        int[] iArrDUI84 = N1vNRFSd.dUI84(bigInteger);
        if (iArrDUI84[4] == -1) {
            int[] iArr = eszJ2B0a;
            if (N1vNRFSd.rjljd6i(iArrDUI84, iArr)) {
                N1vNRFSd.oyaOvpOs(iArr, iArrDUI84);
            }
        }
        return iArrDUI84;
    }

    public static void eszJ2B0a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (N1vNRFSd.eszJ2B0a(iArr, iArr2, iArr3) != 0 || (iArr3[4] == -1 && N1vNRFSd.rjljd6i(iArr3, eszJ2B0a))) {
            SFMiYa.aXYSYCVY(5, 21389, iArr3);
        }
    }

    public static int ivfTYNl(int[] iArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 5; i11++) {
            i10 |= iArr[i11];
        }
        return (((i10 >>> 1) | (i10 & 1)) - 1) >> 31;
    }

    public static void mTWLV(int[] iArr, int[] iArr2) {
        if (SFMiYa.sgXstV(5, iArr, 0, iArr2) != 0 || (iArr2[4] == -1 && N1vNRFSd.rjljd6i(iArr2, eszJ2B0a))) {
            SFMiYa.aXYSYCVY(5, 21389, iArr2);
        }
    }

    public static void oZ7qYn(int[] iArr, int[] iArr2) {
        if (ivfTYNl(iArr) == 0) {
            N1vNRFSd.rtsRj(eszJ2B0a, iArr, iArr2);
        } else {
            int[] iArr3 = eszJ2B0a;
            N1vNRFSd.rtsRj(iArr3, iArr3, iArr2);
        }
    }

    public static void osx7Pl0E(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrIvfTYNl = N1vNRFSd.ivfTYNl();
        N1vNRFSd.q1ORKN(iArr, iArr2, iArrIvfTYNl);
        qLLw0g(iArrIvfTYNl, iArr3);
    }

    public static void q1ORKN(int i10, int[] iArr) {
        if ((i10 == 0 || N1vNRFSd.yxejkub(21389, i10, iArr, 0) == 0) && !(iArr[4] == -1 && N1vNRFSd.rjljd6i(iArr, eszJ2B0a))) {
            return;
        }
        SFMiYa.aXYSYCVY(5, 21389, iArr);
    }

    public static void qLLw0g(int[] iArr, int[] iArr2) {
        if (N1vNRFSd.uYRSwDm(21389, N1vNRFSd.uTIfLNK0(21389, iArr, 5, iArr, 0, iArr2, 0), iArr2, 0) != 0 || (iArr2[4] == -1 && N1vNRFSd.rjljd6i(iArr2, eszJ2B0a))) {
            SFMiYa.aXYSYCVY(5, 21389, iArr2);
        }
    }

    public static void rjljd6i(SecureRandom secureRandom, int[] iArr) {
        byte[] bArr = new byte[20];
        do {
            secureRandom.nextBytes(bArr);
            wt.SFMiYa.yxejkub(bArr, 0, iArr, 0, 5);
        } while (SFMiYa.nyeBEo(5, iArr, eszJ2B0a) == 0);
    }

    public static void uTIfLNK0(int[] iArr, int[] iArr2) {
        int[] iArrIvfTYNl = N1vNRFSd.ivfTYNl();
        N1vNRFSd.jAM6dcNA(iArr, iArrIvfTYNl);
        qLLw0g(iArrIvfTYNl, iArr2);
    }

    public static void uYRSwDm(int[] iArr, int i10, int[] iArr2) {
        int[] iArrIvfTYNl = N1vNRFSd.ivfTYNl();
        N1vNRFSd.jAM6dcNA(iArr, iArrIvfTYNl);
        while (true) {
            qLLw0g(iArrIvfTYNl, iArr2);
            i10--;
            if (i10 <= 0) {
                return;
            } else {
                N1vNRFSd.jAM6dcNA(iArr2, iArrIvfTYNl);
            }
        }
    }

    public static void yxejkub(int[] iArr, int[] iArr2, int[] iArr3) {
        if (N1vNRFSd.rtsRj(iArr, iArr2, iArr3) != 0) {
            SFMiYa.hOK23P5(5, 21389, iArr3);
        }
    }

    public static void zDWsfFRp(int[] iArr, int[] iArr2) {
        RFQ3AA8.aXYSYCVY(eszJ2B0a, iArr, iArr2);
    }

    public static void zPJpxWz(SecureRandom secureRandom, int[] iArr) {
        do {
            rjljd6i(secureRandom, iArr);
        } while (ivfTYNl(iArr) != 0);
    }
}
