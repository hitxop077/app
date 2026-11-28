package com.paytm.paicommon.data;

import androidx.room.NUIvmoc;
import androidx.room.UvR31Td;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.one97.storefront.utils.SFConstants;
import p282j6.LNd998w;
import p282j6.Lx1jI;
import p497q7.SFMiYa;
import subv8.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class SignalAppDataBase_Impl extends SignalAppDataBase {
    public volatile LNd998w aXYSYCVY;

    @Override // androidx.room.Qq2TyU2J
    public void clearAllTables() {
        super.performClear(false, "SignalEventDb");
    }

    @Override // androidx.room.Qq2TyU2J
    public NUIvmoc createInvalidationTracker() {
        return new NUIvmoc(this, new HashMap(0), new HashMap(0), "SignalEventDb");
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
        map.put(LNd998w.class, Lx1jI.q1ORKN());
        return map;
    }

    @Override // com.paytm.paicommon.data.SignalAppDataBase
    public LNd998w rJCQt16() {
        LNd998w lNd998w;
        if (this.aXYSYCVY != null) {
            return this.aXYSYCVY;
        }
        synchronized (this) {
            try {
                if (this.aXYSYCVY == null) {
                    this.aXYSYCVY = new Lx1jI(this);
                }
                lNd998w = this.aXYSYCVY;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return lNd998w;
    }

    @Override // androidx.room.Qq2TyU2J
    public UvR31Td createOpenDelegate() {
        return new MY3jR(1, "b29664aa02512d0f75103f819f5e0917", "9514a25b06037df9d02c1dc6983f119a");
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends UvR31Td {
        public MY3jR(int i10, String str, String str2) {
            super(i10, str, str2);
        }

        @Override // androidx.room.UvR31Td
        public void createAllTables(AAnYcst aAnYcst) {
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS `SignalEventDb` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `priority` INTEGER, `deviceDateTime` INTEGER, `signalEvent` TEXT)");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'b29664aa02512d0f75103f819f5e0917')");
        }

        @Override // androidx.room.UvR31Td
        public void dropAllTables(AAnYcst aAnYcst) {
            subv8.MY3jR.eszJ2B0a(aAnYcst, "DROP TABLE IF EXISTS `SignalEventDb`");
        }

        @Override // androidx.room.UvR31Td
        public void onOpen(AAnYcst aAnYcst) {
            SignalAppDataBase_Impl.this.internalInitInvalidationTracker(aAnYcst);
        }

        @Override // androidx.room.UvR31Td
        public void onPreMigrate(AAnYcst aAnYcst) {
            androidx.room.util.AAnYcst.aXYSYCVY(aAnYcst);
        }

        @Override // androidx.room.UvR31Td
        public UvR31Td.MY3jR onValidateSchema(AAnYcst aAnYcst) {
            HashMap map = new HashMap(4);
            map.put("id", new androidx.room.util.NUIvmoc.MY3jR("id", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 1, null, 1));
            map.put("priority", new androidx.room.util.NUIvmoc.MY3jR("priority", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map.put("deviceDateTime", new androidx.room.util.NUIvmoc.MY3jR("deviceDateTime", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map.put("signalEvent", new androidx.room.util.NUIvmoc.MY3jR("signalEvent", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            androidx.room.util.NUIvmoc nUIvmoc = new androidx.room.util.NUIvmoc("SignalEventDb", map, new HashSet(0), new HashSet(0));
            androidx.room.util.NUIvmoc nUIvmocAXYSYCVY = androidx.room.util.NUIvmoc.aXYSYCVY(aAnYcst, "SignalEventDb");
            if (nUIvmoc.equals(nUIvmocAXYSYCVY)) {
                return new UvR31Td.MY3jR(true, null);
            }
            return new UvR31Td.MY3jR(false, "SignalEventDb(com.paytm.paicommon.models.SignalEventDb).\n Expected:\n" + nUIvmoc + "\n Found:\n" + nUIvmocAXYSYCVY);
        }

        @Override // androidx.room.UvR31Td
        public void onCreate(AAnYcst aAnYcst) {
        }

        @Override // androidx.room.UvR31Td
        public void onPostMigrate(AAnYcst aAnYcst) {
        }
    }
}
