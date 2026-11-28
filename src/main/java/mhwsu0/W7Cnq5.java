package mhwsu0;

import Z1.RXa.UMYqOM;
import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class W7Cnq5 implements ViewTreeObserver.OnGlobalLayoutListener {
    public final AtomicBoolean gmzPK;
    public final WeakReference njNibPNp;
    public final Handler vo5p9AUA;
    public static final MY3jR zYD7SXW6 = new MY3jR(null);
    public static final Map xINpNt2d = new HashMap();

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final void aXYSYCVY(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            W7Cnq5 w7Cnq5 = (W7Cnq5) W7Cnq5.aXYSYCVY().remove(Integer.valueOf(activity.hashCode()));
            if (w7Cnq5 == null) {
                return;
            }
            W7Cnq5.zDWsfFRp(w7Cnq5);
        }

        public final void eszJ2B0a(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            int iHashCode = activity.hashCode();
            Map mapAXYSYCVY = W7Cnq5.aXYSYCVY();
            Integer numValueOf = Integer.valueOf(iHashCode);
            Object w7Cnq5 = mapAXYSYCVY.get(numValueOf);
            if (w7Cnq5 == null) {
                w7Cnq5 = new W7Cnq5(activity, null);
                mapAXYSYCVY.put(numValueOf, w7Cnq5);
            }
            W7Cnq5.eLbhX59K((W7Cnq5) w7Cnq5);
        }

        public MY3jR() {
        }
    }

    public /* synthetic */ W7Cnq5(Activity activity, DefaultConstructorMarker defaultConstructorMarker) {
        this(activity);
    }

    public static final /* synthetic */ Map aXYSYCVY() {
        if (btgy23u.MY3jR.zDWsfFRp(W7Cnq5.class)) {
            return null;
        }
        try {
            return xINpNt2d;
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, W7Cnq5.class);
            return null;
        }
    }

    public static final /* synthetic */ void eLbhX59K(W7Cnq5 w7Cnq5) {
        if (btgy23u.MY3jR.zDWsfFRp(W7Cnq5.class)) {
            return;
        }
        try {
            w7Cnq5.dUI84();
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, W7Cnq5.class);
        }
    }

    public static final /* synthetic */ void zDWsfFRp(W7Cnq5 w7Cnq5) {
        if (btgy23u.MY3jR.zDWsfFRp(W7Cnq5.class)) {
            return;
        }
        try {
            w7Cnq5.oZ7qYn();
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, W7Cnq5.class);
        }
    }

    public final void dUI84() {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            if (this.gmzPK.getAndSet(true)) {
                return;
            }
            hby71.W7Cnq5 w7Cnq5 = hby71.W7Cnq5.eszJ2B0a;
            View viewIvfTYNl = hby71.W7Cnq5.ivfTYNl((Activity) this.njNibPNp.get());
            if (viewIvfTYNl == null) {
                return;
            }
            ViewTreeObserver viewTreeObserver = viewIvfTYNl.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.addOnGlobalLayoutListener(this);
                ivfTYNl();
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public final void ivfTYNl() {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            Runnable runnable = new Runnable() { // from class: mhwsu0.XbU7b
                @Override // java.lang.Runnable
                public final void run() {
                    W7Cnq5.osx7Pl0E(this.njNibPNp);
                }
            };
            if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                runnable.run();
            } else {
                this.vo5p9AUA.post(runnable);
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public final void oZ7qYn() {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            if (this.gmzPK.getAndSet(false)) {
                hby71.W7Cnq5 w7Cnq5 = hby71.W7Cnq5.eszJ2B0a;
                View viewIvfTYNl = hby71.W7Cnq5.ivfTYNl((Activity) this.njNibPNp.get());
                if (viewIvfTYNl == null) {
                    return;
                }
                ViewTreeObserver viewTreeObserver = viewIvfTYNl.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnGlobalLayoutListener(this);
                }
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        if (btgy23u.MY3jR.zDWsfFRp(this)) {
            return;
        }
        try {
            ivfTYNl();
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, this);
        }
    }

    public W7Cnq5(Activity activity) {
        this.njNibPNp = new WeakReference(activity);
        this.vo5p9AUA = new Handler(Looper.getMainLooper());
        this.gmzPK = new AtomicBoolean(false);
    }

    public static final void osx7Pl0E(W7Cnq5 w7Cnq5) {
        if (btgy23u.MY3jR.zDWsfFRp(W7Cnq5.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(w7Cnq5, UMYqOM.nVE);
            try {
                hby71.W7Cnq5 w7Cnq6 = hby71.W7Cnq5.eszJ2B0a;
                View viewIvfTYNl = hby71.W7Cnq5.ivfTYNl((Activity) w7Cnq5.njNibPNp.get());
                Activity activity = (Activity) w7Cnq5.njNibPNp.get();
                if (viewIvfTYNl != null && activity != null) {
                    for (View view : RFQ3AA8.eszJ2B0a(viewIvfTYNl)) {
                        if (!yowbxd6.LNd998w.dUI84(view)) {
                            String strZDWsfFRp = RFQ3AA8.zDWsfFRp(view);
                            if (strZDWsfFRp.length() > 0 && strZDWsfFRp.length() <= 300) {
                                JQAVH.MY3jR mY3jR = JQAVH.xINpNt2d;
                                String localClassName = activity.getLocalClassName();
                                Intrinsics.checkNotNullExpressionValue(localClassName, "activity.localClassName");
                                mY3jR.zDWsfFRp(view, viewIvfTYNl, localClassName);
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
        } catch (Throwable th2) {
            btgy23u.MY3jR.aXYSYCVY(th2, W7Cnq5.class);
        }
    }
}
