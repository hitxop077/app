package net.one97.paytm.common.entity.wallet;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.common.entity.IJRDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRLimitStatusResponse implements IJRDataModel {

    @SerializedName("allowedLimit")
    private double mAllowedLimit;

    @SerializedName("allowedP2BForSdMerchant")
    private String mAllowedP2BForSdMerchant;

    @SerializedName("creditConsumed")
    private double mCreditConsumed;

    @SerializedName("thresholdAchieved")
    private String mThresholdAchieved;

    @SerializedName("walletRbiType")
    private String mWalletRbiType;

    public double getAllowedLimit() {
        return this.mAllowedLimit;
    }

    public String getAllowedP2BForSdMerchant() {
        return this.mAllowedP2BForSdMerchant;
    }

    public double getCreditConsumed() {
        return this.mCreditConsumed;
    }

    public String getThresholdAchieved() {
        return this.mThresholdAchieved;
    }

    public String getWalletRbiType() {
        return this.mWalletRbiType;
    }
}
