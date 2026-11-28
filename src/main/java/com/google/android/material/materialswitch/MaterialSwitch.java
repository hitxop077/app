package com.google.android.material.materialswitch;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.SwitchCompat;
import androidx.appcompat.widget.UvR31Td;
import com.google.android.material.internal.IMpOqqn;
import com.google.android.material.internal.ZKBAd;
import g13xi.Bv3FS;
import g13xi.RFQ3AA8;
import g13xi.VVpVRy;
import kvnq9ju.MY3jR;
import xg1i86h.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MaterialSwitch extends SwitchCompat {
    public ColorStateList cYUiV;
    public ColorStateList fhDfH;
    public Drawable jG3Kcwxd;
    public Drawable lMYBjm1Z;
    public int[] pJRO5;
    public int pLwVUFgf;
    public Drawable rVVCuD;
    public int[] t6vEnjR;
    public PorterDuff.Mode v89owQ;
    public PorterDuff.Mode w8CBmK;
    public Drawable x7Pg0Y;
    public ColorStateList xKNXp;
    public ColorStateList yTL1Gt;
    public static final int gCEutX = Bv3FS.Widget_Material3_CompoundButton_MaterialSwitch;
    public static final int[] fuOP47Cb = {RFQ3AA8.state_with_icon};

    public MaterialSwitch(Context context) {
        this(context, null);
    }

    public static void jAM6dcNA(Drawable drawable, ColorStateList colorStateList, int[] iArr, int[] iArr2, float f10) {
        if (drawable == null || colorStateList == null) {
            return;
        }
        MY3jR.uYRSwDm(drawable, LNd998w.zDWsfFRp(colorStateList.getColorForState(iArr, 0), colorStateList.getColorForState(iArr2, 0), f10));
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public Drawable getThumbDrawable() {
        return this.rVVCuD;
    }

    public Drawable getThumbIconDrawable() {
        return this.jG3Kcwxd;
    }

    public int getThumbIconSize() {
        return this.pLwVUFgf;
    }

    public ColorStateList getThumbIconTintList() {
        return this.xKNXp;
    }

    public PorterDuff.Mode getThumbIconTintMode() {
        return this.w8CBmK;
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public ColorStateList getThumbTintList() {
        return this.fhDfH;
    }

    public Drawable getTrackDecorationDrawable() {
        return this.lMYBjm1Z;
    }

    public ColorStateList getTrackDecorationTintList() {
        return this.cYUiV;
    }

    public PorterDuff.Mode getTrackDecorationTintMode() {
        return this.v89owQ;
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public Drawable getTrackDrawable() {
        return this.x7Pg0Y;
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public ColorStateList getTrackTintList() {
        return this.yTL1Gt;
    }

    @Override // android.view.View
    public void invalidate() {
        rtsRj();
        super.invalidate();
    }

    public final void mTWLV() {
        this.rVVCuD = ojf0p.LNd998w.eLbhX59K(this.rVVCuD, this.fhDfH, getThumbTintMode());
        this.jG3Kcwxd = ojf0p.LNd998w.eLbhX59K(this.jG3Kcwxd, this.xKNXp, this.w8CBmK);
        rtsRj();
        Drawable drawable = this.rVVCuD;
        Drawable drawable2 = this.jG3Kcwxd;
        int i10 = this.pLwVUFgf;
        super.setThumbDrawable(ojf0p.LNd998w.aXYSYCVY(drawable, drawable2, i10, i10));
        refreshDrawableState();
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i10) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i10 + 1);
        if (this.jG3Kcwxd != null) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, fuOP47Cb);
        }
        this.pJRO5 = ojf0p.LNd998w.zPJpxWz(iArrOnCreateDrawableState);
        this.t6vEnjR = ojf0p.LNd998w.osx7Pl0E(iArrOnCreateDrawableState);
        return iArrOnCreateDrawableState;
    }

    public final void rJCQt16() {
        this.x7Pg0Y = ojf0p.LNd998w.eLbhX59K(this.x7Pg0Y, this.yTL1Gt, getTrackTintMode());
        this.lMYBjm1Z = ojf0p.LNd998w.eLbhX59K(this.lMYBjm1Z, this.cYUiV, this.v89owQ);
        rtsRj();
        Drawable layerDrawable = this.x7Pg0Y;
        if (layerDrawable != null && this.lMYBjm1Z != null) {
            layerDrawable = new LayerDrawable(new Drawable[]{this.x7Pg0Y, this.lMYBjm1Z});
        } else if (layerDrawable == null) {
            layerDrawable = this.lMYBjm1Z;
        }
        if (layerDrawable != null) {
            setSwitchMinWidth(layerDrawable.getIntrinsicWidth());
        }
        super.setTrackDrawable(layerDrawable);
    }

    public final void rtsRj() {
        if (this.fhDfH == null && this.xKNXp == null && this.yTL1Gt == null && this.cYUiV == null) {
            return;
        }
        float thumbPosition = getThumbPosition();
        ColorStateList colorStateList = this.fhDfH;
        if (colorStateList != null) {
            jAM6dcNA(this.rVVCuD, colorStateList, this.pJRO5, this.t6vEnjR, thumbPosition);
        }
        ColorStateList colorStateList2 = this.xKNXp;
        if (colorStateList2 != null) {
            jAM6dcNA(this.jG3Kcwxd, colorStateList2, this.pJRO5, this.t6vEnjR, thumbPosition);
        }
        ColorStateList colorStateList3 = this.yTL1Gt;
        if (colorStateList3 != null) {
            jAM6dcNA(this.x7Pg0Y, colorStateList3, this.pJRO5, this.t6vEnjR, thumbPosition);
        }
        ColorStateList colorStateList4 = this.cYUiV;
        if (colorStateList4 != null) {
            jAM6dcNA(this.lMYBjm1Z, colorStateList4, this.pJRO5, this.t6vEnjR, thumbPosition);
        }
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setThumbDrawable(Drawable drawable) {
        this.rVVCuD = drawable;
        mTWLV();
    }

    public void setThumbIconDrawable(Drawable drawable) {
        this.jG3Kcwxd = drawable;
        mTWLV();
    }

    public void setThumbIconResource(int i10) {
        setThumbIconDrawable(epklhjf.MY3jR.aXYSYCVY(getContext(), i10));
    }

    public void setThumbIconSize(int i10) {
        if (this.pLwVUFgf != i10) {
            this.pLwVUFgf = i10;
            mTWLV();
        }
    }

    public void setThumbIconTintList(ColorStateList colorStateList) {
        this.xKNXp = colorStateList;
        mTWLV();
    }

    public void setThumbIconTintMode(PorterDuff.Mode mode) {
        this.w8CBmK = mode;
        mTWLV();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setThumbTintList(ColorStateList colorStateList) {
        this.fhDfH = colorStateList;
        mTWLV();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setThumbTintMode(PorterDuff.Mode mode) {
        super.setThumbTintMode(mode);
        mTWLV();
    }

    public void setTrackDecorationDrawable(Drawable drawable) {
        this.lMYBjm1Z = drawable;
        rJCQt16();
    }

    public void setTrackDecorationResource(int i10) {
        setTrackDecorationDrawable(epklhjf.MY3jR.aXYSYCVY(getContext(), i10));
    }

    public void setTrackDecorationTintList(ColorStateList colorStateList) {
        this.cYUiV = colorStateList;
        rJCQt16();
    }

    public void setTrackDecorationTintMode(PorterDuff.Mode mode) {
        this.v89owQ = mode;
        rJCQt16();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setTrackDrawable(Drawable drawable) {
        this.x7Pg0Y = drawable;
        rJCQt16();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setTrackTintList(ColorStateList colorStateList) {
        this.yTL1Gt = colorStateList;
        rJCQt16();
    }

    @Override // androidx.appcompat.widget.SwitchCompat
    public void setTrackTintMode(PorterDuff.Mode mode) {
        super.setTrackTintMode(mode);
        rJCQt16();
    }

    public MaterialSwitch(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, RFQ3AA8.materialSwitchStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialSwitch(Context context, AttributeSet attributeSet, int i10) {
        int i11 = gCEutX;
        super(v8wlk89.MY3jR.eLbhX59K(context, attributeSet, i10, i11), attributeSet, i10);
        this.pLwVUFgf = -1;
        Context context2 = getContext();
        this.rVVCuD = super.getThumbDrawable();
        this.fhDfH = super.getThumbTintList();
        super.setThumbTintList(null);
        this.x7Pg0Y = super.getTrackDrawable();
        this.yTL1Gt = super.getTrackTintList();
        super.setTrackTintList(null);
        UvR31Td uvR31TdZPJpxWz = IMpOqqn.zPJpxWz(context2, attributeSet, VVpVRy.MaterialSwitch, i10, i11, new int[0]);
        this.jG3Kcwxd = uvR31TdZPJpxWz.dUI84(VVpVRy.MaterialSwitch_thumbIcon);
        this.pLwVUFgf = uvR31TdZPJpxWz.osx7Pl0E(VVpVRy.MaterialSwitch_thumbIconSize, -1);
        this.xKNXp = uvR31TdZPJpxWz.eLbhX59K(VVpVRy.MaterialSwitch_thumbIconTint);
        int iQLLw0g = uvR31TdZPJpxWz.qLLw0g(VVpVRy.MaterialSwitch_thumbIconTintMode, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        this.w8CBmK = ZKBAd.mTWLV(iQLLw0g, mode);
        this.lMYBjm1Z = uvR31TdZPJpxWz.dUI84(VVpVRy.MaterialSwitch_trackDecoration);
        this.cYUiV = uvR31TdZPJpxWz.eLbhX59K(VVpVRy.MaterialSwitch_trackDecorationTint);
        this.v89owQ = ZKBAd.mTWLV(uvR31TdZPJpxWz.qLLw0g(VVpVRy.MaterialSwitch_trackDecorationTintMode, -1), mode);
        uvR31TdZPJpxWz.c1pvtY();
        setEnforceSwitchWidth(false);
        mTWLV();
        rJCQt16();
    }
}
