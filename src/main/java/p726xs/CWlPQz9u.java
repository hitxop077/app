package p726xs;

import Cs.Bv3FS;
import Cs.RFQ3AA8;
import Cs.SFMiYa;
import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public abstract class CWlPQz9u {
    public static final int[] eszJ2B0a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 511};

    public static void aXYSYCVY(int[] iArr, int[] iArr2) {
        int iSMxPLer = SFMiYa.sMxPLer(16, iArr, iArr2) + iArr[16];
        if (iSMxPLer > 511 || (iSMxPLer == 511 && SFMiYa.mTWLV(16, iArr2, eszJ2B0a))) {
            iSMxPLer = (iSMxPLer + SFMiYa.bsO5Vo(16, iArr2)) & 511;
        }
        iArr2[16] = iSMxPLer;
    }

    public static int dUI84(int[] iArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 17; i11++) {
            i10 |= iArr[i11];
        }
        return (((i10 >>> 1) | (i10 & 1)) - 1) >> 31;
    }

    public static int[] eLbhX59K(BigInteger bigInteger) {
        int[] iArrRJCQt16 = SFMiYa.rJCQt16(521, bigInteger);
        if (SFMiYa.mTWLV(17, iArrRJCQt16, eszJ2B0a)) {
            SFMiYa.kOOHmYh(17, iArrRJCQt16);
        }
        return iArrRJCQt16;
    }

    public static void eszJ2B0a(int[] iArr, int[] iArr2, int[] iArr3) {
        int iEszJ2B0a = SFMiYa.eszJ2B0a(16, iArr, iArr2, iArr3) + iArr[16] + iArr2[16];
        if (iEszJ2B0a > 511 || (iEszJ2B0a == 511 && SFMiYa.mTWLV(16, iArr3, eszJ2B0a))) {
            iEszJ2B0a = (iEszJ2B0a + SFMiYa.bsO5Vo(16, iArr3)) & 511;
        }
        iArr3[16] = iEszJ2B0a;
    }

    public static void ivfTYNl(int[] iArr, int[] iArr2) {
        Bv3FS.aXYSYCVY(iArr, iArr2);
        int i10 = iArr[16];
        iArr2[32] = SFMiYa.z3luKc(16, i10 << 1, iArr, 0, iArr2, 16) + (i10 * i10);
    }

    public static void jAM6dcNA(int[] iArr, int[] iArr2, int[] iArr3) {
        int iRrOpSI = (SFMiYa.rrOpSI(16, iArr, iArr2, iArr3) + iArr[16]) - iArr2[16];
        if (iRrOpSI < 0) {
            iRrOpSI = (iRrOpSI + SFMiYa.uYRSwDm(16, iArr3)) & 511;
        }
        iArr3[16] = iRrOpSI;
    }

    public static void mTWLV(int[] iArr, int[] iArr2, int[] iArr3) {
        ivfTYNl(iArr, iArr3);
        uTIfLNK0(iArr3, iArr2);
    }

    public static void oZ7qYn(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrQ1ORKN = SFMiYa.q1ORKN(33);
        zDWsfFRp(iArr, iArr2, iArrQ1ORKN);
        uTIfLNK0(iArrQ1ORKN, iArr3);
    }

    public static void osx7Pl0E(int[] iArr, int[] iArr2) {
        RFQ3AA8.aXYSYCVY(eszJ2B0a, iArr, iArr2);
    }

    public static void q1ORKN(SecureRandom secureRandom, int[] iArr) {
        do {
            qLLw0g(secureRandom, iArr);
        } while (dUI84(iArr) != 0);
    }

    public static void qLLw0g(SecureRandom secureRandom, int[] iArr) {
        byte[] bArr = new byte[68];
        do {
            secureRandom.nextBytes(bArr);
            wt.SFMiYa.yxejkub(bArr, 0, iArr, 0, 17);
            iArr[16] = iArr[16] & 511;
        } while (SFMiYa.nyeBEo(17, iArr, eszJ2B0a) == 0);
    }

    public static void rJCQt16(int[] iArr, int i10, int[] iArr2, int[] iArr3) {
        ivfTYNl(iArr, iArr3);
        while (true) {
            uTIfLNK0(iArr3, iArr2);
            i10--;
            if (i10 <= 0) {
                return;
            } else {
                ivfTYNl(iArr2, iArr3);
            }
        }
    }

    public static void rjljd6i(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        zDWsfFRp(iArr, iArr2, iArr4);
        uTIfLNK0(iArr4, iArr3);
    }

    public static void rtsRj(int[] iArr, int[] iArr2) {
        int i10 = iArr[16];
        iArr2[16] = (SFMiYa.sgXstV(16, iArr, i10 << 23, iArr2) | (i10 << 1)) & 511;
    }

    public static void uTIfLNK0(int[] iArr, int[] iArr2) {
        int i10 = iArr[32];
        int iD3penA = (SFMiYa.d3penA(16, iArr, 16, 9, i10, iArr2, 0) >>> 23) + (i10 >>> 9) + SFMiYa.ivfTYNl(16, iArr, iArr2);
        if (iD3penA > 511 || (iD3penA == 511 && SFMiYa.mTWLV(16, iArr2, eszJ2B0a))) {
            iD3penA = (iD3penA + SFMiYa.bsO5Vo(16, iArr2)) & 511;
        }
        iArr2[16] = iD3penA;
    }

    public static void uYRSwDm(int[] iArr) {
        int i10 = iArr[16];
        int iDUI84 = SFMiYa.dUI84(16, i10 >>> 9, iArr) + (i10 & 511);
        if (iDUI84 > 511 || (iDUI84 == 511 && SFMiYa.mTWLV(16, iArr, eszJ2B0a))) {
            iDUI84 = (iDUI84 + SFMiYa.bsO5Vo(16, iArr)) & 511;
        }
        iArr[16] = iDUI84;
    }

    public static void yxejkub(int[] iArr, int[] iArr2) {
        int[] iArrQ1ORKN = SFMiYa.q1ORKN(33);
        ivfTYNl(iArr, iArrQ1ORKN);
        uTIfLNK0(iArrQ1ORKN, iArr2);
    }

    public static void zDWsfFRp(int[] iArr, int[] iArr2, int[] iArr3) {
        Bv3FS.eszJ2B0a(iArr, iArr2, iArr3);
        int i10 = iArr[16];
        int i11 = iArr2[16];
        iArr3[32] = SFMiYa.jdF33N(16, i10, iArr2, i11, iArr, iArr3, 16) + (i10 * i11);
    }

    public static void zPJpxWz(int[] iArr, int[] iArr2) {
        if (dUI84(iArr) == 0) {
            SFMiYa.rrOpSI(17, eszJ2B0a, iArr, iArr2);
        } else {
            int[] iArr3 = eszJ2B0a;
            SFMiYa.rrOpSI(17, iArr3, iArr3, iArr2);
        }
    }
}
