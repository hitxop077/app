package com.paytm.contactsSdk.api.model;

import com.paytm.contactsSdk.api.enumeration.ContactsErrorType;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/paytm/contactsSdk/api/model/ContactsSDKState;", "", "contactsSDKReady", "", "contactsSDKError", "Lcom/paytm/contactsSdk/api/enumeration/ContactsErrorType;", "(ZLcom/paytm/contactsSdk/api/enumeration/ContactsErrorType;)V", "getContactsSDKError", "()Lcom/paytm/contactsSdk/api/enumeration/ContactsErrorType;", "getContactsSDKReady", "()Z", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, StateTabSnapshotBuilder.GROUP_OTHER, "hashCode", "", "toString", "", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final /* data */ class ContactsSDKState {
    private final ContactsErrorType contactsSDKError;
    private final boolean contactsSDKReady;

    public ContactsSDKState(boolean z10, ContactsErrorType contactsSDKError) {
        Intrinsics.checkNotNullParameter(contactsSDKError, "contactsSDKError");
        this.contactsSDKReady = z10;
        this.contactsSDKError = contactsSDKError;
    }

    public static /* synthetic */ ContactsSDKState copy$default(ContactsSDKState contactsSDKState, boolean z10, ContactsErrorType contactsErrorType, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = contactsSDKState.contactsSDKReady;
        }
        if ((i10 & 2) != 0) {
            contactsErrorType = contactsSDKState.contactsSDKError;
        }
        return contactsSDKState.copy(z10, contactsErrorType);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getContactsSDKReady() {
        return this.contactsSDKReady;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final ContactsErrorType getContactsSDKError() {
        return this.contactsSDKError;
    }

    public final ContactsSDKState copy(boolean contactsSDKReady, ContactsErrorType contactsSDKError) {
        Intrinsics.checkNotNullParameter(contactsSDKError, "contactsSDKError");
        return new ContactsSDKState(contactsSDKReady, contactsSDKError);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContactsSDKState)) {
            return false;
        }
        ContactsSDKState contactsSDKState = (ContactsSDKState) other;
        return this.contactsSDKReady == contactsSDKState.contactsSDKReady && this.contactsSDKError == contactsSDKState.contactsSDKError;
    }

    public final ContactsErrorType getContactsSDKError() {
        return this.contactsSDKError;
    }

    public final boolean getContactsSDKReady() {
        return this.contactsSDKReady;
    }

    public int hashCode() {
        return this.contactsSDKError.hashCode() + (Boolean.hashCode(this.contactsSDKReady) * 31);
    }

    public String toString() {
        return "ContactsSDKState(contactsSDKReady=" + this.contactsSDKReady + ", contactsSDKError=" + this.contactsSDKError + ")";
    }
}
