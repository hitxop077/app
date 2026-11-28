package p009a5;

import androidx.room.JQAVH;
import androidx.room.Qq2TyU2J;
import androidx.room.util.Gyx10a;
import androidx.room.util.VVpVRy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import net.one97.storefront.utils.GAUtil;
import p497q7.SFMiYa;
import subv8.AAnYcst;
import subv8.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class W7Cnq5 implements p009a5.MY3jR {
    public final JQAVH aXYSYCVY = new MY3jR();
    public final Qq2TyU2J eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends JQAVH {
        public MY3jR() {
        }

        @Override // androidx.room.JQAVH
        public String createQuery() {
            return "INSERT OR REPLACE INTO `Event` (`id`,`event_type`,`device_id`,`customer_id`,`event_data`,`filter_dimensions`,`longitude`,`latitude`,`default_location`,`priority`,`date_time`,`event_log_time`,`network_type`) VALUES (nullif(?, 0),?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.JQAVH
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void bind(LNd998w lNd998w, p343l5.MY3jR mY3jR) {
            lNd998w.sMxPLer(1, mY3jR.dUI84());
            if (mY3jR.osx7Pl0E() == null) {
                lNd998w.eImdmIyv(2);
            } else {
                lNd998w.mdZSo(2, mY3jR.osx7Pl0E());
            }
            if (mY3jR.eLbhX59K() == null) {
                lNd998w.eImdmIyv(3);
            } else {
                lNd998w.mdZSo(3, mY3jR.eLbhX59K());
            }
            if (mY3jR.eszJ2B0a() == null) {
                lNd998w.eImdmIyv(4);
            } else {
                lNd998w.mdZSo(4, mY3jR.eszJ2B0a());
            }
            if (mY3jR.zDWsfFRp() == null) {
                lNd998w.eImdmIyv(5);
            } else {
                lNd998w.mdZSo(5, mY3jR.zDWsfFRp());
            }
            lNd998w.sMxPLer(6, mY3jR.uTIfLNK0() ? 1L : 0L);
            if (mY3jR.rjljd6i() == null) {
                lNd998w.eImdmIyv(7);
            } else {
                lNd998w.mdZSo(7, mY3jR.rjljd6i());
            }
            if (mY3jR.oZ7qYn() == null) {
                lNd998w.eImdmIyv(8);
            } else {
                lNd998w.mdZSo(8, mY3jR.oZ7qYn());
            }
            lNd998w.sMxPLer(9, mY3jR.q1ORKN() ? 1L : 0L);
            lNd998w.sMxPLer(10, mY3jR.qLLw0g());
            lNd998w.sMxPLer(11, mY3jR.aXYSYCVY());
            lNd998w.sMxPLer(12, mY3jR.ivfTYNl());
            if (mY3jR.zPJpxWz() == null) {
                lNd998w.eImdmIyv(13);
            } else {
                lNd998w.mdZSo(13, mY3jR.zPJpxWz());
            }
        }
    }

    public W7Cnq5(Qq2TyU2J qq2TyU2J) {
        this.eszJ2B0a = qq2TyU2J;
    }

    public static /* synthetic */ Object dUI84(String str, List list, AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB(str);
        int i10 = 1;
        try {
            if (list == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    Long l10 = (Long) it2.next();
                    if (l10 == null) {
                        lNd998wIqeJCB.eImdmIyv(i10);
                    } else {
                        lNd998wIqeJCB.sMxPLer(i10, l10.longValue());
                    }
                    i10++;
                }
            }
            lNd998wIqeJCB.iQJlO();
            lNd998wIqeJCB.close();
            return null;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    public static /* synthetic */ List oZ7qYn(int i10, AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT id FROM Event ORDER BY event_log_time ASC Limit ?");
        try {
            lNd998wIqeJCB.sMxPLer(1, i10);
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                arrayList.add(lNd998wIqeJCB.isNull(0) ? null : Long.valueOf(lNd998wIqeJCB.getLong(0)));
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ List osx7Pl0E(int i10, AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM Event Limit ?");
        try {
            lNd998wIqeJCB.sMxPLer(1, i10);
            int iZDWsfFRp = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "id");
            int iZDWsfFRp2 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, GAUtil.EVENT_TYPE);
            int iZDWsfFRp3 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "device_id");
            int iZDWsfFRp4 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, SFMiYa.CUSTOMER_ID_KEY);
            int iZDWsfFRp5 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "event_data");
            int iZDWsfFRp6 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "filter_dimensions");
            int iZDWsfFRp7 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "longitude");
            int iZDWsfFRp8 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "latitude");
            int iZDWsfFRp9 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "default_location");
            int iZDWsfFRp10 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "priority");
            int iZDWsfFRp11 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "date_time");
            int iZDWsfFRp12 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "event_log_time");
            int iZDWsfFRp13 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "network_type");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                p343l5.MY3jR mY3jR = new p343l5.MY3jR();
                int i11 = iZDWsfFRp13;
                ArrayList arrayList2 = arrayList;
                mY3jR.bsO5Vo(lNd998wIqeJCB.getLong(iZDWsfFRp));
                String strXtQACAHT = null;
                mY3jR.oyaOvpOs(lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2));
                mY3jR.rJCQt16(lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp3));
                mY3jR.uYRSwDm(lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp4));
                mY3jR.jAM6dcNA(lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5));
                int i12 = iZDWsfFRp;
                int i13 = iZDWsfFRp2;
                mY3jR.n84TFkA9(((int) lNd998wIqeJCB.getLong(iZDWsfFRp6)) != 0);
                mY3jR.c1pvtY(lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7));
                mY3jR.sMxPLer(lNd998wIqeJCB.isNull(iZDWsfFRp8) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp8));
                int i14 = iZDWsfFRp3;
                mY3jR.mTWLV(((int) lNd998wIqeJCB.getLong(iZDWsfFRp9)) != 0);
                mY3jR.mK94T((int) lNd998wIqeJCB.getLong(iZDWsfFRp10));
                mY3jR.yxejkub(lNd998wIqeJCB.getLong(iZDWsfFRp11));
                mY3jR.rtsRj(lNd998wIqeJCB.getLong(iZDWsfFRp12));
                if (!lNd998wIqeJCB.isNull(i11)) {
                    strXtQACAHT = lNd998wIqeJCB.xtQACAHT(i11);
                }
                mY3jR.eImdmIyv(strXtQACAHT);
                arrayList2.add(mY3jR);
                arrayList = arrayList2;
                iZDWsfFRp3 = i14;
                iZDWsfFRp = i12;
                iZDWsfFRp13 = i11;
                iZDWsfFRp2 = i13;
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Integer rjljd6i(AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT COUNT (*) FROM Event ");
        try {
            return Integer.valueOf(lNd998wIqeJCB.iQJlO() ? (int) lNd998wIqeJCB.getLong(0) : 0);
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static List zPJpxWz() {
        return Collections.EMPTY_LIST;
    }

    @Override // p009a5.MY3jR
    public void aXYSYCVY(final List list) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("DELETE FROM Event where id IN (");
        Gyx10a.eszJ2B0a(sb2, list == null ? 1 : list.size());
        sb2.append(")");
        final String string = sb2.toString();
        androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, false, true, new Function1() { // from class: a5.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return W7Cnq5.dUI84(string, list, (AAnYcst) obj);
            }
        });
    }

    @Override // p009a5.MY3jR
    public List eLbhX59K(final int i10) {
        return (List) androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, true, false, new Function1() { // from class: a5.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return W7Cnq5.oZ7qYn(i10, (AAnYcst) obj);
            }
        });
    }

    @Override // p009a5.MY3jR
    public List eszJ2B0a(final int i10) {
        return (List) androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, true, false, new Function1() { // from class: a5.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return W7Cnq5.osx7Pl0E(i10, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // p009a5.MY3jR
    public int getCount() {
        return ((Integer) androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, true, false, new Function1() { // from class: a5.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return W7Cnq5.rjljd6i((AAnYcst) obj);
            }
        })).intValue();
    }

    public final /* synthetic */ Object qLLw0g(p343l5.MY3jR mY3jR, AAnYcst aAnYcst) {
        this.aXYSYCVY.insert(aAnYcst, mY3jR);
        return null;
    }

    @Override // p009a5.MY3jR
    public void zDWsfFRp(final p343l5.MY3jR mY3jR) {
        androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, false, true, new Function1() { // from class: a5.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.qLLw0g(mY3jR, (AAnYcst) obj);
            }
        });
    }
}
