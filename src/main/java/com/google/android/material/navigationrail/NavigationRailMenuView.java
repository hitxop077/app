package com.google.android.material.navigationrail;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.google.android.material.navigation.NavigationBarItemView;
import com.google.android.material.navigation.NavigationBarMenuView;
import j5z73viq.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class NavigationRailMenuView extends NavigationBarMenuView {
    public int gWHlGdCk;
    public final FrameLayout.LayoutParams mmRtg;

    public NavigationRailMenuView(Context context) {
        super(context);
        this.gWHlGdCk = -1;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        this.mmRtg = layoutParams;
        layoutParams.gravity = 49;
        setLayoutParams(layoutParams);
        setItemActiveIndicatorResizeable(true);
    }

    @Override // com.google.android.material.navigation.NavigationBarMenuView
    public NavigationBarItemView dUI84(Context context) {
        return new MY3jR(context);
    }

    public int getItemMinimumHeight() {
        return this.gWHlGdCk;
    }

    public int getMenuGravity() {
        return this.mmRtg.gravity;
    }

    public final int jAM6dcNA(int i10, int i11, int i12) {
        int iMTWLV;
        View childAt = getChildAt(getSelectedItemPosition());
        if (childAt != null) {
            iMTWLV = mTWLV(childAt, i10, yxejkub(i10, i11, i12));
            i11 -= iMTWLV;
            i12--;
        } else {
            iMTWLV = 0;
        }
        return iMTWLV + rJCQt16(i10, i11, i12, childAt);
    }

    public final int mTWLV(View view, int i10, int i11) {
        if (view.getVisibility() == 8) {
            return 0;
        }
        view.measure(i10, i11);
        return view.getMeasuredHeight();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        int i14 = i12 - i10;
        int i15 = 0;
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = getChildAt(i16);
            if (childAt.getVisibility() != 8) {
                int measuredHeight = childAt.getMeasuredHeight() + i15;
                childAt.layout(0, i15, i14, measuredHeight);
                i15 = measuredHeight;
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int size = View.MeasureSpec.getSize(i11);
        int size2 = getMenu().z3luKc().size();
        setMeasuredDimension(View.MeasureSpec.getSize(i10), View.resolveSizeAndState((size2 <= 1 || !oZ7qYn(getLabelVisibilityMode(), size2)) ? rJCQt16(i10, size, size2, null) : jAM6dcNA(i10, size, size2), i11, 0));
    }

    public final int rJCQt16(int i10, int i11, int i12, View view) {
        int iYxejkub = view == null ? yxejkub(i10, i11, i12) : View.MeasureSpec.makeMeasureSpec(view.getMeasuredHeight(), 0);
        int childCount = getChildCount();
        int iMTWLV = 0;
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt != view) {
                iMTWLV += mTWLV(childAt, i10, iYxejkub);
            }
        }
        return iMTWLV;
    }

    public void setItemMinimumHeight(int i10) {
        if (this.gWHlGdCk != i10) {
            this.gWHlGdCk = i10;
            requestLayout();
        }
    }

    public void setMenuGravity(int i10) {
        FrameLayout.LayoutParams layoutParams = this.mmRtg;
        if (layoutParams.gravity != i10) {
            layoutParams.gravity = i10;
            setLayoutParams(layoutParams);
        }
    }

    public boolean uYRSwDm() {
        return (this.mmRtg.gravity & 112) == 48;
    }

    public final int yxejkub(int i10, int i11, int i12) {
        int iMax = i11 / Math.max(1, i12);
        int size = this.gWHlGdCk;
        if (size == -1) {
            size = View.MeasureSpec.getSize(i10);
        }
        return View.MeasureSpec.makeMeasureSpec(Math.min(size, iMax), 0);
    }
}
