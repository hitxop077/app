package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class Acgsei {
    /* JADX WARN: Code duplicated, block: B:10:0x0013 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:11:0x0015  */
    /* JADX WARN: Code duplicated, block: B:12:0x0016 A[PHI: r2
  0x0016: PHI (r2v3 byte) = (r2v2 byte), (r2v9 byte) binds: [B:9:0x0011, B:11:0x0015] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:14:0x001c  */
    public static /* bridge */ /* synthetic */ void aXYSYCVY(byte b10, byte b11, byte b12, char[] cArr, int i10) throws MHwrO {
        if (!ivfTYNl(b11)) {
            if (b10 != -32) {
                if (b10 != -19) {
                    if (!ivfTYNl(b12)) {
                        cArr[i10] = (char) (((b10 & 15) << 12) | ((b11 & 63) << 6) | (b12 & 63));
                        return;
                    }
                } else if (b11 < -96) {
                    b10 = -19;
                    if (!ivfTYNl(b12)) {
                        cArr[i10] = (char) (((b10 & 15) << 12) | ((b11 & 63) << 6) | (b12 & 63));
                        return;
                    }
                }
            } else if (b11 >= -96) {
                b10 = -32;
                if (b10 != -19) {
                    if (!ivfTYNl(b12)) {
                        cArr[i10] = (char) (((b10 & 15) << 12) | ((b11 & 63) << 6) | (b12 & 63));
                        return;
                    }
                } else if (b11 < -96) {
                    b10 = -19;
                    if (!ivfTYNl(b12)) {
                        cArr[i10] = (char) (((b10 & 15) << 12) | ((b11 & 63) << 6) | (b12 & 63));
                        return;
                    }
                }
            }
        }
        throw new MHwrO("Protocol message had invalid UTF-8.");
    }

    public static /* bridge */ /* synthetic */ void eLbhX59K(byte b10, byte b11, char[] cArr, int i10) throws MHwrO {
        if (b10 < -62 || ivfTYNl(b11)) {
            throw new MHwrO("Protocol message had invalid UTF-8.");
        }
        cArr[i10] = (char) (((b10 & 31) << 6) | (b11 & 63));
    }

    public static /* bridge */ /* synthetic */ void eszJ2B0a(byte b10, byte b11, byte b12, byte b13, char[] cArr, int i10) throws MHwrO {
        if (ivfTYNl(b11) || (((b10 << 28) + (b11 + 112)) >> 30) != 0 || ivfTYNl(b12) || ivfTYNl(b13)) {
            throw new MHwrO("Protocol message had invalid UTF-8.");
        }
        int i11 = ((b10 & 7) << 18) | ((b11 & 63) << 12) | ((b12 & 63) << 6) | (b13 & 63);
        cArr[i10] = (char) ((i11 >>> 10) + 55232);
        cArr[i10 + 1] = (char) ((i11 & 1023) + 56320);
    }

    public static boolean ivfTYNl(byte b10) {
        return b10 > -65;
    }

    public static /* bridge */ /* synthetic */ boolean zDWsfFRp(byte b10) {
        return b10 >= 0;
    }
}
