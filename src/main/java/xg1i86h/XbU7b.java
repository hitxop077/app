package xg1i86h;

import android.graphics.BlendMode;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class XbU7b {
    public static final ThreadLocal eszJ2B0a = new ThreadLocal();

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public static void eszJ2B0a(Paint paint, Object obj) {
            paint.setBlendMode((BlendMode) obj);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static boolean eszJ2B0a(Paint paint, String str) {
            return paint.hasGlyph(str);
        }
    }

    public static boolean aXYSYCVY(Paint paint, xg1i86h.AAnYcst aAnYcst) {
        if (Build.VERSION.SDK_INT >= 29) {
            AAnYcst.eszJ2B0a(paint, aAnYcst != null ? RFQ3AA8.AAnYcst.eszJ2B0a(aAnYcst) : null);
            return true;
        }
        if (aAnYcst == null) {
            paint.setXfermode(null);
            return true;
        }
        PorterDuff.Mode modeEszJ2B0a = RFQ3AA8.eszJ2B0a(aAnYcst);
        paint.setXfermode(modeEszJ2B0a != null ? new PorterDuffXfermode(modeEszJ2B0a) : null);
        return modeEszJ2B0a != null;
    }

    public static boolean eszJ2B0a(Paint paint, String str) {
        return MY3jR.eszJ2B0a(paint, str);
    }
}
