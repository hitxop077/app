package com.google.android.material.sidesheet;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.AXWzg4r;
import androidx.core.view.B7egvu;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.sidesheet.SideSheetBehavior;
import g13xi.Bv3FS;
import g13xi.Lx1jI;
import g13xi.VVpVRy;
import g5nk2.LNd998w;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import n61oxo9k.LksRT6;
import n61oxo9k.PGzD6265;
import q2br1ibc.HicDZW;
import q2br1ibc.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class SideSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> implements rsd3jae.AAnYcst {
    public int aunfN;
    public float bBHqyf;
    public final l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8 c7YX1WU9;
    public int cOkM2;
    public boolean ca3iT;
    public int dNE3s;
    public final RFQ3AA8 fdmP9GD;
    public HicDZW gmzPK;
    public rsd3jae.HicDZW gzG2nSGx;
    public int i2VlO;
    public int kEFka3;
    public WeakReference lw3QOa;
    public final Set lxTJQA;
    public VelocityTracker nhkrxQ;
    public g5nk2.RFQ3AA8 njNibPNp;
    public boolean pz7TsV;
    public WeakReference qLTwSRg;
    public int sRtu3PUY;
    public float vo5p9AUA;
    public float vskcqLTQ;
    public SFMiYa xINpNt2d;
    public int xnFvJEz;
    public int ytgMq;
    public ColorStateList zYD7SXW6;
    public l3ox0gl.RFQ3AA8 zigsCJW;
    public static final int unpHX = Lx1jI.side_sheet_accessibility_pane_title;
    public static final int jac3rpKK = Bv3FS.Widget_Material3_SideSheet;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends AnimatorListenerAdapter {
        public AAnYcst() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            SideSheetBehavior.this.setStateInternal(5);
            if (SideSheetBehavior.this.lw3QOa == null || SideSheetBehavior.this.lw3QOa.get() == null) {
                return;
            }
            ((View) SideSheetBehavior.this.lw3QOa.get()).requestLayout();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8 {
        public MY3jR() {
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public int aXYSYCVY(View view, int i10, int i11) {
            return view.getTop();
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public int eszJ2B0a(View view, int i10, int i11) {
            return znp7wap.MY3jR.eLbhX59K(i10, SideSheetBehavior.this.njNibPNp.dUI84(), SideSheetBehavior.this.njNibPNp.osx7Pl0E());
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public void q1ORKN(View view, float f10, float f11) {
            int iYxejkub = SideSheetBehavior.this.yxejkub(view, f10, f11);
            SideSheetBehavior sideSheetBehavior = SideSheetBehavior.this;
            sideSheetBehavior.gOqrBax(view, iYxejkub, sideSheetBehavior.shouldSkipSmoothAnimation());
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public void qLLw0g(View view, int i10, int i11, int i12, int i13) {
            ViewGroup.MarginLayoutParams marginLayoutParams;
            View viewC1pvtY = SideSheetBehavior.this.c1pvtY();
            if (viewC1pvtY != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewC1pvtY.getLayoutParams()) != null) {
                SideSheetBehavior.this.njNibPNp.mTWLV(marginLayoutParams, view.getLeft(), view.getRight());
                viewC1pvtY.setLayoutParams(marginLayoutParams);
            }
            SideSheetBehavior.this.rtsRj(view, i10);
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public boolean uTIfLNK0(View view, int i10) {
            return (SideSheetBehavior.this.dNE3s == 1 || SideSheetBehavior.this.lw3QOa == null || SideSheetBehavior.this.lw3QOa.get() != view) ? false : true;
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public int zDWsfFRp(View view) {
            return SideSheetBehavior.this.xnFvJEz + SideSheetBehavior.this.eTQUrp();
        }

        @Override // l3ox0gl.RFQ3AA8.AbstractC1538RFQ3AA8
        public void zPJpxWz(int i10) {
            if (i10 == 1 && SideSheetBehavior.this.pz7TsV) {
                SideSheetBehavior.this.setStateInternal(1);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 {
        public boolean aXYSYCVY;
        public final Runnable eLbhX59K = new Runnable() { // from class: g5nk2.GU39Hcg
            @Override // java.lang.Runnable
            public final void run() {
                SideSheetBehavior.RFQ3AA8.eszJ2B0a(this.njNibPNp);
            }
        };
        public int eszJ2B0a;

        public RFQ3AA8() {
        }

        public static /* synthetic */ void eszJ2B0a(RFQ3AA8 rfq3aa8) {
            rfq3aa8.aXYSYCVY = false;
            if (SideSheetBehavior.this.zigsCJW != null && SideSheetBehavior.this.zigsCJW.uYRSwDm(true)) {
                rfq3aa8.aXYSYCVY(rfq3aa8.eszJ2B0a);
            } else if (SideSheetBehavior.this.dNE3s == 2) {
                SideSheetBehavior.this.setStateInternal(rfq3aa8.eszJ2B0a);
            }
        }

        public void aXYSYCVY(int i10) {
            if (SideSheetBehavior.this.lw3QOa == null || SideSheetBehavior.this.lw3QOa.get() == null) {
                return;
            }
            this.eszJ2B0a = i10;
            if (this.aXYSYCVY) {
                return;
            }
            B7egvu.oFBLnx7((View) SideSheetBehavior.this.lw3QOa.get(), this.eLbhX59K);
            this.aXYSYCVY = true;
        }
    }

    public SideSheetBehavior() {
        this.fdmP9GD = new RFQ3AA8();
        this.pz7TsV = true;
        this.dNE3s = 5;
        this.i2VlO = 5;
        this.bBHqyf = 0.1f;
        this.kEFka3 = -1;
        this.lxTJQA = new LinkedHashSet();
        this.c7YX1WU9 = new MY3jR();
    }

    public static /* synthetic */ void aXYSYCVY(SideSheetBehavior sideSheetBehavior, int i10) {
        View view = (View) sideSheetBehavior.lw3QOa.get();
        if (view != null) {
            sideSheetBehavior.gOqrBax(view, i10, false);
        }
    }

    private void bzHsCEa() {
        View view;
        WeakReference weakReference = this.lw3QOa;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        B7egvu.supclA(view, 262144);
        B7egvu.supclA(view, 1048576);
        if (this.dNE3s != 5) {
            ydGaB1bU(view, LksRT6.MY3jR.eImdmIyv, 5);
        }
        if (this.dNE3s != 3) {
            ydGaB1bU(view, LksRT6.MY3jR.sMxPLer, 3);
        }
    }

    public static /* synthetic */ void eLbhX59K(SideSheetBehavior sideSheetBehavior, ViewGroup.MarginLayoutParams marginLayoutParams, int i10, View view, ValueAnimator valueAnimator) {
        sideSheetBehavior.njNibPNp.yxejkub(marginLayoutParams, dkax3h0.MY3jR.eLbhX59K(i10, 0, valueAnimator.getAnimatedFraction()));
        view.requestLayout();
    }

    public static /* synthetic */ boolean eszJ2B0a(SideSheetBehavior sideSheetBehavior, int i10, View view, PGzD6265.MY3jR mY3jR) {
        sideSheetBehavior.setState(i10);
        return true;
    }

    private void fIz14cTt(View view, Runnable runnable) {
        if (f4bPf(view)) {
            view.post(runnable);
        } else {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void gOqrBax(View view, int i10, boolean z10) {
        if (!myMyVU(view, i10, z10)) {
            setStateInternal(i10);
        } else {
            setStateInternal(2);
            this.fdmP9GD.aXYSYCVY(i10);
        }
    }

    private boolean hOK23P5() {
        if (this.zigsCJW != null) {
            return this.pz7TsV || this.dNE3s == 1;
        }
        return false;
    }

    private void jAM6dcNA(Context context) {
        if (this.xINpNt2d == null) {
            return;
        }
        HicDZW hicDZW = new HicDZW(this.xINpNt2d);
        this.gmzPK = hicDZW;
        hicDZW.sVizei(context);
        ColorStateList colorStateList = this.zYD7SXW6;
        if (colorStateList != null) {
            this.gmzPK.oqgjooY(colorStateList);
            return;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.colorBackground, typedValue, true);
        this.gmzPK.setTint(typedValue.data);
    }

    private int n84TFkA9(int i10, int i11, int i12, int i13) {
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i10, i11, i13);
        if (i12 == -1) {
            return childMeasureSpec;
        }
        int mode = View.MeasureSpec.getMode(childMeasureSpec);
        int size = View.MeasureSpec.getSize(childMeasureSpec);
        if (mode == 1073741824) {
            return View.MeasureSpec.makeMeasureSpec(Math.min(size, i12), 1073741824);
        }
        if (size != 0) {
            i12 = Math.min(size, i12);
        }
        return View.MeasureSpec.makeMeasureSpec(i12, Integer.MIN_VALUE);
    }

    private PGzD6265 rJCQt16(final int i10) {
        return new PGzD6265() { // from class: g5nk2.N1vNRFSd
            @Override // n61oxo9k.PGzD6265
            public final boolean eszJ2B0a(View view, PGzD6265.MY3jR mY3jR) {
                return SideSheetBehavior.eszJ2B0a(this.eszJ2B0a, i10, view, mY3jR);
            }
        };
    }

    private void ydGaB1bU(View view, LksRT6.MY3jR mY3jR, int i10) {
        B7egvu.qCP0O(view, mY3jR, null, rJCQt16(i10));
    }

    public final void aNB31q() {
        VelocityTracker velocityTracker = this.nhkrxQ;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.nhkrxQ = null;
        }
    }

    public int bsO5Vo() {
        return this.xnFvJEz;
    }

    public View c1pvtY() {
        WeakReference weakReference = this.qLTwSRg;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // rsd3jae.AAnYcst
    public void cancelBackProgress() {
        rsd3jae.HicDZW hicDZW = this.gzG2nSGx;
        if (hicDZW == null) {
            return;
        }
        hicDZW.osx7Pl0E();
    }

    public final boolean ceTXybVl(MotionEvent motionEvent) {
        return hOK23P5() && uYRSwDm((float) this.aunfN, motionEvent.getX()) > ((float) this.zigsCJW.eTQUrp());
    }

    public final boolean d3penA(float f10) {
        return this.njNibPNp.qLLw0g(f10);
    }

    public final int eImdmIyv() {
        g5nk2.RFQ3AA8 rfq3aa8 = this.njNibPNp;
        return (rfq3aa8 == null || rfq3aa8.zPJpxWz() == 0) ? 5 : 3;
    }

    public int eTQUrp() {
        return this.ytgMq;
    }

    public final boolean egsKh() {
        CoordinatorLayout.LayoutParams layoutParamsFk0tr = fk0tr();
        return layoutParamsFk0tr != null && ((ViewGroup.MarginLayoutParams) layoutParamsFk0tr).rightMargin > 0;
    }

    public final boolean f4bPf(View view) {
        ViewParent parent = view.getParent();
        return parent != null && parent.isLayoutRequested() && B7egvu.hOK23P5(view);
    }

    public final CoordinatorLayout.LayoutParams fk0tr() {
        View view;
        WeakReference weakReference = this.lw3QOa;
        if (weakReference == null || (view = (View) weakReference.get()) == null || !(view.getLayoutParams() instanceof CoordinatorLayout.LayoutParams)) {
            return null;
        }
        return (CoordinatorLayout.LayoutParams) view.getLayoutParams();
    }

    public l3ox0gl.RFQ3AA8 gA0EO() {
        return this.zigsCJW;
    }

    public int getExpandedOffset() {
        return this.njNibPNp.zDWsfFRp();
    }

    public float getHideFriction() {
        return this.bBHqyf;
    }

    public int getSignificantVelocityThreshold() {
        return 500;
    }

    @Override // rsd3jae.AAnYcst
    public void handleBackInvoked() {
        rsd3jae.HicDZW hicDZW = this.gzG2nSGx;
        if (hicDZW == null) {
            return;
        }
        androidx.activity.AAnYcst aAnYcstELbhX59K = hicDZW.eLbhX59K();
        if (aAnYcstELbhX59K == null || Build.VERSION.SDK_INT < 34) {
            setState(5);
        } else {
            this.gzG2nSGx.oZ7qYn(aAnYcstELbhX59K, eImdmIyv(), new AAnYcst(), sMxPLer());
        }
    }

    public final void jNLC3lHE() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        WeakReference weakReference = this.lw3QOa;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        View view = (View) this.lw3QOa.get();
        View viewC1pvtY = c1pvtY();
        if (viewC1pvtY == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewC1pvtY.getLayoutParams()) == null) {
            return;
        }
        this.njNibPNp.yxejkub(marginLayoutParams, (int) ((this.xnFvJEz * view.getScaleX()) + this.ytgMq));
        viewC1pvtY.requestLayout();
    }

    public int jdF33N() {
        return this.cOkM2;
    }

    public final void kOOHmYh(SFMiYa sFMiYa) {
        HicDZW hicDZW = this.gmzPK;
        if (hicDZW != null) {
            hicDZW.setShapeAppearanceModel(sFMiYa);
        }
    }

    public final void m7KrVcu(int i10) {
        g5nk2.RFQ3AA8 rfq3aa8 = this.njNibPNp;
        if (rfq3aa8 == null || rfq3aa8.zPJpxWz() != i10) {
            if (i10 == 0) {
                this.njNibPNp = new g5nk2.AAnYcst(this);
                if (this.xINpNt2d == null || egsKh()) {
                    return;
                }
                SFMiYa.AAnYcst aAnYcstBsO5Vo = this.xINpNt2d.bsO5Vo();
                aAnYcstBsO5Vo.sgXstV(0.0f).nyeBEo(0.0f);
                kOOHmYh(aAnYcstBsO5Vo.uTIfLNK0());
                return;
            }
            if (i10 == 1) {
                this.njNibPNp = new g5nk2.MY3jR(this);
                if (this.xINpNt2d == null || z3luKc()) {
                    return;
                }
                SFMiYa.AAnYcst aAnYcstBsO5Vo2 = this.xINpNt2d.bsO5Vo();
                aAnYcstBsO5Vo2.egsKh(0.0f).sMxPLer(0.0f);
                kOOHmYh(aAnYcstBsO5Vo2.uTIfLNK0());
                return;
            }
            throw new IllegalArgumentException("Invalid sheet edge position value: " + i10 + ". Must be 0 or 1.");
        }
    }

    public float mK94T() {
        return 0.5f;
    }

    public final void mTWLV() {
        WeakReference weakReference = this.qLTwSRg;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.qLTwSRg = null;
    }

    public final boolean myMyVU(View view, int i10, boolean z10) {
        int iNyeBEo = nyeBEo(i10);
        l3ox0gl.RFQ3AA8 rfq3aa8GA0EO = gA0EO();
        if (rfq3aa8GA0EO == null) {
            return false;
        }
        if (z10) {
            return rfq3aa8GA0EO.fIz14cTt(iNyeBEo, view.getTop());
        }
        return rfq3aa8GA0EO.m7KrVcu(view, iNyeBEo, view.getTop());
    }

    public int nyeBEo(int i10) {
        if (i10 == 3) {
            return getExpandedOffset();
        }
        if (i10 == 5) {
            return this.njNibPNp.ivfTYNl();
        }
        throw new IllegalArgumentException("Invalid state to get outer edge offset: " + i10);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onAttachedToLayoutParams(CoordinatorLayout.LayoutParams layoutParams) {
        super.onAttachedToLayoutParams(layoutParams);
        this.lw3QOa = null;
        this.zigsCJW = null;
        this.gzG2nSGx = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onDetachedFromLayoutParams() {
        super.onDetachedFromLayoutParams();
        this.lw3QOa = null;
        this.zigsCJW = null;
        this.gzG2nSGx = null;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onInterceptTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        l3ox0gl.RFQ3AA8 rfq3aa8;
        if (!yiLiUsMh(view)) {
            this.ca3iT = true;
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            aNB31q();
        }
        if (this.nhkrxQ == null) {
            this.nhkrxQ = VelocityTracker.obtain();
        }
        this.nhkrxQ.addMovement(motionEvent);
        if (actionMasked == 0) {
            this.aunfN = (int) motionEvent.getX();
        } else if ((actionMasked == 1 || actionMasked == 3) && this.ca3iT) {
            this.ca3iT = false;
            return false;
        }
        return (this.ca3iT || (rfq3aa8 = this.zigsCJW) == null || !rfq3aa8.sVizei(motionEvent)) ? false : true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, View view, int i10) {
        if (B7egvu.sMxPLer(coordinatorLayout) && !B7egvu.sMxPLer(view)) {
            view.setFitsSystemWindows(true);
        }
        if (this.lw3QOa == null) {
            this.lw3QOa = new WeakReference(view);
            this.gzG2nSGx = new rsd3jae.HicDZW(view);
            HicDZW hicDZW = this.gmzPK;
            if (hicDZW != null) {
                B7egvu.ax4dV(view, hicDZW);
                HicDZW hicDZW2 = this.gmzPK;
                float fN84TFkA9 = this.vskcqLTQ;
                if (fN84TFkA9 == -1.0f) {
                    fN84TFkA9 = B7egvu.n84TFkA9(view);
                }
                hicDZW2.akPTh9t(fN84TFkA9);
            } else {
                ColorStateList colorStateList = this.zYD7SXW6;
                if (colorStateList != null) {
                    B7egvu.asrpyB(view, colorStateList);
                }
            }
            wZvYQ(view);
            bzHsCEa();
            if (B7egvu.c1pvtY(view) == 0) {
                B7egvu.aB0u11(view, 1);
            }
            oyaOvpOs(view);
        }
        rrOpSI(view, i10);
        if (this.zigsCJW == null) {
            this.zigsCJW = l3ox0gl.RFQ3AA8.mTWLV(coordinatorLayout, this.c7YX1WU9);
        }
        int iOZ7qYn = this.njNibPNp.oZ7qYn(view);
        coordinatorLayout.onLayoutChild(view, i10);
        this.cOkM2 = coordinatorLayout.getWidth();
        this.sRtu3PUY = this.njNibPNp.rjljd6i(coordinatorLayout);
        this.xnFvJEz = view.getWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        this.ytgMq = marginLayoutParams != null ? this.njNibPNp.eszJ2B0a(marginLayoutParams) : 0;
        B7egvu.wZvYQ(view, uTIfLNK0(iOZ7qYn, view));
        sgXstV(coordinatorLayout);
        Iterator it2 = this.lxTJQA.iterator();
        while (it2.hasNext()) {
            android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onMeasureChild(CoordinatorLayout coordinatorLayout, View view, int i10, int i11, int i12, int i13) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        view.measure(n84TFkA9(i10, coordinatorLayout.getPaddingLeft() + coordinatorLayout.getPaddingRight() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i11, -1, marginLayoutParams.width), n84TFkA9(i12, coordinatorLayout.getPaddingTop() + coordinatorLayout.getPaddingBottom() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i13, -1, marginLayoutParams.height));
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, View view, Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        if (savedState.getSuperState() != null) {
            super.onRestoreInstanceState(coordinatorLayout, view, savedState.getSuperState());
        }
        int i10 = savedState.njNibPNp;
        if (i10 == 1 || i10 == 2) {
            i10 = 5;
        }
        this.dNE3s = i10;
        this.i2VlO = i10;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout, View view) {
        return new SavedState(super.onSaveInstanceState(coordinatorLayout, view), this);
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onTouchEvent(CoordinatorLayout coordinatorLayout, View view, MotionEvent motionEvent) {
        if (!view.isShown()) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (this.dNE3s == 1 && actionMasked == 0) {
            return true;
        }
        if (hOK23P5()) {
            this.zigsCJW.z3luKc(motionEvent);
        }
        if (actionMasked == 0) {
            aNB31q();
        }
        if (this.nhkrxQ == null) {
            this.nhkrxQ = VelocityTracker.obtain();
        }
        this.nhkrxQ.addMovement(motionEvent);
        if (hOK23P5() && actionMasked == 2 && !this.ca3iT && ceTXybVl(motionEvent)) {
            this.zigsCJW.eLbhX59K(view, motionEvent.getPointerId(motionEvent.getActionIndex()));
        }
        return !this.ca3iT;
    }

    public final void oyaOvpOs(View view) {
        if (B7egvu.yxejkub(view) == null) {
            B7egvu.zgyCN88q(view, view.getResources().getString(unpHX));
        }
    }

    public final void rrOpSI(View view, int i10) {
        m7KrVcu(AXWzg4r.aXYSYCVY(((CoordinatorLayout.LayoutParams) view.getLayoutParams()).gravity, i10) == 3 ? 1 : 0);
    }

    public final void rtsRj(View view, int i10) {
        if (this.lxTJQA.isEmpty()) {
            return;
        }
        this.njNibPNp.aXYSYCVY(i10);
        Iterator it2 = this.lxTJQA.iterator();
        if (it2.hasNext()) {
            android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
            throw null;
        }
    }

    public final ValueAnimator.AnimatorUpdateListener sMxPLer() {
        final ViewGroup.MarginLayoutParams marginLayoutParams;
        final View viewC1pvtY = c1pvtY();
        if (viewC1pvtY == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewC1pvtY.getLayoutParams()) == null) {
            return null;
        }
        final int iELbhX59K = this.njNibPNp.eLbhX59K(marginLayoutParams);
        return new ValueAnimator.AnimatorUpdateListener() { // from class: g5nk2.W7Cnq5
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                SideSheetBehavior.eLbhX59K(this.eszJ2B0a, marginLayoutParams, iELbhX59K, viewC1pvtY, valueAnimator);
            }
        };
    }

    public void sVizei(int i10) {
        this.kEFka3 = i10;
        mTWLV();
        WeakReference weakReference = this.lw3QOa;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            if (i10 == -1 || !B7egvu.yiLiUsMh(view)) {
                return;
            }
            view.requestLayout();
        }
    }

    public void setDraggable(boolean z10) {
        this.pz7TsV = z10;
    }

    public void setState(final int i10) {
        if (i10 == 1 || i10 == 2) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("STATE_");
            sb2.append(i10 == 1 ? "DRAGGING" : "SETTLING");
            sb2.append(" should not be set externally.");
            throw new IllegalArgumentException(sb2.toString());
        }
        WeakReference weakReference = this.lw3QOa;
        if (weakReference == null || weakReference.get() == null) {
            setStateInternal(i10);
        } else {
            fIz14cTt((View) this.lw3QOa.get(), new Runnable() { // from class: g5nk2.XbU7b
                @Override // java.lang.Runnable
                public final void run() {
                    SideSheetBehavior.aXYSYCVY(this.njNibPNp, i10);
                }
            });
        }
    }

    public void setStateInternal(int i10) {
        View view;
        if (this.dNE3s == i10) {
            return;
        }
        this.dNE3s = i10;
        if (i10 == 3 || i10 == 5) {
            this.i2VlO = i10;
        }
        WeakReference weakReference = this.lw3QOa;
        if (weakReference == null || (view = (View) weakReference.get()) == null) {
            return;
        }
        wZvYQ(view);
        Iterator it2 = this.lxTJQA.iterator();
        if (it2.hasNext()) {
            android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
            throw null;
        }
        bzHsCEa();
    }

    public final void sgXstV(CoordinatorLayout coordinatorLayout) {
        int i10;
        View viewFindViewById;
        if (this.qLTwSRg != null || (i10 = this.kEFka3) == -1 || (viewFindViewById = coordinatorLayout.findViewById(i10)) == null) {
            return;
        }
        this.qLTwSRg = new WeakReference(viewFindViewById);
    }

    public boolean shouldHide(View view, float f10) {
        return this.njNibPNp.uYRSwDm(view, f10);
    }

    public boolean shouldSkipSmoothAnimation() {
        return true;
    }

    @Override // rsd3jae.AAnYcst
    public void startBackProgress(androidx.activity.AAnYcst aAnYcst) {
        rsd3jae.HicDZW hicDZW = this.gzG2nSGx;
        if (hicDZW == null) {
            return;
        }
        hicDZW.zPJpxWz(aAnYcst);
    }

    public final int uTIfLNK0(int i10, View view) {
        int i11 = this.dNE3s;
        if (i11 == 1 || i11 == 2) {
            return i10 - this.njNibPNp.oZ7qYn(view);
        }
        if (i11 == 3) {
            return 0;
        }
        if (i11 == 5) {
            return this.njNibPNp.ivfTYNl();
        }
        throw new IllegalStateException("Unexpected value: " + this.dNE3s);
    }

    public final float uYRSwDm(float f10, float f11) {
        return Math.abs(f10 - f11);
    }

    @Override // rsd3jae.AAnYcst
    public void updateBackProgress(androidx.activity.AAnYcst aAnYcst) {
        rsd3jae.HicDZW hicDZW = this.gzG2nSGx;
        if (hicDZW == null) {
            return;
        }
        hicDZW.q1ORKN(aAnYcst, eImdmIyv());
        jNLC3lHE();
    }

    public final void wZvYQ(View view) {
        int i10 = this.dNE3s == 5 ? 4 : 0;
        if (view.getVisibility() != i10) {
            view.setVisibility(i10);
        }
    }

    public int wtGiK9b() {
        return this.sRtu3PUY;
    }

    public final boolean yiLiUsMh(View view) {
        return (view.isShown() || B7egvu.yxejkub(view) != null) && this.pz7TsV;
    }

    public final int yxejkub(View view, float f10, float f11) {
        if (d3penA(f10)) {
            return 3;
        }
        if (shouldHide(view, f10)) {
            return (this.njNibPNp.uTIfLNK0(f10, f11) || this.njNibPNp.q1ORKN(view)) ? 5 : 3;
        }
        if (f10 != 0.0f && LNd998w.eszJ2B0a(f10, f11)) {
            return 5;
        }
        int left = view.getLeft();
        return Math.abs(left - getExpandedOffset()) < Math.abs(left - this.njNibPNp.ivfTYNl()) ? 3 : 5;
    }

    public final boolean z3luKc() {
        CoordinatorLayout.LayoutParams layoutParamsFk0tr = fk0tr();
        return layoutParamsFk0tr != null && ((ViewGroup.MarginLayoutParams) layoutParamsFk0tr).leftMargin > 0;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new MY3jR();
        public final int njNibPNp;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Parcelable.ClassLoaderCreator {
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, (ClassLoader) null);
            }
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.njNibPNp = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.njNibPNp);
        }

        public SavedState(Parcelable parcelable, SideSheetBehavior sideSheetBehavior) {
            super(parcelable);
            this.njNibPNp = sideSheetBehavior.dNE3s;
        }
    }

    public SideSheetBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.fdmP9GD = new RFQ3AA8();
        this.pz7TsV = true;
        this.dNE3s = 5;
        this.i2VlO = 5;
        this.bBHqyf = 0.1f;
        this.kEFka3 = -1;
        this.lxTJQA = new LinkedHashSet();
        this.c7YX1WU9 = new MY3jR();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, VVpVRy.SideSheetBehavior_Layout);
        int i10 = VVpVRy.SideSheetBehavior_Layout_backgroundTint;
        if (typedArrayObtainStyledAttributes.hasValue(i10)) {
            this.zYD7SXW6 = qphrm.RFQ3AA8.eszJ2B0a(context, typedArrayObtainStyledAttributes, i10);
        }
        if (typedArrayObtainStyledAttributes.hasValue(VVpVRy.SideSheetBehavior_Layout_shapeAppearance)) {
            this.xINpNt2d = SFMiYa.ivfTYNl(context, attributeSet, 0, jac3rpKK).uTIfLNK0();
        }
        int i11 = VVpVRy.SideSheetBehavior_Layout_coplanarSiblingViewId;
        if (typedArrayObtainStyledAttributes.hasValue(i11)) {
            sVizei(typedArrayObtainStyledAttributes.getResourceId(i11, -1));
        }
        jAM6dcNA(context);
        this.vskcqLTQ = typedArrayObtainStyledAttributes.getDimension(VVpVRy.SideSheetBehavior_Layout_android_elevation, -1.0f);
        setDraggable(typedArrayObtainStyledAttributes.getBoolean(VVpVRy.SideSheetBehavior_Layout_behavior_draggable, true));
        typedArrayObtainStyledAttributes.recycle();
        this.vo5p9AUA = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }
}
