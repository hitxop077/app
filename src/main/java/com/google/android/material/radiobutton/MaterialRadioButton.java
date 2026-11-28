package com.google.android.material.radiobutton;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatRadioButton;
import com.google.android.material.internal.IMpOqqn;
import g13xi.Bv3FS;
import g13xi.RFQ3AA8;
import g13xi.VVpVRy;
import rhrh7l5.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class MaterialRadioButton extends AppCompatRadioButton {
    public static final int gmzPK = Bv3FS.Widget_MaterialComponents_CompoundButton_RadioButton;
    public static final int[][] zYD7SXW6 = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};
    public ColorStateList njNibPNp;
    public boolean vo5p9AUA;

    public MaterialRadioButton(Context context) {
        this(context, null);
    }

    private ColorStateList getMaterialThemeColorsTintList() {
        if (this.njNibPNp == null) {
            int iZDWsfFRp = MY3jR.zDWsfFRp(this, RFQ3AA8.colorControlActivated);
            int iZDWsfFRp2 = MY3jR.zDWsfFRp(this, RFQ3AA8.colorOnSurface);
            int iZDWsfFRp3 = MY3jR.zDWsfFRp(this, RFQ3AA8.colorSurface);
            int[][] iArr = zYD7SXW6;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = MY3jR.zPJpxWz(iZDWsfFRp3, iZDWsfFRp, 1.0f);
            iArr2[1] = MY3jR.zPJpxWz(iZDWsfFRp3, iZDWsfFRp2, 0.54f);
            iArr2[2] = MY3jR.zPJpxWz(iZDWsfFRp3, iZDWsfFRp2, 0.38f);
            iArr2[3] = MY3jR.zPJpxWz(iZDWsfFRp3, iZDWsfFRp2, 0.38f);
            this.njNibPNp = new ColorStateList(iArr, iArr2);
        }
        return this.njNibPNp;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.vo5p9AUA && androidx.core.widget.RFQ3AA8.aXYSYCVY(this) == null) {
            setUseMaterialThemeColors(true);
        }
    }

    public void setUseMaterialThemeColors(boolean z10) {
        this.vo5p9AUA = z10;
        if (z10) {
            androidx.core.widget.RFQ3AA8.zDWsfFRp(this, getMaterialThemeColorsTintList());
        } else {
            androidx.core.widget.RFQ3AA8.zDWsfFRp(this, null);
        }
    }

    public MaterialRadioButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, RFQ3AA8.radioButtonStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialRadioButton(Context context, AttributeSet attributeSet, int i10) {
        int i11 = gmzPK;
        super(v8wlk89.MY3jR.eLbhX59K(context, attributeSet, i10, i11), attributeSet, i10);
        Context context2 = getContext();
        TypedArray typedArrayRjljd6i = IMpOqqn.rjljd6i(context2, attributeSet, VVpVRy.MaterialRadioButton, i10, i11, new int[0]);
        int i12 = VVpVRy.MaterialRadioButton_buttonTint;
        if (typedArrayRjljd6i.hasValue(i12)) {
            androidx.core.widget.RFQ3AA8.zDWsfFRp(this, qphrm.RFQ3AA8.eszJ2B0a(context2, typedArrayRjljd6i, i12));
        }
        this.vo5p9AUA = typedArrayRjljd6i.getBoolean(VVpVRy.MaterialRadioButton_useMaterialThemeColors, false);
        typedArrayRjljd6i.recycle();
    }
}
