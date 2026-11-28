package com.google.android.material.internal;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.appcompat.widget.UvR31Td;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class IMpOqqn {
    public static final int[] eszJ2B0a = {g13xi.RFQ3AA8.colorPrimary};
    public static final int[] aXYSYCVY = {g13xi.RFQ3AA8.colorPrimaryVariant};

    public static void aXYSYCVY(Context context, AttributeSet attributeSet, int i10, int i11) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g13xi.VVpVRy.ThemeEnforcement, i10, i11);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(g13xi.VVpVRy.ThemeEnforcement_enforceMaterialTheme, false);
        typedArrayObtainStyledAttributes.recycle();
        if (z10) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(g13xi.RFQ3AA8.isMaterialTheme, typedValue, true) || (typedValue.type == 18 && typedValue.data == 0)) {
                eLbhX59K(context);
            }
        }
        eszJ2B0a(context);
    }

    public static boolean dUI84(Context context) {
        return qphrm.AAnYcst.aXYSYCVY(context, g13xi.RFQ3AA8.isMaterial3Theme, false);
    }

    public static void eLbhX59K(Context context) {
        ivfTYNl(context, aXYSYCVY, "Theme.MaterialComponents");
    }

    public static void eszJ2B0a(Context context) {
        ivfTYNl(context, eszJ2B0a, "Theme.AppCompat");
    }

    public static void ivfTYNl(Context context, int[] iArr, String str) {
        if (oZ7qYn(context, iArr)) {
            return;
        }
        throw new IllegalArgumentException("The style on this component requires your app theme to be " + str + " (or a descendant).");
    }

    public static boolean oZ7qYn(Context context, int[] iArr) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        for (int i10 = 0; i10 < iArr.length; i10++) {
            if (!typedArrayObtainStyledAttributes.hasValue(i10)) {
                typedArrayObtainStyledAttributes.recycle();
                return false;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return true;
    }

    public static boolean osx7Pl0E(Context context, AttributeSet attributeSet, int[] iArr, int i10, int i11, int... iArr2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i10, i11);
        for (int i12 : iArr2) {
            if (typedArrayObtainStyledAttributes.getResourceId(i12, -1) == -1) {
                typedArrayObtainStyledAttributes.recycle();
                return false;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        return true;
    }

    public static TypedArray rjljd6i(Context context, AttributeSet attributeSet, int[] iArr, int i10, int i11, int... iArr2) {
        aXYSYCVY(context, attributeSet, i10, i11);
        zDWsfFRp(context, attributeSet, iArr, i10, i11, iArr2);
        return context.obtainStyledAttributes(attributeSet, iArr, i10, i11);
    }

    public static void zDWsfFRp(Context context, AttributeSet attributeSet, int[] iArr, int i10, int i11, int... iArr2) {
        boolean zOsx7Pl0E;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, g13xi.VVpVRy.ThemeEnforcement, i10, i11);
        if (!typedArrayObtainStyledAttributes.getBoolean(g13xi.VVpVRy.ThemeEnforcement_enforceTextAppearance, false)) {
            typedArrayObtainStyledAttributes.recycle();
            return;
        }
        if (iArr2 == null || iArr2.length == 0) {
            zOsx7Pl0E = typedArrayObtainStyledAttributes.getResourceId(g13xi.VVpVRy.ThemeEnforcement_android_textAppearance, -1) != -1;
        } else {
            zOsx7Pl0E = osx7Pl0E(context, attributeSet, iArr, i10, i11, iArr2);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!zOsx7Pl0E) {
            throw new IllegalArgumentException("This component requires that you specify a valid TextAppearance attribute. Update your app theme to inherit from Theme.MaterialComponents (or a descendant).");
        }
    }

    public static UvR31Td zPJpxWz(Context context, AttributeSet attributeSet, int[] iArr, int i10, int i11, int... iArr2) {
        aXYSYCVY(context, attributeSet, i10, i11);
        zDWsfFRp(context, attributeSet, iArr, i10, i11, iArr2);
        return UvR31Td.bsO5Vo(context, attributeSet, iArr, i10, i11);
    }
}
