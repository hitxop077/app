package com.paytmbank.walletnew;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public interface HKw5x78 extends J9DzB {
    double getAmount();

    String getGiftMessage();

    String getMobileNumber();

    String getReceiverName();

    void onPaymentCombinationError(String str);

    void onPaymentCombinationSuccess(String str, String str2);

    void onWalletLimitFailure(String str, String str2);

    void onWalletLimitSuccess();

    void showSessionTimeOut();
}
