package com.paytm.android.chat.ui.components.message;

import com.paytm.android.chat.ui.screen.NZ3tK;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.network.utils.RedirectTrail;
import easypay.manager.Constants;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class Bv3FS {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements com.paytm.android.chat.services.HicDZW {
        public final /* synthetic */ androidx.compose.runtime.FjjWA4N aXYSYCVY;
        public final /* synthetic */ androidx.compose.runtime.FjjWA4N eLbhX59K;
        public final /* synthetic */ androidx.compose.runtime.FjjWA4N eszJ2B0a;

        public AAnYcst(androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.runtime.FjjWA4N fjjWA4N2, androidx.compose.runtime.FjjWA4N fjjWA4N3) {
            this.eszJ2B0a = fjjWA4N;
            this.aXYSYCVY = fjjWA4N2;
            this.eLbhX59K = fjjWA4N3;
        }

        @Override // com.paytm.android.chat.services.HicDZW
        public Object aXYSYCVY(String str, int i10, int i11, boolean z10, Continuation continuation) {
            Bv3FS.n84TFkA9(this.eszJ2B0a, true);
            Bv3FS.qLLw0g(this.aXYSYCVY, i10);
            if (1 <= i10 && i10 <= i11) {
                Bv3FS.rjljd6i(this.eLbhX59K, (float) (((double) i10) / ((double) i11)));
            }
            return Unit.INSTANCE;
        }

        @Override // com.paytm.android.chat.services.HicDZW
        public Object eszJ2B0a(String str, Continuation continuation) {
            Bv3FS.n84TFkA9(this.eszJ2B0a, false);
            Bv3FS.rjljd6i(this.eLbhX59K, 0.0f);
            Bv3FS.qLLw0g(this.aXYSYCVY, 0);
            return Unit.INSTANCE;
        }
    }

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
                androidx.compose.runtime.Gyx10a.rrOpSI(1525455786, i10, -1, "com.paytm.android.chat.ui.components.message.AudioMessage.<anonymous>.<anonymous> (AudioMessage.kt:260)");
            }
            HTDmd.aXYSYCVY(null, Bv3FS.jAM6dcNA(this.gmzPK), this.njNibPNp, this.vo5p9AUA, sFMiYa, 0, 1);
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

    public static final void dUI84(androidx.compose.ui.JQAVH jqavh, final com.paytm.android.chat.data.models.messages.W7Cnq5.AAnYcst audioMsgData, String messageIdToHighLight, final Function0 onPauseBtnClick, final boolean z10, final Function1 onPlayBtnClick, final Function0 onMessageLongClick, Function0 removeUniqueId, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        int i13;
        long jEszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        int i14;
        long jEszJ2B0a2;
        long jEszJ2B0a3;
        String str;
        final Function0 function0;
        String str2;
        Intrinsics.checkNotNullParameter(audioMsgData, "audioMsgData");
        Intrinsics.checkNotNullParameter(messageIdToHighLight, "messageIdToHighLight");
        Intrinsics.checkNotNullParameter(onPauseBtnClick, "onPauseBtnClick");
        Intrinsics.checkNotNullParameter(onPlayBtnClick, "onPlayBtnClick");
        Intrinsics.checkNotNullParameter(onMessageLongClick, "onMessageLongClick");
        Intrinsics.checkNotNullParameter(removeUniqueId, "removeUniqueId");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1334231880);
        int i15 = i11 & 1;
        if (i15 != 0) {
            jqavh2 = jqavh;
            i13 = i10 | 6;
            i12 = 32;
        } else {
            jqavh2 = jqavh;
            if ((i10 & 6) == 0) {
                i12 = 32;
                i13 = i10 | (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2);
            } else {
                i12 = 32;
                i13 = i10;
            }
        }
        if ((i11 & 2) != 0) {
            i13 |= 48;
        } else if ((i10 & 48) == 0) {
            i13 |= sFMiYaMK94T.mTWLV(audioMsgData) ? i12 : 16;
        }
        int i16 = i13;
        if ((i11 & 4) != 0) {
            i16 |= 384;
        } else if ((i10 & 384) == 0) {
            i16 |= sFMiYaMK94T.mTWLV(messageIdToHighLight) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i16 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i16 |= sFMiYaMK94T.aNB31q(onPauseBtnClick) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 16) != 0) {
            i16 |= 24576;
        } else if ((i10 & 24576) == 0) {
            i16 |= sFMiYaMK94T.rtsRj(z10) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((i11 & 32) != 0) {
            i16 |= 196608;
        } else if ((i10 & 196608) == 0) {
            i16 |= sFMiYaMK94T.aNB31q(onPlayBtnClick) ? 131072 : 65536;
        }
        if ((i11 & 64) != 0) {
            i16 |= 1572864;
        } else if ((i10 & 1572864) == 0) {
            i16 |= sFMiYaMK94T.aNB31q(onMessageLongClick) ? 1048576 : 524288;
        }
        if ((i11 & 128) != 0) {
            i16 |= 12582912;
        } else if ((i10 & 12582912) == 0) {
            i16 |= sFMiYaMK94T.aNB31q(removeUniqueId) ? 8388608 : 4194304;
        }
        int i17 = i16;
        if ((4793491 & i17) == 4793490 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            function0 = removeUniqueId;
            str = messageIdToHighLight;
            sFMiYa2 = sFMiYaMK94T;
        } else {
            androidx.compose.ui.JQAVH jqavh3 = i15 != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh2;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1334231880, i17, -1, "com.paytm.android.chat.ui.components.message.AudioMessage (AudioMessage.kt:61)");
            }
            final fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
            float fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(audioMsgData.eLbhX59K() ? 80 : 16);
            float fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(audioMsgData.eLbhX59K() ? 16 : 80);
            float fWsnPLH = lNd998w.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(24));
            float f10 = 8;
            float fWsnPLH2 = lNd998w.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(f10));
            float fWsnPLH3 = lNd998w.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(12));
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(0)), null, 2, null);
                sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl);
                objSgXstV = fjjWA4NIvfTYNl;
            }
            final androidx.compose.runtime.FjjWA4N fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl2);
                objSgXstV2 = fjjWA4NIvfTYNl2;
            }
            final androidx.compose.runtime.FjjWA4N fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl3 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Float.valueOf(0.0f), null, 2, null);
                sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl3);
                objSgXstV3 = fjjWA4NIvfTYNl3;
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N3 = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(0, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            androidx.compose.runtime.FjjWA4N fjjWA4N4 = (androidx.compose.runtime.FjjWA4N) objSgXstV4;
            sFMiYaMK94T.uYRSwDm();
            C2.HicDZW hicDZWUYRSwDm = audioMsgData.uYRSwDm();
            String strAXYSYCVY = hicDZWUYRSwDm != null ? hicDZWUYRSwDm.aXYSYCVY() : null;
            C2.HicDZW hicDZWUYRSwDm2 = audioMsgData.uYRSwDm();
            String strEszJ2B0a = hicDZWUYRSwDm2 != null ? hicDZWUYRSwDm2.eszJ2B0a() : null;
            String str3 = strAXYSYCVY;
            final AAnYcst aAnYcst = new AAnYcst(fjjWA4N2, fjjWA4N4, fjjWA4N3);
            boolean zAreEqual = Intrinsics.areEqual(messageIdToHighLight, audioMsgData.zPJpxWz());
            androidx.compose.ui.JQAVH jqavhETQUrp = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), null, false, 3, null);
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
            androidx.compose.ui.JQAVH jqavhETQUrp2 = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), null, false, 3, null);
            boolean z11 = audioMsgData.rJCQt16() || zAreEqual;
            sFMiYaMK94T.rJCQt16(-1633490746);
            boolean zMTWLV = sFMiYaMK94T.mTWLV(lNd998w);
            Object objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (zMTWLV || objSgXstV5 == mY3jR.eszJ2B0a()) {
                objSgXstV5 = new Function1() { // from class: com.paytm.android.chat.ui.components.message.W7Cnq5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Bv3FS.q1ORKN(lNd998w, fjjWA4N, (androidx.compose.ui.JQAVH) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhVY04b = NZ3tK.vY04b(jqavhETQUrp2, z11, (Function1) objSgXstV5);
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV6 = sFMiYaMK94T.sgXstV();
            if (objSgXstV6 == mY3jR.eszJ2B0a()) {
                objSgXstV6 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                sFMiYaMK94T.z3luKc(objSgXstV6);
            }
            androidx.compose.foundation.interaction.VVpVRy vVpVRy = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV6;
            sFMiYaMK94T.uYRSwDm();
            String strAXYSYCVY2 = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_more_options, sFMiYaMK94T, 0);
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV7 = sFMiYaMK94T.sgXstV();
            if (objSgXstV7 == mY3jR.eszJ2B0a()) {
                objSgXstV7 = new Function0() { // from class: com.paytm.android.chat.ui.components.message.GU39Hcg
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Bv3FS.uYRSwDm();
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV7);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavh4 = jqavh3;
            androidx.compose.ui.JQAVH jqavhUTIfLNK0 = androidx.compose.foundation.layout.Db8eU7XV.uTIfLNK0(androidx.compose.foundation.SFMiYa.osx7Pl0E(jqavhVY04b, vVpVRy, null, false, null, null, strAXYSYCVY2, onMessageLongClick, null, (Function0) objSgXstV7, Constants.ACTION_DELAY_PASSWORD_FOUND, null), fQLLw0g, z10 ? fxz8mb.GU39Hcg.qLLw0g(f10) : fxz8mb.GU39Hcg.qLLw0g(2), fQLLw0g2, fxz8mb.GU39Hcg.qLLw0g(2));
            androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstZPJpxWz = audioMsgData.eLbhX59K() ? mY3jR2.zPJpxWz() : mY3jR2.qLLw0g();
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), aAnYcstZPJpxWz, sFMiYaMK94T, 0);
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
            String str4 = audioMsgData.eLbhX59K() ? "mlp-chat-audio-message-sender" : "mlp-chat-audio-message-receiver";
            androidx.compose.ui.JQAVH.MY3jR mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
            String str5 = str4;
            boolean zELbhX59K = audioMsgData.eLbhX59K();
            if (audioMsgData.eLbhX59K()) {
                sFMiYaMK94T.rJCQt16(-2095533983);
                jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.sky, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
            } else {
                sFMiYaMK94T.rJCQt16(-2095528094);
                jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.surface1, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
                sFMiYaMK94T.uYRSwDm();
            }
            long jEszJ2B0a4 = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.borderOffset2Strong, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
            float f11 = 1;
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(com.paytm.android.chat.utils.compose.LNd998w.osx7Pl0E(mY3jR4, zELbhX59K, z10, jEszJ2B0a, jEszJ2B0a4, fWsnPLH, fWsnPLH2, fWsnPLH3, fxz8mb.GU39Hcg.qLLw0g(f11), (256 & 256) != 0 ? false : false), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10), 2, null), str5);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR2.qLLw0g(), sFMiYa2, 0);
            int iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYa2.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhEszJ2B0a);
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdEszJ2B0a2, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR3.dUI84());
            Function2 function2AXYSYCVY3 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR3.osx7Pl0E());
            sFMiYa2.rJCQt16(977856312);
            if (audioMsgData.mTWLV()) {
                i14 = 6;
                Kuh1mAB7.aXYSYCVY(o5z56vt6, sFMiYa2, 6);
            } else {
                i14 = 6;
            }
            sFMiYa2.uYRSwDm();
            sFMiYa2.rJCQt16(977861140);
            if (z10 && str3 != null && !StringsKt.isBlank(str3) && (str2 = strEszJ2B0a) != null && str2.length() != 0) {
                EfnyevO.aXYSYCVY(o5z56vt6, str3, str2, sFMiYa2, i14);
            }
            sFMiYa2.uYRSwDm();
            float f12 = 10;
            androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(o5z56vt6.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR4, 0.0f, 1, null), null, false, 3, null), mY3jR2.qLLw0g()), fxz8mb.GU39Hcg.qLLw0g(f12), fxz8mb.GU39Hcg.qLLw0g(f12), 0.0f, 0.0f, 12, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR2.q1ORKN(), sFMiYa2, 0);
            int iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYa2.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhUYRSwDm);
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp4, mY3jR3.dUI84());
            Function2 function2AXYSYCVY4 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a4.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a4.sgXstV(), Integer.valueOf(iEszJ2B0a4))) {
                sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E4, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            sFMiYa2.rJCQt16(5004770);
            boolean z12 = (i17 & 112) == 32;
            Object objSgXstV8 = sFMiYa2.sgXstV();
            if (z12 || objSgXstV8 == mY3jR.eszJ2B0a()) {
                objSgXstV8 = new Function0() { // from class: com.paytm.android.chat.ui.components.message.HicDZW
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Bv3FS.yxejkub(onPauseBtnClick, onPlayBtnClick, aAnYcst, fjjWA4N2);
                    }
                };
                sFMiYa2.z3luKc(objSgXstV8);
            }
            Function0 function1 = (Function0) objSgXstV8;
            sFMiYa2.uYRSwDm();
            androidx.compose.material.FsJiNjAN.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(oyaOvpOs(fjjWA4N2) ? Kc.N1vNRFSd.ic_pause : Kc.N1vNRFSd.ic_play, sFMiYa2, 0), yse280u.JQAVH.aXYSYCVY(oyaOvpOs(fjjWA4N2) ? com.paytm.android.chat.LksRT6.chat_a11y_pause : com.paytm.android.chat.LksRT6.chat_a11y_play, sFMiYa2, 0), androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(bcXKTU.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(30)), mY3jR2.rjljd6i()), false, null, function1, 3, null), oyaOvpOs(fjjWA4N2) ? "mlp-chat-audio-message-pause-cta" : "mlp-chat-audio-message-play-cta"), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.vivid07Weak, sFMiYa2, 0), sFMiYa2, 0), sFMiYa2, 0, 0);
            androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(bcXKTU.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR4, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f11)), mY3jR2.rjljd6i()), fxz8mb.GU39Hcg.qLLw0g(11), 0.0f, 0.0f, 0.0f, 14, null), "mlp-chat-audio-message-slider");
            float fOZ7qYn = oZ7qYn(fjjWA4N3);
            androidx.compose.material.AjKBk ajKBk = androidx.compose.material.AjKBk.eszJ2B0a;
            int i18 = Kc.AAnYcst.brandPrimaryStrong;
            long jEszJ2B0a5 = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(i18, sFMiYa2, 0), sFMiYa2, 0);
            if (audioMsgData.eLbhX59K()) {
                sFMiYa2.rJCQt16(953441303);
                jEszJ2B0a2 = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.borderNeutralMedium, sFMiYa2, 0), sFMiYa2, 0);
                sFMiYa2.uYRSwDm();
            } else {
                sFMiYa2.rJCQt16(953448690);
                jEszJ2B0a2 = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(i18, sFMiYa2, 0), sFMiYa2, 0);
                sFMiYa2.uYRSwDm();
            }
            androidx.compose.material.BcXKTU bcXKTUEszJ2B0a = ajKBk.eszJ2B0a(jEszJ2B0a5, 0L, jEszJ2B0a2, 0L, 0L, 0L, 0L, 0L, 0L, 0L, sFMiYa2, 0, androidx.compose.material.AjKBk.aXYSYCVY, 1018);
            sFMiYa2.rJCQt16(1849434622);
            Object objSgXstV9 = sFMiYa2.sgXstV();
            if (objSgXstV9 == mY3jR.eszJ2B0a()) {
                objSgXstV9 = new Function1() { // from class: com.paytm.android.chat.ui.components.message.JQAVH
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Bv3FS.mTWLV(((Float) obj).floatValue());
                    }
                };
                sFMiYa2.z3luKc(objSgXstV9);
            }
            sFMiYa2.uYRSwDm();
            androidx.compose.material.ZIAa4n.aXYSYCVY(fOZ7qYn, (Function1) objSgXstV9, jqavhEszJ2B0a2, false, null, 0, null, null, bcXKTUEszJ2B0a, sFMiYa2, 48, 248);
            sFMiYa2.dUI84();
            androidx.compose.ui.JQAVH jqavhUYRSwDm2 = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(o5z56vt6.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR4, 0.0f, 1, null), null, false, 3, null), mY3jR2.qLLw0g()), 0.0f, 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(4), 7, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.ivfTYNl(), mY3jR2.q1ORKN(), sFMiYa2, i14);
            int iEszJ2B0a5 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYa2.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhUYRSwDm2);
            Function0 function0EszJ2B0a5 = mY3jR3.eszJ2B0a();
            if (sFMiYa2.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa2.rjljd6i();
            if (sFMiYa2.eImdmIyv()) {
                sFMiYa2.rrOpSI(function0EszJ2B0a5);
            } else {
                sFMiYa2.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a5 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa2);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, uvR31TdAXYSYCVY2, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, rkdvoZZDWsfFRp5, mY3jR3.dUI84());
            Function2 function2AXYSYCVY5 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a5.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a5.sgXstV(), Integer.valueOf(iEszJ2B0a5))) {
                sFMiYaEszJ2B0a5.z3luKc(Integer.valueOf(iEszJ2B0a5));
                sFMiYaEszJ2B0a5.eLbhX59K(Integer.valueOf(iEszJ2B0a5), function2AXYSYCVY5);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, jqavhOsx7Pl0E5, mY3jR3.osx7Pl0E());
            androidx.compose.ui.JQAVH jqavhUYRSwDm3 = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(51), 0.0f, 0.0f, 0.0f, 14, null);
            String strYxejkub = com.paytm.android.chat.utils.NUIvmoc.yxejkub(zPJpxWz(fjjWA4N4));
            Intrinsics.checkNotNullExpressionValue(strYxejkub, "secToTime2(...)");
            androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl = ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).ivfTYNl();
            if (audioMsgData.eLbhX59K()) {
                sFMiYa2.rJCQt16(-884644082);
                jEszJ2B0a3 = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textNeutralMedium, sFMiYa2, 0), sFMiYa2, 0);
                sFMiYa2.uYRSwDm();
            } else {
                sFMiYa2.rJCQt16(-884637252);
                jEszJ2B0a3 = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textNeutralModerate, sFMiYa2, 0), sFMiYa2, 0);
                sFMiYa2.uYRSwDm();
            }
            androidx.compose.material.HTDmd.aXYSYCVY(strYxejkub, jqavhUYRSwDm3, jEszJ2B0a3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, zTkvew3IvfTYNl, sFMiYa2, 48, 0, 65528);
            JmXmcSi.uYRSwDm(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR4, 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(5), 0.0f, 11, null), audioMsgData.yxejkub(), audioMsgData.q1ORKN(), audioMsgData.eLbhX59K(), false, 0L, sFMiYa2, 6, 48);
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            str = messageIdToHighLight;
            function0 = removeUniqueId;
            androidx.compose.animation.HicDZW.osx7Pl0E(zAreEqual, null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1525455786, true, new MY3jR(str, function0, fjjWA4N), sFMiYa2, 54), sFMiYa2, 200064, 18);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh2 = jqavh4;
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            final String str6 = str;
            final androidx.compose.ui.JQAVH jqavh5 = jqavh2;
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.Lx1jI
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Bv3FS.rJCQt16(jqavh5, audioMsgData, str6, onPauseBtnClick, z10, onPlayBtnClick, onMessageLongClick, function0, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final float jAM6dcNA(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((fxz8mb.GU39Hcg) fjjWA4N.getValue()).rJCQt16();
    }

    public static final Unit mTWLV(float f10) {
        return Unit.INSTANCE;
    }

    public static final void n84TFkA9(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    public static final float oZ7qYn(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((Number) fjjWA4N.getValue()).floatValue();
    }

    public static final boolean oyaOvpOs(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }

    public static final androidx.compose.ui.JQAVH q1ORKN(final fxz8mb.LNd998w lNd998w, final androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.ui.JQAVH conditional) {
        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
        return androidx.compose.ui.layout.AL02fFI.eszJ2B0a(conditional, new Function1() { // from class: com.paytm.android.chat.ui.components.message.XbU7b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Bv3FS.uTIfLNK0(lNd998w, fjjWA4N, (androidx.compose.ui.layout.Jg4Z0Io9) obj);
            }
        });
    }

    public static final void qLLw0g(androidx.compose.runtime.FjjWA4N fjjWA4N, int i10) {
        fjjWA4N.setValue(Integer.valueOf(i10));
    }

    public static final Unit rJCQt16(androidx.compose.ui.JQAVH jqavh, com.paytm.android.chat.data.models.messages.W7Cnq5.AAnYcst aAnYcst, String str, Function0 function0, boolean z10, Function1 function1, Function0 function2, Function0 function3, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        dUI84(jqavh, aAnYcst, str, function0, z10, function1, function2, function3, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final void rjljd6i(androidx.compose.runtime.FjjWA4N fjjWA4N, float f10) {
        fjjWA4N.setValue(Float.valueOf(f10));
    }

    public static final void rtsRj(androidx.compose.runtime.FjjWA4N fjjWA4N, float f10) {
        fjjWA4N.setValue(fxz8mb.GU39Hcg.oZ7qYn(f10));
    }

    public static final Unit uTIfLNK0(fxz8mb.LNd998w lNd998w, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.ui.layout.Jg4Z0Io9 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        rtsRj(fjjWA4N, lNd998w.n84TFkA9(fxz8mb.NUIvmoc.osx7Pl0E(it2.aXYSYCVY())));
        return Unit.INSTANCE;
    }

    public static final Unit uYRSwDm() {
        return Unit.INSTANCE;
    }

    public static final Unit yxejkub(Function0 function0, Function1 function1, AAnYcst aAnYcst, androidx.compose.runtime.FjjWA4N fjjWA4N) {
        if (oyaOvpOs(fjjWA4N)) {
            function0.invoke();
        } else {
            function1.invoke(aAnYcst);
        }
        n84TFkA9(fjjWA4N, !oyaOvpOs(fjjWA4N));
        return Unit.INSTANCE;
    }

    public static final int zPJpxWz(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((Number) fjjWA4N.getValue()).intValue();
    }
}
