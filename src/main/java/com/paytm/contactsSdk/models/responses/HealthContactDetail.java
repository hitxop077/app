package com.paytm.contactsSdk.models.responses;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0002\u0010\fJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\bHÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\bHÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003JO\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0005HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\n\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014¨\u0006$"}, d2 = {"Lcom/paytm/contactsSdk/models/responses/HealthContactDetail;", "", "contactType", "", "contactCount", "", "enrichedContactCount", "lastTimestamp", "", "currentCount", "currentLastTimestamp", "action", "(Ljava/lang/String;IIJIJI)V", "getAction", "()I", "getContactCount", "getContactType", "()Ljava/lang/String;", "getCurrentCount", "getCurrentLastTimestamp", "()J", "getEnrichedContactCount", "getLastTimestamp", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class HealthContactDetail {
    private final int action;
    private final int contactCount;
    private final String contactType;
    private final int currentCount;
    private final long currentLastTimestamp;
    private final int enrichedContactCount;
    private final long lastTimestamp;

    public HealthContactDetail(String contactType, int i10, int i11, long j10, int i12, long j11, int i13) {
        Intrinsics.checkNotNullParameter(contactType, "contactType");
        this.contactType = contactType;
        this.contactCount = i10;
        this.enrichedContactCount = i11;
        this.lastTimestamp = j10;
        this.currentCount = i12;
        this.currentLastTimestamp = j11;
        this.action = i13;
    }

    public static /* synthetic */ HealthContactDetail copy$default(HealthContactDetail healthContactDetail, String str, int i10, int i11, long j10, int i12, long j11, int i13, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = healthContactDetail.contactType;
        }
        if ((i14 & 2) != 0) {
            i10 = healthContactDetail.contactCount;
        }
        if ((i14 & 4) != 0) {
            i11 = healthContactDetail.enrichedContactCount;
        }
        if ((i14 & 8) != 0) {
            j10 = healthContactDetail.lastTimestamp;
        }
        if ((i14 & 16) != 0) {
            i12 = healthContactDetail.currentCount;
        }
        if ((i14 & 32) != 0) {
            j11 = healthContactDetail.currentLastTimestamp;
        }
        if ((i14 & 64) != 0) {
            i13 = healthContactDetail.action;
        }
        int i15 = i12;
        long j12 = j10;
        int i16 = i11;
        return healthContactDetail.copy(str, i10, i16, j12, i15, j11, i13);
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

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getCurrentCount() {
        return this.currentCount;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final long getCurrentLastTimestamp() {
        return this.currentLastTimestamp;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getAction() {
        return this.action;
    }

    public final HealthContactDetail copy(String contactType, int contactCount, int enrichedContactCount, long lastTimestamp, int currentCount, long currentLastTimestamp, int action) {
        Intrinsics.checkNotNullParameter(contactType, "contactType");
        return new HealthContactDetail(contactType, contactCount, enrichedContactCount, lastTimestamp, currentCount, currentLastTimestamp, action);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HealthContactDetail)) {
            return false;
        }
        HealthContactDetail healthContactDetail = (HealthContactDetail) other;
        return Intrinsics.areEqual(this.contactType, healthContactDetail.contactType) && this.contactCount == healthContactDetail.contactCount && this.enrichedContactCount == healthContactDetail.enrichedContactCount && this.lastTimestamp == healthContactDetail.lastTimestamp && this.currentCount == healthContactDetail.currentCount && this.currentLastTimestamp == healthContactDetail.currentLastTimestamp && this.action == healthContactDetail.action;
    }

    public final int getAction() {
        return this.action;
    }

    public final int getContactCount() {
        return this.contactCount;
    }

    public final String getContactType() {
        return this.contactType;
    }

    public final int getCurrentCount() {
        return this.currentCount;
    }

    public final long getCurrentLastTimestamp() {
        return this.currentLastTimestamp;
    }

    public final int getEnrichedContactCount() {
        return this.enrichedContactCount;
    }

    public final long getLastTimestamp() {
        return this.lastTimestamp;
    }

    public int hashCode() {
        return Integer.hashCode(this.action) + ((Long.hashCode(this.currentLastTimestamp) + ((Integer.hashCode(this.currentCount) + ((Long.hashCode(this.lastTimestamp) + ((Integer.hashCode(this.enrichedContactCount) + ((Integer.hashCode(this.contactCount) + (this.contactType.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public String toString() {
        return "HealthContactDetail(contactType=" + this.contactType + ", contactCount=" + this.contactCount + ", enrichedContactCount=" + this.enrichedContactCount + ", lastTimestamp=" + this.lastTimestamp + ", currentCount=" + this.currentCount + ", currentLastTimestamp=" + this.currentLastTimestamp + ", action=" + this.action + ")";
    }
}
