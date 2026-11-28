package p726xs;

import Cs.RFQ3AA8;
import Cs.SFMiYa;
import Cs.W7Cnq5;
import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public abstract class H8UuVVi {
    public static final int[] eszJ2B0a = {-6803, -2, -1, -1, -1, -1, -1};
    public static final int[] aXYSYCVY = {46280809, 13606, 1, 0, 0, 0, 0, -13606, -3, -1, -1, -1, -1, -1};
    public static final int[] eLbhX59K = {-46280809, -13607, -2, -1, -1, -1, -1, 13605, 2};

    public static void aXYSYCVY(int[] iArr, int[] iArr2) {
        if (SFMiYa.sMxPLer(7, iArr, iArr2) != 0 || (iArr2[6] == -1 && W7Cnq5.uYRSwDm(iArr2, eszJ2B0a))) {
            SFMiYa.aXYSYCVY(7, 6803, iArr2);
        }
    }

    public static void dUI84(int[] iArr, int[] iArr2, int[] iArr3) {
        if (W7Cnq5.bsO5Vo(iArr, iArr2, iArr3) != 0 || (iArr3[13] == -1 && SFMiYa.n84TFkA9(14, iArr3, aXYSYCVY))) {
            int[] iArr4 = eLbhX59K;
            if (SFMiYa.ivfTYNl(iArr4.length, iArr4, iArr3) != 0) {
                SFMiYa.c1pvtY(14, iArr3, iArr4.length);
            }
        }
    }

    public static int[] eLbhX59K(BigInteger bigInteger) {
        int[] iArrQLLw0g = W7Cnq5.qLLw0g(bigInteger);
        if (iArrQLLw0g[6] == -1 && W7Cnq5.uYRSwDm(iArrQLLw0g, eszJ2B0a)) {
            SFMiYa.aXYSYCVY(7, 6803, iArrQLLw0g);
        }
        return iArrQLLw0g;
    }

    public static void eszJ2B0a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (W7Cnq5.eszJ2B0a(iArr, iArr2, iArr3) != 0 || (iArr3[6] == -1 && W7Cnq5.uYRSwDm(iArr3, eszJ2B0a))) {
            SFMiYa.aXYSYCVY(7, 6803, iArr3);
        }
    }

    public static int ivfTYNl(int[] iArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 7; i11++) {
            i10 |= iArr[i11];
        }
        return (((i10 >>> 1) | (i10 & 1)) - 1) >> 31;
    }

    public static void mTWLV(int[] iArr, int[] iArr2) {
        if (SFMiYa.sgXstV(7, iArr, 0, iArr2) != 0 || (iArr2[6] == -1 && W7Cnq5.uYRSwDm(iArr2, eszJ2B0a))) {
            SFMiYa.aXYSYCVY(7, 6803, iArr2);
        }
    }

    public static void oZ7qYn(int[] iArr, int[] iArr2) {
        if (ivfTYNl(iArr) == 0) {
            W7Cnq5.mK94T(eszJ2B0a, iArr, iArr2);
        } else {
            int[] iArr3 = eszJ2B0a;
            W7Cnq5.mK94T(iArr3, iArr3, iArr2);
        }
    }

    public static void osx7Pl0E(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrOZ7qYn = W7Cnq5.oZ7qYn();
        W7Cnq5.jAM6dcNA(iArr, iArr2, iArrOZ7qYn);
        qLLw0g(iArrOZ7qYn, iArr3);
    }

    public static void q1ORKN(int i10, int[] iArr) {
        if ((i10 == 0 || W7Cnq5.n84TFkA9(6803, i10, iArr, 0) == 0) && !(iArr[6] == -1 && W7Cnq5.uYRSwDm(iArr, eszJ2B0a))) {
            return;
        }
        SFMiYa.aXYSYCVY(7, 6803, iArr);
    }

    public static void qLLw0g(int[] iArr, int[] iArr2) {
        if (W7Cnq5.oyaOvpOs(6803, W7Cnq5.rtsRj(6803, iArr, 7, iArr, 0, iArr2, 0), iArr2, 0) != 0 || (iArr2[6] == -1 && W7Cnq5.uYRSwDm(iArr2, eszJ2B0a))) {
            SFMiYa.aXYSYCVY(7, 6803, iArr2);
        }
    }

    public static void rjljd6i(SecureRandom secureRandom, int[] iArr) {
        byte[] bArr = new byte[28];
        do {
            secureRandom.nextBytes(bArr);
            wt.SFMiYa.yxejkub(bArr, 0, iArr, 0, 7);
        } while (SFMiYa.nyeBEo(7, iArr, eszJ2B0a) == 0);
    }

    public static void uTIfLNK0(int[] iArr, int[] iArr2) {
        int[] iArrOZ7qYn = W7Cnq5.oZ7qYn();
        W7Cnq5.c1pvtY(iArr, iArrOZ7qYn);
        qLLw0g(iArrOZ7qYn, iArr2);
    }

    public static void uYRSwDm(int[] iArr, int i10, int[] iArr2) {
        int[] iArrOZ7qYn = W7Cnq5.oZ7qYn();
        W7Cnq5.c1pvtY(iArr, iArrOZ7qYn);
        while (true) {
            qLLw0g(iArrOZ7qYn, iArr2);
            i10--;
            if (i10 <= 0) {
                return;
            } else {
                W7Cnq5.c1pvtY(iArr2, iArrOZ7qYn);
            }
        }
    }

    public static void yxejkub(int[] iArr, int[] iArr2, int[] iArr3) {
        if (W7Cnq5.mK94T(iArr, iArr2, iArr3) != 0) {
            SFMiYa.hOK23P5(7, 6803, iArr3);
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
