package W3;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class RFQ3AA8 {

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[com.paytm.utility.permission.Bv3FS.values().length];
            try {
                iArr[com.paytm.utility.permission.Bv3FS.BLOCKED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[com.paytm.utility.permission.Bv3FS.UNAVAILABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[com.paytm.utility.permission.Bv3FS.GRANTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[com.paytm.utility.permission.Bv3FS.DENIED_CAN_ASK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[com.paytm.utility.permission.Bv3FS.NEVER_ASKED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            eszJ2B0a = iArr;
        }
    }

    public static final boolean aXYSYCVY(com.paytm.utility.permission.Bv3FS bv3FS) {
        Intrinsics.checkNotNullParameter(bv3FS, "<this>");
        int i10 = MY3jR.eszJ2B0a[bv3FS.ordinal()];
        if (i10 == 1 || i10 == 2) {
            return true;
        }
        if (i10 == 3 || i10 == 4 || i10 == 5) {
            return false;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final boolean eszJ2B0a(com.paytm.utility.permission.Bv3FS bv3FS) {
        Intrinsics.checkNotNullParameter(bv3FS, "<this>");
        int i10 = MY3jR.eszJ2B0a[bv3FS.ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            return false;
        }
        if (i10 == 4 || i10 == 5) {
            return true;
        }
        throw new NoWhenBranchMatchedException();
    }
}
