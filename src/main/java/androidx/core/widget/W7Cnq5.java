package androidx.core.widget;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.widget.ImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class W7Cnq5 {

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static PorterDuff.Mode aXYSYCVY(ImageView imageView) {
            return imageView.getImageTintMode();
        }

        public static void eLbhX59K(ImageView imageView, ColorStateList colorStateList) {
            imageView.setImageTintList(colorStateList);
        }

        public static ColorStateList eszJ2B0a(ImageView imageView) {
            return imageView.getImageTintList();
        }

        public static void zDWsfFRp(ImageView imageView, PorterDuff.Mode mode) {
            imageView.setImageTintMode(mode);
        }
    }

    public static PorterDuff.Mode aXYSYCVY(ImageView imageView) {
        return MY3jR.aXYSYCVY(imageView);
    }

    public static void eLbhX59K(ImageView imageView, ColorStateList colorStateList) {
        MY3jR.eLbhX59K(imageView, colorStateList);
    }

    public static ColorStateList eszJ2B0a(ImageView imageView) {
        return MY3jR.eszJ2B0a(imageView);
    }

    public static void zDWsfFRp(ImageView imageView, PorterDuff.Mode mode) {
        MY3jR.zDWsfFRp(imageView, mode);
    }
}
