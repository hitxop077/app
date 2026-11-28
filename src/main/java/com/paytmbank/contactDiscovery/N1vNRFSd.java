package com.paytmbank.contactDiscovery;

import androidx.room.Qq2TyU2J;
import com.paytmbank.contactDiscovery.N1vNRFSd;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p072c8.FOuNY;
import p072c8.FjjWA4N;
import p072c8.IvVqPzQ;
import p072c8.RNKsLmd;
import p072c8.TPlO3;
import p072c8.Wl27nX2;
import subv8.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class N1vNRFSd implements com.paytmbank.contactDiscovery.RFQ3AA8 {
    public static final GU39Hcg rjljd6i = new GU39Hcg(null);
    public final androidx.room.JQAVH aXYSYCVY;
    public final androidx.room.JQAVH dUI84;
    public final androidx.room.JQAVH eLbhX59K;
    public final Qq2TyU2J eszJ2B0a;
    public final androidx.room.JQAVH ivfTYNl;
    public final androidx.room.GU39Hcg oZ7qYn;
    public final androidx.room.JQAVH osx7Pl0E;
    public final androidx.room.JQAVH zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends androidx.room.JQAVH {
        @Override // androidx.room.JQAVH
        public String createQuery() {
            return "INSERT OR REPLACE INTO `pb_payee_meta_info` (`row_id`,`payeeInfoId`,`payeeMetaId`,`phoneNumber`,`name`,`nickName`,`imageUrl`,`localImageUrl`,`type`,`status`,`isPrimary`,`isDeleted`,`newContactVisibility`,`newVisibilityExpiryTime`,`inviteOnPaytm`,`custId`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.JQAVH
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void bind(subv8.LNd998w statement, FOuNY entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.sMxPLer(1, entity.b());
            statement.mdZSo(2, entity.j());
            String strK = entity.k();
            if (strK == null) {
                statement.eImdmIyv(3);
            } else {
                statement.mdZSo(3, strK);
            }
            String strL = entity.l();
            if (strL == null) {
                statement.eImdmIyv(4);
            } else {
                statement.mdZSo(4, strL);
            }
            String strF = entity.f();
            if (strF == null) {
                statement.eImdmIyv(5);
            } else {
                statement.mdZSo(5, strF);
            }
            String strI = entity.i();
            if (strI == null) {
                statement.eImdmIyv(6);
            } else {
                statement.mdZSo(6, strI);
            }
            String strC = entity.c();
            if (strC == null) {
                statement.eImdmIyv(7);
            } else {
                statement.mdZSo(7, strC);
            }
            String strE = entity.e();
            if (strE == null) {
                statement.eImdmIyv(8);
            } else {
                statement.mdZSo(8, strE);
            }
            statement.sMxPLer(9, entity.n());
            String strM = entity.m();
            if (strM == null) {
                statement.eImdmIyv(10);
            } else {
                statement.mdZSo(10, strM);
            }
            statement.sMxPLer(11, entity.p() ? 1L : 0L);
            Boolean boolO = entity.o();
            Integer numValueOf = boolO != null ? Integer.valueOf(boolO.booleanValue() ? 1 : 0) : null;
            if (numValueOf == null) {
                statement.eImdmIyv(12);
            } else {
                statement.sMxPLer(12, numValueOf.intValue());
            }
            String strG = entity.g();
            if (strG == null) {
                statement.eImdmIyv(13);
            } else {
                statement.mdZSo(13, strG);
            }
            String strH = entity.h();
            if (strH == null) {
                statement.eImdmIyv(14);
            } else {
                statement.mdZSo(14, strH);
            }
            Integer numD = entity.d();
            if (numD == null) {
                statement.eImdmIyv(15);
            } else {
                statement.sMxPLer(15, numD.intValue());
            }
            String strA = entity.a();
            if (strA == null) {
                statement.eImdmIyv(16);
            } else {
                statement.mdZSo(16, strA);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg {
        public /* synthetic */ GU39Hcg(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List eszJ2B0a() {
            return CollectionsKt.emptyList();
        }

        public GU39Hcg() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends androidx.room.JQAVH {
        @Override // androidx.room.JQAVH
        public /* bridge */ /* synthetic */ void bind(subv8.LNd998w lNd998w, Object obj) {
            p072c8.MY3jR.eszJ2B0a(obj);
            eszJ2B0a(lNd998w, null);
        }

        @Override // androidx.room.JQAVH
        public String createQuery() {
            return "INSERT OR REPLACE INTO `pb_configuration_table` (`id`,`timestamp`,`type`,`fallbackEnabled`) VALUES (nullif(?, 0),?,?,?)";
        }

        public void eszJ2B0a(subv8.LNd998w statement, RNKsLmd entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            throw null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends androidx.room.JQAVH {
        @Override // androidx.room.JQAVH
        public /* bridge */ /* synthetic */ void bind(subv8.LNd998w lNd998w, Object obj) {
            p072c8.MY3jR.eszJ2B0a(obj);
            eszJ2B0a(lNd998w, null);
        }

        @Override // androidx.room.JQAVH
        public String createQuery() {
            return "INSERT OR REPLACE INTO `pb_payee_info` (`id`,`payeeInfoId`,`name`,`nickName`,`isDirty`,`isDeleted`,`type`,`version`,`imageUrl`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?)";
        }

        public void eszJ2B0a(subv8.LNd998w statement, FjjWA4N entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            throw null;
        }
    }

    /* JADX INFO: renamed from: com.paytmbank.contactDiscovery.N1vNRFSd$N1vNRFSd, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1266N1vNRFSd extends androidx.room.JQAVH {
        @Override // androidx.room.JQAVH
        public String createQuery() {
            return "INSERT OR REPLACE INTO `pb_payee_info_table` (`id`,`payeeInfoId`,`isDirty`,`isDeleted`,`type`,`newContactVisibility`,`version`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
        }

        @Override // androidx.room.JQAVH
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void bind(subv8.LNd998w statement, IvVqPzQ entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.sMxPLer(1, entity.a());
            statement.mdZSo(2, entity.c());
            Boolean boolG = entity.g();
            Integer numValueOf = boolG != null ? Integer.valueOf(boolG.booleanValue() ? 1 : 0) : null;
            if (numValueOf == null) {
                statement.eImdmIyv(3);
            } else {
                statement.sMxPLer(3, numValueOf.intValue());
            }
            Boolean boolF = entity.f();
            Integer numValueOf2 = boolF != null ? Integer.valueOf(boolF.booleanValue() ? 1 : 0) : null;
            if (numValueOf2 == null) {
                statement.eImdmIyv(4);
            } else {
                statement.sMxPLer(4, numValueOf2.intValue());
            }
            Integer numD = entity.d();
            if (numD == null) {
                statement.eImdmIyv(5);
            } else {
                statement.sMxPLer(5, numD.intValue());
            }
            String strB = entity.b();
            if (strB == null) {
                statement.eImdmIyv(6);
            } else {
                statement.mdZSo(6, strB);
            }
            String strE = entity.e();
            if (strE == null) {
                statement.eImdmIyv(7);
            } else {
                statement.mdZSo(7, strE);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends androidx.room.JQAVH {
        @Override // androidx.room.JQAVH
        public String createQuery() {
            return "INSERT OR REPLACE INTO `pb_payment_instrument_details` (`row_id`,`paymentInstrumentId`,`type`,`status`,`score`,`payeeInfoId`,`payeeMetaId`,`mobileNo`,`custId`,`bankName`,`instrument_meta_status`,`accountNo`,`ifsc`,`vpa`,`expiryTime`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.JQAVH
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void bind(subv8.LNd998w statement, Wl27nX2 entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.sMxPLer(1, entity.e());
            String strK = entity.k();
            if (strK == null) {
                statement.eImdmIyv(2);
            } else {
                statement.mdZSo(2, strK);
            }
            String strN = entity.n();
            if (strN == null) {
                statement.eImdmIyv(3);
            } else {
                statement.mdZSo(3, strN);
            }
            String strM = entity.m();
            if (strM == null) {
                statement.eImdmIyv(4);
            } else {
                statement.mdZSo(4, strM);
            }
            String strL = entity.l();
            if (strL == null) {
                statement.eImdmIyv(5);
            } else {
                statement.mdZSo(5, strL);
            }
            String strI = entity.i();
            if (strI == null) {
                statement.eImdmIyv(6);
            } else {
                statement.mdZSo(6, strI);
            }
            statement.mdZSo(7, entity.j());
            String strH = entity.h();
            if (strH == null) {
                statement.eImdmIyv(8);
            } else {
                statement.mdZSo(8, strH);
            }
            String strC = entity.c();
            if (strC == null) {
                statement.eImdmIyv(9);
            } else {
                statement.mdZSo(9, strC);
            }
            String strB = entity.b();
            if (strB == null) {
                statement.eImdmIyv(10);
            } else {
                statement.mdZSo(10, strB);
            }
            String strG = entity.g();
            if (strG == null) {
                statement.eImdmIyv(11);
            } else {
                statement.mdZSo(11, strG);
            }
            String strA = entity.a();
            if (strA == null) {
                statement.eImdmIyv(12);
            } else {
                statement.mdZSo(12, strA);
            }
            String strF = entity.f();
            if (strF == null) {
                statement.eImdmIyv(13);
            } else {
                statement.mdZSo(13, strF);
            }
            String strO = entity.o();
            if (strO == null) {
                statement.eImdmIyv(14);
            } else {
                statement.mdZSo(14, strO);
            }
            String strD = entity.d();
            if (strD == null) {
                statement.eImdmIyv(15);
            } else {
                statement.mdZSo(15, strD);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends androidx.room.GU39Hcg {
        @Override // androidx.room.GU39Hcg
        public /* bridge */ /* synthetic */ void bind(subv8.LNd998w lNd998w, Object obj) {
            p072c8.MY3jR.eszJ2B0a(obj);
            eszJ2B0a(lNd998w, null);
        }

        @Override // androidx.room.GU39Hcg
        public String createQuery() {
            return "DELETE FROM `pb_payee_info` WHERE `id` = ?";
        }

        public void eszJ2B0a(subv8.LNd998w statement, FjjWA4N entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            throw null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends androidx.room.JQAVH {
        @Override // androidx.room.JQAVH
        public String createQuery() {
            return "INSERT OR REPLACE INTO `pb_non_existed_contacts` (`row_id`,`contactId`,`type`,`mobileNumber`) VALUES (nullif(?, 0),?,?,?)";
        }

        @Override // androidx.room.JQAVH
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void bind(subv8.LNd998w statement, TPlO3 entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.sMxPLer(1, entity.b());
            statement.mdZSo(2, entity.a());
            Integer numD = entity.d();
            if (numD == null) {
                statement.eImdmIyv(3);
            } else {
                statement.sMxPLer(3, numD.intValue());
            }
            String strC = entity.c();
            if (strC == null) {
                statement.eImdmIyv(4);
            } else {
                statement.mdZSo(4, strC);
            }
        }
    }

    public N1vNRFSd(Qq2TyU2J __db) {
        Intrinsics.checkNotNullParameter(__db, "__db");
        this.eszJ2B0a = __db;
        this.aXYSYCVY = new MY3jR();
        this.eLbhX59K = new AAnYcst();
        this.zDWsfFRp = new RFQ3AA8();
        this.ivfTYNl = new LNd998w();
        this.osx7Pl0E = new C1266N1vNRFSd();
        this.dUI84 = new XbU7b();
        this.oZ7qYn = new W7Cnq5();
    }

    public static final Unit dUI84(N1vNRFSd n1vNRFSd, IvVqPzQ ivVqPzQ, subv8.AAnYcst _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        n1vNRFSd.osx7Pl0E.insert(_connection, ivVqPzQ);
        return Unit.INSTANCE;
    }

    public static final Unit oZ7qYn(N1vNRFSd n1vNRFSd, VVpVRy.MY3jR mY3jR, subv8.AAnYcst aAnYcst) {
        Intrinsics.checkNotNullParameter(aAnYcst, "<unused var>");
        com.paytmbank.contactDiscovery.RFQ3AA8.MY3jR.eszJ2B0a(n1vNRFSd, mY3jR);
        return Unit.INSTANCE;
    }

    public static final Unit q1ORKN(N1vNRFSd n1vNRFSd, IvVqPzQ ivVqPzQ, subv8.AAnYcst _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        n1vNRFSd.osx7Pl0E.insert(_connection, ivVqPzQ);
        return Unit.INSTANCE;
    }

    public static final Unit qLLw0g(String str, String str2, subv8.AAnYcst _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        subv8.LNd998w lNd998wIqeJCB = _connection.iqeJCB(str);
        try {
            lNd998wIqeJCB.mdZSo(1, str2);
            lNd998wIqeJCB.iQJlO();
            return Unit.INSTANCE;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static final Unit rjljd6i(N1vNRFSd n1vNRFSd, VVpVRy.AAnYcst aAnYcst, subv8.AAnYcst aAnYcst2) {
        Intrinsics.checkNotNullParameter(aAnYcst2, "<unused var>");
        com.paytmbank.contactDiscovery.RFQ3AA8.MY3jR.aXYSYCVY(n1vNRFSd, aAnYcst);
        return Unit.INSTANCE;
    }

    public static final Unit uTIfLNK0(N1vNRFSd n1vNRFSd, List list, subv8.AAnYcst _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        n1vNRFSd.zDWsfFRp.insert(_connection, (Iterable<Object>) list);
        return Unit.INSTANCE;
    }

    public static final Unit uYRSwDm(String str, String str2, subv8.AAnYcst _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        subv8.LNd998w lNd998wIqeJCB = _connection.iqeJCB(str);
        try {
            lNd998wIqeJCB.mdZSo(1, str2);
            lNd998wIqeJCB.iQJlO();
            return Unit.INSTANCE;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static final Unit zPJpxWz(N1vNRFSd n1vNRFSd, List list, subv8.AAnYcst _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        n1vNRFSd.eLbhX59K.insert(_connection, (Iterable<Object>) list);
        return Unit.INSTANCE;
    }

    @Override // com.paytmbank.contactDiscovery.RFQ3AA8
    public void a(final String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        final String str = "Delete from pb_payee_meta_info where payeeInfoId =?";
        androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, false, true, new Function1() { // from class: c8.AliKj1I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return N1vNRFSd.uYRSwDm(str, id2, (AAnYcst) obj);
            }
        });
    }

    @Override // com.paytmbank.contactDiscovery.RFQ3AA8
    public void aXYSYCVY(final List payeeMetaInfo) {
        Intrinsics.checkNotNullParameter(payeeMetaInfo, "payeeMetaInfo");
        androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, false, true, new Function1() { // from class: c8.EY5bX
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return N1vNRFSd.zPJpxWz(this.njNibPNp, payeeMetaInfo, (AAnYcst) obj);
            }
        });
    }

    @Override // com.paytmbank.contactDiscovery.RFQ3AA8
    public void b(final String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        final String str = "Delete from pb_payment_instrument_details where payeeInfoId  =?";
        androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, false, true, new Function1() { // from class: c8.PGzD6265
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return N1vNRFSd.qLLw0g(str, id2, (AAnYcst) obj);
            }
        });
    }

    @Override // com.paytmbank.contactDiscovery.RFQ3AA8
    public void eLbhX59K(final VVpVRy.AAnYcst data) {
        Intrinsics.checkNotNullParameter(data, "data");
        androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, false, true, new Function1() { // from class: c8.RkdvoZ
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return N1vNRFSd.rjljd6i(this.njNibPNp, data, (AAnYcst) obj);
            }
        });
    }

    @Override // com.paytmbank.contactDiscovery.RFQ3AA8
    public void eszJ2B0a(final List paymentInstrumentDetails) {
        Intrinsics.checkNotNullParameter(paymentInstrumentDetails, "paymentInstrumentDetails");
        androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, false, true, new Function1() { // from class: c8.ItX6BnZf
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return N1vNRFSd.uTIfLNK0(this.njNibPNp, paymentInstrumentDetails, (AAnYcst) obj);
            }
        });
    }

    @Override // com.paytmbank.contactDiscovery.RFQ3AA8
    public void ivfTYNl(final IvVqPzQ payeeInfo) {
        Intrinsics.checkNotNullParameter(payeeInfo, "payeeInfo");
        androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, false, true, new Function1() { // from class: c8.GMtmhHQ
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return N1vNRFSd.dUI84(this.njNibPNp, payeeInfo, (AAnYcst) obj);
            }
        });
    }

    @Override // com.paytmbank.contactDiscovery.RFQ3AA8
    public void osx7Pl0E(final IvVqPzQ payeeInfoDetails) {
        Intrinsics.checkNotNullParameter(payeeInfoDetails, "payeeInfoDetails");
        androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, false, true, new Function1() { // from class: c8.ZKBAd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return N1vNRFSd.q1ORKN(this.njNibPNp, payeeInfoDetails, (AAnYcst) obj);
            }
        });
    }

    @Override // com.paytmbank.contactDiscovery.RFQ3AA8
    public void zDWsfFRp(final VVpVRy.MY3jR dbAddPhoneBook) {
        Intrinsics.checkNotNullParameter(dbAddPhoneBook, "dbAddPhoneBook");
        androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, false, true, new Function1() { // from class: c8.IMpOqqn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return N1vNRFSd.oZ7qYn(this.njNibPNp, dbAddPhoneBook, (AAnYcst) obj);
            }
        });
    }
}
