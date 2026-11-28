package P3;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RFQ3AA8 {
    public static final lf2n1xp.AAnYcst[] aXYSYCVY;
    public static final int eLbhX59K;
    public static final RFQ3AA8 eszJ2B0a;

    static {
        RFQ3AA8 rfq3aa8 = new RFQ3AA8();
        eszJ2B0a = rfq3aa8;
        aXYSYCVY = new lf2n1xp.AAnYcst[]{rfq3aa8.zDWsfFRp()};
        eLbhX59K = 8;
    }

    public static final Unit aXYSYCVY(pg42gf77.RFQ3AA8 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        it2.qTUhfZ("ALTER TABLE TBL_REMINDERS ADD COLUMN createdOn INTEGER DEFAULT NULL");
        it2.qTUhfZ("ALTER TABLE TBL_REMINDERS ADD COLUMN updatedOn INTEGER DEFAULT NULL");
        return Unit.INSTANCE;
    }

    public final lf2n1xp.AAnYcst[] eLbhX59K() {
        return aXYSYCVY;
    }

    public final lf2n1xp.AAnYcst zDWsfFRp() {
        return lf2n1xp.LNd998w.eszJ2B0a(1, 2, new Function1() { // from class: P3.AAnYcst
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RFQ3AA8.aXYSYCVY((pg42gf77.RFQ3AA8) obj);
            }
        });
    }
}
