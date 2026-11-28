package androidx.compose.ui.graphics;

import android.graphics.Bitmap;
import android.os.Build;
import android.util.DisplayMetrics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class YcaGN {
    public static final Bitmap aXYSYCVY(ZwLPSrZ zwLPSrZ) {
        if (zwLPSrZ instanceof UvR31Td) {
            return ((UvR31Td) zwLPSrZ).eLbhX59K();
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Bitmap");
    }

    public static final ZwLPSrZ eLbhX59K(Bitmap bitmap) {
        return new UvR31Td(bitmap);
    }

    public static final ZwLPSrZ eszJ2B0a(int i10, int i11, int i12, boolean z10, androidx.compose.ui.graphics.colorspace.RFQ3AA8 rfq3aa8) {
        Bitmap bitmapCreateBitmap;
        Bitmap.Config configZDWsfFRp = zDWsfFRp(i12);
        if (Build.VERSION.SDK_INT >= 26) {
            bitmapCreateBitmap = TPlO3.aXYSYCVY(i10, i11, i12, z10, rfq3aa8);
        } else {
            bitmapCreateBitmap = Bitmap.createBitmap((DisplayMetrics) null, i10, i11, configZDWsfFRp);
            bitmapCreateBitmap.setHasAlpha(z10);
        }
        return new UvR31Td(bitmapCreateBitmap);
    }

    public static final int ivfTYNl(Bitmap.Config config) {
        if (config == Bitmap.Config.ALPHA_8) {
            return TYys0Y.aXYSYCVY.eszJ2B0a();
        }
        if (config == Bitmap.Config.RGB_565) {
            return TYys0Y.aXYSYCVY.ivfTYNl();
        }
        if (config == Bitmap.Config.ARGB_4444) {
            return TYys0Y.aXYSYCVY.aXYSYCVY();
        }
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 26 || config != Bitmap.Config.RGBA_F16) {
            return (i10 < 26 || config != Bitmap.Config.HARDWARE) ? TYys0Y.aXYSYCVY.aXYSYCVY() : TYys0Y.aXYSYCVY.zDWsfFRp();
        }
        return TYys0Y.aXYSYCVY.eLbhX59K();
    }

    public static final Bitmap.Config zDWsfFRp(int i10) {
        TYys0Y.MY3jR mY3jR = TYys0Y.aXYSYCVY;
        if (TYys0Y.rjljd6i(i10, mY3jR.aXYSYCVY())) {
            return Bitmap.Config.ARGB_8888;
        }
        if (TYys0Y.rjljd6i(i10, mY3jR.eszJ2B0a())) {
            return Bitmap.Config.ALPHA_8;
        }
        if (TYys0Y.rjljd6i(i10, mY3jR.ivfTYNl())) {
            return Bitmap.Config.RGB_565;
        }
        int i11 = Build.VERSION.SDK_INT;
        if (i11 < 26 || !TYys0Y.rjljd6i(i10, mY3jR.eLbhX59K())) {
            return (i11 < 26 || !TYys0Y.rjljd6i(i10, mY3jR.zDWsfFRp())) ? Bitmap.Config.ARGB_8888 : Bitmap.Config.HARDWARE;
        }
        return Bitmap.Config.RGBA_F16;
    }
}
