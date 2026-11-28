package p254i8;

import com.paytmbank.erroranalytics.PaytmBankErrorAnalytics;
import com.paytmbank.erroranalytics.models.PBHawkEyeConfigErrorSdk;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class SFMiYa implements Runnable {
    public final /* synthetic */ PBHawkEyeConfigErrorSdk njNibPNp;

    public SFMiYa(PBHawkEyeConfigErrorSdk pBHawkEyeConfigErrorSdk) {
        this.njNibPNp = pBHawkEyeConfigErrorSdk;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            I1KGSb0S i1KGSb0S = new I1KGSb0S(IMpOqqn.eszJ2B0a().eszJ2B0a);
            PBHawkEyeConfigErrorSdk configErrorSdk = this.njNibPNp;
            Intrinsics.checkNotNullParameter(configErrorSdk, "configErrorSdk");
            if (i1KGSb0S.aXYSYCVY == null || !QLaNltKD.class.isAssignableFrom(QLaNltKD.class)) {
                return;
            }
            QLaNltKD.aXYSYCVY(configErrorSdk);
        } catch (O5Z56VT6 e10) {
            PaytmBankErrorAnalytics.Companion companion = PaytmBankErrorAnalytics.INSTANCE;
            e10.toString();
        }
    }
}
