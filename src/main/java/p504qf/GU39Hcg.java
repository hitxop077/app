package p504qf;

import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.moneytransfer.eas.model.BeneficiaryContactPaymentModel;
import net.one97.paytm.upi.transaction.common.models.payment.InstrumentData;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentData;
import net.one97.paytm.upi.transaction.common.models.payment.ReceiverData;
import p713xf.AAnYcst;
import p713xf.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class GU39Hcg {
    public static final int aXYSYCVY = AAnYcst.eszJ2B0a;
    public final AAnYcst eszJ2B0a = new AAnYcst();

    public final HicDZW aXYSYCVY(p713xf.GU39Hcg flowType, String str, String str2, String str3, boolean z10) {
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        return this.eszJ2B0a.eszJ2B0a(flowType, str, str2, str3, z10);
    }

    public final HicDZW eszJ2B0a(PaymentBaseClass paymentBase) {
        ReceiverData receiverData;
        Intrinsics.checkNotNullParameter(paymentBase, "paymentBase");
        p713xf.GU39Hcg gU39HcgELbhX59K = JQAVH.eLbhX59K(paymentBase);
        PaymentData paymentData = paymentBase.getPaymentData();
        String mcc = paymentData != null ? paymentData.getMcc() : null;
        BeneficiaryContactPaymentModel beneficiaryContactPaymentModel = paymentBase instanceof BeneficiaryContactPaymentModel ? (BeneficiaryContactPaymentModel) paymentBase : null;
        String userType = (beneficiaryContactPaymentModel == null || (receiverData = beneficiaryContactPaymentModel.getReceiverData()) == null) ? null : receiverData.getUserType();
        ReceiverData receiverData2 = paymentBase.getReceiverData();
        String type = receiverData2 != null ? receiverData2.getType() : null;
        InstrumentData instrumentData = paymentBase.getInstrumentData();
        return aXYSYCVY(gU39HcgELbhX59K, mcc, userType, type, instrumentData != null && instrumentData.oyaOvpOs());
    }
}
