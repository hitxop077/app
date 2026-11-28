package com.paytmbank.walletnew;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.walletnew.coreModel.PBDataModelItem;
import net.one97.paytm.common.entity.wallet.CJRSendMoneyResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class Ln4GY extends PBDataModelItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("type")
    private String f2669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("status")
    private String f2670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("statusCode")
    private String f2671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("statusMessage")
    private String f2672d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName("orderId")
    private String f2673e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SerializedName("requestGuid")
    private String f2674f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @SerializedName("response")
    private CJRSendMoneyResponse f2675g;

    public CJRSendMoneyResponse a() {
        return this.f2675g;
    }

    public String b() {
        return this.f2670b;
    }

    public String c() {
        return this.f2671c;
    }

    public String d() {
        return this.f2672d;
    }

    @Override // com.paytmbank.walletnew.coreModel.PBDataModelItem
    public String getName() {
        return null;
    }
}
