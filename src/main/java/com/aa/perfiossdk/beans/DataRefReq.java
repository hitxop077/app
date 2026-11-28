package com.aa.perfiossdk.beans;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class DataRefReq {

    @SerializedName("fipId")
    private String fipId;

    @SerializedName("linkRefNo")
    private String linkRefNo;

    @SerializedName("maskedAccNo")
    private String maskedAccNo;

    @SerializedName("transactionId")
    private String transactionId;

    public String getFipId() {
        return this.fipId;
    }

    public String getLinkRefNo() {
        return this.linkRefNo;
    }

    public String getMaskedAccNo() {
        return this.maskedAccNo;
    }

    public String getTransactionId() {
        return this.transactionId;
    }

    public void setFipId(String str) {
        this.fipId = str;
    }

    public void setLinkRefNo(String str) {
        this.linkRefNo = str;
    }

    public void setMaskedAccNo(String str) {
        this.maskedAccNo = str;
    }

    public void setTransactionId(String str) {
        this.transactionId = str;
    }
}
