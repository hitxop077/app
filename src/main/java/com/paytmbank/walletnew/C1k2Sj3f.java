package com.paytmbank.walletnew;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class C1k2Sj3f extends MYv3LMK {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("currentbalance")
    private String f2234a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("walletRbiType")
    private String f2235b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("trustFactor")
    private String f2236c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("walletOperationType")
    private String f2237d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName("isLimitApplicable")
    private boolean f2238e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SerializedName("limitMessage")
    private String f2239f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @SerializedName("message")
    private String f2240g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @SerializedName("allowedBalance")
    private String f2241h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @SerializedName("response")
    private Object f2242i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @SerializedName("addMoneyDestination")
    private String f2243j;

    public String a() {
        return this.f2243j;
    }

    public String b() {
        return this.f2240g;
    }

    public boolean c() {
        return this.f2238e;
    }

    public String toString() {
        return new Gson().toJson(this);
    }
}
