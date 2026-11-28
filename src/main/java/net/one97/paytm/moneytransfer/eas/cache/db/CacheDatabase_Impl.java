package net.one97.paytm.moneytransfer.eas.cache.db;

import Se.GU39Hcg;
import androidx.room.NUIvmoc;
import androidx.room.UvR31Td;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.one97.storefront.utils.SFConstants;
import p184g0.JD.AKXHYEfN;
import p497q7.SFMiYa;
import subv8.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class CacheDatabase_Impl extends CacheDatabase {
    public volatile Se.MY3jR eLbhX59K;

    @Override // androidx.room.Qq2TyU2J
    public void clearAllTables() {
        super.performClear(false, "cache_table");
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
        map.put(Se.MY3jR.class, GU39Hcg.uTIfLNK0());
        return map;
    }

    @Override // net.one97.paytm.moneytransfer.eas.cache.db.CacheDatabase
    public Se.MY3jR rtsRj() {
        Se.MY3jR mY3jR;
        if (this.eLbhX59K != null) {
            return this.eLbhX59K;
        }
        synchronized (this) {
            try {
                if (this.eLbhX59K == null) {
                    this.eLbhX59K = new GU39Hcg(this);
                }
                mY3jR = this.eLbhX59K;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return mY3jR;
    }

    @Override // androidx.room.Qq2TyU2J
    public NUIvmoc createInvalidationTracker() {
        return new NUIvmoc(this, new HashMap(0), new HashMap(0), AKXHYEfN.InNMQz);
    }

    @Override // androidx.room.Qq2TyU2J
    public UvR31Td createOpenDelegate() {
        return new MY3jR(2, "35426ead759f583be7700dbbfaf6d89f", "f5ff499c1da76bdb4183980297286dcf");
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends UvR31Td {
        public MY3jR(int i10, String str, String str2) {
            super(i10, str, str2);
        }

        @Override // androidx.room.UvR31Td
        public void createAllTables(AAnYcst aAnYcst) {
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS `cache_table` (`vpa` TEXT NOT NULL, `name` TEXT, `verified_name` TEXT, `mid` TEXT, `mcc` TEXT, `last_updated` TEXT, `is_verified_merchant` INTEGER, PRIMARY KEY(`vpa`))");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE UNIQUE INDEX IF NOT EXISTS `index_cache_table_vpa` ON `cache_table` (`vpa`)");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '35426ead759f583be7700dbbfaf6d89f')");
        }

        @Override // androidx.room.UvR31Td
        public void dropAllTables(AAnYcst aAnYcst) {
            subv8.MY3jR.eszJ2B0a(aAnYcst, "DROP TABLE IF EXISTS `cache_table`");
        }

        @Override // androidx.room.UvR31Td
        public void onOpen(AAnYcst aAnYcst) {
            CacheDatabase_Impl.this.internalInitInvalidationTracker(aAnYcst);
        }

        @Override // androidx.room.UvR31Td
        public void onPreMigrate(AAnYcst aAnYcst) {
            androidx.room.util.AAnYcst.aXYSYCVY(aAnYcst);
        }

        @Override // androidx.room.UvR31Td
        public UvR31Td.MY3jR onValidateSchema(AAnYcst aAnYcst) {
            HashMap map = new HashMap(7);
            map.put("vpa", new androidx.room.util.NUIvmoc.MY3jR("vpa", SFConstants.TEXT_FORMAT, true, 1, null, 1));
            map.put("name", new androidx.room.util.NUIvmoc.MY3jR("name", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put("verified_name", new androidx.room.util.NUIvmoc.MY3jR("verified_name", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put("mid", new androidx.room.util.NUIvmoc.MY3jR("mid", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put("mcc", new androidx.room.util.NUIvmoc.MY3jR("mcc", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put("last_updated", new androidx.room.util.NUIvmoc.MY3jR("last_updated", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put("is_verified_merchant", new androidx.room.util.NUIvmoc.MY3jR("is_verified_merchant", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            HashSet hashSet = new HashSet(0);
            HashSet hashSet2 = new HashSet(1);
            hashSet2.add(new androidx.room.util.NUIvmoc.LNd998w("index_cache_table_vpa", true, Arrays.asList("vpa"), Arrays.asList("ASC")));
            androidx.room.util.NUIvmoc nUIvmoc = new androidx.room.util.NUIvmoc("cache_table", map, hashSet, hashSet2);
            androidx.room.util.NUIvmoc nUIvmocAXYSYCVY = androidx.room.util.NUIvmoc.aXYSYCVY(aAnYcst, "cache_table");
            if (nUIvmoc.equals(nUIvmocAXYSYCVY)) {
                return new UvR31Td.MY3jR(true, null);
            }
            return new UvR31Td.MY3jR(false, "cache_table(net.one97.paytm.moneytransfer.eas.cache.entity.CacheModel).\n Expected:\n" + nUIvmoc + "\n Found:\n" + nUIvmocAXYSYCVY);
        }

        @Override // androidx.room.UvR31Td
        public void onCreate(AAnYcst aAnYcst) {
        }

        @Override // androidx.room.UvR31Td
        public void onPostMigrate(AAnYcst aAnYcst) {
        }
    }
}
