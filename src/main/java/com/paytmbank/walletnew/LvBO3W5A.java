package com.paytmbank.walletnew;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class LvBO3W5A extends MYv3LMK {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("type")
    private String f2681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("requestGuid")
    private String f2682b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("orderId")
    private String f2683c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("status")
    private String f2684d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName("statusCode")
    private String f2685e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SerializedName("statusMessage")
    private String f2686f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @SerializedName("response")
    private C1k2Sj3f f2687g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @SerializedName("metadata")
    private Object f2688h;

    public C1k2Sj3f a() {
        return this.f2687g;
    }

    public String toString() {
        return new Gson().toJson(this);
    }
}
