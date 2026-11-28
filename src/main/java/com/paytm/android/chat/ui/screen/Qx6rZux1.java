package com.paytm.android.chat.ui.screen;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.android.chat.view.PayButtonView;
import com.paytm.network.utils.RedirectTrail;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class Qx6rZux1 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function3 {
        public final /* synthetic */ String njNibPNp;

        public AAnYcst(String str) {
            this.njNibPNp = str;
        }

        public final void eszJ2B0a(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1074311156, i10, -1, "com.paytm.android.chat.ui.screen.MessageListingOnboarding.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MessageListingOnboarding.kt:308)");
            }
            String str = this.njNibPNp;
            if (str != null && !StringsKt.isBlank(str)) {
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(this.njNibPNp, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.animation.JQAVH.aXYSYCVY(AnimatedVisibility, androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(4))), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.backgroundPositiveWeak, sFMiYa, 0), sFMiYa, 0), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(8), 0.0f, 2, null), androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null)), androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null)), null, 4, null), "mlp-onboarding-business-tag"), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textPositiveStrong, sFMiYa, 0), sFMiYa, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa.gA0EO(Xc.XbU7b.uYRSwDm())).osx7Pl0E(), sFMiYa, 0, 0, 65528);
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((androidx.compose.animation.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class GU39Hcg implements Function3 {
        public final /* synthetic */ String njNibPNp;

        public GU39Hcg(String str) {
            this.njNibPNp = str;
        }

        public final void eszJ2B0a(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1008675497, i10, -1, "com.paytm.android.chat.ui.screen.MessageListingOnboarding.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MessageListingOnboarding.kt:638)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            float f10 = 16;
            androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.animation.JQAVH.aXYSYCVY(AnimatedVisibility, androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 2, null), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.surface1, sFMiYa, 0), sFMiYa, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10))), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(20)), androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null)), androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null)), null, 4, null);
            String str = this.njNibPNp;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYa, 0);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhAXYSYCVY);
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR2.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), "mlp-onboarding-tip-description");
            if (str == null) {
                str = "";
            }
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(str, jqavhEszJ2B0a, yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textNeutralMedium, sFMiYa, 0), sFMiYa, 0), 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa.gA0EO(Xc.XbU7b.uYRSwDm())).gA0EO(), sFMiYa, 48, 0, 65016);
            sFMiYa.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((androidx.compose.animation.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class HicDZW implements Function3 {
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ String vo5p9AUA;

        public HicDZW(String str, String str2) {
            this.njNibPNp = str;
            this.vo5p9AUA = str2;
        }

        public final void eszJ2B0a(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            androidx.compose.ui.JQAVH.MY3jR mY3jR;
            String str;
            androidx.compose.runtime.SFMiYa sFMiYa2 = sFMiYa;
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-707144266, i10, -1, "com.paytm.android.chat.ui.screen.MessageListingOnboarding.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MessageListingOnboarding.kt:676)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            float f10 = 16;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.animation.JQAVH.aXYSYCVY(AnimatedVisibility, androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 2, null), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.backgroundOffset2Medium, sFMiYa2, 0), sFMiYa2, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10))), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(20)), androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null)), androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null)), null, 4, null), "mlp-onboarding-invite-view-container");
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR3 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstDUI84 = mY3jR3.dUI84();
            String str2 = this.njNibPNp;
            String str3 = this.vo5p9AUA;
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), aAnYcstDUI84, sFMiYa2, 48);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa2.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhEszJ2B0a);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR4 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR4.eszJ2B0a();
            if (sFMiYa2.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa2.rjljd6i();
            if (sFMiYa2.eImdmIyv()) {
                sFMiYa2.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYa2.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa2);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR4.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR4.dUI84());
            Function2 function2AXYSYCVY = mY3jR4.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR4.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR3.dUI84(), sFMiYa2, 48);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYa2.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhOZ7qYn);
            Function0 function0EszJ2B0a2 = mY3jR4.eszJ2B0a();
            if (sFMiYa2.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa2.rjljd6i();
            if (sFMiYa2.eImdmIyv()) {
                sFMiYa2.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYa2.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa2);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a2, mY3jR4.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR4.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR4.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR4.osx7Pl0E());
            sFMiYa2.rJCQt16(-1222163266);
            if (str2 != null) {
                str = str3;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(str2, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(mY3jR2, "mlp-onboarding-referral-title"), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textNeutralStrong, sFMiYa2, 0), sFMiYa2, 0), 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).fk0tr(), sFMiYa, 48, 0, 65016);
                sFMiYa2 = sFMiYa;
                mY3jR = mY3jR2;
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(2)), sFMiYa2, 6);
            } else {
                mY3jR = mY3jR2;
                str = str3;
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.rJCQt16(-1222140148);
            if (str != null) {
                androidx.compose.ui.text.ZTkvew3 zTkvew3EszJ2B0a = ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a();
                int iEszJ2B0a3 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a();
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(str, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(mY3jR, "mlp-onboarding-referral-subtitle"), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textNeutralMedium, sFMiYa2, 0), sFMiYa2, 0), 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(iEszJ2B0a3), 0L, 0, false, 0, 0, null, zTkvew3EszJ2B0a, sFMiYa2, 48, 0, 65016);
            }
            sFMiYa.uYRSwDm();
            sFMiYa.dUI84();
            sFMiYa.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((androidx.compose.animation.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class JQAVH implements Function2 {
        public final /* synthetic */ Function0 bBHqyf;
        public final /* synthetic */ String cOkM2;
        public final /* synthetic */ boolean ca3iT;
        public final /* synthetic */ androidx.compose.runtime.FjjWA4N dNE3s;
        public final /* synthetic */ boolean fdmP9GD;
        public final /* synthetic */ androidx.compose.runtime.FjjWA4N gmzPK;
        public final /* synthetic */ androidx.compose.runtime.FjjWA4N i2VlO;
        public final /* synthetic */ Function0 lw3QOa;
        public final /* synthetic */ androidx.compose.foundation.layout.NUIvmoc njNibPNp;
        public final /* synthetic */ Function1 pz7TsV;
        public final /* synthetic */ boolean qLTwSRg;
        public final /* synthetic */ String sRtu3PUY;
        public final /* synthetic */ androidx.compose.runtime.FjjWA4N vo5p9AUA;
        public final /* synthetic */ Function0 vskcqLTQ;
        public final /* synthetic */ PayButtonView.MY3jR xINpNt2d;
        public final /* synthetic */ Function1 xnFvJEz;
        public final /* synthetic */ String ytgMq;
        public final /* synthetic */ boolean zYD7SXW6;
        public final /* synthetic */ String zigsCJW;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements Function3 {
            public final /* synthetic */ boolean dNE3s;
            public final /* synthetic */ String fdmP9GD;
            public final /* synthetic */ Function0 gmzPK;
            public final /* synthetic */ String njNibPNp;
            public final /* synthetic */ Function0 pz7TsV;
            public final /* synthetic */ boolean vo5p9AUA;
            public final /* synthetic */ String vskcqLTQ;
            public final /* synthetic */ String xINpNt2d;
            public final /* synthetic */ Function1 zYD7SXW6;

            public AAnYcst(String str, boolean z10, Function0 function0, Function1 function1, String str2, String str3, String str4, Function0 function2, boolean z11) {
                this.njNibPNp = str;
                this.vo5p9AUA = z10;
                this.gmzPK = function0;
                this.zYD7SXW6 = function1;
                this.xINpNt2d = str2;
                this.fdmP9GD = str3;
                this.vskcqLTQ = str4;
                this.pz7TsV = function2;
                this.dNE3s = z11;
            }

            public static final Unit dUI84(androidx.compose.ui.semantics.XR9Xco semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
                return Unit.INSTANCE;
            }

            public static final Unit oZ7qYn(Function0 function0) {
                function0.invoke();
                return Unit.INSTANCE;
            }

            public static final Unit osx7Pl0E(boolean z10, Function0 function0, Function1 function1, String str, String str2) {
                if (z10) {
                    function0.invoke();
                } else {
                    if (str == null || StringsKt.isBlank(str)) {
                        str = str2;
                    }
                    function1.invoke(str);
                }
                return Unit.INSTANCE;
            }

            public static final Unit rjljd6i(androidx.compose.ui.semantics.XR9Xco semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                ivfTYNl((androidx.compose.animation.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }

            public final void ivfTYNl(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                Function0 function0;
                androidx.compose.ui.JQAVH.MY3jR mY3jR;
                String str;
                char c10;
                char c11;
                char c12;
                androidx.compose.runtime.SFMiYa sFMiYa2 = sFMiYa;
                Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-235753466, i10, -1, "com.paytm.android.chat.ui.screen.MessageListingOnboarding.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MessageListingOnboarding.kt:809)");
                }
                String str2 = this.njNibPNp;
                final boolean z10 = this.vo5p9AUA;
                final Function0 function1 = this.gmzPK;
                final Function1 function2 = this.zYD7SXW6;
                final String str3 = this.xINpNt2d;
                final String str4 = this.fdmP9GD;
                String str5 = this.vskcqLTQ;
                Function0 function3 = this.pz7TsV;
                boolean z11 = this.dNE3s;
                androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = n1vNRFSd.oZ7qYn();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR3 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, mY3jR3.qLLw0g(), sFMiYa2, 0);
                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa2.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, mY3jR2);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR4 = androidx.compose.ui.node.W7Cnq5.dUI84;
                Function0 function0EszJ2B0a = mY3jR4.eszJ2B0a();
                if (sFMiYa2.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa2.rjljd6i();
                if (sFMiYa2.eImdmIyv()) {
                    sFMiYa2.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYa2.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa2);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR4.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR4.dUI84());
                Function2 function2AXYSYCVY = mY3jR4.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR4.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                sFMiYa2.rJCQt16(-368431034);
                if (str2 == null || StringsKt.isBlank(str2)) {
                    function0 = function3;
                    mY3jR = mY3jR2;
                    str = "mlp-onboarding-invite-cta";
                } else {
                    float f10 = 16;
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 2, null), fxz8mb.GU39Hcg.qLLw0g(52)), r11p5ikb.GU39Hcg.eLbhX59K(r11p5ikb.RFQ3AA8.aXYSYCVY(fxz8mb.GU39Hcg.qLLw0g(40)))), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.backgroundPrimaryStrong, sFMiYa2, 0), sFMiYa2, 0), null, 2, null);
                    sFMiYa2.rJCQt16(-1224400529);
                    boolean zRtsRj = sFMiYa2.rtsRj(z10) | sFMiYa2.mTWLV(function1) | sFMiYa2.mTWLV(function2) | sFMiYa2.mTWLV(str3) | sFMiYa2.mTWLV(str4);
                    Object objSgXstV = sFMiYa2.sgXstV();
                    if (zRtsRj || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        Function0 function4 = new Function0() { // from class: com.paytm.android.chat.ui.screen.OQ2mkx
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Qx6rZux1.JQAVH.AAnYcst.osx7Pl0E(z10, function1, function2, str3, str4);
                            }
                        };
                        sFMiYa2.z3luKc(function4);
                        objSgXstV = function4;
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhUYRSwDm = com.paytm.android.chat.utils.compose.LNd998w.uYRSwDm(jqavhZDWsfFRp, false, 1000L, null, (Function0) objSgXstV, 5, null);
                    sFMiYa2.rJCQt16(1849434622);
                    Object objSgXstV2 = sFMiYa2.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.screen.N5eB4Pb
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return Qx6rZux1.JQAVH.AAnYcst.dUI84((androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV2);
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhUYRSwDm, false, (Function1) objSgXstV2, 1, null), "mlp-onboarding-invite-cta");
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.aXYSYCVY(), mY3jR3.rjljd6i(), sFMiYa2, 54);
                    int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYa2.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhEszJ2B0a);
                    Function0 function0EszJ2B0a2 = mY3jR4.eszJ2B0a();
                    if (sFMiYa2.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYa2.rjljd6i();
                    if (sFMiYa2.eImdmIyv()) {
                        sFMiYa2.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYa2.ivfTYNl();
                    }
                    androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa2);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR4.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR4.dUI84());
                    Function2 function2AXYSYCVY2 = mY3jR4.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR4.osx7Pl0E());
                    androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                    sFMiYa2.rJCQt16(132417240);
                    if (z11) {
                        c11 = '4';
                        c10 = '(';
                        c12 = 8702;
                        androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.chat_ic_invite, sFMiYa2, 0), yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_invite, sFMiYa2, 0), null, null, null, 0.0f, null, sFMiYa2, 0, 124);
                        androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(10)), sFMiYa2, 6);
                    } else {
                        c10 = '(';
                        c11 = '4';
                        c12 = 8702;
                    }
                    sFMiYa2.uYRSwDm();
                    mY3jR = mY3jR2;
                    str = "mlp-onboarding-invite-cta";
                    function0 = function3;
                    androidx.compose.material3.IvVqPzQ.aXYSYCVY(str2, null, yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textUniversalStrong, sFMiYa2, 0), sFMiYa2, 0), 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).egsKh(), sFMiYa, 0, 0, 65018);
                    sFMiYa2 = sFMiYa;
                    sFMiYa2.dUI84();
                }
                sFMiYa2.uYRSwDm();
                sFMiYa2.rJCQt16(-368336994);
                if (
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r18v0 ??
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                    */
                /*
                    Method dump skipped, instruction units count: 1101
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.ui.screen.Qx6rZux1.JQAVH.AAnYcst.ivfTYNl(androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, int):void");
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR implements Function3 {
            public final /* synthetic */ Function1 fdmP9GD;
            public final /* synthetic */ boolean gmzPK;
            public final /* synthetic */ boolean njNibPNp;
            public final /* synthetic */ PayButtonView.MY3jR vo5p9AUA;
            public final /* synthetic */ androidx.compose.runtime.FjjWA4N vskcqLTQ;
            public final /* synthetic */ Function0 xINpNt2d;
            public final /* synthetic */ androidx.compose.runtime.FjjWA4N zYD7SXW6;

            /* JADX INFO: renamed from: com.paytm.android.chat.ui.screen.Qx6rZux1$JQAVH$MY3jR$MY3jR, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public /* synthetic */ class C1011MY3jR {
                public static final /* synthetic */ int[] eszJ2B0a;

                static {
                    int[] iArr = new int[PayButtonView.MY3jR.values().length];
                    try {
                        iArr[PayButtonView.MY3jR.PRIMARY.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[PayButtonView.MY3jR.SECONDARY.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    eszJ2B0a = iArr;
                }
            }

            public MY3jR(boolean z10, PayButtonView.MY3jR mY3jR, boolean z11, androidx.compose.runtime.FjjWA4N fjjWA4N, Function0 function0, Function1 function1, androidx.compose.runtime.FjjWA4N fjjWA4N2) {
                this.njNibPNp = z10;
                this.vo5p9AUA = mY3jR;
                this.gmzPK = z11;
                this.zYD7SXW6 = fjjWA4N;
                this.xINpNt2d = function0;
                this.fdmP9GD = function1;
                this.vskcqLTQ = fjjWA4N2;
            }

            public static final Unit dUI84(Function0 function0, Function1 function1, boolean z10, androidx.compose.runtime.FjjWA4N fjjWA4N) {
                if (Qx6rZux1.eTQUrp(fjjWA4N)) {
                    function0.invoke();
                } else {
                    function1.invoke(new Y2.VI3TfJlk.AAnYcst("MessageListingOnboarding", new p643v2.RFQ3AA8(true, z10)));
                }
                return Unit.INSTANCE;
            }

            public static final PayButtonView oZ7qYn(androidx.compose.runtime.FjjWA4N fjjWA4N, Context context) {
                Intrinsics.checkNotNullParameter(context, "context");
                PayButtonView payButtonView = new PayButtonView(context);
                payButtonView.setFullWidthPayBtn();
                payButtonView.setPayBtnHeight(com.paytm.android.chat.utils.O5Z56VT6.aXYSYCVY(52.0f));
                payButtonView.setTextSize(16.0f);
                float fAXYSYCVY = com.paytm.android.chat.utils.O5Z56VT6.aXYSYCVY(40.0f);
                if (Qx6rZux1.eTQUrp(fjjWA4N)) {
                    payButtonView.setCTAType(PayButtonView.Type.SCAN_BUTTON);
                    payButtonView.setMinHeight(52.0f);
                    payButtonView.setSecondaryBackgroundCornerRadius(fAXYSYCVY);
                    return payButtonView;
                }
                String string = payButtonView.getResources().getString(com.paytm.android.chat.LksRT6.chat_module_pay_now);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                payButtonView.setText(string);
                payButtonView.setCornerRadius(fAXYSYCVY);
                payButtonView.setCTAType(PayButtonView.Type.PAY_BUTTON);
                payButtonView.bsO5Vo();
                return payButtonView;
            }

            public static final Unit osx7Pl0E(String str, androidx.compose.ui.semantics.XR9Xco semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
                androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
                return Unit.INSTANCE;
            }

            public static final Unit rjljd6i(PayButtonView.MY3jR mY3jR, boolean z10, androidx.compose.runtime.FjjWA4N fjjWA4N, PayButtonView it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                it2.setPayBtnWidth(fxz8mb.NUIvmoc.dUI84(Qx6rZux1.jdF33N(fjjWA4N)));
                it2.setPayBtnHeight(com.paytm.android.chat.utils.O5Z56VT6.aXYSYCVY(52.0f));
                int i10 = C1011MY3jR.eszJ2B0a[mY3jR.ordinal()];
                if (i10 == 1) {
                    it2.bsO5Vo();
                } else {
                    if (i10 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    it2.sMxPLer();
                }
                if (z10) {
                    it2.oyaOvpOs();
                } else {
                    it2.yxejkub();
                }
                return Unit.INSTANCE;
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                ivfTYNl((androidx.compose.animation.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }

            public final void ivfTYNl(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                final String strAXYSYCVY;
                Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1656533809, i10, -1, "com.paytm.android.chat.ui.screen.MessageListingOnboarding.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MessageListingOnboarding.kt:734)");
                }
                if (Qx6rZux1.eTQUrp(this.zYD7SXW6)) {
                    sFMiYa.rJCQt16(1503879606);
                    strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_scan, sFMiYa, 0);
                    sFMiYa.uYRSwDm();
                } else {
                    sFMiYa.rJCQt16(1503882709);
                    strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_pay, sFMiYa, 0);
                    sFMiYa.uYRSwDm();
                }
                float f10 = 16;
                androidx.compose.ui.JQAVH jqavhRjljd6i = androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 2, null), fxz8mb.GU39Hcg.qLLw0g(52));
                sFMiYa.rJCQt16(5004770);
                boolean zMTWLV = sFMiYa.mTWLV(strAXYSYCVY);
                Object objSgXstV = sFMiYa.sgXstV();
                if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.screen.BUkEd
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Qx6rZux1.JQAVH.MY3jR.osx7Pl0E(strAXYSYCVY, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV);
                }
                sFMiYa.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhRjljd6i, false, (Function1) objSgXstV, 1, null);
                sFMiYa.rJCQt16(5004770);
                boolean zRtsRj = sFMiYa.rtsRj(this.njNibPNp);
                final Function0 function0 = this.xINpNt2d;
                final Function1 function1 = this.fdmP9GD;
                final boolean z10 = this.njNibPNp;
                final androidx.compose.runtime.FjjWA4N fjjWA4N = this.zYD7SXW6;
                Object objSgXstV2 = sFMiYa.sgXstV();
                if (zRtsRj || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.screen.Vq0zTrP6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Qx6rZux1.JQAVH.MY3jR.dUI84(function0, function1, z10, fjjWA4N);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV2);
                }
                sFMiYa.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(jqavhZDWsfFRp, false, null, (Function0) objSgXstV2, 3, null), "mlp-onboarding-pay-cta");
                sFMiYa.rJCQt16(5004770);
                final androidx.compose.runtime.FjjWA4N fjjWA4N2 = this.zYD7SXW6;
                Object objSgXstV3 = sFMiYa.sgXstV();
                androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = new Function1() { // from class: com.paytm.android.chat.ui.screen.J91M57db
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Qx6rZux1.JQAVH.MY3jR.oZ7qYn(fjjWA4N2, (Context) obj);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV3);
                }
                Function1 function2 = (Function1) objSgXstV3;
                sFMiYa.uYRSwDm();
                sFMiYa.rJCQt16(-1746271574);
                boolean zN84TFkA9 = sFMiYa.n84TFkA9(this.vo5p9AUA.ordinal()) | sFMiYa.rtsRj(this.gmzPK);
                final PayButtonView.MY3jR mY3jR2 = this.vo5p9AUA;
                final boolean z11 = this.gmzPK;
                final androidx.compose.runtime.FjjWA4N fjjWA4N3 = this.vskcqLTQ;
                Object objSgXstV4 = sFMiYa.sgXstV();
                if (zN84TFkA9 || objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.screen.OkJT6HP
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Qx6rZux1.JQAVH.MY3jR.rjljd6i(mY3jR2, z11, fjjWA4N3, (PayButtonView) obj);
                        }
                    };
                    sFMiYa.z3luKc(objSgXstV4);
                }
                sFMiYa.uYRSwDm();
                androidx.compose.ui.viewinterop.LNd998w.eszJ2B0a(function2, jqavhEszJ2B0a, (Function1) objSgXstV4, sFMiYa, 6, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
        }

        public JQAVH(androidx.compose.foundation.layout.NUIvmoc nUIvmoc, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.runtime.FjjWA4N fjjWA4N2, boolean z10, PayButtonView.MY3jR mY3jR, boolean z11, Function0 function0, Function1 function1, androidx.compose.runtime.FjjWA4N fjjWA4N3, androidx.compose.runtime.FjjWA4N fjjWA4N4, String str, boolean z12, Function0 function2, Function1 function3, String str2, String str3, String str4, Function0 function4, boolean z13) {
            this.njNibPNp = nUIvmoc;
            this.vo5p9AUA = fjjWA4N;
            this.gmzPK = fjjWA4N2;
            this.zYD7SXW6 = z10;
            this.xINpNt2d = mY3jR;
            this.fdmP9GD = z11;
            this.vskcqLTQ = function0;
            this.pz7TsV = function1;
            this.dNE3s = fjjWA4N3;
            this.i2VlO = fjjWA4N4;
            this.zigsCJW = str;
            this.ca3iT = z12;
            this.bBHqyf = function2;
            this.xnFvJEz = function3;
            this.cOkM2 = str2;
            this.sRtu3PUY = str3;
            this.ytgMq = str4;
            this.lw3QOa = function4;
            this.qLTwSRg = z13;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-64668681, i10, -1, "com.paytm.android.chat.ui.screen.MessageListingOnboarding.<anonymous>.<anonymous>.<anonymous> (MessageListingOnboarding.kt:728)");
            }
            androidx.compose.animation.HicDZW.zDWsfFRp(this.njNibPNp, Qx6rZux1.eImdmIyv(this.vo5p9AUA) || Qx6rZux1.eTQUrp(this.gmzPK), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null), Qx6rZux1.eTQUrp(this.gmzPK) ? "Scan Button" : "Pay Button", androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1656533809, true, new MY3jR(this.zYD7SXW6, this.xINpNt2d, this.fdmP9GD, this.gmzPK, this.vskcqLTQ, this.pz7TsV, this.dNE3s), sFMiYa, 54), sFMiYa, 1600512, 2);
            androidx.compose.animation.HicDZW.zDWsfFRp(this.njNibPNp, Qx6rZux1.myMyVU(this.i2VlO), null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null), "Invite Buttons", androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-235753466, true, new AAnYcst(this.zigsCJW, this.ca3iT, this.bBHqyf, this.xnFvJEz, this.cOkM2, this.sRtu3PUY, this.ytgMq, this.lw3QOa, this.qLTwSRg), sFMiYa, 54), sFMiYa, 1797120, 2);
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
    public static final class LNd998w implements Function3 {
        public final /* synthetic */ String njNibPNp;

        public LNd998w(String str) {
            this.njNibPNp = str;
        }

        public final void eszJ2B0a(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1778635644, i10, -1, "com.paytm.android.chat.ui.screen.MessageListingOnboarding.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MessageListingOnboarding.kt:389)");
            }
            String str = this.njNibPNp;
            if (str == null) {
                str = "";
            }
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(str, androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.animation.JQAVH.aXYSYCVY(AnimatedVisibility, androidx.compose.ui.JQAVH.eszJ2B0a, androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null)), androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null)), null, 4, null), "mlp-onboarding-on-paytm-since"), 0.0f, fxz8mb.GU39Hcg.qLLw0g(8), 0.0f, 0.0f, 13, null), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textNeutralMedium, sFMiYa, 0), sFMiYa, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a(), sFMiYa, 0, 0, 65528);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((androidx.compose.animation.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class Lx1jI implements Function3 {
        public final /* synthetic */ boolean gmzPK;
        public final /* synthetic */ boolean njNibPNp;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ androidx.compose.runtime.FjjWA4N xINpNt2d;
        public final /* synthetic */ Function1 zYD7SXW6;

        public Lx1jI(boolean z10, String str, boolean z11, Function1 function1, androidx.compose.runtime.FjjWA4N fjjWA4N) {
            this.njNibPNp = z10;
            this.vo5p9AUA = str;
            this.gmzPK = z11;
            this.zYD7SXW6 = function1;
            this.xINpNt2d = fjjWA4N;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit oZ7qYn(String str, androidx.compose.ui.semantics.XR9Xco semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
            androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
            return Unit.INSTANCE;
        }

        public static final String q1ORKN(Context context, String str, String it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            String string = context.getString(com.paytm.android.chat.LksRT6.chat_send_rupee_1, str);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }

        public static final String qLLw0g(Context context, String str, String it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            String string = context.getString(com.paytm.android.chat.LksRT6.chat_sending_rupee, str);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }

        public static final Unit rjljd6i(boolean z10, androidx.compose.runtime.FjjWA4N fjjWA4N, PayButtonView it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            it2.setPayBtnWidth(fxz8mb.NUIvmoc.dUI84(Qx6rZux1.jdF33N(fjjWA4N)));
            it2.setPayBtnHeight(com.paytm.android.chat.utils.O5Z56VT6.aXYSYCVY(52.0f));
            if (z10) {
                it2.jAM6dcNA();
            } else {
                it2.yxejkub();
            }
            return Unit.INSTANCE;
        }

        public static final PayButtonView uTIfLNK0(String str, Context context, Context mContext) {
            Intrinsics.checkNotNullParameter(mContext, "mContext");
            PayButtonView payButtonView = new PayButtonView(mContext);
            payButtonView.setFullWidthPayBtn();
            payButtonView.setPayBtnHeight(com.paytm.android.chat.utils.O5Z56VT6.aXYSYCVY(52.0f));
            payButtonView.setTextSize(16.0f);
            String string = payButtonView.getResources().getString(com.paytm.android.chat.LksRT6.chat_send_rupee_1, str);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            payButtonView.setText(string);
            payButtonView.setTextColor(com.paytm.android.chat.Bv3FS.egsKh(context, Kc.AAnYcst.textPrimaryStrong));
            payButtonView.setCornerRadius(com.paytm.android.chat.utils.O5Z56VT6.aXYSYCVY(40.0f));
            payButtonView.setCTAType(PayButtonView.Type.PAY_BUTTON_BORDERED);
            return payButtonView;
        }

        public static final Unit zPJpxWz(Function1 function1, boolean z10, final String str, final Context context) {
            function1.invoke(new Y2.VI3TfJlk.RFQ3AA8("MessageListingOnboardingSecondary", new p643v2.RFQ3AA8(true, z10), str, com.paytm.android.chat.Bv3FS.q1ORKN(str, new Function1() { // from class: com.paytm.android.chat.ui.screen.IxACKa
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Qx6rZux1.Lx1jI.qLLw0g(context, str, (String) obj);
                }
            }), com.paytm.android.chat.Bv3FS.q1ORKN(str, new Function1() { // from class: com.paytm.android.chat.ui.screen.B56B0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Qx6rZux1.Lx1jI.q1ORKN(context, str, (String) obj);
                }
            })));
            return Unit.INSTANCE;
        }

        public final void dUI84(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-590650000, i10, -1, "com.paytm.android.chat.ui.screen.MessageListingOnboarding.<anonymous>.<anonymous>.<anonymous> (MessageListingOnboarding.kt:890)");
            }
            final Context context = (Context) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            final String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_send_money, sFMiYa, 0);
            androidx.compose.ui.JQAVH jqavhRjljd6i = androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(8), 0.0f, 0.0f, 13, null), fxz8mb.GU39Hcg.qLLw0g(16), 0.0f, 2, null), fxz8mb.GU39Hcg.qLLw0g(52));
            sFMiYa.rJCQt16(5004770);
            boolean zMTWLV = sFMiYa.mTWLV(strAXYSYCVY);
            Object objSgXstV = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.screen.Mck3C6
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Qx6rZux1.Lx1jI.oZ7qYn(strAXYSYCVY, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYa.z3luKc(objSgXstV);
            }
            sFMiYa.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhRjljd6i, false, (Function1) objSgXstV, 1, null);
            sFMiYa.rJCQt16(5004770);
            boolean zRtsRj = sFMiYa.rtsRj(this.njNibPNp);
            final Function1 function1 = this.zYD7SXW6;
            final boolean z10 = this.njNibPNp;
            final String str = this.vo5p9AUA;
            Object objSgXstV2 = sFMiYa.sgXstV();
            if (zRtsRj || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.screen.DbVfpSJ
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Qx6rZux1.Lx1jI.zPJpxWz(function1, z10, str, context);
                    }
                };
                sFMiYa.z3luKc(objSgXstV2);
            }
            sFMiYa.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(jqavhZDWsfFRp, false, null, (Function0) objSgXstV2, 3, null), "mlp-onboarding-send-rs1-cta");
            sFMiYa.rJCQt16(-1633490746);
            boolean zMTWLV2 = sFMiYa.mTWLV(this.vo5p9AUA) | sFMiYa.aNB31q(context);
            final String str2 = this.vo5p9AUA;
            Object objSgXstV3 = sFMiYa.sgXstV();
            if (zMTWLV2 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV3 = new Function1() { // from class: com.paytm.android.chat.ui.screen.YcfoFJkg
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Qx6rZux1.Lx1jI.uTIfLNK0(str2, context, (Context) obj);
                    }
                };
                sFMiYa.z3luKc(objSgXstV3);
            }
            Function1 function2 = (Function1) objSgXstV3;
            sFMiYa.uYRSwDm();
            sFMiYa.rJCQt16(-1633490746);
            boolean zRtsRj2 = sFMiYa.rtsRj(this.gmzPK);
            final boolean z11 = this.gmzPK;
            final androidx.compose.runtime.FjjWA4N fjjWA4N = this.xINpNt2d;
            Object objSgXstV4 = sFMiYa.sgXstV();
            if (zRtsRj2 || objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.screen.ZSCv5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Qx6rZux1.Lx1jI.rjljd6i(z11, fjjWA4N, (PayButtonView) obj);
                    }
                };
                sFMiYa.z3luKc(objSgXstV4);
            }
            sFMiYa.uYRSwDm();
            androidx.compose.ui.viewinterop.LNd998w.eszJ2B0a(function2, jqavhEszJ2B0a, (Function1) objSgXstV4, sFMiYa, 0, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            dUI84((androidx.compose.animation.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ String $businessName;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $isInviteTitleSubtitleViewVisible$delegate;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $isInviteViewVisible$delegate;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $isPayButtonVisible$delegate;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $isScanButtonVisible$delegate;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $isSendMoneyButtonVisible$delegate;
        final /* synthetic */ boolean $isWalletUser;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $isWalletUserViewVisible$delegate;
        final /* synthetic */ String $linkedBank;
        final /* synthetic */ String $paytmSince;
        final /* synthetic */ String $referralSubTitle;
        final /* synthetic */ String $referralTitleText;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $showBusinessName$delegate;
        final /* synthetic */ boolean $showInviteView;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $showLinkedBank$delegate;
        final /* synthetic */ boolean $showPayButton;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $showPaytmSince$delegate;
        final /* synthetic */ boolean $showScanButton;
        final /* synthetic */ boolean $showSendCustomAmountButton;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $showSubtitle$delegate;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $showTipDescription$delegate;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $showVerifiedName$delegate;
        final /* synthetic */ String $subtitle;
        final /* synthetic */ String $tipDescription;
        final /* synthetic */ String $verifiedName;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String str, String str2, boolean z10, String str3, String str4, String str5, String str6, boolean z11, String str7, String str8, boolean z12, boolean z13, boolean z14, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.runtime.FjjWA4N fjjWA4N2, androidx.compose.runtime.FjjWA4N fjjWA4N3, androidx.compose.runtime.FjjWA4N fjjWA4N4, androidx.compose.runtime.FjjWA4N fjjWA4N5, androidx.compose.runtime.FjjWA4N fjjWA4N6, androidx.compose.runtime.FjjWA4N fjjWA4N7, androidx.compose.runtime.FjjWA4N fjjWA4N8, androidx.compose.runtime.FjjWA4N fjjWA4N9, androidx.compose.runtime.FjjWA4N fjjWA4N10, androidx.compose.runtime.FjjWA4N fjjWA4N11, androidx.compose.runtime.FjjWA4N fjjWA4N12, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$subtitle = str;
            this.$verifiedName = str2;
            this.$showInviteView = z10;
            this.$paytmSince = str3;
            this.$businessName = str4;
            this.$linkedBank = str5;
            this.$tipDescription = str6;
            this.$isWalletUser = z11;
            this.$referralTitleText = str7;
            this.$referralSubTitle = str8;
            this.$showSendCustomAmountButton = z12;
            this.$showPayButton = z13;
            this.$showScanButton = z14;
            this.$showSubtitle$delegate = fjjWA4N;
            this.$showVerifiedName$delegate = fjjWA4N2;
            this.$isInviteViewVisible$delegate = fjjWA4N3;
            this.$showPaytmSince$delegate = fjjWA4N4;
            this.$showBusinessName$delegate = fjjWA4N5;
            this.$showLinkedBank$delegate = fjjWA4N6;
            this.$showTipDescription$delegate = fjjWA4N7;
            this.$isWalletUserViewVisible$delegate = fjjWA4N8;
            this.$isInviteTitleSubtitleViewVisible$delegate = fjjWA4N9;
            this.$isSendMoneyButtonVisible$delegate = fjjWA4N10;
            this.$isPayButtonVisible$delegate = fjjWA4N11;
            this.$isScanButtonVisible$delegate = fjjWA4N12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$subtitle, this.$verifiedName, this.$showInviteView, this.$paytmSince, this.$businessName, this.$linkedBank, this.$tipDescription, this.$isWalletUser, this.$referralTitleText, this.$referralSubTitle, this.$showSendCustomAmountButton, this.$showPayButton, this.$showScanButton, this.$showSubtitle$delegate, this.$showVerifiedName$delegate, this.$isInviteViewVisible$delegate, this.$showPaytmSince$delegate, this.$showBusinessName$delegate, this.$showLinkedBank$delegate, this.$showTipDescription$delegate, this.$isWalletUserViewVisible$delegate, this.$isInviteTitleSubtitleViewVisible$delegate, this.$isSendMoneyButtonVisible$delegate, this.$isPayButtonVisible$delegate, this.$isScanButtonVisible$delegate, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            androidx.compose.runtime.FjjWA4N fjjWA4N = this.$showSubtitle$delegate;
            String str = this.$subtitle;
            boolean z10 = false;
            Qx6rZux1.sMxPLer(fjjWA4N, !(str == null || StringsKt.isBlank(str)));
            androidx.compose.runtime.FjjWA4N fjjWA4N2 = this.$showVerifiedName$delegate;
            String str2 = this.$verifiedName;
            Qx6rZux1.f4bPf(fjjWA4N2, !(str2 == null || StringsKt.isBlank(str2)));
            Qx6rZux1.sgXstV(this.$isInviteViewVisible$delegate, this.$showInviteView);
            androidx.compose.runtime.FjjWA4N fjjWA4N3 = this.$showPaytmSince$delegate;
            String str3 = this.$paytmSince;
            Qx6rZux1.q1ORKN(fjjWA4N3, !(str3 == null || StringsKt.isBlank(str3)));
            androidx.compose.runtime.FjjWA4N fjjWA4N4 = this.$showBusinessName$delegate;
            String str4 = this.$businessName;
            Qx6rZux1.uYRSwDm(fjjWA4N4, !(str4 == null || StringsKt.isBlank(str4)));
            androidx.compose.runtime.FjjWA4N fjjWA4N5 = this.$showLinkedBank$delegate;
            String str5 = this.$linkedBank;
            Qx6rZux1.rJCQt16(fjjWA4N5, !(str5 == null || StringsKt.isBlank(str5)));
            androidx.compose.runtime.FjjWA4N fjjWA4N6 = this.$showTipDescription$delegate;
            String str6 = this.$tipDescription;
            Qx6rZux1.rtsRj(fjjWA4N6, !(str6 == null || StringsKt.isBlank(str6)));
            Qx6rZux1.n84TFkA9(this.$isWalletUserViewVisible$delegate, this.$isWalletUser);
            Qx6rZux1.zPJpxWz(this.$isInviteTitleSubtitleViewVisible$delegate, Qx6rZux1.myMyVU(this.$isInviteViewVisible$delegate) && !(this.$referralTitleText == null && this.$referralSubTitle == null));
            androidx.compose.runtime.FjjWA4N fjjWA4N7 = this.$isSendMoneyButtonVisible$delegate;
            if (this.$showSendCustomAmountButton && this.$showPayButton && !this.$showInviteView) {
                z10 = true;
            }
            Qx6rZux1.c1pvtY(fjjWA4N7, z10);
            Qx6rZux1.mK94T(this.$isPayButtonVisible$delegate, this.$showPayButton);
            Qx6rZux1.nyeBEo(this.$isScanButtonVisible$delegate, this.$showScanButton);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Function3 {
        public final /* synthetic */ String njNibPNp;

        public N1vNRFSd(String str) {
            this.njNibPNp = str;
        }

        public static final Unit eLbhX59K(String str, String str2, androidx.compose.ui.semantics.XR9Xco semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            androidx.compose.ui.semantics.AXWzg4r.eImdmIyv(semantics, str + ", " + str2, null);
            return Unit.INSTANCE;
        }

        public final void aXYSYCVY(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(2080166875, i10, -1, "com.paytm.android.chat.ui.screen.MessageListingOnboarding.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MessageListingOnboarding.kt:421)");
            }
            final String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_verified_name, sFMiYa, 0);
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
            sFMiYa.rJCQt16(-1633490746);
            boolean zMTWLV = sFMiYa.mTWLV(strAXYSYCVY) | sFMiYa.mTWLV(this.njNibPNp);
            final String str = this.njNibPNp;
            Object objSgXstV = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.screen.C5n1dZn
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Qx6rZux1.N1vNRFSd.eLbhX59K(strAXYSYCVY, str, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYa.z3luKc(objSgXstV);
            }
            sFMiYa.uYRSwDm();
            float f10 = 16;
            float f11 = 12;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhOZ7qYn, true, (Function1) objSgXstV), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 2, null), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.backgroundOffset2Weak, sFMiYa, 0), sFMiYa, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f11))), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 2, null), "mlp-onboarding-verified-name-container");
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstDUI84 = mY3jR2.dUI84();
            String str2 = this.njNibPNp;
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), aAnYcstDUI84, sFMiYa, 48);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhEszJ2B0a);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR3.eszJ2B0a();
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f11)), sFMiYa, 6);
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_verified_name_text, sFMiYa, 0), androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(mY3jR, "mlp-onboarding-verified-name-title"), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textNeutralMedium, sFMiYa, 0), sFMiYa, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a(), sFMiYa, 48, 0, 65528);
            float f12 = 2;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f12)), sFMiYa, 6);
            androidx.compose.ui.JQAVH jqavhGA0EO = androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR, null, false, 3, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR2.rjljd6i(), sFMiYa, 48);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhGA0EO);
            Function0 function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            String str3 = str2 == null ? "" : str2;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(str3, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(bcXKTU.eszJ2B0a(mY3jR, 1.0f, false), "mlp-onboarding-verified-name"), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textNeutralStrong, sFMiYa, 0), sFMiYa, 0), 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, ((Xc.W7Cnq5) sFMiYa.gA0EO(Xc.XbU7b.uYRSwDm())).egsKh(), sFMiYa, 0, 3120, 55288);
            androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.badge_check_themed, sFMiYa, 0), null, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR, fxz8mb.GU39Hcg.qLLw0g(5), fxz8mb.GU39Hcg.qLLw0g(f12), 0.0f, 0.0f, 12, null), fxz8mb.GU39Hcg.qLLw0g(f10)), "mlp-onboarding-verified-name-tick"), null, null, 0.0f, null, sFMiYa, 432, 120);
            sFMiYa.dUI84();
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f11)), sFMiYa, 6);
            sFMiYa.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            aXYSYCVY((androidx.compose.animation.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Function3 {
        public final /* synthetic */ String njNibPNp;

        public RFQ3AA8(String str) {
            this.njNibPNp = str;
        }

        public final void eszJ2B0a(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1477104413, i10, -1, "com.paytm.android.chat.ui.screen.MessageListingOnboarding.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MessageListingOnboarding.kt:362)");
            }
            String str = this.njNibPNp;
            if (str == null) {
                str = "";
            }
            androidx.compose.material3.IvVqPzQ.eLbhX59K(p249i3.XbU7b.aXYSYCVY(str, sFMiYa, 0), androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.animation.JQAVH.aXYSYCVY(AnimatedVisibility, androidx.compose.ui.JQAVH.eszJ2B0a, androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null)), androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null)), null, 4, null), "mlp-onboarding-subtitle"), 0.0f, fxz8mb.GU39Hcg.qLLw0g(2), 0.0f, 0.0f, 13, null), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textNeutralStrong, sFMiYa, 0), sFMiYa, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, ((Xc.W7Cnq5) sFMiYa.gA0EO(Xc.XbU7b.uYRSwDm())).z3luKc(), sFMiYa, 0, 0, 131064);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((androidx.compose.animation.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 implements Function3 {
        public final /* synthetic */ String njNibPNp;

        public W7Cnq5(String str) {
            this.njNibPNp = str;
        }

        public final void eszJ2B0a(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1611737959, i10, -1, "com.paytm.android.chat.ui.screen.MessageListingOnboarding.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MessageListingOnboarding.kt:549)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            float f10 = 16;
            androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.animation.JQAVH.aXYSYCVY(AnimatedVisibility, androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 2, null), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.surface1, sFMiYa, 0), sFMiYa, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10))), androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null)), androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null)), null, 4, null);
            String str = this.njNibPNp;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYa, 0);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhAXYSYCVY);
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR2.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            float f11 = 12;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f11)), sFMiYa, 6);
            String str2 = str;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_linked_bank, sFMiYa, 0), androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 2, null), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textNeutralMedium, sFMiYa, 0), sFMiYa, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a(), sFMiYa, 48, 0, 65528);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(2)), sFMiYa, 6);
            androidx.compose.ui.JQAVH jqavhQ1ORKN = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 2, null);
            if (str2 == null) {
                str2 = "";
            }
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(str2, jqavhQ1ORKN, yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textNeutralStrong, sFMiYa, 0), sFMiYa, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa.gA0EO(Xc.XbU7b.uYRSwDm())).gA0EO(), sFMiYa, 48, 0, 65528);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f11)), sFMiYa, 6);
            sFMiYa.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((androidx.compose.animation.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b implements Function3 {
        public final /* synthetic */ String njNibPNp;

        public XbU7b(String str) {
            this.njNibPNp = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit eLbhX59K(String str, String str2, androidx.compose.ui.semantics.XR9Xco semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            androidx.compose.ui.semantics.AXWzg4r.eImdmIyv(semantics, str + ", " + str2, null);
            return Unit.INSTANCE;
        }

        public final void aXYSYCVY(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1913269190, i10, -1, "com.paytm.android.chat.ui.screen.MessageListingOnboarding.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MessageListingOnboarding.kt:486)");
            }
            int i11 = com.paytm.android.chat.LksRT6.chat_business_name;
            final String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(i11, sFMiYa, 0);
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
            sFMiYa.rJCQt16(-1633490746);
            boolean zMTWLV = sFMiYa.mTWLV(strAXYSYCVY) | sFMiYa.mTWLV(this.njNibPNp);
            final String str = this.njNibPNp;
            Object objSgXstV = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.screen.RVm1H
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Qx6rZux1.XbU7b.eLbhX59K(strAXYSYCVY, str, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYa.z3luKc(objSgXstV);
            }
            sFMiYa.uYRSwDm();
            float f10 = 16;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.animation.JQAVH.aXYSYCVY(AnimatedVisibility, androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.GU39Hcg.osx7Pl0E(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhOZ7qYn, true, (Function1) objSgXstV), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 2, null), fxz8mb.GU39Hcg.qLLw0g(1), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.borderNeutralWeak, sFMiYa, 0), sFMiYa, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10))), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.backgroundOffset2Medium, sFMiYa, 0), sFMiYa, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10))), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 2, null), androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null)), androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null)), null, 4, null), "mlp-onboarding-business-name-container");
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstDUI84 = mY3jR2.dUI84();
            String str2 = this.njNibPNp;
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), aAnYcstDUI84, sFMiYa, 48);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhEszJ2B0a);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR3.eszJ2B0a();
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            float f11 = 12;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f11)), sFMiYa, 6);
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(i11, sFMiYa, 0), androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(mY3jR, "mlp-onboarding-business-name-title"), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textNeutralMedium, sFMiYa, 0), sFMiYa, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a(), sFMiYa, 48, 0, 65528);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(2)), sFMiYa, 6);
            androidx.compose.ui.JQAVH jqavhGA0EO = androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR, null, false, 3, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR2.rjljd6i(), sFMiYa, 48);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhGA0EO);
            Function0 function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(str2 == null ? "" : str2, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(bcXKTU.eszJ2B0a(mY3jR, 1.0f, false), "mlp-onboarding-business-name"), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textNeutralStrong, sFMiYa, 0), sFMiYa, 0), 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, ((Xc.W7Cnq5) sFMiYa.gA0EO(Xc.XbU7b.uYRSwDm())).egsKh(), sFMiYa, 0, 3120, 55288);
            sFMiYa.dUI84();
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f11)), sFMiYa, 6);
            sFMiYa.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            aXYSYCVY((androidx.compose.animation.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final Unit aNB31q(androidx.compose.ui.JQAVH jqavh, String str, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        ydGaB1bU(jqavh, str, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final boolean bsO5Vo(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }

    public static final void c1pvtY(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    public static final Unit d3penA(String str, String str2, String str3, String str4, boolean z10, String str5, String str6, String str7, String str8, String str9, String str10, String str11, boolean z11, boolean z12, boolean z13, boolean z14, String str12, boolean z15, boolean z16, boolean z17, PayButtonView.MY3jR mY3jR, boolean z18, boolean z19, boolean z20, boolean z21, boolean z22, Function1 function1, Function0 function0, Function1 function2, Function0 function3, Function0 function4, Function0 function5, Function0 function6, String str13, String str14, String str15, String str16, String str17, int i10, int i11, int i12, int i13, androidx.compose.runtime.SFMiYa sFMiYa, int i14) {
        dUI84(str, str2, str3, str4, z10, str5, str6, str7, str8, str9, str10, str11, z11, z12, z13, z14, str12, z15, z16, z17, mY3jR, z18, z19, z20, z21, z22, function1, function0, function2, function3, function4, function5, function6, str13, str14, str15, str16, str17, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), androidx.compose.runtime.FOuNY.eszJ2B0a(i11), androidx.compose.runtime.FOuNY.eszJ2B0a(i12), androidx.compose.runtime.FOuNY.eszJ2B0a(i13));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r7v66 */
    /* JADX WARN: Type inference failed for: r7v67, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v71 */
    public static final void dUI84(final String str, final String initials, final String avatarBackgroundKey, final String title, final boolean z10, final String str2, final String str3, final String str4, final String str5, final String str6, final String str7, final String str8, final boolean z11, final boolean z12, final boolean z13, final boolean z14, final String str9, final boolean z15, final boolean z16, final boolean z17, final PayButtonView.MY3jR payButtonBackground, final boolean z18, final boolean z19, final boolean z20, final boolean z21, final boolean z22, final Function1 onPayBtnClick, final Function0 onScanClick, final Function1 onInviteBtnClick, final Function0 onMapperInviteBtnClick, final Function0 onInviteUnfilledBtnClick, final Function0 onDismissClick, final Function0 onProfileIconClick, final String str10, final String str11, final String str12, final String str13, String str14, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11, final int i12, final int i13) {
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        androidx.compose.runtime.FjjWA4N fjjWA4N;
        androidx.compose.runtime.FjjWA4N fjjWA4N2;
        androidx.compose.runtime.FjjWA4N fjjWA4N3;
        androidx.compose.runtime.FjjWA4N fjjWA4N4;
        androidx.compose.runtime.FjjWA4N fjjWA4N5;
        androidx.compose.runtime.FjjWA4N fjjWA4N6;
        androidx.compose.runtime.FjjWA4N fjjWA4N7;
        androidx.compose.runtime.FjjWA4N fjjWA4N8;
        androidx.compose.runtime.FjjWA4N fjjWA4N9;
        androidx.compose.runtime.FjjWA4N fjjWA4N10;
        androidx.compose.runtime.FjjWA4N fjjWA4N11;
        Object obj;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        int i20;
        float f10;
        androidx.compose.ui.JQAVH.MY3jR mY3jR;
        int i21;
        androidx.compose.runtime.FjjWA4N fjjWA4N12;
        androidx.compose.runtime.SFMiYa sFMiYa3;
        ?? r10;
        int i22;
        String str15;
        androidx.compose.ui.JQAVH.MY3jR mY3jR2;
        androidx.compose.runtime.SFMiYa sFMiYa4;
        Intrinsics.checkNotNullParameter(initials, "initials");
        Intrinsics.checkNotNullParameter(avatarBackgroundKey, "avatarBackgroundKey");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(payButtonBackground, "payButtonBackground");
        Intrinsics.checkNotNullParameter(onPayBtnClick, "onPayBtnClick");
        Intrinsics.checkNotNullParameter(onScanClick, "onScanClick");
        Intrinsics.checkNotNullParameter(onInviteBtnClick, "onInviteBtnClick");
        Intrinsics.checkNotNullParameter(onMapperInviteBtnClick, "onMapperInviteBtnClick");
        Intrinsics.checkNotNullParameter(onInviteUnfilledBtnClick, "onInviteUnfilledBtnClick");
        Intrinsics.checkNotNullParameter(onDismissClick, "onDismissClick");
        Intrinsics.checkNotNullParameter(onProfileIconClick, "onProfileIconClick");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1975062588);
        if ((i10 & 6) == 0) {
            i14 = i10 | (sFMiYaMK94T.mTWLV(str) ? 4 : 2);
        } else {
            i14 = i10;
        }
        if ((i10 & 48) == 0) {
            i14 |= sFMiYaMK94T.mTWLV(initials) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i14 |= sFMiYaMK94T.mTWLV(avatarBackgroundKey) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i14 |= sFMiYaMK94T.mTWLV(title) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i10 & 24576) == 0) {
            i14 |= sFMiYaMK94T.rtsRj(z10) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((196608 & i10) == 0) {
            i14 |= sFMiYaMK94T.mTWLV(str2) ? 131072 : 65536;
        }
        if ((i10 & 1572864) == 0) {
            i14 |= sFMiYaMK94T.mTWLV(str3) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i14 |= sFMiYaMK94T.mTWLV(str4) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i14 |= sFMiYaMK94T.mTWLV(str5) ? 67108864 : 33554432;
        }
        if ((i10 & 805306368) == 0) {
            i14 |= sFMiYaMK94T.mTWLV(str6) ? 536870912 : 268435456;
        }
        int i23 = i14;
        if ((i11 & 6) == 0) {
            i15 = i11 | (sFMiYaMK94T.mTWLV(str7) ? 4 : 2);
        } else {
            i15 = i11;
        }
        if ((i11 & 48) == 0) {
            i15 |= sFMiYaMK94T.mTWLV(str8) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i15 |= sFMiYaMK94T.rtsRj(z11) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i15 |= sFMiYaMK94T.rtsRj(z12) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 24576) == 0) {
            i15 |= sFMiYaMK94T.rtsRj(z13) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((i11 & 196608) == 0) {
            i15 |= sFMiYaMK94T.rtsRj(z14) ? 131072 : 65536;
        }
        if ((i11 & 1572864) == 0) {
            i15 |= sFMiYaMK94T.mTWLV(str9) ? 1048576 : 524288;
        }
        if ((i11 & 12582912) == 0) {
            i15 |= sFMiYaMK94T.rtsRj(z15) ? 8388608 : 4194304;
        }
        if ((i11 & 100663296) == 0) {
            i15 |= sFMiYaMK94T.rtsRj(z16) ? 67108864 : 33554432;
        }
        if ((i11 & 805306368) == 0) {
            i15 |= sFMiYaMK94T.rtsRj(z17) ? 536870912 : 268435456;
        }
        int i24 = i15;
        if ((i12 & 6) == 0) {
            i16 = (sFMiYaMK94T.n84TFkA9(payButtonBackground.ordinal()) ? 4 : 2) | i12;
        } else {
            i16 = i12;
        }
        if ((i12 & 48) == 0) {
            i17 = i16 | (sFMiYaMK94T.rtsRj(z18) ? 32 : 16);
        } else {
            i17 = i16;
        }
        if ((i12 & 384) == 0) {
            i17 |= sFMiYaMK94T.rtsRj(z19) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            i17 |= sFMiYaMK94T.rtsRj(z20) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i12 & 24576) == 0) {
            i17 |= sFMiYaMK94T.rtsRj(z21) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((i12 & 196608) == 0) {
            i17 |= sFMiYaMK94T.rtsRj(z22) ? 131072 : 65536;
        }
        if ((i12 & 1572864) == 0) {
            i17 |= sFMiYaMK94T.aNB31q(onPayBtnClick) ? 1048576 : 524288;
        }
        if ((i12 & 12582912) == 0) {
            i17 |= sFMiYaMK94T.aNB31q(onScanClick) ? 8388608 : 4194304;
        }
        if ((i12 & 100663296) == 0) {
            i17 |= sFMiYaMK94T.aNB31q(onInviteBtnClick) ? 67108864 : 33554432;
        }
        if ((i12 & 805306368) == 0) {
            i17 |= sFMiYaMK94T.aNB31q(onMapperInviteBtnClick) ? 536870912 : 268435456;
        }
        int i25 = i17;
        if ((i13 & 6) == 0) {
            i18 = i13 | (sFMiYaMK94T.aNB31q(onInviteUnfilledBtnClick) ? 4 : 2);
        } else {
            i18 = i13;
        }
        if ((i13 & 48) == 0) {
            i18 |= sFMiYaMK94T.aNB31q(onDismissClick) ? 32 : 16;
        }
        if ((i13 & 384) == 0) {
            i18 |= sFMiYaMK94T.aNB31q(onProfileIconClick) ? 256 : 128;
        }
        if ((i13 & 3072) == 0) {
            i18 |= sFMiYaMK94T.mTWLV(str10) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i13 & 24576) == 0) {
            i18 |= sFMiYaMK94T.mTWLV(str11) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((i13 & 196608) == 0) {
            i18 |= sFMiYaMK94T.mTWLV(str12) ? 131072 : 65536;
        }
        if ((i13 & 1572864) == 0) {
            i18 |= sFMiYaMK94T.mTWLV(str13) ? 1048576 : 524288;
        }
        if ((i13 & 12582912) == 0) {
            i18 |= sFMiYaMK94T.mTWLV(str14) ? 8388608 : 4194304;
        }
        int i26 = i18;
        if ((i23 & 306783379) == 306783378 && (306783379 & i24) == 306783378 && (306783379 & i25) == 306783378 && (4793491 & i26) == 4793490 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            str15 = str14;
            sFMiYa4 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1975062588, i23, i24, "com.paytm.android.chat.ui.screen.MessageListingOnboarding (MessageListingOnboarding.kt:148)");
            }
            androidx.compose.runtime.QwG7ExJ qwG7ExJJU0WYe = IGmZk.jU0WYe(sFMiYaMK94T, 0);
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR3 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR3.eszJ2B0a()) {
                objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N13 = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR3.eszJ2B0a()) {
                objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N14 = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (objSgXstV3 == mY3jR3.eszJ2B0a()) {
                objSgXstV3 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N15 = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (objSgXstV4 == mY3jR3.eszJ2B0a()) {
                i19 = 2;
                objSgXstV4 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV4);
            } else {
                i19 = 2;
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N16 = (androidx.compose.runtime.FjjWA4N) objSgXstV4;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (objSgXstV5 == mY3jR3.eszJ2B0a()) {
                androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, i19, null);
                sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl);
                objSgXstV5 = fjjWA4NIvfTYNl;
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N17 = (androidx.compose.runtime.FjjWA4N) objSgXstV5;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV6 = sFMiYaMK94T.sgXstV();
            if (objSgXstV6 == mY3jR3.eszJ2B0a()) {
                objSgXstV6 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV6);
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N18 = (androidx.compose.runtime.FjjWA4N) objSgXstV6;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV7 = sFMiYaMK94T.sgXstV();
            if (objSgXstV7 == mY3jR3.eszJ2B0a()) {
                objSgXstV7 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV7);
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N19 = (androidx.compose.runtime.FjjWA4N) objSgXstV7;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV8 = sFMiYaMK94T.sgXstV();
            if (objSgXstV8 == mY3jR3.eszJ2B0a()) {
                objSgXstV8 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV8);
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N20 = (androidx.compose.runtime.FjjWA4N) objSgXstV8;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV9 = sFMiYaMK94T.sgXstV();
            if (objSgXstV9 == mY3jR3.eszJ2B0a()) {
                objSgXstV9 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV9);
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N21 = (androidx.compose.runtime.FjjWA4N) objSgXstV9;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV10 = sFMiYaMK94T.sgXstV();
            if (objSgXstV10 == mY3jR3.eszJ2B0a()) {
                objSgXstV10 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV10);
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N22 = (androidx.compose.runtime.FjjWA4N) objSgXstV10;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV11 = sFMiYaMK94T.sgXstV();
            if (objSgXstV11 == mY3jR3.eszJ2B0a()) {
                objSgXstV11 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV11);
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N23 = (androidx.compose.runtime.FjjWA4N) objSgXstV11;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV12 = sFMiYaMK94T.sgXstV();
            if (objSgXstV12 == mY3jR3.eszJ2B0a()) {
                objSgXstV12 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV12);
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N24 = (androidx.compose.runtime.FjjWA4N) objSgXstV12;
            sFMiYaMK94T.uYRSwDm();
            Object[] objArr = {str2, str4, Boolean.valueOf(z19), str3, str5, str6, str8, Boolean.valueOf(z20), Boolean.valueOf(z12), Boolean.valueOf(z14)};
            sFMiYaMK94T.rJCQt16(-1224400529);
            boolean z23 = ((i24 & 57344) == 16384) | ((i25 & 7168) == 2048) | ((458752 & i23) == 131072) | ((29360128 & i23) == 8388608) | ((i25 & 896) == 256) | ((3670016 & i23) == 1048576) | ((234881024 & i23) == 67108864) | ((1879048192 & i23) == 536870912) | ((i24 & 112) == 32) | ((i26 & 7168) == 2048) | ((57344 & i26) == 16384) | ((458752 & i24) == 131072) | ((i24 & 7168) == 2048);
            Object objSgXstV13 = sFMiYaMK94T.sgXstV();
            if (z23 || objSgXstV13 == mY3jR3.eszJ2B0a()) {
                fjjWA4N = fjjWA4N14;
                fjjWA4N2 = fjjWA4N13;
                MY3jR mY3jR4 = new MY3jR(str2, str4, z19, str3, str5, str6, str8, z20, str10, str11, z14, z12, z13, fjjWA4N2, fjjWA4N, fjjWA4N15, fjjWA4N17, fjjWA4N18, fjjWA4N19, fjjWA4N20, fjjWA4N21, fjjWA4N16, fjjWA4N22, fjjWA4N23, fjjWA4N24, null);
                fjjWA4N3 = fjjWA4N15;
                fjjWA4N4 = fjjWA4N17;
                fjjWA4N5 = fjjWA4N18;
                fjjWA4N6 = fjjWA4N19;
                fjjWA4N7 = fjjWA4N20;
                fjjWA4N8 = fjjWA4N21;
                fjjWA4N9 = fjjWA4N22;
                fjjWA4N10 = fjjWA4N23;
                fjjWA4N11 = fjjWA4N24;
                sFMiYaMK94T.z3luKc(mY3jR4);
                objSgXstV13 = mY3jR4;
            } else {
                fjjWA4N11 = fjjWA4N24;
                fjjWA4N = fjjWA4N14;
                fjjWA4N2 = fjjWA4N13;
                fjjWA4N3 = fjjWA4N15;
                fjjWA4N4 = fjjWA4N17;
                fjjWA4N5 = fjjWA4N18;
                fjjWA4N6 = fjjWA4N19;
                fjjWA4N7 = fjjWA4N20;
                fjjWA4N8 = fjjWA4N21;
                fjjWA4N9 = fjjWA4N22;
                fjjWA4N10 = fjjWA4N23;
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.oZ7qYn(objArr, (Function2) objSgXstV13, sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH.MY3jR mY3jR5 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR5, 0.0f, 1, null), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.surface4, sFMiYaMK94T, 0), sFMiYaMK94T, 0), null, 2, null);
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR6 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR6.yxejkub(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR7 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR7.eszJ2B0a();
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR7.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR7.dUI84());
            Function2 function2AXYSYCVY = mY3jR7.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR7.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.foundation.VaiTyLF.osx7Pl0E(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR5, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, oZ7qYn(qwG7ExJJU0WYe) ? fxz8mb.GU39Hcg.qLLw0g(0) : fxz8mb.GU39Hcg.qLLw0g(70), 7, null), androidx.compose.foundation.VaiTyLF.eLbhX59K(0, sFMiYaMK94T, 0, 1), false, null, false, 14, null);
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.aXYSYCVY(), mY3jR6.qLLw0g(), sFMiYaMK94T, 6);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOsx7Pl0E2);
            Function0 function0EszJ2B0a2 = mY3jR7.eszJ2B0a();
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a, mY3jR7.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR7.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR7.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E3, mY3jR7.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV14 = sFMiYaMK94T.sgXstV();
            if (objSgXstV14 == mY3jR3.eszJ2B0a()) {
                obj = null;
                objSgXstV14 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(fxz8mb.NUIvmoc.aXYSYCVY(fxz8mb.NUIvmoc.aXYSYCVY.eszJ2B0a()), null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV14);
            } else {
                obj = null;
            }
            final androidx.compose.runtime.FjjWA4N fjjWA4N25 = (androidx.compose.runtime.FjjWA4N) objSgXstV14;
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR5, 0.0f, 1, obj);
            sFMiYaMK94T.rJCQt16(5004770);
            Object objSgXstV15 = sFMiYaMK94T.sgXstV();
            if (objSgXstV15 == mY3jR3.eszJ2B0a()) {
                objSgXstV15 = new Function1() { // from class: com.paytm.android.chat.ui.screen.Ln4GY
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Qx6rZux1.fk0tr(fjjWA4N25, (androidx.compose.ui.layout.Jg4Z0Io9) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV15);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.layout.AL02fFI.eszJ2B0a(jqavhOZ7qYn, (Function1) objSgXstV15);
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR6.uTIfLNK0(), false);
            int iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
            Function0 function0EszJ2B0a3 = mY3jR7.eszJ2B0a();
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn2, mY3jR7.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR7.dUI84());
            Function2 function2AXYSYCVY3 = mY3jR7.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E4, mY3jR7.osx7Pl0E());
            androidx.compose.ui.JQAVH jqavhQ1ORKN = com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.ui.NUIvmoc.eszJ2B0a(mY3jR5, 1.0f), fxz8mb.GU39Hcg.qLLw0g(64)), false, null, onProfileIconClick, 3, null);
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV16 = sFMiYaMK94T.sgXstV();
            if (objSgXstV16 == mY3jR3.eszJ2B0a()) {
                objSgXstV16 = new Function1() { // from class: com.paytm.android.chat.ui.screen.PmBelf
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return Qx6rZux1.z3luKc((androidx.compose.ui.semantics.XR9Xco) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV16);
            }
            sFMiYaMK94T.uYRSwDm();
            float f11 = 2;
            com.paytm.android.chat.ui.components.chat.Bv3FS.rjljd6i(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(androidx.compose.foundation.GU39Hcg.osx7Pl0E(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQ1ORKN, false, (Function1) objSgXstV16, 1, null), fxz8mb.GU39Hcg.qLLw0g(f11), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.oZ7qYn()), fxz8mb.GU39Hcg.qLLw0g(f11)), "mlp-onboarding-profile-avatar"), avatarBackgroundKey, initials, str, 0.0f, null, true, sFMiYaMK94T, ((i23 >> 3) & 112) | 1572864 | ((i23 << 3) & 896) | ((i23 << 9) & 7168), 48);
            sFMiYaMK94T.rJCQt16(-592394347);
            if (z18) {
                androidx.compose.ui.JQAVH jqavhDUI84 = bv3FS.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(androidx.compose.ui.NUIvmoc.eszJ2B0a(mY3jR5, 1.0f), false, null, onDismissClick, 3, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g((float) 42.75d), fxz8mb.GU39Hcg.qLLw0g((float) 26.75d), 0.0f, 9, null), fxz8mb.GU39Hcg.qLLw0g(24)), mY3jR6.uYRSwDm());
                i20 = 2;
                f10 = f11;
                androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.dismiss, sFMiYaMK94T, 0), yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_close, sFMiYaMK94T, 0), jqavhDUI84, null, null, 0.0f, androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.iconNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0, 2, null), sFMiYaMK94T, 0, 56);
                sFMiYa2 = sFMiYaMK94T;
            } else {
                sFMiYa2 = sFMiYaMK94T;
                i20 = 2;
                f10 = f11;
            }
            sFMiYa2.uYRSwDm();
            int i27 = ((Boolean) sFMiYa2.gA0EO(p007a3.LNd998w.osx7Pl0E())).booleanValue() ? Kc.AAnYcst.backgroundOffset1Strong : Kc.AAnYcst.backgroundOffset1Weak;
            int i28 = Kc.AAnYcst.backgroundNeutralInverse;
            float f12 = (float) 16;
            androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(com.paytm.android.chat.utils.compose.LNd998w.yxejkub(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(
            /*  JADX ERROR: Method code generation error
                jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0a7e: INVOKE (r3v53 'jqavhUYRSwDm' androidx.compose.ui.JQAVH) = 
                  (wrap androidx.compose.ui.JQAVH:0x0a71: INVOKE 
                  (wrap androidx.compose.ui.JQAVH:0x0a46: INVOKE 
                  (wrap androidx.compose.ui.JQAVH:0x0a32: INVOKE 
                  (wrap androidx.compose.ui.JQAVH:0x0a1f: INVOKE 
                  (wrap androidx.compose.ui.JQAVH:0x0a16: INVOKE 
                  (r13v11 androidx.compose.ui.JQAVH)
                  (r14v11 ?? I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY])
                  (1 int)
                  (r46v0 ?? I:??[OBJECT, ARRAY])
                 STATIC call: androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH, float, int, java.lang.Object):androidx.compose.ui.JQAVH A[MD:(androidx.compose.ui.JQAVH, float, int, java.lang.Object):androidx.compose.ui.JQAVH (m), WRAPPED] (LINE:192))
                  (wrap float:0x0a1b: INVOKE (r2v48 'f12' float) STATIC call: fxz8mb.GU39Hcg.qLLw0g(float):float A[MD:(float):float (m), WRAPPED] (LINE:193))
                  (r14v11 ?? I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY])
                  (r1v26 'i20' int)
                  (r46v0 ?? I:??[OBJECT, ARRAY])
                 STATIC call: androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.ui.JQAVH, float, float, int, java.lang.Object):androidx.compose.ui.JQAVH A[MD:(androidx.compose.ui.JQAVH, float, float, int, java.lang.Object):androidx.compose.ui.JQAVH (m), WRAPPED] (LINE:194))
                  (0.0f float)
                  (wrap float:0x0a24: INVOKE (wrap float:0x0a23: CAST (float) (32 ??[int, float, short, byte, char])) STATIC call: fxz8mb.GU39Hcg.qLLw0g(float):float A[MD:(float):float (m), WRAPPED] (LINE:195))
                  (0.0f float)
                  (0.0f float)
                  (13 int)
                  (null java.lang.Object)
                 STATIC call: androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH, float, float, float, float, int, java.lang.Object):androidx.compose.ui.JQAVH A[MD:(androidx.compose.ui.JQAVH, float, float, float, float, int, java.lang.Object):androidx.compose.ui.JQAVH (m), WRAPPED] (LINE:196))
                  (wrap long:0x0a3a: INVOKE 
                  (wrap int:0x0a36: INVOKE (r12v23 'i28' int), (r8v5 'sFMiYa2' androidx.compose.runtime.SFMiYa), (0 int) STATIC call: com.paytm.android.chat.utils.AppUtilKt.jAM6dcNA(int, androidx.compose.runtime.SFMiYa, int):int A[MD:(int, androidx.compose.runtime.SFMiYa, int):int (m), WRAPPED] (LINE:197))
                  (r8v5 'sFMiYa2' androidx.compose.runtime.SFMiYa)
                  (0 int)
                 STATIC call: yse280u.AAnYcst.eszJ2B0a(int, androidx.compose.runtime.SFMiYa, int):long A[MD:(int, androidx.compose.runtime.SFMiYa, int):long (m), WRAPPED] (LINE:197))
                  (wrap r11p5ikb.W7Cnq5:0x0a42: INVOKE 
                  (wrap float:0x0a3e: INVOKE (r2v48 'f12' float) STATIC call: fxz8mb.GU39Hcg.qLLw0g(float):float A[MD:(float):float (m), WRAPPED] (LINE:198))
                 STATIC call: r11p5ikb.GU39Hcg.ivfTYNl(float):r11p5ikb.W7Cnq5 A[MD:(float):r11p5ikb.W7Cnq5 (m), WRAPPED] (LINE:199))
                 STATIC call: androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.ui.JQAVH, long, androidx.compose.ui.graphics.H2DWl):androidx.compose.ui.JQAVH A[MD:(androidx.compose.ui.JQAVH, long, androidx.compose.ui.graphics.H2DWl):androidx.compose.ui.JQAVH (m), WRAPPED] (LINE:200))
                  (r77v0 'z11' boolean)
                  (wrap long:0x0a4e: INVOKE 
                  (wrap int:0x0a4a: INVOKE (r12v23 'i28' int), (r8v5 'sFMiYa2' androidx.compose.runtime.SFMiYa), (0 int) STATIC call: com.paytm.android.chat.utils.AppUtilKt.jAM6dcNA(int, androidx.compose.runtime.SFMiYa, int):int A[MD:(int, androidx.compose.runtime.SFMiYa, int):int (m), WRAPPED] (LINE:201))
                  (r8v5 'sFMiYa2' androidx.compose.runtime.SFMiYa)
                  (0 int)
                 STATIC call: yse280u.AAnYcst.eszJ2B0a(int, androidx.compose.runtime.SFMiYa, int):long A[MD:(int, androidx.compose.runtime.SFMiYa, int):long (m), WRAPPED] (LINE:201))
                  (wrap androidx.compose.ui.graphics.H2DWl:?: TERNARY null = ((wrap int:0x0000: ARITH (52 int) & (4 int) A[WRAPPED] (LINE:1)) != (0 int)) ? (wrap ??:0x000f: INVOKE 
                  (wrap float:0x0007: INVOKE (10 int) STATIC call: fxz8mb.GU39Hcg.qLLw0g(float):float A[MD:(float):float (m), WRAPPED] (LINE:8))
                 STATIC call: r11p5ikb.GU39Hcg.ivfTYNl(float):r11p5ikb.W7Cnq5 A[MD:(float):r11p5ikb.W7Cnq5 (m), WRAPPED] (LINE:12)) : (null androidx.compose.ui.graphics.H2DWl))
                  (wrap c3.MY3jR:?: TERNARY null = ((wrap int:0x0013: ARITH (52 int) & (8 int) A[WRAPPED] (LINE:20)) != (0 int)) ? (wrap ??:0x0027: INVOKE 
                  (wrap c3.MY3jR$MY3jR:0x0017: SGET  A[WRAPPED] (LINE:24) c3.MY3jR.eszJ2B0a c3.MY3jR$MY3jR)
                  (wrap long:0x001b: INVOKE 
                  (wrap androidx.compose.ui.graphics.ANa7XE$MY3jR:0x0019: SGET  A[WRAPPED] (LINE:26) androidx.compose.ui.graphics.ANa7XE.aXYSYCVY androidx.compose.ui.graphics.ANa7XE$MY3jR)
                 VIRTUAL call: androidx.compose.ui.graphics.ANa7XE.MY3jR.dUI84():long A[MD:():long (m), WRAPPED] (LINE:28))
                  (null androidx.compose.animation.core.QChIE25g)
                  (0.0f float)
                  (6 int)
                  (null java.lang.Object)
                 STATIC call: com.paytm.android.chat.utils.compose.Lx1jI.aXYSYCVY(c3.MY3jR$MY3jR, long, androidx.compose.animation.core.QChIE25g, float, int, java.lang.Object):c3.MY3jR A[MD:(c3.MY3jR$MY3jR, long, androidx.compose.animation.core.QChIE25g, float, int, java.lang.Object):c3.MY3jR (m), WRAPPED] (LINE:36)) : (wrap c3.MY3jR:0x0a61: INVOKE 
                  (wrap c3.MY3jR$MY3jR:0x0a52: SGET  A[WRAPPED] (LINE:202) c3.MY3jR.eszJ2B0a c3.MY3jR$MY3jR)
                  (wrap long:0x0a58: INVOKE 
                  (wrap int:0x0a54: INVOKE (r9v59 'i27' int), (r8v5 'sFMiYa2' androidx.compose.runtime.SFMiYa), (0 int) STATIC call: com.paytm.android.chat.utils.AppUtilKt.jAM6dcNA(int, androidx.compose.runtime.SFMiYa, int):int A[MD:(int, androidx.compose.runtime.SFMiYa, int):int (m), WRAPPED] (LINE:203))
                  (r8v5 'sFMiYa2' androidx.compose.runtime.SFMiYa)
                  (0 int)
                 STATIC call: yse280u.AAnYcst.eszJ2B0a(int, androidx.compose.runtime.SFMiYa, int):long A[MD:(int, androidx.compose.runtime.SFMiYa, int):long (m), WRAPPED] (LINE:203))
                  (null androidx.compose.animation.core.QChIE25g)
                  (0.0f float)
                  (6 int)
                  (null java.lang.Object)
                 STATIC call: com.paytm.android.chat.utils.compose.Lx1jI.aXYSYCVY(c3.MY3jR$MY3jR, long, androidx.compose.animation.core.QChIE25g, float, int, java.lang.Object):c3.MY3jR A[MD:(c3.MY3jR$MY3jR, long, androidx.compose.animation.core.QChIE25g, float, int, java.lang.Object):c3.MY3jR (m), WRAPPED] (LINE:204)))
                  (wrap kotlin.jvm.functions.Function3:?: TERNARY null = ((wrap int:0x002b: ARITH (52 int) & (16 int) A[WRAPPED] (LINE:44)) != (0 int)) ? (wrap ??:0x0031: SGET  A[WRAPPED] (LINE:48) com.paytm.android.chat.utils.compose.LNd998w.LNd998w.njNibPNp com.paytm.android.chat.utils.compose.LNd998w$LNd998w) : (null kotlin.jvm.functions.Function3))
                  (wrap kotlin.jvm.functions.Function3:?: TERNARY null = ((wrap int:0x0035: ARITH (52 int) & (32 int) A[WRAPPED] (LINE:54)) != (0 int)) ? (wrap ??:0x003b: SGET  A[WRAPPED] (LINE:58) com.paytm.android.chat.utils.compose.LNd998w.N1vNRFSd.njNibPNp com.paytm.android.chat.utils.compose.LNd998w$N1vNRFSd) : (null kotlin.jvm.functions.Function3))
                 STATIC call: com.paytm.android.chat.utils.compose.LNd998w.yxejkub(androidx.compose.ui.JQAVH, boolean, long, androidx.compose.ui.graphics.H2DWl, c3.MY3jR, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3):androidx.compose.ui.JQAVH A[MD:(androidx.compose.ui.JQAVH, boolean, long, androidx.compose.ui.graphics.H2DWl, c3.MY3jR, kotlin.jvm.functions.Function3, kotlin.jvm.functions.Function3):androidx.compose.ui.JQAVH (m), WRAPPED] (LINE:68))
                  (0.0f float)
                  (0.0f float)
                  (0.0f float)
                  (wrap float:0x0a75: INVOKE (r2v48 'f12' float) STATIC call: fxz8mb.GU39Hcg.qLLw0g(float):float A[MD:(float):float (m), WRAPPED] (LINE:206))
                  (7 int)
                  (null java.lang.Object)
                 STATIC call: androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH, float, float, float, float, int, java.lang.Object):androidx.compose.ui.JQAVH A[DECLARE_VAR, MD:(androidx.compose.ui.JQAVH, float, float, float, float, int, java.lang.Object):androidx.compose.ui.JQAVH (m)] (LINE:207) in method: com.paytm.android.chat.ui.screen.Qx6rZux1.dUI84(java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, boolean, java.lang.String, boolean, boolean, boolean, com.paytm.android.chat.view.PayButtonView$MY3jR, boolean, boolean, boolean, boolean, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, androidx.compose.runtime.SFMiYa, int, int, int, int):void, file: classes9.dex
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.dex.regions.Region.generate(Region.java:35)
                	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r13v11 androidx.compose.ui.JQAVH
                	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                */
            /*
                Method dump skipped, instruction units count: 4221
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.ui.screen.Qx6rZux1.dUI84(java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean, boolean, boolean, boolean, java.lang.String, boolean, boolean, boolean, com.paytm.android.chat.view.PayButtonView$MY3jR, boolean, boolean, boolean, boolean, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, androidx.compose.runtime.SFMiYa, int, int, int, int):void");
        }

        public static final boolean eImdmIyv(androidx.compose.runtime.FjjWA4N fjjWA4N) {
            return ((Boolean) fjjWA4N.getValue()).booleanValue();
        }

        public static final boolean eTQUrp(androidx.compose.runtime.FjjWA4N fjjWA4N) {
            return ((Boolean) fjjWA4N.getValue()).booleanValue();
        }

        public static final void f4bPf(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
            fjjWA4N.setValue(Boolean.valueOf(z10));
        }

        public static final Unit fk0tr(androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.ui.layout.Jg4Z0Io9 it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
            gA0EO(fjjWA4N, it2.aXYSYCVY());
            return Unit.INSTANCE;
        }

        public static final void gA0EO(androidx.compose.runtime.FjjWA4N fjjWA4N, long j10) {
            fjjWA4N.setValue(fxz8mb.NUIvmoc.aXYSYCVY(j10));
        }

        public static final boolean jAM6dcNA(androidx.compose.runtime.FjjWA4N fjjWA4N) {
            return ((Boolean) fjjWA4N.getValue()).booleanValue();
        }

        public static final long jdF33N(androidx.compose.runtime.FjjWA4N fjjWA4N) {
            return ((fxz8mb.NUIvmoc) fjjWA4N.getValue()).zPJpxWz();
        }

        public static final void mK94T(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
            fjjWA4N.setValue(Boolean.valueOf(z10));
        }

        public static final boolean mTWLV(androidx.compose.runtime.FjjWA4N fjjWA4N) {
            return ((Boolean) fjjWA4N.getValue()).booleanValue();
        }

        public static final boolean myMyVU(androidx.compose.runtime.FjjWA4N fjjWA4N) {
            return ((Boolean) fjjWA4N.getValue()).booleanValue();
        }

        public static final void n84TFkA9(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
            fjjWA4N.setValue(Boolean.valueOf(z10));
        }

        public static final void nyeBEo(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
            fjjWA4N.setValue(Boolean.valueOf(z10));
        }

        public static final boolean oZ7qYn(androidx.compose.runtime.QwG7ExJ qwG7ExJ) {
            return ((Boolean) qwG7ExJ.getValue()).booleanValue();
        }

        public static final boolean oyaOvpOs(androidx.compose.runtime.FjjWA4N fjjWA4N) {
            return ((Boolean) fjjWA4N.getValue()).booleanValue();
        }

        public static final void q1ORKN(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
            fjjWA4N.setValue(Boolean.valueOf(z10));
        }

        public static final boolean qLLw0g(androidx.compose.runtime.FjjWA4N fjjWA4N) {
            return ((Boolean) fjjWA4N.getValue()).booleanValue();
        }

        public static final void rJCQt16(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
            fjjWA4N.setValue(Boolean.valueOf(z10));
        }

        public static final boolean rjljd6i(androidx.compose.runtime.FjjWA4N fjjWA4N) {
            return ((Boolean) fjjWA4N.getValue()).booleanValue();
        }

        public static final void rtsRj(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
            fjjWA4N.setValue(Boolean.valueOf(z10));
        }

        public static final void sMxPLer(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
            fjjWA4N.setValue(Boolean.valueOf(z10));
        }

        public static final void sgXstV(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
            fjjWA4N.setValue(Boolean.valueOf(z10));
        }

        public static final boolean uTIfLNK0(androidx.compose.runtime.FjjWA4N fjjWA4N) {
            return ((Boolean) fjjWA4N.getValue()).booleanValue();
        }

        public static final void uYRSwDm(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
            fjjWA4N.setValue(Boolean.valueOf(z10));
        }

        public static final boolean wtGiK9b(androidx.compose.runtime.FjjWA4N fjjWA4N) {
            return ((Boolean) fjjWA4N.getValue()).booleanValue();
        }

        public static final void ydGaB1bU(androidx.compose.ui.JQAVH jqavh, final String str, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
            final androidx.compose.ui.JQAVH jqavh2;
            int i12;
            androidx.compose.runtime.SFMiYa sFMiYa2;
            androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-717822933);
            int i13 = i11 & 1;
            if (i13 != 0) {
                i12 = i10 | 6;
                jqavh2 = jqavh;
            } else if ((i10 & 6) == 0) {
                jqavh2 = jqavh;
                i12 = i10 | (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2);
            } else {
                jqavh2 = jqavh;
                i12 = i10;
            }
            if ((i11 & 2) != 0) {
                i12 |= 48;
            } else if ((i10 & 48) == 0) {
                i12 |= sFMiYaMK94T.mTWLV(str) ? 32 : 16;
            }
            if ((i12 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
                sFMiYaMK94T.qLLw0g();
                sFMiYa2 = sFMiYaMK94T;
            } else {
                androidx.compose.ui.JQAVH jqavh3 = i13 != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh2;
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-717822933, i12, -1, "com.paytm.android.chat.ui.screen.OnboardingNoteText (MessageListingOnboarding.kt:1007)");
                }
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.ui.JQAVH jqavh4 = jqavh3;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(str, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), "mlp-onboarding-note"), AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralModerate, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), sFMiYa2, (i12 >> 3) & 14, 0, 65016);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh2 = jqavh4;
            }
            androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.screen.TL9Sj
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Qx6rZux1.aNB31q(jqavh2, str, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }

        public static final boolean yxejkub(androidx.compose.runtime.FjjWA4N fjjWA4N) {
            return ((Boolean) fjjWA4N.getValue()).booleanValue();
        }

        public static final Unit z3luKc(androidx.compose.ui.semantics.XR9Xco semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
            return Unit.INSTANCE;
        }

        public static final void zPJpxWz(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
            fjjWA4N.setValue(Boolean.valueOf(z10));
        }

        public static final int ceTXybVl(int i10) {
            return i10;
        }

        public static final int egsKh(int i10) {
            return i10;
        }
    }
