package androidx.compose.foundation.pager;

import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class PGzD6265 implements IMpOqqn {
    public final int aXYSYCVY;

    public PGzD6265(int i10) {
        this.aXYSYCVY = i10;
    }

    public boolean equals(Object obj) {
        return (obj instanceof PGzD6265) && this.aXYSYCVY == ((PGzD6265) obj).aXYSYCVY;
    }

    @Override // androidx.compose.foundation.pager.IMpOqqn
    public int eszJ2B0a(int i10, int i11, float f10, int i12, int i13) {
        long j10 = i10;
        return RangesKt.coerceIn(i11, (int) RangesKt.coerceAtLeast(j10 - ((long) this.aXYSYCVY), 0L), (int) RangesKt.coerceAtMost(j10 + ((long) this.aXYSYCVY), 2147483647L));
    }

    public int hashCode() {
        return Integer.hashCode(this.aXYSYCVY);
    }
}
