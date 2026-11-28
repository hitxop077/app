package p260ie;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: ie.MY3jR, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\b\u0012\b\b\u0002\u0010\r\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0011J\u0010\u0010\u0016\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0017J\u0010\u0010\u001a\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0017J\u0010\u0010\u001b\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0017Jj\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u0017J\u0010\u0010\u001f\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0014J\u001a\u0010\"\u001a\u00020\u00022\b\u0010!\u001a\u0004\u0018\u00010 HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0011R\u001a\u0010\u0004\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010$\u001a\u0004\b&\u0010\u0011R\u001a\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b(\u0010\u0014R\u001a\u0010\u0007\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b)\u0010\u0011R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\t\u0010*\u001a\u0004\b+\u0010\u0017R\u001a\u0010\n\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010*\u001a\u0004\b,\u0010\u0017R\u001a\u0010\u000b\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u000b\u0010*\u001a\u0004\b-\u0010\u0017R\u001a\u0010\f\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\f\u0010*\u001a\u0004\b.\u0010\u0017R\u001a\u0010\r\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\r\u0010*\u001a\u0004\b/\u0010\u0017¨\u00060"}, d2 = {"Lie/MY3jR;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "agentKycStatus", "agentTncStatus", "", "errorCode", "leadExist", "", "leadStatus", "accountNumber", "leadId", "caId", "message", "<init>", "(ZZIZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Z", "component2", "component3", "()I", "component4", "component5", "()Ljava/lang/String;", "component6", "component7", "component8", "component9", "copy", "(ZZIZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lie/MY3jR;", "toString", "hashCode", "", StateTabSnapshotBuilder.GROUP_OTHER, SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Z", "getAgentKycStatus", "getAgentTncStatus", "I", "getErrorCode", "getLeadExist", "Ljava/lang/String;", "getLeadStatus", "getAccountNumber", "getLeadId", "getCaId", "getMessage", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class HomeICAStatusResponse extends IJRPaytmDataModel {
    public static final int $stable = 0;

    @SerializedName("accountNumber")
    private final String accountNumber;

    @SerializedName("agentKycStatus")
    private final boolean agentKycStatus;

    @SerializedName("agentTncStatus")
    private final boolean agentTncStatus;

    @SerializedName("caId")
    private final String caId;

    @SerializedName("errorCode")
    private final int errorCode;

    @SerializedName("leadExist")
    private final boolean leadExist;

    @SerializedName("leadId")
    private final String leadId;

    @SerializedName("leadStatus")
    private final String leadStatus;

    @SerializedName("message")
    private final String message;

    public HomeICAStatusResponse() {
        this(false, false, 0, false, null, null, null, null, null, 511, null);
    }

    public static /* synthetic */ HomeICAStatusResponse copy$default(HomeICAStatusResponse homeICAStatusResponse, boolean z10, boolean z11, int i10, boolean z12, String str, String str2, String str3, String str4, String str5, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = homeICAStatusResponse.agentKycStatus;
        }
        if ((i11 & 2) != 0) {
            z11 = homeICAStatusResponse.agentTncStatus;
        }
        if ((i11 & 4) != 0) {
            i10 = homeICAStatusResponse.errorCode;
        }
        if ((i11 & 8) != 0) {
            z12 = homeICAStatusResponse.leadExist;
        }
        if ((i11 & 16) != 0) {
            str = homeICAStatusResponse.leadStatus;
        }
        if ((i11 & 32) != 0) {
            str2 = homeICAStatusResponse.accountNumber;
        }
        if ((i11 & 64) != 0) {
            str3 = homeICAStatusResponse.leadId;
        }
        if ((i11 & 128) != 0) {
            str4 = homeICAStatusResponse.caId;
        }
        if ((i11 & 256) != 0) {
            str5 = homeICAStatusResponse.message;
        }
        String str6 = str4;
        String str7 = str5;
        String str8 = str2;
        String str9 = str3;
        String str10 = str;
        int i12 = i10;
        return homeICAStatusResponse.copy(z10, z11, i12, z12, str10, str8, str9, str6, str7);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getAgentKycStatus() {
        return this.agentKycStatus;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getAgentTncStatus() {
        return this.agentTncStatus;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getErrorCode() {
        return this.errorCode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getLeadExist() {
        return this.leadExist;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getLeadStatus() {
        return this.leadStatus;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAccountNumber() {
        return this.accountNumber;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getLeadId() {
        return this.leadId;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getCaId() {
        return this.caId;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    public final HomeICAStatusResponse copy(boolean agentKycStatus, boolean agentTncStatus, int errorCode, boolean leadExist, String leadStatus, String accountNumber, String leadId, String caId, String message) {
        Intrinsics.checkNotNullParameter(leadStatus, "leadStatus");
        Intrinsics.checkNotNullParameter(accountNumber, "accountNumber");
        Intrinsics.checkNotNullParameter(leadId, "leadId");
        Intrinsics.checkNotNullParameter(caId, "caId");
        Intrinsics.checkNotNullParameter(message, "message");
        return new HomeICAStatusResponse(agentKycStatus, agentTncStatus, errorCode, leadExist, leadStatus, accountNumber, leadId, caId, message);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HomeICAStatusResponse)) {
            return false;
        }
        HomeICAStatusResponse homeICAStatusResponse = (HomeICAStatusResponse) other;
        return this.agentKycStatus == homeICAStatusResponse.agentKycStatus && this.agentTncStatus == homeICAStatusResponse.agentTncStatus && this.errorCode == homeICAStatusResponse.errorCode && this.leadExist == homeICAStatusResponse.leadExist && Intrinsics.areEqual(this.leadStatus, homeICAStatusResponse.leadStatus) && Intrinsics.areEqual(this.accountNumber, homeICAStatusResponse.accountNumber) && Intrinsics.areEqual(this.leadId, homeICAStatusResponse.leadId) && Intrinsics.areEqual(this.caId, homeICAStatusResponse.caId) && Intrinsics.areEqual(this.message, homeICAStatusResponse.message);
    }

    public final String getAccountNumber() {
        return this.accountNumber;
    }

    public final boolean getAgentKycStatus() {
        return this.agentKycStatus;
    }

    public final boolean getAgentTncStatus() {
        return this.agentTncStatus;
    }

    public final String getCaId() {
        return this.caId;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final boolean getLeadExist() {
        return this.leadExist;
    }

    public final String getLeadId() {
        return this.leadId;
    }

    public final String getLeadStatus() {
        return this.leadStatus;
    }

    public final String getMessage() {
        return this.message;
    }

    public int hashCode() {
        return (((((((((((((((Boolean.hashCode(this.agentKycStatus) * 31) + Boolean.hashCode(this.agentTncStatus)) * 31) + Integer.hashCode(this.errorCode)) * 31) + Boolean.hashCode(this.leadExist)) * 31) + this.leadStatus.hashCode()) * 31) + this.accountNumber.hashCode()) * 31) + this.leadId.hashCode()) * 31) + this.caId.hashCode()) * 31) + this.message.hashCode();
    }

    public String toString() {
        return "HomeICAStatusResponse(agentKycStatus=" + this.agentKycStatus + ", agentTncStatus=" + this.agentTncStatus + ", errorCode=" + this.errorCode + ", leadExist=" + this.leadExist + ", leadStatus=" + this.leadStatus + ", accountNumber=" + this.accountNumber + ", leadId=" + this.leadId + ", caId=" + this.caId + ", message=" + this.message + ")";
    }

    public /* synthetic */ HomeICAStatusResponse(boolean z10, boolean z11, int i10, boolean z12, String str, String str2, String str3, String str4, String str5, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z10, (i11 & 2) != 0 ? false : z11, (i11 & 4) != 0 ? 0 : i10, (i11 & 8) != 0 ? false : z12, (i11 & 16) != 0 ? "" : str, (i11 & 32) != 0 ? "" : str2, (i11 & 64) != 0 ? "" : str3, (i11 & 128) != 0 ? "" : str4, (i11 & 256) != 0 ? "" : str5);
    }

    public HomeICAStatusResponse(boolean z10, boolean z11, int i10, boolean z12, String leadStatus, String accountNumber, String leadId, String caId, String message) {
        Intrinsics.checkNotNullParameter(leadStatus, "leadStatus");
        Intrinsics.checkNotNullParameter(accountNumber, "accountNumber");
        Intrinsics.checkNotNullParameter(leadId, "leadId");
        Intrinsics.checkNotNullParameter(caId, "caId");
        Intrinsics.checkNotNullParameter(message, "message");
        this.agentKycStatus = z10;
        this.agentTncStatus = z11;
        this.errorCode = i10;
        this.leadExist = z12;
        this.leadStatus = leadStatus;
        this.accountNumber = accountNumber;
        this.leadId = leadId;
        this.caId = caId;
        this.message = message;
    }
}
