package com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables;

import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class PNhZ1c {
    public static final void aXYSYCVY(androidx.compose.ui.JQAVH jqavh, final Function0 onClick, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final androidx.compose.ui.JQAVH jqavh3;
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(625872272);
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
            i12 |= sFMiYaMK94T.aNB31q(onClick) ? 32 : 16;
        }
        if ((i12 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            jqavh3 = jqavh2;
            sFMiYa2 = sFMiYaMK94T;
        } else {
            androidx.compose.ui.JQAVH jqavh4 = i13 != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh2;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(625872272, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.SetReminderCta (SetReminderCta.kt:26)");
            }
            sFMiYa2 = sFMiYaMK94T;
            jqavh3 = jqavh4;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_reminder_set_this_reminder, sFMiYaMK94T, 0), androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(com.paytm.android.pd.common.compose.RkdvoZ.oZ7qYn(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(jqavh4, fxz8mb.GU39Hcg.qLLw0g(16), 0.0f, 2, null), 0.0f, 1, null), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(96))), false, null, 0L, onClick, 7, null), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.backgroundUniversalLight, sFMiYaMK94T, 0), null, 2, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(12), 1, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY(), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.textUniversalDark, sFMiYaMK94T, 0), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a(), 0, 0L, null, null, null, 0, 0, null, 16744446, null), sFMiYa2, 0, 0, 65532);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.FtRxP0tp
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PNhZ1c.eLbhX59K(jqavh3, onClick, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit eLbhX59K(androidx.compose.ui.JQAVH jqavh, Function0 function0, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        aXYSYCVY(jqavh, function0, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }
}
