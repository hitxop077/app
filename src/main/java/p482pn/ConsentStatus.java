package p482pn;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: renamed from: pn.N1vNRFSd, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ4\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b\"\u0004\b\u001d\u0010\u001eR$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b \u0010\r\"\u0004\b!\u0010\"R$\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010#\u001a\u0004\b$\u0010\u000f\"\u0004\b%\u0010&¨\u0006'"}, d2 = {"Lpn/N1vNRFSd;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "", "requestId", "Lpn/W7Cnq5;", "response", "Lpn/Jg4Z0Io9;", "statusInfo", "<init>", "(Ljava/lang/String;Lpn/W7Cnq5;Lpn/Jg4Z0Io9;)V", "component1", "()Ljava/lang/String;", "component2", "()Lpn/W7Cnq5;", "component3", "()Lpn/Jg4Z0Io9;", "copy", "(Ljava/lang/String;Lpn/W7Cnq5;Lpn/Jg4Z0Io9;)Lpn/N1vNRFSd;", "toString", "", "hashCode", "()I", "", StateTabSnapshotBuilder.GROUP_OTHER, "", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getRequestId", "setRequestId", "(Ljava/lang/String;)V", "Lpn/W7Cnq5;", "getResponse", "setResponse", "(Lpn/W7Cnq5;)V", "Lpn/Jg4Z0Io9;", "getStatusInfo", "setStatusInfo", "(Lpn/Jg4Z0Io9;)V", "smssdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class ConsentStatus extends IJRPaytmDataModel {

    @SerializedName("requestId")
    private String requestId;

    @SerializedName("response")
    private ConsentStatusResponse response;

    @SerializedName("statusInfo")
    private StatusInfo statusInfo;

    public ConsentStatus() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ ConsentStatus copy$default(ConsentStatus consentStatus, String str, ConsentStatusResponse consentStatusResponse, StatusInfo statusInfo, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = consentStatus.requestId;
        }
        if ((i10 & 2) != 0) {
            consentStatusResponse = consentStatus.response;
        }
        if ((i10 & 4) != 0) {
            statusInfo = consentStatus.statusInfo;
        }
        return consentStatus.copy(str, consentStatusResponse, statusInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ConsentStatusResponse getResponse() {
        return this.response;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final StatusInfo getStatusInfo() {
        return this.statusInfo;
    }

    public final ConsentStatus copy(String requestId, ConsentStatusResponse response, StatusInfo statusInfo) {
        return new ConsentStatus(requestId, response, statusInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConsentStatus)) {
            return false;
        }
        ConsentStatus consentStatus = (ConsentStatus) other;
        return Intrinsics.areEqual(this.requestId, consentStatus.requestId) && Intrinsics.areEqual(this.response, consentStatus.response) && Intrinsics.areEqual(this.statusInfo, consentStatus.statusInfo);
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final ConsentStatusResponse getResponse() {
        return this.response;
    }

    public final StatusInfo getStatusInfo() {
        return this.statusInfo;
    }

    public int hashCode() {
        String str = this.requestId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ConsentStatusResponse consentStatusResponse = this.response;
        int iHashCode2 = (iHashCode + (consentStatusResponse == null ? 0 : consentStatusResponse.hashCode())) * 31;
        StatusInfo statusInfo = this.statusInfo;
        return iHashCode2 + (statusInfo != null ? statusInfo.hashCode() : 0);
    }

    public final void setRequestId(String str) {
        this.requestId = str;
    }

    public final void setResponse(ConsentStatusResponse consentStatusResponse) {
        this.response = consentStatusResponse;
    }

    public final void setStatusInfo(StatusInfo statusInfo) {
        this.statusInfo = statusInfo;
    }

    public String toString() {
        return "ConsentStatus(requestId=" + this.requestId + ", response=" + this.response + ", statusInfo=" + this.statusInfo + ")";
    }

    public /* synthetic */ ConsentStatus(String str, ConsentStatusResponse consentStatusResponse, StatusInfo statusInfo, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : consentStatusResponse, (i10 & 4) != 0 ? null : statusInfo);
    }

    public ConsentStatus(String str, ConsentStatusResponse consentStatusResponse, StatusInfo statusInfo) {
        this.requestId = str;
        this.response = consentStatusResponse;
        this.statusInfo = statusInfo;
    }
}
