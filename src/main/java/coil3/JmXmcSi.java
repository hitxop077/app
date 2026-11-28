package coil3;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class JmXmcSi {
    public static final MY3jR aXYSYCVY(Bitmap bitmap, boolean z10) {
        return new MY3jR(bitmap, z10);
    }

    public static final SFMiYa eLbhX59K(Drawable drawable) {
        return drawable instanceof BitmapDrawable ? zDWsfFRp(((BitmapDrawable) drawable).getBitmap(), false, 1, null) : new HicDZW(drawable, false);
    }

    public static final Drawable eszJ2B0a(SFMiYa sFMiYa, Resources resources) {
        if (sFMiYa instanceof HicDZW) {
            return ((HicDZW) sFMiYa).zDWsfFRp();
        }
        return sFMiYa instanceof MY3jR ? new BitmapDrawable(resources, ((MY3jR) sFMiYa).zDWsfFRp()) : new U080F(sFMiYa);
    }

    public static /* synthetic */ MY3jR zDWsfFRp(Bitmap bitmap, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        return aXYSYCVY(bitmap, z10);
    }
}
