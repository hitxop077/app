package com.paytmbank.walletnew;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.walletnew.provider.AddMoneyDeepLinkConstant;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class NkLCk extends MYv3LMK {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName(AddMoneyDeepLinkConstant.QUERY_PARAMETER_ISSUER_ID)
    private String f2747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("expiryTimestamp")
    private String f2748b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("createTimestamp")
    private String f2749c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("subWalletType")
    private String f2750d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName("issuerPhoneNo")
    private String f2751e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SerializedName("issuerName")
    private String f2752f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @SerializedName("txnId")
    private String f2753g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @SerializedName("txnAmount")
    private String f2754h;

    public String a() {
        return this.f2749c;
    }

    public String b() {
        return this.f2752f;
    }

    public String c() {
        return this.f2751e;
    }

    public String d() {
        return this.f2754h;
    }

    public String e() {
        return this.f2753g;
    }

    public String toString() {
        return "ClassPojo [issuerId = " + this.f2747a + ", createTimestamp = " + this.f2749c + ", subWalletType = " + this.f2750d + ", issuerPhoneNo = " + this.f2751e + ", issuerName = " + this.f2752f + ", txnId = " + this.f2753g + ", txnAmount = " + this.f2754h + "]";
    }
}
