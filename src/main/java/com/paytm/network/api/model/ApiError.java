package com.paytm.network.api.model;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public class ApiError {
    private String mAlertMessage;
    private int mErrorCode;
    private String mMessage;
    private String mTitle;
    private String mUrl;

    public ApiError() {
    }

    public String getAlertMessage() {
        return this.mAlertMessage;
    }

    public int getErrorCode() {
        return this.mErrorCode;
    }

    public String getMessage() {
        return this.mMessage;
    }

    public String getTitle() {
        return this.mTitle;
    }

    public String getUrl() {
        return this.mUrl;
    }

    public void setAlertMessage(String str) {
        this.mAlertMessage = str;
    }

    public void setErrorCode(int i10) {
        this.mErrorCode = i10;
    }

    public void setMessage(String str) {
        this.mMessage = str;
    }

    public void setTitle(String str) {
        this.mTitle = str;
    }

    public void setUrl(String str) {
        this.mUrl = str;
    }

    public ApiError(int i10, String str, String str2) {
        this.mErrorCode = i10;
        this.mTitle = str;
        this.mAlertMessage = str2;
    }
}
