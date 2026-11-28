package net.one97.paytm.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import net.one97.paytm.R;
import net.one97.paytm.common.widgets.SmartViewPager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class TabPageIndicator extends HorizontalScrollView implements ViewPager.HicDZW {
    public static final CharSequence pz7TsV = "";
    public int fdmP9GD;
    public final Jg4Z0Io9 gmzPK;
    public Runnable njNibPNp;
    public final View.OnClickListener vo5p9AUA;
    public int vskcqLTQ;
    public ViewPager.HicDZW xINpNt2d;
    public ViewPager zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Runnable {
        public final /* synthetic */ View njNibPNp;

        public AAnYcst(View view) {
            this.njNibPNp = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            TabPageIndicator.this.smoothScrollTo(this.njNibPNp.getLeft() - ((TabPageIndicator.this.getWidth() - this.njNibPNp.getWidth()) / 2), 0);
            TabPageIndicator.this.njNibPNp = null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnClickListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (!(TabPageIndicator.this.zYD7SXW6 instanceof SmartViewPager) || ((SmartViewPager) TabPageIndicator.this.zYD7SXW6).bsO5Vo()) {
                TabPageIndicator.this.getClass();
                int currentItem = TabPageIndicator.this.zYD7SXW6.getCurrentItem();
                int iAXYSYCVY = ((N1vNRFSd) view).aXYSYCVY();
                TabPageIndicator.this.zYD7SXW6.setCurrentItem(iAXYSYCVY);
                if (currentItem == iAXYSYCVY) {
                    TabPageIndicator.aXYSYCVY(TabPageIndicator.this);
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd extends TextView {
        public int njNibPNp;

        public N1vNRFSd(Context context) {
            super(context, null, R.attr.vpiTabPageIndicatorStyle);
        }

        public int aXYSYCVY() {
            return this.njNibPNp;
        }

        @Override // android.widget.TextView, android.view.View
        public void onMeasure(int i10, int i11) {
            super.onMeasure(i10, i11);
            if (TabPageIndicator.this.fdmP9GD <= 0 || getMeasuredWidth() <= TabPageIndicator.this.fdmP9GD) {
                return;
            }
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(TabPageIndicator.this.fdmP9GD, 0), i11);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
    }

    public TabPageIndicator(Context context) {
        this(context, null);
    }

    public static /* bridge */ /* synthetic */ LNd998w aXYSYCVY(TabPageIndicator tabPageIndicator) {
        tabPageIndicator.getClass();
        return null;
    }

    public final void ivfTYNl(int i10, CharSequence charSequence, int i11) {
        N1vNRFSd n1vNRFSd = new N1vNRFSd(getContext());
        n1vNRFSd.njNibPNp = i10;
        n1vNRFSd.setFocusable(true);
        n1vNRFSd.setOnClickListener(this.vo5p9AUA);
        n1vNRFSd.setText(charSequence);
        if (i11 != 0) {
            n1vNRFSd.setCompoundDrawablesWithIntrinsicBounds(i11, 0, 0, 0);
        }
        this.gmzPK.addView(n1vNRFSd, new LinearLayout.LayoutParams(0, -1, 1.0f));
    }

    public void notifyDataSetChanged() {
        this.gmzPK.removeAllViews();
        androidx.viewpager.widget.MY3jR adapter = this.zYD7SXW6.getAdapter();
        int count = adapter.getCount();
        for (int i10 = 0; i10 < count; i10++) {
            CharSequence pageTitle = adapter.getPageTitle(i10);
            if (pageTitle == null) {
                pageTitle = pz7TsV;
            }
            ivfTYNl(i10, pageTitle, 0);
        }
        if (this.vskcqLTQ > count) {
            this.vskcqLTQ = count - 1;
        }
        setCurrentItem(this.vskcqLTQ);
        requestLayout();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Runnable runnable = this.njNibPNp;
        if (runnable != null) {
            post(runnable);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.njNibPNp;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        boolean z10 = mode == 1073741824;
        setFillViewport(z10);
        int childCount = this.gmzPK.getChildCount();
        if (childCount <= 1 || !(mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            this.fdmP9GD = -1;
        } else if (childCount > 2) {
            this.fdmP9GD = (int) (View.MeasureSpec.getSize(i10) * 0.4f);
        } else {
            this.fdmP9GD = View.MeasureSpec.getSize(i10) / 2;
        }
        int measuredWidth = getMeasuredWidth();
        super.onMeasure(i10, i11);
        int measuredWidth2 = getMeasuredWidth();
        if (!z10 || measuredWidth == measuredWidth2) {
            return;
        }
        setCurrentItem(this.vskcqLTQ);
    }

    @Override // androidx.viewpager.widget.ViewPager.HicDZW
    public void onPageScrollStateChanged(int i10) {
        ViewPager.HicDZW hicDZW = this.xINpNt2d;
        if (hicDZW != null) {
            hicDZW.onPageScrollStateChanged(i10);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.HicDZW
    public void onPageScrolled(int i10, float f10, int i11) {
        ViewPager.HicDZW hicDZW = this.xINpNt2d;
        if (hicDZW != null) {
            hicDZW.onPageScrolled(i10, f10, i11);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.HicDZW
    public void onPageSelected(int i10) {
        setCurrentItem(i10);
        ViewPager.HicDZW hicDZW = this.xINpNt2d;
        if (hicDZW != null) {
            hicDZW.onPageSelected(i10);
        }
    }

    public final void osx7Pl0E(int i10) {
        View childAt = this.gmzPK.getChildAt(i10);
        Runnable runnable = this.njNibPNp;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        AAnYcst aAnYcst = new AAnYcst(childAt);
        this.njNibPNp = aAnYcst;
        post(aAnYcst);
    }

    public void setCurrentItem(int i10) {
        ViewPager viewPager = this.zYD7SXW6;
        if (viewPager == null) {
            return;
        }
        this.vskcqLTQ = i10;
        viewPager.setCurrentItem(i10);
        int childCount = this.gmzPK.getChildCount();
        int i11 = 0;
        while (i11 < childCount) {
            View childAt = this.gmzPK.getChildAt(i11);
            boolean z10 = i11 == i10;
            childAt.setSelected(z10);
            if (z10) {
                osx7Pl0E(i10);
            }
            childAt.setSelected(z10);
            if (z10) {
                osx7Pl0E(i10);
            }
            i11++;
        }
    }

    public void setOnPageChangeListener(ViewPager.HicDZW hicDZW) {
        this.xINpNt2d = hicDZW;
    }

    public void setViewPager(ViewPager viewPager) {
        ViewPager viewPager2 = this.zYD7SXW6;
        if (viewPager2 == viewPager) {
            return;
        }
        if (viewPager2 != null) {
            viewPager2.setOnPageChangeListener(null);
        }
        if (viewPager.getAdapter() == null) {
            return;
        }
        this.zYD7SXW6 = viewPager;
        viewPager.getAdapter();
        viewPager.setOnPageChangeListener(this);
        notifyDataSetChanged();
    }

    public TabPageIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.vo5p9AUA = new MY3jR();
        setHorizontalScrollBarEnabled(false);
        Jg4Z0Io9 jg4Z0Io9 = new Jg4Z0Io9(context, R.attr.vpiTabPageIndicatorStyle);
        this.gmzPK = jg4Z0Io9;
        addView(jg4Z0Io9, new ViewGroup.LayoutParams(-2, -1));
    }

    public void setViewPager(ViewPager viewPager, int i10) {
        setViewPager(viewPager);
        setCurrentItem(i10);
    }

    public void setOnTabClickedListener(RFQ3AA8 rfq3aa8) {
    }

    public void setOnTabReselectedListener(LNd998w lNd998w) {
    }
}
