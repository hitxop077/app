package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class RiskConvenienceFeeItem extends BaseDataModel {

    @SerializedName("feePercent")
    private String feePercent;

    @SerializedName(SDKConstants.PAY_METHOD)
    private String payMethod;

    @SerializedName("reason")
    private String reason;

    public String getFeePercent() {
        return this.feePercent;
    }

    public String getPayMethod() {
        return this.payMethod;
    }

    public String getReason() {
        return this.reason;
    }

    public void setFeePercent(String str) {
        this.feePercent = str;
    }

    public void setPayMethod(String str) {
        this.payMethod = str;
    }

    public void setReason(String str) {
        this.reason = str;
    }
}
