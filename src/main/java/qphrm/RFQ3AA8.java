package qphrm;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import androidx.appcompat.widget.UvR31Td;
import g13xi.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class RFQ3AA8 {
    public static ColorStateList aXYSYCVY(Context context, UvR31Td uvR31Td, int i10) {
        int iUYRSwDm;
        ColorStateList colorStateListEszJ2B0a;
        return (!uvR31Td.rtsRj(i10) || (iUYRSwDm = uvR31Td.uYRSwDm(i10, 0)) == 0 || (colorStateListEszJ2B0a = epklhjf.MY3jR.eszJ2B0a(context, iUYRSwDm)) == null) ? uvR31Td.eLbhX59K(i10) : colorStateListEszJ2B0a;
    }

    public static int dUI84(TypedArray typedArray, int i10, int i11) {
        return typedArray.hasValue(i10) ? i10 : i11;
    }

    public static int eLbhX59K(TypedValue typedValue) {
        return typedValue.getComplexUnit();
    }

    public static ColorStateList eszJ2B0a(Context context, TypedArray typedArray, int i10) {
        int resourceId;
        ColorStateList colorStateListEszJ2B0a;
        return (!typedArray.hasValue(i10) || (resourceId = typedArray.getResourceId(i10, 0)) == 0 || (colorStateListEszJ2B0a = epklhjf.MY3jR.eszJ2B0a(context, resourceId)) == null) ? typedArray.getColorStateList(i10) : colorStateListEszJ2B0a;
    }

    public static Drawable ivfTYNl(Context context, TypedArray typedArray, int i10) {
        int resourceId;
        Drawable drawableAXYSYCVY;
        return (!typedArray.hasValue(i10) || (resourceId = typedArray.getResourceId(i10, 0)) == 0 || (drawableAXYSYCVY = epklhjf.MY3jR.aXYSYCVY(context, resourceId)) == null) ? typedArray.getDrawable(i10) : drawableAXYSYCVY;
    }

    public static LNd998w oZ7qYn(Context context, TypedArray typedArray, int i10) {
        int resourceId;
        if (!typedArray.hasValue(i10) || (resourceId = typedArray.getResourceId(i10, 0)) == 0) {
            return null;
        }
        return new LNd998w(context, resourceId);
    }

    public static float osx7Pl0E(Context context) {
        return context.getResources().getConfiguration().fontScale;
    }

    public static boolean qLLw0g(Context context) {
        return context.getResources().getConfiguration().fontScale >= 2.0f;
    }

    public static int rjljd6i(Context context, int i10, int i11) {
        if (i10 != 0) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, VVpVRy.TextAppearance);
            TypedValue typedValue = new TypedValue();
            boolean value = typedArrayObtainStyledAttributes.getValue(VVpVRy.TextAppearance_android_textSize, typedValue);
            typedArrayObtainStyledAttributes.recycle();
            if (value) {
                return eLbhX59K(typedValue) == 2 ? Math.round(TypedValue.complexToFloat(typedValue.data) * context.getResources().getDisplayMetrics().density) : TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics());
            }
        }
        return i11;
    }

    public static int zDWsfFRp(Context context, TypedArray typedArray, int i10, int i11) {
        TypedValue typedValue = new TypedValue();
        if (!typedArray.getValue(i10, typedValue) || typedValue.type != 2) {
            return typedArray.getDimensionPixelSize(i10, i11);
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{typedValue.data});
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, i11);
        typedArrayObtainStyledAttributes.recycle();
        return dimensionPixelSize;
    }

    public static boolean zPJpxWz(Context context) {
        return context.getResources().getConfiguration().fontScale >= 1.3f;
    }
}
