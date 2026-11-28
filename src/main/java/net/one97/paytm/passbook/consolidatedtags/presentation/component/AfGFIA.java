package net.one97.paytm.passbook.consolidatedtags.presentation.component;

import androidx.compose.foundation.layout.BcXKTU;
import androidx.compose.foundation.layout.CPitRVD;
import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.foundation.layout.VaiTyLF;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.material.HTDmd;
import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.FjjWA4N;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.CpUzy;
import androidx.compose.ui.graphics.IvVqPzQ;
import com.paytm.network.utils.RedirectTrail;
import java.text.NumberFormat;
import java.util.Locale;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AfGFIA {
    public static final NumberFormat eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function2 {
        public final /* synthetic */ Function0 njNibPNp;
        public final /* synthetic */ FjjWA4N vo5p9AUA;

        public MY3jR(Function0 function0, FjjWA4N fjjWA4N) {
            this.njNibPNp = function0;
            this.vo5p9AUA = fjjWA4N;
        }

        public static final Unit eLbhX59K(Function0 function0, FjjWA4N fjjWA4N) {
            AfGFIA.rtsRj(fjjWA4N, true);
            function0.invoke();
            return Unit.INSTANCE;
        }

        public final void aXYSYCVY(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1891140971, i10, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.SpendTotalsCard.<anonymous>.<anonymous>.<anonymous> (SpendTotalsCard.kt:74)");
            }
            androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.pd_info, sFMiYa, 0);
            CpUzy cpUzyAXYSYCVY = CpUzy.MY3jR.aXYSYCVY(CpUzy.aXYSYCVY, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.iconNeutralStrong, sFMiYa, 0), 0, 2, null);
            androidx.compose.ui.JQAVH jqavhJAM6dcNA = Wg91SLQ.jAM6dcNA(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(18));
            sFMiYa.rJCQt16(-1188153857);
            boolean zMTWLV = sFMiYa.mTWLV(this.njNibPNp);
            final Function0 function0 = this.njNibPNp;
            final FjjWA4N fjjWA4N = this.vo5p9AUA;
            Object objSgXstV = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function0() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.Qq2TyU2J
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AfGFIA.MY3jR.eLbhX59K(function0, fjjWA4N);
                    }
                };
                sFMiYa.z3luKc(objSgXstV);
            }
            sFMiYa.uYRSwDm();
            androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K, null, androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhJAM6dcNA, false, null, null, (Function0) objSgXstV, 7, null), null, null, 0.0f, cpUzyAXYSYCVY, sFMiYa, 48, 56);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            aXYSYCVY((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    static {
        NumberFormat numberFormat = NumberFormat.getInstance(new Locale("en", "IN"));
        Intrinsics.checkNotNullExpressionValue(numberFormat, "getInstance(...)");
        eszJ2B0a = numberFormat;
    }

    public static final String c1pvtY(int i10) {
        return "₹" + eszJ2B0a.format(Integer.valueOf(i10));
    }

    public static final String eImdmIyv(int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        sFMiYa.rJCQt16(-1101018678);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-1101018678, i11, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.stringResourceSafe (SpendTotalsCard.kt:205)");
        }
        String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(i10, sFMiYa, i11 & 14);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return strAXYSYCVY;
    }

    public static final boolean jAM6dcNA(FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x004d  */
    /* JADX WARN: Code duplicated, block: B:28:0x0052  */
    /* JADX WARN: Code duplicated, block: B:30:0x0056  */
    /* JADX WARN: Code duplicated, block: B:32:0x005e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0061  */
    /* JADX WARN: Code duplicated, block: B:37:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x007a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x007c  */
    /* JADX WARN: Code duplicated, block: B:43:0x007f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0082  */
    /* JADX WARN: Code duplicated, block: B:47:0x0094  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:55:0x00de  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:62:0x010d  */
    /* JADX WARN: Code duplicated, block: B:64:0x011b  */
    /* JADX WARN: Code duplicated, block: B:67:0x0144  */
    /* JADX WARN: Code duplicated, block: B:70:0x0177  */
    /* JADX WARN: Code duplicated, block: B:73:0x0183  */
    /* JADX WARN: Code duplicated, block: B:74:0x0187  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:79:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:82:0x0269  */
    /* JADX WARN: Code duplicated, block: B:85:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:89:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:91:? A[RETURN, SYNTHETIC] */
    public static final void mTWLV(final int i10, androidx.compose.ui.JQAVH jqavh, Function0 function0, androidx.compose.runtime.SFMiYa sFMiYa, final int i11, final int i12) {
        int i13;
        androidx.compose.ui.JQAVH jqavh2;
        int i14;
        Function0 function1;
        int i15;
        androidx.compose.ui.JQAVH jqavh3;
        Function0 function2;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        final FjjWA4N fjjWA4N;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        Object objSgXstV2;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final Function0 function3;
        final androidx.compose.ui.JQAVH jqavh4;
        Object objSgXstV3;
        OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1083593425);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (sFMiYaMK94T.n84TFkA9(i10) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        int i16 = i12 & 2;
        if (i16 == 0) {
            if ((i11 & 48) == 0) {
                jqavh2 = jqavh;
                i13 |= sFMiYaMK94T.mTWLV(jqavh2) ? 32 : 16;
            }
            i14 = i12 & 4;
            if (i14 != 0) {
                if ((i11 & 384) == 0) {
                    function1 = function0;
                    if (sFMiYaMK94T.aNB31q(function1)) {
                        i15 = 256;
                    } else {
                        i15 = 128;
                    }
                    i13 |= i15;
                }
                if ((i13 & 147) == 146 || !sFMiYaMK94T.aXYSYCVY()) {
                    if (i16 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i14 != 0) {
                        sFMiYaMK94T.rJCQt16(1710755208);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.PGzD6265
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return AfGFIA.rJCQt16();
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        function2 = (Function0) objSgXstV3;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        function2 = function1;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1083593425, i13, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.SpendTotalsCard (SpendTotalsCard.kt:52)");
                    }
                    androidx.compose.ui.JQAVH jqavhOZ7qYn = Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
                    androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                    androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = n1vNRFSd.oZ7qYn();
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, mY3jR2.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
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
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
                    function2AXYSYCVY = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    sFMiYaMK94T.rJCQt16(352188487);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    fjjWA4N = (FjjWA4N) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = mY3jR2.rjljd6i();
                    androidx.compose.ui.JQAVH.MY3jR mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYaMK94T, 48);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR4);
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
                    sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
                    function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
                    BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
                    String strEImdmIyv = eImdmIyv(net.one97.paytm.passbook.Gyx10a.pb_money_spent_summary, sFMiYaMK94T, 0);
                    int i17 = net.one97.paytm.passbook.Bv3FS.textNeutralStrong;
                    androidx.compose.ui.JQAVH jqavh5 = jqavh3;
                    Function0 function4 = function2;
                    HTDmd.aXYSYCVY(strEImdmIyv, null, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i17, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a(), sFMiYaMK94T, 0, 0, 65530);
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(6)), sFMiYaMK94T, 6);
                    String strEImdmIyv2 = eImdmIyv(net.one97.paytm.passbook.Gyx10a.pb_spend_info_note, sFMiYaMK94T, 0);
                    boolean zJAM6dcNA = jAM6dcNA(fjjWA4N);
                    androidx.compose.ui.JQAVH jqavhSMxPLer = Wg91SLQ.sMxPLer(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(p497q7.SFMiYa.REQUEST_CHECK_SETTINGS));
                    sFMiYaMK94T.rJCQt16(632523519);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = new Function0() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.AliKj1I
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return AfGFIA.oyaOvpOs(fjjWA4N);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    net.one97.paytm.design.v3.components.compose.EY5bX.aXYSYCVY(strEImdmIyv2, zJAM6dcNA, (Function0) objSgXstV2, jqavhSMxPLer, null, 2, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1891140971, true, new MY3jR(function4, fjjWA4N), sFMiYaMK94T, 54), sFMiYaMK94T, 1772928, 16);
                    sFMiYaMK94T.dUI84();
                    sFMiYa2 = sFMiYaMK94T;
                    HTDmd.aXYSYCVY(c1pvtY(i10), Db8eU7XV.uYRSwDm(mY3jR4, 0.0f, fxz8mb.GU39Hcg.qLLw0g(4), 0.0f, 0.0f, 13, null), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i17, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).uTIfLNK0(), sFMiYa2, 48, 0, 65528);
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    function3 = function4;
                    jqavh4 = jqavh5;
                } else {
                    sFMiYaMK94T.qLLw0g();
                    jqavh4 = jqavh2;
                    sFMiYa2 = sFMiYaMK94T;
                    function3 = function1;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.ItX6BnZf
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return AfGFIA.n84TFkA9(i10, jqavh4, function3, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 384;
            function1 = function0;
            if ((i13 & 147) == 146) {
                if (i16 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i14 != 0) {
                    sFMiYaMK94T.rJCQt16(1710755208);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.PGzD6265
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return AfGFIA.rJCQt16();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    function2 = (Function0) objSgXstV3;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function2 = function1;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1083593425, i13, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.SpendTotalsCard (SpendTotalsCard.kt:52)");
                }
                androidx.compose.ui.JQAVH jqavhOZ7qYn2 = Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd2 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn2 = n1vNRFSd2.oZ7qYn();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR5 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn2, mY3jR5.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn2);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR6 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR6.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a2, mY3jR6.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR6.dUI84());
                function2AXYSYCVY = mY3jR6.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR6.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt7 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(352188487);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                fjjWA4N = (FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i2 = mY3jR5.rjljd6i();
                androidx.compose.ui.JQAVH.MY3jR mY3jR7 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = VaiTyLF.aXYSYCVY(n1vNRFSd2.dUI84(), interfaceC0503RFQ3AA8Rjljd6i2, sFMiYaMK94T, 48);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR7);
                function0EszJ2B0a2 = mY3jR6.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY2, mY3jR6.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp4, mY3jR6.dUI84());
                function2AXYSYCVY2 = mY3jR6.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E4, mY3jR6.osx7Pl0E());
                BcXKTU bcXKTU2 = BcXKTU.eszJ2B0a;
                String strEImdmIyv3 = eImdmIyv(net.one97.paytm.passbook.Gyx10a.pb_money_spent_summary, sFMiYaMK94T, 0);
                int i18 = net.one97.paytm.passbook.Bv3FS.textNeutralStrong;
                androidx.compose.ui.JQAVH jqavh6 = jqavh3;
                Function0 function5 = function2;
                HTDmd.aXYSYCVY(strEImdmIyv3, null, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i18, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a(), sFMiYaMK94T, 0, 0, 65530);
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR7, fxz8mb.GU39Hcg.qLLw0g(6)), sFMiYaMK94T, 6);
                String strEImdmIyv4 = eImdmIyv(net.one97.paytm.passbook.Gyx10a.pb_spend_info_note, sFMiYaMK94T, 0);
                boolean zJAM6dcNA2 = jAM6dcNA(fjjWA4N);
                androidx.compose.ui.JQAVH jqavhSMxPLer2 = Wg91SLQ.sMxPLer(mY3jR7, fxz8mb.GU39Hcg.qLLw0g(p497q7.SFMiYa.REQUEST_CHECK_SETTINGS));
                sFMiYaMK94T.rJCQt16(632523519);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new Function0() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.AliKj1I
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AfGFIA.oyaOvpOs(fjjWA4N);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                net.one97.paytm.design.v3.components.compose.EY5bX.aXYSYCVY(strEImdmIyv4, zJAM6dcNA2, (Function0) objSgXstV2, jqavhSMxPLer2, null, 2, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1891140971, true, new MY3jR(function5, fjjWA4N), sFMiYaMK94T, 54), sFMiYaMK94T, 1772928, 16);
                sFMiYaMK94T.dUI84();
                sFMiYa2 = sFMiYaMK94T;
                HTDmd.aXYSYCVY(c1pvtY(i10), Db8eU7XV.uYRSwDm(mY3jR7, 0.0f, fxz8mb.GU39Hcg.qLLw0g(4), 0.0f, 0.0f, 13, null), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i18, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).uTIfLNK0(), sFMiYa2, 48, 0, 65528);
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function3 = function5;
                jqavh4 = jqavh6;
            } else {
                if (i16 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i14 != 0) {
                    sFMiYaMK94T.rJCQt16(1710755208);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.PGzD6265
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return AfGFIA.rJCQt16();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    function2 = (Function0) objSgXstV3;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function2 = function1;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1083593425, i13, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.SpendTotalsCard (SpendTotalsCard.kt:52)");
                }
                androidx.compose.ui.JQAVH jqavhOZ7qYn3 = Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd3 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn3 = n1vNRFSd3.oZ7qYn();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR8 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn3, mY3jR8.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn3);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR9 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR9.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a3, mY3jR9.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR9.dUI84());
                function2AXYSYCVY = mY3jR9.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR9.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt8 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(352188487);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                fjjWA4N = (FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i3 = mY3jR8.rjljd6i();
                androidx.compose.ui.JQAVH.MY3jR mY3jR10 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY3 = VaiTyLF.aXYSYCVY(n1vNRFSd3.dUI84(), interfaceC0503RFQ3AA8Rjljd6i3, sFMiYaMK94T, 48);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR10);
                function0EszJ2B0a2 = mY3jR9.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY3, mY3jR9.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp6, mY3jR9.dUI84());
                function2AXYSYCVY2 = mY3jR9.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E6, mY3jR9.osx7Pl0E());
                BcXKTU bcXKTU3 = BcXKTU.eszJ2B0a;
                String strEImdmIyv5 = eImdmIyv(net.one97.paytm.passbook.Gyx10a.pb_money_spent_summary, sFMiYaMK94T, 0);
                int i19 = net.one97.paytm.passbook.Bv3FS.textNeutralStrong;
                androidx.compose.ui.JQAVH jqavh7 = jqavh3;
                Function0 function6 = function2;
                HTDmd.aXYSYCVY(strEImdmIyv5, null, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i19, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a(), sFMiYaMK94T, 0, 0, 65530);
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR10, fxz8mb.GU39Hcg.qLLw0g(6)), sFMiYaMK94T, 6);
                String strEImdmIyv6 = eImdmIyv(net.one97.paytm.passbook.Gyx10a.pb_spend_info_note, sFMiYaMK94T, 0);
                boolean zJAM6dcNA3 = jAM6dcNA(fjjWA4N);
                androidx.compose.ui.JQAVH jqavhSMxPLer3 = Wg91SLQ.sMxPLer(mY3jR10, fxz8mb.GU39Hcg.qLLw0g(p497q7.SFMiYa.REQUEST_CHECK_SETTINGS));
                sFMiYaMK94T.rJCQt16(632523519);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new Function0() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.AliKj1I
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AfGFIA.oyaOvpOs(fjjWA4N);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                net.one97.paytm.design.v3.components.compose.EY5bX.aXYSYCVY(strEImdmIyv6, zJAM6dcNA3, (Function0) objSgXstV2, jqavhSMxPLer3, null, 2, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1891140971, true, new MY3jR(function6, fjjWA4N), sFMiYaMK94T, 54), sFMiYaMK94T, 1772928, 16);
                sFMiYaMK94T.dUI84();
                sFMiYa2 = sFMiYaMK94T;
                HTDmd.aXYSYCVY(c1pvtY(i10), Db8eU7XV.uYRSwDm(mY3jR10, 0.0f, fxz8mb.GU39Hcg.qLLw0g(4), 0.0f, 0.0f, 13, null), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i19, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).uTIfLNK0(), sFMiYa2, 48, 0, 65528);
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function3 = function6;
                jqavh4 = jqavh7;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.ItX6BnZf
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return AfGFIA.n84TFkA9(i10, jqavh4, function3, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i13 |= 48;
        jqavh2 = jqavh;
        i14 = i12 & 4;
        if (i14 != 0) {
            if ((i11 & 384) == 0) {
                function1 = function0;
                if (sFMiYaMK94T.aNB31q(function1)) {
                    i15 = 256;
                } else {
                    i15 = 128;
                }
                i13 |= i15;
            }
            if ((i13 & 147) == 146) {
                if (i16 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i14 != 0) {
                    sFMiYaMK94T.rJCQt16(1710755208);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.PGzD6265
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return AfGFIA.rJCQt16();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    function2 = (Function0) objSgXstV3;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function2 = function1;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1083593425, i13, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.SpendTotalsCard (SpendTotalsCard.kt:52)");
                }
                androidx.compose.ui.JQAVH jqavhOZ7qYn4 = Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd4 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn4 = n1vNRFSd4.oZ7qYn();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR11 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a4 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn4, mY3jR11.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn4);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR12 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR12.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a4, mY3jR12.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp7, mY3jR12.dUI84());
                function2AXYSYCVY = mY3jR12.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E7, mY3jR12.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt9 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(352188487);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                fjjWA4N = (FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i4 = mY3jR11.rjljd6i();
                androidx.compose.ui.JQAVH.MY3jR mY3jR13 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY4 = VaiTyLF.aXYSYCVY(n1vNRFSd4.dUI84(), interfaceC0503RFQ3AA8Rjljd6i4, sFMiYaMK94T, 48);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp8 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E8 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR13);
                function0EszJ2B0a2 = mY3jR12.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY4, mY3jR12.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp8, mY3jR12.dUI84());
                function2AXYSYCVY2 = mY3jR12.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E8, mY3jR12.osx7Pl0E());
                BcXKTU bcXKTU4 = BcXKTU.eszJ2B0a;
                String strEImdmIyv7 = eImdmIyv(net.one97.paytm.passbook.Gyx10a.pb_money_spent_summary, sFMiYaMK94T, 0);
                int i110 = net.one97.paytm.passbook.Bv3FS.textNeutralStrong;
                androidx.compose.ui.JQAVH jqavh8 = jqavh3;
                Function0 function7 = function2;
                HTDmd.aXYSYCVY(strEImdmIyv7, null, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i110, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a(), sFMiYaMK94T, 0, 0, 65530);
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR13, fxz8mb.GU39Hcg.qLLw0g(6)), sFMiYaMK94T, 6);
                String strEImdmIyv8 = eImdmIyv(net.one97.paytm.passbook.Gyx10a.pb_spend_info_note, sFMiYaMK94T, 0);
                boolean zJAM6dcNA4 = jAM6dcNA(fjjWA4N);
                androidx.compose.ui.JQAVH jqavhSMxPLer4 = Wg91SLQ.sMxPLer(mY3jR13, fxz8mb.GU39Hcg.qLLw0g(p497q7.SFMiYa.REQUEST_CHECK_SETTINGS));
                sFMiYaMK94T.rJCQt16(632523519);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new Function0() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.AliKj1I
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AfGFIA.oyaOvpOs(fjjWA4N);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                net.one97.paytm.design.v3.components.compose.EY5bX.aXYSYCVY(strEImdmIyv8, zJAM6dcNA4, (Function0) objSgXstV2, jqavhSMxPLer4, null, 2, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1891140971, true, new MY3jR(function7, fjjWA4N), sFMiYaMK94T, 54), sFMiYaMK94T, 1772928, 16);
                sFMiYaMK94T.dUI84();
                sFMiYa2 = sFMiYaMK94T;
                HTDmd.aXYSYCVY(c1pvtY(i10), Db8eU7XV.uYRSwDm(mY3jR13, 0.0f, fxz8mb.GU39Hcg.qLLw0g(4), 0.0f, 0.0f, 13, null), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i110, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).uTIfLNK0(), sFMiYa2, 48, 0, 65528);
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function3 = function7;
                jqavh4 = jqavh8;
            } else {
                if (i16 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i14 != 0) {
                    sFMiYaMK94T.rJCQt16(1710755208);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.PGzD6265
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return AfGFIA.rJCQt16();
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    function2 = (Function0) objSgXstV3;
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    function2 = function1;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1083593425, i13, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.SpendTotalsCard (SpendTotalsCard.kt:52)");
                }
                androidx.compose.ui.JQAVH jqavhOZ7qYn5 = Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd5 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn5 = n1vNRFSd5.oZ7qYn();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR14 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a5 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn5, mY3jR14.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp9 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E9 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn5);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR15 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR15.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a5, mY3jR15.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp9, mY3jR15.dUI84());
                function2AXYSYCVY = mY3jR15.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E9, mY3jR15.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt10 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(352188487);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                fjjWA4N = (FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i5 = mY3jR14.rjljd6i();
                androidx.compose.ui.JQAVH.MY3jR mY3jR16 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY5 = VaiTyLF.aXYSYCVY(n1vNRFSd5.dUI84(), interfaceC0503RFQ3AA8Rjljd6i5, sFMiYaMK94T, 48);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp10 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E10 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR16);
                function0EszJ2B0a2 = mY3jR15.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY5, mY3jR15.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp10, mY3jR15.dUI84());
                function2AXYSYCVY2 = mY3jR15.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                } else {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E10, mY3jR15.osx7Pl0E());
                BcXKTU bcXKTU5 = BcXKTU.eszJ2B0a;
                String strEImdmIyv9 = eImdmIyv(net.one97.paytm.passbook.Gyx10a.pb_money_spent_summary, sFMiYaMK94T, 0);
                int i111 = net.one97.paytm.passbook.Bv3FS.textNeutralStrong;
                androidx.compose.ui.JQAVH jqavh9 = jqavh3;
                Function0 function8 = function2;
                HTDmd.aXYSYCVY(strEImdmIyv9, null, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i111, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a(), sFMiYaMK94T, 0, 0, 65530);
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR16, fxz8mb.GU39Hcg.qLLw0g(6)), sFMiYaMK94T, 6);
                String strEImdmIyv10 = eImdmIyv(net.one97.paytm.passbook.Gyx10a.pb_spend_info_note, sFMiYaMK94T, 0);
                boolean zJAM6dcNA5 = jAM6dcNA(fjjWA4N);
                androidx.compose.ui.JQAVH jqavhSMxPLer5 = Wg91SLQ.sMxPLer(mY3jR16, fxz8mb.GU39Hcg.qLLw0g(p497q7.SFMiYa.REQUEST_CHECK_SETTINGS));
                sFMiYaMK94T.rJCQt16(632523519);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new Function0() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.AliKj1I
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AfGFIA.oyaOvpOs(fjjWA4N);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                net.one97.paytm.design.v3.components.compose.EY5bX.aXYSYCVY(strEImdmIyv10, zJAM6dcNA5, (Function0) objSgXstV2, jqavhSMxPLer5, null, 2, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1891140971, true, new MY3jR(function8, fjjWA4N), sFMiYaMK94T, 54), sFMiYaMK94T, 1772928, 16);
                sFMiYaMK94T.dUI84();
                sFMiYa2 = sFMiYaMK94T;
                HTDmd.aXYSYCVY(c1pvtY(i10), Db8eU7XV.uYRSwDm(mY3jR16, 0.0f, fxz8mb.GU39Hcg.qLLw0g(4), 0.0f, 0.0f, 13, null), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i111, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).uTIfLNK0(), sFMiYa2, 48, 0, 65528);
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                function3 = function8;
                jqavh4 = jqavh9;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.ItX6BnZf
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return AfGFIA.n84TFkA9(i10, jqavh4, function3, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i13 |= 384;
        function1 = function0;
        if ((i13 & 147) == 146) {
            if (i16 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i14 != 0) {
                sFMiYaMK94T.rJCQt16(1710755208);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.PGzD6265
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AfGFIA.rJCQt16();
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                function2 = (Function0) objSgXstV3;
                sFMiYaMK94T.uYRSwDm();
            } else {
                function2 = function1;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1083593425, i13, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.SpendTotalsCard (SpendTotalsCard.kt:52)");
            }
            androidx.compose.ui.JQAVH jqavhOZ7qYn6 = Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd6 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn6 = n1vNRFSd6.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR17 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a6 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn6, mY3jR17.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp11 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E11 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn6);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR18 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR18.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a6, mY3jR18.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp11, mY3jR18.dUI84());
            function2AXYSYCVY = mY3jR18.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E11, mY3jR18.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt11 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(352188487);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            fjjWA4N = (FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i6 = mY3jR17.rjljd6i();
            androidx.compose.ui.JQAVH.MY3jR mY3jR19 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY6 = VaiTyLF.aXYSYCVY(n1vNRFSd6.dUI84(), interfaceC0503RFQ3AA8Rjljd6i6, sFMiYaMK94T, 48);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp12 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E12 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR19);
            function0EszJ2B0a2 = mY3jR18.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY6, mY3jR18.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp12, mY3jR18.dUI84());
            function2AXYSYCVY2 = mY3jR18.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E12, mY3jR18.osx7Pl0E());
            BcXKTU bcXKTU6 = BcXKTU.eszJ2B0a;
            String strEImdmIyv11 = eImdmIyv(net.one97.paytm.passbook.Gyx10a.pb_money_spent_summary, sFMiYaMK94T, 0);
            int i112 = net.one97.paytm.passbook.Bv3FS.textNeutralStrong;
            androidx.compose.ui.JQAVH jqavh10 = jqavh3;
            Function0 function9 = function2;
            HTDmd.aXYSYCVY(strEImdmIyv11, null, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i112, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a(), sFMiYaMK94T, 0, 0, 65530);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR19, fxz8mb.GU39Hcg.qLLw0g(6)), sFMiYaMK94T, 6);
            String strEImdmIyv12 = eImdmIyv(net.one97.paytm.passbook.Gyx10a.pb_spend_info_note, sFMiYaMK94T, 0);
            boolean zJAM6dcNA6 = jAM6dcNA(fjjWA4N);
            androidx.compose.ui.JQAVH jqavhSMxPLer6 = Wg91SLQ.sMxPLer(mY3jR19, fxz8mb.GU39Hcg.qLLw0g(p497q7.SFMiYa.REQUEST_CHECK_SETTINGS));
            sFMiYaMK94T.rJCQt16(632523519);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new Function0() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.AliKj1I
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AfGFIA.oyaOvpOs(fjjWA4N);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            net.one97.paytm.design.v3.components.compose.EY5bX.aXYSYCVY(strEImdmIyv12, zJAM6dcNA6, (Function0) objSgXstV2, jqavhSMxPLer6, null, 2, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1891140971, true, new MY3jR(function9, fjjWA4N), sFMiYaMK94T, 54), sFMiYaMK94T, 1772928, 16);
            sFMiYaMK94T.dUI84();
            sFMiYa2 = sFMiYaMK94T;
            HTDmd.aXYSYCVY(c1pvtY(i10), Db8eU7XV.uYRSwDm(mY3jR19, 0.0f, fxz8mb.GU39Hcg.qLLw0g(4), 0.0f, 0.0f, 13, null), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i112, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).uTIfLNK0(), sFMiYa2, 48, 0, 65528);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            function3 = function9;
            jqavh4 = jqavh10;
        } else {
            if (i16 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i14 != 0) {
                sFMiYaMK94T.rJCQt16(1710755208);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.PGzD6265
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AfGFIA.rJCQt16();
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                function2 = (Function0) objSgXstV3;
                sFMiYaMK94T.uYRSwDm();
            } else {
                function2 = function1;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1083593425, i13, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.SpendTotalsCard (SpendTotalsCard.kt:52)");
            }
            androidx.compose.ui.JQAVH jqavhOZ7qYn7 = Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd7 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn7 = n1vNRFSd7.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR110 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a7 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn7, mY3jR110.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp13 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E13 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn7);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR111 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR111.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a7, mY3jR111.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp13, mY3jR111.dUI84());
            function2AXYSYCVY = mY3jR111.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E13, mY3jR111.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt12 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(352188487);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            fjjWA4N = (FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i7 = mY3jR110.rjljd6i();
            androidx.compose.ui.JQAVH.MY3jR mY3jR112 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY7 = VaiTyLF.aXYSYCVY(n1vNRFSd7.dUI84(), interfaceC0503RFQ3AA8Rjljd6i7, sFMiYaMK94T, 48);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp14 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E14 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR112);
            function0EszJ2B0a2 = mY3jR111.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY7, mY3jR111.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp14, mY3jR111.dUI84());
            function2AXYSYCVY2 = mY3jR111.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E14, mY3jR111.osx7Pl0E());
            BcXKTU bcXKTU7 = BcXKTU.eszJ2B0a;
            String strEImdmIyv13 = eImdmIyv(net.one97.paytm.passbook.Gyx10a.pb_money_spent_summary, sFMiYaMK94T, 0);
            int i113 = net.one97.paytm.passbook.Bv3FS.textNeutralStrong;
            androidx.compose.ui.JQAVH jqavh11 = jqavh3;
            Function0 function10 = function2;
            HTDmd.aXYSYCVY(strEImdmIyv13, null, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i113, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a(), sFMiYaMK94T, 0, 0, 65530);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR112, fxz8mb.GU39Hcg.qLLw0g(6)), sFMiYaMK94T, 6);
            String strEImdmIyv14 = eImdmIyv(net.one97.paytm.passbook.Gyx10a.pb_spend_info_note, sFMiYaMK94T, 0);
            boolean zJAM6dcNA7 = jAM6dcNA(fjjWA4N);
            androidx.compose.ui.JQAVH jqavhSMxPLer7 = Wg91SLQ.sMxPLer(mY3jR112, fxz8mb.GU39Hcg.qLLw0g(p497q7.SFMiYa.REQUEST_CHECK_SETTINGS));
            sFMiYaMK94T.rJCQt16(632523519);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new Function0() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.AliKj1I
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AfGFIA.oyaOvpOs(fjjWA4N);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            net.one97.paytm.design.v3.components.compose.EY5bX.aXYSYCVY(strEImdmIyv14, zJAM6dcNA7, (Function0) objSgXstV2, jqavhSMxPLer7, null, 2, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1891140971, true, new MY3jR(function10, fjjWA4N), sFMiYaMK94T, 54), sFMiYaMK94T, 1772928, 16);
            sFMiYaMK94T.dUI84();
            sFMiYa2 = sFMiYaMK94T;
            HTDmd.aXYSYCVY(c1pvtY(i10), Db8eU7XV.uYRSwDm(mY3jR112, 0.0f, fxz8mb.GU39Hcg.qLLw0g(4), 0.0f, 0.0f, 13, null), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i113, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).uTIfLNK0(), sFMiYa2, 48, 0, 65528);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            function3 = function10;
            jqavh4 = jqavh11;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.ItX6BnZf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AfGFIA.n84TFkA9(i10, jqavh4, function3, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit n84TFkA9(int i10, androidx.compose.ui.JQAVH jqavh, Function0 function0, int i11, int i12, androidx.compose.runtime.SFMiYa sFMiYa, int i13) {
        mTWLV(i10, jqavh, function0, sFMiYa, FOuNY.eszJ2B0a(i11 | 1), i12);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x005e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0063  */
    /* JADX WARN: Code duplicated, block: B:40:0x0067  */
    /* JADX WARN: Code duplicated, block: B:42:0x006f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0072  */
    /* JADX WARN: Code duplicated, block: B:47:0x007b  */
    /* JADX WARN: Code duplicated, block: B:51:0x008a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x008f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0093  */
    /* JADX WARN: Code duplicated, block: B:57:0x0096  */
    /* JADX WARN: Code duplicated, block: B:60:0x009e  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00df  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:74:0x0102  */
    /* JADX WARN: Code duplicated, block: B:76:0x0110  */
    /* JADX WARN: Code duplicated, block: B:79:0x0171  */
    /* JADX WARN: Code duplicated, block: B:80:0x0174  */
    /* JADX WARN: Code duplicated, block: B:83:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:87:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:89:? A[RETURN, SYNTHETIC] */
    public static final void oZ7qYn(final String str, final int i10, androidx.compose.ui.JQAVH jqavh, boolean z10, androidx.compose.runtime.SFMiYa sFMiYa, final int i11, final int i12) {
        int i13;
        final androidx.compose.ui.JQAVH jqavh2;
        int i14;
        boolean z11;
        int i15;
        androidx.compose.ui.JQAVH jqavh3;
        boolean z12;
        androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd;
        androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd interfaceC0355N1vNRFSdDUI84;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        int i16;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final boolean z13;
        OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(499363510);
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (sFMiYaMK94T.mTWLV(str) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
        } else if ((i11 & 48) == 0) {
            i13 |= sFMiYaMK94T.n84TFkA9(i10) ? 32 : 16;
        }
        int i17 = i12 & 4;
        if (i17 == 0) {
            if ((i11 & 384) == 0) {
                jqavh2 = jqavh;
                i13 |= sFMiYaMK94T.mTWLV(jqavh2) ? 256 : 128;
            }
            i14 = i12 & 8;
            if (i14 != 0) {
                if ((i11 & 3072) == 0) {
                    z11 = z10;
                    if (sFMiYaMK94T.rtsRj(z11)) {
                        i15 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i15 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i13 |= i15;
                }
                if ((i13 & 1171) == 1170 || !sFMiYaMK94T.aXYSYCVY()) {
                    if (i17 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i14 != 0) {
                        z12 = false;
                    } else {
                        z12 = z11;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(499363510, i13, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.LabeledAmount (SpendTotalsCard.kt:186)");
                    }
                    n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                    if (z12) {
                        interfaceC0355N1vNRFSdDUI84 = n1vNRFSd.eLbhX59K();
                    } else {
                        interfaceC0355N1vNRFSdDUI84 = n1vNRFSd.dUI84();
                    }
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(interfaceC0355N1vNRFSdDUI84, androidx.compose.ui.RFQ3AA8.eszJ2B0a.q1ORKN(), sFMiYaMK94T, 0);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
                    function2AXYSYCVY = mY3jR.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
                    BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
                    HTDmd.aXYSYCVY(str + ": ", null, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralMedium, sFMiYaMK94T, 0), fxz8mb.XR9Xco.rjljd6i(13), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, 3072, 0, 131058);
                    String strC1pvtY = c1pvtY(i10);
                    if (i10 > 0) {
                        i16 = net.one97.paytm.passbook.Bv3FS.textPositiveStrong;
                    } else {
                        i16 = net.one97.paytm.passbook.Bv3FS.textNeutralStrong;
                    }
                    sFMiYa2 = sFMiYaMK94T;
                    HTDmd.aXYSYCVY(strC1pvtY, null, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i16, sFMiYaMK94T, 0), fxz8mb.XR9Xco.rjljd6i(13), null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa2, 199680, 0, 131026);
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh2 = jqavh3;
                    z13 = z12;
                } else {
                    sFMiYaMK94T.qLLw0g();
                    sFMiYa2 = sFMiYaMK94T;
                    z13 = z11;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.EY5bX
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return AfGFIA.rjljd6i(str, i10, jqavh2, z13, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 3072;
            z11 = z10;
            if ((i13 & 1171) == 1170) {
                if (i17 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i14 != 0) {
                    z12 = false;
                } else {
                    z12 = z11;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(499363510, i13, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.LabeledAmount (SpendTotalsCard.kt:186)");
                }
                n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                if (z12) {
                    interfaceC0355N1vNRFSdDUI84 = n1vNRFSd.eLbhX59K();
                } else {
                    interfaceC0355N1vNRFSdDUI84 = n1vNRFSd.dUI84();
                }
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = VaiTyLF.aXYSYCVY(interfaceC0355N1vNRFSdDUI84, androidx.compose.ui.RFQ3AA8.eszJ2B0a.q1ORKN(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR2.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY2, mY3jR2.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp2, mY3jR2.dUI84());
                function2AXYSYCVY = mY3jR2.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR2.osx7Pl0E());
                BcXKTU bcXKTU2 = BcXKTU.eszJ2B0a;
                HTDmd.aXYSYCVY(str + ": ", null, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralMedium, sFMiYaMK94T, 0), fxz8mb.XR9Xco.rjljd6i(13), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, 3072, 0, 131058);
                String strC1pvtY2 = c1pvtY(i10);
                if (i10 > 0) {
                    i16 = net.one97.paytm.passbook.Bv3FS.textPositiveStrong;
                } else {
                    i16 = net.one97.paytm.passbook.Bv3FS.textNeutralStrong;
                }
                sFMiYa2 = sFMiYaMK94T;
                HTDmd.aXYSYCVY(strC1pvtY2, null, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i16, sFMiYaMK94T, 0), fxz8mb.XR9Xco.rjljd6i(13), null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa2, 199680, 0, 131026);
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh2 = jqavh3;
                z13 = z12;
            } else {
                if (i17 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i14 != 0) {
                    z12 = false;
                } else {
                    z12 = z11;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(499363510, i13, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.LabeledAmount (SpendTotalsCard.kt:186)");
                }
                n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                if (z12) {
                    interfaceC0355N1vNRFSdDUI84 = n1vNRFSd.eLbhX59K();
                } else {
                    interfaceC0355N1vNRFSdDUI84 = n1vNRFSd.dUI84();
                }
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY3 = VaiTyLF.aXYSYCVY(interfaceC0355N1vNRFSdDUI84, androidx.compose.ui.RFQ3AA8.eszJ2B0a.q1ORKN(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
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
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY3, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR3.dUI84());
                function2AXYSYCVY = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR3.osx7Pl0E());
                BcXKTU bcXKTU3 = BcXKTU.eszJ2B0a;
                HTDmd.aXYSYCVY(str + ": ", null, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralMedium, sFMiYaMK94T, 0), fxz8mb.XR9Xco.rjljd6i(13), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, 3072, 0, 131058);
                String strC1pvtY3 = c1pvtY(i10);
                if (i10 > 0) {
                    i16 = net.one97.paytm.passbook.Bv3FS.textPositiveStrong;
                } else {
                    i16 = net.one97.paytm.passbook.Bv3FS.textNeutralStrong;
                }
                sFMiYa2 = sFMiYaMK94T;
                HTDmd.aXYSYCVY(strC1pvtY3, null, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i16, sFMiYaMK94T, 0), fxz8mb.XR9Xco.rjljd6i(13), null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa2, 199680, 0, 131026);
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh2 = jqavh3;
                z13 = z12;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.EY5bX
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return AfGFIA.rjljd6i(str, i10, jqavh2, z13, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i13 |= 384;
        jqavh2 = jqavh;
        i14 = i12 & 8;
        if (i14 != 0) {
            if ((i11 & 3072) == 0) {
                z11 = z10;
                if (sFMiYaMK94T.rtsRj(z11)) {
                    i15 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i15 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i13 |= i15;
            }
            if ((i13 & 1171) == 1170) {
                if (i17 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i14 != 0) {
                    z12 = false;
                } else {
                    z12 = z11;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(499363510, i13, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.LabeledAmount (SpendTotalsCard.kt:186)");
                }
                n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                if (z12) {
                    interfaceC0355N1vNRFSdDUI84 = n1vNRFSd.eLbhX59K();
                } else {
                    interfaceC0355N1vNRFSdDUI84 = n1vNRFSd.dUI84();
                }
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY4 = VaiTyLF.aXYSYCVY(interfaceC0355N1vNRFSdDUI84, androidx.compose.ui.RFQ3AA8.eszJ2B0a.q1ORKN(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR4 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR4.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY4, mY3jR4.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp4, mY3jR4.dUI84());
                function2AXYSYCVY = mY3jR4.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E4, mY3jR4.osx7Pl0E());
                BcXKTU bcXKTU4 = BcXKTU.eszJ2B0a;
                HTDmd.aXYSYCVY(str + ": ", null, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralMedium, sFMiYaMK94T, 0), fxz8mb.XR9Xco.rjljd6i(13), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, 3072, 0, 131058);
                String strC1pvtY4 = c1pvtY(i10);
                if (i10 > 0) {
                    i16 = net.one97.paytm.passbook.Bv3FS.textPositiveStrong;
                } else {
                    i16 = net.one97.paytm.passbook.Bv3FS.textNeutralStrong;
                }
                sFMiYa2 = sFMiYaMK94T;
                HTDmd.aXYSYCVY(strC1pvtY4, null, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i16, sFMiYaMK94T, 0), fxz8mb.XR9Xco.rjljd6i(13), null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa2, 199680, 0, 131026);
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh2 = jqavh3;
                z13 = z12;
            } else {
                if (i17 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i14 != 0) {
                    z12 = false;
                } else {
                    z12 = z11;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(499363510, i13, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.LabeledAmount (SpendTotalsCard.kt:186)");
                }
                n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                if (z12) {
                    interfaceC0355N1vNRFSdDUI84 = n1vNRFSd.eLbhX59K();
                } else {
                    interfaceC0355N1vNRFSdDUI84 = n1vNRFSd.dUI84();
                }
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY5 = VaiTyLF.aXYSYCVY(interfaceC0355N1vNRFSdDUI84, androidx.compose.ui.RFQ3AA8.eszJ2B0a.q1ORKN(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR5 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR5.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY5, mY3jR5.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR5.dUI84());
                function2AXYSYCVY = mY3jR5.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR5.osx7Pl0E());
                BcXKTU bcXKTU5 = BcXKTU.eszJ2B0a;
                HTDmd.aXYSYCVY(str + ": ", null, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralMedium, sFMiYaMK94T, 0), fxz8mb.XR9Xco.rjljd6i(13), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, 3072, 0, 131058);
                String strC1pvtY5 = c1pvtY(i10);
                if (i10 > 0) {
                    i16 = net.one97.paytm.passbook.Bv3FS.textPositiveStrong;
                } else {
                    i16 = net.one97.paytm.passbook.Bv3FS.textNeutralStrong;
                }
                sFMiYa2 = sFMiYaMK94T;
                HTDmd.aXYSYCVY(strC1pvtY5, null, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i16, sFMiYaMK94T, 0), fxz8mb.XR9Xco.rjljd6i(13), null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa2, 199680, 0, 131026);
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh2 = jqavh3;
                z13 = z12;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.EY5bX
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return AfGFIA.rjljd6i(str, i10, jqavh2, z13, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i13 |= 3072;
        z11 = z10;
        if ((i13 & 1171) == 1170) {
            if (i17 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i14 != 0) {
                z12 = false;
            } else {
                z12 = z11;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(499363510, i13, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.LabeledAmount (SpendTotalsCard.kt:186)");
            }
            n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            if (z12) {
                interfaceC0355N1vNRFSdDUI84 = n1vNRFSd.eLbhX59K();
            } else {
                interfaceC0355N1vNRFSdDUI84 = n1vNRFSd.dUI84();
            }
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY6 = VaiTyLF.aXYSYCVY(interfaceC0355N1vNRFSdDUI84, androidx.compose.ui.RFQ3AA8.eszJ2B0a.q1ORKN(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR6 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR6.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY6, mY3jR6.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp6, mY3jR6.dUI84());
            function2AXYSYCVY = mY3jR6.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E6, mY3jR6.osx7Pl0E());
            BcXKTU bcXKTU6 = BcXKTU.eszJ2B0a;
            HTDmd.aXYSYCVY(str + ": ", null, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralMedium, sFMiYaMK94T, 0), fxz8mb.XR9Xco.rjljd6i(13), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, 3072, 0, 131058);
            String strC1pvtY6 = c1pvtY(i10);
            if (i10 > 0) {
                i16 = net.one97.paytm.passbook.Bv3FS.textPositiveStrong;
            } else {
                i16 = net.one97.paytm.passbook.Bv3FS.textNeutralStrong;
            }
            sFMiYa2 = sFMiYaMK94T;
            HTDmd.aXYSYCVY(strC1pvtY6, null, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i16, sFMiYaMK94T, 0), fxz8mb.XR9Xco.rjljd6i(13), null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa2, 199680, 0, 131026);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh2 = jqavh3;
            z13 = z12;
        } else {
            if (i17 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i14 != 0) {
                z12 = false;
            } else {
                z12 = z11;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(499363510, i13, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.LabeledAmount (SpendTotalsCard.kt:186)");
            }
            n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            if (z12) {
                interfaceC0355N1vNRFSdDUI84 = n1vNRFSd.eLbhX59K();
            } else {
                interfaceC0355N1vNRFSdDUI84 = n1vNRFSd.dUI84();
            }
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY7 = VaiTyLF.aXYSYCVY(interfaceC0355N1vNRFSdDUI84, androidx.compose.ui.RFQ3AA8.eszJ2B0a.q1ORKN(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR7 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR7.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY7, mY3jR7.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp7, mY3jR7.dUI84());
            function2AXYSYCVY = mY3jR7.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E7, mY3jR7.osx7Pl0E());
            BcXKTU bcXKTU7 = BcXKTU.eszJ2B0a;
            HTDmd.aXYSYCVY(str + ": ", null, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralMedium, sFMiYaMK94T, 0), fxz8mb.XR9Xco.rjljd6i(13), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, 3072, 0, 131058);
            String strC1pvtY7 = c1pvtY(i10);
            if (i10 > 0) {
                i16 = net.one97.paytm.passbook.Bv3FS.textPositiveStrong;
            } else {
                i16 = net.one97.paytm.passbook.Bv3FS.textNeutralStrong;
            }
            sFMiYa2 = sFMiYaMK94T;
            HTDmd.aXYSYCVY(strC1pvtY7, null, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i16, sFMiYaMK94T, 0), fxz8mb.XR9Xco.rjljd6i(13), null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa2, 199680, 0, 131026);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh2 = jqavh3;
            z13 = z12;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.EY5bX
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AfGFIA.rjljd6i(str, i10, jqavh2, z13, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit oyaOvpOs(FjjWA4N fjjWA4N) {
        rtsRj(fjjWA4N, false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Code duplicated, block: B:28:0x004d  */
    /* JADX WARN: Code duplicated, block: B:30:0x0051  */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:33:0x005c  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:41:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x0078  */
    /* JADX WARN: Code duplicated, block: B:46:0x007f  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:61:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:65:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:67:? A[RETURN, SYNTHETIC] */
    public static final void q1ORKN(final int i10, final int i11, androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i12, final int i13) {
        int i14;
        int i15;
        int i16;
        int i17;
        androidx.compose.ui.JQAVH jqavh2;
        int i18;
        androidx.compose.ui.JQAVH jqavh3;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        final androidx.compose.ui.JQAVH jqavh4;
        OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-355857830);
        if ((i13 & 1) != 0) {
            i15 = i12 | 6;
            i14 = i10;
        } else if ((i12 & 6) == 0) {
            i14 = i10;
            i15 = (sFMiYaMK94T.n84TFkA9(i14) ? 4 : 2) | i12;
        } else {
            i14 = i10;
            i15 = i12;
        }
        if ((i13 & 2) == 0) {
            if ((i12 & 48) == 0) {
                i16 = i11;
                i15 |= sFMiYaMK94T.n84TFkA9(i16) ? 32 : 16;
            }
            i17 = i13 & 4;
            if (i17 != 0) {
                if ((i12 & 384) == 0) {
                    jqavh2 = jqavh;
                    if (sFMiYaMK94T.mTWLV(jqavh2)) {
                        i18 = 256;
                    } else {
                        i18 = 128;
                    }
                    i15 |= i18;
                }
                if ((i15 & 147) == 146 || !sFMiYaMK94T.aXYSYCVY()) {
                    if (i17 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-355857830, i15, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.SpendReceivedInvestedRow (SpendTotalsCard.kt:130)");
                    }
                    androidx.compose.ui.JQAVH jqavhOZ7qYn = Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 48);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
                    function2AXYSYCVY = mY3jR.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
                    BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
                    String strEImdmIyv = eImdmIyv(net.one97.paytm.passbook.Gyx10a.pb_spend_total_received, sFMiYaMK94T, 0);
                    androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    oZ7qYn(strEImdmIyv, i14, CPitRVD.ivfTYNl(bcXKTU, mY3jR2, 1.0f, false, 2, null), false, sFMiYaMK94T, (i15 << 3) & 112, 8);
                    long jZDWsfFRp = IvVqPzQ.zDWsfFRp(4288716960L);
                    androidx.compose.ui.JQAVH jqavhRjljd6i = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(1)), fxz8mb.GU39Hcg.qLLw0g(28));
                    androidx.compose.ui.graphics.BcXKTU.MY3jR mY3jR3 = androidx.compose.ui.graphics.BcXKTU.Companion;
                    Float fValueOf = Float.valueOf(0.0f);
                    ANa7XE.MY3jR mY3jR4 = ANa7XE.aXYSYCVY;
                    androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(jqavhRjljd6i, androidx.compose.ui.graphics.BcXKTU.MY3jR.jAM6dcNA(mY3jR3, new Pair[]{TuplesKt.to(fValueOf, ANa7XE.rjljd6i(mY3jR4.ivfTYNl())), TuplesKt.to(Float.valueOf(0.5f), ANa7XE.rjljd6i(jZDWsfFRp)), TuplesKt.to(Float.valueOf(1.0f), ANa7XE.rjljd6i(mY3jR4.ivfTYNl()))}, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), sFMiYaMK94T, 6);
                    oZ7qYn(eImdmIyv(net.one97.paytm.passbook.Gyx10a.pb_spend_total_invested, sFMiYaMK94T, 0), i16, CPitRVD.ivfTYNl(bcXKTU, mY3jR2, 1.0f, false, 2, null), true, sFMiYaMK94T, (i15 & 112) | 3072, 0);
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh4 = jqavh3;
                } else {
                    sFMiYaMK94T.qLLw0g();
                    jqavh4 = jqavh2;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.IMpOqqn
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return AfGFIA.uTIfLNK0(i10, i11, jqavh4, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i15 |= 384;
            jqavh2 = jqavh;
            if ((i15 & 147) == 146) {
                if (i17 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-355857830, i15, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.SpendReceivedInvestedRow (SpendTotalsCard.kt:130)");
                }
                androidx.compose.ui.JQAVH jqavhOZ7qYn2 = Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 48);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn2);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR5 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR5.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY2, mY3jR5.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp2, mY3jR5.dUI84());
                function2AXYSYCVY = mY3jR5.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR5.osx7Pl0E());
                BcXKTU bcXKTU2 = BcXKTU.eszJ2B0a;
                String strEImdmIyv2 = eImdmIyv(net.one97.paytm.passbook.Gyx10a.pb_spend_total_received, sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH.MY3jR mY3jR6 = androidx.compose.ui.JQAVH.eszJ2B0a;
                oZ7qYn(strEImdmIyv2, i14, CPitRVD.ivfTYNl(bcXKTU2, mY3jR6, 1.0f, false, 2, null), false, sFMiYaMK94T, (i15 << 3) & 112, 8);
                long jZDWsfFRp2 = IvVqPzQ.zDWsfFRp(4288716960L);
                androidx.compose.ui.JQAVH jqavhRjljd6i2 = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(mY3jR6, fxz8mb.GU39Hcg.qLLw0g(1)), fxz8mb.GU39Hcg.qLLw0g(28));
                androidx.compose.ui.graphics.BcXKTU.MY3jR mY3jR7 = androidx.compose.ui.graphics.BcXKTU.Companion;
                Float fValueOf2 = Float.valueOf(0.0f);
                ANa7XE.MY3jR mY3jR8 = ANa7XE.aXYSYCVY;
                androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(jqavhRjljd6i2, androidx.compose.ui.graphics.BcXKTU.MY3jR.jAM6dcNA(mY3jR7, new Pair[]{TuplesKt.to(fValueOf2, ANa7XE.rjljd6i(mY3jR8.ivfTYNl())), TuplesKt.to(Float.valueOf(0.5f), ANa7XE.rjljd6i(jZDWsfFRp2)), TuplesKt.to(Float.valueOf(1.0f), ANa7XE.rjljd6i(mY3jR8.ivfTYNl()))}, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), sFMiYaMK94T, 6);
                oZ7qYn(eImdmIyv(net.one97.paytm.passbook.Gyx10a.pb_spend_total_invested, sFMiYaMK94T, 0), i16, CPitRVD.ivfTYNl(bcXKTU2, mY3jR6, 1.0f, false, 2, null), true, sFMiYaMK94T, (i15 & 112) | 3072, 0);
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh3;
            } else {
                if (i17 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-355857830, i15, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.SpendReceivedInvestedRow (SpendTotalsCard.kt:130)");
                }
                androidx.compose.ui.JQAVH jqavhOZ7qYn3 = Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY3 = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 48);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn3);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR9 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR9.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY3, mY3jR9.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR9.dUI84());
                function2AXYSYCVY = mY3jR9.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR9.osx7Pl0E());
                BcXKTU bcXKTU3 = BcXKTU.eszJ2B0a;
                String strEImdmIyv3 = eImdmIyv(net.one97.paytm.passbook.Gyx10a.pb_spend_total_received, sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH.MY3jR mY3jR10 = androidx.compose.ui.JQAVH.eszJ2B0a;
                oZ7qYn(strEImdmIyv3, i14, CPitRVD.ivfTYNl(bcXKTU3, mY3jR10, 1.0f, false, 2, null), false, sFMiYaMK94T, (i15 << 3) & 112, 8);
                long jZDWsfFRp3 = IvVqPzQ.zDWsfFRp(4288716960L);
                androidx.compose.ui.JQAVH jqavhRjljd6i3 = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(mY3jR10, fxz8mb.GU39Hcg.qLLw0g(1)), fxz8mb.GU39Hcg.qLLw0g(28));
                androidx.compose.ui.graphics.BcXKTU.MY3jR mY3jR11 = androidx.compose.ui.graphics.BcXKTU.Companion;
                Float fValueOf3 = Float.valueOf(0.0f);
                ANa7XE.MY3jR mY3jR12 = ANa7XE.aXYSYCVY;
                androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(jqavhRjljd6i3, androidx.compose.ui.graphics.BcXKTU.MY3jR.jAM6dcNA(mY3jR11, new Pair[]{TuplesKt.to(fValueOf3, ANa7XE.rjljd6i(mY3jR12.ivfTYNl())), TuplesKt.to(Float.valueOf(0.5f), ANa7XE.rjljd6i(jZDWsfFRp3)), TuplesKt.to(Float.valueOf(1.0f), ANa7XE.rjljd6i(mY3jR12.ivfTYNl()))}, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), sFMiYaMK94T, 6);
                oZ7qYn(eImdmIyv(net.one97.paytm.passbook.Gyx10a.pb_spend_total_invested, sFMiYaMK94T, 0), i16, CPitRVD.ivfTYNl(bcXKTU3, mY3jR10, 1.0f, false, 2, null), true, sFMiYaMK94T, (i15 & 112) | 3072, 0);
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh3;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.IMpOqqn
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return AfGFIA.uTIfLNK0(i10, i11, jqavh4, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i15 |= 48;
        i16 = i11;
        i17 = i13 & 4;
        if (i17 != 0) {
            if ((i12 & 384) == 0) {
                jqavh2 = jqavh;
                if (sFMiYaMK94T.mTWLV(jqavh2)) {
                    i18 = 256;
                } else {
                    i18 = 128;
                }
                i15 |= i18;
            }
            if ((i15 & 147) == 146) {
                if (i17 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-355857830, i15, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.SpendReceivedInvestedRow (SpendTotalsCard.kt:130)");
                }
                androidx.compose.ui.JQAVH jqavhOZ7qYn4 = Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY4 = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 48);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn4);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR13 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR13.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY4, mY3jR13.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp4, mY3jR13.dUI84());
                function2AXYSYCVY = mY3jR13.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E4, mY3jR13.osx7Pl0E());
                BcXKTU bcXKTU4 = BcXKTU.eszJ2B0a;
                String strEImdmIyv4 = eImdmIyv(net.one97.paytm.passbook.Gyx10a.pb_spend_total_received, sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH.MY3jR mY3jR14 = androidx.compose.ui.JQAVH.eszJ2B0a;
                oZ7qYn(strEImdmIyv4, i14, CPitRVD.ivfTYNl(bcXKTU4, mY3jR14, 1.0f, false, 2, null), false, sFMiYaMK94T, (i15 << 3) & 112, 8);
                long jZDWsfFRp4 = IvVqPzQ.zDWsfFRp(4288716960L);
                androidx.compose.ui.JQAVH jqavhRjljd6i4 = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(mY3jR14, fxz8mb.GU39Hcg.qLLw0g(1)), fxz8mb.GU39Hcg.qLLw0g(28));
                androidx.compose.ui.graphics.BcXKTU.MY3jR mY3jR15 = androidx.compose.ui.graphics.BcXKTU.Companion;
                Float fValueOf4 = Float.valueOf(0.0f);
                ANa7XE.MY3jR mY3jR16 = ANa7XE.aXYSYCVY;
                androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(jqavhRjljd6i4, androidx.compose.ui.graphics.BcXKTU.MY3jR.jAM6dcNA(mY3jR15, new Pair[]{TuplesKt.to(fValueOf4, ANa7XE.rjljd6i(mY3jR16.ivfTYNl())), TuplesKt.to(Float.valueOf(0.5f), ANa7XE.rjljd6i(jZDWsfFRp4)), TuplesKt.to(Float.valueOf(1.0f), ANa7XE.rjljd6i(mY3jR16.ivfTYNl()))}, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), sFMiYaMK94T, 6);
                oZ7qYn(eImdmIyv(net.one97.paytm.passbook.Gyx10a.pb_spend_total_invested, sFMiYaMK94T, 0), i16, CPitRVD.ivfTYNl(bcXKTU4, mY3jR14, 1.0f, false, 2, null), true, sFMiYaMK94T, (i15 & 112) | 3072, 0);
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh3;
            } else {
                if (i17 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-355857830, i15, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.SpendReceivedInvestedRow (SpendTotalsCard.kt:130)");
                }
                androidx.compose.ui.JQAVH jqavhOZ7qYn5 = Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY5 = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 48);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn5);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR17 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR17.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY5, mY3jR17.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR17.dUI84());
                function2AXYSYCVY = mY3jR17.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR17.osx7Pl0E());
                BcXKTU bcXKTU5 = BcXKTU.eszJ2B0a;
                String strEImdmIyv5 = eImdmIyv(net.one97.paytm.passbook.Gyx10a.pb_spend_total_received, sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH.MY3jR mY3jR18 = androidx.compose.ui.JQAVH.eszJ2B0a;
                oZ7qYn(strEImdmIyv5, i14, CPitRVD.ivfTYNl(bcXKTU5, mY3jR18, 1.0f, false, 2, null), false, sFMiYaMK94T, (i15 << 3) & 112, 8);
                long jZDWsfFRp5 = IvVqPzQ.zDWsfFRp(4288716960L);
                androidx.compose.ui.JQAVH jqavhRjljd6i5 = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(mY3jR18, fxz8mb.GU39Hcg.qLLw0g(1)), fxz8mb.GU39Hcg.qLLw0g(28));
                androidx.compose.ui.graphics.BcXKTU.MY3jR mY3jR19 = androidx.compose.ui.graphics.BcXKTU.Companion;
                Float fValueOf5 = Float.valueOf(0.0f);
                ANa7XE.MY3jR mY3jR110 = ANa7XE.aXYSYCVY;
                androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(jqavhRjljd6i5, androidx.compose.ui.graphics.BcXKTU.MY3jR.jAM6dcNA(mY3jR19, new Pair[]{TuplesKt.to(fValueOf5, ANa7XE.rjljd6i(mY3jR110.ivfTYNl())), TuplesKt.to(Float.valueOf(0.5f), ANa7XE.rjljd6i(jZDWsfFRp5)), TuplesKt.to(Float.valueOf(1.0f), ANa7XE.rjljd6i(mY3jR110.ivfTYNl()))}, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), sFMiYaMK94T, 6);
                oZ7qYn(eImdmIyv(net.one97.paytm.passbook.Gyx10a.pb_spend_total_invested, sFMiYaMK94T, 0), i16, CPitRVD.ivfTYNl(bcXKTU5, mY3jR18, 1.0f, false, 2, null), true, sFMiYaMK94T, (i15 & 112) | 3072, 0);
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh3;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.IMpOqqn
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return AfGFIA.uTIfLNK0(i10, i11, jqavh4, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i15 |= 384;
        jqavh2 = jqavh;
        if ((i15 & 147) == 146) {
            if (i17 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-355857830, i15, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.SpendReceivedInvestedRow (SpendTotalsCard.kt:130)");
            }
            androidx.compose.ui.JQAVH jqavhOZ7qYn6 = Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY6 = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 48);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn6);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR111 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR111.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY6, mY3jR111.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp6, mY3jR111.dUI84());
            function2AXYSYCVY = mY3jR111.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E6, mY3jR111.osx7Pl0E());
            BcXKTU bcXKTU6 = BcXKTU.eszJ2B0a;
            String strEImdmIyv6 = eImdmIyv(net.one97.paytm.passbook.Gyx10a.pb_spend_total_received, sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH.MY3jR mY3jR112 = androidx.compose.ui.JQAVH.eszJ2B0a;
            oZ7qYn(strEImdmIyv6, i14, CPitRVD.ivfTYNl(bcXKTU6, mY3jR112, 1.0f, false, 2, null), false, sFMiYaMK94T, (i15 << 3) & 112, 8);
            long jZDWsfFRp6 = IvVqPzQ.zDWsfFRp(4288716960L);
            androidx.compose.ui.JQAVH jqavhRjljd6i6 = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(mY3jR112, fxz8mb.GU39Hcg.qLLw0g(1)), fxz8mb.GU39Hcg.qLLw0g(28));
            androidx.compose.ui.graphics.BcXKTU.MY3jR mY3jR113 = androidx.compose.ui.graphics.BcXKTU.Companion;
            Float fValueOf6 = Float.valueOf(0.0f);
            ANa7XE.MY3jR mY3jR114 = ANa7XE.aXYSYCVY;
            androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(jqavhRjljd6i6, androidx.compose.ui.graphics.BcXKTU.MY3jR.jAM6dcNA(mY3jR113, new Pair[]{TuplesKt.to(fValueOf6, ANa7XE.rjljd6i(mY3jR114.ivfTYNl())), TuplesKt.to(Float.valueOf(0.5f), ANa7XE.rjljd6i(jZDWsfFRp6)), TuplesKt.to(Float.valueOf(1.0f), ANa7XE.rjljd6i(mY3jR114.ivfTYNl()))}, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), sFMiYaMK94T, 6);
            oZ7qYn(eImdmIyv(net.one97.paytm.passbook.Gyx10a.pb_spend_total_invested, sFMiYaMK94T, 0), i16, CPitRVD.ivfTYNl(bcXKTU6, mY3jR112, 1.0f, false, 2, null), true, sFMiYaMK94T, (i15 & 112) | 3072, 0);
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh3;
        } else {
            if (i17 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-355857830, i15, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.SpendReceivedInvestedRow (SpendTotalsCard.kt:130)");
            }
            androidx.compose.ui.JQAVH jqavhOZ7qYn7 = Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY7 = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 48);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn7);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR115 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR115.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY7, mY3jR115.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp7, mY3jR115.dUI84());
            function2AXYSYCVY = mY3jR115.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E7, mY3jR115.osx7Pl0E());
            BcXKTU bcXKTU7 = BcXKTU.eszJ2B0a;
            String strEImdmIyv7 = eImdmIyv(net.one97.paytm.passbook.Gyx10a.pb_spend_total_received, sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH.MY3jR mY3jR116 = androidx.compose.ui.JQAVH.eszJ2B0a;
            oZ7qYn(strEImdmIyv7, i14, CPitRVD.ivfTYNl(bcXKTU7, mY3jR116, 1.0f, false, 2, null), false, sFMiYaMK94T, (i15 << 3) & 112, 8);
            long jZDWsfFRp7 = IvVqPzQ.zDWsfFRp(4288716960L);
            androidx.compose.ui.JQAVH jqavhRjljd6i7 = Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(mY3jR116, fxz8mb.GU39Hcg.qLLw0g(1)), fxz8mb.GU39Hcg.qLLw0g(28));
            androidx.compose.ui.graphics.BcXKTU.MY3jR mY3jR117 = androidx.compose.ui.graphics.BcXKTU.Companion;
            Float fValueOf7 = Float.valueOf(0.0f);
            ANa7XE.MY3jR mY3jR118 = ANa7XE.aXYSYCVY;
            androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(jqavhRjljd6i7, androidx.compose.ui.graphics.BcXKTU.MY3jR.jAM6dcNA(mY3jR117, new Pair[]{TuplesKt.to(fValueOf7, ANa7XE.rjljd6i(mY3jR118.ivfTYNl())), TuplesKt.to(Float.valueOf(0.5f), ANa7XE.rjljd6i(jZDWsfFRp7)), TuplesKt.to(Float.valueOf(1.0f), ANa7XE.rjljd6i(mY3jR118.ivfTYNl()))}, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), sFMiYaMK94T, 6);
            oZ7qYn(eImdmIyv(net.one97.paytm.passbook.Gyx10a.pb_spend_total_invested, sFMiYaMK94T, 0), i16, CPitRVD.ivfTYNl(bcXKTU7, mY3jR116, 1.0f, false, 2, null), true, sFMiYaMK94T, (i15 & 112) | 3072, 0);
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh3;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.IMpOqqn
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AfGFIA.uTIfLNK0(i10, i11, jqavh4, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit qLLw0g(int i10, Function0 function0, androidx.compose.ui.JQAVH jqavh, boolean z10, int i11, int i12, androidx.compose.runtime.SFMiYa sFMiYa, int i13) {
        zPJpxWz(i10, function0, jqavh, z10, sFMiYa, FOuNY.eszJ2B0a(i11 | 1), i12);
        return Unit.INSTANCE;
    }

    public static final Unit rJCQt16() {
        return Unit.INSTANCE;
    }

    public static final Unit rjljd6i(String str, int i10, androidx.compose.ui.JQAVH jqavh, boolean z10, int i11, int i12, androidx.compose.runtime.SFMiYa sFMiYa, int i13) {
        oZ7qYn(str, i10, jqavh, z10, sFMiYa, FOuNY.eszJ2B0a(i11 | 1), i12);
        return Unit.INSTANCE;
    }

    public static final void rtsRj(FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    public static final String sMxPLer(int i10) {
        String str = eszJ2B0a.format(Integer.valueOf(i10));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static final Unit uTIfLNK0(int i10, int i11, androidx.compose.ui.JQAVH jqavh, int i12, int i13, androidx.compose.runtime.SFMiYa sFMiYa, int i14) {
        q1ORKN(i10, i11, jqavh, sFMiYa, FOuNY.eszJ2B0a(i12 | 1), i13);
        return Unit.INSTANCE;
    }

    public static final void uYRSwDm(androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        final androidx.compose.ui.JQAVH jqavh3;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1032186831);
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
            jqavh3 = jqavh2;
        } else {
            jqavh3 = i13 != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh2;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1032186831, i12, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.SpendSectionDivider (SpendTotalsCard.kt:169)");
            }
            long jZDWsfFRp = IvVqPzQ.zDWsfFRp(4288716960L);
            androidx.compose.ui.JQAVH jqavhRjljd6i = Wg91SLQ.rjljd6i(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(1));
            androidx.compose.ui.graphics.BcXKTU.MY3jR mY3jR = androidx.compose.ui.graphics.BcXKTU.Companion;
            Float fValueOf = Float.valueOf(0.0f);
            ANa7XE.MY3jR mY3jR2 = ANa7XE.aXYSYCVY;
            androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(jqavhRjljd6i, androidx.compose.ui.graphics.BcXKTU.MY3jR.zDWsfFRp(mY3jR, new Pair[]{TuplesKt.to(fValueOf, ANa7XE.rjljd6i(mY3jR2.ivfTYNl())), TuplesKt.to(Float.valueOf(0.5f), ANa7XE.rjljd6i(jZDWsfFRp)), TuplesKt.to(Float.valueOf(1.0f), ANa7XE.rjljd6i(mY3jR2.ivfTYNl()))}, 0.0f, 0.0f, 0, 14, null), null, 0.0f, 6, null), sFMiYaMK94T, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.ZKBAd
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AfGFIA.yxejkub(jqavh3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit yxejkub(androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        uYRSwDm(jqavh, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x006b  */
    /* JADX WARN: Code duplicated, block: B:38:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x0074  */
    /* JADX WARN: Code duplicated, block: B:42:0x007c  */
    /* JADX WARN: Code duplicated, block: B:43:0x007f  */
    /* JADX WARN: Code duplicated, block: B:47:0x0088  */
    /* JADX WARN: Code duplicated, block: B:51:0x0098 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x009a  */
    /* JADX WARN: Code duplicated, block: B:53:0x009d  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:56:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:62:0x00da  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:69:0x0109  */
    /* JADX WARN: Code duplicated, block: B:71:0x0117  */
    /* JADX WARN: Code duplicated, block: B:74:0x0177  */
    /* JADX WARN: Code duplicated, block: B:75:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:78:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:82:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:84:? A[RETURN, SYNTHETIC] */
    public static final void zPJpxWz(final int i10, final Function0 onEdit, androidx.compose.ui.JQAVH jqavh, boolean z10, androidx.compose.runtime.SFMiYa sFMiYa, final int i11, final int i12) {
        int i13;
        int i14;
        androidx.compose.ui.JQAVH jqavh2;
        int i15;
        boolean z11;
        int i16;
        androidx.compose.ui.JQAVH jqavh3;
        boolean z12;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        androidx.compose.ui.JQAVH jqavh4;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final boolean z13;
        final androidx.compose.ui.JQAVH jqavh5;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(onEdit, "onEdit");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1965610431);
        if ((i12 & 1) != 0) {
            i14 = i11 | 6;
            i13 = i10;
        } else if ((i11 & 6) == 0) {
            i13 = i10;
            i14 = (sFMiYaMK94T.n84TFkA9(i13) ? 4 : 2) | i11;
        } else {
            i13 = i10;
            i14 = i11;
        }
        if ((i12 & 2) != 0) {
            i14 |= 48;
        } else if ((i11 & 48) == 0) {
            i14 |= sFMiYaMK94T.aNB31q(onEdit) ? 32 : 16;
        }
        int i17 = i12 & 4;
        if (i17 == 0) {
            if ((i11 & 384) == 0) {
                jqavh2 = jqavh;
                i14 |= sFMiYaMK94T.mTWLV(jqavh2) ? 256 : 128;
            }
            i15 = i12 & 8;
            if (i15 != 0) {
                if ((i11 & 3072) == 0) {
                    z11 = z10;
                    if (sFMiYaMK94T.rtsRj(z11)) {
                        i16 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i16 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i14 |= i16;
                }
                if ((i14 & 1171) == 1170 || !sFMiYaMK94T.aXYSYCVY()) {
                    if (i17 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i15 != 0) {
                        z12 = true;
                    } else {
                        z12 = z11;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1965610431, i14, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.SpendLimitSubtitle (SpendTotalsCard.kt:103)");
                    }
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 48);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR.eszJ2B0a();
                    if (sFMiYaMK94T.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYaMK94T.rjljd6i();
                    if (sFMiYaMK94T.eImdmIyv()) {
                        sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                    } else {
                        sFMiYaMK94T.ivfTYNl();
                    }
                    sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
                    function2AXYSYCVY = mY3jR.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
                    BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
                    HTDmd.aXYSYCVY(yse280u.JQAVH.eLbhX59K(net.one97.paytm.passbook.Gyx10a.pb_spend_of_limit, new Object[]{c1pvtY(i13)}, sFMiYaMK94T, 0), null, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYaMK94T, 0), fxz8mb.XR9Xco.rjljd6i(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, 3072, 0, 131058);
                    sFMiYaMK94T.rJCQt16(148142673);
                    if (z12) {
                        jqavh4 = jqavh3;
                        sFMiYa2 = sFMiYaMK94T;
                        HTDmd.aXYSYCVY(eImdmIyv(net.one97.paytm.passbook.Gyx10a.pb_tag_detail_edit, sFMiYaMK94T, 0), androidx.compose.foundation.SFMiYa.zDWsfFRp(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(6), 0.0f, 0.0f, 0.0f, 14, null), false, null, null, onEdit, 7, null), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textPrimaryMedium, sFMiYaMK94T, 0), fxz8mb.XR9Xco.rjljd6i(14), null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa2, 199680, 0, 131024);
                    } else {
                        jqavh4 = jqavh3;
                        sFMiYa2 = sFMiYaMK94T;
                    }
                    sFMiYa2.uYRSwDm();
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    z13 = z12;
                    jqavh5 = jqavh4;
                } else {
                    sFMiYaMK94T.qLLw0g();
                    jqavh5 = jqavh2;
                    sFMiYa2 = sFMiYaMK94T;
                    z13 = z11;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.GMtmhHQ
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return AfGFIA.qLLw0g(i10, onEdit, jqavh5, z13, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i14 |= 3072;
            z11 = z10;
            if ((i14 & 1171) == 1170) {
                if (i17 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i15 != 0) {
                    z12 = true;
                } else {
                    z12 = z11;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1965610431, i14, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.SpendLimitSubtitle (SpendTotalsCard.kt:103)");
                }
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 48);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR2.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY2, mY3jR2.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp2, mY3jR2.dUI84());
                function2AXYSYCVY = mY3jR2.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR2.osx7Pl0E());
                BcXKTU bcXKTU2 = BcXKTU.eszJ2B0a;
                HTDmd.aXYSYCVY(yse280u.JQAVH.eLbhX59K(net.one97.paytm.passbook.Gyx10a.pb_spend_of_limit, new Object[]{c1pvtY(i13)}, sFMiYaMK94T, 0), null, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYaMK94T, 0), fxz8mb.XR9Xco.rjljd6i(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, 3072, 0, 131058);
                sFMiYaMK94T.rJCQt16(148142673);
                if (z12) {
                    jqavh4 = jqavh3;
                    sFMiYa2 = sFMiYaMK94T;
                    HTDmd.aXYSYCVY(eImdmIyv(net.one97.paytm.passbook.Gyx10a.pb_tag_detail_edit, sFMiYaMK94T, 0), androidx.compose.foundation.SFMiYa.zDWsfFRp(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(6), 0.0f, 0.0f, 0.0f, 14, null), false, null, null, onEdit, 7, null), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textPrimaryMedium, sFMiYaMK94T, 0), fxz8mb.XR9Xco.rjljd6i(14), null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa2, 199680, 0, 131024);
                } else {
                    jqavh4 = jqavh3;
                    sFMiYa2 = sFMiYaMK94T;
                }
                sFMiYa2.uYRSwDm();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                z13 = z12;
                jqavh5 = jqavh4;
            } else {
                if (i17 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i15 != 0) {
                    z12 = true;
                } else {
                    z12 = z11;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1965610431, i14, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.SpendLimitSubtitle (SpendTotalsCard.kt:103)");
                }
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY3 = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 48);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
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
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY3, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR3.dUI84());
                function2AXYSYCVY = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR3.osx7Pl0E());
                BcXKTU bcXKTU3 = BcXKTU.eszJ2B0a;
                HTDmd.aXYSYCVY(yse280u.JQAVH.eLbhX59K(net.one97.paytm.passbook.Gyx10a.pb_spend_of_limit, new Object[]{c1pvtY(i13)}, sFMiYaMK94T, 0), null, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYaMK94T, 0), fxz8mb.XR9Xco.rjljd6i(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, 3072, 0, 131058);
                sFMiYaMK94T.rJCQt16(148142673);
                if (z12) {
                    jqavh4 = jqavh3;
                    sFMiYa2 = sFMiYaMK94T;
                    HTDmd.aXYSYCVY(eImdmIyv(net.one97.paytm.passbook.Gyx10a.pb_tag_detail_edit, sFMiYaMK94T, 0), androidx.compose.foundation.SFMiYa.zDWsfFRp(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(6), 0.0f, 0.0f, 0.0f, 14, null), false, null, null, onEdit, 7, null), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textPrimaryMedium, sFMiYaMK94T, 0), fxz8mb.XR9Xco.rjljd6i(14), null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa2, 199680, 0, 131024);
                } else {
                    jqavh4 = jqavh3;
                    sFMiYa2 = sFMiYaMK94T;
                }
                sFMiYa2.uYRSwDm();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                z13 = z12;
                jqavh5 = jqavh4;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.GMtmhHQ
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return AfGFIA.qLLw0g(i10, onEdit, jqavh5, z13, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i14 |= 384;
        jqavh2 = jqavh;
        i15 = i12 & 8;
        if (i15 != 0) {
            if ((i11 & 3072) == 0) {
                z11 = z10;
                if (sFMiYaMK94T.rtsRj(z11)) {
                    i16 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i16 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i14 |= i16;
            }
            if ((i14 & 1171) == 1170) {
                if (i17 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i15 != 0) {
                    z12 = true;
                } else {
                    z12 = z11;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1965610431, i14, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.SpendLimitSubtitle (SpendTotalsCard.kt:103)");
                }
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY4 = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 48);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR4 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR4.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY4, mY3jR4.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp4, mY3jR4.dUI84());
                function2AXYSYCVY = mY3jR4.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E4, mY3jR4.osx7Pl0E());
                BcXKTU bcXKTU4 = BcXKTU.eszJ2B0a;
                HTDmd.aXYSYCVY(yse280u.JQAVH.eLbhX59K(net.one97.paytm.passbook.Gyx10a.pb_spend_of_limit, new Object[]{c1pvtY(i13)}, sFMiYaMK94T, 0), null, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYaMK94T, 0), fxz8mb.XR9Xco.rjljd6i(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, 3072, 0, 131058);
                sFMiYaMK94T.rJCQt16(148142673);
                if (z12) {
                    jqavh4 = jqavh3;
                    sFMiYa2 = sFMiYaMK94T;
                    HTDmd.aXYSYCVY(eImdmIyv(net.one97.paytm.passbook.Gyx10a.pb_tag_detail_edit, sFMiYaMK94T, 0), androidx.compose.foundation.SFMiYa.zDWsfFRp(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(6), 0.0f, 0.0f, 0.0f, 14, null), false, null, null, onEdit, 7, null), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textPrimaryMedium, sFMiYaMK94T, 0), fxz8mb.XR9Xco.rjljd6i(14), null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa2, 199680, 0, 131024);
                } else {
                    jqavh4 = jqavh3;
                    sFMiYa2 = sFMiYaMK94T;
                }
                sFMiYa2.uYRSwDm();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                z13 = z12;
                jqavh5 = jqavh4;
            } else {
                if (i17 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i15 != 0) {
                    z12 = true;
                } else {
                    z12 = z11;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1965610431, i14, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.SpendLimitSubtitle (SpendTotalsCard.kt:103)");
                }
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY5 = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 48);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR5 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR5.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY5, mY3jR5.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR5.dUI84());
                function2AXYSYCVY = mY3jR5.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR5.osx7Pl0E());
                BcXKTU bcXKTU5 = BcXKTU.eszJ2B0a;
                HTDmd.aXYSYCVY(yse280u.JQAVH.eLbhX59K(net.one97.paytm.passbook.Gyx10a.pb_spend_of_limit, new Object[]{c1pvtY(i13)}, sFMiYaMK94T, 0), null, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYaMK94T, 0), fxz8mb.XR9Xco.rjljd6i(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, 3072, 0, 131058);
                sFMiYaMK94T.rJCQt16(148142673);
                if (z12) {
                    jqavh4 = jqavh3;
                    sFMiYa2 = sFMiYaMK94T;
                    HTDmd.aXYSYCVY(eImdmIyv(net.one97.paytm.passbook.Gyx10a.pb_tag_detail_edit, sFMiYaMK94T, 0), androidx.compose.foundation.SFMiYa.zDWsfFRp(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(6), 0.0f, 0.0f, 0.0f, 14, null), false, null, null, onEdit, 7, null), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textPrimaryMedium, sFMiYaMK94T, 0), fxz8mb.XR9Xco.rjljd6i(14), null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa2, 199680, 0, 131024);
                } else {
                    jqavh4 = jqavh3;
                    sFMiYa2 = sFMiYaMK94T;
                }
                sFMiYa2.uYRSwDm();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                z13 = z12;
                jqavh5 = jqavh4;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.GMtmhHQ
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return AfGFIA.qLLw0g(i10, onEdit, jqavh5, z13, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i14 |= 3072;
        z11 = z10;
        if ((i14 & 1171) == 1170) {
            if (i17 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i15 != 0) {
                z12 = true;
            } else {
                z12 = z11;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1965610431, i14, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.SpendLimitSubtitle (SpendTotalsCard.kt:103)");
            }
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY6 = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 48);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR6 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR6.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY6, mY3jR6.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp6, mY3jR6.dUI84());
            function2AXYSYCVY = mY3jR6.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E6, mY3jR6.osx7Pl0E());
            BcXKTU bcXKTU6 = BcXKTU.eszJ2B0a;
            HTDmd.aXYSYCVY(yse280u.JQAVH.eLbhX59K(net.one97.paytm.passbook.Gyx10a.pb_spend_of_limit, new Object[]{c1pvtY(i13)}, sFMiYaMK94T, 0), null, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYaMK94T, 0), fxz8mb.XR9Xco.rjljd6i(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, 3072, 0, 131058);
            sFMiYaMK94T.rJCQt16(148142673);
            if (z12) {
                jqavh4 = jqavh3;
                sFMiYa2 = sFMiYaMK94T;
                HTDmd.aXYSYCVY(eImdmIyv(net.one97.paytm.passbook.Gyx10a.pb_tag_detail_edit, sFMiYaMK94T, 0), androidx.compose.foundation.SFMiYa.zDWsfFRp(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(6), 0.0f, 0.0f, 0.0f, 14, null), false, null, null, onEdit, 7, null), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textPrimaryMedium, sFMiYaMK94T, 0), fxz8mb.XR9Xco.rjljd6i(14), null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa2, 199680, 0, 131024);
            } else {
                jqavh4 = jqavh3;
                sFMiYa2 = sFMiYaMK94T;
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            z13 = z12;
            jqavh5 = jqavh4;
        } else {
            if (i17 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i15 != 0) {
                z12 = true;
            } else {
                z12 = z11;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1965610431, i14, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.component.SpendLimitSubtitle (SpendTotalsCard.kt:103)");
            }
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY7 = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 48);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR7 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR7.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY7, mY3jR7.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp7, mY3jR7.dUI84());
            function2AXYSYCVY = mY3jR7.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E7, mY3jR7.osx7Pl0E());
            BcXKTU bcXKTU7 = BcXKTU.eszJ2B0a;
            HTDmd.aXYSYCVY(yse280u.JQAVH.eLbhX59K(net.one97.paytm.passbook.Gyx10a.pb_spend_of_limit, new Object[]{c1pvtY(i13)}, sFMiYaMK94T, 0), null, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textNeutralStrong, sFMiYaMK94T, 0), fxz8mb.XR9Xco.rjljd6i(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYaMK94T, 3072, 0, 131058);
            sFMiYaMK94T.rJCQt16(148142673);
            if (z12) {
                jqavh4 = jqavh3;
                sFMiYa2 = sFMiYaMK94T;
                HTDmd.aXYSYCVY(eImdmIyv(net.one97.paytm.passbook.Gyx10a.pb_tag_detail_edit, sFMiYaMK94T, 0), androidx.compose.foundation.SFMiYa.zDWsfFRp(Db8eU7XV.uYRSwDm(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(6), 0.0f, 0.0f, 0.0f, 14, null), false, null, null, onEdit, 7, null), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.textPrimaryMedium, sFMiYaMK94T, 0), fxz8mb.XR9Xco.rjljd6i(14), null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.oZ7qYn(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa2, 199680, 0, 131024);
            } else {
                jqavh4 = jqavh3;
                sFMiYa2 = sFMiYaMK94T;
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            z13 = z12;
            jqavh5 = jqavh4;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.component.GMtmhHQ
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AfGFIA.qLLw0g(i10, onEdit, jqavh5, z13, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
