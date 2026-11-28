package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class UmEcNy {
    public static /* synthetic */ void aXYSYCVY(byte b10, byte b11, byte b12, char[] cArr, int i10) throws TcB7WRNu {
        if (ivfTYNl(b11) || ((b10 == -32 && b11 < -96) || ((b10 == -19 && b11 >= -96) || ivfTYNl(b12)))) {
            throw TcB7WRNu.zzd();
        }
        cArr[i10] = (char) (((b10 & 15) << 12) | ((b11 & 63) << 6) | (b12 & 63));
    }

    public static /* synthetic */ void eLbhX59K(byte b10, byte b11, char[] cArr, int i10) throws TcB7WRNu {
        if (b10 < -62 || ivfTYNl(b11)) {
            throw TcB7WRNu.zzd();
        }
        cArr[i10] = (char) (((b10 & 31) << 6) | (b11 & 63));
    }

    public static /* synthetic */ void eszJ2B0a(byte b10, byte b11, byte b12, byte b13, char[] cArr, int i10) throws TcB7WRNu {
        if (ivfTYNl(b11) || (((b10 << 28) + (b11 + 112)) >> 30) != 0 || ivfTYNl(b12) || ivfTYNl(b13)) {
            throw TcB7WRNu.zzd();
        }
        int i11 = ((b10 & 7) << 18) | ((b11 & 63) << 12) | ((b12 & 63) << 6) | (b13 & 63);
        cArr[i10] = (char) ((i11 >>> 10) + 55232);
        cArr[i10 + 1] = (char) ((i11 & 1023) + 56320);
    }

    public static boolean ivfTYNl(byte b10) {
        return b10 > -65;
    }

    public static /* synthetic */ void zDWsfFRp(byte b10, char[] cArr, int i10) {
        cArr[i10] = (char) b10;
    }
}
