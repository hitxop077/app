package coil.util;

import android.graphics.drawable.Drawable;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class HicDZW {
    public static final azd8af.RFQ3AA8 eszJ2B0a = new azd8af.RFQ3AA8(null, null, null, null, null, null, null, false, false, null, null, null, null, null, null, 32767, null);

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[l2hxr7s.N1vNRFSd.values().length];
            try {
                iArr[l2hxr7s.N1vNRFSd.EXACT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[l2hxr7s.N1vNRFSd.INEXACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[l2hxr7s.N1vNRFSd.AUTOMATIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
        }
    }

    public static final azd8af.RFQ3AA8 aXYSYCVY() {
        return eszJ2B0a;
    }

    public static final Drawable eLbhX59K(azd8af.W7Cnq5 w7Cnq5, Drawable drawable, Integer num, Drawable drawable2) {
        if (drawable != null) {
            return drawable;
        }
        if (num == null) {
            return drawable2;
        }
        if (num.intValue() == 0) {
            return null;
        }
        return LNd998w.eszJ2B0a(w7Cnq5.q1ORKN(), num.intValue());
    }

    public static final boolean eszJ2B0a(azd8af.W7Cnq5 w7Cnq5) {
        int i10 = MY3jR.eszJ2B0a[w7Cnq5.egsKh().ordinal()];
        if (i10 == 1) {
            return false;
        }
        if (i10 == 2) {
            return true;
        }
        if (i10 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        if (w7Cnq5.rJCQt16().uTIfLNK0() == null && (w7Cnq5.f4bPf() instanceof l2hxr7s.LNd998w)) {
            return true;
        }
        w7Cnq5.sgXstV();
        return false;
    }
}
