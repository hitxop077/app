package com.paytm.contactsSdk.api.callback;

import com.paytm.contactsSdk.api.enumeration.ContactsErrorType;
import com.paytm.contactsSdk.models.ContactModel;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\tÀ\u0006\u0003"}, d2 = {"Lcom/paytm/contactsSdk/api/callback/ContactsQueryCallback;", "", "onContactsAvailable", "", "contacts", "", "Lcom/paytm/contactsSdk/models/ContactModel;", "contactsErrorType", "Lcom/paytm/contactsSdk/api/enumeration/ContactsErrorType;", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface ContactsQueryCallback {
    void onContactsAvailable(List<ContactModel> contacts, ContactsErrorType contactsErrorType);
}
