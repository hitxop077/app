package p072c8;

import androidx.room.JQAVH;
import androidx.room.Qq2TyU2J;
import androidx.room.util.VVpVRy;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import subv8.AAnYcst;
import subv8.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class BcXKTU implements VaiTyLF {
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
            return "INSERT OR REPLACE INTO `pb_non_existed_contacts` (`row_id`,`contactId`,`type`,`mobileNumber`) VALUES (nullif(?, 0),?,?,?)";
        }

        @Override // androidx.room.JQAVH
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void bind(LNd998w statement, TPlO3 entity) {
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

    public BcXKTU(Qq2TyU2J __db) {
        Intrinsics.checkNotNullParameter(__db, "__db");
        this.eszJ2B0a = __db;
        this.aXYSYCVY = new MY3jR();
    }

    public static final Unit eLbhX59K(BcXKTU bcXKTU, List list, subv8.AAnYcst _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        bcXKTU.aXYSYCVY.insert(_connection, (Iterable<Object>) list);
        return Unit.INSTANCE;
    }

    public static final List eszJ2B0a(String str, int i10, subv8.AAnYcst _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        LNd998w lNd998wIqeJCB = _connection.iqeJCB(str);
        try {
            lNd998wIqeJCB.sMxPLer(1, i10);
            int iZDWsfFRp = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "row_id");
            int iZDWsfFRp2 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "contactId");
            int iZDWsfFRp3 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "type");
            int iZDWsfFRp4 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mobileNumber");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                arrayList.add(new TPlO3(lNd998wIqeJCB.getLong(iZDWsfFRp), lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2), lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp3)), lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp4)));
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    @Override // p072c8.VaiTyLF
    public List a(final int i10) {
        final String str = "Select * from pb_non_existed_contacts where type=?";
        return (List) androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, true, false, new Function1() { // from class: c8.ROakya
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BcXKTU.eszJ2B0a(str, i10, (AAnYcst) obj);
            }
        });
    }

    @Override // p072c8.VaiTyLF
    public void aXYSYCVY(final List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, false, true, new Function1() { // from class: c8.CPitRVD
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BcXKTU.eLbhX59K(this.njNibPNp, list, (AAnYcst) obj);
            }
        });
    }
}
