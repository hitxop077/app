package coil.decode;

import kotlin.NoWhenBranchMatchedException;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GU39Hcg {
    public static final GU39Hcg eszJ2B0a = new GU39Hcg();

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[l2hxr7s.W7Cnq5.values().length];
            try {
                iArr[l2hxr7s.W7Cnq5.FILL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[l2hxr7s.W7Cnq5.FIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    public static final double aXYSYCVY(double d10, double d11, double d12, double d13, l2hxr7s.W7Cnq5 w7Cnq5) {
        double d14 = d12 / d10;
        double d15 = d13 / d11;
        int i10 = MY3jR.eszJ2B0a[w7Cnq5.ordinal()];
        if (i10 == 1) {
            return Math.max(d14, d15);
        }
        if (i10 == 2) {
            return Math.min(d14, d15);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final double eLbhX59K(int i10, int i11, int i12, int i13, l2hxr7s.W7Cnq5 w7Cnq5) {
        double d10 = ((double) i12) / ((double) i10);
        double d11 = ((double) i13) / ((double) i11);
        int i14 = MY3jR.eszJ2B0a[w7Cnq5.ordinal()];
        if (i14 == 1) {
            return Math.max(d10, d11);
        }
        if (i14 == 2) {
            return Math.min(d10, d11);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final int eszJ2B0a(int i10, int i11, int i12, int i13, l2hxr7s.W7Cnq5 w7Cnq5) {
        int iMin;
        int iHighestOneBit = Integer.highestOneBit(i10 / i12);
        int iHighestOneBit2 = Integer.highestOneBit(i11 / i13);
        int i14 = MY3jR.eszJ2B0a[w7Cnq5.ordinal()];
        if (i14 == 1) {
            iMin = Math.min(iHighestOneBit, iHighestOneBit2);
        } else {
            if (i14 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            iMin = Math.max(iHighestOneBit, iHighestOneBit2);
        }
        return RangesKt.coerceAtLeast(iMin, 1);
    }

    public static final float zDWsfFRp(float f10, float f11, float f12, float f13, l2hxr7s.W7Cnq5 w7Cnq5) {
        float f14 = f12 / f10;
        float f15 = f13 / f11;
        int i10 = MY3jR.eszJ2B0a[w7Cnq5.ordinal()];
        if (i10 == 1) {
            return Math.max(f14, f15);
        }
        if (i10 == 2) {
            return Math.min(f14, f15);
        }
        throw new NoWhenBranchMatchedException();
    }
}
