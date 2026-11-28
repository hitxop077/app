package com.google.android.material.navigation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.graphics.Color;
import android.view.View;
import androidx.drawerlayout.widget.DrawerLayout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AAnYcst {
    public static final int eszJ2B0a = Color.alpha(-1728053248);

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends AnimatorListenerAdapter {
        public final /* synthetic */ View aXYSYCVY;
        public final /* synthetic */ DrawerLayout eszJ2B0a;

        public MY3jR(DrawerLayout drawerLayout, View view) {
            this.eszJ2B0a = drawerLayout;
            this.aXYSYCVY = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.eszJ2B0a.dUI84(this.aXYSYCVY, false);
            this.eszJ2B0a.setScrimColor(-1728053248);
        }
    }

    public static Animator.AnimatorListener aXYSYCVY(DrawerLayout drawerLayout, View view) {
        return new MY3jR(drawerLayout, view);
    }

    public static ValueAnimator.AnimatorUpdateListener eLbhX59K(final DrawerLayout drawerLayout) {
        return new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.navigation.MY3jR
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                drawerLayout.setScrimColor(xg1i86h.LNd998w.mTWLV(-1728053248, dkax3h0.MY3jR.eLbhX59K(AAnYcst.eszJ2B0a, 0, valueAnimator.getAnimatedFraction())));
            }
        };
    }
}
