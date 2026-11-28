package Xm;

import androidx.lifecycle.ZKBAd;
import androidx.room.JQAVH;
import androidx.room.Qq2TyU2J;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;
import net.one97.paytm.searchv2.model.Converters;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class GU39Hcg implements AAnYcst {
    public final JQAVH aXYSYCVY = new MY3jR();
    public final Qq2TyU2J eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends JQAVH {
        public MY3jR() {
        }

        @Override // androidx.room.JQAVH
        public String createQuery() {
            return "INSERT OR REPLACE INTO `recent_Search_Tbl` (`id`,`url`,`vertical_id`,`item`,`timestamp`) VALUES (?,?,?,?,?)";
        }

        @Override // androidx.room.JQAVH
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void bind(subv8.LNd998w lNd998w, Xm.MY3jR mY3jR) {
            if (mY3jR.eszJ2B0a() == null) {
                lNd998w.eImdmIyv(1);
            } else {
                lNd998w.mdZSo(1, mY3jR.eszJ2B0a());
            }
            if (mY3jR.zDWsfFRp() == null) {
                lNd998w.eImdmIyv(2);
            } else {
                lNd998w.mdZSo(2, mY3jR.zDWsfFRp());
            }
            if (mY3jR.ivfTYNl() == null) {
                lNd998w.eImdmIyv(3);
            } else {
                lNd998w.mdZSo(3, mY3jR.ivfTYNl());
            }
            String strEszJ2B0a = Converters.eszJ2B0a(mY3jR.aXYSYCVY());
            if (strEszJ2B0a == null) {
                lNd998w.eImdmIyv(4);
            } else {
                lNd998w.mdZSo(4, strEszJ2B0a);
            }
            lNd998w.sMxPLer(5, mY3jR.eLbhX59K());
        }
    }

    public GU39Hcg(Qq2TyU2J qq2TyU2J) {
        this.eszJ2B0a = qq2TyU2J;
    }

    public static /* synthetic */ Object dUI84(subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("DELETE FROM recent_Search_Tbl");
        try {
            lNd998wIqeJCB.iQJlO();
            return null;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ List ivfTYNl(String str, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT item FROM recent_Search_Tbl WHERE vertical_id==? ORDER BY timestamp DESC LIMIT 5  ");
        try {
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.mdZSo(1, str);
            }
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                arrayList.add(Converters.aXYSYCVY(lNd998wIqeJCB.isNull(0) ? null : lNd998wIqeJCB.xtQACAHT(0)));
            }
            lNd998wIqeJCB.close();
            return arrayList;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    public static /* synthetic */ List oZ7qYn(String str, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT item FROM recent_Search_Tbl WHERE vertical_id==? ORDER BY timestamp DESC LIMIT 5  ");
        try {
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.mdZSo(1, str);
            }
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                arrayList.add(Converters.aXYSYCVY(lNd998wIqeJCB.isNull(0) ? null : lNd998wIqeJCB.xtQACAHT(0)));
            }
            lNd998wIqeJCB.close();
            return arrayList;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    public static /* synthetic */ Object osx7Pl0E(String str, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("DELETE FROM recent_Search_Tbl WHERE vertical_id = ?");
        try {
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.mdZSo(1, str);
            }
            lNd998wIqeJCB.iQJlO();
            lNd998wIqeJCB.close();
            return null;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    public static List zPJpxWz() {
        return Collections.EMPTY_LIST;
    }

    @Override // Xm.AAnYcst
    public List aXYSYCVY(final String str) {
        return (List) androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, true, false, new Function1() { // from class: Xm.W7Cnq5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GU39Hcg.ivfTYNl(str, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // Xm.AAnYcst
    public void deleteAllItem() {
        androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, false, true, new Function1() { // from class: Xm.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GU39Hcg.dUI84((subv8.AAnYcst) obj);
            }
        });
    }

    @Override // Xm.AAnYcst
    public void eLbhX59K(final String str) {
        androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, false, true, new Function1() { // from class: Xm.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GU39Hcg.osx7Pl0E(str, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // Xm.AAnYcst
    public ZKBAd eszJ2B0a(final String str) {
        return this.eszJ2B0a.getInvalidationTracker().uYRSwDm(new String[]{"recent_Search_Tbl"}, false, new Function1() { // from class: Xm.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GU39Hcg.oZ7qYn(str, (subv8.AAnYcst) obj);
            }
        });
    }

    public final /* synthetic */ Object qLLw0g(Xm.MY3jR mY3jR, subv8.AAnYcst aAnYcst) {
        this.aXYSYCVY.insert(aAnYcst, mY3jR);
        return null;
    }

    @Override // Xm.AAnYcst
    public void zDWsfFRp(final Xm.MY3jR mY3jR) {
        mY3jR.getClass();
        androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, false, true, new Function1() { // from class: Xm.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.qLLw0g(mY3jR, (subv8.AAnYcst) obj);
            }
        });
    }
}
