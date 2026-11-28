package androidx.collection;

import java.util.Arrays;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class PGzD6265 extends VVpVRy {
    public /* synthetic */ PGzD6265(int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 16 : i10);
    }

    public final void dUI84(int i10, int i11) {
        int i12;
        if (i10 < 0 || i10 > (i12 = this.aXYSYCVY)) {
            throw new IndexOutOfBoundsException("Index " + i10 + " must be in 0.." + this.aXYSYCVY);
        }
        zPJpxWz(i12 + 1);
        int[] iArr = this.eszJ2B0a;
        int i13 = this.aXYSYCVY;
        if (i10 != i13) {
            ArraysKt.copyInto(iArr, iArr, i10 + 1, i10, i13);
        }
        iArr[i10] = i11;
        this.aXYSYCVY++;
    }

    public final boolean oZ7qYn(int i10) {
        zPJpxWz(this.aXYSYCVY + 1);
        int[] iArr = this.eszJ2B0a;
        int i11 = this.aXYSYCVY;
        iArr[i11] = i10;
        this.aXYSYCVY = i11 + 1;
        return true;
    }

    public final int q1ORKN(int i10) {
        int i11;
        if (i10 < 0 || i10 >= (i11 = this.aXYSYCVY)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Index ");
            sb2.append(i10);
            sb2.append(" must be in 0..");
            sb2.append(this.aXYSYCVY - 1);
            throw new IndexOutOfBoundsException(sb2.toString());
        }
        int[] iArr = this.eszJ2B0a;
        int i12 = iArr[i10];
        if (i10 != i11 - 1) {
            ArraysKt.copyInto(iArr, iArr, i10, i10 + 1, i11);
        }
        this.aXYSYCVY--;
        return i12;
    }

    public final void qLLw0g(int[] elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        rjljd6i(this.aXYSYCVY, elements);
    }

    public final boolean rjljd6i(int i10, int[] elements) {
        int i11;
        Intrinsics.checkNotNullParameter(elements, "elements");
        if (i10 < 0 || i10 > (i11 = this.aXYSYCVY)) {
            throw new IndexOutOfBoundsException("Index " + i10 + " must be in 0.." + this.aXYSYCVY);
        }
        if (elements.length == 0) {
            return false;
        }
        zPJpxWz(i11 + elements.length);
        int[] iArr = this.eszJ2B0a;
        int i12 = this.aXYSYCVY;
        if (i10 != i12) {
            ArraysKt.copyInto(iArr, iArr, elements.length + i10, i10, i12);
        }
        ArraysKt.copyInto$default(elements, iArr, i10, 0, 0, 12, (Object) null);
        this.aXYSYCVY += elements.length;
        return true;
    }

    public final int uTIfLNK0(int i10, int i11) {
        if (i10 >= 0 && i10 < this.aXYSYCVY) {
            int[] iArr = this.eszJ2B0a;
            int i12 = iArr[i10];
            iArr[i10] = i11;
            return i12;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("set index ");
        sb2.append(i10);
        sb2.append(" must be between 0 .. ");
        sb2.append(this.aXYSYCVY - 1);
        throw new IndexOutOfBoundsException(sb2.toString());
    }

    public final void uYRSwDm() {
        int i10 = this.aXYSYCVY;
        if (i10 == 0) {
            return;
        }
        ArraysKt.sort(this.eszJ2B0a, 0, i10);
    }

    public final void zPJpxWz(int i10) {
        int[] iArr = this.eszJ2B0a;
        if (iArr.length < i10) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, Math.max(i10, (iArr.length * 3) / 2));
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.eszJ2B0a = iArrCopyOf;
        }
    }

    public PGzD6265(int i10) {
        super(i10, null);
    }
}
