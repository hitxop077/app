package Xg;

import kotlin.jvm.internal.Intrinsics;
import p477pi.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR {
    public static final lf2n1xp.AAnYcst[] aXYSYCVY;
    public static final int eLbhX59K;
    public static final MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends lf2n1xp.AAnYcst {
        public AAnYcst(int i10, int i11) {
            super(i10, i11);
        }

        @Override // lf2n1xp.AAnYcst
        public void migrate(pg42gf77.RFQ3AA8 database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.qTUhfZ("DELETE FROM UthListingEntity");
            database.qTUhfZ("ALTER TABLE UthListingEntity ADD COLUMN searchableStrings TEXT DEFAULT NULL");
            database.qTUhfZ("ALTER TABLE UthListingEntity ADD COLUMN mccCode TEXT DEFAULT NULL");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends lf2n1xp.AAnYcst {
        public LNd998w(int i10, int i11) {
            super(i10, i11);
        }

        @Override // lf2n1xp.AAnYcst
        public void migrate(pg42gf77.RFQ3AA8 database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.qTUhfZ("ALTER TABLE `UthListingEntity` ADD COLUMN isHiddenTxn INTEGER DEFAULT false");
        }
    }

    /* JADX INFO: renamed from: Xg.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C0234MY3jR extends lf2n1xp.AAnYcst {
        public C0234MY3jR(int i10, int i11) {
            super(i10, i11);
        }

        @Override // lf2n1xp.AAnYcst
        public void migrate(pg42gf77.RFQ3AA8 database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.qTUhfZ("CREATE TABLE IF NOT EXISTS `FeedbackUthDetails` (`txnId` TEXT PRIMARY KEY NOT NULL, `isFeedbackPositive` INTEGER NOT NULL DEFAULT 0, `feedbackUpdatedAt` INTEGER NOT NULL DEFAULT 0)");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends lf2n1xp.AAnYcst {
        public N1vNRFSd(int i10, int i11) {
            super(i10, i11);
        }

        @Override // lf2n1xp.AAnYcst
        public void migrate(pg42gf77.RFQ3AA8 database) {
            Intrinsics.checkNotNullParameter(database, "database");
            net.one97.paytm.passbook.metadata.RFQ3AA8.eszJ2B0a.rjljd6i();
            HicDZW.eszJ2B0a.aXYSYCVY();
            database.qTUhfZ("DROP TABLE IF EXISTS UthInstrumentEntity");
            database.qTUhfZ("DROP TABLE IF EXISTS UthListingEntity");
            database.qTUhfZ("\n               CREATE TABLE IF NOT EXISTS `UthListingEntity` (\n                   `txnId` TEXT NOT NULL,\n                   `sourceTxnId` TEXT NOT NULL,\n                   `amount` REAL, `txnIndicator` INTEGER,\n                   `identifier` TEXT,\n                   `countryCode` TEXT,\n                   `mobileNumber` TEXT,\n                   `secondPartyInfo` TEXT,\n                   `statusKey` INTEGER,\n                   `narration` TEXT,\n                   `streamSource` TEXT,\n                   `txnCategory` INTEGER,\n                   `maskAmount` INTEGER,\n                   `docUpdatedDate` INTEGER,\n                   `txnDate` INTEGER NOT NULL DEFAULT 0,\n                   `ctasMap` TEXT,\n                   `txnActionLabel` TEXT,\n                   `userInstrumentInfo` TEXT,\n                   `isSelfTransfer` INTEGER,\n                   `searchableStrings` TEXT,\n                   `txnTag` TEXT,\n                   `isHiddenTxn` INTEGER,\n                   `remarks` TEXT,\n                   `errorCode` TEXT,\n                   `repeatPaymentUrl` TEXT,\n                   `txnType` INTEGER,\n                   `txnMode` INTEGER NOT NULL DEFAULT 0,\n                   `dedupeCategory` INTEGER NOT NULL DEFAULT 0,\n                   `localTxnValidity` INTEGER,\n                   `transactionInstrument` TEXT,\n                   `firstPartyInfo` TEXT,\n                   `message` TEXT,\n                   `verticalId` TEXT NOT NULL DEFAULT 'TPAP_PASSBOOK',\n                   `metaData` TEXT,\n                   `instrumentResId` INTEGER,\n                   `metaData_info_1` TEXT,\n                   `metaData_info_2` TEXT,\n                   `boolFlag_1` INTEGER,\n                   `boolFlag_2` INTEGER,\n                   `shortIntValue_1` INTEGER,\n                   `shortIntValue_2` INTEGER,\n                   `longIntValue_1` INTEGER,\n                   `longIntValue_2` INTEGER,\n                   `modelData_1` TEXT,\n                   `modelData_2` TEXT,\n                   PRIMARY KEY(`sourceTxnId`)\n               )\n            ");
            database.qTUhfZ("\n                CREATE TABLE IF NOT EXISTS `UthInstrumentEntity` (\n                    `sourceTxnId` TEXT NOT NULL,\n                    `instrumentType` INTEGER,\n                    `subInstrumentType` INTEGER,\n                    `identifier` TEXT,\n                    `accountType` TEXT,\n                    `logoUrl` TEXT,\n                    `instrumentName` TEXT,\n                    `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,\n                    FOREIGN KEY(`sourceTxnId`) REFERENCES `UthListingEntity`(`sourceTxnId`) ON UPDATE CASCADE ON DELETE CASCADE\n                )\n            ");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends lf2n1xp.AAnYcst {
        public RFQ3AA8(int i10, int i11) {
            super(i10, i11);
        }

        @Override // lf2n1xp.AAnYcst
        public void migrate(pg42gf77.RFQ3AA8 database) {
            Intrinsics.checkNotNullParameter(database, "database");
            HicDZW.eszJ2B0a.aXYSYCVY();
            database.qTUhfZ("DELETE FROM UthListingEntity");
            database.qTUhfZ("ALTER TABLE UthListingEntity ADD COLUMN txnTags TEXT DEFAULT NULL");
        }
    }

    static {
        MY3jR mY3jR = new MY3jR();
        eszJ2B0a = mY3jR;
        aXYSYCVY = new lf2n1xp.AAnYcst[]{mY3jR.osx7Pl0E(), mY3jR.aXYSYCVY(), mY3jR.eLbhX59K(), mY3jR.zDWsfFRp(), mY3jR.ivfTYNl()};
        eLbhX59K = 8;
    }

    public final lf2n1xp.AAnYcst aXYSYCVY() {
        return new AAnYcst(17, 18);
    }

    public final lf2n1xp.AAnYcst eLbhX59K() {
        return new RFQ3AA8(18, 19);
    }

    public final lf2n1xp.AAnYcst[] eszJ2B0a() {
        return aXYSYCVY;
    }

    public final lf2n1xp.AAnYcst ivfTYNl() {
        return new N1vNRFSd(20, 21);
    }

    public final lf2n1xp.AAnYcst osx7Pl0E() {
        return new C0234MY3jR(16, 17);
    }

    public final lf2n1xp.AAnYcst zDWsfFRp() {
        return new LNd998w(19, 20);
    }
}
