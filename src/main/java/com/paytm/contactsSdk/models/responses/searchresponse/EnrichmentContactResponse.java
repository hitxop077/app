package com.paytm.contactsSdk.models.responses.searchresponse;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\tHÆ\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003JA\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020\u0003HÖ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006\""}, d2 = {"Lcom/paytm/contactsSdk/models/responses/searchresponse/EnrichmentContactResponse;", "", "totalCount", "", "contactType", "", "timeStamp", "", "lastPage", "", "contacts", "", "Lcom/paytm/contactsSdk/models/responses/searchresponse/EnrichedContact;", "(ILjava/lang/String;JZLjava/util/List;)V", "getContactType", "()Ljava/lang/String;", "getContacts", "()Ljava/util/List;", "getLastPage", "()Z", "getTimeStamp", "()J", "getTotalCount", "()I", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class EnrichmentContactResponse {
    private final String contactType;
    private final List<EnrichedContact> contacts;
    private final boolean lastPage;
    private final long timeStamp;
    private final int totalCount;

    public EnrichmentContactResponse(int i10, String contactType, long j10, boolean z10, List<EnrichedContact> contacts) {
        Intrinsics.checkNotNullParameter(contactType, "contactType");
        Intrinsics.checkNotNullParameter(contacts, "contacts");
        this.totalCount = i10;
        this.contactType = contactType;
        this.timeStamp = j10;
        this.lastPage = z10;
        this.contacts = contacts;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EnrichmentContactResponse copy$default(EnrichmentContactResponse enrichmentContactResponse, int i10, String str, long j10, boolean z10, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = enrichmentContactResponse.totalCount;
        }
        if ((i11 & 2) != 0) {
            str = enrichmentContactResponse.contactType;
        }
        if ((i11 & 4) != 0) {
            j10 = enrichmentContactResponse.timeStamp;
        }
        if ((i11 & 8) != 0) {
            z10 = enrichmentContactResponse.lastPage;
        }
        if ((i11 & 16) != 0) {
            list = enrichmentContactResponse.contacts;
        }
        long j11 = j10;
        return enrichmentContactResponse.copy(i10, str, j11, z10, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getTotalCount() {
        return this.totalCount;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getContactType() {
        return this.contactType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final long getTimeStamp() {
        return this.timeStamp;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getLastPage() {
        return this.lastPage;
    }

    public final List<EnrichedContact> component5() {
        return this.contacts;
    }

    public final EnrichmentContactResponse copy(int totalCount, String contactType, long timeStamp, boolean lastPage, List<EnrichedContact> contacts) {
        Intrinsics.checkNotNullParameter(contactType, "contactType");
        Intrinsics.checkNotNullParameter(contacts, "contacts");
        return new EnrichmentContactResponse(totalCount, contactType, timeStamp, lastPage, contacts);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EnrichmentContactResponse)) {
            return false;
        }
        EnrichmentContactResponse enrichmentContactResponse = (EnrichmentContactResponse) other;
        return this.totalCount == enrichmentContactResponse.totalCount && Intrinsics.areEqual(this.contactType, enrichmentContactResponse.contactType) && this.timeStamp == enrichmentContactResponse.timeStamp && this.lastPage == enrichmentContactResponse.lastPage && Intrinsics.areEqual(this.contacts, enrichmentContactResponse.contacts);
    }

    public final String getContactType() {
        return this.contactType;
    }

    public final List<EnrichedContact> getContacts() {
        return this.contacts;
    }

    public final boolean getLastPage() {
        return this.lastPage;
    }

    public final long getTimeStamp() {
        return this.timeStamp;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    public int hashCode() {
        return this.contacts.hashCode() + ((Boolean.hashCode(this.lastPage) + ((Long.hashCode(this.timeStamp) + ((this.contactType.hashCode() + (Integer.hashCode(this.totalCount) * 31)) * 31)) * 31)) * 31);
    }

    public String toString() {
        return "EnrichmentContactResponse(totalCount=" + this.totalCount + ", contactType=" + this.contactType + ", timeStamp=" + this.timeStamp + ", lastPage=" + this.lastPage + ", contacts=" + this.contacts + ")";
    }
}
