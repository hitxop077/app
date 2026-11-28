package Se;

import androidx.room.JQAVH;
import androidx.room.Qq2TyU2J;
import androidx.room.util.Bv3FS;
import androidx.room.util.VVpVRy;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class GU39Hcg implements Se.MY3jR {
    public final JQAVH aXYSYCVY = new MY3jR();
    public final Qq2TyU2J eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends JQAVH {
        public MY3jR() {
        }

        @Override // androidx.room.JQAVH
        public String createQuery() {
            return "INSERT OR REPLACE INTO `cache_table` (`vpa`,`name`,`verified_name`,`mid`,`mcc`,`last_updated`,`is_verified_merchant`) VALUES (?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.JQAVH
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void bind(subv8.LNd998w lNd998w, Te.MY3jR mY3jR) {
            if (mY3jR.osx7Pl0E() == null) {
                lNd998w.eImdmIyv(1);
            } else {
                lNd998w.mdZSo(1, mY3jR.osx7Pl0E());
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
            if (mY3jR.eLbhX59K() == null) {
                lNd998w.eImdmIyv(4);
            } else {
                lNd998w.mdZSo(4, mY3jR.eLbhX59K());
            }
            if (mY3jR.aXYSYCVY() == null) {
                lNd998w.eImdmIyv(5);
            } else {
                lNd998w.mdZSo(5, mY3jR.aXYSYCVY());
            }
            if (mY3jR.eszJ2B0a() == null) {
                lNd998w.eImdmIyv(6);
            } else {
                lNd998w.mdZSo(6, mY3jR.eszJ2B0a());
            }
            Integer numValueOf = mY3jR.dUI84() == null ? null : Integer.valueOf(mY3jR.dUI84().booleanValue() ? 1 : 0);
            if (numValueOf == null) {
                lNd998w.eImdmIyv(7);
            } else {
                lNd998w.sMxPLer(7, numValueOf.intValue());
            }
        }
    }

    public GU39Hcg(Qq2TyU2J qq2TyU2J) {
        this.eszJ2B0a = qq2TyU2J;
    }

    public static /* synthetic */ Te.MY3jR dUI84(String str, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("Select * from cache_table where LOWER(vpa) = LOWER(?)  order by last_updated DESC LIMIT 1");
        boolean z10 = true;
        try {
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.mdZSo(1, str);
            }
            int iZDWsfFRp = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "vpa");
            int iZDWsfFRp2 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "name");
            int iZDWsfFRp3 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "verified_name");
            int iZDWsfFRp4 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mid");
            int iZDWsfFRp5 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mcc");
            int iZDWsfFRp6 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "last_updated");
            int iZDWsfFRp7 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "is_verified_merchant");
            Te.MY3jR mY3jR = null;
            Boolean boolValueOf = null;
            if (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp);
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                String strXtQACAHT3 = lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp3);
                String strXtQACAHT4 = lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp4);
                String strXtQACAHT5 = lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5);
                String strXtQACAHT6 = lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6);
                Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp7));
                if (numValueOf != null) {
                    if (numValueOf.intValue() == 0) {
                        z10 = false;
                    }
                    boolValueOf = Boolean.valueOf(z10);
                }
                mY3jR = new Te.MY3jR(strXtQACAHT, strXtQACAHT2, strXtQACAHT3, strXtQACAHT4, strXtQACAHT5, strXtQACAHT6, boolValueOf);
            }
            lNd998wIqeJCB.close();
            return mY3jR;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    public static /* synthetic */ Te.MY3jR oZ7qYn(String str, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("Select * from cache_table where mid =? order by last_updated DESC LIMIT 1");
        boolean z10 = true;
        try {
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.mdZSo(1, str);
            }
            int iZDWsfFRp = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "vpa");
            int iZDWsfFRp2 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "name");
            int iZDWsfFRp3 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "verified_name");
            int iZDWsfFRp4 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mid");
            int iZDWsfFRp5 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "mcc");
            int iZDWsfFRp6 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "last_updated");
            int iZDWsfFRp7 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "is_verified_merchant");
            Te.MY3jR mY3jR = null;
            Boolean boolValueOf = null;
            if (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp);
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                String strXtQACAHT3 = lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp3);
                String strXtQACAHT4 = lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp4);
                String strXtQACAHT5 = lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5);
                String strXtQACAHT6 = lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6);
                Integer numValueOf = lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp7));
                if (numValueOf != null) {
                    if (numValueOf.intValue() == 0) {
                        z10 = false;
                    }
                    boolValueOf = Boolean.valueOf(z10);
                }
                mY3jR = new Te.MY3jR(strXtQACAHT, strXtQACAHT2, strXtQACAHT3, strXtQACAHT4, strXtQACAHT5, strXtQACAHT6, boolValueOf);
            }
            lNd998wIqeJCB.close();
            return mY3jR;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    public static /* synthetic */ Integer q1ORKN(subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT count(*) FROM cache_table");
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

    public static /* synthetic */ Integer rjljd6i(int i10, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("Delete  FROM cache_table  where  last_updated IN (SELECT last_updated FROM cache_table order by last_updated ASC LIMIT ?)");
        try {
            lNd998wIqeJCB.sMxPLer(1, i10);
            lNd998wIqeJCB.iQJlO();
            return Integer.valueOf(Bv3FS.aXYSYCVY(aAnYcst));
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static List uTIfLNK0() {
        return Collections.EMPTY_LIST;
    }

    public static /* synthetic */ Unit zPJpxWz(String str, String str2, String str3, String str4, boolean z10, String str5, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("Insert OR REPLACE INTO cache_table ('vpa', 'mcc',   'name',  'verified_name','is_verified_merchant', 'last_updated'  ) values (?,?,?,?,?,?)");
        try {
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.mdZSo(1, str);
            }
            if (str2 == null) {
                lNd998wIqeJCB.eImdmIyv(2);
            } else {
                lNd998wIqeJCB.mdZSo(2, str2);
            }
            if (str3 == null) {
                lNd998wIqeJCB.eImdmIyv(3);
            } else {
                lNd998wIqeJCB.mdZSo(3, str3);
            }
            if (str4 == null) {
                lNd998wIqeJCB.eImdmIyv(4);
            } else {
                lNd998wIqeJCB.mdZSo(4, str4);
            }
            lNd998wIqeJCB.sMxPLer(5, z10 ? 1L : 0L);
            if (str5 == null) {
                lNd998wIqeJCB.eImdmIyv(6);
            } else {
                lNd998wIqeJCB.mdZSo(6, str5);
            }
            lNd998wIqeJCB.iQJlO();
            Unit unit = Unit.INSTANCE;
            lNd998wIqeJCB.close();
            return unit;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    @Override // Se.MY3jR
    public Object aXYSYCVY(final String str, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: Se.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GU39Hcg.oZ7qYn(str, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // Se.MY3jR
    public Object eLbhX59K(final int i10, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: Se.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GU39Hcg.rjljd6i(i10, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // Se.MY3jR
    public Object eszJ2B0a(final String str, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: Se.W7Cnq5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GU39Hcg.dUI84(str, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // Se.MY3jR
    public Object ivfTYNl(final String str, final String str2, final String str3, final String str4, final boolean z10, final String str5, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: Se.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GU39Hcg.zPJpxWz(str, str2, str3, str4, z10, str5, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // Se.MY3jR
    public Object osx7Pl0E(Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: Se.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GU39Hcg.q1ORKN((subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    public final /* synthetic */ Unit uYRSwDm(Te.MY3jR mY3jR, subv8.AAnYcst aAnYcst) {
        this.aXYSYCVY.insert(aAnYcst, mY3jR);
        return Unit.INSTANCE;
    }

    @Override // Se.MY3jR
    public Object zDWsfFRp(final Te.MY3jR mY3jR, Continuation continuation) {
        mY3jR.getClass();
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: Se.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.uYRSwDm(mY3jR, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }
}
