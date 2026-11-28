package com.google.android.material.search;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class RkdvoZ extends AnimatorListenerAdapter {
    public final /* synthetic */ LksRT6 eszJ2B0a;

    public RkdvoZ(LksRT6 lksRT6) {
        this.eszJ2B0a = lksRT6;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        if (!this.eszJ2B0a.eszJ2B0a.yxejkub()) {
            this.eszJ2B0a.eszJ2B0a.bsO5Vo();
        }
        this.eszJ2B0a.eszJ2B0a.setTransitionState(SearchView.AAnYcst.SHOWN);
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        this.eszJ2B0a.eLbhX59K.setVisibility(0);
        this.eszJ2B0a.eszJ2B0a.setTransitionState(SearchView.AAnYcst.SHOWING);
    }
}
