package p504qf;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.pluginupi.common.model.transaction.BottomSheetData;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass;
import net.one97.paytm.upi.transaction.common.models.payment.deeplink.DeeplinkPaymentModel;
import net.one97.paytm.upi.transaction.common.models.payment.intentpayment.IntentPaymentModelClass;
import p199gf.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class Lx1jI {
    /* JADX WARN: Code duplicated, block: B:29:0x0059  */
    /* JADX WARN: Code duplicated, block: B:31:0x005f  */
    /* JADX WARN: Code duplicated, block: B:36:0x006e  */
    public final HicDZW eszJ2B0a(PaymentBaseClass paymentBaseClass, String retriebleGlobalHeaderType) {
        BottomSheetData preSelectionBottomSheetData;
        Intrinsics.checkNotNullParameter(retriebleGlobalHeaderType, "retriebleGlobalHeaderType");
        if (paymentBaseClass == null) {
            return HicDZW.LNd998w.eszJ2B0a;
        }
        DeeplinkPaymentModel deeplinkPaymentModel = paymentBaseClass instanceof DeeplinkPaymentModel ? (DeeplinkPaymentModel) paymentBaseClass : null;
        if (deeplinkPaymentModel != null && deeplinkPaymentModel.getIsBankDetailsSelfFlow()) {
            return HicDZW.MY3jR.eszJ2B0a;
        }
        if ((paymentBaseClass instanceof IntentPaymentModelClass) && !((IntentPaymentModelClass) paymentBaseClass).elpzZmY()) {
            return HicDZW.N1vNRFSd.eszJ2B0a;
        }
        if (paymentBaseClass.d3penA()) {
            List listSplit$default = StringsKt.split$default((CharSequence) retriebleGlobalHeaderType, new String[]{","}, false, 0, 6, (Object) null);
            BottomSheetData preSelectionBottomSheetData2 = paymentBaseClass.getPreSelectionBottomSheetData();
            if (CollectionsKt.contains(listSplit$default, preSelectionBottomSheetData2 != null ? preSelectionBottomSheetData2.getType() : null)) {
                preSelectionBottomSheetData = paymentBaseClass.getPreSelectionBottomSheetData();
                if (!Intrinsics.areEqual(preSelectionBottomSheetData != null ? preSelectionBottomSheetData.getType() : null, "UPI_ONBOARDING")) {
                    return HicDZW.AAnYcst.eszJ2B0a;
                }
            }
        } else {
            preSelectionBottomSheetData = paymentBaseClass.getPreSelectionBottomSheetData();
            if (!Intrinsics.areEqual(preSelectionBottomSheetData != null ? preSelectionBottomSheetData.getType() : null, "UPI_ONBOARDING")) {
                return HicDZW.AAnYcst.eszJ2B0a;
            }
        }
        return HicDZW.RFQ3AA8.eszJ2B0a;
    }
}
