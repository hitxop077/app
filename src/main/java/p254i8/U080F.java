package p254i8;

import Jq.nWf.npHpAFFKC;
import com.paytmbank.commontools.securesharedprefs.BankSharedPrefUtil;
import com.paytmbank.erroranalytics.PaytmBankErrorAnalytics;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class U080F implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        try {
            XR9Xco xR9Xco = new I1KGSb0S(IMpOqqn.eszJ2B0a().eszJ2B0a).aXYSYCVY;
            Intrinsics.checkNotNull(xR9Xco);
            xR9Xco.getClass();
            if (QLaNltKD.class.isAssignableFrom(QLaNltKD.class)) {
                Intrinsics.checkNotNullParameter("pb_auth_token", "key");
                BankSharedPrefUtil.INSTANCE.putStringInPref("pb_auth_token", npHpAFFKC.TXAqYPVpAe);
            }
        } catch (O5Z56VT6 e10) {
            PaytmBankErrorAnalytics.Companion companion = PaytmBankErrorAnalytics.INSTANCE;
            e10.getMessage();
        } catch (Exception e11) {
            if (e11.getMessage() != null) {
                e11.getMessage();
            }
            PaytmBankErrorAnalytics.Companion companion2 = PaytmBankErrorAnalytics.INSTANCE;
            e11.getMessage();
        }
    }
}
