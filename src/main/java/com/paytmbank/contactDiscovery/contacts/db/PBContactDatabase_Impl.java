package com.paytmbank.contactDiscovery.contacts.db;

import androidx.room.UvR31Td;
import androidx.room.util.NUIvmoc;
import com.paytm.contactsSdk.constant.ContactsConstant;
import com.paytmbank.contactDiscovery.N1vNRFSd;
import com.paytmbank.contactDiscovery.RFQ3AA8;
import com.paytmbank.contactDiscovery.contacts.db.PBContactDatabase_Impl;
import easypay.manager.Constants;
import hby71.NwCF.cGjUweLtXwkulA;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import net.one97.storefront.utils.SFConstants;
import p072c8.ANdw3bYe;
import p072c8.BcXKTU;
import p072c8.C7hy1o;
import p072c8.GAJbYy;
import p072c8.GJpNs6;
import p072c8.HUwff;
import p072c8.I1KGSb0S;
import p072c8.IDClkQ0;
import p072c8.IGWlX;
import p072c8.MCUSO;
import p072c8.OTtpwH;
import p072c8.Sk4GIh;
import p072c8.UjGBKKw;
import p072c8.VaiTyLF;
import p497q7.SFMiYa;
import subv8.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\u0003J)\u0010\u000f\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u000e0\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\r0\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000e2\u001a\u0010\u0015\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\r\u0012\u0004\u0012\u00020\u00120\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001a\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001e0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010\u001cR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020!0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u001cR\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020$0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010\u001cR\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020'0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010\u001cR\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020*0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010\u001cR\u001a\u0010/\u001a\b\u0012\u0004\u0012\u00020-0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010\u001cR\u001a\u00102\u001a\b\u0012\u0004\u0012\u0002000\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u0010\u001cR\u0014\u00105\u001a\u00020\u001e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u0014\u00108\u001a\u00020!8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u00107R\u0014\u0010;\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010:R\u0014\u0010>\u001a\u00020'8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=R\u0014\u0010A\u001a\u00020-8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@R\u0014\u0010D\u001a\u0002008VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bB\u0010C¨\u0006E"}, d2 = {"Lcom/paytmbank/contactDiscovery/contacts/db/PBContactDatabase_Impl;", "Lcom/paytmbank/contactDiscovery/contacts/db/PBContactDatabase;", "<init>", "()V", "Landroidx/room/UvR31Td;", "createOpenDelegate", "()Landroidx/room/UvR31Td;", "Landroidx/room/NUIvmoc;", "createInvalidationTracker", "()Landroidx/room/NUIvmoc;", "", "clearAllTables", "", "Lkotlin/reflect/KClass;", "", "getRequiredTypeConverterClasses", "()Ljava/util/Map;", "", "Llf2n1xp/MY3jR;", "getRequiredAutoMigrationSpecClasses", "()Ljava/util/Set;", "autoMigrationSpecs", "Llf2n1xp/AAnYcst;", "createAutoMigrations", "(Ljava/util/Map;)Ljava/util/List;", "Lkotlin/Lazy;", "Lc8/MCUSO;", "ivfTYNl", "Lkotlin/Lazy;", "_pBPayeeInfoDAO", "Lc8/C7hy1o;", "osx7Pl0E", "_pBPayeeMetaInfoDAO", "Lc8/Sk4GIh;", "dUI84", "_pBPaymentInstrumentDetailsDAO", "Lcom/paytmbank/contactDiscovery/RFQ3AA8;", "oZ7qYn", "_pBBatchOperation", "Lc8/VaiTyLF;", "rjljd6i", "_pBNonExistedContactsDAO", "Lc8/I1KGSb0S;", "zPJpxWz", "_pBConfigurationDao", "Lc8/IDClkQ0;", "qLLw0g", "_pBPayeeInfoDetailsDao", "Lc8/ANdw3bYe;", "q1ORKN", "_pBRecentPayeeDetailsDAO", "c1pvtY", "()Lc8/C7hy1o;", "payeeMetaInfoDao", "eImdmIyv", "()Lc8/Sk4GIh;", "paymentInstrumentDetailsDao", "n84TFkA9", "()Lcom/paytmbank/contactDiscovery/RFQ3AA8;", "batchOperation", "bsO5Vo", "()Lc8/VaiTyLF;", "nonExistedContacts", "sMxPLer", "()Lc8/IDClkQ0;", "payeeInfoDetailsDao", "mK94T", "()Lc8/ANdw3bYe;", "recentPayeeDetailsDAO", "contactdiscovery_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PBContactDatabase_Impl extends PBContactDatabase {

    /* JADX INFO: renamed from: ivfTYNl, reason: from kotlin metadata */
    public final Lazy _pBPayeeInfoDAO = LazyKt.lazy(new Function0() { // from class: e8.AAnYcst
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PBContactDatabase_Impl.gA0EO(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: osx7Pl0E, reason: from kotlin metadata */
    public final Lazy _pBPayeeMetaInfoDAO = LazyKt.lazy(new Function0() { // from class: e8.RFQ3AA8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PBContactDatabase_Impl.z3luKc(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: dUI84, reason: from kotlin metadata */
    public final Lazy _pBPaymentInstrumentDetailsDAO = LazyKt.lazy(new Function0() { // from class: e8.LNd998w
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PBContactDatabase_Impl.egsKh(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: oZ7qYn, reason: from kotlin metadata */
    public final Lazy _pBBatchOperation = LazyKt.lazy(new Function0() { // from class: e8.N1vNRFSd
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PBContactDatabase_Impl.eTQUrp(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: rjljd6i, reason: from kotlin metadata */
    public final Lazy _pBNonExistedContactsDAO = LazyKt.lazy(new Function0() { // from class: e8.XbU7b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PBContactDatabase_Impl.jdF33N(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: zPJpxWz, reason: from kotlin metadata */
    public final Lazy _pBConfigurationDao = LazyKt.lazy(new Function0() { // from class: e8.W7Cnq5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PBContactDatabase_Impl.wtGiK9b(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: qLLw0g, reason: from kotlin metadata */
    public final Lazy _pBPayeeInfoDetailsDao = LazyKt.lazy(new Function0() { // from class: e8.GU39Hcg
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PBContactDatabase_Impl.fk0tr(this.njNibPNp);
        }
    });

    /* JADX INFO: renamed from: q1ORKN, reason: from kotlin metadata */
    public final Lazy _pBRecentPayeeDetailsDAO = LazyKt.lazy(new Function0() { // from class: e8.HicDZW
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PBContactDatabase_Impl.ceTXybVl(this.njNibPNp);
        }
    });

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends UvR31Td {
        public MY3jR() {
            super(1, "8e41b5201f735a2ff40b6804cfb194eb", "4de92389f3a6ad8ae24e8828d9c7e8bb");
        }

        @Override // androidx.room.UvR31Td
        public void createAllTables(AAnYcst connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            subv8.MY3jR.eszJ2B0a(connection, "CREATE TABLE IF NOT EXISTS `pb_payee_info` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `payeeInfoId` TEXT NOT NULL, `name` TEXT, `nickName` TEXT, `isDirty` INTEGER, `isDeleted` INTEGER, `type` INTEGER, `version` TEXT, `imageUrl` TEXT)");
            subv8.MY3jR.eszJ2B0a(connection, "CREATE UNIQUE INDEX IF NOT EXISTS `index_pb_payee_info_payeeInfoId` ON `pb_payee_info` (`payeeInfoId`)");
            subv8.MY3jR.eszJ2B0a(connection, "CREATE TABLE IF NOT EXISTS `pb_payee_meta_info` (`row_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `payeeInfoId` TEXT NOT NULL, `payeeMetaId` TEXT, `phoneNumber` TEXT, `name` TEXT, `nickName` TEXT, `imageUrl` TEXT, `localImageUrl` TEXT, `type` INTEGER NOT NULL, `status` TEXT, `isPrimary` INTEGER NOT NULL, `isDeleted` INTEGER, `newContactVisibility` TEXT, `newVisibilityExpiryTime` TEXT, `inviteOnPaytm` INTEGER, `custId` TEXT)");
            subv8.MY3jR.eszJ2B0a(connection, "CREATE UNIQUE INDEX IF NOT EXISTS `index_pb_payee_meta_info_row_id` ON `pb_payee_meta_info` (`row_id`)");
            subv8.MY3jR.eszJ2B0a(connection, "CREATE TABLE IF NOT EXISTS `pb_non_existed_contacts` (`row_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `contactId` TEXT NOT NULL, `type` INTEGER, `mobileNumber` TEXT)");
            subv8.MY3jR.eszJ2B0a(connection, "CREATE UNIQUE INDEX IF NOT EXISTS `index_pb_non_existed_contacts_contactId` ON `pb_non_existed_contacts` (`contactId`)");
            subv8.MY3jR.eszJ2B0a(connection, "CREATE TABLE IF NOT EXISTS `pb_payment_instrument_details` (`row_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `paymentInstrumentId` TEXT, `type` TEXT, `status` TEXT, `score` TEXT, `payeeInfoId` TEXT, `payeeMetaId` TEXT NOT NULL, `mobileNo` TEXT, `custId` TEXT, `bankName` TEXT, `instrument_meta_status` TEXT, `accountNo` TEXT, `ifsc` TEXT, `vpa` TEXT, `expiryTime` TEXT)");
            subv8.MY3jR.eszJ2B0a(connection, "CREATE TABLE IF NOT EXISTS `pb_configuration_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `timestamp` INTEGER NOT NULL, `type` INTEGER, `fallbackEnabled` INTEGER)");
            subv8.MY3jR.eszJ2B0a(connection, "CREATE UNIQUE INDEX IF NOT EXISTS `index_pb_configuration_table_type` ON `pb_configuration_table` (`type`)");
            subv8.MY3jR.eszJ2B0a(connection, "CREATE TABLE IF NOT EXISTS `pb_payee_info_table` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `payeeInfoId` TEXT NOT NULL, `isDirty` INTEGER, `isDeleted` INTEGER, `type` INTEGER, `newContactVisibility` TEXT, `version` TEXT)");
            subv8.MY3jR.eszJ2B0a(connection, "CREATE UNIQUE INDEX IF NOT EXISTS `index_pb_payee_info_table_payeeInfoId` ON `pb_payee_info_table` (`payeeInfoId`)");
            subv8.MY3jR.eszJ2B0a(connection, "CREATE TABLE IF NOT EXISTS `pb_recent_payee_details` (`row_id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `payeeName` TEXT, `payeeContactNumber` TEXT, `imageResource` TEXT, `amount` TEXT, `timestamp` TEXT)");
            subv8.MY3jR.eszJ2B0a(connection, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            subv8.MY3jR.eszJ2B0a(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '8e41b5201f735a2ff40b6804cfb194eb')");
        }

        @Override // androidx.room.UvR31Td
        public void onCreate(AAnYcst connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
        }

        @Override // androidx.room.UvR31Td
        public void onOpen(AAnYcst connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            PBContactDatabase_Impl.this.internalInitInvalidationTracker(connection);
        }

        @Override // androidx.room.UvR31Td
        public void onPostMigrate(AAnYcst connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
        }

        @Override // androidx.room.UvR31Td
        public void onPreMigrate(AAnYcst connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            androidx.room.util.AAnYcst.aXYSYCVY(connection);
        }

        @Override // androidx.room.UvR31Td
        public UvR31Td.MY3jR onValidateSchema(AAnYcst connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("id", new NUIvmoc.MY3jR("id", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 1, null, 1));
            linkedHashMap.put("payeeInfoId", new NUIvmoc.MY3jR("payeeInfoId", SFConstants.TEXT_FORMAT, true, 0, null, 1));
            linkedHashMap.put("name", new NUIvmoc.MY3jR("name", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            linkedHashMap.put("nickName", new NUIvmoc.MY3jR("nickName", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            linkedHashMap.put("isDirty", new NUIvmoc.MY3jR("isDirty", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            linkedHashMap.put(SFMiYa.KEY_IS_DELETED, new NUIvmoc.MY3jR(SFMiYa.KEY_IS_DELETED, SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            linkedHashMap.put("type", new NUIvmoc.MY3jR("type", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            linkedHashMap.put("version", new NUIvmoc.MY3jR("version", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            linkedHashMap.put(SFMiYa.KEY_CONTACT_IMAGEURL, new NUIvmoc.MY3jR(SFMiYa.KEY_CONTACT_IMAGEURL, SFConstants.TEXT_FORMAT, false, 0, null, 1));
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            LinkedHashSet linkedHashSet2 = new LinkedHashSet();
            linkedHashSet2.add(new NUIvmoc.LNd998w("index_pb_payee_info_payeeInfoId", true, CollectionsKt.listOf("payeeInfoId"), CollectionsKt.listOf("ASC")));
            NUIvmoc nUIvmoc = new NUIvmoc("pb_payee_info", linkedHashMap, linkedHashSet, linkedHashSet2);
            NUIvmoc.AAnYcst aAnYcst = NUIvmoc.ivfTYNl;
            NUIvmoc nUIvmocAXYSYCVY = aAnYcst.aXYSYCVY(connection, "pb_payee_info");
            if (!nUIvmoc.equals(nUIvmocAXYSYCVY)) {
                return new UvR31Td.MY3jR(false, "pb_payee_info(com.paytmbank.contactDiscovery.contacts.entities.db_entities.PBPayeeInfo).\n Expected:\n" + nUIvmoc + "\n Found:\n" + nUIvmocAXYSYCVY);
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("row_id", new NUIvmoc.MY3jR("row_id", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 1, null, 1));
            linkedHashMap2.put("payeeInfoId", new NUIvmoc.MY3jR("payeeInfoId", SFConstants.TEXT_FORMAT, true, 0, null, 1));
            linkedHashMap2.put("payeeMetaId", new NUIvmoc.MY3jR("payeeMetaId", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            linkedHashMap2.put("phoneNumber", new NUIvmoc.MY3jR("phoneNumber", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            linkedHashMap2.put("name", new NUIvmoc.MY3jR("name", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            linkedHashMap2.put("nickName", new NUIvmoc.MY3jR("nickName", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            linkedHashMap2.put(SFMiYa.KEY_CONTACT_IMAGEURL, new NUIvmoc.MY3jR(SFMiYa.KEY_CONTACT_IMAGEURL, SFConstants.TEXT_FORMAT, false, 0, null, 1));
            linkedHashMap2.put("localImageUrl", new NUIvmoc.MY3jR("localImageUrl", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            linkedHashMap2.put("type", new NUIvmoc.MY3jR("type", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            linkedHashMap2.put("status", new NUIvmoc.MY3jR("status", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            linkedHashMap2.put("isPrimary", new NUIvmoc.MY3jR("isPrimary", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            linkedHashMap2.put(SFMiYa.KEY_IS_DELETED, new NUIvmoc.MY3jR(SFMiYa.KEY_IS_DELETED, SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            linkedHashMap2.put("newContactVisibility", new NUIvmoc.MY3jR("newContactVisibility", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            linkedHashMap2.put("newVisibilityExpiryTime", new NUIvmoc.MY3jR("newVisibilityExpiryTime", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            linkedHashMap2.put("inviteOnPaytm", new NUIvmoc.MY3jR("inviteOnPaytm", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            linkedHashMap2.put("custId", new NUIvmoc.MY3jR("custId", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            LinkedHashSet linkedHashSet3 = new LinkedHashSet();
            LinkedHashSet linkedHashSet4 = new LinkedHashSet();
            linkedHashSet4.add(new NUIvmoc.LNd998w("index_pb_payee_meta_info_row_id", true, CollectionsKt.listOf("row_id"), CollectionsKt.listOf("ASC")));
            NUIvmoc nUIvmoc2 = new NUIvmoc("pb_payee_meta_info", linkedHashMap2, linkedHashSet3, linkedHashSet4);
            NUIvmoc nUIvmocAXYSYCVY2 = aAnYcst.aXYSYCVY(connection, "pb_payee_meta_info");
            if (!nUIvmoc2.equals(nUIvmocAXYSYCVY2)) {
                return new UvR31Td.MY3jR(false, "pb_payee_meta_info(com.paytmbank.contactDiscovery.contacts.entities.db_entities.PBPayeeMetaInfo).\n Expected:\n" + nUIvmoc2 + "\n Found:\n" + nUIvmocAXYSYCVY2);
            }
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            linkedHashMap3.put("row_id", new NUIvmoc.MY3jR("row_id", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 1, null, 1));
            linkedHashMap3.put("contactId", new NUIvmoc.MY3jR("contactId", SFConstants.TEXT_FORMAT, true, 0, null, 1));
            linkedHashMap3.put("type", new NUIvmoc.MY3jR("type", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            linkedHashMap3.put("mobileNumber", new NUIvmoc.MY3jR("mobileNumber", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            LinkedHashSet linkedHashSet5 = new LinkedHashSet();
            LinkedHashSet linkedHashSet6 = new LinkedHashSet();
            linkedHashSet6.add(new NUIvmoc.LNd998w("index_pb_non_existed_contacts_contactId", true, CollectionsKt.listOf("contactId"), CollectionsKt.listOf("ASC")));
            NUIvmoc nUIvmoc3 = new NUIvmoc("pb_non_existed_contacts", linkedHashMap3, linkedHashSet5, linkedHashSet6);
            NUIvmoc nUIvmocAXYSYCVY3 = aAnYcst.aXYSYCVY(connection, "pb_non_existed_contacts");
            if (!nUIvmoc3.equals(nUIvmocAXYSYCVY3)) {
                return new UvR31Td.MY3jR(false, "pb_non_existed_contacts(com.paytmbank.contactDiscovery.contacts.entities.db_entities.PBNonExistedContacts).\n Expected:\n" + nUIvmoc3 + "\n Found:\n" + nUIvmocAXYSYCVY3);
            }
            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
            linkedHashMap4.put("row_id", new NUIvmoc.MY3jR("row_id", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 1, null, 1));
            linkedHashMap4.put("paymentInstrumentId", new NUIvmoc.MY3jR("paymentInstrumentId", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            linkedHashMap4.put("type", new NUIvmoc.MY3jR("type", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            linkedHashMap4.put("status", new NUIvmoc.MY3jR("status", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            linkedHashMap4.put(ContactsConstant.SCORE, new NUIvmoc.MY3jR(ContactsConstant.SCORE, SFConstants.TEXT_FORMAT, false, 0, null, 1));
            linkedHashMap4.put("payeeInfoId", new NUIvmoc.MY3jR("payeeInfoId", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            linkedHashMap4.put("payeeMetaId", new NUIvmoc.MY3jR("payeeMetaId", SFConstants.TEXT_FORMAT, true, 0, null, 1));
            linkedHashMap4.put("mobileNo", new NUIvmoc.MY3jR("mobileNo", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            linkedHashMap4.put("custId", new NUIvmoc.MY3jR("custId", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            linkedHashMap4.put(Constants.EVENTS_BANK_NAME, new NUIvmoc.MY3jR(Constants.EVENTS_BANK_NAME, SFConstants.TEXT_FORMAT, false, 0, null, 1));
            linkedHashMap4.put("instrument_meta_status", new NUIvmoc.MY3jR("instrument_meta_status", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            linkedHashMap4.put("accountNo", new NUIvmoc.MY3jR("accountNo", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            linkedHashMap4.put("ifsc", new NUIvmoc.MY3jR("ifsc", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            linkedHashMap4.put("vpa", new NUIvmoc.MY3jR("vpa", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            linkedHashMap4.put("expiryTime", new NUIvmoc.MY3jR("expiryTime", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            NUIvmoc nUIvmoc4 = new NUIvmoc("pb_payment_instrument_details", linkedHashMap4, new LinkedHashSet(), new LinkedHashSet());
            NUIvmoc nUIvmocAXYSYCVY4 = aAnYcst.aXYSYCVY(connection, "pb_payment_instrument_details");
            if (!nUIvmoc4.equals(nUIvmocAXYSYCVY4)) {
                return new UvR31Td.MY3jR(false, "pb_payment_instrument_details(com.paytmbank.contactDiscovery.contacts.entities.db_entities.PBPaymentInstrumentDetails).\n Expected:\n" + nUIvmoc4 + "\n Found:\n" + nUIvmocAXYSYCVY4);
            }
            LinkedHashMap linkedHashMap5 = new LinkedHashMap();
            linkedHashMap5.put("id", new NUIvmoc.MY3jR("id", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 1, null, 1));
            linkedHashMap5.put("timestamp", new NUIvmoc.MY3jR("timestamp", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 0, null, 1));
            linkedHashMap5.put("type", new NUIvmoc.MY3jR("type", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            linkedHashMap5.put("fallbackEnabled", new NUIvmoc.MY3jR("fallbackEnabled", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            LinkedHashSet linkedHashSet7 = new LinkedHashSet();
            LinkedHashSet linkedHashSet8 = new LinkedHashSet();
            linkedHashSet8.add(new NUIvmoc.LNd998w("index_pb_configuration_table_type", true, CollectionsKt.listOf("type"), CollectionsKt.listOf("ASC")));
            NUIvmoc nUIvmoc5 = new NUIvmoc("pb_configuration_table", linkedHashMap5, linkedHashSet7, linkedHashSet8);
            NUIvmoc nUIvmocAXYSYCVY5 = aAnYcst.aXYSYCVY(connection, "pb_configuration_table");
            if (!nUIvmoc5.equals(nUIvmocAXYSYCVY5)) {
                return new UvR31Td.MY3jR(false, "pb_configuration_table(com.paytmbank.contactDiscovery.contacts.entities.db_entities.PBConfiguration).\n Expected:\n" + nUIvmoc5 + "\n Found:\n" + nUIvmocAXYSYCVY5);
            }
            LinkedHashMap linkedHashMap6 = new LinkedHashMap();
            linkedHashMap6.put("id", new NUIvmoc.MY3jR("id", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 1, null, 1));
            linkedHashMap6.put("payeeInfoId", new NUIvmoc.MY3jR("payeeInfoId", SFConstants.TEXT_FORMAT, true, 0, null, 1));
            linkedHashMap6.put("isDirty", new NUIvmoc.MY3jR("isDirty", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            linkedHashMap6.put(SFMiYa.KEY_IS_DELETED, new NUIvmoc.MY3jR(SFMiYa.KEY_IS_DELETED, SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            linkedHashMap6.put("type", new NUIvmoc.MY3jR("type", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, false, 0, null, 1));
            linkedHashMap6.put("newContactVisibility", new NUIvmoc.MY3jR("newContactVisibility", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            linkedHashMap6.put("version", new NUIvmoc.MY3jR("version", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            LinkedHashSet linkedHashSet9 = new LinkedHashSet();
            LinkedHashSet linkedHashSet10 = new LinkedHashSet();
            linkedHashSet10.add(new NUIvmoc.LNd998w("index_pb_payee_info_table_payeeInfoId", true, CollectionsKt.listOf("payeeInfoId"), CollectionsKt.listOf("ASC")));
            NUIvmoc nUIvmoc6 = new NUIvmoc("pb_payee_info_table", linkedHashMap6, linkedHashSet9, linkedHashSet10);
            NUIvmoc nUIvmocAXYSYCVY6 = aAnYcst.aXYSYCVY(connection, "pb_payee_info_table");
            if (!nUIvmoc6.equals(nUIvmocAXYSYCVY6)) {
                return new UvR31Td.MY3jR(false, "pb_payee_info_table(com.paytmbank.contactDiscovery.contacts.entities.db_entities.PBPayeeInfoDetails).\n Expected:\n" + nUIvmoc6 + "\n Found:\n" + nUIvmocAXYSYCVY6);
            }
            LinkedHashMap linkedHashMap7 = new LinkedHashMap();
            linkedHashMap7.put("row_id", new NUIvmoc.MY3jR("row_id", SFMiYa.WEEX_HANSEL_TYPE_INTEGER, true, 1, null, 1));
            linkedHashMap7.put("payeeName", new NUIvmoc.MY3jR("payeeName", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            linkedHashMap7.put("payeeContactNumber", new NUIvmoc.MY3jR("payeeContactNumber", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            linkedHashMap7.put("imageResource", new NUIvmoc.MY3jR("imageResource", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            linkedHashMap7.put("amount", new NUIvmoc.MY3jR("amount", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            linkedHashMap7.put("timestamp", new NUIvmoc.MY3jR("timestamp", SFConstants.TEXT_FORMAT, false, 0, null, 1));
            NUIvmoc nUIvmoc7 = new NUIvmoc("pb_recent_payee_details", linkedHashMap7, new LinkedHashSet(), new LinkedHashSet());
            NUIvmoc nUIvmocAXYSYCVY7 = aAnYcst.aXYSYCVY(connection, "pb_recent_payee_details");
            if (nUIvmoc7.equals(nUIvmocAXYSYCVY7)) {
                return new UvR31Td.MY3jR(true, null);
            }
            return new UvR31Td.MY3jR(false, "pb_recent_payee_details(com.paytmbank.contactDiscovery.contacts.entities.db_entities.PBRecentPayeeDetails).\n Expected:\n" + nUIvmoc7 + "\n Found:\n" + nUIvmocAXYSYCVY7);
        }

        @Override // androidx.room.UvR31Td
        public void dropAllTables(AAnYcst connection) {
            Intrinsics.checkNotNullParameter(connection, "connection");
            subv8.MY3jR.eszJ2B0a(connection, "DROP TABLE IF EXISTS `pb_payee_info`");
            subv8.MY3jR.eszJ2B0a(connection, "DROP TABLE IF EXISTS `pb_payee_meta_info`");
            subv8.MY3jR.eszJ2B0a(connection, "DROP TABLE IF EXISTS `pb_non_existed_contacts`");
            subv8.MY3jR.eszJ2B0a(connection, "DROP TABLE IF EXISTS `pb_payment_instrument_details`");
            subv8.MY3jR.eszJ2B0a(connection, "DROP TABLE IF EXISTS `pb_configuration_table`");
            subv8.MY3jR.eszJ2B0a(connection, "DROP TABLE IF EXISTS `pb_payee_info_table`");
            subv8.MY3jR.eszJ2B0a(connection, cGjUweLtXwkulA.VztSVh);
        }
    }

    public static final GAJbYy ceTXybVl(PBContactDatabase_Impl pBContactDatabase_Impl) {
        return new GAJbYy(pBContactDatabase_Impl);
    }

    public static final N1vNRFSd eTQUrp(PBContactDatabase_Impl pBContactDatabase_Impl) {
        return new N1vNRFSd(pBContactDatabase_Impl);
    }

    public static final OTtpwH egsKh(PBContactDatabase_Impl pBContactDatabase_Impl) {
        return new OTtpwH(pBContactDatabase_Impl);
    }

    public static final GJpNs6 fk0tr(PBContactDatabase_Impl pBContactDatabase_Impl) {
        return new GJpNs6(pBContactDatabase_Impl);
    }

    public static final HUwff gA0EO(PBContactDatabase_Impl pBContactDatabase_Impl) {
        return new HUwff(pBContactDatabase_Impl);
    }

    public static final BcXKTU jdF33N(PBContactDatabase_Impl pBContactDatabase_Impl) {
        return new BcXKTU(pBContactDatabase_Impl);
    }

    public static final UjGBKKw wtGiK9b(PBContactDatabase_Impl pBContactDatabase_Impl) {
        return new UjGBKKw(pBContactDatabase_Impl);
    }

    public static final IGWlX z3luKc(PBContactDatabase_Impl pBContactDatabase_Impl) {
        return new IGWlX(pBContactDatabase_Impl);
    }

    @Override // com.paytmbank.contactDiscovery.contacts.db.PBContactDatabase
    public VaiTyLF bsO5Vo() {
        return (VaiTyLF) this._pBNonExistedContactsDAO.getValue();
    }

    @Override // com.paytmbank.contactDiscovery.contacts.db.PBContactDatabase
    public C7hy1o c1pvtY() {
        return (C7hy1o) this._pBPayeeMetaInfoDAO.getValue();
    }

    @Override // androidx.room.Qq2TyU2J
    public void clearAllTables() {
        super.performClear(false, "pb_payee_info", "pb_payee_meta_info", "pb_non_existed_contacts", "pb_payment_instrument_details", "pb_configuration_table", "pb_payee_info_table", "pb_recent_payee_details");
    }

    @Override // androidx.room.Qq2TyU2J
    public List createAutoMigrations(Map autoMigrationSpecs) {
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        return new ArrayList();
    }

    @Override // androidx.room.Qq2TyU2J
    public androidx.room.NUIvmoc createInvalidationTracker() {
        return new androidx.room.NUIvmoc(this, new LinkedHashMap(), new LinkedHashMap(), "pb_payee_info", "pb_payee_meta_info", "pb_non_existed_contacts", "pb_payment_instrument_details", "pb_configuration_table", "pb_payee_info_table", "pb_recent_payee_details");
    }

    @Override // com.paytmbank.contactDiscovery.contacts.db.PBContactDatabase
    public Sk4GIh eImdmIyv() {
        return (Sk4GIh) this._pBPaymentInstrumentDetailsDAO.getValue();
    }

    @Override // androidx.room.Qq2TyU2J
    public Set getRequiredAutoMigrationSpecClasses() {
        return new LinkedHashSet();
    }

    @Override // androidx.room.Qq2TyU2J
    public Map getRequiredTypeConverterClasses() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(MCUSO.class), HUwff.zDWsfFRp.eszJ2B0a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(C7hy1o.class), IGWlX.zDWsfFRp.eszJ2B0a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(Sk4GIh.class), OTtpwH.zDWsfFRp.eszJ2B0a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(RFQ3AA8.class), N1vNRFSd.rjljd6i.eszJ2B0a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(VaiTyLF.class), BcXKTU.eLbhX59K.eszJ2B0a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(I1KGSb0S.class), UjGBKKw.eLbhX59K.eszJ2B0a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(IDClkQ0.class), GJpNs6.eLbhX59K.eszJ2B0a());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(ANdw3bYe.class), GAJbYy.eLbhX59K.eszJ2B0a());
        return linkedHashMap;
    }

    @Override // com.paytmbank.contactDiscovery.contacts.db.PBContactDatabase
    public ANdw3bYe mK94T() {
        return (ANdw3bYe) this._pBRecentPayeeDetailsDAO.getValue();
    }

    @Override // com.paytmbank.contactDiscovery.contacts.db.PBContactDatabase
    public RFQ3AA8 n84TFkA9() {
        return (RFQ3AA8) this._pBBatchOperation.getValue();
    }

    @Override // com.paytmbank.contactDiscovery.contacts.db.PBContactDatabase
    public IDClkQ0 sMxPLer() {
        return (IDClkQ0) this._pBPayeeInfoDetailsDao.getValue();
    }

    @Override // androidx.room.Qq2TyU2J
    public UvR31Td createOpenDelegate() {
        return new MY3jR();
    }
}
