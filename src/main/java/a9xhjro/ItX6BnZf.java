package a9xhjro;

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
/* JADX INFO: loaded from: classes.dex */
public final class ItX6BnZf {
    public static final Map yxejkub = new HashMap();
    public final O5Z56VT6 aXYSYCVY;
    public boolean dUI84;
    public final Context eszJ2B0a;
    public final Intent oZ7qYn;
    public ServiceConnection q1ORKN;
    public IInterface uTIfLNK0;
    public final com.google.android.play.core.appupdate.Gyx10a uYRSwDm;
    public final List zDWsfFRp = new ArrayList();
    public final Set ivfTYNl = new HashSet();
    public final Object osx7Pl0E = new Object();
    public final IBinder.DeathRecipient zPJpxWz = new IBinder.DeathRecipient() { // from class: a9xhjro.Jg4Z0Io9
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            ItX6BnZf.zPJpxWz(this.eszJ2B0a);
        }
    };
    public final AtomicInteger qLLw0g = new AtomicInteger(0);
    public final String eLbhX59K = "AppUpdateService";
    public final WeakReference rjljd6i = new WeakReference(null);

    public ItX6BnZf(Context context, O5Z56VT6 o5z56vt6, String str, Intent intent, com.google.android.play.core.appupdate.Gyx10a gyx10a, LksRT6 lksRT6) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = o5z56vt6;
        this.oZ7qYn = intent;
        this.uYRSwDm = gyx10a;
    }

    public static /* bridge */ /* synthetic */ void jAM6dcNA(ItX6BnZf itX6BnZf) {
        itX6BnZf.aXYSYCVY.zDWsfFRp("unlinkToDeath", new Object[0]);
        itX6BnZf.uTIfLNK0.asBinder().unlinkToDeath(itX6BnZf.zPJpxWz, 0);
    }

    public static /* bridge */ /* synthetic */ void mTWLV(ItX6BnZf itX6BnZf, AXWzg4r aXWzg4r) {
        if (itX6BnZf.uTIfLNK0 != null || itX6BnZf.dUI84) {
            if (!itX6BnZf.dUI84) {
                aXWzg4r.run();
                return;
            } else {
                itX6BnZf.aXYSYCVY.zDWsfFRp("Waiting to bind to the service.", new Object[0]);
                itX6BnZf.zDWsfFRp.add(aXWzg4r);
                return;
            }
        }
        itX6BnZf.aXYSYCVY.zDWsfFRp("Initiate binding to the service.", new Object[0]);
        itX6BnZf.zDWsfFRp.add(aXWzg4r);
        AliKj1I aliKj1I = new AliKj1I(itX6BnZf, null);
        itX6BnZf.q1ORKN = aliKj1I;
        itX6BnZf.dUI84 = true;
        if (itX6BnZf.eszJ2B0a.bindService(itX6BnZf.oZ7qYn, aliKj1I, 1)) {
            return;
        }
        itX6BnZf.aXYSYCVY.zDWsfFRp("Failed to bind to the service.", new Object[0]);
        itX6BnZf.dUI84 = false;
        Iterator it2 = itX6BnZf.zDWsfFRp.iterator();
        while (it2.hasNext()) {
            ((AXWzg4r) it2.next()).eLbhX59K(new GMtmhHQ());
        }
        itX6BnZf.zDWsfFRp.clear();
    }

    public static /* bridge */ /* synthetic */ void rJCQt16(ItX6BnZf itX6BnZf) {
        itX6BnZf.aXYSYCVY.zDWsfFRp("linkToDeath", new Object[0]);
        try {
            itX6BnZf.uTIfLNK0.asBinder().linkToDeath(itX6BnZf.zPJpxWz, 0);
        } catch (RemoteException e10) {
            itX6BnZf.aXYSYCVY.eLbhX59K(e10, "linkToDeath failed", new Object[0]);
        }
    }

    public static /* bridge */ /* synthetic */ void uYRSwDm(final ItX6BnZf itX6BnZf, final a4dh7ol.HicDZW hicDZW) {
        itX6BnZf.ivfTYNl.add(hicDZW);
        hicDZW.eszJ2B0a().addOnCompleteListener(new OnCompleteListener() { // from class: a9xhjro.JmXmcSi
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.njNibPNp.oyaOvpOs(hicDZW, task);
            }
        });
    }

    public static /* synthetic */ void zPJpxWz(ItX6BnZf itX6BnZf) {
        itX6BnZf.aXYSYCVY.zDWsfFRp("reportBinderDeath", new Object[0]);
        android.support.v4.media.MY3jR.eszJ2B0a(itX6BnZf.rjljd6i.get());
        itX6BnZf.aXYSYCVY.zDWsfFRp("%s : Binder has died.", itX6BnZf.eLbhX59K);
        Iterator it2 = itX6BnZf.zDWsfFRp.iterator();
        while (it2.hasNext()) {
            ((AXWzg4r) it2.next()).eLbhX59K(itX6BnZf.bsO5Vo());
        }
        itX6BnZf.zDWsfFRp.clear();
        synchronized (itX6BnZf.osx7Pl0E) {
            itX6BnZf.sMxPLer();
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
        eLbhX59K().post(new H8UuVVi(this));
    }

    public final /* synthetic */ void oyaOvpOs(a4dh7ol.HicDZW hicDZW, Task task) {
        synchronized (this.osx7Pl0E) {
            this.ivfTYNl.remove(hicDZW);
        }
    }

    public final void rtsRj(AXWzg4r aXWzg4r, a4dh7ol.HicDZW hicDZW) {
        eLbhX59K().post(new XR9Xco(this, aXWzg4r.aXYSYCVY(), hicDZW, aXWzg4r));
    }

    public final void sMxPLer() {
        Iterator it2 = this.ivfTYNl.iterator();
        while (it2.hasNext()) {
            ((a4dh7ol.HicDZW) it2.next()).zDWsfFRp(bsO5Vo());
        }
        this.ivfTYNl.clear();
    }
}
