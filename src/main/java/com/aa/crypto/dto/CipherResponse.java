package com.aa.crypto.dto;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class CipherResponse {
    String base64Data;
    ErrorInfo errorInfo;

    public CipherResponse() {
    }

    public String getBase64Data() {
        return this.base64Data;
    }

    public ErrorInfo getErrorInfo() {
        return this.errorInfo;
    }

    public void setBase64Data(String str) {
        this.base64Data = str;
    }

    public void setErrorInfo(ErrorInfo errorInfo) {
        this.errorInfo = errorInfo;
    }

    public CipherResponse(String str, ErrorInfo errorInfo) {
        this.base64Data = str;
        this.errorInfo = errorInfo;
    }
}
