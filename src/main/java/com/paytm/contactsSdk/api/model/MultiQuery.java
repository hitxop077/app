package com.paytm.contactsSdk.api.model;

import com.paytm.contactsSdk.api.query.ContactsQuery;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0018\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\u0019\u0010\u001a\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\fHÆ\u0003JT\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0018\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\fHÖ\u0001J\t\u0010$\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR!\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006%"}, d2 = {"Lcom/paytm/contactsSdk/api/model/MultiQuery;", "", "contactsQuery", "Lcom/paytm/contactsSdk/api/query/ContactsQuery;", "firstSyncVisitedContacts", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "minScore", "", SFMiYa.KEY_PARAM_BUS_SEARCH_ORDER_BY, CJRConstants.PAGE_SIZE, "", "(Lcom/paytm/contactsSdk/api/query/ContactsQuery;Ljava/util/ArrayList;Ljava/lang/Double;Ljava/lang/String;I)V", "getContactsQuery", "()Lcom/paytm/contactsSdk/api/query/ContactsQuery;", "getFirstSyncVisitedContacts", "()Ljava/util/ArrayList;", "getMinScore", "()Ljava/lang/Double;", "Ljava/lang/Double;", "getOrderBy", "()Ljava/lang/String;", "getPageSize", "()I", "component1", "component2", "component3", "component4", "component5", "copy", "(Lcom/paytm/contactsSdk/api/query/ContactsQuery;Ljava/util/ArrayList;Ljava/lang/Double;Ljava/lang/String;I)Lcom/paytm/contactsSdk/api/model/MultiQuery;", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class MultiQuery {
    private final ContactsQuery contactsQuery;
    private final ArrayList<String> firstSyncVisitedContacts;
    private final Double minScore;
    private final String orderBy;
    private final int pageSize;

    public MultiQuery(ContactsQuery contactsQuery, ArrayList<String> firstSyncVisitedContacts, Double d10, String str, int i10) {
        Intrinsics.checkNotNullParameter(contactsQuery, "contactsQuery");
        Intrinsics.checkNotNullParameter(firstSyncVisitedContacts, "firstSyncVisitedContacts");
        this.contactsQuery = contactsQuery;
        this.firstSyncVisitedContacts = firstSyncVisitedContacts;
        this.minScore = d10;
        this.orderBy = str;
        this.pageSize = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MultiQuery copy$default(MultiQuery multiQuery, ContactsQuery contactsQuery, ArrayList arrayList, Double d10, String str, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            contactsQuery = multiQuery.contactsQuery;
        }
        if ((i11 & 2) != 0) {
            arrayList = multiQuery.firstSyncVisitedContacts;
        }
        if ((i11 & 4) != 0) {
            d10 = multiQuery.minScore;
        }
        if ((i11 & 8) != 0) {
            str = multiQuery.orderBy;
        }
        if ((i11 & 16) != 0) {
            i10 = multiQuery.pageSize;
        }
        int i12 = i10;
        Double d11 = d10;
        return multiQuery.copy(contactsQuery, arrayList, d11, str, i12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ContactsQuery getContactsQuery() {
        return this.contactsQuery;
    }

    public final ArrayList<String> component2() {
        return this.firstSyncVisitedContacts;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Double getMinScore() {
        return this.minScore;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getOrderBy() {
        return this.orderBy;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getPageSize() {
        return this.pageSize;
    }

    public final MultiQuery copy(ContactsQuery contactsQuery, ArrayList<String> firstSyncVisitedContacts, Double minScore, String orderBy, int pageSize) {
        Intrinsics.checkNotNullParameter(contactsQuery, "contactsQuery");
        Intrinsics.checkNotNullParameter(firstSyncVisitedContacts, "firstSyncVisitedContacts");
        return new MultiQuery(contactsQuery, firstSyncVisitedContacts, minScore, orderBy, pageSize);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MultiQuery)) {
            return false;
        }
        MultiQuery multiQuery = (MultiQuery) other;
        return Intrinsics.areEqual(this.contactsQuery, multiQuery.contactsQuery) && Intrinsics.areEqual(this.firstSyncVisitedContacts, multiQuery.firstSyncVisitedContacts) && Intrinsics.areEqual((Object) this.minScore, (Object) multiQuery.minScore) && Intrinsics.areEqual(this.orderBy, multiQuery.orderBy) && this.pageSize == multiQuery.pageSize;
    }

    public final ContactsQuery getContactsQuery() {
        return this.contactsQuery;
    }

    public final ArrayList<String> getFirstSyncVisitedContacts() {
        return this.firstSyncVisitedContacts;
    }

    public final Double getMinScore() {
        return this.minScore;
    }

    public final String getOrderBy() {
        return this.orderBy;
    }

    public final int getPageSize() {
        return this.pageSize;
    }

    public int hashCode() {
        int iHashCode = (this.firstSyncVisitedContacts.hashCode() + (this.contactsQuery.hashCode() * 31)) * 31;
        Double d10 = this.minScore;
        int iHashCode2 = (iHashCode + (d10 == null ? 0 : d10.hashCode())) * 31;
        String str = this.orderBy;
        return Integer.hashCode(this.pageSize) + ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31);
    }

    public String toString() {
        return "MultiQuery(contactsQuery=" + this.contactsQuery + ", firstSyncVisitedContacts=" + this.firstSyncVisitedContacts + ", minScore=" + this.minScore + ", orderBy=" + this.orderBy + ", pageSize=" + this.pageSize + ")";
    }

    public /* synthetic */ MultiQuery(ContactsQuery contactsQuery, ArrayList arrayList, Double d10, String str, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(contactsQuery, (i11 & 2) != 0 ? new ArrayList() : arrayList, (i11 & 4) != 0 ? null : d10, (i11 & 8) != 0 ? null : str, (i11 & 16) != 0 ? 0 : i10);
    }
}
