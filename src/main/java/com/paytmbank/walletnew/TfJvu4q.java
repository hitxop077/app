package com.paytmbank.walletnew;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.networkmodule.model.PBNetworkDataModel;
import net.one97.paytm.common.entity.wallet.CJRBankDetailsResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class TfJvu4q extends PBNetworkDataModel {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("statusCode")
    private String f3111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("statusMessage")
    private String f3112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("response")
    private CJRBankDetailsResponse f3113c;

    public CJRBankDetailsResponse a() {
        return this.f3113c;
    }

    public String b() {
        return this.f3111a;
    }

    public String c() {
        return this.f3112b;
    }
}
