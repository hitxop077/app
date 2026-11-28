package com.paytmbank.walletnew;

import com.paytmbank.networkmodule.model.PBNetworkCustomError;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public interface BcXKTU extends IMjdbpj {
    void hideLoader();

    void hideSendMoneyLoader();

    void loadWalletFragment();

    void onBankSummryApiResponse(PBNetworkDataModel pBNetworkDataModel);

    void onBankSummryResponseEroor(Throwable th2);

    void onCashApiResponseEroor(Throwable th2);

    void onCashWalletApiResponse(PBNetworkDataModel pBNetworkDataModel);

    void onP2BStatusREsponse(PBNetworkDataModel pBNetworkDataModel);

    void onP2BStatusResponseError(Throwable th2);

    void onPostPaidApiResponse(PBNetworkDataModel pBNetworkDataModel);

    void onPostPaidResponseEroor(Throwable th2);

    void onRedeemGvResponse(PBNetworkDataModel pBNetworkDataModel);

    void onRedeemGvResponseEroor(Throwable th2);

    void onSSOTokenError(PBNetworkCustomError pBNetworkCustomError);

    void onSavingAccountNotIssued();

    void onSetBalanceCheck(String str);

    void onSetToolbar();

    void showLoader();

    void showSendMoneyLoader();

    void updateSavingAccBlockView(TEyEX.MY3jR mY3jR);
}
