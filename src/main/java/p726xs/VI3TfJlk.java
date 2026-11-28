package p726xs;

import Cs.RFQ3AA8;
import Cs.SFMiYa;
import Cs.XbU7b;
import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public abstract class VI3TfJlk {
    public static final int[] eszJ2B0a = {-4553, -2, -1, -1, -1, -1};
    public static final int[] aXYSYCVY = {20729809, 9106, 1, 0, 0, 0, -9106, -3, -1, -1, -1, -1};
    public static final int[] eLbhX59K = {-20729809, -9107, -2, -1, -1, -1, 9105, 2};

    public static void aXYSYCVY(int[] iArr, int[] iArr2) {
        if (SFMiYa.sMxPLer(6, iArr, iArr2) != 0 || (iArr2[5] == -1 && XbU7b.jAM6dcNA(iArr2, eszJ2B0a))) {
            SFMiYa.aXYSYCVY(6, 4553, iArr2);
        }
    }

    public static void dUI84(int[] iArr, int[] iArr2, int[] iArr3) {
        if (XbU7b.nyeBEo(iArr, iArr2, iArr3) != 0 || (iArr3[11] == -1 && SFMiYa.n84TFkA9(12, iArr3, aXYSYCVY))) {
            int[] iArr4 = eLbhX59K;
            if (SFMiYa.ivfTYNl(iArr4.length, iArr4, iArr3) != 0) {
                SFMiYa.c1pvtY(12, iArr3, iArr4.length);
            }
        }
    }

    public static int[] eLbhX59K(BigInteger bigInteger) {
        int[] iArrYxejkub = XbU7b.yxejkub(bigInteger);
        if (iArrYxejkub[5] == -1) {
            int[] iArr = eszJ2B0a;
            if (XbU7b.jAM6dcNA(iArrYxejkub, iArr)) {
                XbU7b.z3luKc(iArr, iArrYxejkub);
            }
        }
        return iArrYxejkub;
    }

    public static void eszJ2B0a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (XbU7b.eszJ2B0a(iArr, iArr2, iArr3) != 0 || (iArr3[5] == -1 && XbU7b.jAM6dcNA(iArr3, eszJ2B0a))) {
            SFMiYa.aXYSYCVY(6, 4553, iArr3);
        }
    }

    public static int ivfTYNl(int[] iArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 6; i11++) {
            i10 |= iArr[i11];
        }
        return (((i10 >>> 1) | (i10 & 1)) - 1) >> 31;
    }

    public static void mTWLV(int[] iArr, int[] iArr2) {
        if (SFMiYa.sgXstV(6, iArr, 0, iArr2) != 0 || (iArr2[5] == -1 && XbU7b.jAM6dcNA(iArr2, eszJ2B0a))) {
            SFMiYa.aXYSYCVY(6, 4553, iArr2);
        }
    }

    public static void oZ7qYn(int[] iArr, int[] iArr2) {
        if (ivfTYNl(iArr) == 0) {
            XbU7b.fk0tr(eszJ2B0a, iArr, iArr2);
        } else {
            int[] iArr3 = eszJ2B0a;
            XbU7b.fk0tr(iArr3, iArr3, iArr2);
        }
    }

    public static void osx7Pl0E(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrZPJpxWz = XbU7b.zPJpxWz();
        XbU7b.c1pvtY(iArr, iArr2, iArrZPJpxWz);
        qLLw0g(iArrZPJpxWz, iArr3);
    }

    public static void q1ORKN(int i10, int[] iArr) {
        if ((i10 == 0 || XbU7b.eTQUrp(4553, i10, iArr, 0) == 0) && !(iArr[5] == -1 && XbU7b.jAM6dcNA(iArr, eszJ2B0a))) {
            return;
        }
        SFMiYa.aXYSYCVY(6, 4553, iArr);
    }

    public static void qLLw0g(int[] iArr, int[] iArr2) {
        if (XbU7b.mK94T(4553, XbU7b.eImdmIyv(4553, iArr, 6, iArr, 0, iArr2, 0), iArr2, 0) != 0 || (iArr2[5] == -1 && XbU7b.jAM6dcNA(iArr2, eszJ2B0a))) {
            SFMiYa.aXYSYCVY(6, 4553, iArr2);
        }
    }

    public static void rjljd6i(SecureRandom secureRandom, int[] iArr) {
        byte[] bArr = new byte[24];
        do {
            secureRandom.nextBytes(bArr);
            wt.SFMiYa.yxejkub(bArr, 0, iArr, 0, 6);
        } while (SFMiYa.nyeBEo(6, iArr, eszJ2B0a) == 0);
    }

    public static void uTIfLNK0(int[] iArr, int[] iArr2) {
        int[] iArrZPJpxWz = XbU7b.zPJpxWz();
        XbU7b.jdF33N(iArr, iArrZPJpxWz);
        qLLw0g(iArrZPJpxWz, iArr2);
    }

    public static void uYRSwDm(int[] iArr, int i10, int[] iArr2) {
        int[] iArrZPJpxWz = XbU7b.zPJpxWz();
        XbU7b.jdF33N(iArr, iArrZPJpxWz);
        while (true) {
            qLLw0g(iArrZPJpxWz, iArr2);
            i10--;
            if (i10 <= 0) {
                return;
            } else {
                XbU7b.jdF33N(iArr2, iArrZPJpxWz);
            }
        }
    }

    public static void yxejkub(int[] iArr, int[] iArr2, int[] iArr3) {
        if (XbU7b.fk0tr(iArr, iArr2, iArr3) != 0) {
            SFMiYa.hOK23P5(6, 4553, iArr3);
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
