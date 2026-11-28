package net.one97.paytm.appManager.storage.db;

import Yb.Lx1jI;
import androidx.room.UvR31Td;
import androidx.room.util.NUIvmoc;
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
/* JADX INFO: loaded from: classes6.dex */
public final class AppManagerDb_Impl extends AppManagerDb {
    public volatile Yb.MY3jR aXYSYCVY;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes2.dex */
    public class MY3jR extends UvR31Td {
        public MY3jR(int i10, String str, String str2) {
            super(i10, str, str2);
        }

        @Override // androidx.room.UvR31Td
        public void createAllTables(AAnYcst aAnYcst) {
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS `ItemTable` (`id` INTEGER PRIMARY KEY AUTOINCREMENT, `keyValue` TEXT NOT NULL, `value` TEXT NOT NULL)");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE UNIQUE INDEX IF NOT EXISTS `index_ItemTable_keyValue` ON `ItemTable` (`keyValue`)");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'a79c0e6f4c425839ac3907924b057169')");
        }

        @Override // androidx.room.UvR31Td
        public void dropAllTables(AAnYcst aAnYcst) {
            subv8.MY3jR.eszJ2B0a(aAnYcst, "DROP TABLE IF EXISTS `ItemTable`");
        }

        @Override // androidx.room.UvR31Td
        public void onOpen(AAnYcst aAnYcst) {
            AppManagerDb_Impl.this.internalInitInvalidationTracker(aAnYcst);
        }

        @Override // androidx.room.UvR31Td
        public void onPreMigrate(AAnYcst aAnYcst) {
            androidx.room.util.AAnYcst.aXYSYCVY(aAnYcst);
        }

        @Override // androidx.room.UvR31Td
        public UvR31Td.MY3jR onValidateSchema(AAnYcst aAnYcst) {
            HashMap map = new HashMap(3);
            map.put(AKXHYEfN.enOmocXZIgZQxpB, new NUIvmoc.MY3jR(AKXHYEfN.enOmocXZIgZQxpB, SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 1, null, 1));
            map.put("keyValue", new NUIvmoc.MY3jR("keyValue", SFConstants.TEXT_FORMAT, true, 0, null, 1));
            map.put("value", new NUIvmoc.MY3jR("value", SFConstants.TEXT_FORMAT, true, 0, null, 1));
            HashSet hashSet = new HashSet(0);
            HashSet hashSet2 = new HashSet(1);
            hashSet2.add(new NUIvmoc.LNd998w("index_ItemTable_keyValue", true, Arrays.asList("keyValue"), Arrays.asList("ASC")));
            NUIvmoc nUIvmoc = new NUIvmoc("ItemTable", map, hashSet, hashSet2);
            NUIvmoc nUIvmocAXYSYCVY = NUIvmoc.aXYSYCVY(aAnYcst, "ItemTable");
            if (nUIvmoc.equals(nUIvmocAXYSYCVY)) {
                return new UvR31Td.MY3jR(true, null);
            }
            return new UvR31Td.MY3jR(false, "ItemTable(net.one97.paytm.appManager.storage.db.ItemTable).\n Expected:\n" + nUIvmoc + "\n Found:\n" + nUIvmocAXYSYCVY);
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
        super.performClear(false, "ItemTable");
    }

    @Override // androidx.room.Qq2TyU2J
    public androidx.room.NUIvmoc createInvalidationTracker() {
        return new androidx.room.NUIvmoc(this, new HashMap(0), new HashMap(0), "ItemTable");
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
        map.put(Yb.MY3jR.class, Lx1jI.jAM6dcNA());
        return map;
    }

    @Override // net.one97.paytm.appManager.storage.db.AppManagerDb
    public Yb.MY3jR rJCQt16() {
        Yb.MY3jR mY3jR;
        if (this.aXYSYCVY != null) {
            return this.aXYSYCVY;
        }
        synchronized (this) {
            try {
                if (this.aXYSYCVY == null) {
                    this.aXYSYCVY = new Lx1jI(this);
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
        return new MY3jR(1, "a79c0e6f4c425839ac3907924b057169", "c0faba9c81838024000dc6486e955bb9");
    }
}
