package com.paytm.contactsSdk.models;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B7\u0012\"\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\b¢\u0006\u0002\u0010\tJ%\u0010\u000e\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006HÆ\u0003J\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\bHÆ\u0003J?\u0010\u0010\u001a\u00020\u00002$\b\u0002\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\bHÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0004HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R-\u0010\u0002\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003j\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005`\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/paytm/contactsSdk/models/ContactProviderData;", "", "contactsIDAndDataMap", "Ljava/util/LinkedHashMap;", "", "Lcom/paytm/contactsSdk/models/ContactWithPhones;", "Lkotlin/collections/LinkedHashMap;", "deletedContactIdList", "", "(Ljava/util/LinkedHashMap;Ljava/util/List;)V", "getContactsIDAndDataMap", "()Ljava/util/LinkedHashMap;", "getDeletedContactIdList", "()Ljava/util/List;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class ContactProviderData {
    private final LinkedHashMap<Integer, ContactWithPhones> contactsIDAndDataMap;
    private final List<Integer> deletedContactIdList;

    public ContactProviderData(LinkedHashMap<Integer, ContactWithPhones> contactsIDAndDataMap, List<Integer> deletedContactIdList) {
        Intrinsics.checkNotNullParameter(contactsIDAndDataMap, "contactsIDAndDataMap");
        Intrinsics.checkNotNullParameter(deletedContactIdList, "deletedContactIdList");
        this.contactsIDAndDataMap = contactsIDAndDataMap;
        this.deletedContactIdList = deletedContactIdList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ContactProviderData copy$default(ContactProviderData contactProviderData, LinkedHashMap linkedHashMap, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            linkedHashMap = contactProviderData.contactsIDAndDataMap;
        }
        if ((i10 & 2) != 0) {
            list = contactProviderData.deletedContactIdList;
        }
        return contactProviderData.copy(linkedHashMap, list);
    }

    public final LinkedHashMap<Integer, ContactWithPhones> component1() {
        return this.contactsIDAndDataMap;
    }

    public final List<Integer> component2() {
        return this.deletedContactIdList;
    }

    public final ContactProviderData copy(LinkedHashMap<Integer, ContactWithPhones> contactsIDAndDataMap, List<Integer> deletedContactIdList) {
        Intrinsics.checkNotNullParameter(contactsIDAndDataMap, "contactsIDAndDataMap");
        Intrinsics.checkNotNullParameter(deletedContactIdList, "deletedContactIdList");
        return new ContactProviderData(contactsIDAndDataMap, deletedContactIdList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContactProviderData)) {
            return false;
        }
        ContactProviderData contactProviderData = (ContactProviderData) other;
        return Intrinsics.areEqual(this.contactsIDAndDataMap, contactProviderData.contactsIDAndDataMap) && Intrinsics.areEqual(this.deletedContactIdList, contactProviderData.deletedContactIdList);
    }

    public final LinkedHashMap<Integer, ContactWithPhones> getContactsIDAndDataMap() {
        return this.contactsIDAndDataMap;
    }

    public final List<Integer> getDeletedContactIdList() {
        return this.deletedContactIdList;
    }

    public int hashCode() {
        return this.deletedContactIdList.hashCode() + (this.contactsIDAndDataMap.hashCode() * 31);
    }

    public String toString() {
        return "ContactProviderData(contactsIDAndDataMap=" + this.contactsIDAndDataMap + ", deletedContactIdList=" + this.deletedContactIdList + ")";
    }
}
