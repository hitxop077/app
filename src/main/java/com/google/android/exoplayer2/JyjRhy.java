package com.google.android.exoplayer2;

import android.content.Context;
import android.net.wifi.WifiManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JyjRhy {
    public WifiManager.WifiLock aXYSYCVY;
    public boolean eLbhX59K;
    public final WifiManager eszJ2B0a;
    public boolean zDWsfFRp;

    public JyjRhy(Context context) {
        this.eszJ2B0a = (WifiManager) context.getApplicationContext().getSystemService("wifi");
    }

    public void aXYSYCVY(boolean z10) {
        this.zDWsfFRp = z10;
        eLbhX59K();
    }

    public final void eLbhX59K() {
        WifiManager.WifiLock wifiLock = this.aXYSYCVY;
        if (wifiLock == null) {
            return;
        }
        if (this.eLbhX59K && this.zDWsfFRp) {
            wifiLock.acquire();
        } else {
            wifiLock.release();
        }
    }

    public void eszJ2B0a(boolean z10) {
        if (z10 && this.aXYSYCVY == null) {
            WifiManager wifiManager = this.eszJ2B0a;
            if (wifiManager == null) {
                t3jmd7k.O5Z56VT6.rjljd6i("WifiLockManager", "WifiManager is null, therefore not creating the WifiLock.");
                return;
            } else {
                WifiManager.WifiLock wifiLockCreateWifiLock = wifiManager.createWifiLock(3, "ExoPlayer:WifiLockManager");
                this.aXYSYCVY = wifiLockCreateWifiLock;
                wifiLockCreateWifiLock.setReferenceCounted(false);
            }
        }
        this.eLbhX59K = z10;
        eLbhX59K();
    }
}
