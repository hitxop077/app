package p042b8;

import androidx.room.UvR31Td;
import androidx.room.util.NUIvmoc;
import com.paytmbank.commontools.bankcachemanager.data.local.db.BankCacheManagerDatabase_Impl;
import java.util.HashMap;
import java.util.HashSet;
import net.one97.storefront.utils.SFConstants;
import p497q7.SFMiYa;
import subv8.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class AAnYcst extends UvR31Td {
    public final /* synthetic */ BankCacheManagerDatabase_Impl eszJ2B0a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AAnYcst(BankCacheManagerDatabase_Impl bankCacheManagerDatabase_Impl) {
        super(1, "2a88143020c5410ba569a9e09ea36098", "085f2318cad14ae1e38c17260ca383e2");
        this.eszJ2B0a = bankCacheManagerDatabase_Impl;
    }

    @Override // androidx.room.UvR31Td
    public final void createAllTables(subv8.AAnYcst aAnYcst) {
        MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS `BankCacheDetailsEntity` (`uniqueCacheKey` TEXT NOT NULL, `url` TEXT NOT NULL, `response` TEXT, `cacheExpiry` INTEGER, `lastUpdatedAt` INTEGER NOT NULL, `vertical` TEXT NOT NULL, `userMobile` TEXT, PRIMARY KEY(`uniqueCacheKey`))");
        MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
        MY3jR.eszJ2B0a(aAnYcst, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '2a88143020c5410ba569a9e09ea36098')");
    }

    @Override // androidx.room.UvR31Td
    public final void dropAllTables(subv8.AAnYcst aAnYcst) {
        MY3jR.eszJ2B0a(aAnYcst, "DROP TABLE IF EXISTS `BankCacheDetailsEntity`");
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
        HashMap map = new HashMap(7);
        map.put("uniqueCacheKey", new NUIvmoc.MY3jR("uniqueCacheKey", SFConstants.TEXT_FORMAT, true, 1, null, 1));
        map.put("url", new NUIvmoc.MY3jR("url", SFConstants.TEXT_FORMAT, true, 0, null, 1));
        map.put("response", new NUIvmoc.MY3jR("response", SFConstants.TEXT_FORMAT, false, 0, null, 1));
        map.put("cacheExpiry", new NUIvmoc.MY3jR("cacheExpiry", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
        map.put("lastUpdatedAt", new NUIvmoc.MY3jR("lastUpdatedAt", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
        map.put("vertical", new NUIvmoc.MY3jR("vertical", SFConstants.TEXT_FORMAT, true, 0, null, 1));
        map.put("userMobile", new NUIvmoc.MY3jR("userMobile", SFConstants.TEXT_FORMAT, false, 0, null, 1));
        NUIvmoc nUIvmoc = new NUIvmoc("BankCacheDetailsEntity", map, new HashSet(0), new HashSet(0));
        NUIvmoc nUIvmocAXYSYCVY = NUIvmoc.aXYSYCVY(aAnYcst, "BankCacheDetailsEntity");
        if (nUIvmoc.equals(nUIvmocAXYSYCVY)) {
            return new UvR31Td.MY3jR(true, null);
        }
        return new UvR31Td.MY3jR(false, "BankCacheDetailsEntity(com.paytmbank.commontools.bankcachemanager.data.model.entities.BankCacheDetailsEntity).\n Expected:\n" + nUIvmoc + "\n Found:\n" + nUIvmocAXYSYCVY);
    }

    @Override // androidx.room.UvR31Td
    public final void onCreate(subv8.AAnYcst aAnYcst) {
    }

    @Override // androidx.room.UvR31Td
    public final void onPostMigrate(subv8.AAnYcst aAnYcst) {
    }
}
