package com.aa.db;

import androidx.room.NUIvmoc;
import androidx.room.QLaNltKD;
import androidx.room.Qq2TyU2J;
import androidx.room.XbU7b;
import androidx.room.util.AAnYcst;
import com.aa.db.dao.AnumatiTransactionsDao;
import com.aa.db.dao.AnumatiTransactionsDao_Impl;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import lf2n1xp.MY3jR;
import net.one97.storefront.utils.SFConstants;
import pg42gf77.LNd998w;
import pg42gf77.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AnumatiDatabase_Impl extends AnumatiDatabase {
    private volatile AnumatiTransactionsDao _anumatiTransactionsDao;

    @Override // com.aa.db.AnumatiDatabase
    public AnumatiTransactionsDao anumatiTransactionDao() {
        AnumatiTransactionsDao anumatiTransactionsDao;
        if (this._anumatiTransactionsDao != null) {
            return this._anumatiTransactionsDao;
        }
        synchronized (this) {
            try {
                if (this._anumatiTransactionsDao == null) {
                    this._anumatiTransactionsDao = new AnumatiTransactionsDao_Impl(this);
                }
                anumatiTransactionsDao = this._anumatiTransactionsDao;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return anumatiTransactionsDao;
    }

    @Override // androidx.room.Qq2TyU2J
    public void clearAllTables() {
        super.assertNotMainThread();
        RFQ3AA8 rfq3aa8ElpzZmY = super.getOpenHelper().elpzZmY();
        try {
            super.beginTransaction();
            rfq3aa8ElpzZmY.qTUhfZ("DELETE FROM `anumati_transaction`");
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
        return new NUIvmoc(this, new HashMap(0), new HashMap(0), "anumati_transaction");
    }

    @Override // androidx.room.Qq2TyU2J
    public LNd998w createOpenHelper(XbU7b xbU7b) {
        return xbU7b.eLbhX59K.eszJ2B0a(LNd998w.AAnYcst.eszJ2B0a(xbU7b.eszJ2B0a).zDWsfFRp(xbU7b.aXYSYCVY).eLbhX59K(new QLaNltKD(xbU7b, new QLaNltKD.AAnYcst(1) { // from class: com.aa.db.AnumatiDatabase_Impl.1
            @Override // androidx.room.QLaNltKD.AAnYcst
            public void createAllTables(RFQ3AA8 rfq3aa8) {
                rfq3aa8.qTUhfZ("CREATE TABLE IF NOT EXISTS `anumati_transaction` (`consentId` TEXT NOT NULL, `masked_acc_no` TEXT NOT NULL, `fipId` TEXT NOT NULL, `txns` TEXT NOT NULL, `balance` REAL NOT NULL, `created` TEXT NOT NULL, `updated` TEXT NOT NULL, `dob` TEXT NOT NULL, `accountType` TEXT NOT NULL, `FI-fromDate` TEXT NOT NULL, `FI-toDate` TEXT NOT NULL, `linkRefNumber` TEXT NOT NULL, PRIMARY KEY(`masked_acc_no`))");
                rfq3aa8.qTUhfZ("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                rfq3aa8.qTUhfZ("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'f3bc9fe15afbd090815032f25ac0aa02')");
            }

            @Override // androidx.room.QLaNltKD.AAnYcst
            public void dropAllTables(RFQ3AA8 rfq3aa8) {
                rfq3aa8.qTUhfZ("DROP TABLE IF EXISTS `anumati_transaction`");
                if (((Qq2TyU2J) AnumatiDatabase_Impl.this).mCallbacks != null) {
                    int size = ((Qq2TyU2J) AnumatiDatabase_Impl.this).mCallbacks.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        ((Qq2TyU2J.AAnYcst) ((Qq2TyU2J) AnumatiDatabase_Impl.this).mCallbacks.get(i10)).onDestructiveMigration(rfq3aa8);
                    }
                }
            }

            @Override // androidx.room.QLaNltKD.AAnYcst
            public void onCreate(RFQ3AA8 rfq3aa8) {
                if (((Qq2TyU2J) AnumatiDatabase_Impl.this).mCallbacks != null) {
                    int size = ((Qq2TyU2J) AnumatiDatabase_Impl.this).mCallbacks.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        ((Qq2TyU2J.AAnYcst) ((Qq2TyU2J) AnumatiDatabase_Impl.this).mCallbacks.get(i10)).onCreate(rfq3aa8);
                    }
                }
            }

            @Override // androidx.room.QLaNltKD.AAnYcst
            public void onOpen(RFQ3AA8 rfq3aa8) {
                ((Qq2TyU2J) AnumatiDatabase_Impl.this).mDatabase = rfq3aa8;
                AnumatiDatabase_Impl.this.internalInitInvalidationTracker(rfq3aa8);
                if (((Qq2TyU2J) AnumatiDatabase_Impl.this).mCallbacks != null) {
                    int size = ((Qq2TyU2J) AnumatiDatabase_Impl.this).mCallbacks.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        ((Qq2TyU2J.AAnYcst) ((Qq2TyU2J) AnumatiDatabase_Impl.this).mCallbacks.get(i10)).onOpen(rfq3aa8);
                    }
                }
            }

            @Override // androidx.room.QLaNltKD.AAnYcst
            public void onPreMigrate(RFQ3AA8 rfq3aa8) {
                AAnYcst.eszJ2B0a(rfq3aa8);
            }

            @Override // androidx.room.QLaNltKD.AAnYcst
            public QLaNltKD.RFQ3AA8 onValidateSchema(RFQ3AA8 rfq3aa8) {
                HashMap map = new HashMap(12);
                map.put("consentId", new androidx.room.util.NUIvmoc.MY3jR("consentId", SFConstants.TEXT_FORMAT, true, 0, null, 1));
                map.put("masked_acc_no", new androidx.room.util.NUIvmoc.MY3jR("masked_acc_no", SFConstants.TEXT_FORMAT, true, 1, null, 1));
                map.put("fipId", new androidx.room.util.NUIvmoc.MY3jR("fipId", SFConstants.TEXT_FORMAT, true, 0, null, 1));
                map.put("txns", new androidx.room.util.NUIvmoc.MY3jR("txns", SFConstants.TEXT_FORMAT, true, 0, null, 1));
                map.put(SFConstants.UPI_LITE_BALANCE, new androidx.room.util.NUIvmoc.MY3jR(SFConstants.UPI_LITE_BALANCE, "REAL", true, 0, null, 1));
                map.put("created", new androidx.room.util.NUIvmoc.MY3jR("created", SFConstants.TEXT_FORMAT, true, 0, null, 1));
                map.put("updated", new androidx.room.util.NUIvmoc.MY3jR("updated", SFConstants.TEXT_FORMAT, true, 0, null, 1));
                map.put("dob", new androidx.room.util.NUIvmoc.MY3jR("dob", SFConstants.TEXT_FORMAT, true, 0, null, 1));
                map.put(CJRConstants.PASS_ACCT_TYPE, new androidx.room.util.NUIvmoc.MY3jR(CJRConstants.PASS_ACCT_TYPE, SFConstants.TEXT_FORMAT, true, 0, null, 1));
                map.put("FI-fromDate", new androidx.room.util.NUIvmoc.MY3jR("FI-fromDate", SFConstants.TEXT_FORMAT, true, 0, null, 1));
                map.put("FI-toDate", new androidx.room.util.NUIvmoc.MY3jR("FI-toDate", SFConstants.TEXT_FORMAT, true, 0, null, 1));
                map.put("linkRefNumber", new androidx.room.util.NUIvmoc.MY3jR("linkRefNumber", SFConstants.TEXT_FORMAT, true, 0, null, 1));
                androidx.room.util.NUIvmoc nUIvmoc = new androidx.room.util.NUIvmoc("anumati_transaction", map, new HashSet(0), new HashSet(0));
                androidx.room.util.NUIvmoc nUIvmocEszJ2B0a = androidx.room.util.NUIvmoc.eszJ2B0a(rfq3aa8, "anumati_transaction");
                if (nUIvmoc.equals(nUIvmocEszJ2B0a)) {
                    return new QLaNltKD.RFQ3AA8(true, null);
                }
                return new QLaNltKD.RFQ3AA8(false, "anumati_transaction(com.aa.db.AnumatiTransaction).\n Expected:\n" + nUIvmoc + "\n Found:\n" + nUIvmocEszJ2B0a);
            }

            @Override // androidx.room.QLaNltKD.AAnYcst
            public void onPostMigrate(RFQ3AA8 rfq3aa8) {
            }
        }, "f3bc9fe15afbd090815032f25ac0aa02", "14ce78320dc5b651af1ee960fa1039e3")).aXYSYCVY());
    }

    @Override // androidx.room.Qq2TyU2J
    public List<lf2n1xp.AAnYcst> getAutoMigrations(Map<Class<? extends MY3jR>, MY3jR> map) {
        return Arrays.asList(new lf2n1xp.AAnYcst[0]);
    }

    @Override // androidx.room.Qq2TyU2J
    public Set<Class<? extends MY3jR>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.Qq2TyU2J
    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(AnumatiTransactionsDao.class, AnumatiTransactionsDao_Impl.getRequiredConverters());
        return map;
    }
}
