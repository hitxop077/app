package rhrh7l5;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;
import fc6oya3h.RFQ3AA8;
import qphrm.AAnYcst;
import xg1i86h.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class MY3jR {
    public static int aXYSYCVY(Context context, int i10, int i11) {
        Integer numOsx7Pl0E = osx7Pl0E(context, i10);
        return numOsx7Pl0E != null ? numOsx7Pl0E.intValue() : i11;
    }

    public static ColorStateList dUI84(Context context, int i10) {
        TypedValue typedValueEszJ2B0a = AAnYcst.eszJ2B0a(context, i10);
        if (typedValueEszJ2B0a == null) {
            return null;
        }
        int i11 = typedValueEszJ2B0a.resourceId;
        if (i11 != 0) {
            return RFQ3AA8.zDWsfFRp(context, i11);
        }
        int i12 = typedValueEszJ2B0a.data;
        if (i12 != 0) {
            return ColorStateList.valueOf(i12);
        }
        return null;
    }

    public static int eLbhX59K(Context context, int i10, String str) {
        return q1ORKN(context, AAnYcst.ivfTYNl(context, i10, str));
    }

    public static int eszJ2B0a(int i10, int i11) {
        return LNd998w.mTWLV(i10, (Color.alpha(i10) * i11) / 255);
    }

    public static int ivfTYNl(View view, int i10, int i11) {
        return aXYSYCVY(view.getContext(), i10, i11);
    }

    public static boolean oZ7qYn(int i10) {
        return i10 != 0 && LNd998w.osx7Pl0E(i10) > 0.5d;
    }

    public static Integer osx7Pl0E(Context context, int i10) {
        TypedValue typedValueEszJ2B0a = AAnYcst.eszJ2B0a(context, i10);
        if (typedValueEszJ2B0a != null) {
            return Integer.valueOf(q1ORKN(context, typedValueEszJ2B0a));
        }
        return null;
    }

    public static int q1ORKN(Context context, TypedValue typedValue) {
        int i10 = typedValue.resourceId;
        return i10 != 0 ? RFQ3AA8.eLbhX59K(context, i10) : typedValue.data;
    }

    public static int qLLw0g(View view, int i10, int i11, float f10) {
        return zPJpxWz(zDWsfFRp(view, i10), zDWsfFRp(view, i11), f10);
    }

    public static int rjljd6i(int i10, int i11) {
        return LNd998w.qLLw0g(i11, i10);
    }

    public static int zDWsfFRp(View view, int i10) {
        return q1ORKN(view.getContext(), AAnYcst.osx7Pl0E(view, i10));
    }

    public static int zPJpxWz(int i10, int i11, float f10) {
        return rjljd6i(i10, LNd998w.mTWLV(i11, Math.round(Color.alpha(i11) * f10)));
    }
}
