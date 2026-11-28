package ypmo8tp;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.provider.Settings;
import android.util.Log;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class Jg4Z0Io9 {
    public static N1vNRFSd dUI84;
    public static final Object eLbhX59K = new Object();
    public static Set ivfTYNl = new HashSet();
    public static final Object osx7Pl0E = new Object();
    public static String zDWsfFRp;
    public final NotificationManager aXYSYCVY;
    public final Context eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class AAnYcst {
        public static void aXYSYCVY(NotificationManager notificationManager, String str) {
            notificationManager.deleteNotificationChannel(str);
        }

        public static NotificationChannel eLbhX59K(NotificationManager notificationManager, String str) {
            return notificationManager.getNotificationChannel(str);
        }

        public static void eszJ2B0a(NotificationManager notificationManager, NotificationChannel notificationChannel) {
            notificationManager.createNotificationChannel(notificationChannel);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class LNd998w {
        public final IBinder aXYSYCVY;
        public final ComponentName eszJ2B0a;

        public LNd998w(ComponentName componentName, IBinder iBinder) {
            this.eszJ2B0a = componentName;
            this.aXYSYCVY = iBinder;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static boolean eszJ2B0a(NotificationManager notificationManager) {
            return notificationManager.areNotificationsEnabled();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class N1vNRFSd implements Handler.Callback, ServiceConnection {
        public final Handler gmzPK;
        public final Context njNibPNp;
        public final HandlerThread vo5p9AUA;
        public final Map zYD7SXW6 = new HashMap();
        public Set xINpNt2d = new HashSet();

        /* JADX INFO: compiled from: Obfuscated */
        public static class MY3jR {
            public jijnq5.MY3jR eLbhX59K;
            public final ComponentName eszJ2B0a;
            public boolean aXYSYCVY = false;
            public ArrayDeque zDWsfFRp = new ArrayDeque();
            public int ivfTYNl = 0;

            public MY3jR(ComponentName componentName) {
                this.eszJ2B0a = componentName;
            }
        }

        public N1vNRFSd(Context context) {
            this.njNibPNp = context;
            HandlerThread handlerThread = new HandlerThread("NotificationManagerCompat");
            this.vo5p9AUA = handlerThread;
            handlerThread.start();
            this.gmzPK = new Handler(handlerThread.getLooper(), this);
        }

        public final void aXYSYCVY(MY3jR mY3jR) {
            if (mY3jR.aXYSYCVY) {
                this.njNibPNp.unbindService(this);
                mY3jR.aXYSYCVY = false;
            }
            mY3jR.eLbhX59K = null;
        }

        public final void dUI84(MY3jR mY3jR) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Objects.toString(mY3jR.eszJ2B0a);
                mY3jR.zDWsfFRp.size();
            }
            if (mY3jR.zDWsfFRp.isEmpty()) {
                return;
            }
            if (!eszJ2B0a(mY3jR) || mY3jR.eLbhX59K == null) {
                rjljd6i(mY3jR);
                return;
            }
            while (true) {
                XbU7b xbU7b = (XbU7b) mY3jR.zDWsfFRp.peek();
                if (xbU7b == null) {
                    break;
                }
                try {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        xbU7b.toString();
                    }
                    xbU7b.eszJ2B0a(mY3jR.eLbhX59K);
                    mY3jR.zDWsfFRp.remove();
                } catch (DeadObjectException unused) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Objects.toString(mY3jR.eszJ2B0a);
                    }
                } catch (RemoteException unused2) {
                    Objects.toString(mY3jR.eszJ2B0a);
                }
            }
            if (mY3jR.zDWsfFRp.isEmpty()) {
                return;
            }
            rjljd6i(mY3jR);
        }

        public final void eLbhX59K(XbU7b xbU7b) {
            zPJpxWz();
            for (MY3jR mY3jR : this.zYD7SXW6.values()) {
                mY3jR.zDWsfFRp.add(xbU7b);
                dUI84(mY3jR);
            }
        }

        public final boolean eszJ2B0a(MY3jR mY3jR) {
            if (mY3jR.aXYSYCVY) {
                return true;
            }
            boolean zBindService = this.njNibPNp.bindService(new Intent("android.support.BIND_NOTIFICATION_SIDE_CHANNEL").setComponent(mY3jR.eszJ2B0a), this, 33);
            mY3jR.aXYSYCVY = zBindService;
            if (zBindService) {
                mY3jR.ivfTYNl = 0;
            } else {
                Objects.toString(mY3jR.eszJ2B0a);
                this.njNibPNp.unbindService(this);
            }
            return mY3jR.aXYSYCVY;
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i10 = message.what;
            if (i10 == 0) {
                eLbhX59K((XbU7b) message.obj);
                return true;
            }
            if (i10 == 1) {
                LNd998w lNd998w = (LNd998w) message.obj;
                ivfTYNl(lNd998w.eszJ2B0a, lNd998w.aXYSYCVY);
                return true;
            }
            if (i10 == 2) {
                osx7Pl0E((ComponentName) message.obj);
                return true;
            }
            if (i10 != 3) {
                return false;
            }
            zDWsfFRp((ComponentName) message.obj);
            return true;
        }

        public final void ivfTYNl(ComponentName componentName, IBinder iBinder) {
            MY3jR mY3jR = (MY3jR) this.zYD7SXW6.get(componentName);
            if (mY3jR != null) {
                mY3jR.eLbhX59K = jijnq5.MY3jR.AbstractBinderC1477MY3jR.m8rcW6(iBinder);
                mY3jR.ivfTYNl = 0;
                dUI84(mY3jR);
            }
        }

        public void oZ7qYn(XbU7b xbU7b) {
            this.gmzPK.obtainMessage(0, xbU7b).sendToTarget();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Objects.toString(componentName);
            }
            this.gmzPK.obtainMessage(1, new LNd998w(componentName, iBinder)).sendToTarget();
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            if (Log.isLoggable("NotifManCompat", 3)) {
                Objects.toString(componentName);
            }
            this.gmzPK.obtainMessage(2, componentName).sendToTarget();
        }

        public final void osx7Pl0E(ComponentName componentName) {
            MY3jR mY3jR = (MY3jR) this.zYD7SXW6.get(componentName);
            if (mY3jR != null) {
                aXYSYCVY(mY3jR);
            }
        }

        public final void rjljd6i(MY3jR mY3jR) {
            if (this.gmzPK.hasMessages(3, mY3jR.eszJ2B0a)) {
                return;
            }
            int i10 = mY3jR.ivfTYNl;
            int i11 = i10 + 1;
            mY3jR.ivfTYNl = i11;
            if (i11 > 6) {
                mY3jR.zDWsfFRp.size();
                Objects.toString(mY3jR.eszJ2B0a);
                mY3jR.zDWsfFRp.clear();
            } else {
                Log.isLoggable("NotifManCompat", 3);
                this.gmzPK.sendMessageDelayed(this.gmzPK.obtainMessage(3, mY3jR.eszJ2B0a), (1 << i10) * 1000);
            }
        }

        public final void zDWsfFRp(ComponentName componentName) {
            MY3jR mY3jR = (MY3jR) this.zYD7SXW6.get(componentName);
            if (mY3jR != null) {
                dUI84(mY3jR);
            }
        }

        public final void zPJpxWz() {
            Set setDUI84 = Jg4Z0Io9.dUI84(this.njNibPNp);
            if (setDUI84.equals(this.xINpNt2d)) {
                return;
            }
            this.xINpNt2d = setDUI84;
            List<ResolveInfo> listQueryIntentServices = this.njNibPNp.getPackageManager().queryIntentServices(new Intent().setAction("android.support.BIND_NOTIFICATION_SIDE_CHANNEL"), 0);
            HashSet<ComponentName> hashSet = new HashSet();
            for (ResolveInfo resolveInfo : listQueryIntentServices) {
                if (setDUI84.contains(resolveInfo.serviceInfo.packageName)) {
                    ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                    ComponentName componentName = new ComponentName(serviceInfo.packageName, serviceInfo.name);
                    if (resolveInfo.serviceInfo.permission != null) {
                        componentName.toString();
                    } else {
                        hashSet.add(componentName);
                    }
                }
            }
            for (ComponentName componentName2 : hashSet) {
                if (!this.zYD7SXW6.containsKey(componentName2)) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Objects.toString(componentName2);
                    }
                    this.zYD7SXW6.put(componentName2, new MY3jR(componentName2));
                }
            }
            Iterator it2 = this.zYD7SXW6.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry entry = (Map.Entry) it2.next();
                if (!hashSet.contains(entry.getKey())) {
                    if (Log.isLoggable("NotifManCompat", 3)) {
                        Objects.toString(entry.getKey());
                    }
                    aXYSYCVY((MY3jR) entry.getValue());
                    it2.remove();
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class RFQ3AA8 implements XbU7b {
        public final int aXYSYCVY;
        public final String eLbhX59K;
        public final String eszJ2B0a;
        public final Notification zDWsfFRp;

        public RFQ3AA8(String str, int i10, String str2, Notification notification) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = i10;
            this.eLbhX59K = str2;
            this.zDWsfFRp = notification;
        }

        @Override // ypmo8tp.Jg4Z0Io9.XbU7b
        public void eszJ2B0a(jijnq5.MY3jR mY3jR) {
            mY3jR.bJd1xA(this.eszJ2B0a, this.aXYSYCVY, this.eLbhX59K, this.zDWsfFRp);
        }

        public String toString() {
            return "NotifyTask[packageName:" + this.eszJ2B0a + ", id:" + this.aXYSYCVY + ", tag:" + this.eLbhX59K + "]";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface XbU7b {
        void eszJ2B0a(jijnq5.MY3jR mY3jR);
    }

    public Jg4Z0Io9(Context context) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = (NotificationManager) context.getSystemService("notification");
    }

    public static Set dUI84(Context context) {
        Set set;
        String string = Settings.Secure.getString(context.getContentResolver(), "enabled_notification_listeners");
        synchronized (eLbhX59K) {
            if (string != null) {
                try {
                    if (!string.equals(zDWsfFRp)) {
                        String[] strArrSplit = string.split(p497q7.SFMiYa.COLON, -1);
                        HashSet hashSet = new HashSet(strArrSplit.length);
                        for (String str : strArrSplit) {
                            ComponentName componentNameUnflattenFromString = ComponentName.unflattenFromString(str);
                            if (componentNameUnflattenFromString != null) {
                                hashSet.add(componentNameUnflattenFromString.getPackageName());
                            }
                        }
                        ivfTYNl = hashSet;
                        zDWsfFRp = string;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            set = ivfTYNl;
        }
        return set;
    }

    public static Jg4Z0Io9 osx7Pl0E(Context context) {
        return new Jg4Z0Io9(context);
    }

    public static boolean q1ORKN(Notification notification) {
        Bundle bundleEszJ2B0a = O5Z56VT6.eszJ2B0a(notification);
        return bundleEszJ2B0a != null && bundleEszJ2B0a.getBoolean("android.support.useSideChannel");
    }

    public void aXYSYCVY(int i10) {
        eLbhX59K(null, i10);
    }

    public void eLbhX59K(String str, int i10) {
        this.aXYSYCVY.cancel(str, i10);
    }

    public boolean eszJ2B0a() {
        return MY3jR.eszJ2B0a(this.aXYSYCVY);
    }

    public void ivfTYNl(String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            AAnYcst.aXYSYCVY(this.aXYSYCVY, str);
        }
    }

    public NotificationChannel oZ7qYn(String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            return AAnYcst.eLbhX59K(this.aXYSYCVY, str);
        }
        return null;
    }

    public final void qLLw0g(XbU7b xbU7b) {
        synchronized (osx7Pl0E) {
            try {
                if (dUI84 == null) {
                    dUI84 = new N1vNRFSd(this.eszJ2B0a.getApplicationContext());
                }
                dUI84.oZ7qYn(xbU7b);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void rjljd6i(int i10, Notification notification) {
        zPJpxWz(null, i10, notification);
    }

    public void zDWsfFRp(NotificationChannel notificationChannel) {
        if (Build.VERSION.SDK_INT >= 26) {
            AAnYcst.eszJ2B0a(this.aXYSYCVY, notificationChannel);
        }
    }

    public void zPJpxWz(String str, int i10, Notification notification) {
        if (!q1ORKN(notification)) {
            this.aXYSYCVY.notify(str, i10, notification);
        } else {
            qLLw0g(new RFQ3AA8(this.eszJ2B0a.getPackageName(), i10, str, notification));
            this.aXYSYCVY.cancel(str, i10);
        }
    }
}
