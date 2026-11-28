package net.one97.paytm.smssdk.common.dedupe.db;

import androidx.room.NUIvmoc;
import androidx.room.UvR31Td;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.one97.storefront.utils.SFConstants;
import p176fn.GU39Hcg;
import p497q7.SFMiYa;
import subv8.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class RealtimeSmsUploadDb_Impl extends RealtimeSmsUploadDb {
    public volatile p176fn.MY3jR zDWsfFRp;

    @Override // androidx.room.Qq2TyU2J
    public void clearAllTables() {
        super.performClear(false, "RealtimeSmsUploadTable");
    }

    @Override // androidx.room.Qq2TyU2J
    public NUIvmoc createInvalidationTracker() {
        return new NUIvmoc(this, new HashMap(0), new HashMap(0), "RealtimeSmsUploadTable");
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
        map.put(p176fn.MY3jR.class, GU39Hcg.uTIfLNK0());
        return map;
    }

    @Override // net.one97.paytm.smssdk.common.dedupe.db.RealtimeSmsUploadDb
    public p176fn.MY3jR n84TFkA9() {
        p176fn.MY3jR mY3jR;
        if (this.zDWsfFRp != null) {
            return this.zDWsfFRp;
        }
        synchronized (this) {
            try {
                if (this.zDWsfFRp == null) {
                    this.zDWsfFRp = new GU39Hcg(this);
                }
                mY3jR = this.zDWsfFRp;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return mY3jR;
    }

    @Override // androidx.room.Qq2TyU2J
    public UvR31Td createOpenDelegate() {
        return new MY3jR(1, "825647771059aaf98fdc95e37a1ced21", "6ff06568cb2bb7ac8d6130ca93649fa0");
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends UvR31Td {
        public MY3jR(int i10, String str, String str2) {
            super(i10, str, str2);
        }

        @Override // androidx.room.UvR31Td
        public void createAllTables(AAnYcst aAnYcst) {
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS `RealtimeSmsUploadTable` (`smsTimestamp` INTEGER NOT NULL, `smsHash` TEXT NOT NULL, PRIMARY KEY(`smsTimestamp`))");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '825647771059aaf98fdc95e37a1ced21')");
        }

        @Override // androidx.room.UvR31Td
        public void dropAllTables(AAnYcst aAnYcst) {
            subv8.MY3jR.eszJ2B0a(aAnYcst, "DROP TABLE IF EXISTS `RealtimeSmsUploadTable`");
        }

        @Override // androidx.room.UvR31Td
        public void onOpen(AAnYcst aAnYcst) {
            RealtimeSmsUploadDb_Impl.this.internalInitInvalidationTracker(aAnYcst);
        }

        @Override // androidx.room.UvR31Td
        public void onPreMigrate(AAnYcst aAnYcst) {
            androidx.room.util.AAnYcst.aXYSYCVY(aAnYcst);
        }

        @Override // androidx.room.UvR31Td
        public UvR31Td.MY3jR onValidateSchema(AAnYcst aAnYcst) {
            HashMap map = new HashMap(2);
            map.put("smsTimestamp", new androidx.room.util.NUIvmoc.MY3jR("smsTimestamp", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 1, null, 1));
            map.put("smsHash", new androidx.room.util.NUIvmoc.MY3jR("smsHash", SFConstants.TEXT_FORMAT, true, 0, null, 1));
            androidx.room.util.NUIvmoc nUIvmoc = new androidx.room.util.NUIvmoc("RealtimeSmsUploadTable", map, new HashSet(0), new HashSet(0));
            androidx.room.util.NUIvmoc nUIvmocAXYSYCVY = androidx.room.util.NUIvmoc.aXYSYCVY(aAnYcst, "RealtimeSmsUploadTable");
            if (nUIvmoc.equals(nUIvmocAXYSYCVY)) {
                return new UvR31Td.MY3jR(true, null);
            }
            return new UvR31Td.MY3jR(false, "RealtimeSmsUploadTable(net.one97.paytm.smssdk.common.dedupe.db.RealtimeSmsUploadEntity).\n Expected:\n" + nUIvmoc + "\n Found:\n" + nUIvmocAXYSYCVY);
        }

        @Override // androidx.room.UvR31Td
        public void onCreate(AAnYcst aAnYcst) {
        }

        @Override // androidx.room.UvR31Td
        public void onPostMigrate(AAnYcst aAnYcst) {
        }
    }
}
