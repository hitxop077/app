package coil3.util;

import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.VectorDrawable;
import android.os.Build;
import coil3.EY5bX;
import coil3.Qq2TyU2J;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class ZKBAd {
    public static final Bitmap.Config[] aXYSYCVY;
    public static final Bitmap.Config eLbhX59K;
    public static final ColorSpace eszJ2B0a = null;

    static {
        int i10 = Build.VERSION.SDK_INT;
        aXYSYCVY = i10 >= 26 ? new Bitmap.Config[]{Bitmap.Config.ARGB_8888, Bitmap.Config.RGBA_F16} : new Bitmap.Config[]{Bitmap.Config.ARGB_8888};
        eLbhX59K = i10 >= 26 ? Bitmap.Config.HARDWARE : Bitmap.Config.ARGB_8888;
    }

    public static final int aXYSYCVY(Drawable drawable) {
        Bitmap bitmap;
        BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
        return (bitmapDrawable == null || (bitmap = bitmapDrawable.getBitmap()) == null) ? drawable.getIntrinsicHeight() : bitmap.getHeight();
    }

    public static final boolean dUI84(EY5bX eY5bX) {
        return Intrinsics.areEqual(eY5bX.eLbhX59K(), "file") && Intrinsics.areEqual(CollectionsKt.firstOrNull(Qq2TyU2J.osx7Pl0E(eY5bX)), "android_asset");
    }

    public static final ColorSpace eLbhX59K() {
        return eszJ2B0a;
    }

    public static final Bitmap.Config eszJ2B0a() {
        return eLbhX59K;
    }

    public static final Bitmap.Config[] ivfTYNl() {
        return aXYSYCVY;
    }

    public static final boolean oZ7qYn(Drawable drawable) {
        return (drawable instanceof VectorDrawable) || (drawable instanceof j7p73.W7Cnq5);
    }

    public static final int osx7Pl0E(Drawable drawable) {
        Bitmap bitmap;
        BitmapDrawable bitmapDrawable = drawable instanceof BitmapDrawable ? (BitmapDrawable) drawable : null;
        return (bitmapDrawable == null || (bitmap = bitmapDrawable.getBitmap()) == null) ? drawable.getIntrinsicWidth() : bitmap.getWidth();
    }

    public static final void rjljd6i(coil3.SFMiYa sFMiYa) {
        if (sFMiYa instanceof coil3.MY3jR) {
            ((coil3.MY3jR) sFMiYa).zDWsfFRp().prepareToDraw();
        }
    }

    public static final int zDWsfFRp(Configuration configuration) {
        return configuration.uiMode & 48;
    }
}
