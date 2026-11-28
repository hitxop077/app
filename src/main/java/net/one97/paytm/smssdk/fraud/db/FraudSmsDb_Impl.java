package net.one97.paytm.smssdk.fraud.db;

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
import p423nn.AAnYcst;
import p423nn.JQAVH;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class FraudSmsDb_Impl extends FraudSmsDb {
    public volatile AAnYcst aXYSYCVY;

    @Override // androidx.room.Qq2TyU2J
    public void clearAllTables() {
        super.performClear(false, "FraudSmsTable");
    }

    @Override // androidx.room.Qq2TyU2J
    public NUIvmoc createInvalidationTracker() {
        return new NUIvmoc(this, new HashMap(0), new HashMap(0), "FraudSmsTable");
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
        map.put(AAnYcst.class, JQAVH.yxejkub());
        return map;
    }

    @Override // net.one97.paytm.smssdk.fraud.db.FraudSmsDb
    public AAnYcst rJCQt16() {
        AAnYcst aAnYcst;
        if (this.aXYSYCVY != null) {
            return this.aXYSYCVY;
        }
        synchronized (this) {
            try {
                if (this.aXYSYCVY == null) {
                    this.aXYSYCVY = new JQAVH(this);
                }
                aAnYcst = this.aXYSYCVY;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return aAnYcst;
    }

    @Override // androidx.room.Qq2TyU2J
    public UvR31Td createOpenDelegate() {
        return new MY3jR(1, "feacd10937be336bfe4c67258ceb1407", "e726a583a8f46ede9492c90d8705f861");
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends UvR31Td {
        public MY3jR(int i10, String str, String str2) {
            super(i10, str, str2);
        }

        @Override // androidx.room.UvR31Td
        public void createAllTables(subv8.AAnYcst aAnYcst) {
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS `FraudSmsTable` (`id` INTEGER PRIMARY KEY AUTOINCREMENT, `idDeviceSmsDb` TEXT NOT NULL, `senderId` TEXT NOT NULL, `smsBody` TEXT NOT NULL, `smsTimestamp` INTEGER NOT NULL)");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE UNIQUE INDEX IF NOT EXISTS `index_FraudSmsTable_id` ON `FraudSmsTable` (`id`)");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'feacd10937be336bfe4c67258ceb1407')");
        }

        @Override // androidx.room.UvR31Td
        public void dropAllTables(subv8.AAnYcst aAnYcst) {
            subv8.MY3jR.eszJ2B0a(aAnYcst, "DROP TABLE IF EXISTS `FraudSmsTable`");
        }

        @Override // androidx.room.UvR31Td
        public void onOpen(subv8.AAnYcst aAnYcst) {
            FraudSmsDb_Impl.this.internalInitInvalidationTracker(aAnYcst);
        }

        @Override // androidx.room.UvR31Td
        public void onPreMigrate(subv8.AAnYcst aAnYcst) {
            androidx.room.util.AAnYcst.aXYSYCVY(aAnYcst);
        }

        @Override // androidx.room.UvR31Td
        public UvR31Td.MY3jR onValidateSchema(subv8.AAnYcst aAnYcst) {
            HashMap map = new HashMap(5);
            map.put("id", new androidx.room.util.NUIvmoc.MY3jR("id", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 1, null, 1));
            map.put("idDeviceSmsDb", new androidx.room.util.NUIvmoc.MY3jR("idDeviceSmsDb", SFConstants.TEXT_FORMAT, true, 0, null, 1));
            map.put("senderId", new androidx.room.util.NUIvmoc.MY3jR("senderId", SFConstants.TEXT_FORMAT, true, 0, null, 1));
            map.put("smsBody", new androidx.room.util.NUIvmoc.MY3jR("smsBody", SFConstants.TEXT_FORMAT, true, 0, null, 1));
            map.put("smsTimestamp", new androidx.room.util.NUIvmoc.MY3jR("smsTimestamp", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            HashSet hashSet = new HashSet(0);
            HashSet hashSet2 = new HashSet(1);
            hashSet2.add(new androidx.room.util.NUIvmoc.LNd998w("index_FraudSmsTable_id", true, Arrays.asList("id"), Arrays.asList("ASC")));
            androidx.room.util.NUIvmoc nUIvmoc = new androidx.room.util.NUIvmoc("FraudSmsTable", map, hashSet, hashSet2);
            androidx.room.util.NUIvmoc nUIvmocAXYSYCVY = androidx.room.util.NUIvmoc.aXYSYCVY(aAnYcst, "FraudSmsTable");
            if (nUIvmoc.equals(nUIvmocAXYSYCVY)) {
                return new UvR31Td.MY3jR(true, null);
            }
            return new UvR31Td.MY3jR(false, "FraudSmsTable(net.one97.paytm.smssdk.fraud.db.FraudSms).\n Expected:\n" + nUIvmoc + "\n Found:\n" + nUIvmocAXYSYCVY);
        }

        @Override // androidx.room.UvR31Td
        public void onCreate(subv8.AAnYcst aAnYcst) {
        }

        @Override // androidx.room.UvR31Td
        public void onPostMigrate(subv8.AAnYcst aAnYcst) {
        }
    }
}
