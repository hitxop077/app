package net.one97.paytm.nativesdk.paymethods.model;

import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class PaytmAssistParams implements Serializable {
    private String bankCode;
    private String cardType;
    private String payType;

    public String getBankCode() {
        return this.bankCode;
    }

    public String getCardType() {
        return this.cardType;
    }

    public String getPayType() {
        return this.payType;
    }

    public void setBankCode(String str) {
        this.bankCode = str;
    }

    public void setCardType(String str) {
        this.cardType = str;
    }

    public void setPayType(String str) {
        this.payType = str;
    }
}
