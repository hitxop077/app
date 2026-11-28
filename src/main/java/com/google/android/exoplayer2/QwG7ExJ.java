package com.google.android.exoplayer2;

import android.content.Context;
import android.os.PowerManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class QwG7ExJ {
    public PowerManager.WakeLock aXYSYCVY;
    public boolean eLbhX59K;
    public final PowerManager eszJ2B0a;
    public boolean zDWsfFRp;

    public QwG7ExJ(Context context) {
        this.eszJ2B0a = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    public void aXYSYCVY(boolean z10) {
        this.zDWsfFRp = z10;
        eLbhX59K();
    }

    public final void eLbhX59K() {
        PowerManager.WakeLock wakeLock = this.aXYSYCVY;
        if (wakeLock == null) {
            return;
        }
        if (this.eLbhX59K && this.zDWsfFRp) {
            wakeLock.acquire();
        } else {
            wakeLock.release();
        }
    }

    public void eszJ2B0a(boolean z10) {
        if (z10 && this.aXYSYCVY == null) {
            PowerManager powerManager = this.eszJ2B0a;
            if (powerManager == null) {
                t3jmd7k.O5Z56VT6.rjljd6i("WakeLockManager", "PowerManager is null, therefore not creating the WakeLock.");
                return;
            } else {
                PowerManager.WakeLock wakeLockNewWakeLock = powerManager.newWakeLock(1, "ExoPlayer:WakeLockManager");
                this.aXYSYCVY = wakeLockNewWakeLock;
                wakeLockNewWakeLock.setReferenceCounted(false);
            }
        }
        this.eLbhX59K = z10;
        eLbhX59K();
    }
}
