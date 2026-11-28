package com.google.android.play.integrity.internal;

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
import tggxc6x.FzJ.qYkcJkCHDCbfS;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class XbU7b {
    public static final Map yxejkub = new HashMap();
    public final FsJiNjAN aXYSYCVY;
    public boolean dUI84;
    public final String eLbhX59K;
    public final Context eszJ2B0a;
    public final Intent oZ7qYn;
    public final ZnYtB8l rjljd6i;
    public ServiceConnection uTIfLNK0;
    public IInterface uYRSwDm;
    public final List zDWsfFRp = new ArrayList();
    public final Set ivfTYNl = new HashSet();
    public final Object osx7Pl0E = new Object();
    public final IBinder.DeathRecipient qLLw0g = new IBinder.DeathRecipient() { // from class: com.google.android.play.integrity.internal.ECK8f
        @Override // android.os.IBinder.DeathRecipient
        public final void binderDied() {
            XbU7b.qLLw0g(this.eszJ2B0a);
        }
    };
    public final AtomicInteger q1ORKN = new AtomicInteger(0);
    public final WeakReference zPJpxWz = new WeakReference(null);

    public XbU7b(Context context, FsJiNjAN fsJiNjAN, String str, Intent intent, ZnYtB8l znYtB8l, VX4rr vX4rr) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = fsJiNjAN;
        this.eLbhX59K = str;
        this.oZ7qYn = intent;
        this.rjljd6i = znYtB8l;
    }

    public static /* bridge */ /* synthetic */ void mTWLV(final XbU7b xbU7b, final a4dh7ol.HicDZW hicDZW) {
        xbU7b.ivfTYNl.add(hicDZW);
        hicDZW.eszJ2B0a().addOnCompleteListener(new OnCompleteListener() { // from class: com.google.android.play.integrity.internal.ZTkvew3
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                XbU7b.q1ORKN(this.njNibPNp, hicDZW, task);
            }
        });
    }

    public static /* bridge */ /* synthetic */ void oyaOvpOs(XbU7b xbU7b) {
        xbU7b.aXYSYCVY.zDWsfFRp("unlinkToDeath", new Object[0]);
        xbU7b.uYRSwDm.asBinder().unlinkToDeath(xbU7b.qLLw0g, 0);
    }

    public static /* synthetic */ void q1ORKN(XbU7b xbU7b, a4dh7ol.HicDZW hicDZW, Task task) {
        synchronized (xbU7b.osx7Pl0E) {
            xbU7b.ivfTYNl.remove(hicDZW);
        }
    }

    public static /* synthetic */ void qLLw0g(XbU7b xbU7b) {
        FsJiNjAN fsJiNjAN = xbU7b.aXYSYCVY;
        fsJiNjAN.zDWsfFRp("reportBinderDeath", new Object[0]);
        android.support.v4.media.MY3jR.eszJ2B0a(xbU7b.zPJpxWz.get());
        fsJiNjAN.zDWsfFRp("%s : Binder has died.", xbU7b.eLbhX59K);
        List list = xbU7b.zDWsfFRp;
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ((Kuh1mAB7) it2.next()).eszJ2B0a(xbU7b.sMxPLer());
        }
        list.clear();
        synchronized (xbU7b.osx7Pl0E) {
            xbU7b.c1pvtY();
        }
    }

    public static /* bridge */ /* synthetic */ void rtsRj(XbU7b xbU7b) {
        xbU7b.aXYSYCVY.zDWsfFRp("linkToDeath", new Object[0]);
        try {
            xbU7b.uYRSwDm.asBinder().linkToDeath(xbU7b.qLLw0g, 0);
        } catch (RemoteException e10) {
            xbU7b.aXYSYCVY.eLbhX59K(e10, "linkToDeath failed", new Object[0]);
        }
    }

    public final void bsO5Vo(a4dh7ol.HicDZW hicDZW) {
        synchronized (this.osx7Pl0E) {
            this.ivfTYNl.remove(hicDZW);
        }
        eLbhX59K().post(new AL02fFI(this));
    }

    public final void c1pvtY() {
        Set set = this.ivfTYNl;
        Iterator it2 = set.iterator();
        while (it2.hasNext()) {
            ((a4dh7ol.HicDZW) it2.next()).zDWsfFRp(sMxPLer());
        }
        set.clear();
    }

    public final Handler eLbhX59K() {
        Handler handler;
        Map map = yxejkub;
        synchronized (map) {
            try {
                String str = this.eLbhX59K;
                if (!map.containsKey(str)) {
                    HandlerThread handlerThread = new HandlerThread(str, 10);
                    handlerThread.start();
                    map.put(str, new Handler(handlerThread.getLooper()));
                }
                handler = (Handler) map.get(str);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return handler;
    }

    public final IInterface ivfTYNl() {
        return this.uYRSwDm;
    }

    public final void n84TFkA9(Kuh1mAB7 kuh1mAB7, a4dh7ol.HicDZW hicDZW) {
        eLbhX59K().post(new ZQB7k(this, kuh1mAB7.eLbhX59K(), hicDZW, kuh1mAB7));
    }

    public final RemoteException sMxPLer() {
        return new RemoteException(String.valueOf(this.eLbhX59K).concat(" : Binder has died."));
    }

    public static /* bridge */ /* synthetic */ void jAM6dcNA(XbU7b xbU7b, Kuh1mAB7 kuh1mAB7) {
        if (xbU7b.uYRSwDm != null || xbU7b.dUI84) {
            if (!xbU7b.dUI84) {
                kuh1mAB7.run();
                return;
            }
            xbU7b.aXYSYCVY.zDWsfFRp(qYkcJkCHDCbfS.SwxUYYvlzqguL, new Object[0]);
            xbU7b.zDWsfFRp.add(kuh1mAB7);
            return;
        }
        FsJiNjAN fsJiNjAN = xbU7b.aXYSYCVY;
        fsJiNjAN.zDWsfFRp("Initiate binding to the service.", new Object[0]);
        List list = xbU7b.zDWsfFRp;
        list.add(kuh1mAB7);
        LNd998w lNd998w = new LNd998w(xbU7b, null);
        xbU7b.uTIfLNK0 = lNd998w;
        xbU7b.dUI84 = true;
        if (xbU7b.eszJ2B0a.bindService(xbU7b.oZ7qYn, lNd998w, 1)) {
            return;
        }
        fsJiNjAN.zDWsfFRp("Failed to bind to the service.", new Object[0]);
        xbU7b.dUI84 = false;
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ((Kuh1mAB7) it2.next()).eszJ2B0a(new W7Cnq5());
        }
        list.clear();
    }
}
