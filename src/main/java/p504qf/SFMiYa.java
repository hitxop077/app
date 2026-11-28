package p504qf;

import Ae.AAnYcst;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.upi.transaction.common.models.payment.InstrumentData;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class SFMiYa {
    public final AAnYcst.MY3jR eszJ2B0a(PaymentBaseClass paymentBaseClass) {
        Intrinsics.checkNotNullParameter(paymentBaseClass, "paymentBaseClass");
        InstrumentData instrumentData = paymentBaseClass.getInstrumentData();
        String receiverVPA = instrumentData != null ? instrumentData.getReceiverVPA() : null;
        if (receiverVPA == null || StringsKt.isBlank(receiverVPA)) {
            InstrumentData instrumentData2 = paymentBaseClass.getInstrumentData();
            String receiverIfsc = instrumentData2 != null ? instrumentData2.getReceiverIfsc() : null;
            if (receiverIfsc != null && !StringsKt.isBlank(receiverIfsc)) {
                InstrumentData instrumentData3 = paymentBaseClass.getInstrumentData();
                String receiverAccountNumber = instrumentData3 != null ? instrumentData3.getReceiverAccountNumber() : null;
                if (receiverAccountNumber != null && !StringsKt.isBlank(receiverAccountNumber)) {
                    InstrumentData instrumentData4 = paymentBaseClass.getInstrumentData();
                    if (instrumentData4 != null) {
                        InstrumentData instrumentData5 = paymentBaseClass.getInstrumentData();
                        String receiverAccountNumber2 = instrumentData5 != null ? instrumentData5.getReceiverAccountNumber() : null;
                        InstrumentData instrumentData6 = paymentBaseClass.getInstrumentData();
                        instrumentData4.gA0EO(receiverAccountNumber2 + "@" + (instrumentData6 != null ? instrumentData6.getReceiverIfsc() : null) + ".ifsc.npci");
                    }
                    PaymentData paymentData = paymentBaseClass.getPaymentData();
                    if (paymentData != null) {
                        paymentData.egsKh("ACCOUNTIFSC");
                    }
                    return AAnYcst.MY3jR.ACCOUNT_NUMBER;
                }
            }
        }
        InstrumentData instrumentData7 = paymentBaseClass.getInstrumentData();
        if (instrumentData7 != null) {
            instrumentData7.getReceiverVPA();
        }
        return AAnYcst.MY3jR.VPA;
    }
}
