package androidx.appcompat.widget;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window;
import android.view.WindowInsets;
import android.widget.OverScroller;
import androidx.core.view.B7egvu;
import androidx.core.view.HTDmd;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class ActionBarOverlayLayout extends ViewGroup implements AXWzg4r, androidx.core.view.EY5bX, androidx.core.view.Qq2TyU2J {
    public HTDmd aunfN;
    public final Rect bBHqyf;
    public LNd998w c7YX1WU9;
    public final Rect cOkM2;
    public int ca3iT;
    public boolean dNE3s;
    public final AnimatorListenerAdapter egwiL;
    public Drawable fdmP9GD;
    public ContentFrameLayout gmzPK;
    public HTDmd gzG2nSGx;
    public final Runnable hPPIn;
    public boolean i2VlO;
    public ViewPropertyAnimator jac3rpKK;
    public final Rect kEFka3;
    public final Rect lw3QOa;
    public HTDmd lxTJQA;
    public HTDmd nhkrxQ;
    public int njNibPNp;
    public boolean pz7TsV;
    public final Rect qLTwSRg;
    public final Rect sRtu3PUY;
    public final Runnable tEbMphw;
    public final N1vNRFSd tsE7SX;
    public OverScroller unpHX;
    public int vo5p9AUA;
    public boolean vskcqLTQ;
    public final androidx.core.view.AfGFIA vzUOf;
    public JmXmcSi xINpNt2d;
    public final Rect xnFvJEz;
    public final Rect ytgMq;
    public ActionBarContainer zYD7SXW6;
    public int zigsCJW;
    public static final int[] rNBr2J6 = {phbrmr.MY3jR.actionBarSize, R.attr.windowContentOverlay};
    public static final HTDmd gWHlGdCk = new HTDmd.MY3jR().zDWsfFRp(xg1i86h.N1vNRFSd.eLbhX59K(0, 1, 0, 1)).eszJ2B0a();
    public static final Rect mmRtg = new Rect();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Runnable {
        public AAnYcst() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.uYRSwDm();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.jac3rpKK = actionBarOverlayLayout.zYD7SXW6.animate().translationY(0.0f).setListener(ActionBarOverlayLayout.this.egwiL);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface LNd998w {
        void aXYSYCVY();

        void eLbhX59K();

        void eszJ2B0a();

        void ivfTYNl(int i10);

        void osx7Pl0E(boolean z10);

        void zDWsfFRp();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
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
    public class MY3jR extends AnimatorListenerAdapter {
        public MY3jR() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.jac3rpKK = null;
            actionBarOverlayLayout.i2VlO = false;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.jac3rpKK = null;
            actionBarOverlayLayout.i2VlO = false;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends View {
        public N1vNRFSd(Context context) {
            super(context);
            setWillNotDraw(true);
        }

        @Override // android.view.View
        public int getWindowSystemUiVisibility() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements Runnable {
        public RFQ3AA8() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ActionBarOverlayLayout.this.uYRSwDm();
            ActionBarOverlayLayout actionBarOverlayLayout = ActionBarOverlayLayout.this;
            actionBarOverlayLayout.jac3rpKK = actionBarOverlayLayout.zYD7SXW6.animate().translationY(-ActionBarOverlayLayout.this.zYD7SXW6.getHeight()).setListener(ActionBarOverlayLayout.this.egwiL);
        }
    }

    public ActionBarOverlayLayout(Context context) {
        this(context, null);
    }

    private void yxejkub(Context context) {
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(rNBr2J6);
        this.njNibPNp = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(1);
        this.fdmP9GD = drawable;
        setWillNotDraw(drawable == null);
        typedArrayObtainStyledAttributes.recycle();
        this.unpHX = new OverScroller(context);
    }

    @Override // androidx.appcompat.widget.AXWzg4r
    public boolean aXYSYCVY() {
        rtsRj();
        return this.xINpNt2d.aXYSYCVY();
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // androidx.appcompat.widget.AXWzg4r
    public void dUI84(int i10) {
        rtsRj();
        if (i10 == 2) {
            this.xINpNt2d.qLLw0g();
        } else if (i10 == 5) {
            this.xINpNt2d.mTWLV();
        } else {
            if (i10 != 109) {
                return;
            }
            setOverlayMode(true);
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.fdmP9GD != null) {
            int bottom = this.zYD7SXW6.getVisibility() == 0 ? (int) (this.zYD7SXW6.getBottom() + this.zYD7SXW6.getTranslationY() + 0.5f) : 0;
            this.fdmP9GD.setBounds(0, bottom, getWidth(), this.fdmP9GD.getIntrinsicHeight() + bottom);
            this.fdmP9GD.draw(canvas);
        }
    }

    @Override // androidx.appcompat.widget.AXWzg4r
    public boolean eLbhX59K() {
        rtsRj();
        return this.xINpNt2d.eLbhX59K();
    }

    public final void eszJ2B0a() {
        uYRSwDm();
        this.tEbMphw.run();
    }

    @Override // android.view.View
    public boolean fitSystemWindows(Rect rect) {
        return super.fitSystemWindows(rect);
    }

    public int getActionBarHideOffset() {
        ActionBarContainer actionBarContainer = this.zYD7SXW6;
        if (actionBarContainer != null) {
            return -((int) actionBarContainer.getTranslationY());
        }
        return 0;
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.vzUOf.eszJ2B0a();
    }

    public CharSequence getTitle() {
        rtsRj();
        return this.xINpNt2d.getTitle();
    }

    @Override // androidx.appcompat.widget.AXWzg4r
    public boolean ivfTYNl() {
        rtsRj();
        return this.xINpNt2d.ivfTYNl();
    }

    public final void jAM6dcNA() {
        uYRSwDm();
        postDelayed(this.hPPIn, 600L);
    }

    public boolean mTWLV() {
        return this.vskcqLTQ;
    }

    public final boolean n84TFkA9(float f10) {
        this.unpHX.fling(0, 0, 0, (int) f10, 0, 0, Integer.MIN_VALUE, IntCompanionObject.MAX_VALUE);
        return this.unpHX.getFinalY() > this.zYD7SXW6.getHeight();
    }

    @Override // androidx.appcompat.widget.AXWzg4r
    public void oZ7qYn() {
        rtsRj();
        this.xINpNt2d.uTIfLNK0();
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        rtsRj();
        HTDmd hTDmdETQUrp = HTDmd.eTQUrp(windowInsets, this);
        boolean zRjljd6i = rjljd6i(this.zYD7SXW6, new Rect(hTDmdETQUrp.qLLw0g(), hTDmdETQUrp.uTIfLNK0(), hTDmdETQUrp.q1ORKN(), hTDmdETQUrp.zPJpxWz()), true, true, false, true);
        B7egvu.osx7Pl0E(this, hTDmdETQUrp, this.bBHqyf);
        Rect rect = this.bBHqyf;
        HTDmd hTDmdYxejkub = hTDmdETQUrp.yxejkub(rect.left, rect.top, rect.right, rect.bottom);
        this.nhkrxQ = hTDmdYxejkub;
        boolean z10 = true;
        if (!this.gzG2nSGx.equals(hTDmdYxejkub)) {
            this.gzG2nSGx = this.nhkrxQ;
            zRjljd6i = true;
        }
        if (this.xnFvJEz.equals(this.bBHqyf)) {
            z10 = zRjljd6i;
        } else {
            this.xnFvJEz.set(this.bBHqyf);
        }
        if (z10) {
            requestLayout();
        }
        return hTDmdETQUrp.eszJ2B0a().eLbhX59K().aXYSYCVY().eImdmIyv();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        yxejkub(getContext());
        B7egvu.e13FQ6(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        uYRSwDm();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        for (int i14 = 0; i14 < childCount; i14++) {
            View childAt = getChildAt(i14);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i15 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + paddingLeft;
                int i16 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + paddingTop;
                childAt.layout(i15, i16, measuredWidth + i15, measuredHeight + i16);
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        int measuredHeight;
        rtsRj();
        measureChildWithMargins(this.zYD7SXW6, i10, 0, i11, 0);
        LayoutParams layoutParams = (LayoutParams) this.zYD7SXW6.getLayoutParams();
        int iMax = Math.max(0, this.zYD7SXW6.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin);
        int iMax2 = Math.max(0, this.zYD7SXW6.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin);
        int iCombineMeasuredStates = View.combineMeasuredStates(0, this.zYD7SXW6.getMeasuredState());
        boolean z10 = (B7egvu.ydGaB1bU(this) & 256) != 0;
        if (z10) {
            measuredHeight = this.njNibPNp;
            if (this.pz7TsV && this.zYD7SXW6.getTabContainer() != null) {
                measuredHeight += this.njNibPNp;
            }
        } else {
            measuredHeight = this.zYD7SXW6.getVisibility() != 8 ? this.zYD7SXW6.getMeasuredHeight() : 0;
        }
        this.cOkM2.set(this.bBHqyf);
        this.aunfN = this.nhkrxQ;
        if (this.vskcqLTQ || z10 || !zPJpxWz()) {
            this.aunfN = new HTDmd.MY3jR(this.aunfN).zDWsfFRp(xg1i86h.N1vNRFSd.eLbhX59K(this.aunfN.qLLw0g(), this.aunfN.uTIfLNK0() + measuredHeight, this.aunfN.q1ORKN(), this.aunfN.zPJpxWz())).eszJ2B0a();
        } else {
            Rect rect = this.cOkM2;
            rect.top += measuredHeight;
            rect.bottom = rect.bottom;
            this.aunfN = this.aunfN.yxejkub(0, measuredHeight, 0, 0);
        }
        rjljd6i(this.gmzPK, this.cOkM2, true, true, true, true);
        if (!this.lxTJQA.equals(this.aunfN)) {
            HTDmd hTDmd = this.aunfN;
            this.lxTJQA = hTDmd;
            B7egvu.dUI84(this.gmzPK, hTDmd);
        }
        measureChildWithMargins(this.gmzPK, i10, 0, i11, 0);
        LayoutParams layoutParams2 = (LayoutParams) this.gmzPK.getLayoutParams();
        int iMax3 = Math.max(iMax, this.gmzPK.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin);
        int iMax4 = Math.max(iMax2, this.gmzPK.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin + ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin);
        int iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.gmzPK.getMeasuredState());
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iMax3 + getPaddingLeft() + getPaddingRight(), getSuggestedMinimumWidth()), i10, iCombineMeasuredStates2), View.resolveSizeAndState(Math.max(iMax4 + getPaddingTop() + getPaddingBottom(), getSuggestedMinimumHeight()), i11, iCombineMeasuredStates2 << 16));
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedFling(View view, float f10, float f11, boolean z10) {
        if (!this.dNE3s || !z10) {
            return false;
        }
        if (n84TFkA9(f11)) {
            eszJ2B0a();
        } else {
            oyaOvpOs();
        }
        this.i2VlO = true;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onNestedPreFling(View view, float f10, float f11) {
        return false;
    }

    @Override // androidx.core.view.Qq2TyU2J
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13, int i14, int[] iArr) {
        onNestedScroll(view, i10, i11, i12, i13, i14);
    }

    @Override // androidx.core.view.EY5bX
    public void onNestedScrollAccepted(View view, View view2, int i10, int i11) {
        if (i11 == 0) {
            onNestedScrollAccepted(view, view2, i10);
        }
    }

    @Override // androidx.core.view.EY5bX
    public boolean onStartNestedScroll(View view, View view2, int i10, int i11) {
        return i11 == 0 && onStartNestedScroll(view, view2, i10);
    }

    @Override // androidx.core.view.EY5bX
    public void onStopNestedScroll(View view, int i10) {
        if (i10 == 0) {
            onStopNestedScroll(view);
        }
    }

    @Override // android.view.View
    public void onWindowSystemUiVisibilityChanged(int i10) {
        super.onWindowSystemUiVisibilityChanged(i10);
        rtsRj();
        int i11 = this.ca3iT ^ i10;
        this.ca3iT = i10;
        boolean z10 = (i10 & 4) == 0;
        boolean z11 = (i10 & 256) != 0;
        LNd998w lNd998w = this.c7YX1WU9;
        if (lNd998w != null) {
            lNd998w.osx7Pl0E(!z11);
            if (z10 || !z11) {
                this.c7YX1WU9.eszJ2B0a();
            } else {
                this.c7YX1WU9.eLbhX59K();
            }
        }
        if ((i11 & 256) == 0 || this.c7YX1WU9 == null) {
            return;
        }
        B7egvu.e13FQ6(this);
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
        this.vo5p9AUA = i10;
        LNd998w lNd998w = this.c7YX1WU9;
        if (lNd998w != null) {
            lNd998w.ivfTYNl(i10);
        }
    }

    @Override // androidx.appcompat.widget.AXWzg4r
    public boolean osx7Pl0E() {
        rtsRj();
        return this.xINpNt2d.osx7Pl0E();
    }

    public final void oyaOvpOs() {
        uYRSwDm();
        this.hPPIn.run();
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: q1ORKN, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: qLLw0g, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-1, -1);
    }

    public final void rJCQt16() {
        uYRSwDm();
        postDelayed(this.tEbMphw, 600L);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final boolean rjljd6i(View view, Rect rect, boolean z10, boolean z11, boolean z12, boolean z13) {
        boolean z14;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (z10) {
            int i10 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
            int i11 = rect.left;
            if (i10 != i11) {
                ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = i11;
                z14 = true;
            } else {
                z14 = false;
            }
        } else {
            z14 = false;
        }
        if (z11) {
            int i12 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
            int i13 = rect.top;
            if (i12 != i13) {
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = i13;
                z14 = true;
            }
        }
        if (z13) {
            int i14 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            int i15 = rect.right;
            if (i14 != i15) {
                ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = i15;
                z14 = true;
            }
        }
        if (z12) {
            int i16 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            int i17 = rect.bottom;
            if (i16 != i17) {
                ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = i17;
                return true;
            }
        }
        return z14;
    }

    public void rtsRj() {
        if (this.gmzPK == null) {
            this.gmzPK = (ContentFrameLayout) findViewById(phbrmr.XbU7b.action_bar_activity_content);
            this.zYD7SXW6 = (ActionBarContainer) findViewById(phbrmr.XbU7b.action_bar_container);
            this.xINpNt2d = uTIfLNK0(findViewById(phbrmr.XbU7b.action_bar));
        }
    }

    public void setActionBarHideOffset(int i10) {
        uYRSwDm();
        this.zYD7SXW6.setTranslationY(-Math.max(0, Math.min(i10, this.zYD7SXW6.getHeight())));
    }

    public void setActionBarVisibilityCallback(LNd998w lNd998w) {
        this.c7YX1WU9 = lNd998w;
        if (getWindowToken() != null) {
            this.c7YX1WU9.ivfTYNl(this.vo5p9AUA);
            int i10 = this.ca3iT;
            if (i10 != 0) {
                onWindowSystemUiVisibilityChanged(i10);
                B7egvu.e13FQ6(this);
            }
        }
    }

    public void setHasNonEmbeddedTabs(boolean z10) {
        this.pz7TsV = z10;
    }

    public void setHideOnContentScrollEnabled(boolean z10) {
        if (z10 != this.dNE3s) {
            this.dNE3s = z10;
            if (z10) {
                return;
            }
            uYRSwDm();
            setActionBarHideOffset(0);
        }
    }

    public void setIcon(int i10) {
        rtsRj();
        this.xINpNt2d.setIcon(i10);
    }

    public void setLogo(int i10) {
        rtsRj();
        this.xINpNt2d.c1pvtY(i10);
    }

    @Override // androidx.appcompat.widget.AXWzg4r
    public void setMenu(Menu menu, androidx.appcompat.view.menu.HicDZW.MY3jR mY3jR) {
        rtsRj();
        this.xINpNt2d.setMenu(menu, mY3jR);
    }

    @Override // androidx.appcompat.widget.AXWzg4r
    public void setMenuPrepared() {
        rtsRj();
        this.xINpNt2d.setMenuPrepared();
    }

    public void setOverlayMode(boolean z10) {
        this.vskcqLTQ = z10;
    }

    @Override // androidx.appcompat.widget.AXWzg4r
    public void setWindowCallback(Window.Callback callback) {
        rtsRj();
        this.xINpNt2d.setWindowCallback(callback);
    }

    @Override // androidx.appcompat.widget.AXWzg4r
    public void setWindowTitle(CharSequence charSequence) {
        rtsRj();
        this.xINpNt2d.setWindowTitle(charSequence);
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final JmXmcSi uTIfLNK0(View view) {
        if (view instanceof JmXmcSi) {
            return (JmXmcSi) view;
        }
        if (view instanceof Toolbar) {
            return ((Toolbar) view).getWrapper();
        }
        throw new IllegalStateException("Can't make a decor toolbar out of " + view.getClass().getSimpleName());
    }

    public void uYRSwDm() {
        removeCallbacks(this.hPPIn);
        removeCallbacks(this.tEbMphw);
        ViewPropertyAnimator viewPropertyAnimator = this.jac3rpKK;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
    }

    @Override // androidx.appcompat.widget.AXWzg4r
    public boolean zDWsfFRp() {
        rtsRj();
        return this.xINpNt2d.zDWsfFRp();
    }

    public final boolean zPJpxWz() {
        B7egvu.osx7Pl0E(this.tsE7SX, gWHlGdCk, this.sRtu3PUY);
        return !this.sRtu3PUY.equals(mmRtg);
    }

    public ActionBarOverlayLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.vo5p9AUA = 0;
        this.bBHqyf = new Rect();
        this.xnFvJEz = new Rect();
        this.cOkM2 = new Rect();
        this.sRtu3PUY = new Rect();
        this.ytgMq = new Rect();
        this.lw3QOa = new Rect();
        this.qLTwSRg = new Rect();
        this.kEFka3 = new Rect();
        HTDmd hTDmd = HTDmd.aXYSYCVY;
        this.nhkrxQ = hTDmd;
        this.gzG2nSGx = hTDmd;
        this.aunfN = hTDmd;
        this.lxTJQA = hTDmd;
        this.egwiL = new MY3jR();
        this.hPPIn = new AAnYcst();
        this.tEbMphw = new RFQ3AA8();
        yxejkub(context);
        this.vzUOf = new androidx.core.view.AfGFIA(this);
        N1vNRFSd n1vNRFSd = new N1vNRFSd(context);
        this.tsE7SX = n1vNRFSd;
        addView(n1vNRFSd);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    @Override // androidx.core.view.EY5bX
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr, int i12) {
        if (i12 == 0) {
            onNestedPreScroll(view, i10, i11, iArr);
        }
    }

    @Override // androidx.core.view.EY5bX
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13, int i14) {
        if (i14 == 0) {
            onNestedScroll(view, i10, i11, i12, i13);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScrollAccepted(View view, View view2, int i10) {
        this.vzUOf.aXYSYCVY(view, view2, i10);
        this.zigsCJW = getActionBarHideOffset();
        uYRSwDm();
        LNd998w lNd998w = this.c7YX1WU9;
        if (lNd998w != null) {
            lNd998w.zDWsfFRp();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean onStartNestedScroll(View view, View view2, int i10) {
        if ((i10 & 2) == 0 || this.zYD7SXW6.getVisibility() != 0) {
            return false;
        }
        return this.dNE3s;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onStopNestedScroll(View view) {
        if (this.dNE3s && !this.i2VlO) {
            if (this.zigsCJW <= this.zYD7SXW6.getHeight()) {
                jAM6dcNA();
            } else {
                rJCQt16();
            }
        }
        LNd998w lNd998w = this.c7YX1WU9;
        if (lNd998w != null) {
            lNd998w.aXYSYCVY();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedScroll(View view, int i10, int i11, int i12, int i13) {
        int i14 = this.zigsCJW + i11;
        this.zigsCJW = i14;
        setActionBarHideOffset(i14);
    }

    public void setIcon(Drawable drawable) {
        rtsRj();
        this.xINpNt2d.setIcon(drawable);
    }

    public void setShowingForActionMode(boolean z10) {
    }

    public void setUiOptions(int i10) {
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void onNestedPreScroll(View view, int i10, int i11, int[] iArr) {
    }
}
