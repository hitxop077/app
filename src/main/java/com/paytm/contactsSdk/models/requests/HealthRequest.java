package com.paytm.contactsSdk.models.requests;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/paytm/contactsSdk/models/requests/HealthRequest;", "", "deviceId", "", "contactDetail", "Lcom/paytm/contactsSdk/models/requests/HealthContactDetailReq;", "(Ljava/lang/String;Lcom/paytm/contactsSdk/models/requests/HealthContactDetailReq;)V", "getContactDetail", "()Lcom/paytm/contactsSdk/models/requests/HealthContactDetailReq;", "getDeviceId", "()Ljava/lang/String;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class HealthRequest {
    private final HealthContactDetailReq contactDetail;
    private final String deviceId;

    public HealthRequest(String deviceId, HealthContactDetailReq contactDetail) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(contactDetail, "contactDetail");
        this.deviceId = deviceId;
        this.contactDetail = contactDetail;
    }

    public static /* synthetic */ HealthRequest copy$default(HealthRequest healthRequest, String str, HealthContactDetailReq healthContactDetailReq, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = healthRequest.deviceId;
        }
        if ((i10 & 2) != 0) {
            healthContactDetailReq = healthRequest.contactDetail;
        }
        return healthRequest.copy(str, healthContactDetailReq);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final HealthContactDetailReq getContactDetail() {
        return this.contactDetail;
    }

    public final HealthRequest copy(String deviceId, HealthContactDetailReq contactDetail) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        Intrinsics.checkNotNullParameter(contactDetail, "contactDetail");
        return new HealthRequest(deviceId, contactDetail);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HealthRequest)) {
            return false;
        }
        HealthRequest healthRequest = (HealthRequest) other;
        return Intrinsics.areEqual(this.deviceId, healthRequest.deviceId) && Intrinsics.areEqual(this.contactDetail, healthRequest.contactDetail);
    }

    public final HealthContactDetailReq getContactDetail() {
        return this.contactDetail;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public int hashCode() {
        return this.contactDetail.hashCode() + (this.deviceId.hashCode() * 31);
    }

    public String toString() {
        return "HealthRequest(deviceId=" + this.deviceId + ", contactDetail=" + this.contactDetail + ")";
    }
}
