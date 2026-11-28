package com.aa.crypto.dto;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class CipherParameter {
    String base64Data;
    String base64RemoteNonce;
    String base64YourNonce;
    String ourPrivateKey;
    KeyMaterial remoteKeyMaterial;

    public CipherParameter() {
    }

    public String getBase64Data() {
        return this.base64Data;
    }

    public String getBase64RemoteNonce() {
        return this.base64RemoteNonce;
    }

    public String getBase64YourNonce() {
        return this.base64YourNonce;
    }

    public String getOurPrivateKey() {
        return this.ourPrivateKey;
    }

    public KeyMaterial getRemoteKeyMaterial() {
        return this.remoteKeyMaterial;
    }

    public void setBase64Data(String str) {
        this.base64Data = str;
    }

    public void setBase64RemoteNonce(String str) {
        this.base64RemoteNonce = str;
    }

    public void setBase64YourNonce(String str) {
        this.base64YourNonce = str;
    }

    public void setOurPrivateKey(String str) {
        this.ourPrivateKey = str;
    }

    public void setRemoteKeyMaterial(KeyMaterial keyMaterial) {
        this.remoteKeyMaterial = keyMaterial;
    }

    public CipherParameter(KeyMaterial keyMaterial, String str, String str2, String str3, String str4) {
        this.remoteKeyMaterial = keyMaterial;
        this.ourPrivateKey = str;
        this.base64YourNonce = str2;
        this.base64RemoteNonce = str3;
        this.base64Data = str4;
    }
}
