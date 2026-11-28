package com.paytm.android.pd.tobank.ui;

import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.WEiZIW;
import com.paytm.android.pd.tobank.states.ComposeList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class MCUSO {
    public static final Unit dUI84(int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        osx7Pl0E(sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:102:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:106:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:110:0x03c2  */
    /* JADX WARN: Code duplicated, block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0053  */
    /* JADX WARN: Code duplicated, block: B:28:0x0057  */
    /* JADX WARN: Code duplicated, block: B:30:0x005b  */
    /* JADX WARN: Code duplicated, block: B:32:0x0061  */
    /* JADX WARN: Code duplicated, block: B:33:0x0064  */
    /* JADX WARN: Code duplicated, block: B:41:0x007d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x007f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0083  */
    /* JADX WARN: Code duplicated, block: B:46:0x008a  */
    /* JADX WARN: Code duplicated, block: B:49:0x0108  */
    /* JADX WARN: Code duplicated, block: B:52:0x0114  */
    /* JADX WARN: Code duplicated, block: B:53:0x0118  */
    /* JADX WARN: Code duplicated, block: B:56:0x0137  */
    /* JADX WARN: Code duplicated, block: B:58:0x0145  */
    /* JADX WARN: Code duplicated, block: B:62:0x016d  */
    /* JADX WARN: Code duplicated, block: B:64:0x0175  */
    /* JADX WARN: Code duplicated, block: B:67:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:68:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:71:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:72:0x01de  */
    /* JADX WARN: Code duplicated, block: B:75:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:77:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:80:0x0216  */
    /* JADX WARN: Code duplicated, block: B:82:0x021e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0253  */
    /* JADX WARN: Code duplicated, block: B:88:0x025f  */
    /* JADX WARN: Code duplicated, block: B:89:0x0263  */
    /* JADX WARN: Code duplicated, block: B:92:0x0282  */
    /* JADX WARN: Code duplicated, block: B:94:0x0290  */
    /* JADX WARN: Code duplicated, block: B:97:0x02b9  */
    public static final void oZ7qYn(final ComposeList tabs, androidx.compose.ui.JQAVH jqavh, final Function2 onFilterClick, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.JQAVH jqavh2;
        int i13;
        int i14;
        androidx.compose.ui.JQAVH jqavh3;
        float f10;
        Object obj;
        float f11;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        androidx.compose.foundation.layout.BcXKTU bcXKTU;
        final int i15;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final androidx.compose.ui.JQAVH jqavh4;
        final p158f4.RFQ3AA8 rfq3aa8;
        androidx.compose.ui.JQAVH jqavhZDWsfFRp;
        androidx.compose.ui.JQAVH jqavhELbhX59K;
        boolean z10;
        boolean zN84TFkA9;
        Object objSgXstV;
        boolean zANB31q;
        Object objSgXstV2;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        Object objSgXstV3;
        androidx.compose.ui.text.ZTkvew3 zTkvew3EszJ2B0a;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        Intrinsics.checkNotNullParameter(onFilterClick, "onFilterClick");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-889363702);
        int i16 = 1;
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(tabs) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i17 = i11 & 2;
        if (i17 == 0) {
            if ((i10 & 48) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? 32 : 16;
            }
            if ((i11 & 4) != 0) {
                i12 |= 384;
            } else if ((i10 & 384) == 0) {
                if (sFMiYaMK94T.aNB31q(onFilterClick)) {
                    i13 = 256;
                } else {
                    i13 = 128;
                }
                i12 |= i13;
            }
            i14 = i12;
            if ((i14 & 147) == 146 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i17 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-889363702, i14, -1, "com.paytm.android.pd.tobank.ui.FilterTabs (ToBankScreenComponents.kt:50)");
                }
                androidx.compose.ui.JQAVH jqavh5 = jqavh3;
                f10 = 0.0f;
                obj = null;
                f11 = 24;
                androidx.compose.ui.JQAVH jqavhZPJpxWz = androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(jqavh3, 0.0f, fxz8mb.GU39Hcg.qLLw0g(16), 0.0f, 0.0f, 13, null), 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(40)), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f11))), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.backgroundSegmentedControl, sFMiYaMK94T, 0), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(2));
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.zDWsfFRp(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 54);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZPJpxWz);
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
                bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(1282967927);
                i15 = 0;
                for (Object obj2 : tabs) {
                    int i18 = i15 + 1;
                    if (i15 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    rfq3aa8 = (p158f4.RFQ3AA8) obj2;
                    sFMiYaMK94T.rJCQt16(1282971283);
                    androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    androidx.compose.foundation.layout.BcXKTU bcXKTU2 = bcXKTU;
                    jqavhZDWsfFRp = androidx.compose.foundation.layout.Wg91SLQ.zDWsfFRp(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, mY3jR2, 1.0f, false, 2, null), f10, i16, obj);
                    sFMiYaMK94T.rJCQt16(1282972071);
                    if (rfq3aa8.osx7Pl0E()) {
                        jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhZDWsfFRp, com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.backgroundNeutralInverse, sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f11)));
                    } else {
                        jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhZDWsfFRp, androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl(), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f11)));
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-409997538);
                    boolean zANB31q2 = sFMiYaMK94T.aNB31q(rfq3aa8);
                    if ((i14 & 896) == 256) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    zN84TFkA9 = zANB31q2 | z10 | sFMiYaMK94T.n84TFkA9(i15);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    if (zN84TFkA9 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function0() { // from class: com.paytm.android.pd.tobank.ui.ZIAa4n
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MCUSO.zPJpxWz(rfq3aa8, onFilterClick, i15);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp2 = com.paytm.android.pd.common.compose.RkdvoZ.zDWsfFRp(jqavhELbhX59K, false, (Function0) objSgXstV, 1, obj);
                    sFMiYaMK94T.rJCQt16(-409992130);
                    zANB31q = sFMiYaMK94T.aNB31q(rfq3aa8);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (zANB31q || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Function1() { // from class: com.paytm.android.pd.tobank.ui.FjjWA4N
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return MCUSO.qLLw0g(rfq3aa8, (androidx.compose.ui.semantics.XR9Xco) obj3);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp3 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp2, false, (Function1) objSgXstV2, 1, obj);
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp3);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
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
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn, mY3jR3.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
                    function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    sFMiYaMK94T.rJCQt16(1477548666);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV3 = new Function1() { // from class: com.paytm.android.pd.tobank.ui.Ctz0A
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj3) {
                                return MCUSO.q1ORKN((androidx.compose.ui.semantics.XR9Xco) obj3);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.semantics.VVpVRy.eszJ2B0a(mY3jR2, (Function1) objSgXstV3);
                    String strIvfTYNl = rfq3aa8.ivfTYNl();
                    if (rfq3aa8.osx7Pl0E()) {
                        sFMiYaMK94T.rJCQt16(-1440538670);
                        zTkvew3EszJ2B0a = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).zDWsfFRp();
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        sFMiYaMK94T.rJCQt16(-1440444678);
                        zTkvew3EszJ2B0a = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a();
                        sFMiYaMK94T.uYRSwDm();
                    }
                    androidx.compose.runtime.SFMiYa sFMiYa3 = sFMiYaMK94T;
                    androidx.compose.material.HTDmd.aXYSYCVY(strIvfTYNl, jqavhEszJ2B0a, 0L, 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3EszJ2B0a, com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYa3, 0, 0, 65020);
                    sFMiYa3.dUI84();
                    sFMiYaMK94T = sFMiYa3;
                    i15 = i18;
                    bcXKTU = bcXKTU2;
                    obj = null;
                    f11 = f11;
                    i16 = 1;
                    f10 = 0.0f;
                }
                sFMiYa2 = sFMiYaMK94T;
                sFMiYa2.uYRSwDm();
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
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tobank.ui.OhhnIqrf
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        return MCUSO.rjljd6i(tabs, jqavh4, onFilterClick, i10, i11, (androidx.compose.runtime.SFMiYa) obj3, ((Integer) obj4).intValue());
                    }
                });
            }
        }
        i12 |= 48;
        jqavh2 = jqavh;
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            if (sFMiYaMK94T.aNB31q(onFilterClick)) {
                i13 = 256;
            } else {
                i13 = 128;
            }
            i12 |= i13;
        }
        i14 = i12;
        if ((i14 & 147) == 146) {
            if (i17 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-889363702, i14, -1, "com.paytm.android.pd.tobank.ui.FilterTabs (ToBankScreenComponents.kt:50)");
            }
            androidx.compose.ui.JQAVH jqavh6 = jqavh3;
            f10 = 0.0f;
            obj = null;
            f11 = 24;
            androidx.compose.ui.JQAVH jqavhZPJpxWz2 = androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(jqavh3, 0.0f, fxz8mb.GU39Hcg.qLLw0g(16), 0.0f, 0.0f, 13, null), 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(40)), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f11))), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.backgroundSegmentedControl, sFMiYaMK94T, 0), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(2));
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.zDWsfFRp(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 54);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZPJpxWz2);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY2, mY3jR4.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR4.dUI84());
            function2AXYSYCVY = mY3jR4.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR4.osx7Pl0E());
            bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(1282967927);
            i15 = 0;
            while (r2.hasNext()) {
                int i19 = i15 + 1;
                if (i15 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                rfq3aa8 = (p158f4.RFQ3AA8) obj2;
                sFMiYaMK94T.rJCQt16(1282971283);
                androidx.compose.ui.JQAVH.MY3jR mY3jR5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.foundation.layout.BcXKTU bcXKTU3 = bcXKTU;
                jqavhZDWsfFRp = androidx.compose.foundation.layout.Wg91SLQ.zDWsfFRp(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, mY3jR5, 1.0f, false, 2, null), f10, i16, obj);
                sFMiYaMK94T.rJCQt16(1282972071);
                if (rfq3aa8.osx7Pl0E()) {
                    jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhZDWsfFRp, com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.backgroundNeutralInverse, sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f11)));
                } else {
                    jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhZDWsfFRp, androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl(), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f11)));
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-409997538);
                boolean zANB31q3 = sFMiYaMK94T.aNB31q(rfq3aa8);
                if ((i14 & 896) == 256) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zN84TFkA9 = zANB31q3 | z10 | sFMiYaMK94T.n84TFkA9(i15);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (zN84TFkA9) {
                    objSgXstV = new Function0() { // from class: com.paytm.android.pd.tobank.ui.ZIAa4n
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MCUSO.zPJpxWz(rfq3aa8, onFilterClick, i15);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new Function0() { // from class: com.paytm.android.pd.tobank.ui.ZIAa4n
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MCUSO.zPJpxWz(rfq3aa8, onFilterClick, i15);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp4 = com.paytm.android.pd.common.compose.RkdvoZ.zDWsfFRp(jqavhELbhX59K, false, (Function0) objSgXstV, 1, obj);
                sFMiYaMK94T.rJCQt16(-409992130);
                zANB31q = sFMiYaMK94T.aNB31q(rfq3aa8);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zANB31q) {
                    objSgXstV2 = new Function1() { // from class: com.paytm.android.pd.tobank.ui.FjjWA4N
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return MCUSO.qLLw0g(rfq3aa8, (androidx.compose.ui.semantics.XR9Xco) obj3);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new Function1() { // from class: com.paytm.android.pd.tobank.ui.FjjWA4N
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return MCUSO.qLLw0g(rfq3aa8, (androidx.compose.ui.semantics.XR9Xco) obj3);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp5 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp4, false, (Function1) objSgXstV2, 1, obj);
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp5);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR6 = androidx.compose.ui.node.W7Cnq5.dUI84;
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn2, mY3jR6.ivfTYNl());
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
                androidx.compose.foundation.layout.Bv3FS bv3FS2 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(1477548666);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV3 = new Function1() { // from class: com.paytm.android.pd.tobank.ui.Ctz0A
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return MCUSO.q1ORKN((androidx.compose.ui.semantics.XR9Xco) obj3);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = androidx.compose.ui.semantics.VVpVRy.eszJ2B0a(mY3jR5, (Function1) objSgXstV3);
                String strIvfTYNl2 = rfq3aa8.ivfTYNl();
                if (rfq3aa8.osx7Pl0E()) {
                    sFMiYaMK94T.rJCQt16(-1440538670);
                    zTkvew3EszJ2B0a = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).zDWsfFRp();
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(-1440444678);
                    zTkvew3EszJ2B0a = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a();
                    sFMiYaMK94T.uYRSwDm();
                }
                androidx.compose.runtime.SFMiYa sFMiYa4 = sFMiYaMK94T;
                androidx.compose.material.HTDmd.aXYSYCVY(strIvfTYNl2, jqavhEszJ2B0a2, 0L, 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3EszJ2B0a, com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYa4, 0, 0, 65020);
                sFMiYa4.dUI84();
                sFMiYaMK94T = sFMiYa4;
                i15 = i19;
                bcXKTU = bcXKTU3;
                obj = null;
                f11 = f11;
                i16 = 1;
                f10 = 0.0f;
            }
            sFMiYa2 = sFMiYaMK94T;
            sFMiYa2.uYRSwDm();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh6;
        } else {
            if (i17 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-889363702, i14, -1, "com.paytm.android.pd.tobank.ui.FilterTabs (ToBankScreenComponents.kt:50)");
            }
            androidx.compose.ui.JQAVH jqavh7 = jqavh3;
            f10 = 0.0f;
            obj = null;
            f11 = 24;
            androidx.compose.ui.JQAVH jqavhZPJpxWz3 = androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(jqavh3, 0.0f, fxz8mb.GU39Hcg.qLLw0g(16), 0.0f, 0.0f, 13, null), 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(40)), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f11))), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.backgroundSegmentedControl, sFMiYaMK94T, 0), null, 2, null), fxz8mb.GU39Hcg.qLLw0g(2));
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY3 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.zDWsfFRp(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 54);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZPJpxWz3);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY3, mY3jR7.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR7.dUI84());
            function2AXYSYCVY = mY3jR7.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR7.osx7Pl0E());
            bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(1282967927);
            i15 = 0;
            while (r2.hasNext()) {
                int i110 = i15 + 1;
                if (i15 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                rfq3aa8 = (p158f4.RFQ3AA8) obj2;
                sFMiYaMK94T.rJCQt16(1282971283);
                androidx.compose.ui.JQAVH.MY3jR mY3jR8 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.foundation.layout.BcXKTU bcXKTU4 = bcXKTU;
                jqavhZDWsfFRp = androidx.compose.foundation.layout.Wg91SLQ.zDWsfFRp(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, mY3jR8, 1.0f, false, 2, null), f10, i16, obj);
                sFMiYaMK94T.rJCQt16(1282972071);
                if (rfq3aa8.osx7Pl0E()) {
                    jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhZDWsfFRp, com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.backgroundNeutralInverse, sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f11)));
                } else {
                    jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(jqavhZDWsfFRp, androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl(), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f11)));
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-409997538);
                boolean zANB31q4 = sFMiYaMK94T.aNB31q(rfq3aa8);
                if ((i14 & 896) == 256) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                zN84TFkA9 = zANB31q4 | z10 | sFMiYaMK94T.n84TFkA9(i15);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (zN84TFkA9) {
                    objSgXstV = new Function0() { // from class: com.paytm.android.pd.tobank.ui.ZIAa4n
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MCUSO.zPJpxWz(rfq3aa8, onFilterClick, i15);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                } else {
                    objSgXstV = new Function0() { // from class: com.paytm.android.pd.tobank.ui.ZIAa4n
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MCUSO.zPJpxWz(rfq3aa8, onFilterClick, i15);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp6 = com.paytm.android.pd.common.compose.RkdvoZ.zDWsfFRp(jqavhELbhX59K, false, (Function0) objSgXstV, 1, obj);
                sFMiYaMK94T.rJCQt16(-409992130);
                zANB31q = sFMiYaMK94T.aNB31q(rfq3aa8);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zANB31q) {
                    objSgXstV2 = new Function1() { // from class: com.paytm.android.pd.tobank.ui.FjjWA4N
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return MCUSO.qLLw0g(rfq3aa8, (androidx.compose.ui.semantics.XR9Xco) obj3);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                } else {
                    objSgXstV2 = new Function1() { // from class: com.paytm.android.pd.tobank.ui.FjjWA4N
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return MCUSO.qLLw0g(rfq3aa8, (androidx.compose.ui.semantics.XR9Xco) obj3);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp7 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp6, false, (Function1) objSgXstV2, 1, obj);
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp7);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR9 = androidx.compose.ui.node.W7Cnq5.dUI84;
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn3, mY3jR9.ivfTYNl());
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
                androidx.compose.foundation.layout.Bv3FS bv3FS3 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(1477548666);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV3 = new Function1() { // from class: com.paytm.android.pd.tobank.ui.Ctz0A
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj3) {
                            return MCUSO.q1ORKN((androidx.compose.ui.semantics.XR9Xco) obj3);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = androidx.compose.ui.semantics.VVpVRy.eszJ2B0a(mY3jR8, (Function1) objSgXstV3);
                String strIvfTYNl3 = rfq3aa8.ivfTYNl();
                if (rfq3aa8.osx7Pl0E()) {
                    sFMiYaMK94T.rJCQt16(-1440538670);
                    zTkvew3EszJ2B0a = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).zDWsfFRp();
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(-1440444678);
                    zTkvew3EszJ2B0a = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a();
                    sFMiYaMK94T.uYRSwDm();
                }
                androidx.compose.runtime.SFMiYa sFMiYa5 = sFMiYaMK94T;
                androidx.compose.material.HTDmd.aXYSYCVY(strIvfTYNl3, jqavhEszJ2B0a3, 0L, 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3EszJ2B0a, com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYa5, 0, 0, 65020);
                sFMiYa5.dUI84();
                sFMiYaMK94T = sFMiYa5;
                i15 = i110;
                bcXKTU = bcXKTU4;
                obj = null;
                f11 = f11;
                i16 = 1;
                f10 = 0.0f;
            }
            sFMiYa2 = sFMiYaMK94T;
            sFMiYa2.uYRSwDm();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh7;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tobank.ui.OhhnIqrf
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return MCUSO.rjljd6i(tabs, jqavh4, onFilterClick, i10, i11, (androidx.compose.runtime.SFMiYa) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    public static final void osx7Pl0E(androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1936205759);
        if (i10 == 0 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1936205759, i10, -1, "com.paytm.android.pd.tobank.ui.EmptyRecent (ToBankScreenComponents.kt:111)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhQ1ORKN = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null), null, false, 3, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(40), 1, null);
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), mY3jR2.dUI84(), sFMiYaMK94T, 48);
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
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(mY3jR, fxz8mb.GU39Hcg.qLLw0g(120), fxz8mb.GU39Hcg.qLLw0g(118)), r11p5ikb.GU39Hcg.eLbhX59K(r11p5ikb.RFQ3AA8.aXYSYCVY(fxz8mb.GU39Hcg.qLLw0g(23)))), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.backgroundOffset2Medium, sFMiYaMK94T, 0), null, 2, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp);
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
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(p760z3.Lx1jI.pd_ic_empty_recents, sFMiYaMK94T, 0), null, androidx.compose.foundation.layout.Bv3FS.eszJ2B0a.dUI84(mY3jR, mY3jR2.ivfTYNl()), null, null, 0.0f, null, sFMiYaMK94T, 48, 120);
            sFMiYaMK94T.dUI84();
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(16)), sFMiYaMK94T, 6);
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.material.HTDmd.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_all_recent_payments_will_be_shown_here, sFMiYaMK94T, 0), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).zDWsfFRp(), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYa2, 0, 0, 65534);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tobank.ui.Wg91SLQ
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MCUSO.dUI84(i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit q1ORKN(androidx.compose.ui.semantics.XR9Xco clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    public static final Unit qLLw0g(p158f4.RFQ3AA8 rfq3aa8, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.dUI84());
        androidx.compose.ui.semantics.AXWzg4r.qCP0O(semantics, rfq3aa8.osx7Pl0E());
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, rfq3aa8.ivfTYNl());
        return Unit.INSTANCE;
    }

    public static final Unit rjljd6i(ComposeList composeList, androidx.compose.ui.JQAVH jqavh, Function2 function2, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        oZ7qYn(composeList, jqavh, function2, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit zPJpxWz(p158f4.RFQ3AA8 rfq3aa8, Function2 function2, int i10) {
        if (!rfq3aa8.osx7Pl0E()) {
            function2.invoke(Integer.valueOf(i10), rfq3aa8);
        }
        return Unit.INSTANCE;
    }
}
