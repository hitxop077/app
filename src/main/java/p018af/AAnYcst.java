package p018af;

import android.content.Context;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.moneytransfer.base.helper.UhFXwfhx;
import net.one97.paytm.moneytransfer.eas.combination.PCRepository;
import net.one97.paytm.moneytransfer.eas.model.BeneficiaryContactPaymentModel;
import net.one97.paytm.moneytransfer.eas.model.ConfigBucket;
import net.one97.paytm.moneytransfer.eas.model.EASCombinationConfig;
import net.one97.paytm.moneytransfer.eas.model.MY3jR;
import net.one97.paytm.pluginupi.common.utils.ECK8f;
import net.one97.paytm.upi.transaction.common.models.payment.InstrumentData;
import net.one97.paytm.upi.transaction.common.models.payment.PaymentBaseClass;
import net.one97.paytm.upi.transaction.common.models.payment.collectpayment.CollectPaymentModelClass;
import net.one97.paytm.upi.transaction.common.models.payment.deeplink.DeeplinkPaymentModel;
import net.one97.paytm.upi.transaction.common.models.payment.intentpayment.IntentPaymentModelClass;
import net.one97.paytm.upi.transaction.common.models.payment.scanpayment.ScanPaymentModelClass;
import p028ap.PCTimer;
import p078cf.GU39Hcg;
import p634uo.PaymentCombinationRequest;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst {
    public final Context eszJ2B0a;

    public AAnYcst(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.eszJ2B0a = context;
    }

    public final int aXYSYCVY(PaymentCombinationRequest paymentCombinationRequest) {
        Intrinsics.checkNotNullParameter(paymentCombinationRequest, "paymentCombinationRequest");
        Integer numEszJ2B0a = eszJ2B0a(paymentCombinationRequest);
        if (numEszJ2B0a != null) {
            return numEszJ2B0a.intValue();
        }
        PaymentBaseClass paymentBaseClass = paymentCombinationRequest.getPaymentBaseClass();
        try {
            UhFXwfhx.MY3jR mY3jR = UhFXwfhx.pOWyalWZ;
            PCTimer pCTimer = (PCTimer) new Gson().fromJson(mY3jR.q1ORKN().xcLzV().equals("1") ? mY3jR.q1ORKN().fuOP47Cb() : mY3jR.q1ORKN().rpQQ1bZ(), PCTimer.class);
            if (paymentBaseClass instanceof DeeplinkPaymentModel) {
                return pCTimer.getTimer().getScan();
            }
            if (paymentBaseClass instanceof ScanPaymentModelClass) {
                Intrinsics.checkNotNull(paymentBaseClass, "null cannot be cast to non-null type net.one97.paytm.upi.transaction.common.models.payment.scanpayment.ScanPaymentModelClass");
                return ((ScanPaymentModelClass) paymentBaseClass).getIsGlobalQRScan() ? pCTimer.getTimer().getInternational() : pCTimer.getTimer().getScan();
            }
            if (paymentBaseClass instanceof CollectPaymentModelClass) {
                return pCTimer.getTimer().getCollect();
            }
            if (paymentBaseClass instanceof IntentPaymentModelClass) {
                return pCTimer.getTimer().getIntent();
            }
            if (!(paymentBaseClass instanceof BeneficiaryContactPaymentModel)) {
                return pCTimer.getTimer().getDefault();
            }
            InstrumentData instrumentData = ((BeneficiaryContactPaymentModel) paymentBaseClass).getInstrumentData();
            String receiverVPA = instrumentData != null ? instrumentData.getReceiverVPA() : null;
            if (receiverVPA == null || StringsKt.isBlank(receiverVPA)) {
                InstrumentData instrumentData2 = ((BeneficiaryContactPaymentModel) paymentBaseClass).getInstrumentData();
                String receiverAccountRefId = instrumentData2 != null ? instrumentData2.getReceiverAccountRefId() : null;
                if (receiverAccountRefId == null || StringsKt.isBlank(receiverAccountRefId)) {
                    InstrumentData instrumentData3 = ((BeneficiaryContactPaymentModel) paymentBaseClass).getInstrumentData();
                    String receiverAccountNumber = instrumentData3 != null ? instrumentData3.getReceiverAccountNumber() : null;
                    if (receiverAccountNumber != null && !StringsKt.isBlank(receiverAccountNumber)) {
                        InstrumentData instrumentData4 = ((BeneficiaryContactPaymentModel) paymentBaseClass).getInstrumentData();
                        String receiverIfsc = instrumentData4 != null ? instrumentData4.getReceiverIfsc() : null;
                        if (receiverIfsc != null) {
                            if (StringsKt.isBlank(receiverIfsc)) {
                            }
                        }
                    }
                    return pCTimer.getTimer().getCustId();
                }
            }
            return pCTimer.getTimer().getVpa();
        } catch (Exception unused) {
            return UhFXwfhx.pOWyalWZ.q1ORKN().gCEutX() * 1000;
        }
    }

    public final Integer eszJ2B0a(PaymentCombinationRequest paymentCombinationRequest) {
        String strDUI84 = GU39Hcg.eszJ2B0a.dUI84(paymentCombinationRequest, true);
        EASCombinationConfig eASCombinationConfigBsO5Vo = PCRepository.eszJ2B0a.bsO5Vo();
        if (eASCombinationConfigBsO5Vo != null) {
            String configBucket1 = "default";
            for (ConfigBucket configBucket : eASCombinationConfigBsO5Vo.getConfigData()) {
                if (configBucket.getFlow().contains(strDUI84)) {
                    configBucket1 = ECK8f.eszJ2B0a.osx7Pl0E(this.eszJ2B0a, configBucket.getRolloutValue()) ? configBucket.getConfigBucket1() : configBucket.getConfigBucket2();
                }
            }
            MY3jR mY3jR = eASCombinationConfigBsO5Vo.getCombinationApiConfig().get(configBucket1);
            if (mY3jR == null) {
                mY3jR = eASCombinationConfigBsO5Vo.getCombinationApiConfig().get("default");
            }
            if (mY3jR != null) {
                return Integer.valueOf(mY3jR.getLocalTimeout());
            }
        }
        return null;
    }
}
