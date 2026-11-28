package As;

import kotlin.UByte;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MY3jR {
    public static int aXYSYCVY(byte[] bArr, int i10) {
        return ((bArr[i10 + 2] & UByte.MAX_VALUE) << 16) | (bArr[i10] & UByte.MAX_VALUE) | ((bArr[i10 + 1] & UByte.MAX_VALUE) << 8);
    }

    public static void dUI84(int[] iArr, int i10, int i11, byte[] bArr, int i12) {
        for (int i13 = 0; i13 < i11; i13++) {
            osx7Pl0E(iArr[i10 + i13], bArr, (i13 * 4) + i12);
        }
    }

    public static int eLbhX59K(byte[] bArr, int i10) {
        return (bArr[i10 + 3] << 24) | (bArr[i10] & UByte.MAX_VALUE) | ((bArr[i10 + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i10 + 2] & UByte.MAX_VALUE) << 16);
    }

    public static int eszJ2B0a(byte[] bArr, int i10) {
        return ((bArr[i10 + 1] & UByte.MAX_VALUE) << 8) | (bArr[i10] & UByte.MAX_VALUE);
    }

    public static void ivfTYNl(int i10, byte[] bArr, int i11) {
        bArr[i11] = (byte) i10;
        bArr[i11 + 1] = (byte) (i10 >>> 8);
        bArr[i11 + 2] = (byte) (i10 >>> 16);
    }

    public static void oZ7qYn(long j10, byte[] bArr, int i10) {
        osx7Pl0E((int) j10, bArr, i10);
        ivfTYNl((int) (j10 >>> 32), bArr, i10 + 4);
    }

    public static void osx7Pl0E(int i10, byte[] bArr, int i11) {
        bArr[i11] = (byte) i10;
        bArr[i11 + 1] = (byte) (i10 >>> 8);
        bArr[i11 + 2] = (byte) (i10 >>> 16);
        bArr[i11 + 3] = (byte) (i10 >>> 24);
    }

    public static void zDWsfFRp(byte[] bArr, int i10, int[] iArr, int i11, int i12) {
        for (int i13 = 0; i13 < i12; i13++) {
            iArr[i11 + i13] = eLbhX59K(bArr, (i13 * 4) + i10);
        }
    }
}
