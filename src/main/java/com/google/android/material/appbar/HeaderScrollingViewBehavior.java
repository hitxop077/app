package com.google.android.material.appbar;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.AXWzg4r;
import androidx.core.view.B7egvu;
import androidx.core.view.HTDmd;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
abstract class HeaderScrollingViewBehavior extends ViewOffsetBehavior<View> {
    public int fdmP9GD;
    public int vskcqLTQ;
    public final Rect xINpNt2d;
    public final Rect zYD7SXW6;

    public HeaderScrollingViewBehavior() {
        this.zYD7SXW6 = new Rect();
        this.xINpNt2d = new Rect();
        this.fdmP9GD = 0;
    }

    public static int zPJpxWz(int i10) {
        if (i10 == 0) {
            return 8388659;
        }
        return i10;
    }

    @Override // com.google.android.material.appbar.ViewOffsetBehavior
    public void aXYSYCVY(CoordinatorLayout coordinatorLayout, View view, int i10) {
        View viewZDWsfFRp = zDWsfFRp(coordinatorLayout.getDependencies(view));
        if (viewZDWsfFRp == null) {
            super.aXYSYCVY(coordinatorLayout, view, i10);
            this.fdmP9GD = 0;
            return;
        }
        CoordinatorLayout.LayoutParams layoutParams = (CoordinatorLayout.LayoutParams) view.getLayoutParams();
        Rect rect = this.zYD7SXW6;
        rect.set(coordinatorLayout.getPaddingLeft() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, viewZDWsfFRp.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, (coordinatorLayout.getWidth() - coordinatorLayout.getPaddingRight()) - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, ((coordinatorLayout.getHeight() + viewZDWsfFRp.getBottom()) - coordinatorLayout.getPaddingBottom()) - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
        HTDmd lastWindowInsets = coordinatorLayout.getLastWindowInsets();
        if (lastWindowInsets != null && B7egvu.sMxPLer(coordinatorLayout) && !B7egvu.sMxPLer(view)) {
            rect.left += lastWindowInsets.qLLw0g();
            rect.right -= lastWindowInsets.q1ORKN();
        }
        Rect rect2 = this.xINpNt2d;
        AXWzg4r.eszJ2B0a(zPJpxWz(layoutParams.gravity), view.getMeasuredWidth(), view.getMeasuredHeight(), rect, rect2, i10);
        int iIvfTYNl = ivfTYNl(viewZDWsfFRp);
        view.layout(rect2.left, rect2.top - iIvfTYNl, rect2.right, rect2.bottom - iIvfTYNl);
        this.fdmP9GD = rect2.top - viewZDWsfFRp.getBottom();
    }

    public final int dUI84() {
        return this.vskcqLTQ;
    }

    public final int ivfTYNl(View view) {
        if (this.vskcqLTQ == 0) {
            return 0;
        }
        float fOsx7Pl0E = osx7Pl0E(view);
        int i10 = this.vskcqLTQ;
        return znp7wap.MY3jR.eLbhX59K((int) (fOsx7Pl0E * i10), 0, i10);
    }

    public int oZ7qYn(View view) {
        return view.getMeasuredHeight();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onMeasureChild(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12, int i13) {
        View viewZDWsfFRp;
        HTDmd lastWindowInsets;
        int i14 = view.getLayoutParams().height;
        if ((i14 != -1 && i14 != -2) || (viewZDWsfFRp = zDWsfFRp(coordinatorLayout.getDependencies(view))) == null) {
            return false;
        }
        int size = View.MeasureSpec.getSize(i12);
        if (size <= 0) {
            size = coordinatorLayout.getHeight();
        } else if (B7egvu.sMxPLer(viewZDWsfFRp) && (lastWindowInsets = coordinatorLayout.getLastWindowInsets()) != null) {
            size += lastWindowInsets.uTIfLNK0() + lastWindowInsets.zPJpxWz();
        }
        int iOZ7qYn = size + oZ7qYn(viewZDWsfFRp);
        int measuredHeight = viewZDWsfFRp.getMeasuredHeight();
        if (q1ORKN()) {
            view.setTranslationY(-measuredHeight);
        } else {
            view.setTranslationY(0.0f);
            iOZ7qYn -= measuredHeight;
        }
        coordinatorLayout.onMeasureChild(view, i10, i11, View.MeasureSpec.makeMeasureSpec(iOZ7qYn, i14 == -1 ? 1073741824 : Integer.MIN_VALUE), i13);
        return true;
    }

    public float osx7Pl0E(View view) {
        return 1.0f;
    }

    public boolean q1ORKN() {
        return false;
    }

    public final void qLLw0g(int i10) {
        this.vskcqLTQ = i10;
    }

    public final int rjljd6i() {
        return this.fdmP9GD;
    }

    public abstract View zDWsfFRp(List list);

    public HeaderScrollingViewBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.zYD7SXW6 = new Rect();
        this.xINpNt2d = new Rect();
        this.fdmP9GD = 0;
    }
}
