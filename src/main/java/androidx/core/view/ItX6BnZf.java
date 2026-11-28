package androidx.core.view;

import android.view.MotionEvent;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class ItX6BnZf {
    public static int aXYSYCVY(MotionEvent motionEvent) {
        return motionEvent.getActionIndex();
    }

    public static int eLbhX59K(MotionEvent motionEvent) {
        return motionEvent.getActionMasked();
    }

    public static int eszJ2B0a(MotionEvent motionEvent, int i10) {
        return motionEvent.findPointerIndex(i10);
    }

    public static float ivfTYNl(MotionEvent motionEvent, int i10) {
        return motionEvent.getX(i10);
    }

    public static boolean osx7Pl0E(MotionEvent motionEvent, int i10) {
        return (motionEvent.getSource() & i10) == i10;
    }

    public static int zDWsfFRp(MotionEvent motionEvent, int i10) {
        return motionEvent.getPointerId(i10);
    }
}
