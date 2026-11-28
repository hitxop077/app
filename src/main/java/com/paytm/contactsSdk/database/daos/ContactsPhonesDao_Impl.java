package com.paytm.contactsSdk.database.daos;

import android.database.Cursor;
import androidx.navigation.internal.BX.meAnPBps;
import androidx.room.FsJiNjAN;
import androidx.room.JQAVH;
import androidx.room.util.Gyx10a;
import androidx.room.util.VVpVRy;
import com.paytm.contactsSdk.database.ContactsDatabase_Impl;
import com.paytm.contactsSdk.database.daos.ContactsPhonesDao_Impl;
import com.paytm.contactsSdk.models.ContactPhone;
import com.paytm.contactsSdk.models.ContactPhoneModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import net.one97.paytm.scanner.database.PaytmDbTables$ContactLogColumns;
import p524r4.HicDZW;
import subv8.AAnYcst;
import subv8.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class ContactsPhonesDao_Impl implements ContactsPhonesDao {
    public final ContactsDatabase_Impl __db;
    public final AnonymousClass1 __insertAdapterOfContactPhone = new JQAVH() { // from class: com.paytm.contactsSdk.database.daos.ContactsPhonesDao_Impl.1
        @Override // androidx.room.JQAVH
        public final void bind(LNd998w lNd998w, Object obj) {
            ContactPhone contactPhone = (ContactPhone) obj;
            lNd998w.sMxPLer(1, contactPhone.getId());
            lNd998w.sMxPLer(2, contactPhone.getContact_id());
            if (contactPhone.getPhone() == null) {
                lNd998w.eImdmIyv(3);
            } else {
                lNd998w.mdZSo(3, contactPhone.getPhone());
            }
            if (contactPhone.getSanitisedNumber() == null) {
                lNd998w.eImdmIyv(4);
            } else {
                lNd998w.mdZSo(4, contactPhone.getSanitisedNumber());
            }
            lNd998w.sMxPLer(5, contactPhone.isPrimary() ? 1L : 0L);
            lNd998w.sMxPLer(6, contactPhone.getProfileSynced());
            lNd998w.sMxPLer(7, contactPhone.getHasWhatsapp());
        }

        @Override // androidx.room.JQAVH
        public final String createQuery() {
            return "INSERT OR ABORT INTO `contacts_phones` (`id`,`contact_id`,`phone`,`sanitisedNumber`,`isPrimary`,`profileSynced`,`hasWhatsapp`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
        }
    };

    /* JADX WARN: Type inference failed for: r1v1, types: [com.paytm.contactsSdk.database.daos.ContactsPhonesDao_Impl$1] */
    public ContactsPhonesDao_Impl(ContactsDatabase_Impl contactsDatabase_Impl) {
        this.__db = contactsDatabase_Impl;
    }

    public static /* synthetic */ Object lambda$deleteAllPhone$9(AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("DELETE FROM contacts_phones");
        try {
            lNd998wIqeJCB.iQJlO();
            return null;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Object lambda$deleteDeletedContacts$8(String str, List list, AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB(str);
        try {
            Iterator it2 = list.iterator();
            int i10 = 1;
            while (it2.hasNext()) {
                Integer num = (Integer) it2.next();
                if (num == null) {
                    lNd998wIqeJCB.eImdmIyv(i10);
                } else {
                    lNd998wIqeJCB.sMxPLer(i10, num.intValue());
                }
                i10++;
            }
            lNd998wIqeJCB.iQJlO();
            return null;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ List lambda$getAll$1(AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM contacts_phones");
        try {
            int iZDWsfFRp = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "id");
            int iZDWsfFRp2 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, PaytmDbTables$ContactLogColumns.CONTACT_ID);
            int iZDWsfFRp3 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, HicDZW.KEY_PHONE);
            int iZDWsfFRp4 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sanitisedNumber");
            int iZDWsfFRp5 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isPrimary");
            int iZDWsfFRp6 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "profileSynced");
            int iZDWsfFRp7 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "hasWhatsapp");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                arrayList.add(new ContactPhone((int) lNd998wIqeJCB.getLong(iZDWsfFRp), (int) lNd998wIqeJCB.getLong(iZDWsfFRp2), lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp3), lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp4), ((int) lNd998wIqeJCB.getLong(iZDWsfFRp5)) != 0, (int) lNd998wIqeJCB.getLong(iZDWsfFRp6), (int) lNd998wIqeJCB.getLong(iZDWsfFRp7)));
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ List lambda$getContactNumbers$5(int i10, int i11, AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT contacts_phones.phone FROM contacts_phones WHERE contacts_phones.profileSynced=? LIMIT ? ");
        try {
            lNd998wIqeJCB.sMxPLer(1, i10);
            lNd998wIqeJCB.sMxPLer(2, i11);
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                arrayList.add(lNd998wIqeJCB.isNull(0) ? null : lNd998wIqeJCB.xtQACAHT(0));
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ List lambda$getContactNumbersWithSanitised$6(int i10, int i11, AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT phone, sanitisedNumber FROM contacts_phones WHERE profileSynced=? LIMIT ?");
        try {
            lNd998wIqeJCB.sMxPLer(1, i10);
            lNd998wIqeJCB.sMxPLer(2, i11);
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT = null;
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(0) ? null : lNd998wIqeJCB.xtQACAHT(0);
                if (!lNd998wIqeJCB.isNull(1)) {
                    strXtQACAHT = lNd998wIqeJCB.xtQACAHT(1);
                }
                arrayList.add(new ContactPhoneModel(strXtQACAHT2, strXtQACAHT));
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Integer lambda$getContactsCount$3(AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT COUNT(*) FROM contacts_phones");
        try {
            return Integer.valueOf(lNd998wIqeJCB.iQJlO() ? (int) lNd998wIqeJCB.getLong(0) : 0);
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Long lambda$getContactsCountWithSyncType$4(int i10, AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT COUNT(*) FROM contacts_phones WHERE profileSynced =?");
        try {
            lNd998wIqeJCB.sMxPLer(1, i10);
            return Long.valueOf(lNd998wIqeJCB.iQJlO() ? lNd998wIqeJCB.getLong(0) : 0L);
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ List lambda$getPhone$2(AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT phone FROM contacts_phones");
        try {
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                arrayList.add(lNd998wIqeJCB.isNull(0) ? null : lNd998wIqeJCB.xtQACAHT(0));
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Integer lambda$getSyncedContact$7(AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT COUNT(*) FROM contacts_phones WHERE profileSynced=0");
        try {
            return Integer.valueOf(lNd998wIqeJCB.iQJlO() ? (int) lNd998wIqeJCB.getLong(0) : 0);
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Object lambda$setSanitisedNumber$10(String str, String str2, AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("UPDATE contacts_phones set sanitisedNumber=? WHERE  phone IN (?)");
        try {
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.mdZSo(1, str);
            }
            if (str2 == null) {
                lNd998wIqeJCB.eImdmIyv(2);
            } else {
                lNd998wIqeJCB.mdZSo(2, str2);
            }
            lNd998wIqeJCB.iQJlO();
            lNd998wIqeJCB.close();
            return null;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    public static /* synthetic */ Object lambda$setSyncType$11(String str, int i10, List list, AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB(str);
        try {
            lNd998wIqeJCB.sMxPLer(1, i10);
            Iterator it2 = list.iterator();
            int i11 = 2;
            while (it2.hasNext()) {
                String str2 = (String) it2.next();
                if (str2 == null) {
                    lNd998wIqeJCB.eImdmIyv(i11);
                } else {
                    lNd998wIqeJCB.mdZSo(i11, str2);
                }
                i11++;
            }
            lNd998wIqeJCB.iQJlO();
            return null;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Object lambda$setSyncTypeOfDelta$12(int i10, int i11, AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("UPDATE contacts_phones set profileSynced= ? WHERE contact_id IN (SELECT contacts.id FROM contacts WHERE contacts.syncType in (?))");
        try {
            lNd998wIqeJCB.sMxPLer(1, i10);
            lNd998wIqeJCB.sMxPLer(2, i11);
            lNd998wIqeJCB.iQJlO();
            return null;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Object lambda$updateAllProfileSyncType$13(int i10, AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("UPDATE contacts_phones SET profileSynced = ?");
        try {
            lNd998wIqeJCB.sMxPLer(1, i10);
            lNd998wIqeJCB.iQJlO();
            return null;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    @Override // com.paytm.contactsSdk.database.daos.ContactsPhonesDao
    public final void deleteAllPhone() {
        androidx.room.util.AAnYcst.zDWsfFRp(this.__db, false, true, new Function1() { // from class: S4.RNKsLmd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContactsPhonesDao_Impl.lambda$deleteAllPhone$9((subv8.AAnYcst) obj);
            }
        });
    }

    @Override // com.paytm.contactsSdk.database.daos.ContactsPhonesDao
    public final void deleteDeletedContacts(final List list) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("DELETE FROM contacts_phones WHERE contact_id In (");
        Gyx10a.eszJ2B0a(sb2, list.size());
        sb2.append(")");
        final String string = sb2.toString();
        androidx.room.util.AAnYcst.zDWsfFRp(this.__db, false, true, new Function1() { // from class: S4.AfGFIA
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContactsPhonesDao_Impl.lambda$deleteDeletedContacts$8(string, list, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // com.paytm.contactsSdk.database.daos.ContactsPhonesDao
    public final List getAll() {
        return (List) androidx.room.util.AAnYcst.zDWsfFRp(this.__db, true, false, new Function1() { // from class: S4.GMtmhHQ
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContactsPhonesDao_Impl.lambda$getAll$1((subv8.AAnYcst) obj);
            }
        });
    }

    @Override // com.paytm.contactsSdk.database.daos.ContactsPhonesDao
    public final Cursor getAllContactWithPhone(int i10, int i11) {
        FsJiNjAN fsJiNjANOZ7qYn = FsJiNjAN.oZ7qYn("SELECT contacts.name, contacts.photoUri, contacts_phones.* from contacts_phones Inner Join contacts on contacts_phones.contact_id == contacts.id Order by contacts.name ASC Limit ?,?", 2);
        fsJiNjANOZ7qYn.sMxPLer(1, i11);
        fsJiNjANOZ7qYn.sMxPLer(2, i10);
        this.__db.beginTransaction();
        try {
            Cursor cursorQuery = this.__db.query(fsJiNjANOZ7qYn);
            this.__db.setTransactionSuccessful();
            return cursorQuery;
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.paytm.contactsSdk.database.daos.ContactsPhonesDao
    public final List getContactNumbers(final int i10, final int i11) {
        return (List) androidx.room.util.AAnYcst.zDWsfFRp(this.__db, true, false, new Function1() { // from class: S4.XR9Xco
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContactsPhonesDao_Impl.lambda$getContactNumbers$5(i10, i11, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // com.paytm.contactsSdk.database.daos.ContactsPhonesDao
    public final List getContactNumbersWithSanitised(final int i10, final int i11) {
        return (List) androidx.room.util.AAnYcst.zDWsfFRp(this.__db, true, false, new Function1() { // from class: S4.IMpOqqn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContactsPhonesDao_Impl.lambda$getContactNumbersWithSanitised$6(i10, i11, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // com.paytm.contactsSdk.database.daos.ContactsPhonesDao
    public final int getContactsCount() {
        return ((Integer) androidx.room.util.AAnYcst.zDWsfFRp(this.__db, true, false, new Function1() { // from class: S4.PGzD6265
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContactsPhonesDao_Impl.lambda$getContactsCount$3((subv8.AAnYcst) obj);
            }
        })).intValue();
    }

    @Override // com.paytm.contactsSdk.database.daos.ContactsPhonesDao
    public final long getContactsCountWithSyncType(final int i10) {
        return ((Long) androidx.room.util.AAnYcst.zDWsfFRp(this.__db, true, false, new Function1() { // from class: S4.RkdvoZ
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContactsPhonesDao_Impl.lambda$getContactsCountWithSyncType$4(i10, (subv8.AAnYcst) obj);
            }
        })).longValue();
    }

    @Override // com.paytm.contactsSdk.database.daos.ContactsPhonesDao
    public final List getPhone() {
        return (List) androidx.room.util.AAnYcst.zDWsfFRp(this.__db, true, false, new Function1() { // from class: S4.ZKBAd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContactsPhonesDao_Impl.lambda$getPhone$2((subv8.AAnYcst) obj);
            }
        });
    }

    @Override // com.paytm.contactsSdk.database.daos.ContactsPhonesDao
    public final int getSyncedContact() {
        return ((Integer) androidx.room.util.AAnYcst.zDWsfFRp(this.__db, true, false, new Function1() { // from class: S4.EY5bX
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContactsPhonesDao_Impl.lambda$getSyncedContact$7((subv8.AAnYcst) obj);
            }
        })).intValue();
    }

    @Override // com.paytm.contactsSdk.database.daos.ContactsPhonesDao
    public final void insertAll(final List list) {
        list.getClass();
        androidx.room.util.AAnYcst.zDWsfFRp(this.__db, false, true, new Function1() { // from class: S4.Qq2TyU2J
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.lambda$insertAll$0(list, (subv8.AAnYcst) obj);
            }
        });
    }

    public final /* synthetic */ Object lambda$insertAll$0(List list, AAnYcst aAnYcst) {
        insert(aAnYcst, (Iterable<Object>) list);
        return null;
    }

    @Override // com.paytm.contactsSdk.database.daos.ContactsPhonesDao
    public final void setSanitisedNumber(final String str, final String str2) {
        androidx.room.util.AAnYcst.zDWsfFRp(this.__db, false, true, new Function1() { // from class: S4.ItX6BnZf
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContactsPhonesDao_Impl.lambda$setSanitisedNumber$10(str, str2, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // com.paytm.contactsSdk.database.daos.ContactsPhonesDao
    public final void setSyncType(final int i10, final List list) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("UPDATE contacts_phones set profileSynced= ? WHERE  phone IN (");
        Gyx10a.eszJ2B0a(sb2, list.size());
        sb2.append(")");
        final String string = sb2.toString();
        androidx.room.util.AAnYcst.zDWsfFRp(this.__db, false, true, new Function1() { // from class: S4.LksRT6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContactsPhonesDao_Impl.lambda$setSyncType$11(string, i10, list, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // com.paytm.contactsSdk.database.daos.ContactsPhonesDao
    public final void setSyncTypeOfDelta(final int i10, final int i11) {
        androidx.room.util.AAnYcst.zDWsfFRp(this.__db, false, true, new Function1() { // from class: S4.H8UuVVi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContactsPhonesDao_Impl.lambda$setSyncTypeOfDelta$12(i10, i11, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // com.paytm.contactsSdk.database.daos.ContactsPhonesDao
    public final void updateAllProfileSyncType(final int i10) {
        androidx.room.util.AAnYcst.zDWsfFRp(this.__db, false, true, new Function1() { // from class: S4.AliKj1I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ContactsPhonesDao_Impl.lambda$updateAllProfileSyncType$13(i10, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // com.paytm.contactsSdk.database.daos.ContactsPhonesDao
    public final Cursor getContactsWithPhoneByName(String str) {
        FsJiNjAN fsJiNjANOZ7qYn = FsJiNjAN.oZ7qYn(meAnPBps.uHQMMvLqjy, 1);
        if (str == null) {
            fsJiNjANOZ7qYn.eImdmIyv(1);
        } else {
            fsJiNjANOZ7qYn.mdZSo(1, str);
        }
        this.__db.beginTransaction();
        try {
            Cursor cursorQuery = this.__db.query(fsJiNjANOZ7qYn);
            this.__db.setTransactionSuccessful();
            return cursorQuery;
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.paytm.contactsSdk.database.daos.ContactsPhonesDao
    public final Cursor getAllContactWithPhone() {
        FsJiNjAN fsJiNjANOZ7qYn = FsJiNjAN.oZ7qYn("SELECT contacts.name, contacts.photoUri, contacts_phones.* from contacts_phones Inner Join contacts on contacts_phones.contact_id == contacts.id Order by contacts.name ASC", 0);
        this.__db.beginTransaction();
        try {
            Cursor cursorQuery = this.__db.query(fsJiNjANOZ7qYn);
            this.__db.setTransactionSuccessful();
            return cursorQuery;
        } finally {
            this.__db.endTransaction();
        }
    }
}
