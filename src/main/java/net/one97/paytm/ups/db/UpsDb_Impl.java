package net.one97.paytm.ups.db;

import androidx.room.NUIvmoc;
import androidx.room.QLaNltKD;
import androidx.room.Qq2TyU2J;
import androidx.room.XbU7b;
import androidx.room.util.AAnYcst;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import lf2n1xp.MY3jR;
import net.one97.storefront.utils.SFConstants;
import p497q7.SFMiYa;
import pg42gf77.LNd998w;
import pg42gf77.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class UpsDb_Impl extends UpsDb {
    private volatile UpsDao _upsDao;

    @Override // androidx.room.Qq2TyU2J
    public void clearAllTables() {
        super.assertNotMainThread();
        RFQ3AA8 rfq3aa8ElpzZmY = super.getOpenHelper().elpzZmY();
        try {
            super.beginTransaction();
            rfq3aa8ElpzZmY.qTUhfZ("DELETE FROM `ConsentTable`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            rfq3aa8ElpzZmY.mnnFu("PRAGMA wal_checkpoint(FULL)").close();
            if (!rfq3aa8ElpzZmY.jG8vLKI()) {
                rfq3aa8ElpzZmY.qTUhfZ("VACUUM");
            }
        }
    }

    @Override // androidx.room.Qq2TyU2J
    public NUIvmoc createInvalidationTracker() {
        return new NUIvmoc(this, new HashMap(0), new HashMap(0), "ConsentTable");
    }

    @Override // androidx.room.Qq2TyU2J
    public LNd998w createOpenHelper(XbU7b xbU7b) {
        return xbU7b.eLbhX59K.eszJ2B0a(LNd998w.AAnYcst.eszJ2B0a(xbU7b.eszJ2B0a).zDWsfFRp(xbU7b.aXYSYCVY).eLbhX59K(new QLaNltKD(xbU7b, new QLaNltKD.AAnYcst(1) { // from class: net.one97.paytm.ups.db.UpsDb_Impl.1
            @Override // androidx.room.QLaNltKD.AAnYcst
            public void createAllTables(RFQ3AA8 rfq3aa8) {
                rfq3aa8.qTUhfZ("CREATE TABLE IF NOT EXISTS `ConsentTable` (`consentKey` TEXT NOT NULL, `consentValue` TEXT, `syncedWithServer` INTEGER NOT NULL, `verticalId` TEXT NOT NULL, `syncTimestamp` INTEGER NOT NULL, PRIMARY KEY(`consentKey`))");
                rfq3aa8.qTUhfZ("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                rfq3aa8.qTUhfZ("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'f8a57c1f962f02baff0112b8bd3cd9f9')");
            }

            @Override // androidx.room.QLaNltKD.AAnYcst
            public void dropAllTables(RFQ3AA8 rfq3aa8) {
                rfq3aa8.qTUhfZ("DROP TABLE IF EXISTS `ConsentTable`");
                List list = ((Qq2TyU2J) UpsDb_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        ((Qq2TyU2J.AAnYcst) it2.next()).onDestructiveMigration(rfq3aa8);
                    }
                }
            }

            @Override // androidx.room.QLaNltKD.AAnYcst
            public void onCreate(RFQ3AA8 rfq3aa8) {
                List list = ((Qq2TyU2J) UpsDb_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        ((Qq2TyU2J.AAnYcst) it2.next()).onCreate(rfq3aa8);
                    }
                }
            }

            @Override // androidx.room.QLaNltKD.AAnYcst
            public void onOpen(RFQ3AA8 rfq3aa8) {
                ((Qq2TyU2J) UpsDb_Impl.this).mDatabase = rfq3aa8;
                UpsDb_Impl.this.internalInitInvalidationTracker(rfq3aa8);
                List list = ((Qq2TyU2J) UpsDb_Impl.this).mCallbacks;
                if (list != null) {
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        ((Qq2TyU2J.AAnYcst) it2.next()).onOpen(rfq3aa8);
                    }
                }
            }

            @Override // androidx.room.QLaNltKD.AAnYcst
            public void onPreMigrate(RFQ3AA8 rfq3aa8) {
                AAnYcst.eszJ2B0a(rfq3aa8);
            }

            @Override // androidx.room.QLaNltKD.AAnYcst
            public QLaNltKD.RFQ3AA8 onValidateSchema(RFQ3AA8 rfq3aa8) {
                HashMap map = new HashMap(5);
                map.put("consentKey", new androidx.room.util.NUIvmoc.MY3jR("consentKey", SFConstants.TEXT_FORMAT, true, 1, null, 1));
                map.put("consentValue", new androidx.room.util.NUIvmoc.MY3jR("consentValue", SFConstants.TEXT_FORMAT, false, 0, null, 1));
                map.put("syncedWithServer", new androidx.room.util.NUIvmoc.MY3jR("syncedWithServer", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
                map.put(SFMiYa.CST_NEW_FLOW_VERTICAL_ID, new androidx.room.util.NUIvmoc.MY3jR(SFMiYa.CST_NEW_FLOW_VERTICAL_ID, SFConstants.TEXT_FORMAT, true, 0, null, 1));
                map.put("syncTimestamp", new androidx.room.util.NUIvmoc.MY3jR("syncTimestamp", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
                androidx.room.util.NUIvmoc nUIvmoc = new androidx.room.util.NUIvmoc("ConsentTable", map, new HashSet(0), new HashSet(0));
                androidx.room.util.NUIvmoc nUIvmocEszJ2B0a = androidx.room.util.NUIvmoc.eszJ2B0a(rfq3aa8, "ConsentTable");
                if (nUIvmoc.equals(nUIvmocEszJ2B0a)) {
                    return new QLaNltKD.RFQ3AA8(true, null);
                }
                return new QLaNltKD.RFQ3AA8(false, "ConsentTable(net.one97.paytm.ups.db.ConsentItem).\n Expected:\n" + nUIvmoc + "\n Found:\n" + nUIvmocEszJ2B0a);
            }

            @Override // androidx.room.QLaNltKD.AAnYcst
            public void onPostMigrate(RFQ3AA8 rfq3aa8) {
            }
        }, "f8a57c1f962f02baff0112b8bd3cd9f9", "73aedf83df5945fa7a595981a1845f36")).aXYSYCVY());
    }

    @Override // androidx.room.Qq2TyU2J
    public List<lf2n1xp.AAnYcst> getAutoMigrations(Map<Class<? extends MY3jR>, MY3jR> map) {
        return new ArrayList();
    }

    @Override // androidx.room.Qq2TyU2J
    public Set<Class<? extends MY3jR>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.Qq2TyU2J
    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(UpsDao.class, UpsDao_Impl.getRequiredConverters());
        return map;
    }

    @Override // net.one97.paytm.ups.db.UpsDb
    public UpsDao getUpsDao() {
        UpsDao upsDao;
        if (this._upsDao != null) {
            return this._upsDao;
        }
        synchronized (this) {
            try {
                if (this._upsDao == null) {
                    this._upsDao = new UpsDao_Impl(this);
                }
                upsDao = this._upsDao;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return upsDao;
    }
}
