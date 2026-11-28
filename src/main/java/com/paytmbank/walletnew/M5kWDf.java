package com.paytmbank.walletnew;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import net.one97.paytm.common.entity.wallet.CJRSendMoneyResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class M5kWDf extends PBNetworkDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("type")
    private String f2692a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("status")
    private String f2693b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("statusCode")
    private String f2694c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("statusMessage")
    private String f2695d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName("orderId")
    private String f2696e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SerializedName("requestGuid")
    private String f2697f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @SerializedName("response")
    private CJRSendMoneyResponse f2698g;

    public CJRSendMoneyResponse a() {
        return this.f2698g;
    }

    public String b() {
        return this.f2693b;
    }

    public String c() {
        return this.f2694c;
    }

    public String d() {
        return this.f2695d;
    }
}
