package p726xs;

import Cs.RFQ3AA8;
import Cs.SFMiYa;
import Cs.XbU7b;
import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AXWzg4r {
    public static final int[] eszJ2B0a = {-1, -1, -2, -1, -1, -1};
    public static final int[] aXYSYCVY = {1, 0, 2, 0, 1, 0, -2, -1, -3, -1, -1, -1};
    public static final int[] eLbhX59K = {-1, -1, -3, -1, -2, -1, 1, 0, 2};

    public static void aXYSYCVY(int[] iArr, int[] iArr2) {
        if (SFMiYa.sMxPLer(6, iArr, iArr2) != 0 || (iArr2[5] == -1 && XbU7b.jAM6dcNA(iArr2, eszJ2B0a))) {
            eLbhX59K(iArr2);
        }
    }

    public static void dUI84(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrZPJpxWz = XbU7b.zPJpxWz();
        XbU7b.c1pvtY(iArr, iArr2, iArrZPJpxWz);
        q1ORKN(iArrZPJpxWz, iArr3);
    }

    public static void eLbhX59K(int[] iArr) {
        long j10 = (((long) iArr[0]) & 4294967295L) + 1;
        iArr[0] = (int) j10;
        long j11 = j10 >> 32;
        if (j11 != 0) {
            long j12 = j11 + (((long) iArr[1]) & 4294967295L);
            iArr[1] = (int) j12;
            j11 = j12 >> 32;
        }
        long j13 = j11 + (4294967295L & ((long) iArr[2])) + 1;
        iArr[2] = (int) j13;
        if ((j13 >> 32) != 0) {
            SFMiYa.c1pvtY(6, iArr, 3);
        }
    }

    public static void eszJ2B0a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (XbU7b.eszJ2B0a(iArr, iArr2, iArr3) != 0 || (iArr3[5] == -1 && XbU7b.jAM6dcNA(iArr3, eszJ2B0a))) {
            eLbhX59K(iArr3);
        }
    }

    public static void ivfTYNl(int[] iArr, int[] iArr2) {
        RFQ3AA8.aXYSYCVY(eszJ2B0a, iArr, iArr2);
    }

    public static void jAM6dcNA(int[] iArr, int[] iArr2) {
        if (SFMiYa.sgXstV(6, iArr, 0, iArr2) != 0 || (iArr2[5] == -1 && XbU7b.jAM6dcNA(iArr2, eszJ2B0a))) {
            eLbhX59K(iArr2);
        }
    }

    public static void mTWLV(int[] iArr) {
        long j10 = (((long) iArr[0]) & 4294967295L) - 1;
        iArr[0] = (int) j10;
        long j11 = j10 >> 32;
        if (j11 != 0) {
            long j12 = j11 + (((long) iArr[1]) & 4294967295L);
            iArr[1] = (int) j12;
            j11 = j12 >> 32;
        }
        long j13 = j11 + ((4294967295L & ((long) iArr[2])) - 1);
        iArr[2] = (int) j13;
        if ((j13 >> 32) != 0) {
            SFMiYa.yxejkub(6, iArr, 3);
        }
    }

    public static void oZ7qYn(int[] iArr, int[] iArr2, int[] iArr3) {
        if (XbU7b.nyeBEo(iArr, iArr2, iArr3) != 0 || (iArr3[11] == -1 && SFMiYa.n84TFkA9(12, iArr3, aXYSYCVY))) {
            int[] iArr4 = eLbhX59K;
            if (SFMiYa.ivfTYNl(iArr4.length, iArr4, iArr3) != 0) {
                SFMiYa.c1pvtY(12, iArr3, iArr4.length);
            }
        }
    }

    public static int osx7Pl0E(int[] iArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 6; i11++) {
            i10 |= iArr[i11];
        }
        return (((i10 >>> 1) | (i10 & 1)) - 1) >> 31;
    }

    public static void q1ORKN(int[] iArr, int[] iArr2) {
        long j10 = ((long) iArr[6]) & 4294967295L;
        long j11 = ((long) iArr[7]) & 4294967295L;
        long j12 = ((long) iArr[8]) & 4294967295L;
        long j13 = ((long) iArr[9]) & 4294967295L;
        long j14 = (((long) iArr[10]) & 4294967295L) + j10;
        long j15 = (((long) iArr[11]) & 4294967295L) + j11;
        long j16 = (((long) iArr[0]) & 4294967295L) + j14;
        int i10 = (int) j16;
        long j17 = (j16 >> 32) + (((long) iArr[1]) & 4294967295L) + j15;
        int i11 = (int) j17;
        iArr2[1] = i11;
        long j18 = j14 + j12;
        long j19 = j15 + j13;
        long j20 = (j17 >> 32) + (((long) iArr[2]) & 4294967295L) + j18;
        long j21 = j20 & 4294967295L;
        long j22 = (j20 >> 32) + (((long) iArr[3]) & 4294967295L) + j19;
        iArr2[3] = (int) j22;
        long j23 = (j22 >> 32) + (((long) iArr[4]) & 4294967295L) + (j18 - j10);
        iArr2[4] = (int) j23;
        long j24 = (j23 >> 32) + (((long) iArr[5]) & 4294967295L) + (j19 - j11);
        iArr2[5] = (int) j24;
        long j25 = j24 >> 32;
        long j26 = j21 + j25;
        long j27 = j25 + (((long) i10) & 4294967295L);
        iArr2[0] = (int) j27;
        long j28 = j27 >> 32;
        if (j28 != 0) {
            long j29 = j28 + (((long) i11) & 4294967295L);
            iArr2[1] = (int) j29;
            j26 += j29 >> 32;
        }
        iArr2[2] = (int) j26;
        if (((j26 >> 32) == 0 || SFMiYa.c1pvtY(6, iArr2, 3) == 0) && !(iArr2[5] == -1 && XbU7b.jAM6dcNA(iArr2, eszJ2B0a))) {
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
        if (XbU7b.fk0tr(iArr, iArr2, iArr3) != 0) {
            mTWLV(iArr3);
        }
    }

    public static void rjljd6i(int[] iArr, int[] iArr2) {
        if (osx7Pl0E(iArr) == 0) {
            XbU7b.fk0tr(eszJ2B0a, iArr, iArr2);
        } else {
            int[] iArr3 = eszJ2B0a;
            XbU7b.fk0tr(iArr3, iArr3, iArr2);
        }
    }

    public static void uTIfLNK0(int i10, int[] iArr) {
        long j10;
        if (i10 != 0) {
            long j11 = ((long) i10) & 4294967295L;
            long j12 = (((long) iArr[0]) & 4294967295L) + j11;
            iArr[0] = (int) j12;
            long j13 = j12 >> 32;
            if (j13 != 0) {
                long j14 = j13 + (((long) iArr[1]) & 4294967295L);
                iArr[1] = (int) j14;
                j13 = j14 >> 32;
            }
            long j15 = j13 + (4294967295L & ((long) iArr[2])) + j11;
            iArr[2] = (int) j15;
            j10 = j15 >> 32;
        } else {
            j10 = 0;
        }
        if ((j10 == 0 || SFMiYa.c1pvtY(6, iArr, 3) == 0) && !(iArr[5] == -1 && XbU7b.jAM6dcNA(iArr, eszJ2B0a))) {
            return;
        }
        eLbhX59K(iArr);
    }

    public static void uYRSwDm(int[] iArr, int[] iArr2) {
        int[] iArrZPJpxWz = XbU7b.zPJpxWz();
        XbU7b.jdF33N(iArr, iArrZPJpxWz);
        q1ORKN(iArrZPJpxWz, iArr2);
    }

    public static void yxejkub(int[] iArr, int i10, int[] iArr2) {
        int[] iArrZPJpxWz = XbU7b.zPJpxWz();
        XbU7b.jdF33N(iArr, iArrZPJpxWz);
        while (true) {
            q1ORKN(iArrZPJpxWz, iArr2);
            i10--;
            if (i10 <= 0) {
                return;
            } else {
                XbU7b.jdF33N(iArr2, iArrZPJpxWz);
            }
        }
    }

    public static int[] zDWsfFRp(BigInteger bigInteger) {
        int[] iArrYxejkub = XbU7b.yxejkub(bigInteger);
        if (iArrYxejkub[5] == -1) {
            int[] iArr = eszJ2B0a;
            if (XbU7b.jAM6dcNA(iArrYxejkub, iArr)) {
                XbU7b.z3luKc(iArr, iArrYxejkub);
            }
        }
        return iArrYxejkub;
    }

    public static void zPJpxWz(SecureRandom secureRandom, int[] iArr) {
        byte[] bArr = new byte[24];
        do {
            secureRandom.nextBytes(bArr);
            wt.SFMiYa.yxejkub(bArr, 0, iArr, 0, 6);
        } while (SFMiYa.nyeBEo(6, iArr, eszJ2B0a) == 0);
    }
}
