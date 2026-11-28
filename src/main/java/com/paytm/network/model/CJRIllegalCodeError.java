package com.paytm.network.model;

import com.google.gson.annotations.SerializedName;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class CJRIllegalCodeError implements Serializable {
    private static final long serialVersionUID = 1;

    @SerializedName("additional_info")
    private ErrorAdditionalInfo additionalInfo;

    @SerializedName("code")
    private String code;

    @SerializedName("errorCode")
    private String errorCode;

    @SerializedName("error_message")
    private String error_message;

    @SerializedName(AddMoneyConstants.THIRD_PARTY_ERROR)
    private String mError;

    @SerializedName("error_title")
    private String mErrorTitle;

    @SerializedName("internal_code")
    private String mInternalErrorCode;

    @SerializedName("status")
    private CJRStatusError mStatusError;

    @SerializedName("title")
    private String mTitle;

    public ErrorAdditionalInfo getAdditionalInfo() {
        return this.additionalInfo;
    }

    public String getCode() {
        return this.code;
    }

    public String getError() {
        return this.mError;
    }

    public String getErrorCode() {
        return this.errorCode;
    }

    public String getError_message() {
        return this.error_message;
    }

    public CJRStatusError getStatusError() {
        return this.mStatusError;
    }

    public String getTitle() {
        return this.mTitle;
    }

    public String getmErrorTitle() {
        return this.mErrorTitle;
    }

    public String getmInternalErrorCode() {
        return this.mInternalErrorCode;
    }

    public void setError_message(String str) {
        this.error_message = str;
    }

    public void setStatusError(CJRStatusError cJRStatusError) {
        this.mStatusError = cJRStatusError;
    }

    public void setmInternalErrorCode(String str) {
        this.mInternalErrorCode = str;
    }
}
