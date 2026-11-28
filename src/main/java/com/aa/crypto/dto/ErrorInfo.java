package com.aa.crypto.dto;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class ErrorInfo {
    private String errorCode;
    private ErrorInfo errorInfo;
    private String errorMessage;

    public ErrorInfo() {
    }

    public String getErrorCode() {
        return this.errorCode;
    }

    public ErrorInfo getErrorInfo() {
        return this.errorInfo;
    }

    public String getErrorMessage() {
        return this.errorMessage;
    }

    public void setErrorCode(String str) {
        this.errorCode = str;
    }

    public void setErrorInfo(ErrorInfo errorInfo) {
        this.errorInfo = errorInfo;
    }

    public void setErrorMessage(String str) {
        this.errorMessage = str;
    }

    public ErrorInfo(String str, String str2, ErrorInfo errorInfo) {
        this.errorCode = str;
        this.errorMessage = str2;
        this.errorInfo = errorInfo;
    }
}
