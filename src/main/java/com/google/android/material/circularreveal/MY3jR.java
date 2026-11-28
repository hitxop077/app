package com.google.android.material.circularreveal;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.util.Property;
import android.view.View;
import android.view.ViewAnimationUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class MY3jR {

    /* JADX INFO: renamed from: com.google.android.material.circularreveal.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C0853MY3jR extends AnimatorListenerAdapter {
        public final /* synthetic */ RFQ3AA8 eszJ2B0a;

        public C0853MY3jR(RFQ3AA8 rfq3aa8) {
            this.eszJ2B0a = rfq3aa8;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.eszJ2B0a.eszJ2B0a();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.eszJ2B0a.zDWsfFRp();
        }
    }

    public static Animator.AnimatorListener aXYSYCVY(RFQ3AA8 rfq3aa8) {
        return new C0853MY3jR(rfq3aa8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Animator eszJ2B0a(RFQ3AA8 rfq3aa8, float f10, float f11, float f12) {
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(rfq3aa8, (Property<RFQ3AA8, V>) RFQ3AA8.C0854RFQ3AA8.eszJ2B0a, RFQ3AA8.AAnYcst.aXYSYCVY, new RFQ3AA8.N1vNRFSd(f10, f11, f12));
        RFQ3AA8.N1vNRFSd revealInfo = rfq3aa8.getRevealInfo();
        if (revealInfo == null) {
            throw new IllegalStateException("Caller must set a non-null RevealInfo before calling this.");
        }
        Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal((View) rfq3aa8, (int) f10, (int) f11, revealInfo.eLbhX59K, f12);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfObject, animatorCreateCircularReveal);
        return animatorSet;
    }
}
