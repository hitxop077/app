package androidx.core.view;

import android.content.Context;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class O5Z56VT6 {
    public final GestureDetector eszJ2B0a;

    public O5Z56VT6(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this(context, onGestureListener, null);
    }

    public void aXYSYCVY(boolean z10) {
        this.eszJ2B0a.setIsLongpressEnabled(z10);
    }

    public boolean eszJ2B0a(MotionEvent motionEvent) {
        return this.eszJ2B0a.onTouchEvent(motionEvent);
    }

    public O5Z56VT6(Context context, GestureDetector.OnGestureListener onGestureListener, Handler handler) {
        this.eszJ2B0a = new GestureDetector(context, onGestureListener, handler);
    }
}
