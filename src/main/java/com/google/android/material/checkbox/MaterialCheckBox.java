package com.google.android.material.checkbox;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.AnimatedStateListDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.autofill.AutofillManager;
import android.widget.CompoundButton;
import androidx.appcompat.widget.AppCompatCheckBox;
import androidx.appcompat.widget.UvR31Td;
import com.google.android.material.internal.IMpOqqn;
import com.google.android.material.internal.ZKBAd;
import g13xi.Bv3FS;
import g13xi.Lx1jI;
import g13xi.VVpVRy;
import g13xi.W7Cnq5;
import g13xi.XbU7b;
import j7p73.AAnYcst;
import j7p73.RFQ3AA8;
import java.util.Iterator;
import java.util.LinkedHashSet;
import ojf0p.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MaterialCheckBox extends AppCompatCheckBox {
    public static final int[][] egwiL;
    public static final int hPPIn;
    public static final int[] jac3rpKK;
    public final RFQ3AA8 aunfN;
    public Drawable bBHqyf;
    public ColorStateList cOkM2;
    public Drawable ca3iT;
    public boolean dNE3s;
    public final LinkedHashSet fdmP9GD;
    public CompoundButton.OnCheckedChangeListener gzG2nSGx;
    public boolean i2VlO;
    public boolean kEFka3;
    public int lw3QOa;
    public final AAnYcst lxTJQA;
    public CharSequence nhkrxQ;
    public boolean pz7TsV;
    public int[] qLTwSRg;
    public ColorStateList sRtu3PUY;
    public ColorStateList vskcqLTQ;
    public final LinkedHashSet xINpNt2d;
    public boolean xnFvJEz;
    public PorterDuff.Mode ytgMq;
    public CharSequence zigsCJW;
    public static final int c7YX1WU9 = Bv3FS.Widget_MaterialComponents_CompoundButton_CheckBox;
    public static final int[] unpHX = {g13xi.RFQ3AA8.state_indeterminate};

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends AAnYcst {
        public MY3jR() {
        }

        @Override // j7p73.AAnYcst
        public void aXYSYCVY(Drawable drawable) {
            super.aXYSYCVY(drawable);
            ColorStateList colorStateList = MaterialCheckBox.this.cOkM2;
            if (colorStateList != null) {
                kvnq9ju.MY3jR.yxejkub(drawable, colorStateList);
            }
        }

        @Override // j7p73.AAnYcst
        public void eLbhX59K(Drawable drawable) {
            super.eLbhX59K(drawable);
            MaterialCheckBox materialCheckBox = MaterialCheckBox.this;
            ColorStateList colorStateList = materialCheckBox.cOkM2;
            if (colorStateList != null) {
                kvnq9ju.MY3jR.uYRSwDm(drawable, colorStateList.getColorForState(materialCheckBox.qLTwSRg, MaterialCheckBox.this.cOkM2.getDefaultColor()));
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new MY3jR();
        public int njNibPNp;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }
        }

        public /* synthetic */ SavedState(Parcel parcel, MY3jR mY3jR) {
            this(parcel);
        }

        public final String eszJ2B0a() {
            int i10 = this.njNibPNp;
            if (i10 != 1) {
                return i10 != 2 ? "unchecked" : "indeterminate";
            }
            return "checked";
        }

        public String toString() {
            return "MaterialCheckBox.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " CheckedState=" + eszJ2B0a() + "}";
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeValue(Integer.valueOf(this.njNibPNp));
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.njNibPNp = ((Integer) parcel.readValue(getClass().getClassLoader())).intValue();
        }
    }

    static {
        int i10 = g13xi.RFQ3AA8.state_error;
        jac3rpKK = new int[]{i10};
        egwiL = new int[][]{new int[]{R.attr.state_enabled, i10}, new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
        hPPIn = Resources.getSystem().getIdentifier("btn_check_material_anim", "drawable", "android");
    }

    public MaterialCheckBox(Context context) {
        this(context, null);
    }

    private String getButtonStateDescription() {
        int i10 = this.lw3QOa;
        if (i10 == 1) {
            return getResources().getString(Lx1jI.mtrl_checkbox_state_description_checked);
        }
        return i10 == 0 ? getResources().getString(Lx1jI.mtrl_checkbox_state_description_unchecked) : getResources().getString(Lx1jI.mtrl_checkbox_state_description_indeterminate);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.vskcqLTQ == null) {
            int[][] iArr = egwiL;
            int[] iArr2 = new int[iArr.length];
            int iZDWsfFRp = rhrh7l5.MY3jR.zDWsfFRp(this, g13xi.RFQ3AA8.colorControlActivated);
            int iZDWsfFRp2 = rhrh7l5.MY3jR.zDWsfFRp(this, g13xi.RFQ3AA8.colorError);
            int iZDWsfFRp3 = rhrh7l5.MY3jR.zDWsfFRp(this, g13xi.RFQ3AA8.colorSurface);
            int iZDWsfFRp4 = rhrh7l5.MY3jR.zDWsfFRp(this, g13xi.RFQ3AA8.colorOnSurface);
            iArr2[0] = rhrh7l5.MY3jR.zPJpxWz(iZDWsfFRp3, iZDWsfFRp2, 1.0f);
            iArr2[1] = rhrh7l5.MY3jR.zPJpxWz(iZDWsfFRp3, iZDWsfFRp, 1.0f);
            iArr2[2] = rhrh7l5.MY3jR.zPJpxWz(iZDWsfFRp3, iZDWsfFRp4, 0.54f);
            iArr2[3] = rhrh7l5.MY3jR.zPJpxWz(iZDWsfFRp3, iZDWsfFRp4, 0.38f);
            iArr2[4] = rhrh7l5.MY3jR.zPJpxWz(iZDWsfFRp3, iZDWsfFRp4, 0.38f);
            this.vskcqLTQ = new ColorStateList(iArr, iArr2);
        }
        return this.vskcqLTQ;
    }

    private ColorStateList getSuperButtonTintList() {
        ColorStateList colorStateList = this.cOkM2;
        if (colorStateList != null) {
            return colorStateList;
        }
        return super.getButtonTintList() != null ? super.getButtonTintList() : getSupportButtonTintList();
    }

    public final void dUI84() {
        RFQ3AA8 rfq3aa8;
        if (this.xnFvJEz) {
            RFQ3AA8 rfq3aa9 = this.aunfN;
            if (rfq3aa9 != null) {
                rfq3aa9.osx7Pl0E(this.lxTJQA);
                this.aunfN.aXYSYCVY(this.lxTJQA);
            }
            Drawable drawable = this.ca3iT;
            if (!(drawable instanceof AnimatedStateListDrawable) || (rfq3aa8 = this.aunfN) == null) {
                return;
            }
            int i10 = W7Cnq5.checked;
            int i11 = W7Cnq5.unchecked;
            ((AnimatedStateListDrawable) drawable).addTransition(i10, i11, rfq3aa8, false);
            ((AnimatedStateListDrawable) this.ca3iT).addTransition(W7Cnq5.indeterminate, i11, this.aunfN, false);
        }
    }

    public final boolean eLbhX59K(UvR31Td uvR31Td) {
        return uvR31Td.uYRSwDm(VVpVRy.MaterialCheckBox_android_button, 0) == hPPIn && uvR31Td.uYRSwDm(VVpVRy.MaterialCheckBox_buttonCompat, 0) == 0;
    }

    @Override // android.widget.CompoundButton
    public Drawable getButtonDrawable() {
        return this.ca3iT;
    }

    public Drawable getButtonIconDrawable() {
        return this.bBHqyf;
    }

    public ColorStateList getButtonIconTintList() {
        return this.sRtu3PUY;
    }

    public PorterDuff.Mode getButtonIconTintMode() {
        return this.ytgMq;
    }

    @Override // android.widget.CompoundButton
    public ColorStateList getButtonTintList() {
        return this.cOkM2;
    }

    public int getCheckedState() {
        return this.lw3QOa;
    }

    public CharSequence getErrorAccessibilityLabel() {
        return this.zigsCJW;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public boolean isChecked() {
        return this.lw3QOa == 1;
    }

    public final void ivfTYNl() {
        this.ca3iT = LNd998w.zDWsfFRp(this.ca3iT, this.cOkM2, androidx.core.widget.RFQ3AA8.eLbhX59K(this));
        this.bBHqyf = LNd998w.zDWsfFRp(this.bBHqyf, this.sRtu3PUY, this.ytgMq);
        dUI84();
        oZ7qYn();
        super.setButtonDrawable(LNd998w.eszJ2B0a(this.ca3iT, this.bBHqyf));
        refreshDrawableState();
    }

    public final void oZ7qYn() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        Drawable drawable = this.ca3iT;
        if (drawable != null && (colorStateList2 = this.cOkM2) != null) {
            kvnq9ju.MY3jR.yxejkub(drawable, colorStateList2);
        }
        Drawable drawable2 = this.bBHqyf;
        if (drawable2 == null || (colorStateList = this.sRtu3PUY) == null) {
            return;
        }
        kvnq9ju.MY3jR.yxejkub(drawable2, colorStateList);
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.pz7TsV && this.cOkM2 == null && this.sRtu3PUY == null) {
            setUseMaterialThemeColors(true);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 2);
        if (getCheckedState() == 2) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, unpHX);
        }
        if (zDWsfFRp()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, jac3rpKK);
        }
        this.qLTwSRg = LNd998w.osx7Pl0E(iArrOnCreateDrawableState);
        rjljd6i();
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        Drawable drawableEszJ2B0a;
        if (!this.dNE3s || !TextUtils.isEmpty(getText()) || (drawableEszJ2B0a = androidx.core.widget.RFQ3AA8.eszJ2B0a(this)) == null) {
            super.onDraw(canvas);
            return;
        }
        int width = ((getWidth() - drawableEszJ2B0a.getIntrinsicWidth()) / 2) * (ZKBAd.yxejkub(this) ? -1 : 1);
        int iSave = canvas.save();
        canvas.translate(width, 0.0f);
        super.onDraw(canvas);
        canvas.restoreToCount(iSave);
        if (getBackground() != null) {
            Rect bounds = drawableEszJ2B0a.getBounds();
            kvnq9ju.MY3jR.q1ORKN(getBackground(), bounds.left + width, bounds.top, bounds.right + width, bounds.bottom);
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        if (accessibilityNodeInfo != null && zDWsfFRp()) {
            accessibilityNodeInfo.setText(((Object) accessibilityNodeInfo.getText()) + ", " + ((Object) this.zigsCJW));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setCheckedState(savedState.njNibPNp);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.njNibPNp = getCheckedState();
        return savedState;
    }

    public final void osx7Pl0E() {
        if (Build.VERSION.SDK_INT < 30 || this.nhkrxQ != null) {
            return;
        }
        super.setStateDescription(getButtonStateDescription());
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton
    public void setButtonDrawable(int i10) {
        setButtonDrawable(epklhjf.MY3jR.aXYSYCVY(getContext(), i10));
    }

    public void setButtonIconDrawable(Drawable drawable) {
        this.bBHqyf = drawable;
        ivfTYNl();
    }

    public void setButtonIconDrawableResource(int i10) {
        setButtonIconDrawable(epklhjf.MY3jR.aXYSYCVY(getContext(), i10));
    }

    public void setButtonIconTintList(ColorStateList colorStateList) {
        if (this.sRtu3PUY == colorStateList) {
            return;
        }
        this.sRtu3PUY = colorStateList;
        ivfTYNl();
    }

    public void setButtonIconTintMode(PorterDuff.Mode mode) {
        if (this.ytgMq == mode) {
            return;
        }
        this.ytgMq = mode;
        ivfTYNl();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(ColorStateList colorStateList) {
        if (this.cOkM2 == colorStateList) {
            return;
        }
        this.cOkM2 = colorStateList;
        ivfTYNl();
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintMode(PorterDuff.Mode mode) {
        setSupportButtonTintMode(mode);
        ivfTYNl();
    }

    public void setCenterIfNoTextEnabled(boolean z10) {
        this.dNE3s = z10;
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z10) {
        setCheckedState(z10 ? 1 : 0);
    }

    public void setCheckedState(int i10) {
        AutofillManager autofillManagerEszJ2B0a;
        CompoundButton.OnCheckedChangeListener onCheckedChangeListener;
        if (this.lw3QOa != i10) {
            this.lw3QOa = i10;
            super.setChecked(i10 == 1);
            refreshDrawableState();
            osx7Pl0E();
            if (this.kEFka3) {
                return;
            }
            this.kEFka3 = true;
            LinkedHashSet linkedHashSet = this.fdmP9GD;
            if (linkedHashSet != null) {
                Iterator it2 = linkedHashSet.iterator();
                if (it2.hasNext()) {
                    android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
                    throw null;
                }
            }
            if (this.lw3QOa != 2 && (onCheckedChangeListener = this.gzG2nSGx) != null) {
                onCheckedChangeListener.onCheckedChanged(this, isChecked());
            }
            if (Build.VERSION.SDK_INT >= 26 && (autofillManagerEszJ2B0a = xl5xlb0t.AAnYcst.eszJ2B0a(getContext().getSystemService(xl5xlb0t.MY3jR.eszJ2B0a()))) != null) {
                autofillManagerEszJ2B0a.notifyValueChanged(this);
            }
            this.kEFka3 = false;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        rjljd6i();
    }

    public void setErrorAccessibilityLabel(CharSequence charSequence) {
        this.zigsCJW = charSequence;
    }

    public void setErrorAccessibilityLabelResource(int i10) {
        setErrorAccessibilityLabel(i10 != 0 ? getResources().getText(i10) : null);
    }

    public void setErrorShown(boolean z10) {
        if (this.i2VlO == z10) {
            return;
        }
        this.i2VlO = z10;
        refreshDrawableState();
        Iterator it2 = this.xINpNt2d.iterator();
        if (it2.hasNext()) {
            android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
            throw null;
        }
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.gzG2nSGx = onCheckedChangeListener;
    }

    @Override // android.widget.CompoundButton, android.view.View
    public void setStateDescription(CharSequence charSequence) {
        this.nhkrxQ = charSequence;
        if (charSequence == null) {
            osx7Pl0E();
        } else {
            super.setStateDescription(charSequence);
        }
    }

    public void setUseMaterialThemeColors(boolean z10) {
        this.pz7TsV = z10;
        if (z10) {
            androidx.core.widget.RFQ3AA8.zDWsfFRp(this, getMaterialThemeColorsTintList());
        } else {
            androidx.core.widget.RFQ3AA8.zDWsfFRp(this, null);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void toggle() {
        setChecked(!isChecked());
    }

    public boolean zDWsfFRp() {
        return this.i2VlO;
    }

    public MaterialCheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, g13xi.RFQ3AA8.checkboxStyle);
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        this.ca3iT = drawable;
        this.xnFvJEz = false;
        ivfTYNl();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialCheckBox(Context context, AttributeSet attributeSet, int i10) {
        int i11 = c7YX1WU9;
        super(v8wlk89.MY3jR.eLbhX59K(context, attributeSet, i10, i11), attributeSet, i10);
        this.xINpNt2d = new LinkedHashSet();
        this.fdmP9GD = new LinkedHashSet();
        this.aunfN = RFQ3AA8.eszJ2B0a(getContext(), XbU7b.mtrl_checkbox_button_checked_unchecked);
        this.lxTJQA = new MY3jR();
        Context context2 = getContext();
        this.ca3iT = androidx.core.widget.RFQ3AA8.eszJ2B0a(this);
        this.cOkM2 = getSuperButtonTintList();
        setSupportButtonTintList(null);
        UvR31Td uvR31TdZPJpxWz = IMpOqqn.zPJpxWz(context2, attributeSet, VVpVRy.MaterialCheckBox, i10, i11, new int[0]);
        this.bBHqyf = uvR31TdZPJpxWz.dUI84(VVpVRy.MaterialCheckBox_buttonIcon);
        if (this.ca3iT != null && IMpOqqn.dUI84(context2) && eLbhX59K(uvR31TdZPJpxWz)) {
            super.setButtonDrawable((Drawable) null);
            this.ca3iT = epklhjf.MY3jR.aXYSYCVY(context2, XbU7b.mtrl_checkbox_button);
            this.xnFvJEz = true;
            if (this.bBHqyf == null) {
                this.bBHqyf = epklhjf.MY3jR.aXYSYCVY(context2, XbU7b.mtrl_checkbox_button_icon);
            }
        }
        this.sRtu3PUY = qphrm.RFQ3AA8.aXYSYCVY(context2, uvR31TdZPJpxWz, VVpVRy.MaterialCheckBox_buttonIconTint);
        this.ytgMq = ZKBAd.mTWLV(uvR31TdZPJpxWz.qLLw0g(VVpVRy.MaterialCheckBox_buttonIconTintMode, -1), PorterDuff.Mode.SRC_IN);
        this.pz7TsV = uvR31TdZPJpxWz.eszJ2B0a(VVpVRy.MaterialCheckBox_useMaterialThemeColors, false);
        this.dNE3s = uvR31TdZPJpxWz.eszJ2B0a(VVpVRy.MaterialCheckBox_centerIfNoTextEnabled, true);
        this.i2VlO = uvR31TdZPJpxWz.eszJ2B0a(VVpVRy.MaterialCheckBox_errorShown, false);
        this.zigsCJW = uvR31TdZPJpxWz.mTWLV(VVpVRy.MaterialCheckBox_errorAccessibilityLabel);
        int i12 = VVpVRy.MaterialCheckBox_checkedState;
        if (uvR31TdZPJpxWz.rtsRj(i12)) {
            setCheckedState(uvR31TdZPJpxWz.qLLw0g(i12, 0));
        }
        uvR31TdZPJpxWz.c1pvtY();
        ivfTYNl();
    }

    public final void rjljd6i() {
    }
}
