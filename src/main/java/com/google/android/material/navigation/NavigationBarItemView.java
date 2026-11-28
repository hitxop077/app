package com.google.android.material.navigation;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.view.menu.JQAVH;
import androidx.appcompat.view.menu.W7Cnq5;
import androidx.appcompat.widget.BgOcqi;
import androidx.core.view.B7egvu;
import androidx.core.view.UvR31Td;
import androidx.core.widget.Lx1jI;
import g13xi.GU39Hcg;
import n61oxo9k.LksRT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class NavigationBarItemView extends FrameLayout implements JQAVH.MY3jR {
    public static final LNd998w gWHlGdCk;
    public static final LNd998w mmRtg;
    public static final int[] rNBr2J6 = {R.attr.state_checked};
    public Drawable aunfN;
    public final View bBHqyf;
    public LNd998w c7YX1WU9;
    public final ViewGroup cOkM2;
    public final FrameLayout ca3iT;
    public float dNE3s;
    public int egwiL;
    public int fdmP9GD;
    public Drawable gmzPK;
    public Drawable gzG2nSGx;
    public int hPPIn;
    public int i2VlO;
    public boolean jac3rpKK;
    public W7Cnq5 kEFka3;
    public int lw3QOa;
    public ValueAnimator lxTJQA;
    public ColorStateList nhkrxQ;
    public boolean njNibPNp;
    public float pz7TsV;
    public int qLTwSRg;
    public final TextView sRtu3PUY;
    public boolean tEbMphw;
    public com.google.android.material.badge.MY3jR tsE7SX;
    public float unpHX;
    public ColorStateList vo5p9AUA;
    public float vskcqLTQ;
    public int vzUOf;
    public int xINpNt2d;
    public final ImageView xnFvJEz;
    public final TextView ytgMq;
    public int zYD7SXW6;
    public boolean zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Runnable {
        public final /* synthetic */ int njNibPNp;

        public AAnYcst(int i10) {
            this.njNibPNp = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            NavigationBarItemView.this.c1pvtY(this.njNibPNp);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w {
        public LNd998w() {
        }

        public float aXYSYCVY(float f10, float f11) {
            return dkax3h0.MY3jR.eszJ2B0a(0.4f, 1.0f, f10);
        }

        public float eLbhX59K(float f10, float f11) {
            return 1.0f;
        }

        public float eszJ2B0a(float f10, float f11) {
            return dkax3h0.MY3jR.aXYSYCVY(0.0f, 1.0f, f11 == 0.0f ? 0.8f : 0.0f, f11 == 0.0f ? 1.0f : 0.2f, f10);
        }

        public void zDWsfFRp(float f10, float f11, View view) {
            view.setScaleX(aXYSYCVY(f10, f11));
            view.setScaleY(eLbhX59K(f10, f11));
            view.setAlpha(eszJ2B0a(f10, f11));
        }

        public /* synthetic */ LNd998w(MY3jR mY3jR) {
            this();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnLayoutChangeListener {
        public MY3jR() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            if (NavigationBarItemView.this.xnFvJEz.getVisibility() == 0) {
                NavigationBarItemView navigationBarItemView = NavigationBarItemView.this;
                navigationBarItemView.sMxPLer(navigationBarItemView.xnFvJEz);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class N1vNRFSd extends LNd998w {
        public N1vNRFSd() {
            super(null);
        }

        @Override // com.google.android.material.navigation.NavigationBarItemView.LNd998w
        public float eLbhX59K(float f10, float f11) {
            return aXYSYCVY(f10, f11);
        }

        public /* synthetic */ N1vNRFSd(MY3jR mY3jR) {
            this();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ float eszJ2B0a;

        public RFQ3AA8(float f10) {
            this.eszJ2B0a = f10;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            NavigationBarItemView.this.rJCQt16(((Float) valueAnimator.getAnimatedValue()).floatValue(), this.eszJ2B0a);
        }
    }

    static {
        MY3jR mY3jR = null;
        gWHlGdCk = new LNd998w(mY3jR);
        mmRtg = new N1vNRFSd(mY3jR);
    }

    public NavigationBarItemView(Context context) {
        super(context);
        this.njNibPNp = false;
        this.lw3QOa = -1;
        this.qLTwSRg = 0;
        this.c7YX1WU9 = gWHlGdCk;
        this.unpHX = 0.0f;
        this.jac3rpKK = false;
        this.egwiL = 0;
        this.hPPIn = 0;
        this.tEbMphw = false;
        this.vzUOf = 0;
        LayoutInflater.from(context).inflate(getItemLayoutResId(), (ViewGroup) this, true);
        this.ca3iT = (FrameLayout) findViewById(g13xi.W7Cnq5.navigation_bar_item_icon_container);
        this.bBHqyf = findViewById(g13xi.W7Cnq5.navigation_bar_item_active_indicator_view);
        ImageView imageView = (ImageView) findViewById(g13xi.W7Cnq5.navigation_bar_item_icon_view);
        this.xnFvJEz = imageView;
        ViewGroup viewGroup = (ViewGroup) findViewById(g13xi.W7Cnq5.navigation_bar_item_labels_group);
        this.cOkM2 = viewGroup;
        TextView textView = (TextView) findViewById(g13xi.W7Cnq5.navigation_bar_item_small_label_view);
        this.sRtu3PUY = textView;
        TextView textView2 = (TextView) findViewById(g13xi.W7Cnq5.navigation_bar_item_large_label_view);
        this.ytgMq = textView2;
        setBackgroundResource(getItemBackgroundResId());
        this.zYD7SXW6 = getResources().getDimensionPixelSize(getItemDefaultMarginResId());
        this.xINpNt2d = viewGroup.getPaddingBottom();
        this.fdmP9GD = getResources().getDimensionPixelSize(g13xi.N1vNRFSd.m3_navigation_item_active_indicator_label_padding);
        B7egvu.aB0u11(textView, 2);
        B7egvu.aB0u11(textView2, 2);
        setFocusable(true);
        dUI84(textView.getTextSize(), textView2.getTextSize());
        if (imageView != null) {
            imageView.addOnLayoutChangeListener(new MY3jR());
        }
    }

    private View getIconOrContainer() {
        FrameLayout frameLayout = this.ca3iT;
        return frameLayout != null ? frameLayout : this.xnFvJEz;
    }

    private int getItemVisiblePosition() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        int iIndexOfChild = viewGroup.indexOfChild(this);
        int i10 = 0;
        for (int i11 = 0; i11 < iIndexOfChild; i11++) {
            View childAt = viewGroup.getChildAt(i11);
            if ((childAt instanceof NavigationBarItemView) && childAt.getVisibility() == 0) {
                i10++;
            }
        }
        return i10;
    }

    private int getSuggestedIconHeight() {
        return ((FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams()).topMargin + getIconOrContainer().getMeasuredHeight();
    }

    private int getSuggestedIconWidth() {
        com.google.android.material.badge.MY3jR mY3jR = this.tsE7SX;
        int minimumWidth = mY3jR == null ? 0 : mY3jR.getMinimumWidth() - this.tsE7SX.q1ORKN();
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) getIconOrContainer().getLayoutParams();
        return Math.max(minimumWidth, layoutParams.leftMargin) + this.xnFvJEz.getMeasuredWidth() + Math.max(minimumWidth, layoutParams.rightMargin);
    }

    public static void jAM6dcNA(TextView textView, int i10) {
        Lx1jI.mTWLV(textView, i10);
        int iRjljd6i = qphrm.RFQ3AA8.rjljd6i(textView.getContext(), i10, 0);
        if (iRjljd6i != 0) {
            textView.setTextSize(0, iRjljd6i);
        }
    }

    public static void mK94T(View view, int i10) {
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), i10);
    }

    public static void oyaOvpOs(View view, int i10, int i11) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.topMargin = i10;
        layoutParams.bottomMargin = i10;
        layoutParams.gravity = i11;
        view.setLayoutParams(layoutParams);
    }

    public static Drawable rjljd6i(ColorStateList colorStateList) {
        return new RippleDrawable(zmj5nmx.AAnYcst.eszJ2B0a(colorStateList), null, null);
    }

    public static void rtsRj(View view, float f10, float f11, int i10) {
        view.setScaleX(f10);
        view.setScaleY(f11);
        view.setVisibility(i10);
    }

    public final void bsO5Vo(View view) {
        if (qLLw0g()) {
            if (view != null) {
                setClipChildren(true);
                setClipToPadding(true);
                com.google.android.material.badge.AAnYcst.zDWsfFRp(this.tsE7SX, view);
            }
            this.tsE7SX = null;
        }
    }

    public final void c1pvtY(int i10) {
        if (this.bBHqyf == null || i10 <= 0) {
            return;
        }
        int iMin = Math.min(this.egwiL, i10 - (this.vzUOf * 2));
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.bBHqyf.getLayoutParams();
        layoutParams.height = q1ORKN() ? iMin : this.hPPIn;
        layoutParams.width = iMin;
        this.bBHqyf.setLayoutParams(layoutParams);
    }

    public final void dUI84(float f10, float f11) {
        this.vskcqLTQ = f10 - f11;
        this.pz7TsV = (f11 * 1.0f) / f10;
        this.dNE3s = (f10 * 1.0f) / f11;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        FrameLayout frameLayout = this.ca3iT;
        if (frameLayout != null && this.jac3rpKK) {
            frameLayout.dispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public final void eImdmIyv() {
        if (q1ORKN()) {
            this.c7YX1WU9 = mmRtg;
        } else {
            this.c7YX1WU9 = gWHlGdCk;
        }
    }

    @Override // androidx.appcompat.view.menu.JQAVH.MY3jR
    public boolean eLbhX59K() {
        return false;
    }

    public Drawable getActiveIndicatorDrawable() {
        View view = this.bBHqyf;
        if (view == null) {
            return null;
        }
        return view.getBackground();
    }

    public com.google.android.material.badge.MY3jR getBadge() {
        return this.tsE7SX;
    }

    public int getItemBackgroundResId() {
        return g13xi.XbU7b.mtrl_navigation_bar_item_background;
    }

    @Override // androidx.appcompat.view.menu.JQAVH.MY3jR
    public W7Cnq5 getItemData() {
        return this.kEFka3;
    }

    public int getItemDefaultMarginResId() {
        return g13xi.N1vNRFSd.mtrl_navigation_bar_item_default_margin;
    }

    public abstract int getItemLayoutResId();

    public int getItemPosition() {
        return this.lw3QOa;
    }

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.cOkM2.getLayoutParams();
        return getSuggestedIconHeight() + (this.cOkM2.getVisibility() == 0 ? this.fdmP9GD : 0) + layoutParams.topMargin + this.cOkM2.getMeasuredHeight() + layoutParams.bottomMargin;
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.cOkM2.getLayoutParams();
        return Math.max(getSuggestedIconWidth(), layoutParams.leftMargin + this.cOkM2.getMeasuredWidth() + layoutParams.rightMargin);
    }

    @Override // androidx.appcompat.view.menu.JQAVH.MY3jR
    public void ivfTYNl(W7Cnq5 w7Cnq5, int i10) {
        this.kEFka3 = w7Cnq5;
        setCheckable(w7Cnq5.isCheckable());
        setChecked(w7Cnq5.isChecked());
        setEnabled(w7Cnq5.isEnabled());
        setIcon(w7Cnq5.getIcon());
        setTitle(w7Cnq5.getTitle());
        setId(w7Cnq5.getItemId());
        if (!TextUtils.isEmpty(w7Cnq5.getContentDescription())) {
            setContentDescription(w7Cnq5.getContentDescription());
        }
        BgOcqi.eszJ2B0a(this, !TextUtils.isEmpty(w7Cnq5.getTooltipText()) ? w7Cnq5.getTooltipText() : w7Cnq5.getTitle());
        setVisibility(w7Cnq5.isVisible() ? 0 : 8);
        this.njNibPNp = true;
    }

    public void mTWLV() {
        bsO5Vo(this.xnFvJEz);
    }

    public final void n84TFkA9(View view) {
        if (qLLw0g() && view != null) {
            setClipChildren(false);
            setClipToPadding(false);
            com.google.android.material.badge.AAnYcst.eszJ2B0a(this.tsE7SX, view, zPJpxWz(view));
        }
    }

    public void oZ7qYn() {
        mTWLV();
        this.kEFka3 = null;
        this.unpHX = 0.0f;
        this.njNibPNp = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        W7Cnq5 w7Cnq5 = this.kEFka3;
        if (w7Cnq5 != null && w7Cnq5.isCheckable() && this.kEFka3.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, rNBr2J6);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        com.google.android.material.badge.MY3jR mY3jR = this.tsE7SX;
        if (mY3jR != null && mY3jR.isVisible()) {
            CharSequence title = this.kEFka3.getTitle();
            if (!TextUtils.isEmpty(this.kEFka3.getContentDescription())) {
                title = this.kEFka3.getContentDescription();
            }
            accessibilityNodeInfo.setContentDescription(((Object) title) + ", " + ((Object) this.tsE7SX.rjljd6i()));
        }
        LksRT6 lksRT6IqeJCB = LksRT6.iqeJCB(accessibilityNodeInfo);
        lksRT6IqeJCB.sgCXktTD(LksRT6.W7Cnq5.osx7Pl0E(0, 1, getItemVisiblePosition(), 1, false, isSelected()));
        if (isSelected()) {
            lksRT6IqeJCB.u4hrVG5i(false);
            lksRT6IqeJCB.ajI4U(LksRT6.MY3jR.rjljd6i);
        }
        lksRT6IqeJCB.k85yoboL(getResources().getString(g13xi.Lx1jI.item_view_role_description));
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        post(new AAnYcst(i10));
    }

    public final boolean q1ORKN() {
        return this.tEbMphw && this.i2VlO == 2;
    }

    public final boolean qLLw0g() {
        return this.tsE7SX != null;
    }

    public final void rJCQt16(float f10, float f11) {
        View view = this.bBHqyf;
        if (view != null) {
            this.c7YX1WU9.zDWsfFRp(f10, f11, view);
        }
        this.unpHX = f10;
    }

    public final void sMxPLer(View view) {
        if (qLLw0g()) {
            com.google.android.material.badge.AAnYcst.ivfTYNl(this.tsE7SX, view, zPJpxWz(view));
        }
    }

    public void setActiveIndicatorDrawable(Drawable drawable) {
        View view = this.bBHqyf;
        if (view == null) {
            return;
        }
        view.setBackgroundDrawable(drawable);
        yxejkub();
    }

    public void setActiveIndicatorEnabled(boolean z10) {
        this.jac3rpKK = z10;
        yxejkub();
        View view = this.bBHqyf;
        if (view != null) {
            view.setVisibility(z10 ? 0 : 8);
            requestLayout();
        }
    }

    public void setActiveIndicatorHeight(int i10) {
        this.hPPIn = i10;
        c1pvtY(getWidth());
    }

    public void setActiveIndicatorLabelPadding(int i10) {
        if (this.fdmP9GD != i10) {
            this.fdmP9GD = i10;
            uYRSwDm();
        }
    }

    public void setActiveIndicatorMarginHorizontal(int i10) {
        this.vzUOf = i10;
        c1pvtY(getWidth());
    }

    public void setActiveIndicatorResizeable(boolean z10) {
        this.tEbMphw = z10;
    }

    public void setActiveIndicatorWidth(int i10) {
        this.egwiL = i10;
        c1pvtY(getWidth());
    }

    public void setBadge(com.google.android.material.badge.MY3jR mY3jR) {
        ImageView imageView;
        if (this.tsE7SX == mY3jR) {
            return;
        }
        if (qLLw0g() && (imageView = this.xnFvJEz) != null) {
            bsO5Vo(imageView);
        }
        this.tsE7SX = mY3jR;
        ImageView imageView2 = this.xnFvJEz;
        if (imageView2 != null) {
            n84TFkA9(imageView2);
        }
    }

    public void setCheckable(boolean z10) {
        refreshDrawableState();
    }

    public void setChecked(boolean z10) {
        TextView textView = this.ytgMq;
        textView.setPivotX(textView.getWidth() / 2);
        TextView textView2 = this.ytgMq;
        textView2.setPivotY(textView2.getBaseline());
        TextView textView3 = this.sRtu3PUY;
        textView3.setPivotX(textView3.getWidth() / 2);
        TextView textView4 = this.sRtu3PUY;
        textView4.setPivotY(textView4.getBaseline());
        uTIfLNK0(z10 ? 1.0f : 0.0f);
        int i10 = this.i2VlO;
        if (i10 != -1) {
            if (i10 == 0) {
                if (z10) {
                    oyaOvpOs(getIconOrContainer(), this.zYD7SXW6, 49);
                    mK94T(this.cOkM2, this.xINpNt2d);
                    this.ytgMq.setVisibility(0);
                } else {
                    oyaOvpOs(getIconOrContainer(), this.zYD7SXW6, 17);
                    mK94T(this.cOkM2, 0);
                    this.ytgMq.setVisibility(4);
                }
                this.sRtu3PUY.setVisibility(4);
            } else if (i10 == 1) {
                mK94T(this.cOkM2, this.xINpNt2d);
                if (z10) {
                    oyaOvpOs(getIconOrContainer(), (int) (this.zYD7SXW6 + this.vskcqLTQ), 49);
                    rtsRj(this.ytgMq, 1.0f, 1.0f, 0);
                    TextView textView5 = this.sRtu3PUY;
                    float f10 = this.pz7TsV;
                    rtsRj(textView5, f10, f10, 4);
                } else {
                    oyaOvpOs(getIconOrContainer(), this.zYD7SXW6, 49);
                    TextView textView6 = this.ytgMq;
                    float f11 = this.dNE3s;
                    rtsRj(textView6, f11, f11, 4);
                    rtsRj(this.sRtu3PUY, 1.0f, 1.0f, 0);
                }
            } else if (i10 == 2) {
                oyaOvpOs(getIconOrContainer(), this.zYD7SXW6, 17);
                this.ytgMq.setVisibility(8);
                this.sRtu3PUY.setVisibility(8);
            }
        } else if (this.zigsCJW) {
            if (z10) {
                oyaOvpOs(getIconOrContainer(), this.zYD7SXW6, 49);
                mK94T(this.cOkM2, this.xINpNt2d);
                this.ytgMq.setVisibility(0);
            } else {
                oyaOvpOs(getIconOrContainer(), this.zYD7SXW6, 17);
                mK94T(this.cOkM2, 0);
                this.ytgMq.setVisibility(4);
            }
            this.sRtu3PUY.setVisibility(4);
        } else {
            mK94T(this.cOkM2, this.xINpNt2d);
            if (z10) {
                oyaOvpOs(getIconOrContainer(), (int) (this.zYD7SXW6 + this.vskcqLTQ), 49);
                rtsRj(this.ytgMq, 1.0f, 1.0f, 0);
                TextView textView7 = this.sRtu3PUY;
                float f12 = this.pz7TsV;
                rtsRj(textView7, f12, f12, 4);
            } else {
                oyaOvpOs(getIconOrContainer(), this.zYD7SXW6, 49);
                TextView textView8 = this.ytgMq;
                float f13 = this.dNE3s;
                rtsRj(textView8, f13, f13, 4);
                rtsRj(this.sRtu3PUY, 1.0f, 1.0f, 0);
            }
        }
        refreshDrawableState();
        setSelected(z10);
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        this.sRtu3PUY.setEnabled(z10);
        this.ytgMq.setEnabled(z10);
        this.xnFvJEz.setEnabled(z10);
        if (z10) {
            B7egvu.jwHWK(this, UvR31Td.aXYSYCVY(getContext(), 1002));
        } else {
            B7egvu.jwHWK(this, null);
        }
    }

    public void setIcon(Drawable drawable) {
        if (drawable == this.gzG2nSGx) {
            return;
        }
        this.gzG2nSGx = drawable;
        if (drawable != null) {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState != null) {
                drawable = constantState.newDrawable();
            }
            drawable = kvnq9ju.MY3jR.jAM6dcNA(drawable).mutate();
            this.aunfN = drawable;
            ColorStateList colorStateList = this.nhkrxQ;
            if (colorStateList != null) {
                kvnq9ju.MY3jR.yxejkub(drawable, colorStateList);
            }
        }
        this.xnFvJEz.setImageDrawable(drawable);
    }

    public void setIconSize(int i10) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.xnFvJEz.getLayoutParams();
        layoutParams.width = i10;
        layoutParams.height = i10;
        this.xnFvJEz.setLayoutParams(layoutParams);
    }

    public void setIconTintList(ColorStateList colorStateList) {
        Drawable drawable;
        this.nhkrxQ = colorStateList;
        if (this.kEFka3 == null || (drawable = this.aunfN) == null) {
            return;
        }
        kvnq9ju.MY3jR.yxejkub(drawable, colorStateList);
        this.aunfN.invalidateSelf();
    }

    public void setItemBackground(int i10) {
        setItemBackground(i10 == 0 ? null : fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), i10));
    }

    public void setItemPaddingBottom(int i10) {
        if (this.xINpNt2d != i10) {
            this.xINpNt2d = i10;
            uYRSwDm();
        }
    }

    public void setItemPaddingTop(int i10) {
        if (this.zYD7SXW6 != i10) {
            this.zYD7SXW6 = i10;
            uYRSwDm();
        }
    }

    public void setItemPosition(int i10) {
        this.lw3QOa = i10;
    }

    public void setItemRippleColor(ColorStateList colorStateList) {
        this.vo5p9AUA = colorStateList;
        yxejkub();
    }

    public void setLabelVisibilityMode(int i10) {
        if (this.i2VlO != i10) {
            this.i2VlO = i10;
            eImdmIyv();
            c1pvtY(getWidth());
            uYRSwDm();
        }
    }

    public void setShifting(boolean z10) {
        if (this.zigsCJW != z10) {
            this.zigsCJW = z10;
            uYRSwDm();
        }
    }

    public void setTextAppearanceActive(int i10) {
        this.qLTwSRg = i10;
        jAM6dcNA(this.ytgMq, i10);
        dUI84(this.sRtu3PUY.getTextSize(), this.ytgMq.getTextSize());
    }

    public void setTextAppearanceActiveBoldEnabled(boolean z10) {
        setTextAppearanceActive(this.qLTwSRg);
        TextView textView = this.ytgMq;
        textView.setTypeface(textView.getTypeface(), z10 ? 1 : 0);
    }

    public void setTextAppearanceInactive(int i10) {
        jAM6dcNA(this.sRtu3PUY, i10);
        dUI84(this.sRtu3PUY.getTextSize(), this.ytgMq.getTextSize());
    }

    public void setTextColor(ColorStateList colorStateList) {
        if (colorStateList != null) {
            this.sRtu3PUY.setTextColor(colorStateList);
            this.ytgMq.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        this.sRtu3PUY.setText(charSequence);
        this.ytgMq.setText(charSequence);
        W7Cnq5 w7Cnq5 = this.kEFka3;
        if (w7Cnq5 == null || TextUtils.isEmpty(w7Cnq5.getContentDescription())) {
            setContentDescription(charSequence);
        }
        W7Cnq5 w7Cnq6 = this.kEFka3;
        if (w7Cnq6 != null && !TextUtils.isEmpty(w7Cnq6.getTooltipText())) {
            charSequence = this.kEFka3.getTooltipText();
        }
        BgOcqi.eszJ2B0a(this, charSequence);
    }

    public final void uTIfLNK0(float f10) {
        if (!this.jac3rpKK || !this.njNibPNp || !B7egvu.hOK23P5(this)) {
            rJCQt16(f10, f10);
            return;
        }
        ValueAnimator valueAnimator = this.lxTJQA;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.lxTJQA = null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.unpHX, f10);
        this.lxTJQA = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new RFQ3AA8(f10));
        this.lxTJQA.setInterpolator(rsd3jae.JQAVH.dUI84(getContext(), g13xi.RFQ3AA8.motionEasingEmphasizedInterpolator, dkax3h0.MY3jR.aXYSYCVY));
        this.lxTJQA.setDuration(rsd3jae.JQAVH.osx7Pl0E(getContext(), g13xi.RFQ3AA8.motionDurationLong2, getResources().getInteger(GU39Hcg.material_motion_duration_long_1)));
        this.lxTJQA.start();
    }

    public final void uYRSwDm() {
        W7Cnq5 w7Cnq5 = this.kEFka3;
        if (w7Cnq5 != null) {
            setChecked(w7Cnq5.isChecked());
        }
    }

    public final void yxejkub() {
        Drawable drawableRjljd6i = this.gmzPK;
        RippleDrawable rippleDrawable = null;
        boolean z10 = true;
        if (this.vo5p9AUA != null) {
            Drawable activeIndicatorDrawable = getActiveIndicatorDrawable();
            if (this.jac3rpKK && getActiveIndicatorDrawable() != null && this.ca3iT != null && activeIndicatorDrawable != null) {
                rippleDrawable = new RippleDrawable(zmj5nmx.AAnYcst.zDWsfFRp(this.vo5p9AUA), null, activeIndicatorDrawable);
                z10 = false;
            } else if (drawableRjljd6i == null) {
                drawableRjljd6i = rjljd6i(this.vo5p9AUA);
            }
        }
        FrameLayout frameLayout = this.ca3iT;
        if (frameLayout != null) {
            frameLayout.setPadding(0, 0, 0, 0);
            this.ca3iT.setForeground(rippleDrawable);
        }
        B7egvu.ax4dV(this, drawableRjljd6i);
        if (Build.VERSION.SDK_INT >= 26) {
            setDefaultFocusHighlightEnabled(z10);
        }
    }

    public final FrameLayout zPJpxWz(View view) {
        ImageView imageView = this.xnFvJEz;
        if (view == imageView && com.google.android.material.badge.AAnYcst.eszJ2B0a) {
            return (FrameLayout) imageView.getParent();
        }
        return null;
    }

    public void setItemBackground(Drawable drawable) {
        if (drawable != null && drawable.getConstantState() != null) {
            drawable = drawable.getConstantState().newDrawable().mutate();
        }
        this.gmzPK = drawable;
        yxejkub();
    }

    public void setShortcut(boolean z10, char c10) {
    }
}
