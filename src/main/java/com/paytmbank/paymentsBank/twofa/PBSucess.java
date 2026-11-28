package com.paytmbank.paymentsBank.twofa;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B'\b\u0012\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000ej\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u0013"}, d2 = {"Lcom/paytmbank/paymentsBank/twofa/PBSucess;", "", "token", "", "logIdToken", "logIdTokenExpires", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "VALIDATE_PASSCODE_SUCCESS", "SET_PASSCODE_SUCCESS", "DEVICE_BINDING_SUCCESS", "getToken", "()Ljava/lang/String;", "setToken", "(Ljava/lang/String;)V", "getLogIdToken", "setLogIdToken", "getLogIdTokenExpires", "setLogIdTokenExpires", "paymentsbank_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public enum PBSucess {
    VALIDATE_PASSCODE_SUCCESS(null, null, null),
    SET_PASSCODE_SUCCESS("", "", ""),
    DEVICE_BINDING_SUCCESS("", "", "");

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());
    private String logIdToken;
    private String logIdTokenExpires;
    private String token;

    PBSucess(String str, String str2, String str3) {
        this.token = str;
        this.logIdToken = str2;
        this.logIdTokenExpires = str3;
    }

    public static EnumEntries<PBSucess> getEntries() {
        return $ENTRIES;
    }

    public final String getLogIdToken() {
        return this.logIdToken;
    }

    public final String getLogIdTokenExpires() {
        return this.logIdTokenExpires;
    }

    public final String getToken() {
        return this.token;
    }

    public final void setLogIdToken(String str) {
        this.logIdToken = str;
    }

    public final void setLogIdTokenExpires(String str) {
        this.logIdTokenExpires = str;
    }

    public final void setToken(String str) {
        this.token = str;
    }
}
