package com.paytm.contactsSdk.database;

import com.paytm.contactsSdk.ContactsSdk;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class DatabaseUtils {
    public static final Lazy contactDataBase$delegate = LazyKt.lazy(new Function0() { // from class: com.paytm.contactsSdk.database.DatabaseUtils$contactDataBase$2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ContactsDatabase.Companion.getInstance(ContactsSdk.INSTANCE.getContactsSDKApplicationInterface$contacts_sdk_release().getApplicationContext());
        }
    });

    public static int getEnrichmentSyncedInPercentage$contacts_sdk_release() {
        ContactsDatabase contactsDatabase = (ContactsDatabase) contactDataBase$delegate.getValue();
        return (contactsDatabase.contactsPhonesDao().getSyncedContact() / contactsDatabase.contactsPhonesDao().getContactsCount()) * 100;
    }
}
