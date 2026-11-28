package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JmXmcSi {
    public final ArrayList eszJ2B0a = new ArrayList();
    public AAnYcst aXYSYCVY = null;
    public ValueAnimator eLbhX59K = null;
    public final Animator.AnimatorListener zDWsfFRp = new MY3jR();

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public final ValueAnimator aXYSYCVY;
        public final int[] eszJ2B0a;

        public AAnYcst(int[] iArr, ValueAnimator valueAnimator) {
            this.eszJ2B0a = iArr;
            this.aXYSYCVY = valueAnimator;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends AnimatorListenerAdapter {
        public MY3jR() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            JmXmcSi jmXmcSi = JmXmcSi.this;
            if (jmXmcSi.eLbhX59K == animator) {
                jmXmcSi.eLbhX59K = null;
            }
        }
    }

    public void eszJ2B0a(int[] iArr, ValueAnimator valueAnimator) {
        AAnYcst aAnYcst = new AAnYcst(iArr, valueAnimator);
        valueAnimator.addListener(this.zDWsfFRp);
        this.eszJ2B0a.add(aAnYcst);
    }
}
