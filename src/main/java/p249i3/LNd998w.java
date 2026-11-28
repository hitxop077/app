package p249i3;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class LNd998w {
    public static final LNd998w eszJ2B0a = new LNd998w();

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] aXYSYCVY;
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[GU39Hcg.values().length];
            try {
                iArr[GU39Hcg.PAYTM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GU39Hcg.NON_PAYTM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GU39Hcg.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            eszJ2B0a = iArr;
            int[] iArr2 = new int[RFQ3AA8.values().length];
            try {
                iArr2[RFQ3AA8.CUST_ID.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[RFQ3AA8.VPA.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            aXYSYCVY = iArr2;
        }
    }

    public final N1vNRFSd eszJ2B0a(W7Cnq5 input) {
        Intrinsics.checkNotNullParameter(input, "input");
        int i10 = MY3jR.aXYSYCVY[input.eszJ2B0a().ordinal()];
        if (i10 == 1) {
            return (input.eLbhX59K() || input.aXYSYCVY()) ? N1vNRFSd.SHOW : N1vNRFSd.MASKED;
        }
        if (i10 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        int i11 = MY3jR.eszJ2B0a[input.zDWsfFRp().ordinal()];
        if (i11 == 1) {
            return input.eLbhX59K() ? N1vNRFSd.SHOW : N1vNRFSd.MASKED;
        }
        if (i11 != 2) {
            if (i11 == 3) {
                return N1vNRFSd.MASKED;
            }
            throw new NoWhenBranchMatchedException();
        }
        if (input.eLbhX59K()) {
            return N1vNRFSd.SHOW_PHONE;
        }
        return input.aXYSYCVY() ? N1vNRFSd.SHOW_VPA : N1vNRFSd.MASKED;
    }
}
