package com.paytmbank.bankmt.mtwallet.helper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public interface AddMoneyHelperListener {
    void onAddMoneyInvalidAmountEntered(String str);

    void onAddMoneyRequestComplete();

    void onAddMoneyRequestStart();

    void onAddMoneyVerifyResponse(String str);
}
