package com.paytmbank.walletnew.passbook.subWallet;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public interface IJRAddMoneyHelperListener {
    void onAddMoneyInvalidAmountEntered(String str);

    void onAddMoneyRequestComplete();

    void onAddMoneyRequestStart();

    void onAddMoneyVerifyResponse(String str);
}
