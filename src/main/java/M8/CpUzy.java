package M8;

import com.paytmbank.ppssdk.model.BankPPPSMetaInfo;
import com.paytmbank.ppssdk.model.BankPPSCTA;
import com.paytmbank.ppssdk.model.BankPPSTxnMeta;
import com.paytmbank.ppssdk.model.ppsEnum.BankPPSCTATheme;
import com.paytmbank.ppssdk.util.BankMTPpsUtils;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class CpUzy {
    public static final Unit aXYSYCVY(BankPPPSMetaInfo bankPPPSMetaInfo, FgkUs1 fgkUs1, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        osx7Pl0E(bankPPPSMetaInfo, fgkUs1, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final void dUI84(final BankPPSTxnMeta bankPPSTxnMetadata, final FgkUs1 communicator, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        Intrinsics.checkNotNullParameter(bankPPSTxnMetadata, "bankPPSTxnMetadata");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1269549142);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(bankPPSTxnMetadata) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? sFMiYaMK94T.mTWLV(communicator) : sFMiYaMK94T.aNB31q(communicator) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1269549142, i11, -1, "com.paytmbank.ppssdk.view.widget.MetaInfoView (BankPPSMinimalisticView.kt:33)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
            long jDUI84 = androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.dUI84();
            int i12 = KPH7ZX6.dimen_16dp;
            androidx.compose.ui.JQAVH jqavhQ1ORKN = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhOZ7qYn, jDUI84, r11p5ikb.GU39Hcg.dUI84(yse280u.XbU7b.eszJ2B0a(i12, sFMiYaMK94T, 0), yse280u.XbU7b.eszJ2B0a(i12, sFMiYaMK94T, 0), 0.0f, 0.0f, 12, null)), 0.0f, yse280u.XbU7b.eszJ2B0a(i12, sFMiYaMK94T, 0), 0.0f, 0.0f, 13, null), yse280u.XbU7b.eszJ2B0a(i12, sFMiYaMK94T, 0), 0.0f, 2, null);
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = n1vNRFSd.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, mY3jR2.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR3.eszJ2B0a();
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn2 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR2.rjljd6i(), sFMiYaMK94T, 48);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn2);
            Function0 function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhDUI84 = androidx.compose.foundation.layout.Wg91SLQ.dUI84(mY3jR, 0.8f);
            String header = bankPPSTxnMetadata.getHeader();
            if (header == null) {
                header = "";
            }
            int i13 = i11;
            androidx.compose.material.HTDmd.aXYSYCVY(header, jqavhDUI84, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(yse280u.AAnYcst.eszJ2B0a(PxxW8Q1.bank_pps_color_101010, sFMiYaMK94T, 0), N5qkh45.q1ORKN(KPH7ZX6.dimen_22sp, sFMiYaMK94T), androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.aXYSYCVY(), null, null, androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA.zDWsfFRp(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777176, null), sFMiYaMK94T, 48, 0, 65532);
            sFMiYaMK94T = sFMiYaMK94T;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, mY3jR, 1.0f, false, 2, null), sFMiYaMK94T, 0);
            androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(S9Hj6Bxi.bank_pps_ic_bank_pps_timeline_status_failed, sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH jqavhJAM6dcNA = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, yse280u.XbU7b.eszJ2B0a(KPH7ZX6.dimen_33dp, sFMiYaMK94T, 0));
            sFMiYaMK94T.rJCQt16(1035718764);
            int i14 = i13 & 112;
            boolean z10 = i14 == 32 || ((i13 & 64) != 0 && sFMiYaMK94T.aNB31q(communicator));
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function0() { // from class: M8.OhhnIqrf
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CpUzy.eszJ2B0a(communicator);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K, null, androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhJAM6dcNA, true, null, null, (Function0) objSgXstV, 6, null), mY3jR2.osx7Pl0E(), null, 0.0f, null, sFMiYaMK94T, 3120, 112);
            sFMiYaMK94T.dUI84();
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(KPH7ZX6.bank_pps_dimen_10dp, sFMiYaMK94T, 0)), sFMiYaMK94T, 0);
            ArrayList<BankPPPSMetaInfo> bankPPPSMetaInfo = bankPPSTxnMetadata.getBankPPPSMetaInfo();
            sFMiYaMK94T.rJCQt16(-171586458);
            if (bankPPPSMetaInfo != null) {
                oZ7qYn(bankPPPSMetaInfo, communicator, sFMiYaMK94T, i14);
                Unit unit = Unit.INSTANCE;
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: M8.MCUSO
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CpUzy.eLbhX59K(bankPPSTxnMetadata, communicator, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit eLbhX59K(BankPPSTxnMeta bankPPSTxnMeta, FgkUs1 fgkUs1, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        dUI84(bankPPSTxnMeta, fgkUs1, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit eszJ2B0a(FgkUs1 fgkUs1) {
        ((Jg4Z0Io9) fgkUs1).eszJ2B0a();
        return Unit.INSTANCE;
    }

    public static final Unit ivfTYNl(List list, FgkUs1 fgkUs1, androidx.compose.foundation.lazy.LksRT6 LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyColumn.rjljd6i(list.size(), null, new FtRxP0tp(Q5YIo.f351a, list), androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-632812321, true, new BcXKTU(list, fgkUs1)));
        return Unit.INSTANCE;
    }

    public static final void oZ7qYn(final List bankPPPSMetaInfo, final FgkUs1 communicator, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        Intrinsics.checkNotNullParameter(bankPPPSMetaInfo, "bankPPPSMetaInfo");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-880638647);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(bankPPPSMetaInfo) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? sFMiYaMK94T.mTWLV(communicator) : sFMiYaMK94T.aNB31q(communicator) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-880638647, i11, -1, "com.paytmbank.ppssdk.view.widget.MetaInfoRow (BankPPSMinimalisticView.kt:82)");
            }
            boolean z10 = true;
            androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.foundation.layout.PI2oT3rO.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null));
            androidx.compose.foundation.layout.Q5YIo q5YIoIvfTYNl = androidx.compose.foundation.layout.Db8eU7XV.ivfTYNl(0.0f, 0.0f, 0.0f, yse280u.XbU7b.eszJ2B0a(KPH7ZX6.dimen_17dp, sFMiYaMK94T, 0), 7, null);
            sFMiYaMK94T.rJCQt16(-2047913458);
            boolean zANB31q = sFMiYaMK94T.aNB31q(bankPPPSMetaInfo);
            if ((i11 & 112) != 32 && ((i11 & 64) == 0 || !sFMiYaMK94T.aNB31q(communicator))) {
                z10 = false;
            }
            boolean z11 = zANB31q | z10;
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (z11 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: M8.HUwff
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CpUzy.ivfTYNl(bankPPPSMetaInfo, communicator, (androidx.compose.foundation.lazy.LksRT6) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.foundation.lazy.AAnYcst.eszJ2B0a(jqavhELbhX59K, null, q5YIoIvfTYNl, false, null, null, null, false, (Function1) objSgXstV, sFMiYaMK94T, 0, 250);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: M8.LzHtV
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CpUzy.zDWsfFRp(bankPPPSMetaInfo, communicator, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void osx7Pl0E(final BankPPPSMetaInfo bankPPPSMetaInfo, FgkUs1 fgkUs1, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        final FgkUs1 communicator = fgkUs1;
        Intrinsics.checkNotNullParameter(bankPPPSMetaInfo, "bankPPPSMetaInfo");
        Intrinsics.checkNotNullParameter(communicator, "communicator");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-44333559);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(bankPPPSMetaInfo) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= (i10 & 64) == 0 ? sFMiYaMK94T.mTWLV(communicator) : sFMiYaMK94T.aNB31q(communicator) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-44333559, i11, -1, "com.paytmbank.ppssdk.view.widget.MetaInfoRowUI (BankPPSMinimalisticView.kt:96)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR2.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            String label = bankPPPSMetaInfo.getLabel();
            if (label == null || label.length() == 0) {
                sFMiYaMK94T.rJCQt16(-31584664);
                BankPPSCTA bankPPSCTA = bankPPPSMetaInfo.getBankPPSCTA();
                if (bankPPSCTA != null) {
                    float fEszJ2B0a = yse280u.XbU7b.eszJ2B0a(KPH7ZX6.bank_pps_dimen_10dp, sFMiYaMK94T, 0);
                    sFMiYaMK94T.rJCQt16(-1940677735);
                    if (bankPPSCTA.getTheme() == BankPPSCTATheme.LINK) {
                        fEszJ2B0a = yse280u.XbU7b.eszJ2B0a(KPH7ZX6.dimen_16dp, sFMiYaMK94T, 0);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), 0.0f, fEszJ2B0a, 0.0f, 0.0f, 13, null);
                    androidx.compose.ui.text.font.RNKsLmd rNKsLmdZDWsfFRp = androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA.zDWsfFRp();
                    androidx.compose.ui.text.font.ZKBAd zKBAdOsx7Pl0E = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.osx7Pl0E();
                    V1NyTkH.eLbhX59K(bankPPSCTA, jqavhUYRSwDm, new androidx.compose.ui.text.ZTkvew3(yse280u.AAnYcst.eszJ2B0a(PxxW8Q1.bank_pps_color_00b8f5, sFMiYaMK94T, 0), N5qkh45.q1ORKN(KPH7ZX6.dimen_16sp, sFMiYaMK94T), zKBAdOsx7Pl0E, null, null, rNKsLmdZDWsfFRp, null, fxz8mb.XR9Xco.dUI84(-0.02d), null, null, null, 0L, null, null, null, androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a(), 0, 0L, null, null, null, 0, 0, null, 16744280, null), communicator, 0, androidx.compose.foundation.layout.Db8eU7XV.eszJ2B0a(yse280u.XbU7b.eszJ2B0a(KPH7ZX6.dimen_15dp, sFMiYaMK94T, 0)), BankMTPpsUtils.INSTANCE.getEventActionForBottomSheetCTA(bankPPSCTA.getTheme()), sFMiYaMK94T, (i11 << 6) & 7168, 16);
                    Unit unit = Unit.INSTANCE;
                }
                sFMiYaMK94T.uYRSwDm();
                communicator = fgkUs1;
            } else {
                sFMiYaMK94T.rJCQt16(-30411903);
                String label2 = bankPPPSMetaInfo.getLabel();
                if (label2 == null) {
                    communicator = fgkUs1;
                } else {
                    int i12 = KPH7ZX6.dimen_16sp;
                    long jQ1ORKN = N5qkh45.q1ORKN(i12, sFMiYaMK94T);
                    long jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(PxxW8Q1.bank_pps_color_101010, sFMiYaMK94T, 0);
                    long jZDWsfFRp = fxz8mb.XR9Xco.zDWsfFRp(1.5d);
                    androidx.compose.ui.text.font.VI3TfJlk.MY3jR mY3jR3 = androidx.compose.ui.text.font.VI3TfJlk.vo5p9AUA;
                    androidx.compose.ui.text.font.RNKsLmd rNKsLmdZDWsfFRp2 = mY3jR3.zDWsfFRp();
                    androidx.compose.ui.text.font.ZKBAd.MY3jR mY3jR4 = androidx.compose.ui.text.font.ZKBAd.vo5p9AUA;
                    androidx.compose.material.HTDmd.aXYSYCVY(label2, null, jEszJ2B0a, jQ1ORKN, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(0L, 0L, mY3jR4.dUI84(), null, null, rNKsLmdZDWsfFRp2, null, 0L, null, null, null, 0L, null, null, null, 0, 0, jZDWsfFRp, null, null, null, 0, 0, null, 16646107, null), sFMiYaMK94T, 0, 0, 65522);
                    BankPPSCTA bankPPSCTA2 = bankPPPSMetaInfo.getBankPPSCTA();
                    sFMiYaMK94T.rJCQt16(-1940626251);
                    if (bankPPSCTA2 == null) {
                        communicator = fgkUs1;
                    } else {
                        androidx.compose.ui.JQAVH jqavhUYRSwDm2 = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), 0.0f, yse280u.XbU7b.eszJ2B0a(KPH7ZX6.dimen_6dp, sFMiYaMK94T, 0), 0.0f, yse280u.XbU7b.eszJ2B0a(KPH7ZX6.bank_pps_dimen_10dp, sFMiYaMK94T, 0), 5, null);
                        androidx.compose.ui.text.font.RNKsLmd rNKsLmdZDWsfFRp3 = mY3jR3.zDWsfFRp();
                        communicator = fgkUs1;
                        V1NyTkH.eLbhX59K(bankPPSCTA2, jqavhUYRSwDm2, new androidx.compose.ui.text.ZTkvew3(yse280u.AAnYcst.eszJ2B0a(PxxW8Q1.bank_pps_color_00b8f5, sFMiYaMK94T, 0), N5qkh45.q1ORKN(i12, sFMiYaMK94T), mY3jR4.osx7Pl0E(), null, null, rNKsLmdZDWsfFRp3, null, 0L, null, null, null, 0L, null, null, null, androidx.compose.ui.text.style.JQAVH.aXYSYCVY.osx7Pl0E(), 0, 0L, null, null, null, 0, 0, null, 16744408, null), communicator, 0, null, "inline_cta_clicked", sFMiYaMK94T, ((i11 << 6) & 7168) | 1572864, 48);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    Unit unit2 = Unit.INSTANCE;
                }
                sFMiYaMK94T.uYRSwDm();
            }
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: M8.ANa7XE
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CpUzy.aXYSYCVY(bankPPPSMetaInfo, communicator, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit zDWsfFRp(List list, FgkUs1 fgkUs1, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        oZ7qYn(list, fgkUs1, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }
}
