package com.aa.db.dao;

import Qa.N1vNRFSd;
import Qa.NUIvmoc;
import android.database.Cursor;
import androidx.lifecycle.ZKBAd;
import androidx.room.FsJiNjAN;
import androidx.room.Lx1jI;
import androidx.room.Qq2TyU2J;
import androidx.room.ZQB7k;
import androidx.room.util.AAnYcst;
import androidx.room.util.MY3jR;
import com.aa.db.AnumatiTransaction;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Callable;
import net.one97.storefront.utils.SFConstants;
import pg42gf77.W7Cnq5;
import vipoc.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AnumatiTransactionsDao_Impl implements AnumatiTransactionsDao {
    private final Qq2TyU2J __db;
    private final Lx1jI __insertionAdapterOfAnumatiTransaction;
    private final ZQB7k __preparedStmtOfDeleteAccount;
    private final ZQB7k __preparedStmtOfDeleteAllBasedOnConsentId;
    private final ZQB7k __preparedStmtOfDeleteLocalData;

    public AnumatiTransactionsDao_Impl(Qq2TyU2J qq2TyU2J) {
        this.__db = qq2TyU2J;
        this.__insertionAdapterOfAnumatiTransaction = new Lx1jI(qq2TyU2J) { // from class: com.aa.db.dao.AnumatiTransactionsDao_Impl.1
            @Override // androidx.room.ZQB7k
            public String createQuery() {
                return "INSERT OR REPLACE INTO `anumati_transaction` (`consentId`,`masked_acc_no`,`fipId`,`txns`,`balance`,`created`,`updated`,`dob`,`accountType`,`FI-fromDate`,`FI-toDate`,`linkRefNumber`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            @Override // androidx.room.Lx1jI
            public void bind(W7Cnq5 w7Cnq5, AnumatiTransaction anumatiTransaction) {
                if (anumatiTransaction.getConsentId() == null) {
                    w7Cnq5.eImdmIyv(1);
                } else {
                    w7Cnq5.oG3PNj(1, anumatiTransaction.getConsentId());
                }
                if (anumatiTransaction.getMaskedAccNo() == null) {
                    w7Cnq5.eImdmIyv(2);
                } else {
                    w7Cnq5.oG3PNj(2, anumatiTransaction.getMaskedAccNo());
                }
                if (anumatiTransaction.getFipId() == null) {
                    w7Cnq5.eImdmIyv(3);
                } else {
                    w7Cnq5.oG3PNj(3, anumatiTransaction.getFipId());
                }
                if (anumatiTransaction.getTxns() == null) {
                    w7Cnq5.eImdmIyv(4);
                } else {
                    w7Cnq5.oG3PNj(4, anumatiTransaction.getTxns());
                }
                w7Cnq5.fk0tr(5, anumatiTransaction.getBalance());
                if (anumatiTransaction.getCreated() == null) {
                    w7Cnq5.eImdmIyv(6);
                } else {
                    w7Cnq5.oG3PNj(6, anumatiTransaction.getCreated());
                }
                if (anumatiTransaction.getUpdated() == null) {
                    w7Cnq5.eImdmIyv(7);
                } else {
                    w7Cnq5.oG3PNj(7, anumatiTransaction.getUpdated());
                }
                if (anumatiTransaction.getDob() == null) {
                    w7Cnq5.eImdmIyv(8);
                } else {
                    w7Cnq5.oG3PNj(8, anumatiTransaction.getDob());
                }
                if (anumatiTransaction.getAccountType() == null) {
                    w7Cnq5.eImdmIyv(9);
                } else {
                    w7Cnq5.oG3PNj(9, anumatiTransaction.getAccountType());
                }
                if (anumatiTransaction.getFiFromDate() == null) {
                    w7Cnq5.eImdmIyv(10);
                } else {
                    w7Cnq5.oG3PNj(10, anumatiTransaction.getFiFromDate());
                }
                if (anumatiTransaction.getFiToDate() == null) {
                    w7Cnq5.eImdmIyv(11);
                } else {
                    w7Cnq5.oG3PNj(11, anumatiTransaction.getFiToDate());
                }
                if (anumatiTransaction.getLinkRefNumber() == null) {
                    w7Cnq5.eImdmIyv(12);
                } else {
                    w7Cnq5.oG3PNj(12, anumatiTransaction.getLinkRefNumber());
                }
            }
        };
        this.__preparedStmtOfDeleteAccount = new ZQB7k(qq2TyU2J) { // from class: com.aa.db.dao.AnumatiTransactionsDao_Impl.2
            @Override // androidx.room.ZQB7k
            public String createQuery() {
                return "DELETE FROM anumati_transaction WHERE masked_acc_no=?";
            }
        };
        this.__preparedStmtOfDeleteAllBasedOnConsentId = new ZQB7k(qq2TyU2J) { // from class: com.aa.db.dao.AnumatiTransactionsDao_Impl.3
            @Override // androidx.room.ZQB7k
            public String createQuery() {
                return "DELETE FROM anumati_transaction WHERE consentId=?";
            }
        };
        this.__preparedStmtOfDeleteLocalData = new ZQB7k(qq2TyU2J) { // from class: com.aa.db.dao.AnumatiTransactionsDao_Impl.4
            @Override // androidx.room.ZQB7k
            public String createQuery() {
                return "DELETE FROM anumati_transaction";
            }
        };
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.aa.db.dao.AnumatiTransactionsDao
    public void addTransaction(AnumatiTransaction anumatiTransaction) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfAnumatiTransaction.insert(anumatiTransaction);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.aa.db.dao.AnumatiTransactionsDao
    public List<AnumatiTransaction> checkConsentIdMatch(String str) {
        FsJiNjAN fsJiNjANOZ7qYn = FsJiNjAN.oZ7qYn("SELECT * FROM anumati_transaction WHERE consentId=?", 1);
        if (str == null) {
            fsJiNjANOZ7qYn.eImdmIyv(1);
        } else {
            fsJiNjANOZ7qYn.oG3PNj(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorDUI84 = AAnYcst.dUI84(this.__db, fsJiNjANOZ7qYn, false, null);
        try {
            int iIvfTYNl = MY3jR.ivfTYNl(cursorDUI84, "consentId");
            int iIvfTYNl2 = MY3jR.ivfTYNl(cursorDUI84, "masked_acc_no");
            int iIvfTYNl3 = MY3jR.ivfTYNl(cursorDUI84, "fipId");
            int iIvfTYNl4 = MY3jR.ivfTYNl(cursorDUI84, "txns");
            int iIvfTYNl5 = MY3jR.ivfTYNl(cursorDUI84, SFConstants.UPI_LITE_BALANCE);
            int iIvfTYNl6 = MY3jR.ivfTYNl(cursorDUI84, "created");
            int iIvfTYNl7 = MY3jR.ivfTYNl(cursorDUI84, "updated");
            int iIvfTYNl8 = MY3jR.ivfTYNl(cursorDUI84, "dob");
            int iIvfTYNl9 = MY3jR.ivfTYNl(cursorDUI84, CJRConstants.PASS_ACCT_TYPE);
            int iIvfTYNl10 = MY3jR.ivfTYNl(cursorDUI84, "FI-fromDate");
            int iIvfTYNl11 = MY3jR.ivfTYNl(cursorDUI84, "FI-toDate");
            int iIvfTYNl12 = MY3jR.ivfTYNl(cursorDUI84, "linkRefNumber");
            ArrayList arrayList = new ArrayList(cursorDUI84.getCount());
            while (cursorDUI84.moveToNext()) {
                arrayList.add(new AnumatiTransaction(cursorDUI84.isNull(iIvfTYNl) ? null : cursorDUI84.getString(iIvfTYNl), cursorDUI84.isNull(iIvfTYNl2) ? null : cursorDUI84.getString(iIvfTYNl2), cursorDUI84.isNull(iIvfTYNl3) ? null : cursorDUI84.getString(iIvfTYNl3), cursorDUI84.isNull(iIvfTYNl4) ? null : cursorDUI84.getString(iIvfTYNl4), cursorDUI84.getDouble(iIvfTYNl5), cursorDUI84.isNull(iIvfTYNl6) ? null : cursorDUI84.getString(iIvfTYNl6), cursorDUI84.isNull(iIvfTYNl7) ? null : cursorDUI84.getString(iIvfTYNl7), cursorDUI84.isNull(iIvfTYNl8) ? null : cursorDUI84.getString(iIvfTYNl8), cursorDUI84.isNull(iIvfTYNl9) ? null : cursorDUI84.getString(iIvfTYNl9), cursorDUI84.isNull(iIvfTYNl10) ? null : cursorDUI84.getString(iIvfTYNl10), cursorDUI84.isNull(iIvfTYNl11) ? null : cursorDUI84.getString(iIvfTYNl11), cursorDUI84.isNull(iIvfTYNl12) ? null : cursorDUI84.getString(iIvfTYNl12)));
            }
            return arrayList;
        } finally {
            cursorDUI84.close();
            fsJiNjANOZ7qYn.q1ORKN();
        }
    }

    @Override // com.aa.db.dao.AnumatiTransactionsDao
    public Integer deleteAccount(String str) {
        this.__db.assertNotSuspendingTransaction();
        W7Cnq5 w7Cnq5Acquire = this.__preparedStmtOfDeleteAccount.acquire();
        if (str == null) {
            w7Cnq5Acquire.eImdmIyv(1);
        } else {
            w7Cnq5Acquire.oG3PNj(1, str);
        }
        this.__db.beginTransaction();
        try {
            Integer numValueOf = Integer.valueOf(w7Cnq5Acquire.hOK23P5());
            this.__db.setTransactionSuccessful();
            return numValueOf;
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteAccount.release(w7Cnq5Acquire);
        }
    }

    @Override // com.aa.db.dao.AnumatiTransactionsDao
    public Integer deleteAllBasedOnConsentId(String str) {
        this.__db.assertNotSuspendingTransaction();
        W7Cnq5 w7Cnq5Acquire = this.__preparedStmtOfDeleteAllBasedOnConsentId.acquire();
        if (str == null) {
            w7Cnq5Acquire.eImdmIyv(1);
        } else {
            w7Cnq5Acquire.oG3PNj(1, str);
        }
        this.__db.beginTransaction();
        try {
            Integer numValueOf = Integer.valueOf(w7Cnq5Acquire.hOK23P5());
            this.__db.setTransactionSuccessful();
            return numValueOf;
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteAllBasedOnConsentId.release(w7Cnq5Acquire);
        }
    }

    @Override // com.aa.db.dao.AnumatiTransactionsDao
    public NUIvmoc<Integer> deleteLocalData() {
        return NUIvmoc.eLbhX59K(new Callable<Integer>() { // from class: com.aa.db.dao.AnumatiTransactionsDao_Impl.5
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public Integer call() throws Exception {
                W7Cnq5 w7Cnq5Acquire = AnumatiTransactionsDao_Impl.this.__preparedStmtOfDeleteLocalData.acquire();
                AnumatiTransactionsDao_Impl.this.__db.beginTransaction();
                try {
                    Integer numValueOf = Integer.valueOf(w7Cnq5Acquire.hOK23P5());
                    AnumatiTransactionsDao_Impl.this.__db.setTransactionSuccessful();
                    return numValueOf;
                } finally {
                    AnumatiTransactionsDao_Impl.this.__db.endTransaction();
                    AnumatiTransactionsDao_Impl.this.__preparedStmtOfDeleteLocalData.release(w7Cnq5Acquire);
                }
            }
        });
    }

    @Override // com.aa.db.dao.AnumatiTransactionsDao
    public ZKBAd getAll() {
        final FsJiNjAN fsJiNjANOZ7qYn = FsJiNjAN.oZ7qYn("SELECT * FROM anumati_transaction", 0);
        return this.__db.getInvalidationTracker().uTIfLNK0(new String[]{"anumati_transaction"}, false, new Callable<List<AnumatiTransaction>>() { // from class: com.aa.db.dao.AnumatiTransactionsDao_Impl.6
            public void finalize() {
                fsJiNjANOZ7qYn.q1ORKN();
            }

            @Override // java.util.concurrent.Callable
            public List<AnumatiTransaction> call() throws Exception {
                Cursor cursorDUI84 = AAnYcst.dUI84(AnumatiTransactionsDao_Impl.this.__db, fsJiNjANOZ7qYn, false, null);
                try {
                    int iIvfTYNl = MY3jR.ivfTYNl(cursorDUI84, "consentId");
                    int iIvfTYNl2 = MY3jR.ivfTYNl(cursorDUI84, "masked_acc_no");
                    int iIvfTYNl3 = MY3jR.ivfTYNl(cursorDUI84, "fipId");
                    int iIvfTYNl4 = MY3jR.ivfTYNl(cursorDUI84, "txns");
                    int iIvfTYNl5 = MY3jR.ivfTYNl(cursorDUI84, SFConstants.UPI_LITE_BALANCE);
                    int iIvfTYNl6 = MY3jR.ivfTYNl(cursorDUI84, "created");
                    int iIvfTYNl7 = MY3jR.ivfTYNl(cursorDUI84, "updated");
                    int iIvfTYNl8 = MY3jR.ivfTYNl(cursorDUI84, "dob");
                    int iIvfTYNl9 = MY3jR.ivfTYNl(cursorDUI84, CJRConstants.PASS_ACCT_TYPE);
                    int iIvfTYNl10 = MY3jR.ivfTYNl(cursorDUI84, "FI-fromDate");
                    int iIvfTYNl11 = MY3jR.ivfTYNl(cursorDUI84, "FI-toDate");
                    int iIvfTYNl12 = MY3jR.ivfTYNl(cursorDUI84, "linkRefNumber");
                    ArrayList arrayList = new ArrayList(cursorDUI84.getCount());
                    while (cursorDUI84.moveToNext()) {
                        arrayList.add(new AnumatiTransaction(cursorDUI84.isNull(iIvfTYNl) ? null : cursorDUI84.getString(iIvfTYNl), cursorDUI84.isNull(iIvfTYNl2) ? null : cursorDUI84.getString(iIvfTYNl2), cursorDUI84.isNull(iIvfTYNl3) ? null : cursorDUI84.getString(iIvfTYNl3), cursorDUI84.isNull(iIvfTYNl4) ? null : cursorDUI84.getString(iIvfTYNl4), cursorDUI84.getDouble(iIvfTYNl5), cursorDUI84.isNull(iIvfTYNl6) ? null : cursorDUI84.getString(iIvfTYNl6), cursorDUI84.isNull(iIvfTYNl7) ? null : cursorDUI84.getString(iIvfTYNl7), cursorDUI84.isNull(iIvfTYNl8) ? null : cursorDUI84.getString(iIvfTYNl8), cursorDUI84.isNull(iIvfTYNl9) ? null : cursorDUI84.getString(iIvfTYNl9), cursorDUI84.isNull(iIvfTYNl10) ? null : cursorDUI84.getString(iIvfTYNl10), cursorDUI84.isNull(iIvfTYNl11) ? null : cursorDUI84.getString(iIvfTYNl11), cursorDUI84.isNull(iIvfTYNl12) ? null : cursorDUI84.getString(iIvfTYNl12)));
                    }
                    return arrayList;
                } finally {
                    cursorDUI84.close();
                }
            }
        });
    }

    @Override // com.aa.db.dao.AnumatiTransactionsDao
    public N1vNRFSd<List<AnumatiTransaction>> getAllForAnalysis() {
        final FsJiNjAN fsJiNjANOZ7qYn = FsJiNjAN.oZ7qYn("SELECT * FROM anumati_transaction", 0);
        return RFQ3AA8.eLbhX59K(this.__db, false, new String[]{"anumati_transaction"}, new Callable<List<AnumatiTransaction>>() { // from class: com.aa.db.dao.AnumatiTransactionsDao_Impl.7
            public void finalize() {
                fsJiNjANOZ7qYn.q1ORKN();
            }

            @Override // java.util.concurrent.Callable
            public List<AnumatiTransaction> call() throws Exception {
                Cursor cursorDUI84 = AAnYcst.dUI84(AnumatiTransactionsDao_Impl.this.__db, fsJiNjANOZ7qYn, false, null);
                try {
                    int iIvfTYNl = MY3jR.ivfTYNl(cursorDUI84, "consentId");
                    int iIvfTYNl2 = MY3jR.ivfTYNl(cursorDUI84, "masked_acc_no");
                    int iIvfTYNl3 = MY3jR.ivfTYNl(cursorDUI84, "fipId");
                    int iIvfTYNl4 = MY3jR.ivfTYNl(cursorDUI84, "txns");
                    int iIvfTYNl5 = MY3jR.ivfTYNl(cursorDUI84, SFConstants.UPI_LITE_BALANCE);
                    int iIvfTYNl6 = MY3jR.ivfTYNl(cursorDUI84, "created");
                    int iIvfTYNl7 = MY3jR.ivfTYNl(cursorDUI84, "updated");
                    int iIvfTYNl8 = MY3jR.ivfTYNl(cursorDUI84, "dob");
                    int iIvfTYNl9 = MY3jR.ivfTYNl(cursorDUI84, CJRConstants.PASS_ACCT_TYPE);
                    int iIvfTYNl10 = MY3jR.ivfTYNl(cursorDUI84, "FI-fromDate");
                    int iIvfTYNl11 = MY3jR.ivfTYNl(cursorDUI84, "FI-toDate");
                    int iIvfTYNl12 = MY3jR.ivfTYNl(cursorDUI84, "linkRefNumber");
                    ArrayList arrayList = new ArrayList(cursorDUI84.getCount());
                    while (cursorDUI84.moveToNext()) {
                        arrayList.add(new AnumatiTransaction(cursorDUI84.isNull(iIvfTYNl) ? null : cursorDUI84.getString(iIvfTYNl), cursorDUI84.isNull(iIvfTYNl2) ? null : cursorDUI84.getString(iIvfTYNl2), cursorDUI84.isNull(iIvfTYNl3) ? null : cursorDUI84.getString(iIvfTYNl3), cursorDUI84.isNull(iIvfTYNl4) ? null : cursorDUI84.getString(iIvfTYNl4), cursorDUI84.getDouble(iIvfTYNl5), cursorDUI84.isNull(iIvfTYNl6) ? null : cursorDUI84.getString(iIvfTYNl6), cursorDUI84.isNull(iIvfTYNl7) ? null : cursorDUI84.getString(iIvfTYNl7), cursorDUI84.isNull(iIvfTYNl8) ? null : cursorDUI84.getString(iIvfTYNl8), cursorDUI84.isNull(iIvfTYNl9) ? null : cursorDUI84.getString(iIvfTYNl9), cursorDUI84.isNull(iIvfTYNl10) ? null : cursorDUI84.getString(iIvfTYNl10), cursorDUI84.isNull(iIvfTYNl11) ? null : cursorDUI84.getString(iIvfTYNl11), cursorDUI84.isNull(iIvfTYNl12) ? null : cursorDUI84.getString(iIvfTYNl12)));
                    }
                    return arrayList;
                } finally {
                    cursorDUI84.close();
                }
            }
        });
    }

    @Override // com.aa.db.dao.AnumatiTransactionsDao
    public Double getBalanceSum() {
        FsJiNjAN fsJiNjANOZ7qYn = FsJiNjAN.oZ7qYn("SELECT sum(balance) FROM anumati_transaction", 0);
        this.__db.assertNotSuspendingTransaction();
        Double dValueOf = null;
        Cursor cursorDUI84 = AAnYcst.dUI84(this.__db, fsJiNjANOZ7qYn, false, null);
        try {
            if (cursorDUI84.moveToFirst() && !cursorDUI84.isNull(0)) {
                dValueOf = Double.valueOf(cursorDUI84.getDouble(0));
            }
            return dValueOf;
        } finally {
            cursorDUI84.close();
            fsJiNjANOZ7qYn.q1ORKN();
        }
    }

    @Override // com.aa.db.dao.AnumatiTransactionsDao
    public Double getBalanceSumFiltered(String str) {
        FsJiNjAN fsJiNjANOZ7qYn = FsJiNjAN.oZ7qYn("SELECT sum(balance) FROM anumati_transaction WHERE consentId IN (?)", 1);
        if (str == null) {
            fsJiNjANOZ7qYn.eImdmIyv(1);
        } else {
            fsJiNjANOZ7qYn.oG3PNj(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        Double dValueOf = null;
        Cursor cursorDUI84 = AAnYcst.dUI84(this.__db, fsJiNjANOZ7qYn, false, null);
        try {
            if (cursorDUI84.moveToFirst() && !cursorDUI84.isNull(0)) {
                dValueOf = Double.valueOf(cursorDUI84.getDouble(0));
            }
            return dValueOf;
        } finally {
            cursorDUI84.close();
            fsJiNjANOZ7qYn.q1ORKN();
        }
    }

    @Override // com.aa.db.dao.AnumatiTransactionsDao
    public String getConsentId(String str) {
        FsJiNjAN fsJiNjANOZ7qYn = FsJiNjAN.oZ7qYn("SELECT consentId FROM anumati_transaction WHERE masked_acc_no=?", 1);
        if (str == null) {
            fsJiNjANOZ7qYn.eImdmIyv(1);
        } else {
            fsJiNjANOZ7qYn.oG3PNj(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        String string = null;
        Cursor cursorDUI84 = AAnYcst.dUI84(this.__db, fsJiNjANOZ7qYn, false, null);
        try {
            if (cursorDUI84.moveToFirst() && !cursorDUI84.isNull(0)) {
                string = cursorDUI84.getString(0);
            }
            return string;
        } finally {
            cursorDUI84.close();
            fsJiNjANOZ7qYn.q1ORKN();
        }
    }

    @Override // com.aa.db.dao.AnumatiTransactionsDao
    public Integer isBalanceExist() {
        FsJiNjAN fsJiNjANOZ7qYn = FsJiNjAN.oZ7qYn("SELECT EXISTS (SELECT * FROM anumati_transaction)", 0);
        this.__db.assertNotSuspendingTransaction();
        Integer numValueOf = null;
        Cursor cursorDUI84 = AAnYcst.dUI84(this.__db, fsJiNjANOZ7qYn, false, null);
        try {
            if (cursorDUI84.moveToFirst() && !cursorDUI84.isNull(0)) {
                numValueOf = Integer.valueOf(cursorDUI84.getInt(0));
            }
            return numValueOf;
        } finally {
            cursorDUI84.close();
            fsJiNjANOZ7qYn.q1ORKN();
        }
    }

    @Override // com.aa.db.dao.AnumatiTransactionsDao
    public Integer isBalanceExist(String str) {
        FsJiNjAN fsJiNjANOZ7qYn = FsJiNjAN.oZ7qYn("SELECT EXISTS (SELECT * FROM anumati_transaction WHERE consentId IN (?))", 1);
        if (str == null) {
            fsJiNjANOZ7qYn.eImdmIyv(1);
        } else {
            fsJiNjANOZ7qYn.oG3PNj(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        Integer numValueOf = null;
        Cursor cursorDUI84 = AAnYcst.dUI84(this.__db, fsJiNjANOZ7qYn, false, null);
        try {
            if (cursorDUI84.moveToFirst() && !cursorDUI84.isNull(0)) {
                numValueOf = Integer.valueOf(cursorDUI84.getInt(0));
            }
            return numValueOf;
        } finally {
            cursorDUI84.close();
            fsJiNjANOZ7qYn.q1ORKN();
        }
    }
}
