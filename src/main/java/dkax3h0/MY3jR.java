package dkax3h0;

import android.animation.TimeInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class MY3jR {
    public static final TimeInterpolator eszJ2B0a = new LinearInterpolator();
    public static final TimeInterpolator aXYSYCVY = new u59z72tu.AAnYcst();
    public static final TimeInterpolator eLbhX59K = new u59z72tu.MY3jR();
    public static final TimeInterpolator zDWsfFRp = new u59z72tu.RFQ3AA8();
    public static final TimeInterpolator ivfTYNl = new DecelerateInterpolator();

    public static float aXYSYCVY(float f10, float f11, float f12, float f13, float f14) {
        if (f14 <= f12) {
            return f10;
        }
        return f14 >= f13 ? f11 : eszJ2B0a(f10, f11, (f14 - f12) / (f13 - f12));
    }

    public static int eLbhX59K(int i10, int i11, float f10) {
        return i10 + Math.round(f10 * (i11 - i10));
    }

    public static float eszJ2B0a(float f10, float f11, float f12) {
        return f10 + (f12 * (f11 - f10));
    }
}
