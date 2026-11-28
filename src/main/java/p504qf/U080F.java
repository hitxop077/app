package p504qf;

import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class U080F {
    public final void eszJ2B0a(PaymentBaseClass paymentBaseClass) {
        PaymentData paymentData;
        Intrinsics.checkNotNullParameter(paymentBaseClass, "paymentBaseClass");
        PaymentData paymentData2 = paymentBaseClass.getPaymentData();
        String txnId = paymentData2 != null ? paymentData2.getTxnId() : null;
        if ((txnId == null || txnId.length() == 0) && (paymentData = paymentBaseClass.getPaymentData()) != null) {
            paymentData.rrOpSI(ZTkvew3.fIz14cTt());
        }
    }
}
