package net.one97.paytm.passbook.caching.db.uthDetailsFeedback;

import androidx.room.JQAVH;
import androidx.room.Qq2TyU2J;
import androidx.room.util.VVpVRy;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class XbU7b implements net.one97.paytm.passbook.caching.db.uthDetailsFeedback.MY3jR {
    public final JQAVH aXYSYCVY = new MY3jR();
    public final Qq2TyU2J eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes13.dex */
    public class MY3jR extends JQAVH {
        public MY3jR() {
        }

        @Override // androidx.room.JQAVH
        public String createQuery() {
            return "INSERT OR REPLACE INTO `FeedbackUthDetails` (`txnId`,`isFeedbackPositive`,`feedbackUpdatedAt`) VALUES (?,?,?)";
        }

        @Override // androidx.room.JQAVH
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void bind(subv8.LNd998w lNd998w, W7Cnq5 w7Cnq5) {
            if (w7Cnq5.aXYSYCVY() == null) {
                lNd998w.eImdmIyv(1);
            } else {
                lNd998w.mdZSo(1, w7Cnq5.aXYSYCVY());
            }
            lNd998w.sMxPLer(2, w7Cnq5.eLbhX59K() ? 1L : 0L);
            lNd998w.sMxPLer(3, w7Cnq5.eszJ2B0a());
        }
    }

    public XbU7b(Qq2TyU2J qq2TyU2J) {
        this.eszJ2B0a = qq2TyU2J;
    }

    public static /* synthetic */ Integer ivfTYNl(subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT COUNT(*) FROM FeedbackUthDetails");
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

    public static /* synthetic */ W7Cnq5 oZ7qYn(String str, subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM FeedbackUthDetails WHERE txnId=?");
        boolean z10 = true;
        try {
            if (str == null) {
                lNd998wIqeJCB.eImdmIyv(1);
            } else {
                lNd998wIqeJCB.mdZSo(1, str);
            }
            int iZDWsfFRp = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "txnId");
            int iZDWsfFRp2 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "isFeedbackPositive");
            int iZDWsfFRp3 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "feedbackUpdatedAt");
            W7Cnq5 w7Cnq5 = null;
            String strXtQACAHT = null;
            if (lNd998wIqeJCB.iQJlO()) {
                if (!lNd998wIqeJCB.isNull(iZDWsfFRp)) {
                    strXtQACAHT = lNd998wIqeJCB.xtQACAHT(iZDWsfFRp);
                }
                if (((int) lNd998wIqeJCB.getLong(iZDWsfFRp2)) == 0) {
                    z10 = false;
                }
                w7Cnq5 = new W7Cnq5(strXtQACAHT, z10, lNd998wIqeJCB.getLong(iZDWsfFRp3));
            }
            lNd998wIqeJCB.close();
            return w7Cnq5;
        } catch (Throwable th2) {
            lNd998wIqeJCB.close();
            throw th2;
        }
    }

    public static /* synthetic */ Unit osx7Pl0E(subv8.AAnYcst aAnYcst) {
        subv8.LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("DELETE FROM feedbackuthdetails WHERE txnId = (SELECT txnId FROM feedbackuthdetails ORDER BY feedbackUpdatedAt LIMIT 1)");
        try {
            lNd998wIqeJCB.iQJlO();
            return Unit.INSTANCE;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static List rjljd6i() {
        return Collections.EMPTY_LIST;
    }

    @Override // net.one97.paytm.passbook.caching.db.uthDetailsFeedback.MY3jR
    public Object aXYSYCVY(final W7Cnq5 w7Cnq5, Continuation continuation) {
        w7Cnq5.getClass();
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthDetailsFeedback.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.zPJpxWz(w7Cnq5, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthDetailsFeedback.MY3jR
    public Object eLbhX59K(Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthDetailsFeedback.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return XbU7b.ivfTYNl((subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthDetailsFeedback.MY3jR
    public Object eszJ2B0a(Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthDetailsFeedback.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return XbU7b.osx7Pl0E((subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // net.one97.paytm.passbook.caching.db.uthDetailsFeedback.MY3jR
    public Object zDWsfFRp(final String str, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: net.one97.paytm.passbook.caching.db.uthDetailsFeedback.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return XbU7b.oZ7qYn(str, (subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    public final /* synthetic */ Unit zPJpxWz(W7Cnq5 w7Cnq5, subv8.AAnYcst aAnYcst) {
        this.aXYSYCVY.insert(aAnYcst, w7Cnq5);
        return Unit.INSTANCE;
    }
}
