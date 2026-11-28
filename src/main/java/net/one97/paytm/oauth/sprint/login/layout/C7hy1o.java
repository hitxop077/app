package net.one97.paytm.oauth.sprint.login.layout;

import android.content.Context;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.WEiZIW;
import com.airbnb.lottie.LottieAnimationView;
import com.paytm.sprint.sdk.sdui.engine.CustomNodeParams;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.oauth.utils.OAuthUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class C7hy1o {
    public static final C7hy1o eszJ2B0a = new C7hy1o();

    public static final Unit dUI84(C7hy1o c7hy1o, CustomNodeParams customNodeParams, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        c7hy1o.zDWsfFRp(customNodeParams, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final LottieAnimationView ivfTYNl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LottieAnimationView lottieAnimationView = new LottieAnimationView(context);
        OAuthUtils.kOOHmYh(lottieAnimationView);
        return lottieAnimationView;
    }

    public static final Unit osx7Pl0E(LottieAnimationView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        OAuthUtils.akPTh9t(view);
        return Unit.INSTANCE;
    }

    public final Function3 rjljd6i() {
        return HicDZW.eszJ2B0a.eszJ2B0a();
    }

    public final void zDWsfFRp(final CustomNodeParams customNodeParams, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(492627085);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? sFMiYaMK94T.mTWLV(customNodeParams) : sFMiYaMK94T.aNB31q(customNodeParams) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(492627085, i11, -1, "net.one97.paytm.oauth.sprint.login.layout.LoginSprintProceedLoaderNode.Render (LoginSprintProceedLoaderNode.kt:22)");
            }
            androidx.compose.ui.JQAVH modifier = customNodeParams.getModifier();
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, modifier);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(409000517);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR2 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR2.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: net.one97.paytm.oauth.sprint.login.layout.GJpNs6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C7hy1o.ivfTYNl((Context) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            Function1 function1 = (Function1) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(409006890);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR2.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: net.one97.paytm.oauth.sprint.login.layout.EfnyevO
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C7hy1o.osx7Pl0E((LottieAnimationView) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.viewinterop.LNd998w.aXYSYCVY(function1, null, null, (Function1) objSgXstV2, null, sFMiYaMK94T, 3078, 22);
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.oauth.sprint.login.layout.FOuNY
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7hy1o.dUI84(this.njNibPNp, customNodeParams, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
