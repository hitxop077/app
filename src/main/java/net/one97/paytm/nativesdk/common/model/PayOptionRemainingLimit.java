package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class PayOptionRemainingLimit extends BaseDataModel {

    @SerializedName("channelCode")
    private String channelCode;

    @SerializedName("limitType")
    private String limitType;

    @SerializedName("remainingLimit")
    private String remainingLimit;

    @SerializedName("userErrorMessage")
    private String userErrorMessage;

    public String getChannelCode() {
        return this.channelCode;
    }

    public String getLimitType() {
        return this.limitType;
    }

    public String getRemainingLimit() {
        return this.remainingLimit;
    }

    public String getUserErrorMessage() {
        return this.userErrorMessage;
    }
}
