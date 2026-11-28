package com.google.android.material.transformation;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.B7egvu;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public abstract class ExpandableBehavior extends CoordinatorLayout.Behavior<View> {
    public int njNibPNp;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements ViewTreeObserver.OnPreDrawListener {
        public final /* synthetic */ t0zq810x.MY3jR gmzPK;
        public final /* synthetic */ View njNibPNp;
        public final /* synthetic */ int vo5p9AUA;

        public MY3jR(View view, int i10, t0zq810x.MY3jR mY3jR) {
            this.njNibPNp = view;
            this.vo5p9AUA = i10;
            this.gmzPK = mY3jR;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            this.njNibPNp.getViewTreeObserver().removeOnPreDrawListener(this);
            if (ExpandableBehavior.this.njNibPNp == this.vo5p9AUA) {
                ExpandableBehavior expandableBehavior = ExpandableBehavior.this;
                t0zq810x.MY3jR mY3jR = this.gmzPK;
                expandableBehavior.zDWsfFRp((View) mY3jR, this.njNibPNp, mY3jR.eszJ2B0a(), false);
            }
            return false;
        }
    }

    public ExpandableBehavior() {
        this.njNibPNp = 0;
    }

    public final boolean aXYSYCVY(boolean z10) {
        if (!z10) {
            return this.njNibPNp == 1;
        }
        int i10 = this.njNibPNp;
        return i10 == 0 || i10 == 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public t0zq810x.MY3jR eLbhX59K(CoordinatorLayout coordinatorLayout, View view) {
        List<View> dependencies = coordinatorLayout.getDependencies(view);
        int size = dependencies.size();
        for (int i10 = 0; i10 < size; i10++) {
            View view2 = dependencies.get(i10);
            if (layoutDependsOn(coordinatorLayout, view, view2)) {
                return (t0zq810x.MY3jR) view2;
            }
        }
        return null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public abstract boolean layoutDependsOn(CoordinatorLayout coordinatorLayout, View view, View view2);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, View view, View view2) {
        t0zq810x.MY3jR mY3jR = (t0zq810x.MY3jR) view2;
        if (!aXYSYCVY(mY3jR.eszJ2B0a())) {
            return false;
        }
        this.njNibPNp = mY3jR.eszJ2B0a() ? 1 : 2;
        return zDWsfFRp((View) mY3jR, view, mY3jR.eszJ2B0a(), true);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i10) {
        t0zq810x.MY3jR mY3jRELbhX59K;
        if (B7egvu.yiLiUsMh(view) || (mY3jRELbhX59K = eLbhX59K(coordinatorLayout, view)) == null || !aXYSYCVY(mY3jRELbhX59K.eszJ2B0a())) {
            return false;
        }
        int i11 = mY3jRELbhX59K.eszJ2B0a() ? 1 : 2;
        this.njNibPNp = i11;
        view.getViewTreeObserver().addOnPreDrawListener(new MY3jR(view, i11, mY3jRELbhX59K));
        return false;
    }

    public abstract boolean zDWsfFRp(View view, View view2, boolean z10, boolean z11);

    public ExpandableBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.njNibPNp = 0;
    }
}
