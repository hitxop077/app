package com.paytm.contactsSdk.models;

import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/paytm/contactsSdk/models/ContactWithPhones;", "", SFMiYa.CONTACT_MSG, "Lcom/paytm/contactsSdk/models/Contact;", "phones", "", "Lcom/paytm/contactsSdk/models/ContactPhone;", "(Lcom/paytm/contactsSdk/models/Contact;Ljava/util/List;)V", "getContact", "()Lcom/paytm/contactsSdk/models/Contact;", "getPhones", "()Ljava/util/List;", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class ContactWithPhones {
    private final Contact contact;
    private final List<ContactPhone> phones;

    public ContactWithPhones(Contact contact, List<ContactPhone> phones) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        Intrinsics.checkNotNullParameter(phones, "phones");
        this.contact = contact;
        this.phones = phones;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ContactWithPhones copy$default(ContactWithPhones contactWithPhones, Contact contact, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            contact = contactWithPhones.contact;
        }
        if ((i10 & 2) != 0) {
            list = contactWithPhones.phones;
        }
        return contactWithPhones.copy(contact, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Contact getContact() {
        return this.contact;
    }

    public final List<ContactPhone> component2() {
        return this.phones;
    }

    public final ContactWithPhones copy(Contact contact, List<ContactPhone> phones) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        Intrinsics.checkNotNullParameter(phones, "phones");
        return new ContactWithPhones(contact, phones);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContactWithPhones)) {
            return false;
        }
        ContactWithPhones contactWithPhones = (ContactWithPhones) other;
        return Intrinsics.areEqual(this.contact, contactWithPhones.contact) && Intrinsics.areEqual(this.phones, contactWithPhones.phones);
    }

    public final Contact getContact() {
        return this.contact;
    }

    public final List<ContactPhone> getPhones() {
        return this.phones;
    }

    public int hashCode() {
        return this.phones.hashCode() + (this.contact.hashCode() * 31);
    }

    public String toString() {
        return "ContactWithPhones(contact=" + this.contact + ", phones=" + this.phones + ")";
    }
}
