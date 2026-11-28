package androidx.compose.ui.node;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AL02fFI {
    public int[] aXYSYCVY = new int[16];
    public androidx.compose.runtime.collection.AAnYcst[] eLbhX59K = new androidx.compose.runtime.collection.AAnYcst[16];
    public int eszJ2B0a;

    public final Object aXYSYCVY() {
        int i10 = this.eszJ2B0a;
        if (i10 <= 0) {
            throw new IllegalStateException("Cannot call pop() on an empty stack. Guard with a call to isNotEmpty()");
        }
        int i11 = i10 - 1;
        int i12 = this.aXYSYCVY[i11];
        androidx.compose.runtime.collection.AAnYcst aAnYcst = this.eLbhX59K[i11];
        Intrinsics.checkNotNull(aAnYcst);
        if (i12 > 0) {
            int[] iArr = this.aXYSYCVY;
            iArr[i11] = iArr[i11] - 1;
        } else if (i12 == 0) {
            this.eLbhX59K[i11] = null;
            this.eszJ2B0a--;
        }
        return aAnYcst.oyaOvpOs()[i12];
    }

    public final void eLbhX59K(androidx.compose.runtime.collection.AAnYcst aAnYcst) {
        if (aAnYcst.c1pvtY()) {
            return;
        }
        int i10 = this.eszJ2B0a;
        int[] iArr = this.aXYSYCVY;
        if (i10 >= iArr.length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.aXYSYCVY = iArrCopyOf;
            androidx.compose.runtime.collection.AAnYcst[] aAnYcstArr = this.eLbhX59K;
            Object[] objArrCopyOf = Arrays.copyOf(aAnYcstArr, aAnYcstArr.length * 2);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.eLbhX59K = (androidx.compose.runtime.collection.AAnYcst[]) objArrCopyOf;
        }
        this.aXYSYCVY[i10] = aAnYcst.bsO5Vo() - 1;
        this.eLbhX59K[i10] = aAnYcst;
        this.eszJ2B0a++;
    }

    public final boolean eszJ2B0a() {
        int i10 = this.eszJ2B0a;
        return i10 > 0 && this.aXYSYCVY[i10 - 1] >= 0;
    }
}
