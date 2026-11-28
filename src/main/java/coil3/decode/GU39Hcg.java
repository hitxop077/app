package coil3.decode;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class GU39Hcg {
    public static final GU39Hcg eszJ2B0a = new GU39Hcg();

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[bk1xwvoq.N1vNRFSd.values().length];
            try {
                iArr[bk1xwvoq.N1vNRFSd.FILL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[bk1xwvoq.N1vNRFSd.FIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    public static final long aXYSYCVY(int i10, int i11, bk1xwvoq.XbU7b xbU7b, bk1xwvoq.N1vNRFSd n1vNRFSd, bk1xwvoq.XbU7b xbU7b2) {
        if (!bk1xwvoq.W7Cnq5.aXYSYCVY(xbU7b)) {
            GU39Hcg gU39Hcg = eszJ2B0a;
            int iIvfTYNl = gU39Hcg.ivfTYNl(xbU7b.aXYSYCVY(), n1vNRFSd);
            i11 = gU39Hcg.ivfTYNl(xbU7b.eszJ2B0a(), n1vNRFSd);
            i10 = iIvfTYNl;
        }
        if ((xbU7b2.aXYSYCVY() instanceof bk1xwvoq.MY3jR.C0767MY3jR) && !coil3.util.GMtmhHQ.uYRSwDm(i10)) {
            i10 = RangesKt.coerceAtMost(i10, ((bk1xwvoq.MY3jR.C0767MY3jR) xbU7b2.aXYSYCVY()).osx7Pl0E());
        }
        if ((xbU7b2.eszJ2B0a() instanceof bk1xwvoq.MY3jR.C0767MY3jR) && !coil3.util.GMtmhHQ.uYRSwDm(i11)) {
            i11 = RangesKt.coerceAtMost(i11, ((bk1xwvoq.MY3jR.C0767MY3jR) xbU7b2.eszJ2B0a()).osx7Pl0E());
        }
        return coil3.util.VI3TfJlk.eszJ2B0a(i10, i11);
    }

    public static final double eLbhX59K(double d10, double d11, double d12, double d13, bk1xwvoq.N1vNRFSd n1vNRFSd) {
        double d14 = d12 / d10;
        double d15 = d13 / d11;
        int i10 = MY3jR.eszJ2B0a[n1vNRFSd.ordinal()];
        if (i10 == 1) {
            return Math.max(d14, d15);
        }
        if (i10 == 2) {
            return Math.min(d14, d15);
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final int eszJ2B0a(int i10, int i11, int i12, int i13, bk1xwvoq.N1vNRFSd n1vNRFSd) {
        int iMin;
        int iHighestOneBit = Integer.highestOneBit(i10 / i12);
        int iHighestOneBit2 = Integer.highestOneBit(i11 / i13);
        int i14 = MY3jR.eszJ2B0a[n1vNRFSd.ordinal()];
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

    public static final double zDWsfFRp(int i10, int i11, int i12, int i13, bk1xwvoq.N1vNRFSd n1vNRFSd) {
        double d10 = ((double) i12) / ((double) i10);
        double d11 = ((double) i13) / ((double) i11);
        int i14 = MY3jR.eszJ2B0a[n1vNRFSd.ordinal()];
        if (i14 == 1) {
            return Math.max(d10, d11);
        }
        if (i14 == 2) {
            return Math.min(d10, d11);
        }
        throw new NoWhenBranchMatchedException();
    }

    public final int ivfTYNl(bk1xwvoq.MY3jR mY3jR, bk1xwvoq.N1vNRFSd n1vNRFSd) {
        if (mY3jR instanceof bk1xwvoq.MY3jR.C0767MY3jR) {
            return ((bk1xwvoq.MY3jR.C0767MY3jR) mY3jR).osx7Pl0E();
        }
        int i10 = MY3jR.eszJ2B0a[n1vNRFSd.ordinal()];
        if (i10 == 1) {
            return Integer.MIN_VALUE;
        }
        if (i10 == 2) {
            return IntCompanionObject.MAX_VALUE;
        }
        throw new NoWhenBranchMatchedException();
    }
}
