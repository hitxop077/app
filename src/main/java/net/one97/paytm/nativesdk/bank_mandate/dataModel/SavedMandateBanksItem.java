package net.one97.paytm.nativesdk.bank_mandate.dataModel;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.io.Serializable;
import java.util.List;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p524r4.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class SavedMandateBanksItem implements Serializable {

    @SerializedName(HicDZW.KEY_ACC_REF_ID)
    private String accRefId;

    @SerializedName("accountHolderName")
    private String accountHolderName;

    @SerializedName(CJRConstants.PASS_ACCT_TYPE)
    private String accountType;

    @SerializedName("channelCode")
    private String channelCode;

    @SerializedName("channelName")
    private String channelName;

    @SerializedName("displayName")
    private String displayName;

    @SerializedName(SDKConstants.ICON_URL)
    private String iconUrl;

    @SerializedName("ifsc")
    private String ifsc;

    @SerializedName("isHybridDisabled")
    private boolean isHybridDisabled;

    @SerializedName("mandateAuthMode")
    private List<String> mandateAuthMode;

    @SerializedName("mandateBankCode")
    private String mandateBankCode;

    @SerializedName("mandateMode")
    private String mandateMode;

    @SerializedName("maskedAccountNumber")
    private String maskedAccountNumber;

    @SerializedName("priority")
    private String priority;

    public String getAccRefId() {
        return this.accRefId;
    }

    public String getAccountHolderName() {
        return this.accountHolderName;
    }

    public String getAccountType() {
        return this.accountType;
    }

    public String getChannelCode() {
        return this.channelCode;
    }

    public String getChannelName() {
        return this.channelName;
    }

    public String getDisplayName() {
        return this.displayName;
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

    public String getMandateBankCode() {
        return this.mandateBankCode;
    }

    public String getMandateMode() {
        return this.mandateMode;
    }

    public String getMaskedAccountNumber() {
        return this.maskedAccountNumber;
    }

    public String getPriority() {
        return this.priority;
    }

    public boolean isIsHybridDisabled() {
        return this.isHybridDisabled;
    }

    public void setAccRefId(String str) {
        this.accRefId = str;
    }

    public void setAccountHolderName(String str) {
        this.accountHolderName = str;
    }

    public void setAccountType(String str) {
        this.accountType = str;
    }

    public void setChannelCode(String str) {
        this.channelCode = str;
    }

    public void setChannelName(String str) {
        this.channelName = str;
    }

    public void setDisplayName(String str) {
        this.displayName = str;
    }

    public void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public void setIfsc(String str) {
        this.ifsc = str;
    }

    public void setIsHybridDisabled(boolean z10) {
        this.isHybridDisabled = z10;
    }

    public void setMandateAuthMode(List<String> list) {
        this.mandateAuthMode = list;
    }

    public void setMandateBankCode(String str) {
        this.mandateBankCode = str;
    }

    public void setMandateMode(String str) {
        this.mandateMode = str;
    }

    public void setMaskedAccountNumber(String str) {
        this.maskedAccountNumber = str;
    }

    public void setPriority(String str) {
        this.priority = str;
    }

    public String toString() {
        return "SavedMandateBanksItem{mandateMode = '" + this.mandateMode + "',mandateAuthMode = '" + this.mandateAuthMode + "',mandateBankCode = '" + this.mandateBankCode + "',accountHolderName = '" + this.accountHolderName + "',maskedAccountNumber = '" + this.maskedAccountNumber + "',accountType = '" + this.accountType + "',accRefId = '" + this.accRefId + "',displayName = '" + this.displayName + "',ifsc = '" + this.ifsc + "',isHybridDisabled = '" + this.isHybridDisabled + "',channelCode = '" + this.channelCode + "',channelName = '" + this.channelName + "'}";
    }
}
