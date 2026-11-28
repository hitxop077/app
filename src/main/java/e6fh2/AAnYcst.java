package e6fh2;

import an89d.U080F;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import d3ujkzn.LNd998w;
import f5zilcb.ROakya;
import f5zilcb.VVpVRy;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AAnYcst {
    public static final Object aXYSYCVY = new Object();
    public static volatile AAnYcst eLbhX59K;
    public final ConcurrentHashMap eszJ2B0a = new ConcurrentHashMap();

    public static AAnYcst aXYSYCVY() {
        if (eLbhX59K == null) {
            synchronized (aXYSYCVY) {
                try {
                    if (eLbhX59K == null) {
                        eLbhX59K = new AAnYcst();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        AAnYcst aAnYcst = eLbhX59K;
        VVpVRy.uTIfLNK0(aAnYcst);
        return aAnYcst;
    }

    public static void dUI84(Context context, ServiceConnection serviceConnection) {
        try {
            context.unbindService(serviceConnection);
        } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused) {
        }
    }

    public static final boolean oZ7qYn(Context context, Intent intent, ServiceConnection serviceConnection, int i10, Executor executor) {
        if (executor == null) {
            executor = null;
        }
        return (!U080F.q1ORKN() || executor == null) ? context.bindService(intent, serviceConnection, i10) : context.bindService(intent, i10, executor, serviceConnection);
    }

    public static boolean osx7Pl0E(ServiceConnection serviceConnection) {
        return !(serviceConnection instanceof ROakya);
    }

    public void eLbhX59K(Context context, ServiceConnection serviceConnection) {
        if (osx7Pl0E(serviceConnection)) {
            ConcurrentHashMap concurrentHashMap = this.eszJ2B0a;
            if (concurrentHashMap.containsKey(serviceConnection)) {
                try {
                    dUI84(context, (ServiceConnection) concurrentHashMap.get(serviceConnection));
                    return;
                } finally {
                    this.eszJ2B0a.remove(serviceConnection);
                }
            }
        }
        dUI84(context, serviceConnection);
    }

    public boolean eszJ2B0a(Context context, Intent intent, ServiceConnection serviceConnection, int i10) {
        return ivfTYNl(context, context.getClass().getName(), intent, serviceConnection, i10, true, null);
    }

    public final boolean ivfTYNl(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i10, boolean z10, Executor executor) {
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((LNd998w.eszJ2B0a(context).eLbhX59K(packageName, 0).flags & 2097152) != 0) {
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (!osx7Pl0E(serviceConnection)) {
            return oZ7qYn(context, intent, serviceConnection, i10, executor);
        }
        ServiceConnection serviceConnection2 = (ServiceConnection) this.eszJ2B0a.putIfAbsent(serviceConnection, serviceConnection);
        if (serviceConnection2 != null && serviceConnection != serviceConnection2) {
            String.format("Duplicate binding with the same ServiceConnection: %s, %s, %s.", serviceConnection, str, intent.getAction());
        }
        try {
            boolean zOZ7qYn = oZ7qYn(context, intent, serviceConnection, i10, executor);
            if (zOZ7qYn) {
                return zOZ7qYn;
            }
            this.eszJ2B0a.remove(serviceConnection, serviceConnection);
            return false;
        } catch (Throwable th2) {
            this.eszJ2B0a.remove(serviceConnection, serviceConnection);
            throw th2;
        }
    }

    public final boolean zDWsfFRp(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i10, Executor executor) {
        return ivfTYNl(context, str, intent, serviceConnection, 4225, true, executor);
    }
}
