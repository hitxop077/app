package qukrtz9r;

import android.opengl.Matrix;
import t3jmd7k.UjGBKKw;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RFQ3AA8 {
    public boolean zDWsfFRp;
    public final float[] eszJ2B0a = new float[16];
    public final float[] aXYSYCVY = new float[16];
    public final UjGBKKw eLbhX59K = new UjGBKKw();

    public static void aXYSYCVY(float[] fArr, float[] fArr2) {
        float f10 = fArr2[0];
        float f11 = -fArr2[1];
        float f12 = -fArr2[2];
        float length = Matrix.length(f10, f11, f12);
        if (length != 0.0f) {
            Matrix.setRotateM(fArr, 0, (float) Math.toDegrees(length), f10 / length, f11 / length, f12 / length);
        } else {
            Matrix.setIdentityM(fArr, 0);
        }
    }

    public static void eszJ2B0a(float[] fArr, float[] fArr2) {
        Matrix.setIdentityM(fArr, 0);
        float f10 = fArr2[10];
        float f11 = fArr2[8];
        float fSqrt = (float) Math.sqrt((f10 * f10) + (f11 * f11));
        float f12 = fArr2[10];
        fArr[0] = f12 / fSqrt;
        float f13 = fArr2[8];
        fArr[2] = f13 / fSqrt;
        fArr[8] = (-f13) / fSqrt;
        fArr[10] = f12 / fSqrt;
    }

    public boolean eLbhX59K(float[] fArr, long j10) {
        float[] fArr2 = (float[]) this.eLbhX59K.zPJpxWz(j10);
        if (fArr2 == null) {
            return false;
        }
        aXYSYCVY(this.aXYSYCVY, fArr2);
        if (!this.zDWsfFRp) {
            eszJ2B0a(this.eszJ2B0a, this.aXYSYCVY);
            this.zDWsfFRp = true;
        }
        Matrix.multiplyMM(fArr, 0, this.eszJ2B0a, 0, this.aXYSYCVY, 0);
        return true;
    }

    public void ivfTYNl(long j10, float[] fArr) {
        this.eLbhX59K.eszJ2B0a(j10, fArr);
    }

    public void zDWsfFRp() {
        this.eLbhX59K.eLbhX59K();
        this.zDWsfFRp = false;
    }
}
