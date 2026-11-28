package net.one97.paytm.passbook.caching.db.searchSuggestions;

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
            return "INSERT OR REPLACE INTO `SearchSuggestionsCache` (`searchQueryName`,`searchQueryDate`,`isFromAutoComplete`,`phoneNumber`,`searchFields`) VALUES (?,?,?,?,?)";
        }

        @Override // androidx.room.JQAVH
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void bind(subv8.LNd998w lNd998w, AAnYcst aAnYcst) {
            if (aAnYcst.ivfTYNl() == null) {
                lNd998w.eImdmIyv(1);
            } else {
                lNd998w.mdZSo(1, aAnYcst.ivfTYNl());
            }
            lNd998w.sMxPLer(2, aAnYcst.eLbhX59K());
            lNd998w.sMxPLer(3, aAnYcst.osx7Pl0E() ? 1L : 0L);
            if (aAnYcst.aXYSYCVY() == null) {
                lNd998w.eImdmIyv(4);
            } else {
                lNd998w.mdZSo(4, aAnYcst.aXYSYCVY());
            }
            if (aAnYcst.zDWsfFRp() == null) {
                lNd998w.eImdmIyv(5);
            } else {
                lNd998w.mdZSo(5, aAnYcst.zDWsfFRp());
            }
        }
    }

    public HicDZW(Qq2TyU2J qq2TyU2J) {
        this.eszJ2B0a = qq2TyU2J;
    }

    public static /* synthetic */ Object dUI84(subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("DELETE FROM SearchSuggestionsCache WHERE searchQueryDate NOT IN (SELECT searchQueryDate FROM SearchSuggestionsCache ORDER BY searchQueryDate DESC LIMIT 5)");
        try {
            lNd998wIqeJCB.iQJlO();
            return null;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Object oZ7qYn(long j10, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("DELETE FROM SearchSuggestionsCache WHERE searchQueryDate=?");
        try {
            lNd998wIqeJCB.sMxPLer(1, j10);
            lNd998wIqeJCB.iQJlO();
            return null;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Integer osx7Pl0E(subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT COUNT(*) FROM SearchSuggestionsCache");
        try {
            return Integer.valueOf(lNd998wIqeJCB.iQJlO() ? (int) lNd998wIqeJCB.getLong(0) : 0);
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static List qLLw0g() {
        return Collections.EMPTY_LIST;
    }

    public static /* synthetic */ List rjljd6i(subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM SearchSuggestionsCache ORDER BY searchQueryDate DESC LIMIT 4");
        try {
            int iZDWsfFRp = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "searchQueryName");
            int iZDWsfFRp2 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "searchQueryDate");
            int iZDWsfFRp3 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isFromAutoComplete");
            int iZDWsfFRp4 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "phoneNumber");
            int iZDWsfFRp5 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "searchFields");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                arrayList.add(new AAnYcst(lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp), lNd998wIqeJCB.getLong(iZDWsfFRp2), ((int) lNd998wIqeJCB.getLong(iZDWsfFRp3)) != 0, lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp4), lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5)));
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    @Override // net.one97.paytm.passbook.caching.db.searchSuggestions.RFQ3AA8
    public void aXYSYCVY(final long j10) {
        androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, false, true, new Function1() { // from class: net.one97.paytm.passbook.caching.db.searchSuggestions.GU39Hcg
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HicDZW.oZ7qYn(j10, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // net.one97.paytm.passbook.caching.db.searchSuggestions.RFQ3AA8
    public void eLbhX59K() {
        androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, false, true, new Function1() { // from class: net.one97.paytm.passbook.caching.db.searchSuggestions.W7Cnq5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HicDZW.dUI84((subv8.AAnYcst) obj);
            }
        });
    }

    @Override // net.one97.paytm.passbook.caching.db.searchSuggestions.RFQ3AA8
    public void eszJ2B0a(final AAnYcst aAnYcst) {
        aAnYcst.getClass();
        androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, false, true, new Function1() { // from class: net.one97.paytm.passbook.caching.db.searchSuggestions.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.q1ORKN(aAnYcst, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // net.one97.paytm.passbook.caching.db.searchSuggestions.RFQ3AA8
    public List ivfTYNl() {
        return (List) androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.searchSuggestions.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HicDZW.rjljd6i((subv8.AAnYcst) obj);
            }
        });
    }

    public final /* synthetic */ Object q1ORKN(AAnYcst aAnYcst, subv8.AAnYcst aAnYcst2) {
        this.aXYSYCVY.insert(aAnYcst2, aAnYcst);
        return null;
    }

    @Override // net.one97.paytm.passbook.caching.db.searchSuggestions.RFQ3AA8
    public int zDWsfFRp() {
        return ((Integer) androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.searchSuggestions.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HicDZW.osx7Pl0E((subv8.AAnYcst) obj);
            }
        })).intValue();
    }
}
