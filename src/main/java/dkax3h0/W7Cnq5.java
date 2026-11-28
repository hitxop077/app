package dkax3h0;

import android.animation.TypeEvaluator;
import android.graphics.Matrix;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class W7Cnq5 implements TypeEvaluator {
    public final float[] eszJ2B0a = new float[9];
    public final float[] aXYSYCVY = new float[9];
    public final Matrix eLbhX59K = new Matrix();

    public Matrix eszJ2B0a(float f10, Matrix matrix, Matrix matrix2) {
        matrix.getValues(this.eszJ2B0a);
        matrix2.getValues(this.aXYSYCVY);
        for (int i10 = 0; i10 < 9; i10++) {
            float[] fArr = this.aXYSYCVY;
            float f11 = fArr[i10];
            float f12 = this.eszJ2B0a[i10];
            fArr[i10] = f12 + ((f11 - f12) * f10);
        }
        this.eLbhX59K.setValues(this.aXYSYCVY);
        return this.eLbhX59K;
    }
}
