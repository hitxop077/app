package Ks;

import wt.SFMiYa;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Bv3FS {
    public static int aXYSYCVY(byte[] bArr, int i10) {
        return SFMiYa.uTIfLNK0(bArr, i10);
    }

    public static long eLbhX59K(byte[] bArr, int i10) {
        return SFMiYa.rJCQt16(bArr, i10);
    }

    public static short eszJ2B0a(short s10, int i10) {
        short s11 = (short) (((s10 & 65280) >> 8) | ((s10 & 255) << 8));
        short s12 = (short) (((s11 & 61680) >> 4) | ((s11 & 3855) << 4));
        short s13 = (short) (((s12 & 52428) >> 2) | ((s12 & 13107) << 2));
        short s14 = (short) (((s13 & 43690) >> 1) | ((s13 & 21845) << 1));
        return (short) (i10 == 12 ? s14 >> 4 : s14 >> 3);
    }

    public static void ivfTYNl(byte[] bArr, int i10, long j10) {
        bArr[i10] = (byte) (j10 & 255);
        bArr[i10 + 1] = (byte) ((j10 >> 8) & 255);
        bArr[i10 + 2] = (byte) ((j10 >> 16) & 255);
        bArr[i10 + 3] = (byte) ((j10 >> 24) & 255);
        bArr[i10 + 4] = (byte) ((j10 >> 32) & 255);
        bArr[i10 + 5] = (byte) ((j10 >> 40) & 255);
        bArr[i10 + 6] = (byte) ((j10 >> 48) & 255);
        bArr[i10 + 7] = (byte) ((j10 >> 56) & 255);
    }

    public static short zDWsfFRp(byte[] bArr, int i10, int i11) {
        return (short) (SFMiYa.rtsRj(bArr, i10) & i11);
    }
}
