package com.paytm.android.chat.ui.components.message;

import com.paytm.android.chat.ui.screen.NZ3tK;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.network.utils.RedirectTrail;
import easypay.manager.Constants;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class BgOcqi {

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
                androidx.compose.runtime.Gyx10a.rrOpSI(9027639, i10, -1, "com.paytm.android.chat.ui.components.message.FileMessage.<anonymous>.<anonymous> (FileMessage.kt:232)");
            }
            HTDmd.aXYSYCVY(null, BgOcqi.qLLw0g(this.gmzPK), this.njNibPNp, this.vo5p9AUA, sFMiYa, 0, 1);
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

    public static final Unit dUI84() {
        return Unit.INSTANCE;
    }

    public static final androidx.compose.ui.JQAVH oZ7qYn(final fxz8mb.LNd998w lNd998w, final androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.ui.JQAVH conditional) {
        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
        return androidx.compose.ui.layout.AL02fFI.eszJ2B0a(conditional, new Function1() { // from class: com.paytm.android.chat.ui.components.message.CWlPQz9u
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BgOcqi.rjljd6i(lNd998w, fjjWA4N, (androidx.compose.ui.layout.Jg4Z0Io9) obj);
            }
        });
    }

    public static final void osx7Pl0E(final androidx.compose.ui.JQAVH modifier, final com.paytm.android.chat.data.models.messages.W7Cnq5.LNd998w fileMessageData, final String messageIdToHighlight, final boolean z10, final Function0 onClick, final Function0 onMessageLongClick, Function0 removeMessageId, androidx.compose.runtime.SFMiYa sFMiYa, final int i10) {
        int i11;
        int i12;
        float fQLLw0g;
        long jEszJ2B0a;
        long jEszJ2B0a2;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final Function0 function0;
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(fileMessageData, "fileMessageData");
        Intrinsics.checkNotNullParameter(messageIdToHighlight, "messageIdToHighlight");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        Intrinsics.checkNotNullParameter(onMessageLongClick, "onMessageLongClick");
        Intrinsics.checkNotNullParameter(removeMessageId, "removeMessageId");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1739689945);
        if ((i10 & 6) == 0) {
            i11 = (sFMiYaMK94T.mTWLV(modifier) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(fileMessageData) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= sFMiYaMK94T.mTWLV(messageIdToHighlight) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= sFMiYaMK94T.rtsRj(z10) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i10 & 24576) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onClick) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((196608 & i10) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(onMessageLongClick) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i11 |= sFMiYaMK94T.aNB31q(removeMessageId) ? 1048576 : 524288;
        }
        if ((599187 & i11) == 599186 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            function0 = removeMessageId;
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1739689945, i11, -1, "com.paytm.android.chat.ui.components.message.FileMessage (FileMessage.kt:62)");
            }
            final fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
            float fWsnPLH = lNd998w.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(24));
            float f10 = 8;
            float fWsnPLH2 = lNd998w.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(f10));
            float fWsnPLH3 = lNd998w.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(12));
            float fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(fileMessageData.eLbhX59K() ? 80 : 16);
            float fQLLw0g3 = fxz8mb.GU39Hcg.qLLw0g(fileMessageData.eLbhX59K() ? 16 : 80);
            int iBsO5Vo = AppUtilKt.bsO5Vo(fileMessageData.q1ORKN().eszJ2B0a());
            String strIvfTYNl = com.paytm.android.chat.utils.XR9Xco.ivfTYNl(fileMessageData.q1ORKN().eLbhX59K());
            C2.HicDZW hicDZWYxejkub = fileMessageData.yxejkub();
            String strAXYSYCVY = hicDZWYxejkub != null ? hicDZWYxejkub.aXYSYCVY() : null;
            C2.HicDZW hicDZWYxejkub2 = fileMessageData.yxejkub();
            String strEszJ2B0a = hicDZWYxejkub2 != null ? hicDZWYxejkub2.eszJ2B0a() : null;
            boolean zAreEqual = Intrinsics.areEqual(messageIdToHighlight, fileMessageData.zPJpxWz());
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            int i13 = i11;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(0)), null, 2, null);
                sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl);
                objSgXstV = fjjWA4NIvfTYNl;
            }
            final androidx.compose.runtime.FjjWA4N fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(5004770);
            boolean z11 = (i13 & 458752) == 131072;
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (z11 || objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new Function0() { // from class: com.paytm.android.chat.ui.components.message.UvR31Td
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BgOcqi.uTIfLNK0(onMessageLongClick);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            Function0 function1 = (Function0) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            String str = strAXYSYCVY;
            androidx.compose.ui.JQAVH jqavhETQUrp = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(modifier, 0.0f, 1, null), null, false, 3, null);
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
            androidx.compose.ui.JQAVH jqavhETQUrp2 = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(modifier, 0.0f, 1, null), null, false, 3, null);
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            androidx.compose.foundation.interaction.VVpVRy vVpVRy = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV3;
            sFMiYaMK94T.uYRSwDm();
            int i14 = com.paytm.android.chat.LksRT6.chat_a11y_more_options;
            String strAXYSYCVY2 = yse280u.JQAVH.aXYSYCVY(i14, sFMiYaMK94T, 0);
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = new Function0() { // from class: com.paytm.android.chat.ui.components.message.O0DWnU
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return BgOcqi.dUI84();
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.foundation.SFMiYa.osx7Pl0E(jqavhETQUrp2, vVpVRy, null, false, null, null, strAXYSYCVY2, function1, null, (Function0) objSgXstV4, Constants.ACTION_DELAY_PASSWORD_FOUND, null);
            boolean z12 = fileMessageData.jAM6dcNA() || zAreEqual;
            sFMiYaMK94T.rJCQt16(-1633490746);
            boolean zMTWLV = sFMiYaMK94T.mTWLV(lNd998w);
            Object objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (zMTWLV || objSgXstV5 == mY3jR.eszJ2B0a()) {
                objSgXstV5 = new Function1() { // from class: com.paytm.android.chat.ui.components.message.QLaNltKD
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return BgOcqi.oZ7qYn(lNd998w, fjjWA4N, (androidx.compose.ui.JQAVH) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhVY04b = NZ3tK.vY04b(jqavhOsx7Pl0E2, z12, (Function1) objSgXstV5);
            if (z10) {
                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(f10);
                i12 = 2;
            } else {
                i12 = 2;
                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(2);
            }
            androidx.compose.ui.JQAVH jqavhUTIfLNK0 = androidx.compose.foundation.layout.Db8eU7XV.uTIfLNK0(jqavhVY04b, fQLLw0g2, fQLLw0g, fQLLw0g3, fxz8mb.GU39Hcg.qLLw0g(i12));
            androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstZPJpxWz = fileMessageData.eLbhX59K() ? mY3jR2.zPJpxWz() : mY3jR2.qLLw0g();
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), aAnYcstZPJpxWz, sFMiYaMK94T, 0);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUTIfLNK0);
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E3, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH.MY3jR mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.foundation.layout.CWlPQz9u.aXYSYCVY(mY3jR4, androidx.compose.foundation.layout.FsJiNjAN.Min);
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV6 = sFMiYaMK94T.sgXstV();
            if (objSgXstV6 == mY3jR.eszJ2B0a()) {
                objSgXstV6 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                sFMiYaMK94T.z3luKc(objSgXstV6);
            }
            sFMiYaMK94T.uYRSwDm();
            String str2 = strEszJ2B0a;
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.foundation.SFMiYa.osx7Pl0E(jqavhAXYSYCVY, (androidx.compose.foundation.interaction.VVpVRy) objSgXstV6, null, false, yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_open_file, sFMiYaMK94T, 0), null, yse280u.JQAVH.aXYSYCVY(i14, sFMiYaMK94T, 0), function1, null, onClick, 148, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR2.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOsx7Pl0E4);
            Function0 function0EszJ2B0a3 = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdEszJ2B0a2, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR3.dUI84());
            Function2 function2AXYSYCVY3 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E5, mY3jR3.osx7Pl0E());
            String str3 = fileMessageData.eLbhX59K() ? "mlp-chat-file-message-sender" : "mlp-chat-file-message-receiver";
            androidx.compose.ui.JQAVH jqavhEImdmIyv = androidx.compose.foundation.layout.Wg91SLQ.eImdmIyv(androidx.compose.foundation.layout.CWlPQz9u.aXYSYCVY(mY3jR4, androidx.compose.foundation.layout.FsJiNjAN.Max), fxz8mb.GU39Hcg.qLLw0g(231), 0.0f, 2, null);
            String str4 = str3;
            boolean zELbhX59K = fileMessageData.eLbhX59K();
            if (fileMessageData.eLbhX59K()) {
                sFMiYaMK94T.rJCQt16(-1164948023);
                jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.sky, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(-1164941878);
                jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.surface2, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
            }
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(com.paytm.android.chat.utils.compose.LNd998w.osx7Pl0E(jqavhEImdmIyv, zELbhX59K, z10, jEszJ2B0a, yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), fWsnPLH, fWsnPLH2, fWsnPLH3, fxz8mb.GU39Hcg.qLLw0g(1), (256 & 256) != 0 ? false : false), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10), 2, null), str4);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR2.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
            Function0 function0EszJ2B0a4 = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a4 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdEszJ2B0a3, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp4, mY3jR3.dUI84());
            Function2 function2AXYSYCVY4 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a4.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a4.sgXstV(), Integer.valueOf(iEszJ2B0a4))) {
                sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E6, mY3jR3.osx7Pl0E());
            sFMiYaMK94T.rJCQt16(158466862);
            if (fileMessageData.rJCQt16()) {
                Kuh1mAB7.aXYSYCVY(o5z56vt6, sFMiYaMK94T, 6);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(158472303);
            if (z10 && str != null && !StringsKt.isBlank(str) && str2 != null && str2.length() != 0) {
                EfnyevO.aXYSYCVY(o5z56vt6, str, str2, sFMiYaMK94T, 6);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhELbhX59K = o5z56vt6.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR4, 0.0f, 1, null), null, false, 3, null), mY3jR2.qLLw0g());
            float f11 = 10;
            androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(jqavhELbhX59K, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, 0.0f, 13, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR2.q1ORKN(), sFMiYaMK94T, 0);
            int iEszJ2B0a5 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm);
            Function0 function0EszJ2B0a5 = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a5);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a5 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, rkdvoZZDWsfFRp5, mY3jR3.dUI84());
            Function2 function2AXYSYCVY5 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a5.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a5.sgXstV(), Integer.valueOf(iEszJ2B0a5))) {
                sFMiYaEszJ2B0a5.z3luKc(Integer.valueOf(iEszJ2B0a5));
                sFMiYaEszJ2B0a5.eLbhX59K(Integer.valueOf(iEszJ2B0a5), function2AXYSYCVY5);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, jqavhOsx7Pl0E7, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(iBsO5Vo, sFMiYaMK94T, 0), yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_file_attachment, sFMiYaMK94T, 0), androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(29), fxz8mb.GU39Hcg.qLLw0g(35)), "mlp-chat-file-message-icon"), null, null, 0.0f, null, sFMiYaMK94T, 384, 120);
            androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(mY3jR4, null, false, 3, null), 0.0f, 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a4 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR2.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a6 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E8 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn);
            Function0 function0EszJ2B0a6 = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a6);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a6 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a6, uvR31TdEszJ2B0a4, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a6, rkdvoZZDWsfFRp6, mY3jR3.dUI84());
            Function2 function2AXYSYCVY6 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a6.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a6.sgXstV(), Integer.valueOf(iEszJ2B0a6))) {
                sFMiYaEszJ2B0a6.z3luKc(Integer.valueOf(iEszJ2B0a6));
                sFMiYaEszJ2B0a6.eLbhX59K(Integer.valueOf(iEszJ2B0a6), function2AXYSYCVY6);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a6, jqavhOsx7Pl0E8, mY3jR3.osx7Pl0E());
            androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, 0.0f, 0.0f, 14, null), "mlp-chat-file-message-file-name");
            String strEszJ2B0a2 = fileMessageData.q1ORKN().eszJ2B0a();
            int iAXYSYCVY = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY();
            androidx.compose.ui.text.ZTkvew3 zTkvew3GA0EO = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).gA0EO();
            if (fileMessageData.eLbhX59K()) {
                sFMiYaMK94T.rJCQt16(1248759607);
                jEszJ2B0a2 = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(1248766691);
                jEszJ2B0a2 = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textNeutralStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
            }
            androidx.compose.material.HTDmd.aXYSYCVY(strEszJ2B0a2, jqavhEszJ2B0a2, jEszJ2B0a2, 0L, null, null, null, 0L, null, null, 0L, iAXYSYCVY, false, 1, 0, null, zTkvew3GA0EO, sFMiYaMK94T, 48, 3120, 55288);
            androidx.compose.ui.JQAVH jqavhETQUrp3 = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR4, 0.0f, 1, null), null, false, 3, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.ivfTYNl(), mY3jR2.q1ORKN(), sFMiYaMK94T, 6);
            int iEszJ2B0a7 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E9 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhETQUrp3);
            Function0 function0EszJ2B0a7 = mY3jR3.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a7);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a7 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a7, uvR31TdAXYSYCVY2, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a7, rkdvoZZDWsfFRp7, mY3jR3.dUI84());
            Function2 function2AXYSYCVY7 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a7.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a7.sgXstV(), Integer.valueOf(iEszJ2B0a7))) {
                sFMiYaEszJ2B0a7.z3luKc(Integer.valueOf(iEszJ2B0a7));
                sFMiYaEszJ2B0a7.eLbhX59K(Integer.valueOf(iEszJ2B0a7), function2AXYSYCVY7);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a7, jqavhOsx7Pl0E9, mY3jR3.osx7Pl0E());
            androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, 0.0f, 0.0f, 14, null), "mlp-chat-file-message-file-size");
            Intrinsics.checkNotNull(strIvfTYNl);
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.material.HTDmd.aXYSYCVY(strIvfTYNl, jqavhEszJ2B0a3, yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textNeutralMedium, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), sFMiYa2, 48, 0, 65528);
            JmXmcSi.uYRSwDm(null, fileMessageData.mTWLV(), fileMessageData.uYRSwDm(), fileMessageData.eLbhX59K(), false, 0L, sFMiYa2, 0, 49);
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            function0 = removeMessageId;
            androidx.compose.animation.HicDZW.osx7Pl0E(zAreEqual, null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(9027639, true, new MY3jR(messageIdToHighlight, function0, fjjWA4N), sFMiYa2, 54), sFMiYa2, 200064, 18);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.YcaGN
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return BgOcqi.zPJpxWz(modifier, fileMessageData, messageIdToHighlight, z10, onClick, onMessageLongClick, function0, i10, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void q1ORKN(androidx.compose.runtime.FjjWA4N fjjWA4N, float f10) {
        fjjWA4N.setValue(fxz8mb.GU39Hcg.oZ7qYn(f10));
    }

    public static final float qLLw0g(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((fxz8mb.GU39Hcg) fjjWA4N.getValue()).rJCQt16();
    }

    public static final Unit rjljd6i(fxz8mb.LNd998w lNd998w, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.ui.layout.Jg4Z0Io9 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        q1ORKN(fjjWA4N, lNd998w.n84TFkA9(fxz8mb.NUIvmoc.osx7Pl0E(it2.aXYSYCVY())));
        return Unit.INSTANCE;
    }

    public static final Unit uTIfLNK0(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit zPJpxWz(androidx.compose.ui.JQAVH jqavh, com.paytm.android.chat.data.models.messages.W7Cnq5.LNd998w lNd998w, String str, boolean z10, Function0 function0, Function0 function1, Function0 function2, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        osx7Pl0E(jqavh, lNd998w, str, z10, function0, function1, function2, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1));
        return Unit.INSTANCE;
    }
}
