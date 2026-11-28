package o4;

import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.RkdvoZ;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.GU39Hcg;
import androidx.compose.ui.JQAVH;
import androidx.compose.ui.layout.CuakH3s9;
import androidx.compose.ui.layout.O0DWnU;
import androidx.compose.ui.layout.QChIE25g;
import androidx.compose.ui.layout.QLaNltKD;
import androidx.compose.ui.layout.UvR31Td;
import androidx.compose.ui.node.W7Cnq5;
import fxz8mb.Lx1jI;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class RFQ3AA8 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements UvR31Td {
        public final /* synthetic */ Function1 eszJ2B0a;

        public MY3jR(Function1 function1) {
            this.eszJ2B0a = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit aXYSYCVY(CuakH3s9.MY3jR layout) {
            Intrinsics.checkNotNullParameter(layout, "$this$layout");
            return Unit.INSTANCE;
        }

        @Override // androidx.compose.ui.layout.UvR31Td
        /* JADX INFO: renamed from: measure-3p2s80s */
        public final O0DWnU mo12measure3p2s80s(QLaNltKD Layout, List measurable, long j10) {
            Intrinsics.checkNotNullParameter(Layout, "$this$Layout");
            Intrinsics.checkNotNullParameter(measurable, "measurable");
            this.eszJ2B0a.invoke(((QChIE25g) CollectionsKt.first(measurable)).pIeOLUO0(fxz8mb.RFQ3AA8.aXYSYCVY(0, 0, 0, 0, 15, null)));
            return QLaNltKD.fJF5ikJ(Layout, 0, 0, null, new Function1() { // from class: o4.AAnYcst
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return RFQ3AA8.MY3jR.aXYSYCVY((CuakH3s9.MY3jR) obj);
                }
            }, 4, null);
        }
    }

    public static final void aXYSYCVY(final Function2 content, final Function1 onMeasured, SFMiYa sFMiYa, final int i10) {
        int i11;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(onMeasured, "onMeasured");
        SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-238192892);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(content) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onMeasured) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-238192892, i11, -1, "com.paytm.android.pd.tomobilenew.compose.HiddenMeasure (HiddenMeasure.kt:13)");
            }
            JQAVH jqavhRtsRj = Wg91SLQ.rtsRj(JQAVH.eszJ2B0a, Lx1jI.aXYSYCVY.aXYSYCVY());
            sFMiYaMK94T.rJCQt16(-1276226847);
            boolean z10 = (i11 & 112) == 32;
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (z10 || objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new MY3jR(onMeasured);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            UvR31Td uvR31Td = (UvR31Td) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            JQAVH jqavhOsx7Pl0E = GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRtsRj);
            W7Cnq5.MY3jR mY3jR = W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
            int i12 = (((i11 & 14) << 6) & 896) | 6;
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31Td, mY3jR.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            content.invoke(sFMiYaMK94T, Integer.valueOf((i12 >> 6) & 14));
            sFMiYaMK94T.dUI84();
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: o4.MY3jR
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RFQ3AA8.eLbhX59K(content, onMeasured, i10, (SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit eLbhX59K(Function2 function2, Function1 function1, int i10, SFMiYa sFMiYa, int i11) {
        aXYSYCVY(function2, function1, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }
}
