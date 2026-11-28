package com.paytm.android.chat.ui.components.common;

import androidx.compose.foundation.layout.FjjWA4N;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.material.HTDmd;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.WEiZIW;
import com.paytm.android.chat.utils.AppUtilKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class AXWzg4r {
    public static final void aXYSYCVY(androidx.compose.ui.JQAVH jqavh, int i10, androidx.compose.runtime.SFMiYa sFMiYa, final int i11, final int i12) {
        androidx.compose.ui.JQAVH jqavh2;
        int i13;
        final int i14;
        final androidx.compose.ui.JQAVH jqavh3;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-644619988);
        int i15 = i12 & 1;
        if (i15 != 0) {
            i13 = i11 | 6;
            jqavh2 = jqavh;
        } else if ((i11 & 6) == 0) {
            jqavh2 = jqavh;
            i13 = (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2) | i11;
        } else {
            jqavh2 = jqavh;
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            if ((i12 & 2) == 0) {
                i14 = i10;
                int i16 = sFMiYaMK94T.n84TFkA9(i14) ? 32 : 16;
                i13 |= i16;
            } else {
                i14 = i10;
            }
            i13 |= i16;
        } else {
            i14 = i10;
        }
        if ((i13 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            jqavh3 = jqavh2;
            sFMiYa2 = sFMiYaMK94T;
        } else {
            sFMiYaMK94T.fIz14cTt();
            if ((i11 & 1) == 0 || sFMiYaMK94T.q1ORKN()) {
                androidx.compose.ui.JQAVH jqavh4 = i15 != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh2;
                if ((2 & i12) != 0) {
                    i13 &= -113;
                    i14 = com.paytm.android.chat.LksRT6.chat_this_contact_does_not_exist_in_your_phonebook;
                }
                jqavh3 = jqavh4;
            } else {
                sFMiYaMK94T.qLLw0g();
                if ((2 & i12) != 0) {
                    i13 &= -113;
                }
                jqavh3 = jqavh2;
            }
            int i17 = i13;
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-644619988, i17, -1, "com.paytm.android.chat.ui.components.common.NoContactsFound (NoContactsFound.kt:32)");
            }
            androidx.compose.ui.JQAVH jqavhETQUrp = Wg91SLQ.eTQUrp(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), null, false, 3, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.dUI84(), sFMiYaMK94T, 54);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhETQUrp);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            int i18 = i14;
            androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.chat_no_search_results, sFMiYaMK94T, 0), null, null, null, null, 0.0f, null, sFMiYaMK94T, 48, 124);
            androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(24)), sFMiYaMK94T, 6);
            sFMiYa2 = sFMiYaMK94T;
            HTDmd.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_no_results_found, sFMiYaMK94T, 0), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), fxz8mb.XR9Xco.rjljd6i(20), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null), sFMiYa2, 0, 0, 65534);
            FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(4)), sFMiYa2, 6);
            HTDmd.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(i18, sFMiYa2, (i17 >> 3) & 14), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralMedium, sFMiYa2, 0), fxz8mb.XR9Xco.rjljd6i(14), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), sFMiYa2, 0, 0, 65534);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            i14 = i18;
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.O5Z56VT6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AXWzg4r.eLbhX59K(jqavh3, i14, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit eLbhX59K(androidx.compose.ui.JQAVH jqavh, int i10, int i11, int i12, androidx.compose.runtime.SFMiYa sFMiYa, int i13) {
        aXYSYCVY(jqavh, i10, sFMiYa, FOuNY.eszJ2B0a(i11 | 1), i12);
        return Unit.INSTANCE;
    }
}
