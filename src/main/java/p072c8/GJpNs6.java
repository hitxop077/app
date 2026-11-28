package p072c8;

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
public final class GJpNs6 implements IDClkQ0 {
    public static final AAnYcst eLbhX59K = new AAnYcst(null);
    public final JQAVH aXYSYCVY;
    public final Qq2TyU2J eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final List eszJ2B0a() {
            return CollectionsKt.emptyList();
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends JQAVH {
        @Override // androidx.room.JQAVH
        public String createQuery() {
            return "INSERT OR REPLACE INTO `pb_payee_info_table` (`id`,`payeeInfoId`,`isDirty`,`isDeleted`,`type`,`newContactVisibility`,`version`) VALUES (nullif(?, 0),?,?,?,?,?,?)";
        }

        @Override // androidx.room.JQAVH
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void bind(LNd998w statement, IvVqPzQ entity) {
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

    public GJpNs6(Qq2TyU2J __db) {
        Intrinsics.checkNotNullParameter(__db, "__db");
        this.eszJ2B0a = __db;
        this.aXYSYCVY = new MY3jR();
    }

    public static final int dUI84(String str, List list, subv8.AAnYcst _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        LNd998w lNd998wIqeJCB = _connection.iqeJCB(str);
        try {
            Iterator it2 = list.iterator();
            int i10 = 1;
            while (it2.hasNext()) {
                lNd998wIqeJCB.sMxPLer(i10, ((Number) it2.next()).intValue());
                i10++;
            }
            return lNd998wIqeJCB.iQJlO() ? (int) lNd998wIqeJCB.getLong(0) : 0;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static final int eLbhX59K(String str, List list, subv8.AAnYcst _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        LNd998w lNd998wIqeJCB = _connection.iqeJCB(str);
        try {
            Iterator it2 = list.iterator();
            int i10 = 1;
            while (it2.hasNext()) {
                lNd998wIqeJCB.sMxPLer(i10, ((Number) it2.next()).intValue());
                i10++;
            }
            return lNd998wIqeJCB.iQJlO() ? (int) lNd998wIqeJCB.getLong(0) : 0;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static final List ivfTYNl(String str, int i10, subv8.AAnYcst _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        LNd998w lNd998wIqeJCB = _connection.iqeJCB(str);
        try {
            lNd998wIqeJCB.sMxPLer(1, i10);
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                arrayList.add(new IvVqPzQ(lNd998wIqeJCB.getLong(0), lNd998wIqeJCB.xtQACAHT(1), null, null, lNd998wIqeJCB.isNull(2) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(2)), null, lNd998wIqeJCB.isNull(3) ? null : lNd998wIqeJCB.xtQACAHT(3)));
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static final Unit osx7Pl0E(String str, int i10, List list, int i11, int i12, subv8.AAnYcst _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        LNd998w lNd998wIqeJCB = _connection.iqeJCB(str);
        try {
            lNd998wIqeJCB.sMxPLer(1, i10);
            Iterator it2 = list.iterator();
            int i13 = 2;
            while (it2.hasNext()) {
                lNd998wIqeJCB.mdZSo(i13, (String) it2.next());
                i13++;
            }
            lNd998wIqeJCB.sMxPLer(i11 + 2, i12);
            lNd998wIqeJCB.iQJlO();
            return Unit.INSTANCE;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static final List zDWsfFRp(String str, int i10, int i11, subv8.AAnYcst _connection) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        LNd998w lNd998wIqeJCB = _connection.iqeJCB(str);
        try {
            lNd998wIqeJCB.sMxPLer(1, i10);
            lNd998wIqeJCB.sMxPLer(2, i11);
            int iZDWsfFRp = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "id");
            int iZDWsfFRp2 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "payeeInfoId");
            int iZDWsfFRp3 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isDirty");
            int iZDWsfFRp4 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, SFMiYa.KEY_IS_DELETED);
            int iZDWsfFRp5 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "type");
            int iZDWsfFRp6 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "newContactVisibility");
            int iZDWsfFRp7 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "version");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                long j10 = lNd998wIqeJCB.getLong(iZDWsfFRp);
                String strXtQACAHT = lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp3));
                if (numValueOf != null) {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                } else {
                    boolValueOf = null;
                }
                Integer numValueOf2 = lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp4));
                if (numValueOf2 != null) {
                    boolValueOf2 = Boolean.valueOf(numValueOf2.intValue() != 0);
                } else {
                    boolValueOf2 = null;
                }
                arrayList.add(new IvVqPzQ(j10, strXtQACAHT, boolValueOf, boolValueOf2, lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp5)), lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6), lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7)));
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    @Override // p072c8.IDClkQ0
    public List a(final int i10) {
        final String str = "Select id,payeeInfoId,type,version from pb_payee_info_table  where type=? and isDeleted=0 order by payeeInfoId";
        return (List) androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, true, false, new Function1() { // from class: c8.HTDmd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GJpNs6.ivfTYNl(str, i10, (AAnYcst) obj);
            }
        });
    }

    @Override // p072c8.IDClkQ0
    public int aXYSYCVY(final List typeList) {
        Intrinsics.checkNotNullParameter(typeList, "typeList");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Select count(*) from pb_payee_info_table where type in (");
        Gyx10a.eszJ2B0a(sb2, typeList.size());
        sb2.append(")");
        final String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return ((Number) androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, true, false, new Function1() { // from class: c8.FtzTzIH2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(GJpNs6.dUI84(string, typeList, (AAnYcst) obj));
            }
        })).intValue();
    }

    @Override // p072c8.IDClkQ0
    public void dhljW(final int i10, final int i11, final List id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("update pb_payee_info_table set isDeleted=");
        sb2.append("?");
        sb2.append(" where payeeInfoId in (");
        final int size = id2.size();
        Gyx10a.eszJ2B0a(sb2, size);
        sb2.append(") and type=");
        sb2.append("?");
        final String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, false, true, new Function1() { // from class: c8.HUx1xD
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GJpNs6.osx7Pl0E(string, i11, id2, size, i10, (AAnYcst) obj);
            }
        });
    }

    @Override // p072c8.IDClkQ0
    public int eszJ2B0a(final List typeList) {
        Intrinsics.checkNotNullParameter(typeList, "typeList");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Select count(*) from pb_payee_info_table where type in (");
        Gyx10a.eszJ2B0a(sb2, typeList.size());
        sb2.append(") and isDirty=1 and isDeleted=0");
        final String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return ((Number) androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, true, false, new Function1() { // from class: c8.IGmZk
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(GJpNs6.eLbhX59K(string, typeList, (AAnYcst) obj));
            }
        })).intValue();
    }

    @Override // p072c8.IDClkQ0
    public List htsFy(final int i10, final int i11) {
        final String str = "Select * from pb_payee_info_table where type=?  and isDirty=?  and isDeleted=0 order by id ";
        return (List) androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, true, false, new Function1() { // from class: c8.PI2oT3rO
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GJpNs6.zDWsfFRp(str, i10, i11, (AAnYcst) obj);
            }
        });
    }
}
