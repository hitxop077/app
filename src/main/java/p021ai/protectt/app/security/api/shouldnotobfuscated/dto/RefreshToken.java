package p021ai.protectt.app.security.api.shouldnotobfuscated.dto;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0014\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u000f\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR \u0010\u0012\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR \u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001e\u0010\u0018\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\b¨\u0006\u001e"}, d2 = {"Lai/protectt/app/security/api/shouldnotobfuscated/dto/RefreshToken;", "", "()V", "networkAddress", "", "getNetworkAddress", "()Ljava/lang/String;", "setNetworkAddress", "(Ljava/lang/String;)V", "serverCurrentTimestamp", "", "getServerCurrentTimestamp", "()J", "setServerCurrentTimestamp", "(J)V", "sslPublicKey", "getSslPublicKey", "setSslPublicKey", "status", "getStatus", "setStatus", "token", "getToken", "setToken", "trust", "getTrust", "setTrust", "value", "getValue", "setValue", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class RefreshToken {
    private long serverCurrentTimestamp;

    @SerializedName("status")
    private String status;

    @SerializedName("jwtToken")
    private String token;
    private String value;
    private String networkAddress = "";

    @SerializedName("sslPublicKey")
    private String sslPublicKey = "";

    @SerializedName("trust")
    private String trust = "";

    public final String getNetworkAddress() {
        return this.networkAddress;
    }

    public final long getServerCurrentTimestamp() {
        return this.serverCurrentTimestamp;
    }

    public final String getSslPublicKey() {
        return this.sslPublicKey;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getToken() {
        return this.token;
    }

    public final String getTrust() {
        return this.trust;
    }

    public final String getValue() {
        return this.value;
    }

    public final void setNetworkAddress(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.networkAddress = str;
    }

    public final void setServerCurrentTimestamp(long j10) {
        this.serverCurrentTimestamp = j10;
    }

    public final void setSslPublicKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sslPublicKey = str;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public final void setToken(String str) {
        this.token = str;
    }

    public final void setTrust(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.trust = str;
    }

    public final void setValue(String str) {
        this.value = str;
    }
}
