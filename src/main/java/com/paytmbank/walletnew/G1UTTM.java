package com.paytmbank.walletnew;

import java.util.Collections;
import java.util.List;
import kotlin.jvm.functions.Function1;
import net.one97.storefront.mapper.SFAsyncDataSourceManager;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class G1UTTM implements CpZ3BeBD {
    public final androidx.room.JQAVH aXYSYCVY = new MY3jR();
    public final androidx.room.Qq2TyU2J eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends androidx.room.JQAVH {
        public MY3jR() {
        }

        @Override // androidx.room.JQAVH
        public String createQuery() {
            return "INSERT OR REPLACE INTO `PassbookCache` (`id`,`request_type`,`request_url`,`query_params`,`header`,`body_data`,`response`,`last_request_time`,`max_age`,`hit_count`) VALUES (?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // androidx.room.JQAVH
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void bind(subv8.LNd998w lNd998w, SGWnGZ sGWnGZ) {
            if (sGWnGZ.zDWsfFRp() == null) {
                lNd998w.eImdmIyv(1);
            } else {
                lNd998w.sMxPLer(1, sGWnGZ.zDWsfFRp().intValue());
            }
            if (sGWnGZ.oZ7qYn() == null) {
                lNd998w.eImdmIyv(2);
            } else {
                lNd998w.mdZSo(2, sGWnGZ.oZ7qYn());
            }
            if (sGWnGZ.rjljd6i() == null) {
                lNd998w.eImdmIyv(3);
            } else {
                lNd998w.mdZSo(3, sGWnGZ.rjljd6i());
            }
            if (sGWnGZ.dUI84() == null) {
                lNd998w.eImdmIyv(4);
            } else {
                lNd998w.mdZSo(4, sGWnGZ.dUI84());
            }
            if (sGWnGZ.aXYSYCVY() == null) {
                lNd998w.eImdmIyv(5);
            } else {
                lNd998w.mdZSo(5, sGWnGZ.aXYSYCVY());
            }
            if (sGWnGZ.eszJ2B0a() == null) {
                lNd998w.eImdmIyv(6);
            } else {
                lNd998w.mdZSo(6, sGWnGZ.eszJ2B0a());
            }
            if (sGWnGZ.zPJpxWz() == null) {
                lNd998w.eImdmIyv(7);
            } else {
                lNd998w.mdZSo(7, sGWnGZ.zPJpxWz());
            }
            lNd998w.sMxPLer(8, sGWnGZ.ivfTYNl());
            lNd998w.sMxPLer(9, sGWnGZ.osx7Pl0E());
            lNd998w.sMxPLer(10, sGWnGZ.eLbhX59K());
        }
    }

    public G1UTTM(androidx.room.Qq2TyU2J qq2TyU2J) {
        this.eszJ2B0a = qq2TyU2J;
    }

    public static /* synthetic */ SGWnGZ dUI84(String str, String str2, String str3, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM PassbookCache WHERE request_type=? AND request_url=? AND body_data=? LIMIT 1");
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
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "id");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "request_type");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "request_url");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "query_params");
            int iZDWsfFRp5 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, SFAsyncDataSourceManager.DESTINATION_HEADER);
            int iZDWsfFRp6 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "body_data");
            int iZDWsfFRp7 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "response");
            int iZDWsfFRp8 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "last_request_time");
            int iZDWsfFRp9 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "max_age");
            int iZDWsfFRp10 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "hit_count");
            SGWnGZ sGWnGZ = null;
            if (lNd998wIqeJCB.iQJlO()) {
                sGWnGZ = new SGWnGZ(lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : Integer.valueOf((int) lNd998wIqeJCB.getLong(iZDWsfFRp)), lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2), lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp3), lNd998wIqeJCB.isNull(iZDWsfFRp4) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp4), lNd998wIqeJCB.isNull(iZDWsfFRp5) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp5), lNd998wIqeJCB.isNull(iZDWsfFRp6) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp6), lNd998wIqeJCB.isNull(iZDWsfFRp7) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp7), lNd998wIqeJCB.getLong(iZDWsfFRp8), lNd998wIqeJCB.getLong(iZDWsfFRp9), (int) lNd998wIqeJCB.getLong(iZDWsfFRp10));
            }
            lNd998wIqeJCB.close();
            return sGWnGZ;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    public static List ivfTYNl() {
        return Collections.EMPTY_LIST;
    }

    public static /* synthetic */ Object zDWsfFRp(String str, String str2, String str3, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("DELETE FROM PassbookCache WHERE request_type=? AND request_url=? AND body_data=?");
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
            lNd998wIqeJCB.iQJlO();
            lNd998wIqeJCB.close();
            return null;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    @Override // com.paytmbank.walletnew.CpZ3BeBD
    public void aXYSYCVY(final SGWnGZ sGWnGZ) {
        sGWnGZ.getClass();
        androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, false, true, new Function1() { // from class: com.paytmbank.walletnew.Xn7Cv
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.eLbhX59K(sGWnGZ, (subv8.AAnYcst) obj);
            }
        });
    }

    public final /* synthetic */ Object eLbhX59K(SGWnGZ sGWnGZ, subv8.AAnYcst aAnYcst) {
        this.aXYSYCVY.insert(aAnYcst, sGWnGZ);
        return null;
    }

    @Override // com.paytmbank.walletnew.CpZ3BeBD
    public void eszJ2B0a(final String str, final String str2, final String str3) {
        androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, false, true, new Function1() { // from class: com.paytmbank.walletnew.Sl9a6Nc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return G1UTTM.zDWsfFRp(str, str2, str3, (subv8.AAnYcst) obj);
            }
        });
    }

    @Override // com.paytmbank.walletnew.CpZ3BeBD
    public SGWnGZ osx7Pl0E(final String str, final String str2, final String str3) {
        return (SGWnGZ) androidx.room.util.AAnYcst.zDWsfFRp(this.eszJ2B0a, true, false, new Function1() { // from class: com.paytmbank.walletnew.Cg0uuc
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return G1UTTM.dUI84(str, str2, str3, (subv8.AAnYcst) obj);
            }
        });
    }
}
