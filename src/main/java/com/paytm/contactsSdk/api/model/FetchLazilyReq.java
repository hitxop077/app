package com.paytm.contactsSdk.api.model;

import com.paytm.contactsSdk.api.callback.ContactLazilyQueryCallback;
import com.paytm.contactsSdk.api.query.ContactsQuery;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: renamed from: com.paytm.contactsSdk.api.model.FetchLazilyRequest, reason: from toString */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0007HÆ\u0003J\t\u0010 \u001a\u00020\tHÆ\u0003J\t\u0010!\u001a\u00020\u000bHÆ\u0003J;\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0013\u0010#\u001a\u00020\t2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020\u000bHÖ\u0001J\b\u0010'\u001a\u00020\u0007H\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R*\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0012j\b\u0012\u0004\u0012\u00020\u0007`\u0013X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0018R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006("}, d2 = {"Lcom/paytm/contactsSdk/api/model/FetchLazilyRequest;", "Lcom/paytm/contactsSdk/api/model/ComsContactRequest;", "contactsQuery", "Lcom/paytm/contactsSdk/api/query/ContactsQuery;", "lazyQueryCallback", "Lcom/paytm/contactsSdk/api/callback/ContactLazilyQueryCallback;", SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "", "isGrouping", "", "batchSize", "", "(Lcom/paytm/contactsSdk/api/query/ContactsQuery;Lcom/paytm/contactsSdk/api/callback/ContactLazilyQueryCallback;Ljava/lang/String;ZI)V", "getBatchSize", "()I", "getContactsQuery", "()Lcom/paytm/contactsSdk/api/query/ContactsQuery;", "firstSyncVisitedContacts", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getFirstSyncVisitedContacts$contacts_sdk_release", "()Ljava/util/ArrayList;", "setFirstSyncVisitedContacts$contacts_sdk_release", "(Ljava/util/ArrayList;)V", "()Z", "getLazyQueryCallback", "()Lcom/paytm/contactsSdk/api/callback/ContactLazilyQueryCallback;", "getVerticalId", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class FetchLazilyReq extends ComsContactRequest {
    private final int batchSize;
    private final ContactsQuery contactsQuery;
    private ArrayList<String> firstSyncVisitedContacts;
    private final boolean isGrouping;
    private final ContactLazilyQueryCallback lazyQueryCallback;
    private final String verticalId;

    public /* synthetic */ FetchLazilyReq(ContactsQuery contactsQuery, ContactLazilyQueryCallback contactLazilyQueryCallback, String str, boolean z10, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(contactsQuery, contactLazilyQueryCallback, str, (i11 & 8) != 0 ? false : z10, (i11 & 16) != 0 ? 0 : i10);
    }

    public static /* synthetic */ FetchLazilyReq copy$default(FetchLazilyReq fetchLazilyReq, ContactsQuery contactsQuery, ContactLazilyQueryCallback contactLazilyQueryCallback, String str, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            contactsQuery = fetchLazilyReq.contactsQuery;
        }
        if ((i11 & 2) != 0) {
            contactLazilyQueryCallback = fetchLazilyReq.lazyQueryCallback;
        }
        if ((i11 & 4) != 0) {
            str = fetchLazilyReq.verticalId;
        }
        if ((i11 & 8) != 0) {
            z10 = fetchLazilyReq.isGrouping;
        }
        if ((i11 & 16) != 0) {
            i10 = fetchLazilyReq.batchSize;
        }
        int i12 = i10;
        String str2 = str;
        return fetchLazilyReq.copy(contactsQuery, contactLazilyQueryCallback, str2, z10, i12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final ContactsQuery getContactsQuery() {
        return this.contactsQuery;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ContactLazilyQueryCallback getLazyQueryCallback() {
        return this.lazyQueryCallback;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getVerticalId() {
        return this.verticalId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getIsGrouping() {
        return this.isGrouping;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getBatchSize() {
        return this.batchSize;
    }

    public final FetchLazilyReq copy(ContactsQuery contactsQuery, ContactLazilyQueryCallback lazyQueryCallback, String verticalId, boolean isGrouping, int batchSize) {
        Intrinsics.checkNotNullParameter(contactsQuery, "contactsQuery");
        Intrinsics.checkNotNullParameter(lazyQueryCallback, "lazyQueryCallback");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        return new FetchLazilyReq(contactsQuery, lazyQueryCallback, verticalId, isGrouping, batchSize);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FetchLazilyReq)) {
            return false;
        }
        FetchLazilyReq fetchLazilyReq = (FetchLazilyReq) other;
        return Intrinsics.areEqual(this.contactsQuery, fetchLazilyReq.contactsQuery) && Intrinsics.areEqual(this.lazyQueryCallback, fetchLazilyReq.lazyQueryCallback) && Intrinsics.areEqual(this.verticalId, fetchLazilyReq.verticalId) && this.isGrouping == fetchLazilyReq.isGrouping && this.batchSize == fetchLazilyReq.batchSize;
    }

    public final int getBatchSize() {
        return this.batchSize;
    }

    public final ContactsQuery getContactsQuery() {
        return this.contactsQuery;
    }

    public final ArrayList<String> getFirstSyncVisitedContacts$contacts_sdk_release() {
        return this.firstSyncVisitedContacts;
    }

    public final ContactLazilyQueryCallback getLazyQueryCallback() {
        return this.lazyQueryCallback;
    }

    public final String getVerticalId() {
        return this.verticalId;
    }

    public int hashCode() {
        return Integer.hashCode(this.batchSize) + ((Boolean.hashCode(this.isGrouping) + ((this.verticalId.hashCode() + ((this.lazyQueryCallback.hashCode() + (this.contactsQuery.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final boolean isGrouping() {
        return this.isGrouping;
    }

    public final void setFirstSyncVisitedContacts$contacts_sdk_release(ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.firstSyncVisitedContacts = arrayList;
    }

    public String toString() {
        return "FetchLazilyReq(callbackId=" + this.lazyQueryCallback.hashCode() + ", queryId=" + this.contactsQuery.hashCode() + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FetchLazilyReq(ContactsQuery contactsQuery, ContactLazilyQueryCallback lazyQueryCallback, String verticalId, boolean z10, int i10) {
        super(null);
        Intrinsics.checkNotNullParameter(contactsQuery, "contactsQuery");
        Intrinsics.checkNotNullParameter(lazyQueryCallback, "lazyQueryCallback");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        this.contactsQuery = contactsQuery;
        this.lazyQueryCallback = lazyQueryCallback;
        this.verticalId = verticalId;
        this.isGrouping = z10;
        this.batchSize = i10;
        this.firstSyncVisitedContacts = new ArrayList<>();
    }
}
