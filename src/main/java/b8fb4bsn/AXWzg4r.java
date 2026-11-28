package b8fb4bsn;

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
public final class AXWzg4r {
    public static final Map yxejkub = new HashMap();
    public final HicDZW aXYSYCVY;
    public boolean dUI84;
    public final Context eszJ2B0a;
    public final Intent oZ7qYn;
    public ServiceConnection q1ORKN;
    public IInterface uTIfLNK0;
    public final com.google.android.play.core.review.XbU7b uYRSwDm;
    public final List zDWsfFRp = new ArrayList();
    public final Set ivfTYNl = new HashSet();
    public final Object osx7Pl0E = new Object();
    public final IBinder.DeathRecipient zPJpxWz = new IBinder.DeathRecipient() { // from class: b8fb4bsn.Bv3FS
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            AXWzg4r.oZ7qYn(this.eszJ2B0a);
        }
    };
    public final AtomicInteger qLLw0g = new AtomicInteger(0);
    public final String eLbhX59K = "com.google.android.finsky.inappreviewservice.InAppReviewService";
    public final WeakReference rjljd6i = new WeakReference(null);

    public AXWzg4r(Context context, HicDZW hicDZW, String str, Intent intent, com.google.android.play.core.review.XbU7b xbU7b, U080F u080f, byte[] bArr) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = hicDZW;
        this.oZ7qYn = intent;
        this.uYRSwDm = xbU7b;
    }

    public static /* synthetic */ void oZ7qYn(AXWzg4r aXWzg4r) {
        aXWzg4r.aXYSYCVY.zDWsfFRp("reportBinderDeath", new Object[0]);
        android.support.v4.media.MY3jR.eszJ2B0a(aXWzg4r.rjljd6i.get());
        aXWzg4r.aXYSYCVY.zDWsfFRp("%s : Binder has died.", aXWzg4r.eLbhX59K);
        Iterator it2 = aXWzg4r.zDWsfFRp.iterator();
        while (it2.hasNext()) {
            ((JQAVH) it2.next()).eLbhX59K(aXWzg4r.rtsRj());
        }
        aXWzg4r.zDWsfFRp.clear();
        aXWzg4r.oyaOvpOs();
    }

    public static /* bridge */ /* synthetic */ void uTIfLNK0(AXWzg4r aXWzg4r, JQAVH jqavh) {
        if (aXWzg4r.uTIfLNK0 != null || aXWzg4r.dUI84) {
            if (!aXWzg4r.dUI84) {
                jqavh.run();
                return;
            } else {
                aXWzg4r.aXYSYCVY.zDWsfFRp("Waiting to bind to the service.", new Object[0]);
                aXWzg4r.zDWsfFRp.add(jqavh);
                return;
            }
        }
        aXWzg4r.aXYSYCVY.zDWsfFRp("Initiate binding to the service.", new Object[0]);
        aXWzg4r.zDWsfFRp.add(jqavh);
        O5Z56VT6 o5z56vt6 = new O5Z56VT6(aXWzg4r, null);
        aXWzg4r.q1ORKN = o5z56vt6;
        aXWzg4r.dUI84 = true;
        if (aXWzg4r.eszJ2B0a.bindService(aXWzg4r.oZ7qYn, o5z56vt6, 1)) {
            return;
        }
        aXWzg4r.aXYSYCVY.zDWsfFRp("Failed to bind to the service.", new Object[0]);
        aXWzg4r.dUI84 = false;
        Iterator it2 = aXWzg4r.zDWsfFRp.iterator();
        while (it2.hasNext()) {
            ((JQAVH) it2.next()).eLbhX59K(new JmXmcSi());
        }
        aXWzg4r.zDWsfFRp.clear();
    }

    public static /* bridge */ /* synthetic */ void uYRSwDm(AXWzg4r aXWzg4r) {
        aXWzg4r.aXYSYCVY.zDWsfFRp("linkToDeath", new Object[0]);
        try {
            aXWzg4r.uTIfLNK0.asBinder().linkToDeath(aXWzg4r.zPJpxWz, 0);
        } catch (RemoteException e10) {
            aXWzg4r.aXYSYCVY.eLbhX59K(e10, "linkToDeath failed", new Object[0]);
        }
    }

    public static /* bridge */ /* synthetic */ void yxejkub(AXWzg4r aXWzg4r) {
        aXWzg4r.aXYSYCVY.zDWsfFRp("unlinkToDeath", new Object[0]);
        aXWzg4r.uTIfLNK0.asBinder().unlinkToDeath(aXWzg4r.zPJpxWz, 0);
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

    public final void jAM6dcNA(a4dh7ol.HicDZW hicDZW) {
        synchronized (this.osx7Pl0E) {
            this.ivfTYNl.remove(hicDZW);
        }
        synchronized (this.osx7Pl0E) {
            try {
                if (this.qLLw0g.get() > 0 && this.qLLw0g.decrementAndGet() > 0) {
                    this.aXYSYCVY.zDWsfFRp("Leaving the connection open for other ongoing calls.", new Object[0]);
                } else {
                    eLbhX59K().post(new SFMiYa(this));
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void mTWLV(JQAVH jqavh, final a4dh7ol.HicDZW hicDZW) {
        synchronized (this.osx7Pl0E) {
            this.ivfTYNl.add(hicDZW);
            hicDZW.eszJ2B0a().addOnCompleteListener(new OnCompleteListener() { // from class: b8fb4bsn.Lx1jI
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    this.njNibPNp.rJCQt16(hicDZW, task);
                }
            });
        }
        synchronized (this.osx7Pl0E) {
            try {
                if (this.qLLw0g.getAndIncrement() > 0) {
                    this.aXYSYCVY.eszJ2B0a("Already connected to the service.", new Object[0]);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        eLbhX59K().post(new VVpVRy(this, jqavh.aXYSYCVY(), jqavh));
    }

    public final void oyaOvpOs() {
        synchronized (this.osx7Pl0E) {
            try {
                Iterator it2 = this.ivfTYNl.iterator();
                while (it2.hasNext()) {
                    ((a4dh7ol.HicDZW) it2.next()).zDWsfFRp(rtsRj());
                }
                this.ivfTYNl.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final /* synthetic */ void rJCQt16(a4dh7ol.HicDZW hicDZW, Task task) {
        synchronized (this.osx7Pl0E) {
            this.ivfTYNl.remove(hicDZW);
        }
    }

    public final RemoteException rtsRj() {
        return new RemoteException(String.valueOf(this.eLbhX59K).concat(" : Binder has died."));
    }
}
