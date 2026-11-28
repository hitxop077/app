package net.one97.paytm.searchv2.storage.db;

import Xm.AAnYcst;
import Xm.GU39Hcg;
import androidx.room.NUIvmoc;
import androidx.room.UvR31Td;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class RecentSearchDatabase_Impl extends RecentSearchDatabase {
    public volatile AAnYcst ivfTYNl;

    @Override // net.one97.paytm.searchv2.storage.db.RecentSearchDatabase
    public AAnYcst bsO5Vo() {
        AAnYcst aAnYcst;
        if (this.ivfTYNl != null) {
            return this.ivfTYNl;
        }
        synchronized (this) {
            try {
                if (this.ivfTYNl == null) {
                    this.ivfTYNl = new GU39Hcg(this);
                }
                aAnYcst = this.ivfTYNl;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return aAnYcst;
    }

    @Override // androidx.room.Qq2TyU2J
    public void clearAllTables() {
        super.performClear(false, "recent_Search_Tbl");
    }

    @Override // androidx.room.Qq2TyU2J
    public NUIvmoc createInvalidationTracker() {
        return new NUIvmoc(this, new HashMap(0), new HashMap(0), "recent_Search_Tbl");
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
        map.put(AAnYcst.class, GU39Hcg.zPJpxWz());
        return map;
    }

    @Override // androidx.room.Qq2TyU2J
    public UvR31Td createOpenDelegate() {
        return new MY3jR(1, "cfd92a6416dd5d33f78f01d4b50015c2", "4071b90293ca1aa3718976cb1a15255d");
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends UvR31Td {
        public MY3jR(int i10, String str, String str2) {
            super(i10, str, str2);
        }

        @Override // androidx.room.UvR31Td
        public void createAllTables(subv8.AAnYcst aAnYcst) {
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS `recent_Search_Tbl` (`id` TEXT NOT NULL, `url` TEXT NOT NULL, `vertical_id` TEXT NOT NULL, `item` TEXT NOT NULL, `timestamp` INTEGER NOT NULL, PRIMARY KEY(`id`))");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'cfd92a6416dd5d33f78f01d4b50015c2')");
        }

        @Override // androidx.room.UvR31Td
        public void dropAllTables(subv8.AAnYcst aAnYcst) {
            subv8.MY3jR.eszJ2B0a(aAnYcst, "DROP TABLE IF EXISTS `recent_Search_Tbl`");
        }

        @Override // androidx.room.UvR31Td
        public void onOpen(subv8.AAnYcst aAnYcst) {
            RecentSearchDatabase_Impl.this.internalInitInvalidationTracker(aAnYcst);
        }

        @Override // androidx.room.UvR31Td
        public void onPreMigrate(subv8.AAnYcst aAnYcst) {
            androidx.room.util.AAnYcst.aXYSYCVY(aAnYcst);
        }

        @Override // androidx.room.UvR31Td
        public UvR31Td.MY3jR onValidateSchema(subv8.AAnYcst aAnYcst) {
            HashMap map = new HashMap(5);
            map.put("id", new androidx.room.util.NUIvmoc.MY3jR("id", SFConstants.TEXT_FORMAT, true, 1, null, 1));
            map.put("url", new androidx.room.util.NUIvmoc.MY3jR("url", SFConstants.TEXT_FORMAT, true, 0, null, 1));
            map.put("vertical_id", new androidx.room.util.NUIvmoc.MY3jR("vertical_id", SFConstants.TEXT_FORMAT, true, 0, null, 1));
            map.put(TooltipItemAddressModel.TYPE_ITEM, new androidx.room.util.NUIvmoc.MY3jR(TooltipItemAddressModel.TYPE_ITEM, SFConstants.TEXT_FORMAT, true, 0, null, 1));
            map.put("timestamp", new androidx.room.util.NUIvmoc.MY3jR("timestamp", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            androidx.room.util.NUIvmoc nUIvmoc = new androidx.room.util.NUIvmoc("recent_Search_Tbl", map, new HashSet(0), new HashSet(0));
            androidx.room.util.NUIvmoc nUIvmocAXYSYCVY = androidx.room.util.NUIvmoc.aXYSYCVY(aAnYcst, "recent_Search_Tbl");
            if (nUIvmoc.equals(nUIvmocAXYSYCVY)) {
                return new UvR31Td.MY3jR(true, null);
            }
            return new UvR31Td.MY3jR(false, "recent_Search_Tbl(net.one97.paytm.searchv2.storage.db.RecentSearch).\n Expected:\n" + nUIvmoc + "\n Found:\n" + nUIvmocAXYSYCVY);
        }

        @Override // androidx.room.UvR31Td
        public void onCreate(subv8.AAnYcst aAnYcst) {
        }

        @Override // androidx.room.UvR31Td
        public void onPostMigrate(subv8.AAnYcst aAnYcst) {
        }
    }
}
