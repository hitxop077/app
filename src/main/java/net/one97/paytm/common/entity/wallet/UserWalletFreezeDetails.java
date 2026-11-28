package net.one97.paytm.common.entity.wallet;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.walletnew.utilitycommon.CJRWWalletKYCDetailsKeys;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class UserWalletFreezeDetails {

    @SerializedName("active")
    private boolean active;

    @SerializedName(CJRWWalletKYCDetailsKeys.FREEZE_CODE)
    private String freezeCode;

    @SerializedName(CJRWWalletKYCDetailsKeys.FREEZE_DESCRIPTION)
    private String freezeDescription;

    @SerializedName(CJRWWalletKYCDetailsKeys.FREEZE_REASON)
    private String freezeReason;

    @SerializedName(CJRWWalletKYCDetailsKeys.FREEZE_STATUS)
    private int freezeStatus;

    @SerializedName("mobileNumberLinked")
    private boolean mobileNumberLinked;

    @SerializedName("onlyFullKycEligibleUser")
    private boolean onlyFullKycEligibleUser;

    @SerializedName("walletRbiState")
    private String walletRbiState;

    public boolean getActive() {
        return this.active;
    }

    public String getFreezeCode() {
        return this.freezeCode;
    }

    public String getFreezeDescription() {
        return this.freezeDescription;
    }

    public String getFreezeReason() {
        return this.freezeReason;
    }

    public int getFreezeStatus() {
        return this.freezeStatus;
    }

    public boolean getMobileNumberLinked() {
        return this.mobileNumberLinked;
    }

    public boolean getOnlyFullKycEligibleUser() {
        return this.onlyFullKycEligibleUser;
    }

    public String getWalletRbiState() {
        return this.walletRbiState;
    }

    public void setActive(boolean z10) {
        this.active = z10;
    }

    public void setFreezeCode(String str) {
        this.freezeCode = str;
    }

    public void setFreezeDescription(String str) {
        this.freezeDescription = str;
    }

    public void setFreezeReason(String str) {
        this.freezeReason = str;
    }

    public void setFreezeStatus(int i10) {
        this.freezeStatus = i10;
    }

    public void setMobileNumberLinked(boolean z10) {
        this.mobileNumberLinked = z10;
    }

    public void setOnlyFullKycEligibleUser(boolean z10) {
        this.onlyFullKycEligibleUser = z10;
    }

    public void setWalletRbiState(String str) {
        this.walletRbiState = str;
    }
}
