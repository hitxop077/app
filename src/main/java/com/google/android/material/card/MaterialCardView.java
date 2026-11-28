package com.google.android.material.card;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Checkable;
import androidx.cardview.widget.CardView;
import com.google.android.material.internal.IMpOqqn;
import g13xi.Bv3FS;
import g13xi.RFQ3AA8;
import g13xi.VVpVRy;
import ow27c.AAnYcst;
import q2br1ibc.Gyx10a;
import q2br1ibc.JQAVH;
import q2br1ibc.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MaterialCardView extends CardView implements Checkable, Gyx10a {
    public boolean bBHqyf;
    public boolean ca3iT;
    public final AAnYcst i2VlO;
    public boolean zigsCJW;
    public static final int[] xnFvJEz = {R.attr.state_checkable};
    public static final int[] cOkM2 = {R.attr.state_checked};
    public static final int[] sRtu3PUY = {RFQ3AA8.state_dragged};
    public static final int ytgMq = Bv3FS.Widget_MaterialComponents_CardView;

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
    }

    public MaterialCardView(Context context) {
        this(context, null);
    }

    private RectF getBoundsAsRectF() {
        RectF rectF = new RectF();
        rectF.set(this.i2VlO.q1ORKN().getBounds());
        return rectF;
    }

    public final void dUI84() {
        if (Build.VERSION.SDK_INT > 26) {
            this.i2VlO.qLLw0g();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public ColorStateList getCardBackgroundColor() {
        return this.i2VlO.uTIfLNK0();
    }

    public ColorStateList getCardForegroundColor() {
        return this.i2VlO.uYRSwDm();
    }

    public float getCardViewRadius() {
        return super.getRadius();
    }

    public Drawable getCheckedIcon() {
        return this.i2VlO.yxejkub();
    }

    public int getCheckedIconGravity() {
        return this.i2VlO.mTWLV();
    }

    public int getCheckedIconMargin() {
        return this.i2VlO.rJCQt16();
    }

    public int getCheckedIconSize() {
        return this.i2VlO.jAM6dcNA();
    }

    public ColorStateList getCheckedIconTint() {
        return this.i2VlO.rtsRj();
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingBottom() {
        return this.i2VlO.wtGiK9b().bottom;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingLeft() {
        return this.i2VlO.wtGiK9b().left;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingRight() {
        return this.i2VlO.wtGiK9b().right;
    }

    @Override // androidx.cardview.widget.CardView
    public int getContentPaddingTop() {
        return this.i2VlO.wtGiK9b().top;
    }

    public float getProgress() {
        return this.i2VlO.sMxPLer();
    }

    @Override // androidx.cardview.widget.CardView
    public float getRadius() {
        return this.i2VlO.n84TFkA9();
    }

    public ColorStateList getRippleColor() {
        return this.i2VlO.c1pvtY();
    }

    public SFMiYa getShapeAppearanceModel() {
        return this.i2VlO.eImdmIyv();
    }

    @Deprecated
    public int getStrokeColor() {
        return this.i2VlO.mK94T();
    }

    public ColorStateList getStrokeColorStateList() {
        return this.i2VlO.eTQUrp();
    }

    public int getStrokeWidth() {
        return this.i2VlO.nyeBEo();
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.ca3iT;
    }

    public boolean oZ7qYn() {
        AAnYcst aAnYcst = this.i2VlO;
        return aAnYcst != null && aAnYcst.fk0tr();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.i2VlO.baBvqf();
        JQAVH.osx7Pl0E(this, this.i2VlO.q1ORKN());
    }

    @Override // android.view.ViewGroup, android.view.View
    public int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 3);
        if (oZ7qYn()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, xnFvJEz);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, cOkM2);
        }
        if (rjljd6i()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, sRtu3PUY);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.cardview.widget.CardView");
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.cardview.widget.CardView");
        accessibilityNodeInfo.setCheckable(oZ7qYn());
        accessibilityNodeInfo.setClickable(isClickable());
        accessibilityNodeInfo.setChecked(isChecked());
    }

    @Override // androidx.cardview.widget.CardView, android.widget.FrameLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        this.i2VlO.d3penA(getMeasuredWidth(), getMeasuredHeight());
    }

    public boolean rjljd6i() {
        return this.bBHqyf;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (this.zigsCJW) {
            if (!this.i2VlO.gA0EO()) {
                this.i2VlO.f4bPf(true);
            }
            super.setBackgroundDrawable(drawable);
        }
    }

    public void setBackgroundInternal(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(int i10) {
        this.i2VlO.myMyVU(ColorStateList.valueOf(i10));
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardElevation(float f10) {
        super.setCardElevation(f10);
        this.i2VlO.oFBLnx7();
    }

    public void setCardForegroundColor(ColorStateList colorStateList) {
        this.i2VlO.sgXstV(colorStateList);
    }

    public void setCheckable(boolean z10) {
        this.i2VlO.ydGaB1bU(z10);
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        if (this.ca3iT != z10) {
            toggle();
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        this.i2VlO.sVizei(drawable);
    }

    public void setCheckedIconGravity(int i10) {
        if (this.i2VlO.mTWLV() != i10) {
            this.i2VlO.m7KrVcu(i10);
        }
    }

    public void setCheckedIconMargin(int i10) {
        this.i2VlO.rrOpSI(i10);
    }

    public void setCheckedIconMarginResource(int i10) {
        if (i10 != -1) {
            this.i2VlO.rrOpSI(getResources().getDimensionPixelSize(i10));
        }
    }

    public void setCheckedIconResource(int i10) {
        this.i2VlO.sVizei(epklhjf.MY3jR.aXYSYCVY(getContext(), i10));
    }

    public void setCheckedIconSize(int i10) {
        this.i2VlO.hOK23P5(i10);
    }

    public void setCheckedIconSizeResource(int i10) {
        if (i10 != 0) {
            this.i2VlO.hOK23P5(getResources().getDimensionPixelSize(i10));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        this.i2VlO.yiLiUsMh(colorStateList);
    }

    @Override // android.view.View
    public void setClickable(boolean z10) {
        super.setClickable(z10);
        AAnYcst aAnYcst = this.i2VlO;
        if (aAnYcst != null) {
            aAnYcst.baBvqf();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setContentPadding(int i10, int i11, int i12, int i13) {
        this.i2VlO.oqgjooY(i10, i11, i12, i13);
    }

    public void setDragged(boolean z10) {
        if (this.bBHqyf != z10) {
            this.bBHqyf = z10;
            refreshDrawableState();
            dUI84();
            invalidate();
        }
    }

    @Override // androidx.cardview.widget.CardView
    public void setMaxCardElevation(float f10) {
        super.setMaxCardElevation(f10);
        this.i2VlO.supclA();
    }

    @Override // androidx.cardview.widget.CardView
    public void setPreventCornerOverlap(boolean z10) {
        super.setPreventCornerOverlap(z10);
        this.i2VlO.supclA();
        this.i2VlO.zlPyDfl();
    }

    public void setProgress(float f10) {
        this.i2VlO.bzHsCEa(f10);
    }

    @Override // androidx.cardview.widget.CardView
    public void setRadius(float f10) {
        super.setRadius(f10);
        this.i2VlO.gOqrBax(f10);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        this.i2VlO.jNLC3lHE(colorStateList);
    }

    public void setRippleColorResource(int i10) {
        this.i2VlO.jNLC3lHE(epklhjf.MY3jR.eszJ2B0a(getContext(), i10));
    }

    @Override // q2br1ibc.Gyx10a
    public void setShapeAppearanceModel(SFMiYa sFMiYa) {
        setClipToOutline(sFMiYa.n84TFkA9(getBoundsAsRectF()));
        this.i2VlO.kOOHmYh(sFMiYa);
    }

    public void setStrokeColor(int i10) {
        setStrokeColor(ColorStateList.valueOf(i10));
    }

    public void setStrokeWidth(int i10) {
        this.i2VlO.akPTh9t(i10);
        invalidate();
    }

    @Override // androidx.cardview.widget.CardView
    public void setUseCompatPadding(boolean z10) {
        super.setUseCompatPadding(z10);
        this.i2VlO.supclA();
        this.i2VlO.zlPyDfl();
    }

    @Override // android.widget.Checkable
    public void toggle() {
        if (oZ7qYn() && isEnabled()) {
            this.ca3iT = !this.ca3iT;
            refreshDrawableState();
            dUI84();
            this.i2VlO.fIz14cTt(this.ca3iT, true);
        }
    }

    public void zPJpxWz(int i10, int i11, int i12, int i13) {
        super.setContentPadding(i10, i11, i12, i13);
    }

    public MaterialCardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, RFQ3AA8.materialCardViewStyle);
    }

    @Override // androidx.cardview.widget.CardView
    public void setCardBackgroundColor(ColorStateList colorStateList) {
        this.i2VlO.myMyVU(colorStateList);
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        this.i2VlO.wZvYQ(colorStateList);
        invalidate();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialCardView(Context context, AttributeSet attributeSet, int i10) {
        int i11 = ytgMq;
        super(v8wlk89.MY3jR.eLbhX59K(context, attributeSet, i10, i11), attributeSet, i10);
        this.ca3iT = false;
        this.bBHqyf = false;
        this.zigsCJW = true;
        TypedArray typedArrayRjljd6i = IMpOqqn.rjljd6i(getContext(), attributeSet, VVpVRy.MaterialCardView, i10, i11, new int[0]);
        AAnYcst aAnYcst = new AAnYcst(this, attributeSet, i10, i11);
        this.i2VlO = aAnYcst;
        aAnYcst.myMyVU(super.getCardBackgroundColor());
        aAnYcst.oqgjooY(super.getContentPaddingLeft(), super.getContentPaddingTop(), super.getContentPaddingRight(), super.getContentPaddingBottom());
        aAnYcst.ceTXybVl(typedArrayRjljd6i);
        typedArrayRjljd6i.recycle();
    }

    public void setOnCheckedChangeListener(MY3jR mY3jR) {
    }
}
