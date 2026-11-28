package net.one97.paytm.ups.db;

import android.database.Cursor;
import androidx.room.FsJiNjAN;
import androidx.room.Lx1jI;
import androidx.room.Qq2TyU2J;
import androidx.room.ZQB7k;
import androidx.room.util.AAnYcst;
import androidx.room.util.MY3jR;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p497q7.SFMiYa;
import pg42gf77.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class UpsDao_Impl implements UpsDao {
    private final Qq2TyU2J __db;
    private final Lx1jI __insertionAdapterOfConsentItem;
    private final ZQB7k __preparedStmtOfDeleteTable;

    public UpsDao_Impl(Qq2TyU2J qq2TyU2J) {
        this.__db = qq2TyU2J;
        this.__insertionAdapterOfConsentItem = new Lx1jI(qq2TyU2J) { // from class: net.one97.paytm.ups.db.UpsDao_Impl.1
            @Override // androidx.room.ZQB7k
            public String createQuery() {
                return "INSERT OR REPLACE INTO `ConsentTable` (`consentKey`,`consentValue`,`syncedWithServer`,`verticalId`,`syncTimestamp`) VALUES (?,?,?,?,?)";
            }

            @Override // androidx.room.Lx1jI
            public void bind(W7Cnq5 w7Cnq5, ConsentItem consentItem) {
                if (consentItem.getConsentKey() == null) {
                    w7Cnq5.eImdmIyv(1);
                } else {
                    w7Cnq5.oG3PNj(1, consentItem.getConsentKey());
                }
                if (consentItem.getConsentValue() == null) {
                    w7Cnq5.eImdmIyv(2);
                } else {
                    w7Cnq5.oG3PNj(2, consentItem.getConsentValue());
                }
                w7Cnq5.sMxPLer(3, consentItem.getSyncedWithServer() ? 1L : 0L);
                if (consentItem.getVerticalId() == null) {
                    w7Cnq5.eImdmIyv(4);
                } else {
                    w7Cnq5.oG3PNj(4, consentItem.getVerticalId());
                }
                w7Cnq5.sMxPLer(5, consentItem.getSyncTimestamp());
            }
        };
        this.__preparedStmtOfDeleteTable = new ZQB7k(qq2TyU2J) { // from class: net.one97.paytm.ups.db.UpsDao_Impl.2
            @Override // androidx.room.ZQB7k
            public String createQuery() {
                return "DELETE FROM ConsentTable";
            }
        };
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    @Override // net.one97.paytm.ups.db.UpsDao
    public void deleteTable() {
        this.__db.assertNotSuspendingTransaction();
        W7Cnq5 w7Cnq5Acquire = this.__preparedStmtOfDeleteTable.acquire();
        try {
            this.__db.beginTransaction();
            try {
                w7Cnq5Acquire.hOK23P5();
                this.__db.setTransactionSuccessful();
                this.__db.endTransaction();
                this.__preparedStmtOfDeleteTable.release(w7Cnq5Acquire);
            } catch (Throwable th2) {
                this.__db.endTransaction();
                throw th2;
            }
        } catch (Throwable th3) {
            this.__preparedStmtOfDeleteTable.release(w7Cnq5Acquire);
            throw th3;
        }
    }

    @Override // net.one97.paytm.ups.db.UpsDao
    public List<ConsentItem> getAllAvailableConsent() {
        FsJiNjAN fsJiNjANOZ7qYn = FsJiNjAN.oZ7qYn("SELECT * FROM ConsentTable", 0);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorDUI84 = AAnYcst.dUI84(this.__db, fsJiNjANOZ7qYn, false, null);
        try {
            int iIvfTYNl = MY3jR.ivfTYNl(cursorDUI84, "consentKey");
            int iIvfTYNl2 = MY3jR.ivfTYNl(cursorDUI84, "consentValue");
            int iIvfTYNl3 = MY3jR.ivfTYNl(cursorDUI84, "syncedWithServer");
            int iIvfTYNl4 = MY3jR.ivfTYNl(cursorDUI84, SFMiYa.CST_NEW_FLOW_VERTICAL_ID);
            int iIvfTYNl5 = MY3jR.ivfTYNl(cursorDUI84, "syncTimestamp");
            ArrayList arrayList = new ArrayList(cursorDUI84.getCount());
            while (cursorDUI84.moveToNext()) {
                arrayList.add(new ConsentItem(cursorDUI84.isNull(iIvfTYNl) ? null : cursorDUI84.getString(iIvfTYNl), cursorDUI84.isNull(iIvfTYNl2) ? null : cursorDUI84.getString(iIvfTYNl2), cursorDUI84.getInt(iIvfTYNl3) != 0, cursorDUI84.isNull(iIvfTYNl4) ? null : cursorDUI84.getString(iIvfTYNl4), cursorDUI84.getLong(iIvfTYNl5)));
            }
            return arrayList;
        } finally {
            cursorDUI84.close();
            fsJiNjANOZ7qYn.q1ORKN();
        }
    }

    @Override // net.one97.paytm.ups.db.UpsDao
    public List<ConsentItem> getConsent(String str) {
        FsJiNjAN fsJiNjANOZ7qYn = FsJiNjAN.oZ7qYn("SELECT * FROM ConsentTable WHERE consentKey == ?", 1);
        if (str == null) {
            fsJiNjANOZ7qYn.eImdmIyv(1);
        } else {
            fsJiNjANOZ7qYn.oG3PNj(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorDUI84 = AAnYcst.dUI84(this.__db, fsJiNjANOZ7qYn, false, null);
        try {
            int iIvfTYNl = MY3jR.ivfTYNl(cursorDUI84, "consentKey");
            int iIvfTYNl2 = MY3jR.ivfTYNl(cursorDUI84, "consentValue");
            int iIvfTYNl3 = MY3jR.ivfTYNl(cursorDUI84, "syncedWithServer");
            int iIvfTYNl4 = MY3jR.ivfTYNl(cursorDUI84, SFMiYa.CST_NEW_FLOW_VERTICAL_ID);
            int iIvfTYNl5 = MY3jR.ivfTYNl(cursorDUI84, "syncTimestamp");
            ArrayList arrayList = new ArrayList(cursorDUI84.getCount());
            while (cursorDUI84.moveToNext()) {
                arrayList.add(new ConsentItem(cursorDUI84.isNull(iIvfTYNl) ? null : cursorDUI84.getString(iIvfTYNl), cursorDUI84.isNull(iIvfTYNl2) ? null : cursorDUI84.getString(iIvfTYNl2), cursorDUI84.getInt(iIvfTYNl3) != 0, cursorDUI84.isNull(iIvfTYNl4) ? null : cursorDUI84.getString(iIvfTYNl4), cursorDUI84.getLong(iIvfTYNl5)));
            }
            return arrayList;
        } finally {
            cursorDUI84.close();
            fsJiNjANOZ7qYn.q1ORKN();
        }
    }

    @Override // net.one97.paytm.ups.db.UpsDao
    public List<ConsentItem> getConsentNeededToSyncWithServer(boolean z10) {
        FsJiNjAN fsJiNjANOZ7qYn = FsJiNjAN.oZ7qYn("SELECT * FROM ConsentTable WHERE syncedWithServer == ?", 1);
        fsJiNjANOZ7qYn.sMxPLer(1, z10 ? 1L : 0L);
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorDUI84 = AAnYcst.dUI84(this.__db, fsJiNjANOZ7qYn, false, null);
        try {
            int iIvfTYNl = MY3jR.ivfTYNl(cursorDUI84, "consentKey");
            int iIvfTYNl2 = MY3jR.ivfTYNl(cursorDUI84, "consentValue");
            int iIvfTYNl3 = MY3jR.ivfTYNl(cursorDUI84, "syncedWithServer");
            int iIvfTYNl4 = MY3jR.ivfTYNl(cursorDUI84, SFMiYa.CST_NEW_FLOW_VERTICAL_ID);
            int iIvfTYNl5 = MY3jR.ivfTYNl(cursorDUI84, "syncTimestamp");
            ArrayList arrayList = new ArrayList(cursorDUI84.getCount());
            while (cursorDUI84.moveToNext()) {
                arrayList.add(new ConsentItem(cursorDUI84.isNull(iIvfTYNl) ? null : cursorDUI84.getString(iIvfTYNl), cursorDUI84.isNull(iIvfTYNl2) ? null : cursorDUI84.getString(iIvfTYNl2), cursorDUI84.getInt(iIvfTYNl3) != 0, cursorDUI84.isNull(iIvfTYNl4) ? null : cursorDUI84.getString(iIvfTYNl4), cursorDUI84.getLong(iIvfTYNl5)));
            }
            return arrayList;
        } finally {
            cursorDUI84.close();
            fsJiNjANOZ7qYn.q1ORKN();
        }
    }

    @Override // net.one97.paytm.ups.db.UpsDao
    public long insertConsent(ConsentItem consentItem) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            long jInsertAndReturnId = this.__insertionAdapterOfConsentItem.insertAndReturnId(consentItem);
            this.__db.setTransactionSuccessful();
            return jInsertAndReturnId;
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // net.one97.paytm.ups.db.UpsDao
    public void insertConsentList(List<ConsentItem> list) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfConsentItem.insert((Iterable<Object>) list);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }
}
