package androidx.compose.ui.platform;

import android.view.View;
import android.view.ViewParent;
import androidx.compose.ui.graphics.EcP69;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class QChIE25g {
    public static Function1 eszJ2B0a = MY3jR.INSTANCE;

    public static final a90ch9.LNd998w dUI84(View view) {
        a90ch9.N1vNRFSd.eLbhX59K(view, 1);
        return a90ch9.N1vNRFSd.aXYSYCVY(view);
    }

    public static final boolean ivfTYNl(View view, View view2) {
        if (Intrinsics.areEqual(view2, view)) {
            return false;
        }
        for (ViewParent parent = view2.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == view) {
                return true;
            }
        }
        return false;
    }

    public static final Function1 oZ7qYn() {
        return eszJ2B0a;
    }

    public static final float osx7Pl0E(float[] fArr, int i10, float[] fArr2, int i11) {
        int i12 = i10 * 4;
        return (fArr[i12] * fArr2[i11]) + (fArr[i12 + 1] * fArr2[4 + i11]) + (fArr[i12 + 2] * fArr2[8 + i11]) + (fArr[i12 + 3] * fArr2[12 + i11]);
    }

    public static final void rjljd6i(float[] fArr, float[] fArr2) {
        float fOsx7Pl0E = osx7Pl0E(fArr2, 0, fArr, 0);
        float fOsx7Pl0E2 = osx7Pl0E(fArr2, 0, fArr, 1);
        float fOsx7Pl0E3 = osx7Pl0E(fArr2, 0, fArr, 2);
        float fOsx7Pl0E4 = osx7Pl0E(fArr2, 0, fArr, 3);
        float fOsx7Pl0E5 = osx7Pl0E(fArr2, 1, fArr, 0);
        float fOsx7Pl0E6 = osx7Pl0E(fArr2, 1, fArr, 1);
        float fOsx7Pl0E7 = osx7Pl0E(fArr2, 1, fArr, 2);
        float fOsx7Pl0E8 = osx7Pl0E(fArr2, 1, fArr, 3);
        float fOsx7Pl0E9 = osx7Pl0E(fArr2, 2, fArr, 0);
        float fOsx7Pl0E10 = osx7Pl0E(fArr2, 2, fArr, 1);
        float fOsx7Pl0E11 = osx7Pl0E(fArr2, 2, fArr, 2);
        float fOsx7Pl0E12 = osx7Pl0E(fArr2, 2, fArr, 3);
        float fOsx7Pl0E13 = osx7Pl0E(fArr2, 3, fArr, 0);
        float fOsx7Pl0E14 = osx7Pl0E(fArr2, 3, fArr, 1);
        float fOsx7Pl0E15 = osx7Pl0E(fArr2, 3, fArr, 2);
        float fOsx7Pl0E16 = osx7Pl0E(fArr2, 3, fArr, 3);
        fArr[0] = fOsx7Pl0E;
        fArr[1] = fOsx7Pl0E2;
        fArr[2] = fOsx7Pl0E3;
        fArr[3] = fOsx7Pl0E4;
        fArr[4] = fOsx7Pl0E5;
        fArr[5] = fOsx7Pl0E6;
        fArr[6] = fOsx7Pl0E7;
        fArr[7] = fOsx7Pl0E8;
        fArr[8] = fOsx7Pl0E9;
        fArr[9] = fOsx7Pl0E10;
        fArr[10] = fOsx7Pl0E11;
        fArr[11] = fOsx7Pl0E12;
        fArr[12] = fOsx7Pl0E13;
        fArr[13] = fOsx7Pl0E14;
        fArr[14] = fOsx7Pl0E15;
        fArr[15] = fOsx7Pl0E16;
    }

    public static final void zPJpxWz(float[] fArr, float f10, float f11, float[] fArr2) {
        EcP69.oZ7qYn(fArr2);
        EcP69.rJCQt16(fArr2, f10, f11, 0.0f, 4, null);
        rjljd6i(fArr, fArr2);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        public static final MY3jR INSTANCE = new MY3jR();

        public MY3jR() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final androidx.compose.ui.text.input.QChIE25g invoke(androidx.compose.ui.text.input.QChIE25g qChIE25g) {
            return qChIE25g;
        }
    }
}
