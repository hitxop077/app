package androidx.compose.ui.node;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class H8UuVVi {
    public int aXYSYCVY;
    public int[] eszJ2B0a;

    public H8UuVVi(int i10) {
        this.eszJ2B0a = new int[i10];
    }

    public final int aXYSYCVY(int i10) {
        return this.eszJ2B0a[i10];
    }

    public final void dUI84(int i10, int i11, int i12) {
        int i13 = this.aXYSYCVY;
        int i14 = i13 + 3;
        int[] iArr = this.eszJ2B0a;
        if (i14 >= iArr.length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.eszJ2B0a = iArrCopyOf;
        }
        int[] iArr2 = this.eszJ2B0a;
        iArr2[i13] = i10 + i12;
        iArr2[i13 + 1] = i11 + i12;
        iArr2[i13 + 2] = i12;
        this.aXYSYCVY = i14;
    }

    public final int eLbhX59K() {
        return this.aXYSYCVY;
    }

    public final boolean eszJ2B0a(int i10, int i11) {
        int[] iArr = this.eszJ2B0a;
        int i12 = iArr[i10];
        int i13 = iArr[i11];
        return i12 < i13 || (i12 == i13 && iArr[i10 + 1] <= iArr[i11 + 1]);
    }

    public final int ivfTYNl(int i10, int i11, int i12) {
        int i13 = i10 - i12;
        while (i10 < i11) {
            if (eszJ2B0a(i10, i11)) {
                i13 += i12;
                qLLw0g(i13, i10);
            }
            i10 += i12;
        }
        int i14 = i13 + i12;
        qLLw0g(i14, i11);
        return i14;
    }

    public final void oZ7qYn(int i10, int i11, int i12, int i13) {
        int i14 = this.aXYSYCVY;
        int i15 = i14 + 4;
        int[] iArr = this.eszJ2B0a;
        if (i15 >= iArr.length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.eszJ2B0a = iArrCopyOf;
        }
        int[] iArr2 = this.eszJ2B0a;
        iArr2[i14] = i10;
        iArr2[i14 + 1] = i11;
        iArr2[i14 + 2] = i12;
        iArr2[i14 + 3] = i13;
        this.aXYSYCVY = i15;
    }

    public final int osx7Pl0E() {
        int[] iArr = this.eszJ2B0a;
        int i10 = this.aXYSYCVY - 1;
        this.aXYSYCVY = i10;
        return iArr[i10];
    }

    public final void qLLw0g(int i10, int i11) {
        int[] iArr = this.eszJ2B0a;
        ZQB7k.rjljd6i(iArr, i10, i11);
        ZQB7k.rjljd6i(iArr, i10 + 1, i11 + 1);
        ZQB7k.rjljd6i(iArr, i10 + 2, i11 + 2);
    }

    public final void rjljd6i(int i10, int i11, int i12) {
        if (i10 < i11) {
            int iIvfTYNl = ivfTYNl(i10, i11, i12);
            rjljd6i(i10, iIvfTYNl - i12, i12);
            rjljd6i(iIvfTYNl + i12, i11, i12);
        }
    }

    public final boolean zDWsfFRp() {
        return this.aXYSYCVY != 0;
    }

    public final void zPJpxWz() {
        int i10 = this.aXYSYCVY;
        if (!(i10 % 3 == 0)) {
            hery3p.MY3jR.aXYSYCVY("Array size not a multiple of 3");
        }
        if (i10 > 3) {
            rjljd6i(0, i10 - 3, 3);
        }
    }
}
