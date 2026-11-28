package xg1i86h;

import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class MY3jR {

    /* JADX INFO: renamed from: xg1i86h.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static class C2335MY3jR {
        public static ColorFilter eszJ2B0a(int i10, Object obj) {
            return new BlendModeColorFilter(i10, (BlendMode) obj);
        }
    }

    public static ColorFilter eszJ2B0a(int i10, AAnYcst aAnYcst) {
        if (Build.VERSION.SDK_INT >= 29) {
            Object objEszJ2B0a = RFQ3AA8.AAnYcst.eszJ2B0a(aAnYcst);
            if (objEszJ2B0a != null) {
                return C2335MY3jR.eszJ2B0a(i10, objEszJ2B0a);
            }
            return null;
        }
        PorterDuff.Mode modeEszJ2B0a = RFQ3AA8.eszJ2B0a(aAnYcst);
        if (modeEszJ2B0a != null) {
            return new PorterDuffColorFilter(i10, modeEszJ2B0a);
        }
        return null;
    }
}
