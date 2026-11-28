package com.google.android.material.internal;

import android.animation.ValueAnimator;
import android.view.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class U080F implements ValueAnimator.AnimatorUpdateListener {
    public final View[] aXYSYCVY;
    public final MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void eszJ2B0a(ValueAnimator valueAnimator, View view);
    }

    public U080F(MY3jR mY3jR, View... viewArr) {
        this.eszJ2B0a = mY3jR;
        this.aXYSYCVY = viewArr;
    }

    public static void dUI84(ValueAnimator valueAnimator, View view) {
        view.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static U080F ivfTYNl(View... viewArr) {
        return new U080F(new MY3jR() { // from class: com.google.android.material.internal.SFMiYa
            @Override // com.google.android.material.internal.U080F.MY3jR
            public final void eszJ2B0a(ValueAnimator valueAnimator, View view) {
                U080F.dUI84(valueAnimator, view);
            }
        }, viewArr);
    }

    public static void oZ7qYn(ValueAnimator valueAnimator, View view) {
        Float f10 = (Float) valueAnimator.getAnimatedValue();
        view.setScaleX(f10.floatValue());
        view.setScaleY(f10.floatValue());
    }

    public static U080F osx7Pl0E(View... viewArr) {
        return new U080F(new MY3jR() { // from class: com.google.android.material.internal.VVpVRy
            @Override // com.google.android.material.internal.U080F.MY3jR
            public final void eszJ2B0a(ValueAnimator valueAnimator, View view) {
                U080F.oZ7qYn(valueAnimator, view);
            }
        }, viewArr);
    }

    public static U080F q1ORKN(View... viewArr) {
        return new U080F(new MY3jR() { // from class: com.google.android.material.internal.Bv3FS
            @Override // com.google.android.material.internal.U080F.MY3jR
            public final void eszJ2B0a(ValueAnimator valueAnimator, View view) {
                U080F.zPJpxWz(valueAnimator, view);
            }
        }, viewArr);
    }

    public static U080F qLLw0g(View... viewArr) {
        return new U080F(new MY3jR() { // from class: com.google.android.material.internal.Lx1jI
            @Override // com.google.android.material.internal.U080F.MY3jR
            public final void eszJ2B0a(ValueAnimator valueAnimator, View view) {
                U080F.rjljd6i(valueAnimator, view);
            }
        }, viewArr);
    }

    public static void rjljd6i(ValueAnimator valueAnimator, View view) {
        view.setTranslationX(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static void zPJpxWz(ValueAnimator valueAnimator, View view) {
        view.setTranslationY(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        for (View view : this.aXYSYCVY) {
            this.eszJ2B0a.eszJ2B0a(valueAnimator, view);
        }
    }
}
