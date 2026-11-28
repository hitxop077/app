package p743yg;

import android.content.Context;
import androidx.compose.foundation.N1vNRFSd;
import androidx.compose.foundation.layout.Bv3FS;
import androidx.compose.foundation.layout.HicDZW;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.Lx1jI;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.RkdvoZ;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.GU39Hcg;
import androidx.compose.ui.JQAVH;
import androidx.compose.ui.RFQ3AA8;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.IvVqPzQ;
import androidx.compose.ui.layout.UvR31Td;
import androidx.compose.ui.node.W7Cnq5;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.oauth.utils.OAuthUtils;
import p714xg.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class LNd998w {
    public static final Unit dUI84(JQAVH jqavh, int i10, int i11, SFMiYa sFMiYa, int i12) {
        zDWsfFRp(jqavh, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final LottieAnimationView ivfTYNl(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        LottieAnimationView lottieAnimationView = new LottieAnimationView(ctx);
        OAuthUtils.wZvYQ(lottieAnimationView);
        return lottieAnimationView;
    }

    public static final Unit osx7Pl0E(LottieAnimationView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        OAuthUtils.akPTh9t(view);
        return Unit.INSTANCE;
    }

    public static final void zDWsfFRp(JQAVH jqavh, SFMiYa sFMiYa, final int i10, final int i11) {
        final JQAVH jqavh2;
        int i12;
        SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1703987465);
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
                Gyx10a.rrOpSI(-1703987465, i12, -1, "net.one97.paytm.oauth.sprint.login.ui.LoginSprintLoadingShell (LoginSprintLoadingShell.kt:17)");
            }
            ANa7XE aNa7XEELbhX59K = AAnYcst.eszJ2B0a.eLbhX59K((Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84()), "background.surface4");
            JQAVH jqavhZDWsfFRp = N1vNRFSd.zDWsfFRp(Wg91SLQ.osx7Pl0E(jqavh3, 0.0f, 1, null), aNa7XEELbhX59K != null ? aNa7XEELbhX59K.sMxPLer() : IvVqPzQ.zDWsfFRp(4294309365L), null, 2, null);
            UvR31Td uvR31TdOZ7qYn = HicDZW.oZ7qYn(RFQ3AA8.eszJ2B0a.ivfTYNl(), false);
            int iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            JQAVH jqavhOsx7Pl0E = GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp);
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
            JQAVH.MY3jR mY3jR2 = JQAVH.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(2001219366);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            SFMiYa.MY3jR mY3jR3 = SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR3.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: yg.MY3jR
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LNd998w.ivfTYNl((Context) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            Function1 function1 = (Function1) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(2001224735);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR3.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: yg.AAnYcst
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LNd998w.osx7Pl0E((LottieAnimationView) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.viewinterop.LNd998w.aXYSYCVY(function1, mY3jR2, null, (Function1) objSgXstV2, null, sFMiYaMK94T, 3126, 20);
            sFMiYaMK94T.dUI84();
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
            jqavh2 = jqavh3;
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: yg.RFQ3AA8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LNd998w.dUI84(jqavh2, i10, i11, (SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
