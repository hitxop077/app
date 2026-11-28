package net.one97.paytm.recharge.common.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.ViewGroupUtils;
import androidx.core.view.B7egvu;
import androidx.core.view.HTDmd;
import androidx.core.view.RNKsLmd;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import net.one97.paytm.recharge.NUIvmoc;
import net.one97.paytm.recharge.O5Z56VT6;
import net.one97.paytm.recharge.VVpVRy;
import net.one97.paytm.recharge.common.utils.DrXCNOo9;
import net.one97.paytm.recharge.common.utils.Q5YIo;
import p497q7.SFMiYa;
import phbrmr.HicDZW;
import wodoxfe.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class SubtitleCollapsingToolbarLayout extends FrameLayout {
    public HTDmd aunfN;
    public boolean bBHqyf;
    public Drawable cOkM2;
    public boolean ca3iT;
    public int dNE3s;
    public int fdmP9GD;
    public Toolbar gmzPK;
    public int gzG2nSGx;
    public final Rect i2VlO;
    public int kEFka3;
    public ValueAnimator lw3QOa;
    public AppBarLayout.N1vNRFSd nhkrxQ;
    public boolean njNibPNp;
    public int pz7TsV;
    public long qLTwSRg;
    public int sRtu3PUY;
    public int vo5p9AUA;
    public int vskcqLTQ;
    public View xINpNt2d;
    public Drawable xnFvJEz;
    public boolean ytgMq;
    public View zYD7SXW6;
    public final DrXCNOo9 zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements ValueAnimator.AnimatorUpdateListener {
        public AAnYcst() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            SubtitleCollapsingToolbarLayout.this.setScrimAlpha(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LayoutParams extends CollapsingToolbarLayout.LayoutParams {
        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public LayoutParams(int i10, int i11) {
            super(i10, i11);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements RNKsLmd {
        public MY3jR() {
        }

        @Override // androidx.core.view.RNKsLmd
        public HTDmd onApplyWindowInsets(View view, HTDmd hTDmd) {
            return SubtitleCollapsingToolbarLayout.this.zPJpxWz(hTDmd);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements AppBarLayout.N1vNRFSd {
        public RFQ3AA8() {
        }

        @Override // com.google.android.material.appbar.AppBarLayout.AAnYcst
        public void onOffsetChanged(AppBarLayout appBarLayout, int i10) {
            SubtitleCollapsingToolbarLayout subtitleCollapsingToolbarLayout = SubtitleCollapsingToolbarLayout.this;
            subtitleCollapsingToolbarLayout.gzG2nSGx = i10;
            HTDmd hTDmd = subtitleCollapsingToolbarLayout.aunfN;
            int iUTIfLNK0 = hTDmd != null ? hTDmd.uTIfLNK0() : 0;
            int childCount = SubtitleCollapsingToolbarLayout.this.getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = SubtitleCollapsingToolbarLayout.this.getChildAt(i11);
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                Q5YIo q5YIoOZ7qYn = SubtitleCollapsingToolbarLayout.oZ7qYn(childAt);
                int iEszJ2B0a = layoutParams.eszJ2B0a();
                if (iEszJ2B0a == 1) {
                    q5YIoOZ7qYn.eLbhX59K(znp7wap.MY3jR.eLbhX59K(-i10, 0, SubtitleCollapsingToolbarLayout.this.dUI84(childAt)));
                } else if (iEszJ2B0a == 2) {
                    q5YIoOZ7qYn.eLbhX59K(Math.round((-i10) * layoutParams.aXYSYCVY()));
                }
            }
            SubtitleCollapsingToolbarLayout.this.uTIfLNK0();
            SubtitleCollapsingToolbarLayout subtitleCollapsingToolbarLayout2 = SubtitleCollapsingToolbarLayout.this;
            if (subtitleCollapsingToolbarLayout2.cOkM2 != null && iUTIfLNK0 > 0) {
                B7egvu.zlPyDfl(subtitleCollapsingToolbarLayout2);
            }
            SubtitleCollapsingToolbarLayout.this.zigsCJW.gOqrBax(Math.abs(i10) / ((SubtitleCollapsingToolbarLayout.this.getHeight() - B7egvu.eTQUrp(SubtitleCollapsingToolbarLayout.this)) - iUTIfLNK0));
        }
    }

    public SubtitleCollapsingToolbarLayout(Context context) {
        this(context, null);
    }

    public static Q5YIo oZ7qYn(View view) {
        int i10 = VVpVRy.view_offset_helper;
        Q5YIo q5YIo = (Q5YIo) view.getTag(i10);
        if (q5YIo != null) {
            return q5YIo;
        }
        Q5YIo q5YIo2 = new Q5YIo(view);
        view.setTag(i10, q5YIo2);
        return q5YIo2;
    }

    public static int osx7Pl0E(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return view.getHeight();
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return view.getHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final void aXYSYCVY() {
        if (this.njNibPNp) {
            Toolbar toolbar = null;
            this.gmzPK = null;
            this.zYD7SXW6 = null;
            int i10 = this.vo5p9AUA;
            if (i10 != -1) {
                Toolbar toolbar2 = (Toolbar) findViewById(i10);
                this.gmzPK = toolbar2;
                if (toolbar2 != null) {
                    this.zYD7SXW6 = eLbhX59K(toolbar2);
                }
            }
            if (this.gmzPK == null) {
                int childCount = getChildCount();
                for (int i11 = 0; i11 < childCount; i11++) {
                    View childAt = getChildAt(i11);
                    if (childAt instanceof Toolbar) {
                        toolbar = (Toolbar) childAt;
                        break;
                    }
                }
                this.gmzPK = toolbar;
            }
            q1ORKN();
            this.njNibPNp = false;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    public final int dUI84(View view) {
        return ((getHeight() - oZ7qYn(view).eszJ2B0a()) - view.getHeight()) - ((FrameLayout.LayoutParams) ((LayoutParams) view.getLayoutParams())).bottomMargin;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Drawable drawable;
        super.draw(canvas);
        aXYSYCVY();
        if (this.gmzPK == null && (drawable = this.xnFvJEz) != null && this.sRtu3PUY > 0) {
            drawable.mutate().setAlpha(this.sRtu3PUY);
            this.xnFvJEz.draw(canvas);
        }
        if (this.ca3iT && this.bBHqyf) {
            this.zigsCJW.rjljd6i(canvas);
        }
        if (this.cOkM2 == null || this.sRtu3PUY <= 0) {
            return;
        }
        HTDmd hTDmd = this.aunfN;
        int iUTIfLNK0 = hTDmd != null ? hTDmd.uTIfLNK0() : 0;
        if (iUTIfLNK0 > 0) {
            this.cOkM2.setBounds(0, -this.gzG2nSGx, getWidth(), iUTIfLNK0 - this.gzG2nSGx);
            this.cOkM2.mutate().setAlpha(this.sRtu3PUY);
            this.cOkM2.draw(canvas);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j10) {
        boolean z10;
        if (this.xnFvJEz == null || this.sRtu3PUY <= 0 || !rjljd6i(view)) {
            z10 = false;
        } else {
            this.xnFvJEz.mutate().setAlpha(this.sRtu3PUY);
            this.xnFvJEz.draw(canvas);
            z10 = true;
        }
        return super.drawChild(canvas, view, j10) || z10;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.cOkM2;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.xnFvJEz;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        DrXCNOo9 drXCNOo9 = this.zigsCJW;
        if (drXCNOo9 != null) {
            state |= drXCNOo9.kOOHmYh(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    public final View eLbhX59K(View view) {
        for (ViewParent parent = view.getParent(); parent != this && parent != null; parent = parent.getParent()) {
            if (parent instanceof View) {
                view = parent;
            }
        }
        return view;
    }

    public final void eszJ2B0a(int i10) {
        aXYSYCVY();
        ValueAnimator valueAnimator = this.lw3QOa;
        if (valueAnimator == null) {
            ValueAnimator valueAnimator2 = new ValueAnimator();
            this.lw3QOa = valueAnimator2;
            valueAnimator2.setDuration(this.qLTwSRg);
            this.lw3QOa.setInterpolator(i10 > this.sRtu3PUY ? net.one97.paytm.recharge.common.utils.AAnYcst.aXYSYCVY : net.one97.paytm.recharge.common.utils.AAnYcst.eLbhX59K);
            this.lw3QOa.addUpdateListener(new AAnYcst());
        } else if (valueAnimator.isRunning()) {
            this.lw3QOa.cancel();
        }
        this.lw3QOa.setIntValues(this.sRtu3PUY, i10);
        this.lw3QOa.start();
    }

    public Typeface getCollapsedSubtitleTypeface() {
        return this.zigsCJW.q1ORKN();
    }

    public int getCollapsedTitleGravity() {
        return this.zigsCJW.uTIfLNK0();
    }

    public Typeface getCollapsedTitleTypeface() {
        return this.zigsCJW.uYRSwDm();
    }

    public Drawable getContentScrim() {
        return this.xnFvJEz;
    }

    public Typeface getExpandedSubtitleTypeface() {
        return this.zigsCJW.rtsRj();
    }

    public int getExpandedTitleGravity() {
        return this.zigsCJW.oyaOvpOs();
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

    public Typeface getExpandedTitleTypeface() {
        return this.zigsCJW.n84TFkA9();
    }

    public int getScrimAlpha() {
        return this.sRtu3PUY;
    }

    public long getScrimAnimationDuration() {
        return this.qLTwSRg;
    }

    public int getScrimVisibleHeightTrigger() {
        int i10 = this.kEFka3;
        if (i10 >= 0) {
            return i10;
        }
        HTDmd hTDmd = this.aunfN;
        int iUTIfLNK0 = hTDmd != null ? hTDmd.uTIfLNK0() : 0;
        int iETQUrp = B7egvu.eTQUrp(this);
        return iETQUrp > 0 ? Math.min((iETQUrp * 2) + iUTIfLNK0, getHeight()) : getHeight() / 3;
    }

    public Drawable getStatusBarScrim() {
        return this.cOkM2;
    }

    public CharSequence getSubtitle() {
        if (this.ca3iT) {
            return this.zigsCJW.bsO5Vo();
        }
        return null;
    }

    public CharSequence getTitle() {
        if (this.ca3iT) {
            return this.zigsCJW.sMxPLer();
        }
        return null;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
    public FrameLayout.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Object parent = getParent();
        if (parent instanceof AppBarLayout) {
            View view = (View) parent;
            setFitsSystemWindows(B7egvu.sMxPLer(view));
            setFitsSystemWindows(B7egvu.sMxPLer(view));
            if (this.nhkrxQ == null) {
                this.nhkrxQ = new RFQ3AA8();
            }
            ((AppBarLayout) parent).zDWsfFRp(this.nhkrxQ);
            B7egvu.e13FQ6(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        ViewParent parent = getParent();
        AppBarLayout.N1vNRFSd n1vNRFSd = this.nhkrxQ;
        if (n1vNRFSd != null && (parent instanceof AppBarLayout)) {
            ((AppBarLayout) parent).bsO5Vo(n1vNRFSd);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        View view;
        super.onLayout(z10, i10, i11, i12, i13);
        HTDmd hTDmd = this.aunfN;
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
        if (this.ca3iT && (view = this.xINpNt2d) != null) {
            boolean z11 = B7egvu.hOK23P5(view) && this.xINpNt2d.getVisibility() == 0;
            this.bBHqyf = z11;
            if (z11) {
                boolean z12 = B7egvu.mK94T(this) == 1;
                View view2 = this.zYD7SXW6;
                if (view2 == null) {
                    view2 = this.gmzPK;
                }
                int iDUI84 = dUI84(view2);
                ViewGroupUtils.getDescendantRect(this, this.xINpNt2d, this.i2VlO);
                this.zigsCJW.fk0tr(this.i2VlO.left + (z12 ? this.gmzPK.getTitleMarginEnd() : this.gmzPK.getTitleMarginStart()), this.i2VlO.top + iDUI84 + this.gmzPK.getTitleMarginTop(), this.i2VlO.right + (z12 ? this.gmzPK.getTitleMarginStart() : this.gmzPK.getTitleMarginEnd()), (this.i2VlO.bottom + iDUI84) - this.gmzPK.getTitleMarginBottom());
                this.zigsCJW.ydGaB1bU(z12 ? this.pz7TsV : this.fdmP9GD, this.i2VlO.top + this.vskcqLTQ, (i12 - i10) - (z12 ? this.fdmP9GD : this.pz7TsV), (i13 - i11) - this.dNE3s);
                this.zigsCJW.jdF33N();
            }
        }
        int childCount2 = getChildCount();
        for (int i15 = 0; i15 < childCount2; i15++) {
            oZ7qYn(getChildAt(i15)).aXYSYCVY();
        }
        if (this.gmzPK != null) {
            if (this.ca3iT && TextUtils.isEmpty(this.zigsCJW.sMxPLer())) {
                setTitle(this.gmzPK.getHeaderTitle());
            }
            View view3 = this.zYD7SXW6;
            if (view3 == null || view3 == this) {
                setMinimumHeight(osx7Pl0E(this.gmzPK));
            } else {
                setMinimumHeight(osx7Pl0E(view3));
            }
        }
        uTIfLNK0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        aXYSYCVY();
        super.onMeasure(i10, i11);
        int mode = View.MeasureSpec.getMode(i11);
        HTDmd hTDmd = this.aunfN;
        int iUTIfLNK0 = hTDmd != null ? hTDmd.uTIfLNK0() : 0;
        if (mode != 0 || iUTIfLNK0 <= 0) {
            return;
        }
        super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + iUTIfLNK0, 1073741824));
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        Drawable drawable = this.xnFvJEz;
        if (drawable != null) {
            drawable.setBounds(0, 0, i10, i11);
        }
    }

    public final void q1ORKN() {
        View view;
        if (!this.ca3iT && (view = this.xINpNt2d) != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.xINpNt2d);
            }
        }
        if (!this.ca3iT || this.gmzPK == null) {
            return;
        }
        if (this.xINpNt2d == null) {
            this.xINpNt2d = new View(getContext());
        }
        if (this.xINpNt2d.getParent() == null) {
            this.gmzPK.addView(this.xINpNt2d, -1, -1);
        }
    }

    public final void qLLw0g() {
        setContentDescription(getTitle());
    }

    public final boolean rjljd6i(View view) {
        View view2 = this.zYD7SXW6;
        if (view2 == null || view2 == this) {
            return view == this.gmzPK;
        }
        return view == view2;
    }

    public void setCollapsedSubtitleTextAppearance(int i10) {
        this.zigsCJW.z3luKc(i10);
    }

    public void setCollapsedSubtitleTextColor(int i10) {
        setCollapsedSubtitleTextColor(ColorStateList.valueOf(i10));
    }

    public void setCollapsedSubtitleTypeface(Typeface typeface) {
        this.zigsCJW.ceTXybVl(typeface);
    }

    public void setCollapsedTitleGravity(int i10) {
        this.zigsCJW.d3penA(i10);
    }

    public void setCollapsedTitleTextAppearance(int i10) {
        this.zigsCJW.f4bPf(i10);
    }

    public void setCollapsedTitleTextColor(int i10) {
        setCollapsedTitleTextColor(ColorStateList.valueOf(i10));
    }

    public void setCollapsedTitleTypeface(Typeface typeface) {
        this.zigsCJW.sgXstV(typeface);
    }

    public void setContentScrim(Drawable drawable) {
        Drawable drawable2 = this.xnFvJEz;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.xnFvJEz = drawableMutate;
            if (drawableMutate != null) {
                drawableMutate.setBounds(0, 0, getWidth(), getHeight());
                this.xnFvJEz.setCallback(this);
                this.xnFvJEz.setAlpha(this.sRtu3PUY);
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

    public void setExpandedSubtitleTextAppearance(int i10) {
        this.zigsCJW.aNB31q(i10);
    }

    public void setExpandedSubtitleTextColor(int i10) {
        setExpandedSubtitleTextColor(ColorStateList.valueOf(i10));
    }

    public void setExpandedSubtitleTypeface(Typeface typeface) {
        this.zigsCJW.sVizei(typeface);
    }

    public void setExpandedTitleGravity(int i10) {
        this.zigsCJW.m7KrVcu(i10);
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
        this.zigsCJW.rrOpSI(i10);
    }

    public void setExpandedTitleTextColor(int i10) {
        setExpandedTitleTextColor(ColorStateList.valueOf(i10));
    }

    public void setExpandedTitleTypeface(Typeface typeface) {
        this.zigsCJW.yiLiUsMh(typeface);
    }

    public void setScrimAlpha(int i10) {
        Toolbar toolbar;
        if (i10 != this.sRtu3PUY) {
            if (this.xnFvJEz != null && (toolbar = this.gmzPK) != null) {
                B7egvu.zlPyDfl(toolbar);
            }
            this.sRtu3PUY = i10;
            B7egvu.zlPyDfl(this);
        }
    }

    public void setScrimAnimationDuration(long j10) {
        this.qLTwSRg = j10;
    }

    public void setScrimVisibleHeightTrigger(int i10) {
        if (this.kEFka3 != i10) {
            this.kEFka3 = i10;
            uTIfLNK0();
        }
    }

    public void setScrimsShown(boolean z10) {
        setScrimsShown(z10, B7egvu.yiLiUsMh(this) && !isInEditMode());
    }

    public void setStatusBarScrim(Drawable drawable) {
        Drawable drawable2 = this.cOkM2;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.cOkM2 = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.cOkM2.setState(getDrawableState());
                }
                kvnq9ju.MY3jR.uTIfLNK0(this.cOkM2, B7egvu.mK94T(this));
                this.cOkM2.setVisible(getVisibility() == 0, false);
                this.cOkM2.setCallback(this);
                this.cOkM2.setAlpha(this.sRtu3PUY);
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

    public void setSubtitle(CharSequence charSequence) {
        this.zigsCJW.wZvYQ(charSequence);
        qLLw0g();
    }

    public void setTitle(CharSequence charSequence) {
        this.zigsCJW.oqgjooY(charSequence);
        qLLw0g();
    }

    public void setTitleEnabled(boolean z10) {
        if (z10 != this.ca3iT) {
            this.ca3iT = z10;
            qLLw0g();
            q1ORKN();
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        boolean z10 = i10 == 0;
        Drawable drawable = this.cOkM2;
        if (drawable != null && drawable.isVisible() != z10) {
            this.cOkM2.setVisible(z10, false);
        }
        Drawable drawable2 = this.xnFvJEz;
        if (drawable2 == null || drawable2.isVisible() == z10) {
            return;
        }
        this.xnFvJEz.setVisible(z10, false);
    }

    public final void uTIfLNK0() {
        if (this.xnFvJEz == null && this.cOkM2 == null) {
            return;
        }
        setScrimsShown(getHeight() + this.gzG2nSGx < getScrimVisibleHeightTrigger());
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.xnFvJEz || drawable == this.cOkM2;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    public HTDmd zPJpxWz(HTDmd hTDmd) {
        HTDmd hTDmd2 = B7egvu.sMxPLer(this) ? hTDmd : null;
        if (!LNd998w.eszJ2B0a(this.aunfN, hTDmd2)) {
            this.aunfN = hTDmd2;
            requestLayout();
        }
        return hTDmd.eLbhX59K();
    }

    public SubtitleCollapsingToolbarLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setCollapsedSubtitleTextColor(ColorStateList colorStateList) {
        this.zigsCJW.egsKh(colorStateList);
    }

    public void setCollapsedTitleTextColor(ColorStateList colorStateList) {
        this.zigsCJW.myMyVU(colorStateList);
    }

    public void setExpandedSubtitleTextColor(ColorStateList colorStateList) {
        this.zigsCJW.fIz14cTt(colorStateList);
    }

    public void setExpandedTitleTextColor(ColorStateList colorStateList) {
        this.zigsCJW.hOK23P5(colorStateList);
    }

    public void setScrimsShown(boolean z10, boolean z11) {
        if (this.ytgMq != z10) {
            if (z11) {
                eszJ2B0a(z10 ? 255 : 0);
            } else {
                setScrimAlpha(z10 ? 255 : 0);
            }
            this.ytgMq = z10;
        }
    }

    public SubtitleCollapsingToolbarLayout(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.njNibPNp = true;
        this.i2VlO = new Rect();
        this.kEFka3 = -1;
        DrXCNOo9 drXCNOo9 = new DrXCNOo9(this);
        this.zigsCJW = drXCNOo9;
        drXCNOo9.akPTh9t(net.one97.paytm.recharge.common.utils.AAnYcst.zDWsfFRp);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, O5Z56VT6.SubtitleCollapsingToolbarLayout, i10, NUIvmoc.Widget_Design_SubtitleCollapsingToolbar);
        drXCNOo9.m7KrVcu(typedArrayObtainStyledAttributes.getInt(O5Z56VT6.SubtitleCollapsingToolbarLayout_expandedTitleGravity, 8388691));
        drXCNOo9.d3penA(typedArrayObtainStyledAttributes.getInt(O5Z56VT6.SubtitleCollapsingToolbarLayout_collapsedTitleGravity, 8388627));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(O5Z56VT6.SubtitleCollapsingToolbarLayout_expandedTitleMargin, 0);
        this.dNE3s = dimensionPixelSize;
        this.pz7TsV = dimensionPixelSize;
        this.vskcqLTQ = dimensionPixelSize;
        this.fdmP9GD = dimensionPixelSize;
        int i11 = O5Z56VT6.SubtitleCollapsingToolbarLayout_expandedTitleMarginStart;
        if (typedArrayObtainStyledAttributes.hasValue(i11)) {
            this.fdmP9GD = typedArrayObtainStyledAttributes.getDimensionPixelSize(i11, 0);
        }
        int i12 = O5Z56VT6.SubtitleCollapsingToolbarLayout_expandedTitleMarginEnd;
        if (typedArrayObtainStyledAttributes.hasValue(i12)) {
            this.pz7TsV = typedArrayObtainStyledAttributes.getDimensionPixelSize(i12, 0);
        }
        int i13 = O5Z56VT6.SubtitleCollapsingToolbarLayout_expandedTitleMarginTop;
        if (typedArrayObtainStyledAttributes.hasValue(i13)) {
            this.vskcqLTQ = typedArrayObtainStyledAttributes.getDimensionPixelSize(i13, 0);
        }
        int i14 = O5Z56VT6.SubtitleCollapsingToolbarLayout_expandedTitleMarginBottom;
        if (typedArrayObtainStyledAttributes.hasValue(i14)) {
            this.dNE3s = typedArrayObtainStyledAttributes.getDimensionPixelSize(i14, 0);
        }
        this.ca3iT = typedArrayObtainStyledAttributes.getBoolean(O5Z56VT6.SubtitleCollapsingToolbarLayout_titleEnabled, true);
        setTitle(typedArrayObtainStyledAttributes.getText(O5Z56VT6.SubtitleCollapsingToolbarLayout_title));
        setSubtitle(typedArrayObtainStyledAttributes.getText(O5Z56VT6.SubtitleCollapsingToolbarLayout_subtitle));
        drXCNOo9.rrOpSI(NUIvmoc.TextAppearance_Design_SubtitleCollapsingToolbar_ExpandedTitle);
        drXCNOo9.f4bPf(HicDZW.TextAppearance_AppCompat_Widget_ActionBar_Title);
        int i15 = O5Z56VT6.SubtitleCollapsingToolbarLayout_expandedTitleTextAppearance;
        if (typedArrayObtainStyledAttributes.hasValue(i15)) {
            drXCNOo9.rrOpSI(typedArrayObtainStyledAttributes.getResourceId(i15, 0));
        }
        int i16 = O5Z56VT6.SubtitleCollapsingToolbarLayout_collapsedTitleTextAppearance;
        if (typedArrayObtainStyledAttributes.hasValue(i16)) {
            drXCNOo9.f4bPf(typedArrayObtainStyledAttributes.getResourceId(i16, 0));
        }
        drXCNOo9.aNB31q(NUIvmoc.TextAppearance_Design_SubtitleCollapsingToolbar_ExpandedSubtitle);
        drXCNOo9.z3luKc(HicDZW.TextAppearance_AppCompat_Widget_ActionBar_Subtitle);
        int i17 = O5Z56VT6.SubtitleCollapsingToolbarLayout_expandedSubtitleTextAppearance;
        if (typedArrayObtainStyledAttributes.hasValue(i17)) {
            drXCNOo9.aNB31q(typedArrayObtainStyledAttributes.getResourceId(i17, 0));
        }
        int i18 = O5Z56VT6.SubtitleCollapsingToolbarLayout_collapsedSubtitleTextAppearance;
        if (typedArrayObtainStyledAttributes.hasValue(i18)) {
            drXCNOo9.z3luKc(typedArrayObtainStyledAttributes.getResourceId(i18, 0));
        }
        this.kEFka3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(O5Z56VT6.SubtitleCollapsingToolbarLayout_scrimVisibleHeightTrigger, -1);
        this.qLTwSRg = typedArrayObtainStyledAttributes.getInt(O5Z56VT6.SubtitleCollapsingToolbarLayout_scrimAnimationDuration, SFMiYa.REQUEST_CODE_SEND_FEEDBACK);
        setContentScrim(typedArrayObtainStyledAttributes.getDrawable(O5Z56VT6.SubtitleCollapsingToolbarLayout_contentScrim));
        setStatusBarScrim(typedArrayObtainStyledAttributes.getDrawable(O5Z56VT6.SubtitleCollapsingToolbarLayout_statusBarScrim));
        this.vo5p9AUA = typedArrayObtainStyledAttributes.getResourceId(O5Z56VT6.SubtitleCollapsingToolbarLayout_toolbarId, -1);
        typedArrayObtainStyledAttributes.recycle();
        setWillNotDraw(false);
        B7egvu.oG3PNj(this, new MY3jR());
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }
}
