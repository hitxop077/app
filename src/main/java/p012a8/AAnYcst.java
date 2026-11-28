package p012a8;

import androidx.room.UvR31Td;
import androidx.room.util.NUIvmoc;
import com.paytmbank.commontools.appmanager.api.local.db.BankAppManagerDatabase_Impl;
import java.util.HashMap;
import java.util.HashSet;
import net.one97.storefront.utils.SFConstants;
import subv8.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AAnYcst extends UvR31Td {
    public final /* synthetic */ BankAppManagerDatabase_Impl eszJ2B0a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AAnYcst(BankAppManagerDatabase_Impl bankAppManagerDatabase_Impl) {
        super(1, "9edd4c1e852ea48db5cb75c04e8cfac4", "ff46cd0e77805b2e84fa559b22b8af25");
        this.eszJ2B0a = bankAppManagerDatabase_Impl;
    }

    @Override // androidx.room.UvR31Td
    public final void createAllTables(subv8.AAnYcst aAnYcst) {
        MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS `bankAppManagerTable` (`key` TEXT NOT NULL, `value` TEXT NOT NULL, PRIMARY KEY(`key`))");
        MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        MY3jR.eszJ2B0a(aAnYcst, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '9edd4c1e852ea48db5cb75c04e8cfac4')");
    }

    @Override // androidx.room.UvR31Td
    public final void dropAllTables(subv8.AAnYcst aAnYcst) {
        MY3jR.eszJ2B0a(aAnYcst, "DROP TABLE IF EXISTS `bankAppManagerTable`");
    }

    @Override // androidx.room.UvR31Td
    public final void onOpen(subv8.AAnYcst aAnYcst) {
        this.eszJ2B0a.internalInitInvalidationTracker(aAnYcst);
    }

    @Override // androidx.room.UvR31Td
    public final void onPreMigrate(subv8.AAnYcst aAnYcst) {
        androidx.room.util.AAnYcst.aXYSYCVY(aAnYcst);
    }

    @Override // androidx.room.UvR31Td
    public final UvR31Td.MY3jR onValidateSchema(subv8.AAnYcst aAnYcst) {
        HashMap map = new HashMap(2);
        map.put("key", new NUIvmoc.MY3jR("key", SFConstants.TEXT_FORMAT, true, 1, null, 1));
        map.put("value", new NUIvmoc.MY3jR("value", SFConstants.TEXT_FORMAT, true, 0, null, 1));
        NUIvmoc nUIvmoc = new NUIvmoc("bankAppManagerTable", map, new HashSet(0), new HashSet(0));
        NUIvmoc nUIvmocAXYSYCVY = NUIvmoc.aXYSYCVY(aAnYcst, "bankAppManagerTable");
        if (nUIvmoc.equals(nUIvmocAXYSYCVY)) {
            return new UvR31Td.MY3jR(true, null);
        }
        return new UvR31Td.MY3jR(false, "bankAppManagerTable(com.paytmbank.commontools.appmanager.model.KeyValueModel).\n Expected:\n" + nUIvmoc + "\n Found:\n" + nUIvmocAXYSYCVY);
    }

    @Override // androidx.room.UvR31Td
    public final void onCreate(subv8.AAnYcst aAnYcst) {
    }

    @Override // androidx.room.UvR31Td
    public final void onPostMigrate(subv8.AAnYcst aAnYcst) {
    }
}
