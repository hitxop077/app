package Bt;

import kotlin.UByte;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class HicDZW {
    public int[] aXYSYCVY;
    public byte[] eszJ2B0a;

    public static void aXYSYCVY(HicDZW hicDZW, byte[] bArr, int[] iArr) {
        hicDZW.eszJ2B0a = bArr;
        hicDZW.aXYSYCVY = iArr;
    }

    public static void eszJ2B0a(HicDZW hicDZW, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            int[] iArr = hicDZW.aXYSYCVY;
            byte[] bArr = hicDZW.eszJ2B0a;
            int i12 = i11 * 4;
            iArr[i11] = ((bArr[i12 + 3] & UByte.MAX_VALUE) << 24) | (bArr[i12] & UByte.MAX_VALUE) | ((bArr[i12 + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i12 + 2] & UByte.MAX_VALUE) << 16);
        }
    }
}
