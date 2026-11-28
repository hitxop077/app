package com.google.android.gms.common.api;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class ApiException extends Exception {

    @Deprecated
    protected final Status mStatus;

    public ApiException(Status status) {
        int iYxejkub = status.yxejkub();
        String strEgsKh = status.egsKh() != null ? status.egsKh() : "";
        StringBuilder sb2 = new StringBuilder(String.valueOf(iYxejkub).length() + 2 + String.valueOf(strEgsKh).length());
        sb2.append(iYxejkub);
        sb2.append(": ");
        sb2.append(strEgsKh);
        super(sb2.toString());
        this.mStatus = status;
    }

    public Status getStatus() {
        return this.mStatus;
    }

    public int getStatusCode() {
        return this.mStatus.yxejkub();
    }

    @Deprecated
    public String getStatusMessage() {
        return this.mStatus.egsKh();
    }
}
