package net.one97.paytm.moneytransfer.eas_revamp.components;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class IFn8JoK {
    public static final void eLbhX59K(final androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1822108807);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(jqavh) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i12 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (i13 != 0) {
                jqavh = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1822108807, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.ProfileSectionShimmer (ProfileSectionShimmer.kt:24)");
            }
            sFMiYaMK94T.rJCQt16(812391545);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.TcB7WRNu
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return IFn8JoK.zDWsfFRp((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavh, false, (Function1) objSgXstV, 1, null), 0.0f, 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.dUI84(), sFMiYaMK94T, 48);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn);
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
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(48)), r11p5ikb.GU39Hcg.oZ7qYn());
            int i14 = Kc.AAnYcst.backgroundOffset2Medium;
            androidx.compose.foundation.layout.HicDZW.eszJ2B0a(C7hy1o.mTWLV(jqavhEszJ2B0a, androidx.compose.ui.graphics.ANa7XE.rjljd6i(C7hy1o.uYRSwDm(i14, sFMiYaMK94T, 0))), sFMiYaMK94T, 0);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(8)), sFMiYaMK94T, 6);
            float f10 = 12;
            androidx.compose.foundation.layout.HicDZW.eszJ2B0a(C7hy1o.mTWLV(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(180)), fxz8mb.GU39Hcg.qLLw0g(20)), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10))), androidx.compose.ui.graphics.ANa7XE.rjljd6i(C7hy1o.uYRSwDm(i14, sFMiYaMK94T, 0))), sFMiYaMK94T, 0);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(4)), sFMiYaMK94T, 6);
            androidx.compose.foundation.layout.HicDZW.eszJ2B0a(C7hy1o.mTWLV(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(p497q7.SFMiYa.REQUEST_CHECK_SETTINGS)), fxz8mb.GU39Hcg.qLLw0g(16)), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10))), androidx.compose.ui.graphics.ANa7XE.rjljd6i(C7hy1o.uYRSwDm(i14, sFMiYaMK94T, 0))), sFMiYaMK94T, 0);
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.ND6vh
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return IFn8JoK.ivfTYNl(jqavh, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit ivfTYNl(androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        eLbhX59K(jqavh, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit zDWsfFRp(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.rCZ0V(semantics, "profile-shimmer");
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, "profile-shimmer");
        return Unit.INSTANCE;
    }
}
