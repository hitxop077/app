package Y5;

import androidx.room.Qq2TyU2J;
import com.paytm.notification.models.db.PushData;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class VI3TfJlk implements JQAVH {
    public final androidx.room.JQAVH aXYSYCVY = new MY3jR();
    public final androidx.room.GU39Hcg eLbhX59K = new AAnYcst();
    public final Qq2TyU2J eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends androidx.room.GU39Hcg {
        public AAnYcst() {
        }

        @Override // androidx.room.GU39Hcg
        public String createQuery() {
            return "UPDATE OR ABORT `PushData` SET `id` = ?,`pushIdentifier` = ?,`expiry` = ? WHERE `id` = ?";
        }

        @Override // androidx.room.GU39Hcg
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void bind(subv8.LNd998w lNd998w, PushData pushData) {
            lNd998w.sMxPLer(1, pushData.getId());
            if (pushData.getPushIdentifier() == null) {
                lNd998w.eImdmIyv(2);
            } else {
                lNd998w.mdZSo(2, pushData.getPushIdentifier());
            }
            lNd998w.sMxPLer(3, pushData.getExpiry());
            lNd998w.sMxPLer(4, pushData.getId());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends androidx.room.JQAVH {
        public MY3jR() {
        }

        @Override // androidx.room.JQAVH
        public String createQuery() {
            return "INSERT OR REPLACE INTO `PushData` (`id`,`pushIdentifier`,`expiry`) VALUES (nullif(?, 0),?,?)";
        }

        @Override // androidx.room.JQAVH
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void bind(subv8.LNd998w lNd998w, PushData pushData) {
            lNd998w.sMxPLer(1, pushData.getId());
            if (pushData.getPushIdentifier() == null) {
                lNd998w.eImdmIyv(2);
            } else {
                lNd998w.mdZSo(2, pushData.getPushIdentifier());
            }
            lNd998w.sMxPLer(3, pushData.getExpiry());
        }
    }

    public VI3TfJlk(Qq2TyU2J qq2TyU2J) {
        this.eszJ2B0a = qq2TyU2J;
    }

    public static /* synthetic */ PushData dUI84(String str, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM PushData WHERE pushIdentifier = ?");
        try {
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.mdZSo(1, str);
            }
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "id");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "pushIdentifier");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "expiry");
            PushData pushData = null;
            String strXtQACAHT = null;
            if (lNd998wIqeJCB.iQJlO()) {
                if (!lNd998wIqeJCB.isNull(iZDWsfFRp2)) {
                    strXtQACAHT = lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                }
                PushData pushData2 = new PushData(strXtQACAHT, lNd998wIqeJCB.getLong(iZDWsfFRp3));
                pushData2.setId(lNd998wIqeJCB.getLong(iZDWsfFRp));
                pushData = pushData2;
            }
            lNd998wIqeJCB.close();
            return pushData;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    public static /* synthetic */ List osx7Pl0E(subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM PushData");
        try {
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "id");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "pushIdentifier");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "expiry");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                PushData pushData = new PushData(lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2), lNd998wIqeJCB.getLong(iZDWsfFRp3));
                pushData.setId(lNd998wIqeJCB.getLong(iZDWsfFRp));
                arrayList.add(pushData);
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static List qLLw0g() {
        return Collections.EMPTY_LIST;
    }

    public static /* synthetic */ Integer rjljd6i(long j10, long j11, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("UPDATE PushData SET expiry = ? WHERE id = ?");
        try {
            lNd998wIqeJCB.sMxPLer(1, j10);
            lNd998wIqeJCB.sMxPLer(2, j11);
            lNd998wIqeJCB.iQJlO();
            return Integer.valueOf(androidx.room.util.Bv3FS.aXYSYCVY(aAnYcst));
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Object zPJpxWz(long j10, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("Delete FROM PushData WHERE expiry <= ?");
        try {
            lNd998wIqeJCB.sMxPLer(1, j10);
            lNd998wIqeJCB.iQJlO();
            return null;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    @Override // Y5.JQAVH
    public List aXYSYCVY() {
        return (List) androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, true, false, new Function1() { // from class: Y5.Lx1jI
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VI3TfJlk.osx7Pl0E((subv8.AAnYcst) obj);
            }
        });
    }

    @Override // Y5.JQAVH
    public int eLbhX59K(final long j10, final long j11) {
        return ((Integer) androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, false, true, new Function1() { // from class: Y5.SFMiYa
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VI3TfJlk.rjljd6i(j11, j10, (subv8.AAnYcst) obj);
            }
        })).intValue();
    }

    @Override // Y5.JQAVH
    public void eszJ2B0a(final long j10) {
        androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, false, true, new Function1() { // from class: Y5.Bv3FS
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VI3TfJlk.zPJpxWz(j10, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // Y5.JQAVH
    public PushData ivfTYNl(final String str) {
        return (PushData) androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, true, false, new Function1() { // from class: Y5.U080F
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VI3TfJlk.dUI84(str, (subv8.AAnYcst) obj);
            }
        });
    }

    public final /* synthetic */ Object q1ORKN(PushData pushData, subv8.AAnYcst aAnYcst) {
        this.aXYSYCVY.insert(aAnYcst, pushData);
        return null;
    }

    @Override // Y5.JQAVH
    public void zDWsfFRp(final PushData pushData) {
        pushData.getClass();
        androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, false, true, new Function1() { // from class: Y5.VVpVRy
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.q1ORKN(pushData, (subv8.AAnYcst) obj);
            }
        });
    }
}
