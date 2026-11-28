package com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables;

import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.platform.S9Hj6Bxi;
import com.paytm.android.pd.tobank.states.ComposeList;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class LksRT6 {
    public static final float eszJ2B0a = fxz8mb.GU39Hcg.qLLw0g(28);
    public static final float aXYSYCVY = fxz8mb.GU39Hcg.qLLw0g(10);

    /* JADX WARN: Code duplicated, block: B:101:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:104:0x013e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x0129 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004b  */
    /* JADX WARN: Code duplicated, block: B:28:0x0050  */
    /* JADX WARN: Code duplicated, block: B:30:0x0054  */
    /* JADX WARN: Code duplicated, block: B:32:0x005c  */
    /* JADX WARN: Code duplicated, block: B:33:0x005f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0068  */
    /* JADX WARN: Code duplicated, block: B:41:0x0078 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x007a  */
    /* JADX WARN: Code duplicated, block: B:43:0x007d  */
    /* JADX WARN: Code duplicated, block: B:46:0x0081  */
    /* JADX WARN: Code duplicated, block: B:47:0x0083  */
    /* JADX WARN: Code duplicated, block: B:50:0x008a  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:62:0x0103  */
    /* JADX WARN: Code duplicated, block: B:66:0x012f  */
    /* JADX WARN: Code duplicated, block: B:72:0x0153  */
    /* JADX WARN: Code duplicated, block: B:74:0x015b  */
    /* JADX WARN: Code duplicated, block: B:77:0x016c  */
    /* JADX WARN: Code duplicated, block: B:78:0x0171  */
    /* JADX WARN: Code duplicated, block: B:80:0x0174  */
    /* JADX WARN: Code duplicated, block: B:82:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:85:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:86:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:89:0x0206  */
    /* JADX WARN: Code duplicated, block: B:91:0x0214  */
    /* JADX WARN: Code duplicated, block: B:93:0x0277  */
    /* JADX WARN: Code duplicated, block: B:97:0x02a2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1 */
    /* JADX WARN: Type inference failed for: r23v2 */
    public static final void aXYSYCVY(final ComposeList suggestedReminders, androidx.compose.ui.JQAVH jqavh, int i10, androidx.compose.runtime.SFMiYa sFMiYa, final int i11, final int i12) {
        int i13;
        androidx.compose.ui.JQAVH jqavh2;
        int i14;
        int i15;
        int i16;
        androidx.compose.ui.JQAVH jqavh3;
        int i17;
        int iCoerceAtMost;
        p674w4.MY3jR mY3jR;
        ?? r10;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        ArrayList arrayList;
        int i18;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final int i19;
        final androidx.compose.ui.JQAVH jqavh4;
        p674w4.GU39Hcg gU39HcgEszJ2B0a;
        p674w4.MY3jR mY3jRAXYSYCVY;
        androidx.compose.runtime.SFMiYa sFMiYa3;
        p674w4.MY3jR mY3jR2;
        int i20;
        androidx.compose.ui.JQAVH jqavh5;
        ?? r23;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(suggestedReminders, "suggestedReminders");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-249042883);
        int i21 = 2;
        if ((i12 & 1) != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (sFMiYaMK94T.mTWLV(suggestedReminders) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        int i22 = i12 & 2;
        if (i22 == 0) {
            if ((i11 & 48) == 0) {
                jqavh2 = jqavh;
                i13 |= sFMiYaMK94T.mTWLV(jqavh2) ? 32 : 16;
            }
            i14 = i12 & 4;
            if (i14 != 0) {
                if ((i11 & 384) == 0) {
                    i15 = i10;
                    if (sFMiYaMK94T.n84TFkA9(i15)) {
                        i16 = 256;
                    } else {
                        i16 = 128;
                    }
                    i13 |= i16;
                }
                if ((i13 & 147) == 146 || !sFMiYaMK94T.aXYSYCVY()) {
                    if (i22 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i14 != 0) {
                        i17 = 3;
                    } else {
                        i17 = i15;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-249042883, i13, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.OverlappingRow (OverlappingRow.kt:38)");
                    }
                    iCoerceAtMost = RangesKt.coerceAtMost(suggestedReminders.size(), i17);
                    mY3jR = null;
                    r10 = 0;
                    androidx.compose.ui.JQAVH jqavhETQUrp = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(jqavh3, null, false, 3, null);
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.q1ORKN(), sFMiYaMK94T, 6);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhETQUrp);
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
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
                    function2AXYSYCVY = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
                    androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                    sFMiYaMK94T.rJCQt16(-662191140);
                    arrayList = new ArrayList();
                    for (Object obj : suggestedReminders) {
                        if (((p674w4.XbU7b) obj).aXYSYCVY() != p674w4.W7Cnq5.CREATION_CARD) {
                            arrayList.add(obj);
                        }
                    }
                    i18 = 0;
                    for (Object obj2 : CollectionsKt.take(arrayList, iCoerceAtMost)) {
                        int i23 = i18 + 1;
                        if (i18 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        gU39HcgEszJ2B0a = ((p674w4.XbU7b) obj2).eszJ2B0a();
                        sFMiYaMK94T.rJCQt16(-662187093);
                        if (gU39HcgEszJ2B0a != null) {
                            mY3jRAXYSYCVY = gU39HcgEszJ2B0a.aXYSYCVY();
                        } else {
                            mY3jRAXYSYCVY = mY3jR;
                        }
                        if (mY3jRAXYSYCVY != null) {
                            androidx.compose.ui.JQAVH.MY3jR mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            float f10 = i18;
                            androidx.compose.ui.JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.NUIvmoc.eszJ2B0a(androidx.compose.foundation.GU39Hcg.osx7Pl0E(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.VX4rr.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR4, eszJ2B0a), fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(-aXYSYCVY) * f10), 0.0f, i21, mY3jR), r11p5ikb.GU39Hcg.oZ7qYn()), fxz8mb.GU39Hcg.qLLw0g(i21), androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.dUI84(), r11p5ikb.GU39Hcg.oZ7qYn()), iCoerceAtMost - f10), "suggestedSectionStripIcon");
                            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), r10);
                            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, r10);
                            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
                            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR5 = androidx.compose.ui.node.W7Cnq5.dUI84;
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
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn, mY3jR5.ivfTYNl());
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR5.dUI84());
                            function2AXYSYCVY2 = mY3jR5.aXYSYCVY();
                            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                            }
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR5.osx7Pl0E());
                            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                            float f11 = 26;
                            sFMiYa3 = sFMiYaMK94T;
                            jqavh5 = jqavh3;
                            i20 = 2;
                            mY3jR2 = null;
                            r23 = 0;
                            com.paytm.android.pd.common.compose.BgOcqi.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(f11)), gU39HcgEszJ2B0a.osx7Pl0E(), gU39HcgEszJ2B0a.aXYSYCVY().eLbhX59K(), gU39HcgEszJ2B0a.aXYSYCVY().eszJ2B0a(), fxz8mb.GU39Hcg.qLLw0g(f11), null, fxz8mb.XR9Xco.rjljd6i(10), false, null, null, sFMiYa3, 1597446, 928);
                            sFMiYa3.dUI84();
                        } else {
                            sFMiYa3 = sFMiYaMK94T;
                            mY3jR2 = mY3jR;
                            i20 = i21;
                            jqavh5 = jqavh3;
                            r23 = r10;
                        }
                        sFMiYa3.uYRSwDm();
                        sFMiYaMK94T = sFMiYa3;
                        i18 = i23;
                        i21 = i20;
                        jqavh3 = jqavh5;
                        mY3jR = mY3jR2;
                        r10 = r23;
                    }
                    sFMiYa2 = sFMiYaMK94T;
                    androidx.compose.ui.JQAVH jqavh6 = jqavh3;
                    sFMiYa2.uYRSwDm();
                    sFMiYa2.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    i19 = i17;
                    jqavh4 = jqavh6;
                } else {
                    sFMiYaMK94T.qLLw0g();
                    sFMiYa2 = sFMiYaMK94T;
                    jqavh4 = jqavh2;
                    i19 = i15;
                }
                oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.H8UuVVi
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj3, Object obj4) {
                            return LksRT6.eLbhX59K(suggestedReminders, jqavh4, i19, i11, i12, (androidx.compose.runtime.SFMiYa) obj3, ((Integer) obj4).intValue());
                        }
                    });
                }
            }
            i13 |= 384;
            i15 = i10;
            if ((i13 & 147) == 146) {
                if (i22 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i14 != 0) {
                    i17 = 3;
                } else {
                    i17 = i15;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-249042883, i13, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.OverlappingRow (OverlappingRow.kt:38)");
                }
                iCoerceAtMost = RangesKt.coerceAtMost(suggestedReminders.size(), i17);
                mY3jR = null;
                r10 = 0;
                androidx.compose.ui.JQAVH jqavhETQUrp2 = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(jqavh3, null, false, 3, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.q1ORKN(), sFMiYaMK94T, 6);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhETQUrp2);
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY2, mY3jR6.ivfTYNl());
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
                androidx.compose.foundation.layout.BcXKTU bcXKTU2 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(-662191140);
                arrayList = new ArrayList();
                while (r9.hasNext()) {
                    if (((p674w4.XbU7b) obj).aXYSYCVY() != p674w4.W7Cnq5.CREATION_CARD) {
                        arrayList.add(obj);
                    }
                }
                i18 = 0;
                while (r2.hasNext()) {
                    int i24 = i18 + 1;
                    if (i18 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    gU39HcgEszJ2B0a = ((p674w4.XbU7b) obj2).eszJ2B0a();
                    sFMiYaMK94T.rJCQt16(-662187093);
                    if (gU39HcgEszJ2B0a != null) {
                        mY3jRAXYSYCVY = gU39HcgEszJ2B0a.aXYSYCVY();
                    } else {
                        mY3jRAXYSYCVY = mY3jR;
                    }
                    if (mY3jRAXYSYCVY != null) {
                        androidx.compose.ui.JQAVH.MY3jR mY3jR7 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        float f12 = i18;
                        androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.NUIvmoc.eszJ2B0a(androidx.compose.foundation.GU39Hcg.osx7Pl0E(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.VX4rr.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR7, eszJ2B0a), fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(-aXYSYCVY) * f12), 0.0f, i21, mY3jR), r11p5ikb.GU39Hcg.oZ7qYn()), fxz8mb.GU39Hcg.qLLw0g(i21), androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.dUI84(), r11p5ikb.GU39Hcg.oZ7qYn()), iCoerceAtMost - f12), "suggestedSectionStripIcon");
                        androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), r10);
                        iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, r10);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a2);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR8 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        function0EszJ2B0a2 = mY3jR8.eszJ2B0a();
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
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn2, mY3jR8.ivfTYNl());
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
                        androidx.compose.foundation.layout.Bv3FS bv3FS2 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                        float f13 = 26;
                        sFMiYa3 = sFMiYaMK94T;
                        jqavh5 = jqavh3;
                        i20 = 2;
                        mY3jR2 = null;
                        r23 = 0;
                        com.paytm.android.pd.common.compose.BgOcqi.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR7, fxz8mb.GU39Hcg.qLLw0g(f13)), gU39HcgEszJ2B0a.osx7Pl0E(), gU39HcgEszJ2B0a.aXYSYCVY().eLbhX59K(), gU39HcgEszJ2B0a.aXYSYCVY().eszJ2B0a(), fxz8mb.GU39Hcg.qLLw0g(f13), null, fxz8mb.XR9Xco.rjljd6i(10), false, null, null, sFMiYa3, 1597446, 928);
                        sFMiYa3.dUI84();
                    } else {
                        sFMiYa3 = sFMiYaMK94T;
                        mY3jR2 = mY3jR;
                        i20 = i21;
                        jqavh5 = jqavh3;
                        r23 = r10;
                    }
                    sFMiYa3.uYRSwDm();
                    sFMiYaMK94T = sFMiYa3;
                    i18 = i24;
                    i21 = i20;
                    jqavh3 = jqavh5;
                    mY3jR = mY3jR2;
                    r10 = r23;
                }
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.ui.JQAVH jqavh7 = jqavh3;
                sFMiYa2.uYRSwDm();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                i19 = i17;
                jqavh4 = jqavh7;
            } else {
                if (i22 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i14 != 0) {
                    i17 = 3;
                } else {
                    i17 = i15;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-249042883, i13, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.OverlappingRow (OverlappingRow.kt:38)");
                }
                iCoerceAtMost = RangesKt.coerceAtMost(suggestedReminders.size(), i17);
                mY3jR = null;
                r10 = 0;
                androidx.compose.ui.JQAVH jqavhETQUrp3 = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(jqavh3, null, false, 3, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY3 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.q1ORKN(), sFMiYaMK94T, 6);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhETQUrp3);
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
                androidx.compose.foundation.layout.BcXKTU bcXKTU3 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(-662191140);
                arrayList = new ArrayList();
                while (r9.hasNext()) {
                    if (((p674w4.XbU7b) obj).aXYSYCVY() != p674w4.W7Cnq5.CREATION_CARD) {
                        arrayList.add(obj);
                    }
                }
                i18 = 0;
                while (r2.hasNext()) {
                    int i25 = i18 + 1;
                    if (i18 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    gU39HcgEszJ2B0a = ((p674w4.XbU7b) obj2).eszJ2B0a();
                    sFMiYaMK94T.rJCQt16(-662187093);
                    if (gU39HcgEszJ2B0a != null) {
                        mY3jRAXYSYCVY = gU39HcgEszJ2B0a.aXYSYCVY();
                    } else {
                        mY3jRAXYSYCVY = mY3jR;
                    }
                    if (mY3jRAXYSYCVY != null) {
                        androidx.compose.ui.JQAVH.MY3jR mY3jR10 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        float f14 = i18;
                        androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.NUIvmoc.eszJ2B0a(androidx.compose.foundation.GU39Hcg.osx7Pl0E(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.VX4rr.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR10, eszJ2B0a), fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(-aXYSYCVY) * f14), 0.0f, i21, mY3jR), r11p5ikb.GU39Hcg.oZ7qYn()), fxz8mb.GU39Hcg.qLLw0g(i21), androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.dUI84(), r11p5ikb.GU39Hcg.oZ7qYn()), iCoerceAtMost - f14), "suggestedSectionStripIcon");
                        androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), r10);
                        iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, r10);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a3);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR11 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        function0EszJ2B0a2 = mY3jR11.eszJ2B0a();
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
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn3, mY3jR11.ivfTYNl());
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
                        androidx.compose.foundation.layout.Bv3FS bv3FS3 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                        float f15 = 26;
                        sFMiYa3 = sFMiYaMK94T;
                        jqavh5 = jqavh3;
                        i20 = 2;
                        mY3jR2 = null;
                        r23 = 0;
                        com.paytm.android.pd.common.compose.BgOcqi.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR10, fxz8mb.GU39Hcg.qLLw0g(f15)), gU39HcgEszJ2B0a.osx7Pl0E(), gU39HcgEszJ2B0a.aXYSYCVY().eLbhX59K(), gU39HcgEszJ2B0a.aXYSYCVY().eszJ2B0a(), fxz8mb.GU39Hcg.qLLw0g(f15), null, fxz8mb.XR9Xco.rjljd6i(10), false, null, null, sFMiYa3, 1597446, 928);
                        sFMiYa3.dUI84();
                    } else {
                        sFMiYa3 = sFMiYaMK94T;
                        mY3jR2 = mY3jR;
                        i20 = i21;
                        jqavh5 = jqavh3;
                        r23 = r10;
                    }
                    sFMiYa3.uYRSwDm();
                    sFMiYaMK94T = sFMiYa3;
                    i18 = i25;
                    i21 = i20;
                    jqavh3 = jqavh5;
                    mY3jR = mY3jR2;
                    r10 = r23;
                }
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.ui.JQAVH jqavh8 = jqavh3;
                sFMiYa2.uYRSwDm();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                i19 = i17;
                jqavh4 = jqavh8;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.H8UuVVi
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        return LksRT6.eLbhX59K(suggestedReminders, jqavh4, i19, i11, i12, (androidx.compose.runtime.SFMiYa) obj3, ((Integer) obj4).intValue());
                    }
                });
            }
        }
        i13 |= 48;
        jqavh2 = jqavh;
        i14 = i12 & 4;
        if (i14 != 0) {
            if ((i11 & 384) == 0) {
                i15 = i10;
                if (sFMiYaMK94T.n84TFkA9(i15)) {
                    i16 = 256;
                } else {
                    i16 = 128;
                }
                i13 |= i16;
            }
            if ((i13 & 147) == 146) {
                if (i22 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i14 != 0) {
                    i17 = 3;
                } else {
                    i17 = i15;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-249042883, i13, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.OverlappingRow (OverlappingRow.kt:38)");
                }
                iCoerceAtMost = RangesKt.coerceAtMost(suggestedReminders.size(), i17);
                mY3jR = null;
                r10 = 0;
                androidx.compose.ui.JQAVH jqavhETQUrp4 = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(jqavh3, null, false, 3, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY4 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.q1ORKN(), sFMiYaMK94T, 6);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhETQUrp4);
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY4, mY3jR12.ivfTYNl());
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
                androidx.compose.foundation.layout.BcXKTU bcXKTU4 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(-662191140);
                arrayList = new ArrayList();
                while (r9.hasNext()) {
                    if (((p674w4.XbU7b) obj).aXYSYCVY() != p674w4.W7Cnq5.CREATION_CARD) {
                        arrayList.add(obj);
                    }
                }
                i18 = 0;
                while (r2.hasNext()) {
                    int i26 = i18 + 1;
                    if (i18 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    gU39HcgEszJ2B0a = ((p674w4.XbU7b) obj2).eszJ2B0a();
                    sFMiYaMK94T.rJCQt16(-662187093);
                    if (gU39HcgEszJ2B0a != null) {
                        mY3jRAXYSYCVY = gU39HcgEszJ2B0a.aXYSYCVY();
                    } else {
                        mY3jRAXYSYCVY = mY3jR;
                    }
                    if (mY3jRAXYSYCVY != null) {
                        androidx.compose.ui.JQAVH.MY3jR mY3jR13 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        float f16 = i18;
                        androidx.compose.ui.JQAVH jqavhEszJ2B0a4 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.NUIvmoc.eszJ2B0a(androidx.compose.foundation.GU39Hcg.osx7Pl0E(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.VX4rr.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR13, eszJ2B0a), fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(-aXYSYCVY) * f16), 0.0f, i21, mY3jR), r11p5ikb.GU39Hcg.oZ7qYn()), fxz8mb.GU39Hcg.qLLw0g(i21), androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.dUI84(), r11p5ikb.GU39Hcg.oZ7qYn()), iCoerceAtMost - f16), "suggestedSectionStripIcon");
                        androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn4 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), r10);
                        iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, r10);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp8 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E8 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a4);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR14 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        function0EszJ2B0a2 = mY3jR14.eszJ2B0a();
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
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn4, mY3jR14.ivfTYNl());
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
                        androidx.compose.foundation.layout.Bv3FS bv3FS4 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                        float f17 = 26;
                        sFMiYa3 = sFMiYaMK94T;
                        jqavh5 = jqavh3;
                        i20 = 2;
                        mY3jR2 = null;
                        r23 = 0;
                        com.paytm.android.pd.common.compose.BgOcqi.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR13, fxz8mb.GU39Hcg.qLLw0g(f17)), gU39HcgEszJ2B0a.osx7Pl0E(), gU39HcgEszJ2B0a.aXYSYCVY().eLbhX59K(), gU39HcgEszJ2B0a.aXYSYCVY().eszJ2B0a(), fxz8mb.GU39Hcg.qLLw0g(f17), null, fxz8mb.XR9Xco.rjljd6i(10), false, null, null, sFMiYa3, 1597446, 928);
                        sFMiYa3.dUI84();
                    } else {
                        sFMiYa3 = sFMiYaMK94T;
                        mY3jR2 = mY3jR;
                        i20 = i21;
                        jqavh5 = jqavh3;
                        r23 = r10;
                    }
                    sFMiYa3.uYRSwDm();
                    sFMiYaMK94T = sFMiYa3;
                    i18 = i26;
                    i21 = i20;
                    jqavh3 = jqavh5;
                    mY3jR = mY3jR2;
                    r10 = r23;
                }
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.ui.JQAVH jqavh9 = jqavh3;
                sFMiYa2.uYRSwDm();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                i19 = i17;
                jqavh4 = jqavh9;
            } else {
                if (i22 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i14 != 0) {
                    i17 = 3;
                } else {
                    i17 = i15;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-249042883, i13, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.OverlappingRow (OverlappingRow.kt:38)");
                }
                iCoerceAtMost = RangesKt.coerceAtMost(suggestedReminders.size(), i17);
                mY3jR = null;
                r10 = 0;
                androidx.compose.ui.JQAVH jqavhETQUrp5 = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(jqavh3, null, false, 3, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY5 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.q1ORKN(), sFMiYaMK94T, 6);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp9 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E9 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhETQUrp5);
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY5, mY3jR15.ivfTYNl());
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
                androidx.compose.foundation.layout.BcXKTU bcXKTU5 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(-662191140);
                arrayList = new ArrayList();
                while (r9.hasNext()) {
                    if (((p674w4.XbU7b) obj).aXYSYCVY() != p674w4.W7Cnq5.CREATION_CARD) {
                        arrayList.add(obj);
                    }
                }
                i18 = 0;
                while (r2.hasNext()) {
                    int i27 = i18 + 1;
                    if (i18 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    gU39HcgEszJ2B0a = ((p674w4.XbU7b) obj2).eszJ2B0a();
                    sFMiYaMK94T.rJCQt16(-662187093);
                    if (gU39HcgEszJ2B0a != null) {
                        mY3jRAXYSYCVY = gU39HcgEszJ2B0a.aXYSYCVY();
                    } else {
                        mY3jRAXYSYCVY = mY3jR;
                    }
                    if (mY3jRAXYSYCVY != null) {
                        androidx.compose.ui.JQAVH.MY3jR mY3jR16 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        float f18 = i18;
                        androidx.compose.ui.JQAVH jqavhEszJ2B0a5 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.NUIvmoc.eszJ2B0a(androidx.compose.foundation.GU39Hcg.osx7Pl0E(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.VX4rr.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR16, eszJ2B0a), fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(-aXYSYCVY) * f18), 0.0f, i21, mY3jR), r11p5ikb.GU39Hcg.oZ7qYn()), fxz8mb.GU39Hcg.qLLw0g(i21), androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.dUI84(), r11p5ikb.GU39Hcg.oZ7qYn()), iCoerceAtMost - f18), "suggestedSectionStripIcon");
                        androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn5 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), r10);
                        iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, r10);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp10 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E10 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a5);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR17 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        function0EszJ2B0a2 = mY3jR17.eszJ2B0a();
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
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn5, mY3jR17.ivfTYNl());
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
                        androidx.compose.foundation.layout.Bv3FS bv3FS5 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                        float f19 = 26;
                        sFMiYa3 = sFMiYaMK94T;
                        jqavh5 = jqavh3;
                        i20 = 2;
                        mY3jR2 = null;
                        r23 = 0;
                        com.paytm.android.pd.common.compose.BgOcqi.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR16, fxz8mb.GU39Hcg.qLLw0g(f19)), gU39HcgEszJ2B0a.osx7Pl0E(), gU39HcgEszJ2B0a.aXYSYCVY().eLbhX59K(), gU39HcgEszJ2B0a.aXYSYCVY().eszJ2B0a(), fxz8mb.GU39Hcg.qLLw0g(f19), null, fxz8mb.XR9Xco.rjljd6i(10), false, null, null, sFMiYa3, 1597446, 928);
                        sFMiYa3.dUI84();
                    } else {
                        sFMiYa3 = sFMiYaMK94T;
                        mY3jR2 = mY3jR;
                        i20 = i21;
                        jqavh5 = jqavh3;
                        r23 = r10;
                    }
                    sFMiYa3.uYRSwDm();
                    sFMiYaMK94T = sFMiYa3;
                    i18 = i27;
                    i21 = i20;
                    jqavh3 = jqavh5;
                    mY3jR = mY3jR2;
                    r10 = r23;
                }
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.ui.JQAVH jqavh10 = jqavh3;
                sFMiYa2.uYRSwDm();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                i19 = i17;
                jqavh4 = jqavh10;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.H8UuVVi
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        return LksRT6.eLbhX59K(suggestedReminders, jqavh4, i19, i11, i12, (androidx.compose.runtime.SFMiYa) obj3, ((Integer) obj4).intValue());
                    }
                });
            }
        }
        i13 |= 384;
        i15 = i10;
        if ((i13 & 147) == 146) {
            if (i22 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i14 != 0) {
                i17 = 3;
            } else {
                i17 = i15;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-249042883, i13, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.OverlappingRow (OverlappingRow.kt:38)");
            }
            iCoerceAtMost = RangesKt.coerceAtMost(suggestedReminders.size(), i17);
            mY3jR = null;
            r10 = 0;
            androidx.compose.ui.JQAVH jqavhETQUrp6 = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(jqavh3, null, false, 3, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY6 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.q1ORKN(), sFMiYaMK94T, 6);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp11 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E11 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhETQUrp6);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY6, mY3jR18.ivfTYNl());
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
            androidx.compose.foundation.layout.BcXKTU bcXKTU6 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(-662191140);
            arrayList = new ArrayList();
            while (r9.hasNext()) {
                if (((p674w4.XbU7b) obj).aXYSYCVY() != p674w4.W7Cnq5.CREATION_CARD) {
                    arrayList.add(obj);
                }
            }
            i18 = 0;
            while (r2.hasNext()) {
                int i28 = i18 + 1;
                if (i18 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                gU39HcgEszJ2B0a = ((p674w4.XbU7b) obj2).eszJ2B0a();
                sFMiYaMK94T.rJCQt16(-662187093);
                if (gU39HcgEszJ2B0a != null) {
                    mY3jRAXYSYCVY = gU39HcgEszJ2B0a.aXYSYCVY();
                } else {
                    mY3jRAXYSYCVY = mY3jR;
                }
                if (mY3jRAXYSYCVY != null) {
                    androidx.compose.ui.JQAVH.MY3jR mY3jR19 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    float f110 = i18;
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a6 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.NUIvmoc.eszJ2B0a(androidx.compose.foundation.GU39Hcg.osx7Pl0E(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.VX4rr.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR19, eszJ2B0a), fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(-aXYSYCVY) * f110), 0.0f, i21, mY3jR), r11p5ikb.GU39Hcg.oZ7qYn()), fxz8mb.GU39Hcg.qLLw0g(i21), androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.dUI84(), r11p5ikb.GU39Hcg.oZ7qYn()), iCoerceAtMost - f110), "suggestedSectionStripIcon");
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn6 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), r10);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, r10);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp12 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E12 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a6);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR110 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a2 = mY3jR110.eszJ2B0a();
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
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn6, mY3jR110.ivfTYNl());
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
                    androidx.compose.foundation.layout.Bv3FS bv3FS6 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    float f111 = 26;
                    sFMiYa3 = sFMiYaMK94T;
                    jqavh5 = jqavh3;
                    i20 = 2;
                    mY3jR2 = null;
                    r23 = 0;
                    com.paytm.android.pd.common.compose.BgOcqi.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR19, fxz8mb.GU39Hcg.qLLw0g(f111)), gU39HcgEszJ2B0a.osx7Pl0E(), gU39HcgEszJ2B0a.aXYSYCVY().eLbhX59K(), gU39HcgEszJ2B0a.aXYSYCVY().eszJ2B0a(), fxz8mb.GU39Hcg.qLLw0g(f111), null, fxz8mb.XR9Xco.rjljd6i(10), false, null, null, sFMiYa3, 1597446, 928);
                    sFMiYa3.dUI84();
                } else {
                    sFMiYa3 = sFMiYaMK94T;
                    mY3jR2 = mY3jR;
                    i20 = i21;
                    jqavh5 = jqavh3;
                    r23 = r10;
                }
                sFMiYa3.uYRSwDm();
                sFMiYaMK94T = sFMiYa3;
                i18 = i28;
                i21 = i20;
                jqavh3 = jqavh5;
                mY3jR = mY3jR2;
                r10 = r23;
            }
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.ui.JQAVH jqavh11 = jqavh3;
            sFMiYa2.uYRSwDm();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            i19 = i17;
            jqavh4 = jqavh11;
        } else {
            if (i22 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i14 != 0) {
                i17 = 3;
            } else {
                i17 = i15;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-249042883, i13, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.OverlappingRow (OverlappingRow.kt:38)");
            }
            iCoerceAtMost = RangesKt.coerceAtMost(suggestedReminders.size(), i17);
            mY3jR = null;
            r10 = 0;
            androidx.compose.ui.JQAVH jqavhETQUrp7 = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(jqavh3, null, false, 3, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY7 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.q1ORKN(), sFMiYaMK94T, 6);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp13 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E13 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhETQUrp7);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY7, mY3jR111.ivfTYNl());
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
            androidx.compose.foundation.layout.BcXKTU bcXKTU7 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(-662191140);
            arrayList = new ArrayList();
            while (r9.hasNext()) {
                if (((p674w4.XbU7b) obj).aXYSYCVY() != p674w4.W7Cnq5.CREATION_CARD) {
                    arrayList.add(obj);
                }
            }
            i18 = 0;
            while (r2.hasNext()) {
                int i29 = i18 + 1;
                if (i18 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                gU39HcgEszJ2B0a = ((p674w4.XbU7b) obj2).eszJ2B0a();
                sFMiYaMK94T.rJCQt16(-662187093);
                if (gU39HcgEszJ2B0a != null) {
                    mY3jRAXYSYCVY = gU39HcgEszJ2B0a.aXYSYCVY();
                } else {
                    mY3jRAXYSYCVY = mY3jR;
                }
                if (mY3jRAXYSYCVY != null) {
                    androidx.compose.ui.JQAVH.MY3jR mY3jR112 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    float f112 = i18;
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a7 = S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.NUIvmoc.eszJ2B0a(androidx.compose.foundation.GU39Hcg.osx7Pl0E(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.VX4rr.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR112, eszJ2B0a), fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(-aXYSYCVY) * f112), 0.0f, i21, mY3jR), r11p5ikb.GU39Hcg.oZ7qYn()), fxz8mb.GU39Hcg.qLLw0g(i21), androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.dUI84(), r11p5ikb.GU39Hcg.oZ7qYn()), iCoerceAtMost - f112), "suggestedSectionStripIcon");
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn7 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), r10);
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, r10);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp14 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E14 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a7);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR113 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a2 = mY3jR113.eszJ2B0a();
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
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn7, mY3jR113.ivfTYNl());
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
                    androidx.compose.foundation.layout.Bv3FS bv3FS7 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    float f113 = 26;
                    sFMiYa3 = sFMiYaMK94T;
                    jqavh5 = jqavh3;
                    i20 = 2;
                    mY3jR2 = null;
                    r23 = 0;
                    com.paytm.android.pd.common.compose.BgOcqi.dUI84(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR112, fxz8mb.GU39Hcg.qLLw0g(f113)), gU39HcgEszJ2B0a.osx7Pl0E(), gU39HcgEszJ2B0a.aXYSYCVY().eLbhX59K(), gU39HcgEszJ2B0a.aXYSYCVY().eszJ2B0a(), fxz8mb.GU39Hcg.qLLw0g(f113), null, fxz8mb.XR9Xco.rjljd6i(10), false, null, null, sFMiYa3, 1597446, 928);
                    sFMiYa3.dUI84();
                } else {
                    sFMiYa3 = sFMiYaMK94T;
                    mY3jR2 = mY3jR;
                    i20 = i21;
                    jqavh5 = jqavh3;
                    r23 = r10;
                }
                sFMiYa3.uYRSwDm();
                sFMiYaMK94T = sFMiYa3;
                i18 = i29;
                i21 = i20;
                jqavh3 = jqavh5;
                mY3jR = mY3jR2;
                r10 = r23;
            }
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.ui.JQAVH jqavh12 = jqavh3;
            sFMiYa2.uYRSwDm();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            i19 = i17;
            jqavh4 = jqavh12;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.H8UuVVi
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return LksRT6.eLbhX59K(suggestedReminders, jqavh4, i19, i11, i12, (androidx.compose.runtime.SFMiYa) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    public static final Unit eLbhX59K(ComposeList composeList, androidx.compose.ui.JQAVH jqavh, int i10, int i11, int i12, androidx.compose.runtime.SFMiYa sFMiYa, int i13) {
        aXYSYCVY(composeList, jqavh, i10, sFMiYa, FOuNY.eszJ2B0a(i11 | 1), i12);
        return Unit.INSTANCE;
    }

    public static final float ivfTYNl() {
        return aXYSYCVY;
    }

    public static final float zDWsfFRp() {
        return eszJ2B0a;
    }
}
