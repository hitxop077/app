package agldv11;

import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class N1vNRFSd extends Drawable {
    public static final double eszJ2B0a = Math.cos(Math.toRadians(45.0d));

    public static float aXYSYCVY(float f10, float f11, boolean z10) {
        return z10 ? (float) (((double) (f10 * 1.5f)) + ((1.0d - eszJ2B0a) * ((double) f11))) : f10 * 1.5f;
    }

    public static float eszJ2B0a(float f10, float f11, boolean z10) {
        return z10 ? (float) (((double) f10) + ((1.0d - eszJ2B0a) * ((double) f11))) : f10;
    }
}
