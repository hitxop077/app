package uchv3v;

import android.util.Log;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class UjGBKKw {
    public static final UjGBKKw ivfTYNl = new UjGBKKw(true, 3, 1, null, null, -1);
    public final String aXYSYCVY;
    public final Throwable eLbhX59K;
    public final boolean eszJ2B0a;
    public final int zDWsfFRp;

    public UjGBKKw(boolean z10, int i10, int i11, String str, Throwable th2, long j10) {
        this.eszJ2B0a = z10;
        this.zDWsfFRp = i10;
        this.aXYSYCVY = str;
        this.eLbhX59K = th2;
    }

    public static UjGBKKw aXYSYCVY() {
        return ivfTYNl;
    }

    public static UjGBKKw dUI84(int i10, int i11, String str, Throwable th2) {
        return new UjGBKKw(false, i10, i11, str, th2, -1L);
    }

    public static UjGBKKw eLbhX59K(String str) {
        return new UjGBKKw(false, 1, 5, str, null, -1L);
    }

    public static UjGBKKw osx7Pl0E(int i10, long j10) {
        return new UjGBKKw(true, i10, 1, null, null, j10);
    }

    public static UjGBKKw zDWsfFRp(String str, Throwable th2) {
        return new UjGBKKw(false, 1, 5, str, th2, -1L);
    }

    public String eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public final void ivfTYNl() {
        if (this.eszJ2B0a || !Log.isLoggable("GoogleCertificatesRslt", 3)) {
            return;
        }
        if (this.eLbhX59K != null) {
            eszJ2B0a();
        } else {
            eszJ2B0a();
        }
    }

    public /* synthetic */ UjGBKKw(boolean z10, int i10, int i11, String str, Throwable th2, long j10, byte[] bArr) {
        this(false, 1, 5, null, null, -1L);
    }
}
