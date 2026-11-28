package f5zilcb;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import com.paytm.sprint.sdk.SprintConfig;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class VaiTyLF extends XbU7b {
    public final HashMap dUI84 = new HashMap();
    public final Context oZ7qYn;
    public final long q1ORKN;
    public final e6fh2.AAnYcst qLLw0g;
    public volatile Handler rjljd6i;
    public final long uTIfLNK0;
    public volatile Executor uYRSwDm;
    public final PNhZ1c zPJpxWz;

    public VaiTyLF(Context context, Looper looper, Executor executor) {
        PNhZ1c pNhZ1c = new PNhZ1c(this, null);
        this.zPJpxWz = pNhZ1c;
        this.oZ7qYn = context.getApplicationContext();
        this.rjljd6i = new com.google.android.gms.internal.common.VI3TfJlk(looper, pNhZ1c);
        this.qLLw0g = e6fh2.AAnYcst.aXYSYCVY();
        this.q1ORKN = SprintConfig.DEFAULT_CACHE_TIMEOUT;
        this.uTIfLNK0 = 300000L;
        this.uYRSwDm = executor;
    }

    public final /* synthetic */ Context dUI84() {
        return this.oZ7qYn;
    }

    @Override // f5zilcb.XbU7b
    public final ConnectionResult eLbhX59K(KpPYc30 kpPYc30, ServiceConnection serviceConnection, String str, Executor executor) {
        ConnectionResult connectionResultZPJpxWz;
        VVpVRy.uYRSwDm(serviceConnection, "ServiceConnection must not be null");
        HashMap map = this.dUI84;
        synchronized (map) {
            try {
                FtRxP0tp ftRxP0tp = (FtRxP0tp) map.get(kpPYc30);
                if (executor == null) {
                    executor = this.uYRSwDm;
                }
                if (ftRxP0tp == null) {
                    ftRxP0tp = new FtRxP0tp(this, kpPYc30);
                    ftRxP0tp.aXYSYCVY(serviceConnection, serviceConnection, str);
                    connectionResultZPJpxWz = ftRxP0tp.zPJpxWz(str, executor);
                    map.put(kpPYc30, ftRxP0tp);
                } else {
                    this.rjljd6i.removeMessages(0, kpPYc30);
                    if (ftRxP0tp.osx7Pl0E(serviceConnection)) {
                        String string = kpPYc30.toString();
                        StringBuilder sb2 = new StringBuilder(string.length() + 81);
                        sb2.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                        sb2.append(string);
                        throw new IllegalStateException(sb2.toString());
                    }
                    ftRxP0tp.aXYSYCVY(serviceConnection, serviceConnection, str);
                    int iIvfTYNl = ftRxP0tp.ivfTYNl();
                    if (iIvfTYNl == 1) {
                        serviceConnection.onServiceConnected(ftRxP0tp.rjljd6i(), ftRxP0tp.oZ7qYn());
                    } else if (iIvfTYNl == 2) {
                        connectionResultZPJpxWz = ftRxP0tp.zPJpxWz(str, executor);
                    }
                    connectionResultZPJpxWz = null;
                }
                if (ftRxP0tp.zDWsfFRp()) {
                    return ConnectionResult.fdmP9GD;
                }
                if (connectionResultZPJpxWz == null) {
                    connectionResultZPJpxWz = new ConnectionResult(-1);
                }
                return connectionResultZPJpxWz;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // f5zilcb.XbU7b
    public final void ivfTYNl(KpPYc30 kpPYc30, ServiceConnection serviceConnection, String str) {
        VVpVRy.uYRSwDm(serviceConnection, "ServiceConnection must not be null");
        HashMap map = this.dUI84;
        synchronized (map) {
            try {
                FtRxP0tp ftRxP0tp = (FtRxP0tp) map.get(kpPYc30);
                if (ftRxP0tp == null) {
                    String string = kpPYc30.toString();
                    StringBuilder sb2 = new StringBuilder(string.length() + 50);
                    sb2.append("Nonexistent connection status for service config: ");
                    sb2.append(string);
                    throw new IllegalStateException(sb2.toString());
                }
                if (!ftRxP0tp.osx7Pl0E(serviceConnection)) {
                    String string2 = kpPYc30.toString();
                    StringBuilder sb3 = new StringBuilder(string2.length() + 76);
                    sb3.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                    sb3.append(string2);
                    throw new IllegalStateException(sb3.toString());
                }
                ftRxP0tp.eLbhX59K(serviceConnection, str);
                if (ftRxP0tp.dUI84()) {
                    this.rjljd6i.sendMessageDelayed(this.rjljd6i.obtainMessage(0, kpPYc30), this.q1ORKN);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final /* synthetic */ Handler oZ7qYn() {
        return this.rjljd6i;
    }

    public final /* synthetic */ HashMap osx7Pl0E() {
        return this.dUI84;
    }

    public final /* synthetic */ e6fh2.AAnYcst rjljd6i() {
        return this.qLLw0g;
    }

    public final /* synthetic */ long zPJpxWz() {
        return this.uTIfLNK0;
    }
}
