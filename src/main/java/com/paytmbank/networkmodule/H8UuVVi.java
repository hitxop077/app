package com.paytmbank.networkmodule;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public class H8UuVVi implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("error_title")
    private String f1888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
    private String f1889b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("title")
    private String f1890c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("status")
    private PNhZ1c f1891d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName("additional_info")
    private JQAVH f1892e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SerializedName("errorCode")
    private String f1893f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @SerializedName("code")
    private String f1894g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @SerializedName("error_message")
    private String f1895h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @SerializedName("internal_code")
    private String f1896i;

    public final JQAVH a() {
        return this.f1892e;
    }

    public final PNhZ1c b() {
        return this.f1891d;
    }
}
