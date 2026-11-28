package com.paytmbank.walletnew;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class ECK8f extends PBNetworkDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("status")
    private String f2297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("responseCode")
    private String f2298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("message")
    private String f2299c;

    public String a() {
        return this.f2298b;
    }

    public String b() {
        return this.f2297a;
    }
}
