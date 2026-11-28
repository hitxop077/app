package Yb;

import androidx.room.Qq2TyU2J;
import androidx.room.util.VVpVRy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class Lx1jI implements Yb.MY3jR {
    public final Qq2TyU2J eszJ2B0a;
    public final androidx.room.JQAVH aXYSYCVY = new MY3jR();
    public final androidx.room.GU39Hcg eLbhX59K = new AAnYcst();
    public final androidx.room.GU39Hcg zDWsfFRp = new RFQ3AA8();

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends androidx.room.GU39Hcg {
        public AAnYcst() {
        }

        @Override // androidx.room.GU39Hcg
        public String createQuery() {
            return "DELETE FROM `ItemTable` WHERE `id` = ?";
        }

        @Override // androidx.room.GU39Hcg
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void bind(subv8.LNd998w lNd998w, ItemTable itemTable) {
            if (itemTable.getId() == null) {
                lNd998w.eImdmIyv(1);
            } else {
                lNd998w.sMxPLer(1, itemTable.getId().intValue());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends androidx.room.JQAVH {
        public MY3jR() {
        }

        @Override // androidx.room.JQAVH
        public String createQuery() {
            return "INSERT OR REPLACE INTO `ItemTable` (`id`,`keyValue`,`value`) VALUES (?,?,?)";
        }

        @Override // androidx.room.JQAVH
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void bind(subv8.LNd998w lNd998w, ItemTable itemTable) {
            if (itemTable.getId() == null) {
                lNd998w.eImdmIyv(1);
            } else {
                lNd998w.sMxPLer(1, itemTable.getId().intValue());
            }
            if (itemTable.getKeyValue() == null) {
                lNd998w.eImdmIyv(2);
            } else {
                lNd998w.mdZSo(2, itemTable.getKeyValue());
            }
            if (itemTable.getValue() == null) {
                lNd998w.eImdmIyv(3);
            } else {
                lNd998w.mdZSo(3, itemTable.getValue());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends androidx.room.GU39Hcg {
        public RFQ3AA8() {
        }

        @Override // androidx.room.GU39Hcg
        public String createQuery() {
            return "UPDATE OR ABORT `ItemTable` SET `id` = ?,`keyValue` = ?,`value` = ? WHERE `id` = ?";
        }

        @Override // androidx.room.GU39Hcg
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void bind(subv8.LNd998w lNd998w, ItemTable itemTable) {
            if (itemTable.getId() == null) {
                lNd998w.eImdmIyv(1);
            } else {
                lNd998w.sMxPLer(1, itemTable.getId().intValue());
            }
            if (itemTable.getKeyValue() == null) {
                lNd998w.eImdmIyv(2);
            } else {
                lNd998w.mdZSo(2, itemTable.getKeyValue());
            }
            if (itemTable.getValue() == null) {
                lNd998w.eImdmIyv(3);
            } else {
                lNd998w.mdZSo(3, itemTable.getValue());
            }
            if (itemTable.getId() == null) {
                lNd998w.eImdmIyv(4);
            } else {
                lNd998w.sMxPLer(4, itemTable.getId().intValue());
            }
        }
    }

    public Lx1jI(Qq2TyU2J qq2TyU2J) {
        this.eszJ2B0a = qq2TyU2J;
    }

    public static List jAM6dcNA() {
        return Collections.EMPTY_LIST;
    }

    public static /* synthetic */ Integer mTWLV(subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT count(*) FROM ItemTable");
        try {
            return Integer.valueOf(lNd998wIqeJCB.iQJlO() ? (int) lNd998wIqeJCB.getLong(0) : 0);
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ List rjljd6i(String str, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM ItemTable WHERE keyValue == ?");
        try {
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.mdZSo(1, str);
            }
            int iZDWsfFRp = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "id");
            int iZDWsfFRp2 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "keyValue");
            int iZDWsfFRp3 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "value");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT = null;
                Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp));
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                if (!lNd998wIqeJCB.isNull(iZDWsfFRp3)) {
                    strXtQACAHT = lNd998wIqeJCB.xtQACAHT(iZDWsfFRp3);
                }
                arrayList.add(new ItemTable(numValueOf, strXtQACAHT2, strXtQACAHT));
            }
            lNd998wIqeJCB.close();
            return arrayList;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    public static /* synthetic */ List uYRSwDm(subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM ItemTable");
        try {
            int iZDWsfFRp = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "id");
            int iZDWsfFRp2 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "keyValue");
            int iZDWsfFRp3 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "value");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT = null;
                Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp));
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                if (!lNd998wIqeJCB.isNull(iZDWsfFRp3)) {
                    strXtQACAHT = lNd998wIqeJCB.xtQACAHT(iZDWsfFRp3);
                }
                arrayList.add(new ItemTable(numValueOf, strXtQACAHT2, strXtQACAHT));
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Object zPJpxWz(subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("DELETE FROM ItemTable");
        try {
            lNd998wIqeJCB.iQJlO();
            return null;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    @Override // Yb.MY3jR
    public void aXYSYCVY(final ItemTable... itemTableArr) {
        androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, false, true, new Function1() { // from class: Yb.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.rtsRj(itemTableArr, (subv8.AAnYcst) obj);
            }
        });
    }

    public final /* synthetic */ Unit bsO5Vo(ItemTable[] itemTableArr, subv8.AAnYcst aAnYcst) {
        Yb.MY3jR.C0243MY3jR.aXYSYCVY(this, itemTableArr);
        return Unit.INSTANCE;
    }

    @Override // Yb.MY3jR
    public void dUI84(final ItemTable itemTable) {
        itemTable.getClass();
        androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, false, true, new Function1() { // from class: Yb.W7Cnq5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.sMxPLer(itemTable, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // Yb.MY3jR
    public void eLbhX59K(final ItemTable... itemTableArr) {
        androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, false, true, new Function1() { // from class: Yb.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.bsO5Vo(itemTableArr, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // Yb.MY3jR
    public int eszJ2B0a() {
        return ((Integer) androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, true, false, new Function1() { // from class: Yb.HicDZW
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Lx1jI.mTWLV((subv8.AAnYcst) obj);
            }
        })).intValue();
    }

    @Override // Yb.MY3jR
    public List getData() {
        return (List) androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, true, false, new Function1() { // from class: Yb.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Lx1jI.uYRSwDm((subv8.AAnYcst) obj);
            }
        });
    }

    @Override // Yb.MY3jR
    public List ivfTYNl(final String str) {
        return (List) androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, true, false, new Function1() { // from class: Yb.GU39Hcg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Lx1jI.rjljd6i(str, (subv8.AAnYcst) obj);
            }
        });
    }

    public final /* synthetic */ Object n84TFkA9(ItemTable itemTable, subv8.AAnYcst aAnYcst) {
        this.aXYSYCVY.insert(aAnYcst, itemTable);
        return null;
    }

    @Override // Yb.MY3jR
    public void oZ7qYn(final ItemTable itemTable) {
        itemTable.getClass();
        androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, false, true, new Function1() { // from class: Yb.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.n84TFkA9(itemTable, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // Yb.MY3jR
    public void osx7Pl0E() {
        androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, false, true, new Function1() { // from class: Yb.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Lx1jI.zPJpxWz((subv8.AAnYcst) obj);
            }
        });
    }

    public final /* synthetic */ Object oyaOvpOs(ItemTable[] itemTableArr, subv8.AAnYcst aAnYcst) {
        this.aXYSYCVY.insert(aAnYcst, (Object[]) itemTableArr);
        return null;
    }

    public final /* synthetic */ Unit rtsRj(ItemTable[] itemTableArr, subv8.AAnYcst aAnYcst) {
        Yb.MY3jR.C0243MY3jR.eszJ2B0a(this, itemTableArr);
        return Unit.INSTANCE;
    }

    public final /* synthetic */ Object sMxPLer(ItemTable itemTable, subv8.AAnYcst aAnYcst) {
        this.zDWsfFRp.handle(aAnYcst, itemTable);
        return null;
    }

    @Override // Yb.MY3jR
    public void zDWsfFRp(final ItemTable... itemTableArr) {
        itemTableArr.getClass();
        androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, false, true, new Function1() { // from class: Yb.JQAVH
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.oyaOvpOs(itemTableArr, (subv8.AAnYcst) obj);
            }
        });
    }
}
