package com.paytmbank.networkmodule.model;

import android.text.TextUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class PBNetworkSSLPin {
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
        return (!this.isEnabled || TextUtils.isEmpty(this.domain) || TextUtils.isEmpty(this.value)) ? false : true;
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
