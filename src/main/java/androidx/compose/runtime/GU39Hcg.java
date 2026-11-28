package androidx.compose.runtime;

import java.util.Arrays;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GU39Hcg {
    public long aXYSYCVY;
    public long[] eLbhX59K;
    public long eszJ2B0a;

    public final int aXYSYCVY() {
        long[] jArr = this.eLbhX59K;
        if (jArr != null) {
            return (jArr.length + 2) * 64;
        }
        return 128;
    }

    public final int eLbhX59K(int i10) {
        int iAXYSYCVY = aXYSYCVY();
        while (i10 < iAXYSYCVY) {
            if (!eszJ2B0a(i10)) {
                return i10;
            }
            i10++;
        }
        return IntCompanionObject.MAX_VALUE;
    }

    public final boolean eszJ2B0a(int i10) {
        int i11;
        if (i10 < 0 || i10 >= aXYSYCVY()) {
            throw new IllegalStateException(("Index " + i10 + " out of bound").toString());
        }
        if (i10 < 64) {
            return ((1 << i10) & this.eszJ2B0a) != 0;
        }
        if (i10 < 128) {
            return ((1 << (i10 - 64)) & this.aXYSYCVY) != 0;
        }
        long[] jArr = this.eLbhX59K;
        if (jArr != null && (i11 = (i10 / 64) - 2) < jArr.length) {
            return ((1 << (i10 % 64)) & jArr[i11]) != 0;
        }
        return false;
    }

    public final void ivfTYNl(int i10, int i11) {
        while (i10 < i11) {
            zDWsfFRp(i10, true);
            i10++;
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("BitVector [");
        int iAXYSYCVY = aXYSYCVY();
        boolean z10 = true;
        for (int i10 = 0; i10 < iAXYSYCVY; i10++) {
            if (eszJ2B0a(i10)) {
                if (!z10) {
                    sb2.append(", ");
                }
                sb2.append(i10);
                z10 = false;
            }
        }
        sb2.append(']');
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public final void zDWsfFRp(int i10, boolean z10) {
        if (i10 < 64) {
            long j10 = 1 << i10;
            this.eszJ2B0a = z10 ? this.eszJ2B0a | j10 : this.eszJ2B0a & (~j10);
            return;
        }
        if (i10 < 128) {
            long j11 = 1 << (i10 - 64);
            this.aXYSYCVY = z10 ? this.aXYSYCVY | j11 : this.aXYSYCVY & (~j11);
            return;
        }
        int i11 = i10 / 64;
        int i12 = i11 - 2;
        long j12 = 1 << (i10 % 64);
        long[] jArrCopyOf = this.eLbhX59K;
        if (jArrCopyOf == null) {
            jArrCopyOf = new long[i11 - 1];
            this.eLbhX59K = jArrCopyOf;
        }
        if (i12 >= jArrCopyOf.length) {
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i11 - 1);
            Intrinsics.checkNotNullExpressionValue(jArrCopyOf, "copyOf(this, newSize)");
            this.eLbhX59K = jArrCopyOf;
        }
        long j13 = jArrCopyOf[i12];
        jArrCopyOf[i12] = z10 ? j12 | j13 : (~j12) & j13;
    }
}
