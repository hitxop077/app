package com.google.android.material.tabs;

import android.R;
import android.animation.Animator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.BgOcqi;
import androidx.core.view.B7egvu;
import androidx.core.view.UvR31Td;
import androidx.core.view.XR9Xco;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.internal.IMpOqqn;
import com.google.android.material.internal.ZKBAd;
import g13xi.Bv3FS;
import g13xi.Lx1jI;
import g13xi.VVpVRy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.IntCompanionObject;
import n61oxo9k.LksRT6;
import q2br1ibc.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@ViewPager.N1vNRFSd
public class TabLayout extends HorizontalScrollView {
    public final int aunfN;
    public ColorStateList bBHqyf;
    public final int c7YX1WU9;
    public Drawable cOkM2;
    public ColorStateList ca3iT;
    public final int dNE3s;
    public androidx.viewpager.widget.MY3jR dUMDR3;
    public int egwiL;
    public int fdmP9GD;
    public int gWHlGdCk;
    public W7Cnq5 gmzPK;
    public int gzG2nSGx;
    public int hPPIn;
    public final int i2VlO;
    public com.google.android.material.tabs.MY3jR iAc5tE;
    public ValueAnimator iKLSkMU1;
    public int jG3Kcwxd;
    public int jac3rpKK;
    public final TimeInterpolator jjhZYMmG;
    public float kEFka3;
    public final ArrayList kTQyJgB;
    public float lw3QOa;
    public final int lxTJQA;
    public boolean mmRtg;
    public final int nhkrxQ;
    public int njNibPNp;
    public final wodoxfe.XbU7b pLwVUFgf;
    public ViewPager pl7gz;
    public int pz7TsV;
    public GU39Hcg qIFPdAS;
    public float qLTwSRg;
    public RFQ3AA8 qfNLGfG;
    public AAnYcst rIHX3;
    public int rNBr2J6;
    public boolean rVVCuD;
    public int sRtu3PUY;
    public int tEbMphw;
    public boolean tsE7SX;
    public int unpHX;
    public DataSetObserver utI2b6;
    public final ArrayList vo5p9AUA;
    public int vskcqLTQ;
    public boolean vzUOf;
    public RFQ3AA8 xDFeab8G;
    public int xINpNt2d;
    public ColorStateList xnFvJEz;
    public PorterDuff.Mode ytgMq;
    public final XbU7b zYD7SXW6;
    public int zigsCJW;
    public static final int x7Pg0Y = Bv3FS.Widget_Design_TabLayout;
    public static final wodoxfe.XbU7b lMYBjm1Z = new wodoxfe.GU39Hcg(16);

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements ViewPager.GU39Hcg {
        public boolean njNibPNp;

        public AAnYcst() {
        }

        public void aXYSYCVY(boolean z10) {
            this.njNibPNp = z10;
        }

        @Override // androidx.viewpager.widget.ViewPager.GU39Hcg
        public void eszJ2B0a(ViewPager viewPager, androidx.viewpager.widget.MY3jR mY3jR, androidx.viewpager.widget.MY3jR mY3jR2) {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.pl7gz == viewPager) {
                tabLayout.ydGaB1bU(mY3jR2, this.njNibPNp);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class GU39Hcg implements ViewPager.HicDZW {
        public int gmzPK;
        public final WeakReference njNibPNp;
        public int vo5p9AUA;

        public GU39Hcg(TabLayout tabLayout) {
            this.njNibPNp = new WeakReference(tabLayout);
        }

        public void eszJ2B0a() {
            this.gmzPK = 0;
            this.vo5p9AUA = 0;
        }

        @Override // androidx.viewpager.widget.ViewPager.HicDZW
        public void onPageScrollStateChanged(int i10) {
            this.vo5p9AUA = this.gmzPK;
            this.gmzPK = i10;
            TabLayout tabLayout = (TabLayout) this.njNibPNp.get();
            if (tabLayout != null) {
                tabLayout.hOK23P5(this.gmzPK);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.HicDZW
        public void onPageScrolled(int i10, float f10, int i11) {
            TabLayout tabLayout = (TabLayout) this.njNibPNp.get();
            if (tabLayout != null) {
                int i12 = this.gmzPK;
                boolean z10 = true;
                if (i12 == 2 && this.vo5p9AUA != 1) {
                    z10 = false;
                }
                if (i12 == 2 && this.vo5p9AUA == 0) {
                    z10 = false;
                }
                tabLayout.aNB31q(i10, f10, z10, z10, false);
            }
        }

        @Override // androidx.viewpager.widget.ViewPager.HicDZW
        public void onPageSelected(int i10) {
            TabLayout tabLayout = (TabLayout) this.njNibPNp.get();
            if (tabLayout == null || tabLayout.getSelectedTabPosition() == i10 || i10 >= tabLayout.getTabCount()) {
                return;
            }
            int i11 = this.gmzPK;
            tabLayout.sgXstV(tabLayout.wtGiK9b(i10), i11 == 0 || (i11 == 2 && this.vo5p9AUA == 0));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w extends RFQ3AA8 {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements ValueAnimator.AnimatorUpdateListener {
        public MY3jR() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TabLayout.this.scrollTo(((Integer) valueAnimator.getAnimatedValue()).intValue(), 0);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd extends DataSetObserver {
        public N1vNRFSd() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            TabLayout.this.z3luKc();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            TabLayout.this.z3luKc();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        void onTabReselected(W7Cnq5 w7Cnq5);

        void onTabSelected(W7Cnq5 w7Cnq5);

        void onTabUnselected(W7Cnq5 w7Cnq5);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class TabView extends LinearLayout {
        public Drawable dNE3s;
        public View fdmP9GD;
        public ImageView gmzPK;
        public int i2VlO;
        public W7Cnq5 njNibPNp;
        public ImageView pz7TsV;
        public TextView vo5p9AUA;
        public TextView vskcqLTQ;
        public com.google.android.material.badge.MY3jR xINpNt2d;
        public View zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements View.OnLayoutChangeListener {
            public final /* synthetic */ View njNibPNp;

            public MY3jR(View view) {
                this.njNibPNp = view;
            }

            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                if (this.njNibPNp.getVisibility() == 0) {
                    TabView.this.rtsRj(this.njNibPNp);
                }
            }
        }

        public TabView(Context context) {
            super(context);
            this.i2VlO = 2;
            n84TFkA9(context);
            B7egvu.gGesuy64(this, TabLayout.this.xINpNt2d, TabLayout.this.fdmP9GD, TabLayout.this.vskcqLTQ, TabLayout.this.pz7TsV);
            setGravity(17);
            setOrientation(!TabLayout.this.vzUOf ? 1 : 0);
            setClickable(true);
            B7egvu.jwHWK(this, UvR31Td.aXYSYCVY(getContext(), 1002));
        }

        private com.google.android.material.badge.MY3jR getBadge() {
            return this.xINpNt2d;
        }

        private com.google.android.material.badge.MY3jR getOrCreateBadge() {
            if (this.xINpNt2d == null) {
                this.xINpNt2d = com.google.android.material.badge.MY3jR.zDWsfFRp(getContext());
            }
            jAM6dcNA();
            com.google.android.material.badge.MY3jR mY3jR = this.xINpNt2d;
            if (mY3jR != null) {
                return mY3jR;
            }
            throw new IllegalStateException("Unable to create badge");
        }

        public final void bsO5Vo() {
            setOrientation(!TabLayout.this.vzUOf ? 1 : 0);
            TextView textView = this.vskcqLTQ;
            if (textView == null && this.pz7TsV == null) {
                c1pvtY(this.vo5p9AUA, this.gmzPK, true);
            } else {
                c1pvtY(textView, this.pz7TsV, false);
            }
        }

        /* JADX WARN: Code duplicated, block: B:27:0x0060  */
        public final void c1pvtY(TextView textView, ImageView imageView, boolean z10) {
            boolean z11;
            W7Cnq5 w7Cnq5 = this.njNibPNp;
            Drawable drawableMutate = (w7Cnq5 == null || w7Cnq5.osx7Pl0E() == null) ? null : kvnq9ju.MY3jR.jAM6dcNA(this.njNibPNp.osx7Pl0E()).mutate();
            if (drawableMutate != null) {
                kvnq9ju.MY3jR.yxejkub(drawableMutate, TabLayout.this.bBHqyf);
                PorterDuff.Mode mode = TabLayout.this.ytgMq;
                if (mode != null) {
                    kvnq9ju.MY3jR.mTWLV(drawableMutate, mode);
                }
            }
            W7Cnq5 w7Cnq6 = this.njNibPNp;
            CharSequence charSequenceRjljd6i = w7Cnq6 != null ? w7Cnq6.rjljd6i() : null;
            if (imageView != null) {
                if (drawableMutate != null) {
                    imageView.setImageDrawable(drawableMutate);
                    imageView.setVisibility(0);
                    setVisibility(0);
                } else {
                    imageView.setVisibility(8);
                    imageView.setImageDrawable(null);
                }
            }
            boolean zIsEmpty = TextUtils.isEmpty(charSequenceRjljd6i);
            if (textView != null) {
                if (!zIsEmpty) {
                    z11 = this.njNibPNp.dUI84 == 1;
                }
                textView.setText(!zIsEmpty ? charSequenceRjljd6i : null);
                textView.setVisibility(z11 ? 0 : 8);
                if (!zIsEmpty) {
                    setVisibility(0);
                }
            } else {
                z11 = false;
            }
            if (z10 && imageView != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) imageView.getLayoutParams();
                int iDUI84 = (z11 && imageView.getVisibility() == 0) ? (int) ZKBAd.dUI84(getContext(), 8) : 0;
                if (TabLayout.this.vzUOf) {
                    if (iDUI84 != XR9Xco.eszJ2B0a(marginLayoutParams)) {
                        XR9Xco.eLbhX59K(marginLayoutParams, iDUI84);
                        marginLayoutParams.bottomMargin = 0;
                        imageView.setLayoutParams(marginLayoutParams);
                        imageView.requestLayout();
                    }
                } else if (iDUI84 != marginLayoutParams.bottomMargin) {
                    marginLayoutParams.bottomMargin = iDUI84;
                    XR9Xco.eLbhX59K(marginLayoutParams, 0);
                    imageView.setLayoutParams(marginLayoutParams);
                    imageView.requestLayout();
                }
            }
            W7Cnq5 w7Cnq7 = this.njNibPNp;
            CharSequence charSequence = w7Cnq7 != null ? w7Cnq7.zDWsfFRp : null;
            if (zIsEmpty) {
                charSequenceRjljd6i = charSequence;
            }
            BgOcqi.eszJ2B0a(this, charSequenceRjljd6i);
        }

        public final float dUI84(Layout layout, int i10, float f10) {
            return layout.getLineWidth(i10) * (f10 / layout.getPaint().getTextSize());
        }

        @Override // android.view.ViewGroup, android.view.View
        public void drawableStateChanged() {
            super.drawableStateChanged();
            int[] drawableState = getDrawableState();
            Drawable drawable = this.dNE3s;
            if ((drawable == null || !drawable.isStateful()) ? false : this.dNE3s.setState(drawableState)) {
                invalidate();
                TabLayout.this.invalidate();
            }
        }

        public int getContentHeight() {
            View[] viewArr = {this.vo5p9AUA, this.gmzPK, this.fdmP9GD};
            int iMax = 0;
            int iMin = 0;
            boolean z10 = false;
            for (int i10 = 0; i10 < 3; i10++) {
                View view = viewArr[i10];
                if (view != null && view.getVisibility() == 0) {
                    iMin = z10 ? Math.min(iMin, view.getTop()) : view.getTop();
                    iMax = z10 ? Math.max(iMax, view.getBottom()) : view.getBottom();
                    z10 = true;
                }
            }
            return iMax - iMin;
        }

        public int getContentWidth() {
            View[] viewArr = {this.vo5p9AUA, this.gmzPK, this.fdmP9GD};
            int iMax = 0;
            int iMin = 0;
            boolean z10 = false;
            for (int i10 = 0; i10 < 3; i10++) {
                View view = viewArr[i10];
                if (view != null && view.getVisibility() == 0) {
                    iMin = z10 ? Math.min(iMin, view.getLeft()) : view.getLeft();
                    iMax = z10 ? Math.max(iMax, view.getRight()) : view.getRight();
                    z10 = true;
                }
            }
            return iMax - iMin;
        }

        public W7Cnq5 getTab() {
            return this.njNibPNp;
        }

        public final void jAM6dcNA() {
            W7Cnq5 w7Cnq5;
            W7Cnq5 w7Cnq6;
            if (q1ORKN()) {
                if (this.fdmP9GD != null) {
                    rJCQt16();
                    return;
                }
                if (this.gmzPK != null && (w7Cnq6 = this.njNibPNp) != null && w7Cnq6.osx7Pl0E() != null) {
                    View view = this.zYD7SXW6;
                    ImageView imageView = this.gmzPK;
                    if (view == imageView) {
                        rtsRj(imageView);
                        return;
                    } else {
                        rJCQt16();
                        mTWLV(this.gmzPK);
                        return;
                    }
                }
                if (this.vo5p9AUA == null || (w7Cnq5 = this.njNibPNp) == null || w7Cnq5.oZ7qYn() != 1) {
                    rJCQt16();
                    return;
                }
                View view2 = this.zYD7SXW6;
                TextView textView = this.vo5p9AUA;
                if (view2 == textView) {
                    rtsRj(textView);
                } else {
                    rJCQt16();
                    mTWLV(this.vo5p9AUA);
                }
            }
        }

        public final void mTWLV(View view) {
            if (q1ORKN() && view != null) {
                oZ7qYn(false);
                com.google.android.material.badge.AAnYcst.eszJ2B0a(this.xINpNt2d, view, qLLw0g(view));
                this.zYD7SXW6 = view;
            }
        }

        public final void n84TFkA9(Context context) {
            int i10 = TabLayout.this.nhkrxQ;
            if (i10 != 0) {
                Drawable drawableAXYSYCVY = epklhjf.MY3jR.aXYSYCVY(context, i10);
                this.dNE3s = drawableAXYSYCVY;
                if (drawableAXYSYCVY != null && drawableAXYSYCVY.isStateful()) {
                    this.dNE3s.setState(getDrawableState());
                }
            } else {
                this.dNE3s = null;
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(0);
            Drawable rippleDrawable = gradientDrawable;
            if (TabLayout.this.xnFvJEz != null) {
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setCornerRadius(1.0E-5f);
                gradientDrawable2.setColor(-1);
                ColorStateList colorStateListEszJ2B0a = zmj5nmx.AAnYcst.eszJ2B0a(TabLayout.this.xnFvJEz);
                boolean z10 = TabLayout.this.mmRtg;
                GradientDrawable gradientDrawable3 = gradientDrawable;
                if (z10) {
                    gradientDrawable3 = null;
                }
                rippleDrawable = new RippleDrawable(colorStateListEszJ2B0a, gradientDrawable3, z10 ? null : gradientDrawable2);
            }
            B7egvu.ax4dV(this, rippleDrawable);
            TabLayout.this.invalidate();
        }

        public final void oZ7qYn(boolean z10) {
            setClipChildren(z10);
            setClipToPadding(z10);
            ViewGroup viewGroup = (ViewGroup) getParent();
            if (viewGroup != null) {
                viewGroup.setClipChildren(z10);
                viewGroup.setClipToPadding(z10);
            }
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
            LksRT6 lksRT6IqeJCB = LksRT6.iqeJCB(accessibilityNodeInfo);
            com.google.android.material.badge.MY3jR mY3jR = this.xINpNt2d;
            if (mY3jR != null && mY3jR.isVisible()) {
                lksRT6IqeJCB.pv6OM(this.xINpNt2d.rjljd6i());
            }
            lksRT6IqeJCB.sgCXktTD(LksRT6.W7Cnq5.osx7Pl0E(0, 1, this.njNibPNp.dUI84(), 1, false, isSelected()));
            if (isSelected()) {
                lksRT6IqeJCB.u4hrVG5i(false);
                lksRT6IqeJCB.ajI4U(LksRT6.MY3jR.rjljd6i);
            }
            lksRT6IqeJCB.k85yoboL(getResources().getString(Lx1jI.item_view_role_description));
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i10, int i11) {
            Layout layout;
            int size = View.MeasureSpec.getSize(i10);
            int mode = View.MeasureSpec.getMode(i10);
            int tabMaxWidth = TabLayout.this.getTabMaxWidth();
            if (tabMaxWidth > 0 && (mode == 0 || size > tabMaxWidth)) {
                i10 = View.MeasureSpec.makeMeasureSpec(TabLayout.this.gzG2nSGx, Integer.MIN_VALUE);
            }
            super.onMeasure(i10, i11);
            if (this.vo5p9AUA != null) {
                float f10 = TabLayout.this.lw3QOa;
                int i12 = this.i2VlO;
                ImageView imageView = this.gmzPK;
                if (imageView == null || imageView.getVisibility() != 0) {
                    TextView textView = this.vo5p9AUA;
                    if (textView != null && textView.getLineCount() > 1) {
                        f10 = TabLayout.this.kEFka3;
                    }
                } else {
                    i12 = 1;
                }
                float textSize = this.vo5p9AUA.getTextSize();
                int lineCount = this.vo5p9AUA.getLineCount();
                int iZDWsfFRp = androidx.core.widget.Lx1jI.zDWsfFRp(this.vo5p9AUA);
                if (f10 != textSize || (iZDWsfFRp >= 0 && i12 != iZDWsfFRp)) {
                    if (TabLayout.this.tEbMphw != 1 || f10 <= textSize || lineCount != 1 || ((layout = this.vo5p9AUA.getLayout()) != null && dUI84(layout, 0, f10) <= (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight())) {
                        this.vo5p9AUA.setTextSize(0, f10);
                        this.vo5p9AUA.setMaxLines(i12);
                        super.onMeasure(i10, i11);
                    }
                }
            }
        }

        public final void osx7Pl0E(View view) {
            if (view == null) {
                return;
            }
            view.addOnLayoutChangeListener(new MY3jR(view));
        }

        public final void oyaOvpOs() {
            sMxPLer();
            W7Cnq5 w7Cnq5 = this.njNibPNp;
            setSelected(w7Cnq5 != null && w7Cnq5.zPJpxWz());
        }

        @Override // android.view.View
        public boolean performClick() {
            boolean zPerformClick = super.performClick();
            if (this.njNibPNp == null) {
                return zPerformClick;
            }
            if (!zPerformClick) {
                playSoundEffect(0);
            }
            this.njNibPNp.q1ORKN();
            return true;
        }

        public final boolean q1ORKN() {
            return this.xINpNt2d != null;
        }

        public final FrameLayout qLLw0g(View view) {
            if ((view == this.gmzPK || view == this.vo5p9AUA) && com.google.android.material.badge.AAnYcst.eszJ2B0a) {
                return (FrameLayout) view.getParent();
            }
            return null;
        }

        public final void rJCQt16() {
            if (q1ORKN()) {
                oZ7qYn(true);
                View view = this.zYD7SXW6;
                if (view != null) {
                    com.google.android.material.badge.AAnYcst.zDWsfFRp(this.xINpNt2d, view);
                    this.zYD7SXW6 = null;
                }
            }
        }

        public final FrameLayout rjljd6i() {
            FrameLayout frameLayout = new FrameLayout(getContext());
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            return frameLayout;
        }

        public final void rtsRj(View view) {
            if (q1ORKN() && view == this.zYD7SXW6) {
                com.google.android.material.badge.AAnYcst.ivfTYNl(this.xINpNt2d, view, qLLw0g(view));
            }
        }

        public final void sMxPLer() {
            ViewParent parent;
            W7Cnq5 w7Cnq5 = this.njNibPNp;
            View viewIvfTYNl = w7Cnq5 != null ? w7Cnq5.ivfTYNl() : null;
            if (viewIvfTYNl != null) {
                ViewParent parent2 = viewIvfTYNl.getParent();
                if (parent2 != this) {
                    if (parent2 != null) {
                        ((ViewGroup) parent2).removeView(viewIvfTYNl);
                    }
                    View view = this.fdmP9GD;
                    if (view != null && (parent = view.getParent()) != null) {
                        ((ViewGroup) parent).removeView(this.fdmP9GD);
                    }
                    addView(viewIvfTYNl);
                }
                this.fdmP9GD = viewIvfTYNl;
                TextView textView = this.vo5p9AUA;
                if (textView != null) {
                    textView.setVisibility(8);
                }
                ImageView imageView = this.gmzPK;
                if (imageView != null) {
                    imageView.setVisibility(8);
                    this.gmzPK.setImageDrawable(null);
                }
                TextView textView2 = (TextView) viewIvfTYNl.findViewById(R.id.text1);
                this.vskcqLTQ = textView2;
                if (textView2 != null) {
                    this.i2VlO = androidx.core.widget.Lx1jI.zDWsfFRp(textView2);
                }
                this.pz7TsV = (ImageView) viewIvfTYNl.findViewById(R.id.icon);
            } else {
                View view2 = this.fdmP9GD;
                if (view2 != null) {
                    removeView(view2);
                    this.fdmP9GD = null;
                }
                this.vskcqLTQ = null;
                this.pz7TsV = null;
            }
            if (this.fdmP9GD == null) {
                if (this.gmzPK == null) {
                    uTIfLNK0();
                }
                if (this.vo5p9AUA == null) {
                    uYRSwDm();
                    this.i2VlO = androidx.core.widget.Lx1jI.zDWsfFRp(this.vo5p9AUA);
                }
                androidx.core.widget.Lx1jI.mTWLV(this.vo5p9AUA, TabLayout.this.dNE3s);
                if (!isSelected() || TabLayout.this.zigsCJW == -1) {
                    androidx.core.widget.Lx1jI.mTWLV(this.vo5p9AUA, TabLayout.this.i2VlO);
                } else {
                    androidx.core.widget.Lx1jI.mTWLV(this.vo5p9AUA, TabLayout.this.zigsCJW);
                }
                ColorStateList colorStateList = TabLayout.this.ca3iT;
                if (colorStateList != null) {
                    this.vo5p9AUA.setTextColor(colorStateList);
                }
                c1pvtY(this.vo5p9AUA, this.gmzPK, true);
                jAM6dcNA();
                osx7Pl0E(this.gmzPK);
                osx7Pl0E(this.vo5p9AUA);
            } else {
                TextView textView3 = this.vskcqLTQ;
                if (textView3 != null || this.pz7TsV != null) {
                    c1pvtY(textView3, this.pz7TsV, false);
                }
            }
            if (w7Cnq5 == null || TextUtils.isEmpty(w7Cnq5.zDWsfFRp)) {
                return;
            }
            setContentDescription(w7Cnq5.zDWsfFRp);
        }

        @Override // android.view.View
        public void setSelected(boolean z10) {
            isSelected();
            super.setSelected(z10);
            TextView textView = this.vo5p9AUA;
            if (textView != null) {
                textView.setSelected(z10);
            }
            ImageView imageView = this.gmzPK;
            if (imageView != null) {
                imageView.setSelected(z10);
            }
            View view = this.fdmP9GD;
            if (view != null) {
                view.setSelected(z10);
            }
        }

        public void setTab(W7Cnq5 w7Cnq5) {
            if (w7Cnq5 != this.njNibPNp) {
                this.njNibPNp = w7Cnq5;
                oyaOvpOs();
            }
        }

        public final void uTIfLNK0() {
            ViewGroup viewGroup;
            if (com.google.android.material.badge.AAnYcst.eszJ2B0a) {
                FrameLayout frameLayoutRjljd6i = rjljd6i();
                addView(frameLayoutRjljd6i, 0);
                viewGroup = frameLayoutRjljd6i;
            } else {
                viewGroup = this;
            }
            ImageView imageView = (ImageView) LayoutInflater.from(getContext()).inflate(g13xi.HicDZW.design_layout_tab_icon, viewGroup, false);
            this.gmzPK = imageView;
            viewGroup.addView(imageView, 0);
        }

        public final void uYRSwDm() {
            ViewGroup viewGroup;
            if (com.google.android.material.badge.AAnYcst.eszJ2B0a) {
                FrameLayout frameLayoutRjljd6i = rjljd6i();
                addView(frameLayoutRjljd6i);
                viewGroup = frameLayoutRjljd6i;
            } else {
                viewGroup = this;
            }
            TextView textView = (TextView) LayoutInflater.from(getContext()).inflate(g13xi.HicDZW.design_layout_tab_text, viewGroup, false);
            this.vo5p9AUA = textView;
            viewGroup.addView(textView);
        }

        public void yxejkub() {
            setTab(null);
            setSelected(false);
        }

        public final void zPJpxWz(Canvas canvas) {
            Drawable drawable = this.dNE3s;
            if (drawable != null) {
                drawable.setBounds(getLeft(), getTop(), getRight(), getBottom());
                this.dNE3s.draw(canvas);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class W7Cnq5 {
        public Drawable aXYSYCVY;
        public CharSequence eLbhX59K;
        public Object eszJ2B0a;
        public TabLayout oZ7qYn;
        public View osx7Pl0E;
        public TabView rjljd6i;
        public CharSequence zDWsfFRp;
        public int ivfTYNl = -1;
        public int dUI84 = 1;
        public int zPJpxWz = -1;

        public int dUI84() {
            return this.ivfTYNl;
        }

        public View ivfTYNl() {
            return this.osx7Pl0E;
        }

        public W7Cnq5 jAM6dcNA(CharSequence charSequence) {
            if (TextUtils.isEmpty(this.zDWsfFRp) && !TextUtils.isEmpty(charSequence)) {
                this.rjljd6i.setContentDescription(charSequence);
            }
            this.eLbhX59K = charSequence;
            rtsRj();
            return this;
        }

        public W7Cnq5 mTWLV(Drawable drawable) {
            this.aXYSYCVY = drawable;
            TabLayout tabLayout = this.oZ7qYn;
            if (tabLayout.jac3rpKK == 1 || tabLayout.tEbMphw == 2) {
                tabLayout.rrOpSI(true);
            }
            rtsRj();
            if (com.google.android.material.badge.AAnYcst.eszJ2B0a && this.rjljd6i.q1ORKN() && this.rjljd6i.xINpNt2d.isVisible()) {
                this.rjljd6i.invalidate();
            }
            return this;
        }

        public int oZ7qYn() {
            return this.dUI84;
        }

        public Drawable osx7Pl0E() {
            return this.aXYSYCVY;
        }

        public void q1ORKN() {
            TabLayout tabLayout = this.oZ7qYn;
            if (tabLayout == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            tabLayout.myMyVU(this);
        }

        public void qLLw0g() {
            this.oZ7qYn = null;
            this.rjljd6i = null;
            this.eszJ2B0a = null;
            this.aXYSYCVY = null;
            this.zPJpxWz = -1;
            this.eLbhX59K = null;
            this.zDWsfFRp = null;
            this.ivfTYNl = -1;
            this.osx7Pl0E = null;
        }

        public void rJCQt16(int i10) {
            this.ivfTYNl = i10;
        }

        public CharSequence rjljd6i() {
            return this.eLbhX59K;
        }

        public void rtsRj() {
            TabView tabView = this.rjljd6i;
            if (tabView != null) {
                tabView.oyaOvpOs();
            }
        }

        public W7Cnq5 uTIfLNK0(CharSequence charSequence) {
            this.zDWsfFRp = charSequence;
            rtsRj();
            return this;
        }

        public W7Cnq5 uYRSwDm(int i10) {
            return yxejkub(LayoutInflater.from(this.rjljd6i.getContext()).inflate(i10, (ViewGroup) this.rjljd6i, false));
        }

        public W7Cnq5 yxejkub(View view) {
            this.osx7Pl0E = view;
            rtsRj();
            return this;
        }

        public boolean zPJpxWz() {
            TabLayout tabLayout = this.oZ7qYn;
            if (tabLayout == null) {
                throw new IllegalArgumentException("Tab not attached to a TabLayout");
            }
            int selectedTabPosition = tabLayout.getSelectedTabPosition();
            return selectedTabPosition != -1 && selectedTabPosition == this.ivfTYNl;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b extends LinearLayout {
        public ValueAnimator njNibPNp;
        public int vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements ValueAnimator.AnimatorUpdateListener {
            public final /* synthetic */ View aXYSYCVY;
            public final /* synthetic */ View eszJ2B0a;

            public MY3jR(View view, View view2) {
                this.eszJ2B0a = view;
                this.aXYSYCVY = view2;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                XbU7b.this.zPJpxWz(this.eszJ2B0a, this.aXYSYCVY, valueAnimator.getAnimatedFraction());
            }
        }

        public XbU7b(Context context) {
            super(context);
            this.vo5p9AUA = -1;
            setWillNotDraw(false);
        }

        public final void dUI84() {
            osx7Pl0E(TabLayout.this.getSelectedTabPosition());
        }

        @Override // android.view.View
        public void draw(Canvas canvas) {
            int height;
            int iHeight = TabLayout.this.cOkM2.getBounds().height();
            if (iHeight < 0) {
                iHeight = TabLayout.this.cOkM2.getIntrinsicHeight();
            }
            int i10 = TabLayout.this.hPPIn;
            if (i10 == 0) {
                height = getHeight() - iHeight;
                iHeight = getHeight();
            } else if (i10 != 1) {
                height = 0;
                if (i10 != 2) {
                    iHeight = i10 != 3 ? 0 : getHeight();
                }
            } else {
                height = (getHeight() - iHeight) / 2;
                iHeight = (getHeight() + iHeight) / 2;
            }
            if (TabLayout.this.cOkM2.getBounds().width() > 0) {
                Rect bounds = TabLayout.this.cOkM2.getBounds();
                TabLayout.this.cOkM2.setBounds(bounds.left, height, bounds.right, iHeight);
                TabLayout.this.cOkM2.draw(canvas);
            }
            super.draw(canvas);
        }

        public void eLbhX59K(int i10, int i11) {
            ValueAnimator valueAnimator = this.njNibPNp;
            if (valueAnimator != null && valueAnimator.isRunning() && TabLayout.this.njNibPNp != i10) {
                this.njNibPNp.cancel();
            }
            qLLw0g(true, i10, i11);
        }

        public final void ivfTYNl() {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.njNibPNp == -1) {
                tabLayout.njNibPNp = tabLayout.getSelectedTabPosition();
            }
            osx7Pl0E(TabLayout.this.njNibPNp);
        }

        public void oZ7qYn(int i10, float f10) {
            TabLayout.this.njNibPNp = Math.round(i10 + f10);
            ValueAnimator valueAnimator = this.njNibPNp;
            if (valueAnimator != null && valueAnimator.isRunning()) {
                this.njNibPNp.cancel();
            }
            zPJpxWz(getChildAt(i10), getChildAt(i10 + 1), f10);
        }

        @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
        public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
            super.onLayout(z10, i10, i11, i12, i13);
            ValueAnimator valueAnimator = this.njNibPNp;
            if (valueAnimator == null || !valueAnimator.isRunning()) {
                ivfTYNl();
            } else {
                qLLw0g(false, TabLayout.this.getSelectedTabPosition(), -1);
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onMeasure(int i10, int i11) {
            super.onMeasure(i10, i11);
            if (View.MeasureSpec.getMode(i10) != 1073741824) {
                return;
            }
            TabLayout tabLayout = TabLayout.this;
            boolean z10 = true;
            if (tabLayout.jac3rpKK == 1 || tabLayout.tEbMphw == 2) {
                int childCount = getChildCount();
                int iMax = 0;
                for (int i12 = 0; i12 < childCount; i12++) {
                    View childAt = getChildAt(i12);
                    if (childAt.getVisibility() == 0) {
                        iMax = Math.max(iMax, childAt.getMeasuredWidth());
                    }
                }
                if (iMax <= 0) {
                    return;
                }
                if (iMax * childCount <= getMeasuredWidth() - (((int) ZKBAd.dUI84(getContext(), 16)) * 2)) {
                    boolean z11 = false;
                    for (int i13 = 0; i13 < childCount; i13++) {
                        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getChildAt(i13).getLayoutParams();
                        if (layoutParams.width != iMax || layoutParams.weight != 0.0f) {
                            layoutParams.width = iMax;
                            layoutParams.weight = 0.0f;
                            z11 = true;
                        }
                    }
                    z10 = z11;
                } else {
                    TabLayout tabLayout2 = TabLayout.this;
                    tabLayout2.jac3rpKK = 0;
                    tabLayout2.rrOpSI(false);
                }
                if (z10) {
                    super.onMeasure(i10, i11);
                }
            }
        }

        @Override // android.widget.LinearLayout, android.view.View
        public void onRtlPropertiesChanged(int i10) {
            super.onRtlPropertiesChanged(i10);
        }

        public final void osx7Pl0E(int i10) {
            if (TabLayout.this.jG3Kcwxd == 0 || (TabLayout.this.getTabSelectedIndicator().getBounds().left == -1 && TabLayout.this.getTabSelectedIndicator().getBounds().right == -1)) {
                View childAt = getChildAt(i10);
                com.google.android.material.tabs.MY3jR mY3jR = TabLayout.this.iAc5tE;
                TabLayout tabLayout = TabLayout.this;
                mY3jR.eLbhX59K(tabLayout, childAt, tabLayout.cOkM2);
                TabLayout.this.njNibPNp = i10;
            }
        }

        public final void qLLw0g(boolean z10, int i10, int i11) {
            TabLayout tabLayout = TabLayout.this;
            if (tabLayout.njNibPNp == i10) {
                return;
            }
            View childAt = getChildAt(tabLayout.getSelectedTabPosition());
            View childAt2 = getChildAt(i10);
            if (childAt2 == null) {
                dUI84();
                return;
            }
            TabLayout.this.njNibPNp = i10;
            MY3jR mY3jR = new MY3jR(childAt, childAt2);
            if (!z10) {
                this.njNibPNp.removeAllUpdateListeners();
                this.njNibPNp.addUpdateListener(mY3jR);
                return;
            }
            ValueAnimator valueAnimator = new ValueAnimator();
            this.njNibPNp = valueAnimator;
            valueAnimator.setInterpolator(TabLayout.this.jjhZYMmG);
            valueAnimator.setDuration(i11);
            valueAnimator.setFloatValues(0.0f, 1.0f);
            valueAnimator.addUpdateListener(mY3jR);
            valueAnimator.start();
        }

        public void rjljd6i(int i10) {
            Rect bounds = TabLayout.this.cOkM2.getBounds();
            TabLayout.this.cOkM2.setBounds(bounds.left, 0, bounds.right, i10);
            requestLayout();
        }

        public boolean zDWsfFRp() {
            int childCount = getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                if (getChildAt(i10).getWidth() <= 0) {
                    return true;
                }
            }
            return false;
        }

        public final void zPJpxWz(View view, View view2, float f10) {
            if (view == null || view.getWidth() <= 0) {
                Drawable drawable = TabLayout.this.cOkM2;
                drawable.setBounds(-1, drawable.getBounds().top, -1, TabLayout.this.cOkM2.getBounds().bottom);
            } else {
                com.google.android.material.tabs.MY3jR mY3jR = TabLayout.this.iAc5tE;
                TabLayout tabLayout = TabLayout.this;
                mY3jR.zDWsfFRp(tabLayout, view, view2, f10, tabLayout.cOkM2);
            }
            B7egvu.zlPyDfl(this);
        }
    }

    public TabLayout(Context context) {
        this(context, null);
    }

    private int getDefaultHeight() {
        int size = this.vo5p9AUA.size();
        for (int i10 = 0; i10 < size; i10++) {
            W7Cnq5 w7Cnq5 = (W7Cnq5) this.vo5p9AUA.get(i10);
            if (w7Cnq5 != null && w7Cnq5.osx7Pl0E() != null && !TextUtils.isEmpty(w7Cnq5.rjljd6i())) {
                return !this.vzUOf ? 72 : 48;
            }
        }
        return 48;
    }

    private int getTabMinWidth() {
        int i10 = this.aunfN;
        if (i10 != -1) {
            return i10;
        }
        int i11 = this.tEbMphw;
        if (i11 == 0 || i11 == 2) {
            return this.c7YX1WU9;
        }
        return 0;
    }

    private int getTabScrollRange() {
        return Math.max(0, ((this.zYD7SXW6.getWidth() - getWidth()) - getPaddingLeft()) - getPaddingRight());
    }

    public static ColorStateList n84TFkA9(int i10, int i11) {
        return new ColorStateList(new int[][]{HorizontalScrollView.SELECTED_STATE_SET, HorizontalScrollView.EMPTY_STATE_SET}, new int[]{i11, i10});
    }

    private void setSelectedTabView(int i10) {
        int childCount = this.zYD7SXW6.getChildCount();
        if (i10 < childCount) {
            int i11 = 0;
            while (i11 < childCount) {
                View childAt = this.zYD7SXW6.getChildAt(i11);
                if ((i11 != i10 || childAt.isSelected()) && (i11 == i10 || !childAt.isSelected())) {
                    childAt.setSelected(i11 == i10);
                    childAt.setActivated(i11 == i10);
                } else {
                    childAt.setSelected(i11 == i10);
                    childAt.setActivated(i11 == i10);
                    if (childAt instanceof TabView) {
                        ((TabView) childAt).sMxPLer();
                    }
                }
                i11++;
            }
        }
    }

    public void aNB31q(int i10, float f10, boolean z10, boolean z11, boolean z12) {
        int iRound = Math.round(i10 + f10);
        if (iRound < 0 || iRound >= this.zYD7SXW6.getChildCount()) {
            return;
        }
        if (z11) {
            this.zYD7SXW6.oZ7qYn(i10, f10);
        }
        ValueAnimator valueAnimator = this.iKLSkMU1;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.iKLSkMU1.cancel();
        }
        int iJAM6dcNA = jAM6dcNA(i10, f10);
        int scrollX = getScrollX();
        boolean z13 = (i10 < getSelectedTabPosition() && iJAM6dcNA >= scrollX) || (i10 > getSelectedTabPosition() && iJAM6dcNA <= scrollX) || i10 == getSelectedTabPosition();
        if (B7egvu.mK94T(this) == 1) {
            z13 = (i10 < getSelectedTabPosition() && iJAM6dcNA <= scrollX) || (i10 > getSelectedTabPosition() && iJAM6dcNA >= scrollX) || i10 == getSelectedTabPosition();
        }
        if (z13 || this.jG3Kcwxd == 1 || z12) {
            if (i10 < 0) {
                iJAM6dcNA = 0;
            }
            scrollTo(iJAM6dcNA, 0);
        }
        if (z10) {
            setSelectedTabView(iRound);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view) {
        uYRSwDm(view);
    }

    public final LinearLayout.LayoutParams bsO5Vo() {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -1);
        m7KrVcu(layoutParams);
        return layoutParams;
    }

    public final TabView c1pvtY(W7Cnq5 w7Cnq5) {
        wodoxfe.XbU7b xbU7b = this.pLwVUFgf;
        TabView tabView = xbU7b != null ? (TabView) xbU7b.acquire() : null;
        if (tabView == null) {
            tabView = new TabView(getContext());
        }
        tabView.setTab(w7Cnq5);
        tabView.setFocusable(true);
        tabView.setMinimumWidth(getTabMinWidth());
        if (TextUtils.isEmpty(w7Cnq5.zDWsfFRp)) {
            tabView.setContentDescription(w7Cnq5.eLbhX59K);
            return tabView;
        }
        tabView.setContentDescription(w7Cnq5.zDWsfFRp);
        return tabView;
    }

    public void ceTXybVl() {
        for (int childCount = this.zYD7SXW6.getChildCount() - 1; childCount >= 0; childCount--) {
            f4bPf(childCount);
        }
        Iterator it2 = this.vo5p9AUA.iterator();
        while (it2.hasNext()) {
            W7Cnq5 w7Cnq5 = (W7Cnq5) it2.next();
            it2.remove();
            w7Cnq5.qLLw0g();
            egsKh(w7Cnq5);
        }
        this.gmzPK = null;
    }

    public void d3penA(RFQ3AA8 rfq3aa8) {
        this.kTQyJgB.remove(rfq3aa8);
    }

    public void dUI84(RFQ3AA8 rfq3aa8) {
        if (this.kTQyJgB.contains(rfq3aa8)) {
            return;
        }
        this.kTQyJgB.add(rfq3aa8);
    }

    public final void eImdmIyv(W7Cnq5 w7Cnq5) {
        for (int size = this.kTQyJgB.size() - 1; size >= 0; size--) {
            ((RFQ3AA8) this.kTQyJgB.get(size)).onTabReselected(w7Cnq5);
        }
    }

    public final void eTQUrp(W7Cnq5 w7Cnq5) {
        for (int size = this.kTQyJgB.size() - 1; size >= 0; size--) {
            ((RFQ3AA8) this.kTQyJgB.get(size)).onTabUnselected(w7Cnq5);
        }
    }

    public boolean egsKh(W7Cnq5 w7Cnq5) {
        return lMYBjm1Z.eszJ2B0a(w7Cnq5);
    }

    public final void f4bPf(int i10) {
        TabView tabView = (TabView) this.zYD7SXW6.getChildAt(i10);
        this.zYD7SXW6.removeViewAt(i10);
        if (tabView != null) {
            tabView.yxejkub();
            this.pLwVUFgf.eszJ2B0a(tabView);
        }
        requestLayout();
    }

    public final void fIz14cTt(ViewPager viewPager, boolean z10, boolean z11) {
        ViewPager viewPager2 = this.pl7gz;
        if (viewPager2 != null) {
            GU39Hcg gU39Hcg = this.qIFPdAS;
            if (gU39Hcg != null) {
                viewPager2.removeOnPageChangeListener(gU39Hcg);
            }
            AAnYcst aAnYcst = this.rIHX3;
            if (aAnYcst != null) {
                this.pl7gz.removeOnAdapterChangeListener(aAnYcst);
            }
        }
        RFQ3AA8 rfq3aa8 = this.qfNLGfG;
        if (rfq3aa8 != null) {
            d3penA(rfq3aa8);
            this.qfNLGfG = null;
        }
        if (viewPager != null) {
            this.pl7gz = viewPager;
            if (this.qIFPdAS == null) {
                this.qIFPdAS = new GU39Hcg(this);
            }
            this.qIFPdAS.eszJ2B0a();
            viewPager.addOnPageChangeListener(this.qIFPdAS);
            HicDZW hicDZW = new HicDZW(viewPager);
            this.qfNLGfG = hicDZW;
            dUI84(hicDZW);
            androidx.viewpager.widget.MY3jR adapter = viewPager.getAdapter();
            if (adapter != null) {
                ydGaB1bU(adapter, z10);
            }
            if (this.rIHX3 == null) {
                this.rIHX3 = new AAnYcst();
            }
            this.rIHX3.aXYSYCVY(z10);
            viewPager.addOnAdapterChangeListener(this.rIHX3);
            setScrollPosition(viewPager.getCurrentItem(), 0.0f, true);
        } else {
            this.pl7gz = null;
            ydGaB1bU(null, false);
        }
        this.rVVCuD = z11;
    }

    public W7Cnq5 fk0tr() {
        W7Cnq5 w7Cnq5SMxPLer = sMxPLer();
        w7Cnq5SMxPLer.oZ7qYn = this;
        w7Cnq5SMxPLer.rjljd6i = c1pvtY(w7Cnq5SMxPLer);
        if (w7Cnq5SMxPLer.zPJpxWz != -1) {
            w7Cnq5SMxPLer.rjljd6i.setId(w7Cnq5SMxPLer.zPJpxWz);
        }
        return w7Cnq5SMxPLer;
    }

    public boolean gA0EO() {
        return this.tsE7SX;
    }

    public int getSelectedTabPosition() {
        W7Cnq5 w7Cnq5 = this.gmzPK;
        if (w7Cnq5 != null) {
            return w7Cnq5.dUI84();
        }
        return -1;
    }

    public int getTabCount() {
        return this.vo5p9AUA.size();
    }

    public int getTabGravity() {
        return this.jac3rpKK;
    }

    public ColorStateList getTabIconTint() {
        return this.bBHqyf;
    }

    public int getTabIndicatorAnimationMode() {
        return this.gWHlGdCk;
    }

    public int getTabIndicatorGravity() {
        return this.hPPIn;
    }

    public int getTabMaxWidth() {
        return this.gzG2nSGx;
    }

    public int getTabMode() {
        return this.tEbMphw;
    }

    public ColorStateList getTabRippleColor() {
        return this.xnFvJEz;
    }

    public Drawable getTabSelectedIndicator() {
        return this.cOkM2;
    }

    public ColorStateList getTabTextColors() {
        return this.ca3iT;
    }

    public void hOK23P5(int i10) {
        this.jG3Kcwxd = i10;
    }

    public final int jAM6dcNA(int i10, float f10) {
        View childAt;
        int i11 = this.tEbMphw;
        if ((i11 != 0 && i11 != 2) || (childAt = this.zYD7SXW6.getChildAt(i10)) == null) {
            return 0;
        }
        int i12 = i10 + 1;
        View childAt2 = i12 < this.zYD7SXW6.getChildCount() ? this.zYD7SXW6.getChildAt(i12) : null;
        int width = childAt.getWidth();
        int width2 = childAt2 != null ? childAt2.getWidth() : 0;
        int left = (childAt.getLeft() + (width / 2)) - (getWidth() / 2);
        int i13 = (int) ((width + width2) * 0.5f * f10);
        return B7egvu.mK94T(this) == 0 ? left + i13 : left - i13;
    }

    public final boolean jdF33N() {
        return getTabMode() == 0 || getTabMode() == 2;
    }

    public final void m7KrVcu(LinearLayout.LayoutParams layoutParams) {
        if (this.tEbMphw == 1 && this.jac3rpKK == 0) {
            layoutParams.width = 0;
            layoutParams.weight = 1.0f;
        } else {
            layoutParams.width = -2;
            layoutParams.weight = 0.0f;
        }
    }

    public final void mK94T(W7Cnq5 w7Cnq5) {
        for (int size = this.kTQyJgB.size() - 1; size >= 0; size--) {
            ((RFQ3AA8) this.kTQyJgB.get(size)).onTabSelected(w7Cnq5);
        }
    }

    public final void mTWLV(int i10) {
        if (i10 != 0) {
            if (i10 == 1) {
                this.zYD7SXW6.setGravity(1);
                return;
            } else if (i10 != 2) {
                return;
            }
        }
        this.zYD7SXW6.setGravity(8388611);
    }

    public void myMyVU(W7Cnq5 w7Cnq5) {
        sgXstV(w7Cnq5, true);
    }

    public final void nyeBEo() {
        if (this.iKLSkMU1 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.iKLSkMU1 = valueAnimator;
            valueAnimator.setInterpolator(this.jjhZYMmG);
            this.iKLSkMU1.setDuration(this.egwiL);
            this.iKLSkMU1.addUpdateListener(new MY3jR());
        }
    }

    public void oZ7qYn(LNd998w lNd998w) {
        dUI84(lNd998w);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        JQAVH.ivfTYNl(this);
        if (this.pl7gz == null) {
            ViewParent parent = getParent();
            if (parent instanceof ViewPager) {
                fIz14cTt((ViewPager) parent, true, true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.rVVCuD) {
            setupWithViewPager(null);
            this.rVVCuD = false;
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        for (int i10 = 0; i10 < this.zYD7SXW6.getChildCount(); i10++) {
            View childAt = this.zYD7SXW6.getChildAt(i10);
            if (childAt instanceof TabView) {
                ((TabView) childAt).zPJpxWz(canvas);
            }
        }
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        LksRT6.iqeJCB(accessibilityNodeInfo).aB0u11(LksRT6.XbU7b.zDWsfFRp(1, getTabCount(), false, 1));
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return jdF33N() && super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:36:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        int iRound = Math.round(ZKBAd.dUI84(getContext(), getDefaultHeight()));
        int mode = View.MeasureSpec.getMode(i11);
        if (mode != Integer.MIN_VALUE) {
            if (mode == 0) {
                i11 = View.MeasureSpec.makeMeasureSpec(iRound + getPaddingTop() + getPaddingBottom(), 1073741824);
            }
        } else if (getChildCount() == 1 && View.MeasureSpec.getSize(i11) >= iRound) {
            getChildAt(0).setMinimumHeight(iRound);
        }
        int size = View.MeasureSpec.getSize(i10);
        if (View.MeasureSpec.getMode(i10) != 0) {
            int iDUI84 = this.lxTJQA;
            if (iDUI84 <= 0) {
                iDUI84 = (int) (size - ZKBAd.dUI84(getContext(), 56));
            }
            this.gzG2nSGx = iDUI84;
        }
        super.onMeasure(i10, i11);
        if (getChildCount() == 1) {
            View childAt = getChildAt(0);
            int i12 = this.tEbMphw;
            if (i12 == 0) {
                if (childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                    return;
                }
            } else if (i12 != 1) {
                if (i12 != 2) {
                    return;
                }
                if (childAt.getMeasuredWidth() >= getMeasuredWidth()) {
                    return;
                }
            } else if (childAt.getMeasuredWidth() == getMeasuredWidth()) {
                return;
            }
            childAt.measure(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), ViewGroup.getChildMeasureSpec(i11, getPaddingTop() + getPaddingBottom(), childAt.getLayoutParams().height));
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 8 || jdF33N()) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    public final void oyaOvpOs(W7Cnq5 w7Cnq5, int i10) {
        w7Cnq5.rJCQt16(i10);
        this.vo5p9AUA.add(i10, w7Cnq5);
        int size = this.vo5p9AUA.size();
        int i11 = -1;
        for (int i12 = i10 + 1; i12 < size; i12++) {
            if (((W7Cnq5) this.vo5p9AUA.get(i12)).dUI84() == this.njNibPNp) {
                i11 = i12;
            }
            ((W7Cnq5) this.vo5p9AUA.get(i12)).rJCQt16(i12);
        }
        this.njNibPNp = i11;
    }

    public final void q1ORKN(TabItem tabItem) {
        W7Cnq5 w7Cnq5Fk0tr = fk0tr();
        CharSequence charSequence = tabItem.njNibPNp;
        if (charSequence != null) {
            w7Cnq5Fk0tr.jAM6dcNA(charSequence);
        }
        Drawable drawable = tabItem.vo5p9AUA;
        if (drawable != null) {
            w7Cnq5Fk0tr.mTWLV(drawable);
        }
        int i10 = tabItem.gmzPK;
        if (i10 != 0) {
            w7Cnq5Fk0tr.uYRSwDm(i10);
        }
        if (!TextUtils.isEmpty(tabItem.getContentDescription())) {
            w7Cnq5Fk0tr.uTIfLNK0(tabItem.getContentDescription());
        }
        rjljd6i(w7Cnq5Fk0tr);
    }

    public void qLLw0g(W7Cnq5 w7Cnq5, boolean z10) {
        zPJpxWz(w7Cnq5, this.vo5p9AUA.size(), z10);
    }

    public final void rJCQt16() {
        int i10 = this.tEbMphw;
        B7egvu.gGesuy64(this.zYD7SXW6, (i10 == 0 || i10 == 2) ? Math.max(0, this.unpHX - this.xINpNt2d) : 0, 0, 0, 0);
        int i11 = this.tEbMphw;
        if (i11 == 0) {
            mTWLV(this.jac3rpKK);
        } else if (i11 == 1 || i11 == 2) {
            this.zYD7SXW6.setGravity(1);
        }
        rrOpSI(true);
    }

    public void rjljd6i(W7Cnq5 w7Cnq5) {
        qLLw0g(w7Cnq5, this.vo5p9AUA.isEmpty());
    }

    public void rrOpSI(boolean z10) {
        for (int i10 = 0; i10 < this.zYD7SXW6.getChildCount(); i10++) {
            View childAt = this.zYD7SXW6.getChildAt(i10);
            childAt.setMinimumWidth(getTabMinWidth());
            m7KrVcu((LinearLayout.LayoutParams) childAt.getLayoutParams());
            if (z10) {
                childAt.requestLayout();
            }
        }
    }

    public void rtsRj() {
        this.kTQyJgB.clear();
    }

    public W7Cnq5 sMxPLer() {
        W7Cnq5 w7Cnq5 = (W7Cnq5) lMYBjm1Z.acquire();
        return w7Cnq5 == null ? new W7Cnq5() : w7Cnq5;
    }

    public final void sVizei() {
        int size = this.vo5p9AUA.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((W7Cnq5) this.vo5p9AUA.get(i10)).rtsRj();
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        JQAVH.zDWsfFRp(this, f10);
    }

    public void setInlineLabel(boolean z10) {
        if (this.vzUOf != z10) {
            this.vzUOf = z10;
            for (int i10 = 0; i10 < this.zYD7SXW6.getChildCount(); i10++) {
                View childAt = this.zYD7SXW6.getChildAt(i10);
                if (childAt instanceof TabView) {
                    ((TabView) childAt).bsO5Vo();
                }
            }
            rJCQt16();
        }
    }

    public void setInlineLabelResource(int i10) {
        setInlineLabel(getResources().getBoolean(i10));
    }

    @Deprecated
    public void setOnTabSelectedListener(LNd998w lNd998w) {
        setOnTabSelectedListener((RFQ3AA8) lNd998w);
    }

    public void setScrollAnimatorListener(Animator.AnimatorListener animatorListener) {
        nyeBEo();
        this.iKLSkMU1.addListener(animatorListener);
    }

    public void setScrollPosition(int i10, float f10, boolean z10) {
        setScrollPosition(i10, f10, z10, true);
    }

    public void setSelectedTabIndicator(Drawable drawable) {
        if (drawable == null) {
            drawable = new GradientDrawable();
        }
        Drawable drawableMutate = kvnq9ju.MY3jR.jAM6dcNA(drawable).mutate();
        this.cOkM2 = drawableMutate;
        ojf0p.LNd998w.uYRSwDm(drawableMutate, this.sRtu3PUY);
        int intrinsicHeight = this.rNBr2J6;
        if (intrinsicHeight == -1) {
            intrinsicHeight = this.cOkM2.getIntrinsicHeight();
        }
        this.zYD7SXW6.rjljd6i(intrinsicHeight);
    }

    public void setSelectedTabIndicatorColor(int i10) {
        this.sRtu3PUY = i10;
        ojf0p.LNd998w.uYRSwDm(this.cOkM2, i10);
        rrOpSI(false);
    }

    public void setSelectedTabIndicatorGravity(int i10) {
        if (this.hPPIn != i10) {
            this.hPPIn = i10;
            B7egvu.zlPyDfl(this.zYD7SXW6);
        }
    }

    @Deprecated
    public void setSelectedTabIndicatorHeight(int i10) {
        this.rNBr2J6 = i10;
        this.zYD7SXW6.rjljd6i(i10);
    }

    public void setTabGravity(int i10) {
        if (this.jac3rpKK != i10) {
            this.jac3rpKK = i10;
            rJCQt16();
        }
    }

    public void setTabIconTint(ColorStateList colorStateList) {
        if (this.bBHqyf != colorStateList) {
            this.bBHqyf = colorStateList;
            sVizei();
        }
    }

    public void setTabIconTintResource(int i10) {
        setTabIconTint(epklhjf.MY3jR.eszJ2B0a(getContext(), i10));
    }

    public void setTabIndicatorAnimationMode(int i10) {
        this.gWHlGdCk = i10;
        if (i10 == 0) {
            this.iAc5tE = new com.google.android.material.tabs.MY3jR();
            return;
        }
        if (i10 == 1) {
            this.iAc5tE = new hgoty.MY3jR();
        } else {
            if (i10 == 2) {
                this.iAc5tE = new hgoty.AAnYcst();
                return;
            }
            throw new IllegalArgumentException(i10 + " is not a valid TabIndicatorAnimationMode");
        }
    }

    public void setTabIndicatorFullWidth(boolean z10) {
        this.tsE7SX = z10;
        this.zYD7SXW6.dUI84();
        B7egvu.zlPyDfl(this.zYD7SXW6);
    }

    public void setTabMode(int i10) {
        if (i10 != this.tEbMphw) {
            this.tEbMphw = i10;
            rJCQt16();
        }
    }

    public void setTabRippleColor(ColorStateList colorStateList) {
        if (this.xnFvJEz != colorStateList) {
            this.xnFvJEz = colorStateList;
            for (int i10 = 0; i10 < this.zYD7SXW6.getChildCount(); i10++) {
                View childAt = this.zYD7SXW6.getChildAt(i10);
                if (childAt instanceof TabView) {
                    ((TabView) childAt).n84TFkA9(getContext());
                }
            }
        }
    }

    public void setTabRippleColorResource(int i10) {
        setTabRippleColor(epklhjf.MY3jR.eszJ2B0a(getContext(), i10));
    }

    public void setTabTextColors(ColorStateList colorStateList) {
        if (this.ca3iT != colorStateList) {
            this.ca3iT = colorStateList;
            sVizei();
        }
    }

    @Deprecated
    public void setTabsFromPagerAdapter(androidx.viewpager.widget.MY3jR mY3jR) {
        ydGaB1bU(mY3jR, false);
    }

    public void setUnboundedRipple(boolean z10) {
        if (this.mmRtg != z10) {
            this.mmRtg = z10;
            for (int i10 = 0; i10 < this.zYD7SXW6.getChildCount(); i10++) {
                View childAt = this.zYD7SXW6.getChildAt(i10);
                if (childAt instanceof TabView) {
                    ((TabView) childAt).n84TFkA9(getContext());
                }
            }
        }
    }

    public void setUnboundedRippleResource(int i10) {
        setUnboundedRipple(getResources().getBoolean(i10));
    }

    public void setupWithViewPager(ViewPager viewPager) {
        setupWithViewPager(viewPager, true);
    }

    public void sgXstV(W7Cnq5 w7Cnq5, boolean z10) {
        W7Cnq5 w7Cnq6 = this.gmzPK;
        if (w7Cnq6 == w7Cnq5) {
            if (w7Cnq6 != null) {
                eImdmIyv(w7Cnq5);
                yxejkub(w7Cnq5.dUI84());
                return;
            }
            return;
        }
        int iDUI84 = w7Cnq5 != null ? w7Cnq5.dUI84() : -1;
        if (z10) {
            if ((w7Cnq6 == null || w7Cnq6.dUI84() == -1) && iDUI84 != -1) {
                setScrollPosition(iDUI84, 0.0f, true);
            } else {
                yxejkub(iDUI84);
            }
            if (iDUI84 != -1) {
                setSelectedTabView(iDUI84);
            }
        }
        this.gmzPK = w7Cnq5;
        if (w7Cnq6 != null && w7Cnq6.oZ7qYn != null) {
            eTQUrp(w7Cnq6);
        }
        if (w7Cnq5 != null) {
            mK94T(w7Cnq5);
        }
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return getTabScrollRange() > 0;
    }

    public final void uTIfLNK0(W7Cnq5 w7Cnq5) {
        TabView tabView = w7Cnq5.rjljd6i;
        tabView.setSelected(false);
        tabView.setActivated(false);
        this.zYD7SXW6.addView(tabView, w7Cnq5.dUI84(), bsO5Vo());
    }

    public final void uYRSwDm(View view) {
        if (!(view instanceof TabItem)) {
            throw new IllegalArgumentException("Only TabItem instances can be added to TabLayout");
        }
        q1ORKN((TabItem) view);
    }

    public W7Cnq5 wtGiK9b(int i10) {
        if (i10 < 0 || i10 >= getTabCount()) {
            return null;
        }
        return (W7Cnq5) this.vo5p9AUA.get(i10);
    }

    public void ydGaB1bU(androidx.viewpager.widget.MY3jR mY3jR, boolean z10) {
        DataSetObserver dataSetObserver;
        androidx.viewpager.widget.MY3jR mY3jR2 = this.dUMDR3;
        if (mY3jR2 != null && (dataSetObserver = this.utI2b6) != null) {
            mY3jR2.unregisterDataSetObserver(dataSetObserver);
        }
        this.dUMDR3 = mY3jR;
        if (z10 && mY3jR != null) {
            if (this.utI2b6 == null) {
                this.utI2b6 = new N1vNRFSd();
            }
            mY3jR.registerDataSetObserver(this.utI2b6);
        }
        z3luKc();
    }

    public final void yxejkub(int i10) {
        if (i10 == -1) {
            return;
        }
        if (getWindowToken() == null || !B7egvu.yiLiUsMh(this) || this.zYD7SXW6.zDWsfFRp()) {
            setScrollPosition(i10, 0.0f, true);
            return;
        }
        int scrollX = getScrollX();
        int iJAM6dcNA = jAM6dcNA(i10, 0.0f);
        if (scrollX != iJAM6dcNA) {
            nyeBEo();
            this.iKLSkMU1.setIntValues(scrollX, iJAM6dcNA);
            this.iKLSkMU1.start();
        }
        this.zYD7SXW6.eLbhX59K(i10, this.egwiL);
    }

    public void z3luKc() {
        int currentItem;
        ceTXybVl();
        androidx.viewpager.widget.MY3jR mY3jR = this.dUMDR3;
        if (mY3jR != null) {
            int count = mY3jR.getCount();
            for (int i10 = 0; i10 < count; i10++) {
                qLLw0g(fk0tr().jAM6dcNA(this.dUMDR3.getPageTitle(i10)), false);
            }
            ViewPager viewPager = this.pl7gz;
            if (viewPager == null || count <= 0 || (currentItem = viewPager.getCurrentItem()) == getSelectedTabPosition() || currentItem >= getTabCount()) {
                return;
            }
            myMyVU(wtGiK9b(currentItem));
        }
    }

    public void zPJpxWz(W7Cnq5 w7Cnq5, int i10, boolean z10) {
        if (w7Cnq5.oZ7qYn != this) {
            throw new IllegalArgumentException("Tab belongs to a different TabLayout.");
        }
        oyaOvpOs(w7Cnq5, i10);
        uTIfLNK0(w7Cnq5);
        if (z10) {
            w7Cnq5.q1ORKN();
        }
    }

    public TabLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, g13xi.RFQ3AA8.tabStyle);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i10) {
        uYRSwDm(view);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return generateDefaultLayoutParams();
    }

    @Deprecated
    public void setOnTabSelectedListener(RFQ3AA8 rfq3aa8) {
        RFQ3AA8 rfq3aa9 = this.xDFeab8G;
        if (rfq3aa9 != null) {
            d3penA(rfq3aa9);
        }
        this.xDFeab8G = rfq3aa8;
        if (rfq3aa8 != null) {
            dUI84(rfq3aa8);
        }
    }

    public void setScrollPosition(int i10, float f10, boolean z10, boolean z11) {
        aNB31q(i10, f10, z10, z11, true);
    }

    public void setupWithViewPager(ViewPager viewPager, boolean z10) {
        fIz14cTt(viewPager, z10, false);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TabLayout(Context context, AttributeSet attributeSet, int i10) {
        int i11 = x7Pg0Y;
        super(v8wlk89.MY3jR.eLbhX59K(context, attributeSet, i10, i11), attributeSet, i10);
        this.njNibPNp = -1;
        this.vo5p9AUA = new ArrayList();
        this.zigsCJW = -1;
        this.sRtu3PUY = 0;
        this.gzG2nSGx = IntCompanionObject.MAX_VALUE;
        this.rNBr2J6 = -1;
        this.kTQyJgB = new ArrayList();
        this.pLwVUFgf = new wodoxfe.W7Cnq5(12);
        Context context2 = getContext();
        setHorizontalScrollBarEnabled(false);
        XbU7b xbU7b = new XbU7b(context2);
        this.zYD7SXW6 = xbU7b;
        super.addView(xbU7b, 0, new FrameLayout.LayoutParams(-2, -1));
        int[] iArr = VVpVRy.TabLayout;
        int i12 = VVpVRy.TabLayout_tabTextAppearance;
        TypedArray typedArrayRjljd6i = IMpOqqn.rjljd6i(context2, attributeSet, iArr, i10, i11, i12);
        ColorStateList colorStateListDUI84 = ojf0p.LNd998w.dUI84(getBackground());
        if (colorStateListDUI84 != null) {
            q2br1ibc.HicDZW hicDZW = new q2br1ibc.HicDZW();
            hicDZW.oqgjooY(colorStateListDUI84);
            hicDZW.sVizei(context2);
            hicDZW.akPTh9t(B7egvu.n84TFkA9(this));
            B7egvu.ax4dV(this, hicDZW);
        }
        setSelectedTabIndicator(qphrm.RFQ3AA8.ivfTYNl(context2, typedArrayRjljd6i, VVpVRy.TabLayout_tabIndicator));
        setSelectedTabIndicatorColor(typedArrayRjljd6i.getColor(VVpVRy.TabLayout_tabIndicatorColor, 0));
        xbU7b.rjljd6i(typedArrayRjljd6i.getDimensionPixelSize(VVpVRy.TabLayout_tabIndicatorHeight, -1));
        setSelectedTabIndicatorGravity(typedArrayRjljd6i.getInt(VVpVRy.TabLayout_tabIndicatorGravity, 0));
        setTabIndicatorAnimationMode(typedArrayRjljd6i.getInt(VVpVRy.TabLayout_tabIndicatorAnimationMode, 0));
        setTabIndicatorFullWidth(typedArrayRjljd6i.getBoolean(VVpVRy.TabLayout_tabIndicatorFullWidth, true));
        int dimensionPixelSize = typedArrayRjljd6i.getDimensionPixelSize(VVpVRy.TabLayout_tabPadding, 0);
        this.pz7TsV = dimensionPixelSize;
        this.vskcqLTQ = dimensionPixelSize;
        this.fdmP9GD = dimensionPixelSize;
        this.xINpNt2d = dimensionPixelSize;
        this.xINpNt2d = typedArrayRjljd6i.getDimensionPixelSize(VVpVRy.TabLayout_tabPaddingStart, dimensionPixelSize);
        this.fdmP9GD = typedArrayRjljd6i.getDimensionPixelSize(VVpVRy.TabLayout_tabPaddingTop, this.fdmP9GD);
        this.vskcqLTQ = typedArrayRjljd6i.getDimensionPixelSize(VVpVRy.TabLayout_tabPaddingEnd, this.vskcqLTQ);
        this.pz7TsV = typedArrayRjljd6i.getDimensionPixelSize(VVpVRy.TabLayout_tabPaddingBottom, this.pz7TsV);
        if (IMpOqqn.dUI84(context2)) {
            this.dNE3s = g13xi.RFQ3AA8.textAppearanceTitleSmall;
        } else {
            this.dNE3s = g13xi.RFQ3AA8.textAppearanceButton;
        }
        int resourceId = typedArrayRjljd6i.getResourceId(i12, Bv3FS.TextAppearance_Design_Tab);
        this.i2VlO = resourceId;
        int[] iArr2 = phbrmr.JQAVH.TextAppearance;
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(resourceId, iArr2);
        try {
            int i13 = phbrmr.JQAVH.TextAppearance_android_textSize;
            this.lw3QOa = typedArrayObtainStyledAttributes.getDimensionPixelSize(i13, 0);
            int i14 = phbrmr.JQAVH.TextAppearance_android_textColor;
            this.ca3iT = qphrm.RFQ3AA8.eszJ2B0a(context2, typedArrayObtainStyledAttributes, i14);
            typedArrayObtainStyledAttributes.recycle();
            int i15 = VVpVRy.TabLayout_tabSelectedTextAppearance;
            if (typedArrayRjljd6i.hasValue(i15)) {
                this.zigsCJW = typedArrayRjljd6i.getResourceId(i15, resourceId);
            }
            int i16 = this.zigsCJW;
            if (i16 != -1) {
                TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(i16, iArr2);
                try {
                    this.qLTwSRg = typedArrayObtainStyledAttributes2.getDimensionPixelSize(i13, (int) this.lw3QOa);
                    ColorStateList colorStateListEszJ2B0a = qphrm.RFQ3AA8.eszJ2B0a(context2, typedArrayObtainStyledAttributes2, i14);
                    if (colorStateListEszJ2B0a != null) {
                        this.ca3iT = n84TFkA9(this.ca3iT.getDefaultColor(), colorStateListEszJ2B0a.getColorForState(new int[]{R.attr.state_selected}, colorStateListEszJ2B0a.getDefaultColor()));
                    }
                    typedArrayObtainStyledAttributes2.recycle();
                } catch (Throwable th2) {
                    typedArrayObtainStyledAttributes2.recycle();
                    throw th2;
                }
            }
            int i17 = VVpVRy.TabLayout_tabTextColor;
            if (typedArrayRjljd6i.hasValue(i17)) {
                this.ca3iT = qphrm.RFQ3AA8.eszJ2B0a(context2, typedArrayRjljd6i, i17);
            }
            int i18 = VVpVRy.TabLayout_tabSelectedTextColor;
            if (typedArrayRjljd6i.hasValue(i18)) {
                this.ca3iT = n84TFkA9(this.ca3iT.getDefaultColor(), typedArrayRjljd6i.getColor(i18, 0));
            }
            this.bBHqyf = qphrm.RFQ3AA8.eszJ2B0a(context2, typedArrayRjljd6i, VVpVRy.TabLayout_tabIconTint);
            this.ytgMq = ZKBAd.mTWLV(typedArrayRjljd6i.getInt(VVpVRy.TabLayout_tabIconTintMode, -1), null);
            this.xnFvJEz = qphrm.RFQ3AA8.eszJ2B0a(context2, typedArrayRjljd6i, VVpVRy.TabLayout_tabRippleColor);
            this.egwiL = typedArrayRjljd6i.getInt(VVpVRy.TabLayout_tabIndicatorAnimationDuration, 300);
            this.jjhZYMmG = rsd3jae.JQAVH.dUI84(context2, g13xi.RFQ3AA8.motionEasingEmphasizedInterpolator, dkax3h0.MY3jR.aXYSYCVY);
            this.aunfN = typedArrayRjljd6i.getDimensionPixelSize(VVpVRy.TabLayout_tabMinWidth, -1);
            this.lxTJQA = typedArrayRjljd6i.getDimensionPixelSize(VVpVRy.TabLayout_tabMaxWidth, -1);
            this.nhkrxQ = typedArrayRjljd6i.getResourceId(VVpVRy.TabLayout_tabBackground, 0);
            this.unpHX = typedArrayRjljd6i.getDimensionPixelSize(VVpVRy.TabLayout_tabContentStart, 0);
            this.tEbMphw = typedArrayRjljd6i.getInt(VVpVRy.TabLayout_tabMode, 1);
            this.jac3rpKK = typedArrayRjljd6i.getInt(VVpVRy.TabLayout_tabGravity, 0);
            this.vzUOf = typedArrayRjljd6i.getBoolean(VVpVRy.TabLayout_tabInlineLabel, false);
            this.mmRtg = typedArrayRjljd6i.getBoolean(VVpVRy.TabLayout_tabUnboundedRipple, false);
            typedArrayRjljd6i.recycle();
            Resources resources = getResources();
            this.kEFka3 = resources.getDimensionPixelSize(g13xi.N1vNRFSd.design_tab_text_size_2line);
            this.c7YX1WU9 = resources.getDimensionPixelSize(g13xi.N1vNRFSd.design_tab_scrollable_min_width);
            rJCQt16();
        } catch (Throwable th3) {
            typedArrayObtainStyledAttributes.recycle();
            throw th3;
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        uYRSwDm(view);
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        uYRSwDm(view);
    }

    public void setTabTextColors(int i10, int i11) {
        setTabTextColors(n84TFkA9(i10, i11));
    }

    public void setSelectedTabIndicator(int i10) {
        if (i10 != 0) {
            setSelectedTabIndicator(epklhjf.MY3jR.aXYSYCVY(getContext(), i10));
        } else {
            setSelectedTabIndicator((Drawable) null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class HicDZW implements LNd998w {
        public final ViewPager eszJ2B0a;

        public HicDZW(ViewPager viewPager) {
            this.eszJ2B0a = viewPager;
        }

        @Override // com.google.android.material.tabs.TabLayout.RFQ3AA8
        public void onTabSelected(W7Cnq5 w7Cnq5) {
            this.eszJ2B0a.setCurrentItem(w7Cnq5.dUI84());
        }

        @Override // com.google.android.material.tabs.TabLayout.RFQ3AA8
        public void onTabReselected(W7Cnq5 w7Cnq5) {
        }

        @Override // com.google.android.material.tabs.TabLayout.RFQ3AA8
        public void onTabUnselected(W7Cnq5 w7Cnq5) {
        }
    }
}
