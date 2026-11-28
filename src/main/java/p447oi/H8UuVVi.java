package p447oi;

import Mg.W7Cnq5;
import Xc.XbU7b;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.compose.foundation.layout.BcXKTU;
import androidx.compose.foundation.layout.CPitRVD;
import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.foundation.layout.HicDZW;
import androidx.compose.foundation.layout.N1vNRFSd;
import androidx.compose.foundation.layout.O5Z56VT6;
import androidx.compose.foundation.layout.VI3TfJlk;
import androidx.compose.foundation.layout.VaiTyLF;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.material3.Qq2TyU2J;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.Lx1jI;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.RkdvoZ;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.JQAVH;
import androidx.compose.ui.RFQ3AA8;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.H2DWl;
import androidx.compose.ui.graphics.IvVqPzQ;
import androidx.compose.ui.graphics.LuF0Mbnr;
import androidx.compose.ui.layout.UvR31Td;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.S9Hj6Bxi;
import androidx.compose.ui.semantics.AXWzg4r;
import androidx.compose.ui.semantics.JmXmcSi;
import androidx.compose.ui.semantics.VVpVRy;
import androidx.compose.ui.semantics.XR9Xco;
import androidx.compose.ui.viewinterop.LNd998w;
import com.airbnb.lottie.LottieAnimationView;
import com.paytm.network.utils.RedirectTrail;
import easypay.manager.Constants;
import fxz8mb.GU39Hcg;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.passbook.Bv3FS;
import net.one97.paytm.passbook.Gyx10a;
import net.one97.paytm.passbook.common.compose.CuakH3s9;
import net.one97.paytm.passbook.common.compose.GMtmhHQ;
import net.one97.paytm.passbook.uthlisting.spendbar.model.MonthlySpendBar;
import net.one97.paytm.passbook.uthlisting.spendbar.model.SpendBarSegment;
import net.one97.paytm.passbook.utility.AL02fFI;
import net.one97.paytm.passbook.utility.BgOcqi;
import net.one97.paytm.passbook.utility.GTMLoader;
import net.one97.paytm.passbook.utility.NUIvmoc;
import net.one97.paytm.passbook.utility.VX4rr;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class H8UuVVi {
    public static final List eszJ2B0a = CollectionsKt.listOf((Object[]) new ANa7XE[]{ANa7XE.rjljd6i(IvVqPzQ.zDWsfFRp(4284010930L)), ANa7XE.rjljd6i(IvVqPzQ.zDWsfFRp(4285965025L)), ANa7XE.rjljd6i(IvVqPzQ.zDWsfFRp(4294948483L)), ANa7XE.rjljd6i(IvVqPzQ.zDWsfFRp(4284507634L))});

    public static final Unit bsO5Vo(Mg.H8UuVVi.MY3jR mY3jR, int i10, SFMiYa sFMiYa, int i11) {
        n84TFkA9(mY3jR, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final LottieAnimationView c1pvtY(Context context, final Function0 function0, Context it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        LottieAnimationView lottieAnimationView = new LottieAnimationView(context);
        lottieAnimationView.setContentDescription(context.getString(Gyx10a.a11y_open_promotion));
        lottieAnimationView.setImportantForAccessibility(1);
        lottieAnimationView.setOnClickListener(new View.OnClickListener() { // from class: oi.SFMiYa
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                H8UuVVi.eImdmIyv(function0, view);
            }
        });
        return lottieAnimationView;
    }

    public static final void eImdmIyv(Function0 function0, View view) {
        function0.invoke();
    }

    public static final Unit eTQUrp(XR9Xco clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    public static final long fk0tr(int i10) {
        List list = eszJ2B0a;
        return ((ANa7XE) list.get(RangesKt.coerceIn(i10, 0, CollectionsKt.getLastIndex(list)))).sMxPLer();
    }

    public static final boolean gA0EO(Mg.H8UuVVi h8UuVVi, MonthlySpendBar monthlySpendBar, boolean z10) {
        return (monthlySpendBar == null || z10 || !(h8UuVVi instanceof Mg.H8UuVVi.RFQ3AA8)) ? false : true;
    }

    public static final Unit jAM6dcNA(MonthlySpendBar monthlySpendBar, JQAVH jqavh, boolean z10, int i10, int i11, SFMiYa sFMiYa, int i12) {
        rJCQt16(monthlySpendBar, jqavh, z10, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit jdF33N(W7Cnq5 w7Cnq5, JQAVH jqavh, boolean z10, boolean z11, Function0 function0, int i10, int i11, SFMiYa sFMiYa, int i12) {
        wtGiK9b(w7Cnq5, jqavh, z10, z11, function0, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit mK94T(FjjWA4N fjjWA4N, LottieAnimationView animationView) {
        Intrinsics.checkNotNullParameter(animationView, "animationView");
        if (!((Boolean) fjjWA4N.getValue()).booleanValue()) {
            NUIvmoc.m7KrVcu(animationView, GTMLoader.eszJ2B0a.gGesuy64());
            animationView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            animationView.setRepeatCount(1);
            animationView.playAnimation();
        }
        fjjWA4N.setValue(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static final Unit mTWLV(String str, XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        JmXmcSi.eszJ2B0a(semantics, true);
        AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
        AXWzg4r.akPTh9t(semantics, str);
        return Unit.INSTANCE;
    }

    public static final void n84TFkA9(final Mg.H8UuVVi.MY3jR mY3jR, SFMiYa sFMiYa, final int i10) {
        int i11;
        SFMiYa sFMiYa2;
        SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-321244515);
        if ((i10 & 6) == 0) {
            i11 = i10 | (sFMiYaMK94T.mTWLV(mY3jR) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-321244515, i11, -1, "net.one97.paytm.passbook.uthlisting.ui.widget.SpendSummaryErrorState (TxnMonthHeader.kt:470)");
            }
            if (mY3jR.zDWsfFRp()) {
                sFMiYaMK94T.rJCQt16(-1056422424);
                JQAVH.MY3jR mY3jR2 = JQAVH.eszJ2B0a;
                JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(Db8eU7XV.uYRSwDm(Wg91SLQ.rjljd6i(mY3jR2, GU39Hcg.qLLw0g(52)), 0.0f, 0.0f, GU39Hcg.qLLw0g(17), 0.0f, 11, null), "net.one97.paytm:id/txn-month-spend-error");
                N1vNRFSd n1vNRFSd = N1vNRFSd.eszJ2B0a;
                N1vNRFSd.XbU7b xbU7bAXYSYCVY = n1vNRFSd.aXYSYCVY();
                RFQ3AA8.MY3jR mY3jR3 = RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdEszJ2B0a = VI3TfJlk.eszJ2B0a(xbU7bAXYSYCVY, mY3jR3.zPJpxWz(), sFMiYaMK94T, 54);
                int iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR4 = androidx.compose.ui.node.W7Cnq5.dUI84;
                Function0 function0EszJ2B0a = mY3jR4.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR4.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR4.dUI84());
                Function2 function2AXYSYCVY = mY3jR4.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR4.osx7Pl0E());
                O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(Gyx10a.pb_money_spent_month_header, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(mY3jR2, "net.one97.paytm:id/txn-month-spend-error-text"), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Bv3FS.textNeutralModerate, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(XbU7b.uYRSwDm())).rtsRj(), sFMiYaMK94T, 48, 0, 65528);
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR2, GU39Hcg.qLLw0g(2)), sFMiYaMK94T, 6);
                UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR3.rjljd6i(), sFMiYaMK94T, 48);
                int iEszJ2B0a2 = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR2);
                Function0 function0EszJ2B0a2 = mY3jR4.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR4.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR4.dUI84());
                Function2 function2AXYSYCVY2 = mY3jR4.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR4.osx7Pl0E());
                BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(Gyx10a.pb_monthly_spend_refresh, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(mY3jR2, "net.one97.paytm:id/txn-month-spend-error-cta"), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Bv3FS.textPrimaryMedium, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(XbU7b.uYRSwDm())).rtsRj(), sFMiYa2, 48, 0, 65528);
                Qq2TyU2J.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(net.one97.paytm.passbook.SFMiYa.reload, sFMiYa2, 0), yse280u.JQAVH.aXYSYCVY(Gyx10a.a11y_refresh, sFMiYa2, 0), S9Hj6Bxi.eszJ2B0a(Wg91SLQ.jAM6dcNA(mY3jR2, GU39Hcg.qLLw0g(16)), "net.one97.paytm:id/txn-month-spend-error-icon"), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Bv3FS.iconPrimaryMedium, sFMiYa2, 0), sFMiYa2, 384, 0);
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                sFMiYa2.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(-1054848802);
                Integer numELbhX59K = mY3jR.eLbhX59K();
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(numELbhX59K != null ? numELbhX59K.intValue() : Gyx10a.pb_monthly_spend_default_error_msg, sFMiYaMK94T, 0), Db8eU7XV.uYRSwDm(S9Hj6Bxi.eszJ2B0a(JQAVH.eszJ2B0a, "net.one97.paytm:id/txn-month-spend-error-text-disabled"), 0.0f, 0.0f, GU39Hcg.qLLw0g(17), 0.0f, 11, null), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Bv3FS.textNeutralMedium, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(XbU7b.uYRSwDm())).rtsRj(), sFMiYa2, 48, 0, 65528);
                sFMiYa2.uYRSwDm();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: oi.O5Z56VT6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return H8UuVVi.bsO5Vo(mY3jR, i10, (SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit nyeBEo(Mg.H8UuVVi.RFQ3AA8 rfq3aa8, String str, Function0 function0, int i10, SFMiYa sFMiYa, int i11) {
        sMxPLer(rfq3aa8, str, function0, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit oyaOvpOs(SpendBarSegment spendBarSegment, int i10, SFMiYa sFMiYa, int i11) {
        rtsRj(spendBarSegment, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0340  */
    /* JADX WARN: Code duplicated, block: B:104:0x0348  */
    /* JADX WARN: Code duplicated, block: B:107:0x0355  */
    /* JADX WARN: Code duplicated, block: B:108:0x0364  */
    /* JADX WARN: Code duplicated, block: B:112:0x037d  */
    /* JADX WARN: Code duplicated, block: B:115:0x0388  */
    /* JADX WARN: Code duplicated, block: B:119:0x0241 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0052  */
    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:32:0x005e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0061  */
    /* JADX WARN: Code duplicated, block: B:37:0x006a  */
    /* JADX WARN: Code duplicated, block: B:42:0x0078 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x007a  */
    /* JADX WARN: Code duplicated, block: B:45:0x007f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0086  */
    /* JADX WARN: Code duplicated, block: B:51:0x009b  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:58:0x010b  */
    /* JADX WARN: Code duplicated, block: B:59:0x010f  */
    /* JADX WARN: Code duplicated, block: B:62:0x012e  */
    /* JADX WARN: Code duplicated, block: B:64:0x013c  */
    /* JADX WARN: Code duplicated, block: B:67:0x0197  */
    /* JADX WARN: Code duplicated, block: B:70:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:71:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:74:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:76:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:80:0x0202  */
    /* JADX WARN: Code duplicated, block: B:82:0x020a  */
    /* JADX WARN: Code duplicated, block: B:85:0x0217  */
    /* JADX WARN: Code duplicated, block: B:89:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:92:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:93:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:96:0x0304  */
    /* JADX WARN: Code duplicated, block: B:98:0x0312  */
    public static final void rJCQt16(MonthlySpendBar monthlySpendBar, JQAVH jqavh, boolean z10, SFMiYa sFMiYa, final int i10, final int i11) {
        MonthlySpendBar monthlySpendBar2;
        int i12;
        JQAVH jqavh2;
        int i13;
        boolean z11;
        int i14;
        JQAVH jqavhZDWsfFRp;
        float f10;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        BcXKTU bcXKTU;
        int i15;
        int iEszJ2B0a3;
        Function0 function0EszJ2B0a3;
        SFMiYa sFMiYaEszJ2B0a3;
        Function2 function2AXYSYCVY3;
        int i16;
        final JQAVH jqavh3;
        final boolean z12;
        OTtpwH oTtpwHNyeBEo;
        SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1716771662);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            monthlySpendBar2 = monthlySpendBar;
        } else if ((i10 & 6) == 0) {
            monthlySpendBar2 = monthlySpendBar;
            i12 = (sFMiYaMK94T.aNB31q(monthlySpendBar2) ? 4 : 2) | i10;
        } else {
            monthlySpendBar2 = monthlySpendBar;
            i12 = i10;
        }
        int i17 = i11 & 2;
        if (i17 == 0) {
            if ((i10 & 48) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & 384) == 0) {
                    z11 = z10;
                    if (sFMiYaMK94T.rtsRj(z11)) {
                        i14 = 256;
                    } else {
                        i14 = 128;
                    }
                    i12 |= i14;
                }
                if ((i12 & 147) == 146 || !sFMiYaMK94T.aXYSYCVY()) {
                    if (i17 != 0) {
                        jqavh2 = JQAVH.eszJ2B0a;
                    }
                    if (i13 != 0) {
                        z11 = true;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1716771662, i12, -1, "net.one97.paytm.passbook.uthlisting.ui.widget.MonthlySpendBarSection (TxnMonthHeader.kt:271)");
                    }
                    JQAVH jqavhOZ7qYn = Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, null);
                    sFMiYaMK94T.rJCQt16(1666165656);
                    if (z11) {
                        jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(JQAVH.eszJ2B0a, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Bv3FS.backgroundOffset2Medium, sFMiYaMK94T, 0), null, 2, null);
                    } else {
                        jqavhZDWsfFRp = JQAVH.eszJ2B0a;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    JQAVH jqavhIvfTYNl = jqavhOZ7qYn.ivfTYNl(jqavhZDWsfFRp);
                    float f11 = 17;
                    float fQLLw0g = GU39Hcg.qLLw0g(f11);
                    float fQLLw0g2 = GU39Hcg.qLLw0g(f11);
                    f10 = 12;
                    JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(Db8eU7XV.uYRSwDm(jqavhIvfTYNl, fQLLw0g, 0.0f, fQLLw0g2, GU39Hcg.qLLw0g(f10), 2, null), "net.one97.paytm:id/txn-month-spend-bar");
                    N1vNRFSd n1vNRFSd = N1vNRFSd.eszJ2B0a;
                    N1vNRFSd.VVpVRy vVpVRyOZ7qYn = n1vNRFSd.oZ7qYn();
                    RFQ3AA8.MY3jR mY3jR = RFQ3AA8.eszJ2B0a;
                    UvR31Td uvR31TdEszJ2B0a = VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, mY3jR.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                    JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR2.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR2.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                    function2AXYSYCVY = mY3jR2.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                    O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
                    float f12 = 8;
                    JQAVH jqavhEszJ2B0a2 = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(JQAVH.eszJ2B0a, 0.0f, 1, null), GU39Hcg.qLLw0g(15)), r11p5ikb.GU39Hcg.ivfTYNl(GU39Hcg.qLLw0g(f12)));
                    UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR.q1ORKN(), sFMiYaMK94T, 0);
                    iEszJ2B0a2 = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                    JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a2);
                    function0EszJ2B0a2 = mY3jR2.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR2.dUI84());
                    function2AXYSYCVY2 = mY3jR2.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR2.osx7Pl0E());
                    bcXKTU = BcXKTU.eszJ2B0a;
                    sFMiYaMK94T.rJCQt16(240042241);
                    i15 = 0;
                    for (Object obj : monthlySpendBar2.getSegments()) {
                        int i18 = i15 + 1;
                        if (i15 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        SpendBarSegment spendBarSegment = (SpendBarSegment) obj;
                        sFMiYaMK94T.rJCQt16(240043544);
                        if (i15 > 0) {
                            HicDZW.eszJ2B0a(S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(Wg91SLQ.sMxPLer(Wg91SLQ.zDWsfFRp(JQAVH.eszJ2B0a, 0.0f, 1, null), GU39Hcg.qLLw0g(1)), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Bv3FS.surface1, sFMiYaMK94T, 0), null, 2, null), "net.one97.paytm:id/txn-month-spend-bar-separator"), sFMiYaMK94T, 0);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(CPitRVD.ivfTYNl(bcXKTU, Wg91SLQ.zDWsfFRp(JQAVH.eszJ2B0a, 0.0f, 1, null), RangesKt.coerceAtLeast(spendBarSegment.getFraction(), 0.001f), false, 2, null), fk0tr(spendBarSegment.getColorIndex()), null, 2, null), sFMiYaMK94T, 0);
                        i15 = i18;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.dUI84();
                    JQAVH.MY3jR mY3jR3 = JQAVH.eszJ2B0a;
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR3, GU39Hcg.qLLw0g(f12)), sFMiYaMK94T, 6);
                    JQAVH jqavhEszJ2B0a3 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.VaiTyLF.aXYSYCVY(Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), androidx.compose.foundation.VaiTyLF.eLbhX59K(0, sFMiYaMK94T, 0, 1), false, null, false, 14, null), "net.one97.paytm:id/txn-month-spend-bar-legends");
                    UvR31Td uvR31TdAXYSYCVY2 = VaiTyLF.aXYSYCVY(N1vNRFSd.eszJ2B0a.dUI84(), RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 48);
                    iEszJ2B0a3 = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                    JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a3);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR4 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a3 = mY3jR4.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdAXYSYCVY2, mY3jR4.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR4.dUI84());
                    function2AXYSYCVY3 = mY3jR4.aXYSYCVY();
                    if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                        sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                        sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR4.osx7Pl0E());
                    BcXKTU bcXKTU2 = BcXKTU.eszJ2B0a;
                    sFMiYaMK94T.rJCQt16(240076558);
                    i16 = 0;
                    for (Object obj2 : monthlySpendBar2.getSegments()) {
                        int i19 = i16 + 1;
                        if (i16 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        SpendBarSegment spendBarSegment2 = (SpendBarSegment) obj2;
                        sFMiYaMK94T.rJCQt16(240078071);
                        if (i16 > 0) {
                            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(JQAVH.eszJ2B0a, GU39Hcg.qLLw0g(f10)), sFMiYaMK94T, 6);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        rtsRj(spendBarSegment2, sFMiYaMK94T, 0);
                        i16 = i19;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.dUI84();
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                } else {
                    sFMiYaMK94T.qLLw0g();
                }
                jqavh3 = jqavh2;
                z12 = z11;
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    final MonthlySpendBar monthlySpendBar3 = monthlySpendBar2;
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: oi.NUIvmoc
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj3, Object obj4) {
                            return H8UuVVi.jAM6dcNA(monthlySpendBar3, jqavh3, z12, i10, i11, (SFMiYa) obj3, ((Integer) obj4).intValue());
                        }
                    });
                }
            }
            i12 |= 384;
            z11 = z10;
            if ((i12 & 147) == 146) {
                if (i17 != 0) {
                    jqavh2 = JQAVH.eszJ2B0a;
                }
                if (i13 != 0) {
                    z11 = true;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1716771662, i12, -1, "net.one97.paytm.passbook.uthlisting.ui.widget.MonthlySpendBarSection (TxnMonthHeader.kt:271)");
                }
                JQAVH jqavhOZ7qYn2 = Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, null);
                sFMiYaMK94T.rJCQt16(1666165656);
                if (z11) {
                    jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(JQAVH.eszJ2B0a, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Bv3FS.backgroundOffset2Medium, sFMiYaMK94T, 0), null, 2, null);
                } else {
                    jqavhZDWsfFRp = JQAVH.eszJ2B0a;
                }
                sFMiYaMK94T.uYRSwDm();
                JQAVH jqavhIvfTYNl2 = jqavhOZ7qYn2.ivfTYNl(jqavhZDWsfFRp);
                float f13 = 17;
                float fQLLw0g3 = GU39Hcg.qLLw0g(f13);
                float fQLLw0g4 = GU39Hcg.qLLw0g(f13);
                f10 = 12;
                JQAVH jqavhEszJ2B0a4 = S9Hj6Bxi.eszJ2B0a(Db8eU7XV.uYRSwDm(jqavhIvfTYNl2, fQLLw0g3, 0.0f, fQLLw0g4, GU39Hcg.qLLw0g(f10), 2, null), "net.one97.paytm:id/txn-month-spend-bar");
                N1vNRFSd n1vNRFSd2 = N1vNRFSd.eszJ2B0a;
                N1vNRFSd.VVpVRy vVpVRyOZ7qYn2 = n1vNRFSd2.oZ7qYn();
                RFQ3AA8.MY3jR mY3jR5 = RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdEszJ2B0a2 = VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn2, mY3jR5.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a4);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR6 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR6.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a2, mY3jR6.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp4, mY3jR6.dUI84());
                function2AXYSYCVY = mY3jR6.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E4, mY3jR6.osx7Pl0E());
                O5Z56VT6 o5z56vt7 = O5Z56VT6.eszJ2B0a;
                float f14 = 8;
                JQAVH jqavhEszJ2B0a5 = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(JQAVH.eszJ2B0a, 0.0f, 1, null), GU39Hcg.qLLw0g(15)), r11p5ikb.GU39Hcg.ivfTYNl(GU39Hcg.qLLw0g(f14)));
                UvR31Td uvR31TdAXYSYCVY3 = VaiTyLF.aXYSYCVY(n1vNRFSd2.dUI84(), mY3jR5.q1ORKN(), sFMiYaMK94T, 0);
                iEszJ2B0a2 = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
                JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a5);
                function0EszJ2B0a2 = mY3jR6.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY3, mY3jR6.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp5, mY3jR6.dUI84());
                function2AXYSYCVY2 = mY3jR6.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E5, mY3jR6.osx7Pl0E());
                bcXKTU = BcXKTU.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(240042241);
                i15 = 0;
                while (r0.hasNext()) {
                    int i110 = i15 + 1;
                    if (i15 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    SpendBarSegment spendBarSegment3 = (SpendBarSegment) obj;
                    sFMiYaMK94T.rJCQt16(240043544);
                    if (i15 > 0) {
                        HicDZW.eszJ2B0a(S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(Wg91SLQ.sMxPLer(Wg91SLQ.zDWsfFRp(JQAVH.eszJ2B0a, 0.0f, 1, null), GU39Hcg.qLLw0g(1)), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Bv3FS.surface1, sFMiYaMK94T, 0), null, 2, null), "net.one97.paytm:id/txn-month-spend-bar-separator"), sFMiYaMK94T, 0);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(CPitRVD.ivfTYNl(bcXKTU, Wg91SLQ.zDWsfFRp(JQAVH.eszJ2B0a, 0.0f, 1, null), RangesKt.coerceAtLeast(spendBarSegment3.getFraction(), 0.001f), false, 2, null), fk0tr(spendBarSegment3.getColorIndex()), null, 2, null), sFMiYaMK94T, 0);
                    i15 = i110;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                JQAVH.MY3jR mY3jR7 = JQAVH.eszJ2B0a;
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR7, GU39Hcg.qLLw0g(f14)), sFMiYaMK94T, 6);
                JQAVH jqavhEszJ2B0a6 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.VaiTyLF.aXYSYCVY(Wg91SLQ.oZ7qYn(mY3jR7, 0.0f, 1, null), androidx.compose.foundation.VaiTyLF.eLbhX59K(0, sFMiYaMK94T, 0, 1), false, null, false, 14, null), "net.one97.paytm:id/txn-month-spend-bar-legends");
                UvR31Td uvR31TdAXYSYCVY4 = VaiTyLF.aXYSYCVY(N1vNRFSd.eszJ2B0a.dUI84(), RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 48);
                iEszJ2B0a3 = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
                JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a6);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR8 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a3 = mY3jR8.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdAXYSYCVY4, mY3jR8.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp6, mY3jR8.dUI84());
                function2AXYSYCVY3 = mY3jR8.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                } else {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E6, mY3jR8.osx7Pl0E());
                BcXKTU bcXKTU3 = BcXKTU.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(240076558);
                i16 = 0;
                while (r0.hasNext()) {
                    int i111 = i16 + 1;
                    if (i16 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    SpendBarSegment spendBarSegment4 = (SpendBarSegment) obj2;
                    sFMiYaMK94T.rJCQt16(240078071);
                    if (i16 > 0) {
                        androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(JQAVH.eszJ2B0a, GU39Hcg.qLLw0g(f10)), sFMiYaMK94T, 6);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    rtsRj(spendBarSegment4, sFMiYaMK94T, 0);
                    i16 = i111;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            } else {
                if (i17 != 0) {
                    jqavh2 = JQAVH.eszJ2B0a;
                }
                if (i13 != 0) {
                    z11 = true;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1716771662, i12, -1, "net.one97.paytm.passbook.uthlisting.ui.widget.MonthlySpendBarSection (TxnMonthHeader.kt:271)");
                }
                JQAVH jqavhOZ7qYn3 = Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, null);
                sFMiYaMK94T.rJCQt16(1666165656);
                if (z11) {
                    jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(JQAVH.eszJ2B0a, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Bv3FS.backgroundOffset2Medium, sFMiYaMK94T, 0), null, 2, null);
                } else {
                    jqavhZDWsfFRp = JQAVH.eszJ2B0a;
                }
                sFMiYaMK94T.uYRSwDm();
                JQAVH jqavhIvfTYNl3 = jqavhOZ7qYn3.ivfTYNl(jqavhZDWsfFRp);
                float f15 = 17;
                float fQLLw0g5 = GU39Hcg.qLLw0g(f15);
                float fQLLw0g6 = GU39Hcg.qLLw0g(f15);
                f10 = 12;
                JQAVH jqavhEszJ2B0a7 = S9Hj6Bxi.eszJ2B0a(Db8eU7XV.uYRSwDm(jqavhIvfTYNl3, fQLLw0g5, 0.0f, fQLLw0g6, GU39Hcg.qLLw0g(f10), 2, null), "net.one97.paytm:id/txn-month-spend-bar");
                N1vNRFSd n1vNRFSd3 = N1vNRFSd.eszJ2B0a;
                N1vNRFSd.VVpVRy vVpVRyOZ7qYn3 = n1vNRFSd3.oZ7qYn();
                RFQ3AA8.MY3jR mY3jR9 = RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdEszJ2B0a3 = VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn3, mY3jR9.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
                JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a7);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR10 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR10.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a3, mY3jR10.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp7, mY3jR10.dUI84());
                function2AXYSYCVY = mY3jR10.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E7, mY3jR10.osx7Pl0E());
                O5Z56VT6 o5z56vt8 = O5Z56VT6.eszJ2B0a;
                float f16 = 8;
                JQAVH jqavhEszJ2B0a8 = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(JQAVH.eszJ2B0a, 0.0f, 1, null), GU39Hcg.qLLw0g(15)), r11p5ikb.GU39Hcg.ivfTYNl(GU39Hcg.qLLw0g(f16)));
                UvR31Td uvR31TdAXYSYCVY5 = VaiTyLF.aXYSYCVY(n1vNRFSd3.dUI84(), mY3jR9.q1ORKN(), sFMiYaMK94T, 0);
                iEszJ2B0a2 = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp8 = sFMiYaMK94T.zDWsfFRp();
                JQAVH jqavhOsx7Pl0E8 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a8);
                function0EszJ2B0a2 = mY3jR10.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY5, mY3jR10.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp8, mY3jR10.dUI84());
                function2AXYSYCVY2 = mY3jR10.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E8, mY3jR10.osx7Pl0E());
                bcXKTU = BcXKTU.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(240042241);
                i15 = 0;
                while (r0.hasNext()) {
                    int i112 = i15 + 1;
                    if (i15 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    SpendBarSegment spendBarSegment5 = (SpendBarSegment) obj;
                    sFMiYaMK94T.rJCQt16(240043544);
                    if (i15 > 0) {
                        HicDZW.eszJ2B0a(S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(Wg91SLQ.sMxPLer(Wg91SLQ.zDWsfFRp(JQAVH.eszJ2B0a, 0.0f, 1, null), GU39Hcg.qLLw0g(1)), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Bv3FS.surface1, sFMiYaMK94T, 0), null, 2, null), "net.one97.paytm:id/txn-month-spend-bar-separator"), sFMiYaMK94T, 0);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(CPitRVD.ivfTYNl(bcXKTU, Wg91SLQ.zDWsfFRp(JQAVH.eszJ2B0a, 0.0f, 1, null), RangesKt.coerceAtLeast(spendBarSegment5.getFraction(), 0.001f), false, 2, null), fk0tr(spendBarSegment5.getColorIndex()), null, 2, null), sFMiYaMK94T, 0);
                    i15 = i112;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                JQAVH.MY3jR mY3jR11 = JQAVH.eszJ2B0a;
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR11, GU39Hcg.qLLw0g(f16)), sFMiYaMK94T, 6);
                JQAVH jqavhEszJ2B0a9 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.VaiTyLF.aXYSYCVY(Wg91SLQ.oZ7qYn(mY3jR11, 0.0f, 1, null), androidx.compose.foundation.VaiTyLF.eLbhX59K(0, sFMiYaMK94T, 0, 1), false, null, false, 14, null), "net.one97.paytm:id/txn-month-spend-bar-legends");
                UvR31Td uvR31TdAXYSYCVY6 = VaiTyLF.aXYSYCVY(N1vNRFSd.eszJ2B0a.dUI84(), RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 48);
                iEszJ2B0a3 = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp9 = sFMiYaMK94T.zDWsfFRp();
                JQAVH jqavhOsx7Pl0E9 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a9);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR12 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a3 = mY3jR12.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdAXYSYCVY6, mY3jR12.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp9, mY3jR12.dUI84());
                function2AXYSYCVY3 = mY3jR12.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                } else {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E9, mY3jR12.osx7Pl0E());
                BcXKTU bcXKTU4 = BcXKTU.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(240076558);
                i16 = 0;
                while (r0.hasNext()) {
                    int i113 = i16 + 1;
                    if (i16 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    SpendBarSegment spendBarSegment6 = (SpendBarSegment) obj2;
                    sFMiYaMK94T.rJCQt16(240078071);
                    if (i16 > 0) {
                        androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(JQAVH.eszJ2B0a, GU39Hcg.qLLw0g(f10)), sFMiYaMK94T, 6);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    rtsRj(spendBarSegment6, sFMiYaMK94T, 0);
                    i16 = i113;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
            jqavh3 = jqavh2;
            z12 = z11;
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                final MonthlySpendBar monthlySpendBar4 = monthlySpendBar2;
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: oi.NUIvmoc
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        return H8UuVVi.jAM6dcNA(monthlySpendBar4, jqavh3, z12, i10, i11, (SFMiYa) obj3, ((Integer) obj4).intValue());
                    }
                });
            }
        }
        i12 |= 48;
        jqavh2 = jqavh;
        i13 = i11 & 4;
        if (i13 != 0) {
            if ((i10 & 384) == 0) {
                z11 = z10;
                if (sFMiYaMK94T.rtsRj(z11)) {
                    i14 = 256;
                } else {
                    i14 = 128;
                }
                i12 |= i14;
            }
            if ((i12 & 147) == 146) {
                if (i17 != 0) {
                    jqavh2 = JQAVH.eszJ2B0a;
                }
                if (i13 != 0) {
                    z11 = true;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1716771662, i12, -1, "net.one97.paytm.passbook.uthlisting.ui.widget.MonthlySpendBarSection (TxnMonthHeader.kt:271)");
                }
                JQAVH jqavhOZ7qYn4 = Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, null);
                sFMiYaMK94T.rJCQt16(1666165656);
                if (z11) {
                    jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(JQAVH.eszJ2B0a, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Bv3FS.backgroundOffset2Medium, sFMiYaMK94T, 0), null, 2, null);
                } else {
                    jqavhZDWsfFRp = JQAVH.eszJ2B0a;
                }
                sFMiYaMK94T.uYRSwDm();
                JQAVH jqavhIvfTYNl4 = jqavhOZ7qYn4.ivfTYNl(jqavhZDWsfFRp);
                float f17 = 17;
                float fQLLw0g7 = GU39Hcg.qLLw0g(f17);
                float fQLLw0g8 = GU39Hcg.qLLw0g(f17);
                f10 = 12;
                JQAVH jqavhEszJ2B0a10 = S9Hj6Bxi.eszJ2B0a(Db8eU7XV.uYRSwDm(jqavhIvfTYNl4, fQLLw0g7, 0.0f, fQLLw0g8, GU39Hcg.qLLw0g(f10), 2, null), "net.one97.paytm:id/txn-month-spend-bar");
                N1vNRFSd n1vNRFSd4 = N1vNRFSd.eszJ2B0a;
                N1vNRFSd.VVpVRy vVpVRyOZ7qYn4 = n1vNRFSd4.oZ7qYn();
                RFQ3AA8.MY3jR mY3jR13 = RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdEszJ2B0a4 = VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn4, mY3jR13.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp10 = sFMiYaMK94T.zDWsfFRp();
                JQAVH jqavhOsx7Pl0E10 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a10);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR14 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR14.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a4, mY3jR14.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp10, mY3jR14.dUI84());
                function2AXYSYCVY = mY3jR14.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E10, mY3jR14.osx7Pl0E());
                O5Z56VT6 o5z56vt9 = O5Z56VT6.eszJ2B0a;
                float f18 = 8;
                JQAVH jqavhEszJ2B0a11 = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(JQAVH.eszJ2B0a, 0.0f, 1, null), GU39Hcg.qLLw0g(15)), r11p5ikb.GU39Hcg.ivfTYNl(GU39Hcg.qLLw0g(f18)));
                UvR31Td uvR31TdAXYSYCVY7 = VaiTyLF.aXYSYCVY(n1vNRFSd4.dUI84(), mY3jR13.q1ORKN(), sFMiYaMK94T, 0);
                iEszJ2B0a2 = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp11 = sFMiYaMK94T.zDWsfFRp();
                JQAVH jqavhOsx7Pl0E11 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a11);
                function0EszJ2B0a2 = mY3jR14.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY7, mY3jR14.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp11, mY3jR14.dUI84());
                function2AXYSYCVY2 = mY3jR14.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E11, mY3jR14.osx7Pl0E());
                bcXKTU = BcXKTU.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(240042241);
                i15 = 0;
                while (r0.hasNext()) {
                    int i114 = i15 + 1;
                    if (i15 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    SpendBarSegment spendBarSegment7 = (SpendBarSegment) obj;
                    sFMiYaMK94T.rJCQt16(240043544);
                    if (i15 > 0) {
                        HicDZW.eszJ2B0a(S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(Wg91SLQ.sMxPLer(Wg91SLQ.zDWsfFRp(JQAVH.eszJ2B0a, 0.0f, 1, null), GU39Hcg.qLLw0g(1)), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Bv3FS.surface1, sFMiYaMK94T, 0), null, 2, null), "net.one97.paytm:id/txn-month-spend-bar-separator"), sFMiYaMK94T, 0);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(CPitRVD.ivfTYNl(bcXKTU, Wg91SLQ.zDWsfFRp(JQAVH.eszJ2B0a, 0.0f, 1, null), RangesKt.coerceAtLeast(spendBarSegment7.getFraction(), 0.001f), false, 2, null), fk0tr(spendBarSegment7.getColorIndex()), null, 2, null), sFMiYaMK94T, 0);
                    i15 = i114;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                JQAVH.MY3jR mY3jR15 = JQAVH.eszJ2B0a;
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR15, GU39Hcg.qLLw0g(f18)), sFMiYaMK94T, 6);
                JQAVH jqavhEszJ2B0a12 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.VaiTyLF.aXYSYCVY(Wg91SLQ.oZ7qYn(mY3jR15, 0.0f, 1, null), androidx.compose.foundation.VaiTyLF.eLbhX59K(0, sFMiYaMK94T, 0, 1), false, null, false, 14, null), "net.one97.paytm:id/txn-month-spend-bar-legends");
                UvR31Td uvR31TdAXYSYCVY8 = VaiTyLF.aXYSYCVY(N1vNRFSd.eszJ2B0a.dUI84(), RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 48);
                iEszJ2B0a3 = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp12 = sFMiYaMK94T.zDWsfFRp();
                JQAVH jqavhOsx7Pl0E12 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a12);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR16 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a3 = mY3jR16.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdAXYSYCVY8, mY3jR16.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp12, mY3jR16.dUI84());
                function2AXYSYCVY3 = mY3jR16.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                } else {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E12, mY3jR16.osx7Pl0E());
                BcXKTU bcXKTU5 = BcXKTU.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(240076558);
                i16 = 0;
                while (r0.hasNext()) {
                    int i115 = i16 + 1;
                    if (i16 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    SpendBarSegment spendBarSegment8 = (SpendBarSegment) obj2;
                    sFMiYaMK94T.rJCQt16(240078071);
                    if (i16 > 0) {
                        androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(JQAVH.eszJ2B0a, GU39Hcg.qLLw0g(f10)), sFMiYaMK94T, 6);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    rtsRj(spendBarSegment8, sFMiYaMK94T, 0);
                    i16 = i115;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            } else {
                if (i17 != 0) {
                    jqavh2 = JQAVH.eszJ2B0a;
                }
                if (i13 != 0) {
                    z11 = true;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1716771662, i12, -1, "net.one97.paytm.passbook.uthlisting.ui.widget.MonthlySpendBarSection (TxnMonthHeader.kt:271)");
                }
                JQAVH jqavhOZ7qYn5 = Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, null);
                sFMiYaMK94T.rJCQt16(1666165656);
                if (z11) {
                    jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(JQAVH.eszJ2B0a, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Bv3FS.backgroundOffset2Medium, sFMiYaMK94T, 0), null, 2, null);
                } else {
                    jqavhZDWsfFRp = JQAVH.eszJ2B0a;
                }
                sFMiYaMK94T.uYRSwDm();
                JQAVH jqavhIvfTYNl5 = jqavhOZ7qYn5.ivfTYNl(jqavhZDWsfFRp);
                float f19 = 17;
                float fQLLw0g9 = GU39Hcg.qLLw0g(f19);
                float fQLLw0g10 = GU39Hcg.qLLw0g(f19);
                f10 = 12;
                JQAVH jqavhEszJ2B0a13 = S9Hj6Bxi.eszJ2B0a(Db8eU7XV.uYRSwDm(jqavhIvfTYNl5, fQLLw0g9, 0.0f, fQLLw0g10, GU39Hcg.qLLw0g(f10), 2, null), "net.one97.paytm:id/txn-month-spend-bar");
                N1vNRFSd n1vNRFSd5 = N1vNRFSd.eszJ2B0a;
                N1vNRFSd.VVpVRy vVpVRyOZ7qYn5 = n1vNRFSd5.oZ7qYn();
                RFQ3AA8.MY3jR mY3jR17 = RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdEszJ2B0a5 = VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn5, mY3jR17.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp13 = sFMiYaMK94T.zDWsfFRp();
                JQAVH jqavhOsx7Pl0E13 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a13);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR18 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR18.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a5, mY3jR18.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp13, mY3jR18.dUI84());
                function2AXYSYCVY = mY3jR18.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E13, mY3jR18.osx7Pl0E());
                O5Z56VT6 o5z56vt10 = O5Z56VT6.eszJ2B0a;
                float f110 = 8;
                JQAVH jqavhEszJ2B0a14 = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(JQAVH.eszJ2B0a, 0.0f, 1, null), GU39Hcg.qLLw0g(15)), r11p5ikb.GU39Hcg.ivfTYNl(GU39Hcg.qLLw0g(f110)));
                UvR31Td uvR31TdAXYSYCVY9 = VaiTyLF.aXYSYCVY(n1vNRFSd5.dUI84(), mY3jR17.q1ORKN(), sFMiYaMK94T, 0);
                iEszJ2B0a2 = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp14 = sFMiYaMK94T.zDWsfFRp();
                JQAVH jqavhOsx7Pl0E14 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a14);
                function0EszJ2B0a2 = mY3jR18.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY9, mY3jR18.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp14, mY3jR18.dUI84());
                function2AXYSYCVY2 = mY3jR18.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E14, mY3jR18.osx7Pl0E());
                bcXKTU = BcXKTU.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(240042241);
                i15 = 0;
                while (r0.hasNext()) {
                    int i116 = i15 + 1;
                    if (i15 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    SpendBarSegment spendBarSegment9 = (SpendBarSegment) obj;
                    sFMiYaMK94T.rJCQt16(240043544);
                    if (i15 > 0) {
                        HicDZW.eszJ2B0a(S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(Wg91SLQ.sMxPLer(Wg91SLQ.zDWsfFRp(JQAVH.eszJ2B0a, 0.0f, 1, null), GU39Hcg.qLLw0g(1)), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Bv3FS.surface1, sFMiYaMK94T, 0), null, 2, null), "net.one97.paytm:id/txn-month-spend-bar-separator"), sFMiYaMK94T, 0);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(CPitRVD.ivfTYNl(bcXKTU, Wg91SLQ.zDWsfFRp(JQAVH.eszJ2B0a, 0.0f, 1, null), RangesKt.coerceAtLeast(spendBarSegment9.getFraction(), 0.001f), false, 2, null), fk0tr(spendBarSegment9.getColorIndex()), null, 2, null), sFMiYaMK94T, 0);
                    i15 = i116;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                JQAVH.MY3jR mY3jR19 = JQAVH.eszJ2B0a;
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR19, GU39Hcg.qLLw0g(f110)), sFMiYaMK94T, 6);
                JQAVH jqavhEszJ2B0a15 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.VaiTyLF.aXYSYCVY(Wg91SLQ.oZ7qYn(mY3jR19, 0.0f, 1, null), androidx.compose.foundation.VaiTyLF.eLbhX59K(0, sFMiYaMK94T, 0, 1), false, null, false, 14, null), "net.one97.paytm:id/txn-month-spend-bar-legends");
                UvR31Td uvR31TdAXYSYCVY10 = VaiTyLF.aXYSYCVY(N1vNRFSd.eszJ2B0a.dUI84(), RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 48);
                iEszJ2B0a3 = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp15 = sFMiYaMK94T.zDWsfFRp();
                JQAVH jqavhOsx7Pl0E15 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a15);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR110 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a3 = mY3jR110.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdAXYSYCVY10, mY3jR110.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp15, mY3jR110.dUI84());
                function2AXYSYCVY3 = mY3jR110.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                } else {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E15, mY3jR110.osx7Pl0E());
                BcXKTU bcXKTU6 = BcXKTU.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(240076558);
                i16 = 0;
                while (r0.hasNext()) {
                    int i117 = i16 + 1;
                    if (i16 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    SpendBarSegment spendBarSegment10 = (SpendBarSegment) obj2;
                    sFMiYaMK94T.rJCQt16(240078071);
                    if (i16 > 0) {
                        androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(JQAVH.eszJ2B0a, GU39Hcg.qLLw0g(f10)), sFMiYaMK94T, 6);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    rtsRj(spendBarSegment10, sFMiYaMK94T, 0);
                    i16 = i117;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
            jqavh3 = jqavh2;
            z12 = z11;
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                final MonthlySpendBar monthlySpendBar5 = monthlySpendBar2;
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: oi.NUIvmoc
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        return H8UuVVi.jAM6dcNA(monthlySpendBar5, jqavh3, z12, i10, i11, (SFMiYa) obj3, ((Integer) obj4).intValue());
                    }
                });
            }
        }
        i12 |= 384;
        z11 = z10;
        if ((i12 & 147) == 146) {
            if (i17 != 0) {
                jqavh2 = JQAVH.eszJ2B0a;
            }
            if (i13 != 0) {
                z11 = true;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1716771662, i12, -1, "net.one97.paytm.passbook.uthlisting.ui.widget.MonthlySpendBarSection (TxnMonthHeader.kt:271)");
            }
            JQAVH jqavhOZ7qYn6 = Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, null);
            sFMiYaMK94T.rJCQt16(1666165656);
            if (z11) {
                jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(JQAVH.eszJ2B0a, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Bv3FS.backgroundOffset2Medium, sFMiYaMK94T, 0), null, 2, null);
            } else {
                jqavhZDWsfFRp = JQAVH.eszJ2B0a;
            }
            sFMiYaMK94T.uYRSwDm();
            JQAVH jqavhIvfTYNl6 = jqavhOZ7qYn6.ivfTYNl(jqavhZDWsfFRp);
            float f111 = 17;
            float fQLLw0g11 = GU39Hcg.qLLw0g(f111);
            float fQLLw0g12 = GU39Hcg.qLLw0g(f111);
            f10 = 12;
            JQAVH jqavhEszJ2B0a16 = S9Hj6Bxi.eszJ2B0a(Db8eU7XV.uYRSwDm(jqavhIvfTYNl6, fQLLw0g11, 0.0f, fQLLw0g12, GU39Hcg.qLLw0g(f10), 2, null), "net.one97.paytm:id/txn-month-spend-bar");
            N1vNRFSd n1vNRFSd6 = N1vNRFSd.eszJ2B0a;
            N1vNRFSd.VVpVRy vVpVRyOZ7qYn6 = n1vNRFSd6.oZ7qYn();
            RFQ3AA8.MY3jR mY3jR111 = RFQ3AA8.eszJ2B0a;
            UvR31Td uvR31TdEszJ2B0a6 = VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn6, mY3jR111.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp16 = sFMiYaMK94T.zDWsfFRp();
            JQAVH jqavhOsx7Pl0E16 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a16);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR112 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR112.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a6, mY3jR112.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp16, mY3jR112.dUI84());
            function2AXYSYCVY = mY3jR112.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E16, mY3jR112.osx7Pl0E());
            O5Z56VT6 o5z56vt11 = O5Z56VT6.eszJ2B0a;
            float f112 = 8;
            JQAVH jqavhEszJ2B0a17 = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(JQAVH.eszJ2B0a, 0.0f, 1, null), GU39Hcg.qLLw0g(15)), r11p5ikb.GU39Hcg.ivfTYNl(GU39Hcg.qLLw0g(f112)));
            UvR31Td uvR31TdAXYSYCVY11 = VaiTyLF.aXYSYCVY(n1vNRFSd6.dUI84(), mY3jR111.q1ORKN(), sFMiYaMK94T, 0);
            iEszJ2B0a2 = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp17 = sFMiYaMK94T.zDWsfFRp();
            JQAVH jqavhOsx7Pl0E17 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a17);
            function0EszJ2B0a2 = mY3jR112.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY11, mY3jR112.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp17, mY3jR112.dUI84());
            function2AXYSYCVY2 = mY3jR112.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E17, mY3jR112.osx7Pl0E());
            bcXKTU = BcXKTU.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(240042241);
            i15 = 0;
            while (r0.hasNext()) {
                int i118 = i15 + 1;
                if (i15 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                SpendBarSegment spendBarSegment11 = (SpendBarSegment) obj;
                sFMiYaMK94T.rJCQt16(240043544);
                if (i15 > 0) {
                    HicDZW.eszJ2B0a(S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(Wg91SLQ.sMxPLer(Wg91SLQ.zDWsfFRp(JQAVH.eszJ2B0a, 0.0f, 1, null), GU39Hcg.qLLw0g(1)), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Bv3FS.surface1, sFMiYaMK94T, 0), null, 2, null), "net.one97.paytm:id/txn-month-spend-bar-separator"), sFMiYaMK94T, 0);
                }
                sFMiYaMK94T.uYRSwDm();
                HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(CPitRVD.ivfTYNl(bcXKTU, Wg91SLQ.zDWsfFRp(JQAVH.eszJ2B0a, 0.0f, 1, null), RangesKt.coerceAtLeast(spendBarSegment11.getFraction(), 0.001f), false, 2, null), fk0tr(spendBarSegment11.getColorIndex()), null, 2, null), sFMiYaMK94T, 0);
                i15 = i118;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            JQAVH.MY3jR mY3jR113 = JQAVH.eszJ2B0a;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR113, GU39Hcg.qLLw0g(f112)), sFMiYaMK94T, 6);
            JQAVH jqavhEszJ2B0a18 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.VaiTyLF.aXYSYCVY(Wg91SLQ.oZ7qYn(mY3jR113, 0.0f, 1, null), androidx.compose.foundation.VaiTyLF.eLbhX59K(0, sFMiYaMK94T, 0, 1), false, null, false, 14, null), "net.one97.paytm:id/txn-month-spend-bar-legends");
            UvR31Td uvR31TdAXYSYCVY12 = VaiTyLF.aXYSYCVY(N1vNRFSd.eszJ2B0a.dUI84(), RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 48);
            iEszJ2B0a3 = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp18 = sFMiYaMK94T.zDWsfFRp();
            JQAVH jqavhOsx7Pl0E18 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a18);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR114 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a3 = mY3jR114.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdAXYSYCVY12, mY3jR114.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp18, mY3jR114.dUI84());
            function2AXYSYCVY3 = mY3jR114.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            } else {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E18, mY3jR114.osx7Pl0E());
            BcXKTU bcXKTU7 = BcXKTU.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(240076558);
            i16 = 0;
            while (r0.hasNext()) {
                int i119 = i16 + 1;
                if (i16 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                SpendBarSegment spendBarSegment12 = (SpendBarSegment) obj2;
                sFMiYaMK94T.rJCQt16(240078071);
                if (i16 > 0) {
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(JQAVH.eszJ2B0a, GU39Hcg.qLLw0g(f10)), sFMiYaMK94T, 6);
                }
                sFMiYaMK94T.uYRSwDm();
                rtsRj(spendBarSegment12, sFMiYaMK94T, 0);
                i16 = i119;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        } else {
            if (i17 != 0) {
                jqavh2 = JQAVH.eszJ2B0a;
            }
            if (i13 != 0) {
                z11 = true;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1716771662, i12, -1, "net.one97.paytm.passbook.uthlisting.ui.widget.MonthlySpendBarSection (TxnMonthHeader.kt:271)");
            }
            JQAVH jqavhOZ7qYn7 = Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, null);
            sFMiYaMK94T.rJCQt16(1666165656);
            if (z11) {
                jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(JQAVH.eszJ2B0a, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Bv3FS.backgroundOffset2Medium, sFMiYaMK94T, 0), null, 2, null);
            } else {
                jqavhZDWsfFRp = JQAVH.eszJ2B0a;
            }
            sFMiYaMK94T.uYRSwDm();
            JQAVH jqavhIvfTYNl7 = jqavhOZ7qYn7.ivfTYNl(jqavhZDWsfFRp);
            float f113 = 17;
            float fQLLw0g13 = GU39Hcg.qLLw0g(f113);
            float fQLLw0g14 = GU39Hcg.qLLw0g(f113);
            f10 = 12;
            JQAVH jqavhEszJ2B0a19 = S9Hj6Bxi.eszJ2B0a(Db8eU7XV.uYRSwDm(jqavhIvfTYNl7, fQLLw0g13, 0.0f, fQLLw0g14, GU39Hcg.qLLw0g(f10), 2, null), "net.one97.paytm:id/txn-month-spend-bar");
            N1vNRFSd n1vNRFSd7 = N1vNRFSd.eszJ2B0a;
            N1vNRFSd.VVpVRy vVpVRyOZ7qYn7 = n1vNRFSd7.oZ7qYn();
            RFQ3AA8.MY3jR mY3jR115 = RFQ3AA8.eszJ2B0a;
            UvR31Td uvR31TdEszJ2B0a7 = VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn7, mY3jR115.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp19 = sFMiYaMK94T.zDWsfFRp();
            JQAVH jqavhOsx7Pl0E19 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a19);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR116 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR116.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a7, mY3jR116.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp19, mY3jR116.dUI84());
            function2AXYSYCVY = mY3jR116.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E19, mY3jR116.osx7Pl0E());
            O5Z56VT6 o5z56vt12 = O5Z56VT6.eszJ2B0a;
            float f114 = 8;
            JQAVH jqavhEszJ2B0a110 = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(JQAVH.eszJ2B0a, 0.0f, 1, null), GU39Hcg.qLLw0g(15)), r11p5ikb.GU39Hcg.ivfTYNl(GU39Hcg.qLLw0g(f114)));
            UvR31Td uvR31TdAXYSYCVY13 = VaiTyLF.aXYSYCVY(n1vNRFSd7.dUI84(), mY3jR115.q1ORKN(), sFMiYaMK94T, 0);
            iEszJ2B0a2 = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp110 = sFMiYaMK94T.zDWsfFRp();
            JQAVH jqavhOsx7Pl0E110 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a110);
            function0EszJ2B0a2 = mY3jR116.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY13, mY3jR116.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp110, mY3jR116.dUI84());
            function2AXYSYCVY2 = mY3jR116.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E110, mY3jR116.osx7Pl0E());
            bcXKTU = BcXKTU.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(240042241);
            i15 = 0;
            while (r0.hasNext()) {
                int i1110 = i15 + 1;
                if (i15 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                SpendBarSegment spendBarSegment13 = (SpendBarSegment) obj;
                sFMiYaMK94T.rJCQt16(240043544);
                if (i15 > 0) {
                    HicDZW.eszJ2B0a(S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(Wg91SLQ.sMxPLer(Wg91SLQ.zDWsfFRp(JQAVH.eszJ2B0a, 0.0f, 1, null), GU39Hcg.qLLw0g(1)), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Bv3FS.surface1, sFMiYaMK94T, 0), null, 2, null), "net.one97.paytm:id/txn-month-spend-bar-separator"), sFMiYaMK94T, 0);
                }
                sFMiYaMK94T.uYRSwDm();
                HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(CPitRVD.ivfTYNl(bcXKTU, Wg91SLQ.zDWsfFRp(JQAVH.eszJ2B0a, 0.0f, 1, null), RangesKt.coerceAtLeast(spendBarSegment13.getFraction(), 0.001f), false, 2, null), fk0tr(spendBarSegment13.getColorIndex()), null, 2, null), sFMiYaMK94T, 0);
                i15 = i1110;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            JQAVH.MY3jR mY3jR117 = JQAVH.eszJ2B0a;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR117, GU39Hcg.qLLw0g(f114)), sFMiYaMK94T, 6);
            JQAVH jqavhEszJ2B0a111 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.VaiTyLF.aXYSYCVY(Wg91SLQ.oZ7qYn(mY3jR117, 0.0f, 1, null), androidx.compose.foundation.VaiTyLF.eLbhX59K(0, sFMiYaMK94T, 0, 1), false, null, false, 14, null), "net.one97.paytm:id/txn-month-spend-bar-legends");
            UvR31Td uvR31TdAXYSYCVY14 = VaiTyLF.aXYSYCVY(N1vNRFSd.eszJ2B0a.dUI84(), RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 48);
            iEszJ2B0a3 = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp111 = sFMiYaMK94T.zDWsfFRp();
            JQAVH jqavhOsx7Pl0E111 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a111);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR118 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a3 = mY3jR118.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdAXYSYCVY14, mY3jR118.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp111, mY3jR118.dUI84());
            function2AXYSYCVY3 = mY3jR118.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            } else {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E111, mY3jR118.osx7Pl0E());
            BcXKTU bcXKTU8 = BcXKTU.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(240076558);
            i16 = 0;
            while (r0.hasNext()) {
                int i1111 = i16 + 1;
                if (i16 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                SpendBarSegment spendBarSegment14 = (SpendBarSegment) obj2;
                sFMiYaMK94T.rJCQt16(240078071);
                if (i16 > 0) {
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(JQAVH.eszJ2B0a, GU39Hcg.qLLw0g(f10)), sFMiYaMK94T, 6);
                }
                sFMiYaMK94T.uYRSwDm();
                rtsRj(spendBarSegment14, sFMiYaMK94T, 0);
                i16 = i1111;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        jqavh3 = jqavh2;
        z12 = z11;
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            final MonthlySpendBar monthlySpendBar6 = monthlySpendBar2;
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: oi.NUIvmoc
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return H8UuVVi.jAM6dcNA(monthlySpendBar6, jqavh3, z12, i10, i11, (SFMiYa) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    public static final void rtsRj(final SpendBarSegment spendBarSegment, SFMiYa sFMiYa, final int i10) {
        int i11;
        SFMiYa sFMiYa2;
        SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1726142601);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(spendBarSegment) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i11 & 3) == 2 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1726142601, i11, -1, "net.one97.paytm.passbook.uthlisting.ui.widget.SpendBarLegendItem (TxnMonthHeader.kt:330)");
            }
            String strEszJ2B0a = AL02fFI.eszJ2B0a.eszJ2B0a(spendBarSegment.getAmount());
            RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = RFQ3AA8.eszJ2B0a.rjljd6i();
            JQAVH.MY3jR mY3jR = JQAVH.eszJ2B0a;
            UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYaMK94T, 48);
            int iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
            HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.jAM6dcNA(mY3jR, GU39Hcg.qLLw0g(6)), r11p5ikb.GU39Hcg.oZ7qYn()), fk0tr(spendBarSegment.getColorIndex()), null, 2, null), sFMiYaMK94T, 0);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR, GU39Hcg.qLLw0g(4)), sFMiYaMK94T, 6);
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.eLbhX59K(Gyx10a.pb_spend_bar_legend, new Object[]{spendBarSegment.getLabel(), strEszJ2B0a}, sFMiYaMK94T, 0), null, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Bv3FS.textNeutralModerate, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(XbU7b.uYRSwDm())).rtsRj(), sFMiYa2, 0, 3072, 57338);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: oi.AXWzg4r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return H8UuVVi.oyaOvpOs(spendBarSegment, i10, (SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void sMxPLer(final Mg.H8UuVVi.RFQ3AA8 rfq3aa8, final String str, final Function0 function0, SFMiYa sFMiYa, final int i10) {
        int i11;
        SFMiYa sFMiYa2;
        SFMiYa sFMiYaMK94T = sFMiYa.mK94T(65410908);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(rfq3aa8) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(str) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function0) ? 256 : 128;
        }
        if ((i11 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(65410908, i11, -1, "net.one97.paytm.passbook.uthlisting.ui.widget.SpendSummarySuccess (TxnMonthHeader.kt:372)");
            }
            RFQ3AA8.MY3jR mY3jR = RFQ3AA8.eszJ2B0a;
            RFQ3AA8 rfq3aa8Osx7Pl0E = mY3jR.osx7Pl0E();
            JQAVH.MY3jR mY3jR2 = JQAVH.eszJ2B0a;
            JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR2, GU39Hcg.qLLw0g(52)), "net.one97.paytm:id/txn-month-spend-success");
            UvR31Td uvR31TdOZ7qYn = HicDZW.oZ7qYn(rfq3aa8Osx7Pl0E, false);
            int iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(-1434055195);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            SFMiYa.MY3jR mY3jR4 = SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR4.eszJ2B0a()) {
                objSgXstV = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            final FjjWA4N fjjWA4N = (FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1434052239);
            p355lh.N1vNRFSd n1vNRFSd = p355lh.N1vNRFSd.eszJ2B0a;
            lh.N1vNRFSd.MY3jR mY3jR5 = lh.N1vNRFSd.MY3jR.MonthlySpend;
            if (n1vNRFSd.uYRSwDm(mY3jR5)) {
                final Context context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                JQAVH jqavhSMxPLer = Wg91SLQ.sMxPLer(Wg91SLQ.zDWsfFRp(mY3jR2, 0.0f, 1, null), GU39Hcg.qLLw0g(Constants.ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN));
                sFMiYaMK94T.rJCQt16(-1434043665);
                boolean zANB31q = ((i11 & 896) == 256) | sFMiYaMK94T.aNB31q(context);
                Object objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zANB31q || objSgXstV2 == mY3jR4.eszJ2B0a()) {
                    objSgXstV2 = new Function1() { // from class: oi.JmXmcSi
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return H8UuVVi.c1pvtY(context, function0, (Context) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                Function1 function1 = (Function1) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-1434030047);
                Object objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR4.eszJ2B0a()) {
                    objSgXstV3 = new Function1() { // from class: oi.Jg4Z0Io9
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return H8UuVVi.mK94T(fjjWA4N, (LottieAnimationView) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                LNd998w.eszJ2B0a(function1, jqavhSMxPLer, (Function1) objSgXstV3, sFMiYaMK94T, 432, 0);
                sFMiYaMK94T = sFMiYaMK94T;
                n1vNRFSd.qLLw0g(mY3jR5);
                net.one97.paytm.passbook.v2.util.JQAVH.uTIfLNK0(context, "uth_ripple_animation_visible", CollectionsKt.arrayListOf(BgOcqi.eszJ2B0a.zDWsfFRp(), str, "money spent"));
            }
            sFMiYaMK94T.uYRSwDm();
            RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = mY3jR.rjljd6i();
            JQAVH jqavhUYRSwDm = Db8eU7XV.uYRSwDm(Wg91SLQ.zDWsfFRp(mY3jR2, 0.0f, 1, null), 0.0f, 0.0f, GU39Hcg.qLLw0g(17), 0.0f, 11, null);
            N1vNRFSd n1vNRFSd2 = N1vNRFSd.eszJ2B0a;
            UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(n1vNRFSd2.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYaMK94T, 48);
            int iEszJ2B0a2 = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
            BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
            UvR31Td uvR31TdEszJ2B0a = VI3TfJlk.eszJ2B0a(n1vNRFSd2.oZ7qYn(), mY3jR.zPJpxWz(), sFMiYaMK94T, 48);
            int iEszJ2B0a3 = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR2);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR3.dUI84());
            Function2 function2AXYSYCVY3 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR3.osx7Pl0E());
            O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
            SFMiYa sFMiYa3 = sFMiYaMK94T;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(rfq3aa8.eLbhX59K().eszJ2B0a().ivfTYNl(), sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(mY3jR2, "net.one97.paytm:id/txn-month-spend-success-text"), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Bv3FS.textNeutralModerate, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(XbU7b.uYRSwDm())).rtsRj(), sFMiYa3, 48, 0, 65528);
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.eLbhX59K(Gyx10a.passbook_pass_rupee, new Object[]{AL02fFI.eszJ2B0a.aXYSYCVY(rfq3aa8.eLbhX59K().eszJ2B0a().eszJ2B0a())}, sFMiYa3, 0), S9Hj6Bxi.eszJ2B0a(mY3jR2, "net.one97.paytm:id/txn-month-spend-success-amt"), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(rfq3aa8.eLbhX59K().eszJ2B0a().aXYSYCVY(), sFMiYa3, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa3.gA0EO(XbU7b.uYRSwDm())).aXYSYCVY(), sFMiYa3, 48, 0, 65528);
            sFMiYa3.dUI84();
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR2, GU39Hcg.qLLw0g(6)), sFMiYa3, 6);
            JQAVH jqavhEszJ2B0a2 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Wg91SLQ.jAM6dcNA(mY3jR2, GU39Hcg.qLLw0g(24)), r11p5ikb.GU39Hcg.oZ7qYn()), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Bv3FS.backgroundOffset2Strong, sFMiYa3, 0), null, 2, null), "net.one97.paytm:id/txn-month-spend-success-icon");
            UvR31Td uvR31TdOZ7qYn2 = HicDZW.oZ7qYn(mY3jR.ivfTYNl(), false);
            int iEszJ2B0a4 = Lx1jI.eszJ2B0a(sFMiYa3, 0);
            RkdvoZ rkdvoZZDWsfFRp4 = sFMiYa3.zDWsfFRp();
            JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhEszJ2B0a2);
            Function0 function0EszJ2B0a4 = mY3jR3.eszJ2B0a();
            if (sFMiYa3.eTQUrp() == null) {
                Lx1jI.eLbhX59K();
            }
            sFMiYa3.rjljd6i();
            if (sFMiYa3.eImdmIyv()) {
                sFMiYa3.rrOpSI(function0EszJ2B0a4);
            } else {
                sFMiYa3.ivfTYNl();
            }
            SFMiYa sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYa3);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdOZ7qYn2, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp4, mY3jR3.dUI84());
            Function2 function2AXYSYCVY4 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a4.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a4.sgXstV(), Integer.valueOf(iEszJ2B0a4))) {
                sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E4, mY3jR3.osx7Pl0E());
            JQAVH jqavhJAM6dcNA = Wg91SLQ.jAM6dcNA(mY3jR2, GU39Hcg.qLLw0g(16));
            sFMiYa3.rJCQt16(-269392893);
            Object objSgXstV4 = sFMiYa3.sgXstV();
            if (objSgXstV4 == mY3jR4.eszJ2B0a()) {
                objSgXstV4 = new Function1() { // from class: oi.XR9Xco
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return H8UuVVi.eTQUrp((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYa3.z3luKc(objSgXstV4);
            }
            sFMiYa3.uYRSwDm();
            Qq2TyU2J.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(net.one97.paytm.passbook.SFMiYa.chevron_right, sFMiYa3, 0), null, VVpVRy.eszJ2B0a(jqavhJAM6dcNA, (Function1) objSgXstV4), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Bv3FS.iconPrimaryMedium, sFMiYa3, 0), sFMiYa3, 48, 0);
            sFMiYa2 = sFMiYa3;
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: oi.VVpVRy
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return H8UuVVi.nyeBEo(rfq3aa8, str, function0, i10, (SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void uTIfLNK0(final W7Cnq5 w7Cnq5, final String str, final String str2, final Mg.H8UuVVi h8UuVVi, final androidx.compose.foundation.interaction.VVpVRy vVpVRy, final Function0 function0, final JQAVH jqavh, SFMiYa sFMiYa, final int i10) {
        int i11;
        String str3;
        SFMiYa sFMiYa2;
        SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-304039458);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(w7Cnq5) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(str) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            str3 = str2;
            i11 |= sFMiYaMK94T.mTWLV(str3) ? 256 : 128;
        } else {
            str3 = str2;
        }
        if ((i10 & 3072) == 0) {
            i11 |= (i10 & 4096) == 0 ? sFMiYaMK94T.mTWLV(h8UuVVi) : sFMiYaMK94T.aNB31q(h8UuVVi) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i10 & 24576) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(vVpVRy) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function0) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(jqavh) ? 1048576 : 524288;
        }
        if ((599187 & i11) == 599186 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-304039458, i11, -1, "net.one97.paytm.passbook.uthlisting.ui.widget.MonthHeaderRow (TxnMonthHeader.kt:203)");
            }
            sFMiYaMK94T.rJCQt16(-359110496);
            boolean z10 = (i11 & 112) == 32;
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (z10 || objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: oi.U080F
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return H8UuVVi.mTWLV(str, (XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            JQAVH jqavhZDWsfFRp = VVpVRy.zDWsfFRp(jqavh, false, (Function1) objSgXstV, 1, null);
            sFMiYaMK94T.rJCQt16(-359099852);
            boolean z11 = (458752 & i11) == 131072;
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z11 || objSgXstV2 == SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = new Function0() { // from class: oi.VI3TfJlk
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return H8UuVVi.uYRSwDm(function0);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.SFMiYa.aXYSYCVY(jqavhZDWsfFRp, vVpVRy, null, false, str3, null, (Function0) objSgXstV2, 20, null), "net.one97.paytm:id/txn-month-header");
            RFQ3AA8.MY3jR mY3jR = RFQ3AA8.eszJ2B0a;
            UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(N1vNRFSd.eszJ2B0a.dUI84(), mY3jR.rjljd6i(), sFMiYaMK94T, 48);
            int iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
            String txnDate = w7Cnq5.getTxnDate();
            JQAVH.MY3jR mY3jR3 = JQAVH.eszJ2B0a;
            float f10 = 17;
            int i12 = i11;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(txnDate, S9Hj6Bxi.eszJ2B0a(Db8eU7XV.uYRSwDm(Db8eU7XV.q1ORKN(CPitRVD.ivfTYNl(bcXKTU, mY3jR3, 1.0f, false, 2, null), 0.0f, GU39Hcg.qLLw0g(19), 1, null), GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 0.0f, 14, null), "net.one97.paytm:id/txn-month-header-text"), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Bv3FS.textNeutralStrong, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(XbU7b.uYRSwDm())).zDWsfFRp(), sFMiYaMK94T, 0, 0, 65528);
            sFMiYa2 = sFMiYaMK94T;
            sFMiYa2.rJCQt16(-1234059539);
            if (h8UuVVi != null) {
                if (h8UuVVi instanceof Mg.H8UuVVi.AAnYcst) {
                    sFMiYa2.rJCQt16(39199668);
                    JQAVH jqavhZPJpxWz = Db8eU7XV.zPJpxWz(Wg91SLQ.rjljd6i(mY3jR3, GU39Hcg.qLLw0g(52)), GU39Hcg.qLLw0g(f10));
                    UvR31Td uvR31TdOZ7qYn = HicDZW.oZ7qYn(mY3jR.ivfTYNl(), false);
                    int iEszJ2B0a2 = Lx1jI.eszJ2B0a(sFMiYa2, 0);
                    RkdvoZ rkdvoZZDWsfFRp2 = sFMiYa2.zDWsfFRp();
                    JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhZPJpxWz);
                    Function0 function0EszJ2B0a2 = mY3jR2.eszJ2B0a();
                    if (sFMiYa2.eTQUrp() == null) {
                        Lx1jI.eLbhX59K();
                    }
                    sFMiYa2.rjljd6i();
                    if (sFMiYa2.eImdmIyv()) {
                        sFMiYa2.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYa2.ivfTYNl();
                    }
                    SFMiYa sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYa2);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn, mY3jR2.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR2.dUI84());
                    Function2 function2AXYSYCVY2 = mY3jR2.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR2.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    GMtmhHQ.zDWsfFRp(S9Hj6Bxi.eszJ2B0a(Wg91SLQ.sMxPLer(Wg91SLQ.rjljd6i(mY3jR3, GU39Hcg.qLLw0g(15)), GU39Hcg.qLLw0g(48)), "net.one97.paytm:id/txn-month-spend-loader"), sFMiYa2, 6, 0);
                    sFMiYa2.dUI84();
                    sFMiYa2.uYRSwDm();
                } else if (h8UuVVi instanceof Mg.H8UuVVi.MY3jR) {
                    sFMiYa2.rJCQt16(39817715);
                    n84TFkA9((Mg.H8UuVVi.MY3jR) h8UuVVi, sFMiYa2, 0);
                    sFMiYa2.uYRSwDm();
                } else {
                    if (!(h8UuVVi instanceof Mg.H8UuVVi.RFQ3AA8)) {
                        sFMiYa2.rJCQt16(693999527);
                        sFMiYa2.uYRSwDm();
                        throw new NoWhenBranchMatchedException();
                    }
                    sFMiYa2.rJCQt16(39950860);
                    sMxPLer((Mg.H8UuVVi.RFQ3AA8) h8UuVVi, w7Cnq5.getTxnDate(), function0, sFMiYa2, (i12 >> 9) & 896);
                    sFMiYa2.uYRSwDm();
                }
                Unit unit = Unit.INSTANCE;
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: oi.Gyx10a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return H8UuVVi.yxejkub(w7Cnq5, str, str2, h8UuVVi, vVpVRy, function0, jqavh, i10, (SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit uYRSwDm(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0199  */
    /* JADX WARN: Code duplicated, block: B:103:0x01af  */
    /* JADX WARN: Code duplicated, block: B:104:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:107:0x01bc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:109:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:111:0x01d9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:113:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:116:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:118:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:119:0x0206  */
    /* JADX WARN: Code duplicated, block: B:121:0x022b  */
    /* JADX WARN: Code duplicated, block: B:124:0x0273  */
    /* JADX WARN: Code duplicated, block: B:127:0x027f  */
    /* JADX WARN: Code duplicated, block: B:128:0x0283  */
    /* JADX WARN: Code duplicated, block: B:131:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:133:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:136:0x02d2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:138:0x02da  */
    /* JADX WARN: Code duplicated, block: B:141:0x031c  */
    /* JADX WARN: Code duplicated, block: B:144:0x0328  */
    /* JADX WARN: Code duplicated, block: B:145:0x032c  */
    /* JADX WARN: Code duplicated, block: B:148:0x034b  */
    /* JADX WARN: Code duplicated, block: B:150:0x0359  */
    /* JADX WARN: Code duplicated, block: B:153:0x038e  */
    /* JADX WARN: Code duplicated, block: B:156:0x0396  */
    /* JADX WARN: Code duplicated, block: B:159:0x039f  */
    /* JADX WARN: Code duplicated, block: B:160:0x03a2  */
    /* JADX WARN: Code duplicated, block: B:163:0x03be  */
    /* JADX WARN: Code duplicated, block: B:167:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:169:0x03db  */
    /* JADX WARN: Code duplicated, block: B:171:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0053  */
    /* JADX WARN: Code duplicated, block: B:28:0x0058  */
    /* JADX WARN: Code duplicated, block: B:30:0x005c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0064  */
    /* JADX WARN: Code duplicated, block: B:33:0x0067  */
    /* JADX WARN: Code duplicated, block: B:37:0x006e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0073  */
    /* JADX WARN: Code duplicated, block: B:41:0x0077  */
    /* JADX WARN: Code duplicated, block: B:43:0x007f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0082  */
    /* JADX WARN: Code duplicated, block: B:48:0x0089  */
    /* JADX WARN: Code duplicated, block: B:49:0x008c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0090  */
    /* JADX WARN: Code duplicated, block: B:53:0x0096  */
    /* JADX WARN: Code duplicated, block: B:54:0x0099  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:79:0x0101  */
    /* JADX WARN: Code duplicated, block: B:81:0x0107  */
    /* JADX WARN: Code duplicated, block: B:84:0x0122  */
    /* JADX WARN: Code duplicated, block: B:85:0x0142  */
    /* JADX WARN: Code duplicated, block: B:87:0x0146  */
    /* JADX WARN: Code duplicated, block: B:88:0x0156  */
    /* JADX WARN: Code duplicated, block: B:90:0x015a  */
    /* JADX WARN: Code duplicated, block: B:92:0x0169  */
    /* JADX WARN: Code duplicated, block: B:93:0x0179  */
    /* JADX WARN: Code duplicated, block: B:95:0x0185  */
    /* JADX WARN: Code duplicated, block: B:96:0x018a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0197 A[DONT_INVERT] */
    public static final void wtGiK9b(final W7Cnq5 data, JQAVH jqavh, boolean z10, boolean z11, final Function0 onClick, SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        JQAVH jqavh2;
        int i13;
        boolean z12;
        int i14;
        int i15;
        boolean z13;
        int i16;
        int i17;
        boolean z14;
        boolean z15;
        Object objSgXstV;
        SFMiYa.MY3jR mY3jR;
        boolean zMTWLV;
        Object objSgXstV2;
        Mg.H8UuVVi h8UuVVi;
        Context context;
        boolean z16;
        String txnDate;
        Mg.H8UuVVi.MY3jR mY3jR2;
        Integer numELbhX59K;
        int iIntValue;
        String strAXYSYCVY;
        H2DWl h2DWlEszJ2B0a;
        H2DWl h2DWlEszJ2B0a2;
        JQAVH jqavhZDWsfFRp;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        int i18;
        float fQLLw0g;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        MonthlySpendBar monthlySpendBar;
        MonthlySpendBar monthlySpendBar2;
        final boolean z17;
        final JQAVH jqavh3;
        final boolean z18;
        int i19;
        float fQLLw0g2;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-176863713);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.aNB31q(data) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i20 = i11 & 2;
        if (i20 == 0) {
            if ((i10 & 48) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & 384) == 0) {
                    z12 = z10;
                    if (sFMiYaMK94T.rtsRj(z12)) {
                        i14 = 256;
                    } else {
                        i14 = 128;
                    }
                    i12 |= i14;
                }
                i15 = i11 & 8;
                if (i15 != 0) {
                    if ((i10 & 3072) == 0) {
                        z13 = z11;
                        if (sFMiYaMK94T.rtsRj(z13)) {
                            i16 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                        } else {
                            i16 = RedirectTrail.MAX_SERIALIZED_LEN;
                        }
                        i12 |= i16;
                    }
                    if ((i11 & 16) != 0) {
                        i12 |= 24576;
                    } else if ((i10 & 24576) == 0) {
                        if (sFMiYaMK94T.aNB31q(onClick)) {
                            i17 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                        } else {
                            i17 = 8192;
                        }
                        i12 |= i17;
                    }
                    if ((i12 & 9363) == 9362 || !sFMiYaMK94T.aXYSYCVY()) {
                        if (i20 != 0) {
                            jqavh2 = JQAVH.eszJ2B0a;
                        }
                        if (i13 != 0) {
                            z14 = false;
                        } else {
                            z14 = z12;
                        }
                        if (i15 != 0) {
                            z15 = false;
                        } else {
                            z15 = z13;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-176863713, i12, -1, "net.one97.paytm.passbook.uthlisting.ui.widget.TxnMonthHeader (TxnMonthHeader.kt:78)");
                        }
                        sFMiYaMK94T.rJCQt16(497308481);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        mY3jR = SFMiYa.eszJ2B0a;
                        if (objSgXstV == mY3jR.eszJ2B0a()) {
                            objSgXstV = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        androidx.compose.foundation.interaction.VVpVRy vVpVRy = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                        Mg.H8UuVVi spendSummaryState = data.getSpendSummaryState();
                        sFMiYaMK94T.rJCQt16(497310677);
                        zMTWLV = sFMiYaMK94T.mTWLV(spendSummaryState);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (zMTWLV || objSgXstV2 == mY3jR.eszJ2B0a()) {
                            objSgXstV2 = data.getSpendSummaryState();
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        h8UuVVi = (Mg.H8UuVVi) objSgXstV2;
                        sFMiYaMK94T.uYRSwDm();
                        context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                        z16 = h8UuVVi instanceof Mg.H8UuVVi.RFQ3AA8;
                        if (z16) {
                            sFMiYaMK94T.rJCQt16(497318157);
                            sFMiYaMK94T.uYRSwDm();
                            txnDate = VX4rr.eszJ2B0a.aXYSYCVY(context, data.getTxnDate(), ((Mg.H8UuVVi.RFQ3AA8) h8UuVVi).eLbhX59K().eszJ2B0a());
                        } else if (h8UuVVi instanceof Mg.H8UuVVi.AAnYcst) {
                            sFMiYaMK94T.rJCQt16(497325197);
                            txnDate = yse280u.JQAVH.aXYSYCVY(Gyx10a.a11y_loading_monthly_spend, sFMiYaMK94T, 0);
                            sFMiYaMK94T.uYRSwDm();
                        } else if (h8UuVVi instanceof Mg.H8UuVVi.MY3jR) {
                            sFMiYaMK94T.rJCQt16(497328352);
                            mY3jR2 = (Mg.H8UuVVi.MY3jR) h8UuVVi;
                            if (mY3jR2.zDWsfFRp()) {
                                sFMiYaMK94T.rJCQt16(-1762657441);
                                txnDate = yse280u.JQAVH.aXYSYCVY(Gyx10a.pb_monthly_spend_refresh, sFMiYaMK94T, 0);
                                sFMiYaMK94T.uYRSwDm();
                            } else {
                                sFMiYaMK94T.rJCQt16(-1762577833);
                                numELbhX59K = mY3jR2.eLbhX59K();
                                if (numELbhX59K != null) {
                                    iIntValue = numELbhX59K.intValue();
                                } else {
                                    iIntValue = Gyx10a.pb_monthly_spend_default_error_msg;
                                }
                                txnDate = yse280u.JQAVH.aXYSYCVY(iIntValue, sFMiYaMK94T, 0);
                                sFMiYaMK94T.uYRSwDm();
                            }
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            if (h8UuVVi != null) {
                                sFMiYaMK94T.rJCQt16(497315585);
                                sFMiYaMK94T.uYRSwDm();
                                throw new NoWhenBranchMatchedException();
                            }
                            sFMiYaMK94T.rJCQt16(497336225);
                            sFMiYaMK94T.uYRSwDm();
                            txnDate = data.getTxnDate();
                        }
                        sFMiYaMK94T.rJCQt16(497337750);
                        if (z16) {
                            strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(Gyx10a.a11y_view_monthly_spend_categories, sFMiYaMK94T, 0);
                        } else {
                            strAXYSYCVY = null;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        if (z14 || z15) {
                            h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                        } else {
                            h2DWlEszJ2B0a = r11p5ikb.GU39Hcg.dUI84(CuakH3s9.osx7Pl0E(), CuakH3s9.osx7Pl0E(), 0.0f, 0.0f, 12, null);
                        }
                        if (z14 || z15) {
                            h2DWlEszJ2B0a2 = LuF0Mbnr.eszJ2B0a();
                        } else {
                            h2DWlEszJ2B0a2 = r11p5ikb.GU39Hcg.ivfTYNl(CuakH3s9.ivfTYNl());
                        }
                        sFMiYaMK94T.rJCQt16(497359033);
                        if (z15) {
                            jqavhZDWsfFRp = JQAVH.eszJ2B0a;
                        } else {
                            JQAVH jqavhQ1ORKN = Db8eU7XV.q1ORKN(JQAVH.eszJ2B0a, CuakH3s9.eLbhX59K(), 0.0f, 2, null);
                            if (z14) {
                                fQLLw0g2 = CuakH3s9.aXYSYCVY();
                                i19 = 0;
                            } else {
                                i19 = 0;
                                fQLLw0g2 = GU39Hcg.qLLw0g(0);
                            }
                            int i21 = Bv3FS.surface1;
                            jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.GU39Hcg.osx7Pl0E(jqavhQ1ORKN, fQLLw0g2, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i21, sFMiYaMK94T, i19), h2DWlEszJ2B0a), h2DWlEszJ2B0a), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i21, sFMiYaMK94T, i19), null, 2, null);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        JQAVH.MY3jR mY3jR3 = JQAVH.eszJ2B0a;
                        int i22 = i12;
                        JQAVH jqavhOZ7qYn = Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null);
                        JQAVH jqavhIvfTYNl = Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, null).ivfTYNl(jqavhZDWsfFRp);
                        N1vNRFSd n1vNRFSd = N1vNRFSd.eszJ2B0a;
                        N1vNRFSd.VVpVRy vVpVRyOZ7qYn = n1vNRFSd.oZ7qYn();
                        RFQ3AA8.MY3jR mY3jR4 = RFQ3AA8.eszJ2B0a;
                        UvR31Td uvR31TdEszJ2B0a = VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, mY3jR4.qLLw0g(), sFMiYaMK94T, 0);
                        iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                        JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR5 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        function0EszJ2B0a = mY3jR5.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        String str = txnDate;
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR5.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR5.dUI84());
                        function2AXYSYCVY = mY3jR5.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR5.osx7Pl0E());
                        O5Z56VT6 o5z56vt6 = O5Z56VT6.eszJ2B0a;
                        JQAVH jqavhOZ7qYn2 = Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null);
                        if (z14 || z15) {
                            i18 = 0;
                            fQLLw0g = GU39Hcg.qLLw0g(0);
                        } else {
                            fQLLw0g = CuakH3s9.aXYSYCVY();
                            i18 = 0;
                        }
                        JQAVH jqavhZDWsfFRp2 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Db8eU7XV.zPJpxWz(jqavhOZ7qYn2, fQLLw0g), h2DWlEszJ2B0a2), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Bv3FS.backgroundOffset2Weak, sFMiYaMK94T, i18), null, 2, null);
                        UvR31Td uvR31TdEszJ2B0a2 = VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR4.qLLw0g(), sFMiYaMK94T, i18);
                        iEszJ2B0a2 = Lx1jI.eszJ2B0a(sFMiYaMK94T, i18);
                        RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                        JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp2);
                        function0EszJ2B0a2 = mY3jR5.eszJ2B0a();
                        if (sFMiYaMK94T.eTQUrp() == null) {
                            Lx1jI.eLbhX59K();
                        }
                        sFMiYaMK94T.rjljd6i();
                        if (sFMiYaMK94T.eImdmIyv()) {
                            sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                        } else {
                            sFMiYaMK94T.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a2, mY3jR5.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR5.dUI84());
                        function2AXYSYCVY2 = mY3jR5.aXYSYCVY();
                        if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR5.osx7Pl0E());
                        uTIfLNK0(data, str, strAXYSYCVY, h8UuVVi, vVpVRy, onClick, jqavhOZ7qYn, sFMiYaMK94T, (i22 & 14) | 1597440 | ((i22 << 3) & 458752));
                        monthlySpendBar = data.getMonthlySpendBar();
                        if (monthlySpendBar == null && gA0EO(h8UuVVi, monthlySpendBar, z15)) {
                            monthlySpendBar2 = monthlySpendBar;
                        } else {
                            monthlySpendBar2 = null;
                        }
                        sFMiYaMK94T.rJCQt16(-2056314864);
                        if (monthlySpendBar2 != null) {
                            rJCQt16(monthlySpendBar2, null, false, sFMiYaMK94T, 384, 2);
                            Unit unit = Unit.INSTANCE;
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.dUI84();
                        sFMiYaMK94T.dUI84();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        z17 = z15;
                        jqavh3 = jqavh2;
                        z18 = z14;
                    } else {
                        sFMiYaMK94T.qLLw0g();
                        jqavh3 = jqavh2;
                        z18 = z12;
                        z17 = z13;
                    }
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: oi.Bv3FS
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return H8UuVVi.jdF33N(data, jqavh3, z18, z17, onClick, i10, i11, (SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i12 |= 3072;
                z13 = z11;
                if ((i11 & 16) != 0) {
                    i12 |= 24576;
                } else if ((i10 & 24576) == 0) {
                    if (sFMiYaMK94T.aNB31q(onClick)) {
                        i17 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i17 = 8192;
                    }
                    i12 |= i17;
                }
                if ((i12 & 9363) == 9362) {
                    if (i20 != 0) {
                        jqavh2 = JQAVH.eszJ2B0a;
                    }
                    if (i13 != 0) {
                        z14 = false;
                    } else {
                        z14 = z12;
                    }
                    if (i15 != 0) {
                        z15 = false;
                    } else {
                        z15 = z13;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-176863713, i12, -1, "net.one97.paytm.passbook.uthlisting.ui.widget.TxnMonthHeader (TxnMonthHeader.kt:78)");
                    }
                    sFMiYaMK94T.rJCQt16(497308481);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    androidx.compose.foundation.interaction.VVpVRy vVpVRy2 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    Mg.H8UuVVi spendSummaryState2 = data.getSpendSummaryState();
                    sFMiYaMK94T.rJCQt16(497310677);
                    zMTWLV = sFMiYaMK94T.mTWLV(spendSummaryState2);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV) {
                        objSgXstV2 = data.getSpendSummaryState();
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = data.getSpendSummaryState();
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    h8UuVVi = (Mg.H8UuVVi) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                    z16 = h8UuVVi instanceof Mg.H8UuVVi.RFQ3AA8;
                    if (z16) {
                        sFMiYaMK94T.rJCQt16(497318157);
                        sFMiYaMK94T.uYRSwDm();
                        txnDate = VX4rr.eszJ2B0a.aXYSYCVY(context, data.getTxnDate(), ((Mg.H8UuVVi.RFQ3AA8) h8UuVVi).eLbhX59K().eszJ2B0a());
                    } else if (h8UuVVi instanceof Mg.H8UuVVi.AAnYcst) {
                        sFMiYaMK94T.rJCQt16(497325197);
                        txnDate = yse280u.JQAVH.aXYSYCVY(Gyx10a.a11y_loading_monthly_spend, sFMiYaMK94T, 0);
                        sFMiYaMK94T.uYRSwDm();
                    } else if (h8UuVVi instanceof Mg.H8UuVVi.MY3jR) {
                        sFMiYaMK94T.rJCQt16(497328352);
                        mY3jR2 = (Mg.H8UuVVi.MY3jR) h8UuVVi;
                        if (mY3jR2.zDWsfFRp()) {
                            sFMiYaMK94T.rJCQt16(-1762657441);
                            txnDate = yse280u.JQAVH.aXYSYCVY(Gyx10a.pb_monthly_spend_refresh, sFMiYaMK94T, 0);
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            sFMiYaMK94T.rJCQt16(-1762577833);
                            numELbhX59K = mY3jR2.eLbhX59K();
                            if (numELbhX59K != null) {
                                iIntValue = numELbhX59K.intValue();
                            } else {
                                iIntValue = Gyx10a.pb_monthly_spend_default_error_msg;
                            }
                            txnDate = yse280u.JQAVH.aXYSYCVY(iIntValue, sFMiYaMK94T, 0);
                            sFMiYaMK94T.uYRSwDm();
                        }
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        if (h8UuVVi != null) {
                            sFMiYaMK94T.rJCQt16(497315585);
                            sFMiYaMK94T.uYRSwDm();
                            throw new NoWhenBranchMatchedException();
                        }
                        sFMiYaMK94T.rJCQt16(497336225);
                        sFMiYaMK94T.uYRSwDm();
                        txnDate = data.getTxnDate();
                    }
                    sFMiYaMK94T.rJCQt16(497337750);
                    if (z16) {
                        strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(Gyx10a.a11y_view_monthly_spend_categories, sFMiYaMK94T, 0);
                    } else {
                        strAXYSYCVY = null;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    if (z14) {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    } else {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                    if (z14) {
                        h2DWlEszJ2B0a2 = LuF0Mbnr.eszJ2B0a();
                    } else {
                        h2DWlEszJ2B0a2 = LuF0Mbnr.eszJ2B0a();
                    }
                    sFMiYaMK94T.rJCQt16(497359033);
                    if (z15) {
                        JQAVH jqavhQ1ORKN2 = Db8eU7XV.q1ORKN(JQAVH.eszJ2B0a, CuakH3s9.eLbhX59K(), 0.0f, 2, null);
                        if (z14) {
                            fQLLw0g2 = CuakH3s9.aXYSYCVY();
                            i19 = 0;
                        } else {
                            i19 = 0;
                            fQLLw0g2 = GU39Hcg.qLLw0g(0);
                        }
                        int i23 = Bv3FS.surface1;
                        jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.GU39Hcg.osx7Pl0E(jqavhQ1ORKN2, fQLLw0g2, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i23, sFMiYaMK94T, i19), h2DWlEszJ2B0a), h2DWlEszJ2B0a), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i23, sFMiYaMK94T, i19), null, 2, null);
                    } else {
                        jqavhZDWsfFRp = JQAVH.eszJ2B0a;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    JQAVH.MY3jR mY3jR6 = JQAVH.eszJ2B0a;
                    int i24 = i12;
                    JQAVH jqavhOZ7qYn3 = Wg91SLQ.oZ7qYn(mY3jR6, 0.0f, 1, null);
                    JQAVH jqavhIvfTYNl2 = Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, null).ivfTYNl(jqavhZDWsfFRp);
                    N1vNRFSd n1vNRFSd2 = N1vNRFSd.eszJ2B0a;
                    N1vNRFSd.VVpVRy vVpVRyOZ7qYn2 = n1vNRFSd2.oZ7qYn();
                    RFQ3AA8.MY3jR mY3jR7 = RFQ3AA8.eszJ2B0a;
                    UvR31Td uvR31TdEszJ2B0a3 = VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn2, mY3jR7.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                    JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl2);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR8 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR8.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    String str2 = txnDate;
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a3, mY3jR8.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR8.dUI84());
                    function2AXYSYCVY = mY3jR8.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR8.osx7Pl0E());
                    O5Z56VT6 o5z56vt7 = O5Z56VT6.eszJ2B0a;
                    JQAVH jqavhOZ7qYn4 = Wg91SLQ.oZ7qYn(mY3jR6, 0.0f, 1, null);
                    if (z14) {
                        i18 = 0;
                        fQLLw0g = GU39Hcg.qLLw0g(0);
                    } else {
                        i18 = 0;
                        fQLLw0g = GU39Hcg.qLLw0g(0);
                    }
                    JQAVH jqavhZDWsfFRp3 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Db8eU7XV.zPJpxWz(jqavhOZ7qYn4, fQLLw0g), h2DWlEszJ2B0a2), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Bv3FS.backgroundOffset2Weak, sFMiYaMK94T, i18), null, 2, null);
                    UvR31Td uvR31TdEszJ2B0a4 = VI3TfJlk.eszJ2B0a(n1vNRFSd2.oZ7qYn(), mY3jR7.qLLw0g(), sFMiYaMK94T, i18);
                    iEszJ2B0a2 = Lx1jI.eszJ2B0a(sFMiYaMK94T, i18);
                    RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                    JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp3);
                    function0EszJ2B0a2 = mY3jR8.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a4, mY3jR8.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp4, mY3jR8.dUI84());
                    function2AXYSYCVY2 = mY3jR8.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E4, mY3jR8.osx7Pl0E());
                    uTIfLNK0(data, str2, strAXYSYCVY, h8UuVVi, vVpVRy2, onClick, jqavhOZ7qYn3, sFMiYaMK94T, (i24 & 14) | 1597440 | ((i24 << 3) & 458752));
                    monthlySpendBar = data.getMonthlySpendBar();
                    if (monthlySpendBar == null) {
                        monthlySpendBar2 = null;
                    } else {
                        monthlySpendBar2 = null;
                    }
                    sFMiYaMK94T.rJCQt16(-2056314864);
                    if (monthlySpendBar2 != null) {
                        rJCQt16(monthlySpendBar2, null, false, sFMiYaMK94T, 384, 2);
                        Unit unit2 = Unit.INSTANCE;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.dUI84();
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    z17 = z15;
                    jqavh3 = jqavh2;
                    z18 = z14;
                } else {
                    if (i20 != 0) {
                        jqavh2 = JQAVH.eszJ2B0a;
                    }
                    if (i13 != 0) {
                        z14 = false;
                    } else {
                        z14 = z12;
                    }
                    if (i15 != 0) {
                        z15 = false;
                    } else {
                        z15 = z13;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-176863713, i12, -1, "net.one97.paytm.passbook.uthlisting.ui.widget.TxnMonthHeader (TxnMonthHeader.kt:78)");
                    }
                    sFMiYaMK94T.rJCQt16(497308481);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    androidx.compose.foundation.interaction.VVpVRy vVpVRy3 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    Mg.H8UuVVi spendSummaryState3 = data.getSpendSummaryState();
                    sFMiYaMK94T.rJCQt16(497310677);
                    zMTWLV = sFMiYaMK94T.mTWLV(spendSummaryState3);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV) {
                        objSgXstV2 = data.getSpendSummaryState();
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = data.getSpendSummaryState();
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    h8UuVVi = (Mg.H8UuVVi) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                    z16 = h8UuVVi instanceof Mg.H8UuVVi.RFQ3AA8;
                    if (z16) {
                        sFMiYaMK94T.rJCQt16(497318157);
                        sFMiYaMK94T.uYRSwDm();
                        txnDate = VX4rr.eszJ2B0a.aXYSYCVY(context, data.getTxnDate(), ((Mg.H8UuVVi.RFQ3AA8) h8UuVVi).eLbhX59K().eszJ2B0a());
                    } else if (h8UuVVi instanceof Mg.H8UuVVi.AAnYcst) {
                        sFMiYaMK94T.rJCQt16(497325197);
                        txnDate = yse280u.JQAVH.aXYSYCVY(Gyx10a.a11y_loading_monthly_spend, sFMiYaMK94T, 0);
                        sFMiYaMK94T.uYRSwDm();
                    } else if (h8UuVVi instanceof Mg.H8UuVVi.MY3jR) {
                        sFMiYaMK94T.rJCQt16(497328352);
                        mY3jR2 = (Mg.H8UuVVi.MY3jR) h8UuVVi;
                        if (mY3jR2.zDWsfFRp()) {
                            sFMiYaMK94T.rJCQt16(-1762657441);
                            txnDate = yse280u.JQAVH.aXYSYCVY(Gyx10a.pb_monthly_spend_refresh, sFMiYaMK94T, 0);
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            sFMiYaMK94T.rJCQt16(-1762577833);
                            numELbhX59K = mY3jR2.eLbhX59K();
                            if (numELbhX59K != null) {
                                iIntValue = numELbhX59K.intValue();
                            } else {
                                iIntValue = Gyx10a.pb_monthly_spend_default_error_msg;
                            }
                            txnDate = yse280u.JQAVH.aXYSYCVY(iIntValue, sFMiYaMK94T, 0);
                            sFMiYaMK94T.uYRSwDm();
                        }
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        if (h8UuVVi != null) {
                            sFMiYaMK94T.rJCQt16(497315585);
                            sFMiYaMK94T.uYRSwDm();
                            throw new NoWhenBranchMatchedException();
                        }
                        sFMiYaMK94T.rJCQt16(497336225);
                        sFMiYaMK94T.uYRSwDm();
                        txnDate = data.getTxnDate();
                    }
                    sFMiYaMK94T.rJCQt16(497337750);
                    if (z16) {
                        strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(Gyx10a.a11y_view_monthly_spend_categories, sFMiYaMK94T, 0);
                    } else {
                        strAXYSYCVY = null;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    if (z14) {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    } else {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                    if (z14) {
                        h2DWlEszJ2B0a2 = LuF0Mbnr.eszJ2B0a();
                    } else {
                        h2DWlEszJ2B0a2 = LuF0Mbnr.eszJ2B0a();
                    }
                    sFMiYaMK94T.rJCQt16(497359033);
                    if (z15) {
                        JQAVH jqavhQ1ORKN3 = Db8eU7XV.q1ORKN(JQAVH.eszJ2B0a, CuakH3s9.eLbhX59K(), 0.0f, 2, null);
                        if (z14) {
                            fQLLw0g2 = CuakH3s9.aXYSYCVY();
                            i19 = 0;
                        } else {
                            i19 = 0;
                            fQLLw0g2 = GU39Hcg.qLLw0g(0);
                        }
                        int i25 = Bv3FS.surface1;
                        jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.GU39Hcg.osx7Pl0E(jqavhQ1ORKN3, fQLLw0g2, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i25, sFMiYaMK94T, i19), h2DWlEszJ2B0a), h2DWlEszJ2B0a), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i25, sFMiYaMK94T, i19), null, 2, null);
                    } else {
                        jqavhZDWsfFRp = JQAVH.eszJ2B0a;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    JQAVH.MY3jR mY3jR9 = JQAVH.eszJ2B0a;
                    int i26 = i12;
                    JQAVH jqavhOZ7qYn5 = Wg91SLQ.oZ7qYn(mY3jR9, 0.0f, 1, null);
                    JQAVH jqavhIvfTYNl3 = Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, null).ivfTYNl(jqavhZDWsfFRp);
                    N1vNRFSd n1vNRFSd3 = N1vNRFSd.eszJ2B0a;
                    N1vNRFSd.VVpVRy vVpVRyOZ7qYn3 = n1vNRFSd3.oZ7qYn();
                    RFQ3AA8.MY3jR mY3jR10 = RFQ3AA8.eszJ2B0a;
                    UvR31Td uvR31TdEszJ2B0a5 = VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn3, mY3jR10.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
                    JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl3);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR11 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR11.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    String str3 = txnDate;
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a5, mY3jR11.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR11.dUI84());
                    function2AXYSYCVY = mY3jR11.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR11.osx7Pl0E());
                    O5Z56VT6 o5z56vt8 = O5Z56VT6.eszJ2B0a;
                    JQAVH jqavhOZ7qYn6 = Wg91SLQ.oZ7qYn(mY3jR9, 0.0f, 1, null);
                    if (z14) {
                        i18 = 0;
                        fQLLw0g = GU39Hcg.qLLw0g(0);
                    } else {
                        i18 = 0;
                        fQLLw0g = GU39Hcg.qLLw0g(0);
                    }
                    JQAVH jqavhZDWsfFRp4 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Db8eU7XV.zPJpxWz(jqavhOZ7qYn6, fQLLw0g), h2DWlEszJ2B0a2), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Bv3FS.backgroundOffset2Weak, sFMiYaMK94T, i18), null, 2, null);
                    UvR31Td uvR31TdEszJ2B0a6 = VI3TfJlk.eszJ2B0a(n1vNRFSd3.oZ7qYn(), mY3jR10.qLLw0g(), sFMiYaMK94T, i18);
                    iEszJ2B0a2 = Lx1jI.eszJ2B0a(sFMiYaMK94T, i18);
                    RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
                    JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp4);
                    function0EszJ2B0a2 = mY3jR11.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a6, mY3jR11.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp6, mY3jR11.dUI84());
                    function2AXYSYCVY2 = mY3jR11.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E6, mY3jR11.osx7Pl0E());
                    uTIfLNK0(data, str3, strAXYSYCVY, h8UuVVi, vVpVRy3, onClick, jqavhOZ7qYn5, sFMiYaMK94T, (i26 & 14) | 1597440 | ((i26 << 3) & 458752));
                    monthlySpendBar = data.getMonthlySpendBar();
                    if (monthlySpendBar == null) {
                        monthlySpendBar2 = null;
                    } else {
                        monthlySpendBar2 = null;
                    }
                    sFMiYaMK94T.rJCQt16(-2056314864);
                    if (monthlySpendBar2 != null) {
                        rJCQt16(monthlySpendBar2, null, false, sFMiYaMK94T, 384, 2);
                        Unit unit3 = Unit.INSTANCE;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.dUI84();
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    z17 = z15;
                    jqavh3 = jqavh2;
                    z18 = z14;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: oi.Bv3FS
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return H8UuVVi.jdF33N(data, jqavh3, z18, z17, onClick, i10, i11, (SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 384;
            z12 = z10;
            i15 = i11 & 8;
            if (i15 != 0) {
                if ((i10 & 3072) == 0) {
                    z13 = z11;
                    if (sFMiYaMK94T.rtsRj(z13)) {
                        i16 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i16 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i12 |= i16;
                }
                if ((i11 & 16) != 0) {
                    i12 |= 24576;
                } else if ((i10 & 24576) == 0) {
                    if (sFMiYaMK94T.aNB31q(onClick)) {
                        i17 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i17 = 8192;
                    }
                    i12 |= i17;
                }
                if ((i12 & 9363) == 9362) {
                    if (i20 != 0) {
                        jqavh2 = JQAVH.eszJ2B0a;
                    }
                    if (i13 != 0) {
                        z14 = false;
                    } else {
                        z14 = z12;
                    }
                    if (i15 != 0) {
                        z15 = false;
                    } else {
                        z15 = z13;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-176863713, i12, -1, "net.one97.paytm.passbook.uthlisting.ui.widget.TxnMonthHeader (TxnMonthHeader.kt:78)");
                    }
                    sFMiYaMK94T.rJCQt16(497308481);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    androidx.compose.foundation.interaction.VVpVRy vVpVRy4 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    Mg.H8UuVVi spendSummaryState4 = data.getSpendSummaryState();
                    sFMiYaMK94T.rJCQt16(497310677);
                    zMTWLV = sFMiYaMK94T.mTWLV(spendSummaryState4);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV) {
                        objSgXstV2 = data.getSpendSummaryState();
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = data.getSpendSummaryState();
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    h8UuVVi = (Mg.H8UuVVi) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                    z16 = h8UuVVi instanceof Mg.H8UuVVi.RFQ3AA8;
                    if (z16) {
                        sFMiYaMK94T.rJCQt16(497318157);
                        sFMiYaMK94T.uYRSwDm();
                        txnDate = VX4rr.eszJ2B0a.aXYSYCVY(context, data.getTxnDate(), ((Mg.H8UuVVi.RFQ3AA8) h8UuVVi).eLbhX59K().eszJ2B0a());
                    } else if (h8UuVVi instanceof Mg.H8UuVVi.AAnYcst) {
                        sFMiYaMK94T.rJCQt16(497325197);
                        txnDate = yse280u.JQAVH.aXYSYCVY(Gyx10a.a11y_loading_monthly_spend, sFMiYaMK94T, 0);
                        sFMiYaMK94T.uYRSwDm();
                    } else if (h8UuVVi instanceof Mg.H8UuVVi.MY3jR) {
                        sFMiYaMK94T.rJCQt16(497328352);
                        mY3jR2 = (Mg.H8UuVVi.MY3jR) h8UuVVi;
                        if (mY3jR2.zDWsfFRp()) {
                            sFMiYaMK94T.rJCQt16(-1762657441);
                            txnDate = yse280u.JQAVH.aXYSYCVY(Gyx10a.pb_monthly_spend_refresh, sFMiYaMK94T, 0);
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            sFMiYaMK94T.rJCQt16(-1762577833);
                            numELbhX59K = mY3jR2.eLbhX59K();
                            if (numELbhX59K != null) {
                                iIntValue = numELbhX59K.intValue();
                            } else {
                                iIntValue = Gyx10a.pb_monthly_spend_default_error_msg;
                            }
                            txnDate = yse280u.JQAVH.aXYSYCVY(iIntValue, sFMiYaMK94T, 0);
                            sFMiYaMK94T.uYRSwDm();
                        }
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        if (h8UuVVi != null) {
                            sFMiYaMK94T.rJCQt16(497315585);
                            sFMiYaMK94T.uYRSwDm();
                            throw new NoWhenBranchMatchedException();
                        }
                        sFMiYaMK94T.rJCQt16(497336225);
                        sFMiYaMK94T.uYRSwDm();
                        txnDate = data.getTxnDate();
                    }
                    sFMiYaMK94T.rJCQt16(497337750);
                    if (z16) {
                        strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(Gyx10a.a11y_view_monthly_spend_categories, sFMiYaMK94T, 0);
                    } else {
                        strAXYSYCVY = null;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    if (z14) {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    } else {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                    if (z14) {
                        h2DWlEszJ2B0a2 = LuF0Mbnr.eszJ2B0a();
                    } else {
                        h2DWlEszJ2B0a2 = LuF0Mbnr.eszJ2B0a();
                    }
                    sFMiYaMK94T.rJCQt16(497359033);
                    if (z15) {
                        JQAVH jqavhQ1ORKN4 = Db8eU7XV.q1ORKN(JQAVH.eszJ2B0a, CuakH3s9.eLbhX59K(), 0.0f, 2, null);
                        if (z14) {
                            fQLLw0g2 = CuakH3s9.aXYSYCVY();
                            i19 = 0;
                        } else {
                            i19 = 0;
                            fQLLw0g2 = GU39Hcg.qLLw0g(0);
                        }
                        int i27 = Bv3FS.surface1;
                        jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.GU39Hcg.osx7Pl0E(jqavhQ1ORKN4, fQLLw0g2, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i27, sFMiYaMK94T, i19), h2DWlEszJ2B0a), h2DWlEszJ2B0a), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i27, sFMiYaMK94T, i19), null, 2, null);
                    } else {
                        jqavhZDWsfFRp = JQAVH.eszJ2B0a;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    JQAVH.MY3jR mY3jR12 = JQAVH.eszJ2B0a;
                    int i28 = i12;
                    JQAVH jqavhOZ7qYn7 = Wg91SLQ.oZ7qYn(mY3jR12, 0.0f, 1, null);
                    JQAVH jqavhIvfTYNl4 = Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, null).ivfTYNl(jqavhZDWsfFRp);
                    N1vNRFSd n1vNRFSd4 = N1vNRFSd.eszJ2B0a;
                    N1vNRFSd.VVpVRy vVpVRyOZ7qYn4 = n1vNRFSd4.oZ7qYn();
                    RFQ3AA8.MY3jR mY3jR13 = RFQ3AA8.eszJ2B0a;
                    UvR31Td uvR31TdEszJ2B0a7 = VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn4, mY3jR13.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
                    JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl4);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR14 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR14.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    String str4 = txnDate;
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a7, mY3jR14.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp7, mY3jR14.dUI84());
                    function2AXYSYCVY = mY3jR14.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E7, mY3jR14.osx7Pl0E());
                    O5Z56VT6 o5z56vt9 = O5Z56VT6.eszJ2B0a;
                    JQAVH jqavhOZ7qYn8 = Wg91SLQ.oZ7qYn(mY3jR12, 0.0f, 1, null);
                    if (z14) {
                        i18 = 0;
                        fQLLw0g = GU39Hcg.qLLw0g(0);
                    } else {
                        i18 = 0;
                        fQLLw0g = GU39Hcg.qLLw0g(0);
                    }
                    JQAVH jqavhZDWsfFRp5 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Db8eU7XV.zPJpxWz(jqavhOZ7qYn8, fQLLw0g), h2DWlEszJ2B0a2), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Bv3FS.backgroundOffset2Weak, sFMiYaMK94T, i18), null, 2, null);
                    UvR31Td uvR31TdEszJ2B0a8 = VI3TfJlk.eszJ2B0a(n1vNRFSd4.oZ7qYn(), mY3jR13.qLLw0g(), sFMiYaMK94T, i18);
                    iEszJ2B0a2 = Lx1jI.eszJ2B0a(sFMiYaMK94T, i18);
                    RkdvoZ rkdvoZZDWsfFRp8 = sFMiYaMK94T.zDWsfFRp();
                    JQAVH jqavhOsx7Pl0E8 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp5);
                    function0EszJ2B0a2 = mY3jR14.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a8, mY3jR14.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp8, mY3jR14.dUI84());
                    function2AXYSYCVY2 = mY3jR14.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E8, mY3jR14.osx7Pl0E());
                    uTIfLNK0(data, str4, strAXYSYCVY, h8UuVVi, vVpVRy4, onClick, jqavhOZ7qYn7, sFMiYaMK94T, (i28 & 14) | 1597440 | ((i28 << 3) & 458752));
                    monthlySpendBar = data.getMonthlySpendBar();
                    if (monthlySpendBar == null) {
                        monthlySpendBar2 = null;
                    } else {
                        monthlySpendBar2 = null;
                    }
                    sFMiYaMK94T.rJCQt16(-2056314864);
                    if (monthlySpendBar2 != null) {
                        rJCQt16(monthlySpendBar2, null, false, sFMiYaMK94T, 384, 2);
                        Unit unit4 = Unit.INSTANCE;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.dUI84();
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    z17 = z15;
                    jqavh3 = jqavh2;
                    z18 = z14;
                } else {
                    if (i20 != 0) {
                        jqavh2 = JQAVH.eszJ2B0a;
                    }
                    if (i13 != 0) {
                        z14 = false;
                    } else {
                        z14 = z12;
                    }
                    if (i15 != 0) {
                        z15 = false;
                    } else {
                        z15 = z13;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-176863713, i12, -1, "net.one97.paytm.passbook.uthlisting.ui.widget.TxnMonthHeader (TxnMonthHeader.kt:78)");
                    }
                    sFMiYaMK94T.rJCQt16(497308481);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    androidx.compose.foundation.interaction.VVpVRy vVpVRy5 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    Mg.H8UuVVi spendSummaryState5 = data.getSpendSummaryState();
                    sFMiYaMK94T.rJCQt16(497310677);
                    zMTWLV = sFMiYaMK94T.mTWLV(spendSummaryState5);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV) {
                        objSgXstV2 = data.getSpendSummaryState();
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = data.getSpendSummaryState();
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    h8UuVVi = (Mg.H8UuVVi) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                    z16 = h8UuVVi instanceof Mg.H8UuVVi.RFQ3AA8;
                    if (z16) {
                        sFMiYaMK94T.rJCQt16(497318157);
                        sFMiYaMK94T.uYRSwDm();
                        txnDate = VX4rr.eszJ2B0a.aXYSYCVY(context, data.getTxnDate(), ((Mg.H8UuVVi.RFQ3AA8) h8UuVVi).eLbhX59K().eszJ2B0a());
                    } else if (h8UuVVi instanceof Mg.H8UuVVi.AAnYcst) {
                        sFMiYaMK94T.rJCQt16(497325197);
                        txnDate = yse280u.JQAVH.aXYSYCVY(Gyx10a.a11y_loading_monthly_spend, sFMiYaMK94T, 0);
                        sFMiYaMK94T.uYRSwDm();
                    } else if (h8UuVVi instanceof Mg.H8UuVVi.MY3jR) {
                        sFMiYaMK94T.rJCQt16(497328352);
                        mY3jR2 = (Mg.H8UuVVi.MY3jR) h8UuVVi;
                        if (mY3jR2.zDWsfFRp()) {
                            sFMiYaMK94T.rJCQt16(-1762657441);
                            txnDate = yse280u.JQAVH.aXYSYCVY(Gyx10a.pb_monthly_spend_refresh, sFMiYaMK94T, 0);
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            sFMiYaMK94T.rJCQt16(-1762577833);
                            numELbhX59K = mY3jR2.eLbhX59K();
                            if (numELbhX59K != null) {
                                iIntValue = numELbhX59K.intValue();
                            } else {
                                iIntValue = Gyx10a.pb_monthly_spend_default_error_msg;
                            }
                            txnDate = yse280u.JQAVH.aXYSYCVY(iIntValue, sFMiYaMK94T, 0);
                            sFMiYaMK94T.uYRSwDm();
                        }
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        if (h8UuVVi != null) {
                            sFMiYaMK94T.rJCQt16(497315585);
                            sFMiYaMK94T.uYRSwDm();
                            throw new NoWhenBranchMatchedException();
                        }
                        sFMiYaMK94T.rJCQt16(497336225);
                        sFMiYaMK94T.uYRSwDm();
                        txnDate = data.getTxnDate();
                    }
                    sFMiYaMK94T.rJCQt16(497337750);
                    if (z16) {
                        strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(Gyx10a.a11y_view_monthly_spend_categories, sFMiYaMK94T, 0);
                    } else {
                        strAXYSYCVY = null;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    if (z14) {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    } else {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                    if (z14) {
                        h2DWlEszJ2B0a2 = LuF0Mbnr.eszJ2B0a();
                    } else {
                        h2DWlEszJ2B0a2 = LuF0Mbnr.eszJ2B0a();
                    }
                    sFMiYaMK94T.rJCQt16(497359033);
                    if (z15) {
                        JQAVH jqavhQ1ORKN5 = Db8eU7XV.q1ORKN(JQAVH.eszJ2B0a, CuakH3s9.eLbhX59K(), 0.0f, 2, null);
                        if (z14) {
                            fQLLw0g2 = CuakH3s9.aXYSYCVY();
                            i19 = 0;
                        } else {
                            i19 = 0;
                            fQLLw0g2 = GU39Hcg.qLLw0g(0);
                        }
                        int i29 = Bv3FS.surface1;
                        jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.GU39Hcg.osx7Pl0E(jqavhQ1ORKN5, fQLLw0g2, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i29, sFMiYaMK94T, i19), h2DWlEszJ2B0a), h2DWlEszJ2B0a), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i29, sFMiYaMK94T, i19), null, 2, null);
                    } else {
                        jqavhZDWsfFRp = JQAVH.eszJ2B0a;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    JQAVH.MY3jR mY3jR15 = JQAVH.eszJ2B0a;
                    int i210 = i12;
                    JQAVH jqavhOZ7qYn9 = Wg91SLQ.oZ7qYn(mY3jR15, 0.0f, 1, null);
                    JQAVH jqavhIvfTYNl5 = Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, null).ivfTYNl(jqavhZDWsfFRp);
                    N1vNRFSd n1vNRFSd5 = N1vNRFSd.eszJ2B0a;
                    N1vNRFSd.VVpVRy vVpVRyOZ7qYn5 = n1vNRFSd5.oZ7qYn();
                    RFQ3AA8.MY3jR mY3jR16 = RFQ3AA8.eszJ2B0a;
                    UvR31Td uvR31TdEszJ2B0a9 = VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn5, mY3jR16.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp9 = sFMiYaMK94T.zDWsfFRp();
                    JQAVH jqavhOsx7Pl0E9 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl5);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR17 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR17.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    String str5 = txnDate;
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a9, mY3jR17.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp9, mY3jR17.dUI84());
                    function2AXYSYCVY = mY3jR17.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E9, mY3jR17.osx7Pl0E());
                    O5Z56VT6 o5z56vt10 = O5Z56VT6.eszJ2B0a;
                    JQAVH jqavhOZ7qYn10 = Wg91SLQ.oZ7qYn(mY3jR15, 0.0f, 1, null);
                    if (z14) {
                        i18 = 0;
                        fQLLw0g = GU39Hcg.qLLw0g(0);
                    } else {
                        i18 = 0;
                        fQLLw0g = GU39Hcg.qLLw0g(0);
                    }
                    JQAVH jqavhZDWsfFRp6 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Db8eU7XV.zPJpxWz(jqavhOZ7qYn10, fQLLw0g), h2DWlEszJ2B0a2), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Bv3FS.backgroundOffset2Weak, sFMiYaMK94T, i18), null, 2, null);
                    UvR31Td uvR31TdEszJ2B0a10 = VI3TfJlk.eszJ2B0a(n1vNRFSd5.oZ7qYn(), mY3jR16.qLLw0g(), sFMiYaMK94T, i18);
                    iEszJ2B0a2 = Lx1jI.eszJ2B0a(sFMiYaMK94T, i18);
                    RkdvoZ rkdvoZZDWsfFRp10 = sFMiYaMK94T.zDWsfFRp();
                    JQAVH jqavhOsx7Pl0E10 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp6);
                    function0EszJ2B0a2 = mY3jR17.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a10, mY3jR17.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp10, mY3jR17.dUI84());
                    function2AXYSYCVY2 = mY3jR17.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E10, mY3jR17.osx7Pl0E());
                    uTIfLNK0(data, str5, strAXYSYCVY, h8UuVVi, vVpVRy5, onClick, jqavhOZ7qYn9, sFMiYaMK94T, (i210 & 14) | 1597440 | ((i210 << 3) & 458752));
                    monthlySpendBar = data.getMonthlySpendBar();
                    if (monthlySpendBar == null) {
                        monthlySpendBar2 = null;
                    } else {
                        monthlySpendBar2 = null;
                    }
                    sFMiYaMK94T.rJCQt16(-2056314864);
                    if (monthlySpendBar2 != null) {
                        rJCQt16(monthlySpendBar2, null, false, sFMiYaMK94T, 384, 2);
                        Unit unit5 = Unit.INSTANCE;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.dUI84();
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    z17 = z15;
                    jqavh3 = jqavh2;
                    z18 = z14;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: oi.Bv3FS
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return H8UuVVi.jdF33N(data, jqavh3, z18, z17, onClick, i10, i11, (SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 3072;
            z13 = z11;
            if ((i11 & 16) != 0) {
                i12 |= 24576;
            } else if ((i10 & 24576) == 0) {
                if (sFMiYaMK94T.aNB31q(onClick)) {
                    i17 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i17 = 8192;
                }
                i12 |= i17;
            }
            if ((i12 & 9363) == 9362) {
                if (i20 != 0) {
                    jqavh2 = JQAVH.eszJ2B0a;
                }
                if (i13 != 0) {
                    z14 = false;
                } else {
                    z14 = z12;
                }
                if (i15 != 0) {
                    z15 = false;
                } else {
                    z15 = z13;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-176863713, i12, -1, "net.one97.paytm.passbook.uthlisting.ui.widget.TxnMonthHeader (TxnMonthHeader.kt:78)");
                }
                sFMiYaMK94T.rJCQt16(497308481);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                androidx.compose.foundation.interaction.VVpVRy vVpVRy6 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                Mg.H8UuVVi spendSummaryState6 = data.getSpendSummaryState();
                sFMiYaMK94T.rJCQt16(497310677);
                zMTWLV = sFMiYaMK94T.mTWLV(spendSummaryState6);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV2 = data.getSpendSummaryState();
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = data.getSpendSummaryState();
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                h8UuVVi = (Mg.H8UuVVi) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                z16 = h8UuVVi instanceof Mg.H8UuVVi.RFQ3AA8;
                if (z16) {
                    sFMiYaMK94T.rJCQt16(497318157);
                    sFMiYaMK94T.uYRSwDm();
                    txnDate = VX4rr.eszJ2B0a.aXYSYCVY(context, data.getTxnDate(), ((Mg.H8UuVVi.RFQ3AA8) h8UuVVi).eLbhX59K().eszJ2B0a());
                } else if (h8UuVVi instanceof Mg.H8UuVVi.AAnYcst) {
                    sFMiYaMK94T.rJCQt16(497325197);
                    txnDate = yse280u.JQAVH.aXYSYCVY(Gyx10a.a11y_loading_monthly_spend, sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                } else if (h8UuVVi instanceof Mg.H8UuVVi.MY3jR) {
                    sFMiYaMK94T.rJCQt16(497328352);
                    mY3jR2 = (Mg.H8UuVVi.MY3jR) h8UuVVi;
                    if (mY3jR2.zDWsfFRp()) {
                        sFMiYaMK94T.rJCQt16(-1762657441);
                        txnDate = yse280u.JQAVH.aXYSYCVY(Gyx10a.pb_monthly_spend_refresh, sFMiYaMK94T, 0);
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        sFMiYaMK94T.rJCQt16(-1762577833);
                        numELbhX59K = mY3jR2.eLbhX59K();
                        if (numELbhX59K != null) {
                            iIntValue = numELbhX59K.intValue();
                        } else {
                            iIntValue = Gyx10a.pb_monthly_spend_default_error_msg;
                        }
                        txnDate = yse280u.JQAVH.aXYSYCVY(iIntValue, sFMiYaMK94T, 0);
                        sFMiYaMK94T.uYRSwDm();
                    }
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    if (h8UuVVi != null) {
                        sFMiYaMK94T.rJCQt16(497315585);
                        sFMiYaMK94T.uYRSwDm();
                        throw new NoWhenBranchMatchedException();
                    }
                    sFMiYaMK94T.rJCQt16(497336225);
                    sFMiYaMK94T.uYRSwDm();
                    txnDate = data.getTxnDate();
                }
                sFMiYaMK94T.rJCQt16(497337750);
                if (z16) {
                    strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(Gyx10a.a11y_view_monthly_spend_categories, sFMiYaMK94T, 0);
                } else {
                    strAXYSYCVY = null;
                }
                sFMiYaMK94T.uYRSwDm();
                if (z14) {
                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                } else {
                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                }
                if (z14) {
                    h2DWlEszJ2B0a2 = LuF0Mbnr.eszJ2B0a();
                } else {
                    h2DWlEszJ2B0a2 = LuF0Mbnr.eszJ2B0a();
                }
                sFMiYaMK94T.rJCQt16(497359033);
                if (z15) {
                    JQAVH jqavhQ1ORKN6 = Db8eU7XV.q1ORKN(JQAVH.eszJ2B0a, CuakH3s9.eLbhX59K(), 0.0f, 2, null);
                    if (z14) {
                        fQLLw0g2 = CuakH3s9.aXYSYCVY();
                        i19 = 0;
                    } else {
                        i19 = 0;
                        fQLLw0g2 = GU39Hcg.qLLw0g(0);
                    }
                    int i211 = Bv3FS.surface1;
                    jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.GU39Hcg.osx7Pl0E(jqavhQ1ORKN6, fQLLw0g2, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i211, sFMiYaMK94T, i19), h2DWlEszJ2B0a), h2DWlEszJ2B0a), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i211, sFMiYaMK94T, i19), null, 2, null);
                } else {
                    jqavhZDWsfFRp = JQAVH.eszJ2B0a;
                }
                sFMiYaMK94T.uYRSwDm();
                JQAVH.MY3jR mY3jR18 = JQAVH.eszJ2B0a;
                int i212 = i12;
                JQAVH jqavhOZ7qYn11 = Wg91SLQ.oZ7qYn(mY3jR18, 0.0f, 1, null);
                JQAVH jqavhIvfTYNl6 = Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, null).ivfTYNl(jqavhZDWsfFRp);
                N1vNRFSd n1vNRFSd6 = N1vNRFSd.eszJ2B0a;
                N1vNRFSd.VVpVRy vVpVRyOZ7qYn6 = n1vNRFSd6.oZ7qYn();
                RFQ3AA8.MY3jR mY3jR19 = RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdEszJ2B0a11 = VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn6, mY3jR19.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp11 = sFMiYaMK94T.zDWsfFRp();
                JQAVH jqavhOsx7Pl0E11 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl6);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR110 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR110.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                String str6 = txnDate;
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a11, mY3jR110.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp11, mY3jR110.dUI84());
                function2AXYSYCVY = mY3jR110.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E11, mY3jR110.osx7Pl0E());
                O5Z56VT6 o5z56vt11 = O5Z56VT6.eszJ2B0a;
                JQAVH jqavhOZ7qYn12 = Wg91SLQ.oZ7qYn(mY3jR18, 0.0f, 1, null);
                if (z14) {
                    i18 = 0;
                    fQLLw0g = GU39Hcg.qLLw0g(0);
                } else {
                    i18 = 0;
                    fQLLw0g = GU39Hcg.qLLw0g(0);
                }
                JQAVH jqavhZDWsfFRp7 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Db8eU7XV.zPJpxWz(jqavhOZ7qYn12, fQLLw0g), h2DWlEszJ2B0a2), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Bv3FS.backgroundOffset2Weak, sFMiYaMK94T, i18), null, 2, null);
                UvR31Td uvR31TdEszJ2B0a12 = VI3TfJlk.eszJ2B0a(n1vNRFSd6.oZ7qYn(), mY3jR19.qLLw0g(), sFMiYaMK94T, i18);
                iEszJ2B0a2 = Lx1jI.eszJ2B0a(sFMiYaMK94T, i18);
                RkdvoZ rkdvoZZDWsfFRp12 = sFMiYaMK94T.zDWsfFRp();
                JQAVH jqavhOsx7Pl0E12 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp7);
                function0EszJ2B0a2 = mY3jR110.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a12, mY3jR110.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp12, mY3jR110.dUI84());
                function2AXYSYCVY2 = mY3jR110.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E12, mY3jR110.osx7Pl0E());
                uTIfLNK0(data, str6, strAXYSYCVY, h8UuVVi, vVpVRy6, onClick, jqavhOZ7qYn11, sFMiYaMK94T, (i212 & 14) | 1597440 | ((i212 << 3) & 458752));
                monthlySpendBar = data.getMonthlySpendBar();
                if (monthlySpendBar == null) {
                    monthlySpendBar2 = null;
                } else {
                    monthlySpendBar2 = null;
                }
                sFMiYaMK94T.rJCQt16(-2056314864);
                if (monthlySpendBar2 != null) {
                    rJCQt16(monthlySpendBar2, null, false, sFMiYaMK94T, 384, 2);
                    Unit unit6 = Unit.INSTANCE;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                z17 = z15;
                jqavh3 = jqavh2;
                z18 = z14;
            } else {
                if (i20 != 0) {
                    jqavh2 = JQAVH.eszJ2B0a;
                }
                if (i13 != 0) {
                    z14 = false;
                } else {
                    z14 = z12;
                }
                if (i15 != 0) {
                    z15 = false;
                } else {
                    z15 = z13;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-176863713, i12, -1, "net.one97.paytm.passbook.uthlisting.ui.widget.TxnMonthHeader (TxnMonthHeader.kt:78)");
                }
                sFMiYaMK94T.rJCQt16(497308481);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                androidx.compose.foundation.interaction.VVpVRy vVpVRy7 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                Mg.H8UuVVi spendSummaryState7 = data.getSpendSummaryState();
                sFMiYaMK94T.rJCQt16(497310677);
                zMTWLV = sFMiYaMK94T.mTWLV(spendSummaryState7);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV2 = data.getSpendSummaryState();
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = data.getSpendSummaryState();
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                h8UuVVi = (Mg.H8UuVVi) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                z16 = h8UuVVi instanceof Mg.H8UuVVi.RFQ3AA8;
                if (z16) {
                    sFMiYaMK94T.rJCQt16(497318157);
                    sFMiYaMK94T.uYRSwDm();
                    txnDate = VX4rr.eszJ2B0a.aXYSYCVY(context, data.getTxnDate(), ((Mg.H8UuVVi.RFQ3AA8) h8UuVVi).eLbhX59K().eszJ2B0a());
                } else if (h8UuVVi instanceof Mg.H8UuVVi.AAnYcst) {
                    sFMiYaMK94T.rJCQt16(497325197);
                    txnDate = yse280u.JQAVH.aXYSYCVY(Gyx10a.a11y_loading_monthly_spend, sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                } else if (h8UuVVi instanceof Mg.H8UuVVi.MY3jR) {
                    sFMiYaMK94T.rJCQt16(497328352);
                    mY3jR2 = (Mg.H8UuVVi.MY3jR) h8UuVVi;
                    if (mY3jR2.zDWsfFRp()) {
                        sFMiYaMK94T.rJCQt16(-1762657441);
                        txnDate = yse280u.JQAVH.aXYSYCVY(Gyx10a.pb_monthly_spend_refresh, sFMiYaMK94T, 0);
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        sFMiYaMK94T.rJCQt16(-1762577833);
                        numELbhX59K = mY3jR2.eLbhX59K();
                        if (numELbhX59K != null) {
                            iIntValue = numELbhX59K.intValue();
                        } else {
                            iIntValue = Gyx10a.pb_monthly_spend_default_error_msg;
                        }
                        txnDate = yse280u.JQAVH.aXYSYCVY(iIntValue, sFMiYaMK94T, 0);
                        sFMiYaMK94T.uYRSwDm();
                    }
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    if (h8UuVVi != null) {
                        sFMiYaMK94T.rJCQt16(497315585);
                        sFMiYaMK94T.uYRSwDm();
                        throw new NoWhenBranchMatchedException();
                    }
                    sFMiYaMK94T.rJCQt16(497336225);
                    sFMiYaMK94T.uYRSwDm();
                    txnDate = data.getTxnDate();
                }
                sFMiYaMK94T.rJCQt16(497337750);
                if (z16) {
                    strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(Gyx10a.a11y_view_monthly_spend_categories, sFMiYaMK94T, 0);
                } else {
                    strAXYSYCVY = null;
                }
                sFMiYaMK94T.uYRSwDm();
                if (z14) {
                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                } else {
                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                }
                if (z14) {
                    h2DWlEszJ2B0a2 = LuF0Mbnr.eszJ2B0a();
                } else {
                    h2DWlEszJ2B0a2 = LuF0Mbnr.eszJ2B0a();
                }
                sFMiYaMK94T.rJCQt16(497359033);
                if (z15) {
                    JQAVH jqavhQ1ORKN7 = Db8eU7XV.q1ORKN(JQAVH.eszJ2B0a, CuakH3s9.eLbhX59K(), 0.0f, 2, null);
                    if (z14) {
                        fQLLw0g2 = CuakH3s9.aXYSYCVY();
                        i19 = 0;
                    } else {
                        i19 = 0;
                        fQLLw0g2 = GU39Hcg.qLLw0g(0);
                    }
                    int i213 = Bv3FS.surface1;
                    jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.GU39Hcg.osx7Pl0E(jqavhQ1ORKN7, fQLLw0g2, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i213, sFMiYaMK94T, i19), h2DWlEszJ2B0a), h2DWlEszJ2B0a), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i213, sFMiYaMK94T, i19), null, 2, null);
                } else {
                    jqavhZDWsfFRp = JQAVH.eszJ2B0a;
                }
                sFMiYaMK94T.uYRSwDm();
                JQAVH.MY3jR mY3jR111 = JQAVH.eszJ2B0a;
                int i214 = i12;
                JQAVH jqavhOZ7qYn13 = Wg91SLQ.oZ7qYn(mY3jR111, 0.0f, 1, null);
                JQAVH jqavhIvfTYNl7 = Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, null).ivfTYNl(jqavhZDWsfFRp);
                N1vNRFSd n1vNRFSd7 = N1vNRFSd.eszJ2B0a;
                N1vNRFSd.VVpVRy vVpVRyOZ7qYn7 = n1vNRFSd7.oZ7qYn();
                RFQ3AA8.MY3jR mY3jR112 = RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdEszJ2B0a13 = VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn7, mY3jR112.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp13 = sFMiYaMK94T.zDWsfFRp();
                JQAVH jqavhOsx7Pl0E13 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl7);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR113 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR113.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                String str7 = txnDate;
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a13, mY3jR113.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp13, mY3jR113.dUI84());
                function2AXYSYCVY = mY3jR113.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E13, mY3jR113.osx7Pl0E());
                O5Z56VT6 o5z56vt12 = O5Z56VT6.eszJ2B0a;
                JQAVH jqavhOZ7qYn14 = Wg91SLQ.oZ7qYn(mY3jR111, 0.0f, 1, null);
                if (z14) {
                    i18 = 0;
                    fQLLw0g = GU39Hcg.qLLw0g(0);
                } else {
                    i18 = 0;
                    fQLLw0g = GU39Hcg.qLLw0g(0);
                }
                JQAVH jqavhZDWsfFRp8 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Db8eU7XV.zPJpxWz(jqavhOZ7qYn14, fQLLw0g), h2DWlEszJ2B0a2), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Bv3FS.backgroundOffset2Weak, sFMiYaMK94T, i18), null, 2, null);
                UvR31Td uvR31TdEszJ2B0a14 = VI3TfJlk.eszJ2B0a(n1vNRFSd7.oZ7qYn(), mY3jR112.qLLw0g(), sFMiYaMK94T, i18);
                iEszJ2B0a2 = Lx1jI.eszJ2B0a(sFMiYaMK94T, i18);
                RkdvoZ rkdvoZZDWsfFRp14 = sFMiYaMK94T.zDWsfFRp();
                JQAVH jqavhOsx7Pl0E14 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp8);
                function0EszJ2B0a2 = mY3jR113.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a14, mY3jR113.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp14, mY3jR113.dUI84());
                function2AXYSYCVY2 = mY3jR113.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E14, mY3jR113.osx7Pl0E());
                uTIfLNK0(data, str7, strAXYSYCVY, h8UuVVi, vVpVRy7, onClick, jqavhOZ7qYn13, sFMiYaMK94T, (i214 & 14) | 1597440 | ((i214 << 3) & 458752));
                monthlySpendBar = data.getMonthlySpendBar();
                if (monthlySpendBar == null) {
                    monthlySpendBar2 = null;
                } else {
                    monthlySpendBar2 = null;
                }
                sFMiYaMK94T.rJCQt16(-2056314864);
                if (monthlySpendBar2 != null) {
                    rJCQt16(monthlySpendBar2, null, false, sFMiYaMK94T, 384, 2);
                    Unit unit7 = Unit.INSTANCE;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                z17 = z15;
                jqavh3 = jqavh2;
                z18 = z14;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: oi.Bv3FS
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return H8UuVVi.jdF33N(data, jqavh3, z18, z17, onClick, i10, i11, (SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 48;
        jqavh2 = jqavh;
        i13 = i11 & 4;
        if (i13 != 0) {
            if ((i10 & 384) == 0) {
                z12 = z10;
                if (sFMiYaMK94T.rtsRj(z12)) {
                    i14 = 256;
                } else {
                    i14 = 128;
                }
                i12 |= i14;
            }
            i15 = i11 & 8;
            if (i15 != 0) {
                if ((i10 & 3072) == 0) {
                    z13 = z11;
                    if (sFMiYaMK94T.rtsRj(z13)) {
                        i16 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i16 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i12 |= i16;
                }
                if ((i11 & 16) != 0) {
                    i12 |= 24576;
                } else if ((i10 & 24576) == 0) {
                    if (sFMiYaMK94T.aNB31q(onClick)) {
                        i17 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i17 = 8192;
                    }
                    i12 |= i17;
                }
                if ((i12 & 9363) == 9362) {
                    if (i20 != 0) {
                        jqavh2 = JQAVH.eszJ2B0a;
                    }
                    if (i13 != 0) {
                        z14 = false;
                    } else {
                        z14 = z12;
                    }
                    if (i15 != 0) {
                        z15 = false;
                    } else {
                        z15 = z13;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-176863713, i12, -1, "net.one97.paytm.passbook.uthlisting.ui.widget.TxnMonthHeader (TxnMonthHeader.kt:78)");
                    }
                    sFMiYaMK94T.rJCQt16(497308481);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    androidx.compose.foundation.interaction.VVpVRy vVpVRy8 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    Mg.H8UuVVi spendSummaryState8 = data.getSpendSummaryState();
                    sFMiYaMK94T.rJCQt16(497310677);
                    zMTWLV = sFMiYaMK94T.mTWLV(spendSummaryState8);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV) {
                        objSgXstV2 = data.getSpendSummaryState();
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = data.getSpendSummaryState();
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    h8UuVVi = (Mg.H8UuVVi) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                    z16 = h8UuVVi instanceof Mg.H8UuVVi.RFQ3AA8;
                    if (z16) {
                        sFMiYaMK94T.rJCQt16(497318157);
                        sFMiYaMK94T.uYRSwDm();
                        txnDate = VX4rr.eszJ2B0a.aXYSYCVY(context, data.getTxnDate(), ((Mg.H8UuVVi.RFQ3AA8) h8UuVVi).eLbhX59K().eszJ2B0a());
                    } else if (h8UuVVi instanceof Mg.H8UuVVi.AAnYcst) {
                        sFMiYaMK94T.rJCQt16(497325197);
                        txnDate = yse280u.JQAVH.aXYSYCVY(Gyx10a.a11y_loading_monthly_spend, sFMiYaMK94T, 0);
                        sFMiYaMK94T.uYRSwDm();
                    } else if (h8UuVVi instanceof Mg.H8UuVVi.MY3jR) {
                        sFMiYaMK94T.rJCQt16(497328352);
                        mY3jR2 = (Mg.H8UuVVi.MY3jR) h8UuVVi;
                        if (mY3jR2.zDWsfFRp()) {
                            sFMiYaMK94T.rJCQt16(-1762657441);
                            txnDate = yse280u.JQAVH.aXYSYCVY(Gyx10a.pb_monthly_spend_refresh, sFMiYaMK94T, 0);
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            sFMiYaMK94T.rJCQt16(-1762577833);
                            numELbhX59K = mY3jR2.eLbhX59K();
                            if (numELbhX59K != null) {
                                iIntValue = numELbhX59K.intValue();
                            } else {
                                iIntValue = Gyx10a.pb_monthly_spend_default_error_msg;
                            }
                            txnDate = yse280u.JQAVH.aXYSYCVY(iIntValue, sFMiYaMK94T, 0);
                            sFMiYaMK94T.uYRSwDm();
                        }
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        if (h8UuVVi != null) {
                            sFMiYaMK94T.rJCQt16(497315585);
                            sFMiYaMK94T.uYRSwDm();
                            throw new NoWhenBranchMatchedException();
                        }
                        sFMiYaMK94T.rJCQt16(497336225);
                        sFMiYaMK94T.uYRSwDm();
                        txnDate = data.getTxnDate();
                    }
                    sFMiYaMK94T.rJCQt16(497337750);
                    if (z16) {
                        strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(Gyx10a.a11y_view_monthly_spend_categories, sFMiYaMK94T, 0);
                    } else {
                        strAXYSYCVY = null;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    if (z14) {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    } else {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                    if (z14) {
                        h2DWlEszJ2B0a2 = LuF0Mbnr.eszJ2B0a();
                    } else {
                        h2DWlEszJ2B0a2 = LuF0Mbnr.eszJ2B0a();
                    }
                    sFMiYaMK94T.rJCQt16(497359033);
                    if (z15) {
                        JQAVH jqavhQ1ORKN8 = Db8eU7XV.q1ORKN(JQAVH.eszJ2B0a, CuakH3s9.eLbhX59K(), 0.0f, 2, null);
                        if (z14) {
                            fQLLw0g2 = CuakH3s9.aXYSYCVY();
                            i19 = 0;
                        } else {
                            i19 = 0;
                            fQLLw0g2 = GU39Hcg.qLLw0g(0);
                        }
                        int i215 = Bv3FS.surface1;
                        jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.GU39Hcg.osx7Pl0E(jqavhQ1ORKN8, fQLLw0g2, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i215, sFMiYaMK94T, i19), h2DWlEszJ2B0a), h2DWlEszJ2B0a), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i215, sFMiYaMK94T, i19), null, 2, null);
                    } else {
                        jqavhZDWsfFRp = JQAVH.eszJ2B0a;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    JQAVH.MY3jR mY3jR114 = JQAVH.eszJ2B0a;
                    int i216 = i12;
                    JQAVH jqavhOZ7qYn15 = Wg91SLQ.oZ7qYn(mY3jR114, 0.0f, 1, null);
                    JQAVH jqavhIvfTYNl8 = Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, null).ivfTYNl(jqavhZDWsfFRp);
                    N1vNRFSd n1vNRFSd8 = N1vNRFSd.eszJ2B0a;
                    N1vNRFSd.VVpVRy vVpVRyOZ7qYn8 = n1vNRFSd8.oZ7qYn();
                    RFQ3AA8.MY3jR mY3jR115 = RFQ3AA8.eszJ2B0a;
                    UvR31Td uvR31TdEszJ2B0a15 = VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn8, mY3jR115.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp15 = sFMiYaMK94T.zDWsfFRp();
                    JQAVH jqavhOsx7Pl0E15 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl8);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR116 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR116.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    String str8 = txnDate;
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a15, mY3jR116.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp15, mY3jR116.dUI84());
                    function2AXYSYCVY = mY3jR116.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E15, mY3jR116.osx7Pl0E());
                    O5Z56VT6 o5z56vt13 = O5Z56VT6.eszJ2B0a;
                    JQAVH jqavhOZ7qYn16 = Wg91SLQ.oZ7qYn(mY3jR114, 0.0f, 1, null);
                    if (z14) {
                        i18 = 0;
                        fQLLw0g = GU39Hcg.qLLw0g(0);
                    } else {
                        i18 = 0;
                        fQLLw0g = GU39Hcg.qLLw0g(0);
                    }
                    JQAVH jqavhZDWsfFRp9 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Db8eU7XV.zPJpxWz(jqavhOZ7qYn16, fQLLw0g), h2DWlEszJ2B0a2), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Bv3FS.backgroundOffset2Weak, sFMiYaMK94T, i18), null, 2, null);
                    UvR31Td uvR31TdEszJ2B0a16 = VI3TfJlk.eszJ2B0a(n1vNRFSd8.oZ7qYn(), mY3jR115.qLLw0g(), sFMiYaMK94T, i18);
                    iEszJ2B0a2 = Lx1jI.eszJ2B0a(sFMiYaMK94T, i18);
                    RkdvoZ rkdvoZZDWsfFRp16 = sFMiYaMK94T.zDWsfFRp();
                    JQAVH jqavhOsx7Pl0E16 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp9);
                    function0EszJ2B0a2 = mY3jR116.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a16, mY3jR116.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp16, mY3jR116.dUI84());
                    function2AXYSYCVY2 = mY3jR116.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E16, mY3jR116.osx7Pl0E());
                    uTIfLNK0(data, str8, strAXYSYCVY, h8UuVVi, vVpVRy8, onClick, jqavhOZ7qYn15, sFMiYaMK94T, (i216 & 14) | 1597440 | ((i216 << 3) & 458752));
                    monthlySpendBar = data.getMonthlySpendBar();
                    if (monthlySpendBar == null) {
                        monthlySpendBar2 = null;
                    } else {
                        monthlySpendBar2 = null;
                    }
                    sFMiYaMK94T.rJCQt16(-2056314864);
                    if (monthlySpendBar2 != null) {
                        rJCQt16(monthlySpendBar2, null, false, sFMiYaMK94T, 384, 2);
                        Unit unit8 = Unit.INSTANCE;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.dUI84();
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    z17 = z15;
                    jqavh3 = jqavh2;
                    z18 = z14;
                } else {
                    if (i20 != 0) {
                        jqavh2 = JQAVH.eszJ2B0a;
                    }
                    if (i13 != 0) {
                        z14 = false;
                    } else {
                        z14 = z12;
                    }
                    if (i15 != 0) {
                        z15 = false;
                    } else {
                        z15 = z13;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-176863713, i12, -1, "net.one97.paytm.passbook.uthlisting.ui.widget.TxnMonthHeader (TxnMonthHeader.kt:78)");
                    }
                    sFMiYaMK94T.rJCQt16(497308481);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    androidx.compose.foundation.interaction.VVpVRy vVpVRy9 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    Mg.H8UuVVi spendSummaryState9 = data.getSpendSummaryState();
                    sFMiYaMK94T.rJCQt16(497310677);
                    zMTWLV = sFMiYaMK94T.mTWLV(spendSummaryState9);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV) {
                        objSgXstV2 = data.getSpendSummaryState();
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    } else {
                        objSgXstV2 = data.getSpendSummaryState();
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    h8UuVVi = (Mg.H8UuVVi) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                    z16 = h8UuVVi instanceof Mg.H8UuVVi.RFQ3AA8;
                    if (z16) {
                        sFMiYaMK94T.rJCQt16(497318157);
                        sFMiYaMK94T.uYRSwDm();
                        txnDate = VX4rr.eszJ2B0a.aXYSYCVY(context, data.getTxnDate(), ((Mg.H8UuVVi.RFQ3AA8) h8UuVVi).eLbhX59K().eszJ2B0a());
                    } else if (h8UuVVi instanceof Mg.H8UuVVi.AAnYcst) {
                        sFMiYaMK94T.rJCQt16(497325197);
                        txnDate = yse280u.JQAVH.aXYSYCVY(Gyx10a.a11y_loading_monthly_spend, sFMiYaMK94T, 0);
                        sFMiYaMK94T.uYRSwDm();
                    } else if (h8UuVVi instanceof Mg.H8UuVVi.MY3jR) {
                        sFMiYaMK94T.rJCQt16(497328352);
                        mY3jR2 = (Mg.H8UuVVi.MY3jR) h8UuVVi;
                        if (mY3jR2.zDWsfFRp()) {
                            sFMiYaMK94T.rJCQt16(-1762657441);
                            txnDate = yse280u.JQAVH.aXYSYCVY(Gyx10a.pb_monthly_spend_refresh, sFMiYaMK94T, 0);
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            sFMiYaMK94T.rJCQt16(-1762577833);
                            numELbhX59K = mY3jR2.eLbhX59K();
                            if (numELbhX59K != null) {
                                iIntValue = numELbhX59K.intValue();
                            } else {
                                iIntValue = Gyx10a.pb_monthly_spend_default_error_msg;
                            }
                            txnDate = yse280u.JQAVH.aXYSYCVY(iIntValue, sFMiYaMK94T, 0);
                            sFMiYaMK94T.uYRSwDm();
                        }
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        if (h8UuVVi != null) {
                            sFMiYaMK94T.rJCQt16(497315585);
                            sFMiYaMK94T.uYRSwDm();
                            throw new NoWhenBranchMatchedException();
                        }
                        sFMiYaMK94T.rJCQt16(497336225);
                        sFMiYaMK94T.uYRSwDm();
                        txnDate = data.getTxnDate();
                    }
                    sFMiYaMK94T.rJCQt16(497337750);
                    if (z16) {
                        strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(Gyx10a.a11y_view_monthly_spend_categories, sFMiYaMK94T, 0);
                    } else {
                        strAXYSYCVY = null;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    if (z14) {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    } else {
                        h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                    }
                    if (z14) {
                        h2DWlEszJ2B0a2 = LuF0Mbnr.eszJ2B0a();
                    } else {
                        h2DWlEszJ2B0a2 = LuF0Mbnr.eszJ2B0a();
                    }
                    sFMiYaMK94T.rJCQt16(497359033);
                    if (z15) {
                        JQAVH jqavhQ1ORKN9 = Db8eU7XV.q1ORKN(JQAVH.eszJ2B0a, CuakH3s9.eLbhX59K(), 0.0f, 2, null);
                        if (z14) {
                            fQLLw0g2 = CuakH3s9.aXYSYCVY();
                            i19 = 0;
                        } else {
                            i19 = 0;
                            fQLLw0g2 = GU39Hcg.qLLw0g(0);
                        }
                        int i217 = Bv3FS.surface1;
                        jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.GU39Hcg.osx7Pl0E(jqavhQ1ORKN9, fQLLw0g2, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i217, sFMiYaMK94T, i19), h2DWlEszJ2B0a), h2DWlEszJ2B0a), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i217, sFMiYaMK94T, i19), null, 2, null);
                    } else {
                        jqavhZDWsfFRp = JQAVH.eszJ2B0a;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    JQAVH.MY3jR mY3jR117 = JQAVH.eszJ2B0a;
                    int i218 = i12;
                    JQAVH jqavhOZ7qYn17 = Wg91SLQ.oZ7qYn(mY3jR117, 0.0f, 1, null);
                    JQAVH jqavhIvfTYNl9 = Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, null).ivfTYNl(jqavhZDWsfFRp);
                    N1vNRFSd n1vNRFSd9 = N1vNRFSd.eszJ2B0a;
                    N1vNRFSd.VVpVRy vVpVRyOZ7qYn9 = n1vNRFSd9.oZ7qYn();
                    RFQ3AA8.MY3jR mY3jR118 = RFQ3AA8.eszJ2B0a;
                    UvR31Td uvR31TdEszJ2B0a17 = VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn9, mY3jR118.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    RkdvoZ rkdvoZZDWsfFRp17 = sFMiYaMK94T.zDWsfFRp();
                    JQAVH jqavhOsx7Pl0E17 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl9);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR119 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR119.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    String str9 = txnDate;
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a17, mY3jR119.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp17, mY3jR119.dUI84());
                    function2AXYSYCVY = mY3jR119.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E17, mY3jR119.osx7Pl0E());
                    O5Z56VT6 o5z56vt14 = O5Z56VT6.eszJ2B0a;
                    JQAVH jqavhOZ7qYn18 = Wg91SLQ.oZ7qYn(mY3jR117, 0.0f, 1, null);
                    if (z14) {
                        i18 = 0;
                        fQLLw0g = GU39Hcg.qLLw0g(0);
                    } else {
                        i18 = 0;
                        fQLLw0g = GU39Hcg.qLLw0g(0);
                    }
                    JQAVH jqavhZDWsfFRp10 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Db8eU7XV.zPJpxWz(jqavhOZ7qYn18, fQLLw0g), h2DWlEszJ2B0a2), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Bv3FS.backgroundOffset2Weak, sFMiYaMK94T, i18), null, 2, null);
                    UvR31Td uvR31TdEszJ2B0a18 = VI3TfJlk.eszJ2B0a(n1vNRFSd9.oZ7qYn(), mY3jR118.qLLw0g(), sFMiYaMK94T, i18);
                    iEszJ2B0a2 = Lx1jI.eszJ2B0a(sFMiYaMK94T, i18);
                    RkdvoZ rkdvoZZDWsfFRp18 = sFMiYaMK94T.zDWsfFRp();
                    JQAVH jqavhOsx7Pl0E18 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp10);
                    function0EszJ2B0a2 = mY3jR119.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a18, mY3jR119.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp18, mY3jR119.dUI84());
                    function2AXYSYCVY2 = mY3jR119.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    } else {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E18, mY3jR119.osx7Pl0E());
                    uTIfLNK0(data, str9, strAXYSYCVY, h8UuVVi, vVpVRy9, onClick, jqavhOZ7qYn17, sFMiYaMK94T, (i218 & 14) | 1597440 | ((i218 << 3) & 458752));
                    monthlySpendBar = data.getMonthlySpendBar();
                    if (monthlySpendBar == null) {
                        monthlySpendBar2 = null;
                    } else {
                        monthlySpendBar2 = null;
                    }
                    sFMiYaMK94T.rJCQt16(-2056314864);
                    if (monthlySpendBar2 != null) {
                        rJCQt16(monthlySpendBar2, null, false, sFMiYaMK94T, 384, 2);
                        Unit unit9 = Unit.INSTANCE;
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.dUI84();
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    z17 = z15;
                    jqavh3 = jqavh2;
                    z18 = z14;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: oi.Bv3FS
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return H8UuVVi.jdF33N(data, jqavh3, z18, z17, onClick, i10, i11, (SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 3072;
            z13 = z11;
            if ((i11 & 16) != 0) {
                i12 |= 24576;
            } else if ((i10 & 24576) == 0) {
                if (sFMiYaMK94T.aNB31q(onClick)) {
                    i17 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i17 = 8192;
                }
                i12 |= i17;
            }
            if ((i12 & 9363) == 9362) {
                if (i20 != 0) {
                    jqavh2 = JQAVH.eszJ2B0a;
                }
                if (i13 != 0) {
                    z14 = false;
                } else {
                    z14 = z12;
                }
                if (i15 != 0) {
                    z15 = false;
                } else {
                    z15 = z13;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-176863713, i12, -1, "net.one97.paytm.passbook.uthlisting.ui.widget.TxnMonthHeader (TxnMonthHeader.kt:78)");
                }
                sFMiYaMK94T.rJCQt16(497308481);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                androidx.compose.foundation.interaction.VVpVRy vVpVRy10 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                Mg.H8UuVVi spendSummaryState10 = data.getSpendSummaryState();
                sFMiYaMK94T.rJCQt16(497310677);
                zMTWLV = sFMiYaMK94T.mTWLV(spendSummaryState10);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV2 = data.getSpendSummaryState();
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = data.getSpendSummaryState();
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                h8UuVVi = (Mg.H8UuVVi) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                z16 = h8UuVVi instanceof Mg.H8UuVVi.RFQ3AA8;
                if (z16) {
                    sFMiYaMK94T.rJCQt16(497318157);
                    sFMiYaMK94T.uYRSwDm();
                    txnDate = VX4rr.eszJ2B0a.aXYSYCVY(context, data.getTxnDate(), ((Mg.H8UuVVi.RFQ3AA8) h8UuVVi).eLbhX59K().eszJ2B0a());
                } else if (h8UuVVi instanceof Mg.H8UuVVi.AAnYcst) {
                    sFMiYaMK94T.rJCQt16(497325197);
                    txnDate = yse280u.JQAVH.aXYSYCVY(Gyx10a.a11y_loading_monthly_spend, sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                } else if (h8UuVVi instanceof Mg.H8UuVVi.MY3jR) {
                    sFMiYaMK94T.rJCQt16(497328352);
                    mY3jR2 = (Mg.H8UuVVi.MY3jR) h8UuVVi;
                    if (mY3jR2.zDWsfFRp()) {
                        sFMiYaMK94T.rJCQt16(-1762657441);
                        txnDate = yse280u.JQAVH.aXYSYCVY(Gyx10a.pb_monthly_spend_refresh, sFMiYaMK94T, 0);
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        sFMiYaMK94T.rJCQt16(-1762577833);
                        numELbhX59K = mY3jR2.eLbhX59K();
                        if (numELbhX59K != null) {
                            iIntValue = numELbhX59K.intValue();
                        } else {
                            iIntValue = Gyx10a.pb_monthly_spend_default_error_msg;
                        }
                        txnDate = yse280u.JQAVH.aXYSYCVY(iIntValue, sFMiYaMK94T, 0);
                        sFMiYaMK94T.uYRSwDm();
                    }
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    if (h8UuVVi != null) {
                        sFMiYaMK94T.rJCQt16(497315585);
                        sFMiYaMK94T.uYRSwDm();
                        throw new NoWhenBranchMatchedException();
                    }
                    sFMiYaMK94T.rJCQt16(497336225);
                    sFMiYaMK94T.uYRSwDm();
                    txnDate = data.getTxnDate();
                }
                sFMiYaMK94T.rJCQt16(497337750);
                if (z16) {
                    strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(Gyx10a.a11y_view_monthly_spend_categories, sFMiYaMK94T, 0);
                } else {
                    strAXYSYCVY = null;
                }
                sFMiYaMK94T.uYRSwDm();
                if (z14) {
                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                } else {
                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                }
                if (z14) {
                    h2DWlEszJ2B0a2 = LuF0Mbnr.eszJ2B0a();
                } else {
                    h2DWlEszJ2B0a2 = LuF0Mbnr.eszJ2B0a();
                }
                sFMiYaMK94T.rJCQt16(497359033);
                if (z15) {
                    JQAVH jqavhQ1ORKN10 = Db8eU7XV.q1ORKN(JQAVH.eszJ2B0a, CuakH3s9.eLbhX59K(), 0.0f, 2, null);
                    if (z14) {
                        fQLLw0g2 = CuakH3s9.aXYSYCVY();
                        i19 = 0;
                    } else {
                        i19 = 0;
                        fQLLw0g2 = GU39Hcg.qLLw0g(0);
                    }
                    int i219 = Bv3FS.surface1;
                    jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.GU39Hcg.osx7Pl0E(jqavhQ1ORKN10, fQLLw0g2, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i219, sFMiYaMK94T, i19), h2DWlEszJ2B0a), h2DWlEszJ2B0a), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i219, sFMiYaMK94T, i19), null, 2, null);
                } else {
                    jqavhZDWsfFRp = JQAVH.eszJ2B0a;
                }
                sFMiYaMK94T.uYRSwDm();
                JQAVH.MY3jR mY3jR1110 = JQAVH.eszJ2B0a;
                int i2110 = i12;
                JQAVH jqavhOZ7qYn19 = Wg91SLQ.oZ7qYn(mY3jR1110, 0.0f, 1, null);
                JQAVH jqavhIvfTYNl10 = Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, null).ivfTYNl(jqavhZDWsfFRp);
                N1vNRFSd n1vNRFSd10 = N1vNRFSd.eszJ2B0a;
                N1vNRFSd.VVpVRy vVpVRyOZ7qYn10 = n1vNRFSd10.oZ7qYn();
                RFQ3AA8.MY3jR mY3jR1111 = RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdEszJ2B0a19 = VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn10, mY3jR1111.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp19 = sFMiYaMK94T.zDWsfFRp();
                JQAVH jqavhOsx7Pl0E19 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl10);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1112 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR1112.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                String str10 = txnDate;
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a19, mY3jR1112.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp19, mY3jR1112.dUI84());
                function2AXYSYCVY = mY3jR1112.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E19, mY3jR1112.osx7Pl0E());
                O5Z56VT6 o5z56vt15 = O5Z56VT6.eszJ2B0a;
                JQAVH jqavhOZ7qYn110 = Wg91SLQ.oZ7qYn(mY3jR1110, 0.0f, 1, null);
                if (z14) {
                    i18 = 0;
                    fQLLw0g = GU39Hcg.qLLw0g(0);
                } else {
                    i18 = 0;
                    fQLLw0g = GU39Hcg.qLLw0g(0);
                }
                JQAVH jqavhZDWsfFRp11 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Db8eU7XV.zPJpxWz(jqavhOZ7qYn110, fQLLw0g), h2DWlEszJ2B0a2), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Bv3FS.backgroundOffset2Weak, sFMiYaMK94T, i18), null, 2, null);
                UvR31Td uvR31TdEszJ2B0a110 = VI3TfJlk.eszJ2B0a(n1vNRFSd10.oZ7qYn(), mY3jR1111.qLLw0g(), sFMiYaMK94T, i18);
                iEszJ2B0a2 = Lx1jI.eszJ2B0a(sFMiYaMK94T, i18);
                RkdvoZ rkdvoZZDWsfFRp110 = sFMiYaMK94T.zDWsfFRp();
                JQAVH jqavhOsx7Pl0E110 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp11);
                function0EszJ2B0a2 = mY3jR1112.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a110, mY3jR1112.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp110, mY3jR1112.dUI84());
                function2AXYSYCVY2 = mY3jR1112.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E110, mY3jR1112.osx7Pl0E());
                uTIfLNK0(data, str10, strAXYSYCVY, h8UuVVi, vVpVRy10, onClick, jqavhOZ7qYn19, sFMiYaMK94T, (i2110 & 14) | 1597440 | ((i2110 << 3) & 458752));
                monthlySpendBar = data.getMonthlySpendBar();
                if (monthlySpendBar == null) {
                    monthlySpendBar2 = null;
                } else {
                    monthlySpendBar2 = null;
                }
                sFMiYaMK94T.rJCQt16(-2056314864);
                if (monthlySpendBar2 != null) {
                    rJCQt16(monthlySpendBar2, null, false, sFMiYaMK94T, 384, 2);
                    Unit unit10 = Unit.INSTANCE;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                z17 = z15;
                jqavh3 = jqavh2;
                z18 = z14;
            } else {
                if (i20 != 0) {
                    jqavh2 = JQAVH.eszJ2B0a;
                }
                if (i13 != 0) {
                    z14 = false;
                } else {
                    z14 = z12;
                }
                if (i15 != 0) {
                    z15 = false;
                } else {
                    z15 = z13;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-176863713, i12, -1, "net.one97.paytm.passbook.uthlisting.ui.widget.TxnMonthHeader (TxnMonthHeader.kt:78)");
                }
                sFMiYaMK94T.rJCQt16(497308481);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                androidx.compose.foundation.interaction.VVpVRy vVpVRy11 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                Mg.H8UuVVi spendSummaryState11 = data.getSpendSummaryState();
                sFMiYaMK94T.rJCQt16(497310677);
                zMTWLV = sFMiYaMK94T.mTWLV(spendSummaryState11);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV2 = data.getSpendSummaryState();
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = data.getSpendSummaryState();
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                h8UuVVi = (Mg.H8UuVVi) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                z16 = h8UuVVi instanceof Mg.H8UuVVi.RFQ3AA8;
                if (z16) {
                    sFMiYaMK94T.rJCQt16(497318157);
                    sFMiYaMK94T.uYRSwDm();
                    txnDate = VX4rr.eszJ2B0a.aXYSYCVY(context, data.getTxnDate(), ((Mg.H8UuVVi.RFQ3AA8) h8UuVVi).eLbhX59K().eszJ2B0a());
                } else if (h8UuVVi instanceof Mg.H8UuVVi.AAnYcst) {
                    sFMiYaMK94T.rJCQt16(497325197);
                    txnDate = yse280u.JQAVH.aXYSYCVY(Gyx10a.a11y_loading_monthly_spend, sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                } else if (h8UuVVi instanceof Mg.H8UuVVi.MY3jR) {
                    sFMiYaMK94T.rJCQt16(497328352);
                    mY3jR2 = (Mg.H8UuVVi.MY3jR) h8UuVVi;
                    if (mY3jR2.zDWsfFRp()) {
                        sFMiYaMK94T.rJCQt16(-1762657441);
                        txnDate = yse280u.JQAVH.aXYSYCVY(Gyx10a.pb_monthly_spend_refresh, sFMiYaMK94T, 0);
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        sFMiYaMK94T.rJCQt16(-1762577833);
                        numELbhX59K = mY3jR2.eLbhX59K();
                        if (numELbhX59K != null) {
                            iIntValue = numELbhX59K.intValue();
                        } else {
                            iIntValue = Gyx10a.pb_monthly_spend_default_error_msg;
                        }
                        txnDate = yse280u.JQAVH.aXYSYCVY(iIntValue, sFMiYaMK94T, 0);
                        sFMiYaMK94T.uYRSwDm();
                    }
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    if (h8UuVVi != null) {
                        sFMiYaMK94T.rJCQt16(497315585);
                        sFMiYaMK94T.uYRSwDm();
                        throw new NoWhenBranchMatchedException();
                    }
                    sFMiYaMK94T.rJCQt16(497336225);
                    sFMiYaMK94T.uYRSwDm();
                    txnDate = data.getTxnDate();
                }
                sFMiYaMK94T.rJCQt16(497337750);
                if (z16) {
                    strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(Gyx10a.a11y_view_monthly_spend_categories, sFMiYaMK94T, 0);
                } else {
                    strAXYSYCVY = null;
                }
                sFMiYaMK94T.uYRSwDm();
                if (z14) {
                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                } else {
                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                }
                if (z14) {
                    h2DWlEszJ2B0a2 = LuF0Mbnr.eszJ2B0a();
                } else {
                    h2DWlEszJ2B0a2 = LuF0Mbnr.eszJ2B0a();
                }
                sFMiYaMK94T.rJCQt16(497359033);
                if (z15) {
                    JQAVH jqavhQ1ORKN11 = Db8eU7XV.q1ORKN(JQAVH.eszJ2B0a, CuakH3s9.eLbhX59K(), 0.0f, 2, null);
                    if (z14) {
                        fQLLw0g2 = CuakH3s9.aXYSYCVY();
                        i19 = 0;
                    } else {
                        i19 = 0;
                        fQLLw0g2 = GU39Hcg.qLLw0g(0);
                    }
                    int i2111 = Bv3FS.surface1;
                    jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.GU39Hcg.osx7Pl0E(jqavhQ1ORKN11, fQLLw0g2, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i2111, sFMiYaMK94T, i19), h2DWlEszJ2B0a), h2DWlEszJ2B0a), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i2111, sFMiYaMK94T, i19), null, 2, null);
                } else {
                    jqavhZDWsfFRp = JQAVH.eszJ2B0a;
                }
                sFMiYaMK94T.uYRSwDm();
                JQAVH.MY3jR mY3jR1113 = JQAVH.eszJ2B0a;
                int i2112 = i12;
                JQAVH jqavhOZ7qYn111 = Wg91SLQ.oZ7qYn(mY3jR1113, 0.0f, 1, null);
                JQAVH jqavhIvfTYNl11 = Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, null).ivfTYNl(jqavhZDWsfFRp);
                N1vNRFSd n1vNRFSd11 = N1vNRFSd.eszJ2B0a;
                N1vNRFSd.VVpVRy vVpVRyOZ7qYn11 = n1vNRFSd11.oZ7qYn();
                RFQ3AA8.MY3jR mY3jR1114 = RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdEszJ2B0a111 = VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn11, mY3jR1114.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp111 = sFMiYaMK94T.zDWsfFRp();
                JQAVH jqavhOsx7Pl0E111 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl11);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1115 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR1115.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                String str11 = txnDate;
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a111, mY3jR1115.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp111, mY3jR1115.dUI84());
                function2AXYSYCVY = mY3jR1115.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E111, mY3jR1115.osx7Pl0E());
                O5Z56VT6 o5z56vt16 = O5Z56VT6.eszJ2B0a;
                JQAVH jqavhOZ7qYn112 = Wg91SLQ.oZ7qYn(mY3jR1113, 0.0f, 1, null);
                if (z14) {
                    i18 = 0;
                    fQLLw0g = GU39Hcg.qLLw0g(0);
                } else {
                    i18 = 0;
                    fQLLw0g = GU39Hcg.qLLw0g(0);
                }
                JQAVH jqavhZDWsfFRp12 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Db8eU7XV.zPJpxWz(jqavhOZ7qYn112, fQLLw0g), h2DWlEszJ2B0a2), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Bv3FS.backgroundOffset2Weak, sFMiYaMK94T, i18), null, 2, null);
                UvR31Td uvR31TdEszJ2B0a112 = VI3TfJlk.eszJ2B0a(n1vNRFSd11.oZ7qYn(), mY3jR1114.qLLw0g(), sFMiYaMK94T, i18);
                iEszJ2B0a2 = Lx1jI.eszJ2B0a(sFMiYaMK94T, i18);
                RkdvoZ rkdvoZZDWsfFRp112 = sFMiYaMK94T.zDWsfFRp();
                JQAVH jqavhOsx7Pl0E112 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp12);
                function0EszJ2B0a2 = mY3jR1115.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a112, mY3jR1115.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp112, mY3jR1115.dUI84());
                function2AXYSYCVY2 = mY3jR1115.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E112, mY3jR1115.osx7Pl0E());
                uTIfLNK0(data, str11, strAXYSYCVY, h8UuVVi, vVpVRy11, onClick, jqavhOZ7qYn111, sFMiYaMK94T, (i2112 & 14) | 1597440 | ((i2112 << 3) & 458752));
                monthlySpendBar = data.getMonthlySpendBar();
                if (monthlySpendBar == null) {
                    monthlySpendBar2 = null;
                } else {
                    monthlySpendBar2 = null;
                }
                sFMiYaMK94T.rJCQt16(-2056314864);
                if (monthlySpendBar2 != null) {
                    rJCQt16(monthlySpendBar2, null, false, sFMiYaMK94T, 384, 2);
                    Unit unit11 = Unit.INSTANCE;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                z17 = z15;
                jqavh3 = jqavh2;
                z18 = z14;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: oi.Bv3FS
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return H8UuVVi.jdF33N(data, jqavh3, z18, z17, onClick, i10, i11, (SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 384;
        z12 = z10;
        i15 = i11 & 8;
        if (i15 != 0) {
            if ((i10 & 3072) == 0) {
                z13 = z11;
                if (sFMiYaMK94T.rtsRj(z13)) {
                    i16 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i16 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i16;
            }
            if ((i11 & 16) != 0) {
                i12 |= 24576;
            } else if ((i10 & 24576) == 0) {
                if (sFMiYaMK94T.aNB31q(onClick)) {
                    i17 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i17 = 8192;
                }
                i12 |= i17;
            }
            if ((i12 & 9363) == 9362) {
                if (i20 != 0) {
                    jqavh2 = JQAVH.eszJ2B0a;
                }
                if (i13 != 0) {
                    z14 = false;
                } else {
                    z14 = z12;
                }
                if (i15 != 0) {
                    z15 = false;
                } else {
                    z15 = z13;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-176863713, i12, -1, "net.one97.paytm.passbook.uthlisting.ui.widget.TxnMonthHeader (TxnMonthHeader.kt:78)");
                }
                sFMiYaMK94T.rJCQt16(497308481);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                androidx.compose.foundation.interaction.VVpVRy vVpVRy12 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                Mg.H8UuVVi spendSummaryState12 = data.getSpendSummaryState();
                sFMiYaMK94T.rJCQt16(497310677);
                zMTWLV = sFMiYaMK94T.mTWLV(spendSummaryState12);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV2 = data.getSpendSummaryState();
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = data.getSpendSummaryState();
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                h8UuVVi = (Mg.H8UuVVi) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                z16 = h8UuVVi instanceof Mg.H8UuVVi.RFQ3AA8;
                if (z16) {
                    sFMiYaMK94T.rJCQt16(497318157);
                    sFMiYaMK94T.uYRSwDm();
                    txnDate = VX4rr.eszJ2B0a.aXYSYCVY(context, data.getTxnDate(), ((Mg.H8UuVVi.RFQ3AA8) h8UuVVi).eLbhX59K().eszJ2B0a());
                } else if (h8UuVVi instanceof Mg.H8UuVVi.AAnYcst) {
                    sFMiYaMK94T.rJCQt16(497325197);
                    txnDate = yse280u.JQAVH.aXYSYCVY(Gyx10a.a11y_loading_monthly_spend, sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                } else if (h8UuVVi instanceof Mg.H8UuVVi.MY3jR) {
                    sFMiYaMK94T.rJCQt16(497328352);
                    mY3jR2 = (Mg.H8UuVVi.MY3jR) h8UuVVi;
                    if (mY3jR2.zDWsfFRp()) {
                        sFMiYaMK94T.rJCQt16(-1762657441);
                        txnDate = yse280u.JQAVH.aXYSYCVY(Gyx10a.pb_monthly_spend_refresh, sFMiYaMK94T, 0);
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        sFMiYaMK94T.rJCQt16(-1762577833);
                        numELbhX59K = mY3jR2.eLbhX59K();
                        if (numELbhX59K != null) {
                            iIntValue = numELbhX59K.intValue();
                        } else {
                            iIntValue = Gyx10a.pb_monthly_spend_default_error_msg;
                        }
                        txnDate = yse280u.JQAVH.aXYSYCVY(iIntValue, sFMiYaMK94T, 0);
                        sFMiYaMK94T.uYRSwDm();
                    }
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    if (h8UuVVi != null) {
                        sFMiYaMK94T.rJCQt16(497315585);
                        sFMiYaMK94T.uYRSwDm();
                        throw new NoWhenBranchMatchedException();
                    }
                    sFMiYaMK94T.rJCQt16(497336225);
                    sFMiYaMK94T.uYRSwDm();
                    txnDate = data.getTxnDate();
                }
                sFMiYaMK94T.rJCQt16(497337750);
                if (z16) {
                    strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(Gyx10a.a11y_view_monthly_spend_categories, sFMiYaMK94T, 0);
                } else {
                    strAXYSYCVY = null;
                }
                sFMiYaMK94T.uYRSwDm();
                if (z14) {
                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                } else {
                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                }
                if (z14) {
                    h2DWlEszJ2B0a2 = LuF0Mbnr.eszJ2B0a();
                } else {
                    h2DWlEszJ2B0a2 = LuF0Mbnr.eszJ2B0a();
                }
                sFMiYaMK94T.rJCQt16(497359033);
                if (z15) {
                    JQAVH jqavhQ1ORKN12 = Db8eU7XV.q1ORKN(JQAVH.eszJ2B0a, CuakH3s9.eLbhX59K(), 0.0f, 2, null);
                    if (z14) {
                        fQLLw0g2 = CuakH3s9.aXYSYCVY();
                        i19 = 0;
                    } else {
                        i19 = 0;
                        fQLLw0g2 = GU39Hcg.qLLw0g(0);
                    }
                    int i2113 = Bv3FS.surface1;
                    jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.GU39Hcg.osx7Pl0E(jqavhQ1ORKN12, fQLLw0g2, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i2113, sFMiYaMK94T, i19), h2DWlEszJ2B0a), h2DWlEszJ2B0a), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i2113, sFMiYaMK94T, i19), null, 2, null);
                } else {
                    jqavhZDWsfFRp = JQAVH.eszJ2B0a;
                }
                sFMiYaMK94T.uYRSwDm();
                JQAVH.MY3jR mY3jR1116 = JQAVH.eszJ2B0a;
                int i2114 = i12;
                JQAVH jqavhOZ7qYn113 = Wg91SLQ.oZ7qYn(mY3jR1116, 0.0f, 1, null);
                JQAVH jqavhIvfTYNl12 = Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, null).ivfTYNl(jqavhZDWsfFRp);
                N1vNRFSd n1vNRFSd12 = N1vNRFSd.eszJ2B0a;
                N1vNRFSd.VVpVRy vVpVRyOZ7qYn12 = n1vNRFSd12.oZ7qYn();
                RFQ3AA8.MY3jR mY3jR1117 = RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdEszJ2B0a113 = VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn12, mY3jR1117.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp113 = sFMiYaMK94T.zDWsfFRp();
                JQAVH jqavhOsx7Pl0E113 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl12);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1118 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR1118.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                String str12 = txnDate;
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a113, mY3jR1118.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp113, mY3jR1118.dUI84());
                function2AXYSYCVY = mY3jR1118.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E113, mY3jR1118.osx7Pl0E());
                O5Z56VT6 o5z56vt17 = O5Z56VT6.eszJ2B0a;
                JQAVH jqavhOZ7qYn114 = Wg91SLQ.oZ7qYn(mY3jR1116, 0.0f, 1, null);
                if (z14) {
                    i18 = 0;
                    fQLLw0g = GU39Hcg.qLLw0g(0);
                } else {
                    i18 = 0;
                    fQLLw0g = GU39Hcg.qLLw0g(0);
                }
                JQAVH jqavhZDWsfFRp13 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Db8eU7XV.zPJpxWz(jqavhOZ7qYn114, fQLLw0g), h2DWlEszJ2B0a2), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Bv3FS.backgroundOffset2Weak, sFMiYaMK94T, i18), null, 2, null);
                UvR31Td uvR31TdEszJ2B0a114 = VI3TfJlk.eszJ2B0a(n1vNRFSd12.oZ7qYn(), mY3jR1117.qLLw0g(), sFMiYaMK94T, i18);
                iEszJ2B0a2 = Lx1jI.eszJ2B0a(sFMiYaMK94T, i18);
                RkdvoZ rkdvoZZDWsfFRp114 = sFMiYaMK94T.zDWsfFRp();
                JQAVH jqavhOsx7Pl0E114 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp13);
                function0EszJ2B0a2 = mY3jR1118.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a114, mY3jR1118.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp114, mY3jR1118.dUI84());
                function2AXYSYCVY2 = mY3jR1118.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E114, mY3jR1118.osx7Pl0E());
                uTIfLNK0(data, str12, strAXYSYCVY, h8UuVVi, vVpVRy12, onClick, jqavhOZ7qYn113, sFMiYaMK94T, (i2114 & 14) | 1597440 | ((i2114 << 3) & 458752));
                monthlySpendBar = data.getMonthlySpendBar();
                if (monthlySpendBar == null) {
                    monthlySpendBar2 = null;
                } else {
                    monthlySpendBar2 = null;
                }
                sFMiYaMK94T.rJCQt16(-2056314864);
                if (monthlySpendBar2 != null) {
                    rJCQt16(monthlySpendBar2, null, false, sFMiYaMK94T, 384, 2);
                    Unit unit12 = Unit.INSTANCE;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                z17 = z15;
                jqavh3 = jqavh2;
                z18 = z14;
            } else {
                if (i20 != 0) {
                    jqavh2 = JQAVH.eszJ2B0a;
                }
                if (i13 != 0) {
                    z14 = false;
                } else {
                    z14 = z12;
                }
                if (i15 != 0) {
                    z15 = false;
                } else {
                    z15 = z13;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-176863713, i12, -1, "net.one97.paytm.passbook.uthlisting.ui.widget.TxnMonthHeader (TxnMonthHeader.kt:78)");
                }
                sFMiYaMK94T.rJCQt16(497308481);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                androidx.compose.foundation.interaction.VVpVRy vVpVRy13 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                Mg.H8UuVVi spendSummaryState13 = data.getSpendSummaryState();
                sFMiYaMK94T.rJCQt16(497310677);
                zMTWLV = sFMiYaMK94T.mTWLV(spendSummaryState13);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    objSgXstV2 = data.getSpendSummaryState();
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = data.getSpendSummaryState();
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                h8UuVVi = (Mg.H8UuVVi) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                z16 = h8UuVVi instanceof Mg.H8UuVVi.RFQ3AA8;
                if (z16) {
                    sFMiYaMK94T.rJCQt16(497318157);
                    sFMiYaMK94T.uYRSwDm();
                    txnDate = VX4rr.eszJ2B0a.aXYSYCVY(context, data.getTxnDate(), ((Mg.H8UuVVi.RFQ3AA8) h8UuVVi).eLbhX59K().eszJ2B0a());
                } else if (h8UuVVi instanceof Mg.H8UuVVi.AAnYcst) {
                    sFMiYaMK94T.rJCQt16(497325197);
                    txnDate = yse280u.JQAVH.aXYSYCVY(Gyx10a.a11y_loading_monthly_spend, sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                } else if (h8UuVVi instanceof Mg.H8UuVVi.MY3jR) {
                    sFMiYaMK94T.rJCQt16(497328352);
                    mY3jR2 = (Mg.H8UuVVi.MY3jR) h8UuVVi;
                    if (mY3jR2.zDWsfFRp()) {
                        sFMiYaMK94T.rJCQt16(-1762657441);
                        txnDate = yse280u.JQAVH.aXYSYCVY(Gyx10a.pb_monthly_spend_refresh, sFMiYaMK94T, 0);
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        sFMiYaMK94T.rJCQt16(-1762577833);
                        numELbhX59K = mY3jR2.eLbhX59K();
                        if (numELbhX59K != null) {
                            iIntValue = numELbhX59K.intValue();
                        } else {
                            iIntValue = Gyx10a.pb_monthly_spend_default_error_msg;
                        }
                        txnDate = yse280u.JQAVH.aXYSYCVY(iIntValue, sFMiYaMK94T, 0);
                        sFMiYaMK94T.uYRSwDm();
                    }
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    if (h8UuVVi != null) {
                        sFMiYaMK94T.rJCQt16(497315585);
                        sFMiYaMK94T.uYRSwDm();
                        throw new NoWhenBranchMatchedException();
                    }
                    sFMiYaMK94T.rJCQt16(497336225);
                    sFMiYaMK94T.uYRSwDm();
                    txnDate = data.getTxnDate();
                }
                sFMiYaMK94T.rJCQt16(497337750);
                if (z16) {
                    strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(Gyx10a.a11y_view_monthly_spend_categories, sFMiYaMK94T, 0);
                } else {
                    strAXYSYCVY = null;
                }
                sFMiYaMK94T.uYRSwDm();
                if (z14) {
                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                } else {
                    h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
                }
                if (z14) {
                    h2DWlEszJ2B0a2 = LuF0Mbnr.eszJ2B0a();
                } else {
                    h2DWlEszJ2B0a2 = LuF0Mbnr.eszJ2B0a();
                }
                sFMiYaMK94T.rJCQt16(497359033);
                if (z15) {
                    JQAVH jqavhQ1ORKN13 = Db8eU7XV.q1ORKN(JQAVH.eszJ2B0a, CuakH3s9.eLbhX59K(), 0.0f, 2, null);
                    if (z14) {
                        fQLLw0g2 = CuakH3s9.aXYSYCVY();
                        i19 = 0;
                    } else {
                        i19 = 0;
                        fQLLw0g2 = GU39Hcg.qLLw0g(0);
                    }
                    int i2115 = Bv3FS.surface1;
                    jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.GU39Hcg.osx7Pl0E(jqavhQ1ORKN13, fQLLw0g2, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i2115, sFMiYaMK94T, i19), h2DWlEszJ2B0a), h2DWlEszJ2B0a), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i2115, sFMiYaMK94T, i19), null, 2, null);
                } else {
                    jqavhZDWsfFRp = JQAVH.eszJ2B0a;
                }
                sFMiYaMK94T.uYRSwDm();
                JQAVH.MY3jR mY3jR1119 = JQAVH.eszJ2B0a;
                int i2116 = i12;
                JQAVH jqavhOZ7qYn115 = Wg91SLQ.oZ7qYn(mY3jR1119, 0.0f, 1, null);
                JQAVH jqavhIvfTYNl13 = Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, null).ivfTYNl(jqavhZDWsfFRp);
                N1vNRFSd n1vNRFSd13 = N1vNRFSd.eszJ2B0a;
                N1vNRFSd.VVpVRy vVpVRyOZ7qYn13 = n1vNRFSd13.oZ7qYn();
                RFQ3AA8.MY3jR mY3jR11110 = RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdEszJ2B0a115 = VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn13, mY3jR11110.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                RkdvoZ rkdvoZZDWsfFRp115 = sFMiYaMK94T.zDWsfFRp();
                JQAVH jqavhOsx7Pl0E115 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl13);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR11111 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR11111.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                String str13 = txnDate;
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a115, mY3jR11111.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp115, mY3jR11111.dUI84());
                function2AXYSYCVY = mY3jR11111.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E115, mY3jR11111.osx7Pl0E());
                O5Z56VT6 o5z56vt18 = O5Z56VT6.eszJ2B0a;
                JQAVH jqavhOZ7qYn116 = Wg91SLQ.oZ7qYn(mY3jR1119, 0.0f, 1, null);
                if (z14) {
                    i18 = 0;
                    fQLLw0g = GU39Hcg.qLLw0g(0);
                } else {
                    i18 = 0;
                    fQLLw0g = GU39Hcg.qLLw0g(0);
                }
                JQAVH jqavhZDWsfFRp14 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Db8eU7XV.zPJpxWz(jqavhOZ7qYn116, fQLLw0g), h2DWlEszJ2B0a2), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Bv3FS.backgroundOffset2Weak, sFMiYaMK94T, i18), null, 2, null);
                UvR31Td uvR31TdEszJ2B0a116 = VI3TfJlk.eszJ2B0a(n1vNRFSd13.oZ7qYn(), mY3jR11110.qLLw0g(), sFMiYaMK94T, i18);
                iEszJ2B0a2 = Lx1jI.eszJ2B0a(sFMiYaMK94T, i18);
                RkdvoZ rkdvoZZDWsfFRp116 = sFMiYaMK94T.zDWsfFRp();
                JQAVH jqavhOsx7Pl0E116 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp14);
                function0EszJ2B0a2 = mY3jR11111.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a116, mY3jR11111.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp116, mY3jR11111.dUI84());
                function2AXYSYCVY2 = mY3jR11111.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E116, mY3jR11111.osx7Pl0E());
                uTIfLNK0(data, str13, strAXYSYCVY, h8UuVVi, vVpVRy13, onClick, jqavhOZ7qYn115, sFMiYaMK94T, (i2116 & 14) | 1597440 | ((i2116 << 3) & 458752));
                monthlySpendBar = data.getMonthlySpendBar();
                if (monthlySpendBar == null) {
                    monthlySpendBar2 = null;
                } else {
                    monthlySpendBar2 = null;
                }
                sFMiYaMK94T.rJCQt16(-2056314864);
                if (monthlySpendBar2 != null) {
                    rJCQt16(monthlySpendBar2, null, false, sFMiYaMK94T, 384, 2);
                    Unit unit13 = Unit.INSTANCE;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                z17 = z15;
                jqavh3 = jqavh2;
                z18 = z14;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: oi.Bv3FS
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return H8UuVVi.jdF33N(data, jqavh3, z18, z17, onClick, i10, i11, (SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 3072;
        z13 = z11;
        if ((i11 & 16) != 0) {
            i12 |= 24576;
        } else if ((i10 & 24576) == 0) {
            if (sFMiYaMK94T.aNB31q(onClick)) {
                i17 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
            } else {
                i17 = 8192;
            }
            i12 |= i17;
        }
        if ((i12 & 9363) == 9362) {
            if (i20 != 0) {
                jqavh2 = JQAVH.eszJ2B0a;
            }
            if (i13 != 0) {
                z14 = false;
            } else {
                z14 = z12;
            }
            if (i15 != 0) {
                z15 = false;
            } else {
                z15 = z13;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-176863713, i12, -1, "net.one97.paytm.passbook.uthlisting.ui.widget.TxnMonthHeader (TxnMonthHeader.kt:78)");
            }
            sFMiYaMK94T.rJCQt16(497308481);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.foundation.interaction.VVpVRy vVpVRy14 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            Mg.H8UuVVi spendSummaryState14 = data.getSpendSummaryState();
            sFMiYaMK94T.rJCQt16(497310677);
            zMTWLV = sFMiYaMK94T.mTWLV(spendSummaryState14);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                objSgXstV2 = data.getSpendSummaryState();
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = data.getSpendSummaryState();
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            h8UuVVi = (Mg.H8UuVVi) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            z16 = h8UuVVi instanceof Mg.H8UuVVi.RFQ3AA8;
            if (z16) {
                sFMiYaMK94T.rJCQt16(497318157);
                sFMiYaMK94T.uYRSwDm();
                txnDate = VX4rr.eszJ2B0a.aXYSYCVY(context, data.getTxnDate(), ((Mg.H8UuVVi.RFQ3AA8) h8UuVVi).eLbhX59K().eszJ2B0a());
            } else if (h8UuVVi instanceof Mg.H8UuVVi.AAnYcst) {
                sFMiYaMK94T.rJCQt16(497325197);
                txnDate = yse280u.JQAVH.aXYSYCVY(Gyx10a.a11y_loading_monthly_spend, sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
            } else if (h8UuVVi instanceof Mg.H8UuVVi.MY3jR) {
                sFMiYaMK94T.rJCQt16(497328352);
                mY3jR2 = (Mg.H8UuVVi.MY3jR) h8UuVVi;
                if (mY3jR2.zDWsfFRp()) {
                    sFMiYaMK94T.rJCQt16(-1762657441);
                    txnDate = yse280u.JQAVH.aXYSYCVY(Gyx10a.pb_monthly_spend_refresh, sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(-1762577833);
                    numELbhX59K = mY3jR2.eLbhX59K();
                    if (numELbhX59K != null) {
                        iIntValue = numELbhX59K.intValue();
                    } else {
                        iIntValue = Gyx10a.pb_monthly_spend_default_error_msg;
                    }
                    txnDate = yse280u.JQAVH.aXYSYCVY(iIntValue, sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                }
                sFMiYaMK94T.uYRSwDm();
            } else {
                if (h8UuVVi != null) {
                    sFMiYaMK94T.rJCQt16(497315585);
                    sFMiYaMK94T.uYRSwDm();
                    throw new NoWhenBranchMatchedException();
                }
                sFMiYaMK94T.rJCQt16(497336225);
                sFMiYaMK94T.uYRSwDm();
                txnDate = data.getTxnDate();
            }
            sFMiYaMK94T.rJCQt16(497337750);
            if (z16) {
                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(Gyx10a.a11y_view_monthly_spend_categories, sFMiYaMK94T, 0);
            } else {
                strAXYSYCVY = null;
            }
            sFMiYaMK94T.uYRSwDm();
            if (z14) {
                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
            } else {
                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
            }
            if (z14) {
                h2DWlEszJ2B0a2 = LuF0Mbnr.eszJ2B0a();
            } else {
                h2DWlEszJ2B0a2 = LuF0Mbnr.eszJ2B0a();
            }
            sFMiYaMK94T.rJCQt16(497359033);
            if (z15) {
                JQAVH jqavhQ1ORKN14 = Db8eU7XV.q1ORKN(JQAVH.eszJ2B0a, CuakH3s9.eLbhX59K(), 0.0f, 2, null);
                if (z14) {
                    fQLLw0g2 = CuakH3s9.aXYSYCVY();
                    i19 = 0;
                } else {
                    i19 = 0;
                    fQLLw0g2 = GU39Hcg.qLLw0g(0);
                }
                int i2117 = Bv3FS.surface1;
                jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.GU39Hcg.osx7Pl0E(jqavhQ1ORKN14, fQLLw0g2, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i2117, sFMiYaMK94T, i19), h2DWlEszJ2B0a), h2DWlEszJ2B0a), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i2117, sFMiYaMK94T, i19), null, 2, null);
            } else {
                jqavhZDWsfFRp = JQAVH.eszJ2B0a;
            }
            sFMiYaMK94T.uYRSwDm();
            JQAVH.MY3jR mY3jR11112 = JQAVH.eszJ2B0a;
            int i2118 = i12;
            JQAVH jqavhOZ7qYn117 = Wg91SLQ.oZ7qYn(mY3jR11112, 0.0f, 1, null);
            JQAVH jqavhIvfTYNl14 = Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, null).ivfTYNl(jqavhZDWsfFRp);
            N1vNRFSd n1vNRFSd14 = N1vNRFSd.eszJ2B0a;
            N1vNRFSd.VVpVRy vVpVRyOZ7qYn14 = n1vNRFSd14.oZ7qYn();
            RFQ3AA8.MY3jR mY3jR11113 = RFQ3AA8.eszJ2B0a;
            UvR31Td uvR31TdEszJ2B0a117 = VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn14, mY3jR11113.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp117 = sFMiYaMK94T.zDWsfFRp();
            JQAVH jqavhOsx7Pl0E117 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl14);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR11114 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR11114.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            String str14 = txnDate;
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a117, mY3jR11114.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp117, mY3jR11114.dUI84());
            function2AXYSYCVY = mY3jR11114.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E117, mY3jR11114.osx7Pl0E());
            O5Z56VT6 o5z56vt19 = O5Z56VT6.eszJ2B0a;
            JQAVH jqavhOZ7qYn118 = Wg91SLQ.oZ7qYn(mY3jR11112, 0.0f, 1, null);
            if (z14) {
                i18 = 0;
                fQLLw0g = GU39Hcg.qLLw0g(0);
            } else {
                i18 = 0;
                fQLLw0g = GU39Hcg.qLLw0g(0);
            }
            JQAVH jqavhZDWsfFRp15 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Db8eU7XV.zPJpxWz(jqavhOZ7qYn118, fQLLw0g), h2DWlEszJ2B0a2), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Bv3FS.backgroundOffset2Weak, sFMiYaMK94T, i18), null, 2, null);
            UvR31Td uvR31TdEszJ2B0a118 = VI3TfJlk.eszJ2B0a(n1vNRFSd14.oZ7qYn(), mY3jR11113.qLLw0g(), sFMiYaMK94T, i18);
            iEszJ2B0a2 = Lx1jI.eszJ2B0a(sFMiYaMK94T, i18);
            RkdvoZ rkdvoZZDWsfFRp118 = sFMiYaMK94T.zDWsfFRp();
            JQAVH jqavhOsx7Pl0E118 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp15);
            function0EszJ2B0a2 = mY3jR11114.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a118, mY3jR11114.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp118, mY3jR11114.dUI84());
            function2AXYSYCVY2 = mY3jR11114.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E118, mY3jR11114.osx7Pl0E());
            uTIfLNK0(data, str14, strAXYSYCVY, h8UuVVi, vVpVRy14, onClick, jqavhOZ7qYn117, sFMiYaMK94T, (i2118 & 14) | 1597440 | ((i2118 << 3) & 458752));
            monthlySpendBar = data.getMonthlySpendBar();
            if (monthlySpendBar == null) {
                monthlySpendBar2 = null;
            } else {
                monthlySpendBar2 = null;
            }
            sFMiYaMK94T.rJCQt16(-2056314864);
            if (monthlySpendBar2 != null) {
                rJCQt16(monthlySpendBar2, null, false, sFMiYaMK94T, 384, 2);
                Unit unit14 = Unit.INSTANCE;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            z17 = z15;
            jqavh3 = jqavh2;
            z18 = z14;
        } else {
            if (i20 != 0) {
                jqavh2 = JQAVH.eszJ2B0a;
            }
            if (i13 != 0) {
                z14 = false;
            } else {
                z14 = z12;
            }
            if (i15 != 0) {
                z15 = false;
            } else {
                z15 = z13;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-176863713, i12, -1, "net.one97.paytm.passbook.uthlisting.ui.widget.TxnMonthHeader (TxnMonthHeader.kt:78)");
            }
            sFMiYaMK94T.rJCQt16(497308481);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            androidx.compose.foundation.interaction.VVpVRy vVpVRy15 = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            Mg.H8UuVVi spendSummaryState15 = data.getSpendSummaryState();
            sFMiYaMK94T.rJCQt16(497310677);
            zMTWLV = sFMiYaMK94T.mTWLV(spendSummaryState15);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                objSgXstV2 = data.getSpendSummaryState();
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = data.getSpendSummaryState();
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            h8UuVVi = (Mg.H8UuVVi) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            z16 = h8UuVVi instanceof Mg.H8UuVVi.RFQ3AA8;
            if (z16) {
                sFMiYaMK94T.rJCQt16(497318157);
                sFMiYaMK94T.uYRSwDm();
                txnDate = VX4rr.eszJ2B0a.aXYSYCVY(context, data.getTxnDate(), ((Mg.H8UuVVi.RFQ3AA8) h8UuVVi).eLbhX59K().eszJ2B0a());
            } else if (h8UuVVi instanceof Mg.H8UuVVi.AAnYcst) {
                sFMiYaMK94T.rJCQt16(497325197);
                txnDate = yse280u.JQAVH.aXYSYCVY(Gyx10a.a11y_loading_monthly_spend, sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
            } else if (h8UuVVi instanceof Mg.H8UuVVi.MY3jR) {
                sFMiYaMK94T.rJCQt16(497328352);
                mY3jR2 = (Mg.H8UuVVi.MY3jR) h8UuVVi;
                if (mY3jR2.zDWsfFRp()) {
                    sFMiYaMK94T.rJCQt16(-1762657441);
                    txnDate = yse280u.JQAVH.aXYSYCVY(Gyx10a.pb_monthly_spend_refresh, sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(-1762577833);
                    numELbhX59K = mY3jR2.eLbhX59K();
                    if (numELbhX59K != null) {
                        iIntValue = numELbhX59K.intValue();
                    } else {
                        iIntValue = Gyx10a.pb_monthly_spend_default_error_msg;
                    }
                    txnDate = yse280u.JQAVH.aXYSYCVY(iIntValue, sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                }
                sFMiYaMK94T.uYRSwDm();
            } else {
                if (h8UuVVi != null) {
                    sFMiYaMK94T.rJCQt16(497315585);
                    sFMiYaMK94T.uYRSwDm();
                    throw new NoWhenBranchMatchedException();
                }
                sFMiYaMK94T.rJCQt16(497336225);
                sFMiYaMK94T.uYRSwDm();
                txnDate = data.getTxnDate();
            }
            sFMiYaMK94T.rJCQt16(497337750);
            if (z16) {
                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(Gyx10a.a11y_view_monthly_spend_categories, sFMiYaMK94T, 0);
            } else {
                strAXYSYCVY = null;
            }
            sFMiYaMK94T.uYRSwDm();
            if (z14) {
                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
            } else {
                h2DWlEszJ2B0a = LuF0Mbnr.eszJ2B0a();
            }
            if (z14) {
                h2DWlEszJ2B0a2 = LuF0Mbnr.eszJ2B0a();
            } else {
                h2DWlEszJ2B0a2 = LuF0Mbnr.eszJ2B0a();
            }
            sFMiYaMK94T.rJCQt16(497359033);
            if (z15) {
                JQAVH jqavhQ1ORKN15 = Db8eU7XV.q1ORKN(JQAVH.eszJ2B0a, CuakH3s9.eLbhX59K(), 0.0f, 2, null);
                if (z14) {
                    fQLLw0g2 = CuakH3s9.aXYSYCVY();
                    i19 = 0;
                } else {
                    i19 = 0;
                    fQLLw0g2 = GU39Hcg.qLLw0g(0);
                }
                int i2119 = Bv3FS.surface1;
                jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.GU39Hcg.osx7Pl0E(jqavhQ1ORKN15, fQLLw0g2, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i2119, sFMiYaMK94T, i19), h2DWlEszJ2B0a), h2DWlEszJ2B0a), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i2119, sFMiYaMK94T, i19), null, 2, null);
            } else {
                jqavhZDWsfFRp = JQAVH.eszJ2B0a;
            }
            sFMiYaMK94T.uYRSwDm();
            JQAVH.MY3jR mY3jR11115 = JQAVH.eszJ2B0a;
            int i21110 = i12;
            JQAVH jqavhOZ7qYn119 = Wg91SLQ.oZ7qYn(mY3jR11115, 0.0f, 1, null);
            JQAVH jqavhIvfTYNl15 = Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, null).ivfTYNl(jqavhZDWsfFRp);
            N1vNRFSd n1vNRFSd15 = N1vNRFSd.eszJ2B0a;
            N1vNRFSd.VVpVRy vVpVRyOZ7qYn15 = n1vNRFSd15.oZ7qYn();
            RFQ3AA8.MY3jR mY3jR11116 = RFQ3AA8.eszJ2B0a;
            UvR31Td uvR31TdEszJ2B0a119 = VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn15, mY3jR11116.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            RkdvoZ rkdvoZZDWsfFRp119 = sFMiYaMK94T.zDWsfFRp();
            JQAVH jqavhOsx7Pl0E119 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl15);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR11117 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR11117.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            String str15 = txnDate;
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a119, mY3jR11117.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp119, mY3jR11117.dUI84());
            function2AXYSYCVY = mY3jR11117.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E119, mY3jR11117.osx7Pl0E());
            O5Z56VT6 o5z56vt110 = O5Z56VT6.eszJ2B0a;
            JQAVH jqavhOZ7qYn1110 = Wg91SLQ.oZ7qYn(mY3jR11115, 0.0f, 1, null);
            if (z14) {
                i18 = 0;
                fQLLw0g = GU39Hcg.qLLw0g(0);
            } else {
                i18 = 0;
                fQLLw0g = GU39Hcg.qLLw0g(0);
            }
            JQAVH jqavhZDWsfFRp16 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Db8eU7XV.zPJpxWz(jqavhOZ7qYn1110, fQLLw0g), h2DWlEszJ2B0a2), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(Bv3FS.backgroundOffset2Weak, sFMiYaMK94T, i18), null, 2, null);
            UvR31Td uvR31TdEszJ2B0a1110 = VI3TfJlk.eszJ2B0a(n1vNRFSd15.oZ7qYn(), mY3jR11116.qLLw0g(), sFMiYaMK94T, i18);
            iEszJ2B0a2 = Lx1jI.eszJ2B0a(sFMiYaMK94T, i18);
            RkdvoZ rkdvoZZDWsfFRp1110 = sFMiYaMK94T.zDWsfFRp();
            JQAVH jqavhOsx7Pl0E1110 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp16);
            function0EszJ2B0a2 = mY3jR11117.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a1110, mY3jR11117.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp1110, mY3jR11117.dUI84());
            function2AXYSYCVY2 = mY3jR11117.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E1110, mY3jR11117.osx7Pl0E());
            uTIfLNK0(data, str15, strAXYSYCVY, h8UuVVi, vVpVRy15, onClick, jqavhOZ7qYn119, sFMiYaMK94T, (i21110 & 14) | 1597440 | ((i21110 << 3) & 458752));
            monthlySpendBar = data.getMonthlySpendBar();
            if (monthlySpendBar == null) {
                monthlySpendBar2 = null;
            } else {
                monthlySpendBar2 = null;
            }
            sFMiYaMK94T.rJCQt16(-2056314864);
            if (monthlySpendBar2 != null) {
                rJCQt16(monthlySpendBar2, null, false, sFMiYaMK94T, 384, 2);
                Unit unit15 = Unit.INSTANCE;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            z17 = z15;
            jqavh3 = jqavh2;
            z18 = z14;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: oi.Bv3FS
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return H8UuVVi.jdF33N(data, jqavh3, z18, z17, onClick, i10, i11, (SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit yxejkub(W7Cnq5 w7Cnq5, String str, String str2, Mg.H8UuVVi h8UuVVi, androidx.compose.foundation.interaction.VVpVRy vVpVRy, Function0 function0, JQAVH jqavh, int i10, SFMiYa sFMiYa, int i11) {
        uTIfLNK0(w7Cnq5, str, str2, h8UuVVi, vVpVRy, function0, jqavh, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }
}
