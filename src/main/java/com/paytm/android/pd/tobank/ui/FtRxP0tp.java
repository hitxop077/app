package com.paytm.android.pd.tobank.ui;

import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.platform.S9Hj6Bxi;
import com.google.android.exoplayer2.OTtpwH;
import com.paytm.network.utils.RedirectTrail;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class FtRxP0tp {
    public static final Unit aNB31q(Function2 function2, int i10, p158f4.AAnYcst it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        function2.invoke(Integer.valueOf(i10), it2);
        return Unit.INSTANCE;
    }

    public static final com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR akPTh9t(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return it2.e13FQ6(true).asrpyB(false);
    }

    public static final Unit baBvqf(androidx.compose.ui.JQAVH jqavh, String str, String str2, String str3, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        htsFy(jqavh, str, str2, str3, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit bzHsCEa(androidx.compose.ui.JQAVH jqavh, Function0 function0, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        hOK23P5(jqavh, function0, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR ceTXybVl(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return it2.e13FQ6(true).asrpyB(false);
    }

    public static final Unit d3penA(Function1 function1, p158f4.AAnYcst aAnYcst) {
        function1.invoke(aAnYcst);
        return Unit.INSTANCE;
    }

    public static final Unit dhljW(String str, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
        return Unit.INSTANCE;
    }

    public static final Unit egsKh(p158f4.AAnYcst aAnYcst, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, aAnYcst.zDWsfFRp());
        return Unit.INSTANCE;
    }

    public static final Unit f4bPf(Function1 function1, p158f4.AAnYcst aAnYcst) {
        function1.invoke(aAnYcst);
        return Unit.INSTANCE;
    }

    public static final Unit fIz14cTt(Function2 function2, int i10, p158f4.AAnYcst it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        function2.invoke(Integer.valueOf(i10), it2);
        return Unit.INSTANCE;
    }

    public static final androidx.compose.ui.JQAVH fk0tr(final Function1 function1, final p158f4.AAnYcst aAnYcst, androidx.compose.ui.JQAVH conditional) {
        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
        return com.paytm.android.pd.common.compose.RkdvoZ.zDWsfFRp(conditional, false, new Function0() { // from class: com.paytm.android.pd.tobank.ui.RNKsLmd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FtRxP0tp.z3luKc(function1, aAnYcst);
            }
        }, 1, null);
    }

    public static final void gA0EO(final p158f4.AAnYcst aAnYcst, final boolean z10, final String str, androidx.compose.ui.JQAVH jqavh, final Function1 function1, final Function1 function2, final Function1 function3, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        int i13;
        androidx.compose.ui.JQAVH jqavh2;
        final androidx.compose.ui.JQAVH jqavh3;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-766265581);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = i10 | (sFMiYaMK94T.mTWLV(aAnYcst) ? 4 : 2);
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.rtsRj(z10) ? 32 : 16;
        }
        int i14 = i12;
        if ((i11 & 4) != 0) {
            i14 |= 384;
        } else if ((i10 & 384) == 0) {
            i14 |= sFMiYaMK94T.mTWLV(str) ? 256 : 128;
        }
        int i15 = i11 & 8;
        if (i15 != 0) {
            i14 |= 3072;
            jqavh2 = jqavh;
            i13 = 16;
        } else {
            i13 = 16;
            if ((i10 & 3072) == 0) {
                jqavh2 = jqavh;
                i14 |= sFMiYaMK94T.mTWLV(jqavh2) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
            } else {
                jqavh2 = jqavh;
            }
        }
        if ((i11 & 16) != 0) {
            i14 |= 24576;
        } else if ((i10 & 24576) == 0) {
            i14 |= sFMiYaMK94T.aNB31q(function1) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((i11 & 32) != 0) {
            i14 |= 196608;
        } else if ((i10 & 196608) == 0) {
            i14 |= sFMiYaMK94T.aNB31q(function2) ? 131072 : 65536;
        }
        if ((i11 & 64) != 0) {
            i14 |= 1572864;
        } else if ((i10 & 1572864) == 0) {
            i14 |= sFMiYaMK94T.aNB31q(function3) ? 1048576 : 524288;
        }
        if ((599187 & i14) == 599186 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            jqavh3 = jqavh2;
        } else {
            androidx.compose.ui.JQAVH jqavh4 = i15 != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh2;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-766265581, i14, -1, "com.paytm.android.pd.tobank.ui.LinkedInstrument (RoundedCornerMenuItem.kt:400)");
            }
            boolean zQLLw0g = aAnYcst.qLLw0g();
            androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(jqavh4, null, false, 3, null), 0.0f, 1, null);
            boolean z11 = !zQLLw0g;
            sFMiYaMK94T.rJCQt16(-185081048);
            int i16 = i14 & 14;
            boolean z12 = (i16 == 4) | ((3670016 & i14) == 1048576);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (z12 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: com.paytm.android.pd.tobank.ui.ECK8f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FtRxP0tp.fk0tr(function3, aAnYcst, (androidx.compose.ui.JQAVH) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = C3.MY3jR.eszJ2B0a(jqavhOZ7qYn, z11, (Function1) objSgXstV);
            sFMiYaMK94T.rJCQt16(-185075304);
            boolean z13 = i16 == 4;
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z13 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: com.paytm.android.pd.tobank.ui.ZTkvew3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FtRxP0tp.egsKh(aAnYcst, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhEszJ2B0a, true, (Function1) objSgXstV2);
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = n1vNRFSd.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, mY3jR.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhELbhX59K);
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
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH.MY3jR mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn2 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(mY3jR3, null, false, 3, null), 0.0f, 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.ivfTYNl(), mY3jR.rjljd6i(), sFMiYaMK94T, 54);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn2);
            Function0 function0EszJ2B0a2 = mY3jR2.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR2.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            float f10 = i13;
            String str2 = "";
            androidx.compose.ui.JQAVH jqavhQ1ORKN = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, mY3jR3, 0.9f, false, 2, null), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 2, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR.rjljd6i(), sFMiYaMK94T, 54);
            int iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQ1ORKN);
            Function0 function0EszJ2B0a3 = mY3jR2.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdAXYSYCVY2, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR2.dUI84());
            Function2 function2AXYSYCVY3 = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR2.osx7Pl0E());
            androidx.compose.ui.JQAVH jqavhELbhX59K2 = bcXKTU.eLbhX59K(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(5), 0.0f, 2, null), mY3jR.rjljd6i());
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR.yxejkub(), false);
            int iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhELbhX59K2);
            Function0 function0EszJ2B0a4 = mY3jR2.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a4 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdOZ7qYn, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp4, mY3jR2.dUI84());
            Function2 function2AXYSYCVY4 = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a4.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a4.sgXstV(), Integer.valueOf(iEszJ2B0a4))) {
                sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E4, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            com.paytm.utility.imagelib.compose.HicDZW hicDZW = com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a;
            String strDUI84 = aAnYcst.dUI84();
            String str3 = strDUI84 == null ? str2 : strDUI84;
            androidx.compose.ui.JQAVH jqavhDUI84 = bv3FS.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(6)), fxz8mb.GU39Hcg.qLLw0g(20)), mY3jR.ivfTYNl());
            sFMiYaMK94T.rJCQt16(521636736);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR4 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV3 == mY3jR4.eszJ2B0a()) {
                objSgXstV3 = new Function1() { // from class: com.paytm.android.pd.tobank.ui.ZQB7k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FtRxP0tp.ceTXybVl((com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            Function1 function4 = (Function1) objSgXstV3;
            sFMiYaMK94T.uYRSwDm();
            MY3jR mY3jR5 = MY3jR.eszJ2B0a;
            Function3 function3ZDWsfFRp = mY3jR5.zDWsfFRp();
            Function3 function3IvfTYNl = mY3jR5.ivfTYNl();
            int i17 = com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY;
            hicDZW.oZ7qYn(str3, null, function4, "", jqavhDUI84, function3ZDWsfFRp, function3IvfTYNl, null, null, 0.0f, null, null, sFMiYaMK94T, 1772928, i17 << 6, 3970);
            sFMiYaMK94T.dUI84();
            androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, mY3jR3, 0.9f, false, 2, null);
            float f11 = 12;
            float f12 = 8;
            androidx.compose.ui.JQAVH jqavhUTIfLNK0 = androidx.compose.foundation.layout.Db8eU7XV.uTIfLNK0(jqavhIvfTYNl, fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(f12), fxz8mb.GU39Hcg.qLLw0g(11));
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.aXYSYCVY(), mY3jR.qLLw0g(), sFMiYaMK94T, 54);
            int iEszJ2B0a5 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUTIfLNK0);
            Function0 function0EszJ2B0a5 = mY3jR2.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a5);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a5 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, uvR31TdEszJ2B0a2, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, rkdvoZZDWsfFRp5, mY3jR2.dUI84());
            Function2 function2AXYSYCVY5 = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a5.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a5.sgXstV(), Integer.valueOf(iEszJ2B0a5))) {
                sFMiYaEszJ2B0a5.z3luKc(Integer.valueOf(iEszJ2B0a5));
                sFMiYaEszJ2B0a5.eLbhX59K(Integer.valueOf(iEszJ2B0a5), function2AXYSYCVY5);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, jqavhOsx7Pl0E5, mY3jR2.osx7Pl0E());
            String strZDWsfFRp = aAnYcst.zDWsfFRp();
            androidx.compose.ui.text.ZTkvew3 zTkvew3ELbhX59K = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K();
            int i18 = Kc.AAnYcst.textNeutralStrong;
            long jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(com.paytm.android.pd.tomobile.W7Cnq5.ivfTYNl(i18, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
            fxz8mb.H8UuVVi.MY3jR mY3jR6 = fxz8mb.H8UuVVi.aXYSYCVY;
            androidx.compose.material.HTDmd.aXYSYCVY(strZDWsfFRp, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3ELbhX59K, jEszJ2B0a, 0L, null, null, null, null, null, fxz8mb.XR9Xco.eszJ2B0a(0.0f, mY3jR6.aXYSYCVY()), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777086, null), sFMiYaMK94T, 0, 0, 65534);
            if (aAnYcst.rjljd6i()) {
                sFMiYaMK94T.rJCQt16(-1007515018);
                AfGFIA.rjljd6i(null, null, ((Boolean) sFMiYaMK94T.gA0EO(IMpOqqn.ivfTYNl())).booleanValue() ? "paytm_loader_inverse.lottie" : "paytm_loader_brand.lottie", false, false, 0, false, IntCompanionObject.MAX_VALUE, androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR3, 0.0f, fxz8mb.GU39Hcg.qLLw0g(7), 0.0f, 0.0f, 13, null), fxz8mb.GU39Hcg.qLLw0g(60), fxz8mb.GU39Hcg.qLLw0g(14)), sFMiYaMK94T, 113246208, 123);
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(-1006998372);
                if (aAnYcst.zPJpxWz()) {
                    sFMiYaMK94T.rJCQt16(-1006958785);
                    if (aAnYcst.osx7Pl0E() != null) {
                        sFMiYaMK94T.rJCQt16(-1006903884);
                        androidx.compose.material.HTDmd.aXYSYCVY(aAnYcst.osx7Pl0E(), androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR3, 0.0f, fxz8mb.GU39Hcg.qLLw0g(4), 0.0f, 0.0f, 13, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).oyaOvpOs(), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(i18, sFMiYaMK94T, 0), 0L, null, null, null, null, null, fxz8mb.XR9Xco.eszJ2B0a(-0.01f, mY3jR6.aXYSYCVY()), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777086, null), sFMiYaMK94T, 48, 0, 65532);
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        sFMiYaMK94T.rJCQt16(-1006308033);
                        String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_check_balance, sFMiYaMK94T, 0);
                        androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl = androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).n84TFkA9(), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.textPrimaryMedium, sFMiYaMK94T, 0), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null);
                        sFMiYaMK94T.rJCQt16(521742565);
                        boolean z14 = ((458752 & i14) == 131072) | (i16 == 4);
                        Object objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (z14 || objSgXstV4 == mY3jR4.eszJ2B0a()) {
                            objSgXstV4 = new Function0() { // from class: com.paytm.android.pd.tobank.ui.AL02fFI
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return FtRxP0tp.d3penA(function2, aAnYcst);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.material.HTDmd.aXYSYCVY(strAXYSYCVY, androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(com.paytm.android.pd.common.compose.RkdvoZ.oZ7qYn(mY3jR3, false, null, 0L, (Function0) objSgXstV4, 7, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(4), 0.0f, 0.0f, 13, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3IvfTYNl, sFMiYaMK94T, 0, 0, 65532);
                        sFMiYaMK94T.uYRSwDm();
                    }
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(-1005545061);
                    String strAXYSYCVY2 = yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_set_pin, sFMiYaMK94T, 0);
                    androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl2 = androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).n84TFkA9(), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.textPrimaryMedium, sFMiYaMK94T, 0), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null);
                    sFMiYaMK94T.rJCQt16(521766135);
                    boolean z15 = ((57344 & i14) == 16384) | (i16 == 4);
                    Object objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (z15 || objSgXstV5 == mY3jR4.eszJ2B0a()) {
                        objSgXstV5 = new Function0() { // from class: com.paytm.android.pd.tobank.ui.VX4rr
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FtRxP0tp.f4bPf(function1, aAnYcst);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.material.HTDmd.aXYSYCVY(strAXYSYCVY2, androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(com.paytm.android.pd.common.compose.RkdvoZ.oZ7qYn(mY3jR3, false, null, 0L, (Function0) objSgXstV5, 7, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(4), 0.0f, 0.0f, 13, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3IvfTYNl2, sFMiYaMK94T, 0, 0, 65532);
                    sFMiYaMK94T.uYRSwDm();
                }
                sFMiYaMK94T.uYRSwDm();
            }
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.rJCQt16(1569584193);
            if (!zQLLw0g) {
                str2 = str != null ? str : "";
                androidx.compose.ui.JQAVH jqavhELbhX59K3 = bcXKTU.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR3, 0.0f, fxz8mb.GU39Hcg.qLLw0g(14), 0.0f, 0.0f, 13, null), fxz8mb.GU39Hcg.qLLw0g(24)), mY3jR.q1ORKN());
                sFMiYaMK94T.rJCQt16(1569594465);
                Object objSgXstV6 = sFMiYaMK94T.sgXstV();
                if (objSgXstV6 == mY3jR4.eszJ2B0a()) {
                    objSgXstV6 = new Function1() { // from class: com.paytm.android.pd.tobank.ui.ZnYtB8l
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FtRxP0tp.myMyVU((com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                }
                sFMiYaMK94T.uYRSwDm();
                hicDZW.oZ7qYn(str2, null, (Function1) objSgXstV6, "", jqavhELbhX59K3, null, mY3jR5.osx7Pl0E(), null, null, 0.0f, null, null, sFMiYaMK94T, 1576320, i17 << 6, OTtpwH.ERROR_CODE_DECODER_QUERY_FAILED);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.rJCQt16(-1828408120);
            if (zQLLw0g) {
                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = mY3jR.rjljd6i();
                androidx.compose.ui.JQAVH jqavhZPJpxWz = androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Db8eU7XV.uTIfLNK0(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(72), fxz8mb.GU39Hcg.qLLw0g(0), fxz8mb.GU39Hcg.qLLw0g(22), fxz8mb.GU39Hcg.qLLw0g(15)), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.backgroundNoticeWeak, sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(24))), fxz8mb.GU39Hcg.qLLw0g(f12));
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY3 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYaMK94T, 48);
                int iEszJ2B0a6 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZPJpxWz);
                Function0 function0EszJ2B0a6 = mY3jR2.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a6);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a6 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a6, uvR31TdAXYSYCVY3, mY3jR2.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a6, rkdvoZZDWsfFRp6, mY3jR2.dUI84());
                Function2 function2AXYSYCVY6 = mY3jR2.aXYSYCVY();
                if (sFMiYaEszJ2B0a6.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a6.sgXstV(), Integer.valueOf(iEszJ2B0a6))) {
                    sFMiYaEszJ2B0a6.z3luKc(Integer.valueOf(iEszJ2B0a6));
                    sFMiYaEszJ2B0a6.eLbhX59K(Integer.valueOf(iEszJ2B0a6), function2AXYSYCVY6);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a6, jqavhOsx7Pl0E6, mY3jR2.osx7Pl0E());
                androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.pending_themed, sFMiYaMK94T, 0), null, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f10)), null, null, 0.0f, null, sFMiYaMK94T, 432, 120);
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(4)), sFMiYaMK94T, 6);
                androidx.compose.material.HTDmd.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_no_longer_receiving_funds, sFMiYaMK94T, 0), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(i18, sFMiYaMK94T, 0), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYaMK94T, 0, 0, 65534);
                sFMiYaMK94T.dUI84();
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-1828370683);
            if (!z10) {
                androidx.compose.material.LksRT6.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0), fxz8mb.GU39Hcg.qLLw0g(1), fxz8mb.GU39Hcg.qLLw0g(72), sFMiYaMK94T, 3462, 0);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh3 = jqavh4;
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tobank.ui.DrXCNOo9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FtRxP0tp.sgXstV(aAnYcst, z10, str, jqavh3, function1, function2, function3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit gOqrBax(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.INSTANCE;
    }

    public static final Unit gbFHS2(String str, String str2, String str3, String str4, boolean z10, androidx.compose.ui.JQAVH jqavh, List list, int i10, Function2 function2, Function2 function3, Function0 function0, Function2 function4, Function2 function5, int i11, int i12, int i13, androidx.compose.runtime.SFMiYa sFMiYa, int i14) {
        zlPyDfl(str, str2, str3, str4, z10, jqavh, list, i10, function2, function3, function0, function4, function5, sFMiYa, FOuNY.eszJ2B0a(i11 | 1), FOuNY.eszJ2B0a(i12), i13);
        return Unit.INSTANCE;
    }

    public static final void hOK23P5(androidx.compose.ui.JQAVH jqavh, final Function0 function0, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        final androidx.compose.ui.JQAVH jqavh2;
        int i12;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(747318542);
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
        if ((2 & i11) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function0) ? 32 : 16;
        }
        if ((i12 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            androidx.compose.ui.JQAVH jqavh3 = i13 != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh2;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(747318542, i12, -1, "com.paytm.android.pd.tobank.ui.NoInstrumentLinked (RoundedCornerMenuItem.kt:224)");
            }
            androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstDUI84 = mY3jR.dUI84();
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), aAnYcstDUI84, sFMiYaMK94T, 48);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn);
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
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = mY3jR.rjljd6i();
            androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bAXYSYCVY = n1vNRFSd.aXYSYCVY();
            androidx.compose.ui.JQAVH.MY3jR mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            float f10 = 16;
            androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(mY3jR3, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 1, null), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.backgroundPrimaryStrong, sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(96)));
            float f11 = 8;
            float f12 = 12;
            androidx.compose.ui.JQAVH jqavhQLLw0g = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(jqavhELbhX59K, fxz8mb.GU39Hcg.qLLw0g(f12), fxz8mb.GU39Hcg.qLLw0g(f11));
            sFMiYaMK94T.rJCQt16(1614518150);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR4 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR4.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: com.paytm.android.pd.tobank.ui.IJQvNt
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FtRxP0tp.yiLiUsMh((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavh4 = jqavh3;
            androidx.compose.ui.JQAVH jqavhOZ7qYn2 = com.paytm.android.pd.common.compose.RkdvoZ.oZ7qYn(S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhQLLw0g, true, (Function1) objSgXstV), "Add bank account CTA"), false, null, 0L, function0, 7, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(xbU7bAXYSYCVY, interfaceC0503RFQ3AA8Rjljd6i, sFMiYaMK94T, 54);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn2);
            Function0 function0EszJ2B0a2 = mY3jR2.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR2.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhJAM6dcNA = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f10));
            androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.add, sFMiYaMK94T, 0);
            androidx.compose.ui.graphics.CpUzy.MY3jR mY3jR5 = androidx.compose.ui.graphics.CpUzy.aXYSYCVY;
            jqavh2 = jqavh4;
            androidx.compose.foundation.O0DWnU.eszJ2B0a(lNd998wELbhX59K, null, jqavhJAM6dcNA, null, null, 0.0f, androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(mY3jR5, com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.iconUniversalLight, sFMiYaMK94T, 0), 0, 2, null), sFMiYaMK94T, 432, 56);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(4)), sFMiYaMK94T, 6);
            androidx.compose.material.HTDmd.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_add_a_bank_account, sFMiYaMK94T, 0), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).bsO5Vo(), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.textUniversalLight, sFMiYaMK94T, 0), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYaMK94T, 0, 0, 65534);
            sFMiYaMK94T.dUI84();
            androidx.compose.ui.JQAVH jqavhQLLw0g2 = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.backgroundOffset2Medium, sFMiYaMK94T, 0), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f12));
            sFMiYaMK94T.rJCQt16(1614555110);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR4.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: com.paytm.android.pd.tobank.ui.D4KLUvX
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FtRxP0tp.gOqrBax((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhQLLw0g2, true, (Function1) objSgXstV2), "No bank linked warning");
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.MY3jR.eszJ2B0a.eszJ2B0a(), mY3jR.rjljd6i(), sFMiYaMK94T, 54);
            int iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
            Function0 function0EszJ2B0a3 = mY3jR2.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdAXYSYCVY2, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR2.dUI84());
            Function2 function2AXYSYCVY3 = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(p760z3.Lx1jI.pd_info, sFMiYaMK94T, 0), null, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f10)), null, null, 0.0f, androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(mY3jR5, com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0), 0, 2, null), sFMiYaMK94T, 432, 56);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f11)), sFMiYaMK94T, 6);
            androidx.compose.material.HTDmd.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_no_account_linked_warning_text, sFMiYaMK94T, 0), null, 0L, 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.osx7Pl0E()), 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYaMK94T, 0, 0, 65022);
            sFMiYaMK94T = sFMiYaMK94T;
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tobank.ui.KpPYc30
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FtRxP0tp.bzHsCEa(jqavh2, function0, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0386  */
    /* JADX WARN: Code duplicated, block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0092 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0094  */
    /* JADX WARN: Code duplicated, block: B:52:0x0097  */
    /* JADX WARN: Code duplicated, block: B:55:0x009e  */
    /* JADX WARN: Code duplicated, block: B:58:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:67:0x0123  */
    /* JADX WARN: Code duplicated, block: B:70:0x012f  */
    /* JADX WARN: Code duplicated, block: B:71:0x0133  */
    /* JADX WARN: Code duplicated, block: B:74:0x0152  */
    /* JADX WARN: Code duplicated, block: B:76:0x0160  */
    /* JADX WARN: Code duplicated, block: B:79:0x017b  */
    /* JADX WARN: Code duplicated, block: B:80:0x017e  */
    /* JADX WARN: Code duplicated, block: B:83:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:86:0x0241  */
    /* JADX WARN: Code duplicated, block: B:89:0x024d  */
    /* JADX WARN: Code duplicated, block: B:90:0x0251  */
    /* JADX WARN: Code duplicated, block: B:93:0x0270  */
    /* JADX WARN: Code duplicated, block: B:95:0x027e  */
    /* JADX WARN: Code duplicated, block: B:98:0x037b  */
    public static final void htsFy(androidx.compose.ui.JQAVH jqavh, final String str, final String str2, final String str3, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        androidx.compose.ui.JQAVH jqavh3;
        boolean z10;
        Object objSgXstV;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        String str4;
        Object objSgXstV2;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final androidx.compose.ui.JQAVH jqavh4;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-898181776);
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
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(str) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(str2) ? 256 : 128;
        }
        if ((i11 & 8) == 0) {
            if ((i10 & 3072) == 0) {
                i12 |= sFMiYaMK94T.mTWLV(str3) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
            }
            if ((i12 & 1171) == 1170 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i13 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-898181776, i12, -1, "com.paytm.android.pd.tobank.ui.SelfAccountHeader (RoundedCornerMenuItem.kt:591)");
                }
                androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(jqavh3, null, false, 3, null), fxz8mb.GU39Hcg.qLLw0g(16), 0.0f, 2, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(21), 0.0f, fxz8mb.GU39Hcg.qLLw0g(8), 5, null);
                sFMiYaMK94T.rJCQt16(-1861799132);
                if ((i12 & 896) == 256) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: com.paytm.android.pd.tobank.ui.CWlPQz9u
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FtRxP0tp.dhljW(str2, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhUYRSwDm, true, (Function1) objSgXstV);
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd interfaceC0355N1vNRFSdDUI84 = n1vNRFSd.dUI84();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(interfaceC0355N1vNRFSdDUI84, mY3jR.rjljd6i(), sFMiYaMK94T, 54);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhELbhX59K);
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                function2AXYSYCVY = mY3jR2.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                com.paytm.utility.imagelib.compose.HicDZW hicDZW = com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a;
                if (str == null) {
                    str4 = "";
                } else {
                    str4 = str;
                }
                androidx.compose.ui.JQAVH.MY3jR mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                float f10 = 3;
                androidx.compose.ui.JQAVH jqavhELbhX59K2 = bcXKTU.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR3, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 5, null), fxz8mb.GU39Hcg.qLLw0g(42)), mY3jR.q1ORKN());
                sFMiYaMK94T.rJCQt16(-1334035963);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new Function1() { // from class: com.paytm.android.pd.tobank.ui.BgOcqi
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FtRxP0tp.pXVfQS((com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                MY3jR mY3jR4 = MY3jR.eszJ2B0a;
                int i14 = i12;
                androidx.compose.ui.JQAVH jqavh5 = jqavh3;
                hicDZW.oZ7qYn(str4, null, (Function1) objSgXstV2, "", jqavhELbhX59K2, mY3jR4.dUI84(), mY3jR4.oZ7qYn(), null, null, 0.0f, null, null, sFMiYaMK94T, 1772928, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY << 6, 3970);
                androidx.compose.ui.JQAVH jqavhUYRSwDm2 = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR3, null, false, 3, null), fxz8mb.GU39Hcg.qLLw0g(12), 0.0f, 0.0f, 0.0f, 14, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm2);
                function0EszJ2B0a2 = mY3jR2.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a, mY3jR2.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR2.dUI84());
                function2AXYSYCVY2 = mY3jR2.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR2.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                androidx.compose.ui.text.ZTkvew3 zTkvew3EgsKh = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).egsKh();
                long jDUI84 = com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0);
                fxz8mb.H8UuVVi.MY3jR mY3jR5 = fxz8mb.H8UuVVi.aXYSYCVY;
                androidx.compose.material.HTDmd.aXYSYCVY(str2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3EgsKh, jDUI84, 0L, null, null, null, null, null, fxz8mb.XR9Xco.eszJ2B0a(-0.32f, mY3jR5.aXYSYCVY()), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777086, null), sFMiYaMK94T, (i14 >> 6) & 14, 0, 65534);
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.material.HTDmd.aXYSYCVY(str3, androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR3, 0.0f, fxz8mb.GU39Hcg.qLLw0g(4), 0.0f, 0.0f, 13, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a(), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.textNeutralMedium, sFMiYaMK94T, 0), 0L, null, null, null, null, null, fxz8mb.XR9Xco.eszJ2B0a(-0.08f, mY3jR5.aXYSYCVY()), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777086, null), sFMiYa2, ((i14 >> 9) & 14) | 48, 0, 65532);
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh5;
            } else {
                sFMiYaMK94T.qLLw0g();
                sFMiYa2 = sFMiYaMK94T;
                jqavh4 = jqavh2;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tobank.ui.FsJiNjAN
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FtRxP0tp.baBvqf(jqavh4, str, str2, str3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 3072;
        if ((i12 & 1171) == 1170) {
            if (i13 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-898181776, i12, -1, "com.paytm.android.pd.tobank.ui.SelfAccountHeader (RoundedCornerMenuItem.kt:591)");
            }
            androidx.compose.ui.JQAVH jqavhUYRSwDm3 = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(jqavh3, null, false, 3, null), fxz8mb.GU39Hcg.qLLw0g(16), 0.0f, 2, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(21), 0.0f, fxz8mb.GU39Hcg.qLLw0g(8), 5, null);
            sFMiYaMK94T.rJCQt16(-1861799132);
            if ((i12 & 896) == 256) {
                z10 = true;
            } else {
                z10 = false;
            }
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z10) {
                objSgXstV = new Function1() { // from class: com.paytm.android.pd.tobank.ui.CWlPQz9u
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FtRxP0tp.dhljW(str2, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new Function1() { // from class: com.paytm.android.pd.tobank.ui.CWlPQz9u
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FtRxP0tp.dhljW(str2, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhELbhX59K3 = androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhUYRSwDm3, true, (Function1) objSgXstV);
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd2 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd interfaceC0355N1vNRFSdDUI85 = n1vNRFSd2.dUI84();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR6 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(interfaceC0355N1vNRFSdDUI85, mY3jR6.rjljd6i(), sFMiYaMK94T, 54);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhELbhX59K3);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY2, mY3jR7.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR7.dUI84());
            function2AXYSYCVY = mY3jR7.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR7.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU2 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            com.paytm.utility.imagelib.compose.HicDZW hicDZW2 = com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a;
            if (str == null) {
                str4 = "";
            } else {
                str4 = str;
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR8 = androidx.compose.ui.JQAVH.eszJ2B0a;
            float f11 = 3;
            androidx.compose.ui.JQAVH jqavhELbhX59K4 = bcXKTU2.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR8, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f11), 5, null), fxz8mb.GU39Hcg.qLLw0g(42)), mY3jR6.q1ORKN());
            sFMiYaMK94T.rJCQt16(-1334035963);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: com.paytm.android.pd.tobank.ui.BgOcqi
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FtRxP0tp.pXVfQS((com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            MY3jR mY3jR9 = MY3jR.eszJ2B0a;
            int i15 = i12;
            androidx.compose.ui.JQAVH jqavh6 = jqavh3;
            hicDZW2.oZ7qYn(str4, null, (Function1) objSgXstV2, "", jqavhELbhX59K4, mY3jR9.dUI84(), mY3jR9.oZ7qYn(), null, null, 0.0f, null, null, sFMiYaMK94T, 1772928, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY << 6, 3970);
            androidx.compose.ui.JQAVH jqavhUYRSwDm4 = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR8, null, false, 3, null), fxz8mb.GU39Hcg.qLLw0g(12), 0.0f, 0.0f, 0.0f, 14, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd2.oZ7qYn(), mY3jR6.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm4);
            function0EszJ2B0a2 = mY3jR7.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a2, mY3jR7.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp4, mY3jR7.dUI84());
            function2AXYSYCVY2 = mY3jR7.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E4, mY3jR7.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt7 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.text.ZTkvew3 zTkvew3EgsKh2 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).egsKh();
            long jDUI85 = com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0);
            fxz8mb.H8UuVVi.MY3jR mY3jR10 = fxz8mb.H8UuVVi.aXYSYCVY;
            androidx.compose.material.HTDmd.aXYSYCVY(str2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3EgsKh2, jDUI85, 0L, null, null, null, null, null, fxz8mb.XR9Xco.eszJ2B0a(-0.32f, mY3jR10.aXYSYCVY()), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777086, null), sFMiYaMK94T, (i15 >> 6) & 14, 0, 65534);
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.material.HTDmd.aXYSYCVY(str3, androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR8, 0.0f, fxz8mb.GU39Hcg.qLLw0g(4), 0.0f, 0.0f, 13, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a(), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.textNeutralMedium, sFMiYaMK94T, 0), 0L, null, null, null, null, null, fxz8mb.XR9Xco.eszJ2B0a(-0.08f, mY3jR10.aXYSYCVY()), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777086, null), sFMiYa2, ((i15 >> 9) & 14) | 48, 0, 65532);
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh6;
        } else {
            if (i13 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-898181776, i12, -1, "com.paytm.android.pd.tobank.ui.SelfAccountHeader (RoundedCornerMenuItem.kt:591)");
            }
            androidx.compose.ui.JQAVH jqavhUYRSwDm5 = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(jqavh3, null, false, 3, null), fxz8mb.GU39Hcg.qLLw0g(16), 0.0f, 2, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(21), 0.0f, fxz8mb.GU39Hcg.qLLw0g(8), 5, null);
            sFMiYaMK94T.rJCQt16(-1861799132);
            if ((i12 & 896) == 256) {
                z10 = true;
            } else {
                z10 = false;
            }
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (z10) {
                objSgXstV = new Function1() { // from class: com.paytm.android.pd.tobank.ui.CWlPQz9u
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FtRxP0tp.dhljW(str2, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new Function1() { // from class: com.paytm.android.pd.tobank.ui.CWlPQz9u
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FtRxP0tp.dhljW(str2, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhELbhX59K5 = androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhUYRSwDm5, true, (Function1) objSgXstV);
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd3 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd interfaceC0355N1vNRFSdDUI86 = n1vNRFSd3.dUI84();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR11 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY3 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(interfaceC0355N1vNRFSdDUI86, mY3jR11.rjljd6i(), sFMiYaMK94T, 54);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhELbhX59K5);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY3, mY3jR12.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR12.dUI84());
            function2AXYSYCVY = mY3jR12.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR12.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU3 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            com.paytm.utility.imagelib.compose.HicDZW hicDZW3 = com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a;
            if (str == null) {
                str4 = "";
            } else {
                str4 = str;
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR13 = androidx.compose.ui.JQAVH.eszJ2B0a;
            float f12 = 3;
            androidx.compose.ui.JQAVH jqavhELbhX59K6 = bcXKTU3.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR13, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f12), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f12), 5, null), fxz8mb.GU39Hcg.qLLw0g(42)), mY3jR11.q1ORKN());
            sFMiYaMK94T.rJCQt16(-1334035963);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: com.paytm.android.pd.tobank.ui.BgOcqi
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FtRxP0tp.pXVfQS((com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            MY3jR mY3jR14 = MY3jR.eszJ2B0a;
            int i16 = i12;
            androidx.compose.ui.JQAVH jqavh7 = jqavh3;
            hicDZW3.oZ7qYn(str4, null, (Function1) objSgXstV2, "", jqavhELbhX59K6, mY3jR14.dUI84(), mY3jR14.oZ7qYn(), null, null, 0.0f, null, null, sFMiYaMK94T, 1772928, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY << 6, 3970);
            androidx.compose.ui.JQAVH jqavhUYRSwDm6 = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR13, null, false, 3, null), fxz8mb.GU39Hcg.qLLw0g(12), 0.0f, 0.0f, 0.0f, 14, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd3.oZ7qYn(), mY3jR11.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm6);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a3, mY3jR12.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp6, mY3jR12.dUI84());
            function2AXYSYCVY2 = mY3jR12.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E6, mY3jR12.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt8 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.text.ZTkvew3 zTkvew3EgsKh3 = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).egsKh();
            long jDUI86 = com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0);
            fxz8mb.H8UuVVi.MY3jR mY3jR15 = fxz8mb.H8UuVVi.aXYSYCVY;
            androidx.compose.material.HTDmd.aXYSYCVY(str2, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3EgsKh3, jDUI86, 0L, null, null, null, null, null, fxz8mb.XR9Xco.eszJ2B0a(-0.32f, mY3jR15.aXYSYCVY()), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777086, null), sFMiYaMK94T, (i16 >> 6) & 14, 0, 65534);
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.material.HTDmd.aXYSYCVY(str3, androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR13, 0.0f, fxz8mb.GU39Hcg.qLLw0g(4), 0.0f, 0.0f, 13, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a(), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.textNeutralMedium, sFMiYaMK94T, 0), 0L, null, null, null, null, null, fxz8mb.XR9Xco.eszJ2B0a(-0.08f, mY3jR15.aXYSYCVY()), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777086, null), sFMiYa2, ((i16 >> 9) & 14) | 48, 0, 65532);
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh7;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tobank.ui.FsJiNjAN
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FtRxP0tp.baBvqf(jqavh4, str, str2, str3, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void jNLC3lHE(androidx.compose.ui.JQAVH jqavh, final String str, final String title, final String subtitle, final String chevronUrl, final Function0 onClick, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.JQAVH jqavh2;
        int i13;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final androidx.compose.ui.JQAVH jqavh3;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(chevronUrl, "chevronUrl");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1693938825);
        int i14 = i11 & 1;
        if (i14 != 0) {
            jqavh2 = jqavh;
            i13 = i10 | 6;
            i12 = 32;
        } else if ((i10 & 6) == 0) {
            i12 = 32;
            jqavh2 = jqavh;
            i13 = i10 | (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2);
        } else {
            i12 = 32;
            jqavh2 = jqavh;
            i13 = i10;
        }
        if ((i11 & 2) != 0) {
            i13 |= 48;
        } else if ((i10 & 48) == 0) {
            i13 |= sFMiYaMK94T.mTWLV(str) ? i12 : 16;
        }
        int i15 = i13;
        if ((i11 & 4) != 0) {
            i15 |= 384;
        } else if ((i10 & 384) == 0) {
            i15 |= sFMiYaMK94T.mTWLV(title) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i15 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i15 |= sFMiYaMK94T.mTWLV(subtitle) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 16) != 0) {
            i15 |= 24576;
        } else if ((i10 & 24576) == 0) {
            i15 |= sFMiYaMK94T.mTWLV(chevronUrl) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((i11 & 32) != 0) {
            i15 |= 196608;
        } else if ((i10 & 196608) == 0) {
            i15 |= sFMiYaMK94T.aNB31q(onClick) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            jqavh3 = jqavh2;
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (i14 != 0) {
                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            androidx.compose.ui.JQAVH jqavh4 = jqavh2;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1693938825, i15, -1, "com.paytm.android.pd.tobank.ui.RoundedCornerMenuItem (RoundedCornerMenuItem.kt:60)");
            }
            int i16 = i15;
            float f10 = 12;
            float f11 = 24;
            float f12 = 16;
            androidx.compose.ui.JQAVH jqavhOZ7qYn = com.paytm.android.pd.common.compose.RkdvoZ.oZ7qYn(S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(jqavh4, null, false, 3, null), 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(8)), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.surface1, sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f11))), fxz8mb.GU39Hcg.qLLw0g(f12), fxz8mb.GU39Hcg.qLLw0g(f12)), "menuItem_" + title), false, null, 0L, onClick, 7, null);
            sFMiYaMK94T.rJCQt16(1563041656);
            boolean z10 = ((i16 & 7168) == 2048) | ((i16 & 896) == 256);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: com.paytm.android.pd.tobank.ui.Db8eU7XV
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FtRxP0tp.kOOHmYh(title, subtitle, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhOZ7qYn, true, (Function1) objSgXstV);
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bIvfTYNl = n1vNRFSd.ivfTYNl();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(xbU7bIvfTYNl, mY3jR.q1ORKN(), sFMiYaMK94T, 6);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhELbhX59K);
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
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
            Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            androidx.compose.ui.JQAVH.MY3jR mY3jR3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhIvfTYNl = androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, mY3jR3, 0.9f, false, 2, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR.rjljd6i(), sFMiYaMK94T, 54);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl);
            Function0 function0EszJ2B0a2 = mY3jR2.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a2);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY2, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR2.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR2.osx7Pl0E());
            com.paytm.utility.imagelib.compose.HicDZW hicDZW = com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a;
            String str2 = str == null ? "" : str;
            float f13 = 3;
            androidx.compose.ui.JQAVH jqavhELbhX59K2 = bcXKTU.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR3, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f13), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f13), 5, null), fxz8mb.GU39Hcg.qLLw0g(42)), mY3jR.q1ORKN());
            sFMiYaMK94T.rJCQt16(-1783580906);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR4 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV2 == mY3jR4.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: com.paytm.android.pd.tobank.ui.TPlO3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FtRxP0tp.wZvYQ((com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            MY3jR mY3jR5 = MY3jR.eszJ2B0a;
            Function3 function3EszJ2B0a = mY3jR5.eszJ2B0a();
            Function3 function3AXYSYCVY = mY3jR5.aXYSYCVY();
            int i17 = com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY;
            hicDZW.oZ7qYn(str2, null, (Function1) objSgXstV2, "", jqavhELbhX59K2, function3EszJ2B0a, function3AXYSYCVY, null, null, 0.0f, null, null, sFMiYaMK94T, 1772928, i17 << 6, 3970);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYaMK94T, 6);
            androidx.compose.ui.JQAVH jqavhIvfTYNl2 = androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR3, 0.0f, 1, null), 0.9f, false, 2, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.ivfTYNl(), mY3jR.qLLw0g(), sFMiYaMK94T, 54);
            int iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhIvfTYNl2);
            Function0 function0EszJ2B0a3 = mY3jR2.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdEszJ2B0a, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR2.dUI84());
            Function2 function2AXYSYCVY3 = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.text.ZTkvew3 zTkvew3EgsKh = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).egsKh();
            long jDUI84 = com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0);
            fxz8mb.H8UuVVi.MY3jR mY3jR6 = fxz8mb.H8UuVVi.aXYSYCVY;
            androidx.compose.material.HTDmd.aXYSYCVY(title, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3EgsKh, jDUI84, 0L, null, null, null, null, null, fxz8mb.XR9Xco.eszJ2B0a(-0.32f, mY3jR6.aXYSYCVY()), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777086, null), sFMiYaMK94T, (i16 >> 6) & 14, 0, 65534);
            androidx.compose.material.HTDmd.aXYSYCVY(subtitle, androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR3, 0.0f, fxz8mb.GU39Hcg.qLLw0g(4), 0.0f, 0.0f, 13, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a(), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.textNeutralMedium, sFMiYaMK94T, 0), 0L, null, null, null, null, null, fxz8mb.XR9Xco.eszJ2B0a(-0.08f, mY3jR6.aXYSYCVY()), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777086, null), sFMiYaMK94T, ((i16 >> 9) & 14) | 48, 0, 65532);
            sFMiYaMK94T.dUI84();
            androidx.compose.ui.JQAVH jqavhELbhX59K3 = bcXKTU.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f11)), mY3jR.q1ORKN());
            sFMiYaMK94T.rJCQt16(-1783519338);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (objSgXstV3 == mY3jR4.eszJ2B0a()) {
                objSgXstV3 = new Function1() { // from class: com.paytm.android.pd.tobank.ui.Q5YIo
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FtRxP0tp.akPTh9t((com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            hicDZW.oZ7qYn(chevronUrl, null, (Function1) objSgXstV3, "", jqavhELbhX59K3, null, mY3jR5.eLbhX59K(), null, null, 0.0f, null, null, sFMiYaMK94T, ((i16 >> 12) & 14) | 1576320, i17 << 6, OTtpwH.ERROR_CODE_DECODER_QUERY_FAILED);
            sFMiYa2 = sFMiYaMK94T;
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh3 = jqavh4;
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tobank.ui.CuakH3s9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FtRxP0tp.oqgjooY(jqavh3, str, title, subtitle, chevronUrl, onClick, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit jdF33N(int i10, boolean z10, androidx.compose.ui.JQAVH jqavh, Function0 function0, int i11, int i12, androidx.compose.runtime.SFMiYa sFMiYa, int i13) {
        nyeBEo(i10, z10, jqavh, function0, sFMiYa, FOuNY.eszJ2B0a(i11 | 1), i12);
        return Unit.INSTANCE;
    }

    public static final Unit kOOHmYh(String str, String str2, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str + ", " + str2);
        return Unit.INSTANCE;
    }

    public static final Unit m7KrVcu(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.INSTANCE;
    }

    public static final com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR myMyVU(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return it2.e13FQ6(true).asrpyB(false);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0069  */
    /* JADX WARN: Code duplicated, block: B:37:0x006c  */
    /* JADX WARN: Code duplicated, block: B:39:0x0070  */
    /* JADX WARN: Code duplicated, block: B:41:0x0076  */
    /* JADX WARN: Code duplicated, block: B:42:0x0079  */
    /* JADX WARN: Code duplicated, block: B:50:0x0091 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x0093  */
    /* JADX WARN: Code duplicated, block: B:52:0x0096  */
    /* JADX WARN: Code duplicated, block: B:55:0x009d  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:63:0x0120  */
    /* JADX WARN: Code duplicated, block: B:66:0x012c  */
    /* JADX WARN: Code duplicated, block: B:67:0x0130  */
    /* JADX WARN: Code duplicated, block: B:70:0x014f  */
    /* JADX WARN: Code duplicated, block: B:72:0x015d  */
    /* JADX WARN: Code duplicated, block: B:75:0x018a  */
    /* JADX WARN: Code duplicated, block: B:76:0x018d  */
    /* JADX WARN: Code duplicated, block: B:78:0x0191  */
    /* JADX WARN: Code duplicated, block: B:81:0x0263  */
    /* JADX WARN: Code duplicated, block: B:85:0x026d  */
    /* JADX WARN: Code duplicated, block: B:87:? A[RETURN, SYNTHETIC] */
    public static final void nyeBEo(final int i10, final boolean z10, androidx.compose.ui.JQAVH jqavh, final Function0 function0, androidx.compose.runtime.SFMiYa sFMiYa, final int i11, final int i12) {
        int i13;
        int i14;
        androidx.compose.ui.JQAVH jqavh2;
        int i15;
        androidx.compose.ui.JQAVH jqavh3;
        final String strAXYSYCVY;
        boolean zMTWLV;
        Object objSgXstV;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        String strELbhX59K;
        String strAXYSYCVY2;
        int i16;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final androidx.compose.ui.JQAVH jqavh4;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-908758210);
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
            i14 |= sFMiYaMK94T.rtsRj(z10) ? 32 : 16;
        }
        int i17 = i12 & 4;
        if (i17 == 0) {
            if ((i11 & 384) == 0) {
                jqavh2 = jqavh;
                i14 |= sFMiYaMK94T.mTWLV(jqavh2) ? 256 : 128;
            }
            if ((i12 & 8) != 0) {
                i14 |= 3072;
            } else if ((i11 & 3072) == 0) {
                if (sFMiYaMK94T.aNB31q(function0)) {
                    i15 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i15 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i14 |= i15;
            }
            if ((i14 & 1171) == 1170 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i17 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-908758210, i14, -1, "com.paytm.android.pd.tobank.ui.ExpandCardHandle (RoundedCornerMenuItem.kt:290)");
                }
                strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_a11y_toggle_bank_list, sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
                sFMiYaMK94T.rJCQt16(1588237419);
                zMTWLV = sFMiYaMK94T.mTWLV(strAXYSYCVY);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: com.paytm.android.pd.tobank.ui.I1KGSb0S
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FtRxP0tp.wtGiK9b(strAXYSYCVY, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp = com.paytm.android.pd.common.compose.RkdvoZ.zDWsfFRp(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhOZ7qYn, true, (Function1) objSgXstV), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.backgroundOffset2Medium, sFMiYaMK94T, 0), null, 2, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(8), 1, null), false, function0, 1, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.aXYSYCVY(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 54);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp);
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
                androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                strELbhX59K = yse280u.JQAVH.eLbhX59K(p760z3.VI3TfJlk.pd_view_n_more_accounts, new Object[]{String.valueOf(i13)}, sFMiYaMK94T, 0);
                strAXYSYCVY2 = yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_view_less, sFMiYaMK94T, 0);
                if (z10) {
                    i16 = Kc.N1vNRFSd.arrow_up;
                } else {
                    i16 = Kc.N1vNRFSd.arrow_down;
                }
                if (z10) {
                    strELbhX59K = strAXYSYCVY2;
                }
                sFMiYa2 = sFMiYaMK94T;
                int i18 = i16;
                androidx.compose.material.HTDmd.aXYSYCVY(strELbhX59K, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).n84TFkA9(), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYa2, 0, 0, 65534);
                androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(4)), sFMiYa2, 6);
                androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(i18, sFMiYa2, 0), null, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(16)), null, null, 0.0f, androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.iconNeutralStrong, sFMiYa2, 0), 0, 2, null), sFMiYa2, 432, 56);
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh3;
            } else {
                sFMiYaMK94T.qLLw0g();
                jqavh4 = jqavh2;
                sFMiYa2 = sFMiYaMK94T;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tobank.ui.UjGBKKw
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FtRxP0tp.jdF33N(i10, z10, jqavh4, function0, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i14 |= 384;
        jqavh2 = jqavh;
        if ((i12 & 8) != 0) {
            i14 |= 3072;
        } else if ((i11 & 3072) == 0) {
            if (sFMiYaMK94T.aNB31q(function0)) {
                i15 = EmiUtil.EMI_PLAN_REQUEST_CODE;
            } else {
                i15 = RedirectTrail.MAX_SERIALIZED_LEN;
            }
            i14 |= i15;
        }
        if ((i14 & 1171) == 1170) {
            if (i17 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-908758210, i14, -1, "com.paytm.android.pd.tobank.ui.ExpandCardHandle (RoundedCornerMenuItem.kt:290)");
            }
            strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_a11y_toggle_bank_list, sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH jqavhOZ7qYn2 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
            sFMiYaMK94T.rJCQt16(1588237419);
            zMTWLV = sFMiYaMK94T.mTWLV(strAXYSYCVY);
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                objSgXstV = new Function1() { // from class: com.paytm.android.pd.tobank.ui.I1KGSb0S
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FtRxP0tp.wtGiK9b(strAXYSYCVY, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new Function1() { // from class: com.paytm.android.pd.tobank.ui.I1KGSb0S
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FtRxP0tp.wtGiK9b(strAXYSYCVY, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp2 = com.paytm.android.pd.common.compose.RkdvoZ.zDWsfFRp(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhOZ7qYn2, true, (Function1) objSgXstV), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.backgroundOffset2Medium, sFMiYaMK94T, 0), null, 2, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(8), 1, null), false, function0, 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.aXYSYCVY(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 54);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp2);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY2, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
            function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU2 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            strELbhX59K = yse280u.JQAVH.eLbhX59K(p760z3.VI3TfJlk.pd_view_n_more_accounts, new Object[]{String.valueOf(i13)}, sFMiYaMK94T, 0);
            strAXYSYCVY2 = yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_view_less, sFMiYaMK94T, 0);
            if (z10) {
                i16 = Kc.N1vNRFSd.arrow_up;
            } else {
                i16 = Kc.N1vNRFSd.arrow_down;
            }
            if (z10) {
                strELbhX59K = strAXYSYCVY2;
            }
            sFMiYa2 = sFMiYaMK94T;
            int i19 = i16;
            androidx.compose.material.HTDmd.aXYSYCVY(strELbhX59K, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).n84TFkA9(), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYa2, 0, 0, 65534);
            androidx.compose.ui.JQAVH.MY3jR mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(4)), sFMiYa2, 6);
            androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(i19, sFMiYa2, 0), null, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(16)), null, null, 0.0f, androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.iconNeutralStrong, sFMiYa2, 0), 0, 2, null), sFMiYa2, 432, 56);
            sFMiYa2.dUI84();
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
                androidx.compose.runtime.Gyx10a.rrOpSI(-908758210, i14, -1, "com.paytm.android.pd.tobank.ui.ExpandCardHandle (RoundedCornerMenuItem.kt:290)");
            }
            strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_a11y_toggle_bank_list, sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH jqavhOZ7qYn3 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
            sFMiYaMK94T.rJCQt16(1588237419);
            zMTWLV = sFMiYaMK94T.mTWLV(strAXYSYCVY);
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                objSgXstV = new Function1() { // from class: com.paytm.android.pd.tobank.ui.I1KGSb0S
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FtRxP0tp.wtGiK9b(strAXYSYCVY, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new Function1() { // from class: com.paytm.android.pd.tobank.ui.I1KGSb0S
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FtRxP0tp.wtGiK9b(strAXYSYCVY, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp3 = com.paytm.android.pd.common.compose.RkdvoZ.zDWsfFRp(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhOZ7qYn3, true, (Function1) objSgXstV), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.backgroundOffset2Medium, sFMiYaMK94T, 0), null, 2, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(8), 1, null), false, function0, 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY3 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.aXYSYCVY(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 54);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp3);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY3, mY3jR5.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR5.dUI84());
            function2AXYSYCVY = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR5.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU3 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            strELbhX59K = yse280u.JQAVH.eLbhX59K(p760z3.VI3TfJlk.pd_view_n_more_accounts, new Object[]{String.valueOf(i13)}, sFMiYaMK94T, 0);
            strAXYSYCVY2 = yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_view_less, sFMiYaMK94T, 0);
            if (z10) {
                i16 = Kc.N1vNRFSd.arrow_up;
            } else {
                i16 = Kc.N1vNRFSd.arrow_down;
            }
            if (z10) {
                strELbhX59K = strAXYSYCVY2;
            }
            sFMiYa2 = sFMiYaMK94T;
            int i110 = i16;
            androidx.compose.material.HTDmd.aXYSYCVY(strELbhX59K, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).n84TFkA9(), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYa2, 0, 0, 65534);
            androidx.compose.ui.JQAVH.MY3jR mY3jR6 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR6, fxz8mb.GU39Hcg.qLLw0g(4)), sFMiYa2, 6);
            androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(i110, sFMiYa2, 0), null, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR6, fxz8mb.GU39Hcg.qLLw0g(16)), null, null, 0.0f, androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.iconNeutralStrong, sFMiYa2, 0), 0, 2, null), sFMiYa2, 432, 56);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh3;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tobank.ui.UjGBKKw
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FtRxP0tp.jdF33N(i10, z10, jqavh4, function0, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit oFBLnx7(Function2 function2, List list, boolean z10) {
        function2.invoke(Integer.valueOf(list.size()), Boolean.valueOf(z10));
        return Unit.INSTANCE;
    }

    public static final Unit oqgjooY(androidx.compose.ui.JQAVH jqavh, String str, String str2, String str3, String str4, Function0 function0, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        jNLC3lHE(jqavh, str, str2, str3, str4, function0, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR pXVfQS(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return it2.e13FQ6(true).asrpyB(false);
    }

    public static final Unit rrOpSI(List list, boolean z10, int i10, String str, int i11, Function2 function2, Function2 function3, Function0 function0, Function2 function4, int i12, androidx.compose.runtime.SFMiYa sFMiYa, int i13) {
        ydGaB1bU(list, z10, i10, str, i11, function2, function3, function0, function4, sFMiYa, FOuNY.eszJ2B0a(i12 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit sVizei(Function2 function2, p158f4.AAnYcst aAnYcst, int i10, p158f4.AAnYcst it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        function2.invoke(aAnYcst, Integer.valueOf(i10));
        return Unit.INSTANCE;
    }

    public static final Unit sgXstV(p158f4.AAnYcst aAnYcst, boolean z10, String str, androidx.compose.ui.JQAVH jqavh, Function1 function1, Function1 function2, Function1 function3, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        gA0EO(aAnYcst, z10, str, jqavh, function1, function2, function3, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR wZvYQ(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return it2.e13FQ6(true).asrpyB(false);
    }

    public static final Unit wtGiK9b(String str, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
        return Unit.INSTANCE;
    }

    public static final void ydGaB1bU(final List list, final boolean z10, final int i10, final String str, final int i11, final Function2 function2, final Function2 function3, final Function0 function0, final Function2 function4, androidx.compose.runtime.SFMiYa sFMiYa, final int i12) {
        int i13;
        int i14;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1880628408);
        if ((i12 & 6) == 0) {
            i13 = (sFMiYaMK94T.aNB31q(list) ? 4 : 2) | i12;
        } else {
            i13 = i12;
        }
        if ((i12 & 48) == 0) {
            i13 |= sFMiYaMK94T.rtsRj(z10) ? 32 : 16;
        }
        if ((i12 & 384) == 0) {
            i14 = i10;
            i13 |= sFMiYaMK94T.n84TFkA9(i14) ? 256 : 128;
        } else {
            i14 = i10;
        }
        if ((i12 & 3072) == 0) {
            i13 |= sFMiYaMK94T.mTWLV(str) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i12 & 24576) == 0) {
            i13 |= sFMiYaMK94T.n84TFkA9(i11) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((196608 & i12) == 0) {
            i13 |= sFMiYaMK94T.aNB31q(function2) ? 131072 : 65536;
        }
        if ((1572864 & i12) == 0) {
            i13 |= sFMiYaMK94T.aNB31q(function3) ? 1048576 : 524288;
        }
        if ((12582912 & i12) == 0) {
            i13 |= sFMiYaMK94T.aNB31q(function0) ? 8388608 : 4194304;
        }
        if ((100663296 & i12) == 0) {
            i13 |= sFMiYaMK94T.aNB31q(function4) ? 67108864 : 33554432;
        }
        if ((i13 & 38347923) == 38347922 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1880628408, i13, -1, "com.paytm.android.pd.tobank.ui.LinkedInstruments (RoundedCornerMenuItem.kt:342)");
            }
            int size = z10 ? list.size() : i14;
            sFMiYaMK94T.rJCQt16(-1457879003);
            Iterator it2 = CollectionsKt.take(list, size).iterator();
            final int i15 = 0;
            while (it2.hasNext()) {
                Object next = it2.next();
                int i16 = i15 + 1;
                if (i15 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                final p158f4.AAnYcst aAnYcst = (p158f4.AAnYcst) next;
                boolean z11 = i15 == i11;
                sFMiYaMK94T.rJCQt16(947642504);
                Iterator it3 = it2;
                boolean zN84TFkA9 = ((458752 & i13) == 131072) | sFMiYaMK94T.n84TFkA9(i15);
                Object objSgXstV = sFMiYaMK94T.sgXstV();
                if (zN84TFkA9 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: com.paytm.android.pd.tobank.ui.QChIE25g
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FtRxP0tp.aNB31q(function2, i15, (p158f4.AAnYcst) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                Function1 function1 = (Function1) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(947645582);
                boolean zN84TFkA10 = ((3670016 & i13) == 1048576) | sFMiYaMK94T.n84TFkA9(i15);
                Object objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zN84TFkA10 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = new Function1() { // from class: com.paytm.android.pd.tobank.ui.UvR31Td
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FtRxP0tp.fIz14cTt(function3, i15, (p158f4.AAnYcst) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                Function1 function5 = (Function1) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(947649912);
                boolean zMTWLV = ((234881024 & i13) == 67108864) | sFMiYaMK94T.mTWLV(aAnYcst) | sFMiYaMK94T.n84TFkA9(i15);
                Object objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (zMTWLV || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV3 = new Function1() { // from class: com.paytm.android.pd.tobank.ui.O0DWnU
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FtRxP0tp.sVizei(function4, aAnYcst, i15, (p158f4.AAnYcst) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.SFMiYa sFMiYa2 = sFMiYaMK94T;
                gA0EO(aAnYcst, z11, str, null, function1, function5, (Function1) objSgXstV3, sFMiYa2, (i13 >> 3) & 896, 8);
                sFMiYaMK94T = sFMiYa2;
                i15 = i16;
                it2 = it3;
                i13 = i13;
            }
            sFMiYaMK94T.uYRSwDm();
            if (z10) {
                androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                float f10 = 72;
                androidx.compose.runtime.SFMiYa sFMiYa3 = sFMiYaMK94T;
                androidx.compose.material.LksRT6.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0), fxz8mb.GU39Hcg.qLLw0g(1), fxz8mb.GU39Hcg.qLLw0g(f10), sFMiYa3, 3462, 0);
                float f11 = 16;
                androidx.compose.ui.JQAVH jqavhZDWsfFRp = com.paytm.android.pd.common.compose.RkdvoZ.zDWsfFRp(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f11), 4, null), false, function0, 1, null);
                sFMiYa3.rJCQt16(-1457848751);
                Object objSgXstV4 = sFMiYa3.sgXstV();
                if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV4 = new Function1() { // from class: com.paytm.android.pd.tobank.ui.QLaNltKD
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FtRxP0tp.m7KrVcu((androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYa3.z3luKc(objSgXstV4);
                }
                sFMiYa3.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhZDWsfFRp, true, (Function1) objSgXstV4);
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYa3, 48);
                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa3.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhELbhX59K);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                Function0 function0EszJ2B0a = mY3jR2.eszJ2B0a();
                if (sFMiYa3.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa3.rjljd6i();
                if (sFMiYa3.eImdmIyv()) {
                    sFMiYa3.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYa3.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa3);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                Function2 function2AXYSYCVY = mY3jR2.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.add, sFMiYa3, 0), null, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f11)), null, null, 0.0f, androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.iconPrimaryMedium, sFMiYa3, 0), 0, 2, null), sFMiYa3, 432, 56);
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR, fxz8mb.GU39Hcg.qLLw0g(4)), sFMiYa3, 6);
                androidx.compose.material.HTDmd.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_add_another_bank_a_c, sFMiYa3, 0), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYa3.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K(), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.textPrimaryMedium, sFMiYa3, 0), fxz8mb.XR9Xco.rjljd6i(14), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), sFMiYa3, 0, 0, 65534);
                sFMiYaMK94T = sFMiYa3;
                sFMiYaMK94T.dUI84();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tobank.ui.YcaGN
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FtRxP0tp.rrOpSI(list, z10, i10, str, i11, function2, function3, function0, function4, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit yiLiUsMh(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.INSTANCE;
    }

    public static final Unit z3luKc(Function1 function1, p158f4.AAnYcst aAnYcst) {
        function1.invoke(aAnYcst);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0150  */
    /* JADX WARN: Code duplicated, block: B:103:0x0154  */
    /* JADX WARN: Code duplicated, block: B:105:0x015a  */
    /* JADX WARN: Code duplicated, block: B:106:0x015d  */
    /* JADX WARN: Code duplicated, block: B:110:0x0164  */
    /* JADX WARN: Code duplicated, block: B:112:0x0169  */
    /* JADX WARN: Code duplicated, block: B:114:0x016d  */
    /* JADX WARN: Code duplicated, block: B:116:0x0173  */
    /* JADX WARN: Code duplicated, block: B:118:0x0178  */
    /* JADX WARN: Code duplicated, block: B:121:0x017d  */
    /* JADX WARN: Code duplicated, block: B:122:0x0180  */
    /* JADX WARN: Code duplicated, block: B:124:0x0184  */
    /* JADX WARN: Code duplicated, block: B:127:0x018b  */
    /* JADX WARN: Code duplicated, block: B:131:0x0193  */
    /* JADX WARN: Code duplicated, block: B:133:0x0197  */
    /* JADX WARN: Code duplicated, block: B:135:0x019b  */
    /* JADX WARN: Code duplicated, block: B:137:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:138:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:142:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:148:0x01c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:149:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:150:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:152:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:153:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:156:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:159:0x0251  */
    /* JADX WARN: Code duplicated, block: B:162:0x025d  */
    /* JADX WARN: Code duplicated, block: B:163:0x0261  */
    /* JADX WARN: Code duplicated, block: B:166:0x0280  */
    /* JADX WARN: Code duplicated, block: B:168:0x028e  */
    /* JADX WARN: Code duplicated, block: B:171:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:172:0x02df  */
    /* JADX WARN: Code duplicated, block: B:174:0x02e7  */
    /* JADX WARN: Code duplicated, block: B:175:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:178:0x032f  */
    /* JADX WARN: Code duplicated, block: B:180:0x0347  */
    /* JADX WARN: Code duplicated, block: B:181:0x0349  */
    /* JADX WARN: Code duplicated, block: B:184:0x0356  */
    /* JADX WARN: Code duplicated, block: B:186:0x035e  */
    /* JADX WARN: Code duplicated, block: B:191:0x037e  */
    /* JADX WARN: Code duplicated, block: B:195:0x0389  */
    /* JADX WARN: Code duplicated, block: B:197:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:43:0x00be  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:53:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:58:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:68:0x00fe A[PHI: r16
  0x00fe: PHI (r16v9 int) = (r16v0 int), (r16v3 int), (r16v4 int) binds: [B:67:0x00fc, B:75:0x0112, B:74:0x010f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:70:0x0103  */
    /* JADX WARN: Code duplicated, block: B:72:0x0109  */
    /* JADX WARN: Code duplicated, block: B:74:0x010f  */
    /* JADX WARN: Code duplicated, block: B:75:0x0112  */
    /* JADX WARN: Code duplicated, block: B:78:0x0119  */
    /* JADX WARN: Code duplicated, block: B:80:0x011e  */
    /* JADX WARN: Code duplicated, block: B:82:0x0122  */
    /* JADX WARN: Code duplicated, block: B:84:0x0128  */
    /* JADX WARN: Code duplicated, block: B:85:0x012b  */
    /* JADX WARN: Code duplicated, block: B:89:0x0133  */
    /* JADX WARN: Code duplicated, block: B:90:0x0136  */
    /* JADX WARN: Code duplicated, block: B:92:0x013a  */
    /* JADX WARN: Code duplicated, block: B:94:0x0140  */
    /* JADX WARN: Code duplicated, block: B:95:0x0143  */
    /* JADX WARN: Code duplicated, block: B:99:0x014a  */
    public static final void zlPyDfl(final String title, final String subtitle, final String str, final String str2, final boolean z10, androidx.compose.ui.JQAVH jqavh, List list, int i10, final Function2 onSetPinClicked, final Function2 onCheckBalanceClicked, final Function0 onAddBankClicked, final Function2 onBankAccountClick, final Function2 onViewBanksClicked, androidx.compose.runtime.SFMiYa sFMiYa, final int i11, final int i12, final int i13) {
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        androidx.compose.ui.JQAVH jqavh2;
        List listEmptyList;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        int lastIndex;
        int i27;
        final List list2;
        boolean z11;
        boolean zN84TFkA9;
        Object objSgXstV;
        final androidx.compose.ui.JQAVH jqavh3;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        final int i28 = i10;
        int i29 = 1572864;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        Intrinsics.checkNotNullParameter(onSetPinClicked, "onSetPinClicked");
        Intrinsics.checkNotNullParameter(onCheckBalanceClicked, "onCheckBalanceClicked");
        Intrinsics.checkNotNullParameter(onAddBankClicked, "onAddBankClicked");
        Intrinsics.checkNotNullParameter(onBankAccountClick, "onBankAccountClick");
        Intrinsics.checkNotNullParameter(onViewBanksClicked, "onViewBanksClicked");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1008409632);
        if ((i13 & 1) != 0) {
            i14 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i14 = i11 | (sFMiYaMK94T.mTWLV(title) ? 4 : 2);
        } else {
            i14 = i11;
        }
        if ((i13 & 2) != 0) {
            i14 |= 48;
        } else if ((i11 & 48) == 0) {
            i14 |= sFMiYaMK94T.mTWLV(subtitle) ? 32 : 16;
        }
        int i30 = i14;
        if ((i13 & 4) == 0) {
            if ((i11 & 384) == 0) {
                i30 |= sFMiYaMK94T.mTWLV(str) ? 256 : 128;
            }
            if ((i13 & 8) != 0) {
                if ((i11 & 3072) == 0) {
                    if (sFMiYaMK94T.mTWLV(str2)) {
                        i15 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i15 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i30 |= i15;
                }
                if ((i13 & 16) != 0) {
                    i30 |= 24576;
                } else if ((i11 & 24576) == 0) {
                    if (sFMiYaMK94T.rtsRj(z10)) {
                        i16 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i16 = 8192;
                    }
                    i30 |= i16;
                }
                i17 = i13 & 32;
                if (i17 != 0) {
                    i30 |= 196608;
                } else if ((i11 & 196608) == 0) {
                    if (sFMiYaMK94T.mTWLV(jqavh)) {
                        i18 = 131072;
                    } else {
                        i18 = 65536;
                    }
                    i30 |= i18;
                }
                i19 = i13 & 64;
                if (i19 == 0) {
                    i30 |= i29;
                } else if ((i11 & 1572864) == 0) {
                    if (sFMiYaMK94T.aNB31q(list)) {
                        i29 = 1048576;
                    } else {
                        i29 = 524288;
                    }
                    i30 |= i29;
                }
                if ((i13 & 128) != 0) {
                    i30 |= 12582912;
                } else if ((i11 & 12582912) == 0) {
                    if (sFMiYaMK94T.n84TFkA9(i28)) {
                        i20 = 8388608;
                    } else {
                        i20 = 4194304;
                    }
                    i30 |= i20;
                }
                if ((i13 & 256) != 0) {
                    i30 |= 100663296;
                } else if ((i11 & 100663296) == 0) {
                    if (sFMiYaMK94T.aNB31q(onSetPinClicked)) {
                        i21 = 67108864;
                    } else {
                        i21 = 33554432;
                    }
                    i30 |= i21;
                }
                if ((i13 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    i30 |= 805306368;
                } else if ((i11 & 805306368) == 0) {
                    if (sFMiYaMK94T.aNB31q(onCheckBalanceClicked)) {
                        i22 = 536870912;
                    } else {
                        i22 = 268435456;
                    }
                    i30 |= i22;
                }
                i23 = i30;
                if ((1024 & i13) != 0) {
                    i24 = i12 | 6;
                } else if ((i12 & 6) == 0) {
                    i24 = i12 | (sFMiYaMK94T.aNB31q(onAddBankClicked) ? 4 : 2);
                } else {
                    i24 = i12;
                }
                if ((2048 & i13) != 0) {
                    i24 |= 48;
                } else if ((i12 & 48) == 0) {
                    i24 |= sFMiYaMK94T.aNB31q(onBankAccountClick) ? 32 : 16;
                }
                if ((i13 & 4096) != 0) {
                    i24 |= 384;
                } else if ((i12 & 384) == 0) {
                    if (sFMiYaMK94T.aNB31q(onViewBanksClicked)) {
                        i25 = 256;
                    } else {
                        i25 = 128;
                    }
                    i24 |= i25;
                }
                i26 = i24;
                if ((306783379 & i23) != 306783378 && (i26 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
                    sFMiYaMK94T.qLLw0g();
                    jqavh3 = jqavh;
                    list2 = list;
                } else {
                    if (i17 != 0) {
                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh2 = jqavh;
                    }
                    if (i19 != 0) {
                        listEmptyList = CollectionsKt.emptyList();
                    } else {
                        listEmptyList = list;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(1008409632, i23, i26, "com.paytm.android.pd.tobank.ui.SelfAccounts (RoundedCornerMenuItem.kt:174)");
                    }
                    androidx.compose.ui.JQAVH jqavh4 = jqavh2;
                    float f10 = 24;
                    androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.animation.Bv3FS.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(jqavh2, fxz8mb.GU39Hcg.qLLw0g(12), fxz8mb.GU39Hcg.qLLw0g(8)), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.surface1, sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10))), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f10))), null, null, 3, null);
                    androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY);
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
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
                    function2AXYSYCVY = mY3jR.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    int i31 = (i23 >> 3) & 112;
                    int i32 = i23 << 6;
                    htsFy(null, str, title, subtitle, sFMiYaMK94T, i31 | (i32 & 896) | (i32 & 7168), 1);
                    if (listEmptyList.isEmpty()) {
                        sFMiYaMK94T.rJCQt16(-1205876514);
                        hOK23P5(null, onAddBankClicked, sFMiYaMK94T, (i26 << 3) & 112, 1);
                        sFMiYaMK94T.uYRSwDm();
                        list2 = listEmptyList;
                    } else {
                        sFMiYaMK94T.rJCQt16(-1205759985);
                        if (z10) {
                            lastIndex = CollectionsKt.getLastIndex(listEmptyList);
                        } else {
                            lastIndex = i28 - 1;
                        }
                        int i33 = i23 >> 9;
                        i27 = i33 & 112;
                        int i34 = ((i23 >> 18) & 14) | i27 | ((i23 >> 15) & 896) | (i23 & 7168) | (458752 & i33) | (i33 & 3670016);
                        int i35 = i26 << 21;
                        int i36 = lastIndex;
                        List list3 = listEmptyList;
                        ydGaB1bU(list3, z10, i28, str2, i36, onSetPinClicked, onCheckBalanceClicked, onAddBankClicked, onBankAccountClick, sFMiYaMK94T, i34 | (29360128 & i35) | (i35 & 234881024));
                        list2 = list3;
                        i28 = i28;
                        sFMiYaMK94T = sFMiYaMK94T;
                        if (i28 < list2.size()) {
                            int size = list2.size() - i28;
                            int size2 = list2.size();
                            sFMiYaMK94T.rJCQt16(-1701436975);
                            if ((i23 & 57344) == 16384) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            zN84TFkA9 = sFMiYaMK94T.n84TFkA9(size2) | z11;
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            if (zN84TFkA9 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                objSgXstV = new Function0() { // from class: com.paytm.android.pd.tobank.ui.Kuh1mAB7
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return FtRxP0tp.oFBLnx7(onViewBanksClicked, list2, z10);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            nyeBEo(size, z10, null, (Function0) objSgXstV, sFMiYaMK94T, i27, 4);
                        }
                        sFMiYaMK94T.uYRSwDm();
                    }
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    jqavh3 = jqavh4;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tobank.ui.B7egvu
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FtRxP0tp.gbFHS2(title, subtitle, str, str2, z10, jqavh3, list2, i28, onSetPinClicked, onCheckBalanceClicked, onAddBankClicked, onBankAccountClick, onViewBanksClicked, i11, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i30 |= 3072;
            if ((i13 & 16) != 0) {
                i30 |= 24576;
            } else if ((i11 & 24576) == 0) {
                if (sFMiYaMK94T.rtsRj(z10)) {
                    i16 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i16 = 8192;
                }
                i30 |= i16;
            }
            i17 = i13 & 32;
            if (i17 != 0) {
                i30 |= 196608;
            } else if ((i11 & 196608) == 0) {
                if (sFMiYaMK94T.mTWLV(jqavh)) {
                    i18 = 131072;
                } else {
                    i18 = 65536;
                }
                i30 |= i18;
            }
            i19 = i13 & 64;
            if (i19 == 0) {
                i30 |= i29;
            } else if ((i11 & 1572864) == 0) {
                if (sFMiYaMK94T.aNB31q(list)) {
                    i29 = 1048576;
                } else {
                    i29 = 524288;
                }
                i30 |= i29;
            }
            if ((i13 & 128) != 0) {
                i30 |= 12582912;
            } else if ((i11 & 12582912) == 0) {
                if (sFMiYaMK94T.n84TFkA9(i28)) {
                    i20 = 8388608;
                } else {
                    i20 = 4194304;
                }
                i30 |= i20;
            }
            if ((i13 & 256) != 0) {
                i30 |= 100663296;
            } else if ((i11 & 100663296) == 0) {
                if (sFMiYaMK94T.aNB31q(onSetPinClicked)) {
                    i21 = 67108864;
                } else {
                    i21 = 33554432;
                }
                i30 |= i21;
            }
            if ((i13 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                i30 |= 805306368;
            } else if ((i11 & 805306368) == 0) {
                if (sFMiYaMK94T.aNB31q(onCheckBalanceClicked)) {
                    i22 = 536870912;
                } else {
                    i22 = 268435456;
                }
                i30 |= i22;
            }
            i23 = i30;
            if ((1024 & i13) != 0) {
                i24 = i12 | 6;
            } else if ((i12 & 6) == 0) {
                i24 = i12 | (sFMiYaMK94T.aNB31q(onAddBankClicked) ? 4 : 2);
            } else {
                i24 = i12;
            }
            if ((2048 & i13) != 0) {
                i24 |= 48;
            } else if ((i12 & 48) == 0) {
                i24 |= sFMiYaMK94T.aNB31q(onBankAccountClick) ? 32 : 16;
            }
            if ((i13 & 4096) != 0) {
                i24 |= 384;
            } else if ((i12 & 384) == 0) {
                if (sFMiYaMK94T.aNB31q(onViewBanksClicked)) {
                    i25 = 256;
                } else {
                    i25 = 128;
                }
                i24 |= i25;
            }
            i26 = i24;
            if ((306783379 & i23) != 306783378) {
                if (i17 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh2 = jqavh;
                }
                if (i19 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1008409632, i23, i26, "com.paytm.android.pd.tobank.ui.SelfAccounts (RoundedCornerMenuItem.kt:174)");
                }
                androidx.compose.ui.JQAVH jqavh5 = jqavh2;
                float f11 = 24;
                androidx.compose.ui.JQAVH jqavhAXYSYCVY2 = androidx.compose.animation.Bv3FS.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(jqavh2, fxz8mb.GU39Hcg.qLLw0g(12), fxz8mb.GU39Hcg.qLLw0g(8)), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.surface1, sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f11))), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f11))), null, null, 3, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY2);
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a2, mY3jR2.ivfTYNl());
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
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt7 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                int i37 = (i23 >> 3) & 112;
                int i38 = i23 << 6;
                htsFy(null, str, title, subtitle, sFMiYaMK94T, i37 | (i38 & 896) | (i38 & 7168), 1);
                if (listEmptyList.isEmpty()) {
                    sFMiYaMK94T.rJCQt16(-1205876514);
                    hOK23P5(null, onAddBankClicked, sFMiYaMK94T, (i26 << 3) & 112, 1);
                    sFMiYaMK94T.uYRSwDm();
                    list2 = listEmptyList;
                } else {
                    sFMiYaMK94T.rJCQt16(-1205759985);
                    if (z10) {
                        lastIndex = i28 - 1;
                    } else {
                        lastIndex = CollectionsKt.getLastIndex(listEmptyList);
                    }
                    int i39 = i23 >> 9;
                    i27 = i39 & 112;
                    int i310 = ((i23 >> 18) & 14) | i27 | ((i23 >> 15) & 896) | (i23 & 7168) | (458752 & i39) | (i39 & 3670016);
                    int i311 = i26 << 21;
                    int i312 = lastIndex;
                    List list4 = listEmptyList;
                    ydGaB1bU(list4, z10, i28, str2, i312, onSetPinClicked, onCheckBalanceClicked, onAddBankClicked, onBankAccountClick, sFMiYaMK94T, i310 | (29360128 & i311) | (i311 & 234881024));
                    list2 = list4;
                    i28 = i28;
                    sFMiYaMK94T = sFMiYaMK94T;
                    if (i28 < list2.size()) {
                        int size3 = list2.size() - i28;
                        int size4 = list2.size();
                        sFMiYaMK94T.rJCQt16(-1701436975);
                        if ((i23 & 57344) == 16384) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        zN84TFkA9 = sFMiYaMK94T.n84TFkA9(size4) | z11;
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (zN84TFkA9) {
                            objSgXstV = new Function0() { // from class: com.paytm.android.pd.tobank.ui.Kuh1mAB7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return FtRxP0tp.oFBLnx7(onViewBanksClicked, list2, z10);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        } else {
                            objSgXstV = new Function0() { // from class: com.paytm.android.pd.tobank.ui.Kuh1mAB7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return FtRxP0tp.oFBLnx7(onViewBanksClicked, list2, z10);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        nyeBEo(size3, z10, null, (Function0) objSgXstV, sFMiYaMK94T, i27, 4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                }
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh3 = jqavh5;
            } else {
                if (i17 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh2 = jqavh;
                }
                if (i19 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1008409632, i23, i26, "com.paytm.android.pd.tobank.ui.SelfAccounts (RoundedCornerMenuItem.kt:174)");
                }
                androidx.compose.ui.JQAVH jqavh6 = jqavh2;
                float f12 = 24;
                androidx.compose.ui.JQAVH jqavhAXYSYCVY3 = androidx.compose.animation.Bv3FS.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(jqavh2, fxz8mb.GU39Hcg.qLLw0g(12), fxz8mb.GU39Hcg.qLLw0g(8)), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.surface1, sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f12))), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f12))), null, null, 3, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY3);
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a3, mY3jR3.ivfTYNl());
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
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt8 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                int i313 = (i23 >> 3) & 112;
                int i314 = i23 << 6;
                htsFy(null, str, title, subtitle, sFMiYaMK94T, i313 | (i314 & 896) | (i314 & 7168), 1);
                if (listEmptyList.isEmpty()) {
                    sFMiYaMK94T.rJCQt16(-1205876514);
                    hOK23P5(null, onAddBankClicked, sFMiYaMK94T, (i26 << 3) & 112, 1);
                    sFMiYaMK94T.uYRSwDm();
                    list2 = listEmptyList;
                } else {
                    sFMiYaMK94T.rJCQt16(-1205759985);
                    if (z10) {
                        lastIndex = i28 - 1;
                    } else {
                        lastIndex = CollectionsKt.getLastIndex(listEmptyList);
                    }
                    int i315 = i23 >> 9;
                    i27 = i315 & 112;
                    int i316 = ((i23 >> 18) & 14) | i27 | ((i23 >> 15) & 896) | (i23 & 7168) | (458752 & i315) | (i315 & 3670016);
                    int i317 = i26 << 21;
                    int i318 = lastIndex;
                    List list5 = listEmptyList;
                    ydGaB1bU(list5, z10, i28, str2, i318, onSetPinClicked, onCheckBalanceClicked, onAddBankClicked, onBankAccountClick, sFMiYaMK94T, i316 | (29360128 & i317) | (i317 & 234881024));
                    list2 = list5;
                    i28 = i28;
                    sFMiYaMK94T = sFMiYaMK94T;
                    if (i28 < list2.size()) {
                        int size5 = list2.size() - i28;
                        int size6 = list2.size();
                        sFMiYaMK94T.rJCQt16(-1701436975);
                        if ((i23 & 57344) == 16384) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        zN84TFkA9 = sFMiYaMK94T.n84TFkA9(size6) | z11;
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (zN84TFkA9) {
                            objSgXstV = new Function0() { // from class: com.paytm.android.pd.tobank.ui.Kuh1mAB7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return FtRxP0tp.oFBLnx7(onViewBanksClicked, list2, z10);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        } else {
                            objSgXstV = new Function0() { // from class: com.paytm.android.pd.tobank.ui.Kuh1mAB7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return FtRxP0tp.oFBLnx7(onViewBanksClicked, list2, z10);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        nyeBEo(size5, z10, null, (Function0) objSgXstV, sFMiYaMK94T, i27, 4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                }
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh3 = jqavh6;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tobank.ui.B7egvu
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FtRxP0tp.gbFHS2(title, subtitle, str, str2, z10, jqavh3, list2, i28, onSetPinClicked, onCheckBalanceClicked, onAddBankClicked, onBankAccountClick, onViewBanksClicked, i11, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i30 |= 384;
        if ((i13 & 8) != 0) {
            if ((i11 & 3072) == 0) {
                if (sFMiYaMK94T.mTWLV(str2)) {
                    i15 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i15 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i30 |= i15;
            }
            if ((i13 & 16) != 0) {
                i30 |= 24576;
            } else if ((i11 & 24576) == 0) {
                if (sFMiYaMK94T.rtsRj(z10)) {
                    i16 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i16 = 8192;
                }
                i30 |= i16;
            }
            i17 = i13 & 32;
            if (i17 != 0) {
                i30 |= 196608;
            } else if ((i11 & 196608) == 0) {
                if (sFMiYaMK94T.mTWLV(jqavh)) {
                    i18 = 131072;
                } else {
                    i18 = 65536;
                }
                i30 |= i18;
            }
            i19 = i13 & 64;
            if (i19 == 0) {
                i30 |= i29;
            } else if ((i11 & 1572864) == 0) {
                if (sFMiYaMK94T.aNB31q(list)) {
                    i29 = 1048576;
                } else {
                    i29 = 524288;
                }
                i30 |= i29;
            }
            if ((i13 & 128) != 0) {
                i30 |= 12582912;
            } else if ((i11 & 12582912) == 0) {
                if (sFMiYaMK94T.n84TFkA9(i28)) {
                    i20 = 8388608;
                } else {
                    i20 = 4194304;
                }
                i30 |= i20;
            }
            if ((i13 & 256) != 0) {
                i30 |= 100663296;
            } else if ((i11 & 100663296) == 0) {
                if (sFMiYaMK94T.aNB31q(onSetPinClicked)) {
                    i21 = 67108864;
                } else {
                    i21 = 33554432;
                }
                i30 |= i21;
            }
            if ((i13 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                i30 |= 805306368;
            } else if ((i11 & 805306368) == 0) {
                if (sFMiYaMK94T.aNB31q(onCheckBalanceClicked)) {
                    i22 = 536870912;
                } else {
                    i22 = 268435456;
                }
                i30 |= i22;
            }
            i23 = i30;
            if ((1024 & i13) != 0) {
                i24 = i12 | 6;
            } else if ((i12 & 6) == 0) {
                i24 = i12 | (sFMiYaMK94T.aNB31q(onAddBankClicked) ? 4 : 2);
            } else {
                i24 = i12;
            }
            if ((2048 & i13) != 0) {
                i24 |= 48;
            } else if ((i12 & 48) == 0) {
                i24 |= sFMiYaMK94T.aNB31q(onBankAccountClick) ? 32 : 16;
            }
            if ((i13 & 4096) != 0) {
                i24 |= 384;
            } else if ((i12 & 384) == 0) {
                if (sFMiYaMK94T.aNB31q(onViewBanksClicked)) {
                    i25 = 256;
                } else {
                    i25 = 128;
                }
                i24 |= i25;
            }
            i26 = i24;
            if ((306783379 & i23) != 306783378) {
                if (i17 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh2 = jqavh;
                }
                if (i19 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1008409632, i23, i26, "com.paytm.android.pd.tobank.ui.SelfAccounts (RoundedCornerMenuItem.kt:174)");
                }
                androidx.compose.ui.JQAVH jqavh7 = jqavh2;
                float f13 = 24;
                androidx.compose.ui.JQAVH jqavhAXYSYCVY4 = androidx.compose.animation.Bv3FS.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(jqavh2, fxz8mb.GU39Hcg.qLLw0g(12), fxz8mb.GU39Hcg.qLLw0g(8)), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.surface1, sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f13))), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f13))), null, null, 3, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a4 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY4);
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a4, mY3jR4.ivfTYNl());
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
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt9 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                int i319 = (i23 >> 3) & 112;
                int i3110 = i23 << 6;
                htsFy(null, str, title, subtitle, sFMiYaMK94T, i319 | (i3110 & 896) | (i3110 & 7168), 1);
                if (listEmptyList.isEmpty()) {
                    sFMiYaMK94T.rJCQt16(-1205876514);
                    hOK23P5(null, onAddBankClicked, sFMiYaMK94T, (i26 << 3) & 112, 1);
                    sFMiYaMK94T.uYRSwDm();
                    list2 = listEmptyList;
                } else {
                    sFMiYaMK94T.rJCQt16(-1205759985);
                    if (z10) {
                        lastIndex = i28 - 1;
                    } else {
                        lastIndex = CollectionsKt.getLastIndex(listEmptyList);
                    }
                    int i3111 = i23 >> 9;
                    i27 = i3111 & 112;
                    int i3112 = ((i23 >> 18) & 14) | i27 | ((i23 >> 15) & 896) | (i23 & 7168) | (458752 & i3111) | (i3111 & 3670016);
                    int i3113 = i26 << 21;
                    int i3114 = lastIndex;
                    List list6 = listEmptyList;
                    ydGaB1bU(list6, z10, i28, str2, i3114, onSetPinClicked, onCheckBalanceClicked, onAddBankClicked, onBankAccountClick, sFMiYaMK94T, i3112 | (29360128 & i3113) | (i3113 & 234881024));
                    list2 = list6;
                    i28 = i28;
                    sFMiYaMK94T = sFMiYaMK94T;
                    if (i28 < list2.size()) {
                        int size7 = list2.size() - i28;
                        int size8 = list2.size();
                        sFMiYaMK94T.rJCQt16(-1701436975);
                        if ((i23 & 57344) == 16384) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        zN84TFkA9 = sFMiYaMK94T.n84TFkA9(size8) | z11;
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (zN84TFkA9) {
                            objSgXstV = new Function0() { // from class: com.paytm.android.pd.tobank.ui.Kuh1mAB7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return FtRxP0tp.oFBLnx7(onViewBanksClicked, list2, z10);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        } else {
                            objSgXstV = new Function0() { // from class: com.paytm.android.pd.tobank.ui.Kuh1mAB7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return FtRxP0tp.oFBLnx7(onViewBanksClicked, list2, z10);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        nyeBEo(size7, z10, null, (Function0) objSgXstV, sFMiYaMK94T, i27, 4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                }
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh3 = jqavh7;
            } else {
                if (i17 != 0) {
                    jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh2 = jqavh;
                }
                if (i19 != 0) {
                    listEmptyList = CollectionsKt.emptyList();
                } else {
                    listEmptyList = list;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1008409632, i23, i26, "com.paytm.android.pd.tobank.ui.SelfAccounts (RoundedCornerMenuItem.kt:174)");
                }
                androidx.compose.ui.JQAVH jqavh8 = jqavh2;
                float f14 = 24;
                androidx.compose.ui.JQAVH jqavhAXYSYCVY5 = androidx.compose.animation.Bv3FS.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(jqavh2, fxz8mb.GU39Hcg.qLLw0g(12), fxz8mb.GU39Hcg.qLLw0g(8)), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.surface1, sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f14))), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f14))), null, null, 3, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a5 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY5);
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a5, mY3jR5.ivfTYNl());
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
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt10 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                int i3115 = (i23 >> 3) & 112;
                int i3116 = i23 << 6;
                htsFy(null, str, title, subtitle, sFMiYaMK94T, i3115 | (i3116 & 896) | (i3116 & 7168), 1);
                if (listEmptyList.isEmpty()) {
                    sFMiYaMK94T.rJCQt16(-1205876514);
                    hOK23P5(null, onAddBankClicked, sFMiYaMK94T, (i26 << 3) & 112, 1);
                    sFMiYaMK94T.uYRSwDm();
                    list2 = listEmptyList;
                } else {
                    sFMiYaMK94T.rJCQt16(-1205759985);
                    if (z10) {
                        lastIndex = i28 - 1;
                    } else {
                        lastIndex = CollectionsKt.getLastIndex(listEmptyList);
                    }
                    int i3117 = i23 >> 9;
                    i27 = i3117 & 112;
                    int i3118 = ((i23 >> 18) & 14) | i27 | ((i23 >> 15) & 896) | (i23 & 7168) | (458752 & i3117) | (i3117 & 3670016);
                    int i3119 = i26 << 21;
                    int i31110 = lastIndex;
                    List list7 = listEmptyList;
                    ydGaB1bU(list7, z10, i28, str2, i31110, onSetPinClicked, onCheckBalanceClicked, onAddBankClicked, onBankAccountClick, sFMiYaMK94T, i3118 | (29360128 & i3119) | (i3119 & 234881024));
                    list2 = list7;
                    i28 = i28;
                    sFMiYaMK94T = sFMiYaMK94T;
                    if (i28 < list2.size()) {
                        int size9 = list2.size() - i28;
                        int size10 = list2.size();
                        sFMiYaMK94T.rJCQt16(-1701436975);
                        if ((i23 & 57344) == 16384) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        zN84TFkA9 = sFMiYaMK94T.n84TFkA9(size10) | z11;
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        if (zN84TFkA9) {
                            objSgXstV = new Function0() { // from class: com.paytm.android.pd.tobank.ui.Kuh1mAB7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return FtRxP0tp.oFBLnx7(onViewBanksClicked, list2, z10);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        } else {
                            objSgXstV = new Function0() { // from class: com.paytm.android.pd.tobank.ui.Kuh1mAB7
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return FtRxP0tp.oFBLnx7(onViewBanksClicked, list2, z10);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        nyeBEo(size9, z10, null, (Function0) objSgXstV, sFMiYaMK94T, i27, 4);
                    }
                    sFMiYaMK94T.uYRSwDm();
                }
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh3 = jqavh8;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tobank.ui.B7egvu
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FtRxP0tp.gbFHS2(title, subtitle, str, str2, z10, jqavh3, list2, i28, onSetPinClicked, onCheckBalanceClicked, onAddBankClicked, onBankAccountClick, onViewBanksClicked, i11, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i30 |= 3072;
        if ((i13 & 16) != 0) {
            i30 |= 24576;
        } else if ((i11 & 24576) == 0) {
            if (sFMiYaMK94T.rtsRj(z10)) {
                i16 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
            } else {
                i16 = 8192;
            }
            i30 |= i16;
        }
        i17 = i13 & 32;
        if (i17 != 0) {
            i30 |= 196608;
        } else if ((i11 & 196608) == 0) {
            if (sFMiYaMK94T.mTWLV(jqavh)) {
                i18 = 131072;
            } else {
                i18 = 65536;
            }
            i30 |= i18;
        }
        i19 = i13 & 64;
        if (i19 == 0) {
            i30 |= i29;
        } else if ((i11 & 1572864) == 0) {
            if (sFMiYaMK94T.aNB31q(list)) {
                i29 = 1048576;
            } else {
                i29 = 524288;
            }
            i30 |= i29;
        }
        if ((i13 & 128) != 0) {
            i30 |= 12582912;
        } else if ((i11 & 12582912) == 0) {
            if (sFMiYaMK94T.n84TFkA9(i28)) {
                i20 = 8388608;
            } else {
                i20 = 4194304;
            }
            i30 |= i20;
        }
        if ((i13 & 256) != 0) {
            i30 |= 100663296;
        } else if ((i11 & 100663296) == 0) {
            if (sFMiYaMK94T.aNB31q(onSetPinClicked)) {
                i21 = 67108864;
            } else {
                i21 = 33554432;
            }
            i30 |= i21;
        }
        if ((i13 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            i30 |= 805306368;
        } else if ((i11 & 805306368) == 0) {
            if (sFMiYaMK94T.aNB31q(onCheckBalanceClicked)) {
                i22 = 536870912;
            } else {
                i22 = 268435456;
            }
            i30 |= i22;
        }
        i23 = i30;
        if ((1024 & i13) != 0) {
            i24 = i12 | 6;
        } else if ((i12 & 6) == 0) {
            i24 = i12 | (sFMiYaMK94T.aNB31q(onAddBankClicked) ? 4 : 2);
        } else {
            i24 = i12;
        }
        if ((2048 & i13) != 0) {
            i24 |= 48;
        } else if ((i12 & 48) == 0) {
            i24 |= sFMiYaMK94T.aNB31q(onBankAccountClick) ? 32 : 16;
        }
        if ((i13 & 4096) != 0) {
            i24 |= 384;
        } else if ((i12 & 384) == 0) {
            if (sFMiYaMK94T.aNB31q(onViewBanksClicked)) {
                i25 = 256;
            } else {
                i25 = 128;
            }
            i24 |= i25;
        }
        i26 = i24;
        if ((306783379 & i23) != 306783378) {
            if (i17 != 0) {
                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh2 = jqavh;
            }
            if (i19 != 0) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                listEmptyList = list;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1008409632, i23, i26, "com.paytm.android.pd.tobank.ui.SelfAccounts (RoundedCornerMenuItem.kt:174)");
            }
            androidx.compose.ui.JQAVH jqavh9 = jqavh2;
            float f15 = 24;
            androidx.compose.ui.JQAVH jqavhAXYSYCVY6 = androidx.compose.animation.Bv3FS.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(jqavh2, fxz8mb.GU39Hcg.qLLw0g(12), fxz8mb.GU39Hcg.qLLw0g(8)), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.surface1, sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f15))), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f15))), null, null, 3, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a6 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY6);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a6, mY3jR6.ivfTYNl());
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
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt11 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            int i31111 = (i23 >> 3) & 112;
            int i31112 = i23 << 6;
            htsFy(null, str, title, subtitle, sFMiYaMK94T, i31111 | (i31112 & 896) | (i31112 & 7168), 1);
            if (listEmptyList.isEmpty()) {
                sFMiYaMK94T.rJCQt16(-1205876514);
                hOK23P5(null, onAddBankClicked, sFMiYaMK94T, (i26 << 3) & 112, 1);
                sFMiYaMK94T.uYRSwDm();
                list2 = listEmptyList;
            } else {
                sFMiYaMK94T.rJCQt16(-1205759985);
                if (z10) {
                    lastIndex = i28 - 1;
                } else {
                    lastIndex = CollectionsKt.getLastIndex(listEmptyList);
                }
                int i31113 = i23 >> 9;
                i27 = i31113 & 112;
                int i31114 = ((i23 >> 18) & 14) | i27 | ((i23 >> 15) & 896) | (i23 & 7168) | (458752 & i31113) | (i31113 & 3670016);
                int i31115 = i26 << 21;
                int i31116 = lastIndex;
                List list8 = listEmptyList;
                ydGaB1bU(list8, z10, i28, str2, i31116, onSetPinClicked, onCheckBalanceClicked, onAddBankClicked, onBankAccountClick, sFMiYaMK94T, i31114 | (29360128 & i31115) | (i31115 & 234881024));
                list2 = list8;
                i28 = i28;
                sFMiYaMK94T = sFMiYaMK94T;
                if (i28 < list2.size()) {
                    int size11 = list2.size() - i28;
                    int size12 = list2.size();
                    sFMiYaMK94T.rJCQt16(-1701436975);
                    if ((i23 & 57344) == 16384) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zN84TFkA9 = sFMiYaMK94T.n84TFkA9(size12) | z11;
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (zN84TFkA9) {
                        objSgXstV = new Function0() { // from class: com.paytm.android.pd.tobank.ui.Kuh1mAB7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FtRxP0tp.oFBLnx7(onViewBanksClicked, list2, z10);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        objSgXstV = new Function0() { // from class: com.paytm.android.pd.tobank.ui.Kuh1mAB7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FtRxP0tp.oFBLnx7(onViewBanksClicked, list2, z10);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    nyeBEo(size11, z10, null, (Function0) objSgXstV, sFMiYaMK94T, i27, 4);
                }
                sFMiYaMK94T.uYRSwDm();
            }
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh3 = jqavh9;
        } else {
            if (i17 != 0) {
                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh2 = jqavh;
            }
            if (i19 != 0) {
                listEmptyList = CollectionsKt.emptyList();
            } else {
                listEmptyList = list;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1008409632, i23, i26, "com.paytm.android.pd.tobank.ui.SelfAccounts (RoundedCornerMenuItem.kt:174)");
            }
            androidx.compose.ui.JQAVH jqavh10 = jqavh2;
            float f16 = 24;
            androidx.compose.ui.JQAVH jqavhAXYSYCVY7 = androidx.compose.animation.Bv3FS.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(jqavh2, fxz8mb.GU39Hcg.qLLw0g(12), fxz8mb.GU39Hcg.qLLw0g(8)), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.surface1, sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f16))), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f16))), null, null, 3, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a7 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY7);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a7, mY3jR7.ivfTYNl());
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
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt12 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            int i31117 = (i23 >> 3) & 112;
            int i31118 = i23 << 6;
            htsFy(null, str, title, subtitle, sFMiYaMK94T, i31117 | (i31118 & 896) | (i31118 & 7168), 1);
            if (listEmptyList.isEmpty()) {
                sFMiYaMK94T.rJCQt16(-1205876514);
                hOK23P5(null, onAddBankClicked, sFMiYaMK94T, (i26 << 3) & 112, 1);
                sFMiYaMK94T.uYRSwDm();
                list2 = listEmptyList;
            } else {
                sFMiYaMK94T.rJCQt16(-1205759985);
                if (z10) {
                    lastIndex = i28 - 1;
                } else {
                    lastIndex = CollectionsKt.getLastIndex(listEmptyList);
                }
                int i31119 = i23 >> 9;
                i27 = i31119 & 112;
                int i311110 = ((i23 >> 18) & 14) | i27 | ((i23 >> 15) & 896) | (i23 & 7168) | (458752 & i31119) | (i31119 & 3670016);
                int i311111 = i26 << 21;
                int i311112 = lastIndex;
                List list9 = listEmptyList;
                ydGaB1bU(list9, z10, i28, str2, i311112, onSetPinClicked, onCheckBalanceClicked, onAddBankClicked, onBankAccountClick, sFMiYaMK94T, i311110 | (29360128 & i311111) | (i311111 & 234881024));
                list2 = list9;
                i28 = i28;
                sFMiYaMK94T = sFMiYaMK94T;
                if (i28 < list2.size()) {
                    int size13 = list2.size() - i28;
                    int size14 = list2.size();
                    sFMiYaMK94T.rJCQt16(-1701436975);
                    if ((i23 & 57344) == 16384) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    zN84TFkA9 = sFMiYaMK94T.n84TFkA9(size14) | z11;
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (zN84TFkA9) {
                        objSgXstV = new Function0() { // from class: com.paytm.android.pd.tobank.ui.Kuh1mAB7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FtRxP0tp.oFBLnx7(onViewBanksClicked, list2, z10);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    } else {
                        objSgXstV = new Function0() { // from class: com.paytm.android.pd.tobank.ui.Kuh1mAB7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return FtRxP0tp.oFBLnx7(onViewBanksClicked, list2, z10);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    nyeBEo(size13, z10, null, (Function0) objSgXstV, sFMiYaMK94T, i27, 4);
                }
                sFMiYaMK94T.uYRSwDm();
            }
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh3 = jqavh10;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tobank.ui.B7egvu
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FtRxP0tp.gbFHS2(title, subtitle, str, str2, z10, jqavh3, list2, i28, onSetPinClicked, onCheckBalanceClicked, onAddBankClicked, onBankAccountClick, onViewBanksClicked, i11, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
