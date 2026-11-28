package com.paytm.android.chat.ui.components.chat;

import androidx.compose.foundation.layout.BcXKTU;
import androidx.compose.foundation.layout.CPitRVD;
import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.foundation.layout.FjjWA4N;
import androidx.compose.foundation.layout.VaiTyLF;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.material3.IvVqPzQ;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.layout.UvR31Td;
import androidx.compose.ui.platform.S9Hj6Bxi;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class LksRT6 {
    /* JADX WARN: Code duplicated, block: B:100:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:102:0x0320  */
    /* JADX WARN: Code duplicated, block: B:105:0x0333  */
    /* JADX WARN: Code duplicated, block: B:71:0x00df  */
    /* JADX WARN: Code duplicated, block: B:74:0x011b  */
    /* JADX WARN: Code duplicated, block: B:77:0x0127  */
    /* JADX WARN: Code duplicated, block: B:78:0x012b  */
    /* JADX WARN: Code duplicated, block: B:83:0x0158  */
    /* JADX WARN: Code duplicated, block: B:86:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:89:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:90:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:95:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:98:0x0264  */
    public static final void eLbhX59K(String str, String str2, final boolean z10, final Function0 onCtaClick, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        String strAXYSYCVY;
        int i12;
        String str3;
        String strAXYSYCVY2;
        String str4;
        int i13;
        androidx.compose.ui.JQAVH.MY3jR mY3jR;
        int i14;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        float f10;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final String str5;
        Object objSgXstV;
        int i15;
        int i16;
        Intrinsics.checkNotNullParameter(onCtaClick, "onCtaClick");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1360673845);
        if ((i10 & 6) == 0) {
            if ((i11 & 1) == 0) {
                strAXYSYCVY = str;
                if (sFMiYaMK94T.mTWLV(strAXYSYCVY)) {
                    i16 = 4;
                }
                i12 = i16 | i10;
            } else {
                strAXYSYCVY = str;
            }
            i16 = 2;
            i12 = i16 | i10;
        } else {
            strAXYSYCVY = str;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            if ((i11 & 2) == 0) {
                str3 = str2;
                if (sFMiYaMK94T.mTWLV(str3)) {
                    i15 = 32;
                }
                i12 |= i15;
            } else {
                str3 = str2;
            }
            i15 = 16;
            i12 |= i15;
        } else {
            str3 = str2;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= sFMiYaMK94T.rtsRj(z10) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(onCtaClick) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i12 & 1171) == 1170 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
            str5 = strAXYSYCVY;
        } else {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) == 0 || sFMiYaMK94T.q1ORKN()) {
                if ((i11 & 1) != 0) {
                    i12 &= -15;
                    strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_business_widget_text_key, sFMiYaMK94T, 0);
                }
                if ((i11 & 2) != 0) {
                    strAXYSYCVY2 = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_business_widget_cta_key, sFMiYaMK94T, 0);
                    str4 = strAXYSYCVY;
                    i13 = i12 & (-113);
                }
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1360673845, i13, -1, "com.paytm.android.chat.ui.components.chat.GoToBusinessAccNote (GoToBusinessAccNote.kt:38)");
                }
                mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                i14 = Kc.AAnYcst.backgroundOffset2Medium;
                androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(mY3jR, AppUtilKt.rtsRj(i14, sFMiYaMK94T, 0), null, 2, null);
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp);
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
                function2AXYSYCVY = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = mY3jR2.rjljd6i();
                f10 = 8;
                float f11 = 16;
                androidx.compose.ui.JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(Db8eU7XV.qLLw0g(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(f10)), "mlp-go-to-business-note-container");
                UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYaMK94T, 48);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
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
                IvVqPzQ.aXYSYCVY(str4, S9Hj6Bxi.eszJ2B0a(CPitRVD.ivfTYNl(BcXKTU.eszJ2B0a, mY3jR, 1.0f, false, 2, null), "mlp-go-to-business-note-text"), AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), sFMiYaMK94T, i13 & 14, 0, 65528);
                String str6 = str4;
                FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f11)), sFMiYaMK94T, 6);
                sFMiYaMK94T.rJCQt16(1707540800);
                if (z10) {
                    float f12 = 40;
                    int i17 = i13;
                    androidx.compose.ui.JQAVH jqavhUYRSwDm = com.paytm.android.chat.utils.compose.LNd998w.uYRSwDm(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.GU39Hcg.osx7Pl0E(mY3jR, fxz8mb.GU39Hcg.qLLw0g(1), AppUtilKt.rtsRj(Kc.AAnYcst.borderOffset2Strong, sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f12))), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f12))), AppUtilKt.rtsRj(i14, sFMiYaMK94T, 0), null, 2, null), false, 1000L, null, onCtaClick, 5, null);
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.XR9Xco
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return LksRT6.zDWsfFRp((androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYa2 = sFMiYaMK94T;
                    str3 = strAXYSYCVY2;
                    IvVqPzQ.aXYSYCVY(str3, S9Hj6Bxi.eszJ2B0a(Db8eU7XV.qLLw0g(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhUYRSwDm, false, (Function1) objSgXstV, 1, null), fxz8mb.GU39Hcg.qLLw0g(12), fxz8mb.GU39Hcg.qLLw0g(f10)), "mlp-go-to-business-note-cta"), AppUtilKt.rtsRj(Kc.AAnYcst.textPrimaryMedium, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).bsO5Vo(), sFMiYa2, (i17 >> 3) & 14, 0, 65528);
                } else {
                    sFMiYa2 = sFMiYaMK94T;
                    str3 = strAXYSYCVY2;
                }
                sFMiYa2.uYRSwDm();
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                str5 = str6;
            } else {
                sFMiYaMK94T.qLLw0g();
                if ((i11 & 1) != 0) {
                    i12 &= -15;
                }
                if ((i11 & 2) != 0) {
                    i12 &= -113;
                }
            }
            i13 = i12;
            strAXYSYCVY2 = str3;
            str4 = strAXYSYCVY;
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1360673845, i13, -1, "com.paytm.android.chat.ui.components.chat.GoToBusinessAccNote (GoToBusinessAccNote.kt:38)");
            }
            mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            i14 = Kc.AAnYcst.backgroundOffset2Medium;
            androidx.compose.ui.JQAVH jqavhZDWsfFRp2 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(mY3jR, AppUtilKt.rtsRj(i14, sFMiYaMK94T, 0), null, 2, null);
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR4 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR4.yxejkub(), false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp2);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn2, mY3jR5.ivfTYNl());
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
            androidx.compose.foundation.layout.Bv3FS bv3FS2 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i2 = mY3jR4.rjljd6i();
            f10 = 8;
            float f13 = 16;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = S9Hj6Bxi.eszJ2B0a(Db8eU7XV.qLLw0g(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f13), fxz8mb.GU39Hcg.qLLw0g(f10)), "mlp-go-to-business-note-container");
            UvR31Td uvR31TdAXYSYCVY2 = VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i2, sFMiYaMK94T, 48);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a2);
            function0EszJ2B0a2 = mY3jR5.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY2, mY3jR5.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp4, mY3jR5.dUI84());
            function2AXYSYCVY2 = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E4, mY3jR5.osx7Pl0E());
            IvVqPzQ.aXYSYCVY(str4, S9Hj6Bxi.eszJ2B0a(CPitRVD.ivfTYNl(BcXKTU.eszJ2B0a, mY3jR, 1.0f, false, 2, null), "mlp-go-to-business-note-text"), AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), sFMiYaMK94T, i13 & 14, 0, 65528);
            String str7 = str4;
            FjjWA4N.eszJ2B0a(Wg91SLQ.sMxPLer(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f13)), sFMiYaMK94T, 6);
            sFMiYaMK94T.rJCQt16(1707540800);
            if (z10) {
                float f14 = 40;
                int i18 = i13;
                androidx.compose.ui.JQAVH jqavhUYRSwDm2 = com.paytm.android.chat.utils.compose.LNd998w.uYRSwDm(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.GU39Hcg.osx7Pl0E(mY3jR, fxz8mb.GU39Hcg.qLLw0g(1), AppUtilKt.rtsRj(Kc.AAnYcst.borderOffset2Strong, sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f14))), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f14))), AppUtilKt.rtsRj(i14, sFMiYaMK94T, 0), null, 2, null), false, 1000L, null, onCtaClick, 5, null);
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.chat.XR9Xco
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LksRT6.zDWsfFRp((androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYa2 = sFMiYaMK94T;
                str3 = strAXYSYCVY2;
                IvVqPzQ.aXYSYCVY(str3, S9Hj6Bxi.eszJ2B0a(Db8eU7XV.qLLw0g(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhUYRSwDm2, false, (Function1) objSgXstV, 1, null), fxz8mb.GU39Hcg.qLLw0g(12), fxz8mb.GU39Hcg.qLLw0g(f10)), "mlp-go-to-business-note-cta"), AppUtilKt.rtsRj(Kc.AAnYcst.textPrimaryMedium, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).bsO5Vo(), sFMiYa2, (i18 >> 3) & 14, 0, 65528);
            } else {
                sFMiYa2 = sFMiYaMK94T;
                str3 = strAXYSYCVY2;
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            str5 = str7;
        }
        final String str8 = str3;
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.chat.H8UuVVi
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LksRT6.ivfTYNl(str5, str8, z10, onCtaClick, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit ivfTYNl(String str, String str2, boolean z10, Function0 function0, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        eLbhX59K(str, str2, z10, function0, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit zDWsfFRp(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
        return Unit.INSTANCE;
    }
}
