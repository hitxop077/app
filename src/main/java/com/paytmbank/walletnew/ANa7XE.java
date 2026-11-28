package com.paytmbank.walletnew;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.walletnew.coreModel.PBDataModelItem;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class ANa7XE extends PBDataModelItem {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("txnStatus")
    private String f2170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("txnMessage")
    private String f2171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("displayMessage")
    private String f2172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("txnGuid")
    private String f2173d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName("statusMessage")
    private String f2174e;

    public String a() {
        return this.f2172c;
    }

    public String b() {
        return this.f2170a;
    }

    @Override // com.paytmbank.walletnew.coreModel.PBDataModelItem
    public String getName() {
        return null;
    }
}
