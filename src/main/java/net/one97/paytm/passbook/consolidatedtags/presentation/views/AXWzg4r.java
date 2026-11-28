package net.one97.paytm.passbook.consolidatedtags.presentation.views;

import androidx.compose.foundation.CPitRVD;
import androidx.compose.foundation.layout.BcXKTU;
import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.foundation.layout.FjjWA4N;
import androidx.compose.foundation.layout.VaiTyLF;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.graphics.ANa7XE;
import androidx.compose.ui.graphics.IvVqPzQ;
import androidx.compose.ui.layout.UvR31Td;
import androidx.compose.ui.platform.CuakH3s9;
import com.paytm.network.utils.RedirectTrail;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.passbook.common.compose.Q5YIo;
import net.one97.paytm.passbook.common.compose.VX4rr;
import net.one97.paytm.passbook.consolidatedtags.presentation.component.AfGFIA;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class AXWzg4r {
    public static final float eszJ2B0a = fxz8mb.GU39Hcg.qLLw0g(-36);
    public static final float aXYSYCVY = fxz8mb.GU39Hcg.qLLw0g(36);
    public static final float eLbhX59K = fxz8mb.GU39Hcg.qLLw0g(52);

    public static final Unit jAM6dcNA(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.JmXmcSi.eszJ2B0a(semantics, true);
        return Unit.INSTANCE;
    }

    public static final float mTWLV(fxz8mb.LNd998w lNd998w, CPitRVD cPitRVD) {
        float fWsnPLH = lNd998w.wsnPLH(eLbhX59K);
        if (fWsnPLH <= 0.0f) {
            return 0.0f;
        }
        return 1.0f - RangesKt.coerceIn(cPitRVD.yxejkub() / fWsnPLH, 0.0f, 1.0f);
    }

    public static final void oZ7qYn(final net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.AAnYcst.MY3jR mY3jR, final Function2 function2, Function0 function0, final Function0 function1, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        androidx.compose.ui.JQAVH jqavh;
        boolean z10;
        androidx.compose.ui.JQAVH jqavh2;
        int i16;
        int i17;
        int i18;
        int i19;
        Function0 function3 = function0;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(646408361);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.aNB31q(mY3jR) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function2) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function3) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(function1) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 1171) == 1170 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(646408361, i11, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.views.SpendContentBody (UserTagSummaryScreenV2.kt:245)");
            }
            if (mY3jR.eLbhX59K() > 0) {
                sFMiYaMK94T.rJCQt16(-1469036242);
                int iIvfTYNl = mY3jR.aXYSYCVY().ivfTYNl();
                int iELbhX59K = mY3jR.eLbhX59K();
                boolean z11 = iIvfTYNl > iELbhX59K;
                boolean zOsx7Pl0E = mY3jR.aXYSYCVY().osx7Pl0E();
                boolean z12 = (zOsx7Pl0E || iIvfTYNl == iELbhX59K) ? false : true;
                androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhOZ7qYn = Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null);
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR3 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8EszJ2B0a = mY3jR3.eszJ2B0a();
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), interfaceC0503RFQ3AA8EszJ2B0a, sFMiYaMK94T, 48);
                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR4 = androidx.compose.ui.node.W7Cnq5.dUI84;
                Function0 function0EszJ2B0a = mY3jR4.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR4.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR4.dUI84());
                Function2 function2AXYSYCVY = mY3jR4.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR4.osx7Pl0E());
                int i20 = i11 >> 3;
                AfGFIA.mTWLV(iIvfTYNl, androidx.compose.foundation.layout.CPitRVD.ivfTYNl(BcXKTU.eszJ2B0a, mY3jR2, 1.0f, false, 2, null), function1, sFMiYaMK94T, i20 & 896, 0);
                sFMiYaMK94T.rJCQt16(-605398425);
                if (z12) {
                    z10 = z11;
                    net.one97.paytm.passbook.consolidatedtags.presentation.component.W7Cnq5.osx7Pl0E(z10, z11 ? iIvfTYNl - iELbhX59K : iELbhX59K - iIvfTYNl, null, sFMiYaMK94T, 0, 4);
                } else {
                    z10 = z11;
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                if (zOsx7Pl0E) {
                    jqavh2 = null;
                    i12 = i11;
                    i16 = 1;
                    sFMiYaMK94T.rJCQt16(-1465107860);
                    i13 = 8;
                    i17 = 0;
                    function3 = function0;
                    AfGFIA.zPJpxWz(iELbhX59K, function3, Db8eU7XV.uYRSwDm(mY3jR2, 0.0f, fxz8mb.GU39Hcg.qLLw0g(4), 0.0f, 0.0f, 13, null), mY3jR.eszJ2B0a(), sFMiYaMK94T, (i20 & 112) | 384, 0);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(-1467744875);
                    androidx.compose.ui.JQAVH jqavhOZ7qYn2 = Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null);
                    UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR3.yxejkub(), false);
                    int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn2);
                    Function0 function0EszJ2B0a2 = mY3jR4.eszJ2B0a();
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
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn, mY3jR4.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR4.dUI84());
                    Function2 function2AXYSYCVY2 = mY3jR4.aXYSYCVY();
                    if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                        sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR4.osx7Pl0E());
                    androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavhOZ7qYn3 = Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null);
                    UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR3.qLLw0g(), sFMiYaMK94T, 0);
                    int iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn3);
                    Function0 function0EszJ2B0a3 = mY3jR4.eszJ2B0a();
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
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdEszJ2B0a, mY3jR4.ivfTYNl());
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR4.dUI84());
                    Function2 function2AXYSYCVY3 = mY3jR4.aXYSYCVY();
                    if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                        sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                        sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                    }
                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR4.osx7Pl0E());
                    androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                    i12 = i11;
                    AfGFIA.zPJpxWz(iELbhX59K, function3, Db8eU7XV.uYRSwDm(mY3jR2, 0.0f, fxz8mb.GU39Hcg.qLLw0g(4), 0.0f, 0.0f, 13, null), mY3jR.eszJ2B0a(), sFMiYaMK94T, (i20 & 112) | 384, 0);
                    FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(12)), sFMiYaMK94T, 6);
                    sFMiYaMK94T.dUI84();
                    sFMiYaMK94T.rJCQt16(-605364349);
                    if (z12) {
                        androidx.compose.ui.graphics.BcXKTU bcXKTURJCQt16 = androidx.compose.ui.graphics.BcXKTU.MY3jR.rJCQt16(androidx.compose.ui.graphics.BcXKTU.Companion, CollectionsKt.listOf((Object[]) new ANa7XE[]{ANa7XE.rjljd6i(IvVqPzQ.zDWsfFRp(z10 ? 4292947514L : 4279596763L)), ANa7XE.rjljd6i(ANa7XE.aXYSYCVY.ivfTYNl())}), 0.0f, 0.0f, 0, 14, null);
                        i18 = iIvfTYNl;
                        float fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(((float) Math.abs(i18 - iELbhX59K)) / ((float) Math.max(i18, Math.max(iELbhX59K, 1))) >= 0.1f ? 20 : 10);
                        androidx.compose.ui.JQAVH jqavhZPJpxWz = bv3FS.zPJpxWz(mY3jR2);
                        UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR3.yxejkub(), false);
                        int iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZPJpxWz);
                        Function0 function0EszJ2B0a4 = mY3jR4.eszJ2B0a();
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
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdOZ7qYn2, mY3jR4.ivfTYNl());
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp4, mY3jR4.dUI84());
                        Function2 function2AXYSYCVY4 = mY3jR4.aXYSYCVY();
                        if (sFMiYaEszJ2B0a4.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a4.sgXstV(), Integer.valueOf(iEszJ2B0a4))) {
                            sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                            sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                        }
                        WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E4, mY3jR4.osx7Pl0E());
                        i19 = 1;
                        androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(Wg91SLQ.zDWsfFRp(Wg91SLQ.sMxPLer(Db8eU7XV.uYRSwDm(bv3FS.dUI84(mY3jR2, mY3jR3.uYRSwDm()), 0.0f, 0.0f, fQLLw0g, 0.0f, 11, null), fxz8mb.GU39Hcg.qLLw0g((float) 0.5d)), 0.0f, 1, null), bcXKTURJCQt16, null, 0.0f, 6, null), sFMiYaMK94T, 0);
                        sFMiYaMK94T.dUI84();
                    } else {
                        i18 = 
                        /*  JADX ERROR: Method code generation error
                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x03bd: MOVE (r8v14 'i18' int) = (r8v9 int) in method: net.one97.paytm.passbook.consolidatedtags.presentation.views.AXWzg4r.oZ7qYn(net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.AAnYcst$MY3jR, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.SFMiYa, int):void, file: classes13.dex
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:140)
                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r8v9 int
                            	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                            */
                        /*
                            Method dump skipped, instruction units count: 1457
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: net.one97.paytm.passbook.consolidatedtags.presentation.views.AXWzg4r.oZ7qYn(net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.AAnYcst$MY3jR, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.SFMiYa, int):void");
                    }

                    /* JADX WARN: Code duplicated, block: B:102:0x0136  */
                    /* JADX WARN: Code duplicated, block: B:103:0x013b  */
                    /* JADX WARN: Code duplicated, block: B:105:0x0141  */
                    /* JADX WARN: Code duplicated, block: B:107:0x0147  */
                    /* JADX WARN: Code duplicated, block: B:108:0x014a  */
                    /* JADX WARN: Code duplicated, block: B:116:0x0166 A[DONT_INVERT] */
                    /* JADX WARN: Code duplicated, block: B:117:0x0168  */
                    /* JADX WARN: Code duplicated, block: B:119:0x017a  */
                    /* JADX WARN: Code duplicated, block: B:121:0x0188  */
                    /* JADX WARN: Code duplicated, block: B:124:0x018f  */
                    /* JADX WARN: Code duplicated, block: B:127:0x01c2  */
                    /* JADX WARN: Code duplicated, block: B:130:0x0210  */
                    /* JADX WARN: Code duplicated, block: B:133:0x024c  */
                    /* JADX WARN: Code duplicated, block: B:136:0x0258  */
                    /* JADX WARN: Code duplicated, block: B:137:0x025c  */
                    /* JADX WARN: Code duplicated, block: B:140:0x027b  */
                    /* JADX WARN: Code duplicated, block: B:142:0x0289  */
                    /* JADX WARN: Code duplicated, block: B:145:0x02f1  */
                    /* JADX WARN: Code duplicated, block: B:149:0x02f9  */
                    /* JADX WARN: Code duplicated, block: B:152:0x030d  */
                    /* JADX WARN: Code duplicated, block: B:153:0x030f  */
                    /* JADX WARN: Code duplicated, block: B:156:0x035b  */
                    /* JADX WARN: Code duplicated, block: B:159:0x0367  */
                    /* JADX WARN: Code duplicated, block: B:160:0x036b  */
                    /* JADX WARN: Code duplicated, block: B:163:0x038a  */
                    /* JADX WARN: Code duplicated, block: B:165:0x0398  */
                    /* JADX WARN: Code duplicated, block: B:168:0x03af  */
                    /* JADX WARN: Code duplicated, block: B:172:0x03b8  */
                    /* JADX WARN: Code duplicated, block: B:175:0x03bf  */
                    /* JADX WARN: Code duplicated, block: B:177:0x03d0  */
                    /* JADX WARN: Code duplicated, block: B:180:0x040f  */
                    /* JADX WARN: Code duplicated, block: B:183:0x0440  */
                    /* JADX WARN: Code duplicated, block: B:186:0x044c  */
                    /* JADX WARN: Code duplicated, block: B:187:0x0450  */
                    /* JADX WARN: Code duplicated, block: B:190:0x046f  */
                    /* JADX WARN: Code duplicated, block: B:192:0x047d  */
                    /* JADX WARN: Code duplicated, block: B:195:0x0494  */
                    /* JADX WARN: Code duplicated, block: B:196:0x04ba  */
                    /* JADX WARN: Code duplicated, block: B:199:0x04f9  */
                    /* JADX WARN: Code duplicated, block: B:201:0x050e  */
                    /* JADX WARN: Code duplicated, block: B:203:0x0512  */
                    /* JADX WARN: Code duplicated, block: B:204:0x052f  */
                    /* JADX WARN: Code duplicated, block: B:206:0x0535  */
                    /* JADX WARN: Code duplicated, block: B:208:0x055f  */
                    /* JADX WARN: Code duplicated, block: B:210:0x0583  */
                    /* JADX WARN: Code duplicated, block: B:212:0x058a  */
                    /* JADX WARN: Code duplicated, block: B:215:0x05c8  */
                    /* JADX WARN: Code duplicated, block: B:218:0x05e5  */
                    /* JADX WARN: Code duplicated, block: B:222:0x05ef  */
                    /* JADX WARN: Code duplicated, block: B:224:0x060a  */
                    /* JADX WARN: Code duplicated, block: B:226:? A[RETURN, SYNTHETIC] */
                    /* JADX WARN: Code duplicated, block: B:62:0x00d0  */
                    /* JADX WARN: Code duplicated, block: B:63:0x00d3  */
                    /* JADX WARN: Code duplicated, block: B:65:0x00d7  */
                    /* JADX WARN: Code duplicated, block: B:67:0x00dd  */
                    /* JADX WARN: Code duplicated, block: B:68:0x00e0  */
                    /* JADX WARN: Code duplicated, block: B:72:0x00ea  */
                    /* JADX WARN: Code duplicated, block: B:73:0x00ed  */
                    /* JADX WARN: Code duplicated, block: B:75:0x00f1  */
                    /* JADX WARN: Code duplicated, block: B:77:0x00f7  */
                    /* JADX WARN: Code duplicated, block: B:78:0x00fa  */
                    /* JADX WARN: Code duplicated, block: B:82:0x0104  */
                    /* JADX WARN: Code duplicated, block: B:83:0x0107  */
                    /* JADX WARN: Code duplicated, block: B:85:0x010b  */
                    /* JADX WARN: Code duplicated, block: B:87:0x0111  */
                    /* JADX WARN: Code duplicated, block: B:88:0x0114  */
                    /* JADX WARN: Code duplicated, block: B:92:0x011d  */
                    /* JADX WARN: Code duplicated, block: B:93:0x0120  */
                    /* JADX WARN: Code duplicated, block: B:95:0x0124  */
                    /* JADX WARN: Code duplicated, block: B:97:0x012a  */
                    /* JADX WARN: Code duplicated, block: B:98:0x012d  */
                    public static final void q1ORKN(final p020ah.MY3jR monthListState, final net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.AAnYcst spendContentState, final List instrumentTabs, final boolean z10, final int i10, final Function1 onInstrumentSelected, final Function0 onBackPressed, final Function2 onCategoryClick, final Function0 onSetSpendLimitClick, Function0 function0, androidx.compose.runtime.SFMiYa sFMiYa, final int i11, final int i12) {
                        int i13;
                        int i14;
                        int i15;
                        int i16;
                        int i17;
                        int i18;
                        Function0 function1;
                        int i19;
                        Function0 function2;
                        final CPitRVD cPitRVDELbhX59K;
                        final fxz8mb.LNd998w lNd998w;
                        Object objSgXstV;
                        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
                        Function0 function3;
                        Object objSgXstV2;
                        int iEszJ2B0a;
                        Function0 function0EszJ2B0a;
                        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
                        Function2 function2AXYSYCVY;
                        androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6;
                        int i20;
                        int i21;
                        androidx.compose.ui.JQAVH jqavhAXYSYCVY;
                        androidx.compose.runtime.SFMiYa sFMiYa2;
                        boolean z11;
                        int i22;
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E;
                        int i23;
                        int iEszJ2B0a2;
                        Function0 function0EszJ2B0a2;
                        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2;
                        Function2 function2AXYSYCVY2;
                        int i24;
                        androidx.compose.ui.JQAVH jqavh;
                        float f10;
                        float f11;
                        int iEszJ2B0a3;
                        Function0 function0EszJ2B0a3;
                        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3;
                        Function2 function2AXYSYCVY3;
                        androidx.compose.ui.JQAVH jqavh2;
                        Function0 function4;
                        float f12;
                        Object objSgXstV3;
                        final Function0 function5;
                        Object objSgXstV4;
                        OTtpwH oTtpwHNyeBEo;
                        Intrinsics.checkNotNullParameter(monthListState, "monthListState");
                        Intrinsics.checkNotNullParameter(spendContentState, "spendContentState");
                        Intrinsics.checkNotNullParameter(instrumentTabs, "instrumentTabs");
                        Intrinsics.checkNotNullParameter(onInstrumentSelected, "onInstrumentSelected");
                        Intrinsics.checkNotNullParameter(onBackPressed, "onBackPressed");
                        Intrinsics.checkNotNullParameter(onCategoryClick, "onCategoryClick");
                        Intrinsics.checkNotNullParameter(onSetSpendLimitClick, "onSetSpendLimitClick");
                        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-304661829);
                        if ((i12 & 1) != 0) {
                            i13 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            i13 = ((i11 & 8) == 0 ? sFMiYaMK94T.mTWLV(monthListState) : sFMiYaMK94T.aNB31q(monthListState) ? 4 : 2) | i11;
                        } else {
                            i13 = i11;
                        }
                        if ((i12 & 2) != 0) {
                            i13 |= 48;
                        } else if ((i11 & 48) == 0) {
                            i13 |= (i11 & 64) == 0 ? sFMiYaMK94T.mTWLV(spendContentState) : sFMiYaMK94T.aNB31q(spendContentState) ? 32 : 16;
                        }
                        if ((i12 & 4) != 0) {
                            i13 |= 384;
                        } else if ((i11 & 384) == 0) {
                            i13 |= sFMiYaMK94T.aNB31q(instrumentTabs) ? 256 : 128;
                        }
                        if ((i12 & 8) != 0) {
                            i13 |= 3072;
                        } else if ((i11 & 3072) == 0) {
                            i13 |= sFMiYaMK94T.rtsRj(z10) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
                        }
                        if ((i12 & 16) == 0) {
                            if ((i11 & 24576) == 0) {
                                i13 |= sFMiYaMK94T.n84TFkA9(i10) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
                            }
                            if ((i12 & 32) != 0) {
                                i13 |= 196608;
                            } else if ((i11 & 196608) == 0) {
                                if (sFMiYaMK94T.aNB31q(onInstrumentSelected)) {
                                    i14 = 131072;
                                } else {
                                    i14 = 65536;
                                }
                                i13 |= i14;
                            }
                            if ((i12 & 64) != 0) {
                                i13 |= 1572864;
                            } else if ((i11 & 1572864) == 0) {
                                if (sFMiYaMK94T.aNB31q(onBackPressed)) {
                                    i15 = 1048576;
                                } else {
                                    i15 = 524288;
                                }
                                i13 |= i15;
                            }
                            if ((i12 & 128) != 0) {
                                i13 |= 12582912;
                            } else if ((i11 & 12582912) == 0) {
                                if (sFMiYaMK94T.aNB31q(onCategoryClick)) {
                                    i16 = 8388608;
                                } else {
                                    i16 = 4194304;
                                }
                                i13 |= i16;
                            }
                            if ((i12 & 256) != 0) {
                                i13 |= 100663296;
                            } else if ((i11 & 100663296) == 0) {
                                if (sFMiYaMK94T.aNB31q(onSetSpendLimitClick)) {
                                    i17 = 67108864;
                                } else {
                                    i17 = 33554432;
                                }
                                i13 |= i17;
                            }
                            i18 = i12 & ConstantsKt.MINIMUM_BLOCK_SIZE;
                            if (i18 != 0) {
                                i13 |= 805306368;
                                function1 = function0;
                            } else {
                                function1 = function0;
                                if ((i11 & 805306368) == 0) {
                                    if (sFMiYaMK94T.aNB31q(function1)) {
                                        i19 = 536870912;
                                    } else {
                                        i19 = 268435456;
                                    }
                                    i13 |= i19;
                                }
                            }
                            if ((i13 & 306783379) == 306783378 || !sFMiYaMK94T.aXYSYCVY()) {
                                if (i18 != 0) {
                                    sFMiYaMK94T.rJCQt16(1943521671);
                                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                                    if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                        objSgXstV4 = new Function0() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.views.VVpVRy
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return AXWzg4r.uTIfLNK0();
                                            }
                                        };
                                        sFMiYaMK94T.z3luKc(objSgXstV4);
                                    }
                                    function2 = (Function0) objSgXstV4;
                                    sFMiYaMK94T.uYRSwDm();
                                } else {
                                    function2 = function1;
                                }
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(-304661829, i13, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.views.UserTagSummaryScreenV2 (UserTagSummaryScreenV2.kt:98)");
                                }
                                String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.pb_spend_summary_title, sFMiYaMK94T, 0);
                                cPitRVDELbhX59K = androidx.compose.foundation.VaiTyLF.eLbhX59K(0, sFMiYaMK94T, 0, 1);
                                lNd998w = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(CuakH3s9.ivfTYNl());
                                sFMiYaMK94T.rJCQt16(1943530659);
                                objSgXstV = sFMiYaMK94T.sgXstV();
                                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                                function3 = function2;
                                if (objSgXstV == mY3jR.eszJ2B0a()) {
                                    objSgXstV = SvaBAkIt.ivfTYNl(new Function0() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.views.SFMiYa
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return Float.valueOf(AXWzg4r.mTWLV(lNd998w, cPitRVDELbhX59K));
                                        }
                                    });
                                    sFMiYaMK94T.z3luKc(objSgXstV);
                                }
                                QwG7ExJ qwG7ExJ = (QwG7ExJ) objSgXstV;
                                sFMiYaMK94T.uYRSwDm();
                                float fWsnPLH = lNd998w.wsnPLH(eszJ2B0a);
                                float fWsnPLH2 = lNd998w.wsnPLH(aXYSYCVY);
                                androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(Wg91SLQ.osx7Pl0E(mY3jR2, 0.0f, 1, null), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface4, sFMiYaMK94T, 0), null, 2, null);
                                sFMiYaMK94T.rJCQt16(1943546852);
                                objSgXstV2 = sFMiYaMK94T.sgXstV();
                                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                                    objSgXstV2 = new Function1() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.views.U080F
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return AXWzg4r.jAM6dcNA((androidx.compose.ui.semantics.XR9Xco) obj);
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV2);
                                }
                                sFMiYaMK94T.uYRSwDm();
                                androidx.compose.ui.JQAVH jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp, false, (Function1) objSgXstV2, 1, null);
                                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = n1vNRFSd.oZ7qYn();
                                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR3 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                                UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, mY3jR3.qLLw0g(), sFMiYaMK94T, 0);
                                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp2);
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
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR4.ivfTYNl());
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR4.dUI84());
                                function2AXYSYCVY = mY3jR4.aXYSYCVY();
                                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                                }
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR4.osx7Pl0E());
                                o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                                i20 = i13;
                                i21 = 1;
                                jqavhAXYSYCVY = mY3jR2;
                                VX4rr.oZ7qYn(strAXYSYCVY, onBackPressed, null, 0.0f, (rJCQt16(qwG7ExJ) * 0.75f) + 1.0f, fWsnPLH * rJCQt16(qwG7ExJ), rJCQt16(qwG7ExJ) * fWsnPLH2, sFMiYaMK94T, ((i13 >> 15) & 112) | 384, 8);
                                sFMiYa2 = sFMiYaMK94T;
                                FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(jqavhAXYSYCVY, fxz8mb.GU39Hcg.qLLw0g(eLbhX59K * rJCQt16(qwG7ExJ))), sFMiYa2, 0);
                                net.one97.paytm.passbook.common.compose.monthlist.JQAVH.aXYSYCVY(monthListState, Wg91SLQ.oZ7qYn(jqavhAXYSYCVY, 0.0f, i21, null), sFMiYa2, (i20 & 14) | 48, 0);
                                z11 = spendContentState instanceof net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.AAnYcst.RFQ3AA8;
                                if (!z11 || (spendContentState instanceof net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.AAnYcst.C1743AAnYcst)) {
                                    i22 = i21;
                                } else {
                                    i22 = 0;
                                }
                                androidx.compose.ui.JQAVH jqavhAXYSYCVY2 = androidx.compose.foundation.layout.NUIvmoc.aXYSYCVY(o5z56vt6, Wg91SLQ.oZ7qYn(jqavhAXYSYCVY, 0.0f, i21, null), 1.0f, false, 2, null);
                                if (i22 != 0) {
                                    jqavhOsx7Pl0E = jqavhAXYSYCVY;
                                } else {
                                    jqavhOsx7Pl0E = androidx.compose.foundation.VaiTyLF.osx7Pl0E(jqavhAXYSYCVY, cPitRVDELbhX59K, false, null, false, 14, null);
                                }
                                androidx.compose.ui.JQAVH jqavhIvfTYNl = jqavhAXYSYCVY2.ivfTYNl(jqavhOsx7Pl0E);
                                i23 = 6;
                                androidx.compose.ui.JQAVH jqavhUYRSwDm = Db8eU7XV.uYRSwDm(jqavhIvfTYNl, 0.0f, fxz8mb.GU39Hcg.qLLw0g(6), 0.0f, 0.0f, 13, null);
                                UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR3.qLLw0g(), sFMiYa2, 0);
                                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYa2.zDWsfFRp();
                                androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhUYRSwDm);
                                function0EszJ2B0a2 = mY3jR4.eszJ2B0a();
                                if (sFMiYa2.eTQUrp() == null) {
                                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                                }
                                sFMiYa2.rjljd6i();
                                if (sFMiYa2.eImdmIyv()) {
                                    sFMiYa2.rrOpSI(function0EszJ2B0a2);
                                } else {
                                    sFMiYa2.ivfTYNl();
                                }
                                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYa2);
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a2, mY3jR4.ivfTYNl());
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR4.dUI84());
                                function2AXYSYCVY2 = mY3jR4.aXYSYCVY();
                                if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                                }
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E3, mY3jR4.osx7Pl0E());
                                if (!z10 || net.one97.paytm.passbook.consolidatedtags.presentation.component.VVpVRy.qLLw0g(instrumentTabs)) {
                                    i24 = i21;
                                } else {
                                    i24 = 0;
                                }
                                androidx.compose.ui.JQAVH jqavhOZ7qYn = Wg91SLQ.oZ7qYn(jqavhAXYSYCVY, 0.0f, i21, null);
                                if (i22 != 0) {
                                    jqavh = jqavhAXYSYCVY;
                                    jqavhAXYSYCVY = androidx.compose.foundation.layout.NUIvmoc.aXYSYCVY(o5z56vt6, jqavh, 1.0f, false, 2, null);
                                } else {
                                    jqavh = jqavhAXYSYCVY;
                                }
                                f10 = 12;
                                f11 = 24;
                                androidx.compose.ui.JQAVH jqavhZDWsfFRp3 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Db8eU7XV.q1ORKN(jqavhOZ7qYn.ivfTYNl(jqavhAXYSYCVY), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 2, null), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f11))), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface1, sFMiYa2, 0), null, 2, null);
                                float f13 = 16;
                                float fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(f13);
                                float fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(f13);
                                if (i24 != 0) {
                                    f11 = 8;
                                }
                                androidx.compose.ui.JQAVH jqavhUTIfLNK0 = Db8eU7XV.uTIfLNK0(jqavhZDWsfFRp3, fQLLw0g, fxz8mb.GU39Hcg.qLLw0g(f11), fQLLw0g2, fxz8mb.GU39Hcg.qLLw0g(f13));
                                UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR3.qLLw0g(), sFMiYa2, 0);
                                iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYa2.zDWsfFRp();
                                androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhUTIfLNK0);
                                function0EszJ2B0a3 = mY3jR4.eszJ2B0a();
                                if (sFMiYa2.eTQUrp() == null) {
                                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                                }
                                sFMiYa2.rjljd6i();
                                if (sFMiYa2.eImdmIyv()) {
                                    sFMiYa2.rrOpSI(function0EszJ2B0a3);
                                } else {
                                    sFMiYa2.ivfTYNl();
                                }
                                sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYa2);
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdEszJ2B0a3, mY3jR4.ivfTYNl());
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR4.dUI84());
                                function2AXYSYCVY3 = mY3jR4.aXYSYCVY();
                                if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                                }
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E4, mY3jR4.osx7Pl0E());
                                if (z10) {
                                    sFMiYa2.rJCQt16(-1947718156);
                                    androidx.compose.ui.JQAVH jqavh3 = jqavh;
                                    jqavh2 = jqavh3;
                                    net.one97.paytm.passbook.consolidatedtags.presentation.component.VVpVRy.ivfTYNl(Db8eU7XV.uYRSwDm(jqavh3, 0.0f, 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 7, null), sFMiYa2, 6, 0);
                                    sFMiYa2.uYRSwDm();
                                } else {
                                    sFMiYa2.rJCQt16(-1947598248);
                                    androidx.compose.ui.JQAVH jqavh4 = jqavh;
                                    jqavh2 = jqavh4;
                                    int i25 = i20 >> 9;
                                    net.one97.paytm.passbook.consolidatedtags.presentation.component.VVpVRy.dUI84(instrumentTabs, i10, onInstrumentSelected, Db8eU7XV.uYRSwDm(jqavh4, 0.0f, 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 7, null), sFMiYa2, ((i20 >> 6) & 14) | 3072 | (i25 & 112) | (i25 & 896), 0);
                                    sFMiYa2.uYRSwDm();
                                }
                                if (spendContentState instanceof net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.AAnYcst.LNd998w) {
                                    sFMiYa2.rJCQt16(-62812489);
                                    net.one97.paytm.passbook.consolidatedtags.presentation.component.RkdvoZ.aXYSYCVY(null, sFMiYa2, 0, i21);
                                    sFMiYa2.uYRSwDm();
                                    f12 = f10;
                                    function4 = function3;
                                } else if (spendContentState instanceof net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.AAnYcst.MY3jR) {
                                    sFMiYa2.rJCQt16(-62809283);
                                    function4 = function3;
                                    oZ7qYn((net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.AAnYcst.MY3jR) spendContentState, onCategoryClick, onSetSpendLimitClick, function4, sFMiYa2, (i20 >> 18) & 8176);
                                    sFMiYa2.uYRSwDm();
                                    f12 = f10;
                                } else {
                                    function4 = function3;
                                    if (spendContentState instanceof net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.AAnYcst.C1743AAnYcst) {
                                        sFMiYa2.rJCQt16(-1946838438);
                                        androidx.compose.ui.JQAVH jqavhAXYSYCVY3 = androidx.compose.foundation.layout.NUIvmoc.aXYSYCVY(o5z56vt6, jqavh2, 1.0f, false, 2, null);
                                        String strAXYSYCVY2 = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.pb_spend_no_spends_msg, sFMiYa2, 0);
                                        sFMiYa2.rJCQt16(-62793916);
                                        objSgXstV3 = sFMiYa2.sgXstV();
                                        if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                                            objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.views.VI3TfJlk
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return AXWzg4r.uYRSwDm();
                                                }
                                            };
                                            sFMiYa2.z3luKc(objSgXstV3);
                                        }
                                        sFMiYa2.uYRSwDm();
                                        f12 = f10;
                                        zPJpxWz(strAXYSYCVY2, false, (Function0) objSgXstV3, jqavhAXYSYCVY3, null, sFMiYa2, 432, 16);
                                        sFMiYa2.uYRSwDm();
                                    } else {
                                        i23 = 6;
                                        f12 = f10;
                                        i21 = i21;
                                        if (!z11) {
                                            sFMiYa2.rJCQt16(-62813932);
                                            sFMiYa2.uYRSwDm();
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        sFMiYa2.rJCQt16(-1946525152);
                                        net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.AAnYcst.RFQ3AA8 rfq3aa8 = (net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.AAnYcst.RFQ3AA8) spendContentState;
                                        zPJpxWz(rfq3aa8.aXYSYCVY(), rfq3aa8.zDWsfFRp(), rfq3aa8.eLbhX59K(), androidx.compose.foundation.layout.NUIvmoc.aXYSYCVY(o5z56vt6, jqavh2, 1.0f, false, 2, null), rfq3aa8.eszJ2B0a(), sFMiYa2, 0, 0);
                                        sFMiYa2.uYRSwDm();
                                    }
                                    sFMiYa2.dUI84();
                                    sFMiYa2.rJCQt16(-482785254);
                                    if (i22 != 0) {
                                        FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(jqavh2, fxz8mb.GU39Hcg.qLLw0g(f12)), sFMiYa2, i23);
                                    }
                                    sFMiYa2.uYRSwDm();
                                    sFMiYa2.dUI84();
                                    Q5YIo.aXYSYCVY(null, sFMiYa2, 0, i21);
                                    sFMiYa2.dUI84();
                                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                                    }
                                    function5 = function4;
                                }
                                sFMiYa2.dUI84();
                                sFMiYa2.rJCQt16(-482785254);
                                if (i22 != 0) {
                                    FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(jqavh2, fxz8mb.GU39Hcg.qLLw0g(f12)), sFMiYa2, i23);
                                }
                                sFMiYa2.uYRSwDm();
                                sFMiYa2.dUI84();
                                Q5YIo.aXYSYCVY(null, sFMiYa2, 0, i21);
                                sFMiYa2.dUI84();
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                                function5 = function4;
                            } else {
                                sFMiYaMK94T.qLLw0g();
                                sFMiYa2 = sFMiYaMK94T;
                                function5 = function1;
                            }
                            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                            if (oTtpwHNyeBEo != null) {
                                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.views.Gyx10a
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return AXWzg4r.yxejkub(monthListState, spendContentState, instrumentTabs, z10, i10, onInstrumentSelected, onBackPressed, onCategoryClick, onSetSpendLimitClick, function5, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i13 |= 24576;
                        if ((i12 & 32) != 0) {
                            i13 |= 196608;
                        } else if ((i11 & 196608) == 0) {
                            if (sFMiYaMK94T.aNB31q(onInstrumentSelected)) {
                                i14 = 131072;
                            } else {
                                i14 = 65536;
                            }
                            i13 |= i14;
                        }
                        if ((i12 & 64) != 0) {
                            i13 |= 1572864;
                        } else if ((i11 & 1572864) == 0) {
                            if (sFMiYaMK94T.aNB31q(onBackPressed)) {
                                i15 = 1048576;
                            } else {
                                i15 = 524288;
                            }
                            i13 |= i15;
                        }
                        if ((i12 & 128) != 0) {
                            i13 |= 12582912;
                        } else if ((i11 & 12582912) == 0) {
                            if (sFMiYaMK94T.aNB31q(onCategoryClick)) {
                                i16 = 8388608;
                            } else {
                                i16 = 4194304;
                            }
                            i13 |= i16;
                        }
                        if ((i12 & 256) != 0) {
                            i13 |= 100663296;
                        } else if ((i11 & 100663296) == 0) {
                            if (sFMiYaMK94T.aNB31q(onSetSpendLimitClick)) {
                                i17 = 67108864;
                            } else {
                                i17 = 33554432;
                            }
                            i13 |= i17;
                        }
                        i18 = i12 & ConstantsKt.MINIMUM_BLOCK_SIZE;
                        if (i18 != 0) {
                            i13 |= 805306368;
                            function1 = function0;
                        } else {
                            function1 = function0;
                            if ((i11 & 805306368) == 0) {
                                if (sFMiYaMK94T.aNB31q(function1)) {
                                    i19 = 536870912;
                                } else {
                                    i19 = 268435456;
                                }
                                i13 |= i19;
                            }
                        }
                        if ((i13 & 306783379) == 306783378) {
                            if (i18 != 0) {
                                sFMiYaMK94T.rJCQt16(1943521671);
                                objSgXstV4 = sFMiYaMK94T.sgXstV();
                                if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV4 = new Function0() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.views.VVpVRy
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return AXWzg4r.uTIfLNK0();
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV4);
                                }
                                function2 = (Function0) objSgXstV4;
                                sFMiYaMK94T.uYRSwDm();
                            } else {
                                function2 = function1;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-304661829, i13, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.views.UserTagSummaryScreenV2 (UserTagSummaryScreenV2.kt:98)");
                            }
                            String strAXYSYCVY3 = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.pb_spend_summary_title, sFMiYaMK94T, 0);
                            cPitRVDELbhX59K = androidx.compose.foundation.VaiTyLF.eLbhX59K(0, sFMiYaMK94T, 0, 1);
                            lNd998w = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(CuakH3s9.ivfTYNl());
                            sFMiYaMK94T.rJCQt16(1943530659);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                            function3 = function2;
                            if (objSgXstV == mY3jR.eszJ2B0a()) {
                                objSgXstV = SvaBAkIt.ivfTYNl(new Function0() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.views.SFMiYa
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Float.valueOf(AXWzg4r.mTWLV(lNd998w, cPitRVDELbhX59K));
                                    }
                                });
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            QwG7ExJ qwG7ExJ2 = (QwG7ExJ) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                            float fWsnPLH3 = lNd998w.wsnPLH(eszJ2B0a);
                            float fWsnPLH4 = lNd998w.wsnPLH(aXYSYCVY);
                            androidx.compose.ui.JQAVH.MY3jR mY3jR5 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            androidx.compose.ui.JQAVH jqavhZDWsfFRp4 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(Wg91SLQ.osx7Pl0E(mY3jR5, 0.0f, 1, null), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface4, sFMiYaMK94T, 0), null, 2, null);
                            sFMiYaMK94T.rJCQt16(1943546852);
                            objSgXstV2 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                                objSgXstV2 = new Function1() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.views.U080F
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return AXWzg4r.jAM6dcNA((androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV2);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            androidx.compose.ui.JQAVH jqavhZDWsfFRp5 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp4, false, (Function1) objSgXstV2, 1, null);
                            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd2 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn2 = n1vNRFSd2.oZ7qYn();
                            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR6 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                            UvR31Td uvR31TdEszJ2B0a4 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn2, mY3jR6.qLLw0g(), sFMiYaMK94T, 0);
                            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp5);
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
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a4, mY3jR7.ivfTYNl());
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp4, mY3jR7.dUI84());
                            function2AXYSYCVY = mY3jR7.aXYSYCVY();
                            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                            } else {
                                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                            }
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR7.osx7Pl0E());
                            o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                            i20 = i13;
                            i21 = 1;
                            jqavhAXYSYCVY = mY3jR5;
                            VX4rr.oZ7qYn(strAXYSYCVY3, onBackPressed, null, 0.0f, (rJCQt16(qwG7ExJ2) * 0.75f) + 1.0f, fWsnPLH3 * rJCQt16(qwG7ExJ2), rJCQt16(qwG7ExJ2) * fWsnPLH4, sFMiYaMK94T, ((i13 >> 15) & 112) | 384, 8);
                            sFMiYa2 = sFMiYaMK94T;
                            FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(jqavhAXYSYCVY, fxz8mb.GU39Hcg.qLLw0g(eLbhX59K * rJCQt16(qwG7ExJ2))), sFMiYa2, 0);
                            net.one97.paytm.passbook.common.compose.monthlist.JQAVH.aXYSYCVY(monthListState, Wg91SLQ.oZ7qYn(jqavhAXYSYCVY, 0.0f, i21, null), sFMiYa2, (i20 & 14) | 48, 0);
                            z11 = spendContentState instanceof net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.AAnYcst.RFQ3AA8;
                            if (z11) {
                                i22 = i21;
                            } else {
                                i22 = i21;
                            }
                            androidx.compose.ui.JQAVH jqavhAXYSYCVY4 = androidx.compose.foundation.layout.NUIvmoc.aXYSYCVY(o5z56vt6, Wg91SLQ.oZ7qYn(jqavhAXYSYCVY, 0.0f, i21, null), 1.0f, false, 2, null);
                            if (i22 != 0) {
                                jqavhOsx7Pl0E = jqavhAXYSYCVY;
                            } else {
                                jqavhOsx7Pl0E = androidx.compose.foundation.VaiTyLF.osx7Pl0E(jqavhAXYSYCVY, cPitRVDELbhX59K, false, null, false, 14, null);
                            }
                            androidx.compose.ui.JQAVH jqavhIvfTYNl2 = jqavhAXYSYCVY4.ivfTYNl(jqavhOsx7Pl0E);
                            i23 = 6;
                            androidx.compose.ui.JQAVH jqavhUYRSwDm2 = Db8eU7XV.uYRSwDm(jqavhIvfTYNl2, 0.0f, fxz8mb.GU39Hcg.qLLw0g(6), 0.0f, 0.0f, 13, null);
                            UvR31Td uvR31TdEszJ2B0a5 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd2.oZ7qYn(), mY3jR6.qLLw0g(), sFMiYa2, 0);
                            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYa2.zDWsfFRp();
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhUYRSwDm2);
                            function0EszJ2B0a2 = mY3jR7.eszJ2B0a();
                            if (sFMiYa2.eTQUrp() == null) {
                                androidx.compose.runtime.Lx1jI.eLbhX59K();
                            }
                            sFMiYa2.rjljd6i();
                            if (sFMiYa2.eImdmIyv()) {
                                sFMiYa2.rrOpSI(function0EszJ2B0a2);
                            } else {
                                sFMiYa2.ivfTYNl();
                            }
                            sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYa2);
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a5, mY3jR7.ivfTYNl());
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp5, mY3jR7.dUI84());
                            function2AXYSYCVY2 = mY3jR7.aXYSYCVY();
                            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                            } else {
                                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                            }
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E6, mY3jR7.osx7Pl0E());
                            if (z10) {
                                i24 = i21;
                            } else {
                                i24 = i21;
                            }
                            androidx.compose.ui.JQAVH jqavhOZ7qYn2 = Wg91SLQ.oZ7qYn(jqavhAXYSYCVY, 0.0f, i21, null);
                            if (i22 != 0) {
                                jqavh = jqavhAXYSYCVY;
                                jqavhAXYSYCVY = androidx.compose.foundation.layout.NUIvmoc.aXYSYCVY(o5z56vt6, jqavh, 1.0f, false, 2, null);
                            } else {
                                jqavh = jqavhAXYSYCVY;
                            }
                            f10 = 12;
                            f11 = 24;
                            androidx.compose.ui.JQAVH jqavhZDWsfFRp6 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Db8eU7XV.q1ORKN(jqavhOZ7qYn2.ivfTYNl(jqavhAXYSYCVY), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 2, null), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f11))), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface1, sFMiYa2, 0), null, 2, null);
                            float f14 = 16;
                            float fQLLw0g3 = fxz8mb.GU39Hcg.qLLw0g(f14);
                            float fQLLw0g4 = fxz8mb.GU39Hcg.qLLw0g(f14);
                            if (i24 != 0) {
                                f11 = 8;
                            }
                            androidx.compose.ui.JQAVH jqavhUTIfLNK1 = Db8eU7XV.uTIfLNK0(jqavhZDWsfFRp6, fQLLw0g3, fxz8mb.GU39Hcg.qLLw0g(f11), fQLLw0g4, fxz8mb.GU39Hcg.qLLw0g(f14));
                            UvR31Td uvR31TdEszJ2B0a6 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd2.oZ7qYn(), mY3jR6.qLLw0g(), sFMiYa2, 0);
                            iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYa2.zDWsfFRp();
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhUTIfLNK1);
                            function0EszJ2B0a3 = mY3jR7.eszJ2B0a();
                            if (sFMiYa2.eTQUrp() == null) {
                                androidx.compose.runtime.Lx1jI.eLbhX59K();
                            }
                            sFMiYa2.rjljd6i();
                            if (sFMiYa2.eImdmIyv()) {
                                sFMiYa2.rrOpSI(function0EszJ2B0a3);
                            } else {
                                sFMiYa2.ivfTYNl();
                            }
                            sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYa2);
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdEszJ2B0a6, mY3jR7.ivfTYNl());
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp6, mY3jR7.dUI84());
                            function2AXYSYCVY3 = mY3jR7.aXYSYCVY();
                            if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                            } else {
                                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                            }
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E7, mY3jR7.osx7Pl0E());
                            if (z10) {
                                sFMiYa2.rJCQt16(-1947718156);
                                androidx.compose.ui.JQAVH jqavh5 = jqavh;
                                jqavh2 = jqavh5;
                                net.one97.paytm.passbook.consolidatedtags.presentation.component.VVpVRy.ivfTYNl(Db8eU7XV.uYRSwDm(jqavh5, 0.0f, 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 7, null), sFMiYa2, 6, 0);
                                sFMiYa2.uYRSwDm();
                            } else {
                                sFMiYa2.rJCQt16(-1947598248);
                                androidx.compose.ui.JQAVH jqavh6 = jqavh;
                                jqavh2 = jqavh6;
                                int i26 = i20 >> 9;
                                net.one97.paytm.passbook.consolidatedtags.presentation.component.VVpVRy.dUI84(instrumentTabs, i10, onInstrumentSelected, Db8eU7XV.uYRSwDm(jqavh6, 0.0f, 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 7, null), sFMiYa2, ((i20 >> 6) & 14) | 3072 | (i26 & 112) | (i26 & 896), 0);
                                sFMiYa2.uYRSwDm();
                            }
                            if (spendContentState instanceof net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.AAnYcst.LNd998w) {
                                sFMiYa2.rJCQt16(-62812489);
                                net.one97.paytm.passbook.consolidatedtags.presentation.component.RkdvoZ.aXYSYCVY(null, sFMiYa2, 0, i21);
                                sFMiYa2.uYRSwDm();
                                f12 = f10;
                                function4 = function3;
                            } else if (spendContentState instanceof net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.AAnYcst.MY3jR) {
                                sFMiYa2.rJCQt16(-62809283);
                                function4 = function3;
                                oZ7qYn((net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.AAnYcst.MY3jR) spendContentState, onCategoryClick, onSetSpendLimitClick, function4, sFMiYa2, (i20 >> 18) & 8176);
                                sFMiYa2.uYRSwDm();
                                f12 = f10;
                            } else {
                                function4 = function3;
                                if (spendContentState instanceof net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.AAnYcst.C1743AAnYcst) {
                                    sFMiYa2.rJCQt16(-1946838438);
                                    androidx.compose.ui.JQAVH jqavhAXYSYCVY5 = androidx.compose.foundation.layout.NUIvmoc.aXYSYCVY(o5z56vt6, jqavh2, 1.0f, false, 2, null);
                                    String strAXYSYCVY4 = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.pb_spend_no_spends_msg, sFMiYa2, 0);
                                    sFMiYa2.rJCQt16(-62793916);
                                    objSgXstV3 = sFMiYa2.sgXstV();
                                    if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.views.VI3TfJlk
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return AXWzg4r.uYRSwDm();
                                            }
                                        };
                                        sFMiYa2.z3luKc(objSgXstV3);
                                    }
                                    sFMiYa2.uYRSwDm();
                                    f12 = f10;
                                    zPJpxWz(strAXYSYCVY4, false, (Function0) objSgXstV3, jqavhAXYSYCVY5, null, sFMiYa2, 432, 16);
                                    sFMiYa2.uYRSwDm();
                                } else {
                                    i23 = 6;
                                    f12 = f10;
                                    i21 = i21;
                                    if (!z11) {
                                        sFMiYa2.rJCQt16(-62813932);
                                        sFMiYa2.uYRSwDm();
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    sFMiYa2.rJCQt16(-1946525152);
                                    net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.AAnYcst.RFQ3AA8 rfq3aa9 = (net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.AAnYcst.RFQ3AA8) spendContentState;
                                    zPJpxWz(rfq3aa9.aXYSYCVY(), rfq3aa9.zDWsfFRp(), rfq3aa9.eLbhX59K(), androidx.compose.foundation.layout.NUIvmoc.aXYSYCVY(o5z56vt6, jqavh2, 1.0f, false, 2, null), rfq3aa9.eszJ2B0a(), sFMiYa2, 0, 0);
                                    sFMiYa2.uYRSwDm();
                                }
                                sFMiYa2.dUI84();
                                sFMiYa2.rJCQt16(-482785254);
                                if (i22 != 0) {
                                    FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(jqavh2, fxz8mb.GU39Hcg.qLLw0g(f12)), sFMiYa2, i23);
                                }
                                sFMiYa2.uYRSwDm();
                                sFMiYa2.dUI84();
                                Q5YIo.aXYSYCVY(null, sFMiYa2, 0, i21);
                                sFMiYa2.dUI84();
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                                function5 = function4;
                            }
                            sFMiYa2.dUI84();
                            sFMiYa2.rJCQt16(-482785254);
                            if (i22 != 0) {
                                FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(jqavh2, fxz8mb.GU39Hcg.qLLw0g(f12)), sFMiYa2, i23);
                            }
                            sFMiYa2.uYRSwDm();
                            sFMiYa2.dUI84();
                            Q5YIo.aXYSYCVY(null, sFMiYa2, 0, i21);
                            sFMiYa2.dUI84();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            function5 = function4;
                        } else {
                            if (i18 != 0) {
                                sFMiYaMK94T.rJCQt16(1943521671);
                                objSgXstV4 = sFMiYaMK94T.sgXstV();
                                if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                    objSgXstV4 = new Function0() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.views.VVpVRy
                                        @Override // kotlin.jvm.functions.Function0
                                        public final Object invoke() {
                                            return AXWzg4r.uTIfLNK0();
                                        }
                                    };
                                    sFMiYaMK94T.z3luKc(objSgXstV4);
                                }
                                function2 = (Function0) objSgXstV4;
                                sFMiYaMK94T.uYRSwDm();
                            } else {
                                function2 = function1;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-304661829, i13, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.views.UserTagSummaryScreenV2 (UserTagSummaryScreenV2.kt:98)");
                            }
                            String strAXYSYCVY5 = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.pb_spend_summary_title, sFMiYaMK94T, 0);
                            cPitRVDELbhX59K = androidx.compose.foundation.VaiTyLF.eLbhX59K(0, sFMiYaMK94T, 0, 1);
                            lNd998w = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(CuakH3s9.ivfTYNl());
                            sFMiYaMK94T.rJCQt16(1943530659);
                            objSgXstV = sFMiYaMK94T.sgXstV();
                            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                            function3 = function2;
                            if (objSgXstV == mY3jR.eszJ2B0a()) {
                                objSgXstV = SvaBAkIt.ivfTYNl(new Function0() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.views.SFMiYa
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return Float.valueOf(AXWzg4r.mTWLV(lNd998w, cPitRVDELbhX59K));
                                    }
                                });
                                sFMiYaMK94T.z3luKc(objSgXstV);
                            }
                            QwG7ExJ qwG7ExJ3 = (QwG7ExJ) objSgXstV;
                            sFMiYaMK94T.uYRSwDm();
                            float fWsnPLH5 = lNd998w.wsnPLH(eszJ2B0a);
                            float fWsnPLH6 = lNd998w.wsnPLH(aXYSYCVY);
                            androidx.compose.ui.JQAVH.MY3jR mY3jR8 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            androidx.compose.ui.JQAVH jqavhZDWsfFRp7 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(Wg91SLQ.osx7Pl0E(mY3jR8, 0.0f, 1, null), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface4, sFMiYaMK94T, 0), null, 2, null);
                            sFMiYaMK94T.rJCQt16(1943546852);
                            objSgXstV2 = sFMiYaMK94T.sgXstV();
                            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                                objSgXstV2 = new Function1() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.views.U080F
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return AXWzg4r.jAM6dcNA((androidx.compose.ui.semantics.XR9Xco) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV2);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            androidx.compose.ui.JQAVH jqavhZDWsfFRp8 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp7, false, (Function1) objSgXstV2, 1, null);
                            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd3 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn3 = n1vNRFSd3.oZ7qYn();
                            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR9 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                            UvR31Td uvR31TdEszJ2B0a7 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn3, mY3jR9.qLLw0g(), sFMiYaMK94T, 0);
                            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E8 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp8);
                            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR10 = androidx.compose.ui.node.W7Cnq5.dUI84;
                            function0EszJ2B0a = mY3jR10.eszJ2B0a();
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
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a7, mY3jR10.ivfTYNl());
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp7, mY3jR10.dUI84());
                            function2AXYSYCVY = mY3jR10.aXYSYCVY();
                            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                            } else {
                                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                            }
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E8, mY3jR10.osx7Pl0E());
                            o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                            i20 = i13;
                            i21 = 1;
                            jqavhAXYSYCVY = mY3jR8;
                            VX4rr.oZ7qYn(strAXYSYCVY5, onBackPressed, null, 0.0f, (rJCQt16(qwG7ExJ3) * 0.75f) + 1.0f, fWsnPLH5 * rJCQt16(qwG7ExJ3), rJCQt16(qwG7ExJ3) * fWsnPLH6, sFMiYaMK94T, ((i13 >> 15) & 112) | 384, 8);
                            sFMiYa2 = sFMiYaMK94T;
                            FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(jqavhAXYSYCVY, fxz8mb.GU39Hcg.qLLw0g(eLbhX59K * rJCQt16(qwG7ExJ3))), sFMiYa2, 0);
                            net.one97.paytm.passbook.common.compose.monthlist.JQAVH.aXYSYCVY(monthListState, Wg91SLQ.oZ7qYn(jqavhAXYSYCVY, 0.0f, i21, null), sFMiYa2, (i20 & 14) | 48, 0);
                            z11 = spendContentState instanceof net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.AAnYcst.RFQ3AA8;
                            if (z11) {
                                i22 = i21;
                            } else {
                                i22 = i21;
                            }
                            androidx.compose.ui.JQAVH jqavhAXYSYCVY6 = androidx.compose.foundation.layout.NUIvmoc.aXYSYCVY(o5z56vt6, Wg91SLQ.oZ7qYn(jqavhAXYSYCVY, 0.0f, i21, null), 1.0f, false, 2, null);
                            if (i22 != 0) {
                                jqavhOsx7Pl0E = jqavhAXYSYCVY;
                            } else {
                                jqavhOsx7Pl0E = androidx.compose.foundation.VaiTyLF.osx7Pl0E(jqavhAXYSYCVY, cPitRVDELbhX59K, false, null, false, 14, null);
                            }
                            androidx.compose.ui.JQAVH jqavhIvfTYNl3 = jqavhAXYSYCVY6.ivfTYNl(jqavhOsx7Pl0E);
                            i23 = 6;
                            androidx.compose.ui.JQAVH jqavhUYRSwDm3 = Db8eU7XV.uYRSwDm(jqavhIvfTYNl3, 0.0f, fxz8mb.GU39Hcg.qLLw0g(6), 0.0f, 0.0f, 13, null);
                            UvR31Td uvR31TdEszJ2B0a8 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd3.oZ7qYn(), mY3jR9.qLLw0g(), sFMiYa2, 0);
                            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp8 = sFMiYa2.zDWsfFRp();
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E9 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhUYRSwDm3);
                            function0EszJ2B0a2 = mY3jR10.eszJ2B0a();
                            if (sFMiYa2.eTQUrp() == null) {
                                androidx.compose.runtime.Lx1jI.eLbhX59K();
                            }
                            sFMiYa2.rjljd6i();
                            if (sFMiYa2.eImdmIyv()) {
                                sFMiYa2.rrOpSI(function0EszJ2B0a2);
                            } else {
                                sFMiYa2.ivfTYNl();
                            }
                            sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYa2);
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a8, mY3jR10.ivfTYNl());
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp8, mY3jR10.dUI84());
                            function2AXYSYCVY2 = mY3jR10.aXYSYCVY();
                            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                            } else {
                                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                            }
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E9, mY3jR10.osx7Pl0E());
                            if (z10) {
                                i24 = i21;
                            } else {
                                i24 = i21;
                            }
                            androidx.compose.ui.JQAVH jqavhOZ7qYn3 = Wg91SLQ.oZ7qYn(jqavhAXYSYCVY, 0.0f, i21, null);
                            if (i22 != 0) {
                                jqavh = jqavhAXYSYCVY;
                                jqavhAXYSYCVY = androidx.compose.foundation.layout.NUIvmoc.aXYSYCVY(o5z56vt6, jqavh, 1.0f, false, 2, null);
                            } else {
                                jqavh = jqavhAXYSYCVY;
                            }
                            f10 = 12;
                            f11 = 24;
                            androidx.compose.ui.JQAVH jqavhZDWsfFRp9 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(Db8eU7XV.q1ORKN(jqavhOZ7qYn3.ivfTYNl(jqavhAXYSYCVY), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 2, null), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f11))), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(net.one97.paytm.passbook.Bv3FS.surface1, sFMiYa2, 0), null, 2, null);
                            float f15 = 16;
                            float fQLLw0g5 = fxz8mb.GU39Hcg.qLLw0g(f15);
                            float fQLLw0g6 = fxz8mb.GU39Hcg.qLLw0g(f15);
                            if (i24 != 0) {
                                f11 = 8;
                            }
                            androidx.compose.ui.JQAVH jqavhUTIfLNK2 = Db8eU7XV.uTIfLNK0(jqavhZDWsfFRp9, fQLLw0g5, fxz8mb.GU39Hcg.qLLw0g(f11), fQLLw0g6, fxz8mb.GU39Hcg.qLLw0g(f15));
                            UvR31Td uvR31TdEszJ2B0a9 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd3.oZ7qYn(), mY3jR9.qLLw0g(), sFMiYa2, 0);
                            iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp9 = sFMiYa2.zDWsfFRp();
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E10 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhUTIfLNK2);
                            function0EszJ2B0a3 = mY3jR10.eszJ2B0a();
                            if (sFMiYa2.eTQUrp() == null) {
                                androidx.compose.runtime.Lx1jI.eLbhX59K();
                            }
                            sFMiYa2.rjljd6i();
                            if (sFMiYa2.eImdmIyv()) {
                                sFMiYa2.rrOpSI(function0EszJ2B0a3);
                            } else {
                                sFMiYa2.ivfTYNl();
                            }
                            sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYa2);
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdEszJ2B0a9, mY3jR10.ivfTYNl());
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp9, mY3jR10.dUI84());
                            function2AXYSYCVY3 = mY3jR10.aXYSYCVY();
                            if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                            } else {
                                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                            }
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E10, mY3jR10.osx7Pl0E());
                            if (z10) {
                                sFMiYa2.rJCQt16(-1947718156);
                                androidx.compose.ui.JQAVH jqavh7 = jqavh;
                                jqavh2 = jqavh7;
                                net.one97.paytm.passbook.consolidatedtags.presentation.component.VVpVRy.ivfTYNl(Db8eU7XV.uYRSwDm(jqavh7, 0.0f, 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 7, null), sFMiYa2, 6, 0);
                                sFMiYa2.uYRSwDm();
                            } else {
                                sFMiYa2.rJCQt16(-1947598248);
                                androidx.compose.ui.JQAVH jqavh8 = jqavh;
                                jqavh2 = jqavh8;
                                int i27 = i20 >> 9;
                                net.one97.paytm.passbook.consolidatedtags.presentation.component.VVpVRy.dUI84(instrumentTabs, i10, onInstrumentSelected, Db8eU7XV.uYRSwDm(jqavh8, 0.0f, 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 7, null), sFMiYa2, ((i20 >> 6) & 14) | 3072 | (i27 & 112) | (i27 & 896), 0);
                                sFMiYa2.uYRSwDm();
                            }
                            if (spendContentState instanceof net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.AAnYcst.LNd998w) {
                                sFMiYa2.rJCQt16(-62812489);
                                net.one97.paytm.passbook.consolidatedtags.presentation.component.RkdvoZ.aXYSYCVY(null, sFMiYa2, 0, i21);
                                sFMiYa2.uYRSwDm();
                                f12 = f10;
                                function4 = function3;
                            } else if (spendContentState instanceof net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.AAnYcst.MY3jR) {
                                sFMiYa2.rJCQt16(-62809283);
                                function4 = function3;
                                oZ7qYn((net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.AAnYcst.MY3jR) spendContentState, onCategoryClick, onSetSpendLimitClick, function4, sFMiYa2, (i20 >> 18) & 8176);
                                sFMiYa2.uYRSwDm();
                                f12 = f10;
                            } else {
                                function4 = function3;
                                if (spendContentState instanceof net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.AAnYcst.C1743AAnYcst) {
                                    sFMiYa2.rJCQt16(-1946838438);
                                    androidx.compose.ui.JQAVH jqavhAXYSYCVY7 = androidx.compose.foundation.layout.NUIvmoc.aXYSYCVY(o5z56vt6, jqavh2, 1.0f, false, 2, null);
                                    String strAXYSYCVY6 = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.pb_spend_no_spends_msg, sFMiYa2, 0);
                                    sFMiYa2.rJCQt16(-62793916);
                                    objSgXstV3 = sFMiYa2.sgXstV();
                                    if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                                        objSgXstV3 = new Function0() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.views.VI3TfJlk
                                            @Override // kotlin.jvm.functions.Function0
                                            public final Object invoke() {
                                                return AXWzg4r.uYRSwDm();
                                            }
                                        };
                                        sFMiYa2.z3luKc(objSgXstV3);
                                    }
                                    sFMiYa2.uYRSwDm();
                                    f12 = f10;
                                    zPJpxWz(strAXYSYCVY6, false, (Function0) objSgXstV3, jqavhAXYSYCVY7, null, sFMiYa2, 432, 16);
                                    sFMiYa2.uYRSwDm();
                                } else {
                                    i23 = 6;
                                    f12 = f10;
                                    i21 = i21;
                                    if (!z11) {
                                        sFMiYa2.rJCQt16(-62813932);
                                        sFMiYa2.uYRSwDm();
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    sFMiYa2.rJCQt16(-1946525152);
                                    net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.AAnYcst.RFQ3AA8 rfq3aa10 = (net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.AAnYcst.RFQ3AA8) spendContentState;
                                    zPJpxWz(rfq3aa10.aXYSYCVY(), rfq3aa10.zDWsfFRp(), rfq3aa10.eLbhX59K(), androidx.compose.foundation.layout.NUIvmoc.aXYSYCVY(o5z56vt6, jqavh2, 1.0f, false, 2, null), rfq3aa10.eszJ2B0a(), sFMiYa2, 0, 0);
                                    sFMiYa2.uYRSwDm();
                                }
                                sFMiYa2.dUI84();
                                sFMiYa2.rJCQt16(-482785254);
                                if (i22 != 0) {
                                    FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(jqavh2, fxz8mb.GU39Hcg.qLLw0g(f12)), sFMiYa2, i23);
                                }
                                sFMiYa2.uYRSwDm();
                                sFMiYa2.dUI84();
                                Q5YIo.aXYSYCVY(null, sFMiYa2, 0, i21);
                                sFMiYa2.dUI84();
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                                function5 = function4;
                            }
                            sFMiYa2.dUI84();
                            sFMiYa2.rJCQt16(-482785254);
                            if (i22 != 0) {
                                FjjWA4N.eszJ2B0a(Wg91SLQ.rjljd6i(jqavh2, fxz8mb.GU39Hcg.qLLw0g(f12)), sFMiYa2, i23);
                            }
                            sFMiYa2.uYRSwDm();
                            sFMiYa2.dUI84();
                            Q5YIo.aXYSYCVY(null, sFMiYa2, 0, i21);
                            sFMiYa2.dUI84();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            function5 = function4;
                        }
                        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.views.Gyx10a
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return AXWzg4r.yxejkub(monthListState, spendContentState, instrumentTabs, z10, i10, onInstrumentSelected, onBackPressed, onCategoryClick, onSetSpendLimitClick, function5, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }

                    public static final Unit qLLw0g(String str, boolean z10, Function0 function0, androidx.compose.ui.JQAVH jqavh, Gh.MY3jR mY3jR, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
                        zPJpxWz(str, z10, function0, jqavh, mY3jR, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
                        return Unit.INSTANCE;
                    }

                    public static final float rJCQt16(QwG7ExJ qwG7ExJ) {
                        return ((Number) qwG7ExJ.getValue()).floatValue();
                    }

                    public static final Unit rjljd6i(net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.AAnYcst.MY3jR mY3jR, Function2 function2, Function0 function0, Function0 function1, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
                        oZ7qYn(mY3jR, function2, function0, function1, sFMiYa, FOuNY.eszJ2B0a(i10 | 1));
                        return Unit.INSTANCE;
                    }

                    public static final Unit uTIfLNK0() {
                        return Unit.INSTANCE;
                    }

                    public static final Unit uYRSwDm() {
                        return Unit.INSTANCE;
                    }

                    public static final Unit yxejkub(p020ah.MY3jR mY3jR, net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.AAnYcst aAnYcst, List list, boolean z10, int i10, Function1 function1, Function0 function0, Function2 function2, Function0 function3, Function0 function4, int i11, int i12, androidx.compose.runtime.SFMiYa sFMiYa, int i13) {
                        q1ORKN(mY3jR, aAnYcst, list, z10, i10, function1, function0, function2, function3, function4, sFMiYa, FOuNY.eszJ2B0a(i11 | 1), i12);
                        return Unit.INSTANCE;
                    }

                    /* JADX WARN: Code duplicated, block: B:46:0x007f  */
                    /* JADX WARN: Code duplicated, block: B:48:0x0084  */
                    /* JADX WARN: Code duplicated, block: B:50:0x0088  */
                    /* JADX WARN: Code duplicated, block: B:52:0x0090  */
                    /* JADX WARN: Code duplicated, block: B:53:0x0093  */
                    /* JADX WARN: Code duplicated, block: B:57:0x009c  */
                    /* JADX WARN: Code duplicated, block: B:61:0x00aa A[DONT_INVERT] */
                    /* JADX WARN: Code duplicated, block: B:62:0x00ac  */
                    /* JADX WARN: Code duplicated, block: B:63:0x00af  */
                    /* JADX WARN: Code duplicated, block: B:66:0x00b3  */
                    /* JADX WARN: Code duplicated, block: B:67:0x00b5  */
                    /* JADX WARN: Code duplicated, block: B:70:0x00bc  */
                    /* JADX WARN: Code duplicated, block: B:73:0x00ea  */
                    /* JADX WARN: Code duplicated, block: B:76:0x00f6  */
                    /* JADX WARN: Code duplicated, block: B:77:0x00fa  */
                    /* JADX WARN: Code duplicated, block: B:80:0x0119  */
                    /* JADX WARN: Code duplicated, block: B:82:0x0127  */
                    /* JADX WARN: Code duplicated, block: B:85:0x0144  */
                    /* JADX WARN: Code duplicated, block: B:86:0x0147  */
                    /* JADX WARN: Code duplicated, block: B:89:0x014f  */
                    /* JADX WARN: Code duplicated, block: B:90:0x0152  */
                    /* JADX WARN: Code duplicated, block: B:93:0x0177  */
                    /* JADX WARN: Code duplicated, block: B:97:0x0182  */
                    /* JADX WARN: Code duplicated, block: B:99:? A[RETURN, SYNTHETIC] */
                    public static final void zPJpxWz(final String str, final boolean z10, final Function0 function0, androidx.compose.ui.JQAVH jqavh, Gh.MY3jR mY3jR, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
                        String str2;
                        int i12;
                        boolean z11;
                        Function0 function1;
                        androidx.compose.ui.JQAVH jqavh2;
                        int i13;
                        Gh.MY3jR mY3jR2;
                        int i14;
                        androidx.compose.ui.JQAVH jqavh3;
                        Gh.MY3jR mY3jR3;
                        int iEszJ2B0a;
                        Function0 function0EszJ2B0a;
                        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
                        Function2 function2AXYSYCVY;
                        boolean z12;
                        int i15;
                        int i16;
                        final androidx.compose.ui.JQAVH jqavh4;
                        final Gh.MY3jR mY3jR4;
                        OTtpwH oTtpwHNyeBEo;
                        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(2120454649);
                        if ((i11 & 1) != 0) {
                            i12 = i10 | 6;
                            str2 = str;
                        } else {
                            str2 = str;
                            if ((i10 & 6) == 0) {
                                i12 = (sFMiYaMK94T.mTWLV(str2) ? 4 : 2) | i10;
                            } else {
                                i12 = i10;
                            }
                        }
                        if ((i11 & 2) != 0) {
                            i12 |= 48;
                            z11 = z10;
                        } else {
                            z11 = z10;
                            if ((i10 & 48) == 0) {
                                i12 |= sFMiYaMK94T.rtsRj(z11) ? 32 : 16;
                            }
                        }
                        if ((i11 & 4) != 0) {
                            i12 |= 384;
                            function1 = function0;
                        } else {
                            function1 = function0;
                            if ((i10 & 384) == 0) {
                                i12 |= sFMiYaMK94T.aNB31q(function1) ? 256 : 128;
                            }
                        }
                        int i17 = i11 & 8;
                        if (i17 == 0) {
                            if ((i10 & 3072) == 0) {
                                jqavh2 = jqavh;
                                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
                            }
                            i13 = i11 & 16;
                            if (i13 != 0) {
                                if ((i10 & 24576) == 0) {
                                    mY3jR2 = mY3jR;
                                    if (sFMiYaMK94T.mTWLV(mY3jR2)) {
                                        i14 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                                    } else {
                                        i14 = 8192;
                                    }
                                    i12 |= i14;
                                }
                                if ((i12 & 9363) == 9362 || !sFMiYaMK94T.aXYSYCVY()) {
                                    if (i17 != 0) {
                                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                    } else {
                                        jqavh3 = jqavh2;
                                    }
                                    if (i13 != 0) {
                                        mY3jR3 = null;
                                    } else {
                                        mY3jR3 = mY3jR2;
                                    }
                                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                        androidx.compose.runtime.Gyx10a.rrOpSI(2120454649, i12, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.views.SpendMessageState (UserTagSummaryScreenV2.kt:222)");
                                    }
                                    androidx.compose.ui.JQAVH jqavhOZ7qYn = Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
                                    UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false);
                                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn);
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
                                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR5.ivfTYNl());
                                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR5.dUI84());
                                    function2AXYSYCVY = mY3jR5.aXYSYCVY();
                                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                                    }
                                    WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR5.osx7Pl0E());
                                    androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                                    z12 = mY3jR3 instanceof Gh.MY3jR.RFQ3AA8;
                                    if (z12) {
                                        i15 = net.one97.paytm.passbook.SFMiYa.no_network;
                                    } else {
                                        i15 = net.one97.paytm.passbook.SFMiYa.placeholder_receive_money;
                                    }
                                    Integer numValueOf = Integer.valueOf(i15);
                                    if (z12) {
                                        i16 = net.one97.paytm.passbook.Gyx10a.passbook_no_connection;
                                    } else {
                                        i16 = net.one97.paytm.passbook.Gyx10a.pb_error_title;
                                    }
                                    net.one97.paytm.passbook.receivemoney.ui.AXWzg4r.osx7Pl0E(new p744yh.MY3jR(str2, z11, mY3jR3, numValueOf, Integer.valueOf(i16), false, 0, 0, 64, null), null, function1, sFMiYaMK94T, i12 & 896, 2);
                                    sFMiYaMK94T.dUI84();
                                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                                    }
                                    jqavh4 = jqavh3;
                                    mY3jR4 = mY3jR3;
                                } else {
                                    sFMiYaMK94T.qLLw0g();
                                    jqavh4 = jqavh2;
                                    mY3jR4 = mY3jR2;
                                }
                                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                                if (oTtpwHNyeBEo != null) {
                                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.views.NUIvmoc
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return AXWzg4r.qLLw0g(str, z10, function0, jqavh4, mY3jR4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                }
                            }
                            i12 |= 24576;
                            mY3jR2 = mY3jR;
                            if ((i12 & 9363) == 9362) {
                                if (i17 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                } else {
                                    jqavh3 = jqavh2;
                                }
                                if (i13 != 0) {
                                    mY3jR3 = null;
                                } else {
                                    mY3jR3 = mY3jR2;
                                }
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(2120454649, i12, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.views.SpendMessageState (UserTagSummaryScreenV2.kt:222)");
                                }
                                androidx.compose.ui.JQAVH jqavhOZ7qYn2 = Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
                                UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false);
                                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn2);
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
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn2, mY3jR6.ivfTYNl());
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp2, mY3jR6.dUI84());
                                function2AXYSYCVY = mY3jR6.aXYSYCVY();
                                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                                } else {
                                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                                }
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR6.osx7Pl0E());
                                androidx.compose.foundation.layout.Bv3FS bv3FS2 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                                z12 = mY3jR3 instanceof Gh.MY3jR.RFQ3AA8;
                                if (z12) {
                                    i15 = net.one97.paytm.passbook.SFMiYa.no_network;
                                } else {
                                    i15 = net.one97.paytm.passbook.SFMiYa.placeholder_receive_money;
                                }
                                Integer numValueOf2 = Integer.valueOf(i15);
                                if (z12) {
                                    i16 = net.one97.paytm.passbook.Gyx10a.passbook_no_connection;
                                } else {
                                    i16 = net.one97.paytm.passbook.Gyx10a.pb_error_title;
                                }
                                net.one97.paytm.passbook.receivemoney.ui.AXWzg4r.osx7Pl0E(new p744yh.MY3jR(str2, z11, mY3jR3, numValueOf2, Integer.valueOf(i16), false, 0, 0, 64, null), null, function1, sFMiYaMK94T, i12 & 896, 2);
                                sFMiYaMK94T.dUI84();
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                                jqavh4 = jqavh3;
                                mY3jR4 = mY3jR3;
                            } else {
                                if (i17 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                } else {
                                    jqavh3 = jqavh2;
                                }
                                if (i13 != 0) {
                                    mY3jR3 = null;
                                } else {
                                    mY3jR3 = mY3jR2;
                                }
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(2120454649, i12, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.views.SpendMessageState (UserTagSummaryScreenV2.kt:222)");
                                }
                                androidx.compose.ui.JQAVH jqavhOZ7qYn3 = Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
                                UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false);
                                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                                androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn3);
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
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn3, mY3jR7.ivfTYNl());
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
                                androidx.compose.foundation.layout.Bv3FS bv3FS3 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                                z12 = mY3jR3 instanceof Gh.MY3jR.RFQ3AA8;
                                if (z12) {
                                    i15 = net.one97.paytm.passbook.SFMiYa.no_network;
                                } else {
                                    i15 = net.one97.paytm.passbook.SFMiYa.placeholder_receive_money;
                                }
                                Integer numValueOf3 = Integer.valueOf(i15);
                                if (z12) {
                                    i16 = net.one97.paytm.passbook.Gyx10a.passbook_no_connection;
                                } else {
                                    i16 = net.one97.paytm.passbook.Gyx10a.pb_error_title;
                                }
                                net.one97.paytm.passbook.receivemoney.ui.AXWzg4r.osx7Pl0E(new p744yh.MY3jR(str2, z11, mY3jR3, numValueOf3, Integer.valueOf(i16), false, 0, 0, 64, null), null, function1, sFMiYaMK94T, i12 & 896, 2);
                                sFMiYaMK94T.dUI84();
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                                jqavh4 = jqavh3;
                                mY3jR4 = mY3jR3;
                            }
                            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                            if (oTtpwHNyeBEo != null) {
                                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.views.NUIvmoc
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return AXWzg4r.qLLw0g(str, z10, function0, jqavh4, mY3jR4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i12 |= 3072;
                        jqavh2 = jqavh;
                        i13 = i11 & 16;
                        if (i13 != 0) {
                            if ((i10 & 24576) == 0) {
                                mY3jR2 = mY3jR;
                                if (sFMiYaMK94T.mTWLV(mY3jR2)) {
                                    i14 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                                } else {
                                    i14 = 8192;
                                }
                                i12 |= i14;
                            }
                            if ((i12 & 9363) == 9362) {
                                if (i17 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                } else {
                                    jqavh3 = jqavh2;
                                }
                                if (i13 != 0) {
                                    mY3jR3 = null;
                                } else {
                                    mY3jR3 = mY3jR2;
                                }
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(2120454649, i12, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.views.SpendMessageState (UserTagSummaryScreenV2.kt:222)");
                                }
                                androidx.compose.ui.JQAVH jqavhOZ7qYn4 = Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
                                UvR31Td uvR31TdOZ7qYn4 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false);
                                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                                androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn4);
                                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR8 = androidx.compose.ui.node.W7Cnq5.dUI84;
                                function0EszJ2B0a = mY3jR8.eszJ2B0a();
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
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn4, mY3jR8.ivfTYNl());
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp4, mY3jR8.dUI84());
                                function2AXYSYCVY = mY3jR8.aXYSYCVY();
                                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                                } else {
                                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                                }
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E4, mY3jR8.osx7Pl0E());
                                androidx.compose.foundation.layout.Bv3FS bv3FS4 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                                z12 = mY3jR3 instanceof Gh.MY3jR.RFQ3AA8;
                                if (z12) {
                                    i15 = net.one97.paytm.passbook.SFMiYa.no_network;
                                } else {
                                    i15 = net.one97.paytm.passbook.SFMiYa.placeholder_receive_money;
                                }
                                Integer numValueOf4 = Integer.valueOf(i15);
                                if (z12) {
                                    i16 = net.one97.paytm.passbook.Gyx10a.passbook_no_connection;
                                } else {
                                    i16 = net.one97.paytm.passbook.Gyx10a.pb_error_title;
                                }
                                net.one97.paytm.passbook.receivemoney.ui.AXWzg4r.osx7Pl0E(new p744yh.MY3jR(str2, z11, mY3jR3, numValueOf4, Integer.valueOf(i16), false, 0, 0, 64, null), null, function1, sFMiYaMK94T, i12 & 896, 2);
                                sFMiYaMK94T.dUI84();
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                                jqavh4 = jqavh3;
                                mY3jR4 = mY3jR3;
                            } else {
                                if (i17 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                } else {
                                    jqavh3 = jqavh2;
                                }
                                if (i13 != 0) {
                                    mY3jR3 = null;
                                } else {
                                    mY3jR3 = mY3jR2;
                                }
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(2120454649, i12, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.views.SpendMessageState (UserTagSummaryScreenV2.kt:222)");
                                }
                                androidx.compose.ui.JQAVH jqavhOZ7qYn5 = Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
                                UvR31Td uvR31TdOZ7qYn5 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false);
                                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
                                androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn5);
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
                                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn5, mY3jR9.ivfTYNl());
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
                                androidx.compose.foundation.layout.Bv3FS bv3FS5 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                                z12 = mY3jR3 instanceof Gh.MY3jR.RFQ3AA8;
                                if (z12) {
                                    i15 = net.one97.paytm.passbook.SFMiYa.no_network;
                                } else {
                                    i15 = net.one97.paytm.passbook.SFMiYa.placeholder_receive_money;
                                }
                                Integer numValueOf5 = Integer.valueOf(i15);
                                if (z12) {
                                    i16 = net.one97.paytm.passbook.Gyx10a.passbook_no_connection;
                                } else {
                                    i16 = net.one97.paytm.passbook.Gyx10a.pb_error_title;
                                }
                                net.one97.paytm.passbook.receivemoney.ui.AXWzg4r.osx7Pl0E(new p744yh.MY3jR(str2, z11, mY3jR3, numValueOf5, Integer.valueOf(i16), false, 0, 0, 64, null), null, function1, sFMiYaMK94T, i12 & 896, 2);
                                sFMiYaMK94T.dUI84();
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                                jqavh4 = jqavh3;
                                mY3jR4 = mY3jR3;
                            }
                            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                            if (oTtpwHNyeBEo != null) {
                                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.views.NUIvmoc
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return AXWzg4r.qLLw0g(str, z10, function0, jqavh4, mY3jR4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i12 |= 24576;
                        mY3jR2 = mY3jR;
                        if ((i12 & 9363) == 9362) {
                            if (i17 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if (i13 != 0) {
                                mY3jR3 = null;
                            } else {
                                mY3jR3 = mY3jR2;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(2120454649, i12, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.views.SpendMessageState (UserTagSummaryScreenV2.kt:222)");
                            }
                            androidx.compose.ui.JQAVH jqavhOZ7qYn6 = Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
                            UvR31Td uvR31TdOZ7qYn6 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false);
                            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn6);
                            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR10 = androidx.compose.ui.node.W7Cnq5.dUI84;
                            function0EszJ2B0a = mY3jR10.eszJ2B0a();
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
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn6, mY3jR10.ivfTYNl());
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp6, mY3jR10.dUI84());
                            function2AXYSYCVY = mY3jR10.aXYSYCVY();
                            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                            } else {
                                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                            }
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E6, mY3jR10.osx7Pl0E());
                            androidx.compose.foundation.layout.Bv3FS bv3FS6 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                            z12 = mY3jR3 instanceof Gh.MY3jR.RFQ3AA8;
                            if (z12) {
                                i15 = net.one97.paytm.passbook.SFMiYa.no_network;
                            } else {
                                i15 = net.one97.paytm.passbook.SFMiYa.placeholder_receive_money;
                            }
                            Integer numValueOf6 = Integer.valueOf(i15);
                            if (z12) {
                                i16 = net.one97.paytm.passbook.Gyx10a.passbook_no_connection;
                            } else {
                                i16 = net.one97.paytm.passbook.Gyx10a.pb_error_title;
                            }
                            net.one97.paytm.passbook.receivemoney.ui.AXWzg4r.osx7Pl0E(new p744yh.MY3jR(str2, z11, mY3jR3, numValueOf6, Integer.valueOf(i16), false, 0, 0, 64, null), null, function1, sFMiYaMK94T, i12 & 896, 2);
                            sFMiYaMK94T.dUI84();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            jqavh4 = jqavh3;
                            mY3jR4 = mY3jR3;
                        } else {
                            if (i17 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if (i13 != 0) {
                                mY3jR3 = null;
                            } else {
                                mY3jR3 = mY3jR2;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(2120454649, i12, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.views.SpendMessageState (UserTagSummaryScreenV2.kt:222)");
                            }
                            androidx.compose.ui.JQAVH jqavhOZ7qYn7 = Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
                            UvR31Td uvR31TdOZ7qYn7 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false);
                            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
                            androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn7);
                            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR11 = androidx.compose.ui.node.W7Cnq5.dUI84;
                            function0EszJ2B0a = mY3jR11.eszJ2B0a();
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
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn7, mY3jR11.ivfTYNl());
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp7, mY3jR11.dUI84());
                            function2AXYSYCVY = mY3jR11.aXYSYCVY();
                            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                            } else {
                                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                            }
                            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E7, mY3jR11.osx7Pl0E());
                            androidx.compose.foundation.layout.Bv3FS bv3FS7 = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                            z12 = mY3jR3 instanceof Gh.MY3jR.RFQ3AA8;
                            if (z12) {
                                i15 = net.one97.paytm.passbook.SFMiYa.no_network;
                            } else {
                                i15 = net.one97.paytm.passbook.SFMiYa.placeholder_receive_money;
                            }
                            Integer numValueOf7 = Integer.valueOf(i15);
                            if (z12) {
                                i16 = net.one97.paytm.passbook.Gyx10a.passbook_no_connection;
                            } else {
                                i16 = net.one97.paytm.passbook.Gyx10a.pb_error_title;
                            }
                            net.one97.paytm.passbook.receivemoney.ui.AXWzg4r.osx7Pl0E(new p744yh.MY3jR(str2, z11, mY3jR3, numValueOf7, Integer.valueOf(i16), false, 0, 0, 64, null), null, function1, sFMiYaMK94T, i12 & 896, 2);
                            sFMiYaMK94T.dUI84();
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            jqavh4 = jqavh3;
                            mY3jR4 = mY3jR3;
                        }
                        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.views.NUIvmoc
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return AXWzg4r.qLLw0g(str, z10, function0, jqavh4, mY3jR4, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                }
