package p176fn;

import androidx.room.JQAVH;
import androidx.room.Qq2TyU2J;
import androidx.room.util.Bv3FS;
import androidx.room.util.VVpVRy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import subv8.AAnYcst;
import subv8.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class GU39Hcg implements p176fn.MY3jR {
    public final JQAVH aXYSYCVY = new MY3jR();
    public final androidx.room.GU39Hcg eLbhX59K = new AAnYcst();
    public final Qq2TyU2J eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends androidx.room.GU39Hcg {
        public AAnYcst() {
        }

        @Override // androidx.room.GU39Hcg
        public String createQuery() {
            return "DELETE FROM `RealtimeSmsUploadTable` WHERE `smsTimestamp` = ?";
        }

        @Override // androidx.room.GU39Hcg
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void bind(LNd998w lNd998w, RealtimeSmsUploadEntity realtimeSmsUploadEntity) {
            lNd998w.sMxPLer(1, realtimeSmsUploadEntity.getSmsTimestamp());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends JQAVH {
        public MY3jR() {
        }

        @Override // androidx.room.JQAVH
        public String createQuery() {
            return "INSERT OR REPLACE INTO `RealtimeSmsUploadTable` (`smsTimestamp`,`smsHash`) VALUES (?,?)";
        }

        @Override // androidx.room.JQAVH
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public void bind(LNd998w lNd998w, RealtimeSmsUploadEntity realtimeSmsUploadEntity) {
            lNd998w.sMxPLer(1, realtimeSmsUploadEntity.getSmsTimestamp());
            if (realtimeSmsUploadEntity.getSmsHash() == null) {
                lNd998w.eImdmIyv(2);
            } else {
                lNd998w.mdZSo(2, realtimeSmsUploadEntity.getSmsHash());
            }
        }
    }

    public GU39Hcg(Qq2TyU2J qq2TyU2J) {
        this.eszJ2B0a = qq2TyU2J;
    }

    public static /* synthetic */ Integer dUI84(subv8.AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("DELETE FROM RealtimeSmsUploadTable");
        try {
            lNd998wIqeJCB.iQJlO();
            return Integer.valueOf(Bv3FS.aXYSYCVY(aAnYcst));
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ Integer oZ7qYn(subv8.AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT COUNT(*) FROM RealtimeSmsUploadTable");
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

    public static /* synthetic */ Integer q1ORKN(long j10, subv8.AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("DELETE from RealtimeSmsUploadTable WHERE smsTimestamp < ?");
        try {
            lNd998wIqeJCB.sMxPLer(1, j10);
            lNd998wIqeJCB.iQJlO();
            return Integer.valueOf(Bv3FS.aXYSYCVY(aAnYcst));
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static /* synthetic */ List qLLw0g(subv8.AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM RealtimeSmsUploadTable ORDER BY smsTimestamp DESC");
        try {
            int iZDWsfFRp = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "smsTimestamp");
            int iZDWsfFRp2 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "smsHash");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                arrayList.add(new RealtimeSmsUploadEntity(lNd998wIqeJCB.getLong(iZDWsfFRp), lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2)));
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    public static List uTIfLNK0() {
        return Collections.EMPTY_LIST;
    }

    public static /* synthetic */ List zPJpxWz(int i10, int i11, subv8.AAnYcst aAnYcst) {
        LNd998w lNd998wIqeJCB = aAnYcst.iqeJCB("SELECT * FROM RealtimeSmsUploadTable ORDER BY smsTimestamp DESC LIMIT ? OFFSET (? - 1) * ?");
        long j10 = i10;
        try {
            lNd998wIqeJCB.sMxPLer(1, j10);
            lNd998wIqeJCB.sMxPLer(2, i11);
            lNd998wIqeJCB.sMxPLer(3, j10);
            int iZDWsfFRp = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "smsTimestamp");
            int iZDWsfFRp2 = VVpVRy.zDWsfFRp(lNd998wIqeJCB, "smsHash");
            ArrayList arrayList = new ArrayList();
            while (lNd998wIqeJCB.iQJlO()) {
                arrayList.add(new RealtimeSmsUploadEntity(lNd998wIqeJCB.getLong(iZDWsfFRp), lNd998wIqeJCB.isNull(iZDWsfFRp2) ? null : lNd998wIqeJCB.xtQACAHT(iZDWsfFRp2)));
            }
            return arrayList;
        } finally {
            lNd998wIqeJCB.close();
        }
    }

    @Override // p176fn.MY3jR
    public Object aXYSYCVY(Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: fn.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GU39Hcg.oZ7qYn((subv8.AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // p176fn.MY3jR
    public Object eLbhX59K(final long j10, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: fn.LNd998w
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GU39Hcg.q1ORKN(j10, (AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // p176fn.MY3jR
    public Object eszJ2B0a(final int i10, final int i11, Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: fn.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GU39Hcg.zPJpxWz(i10, i11, (AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // p176fn.MY3jR
    public Object ivfTYNl(final RealtimeSmsUploadEntity realtimeSmsUploadEntity, Continuation continuation) {
        realtimeSmsUploadEntity.getClass();
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: fn.W7Cnq5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.njNibPNp.uYRSwDm(realtimeSmsUploadEntity, (AAnYcst) obj);
            }
        }, continuation);
    }

    @Override // p176fn.MY3jR
    public Object osx7Pl0E(Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, false, true, new Function1() { // from class: fn.RFQ3AA8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GU39Hcg.dUI84((AAnYcst) obj);
            }
        }, continuation);
    }

    public final /* synthetic */ Unit uYRSwDm(RealtimeSmsUploadEntity realtimeSmsUploadEntity, subv8.AAnYcst aAnYcst) {
        this.aXYSYCVY.insert(aAnYcst, realtimeSmsUploadEntity);
        return Unit.INSTANCE;
    }

    @Override // p176fn.MY3jR
    public Object zDWsfFRp(Continuation continuation) {
        return androidx.room.util.AAnYcst.osx7Pl0E(this.eszJ2B0a, true, false, new Function1() { // from class: fn.N1vNRFSd
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return GU39Hcg.qLLw0g((AAnYcst) obj);
            }
        }, continuation);
    }
}
