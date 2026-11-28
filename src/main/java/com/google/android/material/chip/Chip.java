package com.google.android.material.chip;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.core.view.B7egvu;
import com.google.android.material.chip.Chip;
import com.google.android.material.internal.IMpOqqn;
import com.google.android.material.internal.JQAVH;
import com.google.android.material.internal.ZKBAd;
import dkax3h0.GU39Hcg;
import g13xi.Bv3FS;
import g13xi.Lx1jI;
import g13xi.VVpVRy;
import java.util.List;
import n61oxo9k.LksRT6;
import q2br1ibc.Gyx10a;
import q2br1ibc.SFMiYa;
import qphrm.LNd998w;
import qphrm.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class Chip extends AppCompatCheckBox implements com.google.android.material.chip.MY3jR.InterfaceC0852MY3jR, Gyx10a, JQAVH {
    public final XbU7b aunfN;
    public boolean bBHqyf;
    public boolean cOkM2;
    public boolean ca3iT;
    public CompoundButton.OnCheckedChangeListener dNE3s;
    public InsetDrawable fdmP9GD;
    public final RectF gzG2nSGx;
    public JQAVH.MY3jR i2VlO;
    public boolean kEFka3;
    public CharSequence lw3QOa;
    public final Rect nhkrxQ;
    public View.OnClickListener pz7TsV;
    public final RFQ3AA8 qLTwSRg;
    public int sRtu3PUY;
    public RippleDrawable vskcqLTQ;
    public com.google.android.material.chip.MY3jR xINpNt2d;
    public boolean xnFvJEz;
    public int ytgMq;
    public boolean zigsCJW;
    public static final int lxTJQA = Bv3FS.Widget_MaterialComponents_Chip_Action;
    public static final Rect c7YX1WU9 = new Rect();
    public static final int[] unpHX = {R.attr.state_selected};
    public static final int[] jac3rpKK = {R.attr.state_checkable};

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends ViewOutlineProvider {
        public AAnYcst() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            if (Chip.this.xINpNt2d != null) {
                Chip.this.xINpNt2d.getOutline(outline);
            } else {
                outline.setAlpha(0.0f);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends l3ox0gl.MY3jR {
        public RFQ3AA8(Chip chip) {
            super(chip);
        }

        @Override // l3ox0gl.MY3jR
        public boolean eTQUrp(int i10, int i11, Bundle bundle) {
            if (i11 != 16) {
                return false;
            }
            if (i10 == 0) {
                return Chip.this.performClick();
            }
            if (i10 == 1) {
                return Chip.this.oyaOvpOs();
            }
            return false;
        }

        @Override // l3ox0gl.MY3jR
        public void fk0tr(int i10, boolean z10) {
            if (i10 == 1) {
                Chip.this.xnFvJEz = z10;
                Chip.this.refreshDrawableState();
            }
        }

        @Override // l3ox0gl.MY3jR
        public void gA0EO(int i10, LksRT6 lksRT6) {
            if (i10 != 1) {
                lksRT6.pv6OM("");
                lksRT6.zgyCN88q(Chip.c7YX1WU9);
                return;
            }
            CharSequence closeIconContentDescription = Chip.this.getCloseIconContentDescription();
            if (closeIconContentDescription != null) {
                lksRT6.pv6OM(closeIconContentDescription);
            } else {
                CharSequence text = Chip.this.getText();
                lksRT6.pv6OM(Chip.this.getContext().getString(Lx1jI.mtrl_chip_close_icon_content_description, TextUtils.isEmpty(text) ? "" : text).trim());
            }
            lksRT6.zgyCN88q(Chip.this.getCloseIconTouchBoundsInt());
            lksRT6.aXYSYCVY(LksRT6.MY3jR.rjljd6i);
            lksRT6.gGesuy64(Chip.this.isEnabled());
        }

        @Override // l3ox0gl.MY3jR
        public void jAM6dcNA(List list) {
            list.add(0);
            if (Chip.this.uYRSwDm() && Chip.this.rtsRj() && Chip.this.pz7TsV != null) {
                list.add(1);
            }
        }

        @Override // l3ox0gl.MY3jR
        public void jdF33N(LksRT6 lksRT6) {
            lksRT6.k1RnCK1W(Chip.this.jAM6dcNA());
            lksRT6.u4hrVG5i(Chip.this.isClickable());
            lksRT6.cNOKsX(Chip.this.getAccessibilityClassName());
            lksRT6.fDw2PHn(Chip.this.getText());
        }

        @Override // l3ox0gl.MY3jR
        public int rJCQt16(float f10, float f11) {
            return (Chip.this.uYRSwDm() && Chip.this.getCloseIconTouchBounds().contains(f10, f11)) ? 1 : 0;
        }
    }

    public Chip(Context context) {
        this(context, null);
    }

    public static /* synthetic */ void aXYSYCVY(Chip chip, CompoundButton compoundButton, boolean z10) {
        JQAVH.MY3jR mY3jR = chip.i2VlO;
        if (mY3jR != null) {
            mY3jR.eszJ2B0a(chip, z10);
        }
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener = chip.dNE3s;
        if (onCheckedChangeListener != null) {
            onCheckedChangeListener.onCheckedChanged(compoundButton, z10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RectF getCloseIconTouchBounds() {
        this.gzG2nSGx.setEmpty();
        if (uYRSwDm() && this.pz7TsV != null) {
            this.xINpNt2d.bYzRfh(this.gzG2nSGx);
        }
        return this.gzG2nSGx;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        this.nhkrxQ.set((int) closeIconTouchBounds.left, (int) closeIconTouchBounds.top, (int) closeIconTouchBounds.right, (int) closeIconTouchBounds.bottom);
        return this.nhkrxQ;
    }

    private LNd998w getTextAppearance() {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            return mY3jR.iqeJCB();
        }
        return null;
    }

    private void setCloseIconHovered(boolean z10) {
        if (this.bBHqyf != z10) {
            this.bBHqyf = z10;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z10) {
        if (this.ca3iT != z10) {
            this.ca3iT = z10;
            refreshDrawableState();
        }
    }

    public boolean bsO5Vo() {
        return this.cOkM2;
    }

    public final void c1pvtY() {
        if (uYRSwDm() && rtsRj() && this.pz7TsV != null) {
            B7egvu.iQPti(this, this.qLTwSRg);
            this.kEFka3 = true;
        } else {
            B7egvu.iQPti(this, null);
            this.kEFka3 = false;
        }
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (this.kEFka3) {
            return this.qLTwSRg.qLLw0g(motionEvent) || super.dispatchHoverEvent(motionEvent);
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.kEFka3) {
            return super.dispatchKeyEvent(keyEvent);
        }
        if (!this.qLTwSRg.q1ORKN(keyEvent) || this.qLTwSRg.mTWLV() == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if ((mY3jR == null || !mY3jR.tLvuDX9()) ? false : this.xINpNt2d.uGNMI(qLLw0g())) {
            invalidate();
        }
    }

    public final void eImdmIyv() {
        if (zmj5nmx.AAnYcst.eszJ2B0a) {
            mK94T();
            return;
        }
        this.xINpNt2d.rjEcYLh(true);
        B7egvu.ax4dV(this, getBackgroundDrawable());
        eTQUrp();
        uTIfLNK0();
    }

    public final void eTQUrp() {
        com.google.android.material.chip.MY3jR mY3jR;
        if (TextUtils.isEmpty(getText()) || (mY3jR = this.xINpNt2d) == null) {
            return;
        }
        int iH50zL1N = (int) (mY3jR.h50zL1N() + this.xINpNt2d.yRR2N() + this.xINpNt2d.pIeOLUO0());
        int iElpzZmY = (int) (this.xINpNt2d.elpzZmY() + this.xINpNt2d.tF6en9aP() + this.xINpNt2d.zgyCN88q());
        if (this.fdmP9GD != null) {
            Rect rect = new Rect();
            this.fdmP9GD.getPadding(rect);
            iElpzZmY += rect.left;
            iH50zL1N += rect.right;
        }
        B7egvu.gGesuy64(this, iElpzZmY, getPaddingTop(), iH50zL1N, getPaddingBottom());
    }

    @Override // com.google.android.material.chip.MY3jR.InterfaceC0852MY3jR
    public void eszJ2B0a() {
        q1ORKN(this.ytgMq);
        requestLayout();
        invalidateOutline();
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.lw3QOa)) {
            return this.lw3QOa;
        }
        if (!jAM6dcNA()) {
            return isClickable() ? "android.widget.Button" : "android.view.View";
        }
        ViewParent parent = getParent();
        return ((parent instanceof ChipGroup) && ((ChipGroup) parent).rjljd6i()) ? "android.widget.RadioButton" : "android.widget.Button";
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.fdmP9GD;
        return insetDrawable == null ? this.xINpNt2d : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            return mY3jR.bJd1xA();
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            return mY3jR.oZuW0();
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            return mY3jR.rD35B();
        }
        return null;
    }

    public float getChipCornerRadius() {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            return Math.max(0.0f, mY3jR.pwNLHN6());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.xINpNt2d;
    }

    public float getChipEndPadding() {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            return mY3jR.h50zL1N();
        }
        return 0.0f;
    }

    public Drawable getChipIcon() {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            return mY3jR.xAepMXB();
        }
        return null;
    }

    public float getChipIconSize() {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            return mY3jR.tV9jQB5();
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            return mY3jR.sxIF4R1();
        }
        return null;
    }

    public float getChipMinHeight() {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            return mY3jR.hFmLjv();
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            return mY3jR.elpzZmY();
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            return mY3jR.rxiMtKDl();
        }
        return null;
    }

    public float getChipStrokeWidth() {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            return mY3jR.jQ1un5PA();
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    public Drawable getCloseIcon() {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            return mY3jR.k85yoboL();
        }
        return null;
    }

    public CharSequence getCloseIconContentDescription() {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            return mY3jR.pjLCAo();
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            return mY3jR.ixFdeR();
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            return mY3jR.yeAakhkZ();
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            return mY3jR.nCkWf();
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            return mY3jR.g6RGH0();
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            return mY3jR.fJF5ikJ();
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public void getFocusedRect(Rect rect) {
        if (this.kEFka3 && (this.qLTwSRg.mTWLV() == 1 || this.qLTwSRg.uTIfLNK0() == 1)) {
            rect.set(getCloseIconTouchBoundsInt());
        } else {
            super.getFocusedRect(rect);
        }
    }

    public GU39Hcg getHideMotionSpec() {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            return mY3jR.xtDvlagA();
        }
        return null;
    }

    public float getIconEndPadding() {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            return mY3jR.kuaYnerb();
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            return mY3jR.k3b39g5();
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            return mY3jR.r1Qlf();
        }
        return null;
    }

    public SFMiYa getShapeAppearanceModel() {
        return this.xINpNt2d.gA0EO();
    }

    public GU39Hcg getShowMotionSpec() {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            return mY3jR.iQJlO();
        }
        return null;
    }

    public float getTextEndPadding() {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            return mY3jR.yRR2N();
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            return mY3jR.tF6en9aP();
        }
        return 0.0f;
    }

    public boolean jAM6dcNA() {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        return mY3jR != null && mY3jR.pCNha();
    }

    public final void mK94T() {
        this.vskcqLTQ = new RippleDrawable(zmj5nmx.AAnYcst.zDWsfFRp(this.xINpNt2d.r1Qlf()), getBackgroundDrawable(), null);
        this.xINpNt2d.rjEcYLh(false);
        B7egvu.ax4dV(this, this.vskcqLTQ);
        eTQUrp();
    }

    public final void mTWLV() {
        setOutlineProvider(new AAnYcst());
    }

    public final void n84TFkA9() {
        if (this.fdmP9GD != null) {
            this.fdmP9GD = null;
            setMinWidth(0);
            setMinHeight((int) getChipMinHeight());
            eImdmIyv();
        }
    }

    public final void nyeBEo() {
        TextPaint paint = getPaint();
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            paint.drawableState = mY3jR.getState();
        }
        LNd998w textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.uYRSwDm(getContext(), paint, this.aunfN);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        q2br1ibc.JQAVH.osx7Pl0E(this, this.xINpNt2d);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, unpHX);
        }
        if (jAM6dcNA()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, jac3rpKK);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public void onFocusChanged(boolean z10, int i10, Rect rect) {
        super.onFocusChanged(z10, i10, rect);
        if (this.kEFka3) {
            this.qLTwSRg.mK94T(z10, i10, rect);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        accessibilityNodeInfo.setCheckable(jAM6dcNA());
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof ChipGroup) {
            ChipGroup chipGroup = (ChipGroup) getParent();
            LksRT6.iqeJCB(accessibilityNodeInfo).sgCXktTD(LksRT6.W7Cnq5.osx7Pl0E(chipGroup.aXYSYCVY(this), 1, chipGroup.eLbhX59K() ? chipGroup.dUI84(this) : -1, 1, false, isChecked()));
        }
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i10) {
        return (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) ? PointerIcon.getSystemIcon(getContext(), 1002) : super.onResolvePointerIcon(motionEvent, i10);
    }

    @Override // android.widget.TextView, android.view.View
    public void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        if (this.sRtu3PUY != i10) {
            this.sRtu3PUY = i10;
            eTQUrp();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        int actionMasked = motionEvent.getActionMasked();
        boolean zContains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                    }
                } else if (this.ca3iT) {
                    if (!zContains) {
                        setCloseIconPressed(false);
                    }
                    z10 = true;
                }
                z10 = false;
            } else {
                if (this.ca3iT) {
                    oyaOvpOs();
                    z10 = true;
                }
                setCloseIconPressed(false);
            }
            z10 = false;
            setCloseIconPressed(false);
        } else if (zContains) {
            setCloseIconPressed(true);
            z10 = true;
        } else {
            z10 = false;
        }
        return z10 || super.onTouchEvent(motionEvent);
    }

    public boolean oyaOvpOs() {
        boolean z10 = false;
        playSoundEffect(0);
        View.OnClickListener onClickListener = this.pz7TsV;
        if (onClickListener != null) {
            onClickListener.onClick(this);
            z10 = true;
        }
        if (this.kEFka3) {
            this.qLTwSRg.myMyVU(1, 1);
        }
        return z10;
    }

    public boolean q1ORKN(int i10) {
        this.ytgMq = i10;
        if (!bsO5Vo()) {
            if (this.fdmP9GD != null) {
                n84TFkA9();
            } else {
                eImdmIyv();
            }
            return false;
        }
        int iMax = Math.max(0, i10 - this.xINpNt2d.getIntrinsicHeight());
        int iMax2 = Math.max(0, i10 - this.xINpNt2d.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            if (this.fdmP9GD != null) {
                n84TFkA9();
            } else {
                eImdmIyv();
            }
            return false;
        }
        int i11 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i12 = iMax > 0 ? iMax / 2 : 0;
        if (this.fdmP9GD != null) {
            Rect rect = new Rect();
            this.fdmP9GD.getPadding(rect);
            if (rect.top == i12 && rect.bottom == i12 && rect.left == i11 && rect.right == i11) {
                eImdmIyv();
                return true;
            }
        }
        if (getMinHeight() != i10) {
            setMinHeight(i10);
        }
        if (getMinWidth() != i10) {
            setMinWidth(i10);
        }
        rJCQt16(i11, i12, i11, i12);
        eImdmIyv();
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean, int] */
    public final int[] qLLw0g() {
        ?? IsEnabled = isEnabled();
        int i10 = IsEnabled;
        if (this.xnFvJEz) {
            i10 = IsEnabled + 1;
        }
        int i11 = i10;
        if (this.bBHqyf) {
            i11 = i10 + 1;
        }
        int i12 = i11;
        if (this.ca3iT) {
            i12 = i11 + 1;
        }
        int i13 = i12;
        if (isChecked()) {
            i13 = i12 + 1;
        }
        int[] iArr = new int[i13];
        int i14 = 0;
        if (isEnabled()) {
            iArr[0] = 16842910;
            i14 = 1;
        }
        if (this.xnFvJEz) {
            iArr[i14] = 16842908;
            i14++;
        }
        if (this.bBHqyf) {
            iArr[i14] = 16843623;
            i14++;
        }
        if (this.ca3iT) {
            iArr[i14] = 16842919;
            i14++;
        }
        if (isChecked()) {
            iArr[i14] = 16842913;
        }
        return iArr;
    }

    public final void rJCQt16(int i10, int i11, int i12, int i13) {
        this.fdmP9GD = new InsetDrawable((Drawable) this.xINpNt2d, i10, i11, i12, i13);
    }

    public boolean rtsRj() {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        return mY3jR != null && mY3jR.dSqtT();
    }

    public final void sMxPLer(com.google.android.material.chip.MY3jR mY3jR) {
        if (mY3jR != null) {
            mY3jR.jcL6PiUV(null);
        }
    }

    public void setAccessibilityClassName(CharSequence charSequence) {
        this.lw3QOa = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.vskcqLTQ) {
            super.setBackground(drawable);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.vskcqLTQ) {
            super.setBackgroundDrawable(drawable);
        }
    }

    public void setCheckable(boolean z10) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.hdY4U1I(z10);
        }
    }

    public void setCheckableResource(int i10) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.q621agW(i10);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR == null) {
            this.zigsCJW = z10;
        } else if (mY3jR.pCNha()) {
            super.setChecked(z10);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.wsnPLH(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z10) {
        setCheckedIconVisible(z10);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i10) {
        setCheckedIconVisible(i10);
    }

    public void setCheckedIconResource(int i10) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.mdZSo(i10);
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.pRC4y(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i10) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.n40GqHTQ(i10);
        }
    }

    public void setCheckedIconVisible(int i10) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.ueK9oLv(i10);
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.i8UtiT(colorStateList);
        }
    }

    public void setChipBackgroundColorResource(int i10) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.vZ7b2(i10);
        }
    }

    @Deprecated
    public void setChipCornerRadius(float f10) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.hk3cm(f10);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i10) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.p5ixf7A(i10);
        }
    }

    public void setChipDrawable(com.google.android.material.chip.MY3jR mY3jR) {
        com.google.android.material.chip.MY3jR mY3jR2 = this.xINpNt2d;
        if (mY3jR2 != mY3jR) {
            sMxPLer(mY3jR2);
            this.xINpNt2d = mY3jR;
            mY3jR.ywA25jds(false);
            zPJpxWz(this.xINpNt2d);
            q1ORKN(this.ytgMq);
        }
    }

    public void setChipEndPadding(float f10) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.pYrsb(f10);
        }
    }

    public void setChipEndPaddingResource(int i10) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.t6NhO2(i10);
        }
    }

    public void setChipIcon(Drawable drawable) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.bbHLTg0(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z10) {
        setChipIconVisible(z10);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i10) {
        setChipIconVisible(i10);
    }

    public void setChipIconResource(int i10) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.znIff(i10);
        }
    }

    public void setChipIconSize(float f10) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.mO2eijT(f10);
        }
    }

    public void setChipIconSizeResource(int i10) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.kHUok5hr(i10);
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.zY0gbzI(colorStateList);
        }
    }

    public void setChipIconTintResource(int i10) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.fxjjp3L(i10);
        }
    }

    public void setChipIconVisible(int i10) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.xaBTL6e(i10);
        }
    }

    public void setChipMinHeight(float f10) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.lLajV96G(f10);
        }
    }

    public void setChipMinHeightResource(int i10) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.lRish(i10);
        }
    }

    public void setChipStartPadding(float f10) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.vtWRdB6(f10);
        }
    }

    public void setChipStartPaddingResource(int i10) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.rOicYIrx(i10);
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.dQccS3(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i10) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.rGuJugJ(i10);
        }
    }

    public void setChipStrokeWidth(float f10) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.aaT6EaG(f10);
        }
    }

    public void setChipStrokeWidthResource(int i10) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.cS1hSU(i10);
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i10) {
        setText(getResources().getString(i10));
    }

    public void setCloseIcon(Drawable drawable) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.m8rcW6(drawable);
        }
        c1pvtY();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.lJEvO(charSequence);
        }
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z10) {
        setCloseIconVisible(z10);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i10) {
        setCloseIconVisible(i10);
    }

    public void setCloseIconEndPadding(float f10) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.nTsRtF9(f10);
        }
    }

    public void setCloseIconEndPaddingResource(int i10) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.rJZoEBN(i10);
        }
    }

    public void setCloseIconResource(int i10) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.gUh8W(i10);
        }
        c1pvtY();
    }

    public void setCloseIconSize(float f10) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.kYt7w(f10);
        }
    }

    public void setCloseIconSizeResource(int i10) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.eGN7m5(i10);
        }
    }

    public void setCloseIconStartPadding(float f10) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.kwniG(f10);
        }
    }

    public void setCloseIconStartPaddingResource(int i10) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.eeGvX4e(i10);
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.o8XBpFs(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i10) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.zqwV0(i10);
        }
    }

    public void setCloseIconVisible(int i10) {
        setCloseIconVisible(getResources().getBoolean(i10));
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        if (i10 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i12 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i10, i11, i12, i13);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        if (i10 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i12 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i10, i11, i12, i13);
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.akPTh9t(f10);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.xINpNt2d == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.ahxwvx7(truncateAt);
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z10) {
        this.cOkM2 = z10;
        q1ORKN(this.ytgMq);
    }

    @Override // android.widget.TextView
    public void setGravity(int i10) {
        if (i10 != 8388627) {
            return;
        }
        super.setGravity(i10);
    }

    public void setHideMotionSpec(GU39Hcg gU39Hcg) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.mnnFu(gU39Hcg);
        }
    }

    public void setHideMotionSpecResource(int i10) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.mbqfW(i10);
        }
    }

    public void setIconEndPadding(float f10) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.aJzbOa5L(f10);
        }
    }

    public void setIconEndPaddingResource(int i10) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.ygu2r(i10);
        }
    }

    public void setIconStartPadding(float f10) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.mpAwBV(f10);
        }
    }

    public void setIconStartPaddingResource(int i10) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.ytuWpJ(i10);
        }
    }

    @Override // com.google.android.material.internal.JQAVH
    public void setInternalOnCheckedChangeListener(JQAVH.MY3jR mY3jR) {
        this.i2VlO = mY3jR;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i10) {
        if (this.xINpNt2d == null) {
            return;
        }
        super.setLayoutDirection(i10);
    }

    @Override // android.widget.TextView
    public void setLines(int i10) {
        if (i10 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i10);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i10) {
        if (i10 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i10);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i10) {
        super.setMaxWidth(i10);
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.mtvoSHYx(i10);
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i10) {
        if (i10 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i10);
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.dNE3s = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.pz7TsV = onClickListener;
        c1pvtY();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.xtQACAHT(colorStateList);
        }
        if (this.xINpNt2d.qTUhfZ()) {
            return;
        }
        mK94T();
    }

    public void setRippleColorResource(int i10) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.j7Fl83(i10);
            if (this.xINpNt2d.qTUhfZ()) {
                return;
            }
            mK94T();
        }
    }

    @Override // q2br1ibc.Gyx10a
    public void setShapeAppearanceModel(SFMiYa sFMiYa) {
        this.xINpNt2d.setShapeAppearanceModel(sFMiYa);
    }

    public void setShowMotionSpec(GU39Hcg gU39Hcg) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.rFPiQv6(gU39Hcg);
        }
    }

    public void setShowMotionSpecResource(int i10) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.lfkSI(i10);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z10) {
        if (!z10) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z10);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(mY3jR.pOWyalWZ() ? null : charSequence, bufferType);
        com.google.android.material.chip.MY3jR mY3jR2 = this.xINpNt2d;
        if (mY3jR2 != null) {
            mY3jR2.nuVNgEgU(charSequence);
        }
    }

    public void setTextAppearance(LNd998w lNd998w) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.xh7Miikf(lNd998w);
        }
        nyeBEo();
    }

    public void setTextAppearanceResource(int i10) {
        setTextAppearance(getContext(), i10);
    }

    public void setTextEndPadding(float f10) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.yFlnvGrD(f10);
        }
    }

    public void setTextEndPaddingResource(int i10) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.roOlr(i10);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i10, float f10) {
        super.setTextSize(i10, f10);
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.e6rmnLZn(TypedValue.applyDimension(i10, f10, getResources().getDisplayMetrics()));
        }
        nyeBEo();
    }

    public void setTextStartPadding(float f10) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.nMgzJAb(f10);
        }
    }

    public void setTextStartPaddingResource(int i10) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.wbdsoq(i10);
        }
    }

    public final void uTIfLNK0() {
        if (getBackgroundDrawable() == this.fdmP9GD && this.xINpNt2d.getCallback() == null) {
            this.xINpNt2d.setCallback(this.fdmP9GD);
        }
    }

    public final boolean uYRSwDm() {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        return (mY3jR == null || mY3jR.k85yoboL() == null) ? false : true;
    }

    public final void wtGiK9b(AttributeSet attributeSet) {
        if (attributeSet == null) {
            return;
        }
        attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background");
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627);
    }

    public final void yxejkub(Context context, AttributeSet attributeSet, int i10) {
        TypedArray typedArrayRjljd6i = IMpOqqn.rjljd6i(context, attributeSet, VVpVRy.Chip, i10, lxTJQA, new int[0]);
        this.cOkM2 = typedArrayRjljd6i.getBoolean(VVpVRy.Chip_ensureMinTouchTargetSize, false);
        this.ytgMq = (int) Math.ceil(typedArrayRjljd6i.getDimension(VVpVRy.Chip_chipMinTouchTargetSize, (float) Math.ceil(ZKBAd.dUI84(getContext(), 48))));
        typedArrayRjljd6i.recycle();
    }

    public final void zPJpxWz(com.google.android.material.chip.MY3jR mY3jR) {
        mY3jR.jcL6PiUV(this);
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, g13xi.RFQ3AA8.chipStyle);
    }

    public void setCloseIconVisible(boolean z10) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.ouycaSm(z10);
        }
        c1pvtY();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Chip(Context context, AttributeSet attributeSet, int i10) {
        int i11 = lxTJQA;
        super(v8wlk89.MY3jR.eLbhX59K(context, attributeSet, i10, i11), attributeSet, i10);
        this.nhkrxQ = new Rect();
        this.gzG2nSGx = new RectF();
        this.aunfN = new MY3jR();
        Context context2 = getContext();
        wtGiK9b(attributeSet);
        com.google.android.material.chip.MY3jR mY3jRPv6OM = com.google.android.material.chip.MY3jR.pv6OM(context2, attributeSet, i10, i11);
        yxejkub(context2, attributeSet, i10);
        setChipDrawable(mY3jRPv6OM);
        mY3jRPv6OM.akPTh9t(B7egvu.n84TFkA9(this));
        TypedArray typedArrayRjljd6i = IMpOqqn.rjljd6i(context2, attributeSet, VVpVRy.Chip, i10, i11, new int[0]);
        boolean zHasValue = typedArrayRjljd6i.hasValue(VVpVRy.Chip_shapeAppearance);
        typedArrayRjljd6i.recycle();
        this.qLTwSRg = new RFQ3AA8(this);
        c1pvtY();
        if (!zHasValue) {
            mTWLV();
        }
        setChecked(this.zigsCJW);
        setText(mY3jRPv6OM.pe41HzYS());
        setEllipsize(mY3jRPv6OM.fJF5ikJ());
        nyeBEo();
        if (!this.xINpNt2d.pOWyalWZ()) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        eTQUrp();
        if (bsO5Vo()) {
            setMinHeight(this.ytgMq);
        }
        this.sRtu3PUY = B7egvu.mK94T(this);
        super.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: u63es7c.MY3jR
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                Chip.aXYSYCVY(this.njNibPNp, compoundButton, z10);
            }
        });
    }

    public void setCheckedIconVisible(boolean z10) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.vY04b(z10);
        }
    }

    public void setChipIconVisible(boolean z10) {
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.lAA5v0F(z10);
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.jG8vLKI(i10);
        }
        nyeBEo();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i10) {
        super.setTextAppearance(i10);
        com.google.android.material.chip.MY3jR mY3jR = this.xINpNt2d;
        if (mY3jR != null) {
            mY3jR.jG8vLKI(i10);
        }
        nyeBEo();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends XbU7b {
        public MY3jR() {
        }

        @Override // qphrm.XbU7b
        public void aXYSYCVY(Typeface typeface, boolean z10) {
            Chip chip = Chip.this;
            chip.setText(chip.xINpNt2d.pOWyalWZ() ? Chip.this.xINpNt2d.pe41HzYS() : Chip.this.getText());
            Chip.this.requestLayout();
            Chip.this.invalidate();
        }

        @Override // qphrm.XbU7b
        public void eszJ2B0a(int i10) {
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundResource(int i10) {
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
    }
}
