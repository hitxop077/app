package p021ai.protectt.app.security.shouldnotobfuscated.dto;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0000\u0018\u00002\u00020\u0001B3\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\u001a\u0010\u0014\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000b\"\u0004\b\u0016\u0010\rR\u001a\u0010\u0017\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000b\"\u0004\b\u0019\u0010\r¨\u0006\u001a"}, d2 = {"Lai/protectt/app/security/shouldnotobfuscated/dto/AttestationResponse;", "", "status", "", "statusDesc", "purpose", "digests", "applicationId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "atteatationStatus", "getAtteatationStatus", "()Ljava/lang/String;", "setAtteatationStatus", "(Ljava/lang/String;)V", "attestationApplicationId", "getAttestationApplicationId", "setAttestationApplicationId", "attestationResInfo", "getAttestationResInfo", "setAttestationResInfo", "authorizationListDigests", "getAuthorizationListDigests", "setAuthorizationListDigests", "authorizationListPurpose", "getAuthorizationListPurpose", "setAuthorizationListPurpose", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AttestationResponse {
    private String atteatationStatus;
    private String attestationApplicationId;
    private String attestationResInfo;
    private String authorizationListDigests;
    private String authorizationListPurpose;

    public AttestationResponse(String str, String str2, String purpose, String digests, String applicationId) {
        Intrinsics.checkNotNullParameter(purpose, "purpose");
        Intrinsics.checkNotNullParameter(digests, "digests");
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        this.atteatationStatus = str;
        this.attestationResInfo = str2;
        this.authorizationListPurpose = purpose;
        this.authorizationListDigests = digests;
        this.attestationApplicationId = applicationId;
    }

    public final String getAtteatationStatus() {
        return this.atteatationStatus;
    }

    public final String getAttestationApplicationId() {
        return this.attestationApplicationId;
    }

    public final String getAttestationResInfo() {
        return this.attestationResInfo;
    }

    public final String getAuthorizationListDigests() {
        return this.authorizationListDigests;
    }

    public final String getAuthorizationListPurpose() {
        return this.authorizationListPurpose;
    }

    public final void setAtteatationStatus(String str) {
        this.atteatationStatus = str;
    }

    public final void setAttestationApplicationId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.attestationApplicationId = str;
    }

    public final void setAttestationResInfo(String str) {
        this.attestationResInfo = str;
    }

    public final void setAuthorizationListDigests(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.authorizationListDigests = str;
    }

    public final void setAuthorizationListPurpose(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.authorizationListPurpose = str;
    }
}
