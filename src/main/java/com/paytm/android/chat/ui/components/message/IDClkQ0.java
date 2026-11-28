package com.paytm.android.chat.ui.components.message;

import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.network.utils.RedirectTrail;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class IDClkQ0 {
    public static final Unit dUI84(androidx.compose.ui.JQAVH jqavh, com.paytm.android.chat.data.models.messages.W7Cnq5.JQAVH jqavh2, boolean z10, Function1 function1, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        osx7Pl0E(jqavh, jqavh2, z10, function1, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit oZ7qYn(Function1 function1, C2.XbU7b xbU7b) {
        String strEszJ2B0a = xbU7b.eszJ2B0a();
        if (strEszJ2B0a == null) {
            strEszJ2B0a = "";
        }
        function1.invoke(strEszJ2B0a);
        return Unit.INSTANCE;
    }

    public static final void osx7Pl0E(androidx.compose.ui.JQAVH jqavh, final com.paytm.android.chat.data.models.messages.W7Cnq5.JQAVH message, final boolean z10, final Function1 onCtaClick, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        float f10;
        C2.XbU7b xbU7b;
        int i13;
        float f11;
        androidx.compose.ui.JQAVH jqavh3;
        float f12;
        int i14;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final androidx.compose.ui.JQAVH jqavh4;
        androidx.compose.ui.JQAVH.MY3jR mY3jR;
        int i15;
        final C2.XbU7b xbU7b2;
        int i16;
        char c10;
        String strAXYSYCVY;
        String strAXYSYCVY2;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(onCtaClick, "onCtaClick");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1864717080);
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
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(message) ? 32 : 16;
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
        int i18 = i12;
        if ((i18 & 1171) == 1170 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            jqavh4 = jqavh2;
            sFMiYa2 = sFMiYaMK94T;
        } else {
            androidx.compose.ui.JQAVH jqavh5 = i17 != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh2;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1864717080, i18, -1, "com.paytm.android.chat.ui.components.message.NonSilentAdminMessage (NonSilentAdminMessage.kt:53)");
            }
            float f13 = 26;
            float f14 = 8;
            androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.layout.Db8eU7XV.uTIfLNK0(jqavh5, fxz8mb.GU39Hcg.qLLw0g(f13), fxz8mb.GU39Hcg.qLLw0g(z10 ? 14 : 8), fxz8mb.GU39Hcg.qLLw0g(f13), fxz8mb.GU39Hcg.qLLw0g(f14)), 0.0f, 1, null);
            float f15 = 1;
            float fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(f15);
            int i19 = Kc.AAnYcst.borderNeutralWeak;
            androidx.compose.ui.JQAVH jqavh6 = jqavh5;
            float f16 = 12;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.GU39Hcg.osx7Pl0E(jqavhOZ7qYn, fQLLw0g, yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(i19, sFMiYaMK94T, 0), sFMiYaMK94T, 0), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f16))), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(f16))), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.backgroundOffsetWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), null, 2, null), "mlp-chat-non-silent-admin-message-container");
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = n1vNRFSd.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, mY3jR2.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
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
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            String strUTIfLNK0 = message.uTIfLNK0();
            sFMiYaMK94T.rJCQt16(-1328895341);
            if (strUTIfLNK0 != null) {
                jqavh3 = jqavh6;
                f11 = f15;
                i13 = i19;
                i14 = 1;
                f10 = f16;
                xbU7b = null;
                f12 = 0.0f;
                androidx.compose.material.HTDmd.aXYSYCVY(strUTIfLNK0, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f14), 0.0f, 0.0f, 13, null), fxz8mb.GU39Hcg.qLLw0g(f16), 0.0f, 2, null), "mlp-chat-non-silent-admin-message-title"), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a()), 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).bsO5Vo(), sFMiYaMK94T, 48, 0, 65016);
                sFMiYaMK94T = sFMiYaMK94T;
            } else {
                f10 = f16;
                xbU7b = null;
                i13 = i19;
                f11 = f15;
                jqavh3 = jqavh6;
                f12 = 0.0f;
                i14 = 1;
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH.MY3jR mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR4, f12, i14, xbU7b), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f14), 2, null), "mlp-chat-non-silent-admin-message-subtitle");
            String strQLLw0g = message.q1ORKN().eszJ2B0a().qLLw0g();
            androidx.compose.ui.text.style.JQAVH.MY3jR mY3jR5 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY;
            androidx.compose.runtime.SFMiYa sFMiYa3 = sFMiYaMK94T;
            androidx.compose.material.HTDmd.aXYSYCVY(strQLLw0g, jqavhEszJ2B0a2, yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(mY3jR5.eszJ2B0a()), 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), sFMiYa3, 48, 0, 65016);
            androidx.compose.runtime.SFMiYa sFMiYa4 = sFMiYa3;
            int i20 = i13;
            androidx.compose.material.LksRT6.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR4, f12, i14, xbU7b), "mlp-chat-non-silent-admin-message-divider"), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(i20, sFMiYa4, 0), sFMiYa4, 0), fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, sFMiYa4, 390, 8);
            List listQLLw0g = message.qLLw0g();
            sFMiYa4.rJCQt16(-1328848179);
            List list = listQLLw0g;
            if (list == null || list.isEmpty()) {
                sFMiYa2 = sFMiYa4;
            } else {
                final C2.XbU7b xbU7b3 = (C2.XbU7b) CollectionsKt.first(listQLLw0g);
                C2.XbU7b xbU7b4 = listQLLw0g.size() > i14 ? (C2.XbU7b) listQLLw0g.get(i14) : xbU7b;
                androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl = androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYa4.gA0EO(Xc.XbU7b.uYRSwDm())).bsO5Vo(), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textPrimaryStrong, sFMiYa4, 0), sFMiYa4, 0), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, mY3jR5.eszJ2B0a(), 0, 0L, null, null, null, 0, 0, null, 16744446, null);
                androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = androidx.compose.foundation.layout.CWlPQz9u.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR4, f12, i14, xbU7b), androidx.compose.foundation.layout.FsJiNjAN.Min);
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR2.q1ORKN(), sFMiYa4, 0);
                int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa4, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYa4.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa4, jqavhEszJ2B0a3);
                Function0 function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
                if (sFMiYa4.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa4.rjljd6i();
                if (sFMiYa4.eImdmIyv()) {
                    sFMiYa4.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYa4.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa4);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
                Function2 function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                sFMiYa4.rJCQt16(2026036985);
                if (xbU7b3 == null || (strAXYSYCVY2 = xbU7b3.aXYSYCVY()) == null || StringsKt.isBlank(strAXYSYCVY2)) {
                    mY3jR = mY3jR4;
                    i15 = 5004770;
                    xbU7b2 = xbU7b4;
                    i16 = i20;
                    c10 = ' ';
                } else {
                    sFMiYa4.rJCQt16(5004770);
                    int i21 = (i18 & 112) == 32 ? i14 : 0;
                    Object objSgXstV = sFMiYa4.sgXstV();
                    if (i21 != 0 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV = new Function0() { // from class: com.paytm.android.chat.ui.components.message.HUwff
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return IDClkQ0.oZ7qYn(onCtaClick, xbU7b3);
                            }
                        };
                        sFMiYa4.z3luKc(objSgXstV);
                    }
                    sFMiYa4.uYRSwDm();
                    String strAXYSYCVY3 = xbU7b3.aXYSYCVY();
                    c10 = ' ';
                    androidx.compose.ui.JQAVH jqavhQ1ORKN = com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, mY3jR4, 1.0f, false, 2, null), fxz8mb.GU39Hcg.qLLw0g(10)), false, null, (Function0) objSgXstV, 3, null);
                    sFMiYa4.rJCQt16(1849434622);
                    Object objSgXstV2 = sFMiYa4.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.components.message.LzHtV
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return IDClkQ0.rjljd6i((androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYa4.z3luKc(objSgXstV2);
                    }
                    sFMiYa4.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a4 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQ1ORKN, false, (Function1) objSgXstV2, i14, xbU7b), "mlp-chat-non-silent-admin-message-cta-1");
                    xbU7b2 = xbU7b4;
                    mY3jR = mY3jR4;
                    i16 = i20;
                    i15 = 5004770;
                    androidx.compose.material.HTDmd.aXYSYCVY(strAXYSYCVY3, jqavhEszJ2B0a4, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3IvfTYNl, sFMiYa4, 0, 0, 65532);
                    sFMiYa4 = sFMiYa4;
                }
                sFMiYa4.uYRSwDm();
                sFMiYa4.rJCQt16(2026060891);
                if (xbU7b2 == null || (strAXYSYCVY = xbU7b2.aXYSYCVY()) == null || StringsKt.isBlank(strAXYSYCVY)) {
                    sFMiYa2 = sFMiYa4;
                } else {
                    sFMiYa4.rJCQt16(i15);
                    boolean z11 = (i18 & 112) == c10;
                    Object objSgXstV3 = sFMiYa4.sgXstV();
                    if (z11 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.components.message.ANa7XE
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return IDClkQ0.zPJpxWz(onCtaClick, xbU7b2);
                            }
                        };
                        sFMiYa4.z3luKc(objSgXstV3);
                    }
                    sFMiYa4.uYRSwDm();
                    long jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(i16, sFMiYa4, 0), sFMiYa4, 0);
                    androidx.compose.ui.JQAVH.MY3jR mY3jR6 = mY3jR;
                    androidx.compose.material.LksRT6.eszJ2B0a(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(androidx.compose.foundation.layout.Wg91SLQ.zDWsfFRp(mY3jR6, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f11)), "mlp-chat-non-silent-admin-message-cta-divider"), jEszJ2B0a, 0.0f, 0.0f, sFMiYa4, 6, 12);
                    String strAXYSYCVY4 = xbU7b2.aXYSYCVY();
                    androidx.compose.ui.JQAVH jqavhQ1ORKN2 = com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, mY3jR6, 1.0f, false, 2, null), fxz8mb.GU39Hcg.qLLw0g(10)), false, null, (Function0) objSgXstV3, 3, null);
                    sFMiYa4.rJCQt16(1849434622);
                    Object objSgXstV4 = sFMiYa4.sgXstV();
                    if (objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.components.message.CpUzy
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return IDClkQ0.qLLw0g((androidx.compose.ui.semantics.XR9Xco) obj);
                            }
                        };
                        sFMiYa4.z3luKc(objSgXstV4);
                    }
                    sFMiYa4.uYRSwDm();
                    sFMiYa2 = sFMiYa4;
                    androidx.compose.material.HTDmd.aXYSYCVY(strAXYSYCVY4, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQ1ORKN2, false, (Function1) objSgXstV4, 1, null), "mlp-chat-non-silent-admin-message-cta-2"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3IvfTYNl, sFMiYa2, 0, 0, 65532);
                }
                sFMiYa2.uYRSwDm();
                sFMiYa2.dUI84();
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh3;
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.IvVqPzQ
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return IDClkQ0.dUI84(jqavh4, message, z10, onCtaClick, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit qLLw0g(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
        return Unit.INSTANCE;
    }

    public static final Unit rjljd6i(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
        return Unit.INSTANCE;
    }

    public static final Unit zPJpxWz(Function1 function1, C2.XbU7b xbU7b) {
        String strEszJ2B0a = xbU7b.eszJ2B0a();
        if (strEszJ2B0a == null) {
            strEszJ2B0a = "";
        }
        function1.invoke(strEszJ2B0a);
        return Unit.INSTANCE;
    }
}
