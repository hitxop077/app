package com.google.android.material.switchmaterial;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.SwitchCompat;
import com.google.android.material.internal.IMpOqqn;
import com.google.android.material.internal.ZKBAd;
import g13xi.Bv3FS;
import g13xi.N1vNRFSd;
import g13xi.RFQ3AA8;
import g13xi.VVpVRy;
import ui02i.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class SwitchMaterial extends SwitchCompat {
    public ColorStateList jG3Kcwxd;
    public ColorStateList pLwVUFgf;
    public final MY3jR rVVCuD;
    public boolean x7Pg0Y;
    public static final int lMYBjm1Z = Bv3FS.Widget_MaterialComponents_CompoundButton_Switch;
    public static final int[][] fhDfH = {new int[]{R.attr.state_enabled, R.attr.state_checked}, new int[]{R.attr.state_enabled, -16842912}, new int[]{-16842910, R.attr.state_checked}, new int[]{-16842910, -16842912}};

    public SwitchMaterial(Context context) {
        this(context, null);
    }

    private ColorStateList getMaterialThemeColorsThumbTintList() {
        if (this.jG3Kcwxd == null) {
            int iZDWsfFRp = rhrh7l5.MY3jR.zDWsfFRp(this, RFQ3AA8.colorSurface);
            int iZDWsfFRp2 = rhrh7l5.MY3jR.zDWsfFRp(this, RFQ3AA8.colorControlActivated);
            float dimension = getResources().getDimension(N1vNRFSd.mtrl_switch_thumb_elevation);
            if (this.rVVCuD.ivfTYNl()) {
                dimension += ZKBAd.uTIfLNK0(this);
            }
            int iELbhX59K = this.rVVCuD.eLbhX59K(iZDWsfFRp, dimension);
            int[][] iArr = fhDfH;
            int[] iArr2 = new int[iArr.length];
            iArr2[0] = rhrh7l5.MY3jR.zPJpxWz(iZDWsfFRp, iZDWsfFRp2, 1.0f);
            iArr2[1] = iELbhX59K;
            iArr2[2] = rhrh7l5.MY3jR.zPJpxWz(iZDWsfFRp, iZDWsfFRp2, 0.38f);
            iArr2[3] = iELbhX59K;
            this.jG3Kcwxd = new ColorStateList(iArr, iArr2);
        }
        return this.jG3Kcwxd;
    }

    private ColorStateList getMaterialThemeColorsTrackTintList() {
        if (this.pLwVUFgf == null) {
            int[][] iArr = fhDfH;
            int[] iArr2 = new int[iArr.length];
            int iZDWsfFRp = rhrh7l5.MY3jR.zDWsfFRp(this, RFQ3AA8.colorSurface);
            int iZDWsfFRp2 = rhrh7l5.MY3jR.zDWsfFRp(this, RFQ3AA8.colorControlActivated);
            int iZDWsfFRp3 = rhrh7l5.MY3jR.zDWsfFRp(this, RFQ3AA8.colorOnSurface);
            iArr2[0] = rhrh7l5.MY3jR.zPJpxWz(iZDWsfFRp, iZDWsfFRp2, 0.54f);
            iArr2[1] = rhrh7l5.MY3jR.zPJpxWz(iZDWsfFRp, iZDWsfFRp3, 0.32f);
            iArr2[2] = rhrh7l5.MY3jR.zPJpxWz(iZDWsfFRp, iZDWsfFRp2, 0.12f);
            iArr2[3] = rhrh7l5.MY3jR.zPJpxWz(iZDWsfFRp, iZDWsfFRp3, 0.12f);
            this.pLwVUFgf = new ColorStateList(iArr, iArr2);
        }
        return this.pLwVUFgf;
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.x7Pg0Y && getThumbTintList() == null) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
        }
        if (this.x7Pg0Y && getTrackTintList() == null) {
            setTrackTintList(getMaterialThemeColorsTrackTintList());
        }
    }

    public void setUseMaterialThemeColors(boolean z10) {
        this.x7Pg0Y = z10;
        if (z10) {
            setThumbTintList(getMaterialThemeColorsThumbTintList());
            setTrackTintList(getMaterialThemeColorsTrackTintList());
        } else {
            setThumbTintList(null);
            setTrackTintList(null);
        }
    }

    public SwitchMaterial(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, RFQ3AA8.switchStyle);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SwitchMaterial(Context context, AttributeSet attributeSet, int i10) {
        int i11 = lMYBjm1Z;
        super(v8wlk89.MY3jR.eLbhX59K(context, attributeSet, i10, i11), attributeSet, i10);
        Context context2 = getContext();
        this.rVVCuD = new MY3jR(context2);
        TypedArray typedArrayRjljd6i = IMpOqqn.rjljd6i(context2, attributeSet, VVpVRy.SwitchMaterial, i10, i11, new int[0]);
        this.x7Pg0Y = typedArrayRjljd6i.getBoolean(VVpVRy.SwitchMaterial_useMaterialThemeColors, false);
        typedArrayRjljd6i.recycle();
    }
}
