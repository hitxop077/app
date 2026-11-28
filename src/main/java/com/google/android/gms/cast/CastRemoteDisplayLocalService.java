package com.google.android.gms.cast;

import an89d.U080F;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.support.v4.media.MY3jR;
import android.view.Display;
import androidx.mediarouter.media.W7Cnq5;
import dklu2j7.ItX6BnZf;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import mo6arccs.AAnYcst;
import pdtz1zs.Bv3FS;
import pdtz1zs.GU39Hcg;
import pdtz1zs.LNd998w;
import pdtz1zs.SFMiYa;
import pdtz1zs.VI3TfJlk;
import pdtz1zs.VVpVRy;
import t3jmd7k.AliKj1I;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public abstract class CastRemoteDisplayLocalService extends Service {
    public static CastRemoteDisplayLocalService lw3QOa;
    public W7Cnq5 dNE3s;
    public Context fdmP9GD;
    public Notification gmzPK;
    public String njNibPNp;
    public Handler pz7TsV;
    public WeakReference vo5p9AUA;
    public ServiceConnection vskcqLTQ;
    public Display xINpNt2d;
    public CastDevice zYD7SXW6;
    public LNd998w zigsCJW;
    public static final AAnYcst xnFvJEz = new AAnYcst("CastRDLocalService");
    public static final int cOkM2 = pdtz1zs.W7Cnq5.cast_notification_id;
    public static final Object sRtu3PUY = new Object();
    public static AtomicBoolean ytgMq = new AtomicBoolean(false);
    public boolean i2VlO = false;
    public final W7Cnq5.AAnYcst ca3iT = new Bv3FS(this);
    public final IBinder bBHqyf = new VI3TfJlk(this);

    public static void aXYSYCVY() {
        qLLw0g(false);
    }

    public static void qLLw0g(boolean z10) {
        AAnYcst aAnYcst = xnFvJEz;
        aAnYcst.eszJ2B0a("Stopping Service", new Object[0]);
        ytgMq.set(false);
        synchronized (sRtu3PUY) {
            try {
                CastRemoteDisplayLocalService castRemoteDisplayLocalService = lw3QOa;
                if (castRemoteDisplayLocalService == null) {
                    aAnYcst.eLbhX59K("Service is already being stopped", new Object[0]);
                    return;
                }
                lw3QOa = null;
                if (castRemoteDisplayLocalService.pz7TsV != null) {
                    if (Looper.myLooper() != Looper.getMainLooper()) {
                        castRemoteDisplayLocalService.pz7TsV.post(new SFMiYa(castRemoteDisplayLocalService, z10));
                    } else {
                        castRemoteDisplayLocalService.q1ORKN(z10);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public abstract void eszJ2B0a();

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        zPJpxWz("onBind");
        return this.bBHqyf;
    }

    @Override // android.app.Service
    public void onCreate() {
        zPJpxWz("onCreate");
        super.onCreate();
        ItX6BnZf itX6BnZf = new ItX6BnZf(getMainLooper());
        this.pz7TsV = itX6BnZf;
        itX6BnZf.postDelayed(new VVpVRy(this), 100L);
        if (this.zigsCJW == null) {
            this.zigsCJW = pdtz1zs.AAnYcst.eszJ2B0a(this);
        }
        if (U080F.zPJpxWz()) {
            NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
            AliKj1I.eszJ2B0a();
            NotificationChannel notificationChannelEszJ2B0a = y2bg43qq.W7Cnq5.eszJ2B0a("cast_remote_display_local_service", getString(GU39Hcg.cast_notification_default_channel_name), 2);
            notificationChannelEszJ2B0a.setShowBadge(false);
            notificationManager.createNotificationChannel(notificationChannelEszJ2B0a);
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i10, int i11) {
        zPJpxWz("onStartCommand");
        this.i2VlO = true;
        return 2;
    }

    public final void q1ORKN(boolean z10) {
        zPJpxWz("Stopping Service");
        f5zilcb.VVpVRy.osx7Pl0E("stopServiceInstanceInternal must be called on the main thread");
        if (!z10 && this.dNE3s != null) {
            zPJpxWz("Setting default route");
            W7Cnq5 w7Cnq5 = this.dNE3s;
            w7Cnq5.jAM6dcNA(w7Cnq5.osx7Pl0E());
        }
        zPJpxWz("stopRemoteDisplaySession");
        zPJpxWz("stopRemoteDisplay");
        this.zigsCJW.z3luKc().addOnCompleteListener(new pdtz1zs.U080F(this));
        MY3jR.eszJ2B0a(this.vo5p9AUA.get());
        eszJ2B0a();
        zPJpxWz("Stopping the remote display Service");
        stopForeground(true);
        stopSelf();
        if (this.dNE3s != null) {
            f5zilcb.VVpVRy.osx7Pl0E("CastRemoteDisplayLocalService calls must be done on the main thread");
            zPJpxWz("removeMediaRouterCallback");
            this.dNE3s.mTWLV(this.ca3iT);
        }
        Context context = this.fdmP9GD;
        ServiceConnection serviceConnection = this.vskcqLTQ;
        if (context != null && serviceConnection != null) {
            try {
                e6fh2.AAnYcst.aXYSYCVY().eLbhX59K(context, serviceConnection);
            } catch (IllegalArgumentException unused) {
                zPJpxWz("No need to unbind service, already unbound");
            }
        }
        this.vskcqLTQ = null;
        this.fdmP9GD = null;
        this.njNibPNp = null;
        this.gmzPK = null;
        this.xINpNt2d = null;
    }

    public final void zPJpxWz(String str) {
        xnFvJEz.eszJ2B0a("[Instance: %s] %s", this, str);
    }
}
