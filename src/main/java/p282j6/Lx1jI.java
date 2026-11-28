package p282j6;

import androidx.room.JQAVH;
import androidx.room.Qq2TyU2J;
import androidx.room.util.Gyx10a;
import androidx.room.util.VVpVRy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;
import p466p6.SignalEventDb;
import subv8.AAnYcst;
import subv8.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public final class Lx1jI implements LNd998w {
    public final JQAVH aXYSYCVY = new MY3jR();
    public final Qq2TyU2J eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes.dex */
    public class MY3jR extends JQAVH {
        public MY3jR() {
        }

        @Override // androidx.room.JQAVH
        public String createQuery() {
            return "INSERT OR REPLACE INTO `SignalEventDb` (`id`,`priority`,`deviceDateTime`,`signalEvent`) VALUES (nullif(?, 0),?,?,?)";
        }

        @Override // androidx.room.JQAVH
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void bind(LNd998w lNd998w, SignalEventDb signalEventDb) {
            lNd998w.sMxPLer(1, signalEventDb.getId());
            if (signalEventDb.getPriority() == null) {
                lNd998w.eImdmIyv(2);
            } else {
                lNd998w.sMxPLer(2, signalEventDb.getPriority().intValue());
            }
            if (signalEventDb.getDeviceDateTime() == null) {
                lNd998w.eImdmIyv(3);
            } else {
                lNd998w.sMxPLer(3, signalEventDb.getDeviceDateTime().longValue());
            }
            if (signalEventDb.getSignalEvent() == null) {
                lNd998w.eImdmIyv(4);
            } else {
                lNd998w.mdZSo(4, signalEventDb.getSignalEvent());
            }
        }
    }

    public Lx1jI(Qq2TyU2J qq2TyU2J) {
        this.eszJ2B0a = qq2TyU2J;
    }

    public static /* synthetic */ Object dUI84(String str, List list, AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB(str);
        try {
            Iterator it2 = list.iterator();
            int i10 = 1;
            while (it2.hasNext()) {
                Long l10 = (Long) it2.next();
                if (l10 == null) {
                    lNd998wIqeJCB.eImdmIyv(i10);
                } else {
                    lNd998wIqeJCB.sMxPLer(i10, l10.longValue());
                }
                i10++;
            }
            lNd998wIqeJCB.iQJlO();
            return null;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Integer oZ7qYn(AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT COUNT (*) FROM SignalEventDb ");
        try {
            return Integer.valueOf(lNd998wIqeJCB.iQJlO() ? (int) lNd998wIqeJCB.getLong(0) : 0);
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ List osx7Pl0E(int i10, int i11, AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM SignalEventDb WHERE priority = ? Limit ?");
        try {
            lNd998wIqeJCB.sMxPLer(1, i10);
            lNd998wIqeJCB.sMxPLer(2, i11);
            int iZDWsfFRp = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "id");
            int iZDWsfFRp2 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "priority");
            int iZDWsfFRp3 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "deviceDateTime");
            int iZDWsfFRp4 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "signalEvent");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                arrayList.add(new SignalEventDb(lNd998wIqeJCB.getLong(iZDWsfFRp), lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp2)), lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp3)), lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp4)));
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static List q1ORKN() {
        return Collections.EMPTY_LIST;
    }

    public static /* synthetic */ List qLLw0g(int i10, AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT id FROM SignalEventDb ORDER BY deviceDateTime ASC Limit ?");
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

    public static /* synthetic */ List rjljd6i(int i10, AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM SignalEventDb Limit ?");
        try {
            lNd998wIqeJCB.sMxPLer(1, i10);
            int iZDWsfFRp = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "id");
            int iZDWsfFRp2 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "priority");
            int iZDWsfFRp3 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "deviceDateTime");
            int iZDWsfFRp4 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "signalEvent");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                arrayList.add(new SignalEventDb(lNd998wIqeJCB.getLong(iZDWsfFRp), lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp2)), lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp3)), lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp4)));
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    @Override // p282j6.LNd998w
    public List eLbhX59K(final int i10) {
        return (List) androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, true, false, new Function1() { // from class: j6.GU39Hcg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Lx1jI.qLLw0g(i10, (AAnYcst) obj);
            }
        });
    }

    @Override // p282j6.LNd998w
    public List eszJ2B0a(final int i10) {
        return (List) androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, true, false, new Function1() { // from class: j6.JQAVH
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Lx1jI.rjljd6i(i10, (AAnYcst) obj);
            }
        });
    }

    @Override // p282j6.LNd998w
    public int getCount() {
        return ((Integer) androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, true, false, new Function1() { // from class: j6.HicDZW
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Lx1jI.oZ7qYn((AAnYcst) obj);
            }
        })).intValue();
    }

    @Override // p282j6.LNd998w
    public List ivfTYNl(final int i10, final int i11) {
        return (List) androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, true, false, new Function1() { // from class: j6.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Lx1jI.osx7Pl0E(i11, i10, (AAnYcst) obj);
            }
        });
    }

    public final /* synthetic */ Object uTIfLNK0(SignalEventDb signalEventDb, AAnYcst aAnYcst) {
        this.aXYSYCVY.insert(aAnYcst, signalEventDb);
        return null;
    }

    @Override // p282j6.LNd998w
    public void zDWsfFRp(final SignalEventDb signalEventDb) {
        signalEventDb.getClass();
        androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, false, true, new Function1() { // from class: j6.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.uTIfLNK0(signalEventDb, (AAnYcst) obj);
            }
        });
    }

    @Override // p282j6.LNd998w
    public void aXYSYCVY(final List list) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("DELETE FROM SignalEventDb where id IN (");
        Gyx10a.eszJ2B0a(sb2, list.size());
        sb2.append(jGfEYZZVjlBl.TwPDAdsUT);
        final String string = sb2.toString();
        androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, false, true, new Function1() { // from class: j6.W7Cnq5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Lx1jI.dUI84(string, list, (AAnYcst) obj);
            }
        });
    }
}
