package androidx.compose.ui.graphics;

import android.graphics.Shader;
import android.os.Build;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class DrXCNOo9 {
    public static final Shader.TileMode eszJ2B0a(int i10) {
        RVhqXS.MY3jR mY3jR = RVhqXS.eszJ2B0a;
        if (RVhqXS.osx7Pl0E(i10, mY3jR.eszJ2B0a())) {
            return Shader.TileMode.CLAMP;
        }
        if (RVhqXS.osx7Pl0E(i10, mY3jR.zDWsfFRp())) {
            return Shader.TileMode.REPEAT;
        }
        if (RVhqXS.osx7Pl0E(i10, mY3jR.eLbhX59K())) {
            return Shader.TileMode.MIRROR;
        }
        if (RVhqXS.osx7Pl0E(i10, mY3jR.aXYSYCVY())) {
            return Build.VERSION.SDK_INT >= 31 ? JWMyM.eszJ2B0a.aXYSYCVY() : Shader.TileMode.CLAMP;
        }
        return Shader.TileMode.CLAMP;
    }
}
