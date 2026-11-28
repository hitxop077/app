package bcbyb2;

import android.os.Handler;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class XR9Xco {
    public static volatile Handler zDWsfFRp;
    public final Runnable aXYSYCVY;
    public volatile long eLbhX59K;
    public final QZbqw9bE eszJ2B0a;

    public XR9Xco(QZbqw9bE qZbqw9bE) {
        f5zilcb.VVpVRy.uTIfLNK0(qZbqw9bE);
        this.eszJ2B0a = qZbqw9bE;
        this.aXYSYCVY = new Jg4Z0Io9(this, qZbqw9bE);
    }

    public final void aXYSYCVY(long j10) {
        eszJ2B0a();
        if (j10 >= 0) {
            this.eLbhX59K = this.eszJ2B0a.zzb().currentTimeMillis();
            if (osx7Pl0E().postDelayed(this.aXYSYCVY, j10)) {
                return;
            }
            this.eszJ2B0a.dUI84().gA0EO().aXYSYCVY("Failed to schedule delayed post. time", Long.valueOf(j10));
        }
    }

    public final void eszJ2B0a() {
        this.eLbhX59K = 0L;
        osx7Pl0E().removeCallbacks(this.aXYSYCVY);
    }

    public final boolean ivfTYNl() {
        return this.eLbhX59K != 0;
    }

    public final Handler osx7Pl0E() {
        Handler handler;
        if (zDWsfFRp != null) {
            return zDWsfFRp;
        }
        synchronized (XR9Xco.class) {
            try {
                if (zDWsfFRp == null) {
                    zDWsfFRp = new com.google.android.gms.internal.measurement.MNBnd(this.eszJ2B0a.zza().getMainLooper());
                }
                handler = zDWsfFRp;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return handler;
    }

    public abstract void zDWsfFRp();
}
