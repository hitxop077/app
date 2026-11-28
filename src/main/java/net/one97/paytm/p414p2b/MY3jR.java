package net.one97.paytm.p414p2b;

import com.paytmbank.paymentsBank.twofa.PBFailure;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class MY3jR {

    /* JADX INFO: renamed from: net.one97.paytm.p2b.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class C1717MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[PBFailure.values().length];
            try {
                iArr[PBFailure.VALIDATE_PASSCODE_FAILURE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            eszJ2B0a = iArr;
        }
    }

    public static final com.paytmbank.walletnew.utilitycommon.PBFailure eszJ2B0a(PBFailure pBFailure) {
        if ((pBFailure == null ? -1 : C1717MY3jR.eszJ2B0a[pBFailure.ordinal()]) == 1) {
            return com.paytmbank.walletnew.utilitycommon.PBFailure.VALIDATE_PASSCODE_FAILURE;
        }
        return null;
    }
}
