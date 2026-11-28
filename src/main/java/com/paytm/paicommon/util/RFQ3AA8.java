package com.paytm.paicommon.util;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.paytm.sprint.sdk.SprintConfig;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 {
    public static RFQ3AA8 q1ORKN;
    public static final MY3jR qLLw0g = new MY3jR(null);
    public final ArrayList aXYSYCVY;
    public final Object dUI84;
    public Runnable eLbhX59K;
    public Handler eszJ2B0a;
    public long ivfTYNl;
    public boolean oZ7qYn;
    public final Lazy osx7Pl0E;
    public WeakReference rjljd6i;
    public int zDWsfFRp;
    public Application.ActivityLifecycleCallbacks zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst extends Application.ActivityLifecycleCallbacks {
        void aXYSYCVY(long j10);

        void eLbhX59K(long j10);

        void eszJ2B0a();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Application.ActivityLifecycleCallbacks {
        public LNd998w() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Iterator it2 = new ArrayList(RFQ3AA8.this.aXYSYCVY).iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                AAnYcst aAnYcst = (AAnYcst) it2.next();
                if (aAnYcst != null) {
                    aAnYcst.onActivityCreated(activity, bundle == null ? new Bundle() : bundle);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Iterator it2 = new ArrayList(RFQ3AA8.this.aXYSYCVY).iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                AAnYcst aAnYcst = (AAnYcst) it2.next();
                if (aAnYcst != null) {
                    aAnYcst.onActivityDestroyed(activity);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            RFQ3AA8.this.rjljd6i = null;
            Iterator it2 = new ArrayList(RFQ3AA8.this.aXYSYCVY).iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                ((AAnYcst) it2.next()).onActivityPaused(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            RFQ3AA8.this.rjljd6i = new WeakReference(activity);
            Iterator it2 = new ArrayList(RFQ3AA8.this.aXYSYCVY).iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                ((AAnYcst) it2.next()).onActivityResumed(activity);
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - RFQ3AA8.this.ivfTYNl;
            if (RFQ3AA8.this.ivfTYNl != 0 && jCurrentTimeMillis > RFQ3AA8.this.rtsRj()) {
                Iterator it3 = new ArrayList(RFQ3AA8.this.aXYSYCVY).iterator();
                Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                while (it3.hasNext()) {
                    ((AAnYcst) it3.next()).eszJ2B0a();
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
            Iterator it2 = new ArrayList(RFQ3AA8.this.aXYSYCVY).iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                AAnYcst aAnYcst = (AAnYcst) it2.next();
                if (aAnYcst != null) {
                    aAnYcst.onActivitySaveInstanceState(activity, bundle);
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Handler handler = RFQ3AA8.this.eszJ2B0a;
            Runnable runnable = RFQ3AA8.this.eLbhX59K;
            if (runnable == null) {
                Intrinsics.throwUninitializedPropertyAccessException("backgroundRunnable");
                runnable = null;
            }
            handler.removeCallbacks(runnable);
            Object objJAM6dcNA = RFQ3AA8.this.jAM6dcNA();
            RFQ3AA8 rfq3aa8 = RFQ3AA8.this;
            synchronized (objJAM6dcNA) {
                rfq3aa8.zDWsfFRp++;
            }
            if (!RFQ3AA8.this.oyaOvpOs()) {
                RFQ3AA8.this.oZ7qYn = true;
                long jCurrentTimeMillis = System.currentTimeMillis();
                Iterator it2 = new ArrayList(RFQ3AA8.this.aXYSYCVY).iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    ((AAnYcst) it2.next()).aXYSYCVY(jCurrentTimeMillis);
                }
            }
            Iterator it3 = new ArrayList(RFQ3AA8.this.aXYSYCVY).iterator();
            Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
            while (it3.hasNext()) {
                ((AAnYcst) it3.next()).onActivityStarted(activity);
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            int i10;
            Intrinsics.checkNotNullParameter(activity, "activity");
            Object objJAM6dcNA = RFQ3AA8.this.jAM6dcNA();
            RFQ3AA8 rfq3aa8 = RFQ3AA8.this;
            synchronized (objJAM6dcNA) {
                try {
                    if (rfq3aa8.zDWsfFRp > 0) {
                        rfq3aa8.zDWsfFRp--;
                    }
                    i10 = rfq3aa8.zDWsfFRp;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (i10 == 0 && RFQ3AA8.this.oyaOvpOs()) {
                RFQ3AA8.this.ivfTYNl = System.currentTimeMillis() + 200;
                Handler handler = RFQ3AA8.this.eszJ2B0a;
                Runnable runnable = RFQ3AA8.this.eLbhX59K;
                if (runnable == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("backgroundRunnable");
                    runnable = null;
                }
                handler.post(runnable);
            }
            Iterator it2 = new ArrayList(RFQ3AA8.this.aXYSYCVY).iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                ((AAnYcst) it2.next()).onActivityStopped(activity);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void aXYSYCVY(RFQ3AA8 rfq3aa8) {
            RFQ3AA8.q1ORKN = rfq3aa8;
        }

        public final RFQ3AA8 eLbhX59K(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (eszJ2B0a() != null) {
                RFQ3AA8 rfq3aa8EszJ2B0a = eszJ2B0a();
                Intrinsics.checkNotNull(rfq3aa8EszJ2B0a, "null cannot be cast to non-null type com.paytm.paicommon.util.ActivityMonitor");
                return rfq3aa8EszJ2B0a;
            }
            aXYSYCVY(new RFQ3AA8(null));
            RFQ3AA8 rfq3aa8EszJ2B0a2 = eszJ2B0a();
            if (rfq3aa8EszJ2B0a2 != null) {
                rfq3aa8EszJ2B0a2.n84TFkA9(context);
            }
            RFQ3AA8 rfq3aa8EszJ2B0a3 = eszJ2B0a();
            Intrinsics.checkNotNull(rfq3aa8EszJ2B0a3, "null cannot be cast to non-null type com.paytm.paicommon.util.ActivityMonitor");
            return rfq3aa8EszJ2B0a3;
        }

        public final RFQ3AA8 eszJ2B0a() {
            return RFQ3AA8.q1ORKN;
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ RFQ3AA8(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static final long eLbhX59K() {
        return SprintConfig.DEFAULT_CACHE_TIMEOUT;
    }

    public static final void zDWsfFRp(RFQ3AA8 rfq3aa8) {
        rfq3aa8.oZ7qYn = false;
        Iterator it2 = new ArrayList(rfq3aa8.aXYSYCVY).iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            ((AAnYcst) it2.next()).eLbhX59K(rfq3aa8.ivfTYNl);
        }
    }

    public final Object jAM6dcNA() {
        return this.dUI84;
    }

    public final void n84TFkA9(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(this.zPJpxWz);
    }

    public final boolean oyaOvpOs() {
        return this.oZ7qYn;
    }

    public final void rJCQt16(AAnYcst listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.aXYSYCVY) {
            Iterator it2 = this.aXYSYCVY.iterator();
            Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
            while (it2.hasNext()) {
                Object next = it2.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                if (Intrinsics.areEqual(((AAnYcst) next).getClass(), listener.getClass())) {
                    return;
                }
            }
            this.aXYSYCVY.add(listener);
        }
    }

    public final long rtsRj() {
        return ((Number) this.osx7Pl0E.getValue()).longValue();
    }

    public RFQ3AA8() {
        this.eszJ2B0a = new Handler(Looper.getMainLooper());
        this.aXYSYCVY = new ArrayList();
        this.osx7Pl0E = LazyKt.lazy(new Function0() { // from class: com.paytm.paicommon.util.MY3jR
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Long.valueOf(RFQ3AA8.eLbhX59K());
            }
        });
        this.dUI84 = new Object();
        this.zPJpxWz = new LNd998w();
        this.eLbhX59K = new Runnable() { // from class: com.paytm.paicommon.util.AAnYcst
            @Override // java.lang.Runnable
            public final void run() {
                RFQ3AA8.zDWsfFRp(this.njNibPNp);
            }
        };
    }

    /* JADX INFO: renamed from: com.paytm.paicommon.util.RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C1187RFQ3AA8 implements AAnYcst {
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(bundle, "bundle");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
        }

        @Override // com.paytm.paicommon.util.RFQ3AA8.AAnYcst
        public void eszJ2B0a() {
        }
    }
}
