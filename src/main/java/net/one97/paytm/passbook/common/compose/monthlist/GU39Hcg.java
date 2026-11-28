package net.one97.paytm.passbook.common.compose.monthlist;

import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.ui.platform.S9Hj6Bxi;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.common.compose.CPitRVD;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class GU39Hcg {
    public static final void aXYSYCVY(final p020ah.MY3jR monthListState, final androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        Intrinsics.checkNotNullParameter(monthListState, "monthListState");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-181100308);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = ((i10 & 8) == 0 ? sFMiYaMK94T.mTWLV(monthListState) : sFMiYaMK94T.aNB31q(monthListState) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(jqavh) ? 32 : 16;
        }
        if ((i12 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (i13 != 0) {
                jqavh = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            androidx.compose.ui.JQAVH jqavh2 = jqavh;
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-181100308, i12, -1, "net.one97.paytm.passbook.common.compose.monthlist.MonthYearTabView (MonthYearTabRow.kt:12)");
            }
            if (monthListState instanceof p020ah.MY3jR.C0275MY3jR) {
                sFMiYaMK94T.rJCQt16(2090973354);
                CPitRVD.zDWsfFRp(0.0f, S9Hj6Bxi.eszJ2B0a(Wg91SLQ.rjljd6i(jqavh2, fxz8mb.GU39Hcg.qLLw0g(48)), "net.one97.paytm:id/month-list-shimmer"), sFMiYaMK94T, 0, 1);
                sFMiYaMK94T.uYRSwDm();
            } else {
                if (!(monthListState instanceof ah.MY3jR.AAnYcst)) {
                    sFMiYaMK94T.rJCQt16(-1318023995);
                    sFMiYaMK94T.uYRSwDm();
                    throw new NoWhenBranchMatchedException();
                }
                sFMiYaMK94T.rJCQt16(2091141312);
                ah.MY3jR.AAnYcst aAnYcst = (ah.MY3jR.AAnYcst) monthListState;
                net.one97.paytm.passbook.v2.util.AAnYcst aAnYcstELbhX59K = aAnYcst.eLbhX59K();
                ah.AAnYcst.MY3jR mY3jRIvfTYNl = aAnYcst.ivfTYNl();
                if (!aAnYcstELbhX59K.isEmpty()) {
                    N1vNRFSd.aXYSYCVY(aAnYcstELbhX59K, mY3jRIvfTYNl, aAnYcst.zDWsfFRp(), jqavh2, sFMiYaMK94T, (i12 << 6) & 7168);
                }
                sFMiYaMK94T.uYRSwDm();
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
            jqavh = jqavh2;
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.monthlist.W7Cnq5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GU39Hcg.eLbhX59K(monthListState, jqavh, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit eLbhX59K(p020ah.MY3jR mY3jR, androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        aXYSYCVY(mY3jR, jqavh, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }
}
