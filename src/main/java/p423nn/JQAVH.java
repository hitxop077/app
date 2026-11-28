package p423nn;

import androidx.room.GU39Hcg;
import androidx.room.Qq2TyU2J;
import androidx.room.util.Bv3FS;
import androidx.room.util.VVpVRy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import subv8.AAnYcst;
import subv8.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JQAVH implements p423nn.AAnYcst {
    public final androidx.room.JQAVH aXYSYCVY = new MY3jR();
    public final GU39Hcg eLbhX59K = new AAnYcst();
    public final Qq2TyU2J eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends GU39Hcg {
        public AAnYcst() {
        }

        @Override // androidx.room.GU39Hcg
        public String createQuery() {
            return "DELETE FROM `FraudSmsTable` WHERE `id` = ?";
        }

        @Override // androidx.room.GU39Hcg
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void bind(LNd998w lNd998w, FraudSms fraudSms) {
            if (fraudSms.getId() == null) {
                lNd998w.eImdmIyv(1);
            } else {
                lNd998w.sMxPLer(1, fraudSms.getId().intValue());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends androidx.room.JQAVH {
        public MY3jR() {
        }

        @Override // androidx.room.JQAVH
        public String createQuery() {
            return "INSERT OR REPLACE INTO `FraudSmsTable` (`id`,`idDeviceSmsDb`,`senderId`,`smsBody`,`smsTimestamp`) VALUES (?,?,?,?,?)";
        }

        @Override // androidx.room.JQAVH
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void bind(LNd998w lNd998w, FraudSms fraudSms) {
            if (fraudSms.getId() == null) {
                lNd998w.eImdmIyv(1);
            } else {
                lNd998w.sMxPLer(1, fraudSms.getId().intValue());
            }
            if (fraudSms.getIdDeviceSmsDb() == null) {
                lNd998w.eImdmIyv(2);
            } else {
                lNd998w.mdZSo(2, fraudSms.getIdDeviceSmsDb());
            }
            if (fraudSms.getSenderId() == null) {
                lNd998w.eImdmIyv(3);
            } else {
                lNd998w.mdZSo(3, fraudSms.getSenderId());
            }
            if (fraudSms.getSmsBody() == null) {
                lNd998w.eImdmIyv(4);
            } else {
                lNd998w.mdZSo(4, fraudSms.getSmsBody());
            }
            lNd998w.sMxPLer(5, fraudSms.getSmsTimestamp());
        }
    }

    public JQAVH(Qq2TyU2J qq2TyU2J) {
        this.eszJ2B0a = qq2TyU2J;
    }

    public static /* synthetic */ FraudSms q1ORKN(int i10, subv8.AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM FraudSmsTable WHERE id = ?");
        try {
            lNd998wIqeJCB.sMxPLer(1, i10);
            int iZDWsfFRp = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "id");
            int iZDWsfFRp2 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "idDeviceSmsDb");
            int iZDWsfFRp3 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "senderId");
            int iZDWsfFRp4 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "smsBody");
            int iZDWsfFRp5 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "smsTimestamp");
            FraudSms fraudSms = null;
            if (lNd998wIqeJCB.iQJlO()) {
                fraudSms = new FraudSms(lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp)), lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2), lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp3), lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp4), lNd998wIqeJCB.getLong(iZDWsfFRp5));
            }
            return fraudSms;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Integer qLLw0g(subv8.AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("DELETE FROM FraudSmsTable");
        try {
            lNd998wIqeJCB.iQJlO();
            return Integer.valueOf(Bv3FS.aXYSYCVY(aAnYcst));
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ List rjljd6i(int i10, int i11, subv8.AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM FraudSmsTable ORDER BY smsTimestamp DESC LIMIT ? OFFSET (? - 1) * ?");
        long j10 = i10;
        try {
            lNd998wIqeJCB.sMxPLer(1, j10);
            lNd998wIqeJCB.sMxPLer(2, i11);
            lNd998wIqeJCB.sMxPLer(3, j10);
            int iZDWsfFRp = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "id");
            int iZDWsfFRp2 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "idDeviceSmsDb");
            int iZDWsfFRp3 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "senderId");
            int iZDWsfFRp4 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "smsBody");
            int iZDWsfFRp5 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "smsTimestamp");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                arrayList.add(new FraudSms(lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp)), lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2), lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp3), lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp4), lNd998wIqeJCB.getLong(iZDWsfFRp5)));
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static List yxejkub() {
        return Collections.EMPTY_LIST;
    }

    public static /* synthetic */ Integer zPJpxWz(subv8.AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT COUNT(*) FROM FraudSmsTable");
        try {
            Integer numValueOf = null;
            if (lNd998wIqeJCB.iQJlO() && !lNd998wIqeJCB.isNull(0)) {
                numValueOf = Integer.valueOf((int) lNd998wIqeJCB.getLong(0));
            }
            return numValueOf;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    @Override // p423nn.AAnYcst
    public Object aXYSYCVY(Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: nn.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return JQAVH.zPJpxWz((AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // p423nn.AAnYcst
    public Object dUI84(final FraudSms fraudSms, Continuation continuation) {
        fraudSms.getClass();
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: nn.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.mTWLV(fraudSms, (AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // p423nn.AAnYcst
    public Object eLbhX59K(final List list, Continuation continuation) {
        list.getClass();
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: nn.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.jAM6dcNA(list, (AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // p423nn.AAnYcst
    public Object eszJ2B0a(final int i10, final int i11, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: nn.HicDZW
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return JQAVH.rjljd6i(i10, i11, (AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // p423nn.AAnYcst
    public Object ivfTYNl(Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: nn.GU39Hcg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return JQAVH.qLLw0g((AAnYcst) obj);
            }
        }, continuation);
    }

    public final /* synthetic */ Unit jAM6dcNA(List list, subv8.AAnYcst aAnYcst) {
        this.aXYSYCVY.insert(aAnYcst, (Iterable<Object>) list);
        return Unit.INSTANCE;
    }

    public final /* synthetic */ Integer mTWLV(FraudSms fraudSms, subv8.AAnYcst aAnYcst) {
        return Integer.valueOf(this.eLbhX59K.handle(aAnYcst, fraudSms));
    }

    @Override // p423nn.AAnYcst
    public Object osx7Pl0E(final int i10, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: nn.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return JQAVH.q1ORKN(i10, (AAnYcst) obj);
            }
        }, continuation);
    }

    public final /* synthetic */ Integer rJCQt16(List list, subv8.AAnYcst aAnYcst) {
        return Integer.valueOf(this.eLbhX59K.handleMultiple(aAnYcst, list));
    }

    @Override // p423nn.AAnYcst
    public Object zDWsfFRp(final List list, Continuation continuation) {
        list.getClass();
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: nn.W7Cnq5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.rJCQt16(list, (AAnYcst) obj);
            }
        }, continuation);
    }
}
