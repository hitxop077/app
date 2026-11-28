package com.paytm.contactsSdk.models.network;

import com.google.gson.annotations.SerializedName;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/paytm/contactsSdk/models/network/DeleteContactResponse;", "Lcom/paytm/network/model/IJRPaytmDataModel;", "statusInfo", "Lcom/paytm/contactsSdk/models/network/DeleteStatusInfo;", "requestId", "", "(Lcom/paytm/contactsSdk/models/network/DeleteStatusInfo;Ljava/lang/String;)V", "getRequestId", "()Ljava/lang/String;", "getStatusInfo", "()Lcom/paytm/contactsSdk/models/network/DeleteStatusInfo;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "", "toString", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class DeleteContactResponse extends IJRPaytmDataModel {

    @SerializedName("requestId")
    private final String requestId;

    @SerializedName("statusInfo")
    private final DeleteStatusInfo statusInfo;

    public DeleteContactResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ DeleteContactResponse copy$default(DeleteContactResponse deleteContactResponse, DeleteStatusInfo deleteStatusInfo, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            deleteStatusInfo = deleteContactResponse.statusInfo;
        }
        if ((i10 & 2) != 0) {
            str = deleteContactResponse.requestId;
        }
        return deleteContactResponse.copy(deleteStatusInfo, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DeleteStatusInfo getStatusInfo() {
        return this.statusInfo;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRequestId() {
        return this.requestId;
    }

    public final DeleteContactResponse copy(DeleteStatusInfo statusInfo, String requestId) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        return new DeleteContactResponse(statusInfo, requestId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeleteContactResponse)) {
            return false;
        }
        DeleteContactResponse deleteContactResponse = (DeleteContactResponse) other;
        return Intrinsics.areEqual(this.statusInfo, deleteContactResponse.statusInfo) && Intrinsics.areEqual(this.requestId, deleteContactResponse.requestId);
    }

    public final String getRequestId() {
        return this.requestId;
    }

    public final DeleteStatusInfo getStatusInfo() {
        return this.statusInfo;
    }

    public int hashCode() {
        DeleteStatusInfo deleteStatusInfo = this.statusInfo;
        return this.requestId.hashCode() + ((deleteStatusInfo == null ? 0 : deleteStatusInfo.hashCode()) * 31);
    }

    public String toString() {
        return "DeleteContactResponse(statusInfo=" + this.statusInfo + ", requestId=" + this.requestId + ")";
    }

    public /* synthetic */ DeleteContactResponse(DeleteStatusInfo deleteStatusInfo, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : deleteStatusInfo, (i10 & 2) != 0 ? "" : str);
    }

    public DeleteContactResponse(DeleteStatusInfo deleteStatusInfo, String requestId) {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        this.statusInfo = deleteStatusInfo;
        this.requestId = requestId;
    }
}
