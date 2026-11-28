package p021ai.protectt.app.security.api.shouldnotobfuscated.dto;

import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\t\"\u0004\b\f\u0010\rR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\r¨\u0006\u0010"}, d2 = {"Lai/protectt/app/security/api/shouldnotobfuscated/dto/PlayIntegrityResponse;", "", "status", "", "statusDesc", "safetyNetResp", "playIntegrityRawResponse", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getPlayIntegrityRawResponse", "()Ljava/lang/String;", "getSafetyNetResp", "getStatus", "setStatus", "(Ljava/lang/String;)V", "getStatusDesc", "setStatusDesc", "app-security_hardenedRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class PlayIntegrityResponse {

    @SerializedName("playIntegrityRawResponse")
    private final String playIntegrityRawResponse;

    @SerializedName("safetyNetResponse")
    private final String safetyNetResp;

    @SerializedName("status")
    private String status;

    @SerializedName("statusDesc")
    private String statusDesc;

    public PlayIntegrityResponse() {
        this(null, null, null, null, 15, null);
    }

    public final String getPlayIntegrityRawResponse() {
        return this.playIntegrityRawResponse;
    }

    public final String getSafetyNetResp() {
        return this.safetyNetResp;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getStatusDesc() {
        return this.statusDesc;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public final void setStatusDesc(String str) {
        this.statusDesc = str;
    }

    public PlayIntegrityResponse(String str, String str2, String str3, String str4) {
        this.status = str;
        this.statusDesc = str2;
        this.safetyNetResp = str3;
        this.playIntegrityRawResponse = str4;
    }

    public /* synthetic */ PlayIntegrityResponse(String str, String str2, String str3, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : str4);
    }
}
