package p384mf;

import android.content.Context;
import android.net.Uri;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.QLaNltKD;
import net.one97.paytm.moneytransfer.eas.helper.GU39Hcg;
import net.one97.paytm.moneytransfer.eas.model.BeneficiaryContactPaymentModel;
import net.one97.paytm.pluginupi.common.model.transaction.ExtraDataPlugin;
import net.one97.paytm.upi.transaction.common.models.payment.InstrumentData;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentData;
import net.one97.paytm.upi.transaction.common.models.payment.ReceiverData;
import net.one97.paytm.upi.transaction.common.models.payment.collectpayment.CollectPaymentModelClass;
import net.one97.paytm.upi.transaction.common.models.payment.intentpayment.IntentPaymentModelClass;
import net.one97.paytm.upi.transaction.common.models.payment.scanpayment.ScanPaymentModelClass;
import p078cf.W7Cnq5;
import p634uo.PaymentCombinationRequest;
import p664vo.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst {
    public final Context aXYSYCVY;
    public final p018af.AAnYcst eszJ2B0a;

    public AAnYcst(p018af.AAnYcst mtEasGetExternalTimerUseCase, Context context) {
        Intrinsics.checkNotNullParameter(mtEasGetExternalTimerUseCase, "mtEasGetExternalTimerUseCase");
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = mtEasGetExternalTimerUseCase;
        this.aXYSYCVY = context;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:69:0x0118  */
    /* JADX WARN: Code duplicated, block: B:71:0x011f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0128  */
    /* JADX WARN: Code duplicated, block: B:74:0x012b  */
    /* JADX WARN: Instruction removed from duplicated block: B:69:0x0118, please report this as an issue */
    public final Pair eszJ2B0a(PaymentBaseClass paymentBaseClass, Boolean bool, Boolean bool2, String pulseCategory, QLaNltKD coroutineScope, boolean z10, Pair pair) {
        String string;
        ExtraDataPlugin extraDataPlugin;
        boolean zAreEqual;
        boolean z11;
        InstrumentData instrumentData;
        PaymentData paymentData;
        Intrinsics.checkNotNullParameter(paymentBaseClass, "paymentBaseClass");
        Intrinsics.checkNotNullParameter(pulseCategory, "pulseCategory");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Fe.AAnYcst.eszJ2B0a.osx7Pl0E("EAS_CONFIG", "combination_use_case_invoked", TuplesKt.to("clearCache", bool), TuplesKt.to("clearInvalidResponse", bool2), TuplesKt.to("pulseCategory", pulseCategory), TuplesKt.to("isAmountEditable", Boolean.valueOf(z10)));
        ExtraDataPlugin extraDataPlugin2 = paymentBaseClass.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
        String refId = extraDataPlugin2 != null ? extraDataPlugin2.getRefId() : null;
        Boolean bool3 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool3, bool)) {
            GU39Hcg.eszJ2B0a.jAM6dcNA();
        }
        if (Intrinsics.areEqual(bool3, bool2)) {
            GU39Hcg.eszJ2B0a.zlPyDfl();
        }
        InstrumentData instrumentData2 = paymentBaseClass.getInstrumentData();
        String receiverVPA = instrumentData2 != null ? instrumentData2.getReceiverVPA() : null;
        InstrumentData instrumentData3 = paymentBaseClass.getInstrumentData();
        String receiverAccountNumber = instrumentData3 != null ? instrumentData3.getReceiverAccountNumber() : null;
        InstrumentData instrumentData4 = paymentBaseClass.getInstrumentData();
        String receiverIfsc = instrumentData4 != null ? instrumentData4.getReceiverIfsc() : null;
        String amountInString = (z10 || (paymentData = paymentBaseClass.getPaymentData()) == null) ? null : paymentData.getAmountInString();
        InstrumentData instrumentData5 = paymentBaseClass.getInstrumentData();
        String receiverCustId = instrumentData5 != null ? instrumentData5.getReceiverCustId() : null;
        ReceiverData receiverData = paymentBaseClass.getReceiverData();
        String phoneNumber = receiverData != null ? receiverData.getPhoneNumber() : null;
        InstrumentData instrumentData6 = paymentBaseClass.getInstrumentData();
        String receiverAccountRefId = instrumentData6 != null ? instrumentData6.getReceiverAccountRefId() : null;
        IntentPaymentModelClass intentPaymentModelClass = paymentBaseClass instanceof IntentPaymentModelClass ? (IntentPaymentModelClass) paymentBaseClass : null;
        if (intentPaymentModelClass == null) {
            string = null;
        } else {
            Uri uriPwNLHN6 = intentPaymentModelClass.pwNLHN6();
            if (uriPwNLHN6 == null) {
                uriPwNLHN6 = intentPaymentModelClass.pfHToxF();
            }
            if (uriPwNLHN6 != null) {
                string = uriPwNLHN6.toString();
            } else {
                string = null;
            }
        }
        String senderVPA = (!(paymentBaseClass instanceof CollectPaymentModelClass) || (instrumentData = paymentBaseClass.getInstrumentData()) == null) ? null : instrumentData.getSenderVPA();
        BeneficiaryContactPaymentModel beneficiaryContactPaymentModel = paymentBaseClass instanceof BeneficiaryContactPaymentModel ? (BeneficiaryContactPaymentModel) paymentBaseClass : null;
        if (beneficiaryContactPaymentModel != null) {
            int mode = RFQ3AA8.CUSTOMER_ID_AND_VPA.getMode();
            Integer p2pEASMode = beneficiaryContactPaymentModel.getP2pEASMode();
            if (p2pEASMode == null || mode != p2pEASMode.intValue()) {
                extraDataPlugin = paymentBaseClass.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
                if (extraDataPlugin != null) {
                    zAreEqual = Intrinsics.areEqual(bool3, extraDataPlugin.isVpaEntered());
                } else {
                    zAreEqual = false;
                }
                z11 = zAreEqual;
            }
        } else {
            extraDataPlugin = paymentBaseClass.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
            if (extraDataPlugin != null) {
                zAreEqual = Intrinsics.areEqual(bool3, extraDataPlugin.isVpaEntered());
            } else {
                zAreEqual = false;
            }
            if (zAreEqual) {
            }
        }
        PaymentCombinationRequest paymentCombinationRequest = new PaymentCombinationRequest(receiverVPA, receiverAccountNumber, receiverIfsc, amountInString, receiverCustId, phoneNumber, receiverAccountRefId, null, string, paymentBaseClass, false, null, null, senderVPA, null, Boolean.valueOf(z11), 20608, null);
        paymentCombinationRequest.setMid(paymentBaseClass.n84TFkA9());
        ScanPaymentModelClass scanPaymentModelClass = paymentBaseClass instanceof ScanPaymentModelClass ? (ScanPaymentModelClass) paymentBaseClass : null;
        paymentCombinationRequest.setQrCodeId(scanPaymentModelClass != null ? scanPaymentModelClass.getQrId() : null);
        paymentCombinationRequest.setMVpa(paymentBaseClass.rtsRj());
        paymentCombinationRequest.setPulseCategory(pulseCategory);
        paymentCombinationRequest.setCampaignIdLastActionPair(pair);
        if (refId != null) {
            String str = StringsKt.isBlank(refId) ? null : refId;
            if (str != null) {
                String str2 = str;
                GU39Hcg.eszJ2B0a.yRhi0ouT(this.aXYSYCVY, str2, paymentCombinationRequest, paymentBaseClass.getEnterAmountFlow(), paymentBaseClass.getTracker(), true, coroutineScope);
                return new Pair(W7Cnq5.eszJ2B0a.eszJ2B0a(str2), Integer.valueOf(this.eszJ2B0a.aXYSYCVY(paymentCombinationRequest)));
            }
        }
        String strRCZ0V = GU39Hcg.eszJ2B0a.rCZ0V(this.aXYSYCVY, paymentCombinationRequest, paymentBaseClass.getTracker(), coroutineScope, true);
        if (paymentBaseClass.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String() == null) {
            paymentBaseClass.rrOpSI(new ExtraDataPlugin(null, null, false, false, false, false, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 2097151, null));
        }
        ExtraDataPlugin extraDataPlugin3 = paymentBaseClass.getQ7.SFMiYa.WEEX_CRASHLYTICS_EXTRA_DATA_KEY java.lang.String();
        if (extraDataPlugin3 != null) {
            extraDataPlugin3.setRefId(strRCZ0V);
        }
        return new Pair(W7Cnq5.eszJ2B0a.eszJ2B0a(strRCZ0V), Integer.valueOf(this.eszJ2B0a.aXYSYCVY(paymentCombinationRequest)));
    }
}
