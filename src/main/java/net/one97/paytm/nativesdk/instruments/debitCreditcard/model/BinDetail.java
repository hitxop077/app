package net.one97.paytm.nativesdk.instruments.debitCreditcard.model;

import android.text.TextUtils;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class BinDetail extends BaseDataModel {

    @SerializedName("bin")
    @Expose
    private String bin;

    @SerializedName("cnMax")
    @Expose
    private String cardNumberMaxLength;

    @SerializedName("cnMin")
    @Expose
    private String cardNumberMinLength;

    @SerializedName("channelCode")
    @Expose
    private String channelCode;

    @SerializedName("channelName")
    @Expose
    private String channelName;

    @SerializedName("cvvL")
    @Expose
    private String cvvLength;

    @SerializedName("cvvR")
    @Expose
    private String cvvRequired;

    @SerializedName("expR")
    @Expose
    private String expiryRequired;

    @SerializedName(SDKConstants.ICON_URL)
    @Expose
    private String iconUrl;

    @SerializedName("isActive")
    @Expose
    private String isActive;

    @SerializedName("isEligibleForCoft")
    private boolean isEligibleForCoft;

    @SerializedName("isIndian")
    private String isIndian;

    @SerializedName("issuingBank")
    @Expose
    private String issuingBank;

    @SerializedName("issuingBankCode")
    @Expose
    private String issuingBankCode;

    @SerializedName("issuingBankRegional")
    @Expose
    private String issuingBankRegional;

    @SerializedName("paymentMode")
    @Expose
    private String paymentMode;

    public String getBin() {
        return this.bin;
    }

    public String getCardNumberMaxLength() {
        return this.cardNumberMaxLength;
    }

    public String getCardNumberMinLength() {
        return this.cardNumberMinLength;
    }

    public String getChannelCode() {
        return this.channelCode;
    }

    public String getChannelName() {
        return this.channelName;
    }

    public String getCvvLength() {
        return this.cvvLength;
    }

    public String getCvvRequired() {
        return this.cvvRequired;
    }

    public String getExpiryRequired() {
        return this.expiryRequired;
    }

    public String getIconUrl() {
        return this.iconUrl;
    }

    public String getIsActive() {
        return this.isActive;
    }

    public String getIsIndian() {
        return this.isIndian;
    }

    public String getIssuingBank() {
        return this.issuingBank;
    }

    public String getIssuingBankCode() {
        return this.issuingBankCode;
    }

    public String getIssuingBankRegional() {
        return TextUtils.isEmpty(this.issuingBankRegional) ? this.issuingBank : this.issuingBankRegional;
    }

    public String getPaymentMode() {
        return this.paymentMode;
    }

    public boolean isEligibleForCoFT() {
        return this.isEligibleForCoft;
    }

    public void setBin(String str) {
        this.bin = str;
    }

    public void setCardNumberMaxLength(String str) {
        this.cardNumberMaxLength = str;
    }

    public void setCardNumberMinLength(String str) {
        this.cardNumberMinLength = str;
    }

    public void setChannelCode(String str) {
        this.channelCode = str;
    }

    public void setChannelName(String str) {
        this.channelName = str;
    }

    public void setCvvLength(String str) {
        this.cvvLength = str;
    }

    public void setCvvRequired(String str) {
        this.cvvRequired = str;
    }

    public void setExpiryRequired(String str) {
        this.expiryRequired = str;
    }

    public void setIconUrl(String str) {
        this.iconUrl = str;
    }

    public void setIsActive(String str) {
        this.isActive = str;
    }

    public void setIsIndian(String str) {
        this.isIndian = str;
    }

    public void setIssuingBank(String str) {
        this.issuingBank = str;
    }

    public void setIssuingBankCode(String str) {
        this.issuingBankCode = str;
    }

    public void setIssuingBankRegional(String str) {
        this.issuingBankRegional = str;
    }

    public void setPaymentMode(String str) {
        this.paymentMode = str;
    }
}
