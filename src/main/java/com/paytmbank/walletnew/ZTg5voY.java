package com.paytmbank.walletnew;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class ZTg5voY extends MYv3LMK {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("response")
    private Te34yCgN f3389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("statusCode")
    private String f3390b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("status")
    private String f3391c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("requestGuid")
    private String f3392d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName("orderId")
    private String f3393e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SerializedName("statusMessage")
    private String f3394f;

    public Te34yCgN a() {
        return this.f3389a;
    }

    public String b() {
        return this.f3394f;
    }

    public String getStatusCode() {
        return this.f3390b;
    }

    public String toString() {
        return "ClassPojo [response = " + this.f3389a + ", statusCode = " + this.f3390b + ", status = " + this.f3391c + ", requestGuid = " + this.f3392d + ", orderId = " + this.f3393e + ", statusMessage = " + this.f3394f + "]";
    }
}
