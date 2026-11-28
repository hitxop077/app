package com.paytm.contactsSdk.models.responses;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/paytm/contactsSdk/models/responses/HealthResponse;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "statusInfo", "Lcom/paytm/contactsSdk/models/responses/StatusInfo;", "response", "Lcom/paytm/contactsSdk/models/responses/Response;", "(Lcom/paytm/contactsSdk/models/responses/StatusInfo;Lcom/paytm/contactsSdk/models/responses/Response;)V", "getResponse", "()Lcom/paytm/contactsSdk/models/responses/Response;", "getStatusInfo", "()Lcom/paytm/contactsSdk/models/responses/StatusInfo;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class HealthResponse extends IJRPaytmDataModel {

    @SerializedName("response")
    private final Response response;

    @SerializedName("statusInfo")
    private final StatusInfo statusInfo;

    public HealthResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ HealthResponse copy$default(HealthResponse healthResponse, StatusInfo statusInfo, Response response, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            statusInfo = healthResponse.statusInfo;
        }
        if ((i10 & 2) != 0) {
            response = healthResponse.response;
        }
        return healthResponse.copy(statusInfo, response);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final StatusInfo getStatusInfo() {
        return this.statusInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Response getResponse() {
        return this.response;
    }

    public final HealthResponse copy(StatusInfo statusInfo, Response response) {
        return new HealthResponse(statusInfo, response);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HealthResponse)) {
            return false;
        }
        HealthResponse healthResponse = (HealthResponse) other;
        return Intrinsics.areEqual(this.statusInfo, healthResponse.statusInfo) && Intrinsics.areEqual(this.response, healthResponse.response);
    }

    public final Response getResponse() {
        return this.response;
    }

    public final StatusInfo getStatusInfo() {
        return this.statusInfo;
    }

    public int hashCode() {
        StatusInfo statusInfo = this.statusInfo;
        int iHashCode = (statusInfo == null ? 0 : statusInfo.hashCode()) * 31;
        Response response = this.response;
        return iHashCode + (response != null ? response.hashCode() : 0);
    }

    public String toString() {
        return "HealthResponse(statusInfo=" + this.statusInfo + ", response=" + this.response + ")";
    }

    public /* synthetic */ HealthResponse(StatusInfo statusInfo, Response response, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : statusInfo, (i10 & 2) != 0 ? null : response);
    }

    public HealthResponse(StatusInfo statusInfo, Response response) {
        this.statusInfo = statusInfo;
        this.response = response;
    }
}
