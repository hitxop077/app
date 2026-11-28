package com.paytm.contactsSdk.models.responses.searchresponse;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u0011\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0006HÂ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\bHÂ\u0003J3\u0010\r\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0004HÖ\u0001R\u0016\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/paytm/contactsSdk/models/responses/searchresponse/SearchContactInfo;", "", "emails", "", "", "meta", "Lcom/paytm/contactsSdk/models/responses/searchresponse/Meta;", "phones", "Lcom/paytm/contactsSdk/models/responses/searchresponse/Phones;", "(Ljava/util/List;Lcom/paytm/contactsSdk/models/responses/searchresponse/Meta;Lcom/paytm/contactsSdk/models/responses/searchresponse/Phones;)V", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class SearchContactInfo {
    private final List<String> emails;
    private final Meta meta;
    private final Phones phones;

    public SearchContactInfo() {
        this(null, null, null, 7, null);
    }

    private final List<String> component1() {
        return this.emails;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final Meta getMeta() {
        return this.meta;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    private final Phones getPhones() {
        return this.phones;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SearchContactInfo copy$default(SearchContactInfo searchContactInfo, List list, Meta meta, Phones phones, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = searchContactInfo.emails;
        }
        if ((i10 & 2) != 0) {
            meta = searchContactInfo.meta;
        }
        if ((i10 & 4) != 0) {
            phones = searchContactInfo.phones;
        }
        return searchContactInfo.copy(list, meta, phones);
    }

    public final SearchContactInfo copy(List<String> emails, Meta meta, Phones phones) {
        return new SearchContactInfo(emails, meta, phones);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchContactInfo)) {
            return false;
        }
        SearchContactInfo searchContactInfo = (SearchContactInfo) other;
        return Intrinsics.areEqual(this.emails, searchContactInfo.emails) && Intrinsics.areEqual(this.meta, searchContactInfo.meta) && Intrinsics.areEqual(this.phones, searchContactInfo.phones);
    }

    public int hashCode() {
        List<String> list = this.emails;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Meta meta = this.meta;
        int iHashCode2 = (iHashCode + (meta == null ? 0 : meta.hashCode())) * 31;
        Phones phones = this.phones;
        return iHashCode2 + (phones != null ? phones.hashCode() : 0);
    }

    public String toString() {
        return "SearchContactInfo(emails=" + this.emails + ", meta=" + this.meta + ", phones=" + this.phones + ")";
    }

    public SearchContactInfo(List<String> list, Meta meta, Phones phones) {
        this.emails = list;
        this.meta = meta;
        this.phones = phones;
    }

    public /* synthetic */ SearchContactInfo(List list, Meta meta, Phones phones, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : list, (i10 & 2) != 0 ? null : meta, (i10 & 4) != 0 ? null : phones);
    }
}
