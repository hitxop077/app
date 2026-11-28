package com.paytm.android.chat.ui.components.common;

import androidx.compose.foundation.layout.BcXKTU;
import androidx.compose.foundation.layout.FjjWA4N;
import androidx.compose.foundation.layout.VaiTyLF;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.material.HTDmd;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.WEiZIW;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class AAnYcst {
    public static final void aXYSYCVY(androidx.compose.ui.JQAVH jqavh, final String title, androidx.compose.ui.text.ZTkvew3 zTkvew3, final Function2 navIcon, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        final androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final androidx.compose.ui.JQAVH jqavh3;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(navIcon, "navIcon");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-943460709);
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
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(title) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            if ((i11 & 4) == 0) {
                zTkvew3IvfTYNl = zTkvew3;
                int i14 = sFMiYaMK94T.mTWLV(zTkvew3IvfTYNl) ? 256 : 128;
                i12 |= i14;
            } else {
                zTkvew3IvfTYNl = zTkvew3;
            }
            i12 |= i14;
        } else {
            zTkvew3IvfTYNl = zTkvew3;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(navIcon) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i12 & 1171) == 1170 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
            jqavh3 = jqavh2;
        } else {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) == 0 || sFMiYaMK94T.q1ORKN()) {
                if (i13 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                }
                if ((i11 & 4) != 0) {
                    zTkvew3IvfTYNl = androidx.compose.ui.text.ZTkvew3.ivfTYNl(androidx.compose.material.AL02fFI.eszJ2B0a.eLbhX59K(sFMiYaMK94T, androidx.compose.material.AL02fFI.aXYSYCVY).eLbhX59K(), AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), fxz8mb.XR9Xco.rjljd6i(18), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777208, null);
                    i12 &= -897;
                }
            } else {
                sFMiYaMK94T.qLLw0g();
                if ((i11 & 4) != 0) {
                    i12 &= -897;
                }
            }
            androidx.compose.ui.text.ZTkvew3 zTkvew4 = zTkvew3IvfTYNl;
            androidx.compose.ui.JQAVH jqavh4 = jqavh2;
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-943460709, i12, -1, "com.paytm.android.chat.ui.components.common.ActionBar (ActionBar.kt:35)");
            }
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 54);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh4);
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
            BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
            navIcon.invoke(sFMiYaMK94T, Integer.valueOf((i12 >> 9) & 14));
            FjjWA4N.eszJ2B0a(Wg91SLQ.jAM6dcNA(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(32)), sFMiYaMK94T, 6);
            sFMiYa2 = sFMiYaMK94T;
            HTDmd.aXYSYCVY(title, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew4, sFMiYa2, (i12 >> 3) & 14, (i12 << 12) & 3670016, 65534);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            zTkvew3IvfTYNl = zTkvew4;
            jqavh3 = jqavh4;
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.MY3jR
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AAnYcst.eLbhX59K(jqavh3, title, zTkvew3IvfTYNl, navIcon, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit eLbhX59K(androidx.compose.ui.JQAVH jqavh, String str, androidx.compose.ui.text.ZTkvew3 zTkvew3, Function2 function2, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        aXYSYCVY(jqavh, str, zTkvew3, function2, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }
}
