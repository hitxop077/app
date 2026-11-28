package com.google.android.material.transformation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import dkax3h0.AAnYcst;
import dkax3h0.HicDZW;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public class FabTransformationScrimBehavior extends ExpandableTransformationBehavior {
    public final HicDZW gmzPK;
    public final HicDZW zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends AnimatorListenerAdapter {
        public final /* synthetic */ View aXYSYCVY;
        public final /* synthetic */ boolean eszJ2B0a;

        public MY3jR(boolean z10, View view) {
            this.eszJ2B0a = z10;
            this.aXYSYCVY = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.eszJ2B0a) {
                return;
            }
            this.aXYSYCVY.setVisibility(4);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.eszJ2B0a) {
                this.aXYSYCVY.setVisibility(0);
            }
        }
    }

    public FabTransformationScrimBehavior() {
        this.gmzPK = new HicDZW(75L, 150L);
        this.zYD7SXW6 = new HicDZW(0L, 150L);
    }

    public final void dUI84(View view, boolean z10, boolean z11, List list, List list2) {
        ObjectAnimator objectAnimatorOfFloat;
        HicDZW hicDZW = z10 ? this.gmzPK : this.zYD7SXW6;
        if (z10) {
            if (!z11) {
                view.setAlpha(0.0f);
            }
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 1.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.ALPHA, 0.0f);
        }
        hicDZW.eszJ2B0a(objectAnimatorOfFloat);
        list.add(objectAnimatorOfFloat);
    }

    @Override // com.google.android.material.transformation.ExpandableBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean layoutDependsOn(CoordinatorLayout coordinatorLayout, View view, View view2) {
        return view2 instanceof FloatingActionButton;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        return super.onTouchEvent(coordinatorLayout, view, motionEvent);
    }

    @Override // com.google.android.material.transformation.ExpandableTransformationBehavior
    public AnimatorSet osx7Pl0E(View view, View view2, boolean z10, boolean z11) {
        ArrayList arrayList = new ArrayList();
        dUI84(view2, z10, z11, arrayList, new ArrayList());
        AnimatorSet animatorSet = new AnimatorSet();
        AAnYcst.eszJ2B0a(animatorSet, arrayList);
        animatorSet.addListener(new MY3jR(z10, view2));
        return animatorSet;
    }

    public FabTransformationScrimBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.gmzPK = new HicDZW(75L, 150L);
        this.zYD7SXW6 = new HicDZW(0L, 150L);
    }
}
