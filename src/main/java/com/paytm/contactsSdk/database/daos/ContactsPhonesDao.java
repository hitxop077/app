package com.paytm.contactsSdk.database.daos;

import android.database.Cursor;
import com.paytm.contactsSdk.models.ContactPhone;
import com.paytm.contactsSdk.models.ContactPhoneModel;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000e\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H'J\u0016\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H'J\u000e\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006H'J\b\u0010\n\u001a\u00020\u000bH'J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007H'J\u001e\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00062\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007H'J\u001e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\u00062\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0007H'J\b\u0010\u0014\u001a\u00020\u0007H'J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u0007H'J\u0010\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000fH'J\u000e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006H'J\b\u0010\u001a\u001a\u00020\u0007H'J\u0016\u0010\u001b\u001a\u00020\u00032\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\u0006H'J\u001a\u0010\u001d\u001a\u00020\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u001f\u001a\u00020\u000fH'J\u001e\u0010 \u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00072\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0006H'J\u0018\u0010!\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u0007H'J\u0010\u0010#\u001a\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u0007H'¨\u0006$À\u0006\u0003"}, d2 = {"Lcom/paytm/contactsSdk/database/daos/ContactsPhonesDao;", "", "deleteAllPhone", "", "deleteDeletedContacts", "contactsIds", "", "", "getAll", "Lcom/paytm/contactsSdk/models/ContactPhone;", "getAllContactWithPhone", "Landroid/database/Cursor;", "perPage", "startFrom", "getContactNumbers", "", "syncType", "contactLimit", "getContactNumbersWithSanitised", "Lcom/paytm/contactsSdk/models/ContactPhoneModel;", "getContactsCount", "getContactsCountWithSyncType", "", "getContactsWithPhoneByName", "name", "getPhone", "getSyncedContact", "insertAll", "contacts", "setSanitisedNumber", "sanitisedPhone", "contactNumberList", "setSyncType", "setSyncTypeOfDelta", "matchSyncType", "updateAllProfileSyncType", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface ContactsPhonesDao {
    void deleteAllPhone();

    void deleteDeletedContacts(List<Integer> contactsIds);

    List<ContactPhone> getAll();

    Cursor getAllContactWithPhone();

    Cursor getAllContactWithPhone(int perPage, int startFrom);

    List<String> getContactNumbers(int syncType, int contactLimit);

    List<ContactPhoneModel> getContactNumbersWithSanitised(int syncType, int contactLimit);

    int getContactsCount();

    long getContactsCountWithSyncType(int syncType);

    Cursor getContactsWithPhoneByName(String name);

    List<String> getPhone();

    int getSyncedContact();

    void insertAll(List<ContactPhone> contacts);

    void setSanitisedNumber(String sanitisedPhone, String contactNumberList);

    void setSyncType(int syncType, List<String> contactNumberList);

    void setSyncTypeOfDelta(int syncType, int matchSyncType);

    void updateAllProfileSyncType(int syncType);
}
