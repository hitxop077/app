package com.paytmbank.walletnew;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class NTSBUX extends PBNetworkDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("type")
    private String f2733a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("requestGuid")
    private String f2734b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("orderId")
    private String f2735c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("status")
    private String f2736d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName("statusCode")
    private String f2737e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SerializedName("statusMessage")
    private String f2738f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @SerializedName("response")
    private R19Com f2739g;

    public R19Com a() {
        return this.f2739g;
    }

    public String b() {
        return this.f2736d;
    }

    public String c() {
        return this.f2738f;
    }

    public String toString() {
        return new Gson().toJson(this);
    }
}
