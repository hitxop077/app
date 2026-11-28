package com.aa.crypto.dto;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class SecretKeySpec {
    String ourPrivateKey;
    String remotePublicKey;

    public SecretKeySpec() {
    }

    public String getOurPrivateKey() {
        return this.ourPrivateKey;
    }

    public String getRemotePublicKey() {
        return this.remotePublicKey;
    }

    public void setOurPrivateKey(String str) {
        this.ourPrivateKey = str;
    }

    public void setRemotePublicKey(String str) {
        this.remotePublicKey = str;
    }

    public SecretKeySpec(String str, String str2) {
        this.remotePublicKey = str;
        this.ourPrivateKey = str2;
    }
}
