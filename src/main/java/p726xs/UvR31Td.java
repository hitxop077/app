package p726xs;

import Cs.JQAVH;
import Cs.RFQ3AA8;
import Cs.SFMiYa;
import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public abstract class UvR31Td {
    public static final int[] eszJ2B0a = {-1, 0, 0, -1, -2, -1, -1, -1, -1, -1, -1, -1};
    public static final int[] aXYSYCVY = {1, -2, 0, 2, 0, -2, 0, 2, 1, 0, 0, 0, -2, 1, 0, -2, -3, -1, -1, -1, -1, -1, -1, -1};
    public static final int[] eLbhX59K = {-1, 1, -1, -3, -1, 1, -1, -3, -2, -1, -1, -1, 1, -2, -1, 1, 2};

    public static void aXYSYCVY(int[] iArr, int[] iArr2, int[] iArr3) {
        if (SFMiYa.eszJ2B0a(24, iArr, iArr2, iArr3) != 0 || (iArr3[23] == -1 && SFMiYa.n84TFkA9(24, iArr3, aXYSYCVY))) {
            int[] iArr4 = eLbhX59K;
            if (SFMiYa.ivfTYNl(iArr4.length, iArr4, iArr3) != 0) {
                SFMiYa.c1pvtY(24, iArr3, iArr4.length);
            }
        }
    }

    public static int dUI84(int[] iArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 12; i11++) {
            i10 |= iArr[i11];
        }
        return (((i10 >>> 1) | (i10 & 1)) - 1) >> 31;
    }

    public static void eLbhX59K(int[] iArr, int[] iArr2) {
        if (SFMiYa.sMxPLer(12, iArr, iArr2) != 0 || (iArr2[11] == -1 && SFMiYa.n84TFkA9(12, iArr2, eszJ2B0a))) {
            zDWsfFRp(iArr2);
        }
    }

    public static void eszJ2B0a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (SFMiYa.eszJ2B0a(12, iArr, iArr2, iArr3) != 0 || (iArr3[11] == -1 && SFMiYa.n84TFkA9(12, iArr3, eszJ2B0a))) {
            zDWsfFRp(iArr3);
        }
    }

    public static int[] ivfTYNl(BigInteger bigInteger) {
        int[] iArrRJCQt16 = SFMiYa.rJCQt16(384, bigInteger);
        if (iArrRJCQt16[11] == -1) {
            int[] iArr = eszJ2B0a;
            if (SFMiYa.n84TFkA9(12, iArrRJCQt16, iArr)) {
                SFMiYa.gOqrBax(12, iArr, iArrRJCQt16);
            }
        }
        return iArrRJCQt16;
    }

    public static void jAM6dcNA(int[] iArr) {
        long j10 = (((long) iArr[0]) & 4294967295L) - 1;
        iArr[0] = (int) j10;
        long j11 = (j10 >> 32) + (((long) iArr[1]) & 4294967295L) + 1;
        iArr[1] = (int) j11;
        long j12 = j11 >> 32;
        if (j12 != 0) {
            long j13 = j12 + (((long) iArr[2]) & 4294967295L);
            iArr[2] = (int) j13;
            j12 = j13 >> 32;
        }
        long j14 = j12 + ((((long) iArr[3]) & 4294967295L) - 1);
        iArr[3] = (int) j14;
        long j15 = (j14 >> 32) + ((4294967295L & ((long) iArr[4])) - 1);
        iArr[4] = (int) j15;
        if ((j15 >> 32) != 0) {
            SFMiYa.yxejkub(12, iArr, 5);
        }
    }

    public static void mTWLV(int[] iArr, int[] iArr2, int[] iArr3) {
        JQAVH.aXYSYCVY(iArr, iArr3);
        uTIfLNK0(iArr3, iArr2);
    }

    public static void oZ7qYn(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrQ1ORKN = SFMiYa.q1ORKN(24);
        JQAVH.eszJ2B0a(iArr, iArr2, iArrQ1ORKN);
        uTIfLNK0(iArrQ1ORKN, iArr3);
    }

    public static void osx7Pl0E(int[] iArr, int[] iArr2) {
        RFQ3AA8.aXYSYCVY(eszJ2B0a, iArr, iArr2);
    }

    public static void oyaOvpOs(int[] iArr, int[] iArr2) {
        if (SFMiYa.sgXstV(12, iArr, 0, iArr2) != 0 || (iArr2[11] == -1 && SFMiYa.n84TFkA9(12, iArr2, eszJ2B0a))) {
            zDWsfFRp(iArr2);
        }
    }

    public static void q1ORKN(SecureRandom secureRandom, int[] iArr) {
        do {
            qLLw0g(secureRandom, iArr);
        } while (dUI84(iArr) != 0);
    }

    public static void qLLw0g(SecureRandom secureRandom, int[] iArr) {
        byte[] bArr = new byte[48];
        do {
            secureRandom.nextBytes(bArr);
            wt.SFMiYa.yxejkub(bArr, 0, iArr, 0, 12);
        } while (SFMiYa.nyeBEo(12, iArr, eszJ2B0a) == 0);
    }

    public static void rJCQt16(int[] iArr, int i10, int[] iArr2, int[] iArr3) {
        JQAVH.aXYSYCVY(iArr, iArr3);
        while (true) {
            uTIfLNK0(iArr3, iArr2);
            i10--;
            if (i10 <= 0) {
                return;
            } else {
                JQAVH.aXYSYCVY(iArr2, iArr3);
            }
        }
    }

    public static void rjljd6i(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        JQAVH.eszJ2B0a(iArr, iArr2, iArr4);
        uTIfLNK0(iArr4, iArr3);
    }

    public static void rtsRj(int[] iArr, int[] iArr2, int[] iArr3) {
        if (SFMiYa.rrOpSI(12, iArr, iArr2, iArr3) != 0) {
            jAM6dcNA(iArr3);
        }
    }

    public static void uTIfLNK0(int[] iArr, int[] iArr2) {
        long j10 = ((long) iArr[16]) & 4294967295L;
        long j11 = ((long) iArr[17]) & 4294967295L;
        long j12 = ((long) iArr[18]) & 4294967295L;
        long j13 = ((long) iArr[19]) & 4294967295L;
        long j14 = ((long) iArr[20]) & 4294967295L;
        long j15 = ((long) iArr[21]) & 4294967295L;
        long j16 = ((long) iArr[22]) & 4294967295L;
        long j17 = ((long) iArr[23]) & 4294967295L;
        long j18 = ((((long) iArr[12]) & 4294967295L) + j14) - 1;
        long j19 = (((long) iArr[13]) & 4294967295L) + j16;
        long j20 = (((long) iArr[14]) & 4294967295L) + j16 + j17;
        long j21 = (((long) iArr[15]) & 4294967295L) + j17;
        long j22 = j11 + j15;
        long j23 = j15 - j17;
        long j24 = j16 - j17;
        long j25 = j18 + j23;
        long j26 = (((long) iArr[0]) & 4294967295L) + j25;
        iArr2[0] = (int) j26;
        long j27 = (j26 >> 32) + (((((long) iArr[1]) & 4294967295L) + j17) - j18) + j19;
        iArr2[1] = (int) j27;
        long j28 = (j27 >> 32) + (((((long) iArr[2]) & 4294967295L) - j15) - j19) + j20;
        iArr2[2] = (int) j28;
        long j29 = (j28 >> 32) + ((((long) iArr[3]) & 4294967295L) - j20) + j21 + j25;
        iArr2[3] = (int) j29;
        long j30 = (j29 >> 32) + (((((((long) iArr[4]) & 4294967295L) + j10) + j15) + j19) - j21) + j25;
        iArr2[4] = (int) j30;
        long j31 = (j30 >> 32) + ((((long) iArr[5]) & 4294967295L) - j10) + j19 + j20 + j22;
        iArr2[5] = (int) j31;
        long j32 = (j31 >> 32) + (((((long) iArr[6]) & 4294967295L) + j12) - j11) + j20 + j21;
        iArr2[6] = (int) j32;
        long j33 = (j32 >> 32) + ((((((long) iArr[7]) & 4294967295L) + j10) + j13) - j12) + j21;
        iArr2[7] = (int) j33;
        long j34 = (j33 >> 32) + (((((((long) iArr[8]) & 4294967295L) + j10) + j11) + j14) - j13);
        iArr2[8] = (int) j34;
        long j35 = (j34 >> 32) + (((((long) iArr[9]) & 4294967295L) + j12) - j14) + j22;
        iArr2[9] = (int) j35;
        long j36 = (j35 >> 32) + ((((((long) iArr[10]) & 4294967295L) + j12) + j13) - j23) + j24;
        iArr2[10] = (int) j36;
        long j37 = (j36 >> 32) + ((((((long) iArr[11]) & 4294967295L) + j13) + j14) - j24);
        iArr2[11] = (int) j37;
        uYRSwDm((int) ((j37 >> 32) + 1), iArr2);
    }

    public static void uYRSwDm(int i10, int[] iArr) {
        long j10;
        if (i10 != 0) {
            long j11 = ((long) i10) & 4294967295L;
            long j12 = (((long) iArr[0]) & 4294967295L) + j11;
            iArr[0] = (int) j12;
            long j13 = (j12 >> 32) + ((((long) iArr[1]) & 4294967295L) - j11);
            iArr[1] = (int) j13;
            long j14 = j13 >> 32;
            if (j14 != 0) {
                long j15 = j14 + (((long) iArr[2]) & 4294967295L);
                iArr[2] = (int) j15;
                j14 = j15 >> 32;
            }
            long j16 = j14 + (((long) iArr[3]) & 4294967295L) + j11;
            iArr[3] = (int) j16;
            long j17 = (j16 >> 32) + (4294967295L & ((long) iArr[4])) + j11;
            iArr[4] = (int) j17;
            j10 = j17 >> 32;
        } else {
            j10 = 0;
        }
        if ((j10 == 0 || SFMiYa.c1pvtY(12, iArr, 5) == 0) && !(iArr[11] == -1 && SFMiYa.n84TFkA9(12, iArr, eszJ2B0a))) {
            return;
        }
        zDWsfFRp(iArr);
    }

    public static void yxejkub(int[] iArr, int[] iArr2) {
        int[] iArrQ1ORKN = SFMiYa.q1ORKN(24);
        JQAVH.aXYSYCVY(iArr, iArrQ1ORKN);
        uTIfLNK0(iArrQ1ORKN, iArr2);
    }

    public static void zDWsfFRp(int[] iArr) {
        long j10 = (((long) iArr[0]) & 4294967295L) + 1;
        iArr[0] = (int) j10;
        long j11 = (j10 >> 32) + ((((long) iArr[1]) & 4294967295L) - 1);
        iArr[1] = (int) j11;
        long j12 = j11 >> 32;
        if (j12 != 0) {
            long j13 = j12 + (((long) iArr[2]) & 4294967295L);
            iArr[2] = (int) j13;
            j12 = j13 >> 32;
        }
        long j14 = j12 + (((long) iArr[3]) & 4294967295L) + 1;
        iArr[3] = (int) j14;
        long j15 = (j14 >> 32) + (4294967295L & ((long) iArr[4])) + 1;
        iArr[4] = (int) j15;
        if ((j15 >> 32) != 0) {
            SFMiYa.c1pvtY(12, iArr, 5);
        }
    }

    public static void zPJpxWz(int[] iArr, int[] iArr2) {
        if (dUI84(iArr) == 0) {
            SFMiYa.rrOpSI(12, eszJ2B0a, iArr, iArr2);
        } else {
            int[] iArr3 = eszJ2B0a;
            SFMiYa.rrOpSI(12, iArr3, iArr3, iArr2);
        }
    }
}
