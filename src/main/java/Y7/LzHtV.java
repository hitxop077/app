package Y7;

import com.paytmbank.commontools.bankcachemanager.data.local.db.BankCacheManagerDatabase_Impl;
import com.paytmbank.commontools.bankcachemanager.data.model.entities.BankCacheDetailsEntity;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class LzHtV implements CPitRVD {
    public final BcXKTU aXYSYCVY = new BcXKTU();
    public final AjKBk eLbhX59K = new AjKBk();
    public final BankCacheManagerDatabase_Impl eszJ2B0a;

    public LzHtV(BankCacheManagerDatabase_Impl bankCacheManagerDatabase_Impl) {
        this.eszJ2B0a = bankCacheManagerDatabase_Impl;
    }

    public static /* synthetic */ Unit oZ7qYn(String str, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("DELETE FROM bankcachedetailsentity WHERE uniqueCacheKey=? OR url=?");
        try {
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.mdZSo(1, str);
            }
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(2);
            } else {
                lNd998wIqeJCB.mdZSo(2, str);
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

    public static /* synthetic */ Unit q1ORKN(String str, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("DELETE FROM bankcachedetailsentity WHERE vertical=?");
        try {
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.mdZSo(1, str);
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

    public static /* synthetic */ BankCacheDetailsEntity uTIfLNK0(String str, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM bankcachedetailsentity WHERE uniqueCacheKey=?");
        try {
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.mdZSo(1, str);
            }
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "uniqueCacheKey");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "url");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "response");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "cacheExpiry");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "lastUpdatedAt");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "vertical");
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "userMobile");
            BankCacheDetailsEntity bankCacheDetailsEntity = null;
            if (lNd998wIqeJCB.iQJlO()) {
                bankCacheDetailsEntity = new BankCacheDetailsEntity(lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp), lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2), lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp3), lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp4)), lNd998wIqeJCB.getLong(iZDWsfFRp5), lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6), lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7));
            }
            lNd998wIqeJCB.close();
            return bankCacheDetailsEntity;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    public static /* synthetic */ BankCacheDetailsEntity uYRSwDm(String str, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM bankcachedetailsentity WHERE url=?");
        try {
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.mdZSo(1, str);
            }
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "uniqueCacheKey");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "url");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "response");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "cacheExpiry");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "lastUpdatedAt");
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "vertical");
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "userMobile");
            BankCacheDetailsEntity bankCacheDetailsEntity = null;
            if (lNd998wIqeJCB.iQJlO()) {
                bankCacheDetailsEntity = new BankCacheDetailsEntity(lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp), lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2), lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp3), lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp4)), lNd998wIqeJCB.getLong(iZDWsfFRp5), lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6), lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7));
            }
            lNd998wIqeJCB.close();
            return bankCacheDetailsEntity;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    public static /* synthetic */ Unit zPJpxWz(subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("DELETE FROM bankcachedetailsentity");
        try {
            lNd998wIqeJCB.iQJlO();
            return Unit.INSTANCE;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public final Object aXYSYCVY(final BankCacheDetailsEntity bankCacheDetailsEntity, XbU7b xbU7b) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: Y7.ZIAa4n
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.dUI84(bankCacheDetailsEntity, (subv8.AAnYcst) obj);
            }
        }, xbU7b);
    }

    public final /* synthetic */ Unit dUI84(BankCacheDetailsEntity bankCacheDetailsEntity, subv8.AAnYcst aAnYcst) {
        this.eLbhX59K.handle(aAnYcst, bankCacheDetailsEntity);
        return Unit.INSTANCE;
    }

    public final Object eLbhX59K(final String str, MY3jR mY3jR) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: Y7.HUwff
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LzHtV.oZ7qYn(str, (subv8.AAnYcst) obj);
            }
        }, mY3jR);
    }

    public final Object eszJ2B0a(AAnYcst aAnYcst) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: Y7.Wg91SLQ
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LzHtV.zPJpxWz((subv8.AAnYcst) obj);
            }
        }, aAnYcst);
    }

    public final Object ivfTYNl(final String str, LNd998w lNd998w) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: Y7.FjjWA4N
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LzHtV.uTIfLNK0(str, (subv8.AAnYcst) obj);
            }
        }, lNd998w);
    }

    public final Object osx7Pl0E(final List list, N1vNRFSd n1vNRFSd) {
        list.getClass();
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: Y7.MCUSO
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.rjljd6i(list, (subv8.AAnYcst) obj);
            }
        }, n1vNRFSd);
    }

    public final Object qLLw0g(final String str, LNd998w lNd998w) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: Y7.Ctz0A
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LzHtV.uYRSwDm(str, (subv8.AAnYcst) obj);
            }
        }, lNd998w);
    }

    public final /* synthetic */ Unit rjljd6i(List list, subv8.AAnYcst aAnYcst) {
        this.aXYSYCVY.insert(aAnYcst, (Iterable<Object>) list);
        return Unit.INSTANCE;
    }

    public final Object zDWsfFRp(final String str, RFQ3AA8 rfq3aa8) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: Y7.OhhnIqrf
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LzHtV.q1ORKN(str, (subv8.AAnYcst) obj);
            }
        }, rfq3aa8);
    }
}
