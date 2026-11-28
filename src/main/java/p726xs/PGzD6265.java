package p726xs;

import Cs.RFQ3AA8;
import Cs.SFMiYa;
import Cs.W7Cnq5;
import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public abstract class PGzD6265 {
    public static final int[] eszJ2B0a = {1, 0, 0, -1, -1, -1, -1};
    public static final int[] aXYSYCVY = {1, 0, 0, -2, -1, -1, 0, 2, 0, 0, -2, -1, -1, -1};
    public static final int[] eLbhX59K = {-1, -1, -1, 1, 0, 0, -1, -3, -1, -1, 1};

    public static void aXYSYCVY(int[] iArr, int[] iArr2) {
        if (SFMiYa.sMxPLer(7, iArr, iArr2) != 0 || (iArr2[6] == -1 && W7Cnq5.uYRSwDm(iArr2, eszJ2B0a))) {
            eLbhX59K(iArr2);
        }
    }

    public static void dUI84(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrOZ7qYn = W7Cnq5.oZ7qYn();
        W7Cnq5.jAM6dcNA(iArr, iArr2, iArrOZ7qYn);
        q1ORKN(iArrOZ7qYn, iArr3);
    }

    public static void eLbhX59K(int[] iArr) {
        long j10 = (((long) iArr[0]) & 4294967295L) - 1;
        iArr[0] = (int) j10;
        long j11 = j10 >> 32;
        if (j11 != 0) {
            long j12 = j11 + (((long) iArr[1]) & 4294967295L);
            iArr[1] = (int) j12;
            long j13 = (j12 >> 32) + (((long) iArr[2]) & 4294967295L);
            iArr[2] = (int) j13;
            j11 = j13 >> 32;
        }
        long j14 = j11 + (4294967295L & ((long) iArr[3])) + 1;
        iArr[3] = (int) j14;
        if ((j14 >> 32) != 0) {
            SFMiYa.c1pvtY(7, iArr, 4);
        }
    }

    public static void eszJ2B0a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (W7Cnq5.eszJ2B0a(iArr, iArr2, iArr3) != 0 || (iArr3[6] == -1 && W7Cnq5.uYRSwDm(iArr3, eszJ2B0a))) {
            eLbhX59K(iArr3);
        }
    }

    public static void ivfTYNl(int[] iArr, int[] iArr2) {
        RFQ3AA8.aXYSYCVY(eszJ2B0a, iArr, iArr2);
    }

    public static void jAM6dcNA(int[] iArr, int[] iArr2) {
        if (SFMiYa.sgXstV(7, iArr, 0, iArr2) != 0 || (iArr2[6] == -1 && W7Cnq5.uYRSwDm(iArr2, eszJ2B0a))) {
            eLbhX59K(iArr2);
        }
    }

    public static void mTWLV(int[] iArr) {
        long j10 = (((long) iArr[0]) & 4294967295L) + 1;
        iArr[0] = (int) j10;
        long j11 = j10 >> 32;
        if (j11 != 0) {
            long j12 = j11 + (((long) iArr[1]) & 4294967295L);
            iArr[1] = (int) j12;
            long j13 = (j12 >> 32) + (((long) iArr[2]) & 4294967295L);
            iArr[2] = (int) j13;
            j11 = j13 >> 32;
        }
        long j14 = j11 + ((4294967295L & ((long) iArr[3])) - 1);
        iArr[3] = (int) j14;
        if ((j14 >> 32) != 0) {
            SFMiYa.yxejkub(7, iArr, 4);
        }
    }

    public static void oZ7qYn(int[] iArr, int[] iArr2, int[] iArr3) {
        if (W7Cnq5.bsO5Vo(iArr, iArr2, iArr3) != 0 || (iArr3[13] == -1 && SFMiYa.n84TFkA9(14, iArr3, aXYSYCVY))) {
            int[] iArr4 = eLbhX59K;
            if (SFMiYa.ivfTYNl(iArr4.length, iArr4, iArr3) != 0) {
                SFMiYa.c1pvtY(14, iArr3, iArr4.length);
            }
        }
    }

    public static int osx7Pl0E(int[] iArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 7; i11++) {
            i10 |= iArr[i11];
        }
        return (((i10 >>> 1) | (i10 & 1)) - 1) >> 31;
    }

    public static void q1ORKN(int[] iArr, int[] iArr2) {
        long j10 = ((long) iArr[10]) & 4294967295L;
        long j11 = ((long) iArr[11]) & 4294967295L;
        long j12 = ((long) iArr[12]) & 4294967295L;
        long j13 = ((long) iArr[13]) & 4294967295L;
        long j14 = ((((long) iArr[7]) & 4294967295L) + j11) - 1;
        long j15 = (((long) iArr[8]) & 4294967295L) + j12;
        long j16 = (((long) iArr[9]) & 4294967295L) + j13;
        long j17 = (((long) iArr[0]) & 4294967295L) - j14;
        long j18 = j17 & 4294967295L;
        long j19 = (j17 >> 32) + ((((long) iArr[1]) & 4294967295L) - j15);
        int i10 = (int) j19;
        iArr2[1] = i10;
        long j20 = (j19 >> 32) + ((((long) iArr[2]) & 4294967295L) - j16);
        int i11 = (int) j20;
        iArr2[2] = i11;
        long j21 = (j20 >> 32) + (((((long) iArr[3]) & 4294967295L) + j14) - j10);
        long j22 = j21 & 4294967295L;
        long j23 = (j21 >> 32) + (((((long) iArr[4]) & 4294967295L) + j15) - j11);
        iArr2[4] = (int) j23;
        long j24 = (j23 >> 32) + (((((long) iArr[5]) & 4294967295L) + j16) - j12);
        iArr2[5] = (int) j24;
        long j25 = (j24 >> 32) + (((((long) iArr[6]) & 4294967295L) + j10) - j13);
        iArr2[6] = (int) j25;
        long j26 = (j25 >> 32) + 1;
        long j27 = j22 + j26;
        long j28 = j18 - j26;
        iArr2[0] = (int) j28;
        long j29 = j28 >> 32;
        if (j29 != 0) {
            long j30 = j29 + (((long) i10) & 4294967295L);
            iArr2[1] = (int) j30;
            long j31 = (j30 >> 32) + (((long) i11) & 4294967295L);
            iArr2[2] = (int) j31;
            j27 += j31 >> 32;
        }
        iArr2[3] = (int) j27;
        if (((j27 >> 32) == 0 || SFMiYa.c1pvtY(7, iArr2, 4) == 0) && !(iArr2[6] == -1 && W7Cnq5.uYRSwDm(iArr2, eszJ2B0a))) {
            return;
        }
        eLbhX59K(iArr2);
    }

    public static void qLLw0g(SecureRandom secureRandom, int[] iArr) {
        do {
            zPJpxWz(secureRandom, iArr);
        } while (osx7Pl0E(iArr) != 0);
    }

    public static void rJCQt16(int[] iArr, int[] iArr2, int[] iArr3) {
        if (W7Cnq5.mK94T(iArr, iArr2, iArr3) != 0) {
            mTWLV(iArr3);
        }
    }

    public static void rjljd6i(int[] iArr, int[] iArr2) {
        if (osx7Pl0E(iArr) == 0) {
            W7Cnq5.mK94T(eszJ2B0a, iArr, iArr2);
        } else {
            int[] iArr3 = eszJ2B0a;
            W7Cnq5.mK94T(iArr3, iArr3, iArr2);
        }
    }

    public static void uTIfLNK0(int i10, int[] iArr) {
        long j10;
        if (i10 != 0) {
            long j11 = ((long) i10) & 4294967295L;
            long j12 = (((long) iArr[0]) & 4294967295L) - j11;
            iArr[0] = (int) j12;
            long j13 = j12 >> 32;
            if (j13 != 0) {
                long j14 = j13 + (((long) iArr[1]) & 4294967295L);
                iArr[1] = (int) j14;
                long j15 = (j14 >> 32) + (((long) iArr[2]) & 4294967295L);
                iArr[2] = (int) j15;
                j13 = j15 >> 32;
            }
            long j16 = j13 + (4294967295L & ((long) iArr[3])) + j11;
            iArr[3] = (int) j16;
            j10 = j16 >> 32;
        } else {
            j10 = 0;
        }
        if ((j10 == 0 || SFMiYa.c1pvtY(7, iArr, 4) == 0) && !(iArr[6] == -1 && W7Cnq5.uYRSwDm(iArr, eszJ2B0a))) {
            return;
        }
        eLbhX59K(iArr);
    }

    public static void uYRSwDm(int[] iArr, int[] iArr2) {
        int[] iArrOZ7qYn = W7Cnq5.oZ7qYn();
        W7Cnq5.c1pvtY(iArr, iArrOZ7qYn);
        q1ORKN(iArrOZ7qYn, iArr2);
    }

    public static void yxejkub(int[] iArr, int i10, int[] iArr2) {
        int[] iArrOZ7qYn = W7Cnq5.oZ7qYn();
        W7Cnq5.c1pvtY(iArr, iArrOZ7qYn);
        while (true) {
            q1ORKN(iArrOZ7qYn, iArr2);
            i10--;
            if (i10 <= 0) {
                return;
            } else {
                W7Cnq5.c1pvtY(iArr2, iArrOZ7qYn);
            }
        }
    }

    public static int[] zDWsfFRp(BigInteger bigInteger) {
        int[] iArrQLLw0g = W7Cnq5.qLLw0g(bigInteger);
        if (iArrQLLw0g[6] == -1) {
            int[] iArr = eszJ2B0a;
            if (W7Cnq5.uYRSwDm(iArrQLLw0g, iArr)) {
                W7Cnq5.eTQUrp(iArr, iArrQLLw0g);
            }
        }
        return iArrQLLw0g;
    }

    public static void zPJpxWz(SecureRandom secureRandom, int[] iArr) {
        byte[] bArr = new byte[28];
        do {
            secureRandom.nextBytes(bArr);
            wt.SFMiYa.yxejkub(bArr, 0, iArr, 0, 7);
        } while (SFMiYa.nyeBEo(7, iArr, eszJ2B0a) == 0);
    }
}
