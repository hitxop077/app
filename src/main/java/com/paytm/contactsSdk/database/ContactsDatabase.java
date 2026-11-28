package com.paytm.contactsSdk.database;

import Ac.HicDZW;
import android.content.Context;
import androidx.room.H8UuVVi;
import androidx.room.Qq2TyU2J;
import com.paytm.contactsSdk.ContactsSdk;
import com.paytm.contactsSdk.api.ContactsProvider;
import com.paytm.contactsSdk.database.daos.ContactsDao;
import com.paytm.contactsSdk.database.daos.ContactsPhonesDao;
import com.paytm.contactsSdk.database.daos.EnrichmentDao;
import com.paytm.contactsSdk.utils.ContactPrefUtils;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import lf2n1xp.AAnYcst;
import p497q7.Lx1jI;
import pg42gf77.RFQ3AA8;
import subv8.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/paytm/contactsSdk/database/ContactsDatabase;", "Landroidx/room/Qq2TyU2J;", "<init>", "()V", "Companion", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class ContactsDatabase extends Qq2TyU2J {
    public static ContactsDatabase sInstance;
    public static final Companion Companion = new Companion();
    public static final Lazy busyTimeout$delegate = LazyKt.lazy(new Function0() { // from class: com.paytm.contactsSdk.database.ContactsDatabase$Companion$busyTimeout$2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(Lx1jI.iqeJCB());
        }
    });
    public static final ContactsDatabase$Companion$MIGRATION_1_2$1 MIGRATION_1_2 = new AAnYcst() { // from class: com.paytm.contactsSdk.database.ContactsDatabase$Companion$MIGRATION_1_2$1
        @Override // lf2n1xp.AAnYcst
        public final void migrate(RFQ3AA8 database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.qTUhfZ("CREATE TABLE `dynamic_mapping` (`feature` TEXT NOT NULL, `columnNumber` INTEGER NOT NULL, `bitCode` INTEGER NOT NULL, PRIMARY KEY(`feature`))");
            database.qTUhfZ("CREATE TABLE `enrichment_data` (`phoneNumber` TEXT NOT NULL, `enrichmentBitCodeCol_0` INTEGER NOT NULL, `enrichmentBitCodeCol_1` INTEGER NOT NULL, `enrichmentBitCodeCol_2` INTEGER NOT NULL, `enrichmentBitCodeCol_3` INTEGER NOT NULL, `featureJson` TEXT,  PRIMARY KEY(`phoneNumber`))");
        }
    };
    public static final ContactsDatabase$Companion$MIGRATION_2_3$1 MIGRATION_2_3 = new AAnYcst() { // from class: com.paytm.contactsSdk.database.ContactsDatabase$Companion$MIGRATION_2_3$1
        @Override // lf2n1xp.AAnYcst
        public final void migrate(RFQ3AA8 database) {
            Intrinsics.checkNotNullParameter(database, "database");
            ContactPrefUtils.INSTANCE.resetLastLocalAllContactSyncedTime$contacts_sdk_release(ContactsSdk.INSTANCE.getContactsSDKApplicationInterface$contacts_sdk_release().getApplicationContext());
            database.qTUhfZ("ALTER TABLE contacts ADD COLUMN photoUri TEXT");
        }
    };
    public static final ContactsDatabase$Companion$MIGRATION_3_4$1 MIGRATION_3_4 = new AAnYcst() { // from class: com.paytm.contactsSdk.database.ContactsDatabase$Companion$MIGRATION_3_4$1
        @Override // lf2n1xp.AAnYcst
        public final void migrate(RFQ3AA8 database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.qTUhfZ("ALTER TABLE contacts_phones ADD COLUMN profileSynced INTEGER NOT NULL DEFAULT 0");
        }
    };
    public static final ContactsDatabase$Companion$MIGRATION_4_5$1 MIGRATION_4_5 = new AAnYcst() { // from class: com.paytm.contactsSdk.database.ContactsDatabase$Companion$MIGRATION_4_5$1
        @Override // lf2n1xp.AAnYcst
        public final void migrate(RFQ3AA8 database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.qTUhfZ("ALTER TABLE contacts_phones ADD COLUMN sanitisedNumber TEXT ");
            ContactsProvider.INSTANCE.checkAndSaveSanitiseContact$contacts_sdk_release(true);
        }
    };
    public static final ContactsDatabase$Companion$MIGRATION_5_6$1 MIGRATION_5_6 = new AAnYcst() { // from class: com.paytm.contactsSdk.database.ContactsDatabase$Companion$MIGRATION_5_6$1
        @Override // lf2n1xp.AAnYcst
        public final void migrate(RFQ3AA8 database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.qTUhfZ("DELETE FROM enrichment_data");
        }
    };
    public static final ContactsDatabase$Companion$MIGRATION_6_7$1 MIGRATION_6_7 = new AAnYcst() { // from class: com.paytm.contactsSdk.database.ContactsDatabase$Companion$MIGRATION_6_7$1
        @Override // lf2n1xp.AAnYcst
        public final void migrate(RFQ3AA8 database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.qTUhfZ("DROP TABLE IF EXISTS dynamic_mapping");
        }
    };
    public static final ContactsDatabase$Companion$MIGRATION_7_8$1 MIGRATION_7_8 = new AAnYcst() { // from class: com.paytm.contactsSdk.database.ContactsDatabase$Companion$MIGRATION_7_8$1
        @Override // lf2n1xp.AAnYcst
        public final void migrate(RFQ3AA8 database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.qTUhfZ("ALTER TABLE contacts ADD COLUMN starred INTEGER NOT NULL DEFAULT 0");
            ContactsProvider.INSTANCE.resetAllTimestamp$contacts_sdk_release();
        }
    };
    public static final ContactsDatabase$Companion$MIGRATION_8_9$1 MIGRATION_8_9 = new AAnYcst() { // from class: com.paytm.contactsSdk.database.ContactsDatabase$Companion$MIGRATION_8_9$1
        @Override // lf2n1xp.AAnYcst
        public final void migrate(RFQ3AA8 database) {
            Intrinsics.checkNotNullParameter(database, "database");
            ContactsProvider.INSTANCE.resetAllTimestamp$contacts_sdk_release();
            database.qTUhfZ("ALTER TABLE contacts_phones ADD COLUMN hasWhatsapp INTEGER NOT NULL DEFAULT 0");
        }
    };
    public static final ContactsDatabase$Companion$MIGRATION_9_10$1 MIGRATION_9_10 = new AAnYcst() { // from class: com.paytm.contactsSdk.database.ContactsDatabase$Companion$MIGRATION_9_10$1
        @Override // lf2n1xp.AAnYcst
        public final void migrate(RFQ3AA8 database) {
            Intrinsics.checkNotNullParameter(database, "database");
            database.qTUhfZ("ALTER TABLE contacts ADD COLUMN initials TEXT NOT NULL DEFAULT 0");
            ContactsProvider.INSTANCE.enrichInitialsOfName$contacts_sdk_release();
        }
    };
    public static final ContactsDatabase$Companion$MIGRATION_10_11$1 MIGRATION_10_11 = new AAnYcst() { // from class: com.paytm.contactsSdk.database.ContactsDatabase$Companion$MIGRATION_10_11$1
        @Override // lf2n1xp.AAnYcst
        public final void migrate(RFQ3AA8 database) {
            Intrinsics.checkNotNullParameter(database, "database");
            ContactsProvider contactsProvider = ContactsProvider.INSTANCE;
            contactsProvider.resetAllTimestamp$contacts_sdk_release();
            database.qTUhfZ("ALTER TABLE contacts ADD COLUMN nameBgColor TEXT NOT NULL DEFAULT ''");
            contactsProvider.enrichColorOfName$contacts_sdk_release();
        }
    };

    /* JADX INFO: compiled from: Obfuscated */
    public final class Companion {
        public final synchronized ContactsDatabase getInstance(Context context) {
            ContactsDatabase contactsDatabase;
            try {
                Intrinsics.checkNotNullParameter(context, "context");
                if (ContactsDatabase.sInstance == null) {
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    ContactsDatabase.sInstance = (ContactsDatabase) H8UuVVi.eszJ2B0a(applicationContext, ContactsDatabase.class, "contacts").aXYSYCVY(ContactsDatabase.MIGRATION_1_2).aXYSYCVY(ContactsDatabase.MIGRATION_2_3).aXYSYCVY(ContactsDatabase.MIGRATION_3_4).aXYSYCVY(ContactsDatabase.MIGRATION_4_5).aXYSYCVY(ContactsDatabase.MIGRATION_5_6).aXYSYCVY(ContactsDatabase.MIGRATION_6_7).aXYSYCVY(ContactsDatabase.MIGRATION_7_8).aXYSYCVY(ContactsDatabase.MIGRATION_8_9).aXYSYCVY(ContactsDatabase.MIGRATION_9_10).aXYSYCVY(ContactsDatabase.MIGRATION_10_11).osx7Pl0E().eszJ2B0a(new Qq2TyU2J.AAnYcst() { // from class: com.paytm.contactsSdk.database.ContactsDatabase$Companion$getInstance$1
                        @Override // androidx.room.Qq2TyU2J.AAnYcst
                        public final void onOpen(subv8.AAnYcst connection) {
                            Intrinsics.checkNotNullParameter(connection, "connection");
                            try {
                                Lazy lazy = ContactsDatabase.busyTimeout$delegate;
                                ((Number) lazy.getValue()).intValue();
                                MY3jR.eszJ2B0a(connection, "PRAGMA busy_timeout = " + ((Number) lazy.getValue()).intValue());
                            } catch (Exception e10) {
                                HicDZW.zDWsfFRp(e10);
                            }
                        }
                    }).zDWsfFRp();
                }
                contactsDatabase = ContactsDatabase.sInstance;
                Intrinsics.checkNotNull(contactsDatabase);
            } catch (Throwable th2) {
                throw th2;
            }
            return contactsDatabase;
        }
    }

    public abstract ContactsDao contactsDao();

    public abstract ContactsPhonesDao contactsPhonesDao();

    public abstract EnrichmentDao enrichmentDao();
}
