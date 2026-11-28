package com.google.android.material.floatingactionbutton;

import android.animation.Animator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.widget.Lx1jI;
import androidx.appcompat.widget.W7Cnq5;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.B7egvu;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.internal.IMpOqqn;
import com.google.android.material.internal.VisibilityAwareImageButton;
import com.google.android.material.internal.ZKBAd;
import com.google.android.material.stateful.ExtendableSavedState;
import dkax3h0.GU39Hcg;
import g13xi.Bv3FS;
import g13xi.N1vNRFSd;
import g13xi.VVpVRy;
import java.util.List;
import q2br1ibc.Gyx10a;
import q2br1ibc.SFMiYa;
import wodoxfe.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class FloatingActionButton extends VisibilityAwareImageButton implements t0zq810x.MY3jR, Gyx10a, CoordinatorLayout.AttachedBehavior {
    public static final int lw3QOa = Bv3FS.Widget_Design_FloatingActionButton;
    public final Rect bBHqyf;
    public final Lx1jI cOkM2;
    public boolean ca3iT;
    public int dNE3s;
    public ColorStateList fdmP9GD;
    public PorterDuff.Mode gmzPK;
    public int i2VlO;
    public int pz7TsV;
    public final t0zq810x.AAnYcst sRtu3PUY;
    public ColorStateList vo5p9AUA;
    public int vskcqLTQ;
    public PorterDuff.Mode xINpNt2d;
    public final Rect xnFvJEz;
    public com.google.android.material.floatingactionbutton.MY3jR ytgMq;
    public ColorStateList zYD7SXW6;
    public int zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public static class Behavior extends BaseBehavior<FloatingActionButton> {
        public Behavior() {
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* JADX INFO: renamed from: eszJ2B0a */
        public /* bridge */ /* synthetic */ boolean getInsetDodgeRect(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, Rect rect) {
            return super.getInsetDodgeRect(coordinatorLayout, floatingActionButton, rect);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* JADX INFO: renamed from: ivfTYNl */
        public /* bridge */ /* synthetic */ boolean onLayoutChild(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, int i10) {
            return super.onLayoutChild(coordinatorLayout, floatingActionButton, i10);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public /* bridge */ /* synthetic */ void onAttachedToLayoutParams(CoordinatorLayout.LayoutParams layoutParams) {
            super.onAttachedToLayoutParams(layoutParams);
        }

        @Override // com.google.android.material.floatingactionbutton.FloatingActionButton.BaseBehavior
        /* JADX INFO: renamed from: zDWsfFRp */
        public /* bridge */ /* synthetic */ boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, View view) {
            return super.onDependentViewChanged(coordinatorLayout, floatingActionButton, view);
        }

        public Behavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements com.google.android.material.floatingactionbutton.MY3jR.JQAVH {
        public final dkax3h0.Lx1jI eszJ2B0a;

        public LNd998w(dkax3h0.Lx1jI lx1jI) {
            this.eszJ2B0a = lx1jI;
        }

        @Override // com.google.android.material.floatingactionbutton.MY3jR.JQAVH
        public void aXYSYCVY() {
            this.eszJ2B0a.aXYSYCVY(FloatingActionButton.this);
        }

        public boolean equals(Object obj) {
            return (obj instanceof LNd998w) && ((LNd998w) obj).eszJ2B0a.equals(this.eszJ2B0a);
        }

        @Override // com.google.android.material.floatingactionbutton.MY3jR.JQAVH
        public void eszJ2B0a() {
            this.eszJ2B0a.eszJ2B0a(FloatingActionButton.this);
        }

        public int hashCode() {
            return this.eszJ2B0a.hashCode();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements com.google.android.material.floatingactionbutton.MY3jR.Lx1jI {
        public final /* synthetic */ AAnYcst eszJ2B0a;

        public MY3jR(AAnYcst aAnYcst) {
            this.eszJ2B0a = aAnYcst;
        }

        @Override // com.google.android.material.floatingactionbutton.MY3jR.Lx1jI
        public void aXYSYCVY() {
            this.eszJ2B0a.eszJ2B0a(FloatingActionButton.this);
        }

        @Override // com.google.android.material.floatingactionbutton.MY3jR.Lx1jI
        public void eszJ2B0a() {
            this.eszJ2B0a.aXYSYCVY(FloatingActionButton.this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements kpiek4.AAnYcst {
        public RFQ3AA8() {
        }

        @Override // kpiek4.AAnYcst
        public void aXYSYCVY(int i10, int i11, int i12, int i13) {
            FloatingActionButton.this.bBHqyf.set(i10, i11, i12, i13);
            FloatingActionButton floatingActionButton = FloatingActionButton.this;
            floatingActionButton.setPadding(i10 + floatingActionButton.i2VlO, i11 + FloatingActionButton.this.i2VlO, i12 + FloatingActionButton.this.i2VlO, i13 + FloatingActionButton.this.i2VlO);
        }

        @Override // kpiek4.AAnYcst
        public boolean eLbhX59K() {
            return FloatingActionButton.this.ca3iT;
        }

        @Override // kpiek4.AAnYcst
        public void eszJ2B0a(Drawable drawable) {
            if (drawable != null) {
                FloatingActionButton.super.setBackgroundDrawable(drawable);
            }
        }
    }

    public FloatingActionButton(Context context) {
        this(context, null);
    }

    private com.google.android.material.floatingactionbutton.MY3jR getImpl() {
        if (this.ytgMq == null) {
            this.ytgMq = oZ7qYn();
        }
        return this.ytgMq;
    }

    public void dUI84(dkax3h0.Lx1jI lx1jI) {
        getImpl().dUI84(new LNd998w(lx1jI));
    }

    @Override // android.widget.ImageView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        getImpl().gA0EO(getDrawableState());
    }

    @Override // t0zq810x.MY3jR
    public boolean eszJ2B0a() {
        return this.sRtu3PUY.eLbhX59K();
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return this.vo5p9AUA;
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return this.gmzPK;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.AttachedBehavior
    public CoordinatorLayout.Behavior<FloatingActionButton> getBehavior() {
        return new Behavior();
    }

    public float getCompatElevation() {
        return getImpl().uTIfLNK0();
    }

    public float getCompatHoveredFocusedTranslationZ() {
        return getImpl().mTWLV();
    }

    public float getCompatPressedTranslationZ() {
        return getImpl().rtsRj();
    }

    public Drawable getContentBackground() {
        return getImpl().q1ORKN();
    }

    public int getCustomSize() {
        return this.dNE3s;
    }

    public int getExpandedComponentIdHint() {
        return this.sRtu3PUY.aXYSYCVY();
    }

    public GU39Hcg getHideMotionSpec() {
        return getImpl().yxejkub();
    }

    @Deprecated
    public int getRippleColor() {
        ColorStateList colorStateList = this.fdmP9GD;
        if (colorStateList != null) {
            return colorStateList.getDefaultColor();
        }
        return 0;
    }

    public ColorStateList getRippleColorStateList() {
        return this.fdmP9GD;
    }

    public SFMiYa getShapeAppearanceModel() {
        return (SFMiYa) HicDZW.dUI84(getImpl().oyaOvpOs());
    }

    public GU39Hcg getShowMotionSpec() {
        return getImpl().n84TFkA9();
    }

    public int getSize() {
        return this.pz7TsV;
    }

    public int getSizeDimension() {
        return qLLw0g(this.pz7TsV);
    }

    public ColorStateList getSupportBackgroundTintList() {
        return getBackgroundTintList();
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return getBackgroundTintMode();
    }

    public ColorStateList getSupportImageTintList() {
        return this.zYD7SXW6;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        return this.xINpNt2d;
    }

    public boolean getUseCompatPadding() {
        return this.ca3iT;
    }

    public void ivfTYNl(Animator.AnimatorListener animatorListener) {
        getImpl().ivfTYNl(animatorListener);
    }

    public final void jAM6dcNA() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        ColorStateList colorStateList = this.zYD7SXW6;
        if (colorStateList == null) {
            kvnq9ju.MY3jR.eLbhX59K(drawable);
            return;
        }
        int colorForState = colorStateList.getColorForState(getDrawableState(), 0);
        PorterDuff.Mode mode = this.xINpNt2d;
        if (mode == null) {
            mode = PorterDuff.Mode.SRC_IN;
        }
        drawable.mutate().setColorFilter(W7Cnq5.ivfTYNl(colorForState, mode));
    }

    @Override // android.widget.ImageView, android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        getImpl().eTQUrp();
    }

    public boolean mTWLV() {
        return getImpl().mK94T();
    }

    public final com.google.android.material.floatingactionbutton.MY3jR.Lx1jI n84TFkA9(AAnYcst aAnYcst) {
        if (aAnYcst == null) {
            return null;
        }
        return new MY3jR(aAnYcst);
    }

    public final com.google.android.material.floatingactionbutton.MY3jR oZ7qYn() {
        return new zsk6x03x.LNd998w(this, new RFQ3AA8());
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getImpl().nyeBEo();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getImpl().jdF33N();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i10, int i11) {
        int sizeDimension = getSizeDimension();
        this.i2VlO = (sizeDimension - this.zigsCJW) / 2;
        getImpl().baBvqf();
        int iMin = Math.min(View.resolveSize(sizeDimension, i10), View.resolveSize(sizeDimension, i11));
        Rect rect = this.bBHqyf;
        setMeasuredDimension(rect.left + iMin + rect.right, iMin + rect.top + rect.bottom);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof ExtendableSavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ExtendableSavedState extendableSavedState = (ExtendableSavedState) parcelable;
        super.onRestoreInstanceState(extendableSavedState.getSuperState());
        this.sRtu3PUY.zDWsfFRp((Bundle) HicDZW.dUI84((Bundle) extendableSavedState.njNibPNp.get("expandableWidgetHelper")));
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState();
        if (parcelableOnSaveInstanceState == null) {
            parcelableOnSaveInstanceState = new Bundle();
        }
        ExtendableSavedState extendableSavedState = new ExtendableSavedState(parcelableOnSaveInstanceState);
        extendableSavedState.njNibPNp.put("expandableWidgetHelper", this.sRtu3PUY.ivfTYNl());
        return extendableSavedState;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            q1ORKN(this.xnFvJEz);
            if (!this.xnFvJEz.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                return false;
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public void osx7Pl0E(Animator.AnimatorListener animatorListener) {
        getImpl().osx7Pl0E(animatorListener);
    }

    public void oyaOvpOs(AAnYcst aAnYcst, boolean z10) {
        getImpl().htsFy(n84TFkA9(aAnYcst), z10);
    }

    public final void q1ORKN(Rect rect) {
        zPJpxWz(rect);
        int i10 = -this.ytgMq.bsO5Vo();
        rect.inset(i10, i10);
    }

    public final int qLLw0g(int i10) {
        int i11 = this.dNE3s;
        if (i11 != 0) {
            return i11;
        }
        Resources resources = getResources();
        if (i10 != -1) {
            return i10 != 1 ? resources.getDimensionPixelSize(N1vNRFSd.design_fab_size_normal) : resources.getDimensionPixelSize(N1vNRFSd.design_fab_size_mini);
        }
        return Math.max(resources.getConfiguration().screenWidthDp, resources.getConfiguration().screenHeightDp) < 470 ? qLLw0g(1) : qLLw0g(0);
    }

    public final void rJCQt16(Rect rect) {
        int i10 = rect.left;
        Rect rect2 = this.bBHqyf;
        rect.left = i10 + rect2.left;
        rect.top += rect2.top;
        rect.right -= rect2.right;
        rect.bottom -= rect2.bottom;
    }

    public boolean rjljd6i(Rect rect) {
        if (!B7egvu.yiLiUsMh(this)) {
            return false;
        }
        rect.set(0, 0, getWidth(), getHeight());
        rJCQt16(rect);
        return true;
    }

    public void rtsRj(AAnYcst aAnYcst) {
        oyaOvpOs(aAnYcst, true);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        if (this.vo5p9AUA != colorStateList) {
            this.vo5p9AUA = colorStateList;
            getImpl().myMyVU(colorStateList);
        }
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        if (this.gmzPK != mode) {
            this.gmzPK = mode;
            getImpl().sgXstV(mode);
        }
    }

    public void setCompatElevation(float f10) {
        getImpl().ydGaB1bU(f10);
    }

    public void setCompatElevationResource(int i10) {
        setCompatElevation(getResources().getDimension(i10));
    }

    public void setCompatHoveredFocusedTranslationZ(float f10) {
        getImpl().sVizei(f10);
    }

    public void setCompatHoveredFocusedTranslationZResource(int i10) {
        setCompatHoveredFocusedTranslationZ(getResources().getDimension(i10));
    }

    public void setCompatPressedTranslationZ(float f10) {
        getImpl().yiLiUsMh(f10);
    }

    public void setCompatPressedTranslationZResource(int i10) {
        setCompatPressedTranslationZ(getResources().getDimension(i10));
    }

    public void setCustomSize(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("Custom size must be non-negative");
        }
        if (i10 != this.dNE3s) {
            this.dNE3s = i10;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        getImpl().zlPyDfl(f10);
    }

    public void setEnsureMinTouchTargetSize(boolean z10) {
        if (z10 != getImpl().uYRSwDm()) {
            getImpl().aNB31q(z10);
            requestLayout();
        }
    }

    public void setExpandedComponentIdHint(int i10) {
        this.sRtu3PUY.osx7Pl0E(i10);
    }

    public void setHideMotionSpec(GU39Hcg gU39Hcg) {
        getImpl().fIz14cTt(gU39Hcg);
    }

    public void setHideMotionSpecResource(int i10) {
        setHideMotionSpec(GU39Hcg.zDWsfFRp(getContext(), i10));
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (getDrawable() != drawable) {
            super.setImageDrawable(drawable);
            getImpl().pXVfQS();
            if (this.zYD7SXW6 != null) {
                jAM6dcNA();
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i10) {
        this.cOkM2.rjljd6i(i10);
        jAM6dcNA();
    }

    public void setMaxImageSize(int i10) {
        this.zigsCJW = i10;
        getImpl().rrOpSI(i10);
    }

    public void setRippleColor(int i10) {
        setRippleColor(ColorStateList.valueOf(i10));
    }

    @Override // android.view.View
    public void setScaleX(float f10) {
        super.setScaleX(f10);
        getImpl().ceTXybVl();
    }

    @Override // android.view.View
    public void setScaleY(float f10) {
        super.setScaleY(f10);
        getImpl().ceTXybVl();
    }

    public void setShadowPaddingEnabled(boolean z10) {
        getImpl().bzHsCEa(z10);
    }

    @Override // q2br1ibc.Gyx10a
    public void setShapeAppearanceModel(SFMiYa sFMiYa) {
        getImpl().jNLC3lHE(sFMiYa);
    }

    public void setShowMotionSpec(GU39Hcg gU39Hcg) {
        getImpl().kOOHmYh(gU39Hcg);
    }

    public void setShowMotionSpecResource(int i10) {
        setShowMotionSpec(GU39Hcg.zDWsfFRp(getContext(), i10));
    }

    public void setSize(int i10) {
        this.dNE3s = 0;
        if (i10 != this.pz7TsV) {
            this.pz7TsV = i10;
            requestLayout();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        setBackgroundTintList(colorStateList);
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        setBackgroundTintMode(mode);
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        if (this.zYD7SXW6 != colorStateList) {
            this.zYD7SXW6 = colorStateList;
            jAM6dcNA();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        if (this.xINpNt2d != mode) {
            this.xINpNt2d = mode;
            jAM6dcNA();
        }
    }

    @Override // android.view.View
    public void setTranslationX(float f10) {
        super.setTranslationX(f10);
        getImpl().d3penA();
    }

    @Override // android.view.View
    public void setTranslationY(float f10) {
        super.setTranslationY(f10);
        getImpl().d3penA();
    }

    @Override // android.view.View
    public void setTranslationZ(float f10) {
        super.setTranslationZ(f10);
        getImpl().d3penA();
    }

    public void setUseCompatPadding(boolean z10) {
        if (this.ca3iT != z10) {
            this.ca3iT = z10;
            getImpl().wtGiK9b();
        }
    }

    @Override // com.google.android.material.internal.VisibilityAwareImageButton, android.widget.ImageView, android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
    }

    public void uTIfLNK0(AAnYcst aAnYcst) {
        uYRSwDm(aAnYcst, true);
    }

    public void uYRSwDm(AAnYcst aAnYcst, boolean z10) {
        getImpl().sMxPLer(n84TFkA9(aAnYcst), z10);
    }

    public boolean yxejkub() {
        return getImpl().eImdmIyv();
    }

    public void zPJpxWz(Rect rect) {
        rect.set(0, 0, getMeasuredWidth(), getMeasuredHeight());
        rJCQt16(rect);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class BaseBehavior<T extends FloatingActionButton> extends CoordinatorLayout.Behavior<T> {
        public boolean gmzPK;
        public Rect njNibPNp;
        public AAnYcst vo5p9AUA;

        public BaseBehavior() {
            this.gmzPK = true;
        }

        private static boolean aXYSYCVY(View view) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof CoordinatorLayout.LayoutParams) {
                return ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior() instanceof BottomSheetBehavior;
            }
            return false;
        }

        public final boolean dUI84(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, FloatingActionButton floatingActionButton) {
            if (!osx7Pl0E(appBarLayout, floatingActionButton)) {
                return false;
            }
            if (this.njNibPNp == null) {
                this.njNibPNp = new Rect();
            }
            Rect rect = this.njNibPNp;
            com.google.android.material.internal.LNd998w.eszJ2B0a(coordinatorLayout, appBarLayout, rect);
            if (rect.bottom <= appBarLayout.getMinimumHeightForVisibleOverlappingContent()) {
                floatingActionButton.uYRSwDm(this.vo5p9AUA, false);
                return true;
            }
            floatingActionButton.oyaOvpOs(this.vo5p9AUA, false);
            return true;
        }

        public final void eLbhX59K(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton) {
            int i10;
            Rect rect = floatingActionButton.bBHqyf;
            if (rect == null || rect.centerX() <= 0 || rect.centerY() <= 0) {
                return;
            }
            CoordinatorLayout.LayoutParams layoutParams = (CoordinatorLayout.LayoutParams) floatingActionButton.getLayoutParams();
            int i11 = 0;
            if (floatingActionButton.getRight() >= coordinatorLayout.getWidth() - ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin) {
                i10 = rect.right;
            } else {
                i10 = floatingActionButton.getLeft() <= ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin ? -rect.left : 0;
            }
            if (floatingActionButton.getBottom() >= coordinatorLayout.getHeight() - ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) {
                i11 = rect.bottom;
            } else if (floatingActionButton.getTop() <= ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) {
                i11 = -rect.top;
            }
            if (i11 != 0) {
                B7egvu.akPTh9t(floatingActionButton, i11);
            }
            if (i10 != 0) {
                B7egvu.wZvYQ(floatingActionButton, i10);
            }
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public boolean getInsetDodgeRect(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, Rect rect) {
            Rect rect2 = floatingActionButton.bBHqyf;
            rect.set(floatingActionButton.getLeft() + rect2.left, floatingActionButton.getTop() + rect2.top, floatingActionButton.getRight() - rect2.right, floatingActionButton.getBottom() - rect2.bottom);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
        public boolean onLayoutChild(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, int i10) {
            List<View> dependencies = coordinatorLayout.getDependencies(floatingActionButton);
            int size = dependencies.size();
            for (int i11 = 0; i11 < size; i11++) {
                View view = dependencies.get(i11);
                if (!(view instanceof AppBarLayout)) {
                    if (aXYSYCVY(view) && oZ7qYn(view, floatingActionButton)) {
                        break;
                    }
                } else {
                    if (dUI84(coordinatorLayout, (AppBarLayout) view, floatingActionButton)) {
                        break;
                    }
                }
            }
            coordinatorLayout.onLayoutChild(floatingActionButton, i10);
            eLbhX59K(coordinatorLayout, floatingActionButton);
            return true;
        }

        public final boolean oZ7qYn(View view, FloatingActionButton floatingActionButton) {
            if (!osx7Pl0E(view, floatingActionButton)) {
                return false;
            }
            if (view.getTop() < (floatingActionButton.getHeight() / 2) + ((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.LayoutParams) floatingActionButton.getLayoutParams())).topMargin) {
                floatingActionButton.uYRSwDm(this.vo5p9AUA, false);
                return true;
            }
            floatingActionButton.oyaOvpOs(this.vo5p9AUA, false);
            return true;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        public void onAttachedToLayoutParams(CoordinatorLayout.LayoutParams layoutParams) {
            if (layoutParams.dodgeInsetEdges == 0) {
                layoutParams.dodgeInsetEdges = 80;
            }
        }

        public final boolean osx7Pl0E(View view, FloatingActionButton floatingActionButton) {
            return this.gmzPK && ((CoordinatorLayout.LayoutParams) floatingActionButton.getLayoutParams()).getAnchorId() == view.getId() && floatingActionButton.getUserSetVisibility() == 0;
        }

        @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
        /* JADX INFO: renamed from: zDWsfFRp, reason: merged with bridge method [inline-methods] */
        public boolean onDependentViewChanged(CoordinatorLayout coordinatorLayout, FloatingActionButton floatingActionButton, View view) {
            if (view instanceof AppBarLayout) {
                dUI84(coordinatorLayout, (AppBarLayout) view, floatingActionButton);
                return false;
            }
            if (!aXYSYCVY(view)) {
                return false;
            }
            oZ7qYn(view, floatingActionButton);
            return false;
        }

        public BaseBehavior(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, VVpVRy.FloatingActionButton_Behavior_Layout);
            this.gmzPK = typedArrayObtainStyledAttributes.getBoolean(VVpVRy.FloatingActionButton_Behavior_Layout_behavior_autoHide, true);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public FloatingActionButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, g13xi.RFQ3AA8.floatingActionButtonStyle);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (this.fdmP9GD != colorStateList) {
            this.fdmP9GD = colorStateList;
            getImpl().gOqrBax(this.fdmP9GD);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FloatingActionButton(Context context, AttributeSet attributeSet, int i10) {
        int i11 = lw3QOa;
        super(v8wlk89.MY3jR.eLbhX59K(context, attributeSet, i10, i11), attributeSet, i10);
        this.bBHqyf = new Rect();
        this.xnFvJEz = new Rect();
        Context context2 = getContext();
        TypedArray typedArrayRjljd6i = IMpOqqn.rjljd6i(context2, attributeSet, VVpVRy.FloatingActionButton, i10, i11, new int[0]);
        this.vo5p9AUA = qphrm.RFQ3AA8.eszJ2B0a(context2, typedArrayRjljd6i, VVpVRy.FloatingActionButton_backgroundTint);
        this.gmzPK = ZKBAd.mTWLV(typedArrayRjljd6i.getInt(VVpVRy.FloatingActionButton_backgroundTintMode, -1), null);
        this.fdmP9GD = qphrm.RFQ3AA8.eszJ2B0a(context2, typedArrayRjljd6i, VVpVRy.FloatingActionButton_rippleColor);
        this.pz7TsV = typedArrayRjljd6i.getInt(VVpVRy.FloatingActionButton_fabSize, -1);
        this.dNE3s = typedArrayRjljd6i.getDimensionPixelSize(VVpVRy.FloatingActionButton_fabCustomSize, 0);
        this.vskcqLTQ = typedArrayRjljd6i.getDimensionPixelSize(VVpVRy.FloatingActionButton_borderWidth, 0);
        float dimension = typedArrayRjljd6i.getDimension(VVpVRy.FloatingActionButton_elevation, 0.0f);
        float dimension2 = typedArrayRjljd6i.getDimension(VVpVRy.FloatingActionButton_hoveredFocusedTranslationZ, 0.0f);
        float dimension3 = typedArrayRjljd6i.getDimension(VVpVRy.FloatingActionButton_pressedTranslationZ, 0.0f);
        this.ca3iT = typedArrayRjljd6i.getBoolean(VVpVRy.FloatingActionButton_useCompatPadding, false);
        int dimensionPixelSize = getResources().getDimensionPixelSize(N1vNRFSd.mtrl_fab_min_touch_target);
        setMaxImageSize(typedArrayRjljd6i.getDimensionPixelSize(VVpVRy.FloatingActionButton_maxImageSize, 0));
        GU39Hcg gU39HcgELbhX59K = GU39Hcg.eLbhX59K(context2, typedArrayRjljd6i, VVpVRy.FloatingActionButton_showMotionSpec);
        GU39Hcg gU39HcgELbhX59K2 = GU39Hcg.eLbhX59K(context2, typedArrayRjljd6i, VVpVRy.FloatingActionButton_hideMotionSpec);
        SFMiYa sFMiYaUTIfLNK0 = SFMiYa.dUI84(context2, attributeSet, i10, i11, SFMiYa.uTIfLNK0).uTIfLNK0();
        boolean z10 = typedArrayRjljd6i.getBoolean(VVpVRy.FloatingActionButton_ensureMinTouchTargetSize, false);
        setEnabled(typedArrayRjljd6i.getBoolean(VVpVRy.FloatingActionButton_android_enabled, true));
        typedArrayRjljd6i.recycle();
        Lx1jI lx1jI = new Lx1jI(this);
        this.cOkM2 = lx1jI;
        lx1jI.dUI84(attributeSet, i10);
        this.sRtu3PUY = new t0zq810x.AAnYcst(this);
        getImpl().jNLC3lHE(sFMiYaUTIfLNK0);
        getImpl().c1pvtY(this.vo5p9AUA, this.gmzPK, this.fdmP9GD, this.vskcqLTQ);
        getImpl().hOK23P5(dimensionPixelSize);
        getImpl().ydGaB1bU(dimension);
        getImpl().sVizei(dimension2);
        getImpl().yiLiUsMh(dimension3);
        getImpl().kOOHmYh(gU39HcgELbhX59K);
        getImpl().fIz14cTt(gU39HcgELbhX59K2);
        getImpl().aNB31q(z10);
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class AAnYcst {
        public void aXYSYCVY(FloatingActionButton floatingActionButton) {
        }

        public void eszJ2B0a(FloatingActionButton floatingActionButton) {
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
    }
}
