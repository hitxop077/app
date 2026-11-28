package net.one97.paytm.moneytransfer.eas_revamp.components;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class Sk4GIh {
    public static final void eLbhX59K(androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1803642000);
        if (i10 == 0 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1803642000, i10, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.DashedDividerLine (DashedDividerLine.kt:12)");
            }
            final long jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH jqavhRjljd6i = androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(2));
            sFMiYaMK94T.rJCQt16(2065374748);
            boolean zBsO5Vo = sFMiYaMK94T.bsO5Vo(jUYRSwDm);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (zBsO5Vo || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.IGWlX
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Sk4GIh.zDWsfFRp(jUYRSwDm, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhRjljd6i, (Function1) objSgXstV, sFMiYaMK94T, 6);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Wl27nX2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Sk4GIh.ivfTYNl(i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit ivfTYNl(int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        eLbhX59K(sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit zDWsfFRp(long j10, androidx.compose.ui.graphics.drawscope.XbU7b Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        float f10 = 2;
        androidx.compose.ui.graphics.drawscope.XbU7b.pXVfQS(Canvas, j10, fu36n3.GU39Hcg.eszJ2B0a(0.0f, fu36n3.VVpVRy.dUI84(Canvas.eszJ2B0a()) / f10), fu36n3.GU39Hcg.eszJ2B0a(fu36n3.VVpVRy.rjljd6i(Canvas.eszJ2B0a()), fu36n3.VVpVRy.dUI84(Canvas.eszJ2B0a()) / f10), 5.0f, 0, androidx.compose.ui.graphics.C0PPI.eszJ2B0a.eszJ2B0a(new float[]{10.0f, 10.0f}, 0.0f), 0.0f, null, 0, 464, null);
        return Unit.INSTANCE;
    }
}
