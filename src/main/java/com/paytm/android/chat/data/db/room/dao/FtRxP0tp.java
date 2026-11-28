package com.paytm.android.chat.data.db.room.dao;

import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class FtRxP0tp implements IJQvNt {
    public final androidx.room.JQAVH aXYSYCVY = new MY3jR();
    public final androidx.room.Qq2TyU2J eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends androidx.room.JQAVH {
        public MY3jR() {
        }

        @Override // androidx.room.JQAVH
        public String createQuery() {
            return "INSERT OR REPLACE INTO `ChatMentionUserEntity` (`sbId`,`sbName`) VALUES (?,?)";
        }

        @Override // androidx.room.JQAVH
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void bind(subv8.LNd998w lNd998w, p552s2.RFQ3AA8 rfq3aa8) {
            if (rfq3aa8.eszJ2B0a() == null) {
                lNd998w.eImdmIyv(1);
            } else {
                lNd998w.mdZSo(1, rfq3aa8.eszJ2B0a());
            }
            if (rfq3aa8.aXYSYCVY() == null) {
                lNd998w.eImdmIyv(2);
            } else {
                lNd998w.mdZSo(2, rfq3aa8.aXYSYCVY());
            }
        }
    }

    public FtRxP0tp(androidx.room.Qq2TyU2J qq2TyU2J) {
        this.eszJ2B0a = qq2TyU2J;
    }

    public static /* synthetic */ p552s2.RFQ3AA8 aXYSYCVY(String str, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM ChatMentionUserEntity WHERE sbId = ?");
        try {
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.mdZSo(1, str);
            }
            int iZDWsfFRp = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sbId");
            int iZDWsfFRp2 = androidx.room.util.VVpVRy.zDWsfFRp(lNd998wIqeJCB, "sbName");
            p552s2.RFQ3AA8 rfq3aa8 = null;
            String strXtQACAHT = null;
            if (lNd998wIqeJCB.iQJlO()) {
                String strXtQACAHT2 = lNd998wIqeJCB.isNull(iZDWsfFRp) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp);
                if (!lNd998wIqeJCB.isNull(iZDWsfFRp2)) {
                    strXtQACAHT = lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2);
                }
                rfq3aa8 = new p552s2.RFQ3AA8(strXtQACAHT2, strXtQACAHT);
            }
            lNd998wIqeJCB.close();
            return rfq3aa8;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    public static List ivfTYNl() {
        return Collections.EMPTY_LIST;
    }

    public static /* synthetic */ Unit zDWsfFRp(subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("DELETE FROM ChatMentionUserEntity");
        try {
            lNd998wIqeJCB.iQJlO();
            return Unit.INSTANCE;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    @Override // com.paytm.android.chat.data.db.room.dao.IJQvNt
    public Object eLbhX59K(final String str, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: com.paytm.android.chat.data.db.room.dao.D4KLUvX
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FtRxP0tp.aXYSYCVY(str, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // com.paytm.android.chat.data.db.room.dao.IJQvNt
    public Object eszJ2B0a(Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: com.paytm.android.chat.data.db.room.dao.KpPYc30
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FtRxP0tp.zDWsfFRp((subv8.AAnYcst) obj);
            }
        }, continuation);
    }
}
