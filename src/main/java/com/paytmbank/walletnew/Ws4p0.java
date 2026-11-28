package com.paytmbank.walletnew;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class Ws4p0 extends MYv3LMK {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("statusCode")
    private String f3279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("status")
    private String f3280b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("requestGuid")
    private String f3281c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("orderId")
    private String f3282d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName("statusMessage")
    private String f3283e;

    public String a() {
        return this.f3280b;
    }

    public String b() {
        return this.f3283e;
    }

    public String toString() {
        return "ClassPojo [statusCode = " + this.f3279a + ", status = " + this.f3280b + ", requestGuid = " + this.f3281c + ", orderId = " + this.f3282d + ", statusMessage = " + this.f3283e + "]";
    }
}
