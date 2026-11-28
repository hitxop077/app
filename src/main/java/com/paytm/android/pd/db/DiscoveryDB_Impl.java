package com.paytm.android.pd.db;

import Jq.nWf.npHpAFFKC;
import Q3.Lx1jI;
import androidx.room.NUIvmoc;
import androidx.room.UvR31Td;
import com.paytm.contactsSdk.constant.ContactsConstant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.utils.SFConstants;
import p497q7.SFMiYa;
import subv8.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class DiscoveryDB_Impl extends DiscoveryDB {
    public volatile Q3.MY3jR eszJ2B0a;

    @Override // androidx.room.Qq2TyU2J
    public void clearAllTables() {
        super.performClear(false, "TBL_REMINDERS");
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
        map.put(Q3.MY3jR.class, Lx1jI.bsO5Vo());
        return map;
    }

    @Override // com.paytm.android.pd.db.DiscoveryDB
    public Q3.MY3jR rJCQt16() {
        Q3.MY3jR mY3jR;
        if (this.eszJ2B0a != null) {
            return this.eszJ2B0a;
        }
        synchronized (this) {
            try {
                if (this.eszJ2B0a == null) {
                    this.eszJ2B0a = new Lx1jI(this);
                }
                mY3jR = this.eszJ2B0a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return mY3jR;
    }

    @Override // androidx.room.Qq2TyU2J
    public NUIvmoc createInvalidationTracker() {
        return new NUIvmoc(this, new HashMap(0), new HashMap(0), npHpAFFKC.SxpvkVbvRzCYqO);
    }

    @Override // androidx.room.Qq2TyU2J
    public UvR31Td createOpenDelegate() {
        return new MY3jR(2, "493c75d4c6e047c0b0322edc4ba4fb07", "22007f6ac8f43d772b174269e603f427");
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public class MY3jR extends UvR31Td {
        public MY3jR(int i10, String str, String str2) {
            super(i10, str, str2);
        }

        @Override // androidx.room.UvR31Td
        public void createAllTables(AAnYcst aAnYcst) {
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS `TBL_REMINDERS` (`identifier` TEXT NOT NULL, `recPayId` TEXT, `recurrenceDay` INTEGER, `recurrenceType` INTEGER, `amount` REAL, `payeeName` TEXT, `payeeUserId` TEXT, `payeeMobileNo` TEXT, `payeeVpa` TEXT, `payeeAccountRefId` TEXT, `payeeMid` TEXT, `txnType` TEXT, `ctas` TEXT, `tags` TEXT, `lastTxnAmount` REAL, `lastTxnTimeMillis` INTEGER, `markPaidAtMillis` INTEGER, `payeeLogoUrl` TEXT, `status` INTEGER, `reminderType` INTEGER, `score` INTEGER, `sourceType` INTEGER, `expiryTimeMillis` INTEGER, `type` INTEGER NOT NULL, `contactUri` TEXT, `contactUrl` TEXT, `createdOn` INTEGER, `updatedOn` INTEGER, PRIMARY KEY(`identifier`))");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE INDEX IF NOT EXISTS `index_TBL_REMINDERS_identifier` ON `TBL_REMINDERS` (`identifier`)");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE INDEX IF NOT EXISTS `index_TBL_REMINDERS_reminderType` ON `TBL_REMINDERS` (`reminderType`)");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '493c75d4c6e047c0b0322edc4ba4fb07')");
        }

        @Override // androidx.room.UvR31Td
        public void dropAllTables(AAnYcst aAnYcst) {
            subv8.MY3jR.eszJ2B0a(aAnYcst, "DROP TABLE IF EXISTS `TBL_REMINDERS`");
        }

        @Override // androidx.room.UvR31Td
        public void onOpen(AAnYcst aAnYcst) {
            DiscoveryDB_Impl.this.internalInitInvalidationTracker(aAnYcst);
        }

        @Override // androidx.room.UvR31Td
        public void onPreMigrate(AAnYcst aAnYcst) {
            androidx.room.util.AAnYcst.aXYSYCVY(aAnYcst);
        }

        @Override // androidx.room.UvR31Td
        public UvR31Td.MY3jR onValidateSchema(AAnYcst aAnYcst) {
            HashMap map = new HashMap(28);
            map.put("identifier", new androidx.room.util.NUIvmoc.MY3jR("identifier", SFConstants.TEXT_FORMAT, true, 1, null, 1));
            map.put("recPayId", new androidx.room.util.NUIvmoc.MY3jR("recPayId", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put("recurrenceDay", new androidx.room.util.NUIvmoc.MY3jR("recurrenceDay", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map.put("recurrenceType", new androidx.room.util.NUIvmoc.MY3jR("recurrenceType", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map.put("amount", new androidx.room.util.NUIvmoc.MY3jR("amount", "REAL", false, 0, null, 1));
            map.put("payeeName", new androidx.room.util.NUIvmoc.MY3jR("payeeName", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put("payeeUserId", new androidx.room.util.NUIvmoc.MY3jR("payeeUserId", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put("payeeMobileNo", new androidx.room.util.NUIvmoc.MY3jR("payeeMobileNo", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put(SDKConstants.PAYEE_VPA, new androidx.room.util.NUIvmoc.MY3jR(SDKConstants.PAYEE_VPA, SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put("payeeAccountRefId", new androidx.room.util.NUIvmoc.MY3jR("payeeAccountRefId", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put("payeeMid", new androidx.room.util.NUIvmoc.MY3jR("payeeMid", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put("txnType", new androidx.room.util.NUIvmoc.MY3jR("txnType", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put("ctas", new androidx.room.util.NUIvmoc.MY3jR("ctas", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put("tags", new androidx.room.util.NUIvmoc.MY3jR("tags", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put("lastTxnAmount", new androidx.room.util.NUIvmoc.MY3jR("lastTxnAmount", "REAL", false, 0, null, 1));
            map.put("lastTxnTimeMillis", new androidx.room.util.NUIvmoc.MY3jR("lastTxnTimeMillis", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map.put("markPaidAtMillis", new androidx.room.util.NUIvmoc.MY3jR("markPaidAtMillis", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map.put("payeeLogoUrl", new androidx.room.util.NUIvmoc.MY3jR("payeeLogoUrl", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put("status", new androidx.room.util.NUIvmoc.MY3jR("status", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map.put("reminderType", new androidx.room.util.NUIvmoc.MY3jR("reminderType", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map.put(ContactsConstant.SCORE, new androidx.room.util.NUIvmoc.MY3jR(ContactsConstant.SCORE, SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map.put("sourceType", new androidx.room.util.NUIvmoc.MY3jR("sourceType", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map.put("expiryTimeMillis", new androidx.room.util.NUIvmoc.MY3jR("expiryTimeMillis", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map.put("type", new androidx.room.util.NUIvmoc.MY3jR("type", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map.put("contactUri", new androidx.room.util.NUIvmoc.MY3jR("contactUri", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put("contactUrl", new androidx.room.util.NUIvmoc.MY3jR("contactUrl", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put("createdOn", new androidx.room.util.NUIvmoc.MY3jR("createdOn", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map.put("updatedOn", new androidx.room.util.NUIvmoc.MY3jR("updatedOn", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            HashSet hashSet = new HashSet(0);
            HashSet hashSet2 = new HashSet(2);
            hashSet2.add(new androidx.room.util.NUIvmoc.LNd998w("index_TBL_REMINDERS_identifier", false, Arrays.asList("identifier"), Arrays.asList("ASC")));
            hashSet2.add(new androidx.room.util.NUIvmoc.LNd998w("index_TBL_REMINDERS_reminderType", false, Arrays.asList("reminderType"), Arrays.asList("ASC")));
            androidx.room.util.NUIvmoc nUIvmoc = new androidx.room.util.NUIvmoc("TBL_REMINDERS", map, hashSet, hashSet2);
            androidx.room.util.NUIvmoc nUIvmocAXYSYCVY = androidx.room.util.NUIvmoc.aXYSYCVY(aAnYcst, "TBL_REMINDERS");
            if (nUIvmoc.equals(nUIvmocAXYSYCVY)) {
                return new UvR31Td.MY3jR(true, null);
            }
            return new UvR31Td.MY3jR(false, "TBL_REMINDERS(com.paytm.android.pd.tomobilenew.reminders.models.db.ReminderEntry).\n Expected:\n" + nUIvmoc + "\n Found:\n" + nUIvmocAXYSYCVY);
        }

        @Override // androidx.room.UvR31Td
        public void onCreate(AAnYcst aAnYcst) {
        }

        @Override // androidx.room.UvR31Td
        public void onPostMigrate(AAnYcst aAnYcst) {
        }
    }
}
