package androidx.core.view;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Build;
import android.view.MenuItem;
import android.view.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class PGzD6265 {

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static MenuItem aXYSYCVY(MenuItem menuItem, CharSequence charSequence) {
            return menuItem.setContentDescription(charSequence);
        }

        public static MenuItem eLbhX59K(MenuItem menuItem, ColorStateList colorStateList) {
            return menuItem.setIconTintList(colorStateList);
        }

        public static MenuItem eszJ2B0a(MenuItem menuItem, char c10, int i10) {
            return menuItem.setAlphabeticShortcut(c10, i10);
        }

        public static MenuItem ivfTYNl(MenuItem menuItem, char c10, int i10) {
            return menuItem.setNumericShortcut(c10, i10);
        }

        public static MenuItem osx7Pl0E(MenuItem menuItem, CharSequence charSequence) {
            return menuItem.setTooltipText(charSequence);
        }

        public static MenuItem zDWsfFRp(MenuItem menuItem, PorterDuff.Mode mode) {
            return menuItem.setIconTintMode(mode);
        }
    }

    public static View aXYSYCVY(MenuItem menuItem) {
        return menuItem.getActionView();
    }

    public static void dUI84(MenuItem menuItem, PorterDuff.Mode mode) {
        if (menuItem instanceof tpy3g80.AAnYcst) {
            ((tpy3g80.AAnYcst) menuItem).setIconTintMode(mode);
        } else if (Build.VERSION.SDK_INT >= 26) {
            MY3jR.zDWsfFRp(menuItem, mode);
        }
    }

    public static MenuItem eLbhX59K(MenuItem menuItem, AAnYcst aAnYcst) {
        return menuItem instanceof tpy3g80.AAnYcst ? ((tpy3g80.AAnYcst) menuItem).aXYSYCVY(aAnYcst) : menuItem;
    }

    public static boolean eszJ2B0a(MenuItem menuItem) {
        return menuItem.collapseActionView();
    }

    public static void ivfTYNl(MenuItem menuItem, CharSequence charSequence) {
        if (menuItem instanceof tpy3g80.AAnYcst) {
            ((tpy3g80.AAnYcst) menuItem).setContentDescription(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            MY3jR.aXYSYCVY(menuItem, charSequence);
        }
    }

    public static void oZ7qYn(MenuItem menuItem, char c10, int i10) {
        if (menuItem instanceof tpy3g80.AAnYcst) {
            ((tpy3g80.AAnYcst) menuItem).setNumericShortcut(c10, i10);
        } else if (Build.VERSION.SDK_INT >= 26) {
            MY3jR.ivfTYNl(menuItem, c10, i10);
        }
    }

    public static void osx7Pl0E(MenuItem menuItem, ColorStateList colorStateList) {
        if (menuItem instanceof tpy3g80.AAnYcst) {
            ((tpy3g80.AAnYcst) menuItem).setIconTintList(colorStateList);
        } else if (Build.VERSION.SDK_INT >= 26) {
            MY3jR.eLbhX59K(menuItem, colorStateList);
        }
    }

    public static void rjljd6i(MenuItem menuItem, CharSequence charSequence) {
        if (menuItem instanceof tpy3g80.AAnYcst) {
            ((tpy3g80.AAnYcst) menuItem).setTooltipText(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            MY3jR.osx7Pl0E(menuItem, charSequence);
        }
    }

    public static void zDWsfFRp(MenuItem menuItem, char c10, int i10) {
        if (menuItem instanceof tpy3g80.AAnYcst) {
            ((tpy3g80.AAnYcst) menuItem).setAlphabeticShortcut(c10, i10);
        } else if (Build.VERSION.SDK_INT >= 26) {
            MY3jR.eszJ2B0a(menuItem, c10, i10);
        }
    }
}
