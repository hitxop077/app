package androidx.compose.ui.text;

import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class ECK8f {
    public static final long aXYSYCVY(int i10, int i11) {
        return Kuh1mAB7.eLbhX59K(zDWsfFRp(i10, i11));
    }

    public static final long eLbhX59K(long j10, int i10, int i11) {
        int iCoerceIn = RangesKt.coerceIn(Kuh1mAB7.uYRSwDm(j10), i10, i11);
        int iCoerceIn2 = RangesKt.coerceIn(Kuh1mAB7.rjljd6i(j10), i10, i11);
        return (iCoerceIn == Kuh1mAB7.uYRSwDm(j10) && iCoerceIn2 == Kuh1mAB7.rjljd6i(j10)) ? j10 : aXYSYCVY(iCoerceIn, iCoerceIn2);
    }

    public static final long eszJ2B0a(int i10) {
        return aXYSYCVY(i10, i10);
    }

    public static final String ivfTYNl(CharSequence charSequence, long j10) {
        return charSequence.subSequence(Kuh1mAB7.q1ORKN(j10), Kuh1mAB7.qLLw0g(j10)).toString();
    }

    public static final long zDWsfFRp(int i10, int i11) {
        if (i10 < 0) {
            throw new IllegalArgumentException(("start cannot be negative. [start: " + i10 + ", end: " + i11 + ']').toString());
        }
        if (i11 >= 0) {
            return (((long) i11) & 4294967295L) | (((long) i10) << 32);
        }
        throw new IllegalArgumentException(("end cannot be negative. [start: " + i10 + ", end: " + i11 + ']').toString());
    }
}
