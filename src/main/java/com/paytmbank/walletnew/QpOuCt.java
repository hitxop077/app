package com.paytmbank.walletnew;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.walletnew.passbook.beans.PBCJRTransaction;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class QpOuCt extends MYv3LMK {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("mLastUpdateTime")
    private long f2848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("ledgerTag")
    private String f2849b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("requestGuid")
    private String f2850c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("orderId")
    private String f2851d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName("statusCode")
    private String f2852e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SerializedName("statusMessage")
    private String f2853f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @SerializedName("response")
    public ArrayList<PBCJRTransaction> f2854g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @SerializedName("mMetadata")
    private String f2855h;

    public String a() {
        return this.f2853f;
    }

    public ArrayList b() {
        return this.f2854g;
    }

    public String getStatusCode() {
        return this.f2852e;
    }
}
