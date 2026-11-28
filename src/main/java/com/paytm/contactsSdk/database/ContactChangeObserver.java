package com.paytm.contactsSdk.database;

import android.database.ContentObserver;
import android.net.Uri;
import com.paytm.contactsSdk.ContactsSdk;
import com.paytm.contactsSdk.api.ContactsProvider;
import java.util.Objects;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class ContactChangeObserver extends ContentObserver {
    public final String tag;

    public ContactChangeObserver() {
        super(null);
        this.tag = "ContactChangeObserver";
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z10, Uri uri) {
        super.onChange(z10, uri);
        Objects.toString(uri);
        ContactsSdk contactsSdk = ContactsSdk.INSTANCE;
        if (!contactsSdk.isDbSyncInProgress$contacts_sdk_release() && !contactsSdk.isDeltaSyncInProgress$contacts_sdk_release()) {
            ContactsProvider.INSTANCE.syncViaContactChange$contacts_sdk_release("COMS");
        } else if (contactsSdk.isDeltaSyncInProgress$contacts_sdk_release()) {
            contactsSdk.setDeltaSyncCalled$contacts_sdk_release(true);
        }
    }
}
