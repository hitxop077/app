package androidx.core.view;

import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class QChIE25g implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
    private final Runnable gmzPK;
    private final View njNibPNp;
    public ViewTreeObserver vo5p9AUA;

    public QChIE25g(View view, Runnable runnable) {
        this.njNibPNp = view;
        this.vo5p9AUA = view.getViewTreeObserver();
        this.gmzPK = runnable;
    }

    public static QChIE25g eszJ2B0a(View view, Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        if (runnable == null) {
            throw new NullPointerException("runnable == null");
        }
        QChIE25g qChIE25g = new QChIE25g(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(qChIE25g);
        view.addOnAttachStateChangeListener(qChIE25g);
        return qChIE25g;
    }

    public void aXYSYCVY() {
        if (this.vo5p9AUA.isAlive()) {
            this.vo5p9AUA.removeOnPreDrawListener(this);
        } else {
            this.njNibPNp.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.njNibPNp.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        aXYSYCVY();
        this.gmzPK.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.vo5p9AUA = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        aXYSYCVY();
    }
}
