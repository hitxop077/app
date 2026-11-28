package com.paytm.contactsSdk.models.requests;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0016\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t¢\u0006\u0002\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u0019\u0010\u0013\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tHÆ\u0003J7\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0018\b\u0002\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\tHÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0019\u001a\u00020\bHÖ\u0001R!\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001a"}, d2 = {"Lcom/paytm/contactsSdk/models/requests/ContactInfo;", "", "phones", "Lcom/paytm/contactsSdk/models/requests/Phones;", "starred", "", "emails", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "(Lcom/paytm/contactsSdk/models/requests/Phones;ILjava/util/ArrayList;)V", "getEmails", "()Ljava/util/ArrayList;", "getPhones", "()Lcom/paytm/contactsSdk/models/requests/Phones;", "getStarred", "()I", "component1", "component2", "component3", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "toString", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class ContactInfo {
    private final ArrayList<String> emails;
    private final Phones phones;
    private final int starred;

    public ContactInfo(Phones phones, int i10, ArrayList<String> emails) {
        Intrinsics.checkNotNullParameter(phones, "phones");
        Intrinsics.checkNotNullParameter(emails, "emails");
        this.phones = phones;
        this.starred = i10;
        this.emails = emails;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ContactInfo copy$default(ContactInfo contactInfo, Phones phones, int i10, ArrayList arrayList, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            phones = contactInfo.phones;
        }
        if ((i11 & 2) != 0) {
            i10 = contactInfo.starred;
        }
        if ((i11 & 4) != 0) {
            arrayList = contactInfo.emails;
        }
        return contactInfo.copy(phones, i10, arrayList);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Phones getPhones() {
        return this.phones;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getStarred() {
        return this.starred;
    }

    public final ArrayList<String> component3() {
        return this.emails;
    }

    public final ContactInfo copy(Phones phones, int starred, ArrayList<String> emails) {
        Intrinsics.checkNotNullParameter(phones, "phones");
        Intrinsics.checkNotNullParameter(emails, "emails");
        return new ContactInfo(phones, starred, emails);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContactInfo)) {
            return false;
        }
        ContactInfo contactInfo = (ContactInfo) other;
        return Intrinsics.areEqual(this.phones, contactInfo.phones) && this.starred == contactInfo.starred && Intrinsics.areEqual(this.emails, contactInfo.emails);
    }

    public final ArrayList<String> getEmails() {
        return this.emails;
    }

    public final Phones getPhones() {
        return this.phones;
    }

    public final int getStarred() {
        return this.starred;
    }

    public int hashCode() {
        return this.emails.hashCode() + ((Integer.hashCode(this.starred) + (this.phones.hashCode() * 31)) * 31);
    }

    public String toString() {
        return "ContactInfo(phones=" + this.phones + ", starred=" + this.starred + ", emails=" + this.emails + ")";
    }
}
