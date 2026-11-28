package net.one97.paytm.passbook.common.compose;

import androidx.compose.runtime.WEiZIW;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.passbook.utility.GTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class Q5YIo {
    public static final void aXYSYCVY(androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final androidx.compose.ui.JQAVH jqavh3;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(362838476);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
            jqavh2 = jqavh;
        } else if ((i10 & 6) == 0) {
            jqavh2 = jqavh;
            i12 = (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2) | i10;
        } else {
            jqavh2 = jqavh;
            i12 = i10;
        }
        if ((i12 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
            jqavh3 = jqavh2;
        } else {
            androidx.compose.ui.JQAVH jqavh4 = i13 != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh2;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(362838476, i12, -1, "net.one97.paytm.passbook.common.compose.PoweredByPaytmFooter (PoweredByPaytmFooter.kt:25)");
            }
            androidx.compose.ui.JQAVH jqavhQ1ORKN = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh4, 0.0f, 1, null), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface1, sFMiYaMK94T, 0), null, 2, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(8), 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.aXYSYCVY(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.eszJ2B0a(), sFMiYaMK94T, 54);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            sFMiYa2 = sFMiYaMK94T;
            jqavh3 = jqavh4;
            com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a.oZ7qYn(GTMLoader.eszJ2B0a.ksKCnVS(), null, null, yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_powered_by_logo, sFMiYaMK94T, 0), androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(14)), 0.0f, 1, null), null, null, null, null, 0.0f, null, null, sFMiYa2, 24576, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY << 6, 4070);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.common.compose.TPlO3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Q5YIo.eLbhX59K(jqavh3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit eLbhX59K(androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        aXYSYCVY(jqavh, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }
}
