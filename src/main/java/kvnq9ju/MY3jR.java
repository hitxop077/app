package kvnq9ju;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class MY3jR {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class AAnYcst {
        public static boolean aXYSYCVY(Drawable drawable, int i10) {
            return drawable.setLayoutDirection(i10);
        }

        public static int eszJ2B0a(Drawable drawable) {
            return drawable.getLayoutDirection();
        }
    }

    /* JADX INFO: renamed from: kvnq9ju.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C1533MY3jR {
        public static boolean aXYSYCVY(Drawable drawable) {
            return drawable.canApplyTheme();
        }

        public static void dUI84(Drawable drawable, int i10) {
            drawable.setTint(i10);
        }

        public static ColorFilter eLbhX59K(Drawable drawable) {
            return drawable.getColorFilter();
        }

        public static void eszJ2B0a(Drawable drawable, Resources.Theme theme) {
            drawable.applyTheme(theme);
        }

        public static void ivfTYNl(Drawable drawable, float f10, float f11) {
            drawable.setHotspot(f10, f11);
        }

        public static void oZ7qYn(Drawable drawable, ColorStateList colorStateList) {
            drawable.setTintList(colorStateList);
        }

        public static void osx7Pl0E(Drawable drawable, int i10, int i11, int i12, int i13) {
            drawable.setHotspotBounds(i10, i11, i12, i13);
        }

        public static void rjljd6i(Drawable drawable, PorterDuff.Mode mode) {
            drawable.setTintMode(mode);
        }

        public static void zDWsfFRp(Drawable drawable, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
        }
    }

    public static boolean aXYSYCVY(Drawable drawable) {
        return C1533MY3jR.aXYSYCVY(drawable);
    }

    public static void dUI84(Drawable drawable, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        C1533MY3jR.zDWsfFRp(drawable, resources, xmlPullParser, attributeSet, theme);
    }

    public static void eLbhX59K(Drawable drawable) {
        drawable.clearColorFilter();
    }

    public static void eszJ2B0a(Drawable drawable, Resources.Theme theme) {
        C1533MY3jR.eszJ2B0a(drawable, theme);
    }

    public static ColorFilter ivfTYNl(Drawable drawable) {
        return C1533MY3jR.eLbhX59K(drawable);
    }

    public static void mTWLV(Drawable drawable, PorterDuff.Mode mode) {
        C1533MY3jR.rjljd6i(drawable, mode);
    }

    public static boolean oZ7qYn(Drawable drawable) {
        return drawable.isAutoMirrored();
    }

    public static int osx7Pl0E(Drawable drawable) {
        return AAnYcst.eszJ2B0a(drawable);
    }

    public static void q1ORKN(Drawable drawable, int i10, int i11, int i12, int i13) {
        C1533MY3jR.osx7Pl0E(drawable, i10, i11, i12, i13);
    }

    public static void qLLw0g(Drawable drawable, float f10, float f11) {
        C1533MY3jR.ivfTYNl(drawable, f10, f11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Drawable rJCQt16(Drawable drawable) {
        return drawable instanceof XbU7b ? ((XbU7b) drawable).aXYSYCVY() : drawable;
    }

    public static void rjljd6i(Drawable drawable) {
        drawable.jumpToCurrentState();
    }

    public static boolean uTIfLNK0(Drawable drawable, int i10) {
        return AAnYcst.aXYSYCVY(drawable, i10);
    }

    public static void uYRSwDm(Drawable drawable, int i10) {
        C1533MY3jR.dUI84(drawable, i10);
    }

    public static void yxejkub(Drawable drawable, ColorStateList colorStateList) {
        C1533MY3jR.oZ7qYn(drawable, colorStateList);
    }

    public static int zDWsfFRp(Drawable drawable) {
        return drawable.getAlpha();
    }

    public static void zPJpxWz(Drawable drawable, boolean z10) {
        drawable.setAutoMirrored(z10);
    }

    public static Drawable jAM6dcNA(Drawable drawable) {
        return drawable;
    }
}
