package net.one97.paytm.nativesdk.Utils;

import android.animation.ValueAnimator;
import android.content.res.Resources;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class CustomSnackBar {
    private static final int ANIMATION_DURATION = 350;

    /* JADX INFO: compiled from: Obfuscated */
    public interface Duration {
        public static final int INDEFINATE = 0;
        public static final int LENGTH_LONG = 3500;
        public static final int LENGTH_SHORT = 2500;
    }

    public static void hideView(final CoordinatorLayout coordinatorLayout, final View view) {
        view.post(new Runnable() { // from class: net.one97.paytm.nativesdk.Utils.CustomSnackBar.3
            @Override // java.lang.Runnable
            public void run() {
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(view.getHeight(), 0);
                valueAnimatorOfInt.setInterpolator(new AccelerateInterpolator());
                valueAnimatorOfInt.setDuration(350L);
                valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: net.one97.paytm.nativesdk.Utils.CustomSnackBar.3.1
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public void onAnimationUpdate(ValueAnimator valueAnimator) {
                        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                        if (iIntValue > 0) {
                            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                            layoutParams.height = iIntValue;
                            view.setLayoutParams(layoutParams);
                        } else {
                            view.setVisibility(8);
                            AnonymousClass3 anonymousClass3 = AnonymousClass3.this;
                            coordinatorLayout.removeView(view);
                        }
                    }
                });
                valueAnimatorOfInt.start();
            }
        });
    }

    public static void showView(final CoordinatorLayout coordinatorLayout, final View view, int i10) {
        coordinatorLayout.addView(view);
        CoordinatorLayout.LayoutParams layoutParams = (CoordinatorLayout.LayoutParams) view.getLayoutParams();
        layoutParams.gravity = 48;
        ((ViewGroup.MarginLayoutParams) layoutParams).height = 1;
        view.setLayoutParams(layoutParams);
        view.setVisibility(0);
        view.measure(View.MeasureSpec.makeMeasureSpec(Resources.getSystem().getDisplayMetrics().widthPixels, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        final int measuredHeight = view.getMeasuredHeight();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(1, measuredHeight);
        valueAnimatorOfInt.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfInt.setDuration(350L);
        valueAnimatorOfInt.setStartDelay(350L);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: net.one97.paytm.nativesdk.Utils.CustomSnackBar.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                if (measuredHeight > iIntValue) {
                    ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                    layoutParams2.height = iIntValue;
                    view.setLayoutParams(layoutParams2);
                } else {
                    ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                    layoutParams3.height = -2;
                    view.setLayoutParams(layoutParams3);
                }
            }
        });
        if (i10 > 0) {
            new Handler().postDelayed(new Runnable() { // from class: net.one97.paytm.nativesdk.Utils.CustomSnackBar.2
                @Override // java.lang.Runnable
                public void run() {
                    CustomSnackBar.hideView(coordinatorLayout, view);
                }
            }, i10);
        }
        valueAnimatorOfInt.start();
    }
}
