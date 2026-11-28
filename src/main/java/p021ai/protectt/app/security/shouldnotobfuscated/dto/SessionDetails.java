package p021ai.protectt.app.security.shouldnotobfuscated.dto;

import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0006\"\u0004\b\u000e\u0010\bR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\b¨\u0006\u001b"}, d2 = {"Lai/protectt/app/security/shouldnotobfuscated/dto/SessionDetails;", "", "()V", "apiCallDetails", "", "getApiCallDetails", "()Ljava/lang/String;", "setApiCallDetails", "(Ljava/lang/String;)V", "mobileSessionID", "getMobileSessionID", "setMobileSessionID", "networkSpeed", "getNetworkSpeed", "setNetworkSpeed", "networkType", "getNetworkType", "setNetworkType", "offlineSessionResponse", "getOfflineSessionResponse", "setOfflineSessionResponse", "sessionFlag", "getSessionFlag", "setSessionFlag", "sessionStartTime", "getSessionStartTime", "setSessionStartTime", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SessionDetails {
    private String apiCallDetails;
    private String mobileSessionID;
    private String networkSpeed;
    private String networkType;
    private String offlineSessionResponse;
    private String sessionFlag;
    private String sessionStartTime;

    public final String getApiCallDetails() {
        return this.apiCallDetails;
    }

    public final String getMobileSessionID() {
        return this.mobileSessionID;
    }

    public final String getNetworkSpeed() {
        return this.networkSpeed;
    }

    public final String getNetworkType() {
        return this.networkType;
    }

    public final String getOfflineSessionResponse() {
        return this.offlineSessionResponse;
    }

    public final String getSessionFlag() {
        return this.sessionFlag;
    }

    public final String getSessionStartTime() {
        return this.sessionStartTime;
    }

    public final void setApiCallDetails(String str) {
        this.apiCallDetails = str;
    }

    public final void setMobileSessionID(String str) {
        this.mobileSessionID = str;
    }

    public final void setNetworkSpeed(String str) {
        this.networkSpeed = str;
    }

    public final void setNetworkType(String str) {
        this.networkType = str;
    }

    public final void setOfflineSessionResponse(String str) {
        this.offlineSessionResponse = str;
    }

    public final void setSessionFlag(String str) {
        this.sessionFlag = str;
    }

    public final void setSessionStartTime(String str) {
        this.sessionStartTime = str;
    }
}
