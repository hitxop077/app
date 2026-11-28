package com.paytmbank.walletnew;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public interface Cp3LsT0 extends J9DzB {
    String getFullFillmentFailedMessage();

    void onFailedOrder(double d10, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10);

    void onFullfillmentFailedOrder(double d10, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9);

    void onPendingOrder(double d10, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10);

    void onSuccessfulOrder(String str, double d10, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10);

    @Override // com.paytmbank.walletnew.J9DzB
    void showLoader(boolean z10);

    void updateGvBalance(double d10);
}
