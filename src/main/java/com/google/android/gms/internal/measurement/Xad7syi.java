package com.google.android.gms.internal.measurement;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.NetworkOnMainThreadException;
import android.os.RemoteException;
import android.util.Pair;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.paytm.sprint.sdk.SprintConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class Xad7syi {
    public static volatile Xad7syi zPJpxWz;
    public final an89d.XbU7b aXYSYCVY;
    public boolean dUI84;
    public final ExecutorService eLbhX59K;
    public final String eszJ2B0a;
    public final List ivfTYNl;
    public String oZ7qYn;
    public int osx7Pl0E;
    public volatile CadWAic rjljd6i;
    public final exng90.MY3jR zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Application.ActivityLifecycleCallbacks {
        public AAnYcst() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityCreated(Activity activity, Bundle bundle) {
            Xad7syi.this.uYRSwDm(new Kb9URZ(this, bundle, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityDestroyed(Activity activity) {
            Xad7syi.this.uYRSwDm(new Uax1Qkb(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            Xad7syi.this.uYRSwDm(new QwG7ExJ(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            Xad7syi.this.uYRSwDm(new JyjRhy(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            XaeRKn xaeRKn = new XaeRKn();
            Xad7syi.this.uYRSwDm(new Pjwub(this, activity, xaeRKn));
            Bundle bundleOuycaSm = xaeRKn.ouycaSm(50L);
            if (bundleOuycaSm != null) {
                bundle.putAll(bundleOuycaSm);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStarted(Activity activity) {
            Xad7syi.this.uYRSwDm(new CkUmZ9(this, activity));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityStopped(Activity activity) {
            Xad7syi.this.uYRSwDm(new PUGL0nwi(this, activity));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public abstract class MY3jR implements Runnable {
        public final boolean gmzPK;
        public final long njNibPNp;
        public final long vo5p9AUA;

        public MY3jR(Xad7syi xad7syi) {
            this(true);
        }

        public abstract void eszJ2B0a();

        @Override // java.lang.Runnable
        public void run() {
            if (Xad7syi.this.dUI84) {
                aXYSYCVY();
                return;
            }
            try {
                eszJ2B0a();
            } catch (Exception e10) {
                Xad7syi.this.jAM6dcNA(e10, false, this.gmzPK);
                aXYSYCVY();
            }
        }

        public MY3jR(boolean z10) {
            this.njNibPNp = Xad7syi.this.aXYSYCVY.currentTimeMillis();
            this.vo5p9AUA = Xad7syi.this.aXYSYCVY.eszJ2B0a();
            this.gmzPK = z10;
        }

        public void aXYSYCVY() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 extends Sk4GIh {
        public final bcbyb2.QLQNwrw njNibPNp;

        public RFQ3AA8(bcbyb2.QLQNwrw qLQNwrw) {
            this.njNibPNp = qLQNwrw;
        }

        @Override // com.google.android.gms.internal.measurement.UhFXwfhx
        public final void pIeOLUO0(String str, String str2, Bundle bundle, long j10) {
            this.njNibPNp.eszJ2B0a(str, str2, bundle, j10);
        }

        @Override // com.google.android.gms.internal.measurement.UhFXwfhx
        public final int zza() {
            return System.identityHashCode(this.njNibPNp);
        }
    }

    public Xad7syi(Context context, String str, String str2, String str3, Bundle bundle) {
        if (str == null || !fk0tr(str2, str3)) {
            this.eszJ2B0a = "FA";
        } else {
            this.eszJ2B0a = str;
        }
        this.aXYSYCVY = an89d.HicDZW.eLbhX59K();
        this.eLbhX59K = PI2oT3rO.eszJ2B0a().eszJ2B0a(new GAJbYy(this), 1);
        this.zDWsfFRp = new exng90.MY3jR(this);
        this.ivfTYNl = new ArrayList();
        if (wtGiK9b(context) && !myMyVU()) {
            this.oZ7qYn = null;
            this.dUI84 = true;
            return;
        }
        if (fk0tr(str2, str3)) {
            this.oZ7qYn = str2;
        } else {
            this.oZ7qYn = "fa";
        }
        uYRSwDm(new ArqY6z(this, str2, str3, context, bundle));
        Application application = (Application) context.getApplicationContext();
        if (application == null) {
            return;
        }
        application.registerActivityLifecycleCallbacks(new AAnYcst());
    }

    public static Xad7syi ivfTYNl(Context context) {
        return osx7Pl0E(context, null, null, null, null);
    }

    public static Xad7syi osx7Pl0E(Context context, String str, String str2, String str3, Bundle bundle) {
        f5zilcb.VVpVRy.uTIfLNK0(context);
        if (zPJpxWz == null) {
            synchronized (Xad7syi.class) {
                try {
                    if (zPJpxWz == null) {
                        zPJpxWz = new Xad7syi(context, str, str2, str3, bundle);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return zPJpxWz;
    }

    public static boolean wtGiK9b(Context context) {
        try {
            return new bcbyb2.YcfoFJkg(context, bcbyb2.YcfoFJkg.eszJ2B0a(context)).aXYSYCVY("google_app_id") != null;
        } catch (IllegalStateException unused) {
        }
    }

    public final long aXYSYCVY() {
        XaeRKn xaeRKn = new XaeRKn();
        uYRSwDm(new KeEzd6Yp(this, xaeRKn));
        Long lAhxwvx7 = xaeRKn.ahxwvx7(500L);
        if (lAhxwvx7 != null) {
            return lAhxwvx7.longValue();
        }
        long jNextLong = new Random(System.nanoTime() ^ this.aXYSYCVY.currentTimeMillis()).nextLong();
        int i10 = this.osx7Pl0E + 1;
        this.osx7Pl0E = i10;
        return jNextLong + ((long) i10);
    }

    public final void bsO5Vo(String str, String str2, Object obj, boolean z10) {
        uYRSwDm(new DuA2vx(this, str, str2, obj, z10));
    }

    public final exng90.MY3jR c1pvtY() {
        return this.zDWsfFRp;
    }

    public final String ceTXybVl() {
        XaeRKn xaeRKn = new XaeRKn();
        uYRSwDm(new JnxaAci(this, xaeRKn));
        return xaeRKn.mnnFu(500L);
    }

    public final String d3penA() {
        XaeRKn xaeRKn = new XaeRKn();
        uYRSwDm(new DfHk7(this, xaeRKn));
        return xaeRKn.mnnFu(500L);
    }

    public final List dUI84(String str, String str2) {
        XaeRKn xaeRKn = new XaeRKn();
        uYRSwDm(new SiyNFU(this, str, str2, xaeRKn));
        List list = (List) XaeRKn.jcL6PiUV(xaeRKn.ouycaSm(SprintConfig.DEFAULT_CACHE_TIMEOUT), List.class);
        return list == null ? Collections.EMPTY_LIST : list;
    }

    public final CadWAic eLbhX59K(Context context, boolean z10) {
        try {
            return F2eIDhA8.asInterface(DynamiteModule.ivfTYNl(context, DynamiteModule.ivfTYNl, ModuleDescriptor.MODULE_ID).zDWsfFRp("com.google.android.gms.measurement.internal.AppMeasurementDynamiteService"));
        } catch (DynamiteModule.MY3jR e10) {
            jAM6dcNA(e10, true, false);
            return null;
        }
    }

    public final void eTQUrp(String str, String str2) {
        bsO5Vo(null, str, str2, false);
    }

    public final String egsKh() {
        XaeRKn xaeRKn = new XaeRKn();
        uYRSwDm(new SvaBAkIt(this, xaeRKn));
        return xaeRKn.mnnFu(50L);
    }

    public final int eszJ2B0a(String str) {
        XaeRKn xaeRKn = new XaeRKn();
        uYRSwDm(new XVd5q(this, str, xaeRKn));
        Integer num = (Integer) XaeRKn.jcL6PiUV(xaeRKn.ouycaSm(10000L), Integer.class);
        if (num == null) {
            return 25;
        }
        return num.intValue();
    }

    public final String f4bPf() {
        XaeRKn xaeRKn = new XaeRKn();
        uYRSwDm(new KPH7ZX6(this, xaeRKn));
        return xaeRKn.mnnFu(500L);
    }

    public final boolean fk0tr(String str, String str2) {
        return (str2 == null || str == null || myMyVU()) ? false : true;
    }

    public final void jAM6dcNA(Exception exc, boolean z10, boolean z11) {
        this.dUI84 |= z10;
        if (!z10 && z11) {
            rjljd6i(5, "Error with data collection. Data lost.", exc, null, null);
        }
    }

    public final void jdF33N(String str) {
        uYRSwDm(new S9Hj6Bxi(this, str));
    }

    public final void mK94T(String str) {
        uYRSwDm(new PxxW8Q1(this, str));
    }

    public final boolean myMyVU() {
        try {
            Class.forName("com.google.firebase.analytics.FirebaseAnalytics", false, getClass().getClassLoader());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    public final void n84TFkA9(String str, String str2, Bundle bundle, boolean z10, boolean z11, Long l10) {
        uYRSwDm(new Ncz6mJ(this, l10, str, str2, bundle, z10, z11));
    }

    public final void nyeBEo(String str, String str2, Bundle bundle) {
        n84TFkA9(str, str2, bundle, true, true, null);
    }

    public final Map oZ7qYn(String str, String str2, boolean z10) {
        XaeRKn xaeRKn = new XaeRKn();
        uYRSwDm(new A1EmNsWL(this, str, str2, z10, xaeRKn));
        Bundle bundleOuycaSm = xaeRKn.ouycaSm(SprintConfig.DEFAULT_CACHE_TIMEOUT);
        if (bundleOuycaSm == null || bundleOuycaSm.size() == 0) {
            return Collections.EMPTY_MAP;
        }
        HashMap map = new HashMap(bundleOuycaSm.size());
        for (String str3 : bundleOuycaSm.keySet()) {
            Object obj = bundleOuycaSm.get(str3);
            if ((obj instanceof Double) || (obj instanceof Long) || (obj instanceof String)) {
                map.put(str3, obj);
            }
        }
        return map;
    }

    public final void oyaOvpOs(String str, String str2, Bundle bundle) {
        uYRSwDm(new ANdw3bYe(this, str, str2, bundle));
    }

    public final void q1ORKN(Bundle bundle) {
        uYRSwDm(new I8loLBkM(this, bundle));
    }

    public final void qLLw0g(Intent intent) {
        uYRSwDm(new IWF8xU2q(this, intent));
    }

    public final void rjljd6i(int i10, String str, Object obj, Object obj2, Object obj3) {
        uYRSwDm(new O4Wup9pT(this, false, 5, str, obj, null, null));
    }

    public final void rtsRj(String str, Bundle bundle) {
        n84TFkA9(null, str, bundle, false, true, null);
    }

    public final void uTIfLNK0(bcbyb2.QLQNwrw qLQNwrw) {
        f5zilcb.VVpVRy.uTIfLNK0(qLQNwrw);
        synchronized (this.ivfTYNl) {
            for (int i10 = 0; i10 < this.ivfTYNl.size(); i10++) {
                try {
                    if (qLQNwrw.equals(((Pair) this.ivfTYNl.get(i10)).first)) {
                        return;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            RFQ3AA8 rfq3aa8 = new RFQ3AA8(qLQNwrw);
            this.ivfTYNl.add(new Pair(qLQNwrw, rfq3aa8));
            if (this.rjljd6i != null) {
                try {
                    this.rjljd6i.registerOnMeasurementEventListener(rfq3aa8);
                    return;
                } catch (BadParcelableException | NetworkOnMainThreadException | RemoteException | IllegalArgumentException | IllegalStateException | NullPointerException | SecurityException | UnsupportedOperationException unused) {
                }
            }
            uYRSwDm(new TEyEX(this, rfq3aa8));
        }
    }

    public final void uYRSwDm(MY3jR mY3jR) {
        this.eLbhX59K.execute(mY3jR);
    }

    public final String z3luKc() {
        XaeRKn xaeRKn = new XaeRKn();
        uYRSwDm(new AWBQ0Hz(this, xaeRKn));
        return xaeRKn.mnnFu(120000L);
    }

    public final void zPJpxWz(Activity activity, String str, String str2) {
        uYRSwDm(new LV4CzgpJ(this, activity, str, str2));
    }
}
