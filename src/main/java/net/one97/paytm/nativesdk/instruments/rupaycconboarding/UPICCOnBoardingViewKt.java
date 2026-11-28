package net.one97.paytm.nativesdk.instruments.rupaycconboarding;

import android.content.Context;
import androidx.compose.foundation.O0DWnU;
import androidx.compose.foundation.layout.BcXKTU;
import androidx.compose.foundation.layout.Bv3FS;
import androidx.compose.foundation.layout.CPitRVD;
import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.foundation.layout.FjjWA4N;
import androidx.compose.foundation.layout.HicDZW;
import androidx.compose.foundation.layout.N1vNRFSd;
import androidx.compose.foundation.layout.O5Z56VT6;
import androidx.compose.foundation.layout.Q5YIo;
import androidx.compose.foundation.layout.VI3TfJlk;
import androidx.compose.foundation.layout.VaiTyLF;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.material3.IvVqPzQ;
import androidx.compose.material3.RNKsLmd;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.Lx1jI;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.RkdvoZ;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.GU39Hcg;
import androidx.compose.ui.JQAVH;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.painter.LNd998w;
import androidx.compose.ui.layout.UvR31Td;
import androidx.compose.ui.node.W7Cnq5;
import androidx.compose.ui.text.ZTkvew3;
import androidx.compose.ui.text.font.IMpOqqn;
import androidx.compose.ui.text.font.JmXmcSi;
import androidx.compose.ui.text.font.ZKBAd;
import androidx.compose.ui.text.style.AXWzg4r;
import fxz8mb.XR9Xco;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.Requester.TransactionProcessor;
import net.one97.paytm.nativesdk.common.theme.SafeColors;
import net.one97.paytm.nativesdk.instruments.Instruments;
import net.one97.paytm.nativesdk.instruments.ProceedButtonInfo;
import yse280u.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u000f\u0010\u0005\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/rupaycconboarding/UPICCOnBoardingView;", "upiccOnBoardingView", "", "UPICCOnBoardingView", "(Lnet/one97/paytm/nativesdk/instruments/rupaycconboarding/UPICCOnBoardingView;Landroidx/compose/runtime/SFMiYa;I)V", "PreviewUPICCOnBoardingView", "(Landroidx/compose/runtime/SFMiYa;I)V", "nativesdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class UPICCOnBoardingViewKt {
    public static final void PreviewUPICCOnBoardingView(SFMiYa sFMiYa, final int i10) {
        SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1425290559);
        if (i10 == 0 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(1425290559, i10, -1, "net.one97.paytm.nativesdk.instruments.rupaycconboarding.PreviewUPICCOnBoardingView (UPICCOnBoardingView.kt:181)");
            }
            Context context = DirectPaymentBL.getInstance().getPaytmBaseView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            UPICCOnBoardingView(new UPICCOnBoardingView(context, new Instruments()), sFMiYaMK94T, 0);
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.instruments.rupaycconboarding.RFQ3AA8
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UPICCOnBoardingViewKt.PreviewUPICCOnBoardingView$lambda$9(i10, (SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PreviewUPICCOnBoardingView$lambda$9(int i10, SFMiYa sFMiYa, int i11) {
        PreviewUPICCOnBoardingView(sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final void UPICCOnBoardingView(final UPICCOnBoardingView upiccOnBoardingView, SFMiYa sFMiYa, final int i10) {
        int i11;
        Intrinsics.checkNotNullParameter(upiccOnBoardingView, "upiccOnBoardingView");
        SFMiYa sFMiYaMK94T = sFMiYa.mK94T(88626189);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(upiccOnBoardingView) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(88626189, i11, -1, "net.one97.paytm.nativesdk.instruments.rupaycconboarding.UPICCOnBoardingView (UPICCOnBoardingView.kt:91)");
            }
            JQAVH.MY3jR mY3jR = JQAVH.eszJ2B0a;
            JQAVH jqavhOZ7qYn = Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
            int i12 = R.dimen.dimen_16dp;
            float fEszJ2B0a = XbU7b.eszJ2B0a(i12, sFMiYaMK94T, 0);
            int i13 = R.dimen.dimen_12dp;
            JQAVH jqavhUTIfLNK0 = Db8eU7XV.uTIfLNK0(jqavhOZ7qYn, fEszJ2B0a, XbU7b.eszJ2B0a(i13, sFMiYaMK94T, 0), XbU7b.eszJ2B0a(i12, sFMiYaMK94T, 0), XbU7b.eszJ2B0a(i13, sFMiYaMK94T, 0));
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = mY3jR2.rjljd6i();
            N1vNRFSd n1vNRFSd = N1vNRFSd.eszJ2B0a;
            UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(n1vNRFSd.ivfTYNl(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYaMK94T, 54);
            int iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            JQAVH jqavhOsx7Pl0E = GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUTIfLNK0);
            W7Cnq5.MY3jR mY3jR3 = W7Cnq5.dUI84;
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
            JQAVH jqavhIvfTYNl = CPitRVD.ivfTYNl(BcXKTU.eszJ2B0a, mY3jR, 1.0f, false, 2, null);
            UvR31Td uvR31TdAXYSYCVY2 = VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR2.rjljd6i(), sFMiYaMK94T, 48);
            int iEszJ2B0a2 = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            JQAVH jqavhOsx7Pl0E2 = GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl);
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
            JQAVH jqavhJAM6dcNA = Wg91SLQ.jAM6dcNA(Db8eU7XV.uYRSwDm(mY3jR, 0.0f, XbU7b.eszJ2B0a(R.dimen.dimen_4dp, sFMiYaMK94T, 0), 0.0f, 0.0f, 13, null), XbU7b.eszJ2B0a(R.dimen.dimen_48dp, sFMiYaMK94T, 0));
            UvR31Td uvR31TdOZ7qYn = HicDZW.oZ7qYn(mY3jR2.ivfTYNl(), false);
            int iEszJ2B0a3 = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            JQAVH jqavhOsx7Pl0E3 = GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhJAM6dcNA);
            Function0 function0EszJ2B0a3 = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            SFMiYa sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR3.dUI84());
            Function2 function2AXYSYCVY3 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR3.osx7Pl0E());
            Bv3FS bv3FS = Bv3FS.eszJ2B0a;
            LNd998w lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(R.drawable.ic_upi_cc_onboarding, sFMiYaMK94T, 0);
            int i14 = R.string.pg_pay_with_rupay_credit_card;
            O0DWnU.eszJ2B0a(lNd998wELbhX59K, yse280u.JQAVH.aXYSYCVY(i14, sFMiYaMK94T, 0), Db8eU7XV.zPJpxWz(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.jAM6dcNA(mY3jR, XbU7b.eszJ2B0a(R.dimen.dimen_32dp, sFMiYaMK94T, 0)), r11p5ikb.GU39Hcg.oZ7qYn()), XbU7b.eszJ2B0a(R.dimen.dimen_2dp, sFMiYaMK94T, 0)), null, androidx.compose.ui.layout.Lx1jI.eszJ2B0a.ivfTYNl(), 0.0f, null, sFMiYaMK94T, 24576, 104);
            sFMiYaMK94T.dUI84();
            FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR, XbU7b.eszJ2B0a(i13, sFMiYaMK94T, 0)), sFMiYaMK94T, 0);
            androidx.compose.ui.text.font.Gyx10a.aXYSYCVY(JmXmcSi.aXYSYCVY(R.font.roboto_medium, ZKBAd.vo5p9AUA.oZ7qYn(), IMpOqqn.aXYSYCVY.aXYSYCVY(), 0, 8, null));
            UvR31Td uvR31TdEszJ2B0a = VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR2.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a4 = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
            JQAVH jqavhOsx7Pl0E4 = GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR);
            Function0 function0EszJ2B0a4 = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            SFMiYa sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp4, mY3jR3.dUI84());
            Function2 function2AXYSYCVY4 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a4.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a4.sgXstV(), Integer.valueOf(iEszJ2B0a4))) {
                sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E4, mY3jR3.osx7Pl0E());
            O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
            String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(i14, sFMiYaMK94T, 0);
            long jRjljd6i = XR9Xco.rjljd6i(16);
            SafeColors safeColors = SafeColors.INSTANCE;
            long jM1963colorwmQWz5c = safeColors.m1963colorwmQWz5c(Kc.AAnYcst.textNeutralStrong, R.color.pg_text_neutral_strong, sFMiYaMK94T, 384);
            AXWzg4r.MY3jR mY3jR4 = AXWzg4r.eszJ2B0a;
            IvVqPzQ.aXYSYCVY(strAXYSYCVY, null, jM1963colorwmQWz5c, jRjljd6i, null, null, null, 0L, null, null, 0L, mY3jR4.aXYSYCVY(), false, 2, 0, null, null, sFMiYaMK94T, 3072, 3120, 120818);
            FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(5)), sFMiYaMK94T, 6);
            IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(R.string.pg_pay_to_win_cashback, sFMiYaMK94T, 0), null, 0L, XR9Xco.rjljd6i(14), null, null, null, 0L, null, null, 0L, mY3jR4.aXYSYCVY(), false, 0, 0, null, ZTkvew3.ivfTYNl(RNKsLmd.eszJ2B0a.eLbhX59K(sFMiYaMK94T, RNKsLmd.aXYSYCVY).eLbhX59K(), ANa7XE.aXYSYCVY.eLbhX59K(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYaMK94T, 3072, 48, 63478);
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.dUI84();
            FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR, XbU7b.eszJ2B0a(i13, sFMiYaMK94T, 0)), sFMiYaMK94T, 0);
            JQAVH jqavhRjljd6i = Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(30));
            UvR31Td uvR31TdAXYSYCVY3 = VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR2.rjljd6i(), sFMiYaMK94T, 48);
            int iEszJ2B0a5 = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
            JQAVH jqavhOsx7Pl0E5 = GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i);
            Function0 function0EszJ2B0a5 = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a5);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            SFMiYa sFMiYaEszJ2B0a5 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, uvR31TdAXYSYCVY3, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, rkdvoZZDWsfFRp5, mY3jR3.dUI84());
            Function2 function2AXYSYCVY5 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a5.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a5.sgXstV(), Integer.valueOf(iEszJ2B0a5))) {
                sFMiYaEszJ2B0a5.z3luKc(Integer.valueOf(iEszJ2B0a5));
                sFMiYaEszJ2B0a5.eLbhX59K(Integer.valueOf(iEszJ2B0a5), function2AXYSYCVY5);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, jqavhOsx7Pl0E5, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.JQAVH jqavhEszJ2B0a = androidx.compose.foundation.Lx1jI.eszJ2B0a(fxz8mb.GU39Hcg.qLLw0g(1), safeColors.m1963colorwmQWz5c(Kc.AAnYcst.borderOffset2Strong, R.color.pg_border_offset2_strong, sFMiYaMK94T, 384));
            androidx.compose.material3.N1vNRFSd n1vNRFSdAXYSYCVY = androidx.compose.material3.XbU7b.eszJ2B0a.aXYSYCVY(safeColors.m1963colorwmQWz5c(Kc.AAnYcst.borderOffset2Medium, R.color.pg_border_offset2_medium, sFMiYaMK94T, 384), safeColors.m1963colorwmQWz5c(Kc.AAnYcst.textPrimaryStrong, R.color.pg_text_primary_strong, sFMiYaMK94T, 384), 0L, 0L, sFMiYaMK94T, androidx.compose.material3.XbU7b.yxejkub << 12, 12);
            float f10 = 10;
            float f11 = 0;
            Q5YIo q5YIoZDWsfFRp = Db8eU7XV.zDWsfFRp(fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f11));
            sFMiYaMK94T.rJCQt16(-710978734);
            boolean zANB31q = sFMiYaMK94T.aNB31q(upiccOnBoardingView);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (zANB31q || objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function0() { // from class: net.one97.paytm.nativesdk.instruments.rupaycconboarding.MY3jR
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return UPICCOnBoardingViewKt.UPICCOnBoardingView$lambda$6$lambda$5$lambda$4$lambda$3(upiccOnBoardingView);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.material3.GU39Hcg.aXYSYCVY((Function0) objSgXstV, null, false, null, n1vNRFSdAXYSYCVY, null, jqavhEszJ2B0a, q5YIoZDWsfFRp, null, ComposableSingletons$UPICCOnBoardingViewKt.INSTANCE.m1964getLambda1$nativesdk_release(), sFMiYaMK94T, 817889280, 302);
            sFMiYaMK94T = sFMiYaMK94T;
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.dUI84();
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.nativesdk.instruments.rupaycconboarding.AAnYcst
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return UPICCOnBoardingViewKt.UPICCOnBoardingView$lambda$7(upiccOnBoardingView, i10, (SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UPICCOnBoardingView$lambda$6$lambda$5$lambda$4$lambda$3(UPICCOnBoardingView uPICCOnBoardingView) {
        uPICCOnBoardingView.onProceedButtonClicked(new ProceedButtonInfo(new TransactionProcessor(null, null)));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UPICCOnBoardingView$lambda$7(UPICCOnBoardingView uPICCOnBoardingView, int i10, SFMiYa sFMiYa, int i11) {
        UPICCOnBoardingView(uPICCOnBoardingView, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }
}
