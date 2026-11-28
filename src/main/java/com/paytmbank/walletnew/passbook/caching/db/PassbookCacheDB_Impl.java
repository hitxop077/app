package com.paytmbank.walletnew.passbook.caching.db;

import androidx.room.NUIvmoc;
import androidx.room.UvR31Td;
import com.paytmbank.walletnew.CpZ3BeBD;
import com.paytmbank.walletnew.Dg0JMfW;
import com.paytmbank.walletnew.G1UTTM;
import com.paytmbank.walletnew.SDBZv;
import com.paytmbank.walletnew.SSPc851;
import com.paytmbank.walletnew.WLBae6;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;
import net.one97.storefront.utils.SFConstants;
import p497q7.SFMiYa;
import subv8.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class PassbookCacheDB_Impl extends PassbookCacheDB {
    public volatile CpZ3BeBD zDWsfFRp;

    @Override // androidx.room.Qq2TyU2J
    public void clearAllTables() {
        super.performClear(false, "PassbookCache", "SearchSuggestionsCache", "WalletSearchCache");
    }

    @Override // androidx.room.Qq2TyU2J
    public NUIvmoc createInvalidationTracker() {
        return new NUIvmoc(this, new HashMap(0), new HashMap(0), "PassbookCache", "SearchSuggestionsCache", "WalletSearchCache");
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
        map.put(CpZ3BeBD.class, G1UTTM.ivfTYNl());
        map.put(Dg0JMfW.class, SDBZv.eszJ2B0a());
        map.put(SSPc851.class, WLBae6.eszJ2B0a());
        return map;
    }

    @Override // com.paytmbank.walletnew.passbook.caching.db.PassbookCacheDB
    public CpZ3BeBD n84TFkA9() {
        CpZ3BeBD cpZ3BeBD;
        if (this.zDWsfFRp != null) {
            return this.zDWsfFRp;
        }
        synchronized (this) {
            try {
                if (this.zDWsfFRp == null) {
                    this.zDWsfFRp = new G1UTTM(this);
                }
                cpZ3BeBD = this.zDWsfFRp;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return cpZ3BeBD;
    }

    @Override // androidx.room.Qq2TyU2J
    public UvR31Td createOpenDelegate() {
        return new MY3jR(1, "d37aee578de177d752575c7e174755c2", "7d34be4c903c4cb391d13886ff2e66be");
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends UvR31Td {
        public MY3jR(int i10, String str, String str2) {
            super(i10, str, str2);
        }

        @Override // androidx.room.UvR31Td
        public void createAllTables(AAnYcst aAnYcst) {
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS `PassbookCache` (`id` INTEGER PRIMARY KEY AUTOINCREMENT, `request_type` TEXT NOT NULL, `request_url` TEXT NOT NULL, `query_params` TEXT, `header` TEXT, `body_data` TEXT, `response` TEXT NOT NULL, `last_request_time` INTEGER NOT NULL, `max_age` INTEGER NOT NULL, `hit_count` INTEGER NOT NULL)");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE UNIQUE INDEX IF NOT EXISTS `index_PassbookCache_request_type_request_url_body_data` ON `PassbookCache` (`request_type`, `request_url`, `body_data`)");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS `SearchSuggestionsCache` (`searchQueryName` TEXT NOT NULL, `searchQueryDate` INTEGER NOT NULL, `isFromAutoComplete` INTEGER NOT NULL, `phoneNumber` TEXT, `searchFields` TEXT, PRIMARY KEY(`searchQueryName`))");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS `WalletSearchCache` (`searchQueryName` TEXT NOT NULL, `searchQueryDate` INTEGER NOT NULL, `isFromAutoComplete` INTEGER NOT NULL, `phoneNumber` TEXT, `searchFields` TEXT, PRIMARY KEY(`searchQueryName`))");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'd37aee578de177d752575c7e174755c2')");
        }

        @Override // androidx.room.UvR31Td
        public void dropAllTables(AAnYcst aAnYcst) {
            subv8.MY3jR.eszJ2B0a(aAnYcst, "DROP TABLE IF EXISTS `PassbookCache`");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "DROP TABLE IF EXISTS `SearchSuggestionsCache`");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "DROP TABLE IF EXISTS `WalletSearchCache`");
        }

        @Override // androidx.room.UvR31Td
        public void onOpen(AAnYcst aAnYcst) {
            PassbookCacheDB_Impl.this.internalInitInvalidationTracker(aAnYcst);
        }

        @Override // androidx.room.UvR31Td
        public void onPreMigrate(AAnYcst aAnYcst) {
            androidx.room.util.AAnYcst.aXYSYCVY(aAnYcst);
        }

        @Override // androidx.room.UvR31Td
        public UvR31Td.MY3jR onValidateSchema(AAnYcst aAnYcst) {
            HashMap map = new HashMap(10);
            map.put("id", new androidx.room.util.NUIvmoc.MY3jR("id", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 1, null, 1));
            map.put("request_type", new androidx.room.util.NUIvmoc.MY3jR("request_type", SFConstants.TEXT_FORMAT, true, 0, null, 1));
            map.put("request_url", new androidx.room.util.NUIvmoc.MY3jR("request_url", SFConstants.TEXT_FORMAT, true, 0, null, 1));
            map.put("query_params", new androidx.room.util.NUIvmoc.MY3jR("query_params", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put(SFAsyncDataSourceManager.DESTINATION_HEADER, new androidx.room.util.NUIvmoc.MY3jR(SFAsyncDataSourceManager.DESTINATION_HEADER, SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put("body_data", new androidx.room.util.NUIvmoc.MY3jR("body_data", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put("response", new androidx.room.util.NUIvmoc.MY3jR("response", SFConstants.TEXT_FORMAT, true, 0, null, 1));
            map.put("last_request_time", new androidx.room.util.NUIvmoc.MY3jR("last_request_time", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map.put("max_age", new androidx.room.util.NUIvmoc.MY3jR("max_age", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map.put("hit_count", new androidx.room.util.NUIvmoc.MY3jR("hit_count", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            HashSet hashSet = new HashSet(0);
            HashSet hashSet2 = new HashSet(1);
            hashSet2.add(new androidx.room.util.NUIvmoc.LNd998w("index_PassbookCache_request_type_request_url_body_data", true, Arrays.asList("request_type", "request_url", "body_data"), Arrays.asList("ASC", "ASC", "ASC")));
            androidx.room.util.NUIvmoc nUIvmoc = new androidx.room.util.NUIvmoc("PassbookCache", map, hashSet, hashSet2);
            androidx.room.util.NUIvmoc nUIvmocAXYSYCVY = androidx.room.util.NUIvmoc.aXYSYCVY(aAnYcst, "PassbookCache");
            if (!nUIvmoc.equals(nUIvmocAXYSYCVY)) {
                return new UvR31Td.MY3jR(false, "PassbookCache(com.paytmbank.walletnew.passbook.caching.db.PassbookCache).\n Expected:\n" + nUIvmoc + "\n Found:\n" + nUIvmocAXYSYCVY);
            }
            HashMap map2 = new HashMap(5);
            map2.put("searchQueryName", new androidx.room.util.NUIvmoc.MY3jR("searchQueryName", SFConstants.TEXT_FORMAT, true, 1, null, 1));
            map2.put("searchQueryDate", new androidx.room.util.NUIvmoc.MY3jR("searchQueryDate", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map2.put("isFromAutoComplete", new androidx.room.util.NUIvmoc.MY3jR("isFromAutoComplete", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map2.put("phoneNumber", new androidx.room.util.NUIvmoc.MY3jR("phoneNumber", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map2.put("searchFields", new androidx.room.util.NUIvmoc.MY3jR("searchFields", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            androidx.room.util.NUIvmoc nUIvmoc2 = new androidx.room.util.NUIvmoc("SearchSuggestionsCache", map2, new HashSet(0), new HashSet(0));
            androidx.room.util.NUIvmoc nUIvmocAXYSYCVY2 = androidx.room.util.NUIvmoc.aXYSYCVY(aAnYcst, "SearchSuggestionsCache");
            if (!nUIvmoc2.equals(nUIvmocAXYSYCVY2)) {
                return new UvR31Td.MY3jR(false, "SearchSuggestionsCache(com.paytmbank.walletnew.passbook.caching.db.searchSuggestions.SearchSuggestionsCache).\n Expected:\n" + nUIvmoc2 + "\n Found:\n" + nUIvmocAXYSYCVY2);
            }
            HashMap map3 = new HashMap(5);
            map3.put("searchQueryName", new androidx.room.util.NUIvmoc.MY3jR("searchQueryName", SFConstants.TEXT_FORMAT, true, 1, null, 1));
            map3.put("searchQueryDate", new androidx.room.util.NUIvmoc.MY3jR("searchQueryDate", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map3.put("isFromAutoComplete", new androidx.room.util.NUIvmoc.MY3jR("isFromAutoComplete", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map3.put("phoneNumber", new androidx.room.util.NUIvmoc.MY3jR("phoneNumber", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("searchFields", new androidx.room.util.NUIvmoc.MY3jR("searchFields", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            androidx.room.util.NUIvmoc nUIvmoc3 = new androidx.room.util.NUIvmoc("WalletSearchCache", map3, new HashSet(0), new HashSet(0));
            androidx.room.util.NUIvmoc nUIvmocAXYSYCVY3 = androidx.room.util.NUIvmoc.aXYSYCVY(aAnYcst, "WalletSearchCache");
            if (nUIvmoc3.equals(nUIvmocAXYSYCVY3)) {
                return new UvR31Td.MY3jR(true, null);
            }
            return new UvR31Td.MY3jR(false, "WalletSearchCache(com.paytmbank.walletnew.passbook.caching.db.walletsearchsuggestion.WalletSearchCache).\n Expected:\n" + nUIvmoc3 + "\n Found:\n" + nUIvmocAXYSYCVY3);
        }

        @Override // androidx.room.UvR31Td
        public void onCreate(AAnYcst aAnYcst) {
        }

        @Override // androidx.room.UvR31Td
        public void onPostMigrate(AAnYcst aAnYcst) {
        }
    }
}
