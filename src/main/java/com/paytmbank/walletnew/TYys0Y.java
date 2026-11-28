package com.paytmbank.walletnew;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class TYys0Y extends PBNetworkDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("minTxnAmount")
    private String f3098a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("maxTxnAmount")
    private String f3099b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("fixedCommission")
    private String f3100c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("floatCommission")
    private String f3101d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName("responseCode")
    private String f3102e;

    public String a() {
        return this.f3100c;
    }

    public String b() {
        return this.f3101d;
    }

    public String c() {
        return this.f3099b;
    }

    public String d() {
        return this.f3098a;
    }
}
