package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public abstract class ExpandableTransformationBehavior extends ExpandableBehavior {
    public AnimatorSet vo5p9AUA;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends AnimatorListenerAdapter {
        public MY3jR() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ExpandableTransformationBehavior.this.vo5p9AUA = null;
        }
    }

    public ExpandableTransformationBehavior() {
    }

    public abstract AnimatorSet osx7Pl0E(View view, View view2, boolean z10, boolean z11);

    @Override // com.google.android.material.transformation.ExpandableBehavior
    public boolean zDWsfFRp(View view, View view2, boolean z10, boolean z11) {
        AnimatorSet animatorSet = this.vo5p9AUA;
        boolean z12 = animatorSet != null;
        if (z12) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSetOsx7Pl0E = osx7Pl0E(view, view2, z10, z12);
        this.vo5p9AUA = animatorSetOsx7Pl0E;
        animatorSetOsx7Pl0E.addListener(new MY3jR());
        this.vo5p9AUA.start();
        if (!z11) {
            this.vo5p9AUA.end();
        }
        return true;
    }

    public ExpandableTransformationBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
