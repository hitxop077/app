package com.paytm.contactsSdk.models.requests;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\bHÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/paytm/contactsSdk/models/requests/HealthContactDetailReq;", "", "contactType", "", "contactCount", "", "enrichedContactCount", "lastTimestamp", "", "(Ljava/lang/String;IIJ)V", "getContactCount", "()I", "getContactType", "()Ljava/lang/String;", "getEnrichedContactCount", "getLastTimestamp", "()J", "component1", "component2", "component3", "component4", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class HealthContactDetailReq {
    private final int contactCount;
    private final String contactType;
    private final int enrichedContactCount;
    private final long lastTimestamp;

    public HealthContactDetailReq(String contactType, int i10, int i11, long j10) {
        Intrinsics.checkNotNullParameter(contactType, "contactType");
        this.contactType = contactType;
        this.contactCount = i10;
        this.enrichedContactCount = i11;
        this.lastTimestamp = j10;
    }

    public static /* synthetic */ HealthContactDetailReq copy$default(HealthContactDetailReq healthContactDetailReq, String str, int i10, int i11, long j10, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = healthContactDetailReq.contactType;
        }
        if ((i12 & 2) != 0) {
            i10 = healthContactDetailReq.contactCount;
        }
        if ((i12 & 4) != 0) {
            i11 = healthContactDetailReq.enrichedContactCount;
        }
        if ((i12 & 8) != 0) {
            j10 = healthContactDetailReq.lastTimestamp;
        }
        int i13 = i11;
        return healthContactDetailReq.copy(str, i10, i13, j10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getContactType() {
        return this.contactType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getContactCount() {
        return this.contactCount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getEnrichedContactCount() {
        return this.enrichedContactCount;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final long getLastTimestamp() {
        return this.lastTimestamp;
    }

    public final HealthContactDetailReq copy(String contactType, int contactCount, int enrichedContactCount, long lastTimestamp) {
        Intrinsics.checkNotNullParameter(contactType, "contactType");
        return new HealthContactDetailReq(contactType, contactCount, enrichedContactCount, lastTimestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HealthContactDetailReq)) {
            return false;
        }
        HealthContactDetailReq healthContactDetailReq = (HealthContactDetailReq) other;
        return Intrinsics.areEqual(this.contactType, healthContactDetailReq.contactType) && this.contactCount == healthContactDetailReq.contactCount && this.enrichedContactCount == healthContactDetailReq.enrichedContactCount && this.lastTimestamp == healthContactDetailReq.lastTimestamp;
    }

    public final int getContactCount() {
        return this.contactCount;
    }

    public final String getContactType() {
        return this.contactType;
    }

    public final int getEnrichedContactCount() {
        return this.enrichedContactCount;
    }

    public final long getLastTimestamp() {
        return this.lastTimestamp;
    }

    public int hashCode() {
        return Long.hashCode(this.lastTimestamp) + ((Integer.hashCode(this.enrichedContactCount) + ((Integer.hashCode(this.contactCount) + (this.contactType.hashCode() * 31)) * 31)) * 31);
    }

    public String toString() {
        return "HealthContactDetailReq(contactType=" + this.contactType + ", contactCount=" + this.contactCount + ", enrichedContactCount=" + this.enrichedContactCount + ", lastTimestamp=" + this.lastTimestamp + ")";
    }
}
