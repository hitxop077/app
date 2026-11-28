package androidx.appcompat.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import androidx.appcompat.app.ActionBar;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class ScrollingTabContainerView extends HorizontalScrollView implements AdapterView.OnItemSelectedListener {
    public static final Interpolator ca3iT = new DecelerateInterpolator();
    public int dNE3s;
    public int fdmP9GD;
    public LinearLayoutCompat gmzPK;
    public ViewPropertyAnimator i2VlO;
    public Runnable njNibPNp;
    public int pz7TsV;
    public RFQ3AA8 vo5p9AUA;
    public int vskcqLTQ;
    public boolean xINpNt2d;
    public Spinner zYD7SXW6;
    public final N1vNRFSd zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends BaseAdapter {
        public AAnYcst() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return ScrollingTabContainerView.this.gmzPK.getChildCount();
        }

        @Override // android.widget.Adapter
        public Object getItem(int i10) {
            ((LNd998w) ScrollingTabContainerView.this.gmzPK.getChildAt(i10)).aXYSYCVY();
            return null;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i10) {
            return i10;
        }

        @Override // android.widget.Adapter
        public View getView(int i10, View view, ViewGroup viewGroup) {
            if (view == null) {
                ScrollingTabContainerView scrollingTabContainerView = ScrollingTabContainerView.this;
                android.support.v4.media.MY3jR.eszJ2B0a(getItem(i10));
                return scrollingTabContainerView.zDWsfFRp(null, true);
            }
            android.support.v4.media.MY3jR.eszJ2B0a(getItem(i10));
            ((LNd998w) view).eszJ2B0a(null);
            return view;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w extends LinearLayout {
        public final int[] njNibPNp;

        /* JADX WARN: Illegal instructions before constructor call */
        public LNd998w(Context context, ActionBar.MY3jR mY3jR, boolean z10) {
            int i10 = phbrmr.MY3jR.actionBarTabStyle;
            super(context, null, i10);
            int[] iArr = {R.attr.background};
            this.njNibPNp = iArr;
            UvR31Td uvR31TdBsO5Vo = UvR31Td.bsO5Vo(context, null, iArr, i10, 0);
            if (uvR31TdBsO5Vo.rtsRj(0)) {
                setBackgroundDrawable(uvR31TdBsO5Vo.dUI84(0));
            }
            uvR31TdBsO5Vo.c1pvtY();
            if (z10) {
                setGravity(8388627);
            }
            eLbhX59K();
        }

        public ActionBar.MY3jR aXYSYCVY() {
            return null;
        }

        public void eLbhX59K() {
            throw null;
        }

        public void eszJ2B0a(ActionBar.MY3jR mY3jR) {
            eLbhX59K();
        }

        @Override // android.view.View
        public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
            super.onInitializeAccessibilityEvent(accessibilityEvent);
            accessibilityEvent.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            accessibilityNodeInfo.setClassName("androidx.appcompat.app.ActionBar$Tab");
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i10, int i11) {
            super.onMeasure(i10, i11);
            if (ScrollingTabContainerView.this.fdmP9GD > 0) {
                int measuredWidth = getMeasuredWidth();
                int i12 = ScrollingTabContainerView.this.fdmP9GD;
                if (measuredWidth > i12) {
                    super.onMeasure(View.MeasureSpec.makeMeasureSpec(i12, 1073741824), i11);
                }
            }
        }

        @Override // android.view.View
        public void setSelected(boolean z10) {
            boolean z11 = isSelected() != z10;
            super.setSelected(z10);
            if (z11 && z10) {
                sendAccessibilityEvent(4);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public final /* synthetic */ View njNibPNp;

        public MY3jR(View view) {
            this.njNibPNp = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            ScrollingTabContainerView.this.smoothScrollTo(this.njNibPNp.getLeft() - ((ScrollingTabContainerView.this.getWidth() - this.njNibPNp.getWidth()) / 2), 0);
            ScrollingTabContainerView.this.njNibPNp = null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd extends AnimatorListenerAdapter {
        public int aXYSYCVY;
        public boolean eszJ2B0a = false;

        public N1vNRFSd() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.eszJ2B0a = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.eszJ2B0a) {
                return;
            }
            ScrollingTabContainerView scrollingTabContainerView = ScrollingTabContainerView.this;
            scrollingTabContainerView.i2VlO = null;
            scrollingTabContainerView.setVisibility(this.aXYSYCVY);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            ScrollingTabContainerView.this.setVisibility(0);
            this.eszJ2B0a = false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements View.OnClickListener {
        public RFQ3AA8() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            ((LNd998w) view).aXYSYCVY();
            throw null;
        }
    }

    public ScrollingTabContainerView(Context context) {
        super(context);
        this.zigsCJW = new N1vNRFSd();
        setHorizontalScrollBarEnabled(false);
        nozcevf.MY3jR mY3jRAXYSYCVY = nozcevf.MY3jR.aXYSYCVY(context);
        setContentHeight(mY3jRAXYSYCVY.osx7Pl0E());
        this.vskcqLTQ = mY3jRAXYSYCVY.ivfTYNl();
        LinearLayoutCompat linearLayoutCompatELbhX59K = eLbhX59K();
        this.gmzPK = linearLayoutCompatELbhX59K;
        addView(linearLayoutCompatELbhX59K, new ViewGroup.LayoutParams(-2, -1));
    }

    public final Spinner aXYSYCVY() {
        AppCompatSpinner appCompatSpinner = new AppCompatSpinner(getContext(), null, phbrmr.MY3jR.actionDropDownStyle);
        appCompatSpinner.setLayoutParams(new LinearLayoutCompat.LayoutParams(-2, -1));
        appCompatSpinner.setOnItemSelectedListener(this);
        return appCompatSpinner;
    }

    public final boolean dUI84() {
        if (!ivfTYNl()) {
            return false;
        }
        removeView(this.zYD7SXW6);
        addView(this.gmzPK, new ViewGroup.LayoutParams(-2, -1));
        setTabSelected(this.zYD7SXW6.getSelectedItemPosition());
        return false;
    }

    public final LinearLayoutCompat eLbhX59K() {
        LinearLayoutCompat linearLayoutCompat = new LinearLayoutCompat(getContext(), null, phbrmr.MY3jR.actionBarTabBarStyle);
        linearLayoutCompat.setMeasureWithLargestChildEnabled(true);
        linearLayoutCompat.setGravity(17);
        linearLayoutCompat.setLayoutParams(new LinearLayoutCompat.LayoutParams(-2, -1));
        return linearLayoutCompat;
    }

    public void eszJ2B0a(int i10) {
        View childAt = this.gmzPK.getChildAt(i10);
        Runnable runnable = this.njNibPNp;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        MY3jR mY3jR = new MY3jR(childAt);
        this.njNibPNp = mY3jR;
        post(mY3jR);
    }

    public final boolean ivfTYNl() {
        Spinner spinner = this.zYD7SXW6;
        return spinner != null && spinner.getParent() == this;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Runnable runnable = this.njNibPNp;
        if (runnable != null) {
            post(runnable);
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        nozcevf.MY3jR mY3jRAXYSYCVY = nozcevf.MY3jR.aXYSYCVY(getContext());
        setContentHeight(mY3jRAXYSYCVY.osx7Pl0E());
        this.vskcqLTQ = mY3jRAXYSYCVY.ivfTYNl();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.njNibPNp;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onItemSelected(AdapterView adapterView, View view, int i10, long j10) {
        ((LNd998w) view).aXYSYCVY();
        throw null;
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        boolean z10 = mode == 1073741824;
        setFillViewport(z10);
        int childCount = this.gmzPK.getChildCount();
        if (childCount <= 1 || !(mode == 1073741824 || mode == Integer.MIN_VALUE)) {
            this.fdmP9GD = -1;
        } else {
            if (childCount > 2) {
                this.fdmP9GD = (int) (View.MeasureSpec.getSize(i10) * 0.4f);
            } else {
                this.fdmP9GD = View.MeasureSpec.getSize(i10) / 2;
            }
            this.fdmP9GD = Math.min(this.fdmP9GD, this.vskcqLTQ);
        }
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(this.pz7TsV, 1073741824);
        if (z10 || !this.xINpNt2d) {
            dUI84();
        } else {
            this.gmzPK.measure(0, iMakeMeasureSpec);
            if (this.gmzPK.getMeasuredWidth() > View.MeasureSpec.getSize(i10)) {
                osx7Pl0E();
            } else {
                dUI84();
            }
        }
        int measuredWidth = getMeasuredWidth();
        super.onMeasure(i10, iMakeMeasureSpec);
        int measuredWidth2 = getMeasuredWidth();
        if (!z10 || measuredWidth == measuredWidth2) {
            return;
        }
        setTabSelected(this.dNE3s);
    }

    public final void osx7Pl0E() {
        if (ivfTYNl()) {
            return;
        }
        if (this.zYD7SXW6 == null) {
            this.zYD7SXW6 = aXYSYCVY();
        }
        removeView(this.gmzPK);
        addView(this.zYD7SXW6, new ViewGroup.LayoutParams(-2, -1));
        if (this.zYD7SXW6.getAdapter() == null) {
            this.zYD7SXW6.setAdapter((SpinnerAdapter) new AAnYcst());
        }
        Runnable runnable = this.njNibPNp;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.njNibPNp = null;
        }
        this.zYD7SXW6.setSelection(this.dNE3s);
    }

    public void setAllowCollapse(boolean z10) {
        this.xINpNt2d = z10;
    }

    public void setContentHeight(int i10) {
        this.pz7TsV = i10;
        requestLayout();
    }

    public void setTabSelected(int i10) {
        this.dNE3s = i10;
        int childCount = this.gmzPK.getChildCount();
        int i11 = 0;
        while (i11 < childCount) {
            View childAt = this.gmzPK.getChildAt(i11);
            boolean z10 = i11 == i10;
            childAt.setSelected(z10);
            if (z10) {
                eszJ2B0a(i10);
            }
            i11++;
        }
        Spinner spinner = this.zYD7SXW6;
        if (spinner == null || i10 < 0) {
            return;
        }
        spinner.setSelection(i10);
    }

    public LNd998w zDWsfFRp(ActionBar.MY3jR mY3jR, boolean z10) {
        LNd998w lNd998w = new LNd998w(getContext(), mY3jR, z10);
        if (z10) {
            lNd998w.setBackgroundDrawable(null);
            lNd998w.setLayoutParams(new AbsListView.LayoutParams(-1, this.pz7TsV));
            return lNd998w;
        }
        lNd998w.setFocusable(true);
        if (this.vo5p9AUA == null) {
            this.vo5p9AUA = new RFQ3AA8();
        }
        lNd998w.setOnClickListener(this.vo5p9AUA);
        return lNd998w;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public void onNothingSelected(AdapterView adapterView) {
    }
}
