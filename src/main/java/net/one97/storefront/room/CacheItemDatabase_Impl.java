package net.one97.storefront.room;

import androidx.room.UvR31Td;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class CacheItemDatabase_Impl extends CacheItemDatabase {
    private volatile CTItemDao _cTItemDao;
    private volatile CacheItemDao _cacheItemDao;
    private volatile SFRecentCacheItemDao _sFRecentCacheItemDao;
    private volatile SFVerticalCacheDataDao _sFVerticalCacheDataDao;

    @Override // net.one97.storefront.room.CacheItemDatabase
    public CacheItemDao cacheItemDao() {
        CacheItemDao cacheItemDao;
        if (this._cacheItemDao != null) {
            return this._cacheItemDao;
        }
        synchronized (this) {
            try {
                if (this._cacheItemDao == null) {
                    this._cacheItemDao = new CacheItemDao_Impl(this);
                }
                cacheItemDao = this._cacheItemDao;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return cacheItemDao;
    }

    @Override // androidx.room.Qq2TyU2J
    public void clearAllTables() {
        super.performClear(false, "cache_item_table", "sf_ct_item_table", SFConstants.TABLE_VERTICAL_CACHE, "sf_recent_cache_item_table");
    }

    @Override // androidx.room.Qq2TyU2J
    public androidx.room.NUIvmoc createInvalidationTracker() {
        return new androidx.room.NUIvmoc(this, new HashMap(0), new HashMap(0), "cache_item_table", "sf_ct_item_table", SFConstants.TABLE_VERTICAL_CACHE, "sf_recent_cache_item_table");
    }

    @Override // net.one97.storefront.room.CacheItemDatabase
    public CTItemDao ctItemDao() {
        CTItemDao cTItemDao;
        if (this._cTItemDao != null) {
            return this._cTItemDao;
        }
        synchronized (this) {
            try {
                if (this._cTItemDao == null) {
                    this._cTItemDao = new CTItemDao_Impl(this);
                }
                cTItemDao = this._cTItemDao;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return cTItemDao;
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
        map.put(CacheItemDao.class, CacheItemDao_Impl.getRequiredConverters());
        map.put(CTItemDao.class, CTItemDao_Impl.getRequiredConverters());
        map.put(SFVerticalCacheDataDao.class, SFVerticalCacheDataDao_Impl.getRequiredConverters());
        map.put(SFRecentCacheItemDao.class, SFRecentCacheItemDao_Impl.getRequiredConverters());
        return map;
    }

    @Override // net.one97.storefront.room.CacheItemDatabase
    public SFRecentCacheItemDao sfRecentCacheItemDao() {
        SFRecentCacheItemDao sFRecentCacheItemDao;
        if (this._sFRecentCacheItemDao != null) {
            return this._sFRecentCacheItemDao;
        }
        synchronized (this) {
            try {
                if (this._sFRecentCacheItemDao == null) {
                    this._sFRecentCacheItemDao = new SFRecentCacheItemDao_Impl(this);
                }
                sFRecentCacheItemDao = this._sFRecentCacheItemDao;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return sFRecentCacheItemDao;
    }

    @Override // net.one97.storefront.room.CacheItemDatabase
    public SFVerticalCacheDataDao sfVerticalCacheDataDao() {
        SFVerticalCacheDataDao sFVerticalCacheDataDao;
        if (this._sFVerticalCacheDataDao != null) {
            return this._sFVerticalCacheDataDao;
        }
        synchronized (this) {
            try {
                if (this._sFVerticalCacheDataDao == null) {
                    this._sFVerticalCacheDataDao = new SFVerticalCacheDataDao_Impl(this);
                }
                sFVerticalCacheDataDao = this._sFVerticalCacheDataDao;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return sFVerticalCacheDataDao;
    }

    @Override // androidx.room.Qq2TyU2J
    public UvR31Td createOpenDelegate() {
        return new UvR31Td(4, "042877de58a63362354ee1c5b8d07e56", "f1e0e1949ebd0cd46b035d917393be1f") { // from class: net.one97.storefront.room.CacheItemDatabase_Impl.1
            @Override // androidx.room.UvR31Td
            public void createAllTables(subv8.AAnYcst aAnYcst) {
                subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS `cache_item_table` (`item` TEXT NOT NULL, `pageId` TEXT, `eventPriority` INTEGER NOT NULL, `uniqueId` TEXT NOT NULL, `dueDate` INTEGER, `expiryDate` INTEGER NOT NULL, `value1` TEXT, `value2` TEXT, `value3` TEXT, PRIMARY KEY(`uniqueId`))");
                subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS `sf_ct_item_table` (`pageid` INTEGER NOT NULL, `items` TEXT NOT NULL, PRIMARY KEY(`pageid`))");
                subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS `sf_v_cache_table` (`dataKey` TEXT NOT NULL, `dataValue` TEXT NOT NULL, `isPersistent` INTEGER NOT NULL, PRIMARY KEY(`dataKey`))");
                subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS `sf_recent_cache_item_table` (`uniqueId` TEXT NOT NULL, `item` TEXT NOT NULL, `pageId` TEXT, `eventPriority` INTEGER NOT NULL, `dueDate` INTEGER, `expiryDate` INTEGER NOT NULL, `value1` TEXT, `value2` TEXT, `value3` TEXT, PRIMARY KEY(`uniqueId`))");
                subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                subv8.MY3jR.eszJ2B0a(aAnYcst, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '042877de58a63362354ee1c5b8d07e56')");
            }

            @Override // androidx.room.UvR31Td
            public void dropAllTables(subv8.AAnYcst aAnYcst) {
                subv8.MY3jR.eszJ2B0a(aAnYcst, "DROP TABLE IF EXISTS `cache_item_table`");
                subv8.MY3jR.eszJ2B0a(aAnYcst, "DROP TABLE IF EXISTS `sf_ct_item_table`");
                subv8.MY3jR.eszJ2B0a(aAnYcst, "DROP TABLE IF EXISTS `sf_v_cache_table`");
                subv8.MY3jR.eszJ2B0a(aAnYcst, "DROP TABLE IF EXISTS `sf_recent_cache_item_table`");
            }

            @Override // androidx.room.UvR31Td
            public void onOpen(subv8.AAnYcst aAnYcst) {
                CacheItemDatabase_Impl.this.internalInitInvalidationTracker(aAnYcst);
            }

            @Override // androidx.room.UvR31Td
            public void onPreMigrate(subv8.AAnYcst aAnYcst) {
                androidx.room.util.AAnYcst.aXYSYCVY(aAnYcst);
            }

            @Override // androidx.room.UvR31Td
            public UvR31Td.MY3jR onValidateSchema(subv8.AAnYcst aAnYcst) {
                HashMap map = new HashMap(9);
                map.put(TooltipItemAddressModel.TYPE_ITEM, new androidx.room.util.NUIvmoc.MY3jR(TooltipItemAddressModel.TYPE_ITEM, SFConstants.TEXT_FORMAT, true, 0, null, 1));
                map.put(SFConstants.PAGE_ID, new androidx.room.util.NUIvmoc.MY3jR(SFConstants.PAGE_ID, SFConstants.TEXT_FORMAT, false, 0, null, 1));
                map.put("eventPriority", new androidx.room.util.NUIvmoc.MY3jR("eventPriority", p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
                map.put("uniqueId", new androidx.room.util.NUIvmoc.MY3jR("uniqueId", SFConstants.TEXT_FORMAT, true, 1, null, 1));
                map.put("dueDate", new androidx.room.util.NUIvmoc.MY3jR("dueDate", p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
                map.put(p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE, new androidx.room.util.NUIvmoc.MY3jR(p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE, p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
                map.put("value1", new androidx.room.util.NUIvmoc.MY3jR("value1", SFConstants.TEXT_FORMAT, false, 0, null, 1));
                map.put("value2", new androidx.room.util.NUIvmoc.MY3jR("value2", SFConstants.TEXT_FORMAT, false, 0, null, 1));
                map.put("value3", new androidx.room.util.NUIvmoc.MY3jR("value3", SFConstants.TEXT_FORMAT, false, 0, null, 1));
                androidx.room.util.NUIvmoc nUIvmoc = new androidx.room.util.NUIvmoc("cache_item_table", map, new HashSet(0), new HashSet(0));
                androidx.room.util.NUIvmoc nUIvmocAXYSYCVY = androidx.room.util.NUIvmoc.aXYSYCVY(aAnYcst, "cache_item_table");
                if (!nUIvmoc.equals(nUIvmocAXYSYCVY)) {
                    return new UvR31Td.MY3jR(false, "cache_item_table(net.one97.storefront.modal.SFCacheItem).\n Expected:\n" + nUIvmoc + "\n Found:\n" + nUIvmocAXYSYCVY);
                }
                HashMap map2 = new HashMap(2);
                map2.put("pageid", new androidx.room.util.NUIvmoc.MY3jR("pageid", p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 1, null, 1));
                map2.put("items", new androidx.room.util.NUIvmoc.MY3jR("items", SFConstants.TEXT_FORMAT, true, 0, null, 1));
                androidx.room.util.NUIvmoc nUIvmoc2 = new androidx.room.util.NUIvmoc("sf_ct_item_table", map2, new HashSet(0), new HashSet(0));
                androidx.room.util.NUIvmoc nUIvmocAXYSYCVY2 = androidx.room.util.NUIvmoc.aXYSYCVY(aAnYcst, "sf_ct_item_table");
                if (!nUIvmoc2.equals(nUIvmocAXYSYCVY2)) {
                    return new UvR31Td.MY3jR(false, "sf_ct_item_table(net.one97.storefront.room.CTItem).\n Expected:\n" + nUIvmoc2 + "\n Found:\n" + nUIvmocAXYSYCVY2);
                }
                HashMap map3 = new HashMap(3);
                map3.put("dataKey", new androidx.room.util.NUIvmoc.MY3jR("dataKey", SFConstants.TEXT_FORMAT, true, 1, null, 1));
                map3.put("dataValue", new androidx.room.util.NUIvmoc.MY3jR("dataValue", SFConstants.TEXT_FORMAT, true, 0, null, 1));
                map3.put("isPersistent", new androidx.room.util.NUIvmoc.MY3jR("isPersistent", p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
                androidx.room.util.NUIvmoc nUIvmoc3 = new androidx.room.util.NUIvmoc(SFConstants.TABLE_VERTICAL_CACHE, map3, new HashSet(0), new HashSet(0));
                androidx.room.util.NUIvmoc nUIvmocAXYSYCVY3 = androidx.room.util.NUIvmoc.aXYSYCVY(aAnYcst, SFConstants.TABLE_VERTICAL_CACHE);
                if (!nUIvmoc3.equals(nUIvmocAXYSYCVY3)) {
                    return new UvR31Td.MY3jR(false, "sf_v_cache_table(net.one97.storefront.client.SFVerticalCacheData).\n Expected:\n" + nUIvmoc3 + "\n Found:\n" + nUIvmocAXYSYCVY3);
                }
                HashMap map4 = new HashMap(9);
                map4.put("uniqueId", new androidx.room.util.NUIvmoc.MY3jR("uniqueId", SFConstants.TEXT_FORMAT, true, 1, null, 1));
                map4.put(TooltipItemAddressModel.TYPE_ITEM, new androidx.room.util.NUIvmoc.MY3jR(TooltipItemAddressModel.TYPE_ITEM, SFConstants.TEXT_FORMAT, true, 0, null, 1));
                map4.put(SFConstants.PAGE_ID, new androidx.room.util.NUIvmoc.MY3jR(SFConstants.PAGE_ID, SFConstants.TEXT_FORMAT, false, 0, null, 1));
                map4.put("eventPriority", new androidx.room.util.NUIvmoc.MY3jR("eventPriority", p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
                map4.put("dueDate", new androidx.room.util.NUIvmoc.MY3jR("dueDate", p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
                map4.put(p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE, new androidx.room.util.NUIvmoc.MY3jR(p497q7.SFMiYa.AUTOMATIC_EXPIRY_DATE, p497q7.SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
                map4.put("value1", new androidx.room.util.NUIvmoc.MY3jR("value1", SFConstants.TEXT_FORMAT, false, 0, null, 1));
                map4.put("value2", new androidx.room.util.NUIvmoc.MY3jR("value2", SFConstants.TEXT_FORMAT, false, 0, null, 1));
                map4.put("value3", new androidx.room.util.NUIvmoc.MY3jR("value3", SFConstants.TEXT_FORMAT, false, 0, null, 1));
                androidx.room.util.NUIvmoc nUIvmoc4 = new androidx.room.util.NUIvmoc("sf_recent_cache_item_table", map4, new HashSet(0), new HashSet(0));
                androidx.room.util.NUIvmoc nUIvmocAXYSYCVY4 = androidx.room.util.NUIvmoc.aXYSYCVY(aAnYcst, "sf_recent_cache_item_table");
                if (nUIvmoc4.equals(nUIvmocAXYSYCVY4)) {
                    return new UvR31Td.MY3jR(true, null);
                }
                return new UvR31Td.MY3jR(false, "sf_recent_cache_item_table(net.one97.storefront.modal.SFRecentCacheItem).\n Expected:\n" + nUIvmoc4 + "\n Found:\n" + nUIvmocAXYSYCVY4);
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
