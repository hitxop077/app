package qphrm;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class AAnYcst {
    public static boolean aXYSYCVY(Context context, int i10, boolean z10) {
        TypedValue typedValueEszJ2B0a = eszJ2B0a(context, i10);
        if (typedValueEszJ2B0a == null || typedValueEszJ2B0a.type != 18) {
            return z10;
        }
        return typedValueEszJ2B0a.data != 0;
    }

    public static int eLbhX59K(Context context, int i10, int i11) {
        TypedValue typedValueEszJ2B0a = eszJ2B0a(context, i10);
        return (typedValueEszJ2B0a == null || typedValueEszJ2B0a.type != 16) ? i11 : typedValueEszJ2B0a.data;
    }

    public static TypedValue eszJ2B0a(Context context, int i10) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i10, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    public static TypedValue ivfTYNl(Context context, int i10, String str) {
        TypedValue typedValueEszJ2B0a = eszJ2B0a(context, i10);
        if (typedValueEszJ2B0a != null) {
            return typedValueEszJ2B0a;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i10)));
    }

    public static TypedValue osx7Pl0E(View view, int i10) {
        return ivfTYNl(view.getContext(), i10, view.getClass().getCanonicalName());
    }

    public static int zDWsfFRp(Context context, int i10, String str) {
        return ivfTYNl(context, i10, str).data;
    }
}
