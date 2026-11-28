package com.paytm.android.chat.ui.components.common;

import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.material3.IvVqPzQ;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.graphics.ANa7XE;
import com.paytm.android.chat.utils.AppUtilKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class AliKj1I {
    /* JADX WARN: Code duplicated, block: B:41:0x007c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x007e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0082  */
    /* JADX WARN: Code duplicated, block: B:46:0x0089  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:52:0x012a  */
    /* JADX WARN: Code duplicated, block: B:55:0x0136  */
    /* JADX WARN: Code duplicated, block: B:56:0x013a  */
    /* JADX WARN: Code duplicated, block: B:59:0x0159  */
    /* JADX WARN: Code duplicated, block: B:61:0x0167  */
    /* JADX WARN: Code duplicated, block: B:64:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:68:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:70:? A[RETURN, SYNTHETIC] */
    public static final void eLbhX59K(final String hint, final Function0 onClick, androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        final androidx.compose.ui.JQAVH jqavh2;
        int i13;
        androidx.compose.ui.JQAVH jqavh3;
        Object objSgXstV;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(hint, "hint");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1168677838);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(hint) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(onClick) ? 32 : 16;
        }
        int i14 = i11 & 4;
        if (i14 == 0) {
            if ((i10 & 384) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? 256 : 128;
            }
            i13 = i12;
            if ((i13 & 147) == 146 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i14 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1168677838, i13, -1, "com.paytm.android.chat.ui.components.common.SearchBarButton (SearchBarButton.kt:37)");
                }
                r11p5ikb.W7Cnq5 w7Cnq5IvfTYNl = r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(64));
                androidx.compose.ui.RFQ3AA8 rfq3aa8OZ7qYn = androidx.compose.ui.RFQ3AA8.eszJ2B0a.oZ7qYn();
                androidx.compose.ui.JQAVH jqavhQ1ORKN = com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(androidx.compose.foundation.GU39Hcg.osx7Pl0E(androidx.compose.foundation.N1vNRFSd.eLbhX59K(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.backgroundNeutralInverse, sFMiYaMK94T, 0), w7Cnq5IvfTYNl), fxz8mb.GU39Hcg.qLLw0g(1), ANa7XE.uTIfLNK0(AppUtilKt.rtsRj(Kc.AAnYcst.borderPrimaryStrong, sFMiYaMK94T, 0), 0.3f, 0.0f, 0.0f, 0.0f, 14, null), w7Cnq5IvfTYNl), false, null, onClick, 3, null);
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.IMpOqqn
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return AliKj1I.zDWsfFRp((androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhQLLw0g = Db8eU7XV.qLLw0g(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQ1ORKN, false, (Function1) objSgXstV, 1, null), fxz8mb.GU39Hcg.qLLw0g(16), fxz8mb.GU39Hcg.qLLw0g(18));
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(rfq3aa8OZ7qYn, false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g);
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
                function2AXYSYCVY = mY3jR.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
                androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.ui.JQAVH jqavh4 = jqavh3;
                IvVqPzQ.aXYSYCVY(hint, null, AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralMedium, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K(), sFMiYa2, i13 & 14, 3120, 55290);
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh2 = jqavh4;
            } else {
                sFMiYaMK94T.qLLw0g();
                sFMiYa2 = sFMiYaMK94T;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.PGzD6265
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return AliKj1I.ivfTYNl(hint, onClick, jqavh2, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 384;
        jqavh2 = jqavh;
        i13 = i12;
        if ((i13 & 147) == 146) {
            if (i14 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1168677838, i13, -1, "com.paytm.android.chat.ui.components.common.SearchBarButton (SearchBarButton.kt:37)");
            }
            r11p5ikb.W7Cnq5 w7Cnq5IvfTYNl2 = r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(64));
            androidx.compose.ui.RFQ3AA8 rfq3aa8OZ7qYn2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a.oZ7qYn();
            androidx.compose.ui.JQAVH jqavhQ1ORKN2 = com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(androidx.compose.foundation.GU39Hcg.osx7Pl0E(androidx.compose.foundation.N1vNRFSd.eLbhX59K(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.backgroundNeutralInverse, sFMiYaMK94T, 0), w7Cnq5IvfTYNl2), fxz8mb.GU39Hcg.qLLw0g(1), ANa7XE.uTIfLNK0(AppUtilKt.rtsRj(Kc.AAnYcst.borderPrimaryStrong, sFMiYaMK94T, 0), 0.3f, 0.0f, 0.0f, 0.0f, 14, null), w7Cnq5IvfTYNl2), false, null, onClick, 3, null);
            sFMiYaMK94T.rJCQt16(1849434622);
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.IMpOqqn
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AliKj1I.zDWsfFRp((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhQLLw0g2 = Db8eU7XV.qLLw0g(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQ1ORKN2, false, (Function1) objSgXstV, 1, null), fxz8mb.GU39Hcg.qLLw0g(16), fxz8mb.GU39Hcg.qLLw0g(18));
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(rfq3aa8OZ7qYn2, false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g2);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn2, mY3jR2.ivfTYNl());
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
            androidx.compose.foundation.layout.Bv3FS bv3FS2 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.ui.JQAVH jqavh5 = jqavh3;
            IvVqPzQ.aXYSYCVY(hint, null, AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralMedium, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K(), sFMiYa2, i13 & 14, 3120, 55290);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh2 = jqavh5;
        } else {
            if (i14 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1168677838, i13, -1, "com.paytm.android.chat.ui.components.common.SearchBarButton (SearchBarButton.kt:37)");
            }
            r11p5ikb.W7Cnq5 w7Cnq5IvfTYNl3 = r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(64));
            androidx.compose.ui.RFQ3AA8 rfq3aa8OZ7qYn3 = androidx.compose.ui.RFQ3AA8.eszJ2B0a.oZ7qYn();
            androidx.compose.ui.JQAVH jqavhQ1ORKN3 = com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(androidx.compose.foundation.GU39Hcg.osx7Pl0E(androidx.compose.foundation.N1vNRFSd.eLbhX59K(Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), AppUtilKt.rtsRj(Kc.AAnYcst.backgroundNeutralInverse, sFMiYaMK94T, 0), w7Cnq5IvfTYNl3), fxz8mb.GU39Hcg.qLLw0g(1), ANa7XE.uTIfLNK0(AppUtilKt.rtsRj(Kc.AAnYcst.borderPrimaryStrong, sFMiYaMK94T, 0), 0.3f, 0.0f, 0.0f, 0.0f, 14, null), w7Cnq5IvfTYNl3), false, null, onClick, 3, null);
            sFMiYaMK94T.rJCQt16(1849434622);
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.common.IMpOqqn
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AliKj1I.zDWsfFRp((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhQLLw0g3 = Db8eU7XV.qLLw0g(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQ1ORKN3, false, (Function1) objSgXstV, 1, null), fxz8mb.GU39Hcg.qLLw0g(16), fxz8mb.GU39Hcg.qLLw0g(18));
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(rfq3aa8OZ7qYn3, false);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhQLLw0g3);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn3, mY3jR3.ivfTYNl());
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
            androidx.compose.foundation.layout.Bv3FS bv3FS3 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.ui.JQAVH jqavh6 = jqavh3;
            IvVqPzQ.aXYSYCVY(hint, null, AppUtilKt.rtsRj(Kc.AAnYcst.textNeutralMedium, sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eLbhX59K(), sFMiYa2, i13 & 14, 3120, 55290);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh2 = jqavh6;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.common.PGzD6265
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AliKj1I.ivfTYNl(hint, onClick, jqavh2, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit ivfTYNl(String str, Function0 function0, androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        eLbhX59K(str, function0, jqavh, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit zDWsfFRp(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
        return Unit.INSTANCE;
    }
}
