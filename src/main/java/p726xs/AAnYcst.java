package p726xs;

import Cs.GU39Hcg;
import Cs.LNd998w;
import Cs.RFQ3AA8;
import Cs.SFMiYa;
import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AAnYcst {
    public static final int[] eszJ2B0a = {-1, -1, -1, -3};
    public static final int[] aXYSYCVY = {1, 0, 0, 4, -2, -1, 3, -4};
    public static final int[] eLbhX59K = {-1, -1, -1, -5, 1, 0, -4, 3};

    public static void aXYSYCVY(int[] iArr, int[] iArr2) {
        if (SFMiYa.sMxPLer(4, iArr, iArr2) != 0 || ((iArr2[3] >>> 1) >= 2147483646 && LNd998w.uYRSwDm(iArr2, eszJ2B0a))) {
            eLbhX59K(iArr2);
        }
    }

    public static void dUI84(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArrOZ7qYn = LNd998w.oZ7qYn();
        LNd998w.rtsRj(iArr, iArr2, iArrOZ7qYn);
        q1ORKN(iArrOZ7qYn, iArr3);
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
        iArr[3] = (int) (j11 + (4294967295L & ((long) iArr[3])) + 2);
    }

    public static void eszJ2B0a(int[] iArr, int[] iArr2, int[] iArr3) {
        if (LNd998w.eszJ2B0a(iArr, iArr2, iArr3) != 0 || ((iArr3[3] >>> 1) >= 2147483646 && LNd998w.uYRSwDm(iArr3, eszJ2B0a))) {
            eLbhX59K(iArr3);
        }
    }

    public static void ivfTYNl(int[] iArr, int[] iArr2) {
        RFQ3AA8.aXYSYCVY(eszJ2B0a, iArr, iArr2);
    }

    public static void jAM6dcNA(int[] iArr, int[] iArr2) {
        if (SFMiYa.sgXstV(4, iArr, 0, iArr2) != 0 || ((iArr2[3] >>> 1) >= 2147483646 && LNd998w.uYRSwDm(iArr2, eszJ2B0a))) {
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
            long j13 = (j12 >> 32) + (((long) iArr[2]) & 4294967295L);
            iArr[2] = (int) j13;
            j11 = j13 >> 32;
        }
        iArr[3] = (int) (j11 + ((4294967295L & ((long) iArr[3])) - 2));
    }

    public static void oZ7qYn(int[] iArr, int[] iArr2, int[] iArr3) {
        if (LNd998w.oyaOvpOs(iArr, iArr2, iArr3) != 0 || ((iArr3[7] >>> 1) >= 2147483646 && GU39Hcg.rtsRj(iArr3, aXYSYCVY))) {
            int[] iArr4 = eLbhX59K;
            SFMiYa.ivfTYNl(iArr4.length, iArr4, iArr3);
        }
    }

    public static int osx7Pl0E(int[] iArr) {
        int i10 = 0;
        for (int i11 = 0; i11 < 4; i11++) {
            i10 |= iArr[i11];
        }
        return (((i10 >>> 1) | (i10 & 1)) - 1) >> 31;
    }

    public static void q1ORKN(int[] iArr, int[] iArr2) {
        long j10 = ((long) iArr[0]) & 4294967295L;
        long j11 = ((long) iArr[1]) & 4294967295L;
        long j12 = ((long) iArr[2]) & 4294967295L;
        long j13 = ((long) iArr[3]) & 4294967295L;
        long j14 = ((long) iArr[4]) & 4294967295L;
        long j15 = ((long) iArr[5]) & 4294967295L;
        long j16 = ((long) iArr[6]) & 4294967295L;
        long j17 = ((long) iArr[7]) & 4294967295L;
        long j18 = j13 + j17;
        long j19 = j16 + (j17 << 1);
        long j20 = j15 + (j19 << 1);
        long j21 = j11 + j20;
        long j22 = j14 + (j20 << 1);
        long j23 = j10 + j22;
        iArr2[0] = (int) j23;
        long j24 = j21 + (j23 >>> 32);
        iArr2[1] = (int) j24;
        long j25 = j12 + j19 + (j24 >>> 32);
        iArr2[2] = (int) j25;
        long j26 = j18 + (j22 << 1) + (j25 >>> 32);
        iArr2[3] = (int) j26;
        uTIfLNK0((int) (j26 >>> 32), iArr2);
    }

    public static void qLLw0g(SecureRandom secureRandom, int[] iArr) {
        do {
            zPJpxWz(secureRandom, iArr);
        } while (osx7Pl0E(iArr) != 0);
    }

    public static void rJCQt16(int[] iArr, int[] iArr2, int[] iArr3) {
        if (LNd998w.bsO5Vo(iArr, iArr2, iArr3) != 0) {
            mTWLV(iArr3);
        }
    }

    public static void rjljd6i(int[] iArr, int[] iArr2) {
        if (osx7Pl0E(iArr) == 0) {
            LNd998w.bsO5Vo(eszJ2B0a, iArr, iArr2);
        } else {
            int[] iArr3 = eszJ2B0a;
            LNd998w.bsO5Vo(iArr3, iArr3, iArr2);
        }
    }

    public static void uTIfLNK0(int i10, int[] iArr) {
        while (i10 != 0) {
            long j10 = ((long) i10) & 4294967295L;
            long j11 = (((long) iArr[0]) & 4294967295L) + j10;
            iArr[0] = (int) j11;
            long j12 = j11 >> 32;
            if (j12 != 0) {
                long j13 = j12 + (((long) iArr[1]) & 4294967295L);
                iArr[1] = (int) j13;
                long j14 = (j13 >> 32) + (((long) iArr[2]) & 4294967295L);
                iArr[2] = (int) j14;
                j12 = j14 >> 32;
            }
            long j15 = j12 + (4294967295L & ((long) iArr[3])) + (j10 << 1);
            iArr[3] = (int) j15;
            i10 = (int) (j15 >> 32);
        }
        if ((iArr[3] >>> 1) < 2147483646 || !LNd998w.uYRSwDm(iArr, eszJ2B0a)) {
            return;
        }
        eLbhX59K(iArr);
    }

    public static void uYRSwDm(int[] iArr, int[] iArr2) {
        int[] iArrOZ7qYn = LNd998w.oZ7qYn();
        LNd998w.n84TFkA9(iArr, iArrOZ7qYn);
        q1ORKN(iArrOZ7qYn, iArr2);
    }

    public static void yxejkub(int[] iArr, int i10, int[] iArr2) {
        int[] iArrOZ7qYn = LNd998w.oZ7qYn();
        LNd998w.n84TFkA9(iArr, iArrOZ7qYn);
        while (true) {
            q1ORKN(iArrOZ7qYn, iArr2);
            i10--;
            if (i10 <= 0) {
                return;
            } else {
                LNd998w.n84TFkA9(iArr2, iArrOZ7qYn);
            }
        }
    }

    public static int[] zDWsfFRp(BigInteger bigInteger) {
        int[] iArrQ1ORKN = LNd998w.q1ORKN(bigInteger);
        if ((iArrQ1ORKN[3] >>> 1) >= 2147483646) {
            int[] iArr = eszJ2B0a;
            if (LNd998w.uYRSwDm(iArrQ1ORKN, iArr)) {
                LNd998w.sMxPLer(iArr, iArrQ1ORKN);
            }
        }
        return iArrQ1ORKN;
    }

    public static void zPJpxWz(SecureRandom secureRandom, int[] iArr) {
        byte[] bArr = new byte[16];
        do {
            secureRandom.nextBytes(bArr);
            wt.SFMiYa.yxejkub(bArr, 0, iArr, 0, 4);
        } while (SFMiYa.nyeBEo(4, iArr, eszJ2B0a) == 0);
    }
}
