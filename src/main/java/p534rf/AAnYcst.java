package p534rf;

import java.util.Map;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.moneytransfer.eas.model.Gyx10a;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass;
import net.one97.paytm.upi.transaction.common.models.payment.intentpayment.IntentPaymentModelClass;
import p604to.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst {
    public final MY3jR eszJ2B0a;

    public AAnYcst(MY3jR getDefaultMaxLimitUseCase) {
        Intrinsics.checkNotNullParameter(getDefaultMaxLimitUseCase, "getDefaultMaxLimitUseCase");
        this.eszJ2B0a = getDefaultMaxLimitUseCase;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0076  */
    public final Triple eszJ2B0a(Gyx10a txnType, PaymentBaseClass paymentBaseClass, Map map) {
        boolean z10;
        Double minLimit;
        Double upiMaxLimit;
        Intrinsics.checkNotNullParameter(txnType, "txnType");
        RFQ3AA8 rfq3aa8Rjljd6i = paymentBaseClass != null ? paymentBaseClass.rjljd6i() : null;
        double dEszJ2B0a = (rfq3aa8Rjljd6i == null || (upiMaxLimit = rfq3aa8Rjljd6i.getUpiMaxLimit()) == null) ? this.eszJ2B0a.eszJ2B0a(txnType, paymentBaseClass, map) : upiMaxLimit.doubleValue();
        double dGA0EO = (rfq3aa8Rjljd6i == null || (minLimit = rfq3aa8Rjljd6i.getMinLimit()) == null) ? ZTkvew3.gA0EO() : minLimit.doubleValue();
        if (paymentBaseClass instanceof IntentPaymentModelClass) {
            IntentPaymentModelClass intentPaymentModelClass = (IntentPaymentModelClass) paymentBaseClass;
            String am2 = intentPaymentModelClass.getAm();
            Double doubleOrNull = am2 != null ? StringsKt.toDoubleOrNull(am2) : null;
            String minAmount = intentPaymentModelClass.getMinAmount();
            Double doubleOrNull2 = minAmount != null ? StringsKt.toDoubleOrNull(minAmount) : null;
            if (doubleOrNull2 == null || doubleOrNull2.doubleValue() <= 0.0d) {
                z10 = false;
            } else {
                dGA0EO = doubleOrNull2.doubleValue();
                if (doubleOrNull != null && doubleOrNull.doubleValue() > 0.0d && doubleOrNull.doubleValue() < dEszJ2B0a) {
                    dEszJ2B0a = doubleOrNull.doubleValue();
                }
                z10 = true;
            }
        } else {
            z10 = false;
        }
        return new Triple(Double.valueOf(dEszJ2B0a), Double.valueOf(dGA0EO), Boolean.valueOf(z10));
    }
}
