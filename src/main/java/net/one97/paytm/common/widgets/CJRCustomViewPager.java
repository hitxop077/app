package net.one97.paytm.common.widgets;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.viewpager.widget.ViewPager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRCustomViewPager extends ViewPager {
    public CJRCustomViewPager(Context context) {
        super(context);
    }

    @Override // androidx.viewpager.widget.ViewPager
    public boolean canScroll(View view, boolean z10, int i10, int i11, int i12) {
        if (view != this) {
            try {
                if ((view instanceof ViewPager) && p497q7.Lx1jI.wzitIAJ8() < 11) {
                    ViewPager viewPager = (ViewPager) view;
                    int currentItem = viewPager.getCurrentItem();
                    if (currentItem != viewPager.getAdapter().getCount() - 1 || i10 >= 0) {
                        return currentItem != 0 || i10 <= 0;
                    }
                    return false;
                }
            } catch (Exception e10) {
                e10.getMessage();
                return false;
            }
        }
        if (view == this || !(view instanceof CJRHorizontalListView)) {
            return super.canScroll(view, z10, i10, i11, i12);
        }
        CJRHorizontalListView cJRHorizontalListView = (CJRHorizontalListView) view;
        int count = cJRHorizontalListView.getAdapter().getCount();
        int lastVisiblePosition = cJRHorizontalListView.getLastVisiblePosition();
        int firstVisiblePosition = cJRHorizontalListView.getFirstVisiblePosition();
        if (lastVisiblePosition != count - 1 || i10 >= 0 || cJRHorizontalListView.getChildAt(cJRHorizontalListView.getChildCount() - 1) == null || cJRHorizontalListView.getChildAt(cJRHorizontalListView.getChildCount() - 1).getRight() > cJRHorizontalListView.getWidth()) {
            return firstVisiblePosition != 0 || i10 <= 0 || cJRHorizontalListView.getChildAt(0) == null || cJRHorizontalListView.getChildAt(0).getLeft() < 0;
        }
        return false;
    }

    public CJRCustomViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }
}
