package p714xg;

import android.content.Context;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.HTDmd;
import androidx.compose.runtime.LksRT6;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class GU39Hcg {
    public static final void aXYSYCVY(final Function2 content, SFMiYa sFMiYa, final int i10) {
        int i11;
        Intrinsics.checkNotNullParameter(content, "content");
        SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-86336033);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(content) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-86336033, i11, -1, "net.one97.paytm.oauth.sprint.login.theme.LoginSprintThemedContextProvider (LoginSprintThemedContext.kt:20)");
            }
            LksRT6.eszJ2B0a(AndroidCompositionLocals_androidKt.dUI84().zDWsfFRp(zDWsfFRp(sFMiYaMK94T, 0)), content, sFMiYaMK94T, ((i11 << 3) & 112) | HTDmd.rjljd6i);
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: xg.W7Cnq5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return GU39Hcg.eLbhX59K(content, i10, (SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit eLbhX59K(Function2 function2, int i10, SFMiYa sFMiYa, int i11) {
        aXYSYCVY(function2, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Context zDWsfFRp(SFMiYa sFMiYa, int i10) {
        sFMiYa.rJCQt16(-102481241);
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(-102481241, i10, -1, "net.one97.paytm.oauth.sprint.login.theme.rememberLoginSprintThemedContext (LoginSprintThemedContext.kt:13)");
        }
        Context context = (Context) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
        AAnYcst aAnYcst = AAnYcst.eszJ2B0a;
        boolean zEszJ2B0a = aAnYcst.eszJ2B0a(context);
        sFMiYa.rJCQt16(648895374);
        boolean zMTWLV = sFMiYa.mTWLV(context) | sFMiYa.rtsRj(zEszJ2B0a);
        Object objSgXstV = sFMiYa.sgXstV();
        if (zMTWLV || objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = aAnYcst.ivfTYNl(context, zEszJ2B0a);
            sFMiYa.z3luKc(objSgXstV);
        }
        Context context2 = (Context) objSgXstV;
        sFMiYa.uYRSwDm();
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return context2;
    }
}
