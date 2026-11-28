package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class ZbNvtLI {
    public static volatile int aXYSYCVY = 100;
    public int eszJ2B0a;

    public static long aXYSYCVY(long j10) {
        return (-(j10 & 1)) ^ (j10 >>> 1);
    }

    public static ZbNvtLI eLbhX59K(byte[] bArr, int i10, int i11, boolean z10) {
        SvuYQNU svuYQNU = new SvuYQNU(bArr, i11);
        try {
            svuYQNU.eszJ2B0a(i11);
            return svuYQNU;
        } catch (TcB7WRNu e10) {
            throw new IllegalArgumentException(e10);
        }
    }

    public static int ivfTYNl(int i10) {
        return (-(i10 & 1)) ^ (i10 >>> 1);
    }

    public abstract int eszJ2B0a(int i10);

    public abstract int zDWsfFRp();

    public ZbNvtLI() {
        this.eszJ2B0a = aXYSYCVY;
    }
}
