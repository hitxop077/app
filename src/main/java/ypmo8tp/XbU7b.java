package ypmo8tp;

import android.app.Activity;
import android.app.Application;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class XbU7b {
    public static final Field aXYSYCVY;
    public static final Handler dUI84 = new Handler(Looper.getMainLooper());
    public static final Field eLbhX59K;
    public static final Class eszJ2B0a;
    public static final Method ivfTYNl;
    public static final Method osx7Pl0E;
    public static final Method zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Runnable {
        public final /* synthetic */ Application njNibPNp;
        public final /* synthetic */ LNd998w vo5p9AUA;

        public AAnYcst(Application application, LNd998w lNd998w) {
            this.njNibPNp = application;
            this.vo5p9AUA = lNd998w;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.njNibPNp.unregisterActivityLifecycleCallbacks(this.vo5p9AUA);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public final /* synthetic */ LNd998w njNibPNp;
        public final /* synthetic */ Object vo5p9AUA;

        public MY3jR(LNd998w lNd998w, Object obj) {
            this.njNibPNp = lNd998w;
            this.vo5p9AUA = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.njNibPNp.njNibPNp = this.vo5p9AUA;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements Runnable {
        public final /* synthetic */ Object njNibPNp;
        public final /* synthetic */ Object vo5p9AUA;

        public RFQ3AA8(Object obj, Object obj2) {
            this.njNibPNp = obj;
            this.vo5p9AUA = obj2;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                Method method = XbU7b.zDWsfFRp;
                if (method != null) {
                    method.invoke(this.njNibPNp, this.vo5p9AUA, Boolean.FALSE, "AppCompat recreation");
                } else {
                    XbU7b.ivfTYNl.invoke(this.njNibPNp, this.vo5p9AUA, Boolean.FALSE);
                }
            } catch (RuntimeException e10) {
                if (e10.getClass() == RuntimeException.class && e10.getMessage() != null && e10.getMessage().startsWith("Unable to stop")) {
                    throw e10;
                }
            } catch (Throwable unused) {
            }
        }
    }

    static {
        Class clsEszJ2B0a = eszJ2B0a();
        eszJ2B0a = clsEszJ2B0a;
        aXYSYCVY = aXYSYCVY();
        eLbhX59K = osx7Pl0E();
        zDWsfFRp = zDWsfFRp(clsEszJ2B0a);
        ivfTYNl = eLbhX59K(clsEszJ2B0a);
        osx7Pl0E = ivfTYNl(clsEszJ2B0a);
    }

    public static Field aXYSYCVY() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mMainThread");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean dUI84() {
        int i10 = Build.VERSION.SDK_INT;
        return i10 == 26 || i10 == 27;
    }

    public static Method eLbhX59K(Class cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Class eszJ2B0a() {
        try {
            return Class.forName("android.app.ActivityThread");
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Method ivfTYNl(Class cls) {
        if (dUI84() && cls != null) {
            try {
                Class cls2 = Integer.TYPE;
                Class cls3 = Boolean.TYPE;
                Method declaredMethod = cls.getDeclaredMethod("requestRelaunchActivity", IBinder.class, List.class, List.class, cls2, cls3, Configuration.class, Configuration.class, cls3, cls3);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public static boolean oZ7qYn(Object obj, int i10, Activity activity) {
        try {
            Object obj2 = eLbhX59K.get(activity);
            if (obj2 == obj && activity.hashCode() == i10) {
                dUI84.postAtFrontOfQueue(new RFQ3AA8(aXYSYCVY.get(activity), obj2));
                return true;
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static Field osx7Pl0E() {
        try {
            Field declaredField = Activity.class.getDeclaredField("mToken");
            declaredField.setAccessible(true);
            return declaredField;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean rjljd6i(Activity activity) {
        Object obj;
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
            return true;
        }
        if (dUI84() && osx7Pl0E == null) {
            return false;
        }
        if (ivfTYNl == null && zDWsfFRp == null) {
            return false;
        }
        try {
            Object obj2 = eLbhX59K.get(activity);
            if (obj2 == null || (obj = aXYSYCVY.get(activity)) == null) {
                return false;
            }
            Application application = activity.getApplication();
            LNd998w lNd998w = new LNd998w(activity);
            application.registerActivityLifecycleCallbacks(lNd998w);
            dUI84.post(new MY3jR(lNd998w, obj2));
            try {
                if (dUI84()) {
                    Method method = osx7Pl0E;
                    Boolean bool = Boolean.FALSE;
                    method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                } else {
                    activity.recreate();
                }
                return true;
            } finally {
                dUI84.post(new AAnYcst(application, lNd998w));
            }
        } catch (Throwable unused) {
            return false;
        }
    }

    public static Method zDWsfFRp(Class cls) {
        if (cls == null) {
            return null;
        }
        try {
            Method declaredMethod = cls.getDeclaredMethod("performStopActivity", IBinder.class, Boolean.TYPE, String.class);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Application.ActivityLifecycleCallbacks {
        public final int gmzPK;
        public Object njNibPNp;
        public Activity vo5p9AUA;
        public boolean zYD7SXW6 = false;
        public boolean xINpNt2d = false;
        public boolean fdmP9GD = false;

        public LNd998w(Activity activity) {
            this.vo5p9AUA = activity;
            this.gmzPK = activity.hashCode();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            if (this.vo5p9AUA == activity) {
                this.vo5p9AUA = null;
                this.xINpNt2d = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            if (!this.xINpNt2d || this.fdmP9GD || this.zYD7SXW6 || !XbU7b.oZ7qYn(this.njNibPNp, this.gmzPK, activity)) {
                return;
            }
            this.fdmP9GD = true;
            this.njNibPNp = null;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (this.vo5p9AUA == activity) {
                this.zYD7SXW6 = true;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }
    }
}
