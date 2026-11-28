package rsd3jae;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.TypedValue;
import android.view.animation.AnimationUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class JQAVH {
    public static String aXYSYCVY(String str, String str2) {
        return str.substring(str2.length() + 1, str.length() - 1);
    }

    public static TimeInterpolator dUI84(Context context, int i10, TimeInterpolator timeInterpolator) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i10, typedValue, true)) {
            return timeInterpolator;
        }
        if (typedValue.type != 3) {
            throw new IllegalArgumentException("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
        }
        String strValueOf = String.valueOf(typedValue.string);
        return zDWsfFRp(strValueOf) ? eLbhX59K(strValueOf) : AnimationUtils.loadInterpolator(context, typedValue.resourceId);
    }

    public static TimeInterpolator eLbhX59K(String str) {
        if (!ivfTYNl(str, "cubic-bezier")) {
            if (ivfTYNl(str, "path")) {
                return t3ijkgqf.MY3jR.aXYSYCVY(xg1i86h.W7Cnq5.ivfTYNl(aXYSYCVY(str, "path")));
            }
            throw new IllegalArgumentException("Invalid motion easing type: " + str);
        }
        String[] strArrSplit = aXYSYCVY(str, "cubic-bezier").split(",");
        if (strArrSplit.length == 4) {
            return t3ijkgqf.MY3jR.eszJ2B0a(eszJ2B0a(strArrSplit, 0), eszJ2B0a(strArrSplit, 1), eszJ2B0a(strArrSplit, 2), eszJ2B0a(strArrSplit, 3));
        }
        throw new IllegalArgumentException("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: " + strArrSplit.length);
    }

    public static float eszJ2B0a(String[] strArr, int i10) {
        float f10 = Float.parseFloat(strArr[i10]);
        if (f10 >= 0.0f && f10 <= 1.0f) {
            return f10;
        }
        throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + f10);
    }

    public static boolean ivfTYNl(String str, String str2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str2);
        sb2.append("(");
        return str.startsWith(sb2.toString()) && str.endsWith(")");
    }

    public static int osx7Pl0E(Context context, int i10, int i11) {
        return qphrm.AAnYcst.eLbhX59K(context, i10, i11);
    }

    public static boolean zDWsfFRp(String str) {
        return ivfTYNl(str, "cubic-bezier") || ivfTYNl(str, "path");
    }
}
