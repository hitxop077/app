package org.npci.upi.security.pinactivitycomponent;

import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class o0Oo0oo implements Serializable {
    private String code;
    private String encryptedBase64String;
    private String hmac;

    /* JADX INFO: renamed from: ki, reason: collision with root package name */
    private String f4144ki;
    private String pid;
    private String skey;
    private String type;

    public o0Oo0oo(String str, String str2, String str3) {
        this.f4144ki = str;
        this.code = str2;
        this.encryptedBase64String = str3;
    }

    public String getCode() {
        return this.code;
    }

    public String getEncryptedBase64String() {
        return this.encryptedBase64String;
    }

    public String getHmac() {
        return this.hmac;
    }

    public String getKi() {
        return this.f4144ki;
    }

    public String getPid() {
        return this.pid;
    }

    public String getSkey() {
        return this.skey;
    }

    public String getType() {
        return this.type;
    }

    public void setCode(String str) {
        this.code = str;
    }

    public void setEncryptedBase64String(String str) {
        this.encryptedBase64String = str;
    }

    public void setHmac(String str) {
        this.hmac = str;
    }

    public void setKi(String str) {
        this.f4144ki = str;
    }

    public void setPid(String str) {
        this.pid = str;
    }

    public void setSkey(String str) {
        this.skey = str;
    }

    public void setType(String str) {
        this.type = str;
    }
}
