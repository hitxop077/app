package net.one97.paytm.nativesdk.common.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class TransactionResponse extends BaseDataModel {

    @SerializedName("errorMessage")
    @Expose
    private String errorMessage;

    @SerializedName("INTERNALERRORCODEID")
    @Expose
    private String internalErrorCodeId;

    @SerializedName(SDKConstants.GA_RESPCODE)
    @Expose
    private String respCode;

    @SerializedName("retryAllowed")
    @Expose
    private Boolean retryAllowed;

    @SerializedName("STATUS")
    @Expose
    private String status;

    public String getErrorMessage() {
        return this.errorMessage;
    }

    public String getInternalErrorCodeId() {
        return this.internalErrorCodeId;
    }

    public String getRespCode() {
        return this.respCode;
    }

    public Boolean getRetryAllowed() {
        return this.retryAllowed;
    }

    public String getStatus() {
        return this.status;
    }

    public void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public void setInternalErrorCodeId(String str) {
        this.internalErrorCodeId = str;
    }

    public void setRetryAllowed(Boolean bool) {
        this.retryAllowed = bool;
    }

    public void setSTATUS(String str) {
        this.status = str;
    }
}
