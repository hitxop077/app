package com.aa.crypto.dto;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class SerializedSecretKey {
    public ErrorInfo errorInfo;
    private String key;

    public SerializedSecretKey() {
    }

    public ErrorInfo getErrorInfo() {
        return this.errorInfo;
    }

    public String getKey() {
        return this.key;
    }

    public void setErrorInfo(ErrorInfo errorInfo) {
        this.errorInfo = errorInfo;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public SerializedSecretKey(String str, ErrorInfo errorInfo) {
        this.key = str;
        this.errorInfo = errorInfo;
    }
}
