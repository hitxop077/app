package com.aa.crypto.dto;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class SerializedKeyPair {
    private String privateKey;
    private String publicKey;

    public SerializedKeyPair(String str, String str2) {
        this.privateKey = str.replace("\n", "");
        this.publicKey = str2.replace("\n", "");
    }

    public String getPrivateKey() {
        return this.privateKey;
    }

    public String getPublicKey() {
        return this.publicKey;
    }

    public void setPrivateKey(String str) {
        this.privateKey = str;
    }

    public void setPublicKey(String str) {
        this.publicKey = str;
    }
}
