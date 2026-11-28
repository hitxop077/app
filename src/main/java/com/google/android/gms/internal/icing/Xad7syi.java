package com.google.android.gms.internal.icing;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class Xad7syi {
    public static final QeEV5ji eszJ2B0a;

    static {
        if (OTtpwH.osx7Pl0E() && OTtpwH.dUI84()) {
            int i10 = PGzD6265.eszJ2B0a;
        }
        eszJ2B0a = new S104V();
    }

    public static boolean aXYSYCVY(byte[] bArr, int i10, int i11) {
        return eszJ2B0a.eszJ2B0a(bArr, 0, i11);
    }

    public static /* synthetic */ int eLbhX59K(byte[] bArr, int i10, int i11) {
        byte b10 = bArr[i10 - 1];
        int i12 = i11 - i10;
        if (i12 == 0) {
            if (b10 > -12) {
                return -1;
            }
            return b10;
        }
        if (i12 == 1) {
            byte b11 = bArr[i10];
            if (b10 > -12 || b11 > -65) {
                return -1;
            }
            return (b11 << 8) ^ b10;
        }
        if (i12 != 2) {
            throw new AssertionError();
        }
        byte b12 = bArr[i10];
        byte b13 = bArr[i10 + 1];
        if (b10 > -12 || b12 > -65 || b13 > -65) {
            return -1;
        }
        return (b13 << 16) ^ ((b12 << 8) ^ b10);
    }

    public static boolean eszJ2B0a(byte[] bArr) {
        return eszJ2B0a.eszJ2B0a(bArr, 0, bArr.length);
    }
}
