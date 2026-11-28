package net.one97.paytm.ups.network.model.consent;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006!"}, d2 = {"Lnet/one97/paytm/ups/network/model/consent/ConsentUpdateResponse;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "requestId", "", "response", "Lnet/one97/paytm/ups/network/model/consent/Response;", "statusInfo", "Lnet/one97/paytm/ups/network/model/consent/StatusInfo;", "<init>", "(Ljava/lang/String;Lnet/one97/paytm/ups/network/model/consent/Response;Lnet/one97/paytm/ups/network/model/consent/StatusInfo;)V", "getRequestId", "()Ljava/lang/String;", "setRequestId", "(Ljava/lang/String;)V", "getResponse", "()Lnet/one97/paytm/ups/network/model/consent/Response;", "setResponse", "(Lnet/one97/paytm/ups/network/model/consent/Response;)V", "getStatusInfo", "()Lnet/one97/paytm/ups/network/model/consent/StatusInfo;", "setStatusInfo", "(Lnet/one97/paytm/ups/network/model/consent/StatusInfo;)V", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "ups-sdk_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ConsentUpdateResponse extends IJRPaytmDataModel {

    @SerializedName("requestId")
    private String requestId;

    @SerializedName("response")
    private Response response;

    @SerializedName("statusInfo")
    private StatusInfo statusInfo;

    public ConsentUpdateResponse() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ ConsentUpdateResponse copy$default(ConsentUpdateResponse consentUpdateResponse, String str, Response response, StatusInfo statusInfo, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = consentUpdateResponse.requestId;
        }
        if ((i10 & 2) != 0) {
            response = consentUpdateResponse.response;
        }
        if ((i10 & 4) != 0) {
            statusInfo = consentUpdateResponse.statusInfo;
        }
        return consentUpdateResponse.copy(str, response, statusInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Response getResponse() {
        return this.response;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final StatusInfo getStatusInfo() {
        return this.statusInfo;
    }

    public final ConsentUpdateResponse copy(String requestId, Response response, StatusInfo statusInfo) {
        return new ConsentUpdateResponse(requestId, response, statusInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConsentUpdateResponse)) {
            return false;
        }
        ConsentUpdateResponse consentUpdateResponse = (ConsentUpdateResponse) other;
        return Intrinsics.areEqual(this.requestId, consentUpdateResponse.requestId) && Intrinsics.areEqual(this.response, consentUpdateResponse.response) && Intrinsics.areEqual(this.statusInfo, consentUpdateResponse.statusInfo);
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final Response getResponse() {
        return this.response;
    }

    public final StatusInfo getStatusInfo() {
        return this.statusInfo;
    }

    public int hashCode() {
        String str = this.requestId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Response response = this.response;
        int iHashCode2 = (iHashCode + (response == null ? 0 : response.hashCode())) * 31;
        StatusInfo statusInfo = this.statusInfo;
        return iHashCode2 + (statusInfo != null ? statusInfo.hashCode() : 0);
    }

    public final void setRequestId(String str) {
        this.requestId = str;
    }

    public final void setResponse(Response response) {
        this.response = response;
    }

    public final void setStatusInfo(StatusInfo statusInfo) {
        this.statusInfo = statusInfo;
    }

    public String toString() {
        return "ConsentUpdateResponse(requestId=" + this.requestId + ", response=" + this.response + ", statusInfo=" + this.statusInfo + ")";
    }

    public /* synthetic */ ConsentUpdateResponse(String str, Response response, StatusInfo statusInfo, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : response, (i10 & 4) != 0 ? null : statusInfo);
    }

    public ConsentUpdateResponse(String str, Response response, StatusInfo statusInfo) {
        this.requestId = str;
        this.response = response;
        this.statusInfo = statusInfo;
    }
}
