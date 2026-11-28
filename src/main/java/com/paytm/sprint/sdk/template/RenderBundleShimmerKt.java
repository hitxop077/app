package com.paytm.sprint.sdk.template;

import androidx.compose.foundation.layout.Bv3FS;
import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.foundation.layout.HicDZW;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.Lx1jI;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.RkdvoZ;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.JQAVH;
import androidx.compose.ui.layout.UvR31Td;
import androidx.compose.ui.node.W7Cnq5;
import com.paytm.sprint.sdk.sdui.engine.ShimmerConfig;
import com.paytm.sprint.sdk.sdui.engine.ShimmerEffectKt;
import fxz8mb.GU39Hcg;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/JQAVH;", "modifier", "", "RenderBundleShimmer", "(Landroidx/compose/ui/JQAVH;Landroidx/compose/runtime/SFMiYa;II)V", "sprint-sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class RenderBundleShimmerKt {
    public static final void RenderBundleShimmer(JQAVH jqavh, SFMiYa sFMiYa, final int i10, final int i11) {
        final JQAVH jqavh2;
        int i12;
        SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-757118831);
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
        } else {
            JQAVH jqavh3 = i13 != 0 ? JQAVH.eszJ2B0a : jqavh2;
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-757118831, i12, -1, "com.paytm.sprint.sdk.template.RenderBundleShimmer (RenderBundleShimmer.kt:21)");
            }
            JQAVH jqavhQ1ORKN = Db8eU7XV.q1ORKN(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), 0.0f, GU39Hcg.qLLw0g(4), 1, null);
            UvR31Td uvR31TdOZ7qYn = HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
            int iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN);
            W7Cnq5.MY3jR mY3jR = W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            Bv3FS bv3FS = Bv3FS.eszJ2B0a;
            ShimmerEffectKt.ShimmerEffect(new ShimmerConfig(p497q7.SFMiYa.FILTER_TYPE_RECTANGULAR, 1, p497q7.SFMiYa.TRAINS_VIRTICAL_ID, null, "8", null, null, 104, null), Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(JQAVH.eszJ2B0a, 0.0f, 1, null), GU39Hcg.qLLw0g(72)), null, sFMiYaMK94T, 48, 4);
            sFMiYaMK94T.dUI84();
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
            jqavh2 = jqavh3;
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.sprint.sdk.template.RFQ3AA8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RenderBundleShimmerKt.RenderBundleShimmer$lambda$1(jqavh2, i10, i11, (SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RenderBundleShimmer$lambda$1(JQAVH jqavh, int i10, int i11, SFMiYa sFMiYa, int i12) {
        RenderBundleShimmer(jqavh, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }
}
