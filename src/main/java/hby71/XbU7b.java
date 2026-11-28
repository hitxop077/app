package hby71;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import dwu4u.Gyx10a;
import dwu4u.RkdvoZ;
import java.lang.ref.WeakReference;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import ui8rywy.ItX6BnZf;
import ui8rywy.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b {
    public static final String aXYSYCVY;
    public static volatile SFMiYa dUI84;
    public static final ScheduledExecutorService eLbhX59K;
    public static final XbU7b eszJ2B0a = new XbU7b();
    public static final Object ivfTYNl;
    public static final AtomicBoolean oZ7qYn;
    public static final AtomicInteger osx7Pl0E;
    public static WeakReference q1ORKN;
    public static int qLLw0g;
    public static String rjljd6i;
    public static volatile ScheduledFuture zDWsfFRp;
    public static long zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Application.ActivityLifecycleCallbacks {
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Gyx10a.ivfTYNl.aXYSYCVY(ItX6BnZf.APP_EVENTS, XbU7b.aXYSYCVY, "onActivityCreated");
            W7Cnq5.eszJ2B0a();
            XbU7b.mTWLV(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Gyx10a.ivfTYNl.aXYSYCVY(ItX6BnZf.APP_EVENTS, XbU7b.aXYSYCVY, "onActivityDestroyed");
            XbU7b.eszJ2B0a.jAM6dcNA(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Gyx10a.ivfTYNl.aXYSYCVY(ItX6BnZf.APP_EVENTS, XbU7b.aXYSYCVY, "onActivityPaused");
            W7Cnq5.eszJ2B0a();
            XbU7b.eszJ2B0a.rtsRj(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Gyx10a.ivfTYNl.aXYSYCVY(ItX6BnZf.APP_EVENTS, XbU7b.aXYSYCVY, "onActivityResumed");
            W7Cnq5.eszJ2B0a();
            XbU7b.bsO5Vo(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(outState, "outState");
            Gyx10a.ivfTYNl.aXYSYCVY(ItX6BnZf.APP_EVENTS, XbU7b.aXYSYCVY, "onActivitySaveInstanceState");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            XbU7b.qLLw0g++;
            Gyx10a.ivfTYNl.aXYSYCVY(ItX6BnZf.APP_EVENTS, XbU7b.aXYSYCVY, "onActivityStarted");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Gyx10a.ivfTYNl.aXYSYCVY(ItX6BnZf.APP_EVENTS, XbU7b.aXYSYCVY, "onActivityStopped");
            besgcl9a.U080F.aXYSYCVY.dUI84();
            XbU7b.qLLw0g--;
        }
    }

    static {
        String canonicalName = XbU7b.class.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = "com.facebook.appevents.internal.ActivityLifecycleTracker";
        }
        aXYSYCVY = canonicalName;
        eLbhX59K = Executors.newSingleThreadScheduledExecutor();
        ivfTYNl = new Object();
        osx7Pl0E = new AtomicInteger(0);
        oZ7qYn = new AtomicBoolean(false);
    }

    public static final void bsO5Vo(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        q1ORKN = new WeakReference(activity);
        osx7Pl0E.incrementAndGet();
        eszJ2B0a.qLLw0g();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        zPJpxWz = jCurrentTimeMillis;
        final String strRtsRj = RkdvoZ.rtsRj(activity);
        djth7.N1vNRFSd.q1ORKN(activity);
        ds0pr2c.AAnYcst.zDWsfFRp(activity);
        mhwsu0.N1vNRFSd.oZ7qYn(activity);
        iwt6f.Lx1jI.aXYSYCVY();
        final Context applicationContext = activity.getApplicationContext();
        eLbhX59K.execute(new Runnable() { // from class: hby71.AAnYcst
            @Override // java.lang.Runnable
            public final void run() {
                XbU7b.sMxPLer(jCurrentTimeMillis, strRtsRj, applicationContext);
            }
        });
    }

    public static final void c1pvtY(Application application, String str) {
        Intrinsics.checkNotNullParameter(application, "application");
        if (oZ7qYn.compareAndSet(false, true)) {
            dwu4u.LNd998w lNd998w = dwu4u.LNd998w.eszJ2B0a;
            dwu4u.LNd998w.eszJ2B0a(dwu4u.LNd998w.AAnYcst.CodelessEvents, new dwu4u.LNd998w.MY3jR() { // from class: hby71.MY3jR
                @Override // dwu4u.LNd998w.MY3jR
                public final void eszJ2B0a(boolean z10) {
                    XbU7b.eImdmIyv(z10);
                }
            });
            rjljd6i = str;
            application.registerActivityLifecycleCallbacks(new MY3jR());
        }
    }

    public static final void eImdmIyv(boolean z10) {
        if (z10) {
            djth7.N1vNRFSd.osx7Pl0E();
        } else {
            djth7.N1vNRFSd.ivfTYNl();
        }
    }

    public static final void mTWLV(Activity activity) {
        eLbhX59K.execute(new Runnable() { // from class: hby71.LNd998w
            @Override // java.lang.Runnable
            public final void run() {
                XbU7b.rJCQt16();
            }
        });
    }

    public static final void n84TFkA9(long j10, String activityName) {
        Intrinsics.checkNotNullParameter(activityName, "$activityName");
        if (dUI84 == null) {
            dUI84 = new SFMiYa(Long.valueOf(j10), null, null, 4, null);
        }
        if (osx7Pl0E.get() <= 0) {
            U080F u080f = U080F.eszJ2B0a;
            U080F.ivfTYNl(activityName, dUI84, rjljd6i);
            SFMiYa.dUI84.eszJ2B0a();
            dUI84 = null;
        }
        synchronized (ivfTYNl) {
            zDWsfFRp = null;
            Unit unit = Unit.INSTANCE;
        }
    }

    public static final void oyaOvpOs(final long j10, final String activityName) {
        Intrinsics.checkNotNullParameter(activityName, "$activityName");
        if (dUI84 == null) {
            dUI84 = new SFMiYa(Long.valueOf(j10), null, null, 4, null);
        }
        SFMiYa sFMiYa = dUI84;
        if (sFMiYa != null) {
            sFMiYa.qLLw0g(Long.valueOf(j10));
        }
        if (osx7Pl0E.get() <= 0) {
            Runnable runnable = new Runnable() { // from class: hby71.N1vNRFSd
                @Override // java.lang.Runnable
                public final void run() {
                    XbU7b.n84TFkA9(j10, activityName);
                }
            };
            synchronized (ivfTYNl) {
                zDWsfFRp = eLbhX59K.schedule(runnable, eszJ2B0a.uYRSwDm(), TimeUnit.SECONDS);
                Unit unit = Unit.INSTANCE;
            }
        }
        long j11 = zPJpxWz;
        JQAVH.ivfTYNl(activityName, j11 > 0 ? (j10 - j11) / ((long) 1000) : 0L);
        SFMiYa sFMiYa2 = dUI84;
        if (sFMiYa2 == null) {
            return;
        }
        sFMiYa2.uTIfLNK0();
    }

    public static final Activity q1ORKN() {
        WeakReference weakReference = q1ORKN;
        if (weakReference == null || weakReference == null) {
            return null;
        }
        return (Activity) weakReference.get();
    }

    public static final void rJCQt16() {
        if (dUI84 == null) {
            dUI84 = SFMiYa.dUI84.aXYSYCVY();
        }
    }

    public static final void sMxPLer(long j10, String activityName, Context appContext) {
        SFMiYa sFMiYa;
        Intrinsics.checkNotNullParameter(activityName, "$activityName");
        SFMiYa sFMiYa2 = dUI84;
        Long lIvfTYNl = sFMiYa2 == null ? null : sFMiYa2.ivfTYNl();
        if (dUI84 == null) {
            dUI84 = new SFMiYa(Long.valueOf(j10), null, null, 4, null);
            U080F u080f = U080F.eszJ2B0a;
            String str = rjljd6i;
            Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
            U080F.eLbhX59K(activityName, null, str, appContext);
        } else if (lIvfTYNl != null) {
            long jLongValue = j10 - lIvfTYNl.longValue();
            if (jLongValue > eszJ2B0a.uYRSwDm() * 1000) {
                U080F u080f2 = U080F.eszJ2B0a;
                U080F.ivfTYNl(activityName, dUI84, rjljd6i);
                String str2 = rjljd6i;
                Intrinsics.checkNotNullExpressionValue(appContext, "appContext");
                U080F.eLbhX59K(activityName, null, str2, appContext);
                dUI84 = new SFMiYa(Long.valueOf(j10), null, null, 4, null);
            } else if (jLongValue > 1000 && (sFMiYa = dUI84) != null) {
                sFMiYa.oZ7qYn();
            }
        }
        SFMiYa sFMiYa3 = dUI84;
        if (sFMiYa3 != null) {
            sFMiYa3.qLLw0g(Long.valueOf(j10));
        }
        SFMiYa sFMiYa4 = dUI84;
        if (sFMiYa4 == null) {
            return;
        }
        sFMiYa4.uTIfLNK0();
    }

    public static final UUID uTIfLNK0() {
        SFMiYa sFMiYa;
        if (dUI84 == null || (sFMiYa = dUI84) == null) {
            return null;
        }
        return sFMiYa.zDWsfFRp();
    }

    public static final boolean yxejkub() {
        return qLLw0g == 0;
    }

    public final void jAM6dcNA(Activity activity) {
        djth7.N1vNRFSd.zPJpxWz(activity);
    }

    public final void qLLw0g() {
        ScheduledFuture scheduledFuture;
        synchronized (ivfTYNl) {
            try {
                if (zDWsfFRp != null && (scheduledFuture = zDWsfFRp) != null) {
                    scheduledFuture.cancel(false);
                }
                zDWsfFRp = null;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void rtsRj(Activity activity) {
        AtomicInteger atomicInteger = osx7Pl0E;
        if (atomicInteger.decrementAndGet() < 0) {
            atomicInteger.set(0);
        }
        qLLw0g();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        final String strRtsRj = RkdvoZ.rtsRj(activity);
        djth7.N1vNRFSd.qLLw0g(activity);
        eLbhX59K.execute(new Runnable() { // from class: hby71.RFQ3AA8
            @Override // java.lang.Runnable
            public final void run() {
                XbU7b.oyaOvpOs(jCurrentTimeMillis, strRtsRj);
            }
        });
    }

    public final int uYRSwDm() {
        dwu4u.Bv3FS bv3FS = dwu4u.Bv3FS.eszJ2B0a;
        dwu4u.GU39Hcg gU39HcgOsx7Pl0E = dwu4u.Bv3FS.osx7Pl0E(O5Z56VT6.uTIfLNK0());
        return gU39HcgOsx7Pl0E == null ? Lx1jI.eszJ2B0a() : gU39HcgOsx7Pl0E.uYRSwDm();
    }
}
