package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class DownTimeBankInfo extends BaseDataModel {

    @SerializedName(SDKConstants.KEY_BANK_CODE)
    private String bankCode;

    @SerializedName("bankHealth")
    private String bankHealth;

    @SerializedName("bankMessage")
    private String bankMessage;

    @SerializedName("preferredAction")
    private String preferredAction;

    public String getBankCode() {
        return this.bankCode;
    }

    public String getBankHealth() {
        return this.bankHealth;
    }

    public String getBankMessage() {
        return this.bankMessage;
    }

    public String getPreferredAction() {
        return this.preferredAction;
    }

    public void setBankCode(String str) {
        this.bankCode = str;
    }

    public void setBankHealth(String str) {
        this.bankHealth = str;
    }

    public void setBankMessage(String str) {
        this.bankMessage = str;
    }

    public void setPreferredAction(String str) {
        this.preferredAction = str;
    }
}
