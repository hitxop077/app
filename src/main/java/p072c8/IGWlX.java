package p072c8;

import androidx.room.GU39Hcg;
import androidx.room.JQAVH;
import androidx.room.Qq2TyU2J;
import androidx.room.util.Gyx10a;
import androidx.room.util.VVpVRy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p497q7.SFMiYa;
import subv8.AAnYcst;
import subv8.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class IGWlX implements C7hy1o {
    public static final RFQ3AA8 zDWsfFRp = new RFQ3AA8(null);
    public final JQAVH aXYSYCVY;
    public final GU39Hcg eLbhX59K;
    public final Qq2TyU2J eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends GU39Hcg {
        @Override // androidx.room.GU39Hcg
        public String createQuery() {
            return "UPDATE OR REPLACE `pb_payee_meta_info` SET `row_id` = ?,`payeeInfoId` = ?,`payeeMetaId` = ?,`phoneNumber` = ?,`name` = ?,`nickName` = ?,`imageUrl` = ?,`localImageUrl` = ?,`type` = ?,`status` = ?,`isPrimary` = ?,`isDeleted` = ?,`newContactVisibility` = ?,`newVisibilityExpiryTime` = ?,`inviteOnPaytm` = ?,`custId` = ? WHERE `row_id` = ?";
        }

        @Override // androidx.room.GU39Hcg
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void bind(LNd998w statement, FOuNY entity) {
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
            statement.sMxPLer(17, entity.b());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends JQAVH {
        @Override // androidx.room.JQAVH
        public String createQuery() {
            return "INSERT OR REPLACE INTO `pb_payee_meta_info` (`row_id`,`payeeInfoId`,`payeeMetaId`,`phoneNumber`,`name`,`nickName`,`imageUrl`,`localImageUrl`,`type`,`status`,`isPrimary`,`isDeleted`,`newContactVisibility`,`newVisibilityExpiryTime`,`inviteOnPaytm`,`custId`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.JQAVH
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void bind(LNd998w statement, FOuNY entity) {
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
    public static final class RFQ3AA8 {
        public /* synthetic */ RFQ3AA8(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List eszJ2B0a() {
            return CollectionsKt.emptyList();
        }

        public RFQ3AA8() {
        }
    }

    public IGWlX(Qq2TyU2J __db) {
        Intrinsics.checkNotNullParameter(__db, "__db");
        this.eszJ2B0a = __db;
        this.aXYSYCVY = new MY3jR();
        this.eLbhX59K = new AAnYcst();
    }

    public static final List dUI84(String str, List list, subv8.AAnYcst _connection) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        LNd998w lNd998wIqeJCB = _connection.iqeJCB(str);
        try {
            Iterator it2 = list.iterator();
            int i10 = 1;
            while (it2.hasNext()) {
                lNd998wIqeJCB.mdZSo(i10, (String) it2.next());
                i10++;
            }
            int iZDWsfFRp = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "row_id");
            int iZDWsfFRp2 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "payeeInfoId");
            int iZDWsfFRp3 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "payeeMetaId");
            int iZDWsfFRp4 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "phoneNumber");
            int iZDWsfFRp5 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "name");
            int iZDWsfFRp6 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "nickName");
            int iZDWsfFRp7 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, SFMiYa.KEY_CONTACT_IMAGEURL);
            int iZDWsfFRp8 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localImageUrl");
            int iZDWsfFRp9 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "type");
            int iZDWsfFRp10 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "status");
            int iZDWsfFRp11 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isPrimary");
            int iZDWsfFRp12 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, SFMiYa.KEY_IS_DELETED);
            int iZDWsfFRp13 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "newContactVisibility");
            int iZDWsfFRp14 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "newVisibilityExpiryTime");
            int iZDWsfFRp15 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "inviteOnPaytm");
            int iZDWsfFRp16 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "custId");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                long j10 = lNd998wIqeJCB.getLong(iZDWsfFRp);
                String strXtQACAHT = lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp3);
                String strXtQACAHT3 = lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp4);
                String strXtQACAHT4 = lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5);
                String strXtQACAHT5 = lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6);
                String strXtQACAHT6 = lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7);
                String strXtQACAHT7 = lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8);
                int i11 = (int) lNd998wIqeJCB.getLong(iZDWsfFRp9);
                String strXtQACAHT8 = lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10);
                boolean z10 = ((int) lNd998wIqeJCB.getLong(iZDWsfFRp11)) != 0;
                Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp12));
                if (numValueOf != null) {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                } else {
                    boolValueOf = null;
                }
                int i12 = iZDWsfFRp15;
                int i13 = iZDWsfFRp16;
                arrayList.add(new FOuNY(j10, strXtQACAHT, strXtQACAHT2, strXtQACAHT3, strXtQACAHT4, strXtQACAHT5, strXtQACAHT6, strXtQACAHT7, i11, strXtQACAHT8, z10, boolValueOf, lNd998wIqeJCB.isNull(iZDWsfFRp13) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp13), lNd998wIqeJCB.isNull(iZDWsfFRp14) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp14), lNd998wIqeJCB.isNull(i12) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i12)), lNd998wIqeJCB.isNull(i13) ? null : lNd998wIqeJCB.xtQACAHT(i13)));
                iZDWsfFRp5 = iZDWsfFRp5;
                iZDWsfFRp15 = i12;
                iZDWsfFRp16 = i13;
                iZDWsfFRp3 = iZDWsfFRp3;
                iZDWsfFRp4 = iZDWsfFRp4;
                iZDWsfFRp2 = iZDWsfFRp2;
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static final List eLbhX59K(String str, String str2, subv8.AAnYcst _connection) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        LNd998w lNd998wIqeJCB = _connection.iqeJCB(str);
        try {
            lNd998wIqeJCB.mdZSo(1, str2);
            int iZDWsfFRp = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "row_id");
            int iZDWsfFRp2 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "payeeInfoId");
            int iZDWsfFRp3 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "payeeMetaId");
            int iZDWsfFRp4 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "phoneNumber");
            int iZDWsfFRp5 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "name");
            int iZDWsfFRp6 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "nickName");
            int iZDWsfFRp7 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, SFMiYa.KEY_CONTACT_IMAGEURL);
            int iZDWsfFRp8 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localImageUrl");
            int iZDWsfFRp9 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "type");
            int iZDWsfFRp10 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "status");
            int iZDWsfFRp11 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isPrimary");
            int iZDWsfFRp12 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, SFMiYa.KEY_IS_DELETED);
            int iZDWsfFRp13 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "newContactVisibility");
            int iZDWsfFRp14 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "newVisibilityExpiryTime");
            int iZDWsfFRp15 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "inviteOnPaytm");
            int iZDWsfFRp16 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "custId");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                long j10 = lNd998wIqeJCB.getLong(iZDWsfFRp);
                String strXtQACAHT = lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp3);
                String strXtQACAHT3 = lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp4);
                String strXtQACAHT4 = lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5);
                String strXtQACAHT5 = lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6);
                String strXtQACAHT6 = lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7);
                String strXtQACAHT7 = lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8);
                int i10 = (int) lNd998wIqeJCB.getLong(iZDWsfFRp9);
                String strXtQACAHT8 = lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10);
                boolean z10 = ((int) lNd998wIqeJCB.getLong(iZDWsfFRp11)) != 0;
                Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp12));
                if (numValueOf != null) {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                } else {
                    boolValueOf = null;
                }
                int i11 = iZDWsfFRp15;
                int i12 = iZDWsfFRp16;
                arrayList.add(new FOuNY(j10, strXtQACAHT, strXtQACAHT2, strXtQACAHT3, strXtQACAHT4, strXtQACAHT5, strXtQACAHT6, strXtQACAHT7, i10, strXtQACAHT8, z10, boolValueOf, lNd998wIqeJCB.isNull(iZDWsfFRp13) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp13), lNd998wIqeJCB.isNull(iZDWsfFRp14) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp14), lNd998wIqeJCB.isNull(i11) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i11)), lNd998wIqeJCB.isNull(i12) ? null : lNd998wIqeJCB.xtQACAHT(i12)));
                iZDWsfFRp4 = iZDWsfFRp4;
                iZDWsfFRp15 = i11;
                iZDWsfFRp16 = i12;
                iZDWsfFRp2 = iZDWsfFRp2;
                iZDWsfFRp3 = iZDWsfFRp3;
                iZDWsfFRp = iZDWsfFRp;
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static final Unit ivfTYNl(String str, List list, subv8.AAnYcst _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        LNd998w lNd998wIqeJCB = _connection.iqeJCB(str);
        try {
            Iterator it2 = list.iterator();
            int i10 = 1;
            while (it2.hasNext()) {
                lNd998wIqeJCB.mdZSo(i10, (String) it2.next());
                i10++;
            }
            lNd998wIqeJCB.iQJlO();
            return Unit.INSTANCE;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static final int osx7Pl0E(String str, String str2, subv8.AAnYcst _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        LNd998w lNd998wIqeJCB = _connection.iqeJCB(str);
        try {
            lNd998wIqeJCB.mdZSo(1, str2);
            return lNd998wIqeJCB.iQJlO() ? (int) lNd998wIqeJCB.getLong(0) : 0;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static final List zDWsfFRp(String str, subv8.AAnYcst _connection) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        LNd998w lNd998wIqeJCB = _connection.iqeJCB(str);
        try {
            int iZDWsfFRp = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "row_id");
            int iZDWsfFRp2 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "payeeInfoId");
            int iZDWsfFRp3 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "payeeMetaId");
            int iZDWsfFRp4 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "phoneNumber");
            int iZDWsfFRp5 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "name");
            int iZDWsfFRp6 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "nickName");
            int iZDWsfFRp7 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, SFMiYa.KEY_CONTACT_IMAGEURL);
            int iZDWsfFRp8 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "localImageUrl");
            int iZDWsfFRp9 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "type");
            int iZDWsfFRp10 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "status");
            int iZDWsfFRp11 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isPrimary");
            int iZDWsfFRp12 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, SFMiYa.KEY_IS_DELETED);
            int iZDWsfFRp13 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "newContactVisibility");
            int iZDWsfFRp14 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "newVisibilityExpiryTime");
            int iZDWsfFRp15 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "inviteOnPaytm");
            int iZDWsfFRp16 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "custId");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                long j10 = lNd998wIqeJCB.getLong(iZDWsfFRp);
                String strXtQACAHT = lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp3);
                String strXtQACAHT3 = lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp4);
                String strXtQACAHT4 = lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5);
                String strXtQACAHT5 = lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6);
                String strXtQACAHT6 = lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7);
                String strXtQACAHT7 = lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8);
                int i10 = (int) lNd998wIqeJCB.getLong(iZDWsfFRp9);
                String strXtQACAHT8 = lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10);
                boolean z10 = true;
                if (((int) lNd998wIqeJCB.getLong(iZDWsfFRp11)) == 0) {
                    z10 = false;
                }
                Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp12));
                if (numValueOf != null) {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                } else {
                    boolValueOf = null;
                }
                int i11 = iZDWsfFRp15;
                int i12 = iZDWsfFRp16;
                arrayList.add(new FOuNY(j10, strXtQACAHT, strXtQACAHT2, strXtQACAHT3, strXtQACAHT4, strXtQACAHT5, strXtQACAHT6, strXtQACAHT7, i10, strXtQACAHT8, z10, boolValueOf, lNd998wIqeJCB.isNull(iZDWsfFRp13) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp13), lNd998wIqeJCB.isNull(iZDWsfFRp14) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp14), lNd998wIqeJCB.isNull(i11) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(i11)), lNd998wIqeJCB.isNull(i12) ? null : lNd998wIqeJCB.xtQACAHT(i12)));
                iZDWsfFRp4 = iZDWsfFRp4;
                iZDWsfFRp15 = i11;
                iZDWsfFRp16 = i12;
                iZDWsfFRp2 = iZDWsfFRp2;
                iZDWsfFRp3 = iZDWsfFRp3;
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    @Override // p072c8.C7hy1o
    public List a() {
        final String str = "Select * from pb_payee_meta_info order by name";
        return (List) androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, true, false, new Function1() { // from class: c8.B7jyquGm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return IGWlX.zDWsfFRp(str, (AAnYcst) obj);
            }
        });
    }

    @Override // p072c8.C7hy1o
    public void aXYSYCVY(final List id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Delete from pb_payee_meta_info where payeeInfoId in (");
        Gyx10a.eszJ2B0a(sb2, id2.size());
        sb2.append(")");
        final String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, false, true, new Function1() { // from class: c8.F2eIDhA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return IGWlX.ivfTYNl(string, id2, (AAnYcst) obj);
            }
        });
    }

    @Override // p072c8.C7hy1o
    public List b(final String phoneNumber) {
        Intrinsics.checkNotNullParameter(phoneNumber, "phoneNumber");
        final String str = "Select * from pb_payee_meta_info where  phoneNumber =?";
        return (List) androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, true, false, new Function1() { // from class: c8.MkXy0K3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return IGWlX.eLbhX59K(str, phoneNumber, (AAnYcst) obj);
            }
        });
    }

    @Override // p072c8.C7hy1o
    public List eszJ2B0a(final List id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Select * from pb_payee_meta_info where  payeeInfoId in (");
        Gyx10a.eszJ2B0a(sb2, id2.size());
        sb2.append(")");
        final String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return (List) androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, true, false, new Function1() { // from class: c8.CadWAic
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return IGWlX.dUI84(string, id2, (AAnYcst) obj);
            }
        });
    }

    @Override // p072c8.C7hy1o
    public int a(final String mobile) {
        Intrinsics.checkNotNullParameter(mobile, "mobile");
        final String str = "SELECT count(*) from pb_payee_meta_info where phoneNumber = ?";
        return ((Number) androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, true, false, new Function1() { // from class: c8.XaeRKn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(IGWlX.osx7Pl0E(str, mobile, (AAnYcst) obj));
            }
        })).intValue();
    }
}
