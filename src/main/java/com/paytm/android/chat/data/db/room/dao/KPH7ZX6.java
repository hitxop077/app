package com.paytm.android.chat.data.db.room.dao;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class KPH7ZX6 implements SiyNFU {
    public final androidx.room.JQAVH aXYSYCVY = new MY3jR();
    public final androidx.room.Qq2TyU2J eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends androidx.room.JQAVH {
        public MY3jR() {
        }

        @Override // androidx.room.JQAVH
        public String createQuery() {
            return "INSERT OR REPLACE INTO `SendbirdNotification` (`id`,`channel_url`,`payload`,`timestamp`) VALUES (?,?,?,?)";
        }

        @Override // androidx.room.JQAVH
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void bind(subv8.LNd998w lNd998w, p552s2.N1vNRFSd n1vNRFSd) {
            if (n1vNRFSd.aXYSYCVY() == null) {
                lNd998w.eImdmIyv(1);
            } else {
                lNd998w.mdZSo(1, n1vNRFSd.aXYSYCVY());
            }
            if (n1vNRFSd.eszJ2B0a() == null) {
                lNd998w.eImdmIyv(2);
            } else {
                lNd998w.mdZSo(2, n1vNRFSd.eszJ2B0a());
            }
            if (n1vNRFSd.eLbhX59K() == null) {
                lNd998w.eImdmIyv(3);
            } else {
                lNd998w.mdZSo(3, n1vNRFSd.eLbhX59K());
            }
            if (n1vNRFSd.zDWsfFRp() == null) {
                lNd998w.eImdmIyv(4);
            } else {
                lNd998w.sMxPLer(4, n1vNRFSd.zDWsfFRp().longValue());
            }
        }
    }

    public KPH7ZX6(androidx.room.Qq2TyU2J qq2TyU2J) {
        this.eszJ2B0a = qq2TyU2J;
    }

    public static List dUI84() {
        return Collections.EMPTY_LIST;
    }

    public static /* synthetic */ List ivfTYNl(subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM SendbirdNotification");
        try {
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "id");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "channel_url");
            int iZDWsfFRp3 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "payload");
            int iZDWsfFRp4 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "timestamp");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                p552s2.N1vNRFSd n1vNRFSd = new p552s2.N1vNRFSd();
                Long lValueOf = null;
                n1vNRFSd.osx7Pl0E(lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp));
                n1vNRFSd.ivfTYNl(lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2));
                n1vNRFSd.dUI84(lNd998wIqeJCB.isNull(iZDWsfFRp3) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp3));
                if (!lNd998wIqeJCB.isNull(iZDWsfFRp4)) {
                    lValueOf = Long.valueOf(lNd998wIqeJCB.getLong(iZDWsfFRp4));
                }
                n1vNRFSd.oZ7qYn(lValueOf);
                arrayList.add(n1vNRFSd);
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Unit osx7Pl0E(KPH7ZX6 kph7zx6, p552s2.N1vNRFSd n1vNRFSd, subv8.AAnYcst aAnYcst) {
        kph7zx6.aXYSYCVY.insert(aAnYcst, n1vNRFSd);
        return Unit.INSTANCE;
    }

    public static /* synthetic */ Unit zDWsfFRp(subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("DELETE FROM SendbirdNotification");
        try {
            lNd998wIqeJCB.iQJlO();
            return Unit.INSTANCE;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    @Override // com.paytm.android.chat.data.db.room.dao.SiyNFU
    public Object aXYSYCVY(final p552s2.N1vNRFSd n1vNRFSd, Continuation continuation) {
        n1vNRFSd.getClass();
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: com.paytm.android.chat.data.db.room.dao.PxxW8Q1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return KPH7ZX6.osx7Pl0E(this.njNibPNp, n1vNRFSd, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // com.paytm.android.chat.data.db.room.dao.SiyNFU
    public Object eLbhX59K(Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: com.paytm.android.chat.data.db.room.dao.LV4CzgpJ
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return KPH7ZX6.zDWsfFRp((subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // com.paytm.android.chat.data.db.room.dao.SiyNFU
    public Object eszJ2B0a(Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: com.paytm.android.chat.data.db.room.dao.GAJbYy
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return KPH7ZX6.ivfTYNl((subv8.AAnYcst) obj);
            }
        }, continuation);
    }
}
