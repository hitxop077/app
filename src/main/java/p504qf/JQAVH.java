package p504qf;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.moneytransfer.eas.model.BeneficiaryContactPaymentModel;
import net.one97.paytm.upi.transaction.common.models.payment.InstrumentData;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass;
import net.one97.paytm.upi.transaction.common.models.payment.ReceiverData;
import net.one97.paytm.upi.transaction.common.models.payment.collectpayment.CollectPaymentModelClass;
import net.one97.paytm.upi.transaction.common.models.payment.deeplink.DeeplinkPaymentModel;
import net.one97.paytm.upi.transaction.common.models.payment.intentpayment.IntentPaymentModelClass;
import net.one97.paytm.upi.transaction.common.models.payment.scanpayment.ScanPaymentModelClass;
import p713xf.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class JQAVH {
    public static final boolean aXYSYCVY(PaymentBaseClass paymentBaseClass) {
        Intrinsics.checkNotNullParameter(paymentBaseClass, "<this>");
        ReceiverData receiverData = paymentBaseClass.getReceiverData();
        return (receiverData != null ? Intrinsics.areEqual(receiverData.getIsSelfTransfer(), Boolean.TRUE) : false) || paymentBaseClass.ceTXybVl();
    }

    public static final GU39Hcg eLbhX59K(PaymentBaseClass paymentBaseClass) {
        Intrinsics.checkNotNullParameter(paymentBaseClass, "<this>");
        if (aXYSYCVY(paymentBaseClass)) {
            return GU39Hcg.TO_SELF;
        }
        net.one97.paytm.upi.transaction.common.models.GU39Hcg enterAmountFlow = paymentBaseClass.getEnterAmountFlow();
        if (enterAmountFlow != null && true == enterAmountFlow.equals(net.one97.paytm.upi.transaction.common.models.GU39Hcg.VVpVRy.INSTANCE) && !aXYSYCVY(paymentBaseClass)) {
            return GU39Hcg.EBD;
        }
        if (paymentBaseClass instanceof DeeplinkPaymentModel) {
            return GU39Hcg.DEEPLINK;
        }
        if (paymentBaseClass instanceof ScanPaymentModelClass) {
            return GU39Hcg.SCAN;
        }
        if (paymentBaseClass instanceof IntentPaymentModelClass) {
            return GU39Hcg.INTENT;
        }
        if (paymentBaseClass instanceof CollectPaymentModelClass) {
            return GU39Hcg.COLLECT;
        }
        return paymentBaseClass instanceof BeneficiaryContactPaymentModel ? GU39Hcg.CHAT : GU39Hcg.CHAT;
    }

    public static final boolean eszJ2B0a(PaymentBaseClass paymentBaseClass) {
        Intrinsics.checkNotNullParameter(paymentBaseClass, "<this>");
        InstrumentData instrumentData = paymentBaseClass.getInstrumentData();
        String receiverAccountNumber = instrumentData != null ? instrumentData.getReceiverAccountNumber() : null;
        boolean z10 = receiverAccountNumber == null || StringsKt.isBlank(receiverAccountNumber);
        InstrumentData instrumentData2 = paymentBaseClass.getInstrumentData();
        String receiverIfsc = instrumentData2 != null ? instrumentData2.getReceiverIfsc() : null;
        return (z10 || (receiverIfsc == null || StringsKt.isBlank(receiverIfsc))) ? false : true;
    }
}
