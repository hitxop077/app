package net.one97.paytm.nativesdk.instruments.emi.listeners;

import java.util.List;
import net.one97.paytm.nativesdk.common.listeners.BaseViewActions;
import net.one97.paytm.nativesdk.common.model.ResponseDataCarrier;
import net.one97.paytm.nativesdk.common.model.applyOffer.UnifiedOfferBody;
import net.one97.paytm.nativesdk.emi.EmiDetailsModel;
import net.one97.paytm.nativesdk.emiSubvention.models.BankData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public interface EmiClickListener extends BaseViewActions {
    void changeCardUi(boolean z10);

    void changeCardUi(boolean z10, String str);

    int checkIfCardIsAlreadyAddedAsNewCard(String str);

    String getBin6();

    String getSavedCardType();

    void hideProgressLoader();

    void onBankOffersFetched(UnifiedOfferBody unifiedOfferBody);

    void onConvenienceFeeFetchError();

    void onConvenienceFeeFetched();

    void onOfferApplyResponseFetched(ResponseDataCarrier<List<EmiDetailsModel>> responseDataCarrier);

    void onOfferDiscoveryResponseFetched(BankData bankData, ResponseDataCarrier<List<EmiDetailsModel>> responseDataCarrier);

    void onTenureFailure(String str, String str2);

    void onTenureSuccess(String str);

    void onViewSelected();

    void selectThisNewCard(int i10);

    void showAnimation(boolean z10);

    void showProgressLoader();
}
