package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class RNKsLmd {
    public static final ThreadLocal eszJ2B0a = new ThreadLocal();
    public static final int[] aXYSYCVY = {-16842910};
    public static final int[] eLbhX59K = {R.attr.state_focused};
    public static final int[] zDWsfFRp = {R.attr.state_activated};
    public static final int[] ivfTYNl = {R.attr.state_pressed};
    public static final int[] osx7Pl0E = {R.attr.state_checked};
    public static final int[] dUI84 = {R.attr.state_selected};
    public static final int[] oZ7qYn = {-16842919, -16842908};
    public static final int[] rjljd6i = new int[0];
    public static final int[] zPJpxWz = new int[1];

    public static int aXYSYCVY(Context context, int i10) {
        ColorStateList colorStateListIvfTYNl = ivfTYNl(context, i10);
        if (colorStateListIvfTYNl != null && colorStateListIvfTYNl.isStateful()) {
            return colorStateListIvfTYNl.getColorForState(aXYSYCVY, colorStateListIvfTYNl.getDefaultColor());
        }
        TypedValue typedValueOsx7Pl0E = osx7Pl0E();
        context.getTheme().resolveAttribute(R.attr.disabledAlpha, typedValueOsx7Pl0E, true);
        return zDWsfFRp(context, i10, typedValueOsx7Pl0E.getFloat());
    }

    public static int eLbhX59K(Context context, int i10) {
        int[] iArr = zPJpxWz;
        iArr[0] = i10;
        UvR31Td uvR31TdN84TFkA9 = UvR31Td.n84TFkA9(context, null, iArr);
        try {
            return uvR31TdN84TFkA9.aXYSYCVY(0, 0);
        } finally {
            uvR31TdN84TFkA9.c1pvtY();
        }
    }

    public static void eszJ2B0a(View view, Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(phbrmr.JQAVH.AppCompatTheme);
        try {
            if (!typedArrayObtainStyledAttributes.hasValue(phbrmr.JQAVH.AppCompatTheme_windowActionBar)) {
                view.getClass().toString();
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static ColorStateList ivfTYNl(Context context, int i10) {
        int[] iArr = zPJpxWz;
        iArr[0] = i10;
        UvR31Td uvR31TdN84TFkA9 = UvR31Td.n84TFkA9(context, null, iArr);
        try {
            return uvR31TdN84TFkA9.eLbhX59K(0);
        } finally {
            uvR31TdN84TFkA9.c1pvtY();
        }
    }

    public static TypedValue osx7Pl0E() {
        ThreadLocal threadLocal = eszJ2B0a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    public static int zDWsfFRp(Context context, int i10, float f10) {
        int iELbhX59K = eLbhX59K(context, i10);
        return xg1i86h.LNd998w.mTWLV(iELbhX59K, Math.round(Color.alpha(iELbhX59K) * f10));
    }
}
