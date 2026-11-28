package p021ai.protectt.app.security.api.shouldnotobfuscated.dto;

import com.google.gson.annotations.SerializedName;
import com.paytm.android.pd.common.activities.Gje.fhlIYZ;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R \u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR \u0010\f\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001e\u0010\u0012\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR \u0010\u0015\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR \u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR\u001e\u0010\u001b\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\b¨\u0006\u001e"}, d2 = {"Lai/protectt/app/security/api/shouldnotobfuscated/dto/HandShakeResponse;", "", "()V", "encryptedResponse", "", "getEncryptedResponse", "()Ljava/lang/String;", "setEncryptedResponse", "(Ljava/lang/String;)V", "message", "getMessage", "setMessage", "sslDtls", "Lai/protectt/app/security/api/shouldnotobfuscated/dto/SslDetails;", "getSslDtls", "()Lai/protectt/app/security/api/shouldnotobfuscated/dto/SslDetails;", "setSslDtls", "(Lai/protectt/app/security/api/shouldnotobfuscated/dto/SslDetails;)V", "sslPublicKey", "getSslPublicKey", "setSslPublicKey", "status", "getStatus", "setStatus", "statusDescription", "getStatusDescription", "setStatusDescription", "trust", "getTrust", "setTrust", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class HandShakeResponse {

    @SerializedName("encryptedResponse")
    private String encryptedResponse;
    private String message;

    @SerializedName("sslDtls")
    private SslDetails sslDtls;

    @SerializedName("status")
    private String status;

    @SerializedName("statusDesc")
    private String statusDescription;

    @SerializedName("sslPublicKey")
    private String sslPublicKey = "";

    @SerializedName("trust")
    private String trust = "";

    public final String getEncryptedResponse() {
        return this.encryptedResponse;
    }

    public final String getMessage() {
        return this.message;
    }

    public final SslDetails getSslDtls() {
        return this.sslDtls;
    }

    public final String getSslPublicKey() {
        return this.sslPublicKey;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getStatusDescription() {
        return this.statusDescription;
    }

    public final String getTrust() {
        return this.trust;
    }

    public final void setEncryptedResponse(String str) {
        this.encryptedResponse = str;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public final void setSslDtls(SslDetails sslDetails) {
        this.sslDtls = sslDetails;
    }

    public final void setSslPublicKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sslPublicKey = str;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public final void setStatusDescription(String str) {
        this.statusDescription = str;
    }

    public final void setTrust(String str) {
        Intrinsics.checkNotNullParameter(str, fhlIYZ.ijpmnlNOVmd);
        this.trust = str;
    }
}
