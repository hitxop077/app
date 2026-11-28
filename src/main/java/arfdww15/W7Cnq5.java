package arfdww15;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class W7Cnq5 {
    public static final Map yxejkub = new HashMap();
    public final Ctz0A aXYSYCVY;
    public boolean dUI84;
    public final Context eszJ2B0a;
    public final Intent oZ7qYn;
    public ServiceConnection q1ORKN;
    public IInterface uTIfLNK0;
    public final fe6rs.NUIvmoc uYRSwDm;
    public final List zDWsfFRp = new ArrayList();
    public final Set ivfTYNl = new HashSet();
    public final Object osx7Pl0E = new Object();
    public final IBinder.DeathRecipient zPJpxWz = new IBinder.DeathRecipient() { // from class: arfdww15.HUwff
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            W7Cnq5.zPJpxWz(this.eszJ2B0a);
        }
    };
    public final AtomicInteger qLLw0g = new AtomicInteger(0);
    public final String eLbhX59K = "SplitInstallService";
    public final WeakReference rjljd6i = new WeakReference(null);

    public W7Cnq5(Context context, Ctz0A ctz0A, String str, Intent intent, fe6rs.NUIvmoc nUIvmoc, AAnYcst aAnYcst) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = ctz0A;
        this.oZ7qYn = intent;
        this.uYRSwDm = nUIvmoc;
    }

    public static /* bridge */ /* synthetic */ void jAM6dcNA(W7Cnq5 w7Cnq5) {
        w7Cnq5.aXYSYCVY.zDWsfFRp("unlinkToDeath", new Object[0]);
        w7Cnq5.uTIfLNK0.asBinder().unlinkToDeath(w7Cnq5.zPJpxWz, 0);
    }

    public static /* bridge */ /* synthetic */ void mTWLV(W7Cnq5 w7Cnq5, OhhnIqrf ohhnIqrf) {
        if (w7Cnq5.uTIfLNK0 != null || w7Cnq5.dUI84) {
            if (!w7Cnq5.dUI84) {
                ohhnIqrf.run();
                return;
            } else {
                w7Cnq5.aXYSYCVY.zDWsfFRp("Waiting to bind to the service.", new Object[0]);
                w7Cnq5.zDWsfFRp.add(ohhnIqrf);
                return;
            }
        }
        w7Cnq5.aXYSYCVY.zDWsfFRp("Initiate binding to the service.", new Object[0]);
        w7Cnq5.zDWsfFRp.add(ohhnIqrf);
        XbU7b xbU7b = new XbU7b(w7Cnq5, null);
        w7Cnq5.q1ORKN = xbU7b;
        w7Cnq5.dUI84 = true;
        if (w7Cnq5.eszJ2B0a.bindService(w7Cnq5.oZ7qYn, xbU7b, 1)) {
            return;
        }
        w7Cnq5.aXYSYCVY.zDWsfFRp("Failed to bind to the service.", new Object[0]);
        w7Cnq5.dUI84 = false;
        Iterator it2 = w7Cnq5.zDWsfFRp.iterator();
        while (it2.hasNext()) {
            ((OhhnIqrf) it2.next()).aXYSYCVY(new GU39Hcg());
        }
        w7Cnq5.zDWsfFRp.clear();
    }

    public static /* bridge */ /* synthetic */ void rJCQt16(W7Cnq5 w7Cnq5) {
        w7Cnq5.aXYSYCVY.zDWsfFRp("linkToDeath", new Object[0]);
        try {
            w7Cnq5.uTIfLNK0.asBinder().linkToDeath(w7Cnq5.zPJpxWz, 0);
        } catch (RemoteException e10) {
            w7Cnq5.aXYSYCVY.eLbhX59K(e10, "linkToDeath failed", new Object[0]);
        }
    }

    public static /* bridge */ /* synthetic */ void uYRSwDm(final W7Cnq5 w7Cnq5, final a4dh7ol.HicDZW hicDZW) {
        w7Cnq5.ivfTYNl.add(hicDZW);
        hicDZW.eszJ2B0a().addOnCompleteListener(new OnCompleteListener() { // from class: arfdww15.MCUSO
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.njNibPNp.oyaOvpOs(hicDZW, task);
            }
        });
    }

    public static /* synthetic */ void zPJpxWz(W7Cnq5 w7Cnq5) {
        w7Cnq5.aXYSYCVY.zDWsfFRp("reportBinderDeath", new Object[0]);
        android.support.v4.media.MY3jR.eszJ2B0a(w7Cnq5.rjljd6i.get());
        w7Cnq5.aXYSYCVY.zDWsfFRp("%s : Binder has died.", w7Cnq5.eLbhX59K);
        Iterator it2 = w7Cnq5.zDWsfFRp.iterator();
        while (it2.hasNext()) {
            ((OhhnIqrf) it2.next()).aXYSYCVY(w7Cnq5.bsO5Vo());
        }
        w7Cnq5.zDWsfFRp.clear();
        synchronized (w7Cnq5.osx7Pl0E) {
            w7Cnq5.sMxPLer();
        }
    }

    public final RemoteException bsO5Vo() {
        return new RemoteException(String.valueOf(this.eLbhX59K).concat(" : Binder has died."));
    }

    public final Handler eLbhX59K() {
        Handler handler;
        Map map = yxejkub;
        synchronized (map) {
            try {
                if (!map.containsKey(this.eLbhX59K)) {
                    HandlerThread handlerThread = new HandlerThread(this.eLbhX59K, 10);
                    handlerThread.start();
                    map.put(this.eLbhX59K, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(this.eLbhX59K);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return handler;
    }

    public final IInterface ivfTYNl() {
        return this.uTIfLNK0;
    }

    public final void n84TFkA9(a4dh7ol.HicDZW hicDZW) {
        synchronized (this.osx7Pl0E) {
            this.ivfTYNl.remove(hicDZW);
        }
        eLbhX59K().post(new ANa7XE(this));
    }

    public final /* synthetic */ void oyaOvpOs(a4dh7ol.HicDZW hicDZW, Task task) {
        synchronized (this.osx7Pl0E) {
            this.ivfTYNl.remove(hicDZW);
        }
    }

    public final void rtsRj(OhhnIqrf ohhnIqrf, a4dh7ol.HicDZW hicDZW) {
        eLbhX59K().post(new LzHtV(this, ohhnIqrf.eszJ2B0a(), hicDZW, ohhnIqrf));
    }

    public final void sMxPLer() {
        Iterator it2 = this.ivfTYNl.iterator();
        while (it2.hasNext()) {
            ((a4dh7ol.HicDZW) it2.next()).zDWsfFRp(bsO5Vo());
        }
        this.ivfTYNl.clear();
    }
}
