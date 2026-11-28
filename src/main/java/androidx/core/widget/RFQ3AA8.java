package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.CompoundButton;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RFQ3AA8 {

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public static Drawable eszJ2B0a(CompoundButton compoundButton) {
            return compoundButton.getButtonDrawable();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static PorterDuff.Mode aXYSYCVY(CompoundButton compoundButton) {
            return compoundButton.getButtonTintMode();
        }

        public static void eLbhX59K(CompoundButton compoundButton, ColorStateList colorStateList) {
            compoundButton.setButtonTintList(colorStateList);
        }

        public static ColorStateList eszJ2B0a(CompoundButton compoundButton) {
            return compoundButton.getButtonTintList();
        }

        public static void zDWsfFRp(CompoundButton compoundButton, PorterDuff.Mode mode) {
            compoundButton.setButtonTintMode(mode);
        }
    }

    public static ColorStateList aXYSYCVY(CompoundButton compoundButton) {
        return MY3jR.eszJ2B0a(compoundButton);
    }

    public static PorterDuff.Mode eLbhX59K(CompoundButton compoundButton) {
        return MY3jR.aXYSYCVY(compoundButton);
    }

    public static Drawable eszJ2B0a(CompoundButton compoundButton) {
        return AAnYcst.eszJ2B0a(compoundButton);
    }

    public static void ivfTYNl(CompoundButton compoundButton, PorterDuff.Mode mode) {
        MY3jR.zDWsfFRp(compoundButton, mode);
    }

    public static void zDWsfFRp(CompoundButton compoundButton, ColorStateList colorStateList) {
        MY3jR.eLbhX59K(compoundButton, colorStateList);
    }
}
