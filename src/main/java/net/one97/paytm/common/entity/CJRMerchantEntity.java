package net.one97.paytm.common.entity;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRMerchantEntity implements IJRDataModel {

    @SerializedName("clientId")
    private String mClientId;

    @SerializedName("clientName")
    private String mClientName;

    public String getClientId() {
        return this.mClientId;
    }

    public String getClientName() {
        return this.mClientName;
    }

    public void setClientId(String str) {
        this.mClientId = str;
    }

    public void setClientName(String str) {
        this.mClientName = str;
    }
}
