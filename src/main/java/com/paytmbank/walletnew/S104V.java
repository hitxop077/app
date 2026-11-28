package com.paytmbank.walletnew;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class S104V extends MYv3LMK {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("requestGuid")
    @Expose
    private Object f2968a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("orderId")
    @Expose
    private Object f2969b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("status")
    @Expose
    private String f2970c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("statusCode")
    @Expose
    private String f2971d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName("statusMessage")
    @Expose
    private String f2972e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SerializedName("response")
    @Expose
    private RImouE f2973f;

    public RImouE a() {
        return this.f2973f;
    }

    public String getStatusCode() {
        return this.f2971d;
    }
}
