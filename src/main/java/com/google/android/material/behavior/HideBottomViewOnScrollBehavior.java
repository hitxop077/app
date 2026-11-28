package com.google.android.material.behavior;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import easypay.manager.Constants;
import g13xi.RFQ3AA8;
import java.util.Iterator;
import java.util.LinkedHashSet;
import rsd3jae.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class HideBottomViewOnScrollBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
    public ViewPropertyAnimator dNE3s;
    public int fdmP9GD;
    public int gmzPK;
    public final LinkedHashSet njNibPNp;
    public int pz7TsV;
    public int vo5p9AUA;
    public int vskcqLTQ;
    public TimeInterpolator xINpNt2d;
    public TimeInterpolator zYD7SXW6;
    public static final int i2VlO = RFQ3AA8.motionDurationLong2;
    public static final int zigsCJW = RFQ3AA8.motionDurationMedium4;
    public static final int ca3iT = RFQ3AA8.motionEasingEmphasizedInterpolator;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends AnimatorListenerAdapter {
        public MY3jR() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            HideBottomViewOnScrollBehavior.this.dNE3s = null;
        }
    }

    public HideBottomViewOnScrollBehavior() {
        this.njNibPNp = new LinkedHashSet();
        this.fdmP9GD = 0;
        this.vskcqLTQ = 2;
        this.pz7TsV = 0;
    }

    public final void aXYSYCVY(View view, int i10, long j10, TimeInterpolator timeInterpolator) {
        this.dNE3s = view.animate().translationY(i10).setInterpolator(timeInterpolator).setDuration(j10).setListener(new MY3jR());
    }

    public void dUI84(View view, boolean z10) {
        if (eLbhX59K()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.dNE3s;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        zPJpxWz(view, 1);
        int i10 = this.fdmP9GD + this.pz7TsV;
        if (z10) {
            aXYSYCVY(view, i10, this.gmzPK, this.xINpNt2d);
        } else {
            view.setTranslationY(i10);
        }
    }

    public boolean eLbhX59K() {
        return this.vskcqLTQ == 1;
    }

    public void ivfTYNl(View view, int i10) {
        this.pz7TsV = i10;
        if (this.vskcqLTQ == 1) {
            view.setTranslationY(this.fdmP9GD + i10);
        }
    }

    public void oZ7qYn(View view) {
        rjljd6i(view, true);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i10) {
        this.fdmP9GD = view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) view.getLayoutParams()).bottomMargin;
        this.vo5p9AUA = JQAVH.osx7Pl0E(view.getContext(), i2VlO, Constants.EASY_PAY_GENERIC_CALLBACK);
        this.gmzPK = JQAVH.osx7Pl0E(view.getContext(), zigsCJW, 175);
        Context context = view.getContext();
        int i11 = ca3iT;
        this.zYD7SXW6 = JQAVH.dUI84(context, i11, dkax3h0.MY3jR.zDWsfFRp);
        this.xINpNt2d = JQAVH.dUI84(view.getContext(), i11, dkax3h0.MY3jR.eLbhX59K);
        return super.onLayoutChild(coordinatorLayout, view, i10);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        if (i11 > 0) {
            osx7Pl0E(view);
        } else if (i11 < 0) {
            oZ7qYn(view);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i10, int i11) {
        return i10 == 2;
    }

    public void osx7Pl0E(View view) {
        dUI84(view, true);
    }

    public void rjljd6i(View view, boolean z10) {
        if (zDWsfFRp()) {
            return;
        }
        ViewPropertyAnimator viewPropertyAnimator = this.dNE3s;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            view.clearAnimation();
        }
        zPJpxWz(view, 2);
        if (z10) {
            aXYSYCVY(view, 0, this.vo5p9AUA, this.zYD7SXW6);
        } else {
            view.setTranslationY(0);
        }
    }

    public boolean zDWsfFRp() {
        return this.vskcqLTQ == 2;
    }

    public final void zPJpxWz(View view, int i10) {
        this.vskcqLTQ = i10;
        Iterator it2 = this.njNibPNp.iterator();
        if (it2.hasNext()) {
            android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
            throw null;
        }
    }

    public HideBottomViewOnScrollBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.njNibPNp = new LinkedHashSet();
        this.fdmP9GD = 0;
        this.vskcqLTQ = 2;
        this.pz7TsV = 0;
    }
}
