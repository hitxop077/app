package p553s3;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: s3.XbU7b, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\fJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0011\u0010\fJL\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001d\u001a\u0004\b\u001e\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001f\u0010\fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001d\u001a\u0004\b \u0010\fR$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010!\u001a\u0004\b\"\u0010\u0010\"\u0004\b#\u0010$R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b%\u0010\f¨\u0006&"}, d2 = {"Ls3/XbU7b;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "status", "respCode", "respMessage", "Ls3/N1vNRFSd;", "respDetails", "requestId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ls3/N1vNRFSd;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Ls3/N1vNRFSd;", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ls3/N1vNRFSd;Ljava/lang/String;)Ls3/XbU7b;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getStatus", "getRespCode", "getRespMessage", "Ls3/N1vNRFSd;", "getRespDetails", "setRespDetails", "(Ls3/N1vNRFSd;)V", "getRequestId", "paytm-discovery_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ValidateVpaResponse extends IJRPaytmDataModel {
    public static final int $stable = 8;

    @SerializedName("requestId")
    private final String requestId;

    @SerializedName("respCode")
    private final String respCode;

    @SerializedName("respDetails")
    private ValidateVpaRespDetails respDetails;

    @SerializedName("respMessage")
    private final String respMessage;

    @SerializedName("status")
    private final String status;

    public ValidateVpaResponse() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ ValidateVpaResponse copy$default(ValidateVpaResponse validateVpaResponse, String str, String str2, String str3, ValidateVpaRespDetails validateVpaRespDetails, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = validateVpaResponse.status;
        }
        if ((i10 & 2) != 0) {
            str2 = validateVpaResponse.respCode;
        }
        if ((i10 & 4) != 0) {
            str3 = validateVpaResponse.respMessage;
        }
        if ((i10 & 8) != 0) {
            validateVpaRespDetails = validateVpaResponse.respDetails;
        }
        if ((i10 & 16) != 0) {
            str4 = validateVpaResponse.requestId;
        }
        String str5 = str4;
        String str6 = str3;
        return validateVpaResponse.copy(str, str2, str6, validateVpaRespDetails, str5);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRespCode() {
        return this.respCode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getRespMessage() {
        return this.respMessage;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final ValidateVpaRespDetails getRespDetails() {
        return this.respDetails;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    public final ValidateVpaResponse copy(String status, String respCode, String respMessage, ValidateVpaRespDetails respDetails, String requestId) {
        return new ValidateVpaResponse(status, respCode, respMessage, respDetails, requestId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ValidateVpaResponse)) {
            return false;
        }
        ValidateVpaResponse validateVpaResponse = (ValidateVpaResponse) other;
        return Intrinsics.areEqual(this.status, validateVpaResponse.status) && Intrinsics.areEqual(this.respCode, validateVpaResponse.respCode) && Intrinsics.areEqual(this.respMessage, validateVpaResponse.respMessage) && Intrinsics.areEqual(this.respDetails, validateVpaResponse.respDetails) && Intrinsics.areEqual(this.requestId, validateVpaResponse.requestId);
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final String getRespCode() {
        return this.respCode;
    }

    public final ValidateVpaRespDetails getRespDetails() {
        return this.respDetails;
    }

    public final String getRespMessage() {
        return this.respMessage;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        String str = this.status;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.respCode;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.respMessage;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ValidateVpaRespDetails validateVpaRespDetails = this.respDetails;
        int iHashCode4 = (iHashCode3 + (validateVpaRespDetails == null ? 0 : validateVpaRespDetails.hashCode())) * 31;
        String str4 = this.requestId;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final void setRespDetails(ValidateVpaRespDetails validateVpaRespDetails) {
        this.respDetails = validateVpaRespDetails;
    }

    public String toString() {
        return "ValidateVpaResponse(status=" + this.status + ", respCode=" + this.respCode + ", respMessage=" + this.respMessage + ", respDetails=" + this.respDetails + ", requestId=" + this.requestId + ")";
    }

    public /* synthetic */ ValidateVpaResponse(String str, String str2, String str3, ValidateVpaRespDetails validateVpaRespDetails, String str4, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : validateVpaRespDetails, (i10 & 16) != 0 ? null : str4);
    }

    public ValidateVpaResponse(String str, String str2, String str3, ValidateVpaRespDetails validateVpaRespDetails, String str4) {
        this.status = str;
        this.respCode = str2;
        this.respMessage = str3;
        this.respDetails = validateVpaRespDetails;
        this.requestId = str4;
    }
}
