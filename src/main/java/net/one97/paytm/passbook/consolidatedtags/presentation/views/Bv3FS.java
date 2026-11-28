package net.one97.paytm.passbook.consolidatedtags.presentation.views;

import androidx.compose.foundation.layout.BcXKTU;
import androidx.compose.foundation.layout.Db8eU7XV;
import androidx.compose.foundation.layout.VaiTyLF;
import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.layout.UvR31Td;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Unit;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.passbook.common.compose.VX4rr;
import net.one97.paytm.passbook.consolidatedtags.presentation.component.ZQB7k;
import net.one97.paytm.passbook.utility.GTMLoader;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class Bv3FS {
    public static final Unit dUI84(p020ah.MY3jR mY3jR, p020ah.LNd998w lNd998w, net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.LNd998w lNd998w2, Function0 function0, Function3 function3, Function2 function2, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        zDWsfFRp(mY3jR, lNd998w, lNd998w2, function0, function3, function2, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit ivfTYNl(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.JmXmcSi.eszJ2B0a(semantics, true);
        return Unit.INSTANCE;
    }

    public static final Unit osx7Pl0E(p020ah.MY3jR mY3jR, Function3 function3, int i10, net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.RFQ3AA8 tagData) {
        ah.AAnYcst.MY3jR mY3jRIvfTYNl;
        Intrinsics.checkNotNullParameter(tagData, "tagData");
        ah.MY3jR.AAnYcst aAnYcst = mY3jR instanceof ah.MY3jR.AAnYcst ? (ah.MY3jR.AAnYcst) mY3jR : null;
        if (aAnYcst != null && (mY3jRIvfTYNl = aAnYcst.ivfTYNl()) != null) {
            function3.invoke(Integer.valueOf(i10), tagData, mY3jRIvfTYNl);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:106:0x0224  */
    /* JADX WARN: Code duplicated, block: B:112:0x0231  */
    /* JADX WARN: Code duplicated, block: B:115:0x023b  */
    /* JADX WARN: Code duplicated, block: B:116:0x023d  */
    /* JADX WARN: Code duplicated, block: B:119:0x0245  */
    /* JADX WARN: Code duplicated, block: B:121:0x024b  */
    /* JADX WARN: Code duplicated, block: B:124:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:127:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:128:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:131:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:133:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:136:0x0354  */
    /* JADX WARN: Code duplicated, block: B:139:0x035d  */
    /* JADX WARN: Code duplicated, block: B:141:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:81:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:84:0x0104  */
    /* JADX WARN: Code duplicated, block: B:87:0x0136  */
    /* JADX WARN: Code duplicated, block: B:90:0x0170  */
    /* JADX WARN: Code duplicated, block: B:93:0x017c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0180  */
    /* JADX WARN: Code duplicated, block: B:97:0x019f  */
    /* JADX WARN: Code duplicated, block: B:99:0x01ad  */
    public static final void zDWsfFRp(final p020ah.MY3jR monthListState, final p020ah.LNd998w tagSummaryState, final net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.LNd998w tagListState, final Function0 onBackPressed, final Function3 onTagSelected, Function2 function2, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        Function2 function3;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        Function2 function4;
        int i13;
        int i14;
        boolean z10;
        boolean z11;
        boolean z12;
        Object objSgXstV2;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        Function2 function5;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(monthListState, "monthListState");
        Intrinsics.checkNotNullParameter(tagSummaryState, "tagSummaryState");
        Intrinsics.checkNotNullParameter(tagListState, "tagListState");
        Intrinsics.checkNotNullParameter(onBackPressed, "onBackPressed");
        Intrinsics.checkNotNullParameter(onTagSelected, "onTagSelected");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(812095798);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = ((i10 & 8) == 0 ? sFMiYaMK94T.mTWLV(monthListState) : sFMiYaMK94T.aNB31q(monthListState) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= (i10 & 64) == 0 ? sFMiYaMK94T.mTWLV(tagSummaryState) : sFMiYaMK94T.aNB31q(tagSummaryState) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= (i10 & ConstantsKt.MINIMUM_BLOCK_SIZE) == 0 ? sFMiYaMK94T.mTWLV(tagListState) : sFMiYaMK94T.aNB31q(tagListState) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(onBackPressed) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 16) != 0) {
            i12 |= 24576;
        } else if ((i10 & 24576) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(onTagSelected) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        int i15 = i11 & 32;
        if (i15 == 0) {
            if ((196608 & i10) == 0) {
                function3 = function2;
                i12 |= sFMiYaMK94T.aNB31q(function3) ? 131072 : 65536;
            }
            if ((i12 & 74899) == 74898 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i15 != 0) {
                    function3 = null;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(812095798, i12, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.views.TagSummaryScreen (UserTagSummaryScreen.kt:39)");
                }
                androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhOZ7qYn = Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null);
                int i16 = net.one97.paytm.passbook.Bv3FS.surface1;
                androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(jqavhOZ7qYn, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i16, sFMiYaMK94T, 0), null, 2, null);
                sFMiYaMK94T.rJCQt16(-722125987);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.views.HicDZW
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Bv3FS.ivfTYNl((androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp, false, (Function1) objSgXstV, 1, null);
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = n1vNRFSd.oZ7qYn();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR3 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, mY3jR3.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp2);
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR4.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.pb_consolidated_tag_title_v2, sFMiYaMK94T, 0);
                GTMLoader gTMLoader = GTMLoader.eszJ2B0a;
                function4 = function3;
                i13 = i12;
                VX4rr.oZ7qYn(strAXYSYCVY, onBackPressed, gTMLoader.hOK23P5(), 0.0f, 0.0f, 0.0f, 0.0f, sFMiYaMK94T, (i12 >> 6) & 112, 120);
                sFMiYaMK94T.rJCQt16(-332582040);
                if (function4 != null) {
                    function4.invoke(sFMiYaMK94T, Integer.valueOf((i13 >> 15) & 14));
                    Unit unit = Unit.INSTANCE;
                }
                sFMiYaMK94T.uYRSwDm();
                i14 = i13 & 14;
                net.one97.paytm.passbook.common.compose.monthlist.GU39Hcg.aXYSYCVY(monthListState, Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), sFMiYaMK94T, i14 | 48, 0);
                sFMiYaMK94T.rJCQt16(-332571878);
                if (i14 != 4 || ((i13 & 8) != 0 && sFMiYaMK94T.aNB31q(monthListState))) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if ((i13 & 57344) == 16384) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                z12 = z11 | z10;
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (z12 || objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new Function2() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.views.JQAVH
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return Bv3FS.osx7Pl0E(monthListState, onTagSelected, ((Integer) obj).intValue(), (net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.RFQ3AA8) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYa2 = sFMiYaMK94T;
                function5 = function4;
                ZQB7k.eLbhX59K(tagSummaryState, tagListState, (Function2) objSgXstV2, androidx.compose.foundation.layout.NUIvmoc.aXYSYCVY(o5z56vt6, mY3jR2, 1.0f, false, 2, null), sFMiYa2, (i13 >> 3) & 126);
                androidx.compose.ui.JQAVH jqavhZDWsfFRp3 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(Db8eU7XV.q1ORKN(Wg91SLQ.oZ7qYn(mY3jR2, 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(8), 1, null), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i16, sFMiYa2, 0), null, 2, null);
                UvR31Td uvR31TdAXYSYCVY = VaiTyLF.aXYSYCVY(n1vNRFSd.aXYSYCVY(), mY3jR3.eszJ2B0a(), sFMiYa2, 54);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYa2.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhZDWsfFRp3);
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR4.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR4.dUI84());
                function2AXYSYCVY2 = mY3jR4.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR4.osx7Pl0E());
                BcXKTU bcXKTU = BcXKTU.eszJ2B0a;
                com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a.oZ7qYn(gTMLoader.ksKCnVS(), null, null, yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_powered_by_logo, sFMiYa2, 0), Wg91SLQ.oZ7qYn(Wg91SLQ.rjljd6i(mY3jR2, fxz8mb.GU39Hcg.qLLw0g(14)), 0.0f, 1, null), null, null, null, null, 0.0f, null, null, sFMiYa2, 24576, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY << 6, 4070);
                sFMiYa2.dUI84();
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            } else {
                sFMiYaMK94T.qLLw0g();
                function5 = function3;
                sFMiYa2 = sFMiYaMK94T;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                final Function2 function6 = function5;
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.views.Lx1jI
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Bv3FS.dUI84(monthListState, tagSummaryState, tagListState, onBackPressed, onTagSelected, function6, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 196608;
        function3 = function2;
        if ((i12 & 74899) == 74898) {
            if (i15 != 0) {
                function3 = null;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(812095798, i12, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.views.TagSummaryScreen (UserTagSummaryScreen.kt:39)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR5 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn2 = Wg91SLQ.oZ7qYn(mY3jR5, 0.0f, 1, null);
            int i17 = net.one97.paytm.passbook.Bv3FS.surface1;
            androidx.compose.ui.JQAVH jqavhZDWsfFRp4 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(jqavhOZ7qYn2, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i17, sFMiYaMK94T, 0), null, 2, null);
            sFMiYaMK94T.rJCQt16(-722125987);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.views.HicDZW
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Bv3FS.ivfTYNl((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp5 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp4, false, (Function1) objSgXstV, 1, null);
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd2 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn2 = n1vNRFSd2.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR6 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn2, mY3jR6.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp5);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a2, mY3jR7.ivfTYNl());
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
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt7 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            String strAXYSYCVY2 = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.pb_consolidated_tag_title_v2, sFMiYaMK94T, 0);
            GTMLoader gTMLoader2 = GTMLoader.eszJ2B0a;
            function4 = function3;
            i13 = i12;
            VX4rr.oZ7qYn(strAXYSYCVY2, onBackPressed, gTMLoader2.hOK23P5(), 0.0f, 0.0f, 0.0f, 0.0f, sFMiYaMK94T, (i12 >> 6) & 112, 120);
            sFMiYaMK94T.rJCQt16(-332582040);
            if (function4 != null) {
                function4.invoke(sFMiYaMK94T, Integer.valueOf((i13 >> 15) & 14));
                Unit unit2 = Unit.INSTANCE;
            }
            sFMiYaMK94T.uYRSwDm();
            i14 = i13 & 14;
            net.one97.paytm.passbook.common.compose.monthlist.GU39Hcg.aXYSYCVY(monthListState, Wg91SLQ.oZ7qYn(mY3jR5, 0.0f, 1, null), sFMiYaMK94T, i14 | 48, 0);
            sFMiYaMK94T.rJCQt16(-332571878);
            if (i14 != 4) {
                z10 = true;
            } else {
                z10 = true;
            }
            if ((i13 & 57344) == 16384) {
                z11 = true;
            } else {
                z11 = false;
            }
            z12 = z11 | z10;
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z12) {
                objSgXstV2 = new Function2() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.views.JQAVH
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Bv3FS.osx7Pl0E(monthListState, onTagSelected, ((Integer) obj).intValue(), (net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.RFQ3AA8) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = new Function2() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.views.JQAVH
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Bv3FS.osx7Pl0E(monthListState, onTagSelected, ((Integer) obj).intValue(), (net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.RFQ3AA8) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYa2 = sFMiYaMK94T;
            function5 = function4;
            ZQB7k.eLbhX59K(tagSummaryState, tagListState, (Function2) objSgXstV2, androidx.compose.foundation.layout.NUIvmoc.aXYSYCVY(o5z56vt7, mY3jR5, 1.0f, false, 2, null), sFMiYa2, (i13 >> 3) & 126);
            androidx.compose.ui.JQAVH jqavhZDWsfFRp6 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(Db8eU7XV.q1ORKN(Wg91SLQ.oZ7qYn(mY3jR5, 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(8), 1, null), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i17, sFMiYa2, 0), null, 2, null);
            UvR31Td uvR31TdAXYSYCVY2 = VaiTyLF.aXYSYCVY(n1vNRFSd2.aXYSYCVY(), mY3jR6.eszJ2B0a(), sFMiYa2, 54);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYa2.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhZDWsfFRp6);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY2, mY3jR7.ivfTYNl());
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
            BcXKTU bcXKTU2 = BcXKTU.eszJ2B0a;
            com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a.oZ7qYn(gTMLoader2.ksKCnVS(), null, null, yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_powered_by_logo, sFMiYa2, 0), Wg91SLQ.oZ7qYn(Wg91SLQ.rjljd6i(mY3jR5, fxz8mb.GU39Hcg.qLLw0g(14)), 0.0f, 1, null), null, null, null, null, 0.0f, null, null, sFMiYa2, 24576, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY << 6, 4070);
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        } else {
            if (i15 != 0) {
                function3 = null;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(812095798, i12, -1, "net.one97.paytm.passbook.consolidatedtags.presentation.views.TagSummaryScreen (UserTagSummaryScreen.kt:39)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR8 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOZ7qYn3 = Wg91SLQ.oZ7qYn(mY3jR8, 0.0f, 1, null);
            int i18 = net.one97.paytm.passbook.Bv3FS.surface1;
            androidx.compose.ui.JQAVH jqavhZDWsfFRp7 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(jqavhOZ7qYn3, net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i18, sFMiYaMK94T, 0), null, 2, null);
            sFMiYaMK94T.rJCQt16(-722125987);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.views.HicDZW
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Bv3FS.ivfTYNl((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp8 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp7, false, (Function1) objSgXstV, 1, null);
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd3 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn3 = n1vNRFSd3.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR9 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn3, mY3jR9.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhZDWsfFRp8);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a3, mY3jR10.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR10.dUI84());
            function2AXYSYCVY = mY3jR10.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR10.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt8 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            String strAXYSYCVY3 = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.pb_consolidated_tag_title_v2, sFMiYaMK94T, 0);
            GTMLoader gTMLoader3 = GTMLoader.eszJ2B0a;
            function4 = function3;
            i13 = i12;
            VX4rr.oZ7qYn(strAXYSYCVY3, onBackPressed, gTMLoader3.hOK23P5(), 0.0f, 0.0f, 0.0f, 0.0f, sFMiYaMK94T, (i12 >> 6) & 112, 120);
            sFMiYaMK94T.rJCQt16(-332582040);
            if (function4 != null) {
                function4.invoke(sFMiYaMK94T, Integer.valueOf((i13 >> 15) & 14));
                Unit unit3 = Unit.INSTANCE;
            }
            sFMiYaMK94T.uYRSwDm();
            i14 = i13 & 14;
            net.one97.paytm.passbook.common.compose.monthlist.GU39Hcg.aXYSYCVY(monthListState, Wg91SLQ.oZ7qYn(mY3jR8, 0.0f, 1, null), sFMiYaMK94T, i14 | 48, 0);
            sFMiYaMK94T.rJCQt16(-332571878);
            if (i14 != 4) {
                z10 = true;
            } else {
                z10 = true;
            }
            if ((i13 & 57344) == 16384) {
                z11 = true;
            } else {
                z11 = false;
            }
            z12 = z11 | z10;
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z12) {
                objSgXstV2 = new Function2() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.views.JQAVH
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Bv3FS.osx7Pl0E(monthListState, onTagSelected, ((Integer) obj).intValue(), (net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.RFQ3AA8) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            } else {
                objSgXstV2 = new Function2() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.views.JQAVH
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return Bv3FS.osx7Pl0E(monthListState, onTagSelected, ((Integer) obj).intValue(), (net.one97.paytm.passbook.consolidatedtags.presentation.viewmodel.RFQ3AA8) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYa2 = sFMiYaMK94T;
            function5 = function4;
            ZQB7k.eLbhX59K(tagSummaryState, tagListState, (Function2) objSgXstV2, androidx.compose.foundation.layout.NUIvmoc.aXYSYCVY(o5z56vt8, mY3jR8, 1.0f, false, 2, null), sFMiYa2, (i13 >> 3) & 126);
            androidx.compose.ui.JQAVH jqavhZDWsfFRp9 = androidx.compose.foundation.N1vNRFSd.zDWsfFRp(Db8eU7XV.q1ORKN(Wg91SLQ.oZ7qYn(mY3jR8, 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(8), 1, null), net.one97.paytm.passbook.v2.util.JQAVH.zDWsfFRp(i18, sFMiYa2, 0), null, 2, null);
            UvR31Td uvR31TdAXYSYCVY3 = VaiTyLF.aXYSYCVY(n1vNRFSd3.aXYSYCVY(), mY3jR9.eszJ2B0a(), sFMiYa2, 54);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYa2.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhZDWsfFRp9);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY3, mY3jR10.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp6, mY3jR10.dUI84());
            function2AXYSYCVY2 = mY3jR10.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E6, mY3jR10.osx7Pl0E());
            BcXKTU bcXKTU3 = BcXKTU.eszJ2B0a;
            com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a.oZ7qYn(gTMLoader3.ksKCnVS(), null, null, yse280u.JQAVH.aXYSYCVY(net.one97.paytm.passbook.Gyx10a.a11y_powered_by_logo, sFMiYa2, 0), Wg91SLQ.oZ7qYn(Wg91SLQ.rjljd6i(mY3jR8, fxz8mb.GU39Hcg.qLLw0g(14)), 0.0f, 1, null), null, null, null, null, 0.0f, null, null, sFMiYa2, 24576, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY << 6, 4070);
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            final Function2 function7 = function5;
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.passbook.consolidatedtags.presentation.views.Lx1jI
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Bv3FS.dUI84(monthListState, tagSummaryState, tagListState, onBackPressed, onTagSelected, function7, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
