package com.paytm.android.chat.ui.components.message;

import android.content.Context;
import androidx.compose.ui.graphics.C0PPI;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.paytm.android.chat.data.models.messages.MessagePaymentStatus;
import com.paytm.android.chat.data.models.messages.SplitStatus;
import com.paytm.android.chat.ui.screen.NZ3tK;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.android.chat.utils.ChatMessageState;
import com.paytm.android.chat.view.PayButtonView;
import com.paytm.network.utils.RedirectTrail;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import q202qs6s.PH.pJAFbdR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class ArqY6z {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function3 {
        public final /* synthetic */ androidx.compose.runtime.FjjWA4N gmzPK;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ Function0 vo5p9AUA;

        public AAnYcst(String str, Function0 function0, androidx.compose.runtime.FjjWA4N fjjWA4N) {
            this.njNibPNp = str;
            this.vo5p9AUA = function0;
            this.gmzPK = fjjWA4N;
        }

        public final void eszJ2B0a(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1692406537, i10, -1, "com.paytm.android.chat.ui.components.message.SplitMessageMeCreator.<anonymous>.<anonymous> (SplitMessage.kt:373)");
            }
            HTDmd.aXYSYCVY(null, ArqY6z.egsKh(this.gmzPK), this.njNibPNp, this.vo5p9AUA, sFMiYa, 0, 1);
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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Function3 {
        public final /* synthetic */ androidx.compose.runtime.FjjWA4N gmzPK;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ Function0 vo5p9AUA;

        public LNd998w(String str, Function0 function0, androidx.compose.runtime.FjjWA4N fjjWA4N) {
            this.njNibPNp = str;
            this.vo5p9AUA = function0;
            this.gmzPK = fjjWA4N;
        }

        public final void eszJ2B0a(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(384654075, i10, -1, "com.paytm.android.chat.ui.components.message.SplitMessageOther.<anonymous>.<anonymous> (SplitMessage.kt:569)");
            }
            HTDmd.aXYSYCVY(null, ArqY6z.m7KrVcu(this.gmzPK), this.njNibPNp, this.vo5p9AUA, sFMiYa, 0, 1);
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
                androidx.compose.runtime.Gyx10a.rrOpSI(-742379870, i10, -1, "com.paytm.android.chat.ui.components.message.SplitMessageDeactivated.<anonymous>.<anonymous> (SplitMessage.kt:873)");
            }
            HTDmd.aXYSYCVY(null, ArqY6z.oyaOvpOs(this.gmzPK), this.njNibPNp, this.vo5p9AUA, sFMiYa, 0, 1);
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

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Function3 {
        public final /* synthetic */ androidx.compose.runtime.FjjWA4N gmzPK;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ Function0 vo5p9AUA;

        public RFQ3AA8(String str, Function0 function0, androidx.compose.runtime.FjjWA4N fjjWA4N) {
            this.njNibPNp = str;
            this.vo5p9AUA = function0;
            this.gmzPK = fjjWA4N;
        }

        public final void eszJ2B0a(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(300124474, i10, -1, "com.paytm.android.chat.ui.components.message.SplitMessageMeNotIncluded.<anonymous>.<anonymous> (SplitMessage.kt:697)");
            }
            HTDmd.aXYSYCVY(null, ArqY6z.f4bPf(this.gmzPK), this.njNibPNp, this.vo5p9AUA, sFMiYa, 0, 1);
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

    public static final Unit aNB31q(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final androidx.compose.ui.JQAVH bsO5Vo(final fxz8mb.LNd998w lNd998w, final androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.ui.JQAVH conditional) {
        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
        return androidx.compose.ui.layout.AL02fFI.eszJ2B0a(conditional, new Function1() { // from class: com.paytm.android.chat.ui.components.message.MkXy0K3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ArqY6z.sMxPLer(lNd998w, fjjWA4N, (androidx.compose.ui.layout.Jg4Z0Io9) obj);
            }
        });
    }

    public static final Unit bzHsCEa(androidx.compose.ui.JQAVH jqavh, com.paytm.android.chat.data.models.messages.W7Cnq5.Gyx10a gyx10a, boolean z10, String str, MessagePaymentStatus messagePaymentStatus, SplitStatus splitStatus, String str2, boolean z11, Function0 function0, Function0 function1, Function0 function2, int i10, int i11, int i12, androidx.compose.runtime.SFMiYa sFMiYa, int i13) {
        sVizei(jqavh, gyx10a, z10, str, messagePaymentStatus, splitStatus, str2, z11, function0, function1, function2, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), androidx.compose.runtime.FOuNY.eszJ2B0a(i11), i12);
        return Unit.INSTANCE;
    }

    public static final Unit c1pvtY(Context context, C0PPI c0ppi, androidx.compose.ui.graphics.drawscope.XbU7b Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        androidx.compose.ui.graphics.drawscope.XbU7b.pXVfQS(Canvas, Yc.XbU7b.dUI84(Yc.XbU7b.eszJ2B0a, context, com.paytm.android.chat.Gyx10a.borderNeutralWeak, null, 4, null), fu36n3.GU39Hcg.eszJ2B0a(0.0f, 0.0f), fu36n3.GU39Hcg.eszJ2B0a(fu36n3.VVpVRy.rjljd6i(Canvas.eszJ2B0a()), 0.0f), 0.0f, 0, c0ppi, 0.0f, null, 0, 472, null);
        return Unit.INSTANCE;
    }

    public static final void ceTXybVl(androidx.compose.runtime.FjjWA4N fjjWA4N, float f10) {
        fjjWA4N.setValue(fxz8mb.GU39Hcg.oZ7qYn(f10));
    }

    public static final void d3penA(androidx.compose.ui.JQAVH jqavh, final com.paytm.android.chat.data.models.messages.W7Cnq5.VI3TfJlk message, String messageIdToHighlight, final boolean z10, final String time, final Function0 onSplitCardClick, Function0 removeMesageIdToHighlight, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.JQAVH jqavh2;
        int i13;
        androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8;
        int i14;
        float fQLLw0g;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        String str;
        final Function0 function0;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(messageIdToHighlight, "messageIdToHighlight");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(onSplitCardClick, "onSplitCardClick");
        Intrinsics.checkNotNullParameter(removeMesageIdToHighlight, "removeMesageIdToHighlight");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(404959836);
        int i15 = i11 & 1;
        if (i15 != 0) {
            jqavh2 = jqavh;
            i13 = i10 | 6;
            i12 = 32;
        } else if ((i10 & 6) == 0) {
            i12 = 32;
            jqavh2 = jqavh;
            i13 = i10 | (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2);
        } else {
            i12 = 32;
            jqavh2 = jqavh;
            i13 = i10;
        }
        if ((i11 & 2) != 0) {
            i13 |= 48;
        } else if ((i10 & 48) == 0) {
            i13 |= sFMiYaMK94T.mTWLV(message) ? i12 : 16;
        }
        int i16 = i13;
        if ((i11 & 4) != 0) {
            i16 |= 384;
        } else if ((i10 & 384) == 0) {
            i16 |= sFMiYaMK94T.mTWLV(messageIdToHighlight) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i16 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i16 |= sFMiYaMK94T.rtsRj(z10) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 16) != 0) {
            i16 |= 24576;
        } else if ((i10 & 24576) == 0) {
            i16 |= sFMiYaMK94T.mTWLV(time) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((i11 & 32) != 0) {
            i16 |= 196608;
        } else if ((i10 & 196608) == 0) {
            i16 |= sFMiYaMK94T.aNB31q(onSplitCardClick) ? 131072 : 65536;
        }
        if ((i11 & 64) != 0) {
            i16 |= 1572864;
        } else if ((i10 & 1572864) == 0) {
            i16 |= sFMiYaMK94T.aNB31q(removeMesageIdToHighlight) ? 1048576 : 524288;
        }
        int i17 = i16;
        if ((599187 & i17) == 599186 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            str = messageIdToHighlight;
            function0 = removeMesageIdToHighlight;
            sFMiYa2 = sFMiYaMK94T;
        } else {
            androidx.compose.ui.JQAVH jqavh3 = i15 != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh2;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(404959836, i17, -1, "com.paytm.android.chat.ui.components.message.SplitMessageMeNotIncluded (SplitMessage.kt:588)");
            }
            final fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
            float fWsnPLH = lNd998w.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(24));
            float f10 = 8;
            float fWsnPLH2 = lNd998w.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(f10));
            float f11 = 12;
            float fWsnPLH3 = lNd998w.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(f11));
            float f12 = 16;
            float fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(f12);
            float fQLLw0g3 = fxz8mb.GU39Hcg.qLLw0g(80);
            boolean zAreEqual = Intrinsics.areEqual(messageIdToHighlight, message.zPJpxWz());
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
            androidx.compose.ui.JQAVH jqavhETQUrp = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, interfaceC0503RFQ3AA8), interfaceC0503RFQ3AA8, false, 3, interfaceC0503RFQ3AA8);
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
            sFMiYaMK94T.rJCQt16(-1633490746);
            boolean zMTWLV = sFMiYaMK94T.mTWLV(lNd998w);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (zMTWLV || objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.components.message.MHwrO
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ArqY6z.sgXstV(lNd998w, fjjWA4N, (androidx.compose.ui.JQAVH) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhVY04b = NZ3tK.vY04b(jqavhETQUrp2, zAreEqual, (Function1) objSgXstV2);
            if (z10) {
                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(f10);
                i14 = 2;
            } else {
                i14 = 2;
                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(2);
            }
            androidx.compose.ui.JQAVH jqavhUTIfLNK0 = androidx.compose.foundation.layout.Db8eU7XV.uTIfLNK0(jqavhVY04b, fQLLw0g2, fQLLw0g, fQLLw0g3, fxz8mb.GU39Hcg.qLLw0g(i14));
            androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstQLLw0g = mY3jR2.qLLw0g();
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), aAnYcstQLLw0g, sFMiYaMK94T, 48);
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
            androidx.compose.ui.RFQ3AA8 rfq3aa8Osx7Pl0E = mY3jR2.osx7Pl0E();
            androidx.compose.ui.JQAVH.MY3jR mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.foundation.layout.CWlPQz9u.aXYSYCVY(mY3jR4, androidx.compose.foundation.layout.FsJiNjAN.Min);
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(rfq3aa8Osx7Pl0E, false);
            int iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY);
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn2, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR3.dUI84());
            Function2 function2AXYSYCVY3 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR3.osx7Pl0E());
            androidx.compose.ui.JQAVH jqavh4 = jqavh3;
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = com.paytm.android.chat.utils.compose.LNd998w.osx7Pl0E(androidx.compose.foundation.layout.Wg91SLQ.eImdmIyv(androidx.compose.foundation.layout.CWlPQz9u.aXYSYCVY(mY3jR4, androidx.compose.foundation.layout.FsJiNjAN.Max), fxz8mb.GU39Hcg.qLLw0g(231), 0.0f, 2, null), false, z10, yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.backgroundNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), fWsnPLH, fWsnPLH2, fWsnPLH3, fxz8mb.GU39Hcg.qLLw0g(1), (256 & 256) != 0 ? false : false);
            sFMiYaMK94T.rJCQt16(5004770);
            boolean z11 = (i17 & 458752) == 131072;
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (z11 || objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.components.message.DuA2vx
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ArqY6z.aNB31q(onSplitCardClick);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uTIfLNK0(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhOsx7Pl0E4, false, null, null, (Function0) objSgXstV3, 7, null), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f12), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f12)), "mlp-chat-split-message-me-not-included");
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR2.qLLw0g(), sFMiYaMK94T, 0);
            int iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdEszJ2B0a2, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp4, mY3jR3.dUI84());
            Function2 function2AXYSYCVY4 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a4.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a4.sgXstV(), Integer.valueOf(iEszJ2B0a4))) {
                sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E5, mY3jR3.osx7Pl0E());
            androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh4, 0.0f, 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.ivfTYNl(), mY3jR2.rjljd6i(), sFMiYaMK94T, 54);
            int iEszJ2B0a5 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn);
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, jqavhOsx7Pl0E6, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR4, mY3jR2.qLLw0g(), false, 2, null), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(4), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 8, null), "mlp-chat-split-message-me-not-include-title");
            String strQ1ORKN = message.q1ORKN();
            androidx.compose.ui.text.ZTkvew3 zTkvew3Z3luKc = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).z3luKc();
            int i18 = Kc.AAnYcst.textNeutralStrong;
            androidx.compose.material.HTDmd.aXYSYCVY(strQ1ORKN, jqavhEszJ2B0a2, yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(i18, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.osx7Pl0E()), 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, zTkvew3Z3luKc, sFMiYaMK94T, 48, 3120, 54776);
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.chevron_right, sFMiYa2, 0), null, androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR4, mY3jR2.zPJpxWz(), false, 2, null), fxz8mb.GU39Hcg.qLLw0g(6), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 10, null), null, null, 0.0f, androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.iconNeutralStrong, sFMiYa2, 0), sFMiYa2, 0), 0, 2, null), sFMiYa2, 432, 56);
            sFMiYa2.dUI84();
            androidx.compose.material.HTDmd.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_member_not_part_of_split, sFMiYa2, 0), androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR4, mY3jR2.qLLw0g(), false, 2, null), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(10), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 8, null), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(i18, sFMiYa2, 0), sFMiYa2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), sFMiYaMK94T, 48, 0, 65528);
            JmXmcSi.uYRSwDm(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(o5z56vt6.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR4, null, false, 3, null), mY3jR2.zPJpxWz()), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, 0.0f, 13, null), time, null, false, false, yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textNeutralMedium, sFMiYa2, 0), sFMiYa2, 0), sFMiYa2, ((i17 >> 9) & 112) | SDKConstants.REQUEST_CODE_SECURITY_SHIELD, 16);
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            str = messageIdToHighlight;
            function0 = removeMesageIdToHighlight;
            androidx.compose.animation.HicDZW.osx7Pl0E(zAreEqual, null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(300124474, true, new RFQ3AA8(str, function0, fjjWA4N), sFMiYa2, 54), sFMiYa2, 200064, 18);
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh2 = jqavh4;
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            final String str2 = str;
            final androidx.compose.ui.JQAVH jqavh5 = jqavh2;
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.C7hy1o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ArqY6z.fIz14cTt(jqavh5, message, str2, z10, time, onSplitCardClick, function0, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit eImdmIyv(androidx.compose.ui.JQAVH jqavh, com.paytm.android.chat.data.models.messages.W7Cnq5.SFMiYa sFMiYa, boolean z10, String str, String str2, Function0 function0, Function0 function1, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa2, int i12) {
        rtsRj(jqavh, sFMiYa, z10, str, str2, function0, function1, sFMiYa2, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final String eTQUrp(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return (String) fjjWA4N.getValue();
    }

    public static final float egsKh(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((fxz8mb.GU39Hcg) fjjWA4N.getValue()).rJCQt16();
    }

    public static final float f4bPf(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((fxz8mb.GU39Hcg) fjjWA4N.getValue()).rJCQt16();
    }

    public static final Unit fIz14cTt(androidx.compose.ui.JQAVH jqavh, com.paytm.android.chat.data.models.messages.W7Cnq5.VI3TfJlk vI3TfJlk, String str, boolean z10, String str2, Function0 function0, Function0 function1, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        d3penA(jqavh, vI3TfJlk, str, z10, str2, function0, function1, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit fk0tr(fxz8mb.LNd998w lNd998w, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.ui.layout.Jg4Z0Io9 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        ceTXybVl(fjjWA4N, lNd998w.n84TFkA9(fxz8mb.NUIvmoc.osx7Pl0E(it2.aXYSYCVY())));
        return Unit.INSTANCE;
    }

    public static final androidx.compose.ui.JQAVH gA0EO(final fxz8mb.LNd998w lNd998w, final androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.ui.JQAVH conditional) {
        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
        return androidx.compose.ui.layout.AL02fFI.eszJ2B0a(conditional, new Function1() { // from class: com.paytm.android.chat.ui.components.message.B7jyquGm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ArqY6z.fk0tr(lNd998w, fjjWA4N, (androidx.compose.ui.layout.Jg4Z0Io9) obj);
            }
        });
    }

    public static final Unit gOqrBax(Function0 function0, PayButtonView.Type it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final androidx.compose.ui.JQAVH hOK23P5(final fxz8mb.LNd998w lNd998w, final androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.ui.JQAVH conditional) {
        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
        return androidx.compose.ui.layout.AL02fFI.eszJ2B0a(conditional, new Function1() { // from class: com.paytm.android.chat.ui.components.message.CadWAic
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ArqY6z.yiLiUsMh(lNd998w, fjjWA4N, (androidx.compose.ui.layout.Jg4Z0Io9) obj);
            }
        });
    }

    public static final String htsFy(com.paytm.android.chat.data.models.messages.W7Cnq5.VVpVRy splitMessage) {
        com.paytm.android.chat.data.models.messages.RkdvoZ rkdvoZZDWsfFRp;
        Intrinsics.checkNotNullParameter(splitMessage, "splitMessage");
        if (!splitMessage.eLbhX59K()) {
            com.paytm.android.chat.data.models.messages.RkdvoZ rkdvoZZDWsfFRp2 = splitMessage.zDWsfFRp();
            if (rkdvoZZDWsfFRp2 != null) {
                return rkdvoZZDWsfFRp2.eLbhX59K();
            }
            return null;
        }
        com.paytm.android.chat.data.models.messages.RkdvoZ rkdvoZZDWsfFRp3 = splitMessage.zDWsfFRp();
        if ((rkdvoZZDWsfFRp3 != null ? rkdvoZZDWsfFRp3.aXYSYCVY() : null) != null) {
            com.paytm.android.chat.data.models.messages.RkdvoZ rkdvoZZDWsfFRp4 = splitMessage.zDWsfFRp();
            if (Intrinsics.areEqual(rkdvoZZDWsfFRp4 != null ? rkdvoZZDWsfFRp4.aXYSYCVY() : null, "1")) {
                return null;
            }
        }
        com.paytm.android.chat.data.models.messages.RkdvoZ rkdvoZZDWsfFRp5 = splitMessage.zDWsfFRp();
        String strOsx7Pl0E = rkdvoZZDWsfFRp5 != null ? rkdvoZZDWsfFRp5.osx7Pl0E() : null;
        if (strOsx7Pl0E != null && strOsx7Pl0E.length() != 0) {
            com.paytm.android.chat.data.models.messages.RkdvoZ rkdvoZZDWsfFRp6 = splitMessage.zDWsfFRp();
            if (rkdvoZZDWsfFRp6 != null) {
                return rkdvoZZDWsfFRp6.osx7Pl0E();
            }
            return null;
        }
        com.paytm.android.chat.data.models.messages.RkdvoZ rkdvoZZDWsfFRp7 = splitMessage.zDWsfFRp();
        String strIvfTYNl = rkdvoZZDWsfFRp7 != null ? rkdvoZZDWsfFRp7.ivfTYNl() : null;
        if (strIvfTYNl == null || strIvfTYNl.length() == 0 || (rkdvoZZDWsfFRp = splitMessage.zDWsfFRp()) == null) {
            return null;
        }
        return rkdvoZZDWsfFRp.ivfTYNl();
    }

    public static final Unit jdF33N(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
        return Unit.INSTANCE;
    }

    public static final float m7KrVcu(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((fxz8mb.GU39Hcg) fjjWA4N.getValue()).rJCQt16();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x016e  */
    /* JADX WARN: Code duplicated, block: B:102:0x0174  */
    /* JADX WARN: Code duplicated, block: B:104:0x0178  */
    /* JADX WARN: Code duplicated, block: B:106:0x017e  */
    /* JADX WARN: Code duplicated, block: B:107:0x0181  */
    /* JADX WARN: Code duplicated, block: B:111:0x0188  */
    /* JADX WARN: Code duplicated, block: B:113:0x018d  */
    /* JADX WARN: Code duplicated, block: B:115:0x0191  */
    /* JADX WARN: Code duplicated, block: B:117:0x0197  */
    /* JADX WARN: Code duplicated, block: B:118:0x019a  */
    /* JADX WARN: Code duplicated, block: B:120:0x019e  */
    /* JADX WARN: Code duplicated, block: B:123:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:124:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:126:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:128:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:129:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:133:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:135:0x01be  */
    /* JADX WARN: Code duplicated, block: B:137:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:139:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:140:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:150:0x01f0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:151:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:152:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:155:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:158:0x0269  */
    /* JADX WARN: Code duplicated, block: B:159:0x027e  */
    /* JADX WARN: Code duplicated, block: B:162:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:165:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:166:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:169:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:171:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:174:0x032a  */
    /* JADX WARN: Code duplicated, block: B:176:0x0330  */
    /* JADX WARN: Code duplicated, block: B:179:0x0343  */
    /* JADX WARN: Code duplicated, block: B:180:0x0349  */
    /* JADX WARN: Code duplicated, block: B:183:0x037f  */
    /* JADX WARN: Code duplicated, block: B:186:0x038b  */
    /* JADX WARN: Code duplicated, block: B:187:0x038f  */
    /* JADX WARN: Code duplicated, block: B:190:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:192:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:195:0x040e  */
    /* JADX WARN: Code duplicated, block: B:198:0x041a  */
    /* JADX WARN: Code duplicated, block: B:199:0x041e  */
    /* JADX WARN: Code duplicated, block: B:202:0x043f  */
    /* JADX WARN: Code duplicated, block: B:204:0x044d  */
    /* JADX WARN: Code duplicated, block: B:207:0x0487  */
    /* JADX WARN: Code duplicated, block: B:210:0x0493  */
    /* JADX WARN: Code duplicated, block: B:211:0x0497  */
    /* JADX WARN: Code duplicated, block: B:214:0x04b6  */
    /* JADX WARN: Code duplicated, block: B:216:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:219:0x057e  */
    /* JADX WARN: Code duplicated, block: B:222:0x058a  */
    /* JADX WARN: Code duplicated, block: B:223:0x058e  */
    /* JADX WARN: Code duplicated, block: B:226:0x05ad  */
    /* JADX WARN: Code duplicated, block: B:228:0x05bb  */
    /* JADX WARN: Code duplicated, block: B:231:0x05fa  */
    /* JADX WARN: Code duplicated, block: B:234:0x0606  */
    /* JADX WARN: Code duplicated, block: B:235:0x060a  */
    /* JADX WARN: Code duplicated, block: B:238:0x0629  */
    /* JADX WARN: Code duplicated, block: B:240:0x0637  */
    /* JADX WARN: Code duplicated, block: B:243:0x0673  */
    /* JADX WARN: Code duplicated, block: B:246:0x067f  */
    /* JADX WARN: Code duplicated, block: B:247:0x0683  */
    /* JADX WARN: Code duplicated, block: B:250:0x06a2  */
    /* JADX WARN: Code duplicated, block: B:252:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:255:0x074d  */
    /* JADX WARN: Code duplicated, block: B:256:0x0781  */
    /* JADX WARN: Code duplicated, block: B:259:0x07ea  */
    /* JADX WARN: Code duplicated, block: B:260:0x07ec  */
    /* JADX WARN: Code duplicated, block: B:263:0x07f3  */
    /* JADX WARN: Code duplicated, block: B:267:0x0800  */
    /* JADX WARN: Code duplicated, block: B:270:0x0867  */
    /* JADX WARN: Code duplicated, block: B:272:0x086d  */
    /* JADX WARN: Code duplicated, block: B:276:0x08e4  */
    /* JADX WARN: Code duplicated, block: B:277:0x08e9  */
    /* JADX WARN: Code duplicated, block: B:280:0x08ee  */
    /* JADX WARN: Code duplicated, block: B:309:0x0b08  */
    /* JADX WARN: Code duplicated, block: B:312:0x0b52  */
    /* JADX WARN: Code duplicated, block: B:315:0x0b5e  */
    /* JADX WARN: Code duplicated, block: B:316:0x0b62  */
    /* JADX WARN: Code duplicated, block: B:319:0x0b81  */
    /* JADX WARN: Code duplicated, block: B:321:0x0b8f  */
    /* JADX WARN: Code duplicated, block: B:324:0x0baa  */
    /* JADX WARN: Code duplicated, block: B:340:0x0cf2  */
    /* JADX WARN: Code duplicated, block: B:343:0x0d42  */
    /* JADX WARN: Code duplicated, block: B:344:0x0d72  */
    /* JADX WARN: Code duplicated, block: B:347:0x0d8f  */
    /* JADX WARN: Code duplicated, block: B:349:0x0db4  */
    /* JADX WARN: Code duplicated, block: B:352:0x0df2  */
    /* JADX WARN: Code duplicated, block: B:355:0x0dfe  */
    /* JADX WARN: Code duplicated, block: B:356:0x0e02  */
    /* JADX WARN: Code duplicated, block: B:359:0x0e21  */
    /* JADX WARN: Code duplicated, block: B:361:0x0e2f  */
    /* JADX WARN: Code duplicated, block: B:363:0x0eb2  */
    /* JADX WARN: Code duplicated, block: B:366:0x0ef3  */
    /* JADX WARN: Code duplicated, block: B:370:0x0efd  */
    /* JADX WARN: Code duplicated, block: B:372:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:49:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:53:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:54:0x0101  */
    /* JADX WARN: Code duplicated, block: B:58:0x0108  */
    /* JADX WARN: Code duplicated, block: B:59:0x010b  */
    /* JADX WARN: Code duplicated, block: B:61:0x010f  */
    /* JADX WARN: Code duplicated, block: B:63:0x0115  */
    /* JADX WARN: Code duplicated, block: B:64:0x0118  */
    /* JADX WARN: Code duplicated, block: B:68:0x011f  */
    /* JADX WARN: Code duplicated, block: B:70:0x0124  */
    /* JADX WARN: Code duplicated, block: B:72:0x0128  */
    /* JADX WARN: Code duplicated, block: B:74:0x0132  */
    /* JADX WARN: Code duplicated, block: B:75:0x0135  */
    /* JADX WARN: Code duplicated, block: B:79:0x013d  */
    /* JADX WARN: Code duplicated, block: B:81:0x0142  */
    /* JADX WARN: Code duplicated, block: B:83:0x0146  */
    /* JADX WARN: Code duplicated, block: B:85:0x014c  */
    /* JADX WARN: Code duplicated, block: B:86:0x014f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0157  */
    /* JADX WARN: Code duplicated, block: B:91:0x015a  */
    /* JADX WARN: Code duplicated, block: B:93:0x015e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0164  */
    /* JADX WARN: Code duplicated, block: B:96:0x0167  */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v33 */
    public static final void mK94T(androidx.compose.ui.JQAVH jqavh, final com.paytm.android.chat.data.models.messages.W7Cnq5.U080F message, final boolean z10, final boolean z11, SplitStatus splitStatus, final String time, final ChatMessageState messageState, final String splitProgress, String messageIdToHighlight, final Function0 onSplitCardClick, Function0 removeMessageIdToHighlight, final Function0 shareSplitClick, final Function0 addDescClick, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11, final int i12) {
        androidx.compose.ui.JQAVH jqavh2;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        androidx.compose.ui.JQAVH jqavh3;
        final fxz8mb.LNd998w lNd998w;
        float f10;
        float f11;
        float f12;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8;
        final androidx.compose.runtime.FjjWA4N fjjWA4N;
        String strHtsFy;
        androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2;
        int iEszJ2B0a;
        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        androidx.compose.foundation.layout.Bv3FS bv3FS;
        boolean zMTWLV;
        Object objSgXstV2;
        int i28;
        float fQLLw0g;
        androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        androidx.compose.ui.JQAVH.MY3jR mY3jR4;
        androidx.compose.ui.JQAVH jqavh4;
        int iEszJ2B0a3;
        Function0 function0EszJ2B0a3;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3;
        Function2 function2AXYSYCVY3;
        int iEszJ2B0a4;
        Function0 function0EszJ2B0a4;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a4;
        Function2 function2AXYSYCVY4;
        int iEszJ2B0a5;
        Function0 function0EszJ2B0a5;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a5;
        Function2 function2AXYSYCVY5;
        int iEszJ2B0a6;
        Function0 function0EszJ2B0a6;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a6;
        Function2 function2AXYSYCVY6;
        androidx.compose.foundation.layout.BcXKTU bcXKTU;
        int iEszJ2B0a7;
        Function0 function0EszJ2B0a7;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a7;
        Function2 function2AXYSYCVY7;
        int i29;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        SplitStatus splitStatus2;
        int i30;
        androidx.compose.runtime.SFMiYa sFMiYa3;
        boolean z12;
        com.paytm.android.chat.data.models.messages.W7Cnq5.U080F u080f;
        int i31;
        Object obj;
        Object objIvfTYNl;
        androidx.compose.runtime.SFMiYa sFMiYa4;
        com.paytm.android.chat.data.models.messages.RkdvoZ rkdvoZZDWsfFRp;
        String strAXYSYCVY;
        androidx.compose.ui.JQAVH jqavh5;
        androidx.compose.runtime.SFMiYa sFMiYa5;
        int iEszJ2B0a8;
        Function0 function0EszJ2B0a8;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a8;
        Function2 function2AXYSYCVY8;
        int i32;
        androidx.compose.ui.JQAVH jqavh6;
        androidx.compose.foundation.layout.BcXKTU bcXKTU2;
        androidx.compose.runtime.SFMiYa sFMiYa6;
        SplitStatus splitStatus3;
        ?? r10;
        long jEszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYa7;
        String str;
        Function0 function0;
        androidx.compose.runtime.SFMiYa sFMiYa8;
        final androidx.compose.ui.JQAVH jqavh7;
        Object objSgXstV3;
        int iEszJ2B0a9;
        Function0 function0EszJ2B0a9;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a9;
        Function2 function2AXYSYCVY9;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(splitStatus, "splitStatus");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(messageState, "messageState");
        Intrinsics.checkNotNullParameter(splitProgress, "splitProgress");
        Intrinsics.checkNotNullParameter(messageIdToHighlight, "messageIdToHighlight");
        Intrinsics.checkNotNullParameter(onSplitCardClick, "onSplitCardClick");
        Intrinsics.checkNotNullParameter(removeMessageIdToHighlight, "removeMessageIdToHighlight");
        Intrinsics.checkNotNullParameter(shareSplitClick, "shareSplitClick");
        Intrinsics.checkNotNullParameter(addDescClick, "addDescClick");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1307800597);
        int i33 = i12 & 1;
        if (i33 != 0) {
            jqavh2 = jqavh;
            i14 = i10 | 6;
            i13 = 2;
        } else {
            jqavh2 = jqavh;
            if ((i10 & 6) == 0) {
                i13 = 2;
                i14 = i10 | (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2);
            } else {
                i13 = 2;
                i14 = i10;
            }
        }
        if ((i12 & 2) != 0) {
            i14 |= 48;
        } else if ((i10 & 48) == 0) {
            i14 |= sFMiYaMK94T.mTWLV(message) ? 32 : 16;
        }
        int i34 = i14;
        if ((i12 & 4) != 0) {
            i15 = i34 | 384;
        } else if ((i10 & 384) == 0) {
            i15 = i34 | (sFMiYaMK94T.rtsRj(z10) ? 256 : 128);
        } else {
            i15 = i34;
        }
        if ((i12 & 8) == 0) {
            if ((i10 & 3072) == 0) {
                i15 |= sFMiYaMK94T.rtsRj(z11) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
            }
            if ((i12 & 16) != 0) {
                i15 |= 24576;
            } else if ((i10 & 24576) == 0) {
                if (sFMiYaMK94T.n84TFkA9(splitStatus.ordinal())) {
                    i16 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i16 = 8192;
                }
                i15 |= i16;
            }
            if ((i12 & 32) != 0) {
                i15 |= 196608;
            } else if ((i10 & 196608) == 0) {
                if (sFMiYaMK94T.mTWLV(time)) {
                    i17 = 131072;
                } else {
                    i17 = 65536;
                }
                i15 |= i17;
            }
            if ((i12 & 64) != 0) {
                i15 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (sFMiYaMK94T.n84TFkA9(messageState.ordinal())) {
                    i18 = 1048576;
                } else {
                    i18 = 524288;
                }
                i15 |= i18;
            }
            if ((i12 & 128) != 0) {
                i15 |= 12582912;
            } else if ((i10 & 12582912) == 0) {
                if (sFMiYaMK94T.mTWLV(splitProgress)) {
                    i19 = 8388608;
                } else {
                    i19 = 4194304;
                }
                i15 |= i19;
            }
            if ((i12 & 256) != 0) {
                i15 |= 100663296;
            } else if ((i10 & 100663296) == 0) {
                if (sFMiYaMK94T.mTWLV(messageIdToHighlight)) {
                    i20 = 67108864;
                } else {
                    i20 = 33554432;
                }
                i15 |= i20;
            }
            if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                i15 |= 805306368;
            } else if ((i10 & 805306368) == 0) {
                if (sFMiYaMK94T.aNB31q(onSplitCardClick)) {
                    i21 = 536870912;
                } else {
                    i21 = 268435456;
                }
                i15 |= i21;
            }
            i22 = i15;
            if ((1024 & i12) != 0) {
                i23 = i11 | 6;
            } else if ((i11 & 6) == 0) {
                if (sFMiYaMK94T.aNB31q(removeMessageIdToHighlight)) {
                    i24 = 4;
                } else {
                    i24 = i13;
                }
                i23 = i24 | i11;
            } else {
                i23 = i11;
            }
            if ((2048 & i12) != 0) {
                i23 |= 48;
            } else if ((i11 & 48) == 0) {
                if (sFMiYaMK94T.aNB31q(shareSplitClick)) {
                    i25 = 32;
                } else {
                    i25 = 16;
                }
                i23 |= i25;
            }
            if ((i12 & 4096) != 0) {
                i23 |= 384;
            } else if ((i11 & 384) == 0) {
                if (sFMiYaMK94T.aNB31q(addDescClick)) {
                    i26 = 256;
                } else {
                    i26 = 128;
                }
                i23 |= i26;
            }
            i27 = i23;
            if ((306783379 & i22) != 306783378 && (i27 & 147) == 146 && sFMiYaMK94T.aXYSYCVY()) {
                sFMiYaMK94T.qLLw0g();
                splitStatus3 = splitStatus;
                str = messageIdToHighlight;
                function0 = removeMessageIdToHighlight;
                jqavh7 = jqavh2;
                sFMiYa8 = sFMiYaMK94T;
            } else {
                if (i33 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(1307800597, i22, i27, pJAFbdR.dSIqtLvE);
                }
                lNd998w = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
                float fWsnPLH = lNd998w.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(24));
                f10 = 8;
                float fWsnPLH2 = lNd998w.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(f10));
                f11 = 12;
                float fWsnPLH3 = lNd998w.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(f11));
                float fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(80);
                f12 = 16;
                float fQLLw0g3 = fxz8mb.GU39Hcg.qLLw0g(f12);
                boolean zAreEqual = Intrinsics.areEqual(messageIdToHighlight, message.zPJpxWz());
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    interfaceC0503RFQ3AA8 = null;
                    androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(0)), null, i13, null);
                    sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl);
                    objSgXstV = fjjWA4NIvfTYNl;
                } else {
                    interfaceC0503RFQ3AA8 = null;
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                strHtsFy = htsFy(message);
                androidx.compose.ui.JQAVH jqavhETQUrp = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, interfaceC0503RFQ3AA8), interfaceC0503RFQ3AA8, false, 3, interfaceC0503RFQ3AA8);
                mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhETQUrp);
                mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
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
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR3.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
                function2AXYSYCVY = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
                bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhETQUrp2 = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null), null, false, 3, null);
                sFMiYaMK94T.rJCQt16(-1633490746);
                zMTWLV = sFMiYaMK94T.mTWLV(lNd998w);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (zMTWLV || objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.components.message.UhFXwfhx
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ArqY6z.gA0EO(lNd998w, fjjWA4N, (androidx.compose.ui.JQAVH) obj2);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhVY04b = NZ3tK.vY04b(jqavhETQUrp2, zAreEqual, (Function1) objSgXstV2);
                if (z10) {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(f10);
                    i28 = 2;
                } else {
                    i28 = 2;
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(2);
                }
                androidx.compose.ui.JQAVH jqavhUTIfLNK0 = androidx.compose.foundation.layout.Db8eU7XV.uTIfLNK0(jqavhVY04b, fQLLw0g2, fQLLw0g, fQLLw0g3, fxz8mb.GU39Hcg.qLLw0g(i28));
                androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstZPJpxWz = mY3jR2.zPJpxWz();
                n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), aAnYcstZPJpxWz, sFMiYaMK94T, 48);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUTIfLNK0);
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
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp3, mY3jR3.dUI84());
                function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.foundation.layout.FsJiNjAN fsJiNjAN = androidx.compose.foundation.layout.FsJiNjAN.Max;
                float f13 = 231;
                jqavh4 = jqavh3;
                androidx.compose.ui.JQAVH jqavhEImdmIyv = androidx.compose.foundation.layout.Wg91SLQ.eImdmIyv(androidx.compose.foundation.layout.CWlPQz9u.aXYSYCVY(mY3jR4, fsJiNjAN), fxz8mb.GU39Hcg.qLLw0g(f13), 0.0f, 2, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR2.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEImdmIyv);
                function0EszJ2B0a3 = mY3jR3.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a3 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdEszJ2B0a2, mY3jR3.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp4, mY3jR3.dUI84());
                function2AXYSYCVY3 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR3.osx7Pl0E());
                androidx.compose.ui.RFQ3AA8 rfq3aa8Osx7Pl0E = mY3jR2.osx7Pl0E();
                androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.foundation.layout.CWlPQz9u.aXYSYCVY(mY3jR4, androidx.compose.foundation.layout.FsJiNjAN.Min);
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(rfq3aa8Osx7Pl0E, false);
                iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY);
                function0EszJ2B0a4 = mY3jR3.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a4);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a4 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdOZ7qYn2, mY3jR3.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp5, mY3jR3.dUI84());
                function2AXYSYCVY4 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a4.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a4.sgXstV(), Integer.valueOf(iEszJ2B0a4))) {
                    sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                    sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E4, mY3jR3.osx7Pl0E());
                androidx.compose.ui.JQAVH jqavhEImdmIyv2 = androidx.compose.foundation.layout.Wg91SLQ.eImdmIyv(androidx.compose.foundation.layout.CWlPQz9u.aXYSYCVY(mY3jR4, fsJiNjAN), fxz8mb.GU39Hcg.qLLw0g(f13), 0.0f, 2, null);
                int i35 = Kc.AAnYcst.sky;
                float f14 = 1;
                androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uTIfLNK0(com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(com.paytm.android.chat.utils.compose.LNd998w.osx7Pl0E(jqavhEImdmIyv2, z11, z10, yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(i35, sFMiYaMK94T, 0), sFMiYaMK94T, 0), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(i35, sFMiYaMK94T, 0), sFMiYaMK94T, 0), fWsnPLH, fWsnPLH2, fWsnPLH3, fxz8mb.GU39Hcg.qLLw0g(f14), (256 & 256) != 0 ? false : false), false, null, onSplitCardClick, 3, null), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f12), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f12)), "mlp-chat-split-me-creator-message-sender");
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR2.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a5 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
                function0EszJ2B0a5 = mY3jR3.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a5);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a5 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, uvR31TdEszJ2B0a3, mY3jR3.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, rkdvoZZDWsfFRp6, mY3jR3.dUI84());
                function2AXYSYCVY5 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a5.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a5.sgXstV(), Integer.valueOf(iEszJ2B0a5))) {
                    sFMiYaEszJ2B0a5.z3luKc(Integer.valueOf(iEszJ2B0a5));
                    sFMiYaEszJ2B0a5.eLbhX59K(Integer.valueOf(iEszJ2B0a5), function2AXYSYCVY5);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, jqavhOsx7Pl0E5, mY3jR3.osx7Pl0E());
                androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh4, 0.0f, 1, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.ivfTYNl(), mY3jR2.q1ORKN(), sFMiYaMK94T, 6);
                iEszJ2B0a6 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn);
                function0EszJ2B0a6 = mY3jR3.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a6);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a6 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a6, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a6, rkdvoZZDWsfFRp7, mY3jR3.dUI84());
                function2AXYSYCVY6 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a6.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a6.sgXstV(), Integer.valueOf(iEszJ2B0a6))) {
                    sFMiYaEszJ2B0a6.z3luKc(Integer.valueOf(iEszJ2B0a6));
                    sFMiYaEszJ2B0a6.eLbhX59K(Integer.valueOf(iEszJ2B0a6), function2AXYSYCVY6);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a6, jqavhOsx7Pl0E6, mY3jR3.osx7Pl0E());
                bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR2.q1ORKN(), sFMiYaMK94T, 0);
                iEszJ2B0a7 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp8 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR4);
                function0EszJ2B0a7 = mY3jR3.eszJ2B0a();
                if (sFMiYaMK94T.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYaMK94T.rjljd6i();
                if (sFMiYaMK94T.eImdmIyv()) {
                    sFMiYaMK94T.rrOpSI(function0EszJ2B0a7);
                } else {
                    sFMiYaMK94T.ivfTYNl();
                }
                sFMiYaEszJ2B0a7 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a7, uvR31TdAXYSYCVY2, mY3jR3.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a7, rkdvoZZDWsfFRp8, mY3jR3.dUI84());
                function2AXYSYCVY7 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a7.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a7.sgXstV(), Integer.valueOf(iEszJ2B0a7))) {
                    sFMiYaEszJ2B0a7.z3luKc(Integer.valueOf(iEszJ2B0a7));
                    sFMiYaEszJ2B0a7.eLbhX59K(Integer.valueOf(iEszJ2B0a7), function2AXYSYCVY7);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a7, jqavhOsx7Pl0E7, mY3jR3.osx7Pl0E());
                androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(bcXKTU.eLbhX59K(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR4, mY3jR2.qLLw0g(), false, 2, null), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 10, null), mY3jR2.rjljd6i()), "mlp-chat-split-me-creator-title");
                String strJAM6dcNA = message.jAM6dcNA();
                androidx.compose.ui.text.ZTkvew3 zTkvew3Z3luKc = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).z3luKc();
                i29 = Kc.AAnYcst.textNeutralStrong;
                long jEszJ2B0a2 = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(i29, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
                androidx.compose.ui.text.style.JQAVH.MY3jR mY3jR5 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY;
                androidx.compose.material.HTDmd.aXYSYCVY(strJAM6dcNA, jqavhEszJ2B0a2, jEszJ2B0a2, 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(mY3jR5.osx7Pl0E()), 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, zTkvew3Z3luKc, sFMiYaMK94T, 0, 3120, 54776);
                sFMiYa2 = sFMiYaMK94T;
                sFMiYa2.rJCQt16(-1272484213);
                splitStatus2 = SplitStatus.PAID;
                if (splitStatus == splitStatus2) {
                    i30 = i29;
                    androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.txn_success_themed, sFMiYa2, 0), null, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(bcXKTU.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(f12)), mY3jR2.rjljd6i()), "mlp-chat-split-me-creator-split-paid-icon"), null, null, 0.0f, null, sFMiYa2, 48, 120);
                    sFMiYa2 = sFMiYa2;
                } else {
                    i30 = i29;
                }
                sFMiYa2.uYRSwDm();
                sFMiYa2.dUI84();
                sFMiYa3 = sFMiYa2;
                androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.chevron_right, sFMiYa2, 0), null, bcXKTU.eLbhX59K(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR4, mY3jR2.zPJpxWz(), false, 2, null), fxz8mb.GU39Hcg.qLLw0g(6), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 10, null), mY3jR2.rjljd6i()), null, null, 0.0f, androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(i30, sFMiYa2, 0), sFMiYa2, 0), 0, 2, null), sFMiYa3, 48, 56);
                sFMiYa3.dUI84();
                sFMiYa3.rJCQt16(5004770);
                if ((i22 & 112) == 32) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                Object objSgXstV4 = sFMiYa3.sgXstV();
                if (!z12 || objSgXstV4 == mY3jR.eszJ2B0a()) {
                    u080f = message;
                    i31 = 2;
                    obj = null;
                    objIvfTYNl = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(oqgjooY(u080f, message.q1ORKN()), null, 2, null);
                    sFMiYa3.z3luKc(objIvfTYNl);
                } else {
                    u080f = message;
                    objIvfTYNl = objSgXstV4;
                    i31 = 2;
                    obj = null;
                }
                sFMiYa3.uYRSwDm();
                QwG7ExJ.uYRSwDm(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR4, mY3jR2.qLLw0g(), false, i31, obj), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 8, null), "TAG_SplitAmount"), eTQUrp((androidx.compose.runtime.FjjWA4N) objIvfTYNl), u080f.qLLw0g(), 3, yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(i30, sFMiYa3, 0), sFMiYa3, 0), sFMiYa3, 3072);
                sFMiYa3.rJCQt16(-1309656718);
                if (strHtsFy != null || StringsKt.isBlank(strHtsFy)) {
                    sFMiYa4 = sFMiYa3;
                } else {
                    androidx.compose.material.HTDmd.aXYSYCVY(strHtsFy, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR4, mY3jR2.qLLw0g(), false, 2, null), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 8, null), "mlp-chat-split-me-creator-split-paid-description"), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textUniversalInverseStrong, sFMiYa3, 0), sFMiYa3, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa3.gA0EO(Xc.XbU7b.uYRSwDm())).bsO5Vo(), sFMiYa3, 48, 0, 65528);
                    sFMiYa4 = sFMiYa3;
                }
                sFMiYa4.uYRSwDm();
                sFMiYa4.rJCQt16(-1309629857);
                rkdvoZZDWsfFRp = u080f.zDWsfFRp();
                if (rkdvoZZDWsfFRp != null) {
                    strAXYSYCVY = rkdvoZZDWsfFRp.aXYSYCVY();
                } else {
                    strAXYSYCVY = null;
                }
                if (strAXYSYCVY == null && Intrinsics.areEqual(u080f.zDWsfFRp().aXYSYCVY(), "1")) {
                    androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(jqavh4, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f12), 0.0f, 0.0f, 13, null);
                    jqavh5 = jqavh4;
                    sFMiYa4.rJCQt16(5004770);
                    boolean z13 = (i27 & 896) == 256;
                    Object objSgXstV5 = sFMiYa4.sgXstV();
                    if (z13 || objSgXstV5 == mY3jR.eszJ2B0a()) {
                        objSgXstV5 = new Function0() { // from class: com.paytm.android.chat.ui.components.message.OTtpwH
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ArqY6z.nyeBEo(addDescClick);
                            }
                        };
                        sFMiYa4.z3luKc(objSgXstV5);
                    }
                    sFMiYa4.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhUYRSwDm, false, null, null, (Function0) objSgXstV5, 7, null);
                    sFMiYa4.rJCQt16(1849434622);
                    Object objSgXstV6 = sFMiYa4.sgXstV();
                    if (objSgXstV6 == mY3jR.eszJ2B0a()) {
                        objSgXstV6 = new Function1() { // from class: com.paytm.android.chat.ui.components.message.QeEV5ji
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return ArqY6z.wtGiK9b((androidx.compose.ui.semantics.XR9Xco) obj2);
                            }
                        };
                        sFMiYa4.z3luKc(objSgXstV6);
                    }
                    sFMiYa4.uYRSwDm();
                    androidx.compose.ui.JQAVH jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp, false, (Function1) objSgXstV6, 1, null);
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY3 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR2.rjljd6i(), sFMiYa4, 48);
                    int iEszJ2B0a10 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa4, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp9 = sFMiYa4.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E8 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa4, jqavhZDWsfFRp2);
                    Function0 function0EszJ2B0a10 = mY3jR3.eszJ2B0a();
                    if (sFMiYa4.eTQUrp() == null) {
                        androidx.compose.runtime.Lx1jI.eLbhX59K();
                    }
                    sFMiYa4.rjljd6i();
                    if (sFMiYa4.eImdmIyv()) {
                        sFMiYa4.rrOpSI(function0EszJ2B0a10);
                    } else {
                        sFMiYa4.ivfTYNl();
                    }
                    androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a10 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa4);
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a10, uvR31TdAXYSYCVY3, mY3jR3.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a10, rkdvoZZDWsfFRp9, mY3jR3.dUI84());
                    Function2 function2AXYSYCVY10 = mY3jR3.aXYSYCVY();
                    if (sFMiYaEszJ2B0a10.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a10.sgXstV(), Integer.valueOf(iEszJ2B0a10))) {
                        sFMiYaEszJ2B0a10.z3luKc(Integer.valueOf(iEszJ2B0a10));
                        sFMiYaEszJ2B0a10.eLbhX59K(Integer.valueOf(iEszJ2B0a10), function2AXYSYCVY10);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a10, jqavhOsx7Pl0E8, mY3jR3.osx7Pl0E());
                    androidx.compose.runtime.SFMiYa sFMiYa9 = sFMiYa4;
                    androidx.compose.material.HTDmd.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_split_add_description, sFMiYa4, 0), androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(bcXKTU.eLbhX59K(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR4, mY3jR2.qLLw0g(), false, 2, null), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, fxz8mb.GU39Hcg.qLLw0g(4), 0.0f, 10, null), mY3jR2.rjljd6i()), "mlp-chat-split-me-creator-split-paid-description"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYa4.gA0EO(Xc.XbU7b.uYRSwDm())).bsO5Vo(), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textNeutralMedium, sFMiYa4, 0), sFMiYa4, 0), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYa9, 0, 0, 65532);
                    sFMiYa5 = sFMiYa9;
                    androidx.compose.material.FsJiNjAN.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.edit, sFMiYa5, 0), null, bcXKTU.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(14)), mY3jR2.rjljd6i()), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.iconPrimaryStrong, sFMiYa5, 0), sFMiYa5, 0), sFMiYa5, 48, 0);
                    androidx.compose.material.HTDmd.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_split_edit, sFMiYa5, 0), androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(bcXKTU.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR4, mY3jR2.qLLw0g(), false, 2, null), mY3jR2.rjljd6i()), "mlp-chat-split-me-creator-split-paid-description"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYa5.gA0EO(Xc.XbU7b.uYRSwDm())).bsO5Vo(), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textPrimaryStrong, sFMiYa5, 0), sFMiYa5, 0), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYa9, 0, 0, 65532);
                    sFMiYa5.dUI84();
                } else {
                    jqavh5 = jqavh4;
                    sFMiYa5 = sFMiYa4;
                }
                sFMiYa5.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhUYRSwDm2 = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR4, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f12), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 8, null);
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY4 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.ivfTYNl(), mY3jR2.q1ORKN(), sFMiYa5, 6);
                iEszJ2B0a8 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa5, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp10 = sFMiYa5.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E9 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa5, jqavhUYRSwDm2);
                function0EszJ2B0a8 = mY3jR3.eszJ2B0a();
                if (sFMiYa5.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa5.rjljd6i();
                if (sFMiYa5.eImdmIyv()) {
                    sFMiYa5.rrOpSI(function0EszJ2B0a8);
                } else {
                    sFMiYa5.ivfTYNl();
                }
                sFMiYaEszJ2B0a8 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa5);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a8, uvR31TdAXYSYCVY4, mY3jR3.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a8, rkdvoZZDWsfFRp10, mY3jR3.dUI84());
                function2AXYSYCVY8 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a8.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a8.sgXstV(), Integer.valueOf(iEszJ2B0a8))) {
                    sFMiYaEszJ2B0a8.z3luKc(Integer.valueOf(iEszJ2B0a8));
                    sFMiYaEszJ2B0a8.eLbhX59K(Integer.valueOf(iEszJ2B0a8), function2AXYSYCVY8);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a8, jqavhOsx7Pl0E9, mY3jR3.osx7Pl0E());
                if (splitProgress.length() > 0 || splitStatus == splitStatus2) {
                    i32 = 
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0cf4: MOVE (r32v6 'i32' int) = (r62v0 int) in method: com.paytm.android.chat.ui.components.message.ArqY6z.mK94T(androidx.compose.ui.JQAVH, com.paytm.android.chat.data.models.messages.W7Cnq5$U080F, boolean, boolean, com.paytm.android.chat.data.models.messages.SplitStatus, java.lang.String, com.paytm.android.chat.utils.ChatMessageState, java.lang.String, java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.SFMiYa, int, int, int):void, file: classes9.dex
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                        	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                        	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                        	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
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
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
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
                        Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r62v0 int
                        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                        */
                    /*
                        Method dump skipped, instruction units count: 3878
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.paytm.android.chat.ui.components.message.ArqY6z.mK94T(androidx.compose.ui.JQAVH, com.paytm.android.chat.data.models.messages.W7Cnq5$U080F, boolean, boolean, com.paytm.android.chat.data.models.messages.SplitStatus, java.lang.String, com.paytm.android.chat.utils.ChatMessageState, java.lang.String, java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.SFMiYa, int, int, int):void");
                }

                public static final void myMyVU(androidx.compose.runtime.FjjWA4N fjjWA4N, float f10) {
                    fjjWA4N.setValue(fxz8mb.GU39Hcg.oZ7qYn(f10));
                }

                public static final void n84TFkA9(androidx.compose.runtime.FjjWA4N fjjWA4N, float f10) {
                    fjjWA4N.setValue(fxz8mb.GU39Hcg.oZ7qYn(f10));
                }

                public static final Unit nyeBEo(Function0 function0) {
                    function0.invoke();
                    return Unit.INSTANCE;
                }

                public static final String oqgjooY(com.paytm.android.chat.data.models.messages.W7Cnq5.VVpVRy splitMessage, double d10) {
                    Intrinsics.checkNotNullParameter(splitMessage, "splitMessage");
                    if (!splitMessage.eLbhX59K()) {
                        return com.paytm.android.chat.utils.GU39Hcg.eszJ2B0a.aXYSYCVY(String.valueOf(d10));
                    }
                    com.paytm.android.chat.utils.GU39Hcg gU39Hcg = com.paytm.android.chat.utils.GU39Hcg.eszJ2B0a;
                    com.paytm.android.chat.data.models.messages.RkdvoZ rkdvoZZDWsfFRp = splitMessage.zDWsfFRp();
                    return gU39Hcg.aXYSYCVY(String.valueOf(rkdvoZZDWsfFRp != null ? rkdvoZZDWsfFRp.eszJ2B0a() : null));
                }

                public static final float oyaOvpOs(androidx.compose.runtime.FjjWA4N fjjWA4N) {
                    return ((fxz8mb.GU39Hcg) fjjWA4N.getValue()).rJCQt16();
                }

                public static final void rrOpSI(androidx.compose.runtime.FjjWA4N fjjWA4N, float f10) {
                    fjjWA4N.setValue(fxz8mb.GU39Hcg.oZ7qYn(f10));
                }

                public static final void rtsRj(androidx.compose.ui.JQAVH jqavh, final com.paytm.android.chat.data.models.messages.W7Cnq5.SFMiYa message, final boolean z10, final String time, String messageIdToHighlight, final Function0 onSplitCardClick, Function0 removeMesageIdToHighlight, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
                    int i12;
                    androidx.compose.ui.JQAVH jqavh2;
                    int i13;
                    androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8;
                    int i14;
                    float fQLLw0g;
                    final String str;
                    final Function0 function0;
                    androidx.compose.runtime.SFMiYa sFMiYa2;
                    Intrinsics.checkNotNullParameter(message, "message");
                    Intrinsics.checkNotNullParameter(time, "time");
                    Intrinsics.checkNotNullParameter(messageIdToHighlight, "messageIdToHighlight");
                    Intrinsics.checkNotNullParameter(onSplitCardClick, "onSplitCardClick");
                    Intrinsics.checkNotNullParameter(removeMesageIdToHighlight, "removeMesageIdToHighlight");
                    androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1643493572);
                    int i15 = i11 & 1;
                    if (i15 != 0) {
                        jqavh2 = jqavh;
                        i13 = i10 | 6;
                        i12 = 32;
                    } else if ((i10 & 6) == 0) {
                        i12 = 32;
                        jqavh2 = jqavh;
                        i13 = i10 | (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2);
                    } else {
                        i12 = 32;
                        jqavh2 = jqavh;
                        i13 = i10;
                    }
                    if ((i11 & 2) != 0) {
                        i13 |= 48;
                    } else if ((i10 & 48) == 0) {
                        i13 |= sFMiYaMK94T.mTWLV(message) ? i12 : 16;
                    }
                    int i16 = i13;
                    if ((i11 & 4) != 0) {
                        i16 |= 384;
                    } else if ((i10 & 384) == 0) {
                        i16 |= sFMiYaMK94T.rtsRj(z10) ? 256 : 128;
                    }
                    if ((i11 & 8) != 0) {
                        i16 |= 3072;
                    } else if ((i10 & 3072) == 0) {
                        i16 |= sFMiYaMK94T.mTWLV(time) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    if ((i11 & 16) != 0) {
                        i16 |= 24576;
                    } else if ((i10 & 24576) == 0) {
                        i16 |= sFMiYaMK94T.mTWLV(messageIdToHighlight) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
                    }
                    if ((i11 & 32) != 0) {
                        i16 |= 196608;
                    } else if ((i10 & 196608) == 0) {
                        i16 |= sFMiYaMK94T.aNB31q(onSplitCardClick) ? 131072 : 65536;
                    }
                    if ((i11 & 64) != 0) {
                        i16 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        i16 |= sFMiYaMK94T.aNB31q(removeMesageIdToHighlight) ? 1048576 : 524288;
                    }
                    if ((599187 & i16) == 599186 && sFMiYaMK94T.aXYSYCVY()) {
                        sFMiYaMK94T.qLLw0g();
                        function0 = removeMesageIdToHighlight;
                        str = messageIdToHighlight;
                        sFMiYa2 = sFMiYaMK94T;
                    } else {
                        if (i15 != 0) {
                            jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1643493572, i16, -1, "com.paytm.android.chat.ui.components.message.SplitMessageDeactivated (SplitMessage.kt:715)");
                        }
                        final fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
                        final Context context = (Context) sFMiYaMK94T.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
                        float fWsnPLH = lNd998w.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(24));
                        float f10 = 8;
                        float fWsnPLH2 = lNd998w.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(f10));
                        float f11 = 12;
                        float fWsnPLH3 = lNd998w.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(f11));
                        float f12 = 16;
                        float fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(f12);
                        float fQLLw0g3 = fxz8mb.GU39Hcg.qLLw0g(80);
                        String strHtsFy = htsFy(message);
                        boolean zAreEqual = Intrinsics.areEqual(messageIdToHighlight, message.zPJpxWz());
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
                        androidx.compose.ui.JQAVH jqavhETQUrp = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, interfaceC0503RFQ3AA8), interfaceC0503RFQ3AA8, false, 3, interfaceC0503RFQ3AA8);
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
                        int i17 = i16;
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR3.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
                        Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
                        androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
                        androidx.compose.ui.JQAVH jqavhETQUrp2 = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh2, 0.0f, 1, null), null, false, 3, null);
                        sFMiYaMK94T.rJCQt16(-1633490746);
                        boolean zMTWLV = sFMiYaMK94T.mTWLV(lNd998w);
                        Object objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (zMTWLV || objSgXstV2 == mY3jR.eszJ2B0a()) {
                            objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.components.message.MNBnd
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ArqY6z.bsO5Vo(lNd998w, fjjWA4N, (androidx.compose.ui.JQAVH) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhVY04b = NZ3tK.vY04b(jqavhETQUrp2, zAreEqual, (Function1) objSgXstV2);
                        if (z10) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(f10);
                            i14 = 2;
                        } else {
                            i14 = 2;
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(2);
                        }
                        androidx.compose.ui.JQAVH jqavhUTIfLNK0 = androidx.compose.foundation.layout.Db8eU7XV.uTIfLNK0(jqavhVY04b, fQLLw0g2, fQLLw0g, fQLLw0g3, fxz8mb.GU39Hcg.qLLw0g(i14));
                        androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstQLLw0g = mY3jR2.qLLw0g();
                        androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                        androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), aAnYcstQLLw0g, sFMiYaMK94T, 48);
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
                        androidx.compose.ui.RFQ3AA8 rfq3aa8Osx7Pl0E = mY3jR2.osx7Pl0E();
                        androidx.compose.ui.JQAVH.MY3jR mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.foundation.layout.CWlPQz9u.aXYSYCVY(mY3jR4, androidx.compose.foundation.layout.FsJiNjAN.Min);
                        androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(rfq3aa8Osx7Pl0E, false);
                        int iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY);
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
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn2, mY3jR3.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR3.dUI84());
                        Function2 function2AXYSYCVY3 = mY3jR3.aXYSYCVY();
                        if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                            sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                            sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR3.osx7Pl0E());
                        float f13 = 1;
                        androidx.compose.ui.JQAVH jqavh3 = jqavh2;
                        androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uTIfLNK0(com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(com.paytm.android.chat.utils.compose.LNd998w.osx7Pl0E(androidx.compose.foundation.layout.Wg91SLQ.eImdmIyv(androidx.compose.foundation.layout.CWlPQz9u.aXYSYCVY(mY3jR4, androidx.compose.foundation.layout.FsJiNjAN.Max), fxz8mb.GU39Hcg.qLLw0g(231), 0.0f, 2, null), false, z10, yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.backgroundNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), fWsnPLH, fWsnPLH2, fWsnPLH3, fxz8mb.GU39Hcg.qLLw0g(f13), (256 & 256) != 0 ? false : false), false, null, onSplitCardClick, 3, null), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f12), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f12)), "mlp-chat-split-message-deactivated");
                        androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR2.qLLw0g(), sFMiYaMK94T, 0);
                        int iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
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
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdEszJ2B0a2, mY3jR3.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp4, mY3jR3.dUI84());
                        Function2 function2AXYSYCVY4 = mY3jR3.aXYSYCVY();
                        if (sFMiYaEszJ2B0a4.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a4.sgXstV(), Integer.valueOf(iEszJ2B0a4))) {
                            sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                            sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E4, mY3jR3.osx7Pl0E());
                        androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
                        androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.ivfTYNl(), mY3jR2.rjljd6i(), sFMiYaMK94T, 54);
                        int iEszJ2B0a5 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn);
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
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, jqavhOsx7Pl0E5, mY3jR3.osx7Pl0E());
                        androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                        androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR4, mY3jR2.qLLw0g(), false, 2, null), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 10, null), "mlp-chat-split-message-deactivated-title");
                        String strUYRSwDm = message.uYRSwDm();
                        androidx.compose.ui.text.ZTkvew3 zTkvew3Z3luKc = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).z3luKc();
                        int i18 = Kc.AAnYcst.textNeutralStrong;
                        androidx.compose.material.HTDmd.aXYSYCVY(strUYRSwDm, jqavhEszJ2B0a2, yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(i18, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.osx7Pl0E()), 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, zTkvew3Z3luKc, sFMiYaMK94T, 48, 3120, 54776);
                        androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.chevron_right, sFMiYaMK94T, 0), null, androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR4, mY3jR2.zPJpxWz(), false, 2, null), fxz8mb.GU39Hcg.qLLw0g(6), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 10, null), null, null, 0.0f, androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0, 2, null), sFMiYaMK94T, 432, 56);
                        sFMiYaMK94T.dUI84();
                        androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR4, mY3jR2.qLLw0g(), false, 2, null), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 10, null), "TAG_SplitAmount");
                        String strOqgjooY = oqgjooY(message, message.q1ORKN());
                        int iQLLw0g = message.qLLw0g();
                        message.eLbhX59K();
                        QwG7ExJ.uYRSwDm(jqavhEszJ2B0a3, strOqgjooY, iQLLw0g, 3, yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(i18, sFMiYaMK94T, 0), sFMiYaMK94T, 0), sFMiYaMK94T, 3078);
                        sFMiYaMK94T.rJCQt16(1322595185);
                        if (strHtsFy != null && !StringsKt.isBlank(strHtsFy)) {
                            androidx.compose.material.HTDmd.aXYSYCVY(strHtsFy, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR4, mY3jR2.qLLw0g(), false, 2, null), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 8, null), "mlp-chat-split-message-deactivated-description"), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(i18, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), sFMiYaMK94T, 48, 0, 65528);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR4, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 8, null);
                        androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR2.qLLw0g(), sFMiYaMK94T, 0);
                        int iEszJ2B0a6 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm);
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
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a6, uvR31TdEszJ2B0a3, mY3jR3.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a6, rkdvoZZDWsfFRp6, mY3jR3.dUI84());
                        Function2 function2AXYSYCVY6 = mY3jR3.aXYSYCVY();
                        if (sFMiYaEszJ2B0a6.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a6.sgXstV(), Integer.valueOf(iEszJ2B0a6))) {
                            sFMiYaEszJ2B0a6.z3luKc(Integer.valueOf(iEszJ2B0a6));
                            sFMiYaEszJ2B0a6.eLbhX59K(Integer.valueOf(iEszJ2B0a6), function2AXYSYCVY6);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a6, jqavhOsx7Pl0E6, mY3jR3.osx7Pl0E());
                        final C0PPI c0ppiEszJ2B0a = C0PPI.eszJ2B0a.eszJ2B0a(new float[]{10.0f, 10.0f}, 0.0f);
                        androidx.compose.ui.JQAVH jqavhEszJ2B0a4 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR4, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f13)), "TAG_DashedLine");
                        sFMiYaMK94T.rJCQt16(-1633490746);
                        boolean zANB31q = sFMiYaMK94T.aNB31q(context) | sFMiYaMK94T.aNB31q(c0ppiEszJ2B0a);
                        Object objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (zANB31q || objSgXstV3 == mY3jR.eszJ2B0a()) {
                            objSgXstV3 = new Function1() { // from class: com.paytm.android.chat.ui.components.message.XaeRKn
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ArqY6z.c1pvtY(context, c0ppiEszJ2B0a, (androidx.compose.ui.graphics.drawscope.XbU7b) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.foundation.Bv3FS.eszJ2B0a(jqavhEszJ2B0a4, (Function1) objSgXstV3, sFMiYaMK94T, 6);
                        androidx.compose.material.HTDmd.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_split_account_deactivated_desc, sFMiYaMK94T, 0), androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR4, mY3jR2.qLLw0g(), false, 2, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, 0.0f, 13, null), "mlp-chat-split-message-deactivated-description-2"), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(i18, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), sFMiYaMK94T, 48, 0, 65528);
                        sFMiYaMK94T.dUI84();
                        JmXmcSi.uYRSwDm(o5z56vt6.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR4, null, false, 3, null), mY3jR2.zPJpxWz()), time, null, false, false, yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(i18, sFMiYaMK94T, 0), sFMiYaMK94T, 0), sFMiYaMK94T, ((i17 >> 6) & 112) | SDKConstants.REQUEST_CODE_SECURITY_SHIELD, 16);
                        sFMiYaMK94T.dUI84();
                        sFMiYaMK94T.dUI84();
                        sFMiYaMK94T.dUI84();
                        str = messageIdToHighlight;
                        function0 = removeMesageIdToHighlight;
                        androidx.compose.animation.HicDZW.osx7Pl0E(zAreEqual, null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-742379870, true, new MY3jR(str, function0, fjjWA4N), sFMiYaMK94T, 54), sFMiYaMK94T, 200064, 18);
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.dUI84();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        jqavh2 = jqavh3;
                    }
                    androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        final androidx.compose.ui.JQAVH jqavh4 = jqavh2;
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.F2eIDhA8
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ArqY6z.eImdmIyv(jqavh4, message, z10, time, str, onSplitCardClick, function0, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }

                public static final Unit sMxPLer(fxz8mb.LNd998w lNd998w, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.ui.layout.Jg4Z0Io9 it2) {
                    Intrinsics.checkNotNullParameter(it2, "it");
                    n84TFkA9(fjjWA4N, lNd998w.n84TFkA9(fxz8mb.NUIvmoc.osx7Pl0E(it2.aXYSYCVY())));
                    return Unit.INSTANCE;
                }

                public static final void sVizei(androidx.compose.ui.JQAVH jqavh, final com.paytm.android.chat.data.models.messages.W7Cnq5.Gyx10a message, final boolean z10, String messageIdToHighlight, MessagePaymentStatus messagePaymentStatus, SplitStatus splitStatus, final String time, final boolean z11, final Function0 onSplitCardClick, final Function0 onPayClick, Function0 function0, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11, final int i12) {
                    androidx.compose.ui.JQAVH jqavh2;
                    int i13;
                    int i14;
                    int i15;
                    int i16;
                    float fQLLw0g;
                    SplitStatus splitStatus2;
                    MessagePaymentStatus messagePaymentStatus2;
                    androidx.compose.runtime.SFMiYa sFMiYa2;
                    final String str;
                    final androidx.compose.ui.JQAVH jqavh3;
                    final MessagePaymentStatus messagePaymentStatus3;
                    Function0 removeMesageIdToHighlight = function0;
                    Intrinsics.checkNotNullParameter(message, "message");
                    Intrinsics.checkNotNullParameter(messageIdToHighlight, "messageIdToHighlight");
                    Intrinsics.checkNotNullParameter(splitStatus, "splitStatus");
                    Intrinsics.checkNotNullParameter(time, "time");
                    Intrinsics.checkNotNullParameter(onSplitCardClick, "onSplitCardClick");
                    Intrinsics.checkNotNullParameter(onPayClick, "onPayClick");
                    Intrinsics.checkNotNullParameter(removeMesageIdToHighlight, "removeMesageIdToHighlight");
                    androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(1558875801);
                    int i17 = i12 & 1;
                    if (i17 != 0) {
                        jqavh2 = jqavh;
                        i14 = i10 | 6;
                        i13 = 2;
                    } else {
                        jqavh2 = jqavh;
                        if ((i10 & 6) == 0) {
                            i13 = 2;
                            i14 = i10 | (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2);
                        } else {
                            i13 = 2;
                            i14 = i10;
                        }
                    }
                    if ((i12 & 2) != 0) {
                        i14 |= 48;
                    } else if ((i10 & 48) == 0) {
                        i14 |= sFMiYaMK94T.mTWLV(message) ? 32 : 16;
                    }
                    int i18 = i14;
                    if ((i12 & 4) != 0) {
                        i18 |= 384;
                    } else if ((i10 & 384) == 0) {
                        i18 |= sFMiYaMK94T.rtsRj(z10) ? 256 : 128;
                    }
                    if ((i12 & 8) != 0) {
                        i18 |= 3072;
                    } else if ((i10 & 3072) == 0) {
                        i18 |= sFMiYaMK94T.mTWLV(messageIdToHighlight) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    int i19 = i12 & 16;
                    if (i19 != 0) {
                        i18 |= 24576;
                    } else if ((i10 & 24576) == 0) {
                        i18 |= sFMiYaMK94T.n84TFkA9(messagePaymentStatus == null ? -1 : messagePaymentStatus.ordinal()) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
                    }
                    if ((i12 & 32) != 0) {
                        i18 |= 196608;
                    } else if ((i10 & 196608) == 0) {
                        i18 |= sFMiYaMK94T.n84TFkA9(splitStatus.ordinal()) ? 131072 : 65536;
                    }
                    if ((i12 & 64) != 0) {
                        i18 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        i18 |= sFMiYaMK94T.mTWLV(time) ? 1048576 : 524288;
                    }
                    if ((128 & i12) != 0) {
                        i18 |= 12582912;
                    } else if ((i10 & 12582912) == 0) {
                        i18 |= sFMiYaMK94T.rtsRj(z11) ? 8388608 : 4194304;
                    }
                    if ((256 & i12) != 0) {
                        i18 |= 100663296;
                    } else if ((i10 & 100663296) == 0) {
                        i18 |= sFMiYaMK94T.aNB31q(onSplitCardClick) ? 67108864 : 33554432;
                    }
                    if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        i18 |= 805306368;
                    } else if ((i10 & 805306368) == 0) {
                        i18 |= sFMiYaMK94T.aNB31q(onPayClick) ? 536870912 : 268435456;
                    }
                    if ((1024 & i12) != 0) {
                        i15 = i11 | 6;
                    } else if ((i11 & 6) == 0) {
                        i15 = i11 | (sFMiYaMK94T.aNB31q(removeMesageIdToHighlight) ? 4 : i13);
                    } else {
                        i15 = i11;
                    }
                    if ((i18 & 306783379) == 306783378 && (i15 & 3) == i13 && sFMiYaMK94T.aXYSYCVY()) {
                        sFMiYaMK94T.qLLw0g();
                        messagePaymentStatus3 = messagePaymentStatus;
                        str = messageIdToHighlight;
                        splitStatus2 = splitStatus;
                        jqavh3 = jqavh2;
                        sFMiYa2 = sFMiYaMK94T;
                    } else {
                        androidx.compose.ui.JQAVH jqavh4 = i17 != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh2;
                        MessagePaymentStatus messagePaymentStatus4 = i19 != 0 ? MessagePaymentStatus.IDLE : messagePaymentStatus;
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(1558875801, i18, i15, "com.paytm.android.chat.ui.components.message.SplitMessageOther (SplitMessage.kt:395)");
                        }
                        final fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
                        float fWsnPLH = lNd998w.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(24));
                        float f10 = 8;
                        MessagePaymentStatus messagePaymentStatus5 = messagePaymentStatus4;
                        float fWsnPLH2 = lNd998w.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(f10));
                        float f11 = 12;
                        float fWsnPLH3 = lNd998w.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(f11));
                        float f12 = 16;
                        float fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(f12);
                        float fQLLw0g3 = fxz8mb.GU39Hcg.qLLw0g(80);
                        boolean zAreEqual = Intrinsics.areEqual(messageIdToHighlight, message.zPJpxWz());
                        sFMiYaMK94T.rJCQt16(1849434622);
                        Object objSgXstV = sFMiYaMK94T.sgXstV();
                        androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV == mY3jR.eszJ2B0a()) {
                            objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(0)), null, 2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV);
                        }
                        final androidx.compose.runtime.FjjWA4N fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                        String strHtsFy = htsFy(message);
                        androidx.compose.ui.JQAVH jqavhETQUrp = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh4, 0.0f, 1, null), null, false, 3, null);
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
                        sFMiYaMK94T.rJCQt16(-1633490746);
                        boolean zMTWLV = sFMiYaMK94T.mTWLV(lNd998w);
                        Object objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (zMTWLV || objSgXstV2 == mY3jR.eszJ2B0a()) {
                            objSgXstV2 = new Function1() { // from class: com.paytm.android.chat.ui.components.message.FOuNY
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ArqY6z.hOK23P5(lNd998w, fjjWA4N, (androidx.compose.ui.JQAVH) obj);
                                }
                            };
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhVY04b = NZ3tK.vY04b(jqavhETQUrp2, zAreEqual, (Function1) objSgXstV2);
                        if (z10) {
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(f10);
                            i16 = 2;
                        } else {
                            i16 = 2;
                            fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(2);
                        }
                        androidx.compose.ui.JQAVH jqavhUTIfLNK0 = androidx.compose.foundation.layout.Db8eU7XV.uTIfLNK0(jqavhVY04b, fQLLw0g2, fQLLw0g, fQLLw0g3, fxz8mb.GU39Hcg.qLLw0g(i16));
                        androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstQLLw0g = mY3jR2.qLLw0g();
                        androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                        androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), aAnYcstQLLw0g, sFMiYaMK94T, 48);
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
                        androidx.compose.ui.RFQ3AA8 rfq3aa8Osx7Pl0E = mY3jR2.osx7Pl0E();
                        androidx.compose.ui.JQAVH.MY3jR mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.foundation.layout.CWlPQz9u.aXYSYCVY(mY3jR4, androidx.compose.foundation.layout.FsJiNjAN.Min);
                        androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(rfq3aa8Osx7Pl0E, false);
                        int iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhAXYSYCVY);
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
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdOZ7qYn2, mY3jR3.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR3.dUI84());
                        Function2 function2AXYSYCVY3 = mY3jR3.aXYSYCVY();
                        if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                            sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                            sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR3.osx7Pl0E());
                        androidx.compose.ui.JQAVH jqavh5 = jqavh4;
                        int i20 = i18;
                        androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uTIfLNK0(com.paytm.android.chat.utils.compose.LNd998w.q1ORKN(com.paytm.android.chat.utils.compose.LNd998w.osx7Pl0E(androidx.compose.foundation.layout.Wg91SLQ.eImdmIyv(androidx.compose.foundation.layout.CWlPQz9u.aXYSYCVY(mY3jR4, androidx.compose.foundation.layout.FsJiNjAN.Max), fxz8mb.GU39Hcg.qLLw0g(231), 0.0f, 2, null), false, z10, yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.surface2, sFMiYaMK94T, 0), sFMiYaMK94T, 0), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), fWsnPLH, fWsnPLH2, fWsnPLH3, fxz8mb.GU39Hcg.qLLw0g(1), (256 & 256) != 0 ? false : false), false, null, onSplitCardClick, 3, null), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f12), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f12)), "mlp-chat-split-message-other");
                        androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(n1vNRFSd.oZ7qYn(), mY3jR2.qLLw0g(), sFMiYaMK94T, 0);
                        int iEszJ2B0a4 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhEszJ2B0a);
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
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, uvR31TdEszJ2B0a2, mY3jR3.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, rkdvoZZDWsfFRp4, mY3jR3.dUI84());
                        Function2 function2AXYSYCVY4 = mY3jR3.aXYSYCVY();
                        if (sFMiYaEszJ2B0a4.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a4.sgXstV(), Integer.valueOf(iEszJ2B0a4))) {
                            sFMiYaEszJ2B0a4.z3luKc(Integer.valueOf(iEszJ2B0a4));
                            sFMiYaEszJ2B0a4.eLbhX59K(Integer.valueOf(iEszJ2B0a4), function2AXYSYCVY4);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a4, jqavhOsx7Pl0E4, mY3jR3.osx7Pl0E());
                        androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh5, 0.0f, 1, null);
                        androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.ivfTYNl(), mY3jR2.rjljd6i(), sFMiYaMK94T, 54);
                        int iEszJ2B0a5 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn);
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
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a5, jqavhOsx7Pl0E5, mY3jR3.osx7Pl0E());
                        androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                        androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR2.rjljd6i(), sFMiYaMK94T, 48);
                        int iEszJ2B0a6 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, mY3jR4);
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
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a6, uvR31TdAXYSYCVY2, mY3jR3.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a6, rkdvoZZDWsfFRp6, mY3jR3.dUI84());
                        Function2 function2AXYSYCVY6 = mY3jR3.aXYSYCVY();
                        if (sFMiYaEszJ2B0a6.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a6.sgXstV(), Integer.valueOf(iEszJ2B0a6))) {
                            sFMiYaEszJ2B0a6.z3luKc(Integer.valueOf(iEszJ2B0a6));
                            sFMiYaEszJ2B0a6.eLbhX59K(Integer.valueOf(iEszJ2B0a6), function2AXYSYCVY6);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a6, jqavhOsx7Pl0E6, mY3jR3.osx7Pl0E());
                        androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR4, mY3jR2.qLLw0g(), false, 2, null), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 10, null), "mlp-chat-split-message-other-title");
                        String strRtsRj = message.rtsRj();
                        int i21 = Kc.AAnYcst.textNeutralStrong;
                        androidx.compose.material.HTDmd.aXYSYCVY(strRtsRj, jqavhEszJ2B0a2, yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(i21, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, androidx.compose.ui.text.style.JQAVH.oZ7qYn(androidx.compose.ui.text.style.JQAVH.aXYSYCVY.osx7Pl0E()), 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).z3luKc(), sFMiYaMK94T, 48, 3120, 54776);
                        sFMiYaMK94T.rJCQt16(-846299654);
                        SplitStatus splitStatus3 = SplitStatus.PAID;
                        if (splitStatus == splitStatus3) {
                            androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.txn_success_themed, sFMiYaMK94T, 0), null, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(bcXKTU.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(f12)), mY3jR2.rjljd6i()), "mlp-chat-split-message-other-paid-icon"), null, null, 0.0f, null, sFMiYaMK94T, 48, 120);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.dUI84();
                        androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.chevron_right, sFMiYaMK94T, 0), null, androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR4, mY3jR2.zPJpxWz(), false, 2, null), fxz8mb.GU39Hcg.qLLw0g(6), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 10, null), null, null, 0.0f, androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.iconNeutralStrong, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0, 2, null), sFMiYaMK94T, 432, 56);
                        sFMiYaMK94T.dUI84();
                        QwG7ExJ.uYRSwDm(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR4, mY3jR2.qLLw0g(), false, 2, null), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 8, null), "TAG_SplitAmount"), oqgjooY(message, message.uYRSwDm()), message.uTIfLNK0(), 3, yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(message.eLbhX59K() ? Kc.AAnYcst.textUniversalInverseStrong : i21, sFMiYaMK94T, 0), sFMiYaMK94T, 0), sFMiYaMK94T, 3072);
                        sFMiYaMK94T.rJCQt16(1874294087);
                        if (strHtsFy != null && !StringsKt.isBlank(strHtsFy)) {
                            androidx.compose.material.HTDmd.aXYSYCVY(strHtsFy, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR4, mY3jR2.qLLw0g(), false, 2, null), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 8, null), "mlp-chat-split-message-other-description"), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(i21, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).rtsRj(), sFMiYaMK94T, 48, 0, 65528);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR4, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(19), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 8, null);
                        androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY3 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.ivfTYNl(), mY3jR2.eszJ2B0a(), sFMiYaMK94T, 54);
                        int iEszJ2B0a7 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhUYRSwDm);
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
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a7, uvR31TdAXYSYCVY3, mY3jR3.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a7, rkdvoZZDWsfFRp7, mY3jR3.dUI84());
                        Function2 function2AXYSYCVY7 = mY3jR3.aXYSYCVY();
                        if (sFMiYaEszJ2B0a7.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a7.sgXstV(), Integer.valueOf(iEszJ2B0a7))) {
                            sFMiYaEszJ2B0a7.z3luKc(Integer.valueOf(iEszJ2B0a7));
                            sFMiYaEszJ2B0a7.eLbhX59K(Integer.valueOf(iEszJ2B0a7), function2AXYSYCVY7);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a7, jqavhOsx7Pl0E7, mY3jR3.osx7Pl0E());
                        splitStatus2 = splitStatus;
                        if (!z11 || splitStatus2 == splitStatus3) {
                            messagePaymentStatus2 = messagePaymentStatus5;
                            sFMiYaMK94T.rJCQt16(-2093660887);
                            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(jqavh5, sFMiYaMK94T, i20 & 14);
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            sFMiYaMK94T.rJCQt16(-2094556415);
                            messagePaymentStatus2 = messagePaymentStatus5;
                            boolean zContains = CollectionsKt.contains(CollectionsKt.listOf((Object[]) new MessagePaymentStatus[]{MessagePaymentStatus.IN_PROGRESS, MessagePaymentStatus.PRE_PROCESSING_IN_PROGRESS}), messagePaymentStatus2);
                            PayButtonView.Type type = PayButtonView.Type.PAY_BUTTON;
                            PayButtonView.MY3jR mY3jR5 = PayButtonView.MY3jR.PRIMARY;
                            androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(bcXKTU.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.eImdmIyv(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(75), 0.0f, 2, null), mY3jR2.rjljd6i()), "mlp-chat-split-message-other-pay-cta");
                            sFMiYaMK94T.rJCQt16(5004770);
                            boolean z12 = (i20 & 1879048192) == 536870912;
                            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
                            if (z12 || objSgXstV3 == mY3jR.eszJ2B0a()) {
                                objSgXstV3 = new Function1() { // from class: com.paytm.android.chat.ui.components.message.Wl27nX2
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return ArqY6z.gOqrBax(onPayClick, (PayButtonView.Type) obj);
                                    }
                                };
                                sFMiYaMK94T.z3luKc(objSgXstV3);
                            }
                            sFMiYaMK94T.uYRSwDm();
                            com.paytm.android.chat.ui.components.chat.bottombar.JmXmcSi.osx7Pl0E(zContains, type, mY3jR5, true, jqavhEszJ2B0a3, true, false, null, (Function1) objSgXstV3, sFMiYaMK94T, 200112, 192);
                            sFMiYaMK94T.uYRSwDm();
                        }
                        androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.CPitRVD.ivfTYNl(bcXKTU, mY3jR4, 1.0f, false, 2, null), sFMiYaMK94T, 0);
                        MessagePaymentStatus messagePaymentStatus6 = messagePaymentStatus2;
                        JmXmcSi.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR4, null, false, 3, null), time, null, false, false, 0L, sFMiYaMK94T, ((i20 >> 15) & 112) | 3462, 48);
                        sFMiYa2 = sFMiYaMK94T;
                        sFMiYa2.dUI84();
                        sFMiYa2.dUI84();
                        sFMiYa2.rJCQt16(1501731065);
                        if (splitStatus2 == splitStatus3) {
                            QwG7ExJ.mTWLV(androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(bv3FS.dUI84(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR4, 0.0f, 1, null), mY3jR2.aXYSYCVY()), r11p5ikb.GU39Hcg.dUI84(0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(f11), 3, null)), "mlp-chat-split-message-other-colored-lines"), sFMiYa2, 0, 0);
                        }
                        sFMiYa2.uYRSwDm();
                        sFMiYa2.dUI84();
                        sFMiYa2.dUI84();
                        str = messageIdToHighlight;
                        removeMesageIdToHighlight = function0;
                        androidx.compose.animation.HicDZW.osx7Pl0E(zAreEqual, null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(384654075, true, new LNd998w(str, removeMesageIdToHighlight, fjjWA4N), sFMiYa2, 54), sFMiYa2, 200064, 18);
                        sFMiYa2.dUI84();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        jqavh3 = jqavh5;
                        messagePaymentStatus3 = messagePaymentStatus6;
                    }
                    androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        final Function0 function1 = removeMesageIdToHighlight;
                        final SplitStatus splitStatus4 = splitStatus2;
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.Sk4GIh
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return ArqY6z.bzHsCEa(jqavh3, message, z10, str, messagePaymentStatus3, splitStatus4, time, z11, onSplitCardClick, onPayClick, function1, i10, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }

                public static final androidx.compose.ui.JQAVH sgXstV(final fxz8mb.LNd998w lNd998w, final androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.ui.JQAVH conditional) {
                    Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
                    return androidx.compose.ui.layout.AL02fFI.eszJ2B0a(conditional, new Function1() { // from class: com.paytm.android.chat.ui.components.message.IGWlX
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return ArqY6z.ydGaB1bU(lNd998w, fjjWA4N, (androidx.compose.ui.layout.Jg4Z0Io9) obj);
                        }
                    });
                }

                public static final Unit wtGiK9b(androidx.compose.ui.semantics.XR9Xco semantics) {
                    Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                    androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
                    return Unit.INSTANCE;
                }

                public static final Unit ydGaB1bU(fxz8mb.LNd998w lNd998w, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.ui.layout.Jg4Z0Io9 it2) {
                    Intrinsics.checkNotNullParameter(it2, "it");
                    myMyVU(fjjWA4N, lNd998w.n84TFkA9(fxz8mb.NUIvmoc.osx7Pl0E(it2.aXYSYCVY())));
                    return Unit.INSTANCE;
                }

                public static final Unit yiLiUsMh(fxz8mb.LNd998w lNd998w, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.ui.layout.Jg4Z0Io9 it2) {
                    Intrinsics.checkNotNullParameter(it2, "it");
                    rrOpSI(fjjWA4N, lNd998w.n84TFkA9(fxz8mb.NUIvmoc.osx7Pl0E(it2.aXYSYCVY())));
                    return Unit.INSTANCE;
                }

                public static final Unit z3luKc(androidx.compose.ui.JQAVH jqavh, com.paytm.android.chat.data.models.messages.W7Cnq5.U080F u080f, boolean z10, boolean z11, SplitStatus splitStatus, String str, ChatMessageState chatMessageState, String str2, String str3, Function0 function0, Function0 function1, Function0 function2, Function0 function3, int i10, int i11, int i12, androidx.compose.runtime.SFMiYa sFMiYa, int i13) {
                    mK94T(jqavh, u080f, z10, z11, splitStatus, str, chatMessageState, str2, str3, function0, function1, function2, function3, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), androidx.compose.runtime.FOuNY.eszJ2B0a(i11), i12);
                    return Unit.INSTANCE;
                }
            }
