package p668vs;

import Cs.GU39Hcg;
import Cs.RFQ3AA8;
import Cs.SFMiYa;
import java.math.BigInteger;
import java.security.SecureRandom;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AAnYcst {
    public static final int[] eszJ2B0a = {-19, -1, -1, -1, -1, -1, -1, IntCompanionObject.MAX_VALUE};
    public static final int[] aXYSYCVY = {361, 0, 0, 0, 0, 0, 0, 0, -19, -1, -1, -1, -1, -1, -1, 1073741823};

    public static void aXYSYCVY(int[] iArr, int[] iArr2) {
        SFMiYa.sMxPLer(8, iArr, iArr2);
        if (GU39Hcg.rtsRj(iArr2, eszJ2B0a)) {
            rJCQt16(iArr2);
        }
    }

    public static void dUI84(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrQLLw0g = GU39Hcg.qLLw0g();
        GU39Hcg.eImdmIyv(iArr, iArr2, iArrQLLw0g);
        q1ORKN(iArrQLLw0g, iArr3);
    }

    public static int eLbhX59K(int[] iArr) {
        long j10 = (((long) iArr[0]) & 4294967295L) - 19;
        iArr[0] = (int) j10;
        long jYxejkub = j10 >> 32;
        if (jYxejkub != 0) {
            jYxejkub = SFMiYa.yxejkub(7, iArr, 1);
        }
        long j11 = jYxejkub + (4294967295L & ((long) iArr[7])) + 2147483648L;
        iArr[7] = (int) j11;
        return (int) (j11 >> 32);
    }

    public static void eszJ2B0a(int[] iArr, int[] iArr2, int[] iArr3) {
        GU39Hcg.eszJ2B0a(iArr, iArr2, iArr3);
        if (GU39Hcg.rtsRj(iArr3, eszJ2B0a)) {
            rJCQt16(iArr3);
        }
    }

    public static void ivfTYNl(int[] iArr, int[] iArr2) {
        RFQ3AA8.aXYSYCVY(eszJ2B0a, iArr, iArr2);
    }

    public static void jAM6dcNA(int[] iArr, int[] iArr2, int[] iArr3) {
        if (GU39Hcg.ceTXybVl(iArr, iArr2, iArr3) != 0) {
            eLbhX59K(iArr3);
        }
    }

    public static int mTWLV(int[] iArr) {
        long j10 = ((long) iArr[0]) & 4294967295L;
        int[] iArr2 = aXYSYCVY;
        long j11 = j10 - (((long) iArr2[0]) & 4294967295L);
        iArr[0] = (int) j11;
        long jYxejkub = j11 >> 32;
        if (jYxejkub != 0) {
            jYxejkub = SFMiYa.yxejkub(8, iArr, 1);
        }
        long j12 = jYxejkub + (((long) iArr[8]) & 4294967295L) + 19;
        iArr[8] = (int) j12;
        long jC1pvtY = j12 >> 32;
        if (jC1pvtY != 0) {
            jC1pvtY = SFMiYa.c1pvtY(15, iArr, 9);
        }
        long j13 = jC1pvtY + ((((long) iArr[15]) & 4294967295L) - (4294967295L & ((long) (iArr2[15] + 1))));
        iArr[15] = (int) j13;
        return (int) (j13 >> 32);
    }

    public static void oZ7qYn(int[] iArr, int[] iArr2, int[] iArr3) {
        GU39Hcg.jdF33N(iArr, iArr2, iArr3);
        if (SFMiYa.n84TFkA9(16, iArr3, aXYSYCVY)) {
            mTWLV(iArr3);
        }
    }

    public static int osx7Pl0E(int[] iArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 8; i11++) {
            i10 |= iArr[i11];
        }
        return (((i10 >>> 1) | (i10 & 1)) - 1) >> 31;
    }

    public static void q1ORKN(int[] iArr, int[] iArr2) {
        int i10 = iArr[7];
        SFMiYa.myMyVU(8, iArr, 8, i10, iArr2, 0);
        int iGA0EO = GU39Hcg.gA0EO(19, iArr, iArr2) << 1;
        int i11 = iArr2[7];
        iArr2[7] = (i11 & IntCompanionObject.MAX_VALUE) + SFMiYa.dUI84(7, (iGA0EO + ((i11 >>> 31) - (i10 >>> 31))) * 19, iArr2);
        if (GU39Hcg.rtsRj(iArr2, eszJ2B0a)) {
            rJCQt16(iArr2);
        }
    }

    public static void qLLw0g(SecureRandom secureRandom, int[] iArr) {
        do {
            zPJpxWz(secureRandom, iArr);
        } while (osx7Pl0E(iArr) != 0);
    }

    public static int rJCQt16(int[] iArr) {
        long j10 = (((long) iArr[0]) & 4294967295L) + 19;
        iArr[0] = (int) j10;
        long jC1pvtY = j10 >> 32;
        if (jC1pvtY != 0) {
            jC1pvtY = SFMiYa.c1pvtY(7, iArr, 1);
        }
        long j11 = jC1pvtY + ((4294967295L & ((long) iArr[7])) - 2147483648L);
        iArr[7] = (int) j11;
        return (int) (j11 >> 32);
    }

    public static void rjljd6i(int[] iArr, int[] iArr2) {
        if (osx7Pl0E(iArr) == 0) {
            GU39Hcg.ceTXybVl(eszJ2B0a, iArr, iArr2);
        } else {
            int[] iArr3 = eszJ2B0a;
            GU39Hcg.ceTXybVl(iArr3, iArr3, iArr2);
        }
    }

    public static void rtsRj(int[] iArr, int[] iArr2) {
        SFMiYa.sgXstV(8, iArr, 0, iArr2);
        if (GU39Hcg.rtsRj(iArr2, eszJ2B0a)) {
            rJCQt16(iArr2);
        }
    }

    public static void uTIfLNK0(int i10, int[] iArr) {
        int i11 = iArr[7];
        iArr[7] = (i11 & IntCompanionObject.MAX_VALUE) + SFMiYa.dUI84(7, ((i10 << 1) | (i11 >>> 31)) * 19, iArr);
        if (GU39Hcg.rtsRj(iArr, eszJ2B0a)) {
            rJCQt16(iArr);
        }
    }

    public static void uYRSwDm(int[] iArr, int[] iArr2) {
        int[] iArrQLLw0g = GU39Hcg.qLLw0g();
        GU39Hcg.z3luKc(iArr, iArrQLLw0g);
        q1ORKN(iArrQLLw0g, iArr2);
    }

    public static void yxejkub(int[] iArr, int i10, int[] iArr2) {
        int[] iArrQLLw0g = GU39Hcg.qLLw0g();
        GU39Hcg.z3luKc(iArr, iArrQLLw0g);
        while (true) {
            q1ORKN(iArrQLLw0g, iArr2);
            i10--;
            if (i10 <= 0) {
                return;
            } else {
                GU39Hcg.z3luKc(iArr2, iArrQLLw0g);
            }
        }
    }

    public static int[] zDWsfFRp(BigInteger bigInteger) {
        int[] iArrMTWLV = GU39Hcg.mTWLV(bigInteger);
        while (true) {
            int[] iArr = eszJ2B0a;
            if (!GU39Hcg.rtsRj(iArrMTWLV, iArr)) {
                return iArrMTWLV;
            }
            GU39Hcg.f4bPf(iArr, iArrMTWLV);
        }
    }

    public static void zPJpxWz(SecureRandom secureRandom, int[] iArr) {
        byte[] bArr = new byte[32];
        do {
            secureRandom.nextBytes(bArr);
            wt.SFMiYa.yxejkub(bArr, 0, iArr, 0, 8);
            iArr[7] = iArr[7] & IntCompanionObject.MAX_VALUE;
        } while (SFMiYa.nyeBEo(8, iArr, eszJ2B0a) == 0);
    }
}
