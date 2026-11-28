package ukcyk;

import androidx.compose.ui.input.pointer.RkdvoZ;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AAnYcst {
    public long[] aXYSYCVY = new long[2];
    public int eszJ2B0a;

    public final boolean aXYSYCVY(long j10) {
        return eszJ2B0a(j10);
    }

    public final boolean dUI84() {
        return this.eszJ2B0a == 0;
    }

    public final void eLbhX59K() {
        this.eszJ2B0a = 0;
    }

    public final boolean eszJ2B0a(long j10) {
        if (zDWsfFRp(j10)) {
            return false;
        }
        qLLw0g(this.eszJ2B0a, j10);
        return true;
    }

    public final long ivfTYNl(int i10) {
        return RkdvoZ.aXYSYCVY(this.aXYSYCVY[i10]);
    }

    public final boolean oZ7qYn(long j10) {
        int i10 = this.eszJ2B0a;
        for (int i11 = 0; i11 < i10; i11++) {
            if (j10 == ivfTYNl(i11)) {
                zPJpxWz(i11);
                return true;
            }
        }
        return false;
    }

    public final int osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public final void qLLw0g(int i10, long j10) {
        long[] jArr = this.aXYSYCVY;
        if (i10 >= jArr.length) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, Math.max(i10 + 1, jArr.length * 2));
            Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(this, newSize)");
            this.aXYSYCVY = jArrCopyOf;
        }
        this.aXYSYCVY[i10] = j10;
        if (i10 >= this.eszJ2B0a) {
            this.eszJ2B0a = i10 + 1;
        }
    }

    public final boolean rjljd6i(long j10) {
        return oZ7qYn(j10);
    }

    public final boolean zDWsfFRp(long j10) {
        int i10 = this.eszJ2B0a;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.aXYSYCVY[i11] == j10) {
                return true;
            }
        }
        return false;
    }

    public final boolean zPJpxWz(int i10) {
        int i11 = this.eszJ2B0a;
        if (i10 >= i11) {
            return false;
        }
        int i12 = i11 - 1;
        while (i10 < i12) {
            long[] jArr = this.aXYSYCVY;
            int i13 = i10 + 1;
            jArr[i10] = jArr[i13];
            i10 = i13;
        }
        this.eszJ2B0a--;
        return true;
    }
}
