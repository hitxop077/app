package irvr1b;

import android.opengl.Matrix;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class O5Z56VT6 {
    public static final float[] eszJ2B0a = new float[16];

    public static void aXYSYCVY(float[] fArr, float f10, float f11) {
        Matrix.translateM(fArr, 0, f10, f11, 0.0f);
    }

    public static void eLbhX59K(float[] fArr, float f10, float f11, float f12) {
        aXYSYCVY(fArr, f11, f12);
        Matrix.rotateM(fArr, 0, f10, 0.0f, 0.0f, 1.0f);
        eszJ2B0a(fArr, f11, f12);
    }

    public static void eszJ2B0a(float[] fArr, float f10, float f11) {
        Matrix.translateM(fArr, 0, -f10, -f11, 0.0f);
    }

    public static void zDWsfFRp(float[] fArr, float f10) {
        aXYSYCVY(fArr, 0.0f, f10);
        Matrix.scaleM(fArr, 0, 1.0f, -1.0f, 1.0f);
        eszJ2B0a(fArr, 0.0f, f10);
    }
}
