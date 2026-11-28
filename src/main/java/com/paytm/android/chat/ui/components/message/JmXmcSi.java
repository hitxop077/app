package com.paytm.android.chat.ui.components.message;

import com.paytm.android.chat.ui.screen.NZ3tK;
import com.paytm.android.chat.utils.AppUtilKt;
import com.paytm.android.chat.utils.ChatMessageState;
import com.paytm.network.utils.RedirectTrail;
import easypay.manager.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.chat.moneytransfer.TintedDrawable;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class JmXmcSi {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function2 {
        public final /* synthetic */ ChatMessageState dNE3s;
        public final /* synthetic */ com.paytm.android.chat.ui.utils.AAnYcst fdmP9GD;
        public final /* synthetic */ int gmzPK;
        public final /* synthetic */ boolean i2VlO;
        public final /* synthetic */ androidx.compose.ui.JQAVH njNibPNp;
        public final /* synthetic */ String pz7TsV;
        public final /* synthetic */ C2.RFQ3AA8 vo5p9AUA;
        public final /* synthetic */ Function1 vskcqLTQ;
        public final /* synthetic */ int xINpNt2d;
        public final /* synthetic */ boolean zYD7SXW6;
        public final /* synthetic */ androidx.compose.runtime.FjjWA4N zigsCJW;

        public AAnYcst(androidx.compose.ui.JQAVH jqavh, C2.RFQ3AA8 rfq3aa8, int i10, boolean z10, int i11, com.paytm.android.chat.ui.utils.AAnYcst aAnYcst, Function1 function1, String str, ChatMessageState chatMessageState, boolean z11, androidx.compose.runtime.FjjWA4N fjjWA4N) {
            this.njNibPNp = jqavh;
            this.vo5p9AUA = rfq3aa8;
            this.gmzPK = i10;
            this.zYD7SXW6 = z10;
            this.xINpNt2d = i11;
            this.fdmP9GD = aAnYcst;
            this.vskcqLTQ = function1;
            this.pz7TsV = str;
            this.dNE3s = chatMessageState;
            this.i2VlO = z11;
            this.zigsCJW = fjjWA4N;
        }

        public final void eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1898141449, i10, -1, "com.paytm.android.chat.ui.components.message.ChatMessageFlexboxLayout.<anonymous> (ChatMessage.kt:279)");
            }
            androidx.compose.ui.text.ZTkvew3 zTkvew3IvfTYNl = androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYa.gA0EO(Xc.XbU7b.uYRSwDm())).gA0EO(), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textNeutralStrong, sFMiYa, 0), sFMiYa, 0), JmXmcSi.rjljd6i(this.zigsCJW), null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777212, null);
            com.paytm.android.chat.ui.utils.HicDZW.zDWsfFRp(this.vo5p9AUA, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(this.njNibPNp, "mlp-chat-message"), this.gmzPK, this.zYD7SXW6, this.xINpNt2d, zTkvew3IvfTYNl, this.fdmP9GD, this.vskcqLTQ, sFMiYa, 0, 0);
            JmXmcSi.uYRSwDm(null, this.pz7TsV, this.dNE3s, this.i2VlO, false, 0L, sFMiYa, 0, 49);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            eszJ2B0a((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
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
                androidx.compose.runtime.Gyx10a.rrOpSI(-730494421, i10, -1, "com.paytm.android.chat.ui.components.message.UserMessage.<anonymous>.<anonymous> (ChatMessage.kt:175)");
            }
            HTDmd.aXYSYCVY(null, JmXmcSi.oyaOvpOs(this.gmzPK), this.njNibPNp, this.vo5p9AUA, sFMiYa, 0, 1);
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
    public static final class MY3jR implements androidx.compose.ui.layout.UvR31Td {
        public final /* synthetic */ com.paytm.android.chat.ui.utils.AAnYcst eszJ2B0a;

        public MY3jR(com.paytm.android.chat.ui.utils.AAnYcst aAnYcst) {
            this.eszJ2B0a = aAnYcst;
        }

        public static final Unit aXYSYCVY(androidx.compose.ui.layout.CuakH3s9 cuakH3s9, androidx.compose.ui.layout.CuakH3s9 cuakH3s10, com.paytm.android.chat.ui.utils.AAnYcst aAnYcst, androidx.compose.ui.layout.CuakH3s9.MY3jR layout) {
            Intrinsics.checkNotNullParameter(layout, "$this$layout");
            androidx.compose.ui.layout.CuakH3s9.MY3jR.uTIfLNK0(layout, cuakH3s9, 0, 0, 0.0f, 4, null);
            if (cuakH3s10 != null) {
                androidx.compose.ui.layout.CuakH3s9.MY3jR.uTIfLNK0(layout, cuakH3s10, aAnYcst.eLbhX59K() - cuakH3s10.yeAakhkZ(), aAnYcst.zDWsfFRp() - cuakH3s10.sxIF4R1(), 0.0f, 4, null);
            }
            return Unit.INSTANCE;
        }

        @Override // androidx.compose.ui.layout.UvR31Td
        /* JADX INFO: renamed from: measure-3p2s80s */
        public final androidx.compose.ui.layout.O0DWnU mo12measure3p2s80s(androidx.compose.ui.layout.QLaNltKD Layout, List measurables, long j10) {
            Intrinsics.checkNotNullParameter(Layout, "$this$Layout");
            Intrinsics.checkNotNullParameter(measurables, "measurables");
            List list = measurables;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(((androidx.compose.ui.layout.QChIE25g) it2.next()).pIeOLUO0(fxz8mb.RFQ3AA8.eszJ2B0a(0, fxz8mb.AAnYcst.q1ORKN(j10), 0, fxz8mb.AAnYcst.qLLw0g(j10))));
            }
            int size = arrayList.size();
            if (1 > size || size >= 3) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            final androidx.compose.ui.layout.CuakH3s9 cuakH3s9 = (androidx.compose.ui.layout.CuakH3s9) CollectionsKt.first((List) arrayList);
            final androidx.compose.ui.layout.CuakH3s9 cuakH3s10 = arrayList.size() > 1 ? (androidx.compose.ui.layout.CuakH3s9) CollectionsKt.last((List) arrayList) : null;
            this.eszJ2B0a.rjljd6i(fxz8mb.AAnYcst.q1ORKN(j10));
            JmXmcSi.eImdmIyv(this.eszJ2B0a, cuakH3s9, cuakH3s10);
            com.paytm.android.chat.ui.utils.AAnYcst aAnYcst = this.eszJ2B0a;
            aAnYcst.rjljd6i(RangesKt.coerceAtLeast(aAnYcst.ivfTYNl(), fxz8mb.AAnYcst.uYRSwDm(j10)));
            int iMin = Math.min(this.eszJ2B0a.zDWsfFRp(), fxz8mb.AAnYcst.qLLw0g(j10));
            int iELbhX59K = this.eszJ2B0a.eLbhX59K();
            final com.paytm.android.chat.ui.utils.AAnYcst aAnYcst2 = this.eszJ2B0a;
            return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(Layout, iELbhX59K, iMin, null, new Function1() { // from class: com.paytm.android.chat.ui.components.message.AXWzg4r
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return JmXmcSi.MY3jR.aXYSYCVY(cuakH3s9, cuakH3s10, aAnYcst2, (androidx.compose.ui.layout.CuakH3s9.MY3jR) obj);
                }
            }, 4, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class N1vNRFSd {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[ChatMessageState.values().length];
            try {
                iArr[ChatMessageState.FAILED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ChatMessageState.SENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ChatMessageState.DELIVERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ChatMessageState.READ.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Function2 {
        public final /* synthetic */ String dNE3s;
        public final /* synthetic */ Function1 fdmP9GD;
        public final /* synthetic */ String gmzPK;
        public final /* synthetic */ ChatMessageState i2VlO;
        public final /* synthetic */ boolean njNibPNp;
        public final /* synthetic */ C2.RFQ3AA8 pz7TsV;
        public final /* synthetic */ String vo5p9AUA;
        public final /* synthetic */ boolean vskcqLTQ;
        public final /* synthetic */ boolean xINpNt2d;
        public final /* synthetic */ C2.GU39Hcg zYD7SXW6;
        public final /* synthetic */ Function1 zigsCJW;

        public RFQ3AA8(boolean z10, String str, String str2, C2.GU39Hcg gU39Hcg, boolean z11, Function1 function1, boolean z12, C2.RFQ3AA8 rfq3aa8, String str3, ChatMessageState chatMessageState, Function1 function2) {
            this.njNibPNp = z10;
            this.vo5p9AUA = str;
            this.gmzPK = str2;
            this.zYD7SXW6 = gU39Hcg;
            this.xINpNt2d = z11;
            this.fdmP9GD = function1;
            this.vskcqLTQ = z12;
            this.pz7TsV = rfq3aa8;
            this.dNE3s = str3;
            this.i2VlO = chatMessageState;
            this.zigsCJW = function2;
        }

        public static final Unit ivfTYNl(String str, Function1 function1) {
            if (str != null) {
                function1.invoke(str);
            }
            return Unit.INSTANCE;
        }

        public static final androidx.compose.ui.JQAVH zDWsfFRp(final String str, final Function1 function1, androidx.compose.ui.JQAVH conditional) {
            Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
            return com.paytm.android.chat.utils.compose.LNd998w.uYRSwDm(conditional, false, 1000L, null, new Function0() { // from class: com.paytm.android.chat.ui.components.message.XR9Xco
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return JmXmcSi.RFQ3AA8.ivfTYNl(str, function1);
                }
            }, 5, null);
        }

        public final void eLbhX59K(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            String str;
            String str2;
            String str3;
            androidx.compose.runtime.SFMiYa sFMiYa2 = sFMiYa;
            if ((i10 & 3) == 2 && sFMiYa2.aXYSYCVY()) {
                sFMiYa2.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(277107058, i10, -1, "com.paytm.android.chat.ui.components.message.ChatMessageRow.<anonymous> (ChatMessage.kt:202)");
            }
            sFMiYa2.rJCQt16(11911333);
            if (this.njNibPNp && (str2 = this.vo5p9AUA) != null && !StringsKt.isBlank(str2) && (str3 = this.gmzPK) != null && !StringsKt.isBlank(str3)) {
                androidx.compose.material.HTDmd.aXYSYCVY(this.vo5p9AUA, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.JQAVH.eszJ2B0a, "mlp-chat-message_sender-name"), com.paytm.android.chat.Bv3FS.rtsRj(androidx.compose.ui.graphics.ANa7XE.aXYSYCVY, this.gmzPK), com.paytm.android.chat.ui.components.common.W7Cnq5.osx7Pl0E(14, sFMiYa2, 6), null, androidx.compose.ui.text.font.ZKBAd.vo5p9AUA.osx7Pl0E(), null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, null, sFMiYa, 196656, 3120, 120784);
                sFMiYa2 = sFMiYa;
            }
            sFMiYa2.uYRSwDm();
            C2.GU39Hcg gU39Hcg = this.zYD7SXW6;
            if (gU39Hcg == null || (strZDWsfFRp = gU39Hcg.osx7Pl0E()) == null) {
                C2.GU39Hcg gU39Hcg2 = this.zYD7SXW6;
                if (gU39Hcg2 != null) {
                    String strZDWsfFRp = gU39Hcg2.zDWsfFRp();
                    str = strZDWsfFRp;
                } else {
                    str = null;
                }
            } else {
                str = strZDWsfFRp;
            }
            C2.GU39Hcg gU39Hcg3 = this.zYD7SXW6;
            final String strDUI84 = gU39Hcg3 != null ? gU39Hcg3.dUI84() : null;
            if (this.zYD7SXW6 != null && str != null && !StringsKt.isBlank(str)) {
                sFMiYa2.rJCQt16(369962713);
                String strOZ7qYn = this.zYD7SXW6.oZ7qYn();
                TintedDrawable tintedDrawableRjljd6i = this.zYD7SXW6.rjljd6i();
                long jRtsRj = com.paytm.android.chat.Bv3FS.rtsRj(androidx.compose.ui.graphics.ANa7XE.aXYSYCVY, this.zYD7SXW6.eLbhX59K());
                androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR, 0.0f, fxz8mb.GU39Hcg.qLLw0g(!this.xINpNt2d ? 4 : 0), 0.0f, 0.0f, 13, null);
                boolean z10 = strDUI84 != null;
                sFMiYa2.rJCQt16(-1633490746);
                boolean zMTWLV = sFMiYa2.mTWLV(strDUI84) | sFMiYa2.mTWLV(this.fdmP9GD);
                final Function1 function1 = this.fdmP9GD;
                Object objSgXstV = sFMiYa2.sgXstV();
                if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new Function1() { // from class: com.paytm.android.chat.ui.components.message.Jg4Z0Io9
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return JmXmcSi.RFQ3AA8.zDWsfFRp(strDUI84, function1, (androidx.compose.ui.JQAVH) obj);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV);
                }
                sFMiYa2.uYRSwDm();
                IGmZk.aXYSYCVY(NZ3tK.vY04b(jqavhUYRSwDm, z10, (Function1) objSgXstV), strOZ7qYn, str, tintedDrawableRjljd6i, jRtsRj, 0L, null, false, sFMiYa, 0, 224);
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(mY3jR, fxz8mb.GU39Hcg.qLLw0g(8)), sFMiYa, 6);
                sFMiYa.uYRSwDm();
            } else if (this.vskcqLTQ) {
                sFMiYa2.rJCQt16(370802658);
                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i();
                androidx.compose.ui.JQAVH.MY3jR mY3jR2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(mY3jR2, "mlp-chat-forwarded-message-label");
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), interfaceC0503RFQ3AA8Rjljd6i, sFMiYa2, 48);
                int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa2.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhEszJ2B0a);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
                Function0 function0EszJ2B0a = mY3jR3.eszJ2B0a();
                if (sFMiYa2.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa2.rjljd6i();
                if (sFMiYa2.eImdmIyv()) {
                    sFMiYa2.rrOpSI(function0EszJ2B0a);
                } else {
                    sFMiYa2.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa2);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
                Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                androidx.compose.material.FsJiNjAN.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(com.paytm.android.chat.AXWzg4r.chat_ic_reply_tip, sFMiYa2, 0), null, androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR2, 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(5), 0.0f, 11, null), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.iconNeutralMedium, sFMiYa2, 0), sFMiYa2, 0), sFMiYa2, 432, 0);
                androidx.compose.material.HTDmd.aXYSYCVY(yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_module_forwarded, sFMiYa2, 0), null, yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textNeutralMedium, sFMiYa2, 0), sFMiYa2, 0), com.paytm.android.chat.ui.components.common.W7Cnq5.osx7Pl0E(12, sFMiYa2, 6), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa, 0, 0, 131058);
                sFMiYa.dUI84();
                sFMiYa.uYRSwDm();
            } else {
                sFMiYa2.rJCQt16(371615664);
                sFMiYa2.uYRSwDm();
            }
            JmXmcSi.oZ7qYn(null, this.pz7TsV, this.dNE3s, this.i2VlO, this.xINpNt2d, 0, false, 0, this.zigsCJW, sFMiYa, 0, Constants.EASY_PAY_GENERIC_CALLBACK);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            eLbhX59K((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }
    }

    public static final Unit bsO5Vo() {
        return Unit.INSTANCE;
    }

    public static final void eImdmIyv(com.paytm.android.chat.ui.utils.AAnYcst chatRowDimens, androidx.compose.ui.layout.CuakH3s9 message, androidx.compose.ui.layout.CuakH3s9 cuakH3s9) {
        Intrinsics.checkNotNullParameter(chatRowDimens, "chatRowDimens");
        Intrinsics.checkNotNullParameter(message, "message");
        if (cuakH3s9 == null) {
            chatRowDimens.qLLw0g(message.k85yoboL());
            chatRowDimens.zPJpxWz(message.hFmLjv());
            return;
        }
        int iAXYSYCVY = chatRowDimens.aXYSYCVY();
        float fEszJ2B0a = chatRowDimens.eszJ2B0a();
        int iELbhX59K = chatRowDimens.eLbhX59K();
        int iK85yoboL = (message.k85yoboL() - chatRowDimens.osx7Pl0E()) / 2;
        if (iAXYSYCVY > 1 && cuakH3s9.k85yoboL() + fEszJ2B0a >= chatRowDimens.osx7Pl0E() + iK85yoboL) {
            chatRowDimens.qLLw0g(Math.max(message.k85yoboL(), cuakH3s9.k85yoboL()));
            chatRowDimens.zPJpxWz(message.hFmLjv() + cuakH3s9.hFmLjv());
            return;
        }
        if (iAXYSYCVY > 1 && fEszJ2B0a + cuakH3s9.k85yoboL() < chatRowDimens.osx7Pl0E() + iK85yoboL) {
            chatRowDimens.qLLw0g(message.k85yoboL());
            chatRowDimens.zPJpxWz(message.hFmLjv());
        } else if (iAXYSYCVY != 1 || message.k85yoboL() + cuakH3s9.k85yoboL() < iELbhX59K) {
            chatRowDimens.qLLw0g(message.k85yoboL() + cuakH3s9.k85yoboL());
            chatRowDimens.zPJpxWz(message.hFmLjv());
        } else {
            chatRowDimens.qLLw0g(message.k85yoboL());
            chatRowDimens.zPJpxWz(message.hFmLjv() + cuakH3s9.hFmLjv());
        }
    }

    public static final Unit jAM6dcNA(fxz8mb.LNd998w lNd998w, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.ui.layout.Jg4Z0Io9 it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        n84TFkA9(fjjWA4N, lNd998w.n84TFkA9(fxz8mb.NUIvmoc.osx7Pl0E(it2.aXYSYCVY())));
        return Unit.INSTANCE;
    }

    public static final void mTWLV(androidx.compose.ui.JQAVH jqavh, final com.paytm.android.chat.data.models.messages.W7Cnq5.NUIvmoc message, final boolean z10, String messageIdToHighLight, final Function1 onTaggedUserClick, final Function0 onMessageLongClick, final Function1 onReplyMessageClick, Function0 removeMessageId, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        int i13;
        int i14;
        float fQLLw0g;
        int i15;
        float fQLLw0g2;
        int i16;
        Function0 function0;
        final String str;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final androidx.compose.ui.JQAVH jqavh3;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(messageIdToHighLight, "messageIdToHighLight");
        Intrinsics.checkNotNullParameter(onTaggedUserClick, "onTaggedUserClick");
        Intrinsics.checkNotNullParameter(onMessageLongClick, "onMessageLongClick");
        Intrinsics.checkNotNullParameter(onReplyMessageClick, "onReplyMessageClick");
        Intrinsics.checkNotNullParameter(removeMessageId, "removeMessageId");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-601901235);
        int i17 = i11 & 1;
        if (i17 != 0) {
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
            i12 |= sFMiYaMK94T.mTWLV(message) ? 32 : 16;
        }
        int i18 = i12;
        if ((i11 & 4) != 0) {
            i18 |= 384;
            i13 = 16;
        } else {
            i13 = 16;
            if ((i10 & 384) == 0) {
                i18 |= sFMiYaMK94T.rtsRj(z10) ? 256 : 128;
            }
        }
        if ((i11 & 8) != 0) {
            i18 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i18 |= sFMiYaMK94T.mTWLV(messageIdToHighLight) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 16) != 0) {
            i18 |= 24576;
        } else if ((i10 & 24576) == 0) {
            i18 |= sFMiYaMK94T.aNB31q(onTaggedUserClick) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((i11 & 32) != 0) {
            i18 |= 196608;
        } else if ((i10 & 196608) == 0) {
            i18 |= sFMiYaMK94T.aNB31q(onMessageLongClick) ? 131072 : 65536;
        }
        if ((i11 & 64) != 0) {
            i18 |= 1572864;
        } else if ((i10 & 1572864) == 0) {
            i18 |= sFMiYaMK94T.aNB31q(onReplyMessageClick) ? 1048576 : 524288;
        }
        if ((128 & i11) != 0) {
            i18 |= 12582912;
        } else if ((i10 & 12582912) == 0) {
            i18 |= sFMiYaMK94T.aNB31q(removeMessageId) ? 8388608 : 4194304;
        }
        int i19 = i18;
        if ((4793491 & i19) == 4793490 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            function0 = removeMessageId;
            jqavh3 = jqavh2;
            sFMiYa2 = sFMiYaMK94T;
            str = messageIdToHighLight;
        } else {
            androidx.compose.ui.JQAVH jqavh4 = i17 != 0 ? androidx.compose.ui.JQAVH.eszJ2B0a : jqavh2;
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-601901235, i19, -1, "com.paytm.android.chat.ui.components.message.UserMessage (ChatMessage.kt:94)");
            }
            final fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
            float f10 = 12;
            float fWsnPLH = lNd998w.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(f10));
            float f11 = 8;
            float fWsnPLH2 = lNd998w.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(f11));
            float fWsnPLH3 = lNd998w.wsnPLH(fxz8mb.GU39Hcg.qLLw0g(f10));
            if (message.eLbhX59K()) {
                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(70);
                i14 = i13;
            } else {
                i14 = i13;
                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(i14);
            }
            if (!message.eLbhX59K()) {
                i14 = 70;
            }
            float fQLLw0g3 = fxz8mb.GU39Hcg.qLLw0g(i14);
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(0)), null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            final androidx.compose.runtime.FjjWA4N fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            boolean zAreEqual = Intrinsics.areEqual(messageIdToHighLight, message.zPJpxWz());
            androidx.compose.ui.JQAVH jqavhETQUrp = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh4, 0.0f, 1, null), null, false, 3, null);
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = androidx.compose.foundation.interaction.Bv3FS.eszJ2B0a();
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            androidx.compose.foundation.interaction.VVpVRy vVpVRy = (androidx.compose.foundation.interaction.VVpVRy) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(com.paytm.android.chat.LksRT6.chat_a11y_more_options, sFMiYaMK94T, 0);
            sFMiYaMK94T.rJCQt16(1849434622);
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = new Function0() { // from class: com.paytm.android.chat.ui.components.message.VI3TfJlk
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return JmXmcSi.bsO5Vo();
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavh5 = jqavh4;
            float f12 = fQLLw0g;
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.foundation.SFMiYa.osx7Pl0E(jqavhETQUrp, vVpVRy, null, false, null, null, strAXYSYCVY, onMessageLongClick, null, (Function0) objSgXstV3, Constants.ACTION_DELAY_PASSWORD_FOUND, null);
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOsx7Pl0E);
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhETQUrp2 = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh5, 0.0f, 1, null), null, false, 3, null);
            boolean z11 = message.rtsRj() || zAreEqual;
            sFMiYaMK94T.rJCQt16(-1633490746);
            boolean zMTWLV = sFMiYaMK94T.mTWLV(lNd998w);
            Object objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (zMTWLV || objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = new Function1() { // from class: com.paytm.android.chat.ui.components.message.Gyx10a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return JmXmcSi.rJCQt16(lNd998w, fjjWA4N, (androidx.compose.ui.JQAVH) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhVY04b = NZ3tK.vY04b(jqavhETQUrp2, z11, (Function1) objSgXstV4);
            if (z10) {
                fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(f11);
                i15 = 2;
            } else {
                i15 = 2;
                fQLLw0g2 = fxz8mb.GU39Hcg.qLLw0g(2);
            }
            androidx.compose.ui.JQAVH jqavhUTIfLNK0 = androidx.compose.foundation.layout.Db8eU7XV.uTIfLNK0(jqavhVY04b, f12, fQLLw0g2, fQLLw0g3, fxz8mb.GU39Hcg.qLLw0g(i15));
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), message.eLbhX59K() ? mY3jR2.zPJpxWz() : mY3jR2.qLLw0g(), sFMiYaMK94T, 0);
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
            String str2 = message.eLbhX59K() ? "mlp-chat-text-message-bubble-sender" : "mlp-chat-text-message-bubble-receiver";
            androidx.compose.ui.JQAVH jqavhETQUrp3 = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.gA0EO(androidx.compose.ui.JQAVH.eszJ2B0a, null, false, 3, null), null, false, 3, null);
            boolean zELbhX59K = message.eLbhX59K();
            if (message.eLbhX59K()) {
                sFMiYaMK94T.rJCQt16(-1123578);
                i16 = Kc.AAnYcst.sky;
            } else {
                sFMiYaMK94T.rJCQt16(-1037119);
                i16 = Kc.AAnYcst.surface2;
            }
            long jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(i16, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
            sFMiYaMK94T.uYRSwDm();
            function0 = removeMessageId;
            androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(com.paytm.android.chat.utils.compose.LNd998w.osx7Pl0E(jqavhETQUrp3, zELbhX59K, z10, jEszJ2B0a, yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0), sFMiYaMK94T, 0), fWsnPLH, fWsnPLH2, fWsnPLH3, fxz8mb.GU39Hcg.qLLw0g(1), !message.eLbhX59K()), fxz8mb.GU39Hcg.qLLw0g(f11)), str2);
            C2.RFQ3AA8 rfq3aa8UTIfLNK0 = message.uTIfLNK0();
            String strRJCQt16 = message.rJCQt16();
            boolean zJAM6dcNA = message.jAM6dcNA();
            boolean zELbhX59K2 = message.eLbhX59K();
            ChatMessageState chatMessageStateUYRSwDm = message.uYRSwDm();
            C2.GU39Hcg gU39HcgYxejkub = message.yxejkub();
            C2.HicDZW hicDZWMTWLV = message.mTWLV();
            String strAXYSYCVY2 = hicDZWMTWLV != null ? hicDZWMTWLV.aXYSYCVY() : null;
            C2.HicDZW hicDZWMTWLV2 = message.mTWLV();
            q1ORKN(jqavhEszJ2B0a, strAXYSYCVY2, hicDZWMTWLV2 != null ? hicDZWMTWLV2.eszJ2B0a() : null, rfq3aa8UTIfLNK0, strRJCQt16, chatMessageStateUYRSwDm, zJAM6dcNA, zELbhX59K2, gU39HcgYxejkub, onTaggedUserClick, z10, onReplyMessageClick, sFMiYaMK94T, (i19 << 15) & 1879048192, ((i19 >> 6) & 14) | ((i19 >> 15) & 112), 0);
            sFMiYaMK94T.dUI84();
            str = messageIdToHighLight;
            androidx.compose.animation.HicDZW.osx7Pl0E(zAreEqual, null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-730494421, true, new LNd998w(str, function0, fjjWA4N), sFMiYaMK94T, 54), sFMiYaMK94T, 200064, 18);
            sFMiYa2 = sFMiYaMK94T;
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh3 = jqavh5;
        }
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            final Function0 function1 = function0;
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.NUIvmoc
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return JmXmcSi.rtsRj(jqavh3, message, z10, str, onTaggedUserClick, onMessageLongClick, onReplyMessageClick, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void n84TFkA9(androidx.compose.runtime.FjjWA4N fjjWA4N, float f10) {
        fjjWA4N.setValue(fxz8mb.GU39Hcg.oZ7qYn(f10));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x013b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:102:0x013d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0141  */
    /* JADX WARN: Code duplicated, block: B:105:0x0144  */
    /* JADX WARN: Code duplicated, block: B:107:0x014d  */
    /* JADX WARN: Code duplicated, block: B:109:0x0150  */
    /* JADX WARN: Code duplicated, block: B:110:0x0154  */
    /* JADX WARN: Code duplicated, block: B:113:0x015c  */
    /* JADX WARN: Code duplicated, block: B:116:0x0177  */
    /* JADX WARN: Code duplicated, block: B:119:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:122:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:125:0x0202  */
    /* JADX WARN: Code duplicated, block: B:127:0x0208  */
    /* JADX WARN: Code duplicated, block: B:130:0x022e  */
    /* JADX WARN: Code duplicated, block: B:133:0x023a  */
    /* JADX WARN: Code duplicated, block: B:134:0x023e  */
    /* JADX WARN: Code duplicated, block: B:137:0x025d  */
    /* JADX WARN: Code duplicated, block: B:139:0x026b  */
    /* JADX WARN: Code duplicated, block: B:142:0x0290  */
    /* JADX WARN: Code duplicated, block: B:146:0x029c  */
    /* JADX WARN: Code duplicated, block: B:148:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:71:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:83:0x0102  */
    /* JADX WARN: Code duplicated, block: B:87:0x010c  */
    /* JADX WARN: Code duplicated, block: B:88:0x010f  */
    /* JADX WARN: Code duplicated, block: B:90:0x0113  */
    /* JADX WARN: Code duplicated, block: B:92:0x0119  */
    /* JADX WARN: Code duplicated, block: B:93:0x011c  */
    /* JADX WARN: Code duplicated, block: B:97:0x012a  */
    public static final void oZ7qYn(androidx.compose.ui.JQAVH jqavh, final C2.RFQ3AA8 text, final String time, final ChatMessageState messageState, final boolean z10, int i10, boolean z11, int i11, final Function1 onTaggedUserClick, androidx.compose.runtime.SFMiYa sFMiYa, final int i12, final int i13) {
        androidx.compose.ui.JQAVH jqavh2;
        int i14;
        boolean z12;
        int iEszJ2B0a;
        int i15;
        boolean z13;
        int i16;
        int i17;
        int i18;
        int i19;
        androidx.compose.ui.JQAVH jqavh3;
        int i20;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        com.paytm.android.chat.ui.utils.AAnYcst aAnYcst;
        androidx.compose.ui.text.ZTkvew3 zTkvew3GA0EO;
        Object objSgXstV2;
        androidx.compose.runtime.FjjWA4N fjjWA4N;
        final androidx.compose.ui.JQAVH jqavh4;
        boolean zANB31q;
        Object objSgXstV3;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        final int i21;
        final boolean z14;
        final int i22;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(messageState, "messageState");
        Intrinsics.checkNotNullParameter(onTaggedUserClick, "onTaggedUserClick");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(876616968);
        int i23 = i13 & 1;
        if (i23 != 0) {
            i14 = i12 | 6;
            jqavh2 = jqavh;
        } else if ((i12 & 6) == 0) {
            jqavh2 = jqavh;
            i14 = (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2) | i12;
        } else {
            jqavh2 = jqavh;
            i14 = i12;
        }
        if ((i13 & 2) != 0) {
            i14 |= 48;
        } else if ((i12 & 48) == 0) {
            i14 |= sFMiYaMK94T.mTWLV(text) ? 32 : 16;
        }
        if ((i13 & 4) != 0) {
            i14 |= 384;
        } else if ((i12 & 384) == 0) {
            i14 |= sFMiYaMK94T.mTWLV(time) ? 256 : 128;
        }
        if ((i13 & 8) != 0) {
            i14 |= 3072;
        } else if ((i12 & 3072) == 0) {
            i14 |= sFMiYaMK94T.n84TFkA9(messageState.ordinal()) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i13 & 16) != 0) {
            i14 |= 24576;
            z12 = z10;
        } else {
            z12 = z10;
            if ((i12 & 24576) == 0) {
                i14 |= sFMiYaMK94T.rtsRj(z12) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
            }
        }
        int i24 = i13 & 32;
        if (i24 == 0) {
            if ((196608 & i12) == 0) {
                iEszJ2B0a = i10;
                i14 |= sFMiYaMK94T.n84TFkA9(iEszJ2B0a) ? 131072 : 65536;
            }
            i15 = i13 & 64;
            if (i15 != 0) {
                i14 |= 1572864;
                z13 = z11;
            } else {
                z13 = z11;
                if ((i12 & 1572864) == 0) {
                    if (sFMiYaMK94T.rtsRj(z13)) {
                        i16 = 1048576;
                    } else {
                        i16 = 524288;
                    }
                    i14 |= i16;
                }
            }
            i17 = i13 & 128;
            if (i17 != 0) {
                if ((i12 & 12582912) == 0) {
                    if (sFMiYaMK94T.n84TFkA9(i11)) {
                        i18 = 8388608;
                    } else {
                        i18 = 4194304;
                    }
                    i14 |= i18;
                }
                if ((i13 & 256) != 0) {
                    i14 |= 100663296;
                } else if ((i12 & 100663296) == 0) {
                    if (sFMiYaMK94T.aNB31q(onTaggedUserClick)) {
                        i19 = 67108864;
                    } else {
                        i19 = 33554432;
                    }
                    i14 |= i19;
                }
                if ((38347923 & i14) == 38347922 || !sFMiYaMK94T.aXYSYCVY()) {
                    if (i23 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i24 != 0) {
                        iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                    }
                    if (i15 != 0) {
                        z13 = true;
                    }
                    if (i17 != 0) {
                        i20 = IntCompanionObject.MAX_VALUE;
                    } else {
                        i20 = i11;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(876616968, i14, -1, "com.paytm.android.chat.ui.components.message.ChatMessageFlexboxLayout (ChatMessage.kt:269)");
                    }
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        objSgXstV = new com.paytm.android.chat.ui.utils.AAnYcst();
                        sFMiYaMK94T.z3luKc(objSgXstV);
                    }
                    aAnYcst = (com.paytm.android.chat.ui.utils.AAnYcst) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    zTkvew3GA0EO = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).gA0EO();
                    sFMiYaMK94T.rJCQt16(1849434622);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    androidx.compose.ui.JQAVH jqavh5 = jqavh3;
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(fxz8mb.Jg4Z0Io9.aXYSYCVY(zTkvew3GA0EO.uYRSwDm()), null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(615335562);
                    if (com.paytm.android.chat.utils.HicDZW.aXYSYCVY(text.eszJ2B0a().qLLw0g())) {
                        zPJpxWz(fjjWA4N, com.paytm.android.chat.ui.components.common.W7Cnq5.osx7Pl0E(35, sFMiYaMK94T, 6));
                    }
                    sFMiYaMK94T.uYRSwDm();
                    boolean z15 = z13;
                    int i25 = iEszJ2B0a;
                    jqavh4 = jqavh5;
                    androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1898141449, true, new AAnYcst(jqavh4, text, i25, z15, i20, aAnYcst, onTaggedUserClick, time, messageState, z12, fjjWA4N), sFMiYaMK94T, 54);
                    sFMiYaMK94T.rJCQt16(5004770);
                    zANB31q = sFMiYaMK94T.aNB31q(aAnYcst);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (zANB31q || objSgXstV3 == mY3jR.eszJ2B0a()) {
                        objSgXstV3 = new MY3jR(aAnYcst);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    androidx.compose.ui.layout.UvR31Td uvR31Td = (androidx.compose.ui.layout.UvR31Td) objSgXstV3;
                    sFMiYaMK94T.uYRSwDm();
                    iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh4);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR2.eszJ2B0a();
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
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31Td, mY3jR2.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                    function2AXYSYCVY = mY3jR2.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a2));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                    mY3jRIvfTYNl.invoke(sFMiYaMK94T, 6);
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    i21 = i25;
                    z14 = z15;
                    i22 = i20;
                } else {
                    sFMiYaMK94T.qLLw0g();
                    i22 = i11;
                    z14 = z13;
                    jqavh4 = jqavh2;
                    i21 = iEszJ2B0a;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.U080F
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return JmXmcSi.qLLw0g(jqavh4, text, time, messageState, z10, i21, z14, i22, onTaggedUserClick, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i14 |= 12582912;
            if ((i13 & 256) != 0) {
                i14 |= 100663296;
            } else if ((i12 & 100663296) == 0) {
                if (sFMiYaMK94T.aNB31q(onTaggedUserClick)) {
                    i19 = 67108864;
                } else {
                    i19 = 33554432;
                }
                i14 |= i19;
            }
            if ((38347923 & i14) == 38347922) {
                if (i23 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i24 != 0) {
                    iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                }
                if (i15 != 0) {
                    z13 = true;
                }
                if (i17 != 0) {
                    i20 = IntCompanionObject.MAX_VALUE;
                } else {
                    i20 = i11;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(876616968, i14, -1, "com.paytm.android.chat.ui.components.message.ChatMessageFlexboxLayout (ChatMessage.kt:269)");
                }
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = new com.paytm.android.chat.ui.utils.AAnYcst();
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                aAnYcst = (com.paytm.android.chat.ui.utils.AAnYcst) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                zTkvew3GA0EO = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).gA0EO();
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                androidx.compose.ui.JQAVH jqavh6 = jqavh3;
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(fxz8mb.Jg4Z0Io9.aXYSYCVY(zTkvew3GA0EO.uYRSwDm()), null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(615335562);
                if (com.paytm.android.chat.utils.HicDZW.aXYSYCVY(text.eszJ2B0a().qLLw0g())) {
                    zPJpxWz(fjjWA4N, com.paytm.android.chat.ui.components.common.W7Cnq5.osx7Pl0E(35, sFMiYaMK94T, 6));
                }
                sFMiYaMK94T.uYRSwDm();
                boolean z16 = z13;
                int i26 = iEszJ2B0a;
                jqavh4 = jqavh6;
                androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl2 = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1898141449, true, new AAnYcst(jqavh4, text, i26, z16, i20, aAnYcst, onTaggedUserClick, time, messageState, z12, fjjWA4N), sFMiYaMK94T, 54);
                sFMiYaMK94T.rJCQt16(5004770);
                zANB31q = sFMiYaMK94T.aNB31q(aAnYcst);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (zANB31q) {
                    objSgXstV3 = new MY3jR(aAnYcst);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new MY3jR(aAnYcst);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                androidx.compose.ui.layout.UvR31Td uvR31Td2 = (androidx.compose.ui.layout.UvR31Td) objSgXstV3;
                sFMiYaMK94T.uYRSwDm();
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh4);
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
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31Td2, mY3jR3.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
                function2AXYSYCVY = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
                mY3jRIvfTYNl2.invoke(sFMiYaMK94T, 6);
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                i21 = i26;
                z14 = z16;
                i22 = i20;
            } else {
                if (i23 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i24 != 0) {
                    iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                }
                if (i15 != 0) {
                    z13 = true;
                }
                if (i17 != 0) {
                    i20 = IntCompanionObject.MAX_VALUE;
                } else {
                    i20 = i11;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(876616968, i14, -1, "com.paytm.android.chat.ui.components.message.ChatMessageFlexboxLayout (ChatMessage.kt:269)");
                }
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = new com.paytm.android.chat.ui.utils.AAnYcst();
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                aAnYcst = (com.paytm.android.chat.ui.utils.AAnYcst) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                zTkvew3GA0EO = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).gA0EO();
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                androidx.compose.ui.JQAVH jqavh7 = jqavh3;
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(fxz8mb.Jg4Z0Io9.aXYSYCVY(zTkvew3GA0EO.uYRSwDm()), null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(615335562);
                if (com.paytm.android.chat.utils.HicDZW.aXYSYCVY(text.eszJ2B0a().qLLw0g())) {
                    zPJpxWz(fjjWA4N, com.paytm.android.chat.ui.components.common.W7Cnq5.osx7Pl0E(35, sFMiYaMK94T, 6));
                }
                sFMiYaMK94T.uYRSwDm();
                boolean z17 = z13;
                int i27 = iEszJ2B0a;
                jqavh4 = jqavh7;
                androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl3 = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1898141449, true, new AAnYcst(jqavh4, text, i27, z17, i20, aAnYcst, onTaggedUserClick, time, messageState, z12, fjjWA4N), sFMiYaMK94T, 54);
                sFMiYaMK94T.rJCQt16(5004770);
                zANB31q = sFMiYaMK94T.aNB31q(aAnYcst);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (zANB31q) {
                    objSgXstV3 = new MY3jR(aAnYcst);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new MY3jR(aAnYcst);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                androidx.compose.ui.layout.UvR31Td uvR31Td3 = (androidx.compose.ui.layout.UvR31Td) objSgXstV3;
                sFMiYaMK94T.uYRSwDm();
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh4);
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
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31Td3, mY3jR4.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR4.dUI84());
                function2AXYSYCVY = mY3jR4.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR4.osx7Pl0E());
                mY3jRIvfTYNl3.invoke(sFMiYaMK94T, 6);
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                i21 = i27;
                z14 = z17;
                i22 = i20;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.U080F
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return JmXmcSi.qLLw0g(jqavh4, text, time, messageState, z10, i21, z14, i22, onTaggedUserClick, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i14 |= 196608;
        iEszJ2B0a = i10;
        i15 = i13 & 64;
        if (i15 != 0) {
            i14 |= 1572864;
            z13 = z11;
        } else {
            z13 = z11;
            if ((i12 & 1572864) == 0) {
                if (sFMiYaMK94T.rtsRj(z13)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i14 |= i16;
            }
        }
        i17 = i13 & 128;
        if (i17 != 0) {
            if ((i12 & 12582912) == 0) {
                if (sFMiYaMK94T.n84TFkA9(i11)) {
                    i18 = 8388608;
                } else {
                    i18 = 4194304;
                }
                i14 |= i18;
            }
            if ((i13 & 256) != 0) {
                i14 |= 100663296;
            } else if ((i12 & 100663296) == 0) {
                if (sFMiYaMK94T.aNB31q(onTaggedUserClick)) {
                    i19 = 67108864;
                } else {
                    i19 = 33554432;
                }
                i14 |= i19;
            }
            if ((38347923 & i14) == 38347922) {
                if (i23 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i24 != 0) {
                    iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                }
                if (i15 != 0) {
                    z13 = true;
                }
                if (i17 != 0) {
                    i20 = IntCompanionObject.MAX_VALUE;
                } else {
                    i20 = i11;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(876616968, i14, -1, "com.paytm.android.chat.ui.components.message.ChatMessageFlexboxLayout (ChatMessage.kt:269)");
                }
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = new com.paytm.android.chat.ui.utils.AAnYcst();
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                aAnYcst = (com.paytm.android.chat.ui.utils.AAnYcst) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                zTkvew3GA0EO = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).gA0EO();
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                androidx.compose.ui.JQAVH jqavh8 = jqavh3;
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(fxz8mb.Jg4Z0Io9.aXYSYCVY(zTkvew3GA0EO.uYRSwDm()), null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(615335562);
                if (com.paytm.android.chat.utils.HicDZW.aXYSYCVY(text.eszJ2B0a().qLLw0g())) {
                    zPJpxWz(fjjWA4N, com.paytm.android.chat.ui.components.common.W7Cnq5.osx7Pl0E(35, sFMiYaMK94T, 6));
                }
                sFMiYaMK94T.uYRSwDm();
                boolean z18 = z13;
                int i28 = iEszJ2B0a;
                jqavh4 = jqavh8;
                androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl4 = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1898141449, true, new AAnYcst(jqavh4, text, i28, z18, i20, aAnYcst, onTaggedUserClick, time, messageState, z12, fjjWA4N), sFMiYaMK94T, 54);
                sFMiYaMK94T.rJCQt16(5004770);
                zANB31q = sFMiYaMK94T.aNB31q(aAnYcst);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (zANB31q) {
                    objSgXstV3 = new MY3jR(aAnYcst);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new MY3jR(aAnYcst);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                androidx.compose.ui.layout.UvR31Td uvR31Td4 = (androidx.compose.ui.layout.UvR31Td) objSgXstV3;
                sFMiYaMK94T.uYRSwDm();
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh4);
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
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31Td4, mY3jR5.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp4, mY3jR5.dUI84());
                function2AXYSYCVY = mY3jR5.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E4, mY3jR5.osx7Pl0E());
                mY3jRIvfTYNl4.invoke(sFMiYaMK94T, 6);
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                i21 = i28;
                z14 = z18;
                i22 = i20;
            } else {
                if (i23 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i24 != 0) {
                    iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
                }
                if (i15 != 0) {
                    z13 = true;
                }
                if (i17 != 0) {
                    i20 = IntCompanionObject.MAX_VALUE;
                } else {
                    i20 = i11;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(876616968, i14, -1, "com.paytm.android.chat.ui.components.message.ChatMessageFlexboxLayout (ChatMessage.kt:269)");
                }
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = new com.paytm.android.chat.ui.utils.AAnYcst();
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                aAnYcst = (com.paytm.android.chat.ui.utils.AAnYcst) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                zTkvew3GA0EO = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).gA0EO();
                sFMiYaMK94T.rJCQt16(1849434622);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                androidx.compose.ui.JQAVH jqavh9 = jqavh3;
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(fxz8mb.Jg4Z0Io9.aXYSYCVY(zTkvew3GA0EO.uYRSwDm()), null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(615335562);
                if (com.paytm.android.chat.utils.HicDZW.aXYSYCVY(text.eszJ2B0a().qLLw0g())) {
                    zPJpxWz(fjjWA4N, com.paytm.android.chat.ui.components.common.W7Cnq5.osx7Pl0E(35, sFMiYaMK94T, 6));
                }
                sFMiYaMK94T.uYRSwDm();
                boolean z19 = z13;
                int i29 = iEszJ2B0a;
                jqavh4 = jqavh9;
                androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl5 = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1898141449, true, new AAnYcst(jqavh4, text, i29, z19, i20, aAnYcst, onTaggedUserClick, time, messageState, z12, fjjWA4N), sFMiYaMK94T, 54);
                sFMiYaMK94T.rJCQt16(5004770);
                zANB31q = sFMiYaMK94T.aNB31q(aAnYcst);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (zANB31q) {
                    objSgXstV3 = new MY3jR(aAnYcst);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                } else {
                    objSgXstV3 = new MY3jR(aAnYcst);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                androidx.compose.ui.layout.UvR31Td uvR31Td5 = (androidx.compose.ui.layout.UvR31Td) objSgXstV3;
                sFMiYaMK94T.uYRSwDm();
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh4);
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
                sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31Td5, mY3jR6.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR6.dUI84());
                function2AXYSYCVY = mY3jR6.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR6.osx7Pl0E());
                mY3jRIvfTYNl5.invoke(sFMiYaMK94T, 6);
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                i21 = i29;
                z14 = z19;
                i22 = i20;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.U080F
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return JmXmcSi.qLLw0g(jqavh4, text, time, messageState, z10, i21, z14, i22, onTaggedUserClick, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i14 |= 12582912;
        if ((i13 & 256) != 0) {
            i14 |= 100663296;
        } else if ((i12 & 100663296) == 0) {
            if (sFMiYaMK94T.aNB31q(onTaggedUserClick)) {
                i19 = 67108864;
            } else {
                i19 = 33554432;
            }
            i14 |= i19;
        }
        if ((38347923 & i14) == 38347922) {
            if (i23 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i24 != 0) {
                iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
            }
            if (i15 != 0) {
                z13 = true;
            }
            if (i17 != 0) {
                i20 = IntCompanionObject.MAX_VALUE;
            } else {
                i20 = i11;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(876616968, i14, -1, "com.paytm.android.chat.ui.components.message.ChatMessageFlexboxLayout (ChatMessage.kt:269)");
            }
            sFMiYaMK94T.rJCQt16(1849434622);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = new com.paytm.android.chat.ui.utils.AAnYcst();
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            aAnYcst = (com.paytm.android.chat.ui.utils.AAnYcst) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            zTkvew3GA0EO = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).gA0EO();
            sFMiYaMK94T.rJCQt16(1849434622);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            androidx.compose.ui.JQAVH jqavh10 = jqavh3;
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(fxz8mb.Jg4Z0Io9.aXYSYCVY(zTkvew3GA0EO.uYRSwDm()), null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(615335562);
            if (com.paytm.android.chat.utils.HicDZW.aXYSYCVY(text.eszJ2B0a().qLLw0g())) {
                zPJpxWz(fjjWA4N, com.paytm.android.chat.ui.components.common.W7Cnq5.osx7Pl0E(35, sFMiYaMK94T, 6));
            }
            sFMiYaMK94T.uYRSwDm();
            boolean z110 = z13;
            int i210 = iEszJ2B0a;
            jqavh4 = jqavh10;
            androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl6 = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1898141449, true, new AAnYcst(jqavh4, text, i210, z110, i20, aAnYcst, onTaggedUserClick, time, messageState, z12, fjjWA4N), sFMiYaMK94T, 54);
            sFMiYaMK94T.rJCQt16(5004770);
            zANB31q = sFMiYaMK94T.aNB31q(aAnYcst);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (zANB31q) {
                objSgXstV3 = new MY3jR(aAnYcst);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            } else {
                objSgXstV3 = new MY3jR(aAnYcst);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            androidx.compose.ui.layout.UvR31Td uvR31Td6 = (androidx.compose.ui.layout.UvR31Td) objSgXstV3;
            sFMiYaMK94T.uYRSwDm();
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh4);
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31Td6, mY3jR7.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp6, mY3jR7.dUI84());
            function2AXYSYCVY = mY3jR7.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E6, mY3jR7.osx7Pl0E());
            mY3jRIvfTYNl6.invoke(sFMiYaMK94T, 6);
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            i21 = i210;
            z14 = z110;
            i22 = i20;
        } else {
            if (i23 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i24 != 0) {
                iEszJ2B0a = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.eszJ2B0a();
            }
            if (i15 != 0) {
                z13 = true;
            }
            if (i17 != 0) {
                i20 = IntCompanionObject.MAX_VALUE;
            } else {
                i20 = i11;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(876616968, i14, -1, "com.paytm.android.chat.ui.components.message.ChatMessageFlexboxLayout (ChatMessage.kt:269)");
            }
            sFMiYaMK94T.rJCQt16(1849434622);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = new com.paytm.android.chat.ui.utils.AAnYcst();
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            aAnYcst = (com.paytm.android.chat.ui.utils.AAnYcst) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            zTkvew3GA0EO = ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).gA0EO();
            sFMiYaMK94T.rJCQt16(1849434622);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            androidx.compose.ui.JQAVH jqavh11 = jqavh3;
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(fxz8mb.Jg4Z0Io9.aXYSYCVY(zTkvew3GA0EO.uYRSwDm()), null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(615335562);
            if (com.paytm.android.chat.utils.HicDZW.aXYSYCVY(text.eszJ2B0a().qLLw0g())) {
                zPJpxWz(fjjWA4N, com.paytm.android.chat.ui.components.common.W7Cnq5.osx7Pl0E(35, sFMiYaMK94T, 6));
            }
            sFMiYaMK94T.uYRSwDm();
            boolean z111 = z13;
            int i211 = iEszJ2B0a;
            jqavh4 = jqavh11;
            androidx.compose.runtime.internal.MY3jR mY3jRIvfTYNl7 = androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1898141449, true, new AAnYcst(jqavh4, text, i211, z111, i20, aAnYcst, onTaggedUserClick, time, messageState, z12, fjjWA4N), sFMiYaMK94T, 54);
            sFMiYaMK94T.rJCQt16(5004770);
            zANB31q = sFMiYaMK94T.aNB31q(aAnYcst);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (zANB31q) {
                objSgXstV3 = new MY3jR(aAnYcst);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            } else {
                objSgXstV3 = new MY3jR(aAnYcst);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            androidx.compose.ui.layout.UvR31Td uvR31Td7 = (androidx.compose.ui.layout.UvR31Td) objSgXstV3;
            sFMiYaMK94T.uYRSwDm();
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh4);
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
            sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31Td7, mY3jR8.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp7, mY3jR8.dUI84());
            function2AXYSYCVY = mY3jR8.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E7, mY3jR8.osx7Pl0E());
            mY3jRIvfTYNl7.invoke(sFMiYaMK94T, 6);
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            i21 = i211;
            z14 = z111;
            i22 = i20;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.U080F
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return JmXmcSi.qLLw0g(jqavh4, text, time, messageState, z10, i21, z14, i22, onTaggedUserClick, i12, i13, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final float oyaOvpOs(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((fxz8mb.GU39Hcg) fjjWA4N.getValue()).rJCQt16();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x013b  */
    /* JADX WARN: Code duplicated, block: B:103:0x013f  */
    /* JADX WARN: Code duplicated, block: B:105:0x0145  */
    /* JADX WARN: Code duplicated, block: B:106:0x0148  */
    /* JADX WARN: Code duplicated, block: B:110:0x0150  */
    /* JADX WARN: Code duplicated, block: B:111:0x0157  */
    /* JADX WARN: Code duplicated, block: B:113:0x015b  */
    /* JADX WARN: Code duplicated, block: B:115:0x0163  */
    /* JADX WARN: Code duplicated, block: B:116:0x0166  */
    /* JADX WARN: Code duplicated, block: B:118:0x016b  */
    /* JADX WARN: Code duplicated, block: B:121:0x0173  */
    /* JADX WARN: Code duplicated, block: B:123:0x0178  */
    /* JADX WARN: Code duplicated, block: B:125:0x017c  */
    /* JADX WARN: Code duplicated, block: B:128:0x0183  */
    /* JADX WARN: Code duplicated, block: B:132:0x0194  */
    /* JADX WARN: Code duplicated, block: B:138:0x01ac A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:139:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:140:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:143:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:144:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:146:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:149:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:152:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:154:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:157:0x0202  */
    /* JADX WARN: Code duplicated, block: B:161:0x020d  */
    /* JADX WARN: Code duplicated, block: B:163:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x008c  */
    /* JADX WARN: Code duplicated, block: B:37:0x008f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0093  */
    /* JADX WARN: Code duplicated, block: B:41:0x0099  */
    /* JADX WARN: Code duplicated, block: B:42:0x009c  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:56:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:57:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:61:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:66:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:68:0x00de  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:79:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:81:0x0100  */
    /* JADX WARN: Code duplicated, block: B:83:0x0108  */
    /* JADX WARN: Code duplicated, block: B:84:0x010b  */
    /* JADX WARN: Code duplicated, block: B:88:0x0115  */
    /* JADX WARN: Code duplicated, block: B:90:0x011c  */
    /* JADX WARN: Code duplicated, block: B:92:0x0120  */
    /* JADX WARN: Code duplicated, block: B:94:0x012a  */
    /* JADX WARN: Code duplicated, block: B:95:0x012d  */
    /* JADX WARN: Code duplicated, block: B:99:0x0137  */
    public static final void q1ORKN(androidx.compose.ui.JQAVH jqavh, String str, String str2, final C2.RFQ3AA8 text, final String time, final ChatMessageState messageState, final boolean z10, final boolean z11, C2.GU39Hcg gU39Hcg, final Function1 onTaggedUserClick, final boolean z12, final Function1 onReplyMessageClick, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11, final int i12) {
        androidx.compose.ui.JQAVH jqavh2;
        int i13;
        String str3;
        int i14;
        int i15;
        int i16;
        boolean z13;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        boolean z14;
        int i23;
        int i24;
        int i25;
        androidx.compose.ui.JQAVH jqavh3;
        String str4;
        final String str5;
        final String str6;
        final C2.GU39Hcg gU39Hcg2;
        final androidx.compose.ui.JQAVH jqavh4;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(time, "time");
        Intrinsics.checkNotNullParameter(messageState, "messageState");
        Intrinsics.checkNotNullParameter(onTaggedUserClick, "onTaggedUserClick");
        Intrinsics.checkNotNullParameter(onReplyMessageClick, "onReplyMessageClick");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-204319364);
        int i26 = i12 & 1;
        if (i26 != 0) {
            i13 = i10 | 6;
            jqavh2 = jqavh;
        } else if ((i10 & 6) == 0) {
            jqavh2 = jqavh;
            i13 = (sFMiYaMK94T.mTWLV(jqavh2) ? 4 : 2) | i10;
        } else {
            jqavh2 = jqavh;
            i13 = i10;
        }
        int i27 = i12 & 2;
        if (i27 != 0) {
            i13 |= 48;
        } else if ((i10 & 48) == 0) {
            i13 |= sFMiYaMK94T.mTWLV(str) ? 32 : 16;
        }
        int i28 = i12 & 4;
        if (i28 == 0) {
            if ((i10 & 384) == 0) {
                str3 = str2;
                i13 |= sFMiYaMK94T.mTWLV(str3) ? 256 : 128;
            }
            if ((i12 & 8) != 0) {
                i13 |= 3072;
            } else if ((i10 & 3072) == 0) {
                if (sFMiYaMK94T.mTWLV(text)) {
                    i14 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i14 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i13 |= i14;
            }
            if ((i12 & 16) != 0) {
                i13 |= 24576;
            } else if ((i10 & 24576) == 0) {
                if (sFMiYaMK94T.mTWLV(time)) {
                    i15 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i15 = 8192;
                }
                i13 |= i15;
            }
            if ((i12 & 32) != 0) {
                i13 |= 196608;
            } else if ((i10 & 196608) == 0) {
                if (sFMiYaMK94T.n84TFkA9(messageState.ordinal())) {
                    i16 = 131072;
                } else {
                    i16 = 65536;
                }
                i13 |= i16;
            }
            if ((i12 & 64) != 0) {
                if ((i10 & 1572864) == 0) {
                    z13 = z10;
                    if (sFMiYaMK94T.rtsRj(z13)) {
                        i17 = 1048576;
                    } else {
                        i17 = 524288;
                    }
                    i13 |= i17;
                }
                if ((i12 & 128) != 0) {
                    if ((i10 & 12582912) == 0) {
                        if (sFMiYaMK94T.rtsRj(z11)) {
                            i18 = 8388608;
                        } else {
                            i18 = 4194304;
                        }
                        i13 |= i18;
                    }
                    i19 = i12 & 256;
                    if (i19 != 0) {
                        if ((i10 & 100663296) == 0) {
                            if (sFMiYaMK94T.mTWLV(gU39Hcg)) {
                                i20 = 67108864;
                            } else {
                                i20 = 33554432;
                            }
                            i13 |= i20;
                        }
                        if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            i13 |= 805306368;
                        } else if ((i10 & 805306368) == 0) {
                            if (sFMiYaMK94T.aNB31q(onTaggedUserClick)) {
                                i21 = 536870912;
                            } else {
                                i21 = 268435456;
                            }
                            i13 |= i21;
                        }
                        i22 = i13;
                        if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                            i23 = i11 | 6;
                            z14 = z12;
                        } else if ((i11 & 6) == 0) {
                            z14 = z12;
                            if (sFMiYaMK94T.rtsRj(z14)) {
                                i24 = 4;
                            } else {
                                i24 = 2;
                            }
                            i23 = i11 | i24;
                        } else {
                            z14 = z12;
                            i23 = i11;
                        }
                        if ((i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
                            i23 |= 48;
                        } else if ((i11 & 48) == 0) {
                            i23 |= sFMiYaMK94T.aNB31q(onReplyMessageClick) ? 32 : 16;
                        }
                        i25 = i23;
                        if ((i22 & 306783379) != 306783378 && (i25 & 19) == 18 && sFMiYaMK94T.aXYSYCVY()) {
                            sFMiYaMK94T.qLLw0g();
                            str5 = str;
                            gU39Hcg2 = gU39Hcg;
                            str6 = str3;
                            jqavh4 = jqavh2;
                        } else {
                            if (i26 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if (i27 != 0) {
                                str4 = null;
                            } else {
                                str4 = str;
                            }
                            if (i28 != 0) {
                                str3 = null;
                            }
                            C2.GU39Hcg gU39Hcg3 = i19 == 0 ? gU39Hcg : null;
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(-204319364, i22, i25, "com.paytm.android.chat.ui.components.message.ChatMessageRow (ChatMessage.kt:198)");
                            }
                            androidx.compose.ui.JQAVH jqavh5 = jqavh3;
                            str5 = str4;
                            C2.GU39Hcg gU39Hcg4 = gU39Hcg3;
                            str6 = str3;
                            com.paytm.android.chat.ui.components.common.VX4rr.zDWsfFRp(jqavh5, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(277107058, true, new RFQ3AA8(z14, str5, str6, gU39Hcg4, z11, onReplyMessageClick, z13, text, time, messageState, onTaggedUserClick), sFMiYaMK94T, 54), sFMiYaMK94T, (i22 & 14) | 48, 0);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                            gU39Hcg2 = gU39Hcg4;
                            jqavh4 = jqavh5;
                        }
                        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.SFMiYa
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return JmXmcSi.uTIfLNK0(jqavh4, str5, str6, text, time, messageState, z10, z11, gU39Hcg2, onTaggedUserClick, z12, onReplyMessageClick, i10, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i13 |= 100663296;
                    if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        i13 |= 805306368;
                    } else if ((i10 & 805306368) == 0) {
                        if (sFMiYaMK94T.aNB31q(onTaggedUserClick)) {
                            i21 = 536870912;
                        } else {
                            i21 = 268435456;
                        }
                        i13 |= i21;
                    }
                    i22 = i13;
                    if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                        i23 = i11 | 6;
                        z14 = z12;
                    } else if ((i11 & 6) == 0) {
                        z14 = z12;
                        if (sFMiYaMK94T.rtsRj(z14)) {
                            i24 = 4;
                        } else {
                            i24 = 2;
                        }
                        i23 = i11 | i24;
                    } else {
                        z14 = z12;
                        i23 = i11;
                    }
                    if ((i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
                        i23 |= 48;
                    } else if ((i11 & 48) == 0) {
                        i23 |= sFMiYaMK94T.aNB31q(onReplyMessageClick) ? 32 : 16;
                    }
                    i25 = i23;
                    if ((i22 & 306783379) != 306783378) {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i27 != 0) {
                            str4 = null;
                        } else {
                            str4 = str;
                        }
                        if (i28 != 0) {
                            str3 = null;
                        }
                        if (i19 == 0) {
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-204319364, i22, i25, "com.paytm.android.chat.ui.components.message.ChatMessageRow (ChatMessage.kt:198)");
                        }
                        androidx.compose.ui.JQAVH jqavh6 = jqavh3;
                        str5 = str4;
                        C2.GU39Hcg gU39Hcg5 = gU39Hcg3;
                        str6 = str3;
                        com.paytm.android.chat.ui.components.common.VX4rr.zDWsfFRp(jqavh6, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(277107058, true, new RFQ3AA8(z14, str5, str6, gU39Hcg5, z11, onReplyMessageClick, z13, text, time, messageState, onTaggedUserClick), sFMiYaMK94T, 54), sFMiYaMK94T, (i22 & 14) | 48, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        gU39Hcg2 = gU39Hcg5;
                        jqavh4 = jqavh6;
                    } else {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i27 != 0) {
                            str4 = null;
                        } else {
                            str4 = str;
                        }
                        if (i28 != 0) {
                            str3 = null;
                        }
                        if (i19 == 0) {
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-204319364, i22, i25, "com.paytm.android.chat.ui.components.message.ChatMessageRow (ChatMessage.kt:198)");
                        }
                        androidx.compose.ui.JQAVH jqavh7 = jqavh3;
                        str5 = str4;
                        C2.GU39Hcg gU39Hcg6 = gU39Hcg3;
                        str6 = str3;
                        com.paytm.android.chat.ui.components.common.VX4rr.zDWsfFRp(jqavh7, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(277107058, true, new RFQ3AA8(z14, str5, str6, gU39Hcg6, z11, onReplyMessageClick, z13, text, time, messageState, onTaggedUserClick), sFMiYaMK94T, 54), sFMiYaMK94T, (i22 & 14) | 48, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        gU39Hcg2 = gU39Hcg6;
                        jqavh4 = jqavh7;
                    }
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.SFMiYa
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return JmXmcSi.uTIfLNK0(jqavh4, str5, str6, text, time, messageState, z10, z11, gU39Hcg2, onTaggedUserClick, z12, onReplyMessageClick, i10, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 12582912;
                i19 = i12 & 256;
                if (i19 != 0) {
                    if ((i10 & 100663296) == 0) {
                        if (sFMiYaMK94T.mTWLV(gU39Hcg)) {
                            i20 = 67108864;
                        } else {
                            i20 = 33554432;
                        }
                        i13 |= i20;
                    }
                    if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        i13 |= 805306368;
                    } else if ((i10 & 805306368) == 0) {
                        if (sFMiYaMK94T.aNB31q(onTaggedUserClick)) {
                            i21 = 536870912;
                        } else {
                            i21 = 268435456;
                        }
                        i13 |= i21;
                    }
                    i22 = i13;
                    if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                        i23 = i11 | 6;
                        z14 = z12;
                    } else if ((i11 & 6) == 0) {
                        z14 = z12;
                        if (sFMiYaMK94T.rtsRj(z14)) {
                            i24 = 4;
                        } else {
                            i24 = 2;
                        }
                        i23 = i11 | i24;
                    } else {
                        z14 = z12;
                        i23 = i11;
                    }
                    if ((i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
                        i23 |= 48;
                    } else if ((i11 & 48) == 0) {
                        i23 |= sFMiYaMK94T.aNB31q(onReplyMessageClick) ? 32 : 16;
                    }
                    i25 = i23;
                    if ((i22 & 306783379) != 306783378) {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i27 != 0) {
                            str4 = null;
                        } else {
                            str4 = str;
                        }
                        if (i28 != 0) {
                            str3 = null;
                        }
                        if (i19 == 0) {
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-204319364, i22, i25, "com.paytm.android.chat.ui.components.message.ChatMessageRow (ChatMessage.kt:198)");
                        }
                        androidx.compose.ui.JQAVH jqavh8 = jqavh3;
                        str5 = str4;
                        C2.GU39Hcg gU39Hcg7 = gU39Hcg3;
                        str6 = str3;
                        com.paytm.android.chat.ui.components.common.VX4rr.zDWsfFRp(jqavh8, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(277107058, true, new RFQ3AA8(z14, str5, str6, gU39Hcg7, z11, onReplyMessageClick, z13, text, time, messageState, onTaggedUserClick), sFMiYaMK94T, 54), sFMiYaMK94T, (i22 & 14) | 48, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        gU39Hcg2 = gU39Hcg7;
                        jqavh4 = jqavh8;
                    } else {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i27 != 0) {
                            str4 = null;
                        } else {
                            str4 = str;
                        }
                        if (i28 != 0) {
                            str3 = null;
                        }
                        if (i19 == 0) {
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-204319364, i22, i25, "com.paytm.android.chat.ui.components.message.ChatMessageRow (ChatMessage.kt:198)");
                        }
                        androidx.compose.ui.JQAVH jqavh9 = jqavh3;
                        str5 = str4;
                        C2.GU39Hcg gU39Hcg8 = gU39Hcg3;
                        str6 = str3;
                        com.paytm.android.chat.ui.components.common.VX4rr.zDWsfFRp(jqavh9, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(277107058, true, new RFQ3AA8(z14, str5, str6, gU39Hcg8, z11, onReplyMessageClick, z13, text, time, messageState, onTaggedUserClick), sFMiYaMK94T, 54), sFMiYaMK94T, (i22 & 14) | 48, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        gU39Hcg2 = gU39Hcg8;
                        jqavh4 = jqavh9;
                    }
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.SFMiYa
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return JmXmcSi.uTIfLNK0(jqavh4, str5, str6, text, time, messageState, z10, z11, gU39Hcg2, onTaggedUserClick, z12, onReplyMessageClick, i10, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 100663296;
                if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    i13 |= 805306368;
                } else if ((i10 & 805306368) == 0) {
                    if (sFMiYaMK94T.aNB31q(onTaggedUserClick)) {
                        i21 = 536870912;
                    } else {
                        i21 = 268435456;
                    }
                    i13 |= i21;
                }
                i22 = i13;
                if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                    i23 = i11 | 6;
                    z14 = z12;
                } else if ((i11 & 6) == 0) {
                    z14 = z12;
                    if (sFMiYaMK94T.rtsRj(z14)) {
                        i24 = 4;
                    } else {
                        i24 = 2;
                    }
                    i23 = i11 | i24;
                } else {
                    z14 = z12;
                    i23 = i11;
                }
                if ((i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
                    i23 |= 48;
                } else if ((i11 & 48) == 0) {
                    i23 |= sFMiYaMK94T.aNB31q(onReplyMessageClick) ? 32 : 16;
                }
                i25 = i23;
                if ((i22 & 306783379) != 306783378) {
                    if (i26 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i27 != 0) {
                        str4 = null;
                    } else {
                        str4 = str;
                    }
                    if (i28 != 0) {
                        str3 = null;
                    }
                    if (i19 == 0) {
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-204319364, i22, i25, "com.paytm.android.chat.ui.components.message.ChatMessageRow (ChatMessage.kt:198)");
                    }
                    androidx.compose.ui.JQAVH jqavh10 = jqavh3;
                    str5 = str4;
                    C2.GU39Hcg gU39Hcg9 = gU39Hcg3;
                    str6 = str3;
                    com.paytm.android.chat.ui.components.common.VX4rr.zDWsfFRp(jqavh10, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(277107058, true, new RFQ3AA8(z14, str5, str6, gU39Hcg9, z11, onReplyMessageClick, z13, text, time, messageState, onTaggedUserClick), sFMiYaMK94T, 54), sFMiYaMK94T, (i22 & 14) | 48, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    gU39Hcg2 = gU39Hcg9;
                    jqavh4 = jqavh10;
                } else {
                    if (i26 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i27 != 0) {
                        str4 = null;
                    } else {
                        str4 = str;
                    }
                    if (i28 != 0) {
                        str3 = null;
                    }
                    if (i19 == 0) {
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-204319364, i22, i25, "com.paytm.android.chat.ui.components.message.ChatMessageRow (ChatMessage.kt:198)");
                    }
                    androidx.compose.ui.JQAVH jqavh11 = jqavh3;
                    str5 = str4;
                    C2.GU39Hcg gU39Hcg10 = gU39Hcg3;
                    str6 = str3;
                    com.paytm.android.chat.ui.components.common.VX4rr.zDWsfFRp(jqavh11, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(277107058, true, new RFQ3AA8(z14, str5, str6, gU39Hcg10, z11, onReplyMessageClick, z13, text, time, messageState, onTaggedUserClick), sFMiYaMK94T, 54), sFMiYaMK94T, (i22 & 14) | 48, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    gU39Hcg2 = gU39Hcg10;
                    jqavh4 = jqavh11;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.SFMiYa
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return JmXmcSi.uTIfLNK0(jqavh4, str5, str6, text, time, messageState, z10, z11, gU39Hcg2, onTaggedUserClick, z12, onReplyMessageClick, i10, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 1572864;
            z13 = z10;
            if ((i12 & 128) != 0) {
                if ((i10 & 12582912) == 0) {
                    if (sFMiYaMK94T.rtsRj(z11)) {
                        i18 = 8388608;
                    } else {
                        i18 = 4194304;
                    }
                    i13 |= i18;
                }
                i19 = i12 & 256;
                if (i19 != 0) {
                    if ((i10 & 100663296) == 0) {
                        if (sFMiYaMK94T.mTWLV(gU39Hcg)) {
                            i20 = 67108864;
                        } else {
                            i20 = 33554432;
                        }
                        i13 |= i20;
                    }
                    if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        i13 |= 805306368;
                    } else if ((i10 & 805306368) == 0) {
                        if (sFMiYaMK94T.aNB31q(onTaggedUserClick)) {
                            i21 = 536870912;
                        } else {
                            i21 = 268435456;
                        }
                        i13 |= i21;
                    }
                    i22 = i13;
                    if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                        i23 = i11 | 6;
                        z14 = z12;
                    } else if ((i11 & 6) == 0) {
                        z14 = z12;
                        if (sFMiYaMK94T.rtsRj(z14)) {
                            i24 = 4;
                        } else {
                            i24 = 2;
                        }
                        i23 = i11 | i24;
                    } else {
                        z14 = z12;
                        i23 = i11;
                    }
                    if ((i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
                        i23 |= 48;
                    } else if ((i11 & 48) == 0) {
                        i23 |= sFMiYaMK94T.aNB31q(onReplyMessageClick) ? 32 : 16;
                    }
                    i25 = i23;
                    if ((i22 & 306783379) != 306783378) {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i27 != 0) {
                            str4 = null;
                        } else {
                            str4 = str;
                        }
                        if (i28 != 0) {
                            str3 = null;
                        }
                        if (i19 == 0) {
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-204319364, i22, i25, "com.paytm.android.chat.ui.components.message.ChatMessageRow (ChatMessage.kt:198)");
                        }
                        androidx.compose.ui.JQAVH jqavh12 = jqavh3;
                        str5 = str4;
                        C2.GU39Hcg gU39Hcg11 = gU39Hcg3;
                        str6 = str3;
                        com.paytm.android.chat.ui.components.common.VX4rr.zDWsfFRp(jqavh12, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(277107058, true, new RFQ3AA8(z14, str5, str6, gU39Hcg11, z11, onReplyMessageClick, z13, text, time, messageState, onTaggedUserClick), sFMiYaMK94T, 54), sFMiYaMK94T, (i22 & 14) | 48, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        gU39Hcg2 = gU39Hcg11;
                        jqavh4 = jqavh12;
                    } else {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i27 != 0) {
                            str4 = null;
                        } else {
                            str4 = str;
                        }
                        if (i28 != 0) {
                            str3 = null;
                        }
                        if (i19 == 0) {
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-204319364, i22, i25, "com.paytm.android.chat.ui.components.message.ChatMessageRow (ChatMessage.kt:198)");
                        }
                        androidx.compose.ui.JQAVH jqavh13 = jqavh3;
                        str5 = str4;
                        C2.GU39Hcg gU39Hcg12 = gU39Hcg3;
                        str6 = str3;
                        com.paytm.android.chat.ui.components.common.VX4rr.zDWsfFRp(jqavh13, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(277107058, true, new RFQ3AA8(z14, str5, str6, gU39Hcg12, z11, onReplyMessageClick, z13, text, time, messageState, onTaggedUserClick), sFMiYaMK94T, 54), sFMiYaMK94T, (i22 & 14) | 48, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        gU39Hcg2 = gU39Hcg12;
                        jqavh4 = jqavh13;
                    }
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.SFMiYa
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return JmXmcSi.uTIfLNK0(jqavh4, str5, str6, text, time, messageState, z10, z11, gU39Hcg2, onTaggedUserClick, z12, onReplyMessageClick, i10, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 100663296;
                if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    i13 |= 805306368;
                } else if ((i10 & 805306368) == 0) {
                    if (sFMiYaMK94T.aNB31q(onTaggedUserClick)) {
                        i21 = 536870912;
                    } else {
                        i21 = 268435456;
                    }
                    i13 |= i21;
                }
                i22 = i13;
                if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                    i23 = i11 | 6;
                    z14 = z12;
                } else if ((i11 & 6) == 0) {
                    z14 = z12;
                    if (sFMiYaMK94T.rtsRj(z14)) {
                        i24 = 4;
                    } else {
                        i24 = 2;
                    }
                    i23 = i11 | i24;
                } else {
                    z14 = z12;
                    i23 = i11;
                }
                if ((i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
                    i23 |= 48;
                } else if ((i11 & 48) == 0) {
                    i23 |= sFMiYaMK94T.aNB31q(onReplyMessageClick) ? 32 : 16;
                }
                i25 = i23;
                if ((i22 & 306783379) != 306783378) {
                    if (i26 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i27 != 0) {
                        str4 = null;
                    } else {
                        str4 = str;
                    }
                    if (i28 != 0) {
                        str3 = null;
                    }
                    if (i19 == 0) {
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-204319364, i22, i25, "com.paytm.android.chat.ui.components.message.ChatMessageRow (ChatMessage.kt:198)");
                    }
                    androidx.compose.ui.JQAVH jqavh14 = jqavh3;
                    str5 = str4;
                    C2.GU39Hcg gU39Hcg13 = gU39Hcg3;
                    str6 = str3;
                    com.paytm.android.chat.ui.components.common.VX4rr.zDWsfFRp(jqavh14, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(277107058, true, new RFQ3AA8(z14, str5, str6, gU39Hcg13, z11, onReplyMessageClick, z13, text, time, messageState, onTaggedUserClick), sFMiYaMK94T, 54), sFMiYaMK94T, (i22 & 14) | 48, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    gU39Hcg2 = gU39Hcg13;
                    jqavh4 = jqavh14;
                } else {
                    if (i26 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i27 != 0) {
                        str4 = null;
                    } else {
                        str4 = str;
                    }
                    if (i28 != 0) {
                        str3 = null;
                    }
                    if (i19 == 0) {
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-204319364, i22, i25, "com.paytm.android.chat.ui.components.message.ChatMessageRow (ChatMessage.kt:198)");
                    }
                    androidx.compose.ui.JQAVH jqavh15 = jqavh3;
                    str5 = str4;
                    C2.GU39Hcg gU39Hcg14 = gU39Hcg3;
                    str6 = str3;
                    com.paytm.android.chat.ui.components.common.VX4rr.zDWsfFRp(jqavh15, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(277107058, true, new RFQ3AA8(z14, str5, str6, gU39Hcg14, z11, onReplyMessageClick, z13, text, time, messageState, onTaggedUserClick), sFMiYaMK94T, 54), sFMiYaMK94T, (i22 & 14) | 48, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    gU39Hcg2 = gU39Hcg14;
                    jqavh4 = jqavh15;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.SFMiYa
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return JmXmcSi.uTIfLNK0(jqavh4, str5, str6, text, time, messageState, z10, z11, gU39Hcg2, onTaggedUserClick, z12, onReplyMessageClick, i10, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 12582912;
            i19 = i12 & 256;
            if (i19 != 0) {
                if ((i10 & 100663296) == 0) {
                    if (sFMiYaMK94T.mTWLV(gU39Hcg)) {
                        i20 = 67108864;
                    } else {
                        i20 = 33554432;
                    }
                    i13 |= i20;
                }
                if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    i13 |= 805306368;
                } else if ((i10 & 805306368) == 0) {
                    if (sFMiYaMK94T.aNB31q(onTaggedUserClick)) {
                        i21 = 536870912;
                    } else {
                        i21 = 268435456;
                    }
                    i13 |= i21;
                }
                i22 = i13;
                if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                    i23 = i11 | 6;
                    z14 = z12;
                } else if ((i11 & 6) == 0) {
                    z14 = z12;
                    if (sFMiYaMK94T.rtsRj(z14)) {
                        i24 = 4;
                    } else {
                        i24 = 2;
                    }
                    i23 = i11 | i24;
                } else {
                    z14 = z12;
                    i23 = i11;
                }
                if ((i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
                    i23 |= 48;
                } else if ((i11 & 48) == 0) {
                    i23 |= sFMiYaMK94T.aNB31q(onReplyMessageClick) ? 32 : 16;
                }
                i25 = i23;
                if ((i22 & 306783379) != 306783378) {
                    if (i26 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i27 != 0) {
                        str4 = null;
                    } else {
                        str4 = str;
                    }
                    if (i28 != 0) {
                        str3 = null;
                    }
                    if (i19 == 0) {
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-204319364, i22, i25, "com.paytm.android.chat.ui.components.message.ChatMessageRow (ChatMessage.kt:198)");
                    }
                    androidx.compose.ui.JQAVH jqavh16 = jqavh3;
                    str5 = str4;
                    C2.GU39Hcg gU39Hcg15 = gU39Hcg3;
                    str6 = str3;
                    com.paytm.android.chat.ui.components.common.VX4rr.zDWsfFRp(jqavh16, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(277107058, true, new RFQ3AA8(z14, str5, str6, gU39Hcg15, z11, onReplyMessageClick, z13, text, time, messageState, onTaggedUserClick), sFMiYaMK94T, 54), sFMiYaMK94T, (i22 & 14) | 48, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    gU39Hcg2 = gU39Hcg15;
                    jqavh4 = jqavh16;
                } else {
                    if (i26 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i27 != 0) {
                        str4 = null;
                    } else {
                        str4 = str;
                    }
                    if (i28 != 0) {
                        str3 = null;
                    }
                    if (i19 == 0) {
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-204319364, i22, i25, "com.paytm.android.chat.ui.components.message.ChatMessageRow (ChatMessage.kt:198)");
                    }
                    androidx.compose.ui.JQAVH jqavh17 = jqavh3;
                    str5 = str4;
                    C2.GU39Hcg gU39Hcg16 = gU39Hcg3;
                    str6 = str3;
                    com.paytm.android.chat.ui.components.common.VX4rr.zDWsfFRp(jqavh17, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(277107058, true, new RFQ3AA8(z14, str5, str6, gU39Hcg16, z11, onReplyMessageClick, z13, text, time, messageState, onTaggedUserClick), sFMiYaMK94T, 54), sFMiYaMK94T, (i22 & 14) | 48, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    gU39Hcg2 = gU39Hcg16;
                    jqavh4 = jqavh17;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.SFMiYa
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return JmXmcSi.uTIfLNK0(jqavh4, str5, str6, text, time, messageState, z10, z11, gU39Hcg2, onTaggedUserClick, z12, onReplyMessageClick, i10, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 100663296;
            if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                i13 |= 805306368;
            } else if ((i10 & 805306368) == 0) {
                if (sFMiYaMK94T.aNB31q(onTaggedUserClick)) {
                    i21 = 536870912;
                } else {
                    i21 = 268435456;
                }
                i13 |= i21;
            }
            i22 = i13;
            if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                i23 = i11 | 6;
                z14 = z12;
            } else if ((i11 & 6) == 0) {
                z14 = z12;
                if (sFMiYaMK94T.rtsRj(z14)) {
                    i24 = 4;
                } else {
                    i24 = 2;
                }
                i23 = i11 | i24;
            } else {
                z14 = z12;
                i23 = i11;
            }
            if ((i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
                i23 |= 48;
            } else if ((i11 & 48) == 0) {
                i23 |= sFMiYaMK94T.aNB31q(onReplyMessageClick) ? 32 : 16;
            }
            i25 = i23;
            if ((i22 & 306783379) != 306783378) {
                if (i26 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i27 != 0) {
                    str4 = null;
                } else {
                    str4 = str;
                }
                if (i28 != 0) {
                    str3 = null;
                }
                if (i19 == 0) {
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-204319364, i22, i25, "com.paytm.android.chat.ui.components.message.ChatMessageRow (ChatMessage.kt:198)");
                }
                androidx.compose.ui.JQAVH jqavh18 = jqavh3;
                str5 = str4;
                C2.GU39Hcg gU39Hcg17 = gU39Hcg3;
                str6 = str3;
                com.paytm.android.chat.ui.components.common.VX4rr.zDWsfFRp(jqavh18, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(277107058, true, new RFQ3AA8(z14, str5, str6, gU39Hcg17, z11, onReplyMessageClick, z13, text, time, messageState, onTaggedUserClick), sFMiYaMK94T, 54), sFMiYaMK94T, (i22 & 14) | 48, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                gU39Hcg2 = gU39Hcg17;
                jqavh4 = jqavh18;
            } else {
                if (i26 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i27 != 0) {
                    str4 = null;
                } else {
                    str4 = str;
                }
                if (i28 != 0) {
                    str3 = null;
                }
                if (i19 == 0) {
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-204319364, i22, i25, "com.paytm.android.chat.ui.components.message.ChatMessageRow (ChatMessage.kt:198)");
                }
                androidx.compose.ui.JQAVH jqavh19 = jqavh3;
                str5 = str4;
                C2.GU39Hcg gU39Hcg18 = gU39Hcg3;
                str6 = str3;
                com.paytm.android.chat.ui.components.common.VX4rr.zDWsfFRp(jqavh19, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(277107058, true, new RFQ3AA8(z14, str5, str6, gU39Hcg18, z11, onReplyMessageClick, z13, text, time, messageState, onTaggedUserClick), sFMiYaMK94T, 54), sFMiYaMK94T, (i22 & 14) | 48, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                gU39Hcg2 = gU39Hcg18;
                jqavh4 = jqavh19;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.SFMiYa
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return JmXmcSi.uTIfLNK0(jqavh4, str5, str6, text, time, messageState, z10, z11, gU39Hcg2, onTaggedUserClick, z12, onReplyMessageClick, i10, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i13 |= 384;
        str3 = str2;
        if ((i12 & 8) != 0) {
            i13 |= 3072;
        } else if ((i10 & 3072) == 0) {
            if (sFMiYaMK94T.mTWLV(text)) {
                i14 = EmiUtil.EMI_PLAN_REQUEST_CODE;
            } else {
                i14 = RedirectTrail.MAX_SERIALIZED_LEN;
            }
            i13 |= i14;
        }
        if ((i12 & 16) != 0) {
            i13 |= 24576;
        } else if ((i10 & 24576) == 0) {
            if (sFMiYaMK94T.mTWLV(time)) {
                i15 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
            } else {
                i15 = 8192;
            }
            i13 |= i15;
        }
        if ((i12 & 32) != 0) {
            i13 |= 196608;
        } else if ((i10 & 196608) == 0) {
            if (sFMiYaMK94T.n84TFkA9(messageState.ordinal())) {
                i16 = 131072;
            } else {
                i16 = 65536;
            }
            i13 |= i16;
        }
        if ((i12 & 64) != 0) {
            if ((i10 & 1572864) == 0) {
                z13 = z10;
                if (sFMiYaMK94T.rtsRj(z13)) {
                    i17 = 1048576;
                } else {
                    i17 = 524288;
                }
                i13 |= i17;
            }
            if ((i12 & 128) != 0) {
                if ((i10 & 12582912) == 0) {
                    if (sFMiYaMK94T.rtsRj(z11)) {
                        i18 = 8388608;
                    } else {
                        i18 = 4194304;
                    }
                    i13 |= i18;
                }
                i19 = i12 & 256;
                if (i19 != 0) {
                    if ((i10 & 100663296) == 0) {
                        if (sFMiYaMK94T.mTWLV(gU39Hcg)) {
                            i20 = 67108864;
                        } else {
                            i20 = 33554432;
                        }
                        i13 |= i20;
                    }
                    if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                        i13 |= 805306368;
                    } else if ((i10 & 805306368) == 0) {
                        if (sFMiYaMK94T.aNB31q(onTaggedUserClick)) {
                            i21 = 536870912;
                        } else {
                            i21 = 268435456;
                        }
                        i13 |= i21;
                    }
                    i22 = i13;
                    if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                        i23 = i11 | 6;
                        z14 = z12;
                    } else if ((i11 & 6) == 0) {
                        z14 = z12;
                        if (sFMiYaMK94T.rtsRj(z14)) {
                            i24 = 4;
                        } else {
                            i24 = 2;
                        }
                        i23 = i11 | i24;
                    } else {
                        z14 = z12;
                        i23 = i11;
                    }
                    if ((i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
                        i23 |= 48;
                    } else if ((i11 & 48) == 0) {
                        i23 |= sFMiYaMK94T.aNB31q(onReplyMessageClick) ? 32 : 16;
                    }
                    i25 = i23;
                    if ((i22 & 306783379) != 306783378) {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i27 != 0) {
                            str4 = null;
                        } else {
                            str4 = str;
                        }
                        if (i28 != 0) {
                            str3 = null;
                        }
                        if (i19 == 0) {
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-204319364, i22, i25, "com.paytm.android.chat.ui.components.message.ChatMessageRow (ChatMessage.kt:198)");
                        }
                        androidx.compose.ui.JQAVH jqavh110 = jqavh3;
                        str5 = str4;
                        C2.GU39Hcg gU39Hcg19 = gU39Hcg3;
                        str6 = str3;
                        com.paytm.android.chat.ui.components.common.VX4rr.zDWsfFRp(jqavh110, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(277107058, true, new RFQ3AA8(z14, str5, str6, gU39Hcg19, z11, onReplyMessageClick, z13, text, time, messageState, onTaggedUserClick), sFMiYaMK94T, 54), sFMiYaMK94T, (i22 & 14) | 48, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        gU39Hcg2 = gU39Hcg19;
                        jqavh4 = jqavh110;
                    } else {
                        if (i26 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i27 != 0) {
                            str4 = null;
                        } else {
                            str4 = str;
                        }
                        if (i28 != 0) {
                            str3 = null;
                        }
                        if (i19 == 0) {
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-204319364, i22, i25, "com.paytm.android.chat.ui.components.message.ChatMessageRow (ChatMessage.kt:198)");
                        }
                        androidx.compose.ui.JQAVH jqavh111 = jqavh3;
                        str5 = str4;
                        C2.GU39Hcg gU39Hcg110 = gU39Hcg3;
                        str6 = str3;
                        com.paytm.android.chat.ui.components.common.VX4rr.zDWsfFRp(jqavh111, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(277107058, true, new RFQ3AA8(z14, str5, str6, gU39Hcg110, z11, onReplyMessageClick, z13, text, time, messageState, onTaggedUserClick), sFMiYaMK94T, 54), sFMiYaMK94T, (i22 & 14) | 48, 0);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        gU39Hcg2 = gU39Hcg110;
                        jqavh4 = jqavh111;
                    }
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.SFMiYa
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return JmXmcSi.uTIfLNK0(jqavh4, str5, str6, text, time, messageState, z10, z11, gU39Hcg2, onTaggedUserClick, z12, onReplyMessageClick, i10, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i13 |= 100663296;
                if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    i13 |= 805306368;
                } else if ((i10 & 805306368) == 0) {
                    if (sFMiYaMK94T.aNB31q(onTaggedUserClick)) {
                        i21 = 536870912;
                    } else {
                        i21 = 268435456;
                    }
                    i13 |= i21;
                }
                i22 = i13;
                if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                    i23 = i11 | 6;
                    z14 = z12;
                } else if ((i11 & 6) == 0) {
                    z14 = z12;
                    if (sFMiYaMK94T.rtsRj(z14)) {
                        i24 = 4;
                    } else {
                        i24 = 2;
                    }
                    i23 = i11 | i24;
                } else {
                    z14 = z12;
                    i23 = i11;
                }
                if ((i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
                    i23 |= 48;
                } else if ((i11 & 48) == 0) {
                    i23 |= sFMiYaMK94T.aNB31q(onReplyMessageClick) ? 32 : 16;
                }
                i25 = i23;
                if ((i22 & 306783379) != 306783378) {
                    if (i26 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i27 != 0) {
                        str4 = null;
                    } else {
                        str4 = str;
                    }
                    if (i28 != 0) {
                        str3 = null;
                    }
                    if (i19 == 0) {
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-204319364, i22, i25, "com.paytm.android.chat.ui.components.message.ChatMessageRow (ChatMessage.kt:198)");
                    }
                    androidx.compose.ui.JQAVH jqavh112 = jqavh3;
                    str5 = str4;
                    C2.GU39Hcg gU39Hcg111 = gU39Hcg3;
                    str6 = str3;
                    com.paytm.android.chat.ui.components.common.VX4rr.zDWsfFRp(jqavh112, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(277107058, true, new RFQ3AA8(z14, str5, str6, gU39Hcg111, z11, onReplyMessageClick, z13, text, time, messageState, onTaggedUserClick), sFMiYaMK94T, 54), sFMiYaMK94T, (i22 & 14) | 48, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    gU39Hcg2 = gU39Hcg111;
                    jqavh4 = jqavh112;
                } else {
                    if (i26 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i27 != 0) {
                        str4 = null;
                    } else {
                        str4 = str;
                    }
                    if (i28 != 0) {
                        str3 = null;
                    }
                    if (i19 == 0) {
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-204319364, i22, i25, "com.paytm.android.chat.ui.components.message.ChatMessageRow (ChatMessage.kt:198)");
                    }
                    androidx.compose.ui.JQAVH jqavh113 = jqavh3;
                    str5 = str4;
                    C2.GU39Hcg gU39Hcg112 = gU39Hcg3;
                    str6 = str3;
                    com.paytm.android.chat.ui.components.common.VX4rr.zDWsfFRp(jqavh113, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(277107058, true, new RFQ3AA8(z14, str5, str6, gU39Hcg112, z11, onReplyMessageClick, z13, text, time, messageState, onTaggedUserClick), sFMiYaMK94T, 54), sFMiYaMK94T, (i22 & 14) | 48, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    gU39Hcg2 = gU39Hcg112;
                    jqavh4 = jqavh113;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.SFMiYa
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return JmXmcSi.uTIfLNK0(jqavh4, str5, str6, text, time, messageState, z10, z11, gU39Hcg2, onTaggedUserClick, z12, onReplyMessageClick, i10, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 12582912;
            i19 = i12 & 256;
            if (i19 != 0) {
                if ((i10 & 100663296) == 0) {
                    if (sFMiYaMK94T.mTWLV(gU39Hcg)) {
                        i20 = 67108864;
                    } else {
                        i20 = 33554432;
                    }
                    i13 |= i20;
                }
                if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    i13 |= 805306368;
                } else if ((i10 & 805306368) == 0) {
                    if (sFMiYaMK94T.aNB31q(onTaggedUserClick)) {
                        i21 = 536870912;
                    } else {
                        i21 = 268435456;
                    }
                    i13 |= i21;
                }
                i22 = i13;
                if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                    i23 = i11 | 6;
                    z14 = z12;
                } else if ((i11 & 6) == 0) {
                    z14 = z12;
                    if (sFMiYaMK94T.rtsRj(z14)) {
                        i24 = 4;
                    } else {
                        i24 = 2;
                    }
                    i23 = i11 | i24;
                } else {
                    z14 = z12;
                    i23 = i11;
                }
                if ((i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
                    i23 |= 48;
                } else if ((i11 & 48) == 0) {
                    i23 |= sFMiYaMK94T.aNB31q(onReplyMessageClick) ? 32 : 16;
                }
                i25 = i23;
                if ((i22 & 306783379) != 306783378) {
                    if (i26 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i27 != 0) {
                        str4 = null;
                    } else {
                        str4 = str;
                    }
                    if (i28 != 0) {
                        str3 = null;
                    }
                    if (i19 == 0) {
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-204319364, i22, i25, "com.paytm.android.chat.ui.components.message.ChatMessageRow (ChatMessage.kt:198)");
                    }
                    androidx.compose.ui.JQAVH jqavh114 = jqavh3;
                    str5 = str4;
                    C2.GU39Hcg gU39Hcg113 = gU39Hcg3;
                    str6 = str3;
                    com.paytm.android.chat.ui.components.common.VX4rr.zDWsfFRp(jqavh114, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(277107058, true, new RFQ3AA8(z14, str5, str6, gU39Hcg113, z11, onReplyMessageClick, z13, text, time, messageState, onTaggedUserClick), sFMiYaMK94T, 54), sFMiYaMK94T, (i22 & 14) | 48, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    gU39Hcg2 = gU39Hcg113;
                    jqavh4 = jqavh114;
                } else {
                    if (i26 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i27 != 0) {
                        str4 = null;
                    } else {
                        str4 = str;
                    }
                    if (i28 != 0) {
                        str3 = null;
                    }
                    if (i19 == 0) {
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-204319364, i22, i25, "com.paytm.android.chat.ui.components.message.ChatMessageRow (ChatMessage.kt:198)");
                    }
                    androidx.compose.ui.JQAVH jqavh115 = jqavh3;
                    str5 = str4;
                    C2.GU39Hcg gU39Hcg114 = gU39Hcg3;
                    str6 = str3;
                    com.paytm.android.chat.ui.components.common.VX4rr.zDWsfFRp(jqavh115, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(277107058, true, new RFQ3AA8(z14, str5, str6, gU39Hcg114, z11, onReplyMessageClick, z13, text, time, messageState, onTaggedUserClick), sFMiYaMK94T, 54), sFMiYaMK94T, (i22 & 14) | 48, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    gU39Hcg2 = gU39Hcg114;
                    jqavh4 = jqavh115;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.SFMiYa
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return JmXmcSi.uTIfLNK0(jqavh4, str5, str6, text, time, messageState, z10, z11, gU39Hcg2, onTaggedUserClick, z12, onReplyMessageClick, i10, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 100663296;
            if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                i13 |= 805306368;
            } else if ((i10 & 805306368) == 0) {
                if (sFMiYaMK94T.aNB31q(onTaggedUserClick)) {
                    i21 = 536870912;
                } else {
                    i21 = 268435456;
                }
                i13 |= i21;
            }
            i22 = i13;
            if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                i23 = i11 | 6;
                z14 = z12;
            } else if ((i11 & 6) == 0) {
                z14 = z12;
                if (sFMiYaMK94T.rtsRj(z14)) {
                    i24 = 4;
                } else {
                    i24 = 2;
                }
                i23 = i11 | i24;
            } else {
                z14 = z12;
                i23 = i11;
            }
            if ((i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
                i23 |= 48;
            } else if ((i11 & 48) == 0) {
                i23 |= sFMiYaMK94T.aNB31q(onReplyMessageClick) ? 32 : 16;
            }
            i25 = i23;
            if ((i22 & 306783379) != 306783378) {
                if (i26 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i27 != 0) {
                    str4 = null;
                } else {
                    str4 = str;
                }
                if (i28 != 0) {
                    str3 = null;
                }
                if (i19 == 0) {
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-204319364, i22, i25, "com.paytm.android.chat.ui.components.message.ChatMessageRow (ChatMessage.kt:198)");
                }
                androidx.compose.ui.JQAVH jqavh116 = jqavh3;
                str5 = str4;
                C2.GU39Hcg gU39Hcg115 = gU39Hcg3;
                str6 = str3;
                com.paytm.android.chat.ui.components.common.VX4rr.zDWsfFRp(jqavh116, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(277107058, true, new RFQ3AA8(z14, str5, str6, gU39Hcg115, z11, onReplyMessageClick, z13, text, time, messageState, onTaggedUserClick), sFMiYaMK94T, 54), sFMiYaMK94T, (i22 & 14) | 48, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                gU39Hcg2 = gU39Hcg115;
                jqavh4 = jqavh116;
            } else {
                if (i26 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i27 != 0) {
                    str4 = null;
                } else {
                    str4 = str;
                }
                if (i28 != 0) {
                    str3 = null;
                }
                if (i19 == 0) {
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-204319364, i22, i25, "com.paytm.android.chat.ui.components.message.ChatMessageRow (ChatMessage.kt:198)");
                }
                androidx.compose.ui.JQAVH jqavh117 = jqavh3;
                str5 = str4;
                C2.GU39Hcg gU39Hcg116 = gU39Hcg3;
                str6 = str3;
                com.paytm.android.chat.ui.components.common.VX4rr.zDWsfFRp(jqavh117, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(277107058, true, new RFQ3AA8(z14, str5, str6, gU39Hcg116, z11, onReplyMessageClick, z13, text, time, messageState, onTaggedUserClick), sFMiYaMK94T, 54), sFMiYaMK94T, (i22 & 14) | 48, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                gU39Hcg2 = gU39Hcg116;
                jqavh4 = jqavh117;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.SFMiYa
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return JmXmcSi.uTIfLNK0(jqavh4, str5, str6, text, time, messageState, z10, z11, gU39Hcg2, onTaggedUserClick, z12, onReplyMessageClick, i10, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i13 |= 1572864;
        z13 = z10;
        if ((i12 & 128) != 0) {
            if ((i10 & 12582912) == 0) {
                if (sFMiYaMK94T.rtsRj(z11)) {
                    i18 = 8388608;
                } else {
                    i18 = 4194304;
                }
                i13 |= i18;
            }
            i19 = i12 & 256;
            if (i19 != 0) {
                if ((i10 & 100663296) == 0) {
                    if (sFMiYaMK94T.mTWLV(gU39Hcg)) {
                        i20 = 67108864;
                    } else {
                        i20 = 33554432;
                    }
                    i13 |= i20;
                }
                if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                    i13 |= 805306368;
                } else if ((i10 & 805306368) == 0) {
                    if (sFMiYaMK94T.aNB31q(onTaggedUserClick)) {
                        i21 = 536870912;
                    } else {
                        i21 = 268435456;
                    }
                    i13 |= i21;
                }
                i22 = i13;
                if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                    i23 = i11 | 6;
                    z14 = z12;
                } else if ((i11 & 6) == 0) {
                    z14 = z12;
                    if (sFMiYaMK94T.rtsRj(z14)) {
                        i24 = 4;
                    } else {
                        i24 = 2;
                    }
                    i23 = i11 | i24;
                } else {
                    z14 = z12;
                    i23 = i11;
                }
                if ((i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
                    i23 |= 48;
                } else if ((i11 & 48) == 0) {
                    i23 |= sFMiYaMK94T.aNB31q(onReplyMessageClick) ? 32 : 16;
                }
                i25 = i23;
                if ((i22 & 306783379) != 306783378) {
                    if (i26 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i27 != 0) {
                        str4 = null;
                    } else {
                        str4 = str;
                    }
                    if (i28 != 0) {
                        str3 = null;
                    }
                    if (i19 == 0) {
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-204319364, i22, i25, "com.paytm.android.chat.ui.components.message.ChatMessageRow (ChatMessage.kt:198)");
                    }
                    androidx.compose.ui.JQAVH jqavh118 = jqavh3;
                    str5 = str4;
                    C2.GU39Hcg gU39Hcg117 = gU39Hcg3;
                    str6 = str3;
                    com.paytm.android.chat.ui.components.common.VX4rr.zDWsfFRp(jqavh118, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(277107058, true, new RFQ3AA8(z14, str5, str6, gU39Hcg117, z11, onReplyMessageClick, z13, text, time, messageState, onTaggedUserClick), sFMiYaMK94T, 54), sFMiYaMK94T, (i22 & 14) | 48, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    gU39Hcg2 = gU39Hcg117;
                    jqavh4 = jqavh118;
                } else {
                    if (i26 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i27 != 0) {
                        str4 = null;
                    } else {
                        str4 = str;
                    }
                    if (i28 != 0) {
                        str3 = null;
                    }
                    if (i19 == 0) {
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-204319364, i22, i25, "com.paytm.android.chat.ui.components.message.ChatMessageRow (ChatMessage.kt:198)");
                    }
                    androidx.compose.ui.JQAVH jqavh119 = jqavh3;
                    str5 = str4;
                    C2.GU39Hcg gU39Hcg118 = gU39Hcg3;
                    str6 = str3;
                    com.paytm.android.chat.ui.components.common.VX4rr.zDWsfFRp(jqavh119, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(277107058, true, new RFQ3AA8(z14, str5, str6, gU39Hcg118, z11, onReplyMessageClick, z13, text, time, messageState, onTaggedUserClick), sFMiYaMK94T, 54), sFMiYaMK94T, (i22 & 14) | 48, 0);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    gU39Hcg2 = gU39Hcg118;
                    jqavh4 = jqavh119;
                }
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.SFMiYa
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return JmXmcSi.uTIfLNK0(jqavh4, str5, str6, text, time, messageState, z10, z11, gU39Hcg2, onTaggedUserClick, z12, onReplyMessageClick, i10, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i13 |= 100663296;
            if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                i13 |= 805306368;
            } else if ((i10 & 805306368) == 0) {
                if (sFMiYaMK94T.aNB31q(onTaggedUserClick)) {
                    i21 = 536870912;
                } else {
                    i21 = 268435456;
                }
                i13 |= i21;
            }
            i22 = i13;
            if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                i23 = i11 | 6;
                z14 = z12;
            } else if ((i11 & 6) == 0) {
                z14 = z12;
                if (sFMiYaMK94T.rtsRj(z14)) {
                    i24 = 4;
                } else {
                    i24 = 2;
                }
                i23 = i11 | i24;
            } else {
                z14 = z12;
                i23 = i11;
            }
            if ((i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
                i23 |= 48;
            } else if ((i11 & 48) == 0) {
                i23 |= sFMiYaMK94T.aNB31q(onReplyMessageClick) ? 32 : 16;
            }
            i25 = i23;
            if ((i22 & 306783379) != 306783378) {
                if (i26 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i27 != 0) {
                    str4 = null;
                } else {
                    str4 = str;
                }
                if (i28 != 0) {
                    str3 = null;
                }
                if (i19 == 0) {
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-204319364, i22, i25, "com.paytm.android.chat.ui.components.message.ChatMessageRow (ChatMessage.kt:198)");
                }
                androidx.compose.ui.JQAVH jqavh1110 = jqavh3;
                str5 = str4;
                C2.GU39Hcg gU39Hcg119 = gU39Hcg3;
                str6 = str3;
                com.paytm.android.chat.ui.components.common.VX4rr.zDWsfFRp(jqavh1110, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(277107058, true, new RFQ3AA8(z14, str5, str6, gU39Hcg119, z11, onReplyMessageClick, z13, text, time, messageState, onTaggedUserClick), sFMiYaMK94T, 54), sFMiYaMK94T, (i22 & 14) | 48, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                gU39Hcg2 = gU39Hcg119;
                jqavh4 = jqavh1110;
            } else {
                if (i26 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i27 != 0) {
                    str4 = null;
                } else {
                    str4 = str;
                }
                if (i28 != 0) {
                    str3 = null;
                }
                if (i19 == 0) {
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-204319364, i22, i25, "com.paytm.android.chat.ui.components.message.ChatMessageRow (ChatMessage.kt:198)");
                }
                androidx.compose.ui.JQAVH jqavh1111 = jqavh3;
                str5 = str4;
                C2.GU39Hcg gU39Hcg1110 = gU39Hcg3;
                str6 = str3;
                com.paytm.android.chat.ui.components.common.VX4rr.zDWsfFRp(jqavh1111, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(277107058, true, new RFQ3AA8(z14, str5, str6, gU39Hcg1110, z11, onReplyMessageClick, z13, text, time, messageState, onTaggedUserClick), sFMiYaMK94T, 54), sFMiYaMK94T, (i22 & 14) | 48, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                gU39Hcg2 = gU39Hcg1110;
                jqavh4 = jqavh1111;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.SFMiYa
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return JmXmcSi.uTIfLNK0(jqavh4, str5, str6, text, time, messageState, z10, z11, gU39Hcg2, onTaggedUserClick, z12, onReplyMessageClick, i10, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i13 |= 12582912;
        i19 = i12 & 256;
        if (i19 != 0) {
            if ((i10 & 100663296) == 0) {
                if (sFMiYaMK94T.mTWLV(gU39Hcg)) {
                    i20 = 67108864;
                } else {
                    i20 = 33554432;
                }
                i13 |= i20;
            }
            if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                i13 |= 805306368;
            } else if ((i10 & 805306368) == 0) {
                if (sFMiYaMK94T.aNB31q(onTaggedUserClick)) {
                    i21 = 536870912;
                } else {
                    i21 = 268435456;
                }
                i13 |= i21;
            }
            i22 = i13;
            if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
                i23 = i11 | 6;
                z14 = z12;
            } else if ((i11 & 6) == 0) {
                z14 = z12;
                if (sFMiYaMK94T.rtsRj(z14)) {
                    i24 = 4;
                } else {
                    i24 = 2;
                }
                i23 = i11 | i24;
            } else {
                z14 = z12;
                i23 = i11;
            }
            if ((i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
                i23 |= 48;
            } else if ((i11 & 48) == 0) {
                i23 |= sFMiYaMK94T.aNB31q(onReplyMessageClick) ? 32 : 16;
            }
            i25 = i23;
            if ((i22 & 306783379) != 306783378) {
                if (i26 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i27 != 0) {
                    str4 = null;
                } else {
                    str4 = str;
                }
                if (i28 != 0) {
                    str3 = null;
                }
                if (i19 == 0) {
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-204319364, i22, i25, "com.paytm.android.chat.ui.components.message.ChatMessageRow (ChatMessage.kt:198)");
                }
                androidx.compose.ui.JQAVH jqavh1112 = jqavh3;
                str5 = str4;
                C2.GU39Hcg gU39Hcg1111 = gU39Hcg3;
                str6 = str3;
                com.paytm.android.chat.ui.components.common.VX4rr.zDWsfFRp(jqavh1112, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(277107058, true, new RFQ3AA8(z14, str5, str6, gU39Hcg1111, z11, onReplyMessageClick, z13, text, time, messageState, onTaggedUserClick), sFMiYaMK94T, 54), sFMiYaMK94T, (i22 & 14) | 48, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                gU39Hcg2 = gU39Hcg1111;
                jqavh4 = jqavh1112;
            } else {
                if (i26 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i27 != 0) {
                    str4 = null;
                } else {
                    str4 = str;
                }
                if (i28 != 0) {
                    str3 = null;
                }
                if (i19 == 0) {
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-204319364, i22, i25, "com.paytm.android.chat.ui.components.message.ChatMessageRow (ChatMessage.kt:198)");
                }
                androidx.compose.ui.JQAVH jqavh1113 = jqavh3;
                str5 = str4;
                C2.GU39Hcg gU39Hcg1112 = gU39Hcg3;
                str6 = str3;
                com.paytm.android.chat.ui.components.common.VX4rr.zDWsfFRp(jqavh1113, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(277107058, true, new RFQ3AA8(z14, str5, str6, gU39Hcg1112, z11, onReplyMessageClick, z13, text, time, messageState, onTaggedUserClick), sFMiYaMK94T, 54), sFMiYaMK94T, (i22 & 14) | 48, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                gU39Hcg2 = gU39Hcg1112;
                jqavh4 = jqavh1113;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.SFMiYa
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return JmXmcSi.uTIfLNK0(jqavh4, str5, str6, text, time, messageState, z10, z11, gU39Hcg2, onTaggedUserClick, z12, onReplyMessageClick, i10, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i13 |= 100663296;
        if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
            i13 |= 805306368;
        } else if ((i10 & 805306368) == 0) {
            if (sFMiYaMK94T.aNB31q(onTaggedUserClick)) {
                i21 = 536870912;
            } else {
                i21 = 268435456;
            }
            i13 |= i21;
        }
        i22 = i13;
        if ((i12 & RedirectTrail.MAX_SERIALIZED_LEN) != 0) {
            i23 = i11 | 6;
            z14 = z12;
        } else if ((i11 & 6) == 0) {
            z14 = z12;
            if (sFMiYaMK94T.rtsRj(z14)) {
                i24 = 4;
            } else {
                i24 = 2;
            }
            i23 = i11 | i24;
        } else {
            z14 = z12;
            i23 = i11;
        }
        if ((i12 & EmiUtil.EMI_PLAN_REQUEST_CODE) != 0) {
            i23 |= 48;
        } else if ((i11 & 48) == 0) {
            i23 |= sFMiYaMK94T.aNB31q(onReplyMessageClick) ? 32 : 16;
        }
        i25 = i23;
        if ((i22 & 306783379) != 306783378) {
            if (i26 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i27 != 0) {
                str4 = null;
            } else {
                str4 = str;
            }
            if (i28 != 0) {
                str3 = null;
            }
            if (i19 == 0) {
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-204319364, i22, i25, "com.paytm.android.chat.ui.components.message.ChatMessageRow (ChatMessage.kt:198)");
            }
            androidx.compose.ui.JQAVH jqavh1114 = jqavh3;
            str5 = str4;
            C2.GU39Hcg gU39Hcg1113 = gU39Hcg3;
            str6 = str3;
            com.paytm.android.chat.ui.components.common.VX4rr.zDWsfFRp(jqavh1114, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(277107058, true, new RFQ3AA8(z14, str5, str6, gU39Hcg1113, z11, onReplyMessageClick, z13, text, time, messageState, onTaggedUserClick), sFMiYaMK94T, 54), sFMiYaMK94T, (i22 & 14) | 48, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            gU39Hcg2 = gU39Hcg1113;
            jqavh4 = jqavh1114;
        } else {
            if (i26 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i27 != 0) {
                str4 = null;
            } else {
                str4 = str;
            }
            if (i28 != 0) {
                str3 = null;
            }
            if (i19 == 0) {
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-204319364, i22, i25, "com.paytm.android.chat.ui.components.message.ChatMessageRow (ChatMessage.kt:198)");
            }
            androidx.compose.ui.JQAVH jqavh1115 = jqavh3;
            str5 = str4;
            C2.GU39Hcg gU39Hcg1114 = gU39Hcg3;
            str6 = str3;
            com.paytm.android.chat.ui.components.common.VX4rr.zDWsfFRp(jqavh1115, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(277107058, true, new RFQ3AA8(z14, str5, str6, gU39Hcg1114, z11, onReplyMessageClick, z13, text, time, messageState, onTaggedUserClick), sFMiYaMK94T, 54), sFMiYaMK94T, (i22 & 14) | 48, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            gU39Hcg2 = gU39Hcg1114;
            jqavh4 = jqavh1115;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.SFMiYa
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return JmXmcSi.uTIfLNK0(jqavh4, str5, str6, text, time, messageState, z10, z11, gU39Hcg2, onTaggedUserClick, z12, onReplyMessageClick, i10, i11, i12, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit qLLw0g(androidx.compose.ui.JQAVH jqavh, C2.RFQ3AA8 rfq3aa8, String str, ChatMessageState chatMessageState, boolean z10, int i10, boolean z11, int i11, Function1 function1, int i12, int i13, androidx.compose.runtime.SFMiYa sFMiYa, int i14) {
        oZ7qYn(jqavh, rfq3aa8, str, chatMessageState, z10, i10, z11, i11, function1, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i12 | 1), i13);
        return Unit.INSTANCE;
    }

    public static final androidx.compose.ui.JQAVH rJCQt16(final fxz8mb.LNd998w lNd998w, final androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.ui.JQAVH conditional) {
        Intrinsics.checkNotNullParameter(conditional, "$this$conditional");
        return androidx.compose.ui.layout.AL02fFI.eszJ2B0a(conditional, new Function1() { // from class: com.paytm.android.chat.ui.components.message.VVpVRy
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return JmXmcSi.jAM6dcNA(lNd998w, fjjWA4N, (androidx.compose.ui.layout.Jg4Z0Io9) obj);
            }
        });
    }

    public static final long rjljd6i(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((fxz8mb.Jg4Z0Io9) fjjWA4N.getValue()).qLLw0g();
    }

    public static final Unit rtsRj(androidx.compose.ui.JQAVH jqavh, com.paytm.android.chat.data.models.messages.W7Cnq5.NUIvmoc nUIvmoc, boolean z10, String str, Function1 function1, Function0 function0, Function1 function2, Function0 function3, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        mTWLV(jqavh, nUIvmoc, z10, str, function1, function0, function2, function3, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit uTIfLNK0(androidx.compose.ui.JQAVH jqavh, String str, String str2, C2.RFQ3AA8 rfq3aa8, String str3, ChatMessageState chatMessageState, boolean z10, boolean z11, C2.GU39Hcg gU39Hcg, Function1 function1, boolean z12, Function1 function2, int i10, int i11, int i12, androidx.compose.runtime.SFMiYa sFMiYa, int i13) {
        q1ORKN(jqavh, str, str2, rfq3aa8, str3, chatMessageState, z10, z11, gU39Hcg, function1, z12, function2, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), androidx.compose.runtime.FOuNY.eszJ2B0a(i11), i12);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x025c  */
    /* JADX WARN: Code duplicated, block: B:105:0x025f  */
    /* JADX WARN: Code duplicated, block: B:107:0x0262  */
    /* JADX WARN: Code duplicated, block: B:109:0x0265  */
    /* JADX WARN: Code duplicated, block: B:111:0x0277  */
    /* JADX WARN: Code duplicated, block: B:112:0x0288  */
    /* JADX WARN: Code duplicated, block: B:113:0x029a  */
    /* JADX WARN: Code duplicated, block: B:114:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:117:0x02c9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x02cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x02cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:120:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:121:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:122:0x02d5  */
    /* JADX WARN: Code duplicated, block: B:123:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:124:0x02db  */
    /* JADX WARN: Code duplicated, block: B:127:0x02e9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:128:0x02eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:129:0x02ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:130:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:132:0x0304  */
    /* JADX WARN: Code duplicated, block: B:133:0x0318  */
    /* JADX WARN: Code duplicated, block: B:134:0x032c  */
    /* JADX WARN: Code duplicated, block: B:135:0x0340  */
    /* JADX WARN: Code duplicated, block: B:139:0x0365  */
    /* JADX WARN: Code duplicated, block: B:143:0x0374  */
    /* JADX WARN: Code duplicated, block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:73:0x00db A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:84:0x0106  */
    /* JADX WARN: Code duplicated, block: B:87:0x0133  */
    /* JADX WARN: Code duplicated, block: B:90:0x013f  */
    /* JADX WARN: Code duplicated, block: B:91:0x0143  */
    /* JADX WARN: Code duplicated, block: B:94:0x0164  */
    /* JADX WARN: Code duplicated, block: B:96:0x0172  */
    /* JADX WARN: Code duplicated, block: B:99:0x0212 A[ADDED_TO_REGION] */
    public static final void uYRSwDm(androidx.compose.ui.JQAVH jqavh, final String messageTime, final ChatMessageState chatMessageState, final boolean z10, boolean z11, long j10, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        boolean z12;
        androidx.compose.ui.JQAVH jqavh3;
        androidx.compose.ui.JQAVH jqavh4;
        boolean z13;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        androidx.compose.ui.JQAVH.MY3jR mY3jR;
        float f10;
        final boolean z14;
        final long j11;
        final androidx.compose.ui.JQAVH jqavh5;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        androidx.compose.ui.graphics.painter.LNd998w lNd998wELbhX59K;
        int i18;
        int i19;
        int i20;
        long jEszJ2B0a;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(messageTime, "messageTime");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-2042606899);
        int i21 = i11 & 1;
        if (i21 != 0) {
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
            i12 |= sFMiYaMK94T.mTWLV(messageTime) ? 32 : 16;
        }
        if ((i11 & 4) != 0) {
            i12 |= 384;
        } else if ((i10 & 384) == 0) {
            i12 |= sFMiYaMK94T.n84TFkA9(chatMessageState == null ? -1 : chatMessageState.ordinal()) ? 256 : 128;
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= sFMiYaMK94T.rtsRj(z10) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        int i22 = i11 & 16;
        if (i22 == 0) {
            if ((i10 & 24576) == 0) {
                z12 = z11;
                i12 |= sFMiYaMK94T.rtsRj(z12) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
            }
            if ((i12 & 9363) == 9362 || !sFMiYaMK94T.aXYSYCVY()) {
                sFMiYaMK94T.fIz14cTt();
                if ((i10 & 1) != 0 || sFMiYaMK94T.q1ORKN()) {
                    if (i21 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i22 != 0) {
                        z12 = true;
                    }
                    if ((i11 & 32) != 0) {
                        i12 &= -458753;
                        jqavh4 = jqavh3;
                        z13 = z12;
                        j10 = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textNeutralMedium, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
                    } else {
                        jqavh4 = jqavh3;
                    }
                    sFMiYaMK94T.egsKh();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-2042606899, i12, -1, "com.paytm.android.chat.ui.components.message.MessageStatus (ChatMessage.kt:349)");
                    }
                    androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 48);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh4);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR2 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR2.eszJ2B0a();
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
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY, mY3jR2.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR2.dUI84());
                    function2AXYSYCVY = mY3jR2.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR2.osx7Pl0E());
                    androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                    mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                    f10 = 4;
                    float f11 = 1;
                    androidx.compose.ui.JQAVH jqavh6 = jqavh4;
                    androidx.compose.material.HTDmd.aXYSYCVY(messageTime, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f11), 4, null), "mlp-chat-message_time"), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textNeutralMedium, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).osx7Pl0E(), sFMiYaMK94T, ((i12 >> 3) & 14) | 48, 0, 65528);
                    sFMiYaMK94T = sFMiYaMK94T;
                    sFMiYaMK94T.rJCQt16(261452940);
                    if (z13 && chatMessageState != null && z10) {
                        androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(mY3jR, fxz8mb.GU39Hcg.qLLw0g(18), fxz8mb.GU39Hcg.qLLw0g(14)), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 0.0f, 14, null), "mlp-chat-delivery-status-" + chatMessageState.name());
                        int[] iArr = N1vNRFSd.eszJ2B0a;
                        i13 = iArr[chatMessageState.ordinal()];
                        if (i13 != 1) {
                            i14 = 2;
                            if (i13 != 2) {
                                i15 = 3;
                                if (i13 != 3) {
                                    i16 = 4;
                                    if (i13 != 4) {
                                        sFMiYaMK94T.rJCQt16(-483972409);
                                        i17 = 0;
                                        lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.processing, sFMiYaMK94T, 0);
                                        sFMiYaMK94T.uYRSwDm();
                                    } else {
                                        i17 = 0;
                                        sFMiYaMK94T.rJCQt16(-484115226);
                                        lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.double_tick, sFMiYaMK94T, 0);
                                        sFMiYaMK94T.uYRSwDm();
                                    }
                                } else {
                                    i16 = 4;
                                    i17 = 0;
                                    sFMiYaMK94T.rJCQt16(-484274938);
                                    lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.double_tick, sFMiYaMK94T, 0);
                                    sFMiYaMK94T.uYRSwDm();
                                }
                            } else {
                                i15 = 3;
                                i16 = 4;
                                i17 = 0;
                                sFMiYaMK94T.rJCQt16(-484437688);
                                lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.tick_blue, sFMiYaMK94T, 0);
                                sFMiYaMK94T.uYRSwDm();
                            }
                        } else {
                            i14 = 2;
                            i15 = 3;
                            i16 = 4;
                            i17 = 0;
                            sFMiYaMK94T.rJCQt16(-484601182);
                            lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.failed_tintable, sFMiYaMK94T, 0);
                            sFMiYaMK94T.uYRSwDm();
                        }
                        androidx.compose.ui.graphics.painter.LNd998w lNd998w = lNd998wELbhX59K;
                        i18 = iArr[chatMessageState.ordinal()];
                        if (i18 != 1) {
                            i19 = com.paytm.android.chat.LksRT6.chat_a11y_msg_status_failed;
                        } else if (i18 != i14) {
                            i19 = com.paytm.android.chat.LksRT6.chat_a11y_msg_status_sent;
                        } else if (i18 != i15) {
                            i19 = com.paytm.android.chat.LksRT6.chat_a11y_msg_status_delivered;
                        } else if (i18 != i16) {
                            i19 = com.paytm.android.chat.LksRT6.chat_a11y_msg_status_sending;
                        } else {
                            i19 = com.paytm.android.chat.LksRT6.chat_a11y_msg_status_read;
                        }
                        String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(i19, sFMiYaMK94T, i17);
                        i20 = iArr[chatMessageState.ordinal()];
                        if (i20 != 1) {
                            sFMiYaMK94T.rJCQt16(-483195735);
                            jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.iconNegativeStrong, sFMiYaMK94T, i17), sFMiYaMK94T, i17);
                            sFMiYaMK94T.uYRSwDm();
                        } else if (i20 != i14) {
                            sFMiYaMK94T.rJCQt16(-483007286);
                            jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.iconNeutralMedium, sFMiYaMK94T, i17), sFMiYaMK94T, i17);
                            sFMiYaMK94T.uYRSwDm();
                        } else if (i20 != i15) {
                            sFMiYaMK94T.rJCQt16(-482814838);
                            jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.iconNeutralMedium, sFMiYaMK94T, i17), sFMiYaMK94T, i17);
                            sFMiYaMK94T.uYRSwDm();
                        } else if (i20 != i16) {
                            sFMiYaMK94T.rJCQt16(-482455734);
                            jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.iconNeutralMedium, sFMiYaMK94T, i17), sFMiYaMK94T, i17);
                            sFMiYaMK94T.uYRSwDm();
                        } else {
                            sFMiYaMK94T.rJCQt16(-482627319);
                            jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.brandPrimaryStrong, sFMiYaMK94T, i17), sFMiYaMK94T, i17);
                            sFMiYaMK94T.uYRSwDm();
                        }
                        androidx.compose.material.FsJiNjAN.eszJ2B0a(lNd998w, strAXYSYCVY, jqavhEszJ2B0a, jEszJ2B0a, sFMiYaMK94T, 0, 0);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    z14 = z13;
                    j11 = j10;
                    jqavh5 = jqavh6;
                } else {
                    sFMiYaMK94T.qLLw0g();
                    if ((i11 & 32) != 0) {
                        i12 &= -458753;
                    }
                    jqavh4 = jqavh2;
                }
                z13 = z12;
                sFMiYaMK94T.egsKh();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-2042606899, i12, -1, "com.paytm.android.chat.ui.components.message.MessageStatus (ChatMessage.kt:349)");
                }
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 48);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh4);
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
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY2, mY3jR3.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
                function2AXYSYCVY = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU2 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
                f10 = 4;
                float f12 = 1;
                androidx.compose.ui.JQAVH jqavh7 = jqavh4;
                androidx.compose.material.HTDmd.aXYSYCVY(messageTime, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f12), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f12), 4, null), "mlp-chat-message_time"), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textNeutralMedium, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).osx7Pl0E(), sFMiYaMK94T, ((i12 >> 3) & 14) | 48, 0, 65528);
                sFMiYaMK94T = sFMiYaMK94T;
                sFMiYaMK94T.rJCQt16(261452940);
                if (z13) {
                    androidx.compose.ui.JQAVH jqavhEszJ2B0a2 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(mY3jR, fxz8mb.GU39Hcg.qLLw0g(18), fxz8mb.GU39Hcg.qLLw0g(14)), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 0.0f, 14, null), "mlp-chat-delivery-status-" + chatMessageState.name());
                    int[] iArr2 = N1vNRFSd.eszJ2B0a;
                    i13 = iArr2[chatMessageState.ordinal()];
                    if (i13 != 1) {
                        i14 = 2;
                        if (i13 != 2) {
                            i15 = 3;
                            if (i13 != 3) {
                                i16 = 4;
                                if (i13 != 4) {
                                    sFMiYaMK94T.rJCQt16(-483972409);
                                    i17 = 0;
                                    lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.processing, sFMiYaMK94T, 0);
                                    sFMiYaMK94T.uYRSwDm();
                                } else {
                                    i17 = 0;
                                    sFMiYaMK94T.rJCQt16(-484115226);
                                    lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.double_tick, sFMiYaMK94T, 0);
                                    sFMiYaMK94T.uYRSwDm();
                                }
                            } else {
                                i16 = 4;
                                i17 = 0;
                                sFMiYaMK94T.rJCQt16(-484274938);
                                lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.double_tick, sFMiYaMK94T, 0);
                                sFMiYaMK94T.uYRSwDm();
                            }
                        } else {
                            i15 = 3;
                            i16 = 4;
                            i17 = 0;
                            sFMiYaMK94T.rJCQt16(-484437688);
                            lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.tick_blue, sFMiYaMK94T, 0);
                            sFMiYaMK94T.uYRSwDm();
                        }
                    } else {
                        i14 = 2;
                        i15 = 3;
                        i16 = 4;
                        i17 = 0;
                        sFMiYaMK94T.rJCQt16(-484601182);
                        lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.failed_tintable, sFMiYaMK94T, 0);
                        sFMiYaMK94T.uYRSwDm();
                    }
                    androidx.compose.ui.graphics.painter.LNd998w lNd998w2 = lNd998wELbhX59K;
                    i18 = iArr2[chatMessageState.ordinal()];
                    if (i18 != 1) {
                        i19 = com.paytm.android.chat.LksRT6.chat_a11y_msg_status_failed;
                    } else if (i18 != i14) {
                        i19 = com.paytm.android.chat.LksRT6.chat_a11y_msg_status_sent;
                    } else if (i18 != i15) {
                        i19 = com.paytm.android.chat.LksRT6.chat_a11y_msg_status_delivered;
                    } else if (i18 != i16) {
                        i19 = com.paytm.android.chat.LksRT6.chat_a11y_msg_status_sending;
                    } else {
                        i19 = com.paytm.android.chat.LksRT6.chat_a11y_msg_status_read;
                    }
                    String strAXYSYCVY2 = yse280u.JQAVH.aXYSYCVY(i19, sFMiYaMK94T, i17);
                    i20 = iArr2[chatMessageState.ordinal()];
                    if (i20 != 1) {
                        sFMiYaMK94T.rJCQt16(-483195735);
                        jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.iconNegativeStrong, sFMiYaMK94T, i17), sFMiYaMK94T, i17);
                        sFMiYaMK94T.uYRSwDm();
                    } else if (i20 != i14) {
                        sFMiYaMK94T.rJCQt16(-483007286);
                        jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.iconNeutralMedium, sFMiYaMK94T, i17), sFMiYaMK94T, i17);
                        sFMiYaMK94T.uYRSwDm();
                    } else if (i20 != i15) {
                        sFMiYaMK94T.rJCQt16(-482814838);
                        jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.iconNeutralMedium, sFMiYaMK94T, i17), sFMiYaMK94T, i17);
                        sFMiYaMK94T.uYRSwDm();
                    } else if (i20 != i16) {
                        sFMiYaMK94T.rJCQt16(-482455734);
                        jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.iconNeutralMedium, sFMiYaMK94T, i17), sFMiYaMK94T, i17);
                        sFMiYaMK94T.uYRSwDm();
                    } else {
                        sFMiYaMK94T.rJCQt16(-482627319);
                        jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.brandPrimaryStrong, sFMiYaMK94T, i17), sFMiYaMK94T, i17);
                        sFMiYaMK94T.uYRSwDm();
                    }
                    androidx.compose.material.FsJiNjAN.eszJ2B0a(lNd998w2, strAXYSYCVY2, jqavhEszJ2B0a2, jEszJ2B0a, sFMiYaMK94T, 0, 0);
                }
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                z14 = z13;
                j11 = j10;
                jqavh5 = jqavh7;
            } else {
                sFMiYaMK94T.qLLw0g();
                j11 = j10;
                jqavh5 = jqavh2;
                z14 = z12;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.O5Z56VT6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return JmXmcSi.yxejkub(jqavh5, messageTime, chatMessageState, z10, z14, j11, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 24576;
        z12 = z11;
        if ((i12 & 9363) == 9362) {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if (i21 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i22 != 0) {
                    z12 = true;
                }
                if ((i11 & 32) != 0) {
                    i12 &= -458753;
                    jqavh4 = jqavh3;
                    z13 = z12;
                    j10 = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textNeutralMedium, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
                } else {
                    jqavh4 = jqavh3;
                    z13 = z12;
                }
            } else {
                if (i21 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i22 != 0) {
                    z12 = true;
                }
                if ((i11 & 32) != 0) {
                    i12 &= -458753;
                    jqavh4 = jqavh3;
                    z13 = z12;
                    j10 = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textNeutralMedium, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
                } else {
                    jqavh4 = jqavh3;
                    z13 = z12;
                }
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-2042606899, i12, -1, "com.paytm.android.chat.ui.components.message.MessageStatus (ChatMessage.kt:349)");
            }
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY3 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 48);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh4);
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY3, mY3jR4.ivfTYNl());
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
            androidx.compose.foundation.layout.BcXKTU bcXKTU3 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            f10 = 4;
            float f13 = 1;
            androidx.compose.ui.JQAVH jqavh8 = jqavh4;
            androidx.compose.material.HTDmd.aXYSYCVY(messageTime, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f13), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f13), 4, null), "mlp-chat-message_time"), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textNeutralMedium, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).osx7Pl0E(), sFMiYaMK94T, ((i12 >> 3) & 14) | 48, 0, 65528);
            sFMiYaMK94T = sFMiYaMK94T;
            sFMiYaMK94T.rJCQt16(261452940);
            if (z13) {
                androidx.compose.ui.JQAVH jqavhEszJ2B0a3 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(mY3jR, fxz8mb.GU39Hcg.qLLw0g(18), fxz8mb.GU39Hcg.qLLw0g(14)), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 0.0f, 14, null), "mlp-chat-delivery-status-" + chatMessageState.name());
                int[] iArr3 = N1vNRFSd.eszJ2B0a;
                i13 = iArr3[chatMessageState.ordinal()];
                if (i13 != 1) {
                    i14 = 2;
                    if (i13 != 2) {
                        i15 = 3;
                        if (i13 != 3) {
                            i16 = 4;
                            if (i13 != 4) {
                                sFMiYaMK94T.rJCQt16(-483972409);
                                i17 = 0;
                                lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.processing, sFMiYaMK94T, 0);
                                sFMiYaMK94T.uYRSwDm();
                            } else {
                                i17 = 0;
                                sFMiYaMK94T.rJCQt16(-484115226);
                                lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.double_tick, sFMiYaMK94T, 0);
                                sFMiYaMK94T.uYRSwDm();
                            }
                        } else {
                            i16 = 4;
                            i17 = 0;
                            sFMiYaMK94T.rJCQt16(-484274938);
                            lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.double_tick, sFMiYaMK94T, 0);
                            sFMiYaMK94T.uYRSwDm();
                        }
                    } else {
                        i15 = 3;
                        i16 = 4;
                        i17 = 0;
                        sFMiYaMK94T.rJCQt16(-484437688);
                        lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.tick_blue, sFMiYaMK94T, 0);
                        sFMiYaMK94T.uYRSwDm();
                    }
                } else {
                    i14 = 2;
                    i15 = 3;
                    i16 = 4;
                    i17 = 0;
                    sFMiYaMK94T.rJCQt16(-484601182);
                    lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.failed_tintable, sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                }
                androidx.compose.ui.graphics.painter.LNd998w lNd998w3 = lNd998wELbhX59K;
                i18 = iArr3[chatMessageState.ordinal()];
                if (i18 != 1) {
                    i19 = com.paytm.android.chat.LksRT6.chat_a11y_msg_status_failed;
                } else if (i18 != i14) {
                    i19 = com.paytm.android.chat.LksRT6.chat_a11y_msg_status_sent;
                } else if (i18 != i15) {
                    i19 = com.paytm.android.chat.LksRT6.chat_a11y_msg_status_delivered;
                } else if (i18 != i16) {
                    i19 = com.paytm.android.chat.LksRT6.chat_a11y_msg_status_sending;
                } else {
                    i19 = com.paytm.android.chat.LksRT6.chat_a11y_msg_status_read;
                }
                String strAXYSYCVY3 = yse280u.JQAVH.aXYSYCVY(i19, sFMiYaMK94T, i17);
                i20 = iArr3[chatMessageState.ordinal()];
                if (i20 != 1) {
                    sFMiYaMK94T.rJCQt16(-483195735);
                    jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.iconNegativeStrong, sFMiYaMK94T, i17), sFMiYaMK94T, i17);
                    sFMiYaMK94T.uYRSwDm();
                } else if (i20 != i14) {
                    sFMiYaMK94T.rJCQt16(-483007286);
                    jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.iconNeutralMedium, sFMiYaMK94T, i17), sFMiYaMK94T, i17);
                    sFMiYaMK94T.uYRSwDm();
                } else if (i20 != i15) {
                    sFMiYaMK94T.rJCQt16(-482814838);
                    jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.iconNeutralMedium, sFMiYaMK94T, i17), sFMiYaMK94T, i17);
                    sFMiYaMK94T.uYRSwDm();
                } else if (i20 != i16) {
                    sFMiYaMK94T.rJCQt16(-482455734);
                    jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.iconNeutralMedium, sFMiYaMK94T, i17), sFMiYaMK94T, i17);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(-482627319);
                    jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.brandPrimaryStrong, sFMiYaMK94T, i17), sFMiYaMK94T, i17);
                    sFMiYaMK94T.uYRSwDm();
                }
                androidx.compose.material.FsJiNjAN.eszJ2B0a(lNd998w3, strAXYSYCVY3, jqavhEszJ2B0a3, jEszJ2B0a, sFMiYaMK94T, 0, 0);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            z14 = z13;
            j11 = j10;
            jqavh5 = jqavh8;
        } else {
            sFMiYaMK94T.fIz14cTt();
            if ((i10 & 1) != 0) {
                if (i21 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i22 != 0) {
                    z12 = true;
                }
                if ((i11 & 32) != 0) {
                    i12 &= -458753;
                    jqavh4 = jqavh3;
                    z13 = z12;
                    j10 = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textNeutralMedium, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
                } else {
                    jqavh4 = jqavh3;
                    z13 = z12;
                }
            } else {
                if (i21 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i22 != 0) {
                    z12 = true;
                }
                if ((i11 & 32) != 0) {
                    i12 &= -458753;
                    jqavh4 = jqavh3;
                    z13 = z12;
                    j10 = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textNeutralMedium, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
                } else {
                    jqavh4 = jqavh3;
                    z13 = z12;
                }
            }
            sFMiYaMK94T.egsKh();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-2042606899, i12, -1, "com.paytm.android.chat.ui.components.message.MessageStatus (ChatMessage.kt:349)");
            }
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY4 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), androidx.compose.ui.RFQ3AA8.eszJ2B0a.rjljd6i(), sFMiYaMK94T, 48);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavh4);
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdAXYSYCVY4, mY3jR5.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp4, mY3jR5.dUI84());
            function2AXYSYCVY = mY3jR5.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E4, mY3jR5.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU4 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            f10 = 4;
            float f14 = 1;
            androidx.compose.ui.JQAVH jqavh9 = jqavh4;
            androidx.compose.material.HTDmd.aXYSYCVY(messageTime, androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR, fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f14), 0.0f, fxz8mb.GU39Hcg.qLLw0g(f14), 4, null), "mlp-chat-message_time"), yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.textNeutralMedium, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).osx7Pl0E(), sFMiYaMK94T, ((i12 >> 3) & 14) | 48, 0, 65528);
            sFMiYaMK94T = sFMiYaMK94T;
            sFMiYaMK94T.rJCQt16(261452940);
            if (z13) {
                androidx.compose.ui.JQAVH jqavhEszJ2B0a4 = androidx.compose.ui.platform.S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Wg91SLQ.oyaOvpOs(mY3jR, fxz8mb.GU39Hcg.qLLw0g(18), fxz8mb.GU39Hcg.qLLw0g(14)), fxz8mb.GU39Hcg.qLLw0g(f10), 0.0f, 0.0f, 0.0f, 14, null), "mlp-chat-delivery-status-" + chatMessageState.name());
                int[] iArr4 = N1vNRFSd.eszJ2B0a;
                i13 = iArr4[chatMessageState.ordinal()];
                if (i13 != 1) {
                    i14 = 2;
                    if (i13 != 2) {
                        i15 = 3;
                        if (i13 != 3) {
                            i16 = 4;
                            if (i13 != 4) {
                                sFMiYaMK94T.rJCQt16(-483972409);
                                i17 = 0;
                                lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.processing, sFMiYaMK94T, 0);
                                sFMiYaMK94T.uYRSwDm();
                            } else {
                                i17 = 0;
                                sFMiYaMK94T.rJCQt16(-484115226);
                                lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.double_tick, sFMiYaMK94T, 0);
                                sFMiYaMK94T.uYRSwDm();
                            }
                        } else {
                            i16 = 4;
                            i17 = 0;
                            sFMiYaMK94T.rJCQt16(-484274938);
                            lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.double_tick, sFMiYaMK94T, 0);
                            sFMiYaMK94T.uYRSwDm();
                        }
                    } else {
                        i15 = 3;
                        i16 = 4;
                        i17 = 0;
                        sFMiYaMK94T.rJCQt16(-484437688);
                        lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.tick_blue, sFMiYaMK94T, 0);
                        sFMiYaMK94T.uYRSwDm();
                    }
                } else {
                    i14 = 2;
                    i15 = 3;
                    i16 = 4;
                    i17 = 0;
                    sFMiYaMK94T.rJCQt16(-484601182);
                    lNd998wELbhX59K = yse280u.N1vNRFSd.eLbhX59K(Kc.N1vNRFSd.failed_tintable, sFMiYaMK94T, 0);
                    sFMiYaMK94T.uYRSwDm();
                }
                androidx.compose.ui.graphics.painter.LNd998w lNd998w4 = lNd998wELbhX59K;
                i18 = iArr4[chatMessageState.ordinal()];
                if (i18 != 1) {
                    i19 = com.paytm.android.chat.LksRT6.chat_a11y_msg_status_failed;
                } else if (i18 != i14) {
                    i19 = com.paytm.android.chat.LksRT6.chat_a11y_msg_status_sent;
                } else if (i18 != i15) {
                    i19 = com.paytm.android.chat.LksRT6.chat_a11y_msg_status_delivered;
                } else if (i18 != i16) {
                    i19 = com.paytm.android.chat.LksRT6.chat_a11y_msg_status_sending;
                } else {
                    i19 = com.paytm.android.chat.LksRT6.chat_a11y_msg_status_read;
                }
                String strAXYSYCVY4 = yse280u.JQAVH.aXYSYCVY(i19, sFMiYaMK94T, i17);
                i20 = iArr4[chatMessageState.ordinal()];
                if (i20 != 1) {
                    sFMiYaMK94T.rJCQt16(-483195735);
                    jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.iconNegativeStrong, sFMiYaMK94T, i17), sFMiYaMK94T, i17);
                    sFMiYaMK94T.uYRSwDm();
                } else if (i20 != i14) {
                    sFMiYaMK94T.rJCQt16(-483007286);
                    jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.iconNeutralMedium, sFMiYaMK94T, i17), sFMiYaMK94T, i17);
                    sFMiYaMK94T.uYRSwDm();
                } else if (i20 != i15) {
                    sFMiYaMK94T.rJCQt16(-482814838);
                    jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.iconNeutralMedium, sFMiYaMK94T, i17), sFMiYaMK94T, i17);
                    sFMiYaMK94T.uYRSwDm();
                } else if (i20 != i16) {
                    sFMiYaMK94T.rJCQt16(-482455734);
                    jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.iconNeutralMedium, sFMiYaMK94T, i17), sFMiYaMK94T, i17);
                    sFMiYaMK94T.uYRSwDm();
                } else {
                    sFMiYaMK94T.rJCQt16(-482627319);
                    jEszJ2B0a = yse280u.AAnYcst.eszJ2B0a(AppUtilKt.jAM6dcNA(Kc.AAnYcst.brandPrimaryStrong, sFMiYaMK94T, i17), sFMiYaMK94T, i17);
                    sFMiYaMK94T.uYRSwDm();
                }
                androidx.compose.material.FsJiNjAN.eszJ2B0a(lNd998w4, strAXYSYCVY4, jqavhEszJ2B0a4, jEszJ2B0a, sFMiYaMK94T, 0, 0);
            }
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            z14 = z13;
            j11 = j10;
            jqavh5 = jqavh9;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.chat.ui.components.message.O5Z56VT6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return JmXmcSi.yxejkub(jqavh5, messageTime, chatMessageState, z10, z14, j11, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit yxejkub(androidx.compose.ui.JQAVH jqavh, String str, ChatMessageState chatMessageState, boolean z10, boolean z11, long j10, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        uYRSwDm(jqavh, str, chatMessageState, z10, z11, j10, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final void zPJpxWz(androidx.compose.runtime.FjjWA4N fjjWA4N, long j10) {
        fjjWA4N.setValue(fxz8mb.Jg4Z0Io9.aXYSYCVY(j10));
    }
}
