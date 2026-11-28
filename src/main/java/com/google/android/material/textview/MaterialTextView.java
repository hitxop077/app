package com.google.android.material.textview;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import g13xi.RFQ3AA8;
import g13xi.VVpVRy;
import qphrm.AAnYcst;
import v8wlk89.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class MaterialTextView extends AppCompatTextView {
    public MaterialTextView(Context context) {
        this(context, null);
    }

    public static boolean oZ7qYn(Context context) {
        return AAnYcst.aXYSYCVY(context, RFQ3AA8.textAppearanceLineHeightEnabled, true);
    }

    public static boolean q1ORKN(Context context, Resources.Theme theme, AttributeSet attributeSet, int i10, int i11) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, VVpVRy.MaterialTextView, i10, i11);
        int iQLLw0g = qLLw0g(context, typedArrayObtainStyledAttributes, VVpVRy.MaterialTextView_android_lineHeight, VVpVRy.MaterialTextView_lineHeight);
        typedArrayObtainStyledAttributes.recycle();
        return iQLLw0g != -1;
    }

    public static int qLLw0g(Context context, TypedArray typedArray, int... iArr) {
        int iZDWsfFRp = -1;
        for (int i10 = 0; i10 < iArr.length && iZDWsfFRp < 0; i10++) {
            iZDWsfFRp = qphrm.RFQ3AA8.zDWsfFRp(context, typedArray, iArr[i10], -1);
        }
        return iZDWsfFRp;
    }

    public static int rjljd6i(Resources.Theme theme, AttributeSet attributeSet, int i10, int i11) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, VVpVRy.MaterialTextView, i10, i11);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(VVpVRy.MaterialTextView_android_textAppearance, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    public final void dUI84(Resources.Theme theme, int i10) {
        TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(i10, VVpVRy.MaterialTextAppearance);
        int iQLLw0g = qLLw0g(getContext(), typedArrayObtainStyledAttributes, VVpVRy.MaterialTextAppearance_android_lineHeight, VVpVRy.MaterialTextAppearance_lineHeight);
        typedArrayObtainStyledAttributes.recycle();
        if (iQLLw0g >= 0) {
            setLineHeight(iQLLw0g);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        if (oZ7qYn(context)) {
            dUI84(context.getTheme(), i10);
        }
    }

    public final void zPJpxWz(AttributeSet attributeSet, int i10, int i11) {
        int iRjljd6i;
        Context context = getContext();
        if (oZ7qYn(context)) {
            Resources.Theme theme = context.getTheme();
            if (q1ORKN(context, theme, attributeSet, i10, i11) || (iRjljd6i = rjljd6i(theme, attributeSet, i10, i11)) == -1) {
                return;
            }
            dUI84(theme, iRjljd6i);
        }
    }

    public MaterialTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    public MaterialTextView(Context context, AttributeSet attributeSet, int i10) {
        super(MY3jR.eLbhX59K(context, attributeSet, i10, 0), attributeSet, i10);
        zPJpxWz(attributeSet, i10, 0);
    }

    public MaterialTextView(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(MY3jR.eLbhX59K(context, attributeSet, i10, i11), attributeSet, i10);
        zPJpxWz(attributeSet, i10, i11);
    }
}
