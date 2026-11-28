package com.paytm.network.download.data_source.database;

import androidx.room.NUIvmoc;
import androidx.room.UvR31Td;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.storefront.utils.SFConstants;
import q202qs6s.PH.pJAFbdR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class FileDownloadTrackerDB_Impl extends FileDownloadTrackerDB {
    private volatile FileDownloadTrackerDao _fileDownloadTrackerDao;

    @Override // androidx.room.Qq2TyU2J
    public void clearAllTables() {
        performClear(false, "FileDownloadTrackerTable");
    }

    @Override // androidx.room.Qq2TyU2J
    public NUIvmoc createInvalidationTracker() {
        return new NUIvmoc(this, new HashMap(0), new HashMap(0), "FileDownloadTrackerTable");
    }

    @Override // com.paytm.network.download.data_source.database.FileDownloadTrackerDB
    public FileDownloadTrackerDao fileDownloadTrackerDao() {
        FileDownloadTrackerDao fileDownloadTrackerDao;
        if (this._fileDownloadTrackerDao != null) {
            return this._fileDownloadTrackerDao;
        }
        synchronized (this) {
            try {
                if (this._fileDownloadTrackerDao == null) {
                    this._fileDownloadTrackerDao = new FileDownloadTrackerDao_Impl(this);
                }
                fileDownloadTrackerDao = this._fileDownloadTrackerDao;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return fileDownloadTrackerDao;
    }

    @Override // androidx.room.Qq2TyU2J
    public List<lf2n1xp.AAnYcst> getAutoMigrations(Map<Class<? extends lf2n1xp.MY3jR>, lf2n1xp.MY3jR> map) {
        return new ArrayList();
    }

    @Override // androidx.room.Qq2TyU2J
    public Set<Class<? extends lf2n1xp.MY3jR>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.Qq2TyU2J
    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(FileDownloadTrackerDao.class, FileDownloadTrackerDao_Impl.getRequiredConverters());
        return map;
    }

    @Override // androidx.room.Qq2TyU2J
    public UvR31Td createOpenDelegate() {
        return new UvR31Td(1, "e4b8004274f0e99c60f640e2f142dae9", "bf79a6bd81e60db625f528044204e225") { // from class: com.paytm.network.download.data_source.database.FileDownloadTrackerDB_Impl.1
            @Override // androidx.room.UvR31Td
            public void createAllTables(subv8.AAnYcst aAnYcst) {
                subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS `FileDownloadTrackerTable` (`uid` INTEGER PRIMARY KEY AUTOINCREMENT, `url` TEXT NOT NULL, `cacheKey` TEXT, `filePath` TEXT, `status` TEXT NOT NULL, `createdAt` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL, `lastAccessedAt` INTEGER NOT NULL, `totalBytes` INTEGER NOT NULL, `expiryTime` INTEGER NOT NULL)");
                subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                subv8.MY3jR.eszJ2B0a(aAnYcst, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'e4b8004274f0e99c60f640e2f142dae9')");
            }

            @Override // androidx.room.UvR31Td
            public void dropAllTables(subv8.AAnYcst aAnYcst) {
                subv8.MY3jR.eszJ2B0a(aAnYcst, "DROP TABLE IF EXISTS `FileDownloadTrackerTable`");
            }

            @Override // androidx.room.UvR31Td
            public void onOpen(subv8.AAnYcst aAnYcst) {
                FileDownloadTrackerDB_Impl.this.internalInitInvalidationTracker(aAnYcst);
            }

            @Override // androidx.room.UvR31Td
            public void onPreMigrate(subv8.AAnYcst aAnYcst) {
                androidx.room.util.AAnYcst.aXYSYCVY(aAnYcst);
            }

            @Override // androidx.room.UvR31Td
            public UvR31Td.MY3jR onValidateSchema(subv8.AAnYcst aAnYcst) {
                HashMap map = new HashMap(10);
                map.put(AddMoneyConstants.KEY_UID, new androidx.room.util.NUIvmoc.MY3jR(AddMoneyConstants.KEY_UID, p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 1, null, 1));
                map.put("url", new androidx.room.util.NUIvmoc.MY3jR("url", SFConstants.TEXT_FORMAT, true, 0, null, 1));
                map.put("cacheKey", new androidx.room.util.NUIvmoc.MY3jR("cacheKey", SFConstants.TEXT_FORMAT, false, 0, null, 1));
                map.put("filePath", new androidx.room.util.NUIvmoc.MY3jR("filePath", SFConstants.TEXT_FORMAT, false, 0, null, 1));
                map.put("status", new androidx.room.util.NUIvmoc.MY3jR("status", SFConstants.TEXT_FORMAT, true, 0, null, 1));
                map.put(PayUtility.CREATED_AT, new androidx.room.util.NUIvmoc.MY3jR(PayUtility.CREATED_AT, p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
                map.put("updatedAt", new androidx.room.util.NUIvmoc.MY3jR("updatedAt", p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
                map.put("lastAccessedAt", new androidx.room.util.NUIvmoc.MY3jR("lastAccessedAt", p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
                map.put("totalBytes", new androidx.room.util.NUIvmoc.MY3jR("totalBytes", p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
                map.put(pJAFbdR.UOzUDjHTINZ, new androidx.room.util.NUIvmoc.MY3jR(pJAFbdR.UOzUDjHTINZ, p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
                androidx.room.util.NUIvmoc nUIvmoc = new androidx.room.util.NUIvmoc("FileDownloadTrackerTable", map, new HashSet(0), new HashSet(0));
                androidx.room.util.NUIvmoc nUIvmocAXYSYCVY = androidx.room.util.NUIvmoc.aXYSYCVY(aAnYcst, "FileDownloadTrackerTable");
                if (nUIvmoc.equals(nUIvmocAXYSYCVY)) {
                    return new UvR31Td.MY3jR(true, null);
                }
                return new UvR31Td.MY3jR(false, "FileDownloadTrackerTable(com.paytm.network.download.domain.model.FileDownloadTrackerEntity).\n Expected:\n" + nUIvmoc + "\n Found:\n" + nUIvmocAXYSYCVY);
            }

            @Override // androidx.room.UvR31Td
            public void onCreate(subv8.AAnYcst aAnYcst) {
            }

            @Override // androidx.room.UvR31Td
            public void onPostMigrate(subv8.AAnYcst aAnYcst) {
            }
        };
    }
}
