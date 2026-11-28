package androidx.compose.ui.platform;

import android.graphics.Matrix;
import androidx.compose.ui.graphics.EcP69;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class CpUzy {
    public Matrix aXYSYCVY;
    public Matrix eLbhX59K;
    public final Function2 eszJ2B0a;
    public float[] ivfTYNl;
    public float[] zDWsfFRp;
    public boolean osx7Pl0E = true;
    public boolean dUI84 = true;
    public boolean oZ7qYn = true;

    public CpUzy(Function2 function2) {
        this.eszJ2B0a = function2;
    }

    public final float[] aXYSYCVY(Object obj) {
        float[] fArrELbhX59K = this.zDWsfFRp;
        if (fArrELbhX59K == null) {
            fArrELbhX59K = EcP69.eLbhX59K(null, 1, null);
            this.zDWsfFRp = fArrELbhX59K;
        }
        if (!this.osx7Pl0E) {
            return fArrELbhX59K;
        }
        Matrix matrix = this.aXYSYCVY;
        if (matrix == null) {
            matrix = new Matrix();
            this.aXYSYCVY = matrix;
        }
        this.eszJ2B0a.invoke(obj, matrix);
        Matrix matrix2 = this.eLbhX59K;
        if (matrix2 == null || !Intrinsics.areEqual(matrix, matrix2)) {
            androidx.compose.ui.graphics.CWlPQz9u.aXYSYCVY(fArrELbhX59K, matrix);
            this.aXYSYCVY = matrix2;
            this.eLbhX59K = matrix;
        }
        this.osx7Pl0E = false;
        return fArrELbhX59K;
    }

    public final void eLbhX59K() {
        this.osx7Pl0E = true;
        this.dUI84 = true;
    }

    public final float[] eszJ2B0a(Object obj) {
        float[] fArrELbhX59K = this.ivfTYNl;
        if (fArrELbhX59K == null) {
            fArrELbhX59K = EcP69.eLbhX59K(null, 1, null);
            this.ivfTYNl = fArrELbhX59K;
        }
        if (this.dUI84) {
            this.oZ7qYn = LzHtV.eszJ2B0a(aXYSYCVY(obj), fArrELbhX59K);
            this.dUI84 = false;
        }
        if (this.oZ7qYn) {
            return fArrELbhX59K;
        }
        return null;
    }
}
