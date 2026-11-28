package com.paytm.android.chat.ui.screen;

import com.paytm.android.chat.viewmodels.VPCShareSplit;
import com.paytm.network.utils.RedirectTrail;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class ZDPWXd {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function2 {
        public final /* synthetic */ Y2.XR9Xco njNibPNp;

        public AAnYcst(Y2.XR9Xco xR9Xco) {
            this.njNibPNp = xR9Xco;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1858994504, i10, -1, "com.paytm.android.chat.ui.screen.ShareSplitBillPopUp.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ShareSplitScreen.kt:247)");
            }
            sFMiYa.rJCQt16(-212673805);
            for (Pair pair : CollectionsKt.take(this.njNibPNp.eLbhX59K(), 3)) {
                androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
                androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(rfq3aa8IvfTYNl, false);
                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, mY3jR);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                if (sFMiYa.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa.rjljd6i();
                if (sFMiYa.eImdmIyv()) {
                    sFMiYa.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYa.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR2.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(30)), r11p5ikb.GU39Hcg.oZ7qYn()), androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.dUI84(), null, 2, null), sFMiYa, 0);
                String str = (String) pair.component1();
                String str2 = (String) pair.component2();
                String strGA0EO = com.paytm.android.chat.Bv3FS.gA0EO(str);
                if (strGA0EO == null) {
                    strGA0EO = "Member";
                }
                float fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(26);
                String strYeAakhkZ = p497q7.Lx1jI.yeAakhkZ(str);
                Intrinsics.checkNotNullExpressionValue(strYeAakhkZ, "getNameInitials(...)");
                com.paytm.android.chat.ui.components.chat.Bv3FS.rjljd6i(mY3jR, strGA0EO, strYeAakhkZ, str2, fQLLw0g, ((Xc.W7Cnq5) sFMiYa.gA0EO(Xc.XbU7b.uYRSwDm())).bsO5Vo(), false, sFMiYa, 24582, 64);
                sFMiYa.dUI84();
            }
            sFMiYa.uYRSwDm();
            if (this.njNibPNp.eLbhX59K().size() > 3) {
                androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
                float f10 = 30;
                androidx.compose.ui.JQAVH jqavhRjljd6i = androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(f10)), fxz8mb.GU39Hcg.qLLw0g(f10));
                float fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(2);
                androidx.compose.ui.graphics.ANa7XE.MY3jR mY3jR3 = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY;
                androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.GU39Hcg.osx7Pl0E(jqavhRjljd6i, fQLLw0g2, mY3jR3.dUI84(), r11p5ikb.GU39Hcg.oZ7qYn()), r11p5ikb.GU39Hcg.oZ7qYn()), p007a3.MY3jR.eszJ2B0a.dUI84(), null, 2, null);
                Y2.XR9Xco xR9Xco = this.njNibPNp;
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(rfq3aa8IvfTYNl2, false);
                int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYa.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhZDWsfFRp);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR4 = androidx.compose.ui.node.W7Cnq5.dUI84;
                Function0 function0EszJ2B0a2 = mY3jR4.eszJ2B0a();
                if (sFMiYa.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa.rjljd6i();
                if (sFMiYa.eImdmIyv()) {
                    sFMiYa.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYa.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn2, mY3jR4.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR4.dUI84());
                Function2 function2AXYSYCVY2 = mY3jR4.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR4.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS2 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                androidx.compose.material.HTDmd.aXYSYCVY(ku.XbU7b.ANY_NON_NULL_MARKER + (xR9Xco.eLbhX59K().size() - 3), null, mY3jR3.eszJ2B0a(), fxz8mb.XR9Xco.rjljd6i(11), null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.q1ORKN(), null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 0, 0, null, null, sFMiYa, 200064, 0, 130514);
                sFMiYa.dUI84();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends SuspendLambda implements Function2 {
        final /* synthetic */ p037b3.MY3jR $imageResult;
        final /* synthetic */ VPCShareSplit $viewModel;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LNd998w(p037b3.MY3jR mY3jR, VPCShareSplit vPCShareSplit, Continuation<? super LNd998w> continuation) {
            super(2, continuation);
            this.$imageResult = mY3jR;
            this.$viewModel = vPCShareSplit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new LNd998w(this.$imageResult, this.$viewModel, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            p037b3.MY3jR mY3jR = this.$imageResult;
            if (mY3jR instanceof b3.MY3jR.RFQ3AA8) {
                this.$viewModel.lAA5v0F((b3.MY3jR.RFQ3AA8) mY3jR);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((LNd998w) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function3 {
        public final /* synthetic */ long gmzPK;
        public final /* synthetic */ float njNibPNp;
        public final /* synthetic */ float vo5p9AUA;
        public final /* synthetic */ int zYD7SXW6;

        public MY3jR(float f10, float f11, long j10, int i10) {
            this.njNibPNp = f10;
            this.vo5p9AUA = f11;
            this.gmzPK = j10;
            this.zYD7SXW6 = i10;
        }

        public final void eszJ2B0a(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((i10 & 6) == 0) {
                i10 |= sFMiYa.mTWLV(BoxWithConstraints) ? 4 : 2;
            }
            if ((i10 & 19) == 18 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(848785500, i10, -1, "com.paytm.android.chat.ui.screen.HorizontalProgressBar.<anonymous> (ShareSplitScreen.kt:371)");
            }
            androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.ui.JQAVH.eszJ2B0a, r11p5ikb.GU39Hcg.ivfTYNl(this.njNibPNp)), this.vo5p9AUA), this.gmzPK, null, 2, null), fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(BoxWithConstraints.ivfTYNl() * this.zYD7SXW6) / 100)), sFMiYa, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((androidx.compose.foundation.layout.SFMiYa) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Function3 {
        public final /* synthetic */ Y2.XR9Xco njNibPNp;

        public RFQ3AA8(Y2.XR9Xco xR9Xco) {
            this.njNibPNp = xR9Xco;
        }

        public final void eszJ2B0a(androidx.compose.foundation.layout.Lx1jI ScreenshotBox, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(ScreenshotBox, "$this$ScreenshotBox");
            if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1997938207, i10, -1, "com.paytm.android.chat.ui.screen.ShareSplitContent.<anonymous>.<anonymous> (ShareSplitScreen.kt:105)");
            }
            ZDPWXd.yxejkub(this.njNibPNp, sFMiYa, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((androidx.compose.foundation.layout.Lx1jI) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final Unit bsO5Vo(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
        return Unit.INSTANCE;
    }

    public static final Unit c1pvtY() {
        return Unit.INSTANCE;
    }

    public static final void eImdmIyv(final VPCShareSplit viewModel, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-906377743);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(viewModel) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-906377743, i11, -1, "com.paytm.android.chat.ui.screen.ShareSplitScreen (ShareSplitScreen.kt:47)");
            }
            p037b3.HicDZW hicDZWEszJ2B0a = p037b3.JQAVH.eszJ2B0a(0L, sFMiYaMK94T, 0, 1);
            p037b3.MY3jR mY3jR = (p037b3.MY3jR) hicDZWEszJ2B0a.eLbhX59K().getValue();
            Y2.XR9Xco xR9XcoMK94T = mK94T(androidx.compose.runtime.SvaBAkIt.aXYSYCVY(viewModel.getState(), null, sFMiYaMK94T, 0, 1));
            sFMiYaMK94T.rJCQt16(5004770);
            boolean zANB31q = sFMiYaMK94T.aNB31q(viewModel);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.HQRREN
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ZDPWXd.eTQUrp(viewModel);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            Function0 function0 = (Function0) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(5004770);
            boolean zANB31q2 = sFMiYaMK94T.aNB31q(viewModel);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zANB31q2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.screen.I6nB5EO
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ZDPWXd.nyeBEo(viewModel, ((Boolean) obj).booleanValue());
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            rJCQt16(xR9XcoMK94T, hicDZWEszJ2B0a, function0, (Function1) objSgXstV2, sFMiYaMK94T, 0, 0);
            sFMiYaMK94T.rJCQt16(-1633490746);
            boolean zMTWLV = sFMiYaMK94T.mTWLV(mY3jR) | sFMiYaMK94T.aNB31q(viewModel);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (zMTWLV || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV3 = new LNd998w(mY3jR, viewModel, null);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(mY3jR, (Function2) objSgXstV3, sFMiYaMK94T, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.UWNdZ28P
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ZDPWXd.wtGiK9b(viewModel, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit eTQUrp(VPCShareSplit vPCShareSplit) {
        vPCShareSplit.mO2eijT();
        return Unit.INSTANCE;
    }

    public static final Unit jAM6dcNA(boolean z10) {
        return Unit.INSTANCE;
    }

    public static final Y2.XR9Xco mK94T(androidx.compose.runtime.QwG7ExJ qwG7ExJ) {
        return (Y2.XR9Xco) qwG7ExJ.getValue();
    }

    public static final Unit mTWLV(Y2.XR9Xco xR9Xco, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        yxejkub(xR9Xco, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit n84TFkA9(androidx.compose.runtime.FjjWA4N fjjWA4N, Function1 function1, p037b3.HicDZW hicDZW) {
        long jEszJ2B0a = com.paytm.android.chat.utils.SFMiYa.eszJ2B0a();
        if (jEszJ2B0a - ((Number) fjjWA4N.getValue()).longValue() >= 750) {
            function1.invoke(Boolean.FALSE);
            hicDZW.eszJ2B0a();
        }
        fjjWA4N.setValue(Long.valueOf(jEszJ2B0a));
        return Unit.INSTANCE;
    }

    public static final Unit nyeBEo(VPCShareSplit vPCShareSplit, boolean z10) {
        vPCShareSplit.fxjjp3L(z10);
        return Unit.INSTANCE;
    }

    public static final Unit oyaOvpOs() {
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:103:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:105:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:108:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:111:0x0326  */
    /* JADX WARN: Code duplicated, block: B:114:0x0332  */
    /* JADX WARN: Code duplicated, block: B:115:0x0336  */
    /* JADX WARN: Code duplicated, block: B:118:0x0355  */
    /* JADX WARN: Code duplicated, block: B:120:0x0363  */
    /* JADX WARN: Code duplicated, block: B:124:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:128:0x03e4  */
    /* JADX WARN: Code duplicated, block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0069  */
    /* JADX WARN: Code duplicated, block: B:39:0x006f  */
    /* JADX WARN: Code duplicated, block: B:41:0x0073  */
    /* JADX WARN: Code duplicated, block: B:43:0x007b  */
    /* JADX WARN: Code duplicated, block: B:44:0x007e  */
    /* JADX WARN: Code duplicated, block: B:48:0x0088  */
    /* JADX WARN: Code duplicated, block: B:52:0x0096  */
    /* JADX WARN: Code duplicated, block: B:54:0x009b  */
    /* JADX WARN: Code duplicated, block: B:56:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:66:0x00de  */
    /* JADX WARN: Code duplicated, block: B:69:0x0108  */
    /* JADX WARN: Code duplicated, block: B:70:0x010a  */
    /* JADX WARN: Code duplicated, block: B:73:0x0111  */
    /* JADX WARN: Code duplicated, block: B:75:0x0119  */
    /* JADX WARN: Code duplicated, block: B:78:0x0156  */
    /* JADX WARN: Code duplicated, block: B:81:0x0162  */
    /* JADX WARN: Code duplicated, block: B:82:0x0166  */
    /* JADX WARN: Code duplicated, block: B:85:0x0185  */
    /* JADX WARN: Code duplicated, block: B:87:0x0193  */
    /* JADX WARN: Code duplicated, block: B:90:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:93:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:94:0x0206  */
    /* JADX WARN: Code duplicated, block: B:96:0x0246  */
    /* JADX WARN: Code duplicated, block: B:99:0x02b7  */
    public static final void rJCQt16(final Y2.XR9Xco state, p037b3.HicDZW hicDZW, Function0 function0, Function1 function1, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        Function0 function2;
        int i13;
        final Function1 function3;
        int i14;
        int i15;
        final Function0 function4;
        androidx.compose.ui.JQAVH.MY3jR mY3jR;
        float f10;
        boolean z10;
        Object objSgXstV;
        androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2;
        int iEszJ2B0a;
        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        androidx.compose.foundation.layout.Bv3FS bv3FS;
        Object objSgXstV2;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR4;
        final androidx.compose.runtime.FjjWA4N fjjWA4N;
        Object objSgXstV3;
        boolean z11;
        boolean zANB31q;
        Object objSgXstV4;
        Object objSgXstV5;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        final Function1 function5;
        final Function0 function6;
        Object objSgXstV6;
        Object objSgXstV7;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        final p037b3.HicDZW screenshotState = hicDZW;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(screenshotState, "screenshotState");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1758452940);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(state) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(screenshotState) ? 32 : 16;
        }
        int i16 = i11 & 4;
        if (i16 == 0) {
            if ((i10 & 384) == 0) {
                function2 = function0;
                i12 |= sFMiYaMK94T.aNB31q(function2) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 != 0) {
                if ((i10 & 3072) == 0) {
                    function3 = function1;
                    if (sFMiYaMK94T.aNB31q(function3)) {
                        i14 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i14 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i12 |= i14;
                }
                i15 = i12;
                if ((i15 & 1171) == 1170 || !sFMiYaMK94T.aXYSYCVY()) {
                    if (i16 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV7 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV7 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV7 = new Function0() { // from class: com.paytm.android.chat.ui.screen.RB7yZ
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ZDPWXd.c1pvtY();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV7);
                        }
                        function4 = (Function0) objSgXstV7;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function4 = function2;
                    }
                    if (i13 != 0) {
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV6 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV6 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV6 = new Function1() { // from class: com.paytm.android.chat.ui.screen.ZT9LCB5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ZDPWXd.jAM6dcNA(((Boolean) obj).booleanValue());
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV6);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        function3 = (Function1) objSgXstV6;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1758452940, i15, -1, "com.paytm.android.chat.ui.screen.ShareSplitContent (ShareSplitScreen.kt:76)");
                    }
                    mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                    f10 = 16;
                    androidx.compose.ui.JQAVH jqavhQLLw0g = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(32));
                    sFMiYaMK94T.rJCQt16(5004770);
                    if ((i15 & 896) == 256) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.LDeUE
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ZDPWXd.rtsRj(function4);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhQ1ORKN = com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(jqavhQLLw0g, false, null, (Function0) objSgXstV, 3, null);
                    mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN);
                    mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR3.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR3.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
                    function2AXYSYCVY = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
                    bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    mY3jR4 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV2 == mY3jR4.eszJ2B0a()) {
                        objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(0L, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    if (state.zPJpxWz()) {
                        sFMiYaMK94T.rJCQt16(-626414508);
                        androidx.compose.material.TPlO3.aXYSYCVY(bv3FS.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(30)), mY3jR2.ivfTYNl()), p007a3.MY3jR.eszJ2B0a.osx7Pl0E(), 0.0f, 0L, 0, sFMiYaMK94T, 48, 28);
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        sFMiYaMK94T.rJCQt16(-626129773);
                        androidx.compose.ui.JQAVH jqavhETQUrp = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), null, false, 3, null);
                        p007a3.MY3jR mY3jR5 = p007a3.MY3jR.eszJ2B0a;
                        androidx.compose.ui.JQAVH jqavhDUI84 = bv3FS.dUI84(androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhETQUrp, mY3jR5.oZ7qYn(), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10))), mY3jR2.ivfTYNl());
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV3 == mY3jR4.eszJ2B0a()) {
                            objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.AX5tPR
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ZDPWXd.oyaOvpOs();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        p037b3.GU39Hcg.osx7Pl0E(com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(jqavhDUI84, false, null, (Function0) objSgXstV3, 3, null), screenshotState, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1997938207, true, new RFQ3AA8(state), sFMiYaMK94T, 54), sFMiYaMK94T, (i15 & 112) | 384, 0);
                        screenshotState = screenshotState;
                        androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(bv3FS.dUI84(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), null, false, 3, null), mY3jR2.aXYSYCVY()), mY3jR5.oZ7qYn(), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(8)));
                        boolean zQLLw0g = state.qLLw0g();
                        sFMiYaMK94T.rJCQt16(-1746271574);
                        if ((i15 & 7168) == 2048) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        zANB31q = sFMiYaMK94T.aNB31q(screenshotState) | z11;
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (zANB31q || objSgXstV4 == mY3jR4.eszJ2B0a()) {
                            objSgXstV4 = new Function0() { // from class: com.paytm.android.chat.ui.screen.F0vTb
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ZDPWXd.n84TFkA9(fjjWA4N, function3, screenshotState);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhELbhX59K, zQLLw0g, null, null, (Function0) objSgXstV4, 6, null);
                        sFMiYaMK94T.rJCQt16(1849434622);
                        objSgXstV5 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV5 == mY3jR4.eszJ2B0a()) {
                            objSgXstV5 = new Function1() { // from class: com.paytm.android.chat.ui.screen.JdrFMi
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ZDPWXd.bsO5Vo((androidx.compose.ui.semantics.XR9Xco) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV5);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp, false, (Function1) objSgXstV5, 1, null);
                        androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                        iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp2);
                        function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn2, mY3jR3.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
                        function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                        if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
                        androidx.compose.material.HTDmd.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_share_split_bill, sFMiYaMK94T, 0), androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(mY3jR, 0.0f, fxz8mb.GU39Hcg.qLLw0g(14), 1, null), androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.dUI84(), fxz8mb.XR9Xco.rjljd6i(16), null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.q1ORKN(), null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, 200112, 0, 130512);
                        sFMiYaMK94T = sFMiYaMK94T;
                        sFMiYaMK94T.dUI84();
                        sFMiYaMK94T.uYRSwDm();
                    }
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function5 = function3;
                    function6 = function4;
                } else {
                    sFMiYaMK94T.qLLw0g();
                    function6 = function2;
                    function5 = function3;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.Wn5N6LvC
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ZDPWXd.sMxPLer(state, screenshotState, function6, function5, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 3072;
            function3 = function1;
            i15 = i12;
            if ((i15 & 1171) == 1170) {
                if (i16 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV7 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV7 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV7 = new Function0() { // from class: com.paytm.android.chat.ui.screen.RB7yZ
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ZDPWXd.c1pvtY();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV7);
                    }
                    function4 = (Function0) objSgXstV7;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function4 = function2;
                }
                if (i13 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV6 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV6 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV6 = new Function1() { // from class: com.paytm.android.chat.ui.screen.ZT9LCB5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ZDPWXd.jAM6dcNA(((Boolean) obj).booleanValue());
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV6);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function3 = (Function1) objSgXstV6;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1758452940, i15, -1, "com.paytm.android.chat.ui.screen.ShareSplitContent (ShareSplitScreen.kt:76)");
                }
                mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                f10 = 16;
                androidx.compose.ui.JQAVH jqavhQLLw0g2 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(32));
                sFMiYaMK94T.rJCQt16(5004770);
                if ((i15 & 896) == 256) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z10) {
                    objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.LDeUE
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ZDPWXd.rtsRj(function4);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.LDeUE
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ZDPWXd.rtsRj(function4);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhQ1ORKN2 = com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(jqavhQLLw0g2, false, null, (Function0) objSgXstV, 3, null);
                mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN2);
                mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR3.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn3, mY3jR3.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR3.dUI84());
                function2AXYSYCVY = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR3.osx7Pl0E());
                bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                mY3jR4 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV2 == mY3jR4.eszJ2B0a()) {
                    objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(0L, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                if (state.zPJpxWz()) {
                    sFMiYaMK94T.rJCQt16(-626414508);
                    androidx.compose.material.TPlO3.aXYSYCVY(bv3FS.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(30)), mY3jR2.ivfTYNl()), p007a3.MY3jR.eszJ2B0a.osx7Pl0E(), 0.0f, 0L, 0, sFMiYaMK94T, 48, 28);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(-626129773);
                    androidx.compose.ui.JQAVH jqavhETQUrp2 = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), null, false, 3, null);
                    p007a3.MY3jR mY3jR6 = p007a3.MY3jR.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhDUI85 = bv3FS.dUI84(androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhETQUrp2, mY3jR6.oZ7qYn(), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10))), mY3jR2.ivfTYNl());
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == mY3jR4.eszJ2B0a()) {
                        objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.AX5tPR
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ZDPWXd.oyaOvpOs();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    p037b3.GU39Hcg.osx7Pl0E(com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(jqavhDUI85, false, null, (Function0) objSgXstV3, 3, null), screenshotState, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1997938207, true, new RFQ3AA8(state), sFMiYaMK94T, 54), sFMiYaMK94T, (i15 & 112) | 384, 0);
                    screenshotState = screenshotState;
                    androidx.compose.ui.JQAVH jqavhELbhX59K2 = androidx.compose.foundation.N1vNRFSd.eLbhX59K(bv3FS.dUI84(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), null, false, 3, null), mY3jR2.aXYSYCVY()), mY3jR6.oZ7qYn(), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(8)));
                    boolean zQLLw0g2 = state.qLLw0g();
                    sFMiYaMK94T.rJCQt16(-1746271574);
                    if ((i15 & 7168) == 2048) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zANB31q = sFMiYaMK94T.aNB31q(screenshotState) | z11;
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (zANB31q) {
                        objSgXstV4 = new Function0() { // from class: com.paytm.android.chat.ui.screen.F0vTb
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ZDPWXd.n84TFkA9(fjjWA4N, function3, screenshotState);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    } else {
                        objSgXstV4 = new Function0() { // from class: com.paytm.android.chat.ui.screen.F0vTb
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ZDPWXd.n84TFkA9(fjjWA4N, function3, screenshotState);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp3 = androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhELbhX59K2, zQLLw0g2, null, null, (Function0) objSgXstV4, 6, null);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV5 == mY3jR4.eszJ2B0a()) {
                        objSgXstV5 = new Function1() { // from class: com.paytm.android.chat.ui.screen.JdrFMi
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ZDPWXd.bsO5Vo((androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp4 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp3, false, (Function1) objSgXstV5, 1, null);
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn4 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp4);
                    function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn4, mY3jR3.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp4, mY3jR3.dUI84());
                    function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E4, mY3jR3.osx7Pl0E());
                    androidx.compose.material.HTDmd.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_share_split_bill, sFMiYaMK94T, 0), androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(mY3jR, 0.0f, fxz8mb.GU39Hcg.qLLw0g(14), 1, null), androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.dUI84(), fxz8mb.XR9Xco.rjljd6i(16), null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.q1ORKN(), null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, 200112, 0, 130512);
                    sFMiYaMK94T = sFMiYaMK94T;
                    sFMiYaMK94T.dUI84();
                    sFMiYaMK94T.uYRSwDm();
                }
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function5 = function3;
                function6 = function4;
            } else {
                if (i16 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV7 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV7 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV7 = new Function0() { // from class: com.paytm.android.chat.ui.screen.RB7yZ
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ZDPWXd.c1pvtY();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV7);
                    }
                    function4 = (Function0) objSgXstV7;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function4 = function2;
                }
                if (i13 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV6 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV6 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV6 = new Function1() { // from class: com.paytm.android.chat.ui.screen.ZT9LCB5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ZDPWXd.jAM6dcNA(((Boolean) obj).booleanValue());
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV6);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function3 = (Function1) objSgXstV6;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1758452940, i15, -1, "com.paytm.android.chat.ui.screen.ShareSplitContent (ShareSplitScreen.kt:76)");
                }
                mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                f10 = 16;
                androidx.compose.ui.JQAVH jqavhQLLw0g3 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(32));
                sFMiYaMK94T.rJCQt16(5004770);
                if ((i15 & 896) == 256) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z10) {
                    objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.LDeUE
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ZDPWXd.rtsRj(function4);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.LDeUE
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ZDPWXd.rtsRj(function4);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhQ1ORKN3 = com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(jqavhQLLw0g3, false, null, (Function0) objSgXstV, 3, null);
                mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn5 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN3);
                mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR3.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn5, mY3jR3.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR3.dUI84());
                function2AXYSYCVY = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR3.osx7Pl0E());
                bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                mY3jR4 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV2 == mY3jR4.eszJ2B0a()) {
                    objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(0L, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                if (state.zPJpxWz()) {
                    sFMiYaMK94T.rJCQt16(-626414508);
                    androidx.compose.material.TPlO3.aXYSYCVY(bv3FS.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(30)), mY3jR2.ivfTYNl()), p007a3.MY3jR.eszJ2B0a.osx7Pl0E(), 0.0f, 0L, 0, sFMiYaMK94T, 48, 28);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(-626129773);
                    androidx.compose.ui.JQAVH jqavhETQUrp3 = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), null, false, 3, null);
                    p007a3.MY3jR mY3jR7 = p007a3.MY3jR.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhDUI86 = bv3FS.dUI84(androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhETQUrp3, mY3jR7.oZ7qYn(), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10))), mY3jR2.ivfTYNl());
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == mY3jR4.eszJ2B0a()) {
                        objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.AX5tPR
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ZDPWXd.oyaOvpOs();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    p037b3.GU39Hcg.osx7Pl0E(com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(jqavhDUI86, false, null, (Function0) objSgXstV3, 3, null), screenshotState, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1997938207, true, new RFQ3AA8(state), sFMiYaMK94T, 54), sFMiYaMK94T, (i15 & 112) | 384, 0);
                    screenshotState = screenshotState;
                    androidx.compose.ui.JQAVH jqavhELbhX59K3 = androidx.compose.foundation.N1vNRFSd.eLbhX59K(bv3FS.dUI84(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), null, false, 3, null), mY3jR2.aXYSYCVY()), mY3jR7.oZ7qYn(), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(8)));
                    boolean zQLLw0g3 = state.qLLw0g();
                    sFMiYaMK94T.rJCQt16(-1746271574);
                    if ((i15 & 7168) == 2048) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zANB31q = sFMiYaMK94T.aNB31q(screenshotState) | z11;
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (zANB31q) {
                        objSgXstV4 = new Function0() { // from class: com.paytm.android.chat.ui.screen.F0vTb
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ZDPWXd.n84TFkA9(fjjWA4N, function3, screenshotState);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    } else {
                        objSgXstV4 = new Function0() { // from class: com.paytm.android.chat.ui.screen.F0vTb
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ZDPWXd.n84TFkA9(fjjWA4N, function3, screenshotState);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp5 = androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhELbhX59K3, zQLLw0g3, null, null, (Function0) objSgXstV4, 6, null);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV5 == mY3jR4.eszJ2B0a()) {
                        objSgXstV5 = new Function1() { // from class: com.paytm.android.chat.ui.screen.JdrFMi
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ZDPWXd.bsO5Vo((androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp6 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp5, false, (Function1) objSgXstV5, 1, null);
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn6 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp6);
                    function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn6, mY3jR3.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp6, mY3jR3.dUI84());
                    function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E6, mY3jR3.osx7Pl0E());
                    androidx.compose.material.HTDmd.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_share_split_bill, sFMiYaMK94T, 0), androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(mY3jR, 0.0f, fxz8mb.GU39Hcg.qLLw0g(14), 1, null), androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.dUI84(), fxz8mb.XR9Xco.rjljd6i(16), null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.q1ORKN(), null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, 200112, 0, 130512);
                    sFMiYaMK94T = sFMiYaMK94T;
                    sFMiYaMK94T.dUI84();
                    sFMiYaMK94T.uYRSwDm();
                }
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function5 = function3;
                function6 = function4;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.Wn5N6LvC
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ZDPWXd.sMxPLer(state, screenshotState, function6, function5, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 384;
        function2 = function0;
        i13 = i11 & 8;
        if (i13 != 0) {
            if ((i10 & 3072) == 0) {
                function3 = function1;
                if (sFMiYaMK94T.aNB31q(function3)) {
                    i14 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i14 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i14;
            }
            i15 = i12;
            if ((i15 & 1171) == 1170) {
                if (i16 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV7 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV7 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV7 = new Function0() { // from class: com.paytm.android.chat.ui.screen.RB7yZ
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ZDPWXd.c1pvtY();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV7);
                    }
                    function4 = (Function0) objSgXstV7;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function4 = function2;
                }
                if (i13 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV6 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV6 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV6 = new Function1() { // from class: com.paytm.android.chat.ui.screen.ZT9LCB5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ZDPWXd.jAM6dcNA(((Boolean) obj).booleanValue());
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV6);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function3 = (Function1) objSgXstV6;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1758452940, i15, -1, "com.paytm.android.chat.ui.screen.ShareSplitContent (ShareSplitScreen.kt:76)");
                }
                mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                f10 = 16;
                androidx.compose.ui.JQAVH jqavhQLLw0g4 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(32));
                sFMiYaMK94T.rJCQt16(5004770);
                if ((i15 & 896) == 256) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z10) {
                    objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.LDeUE
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ZDPWXd.rtsRj(function4);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.LDeUE
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ZDPWXd.rtsRj(function4);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhQ1ORKN4 = com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(jqavhQLLw0g4, false, null, (Function0) objSgXstV, 3, null);
                mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn7 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN4);
                mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR3.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn7, mY3jR3.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp7, mY3jR3.dUI84());
                function2AXYSYCVY = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E7, mY3jR3.osx7Pl0E());
                bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                mY3jR4 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV2 == mY3jR4.eszJ2B0a()) {
                    objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(0L, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                if (state.zPJpxWz()) {
                    sFMiYaMK94T.rJCQt16(-626414508);
                    androidx.compose.material.TPlO3.aXYSYCVY(bv3FS.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(30)), mY3jR2.ivfTYNl()), p007a3.MY3jR.eszJ2B0a.osx7Pl0E(), 0.0f, 0L, 0, sFMiYaMK94T, 48, 28);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(-626129773);
                    androidx.compose.ui.JQAVH jqavhETQUrp4 = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), null, false, 3, null);
                    p007a3.MY3jR mY3jR8 = p007a3.MY3jR.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhDUI87 = bv3FS.dUI84(androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhETQUrp4, mY3jR8.oZ7qYn(), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10))), mY3jR2.ivfTYNl());
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == mY3jR4.eszJ2B0a()) {
                        objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.AX5tPR
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ZDPWXd.oyaOvpOs();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    p037b3.GU39Hcg.osx7Pl0E(com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(jqavhDUI87, false, null, (Function0) objSgXstV3, 3, null), screenshotState, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1997938207, true, new RFQ3AA8(state), sFMiYaMK94T, 54), sFMiYaMK94T, (i15 & 112) | 384, 0);
                    screenshotState = screenshotState;
                    androidx.compose.ui.JQAVH jqavhELbhX59K4 = androidx.compose.foundation.N1vNRFSd.eLbhX59K(bv3FS.dUI84(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), null, false, 3, null), mY3jR2.aXYSYCVY()), mY3jR8.oZ7qYn(), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(8)));
                    boolean zQLLw0g4 = state.qLLw0g();
                    sFMiYaMK94T.rJCQt16(-1746271574);
                    if ((i15 & 7168) == 2048) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zANB31q = sFMiYaMK94T.aNB31q(screenshotState) | z11;
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (zANB31q) {
                        objSgXstV4 = new Function0() { // from class: com.paytm.android.chat.ui.screen.F0vTb
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ZDPWXd.n84TFkA9(fjjWA4N, function3, screenshotState);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    } else {
                        objSgXstV4 = new Function0() { // from class: com.paytm.android.chat.ui.screen.F0vTb
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ZDPWXd.n84TFkA9(fjjWA4N, function3, screenshotState);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp7 = androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhELbhX59K4, zQLLw0g4, null, null, (Function0) objSgXstV4, 6, null);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV5 == mY3jR4.eszJ2B0a()) {
                        objSgXstV5 = new Function1() { // from class: com.paytm.android.chat.ui.screen.JdrFMi
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ZDPWXd.bsO5Vo((androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp8 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp7, false, (Function1) objSgXstV5, 1, null);
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn8 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp8 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E8 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp8);
                    function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn8, mY3jR3.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp8, mY3jR3.dUI84());
                    function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E8, mY3jR3.osx7Pl0E());
                    androidx.compose.material.HTDmd.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_share_split_bill, sFMiYaMK94T, 0), androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(mY3jR, 0.0f, fxz8mb.GU39Hcg.qLLw0g(14), 1, null), androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.dUI84(), fxz8mb.XR9Xco.rjljd6i(16), null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.q1ORKN(), null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, 200112, 0, 130512);
                    sFMiYaMK94T = sFMiYaMK94T;
                    sFMiYaMK94T.dUI84();
                    sFMiYaMK94T.uYRSwDm();
                }
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function5 = function3;
                function6 = function4;
            } else {
                if (i16 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV7 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV7 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV7 = new Function0() { // from class: com.paytm.android.chat.ui.screen.RB7yZ
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ZDPWXd.c1pvtY();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV7);
                    }
                    function4 = (Function0) objSgXstV7;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function4 = function2;
                }
                if (i13 != 0) {
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV6 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV6 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV6 = new Function1() { // from class: com.paytm.android.chat.ui.screen.ZT9LCB5
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ZDPWXd.jAM6dcNA(((Boolean) obj).booleanValue());
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV6);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    function3 = (Function1) objSgXstV6;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1758452940, i15, -1, "com.paytm.android.chat.ui.screen.ShareSplitContent (ShareSplitScreen.kt:76)");
                }
                mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                f10 = 16;
                androidx.compose.ui.JQAVH jqavhQLLw0g5 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(32));
                sFMiYaMK94T.rJCQt16(5004770);
                if ((i15 & 896) == 256) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z10) {
                    objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.LDeUE
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ZDPWXd.rtsRj(function4);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.LDeUE
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ZDPWXd.rtsRj(function4);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhQ1ORKN5 = com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(jqavhQLLw0g5, false, null, (Function0) objSgXstV, 3, null);
                mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn9 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp9 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E9 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN5);
                mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR3.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn9, mY3jR3.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp9, mY3jR3.dUI84());
                function2AXYSYCVY = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E9, mY3jR3.osx7Pl0E());
                bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                mY3jR4 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV2 == mY3jR4.eszJ2B0a()) {
                    objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(0L, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                if (state.zPJpxWz()) {
                    sFMiYaMK94T.rJCQt16(-626414508);
                    androidx.compose.material.TPlO3.aXYSYCVY(bv3FS.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(30)), mY3jR2.ivfTYNl()), p007a3.MY3jR.eszJ2B0a.osx7Pl0E(), 0.0f, 0L, 0, sFMiYaMK94T, 48, 28);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(-626129773);
                    androidx.compose.ui.JQAVH jqavhETQUrp5 = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), null, false, 3, null);
                    p007a3.MY3jR mY3jR9 = p007a3.MY3jR.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhDUI88 = bv3FS.dUI84(androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhETQUrp5, mY3jR9.oZ7qYn(), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10))), mY3jR2.ivfTYNl());
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == mY3jR4.eszJ2B0a()) {
                        objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.AX5tPR
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ZDPWXd.oyaOvpOs();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    p037b3.GU39Hcg.osx7Pl0E(com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(jqavhDUI88, false, null, (Function0) objSgXstV3, 3, null), screenshotState, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1997938207, true, new RFQ3AA8(state), sFMiYaMK94T, 54), sFMiYaMK94T, (i15 & 112) | 384, 0);
                    screenshotState = screenshotState;
                    androidx.compose.ui.JQAVH jqavhELbhX59K5 = androidx.compose.foundation.N1vNRFSd.eLbhX59K(bv3FS.dUI84(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), null, false, 3, null), mY3jR2.aXYSYCVY()), mY3jR9.oZ7qYn(), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(8)));
                    boolean zQLLw0g5 = state.qLLw0g();
                    sFMiYaMK94T.rJCQt16(-1746271574);
                    if ((i15 & 7168) == 2048) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zANB31q = sFMiYaMK94T.aNB31q(screenshotState) | z11;
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (zANB31q) {
                        objSgXstV4 = new Function0() { // from class: com.paytm.android.chat.ui.screen.F0vTb
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ZDPWXd.n84TFkA9(fjjWA4N, function3, screenshotState);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    } else {
                        objSgXstV4 = new Function0() { // from class: com.paytm.android.chat.ui.screen.F0vTb
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ZDPWXd.n84TFkA9(fjjWA4N, function3, screenshotState);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp9 = androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhELbhX59K5, zQLLw0g5, null, null, (Function0) objSgXstV4, 6, null);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV5 == mY3jR4.eszJ2B0a()) {
                        objSgXstV5 = new Function1() { // from class: com.paytm.android.chat.ui.screen.JdrFMi
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ZDPWXd.bsO5Vo((androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp10 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp9, false, (Function1) objSgXstV5, 1, null);
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn10 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp10 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E10 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp10);
                    function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn10, mY3jR3.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp10, mY3jR3.dUI84());
                    function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E10, mY3jR3.osx7Pl0E());
                    androidx.compose.material.HTDmd.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_share_split_bill, sFMiYaMK94T, 0), androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(mY3jR, 0.0f, fxz8mb.GU39Hcg.qLLw0g(14), 1, null), androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.dUI84(), fxz8mb.XR9Xco.rjljd6i(16), null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.q1ORKN(), null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, 200112, 0, 130512);
                    sFMiYaMK94T = sFMiYaMK94T;
                    sFMiYaMK94T.dUI84();
                    sFMiYaMK94T.uYRSwDm();
                }
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function5 = function3;
                function6 = function4;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.Wn5N6LvC
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ZDPWXd.sMxPLer(state, screenshotState, function6, function5, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 3072;
        function3 = function1;
        i15 = i12;
        if ((i15 & 1171) == 1170) {
            if (i16 != 0) {
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV7 = sFMiYaMK94T.sgXstV();
                if (objSgXstV7 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV7 = new Function0() { // from class: com.paytm.android.chat.ui.screen.RB7yZ
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ZDPWXd.c1pvtY();
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                }
                function4 = (Function0) objSgXstV7;
                sFMiYaMK94T.uYRSwDm();
            } else {
                function4 = function2;
            }
            if (i13 != 0) {
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV6 = sFMiYaMK94T.sgXstV();
                if (objSgXstV6 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV6 = new Function1() { // from class: com.paytm.android.chat.ui.screen.ZT9LCB5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ZDPWXd.jAM6dcNA(((Boolean) obj).booleanValue());
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                }
                sFMiYaMK94T.uYRSwDm();
                function3 = (Function1) objSgXstV6;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1758452940, i15, -1, "com.paytm.android.chat.ui.screen.ShareSplitContent (ShareSplitScreen.kt:76)");
            }
            mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            f10 = 16;
            androidx.compose.ui.JQAVH jqavhQLLw0g6 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(32));
            sFMiYaMK94T.rJCQt16(5004770);
            if ((i15 & 896) == 256) {
                z10 = true;
            } else {
                z10 = false;
            }
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z10) {
                objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.LDeUE
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ZDPWXd.rtsRj(function4);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.LDeUE
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ZDPWXd.rtsRj(function4);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhQ1ORKN6 = com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(jqavhQLLw0g6, false, null, (Function0) objSgXstV, 3, null);
            mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn11 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp11 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E11 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN6);
            mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn11, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp11, mY3jR3.dUI84());
            function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E11, mY3jR3.osx7Pl0E());
            bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(1849434622);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            mY3jR4 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV2 == mY3jR4.eszJ2B0a()) {
                objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(0L, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            if (state.zPJpxWz()) {
                sFMiYaMK94T.rJCQt16(-626414508);
                androidx.compose.material.TPlO3.aXYSYCVY(bv3FS.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(30)), mY3jR2.ivfTYNl()), p007a3.MY3jR.eszJ2B0a.osx7Pl0E(), 0.0f, 0L, 0, sFMiYaMK94T, 48, 28);
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(-626129773);
                androidx.compose.ui.JQAVH jqavhETQUrp6 = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), null, false, 3, null);
                p007a3.MY3jR mY3jR10 = p007a3.MY3jR.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhDUI89 = bv3FS.dUI84(androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhETQUrp6, mY3jR10.oZ7qYn(), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10))), mY3jR2.ivfTYNl());
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR4.eszJ2B0a()) {
                    objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.AX5tPR
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ZDPWXd.oyaOvpOs();
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                p037b3.GU39Hcg.osx7Pl0E(com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(jqavhDUI89, false, null, (Function0) objSgXstV3, 3, null), screenshotState, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1997938207, true, new RFQ3AA8(state), sFMiYaMK94T, 54), sFMiYaMK94T, (i15 & 112) | 384, 0);
                screenshotState = screenshotState;
                androidx.compose.ui.JQAVH jqavhELbhX59K6 = androidx.compose.foundation.N1vNRFSd.eLbhX59K(bv3FS.dUI84(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), null, false, 3, null), mY3jR2.aXYSYCVY()), mY3jR10.oZ7qYn(), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(8)));
                boolean zQLLw0g6 = state.qLLw0g();
                sFMiYaMK94T.rJCQt16(-1746271574);
                if ((i15 & 7168) == 2048) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zANB31q = sFMiYaMK94T.aNB31q(screenshotState) | z11;
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (zANB31q) {
                    objSgXstV4 = new Function0() { // from class: com.paytm.android.chat.ui.screen.F0vTb
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ZDPWXd.n84TFkA9(fjjWA4N, function3, screenshotState);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                } else {
                    objSgXstV4 = new Function0() { // from class: com.paytm.android.chat.ui.screen.F0vTb
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ZDPWXd.n84TFkA9(fjjWA4N, function3, screenshotState);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp11 = androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhELbhX59K6, zQLLw0g6, null, null, (Function0) objSgXstV4, 6, null);
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (objSgXstV5 == mY3jR4.eszJ2B0a()) {
                    objSgXstV5 = new Function1() { // from class: com.paytm.android.chat.ui.screen.JdrFMi
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ZDPWXd.bsO5Vo((androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp12 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp11, false, (Function1) objSgXstV5, 1, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn12 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp12 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E12 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp12);
                function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn12, mY3jR3.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp12, mY3jR3.dUI84());
                function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E12, mY3jR3.osx7Pl0E());
                androidx.compose.material.HTDmd.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_share_split_bill, sFMiYaMK94T, 0), androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(mY3jR, 0.0f, fxz8mb.GU39Hcg.qLLw0g(14), 1, null), androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.dUI84(), fxz8mb.XR9Xco.rjljd6i(16), null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.q1ORKN(), null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, 200112, 0, 130512);
                sFMiYaMK94T = sFMiYaMK94T;
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.uYRSwDm();
            }
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            function5 = function3;
            function6 = function4;
        } else {
            if (i16 != 0) {
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV7 = sFMiYaMK94T.sgXstV();
                if (objSgXstV7 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV7 = new Function0() { // from class: com.paytm.android.chat.ui.screen.RB7yZ
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ZDPWXd.c1pvtY();
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                }
                function4 = (Function0) objSgXstV7;
                sFMiYaMK94T.uYRSwDm();
            } else {
                function4 = function2;
            }
            if (i13 != 0) {
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV6 = sFMiYaMK94T.sgXstV();
                if (objSgXstV6 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV6 = new Function1() { // from class: com.paytm.android.chat.ui.screen.ZT9LCB5
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ZDPWXd.jAM6dcNA(((Boolean) obj).booleanValue());
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                }
                sFMiYaMK94T.uYRSwDm();
                function3 = (Function1) objSgXstV6;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1758452940, i15, -1, "com.paytm.android.chat.ui.screen.ShareSplitContent (ShareSplitScreen.kt:76)");
            }
            mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            f10 = 16;
            androidx.compose.ui.JQAVH jqavhQLLw0g7 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(32));
            sFMiYaMK94T.rJCQt16(5004770);
            if ((i15 & 896) == 256) {
                z10 = true;
            } else {
                z10 = false;
            }
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z10) {
                objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.LDeUE
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ZDPWXd.rtsRj(function4);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.screen.LDeUE
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ZDPWXd.rtsRj(function4);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhQ1ORKN7 = com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(jqavhQLLw0g7, false, null, (Function0) objSgXstV, 3, null);
            mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn13 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp13 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E13 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN7);
            mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn13, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp13, mY3jR3.dUI84());
            function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E13, mY3jR3.osx7Pl0E());
            bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(1849434622);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            mY3jR4 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV2 == mY3jR4.eszJ2B0a()) {
                objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(0L, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            if (state.zPJpxWz()) {
                sFMiYaMK94T.rJCQt16(-626414508);
                androidx.compose.material.TPlO3.aXYSYCVY(bv3FS.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(30)), mY3jR2.ivfTYNl()), p007a3.MY3jR.eszJ2B0a.osx7Pl0E(), 0.0f, 0L, 0, sFMiYaMK94T, 48, 28);
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(-626129773);
                androidx.compose.ui.JQAVH jqavhETQUrp7 = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), null, false, 3, null);
                p007a3.MY3jR mY3jR11 = p007a3.MY3jR.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhDUI810 = bv3FS.dUI84(androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhETQUrp7, mY3jR11.oZ7qYn(), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10))), mY3jR2.ivfTYNl());
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR4.eszJ2B0a()) {
                    objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.screen.AX5tPR
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ZDPWXd.oyaOvpOs();
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                p037b3.GU39Hcg.osx7Pl0E(com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(jqavhDUI810, false, null, (Function0) objSgXstV3, 3, null), screenshotState, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1997938207, true, new RFQ3AA8(state), sFMiYaMK94T, 54), sFMiYaMK94T, (i15 & 112) | 384, 0);
                screenshotState = screenshotState;
                androidx.compose.ui.JQAVH jqavhELbhX59K7 = androidx.compose.foundation.N1vNRFSd.eLbhX59K(bv3FS.dUI84(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), null, false, 3, null), mY3jR2.aXYSYCVY()), mY3jR11.oZ7qYn(), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(8)));
                boolean zQLLw0g7 = state.qLLw0g();
                sFMiYaMK94T.rJCQt16(-1746271574);
                if ((i15 & 7168) == 2048) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                zANB31q = sFMiYaMK94T.aNB31q(screenshotState) | z11;
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (zANB31q) {
                    objSgXstV4 = new Function0() { // from class: com.paytm.android.chat.ui.screen.F0vTb
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ZDPWXd.n84TFkA9(fjjWA4N, function3, screenshotState);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                } else {
                    objSgXstV4 = new Function0() { // from class: com.paytm.android.chat.ui.screen.F0vTb
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ZDPWXd.n84TFkA9(fjjWA4N, function3, screenshotState);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp13 = androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhELbhX59K7, zQLLw0g7, null, null, (Function0) objSgXstV4, 6, null);
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (objSgXstV5 == mY3jR4.eszJ2B0a()) {
                    objSgXstV5 = new Function1() { // from class: com.paytm.android.chat.ui.screen.JdrFMi
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ZDPWXd.bsO5Vo((androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp14 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp13, false, (Function1) objSgXstV5, 1, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn14 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp14 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E14 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp14);
                function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn14, mY3jR3.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp14, mY3jR3.dUI84());
                function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E14, mY3jR3.osx7Pl0E());
                androidx.compose.material.HTDmd.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_share_split_bill, sFMiYaMK94T, 0), androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(mY3jR, 0.0f, fxz8mb.GU39Hcg.qLLw0g(14), 1, null), androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.dUI84(), fxz8mb.XR9Xco.rjljd6i(16), null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.q1ORKN(), null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, 200112, 0, 130512);
                sFMiYaMK94T = sFMiYaMK94T;
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.uYRSwDm();
            }
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            function5 = function3;
            function6 = function4;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.Wn5N6LvC
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ZDPWXd.sMxPLer(state, screenshotState, function6, function5, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit rtsRj(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit sMxPLer(Y2.XR9Xco xR9Xco, p037b3.HicDZW hicDZW, Function0 function0, Function1 function1, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        rJCQt16(xR9Xco, hicDZW, function0, function1, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final void uTIfLNK0(final androidx.compose.ui.JQAVH modifier, final int i10, final long j10, final long j11, final float f10, final float f11, androidx.compose.runtime.SFMiYa sFMiYa, final int i11) {
        int i12;
        int i13;
        long j12;
        float f12;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(734033542);
        if ((i11 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(modifier) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 = i10;
            i12 |= sFMiYaMK94T.n84TFkA9(i13) ? 32 : 16;
        } else {
            i13 = i10;
        }
        if ((i11 & 384) == 0) {
            i12 |= sFMiYaMK94T.bsO5Vo(j10) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            j12 = j11;
            i12 |= sFMiYaMK94T.bsO5Vo(j12) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        } else {
            j12 = j11;
        }
        if ((i11 & 24576) == 0) {
            i12 |= sFMiYaMK94T.oyaOvpOs(f10) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((196608 & i11) == 0) {
            f12 = f11;
            i12 |= sFMiYaMK94T.oyaOvpOs(f12) ? 131072 : 65536;
        } else {
            f12 = f11;
        }
        if ((74899 & i12) == 74898 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(734033542, i12, -1, "com.paytm.android.chat.ui.screen.HorizontalProgressBar (ShareSplitScreen.kt:359)");
            }
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.GU39Hcg.osx7Pl0E(modifier, fxz8mb.GU39Hcg.qLLw0g(2), p007a3.MY3jR.eszJ2B0a.eLbhX59K(), r11p5ikb.GU39Hcg.ivfTYNl(f12)), r11p5ikb.GU39Hcg.ivfTYNl(f12)), j10, null, 2, null), f10), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(848785500, true, new MY3jR(f11, f10, j12, i13), sFMiYaMK94T, 54), sFMiYa2, 3072, 6);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.QYn9P
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ZDPWXd.uYRSwDm(modifier, i10, j10, j11, f10, f11, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit uYRSwDm(androidx.compose.ui.JQAVH jqavh, int i10, long j10, long j11, float f10, float f11, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        uTIfLNK0(jqavh, i10, j10, j11, f10, f11, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i11 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit wtGiK9b(VPCShareSplit vPCShareSplit, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        eImdmIyv(vPCShareSplit, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.compose.ui.RFQ3AA8, androidx.compose.ui.RFQ3AA8$RFQ3AA8, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v11 */
    public static final void yxejkub(final Y2.XR9Xco xR9Xco, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        float f10;
        int i12;
        int i13;
        androidx.compose.ui.JQAVH.MY3jR mY3jR;
        androidx.compose.ui.JQAVH.MY3jR mY3jR2;
        ?? r10;
        ?? r11;
        float f11;
        Y2.XR9Xco xR9Xco2;
        androidx.compose.ui.JQAVH.MY3jR mY3jR3;
        String strELbhX59K;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1394069480);
        if ((i10 & 6) == 0) {
            i11 = i10 | (sFMiYaMK94T.mTWLV(xR9Xco) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1394069480, i11, -1, "com.paytm.android.chat.ui.screen.ShareSplitBillPopUp (ShareSplitScreen.kt:145)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = n1vNRFSd.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR5 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, mY3jR5.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR4);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR6 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR6.eszJ2B0a();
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR6.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR6.dUI84());
            Function2 function2AXYSYCVY = mY3jR6.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR6.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            float f12 = 8;
            androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(f12), fxz8mb.GU39Hcg.qLLw0g(f12), fxz8mb.GU39Hcg.qLLw0g(f12), 0.0f, 8, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR5.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm);
            Function0 function0EszJ2B0a2 = mY3jR6.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a2, mY3jR6.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR6.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR6.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR6.osx7Pl0E());
            androidx.compose.ui.JQAVH jqavhETQUrp = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR4, 0.0f, 1, null), null, false, 3, null);
            p007a3.MY3jR mY3jR7 = p007a3.MY3jR.eszJ2B0a;
            float f13 = 16;
            androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhETQUrp, mY3jR7.dUI84(), r11p5ikb.GU39Hcg.dUI84(fxz8mb.GU39Hcg.qLLw0g(f13), fxz8mb.GU39Hcg.qLLw0g(f13), 0.0f, 0.0f, 12, null));
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR5.dUI84(), sFMiYaMK94T, 48);
            int iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhELbhX59K);
            Function0 function0EszJ2B0a3 = mY3jR6.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdEszJ2B0a3, mY3jR6.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR6.dUI84());
            Function2 function2AXYSYCVY3 = mY3jR6.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR6.osx7Pl0E());
            sFMiYaMK94T.rJCQt16(848048423);
            if (xR9Xco.osx7Pl0E() != null) {
                if (xR9Xco.rjljd6i()) {
                    sFMiYaMK94T.rJCQt16(848052003);
                    strELbhX59K = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_split_bill, sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(848054356);
                    strELbhX59K = yse280u.JQAVH.eLbhX59K(com.paytm.android.chat.LksRT6.chat_split_bill_of, new Object[]{xR9Xco.osx7Pl0E()}, sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                }
                long jRjljd6i = fxz8mb.XR9Xco.rjljd6i(16);
                i13 = 16;
                f10 = f12;
                i12 = 0;
                androidx.compose.material.HTDmd.aXYSYCVY(strELbhX59K, androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR4, 0.0f, fxz8mb.GU39Hcg.qLLw0g(24), 0.0f, 0.0f, 13, null), 0.0f, 1, null), null, false, 3, null), mY3jR7.aXYSYCVY(), jRjljd6i, null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.q1ORKN(), null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), fxz8mb.XR9Xco.rjljd6i(20), 0, false, 0, 0, null, null, sFMiYaMK94T, 200112, 6, 129488);
                sFMiYaMK94T = sFMiYaMK94T;
            } else {
                f10 = f12;
                i12 = 0;
                i13 = 16;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(848077709);
            if (xR9Xco.ivfTYNl() != null) {
                androidx.compose.ui.JQAVH jqavhUYRSwDm2 = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR4, xR9Xco.q1ORKN() ? fxz8mb.GU39Hcg.qLLw0g((float) 13.5d) : fxz8mb.GU39Hcg.qLLw0g(i12), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 12, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR5.q1ORKN(), sFMiYaMK94T, i12);
                int iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, i12);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm2);
                Function0 function0EszJ2B0a4 = mY3jR6.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a4 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdAXYSYCVY, mY3jR6.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp4, mY3jR6.dUI84());
                Function2 function2AXYSYCVY4 = mY3jR6.aXYSYCVY();
                if (sFMiYaEszJ2B0a4.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a4.sgXstV(), Integer.valueOf(iEszJ2B0a4))) {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E4, mY3jR6.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(-1896752430);
                androidx.compose.ui.text.LNd998w.MY3jR mY3jR8 = new androidx.compose.ui.text.LNd998w.MY3jR(i12, 1, null);
                mY3jR8.zPJpxWz(yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_rupee_symbol, sFMiYaMK94T, i12));
                mY3jR8.zPJpxWz(" ");
                mY3jR8.zPJpxWz(xR9Xco.ivfTYNl());
                androidx.compose.ui.text.LNd998w lNd998wRJCQt16 = mY3jR8.rJCQt16();
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.SFMiYa sFMiYa2 = sFMiYaMK94T;
                androidx.compose.material.HTDmd.eLbhX59K(lNd998wRJCQt16, null, mY3jR7.aXYSYCVY(), fxz8mb.XR9Xco.rjljd6i(40), null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.uTIfLNK0(), null, fxz8mb.XR9Xco.dUI84(0.37d), null, null, fxz8mb.XR9Xco.rjljd6i(44), 0, false, 0, 0, null, null, null, sFMiYa2, 12782976, 6, 260946);
                sFMiYaMK94T = sFMiYa2;
                sFMiYaMK94T.rJCQt16(-1896734119);
                if (xR9Xco.q1ORKN()) {
                    mY3jR = mY3jR4;
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR4, 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(10), 0.0f, 11, null), sFMiYaMK94T, 6);
                    androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.txn_success_themed, sFMiYaMK94T, 0), null, bcXKTU.eLbhX59K(mY3jR, mY3jR5.rjljd6i()), null, null, 0.0f, null, sFMiYaMK94T, 48, 120);
                } else {
                    mY3jR = mY3jR4;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
            } else {
                mY3jR = mY3jR4;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(848122183);
            if (xR9Xco.dUI84() != null) {
                androidx.compose.ui.JQAVH.MY3jR mY3jR9 = mY3jR;
                androidx.compose.runtime.SFMiYa sFMiYa3 = sFMiYaMK94T;
                mY3jR2 = mY3jR9;
                r11 = 1;
                f11 = 0.0f;
                r10 = 0;
                androidx.compose.material.HTDmd.aXYSYCVY(xR9Xco.dUI84(), androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR9, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, fxz8mb.GU39Hcg.qLLw0g(24), 5, null), 0.0f, 1, null), mY3jR7.aXYSYCVY(), fxz8mb.XR9Xco.rjljd6i(i13), null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.zPJpxWz(), null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), fxz8mb.XR9Xco.rjljd6i(20), 0, false, 0, 0, null, null, sFMiYa3, 200112, 6, 129488);
                sFMiYaMK94T = sFMiYa3;
            } else {
                mY3jR2 = mY3jR;
                r10 = 0;
                r11 = 1;
                f11 = 0.0f;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            androidx.compose.ui.JQAVH jqavhETQUrp2 = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, f11, r11, r10), r10, false, 3, r10);
            androidx.compose.ui.graphics.ANa7XE.MY3jR mY3jR10 = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY;
            androidx.compose.ui.JQAVH jqavhZPJpxWz = androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhETQUrp2, mY3jR10.dUI84(), r11p5ikb.GU39Hcg.dUI84(0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f13), fxz8mb.GU39Hcg.qLLw0g(f13), 3, null)), fxz8mb.GU39Hcg.qLLw0g(26));
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a4 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR5.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a5 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZPJpxWz);
            Function0 function0EszJ2B0a5 = mY3jR6.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a5);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a5 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, uvR31TdEszJ2B0a4, mY3jR6.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, rkdvoZZDWsfFRp5, mY3jR6.dUI84());
            Function2 function2AXYSYCVY5 = mY3jR6.aXYSYCVY();
            if (sFMiYaEszJ2B0a5.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a5.sgXstV(), Integer.valueOf(iEszJ2B0a5))) {
                sFMiYaEszJ2B0a5.z3luKc(Integer.valueOf(iEszJ2B0a5));
                sFMiYaEszJ2B0a5.eLbhX59K(Integer.valueOf(iEszJ2B0a5), function2AXYSYCVY5);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, jqavhOsx7Pl0E5, mY3jR6.osx7Pl0E());
            androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, f11, r11, r10);
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR5.yxejkub(), false);
            int iEszJ2B0a6 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn);
            Function0 function0EszJ2B0a6 = mY3jR6.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a6);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a6 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a6, uvR31TdOZ7qYn, mY3jR6.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a6, rkdvoZZDWsfFRp6, mY3jR6.dUI84());
            Function2 function2AXYSYCVY6 = mY3jR6.aXYSYCVY();
            if (sFMiYaEszJ2B0a6.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a6.sgXstV(), Integer.valueOf(iEszJ2B0a6))) {
                sFMiYaEszJ2B0a6.z3luKc(Integer.valueOf(iEszJ2B0a6));
                sFMiYaEszJ2B0a6.eLbhX59K(Integer.valueOf(iEszJ2B0a6), function2AXYSYCVY6);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a6, jqavhOsx7Pl0E6, mY3jR6.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(1181589316);
            List listELbhX59K = xR9Xco.eLbhX59K();
            if (listELbhX59K == null || listELbhX59K.isEmpty()) {
                xR9Xco2 = xR9Xco;
            } else {
                xR9Xco2 = xR9Xco;
                com.paytm.android.chat.ui.components.common.XR9Xco.aXYSYCVY(androidx.compose.foundation.layout.Wg91SLQ.wtGiK9b(mY3jR2, r10, false, 3, r10), 0.0f, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1858994504, r11, new AAnYcst(xR9Xco2), sFMiYaMK94T, 54), sFMiYaMK94T, 390, 2);
            }
            sFMiYaMK94T.uYRSwDm();
            String strELbhX59K2 = yse280u.JQAVH.eLbhX59K(com.paytm.android.chat.LksRT6.chat_share_split_paid, new Object[]{Integer.valueOf(xR9Xco2.zDWsfFRp()), Integer.valueOf(xR9Xco2.oZ7qYn())}, sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH jqavhDUI84 = bv3FS.dUI84(mY3jR2, mY3jR5.osx7Pl0E());
            androidx.compose.ui.text.font.ZKBAd.MY3jR mY3jR11 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA;
            androidx.compose.runtime.SFMiYa sFMiYa4 = sFMiYaMK94T;
            androidx.compose.material.HTDmd.aXYSYCVY(strELbhX59K2, jqavhDUI84, mY3jR7.aXYSYCVY(), fxz8mb.XR9Xco.rjljd6i(14), null, mY3jR11.zPJpxWz(), null, 0L, null, null, fxz8mb.XR9Xco.rjljd6i(i13), 0, false, 0, 0, null, null, sFMiYa4, 200064, 6, 130000);
            androidx.compose.runtime.SFMiYa sFMiYa5 = sFMiYa4;
            sFMiYa5.dUI84();
            sFMiYa5.rJCQt16(934009758);
            if (xR9Xco.oZ7qYn() > 0) {
                androidx.compose.ui.JQAVH.MY3jR mY3jR12 = mY3jR2;
                mY3jR3 = mY3jR12;
                uTIfLNK0(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR12, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null), f11, r11, r10), MathKt.roundToInt((xR9Xco.zDWsfFRp() / xR9Xco.oZ7qYn()) * 100), mY3jR10.dUI84(), mY3jR7.zDWsfFRp(), fxz8mb.GU39Hcg.qLLw0g(10), fxz8mb.GU39Hcg.qLLw0g(f13), sFMiYa5, 224646);
                sFMiYa5 = sFMiYa5;
            } else {
                mY3jR3 = mY3jR2;
            }
            sFMiYa5.uYRSwDm();
            sFMiYa5.dUI84();
            sFMiYa5.dUI84();
            androidx.compose.ui.JQAVH jqavhQLLw0g = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, f11, r11, r10), fxz8mb.GU39Hcg.qLLw0g(24), fxz8mb.GU39Hcg.qLLw0g(f13));
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR5.ivfTYNl(), false);
            int iEszJ2B0a7 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa5, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp7 = sFMiYa5.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa5, jqavhQLLw0g);
            Function0 function0EszJ2B0a7 = mY3jR6.eszJ2B0a();
            if (sFMiYa5.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa5.rjljd6i();
            if (sFMiYa5.eImdmIyv()) {
                sFMiYa5.rrOpSI(function0EszJ2B0a7);
            } else {
                sFMiYa5.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a7 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa5);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a7, uvR31TdOZ7qYn2, mY3jR6.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a7, rkdvoZZDWsfFRp7, mY3jR6.dUI84());
            Function2 function2AXYSYCVY7 = mY3jR6.aXYSYCVY();
            if (sFMiYaEszJ2B0a7.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a7.sgXstV(), Integer.valueOf(iEszJ2B0a7))) {
                sFMiYaEszJ2B0a7.z3luKc(Integer.valueOf(iEszJ2B0a7));
                sFMiYaEszJ2B0a7.eLbhX59K(Integer.valueOf(iEszJ2B0a7), function2AXYSYCVY7);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a7, jqavhOsx7Pl0E7, mY3jR6.osx7Pl0E());
            androidx.compose.runtime.SFMiYa sFMiYa6 = sFMiYa5;
            androidx.compose.material.HTDmd.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_share_split_with_friends, sFMiYa5, 0), bv3FS.dUI84(androidx.compose.foundation.layout.Wg91SLQ.dUI84(mY3jR3, 0.6f), mY3jR5.oZ7qYn()), mY3jR10.dUI84(), fxz8mb.XR9Xco.rjljd6i(14), null, mY3jR11.q1ORKN(), null, 0L, null, null, fxz8mb.XR9Xco.rjljd6i(i13), 0, false, 0, 0, null, null, sFMiYa6, 200064, 6, 130000);
            sFMiYaMK94T = sFMiYa6;
            androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.ic_paytm, sFMiYaMK94T, 0), null, bv3FS.dUI84(mY3jR3, mY3jR5.osx7Pl0E()), null, null, 0.0f, androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, mY3jR10.dUI84(), 0, 2, null), sFMiYaMK94T, 1572912, 56);
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.W5mV2ako
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ZDPWXd.mTWLV(xR9Xco, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
