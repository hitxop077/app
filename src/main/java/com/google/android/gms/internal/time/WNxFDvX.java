package com.google.android.gms.internal.time;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class WNxFDvX {
    public int aXYSYCVY = 0;
    public int eLbhX59K = -1;
    public final Jgaqro eszJ2B0a;

    public WNxFDvX(Jgaqro jgaqro) {
        C5n1dZn.eszJ2B0a(jgaqro, "context");
        this.eszJ2B0a = jgaqro;
    }

    public final int dUI84() {
        return this.eLbhX59K + 1;
    }

    public abstract Object eLbhX59K();

    public final MF0hzK oZ7qYn() {
        return this.eszJ2B0a.eszJ2B0a();
    }

    public abstract void osx7Pl0E(int i10, int i11, JWMyM jWMyM);

    public final void qLLw0g(int i10, int i11, JWMyM jWMyM) {
        if (jWMyM.aXYSYCVY() < 32) {
            this.aXYSYCVY |= 1 << jWMyM.aXYSYCVY();
        }
        this.eLbhX59K = Math.max(this.eLbhX59K, jWMyM.aXYSYCVY());
        osx7Pl0E(i10, i11, jWMyM);
    }

    public final Object rjljd6i() {
        this.eszJ2B0a.eszJ2B0a().eszJ2B0a(this);
        int i10 = this.aXYSYCVY;
        if (((i10 + 1) & i10) != 0 || (this.eLbhX59K > 31 && i10 != -1)) {
            throw BfwhFBL.zzb(String.format("unreferenced arguments [first missing index=%d]", Integer.valueOf(Integer.numberOfTrailingZeros(~i10))), this.eszJ2B0a.aXYSYCVY());
        }
        return eLbhX59K();
    }

    public final String zPJpxWz() {
        return this.eszJ2B0a.aXYSYCVY();
    }
}
