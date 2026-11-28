package net.one97.paytm.passbook.caching.db.upiSearchSuggestions;

import androidx.room.JQAVH;
import androidx.room.Qq2TyU2J;
import androidx.room.util.VVpVRy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class HicDZW implements RFQ3AA8 {
    public final JQAVH aXYSYCVY = new MY3jR();
    public final Qq2TyU2J eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public class MY3jR extends JQAVH {
        public MY3jR() {
        }

        @Override // androidx.room.JQAVH
        public String createQuery() {
            return "INSERT OR REPLACE INTO `UPISearchSuggestionsCache` (`searchQueryName`,`searchQueryDate`,`isFromAutoComplete`,`phoneNumber`,`upiIdentifier`,`searchFields`) VALUES (?,?,?,?,?,?)";
        }

        @Override // androidx.room.JQAVH
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void bind(subv8.LNd998w lNd998w, net.one97.paytm.passbook.caching.db.upiSearchSuggestions.MY3jR mY3jR) {
            if (mY3jR.ivfTYNl() == null) {
                lNd998w.eImdmIyv(1);
            } else {
                lNd998w.mdZSo(1, mY3jR.ivfTYNl());
            }
            lNd998w.sMxPLer(2, mY3jR.eLbhX59K());
            lNd998w.sMxPLer(3, mY3jR.dUI84() ? 1L : 0L);
            if (mY3jR.aXYSYCVY() == null) {
                lNd998w.eImdmIyv(4);
            } else {
                lNd998w.mdZSo(4, mY3jR.aXYSYCVY());
            }
            if (mY3jR.osx7Pl0E() == null) {
                lNd998w.eImdmIyv(5);
            } else {
                lNd998w.mdZSo(5, mY3jR.osx7Pl0E());
            }
            if (mY3jR.zDWsfFRp() == null) {
                lNd998w.eImdmIyv(6);
            } else {
                lNd998w.mdZSo(6, mY3jR.zDWsfFRp());
            }
        }
    }

    public HicDZW(Qq2TyU2J qq2TyU2J) {
        this.eszJ2B0a = qq2TyU2J;
    }

    public static /* synthetic */ Integer dUI84(String str, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT COUNT(*) FROM UPISearchSuggestionsCache where upiIdentifier=?");
        try {
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.mdZSo(1, str);
            }
            Integer numValueOf = Integer.valueOf(lNd998wIqeJCB.iQJlO() ? (int) lNd998wIqeJCB.getLong(0) : 0);
            lNd998wIqeJCB.close();
            return numValueOf;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    public static /* synthetic */ Object oZ7qYn(long j10, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("DELETE FROM UPISearchSuggestionsCache WHERE searchQueryDate=?");
        try {
            lNd998wIqeJCB.sMxPLer(1, j10);
            lNd998wIqeJCB.iQJlO();
            return null;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Object osx7Pl0E(String str, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("DELETE FROM UPISearchSuggestionsCache WHERE searchQueryDate NOT IN (SELECT searchQueryDate FROM UPISearchSuggestionsCache where upiIdentifier=? ORDER BY searchQueryDate DESC LIMIT 5)");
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

    public static List qLLw0g() {
        return Collections.EMPTY_LIST;
    }

    public static /* synthetic */ List rjljd6i(String str, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM UPISearchSuggestionsCache where upiIdentifier=? ORDER BY searchQueryDate  DESC LIMIT 4");
        try {
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.mdZSo(1, str);
            }
            int iZDWsfFRp = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "searchQueryName");
            int iZDWsfFRp2 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "searchQueryDate");
            int iZDWsfFRp3 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isFromAutoComplete");
            int iZDWsfFRp4 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "phoneNumber");
            int iZDWsfFRp5 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "upiIdentifier");
            int iZDWsfFRp6 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "searchFields");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                int i10 = iZDWsfFRp2;
                arrayList.add(new net.one97.paytm.passbook.caching.db.upiSearchSuggestions.MY3jR(lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp), lNd998wIqeJCB.getLong(iZDWsfFRp2), ((int) lNd998wIqeJCB.getLong(iZDWsfFRp3)) != 0, lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp4), lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5), lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6)));
                iZDWsfFRp2 = i10;
            }
            lNd998wIqeJCB.close();
            return arrayList;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    @Override // net.one97.paytm.passbook.caching.db.upiSearchSuggestions.RFQ3AA8
    public void aXYSYCVY(final long j10) {
        androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, false, true, new Function1() { // from class: net.one97.paytm.passbook.caching.db.upiSearchSuggestions.GU39Hcg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HicDZW.oZ7qYn(j10, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // net.one97.paytm.passbook.caching.db.upiSearchSuggestions.RFQ3AA8
    public int eLbhX59K(final String str) {
        return ((Integer) androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.upiSearchSuggestions.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HicDZW.dUI84(str, (subv8.AAnYcst) obj);
            }
        })).intValue();
    }

    @Override // net.one97.paytm.passbook.caching.db.upiSearchSuggestions.RFQ3AA8
    public List eszJ2B0a(final String str) {
        return (List) androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.upiSearchSuggestions.W7Cnq5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HicDZW.rjljd6i(str, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // net.one97.paytm.passbook.caching.db.upiSearchSuggestions.RFQ3AA8
    public void ivfTYNl(final net.one97.paytm.passbook.caching.db.upiSearchSuggestions.MY3jR mY3jR) {
        mY3jR.getClass();
        androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, false, true, new Function1() { // from class: net.one97.paytm.passbook.caching.db.upiSearchSuggestions.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.q1ORKN(mY3jR, (subv8.AAnYcst) obj);
            }
        });
    }

    public final /* synthetic */ Object q1ORKN(net.one97.paytm.passbook.caching.db.upiSearchSuggestions.MY3jR mY3jR, subv8.AAnYcst aAnYcst) {
        this.aXYSYCVY.insert(aAnYcst, mY3jR);
        return null;
    }

    @Override // net.one97.paytm.passbook.caching.db.upiSearchSuggestions.RFQ3AA8
    public void zDWsfFRp(final String str) {
        androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, false, true, new Function1() { // from class: net.one97.paytm.passbook.caching.db.upiSearchSuggestions.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HicDZW.osx7Pl0E(str, (subv8.AAnYcst) obj);
            }
        });
    }
}
