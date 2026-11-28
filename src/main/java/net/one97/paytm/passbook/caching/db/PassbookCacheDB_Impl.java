package net.one97.paytm.passbook.caching.db;

import androidx.room.NUIvmoc;
import androidx.room.UvR31Td;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.one97.paytm.passbook.caching.db.upiSearchSuggestions.HicDZW;
import net.one97.paytm.passbook.caching.db.upiSearchSuggestions.RFQ3AA8;
import net.one97.paytm.passbook.caching.db.uthDetailsFeedback.XbU7b;
import net.one97.paytm.passbook.caching.db.uthListing.PNhZ1c;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.storefront.utils.SFConstants;
import p497q7.SFMiYa;
import subv8.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class PassbookCacheDB_Impl extends PassbookCacheDB {
    public volatile net.one97.paytm.passbook.caching.db.uthDetailsFeedback.MY3jR dUI84;
    public volatile RFQ3AA8 ivfTYNl;
    public volatile net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8 osx7Pl0E;
    public volatile net.one97.paytm.passbook.caching.db.searchSuggestions.RFQ3AA8 zDWsfFRp;

    @Override // net.one97.paytm.passbook.caching.db.PassbookCacheDB
    public net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8 bsO5Vo() {
        net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8 rfq3aa8;
        if (this.osx7Pl0E != null) {
            return this.osx7Pl0E;
        }
        synchronized (this) {
            try {
                if (this.osx7Pl0E == null) {
                    this.osx7Pl0E = new PNhZ1c(this);
                }
                rfq3aa8 = this.osx7Pl0E;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return rfq3aa8;
    }

    @Override // net.one97.paytm.passbook.caching.db.PassbookCacheDB
    public RFQ3AA8 c1pvtY() {
        RFQ3AA8 rfq3aa8;
        if (this.ivfTYNl != null) {
            return this.ivfTYNl;
        }
        synchronized (this) {
            try {
                if (this.ivfTYNl == null) {
                    this.ivfTYNl = new HicDZW(this);
                }
                rfq3aa8 = this.ivfTYNl;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return rfq3aa8;
    }

    @Override // androidx.room.Qq2TyU2J
    public void clearAllTables() {
        super.performClear(true, "SearchSuggestionsCache", "UPISearchSuggestionsCache", "UthListingEntity", "UthInstrumentEntity", "FeedbackUthDetails");
    }

    @Override // androidx.room.Qq2TyU2J
    public NUIvmoc createInvalidationTracker() {
        return new NUIvmoc(this, new HashMap(0), new HashMap(0), "SearchSuggestionsCache", "UPISearchSuggestionsCache", "UthListingEntity", "UthInstrumentEntity", "FeedbackUthDetails");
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
        map.put(net.one97.paytm.passbook.caching.db.searchSuggestions.RFQ3AA8.class, net.one97.paytm.passbook.caching.db.searchSuggestions.HicDZW.qLLw0g());
        map.put(RFQ3AA8.class, HicDZW.qLLw0g());
        map.put(net.one97.paytm.passbook.caching.db.uthListing.RFQ3AA8.class, PNhZ1c.qTUhfZ());
        map.put(net.one97.paytm.passbook.caching.db.uthDetailsFeedback.MY3jR.class, XbU7b.rjljd6i());
        return map;
    }

    @Override // net.one97.paytm.passbook.caching.db.PassbookCacheDB
    public net.one97.paytm.passbook.caching.db.uthDetailsFeedback.MY3jR n84TFkA9() {
        net.one97.paytm.passbook.caching.db.uthDetailsFeedback.MY3jR mY3jR;
        if (this.dUI84 != null) {
            return this.dUI84;
        }
        synchronized (this) {
            try {
                if (this.dUI84 == null) {
                    this.dUI84 = new XbU7b(this);
                }
                mY3jR = this.dUI84;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return mY3jR;
    }

    @Override // net.one97.paytm.passbook.caching.db.PassbookCacheDB
    public net.one97.paytm.passbook.caching.db.searchSuggestions.RFQ3AA8 sMxPLer() {
        net.one97.paytm.passbook.caching.db.searchSuggestions.RFQ3AA8 rfq3aa8;
        if (this.zDWsfFRp != null) {
            return this.zDWsfFRp;
        }
        synchronized (this) {
            try {
                if (this.zDWsfFRp == null) {
                    this.zDWsfFRp = new net.one97.paytm.passbook.caching.db.searchSuggestions.HicDZW(this);
                }
                rfq3aa8 = this.zDWsfFRp;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return rfq3aa8;
    }

    @Override // androidx.room.Qq2TyU2J
    public UvR31Td createOpenDelegate() {
        return new MY3jR(21, "dc01e7c4b867fd991fee3c4b054282af", "b44adcaf5d21fbf4ff2b83e5849a6599");
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends UvR31Td {
        public MY3jR(int i10, String str, String str2) {
            super(i10, str, str2);
        }

        @Override // androidx.room.UvR31Td
        public void createAllTables(AAnYcst aAnYcst) {
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS `SearchSuggestionsCache` (`searchQueryName` TEXT NOT NULL, `searchQueryDate` INTEGER NOT NULL, `isFromAutoComplete` INTEGER NOT NULL, `phoneNumber` TEXT, `searchFields` TEXT, PRIMARY KEY(`searchQueryName`))");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS `UPISearchSuggestionsCache` (`searchQueryName` TEXT NOT NULL, `searchQueryDate` INTEGER NOT NULL, `isFromAutoComplete` INTEGER NOT NULL, `phoneNumber` TEXT, `upiIdentifier` TEXT NOT NULL, `searchFields` TEXT, PRIMARY KEY(`searchQueryName`))");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS `UthListingEntity` (`txnId` TEXT NOT NULL, `sourceTxnId` TEXT NOT NULL, `amount` REAL, `txnIndicator` INTEGER, `identifier` TEXT, `countryCode` TEXT, `mobileNumber` TEXT, `secondPartyInfo` TEXT, `statusKey` INTEGER, `narration` TEXT, `streamSource` TEXT, `txnCategory` INTEGER, `maskAmount` INTEGER, `docUpdatedDate` INTEGER, `txnDate` INTEGER NOT NULL DEFAULT 0, `ctasMap` TEXT, `txnActionLabel` TEXT, `userInstrumentInfo` TEXT, `searchableStrings` TEXT, `txnTag` TEXT, `isHiddenTxn` INTEGER, `remarks` TEXT, `errorCode` TEXT, `repeatPaymentUrl` TEXT, `txnType` INTEGER, `isSelfTransfer` INTEGER, `txnMode` INTEGER NOT NULL DEFAULT 0, `dedupeCategory` INTEGER NOT NULL DEFAULT 0, `localTxnValidity` INTEGER, `transactionInstrument` TEXT, `firstPartyInfo` TEXT, `message` TEXT, `verticalId` TEXT NOT NULL DEFAULT 'TPAP_PASSBOOK', `metaData` TEXT, `instrumentResId` INTEGER, `metaData_info_1` TEXT, `metaData_info_2` TEXT, `boolFlag_1` INTEGER, `boolFlag_2` INTEGER, `shortIntValue_1` INTEGER, `shortIntValue_2` INTEGER, `longIntValue_1` INTEGER, `longIntValue_2` INTEGER, `modelData_1` TEXT, `modelData_2` TEXT, PRIMARY KEY(`sourceTxnId`))");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS `UthInstrumentEntity` (`sourceTxnId` TEXT NOT NULL, `instrumentType` INTEGER, `subInstrumentType` INTEGER, `identifier` TEXT, `accountType` TEXT, `logoUrl` TEXT, `instrumentName` TEXT, `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, FOREIGN KEY(`sourceTxnId`) REFERENCES `UthListingEntity`(`sourceTxnId`) ON UPDATE CASCADE ON DELETE CASCADE )");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS `FeedbackUthDetails` (`txnId` TEXT NOT NULL, `isFeedbackPositive` INTEGER NOT NULL, `feedbackUpdatedAt` INTEGER NOT NULL, PRIMARY KEY(`txnId`))");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'dc01e7c4b867fd991fee3c4b054282af')");
        }

        @Override // androidx.room.UvR31Td
        public void dropAllTables(AAnYcst aAnYcst) {
            subv8.MY3jR.eszJ2B0a(aAnYcst, "DROP TABLE IF EXISTS `SearchSuggestionsCache`");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "DROP TABLE IF EXISTS `UPISearchSuggestionsCache`");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "DROP TABLE IF EXISTS `UthListingEntity`");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "DROP TABLE IF EXISTS `UthInstrumentEntity`");
            subv8.MY3jR.eszJ2B0a(aAnYcst, "DROP TABLE IF EXISTS `FeedbackUthDetails`");
        }

        @Override // androidx.room.UvR31Td
        public void onOpen(AAnYcst aAnYcst) {
            subv8.MY3jR.eszJ2B0a(aAnYcst, "PRAGMA foreign_keys = ON");
            PassbookCacheDB_Impl.this.internalInitInvalidationTracker(aAnYcst);
        }

        @Override // androidx.room.UvR31Td
        public void onPreMigrate(AAnYcst aAnYcst) {
            androidx.room.util.AAnYcst.aXYSYCVY(aAnYcst);
        }

        @Override // androidx.room.UvR31Td
        public UvR31Td.MY3jR onValidateSchema(AAnYcst aAnYcst) {
            HashMap map = new HashMap(5);
            map.put("searchQueryName", new androidx.room.util.NUIvmoc.MY3jR("searchQueryName", SFConstants.TEXT_FORMAT, true, 1, null, 1));
            map.put("searchQueryDate", new androidx.room.util.NUIvmoc.MY3jR("searchQueryDate", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map.put("isFromAutoComplete", new androidx.room.util.NUIvmoc.MY3jR("isFromAutoComplete", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map.put("phoneNumber", new androidx.room.util.NUIvmoc.MY3jR("phoneNumber", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map.put("searchFields", new androidx.room.util.NUIvmoc.MY3jR("searchFields", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            androidx.room.util.NUIvmoc nUIvmoc = new androidx.room.util.NUIvmoc("SearchSuggestionsCache", map, new HashSet(0), new HashSet(0));
            androidx.room.util.NUIvmoc nUIvmocAXYSYCVY = androidx.room.util.NUIvmoc.aXYSYCVY(aAnYcst, "SearchSuggestionsCache");
            if (!nUIvmoc.equals(nUIvmocAXYSYCVY)) {
                return new UvR31Td.MY3jR(false, "SearchSuggestionsCache(net.one97.paytm.passbook.caching.db.searchSuggestions.SearchSuggestionsCache).\n Expected:\n" + nUIvmoc + "\n Found:\n" + nUIvmocAXYSYCVY);
            }
            HashMap map2 = new HashMap(6);
            map2.put("searchQueryName", new androidx.room.util.NUIvmoc.MY3jR("searchQueryName", SFConstants.TEXT_FORMAT, true, 1, null, 1));
            map2.put("searchQueryDate", new androidx.room.util.NUIvmoc.MY3jR("searchQueryDate", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map2.put("isFromAutoComplete", new androidx.room.util.NUIvmoc.MY3jR("isFromAutoComplete", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map2.put("phoneNumber", new androidx.room.util.NUIvmoc.MY3jR("phoneNumber", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map2.put("upiIdentifier", new androidx.room.util.NUIvmoc.MY3jR("upiIdentifier", SFConstants.TEXT_FORMAT, true, 0, null, 1));
            map2.put("searchFields", new androidx.room.util.NUIvmoc.MY3jR("searchFields", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            androidx.room.util.NUIvmoc nUIvmoc2 = new androidx.room.util.NUIvmoc("UPISearchSuggestionsCache", map2, new HashSet(0), new HashSet(0));
            androidx.room.util.NUIvmoc nUIvmocAXYSYCVY2 = androidx.room.util.NUIvmoc.aXYSYCVY(aAnYcst, "UPISearchSuggestionsCache");
            if (!nUIvmoc2.equals(nUIvmocAXYSYCVY2)) {
                return new UvR31Td.MY3jR(false, "UPISearchSuggestionsCache(net.one97.paytm.passbook.caching.db.upiSearchSuggestions.UPISearchSuggestionsCache).\n Expected:\n" + nUIvmoc2 + "\n Found:\n" + nUIvmocAXYSYCVY2);
            }
            HashMap map3 = new HashMap(45);
            map3.put("txnId", new androidx.room.util.NUIvmoc.MY3jR("txnId", SFConstants.TEXT_FORMAT, true, 0, null, 1));
            map3.put("sourceTxnId", new androidx.room.util.NUIvmoc.MY3jR("sourceTxnId", SFConstants.TEXT_FORMAT, true, 1, null, 1));
            map3.put("amount", new androidx.room.util.NUIvmoc.MY3jR("amount", "REAL", false, 0, null, 1));
            map3.put("txnIndicator", new androidx.room.util.NUIvmoc.MY3jR("txnIndicator", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map3.put("identifier", new androidx.room.util.NUIvmoc.MY3jR("identifier", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("countryCode", new androidx.room.util.NUIvmoc.MY3jR("countryCode", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("mobileNumber", new androidx.room.util.NUIvmoc.MY3jR("mobileNumber", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("secondPartyInfo", new androidx.room.util.NUIvmoc.MY3jR("secondPartyInfo", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("statusKey", new androidx.room.util.NUIvmoc.MY3jR("statusKey", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map3.put("narration", new androidx.room.util.NUIvmoc.MY3jR("narration", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put(TxnTagBottomSheetV3.STREAM_SOURCE, new androidx.room.util.NUIvmoc.MY3jR(TxnTagBottomSheetV3.STREAM_SOURCE, SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put(p524r4.HicDZW.KEY_TXN_CATEGORY, new androidx.room.util.NUIvmoc.MY3jR(p524r4.HicDZW.KEY_TXN_CATEGORY, SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map3.put("maskAmount", new androidx.room.util.NUIvmoc.MY3jR("maskAmount", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map3.put("docUpdatedDate", new androidx.room.util.NUIvmoc.MY3jR("docUpdatedDate", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map3.put("txnDate", new androidx.room.util.NUIvmoc.MY3jR("txnDate", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, "0", 1));
            map3.put("ctasMap", new androidx.room.util.NUIvmoc.MY3jR("ctasMap", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("txnActionLabel", new androidx.room.util.NUIvmoc.MY3jR("txnActionLabel", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("userInstrumentInfo", new androidx.room.util.NUIvmoc.MY3jR("userInstrumentInfo", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("searchableStrings", new androidx.room.util.NUIvmoc.MY3jR("searchableStrings", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("txnTag", new androidx.room.util.NUIvmoc.MY3jR("txnTag", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("isHiddenTxn", new androidx.room.util.NUIvmoc.MY3jR("isHiddenTxn", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map3.put("remarks", new androidx.room.util.NUIvmoc.MY3jR("remarks", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("errorCode", new androidx.room.util.NUIvmoc.MY3jR("errorCode", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("repeatPaymentUrl", new androidx.room.util.NUIvmoc.MY3jR("repeatPaymentUrl", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("txnType", new androidx.room.util.NUIvmoc.MY3jR("txnType", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map3.put("isSelfTransfer", new androidx.room.util.NUIvmoc.MY3jR("isSelfTransfer", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map3.put("txnMode", new androidx.room.util.NUIvmoc.MY3jR("txnMode", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, "0", 1));
            map3.put("dedupeCategory", new androidx.room.util.NUIvmoc.MY3jR("dedupeCategory", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, "0", 1));
            map3.put("localTxnValidity", new androidx.room.util.NUIvmoc.MY3jR("localTxnValidity", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map3.put("transactionInstrument", new androidx.room.util.NUIvmoc.MY3jR("transactionInstrument", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("firstPartyInfo", new androidx.room.util.NUIvmoc.MY3jR("firstPartyInfo", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("message", new androidx.room.util.NUIvmoc.MY3jR("message", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put(SFMiYa.CST_NEW_FLOW_VERTICAL_ID, new androidx.room.util.NUIvmoc.MY3jR(SFMiYa.CST_NEW_FLOW_VERTICAL_ID, SFConstants.TEXT_FORMAT, true, 0, "'TPAP_PASSBOOK'", 1));
            map3.put("metaData", new androidx.room.util.NUIvmoc.MY3jR("metaData", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("instrumentResId", new androidx.room.util.NUIvmoc.MY3jR("instrumentResId", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map3.put("metaData_info_1", new androidx.room.util.NUIvmoc.MY3jR("metaData_info_1", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("metaData_info_2", new androidx.room.util.NUIvmoc.MY3jR("metaData_info_2", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("boolFlag_1", new androidx.room.util.NUIvmoc.MY3jR("boolFlag_1", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map3.put("boolFlag_2", new androidx.room.util.NUIvmoc.MY3jR("boolFlag_2", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map3.put("shortIntValue_1", new androidx.room.util.NUIvmoc.MY3jR("shortIntValue_1", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map3.put("shortIntValue_2", new androidx.room.util.NUIvmoc.MY3jR("shortIntValue_2", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map3.put("longIntValue_1", new androidx.room.util.NUIvmoc.MY3jR("longIntValue_1", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map3.put("longIntValue_2", new androidx.room.util.NUIvmoc.MY3jR("longIntValue_2", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map3.put("modelData_1", new androidx.room.util.NUIvmoc.MY3jR("modelData_1", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map3.put("modelData_2", new androidx.room.util.NUIvmoc.MY3jR("modelData_2", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            androidx.room.util.NUIvmoc nUIvmoc3 = new androidx.room.util.NUIvmoc("UthListingEntity", map3, new HashSet(0), new HashSet(0));
            androidx.room.util.NUIvmoc nUIvmocAXYSYCVY3 = androidx.room.util.NUIvmoc.aXYSYCVY(aAnYcst, "UthListingEntity");
            if (!nUIvmoc3.equals(nUIvmocAXYSYCVY3)) {
                return new UvR31Td.MY3jR(false, "UthListingEntity(net.one97.paytm.passbook.caching.db.uthListing.UthListingEntity).\n Expected:\n" + nUIvmoc3 + "\n Found:\n" + nUIvmocAXYSYCVY3);
            }
            HashMap map4 = new HashMap(8);
            map4.put("sourceTxnId", new androidx.room.util.NUIvmoc.MY3jR("sourceTxnId", SFConstants.TEXT_FORMAT, true, 0, null, 1));
            map4.put("instrumentType", new androidx.room.util.NUIvmoc.MY3jR("instrumentType", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map4.put("subInstrumentType", new androidx.room.util.NUIvmoc.MY3jR("subInstrumentType", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            map4.put("identifier", new androidx.room.util.NUIvmoc.MY3jR("identifier", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put(CJRConstants.PASS_ACCT_TYPE, new androidx.room.util.NUIvmoc.MY3jR(CJRConstants.PASS_ACCT_TYPE, SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("logoUrl", new androidx.room.util.NUIvmoc.MY3jR("logoUrl", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("instrumentName", new androidx.room.util.NUIvmoc.MY3jR("instrumentName", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            map4.put("id", new androidx.room.util.NUIvmoc.MY3jR("id", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 1, null, 1));
            HashSet hashSet = new HashSet(1);
            hashSet.add(new androidx.room.util.NUIvmoc.RFQ3AA8("UthListingEntity", "CASCADE", "CASCADE", Arrays.asList("sourceTxnId"), Arrays.asList("sourceTxnId")));
            androidx.room.util.NUIvmoc nUIvmoc4 = new androidx.room.util.NUIvmoc("UthInstrumentEntity", map4, hashSet, new HashSet(0));
            androidx.room.util.NUIvmoc nUIvmocAXYSYCVY4 = androidx.room.util.NUIvmoc.aXYSYCVY(aAnYcst, "UthInstrumentEntity");
            if (!nUIvmoc4.equals(nUIvmocAXYSYCVY4)) {
                return new UvR31Td.MY3jR(false, "UthInstrumentEntity(net.one97.paytm.passbook.caching.db.uthListing.UthInstrumentEntity).\n Expected:\n" + nUIvmoc4 + "\n Found:\n" + nUIvmocAXYSYCVY4);
            }
            HashMap map5 = new HashMap(3);
            map5.put("txnId", new androidx.room.util.NUIvmoc.MY3jR("txnId", SFConstants.TEXT_FORMAT, true, 1, null, 1));
            map5.put("isFeedbackPositive", new androidx.room.util.NUIvmoc.MY3jR("isFeedbackPositive", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            map5.put("feedbackUpdatedAt", new androidx.room.util.NUIvmoc.MY3jR("feedbackUpdatedAt", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            androidx.room.util.NUIvmoc nUIvmoc5 = new androidx.room.util.NUIvmoc("FeedbackUthDetails", map5, new HashSet(0), new HashSet(0));
            androidx.room.util.NUIvmoc nUIvmocAXYSYCVY5 = androidx.room.util.NUIvmoc.aXYSYCVY(aAnYcst, "FeedbackUthDetails");
            if (nUIvmoc5.equals(nUIvmocAXYSYCVY5)) {
                return new UvR31Td.MY3jR(true, null);
            }
            return new UvR31Td.MY3jR(false, "FeedbackUthDetails(net.one97.paytm.passbook.caching.db.uthDetailsFeedback.FeedbackUthDetails).\n Expected:\n" + nUIvmoc5 + "\n Found:\n" + nUIvmocAXYSYCVY5);
        }

        @Override // androidx.room.UvR31Td
        public void onCreate(AAnYcst aAnYcst) {
        }

        @Override // androidx.room.UvR31Td
        public void onPostMigrate(AAnYcst aAnYcst) {
        }
    }
}
