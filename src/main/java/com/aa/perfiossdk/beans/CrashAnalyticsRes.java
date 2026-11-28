package com.aa.perfiossdk.beans;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class CrashAnalyticsRes {

    @SerializedName("errorCode")
    @Expose
    private String errorCode;

    @SerializedName("errorMessage")
    @Expose
    private String errorMessage;

    @SerializedName("responsePayload")
    @Expose
    private String responsePayload;

    @SerializedName("timestamp")
    @Expose
    private String timestamp;

    @SerializedName("txnId")
    @Expose
    private String txnId;

    public String getErrorCode() {
        return this.errorCode;
    }

    public String getErrorMessage() {
        return this.errorMessage;
    }

    public String getResponsePayload() {
        return this.responsePayload;
    }

    public String getTimestamp() {
        return this.timestamp;
    }

    public String getTxnId() {
        return this.txnId;
    }

    public void setErrorCode(String str) {
        this.errorCode = str;
    }

    public void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public void setResponsePayload(String str) {
        this.responsePayload = str;
    }

    public void setTimestamp(String str) {
        this.timestamp = str;
    }

    public void setTxnId(String str) {
        this.txnId = str;
    }

    public String toString() {
        return "CrashAnalyticsRes{responsePayload='" + this.responsePayload + "', txnId='" + this.txnId + "', timestamp='" + this.timestamp + "', errorCode='" + this.errorCode + "', errorMessage='" + this.errorMessage + "'}";
    }
}
