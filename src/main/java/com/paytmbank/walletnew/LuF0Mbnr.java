package com.paytmbank.walletnew;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class LuF0Mbnr extends PBNetworkDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("orderId")
    String f2676a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("status")
    String f2677b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("statusCode")
    String f2678c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("statusMessage")
    String f2679d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName("response")
    net.one97.paytm.P2B.AAnYcst f2680e;

    public net.one97.paytm.P2B.AAnYcst a() {
        return this.f2680e;
    }

    public String b() {
        return this.f2677b;
    }
}
