package com.paytmbank.walletnew.walletaddmoney.listeners;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public interface IJRAddMoneyHelperListener {
    void handlePromoClick(String str);

    void isExtraVerifyCall(boolean z10);

    boolean isFromThirdPartyApp();

    boolean isManualPromoAppmanagerEnabled();

    boolean isOROffersFlowEnabled();

    void onAddMoneyInvalidAmountEntered(String str);

    void onAddMoneyRequestComplete();

    void onAddMoneyRequestStart();

    void onAddMoneyVerifyResponse(String str);
}
