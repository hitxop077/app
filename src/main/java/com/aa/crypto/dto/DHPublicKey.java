package com.aa.crypto.dto;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class DHPublicKey {
    String expiry;
    String keyValue;
    String parameter;

    public DHPublicKey(String str, String str2, String str3) {
        this.expiry = str;
        this.parameter = str2;
        this.keyValue = str3;
    }

    public String getExpiry() {
        return this.expiry;
    }

    public String getKeyValue() {
        return this.keyValue;
    }

    public String getParameter() {
        return this.parameter;
    }

    public void setExpiry(String str) {
        this.expiry = str;
    }

    public void setKeyValue(String str) {
        this.keyValue = str;
    }

    public void setParameter(String str) {
        this.parameter = str;
    }
}
