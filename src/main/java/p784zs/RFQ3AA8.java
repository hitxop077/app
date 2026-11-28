package p784zs;

import java.security.SecureRandom;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: loaded from: classes5.dex */
public abstract class RFQ3AA8 {

    public static class MY3jR {
        public static final MY3jR eszJ2B0a = new MY3jR();
    }

    public static int aXYSYCVY(byte[] bArr, int i10) {
        return (bArr[i10 + 3] << 24) | (bArr[i10] & UByte.MAX_VALUE) | ((bArr[i10 + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i10 + 2] & UByte.MAX_VALUE) << 16);
    }

    public static void dUI84(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, int i12) {
        int[] iArr = new int[14];
        eLbhX59K(bArr, i10, iArr);
        int[] iArrRjljd6i = LNd998w.rjljd6i();
        LNd998w.q1ORKN(bArr2, i11, iArrRjljd6i);
        int[] iArrRjljd6i2 = LNd998w.rjljd6i();
        LNd998w.oZ7qYn(iArrRjljd6i, 0, iArrRjljd6i2, 0);
        int[] iArrRjljd6i3 = LNd998w.rjljd6i();
        iArrRjljd6i3[0] = 1;
        int[] iArrRjljd6i4 = LNd998w.rjljd6i();
        iArrRjljd6i4[0] = 1;
        int[] iArrRjljd6i5 = LNd998w.rjljd6i();
        int[] iArrRjljd6i6 = LNd998w.rjljd6i();
        int[] iArrRjljd6i7 = LNd998w.rjljd6i();
        int i13 = 447;
        int i14 = 1;
        while (true) {
            LNd998w.eszJ2B0a(iArrRjljd6i4, iArrRjljd6i5, iArrRjljd6i6);
            LNd998w.ydGaB1bU(iArrRjljd6i4, iArrRjljd6i5, iArrRjljd6i4);
            LNd998w.eszJ2B0a(iArrRjljd6i2, iArrRjljd6i3, iArrRjljd6i5);
            LNd998w.ydGaB1bU(iArrRjljd6i2, iArrRjljd6i3, iArrRjljd6i2);
            LNd998w.gA0EO(iArrRjljd6i6, iArrRjljd6i2, iArrRjljd6i6);
            LNd998w.gA0EO(iArrRjljd6i4, iArrRjljd6i5, iArrRjljd6i4);
            LNd998w.myMyVU(iArrRjljd6i5, iArrRjljd6i5);
            LNd998w.myMyVU(iArrRjljd6i2, iArrRjljd6i2);
            LNd998w.ydGaB1bU(iArrRjljd6i5, iArrRjljd6i2, iArrRjljd6i7);
            LNd998w.jdF33N(iArrRjljd6i7, 39082, iArrRjljd6i3);
            LNd998w.eszJ2B0a(iArrRjljd6i3, iArrRjljd6i2, iArrRjljd6i3);
            LNd998w.gA0EO(iArrRjljd6i3, iArrRjljd6i7, iArrRjljd6i3);
            LNd998w.gA0EO(iArrRjljd6i2, iArrRjljd6i5, iArrRjljd6i2);
            LNd998w.ydGaB1bU(iArrRjljd6i6, iArrRjljd6i4, iArrRjljd6i5);
            LNd998w.eszJ2B0a(iArrRjljd6i6, iArrRjljd6i4, iArrRjljd6i4);
            LNd998w.myMyVU(iArrRjljd6i4, iArrRjljd6i4);
            LNd998w.myMyVU(iArrRjljd6i5, iArrRjljd6i5);
            LNd998w.gA0EO(iArrRjljd6i5, iArrRjljd6i, iArrRjljd6i5);
            i13--;
            int i15 = (iArr[i13 >>> 5] >>> (i13 & 31)) & 1;
            int i16 = i14 ^ i15;
            LNd998w.qLLw0g(i16, iArrRjljd6i2, iArrRjljd6i4);
            LNd998w.qLLw0g(i16, iArrRjljd6i3, iArrRjljd6i5);
            if (i13 < 2) {
                break;
            } else {
                i14 = i15;
            }
        }
        for (int i17 = 0; i17 < 2; i17++) {
            osx7Pl0E(iArrRjljd6i2, iArrRjljd6i3);
        }
        LNd998w.mK94T(iArrRjljd6i3, iArrRjljd6i3);
        LNd998w.gA0EO(iArrRjljd6i2, iArrRjljd6i3, iArrRjljd6i2);
        LNd998w.z3luKc(iArrRjljd6i2);
        LNd998w.oyaOvpOs(iArrRjljd6i2, bArr3, i12);
    }

    public static void eLbhX59K(byte[] bArr, int i10, int[] iArr) {
        for (int i11 = 0; i11 < 14; i11++) {
            iArr[i11] = aXYSYCVY(bArr, (i11 * 4) + i10);
        }
        iArr[0] = iArr[0] & (-4);
        iArr[13] = iArr[13] | Integer.MIN_VALUE;
    }

    public static boolean eszJ2B0a(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, int i12) {
        dUI84(bArr, i10, bArr2, i11, bArr3, i12);
        return !wt.MY3jR.eszJ2B0a(bArr3, i12, 56);
    }

    public static void ivfTYNl(byte[] bArr, int i10, byte[] bArr2, int i11) {
        oZ7qYn(bArr, i10, bArr2, i11);
    }

    public static void oZ7qYn(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int[] iArrRjljd6i = LNd998w.rjljd6i();
        int[] iArrRjljd6i2 = LNd998w.rjljd6i();
        As.RFQ3AA8.f4bPf(MY3jR.eszJ2B0a, bArr, i10, iArrRjljd6i, iArrRjljd6i2);
        LNd998w.mK94T(iArrRjljd6i, iArrRjljd6i);
        LNd998w.gA0EO(iArrRjljd6i, iArrRjljd6i2, iArrRjljd6i);
        LNd998w.myMyVU(iArrRjljd6i, iArrRjljd6i);
        LNd998w.z3luKc(iArrRjljd6i);
        LNd998w.oyaOvpOs(iArrRjljd6i, bArr2, i11);
    }

    public static void osx7Pl0E(int[] iArr, int[] iArr2) {
        int[] iArrRjljd6i = LNd998w.rjljd6i();
        int[] iArrRjljd6i2 = LNd998w.rjljd6i();
        LNd998w.eszJ2B0a(iArr, iArr2, iArrRjljd6i);
        LNd998w.ydGaB1bU(iArr, iArr2, iArrRjljd6i2);
        LNd998w.myMyVU(iArrRjljd6i, iArrRjljd6i);
        LNd998w.myMyVU(iArrRjljd6i2, iArrRjljd6i2);
        LNd998w.gA0EO(iArrRjljd6i, iArrRjljd6i2, iArr);
        LNd998w.ydGaB1bU(iArrRjljd6i, iArrRjljd6i2, iArrRjljd6i);
        LNd998w.jdF33N(iArrRjljd6i, 39082, iArr2);
        LNd998w.eszJ2B0a(iArr2, iArrRjljd6i2, iArr2);
        LNd998w.gA0EO(iArr2, iArrRjljd6i, iArr2);
    }

    public static void zDWsfFRp(SecureRandom secureRandom, byte[] bArr) {
        if (bArr.length != 56) {
            throw new IllegalArgumentException("k");
        }
        secureRandom.nextBytes(bArr);
        bArr[0] = (byte) (bArr[0] & 252);
        bArr[55] = (byte) (bArr[55] | ByteCompanionObject.MIN_VALUE);
    }
}
