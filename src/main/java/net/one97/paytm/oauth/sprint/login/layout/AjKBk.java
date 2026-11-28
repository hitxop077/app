package net.one97.paytm.oauth.sprint.login.layout;

import android.content.Context;
import android.view.View;
import androidx.compose.runtime.OTtpwH;
import androidx.fragment.app.FragmentContainerView;
import com.paytm.sprint.sdk.sdui.engine.CustomNodeParams;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class AjKBk {
    public static final AjKBk eszJ2B0a = new AjKBk();

    public static final FragmentContainerView dUI84(net.one97.paytm.oauth.sprint.login.handoff.MY3jR mY3jR, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FragmentContainerView fragmentContainerViewQ1ORKN = eszJ2B0a.q1ORKN(context);
        mY3jR.aXYSYCVY(fragmentContainerViewQ1ORKN.getId());
        return fragmentContainerViewQ1ORKN;
    }

    public static final Unit oZ7qYn(net.one97.paytm.oauth.sprint.login.handoff.MY3jR mY3jR, FragmentContainerView it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        mY3jR.eLbhX59K();
        return Unit.INSTANCE;
    }

    public static final Unit osx7Pl0E(AjKBk ajKBk, CustomNodeParams customNodeParams, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        ajKBk.ivfTYNl(customNodeParams, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit rjljd6i(AjKBk ajKBk, CustomNodeParams customNodeParams, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        ajKBk.ivfTYNl(customNodeParams, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public final void ivfTYNl(final CustomNodeParams customNodeParams, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1362786105);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? sFMiYaMK94T.mTWLV(customNodeParams) : sFMiYaMK94T.aNB31q(customNodeParams) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1362786105, i11, -1, "net.one97.paytm.oauth.sprint.login.layout.LoginSprintH5WarmupHostNode.Render (LoginSprintH5WarmupHostNode.kt:28)");
            }
            final net.one97.paytm.oauth.sprint.login.handoff.MY3jR mY3jR = (net.one97.paytm.oauth.sprint.login.handoff.MY3jR) sFMiYaMK94T.gA0EO(ZIAa4n.eLbhX59K());
            if (mY3jR == null) {
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.oauth.sprint.login.layout.VaiTyLF
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return AjKBk.osx7Pl0E(this.njNibPNp, customNodeParams, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            androidx.compose.ui.JQAVH jqavhJAM6dcNA = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(customNodeParams.getModifier(), fxz8mb.GU39Hcg.qLLw0g(1));
            sFMiYaMK94T.rJCQt16(1014702368);
            boolean zANB31q = sFMiYaMK94T.aNB31q(mY3jR);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: net.one97.paytm.oauth.sprint.login.layout.ROakya
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AjKBk.dUI84(mY3jR, (Context) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            Function1 function1 = (Function1) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1014705583);
            boolean zANB31q2 = sFMiYaMK94T.aNB31q(mY3jR);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zANB31q2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: net.one97.paytm.oauth.sprint.login.layout.CPitRVD
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AjKBk.oZ7qYn(mY3jR, (FragmentContainerView) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.viewinterop.LNd998w.aXYSYCVY(function1, jqavhJAM6dcNA, null, (Function1) objSgXstV2, null, sFMiYaMK94T, 0, 20);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo2 = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo2 != null) {
            oTtpwHNyeBEo2.eszJ2B0a(new Function2() { // from class: net.one97.paytm.oauth.sprint.login.layout.BcXKTU
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AjKBk.rjljd6i(this.njNibPNp, customNodeParams, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final FragmentContainerView q1ORKN(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FragmentContainerView fragmentContainerView = new FragmentContainerView(context);
        fragmentContainerView.setId(View.generateViewId());
        fragmentContainerView.setAlpha(0.0f);
        fragmentContainerView.setClickable(false);
        fragmentContainerView.setFocusable(false);
        fragmentContainerView.setImportantForAccessibility(4);
        return fragmentContainerView;
    }

    public final Function3 qLLw0g() {
        return XbU7b.eszJ2B0a.eszJ2B0a();
    }
}
