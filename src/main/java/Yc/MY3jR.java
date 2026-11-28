package Yc;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    /* JADX INFO: renamed from: Yc.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class C0244MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Zc.MY3jR.values().length];
            try {
                iArr[Zc.MY3jR.PPBL_UPI_RUPAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Zc.MY3jR.PPBL_UPI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Zc.MY3jR.PPBL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Zc.MY3jR.PPBL_COLORED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Zc.MY3jR.PAYTM_COLORED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            eszJ2B0a = iArr;
        }
    }

    public final int eszJ2B0a(Zc.MY3jR logoType) {
        Intrinsics.checkNotNullParameter(logoType, "logoType");
        int i10 = C0244MY3jR.eszJ2B0a[logoType.ordinal()];
        if (i10 == 1) {
            return Kc.N1vNRFSd.ic_upi_paytm_bank_rupay_grayscale;
        }
        if (i10 == 2) {
            return Kc.N1vNRFSd.ic_upi_paytm_bank_grayscale;
        }
        if (i10 == 3) {
            return Kc.N1vNRFSd.ic_paytm_bank_grayscale;
        }
        if (i10 == 4) {
            return Kc.N1vNRFSd.ic_paytm_bank;
        }
        if (i10 == 5) {
            return Kc.N1vNRFSd.ic_paytm;
        }
        throw new NoWhenBranchMatchedException();
    }
}
