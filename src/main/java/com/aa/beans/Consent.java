package com.aa.beans;

import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class Consent implements Serializable {
    private String digitalSignature;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f726id;

    public String getDigitalSignature() {
        return this.digitalSignature;
    }

    public String getId() {
        return this.f726id;
    }

    public void setDigitalSignature(String str) {
        this.digitalSignature = str;
    }

    public void setId(String str) {
        this.f726id = str;
    }
}
