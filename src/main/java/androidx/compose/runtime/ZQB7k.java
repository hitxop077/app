package androidx.compose.runtime;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ZQB7k {
    public int aXYSYCVY;
    public int[] eszJ2B0a = new int[10];

    public final int aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final int dUI84() {
        return this.eszJ2B0a[this.aXYSYCVY - 2];
    }

    public final int eLbhX59K(int i10) {
        int i11 = this.aXYSYCVY;
        for (int i12 = 0; i12 < i11; i12++) {
            if (this.eszJ2B0a[i12] == i10) {
                return i12;
            }
        }
        return -1;
    }

    public final void eszJ2B0a() {
        this.aXYSYCVY = 0;
    }

    public final int ivfTYNl() {
        return this.eszJ2B0a[this.aXYSYCVY - 1];
    }

    public final int oZ7qYn(int i10) {
        return this.aXYSYCVY > 0 ? ivfTYNl() : i10;
    }

    public final int osx7Pl0E(int i10) {
        return this.eszJ2B0a[i10];
    }

    public final int rjljd6i() {
        int[] iArr = this.eszJ2B0a;
        int i10 = this.aXYSYCVY - 1;
        this.aXYSYCVY = i10;
        return iArr[i10];
    }

    public final boolean zDWsfFRp() {
        return this.aXYSYCVY == 0;
    }

    public final void zPJpxWz(int i10) {
        int i11 = this.aXYSYCVY;
        int[] iArr = this.eszJ2B0a;
        if (i11 >= iArr.length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.eszJ2B0a = iArrCopyOf;
        }
        int[] iArr2 = this.eszJ2B0a;
        int i12 = this.aXYSYCVY;
        this.aXYSYCVY = i12 + 1;
        iArr2[i12] = i10;
    }
}
