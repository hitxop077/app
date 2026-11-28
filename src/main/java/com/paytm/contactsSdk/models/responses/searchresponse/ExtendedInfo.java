package com.paytm.contactsSdk.models.responses.searchresponse;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/paytm/contactsSdk/models/responses/searchresponse/ExtendedInfo;", "", "ownerId", "", "(J)V", "getOwnerId", "()J", "component1", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class ExtendedInfo {
    private final long ownerId;

    public ExtendedInfo(long j10) {
        this.ownerId = j10;
    }

    public static /* synthetic */ ExtendedInfo copy$default(ExtendedInfo extendedInfo, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            j10 = extendedInfo.ownerId;
        }
        return extendedInfo.copy(j10);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final long getOwnerId() {
        return this.ownerId;
    }

    public final ExtendedInfo copy(long ownerId) {
        return new ExtendedInfo(ownerId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ExtendedInfo) && this.ownerId == ((ExtendedInfo) other).ownerId;
    }

    public final long getOwnerId() {
        return this.ownerId;
    }

    public int hashCode() {
        return Long.hashCode(this.ownerId);
    }

    public String toString() {
        return "ExtendedInfo(ownerId=" + this.ownerId + ")";
    }
}
