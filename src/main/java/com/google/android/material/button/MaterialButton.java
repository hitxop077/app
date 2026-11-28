package com.google.android.material.button;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.view.B7egvu;
import androidx.core.widget.Lx1jI;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.internal.IMpOqqn;
import com.google.android.material.internal.ZKBAd;
import g13xi.Bv3FS;
import g13xi.RFQ3AA8;
import g13xi.VVpVRy;
import java.util.Iterator;
import java.util.LinkedHashSet;
import q2br1ibc.Gyx10a;
import q2br1ibc.JQAVH;
import q2br1ibc.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MaterialButton extends AppCompatButton implements Checkable, Gyx10a {
    public int bBHqyf;
    public boolean cOkM2;
    public int ca3iT;
    public Drawable dNE3s;
    public MY3jR fdmP9GD;
    public String i2VlO;
    public ColorStateList pz7TsV;
    public boolean sRtu3PUY;
    public PorterDuff.Mode vskcqLTQ;
    public final LinkedHashSet xINpNt2d;
    public int xnFvJEz;
    public int ytgMq;
    public final com.google.android.material.button.MY3jR zYD7SXW6;
    public int zigsCJW;
    public static final int[] lw3QOa = {R.attr.state_checkable};
    public static final int[] qLTwSRg = {R.attr.state_checked};
    public static final int kEFka3 = Bv3FS.Widget_MaterialComponents_Button;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes8.dex */
    public interface MY3jR {
        void eszJ2B0a(MaterialButton materialButton, boolean z10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new MY3jR();
        public boolean njNibPNp;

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
                return new SavedState(parcel, null);
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public final void eszJ2B0a(Parcel parcel) {
            this.njNibPNp = parcel.readInt() == 1;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeInt(this.njNibPNp ? 1 : 0);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                getClass().getClassLoader();
            }
            eszJ2B0a(parcel);
        }
    }

    public MaterialButton(Context context) {
        this(context, null);
    }

    private Layout.Alignment getActualTextAlignment() {
        int textAlignment = getTextAlignment();
        if (textAlignment == 1) {
            return getGravityTextAlignment();
        }
        if (textAlignment == 6 || textAlignment == 3) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        return textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
    }

    private Layout.Alignment getGravityTextAlignment() {
        int gravity = getGravity() & 8388615;
        if (gravity != 1) {
            return (gravity == 5 || gravity == 8388613) ? Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        }
        return Layout.Alignment.ALIGN_CENTER;
    }

    private int getTextHeight() {
        if (getLineCount() > 1) {
            return getLayout().getHeight();
        }
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextLayoutWidth() {
        int lineCount = getLineCount();
        float fMax = 0.0f;
        for (int i10 = 0; i10 < lineCount; i10++) {
            fMax = Math.max(fMax, getLayout().getLineWidth(i10));
        }
        return (int) Math.ceil(fMax);
    }

    private boolean ivfTYNl() {
        return B7egvu.mK94T(this) == 1;
    }

    public final boolean aXYSYCVY() {
        int i10 = this.ytgMq;
        return i10 == 3 || i10 == 4;
    }

    public final void dUI84() {
        if (eLbhX59K()) {
            Lx1jI.zPJpxWz(this, this.dNE3s, null, null, null);
        } else if (aXYSYCVY()) {
            Lx1jI.zPJpxWz(this, null, null, this.dNE3s, null);
        } else if (zDWsfFRp()) {
            Lx1jI.zPJpxWz(this, null, this.dNE3s, null, null);
        }
    }

    public final boolean eLbhX59K() {
        int i10 = this.ytgMq;
        return i10 == 1 || i10 == 2;
    }

    public boolean eszJ2B0a() {
        com.google.android.material.button.MY3jR mY3jR = this.zYD7SXW6;
        return mY3jR != null && mY3jR.mTWLV();
    }

    public String getA11yClassName() {
        if (TextUtils.isEmpty(this.i2VlO)) {
            return (eszJ2B0a() ? CompoundButton.class : Button.class).getName();
        }
        return this.i2VlO;
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (osx7Pl0E()) {
            return this.zYD7SXW6.aXYSYCVY();
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.dNE3s;
    }

    public int getIconGravity() {
        return this.ytgMq;
    }

    public int getIconPadding() {
        return this.xnFvJEz;
    }

    public int getIconSize() {
        return this.zigsCJW;
    }

    public ColorStateList getIconTint() {
        return this.pz7TsV;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.vskcqLTQ;
    }

    public int getInsetBottom() {
        return this.zYD7SXW6.eLbhX59K();
    }

    public int getInsetTop() {
        return this.zYD7SXW6.zDWsfFRp();
    }

    public ColorStateList getRippleColor() {
        if (osx7Pl0E()) {
            return this.zYD7SXW6.oZ7qYn();
        }
        return null;
    }

    public SFMiYa getShapeAppearanceModel() {
        if (osx7Pl0E()) {
            return this.zYD7SXW6.rjljd6i();
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (osx7Pl0E()) {
            return this.zYD7SXW6.zPJpxWz();
        }
        return null;
    }

    public int getStrokeWidth() {
        if (osx7Pl0E()) {
            return this.zYD7SXW6.qLLw0g();
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public ColorStateList getSupportBackgroundTintList() {
        return osx7Pl0E() ? this.zYD7SXW6.q1ORKN() : super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return osx7Pl0E() ? this.zYD7SXW6.uTIfLNK0() : super.getSupportBackgroundTintMode();
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.cOkM2;
    }

    public final void oZ7qYn(boolean z10) {
        Drawable drawable = this.dNE3s;
        if (drawable != null) {
            Drawable drawableMutate = kvnq9ju.MY3jR.jAM6dcNA(drawable).mutate();
            this.dNE3s = drawableMutate;
            kvnq9ju.MY3jR.yxejkub(drawableMutate, this.pz7TsV);
            PorterDuff.Mode mode = this.vskcqLTQ;
            if (mode != null) {
                kvnq9ju.MY3jR.mTWLV(this.dNE3s, mode);
            }
            int intrinsicWidth = this.zigsCJW;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.dNE3s.getIntrinsicWidth();
            }
            int intrinsicHeight = this.zigsCJW;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.dNE3s.getIntrinsicHeight();
            }
            Drawable drawable2 = this.dNE3s;
            int i10 = this.ca3iT;
            int i11 = this.bBHqyf;
            drawable2.setBounds(i10, i11, intrinsicWidth + i10, intrinsicHeight + i11);
            this.dNE3s.setVisible(true, z10);
        }
        if (z10) {
            dUI84();
            return;
        }
        Drawable[] drawableArrEszJ2B0a = Lx1jI.eszJ2B0a(this);
        Drawable drawable3 = drawableArrEszJ2B0a[0];
        Drawable drawable4 = drawableArrEszJ2B0a[1];
        Drawable drawable5 = drawableArrEszJ2B0a[2];
        if ((!eLbhX59K() || drawable3 == this.dNE3s) && ((!aXYSYCVY() || drawable5 == this.dNE3s) && (!zDWsfFRp() || drawable4 == this.dNE3s))) {
            return;
        }
        dUI84();
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (osx7Pl0E()) {
            JQAVH.osx7Pl0E(this, this.zYD7SXW6.osx7Pl0E());
        }
    }

    @Override // android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        if (eszJ2B0a()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, lw3QOa);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, qLTwSRg);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(eszJ2B0a());
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        rjljd6i(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setChecked(savedState.njNibPNp);
    }

    @Override // android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.njNibPNp = this.cOkM2;
        return savedState;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        super.onTextChanged(charSequence, i10, i11, i12);
        rjljd6i(getMeasuredWidth(), getMeasuredHeight());
    }

    public final boolean osx7Pl0E() {
        com.google.android.material.button.MY3jR mY3jR = this.zYD7SXW6;
        return (mY3jR == null || mY3jR.yxejkub()) ? false : true;
    }

    @Override // android.view.View
    public boolean performClick() {
        if (this.zYD7SXW6.rJCQt16()) {
            toggle();
        }
        return super.performClick();
    }

    @Override // android.view.View
    public void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.dNE3s != null) {
            if (this.dNE3s.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    public final void rjljd6i(int i10, int i11) {
        if (this.dNE3s == null || getLayout() == null) {
            return;
        }
        if (!eLbhX59K() && !aXYSYCVY()) {
            if (zDWsfFRp()) {
                this.ca3iT = 0;
                if (this.ytgMq == 16) {
                    this.bBHqyf = 0;
                    oZ7qYn(false);
                    return;
                }
                int intrinsicHeight = this.zigsCJW;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.dNE3s.getIntrinsicHeight();
                }
                int iMax = Math.max(0, (((((i11 - getTextHeight()) - getPaddingTop()) - intrinsicHeight) - this.xnFvJEz) - getPaddingBottom()) / 2);
                if (this.bBHqyf != iMax) {
                    this.bBHqyf = iMax;
                    oZ7qYn(false);
                    return;
                }
                return;
            }
            return;
        }
        this.bBHqyf = 0;
        Layout.Alignment actualTextAlignment = getActualTextAlignment();
        int i12 = this.ytgMq;
        if (i12 == 1 || i12 == 3 || ((i12 == 2 && actualTextAlignment == Layout.Alignment.ALIGN_NORMAL) || (i12 == 4 && actualTextAlignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.ca3iT = 0;
            oZ7qYn(false);
            return;
        }
        int intrinsicWidth = this.zigsCJW;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.dNE3s.getIntrinsicWidth();
        }
        int textLayoutWidth = ((((i10 - getTextLayoutWidth()) - B7egvu.jdF33N(this)) - intrinsicWidth) - this.xnFvJEz) - B7egvu.gA0EO(this);
        if (actualTextAlignment == Layout.Alignment.ALIGN_CENTER) {
            textLayoutWidth /= 2;
        }
        if (ivfTYNl() != (this.ytgMq == 4)) {
            textLayoutWidth = -textLayoutWidth;
        }
        if (this.ca3iT != textLayoutWidth) {
            this.ca3iT = textLayoutWidth;
            oZ7qYn(false);
        }
    }

    public void setA11yClassName(String str) {
        this.i2VlO = str;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        if (osx7Pl0E()) {
            this.zYD7SXW6.rtsRj(i10);
        } else {
            super.setBackgroundColor(i10);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (!osx7Pl0E()) {
            super.setBackgroundDrawable(drawable);
        } else if (drawable == getBackground()) {
            getBackground().setState(drawable.getState());
        } else {
            this.zYD7SXW6.oyaOvpOs();
            super.setBackgroundDrawable(drawable);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundResource(int i10) {
        setBackgroundDrawable(i10 != 0 ? epklhjf.MY3jR.aXYSYCVY(getContext(), i10) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z10) {
        if (osx7Pl0E()) {
            this.zYD7SXW6.n84TFkA9(z10);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z10) {
        if (eszJ2B0a() && isEnabled() && this.cOkM2 != z10) {
            this.cOkM2 = z10;
            refreshDrawableState();
            if (getParent() instanceof MaterialButtonToggleGroup) {
                ((MaterialButtonToggleGroup) getParent()).uTIfLNK0(this, this.cOkM2);
            }
            if (this.sRtu3PUY) {
                return;
            }
            this.sRtu3PUY = true;
            Iterator it2 = this.xINpNt2d.iterator();
            if (it2.hasNext()) {
                android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
                throw null;
            }
            this.sRtu3PUY = false;
        }
    }

    public void setCornerRadius(int i10) {
        if (osx7Pl0E()) {
            this.zYD7SXW6.bsO5Vo(i10);
        }
    }

    public void setCornerRadiusResource(int i10) {
        if (osx7Pl0E()) {
            setCornerRadius(getResources().getDimensionPixelSize(i10));
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        if (osx7Pl0E()) {
            this.zYD7SXW6.osx7Pl0E().akPTh9t(f10);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.dNE3s != drawable) {
            this.dNE3s = drawable;
            oZ7qYn(true);
            rjljd6i(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i10) {
        if (this.ytgMq != i10) {
            this.ytgMq = i10;
            rjljd6i(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i10) {
        if (this.xnFvJEz != i10) {
            this.xnFvJEz = i10;
            setCompoundDrawablePadding(i10);
        }
    }

    public void setIconResource(int i10) {
        setIcon(i10 != 0 ? epklhjf.MY3jR.aXYSYCVY(getContext(), i10) : null);
    }

    public void setIconSize(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.zigsCJW != i10) {
            this.zigsCJW = i10;
            oZ7qYn(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.pz7TsV != colorStateList) {
            this.pz7TsV = colorStateList;
            oZ7qYn(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.vskcqLTQ != mode) {
            this.vskcqLTQ = mode;
            oZ7qYn(false);
        }
    }

    public void setIconTintResource(int i10) {
        setIconTint(epklhjf.MY3jR.eszJ2B0a(getContext(), i10));
    }

    public void setInsetBottom(int i10) {
        this.zYD7SXW6.sMxPLer(i10);
    }

    public void setInsetTop(int i10) {
        this.zYD7SXW6.c1pvtY(i10);
    }

    public void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    public void setOnPressedChangeListenerInternal(MY3jR mY3jR) {
        this.fdmP9GD = mY3jR;
    }

    @Override // android.view.View
    public void setPressed(boolean z10) {
        MY3jR mY3jR = this.fdmP9GD;
        if (mY3jR != null) {
            mY3jR.eszJ2B0a(this, z10);
        }
        super.setPressed(z10);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (osx7Pl0E()) {
            this.zYD7SXW6.eImdmIyv(colorStateList);
        }
    }

    public void setRippleColorResource(int i10) {
        if (osx7Pl0E()) {
            setRippleColor(epklhjf.MY3jR.eszJ2B0a(getContext(), i10));
        }
    }

    @Override // q2br1ibc.Gyx10a
    public void setShapeAppearanceModel(SFMiYa sFMiYa) {
        if (!osx7Pl0E()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.zYD7SXW6.mK94T(sFMiYa);
    }

    public void setShouldDrawSurfaceColorStroke(boolean z10) {
        if (osx7Pl0E()) {
            this.zYD7SXW6.eTQUrp(z10);
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (osx7Pl0E()) {
            this.zYD7SXW6.nyeBEo(colorStateList);
        }
    }

    public void setStrokeColorResource(int i10) {
        if (osx7Pl0E()) {
            setStrokeColor(epklhjf.MY3jR.eszJ2B0a(getContext(), i10));
        }
    }

    public void setStrokeWidth(int i10) {
        if (osx7Pl0E()) {
            this.zYD7SXW6.wtGiK9b(i10);
        }
    }

    public void setStrokeWidthResource(int i10) {
        if (osx7Pl0E()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i10));
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (osx7Pl0E()) {
            this.zYD7SXW6.jdF33N(colorStateList);
        } else {
            super.setSupportBackgroundTintList(colorStateList);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (osx7Pl0E()) {
            this.zYD7SXW6.gA0EO(mode);
        } else {
            super.setSupportBackgroundTintMode(mode);
        }
    }

    @Override // android.view.View
    public void setTextAlignment(int i10) {
        super.setTextAlignment(i10);
        rjljd6i(getMeasuredWidth(), getMeasuredHeight());
    }

    public void setToggleCheckedStateOnClick(boolean z10) {
        this.zYD7SXW6.fk0tr(z10);
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.cOkM2);
    }

    public final boolean zDWsfFRp() {
        int i10 = this.ytgMq;
        return i10 == 16 || i10 == 32;
    }

    public MaterialButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, RFQ3AA8.materialButtonStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialButton(Context context, AttributeSet attributeSet, int i10) {
        int i11 = kEFka3;
        super(v8wlk89.MY3jR.eLbhX59K(context, attributeSet, i10, i11), attributeSet, i10);
        this.xINpNt2d = new LinkedHashSet();
        this.cOkM2 = false;
        this.sRtu3PUY = false;
        Context context2 = getContext();
        TypedArray typedArrayRjljd6i = IMpOqqn.rjljd6i(context2, attributeSet, VVpVRy.MaterialButton, i10, i11, new int[0]);
        this.xnFvJEz = typedArrayRjljd6i.getDimensionPixelSize(VVpVRy.MaterialButton_iconPadding, 0);
        this.vskcqLTQ = ZKBAd.mTWLV(typedArrayRjljd6i.getInt(VVpVRy.MaterialButton_iconTintMode, -1), PorterDuff.Mode.SRC_IN);
        this.pz7TsV = qphrm.RFQ3AA8.eszJ2B0a(getContext(), typedArrayRjljd6i, VVpVRy.MaterialButton_iconTint);
        this.dNE3s = qphrm.RFQ3AA8.ivfTYNl(getContext(), typedArrayRjljd6i, VVpVRy.MaterialButton_icon);
        this.ytgMq = typedArrayRjljd6i.getInteger(VVpVRy.MaterialButton_iconGravity, 1);
        this.zigsCJW = typedArrayRjljd6i.getDimensionPixelSize(VVpVRy.MaterialButton_iconSize, 0);
        com.google.android.material.button.MY3jR mY3jR = new com.google.android.material.button.MY3jR(this, SFMiYa.ivfTYNl(context2, attributeSet, i10, i11).uTIfLNK0());
        this.zYD7SXW6 = mY3jR;
        mY3jR.jAM6dcNA(typedArrayRjljd6i);
        typedArrayRjljd6i.recycle();
        setCompoundDrawablePadding(this.xnFvJEz);
        oZ7qYn(this.dNE3s != null);
    }
}
