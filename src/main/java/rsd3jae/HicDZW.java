package rsd3jae;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.AXWzg4r;
import androidx.core.view.B7egvu;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class HicDZW extends rsd3jae.MY3jR {
    public final float dUI84;
    public final float oZ7qYn;
    public final float rjljd6i;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends AnimatorListenerAdapter {
        public final /* synthetic */ int aXYSYCVY;
        public final /* synthetic */ boolean eszJ2B0a;

        public MY3jR(boolean z10, int i10) {
            this.eszJ2B0a = z10;
            this.aXYSYCVY = i10;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            HicDZW.this.aXYSYCVY.setTranslationX(0.0f);
            HicDZW.this.qLLw0g(0.0f, this.eszJ2B0a, this.aXYSYCVY);
        }
    }

    public HicDZW(View view) {
        super(view);
        Resources resources = view.getResources();
        this.dUI84 = resources.getDimension(g13xi.N1vNRFSd.m3_back_progress_side_container_max_scale_x_distance_shrink);
        this.oZ7qYn = resources.getDimension(g13xi.N1vNRFSd.m3_back_progress_side_container_max_scale_x_distance_grow);
        this.rjljd6i = resources.getDimension(g13xi.N1vNRFSd.m3_back_progress_side_container_max_scale_y_distance);
    }

    public final boolean dUI84(int i10, int i11) {
        return (AXWzg4r.aXYSYCVY(i10, B7egvu.mK94T(this.aXYSYCVY)) & i11) == i11;
    }

    public void oZ7qYn(androidx.activity.AAnYcst aAnYcst, int i10, Animator.AnimatorListener animatorListener, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        boolean z10 = aAnYcst.aXYSYCVY() == 0;
        boolean zDUI84 = dUI84(i10, 3);
        float width = (this.aXYSYCVY.getWidth() * this.aXYSYCVY.getScaleX()) + rjljd6i(zDUI84);
        View view = this.aXYSYCVY;
        Property property = View.TRANSLATION_X;
        if (zDUI84) {
            width = -width;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) property, width);
        if (animatorUpdateListener != null) {
            objectAnimatorOfFloat.addUpdateListener(animatorUpdateListener);
        }
        objectAnimatorOfFloat.setInterpolator(new u59z72tu.AAnYcst());
        objectAnimatorOfFloat.setDuration(dkax3h0.MY3jR.eLbhX59K(this.eLbhX59K, this.zDWsfFRp, aAnYcst.eszJ2B0a()));
        objectAnimatorOfFloat.addListener(new MY3jR(z10, i10));
        if (animatorListener != null) {
            objectAnimatorOfFloat.addListener(animatorListener);
        }
        objectAnimatorOfFloat.start();
    }

    public void osx7Pl0E() {
        if (super.aXYSYCVY() == null) {
            return;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.aXYSYCVY, (Property<View, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.aXYSYCVY, (Property<View, Float>) View.SCALE_Y, 1.0f));
        View view = this.aXYSYCVY;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
                animatorSet.playTogether(ObjectAnimator.ofFloat(viewGroup.getChildAt(i10), (Property<View, Float>) View.SCALE_Y, 1.0f));
            }
        }
        animatorSet.setDuration(this.ivfTYNl);
        animatorSet.start();
    }

    public void q1ORKN(androidx.activity.AAnYcst aAnYcst, int i10) {
        if (super.ivfTYNl(aAnYcst) == null) {
            return;
        }
        qLLw0g(aAnYcst.eszJ2B0a(), aAnYcst.aXYSYCVY() == 0, i10);
    }

    public void qLLw0g(float f10, boolean z10, int i10) {
        float fEszJ2B0a = eszJ2B0a(f10);
        boolean zDUI84 = dUI84(i10, 3);
        boolean z11 = z10 == zDUI84;
        int width = this.aXYSYCVY.getWidth();
        int height = this.aXYSYCVY.getHeight();
        float f11 = width;
        if (f11 > 0.0f) {
            float f12 = height;
            if (f12 <= 0.0f) {
                return;
            }
            float f13 = this.dUI84 / f11;
            float f14 = this.oZ7qYn / f11;
            float f15 = this.rjljd6i / f12;
            View view = this.aXYSYCVY;
            if (zDUI84) {
                f11 = 0.0f;
            }
            view.setPivotX(f11);
            if (!z11) {
                f14 = -f13;
            }
            float fEszJ2B0a2 = dkax3h0.MY3jR.eszJ2B0a(0.0f, f14, fEszJ2B0a);
            float f16 = fEszJ2B0a2 + 1.0f;
            this.aXYSYCVY.setScaleX(f16);
            float fEszJ2B0a3 = 1.0f - dkax3h0.MY3jR.eszJ2B0a(0.0f, f15, fEszJ2B0a);
            this.aXYSYCVY.setScaleY(fEszJ2B0a3);
            View view2 = this.aXYSYCVY;
            if (view2 instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view2;
                for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                    View childAt = viewGroup.getChildAt(i11);
                    childAt.setPivotX(zDUI84 ? (width - childAt.getRight()) + childAt.getWidth() : -childAt.getLeft());
                    childAt.setPivotY(-childAt.getTop());
                    float f17 = z11 ? 1.0f - fEszJ2B0a2 : 1.0f;
                    float f18 = fEszJ2B0a3 != 0.0f ? (f16 / fEszJ2B0a3) * f17 : 1.0f;
                    childAt.setScaleX(f17);
                    childAt.setScaleY(f18);
                }
            }
        }
    }

    public final int rjljd6i(boolean z10) {
        ViewGroup.LayoutParams layoutParams = this.aXYSYCVY.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return 0;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return z10 ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
    }

    public void zPJpxWz(androidx.activity.AAnYcst aAnYcst) {
        super.zDWsfFRp(aAnYcst);
    }
}
