package p726xs;

import Cs.GU39Hcg;
import Cs.RFQ3AA8;
import Cs.SFMiYa;
import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public abstract class RNKsLmd {
    public static final int[] eszJ2B0a = {-1, -1, -1, 0, 0, 0, 1, -1};
    public static final int[] aXYSYCVY = {1, 0, 0, -2, -1, -1, -2, 1, -2, 1, -2, 1, 1, -2, 2, -2};

    public static void aXYSYCVY(int[] iArr, int[] iArr2) {
        if (SFMiYa.sMxPLer(8, iArr, iArr2) != 0 || (iArr2[7] == -1 && GU39Hcg.rtsRj(iArr2, eszJ2B0a))) {
            eLbhX59K(iArr2);
        }
    }

    public static void dUI84(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrQLLw0g = GU39Hcg.qLLw0g();
        GU39Hcg.eImdmIyv(iArr, iArr2, iArrQLLw0g);
        uTIfLNK0(iArrQLLw0g, iArr3);
    }

    public static void eLbhX59K(int[] iArr) {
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
        long j14 = j11 + ((((long) iArr[3]) & 4294967295L) - 1);
        iArr[3] = (int) j14;
        long j15 = j14 >> 32;
        if (j15 != 0) {
            long j16 = j15 + (((long) iArr[4]) & 4294967295L);
            iArr[4] = (int) j16;
            long j17 = (j16 >> 32) + (((long) iArr[5]) & 4294967295L);
            iArr[5] = (int) j17;
            j15 = j17 >> 32;
        }
        long j18 = j15 + ((((long) iArr[6]) & 4294967295L) - 1);
        iArr[6] = (int) j18;
        iArr[7] = (int) ((j18 >> 32) + (4294967295L & ((long) iArr[7])) + 1);
    }

    public static void eszJ2B0a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (GU39Hcg.eszJ2B0a(iArr, iArr2, iArr3) != 0 || (iArr3[7] == -1 && GU39Hcg.rtsRj(iArr3, eszJ2B0a))) {
            eLbhX59K(iArr3);
        }
    }

    public static void ivfTYNl(int[] iArr, int[] iArr2) {
        RFQ3AA8.aXYSYCVY(eszJ2B0a, iArr, iArr2);
    }

    public static void jAM6dcNA(int[] iArr) {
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
        long j14 = j11 + (((long) iArr[3]) & 4294967295L) + 1;
        iArr[3] = (int) j14;
        long j15 = j14 >> 32;
        if (j15 != 0) {
            long j16 = j15 + (((long) iArr[4]) & 4294967295L);
            iArr[4] = (int) j16;
            long j17 = (j16 >> 32) + (((long) iArr[5]) & 4294967295L);
            iArr[5] = (int) j17;
            j15 = j17 >> 32;
        }
        long j18 = j15 + (((long) iArr[6]) & 4294967295L) + 1;
        iArr[6] = (int) j18;
        iArr[7] = (int) ((j18 >> 32) + ((4294967295L & ((long) iArr[7])) - 1));
    }

    public static void mTWLV(int[] iArr, int[] iArr2, int[] iArr3) {
        GU39Hcg.z3luKc(iArr, iArr3);
        uTIfLNK0(iArr3, iArr2);
    }

    public static void oZ7qYn(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        GU39Hcg.eImdmIyv(iArr, iArr2, iArr4);
        uTIfLNK0(iArr4, iArr3);
    }

    public static int osx7Pl0E(int[] iArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 8; i11++) {
            i10 |= iArr[i11];
        }
        return (((i10 >>> 1) | (i10 & 1)) - 1) >> 31;
    }

    public static void oyaOvpOs(int[] iArr, int[] iArr2) {
        if (SFMiYa.sgXstV(8, iArr, 0, iArr2) != 0 || (iArr2[7] == -1 && GU39Hcg.rtsRj(iArr2, eszJ2B0a))) {
            eLbhX59K(iArr2);
        }
    }

    public static void q1ORKN(SecureRandom secureRandom, int[] iArr) {
        do {
            qLLw0g(secureRandom, iArr);
        } while (osx7Pl0E(iArr) != 0);
    }

    public static void qLLw0g(SecureRandom secureRandom, int[] iArr) {
        byte[] bArr = new byte[32];
        do {
            secureRandom.nextBytes(bArr);
            wt.SFMiYa.yxejkub(bArr, 0, iArr, 0, 8);
        } while (SFMiYa.nyeBEo(8, iArr, eszJ2B0a) == 0);
    }

    public static void rJCQt16(int[] iArr, int i10, int[] iArr2, int[] iArr3) {
        GU39Hcg.z3luKc(iArr, iArr3);
        while (true) {
            uTIfLNK0(iArr3, iArr2);
            i10--;
            if (i10 <= 0) {
                return;
            } else {
                GU39Hcg.z3luKc(iArr2, iArr3);
            }
        }
    }

    public static void rjljd6i(int[] iArr, int[] iArr2, int[] iArr3) {
        if (GU39Hcg.jdF33N(iArr, iArr2, iArr3) != 0 || ((iArr3[15] >>> 1) >= Integer.MAX_VALUE && SFMiYa.n84TFkA9(16, iArr3, aXYSYCVY))) {
            SFMiYa.gOqrBax(16, aXYSYCVY, iArr3);
        }
    }

    public static void rtsRj(int[] iArr, int[] iArr2, int[] iArr3) {
        if (GU39Hcg.ceTXybVl(iArr, iArr2, iArr3) != 0) {
            jAM6dcNA(iArr3);
        }
    }

    public static void uTIfLNK0(int[] iArr, int[] iArr2) {
        long j10 = ((long) iArr[8]) & 4294967295L;
        long j11 = ((long) iArr[9]) & 4294967295L;
        long j12 = ((long) iArr[10]) & 4294967295L;
        long j13 = ((long) iArr[11]) & 4294967295L;
        long j14 = ((long) iArr[12]) & 4294967295L;
        long j15 = ((long) iArr[13]) & 4294967295L;
        long j16 = ((long) iArr[14]) & 4294967295L;
        long j17 = ((long) iArr[15]) & 4294967295L;
        long j18 = j10 - 6;
        long j19 = j18 + j11;
        long j20 = j11 + j12;
        long j21 = (j12 + j13) - j17;
        long j22 = j13 + j14;
        long j23 = j14 + j15;
        long j24 = j15 + j16;
        long j25 = j16 + j17;
        long j26 = j24 - j19;
        long j27 = ((((long) iArr[0]) & 4294967295L) - j22) - j26;
        iArr2[0] = (int) j27;
        long j28 = (j27 >> 32) + ((((((long) iArr[1]) & 4294967295L) + j20) - j23) - j25);
        iArr2[1] = (int) j28;
        long j29 = (j28 >> 32) + (((((long) iArr[2]) & 4294967295L) + j21) - j24);
        iArr2[2] = (int) j29;
        long j30 = (j29 >> 32) + ((((((long) iArr[3]) & 4294967295L) + (j22 << 1)) + j26) - j25);
        iArr2[3] = (int) j30;
        long j31 = (j30 >> 32) + ((((((long) iArr[4]) & 4294967295L) + (j23 << 1)) + j16) - j20);
        iArr2[4] = (int) j31;
        long j32 = (j31 >> 32) + (((((long) iArr[5]) & 4294967295L) + (j24 << 1)) - j21);
        iArr2[5] = (int) j32;
        long j33 = (j32 >> 32) + (((long) iArr[6]) & 4294967295L) + (j25 << 1) + j26;
        iArr2[6] = (int) j33;
        long j34 = (j33 >> 32) + (((((((long) iArr[7]) & 4294967295L) + (j17 << 1)) + j18) - j21) - j23);
        iArr2[7] = (int) j34;
        uYRSwDm((int) ((j34 >> 32) + 6), iArr2);
    }

    public static void uYRSwDm(int i10, int[] iArr) {
        long j10;
        if (i10 != 0) {
            long j11 = ((long) i10) & 4294967295L;
            long j12 = (((long) iArr[0]) & 4294967295L) + j11;
            iArr[0] = (int) j12;
            long j13 = j12 >> 32;
            if (j13 != 0) {
                long j14 = j13 + (((long) iArr[1]) & 4294967295L);
                iArr[1] = (int) j14;
                long j15 = (j14 >> 32) + (((long) iArr[2]) & 4294967295L);
                iArr[2] = (int) j15;
                j13 = j15 >> 32;
            }
            long j16 = j13 + ((((long) iArr[3]) & 4294967295L) - j11);
            iArr[3] = (int) j16;
            long j17 = j16 >> 32;
            if (j17 != 0) {
                long j18 = j17 + (((long) iArr[4]) & 4294967295L);
                iArr[4] = (int) j18;
                long j19 = (j18 >> 32) + (((long) iArr[5]) & 4294967295L);
                iArr[5] = (int) j19;
                j17 = j19 >> 32;
            }
            long j20 = j17 + ((((long) iArr[6]) & 4294967295L) - j11);
            iArr[6] = (int) j20;
            long j21 = (j20 >> 32) + (4294967295L & ((long) iArr[7])) + j11;
            iArr[7] = (int) j21;
            j10 = j21 >> 32;
        } else {
            j10 = 0;
        }
        if (j10 != 0 || (iArr[7] == -1 && GU39Hcg.rtsRj(iArr, eszJ2B0a))) {
            eLbhX59K(iArr);
        }
    }

    public static void yxejkub(int[] iArr, int[] iArr2) {
        int[] iArrQLLw0g = GU39Hcg.qLLw0g();
        GU39Hcg.z3luKc(iArr, iArrQLLw0g);
        uTIfLNK0(iArrQLLw0g, iArr2);
    }

    public static int[] zDWsfFRp(BigInteger bigInteger) {
        int[] iArrMTWLV = GU39Hcg.mTWLV(bigInteger);
        if (iArrMTWLV[7] == -1) {
            int[] iArr = eszJ2B0a;
            if (GU39Hcg.rtsRj(iArrMTWLV, iArr)) {
                GU39Hcg.f4bPf(iArr, iArrMTWLV);
            }
        }
        return iArrMTWLV;
    }

    public static void zPJpxWz(int[] iArr, int[] iArr2) {
        if (osx7Pl0E(iArr) == 0) {
            GU39Hcg.ceTXybVl(eszJ2B0a, iArr, iArr2);
        } else {
            int[] iArr3 = eszJ2B0a;
            GU39Hcg.ceTXybVl(iArr3, iArr3, iArr2);
        }
    }
}
