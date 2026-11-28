package com.google.android.material.internal;

import android.animation.ValueAnimator;
import android.view.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class W7Cnq5 implements ValueAnimator.AnimatorUpdateListener {
    public final View aXYSYCVY;
    public final float[] eLbhX59K = new float[2];
    public final View eszJ2B0a;

    public W7Cnq5(View view, View view2) {
        this.eszJ2B0a = view;
        this.aXYSYCVY = view2;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        GU39Hcg.eszJ2B0a(((Float) valueAnimator.getAnimatedValue()).floatValue(), this.eLbhX59K);
        View view = this.eszJ2B0a;
        if (view != null) {
            view.setAlpha(this.eLbhX59K[0]);
        }
        View view2 = this.aXYSYCVY;
        if (view2 != null) {
            view2.setAlpha(this.eLbhX59K[1]);
        }
    }
}
