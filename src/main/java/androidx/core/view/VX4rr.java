package androidx.core.view;

import android.os.Build;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class VX4rr {
    public static Map eszJ2B0a = Collections.synchronizedMap(new WeakHashMap());

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static float eszJ2B0a(VelocityTracker velocityTracker, int i10) {
            return velocityTracker.getAxisVelocity(i10);
        }
    }

    public static void aXYSYCVY(VelocityTracker velocityTracker, int i10) {
        eLbhX59K(velocityTracker, i10, Float.MAX_VALUE);
    }

    public static void eLbhX59K(VelocityTracker velocityTracker, int i10, float f10) {
        velocityTracker.computeCurrentVelocity(i10, f10);
        ZnYtB8l znYtB8lIvfTYNl = ivfTYNl(velocityTracker);
        if (znYtB8lIvfTYNl != null) {
            znYtB8lIvfTYNl.eLbhX59K(i10, f10);
        }
    }

    public static void eszJ2B0a(VelocityTracker velocityTracker, MotionEvent motionEvent) {
        velocityTracker.addMovement(motionEvent);
        if (Build.VERSION.SDK_INT < 34 && motionEvent.getSource() == 4194304) {
            if (!eszJ2B0a.containsKey(velocityTracker)) {
                eszJ2B0a.put(velocityTracker, new ZnYtB8l());
            }
            ((ZnYtB8l) eszJ2B0a.get(velocityTracker)).eszJ2B0a(motionEvent);
        }
    }

    public static ZnYtB8l ivfTYNl(VelocityTracker velocityTracker) {
        return (ZnYtB8l) eszJ2B0a.get(velocityTracker);
    }

    public static float zDWsfFRp(VelocityTracker velocityTracker, int i10) {
        if (Build.VERSION.SDK_INT >= 34) {
            return MY3jR.eszJ2B0a(velocityTracker, i10);
        }
        if (i10 == 0) {
            return velocityTracker.getXVelocity();
        }
        if (i10 == 1) {
            return velocityTracker.getYVelocity();
        }
        ZnYtB8l znYtB8lIvfTYNl = ivfTYNl(velocityTracker);
        if (znYtB8lIvfTYNl != null) {
            return znYtB8lIvfTYNl.zDWsfFRp(i10);
        }
        return 0.0f;
    }
}
