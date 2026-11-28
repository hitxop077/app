package p504qf;

import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.moneytransfer.eas.model.BeneficiaryContactPaymentModel;
import net.one97.paytm.upi.transaction.common.models.payment.InstrumentData;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentData;
import net.one97.paytm.upi.transaction.common.models.payment.ReceiverData;
import p713xf.AAnYcst;
import p713xf.GU39Hcg;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class HicDZW {
    public static final int aXYSYCVY = AAnYcst.eszJ2B0a;
    public final GU39Hcg eszJ2B0a;

    public HicDZW(GU39Hcg evaluateTxnType) {
        Intrinsics.checkNotNullParameter(evaluateTxnType, "evaluateTxnType");
        this.eszJ2B0a = evaluateTxnType;
    }

    public final VVpVRy aXYSYCVY(GU39Hcg flowType, String str, String str2, String str3, boolean z10, boolean z11, boolean z12) {
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        return (this.eszJ2B0a.aXYSYCVY(flowType, str, str2, str3, z10) == p713xf.HicDZW.P2M || z11 || z12) ? VVpVRy.ADD_A_NOTE : VVpVRy.TYPE_A_MESSAGE;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0049  */
    public final VVpVRy eszJ2B0a(PaymentBaseClass paymentBase) {
        boolean z10;
        ReceiverData receiverData;
        Intrinsics.checkNotNullParameter(paymentBase, "paymentBase");
        GU39Hcg gU39HcgELbhX59K = JQAVH.eLbhX59K(paymentBase);
        PaymentData paymentData = paymentBase.getPaymentData();
        String mcc = paymentData != null ? paymentData.getMcc() : null;
        BeneficiaryContactPaymentModel beneficiaryContactPaymentModel = paymentBase instanceof BeneficiaryContactPaymentModel ? (BeneficiaryContactPaymentModel) paymentBase : null;
        String userType = (beneficiaryContactPaymentModel == null || (receiverData = beneficiaryContactPaymentModel.getReceiverData()) == null) ? null : receiverData.getUserType();
        ReceiverData receiverData2 = paymentBase.getReceiverData();
        String type = receiverData2 != null ? receiverData2.getType() : null;
        InstrumentData instrumentData = paymentBase.getInstrumentData();
        if (instrumentData != null) {
            z10 = instrumentData.oyaOvpOs();
        }
        return aXYSYCVY(gU39HcgELbhX59K, mcc, userType, type, z10, JQAVH.aXYSYCVY(paymentBase), JQAVH.eszJ2B0a(paymentBase));
    }
}
