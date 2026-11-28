package p072c8;

import androidx.room.GU39Hcg;
import androidx.room.JQAVH;
import androidx.room.Qq2TyU2J;
import androidx.room.util.VVpVRy;
import com.paytm.contactsSdk.constant.ContactsConstant;
import easypay.manager.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import subv8.AAnYcst;
import subv8.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class OTtpwH implements Sk4GIh {
    public static final RFQ3AA8 zDWsfFRp = new RFQ3AA8(null);
    public final JQAVH aXYSYCVY;
    public final GU39Hcg eLbhX59K;
    public final Qq2TyU2J eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends GU39Hcg {
        @Override // androidx.room.GU39Hcg
        public String createQuery() {
            return "UPDATE OR REPLACE `pb_payment_instrument_details` SET `row_id` = ?,`paymentInstrumentId` = ?,`type` = ?,`status` = ?,`score` = ?,`payeeInfoId` = ?,`payeeMetaId` = ?,`mobileNo` = ?,`custId` = ?,`bankName` = ?,`instrument_meta_status` = ?,`accountNo` = ?,`ifsc` = ?,`vpa` = ?,`expiryTime` = ? WHERE `row_id` = ?";
        }

        @Override // androidx.room.GU39Hcg
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void bind(LNd998w statement, Wl27nX2 entity) {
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
            statement.sMxPLer(16, entity.e());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends JQAVH {
        @Override // androidx.room.JQAVH
        public String createQuery() {
            return "INSERT OR REPLACE INTO `pb_payment_instrument_details` (`row_id`,`paymentInstrumentId`,`type`,`status`,`score`,`payeeInfoId`,`payeeMetaId`,`mobileNo`,`custId`,`bankName`,`instrument_meta_status`,`accountNo`,`ifsc`,`vpa`,`expiryTime`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.JQAVH
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void bind(LNd998w statement, Wl27nX2 entity) {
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

    public OTtpwH(Qq2TyU2J __db) {
        Intrinsics.checkNotNullParameter(__db, "__db");
        this.eszJ2B0a = __db;
        this.aXYSYCVY = new MY3jR();
        this.eLbhX59K = new AAnYcst();
    }

    public static final List eszJ2B0a(String str, String str2, subv8.AAnYcst _connection) {
        int i10;
        String strXtQACAHT;
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        LNd998w lNd998wIqeJCB = _connection.iqeJCB(str);
        try {
            lNd998wIqeJCB.mdZSo(1, str2);
            int iZDWsfFRp = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "row_id");
            int iZDWsfFRp2 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "paymentInstrumentId");
            int iZDWsfFRp3 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "type");
            int iZDWsfFRp4 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "status");
            int iZDWsfFRp5 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, ContactsConstant.SCORE);
            int iZDWsfFRp6 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "payeeInfoId");
            int iZDWsfFRp7 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "payeeMetaId");
            int iZDWsfFRp8 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mobileNo");
            int iZDWsfFRp9 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "custId");
            int iZDWsfFRp10 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, Constants.EVENTS_BANK_NAME);
            int iZDWsfFRp11 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "instrument_meta_status");
            int iZDWsfFRp12 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "accountNo");
            int iZDWsfFRp13 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "ifsc");
            int iZDWsfFRp14 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "vpa");
            int iZDWsfFRp15 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "expiryTime");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                long j10 = lNd998wIqeJCB.getLong(iZDWsfFRp);
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                String strXtQACAHT3 = lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp3);
                String strXtQACAHT4 = lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp4);
                String strXtQACAHT5 = lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5);
                String strXtQACAHT6 = lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6);
                String strXtQACAHT7 = lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7);
                String strXtQACAHT8 = lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8);
                String strXtQACAHT9 = lNd998wIqeJCB.isNull(iZDWsfFRp9) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp9);
                String strXtQACAHT10 = lNd998wIqeJCB.isNull(iZDWsfFRp10) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp10);
                String strXtQACAHT11 = lNd998wIqeJCB.isNull(iZDWsfFRp11) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp11);
                String strXtQACAHT12 = lNd998wIqeJCB.isNull(iZDWsfFRp12) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp12);
                String strXtQACAHT13 = lNd998wIqeJCB.isNull(iZDWsfFRp13) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp13);
                if (lNd998wIqeJCB.isNull(iZDWsfFRp14)) {
                    i10 = iZDWsfFRp;
                    strXtQACAHT = null;
                } else {
                    i10 = iZDWsfFRp;
                    strXtQACAHT = lNd998wIqeJCB.xtQACAHT(iZDWsfFRp14);
                }
                int i11 = iZDWsfFRp15;
                arrayList.add(new Wl27nX2(j10, strXtQACAHT2, strXtQACAHT3, strXtQACAHT4, strXtQACAHT5, strXtQACAHT6, strXtQACAHT7, strXtQACAHT8, strXtQACAHT9, strXtQACAHT10, strXtQACAHT11, strXtQACAHT12, strXtQACAHT13, strXtQACAHT, lNd998wIqeJCB.isNull(iZDWsfFRp15) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp15)));
                iZDWsfFRp = i10;
                iZDWsfFRp15 = i11;
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    @Override // p072c8.Sk4GIh
    public List a(final String pId) {
        Intrinsics.checkNotNullParameter(pId, "pId");
        final String str = "Select * from pb_payment_instrument_details where  payeeMetaId =?";
        return (List) androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, true, false, new Function1() { // from class: c8.UhFXwfhx
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OTtpwH.eszJ2B0a(str, pId, (AAnYcst) obj);
            }
        });
    }
}
