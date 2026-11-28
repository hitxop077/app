package com.paytm.network.model;

import android.net.Uri;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class NetworkCustomError extends Exception {
    private int errorCode;
    private boolean isAkamaiError;
    private boolean isRecoverable;
    private boolean isRequestSent;
    private String mAlertMessage;
    private String mAlertTitle;
    public ErrorType mErrorType;
    private String mUrl;
    public NetworkResponse networkResponse;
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

    public NetworkCustomError() {
        this.mErrorType = ErrorType.NetworkError;
        this.statusCode = -1;
        this.errorCode = -10000;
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

    public int getErrorCode() {
        return this.errorCode;
    }

    public ErrorType getErrorType() {
        return this.mErrorType;
    }

    public String getFullUrl() {
        return this.mUrl;
    }

    public NetworkResponse getNetworkResponse() {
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

    public void setErrorCode(int i10) {
        this.errorCode = i10;
    }

    public void setErrorType(ErrorType errorType) {
        this.mErrorType = errorType;
    }

    public void setNetworkResponse(NetworkResponse networkResponse) {
        this.networkResponse = networkResponse;
        if (networkResponse != null) {
            this.statusCode = networkResponse.statusCode;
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

    public NetworkCustomError(NetworkResponse networkResponse) {
        this.mErrorType = ErrorType.NetworkError;
        this.statusCode = -1;
        this.errorCode = -10000;
        this.isRequestSent = false;
        this.isAkamaiError = false;
        this.isRecoverable = false;
        this.networkResponse = networkResponse;
        if (networkResponse != null) {
            this.statusCode = networkResponse.statusCode;
        }
    }

    public NetworkCustomError(String str, NetworkResponse networkResponse) {
        super(str);
        this.mErrorType = ErrorType.NetworkError;
        this.statusCode = -1;
        this.errorCode = -10000;
        this.isRequestSent = false;
        this.isAkamaiError = false;
        this.isRecoverable = false;
        this.networkResponse = networkResponse;
        if (networkResponse != null) {
            this.statusCode = networkResponse.statusCode;
        }
    }

    public NetworkCustomError(String str) {
        super(str);
        this.mErrorType = ErrorType.NetworkError;
        this.statusCode = -1;
        this.errorCode = -10000;
        this.isRequestSent = false;
        this.isAkamaiError = false;
        this.isRecoverable = false;
        this.networkResponse = null;
    }

    public NetworkCustomError(String str, Throwable th2) {
        super(str, th2);
        this.mErrorType = ErrorType.NetworkError;
        this.statusCode = -1;
        this.errorCode = -10000;
        this.isRequestSent = false;
        this.isAkamaiError = false;
        this.isRecoverable = false;
        this.networkResponse = null;
    }

    public NetworkCustomError(Throwable th2) {
        super(th2);
        this.mErrorType = ErrorType.NetworkError;
        this.statusCode = -1;
        this.errorCode = -10000;
        this.isRequestSent = false;
        this.isAkamaiError = false;
        this.isRecoverable = false;
        this.networkResponse = null;
    }

    public NetworkCustomError(Throwable th2, String str) {
        super(th2);
        this.mErrorType = ErrorType.NetworkError;
        this.statusCode = -1;
        this.errorCode = -10000;
        this.isRequestSent = false;
        this.isAkamaiError = false;
        this.isRecoverable = false;
        this.networkResponse = null;
    }

    public NetworkCustomError(NetworkResponse networkResponse, String str) {
        super(str);
        this.mErrorType = ErrorType.NetworkError;
        this.statusCode = -1;
        this.errorCode = -10000;
        this.isRequestSent = false;
        this.isAkamaiError = false;
        this.isRecoverable = false;
        this.networkResponse = networkResponse;
        if (networkResponse != null) {
            this.statusCode = networkResponse.statusCode;
        }
    }

    public NetworkCustomError(ErrorType errorType, String str, boolean z10) {
        super(str);
        ErrorType errorType2 = ErrorType.AuthFailureError;
        this.statusCode = -1;
        this.errorCode = -10000;
        this.isRequestSent = false;
        this.isAkamaiError = false;
        this.mErrorType = errorType;
        this.isRecoverable = z10;
    }
}
