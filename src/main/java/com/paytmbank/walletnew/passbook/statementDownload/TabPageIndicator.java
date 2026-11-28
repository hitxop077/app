package com.paytmbank.walletnew.passbook.statementDownload;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.viewpager.widget.ViewPager;
import com.paytmbank.walletnew.P3;
import com.paytmbank.walletnew.QtOdFx9;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class TabPageIndicator extends HorizontalScrollView implements ViewPager.HicDZW {
    public static final CharSequence dNE3s = "";
    public int fdmP9GD;
    public final P3 gmzPK;
    public Runnable njNibPNp;
    public RFQ3AA8 pz7TsV;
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
            ViewPager viewPager = TabPageIndicator.this.zYD7SXW6;
            if (!(viewPager instanceof SmartViewPager) || ((SmartViewPager) viewPager).bsO5Vo()) {
                TabPageIndicator.this.getClass();
                int currentItem = TabPageIndicator.this.zYD7SXW6.getCurrentItem();
                int iDUI84 = ((f) view).dUI84();
                TabPageIndicator.this.zYD7SXW6.setCurrentItem(iDUI84);
                if (currentItem == iDUI84) {
                    TabPageIndicator.this.getClass();
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface N1vNRFSd {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        void eLbhX59K(ViewGroup viewGroup, int i10);

        void zDWsfFRp(ViewGroup viewGroup, boolean z10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class f extends AppCompatTextView {
        public int njNibPNp;

        public f(Context context) {
            super(context, null, QtOdFx9.walletvpiTabPageIndicatorStyle);
        }

        public int dUI84() {
            return this.njNibPNp;
        }

        @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
        public void onMeasure(int i10, int i11) {
            super.onMeasure(i10, i11);
            if (TabPageIndicator.this.fdmP9GD > 0) {
                int measuredWidth = getMeasuredWidth();
                int i12 = TabPageIndicator.this.fdmP9GD;
                if (measuredWidth > i12) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i12, 0), i11);
                }
            }
        }
    }

    public TabPageIndicator(Context context) {
        this(context, null);
    }

    public final void aXYSYCVY(int i10, CharSequence charSequence, int i11) {
        f fVar = new f(getContext());
        fVar.njNibPNp = i10;
        fVar.setFocusable(true);
        fVar.setOnClickListener(this.vo5p9AUA);
        fVar.setText(charSequence);
        if (i11 != 0) {
            fVar.setCompoundDrawablesWithIntrinsicBounds(i11, 0, 0, 0);
        }
        this.gmzPK.addView(fVar, new LinearLayout.LayoutParams(0, -1, 1.0f));
    }

    public View eLbhX59K(int i10) {
        P3 p10 = this.gmzPK;
        if (p10 == null || p10.getChildAt(i10) == null) {
            return null;
        }
        return this.gmzPK.getChildAt(i10);
    }

    public final void eszJ2B0a(int i10) {
        View childAt = this.gmzPK.getChildAt(i10);
        Runnable runnable = this.njNibPNp;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        AAnYcst aAnYcst = new AAnYcst(childAt);
        this.njNibPNp = aAnYcst;
        post(aAnYcst);
    }

    public void notifyDataSetChanged() {
        this.gmzPK.removeAllViews();
        androidx.viewpager.widget.MY3jR adapter = this.zYD7SXW6.getAdapter();
        int count = adapter.getCount();
        for (int i10 = 0; i10 < count; i10++) {
            RFQ3AA8 rfq3aa8 = this.pz7TsV;
            if (rfq3aa8 == null) {
                CharSequence pageTitle = adapter.getPageTitle(i10);
                if (pageTitle == null) {
                    pageTitle = dNE3s;
                }
                aXYSYCVY(i10, pageTitle, 0);
            } else {
                rfq3aa8.eLbhX59K(this.gmzPK, i10);
            }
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
            RFQ3AA8 rfq3aa8 = this.pz7TsV;
            if (rfq3aa8 != null) {
                try {
                    rfq3aa8.zDWsfFRp((ViewGroup) childAt, z10);
                    if (z10) {
                        eszJ2B0a(i10);
                    }
                } catch (Exception unused) {
                }
            } else if (z10) {
                eszJ2B0a(i10);
            }
            childAt.setSelected(z10);
            if (z10) {
                eszJ2B0a(i10);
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
        if (viewPager.getAdapter() instanceof RFQ3AA8) {
            this.pz7TsV = (RFQ3AA8) this.zYD7SXW6.getAdapter();
        }
        viewPager.setOnPageChangeListener(this);
        notifyDataSetChanged();
    }

    public TabPageIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.vo5p9AUA = new MY3jR();
        setHorizontalScrollBarEnabled(false);
        P3 p10 = new P3(context, QtOdFx9.walletvpiTabPageIndicatorStyle);
        this.gmzPK = p10;
        addView(p10, new ViewGroup.LayoutParams(-2, -1));
    }

    public void setViewPager(ViewPager viewPager, int i10) {
        setViewPager(viewPager);
        setCurrentItem(i10);
    }

    public void setOnTabClickedListener(LNd998w lNd998w) {
    }

    public void setOnTabReselectedListener(N1vNRFSd n1vNRFSd) {
    }
}
