package ukcyk;

import androidx.compose.ui.input.pointer.IMpOqqn;
import androidx.compose.ui.input.pointer.VI3TfJlk;
import fu36n3.W7Cnq5;
import java.util.List;
import kotlin.collections.ArraysKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class N1vNRFSd {
    public static boolean aXYSYCVY = false;
    public static boolean eszJ2B0a = true;

    public static final float dUI84(float[] fArr, float[] fArr2) {
        int length = fArr.length;
        float f10 = 0.0f;
        for (int i10 = 0; i10 < length; i10++) {
            f10 += fArr[i10] * fArr2[i10];
        }
        return f10;
    }

    public static final void eLbhX59K(LNd998w lNd998w, IMpOqqn iMpOqqn) {
        if (eszJ2B0a) {
            ivfTYNl(lNd998w, iMpOqqn);
        } else {
            zDWsfFRp(lNd998w, iMpOqqn);
        }
    }

    public static final void ivfTYNl(LNd998w lNd998w, IMpOqqn iMpOqqn) {
        if (VI3TfJlk.aXYSYCVY(iMpOqqn)) {
            lNd998w.ivfTYNl();
        }
        if (!VI3TfJlk.zDWsfFRp(iMpOqqn)) {
            List listIvfTYNl = iMpOqqn.ivfTYNl();
            int size = listIvfTYNl.size();
            for (int i10 = 0; i10 < size; i10++) {
                androidx.compose.ui.input.pointer.N1vNRFSd n1vNRFSd = (androidx.compose.ui.input.pointer.N1vNRFSd) listIvfTYNl.get(i10);
                lNd998w.eszJ2B0a(n1vNRFSd.eLbhX59K(), n1vNRFSd.eszJ2B0a());
            }
            lNd998w.eszJ2B0a(iMpOqqn.yxejkub(), iMpOqqn.dUI84());
        }
        if (VI3TfJlk.zDWsfFRp(iMpOqqn) && iMpOqqn.yxejkub() - lNd998w.zDWsfFRp() > 40) {
            lNd998w.ivfTYNl();
        }
        lNd998w.dUI84(iMpOqqn.yxejkub());
    }

    public static final boolean oZ7qYn() {
        return aXYSYCVY;
    }

    public static final float osx7Pl0E(float[] fArr, float[] fArr2, int i10, boolean z10) {
        int i11 = i10 - 1;
        float f10 = fArr2[i11];
        float fSignum = 0.0f;
        int i12 = i11;
        while (i12 > 0) {
            int i13 = i12 - 1;
            float f11 = fArr2[i13];
            if (f10 != f11) {
                float f12 = (z10 ? -fArr[i13] : fArr[i12] - fArr[i13]) / (f10 - f11);
                fSignum += (f12 - (Math.signum(fSignum) * ((float) Math.sqrt(2 * Math.abs(fSignum))))) * Math.abs(f12);
                if (i12 == i11) {
                    fSignum *= 0.5f;
                }
            }
            i12--;
            f10 = f11;
        }
        return Math.signum(fSignum) * ((float) Math.sqrt(2 * Math.abs(fSignum)));
    }

    public static final float[] rjljd6i(float[] fArr, float[] fArr2, int i10, int i11, float[] fArr3) {
        int i12 = i11;
        if (i12 < 1) {
            hery3p.MY3jR.eszJ2B0a("The degree must be at positive integer");
        }
        if (i10 == 0) {
            hery3p.MY3jR.eszJ2B0a("At least one point must be provided");
        }
        if (i12 >= i10) {
            i12 = i10 - 1;
        }
        int i13 = i12 + 1;
        float[][] fArr4 = new float[i13][];
        for (int i14 = 0; i14 < i13; i14++) {
            fArr4[i14] = new float[i10];
        }
        for (int i15 = 0; i15 < i10; i15++) {
            fArr4[0][i15] = 1.0f;
            for (int i16 = 1; i16 < i13; i16++) {
                fArr4[i16][i15] = fArr4[i16 - 1][i15] * fArr[i15];
            }
        }
        float[][] fArr5 = new float[i13][];
        for (int i17 = 0; i17 < i13; i17++) {
            fArr5[i17] = new float[i10];
        }
        float[][] fArr6 = new float[i13][];
        for (int i18 = 0; i18 < i13; i18++) {
            fArr6[i18] = new float[i13];
        }
        int i19 = 0;
        while (i19 < i13) {
            float[] fArr7 = fArr5[i19];
            ArraysKt.copyInto(fArr4[i19], fArr7, 0, 0, i10);
            for (int i20 = 0; i20 < i19; i20++) {
                float[] fArr8 = fArr5[i20];
                float fDUI84 = dUI84(fArr7, fArr8);
                for (int i21 = 0; i21 < i10; i21++) {
                    fArr7[i21] = fArr7[i21] - (fArr8[i21] * fDUI84);
                }
            }
            float fSqrt = (float) Math.sqrt(dUI84(fArr7, fArr7));
            if (fSqrt < 1.0E-6f) {
                fSqrt = 1.0E-6f;
            }
            float f10 = 1.0f / fSqrt;
            for (int i22 = 0; i22 < i10; i22++) {
                fArr7[i22] = fArr7[i22] * f10;
            }
            float[] fArr9 = fArr6[i19];
            int i23 = 0;
            while (i23 < i13) {
                fArr9[i23] = i23 < i19 ? 0.0f : dUI84(fArr7, fArr4[i23]);
                i23++;
            }
            i19++;
        }
        for (int i24 = i12; -1 < i24; i24--) {
            float fDUI85 = dUI84(fArr5[i24], fArr2);
            float[] fArr10 = fArr6[i24];
            int i25 = i24 + 1;
            if (i25 <= i12) {
                int i26 = i12;
                while (true) {
                    fDUI85 -= fArr10[i26] * fArr3[i26];
                    if (i26 != i25) {
                        i26--;
                    }
                }
            }
            fArr3[i24] = fDUI85 / fArr10[i24];
        }
        return fArr3;
    }

    public static final void zDWsfFRp(LNd998w lNd998w, IMpOqqn iMpOqqn) {
        if (VI3TfJlk.aXYSYCVY(iMpOqqn)) {
            lNd998w.osx7Pl0E(iMpOqqn.oZ7qYn());
            lNd998w.ivfTYNl();
        }
        long jQLLw0g = iMpOqqn.qLLw0g();
        List listIvfTYNl = iMpOqqn.ivfTYNl();
        int size = listIvfTYNl.size();
        int i10 = 0;
        while (i10 < size) {
            androidx.compose.ui.input.pointer.N1vNRFSd n1vNRFSd = (androidx.compose.ui.input.pointer.N1vNRFSd) listIvfTYNl.get(i10);
            long jRJCQt16 = W7Cnq5.rJCQt16(n1vNRFSd.aXYSYCVY(), jQLLw0g);
            long jAXYSYCVY = n1vNRFSd.aXYSYCVY();
            lNd998w.osx7Pl0E(W7Cnq5.jAM6dcNA(lNd998w.eLbhX59K(), jRJCQt16));
            lNd998w.eszJ2B0a(n1vNRFSd.eLbhX59K(), lNd998w.eLbhX59K());
            i10++;
            jQLLw0g = jAXYSYCVY;
        }
        lNd998w.osx7Pl0E(W7Cnq5.jAM6dcNA(lNd998w.eLbhX59K(), W7Cnq5.rJCQt16(iMpOqqn.oZ7qYn(), jQLLw0g)));
        lNd998w.eszJ2B0a(iMpOqqn.yxejkub(), lNd998w.eLbhX59K());
    }

    public static final void zPJpxWz(MY3jR[] mY3jRArr, int i10, long j10, float f10) {
        MY3jR mY3jR = mY3jRArr[i10];
        if (mY3jR == null) {
            mY3jRArr[i10] = new MY3jR(j10, f10);
        } else {
            mY3jR.zDWsfFRp(j10);
            mY3jR.eLbhX59K(f10);
        }
    }
}
