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
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/paytm/contactsSdk/models/responses/ContactNetworkResponse;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "requestId", "", "statusInfo", "Lcom/paytm/contactsSdk/models/responses/StatusInfo;", "(Ljava/lang/String;Lcom/paytm/contactsSdk/models/responses/StatusInfo;)V", "getRequestId", "()Ljava/lang/String;", "setRequestId", "(Ljava/lang/String;)V", "getStatusInfo", "()Lcom/paytm/contactsSdk/models/responses/StatusInfo;", "setStatusInfo", "(Lcom/paytm/contactsSdk/models/responses/StatusInfo;)V", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class ContactNetworkResponse extends IJRPaytmDataModel {

    @SerializedName("requestId")
    private String requestId;

    @SerializedName("statusInfo")
    private StatusInfo statusInfo;

    public ContactNetworkResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ ContactNetworkResponse copy$default(ContactNetworkResponse contactNetworkResponse, String str, StatusInfo statusInfo, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = contactNetworkResponse.requestId;
        }
        if ((i10 & 2) != 0) {
            statusInfo = contactNetworkResponse.statusInfo;
        }
        return contactNetworkResponse.copy(str, statusInfo);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final StatusInfo getStatusInfo() {
        return this.statusInfo;
    }

    public final ContactNetworkResponse copy(String requestId, StatusInfo statusInfo) {
        return new ContactNetworkResponse(requestId, statusInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContactNetworkResponse)) {
            return false;
        }
        ContactNetworkResponse contactNetworkResponse = (ContactNetworkResponse) other;
        return Intrinsics.areEqual(this.requestId, contactNetworkResponse.requestId) && Intrinsics.areEqual(this.statusInfo, contactNetworkResponse.statusInfo);
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final StatusInfo getStatusInfo() {
        return this.statusInfo;
    }

    public int hashCode() {
        String str = this.requestId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        StatusInfo statusInfo = this.statusInfo;
        return iHashCode + (statusInfo != null ? statusInfo.hashCode() : 0);
    }

    public final void setRequestId(String str) {
        this.requestId = str;
    }

    public final void setStatusInfo(StatusInfo statusInfo) {
        this.statusInfo = statusInfo;
    }

    public String toString() {
        return "ContactNetworkResponse(requestId=" + this.requestId + ", statusInfo=" + this.statusInfo + ")";
    }

    public /* synthetic */ ContactNetworkResponse(String str, StatusInfo statusInfo, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : statusInfo);
    }

    public ContactNetworkResponse(String str, StatusInfo statusInfo) {
        this.requestId = str;
        this.statusInfo = statusInfo;
    }
}
