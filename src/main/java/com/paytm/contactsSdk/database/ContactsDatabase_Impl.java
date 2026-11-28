package com.paytm.contactsSdk.database;

import androidx.room.NUIvmoc;
import androidx.room.O0DWnU;
import androidx.room.UvR31Td;
import com.paytm.contactsSdk.database.daos.ContactsDao;
import com.paytm.contactsSdk.database.daos.ContactsDao_Impl;
import com.paytm.contactsSdk.database.daos.ContactsPhonesDao;
import com.paytm.contactsSdk.database.daos.ContactsPhonesDao_Impl;
import com.paytm.contactsSdk.database.daos.EnrichmentDao;
import com.paytm.contactsSdk.database.daos.EnrichmentDao_Impl;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.one97.paytm.scanner.database.PaytmDbTables$ContactLogColumns;
import net.one97.storefront.utils.SFConstants;
import p497q7.SFMiYa;
import p524r4.HicDZW;
import subv8.AAnYcst;
import subv8.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class ContactsDatabase_Impl extends ContactsDatabase {
    public volatile ContactsDao_Impl _contactsDao;
    public volatile ContactsPhonesDao_Impl _contactsPhonesDao;
    public volatile EnrichmentDao_Impl _enrichmentDao;

    @Override // androidx.room.Qq2TyU2J
    public final void clearAllTables() {
        performClear(false, "contacts", "contacts_phones", "enrichment_data");
    }

    @Override // com.paytm.contactsSdk.database.ContactsDatabase
    public final ContactsDao contactsDao() {
        ContactsDao_Impl contactsDao_Impl;
        if (this._contactsDao != null) {
            return this._contactsDao;
        }
        synchronized (this) {
            try {
                if (this._contactsDao == null) {
                    this._contactsDao = new ContactsDao_Impl(this);
                }
                contactsDao_Impl = this._contactsDao;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return contactsDao_Impl;
    }

    @Override // com.paytm.contactsSdk.database.ContactsDatabase
    public final ContactsPhonesDao contactsPhonesDao() {
        ContactsPhonesDao_Impl contactsPhonesDao_Impl;
        if (this._contactsPhonesDao != null) {
            return this._contactsPhonesDao;
        }
        synchronized (this) {
            try {
                if (this._contactsPhonesDao == null) {
                    this._contactsPhonesDao = new ContactsPhonesDao_Impl(this);
                }
                contactsPhonesDao_Impl = this._contactsPhonesDao;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return contactsPhonesDao_Impl;
    }

    @Override // androidx.room.Qq2TyU2J
    public final NUIvmoc createInvalidationTracker() {
        return new NUIvmoc(this, new HashMap(0), new HashMap(0), "contacts", "contacts_phones", "enrichment_data");
    }

    @Override // androidx.room.Qq2TyU2J
    public final O0DWnU createOpenDelegate() {
        return new UvR31Td() { // from class: com.paytm.contactsSdk.database.ContactsDatabase_Impl.1
            @Override // androidx.room.UvR31Td
            public final void createAllTables(AAnYcst aAnYcst) {
                MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS `contacts` (`id` INTEGER NOT NULL, `name` TEXT NOT NULL, `starred` INTEGER NOT NULL, `syncType` INTEGER NOT NULL, `initials` TEXT NOT NULL, `nameBgColor` TEXT NOT NULL, `photoUri` TEXT, PRIMARY KEY(`id`))");
                MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS `contacts_phones` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `contact_id` INTEGER NOT NULL, `phone` TEXT NOT NULL, `sanitisedNumber` TEXT, `isPrimary` INTEGER NOT NULL, `profileSynced` INTEGER NOT NULL, `hasWhatsapp` INTEGER NOT NULL)");
                MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS `enrichment_data` (`phoneNumber` TEXT NOT NULL, `enrichmentBitCodeCol_0` INTEGER NOT NULL, `enrichmentBitCodeCol_1` INTEGER NOT NULL, `enrichmentBitCodeCol_2` INTEGER NOT NULL, `enrichmentBitCodeCol_3` INTEGER NOT NULL, `featureJson` TEXT, PRIMARY KEY(`phoneNumber`))");
                MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                MY3jR.eszJ2B0a(aAnYcst, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '073c4096253d3117a8f059f124313860')");
            }

            @Override // androidx.room.UvR31Td
            public final void dropAllTables(AAnYcst aAnYcst) {
                MY3jR.eszJ2B0a(aAnYcst, "DROP TABLE IF EXISTS `contacts`");
                MY3jR.eszJ2B0a(aAnYcst, "DROP TABLE IF EXISTS `contacts_phones`");
                MY3jR.eszJ2B0a(aAnYcst, "DROP TABLE IF EXISTS `enrichment_data`");
            }

            @Override // androidx.room.UvR31Td
            public final void onOpen(AAnYcst aAnYcst) {
                ContactsDatabase_Impl.this.internalInitInvalidationTracker(aAnYcst);
            }

            @Override // androidx.room.UvR31Td
            public final void onPreMigrate(AAnYcst aAnYcst) {
                androidx.room.util.AAnYcst.aXYSYCVY(aAnYcst);
            }

            @Override // androidx.room.UvR31Td
            public final UvR31Td.MY3jR onValidateSchema(AAnYcst aAnYcst) {
                HashMap map = new HashMap(7);
                map.put("id", new androidx.room.util.NUIvmoc.MY3jR("id", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 1, null, 1));
                map.put("name", new androidx.room.util.NUIvmoc.MY3jR("name", SFConstants.TEXT_FORMAT, true, 0, null, 1));
                map.put("starred", new androidx.room.util.NUIvmoc.MY3jR("starred", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
                map.put("syncType", new androidx.room.util.NUIvmoc.MY3jR("syncType", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
                map.put("initials", new androidx.room.util.NUIvmoc.MY3jR("initials", SFConstants.TEXT_FORMAT, true, 0, null, 1));
                map.put("nameBgColor", new androidx.room.util.NUIvmoc.MY3jR("nameBgColor", SFConstants.TEXT_FORMAT, true, 0, null, 1));
                map.put("photoUri", new androidx.room.util.NUIvmoc.MY3jR("photoUri", SFConstants.TEXT_FORMAT, false, 0, null, 1));
                androidx.room.util.NUIvmoc nUIvmoc = new androidx.room.util.NUIvmoc("contacts", map, new HashSet(0), new HashSet(0));
                androidx.room.util.NUIvmoc nUIvmocAXYSYCVY = androidx.room.util.NUIvmoc.aXYSYCVY(aAnYcst, "contacts");
                if (!nUIvmoc.equals(nUIvmocAXYSYCVY)) {
                    return new UvR31Td.MY3jR(false, "contacts(com.paytm.contactsSdk.models.Contact).\n Expected:\n" + nUIvmoc + "\n Found:\n" + nUIvmocAXYSYCVY);
                }
                HashMap map2 = new HashMap(7);
                map2.put("id", new androidx.room.util.NUIvmoc.MY3jR("id", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 1, null, 1));
                map2.put(PaytmDbTables$ContactLogColumns.CONTACT_ID, new androidx.room.util.NUIvmoc.MY3jR(PaytmDbTables$ContactLogColumns.CONTACT_ID, SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
                map2.put(HicDZW.KEY_PHONE, new androidx.room.util.NUIvmoc.MY3jR(HicDZW.KEY_PHONE, SFConstants.TEXT_FORMAT, true, 0, null, 1));
                map2.put("sanitisedNumber", new androidx.room.util.NUIvmoc.MY3jR("sanitisedNumber", SFConstants.TEXT_FORMAT, false, 0, null, 1));
                map2.put("isPrimary", new androidx.room.util.NUIvmoc.MY3jR("isPrimary", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
                map2.put("profileSynced", new androidx.room.util.NUIvmoc.MY3jR("profileSynced", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
                map2.put("hasWhatsapp", new androidx.room.util.NUIvmoc.MY3jR("hasWhatsapp", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
                androidx.room.util.NUIvmoc nUIvmoc2 = new androidx.room.util.NUIvmoc("contacts_phones", map2, new HashSet(0), new HashSet(0));
                androidx.room.util.NUIvmoc nUIvmocAXYSYCVY2 = androidx.room.util.NUIvmoc.aXYSYCVY(aAnYcst, "contacts_phones");
                if (!nUIvmoc2.equals(nUIvmocAXYSYCVY2)) {
                    return new UvR31Td.MY3jR(false, "contacts_phones(com.paytm.contactsSdk.models.ContactPhone).\n Expected:\n" + nUIvmoc2 + "\n Found:\n" + nUIvmocAXYSYCVY2);
                }
                HashMap map3 = new HashMap(6);
                map3.put("phoneNumber", new androidx.room.util.NUIvmoc.MY3jR("phoneNumber", SFConstants.TEXT_FORMAT, true, 1, null, 1));
                map3.put("enrichmentBitCodeCol_0", new androidx.room.util.NUIvmoc.MY3jR("enrichmentBitCodeCol_0", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
                map3.put("enrichmentBitCodeCol_1", new androidx.room.util.NUIvmoc.MY3jR("enrichmentBitCodeCol_1", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
                map3.put("enrichmentBitCodeCol_2", new androidx.room.util.NUIvmoc.MY3jR("enrichmentBitCodeCol_2", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
                map3.put("enrichmentBitCodeCol_3", new androidx.room.util.NUIvmoc.MY3jR("enrichmentBitCodeCol_3", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
                map3.put("featureJson", new androidx.room.util.NUIvmoc.MY3jR("featureJson", SFConstants.TEXT_FORMAT, false, 0, null, 1));
                androidx.room.util.NUIvmoc nUIvmoc3 = new androidx.room.util.NUIvmoc("enrichment_data", map3, new HashSet(0), new HashSet(0));
                androidx.room.util.NUIvmoc nUIvmocAXYSYCVY3 = androidx.room.util.NUIvmoc.aXYSYCVY(aAnYcst, "enrichment_data");
                if (nUIvmoc3.equals(nUIvmocAXYSYCVY3)) {
                    return new UvR31Td.MY3jR(true, null);
                }
                return new UvR31Td.MY3jR(false, "enrichment_data(com.paytm.contactsSdk.models.EnrichmentData).\n Expected:\n" + nUIvmoc3 + "\n Found:\n" + nUIvmocAXYSYCVY3);
            }

            @Override // androidx.room.UvR31Td
            public final void onCreate(AAnYcst aAnYcst) {
            }

            @Override // androidx.room.UvR31Td
            public final void onPostMigrate(AAnYcst aAnYcst) {
            }
        };
    }

    @Override // com.paytm.contactsSdk.database.ContactsDatabase
    public final EnrichmentDao enrichmentDao() {
        EnrichmentDao_Impl enrichmentDao_Impl;
        if (this._enrichmentDao != null) {
            return this._enrichmentDao;
        }
        synchronized (this) {
            try {
                if (this._enrichmentDao == null) {
                    this._enrichmentDao = new EnrichmentDao_Impl(this);
                }
                enrichmentDao_Impl = this._enrichmentDao;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return enrichmentDao_Impl;
    }

    @Override // androidx.room.Qq2TyU2J
    public final List getAutoMigrations(Map map) {
        return new ArrayList();
    }

    @Override // androidx.room.Qq2TyU2J
    public final Set getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.Qq2TyU2J
    public final Map getRequiredTypeConverters() {
        HashMap map = new HashMap();
        List list = Collections.EMPTY_LIST;
        map.put(ContactsDao.class, list);
        map.put(ContactsPhonesDao.class, list);
        map.put(EnrichmentDao.class, list);
        return map;
    }
}
