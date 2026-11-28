package androidx.core.view;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.Interpolator;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ROakya {
    public final WeakReference eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends AnimatorListenerAdapter {
        public final /* synthetic */ View aXYSYCVY;
        public final /* synthetic */ CPitRVD eszJ2B0a;

        public MY3jR(CPitRVD cPitRVD, View view) {
            this.eszJ2B0a = cPitRVD;
            this.aXYSYCVY = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.eszJ2B0a.eszJ2B0a(this.aXYSYCVY);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.eszJ2B0a.aXYSYCVY(this.aXYSYCVY);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.eszJ2B0a.eLbhX59K(this.aXYSYCVY);
        }
    }

    public ROakya(View view) {
        this.eszJ2B0a = new WeakReference(view);
    }

    public ROakya aXYSYCVY(float f10) {
        View view = (View) this.eszJ2B0a.get();
        if (view != null) {
            view.animate().alpha(f10);
        }
        return this;
    }

    public ROakya dUI84(CPitRVD cPitRVD) {
        View view = (View) this.eszJ2B0a.get();
        if (view != null) {
            oZ7qYn(view, cPitRVD);
        }
        return this;
    }

    public void eLbhX59K() {
        View view = (View) this.eszJ2B0a.get();
        if (view != null) {
            view.animate().cancel();
        }
    }

    public ROakya ivfTYNl(long j10) {
        View view = (View) this.eszJ2B0a.get();
        if (view != null) {
            view.animate().setDuration(j10);
        }
        return this;
    }

    public final void oZ7qYn(View view, CPitRVD cPitRVD) {
        if (cPitRVD != null) {
            view.animate().setListener(new MY3jR(cPitRVD, view));
        } else {
            view.animate().setListener(null);
        }
    }

    public ROakya osx7Pl0E(Interpolator interpolator) {
        View view = (View) this.eszJ2B0a.get();
        if (view != null) {
            view.animate().setInterpolator(interpolator);
        }
        return this;
    }

    public ROakya q1ORKN(float f10) {
        View view = (View) this.eszJ2B0a.get();
        if (view != null) {
            view.animate().translationY(f10);
        }
        return this;
    }

    public void qLLw0g() {
        View view = (View) this.eszJ2B0a.get();
        if (view != null) {
            view.animate().start();
        }
    }

    public ROakya rjljd6i(long j10) {
        View view = (View) this.eszJ2B0a.get();
        if (view != null) {
            view.animate().setStartDelay(j10);
        }
        return this;
    }

    public long zDWsfFRp() {
        View view = (View) this.eszJ2B0a.get();
        if (view != null) {
            return view.animate().getDuration();
        }
        return 0L;
    }

    public ROakya zPJpxWz(final AjKBk ajKBk) {
        final View view = (View) this.eszJ2B0a.get();
        if (view != null) {
            view.animate().setUpdateListener(ajKBk != null ? new ValueAnimator.AnimatorUpdateListener() { // from class: androidx.core.view.VaiTyLF
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    ajKBk.eszJ2B0a(view);
                }
            } : null);
        }
        return this;
    }
}
