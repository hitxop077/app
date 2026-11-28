package com.paytmbank.walletnew;

import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.paytmbank.walletnew.walletlanding.model.AMCashWalletResponse;
import com.paytmbank.walletnew.walletwrapper.WalletIJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class ZKlYMVf extends MYv3LMK implements WalletIJRDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("type")
    private String f3377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("requestGuid")
    private String f3378b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("orderId")
    private String f3379c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("status")
    private String f3380d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName("statusCode")
    private String f3381e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @SerializedName("statusMessage")
    private String f3382f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @SerializedName("response")
    private AMCashWalletResponse f3383g;

    public AMCashWalletResponse a() {
        return this.f3383g;
    }

    public String toString() {
        return new Gson().toJson(this);
    }
}
