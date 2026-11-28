package com.paytm.android.chat.ui.components.message;

import com.paytm.android.chat.data.models.messages.ComposeList;
import com.paytm.android.chat.ui.screen.NZ3tK;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.android.chat.utils.ChatMessageState;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class ROakya {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Function3 {
        public final /* synthetic */ androidx.compose.runtime.FjjWA4N gmzPK;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ Function0 vo5p9AUA;

        public MY3jR(String str, Function0 function0, androidx.compose.runtime.FjjWA4N fjjWA4N) {
            this.njNibPNp = str;
            this.vo5p9AUA = function0;
            this.gmzPK = fjjWA4N;
        }

        public final void eszJ2B0a(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-357838274, i10, -1, "com.paytm.android.chat.ui.components.message.ImageMessage.<anonymous>.<anonymous> (ImageMessage.kt:174)");
            }
            HTDmd.aXYSYCVY(null, ROakya.eTQUrp(this.gmzPK), this.njNibPNp, this.vo5p9AUA, sFMiYa, 0, 1);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((androidx.compose.animation.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final androidx.compose.ui.JQAVH bsO5Vo(final fxz8mb.LNd998w lNd998w, final androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.ui.JQAVH conditional) {
        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
        return androidx.compose.ui.layout.AL02fFI.eszJ2B0a(conditional, new Function1() { // from class: com.paytm.android.chat.ui.components.message.DrXCNOo9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ROakya.sMxPLer(lNd998w, fjjWA4N, (androidx.compose.ui.layout.Jg4Z0Io9) obj);
            }
        });
    }

    public static final androidx.compose.ui.JQAVH c1pvtY(Function0 function0, androidx.compose.ui.JQAVH conditional) {
        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
        return androidx.compose.foundation.SFMiYa.osx7Pl0E(conditional, androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a(), null, false, null, null, null, function0, null, new Function0() { // from class: com.paytm.android.chat.ui.components.message.FtRxP0tp
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ROakya.eImdmIyv();
            }
        }, 188, null);
    }

    public static final Unit eImdmIyv() {
        return Unit.INSTANCE;
    }

    public static final float eTQUrp(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((fxz8mb.GU39Hcg) fjjWA4N.getValue()).rJCQt16();
    }

    public static final com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR jAM6dcNA(com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return it2.pwNLHN6(false).pv6OM(250, 250).e13FQ6(true).asrpyB(false).ivfTYNl(B7.AAnYcst.ALL);
    }

    public static final Unit mK94T(androidx.compose.ui.JQAVH jqavh, com.paytm.android.chat.data.models.messages.W7Cnq5.XbU7b xbU7b, boolean z10, String str, Function0 function0, Function0 function1, Function0 function2, Function0 function3, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        n84TFkA9(jqavh, xbU7b, z10, str, function0, function1, function2, function3, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit mTWLV(androidx.compose.ui.semantics.XR9Xco clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.INSTANCE;
    }

    public static final void n84TFkA9(androidx.compose.ui.JQAVH jqavh, final com.paytm.android.chat.data.models.messages.W7Cnq5.XbU7b data, final boolean z10, String str, final Function0 onDownloadClick, final Function0 onFileClick, final Function0 onMessageLongClick, final Function0 removeMessageIdToHighlight, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        int i13;
        float fQLLw0g;
        androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8;
        int i14;
        float fQLLw0g2;
        int i15;
        long jEszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final androidx.compose.ui.JQAVH jqavh3;
        String messageIdToHighLight = str;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(messageIdToHighLight, "messageIdToHighLight");
        Intrinsics.checkNotNullParameter(onDownloadClick, "onDownloadClick");
        Intrinsics.checkNotNullParameter(onFileClick, "onFileClick");
        Intrinsics.checkNotNullParameter(onMessageLongClick, "onMessageLongClick");
        Intrinsics.checkNotNullParameter(removeMessageIdToHighlight, "removeMessageIdToHighlight");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-549062180);
        int i16 = i11 & 1;
        if (i16 != 0) {
            jqavh2 = jqavh;
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            jqavh2 = jqavh;
            i12 = i10 | (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2);
        } else {
            jqavh2 = jqavh;
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(data) ? 32 : 16;
        }
        int i17 = i12;
        if ((i11 & 4) != 0) {
            i17 |= 384;
        } else if ((i10 & 384) == 0) {
            i17 |= sFMiYaMK94T.rtsRj(z10) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i17 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i17 |= sFMiYaMK94T.mTWLV(messageIdToHighLight) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 16) != 0) {
            i17 |= 24576;
        } else if ((i10 & 24576) == 0) {
            i17 |= sFMiYaMK94T.aNB31q(onDownloadClick) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((i11 & 32) != 0) {
            i17 |= 196608;
        } else if ((i10 & 196608) == 0) {
            i17 |= sFMiYaMK94T.aNB31q(onFileClick) ? 131072 : 65536;
        }
        if ((i11 & 64) != 0) {
            i17 |= 1572864;
        } else if ((i10 & 1572864) == 0) {
            i17 |= sFMiYaMK94T.aNB31q(onMessageLongClick) ? 1048576 : 524288;
        }
        if ((128 & i11) != 0) {
            i17 |= 12582912;
        } else if ((i10 & 12582912) == 0) {
            i17 |= sFMiYaMK94T.aNB31q(removeMessageIdToHighlight) ? 8388608 : 4194304;
        }
        int i18 = i17;
        if ((4793491 & i18) == 4793490 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            jqavh3 = jqavh2;
            sFMiYa2 = sFMiYaMK94T;
        } else {
            androidx.compose.ui.JQAVH jqavh4 = i16 != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh2;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-549062180, i18, -1, "com.paytm.android.chat.ui.components.message.ImageMessage (ImageMessage.kt:97)");
            }
            final fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
            float fWsnPLH = lNd998w.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(24));
            float f10 = 8;
            float fWsnPLH2 = lNd998w.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(f10));
            float fWsnPLH3 = lNd998w.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(12));
            if (data.eLbhX59K()) {
                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(50);
                i13 = 16;
            } else {
                i13 = 16;
                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(16);
            }
            if (!data.eLbhX59K()) {
                i13 = 50;
            }
            float fQLLw0g3 = fxz8mb.GU39Hcg.qLLw0g(i13);
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                interfaceC0503RFQ3AA8 = null;
                objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(0)), null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            } else {
                interfaceC0503RFQ3AA8 = null;
            }
            final androidx.compose.runtime.FjjWA4N fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            boolean zAreEqual = Intrinsics.areEqual(messageIdToHighLight, data.zPJpxWz());
            androidx.compose.ui.JQAVH jqavhETQUrp = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh4, 0.0f, 1, interfaceC0503RFQ3AA8), interfaceC0503RFQ3AA8, false, 3, interfaceC0503RFQ3AA8);
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhETQUrp);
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhETQUrp2 = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh4, 0.0f, 1, null), null, false, 3, null);
            boolean z11 = data.uTIfLNK0() != null;
            sFMiYaMK94T.rJCQt16(5004770);
            boolean z12 = (i18 & 3670016) == 1048576;
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z12 || objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.components.message.VaiTyLF
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ROakya.c1pvtY(onMessageLongClick, (androidx.compose.ui.JQAVH) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhVY04b = NZ3tK.vY04b(jqavhETQUrp2, z11, (Function1) objSgXstV2);
            boolean z13 = data.n84TFkA9() || zAreEqual;
            sFMiYaMK94T.rJCQt16(-1633490746);
            boolean zMTWLV = sFMiYaMK94T.mTWLV(lNd998w);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (zMTWLV || objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = new Function1() { // from class: com.paytm.android.chat.ui.components.message.B7egvu
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ROakya.bsO5Vo(lNd998w, fjjWA4N, (androidx.compose.ui.JQAVH) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhVY04b2 = NZ3tK.vY04b(jqavhVY04b, z13, (Function1) objSgXstV3);
            if (z10) {
                fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(f10);
                i14 = 2;
            } else {
                i14 = 2;
                fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(2);
            }
            androidx.compose.ui.JQAVH jqavhUTIfLNK0 = androidx.compose.foundation.layout.Db8eU7XV.uTIfLNK0(jqavhVY04b2, fQLLw0g, fQLLw0g2, fQLLw0g3, fxz8mb.GU39Hcg.qLLw0g(i14));
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), data.eLbhX59K() ? mY3jR2.zPJpxWz() : mY3jR2.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUTIfLNK0);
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
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            String str2 = data.eLbhX59K() ? "mlp-chat-image-message-bubble-sender" : "mlp-chat-image-message-bubble-receiver";
            androidx.compose.ui.JQAVH.MY3jR mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
            boolean zELbhX59K = data.eLbhX59K();
            if (data.eLbhX59K()) {
                sFMiYaMK94T.rJCQt16(535074245);
                i15 = 0;
                jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.sky, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
            } else {
                i15 = 0;
                sFMiYaMK94T.rJCQt16(535080630);
                jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.surface1, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
            }
            androidx.compose.ui.JQAVH jqavh5 = jqavh4;
            long j10 = jEszJ2B0a;
            int i19 = i18 >> 3;
            sFMiYa2 = sFMiYaMK94T;
            uTIfLNK0(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(com.paytm.android.chat.utils.compose.LNd998w.osx7Pl0E(mY3jR4, zELbhX59K, z10, j10, yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, i15), sFMiYaMK94T, i15), fWsnPLH, fWsnPLH2, fWsnPLH3, fxz8mb.GU39Hcg.qLLw0g(1), true), str2), data, z10, onDownloadClick, onFileClick, onMessageLongClick, sFMiYa2, (i18 & 1008) | (i19 & 7168) | (57344 & i19) | (i19 & 458752));
            sFMiYa2.dUI84();
            messageIdToHighLight = str;
            androidx.compose.animation.HicDZW.osx7Pl0E(zAreEqual, null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-357838274, true, new MY3jR(messageIdToHighLight, removeMessageIdToHighlight, fjjWA4N), sFMiYa2, 54), sFMiYa2, 200064, 18);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh3 = jqavh5;
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            final String str3 = messageIdToHighLight;
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.Db8eU7XV
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ROakya.mK94T(jqavh3, data, z10, str3, onDownloadClick, onFileClick, onMessageLongClick, removeMessageIdToHighlight, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void nyeBEo(androidx.compose.runtime.FjjWA4N fjjWA4N, float f10) {
        fjjWA4N.setValue(fxz8mb.GU39Hcg.oZ7qYn(f10));
    }

    public static final Unit oyaOvpOs(androidx.compose.ui.JQAVH jqavh, com.paytm.android.chat.data.models.messages.W7Cnq5.XbU7b xbU7b, boolean z10, Function0 function0, Function0 function1, Function0 function2, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        uTIfLNK0(jqavh, xbU7b, z10, function0, function1, function2, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }

    public static final Unit rJCQt16(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
        return Unit.INSTANCE;
    }

    public static final Unit rtsRj(String it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return Unit.INSTANCE;
    }

    public static final Unit sMxPLer(fxz8mb.LNd998w lNd998w, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.ui.layout.Jg4Z0Io9 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        nyeBEo(fjjWA4N, lNd998w.n84TFkA9(fxz8mb.NUIvmoc.osx7Pl0E(it2.aXYSYCVY())));
        return Unit.INSTANCE;
    }

    public static final void uTIfLNK0(final androidx.compose.ui.JQAVH modifier, final com.paytm.android.chat.data.models.messages.W7Cnq5.XbU7b imageData, final boolean z10, final Function0 onDownloadClick, final Function0 onFileClick, final Function0 onMessageLongClick, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        float f10;
        int i12;
        Object obj;
        androidx.compose.ui.JQAVH.MY3jR mY3jR;
        androidx.compose.runtime.SFMiYa sFMiYa3;
        int i13;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(imageData, "imageData");
        Intrinsics.checkNotNullParameter(onDownloadClick, "onDownloadClick");
        Intrinsics.checkNotNullParameter(onFileClick, "onFileClick");
        Intrinsics.checkNotNullParameter(onMessageLongClick, "onMessageLongClick");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(528394927);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(modifier) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(imageData) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.rtsRj(z10) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onDownloadClick) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i10 & 24576) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onFileClick) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onMessageLongClick) ? 131072 : 65536;
        }
        if ((74899 & i11) == 74898 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(528394927, i11, -1, "com.paytm.android.chat.ui.components.message.ChatImageMessage (ImageMessage.kt:189)");
            }
            C2.HicDZW hicDZWRJCQt16 = imageData.rJCQt16();
            String strAXYSYCVY = hicDZWRJCQt16 != null ? hicDZWRJCQt16.aXYSYCVY() : null;
            C2.HicDZW hicDZWRJCQt17 = imageData.rJCQt16();
            float f11 = 8;
            String str = strAXYSYCVY;
            String strEszJ2B0a = hicDZWRJCQt17 != null ? hicDZWRJCQt17.eszJ2B0a() : null;
            int i14 = i11;
            androidx.compose.ui.JQAVH jqavhSMxPLer = androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(modifier, fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(f11), 2, null), fxz8mb.GU39Hcg.qLLw0g(285));
            boolean z11 = imageData.uTIfLNK0() != null;
            sFMiYaMK94T.rJCQt16(5004770);
            boolean z12 = (i14 & 458752) == 131072;
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (z12 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.message.TPlO3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ROakya.uYRSwDm(onMessageLongClick, (androidx.compose.ui.JQAVH) obj2);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhVY04b = NZ3tK.vY04b(jqavhSMxPLer, z11, (Function1) objSgXstV);
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.XbU7b xbU7bOsx7Pl0E = n1vNRFSd.osx7Pl0E();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(xbU7bOsx7Pl0E, mY3jR2.qLLw0g(), sFMiYaMK94T, 6);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhVY04b);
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
            sFMiYaMK94T.rJCQt16(1011871299);
            if (z10 && str != null && !StringsKt.isBlank(str) && strEszJ2B0a != null && strEszJ2B0a.length() != 0) {
                EfnyevO.aXYSYCVY(o5z56vt6, str, strEszJ2B0a, sFMiYaMK94T, 6);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1011878548);
            if (imageData.oyaOvpOs()) {
                Kuh1mAB7.aXYSYCVY(o5z56vt6, sFMiYaMK94T, 6);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH.MY3jR mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR4, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(9), fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, 0.0f, 12, null), "mlp-chat-image-message-photo-tag");
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR2.rjljd6i(), sFMiYaMK94T, 48);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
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
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            float f12 = 16;
            androidx.compose.material.FsJiNjAN.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.chat_ic_image, sFMiYaMK94T, 0), null, androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(f12)), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0), sFMiYaMK94T, 432, 0);
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(4)), sFMiYa2, 6);
            androidx.compose.material.HTDmd.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_photo_title_text, sFMiYa2, 0), null, yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textNeutralStrong, sFMiYa2, 0), sFMiYa2, 0), com.paytm.android.chat.ui.components.common.W7Cnq5.osx7Pl0E(12, sFMiYa2, 6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).ivfTYNl(), sFMiYa2, 0, 0, 65522);
            sFMiYa2.dUI84();
            androidx.compose.ui.JQAVH jqavhELbhX59K = o5z56vt6.eLbhX59K(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(190)), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, 0.0f, 13, null), mY3jR2.zPJpxWz());
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
            int iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYa2.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhELbhX59K);
            Function0 function0EszJ2B0a3 = mY3jR3.eszJ2B0a();
            if (sFMiYa2.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa2.rjljd6i();
            if (sFMiYa2.eImdmIyv()) {
                sFMiYa2.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYa2.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa2);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR3.dUI84());
            Function2 function2AXYSYCVY3 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            if (imageData.uTIfLNK0() == null) {
                sFMiYa2.rJCQt16(1545595321);
                androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(bv3FS.dUI84(mY3jR4, mY3jR2.ivfTYNl()), 0.0f, 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f11), 7, null), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(10)));
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
                int iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYa2.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhEszJ2B0a2);
                Function0 function0EszJ2B0a4 = mY3jR3.eszJ2B0a();
                if (sFMiYa2.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa2.rjljd6i();
                if (sFMiYa2.eImdmIyv()) {
                    sFMiYa2.rrOpSI(function0EszJ2B0a4);
                } else {
                    sFMiYa2.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a4 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa2);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdOZ7qYn2, mY3jR3.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp4, mY3jR3.dUI84());
                Function2 function2AXYSYCVY4 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a4.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a4.sgXstV(), Integer.valueOf(iEszJ2B0a4))) {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E4, mY3jR3.osx7Pl0E());
                sFMiYa2.rJCQt16(-291526213);
                if (imageData.jAM6dcNA() != null) {
                    com.paytm.utility.imagelib.compose.HicDZW hicDZW = com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a;
                    String strJAM6dcNA = imageData.jAM6dcNA();
                    androidx.compose.ui.layout.Lx1jI lx1jIEszJ2B0a = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eszJ2B0a();
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, 1, null), "mlp-chat-image-message-thumbnail");
                    sFMiYa2.rJCQt16(1849434622);
                    Object objSgXstV2 = sFMiYa2.sgXstV();
                    if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.components.message.Q5YIo
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return ROakya.mTWLV((androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYa2.z3luKc(objSgXstV2);
                    }
                    sFMiYa2.uYRSwDm();
                    i13 = 1849434622;
                    hicDZW.oZ7qYn(strJAM6dcNA, null, null, "", androidx.compose.ui.semantics.VVpVRy.eszJ2B0a(jqavhEszJ2B0a3, (Function1) objSgXstV2), null, null, null, lx1jIEszJ2B0a, 0.0f, null, null, sFMiYa2, 100666368, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY << 6, 3814);
                    sFMiYa3 = sFMiYa2;
                } else {
                    sFMiYa3 = sFMiYa2;
                    i13 = 1849434622;
                }
                sFMiYa3.uYRSwDm();
                androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.foundation.N1vNRFSd.zDWsfFRp(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, 1, null), androidx.compose.ui.graphics.ANa7XE.uTIfLNK0(yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.overlayStrong, sFMiYa3, 0), sFMiYa3, 0), 0.84f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), sFMiYa3, 0);
                if (imageData.mTWLV() == null) {
                    sFMiYa3.rJCQt16(-446246974);
                    androidx.compose.ui.JQAVH jqavhJAM6dcNA = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(bv3FS.dUI84(androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(20)), mY3jR2.ivfTYNl()), fxz8mb.GU39Hcg.qLLw0g(40));
                    float fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(2);
                    int i15 = Kc.AAnYcst.iconUniversalStrong;
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.foundation.GU39Hcg.osx7Pl0E(jqavhJAM6dcNA, fQLLw0g, yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(i15, sFMiYa3, 0), sFMiYa3, 0), r11p5ikb.GU39Hcg.oZ7qYn());
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
                    int iEszJ2B0a5 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa3, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYa3.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa3, jqavhOsx7Pl0E5);
                    Function0 function0EszJ2B0a5 = mY3jR3.eszJ2B0a();
                    if (sFMiYa3.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYa3.rjljd6i();
                    if (sFMiYa3.eImdmIyv()) {
                        sFMiYa3.rrOpSI(function0EszJ2B0a5);
                    } else {
                        sFMiYa3.ivfTYNl();
                    }
                    androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a5 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa3);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, uvR31TdOZ7qYn3, mY3jR3.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, rkdvoZZDWsfFRp5, mY3jR3.dUI84());
                    Function2 function2AXYSYCVY5 = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a5.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a5.sgXstV(), Integer.valueOf(iEszJ2B0a5))) {
                        sFMiYaEszJ2B0a5.z3luKc(Integer.valueOf(iEszJ2B0a5));
                        sFMiYaEszJ2B0a5.eLbhX59K(Integer.valueOf(iEszJ2B0a5), function2AXYSYCVY5);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, jqavhOsx7Pl0E6, mY3jR3.osx7Pl0E());
                    f10 = 0.0f;
                    androidx.compose.ui.JQAVH jqavhQ1ORKN = com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(bv3FS.dUI84(mY3jR4, mY3jR2.ivfTYNl()), fxz8mb.GU39Hcg.qLLw0g(f12)), false, null, onDownloadClick, 3, null);
                    sFMiYa3.rJCQt16(i13);
                    Object objSgXstV3 = sFMiYa3.sgXstV();
                    if (objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                        objSgXstV3 = new Function1() { // from class: com.paytm.android.chat.ui.components.message.CuakH3s9
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return ROakya.rJCQt16((androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYa3.z3luKc(objSgXstV3);
                    }
                    sFMiYa3.uYRSwDm();
                    androidx.compose.runtime.SFMiYa sFMiYa4 = sFMiYa3;
                    androidx.compose.material.FsJiNjAN.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.download, sFMiYa3, 0), yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_download, sFMiYa3, 0), androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhQ1ORKN, false, (Function1) objSgXstV3, 1, null), "mlp-chat-image-message-download-cta"), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(i15, sFMiYa3, 0), sFMiYa3, 0), sFMiYa4, 0, 0);
                    sFMiYa2 = sFMiYa4;
                    sFMiYa2.dUI84();
                    sFMiYa2.uYRSwDm();
                } else {
                    f10 = 0.0f;
                    sFMiYa2 = sFMiYa3;
                    sFMiYa2.rJCQt16(-444974889);
                    androidx.compose.ui.JQAVH jqavhDUI84 = bv3FS.dUI84(mY3jR4, mY3jR2.ivfTYNl());
                    androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn4 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
                    int iEszJ2B0a6 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYa2.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhDUI84);
                    Function0 function0EszJ2B0a6 = mY3jR3.eszJ2B0a();
                    if (sFMiYa2.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYa2.rjljd6i();
                    if (sFMiYa2.eImdmIyv()) {
                        sFMiYa2.rrOpSI(function0EszJ2B0a6);
                    } else {
                        sFMiYa2.ivfTYNl();
                    }
                    androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a6 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa2);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a6, uvR31TdOZ7qYn4, mY3jR3.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a6, rkdvoZZDWsfFRp6, mY3jR3.dUI84());
                    Function2 function2AXYSYCVY6 = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a6.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a6.sgXstV(), Integer.valueOf(iEszJ2B0a6))) {
                        sFMiYaEszJ2B0a6.z3luKc(Integer.valueOf(iEszJ2B0a6));
                        sFMiYaEszJ2B0a6.eLbhX59K(Integer.valueOf(iEszJ2B0a6), function2AXYSYCVY6);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a6, jqavhOsx7Pl0E7, mY3jR3.osx7Pl0E());
                    androidx.compose.material.TPlO3.eszJ2B0a(((Number) androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(imageData.mTWLV().intValue() / 100.0f, androidx.compose.material.Db8eU7XV.eszJ2B0a.eszJ2B0a(), 0.0f, null, null, sFMiYa2, 0, 28).getValue()).floatValue(), androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(36)), "mlp-chat-image-message-download-progress-indicator"), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYa2, 0), sFMiYa2, 0), fxz8mb.GU39Hcg.qLLw0g(2), 0L, 0, sFMiYa2, 3120, 48);
                    androidx.compose.material.HTDmd.aXYSYCVY(imageData.mTWLV() + Ac.RFQ3AA8.GTM_LABEL_PERCENTAGE, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(bv3FS.dUI84(mY3jR4, mY3jR2.ivfTYNl()), "mlp-chat-image-message-download-progress-text"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, new androidx.compose.ui.text.ZTkvew3(Yc.XbU7b.eszJ2B0a.ivfTYNl(com.paytm.android.chat.Gyx10a.textNoticeStrong, null, sFMiYa2, Yc.XbU7b.aXYSYCVY << 6, 2), com.paytm.android.chat.ui.components.common.W7Cnq5.osx7Pl0E(8, sFMiYa2, 6), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null), sFMiYa2, 0, 0, 65532);
                    sFMiYa2.dUI84();
                    sFMiYa2.uYRSwDm();
                }
                sFMiYa2.dUI84();
                sFMiYa2.uYRSwDm();
                mY3jR = mY3jR4;
                i12 = i13;
                obj = null;
            } else {
                f10 = 0.0f;
                i12 = 1849434622;
                sFMiYa2.rJCQt16(1549736022);
                com.paytm.utility.imagelib.compose.HicDZW hicDZW2 = com.paytm.utility.imagelib.compose.HicDZW.eszJ2B0a;
                String strUTIfLNK0 = imageData.uTIfLNK0();
                String strAXYSYCVY2 = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_downloaded_image, sFMiYa2, 0);
                androidx.compose.ui.layout.Lx1jI lx1jIEszJ2B0a2 = androidx.compose.ui.layout.Lx1jI.eszJ2B0a.eszJ2B0a();
                obj = null;
                androidx.compose.ui.JQAVH jqavhEszJ2B0a4 = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f11), 7, null), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(10)));
                sFMiYa2.rJCQt16(1849434622);
                Object objSgXstV4 = sFMiYa2.sgXstV();
                androidx.compose.runtime.SFMiYa.MY3jR mY3jR5 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV4 == mY3jR5.eszJ2B0a()) {
                    objSgXstV4 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                    sFMiYa2.z3luKc(objSgXstV4);
                }
                androidx.compose.foundation.interaction.VVpVRy vVpVRy = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV4;
                sFMiYa2.uYRSwDm();
                mY3jR = mY3jR4;
                androidx.compose.ui.JQAVH jqavhEszJ2B0a5 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.SFMiYa.osx7Pl0E(jqavhEszJ2B0a4, vVpVRy, null, false, null, null, null, onMessageLongClick, null, onFileClick, 188, null), "mlp-chat-image-message-downloaded-image");
                sFMiYa2.rJCQt16(1849434622);
                Object objSgXstV5 = sFMiYa2.sgXstV();
                if (objSgXstV5 == mY3jR5.eszJ2B0a()) {
                    objSgXstV5 = new Function1() { // from class: com.paytm.android.chat.ui.components.message.IJQvNt
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ROakya.jAM6dcNA((com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV5);
                }
                sFMiYa2.uYRSwDm();
                hicDZW2.oZ7qYn(strUTIfLNK0, null, (Function1) objSgXstV5, strAXYSYCVY2, jqavhEszJ2B0a5, null, null, null, lx1jIEszJ2B0a2, 0.0f, null, null, sFMiYa2, 100663680, com.paytm.utility.imagelib.compose.HicDZW.aXYSYCVY << 6, 3810);
                sFMiYa2.uYRSwDm();
            }
            sFMiYa2.dUI84();
            androidx.compose.ui.text.LNd998w lNd998wEszJ2B0a = imageData.uYRSwDm().eszJ2B0a();
            if (StringsKt.isBlank(lNd998wEszJ2B0a.qLLw0g())) {
                sFMiYa2.rJCQt16(1310654492);
                JmXmcSi.uYRSwDm(o5z56vt6.eLbhX59K(mY3jR, mY3jR2.zPJpxWz()), imageData.rtsRj(), imageData.yxejkub(), imageData.eLbhX59K(), false, 0L, sFMiYa2, 0, 48);
                sFMiYa2.uYRSwDm();
            } else {
                sFMiYa2.rJCQt16(1310161995);
                C2.RFQ3AA8 rfq3aa8 = new C2.RFQ3AA8(lNd998wEszJ2B0a, ComposeList.INSTANCE.eszJ2B0a(CollectionsKt.emptyList()));
                ChatMessageState chatMessageStateYxejkub = imageData.yxejkub();
                boolean zELbhX59K = imageData.eLbhX59K();
                String strRtsRj = imageData.rtsRj();
                androidx.compose.ui.JQAVH jqavhEszJ2B0a6 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(o5z56vt6.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, f10, 1, obj), mY3jR2.zPJpxWz()), "mlp-chat-image-message-quoted-text");
                sFMiYa2.rJCQt16(i12);
                Object objSgXstV6 = sFMiYa2.sgXstV();
                if (objSgXstV6 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV6 = new Function1() { // from class: com.paytm.android.chat.ui.components.message.D4KLUvX
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ROakya.rtsRj((String) obj2);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV6);
                }
                sFMiYa2.uYRSwDm();
                JmXmcSi.oZ7qYn(jqavhEszJ2B0a6, rfq3aa8, strRtsRj, chatMessageStateYxejkub, zELbhX59K, 0, false, 0, (Function1) objSgXstV6, sFMiYa2, 100663296, 224);
                sFMiYa2.uYRSwDm();
            }
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.KpPYc30
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return ROakya.oyaOvpOs(modifier, imageData, z10, onDownloadClick, onFileClick, onMessageLongClick, i10, (androidx.compose.runtime.SFMiYa) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    public static final androidx.compose.ui.JQAVH uYRSwDm(Function0 function0, androidx.compose.ui.JQAVH conditional) {
        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
        return androidx.compose.foundation.SFMiYa.osx7Pl0E(conditional, androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a(), null, false, null, null, null, function0, null, new Function0() { // from class: com.paytm.android.chat.ui.components.message.PNhZ1c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ROakya.yxejkub();
            }
        }, 188, null);
    }

    public static final Unit yxejkub() {
        return Unit.INSTANCE;
    }
}
