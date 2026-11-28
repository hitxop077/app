package net.one97.paytm.nativesdk.bank_mandate.dataModel;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.io.Serializable;
import java.util.List;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class MandateAccountDetails implements Serializable {

    @SerializedName("accountHolderName")
    private String accountHolderName;

    @SerializedName("accountNumber")
    private String accountNumber;

    @SerializedName(CJRConstants.PASS_ACCT_TYPE)
    private String accountType;
    private String authType;

    @SerializedName("channelCode")
    private String channelCode;

    @SerializedName("channelName")
    private String channelName;

    @SerializedName(SDKConstants.ICON_URL)
    private String iconUrl;

    @SerializedName("ifsc")
    private String ifsc;

    @SerializedName("mandateAuthMode")
    private List<String> mandateAuthMode;
    private String mandateType;
    private String paymentMode;

    public String getAccountHolderName() {
        return this.accountHolderName;
    }

    public String getAccountNumber() {
        return this.accountNumber;
    }

    public String getAccountType() {
        return this.accountType;
    }

    public String getAuthType() {
        return this.authType;
    }

    public String getChannelCode() {
        return this.channelCode;
    }

    public String getChannelName() {
        return this.channelName;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public String getIfsc() {
        return this.ifsc;
    }

    public List<String> getMandateAuthMode() {
        return this.mandateAuthMode;
    }

    public String getMandateType() {
        return this.mandateType;
    }

    public String getPaymentMode() {
        return this.paymentMode;
    }

    public void setAccountHolderName(String str) {
        this.accountHolderName = str;
    }

    public void setAccountNumber(String str) {
        this.accountNumber = str;
    }

    public void setAccountType(String str) {
        this.accountType = str;
    }

    public void setAuthType(String str) {
        this.authType = str;
    }

    public void setChannelCode(String str) {
        this.channelCode = str;
    }

    public void setChannelName(String str) {
        this.channelName = str;
    }

    public void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public void setIfsc(String str) {
        this.ifsc = str;
    }

    public void setMandateAuthMode(List<String> list) {
        this.mandateAuthMode = list;
    }

    public void setMandateType(String str) {
        this.mandateType = str;
    }

    public void setPaymentMode(String str) {
        this.paymentMode = str;
    }

    public String toString() {
        return "MandateAccountDetails{accountHolderName = '" + this.accountHolderName + "',accountNumber = '" + this.accountNumber + "',ifsc = '" + this.ifsc + "',accountType = '" + this.accountType + "',iconUrl = '" + this.iconUrl + "',mandateAuthMode = '" + this.mandateAuthMode + "',channelCode = '" + this.channelCode + "',channelName = '" + this.channelName + "'}";
    }
}
