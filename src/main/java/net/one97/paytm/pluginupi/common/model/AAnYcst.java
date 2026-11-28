package net.one97.paytm.pluginupi.common.model;

import com.google.gson.annotations.SerializedName;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class AAnYcst extends SFMiYa {

    @SerializedName("BankRRN")
    private String bankRRN;

    @SerializedName("isCommonPayApi")
    private boolean isCommonPayApi;

    @SerializedName("isRetryableTxn")
    private Boolean isRetryableTxn;

    @SerializedName(alternate = {"STATUS"}, value = "status")
    private String merchantStatus;

    @SerializedName(alternate = {"respMessage", SDKConstants.RESPMSG}, value = "message")
    private String message;

    @SerializedName(alternate = {"MID"}, value = "mid")
    private String mid;

    @SerializedName("MobileAppData")
    private Object mobileAppData;

    @SerializedName(alternate = {"ORDERID"}, value = "orderId")
    private String orderId;

    @SerializedName(alternate = {"respCode", SDKConstants.GA_RESPCODE, "responseCode"}, value = "response")
    private String response;

    @SerializedName(alternate = {SDKConstants.TXN_ID}, value = "SeqNo")
    private String seqNo;

    @SerializedName("success")
    private boolean success;

    @SerializedName("TXNDATE")
    private String txnDate;

    @SerializedName("UpiTranlogId")
    private String upiTranlogId;

    @SerializedName("UserProfile")
    private String userProfile;
    private boolean isUpiLite = false;
    private boolean isPaytmOp = false;

    public String getBankRRN() {
        return this.bankRRN;
    }

    public String getMerchantStatus() {
        return this.merchantStatus;
    }

    public String getMessage() {
        return this.message;
    }

    public String getMid() {
        return this.mid;
    }

    public Object getMobileAppData() {
        return this.mobileAppData;
    }

    public String getOrderId() {
        return this.orderId;
    }

    public String getResponse() {
        return this.response;
    }

    public Boolean getRetryableTxn() {
        return this.isRetryableTxn;
    }

    public String getSeqNo() {
        return this.seqNo;
    }

    public String getTxnDate() {
        return this.txnDate;
    }

    public String getUpiTranlogId() {
        return this.upiTranlogId;
    }

    public String getUserProfile() {
        return this.userProfile;
    }

    public boolean isCommonPayApi() {
        return this.isCommonPayApi;
    }

    public boolean isPaytmOp() {
        return this.isPaytmOp;
    }

    public boolean isSuccess() {
        return this.success;
    }

    public boolean isUpiLite() {
        return this.isUpiLite;
    }

    public void setBankRRN(String str) {
        this.bankRRN = str;
    }

    public void setCommonPayApi(boolean z10) {
        this.isCommonPayApi = z10;
    }

    public void setMerchantStatus(String str) {
        this.merchantStatus = str;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setMid(String str) {
        this.mid = str;
    }

    public void setMobileAppData(Object obj) {
        this.mobileAppData = obj;
    }

    public void setOrderId(String str) {
        this.orderId = str;
    }

    public void setResponse(String str) {
        this.response = str;
    }

    public void setRetryableTxn(Boolean bool) {
        this.isRetryableTxn = bool;
    }

    public void setSeqNo(String str) {
        this.seqNo = str;
    }

    public void setSuccess(boolean z10) {
        this.success = z10;
    }

    public void setTxnDate(String str) {
        this.txnDate = str;
    }

    public void setUpiLite(boolean z10) {
        this.isUpiLite = z10;
    }

    public void setUpiTranlogId(String str) {
        this.upiTranlogId = str;
    }

    public void setUserProfile(String str) {
        this.userProfile = str;
    }
}
