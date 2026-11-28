package com.aa.perfiossdk.beans;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class CrashAnalyticsReq {

    @SerializedName("requestPayload")
    private String requestPayload;

    @SerializedName("timestamp")
    @Expose
    private String timestamp;

    @SerializedName("txnId")
    private String txnId;

    public CrashAnalyticsReq(String str, String str2, String str3) {
        this.timestamp = str;
        this.txnId = str2;
        this.requestPayload = str3;
    }
}
