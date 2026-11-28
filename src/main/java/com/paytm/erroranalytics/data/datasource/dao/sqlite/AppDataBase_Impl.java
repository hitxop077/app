package com.paytm.erroranalytics.data.datasource.dao.sqlite;

import androidx.room.UvR31Td;
import androidx.room.util.NUIvmoc;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFConstants;
import p009a5.W7Cnq5;
import p497q7.SFMiYa;
import q202qs6s.PH.pJAFbdR;
import subv8.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class AppDataBase_Impl extends AppDataBase {
    public volatile p009a5.MY3jR aXYSYCVY;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes2.dex */
    public class MY3jR extends UvR31Td {
        public MY3jR(int i10, String str, String str2) {
            super(i10, str, str2);
        }

        @Override // androidx.room.UvR31Td
        public void createAllTables(AAnYcst aAnYcst) {
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS `Event` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `event_type` TEXT, `device_id` TEXT, `customer_id` TEXT, `event_data` TEXT, `filter_dimensions` INTEGER NOT NULL, `longitude` TEXT, `latitude` TEXT, `default_location` INTEGER NOT NULL, `priority` INTEGER NOT NULL, `date_time` INTEGER NOT NULL, `event_log_time` INTEGER NOT NULL, `network_type` TEXT)");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '692760e70ef3b6f8d59328a22c84114b')");
        }

        @Override // androidx.room.UvR31Td
        public void dropAllTables(AAnYcst aAnYcst) {
            subv8.MY3jR.eszJ2B0a(aAnYcst, "DROP TABLE IF EXISTS `Event`");
        }

        @Override // androidx.room.UvR31Td
        public void onOpen(AAnYcst aAnYcst) {
            AppDataBase_Impl.this.internalInitInvalidationTracker(aAnYcst);
        }

        @Override // androidx.room.UvR31Td
        public void onPreMigrate(AAnYcst aAnYcst) {
            androidx.room.util.AAnYcst.aXYSYCVY(aAnYcst);
        }

        @Override // androidx.room.UvR31Td
        public UvR31Td.MY3jR onValidateSchema(AAnYcst aAnYcst) {
            HashMap map = new HashMap(13);
            map.put("id", new NUIvmoc.MY3jR("id", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 1, null, 1));
            map.put(GAUtil.EVENT_TYPE, new NUIvmoc.MY3jR(GAUtil.EVENT_TYPE, SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put("device_id", new NUIvmoc.MY3jR("device_id", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put(SFMiYa.CUSTOMER_ID_KEY, new NUIvmoc.MY3jR(SFMiYa.CUSTOMER_ID_KEY, SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put("event_data", new NUIvmoc.MY3jR("event_data", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put("filter_dimensions", new NUIvmoc.MY3jR("filter_dimensions", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map.put("longitude", new NUIvmoc.MY3jR("longitude", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put(pJAFbdR.WsPoDSbLN, new NUIvmoc.MY3jR(pJAFbdR.WsPoDSbLN, SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put("default_location", new NUIvmoc.MY3jR("default_location", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map.put("priority", new NUIvmoc.MY3jR("priority", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map.put("date_time", new NUIvmoc.MY3jR("date_time", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map.put("event_log_time", new NUIvmoc.MY3jR("event_log_time", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map.put("network_type", new NUIvmoc.MY3jR("network_type", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            NUIvmoc nUIvmoc = new NUIvmoc("Event", map, new HashSet(0), new HashSet(0));
            NUIvmoc nUIvmocAXYSYCVY = NUIvmoc.aXYSYCVY(aAnYcst, "Event");
            if (nUIvmoc.equals(nUIvmocAXYSYCVY)) {
                return new UvR31Td.MY3jR(true, null);
            }
            return new UvR31Td.MY3jR(false, "Event(com.paytm.erroranalytics.models.storemodels.Event).\n Expected:\n" + nUIvmoc + "\n Found:\n" + nUIvmocAXYSYCVY);
        }

        @Override // androidx.room.UvR31Td
        public void onCreate(AAnYcst aAnYcst) {
        }

        @Override // androidx.room.UvR31Td
        public void onPostMigrate(AAnYcst aAnYcst) {
        }
    }

    @Override // androidx.room.Qq2TyU2J
    public void clearAllTables() {
        super.performClear(false, "Event");
    }

    @Override // androidx.room.Qq2TyU2J
    public androidx.room.NUIvmoc createInvalidationTracker() {
        return new androidx.room.NUIvmoc(this, new HashMap(0), new HashMap(0), "Event");
    }

    @Override // androidx.room.Qq2TyU2J
    public List getAutoMigrations(Map map) {
        return new ArrayList();
    }

    @Override // androidx.room.Qq2TyU2J
    public Set getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.Qq2TyU2J
    public Map getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(p009a5.MY3jR.class, W7Cnq5.zPJpxWz());
        return map;
    }

    @Override // com.paytm.erroranalytics.data.datasource.dao.sqlite.AppDataBase
    public p009a5.MY3jR rJCQt16() {
        p009a5.MY3jR mY3jR;
        if (this.aXYSYCVY != null) {
            return this.aXYSYCVY;
        }
        synchronized (this) {
            try {
                if (this.aXYSYCVY == null) {
                    this.aXYSYCVY = new W7Cnq5(this);
                }
                mY3jR = this.aXYSYCVY;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return mY3jR;
    }

    @Override // androidx.room.Qq2TyU2J
    public UvR31Td createOpenDelegate() {
        return new MY3jR(1, "692760e70ef3b6f8d59328a22c84114b", "af6ffb8ec9d5f7df5149c5f45f9c73a6");
    }
}
