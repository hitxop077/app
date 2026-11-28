package com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables;

import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.platform.S9Hj6Bxi;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class KpPYc30 {
    public static final Unit dUI84(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.oyaOvpOs(semantics);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0342  */
    /* JADX WARN: Code duplicated, block: B:103:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:105:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:107:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:111:0x041c  */
    /* JADX WARN: Code duplicated, block: B:115:0x0429  */
    /* JADX WARN: Code duplicated, block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0063  */
    /* JADX WARN: Code duplicated, block: B:27:0x0066  */
    /* JADX WARN: Code duplicated, block: B:29:0x006a  */
    /* JADX WARN: Code duplicated, block: B:31:0x0070  */
    /* JADX WARN: Code duplicated, block: B:32:0x0073  */
    /* JADX WARN: Code duplicated, block: B:36:0x007a  */
    /* JADX WARN: Code duplicated, block: B:37:0x007d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0081  */
    /* JADX WARN: Code duplicated, block: B:41:0x0087  */
    /* JADX WARN: Code duplicated, block: B:42:0x008a  */
    /* JADX WARN: Code duplicated, block: B:46:0x0091  */
    /* JADX WARN: Code duplicated, block: B:48:0x0095  */
    /* JADX WARN: Code duplicated, block: B:50:0x0099  */
    /* JADX WARN: Code duplicated, block: B:52:0x009f  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:63:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:68:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:71:0x0161  */
    /* JADX WARN: Code duplicated, block: B:74:0x016d  */
    /* JADX WARN: Code duplicated, block: B:75:0x0171  */
    /* JADX WARN: Code duplicated, block: B:78:0x0190  */
    /* JADX WARN: Code duplicated, block: B:80:0x019e  */
    /* JADX WARN: Code duplicated, block: B:83:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:86:0x0207  */
    /* JADX WARN: Code duplicated, block: B:87:0x020b  */
    /* JADX WARN: Code duplicated, block: B:90:0x022a  */
    /* JADX WARN: Code duplicated, block: B:92:0x0238  */
    /* JADX WARN: Code duplicated, block: B:95:0x0311  */
    /* JADX WARN: Code duplicated, block: B:97:0x0319  */
    public static final void ivfTYNl(androidx.compose.ui.JQAVH jqavh, float f10, final boolean z10, final Function0 onCreateReminderClick, final Function0 onBackClicked, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        float f11;
        int i13;
        int i14;
        int i15;
        int i16;
        androidx.compose.ui.JQAVH jqavh3;
        final float fWsnPLH;
        final float fWsnPLH2;
        final float fWsnPLH3;
        androidx.compose.ui.RFQ3AA8.MY3jR mY3jR;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        androidx.compose.ui.JQAVH.MY3jR mY3jR2;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        androidx.compose.foundation.layout.Bv3FS bv3FS;
        boolean zOyaOvpOs;
        Object objSgXstV;
        Object objSgXstV2;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR3;
        final float f12;
        final androidx.compose.ui.JQAVH jqavh4;
        boolean zOyaOvpOs2;
        Object objSgXstV3;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(onCreateReminderClick, "onCreateReminderClick");
        Intrinsics.checkNotNullParameter(onBackClicked, "onBackClicked");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1591142168);
        int i17 = i11 & 1;
        if (i17 != 0) {
            i12 = i10 | 6;
            jqavh2 = jqavh;
        } else if ((i10 & 6) == 0) {
            jqavh2 = jqavh;
            i12 = (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2) | i10;
        } else {
            jqavh2 = jqavh;
            i12 = i10;
        }
        int i18 = i11 & 2;
        if (i18 == 0) {
            f11 = f10;
            if ((i10 & 48) == 0) {
                i12 |= sFMiYaMK94T.oyaOvpOs(f11) ? 32 : 16;
            }
            if ((i11 & 4) != 0) {
                i12 |= 384;
            } else if ((i10 & 384) == 0) {
                if (sFMiYaMK94T.rtsRj(z10)) {
                    i13 = 256;
                } else {
                    i13 = 128;
                }
                i12 |= i13;
            }
            if ((i11 & 8) != 0) {
                i12 |= 3072;
            } else if ((i10 & 3072) == 0) {
                if (sFMiYaMK94T.aNB31q(onCreateReminderClick)) {
                    i14 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i14 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i14;
            }
            if ((i11 & 16) != 0) {
                i12 |= 24576;
            } else if ((i10 & 24576) == 0) {
                if (sFMiYaMK94T.aNB31q(onBackClicked)) {
                    i15 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i15 = 8192;
                }
                i12 |= i15;
            }
            i16 = i12;
            if ((i16 & 9363) == 9362 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i17 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i18 != 0) {
                    f11 = 1.0f;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1591142168, i16, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.RemindersCollapsingToolbar (RemindersCollapsingToolbar.kt:43)");
                }
                fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
                float f13 = 32;
                float f14 = 0;
                fWsnPLH = lNd998w.wsnPLH(fxz8mb.HicDZW.eLbhX59K(fxz8mb.GU39Hcg.qLLw0g(f13), fxz8mb.GU39Hcg.qLLw0g(f14), f11));
                float f15 = -6;
                fWsnPLH2 = lNd998w.wsnPLH(fxz8mb.HicDZW.eLbhX59K(fxz8mb.GU39Hcg.qLLw0g(f15), fxz8mb.GU39Hcg.qLLw0g(f14), f11));
                fWsnPLH3 = lNd998w.wsnPLH(fxz8mb.HicDZW.eLbhX59K(fxz8mb.GU39Hcg.qLLw0g(-2), fxz8mb.GU39Hcg.qLLw0g(f14), f11));
                float fELbhX59K = fxz8mb.HicDZW.eLbhX59K(fxz8mb.GU39Hcg.qLLw0g(64), fxz8mb.GU39Hcg.qLLw0g(96), f11);
                long jQLLw0g = fxz8mb.XR9Xco.qLLw0g(fxz8mb.XR9Xco.rjljd6i(18), fxz8mb.XR9Xco.rjljd6i(24), f11);
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
                mY3jR = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, mY3jR.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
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
                mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                float f16 = 12;
                float f17 = 14;
                androidx.compose.ui.JQAVH jqavhUTIfLNK0 = androidx.compose.foundation.layout.Db8eU7XV.uTIfLNK0(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR2, fELbhX59K), 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f16), fxz8mb.GU39Hcg.qLLw0g(f17), fxz8mb.GU39Hcg.qLLw0g(f16), fxz8mb.GU39Hcg.qLLw0g(f17));
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR.yxejkub(), false);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUTIfLNK0);
                function0EszJ2B0a2 = mY3jR4.eszJ2B0a();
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
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn, mY3jR4.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR4.dUI84());
                function2AXYSYCVY2 = mY3jR4.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR4.osx7Pl0E());
                bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavh5 = jqavh3;
                float f18 = f11;
                androidx.compose.foundation.O0DWnU.aXYSYCVY(yse280u.Lx1jI.aXYSYCVY(androidx.compose.ui.graphics.vector.LNd998w.qLLw0g, p760z3.Lx1jI.arrow_with_tail_left, sFMiYaMK94T, 6), yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_a11y_back, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(com.paytm.android.pd.common.compose.RkdvoZ.oZ7qYn(androidx.compose.foundation.layout.VX4rr.eLbhX59K(bv3FS.dUI84(androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.material3.AfGFIA.aXYSYCVY(mY3jR2), 0.0f, fxz8mb.GU39Hcg.qLLw0g(2), 1, null), fxz8mb.GU39Hcg.qLLw0g(f13)), fxz8mb.GU39Hcg.qLLw0g(4)), mY3jR.yxejkub()), fxz8mb.GU39Hcg.qLLw0g(f15), 0.0f, 2, null), false, null, 0L, onBackClicked, 7, null), "reminderToolbarBack"), null, null, 0.0f, androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0), 0, 2, null), sFMiYaMK94T, 0, 56);
                androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(bv3FS.dUI84(mY3jR2, mY3jR.zDWsfFRp()), 0.0f, 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(3), 7, null);
                sFMiYaMK94T.rJCQt16(490455422);
                zOyaOvpOs = sFMiYaMK94T.oyaOvpOs(fWsnPLH) | sFMiYaMK94T.oyaOvpOs(fWsnPLH2);
                objSgXstV = sFMiYaMK94T.sgXstV();
                if (zOyaOvpOs || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Q5YIo
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return KpPYc30.osx7Pl0E(fWsnPLH, fWsnPLH2, (fxz8mb.LNd998w) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.VX4rr.eszJ2B0a(jqavhUYRSwDm, (Function1) objSgXstV), "reminderToolbarTitle");
                sFMiYaMK94T.rJCQt16(490461668);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                mY3jR3 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV2 == mY3jR3.eszJ2B0a()) {
                    objSgXstV2 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.CuakH3s9
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return KpPYc30.dUI84((androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.reminders_title, sFMiYaMK94T, 0), androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhEszJ2B0a, false, (Function1) objSgXstV2, 1, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eImdmIyv(), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), jQLLw0g, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), sFMiYaMK94T, 0, 0, 65532);
                sFMiYaMK94T = sFMiYaMK94T;
                sFMiYaMK94T.rJCQt16(490473040);
                if (z10) {
                    androidx.compose.ui.JQAVH jqavhDUI84 = bv3FS.dUI84(mY3jR2, mY3jR.eLbhX59K());
                    sFMiYaMK94T.rJCQt16(490478473);
                    zOyaOvpOs2 = sFMiYaMK94T.oyaOvpOs(fWsnPLH3);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (zOyaOvpOs2 || objSgXstV3 == mY3jR3.eszJ2B0a()) {
                        objSgXstV3 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.IJQvNt
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return KpPYc30.oZ7qYn(fWsnPLH3, (fxz8mb.LNd998w) obj);
                            }
                        };
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    JmXmcSi.zDWsfFRp(androidx.compose.foundation.layout.VX4rr.eszJ2B0a(jqavhDUI84, (Function1) objSgXstV3), onCreateReminderClick, sFMiYaMK94T, (i16 >> 6) & 112, 0);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                f12 = f18;
                jqavh4 = jqavh5;
            } else {
                sFMiYaMK94T.qLLw0g();
                f12 = f11;
                jqavh4 = jqavh2;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.D4KLUvX
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return KpPYc30.rjljd6i(jqavh4, f12, z10, onCreateReminderClick, onBackClicked, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 48;
        f11 = f10;
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            if (sFMiYaMK94T.rtsRj(z10)) {
                i13 = 256;
            } else {
                i13 = 128;
            }
            i12 |= i13;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            if (sFMiYaMK94T.aNB31q(onCreateReminderClick)) {
                i14 = EmiUtil.EMI_PLAN_REQUEST_CODE;
            } else {
                i14 = RedirectTrail.MAX_SERIALIZED_LEN;
            }
            i12 |= i14;
        }
        if ((i11 & 16) != 0) {
            i12 |= 24576;
        } else if ((i10 & 24576) == 0) {
            if (sFMiYaMK94T.aNB31q(onBackClicked)) {
                i15 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
            } else {
                i15 = 8192;
            }
            i12 |= i15;
        }
        i16 = i12;
        if ((i16 & 9363) == 9362) {
            if (i17 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i18 != 0) {
                f11 = 1.0f;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1591142168, i16, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.RemindersCollapsingToolbar (RemindersCollapsingToolbar.kt:43)");
            }
            fxz8mb.LNd998w lNd998w2 = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
            float f19 = 32;
            float f110 = 0;
            fWsnPLH = lNd998w2.wsnPLH(fxz8mb.HicDZW.eLbhX59K(fxz8mb.GU39Hcg.qLLw0g(f19), fxz8mb.GU39Hcg.qLLw0g(f110), f11));
            float f111 = -6;
            fWsnPLH2 = lNd998w2.wsnPLH(fxz8mb.HicDZW.eLbhX59K(fxz8mb.GU39Hcg.qLLw0g(f111), fxz8mb.GU39Hcg.qLLw0g(f110), f11));
            fWsnPLH3 = lNd998w2.wsnPLH(fxz8mb.HicDZW.eLbhX59K(fxz8mb.GU39Hcg.qLLw0g(-2), fxz8mb.GU39Hcg.qLLw0g(f110), f11));
            float fELbhX59K2 = fxz8mb.HicDZW.eLbhX59K(fxz8mb.GU39Hcg.qLLw0g(64), fxz8mb.GU39Hcg.qLLw0g(96), f11);
            long jQLLw0g2 = fxz8mb.XR9Xco.qLLw0g(fxz8mb.XR9Xco.rjljd6i(18), fxz8mb.XR9Xco.rjljd6i(24), f11);
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn2 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
            mY3jR = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn2, mY3jR.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a2, mY3jR5.ivfTYNl());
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
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt7 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            float f112 = 12;
            float f113 = 14;
            androidx.compose.ui.JQAVH jqavhUTIfLNK1 = androidx.compose.foundation.layout.Db8eU7XV.uTIfLNK0(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR2, fELbhX59K2), 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f112), fxz8mb.GU39Hcg.qLLw0g(f113), fxz8mb.GU39Hcg.qLLw0g(f112), fxz8mb.GU39Hcg.qLLw0g(f113));
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR.yxejkub(), false);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUTIfLNK1);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn2, mY3jR5.ivfTYNl());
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
            bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavh6 = jqavh3;
            float f114 = f11;
            androidx.compose.foundation.O0DWnU.aXYSYCVY(yse280u.Lx1jI.aXYSYCVY(androidx.compose.ui.graphics.vector.LNd998w.qLLw0g, p760z3.Lx1jI.arrow_with_tail_left, sFMiYaMK94T, 6), yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_a11y_back, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(com.paytm.android.pd.common.compose.RkdvoZ.oZ7qYn(androidx.compose.foundation.layout.VX4rr.eLbhX59K(bv3FS.dUI84(androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.material3.AfGFIA.aXYSYCVY(mY3jR2), 0.0f, fxz8mb.GU39Hcg.qLLw0g(2), 1, null), fxz8mb.GU39Hcg.qLLw0g(f19)), fxz8mb.GU39Hcg.qLLw0g(4)), mY3jR.yxejkub()), fxz8mb.GU39Hcg.qLLw0g(f111), 0.0f, 2, null), false, null, 0L, onBackClicked, 7, null), "reminderToolbarBack"), null, null, 0.0f, androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0), 0, 2, null), sFMiYaMK94T, 0, 56);
            androidx.compose.ui.JQAVH jqavhUYRSwDm2 = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(bv3FS.dUI84(mY3jR2, mY3jR.zDWsfFRp()), 0.0f, 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(3), 7, null);
            sFMiYaMK94T.rJCQt16(490455422);
            zOyaOvpOs = sFMiYaMK94T.oyaOvpOs(fWsnPLH) | sFMiYaMK94T.oyaOvpOs(fWsnPLH2);
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (zOyaOvpOs) {
                objSgXstV = new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Q5YIo
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return KpPYc30.osx7Pl0E(fWsnPLH, fWsnPLH2, (fxz8mb.LNd998w) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Q5YIo
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return KpPYc30.osx7Pl0E(fWsnPLH, fWsnPLH2, (fxz8mb.LNd998w) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.VX4rr.eszJ2B0a(jqavhUYRSwDm2, (Function1) objSgXstV), "reminderToolbarTitle");
            sFMiYaMK94T.rJCQt16(490461668);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            mY3jR3 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV2 == mY3jR3.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.CuakH3s9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return KpPYc30.dUI84((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.reminders_title, sFMiYaMK94T, 0), androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhEszJ2B0a2, false, (Function1) objSgXstV2, 1, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eImdmIyv(), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), jQLLw0g2, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), sFMiYaMK94T, 0, 0, 65532);
            sFMiYaMK94T = sFMiYaMK94T;
            sFMiYaMK94T.rJCQt16(490473040);
            if (z10) {
                androidx.compose.ui.JQAVH jqavhDUI85 = bv3FS.dUI84(mY3jR2, mY3jR.eLbhX59K());
                sFMiYaMK94T.rJCQt16(490478473);
                zOyaOvpOs2 = sFMiYaMK94T.oyaOvpOs(fWsnPLH3);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (zOyaOvpOs2) {
                    objSgXstV3 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.IJQvNt
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return KpPYc30.oZ7qYn(fWsnPLH3, (fxz8mb.LNd998w) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.IJQvNt
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return KpPYc30.oZ7qYn(fWsnPLH3, (fxz8mb.LNd998w) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                JmXmcSi.zDWsfFRp(androidx.compose.foundation.layout.VX4rr.eszJ2B0a(jqavhDUI85, (Function1) objSgXstV3), onCreateReminderClick, sFMiYaMK94T, (i16 >> 6) & 112, 0);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            f12 = f114;
            jqavh4 = jqavh6;
        } else {
            if (i17 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i18 != 0) {
                f11 = 1.0f;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1591142168, i16, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.RemindersCollapsingToolbar (RemindersCollapsingToolbar.kt:43)");
            }
            fxz8mb.LNd998w lNd998w3 = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
            float f115 = 32;
            float f116 = 0;
            fWsnPLH = lNd998w3.wsnPLH(fxz8mb.HicDZW.eLbhX59K(fxz8mb.GU39Hcg.qLLw0g(f115), fxz8mb.GU39Hcg.qLLw0g(f116), f11));
            float f117 = -6;
            fWsnPLH2 = lNd998w3.wsnPLH(fxz8mb.HicDZW.eLbhX59K(fxz8mb.GU39Hcg.qLLw0g(f117), fxz8mb.GU39Hcg.qLLw0g(f116), f11));
            fWsnPLH3 = lNd998w3.wsnPLH(fxz8mb.HicDZW.eLbhX59K(fxz8mb.GU39Hcg.qLLw0g(-2), fxz8mb.GU39Hcg.qLLw0g(f116), f11));
            float fELbhX59K3 = fxz8mb.HicDZW.eLbhX59K(fxz8mb.GU39Hcg.qLLw0g(64), fxz8mb.GU39Hcg.qLLw0g(96), f11);
            long jQLLw0g3 = fxz8mb.XR9Xco.qLLw0g(fxz8mb.XR9Xco.rjljd6i(18), fxz8mb.XR9Xco.rjljd6i(24), f11);
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn3 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn();
            mY3jR = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn3, mY3jR.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh3);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a3, mY3jR6.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR6.dUI84());
            function2AXYSYCVY = mY3jR6.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR6.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt8 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            float f118 = 12;
            float f119 = 14;
            androidx.compose.ui.JQAVH jqavhUTIfLNK2 = androidx.compose.foundation.layout.Db8eU7XV.uTIfLNK0(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR2, fELbhX59K3), 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f118), fxz8mb.GU39Hcg.qLLw0g(f119), fxz8mb.GU39Hcg.qLLw0g(f118), fxz8mb.GU39Hcg.qLLw0g(f119));
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR.yxejkub(), false);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUTIfLNK2);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn3, mY3jR6.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp6, mY3jR6.dUI84());
            function2AXYSYCVY2 = mY3jR6.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E6, mY3jR6.osx7Pl0E());
            bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavh7 = jqavh3;
            float f1110 = f11;
            androidx.compose.foundation.O0DWnU.aXYSYCVY(yse280u.Lx1jI.aXYSYCVY(androidx.compose.ui.graphics.vector.LNd998w.qLLw0g, p760z3.Lx1jI.arrow_with_tail_left, sFMiYaMK94T, 6), yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_a11y_back, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(com.paytm.android.pd.common.compose.RkdvoZ.oZ7qYn(androidx.compose.foundation.layout.VX4rr.eLbhX59K(bv3FS.dUI84(androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.material3.AfGFIA.aXYSYCVY(mY3jR2), 0.0f, fxz8mb.GU39Hcg.qLLw0g(2), 1, null), fxz8mb.GU39Hcg.qLLw0g(f115)), fxz8mb.GU39Hcg.qLLw0g(4)), mY3jR.yxejkub()), fxz8mb.GU39Hcg.qLLw0g(f117), 0.0f, 2, null), false, null, 0L, onBackClicked, 7, null), "reminderToolbarBack"), null, null, 0.0f, androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0), 0, 2, null), sFMiYaMK94T, 0, 56);
            androidx.compose.ui.JQAVH jqavhUYRSwDm3 = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(bv3FS.dUI84(mY3jR2, mY3jR.zDWsfFRp()), 0.0f, 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(3), 7, null);
            sFMiYaMK94T.rJCQt16(490455422);
            zOyaOvpOs = sFMiYaMK94T.oyaOvpOs(fWsnPLH) | sFMiYaMK94T.oyaOvpOs(fWsnPLH2);
            objSgXstV = sFMiYaMK94T.sgXstV();
            if (zOyaOvpOs) {
                objSgXstV = new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Q5YIo
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return KpPYc30.osx7Pl0E(fWsnPLH, fWsnPLH2, (fxz8mb.LNd998w) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                objSgXstV = new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Q5YIo
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return KpPYc30.osx7Pl0E(fWsnPLH, fWsnPLH2, (fxz8mb.LNd998w) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.VX4rr.eszJ2B0a(jqavhUYRSwDm3, (Function1) objSgXstV), "reminderToolbarTitle");
            sFMiYaMK94T.rJCQt16(490461668);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            mY3jR3 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV2 == mY3jR3.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.CuakH3s9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return KpPYc30.dUI84((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.reminders_title, sFMiYaMK94T, 0), androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhEszJ2B0a3, false, (Function1) objSgXstV2, 1, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).eImdmIyv(), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), jQLLw0g3, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), sFMiYaMK94T, 0, 0, 65532);
            sFMiYaMK94T = sFMiYaMK94T;
            sFMiYaMK94T.rJCQt16(490473040);
            if (z10) {
                androidx.compose.ui.JQAVH jqavhDUI86 = bv3FS.dUI84(mY3jR2, mY3jR.eLbhX59K());
                sFMiYaMK94T.rJCQt16(490478473);
                zOyaOvpOs2 = sFMiYaMK94T.oyaOvpOs(fWsnPLH3);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (zOyaOvpOs2) {
                    objSgXstV3 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.IJQvNt
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return KpPYc30.oZ7qYn(fWsnPLH3, (fxz8mb.LNd998w) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.IJQvNt
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return KpPYc30.oZ7qYn(fWsnPLH3, (fxz8mb.LNd998w) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                JmXmcSi.zDWsfFRp(androidx.compose.foundation.layout.VX4rr.eszJ2B0a(jqavhDUI86, (Function1) objSgXstV3), onCreateReminderClick, sFMiYaMK94T, (i16 >> 6) & 112, 0);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            f12 = f1110;
            jqavh4 = jqavh7;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.D4KLUvX
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return KpPYc30.rjljd6i(jqavh4, f12, z10, onCreateReminderClick, onBackClicked, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final fxz8mb.SFMiYa oZ7qYn(float f10, fxz8mb.LNd998w offset) {
        Intrinsics.checkNotNullParameter(offset, "$this$offset");
        return fxz8mb.SFMiYa.aXYSYCVY(fxz8mb.U080F.eszJ2B0a(0, MathKt.roundToInt(f10)));
    }

    public static final fxz8mb.SFMiYa osx7Pl0E(float f10, float f11, fxz8mb.LNd998w offset) {
        Intrinsics.checkNotNullParameter(offset, "$this$offset");
        return fxz8mb.SFMiYa.aXYSYCVY(fxz8mb.U080F.eszJ2B0a(MathKt.roundToInt(f10), MathKt.roundToInt(f11)));
    }

    public static final Unit rjljd6i(androidx.compose.ui.JQAVH jqavh, float f10, boolean z10, Function0 function0, Function0 function1, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        ivfTYNl(jqavh, f10, z10, function0, function1, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }
}
