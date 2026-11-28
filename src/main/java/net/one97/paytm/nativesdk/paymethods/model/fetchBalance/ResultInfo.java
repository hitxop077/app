package net.one97.paytm.nativesdk.paymethods.model.fetchBalance;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class ResultInfo extends BaseDataModel {

    @SerializedName(SDKConstants.GA_KEY_RESULT_CODE)
    private String resultCode;

    @SerializedName("resultMsg")
    private String resultMsg;

    @SerializedName("resultStatus")
    private String resultStatus;

    public String getResultCode() {
        return this.resultCode;
    }

    public String getResultMsg() {
        return this.resultMsg;
    }

    public String getResultStatus() {
        return this.resultStatus;
    }

    public void setResultCode(String str) {
        this.resultCode = str;
    }

    public void setResultMsg(String str) {
        this.resultMsg = str;
    }

    public void setResultStatus(String str) {
        this.resultStatus = str;
    }

    public String toString() {
        return "ClassPojo [resultMsg = " + this.resultMsg + ", resultCode = " + this.resultCode + ", resultStatus = " + this.resultStatus + "]";
    }
}
