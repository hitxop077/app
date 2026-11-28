package p726xs;

import Cs.N1vNRFSd;
import Cs.RFQ3AA8;
import Cs.SFMiYa;
import java.math.BigInteger;
import java.security.SecureRandom;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: classes5.dex */
public abstract class GU39Hcg {
    public static final int[] eszJ2B0a = {IntCompanionObject.MAX_VALUE, -1, -1, -1, -1};
    public static final int[] aXYSYCVY = {1, 1073741825, 0, 0, 0, -2, -2, -1, -1, -1};
    public static final int[] eLbhX59K = {-1, -1073741826, -1, -1, -1, 1, 1};

    public static void aXYSYCVY(int[] iArr, int[] iArr2) {
        if (SFMiYa.sMxPLer(5, iArr, iArr2) != 0 || (iArr2[4] == -1 && N1vNRFSd.rjljd6i(iArr2, eszJ2B0a))) {
            SFMiYa.dUI84(5, -2147483647, iArr2);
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
            SFMiYa.dUI84(5, -2147483647, iArr3);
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
            SFMiYa.dUI84(5, -2147483647, iArr2);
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
        if ((i10 == 0 || N1vNRFSd.rJCQt16(-2147483647, i10, iArr, 0) == 0) && !(iArr[4] == -1 && N1vNRFSd.rjljd6i(iArr, eszJ2B0a))) {
            return;
        }
        SFMiYa.dUI84(5, -2147483647, iArr);
    }

    public static void qLLw0g(int[] iArr, int[] iArr2) {
        long j10 = ((long) iArr[5]) & 4294967295L;
        long j11 = ((long) iArr[6]) & 4294967295L;
        long j12 = ((long) iArr[7]) & 4294967295L;
        long j13 = ((long) iArr[8]) & 4294967295L;
        long j14 = ((long) iArr[9]) & 4294967295L;
        long j15 = (((long) iArr[0]) & 4294967295L) + j10 + (j10 << 31);
        iArr2[0] = (int) j15;
        long j16 = (j15 >>> 32) + (((long) iArr[1]) & 4294967295L) + j11 + (j11 << 31);
        iArr2[1] = (int) j16;
        long j17 = (j16 >>> 32) + (((long) iArr[2]) & 4294967295L) + j12 + (j12 << 31);
        iArr2[2] = (int) j17;
        long j18 = (j17 >>> 32) + (((long) iArr[3]) & 4294967295L) + j13 + (j13 << 31);
        iArr2[3] = (int) j18;
        long j19 = (j18 >>> 32) + (4294967295L & ((long) iArr[4])) + j14 + (j14 << 31);
        iArr2[4] = (int) j19;
        q1ORKN((int) (j19 >>> 32), iArr2);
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
            SFMiYa.bzHsCEa(5, -2147483647, iArr3);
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
