package net.one97.paytm.nativesdk.instruments.emi.listeners;

import kotlin.Metadata;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.FetchCardDetailsResponse;
import net.one97.paytm.nativesdk.instruments.debitCreditcard.model.BinResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&J&\u0010\u0006\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nH&J&\u0010\u000b\u001a\u00020\u00032\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\bH&J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\bH&J \u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0015À\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/emi/listeners/NewCardCommunicator;", "", "onBinFetched", "", "binDetails", "Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/model/BinResponse;", "onCardDetailsFetch", SDKConstants.CARD_NUMBER, "", "cardDetailsResponse", "Lnet/one97/paytm/nativesdk/common/model/FetchCardDetailsResponse;", "onProceedButtonClicked", "binResponse", "cardInfo", "onCardNumberChanged", "tillEnteredNumber", "setCoFTData", "isToSaveCard", "", "isEligibleForCoFT", "isCoFTConsentGiven", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface NewCardCommunicator {
    void onBinFetched(BinResponse binDetails);

    void onCardDetailsFetch(String cardNumber, BinResponse binDetails, FetchCardDetailsResponse cardDetailsResponse);

    void onCardNumberChanged(String tillEnteredNumber);

    void onProceedButtonClicked(String cardNumber, BinResponse binResponse, String cardInfo);

    void setCoFTData(boolean isToSaveCard, boolean isEligibleForCoFT, boolean isCoFTConsentGiven);
}
