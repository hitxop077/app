package p504qf;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.pluginupi.common.model.transaction.BottomSheetData;
import net.one97.paytm.upi.transaction.common.models.payment.InstrumentData;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass;
import net.one97.paytm.upi.transaction.common.models.payment.ReceiverData;
import net.one97.paytm.upi.transaction.common.models.payment.collectpayment.CollectPaymentModelClass;
import net.one97.paytm.upi.transaction.common.models.payment.scanpayment.ScanPaymentModelClass;
import p219h4.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst {
    public final boolean aXYSYCVY(PaymentBaseClass paymentBaseClass) {
        String receiverAccountNumber;
        InstrumentData instrumentData;
        String receiverIfsc;
        String receiverVPA;
        if (paymentBaseClass == null || paymentBaseClass.d3penA()) {
            return false;
        }
        InstrumentData instrumentData2 = paymentBaseClass.getInstrumentData();
        if (instrumentData2 != null && (receiverVPA = instrumentData2.getReceiverVPA()) != null && (!StringsKt.isBlank(receiverVPA))) {
            return false;
        }
        InstrumentData instrumentData3 = paymentBaseClass.getInstrumentData();
        return instrumentData3 == null || (receiverAccountNumber = instrumentData3.getReceiverAccountNumber()) == null || !(StringsKt.isBlank(receiverAccountNumber) ^ true) || (instrumentData = paymentBaseClass.getInstrumentData()) == null || (receiverIfsc = instrumentData.getReceiverIfsc()) == null || !(StringsKt.isBlank(receiverIfsc) ^ true);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002d  */
    public final boolean eszJ2B0a(boolean z10, boolean z11, PaymentBaseClass paymentBase) {
        boolean z12;
        String type;
        Boolean isVerifiedMerchant;
        Intrinsics.checkNotNullParameter(paymentBase, "paymentBase");
        ReceiverData receiverData = paymentBase.getReceiverData();
        if ((receiverData != null ? receiverData.getType() : null) == null) {
            z12 = true;
        } else {
            ReceiverData receiverData2 = paymentBase.getReceiverData();
            if (StringsKt.equals(receiverData2 != null ? receiverData2.getType() : null, RFQ3AA8.TYPE_PERSON, true)) {
                z12 = true;
            } else {
                z12 = false;
            }
        }
        boolean z13 = z10 && !z11;
        boolean z14 = (paymentBase instanceof CollectPaymentModelClass) && (isVerifiedMerchant = ((CollectPaymentModelClass) paymentBase).getIsVerifiedMerchant()) != null && (isVerifiedMerchant.booleanValue() ^ true);
        ScanPaymentModelClass scanPaymentModelClass = paymentBase instanceof ScanPaymentModelClass ? (ScanPaymentModelClass) paymentBase : null;
        boolean z15 = scanPaymentModelClass != null && scanPaymentModelClass.getIsGlobalQRScan();
        BottomSheetData preSelectionBottomSheetData = paymentBase.getPreSelectionBottomSheetData();
        return !((z12 && z13) || z14 || z15 || ((preSelectionBottomSheetData == null || (type = preSelectionBottomSheetData.getType()) == null) ? false : Ae.AAnYcst.eszJ2B0a.eLbhX59K().contains(type)) || aXYSYCVY(paymentBase));
    }
}
