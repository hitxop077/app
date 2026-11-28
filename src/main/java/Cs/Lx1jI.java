package Cs;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Lx1jI {
    public static void aXYSYCVY(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0];
        jArr2[1] = jArr[1];
        jArr2[2] = jArr[2];
        jArr2[3] = jArr[3];
        jArr2[4] = jArr[4];
        jArr2[5] = jArr[5];
        jArr2[6] = jArr[6];
    }

    public static boolean dUI84(long[] jArr) {
        for (int i10 = 0; i10 < 7; i10++) {
            if (jArr[i10] != 0) {
                return false;
            }
        }
        return true;
    }

    public static long[] eLbhX59K() {
        return new long[7];
    }

    public static void eszJ2B0a(long[] jArr, int i10, long[] jArr2, int i11) {
        jArr2[i11] = jArr[i10];
        jArr2[i11 + 1] = jArr[i10 + 1];
        jArr2[i11 + 2] = jArr[i10 + 2];
        jArr2[i11 + 3] = jArr[i10 + 3];
        jArr2[i11 + 4] = jArr[i10 + 4];
        jArr2[i11 + 5] = jArr[i10 + 5];
        jArr2[i11 + 6] = jArr[i10 + 6];
    }

    public static boolean ivfTYNl(long[] jArr, long[] jArr2) {
        for (int i10 = 6; i10 >= 0; i10--) {
            if (jArr[i10] != jArr2[i10]) {
                return false;
            }
        }
        return true;
    }

    public static void oZ7qYn(int[] iArr, int[] iArr2, int[] iArr3) {
        W7Cnq5.jAM6dcNA(iArr, iArr2, iArr3);
        W7Cnq5.rJCQt16(iArr, 7, iArr2, 7, iArr3, 14);
        int iZDWsfFRp = W7Cnq5.zDWsfFRp(iArr3, 7, iArr3, 14);
        int iELbhX59K = iZDWsfFRp + W7Cnq5.eLbhX59K(iArr3, 21, iArr3, 14, W7Cnq5.eLbhX59K(iArr3, 0, iArr3, 7, 0) + iZDWsfFRp);
        int[] iArrDUI84 = W7Cnq5.dUI84();
        int[] iArrDUI85 = W7Cnq5.dUI84();
        boolean z10 = W7Cnq5.rjljd6i(iArr, 7, iArr, 0, iArrDUI84, 0) != W7Cnq5.rjljd6i(iArr2, 7, iArr2, 0, iArrDUI85, 0);
        int[] iArrOZ7qYn = W7Cnq5.oZ7qYn();
        W7Cnq5.jAM6dcNA(iArrDUI84, iArrDUI85, iArrOZ7qYn);
        SFMiYa.osx7Pl0E(28, iELbhX59K + (z10 ? SFMiYa.zDWsfFRp(14, iArrOZ7qYn, 0, iArr3, 7) : SFMiYa.yiLiUsMh(14, iArrOZ7qYn, 0, iArr3, 7)), iArr3, 21);
    }

    public static boolean osx7Pl0E(long[] jArr) {
        if (jArr[0] != 1) {
            return false;
        }
        for (int i10 = 1; i10 < 7; i10++) {
            if (jArr[i10] != 0) {
                return false;
            }
        }
        return true;
    }

    public static void rjljd6i(int[] iArr, int[] iArr2) {
        W7Cnq5.c1pvtY(iArr, iArr2);
        W7Cnq5.sMxPLer(iArr, 7, iArr2, 14);
        int iZDWsfFRp = W7Cnq5.zDWsfFRp(iArr2, 7, iArr2, 14);
        int iELbhX59K = iZDWsfFRp + W7Cnq5.eLbhX59K(iArr2, 21, iArr2, 14, W7Cnq5.eLbhX59K(iArr2, 0, iArr2, 7, 0) + iZDWsfFRp);
        int[] iArrDUI84 = W7Cnq5.dUI84();
        W7Cnq5.rjljd6i(iArr, 7, iArr, 0, iArrDUI84, 0);
        int[] iArrOZ7qYn = W7Cnq5.oZ7qYn();
        W7Cnq5.c1pvtY(iArrDUI84, iArrOZ7qYn);
        SFMiYa.osx7Pl0E(28, iELbhX59K + SFMiYa.yiLiUsMh(14, iArrOZ7qYn, 0, iArr2, 7), iArr2, 21);
    }

    public static long[] zDWsfFRp() {
        return new long[14];
    }

    public static BigInteger zPJpxWz(long[] jArr) {
        byte[] bArr = new byte[56];
        for (int i10 = 0; i10 < 7; i10++) {
            long j10 = jArr[i10];
            if (j10 != 0) {
                wt.SFMiYa.oyaOvpOs(j10, bArr, (6 - i10) << 3);
            }
        }
        return new BigInteger(1, bArr);
    }
}
