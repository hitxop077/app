package com.google.android.material.appbar;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.B7egvu;
import androidx.core.view.HTDmd;
import androidx.core.view.RNKsLmd;
import com.google.android.material.internal.IMpOqqn;
import com.google.android.material.internal.XR9Xco;
import g13xi.Bv3FS;
import g13xi.VVpVRy;
import g13xi.W7Cnq5;
import p497q7.SFMiYa;
import phbrmr.HicDZW;
import rsd3jae.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class CollapsingToolbarLayout extends FrameLayout {
    public static final int tsE7SX = Bv3FS.Widget_Design_CollapsingToolbar;
    public int aunfN;
    public boolean bBHqyf;
    public int c7YX1WU9;
    public Drawable cOkM2;
    public final ui02i.MY3jR ca3iT;
    public int dNE3s;
    public int egwiL;
    public int fdmP9GD;
    public ViewGroup gmzPK;
    public final TimeInterpolator gzG2nSGx;
    public boolean hPPIn;
    public final Rect i2VlO;
    public HTDmd jac3rpKK;
    public long kEFka3;
    public boolean lw3QOa;
    public AppBarLayout.N1vNRFSd lxTJQA;
    public final TimeInterpolator nhkrxQ;
    public boolean njNibPNp;
    public int pz7TsV;
    public ValueAnimator qLTwSRg;
    public Drawable sRtu3PUY;
    public int tEbMphw;
    public int unpHX;
    public int vo5p9AUA;
    public int vskcqLTQ;
    public boolean vzUOf;
    public View xINpNt2d;
    public boolean xnFvJEz;
    public int ytgMq;
    public View zYD7SXW6;
    public final com.google.android.material.internal.AAnYcst zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public class AAnYcst implements ValueAnimator.AnimatorUpdateListener {
        public AAnYcst() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            CollapsingToolbarLayout.this.setScrimAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface LNd998w extends XR9Xco {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements RNKsLmd {
        public MY3jR() {
        }

        @Override // androidx.core.view.RNKsLmd
        public HTDmd onApplyWindowInsets(View view, HTDmd hTDmd) {
            return CollapsingToolbarLayout.this.yxejkub(hTDmd);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements AppBarLayout.N1vNRFSd {
        public RFQ3AA8() {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.AAnYcst
        public void onOffsetChanged(AppBarLayout appBarLayout, int i10) {
            CollapsingToolbarLayout collapsingToolbarLayout = CollapsingToolbarLayout.this;
            collapsingToolbarLayout.c7YX1WU9 = i10;
            HTDmd hTDmd = collapsingToolbarLayout.jac3rpKK;
            int iUTIfLNK0 = hTDmd != null ? hTDmd.uTIfLNK0() : 0;
            int childCount = CollapsingToolbarLayout.this.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = CollapsingToolbarLayout.this.getChildAt(i11);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                com.google.android.material.appbar.LNd998w lNd998wQLLw0g = CollapsingToolbarLayout.qLLw0g(childAt);
                int i12 = layoutParams.eszJ2B0a;
                if (i12 == 1) {
                    lNd998wQLLw0g.osx7Pl0E(znp7wap.MY3jR.eLbhX59K(-i10, 0, CollapsingToolbarLayout.this.rjljd6i(childAt)));
                } else if (i12 == 2) {
                    lNd998wQLLw0g.osx7Pl0E(Math.round((-i10) * layoutParams.aXYSYCVY));
                }
            }
            CollapsingToolbarLayout.this.n84TFkA9();
            CollapsingToolbarLayout collapsingToolbarLayout2 = CollapsingToolbarLayout.this;
            if (collapsingToolbarLayout2.sRtu3PUY != null && iUTIfLNK0 > 0) {
                B7egvu.zlPyDfl(collapsingToolbarLayout2);
            }
            int height = CollapsingToolbarLayout.this.getHeight();
            int iETQUrp = (height - B7egvu.eTQUrp(CollapsingToolbarLayout.this)) - iUTIfLNK0;
            float f10 = iETQUrp;
            CollapsingToolbarLayout.this.zigsCJW.sgCXktTD(Math.min(1.0f, (height - CollapsingToolbarLayout.this.getScrimVisibleHeightTrigger()) / f10));
            CollapsingToolbarLayout collapsingToolbarLayout3 = CollapsingToolbarLayout.this;
            collapsingToolbarLayout3.zigsCJW.ajI4U(collapsingToolbarLayout3.c7YX1WU9 + iETQUrp);
            CollapsingToolbarLayout.this.zigsCJW.u4hrVG5i(Math.abs(i10) / f10);
        }
    }

    public CollapsingToolbarLayout(Context context) {
        this(context, null);
    }

    private int getDefaultContentScrimColorForTitleCollapseFadeMode() {
        ColorStateList colorStateListDUI84 = rhrh7l5.MY3jR.dUI84(getContext(), g13xi.RFQ3AA8.colorSurfaceContainer);
        if (colorStateListDUI84 != null) {
            return colorStateListDUI84.getDefaultColor();
        }
        return this.ca3iT.zDWsfFRp(getResources().getDimension(g13xi.N1vNRFSd.design_appbar_elevation));
    }

    public static int oZ7qYn(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return view.getMeasuredHeight();
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return view.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public static com.google.android.material.appbar.LNd998w qLLw0g(View view) {
        int i10 = W7Cnq5.view_offset_helper;
        com.google.android.material.appbar.LNd998w lNd998w = (com.google.android.material.appbar.LNd998w) view.getTag(i10);
        if (lNd998w != null) {
            return lNd998w;
        }
        com.google.android.material.appbar.LNd998w lNd998w2 = new com.google.android.material.appbar.LNd998w(view);
        view.setTag(i10, lNd998w2);
        return lNd998w2;
    }

    public static boolean uTIfLNK0(View view) {
        return (view instanceof Toolbar) || (view instanceof android.widget.Toolbar);
    }

    public static CharSequence zPJpxWz(View view) {
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getHeaderTitle();
        }
        if (view instanceof android.widget.Toolbar) {
            return ((android.widget.Toolbar) view).getTitle();
        }
        return null;
    }

    public final TextUtils.TruncateAt aXYSYCVY(int i10) {
        if (i10 == 0) {
            return TextUtils.TruncateAt.START;
        }
        if (i10 != 1) {
            return i10 != 3 ? TextUtils.TruncateAt.END : TextUtils.TruncateAt.MARQUEE;
        }
        return TextUtils.TruncateAt.MIDDLE;
    }

    public final void bsO5Vo(int i10, int i11, int i12, int i13, boolean z10) {
        View view;
        if (!this.bBHqyf || (view = this.xINpNt2d) == null) {
            return;
        }
        boolean z11 = B7egvu.hOK23P5(view) && this.xINpNt2d.getVisibility() == 0;
        this.xnFvJEz = z11;
        if (z11 || z10) {
            boolean z12 = B7egvu.mK94T(this) == 1;
            mTWLV(z12);
            this.zigsCJW.yRhi0ouT(z12 ? this.pz7TsV : this.fdmP9GD, this.i2VlO.top + this.vskcqLTQ, (i12 - i10) - (z12 ? this.fdmP9GD : this.pz7TsV), (i13 - i11) - this.dNE3s);
            this.zigsCJW.oqgjooY(z10);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
    public FrameLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Drawable drawable;
        super.draw(canvas);
        zDWsfFRp();
        if (this.gmzPK == null && (drawable = this.cOkM2) != null && this.ytgMq > 0) {
            drawable.mutate().setAlpha(this.ytgMq);
            this.cOkM2.draw(canvas);
        }
        if (this.bBHqyf && this.xnFvJEz) {
            if (this.gmzPK == null || this.cOkM2 == null || this.ytgMq <= 0 || !q1ORKN() || this.zigsCJW.fk0tr() >= this.zigsCJW.z3luKc()) {
                this.zigsCJW.q1ORKN(canvas);
            } else {
                int iSave = canvas.save();
                canvas.clipRect(this.cOkM2.getBounds(), Region.Op.DIFFERENCE);
                this.zigsCJW.q1ORKN(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        if (this.sRtu3PUY == null || this.ytgMq <= 0) {
            return;
        }
        HTDmd hTDmd = this.jac3rpKK;
        int iUTIfLNK0 = hTDmd != null ? hTDmd.uTIfLNK0() : 0;
        if (iUTIfLNK0 > 0) {
            this.sRtu3PUY.setBounds(0, -this.c7YX1WU9, getWidth(), iUTIfLNK0 - this.c7YX1WU9);
            this.sRtu3PUY.mutate().setAlpha(this.ytgMq);
            this.sRtu3PUY.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j10) {
        boolean z10;
        if (this.cOkM2 == null || this.ytgMq <= 0 || !uYRSwDm(view)) {
            z10 = false;
        } else {
            rtsRj(this.cOkM2, view, getWidth(), getHeight());
            this.cOkM2.mutate().setAlpha(this.ytgMq);
            this.cOkM2.draw(canvas);
            z10 = true;
        }
        return super.drawChild(canvas, view, j10) || z10;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.sRtu3PUY;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.cOkM2;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        com.google.android.material.internal.AAnYcst aAnYcst = this.zigsCJW;
        if (aAnYcst != null) {
            state |= aAnYcst.pfHToxF(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    public final void eLbhX59K(AppBarLayout appBarLayout) {
        if (q1ORKN()) {
            appBarLayout.setLiftOnScroll(false);
        }
    }

    public final void eszJ2B0a(int i10) {
        zDWsfFRp();
        ValueAnimator valueAnimator = this.qLTwSRg;
        if (valueAnimator == null) {
            ValueAnimator valueAnimator2 = new ValueAnimator();
            this.qLTwSRg = valueAnimator2;
            valueAnimator2.setInterpolator(i10 > this.ytgMq ? this.nhkrxQ : this.gzG2nSGx);
            this.qLTwSRg.addUpdateListener(new AAnYcst());
        } else if (valueAnimator.isRunning()) {
            this.qLTwSRg.cancel();
        }
        this.qLTwSRg.setDuration(this.kEFka3);
        this.qLTwSRg.setIntValues(this.ytgMq, i10);
        this.qLTwSRg.start();
    }

    public int getCollapsedTitleGravity() {
        return this.zigsCJW.rJCQt16();
    }

    public float getCollapsedTitleTextSize() {
        return this.zigsCJW.n84TFkA9();
    }

    public Typeface getCollapsedTitleTypeface() {
        return this.zigsCJW.bsO5Vo();
    }

    public Drawable getContentScrim() {
        return this.cOkM2;
    }

    public int getExpandedTitleGravity() {
        return this.zigsCJW.nyeBEo();
    }

    public int getExpandedTitleMarginBottom() {
        return this.dNE3s;
    }

    public int getExpandedTitleMarginEnd() {
        return this.pz7TsV;
    }

    public int getExpandedTitleMarginStart() {
        return this.fdmP9GD;
    }

    public int getExpandedTitleMarginTop() {
        return this.vskcqLTQ;
    }

    public float getExpandedTitleTextSize() {
        return this.zigsCJW.jdF33N();
    }

    public Typeface getExpandedTitleTypeface() {
        return this.zigsCJW.gA0EO();
    }

    public int getHyphenationFrequency() {
        return this.zigsCJW.egsKh();
    }

    public int getLineCount() {
        return this.zigsCJW.ceTXybVl();
    }

    public float getLineSpacingAdd() {
        return this.zigsCJW.d3penA();
    }

    public float getLineSpacingMultiplier() {
        return this.zigsCJW.f4bPf();
    }

    public int getMaxLines() {
        return this.zigsCJW.myMyVU();
    }

    public int getScrimAlpha() {
        return this.ytgMq;
    }

    public long getScrimAnimationDuration() {
        return this.kEFka3;
    }

    public int getScrimVisibleHeightTrigger() {
        int i10 = this.aunfN;
        if (i10 >= 0) {
            return i10 + this.egwiL + this.tEbMphw;
        }
        HTDmd hTDmd = this.jac3rpKK;
        int iUTIfLNK0 = hTDmd != null ? hTDmd.uTIfLNK0() : 0;
        int iETQUrp = B7egvu.eTQUrp(this);
        return iETQUrp > 0 ? Math.min((iETQUrp * 2) + iUTIfLNK0, getHeight()) : getHeight() / 3;
    }

    public Drawable getStatusBarScrim() {
        return this.sRtu3PUY;
    }

    public CharSequence getTitle() {
        if (this.bBHqyf) {
            return this.zigsCJW.aNB31q();
        }
        return null;
    }

    public int getTitleCollapseMode() {
        return this.unpHX;
    }

    public TimeInterpolator getTitlePositionInterpolator() {
        return this.zigsCJW.ydGaB1bU();
    }

    public TextUtils.TruncateAt getTitleTextEllipsize() {
        return this.zigsCJW.m7KrVcu();
    }

    public final View ivfTYNl(View view) {
        for (ViewParent parent = view.getParent(); parent != this && parent != null; parent = parent.getParent()) {
            if (parent instanceof View) {
                view = parent;
            }
        }
        return view;
    }

    public final void jAM6dcNA(Drawable drawable, int i10, int i11) {
        rtsRj(drawable, this.gmzPK, i10, i11);
    }

    public final void mTWLV(boolean z10) {
        int titleMarginStart;
        int titleMarginBottom;
        int titleMarginEnd;
        int titleMarginTop;
        View view = this.zYD7SXW6;
        if (view == null) {
            view = this.gmzPK;
        }
        int iRjljd6i = rjljd6i(view);
        com.google.android.material.internal.LNd998w.eszJ2B0a(this, this.xINpNt2d, this.i2VlO);
        ViewGroup viewGroup = this.gmzPK;
        if (viewGroup instanceof Toolbar) {
            Toolbar toolbar = (Toolbar) viewGroup;
            titleMarginStart = toolbar.getTitleMarginStart();
            titleMarginEnd = toolbar.getTitleMarginEnd();
            titleMarginTop = toolbar.getTitleMarginTop();
            titleMarginBottom = toolbar.getTitleMarginBottom();
        } else if (viewGroup instanceof android.widget.Toolbar) {
            android.widget.Toolbar toolbar2 = (android.widget.Toolbar) viewGroup;
            titleMarginStart = toolbar2.getTitleMarginStart();
            titleMarginEnd = toolbar2.getTitleMarginEnd();
            titleMarginTop = toolbar2.getTitleMarginTop();
            titleMarginBottom = toolbar2.getTitleMarginBottom();
        } else {
            titleMarginStart = 0;
            titleMarginBottom = 0;
            titleMarginEnd = 0;
            titleMarginTop = 0;
        }
        com.google.android.material.internal.AAnYcst aAnYcst = this.zigsCJW;
        Rect rect = this.i2VlO;
        int i10 = rect.left + (z10 ? titleMarginEnd : titleMarginStart);
        int i11 = rect.top + iRjljd6i + titleMarginTop;
        int i12 = rect.right;
        if (!z10) {
            titleMarginStart = titleMarginEnd;
        }
        aAnYcst.pXVfQS(i10, i11, i12 - titleMarginStart, (rect.bottom + iRjljd6i) - titleMarginBottom);
    }

    public final void n84TFkA9() {
        if (this.cOkM2 == null && this.sRtu3PUY == null) {
            return;
        }
        setScrimsShown(getHeight() + this.c7YX1WU9 < getScrimVisibleHeightTrigger());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) parent;
            eLbhX59K(appBarLayout);
            B7egvu.u4hrVG5i(this, B7egvu.sMxPLer(appBarLayout));
            if (this.lxTJQA == null) {
                this.lxTJQA = new RFQ3AA8();
            }
            appBarLayout.zDWsfFRp(this.lxTJQA);
            B7egvu.e13FQ6(this);
        }
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.zigsCJW.kOOHmYh(configuration);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ViewParent parent = getParent();
        AppBarLayout.N1vNRFSd n1vNRFSd = this.lxTJQA;
        if (n1vNRFSd != null && (parent instanceof AppBarLayout)) {
            ((AppBarLayout) parent).bsO5Vo(n1vNRFSd);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        HTDmd hTDmd = this.jac3rpKK;
        if (hTDmd != null) {
            int iUTIfLNK0 = hTDmd.uTIfLNK0();
            int childCount = getChildCount();
            for (int i14 = 0; i14 < childCount; i14++) {
                View childAt = getChildAt(i14);
                if (!B7egvu.sMxPLer(childAt) && childAt.getTop() < iUTIfLNK0) {
                    B7egvu.akPTh9t(childAt, iUTIfLNK0);
                }
            }
        }
        int childCount2 = getChildCount();
        for (int i15 = 0; i15 < childCount2; i15++) {
            qLLw0g(getChildAt(i15)).zDWsfFRp();
        }
        bsO5Vo(i10, i11, i12, i13, false);
        sMxPLer();
        n84TFkA9();
        int childCount3 = getChildCount();
        for (int i16 = 0; i16 < childCount3; i16++) {
            qLLw0g(getChildAt(i16)).eszJ2B0a();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        CollapsingToolbarLayout collapsingToolbarLayout;
        zDWsfFRp();
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i11);
        HTDmd hTDmd = this.jac3rpKK;
        int iUTIfLNK0 = hTDmd != null ? hTDmd.uTIfLNK0() : 0;
        if ((mode == 0 || this.hPPIn) && iUTIfLNK0 > 0) {
            this.egwiL = iUTIfLNK0;
            super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + iUTIfLNK0, 1073741824));
        }
        if (!this.vzUOf || this.zigsCJW.myMyVU() <= 1) {
            collapsingToolbarLayout = this;
        } else {
            sMxPLer();
            collapsingToolbarLayout = this;
            collapsingToolbarLayout.bsO5Vo(0, 0, getMeasuredWidth(), getMeasuredHeight(), true);
            int iMK94T = collapsingToolbarLayout.zigsCJW.mK94T();
            if (iMK94T > 1) {
                collapsingToolbarLayout.tEbMphw = Math.round(collapsingToolbarLayout.zigsCJW.eTQUrp()) * (iMK94T - 1);
                super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + collapsingToolbarLayout.tEbMphw, 1073741824));
            }
        }
        ViewGroup viewGroup = collapsingToolbarLayout.gmzPK;
        if (viewGroup != null) {
            View view = collapsingToolbarLayout.zYD7SXW6;
            if (view == null || view == collapsingToolbarLayout) {
                setMinimumHeight(oZ7qYn(viewGroup));
            } else {
                setMinimumHeight(oZ7qYn(view));
            }
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        Drawable drawable = this.cOkM2;
        if (drawable != null) {
            jAM6dcNA(drawable, i10, i11);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    public final void oyaOvpOs() {
        View view;
        if (!this.bBHqyf && (view = this.xINpNt2d) != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.xINpNt2d);
            }
        }
        if (!this.bBHqyf || this.gmzPK == null) {
            return;
        }
        if (this.xINpNt2d == null) {
            this.xINpNt2d = new View(getContext());
        }
        if (this.xINpNt2d.getParent() == null) {
            this.gmzPK.addView(this.xINpNt2d, -1, -1);
        }
    }

    public final boolean q1ORKN() {
        return this.unpHX == 1;
    }

    public final void rJCQt16() {
        setContentDescription(getTitle());
    }

    public final int rjljd6i(View view) {
        return ((getHeight() - qLLw0g(view).aXYSYCVY()) - view.getHeight()) - ((FrameLayout.LayoutParams) ((LayoutParams) view.getLayoutParams())).bottomMargin;
    }

    public final void rtsRj(Drawable drawable, View view, int i10, int i11) {
        if (q1ORKN() && view != null && this.bBHqyf) {
            i11 = view.getBottom();
        }
        drawable.setBounds(0, 0, i10, i11);
    }

    public final void sMxPLer() {
        if (this.gmzPK != null && this.bBHqyf && TextUtils.isEmpty(this.zigsCJW.aNB31q())) {
            setTitle(zPJpxWz(this.gmzPK));
        }
    }

    public void setCollapsedTitleGravity(int i10) {
        this.zigsCJW.supclA(i10);
    }

    public void setCollapsedTitleTextAppearance(int i10) {
        this.zigsCJW.zlPyDfl(i10);
    }

    public void setCollapsedTitleTextColor(int i10) {
        setCollapsedTitleTextColor(ColorStateList.valueOf(i10));
    }

    public void setCollapsedTitleTextSize(float f10) {
        this.zigsCJW.cn2fu(f10);
    }

    public void setCollapsedTitleTypeface(Typeface typeface) {
        this.zigsCJW.qCP0O(typeface);
    }

    public void setContentScrim(Drawable drawable) {
        Drawable drawable2 = this.cOkM2;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.cOkM2 = drawableMutate;
            if (drawableMutate != null) {
                jAM6dcNA(drawableMutate, getWidth(), getHeight());
                this.cOkM2.setCallback(this);
                this.cOkM2.setAlpha(this.ytgMq);
            }
            B7egvu.zlPyDfl(this);
        }
    }

    public void setContentScrimColor(int i10) {
        setContentScrim(new ColorDrawable(i10));
    }

    public void setContentScrimResource(int i10) {
        setContentScrim(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), i10));
    }

    public void setExpandedTitleColor(int i10) {
        setExpandedTitleTextColor(ColorStateList.valueOf(i10));
    }

    public void setExpandedTitleGravity(int i10) {
        this.zigsCJW.asrpyB(i10);
    }

    public void setExpandedTitleMargin(int i10, int i11, int i12, int i13) {
        this.fdmP9GD = i10;
        this.vskcqLTQ = i11;
        this.pz7TsV = i12;
        this.dNE3s = i13;
        requestLayout();
    }

    public void setExpandedTitleMarginBottom(int i10) {
        this.dNE3s = i10;
        requestLayout();
    }

    public void setExpandedTitleMarginEnd(int i10) {
        this.pz7TsV = i10;
        requestLayout();
    }

    public void setExpandedTitleMarginStart(int i10) {
        this.fdmP9GD = i10;
        requestLayout();
    }

    public void setExpandedTitleMarginTop(int i10) {
        this.vskcqLTQ = i10;
        requestLayout();
    }

    public void setExpandedTitleTextAppearance(int i10) {
        this.zigsCJW.pGHyP(i10);
    }

    public void setExpandedTitleTextColor(ColorStateList colorStateList) {
        this.zigsCJW.ax4dV(colorStateList);
    }

    public void setExpandedTitleTextSize(float f10) {
        this.zigsCJW.k1RnCK1W(f10);
    }

    public void setExpandedTitleTypeface(Typeface typeface) {
        this.zigsCJW.pIeOLUO0(typeface);
    }

    public void setExtraMultilineHeightEnabled(boolean z10) {
        this.vzUOf = z10;
    }

    public void setForceApplySystemWindowInsetTop(boolean z10) {
        this.hPPIn = z10;
    }

    public void setHyphenationFrequency(int i10) {
        this.zigsCJW.pv6OM(i10);
    }

    public void setLineSpacingAdd(float f10) {
        this.zigsCJW.rE2D9ww(f10);
    }

    public void setLineSpacingMultiplier(float f10) {
        this.zigsCJW.oG3PNj(f10);
    }

    public void setMaxLines(int i10) {
        this.zigsCJW.gGesuy64(i10);
    }

    public void setRtlTextDirectionHeuristicsEnabled(boolean z10) {
        this.zigsCJW.r5PETn(z10);
    }

    public void setScrimAlpha(int i10) {
        ViewGroup viewGroup;
        if (i10 != this.ytgMq) {
            if (this.cOkM2 != null && (viewGroup = this.gmzPK) != null) {
                B7egvu.zlPyDfl(viewGroup);
            }
            this.ytgMq = i10;
            B7egvu.zlPyDfl(this);
        }
    }

    public void setScrimAnimationDuration(long j10) {
        this.kEFka3 = j10;
    }

    public void setScrimVisibleHeightTrigger(int i10) {
        if (this.aunfN != i10) {
            this.aunfN = i10;
            n84TFkA9();
        }
    }

    public void setScrimsShown(boolean z10) {
        setScrimsShown(z10, B7egvu.yiLiUsMh(this) && !isInEditMode());
    }

    public void setStaticLayoutBuilderConfigurer(LNd998w lNd998w) {
        this.zigsCJW.o2Yc6s8(lNd998w);
    }

    public void setStatusBarScrim(Drawable drawable) {
        Drawable drawable2 = this.sRtu3PUY;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.sRtu3PUY = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.sRtu3PUY.setState(getDrawableState());
                }
                kvnq9ju.MY3jR.uTIfLNK0(this.sRtu3PUY, B7egvu.mK94T(this));
                this.sRtu3PUY.setVisible(getVisibility() == 0, false);
                this.sRtu3PUY.setCallback(this);
                this.sRtu3PUY.setAlpha(this.ytgMq);
            }
            B7egvu.zlPyDfl(this);
        }
    }

    public void setStatusBarScrimColor(int i10) {
        setStatusBarScrim(new ColorDrawable(i10));
    }

    public void setStatusBarScrimResource(int i10) {
        setStatusBarScrim(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), i10));
    }

    public void setTitle(CharSequence charSequence) {
        this.zigsCJW.cSo0B(charSequence);
        rJCQt16();
    }

    public void setTitleCollapseMode(int i10) {
        this.unpHX = i10;
        boolean zQ1ORKN = q1ORKN();
        this.zigsCJW.aB0u11(zQ1ORKN);
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            eLbhX59K((AppBarLayout) parent);
        }
        if (zQ1ORKN && this.cOkM2 == null) {
            setContentScrimColor(getDefaultContentScrimColorForTitleCollapseFadeMode());
        }
    }

    public void setTitleEllipsize(TextUtils.TruncateAt truncateAt) {
        this.zigsCJW.oZuW0(truncateAt);
    }

    public void setTitleEnabled(boolean z10) {
        if (z10 != this.bBHqyf) {
            this.bBHqyf = z10;
            rJCQt16();
            oyaOvpOs();
            requestLayout();
        }
    }

    public void setTitlePositionInterpolator(TimeInterpolator timeInterpolator) {
        this.zigsCJW.jwHWK(timeInterpolator);
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z10 = i10 == 0;
        Drawable drawable = this.sRtu3PUY;
        if (drawable != null && drawable.isVisible() != z10) {
            this.sRtu3PUY.setVisible(z10, false);
        }
        Drawable drawable2 = this.cOkM2;
        if (drawable2 == null || drawable2.isVisible() == z10) {
            return;
        }
        this.cOkM2.setVisible(z10, false);
    }

    public final boolean uYRSwDm(View view) {
        View view2 = this.zYD7SXW6;
        if (view2 == null || view2 == this) {
            return view == this.gmzPK;
        }
        return view == view2;
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.cOkM2 || drawable == this.sRtu3PUY;
    }

    public HTDmd yxejkub(HTDmd hTDmd) {
        HTDmd hTDmd2 = B7egvu.sMxPLer(this) ? hTDmd : null;
        if (!wodoxfe.LNd998w.eszJ2B0a(this.jac3rpKK, hTDmd2)) {
            this.jac3rpKK = hTDmd2;
            requestLayout();
        }
        return hTDmd.eLbhX59K();
    }

    public final void zDWsfFRp() {
        if (this.njNibPNp) {
            ViewGroup viewGroup = null;
            this.gmzPK = null;
            this.zYD7SXW6 = null;
            int i10 = this.vo5p9AUA;
            if (i10 != -1) {
                ViewGroup viewGroup2 = (ViewGroup) findViewById(i10);
                this.gmzPK = viewGroup2;
                if (viewGroup2 != null) {
                    this.zYD7SXW6 = ivfTYNl(viewGroup2);
                }
            }
            if (this.gmzPK == null) {
                int childCount = getChildCount();
                for (int i11 = 0; i11 < childCount; i11++) {
                    View childAt = getChildAt(i11);
                    if (uTIfLNK0(childAt)) {
                        viewGroup = (ViewGroup) childAt;
                        break;
                    }
                }
                this.gmzPK = viewGroup;
            }
            oyaOvpOs();
            this.njNibPNp = false;
        }
    }

    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, g13xi.RFQ3AA8.collapsingToolbarLayoutStyle);
    }

    public void setCollapsedTitleTextColor(ColorStateList colorStateList) {
        this.zigsCJW.gbFHS2(colorStateList);
    }

    public void setScrimsShown(boolean z10, boolean z11) {
        if (this.lw3QOa != z10) {
            if (z11) {
                eszJ2B0a(z10 ? 255 : 0);
            } else {
                setScrimAlpha(z10 ? 255 : 0);
            }
            this.lw3QOa = z10;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CollapsingToolbarLayout(Context context, AttributeSet attributeSet, int i10) {
        int i11 = tsE7SX;
        super(v8wlk89.MY3jR.eLbhX59K(context, attributeSet, i10, i11), attributeSet, i10);
        this.njNibPNp = true;
        this.i2VlO = new Rect();
        this.aunfN = -1;
        this.egwiL = 0;
        this.tEbMphw = 0;
        Context context2 = getContext();
        com.google.android.material.internal.AAnYcst aAnYcst = new com.google.android.material.internal.AAnYcst(this);
        this.zigsCJW = aAnYcst;
        aAnYcst.bJd1xA(dkax3h0.MY3jR.ivfTYNl);
        aAnYcst.r5PETn(false);
        this.ca3iT = new ui02i.MY3jR(context2);
        TypedArray typedArrayRjljd6i = IMpOqqn.rjljd6i(context2, attributeSet, VVpVRy.CollapsingToolbarLayout, i10, i11, new int[0]);
        aAnYcst.asrpyB(typedArrayRjljd6i.getInt(VVpVRy.CollapsingToolbarLayout_expandedTitleGravity, 8388691));
        aAnYcst.supclA(typedArrayRjljd6i.getInt(VVpVRy.CollapsingToolbarLayout_collapsedTitleGravity, 8388627));
        int dimensionPixelSize = typedArrayRjljd6i.getDimensionPixelSize(VVpVRy.CollapsingToolbarLayout_expandedTitleMargin, 0);
        this.dNE3s = dimensionPixelSize;
        this.pz7TsV = dimensionPixelSize;
        this.vskcqLTQ = dimensionPixelSize;
        this.fdmP9GD = dimensionPixelSize;
        int i12 = VVpVRy.CollapsingToolbarLayout_expandedTitleMarginStart;
        if (typedArrayRjljd6i.hasValue(i12)) {
            this.fdmP9GD = typedArrayRjljd6i.getDimensionPixelSize(i12, 0);
        }
        int i13 = VVpVRy.CollapsingToolbarLayout_expandedTitleMarginEnd;
        if (typedArrayRjljd6i.hasValue(i13)) {
            this.pz7TsV = typedArrayRjljd6i.getDimensionPixelSize(i13, 0);
        }
        int i14 = VVpVRy.CollapsingToolbarLayout_expandedTitleMarginTop;
        if (typedArrayRjljd6i.hasValue(i14)) {
            this.vskcqLTQ = typedArrayRjljd6i.getDimensionPixelSize(i14, 0);
        }
        int i15 = VVpVRy.CollapsingToolbarLayout_expandedTitleMarginBottom;
        if (typedArrayRjljd6i.hasValue(i15)) {
            this.dNE3s = typedArrayRjljd6i.getDimensionPixelSize(i15, 0);
        }
        this.bBHqyf = typedArrayRjljd6i.getBoolean(VVpVRy.CollapsingToolbarLayout_titleEnabled, true);
        setTitle(typedArrayRjljd6i.getText(VVpVRy.CollapsingToolbarLayout_title));
        aAnYcst.pGHyP(Bv3FS.TextAppearance_Design_CollapsingToolbar_Expanded);
        aAnYcst.zlPyDfl(HicDZW.TextAppearance_AppCompat_Widget_ActionBar_Title);
        int i16 = VVpVRy.CollapsingToolbarLayout_expandedTitleTextAppearance;
        if (typedArrayRjljd6i.hasValue(i16)) {
            aAnYcst.pGHyP(typedArrayRjljd6i.getResourceId(i16, 0));
        }
        int i17 = VVpVRy.CollapsingToolbarLayout_collapsedTitleTextAppearance;
        if (typedArrayRjljd6i.hasValue(i17)) {
            aAnYcst.zlPyDfl(typedArrayRjljd6i.getResourceId(i17, 0));
        }
        int i18 = VVpVRy.CollapsingToolbarLayout_titleTextEllipsize;
        if (typedArrayRjljd6i.hasValue(i18)) {
            setTitleEllipsize(aXYSYCVY(typedArrayRjljd6i.getInt(i18, -1)));
        }
        int i19 = VVpVRy.CollapsingToolbarLayout_expandedTitleTextColor;
        if (typedArrayRjljd6i.hasValue(i19)) {
            aAnYcst.ax4dV(qphrm.RFQ3AA8.eszJ2B0a(context2, typedArrayRjljd6i, i19));
        }
        int i20 = VVpVRy.CollapsingToolbarLayout_collapsedTitleTextColor;
        if (typedArrayRjljd6i.hasValue(i20)) {
            aAnYcst.gbFHS2(qphrm.RFQ3AA8.eszJ2B0a(context2, typedArrayRjljd6i, i20));
        }
        this.aunfN = typedArrayRjljd6i.getDimensionPixelSize(VVpVRy.CollapsingToolbarLayout_scrimVisibleHeightTrigger, -1);
        int i21 = VVpVRy.CollapsingToolbarLayout_maxLines;
        if (typedArrayRjljd6i.hasValue(i21)) {
            aAnYcst.gGesuy64(typedArrayRjljd6i.getInt(i21, 1));
        }
        int i22 = VVpVRy.CollapsingToolbarLayout_titlePositionInterpolator;
        if (typedArrayRjljd6i.hasValue(i22)) {
            aAnYcst.jwHWK(AnimationUtils.loadInterpolator(context2, typedArrayRjljd6i.getResourceId(i22, 0)));
        }
        this.kEFka3 = typedArrayRjljd6i.getInt(VVpVRy.CollapsingToolbarLayout_scrimAnimationDuration, SFMiYa.REQUEST_CODE_SEND_FEEDBACK);
        int i23 = g13xi.RFQ3AA8.motionEasingStandardInterpolator;
        this.nhkrxQ = JQAVH.dUI84(context2, i23, dkax3h0.MY3jR.eLbhX59K);
        this.gzG2nSGx = JQAVH.dUI84(context2, i23, dkax3h0.MY3jR.zDWsfFRp);
        setContentScrim(typedArrayRjljd6i.getDrawable(VVpVRy.CollapsingToolbarLayout_contentScrim));
        setStatusBarScrim(typedArrayRjljd6i.getDrawable(VVpVRy.CollapsingToolbarLayout_statusBarScrim));
        setTitleCollapseMode(typedArrayRjljd6i.getInt(VVpVRy.CollapsingToolbarLayout_titleCollapseMode, 0));
        this.vo5p9AUA = typedArrayRjljd6i.getResourceId(VVpVRy.CollapsingToolbarLayout_toolbarId, -1);
        this.hPPIn = typedArrayRjljd6i.getBoolean(VVpVRy.CollapsingToolbarLayout_forceApplySystemWindowInsetTop, false);
        this.vzUOf = typedArrayRjljd6i.getBoolean(VVpVRy.CollapsingToolbarLayout_extraMultilineHeightEnabled, false);
        typedArrayRjljd6i.recycle();
        setWillNotDraw(false);
        B7egvu.oG3PNj(this, new MY3jR());
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LayoutParams extends FrameLayout.LayoutParams {
        public float aXYSYCVY;
        public int eszJ2B0a;

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.eszJ2B0a = 0;
            this.aXYSYCVY = 0.5f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, VVpVRy.CollapsingToolbarLayout_Layout);
            this.eszJ2B0a = typedArrayObtainStyledAttributes.getInt(VVpVRy.CollapsingToolbarLayout_Layout_layout_collapseMode, 0);
            eLbhX59K(typedArrayObtainStyledAttributes.getFloat(VVpVRy.CollapsingToolbarLayout_Layout_layout_collapseParallaxMultiplier, 0.5f));
            typedArrayObtainStyledAttributes.recycle();
        }

        public float aXYSYCVY() {
            return this.aXYSYCVY;
        }

        public void eLbhX59K(float f10) {
            this.aXYSYCVY = f10;
        }

        public int eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public LayoutParams(int i10, int i11) {
            super(i10, i11);
            this.eszJ2B0a = 0;
            this.aXYSYCVY = 0.5f;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.eszJ2B0a = 0;
            this.aXYSYCVY = 0.5f;
        }
    }
}
