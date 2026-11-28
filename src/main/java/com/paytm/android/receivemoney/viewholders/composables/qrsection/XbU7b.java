package com.paytm.android.receivemoney.viewholders.composables.qrsection;

import Tm.Ulw.WLAGPlVMjw;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.platform.S9Hj6Bxi;
import com.paytm.network.utils.RedirectTrail;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class XbU7b {
    public static final Unit dUI84(D4.MY3jR mY3jR, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, mY3jR.getBankName());
        return Unit.INSTANCE;
    }

    public static final Unit oZ7qYn(String str, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
        return Unit.INSTANCE;
    }

    public static final Unit qLLw0g(D4.MY3jR mY3jR, androidx.compose.ui.JQAVH jqavh, boolean z10, Function1 function1, Function0 function0, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        osx7Pl0E(mY3jR, jqavh, z10, function1, function0, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit rjljd6i(Boolean bool, Function1 function1, D4.MY3jR mY3jR) {
        if (bool.booleanValue()) {
            function1.invoke(new C4.AAnYcst(mY3jR.getBankAccRefId()));
        } else {
            function1.invoke(new C4.RFQ3AA8(mY3jR.getBankAccRefId()));
        }
        return Unit.INSTANCE;
    }

    public static final com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR zPJpxWz(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return it2.e13FQ6(true).asrpyB(false);
    }

    public static final void osx7Pl0E(final D4.MY3jR bankData, androidx.compose.ui.JQAVH jqavh, boolean z10, final Function1 onPerformBankOperation, final Function0 onChangeDefaultBank, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.JQAVH jqavh2;
        int i13;
        boolean z11;
        String strAXYSYCVY;
        final androidx.compose.ui.JQAVH jqavh3;
        final boolean z12;
        Intrinsics.checkNotNullParameter(bankData, "bankData");
        Intrinsics.checkNotNullParameter(onPerformBankOperation, "onPerformBankOperation");
        Intrinsics.checkNotNullParameter(onChangeDefaultBank, "onChangeDefaultBank");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(2102613392);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(bankData) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i14 = i11 & 2;
        if (i14 != 0) {
            i12 |= 48;
            jqavh2 = jqavh;
        } else {
            jqavh2 = jqavh;
            if ((i10 & 48) == 0) {
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? 32 : 16;
            }
        }
        int i15 = i11 & 4;
        if (i15 != 0) {
            i12 |= 384;
            z11 = z10;
            i13 = 16;
        } else {
            i13 = 16;
            if ((i10 & 384) == 0) {
                z11 = z10;
                i12 |= sFMiYaMK94T.rtsRj(z11) ? 256 : 128;
            } else {
                z11 = z10;
            }
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(onPerformBankOperation) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 16) != 0) {
            i12 |= 24576;
        } else if ((i10 & 24576) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(onChangeDefaultBank) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        int i16 = i12;
        if ((i16 & 9363) == 9362 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            z12 = z11;
            jqavh3 = jqavh2;
        } else {
            androidx.compose.ui.JQAVH jqavh4 = i14 != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh2;
            if (i15 != 0) {
                z11 = false;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(2102613392, i16, -1, "com.paytm.android.receivemoney.viewholders.composables.qrsection.BankDetails (BankDetails.kt:56)");
            }
            final String strAXYSYCVY2 = yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_a11y_loading, sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh4, 0.0f, 1, null);
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bAXYSYCVY = n1vNRFSd.aXYSYCVY();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(xbU7bAXYSYCVY, mY3jR.rjljd6i(), sFMiYaMK94T, 54);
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
            androidx.compose.ui.JQAVH jqavhJAM6dcNA = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(mY3jR3, 0.0f, fxz8mb.GU39Hcg.qLLw0g(5), 1, null), fxz8mb.GU39Hcg.qLLw0g(32));
            float fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(1);
            sFMiYaMK94T.rJCQt16(1096757180);
            long jDUI84 = z11 ? com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0) : androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4292927712L);
            sFMiYaMK94T.uYRSwDm();
            float f10 = 4;
            androidx.compose.ui.JQAVH jqavhZPJpxWz = androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(androidx.compose.foundation.GU39Hcg.osx7Pl0E(jqavhJAM6dcNA, fQLLw0g, jDUI84, r11p5ikb.GU39Hcg.oZ7qYn()), fxz8mb.GU39Hcg.qLLw0g(f10));
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR.ivfTYNl(), false);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZPJpxWz);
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
            boolean z13 = z11;
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR2.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            com.paytm.utility.imagelib.compose.HicDZW hicDZW = com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a;
            String bankLogoUrl = bankData.getBankLogoUrl();
            if (bankLogoUrl == null) {
                bankLogoUrl = "";
            }
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR3, 0.0f, 1, null);
            sFMiYaMK94T.rJCQt16(-1246352522);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR4 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR4.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: com.paytm.android.receivemoney.viewholders.composables.qrsection.MY3jR
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return XbU7b.zPJpxWz((com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            W7Cnq5 w7Cnq5 = W7Cnq5.eszJ2B0a;
            hicDZW.oZ7qYn(bankLogoUrl, null, (Function1) objSgXstV, "", jqavhOsx7Pl0E3, w7Cnq5.eszJ2B0a(), w7Cnq5.aXYSYCVY(), null, null, 0.0f, null, null, sFMiYaMK94T, 1797504, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY << 6, 3970);
            sFMiYaMK94T.dUI84();
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(8)), sFMiYaMK94T, 6);
            androidx.compose.ui.JQAVH jqavhETQUrp = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(mY3jR3, null, false, 3, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.aXYSYCVY(), mY3jR.qLLw0g(), sFMiYaMK94T, 6);
            int iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhETQUrp);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E4, mY3jR2.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(-1246318436);
            int i17 = i16 & 14;
            boolean z14 = i17 == 4;
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z14 || objSgXstV2 == mY3jR4.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: com.paytm.android.receivemoney.viewholders.composables.qrsection.AAnYcst
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return XbU7b.dUI84(bankData, (androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = com.paytm.android.pd.common.compose.RkdvoZ.zDWsfFRp(androidx.compose.ui.semantics.VVpVRy.eLbhX59K(mY3jR3, true, (Function1) objSgXstV2), false, onChangeDefaultBank, 1, null);
            String str = WLAGPlVMjw.zNsLUV;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(jqavhZDWsfFRp, str);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR.rjljd6i(), sFMiYaMK94T, 48);
            int iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdAXYSYCVY2, mY3jR2.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp4, mY3jR2.dUI84());
            Function2 function2AXYSYCVY4 = mY3jR2.aXYSYCVY();
            if (sFMiYaEszJ2B0a4.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a4.sgXstV(), Integer.valueOf(iEszJ2B0a4))) {
                sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E5, mY3jR2.osx7Pl0E());
            com.paytm.android.pd.common.compose.LNd998w.zDWsfFRp(bankData.getBankName(), bcXKTU.eszJ2B0a(S9Hj6Bxi.eszJ2B0a(mY3jR3, str), 1.0f, false), 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a(), false, 1, null, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).bsO5Vo(), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(z13 ? Kc.AAnYcst.textNeutralStrong : Kc.AAnYcst.textUniversalDark, sFMiYaMK94T, 0), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYaMK94T, 0, 3120, 55292);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(f10)), sFMiYaMK94T, 6);
            androidx.compose.foundation.O0DWnU.aXYSYCVY(yse280u.Lx1jI.aXYSYCVY(androidx.compose.ui.graphics.vector.LNd998w.qLLw0g, Kc.N1vNRFSd.arrow_down, sFMiYaMK94T, 6), null, S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(i13)), "tag_down_arrow"), null, null, 0.0f, androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, com.paytm.android.pd.tomobile.W7Cnq5.dUI84(z13 ? Kc.AAnYcst.iconNeutralStrong : Kc.AAnYcst.iconUniversalDark, sFMiYaMK94T, 0), 0, 2, null), sFMiYaMK94T, 432, 56);
            sFMiYaMK94T = sFMiYaMK94T;
            sFMiYaMK94T.dUI84();
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR3, fxz8mb.GU39Hcg.qLLw0g(2)), sFMiYaMK94T, 6);
            if (bankData.isLoading()) {
                sFMiYaMK94T.rJCQt16(20364062);
                androidx.compose.ui.JQAVH jqavhOyaOvpOs = androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR3, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 13, null), fxz8mb.GU39Hcg.qLLw0g(60), fxz8mb.GU39Hcg.qLLw0g(10));
                sFMiYaMK94T.rJCQt16(-1246262604);
                boolean zMTWLV = sFMiYaMK94T.mTWLV(strAXYSYCVY2);
                Object objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (zMTWLV || objSgXstV3 == mY3jR4.eszJ2B0a()) {
                    objSgXstV3 = new Function1() { // from class: com.paytm.android.receivemoney.viewholders.composables.qrsection.RFQ3AA8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return XbU7b.oZ7qYn(strAXYSYCVY2, (androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                com.paytm.android.pd.tobank.ui.AfGFIA.rjljd6i(null, null, ((Boolean) sFMiYaMK94T.gA0EO(com.paytm.android.pd.tobank.ui.IMpOqqn.ivfTYNl())).booleanValue() ? "paytm_loader_inverse.lottie" : "paytm_loader_brand.lottie", false, false, 0, false, IntCompanionObject.MAX_VALUE, androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhOyaOvpOs, false, (Function1) objSgXstV3, 1, null), sFMiYaMK94T, 12582912, 123);
                sFMiYaMK94T = sFMiYaMK94T;
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(20940290);
                final Boolean boolIsMPinSet = bankData.isMPinSet();
                if (boolIsMPinSet != null) {
                    if (boolIsMPinSet.booleanValue()) {
                        sFMiYaMK94T.rJCQt16(21023835);
                        strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_check_balance, sFMiYaMK94T, 0);
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        sFMiYaMK94T.rJCQt16(21117889);
                        strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_set_pin, sFMiYaMK94T, 0);
                        sFMiYaMK94T.uYRSwDm();
                    }
                    String amount = bankData.getAmount();
                    if (amount == null || amount.length() == 0) {
                        sFMiYaMK94T.rJCQt16(21868585);
                        androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl = androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).n84TFkA9(), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.textPrimaryMedium, sFMiYaMK94T, 0), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null);
                        sFMiYaMK94T.rJCQt16(-1246208864);
                        boolean zMTWLV2 = sFMiYaMK94T.mTWLV(boolIsMPinSet) | ((i16 & 7168) == 2048) | (i17 == 4);
                        Object objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (zMTWLV2 || objSgXstV4 == mY3jR4.eszJ2B0a()) {
                            objSgXstV4 = new Function0() { // from class: com.paytm.android.receivemoney.viewholders.composables.qrsection.LNd998w
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return XbU7b.rjljd6i(boolIsMPinSet, onPerformBankOperation, bankData);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.material3.IvVqPzQ.aXYSYCVY(strAXYSYCVY, S9Hj6Bxi.eszJ2B0a(com.paytm.android.pd.common.compose.RkdvoZ.zDWsfFRp(mY3jR3, false, (Function0) objSgXstV4, 1, null), strAXYSYCVY), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3IvfTYNl, sFMiYaMK94T, 0, 0, 65532);
                        sFMiYaMK94T = sFMiYaMK94T;
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        sFMiYaMK94T.rJCQt16(21274315);
                        androidx.compose.material3.IvVqPzQ.aXYSYCVY(bankData.getAmount(), S9Hj6Bxi.eszJ2B0a(mY3jR3, AddMoneyConstants.PPB_BALANCE), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).oyaOvpOs(), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(z13 ? Kc.AAnYcst.textNeutralStrong : Kc.AAnYcst.textUniversalDark, sFMiYaMK94T, 0), 0L, null, null, null, null, null, fxz8mb.XR9Xco.eszJ2B0a(-0.01f, fxz8mb.H8UuVVi.aXYSYCVY.aXYSYCVY()), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777086, null), sFMiYaMK94T, 48, 0, 65532);
                        sFMiYaMK94T = sFMiYaMK94T;
                        sFMiYaMK94T.uYRSwDm();
                    }
                }
                sFMiYaMK94T.uYRSwDm();
            }
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh3 = jqavh4;
            z12 = z13;
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.receivemoney.viewholders.composables.qrsection.N1vNRFSd
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return XbU7b.qLLw0g(bankData, jqavh3, z12, onPerformBankOperation, onChangeDefaultBank, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
