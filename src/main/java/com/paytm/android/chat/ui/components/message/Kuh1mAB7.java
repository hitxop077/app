package com.paytm.android.chat.ui.components.message;

import com.paytm.android.chat.utils.AppUtilKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class Kuh1mAB7 {
    public static final void aXYSYCVY(final androidx.compose.foundation.layout.NUIvmoc nUIvmoc, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        Intrinsics.checkNotNullParameter(nUIvmoc, "<this>");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(2070722220);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(nUIvmoc) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(2070722220, i11, -1, "com.paytm.android.chat.ui.components.message.ForwardedComposable (ForwardedComposable.kt:25)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(nUIvmoc.eLbhX59K(jqavhOZ7qYn, mY3jR2.qLLw0g()), null, false, 3, null), fxz8mb.GU39Hcg.qLLw0g(11), fxz8mb.GU39Hcg.qLLw0g(8), 0.0f, 0.0f, 12, null), "mlp-chat-forwarded-message-label");
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR2.q1ORKN(), sFMiYaMK94T, 0);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR3.eszJ2B0a();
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
            androidx.compose.material.FsJiNjAN.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.chat_ic_reply_tip, sFMiYaMK94T, 0), yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_forwarded_message, sFMiYaMK94T, 0), androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.BcXKTU.eszJ2B0a.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.wtGiK9b(mY3jR, null, false, 3, null), mY3jR2.rjljd6i()), 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(5), 0.0f, 11, null), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.iconNeutralMedium, sFMiYaMK94T, 0), sFMiYaMK94T, 0), sFMiYaMK94T, 0, 0);
            androidx.compose.material.HTDmd.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_module_forwarded, sFMiYaMK94T, 0), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textNeutralMedium, sFMiYaMK94T, 0), sFMiYaMK94T, 0), fxz8mb.XR9Xco.rjljd6i(12), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), sFMiYaMK94T, 0, 0, 65534);
            sFMiYaMK94T = sFMiYaMK94T;
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.FsJiNjAN
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Kuh1mAB7.eLbhX59K(nUIvmoc, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit eLbhX59K(androidx.compose.foundation.layout.NUIvmoc nUIvmoc, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        aXYSYCVY(nUIvmoc, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }
}
