package com.paytm.network.model;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class CJRSSLPin {
    private String domain;
    private boolean isEnabled = false;
    private String value;

    public String getDomain() {
        return this.domain;
    }

    public String getValue() {
        return this.value;
    }

    public boolean isEnabled() {
        return this.isEnabled;
    }

    public boolean isValid() {
        String str;
        String str2;
        return (!this.isEnabled || (str = this.domain) == null || str.isEmpty() || (str2 = this.value) == null || str2.isEmpty()) ? false : true;
    }

    public void setDomain(String str) {
        this.domain = str;
    }

    public void setEnabled(boolean z10) {
        this.isEnabled = z10;
    }

    public void setValue(String str) {
        this.value = str;
    }
}
