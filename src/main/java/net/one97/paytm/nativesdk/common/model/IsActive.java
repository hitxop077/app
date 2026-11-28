package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class IsActive extends BaseDataModel {

    @SerializedName("isLimitApplicable")
    private Boolean isLimitApplicable;

    @SerializedName("isNewWalletUser")
    private Boolean isNewWalletUser;

    @SerializedName("msg")
    private String msg;

    @SerializedName("status")
    private Boolean status;

    @SerializedName("userWalletFreezeDetails")
    private UserWalletFreezeDetails userWalletFreezeDetails;

    @SerializedName("userWalletReactivation")
    private Boolean userWalletReactivation;

    public Boolean getIsLimitApplicable() {
        return this.isLimitApplicable;
    }

    public Boolean getIsNewWalletUser() {
        return this.isNewWalletUser;
    }

    public String getMsg() {
        return this.msg;
    }

    public Boolean getStatus() {
        return this.status;
    }

    public UserWalletFreezeDetails getUserWalletFreezeDetails() {
        return this.userWalletFreezeDetails;
    }

    public Boolean getUserWalletReactivation() {
        return this.userWalletReactivation;
    }

    public void setStatus(Boolean bool) {
        this.status = bool;
    }
}
