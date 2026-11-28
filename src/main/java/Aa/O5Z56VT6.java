package Aa;

import kotlin.UByte;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class O5Z56VT6 {
    public static int aXYSYCVY(byte[] bArr, int i10) {
        return (bArr[i10 + 3] & UByte.MAX_VALUE) | ((bArr[i10] & UByte.MAX_VALUE) << 24) | ((bArr[i10 + 1] & UByte.MAX_VALUE) << 16) | ((bArr[i10 + 2] & UByte.MAX_VALUE) << 8);
    }

    public static int dUI84(byte[] bArr, int i10) {
        return (bArr[i10 + 2] & UByte.MAX_VALUE) | ((bArr[i10] & UByte.MAX_VALUE) << 16) | ((bArr[i10 + 1] & UByte.MAX_VALUE) << 8);
    }

    public static int eLbhX59K(byte[] bArr, int i10) {
        return ((bArr[i10 + 3] & UByte.MAX_VALUE) << 24) | (bArr[i10] & UByte.MAX_VALUE) | ((bArr[i10 + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i10 + 2] & UByte.MAX_VALUE) << 16);
    }

    public static byte eszJ2B0a(byte[] bArr, int i10) {
        return bArr[i10];
    }

    public static short ivfTYNl(byte[] bArr, int i10) {
        return (short) ((bArr[i10 + 1] & UByte.MAX_VALUE) | (bArr[i10] << 8));
    }

    public static void oZ7qYn(byte[] bArr, int i10, int i11) {
        bArr[i10] = (byte) i11;
    }

    public static short osx7Pl0E(byte[] bArr, int i10) {
        return (short) ((bArr[i10 + 1] << 8) | (bArr[i10] & UByte.MAX_VALUE));
    }

    public static void rjljd6i(byte[] bArr, int i10, int i11) {
        bArr[i10] = (byte) (i11 >>> 24);
        bArr[i10 + 1] = (byte) (i11 >>> 16);
        bArr[i10 + 2] = (byte) (i11 >>> 8);
        bArr[i10 + 3] = (byte) i11;
    }

    public static long zDWsfFRp(byte[] bArr, int i10) {
        return (((long) bArr[i10 + 7]) & 255) | ((((long) bArr[i10]) & 255) << 56) | ((((long) bArr[i10 + 1]) & 255) << 48) | ((((long) bArr[i10 + 2]) & 255) << 40) | ((((long) bArr[i10 + 3]) & 255) << 32) | ((((long) bArr[i10 + 4]) & 255) << 24) | ((((long) bArr[i10 + 5]) & 255) << 16) | ((((long) bArr[i10 + 6]) & 255) << 8);
    }

    public static void zPJpxWz(byte[] bArr, int i10, int i11) {
        bArr[i10] = (byte) (i11 >>> 8);
        bArr[i10 + 1] = (byte) i11;
    }
}
