package net.one97.paytm.nativesdk.instruments.emi.listeners;

import java.util.ArrayList;
import kotlin.Metadata;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.model.CardDetails;
import net.one97.paytm.nativesdk.common.model.PaymentIntent;
import net.one97.paytm.nativesdk.emi.EmiDetailsModel;
import net.one97.paytm.nativesdk.emiSubvention.EMIConstants;
import net.one97.paytm.nativesdk.emiSubvention.models.BankData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J0\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH&J4\u0010\u000b\u001a\u00020\u00032\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H&J \u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H&J\b\u0010\u001a\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u001bÀ\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/emi/listeners/EMINewCardAddedListener;", "", "onNewCardAdded", "", "cardInfo", "", "cardHash", "cardDetail", "Lnet/one97/paytm/nativesdk/common/model/CardDetails;", "emiBankData", "Lnet/one97/paytm/nativesdk/emiSubvention/models/BankData;", "setBankOfferCFDetails", EMIConstants.PAYMENT_INTENT, "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/common/model/PaymentIntent;", "instrumentConvenienceFee", "", "emiDetailsModel", "Lnet/one97/paytm/nativesdk/emi/EmiDetailsModel;", "txnProcessor", "Lnet/one97/paytm/nativesdk/common/Requester/TransactionProcessor;", "setCoFTData", "isToSaveCard", "", "isEligibleForCoFT", "isCoFTConsentGiven", "goBackDueToCoftUnavailability", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface EMINewCardAddedListener {
    void goBackDueToCoftUnavailability();

    void onNewCardAdded(String cardInfo, String cardHash, CardDetails cardDetail, BankData emiBankData);

    void setBankOfferCFDetails(ArrayList<PaymentIntent> paymentIntent, double instrumentConvenienceFee, EmiDetailsModel emiDetailsModel, TransactionProcessor txnProcessor);

    void setCoFTData(boolean isToSaveCard, boolean isEligibleForCoFT, boolean isCoFTConsentGiven);
}
