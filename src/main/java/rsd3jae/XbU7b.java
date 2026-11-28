package rsd3jae;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class XbU7b extends rsd3jae.MY3jR {
    public final float dUI84;
    public final float oZ7qYn;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public class MY3jR extends AnimatorListenerAdapter {
        public MY3jR() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            XbU7b.this.aXYSYCVY.setTranslationY(0.0f);
            XbU7b.this.qLLw0g(0.0f);
        }
    }

    public XbU7b(View view) {
        super(view);
        Resources resources = view.getResources();
        this.dUI84 = resources.getDimension(g13xi.N1vNRFSd.m3_back_progress_bottom_container_max_scale_x_distance);
        this.oZ7qYn = resources.getDimension(g13xi.N1vNRFSd.m3_back_progress_bottom_container_max_scale_y_distance);
    }

    public final Animator dUI84() {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.aXYSYCVY, (Property<View, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.aXYSYCVY, (Property<View, Float>) View.SCALE_Y, 1.0f));
        View view = this.aXYSYCVY;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                animatorSet.playTogether(ObjectAnimator.ofFloat(viewGroup.getChildAt(i10), (Property<View, Float>) View.SCALE_Y, 1.0f));
            }
        }
        animatorSet.setInterpolator(new u59z72tu.AAnYcst());
        return animatorSet;
    }

    public void oZ7qYn(androidx.activity.AAnYcst aAnYcst, Animator.AnimatorListener animatorListener) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.aXYSYCVY, (Property<View, Float>) View.TRANSLATION_Y, this.aXYSYCVY.getHeight() * this.aXYSYCVY.getScaleY());
        objectAnimatorOfFloat.setInterpolator(new u59z72tu.AAnYcst());
        objectAnimatorOfFloat.setDuration(dkax3h0.MY3jR.eLbhX59K(this.eLbhX59K, this.zDWsfFRp, aAnYcst.eszJ2B0a()));
        objectAnimatorOfFloat.addListener(new MY3jR());
        if (animatorListener != null) {
            objectAnimatorOfFloat.addListener(animatorListener);
        }
        objectAnimatorOfFloat.start();
    }

    public void osx7Pl0E() {
        if (super.aXYSYCVY() == null) {
            return;
        }
        Animator animatorDUI84 = dUI84();
        animatorDUI84.setDuration(this.ivfTYNl);
        animatorDUI84.start();
    }

    public void q1ORKN(androidx.activity.AAnYcst aAnYcst) {
        if (super.ivfTYNl(aAnYcst) == null) {
            return;
        }
        qLLw0g(aAnYcst.eszJ2B0a());
    }

    public void qLLw0g(float f10) {
        float fEszJ2B0a = eszJ2B0a(f10);
        float width = this.aXYSYCVY.getWidth();
        float height = this.aXYSYCVY.getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float f11 = this.dUI84 / width;
        float f12 = this.oZ7qYn / height;
        float fEszJ2B0a2 = 1.0f - dkax3h0.MY3jR.eszJ2B0a(0.0f, f11, fEszJ2B0a);
        float fEszJ2B0a3 = 1.0f - dkax3h0.MY3jR.eszJ2B0a(0.0f, f12, fEszJ2B0a);
        this.aXYSYCVY.setScaleX(fEszJ2B0a2);
        this.aXYSYCVY.setPivotY(height);
        this.aXYSYCVY.setScaleY(fEszJ2B0a3);
        View view = this.aXYSYCVY;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                View childAt = viewGroup.getChildAt(i10);
                childAt.setPivotY(-childAt.getTop());
                childAt.setScaleY(fEszJ2B0a3 != 0.0f ? fEszJ2B0a2 / fEszJ2B0a3 : 1.0f);
            }
        }
    }

    public void rjljd6i(androidx.activity.AAnYcst aAnYcst, Animator.AnimatorListener animatorListener) {
        Animator animatorDUI84 = dUI84();
        animatorDUI84.setDuration(dkax3h0.MY3jR.eLbhX59K(this.eLbhX59K, this.zDWsfFRp, aAnYcst.eszJ2B0a()));
        if (animatorListener != null) {
            animatorDUI84.addListener(animatorListener);
        }
        animatorDUI84.start();
    }

    public void zPJpxWz(androidx.activity.AAnYcst aAnYcst) {
        super.zDWsfFRp(aAnYcst);
    }
}
