package fxz8mb;

import kotlin.KotlinNothingValueException;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class RFQ3AA8 {
    public static /* synthetic */ long aXYSYCVY(int i10, int i11, int i12, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i10 = 0;
        }
        if ((i14 & 2) != 0) {
            i11 = Integer.MAX_VALUE;
        }
        if ((i14 & 4) != 0) {
            i12 = 0;
        }
        if ((i14 & 8) != 0) {
            i13 = Integer.MAX_VALUE;
        }
        return eszJ2B0a(i10, i11, i12, i13);
    }

    public static final long dUI84(long j10, long j11) {
        return eszJ2B0a(RangesKt.coerceIn(AAnYcst.uYRSwDm(j11), AAnYcst.uYRSwDm(j10), AAnYcst.q1ORKN(j10)), RangesKt.coerceIn(AAnYcst.q1ORKN(j11), AAnYcst.uYRSwDm(j10), AAnYcst.q1ORKN(j10)), RangesKt.coerceIn(AAnYcst.uTIfLNK0(j11), AAnYcst.uTIfLNK0(j10), AAnYcst.qLLw0g(j10)), RangesKt.coerceIn(AAnYcst.qLLw0g(j11), AAnYcst.uTIfLNK0(j10), AAnYcst.qLLw0g(j10)));
    }

    public static final long eszJ2B0a(int i10, int i11, int i12, int i13) {
        boolean z10 = false;
        if (!(i11 >= i10)) {
            VVpVRy.eszJ2B0a("maxWidth(" + i11 + ") must be >= than minWidth(" + i10 + ')');
        }
        if (!(i13 >= i12)) {
            VVpVRy.eszJ2B0a("maxHeight(" + i13 + ") must be >= than minHeight(" + i12 + ')');
        }
        if (i10 >= 0 && i12 >= 0) {
            z10 = true;
        }
        if (!z10) {
            VVpVRy.eszJ2B0a("minWidth(" + i10 + ") and minHeight(" + i12 + ") must be >= 0");
        }
        return zPJpxWz(i10, i11, i12, i13);
    }

    public static final int ivfTYNl(int i10) {
        if (i10 < 8191) {
            return 13;
        }
        if (i10 < 32767) {
            return 15;
        }
        if (i10 < 65535) {
            return 16;
        }
        return i10 < 262143 ? 18 : 255;
    }

    public static /* synthetic */ long mTWLV(long j10, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = 0;
        }
        if ((i12 & 2) != 0) {
            i11 = 0;
        }
        return yxejkub(j10, i10, i11);
    }

    public static final int oZ7qYn(long j10, int i10) {
        return RangesKt.coerceIn(i10, AAnYcst.uTIfLNK0(j10), AAnYcst.qLLw0g(j10));
    }

    public static final long osx7Pl0E(long j10, long j11) {
        return O5Z56VT6.eszJ2B0a(RangesKt.coerceIn(NUIvmoc.dUI84(j11), AAnYcst.uYRSwDm(j10), AAnYcst.q1ORKN(j10)), RangesKt.coerceIn(NUIvmoc.osx7Pl0E(j11), AAnYcst.uTIfLNK0(j10), AAnYcst.qLLw0g(j10)));
    }

    public static final Void q1ORKN(int i10) {
        throw new IllegalArgumentException("Can't represent a size of " + i10 + " in Constraints");
    }

    public static final void qLLw0g(int i10, int i11) {
        throw new IllegalArgumentException("Can't represent a width of " + i10 + " and height of " + i11 + " in Constraints");
    }

    public static final int rjljd6i(long j10, int i10) {
        return RangesKt.coerceIn(i10, AAnYcst.uYRSwDm(j10), AAnYcst.q1ORKN(j10));
    }

    public static final boolean uTIfLNK0(long j10, long j11) {
        int iUYRSwDm = AAnYcst.uYRSwDm(j10);
        int iQ1ORKN = AAnYcst.q1ORKN(j10);
        int iDUI84 = NUIvmoc.dUI84(j11);
        if (iUYRSwDm > iDUI84 || iDUI84 > iQ1ORKN) {
            return false;
        }
        int iUTIfLNK0 = AAnYcst.uTIfLNK0(j10);
        int iQLLw0g = AAnYcst.qLLw0g(j10);
        int iOsx7Pl0E = NUIvmoc.osx7Pl0E(j11);
        return iUTIfLNK0 <= iOsx7Pl0E && iOsx7Pl0E <= iQLLw0g;
    }

    public static final int uYRSwDm(int i10) {
        if (i10 < 8191) {
            return 262142;
        }
        if (i10 < 32767) {
            return 65534;
        }
        if (i10 < 65535) {
            return 32766;
        }
        if (i10 < 262143) {
            return 8190;
        }
        q1ORKN(i10);
        throw new KotlinNothingValueException();
    }

    public static final long yxejkub(long j10, int i10, int i11) {
        return eszJ2B0a(RangesKt.coerceAtLeast(AAnYcst.uYRSwDm(j10) + i10, 0), zDWsfFRp(AAnYcst.q1ORKN(j10), i10), RangesKt.coerceAtLeast(AAnYcst.uTIfLNK0(j10) + i11, 0), zDWsfFRp(AAnYcst.qLLw0g(j10), i11));
    }

    public static final int zDWsfFRp(int i10, int i11) {
        return i10 == Integer.MAX_VALUE ? i10 : RangesKt.coerceAtLeast(i10 + i11, 0);
    }

    public static final long zPJpxWz(int i10, int i11, int i12, int i13) {
        int i14 = i13 == Integer.MAX_VALUE ? i12 : i13;
        int iIvfTYNl = ivfTYNl(i14);
        int i15 = i11 == Integer.MAX_VALUE ? i10 : i11;
        int iIvfTYNl2 = ivfTYNl(i15);
        if (iIvfTYNl + iIvfTYNl2 > 31) {
            qLLw0g(i15, i14);
        }
        int i16 = i11 + 1;
        int i17 = i16 & (~(i16 >> 31));
        int i18 = i13 + 1;
        int i19 = i18 & (~(i18 >> 31));
        int i20 = 0;
        if (iIvfTYNl2 != 13) {
            if (iIvfTYNl2 == 18) {
                i20 = 3;
            } else if (iIvfTYNl2 == 15) {
                i20 = 1;
            } else if (iIvfTYNl2 == 16) {
                i20 = 2;
            }
        }
        int i21 = ((i20 & 1) << 1) + (((i20 & 2) >> 1) * 3);
        return AAnYcst.aXYSYCVY((((long) i17) << 33) | ((long) i20) | (((long) i10) << 2) | (((long) i12) << (i21 + 15)) | (((long) i19) << (i21 + 46)));
    }
}
