package org.npci.upi.security.pinactivitycomponent;

import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class o000O00 implements Serializable {
    private o0Oo0oo data;
    private String subType;
    private String type;

    public o000O00(String str, String str2, o0Oo0oo o0oo0oo) {
        this.type = str;
        this.subType = str2;
        this.data = o0oo0oo;
    }

    public o0Oo0oo getData() {
        return this.data;
    }

    public String getSubType() {
        return this.subType;
    }

    public String getType() {
        return this.type;
    }

    public void setData(o0Oo0oo o0oo0oo) {
        this.data = o0oo0oo;
    }

    public void setSubType(String str) {
        this.subType = str;
    }

    public void setType(String str) {
        this.type = str;
    }
}
