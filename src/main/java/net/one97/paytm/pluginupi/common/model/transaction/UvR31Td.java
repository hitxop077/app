package net.one97.paytm.pluginupi.common.model.transaction;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class UvR31Td extends net.one97.paytm.pluginupi.common.model.SFMiYa {

    @SerializedName("code")
    private String code;

    @SerializedName("message")
    private String message;

    @SerializedName("referralCode")
    private String referralCode;

    @SerializedName("referralContent")
    private String referralContent;

    @SerializedName("referralUrl")
    private String referralUrl;

    @SerializedName("status")
    private String status;

    public String getCode() {
        return this.code;
    }

    public String getMessage() {
        return this.message;
    }

    public String getReferralCode() {
        return this.referralCode;
    }

    public String getReferralContent() {
        return this.referralContent;
    }

    public String getReferralUrl() {
        return this.referralUrl;
    }

    public String getStatus() {
        return this.status;
    }
}
