package p504qf;

import Je.GU39Hcg;
import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.pluginupi.common.utils.UpiUtilsKT;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass;
import net.one97.paytm.upi.transaction.common.models.payment.collectpayment.CollectPaymentModelClass;
import net.one97.paytm.upi.transaction.common.models.payment.intentpayment.IntentPaymentModelClass;
import net.one97.paytm.upi.transaction.common.models.payment.scanpayment.ScanPaymentModelClass;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class RFQ3AA8 {
    public final boolean aXYSYCVY(PaymentBaseClass baseClass, String str, String str2, Boolean bool, boolean z10) {
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        if (baseClass instanceof CollectPaymentModelClass) {
            return false;
        }
        if (!(baseClass instanceof IntentPaymentModelClass)) {
            if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
                return !GU39Hcg.sMxPLer(str);
            }
            return true;
        }
        ScanPaymentModelClass scanPaymentModelClass = baseClass instanceof ScanPaymentModelClass ? (ScanPaymentModelClass) baseClass : null;
        if (scanPaymentModelClass != null && scanPaymentModelClass.getIsGlobalQRScan()) {
            return z10;
        }
        IntentPaymentModelClass intentPaymentModelClass = (IntentPaymentModelClass) baseClass;
        Uri uriPwNLHN6 = intentPaymentModelClass.pwNLHN6();
        return uriPwNLHN6 != null && eszJ2B0a(uriPwNLHN6, intentPaymentModelClass.pv6OM(), str);
    }

    public final boolean eszJ2B0a(Uri uri, boolean z10, String str) {
        String queryParameter = uri.getQueryParameter("paytmEt");
        if (queryParameter != null && !StringsKt.isBlank(queryParameter) && z10) {
            return StringsKt.equals(queryParameter, "Y", true);
        }
        UpiUtilsKT upiUtilsKT = UpiUtilsKT.eszJ2B0a;
        if (upiUtilsKT.zlPyDfl(str) <= 0.0d) {
            return true;
        }
        try {
            return upiUtilsKT.cn2fu(uri.toString());
        } catch (Exception unused) {
            return false;
        }
    }
}
