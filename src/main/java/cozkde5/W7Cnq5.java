package cozkde5;

import android.graphics.drawable.Drawable;
import android.view.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class W7Cnq5 {
    public static void aXYSYCVY(View view, Drawable drawable) {
        view.setBackground(drawable);
    }

    public static void eLbhX59K(View view, View.OnClickListener onClickListener, boolean z10) {
        view.setOnClickListener(onClickListener);
        view.setClickable(z10);
    }

    public static int eszJ2B0a(float f10) {
        int i10 = (int) (0.5f + f10);
        if (i10 != 0) {
            return i10;
        }
        if (f10 == 0.0f) {
            return 0;
        }
        return f10 > 0.0f ? 1 : -1;
    }

    public static void ivfTYNl(View view, float f10) {
        view.setPadding(eszJ2B0a(f10), view.getPaddingTop(), view.getPaddingRight(), view.getPaddingBottom());
    }

    public static void osx7Pl0E(View view, float f10) {
        view.setPadding(view.getPaddingLeft(), eszJ2B0a(f10), view.getPaddingRight(), view.getPaddingBottom());
    }

    public static void zDWsfFRp(View view, float f10) {
        view.setPaddingRelative(view.getPaddingStart(), view.getPaddingTop(), eszJ2B0a(f10), view.getPaddingBottom());
    }
}
