package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.CheckedTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AAnYcst {

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static void aXYSYCVY(CheckedTextView checkedTextView, PorterDuff.Mode mode) {
            checkedTextView.setCheckMarkTintMode(mode);
        }

        public static void eszJ2B0a(CheckedTextView checkedTextView, ColorStateList colorStateList) {
            checkedTextView.setCheckMarkTintList(colorStateList);
        }
    }

    public static void aXYSYCVY(CheckedTextView checkedTextView, ColorStateList colorStateList) {
        MY3jR.eszJ2B0a(checkedTextView, colorStateList);
    }

    public static void eLbhX59K(CheckedTextView checkedTextView, PorterDuff.Mode mode) {
        MY3jR.aXYSYCVY(checkedTextView, mode);
    }

    public static Drawable eszJ2B0a(CheckedTextView checkedTextView) {
        return checkedTextView.getCheckMarkDrawable();
    }
}
