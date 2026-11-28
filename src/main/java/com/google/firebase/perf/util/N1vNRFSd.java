package com.google.firebase.perf.util;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class N1vNRFSd implements ViewTreeObserver.OnDrawListener {
    public final Runnable gmzPK;
    public final Handler njNibPNp = new Handler(Looper.getMainLooper());
    public final AtomicReference vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnAttachStateChangeListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            view.getViewTreeObserver().addOnDrawListener(N1vNRFSd.this);
            view.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            view.removeOnAttachStateChangeListener(this);
        }
    }

    public N1vNRFSd(View view, Runnable runnable) {
        this.vo5p9AUA = new AtomicReference(view);
        this.gmzPK = runnable;
    }

    public static boolean aXYSYCVY(View view) {
        return view.getViewTreeObserver().isAlive() && eLbhX59K(view);
    }

    public static boolean eLbhX59K(View view) {
        return view.isAttachedToWindow();
    }

    public static /* synthetic */ void eszJ2B0a(N1vNRFSd n1vNRFSd, View view) {
        n1vNRFSd.getClass();
        view.getViewTreeObserver().removeOnDrawListener(n1vNRFSd);
    }

    public static void zDWsfFRp(View view, Runnable runnable) {
        N1vNRFSd n1vNRFSd = new N1vNRFSd(view, runnable);
        if (Build.VERSION.SDK_INT >= 26 || aXYSYCVY(view)) {
            view.getViewTreeObserver().addOnDrawListener(n1vNRFSd);
        } else {
            view.addOnAttachStateChangeListener(n1vNRFSd.new MY3jR());
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public void onDraw() {
        final View view = (View) this.vo5p9AUA.getAndSet(null);
        if (view == null) {
            return;
        }
        view.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.google.firebase.perf.util.LNd998w
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                N1vNRFSd.eszJ2B0a(this.njNibPNp, view);
            }
        });
        this.njNibPNp.postAtFrontOfQueue(this.gmzPK);
    }
}
