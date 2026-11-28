package f5zilcb;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.StrictMode;
import com.google.android.gms.common.ConnectionResult;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class FtRxP0tp implements ServiceConnection, ROakya {
    public ComponentName fdmP9GD;
    public boolean gmzPK;
    public final Map njNibPNp;
    public int vo5p9AUA;
    public final /* synthetic */ VaiTyLF vskcqLTQ;
    public final KpPYc30 xINpNt2d;
    public IBinder zYD7SXW6;

    public FtRxP0tp(VaiTyLF vaiTyLF, KpPYc30 kpPYc30) {
        Objects.requireNonNull(vaiTyLF);
        this.vskcqLTQ = vaiTyLF;
        this.xINpNt2d = kpPYc30;
        this.njNibPNp = new HashMap();
        this.vo5p9AUA = 2;
    }

    public final void aXYSYCVY(ServiceConnection serviceConnection, ServiceConnection serviceConnection2, String str) {
        this.njNibPNp.put(serviceConnection, serviceConnection2);
    }

    public final boolean dUI84() {
        return this.njNibPNp.isEmpty();
    }

    public final void eLbhX59K(ServiceConnection serviceConnection, String str) {
        this.njNibPNp.remove(serviceConnection);
    }

    public final void eszJ2B0a(String str) {
        KpPYc30 kpPYc30 = this.xINpNt2d;
        VaiTyLF vaiTyLF = this.vskcqLTQ;
        vaiTyLF.oZ7qYn().removeMessages(1, kpPYc30);
        vaiTyLF.rjljd6i().eLbhX59K(vaiTyLF.dUI84(), this);
        this.gmzPK = false;
        this.vo5p9AUA = 2;
    }

    public final int ivfTYNl() {
        return this.vo5p9AUA;
    }

    public final IBinder oZ7qYn() {
        return this.zYD7SXW6;
    }

    @Override // android.content.ServiceConnection
    public final void onBindingDied(ComponentName componentName) {
        onServiceDisconnected(componentName);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        VaiTyLF vaiTyLF = this.vskcqLTQ;
        synchronized (vaiTyLF.osx7Pl0E()) {
            try {
                vaiTyLF.oZ7qYn().removeMessages(1, this.xINpNt2d);
                this.zYD7SXW6 = iBinder;
                this.fdmP9GD = componentName;
                Iterator it2 = this.njNibPNp.values().iterator();
                while (it2.hasNext()) {
                    ((ServiceConnection) it2.next()).onServiceConnected(componentName, iBinder);
                }
                this.vo5p9AUA = 1;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        VaiTyLF vaiTyLF = this.vskcqLTQ;
        synchronized (vaiTyLF.osx7Pl0E()) {
            try {
                vaiTyLF.oZ7qYn().removeMessages(1, this.xINpNt2d);
                this.zYD7SXW6 = null;
                this.fdmP9GD = componentName;
                Iterator it2 = this.njNibPNp.values().iterator();
                while (it2.hasNext()) {
                    ((ServiceConnection) it2.next()).onServiceDisconnected(componentName);
                }
                this.vo5p9AUA = 2;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean osx7Pl0E(ServiceConnection serviceConnection) {
        return this.njNibPNp.containsKey(serviceConnection);
    }

    public final ComponentName rjljd6i() {
        return this.fdmP9GD;
    }

    public final boolean zDWsfFRp() {
        return this.gmzPK;
    }

    public final /* synthetic */ ConnectionResult zPJpxWz(String str, Executor executor) throws Throwable {
        try {
            Intent intentEszJ2B0a = ZQB7k.eszJ2B0a(this.vskcqLTQ.dUI84(), this.xINpNt2d);
            this.vo5p9AUA = 3;
            StrictMode.VmPolicy vmPolicyEszJ2B0a = an89d.H8UuVVi.eszJ2B0a();
            try {
                VaiTyLF vaiTyLF = this.vskcqLTQ;
                e6fh2.AAnYcst aAnYcstRjljd6i = vaiTyLF.rjljd6i();
                Context contextDUI84 = vaiTyLF.dUI84();
                KpPYc30 kpPYc30 = this.xINpNt2d;
                try {
                    boolean zZDWsfFRp = aAnYcstRjljd6i.zDWsfFRp(contextDUI84, str, intentEszJ2B0a, this, 4225, executor);
                    this.gmzPK = zZDWsfFRp;
                    if (zZDWsfFRp) {
                        vaiTyLF.oZ7qYn().sendMessageDelayed(vaiTyLF.oZ7qYn().obtainMessage(1, kpPYc30), vaiTyLF.zPJpxWz());
                        ConnectionResult connectionResult = ConnectionResult.fdmP9GD;
                        StrictMode.setVmPolicy(vmPolicyEszJ2B0a);
                        return connectionResult;
                    }
                    this.vo5p9AUA = 2;
                    try {
                        vaiTyLF.rjljd6i().eLbhX59K(vaiTyLF.dUI84(), this);
                    } catch (IllegalArgumentException unused) {
                    }
                    ConnectionResult connectionResult2 = new ConnectionResult(16);
                    StrictMode.setVmPolicy(vmPolicyEszJ2B0a);
                    return connectionResult2;
                } catch (Throwable th2) {
                    th = th2;
                    Throwable th3 = th;
                    StrictMode.setVmPolicy(vmPolicyEszJ2B0a);
                    throw th3;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (ECK8f e10) {
            return e10.zza;
        }
    }
}
