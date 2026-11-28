package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class SubscriptionDetailsInfo extends BaseDataModel {

    @SerializedName("amount")
    private String amount;

    @SerializedName(SFMiYa.KEY_DETAILS)
    private Details details;

    @SerializedName("endDate")
    private String endDate;

    @SerializedName("infoMessage")
    private String infoMessage;

    @SerializedName("infoMessageList")
    private List<Object> infoMessageList = null;

    @SerializedName("isAutoRefund")
    private boolean isAutoRefund;

    @SerializedName("isEnabled")
    private boolean isEnabled;

    @SerializedName("maxAmount")
    private String maxAmount;

    @SerializedName("nonSpecificPayMode")
    private boolean nonSpecificPayMode;

    @SerializedName("renewMessage")
    private String renewMessage;

    @SerializedName("saveCardMandatoryAddNPay")
    private boolean saveCardMandatoryAddNPay;

    @SerializedName("showDetails")
    private boolean showDetails;

    @SerializedName("startDate")
    private String startDate;

    @SerializedName(SDKConstants.SUBS_ID)
    private String subsId;

    @SerializedName("subsMaxAmount")
    private String subsMaxAmount;

    @SerializedName("subsType")
    private String subsType;

    @SerializedName("subscriptionPurpose")
    private String subscriptionPurpose;

    @SerializedName("subsfrequency")
    private String subsfrequency;

    public String getAmount() {
        return this.amount;
    }

    public Details getDetails() {
        return this.details;
    }

    public String getEndDate() {
        return this.endDate;
    }

    public String getInfoMessage() {
        return this.infoMessage;
    }

    public List<Object> getInfoMessageList() {
        return this.infoMessageList;
    }

    public String getMaxAmount() {
        return this.maxAmount;
    }

    public String getRenewMessage() {
        return this.renewMessage;
    }

    public String getStartDate() {
        return this.startDate;
    }

    public String getSubsId() {
        return this.subsId;
    }

    public String getSubsMaxAmount() {
        return this.subsMaxAmount;
    }

    public String getSubsType() {
        return this.subsType;
    }

    public String getSubscriptionPurpose() {
        return this.subscriptionPurpose;
    }

    public String getSubsfrequency() {
        return this.subsfrequency;
    }

    public boolean isAutoRefund() {
        return this.isAutoRefund;
    }

    public boolean isIsEnabled() {
        return this.isEnabled;
    }

    public boolean isNonSpecificPayMode() {
        return this.nonSpecificPayMode;
    }

    public boolean isSaveCardMandatoryAddNPay() {
        return this.saveCardMandatoryAddNPay;
    }

    public boolean isShowDetails() {
        return this.showDetails;
    }

    public void setAmount(String str) {
        this.amount = str;
    }

    public void setAutoRefund(boolean z10) {
        this.isAutoRefund = this.isAutoRefund;
    }

    public void setDetails(Details details) {
        this.details = details;
    }

    public void setEndDate(String str) {
        this.endDate = str;
    }

    public void setInfoMessage(String str) {
        this.infoMessage = str;
    }

    public void setInfoMessageList(List<Object> list) {
        this.infoMessageList = list;
    }

    public void setIsEnabled(boolean z10) {
        this.isEnabled = z10;
    }

    public void setMaxAmount(String str) {
        this.maxAmount = str;
    }

    public void setNonSpecificPayMode(boolean z10) {
        this.nonSpecificPayMode = z10;
    }

    public void setRenewMessage(String str) {
        this.renewMessage = str;
    }

    public void setSaveCardMandatoryAddNPay(boolean z10) {
        this.saveCardMandatoryAddNPay = z10;
    }

    public void setShowDetails(boolean z10) {
        this.showDetails = z10;
    }

    public void setStartDate(String str) {
        this.startDate = str;
    }

    public void setSubsId(String str) {
        this.subsId = str;
    }

    public void setSubsMaxAmount(String str) {
        this.subsMaxAmount = str;
    }

    public void setSubsType(String str) {
        this.subsType = str;
    }

    public void setSubscriptionPurpose(String str) {
        this.subscriptionPurpose = str;
    }

    public void setSubsfrequency(String str) {
        this.subsfrequency = str;
    }
}
