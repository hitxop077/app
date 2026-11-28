package rsd3jae;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.RoundedCorner;
import android.view.View;
import android.view.WindowInsets;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.ZKBAd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class GU39Hcg extends rsd3jae.MY3jR {
    public final float dUI84;
    public final float oZ7qYn;
    public Integer q1ORKN;
    public Rect qLLw0g;
    public float rjljd6i;
    public Rect zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends AnimatorListenerAdapter {
        public final /* synthetic */ View eszJ2B0a;

        public MY3jR(View view) {
            this.eszJ2B0a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            View view = this.eszJ2B0a;
            if (view != null) {
                view.setVisibility(0);
            }
        }
    }

    public GU39Hcg(View view) {
        super(view);
        Resources resources = view.getResources();
        this.dUI84 = resources.getDimension(g13xi.N1vNRFSd.m3_back_progress_main_container_min_edge_gap);
        this.oZ7qYn = resources.getDimension(g13xi.N1vNRFSd.m3_back_progress_main_container_max_translation_y);
    }

    public void dUI84(View view) {
        if (super.aXYSYCVY() == null) {
            return;
        }
        AnimatorSet animatorSetRjljd6i = rjljd6i(view);
        View view2 = this.aXYSYCVY;
        if (view2 instanceof ClippableRoundedCornerLayout) {
            animatorSetRjljd6i.playTogether(oZ7qYn((ClippableRoundedCornerLayout) view2));
        }
        animatorSetRjljd6i.setDuration(this.ivfTYNl);
        animatorSetRjljd6i.start();
        rJCQt16();
    }

    public void jAM6dcNA(float f10, View view) {
        this.zPJpxWz = ZKBAd.eLbhX59K(this.aXYSYCVY);
        if (view != null) {
            this.qLLw0g = ZKBAd.aXYSYCVY(this.aXYSYCVY, view);
        }
        this.rjljd6i = f10;
    }

    public final boolean mTWLV() {
        int[] iArr = new int[2];
        this.aXYSYCVY.getLocationOnScreen(iArr);
        return iArr[1] == 0;
    }

    public void n84TFkA9(androidx.activity.AAnYcst aAnYcst, View view, float f10) {
        if (super.ivfTYNl(aAnYcst) == null) {
            return;
        }
        if (view != null && view.getVisibility() != 4) {
            view.setVisibility(4);
        }
        oyaOvpOs(aAnYcst.eszJ2B0a(), aAnYcst.aXYSYCVY() == 0, aAnYcst.eLbhX59K(), f10);
    }

    public final ValueAnimator oZ7qYn(final ClippableRoundedCornerLayout clippableRoundedCornerLayout) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(clippableRoundedCornerLayout.getCornerRadius(), qLLw0g());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: rsd3jae.W7Cnq5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                clippableRoundedCornerLayout.ivfTYNl(((Float) valueAnimator.getAnimatedValue()).floatValue());
            }
        });
        return valueAnimatorOfFloat;
    }

    public void oyaOvpOs(float f10, boolean z10, float f11, float f12) {
        float fEszJ2B0a = eszJ2B0a(f10);
        float width = this.aXYSYCVY.getWidth();
        float height = this.aXYSYCVY.getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float fEszJ2B0a2 = dkax3h0.MY3jR.eszJ2B0a(1.0f, 0.9f, fEszJ2B0a);
        float fEszJ2B0a3 = dkax3h0.MY3jR.eszJ2B0a(0.0f, Math.max(0.0f, ((width - (0.9f * width)) / 2.0f) - this.dUI84), fEszJ2B0a) * (z10 ? 1 : -1);
        float fMin = Math.min(Math.max(0.0f, ((height - (fEszJ2B0a2 * height)) / 2.0f) - this.dUI84), this.oZ7qYn);
        float f13 = f11 - this.rjljd6i;
        float fEszJ2B0a4 = dkax3h0.MY3jR.eszJ2B0a(0.0f, fMin, Math.abs(f13) / height) * Math.signum(f13);
        this.aXYSYCVY.setScaleX(fEszJ2B0a2);
        this.aXYSYCVY.setScaleY(fEszJ2B0a2);
        this.aXYSYCVY.setTranslationX(fEszJ2B0a3);
        this.aXYSYCVY.setTranslationY(fEszJ2B0a4);
        View view = this.aXYSYCVY;
        if (view instanceof ClippableRoundedCornerLayout) {
            ((ClippableRoundedCornerLayout) view).ivfTYNl(dkax3h0.MY3jR.eszJ2B0a(qLLw0g(), f12, fEszJ2B0a));
        }
    }

    public Rect q1ORKN() {
        return this.qLLw0g;
    }

    public int qLLw0g() {
        if (this.q1ORKN == null) {
            this.q1ORKN = Integer.valueOf(mTWLV() ? uYRSwDm() : 0);
        }
        return this.q1ORKN.intValue();
    }

    public final void rJCQt16() {
        this.rjljd6i = 0.0f;
        this.zPJpxWz = null;
        this.qLLw0g = null;
    }

    public final AnimatorSet rjljd6i(View view) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.aXYSYCVY, (Property<View, Float>) View.SCALE_X, 1.0f), ObjectAnimator.ofFloat(this.aXYSYCVY, (Property<View, Float>) View.SCALE_Y, 1.0f), ObjectAnimator.ofFloat(this.aXYSYCVY, (Property<View, Float>) View.TRANSLATION_X, 0.0f), ObjectAnimator.ofFloat(this.aXYSYCVY, (Property<View, Float>) View.TRANSLATION_Y, 0.0f));
        animatorSet.addListener(new MY3jR(view));
        return animatorSet;
    }

    public void rtsRj(androidx.activity.AAnYcst aAnYcst, View view) {
        super.zDWsfFRp(aAnYcst);
        jAM6dcNA(aAnYcst.eLbhX59K(), view);
    }

    public Rect uTIfLNK0() {
        return this.zPJpxWz;
    }

    public final int uYRSwDm() {
        WindowInsets rootWindowInsets;
        if (Build.VERSION.SDK_INT < 31 || (rootWindowInsets = this.aXYSYCVY.getRootWindowInsets()) == null) {
            return 0;
        }
        return Math.max(Math.max(yxejkub(rootWindowInsets, 0), yxejkub(rootWindowInsets, 1)), Math.max(yxejkub(rootWindowInsets, 3), yxejkub(rootWindowInsets, 2)));
    }

    public final int yxejkub(WindowInsets windowInsets, int i10) {
        RoundedCorner roundedCorner = windowInsets.getRoundedCorner(i10);
        if (roundedCorner != null) {
            return roundedCorner.getRadius();
        }
        return 0;
    }

    public void zPJpxWz(long j10, View view) {
        AnimatorSet animatorSetRjljd6i = rjljd6i(view);
        animatorSetRjljd6i.setDuration(j10);
        animatorSetRjljd6i.start();
        rJCQt16();
    }
}
