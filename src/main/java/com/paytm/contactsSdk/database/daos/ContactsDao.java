package com.paytm.contactsSdk.database.daos;

import java.util.ArrayList;
import java.util.List;
import kotlinx.coroutines.flow.HicDZW;
import pg42gf77.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class ContactsDao {
    public abstract void deleteContacts(List list);

    public abstract void deleteContactsTable();

    public abstract List getContactIds(int i10, int i11);

    public abstract List getContactWithEnrichmentData(MY3jR mY3jR);

    public abstract List getContacts();

    public abstract List getContacts(int i10, int i11);

    public abstract List getContacts(List list);

    public abstract List getContactsByPhoneNumbers(MY3jR mY3jR);

    public abstract long getContactsCount();

    public abstract long getContactsCount(int i10);

    public abstract List getContactsWithPhones();

    public abstract int getStarredCount();

    public abstract long[] insertContacts(ArrayList arrayList);

    public abstract void setColor(String str, String str2);

    public abstract void setInitials(String str, String str2);

    public abstract HicDZW subscribeAllContactWithEnrichmentData(MY3jR mY3jR);

    public abstract HicDZW subscribeContactWithEnrichmentData(MY3jR mY3jR);

    public abstract void updateAllContactsSyncType(int i10);

    public abstract void updateContactPhotoURI(String str, int i10);

    public abstract void updateContactSyncType(int i10, List list);

    public abstract int updateContacts(ArrayList arrayList);
}
