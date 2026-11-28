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
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lnet/one97/paytm/ups/network/model/consent/MultiPutConsentResponse;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "requestId", "", "response", "Lnet/one97/paytm/ups/network/model/consent/MultiPutResponse;", "statusInfo", "Lnet/one97/paytm/ups/network/model/consent/StatusInfo;", "<init>", "(Ljava/lang/String;Lnet/one97/paytm/ups/network/model/consent/MultiPutResponse;Lnet/one97/paytm/ups/network/model/consent/StatusInfo;)V", "getRequestId", "()Ljava/lang/String;", "getResponse", "()Lnet/one97/paytm/ups/network/model/consent/MultiPutResponse;", "getStatusInfo", "()Lnet/one97/paytm/ups/network/model/consent/StatusInfo;", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "ups-sdk_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class MultiPutConsentResponse extends IJRPaytmDataModel {

    @SerializedName("requestId")
    private final String requestId;

    @SerializedName("response")
    private final MultiPutResponse response;

    @SerializedName("statusInfo")
    private final StatusInfo statusInfo;

    public MultiPutConsentResponse() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ MultiPutConsentResponse copy$default(MultiPutConsentResponse multiPutConsentResponse, String str, MultiPutResponse multiPutResponse, StatusInfo statusInfo, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = multiPutConsentResponse.requestId;
        }
        if ((i10 & 2) != 0) {
            multiPutResponse = multiPutConsentResponse.response;
        }
        if ((i10 & 4) != 0) {
            statusInfo = multiPutConsentResponse.statusInfo;
        }
        return multiPutConsentResponse.copy(str, multiPutResponse, statusInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final MultiPutResponse getResponse() {
        return this.response;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final StatusInfo getStatusInfo() {
        return this.statusInfo;
    }

    public final MultiPutConsentResponse copy(String requestId, MultiPutResponse response, StatusInfo statusInfo) {
        return new MultiPutConsentResponse(requestId, response, statusInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MultiPutConsentResponse)) {
            return false;
        }
        MultiPutConsentResponse multiPutConsentResponse = (MultiPutConsentResponse) other;
        return Intrinsics.areEqual(this.requestId, multiPutConsentResponse.requestId) && Intrinsics.areEqual(this.response, multiPutConsentResponse.response) && Intrinsics.areEqual(this.statusInfo, multiPutConsentResponse.statusInfo);
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final MultiPutResponse getResponse() {
        return this.response;
    }

    public final StatusInfo getStatusInfo() {
        return this.statusInfo;
    }

    public int hashCode() {
        String str = this.requestId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        MultiPutResponse multiPutResponse = this.response;
        int iHashCode2 = (iHashCode + (multiPutResponse == null ? 0 : multiPutResponse.hashCode())) * 31;
        StatusInfo statusInfo = this.statusInfo;
        return iHashCode2 + (statusInfo != null ? statusInfo.hashCode() : 0);
    }

    public String toString() {
        return "MultiPutConsentResponse(requestId=" + this.requestId + ", response=" + this.response + ", statusInfo=" + this.statusInfo + ")";
    }

    public /* synthetic */ MultiPutConsentResponse(String str, MultiPutResponse multiPutResponse, StatusInfo statusInfo, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : multiPutResponse, (i10 & 4) != 0 ? null : statusInfo);
    }

    public MultiPutConsentResponse(String str, MultiPutResponse multiPutResponse, StatusInfo statusInfo) {
        this.requestId = str;
        this.response = multiPutResponse;
        this.statusInfo = statusInfo;
    }
}
