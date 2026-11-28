package ap6shhu;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class JmXmcSi implements ServiceConnection {
    public final /* synthetic */ IMpOqqn fdmP9GD;
    public Jg4Z0Io9 gmzPK;
    public int njNibPNp = 0;
    public final Messenger vo5p9AUA = new Messenger(new scaupg1.XbU7b(Looper.getMainLooper(), new Handler.Callback() { // from class: ap6shhu.NUIvmoc
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            int i10 = message.arg1;
            Log.isLoggable("MessengerIpcClient", 3);
            JmXmcSi jmXmcSi = this.njNibPNp;
            synchronized (jmXmcSi) {
                try {
                    H8UuVVi h8UuVVi = (H8UuVVi) jmXmcSi.xINpNt2d.get(i10);
                    if (h8UuVVi == null) {
                        return true;
                    }
                    jmXmcSi.xINpNt2d.remove(i10);
                    jmXmcSi.osx7Pl0E();
                    Bundle data = message.getData();
                    if (data.getBoolean("unsupported", false)) {
                        h8UuVVi.eLbhX59K(new LksRT6(4, "Not supported by GmsCore", null));
                        return true;
                    }
                    h8UuVVi.eszJ2B0a(data);
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }));
    public final Queue zYD7SXW6 = new ArrayDeque();
    public final SparseArray xINpNt2d = new SparseArray();

    public /* synthetic */ JmXmcSi(IMpOqqn iMpOqqn, AXWzg4r aXWzg4r) {
        this.fdmP9GD = iMpOqqn;
    }

    public final synchronized void aXYSYCVY(int i10, String str, Throwable th2) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                "Disconnected: ".concat(String.valueOf(str));
            }
            int i11 = this.njNibPNp;
            if (i11 == 0) {
                throw new IllegalStateException();
            }
            if (i11 != 1 && i11 != 2) {
                if (i11 != 3) {
                    return;
                }
                this.njNibPNp = 4;
                return;
            }
            Log.isLoggable("MessengerIpcClient", 2);
            this.njNibPNp = 4;
            e6fh2.AAnYcst.aXYSYCVY().eLbhX59K(this.fdmP9GD.eszJ2B0a, this);
            LksRT6 lksRT6 = new LksRT6(i10, str, th2);
            Iterator it2 = this.zYD7SXW6.iterator();
            while (it2.hasNext()) {
                ((H8UuVVi) it2.next()).eLbhX59K(lksRT6);
            }
            this.zYD7SXW6.clear();
            for (int i12 = 0; i12 < this.xINpNt2d.size(); i12++) {
                ((H8UuVVi) this.xINpNt2d.valueAt(i12)).eLbhX59K(lksRT6);
            }
            this.xINpNt2d.clear();
        } catch (Throwable th3) {
            throw th3;
        }
    }

    public final synchronized boolean dUI84(H8UuVVi h8UuVVi) {
        int i10 = this.njNibPNp;
        if (i10 != 0) {
            if (i10 == 1) {
                this.zYD7SXW6.add(h8UuVVi);
                return true;
            }
            if (i10 != 2) {
                return false;
            }
            this.zYD7SXW6.add(h8UuVVi);
            eLbhX59K();
            return true;
        }
        this.zYD7SXW6.add(h8UuVVi);
        f5zilcb.VVpVRy.rJCQt16(this.njNibPNp == 0);
        Log.isLoggable("MessengerIpcClient", 2);
        this.njNibPNp = 1;
        Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
        intent.setPackage("com.google.android.gms");
        try {
            if (e6fh2.AAnYcst.aXYSYCVY().eszJ2B0a(this.fdmP9GD.eszJ2B0a, intent, this, 1)) {
                this.fdmP9GD.aXYSYCVY.schedule(new Runnable() { // from class: ap6shhu.VI3TfJlk
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.njNibPNp.zDWsfFRp();
                    }
                }, 30L, TimeUnit.SECONDS);
            } else {
                eszJ2B0a(0, "Unable to bind to service");
            }
        } catch (SecurityException e10) {
            aXYSYCVY(0, "Unable to bind to service", e10);
        }
        return true;
    }

    public final void eLbhX59K() {
        this.fdmP9GD.aXYSYCVY.execute(new Runnable() { // from class: ap6shhu.U080F
            @Override // java.lang.Runnable
            public final void run() {
                final H8UuVVi h8UuVVi;
                while (true) {
                    final JmXmcSi jmXmcSi = this.njNibPNp;
                    synchronized (jmXmcSi) {
                        try {
                            if (jmXmcSi.njNibPNp != 2) {
                                return;
                            }
                            if (jmXmcSi.zYD7SXW6.isEmpty()) {
                                jmXmcSi.osx7Pl0E();
                                return;
                            } else {
                                h8UuVVi = (H8UuVVi) jmXmcSi.zYD7SXW6.poll();
                                jmXmcSi.xINpNt2d.put(h8UuVVi.eszJ2B0a, h8UuVVi);
                                jmXmcSi.fdmP9GD.aXYSYCVY.schedule(new Runnable() { // from class: ap6shhu.O5Z56VT6
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        jmXmcSi.ivfTYNl(h8UuVVi.eszJ2B0a);
                                    }
                                }, 30L, TimeUnit.SECONDS);
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    if (Log.isLoggable("MessengerIpcClient", 3)) {
                        "Sending ".concat(String.valueOf(h8UuVVi));
                    }
                    IMpOqqn iMpOqqn = jmXmcSi.fdmP9GD;
                    Messenger messenger = jmXmcSi.vo5p9AUA;
                    int i10 = h8UuVVi.eLbhX59K;
                    Context context = iMpOqqn.eszJ2B0a;
                    Message messageObtain = Message.obtain();
                    messageObtain.what = i10;
                    messageObtain.arg1 = h8UuVVi.eszJ2B0a;
                    messageObtain.replyTo = messenger;
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("oneWay", h8UuVVi.aXYSYCVY());
                    bundle.putString("pkg", context.getPackageName());
                    bundle.putBundle("data", h8UuVVi.zDWsfFRp);
                    messageObtain.setData(bundle);
                    try {
                        jmXmcSi.gmzPK.eszJ2B0a(messageObtain);
                    } catch (RemoteException e10) {
                        jmXmcSi.eszJ2B0a(2, e10.getMessage());
                    }
                }
            }
        });
    }

    public final synchronized void eszJ2B0a(int i10, String str) {
        aXYSYCVY(i10, str, null);
    }

    public final synchronized void ivfTYNl(int i10) {
        H8UuVVi h8UuVVi = (H8UuVVi) this.xINpNt2d.get(i10);
        if (h8UuVVi != null) {
            this.xINpNt2d.remove(i10);
            h8UuVVi.eLbhX59K(new LksRT6(3, "Timed out waiting for response", null));
            osx7Pl0E();
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
        Log.isLoggable("MessengerIpcClient", 2);
        this.fdmP9GD.aXYSYCVY.execute(new Runnable() { // from class: ap6shhu.SFMiYa
            @Override // java.lang.Runnable
            public final void run() {
                JmXmcSi jmXmcSi = this.njNibPNp;
                IBinder iBinder2 = iBinder;
                synchronized (jmXmcSi) {
                    if (iBinder2 == null) {
                        jmXmcSi.eszJ2B0a(0, "Null service connection");
                        return;
                    }
                    try {
                        jmXmcSi.gmzPK = new Jg4Z0Io9(iBinder2);
                        jmXmcSi.njNibPNp = 2;
                        jmXmcSi.eLbhX59K();
                    } catch (RemoteException e10) {
                        jmXmcSi.eszJ2B0a(0, e10.getMessage());
                    }
                }
            }
        });
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        Log.isLoggable("MessengerIpcClient", 2);
        this.fdmP9GD.aXYSYCVY.execute(new Runnable() { // from class: ap6shhu.Gyx10a
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.eszJ2B0a(2, "Service disconnected");
            }
        });
    }

    public final synchronized void osx7Pl0E() {
        if (this.njNibPNp == 2 && this.zYD7SXW6.isEmpty() && this.xINpNt2d.size() == 0) {
            Log.isLoggable("MessengerIpcClient", 2);
            this.njNibPNp = 3;
            e6fh2.AAnYcst.aXYSYCVY().eLbhX59K(this.fdmP9GD.eszJ2B0a, this);
        }
    }

    public final synchronized void zDWsfFRp() {
        if (this.njNibPNp == 1) {
            eszJ2B0a(1, "Timed out while binding");
        }
    }
}
