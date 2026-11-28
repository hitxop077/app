package com.aa.crypto.dto;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class KeyMaterial {
    String cryptoAlg;
    String curve;
    DHPublicKey dhPublicKey;
    String params;

    public KeyMaterial() {
    }

    public String getCryptoAlg() {
        return this.cryptoAlg;
    }

    public String getCurve() {
        return this.curve;
    }

    public DHPublicKey getDhPublicKey() {
        return this.dhPublicKey;
    }

    public String getParams() {
        return this.params;
    }

    public void setCryptoAlg(String str) {
        this.cryptoAlg = str;
    }

    public void setCurve(String str) {
        this.curve = str;
    }

    public void setDhPublicKey(DHPublicKey dHPublicKey) {
        this.dhPublicKey = dHPublicKey;
    }

    public void setParams(String str) {
        this.params = str;
    }

    public KeyMaterial(String str, String str2, String str3, DHPublicKey dHPublicKey) {
        this.cryptoAlg = str;
        this.curve = str2;
        this.params = str3;
        this.dhPublicKey = dHPublicKey;
    }
}
