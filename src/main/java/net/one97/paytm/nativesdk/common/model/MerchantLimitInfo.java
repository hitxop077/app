package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class MerchantLimitInfo extends BaseDataModel {

    @SerializedName("message")
    private String message;

    @SerializedName("remainingLimit")
    private String remainingLimit;

    public String getMessage() {
        return this.message;
    }

    public String getRemainingLimit() {
        return this.remainingLimit;
    }
}
