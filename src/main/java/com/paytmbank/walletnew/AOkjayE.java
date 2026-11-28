package com.paytmbank.walletnew;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.walletwrapper.WalletIJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class AOkjayE extends MYv3LMK implements WalletIJRDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("scope")
    private String f2178a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("resourceOwnerId")
    private String f2179b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName(p497q7.SFMiYa.ACCESS_TOKEN_EXTRA)
    private String f2180c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("expires")
    private long f2181d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
    private String f2182e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SerializedName("error_description")
    private String f2183f;

    public String a() {
        return this.f2180c;
    }

    public String b() {
        return this.f2182e;
    }

    public String c() {
        return this.f2183f;
    }
}
