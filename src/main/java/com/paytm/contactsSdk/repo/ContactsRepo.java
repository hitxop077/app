package com.paytm.contactsSdk.repo;

import Ac.HicDZW;
import android.app.Application;
import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import android.provider.ContactsContract;
import com.paytm.contactsSdk.ContactsSdk;
import com.paytm.contactsSdk.api.model.Resource;
import com.paytm.contactsSdk.api.query.ContactsQuery;
import com.paytm.contactsSdk.database.ContactsDatabase;
import com.paytm.contactsSdk.database.daos.ContactsDao;
import com.paytm.contactsSdk.manager.DatabaseManager;
import com.paytm.contactsSdk.models.Contact;
import com.paytm.contactsSdk.models.ContactPhone;
import com.paytm.contactsSdk.models.ContactProviderData;
import com.paytm.contactsSdk.models.ContactWithPhones;
import com.paytm.contactsSdk.utils.ContactPrefUtils;
import com.paytm.contactsSdk.utils.ContactUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.FsJiNjAN;
import kotlinx.coroutines.flow.ItX6BnZf;
import net.one97.paytm.scanner.database.PaytmDbTables$ContactLogColumns;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class ContactsRepo {
    public final ItX6BnZf mutableStateFlow = FsJiNjAN.eszJ2B0a(Resource.INSTANCE.loading(null));

    /* JADX INFO: compiled from: Obfuscated */
    public enum DBOperation {
        ADD,
        UPDATE_CONTACTPHONE_TABLE,
        UPDATE_CONTACT_TABLE,
        UPDATE_CONTACT_TABLE_PHOTO_URI_LOCALLY;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries<DBOperation> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public abstract /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DBOperation.values().length];
            try {
                iArr[DBOperation.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DBOperation.UPDATE_CONTACT_TABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DBOperation.UPDATE_CONTACTPHONE_TABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DBOperation.UPDATE_CONTACT_TABLE_PHOTO_URI_LOCALLY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static void copyContactsFromContactsProviderToLocalDb$contacts_sdk_release(Application context, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            System.currentTimeMillis();
            if (ContactPrefUtils.INSTANCE.getReSync(context)) {
                ContactsDatabase contactsDatabase = DatabaseManager.database;
                if (contactsDatabase == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("database");
                    contactsDatabase = null;
                }
                contactsDatabase.contactsDao().updateAllContactsSyncType(Contact.SyncType.SYNC_ADD_UPDATE.ordinal());
            }
            ContactProviderData contactsFromContactsProvider = getContactsFromContactsProvider(context);
            System.currentTimeMillis();
            HashMap deltaInsertAndUpdateContactToDB = getDeltaInsertAndUpdateContactToDB(contactsFromContactsProvider.getContactsIDAndDataMap());
            System.currentTimeMillis();
            insertAndUpdateDeltaContactsToDB(deltaInsertAndUpdateContactToDB, z10);
            if (ContactsSdk.INSTANCE.getContactsSDKApplicationInterface$contacts_sdk_release().enableAddAndDeleteApisSupport()) {
                for (List list : CollectionsKt.chunked(contactsFromContactsProvider.getDeletedContactIdList(), 900)) {
                    ContactsDatabase contactsDatabase2 = DatabaseManager.database;
                    if (contactsDatabase2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("database");
                        contactsDatabase2 = null;
                    }
                    contactsDatabase2.contactsDao().updateContactSyncType(Contact.SyncType.SYNC_DELETE.ordinal(), list);
                }
            } else {
                deleteDeletedContactsAfterServerSync$contacts_sdk_release(contactsFromContactsProvider.getDeletedContactIdList());
            }
            System.currentTimeMillis();
        } catch (SecurityException e10) {
            HicDZW.zDWsfFRp(e10);
        }
    }

    public static void deleteDeletedContactsAfterServerSync$contacts_sdk_release(List deletedContacts) {
        Intrinsics.checkNotNullParameter(deletedContacts, "deletedContacts");
        for (List<Integer> list : CollectionsKt.chunked(deletedContacts, 900)) {
            ContactsDatabase contactsDatabase = DatabaseManager.database;
            ContactsDatabase contactsDatabase2 = null;
            if (contactsDatabase == null) {
                Intrinsics.throwUninitializedPropertyAccessException("database");
                contactsDatabase = null;
            }
            contactsDatabase.contactsPhonesDao().deleteDeletedContacts(list);
            ContactsDatabase contactsDatabase3 = DatabaseManager.database;
            if (contactsDatabase3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("database");
            } else {
                contactsDatabase2 = contactsDatabase3;
            }
            contactsDatabase2.contactsDao().deleteContacts(list);
        }
    }

    public static List getContacts$contacts_sdk_release(ContactsQuery contactsQuery, boolean z10, boolean z11, String verticalName) {
        Intrinsics.checkNotNullParameter(contactsQuery, "contactsQuery");
        Intrinsics.checkNotNullParameter(verticalName, "verticalName");
        ContactsDatabase contactsDatabase = DatabaseManager.database;
        if (contactsDatabase == null) {
            Intrinsics.throwUninitializedPropertyAccessException("database");
            contactsDatabase = null;
        }
        return contactsDatabase.contactsDao().getContactWithEnrichmentData(contactsQuery.getQuery(z10, z11, verticalName));
    }

    public static ContactProviderData getContactsFromContactsProvider(Application application) {
        LinkedHashMap linkedHashMap;
        int i10;
        int i11;
        int i12;
        LinkedHashMap linkedHashMap2;
        String str;
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        ContentResolver contentResolver = application.getContentResolver();
        Uri uri = ContactsContract.Data.CONTENT_URI;
        String[] strArr = {PaytmDbTables$ContactLogColumns.CONTACT_ID, "starred", "display_name", "mimetype", "data1", "is_primary", "contact_last_updated_timestamp", "photo_uri", SFMiYa.ACCOUNT_TYPE};
        long lastLocalAddUpdateContactSyncedTime$contacts_sdk_release = ContactPrefUtils.INSTANCE.getLastLocalAddUpdateContactSyncedTime$contacts_sdk_release(application);
        System.currentTimeMillis();
        Cursor cursorQuery = contentResolver.query(uri, strArr, "mimetype IN(?) AND contact_last_updated_timestamp   > ? ", new String[]{"vnd.android.cursor.item/phone_v2", String.valueOf(lastLocalAddUpdateContactSyncedTime$contacts_sdk_release)}, "display_name ASC");
        System.currentTimeMillis();
        if (cursorQuery != null) {
            try {
                if (cursorQuery.getCount() > 0) {
                    cursorQuery.getCount();
                    int columnIndex = cursorQuery.getColumnIndex(PaytmDbTables$ContactLogColumns.CONTACT_ID);
                    int columnIndex2 = cursorQuery.getColumnIndex("starred");
                    int columnIndex3 = cursorQuery.getColumnIndex("display_name");
                    int columnIndex4 = cursorQuery.getColumnIndex("mimetype");
                    int columnIndex5 = cursorQuery.getColumnIndex("data1");
                    int columnIndex6 = cursorQuery.getColumnIndex("is_primary");
                    int columnIndex7 = cursorQuery.getColumnIndex("contact_last_updated_timestamp");
                    int columnIndex8 = cursorQuery.getColumnIndex("photo_uri");
                    int columnIndex9 = cursorQuery.getColumnIndex(SFMiYa.ACCOUNT_TYPE);
                    while (cursorQuery.moveToNext()) {
                        try {
                            int i13 = cursorQuery.getInt(columnIndex);
                            String string = cursorQuery.getString(columnIndex5);
                            String str2 = "";
                            if (string == null) {
                                string = "";
                            } else {
                                Intrinsics.checkNotNull(string);
                            }
                            int i14 = cursorQuery.getInt(columnIndex2);
                            String string2 = cursorQuery.getString(columnIndex3);
                            if (string2 == null) {
                                str = string;
                            } else {
                                Intrinsics.checkNotNull(string2);
                                str = string2;
                            }
                            String string3 = cursorQuery.getString(columnIndex4);
                            if (string3 != null) {
                                Intrinsics.checkNotNull(string3);
                                str2 = string3;
                            }
                            String str3 = string;
                            int i15 = cursorQuery.getInt(columnIndex6);
                            long j10 = cursorQuery.getLong(columnIndex7);
                            String string4 = cursorQuery.getString(columnIndex8);
                            i10 = columnIndex6;
                            try {
                                String string5 = cursorQuery.getString(columnIndex9);
                                i11 = columnIndex7;
                                try {
                                    if (Intrinsics.areEqual(string5, "net.one97.paytm")) {
                                        columnIndex6 = i10;
                                        columnIndex7 = i11;
                                    } else {
                                        if (j10 > lastLocalAddUpdateContactSyncedTime$contacts_sdk_release) {
                                            lastLocalAddUpdateContactSyncedTime$contacts_sdk_release = j10;
                                        }
                                        boolean zAreEqual = Intrinsics.areEqual(string5, "com.whatsapp");
                                        linkedHashMap3 = linkedHashMap3;
                                        if (linkedHashMap3.containsKey(Integer.valueOf(i13))) {
                                            i12 = columnIndex9;
                                            try {
                                                mergeRawContact(linkedHashMap3, i13, str2, str3, i15 == 1, zAreEqual);
                                                linkedHashMap2 = linkedHashMap3;
                                            } catch (Exception e10) {
                                                e = e10;
                                                linkedHashMap2 = linkedHashMap3;
                                                e.getMessage();
                                            }
                                        } else {
                                            columnIndex8 = columnIndex8;
                                            i12 = columnIndex9;
                                            linkedHashMap2 = linkedHashMap3;
                                            i10 = i10;
                                            i11 = i11;
                                            try {
                                                if (str3.length() != 0) {
                                                    Contact contact = new Contact(i13, str, i14, Contact.SyncType.SYNC_ADD_UPDATE.ordinal(), null, null, string4, 48, null);
                                                    LinkedList linkedList = new LinkedList();
                                                    linkedList.add(new ContactPhone(0, i13, ContactUtil.INSTANCE.getNormalizedPhoneNumber$contacts_sdk_release(str3), null, i15 == 1, 0, zAreEqual ? 1 : 0, 41, null));
                                                    linkedHashMap2.put(Integer.valueOf(i13), new ContactWithPhones(contact, linkedList));
                                                }
                                            } catch (Exception e11) {
                                                e = e11;
                                                e.getMessage();
                                            }
                                        }
                                        linkedHashMap3 = linkedHashMap2;
                                        columnIndex6 = i10;
                                        columnIndex7 = i11;
                                        columnIndex8 = columnIndex8;
                                        columnIndex9 = i12;
                                    }
                                } catch (Exception e12) {
                                    e = e12;
                                    linkedHashMap2 = linkedHashMap3;
                                    columnIndex8 = columnIndex8;
                                    i12 = columnIndex9;
                                    i10 = i10;
                                    i11 = i11;
                                }
                            } catch (Exception e13) {
                                e = e13;
                                linkedHashMap2 = linkedHashMap3;
                                i11 = columnIndex7;
                                columnIndex8 = columnIndex8;
                                i12 = columnIndex9;
                                i10 = i10;
                            }
                        } catch (Exception e14) {
                            e = e14;
                            i10 = columnIndex6;
                            i11 = columnIndex7;
                            columnIndex8 = columnIndex8;
                            i12 = columnIndex9;
                        }
                    }
                }
                linkedHashMap = linkedHashMap3;
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursorQuery, null);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    CloseableKt.closeFinally(cursorQuery, th2);
                    throw th3;
                }
            }
        } else {
            linkedHashMap = linkedHashMap3;
        }
        ContactProviderData contactProviderData = new ContactProviderData(linkedHashMap, getDeletedContacts(application));
        ContactPrefUtils.INSTANCE.saveLastLocalAddUpdateContactSyncedTime$contacts_sdk_release(application, lastLocalAddUpdateContactSyncedTime$contacts_sdk_release);
        System.currentTimeMillis();
        return contactProviderData;
    }

    public static ArrayList getDeletedContacts(Application application) {
        ArrayList arrayList = new ArrayList();
        ContentResolver contentResolver = application.getContentResolver();
        long lastLocalDeletedContactSyncedTime$contacts_sdk_release = ContactPrefUtils.INSTANCE.getLastLocalDeletedContactSyncedTime$contacts_sdk_release(application);
        String.valueOf(lastLocalDeletedContactSyncedTime$contacts_sdk_release);
        Cursor cursorQuery = contentResolver.query(ContactsContract.DeletedContacts.CONTENT_URI, null, "contact_deleted_timestamp > ?", new String[]{String.valueOf(lastLocalDeletedContactSyncedTime$contacts_sdk_release)}, "contact_deleted_timestamp DESC");
        if (cursorQuery == null) {
            return arrayList;
        }
        try {
            if (cursorQuery.getCount() > 0) {
                int columnIndex = cursorQuery.getColumnIndex(PaytmDbTables$ContactLogColumns.CONTACT_ID);
                int columnIndex2 = cursorQuery.getColumnIndex("contact_deleted_timestamp");
                while (cursorQuery.moveToNext()) {
                    int i10 = cursorQuery.getInt(columnIndex);
                    long j10 = cursorQuery.getLong(columnIndex2);
                    if (cursorQuery.isFirst()) {
                        String.valueOf(j10);
                        ContactPrefUtils.INSTANCE.saveLastLocalDeleteContactSyncedTime$contacts_sdk_release(application, j10);
                    }
                    arrayList.add(Integer.valueOf(i10));
                }
            }
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(cursorQuery, null);
            return arrayList;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                CloseableKt.closeFinally(cursorQuery, th2);
                throw th3;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:59:0x0194  */
    /* JADX WARN: Code duplicated, block: B:60:0x0196  */
    /* JADX WARN: Code duplicated, block: B:63:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:65:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:68:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:70:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:72:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:74:0x01da  */
    /* JADX WARN: Code duplicated, block: B:76:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:78:0x0204  */
    /* JADX WARN: Code duplicated, block: B:80:0x020c  */
    /* JADX WARN: Code duplicated, block: B:89:0x022c A[SYNTHETIC] */
    public static HashMap getDeltaInsertAndUpdateContactToDB(LinkedHashMap linkedHashMap) {
        boolean z10;
        int i10;
        DBOperation dBOperation;
        DBOperation dBOperation2;
        DBOperation dBOperation3;
        HashMap map = new HashMap();
        ContactsDatabase contactsDatabase = DatabaseManager.database;
        if (contactsDatabase == null) {
            Intrinsics.throwUninitializedPropertyAccessException("database");
            contactsDatabase = null;
        }
        LinkedList<ContactWithPhones> linkedList = new LinkedList(contactsDatabase.contactsDao().getContactsWithPhones());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            ((Number) entry.getKey()).intValue();
            ContactWithPhones contactWithPhones = (ContactWithPhones) entry.getValue();
            int id2 = contactWithPhones.getContact().getId();
            ContactWithPhones contactWithPhones2 = null;
            for (ContactWithPhones contactWithPhones3 : linkedList) {
                if (contactWithPhones3.getContact().getId() == id2) {
                    contactWithPhones2 = contactWithPhones3;
                }
            }
            if (contactWithPhones2 == null) {
                DBOperation dBOperation4 = DBOperation.ADD;
                if (map.get(dBOperation4) == null) {
                    map.put(dBOperation4, new HashMap());
                }
                Object obj = map.get(dBOperation4);
                Intrinsics.checkNotNull(obj);
                ((Map) obj).put(Integer.valueOf(contactWithPhones.getContact().getId()), contactWithPhones);
            } else {
                DBOperation dBOperation5 = !Intrinsics.areEqual(contactWithPhones2.getContact().getPhotoUri(), contactWithPhones.getContact().getPhotoUri()) ? DBOperation.UPDATE_CONTACT_TABLE_PHOTO_URI_LOCALLY : null;
                if (!Intrinsics.areEqual(contactWithPhones2.getContact().getName(), contactWithPhones.getContact().getName()) || contactWithPhones2.getContact().getStarred() != contactWithPhones.getContact().getStarred()) {
                    dBOperation5 = DBOperation.UPDATE_CONTACT_TABLE;
                }
                if (contactWithPhones2.getPhones().size() != contactWithPhones.getPhones().size()) {
                    dBOperation5 = DBOperation.UPDATE_CONTACTPHONE_TABLE;
                } else {
                    List<ContactPhone> phones = contactWithPhones.getPhones();
                    ArrayList arrayList = new ArrayList();
                    Iterator<ContactPhone> it2 = phones.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(it2.next().getContactPhoneData());
                    }
                    List<ContactPhone> phones2 = contactWithPhones2.getPhones();
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<ContactPhone> it3 = phones2.iterator();
                    while (it3.hasNext()) {
                        arrayList2.add(it3.next().getContactPhoneData());
                    }
                    if (!Intrinsics.areEqual(arrayList, arrayList2)) {
                        dBOperation5 = DBOperation.UPDATE_CONTACTPHONE_TABLE;
                    }
                    List<ContactPhone> phones3 = contactWithPhones2.getPhones();
                    ArrayList arrayList3 = new ArrayList();
                    for (ContactPhone contactPhone : phones3) {
                        List<ContactPhone> phones4 = contactWithPhones.getPhones();
                        ArrayList arrayList4 = new ArrayList();
                        for (Object obj2 : phones4) {
                            ContactPhone contactPhone2 = (ContactPhone) obj2;
                            if (Intrinsics.areEqual(contactPhone2.getPhone(), contactPhone.getPhone()) && contactPhone2.getHasWhatsapp() != contactPhone.getHasWhatsapp()) {
                                arrayList4.add(obj2);
                            }
                        }
                        CollectionsKt.addAll(arrayList3, arrayList4);
                    }
                    if (!arrayList3.isEmpty()) {
                        dBOperation5 = DBOperation.UPDATE_CONTACTPHONE_TABLE;
                        z10 = true;
                    }
                    if (dBOperation5 == null) {
                        i10 = -1;
                    } else {
                        i10 = WhenMappings.$EnumSwitchMapping$0[dBOperation5.ordinal()];
                    }
                    if (i10 != 2) {
                        dBOperation = DBOperation.UPDATE_CONTACT_TABLE;
                        if (map.get(dBOperation) == null) {
                            map.put(dBOperation, new HashMap());
                        }
                        Object obj3 = map.get(dBOperation);
                        Intrinsics.checkNotNull(obj3);
                        ((Map) obj3).put(Integer.valueOf(contactWithPhones.getContact().getId()), contactWithPhones);
                    } else if (i10 != 3) {
                        dBOperation2 = DBOperation.UPDATE_CONTACTPHONE_TABLE;
                        if (map.get(dBOperation2) == null) {
                            map.put(dBOperation2, new HashMap());
                        }
                        if (z10) {
                            contactWithPhones.getContact().setSyncType(0);
                        }
                        Object obj4 = map.get(dBOperation2);
                        Intrinsics.checkNotNull(obj4);
                        ((Map) obj4).put(Integer.valueOf(contactWithPhones.getContact().getId()), contactWithPhones);
                    } else if (i10 != 4) {
                        dBOperation3 = DBOperation.UPDATE_CONTACT_TABLE_PHOTO_URI_LOCALLY;
                        if (map.get(dBOperation3) == null) {
                            map.put(dBOperation3, new HashMap());
                        }
                        Object obj5 = map.get(dBOperation3);
                        Intrinsics.checkNotNull(obj5);
                        ((Map) obj5).put(Integer.valueOf(contactWithPhones.getContact().getId()), contactWithPhones);
                    }
                }
                z10 = false;
                if (dBOperation5 == null) {
                    i10 = -1;
                } else {
                    i10 = WhenMappings.$EnumSwitchMapping$0[dBOperation5.ordinal()];
                }
                if (i10 != 2) {
                    dBOperation = DBOperation.UPDATE_CONTACT_TABLE;
                    if (map.get(dBOperation) == null) {
                        map.put(dBOperation, new HashMap());
                    }
                    Object obj6 = map.get(dBOperation);
                    Intrinsics.checkNotNull(obj6);
                    ((Map) obj6).put(Integer.valueOf(contactWithPhones.getContact().getId()), contactWithPhones);
                } else if (i10 != 3) {
                    dBOperation2 = DBOperation.UPDATE_CONTACTPHONE_TABLE;
                    if (map.get(dBOperation2) == null) {
                        map.put(dBOperation2, new HashMap());
                    }
                    if (z10) {
                        contactWithPhones.getContact().setSyncType(0);
                    }
                    Object obj7 = map.get(dBOperation2);
                    Intrinsics.checkNotNull(obj7);
                    ((Map) obj7).put(Integer.valueOf(contactWithPhones.getContact().getId()), contactWithPhones);
                } else if (i10 != 4) {
                    dBOperation3 = DBOperation.UPDATE_CONTACT_TABLE_PHOTO_URI_LOCALLY;
                    if (map.get(dBOperation3) == null) {
                        map.put(dBOperation3, new HashMap());
                    }
                    Object obj8 = map.get(dBOperation3);
                    Intrinsics.checkNotNull(obj8);
                    ((Map) obj8).put(Integer.valueOf(contactWithPhones.getContact().getId()), contactWithPhones);
                }
            }
            linkedList.remove(contactWithPhones2);
        }
        return map;
    }

    public static void insertAndUpdateDeltaContactsToDB(HashMap map, boolean z10) {
        for (Map.Entry entry : map.entrySet()) {
            ((DBOperation) entry.getKey()).name();
            Objects.toString(((HashMap) entry.getValue()).values());
            int i10 = WhenMappings.$EnumSwitchMapping$0[((DBOperation) entry.getKey()).ordinal()];
            ContactsDatabase contactsDatabase = null;
            if (i10 == 1) {
                ContactsDatabase contactsDatabase2 = DatabaseManager.database;
                if (contactsDatabase2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("database");
                    contactsDatabase2 = null;
                }
                ContactsDao contactsDao = contactsDatabase2.contactsDao();
                LinkedList contactsListWithPhones = new LinkedList(((HashMap) entry.getValue()).values());
                contactsDao.getClass();
                Intrinsics.checkNotNullParameter(contactsListWithPhones, "contactsListWithPhones");
                long jCurrentTimeMillis = System.currentTimeMillis();
                contactsDao.insertContacts(ContactUtil.INSTANCE.getContactsFromContactPhoneWithSync$contacts_sdk_release(contactsListWithPhones, Contact.SyncType.SYNC_ADD_UPDATE));
                ArrayList arrayList = new ArrayList();
                Iterator it2 = CollectionsKt.withIndex(contactsListWithPhones).iterator();
                while (it2.hasNext()) {
                    arrayList.addAll(((ContactWithPhones) ((IndexedValue) it2.next()).getValue()).getPhones());
                }
                if (!arrayList.isEmpty()) {
                    if (z10) {
                        int size = arrayList.size();
                        int i11 = 0;
                        while (i11 < size) {
                            Object obj = arrayList.get(i11);
                            i11++;
                            ((ContactPhone) obj).setProfileSynced(Contact.SyncType.SYNC_ADD_UPDATE.ordinal());
                        }
                    }
                    ContactsDatabase contactsDatabase3 = DatabaseManager.database;
                    if (contactsDatabase3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("database");
                    } else {
                        contactsDatabase = contactsDatabase3;
                    }
                    contactsDatabase.contactsPhonesDao().insertAll(arrayList);
                }
                String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis);
            } else if (i10 == 2) {
                ArrayList<Contact> contactsFromContactPhoneWithSync$contacts_sdk_release = ContactUtil.INSTANCE.getContactsFromContactPhoneWithSync$contacts_sdk_release(new LinkedList(((HashMap) entry.getValue()).values()), Contact.SyncType.SYNC_ADD_UPDATE);
                ContactsDatabase contactsDatabase4 = DatabaseManager.database;
                if (contactsDatabase4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("database");
                } else {
                    contactsDatabase = contactsDatabase4;
                }
                contactsDatabase.contactsDao().updateContacts(contactsFromContactPhoneWithSync$contacts_sdk_release);
                ((HashMap) entry.getValue()).values().toString();
            } else if (i10 == 3) {
                HashMap map2 = (HashMap) entry.getValue();
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                LinkedList linkedList = new LinkedList();
                Set setKeySet = map2.keySet();
                Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                for (List<Integer> list : CollectionsKt.chunked(setKeySet, 900)) {
                    ContactsDatabase contactsDatabase5 = DatabaseManager.database;
                    if (contactsDatabase5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("database");
                        contactsDatabase5 = null;
                    }
                    contactsDatabase5.contactsPhonesDao().deleteDeletedContacts(list);
                }
                Iterator it3 = new LinkedList(map2.values()).iterator();
                while (it3.hasNext()) {
                    Iterator<ContactPhone> it4 = ((ContactWithPhones) it3.next()).getPhones().iterator();
                    while (it4.hasNext()) {
                        linkedList.add(it4.next());
                    }
                }
                if (!linkedList.isEmpty()) {
                    if (z10) {
                        Iterator it5 = linkedList.iterator();
                        while (it5.hasNext()) {
                            ((ContactPhone) it5.next()).setProfileSynced(Contact.SyncType.SYNC_ADD_UPDATE.ordinal());
                        }
                    }
                    ContactsDatabase contactsDatabase6 = DatabaseManager.database;
                    if (contactsDatabase6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("database");
                        contactsDatabase6 = null;
                    }
                    contactsDatabase6.contactsPhonesDao().insertAll(linkedList);
                }
                String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis2);
                ArrayList<Contact> contactsFromContactPhoneWithSync$contacts_sdk_release2 = ContactUtil.INSTANCE.getContactsFromContactPhoneWithSync$contacts_sdk_release(new LinkedList(((HashMap) entry.getValue()).values()), Contact.SyncType.SYNC_ADD_UPDATE);
                ContactsDatabase contactsDatabase7 = DatabaseManager.database;
                if (contactsDatabase7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("database");
                } else {
                    contactsDatabase = contactsDatabase7;
                }
                contactsDatabase.contactsDao().updateContacts(contactsFromContactPhoneWithSync$contacts_sdk_release2);
                ((HashMap) entry.getValue()).values().toString();
            } else if (i10 == 4) {
                for (Map.Entry entry2 : ((HashMap) entry.getValue()).entrySet()) {
                    int iIntValue = ((Number) entry2.getKey()).intValue();
                    ContactWithPhones contactWithPhones = (ContactWithPhones) entry2.getValue();
                    ContactsDatabase contactsDatabase8 = DatabaseManager.database;
                    if (contactsDatabase8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("database");
                        contactsDatabase8 = null;
                    }
                    contactsDatabase8.contactsDao().updateContactPhotoURI(contactWithPhones.getContact().getPhotoUri(), iIntValue);
                }
            }
        }
    }

    public static void mergeRawContact(LinkedHashMap linkedHashMap, int i10, String str, String str2, boolean z10, int i11) {
        ContactWithPhones contactWithPhones;
        String sanitisedNumber;
        if (!Intrinsics.areEqual(str, "vnd.android.cursor.item/phone_v2") || (contactWithPhones = (ContactWithPhones) linkedHashMap.get(Integer.valueOf(i10))) == null || str2.length() == 0) {
            return;
        }
        ContactPhone contactPhone = new ContactPhone(0, i10, ContactUtil.INSTANCE.getNormalizedPhoneNumber$contacts_sdk_release(str2), null, z10, 0, i11, 41, null);
        List<ContactPhone> phones = contactWithPhones.getPhones();
        Intrinsics.checkNotNull(phones, "null cannot be cast to non-null type java.util.LinkedList<com.paytm.contactsSdk.models.ContactPhone>");
        LinkedList<ContactPhone> linkedList = (LinkedList) phones;
        boolean z11 = false;
        for (ContactPhone contactPhone2 : linkedList) {
            boolean zAreEqual = Intrinsics.areEqual(contactPhone2.getPhone(), contactPhone.getPhone());
            if (zAreEqual || !(!Intrinsics.areEqual(contactPhone2.getSanitisedNumber(), contactPhone.getSanitisedNumber()) || Intrinsics.areEqual(contactPhone2.getSanitisedNumber(), "-1") || (sanitisedNumber = contactPhone2.getSanitisedNumber()) == null || StringsKt.isBlank(sanitisedNumber))) {
                contactPhone2.setHasWhatsapp(contactPhone2.getHasWhatsapp() != 1 ? i11 : contactPhone2.getHasWhatsapp());
                z11 = zAreEqual;
                break;
            }
            z11 = zAreEqual;
        }
        if (z11) {
            return;
        }
        linkedList.add(contactPhone);
    }
}
