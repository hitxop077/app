package com.paytm.contactsSdk.models.requests;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\fJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0015J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0012JV\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020\u000b2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\tHÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018¨\u0006&"}, d2 = {"Lcom/paytm/contactsSdk/models/requests/SearchContactRequest;", "", "deviceId", "", "contactType", "contactStatus", "timeStamp", "", "limit", "", "forceSync", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "getContactStatus", "()Ljava/lang/String;", "getContactType", "getDeviceId", "getForceSync", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getLimit", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTimeStamp", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/Boolean;)Lcom/paytm/contactsSdk/models/requests/SearchContactRequest;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class SearchContactRequest {
    private final String contactStatus;
    private final String contactType;
    private final String deviceId;
    private final Boolean forceSync;
    private final Integer limit;
    private final Long timeStamp;

    public SearchContactRequest() {
        this(null, null, null, null, null, null, 63, null);
    }

    public static /* synthetic */ SearchContactRequest copy$default(SearchContactRequest searchContactRequest, String str, String str2, String str3, Long l10, Integer num, Boolean bool, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = searchContactRequest.deviceId;
        }
        if ((i10 & 2) != 0) {
            str2 = searchContactRequest.contactType;
        }
        if ((i10 & 4) != 0) {
            str3 = searchContactRequest.contactStatus;
        }
        if ((i10 & 8) != 0) {
            l10 = searchContactRequest.timeStamp;
        }
        if ((i10 & 16) != 0) {
            num = searchContactRequest.limit;
        }
        if ((i10 & 32) != 0) {
            bool = searchContactRequest.forceSync;
        }
        Integer num2 = num;
        Boolean bool2 = bool;
        return searchContactRequest.copy(str, str2, str3, l10, num2, bool2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDeviceId() {
        return this.deviceId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContactType() {
        return this.contactType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getContactStatus() {
        return this.contactStatus;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Long getTimeStamp() {
        return this.timeStamp;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getLimit() {
        return this.limit;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Boolean getForceSync() {
        return this.forceSync;
    }

    public final SearchContactRequest copy(String deviceId, String contactType, String contactStatus, Long timeStamp, Integer limit, Boolean forceSync) {
        return new SearchContactRequest(deviceId, contactType, contactStatus, timeStamp, limit, forceSync);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchContactRequest)) {
            return false;
        }
        SearchContactRequest searchContactRequest = (SearchContactRequest) other;
        return Intrinsics.areEqual(this.deviceId, searchContactRequest.deviceId) && Intrinsics.areEqual(this.contactType, searchContactRequest.contactType) && Intrinsics.areEqual(this.contactStatus, searchContactRequest.contactStatus) && Intrinsics.areEqual(this.timeStamp, searchContactRequest.timeStamp) && Intrinsics.areEqual(this.limit, searchContactRequest.limit) && Intrinsics.areEqual(this.forceSync, searchContactRequest.forceSync);
    }

    public final String getContactStatus() {
        return this.contactStatus;
    }

    public final String getContactType() {
        return this.contactType;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final Boolean getForceSync() {
        return this.forceSync;
    }

    public final Integer getLimit() {
        return this.limit;
    }

    public final Long getTimeStamp() {
        return this.timeStamp;
    }

    public int hashCode() {
        String str = this.deviceId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.contactType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.contactStatus;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l10 = this.timeStamp;
        int iHashCode4 = (iHashCode3 + (l10 == null ? 0 : l10.hashCode())) * 31;
        Integer num = this.limit;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.forceSync;
        return iHashCode5 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "SearchContactRequest(deviceId=" + this.deviceId + ", contactType=" + this.contactType + ", contactStatus=" + this.contactStatus + ", timeStamp=" + this.timeStamp + ", limit=" + this.limit + ", forceSync=" + this.forceSync + ")";
    }

    public SearchContactRequest(String str, String str2, String str3, Long l10, Integer num, Boolean bool) {
        this.deviceId = str;
        this.contactType = str2;
        this.contactStatus = str3;
        this.timeStamp = l10;
        this.limit = num;
        this.forceSync = bool;
    }

    public /* synthetic */ SearchContactRequest(String str, String str2, String str3, Long l10, Integer num, Boolean bool, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : str, (i10 & 2) != 0 ? null : str2, (i10 & 4) != 0 ? null : str3, (i10 & 8) != 0 ? null : l10, (i10 & 16) != 0 ? null : num, (i10 & 32) != 0 ? null : bool);
    }
}
