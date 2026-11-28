package com.paytmbank.networkmodule.model;

import android.net.Uri;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class PBNetworkCustomError extends Exception {
    private boolean isAkamaiError;
    private boolean isRecoverable;
    private boolean isRequestSent;
    private String mAlertMessage;
    private String mAlertTitle;
    public ErrorType mErrorType;
    private String mUrl;
    public PBNetworkResponse networkResponse;
    private int statusCode;
    private String uniqueReference;

    /* JADX INFO: compiled from: Obfuscated */
    public enum ErrorType {
        AuthFailureError,
        ServerError,
        TimeOutError,
        NoConnectionError,
        NetworkError,
        ParsingError,
        ApiCallLimitExceededError,
        InvalidArgumentError
    }

    public PBNetworkCustomError() {
        this.mErrorType = ErrorType.NetworkError;
        this.statusCode = -1;
        this.isRequestSent = false;
        this.isAkamaiError = false;
        this.isRecoverable = false;
        this.networkResponse = null;
    }

    public String getAlertMessage() {
        return this.mAlertMessage;
    }

    public String getAlertTitle() {
        return this.mAlertTitle;
    }

    public ErrorType getErrorType() {
        return this.mErrorType;
    }

    public String getFullUrl() {
        return this.mUrl;
    }

    public PBNetworkResponse getNetworkResponse() {
        return this.networkResponse;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public String getUniqueReference() {
        return this.uniqueReference;
    }

    public String getUrl() {
        try {
            Uri uri = Uri.parse(this.mUrl.toString());
            return uri.getHost() + uri.getPath();
        } catch (Exception unused) {
            return this.mUrl;
        }
    }

    public boolean isAkamaiError() {
        return this.isAkamaiError;
    }

    public boolean isRecoverable() {
        return this.isRecoverable;
    }

    public boolean isRequestSent() {
        return this.isRequestSent;
    }

    public void setAkamaiError(boolean z10) {
        this.isAkamaiError = z10;
    }

    public void setAlertMessage(String str) {
        this.mAlertMessage = str;
    }

    public void setErrorType(ErrorType errorType) {
        this.mErrorType = errorType;
    }

    public void setNetworkResponse(PBNetworkResponse pBNetworkResponse) {
        this.networkResponse = pBNetworkResponse;
        if (pBNetworkResponse != null) {
            this.statusCode = pBNetworkResponse.statusCode;
        }
    }

    public void setRecoverable(boolean z10) {
        this.isRecoverable = z10;
    }

    public void setRequestSent(boolean z10) {
        this.isRequestSent = z10;
    }

    public void setStatusCode(int i10) {
        this.statusCode = i10;
    }

    public void setUniqueReference(String str) {
        this.uniqueReference = str;
    }

    public void setUrl(String str) {
        this.mUrl = str;
    }

    public void setmAlertTitle(String str) {
        this.mAlertTitle = str;
    }

    public PBNetworkCustomError(PBNetworkResponse pBNetworkResponse) {
        this.mErrorType = ErrorType.NetworkError;
        this.statusCode = -1;
        this.isRequestSent = false;
        this.isAkamaiError = false;
        this.isRecoverable = false;
        this.networkResponse = pBNetworkResponse;
        if (pBNetworkResponse != null) {
            this.statusCode = pBNetworkResponse.statusCode;
        }
    }

    public PBNetworkCustomError(String str, PBNetworkResponse pBNetworkResponse) {
        super(str);
        this.mErrorType = ErrorType.NetworkError;
        this.statusCode = -1;
        this.isRequestSent = false;
        this.isAkamaiError = false;
        this.isRecoverable = false;
        this.networkResponse = pBNetworkResponse;
        if (pBNetworkResponse != null) {
            this.statusCode = pBNetworkResponse.statusCode;
        }
    }

    public PBNetworkCustomError(String str) {
        super(str);
        this.mErrorType = ErrorType.NetworkError;
        this.statusCode = -1;
        this.isRequestSent = false;
        this.isAkamaiError = false;
        this.isRecoverable = false;
        this.networkResponse = null;
    }

    public PBNetworkCustomError(String str, Throwable th2) {
        super(str, th2);
        this.mErrorType = ErrorType.NetworkError;
        this.statusCode = -1;
        this.isRequestSent = false;
        this.isAkamaiError = false;
        this.isRecoverable = false;
        this.networkResponse = null;
    }

    public PBNetworkCustomError(Throwable th2) {
        super(th2);
        this.mErrorType = ErrorType.NetworkError;
        this.statusCode = -1;
        this.isRequestSent = false;
        this.isAkamaiError = false;
        this.isRecoverable = false;
        this.networkResponse = null;
    }

    public PBNetworkCustomError(Throwable th2, String str) {
        super(th2);
        this.mErrorType = ErrorType.NetworkError;
        this.statusCode = -1;
        this.isRequestSent = false;
        this.isAkamaiError = false;
        this.isRecoverable = false;
        this.networkResponse = null;
    }

    public PBNetworkCustomError(PBNetworkResponse pBNetworkResponse, String str) {
        super(str);
        this.mErrorType = ErrorType.NetworkError;
        this.statusCode = -1;
        this.isRequestSent = false;
        this.isAkamaiError = false;
        this.isRecoverable = false;
        this.networkResponse = pBNetworkResponse;
        if (pBNetworkResponse != null) {
            this.statusCode = pBNetworkResponse.statusCode;
        }
    }

    public PBNetworkCustomError(ErrorType errorType, String str, boolean z10) {
        super(str);
        ErrorType errorType2 = ErrorType.AuthFailureError;
        this.statusCode = -1;
        this.isRequestSent = false;
        this.isAkamaiError = false;
        this.mErrorType = errorType;
        this.isRecoverable = z10;
    }
}
