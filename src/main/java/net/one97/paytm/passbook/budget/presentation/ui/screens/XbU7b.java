package net.one97.paytm.passbook.budget.presentation.ui.screens;

import Qg.CategoryBudgetItem;
import androidx.compose.foundation.O0DWnU;
import androidx.compose.foundation.VaiTyLF;
import androidx.compose.foundation.layout.BcXKTU;
import androidx.compose.foundation.layout.CPitRVD;
import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.foundation.layout.FjjWA4N;
import androidx.compose.foundation.layout.NUIvmoc;
import androidx.compose.foundation.layout.O5Z56VT6;
import androidx.compose.foundation.layout.VI3TfJlk;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.material.HTDmd;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.Lx1jI;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.RkdvoZ;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.graphics.CpUzy;
import androidx.compose.ui.layout.UvR31Td;
import androidx.compose.ui.text.ZTkvew3;
import com.paytm.network.utils.RedirectTrail;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.passbook.Bv3FS;
import net.one97.paytm.passbook.budget.presentation.ui.components.AfGFIA;
import net.one97.paytm.passbook.receivemoney.ui.AXWzg4r;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class XbU7b {
    public static final float eszJ2B0a = fxz8mb.GU39Hcg.qLLw0g(16);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function3 {
        public final /* synthetic */ Function0 gmzPK;
        public final /* synthetic */ Wg.AAnYcst njNibPNp;
        public final /* synthetic */ Function0 vo5p9AUA;
        public final /* synthetic */ Function1 zYD7SXW6;

        /* JADX INFO: renamed from: net.one97.paytm.passbook.budget.presentation.ui.screens.XbU7b$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1727MY3jR implements Function3 {
            public final /* synthetic */ Wg.AAnYcst njNibPNp;
            public final /* synthetic */ Function1 vo5p9AUA;

            public C1727MY3jR(Wg.AAnYcst aAnYcst, Function1 function1) {
                this.njNibPNp = aAnYcst;
                this.vo5p9AUA = function1;
            }

            public static final Unit eLbhX59K(Function1 function1, CategoryBudgetItem categoryBudgetItem) {
                function1.invoke(categoryBudgetItem);
                return Unit.INSTANCE;
            }

            public final void aXYSYCVY(NUIvmoc BudgetCategoryCard, SFMiYa sFMiYa, int i10) {
                Intrinsics.checkNotNullParameter(BudgetCategoryCard, "$this$BudgetCategoryCard");
                if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.rrOpSI(-1694151824, i10, -1, "net.one97.paytm.passbook.budget.presentation.ui.screens.BudgetLandingScreen.<anonymous>.<anonymous>.<anonymous> (BudgetLandingScreen.kt:97)");
                }
                HTDmd.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.budget_category_wise_header, sFMiYa, 0), Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, fxz8mb.GU39Hcg.qLLw0g(16), 0.0f, fxz8mb.GU39Hcg.qLLw0g(8), 5, null), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Kc.AAnYcst.textNeutralStrong, sFMiYa, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa.gA0EO(Xc.XbU7b.uYRSwDm())).egsKh(), sFMiYa, 48, 0, 65528);
                List listELbhX59K = this.njNibPNp.eLbhX59K();
                final Function1 function1 = this.vo5p9AUA;
                Wg.AAnYcst aAnYcst = this.njNibPNp;
                int i11 = 0;
                for (Object obj : listELbhX59K) {
                    int i12 = i11 + 1;
                    if (i11 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final CategoryBudgetItem categoryBudgetItem = (CategoryBudgetItem) obj;
                    sFMiYa.rJCQt16(1883913101);
                    boolean zMTWLV = sFMiYa.mTWLV(function1) | sFMiYa.mTWLV(categoryBudgetItem);
                    Object objSgXstV = sFMiYa.sgXstV();
                    if (zMTWLV || objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.budget.presentation.ui.screens.N1vNRFSd
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return XbU7b.MY3jR.C1727MY3jR.eLbhX59K(function1, categoryBudgetItem);
                            }
                        };
                        sFMiYa.z3luKc(objSgXstV);
                    }
                    sFMiYa.uYRSwDm();
                    XbU7b.qLLw0g(categoryBudgetItem, (Function0) objSgXstV, sFMiYa, 0);
                    sFMiYa.rJCQt16(1127478109);
                    if (i11 < CollectionsKt.getLastIndex(aAnYcst.eLbhX59K())) {
                        androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                        float f10 = 4;
                        FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYa, 6);
                        AfGFIA.sgXstV(null, sFMiYa, 0, 1);
                        FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYa, 6);
                    }
                    sFMiYa.uYRSwDm();
                    i11 = i12;
                }
                if (Gyx10a.d3penA()) {
                    Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                aXYSYCVY((NUIvmoc) obj, (SFMiYa) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }
        }

        public MY3jR(Wg.AAnYcst aAnYcst, Function0 function0, Function0 function1, Function1 function2) {
            this.njNibPNp = aAnYcst;
            this.vo5p9AUA = function0;
            this.gmzPK = function1;
            this.zYD7SXW6 = function2;
        }

        public final void eszJ2B0a(NUIvmoc BudgetScreenScaffold, SFMiYa sFMiYa, int i10) {
            int i11;
            Intrinsics.checkNotNullParameter(BudgetScreenScaffold, "$this$BudgetScreenScaffold");
            if ((i10 & 6) == 0) {
                i11 = i10 | (sFMiYa.mTWLV(BudgetScreenScaffold) ? 4 : 2);
            } else {
                i11 = i10;
            }
            if ((i11 & 19) == 18 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-783362095, i11, -1, "net.one97.paytm.passbook.budget.presentation.ui.screens.BudgetLandingScreen.<anonymous> (BudgetLandingScreen.kt:60)");
            }
            if (this.njNibPNp.osx7Pl0E()) {
                sFMiYa.rJCQt16(-1339579415);
                XbU7b.rjljd6i(sFMiYa, 0);
                sFMiYa.uYRSwDm();
            } else if (this.njNibPNp.zDWsfFRp()) {
                sFMiYa.rJCQt16(-1339577540);
                XbU7b.ivfTYNl(this.vo5p9AUA, sFMiYa, 0);
                sFMiYa.uYRSwDm();
            } else {
                sFMiYa.rJCQt16(1422925524);
                androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(52)), sFMiYa, 6);
                androidx.compose.ui.JQAVH jqavhOZ7qYn = Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstDUI84 = mY3jR2.dUI84();
                Wg.AAnYcst aAnYcst = this.njNibPNp;
                Function0 function0 = this.gmzPK;
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                UvR31Td uvR31TdEszJ2B0a = VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), aAnYcstDUI84, sFMiYa, 48);
                int iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYa, 0);
                RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhOZ7qYn);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
                Function0 function0EszJ2B0a = mY3jR3.eszJ2B0a();
                if (sFMiYa.eTQUrp() == null) {
                    Lx1jI.eLbhX59K();
                }
                sFMiYa.rjljd6i();
                if (sFMiYa.eImdmIyv()) {
                    sFMiYa.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYa.ivfTYNl();
                }
                SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
                Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
                O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
                AfGFIA.sVizei(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.budget_landing_success_header, sFMiYa, 0), null, sFMiYa, 0, 2);
                float f10 = 8;
                FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYa, 6);
                AfGFIA.wtGiK9b(aAnYcst.ivfTYNl(), null, sFMiYa, 0, 2);
                FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYa, 6);
                AfGFIA.f4bPf(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.budget_modify, sFMiYa, 0), function0, null, sFMiYa, 0, 4);
                sFMiYa.dUI84();
                FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(24)), sFMiYa, 6);
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = VaiTyLF.osx7Pl0E(Wg91SLQ.oZ7qYn(NUIvmoc.aXYSYCVY(BudgetScreenScaffold, mY3jR, 1.0f, false, 2, null), 0.0f, 1, null), VaiTyLF.eLbhX59K(0, sFMiYa, 0, 1), false, null, false, 14, null);
                Wg.AAnYcst aAnYcst2 = this.njNibPNp;
                Function1 function1 = this.zYD7SXW6;
                UvR31Td uvR31TdEszJ2B0a2 = VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR2.qLLw0g(), sFMiYa, 0);
                int iEszJ2B0a2 = Lx1jI.eszJ2B0a(sFMiYa, 0);
                RkdvoZ rkdvoZZDWsfFRp2 = sFMiYa.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhOsx7Pl0E2);
                Function0 function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
                if (sFMiYa.eTQUrp() == null) {
                    Lx1jI.eLbhX59K();
                }
                sFMiYa.rjljd6i();
                if (sFMiYa.eImdmIyv()) {
                    sFMiYa.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYa.ivfTYNl();
                }
                SFMiYa sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYa);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a2, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
                Function2 function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E3, mY3jR3.osx7Pl0E());
                AfGFIA.c1pvtY(Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1694151824, true, new C1727MY3jR(aAnYcst2, function1), sFMiYa, 54), sFMiYa, 54, 0);
                FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR, XbU7b.eszJ2B0a), sFMiYa, 6);
                sFMiYa.dUI84();
                sFMiYa.uYRSwDm();
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((NUIvmoc) obj, (SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final void dUI84(final Wg.AAnYcst state, final Function0 onEditOverall, final Function1 onCategoryClick, final Function0 onBackPressed, final Function0 onRetry, SFMiYa sFMiYa, final int i10) {
        int i11;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(onEditOverall, "onEditOverall");
        Intrinsics.checkNotNullParameter(onCategoryClick, "onCategoryClick");
        Intrinsics.checkNotNullParameter(onBackPressed, "onBackPressed");
        Intrinsics.checkNotNullParameter(onRetry, "onRetry");
        SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1896602616);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(state) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onEditOverall) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onCategoryClick) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onBackPressed) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i10 & 24576) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onRetry) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((i11 & 9363) == 9362 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-1896602616, i11, -1, "net.one97.paytm.passbook.budget.presentation.ui.screens.BudgetLandingScreen (BudgetLandingScreen.kt:54)");
            }
            AfGFIA.aNB31q(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.budget_landing_title, sFMiYaMK94T, 0), onBackPressed, null, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Bv3FS.surface4, sFMiYaMK94T, 0), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-783362095, true, new MY3jR(state, onRetry, onEditOverall, onCategoryClick), sFMiYaMK94T, 54), sFMiYaMK94T, ((i11 >> 6) & 112) | 196608, 20);
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.budget.presentation.ui.screens.MY3jR
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return XbU7b.oZ7qYn(state, onEditOverall, onCategoryClick, onBackPressed, onRetry, i10, (SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void ivfTYNl(final Function0 function0, SFMiYa sFMiYa, final int i10) {
        int i11;
        SFMiYa sFMiYaMK94T = sFMiYa.mK94T(779786478);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(function0) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(779786478, i11, -1, "net.one97.paytm.passbook.budget.presentation.ui.screens.BudgetLandingLoadError (BudgetLandingScreen.kt:159)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn = Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
            UvR31Td uvR31TdEszJ2B0a = VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
            FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(144)), sFMiYaMK94T, 6);
            AXWzg4r.osx7Pl0E(new p744yh.MY3jR(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.budget_landing_load_error_title, sFMiYaMK94T, 0), true, Gh.MY3jR.C0062MY3jR.eszJ2B0a, Integer.valueOf(net.one97.paytm.passbook.SFMiYa.placeholder_receive_money), Integer.valueOf(net.one97.paytm.passbook.Gyx10a.pb_error_title), false, net.one97.paytm.passbook.Gyx10a.budget_retry, 0), null, function0, sFMiYaMK94T, (i11 << 6) & 896, 2);
            sFMiYaMK94T.dUI84();
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.budget.presentation.ui.screens.AAnYcst
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return XbU7b.osx7Pl0E(function0, i10, (SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit oZ7qYn(Wg.AAnYcst aAnYcst, Function0 function0, Function1 function1, Function0 function2, Function0 function3, int i10, SFMiYa sFMiYa, int i11) {
        dUI84(aAnYcst, function0, function1, function2, function3, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit osx7Pl0E(Function0 function0, int i10, SFMiYa sFMiYa, int i11) {
        ivfTYNl(function0, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit q1ORKN(CategoryBudgetItem categoryBudgetItem, Function0 function0, int i10, SFMiYa sFMiYa, int i11) {
        qLLw0g(categoryBudgetItem, function0, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final void qLLw0g(final CategoryBudgetItem categoryBudgetItem, final Function0 function0, SFMiYa sFMiYa, final int i10) {
        int i11;
        String strELbhX59K;
        SFMiYa sFMiYa2;
        SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-71518147);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(categoryBudgetItem) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function0) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(-71518147, i11, -1, "net.one97.paytm.passbook.budget.presentation.ui.screens.CategoryLimitRow (BudgetLandingScreen.kt:179)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhQ1ORKN = Db8eU7XV.q1ORKN(androidx.compose.foundation.SFMiYa.zDWsfFRp(Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), false, null, null, function0, 7, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(12), 1, null);
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = mY3jR2.rjljd6i();
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYaMK94T, 48);
            int iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR3.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
            BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
            String tag = categoryBudgetItem.getTag();
            if (tag == null) {
                tag = "";
            }
            androidx.compose.ui.JQAVH jqavhIvfTYNl = CPitRVD.ivfTYNl(bcXKTU, mY3jR, 1.0f, false, 2, null);
            ZTkvew3 zTkvew3ELbhX59K = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K();
            int i12 = Kc.AAnYcst.textNeutralStrong;
            HTDmd.aXYSYCVY(tag, jqavhIvfTYNl, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i12, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3ELbhX59K, sFMiYaMK94T, 0, 0, 65528);
            Double amount = categoryBudgetItem.getAmount();
            if (amount == null || amount.doubleValue() <= 0.0d) {
                amount = null;
            }
            sFMiYaMK94T.rJCQt16(1338462895);
            if (amount == null) {
                strELbhX59K = null;
            } else {
                double dDoubleValue = amount.doubleValue();
                int i13 = net.one97.paytm.passbook.Gyx10a.budget_amount_rupees;
                String strOsx7Pl0E = net.one97.paytm.passbook.utility.NUIvmoc.osx7Pl0E(dDoubleValue);
                strELbhX59K = yse280u.JQAVH.eLbhX59K(i13, new Object[]{strOsx7Pl0E != null ? strOsx7Pl0E : ""}, sFMiYaMK94T, 0);
            }
            sFMiYaMK94T.uYRSwDm();
            if (strELbhX59K != null) {
                sFMiYaMK94T.rJCQt16(-1457163904);
                UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR2.rjljd6i(), sFMiYaMK94T, 48);
                int iEszJ2B0a2 = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR);
                Function0 function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                SFMiYa sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY2, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
                Function2 function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
                HTDmd.aXYSYCVY(strELbhX59K, null, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i12, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K(), sFMiYaMK94T, 0, 0, 65530);
                FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR, fxz8mb.GU39Hcg.qLLw0g(6)), sFMiYaMK94T, 6);
                O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.edit, sFMiYaMK94T, 0), null, Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(14)), null, null, 0.0f, CpUzy.MY3jR.aXYSYCVY(CpUzy.aXYSYCVY, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i12, sFMiYaMK94T, 0), 0, 2, null), sFMiYaMK94T, 432, 56);
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.uYRSwDm();
                sFMiYa2 = sFMiYaMK94T;
            } else {
                sFMiYaMK94T.rJCQt16(-1456384068);
                sFMiYa2 = sFMiYaMK94T;
                HTDmd.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.budget_set_now, sFMiYaMK94T, 0), null, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Bv3FS.textPrimaryMedium, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K(), sFMiYa2, 0, 0, 65530);
                sFMiYa2.uYRSwDm();
            }
            sFMiYa2.dUI84();
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.budget.presentation.ui.screens.LNd998w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return XbU7b.q1ORKN(categoryBudgetItem, function0, i10, (SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void rjljd6i(SFMiYa sFMiYa, final int i10) {
        SFMiYa sFMiYaMK94T = sFMiYa.mK94T(508143633);
        if (i10 == 0 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(508143633, i10, -1, "net.one97.paytm.passbook.budget.presentation.ui.screens.BudgetLandingShimmer (BudgetLandingScreen.kt:126)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn = Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = n1vNRFSd.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            UvR31Td uvR31TdEszJ2B0a = VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, mY3jR2.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR3.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
            O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
            FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(40)), sFMiYaMK94T, 6);
            androidx.compose.ui.JQAVH jqavhOZ7qYn2 = Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
            UvR31Td uvR31TdEszJ2B0a2 = VI3TfJlk.eszJ2B0a(n1vNRFSd.yxejkub(fxz8mb.GU39Hcg.qLLw0g(12)), mY3jR2.dUI84(), sFMiYaMK94T, 54);
            int iEszJ2B0a2 = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn2);
            Function0 function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            SFMiYa sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a2, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
            net.one97.paytm.passbook.common.compose.CPitRVD.zDWsfFRp(fxz8mb.GU39Hcg.qLLw0g(20), Wg91SLQ.rjljd6i(Wg91SLQ.dUI84(mY3jR, 0.7f), fxz8mb.GU39Hcg.qLLw0g(36)), sFMiYaMK94T, 54, 0);
            float f10 = 24;
            net.one97.paytm.passbook.common.compose.CPitRVD.zDWsfFRp(fxz8mb.GU39Hcg.qLLw0g(f10), Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(120)), sFMiYaMK94T, 54, 0);
            sFMiYaMK94T.dUI84();
            FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYaMK94T, 6);
            AfGFIA.c1pvtY(null, JQAVH.eszJ2B0a.eszJ2B0a(), sFMiYaMK94T, 48, 1);
            sFMiYaMK94T.dUI84();
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.budget.presentation.ui.screens.RFQ3AA8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return XbU7b.zPJpxWz(i10, (SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit zPJpxWz(int i10, SFMiYa sFMiYa, int i11) {
        rjljd6i(sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }
}
