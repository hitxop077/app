package p048bf;

import kotlin.jvm.internal.Intrinsics;
import p018af.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class N1vNRFSd {
    public final AAnYcst aXYSYCVY;
    public final RFQ3AA8 eLbhX59K;
    public final LNd998w eszJ2B0a;
    public final MY3jR zDWsfFRp;

    public N1vNRFSd(LNd998w prefillAmountUseCase, AAnYcst txnSnackBarUseCase, RFQ3AA8 mtCollectIsVerifiedMerchantUseCase, MY3jR mtEasCommentsUseCase) {
        Intrinsics.checkNotNullParameter(prefillAmountUseCase, "prefillAmountUseCase");
        Intrinsics.checkNotNullParameter(txnSnackBarUseCase, "txnSnackBarUseCase");
        Intrinsics.checkNotNullParameter(mtCollectIsVerifiedMerchantUseCase, "mtCollectIsVerifiedMerchantUseCase");
        Intrinsics.checkNotNullParameter(mtEasCommentsUseCase, "mtEasCommentsUseCase");
        this.eszJ2B0a = prefillAmountUseCase;
        this.aXYSYCVY = txnSnackBarUseCase;
        this.eLbhX59K = mtCollectIsVerifiedMerchantUseCase;
        this.zDWsfFRp = mtEasCommentsUseCase;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N1vNRFSd)) {
            return false;
        }
        N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, n1vNRFSd.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, n1vNRFSd.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, n1vNRFSd.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, n1vNRFSd.zDWsfFRp);
    }

    public final AAnYcst eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode();
    }

    public String toString() {
        return "MtCollectUseCase(prefillAmountUseCase=" + this.eszJ2B0a + ", txnSnackBarUseCase=" + this.aXYSYCVY + ", mtCollectIsVerifiedMerchantUseCase=" + this.eLbhX59K + ", mtEasCommentsUseCase=" + this.zDWsfFRp + ")";
    }
}
