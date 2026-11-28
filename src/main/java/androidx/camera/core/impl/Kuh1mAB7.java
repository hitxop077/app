package androidx.camera.core.impl;

import android.os.SystemClock;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Kuh1mAB7 implements nuw20tz.CpUzy.AAnYcst {
    public final int aXYSYCVY;
    public final long eLbhX59K;
    public final int eszJ2B0a;
    public final Throwable zDWsfFRp;

    public Kuh1mAB7(long j10, int i10, Throwable th2) {
        this.eLbhX59K = SystemClock.elapsedRealtime() - j10;
        this.aXYSYCVY = i10;
        if (th2 instanceof TPlO3.AAnYcst) {
            this.eszJ2B0a = 2;
            this.zDWsfFRp = th2;
            return;
        }
        if (!(th2 instanceof nuw20tz.ROakya)) {
            this.eszJ2B0a = 0;
            this.zDWsfFRp = th2;
            return;
        }
        Throwable cause = th2.getCause();
        th2 = cause != null ? cause : th2;
        this.zDWsfFRp = th2;
        if (th2 instanceof nuw20tz.XR9Xco) {
            this.eszJ2B0a = 2;
        } else if (th2 instanceof IllegalArgumentException) {
            this.eszJ2B0a = 1;
        } else {
            this.eszJ2B0a = 0;
        }
    }

    @Override // nuw20tz.CpUzy.AAnYcst
    public long aXYSYCVY() {
        return this.eLbhX59K;
    }

    @Override // nuw20tz.CpUzy.AAnYcst
    public Throwable eszJ2B0a() {
        return this.zDWsfFRp;
    }

    @Override // nuw20tz.CpUzy.AAnYcst
    public int ivfTYNl() {
        return this.eszJ2B0a;
    }
}
