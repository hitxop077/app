package net.one97.paytm.postpaymentsdk.view.custom;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.postpaymentsdk.model.MetaInfo;
import net.one97.paytm.postpaymentsdk.model.TxnMeta;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public abstract class EzDLb {
    public static final List eszJ2B0a = CollectionsKt.listOf("Your bank could not process this payment. Please retry after some time.");

    public static final Unit dUI84(String str, androidx.compose.ui.text.ZTkvew3 zTkvew3, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        osx7Pl0E(str, zTkvew3, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit ivfTYNl(String str, List list, androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        zDWsfFRp(str, list, jqavh, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x0078  */
    /* JADX WARN: Code duplicated, block: B:46:0x007f  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:53:0x00be  */
    /* JADX WARN: Code duplicated, block: B:56:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:58:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:61:0x0114  */
    /* JADX WARN: Code duplicated, block: B:62:0x012b  */
    /* JADX WARN: Code duplicated, block: B:65:0x0142  */
    /* JADX WARN: Code duplicated, block: B:67:0x014a  */
    /* JADX WARN: Code duplicated, block: B:70:0x0157  */
    /* JADX WARN: Code duplicated, block: B:73:0x016f  */
    /* JADX WARN: Code duplicated, block: B:74:0x019c  */
    /* JADX WARN: Code duplicated, block: B:76:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:79:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:80:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:83:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:85:0x020d  */
    /* JADX WARN: Code duplicated, block: B:91:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:95:0x02da  */
    public static final void oZ7qYn(final List list, final androidx.compose.ui.text.ZTkvew3 zTkvew3, androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        final androidx.compose.ui.JQAVH jqavh2;
        int i13;
        androidx.compose.ui.JQAVH jqavh3;
        int i14;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        int i15;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.ui.JQAVH jqavh4;
        String str;
        androidx.compose.runtime.SFMiYa sFMiYa3;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        androidx.compose.runtime.SFMiYa sFMiYa4;
        int i16;
        boolean z10;
        androidx.compose.ui.JQAVH jqavh5;
        int i17;
        int i18;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        androidx.compose.ui.text.ZTkvew3 zTkvew4 = zTkvew3;
        int i19 = 48;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(178403167);
        boolean z11 = true;
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.aNB31q(list) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(zTkvew4) ? 32 : 16;
        }
        int i20 = i11 & 4;
        if (i20 == 0) {
            if ((i10 & 384) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? 256 : 128;
            }
            i13 = i12;
            if ((i13 & 147) == 146 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i20 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(178403167, i13, -1, "net.one97.paytm.postpaymentsdk.view.custom.PpsNoteMessages (PpsBottomSheetNoteCard.kt:112)");
                }
                i14 = 0;
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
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
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
                function2AXYSYCVY = mY3jR.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                sFMiYaMK94T.rJCQt16(1314806937);
                sFMiYaMK94T.rJCQt16(-927418931);
                if (list.size() == 1) {
                    osx7Pl0E((String) CollectionsKt.first(list), zTkvew4, sFMiYaMK94T, i13 & 112);
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYa2 = sFMiYaMK94T;
                    jqavh4 = jqavh3;
                } else {
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-927413579);
                    i15 = 0;
                    for (Object obj : list) {
                        int i21 = i15 + 1;
                        if (i15 < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        str = (String) obj;
                        sFMiYaMK94T.rJCQt16(-927412666);
                        if (i15 > 0) {
                            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_4dp, sFMiYaMK94T, i14)), sFMiYaMK94T, i14);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        if (AfGFIA.k1RnCK1W(str)) {
                            sFMiYaMK94T.rJCQt16(883723436);
                            androidx.compose.runtime.SFMiYa sFMiYa5 = sFMiYaMK94T;
                            AfGFIA.jdF33N(str, null, zTkvew4, null, 0.0f, null, sFMiYa5, (i13 << 3) & 896, 58);
                            sFMiYa5.uYRSwDm();
                            sFMiYa4 = sFMiYa5;
                            i18 = i19;
                            z10 = z11;
                            i17 = i13;
                            i16 = i14;
                            jqavh5 = jqavh3;
                        } else {
                            sFMiYa3 = sFMiYaMK94T;
                            int i22 = i14;
                            sFMiYa3.rJCQt16(883816002);
                            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Q1ORKN = androidx.compose.ui.RFQ3AA8.eszJ2B0a.q1ORKN();
                            androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Q1ORKN, sFMiYa3, i19);
                            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, i22);
                            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYa3.zDWsfFRp();
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, mY3jR2);
                            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
                            function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
                            if (sFMiYa3.eTQUrp() == null) {
                                androidx.compose.runtime.Lx1jI.eLbhX59K();
                            }
                            sFMiYa3.rjljd6i();
                            if (sFMiYa3.eImdmIyv()) {
                                sFMiYa3.rrOpSI(function0EszJ2B0a2);
                            } else {
                                sFMiYa3.ivfTYNl();
                            }
                            sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa3);
                            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
                            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
                            function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                            }
                            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
                            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                            sFMiYa4 = sFMiYa3;
                            i16 = i22;
                            z10 = z11;
                            jqavh5 = jqavh3;
                            i17 = i13;
                            i18 = i19;
                            androidx.compose.material3.IvVqPzQ.aXYSYCVY("•", androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR2, 0.0f, 0.0f, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_8dp, sFMiYa3, i22), 0.0f, 11, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3, sFMiYa4, 6, (i13 << 15) & 3670016, 65532);
                            AfGFIA.yiLiUsMh(str, androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, mY3jR2, 1.0f, false, 2, null), zTkvew3, false, 0, 0, null, null, 0L, 0, null, sFMiYa4, (i17 << 3) & 896, 0, 2040);
                            sFMiYa4.dUI84();
                            sFMiYa4.uYRSwDm();
                        }
                        zTkvew4 = zTkvew3;
                        sFMiYaMK94T = sFMiYa4;
                        i15 = i21;
                        i14 = i16;
                        z11 = z10;
                        jqavh3 = jqavh5;
                        i13 = i17;
                        i19 = i18;
                    }
                    sFMiYa2 = sFMiYaMK94T;
                    jqavh4 = jqavh3;
                    sFMiYa2.uYRSwDm();
                    sFMiYa2.uYRSwDm();
                }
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
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.postpaymentsdk.view.custom.ArqY6z
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return EzDLb.rjljd6i(list, zTkvew3, jqavh2, i10, i11, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                    }
                });
            }
        }
        i12 |= 384;
        jqavh2 = jqavh;
        i13 = i12;
        if ((i13 & 147) == 146) {
            if (i20 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(178403167, i13, -1, "net.one97.paytm.postpaymentsdk.view.custom.PpsNoteMessages (PpsBottomSheetNoteCard.kt:112)");
            }
            i14 = 0;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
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
            sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a2, mY3jR4.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR4.dUI84());
            function2AXYSYCVY = mY3jR4.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR4.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt7 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(1314806937);
            sFMiYaMK94T.rJCQt16(-927418931);
            if (list.size() == 1) {
                osx7Pl0E((String) CollectionsKt.first(list), zTkvew4, sFMiYaMK94T, i13 & 112);
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.uYRSwDm();
                sFMiYa2 = sFMiYaMK94T;
                jqavh4 = jqavh3;
            } else {
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-927413579);
                i15 = 0;
                while (r27.hasNext()) {
                    int i23 = i15 + 1;
                    if (i15 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    str = (String) obj;
                    sFMiYaMK94T.rJCQt16(-927412666);
                    if (i15 > 0) {
                        androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_4dp, sFMiYaMK94T, i14)), sFMiYaMK94T, i14);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    if (AfGFIA.k1RnCK1W(str)) {
                        sFMiYaMK94T.rJCQt16(883723436);
                        androidx.compose.runtime.SFMiYa sFMiYa6 = sFMiYaMK94T;
                        AfGFIA.jdF33N(str, null, zTkvew4, null, 0.0f, null, sFMiYa6, (i13 << 3) & 896, 58);
                        sFMiYa6.uYRSwDm();
                        sFMiYa4 = sFMiYa6;
                        i18 = i19;
                        z10 = z11;
                        i17 = i13;
                        i16 = i14;
                        jqavh5 = jqavh3;
                    } else {
                        sFMiYa3 = sFMiYaMK94T;
                        int i24 = i14;
                        sFMiYa3.rJCQt16(883816002);
                        androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Q1ORKN2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a.q1ORKN();
                        androidx.compose.ui.JQAVH.MY3jR mY3jR5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Q1ORKN2, sFMiYa3, i19);
                        iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, i24);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYa3.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, mY3jR5);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR6 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        function0EszJ2B0a2 = mY3jR6.eszJ2B0a();
                        if (sFMiYa3.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYa3.rjljd6i();
                        if (sFMiYa3.eImdmIyv()) {
                            sFMiYa3.rrOpSI(function0EszJ2B0a2);
                        } else {
                            sFMiYa3.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa3);
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY2, mY3jR6.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp4, mY3jR6.dUI84());
                        function2AXYSYCVY2 = mY3jR6.aXYSYCVY();
                        if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                        } else {
                            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E4, mY3jR6.osx7Pl0E());
                        androidx.compose.foundation.layout.BcXKTU bcXKTU2 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                        sFMiYa4 = sFMiYa3;
                        i16 = i24;
                        z10 = z11;
                        jqavh5 = jqavh3;
                        i17 = i13;
                        i18 = i19;
                        androidx.compose.material3.IvVqPzQ.aXYSYCVY("•", androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR5, 0.0f, 0.0f, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_8dp, sFMiYa3, i24), 0.0f, 11, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3, sFMiYa4, 6, (i13 << 15) & 3670016, 65532);
                        AfGFIA.yiLiUsMh(str, androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU2, mY3jR5, 1.0f, false, 2, null), zTkvew3, false, 0, 0, null, null, 0L, 0, null, sFMiYa4, (i17 << 3) & 896, 0, 2040);
                        sFMiYa4.dUI84();
                        sFMiYa4.uYRSwDm();
                    }
                    zTkvew4 = zTkvew3;
                    sFMiYaMK94T = sFMiYa4;
                    i15 = i23;
                    i14 = i16;
                    z11 = z10;
                    jqavh3 = jqavh5;
                    i13 = i17;
                    i19 = i18;
                }
                sFMiYa2 = sFMiYaMK94T;
                jqavh4 = jqavh3;
                sFMiYa2.uYRSwDm();
                sFMiYa2.uYRSwDm();
            }
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh2 = jqavh4;
        } else {
            if (i20 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(178403167, i13, -1, "net.one97.paytm.postpaymentsdk.view.custom.PpsNoteMessages (PpsBottomSheetNoteCard.kt:112)");
            }
            i14 = 0;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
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
            sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a3, mY3jR7.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR7.dUI84());
            function2AXYSYCVY = mY3jR7.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR7.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt8 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            sFMiYaMK94T.rJCQt16(1314806937);
            sFMiYaMK94T.rJCQt16(-927418931);
            if (list.size() == 1) {
                osx7Pl0E((String) CollectionsKt.first(list), zTkvew4, sFMiYaMK94T, i13 & 112);
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.uYRSwDm();
                sFMiYa2 = sFMiYaMK94T;
                jqavh4 = jqavh3;
            } else {
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-927413579);
                i15 = 0;
                while (r27.hasNext()) {
                    int i25 = i15 + 1;
                    if (i15 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    str = (String) obj;
                    sFMiYaMK94T.rJCQt16(-927412666);
                    if (i15 > 0) {
                        androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.ui.JQAVH.eszJ2B0a, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_4dp, sFMiYaMK94T, i14)), sFMiYaMK94T, i14);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    if (AfGFIA.k1RnCK1W(str)) {
                        sFMiYaMK94T.rJCQt16(883723436);
                        androidx.compose.runtime.SFMiYa sFMiYa7 = sFMiYaMK94T;
                        AfGFIA.jdF33N(str, null, zTkvew4, null, 0.0f, null, sFMiYa7, (i13 << 3) & 896, 58);
                        sFMiYa7.uYRSwDm();
                        sFMiYa4 = sFMiYa7;
                        i18 = i19;
                        z10 = z11;
                        i17 = i13;
                        i16 = i14;
                        jqavh5 = jqavh3;
                    } else {
                        sFMiYa3 = sFMiYaMK94T;
                        int i26 = i14;
                        sFMiYa3.rJCQt16(883816002);
                        androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Q1ORKN3 = androidx.compose.ui.RFQ3AA8.eszJ2B0a.q1ORKN();
                        androidx.compose.ui.JQAVH.MY3jR mY3jR8 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY3 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Q1ORKN3, sFMiYa3, i19);
                        iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, i26);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYa3.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, mY3jR8);
                        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR9 = androidx.compose.ui.node.W7Cnq5.dUI84;
                        function0EszJ2B0a2 = mY3jR9.eszJ2B0a();
                        if (sFMiYa3.eTQUrp() == null) {
                            androidx.compose.runtime.Lx1jI.eLbhX59K();
                        }
                        sFMiYa3.rjljd6i();
                        if (sFMiYa3.eImdmIyv()) {
                            sFMiYa3.rrOpSI(function0EszJ2B0a2);
                        } else {
                            sFMiYa3.ivfTYNl();
                        }
                        sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa3);
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY3, mY3jR9.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp6, mY3jR9.dUI84());
                        function2AXYSYCVY2 = mY3jR9.aXYSYCVY();
                        if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                        } else {
                            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E6, mY3jR9.osx7Pl0E());
                        androidx.compose.foundation.layout.BcXKTU bcXKTU3 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                        sFMiYa4 = sFMiYa3;
                        i16 = i26;
                        z10 = z11;
                        jqavh5 = jqavh3;
                        i17 = i13;
                        i18 = i19;
                        androidx.compose.material3.IvVqPzQ.aXYSYCVY("•", androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR8, 0.0f, 0.0f, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_8dp, sFMiYa3, i26), 0.0f, 11, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3, sFMiYa4, 6, (i13 << 15) & 3670016, 65532);
                        AfGFIA.yiLiUsMh(str, androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU3, mY3jR8, 1.0f, false, 2, null), zTkvew3, false, 0, 0, null, null, 0L, 0, null, sFMiYa4, (i17 << 3) & 896, 0, 2040);
                        sFMiYa4.dUI84();
                        sFMiYa4.uYRSwDm();
                    }
                    zTkvew4 = zTkvew3;
                    sFMiYaMK94T = sFMiYa4;
                    i15 = i25;
                    i14 = i16;
                    z11 = z10;
                    jqavh3 = jqavh5;
                    i13 = i17;
                    i19 = i18;
                }
                sFMiYa2 = sFMiYaMK94T;
                jqavh4 = jqavh3;
                sFMiYa2.uYRSwDm();
                sFMiYa2.uYRSwDm();
            }
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh2 = jqavh4;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.postpaymentsdk.view.custom.ArqY6z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return EzDLb.rjljd6i(list, zTkvew3, jqavh2, i10, i11, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    public static final void osx7Pl0E(String str, androidx.compose.ui.text.ZTkvew3 zTkvew3, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        final String str2 = str;
        final androidx.compose.ui.text.ZTkvew3 zTkvew4 = zTkvew3;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1466406106);
        if ((i10 & 6) == 0) {
            i11 = i10 | (sFMiYaMK94T.mTWLV(str2) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(zTkvew4) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1466406106, i11, -1, "net.one97.paytm.postpaymentsdk.view.custom.PpsNoteMessage (PpsBottomSheetNoteCard.kt:139)");
            }
            if (AfGFIA.k1RnCK1W(str2)) {
                sFMiYaMK94T.rJCQt16(135383581);
                AfGFIA.jdF33N(str2, null, zTkvew4, null, 0.0f, null, sFMiYaMK94T, (i11 & 14) | ((i11 << 3) & 896), 58);
                sFMiYaMK94T.uYRSwDm();
                str2 = str;
                zTkvew4 = zTkvew3;
            } else {
                sFMiYaMK94T.rJCQt16(135449859);
                str2 = str;
                zTkvew4 = zTkvew3;
                AfGFIA.yiLiUsMh(str2, null, zTkvew4, false, 0, 0, null, null, 0L, 0, null, sFMiYaMK94T, (i11 & 14) | ((i11 << 3) & 896), 0, 2042);
                sFMiYaMK94T.uYRSwDm();
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.postpaymentsdk.view.custom.ANdw3bYe
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EzDLb.dUI84(str2, zTkvew4, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit rjljd6i(List list, androidx.compose.ui.text.ZTkvew3 zTkvew3, androidx.compose.ui.JQAVH jqavh, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        oZ7qYn(list, zTkvew3, jqavh, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0079 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x007b  */
    /* JADX WARN: Code duplicated, block: B:42:0x007e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0085  */
    /* JADX WARN: Code duplicated, block: B:48:0x0100  */
    /* JADX WARN: Code duplicated, block: B:51:0x010c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0110  */
    /* JADX WARN: Code duplicated, block: B:55:0x012f  */
    /* JADX WARN: Code duplicated, block: B:57:0x013d  */
    /* JADX WARN: Code duplicated, block: B:60:0x017b  */
    /* JADX WARN: Code duplicated, block: B:63:0x0187  */
    /* JADX WARN: Code duplicated, block: B:64:0x018b  */
    /* JADX WARN: Code duplicated, block: B:67:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:69:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:72:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:75:0x034b  */
    /* JADX WARN: Code duplicated, block: B:79:0x0356  */
    /* JADX WARN: Code duplicated, block: B:81:? A[RETURN, SYNTHETIC] */
    public static final void zDWsfFRp(final String note, final List messages, androidx.compose.ui.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.JQAVH jqavh2;
        androidx.compose.ui.JQAVH jqavh3;
        long jAXYSYCVY;
        int i13;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        androidx.compose.ui.JQAVH.MY3jR mY3jR;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        int i14;
        final androidx.compose.ui.JQAVH jqavh4;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(note, "note");
        Intrinsics.checkNotNullParameter(messages, "messages");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(863680710);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(note) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(messages) ? 32 : 16;
        }
        int i15 = i11 & 4;
        if (i15 == 0) {
            if ((i10 & 384) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? 256 : 128;
            }
            if ((i12 & 147) == 146 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i15 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(863680710, i12, -1, "net.one97.paytm.postpaymentsdk.view.custom.PpsBottomSheetNoteCard (PpsBottomSheetNoteCard.kt:54)");
                }
                Context context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                p205gl.O5Z56VT6 o5z56vt6 = p205gl.O5Z56VT6.eszJ2B0a;
                jAXYSYCVY = androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.kOOHmYh(context));
                androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
                int i16 = Sk.RFQ3AA8.dimen_16dp;
                androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(jqavhOZ7qYn, yse280u.XbU7b.eszJ2B0a(i16, sFMiYaMK94T, 0), 0.0f, 2, null), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt6.uTIfLNK0(context)), r11p5ikb.GU39Hcg.ivfTYNl(yse280u.XbU7b.eszJ2B0a(i16, sFMiYaMK94T, 0)));
                i13 = Sk.RFQ3AA8.dimen_12dp;
                androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(jqavhELbhX59K, yse280u.XbU7b.eszJ2B0a(i13, sFMiYaMK94T, 0), yse280u.XbU7b.eszJ2B0a(i16, sFMiYaMK94T, 0)), "pps_note_card");
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = n1vNRFSd.oZ7qYn();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, mY3jR2.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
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
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
                function2AXYSYCVY = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt7 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Q1ORKN = mY3jR2.q1ORKN();
                mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), interfaceC0503RFQ3AA8Q1ORKN, sFMiYaMK94T, 48);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR);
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
                sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
                function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                i14 = i12;
                androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(Sk.LNd998w.pps_security, sFMiYaMK94T, 0), null, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_20dp, sFMiYaMK94T, 0)), "pps_note_icon"), null, null, 0.0f, null, sFMiYaMK94T, 48, 120);
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_8dp, sFMiYaMK94T, 0)), sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH jqavh5 = jqavh3;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(note, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, mY3jR, 1.0f, false, 2, null), "pps_note_text"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY(), jAXYSYCVY, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYaMK94T, i14 & 14, 0, 65532);
                sFMiYaMK94T = sFMiYaMK94T;
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.rJCQt16(603902755);
                if (!messages.isEmpty()) {
                    androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(i13, sFMiYaMK94T, 0)), sFMiYaMK94T, 0);
                    oZ7qYn(messages, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a(), jAXYSYCVY, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, fxz8mb.XR9Xco.zDWsfFRp(1.5d), null, null, null, 0, 0, null, 16646142, null), androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_4dp, sFMiYaMK94T, 0), 0.0f, 0.0f, 0.0f, 14, null), "pps_note_messages"), sFMiYaMK94T, (i14 >> 3) & 14, 0);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh5;
            } else {
                sFMiYaMK94T.qLLw0g();
                jqavh4 = jqavh2;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.postpaymentsdk.view.custom.DuA2vx
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return EzDLb.ivfTYNl(note, messages, jqavh4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 384;
        jqavh2 = jqavh;
        if ((i12 & 147) == 146) {
            if (i15 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(863680710, i12, -1, "net.one97.paytm.postpaymentsdk.view.custom.PpsBottomSheetNoteCard (PpsBottomSheetNoteCard.kt:54)");
            }
            Context context2 = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            p205gl.O5Z56VT6 o5z56vt8 = p205gl.O5Z56VT6.eszJ2B0a;
            jAXYSYCVY = androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt8.kOOHmYh(context2));
            androidx.compose.ui.JQAVH jqavhOZ7qYn2 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
            int i17 = Sk.RFQ3AA8.dimen_16dp;
            androidx.compose.ui.JQAVH jqavhELbhX59K2 = androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(jqavhOZ7qYn2, yse280u.XbU7b.eszJ2B0a(i17, sFMiYaMK94T, 0), 0.0f, 2, null), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt8.uTIfLNK0(context2)), r11p5ikb.GU39Hcg.ivfTYNl(yse280u.XbU7b.eszJ2B0a(i17, sFMiYaMK94T, 0)));
            i13 = Sk.RFQ3AA8.dimen_12dp;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(jqavhELbhX59K2, yse280u.XbU7b.eszJ2B0a(i13, sFMiYaMK94T, 0), yse280u.XbU7b.eszJ2B0a(i17, sFMiYaMK94T, 0)), "pps_note_card");
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd2 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn2 = n1vNRFSd2.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR4 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn2, mY3jR4.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a2);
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
            sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a2, mY3jR5.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR5.dUI84());
            function2AXYSYCVY = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR5.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt9 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Q1ORKN2 = mY3jR4.q1ORKN();
            mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd2.dUI84(), interfaceC0503RFQ3AA8Q1ORKN2, sFMiYaMK94T, 48);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR);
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
            sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY2, mY3jR5.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp4, mY3jR5.dUI84());
            function2AXYSYCVY2 = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E4, mY3jR5.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU2 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            i14 = i12;
            androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(Sk.LNd998w.pps_security, sFMiYaMK94T, 0), null, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_20dp, sFMiYaMK94T, 0)), "pps_note_icon"), null, null, 0.0f, null, sFMiYaMK94T, 48, 120);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_8dp, sFMiYaMK94T, 0)), sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH jqavh6 = jqavh3;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(note, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU2, mY3jR, 1.0f, false, 2, null), "pps_note_text"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY(), jAXYSYCVY, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYaMK94T, i14 & 14, 0, 65532);
            sFMiYaMK94T = sFMiYaMK94T;
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.rJCQt16(603902755);
            if (!messages.isEmpty()) {
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(i13, sFMiYaMK94T, 0)), sFMiYaMK94T, 0);
                oZ7qYn(messages, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a(), jAXYSYCVY, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, fxz8mb.XR9Xco.zDWsfFRp(1.5d), null, null, null, 0, 0, null, 16646142, null), androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_4dp, sFMiYaMK94T, 0), 0.0f, 0.0f, 0.0f, 14, null), "pps_note_messages"), sFMiYaMK94T, (i14 >> 3) & 14, 0);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh6;
        } else {
            if (i15 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(863680710, i12, -1, "net.one97.paytm.postpaymentsdk.view.custom.PpsBottomSheetNoteCard (PpsBottomSheetNoteCard.kt:54)");
            }
            Context context3 = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
            p205gl.O5Z56VT6 o5z56vt10 = p205gl.O5Z56VT6.eszJ2B0a;
            jAXYSYCVY = androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt10.kOOHmYh(context3));
            androidx.compose.ui.JQAVH jqavhOZ7qYn3 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
            int i18 = Sk.RFQ3AA8.dimen_16dp;
            androidx.compose.ui.JQAVH jqavhELbhX59K3 = androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(jqavhOZ7qYn3, yse280u.XbU7b.eszJ2B0a(i18, sFMiYaMK94T, 0), 0.0f, 2, null), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(o5z56vt10.uTIfLNK0(context3)), r11p5ikb.GU39Hcg.ivfTYNl(yse280u.XbU7b.eszJ2B0a(i18, sFMiYaMK94T, 0)));
            i13 = Sk.RFQ3AA8.dimen_12dp;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(jqavhELbhX59K3, yse280u.XbU7b.eszJ2B0a(i13, sFMiYaMK94T, 0), yse280u.XbU7b.eszJ2B0a(i18, sFMiYaMK94T, 0)), "pps_note_card");
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd3 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn3 = n1vNRFSd3.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR6 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn3, mY3jR6.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a3);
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
            sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a3, mY3jR7.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR7.dUI84());
            function2AXYSYCVY = mY3jR7.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR7.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt11 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Q1ORKN3 = mY3jR6.q1ORKN();
            mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY3 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd3.dUI84(), interfaceC0503RFQ3AA8Q1ORKN3, sFMiYaMK94T, 48);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR);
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
            sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY3, mY3jR7.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp6, mY3jR7.dUI84());
            function2AXYSYCVY2 = mY3jR7.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E6, mY3jR7.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU3 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            i14 = i12;
            androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(Sk.LNd998w.pps_security, sFMiYaMK94T, 0), null, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_20dp, sFMiYaMK94T, 0)), "pps_note_icon"), null, null, 0.0f, null, sFMiYaMK94T, 48, 120);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_8dp, sFMiYaMK94T, 0)), sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH jqavh7 = jqavh3;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(note, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU3, mY3jR, 1.0f, false, 2, null), "pps_note_text"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).aXYSYCVY(), jAXYSYCVY, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYaMK94T, i14 & 14, 0, 65532);
            sFMiYaMK94T = sFMiYaMK94T;
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.rJCQt16(603902755);
            if (!messages.isEmpty()) {
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, yse280u.XbU7b.eszJ2B0a(i13, sFMiYaMK94T, 0)), sFMiYaMK94T, 0);
                oZ7qYn(messages, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a(), jAXYSYCVY, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, fxz8mb.XR9Xco.zDWsfFRp(1.5d), null, null, null, 0, 0, null, 16646142, null), androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR, yse280u.XbU7b.eszJ2B0a(Sk.RFQ3AA8.dimen_4dp, sFMiYaMK94T, 0), 0.0f, 0.0f, 0.0f, 14, null), "pps_note_messages"), sFMiYaMK94T, (i14 >> 3) & 14, 0);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh7;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.postpaymentsdk.view.custom.DuA2vx
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return EzDLb.ivfTYNl(note, messages, jqavh4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final List zPJpxWz(TxnMeta txnMeta) {
        Intrinsics.checkNotNullParameter(txnMeta, "<this>");
        Iterable metaInfo = txnMeta.getMetaInfo();
        if (metaInfo == null) {
            metaInfo = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = metaInfo.iterator();
        while (it2.hasNext()) {
            String label = ((MetaInfo) it2.next()).getLabel();
            if (label == null || StringsKt.isBlank(label)) {
                label = null;
            }
            if (label != null) {
                arrayList.add(label);
            }
        }
        return arrayList;
    }
}
