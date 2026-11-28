package com.aa.crypto.dto;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class SerializedKeyMaterial {
    ErrorInfo errorInfo;
    KeyMaterial keyMaterials;
    private String privateKey;

    public SerializedKeyMaterial(String str, KeyMaterial keyMaterial) {
        this.privateKey = str;
        this.keyMaterials = keyMaterial;
    }

    public ErrorInfo getErrorInfo() {
        return this.errorInfo;
    }

    public KeyMaterial getKeyMaterials() {
        return this.keyMaterials;
    }

    public String getPrivateKey() {
        return this.privateKey;
    }

    public void setErrorInfo(ErrorInfo errorInfo) {
        this.errorInfo = errorInfo;
    }

    public void setKeyMaterials(KeyMaterial keyMaterial) {
        this.keyMaterials = keyMaterial;
    }

    public void setPrivateKey(String str) {
        this.privateKey = str;
    }

    public SerializedKeyMaterial(String str, KeyMaterial keyMaterial, ErrorInfo errorInfo) {
        this.privateKey = str;
        this.keyMaterials = keyMaterial;
        this.errorInfo = errorInfo;
    }
}
