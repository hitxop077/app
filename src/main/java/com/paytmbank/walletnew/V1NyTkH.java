package com.paytmbank.walletnew;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.walletnew.walletwrapper.WalletIJRDataModel;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class V1NyTkH extends MYv3LMK implements WalletIJRDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("accountNumber")
    private String f3190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("branchId")
    private String f3191b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("cifNumber")
    private String f3192c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("createDate")
    private long f3193d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName("createdBy")
    private String f3194e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SerializedName(p497q7.SFMiYa.KEY_SIGN_UP_FIRST_NAME)
    private String f3195f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @SerializedName("ifscCode")
    private String f3196g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @SerializedName(p497q7.SFMiYa.KEY_SIGN_UP_LAST_NAME)
    private String f3197h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @SerializedName("processId")
    private String f3198i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @SerializedName("solId")
    private String f3199j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @SerializedName("status")
    private String f3200k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @SerializedName("updateDate")
    private long f3201l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @SerializedName("updatedBy")
    private String f3202m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @SerializedName("userId")
    private String f3203n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @SerializedName("custId")
    private String f3204o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @SerializedName("nomineeList")
    private ArrayList<Object> f3205p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @SerializedName("errorMessage")
    private String f3206q;

    public String a() {
        return c() + " " + e();
    }

    public String b() {
        return this.f3190a;
    }

    public String c() {
        return this.f3195f;
    }

    public String d() {
        return this.f3196g;
    }

    public String e() {
        return this.f3197h;
    }
}
