package com.paytm.contactsSdk.models.requests;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\fJ<\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0004HÖ\u0001R\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/paytm/contactsSdk/models/requests/ProfileContactRequest;", "", "phoneNumbers", "", "", "fetchFields", "lastSyncTimestamp", "", "(Ljava/util/List;Ljava/util/List;Ljava/lang/Long;)V", "getFetchFields", "()Ljava/util/List;", "getLastSyncTimestamp", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getPhoneNumbers", "component1", "component2", "component3", "copy", "(Ljava/util/List;Ljava/util/List;Ljava/lang/Long;)Lcom/paytm/contactsSdk/models/requests/ProfileContactRequest;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class ProfileContactRequest {
    private final List<String> fetchFields;
    private final Long lastSyncTimestamp;
    private final List<String> phoneNumbers;

    public ProfileContactRequest(List<String> phoneNumbers, List<String> list, Long l10) {
        Intrinsics.checkNotNullParameter(phoneNumbers, "phoneNumbers");
        this.phoneNumbers = phoneNumbers;
        this.fetchFields = list;
        this.lastSyncTimestamp = l10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProfileContactRequest copy$default(ProfileContactRequest profileContactRequest, List list, List list2, Long l10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = profileContactRequest.phoneNumbers;
        }
        if ((i10 & 2) != 0) {
            list2 = profileContactRequest.fetchFields;
        }
        if ((i10 & 4) != 0) {
            l10 = profileContactRequest.lastSyncTimestamp;
        }
        return profileContactRequest.copy(list, list2, l10);
    }

    public final List<String> component1() {
        return this.phoneNumbers;
    }

    public final List<String> component2() {
        return this.fetchFields;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long getLastSyncTimestamp() {
        return this.lastSyncTimestamp;
    }

    public final ProfileContactRequest copy(List<String> phoneNumbers, List<String> fetchFields, Long lastSyncTimestamp) {
        Intrinsics.checkNotNullParameter(phoneNumbers, "phoneNumbers");
        return new ProfileContactRequest(phoneNumbers, fetchFields, lastSyncTimestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileContactRequest)) {
            return false;
        }
        ProfileContactRequest profileContactRequest = (ProfileContactRequest) other;
        return Intrinsics.areEqual(this.phoneNumbers, profileContactRequest.phoneNumbers) && Intrinsics.areEqual(this.fetchFields, profileContactRequest.fetchFields) && Intrinsics.areEqual(this.lastSyncTimestamp, profileContactRequest.lastSyncTimestamp);
    }

    public final List<String> getFetchFields() {
        return this.fetchFields;
    }

    public final Long getLastSyncTimestamp() {
        return this.lastSyncTimestamp;
    }

    public final List<String> getPhoneNumbers() {
        return this.phoneNumbers;
    }

    public int hashCode() {
        int iHashCode = this.phoneNumbers.hashCode() * 31;
        List<String> list = this.fetchFields;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Long l10 = this.lastSyncTimestamp;
        return iHashCode2 + (l10 != null ? l10.hashCode() : 0);
    }

    public String toString() {
        return "ProfileContactRequest(phoneNumbers=" + this.phoneNumbers + ", fetchFields=" + this.fetchFields + ", lastSyncTimestamp=" + this.lastSyncTimestamp + ")";
    }

    public /* synthetic */ ProfileContactRequest(List list, List list2, Long l10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i10 & 2) != 0 ? null : list2, (i10 & 4) != 0 ? null : l10);
    }
}
