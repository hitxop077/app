package bcbyb2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class RVhqXS extends BroadcastReceiver {
    public boolean aXYSYCVY;
    public boolean eLbhX59K;
    public final YTT5ppK eszJ2B0a;

    public RVhqXS(YTT5ppK yTT5ppK) {
        f5zilcb.VVpVRy.uTIfLNK0(yTT5ppK);
        this.eszJ2B0a = yTT5ppK;
    }

    public final void aXYSYCVY() {
        this.eszJ2B0a.u4hrVG5i();
        this.eszJ2B0a.qLLw0g().q1ORKN();
        if (this.aXYSYCVY) {
            return;
        }
        this.eszJ2B0a.zza().registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        this.eLbhX59K = this.eszJ2B0a.ajI4U().mK94T();
        this.eszJ2B0a.dUI84().ceTXybVl().aXYSYCVY("Registering connectivity change receiver. Network connected", Boolean.valueOf(this.eLbhX59K));
        this.aXYSYCVY = true;
    }

    public final void eLbhX59K() {
        this.eszJ2B0a.u4hrVG5i();
        this.eszJ2B0a.qLLw0g().q1ORKN();
        this.eszJ2B0a.qLLw0g().q1ORKN();
        if (this.aXYSYCVY) {
            this.eszJ2B0a.dUI84().ceTXybVl().eszJ2B0a("Unregistering connectivity change receiver");
            this.aXYSYCVY = false;
            this.eLbhX59K = false;
            try {
                this.eszJ2B0a.zza().unregisterReceiver(this);
            } catch (IllegalArgumentException e10) {
                this.eszJ2B0a.dUI84().gA0EO().aXYSYCVY("Failed to unregister the network broadcast receiver", e10);
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        this.eszJ2B0a.u4hrVG5i();
        String action = intent.getAction();
        this.eszJ2B0a.dUI84().ceTXybVl().aXYSYCVY("NetworkBroadcastReceiver received action", action);
        if (!"android.net.conn.CONNECTIVITY_CHANGE".equals(action)) {
            this.eszJ2B0a.dUI84().d3penA().aXYSYCVY("NetworkBroadcastReceiver received unknown action", action);
            return;
        }
        boolean zMK94T = this.eszJ2B0a.ajI4U().mK94T();
        if (this.eLbhX59K != zMK94T) {
            this.eLbhX59K = zMK94T;
            this.eszJ2B0a.qLLw0g().nyeBEo(new GOAYge(this, zMK94T));
        }
    }
}
