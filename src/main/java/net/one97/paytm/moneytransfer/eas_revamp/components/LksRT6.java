package net.one97.paytm.moneytransfer.eas_revamp.components;

import Jk.lHPv.dmEsJK;
import com.paytm.network.utils.RedirectTrail;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import net.one97.paytm.upi.transaction.common.models.payment.SuggestedTagModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class LksRT6 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function3 {
        public final /* synthetic */ String njNibPNp;

        public AAnYcst(String str) {
            this.njNibPNp = str;
        }

        public final void eszJ2B0a(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-2112445828, i10, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.AddMessageComponent.<anonymous>.<anonymous> (AddMessageComponent.kt:402)");
            }
            androidx.compose.ui.JQAVH jqavhQ1ORKN = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), 0.0f, fxz8mb.GU39Hcg.qLLw0g(8), 1, null);
            androidx.compose.ui.RFQ3AA8 rfq3aa8IvfTYNl = androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl();
            String str = this.njNibPNp;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(rfq3aa8IvfTYNl, false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhQ1ORKN);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
            if (sFMiYa.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa.rjljd6i();
            if (sFMiYa.eImdmIyv()) {
                sFMiYa.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYa.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(str, null, C7hy1o.uYRSwDm(Kc.AAnYcst.textNeutralMedium, sFMiYa, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa.gA0EO(Xc.XbU7b.uYRSwDm())).n84TFkA9(), sFMiYa, 0, 0, 65530);
            sFMiYa.dUI84();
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
    public static final class GU39Hcg extends Lambda implements Function4 {
        final /* synthetic */ int $ANIM_DURATION$inlined;
        final /* synthetic */ long $borderColor$inlined;
        final /* synthetic */ r11p5ikb.W7Cnq5 $chatBubbleShape$inlined;
        final /* synthetic */ List $chipsToShow$inlined;
        final /* synthetic */ androidx.compose.ui.focus.VVpVRy $focusManager$inlined;
        final /* synthetic */ boolean $isEditable$inlined;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $isFocused$delegate$inlined;
        final /* synthetic */ List $items;
        final /* synthetic */ androidx.compose.ui.platform.KPH7ZX6 $keyboardController$inlined;
        final /* synthetic */ Function3 $onCrossIconClicked$inlined;
        final /* synthetic */ Function1 $onFocusChanged$inlined;
        final /* synthetic */ Function3 $onMessageChange$inlined;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $selectedSuggestionMessage$delegate$inlined;
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $showAddMessage$delegate$inlined;
        final /* synthetic */ boolean $showAddMessageFirst$inlined;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public GU39Hcg(List list, int i10, boolean z10, List list2, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.runtime.FjjWA4N fjjWA4N2, r11p5ikb.W7Cnq5 w7Cnq5, boolean z11, Function3 function3, Function1 function1, androidx.compose.ui.focus.VVpVRy vVpVRy, androidx.compose.ui.platform.KPH7ZX6 kph7zx6, long j10, androidx.compose.runtime.FjjWA4N fjjWA4N3, Function3 function4) {
            super(4);
            this.$items = list;
            this.$ANIM_DURATION$inlined = i10;
            this.$showAddMessageFirst$inlined = z10;
            this.$chipsToShow$inlined = list2;
            this.$selectedSuggestionMessage$delegate$inlined = fjjWA4N;
            this.$showAddMessage$delegate$inlined = fjjWA4N2;
            this.$chatBubbleShape$inlined = w7Cnq5;
            this.$isEditable$inlined = z11;
            this.$onMessageChange$inlined = function3;
            this.$onFocusChanged$inlined = function1;
            this.$focusManager$inlined = vVpVRy;
            this.$keyboardController$inlined = kph7zx6;
            this.$borderColor$inlined = j10;
            this.$isFocused$delegate$inlined = fjjWA4N3;
            this.$onCrossIconClicked$inlined = function4;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            invoke((androidx.compose.foundation.lazy.RFQ3AA8) obj, ((Number) obj2).intValue(), (androidx.compose.runtime.SFMiYa) obj3, ((Number) obj4).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.foundation.lazy.RFQ3AA8 rfq3aa8, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
            int i12;
            if ((i11 & 6) == 0) {
                i12 = i11 | (sFMiYa.mTWLV(rfq3aa8) ? 4 : 2);
            } else {
                i12 = i11;
            }
            if ((i11 & 48) == 0) {
                i12 |= sFMiYa.n84TFkA9(i10) ? 32 : 16;
            }
            if ((i12 & 147) == 146 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1091073711, i12, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:188)");
            }
            SuggestedTagModel suggestedTagModel = (SuggestedTagModel) this.$items.get(i10);
            sFMiYa.rJCQt16(-1288844343);
            String strCeTXybVl = LksRT6.ceTXybVl(this.$selectedSuggestionMessage$delegate$inlined);
            boolean z10 = strCeTXybVl != null && StringsKt.equals(strCeTXybVl, suggestedTagModel.getNote(), true);
            androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(rfq3aa8.eszJ2B0a(androidx.compose.ui.JQAVH.eszJ2B0a, androidx.compose.animation.core.JQAVH.uYRSwDm(this.$ANIM_DURATION$inlined, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), androidx.compose.animation.core.JQAVH.uYRSwDm(this.$ANIM_DURATION$inlined, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), androidx.compose.animation.core.JQAVH.uYRSwDm(this.$ANIM_DURATION$inlined, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null)), fxz8mb.GU39Hcg.qLLw0g((i10 == 0 && !this.$showAddMessageFirst$inlined && LksRT6.f4bPf(this.$showAddMessage$delegate$inlined)) ? 12 : 0), 0.0f, fxz8mb.GU39Hcg.qLLw0g((this.$showAddMessageFirst$inlined && this.$chipsToShow$inlined.size() == i10 + 1) ? 12 : 0), 0.0f, 10, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhUYRSwDm);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
            if (sFMiYa.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa.rjljd6i();
            if (sFMiYa.eImdmIyv()) {
                sFMiYa.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYa.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            r11p5ikb.W7Cnq5 w7Cnq5 = this.$chatBubbleShape$inlined;
            boolean z11 = this.$isEditable$inlined;
            Function3 function3 = this.$onMessageChange$inlined;
            Function1 function1 = this.$onFocusChanged$inlined;
            androidx.compose.ui.focus.VVpVRy vVpVRy = this.$focusManager$inlined;
            androidx.compose.ui.platform.KPH7ZX6 kph7zx6 = this.$keyboardController$inlined;
            long j10 = this.$borderColor$inlined;
            androidx.compose.runtime.FjjWA4N fjjWA4N = this.$showAddMessage$delegate$inlined;
            androidx.compose.runtime.FjjWA4N fjjWA4N2 = this.$selectedSuggestionMessage$delegate$inlined;
            boolean z12 = false;
            androidx.compose.runtime.FjjWA4N fjjWA4N3 = this.$isFocused$delegate$inlined;
            Function3 function4 = this.$onCrossIconClicked$inlined;
            String note = suggestedTagModel.getNote();
            List<Double> eligibleAmounts = suggestedTagModel.getEligibleAmounts();
            if (eligibleAmounts == null || eligibleAmounts.isEmpty()) {
                z12 = true;
            }
            LksRT6.eImdmIyv(w7Cnq5, z11, function3, function1, vVpVRy, kph7zx6, j10, fjjWA4N, fjjWA4N2, fjjWA4N3, function4, note, !z12, z10, sFMiYa, 0);
            sFMiYa.dUI84();
            sFMiYa.uYRSwDm();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public /* synthetic */ class HicDZW {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[p504qf.VVpVRy.values().length];
            try {
                iArr[p504qf.VVpVRy.ADD_A_NOTE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[p504qf.VVpVRy.TYPE_A_MESSAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            eszJ2B0a = iArr;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements Function3 {
        public final /* synthetic */ Function3 bBHqyf;
        public final /* synthetic */ Function3 ca3iT;
        public final /* synthetic */ Function1 dNE3s;
        public final /* synthetic */ androidx.compose.runtime.FjjWA4N fdmP9GD;
        public final /* synthetic */ r11p5ikb.W7Cnq5 gmzPK;
        public final /* synthetic */ androidx.compose.ui.platform.KPH7ZX6 i2VlO;
        public final /* synthetic */ int njNibPNp;
        public final /* synthetic */ androidx.compose.ui.focus.LksRT6 pz7TsV;
        public final /* synthetic */ List vo5p9AUA;
        public final /* synthetic */ boolean vskcqLTQ;
        public final /* synthetic */ String xINpNt2d;
        public final /* synthetic */ String xnFvJEz;
        public final /* synthetic */ long zYD7SXW6;
        public final /* synthetic */ androidx.compose.ui.focus.VVpVRy zigsCJW;

        public LNd998w(int i10, List list, r11p5ikb.W7Cnq5 w7Cnq5, long j10, String str, androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10, androidx.compose.ui.focus.LksRT6 lksRT6, Function1 function1, androidx.compose.ui.platform.KPH7ZX6 kph7zx6, androidx.compose.ui.focus.VVpVRy vVpVRy, Function3 function3, Function3 function4, String str2) {
            this.njNibPNp = i10;
            this.vo5p9AUA = list;
            this.gmzPK = w7Cnq5;
            this.zYD7SXW6 = j10;
            this.xINpNt2d = str;
            this.fdmP9GD = fjjWA4N;
            this.vskcqLTQ = z10;
            this.pz7TsV = lksRT6;
            this.dNE3s = function1;
            this.i2VlO = kph7zx6;
            this.zigsCJW = vVpVRy;
            this.ca3iT = function3;
            this.bBHqyf = function4;
            this.xnFvJEz = str2;
        }

        public final void eszJ2B0a(androidx.compose.foundation.lazy.RFQ3AA8 item, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            int i11;
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i10 & 6) == 0) {
                i11 = i10 | (sFMiYa.mTWLV(item) ? 4 : 2);
            } else {
                i11 = i10;
            }
            if ((i11 & 19) == 18 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1453883208, i11, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.AddMessageComponent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AddMessageComponent.kt:491)");
            }
            androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(item.eszJ2B0a(androidx.compose.ui.JQAVH.eszJ2B0a, androidx.compose.animation.core.JQAVH.uYRSwDm(this.njNibPNp, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), androidx.compose.animation.core.JQAVH.uYRSwDm(this.njNibPNp, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), androidx.compose.animation.core.JQAVH.uYRSwDm(this.njNibPNp, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null)), fxz8mb.GU39Hcg.qLLw0g(this.vo5p9AUA.isEmpty() ? 12 : 0), 0.0f, fxz8mb.GU39Hcg.qLLw0g(12), 0.0f, 10, null);
            r11p5ikb.W7Cnq5 w7Cnq5 = this.gmzPK;
            long j10 = this.zYD7SXW6;
            String str = this.xINpNt2d;
            androidx.compose.runtime.FjjWA4N fjjWA4N = this.fdmP9GD;
            boolean z10 = this.vskcqLTQ;
            androidx.compose.ui.focus.LksRT6 lksRT6 = this.pz7TsV;
            Function1 function1 = this.dNE3s;
            androidx.compose.ui.platform.KPH7ZX6 kph7zx6 = this.i2VlO;
            androidx.compose.ui.focus.VVpVRy vVpVRy = this.zigsCJW;
            Function3 function3 = this.ca3iT;
            Function3 function4 = this.bBHqyf;
            String str2 = this.xnFvJEz;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhUYRSwDm);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
            if (sFMiYa.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa.rjljd6i();
            if (sFMiYa.eImdmIyv()) {
                sFMiYa.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYa.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            LksRT6.mTWLV(w7Cnq5, j10, str, fjjWA4N, z10, lksRT6, function1, kph7zx6, vVpVRy, function3, function4, str2, sFMiYa, 0);
            sFMiYa.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((androidx.compose.foundation.lazy.RFQ3AA8) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.foundation.lazy.PGzD6265 $chipsListState;
        final /* synthetic */ String $suggestedMessagesSignature;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(String str, androidx.compose.foundation.lazy.PGzD6265 pGzD6265, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$suggestedMessagesSignature = str;
            this.$chipsListState = pGzD6265;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$suggestedMessagesSignature, this.$chipsListState, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$suggestedMessagesSignature.length() > 0) {
                    androidx.compose.foundation.lazy.PGzD6265 pGzD6265 = this.$chipsListState;
                    this.label = 1;
                    if (androidx.compose.foundation.lazy.PGzD6265.uTIfLNK0(pGzD6265, 0, 0, this, 2, null) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd implements Function3 {
        public final /* synthetic */ androidx.compose.runtime.FjjWA4N gmzPK;
        public final /* synthetic */ String njNibPNp;
        public final /* synthetic */ String vo5p9AUA;

        public N1vNRFSd(String str, String str2, androidx.compose.runtime.FjjWA4N fjjWA4N) {
            this.njNibPNp = str;
            this.vo5p9AUA = str2;
            this.gmzPK = fjjWA4N;
        }

        public final void eszJ2B0a(Function2 innerTextField, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            int i11;
            androidx.compose.runtime.SFMiYa sFMiYa2 = sFMiYa;
            Intrinsics.checkNotNullParameter(innerTextField, "innerTextField");
            if ((i10 & 6) == 0) {
                i11 = i10 | (sFMiYa2.aNB31q(innerTextField) ? 4 : 2);
            } else {
                i11 = i10;
            }
            if ((i11 & 19) == 18 && sFMiYa2.aXYSYCVY()) {
                sFMiYa2.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-551941322, i11, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.AddMessageComponent.AddMessageBox.<anonymous>.<anonymous>.<anonymous> (AddMessageComponent.kt:325)");
            }
            androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhGA0EO = androidx.compose.foundation.layout.Wg91SLQ.gA0EO(mY3jR, null, false, 3, null);
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.RFQ3AA8 rfq3aa8OZ7qYn = mY3jR2.oZ7qYn();
            String str = this.njNibPNp;
            String str2 = this.vo5p9AUA;
            androidx.compose.runtime.FjjWA4N fjjWA4N = this.gmzPK;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(rfq3aa8OZ7qYn, false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa2.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhGA0EO);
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
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR3.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            if (str.length() != 0 || LksRT6.wtGiK9b(fjjWA4N)) {
                sFMiYa2.rJCQt16(1541436870);
                innerTextField.invoke(sFMiYa2, Integer.valueOf(i11 & 14));
                sFMiYa2.uYRSwDm();
            } else {
                sFMiYa2.rJCQt16(1541020974);
                int i12 = i11;
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(str2, null, C7hy1o.uYRSwDm(Kc.AAnYcst.textNeutralModerate, sFMiYa2, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a(), sFMiYa, 0, 0, 65530);
                sFMiYa2 = sFMiYa;
                androidx.compose.ui.JQAVH jqavhZPJpxWz = bv3FS.zPJpxWz(mY3jR);
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
                int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYa2.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhZPJpxWz);
                Function0 function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
                if (sFMiYa2.eTQUrp() == null) {
                    androidx.compose.runtime.Lx1jI.eLbhX59K();
                }
                sFMiYa2.rjljd6i();
                if (sFMiYa2.eImdmIyv()) {
                    sFMiYa2.rrOpSI(function0EszJ2B0a2);
                } else {
                    sFMiYa2.ivfTYNl();
                }
                androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa2);
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn2, mY3jR3.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
                Function2 function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
                innerTextField.invoke(sFMiYa2, Integer.valueOf(i12 & 14));
                sFMiYa2.dUI84();
                sFMiYa2.uYRSwDm();
            }
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((Function2) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Function3 {
        public final /* synthetic */ Function3 bBHqyf;
        public final /* synthetic */ Function3 ca3iT;
        public final /* synthetic */ Function1 dNE3s;
        public final /* synthetic */ androidx.compose.runtime.FjjWA4N fdmP9GD;
        public final /* synthetic */ r11p5ikb.W7Cnq5 gmzPK;
        public final /* synthetic */ androidx.compose.ui.platform.KPH7ZX6 i2VlO;
        public final /* synthetic */ int njNibPNp;
        public final /* synthetic */ androidx.compose.ui.focus.LksRT6 pz7TsV;
        public final /* synthetic */ List vo5p9AUA;
        public final /* synthetic */ boolean vskcqLTQ;
        public final /* synthetic */ String xINpNt2d;
        public final /* synthetic */ String xnFvJEz;
        public final /* synthetic */ long zYD7SXW6;
        public final /* synthetic */ androidx.compose.ui.focus.VVpVRy zigsCJW;

        public RFQ3AA8(int i10, List list, r11p5ikb.W7Cnq5 w7Cnq5, long j10, String str, androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10, androidx.compose.ui.focus.LksRT6 lksRT6, Function1 function1, androidx.compose.ui.platform.KPH7ZX6 kph7zx6, androidx.compose.ui.focus.VVpVRy vVpVRy, Function3 function3, Function3 function4, String str2) {
            this.njNibPNp = i10;
            this.vo5p9AUA = list;
            this.gmzPK = w7Cnq5;
            this.zYD7SXW6 = j10;
            this.xINpNt2d = str;
            this.fdmP9GD = fjjWA4N;
            this.vskcqLTQ = z10;
            this.pz7TsV = lksRT6;
            this.dNE3s = function1;
            this.i2VlO = kph7zx6;
            this.zigsCJW = vVpVRy;
            this.ca3iT = function3;
            this.bBHqyf = function4;
            this.xnFvJEz = str2;
        }

        public final void eszJ2B0a(androidx.compose.foundation.lazy.RFQ3AA8 item, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            int i11;
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i10 & 6) == 0) {
                i11 = i10 | (sFMiYa.mTWLV(item) ? 4 : 2);
            } else {
                i11 = i10;
            }
            if ((i11 & 19) == 18 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1086986449, i11, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.AddMessageComponent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AddMessageComponent.kt:429)");
            }
            androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(item.eszJ2B0a(androidx.compose.ui.JQAVH.eszJ2B0a, androidx.compose.animation.core.JQAVH.uYRSwDm(this.njNibPNp, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), androidx.compose.animation.core.JQAVH.uYRSwDm(this.njNibPNp, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), androidx.compose.animation.core.JQAVH.uYRSwDm(this.njNibPNp, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null)), fxz8mb.GU39Hcg.qLLw0g(this.vo5p9AUA.isEmpty() ? 0 : 12), 0.0f, 0.0f, 0.0f, 14, null);
            r11p5ikb.W7Cnq5 w7Cnq5 = this.gmzPK;
            long j10 = this.zYD7SXW6;
            String str = this.xINpNt2d;
            androidx.compose.runtime.FjjWA4N fjjWA4N = this.fdmP9GD;
            boolean z10 = this.vskcqLTQ;
            androidx.compose.ui.focus.LksRT6 lksRT6 = this.pz7TsV;
            Function1 function1 = this.dNE3s;
            androidx.compose.ui.platform.KPH7ZX6 kph7zx6 = this.i2VlO;
            androidx.compose.ui.focus.VVpVRy vVpVRy = this.zigsCJW;
            Function3 function3 = this.ca3iT;
            Function3 function4 = this.bBHqyf;
            String str2 = this.xnFvJEz;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.yxejkub(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhUYRSwDm);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
            Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
            if (sFMiYa.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYa.rjljd6i();
            if (sFMiYa.eImdmIyv()) {
                sFMiYa.rrOpSI(function0EszJ2B0a);
            } else {
                sFMiYa.ivfTYNl();
            }
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa);
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            LksRT6.mTWLV(w7Cnq5, j10, str, fjjWA4N, z10, lksRT6, function1, kph7zx6, vVpVRy, function3, function4, str2, sFMiYa, 0);
            sFMiYa.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            eszJ2B0a((androidx.compose.foundation.lazy.RFQ3AA8) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class W7Cnq5 extends Lambda implements Function1 {
        final /* synthetic */ List $items;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public W7Cnq5(List list) {
            super(1);
            this.$items = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).intValue());
        }

        public final Object invoke(int i10) {
            this.$items.get(i10);
            return null;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class XbU7b extends Lambda implements Function1 {
        final /* synthetic */ List $items;
        final /* synthetic */ Function2 $key;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public XbU7b(Function2 function2, List list) {
            super(1);
            this.$key = function2;
            this.$items = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke(((Number) obj).intValue());
        }

        public final Object invoke(int i10) {
            return this.$key.invoke(Integer.valueOf(i10), this.$items.get(i10));
        }
    }

    public static final void bsO5Vo(final Function0 function0, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        sFMiYa.rJCQt16(-1211008192);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-1211008192, i10, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.AddMessageComponent.CrossButton (AddMessageComponent.kt:155)");
        }
        androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(16)), r11p5ikb.GU39Hcg.oZ7qYn());
        sFMiYa.rJCQt16(-722978911);
        boolean z10 = (((i10 & 14) ^ 6) > 4 && sFMiYa.mTWLV(function0)) || (i10 & 6) == 4;
        Object objSgXstV = sFMiYa.sgXstV();
        if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.SFMiYa
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return LksRT6.sMxPLer(function0);
                }
            };
            sFMiYa.z3luKc(objSgXstV);
        }
        sFMiYa.uYRSwDm();
        androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhEszJ2B0a, true, null, null, (Function0) objSgXstV, 6, null);
        sFMiYa.rJCQt16(-722975790);
        Object objSgXstV2 = sFMiYa.sgXstV();
        if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            final String str = "Clear message";
            objSgXstV2 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.U080F
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LksRT6.c1pvtY(str, (androidx.compose.ui.semantics.XR9Xco) obj);
                }
            };
            sFMiYa.z3luKc(objSgXstV2);
        }
        sFMiYa.uYRSwDm();
        androidx.compose.ui.JQAVH jqavhZDWsfFRp2 = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhZDWsfFRp, false, (Function1) objSgXstV2, 1, null);
        androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(androidx.compose.ui.RFQ3AA8.eszJ2B0a.ivfTYNl(), false);
        int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
        androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhZDWsfFRp2);
        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR = androidx.compose.ui.node.W7Cnq5.dUI84;
        Function0 function0EszJ2B0a = mY3jR.eszJ2B0a();
        if (sFMiYa.eTQUrp() == null) {
            androidx.compose.runtime.Lx1jI.eLbhX59K();
        }
        sFMiYa.rjljd6i();
        if (sFMiYa.eImdmIyv()) {
            sFMiYa.rrOpSI(function0EszJ2B0a);
        } else {
            sFMiYa.ivfTYNl();
        }
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa);
        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR.ivfTYNl());
        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
        Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
        if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
        }
        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
        androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
        androidx.compose.foundation.O0DWnU.eszJ2B0a(yse280u.N1vNRFSd.eLbhX59K(net.one97.paytm.moneytransfer.NUIvmoc.ic_dismiss, sFMiYa, 0), "Clear message", null, null, null, 0.0f, androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, C7hy1o.uYRSwDm(Kc.AAnYcst.iconNeutralWeak, sFMiYa, 0), 0, 2, null), sFMiYa, 48, 60);
        sFMiYa.dUI84();
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
    }

    public static final Unit c1pvtY(String str, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
        return Unit.INSTANCE;
    }

    public static final String ceTXybVl(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return (String) fjjWA4N.getValue();
    }

    public static final void d3penA(androidx.compose.runtime.FjjWA4N fjjWA4N, String str) {
        fjjWA4N.setValue(str);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0310  */
    /* JADX WARN: Code duplicated, block: B:96:0x02e1 A[PHI: r3
  0x02e1: PHI (r3v12 boolean) = (r3v10 boolean), (r3v13 boolean) binds: [B:95:0x02df, B:91:0x02d8] A[DONT_GENERATE, DONT_INLINE]] */
    public static final void eImdmIyv(r11p5ikb.W7Cnq5 w7Cnq5, final boolean z10, final Function3 function3, final Function1 function1, final androidx.compose.ui.focus.VVpVRy vVpVRy, final androidx.compose.ui.platform.KPH7ZX6 kph7zx6, long j10, final androidx.compose.runtime.FjjWA4N fjjWA4N, final androidx.compose.runtime.FjjWA4N fjjWA4N2, final androidx.compose.runtime.FjjWA4N fjjWA4N3, final Function3 function4, final String str, final boolean z11, final boolean z12, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        Object obj;
        final String str2;
        final boolean z13;
        boolean z14;
        boolean zANB31q;
        Object objSgXstV;
        sFMiYa.rJCQt16(1205970836);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(1205970836, i10, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.AddMessageComponent.MessageSuggestionChip (AddMessageComponent.kt:183)");
        }
        androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
        androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(mY3jR, w7Cnq5);
        sFMiYa.rJCQt16(608903167);
        int i11 = i10 & 14;
        int i12 = i11 ^ 6;
        int i13 = (i10 & 112) ^ 48;
        boolean zRtsRj = sFMiYa.rtsRj(z10) | sFMiYa.mTWLV(function3) | ((i12 > 4 && sFMiYa.mTWLV(str)) || (i10 & 6) == 4) | ((i13 > 32 && sFMiYa.rtsRj(z11)) || (i10 & 48) == 32) | sFMiYa.mTWLV(function1) | sFMiYa.aNB31q(vVpVRy) | sFMiYa.mTWLV(kph7zx6);
        Object objSgXstV2 = sFMiYa.sgXstV();
        if (zRtsRj || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            obj = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.H8UuVVi
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return LksRT6.mK94T(z10, function3, str, z11, function1, vVpVRy, kph7zx6, fjjWA4N, fjjWA4N2, fjjWA4N3);
                }
            };
            str2 = str;
            sFMiYa.z3luKc(obj);
        } else {
            str2 = str;
            obj = objSgXstV2;
        }
        sFMiYa.uYRSwDm();
        androidx.compose.ui.JQAVH jqavhWtGiK9b = androidx.compose.foundation.layout.Wg91SLQ.wtGiK9b(C7hy1o.osx7Pl0E(androidx.compose.foundation.SFMiYa.zDWsfFRp(jqavhEszJ2B0a, false, null, null, (Function0) obj, 7, null), j10, C7hy1o.uYRSwDm(z12 ? Kc.AAnYcst.backgroundOffset1Weak : Kc.AAnYcst.surface2, sFMiYa, 0), fxz8mb.GU39Hcg.qLLw0g(2), null, fxz8mb.GU39Hcg.qLLw0g(16)), null, false, 3, null);
        sFMiYa.rJCQt16(608936230);
        boolean z15 = ((((i10 & 896) ^ 384) > 256 && sFMiYa.rtsRj(z12)) || (i10 & 384) == 256) | ((i12 > 4 && sFMiYa.mTWLV(str2)) || (i10 & 6) == 4);
        Object objSgXstV3 = sFMiYa.sgXstV();
        if (z15 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV3 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Bv3FS
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return LksRT6.eTQUrp(str2, z12, (androidx.compose.ui.semantics.XR9Xco) obj2);
                }
            };
            sFMiYa.z3luKc(objSgXstV3);
        }
        sFMiYa.uYRSwDm();
        androidx.compose.ui.JQAVH jqavhQLLw0g = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhWtGiK9b, false, (Function1) objSgXstV3, 1, null), fxz8mb.GU39Hcg.qLLw0g(10), fxz8mb.GU39Hcg.qLLw0g(8));
        androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
        androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
        int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
        androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhQLLw0g);
        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
        Function0 function0EszJ2B0a = mY3jR3.eszJ2B0a();
        if (sFMiYa.eTQUrp() == null) {
            androidx.compose.runtime.Lx1jI.eLbhX59K();
        }
        sFMiYa.rjljd6i();
        if (sFMiYa.eImdmIyv()) {
            sFMiYa.rrOpSI(function0EszJ2B0a);
        } else {
            sFMiYa.ivfTYNl();
        }
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa);
        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR3.ivfTYNl());
        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
        Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
        if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
        }
        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
        androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
        androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR2.rjljd6i(), sFMiYa, 48);
        int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYa.zDWsfFRp();
        androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, mY3jR);
        Function0 function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
        if (sFMiYa.eTQUrp() == null) {
            androidx.compose.runtime.Lx1jI.eLbhX59K();
        }
        sFMiYa.rjljd6i();
        if (sFMiYa.eImdmIyv()) {
            sFMiYa.rrOpSI(function0EszJ2B0a2);
        } else {
            sFMiYa.ivfTYNl();
        }
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa);
        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
        Function2 function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
        if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
        }
        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
        androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
        String str3 = str2;
        androidx.compose.material3.IvVqPzQ.aXYSYCVY(str3, androidx.compose.foundation.layout.Wg91SLQ.wtGiK9b(mY3jR, null, false, 3, null), C7hy1o.uYRSwDm(Kc.AAnYcst.textNeutralModerate, sFMiYa, 0), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((Xc.W7Cnq5) sFMiYa.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a(), sFMiYa, i11 | 48, 0, 65528);
        sFMiYa.rJCQt16(934180213);
        if (z12) {
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR, fxz8mb.GU39Hcg.qLLw0g(4)), sFMiYa, 6);
            sFMiYa.rJCQt16(934183543);
            boolean zMTWLV = sFMiYa.mTWLV(function4) | ((i12 > 4 && sFMiYa.mTWLV(str3)) || (i10 & 6) == 4);
            if (i13 > 32) {
                z13 = z11;
                if (sFMiYa.rtsRj(z13)) {
                    z14 = true;
                }
                zANB31q = zMTWLV | z14 | sFMiYa.aNB31q(vVpVRy) | sFMiYa.mTWLV(kph7zx6) | sFMiYa.mTWLV(function1) | sFMiYa.mTWLV(function3);
                objSgXstV = sFMiYa.sgXstV();
                if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    Function0 function0 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.VVpVRy
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LksRT6.nyeBEo(function4, str, z13, vVpVRy, kph7zx6, function1, function3, fjjWA4N, fjjWA4N2, fjjWA4N3);
                        }
                    };
                    sFMiYa.z3luKc(function0);
                    objSgXstV = function0;
                }
                sFMiYa.uYRSwDm();
                bsO5Vo((Function0) objSgXstV, sFMiYa, 0);
            } else {
                z13 = z11;
            }
            if ((i10 & 48) == 32) {
                z14 = true;
            } else {
                z14 = false;
            }
            zANB31q = zMTWLV | z14 | sFMiYa.aNB31q(vVpVRy) | sFMiYa.mTWLV(kph7zx6) | sFMiYa.mTWLV(function1) | sFMiYa.mTWLV(function3);
            objSgXstV = sFMiYa.sgXstV();
            if (zANB31q) {
                Function0 function2 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.VVpVRy
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LksRT6.nyeBEo(function4, str, z13, vVpVRy, kph7zx6, function1, function3, fjjWA4N, fjjWA4N2, fjjWA4N3);
                    }
                };
                sFMiYa.z3luKc(function2);
                objSgXstV = function2;
            } else {
                Function0 function5 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.VVpVRy
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LksRT6.nyeBEo(function4, str, z13, vVpVRy, kph7zx6, function1, function3, fjjWA4N, fjjWA4N2, fjjWA4N3);
                    }
                };
                sFMiYa.z3luKc(function5);
                objSgXstV = function5;
            }
            sFMiYa.uYRSwDm();
            bsO5Vo((Function0) objSgXstV, sFMiYa, 0);
        }
        sFMiYa.uYRSwDm();
        sFMiYa.dUI84();
        sFMiYa.dUI84();
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
    }

    public static final Unit egsKh(androidx.compose.ui.JQAVH jqavh, String str, boolean z10, boolean z11, List list, p504qf.VVpVRy vVpVRy, boolean z12, JQAVH jqavh2, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        yxejkub(jqavh, str, z10, z11, list, vVpVRy, z12, jqavh2, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final boolean f4bPf(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }

    public static final Unit fk0tr(boolean z10, List list, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.runtime.FjjWA4N fjjWA4N2, int i10, r11p5ikb.W7Cnq5 w7Cnq5, long j10, String str, androidx.compose.runtime.FjjWA4N fjjWA4N3, boolean z11, androidx.compose.ui.focus.LksRT6 lksRT6, Function1 function1, androidx.compose.ui.platform.KPH7ZX6 kph7zx6, androidx.compose.ui.focus.VVpVRy vVpVRy, Function3 function3, Function3 function4, String str2, androidx.compose.foundation.lazy.LksRT6 LazyRow) {
        List list2;
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        boolean z12 = z10 && f4bPf(fjjWA4N) && ceTXybVl(fjjWA4N2) == null;
        if (z12) {
            list2 = list;
            androidx.compose.foundation.lazy.LksRT6.osx7Pl0E(LazyRow, "add_message", null, androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(1086986449, true, new RFQ3AA8(i10, list, w7Cnq5, j10, str, fjjWA4N3, z11, lksRT6, function1, kph7zx6, vVpVRy, function3, function4, str2)), 2, null);
        } else {
            list2 = list;
        }
        LazyRow.rjljd6i(list2.size(), new XbU7b(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.NUIvmoc
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return LksRT6.z3luKc(((Integer) obj).intValue(), (SuggestedTagModel) obj2);
            }
        }, list2), new W7Cnq5(list2), androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1091073711, true, new GU39Hcg(list2, i10, z12, list, fjjWA4N2, fjjWA4N, w7Cnq5, z11, function3, function1, vVpVRy, kph7zx6, j10, fjjWA4N3, function4)));
        if (!z10 && f4bPf(fjjWA4N) && ceTXybVl(fjjWA4N2) == null) {
            androidx.compose.foundation.lazy.LksRT6.osx7Pl0E(LazyRow, "add_message", null, androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(1453883208, true, new LNd998w(i10, list, w7Cnq5, j10, str, fjjWA4N3, z11, lksRT6, function1, kph7zx6, vVpVRy, function3, function4, str2)), 2, null);
        }
        return Unit.INSTANCE;
    }

    public static final void gA0EO(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    public static final Unit jAM6dcNA(boolean z10, Function1 function1, androidx.compose.ui.platform.KPH7ZX6 kph7zx6, androidx.compose.ui.focus.VVpVRy vVpVRy, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.ui.focus.ItX6BnZf it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        gA0EO(fjjWA4N, it2.isFocused() && z10);
        function1.invoke(Boolean.valueOf(it2.isFocused()));
        if (it2.isFocused() && z10) {
            if (kph7zx6 != null) {
                kph7zx6.show();
            }
        } else if (!it2.isFocused()) {
            androidx.compose.ui.focus.VVpVRy.osx7Pl0E(vVpVRy, false, 1, null);
            if (kph7zx6 != null) {
                kph7zx6.hide();
            }
        }
        return Unit.INSTANCE;
    }

    public static final CharSequence jdF33N(SuggestedTagModel it2) {
        Intrinsics.checkNotNullParameter(it2, "it");
        return it2.getNote();
    }

    public static final Unit mK94T(boolean z10, Function3 function3, String str, boolean z11, Function1 function1, androidx.compose.ui.focus.VVpVRy vVpVRy, androidx.compose.ui.platform.KPH7ZX6 kph7zx6, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.runtime.FjjWA4N fjjWA4N2, androidx.compose.runtime.FjjWA4N fjjWA4N3) {
        if (z10) {
            myMyVU(fjjWA4N, false);
            function3.invoke(str, Boolean.TRUE, Boolean.valueOf(z11));
            d3penA(fjjWA4N2, str);
            gA0EO(fjjWA4N3, false);
            function1.invoke(Boolean.FALSE);
            androidx.compose.ui.focus.VVpVRy.osx7Pl0E(vVpVRy, false, 1, null);
            if (kph7zx6 != null) {
                kph7zx6.hide();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void mTWLV(r11p5ikb.W7Cnq5 w7Cnq5, long j10, final String str, final androidx.compose.runtime.FjjWA4N fjjWA4N, final boolean z10, androidx.compose.ui.focus.LksRT6 lksRT6, final Function1 function1, final androidx.compose.ui.platform.KPH7ZX6 kph7zx6, final androidx.compose.ui.focus.VVpVRy vVpVRy, final Function3 function3, final Function3 function4, String str2, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        final androidx.compose.ui.focus.VVpVRy vVpVRy2;
        final androidx.compose.runtime.FjjWA4N fjjWA4N2;
        sFMiYa.rJCQt16(1821285117);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(1821285117, i10, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.AddMessageComponent.AddMessageBox (AddMessageComponent.kt:250)");
        }
        androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
        androidx.compose.ui.JQAVH jqavhQLLw0g = androidx.compose.foundation.layout.Db8eU7XV.qLLw0g(C7hy1o.osx7Pl0E(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(mY3jR, null, false, 3, null), w7Cnq5), j10, C7hy1o.uYRSwDm((wtGiK9b(fjjWA4N) || StringsKt.isBlank(str)) ? Kc.AAnYcst.surface2 : Kc.AAnYcst.backgroundOffset1Weak, sFMiYa, 0), fxz8mb.GU39Hcg.qLLw0g(2), (wtGiK9b(fjjWA4N) || !StringsKt.isBlank(str)) ? null : new float[]{10.0f, 10.0f}, fxz8mb.GU39Hcg.qLLw0g(16)), fxz8mb.GU39Hcg.qLLw0g(10), fxz8mb.GU39Hcg.qLLw0g(8));
        androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
        androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
        int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa.zDWsfFRp();
        androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, jqavhQLLw0g);
        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR3 = androidx.compose.ui.node.W7Cnq5.dUI84;
        Function0 function0EszJ2B0a = mY3jR3.eszJ2B0a();
        if (sFMiYa.eTQUrp() == null) {
            androidx.compose.runtime.Lx1jI.eLbhX59K();
        }
        sFMiYa.rjljd6i();
        if (sFMiYa.eImdmIyv()) {
            sFMiYa.rrOpSI(function0EszJ2B0a);
        } else {
            sFMiYa.ivfTYNl();
        }
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa);
        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR3.ivfTYNl());
        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
        Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
        if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
        }
        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
        androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
        final String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(net.one97.paytm.moneytransfer.XR9Xco.mt_accessibility_edit_message, sFMiYa, 0);
        androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.dUI84(), mY3jR2.rjljd6i(), sFMiYa, 48);
        int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa, 0);
        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYa.zDWsfFRp();
        androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa, mY3jR);
        Function0 function0EszJ2B0a2 = mY3jR3.eszJ2B0a();
        if (sFMiYa.eTQUrp() == null) {
            androidx.compose.runtime.Lx1jI.eLbhX59K();
        }
        sFMiYa.rjljd6i();
        if (sFMiYa.eImdmIyv()) {
            sFMiYa.rrOpSI(function0EszJ2B0a2);
        } else {
            sFMiYa.ivfTYNl();
        }
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYa);
        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
        Function2 function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
        if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
            sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
            sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
        }
        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
        androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
        boolean z11 = !z10;
        int i11 = Kc.AAnYcst.textNeutralModerate;
        androidx.compose.ui.graphics.BB13E1gA bB13E1gA = new androidx.compose.ui.graphics.BB13E1gA(C7hy1o.uYRSwDm(i11, sFMiYa, 0), null);
        androidx.compose.ui.JQAVH jqavhGA0EO = androidx.compose.foundation.layout.Wg91SLQ.gA0EO(androidx.compose.ui.focus.RkdvoZ.eszJ2B0a(mY3jR, lksRT6), null, false, 3, null);
        sFMiYa.rJCQt16(-1838178427);
        boolean zMTWLV = sFMiYa.mTWLV(strAXYSYCVY);
        Object objSgXstV = sFMiYa.sgXstV();
        if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.O5Z56VT6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return LksRT6.rJCQt16(strAXYSYCVY, (androidx.compose.ui.semantics.XR9Xco) obj);
                }
            };
            sFMiYa.z3luKc(objSgXstV);
        }
        sFMiYa.uYRSwDm();
        androidx.compose.ui.JQAVH jqavhZDWsfFRp = androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhGA0EO, false, (Function1) objSgXstV, 1, null);
        sFMiYa.rJCQt16(-1838171959);
        boolean zRtsRj = sFMiYa.rtsRj(z10) | sFMiYa.mTWLV(function1) | sFMiYa.mTWLV(kph7zx6) | sFMiYa.aNB31q(vVpVRy);
        Object objSgXstV2 = sFMiYa.sgXstV();
        if (zRtsRj || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            vVpVRy2 = vVpVRy;
            Object obj = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.AXWzg4r
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return LksRT6.jAM6dcNA(z10, function1, kph7zx6, vVpVRy2, fjjWA4N, (androidx.compose.ui.focus.ItX6BnZf) obj2);
                }
            };
            fjjWA4N2 = fjjWA4N;
            sFMiYa.z3luKc(obj);
            objSgXstV2 = obj;
        } else {
            fjjWA4N2 = fjjWA4N;
            vVpVRy2 = vVpVRy;
        }
        sFMiYa.uYRSwDm();
        androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.focus.RFQ3AA8.eszJ2B0a(jqavhZDWsfFRp, (Function1) objSgXstV2);
        androidx.compose.ui.text.ZTkvew3 zTkvew3 = new androidx.compose.ui.text.ZTkvew3(C7hy1o.uYRSwDm(i11, sFMiYa, 0), ((Xc.W7Cnq5) sFMiYa.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a().uYRSwDm(), null, ((Xc.W7Cnq5) sFMiYa.gA0EO(Xc.XbU7b.uYRSwDm())).eszJ2B0a().yxejkub(), null, null, null, 0L, null, null, null, 0L, null, null, null, androidx.compose.ui.text.style.JQAVH.aXYSYCVY.eszJ2B0a(), 0, 0L, null, null, null, 0, 0, null, 16744436, null);
        androidx.compose.foundation.text.IMpOqqn iMpOqqn = new androidx.compose.foundation.text.IMpOqqn(androidx.compose.ui.text.input.H8UuVVi.aXYSYCVY.eLbhX59K(), null, androidx.compose.ui.text.input.LksRT6.aXYSYCVY.oZ7qYn(), androidx.compose.ui.text.input.NUIvmoc.aXYSYCVY.aXYSYCVY(), null, null, null, 114, null);
        sFMiYa.rJCQt16(-1838134058);
        boolean zMTWLV2 = sFMiYa.mTWLV(function1) | sFMiYa.aNB31q(vVpVRy2) | sFMiYa.mTWLV(kph7zx6);
        Object objSgXstV3 = sFMiYa.sgXstV();
        if (zMTWLV2 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV3 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.JmXmcSi
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return LksRT6.rtsRj(function1, vVpVRy2, kph7zx6, fjjWA4N2, (androidx.compose.foundation.text.LksRT6) obj2);
                }
            };
            sFMiYa.z3luKc(objSgXstV3);
        }
        sFMiYa.uYRSwDm();
        androidx.compose.foundation.text.RkdvoZ rkdvoZ = new androidx.compose.foundation.text.RkdvoZ((Function1) objSgXstV3, null, null, null, null, null, 62, null);
        sFMiYa.rJCQt16(-1838191000);
        boolean zMTWLV3 = sFMiYa.mTWLV(function3);
        Object objSgXstV4 = sFMiYa.sgXstV();
        if (zMTWLV3 || objSgXstV4 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV4 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Jg4Z0Io9
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return LksRT6.oyaOvpOs(function3, (String) obj2);
                }
            };
            sFMiYa.z3luKc(objSgXstV4);
        }
        sFMiYa.uYRSwDm();
        androidx.compose.foundation.text.RFQ3AA8.aXYSYCVY(str, (Function1) objSgXstV4, jqavhEszJ2B0a, false, z11, zTkvew3, iMpOqqn, rkdvoZ, true, 0, 0, null, null, null, bB13E1gA, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-551941322, true, new N1vNRFSd(str, str2, fjjWA4N2), sFMiYa, 54), sFMiYa, 100663296, 196608, 15880);
        sFMiYa.rJCQt16(-1838095173);
        if ((!StringsKt.isBlank(str) || wtGiK9b(fjjWA4N)) && z10) {
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR, fxz8mb.GU39Hcg.qLLw0g(4)), sFMiYa, 6);
            sFMiYa.rJCQt16(-1838090572);
            boolean zMTWLV4 = sFMiYa.mTWLV(function4) | sFMiYa.mTWLV(str) | sFMiYa.aNB31q(vVpVRy) | sFMiYa.mTWLV(kph7zx6) | sFMiYa.mTWLV(function1) | sFMiYa.mTWLV(function3);
            Object objSgXstV5 = sFMiYa.sgXstV();
            if (zMTWLV4 || objSgXstV5 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                Object obj2 = new Function0() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.XR9Xco
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LksRT6.n84TFkA9(function4, str, vVpVRy, kph7zx6, function1, function3, fjjWA4N);
                    }
                };
                sFMiYa.z3luKc(obj2);
                objSgXstV5 = obj2;
            }
            sFMiYa.uYRSwDm();
            bsO5Vo((Function0) objSgXstV5, sFMiYa, 0);
        }
        sFMiYa.uYRSwDm();
        sFMiYa.dUI84();
        sFMiYa.dUI84();
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
    }

    public static final void myMyVU(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    public static final Unit n84TFkA9(Function3 function3, String str, androidx.compose.ui.focus.VVpVRy vVpVRy, androidx.compose.ui.platform.KPH7ZX6 kph7zx6, Function1 function1, Function3 function4, androidx.compose.runtime.FjjWA4N fjjWA4N) {
        if (function3 != null) {
            Boolean bool = Boolean.FALSE;
            function3.invoke(str, bool, bool);
        }
        androidx.compose.ui.focus.VVpVRy.osx7Pl0E(vVpVRy, false, 1, null);
        if (kph7zx6 != null) {
            kph7zx6.hide();
        }
        gA0EO(fjjWA4N, false);
        Boolean bool2 = Boolean.FALSE;
        function1.invoke(bool2);
        function4.invoke("", bool2, bool2);
        return Unit.INSTANCE;
    }

    public static final Unit nyeBEo(Function3 function3, String str, boolean z10, androidx.compose.ui.focus.VVpVRy vVpVRy, androidx.compose.ui.platform.KPH7ZX6 kph7zx6, Function1 function1, Function3 function4, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.runtime.FjjWA4N fjjWA4N2, androidx.compose.runtime.FjjWA4N fjjWA4N3) {
        myMyVU(fjjWA4N, true);
        d3penA(fjjWA4N2, null);
        if (function3 != null) {
            function3.invoke(str, Boolean.TRUE, Boolean.valueOf(z10));
        }
        androidx.compose.ui.focus.VVpVRy.osx7Pl0E(vVpVRy, false, 1, null);
        if (kph7zx6 != null) {
            kph7zx6.hide();
        }
        gA0EO(fjjWA4N3, false);
        Boolean bool = Boolean.FALSE;
        function1.invoke(bool);
        function4.invoke("", bool, Boolean.valueOf(z10));
        return Unit.INSTANCE;
    }

    public static final Unit oyaOvpOs(Function3 function3, String newValue) {
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        String strTake = StringsKt.take(newValue, 50);
        Boolean bool = Boolean.FALSE;
        function3.invoke(strTake, bool, bool);
        return Unit.INSTANCE;
    }

    public static final Unit rJCQt16(String str, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.rCZ0V(semantics, "add-message");
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
        return Unit.INSTANCE;
    }

    public static final Unit rtsRj(Function1 function1, androidx.compose.ui.focus.VVpVRy vVpVRy, androidx.compose.ui.platform.KPH7ZX6 kph7zx6, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.foundation.text.LksRT6 KeyboardActions) {
        Intrinsics.checkNotNullParameter(KeyboardActions, "$this$KeyboardActions");
        gA0EO(fjjWA4N, false);
        function1.invoke(Boolean.FALSE);
        androidx.compose.ui.focus.VVpVRy.osx7Pl0E(vVpVRy, false, 1, null);
        if (kph7zx6 != null) {
            kph7zx6.hide();
        }
        return Unit.INSTANCE;
    }

    public static final Unit sMxPLer(Function0 function0) {
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    public static final boolean wtGiK9b(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0125  */
    /* JADX WARN: Code duplicated, block: B:102:0x0127  */
    /* JADX WARN: Code duplicated, block: B:104:0x012a  */
    /* JADX WARN: Code duplicated, block: B:106:0x012d  */
    /* JADX WARN: Code duplicated, block: B:109:0x0133  */
    /* JADX WARN: Code duplicated, block: B:110:0x0136  */
    /* JADX WARN: Code duplicated, block: B:113:0x013e  */
    /* JADX WARN: Code duplicated, block: B:116:0x0161  */
    /* JADX WARN: Code duplicated, block: B:118:0x0164  */
    /* JADX WARN: Code duplicated, block: B:119:0x0167  */
    /* JADX WARN: Code duplicated, block: B:121:0x016d  */
    /* JADX WARN: Code duplicated, block: B:124:0x018d  */
    /* JADX WARN: Code duplicated, block: B:126:0x0190  */
    /* JADX WARN: Code duplicated, block: B:128:0x0194  */
    /* JADX WARN: Code duplicated, block: B:130:0x019a  */
    /* JADX WARN: Code duplicated, block: B:133:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:136:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:139:0x0236  */
    /* JADX WARN: Code duplicated, block: B:142:0x0254  */
    /* JADX WARN: Code duplicated, block: B:145:0x0290  */
    /* JADX WARN: Code duplicated, block: B:146:0x0293  */
    /* JADX WARN: Code duplicated, block: B:149:0x029d  */
    /* JADX WARN: Code duplicated, block: B:151:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:154:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:156:0x02d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:157:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:161:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:165:0x0315  */
    /* JADX WARN: Code duplicated, block: B:169:0x031e  */
    /* JADX WARN: Code duplicated, block: B:172:0x0366  */
    /* JADX WARN: Code duplicated, block: B:175:0x0372  */
    /* JADX WARN: Code duplicated, block: B:176:0x0376  */
    /* JADX WARN: Code duplicated, block: B:179:0x0397  */
    /* JADX WARN: Code duplicated, block: B:181:0x03a5  */
    /* JADX WARN: Code duplicated, block: B:184:0x047f  */
    /* JADX WARN: Code duplicated, block: B:185:0x0481  */
    /* JADX WARN: Code duplicated, block: B:188:0x0497  */
    /* JADX WARN: Code duplicated, block: B:189:0x0499  */
    /* JADX WARN: Code duplicated, block: B:192:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:195:0x04d1  */
    /* JADX WARN: Code duplicated, block: B:197:0x04d7  */
    /* JADX WARN: Code duplicated, block: B:202:0x0527  */
    /* JADX WARN: Code duplicated, block: B:206:0x053b  */
    /* JADX WARN: Code duplicated, block: B:208:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x006f  */
    /* JADX WARN: Code duplicated, block: B:38:0x0074  */
    /* JADX WARN: Code duplicated, block: B:40:0x0078  */
    /* JADX WARN: Code duplicated, block: B:42:0x0080  */
    /* JADX WARN: Code duplicated, block: B:43:0x0083  */
    /* JADX WARN: Code duplicated, block: B:47:0x008b  */
    /* JADX WARN: Code duplicated, block: B:49:0x0090  */
    /* JADX WARN: Code duplicated, block: B:51:0x0094  */
    /* JADX WARN: Code duplicated, block: B:53:0x009c  */
    /* JADX WARN: Code duplicated, block: B:54:0x009f  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:71:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:73:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:74:0x00db  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:81:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:88:0x0101  */
    /* JADX WARN: Code duplicated, block: B:92:0x0115 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:93:0x0117  */
    /* JADX WARN: Code duplicated, block: B:94:0x011a  */
    /* JADX WARN: Code duplicated, block: B:97:0x011e  */
    /* JADX WARN: Code duplicated, block: B:98:0x0120  */
    public static final void yxejkub(androidx.compose.ui.JQAVH jqavh, final String message, boolean z10, boolean z11, List list, p504qf.VVpVRy vVpVRy, boolean z12, final JQAVH callbacks, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        androidx.compose.ui.JQAVH jqavh2;
        int i12;
        int i13;
        boolean z13;
        int i14;
        int i15;
        List list2;
        int i16;
        int i17;
        p504qf.VVpVRy vVpVRy2;
        int i18;
        int i19;
        boolean z14;
        int i20;
        int i21;
        androidx.compose.ui.JQAVH jqavh3;
        boolean z15;
        boolean z16;
        boolean z17;
        final Function3 function3ELbhX59K;
        final Function1 function1AXYSYCVY;
        final Function3 function3EszJ2B0a;
        int i22;
        int i23;
        final String str;
        int i24;
        int i25;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        final androidx.compose.runtime.FjjWA4N fjjWA4N;
        Object objSgXstV2;
        final androidx.compose.ui.focus.LksRT6 lksRT6;
        final androidx.compose.ui.platform.KPH7ZX6 kph7zx6;
        final androidx.compose.ui.focus.VVpVRy vVpVRy3;
        final long jUYRSwDm;
        final boolean z18;
        final r11p5ikb.W7Cnq5 w7Cnq5Osx7Pl0E;
        Object objSgXstV3;
        final androidx.compose.runtime.FjjWA4N fjjWA4N2;
        Object objSgXstV4;
        final androidx.compose.runtime.FjjWA4N fjjWA4N3;
        androidx.compose.foundation.lazy.PGzD6265 pGzD6265ELbhX59K;
        int i26;
        boolean z19;
        boolean z20;
        Object objSgXstV5;
        final List list3;
        boolean zMTWLV;
        Object objSgXstV6;
        String strJoinToString$default;
        String str2;
        boolean zMTWLV2;
        Object objSgXstV7;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        final int i27;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        boolean z21;
        boolean z22;
        boolean zMTWLV3;
        Object objSgXstV8;
        final boolean z23;
        androidx.compose.runtime.SFMiYa sFMiYa3;
        final boolean z24;
        final boolean z25;
        final p504qf.VVpVRy vVpVRy4;
        final boolean z26;
        final androidx.compose.ui.JQAVH jqavh4;
        final List list4;
        androidx.compose.runtime.OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1612217974);
        int i28 = i11 & 1;
        if (i28 != 0) {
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
        int i29 = i11 & 4;
        if (i29 == 0) {
            if ((i10 & 384) == 0) {
                i12 |= sFMiYaMK94T.rtsRj(z10) ? 256 : 128;
            }
            i13 = i11 & 8;
            if (i13 != 0) {
                if ((i10 & 3072) == 0) {
                    z13 = z11;
                    if (sFMiYaMK94T.rtsRj(z13)) {
                        i14 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i14 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i12 |= i14;
                }
                i15 = i11 & 16;
                if (i15 != 0) {
                    if ((i10 & 24576) == 0) {
                        list2 = list;
                        if (sFMiYaMK94T.aNB31q(list2)) {
                            i16 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                        } else {
                            i16 = 8192;
                        }
                        i12 |= i16;
                    }
                    i17 = i11 & 32;
                    if (i17 != 0) {
                        i12 |= 196608;
                        vVpVRy2 = vVpVRy;
                    } else {
                        vVpVRy2 = vVpVRy;
                        if ((i10 & 196608) == 0) {
                            if (sFMiYaMK94T.mTWLV(vVpVRy2)) {
                                i18 = 131072;
                            } else {
                                i18 = 65536;
                            }
                            i12 |= i18;
                        }
                    }
                    i19 = i11 & 64;
                    if (i19 != 0) {
                        i12 |= 1572864;
                        z14 = z12;
                    } else {
                        z14 = z12;
                        if ((i10 & 1572864) == 0) {
                            if (sFMiYaMK94T.rtsRj(z14)) {
                                i20 = 1048576;
                            } else {
                                i20 = 524288;
                            }
                            i12 |= i20;
                        }
                    }
                    if ((i11 & 128) != 0) {
                        i12 |= 12582912;
                    } else if ((i10 & 12582912) == 0) {
                        if (sFMiYaMK94T.mTWLV(callbacks)) {
                            i21 = 8388608;
                        } else {
                            i21 = 4194304;
                        }
                        i12 |= i21;
                    }
                    if ((4793491 & i12) == 4793490 || !sFMiYaMK94T.aXYSYCVY()) {
                        if (i28 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (i29 != 0) {
                            z15 = false;
                        } else {
                            z15 = z10;
                        }
                        if (i13 != 0) {
                            z16 = true;
                        } else {
                            z16 = z13;
                        }
                        if (i15 != 0) {
                            list2 = null;
                        }
                        if (i17 != 0) {
                            vVpVRy2 = p504qf.VVpVRy.TYPE_A_MESSAGE;
                        }
                        p504qf.VVpVRy vVpVRy5 = vVpVRy2;
                        if (i19 != 0) {
                            z17 = false;
                        } else {
                            z17 = z14;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-1612217974, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.AddMessageComponent (AddMessageComponent.kt:82)");
                        }
                        function3ELbhX59K = callbacks.eLbhX59K();
                        function1AXYSYCVY = callbacks.aXYSYCVY();
                        function3EszJ2B0a = callbacks.eszJ2B0a();
                        Function2 function2ZDWsfFRp = callbacks.zDWsfFRp();
                        int[] iArr = HicDZW.eszJ2B0a;
                        i22 = iArr[vVpVRy5.ordinal()];
                        if (i22 == 1) {
                            i23 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_add_a_note_cta;
                        } else {
                            if (i22 != 2) {
                                throw new NoWhenBranchMatchedException();
                            }
                            i23 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_type_a_message_cta;
                        }
                        str = "+ " + yse280u.JQAVH.aXYSYCVY(i23, sFMiYaMK94T, 0);
                        i24 = iArr[vVpVRy5.ordinal()];
                        if (i24 == 1) {
                            i25 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_select_or_add_message;
                        } else {
                            if (i24 != 2) {
                                throw new NoWhenBranchMatchedException();
                            }
                            i25 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_select_or_type_message;
                        }
                        String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(i25, sFMiYaMK94T, 0);
                        sFMiYaMK94T.rJCQt16(-988425285);
                        objSgXstV = sFMiYaMK94T.sgXstV();
                        mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                        if (objSgXstV == mY3jR.eszJ2B0a()) {
                            androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                            sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl);
                            objSgXstV = fjjWA4NIvfTYNl;
                        }
                        fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(-988423370);
                        objSgXstV2 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                            objSgXstV2 = new androidx.compose.ui.focus.LksRT6();
                            sFMiYaMK94T.z3luKc(objSgXstV2);
                        }
                        lksRT6 = (androidx.compose.ui.focus.LksRT6) objSgXstV2;
                        sFMiYaMK94T.uYRSwDm();
                        kph7zx6 = (androidx.compose.ui.platform.KPH7ZX6) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.mTWLV());
                        vVpVRy3 = (androidx.compose.ui.focus.VVpVRy) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.osx7Pl0E());
                        boolean z27 = z15;
                        jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0);
                        float f10 = 16;
                        z18 = z16;
                        w7Cnq5Osx7Pl0E = r11p5ikb.GU39Hcg.osx7Pl0E(fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(f10), fxz8mb.GU39Hcg.qLLw0g(0), fxz8mb.GU39Hcg.qLLw0g(f10));
                        sFMiYaMK94T.rJCQt16(-988410077);
                        objSgXstV3 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                            objSgXstV3 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(null, null, 2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV3);
                        }
                        fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(-988407878);
                        objSgXstV4 = sFMiYaMK94T.sgXstV();
                        if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                            objSgXstV4 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
                            sFMiYaMK94T.z3luKc(objSgXstV4);
                        }
                        fjjWA4N3 = (androidx.compose.runtime.FjjWA4N) objSgXstV4;
                        sFMiYaMK94T.uYRSwDm();
                        pGzD6265ELbhX59K = androidx.compose.foundation.lazy.AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
                        String strCeTXybVl = ceTXybVl(fjjWA4N2);
                        boolean zWtGiK9b = wtGiK9b(fjjWA4N);
                        sFMiYaMK94T.rJCQt16(-988394601);
                        boolean zMTWLV4 = sFMiYaMK94T.mTWLV(strCeTXybVl) | sFMiYaMK94T.mTWLV(list2) | sFMiYaMK94T.rtsRj(zWtGiK9b);
                        i26 = i12 & 112;
                        if (i26 == 32) {
                            z19 = true;
                        } else {
                            z19 = false;
                        }
                        z20 = zMTWLV4 | z19;
                        objSgXstV5 = sFMiYaMK94T.sgXstV();
                        if (z20 || objSgXstV5 == mY3jR.eszJ2B0a()) {
                            objSgXstV5 = Pp7Xv6vv.zPJpxWz(list2, ceTXybVl(fjjWA4N2), wtGiK9b(fjjWA4N), message);
                            sFMiYaMK94T.z3luKc(objSgXstV5);
                        }
                        list3 = (List) objSgXstV5;
                        sFMiYaMK94T.uYRSwDm();
                        Pp7Xv6vv.eLbhX59K(list3, function2ZDWsfFRp, sFMiYaMK94T, 0);
                        sFMiYaMK94T.rJCQt16(-988379225);
                        zMTWLV = sFMiYaMK94T.mTWLV(list2);
                        objSgXstV6 = sFMiYaMK94T.sgXstV();
                        if (zMTWLV || objSgXstV6 == mY3jR.eszJ2B0a()) {
                            if (list2 != null || (strJoinToString$default = CollectionsKt.joinToString$default(list2, "|", null, null, 0, null, new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Lx1jI
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return LksRT6.jdF33N((SuggestedTagModel) obj);
                                }
                            }, 30, null)) == null) {
                                strJoinToString$default = "";
                            }
                            objSgXstV6 = strJoinToString$default;
                            sFMiYaMK94T.z3luKc(objSgXstV6);
                        }
                        str2 = (String) objSgXstV6;
                        sFMiYaMK94T.uYRSwDm();
                        sFMiYaMK94T.rJCQt16(-988374125);
                        zMTWLV2 = sFMiYaMK94T.mTWLV(str2) | sFMiYaMK94T.mTWLV(pGzD6265ELbhX59K);
                        objSgXstV7 = sFMiYaMK94T.sgXstV();
                        if (zMTWLV2 || objSgXstV7 == mY3jR.eszJ2B0a()) {
                            objSgXstV7 = new MY3jR(str2, pGzD6265ELbhX59K, null);
                            sFMiYaMK94T.z3luKc(objSgXstV7);
                        }
                        sFMiYaMK94T.uYRSwDm();
                        androidx.compose.runtime.CWlPQz9u.dUI84(str2, (Function2) objSgXstV7, sFMiYaMK94T, 0);
                        androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
                        androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                        androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = n1vNRFSd.oZ7qYn();
                        androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                        androidx.compose.ui.JQAVH jqavh5 = jqavh3;
                        androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn, mY3jR2.qLLw0g(), sFMiYaMK94T, 0);
                        iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
                        androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn);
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
                        List list5 = list2;
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
                        function2AXYSYCVY = mY3jR3.aXYSYCVY();
                        if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                        }
                        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
                        i27 = 250;
                        androidx.compose.animation.HicDZW.zDWsfFRp(androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a, z27, null, androidx.compose.animation.Jg4Z0Io9.yxejkub(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), 0.0f, 2, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), mY3jR2.q1ORKN(), false, null, 12, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, null, 6, null), 0.0f, 2, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), mY3jR2.q1ORKN(), false, null, 12, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-2112445828, true, new AAnYcst(strAXYSYCVY), sFMiYaMK94T, 54), sFMiYaMK94T, ((i12 >> 3) & 112) | 1572870, 18);
                        sFMiYa2 = sFMiYaMK94T;
                        androidx.compose.ui.JQAVH jqavhETQUrp = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null);
                        androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd interfaceC0355N1vNRFSdMTWLV = n1vNRFSd.mTWLV(fxz8mb.GU39Hcg.qLLw0g(8), mY3jR2.dUI84());
                        androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i = mY3jR2.rjljd6i();
                        sFMiYa2.rJCQt16(585198429);
                        if ((3670016 & i12) == 1048576) {
                            z21 = true;
                        } else {
                            z21 = false;
                        }
                        boolean zANB31q = z21 | sFMiYa2.aNB31q(list3) | sFMiYa2.mTWLV(w7Cnq5Osx7Pl0E) | sFMiYa2.bsO5Vo(jUYRSwDm);
                        if (i26 == 32) {
                            z22 = true;
                        } else {
                            z22 = false;
                        }
                        zMTWLV3 = zANB31q | z22 | ((i12 & 7168) == 2048) | sFMiYa2.mTWLV(function1AXYSYCVY) | sFMiYa2.mTWLV(kph7zx6) | sFMiYa2.aNB31q(vVpVRy3) | sFMiYa2.mTWLV(function3ELbhX59K) | sFMiYa2.mTWLV(str) | sFMiYa2.mTWLV(function3EszJ2B0a);
                        objSgXstV8 = sFMiYa2.sgXstV();
                        if (!zMTWLV3 || objSgXstV8 == mY3jR.eszJ2B0a()) {
                            z23 = z17;
                            Function1 function1 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.VI3TfJlk
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return LksRT6.fk0tr(z23, list3, fjjWA4N3, fjjWA4N2, i27, w7Cnq5Osx7Pl0E, jUYRSwDm, message, fjjWA4N, z18, lksRT6, function1AXYSYCVY, kph7zx6, vVpVRy3, function3ELbhX59K, function3EszJ2B0a, str, (androidx.compose.foundation.lazy.LksRT6) obj);
                                }
                            };
                            sFMiYa2 = sFMiYa2;
                            sFMiYa2.z3luKc(function1);
                            objSgXstV8 = function1;
                        } else {
                            z23 = z17;
                        }
                        sFMiYa2.uYRSwDm();
                        androidx.compose.runtime.SFMiYa sFMiYa4 = sFMiYa2;
                        androidx.compose.foundation.lazy.AAnYcst.aXYSYCVY(jqavhETQUrp, pGzD6265ELbhX59K, null, false, interfaceC0355N1vNRFSdMTWLV, interfaceC0503RFQ3AA8Rjljd6i, null, false, (Function1) objSgXstV8, sFMiYa4, 221190, 204);
                        sFMiYa3 = sFMiYa4;
                        sFMiYa3.dUI84();
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                        z24 = z23;
                        z25 = z27;
                        vVpVRy4 = vVpVRy5;
                        z26 = z18;
                        jqavh4 = jqavh5;
                        list4 = list5;
                    } else {
                        sFMiYaMK94T.qLLw0g();
                        z25 = z10;
                        jqavh4 = jqavh2;
                        vVpVRy4 = vVpVRy2;
                        list4 = list2;
                        z24 = z14;
                        sFMiYa3 = sFMiYaMK94T;
                        z26 = z13;
                    }
                    oTtpwHNyeBEo = sFMiYa3.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Gyx10a
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return LksRT6.egsKh(jqavh4, message, z25, z26, list4, vVpVRy4, z24, callbacks, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i12 |= 24576;
                list2 = list;
                i17 = i11 & 32;
                if (i17 != 0) {
                    i12 |= 196608;
                    vVpVRy2 = vVpVRy;
                } else {
                    vVpVRy2 = vVpVRy;
                    if ((i10 & 196608) == 0) {
                        if (sFMiYaMK94T.mTWLV(vVpVRy2)) {
                            i18 = 131072;
                        } else {
                            i18 = 65536;
                        }
                        i12 |= i18;
                    }
                }
                i19 = i11 & 64;
                if (i19 != 0) {
                    i12 |= 1572864;
                    z14 = z12;
                } else {
                    z14 = z12;
                    if ((i10 & 1572864) == 0) {
                        if (sFMiYaMK94T.rtsRj(z14)) {
                            i20 = 1048576;
                        } else {
                            i20 = 524288;
                        }
                        i12 |= i20;
                    }
                }
                if ((i11 & 128) != 0) {
                    i12 |= 12582912;
                } else if ((i10 & 12582912) == 0) {
                    if (sFMiYaMK94T.mTWLV(callbacks)) {
                        i21 = 8388608;
                    } else {
                        i21 = 4194304;
                    }
                    i12 |= i21;
                }
                if ((4793491 & i12) == 4793490) {
                    if (i28 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i29 != 0) {
                        z15 = false;
                    } else {
                        z15 = z10;
                    }
                    if (i13 != 0) {
                        z16 = true;
                    } else {
                        z16 = z13;
                    }
                    if (i15 != 0) {
                        list2 = null;
                    }
                    if (i17 != 0) {
                        vVpVRy2 = p504qf.VVpVRy.TYPE_A_MESSAGE;
                    }
                    p504qf.VVpVRy vVpVRy6 = vVpVRy2;
                    if (i19 != 0) {
                        z17 = false;
                    } else {
                        z17 = z14;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1612217974, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.AddMessageComponent (AddMessageComponent.kt:82)");
                    }
                    function3ELbhX59K = callbacks.eLbhX59K();
                    function1AXYSYCVY = callbacks.aXYSYCVY();
                    function3EszJ2B0a = callbacks.eszJ2B0a();
                    Function2 function2ZDWsfFRp2 = callbacks.zDWsfFRp();
                    int[] iArr2 = HicDZW.eszJ2B0a;
                    i22 = iArr2[vVpVRy6.ordinal()];
                    if (i22 == 1) {
                        i23 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_add_a_note_cta;
                    } else {
                        if (i22 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        i23 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_type_a_message_cta;
                    }
                    str = "+ " + yse280u.JQAVH.aXYSYCVY(i23, sFMiYaMK94T, 0);
                    i24 = iArr2[vVpVRy6.ordinal()];
                    if (i24 == 1) {
                        i25 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_select_or_add_message;
                    } else {
                        if (i24 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        i25 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_select_or_type_message;
                    }
                    String strAXYSYCVY2 = yse280u.JQAVH.aXYSYCVY(i25, sFMiYaMK94T, 0);
                    sFMiYaMK94T.rJCQt16(-988425285);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl2 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                        sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl2);
                        objSgXstV = fjjWA4NIvfTYNl2;
                    }
                    fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-988423370);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = new androidx.compose.ui.focus.LksRT6();
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    lksRT6 = (androidx.compose.ui.focus.LksRT6) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    kph7zx6 = (androidx.compose.ui.platform.KPH7ZX6) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.mTWLV());
                    vVpVRy3 = (androidx.compose.ui.focus.VVpVRy) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.osx7Pl0E());
                    boolean z28 = z15;
                    jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0);
                    float f11 = 16;
                    z18 = z16;
                    w7Cnq5Osx7Pl0E = r11p5ikb.GU39Hcg.osx7Pl0E(fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(0), fxz8mb.GU39Hcg.qLLw0g(f11));
                    sFMiYaMK94T.rJCQt16(-988410077);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                        objSgXstV3 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(null, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-988407878);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                        objSgXstV4 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    fjjWA4N3 = (androidx.compose.runtime.FjjWA4N) objSgXstV4;
                    sFMiYaMK94T.uYRSwDm();
                    pGzD6265ELbhX59K = androidx.compose.foundation.lazy.AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
                    String strCeTXybVl2 = ceTXybVl(fjjWA4N2);
                    boolean zWtGiK9b2 = wtGiK9b(fjjWA4N);
                    sFMiYaMK94T.rJCQt16(-988394601);
                    boolean zMTWLV5 = sFMiYaMK94T.mTWLV(strCeTXybVl2) | sFMiYaMK94T.mTWLV(list2) | sFMiYaMK94T.rtsRj(zWtGiK9b2);
                    i26 = i12 & 112;
                    if (i26 == 32) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    z20 = zMTWLV5 | z19;
                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (z20) {
                        objSgXstV5 = Pp7Xv6vv.zPJpxWz(list2, ceTXybVl(fjjWA4N2), wtGiK9b(fjjWA4N), message);
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    } else {
                        objSgXstV5 = Pp7Xv6vv.zPJpxWz(list2, ceTXybVl(fjjWA4N2), wtGiK9b(fjjWA4N), message);
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    list3 = (List) objSgXstV5;
                    sFMiYaMK94T.uYRSwDm();
                    Pp7Xv6vv.eLbhX59K(list3, function2ZDWsfFRp2, sFMiYaMK94T, 0);
                    sFMiYaMK94T.rJCQt16(-988379225);
                    zMTWLV = sFMiYaMK94T.mTWLV(list2);
                    objSgXstV6 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV) {
                        if (list2 != null) {
                            strJoinToString$default = "";
                        } else {
                            strJoinToString$default = "";
                        }
                        objSgXstV6 = strJoinToString$default;
                        sFMiYaMK94T.z3luKc(objSgXstV6);
                    } else {
                        if (list2 != null) {
                            strJoinToString$default = "";
                        } else {
                            strJoinToString$default = "";
                        }
                        objSgXstV6 = strJoinToString$default;
                        sFMiYaMK94T.z3luKc(objSgXstV6);
                    }
                    str2 = (String) objSgXstV6;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-988374125);
                    zMTWLV2 = sFMiYaMK94T.mTWLV(str2) | sFMiYaMK94T.mTWLV(pGzD6265ELbhX59K);
                    objSgXstV7 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV2) {
                        objSgXstV7 = new MY3jR(str2, pGzD6265ELbhX59K, null);
                        sFMiYaMK94T.z3luKc(objSgXstV7);
                    } else {
                        objSgXstV7 = new MY3jR(str2, pGzD6265ELbhX59K, null);
                        sFMiYaMK94T.z3luKc(objSgXstV7);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.dUI84(str2, (Function2) objSgXstV7, sFMiYaMK94T, 0);
                    androidx.compose.ui.JQAVH jqavhOZ7qYn2 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
                    androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd2 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                    androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn2 = n1vNRFSd2.oZ7qYn();
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR4 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavh6 = jqavh3;
                    androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn2, mY3jR4.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn2);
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
                    List list6 = list2;
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a2, mY3jR5.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp2, mY3jR5.dUI84());
                    function2AXYSYCVY = mY3jR5.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E2, mY3jR5.osx7Pl0E());
                    i27 = 250;
                    androidx.compose.animation.HicDZW.zDWsfFRp(androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a, z28, null, androidx.compose.animation.Jg4Z0Io9.yxejkub(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), 0.0f, 2, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), mY3jR4.q1ORKN(), false, null, 12, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, null, 6, null), 0.0f, 2, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), mY3jR4.q1ORKN(), false, null, 12, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-2112445828, true, new AAnYcst(strAXYSYCVY2), sFMiYaMK94T, 54), sFMiYaMK94T, ((i12 >> 3) & 112) | 1572870, 18);
                    sFMiYa2 = sFMiYaMK94T;
                    androidx.compose.ui.JQAVH jqavhETQUrp2 = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null);
                    androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd interfaceC0355N1vNRFSdMTWLV2 = n1vNRFSd2.mTWLV(fxz8mb.GU39Hcg.qLLw0g(8), mY3jR4.dUI84());
                    androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i2 = mY3jR4.rjljd6i();
                    sFMiYa2.rJCQt16(585198429);
                    if ((3670016 & i12) == 1048576) {
                        z21 = true;
                    } else {
                        z21 = false;
                    }
                    boolean zANB31q2 = z21 | sFMiYa2.aNB31q(list3) | sFMiYa2.mTWLV(w7Cnq5Osx7Pl0E) | sFMiYa2.bsO5Vo(jUYRSwDm);
                    if (i26 == 32) {
                        z22 = true;
                    } else {
                        z22 = false;
                    }
                    zMTWLV3 = zANB31q2 | z22 | ((i12 & 7168) == 2048) | sFMiYa2.mTWLV(function1AXYSYCVY) | sFMiYa2.mTWLV(kph7zx6) | sFMiYa2.aNB31q(vVpVRy3) | sFMiYa2.mTWLV(function3ELbhX59K) | sFMiYa2.mTWLV(str) | sFMiYa2.mTWLV(function3EszJ2B0a);
                    objSgXstV8 = sFMiYa2.sgXstV();
                    if (zMTWLV3) {
                        z23 = z17;
                        Function1 function2 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.VI3TfJlk
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return LksRT6.fk0tr(z23, list3, fjjWA4N3, fjjWA4N2, i27, w7Cnq5Osx7Pl0E, jUYRSwDm, message, fjjWA4N, z18, lksRT6, function1AXYSYCVY, kph7zx6, vVpVRy3, function3ELbhX59K, function3EszJ2B0a, str, (androidx.compose.foundation.lazy.LksRT6) obj);
                            }
                        };
                        sFMiYa2 = sFMiYa2;
                        sFMiYa2.z3luKc(function2);
                        objSgXstV8 = function2;
                    } else {
                        z23 = z17;
                        Function1 function3 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.VI3TfJlk
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return LksRT6.fk0tr(z23, list3, fjjWA4N3, fjjWA4N2, i27, w7Cnq5Osx7Pl0E, jUYRSwDm, message, fjjWA4N, z18, lksRT6, function1AXYSYCVY, kph7zx6, vVpVRy3, function3ELbhX59K, function3EszJ2B0a, str, (androidx.compose.foundation.lazy.LksRT6) obj);
                            }
                        };
                        sFMiYa2 = sFMiYa2;
                        sFMiYa2.z3luKc(function3);
                        objSgXstV8 = function3;
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.runtime.SFMiYa sFMiYa5 = sFMiYa2;
                    androidx.compose.foundation.lazy.AAnYcst.aXYSYCVY(jqavhETQUrp2, pGzD6265ELbhX59K, null, false, interfaceC0355N1vNRFSdMTWLV2, interfaceC0503RFQ3AA8Rjljd6i2, null, false, (Function1) objSgXstV8, sFMiYa5, 221190, 204);
                    sFMiYa3 = sFMiYa5;
                    sFMiYa3.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    z24 = z23;
                    z25 = z28;
                    vVpVRy4 = vVpVRy6;
                    z26 = z18;
                    jqavh4 = jqavh6;
                    list4 = list6;
                } else {
                    if (i28 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i29 != 0) {
                        z15 = false;
                    } else {
                        z15 = z10;
                    }
                    if (i13 != 0) {
                        z16 = true;
                    } else {
                        z16 = z13;
                    }
                    if (i15 != 0) {
                        list2 = null;
                    }
                    if (i17 != 0) {
                        vVpVRy2 = p504qf.VVpVRy.TYPE_A_MESSAGE;
                    }
                    p504qf.VVpVRy vVpVRy7 = vVpVRy2;
                    if (i19 != 0) {
                        z17 = false;
                    } else {
                        z17 = z14;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1612217974, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.AddMessageComponent (AddMessageComponent.kt:82)");
                    }
                    function3ELbhX59K = callbacks.eLbhX59K();
                    function1AXYSYCVY = callbacks.aXYSYCVY();
                    function3EszJ2B0a = callbacks.eszJ2B0a();
                    Function2 function2ZDWsfFRp3 = callbacks.zDWsfFRp();
                    int[] iArr3 = HicDZW.eszJ2B0a;
                    i22 = iArr3[vVpVRy7.ordinal()];
                    if (i22 == 1) {
                        i23 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_add_a_note_cta;
                    } else {
                        if (i22 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        i23 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_type_a_message_cta;
                    }
                    str = "+ " + yse280u.JQAVH.aXYSYCVY(i23, sFMiYaMK94T, 0);
                    i24 = iArr3[vVpVRy7.ordinal()];
                    if (i24 == 1) {
                        i25 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_select_or_add_message;
                    } else {
                        if (i24 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        i25 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_select_or_type_message;
                    }
                    String strAXYSYCVY3 = yse280u.JQAVH.aXYSYCVY(i25, sFMiYaMK94T, 0);
                    sFMiYaMK94T.rJCQt16(-988425285);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl3 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                        sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl3);
                        objSgXstV = fjjWA4NIvfTYNl3;
                    }
                    fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-988423370);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = new androidx.compose.ui.focus.LksRT6();
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    lksRT6 = (androidx.compose.ui.focus.LksRT6) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    kph7zx6 = (androidx.compose.ui.platform.KPH7ZX6) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.mTWLV());
                    vVpVRy3 = (androidx.compose.ui.focus.VVpVRy) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.osx7Pl0E());
                    boolean z29 = z15;
                    jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0);
                    float f12 = 16;
                    z18 = z16;
                    w7Cnq5Osx7Pl0E = r11p5ikb.GU39Hcg.osx7Pl0E(fxz8mb.GU39Hcg.qLLw0g(f12), fxz8mb.GU39Hcg.qLLw0g(f12), fxz8mb.GU39Hcg.qLLw0g(0), fxz8mb.GU39Hcg.qLLw0g(f12));
                    sFMiYaMK94T.rJCQt16(-988410077);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                        objSgXstV3 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(null, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-988407878);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                        objSgXstV4 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    fjjWA4N3 = (androidx.compose.runtime.FjjWA4N) objSgXstV4;
                    sFMiYaMK94T.uYRSwDm();
                    pGzD6265ELbhX59K = androidx.compose.foundation.lazy.AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
                    String strCeTXybVl3 = ceTXybVl(fjjWA4N2);
                    boolean zWtGiK9b3 = wtGiK9b(fjjWA4N);
                    sFMiYaMK94T.rJCQt16(-988394601);
                    boolean zMTWLV6 = sFMiYaMK94T.mTWLV(strCeTXybVl3) | sFMiYaMK94T.mTWLV(list2) | sFMiYaMK94T.rtsRj(zWtGiK9b3);
                    i26 = i12 & 112;
                    if (i26 == 32) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    z20 = zMTWLV6 | z19;
                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (z20) {
                        objSgXstV5 = Pp7Xv6vv.zPJpxWz(list2, ceTXybVl(fjjWA4N2), wtGiK9b(fjjWA4N), message);
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    } else {
                        objSgXstV5 = Pp7Xv6vv.zPJpxWz(list2, ceTXybVl(fjjWA4N2), wtGiK9b(fjjWA4N), message);
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    list3 = (List) objSgXstV5;
                    sFMiYaMK94T.uYRSwDm();
                    Pp7Xv6vv.eLbhX59K(list3, function2ZDWsfFRp3, sFMiYaMK94T, 0);
                    sFMiYaMK94T.rJCQt16(-988379225);
                    zMTWLV = sFMiYaMK94T.mTWLV(list2);
                    objSgXstV6 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV) {
                        if (list2 != null) {
                            strJoinToString$default = "";
                        } else {
                            strJoinToString$default = "";
                        }
                        objSgXstV6 = strJoinToString$default;
                        sFMiYaMK94T.z3luKc(objSgXstV6);
                    } else {
                        if (list2 != null) {
                            strJoinToString$default = "";
                        } else {
                            strJoinToString$default = "";
                        }
                        objSgXstV6 = strJoinToString$default;
                        sFMiYaMK94T.z3luKc(objSgXstV6);
                    }
                    str2 = (String) objSgXstV6;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-988374125);
                    zMTWLV2 = sFMiYaMK94T.mTWLV(str2) | sFMiYaMK94T.mTWLV(pGzD6265ELbhX59K);
                    objSgXstV7 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV2) {
                        objSgXstV7 = new MY3jR(str2, pGzD6265ELbhX59K, null);
                        sFMiYaMK94T.z3luKc(objSgXstV7);
                    } else {
                        objSgXstV7 = new MY3jR(str2, pGzD6265ELbhX59K, null);
                        sFMiYaMK94T.z3luKc(objSgXstV7);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.dUI84(str2, (Function2) objSgXstV7, sFMiYaMK94T, 0);
                    androidx.compose.ui.JQAVH jqavhOZ7qYn3 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
                    androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd3 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                    androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn3 = n1vNRFSd3.oZ7qYn();
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR6 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavh7 = jqavh3;
                    androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn3, mY3jR6.qLLw0g(), sFMiYaMK94T, 0);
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
                    sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    List list7 = list2;
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a3, mY3jR7.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp3, mY3jR7.dUI84());
                    function2AXYSYCVY = mY3jR7.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E3, mY3jR7.osx7Pl0E());
                    i27 = 250;
                    androidx.compose.animation.HicDZW.zDWsfFRp(androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a, z29, null, androidx.compose.animation.Jg4Z0Io9.yxejkub(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), 0.0f, 2, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), mY3jR6.q1ORKN(), false, null, 12, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, null, 6, null), 0.0f, 2, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), mY3jR6.q1ORKN(), false, null, 12, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-2112445828, true, new AAnYcst(strAXYSYCVY3), sFMiYaMK94T, 54), sFMiYaMK94T, ((i12 >> 3) & 112) | 1572870, 18);
                    sFMiYa2 = sFMiYaMK94T;
                    androidx.compose.ui.JQAVH jqavhETQUrp3 = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null);
                    androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd interfaceC0355N1vNRFSdMTWLV3 = n1vNRFSd3.mTWLV(fxz8mb.GU39Hcg.qLLw0g(8), mY3jR6.dUI84());
                    androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i3 = mY3jR6.rjljd6i();
                    sFMiYa2.rJCQt16(585198429);
                    if ((3670016 & i12) == 1048576) {
                        z21 = true;
                    } else {
                        z21 = false;
                    }
                    boolean zANB31q3 = z21 | sFMiYa2.aNB31q(list3) | sFMiYa2.mTWLV(w7Cnq5Osx7Pl0E) | sFMiYa2.bsO5Vo(jUYRSwDm);
                    if (i26 == 32) {
                        z22 = true;
                    } else {
                        z22 = false;
                    }
                    zMTWLV3 = zANB31q3 | z22 | ((i12 & 7168) == 2048) | sFMiYa2.mTWLV(function1AXYSYCVY) | sFMiYa2.mTWLV(kph7zx6) | sFMiYa2.aNB31q(vVpVRy3) | sFMiYa2.mTWLV(function3ELbhX59K) | sFMiYa2.mTWLV(str) | sFMiYa2.mTWLV(function3EszJ2B0a);
                    objSgXstV8 = sFMiYa2.sgXstV();
                    if (zMTWLV3) {
                        z23 = z17;
                        Function1 function4 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.VI3TfJlk
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return LksRT6.fk0tr(z23, list3, fjjWA4N3, fjjWA4N2, i27, w7Cnq5Osx7Pl0E, jUYRSwDm, message, fjjWA4N, z18, lksRT6, function1AXYSYCVY, kph7zx6, vVpVRy3, function3ELbhX59K, function3EszJ2B0a, str, (androidx.compose.foundation.lazy.LksRT6) obj);
                            }
                        };
                        sFMiYa2 = sFMiYa2;
                        sFMiYa2.z3luKc(function4);
                        objSgXstV8 = function4;
                    } else {
                        z23 = z17;
                        Function1 function5 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.VI3TfJlk
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return LksRT6.fk0tr(z23, list3, fjjWA4N3, fjjWA4N2, i27, w7Cnq5Osx7Pl0E, jUYRSwDm, message, fjjWA4N, z18, lksRT6, function1AXYSYCVY, kph7zx6, vVpVRy3, function3ELbhX59K, function3EszJ2B0a, str, (androidx.compose.foundation.lazy.LksRT6) obj);
                            }
                        };
                        sFMiYa2 = sFMiYa2;
                        sFMiYa2.z3luKc(function5);
                        objSgXstV8 = function5;
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.runtime.SFMiYa sFMiYa6 = sFMiYa2;
                    androidx.compose.foundation.lazy.AAnYcst.aXYSYCVY(jqavhETQUrp3, pGzD6265ELbhX59K, null, false, interfaceC0355N1vNRFSdMTWLV3, interfaceC0503RFQ3AA8Rjljd6i3, null, false, (Function1) objSgXstV8, sFMiYa6, 221190, 204);
                    sFMiYa3 = sFMiYa6;
                    sFMiYa3.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    z24 = z23;
                    z25 = z29;
                    vVpVRy4 = vVpVRy7;
                    z26 = z18;
                    jqavh4 = jqavh7;
                    list4 = list7;
                }
                oTtpwHNyeBEo = sFMiYa3.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Gyx10a
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return LksRT6.egsKh(jqavh4, message, z25, z26, list4, vVpVRy4, z24, callbacks, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 3072;
            z13 = z11;
            i15 = i11 & 16;
            if (i15 != 0) {
                if ((i10 & 24576) == 0) {
                    list2 = list;
                    if (sFMiYaMK94T.aNB31q(list2)) {
                        i16 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i16 = 8192;
                    }
                    i12 |= i16;
                }
                i17 = i11 & 32;
                if (i17 != 0) {
                    i12 |= 196608;
                    vVpVRy2 = vVpVRy;
                } else {
                    vVpVRy2 = vVpVRy;
                    if ((i10 & 196608) == 0) {
                        if (sFMiYaMK94T.mTWLV(vVpVRy2)) {
                            i18 = 131072;
                        } else {
                            i18 = 65536;
                        }
                        i12 |= i18;
                    }
                }
                i19 = i11 & 64;
                if (i19 != 0) {
                    i12 |= 1572864;
                    z14 = z12;
                } else {
                    z14 = z12;
                    if ((i10 & 1572864) == 0) {
                        if (sFMiYaMK94T.rtsRj(z14)) {
                            i20 = 1048576;
                        } else {
                            i20 = 524288;
                        }
                        i12 |= i20;
                    }
                }
                if ((i11 & 128) != 0) {
                    i12 |= 12582912;
                } else if ((i10 & 12582912) == 0) {
                    if (sFMiYaMK94T.mTWLV(callbacks)) {
                        i21 = 8388608;
                    } else {
                        i21 = 4194304;
                    }
                    i12 |= i21;
                }
                if ((4793491 & i12) == 4793490) {
                    if (i28 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i29 != 0) {
                        z15 = false;
                    } else {
                        z15 = z10;
                    }
                    if (i13 != 0) {
                        z16 = true;
                    } else {
                        z16 = z13;
                    }
                    if (i15 != 0) {
                        list2 = null;
                    }
                    if (i17 != 0) {
                        vVpVRy2 = p504qf.VVpVRy.TYPE_A_MESSAGE;
                    }
                    p504qf.VVpVRy vVpVRy8 = vVpVRy2;
                    if (i19 != 0) {
                        z17 = false;
                    } else {
                        z17 = z14;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1612217974, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.AddMessageComponent (AddMessageComponent.kt:82)");
                    }
                    function3ELbhX59K = callbacks.eLbhX59K();
                    function1AXYSYCVY = callbacks.aXYSYCVY();
                    function3EszJ2B0a = callbacks.eszJ2B0a();
                    Function2 function2ZDWsfFRp4 = callbacks.zDWsfFRp();
                    int[] iArr4 = HicDZW.eszJ2B0a;
                    i22 = iArr4[vVpVRy8.ordinal()];
                    if (i22 == 1) {
                        i23 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_add_a_note_cta;
                    } else {
                        if (i22 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        i23 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_type_a_message_cta;
                    }
                    str = "+ " + yse280u.JQAVH.aXYSYCVY(i23, sFMiYaMK94T, 0);
                    i24 = iArr4[vVpVRy8.ordinal()];
                    if (i24 == 1) {
                        i25 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_select_or_add_message;
                    } else {
                        if (i24 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        i25 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_select_or_type_message;
                    }
                    String strAXYSYCVY4 = yse280u.JQAVH.aXYSYCVY(i25, sFMiYaMK94T, 0);
                    sFMiYaMK94T.rJCQt16(-988425285);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl4 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                        sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl4);
                        objSgXstV = fjjWA4NIvfTYNl4;
                    }
                    fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-988423370);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = new androidx.compose.ui.focus.LksRT6();
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    lksRT6 = (androidx.compose.ui.focus.LksRT6) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    kph7zx6 = (androidx.compose.ui.platform.KPH7ZX6) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.mTWLV());
                    vVpVRy3 = (androidx.compose.ui.focus.VVpVRy) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.osx7Pl0E());
                    boolean z210 = z15;
                    jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0);
                    float f13 = 16;
                    z18 = z16;
                    w7Cnq5Osx7Pl0E = r11p5ikb.GU39Hcg.osx7Pl0E(fxz8mb.GU39Hcg.qLLw0g(f13), fxz8mb.GU39Hcg.qLLw0g(f13), fxz8mb.GU39Hcg.qLLw0g(0), fxz8mb.GU39Hcg.qLLw0g(f13));
                    sFMiYaMK94T.rJCQt16(-988410077);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                        objSgXstV3 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(null, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-988407878);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                        objSgXstV4 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    fjjWA4N3 = (androidx.compose.runtime.FjjWA4N) objSgXstV4;
                    sFMiYaMK94T.uYRSwDm();
                    pGzD6265ELbhX59K = androidx.compose.foundation.lazy.AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
                    String strCeTXybVl4 = ceTXybVl(fjjWA4N2);
                    boolean zWtGiK9b4 = wtGiK9b(fjjWA4N);
                    sFMiYaMK94T.rJCQt16(-988394601);
                    boolean zMTWLV7 = sFMiYaMK94T.mTWLV(strCeTXybVl4) | sFMiYaMK94T.mTWLV(list2) | sFMiYaMK94T.rtsRj(zWtGiK9b4);
                    i26 = i12 & 112;
                    if (i26 == 32) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    z20 = zMTWLV7 | z19;
                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (z20) {
                        objSgXstV5 = Pp7Xv6vv.zPJpxWz(list2, ceTXybVl(fjjWA4N2), wtGiK9b(fjjWA4N), message);
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    } else {
                        objSgXstV5 = Pp7Xv6vv.zPJpxWz(list2, ceTXybVl(fjjWA4N2), wtGiK9b(fjjWA4N), message);
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    list3 = (List) objSgXstV5;
                    sFMiYaMK94T.uYRSwDm();
                    Pp7Xv6vv.eLbhX59K(list3, function2ZDWsfFRp4, sFMiYaMK94T, 0);
                    sFMiYaMK94T.rJCQt16(-988379225);
                    zMTWLV = sFMiYaMK94T.mTWLV(list2);
                    objSgXstV6 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV) {
                        if (list2 != null) {
                            strJoinToString$default = "";
                        } else {
                            strJoinToString$default = "";
                        }
                        objSgXstV6 = strJoinToString$default;
                        sFMiYaMK94T.z3luKc(objSgXstV6);
                    } else {
                        if (list2 != null) {
                            strJoinToString$default = "";
                        } else {
                            strJoinToString$default = "";
                        }
                        objSgXstV6 = strJoinToString$default;
                        sFMiYaMK94T.z3luKc(objSgXstV6);
                    }
                    str2 = (String) objSgXstV6;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-988374125);
                    zMTWLV2 = sFMiYaMK94T.mTWLV(str2) | sFMiYaMK94T.mTWLV(pGzD6265ELbhX59K);
                    objSgXstV7 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV2) {
                        objSgXstV7 = new MY3jR(str2, pGzD6265ELbhX59K, null);
                        sFMiYaMK94T.z3luKc(objSgXstV7);
                    } else {
                        objSgXstV7 = new MY3jR(str2, pGzD6265ELbhX59K, null);
                        sFMiYaMK94T.z3luKc(objSgXstV7);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.dUI84(str2, (Function2) objSgXstV7, sFMiYaMK94T, 0);
                    androidx.compose.ui.JQAVH jqavhOZ7qYn4 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
                    androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd4 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                    androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn4 = n1vNRFSd4.oZ7qYn();
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR8 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavh8 = jqavh3;
                    androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a4 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn4, mY3jR8.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn4);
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
                    sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    List list8 = list2;
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a4, mY3jR9.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp4, mY3jR9.dUI84());
                    function2AXYSYCVY = mY3jR9.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E4, mY3jR9.osx7Pl0E());
                    i27 = 250;
                    androidx.compose.animation.HicDZW.zDWsfFRp(androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a, z210, null, androidx.compose.animation.Jg4Z0Io9.yxejkub(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), 0.0f, 2, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), mY3jR8.q1ORKN(), false, null, 12, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, null, 6, null), 0.0f, 2, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), mY3jR8.q1ORKN(), false, null, 12, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-2112445828, true, new AAnYcst(strAXYSYCVY4), sFMiYaMK94T, 54), sFMiYaMK94T, ((i12 >> 3) & 112) | 1572870, 18);
                    sFMiYa2 = sFMiYaMK94T;
                    androidx.compose.ui.JQAVH jqavhETQUrp4 = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null);
                    androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd interfaceC0355N1vNRFSdMTWLV4 = n1vNRFSd4.mTWLV(fxz8mb.GU39Hcg.qLLw0g(8), mY3jR8.dUI84());
                    androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i4 = mY3jR8.rjljd6i();
                    sFMiYa2.rJCQt16(585198429);
                    if ((3670016 & i12) == 1048576) {
                        z21 = true;
                    } else {
                        z21 = false;
                    }
                    boolean zANB31q4 = z21 | sFMiYa2.aNB31q(list3) | sFMiYa2.mTWLV(w7Cnq5Osx7Pl0E) | sFMiYa2.bsO5Vo(jUYRSwDm);
                    if (i26 == 32) {
                        z22 = true;
                    } else {
                        z22 = false;
                    }
                    zMTWLV3 = zANB31q4 | z22 | ((i12 & 7168) == 2048) | sFMiYa2.mTWLV(function1AXYSYCVY) | sFMiYa2.mTWLV(kph7zx6) | sFMiYa2.aNB31q(vVpVRy3) | sFMiYa2.mTWLV(function3ELbhX59K) | sFMiYa2.mTWLV(str) | sFMiYa2.mTWLV(function3EszJ2B0a);
                    objSgXstV8 = sFMiYa2.sgXstV();
                    if (zMTWLV3) {
                        z23 = z17;
                        Function1 function6 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.VI3TfJlk
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return LksRT6.fk0tr(z23, list3, fjjWA4N3, fjjWA4N2, i27, w7Cnq5Osx7Pl0E, jUYRSwDm, message, fjjWA4N, z18, lksRT6, function1AXYSYCVY, kph7zx6, vVpVRy3, function3ELbhX59K, function3EszJ2B0a, str, (androidx.compose.foundation.lazy.LksRT6) obj);
                            }
                        };
                        sFMiYa2 = sFMiYa2;
                        sFMiYa2.z3luKc(function6);
                        objSgXstV8 = function6;
                    } else {
                        z23 = z17;
                        Function1 function7 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.VI3TfJlk
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return LksRT6.fk0tr(z23, list3, fjjWA4N3, fjjWA4N2, i27, w7Cnq5Osx7Pl0E, jUYRSwDm, message, fjjWA4N, z18, lksRT6, function1AXYSYCVY, kph7zx6, vVpVRy3, function3ELbhX59K, function3EszJ2B0a, str, (androidx.compose.foundation.lazy.LksRT6) obj);
                            }
                        };
                        sFMiYa2 = sFMiYa2;
                        sFMiYa2.z3luKc(function7);
                        objSgXstV8 = function7;
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.runtime.SFMiYa sFMiYa7 = sFMiYa2;
                    androidx.compose.foundation.lazy.AAnYcst.aXYSYCVY(jqavhETQUrp4, pGzD6265ELbhX59K, null, false, interfaceC0355N1vNRFSdMTWLV4, interfaceC0503RFQ3AA8Rjljd6i4, null, false, (Function1) objSgXstV8, sFMiYa7, 221190, 204);
                    sFMiYa3 = sFMiYa7;
                    sFMiYa3.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    z24 = z23;
                    z25 = z210;
                    vVpVRy4 = vVpVRy8;
                    z26 = z18;
                    jqavh4 = jqavh8;
                    list4 = list8;
                } else {
                    if (i28 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i29 != 0) {
                        z15 = false;
                    } else {
                        z15 = z10;
                    }
                    if (i13 != 0) {
                        z16 = true;
                    } else {
                        z16 = z13;
                    }
                    if (i15 != 0) {
                        list2 = null;
                    }
                    if (i17 != 0) {
                        vVpVRy2 = p504qf.VVpVRy.TYPE_A_MESSAGE;
                    }
                    p504qf.VVpVRy vVpVRy9 = vVpVRy2;
                    if (i19 != 0) {
                        z17 = false;
                    } else {
                        z17 = z14;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1612217974, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.AddMessageComponent (AddMessageComponent.kt:82)");
                    }
                    function3ELbhX59K = callbacks.eLbhX59K();
                    function1AXYSYCVY = callbacks.aXYSYCVY();
                    function3EszJ2B0a = callbacks.eszJ2B0a();
                    Function2 function2ZDWsfFRp5 = callbacks.zDWsfFRp();
                    int[] iArr5 = HicDZW.eszJ2B0a;
                    i22 = iArr5[vVpVRy9.ordinal()];
                    if (i22 == 1) {
                        i23 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_add_a_note_cta;
                    } else {
                        if (i22 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        i23 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_type_a_message_cta;
                    }
                    str = "+ " + yse280u.JQAVH.aXYSYCVY(i23, sFMiYaMK94T, 0);
                    i24 = iArr5[vVpVRy9.ordinal()];
                    if (i24 == 1) {
                        i25 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_select_or_add_message;
                    } else {
                        if (i24 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        i25 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_select_or_type_message;
                    }
                    String strAXYSYCVY5 = yse280u.JQAVH.aXYSYCVY(i25, sFMiYaMK94T, 0);
                    sFMiYaMK94T.rJCQt16(-988425285);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl5 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                        sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl5);
                        objSgXstV = fjjWA4NIvfTYNl5;
                    }
                    fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-988423370);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = new androidx.compose.ui.focus.LksRT6();
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    lksRT6 = (androidx.compose.ui.focus.LksRT6) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    kph7zx6 = (androidx.compose.ui.platform.KPH7ZX6) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.mTWLV());
                    vVpVRy3 = (androidx.compose.ui.focus.VVpVRy) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.osx7Pl0E());
                    boolean z211 = z15;
                    jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0);
                    float f14 = 16;
                    z18 = z16;
                    w7Cnq5Osx7Pl0E = r11p5ikb.GU39Hcg.osx7Pl0E(fxz8mb.GU39Hcg.qLLw0g(f14), fxz8mb.GU39Hcg.qLLw0g(f14), fxz8mb.GU39Hcg.qLLw0g(0), fxz8mb.GU39Hcg.qLLw0g(f14));
                    sFMiYaMK94T.rJCQt16(-988410077);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                        objSgXstV3 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(null, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-988407878);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                        objSgXstV4 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    fjjWA4N3 = (androidx.compose.runtime.FjjWA4N) objSgXstV4;
                    sFMiYaMK94T.uYRSwDm();
                    pGzD6265ELbhX59K = androidx.compose.foundation.lazy.AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
                    String strCeTXybVl5 = ceTXybVl(fjjWA4N2);
                    boolean zWtGiK9b5 = wtGiK9b(fjjWA4N);
                    sFMiYaMK94T.rJCQt16(-988394601);
                    boolean zMTWLV8 = sFMiYaMK94T.mTWLV(strCeTXybVl5) | sFMiYaMK94T.mTWLV(list2) | sFMiYaMK94T.rtsRj(zWtGiK9b5);
                    i26 = i12 & 112;
                    if (i26 == 32) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    z20 = zMTWLV8 | z19;
                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (z20) {
                        objSgXstV5 = Pp7Xv6vv.zPJpxWz(list2, ceTXybVl(fjjWA4N2), wtGiK9b(fjjWA4N), message);
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    } else {
                        objSgXstV5 = Pp7Xv6vv.zPJpxWz(list2, ceTXybVl(fjjWA4N2), wtGiK9b(fjjWA4N), message);
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    list3 = (List) objSgXstV5;
                    sFMiYaMK94T.uYRSwDm();
                    Pp7Xv6vv.eLbhX59K(list3, function2ZDWsfFRp5, sFMiYaMK94T, 0);
                    sFMiYaMK94T.rJCQt16(-988379225);
                    zMTWLV = sFMiYaMK94T.mTWLV(list2);
                    objSgXstV6 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV) {
                        if (list2 != null) {
                            strJoinToString$default = "";
                        } else {
                            strJoinToString$default = "";
                        }
                        objSgXstV6 = strJoinToString$default;
                        sFMiYaMK94T.z3luKc(objSgXstV6);
                    } else {
                        if (list2 != null) {
                            strJoinToString$default = "";
                        } else {
                            strJoinToString$default = "";
                        }
                        objSgXstV6 = strJoinToString$default;
                        sFMiYaMK94T.z3luKc(objSgXstV6);
                    }
                    str2 = (String) objSgXstV6;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-988374125);
                    zMTWLV2 = sFMiYaMK94T.mTWLV(str2) | sFMiYaMK94T.mTWLV(pGzD6265ELbhX59K);
                    objSgXstV7 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV2) {
                        objSgXstV7 = new MY3jR(str2, pGzD6265ELbhX59K, null);
                        sFMiYaMK94T.z3luKc(objSgXstV7);
                    } else {
                        objSgXstV7 = new MY3jR(str2, pGzD6265ELbhX59K, null);
                        sFMiYaMK94T.z3luKc(objSgXstV7);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.dUI84(str2, (Function2) objSgXstV7, sFMiYaMK94T, 0);
                    androidx.compose.ui.JQAVH jqavhOZ7qYn5 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
                    androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd5 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                    androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn5 = n1vNRFSd5.oZ7qYn();
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR10 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavh9 = jqavh3;
                    androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a5 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn5, mY3jR10.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn5);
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
                    sFMiYaEszJ2B0a = androidx.compose.runtime.WEiZIW.eszJ2B0a(sFMiYaMK94T);
                    List list9 = list2;
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a5, mY3jR11.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp5, mY3jR11.dUI84());
                    function2AXYSYCVY = mY3jR11.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E5, mY3jR11.osx7Pl0E());
                    i27 = 250;
                    androidx.compose.animation.HicDZW.zDWsfFRp(androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a, z211, null, androidx.compose.animation.Jg4Z0Io9.yxejkub(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), 0.0f, 2, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), mY3jR10.q1ORKN(), false, null, 12, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, null, 6, null), 0.0f, 2, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), mY3jR10.q1ORKN(), false, null, 12, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-2112445828, true, new AAnYcst(strAXYSYCVY5), sFMiYaMK94T, 54), sFMiYaMK94T, ((i12 >> 3) & 112) | 1572870, 18);
                    sFMiYa2 = sFMiYaMK94T;
                    androidx.compose.ui.JQAVH jqavhETQUrp5 = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null);
                    androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd interfaceC0355N1vNRFSdMTWLV5 = n1vNRFSd5.mTWLV(fxz8mb.GU39Hcg.qLLw0g(8), mY3jR10.dUI84());
                    androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i5 = mY3jR10.rjljd6i();
                    sFMiYa2.rJCQt16(585198429);
                    if ((3670016 & i12) == 1048576) {
                        z21 = true;
                    } else {
                        z21 = false;
                    }
                    boolean zANB31q5 = z21 | sFMiYa2.aNB31q(list3) | sFMiYa2.mTWLV(w7Cnq5Osx7Pl0E) | sFMiYa2.bsO5Vo(jUYRSwDm);
                    if (i26 == 32) {
                        z22 = true;
                    } else {
                        z22 = false;
                    }
                    zMTWLV3 = zANB31q5 | z22 | ((i12 & 7168) == 2048) | sFMiYa2.mTWLV(function1AXYSYCVY) | sFMiYa2.mTWLV(kph7zx6) | sFMiYa2.aNB31q(vVpVRy3) | sFMiYa2.mTWLV(function3ELbhX59K) | sFMiYa2.mTWLV(str) | sFMiYa2.mTWLV(function3EszJ2B0a);
                    objSgXstV8 = sFMiYa2.sgXstV();
                    if (zMTWLV3) {
                        z23 = z17;
                        Function1 function8 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.VI3TfJlk
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return LksRT6.fk0tr(z23, list3, fjjWA4N3, fjjWA4N2, i27, w7Cnq5Osx7Pl0E, jUYRSwDm, message, fjjWA4N, z18, lksRT6, function1AXYSYCVY, kph7zx6, vVpVRy3, function3ELbhX59K, function3EszJ2B0a, str, (androidx.compose.foundation.lazy.LksRT6) obj);
                            }
                        };
                        sFMiYa2 = sFMiYa2;
                        sFMiYa2.z3luKc(function8);
                        objSgXstV8 = function8;
                    } else {
                        z23 = z17;
                        Function1 function9 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.VI3TfJlk
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return LksRT6.fk0tr(z23, list3, fjjWA4N3, fjjWA4N2, i27, w7Cnq5Osx7Pl0E, jUYRSwDm, message, fjjWA4N, z18, lksRT6, function1AXYSYCVY, kph7zx6, vVpVRy3, function3ELbhX59K, function3EszJ2B0a, str, (androidx.compose.foundation.lazy.LksRT6) obj);
                            }
                        };
                        sFMiYa2 = sFMiYa2;
                        sFMiYa2.z3luKc(function9);
                        objSgXstV8 = function9;
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.runtime.SFMiYa sFMiYa8 = sFMiYa2;
                    androidx.compose.foundation.lazy.AAnYcst.aXYSYCVY(jqavhETQUrp5, pGzD6265ELbhX59K, null, false, interfaceC0355N1vNRFSdMTWLV5, interfaceC0503RFQ3AA8Rjljd6i5, null, false, (Function1) objSgXstV8, sFMiYa8, 221190, 204);
                    sFMiYa3 = sFMiYa8;
                    sFMiYa3.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    z24 = z23;
                    z25 = z211;
                    vVpVRy4 = vVpVRy9;
                    z26 = z18;
                    jqavh4 = jqavh9;
                    list4 = list9;
                }
                oTtpwHNyeBEo = sFMiYa3.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Gyx10a
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return LksRT6.egsKh(jqavh4, message, z25, z26, list4, vVpVRy4, z24, callbacks, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 24576;
            list2 = list;
            i17 = i11 & 32;
            if (i17 != 0) {
                i12 |= 196608;
                vVpVRy2 = vVpVRy;
            } else {
                vVpVRy2 = vVpVRy;
                if ((i10 & 196608) == 0) {
                    if (sFMiYaMK94T.mTWLV(vVpVRy2)) {
                        i18 = 131072;
                    } else {
                        i18 = 65536;
                    }
                    i12 |= i18;
                }
            }
            i19 = i11 & 64;
            if (i19 != 0) {
                i12 |= 1572864;
                z14 = z12;
            } else {
                z14 = z12;
                if ((i10 & 1572864) == 0) {
                    if (sFMiYaMK94T.rtsRj(z14)) {
                        i20 = 1048576;
                    } else {
                        i20 = 524288;
                    }
                    i12 |= i20;
                }
            }
            if ((i11 & 128) != 0) {
                i12 |= 12582912;
            } else if ((i10 & 12582912) == 0) {
                if (sFMiYaMK94T.mTWLV(callbacks)) {
                    i21 = 8388608;
                } else {
                    i21 = 4194304;
                }
                i12 |= i21;
            }
            if ((4793491 & i12) == 4793490) {
                if (i28 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i29 != 0) {
                    z15 = false;
                } else {
                    z15 = z10;
                }
                if (i13 != 0) {
                    z16 = true;
                } else {
                    z16 = z13;
                }
                if (i15 != 0) {
                    list2 = null;
                }
                if (i17 != 0) {
                    vVpVRy2 = p504qf.VVpVRy.TYPE_A_MESSAGE;
                }
                p504qf.VVpVRy vVpVRy10 = vVpVRy2;
                if (i19 != 0) {
                    z17 = false;
                } else {
                    z17 = z14;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1612217974, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.AddMessageComponent (AddMessageComponent.kt:82)");
                }
                function3ELbhX59K = callbacks.eLbhX59K();
                function1AXYSYCVY = callbacks.aXYSYCVY();
                function3EszJ2B0a = callbacks.eszJ2B0a();
                Function2 function2ZDWsfFRp6 = callbacks.zDWsfFRp();
                int[] iArr6 = HicDZW.eszJ2B0a;
                i22 = iArr6[vVpVRy10.ordinal()];
                if (i22 == 1) {
                    i23 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_add_a_note_cta;
                } else {
                    if (i22 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i23 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_type_a_message_cta;
                }
                str = "+ " + yse280u.JQAVH.aXYSYCVY(i23, sFMiYaMK94T, 0);
                i24 = iArr6[vVpVRy10.ordinal()];
                if (i24 == 1) {
                    i25 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_select_or_add_message;
                } else {
                    if (i24 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i25 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_select_or_type_message;
                }
                String strAXYSYCVY6 = yse280u.JQAVH.aXYSYCVY(i25, sFMiYaMK94T, 0);
                sFMiYaMK94T.rJCQt16(-988425285);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl6 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl6);
                    objSgXstV = fjjWA4NIvfTYNl6;
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-988423370);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new androidx.compose.ui.focus.LksRT6();
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                lksRT6 = (androidx.compose.ui.focus.LksRT6) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                kph7zx6 = (androidx.compose.ui.platform.KPH7ZX6) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.mTWLV());
                vVpVRy3 = (androidx.compose.ui.focus.VVpVRy) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.osx7Pl0E());
                boolean z212 = z15;
                jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0);
                float f15 = 16;
                z18 = z16;
                w7Cnq5Osx7Pl0E = r11p5ikb.GU39Hcg.osx7Pl0E(fxz8mb.GU39Hcg.qLLw0g(f15), fxz8mb.GU39Hcg.qLLw0g(f15), fxz8mb.GU39Hcg.qLLw0g(0), fxz8mb.GU39Hcg.qLLw0g(f15));
                sFMiYaMK94T.rJCQt16(-988410077);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(null, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-988407878);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                fjjWA4N3 = (androidx.compose.runtime.FjjWA4N) objSgXstV4;
                sFMiYaMK94T.uYRSwDm();
                pGzD6265ELbhX59K = androidx.compose.foundation.lazy.AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
                String strCeTXybVl6 = ceTXybVl(fjjWA4N2);
                boolean zWtGiK9b6 = wtGiK9b(fjjWA4N);
                sFMiYaMK94T.rJCQt16(-988394601);
                boolean zMTWLV9 = sFMiYaMK94T.mTWLV(strCeTXybVl6) | sFMiYaMK94T.mTWLV(list2) | sFMiYaMK94T.rtsRj(zWtGiK9b6);
                i26 = i12 & 112;
                if (i26 == 32) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                z20 = zMTWLV9 | z19;
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (z20) {
                    objSgXstV5 = Pp7Xv6vv.zPJpxWz(list2, ceTXybVl(fjjWA4N2), wtGiK9b(fjjWA4N), message);
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                } else {
                    objSgXstV5 = Pp7Xv6vv.zPJpxWz(list2, ceTXybVl(fjjWA4N2), wtGiK9b(fjjWA4N), message);
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                list3 = (List) objSgXstV5;
                sFMiYaMK94T.uYRSwDm();
                Pp7Xv6vv.eLbhX59K(list3, function2ZDWsfFRp6, sFMiYaMK94T, 0);
                sFMiYaMK94T.rJCQt16(-988379225);
                zMTWLV = sFMiYaMK94T.mTWLV(list2);
                objSgXstV6 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    if (list2 != null) {
                        strJoinToString$default = "";
                    } else {
                        strJoinToString$default = "";
                    }
                    objSgXstV6 = strJoinToString$default;
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                } else {
                    if (list2 != null) {
                        strJoinToString$default = "";
                    } else {
                        strJoinToString$default = "";
                    }
                    objSgXstV6 = strJoinToString$default;
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                }
                str2 = (String) objSgXstV6;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-988374125);
                zMTWLV2 = sFMiYaMK94T.mTWLV(str2) | sFMiYaMK94T.mTWLV(pGzD6265ELbhX59K);
                objSgXstV7 = sFMiYaMK94T.sgXstV();
                if (zMTWLV2) {
                    objSgXstV7 = new MY3jR(str2, pGzD6265ELbhX59K, null);
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                } else {
                    objSgXstV7 = new MY3jR(str2, pGzD6265ELbhX59K, null);
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(str2, (Function2) objSgXstV7, sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH jqavhOZ7qYn6 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd6 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn6 = n1vNRFSd6.oZ7qYn();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR12 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavh10 = jqavh3;
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a6 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn6, mY3jR12.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn6);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR13 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR13.eszJ2B0a();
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
                List list10 = list2;
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a6, mY3jR13.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp6, mY3jR13.dUI84());
                function2AXYSYCVY = mY3jR13.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E6, mY3jR13.osx7Pl0E());
                i27 = 250;
                androidx.compose.animation.HicDZW.zDWsfFRp(androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a, z212, null, androidx.compose.animation.Jg4Z0Io9.yxejkub(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), 0.0f, 2, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), mY3jR12.q1ORKN(), false, null, 12, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, null, 6, null), 0.0f, 2, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), mY3jR12.q1ORKN(), false, null, 12, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-2112445828, true, new AAnYcst(strAXYSYCVY6), sFMiYaMK94T, 54), sFMiYaMK94T, ((i12 >> 3) & 112) | 1572870, 18);
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.ui.JQAVH jqavhETQUrp6 = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null);
                androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd interfaceC0355N1vNRFSdMTWLV6 = n1vNRFSd6.mTWLV(fxz8mb.GU39Hcg.qLLw0g(8), mY3jR12.dUI84());
                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i6 = mY3jR12.rjljd6i();
                sFMiYa2.rJCQt16(585198429);
                if ((3670016 & i12) == 1048576) {
                    z21 = true;
                } else {
                    z21 = false;
                }
                boolean zANB31q6 = z21 | sFMiYa2.aNB31q(list3) | sFMiYa2.mTWLV(w7Cnq5Osx7Pl0E) | sFMiYa2.bsO5Vo(jUYRSwDm);
                if (i26 == 32) {
                    z22 = true;
                } else {
                    z22 = false;
                }
                zMTWLV3 = zANB31q6 | z22 | ((i12 & 7168) == 2048) | sFMiYa2.mTWLV(function1AXYSYCVY) | sFMiYa2.mTWLV(kph7zx6) | sFMiYa2.aNB31q(vVpVRy3) | sFMiYa2.mTWLV(function3ELbhX59K) | sFMiYa2.mTWLV(str) | sFMiYa2.mTWLV(function3EszJ2B0a);
                objSgXstV8 = sFMiYa2.sgXstV();
                if (zMTWLV3) {
                    z23 = z17;
                    Function1 function10 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.VI3TfJlk
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LksRT6.fk0tr(z23, list3, fjjWA4N3, fjjWA4N2, i27, w7Cnq5Osx7Pl0E, jUYRSwDm, message, fjjWA4N, z18, lksRT6, function1AXYSYCVY, kph7zx6, vVpVRy3, function3ELbhX59K, function3EszJ2B0a, str, (androidx.compose.foundation.lazy.LksRT6) obj);
                        }
                    };
                    sFMiYa2 = sFMiYa2;
                    sFMiYa2.z3luKc(function10);
                    objSgXstV8 = function10;
                } else {
                    z23 = z17;
                    Function1 function11 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.VI3TfJlk
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LksRT6.fk0tr(z23, list3, fjjWA4N3, fjjWA4N2, i27, w7Cnq5Osx7Pl0E, jUYRSwDm, message, fjjWA4N, z18, lksRT6, function1AXYSYCVY, kph7zx6, vVpVRy3, function3ELbhX59K, function3EszJ2B0a, str, (androidx.compose.foundation.lazy.LksRT6) obj);
                        }
                    };
                    sFMiYa2 = sFMiYa2;
                    sFMiYa2.z3luKc(function11);
                    objSgXstV8 = function11;
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.runtime.SFMiYa sFMiYa9 = sFMiYa2;
                androidx.compose.foundation.lazy.AAnYcst.aXYSYCVY(jqavhETQUrp6, pGzD6265ELbhX59K, null, false, interfaceC0355N1vNRFSdMTWLV6, interfaceC0503RFQ3AA8Rjljd6i6, null, false, (Function1) objSgXstV8, sFMiYa9, 221190, 204);
                sFMiYa3 = sFMiYa9;
                sFMiYa3.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                z24 = z23;
                z25 = z212;
                vVpVRy4 = vVpVRy10;
                z26 = z18;
                jqavh4 = jqavh10;
                list4 = list10;
            } else {
                if (i28 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i29 != 0) {
                    z15 = false;
                } else {
                    z15 = z10;
                }
                if (i13 != 0) {
                    z16 = true;
                } else {
                    z16 = z13;
                }
                if (i15 != 0) {
                    list2 = null;
                }
                if (i17 != 0) {
                    vVpVRy2 = p504qf.VVpVRy.TYPE_A_MESSAGE;
                }
                p504qf.VVpVRy vVpVRy11 = vVpVRy2;
                if (i19 != 0) {
                    z17 = false;
                } else {
                    z17 = z14;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1612217974, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.AddMessageComponent (AddMessageComponent.kt:82)");
                }
                function3ELbhX59K = callbacks.eLbhX59K();
                function1AXYSYCVY = callbacks.aXYSYCVY();
                function3EszJ2B0a = callbacks.eszJ2B0a();
                Function2 function2ZDWsfFRp7 = callbacks.zDWsfFRp();
                int[] iArr7 = HicDZW.eszJ2B0a;
                i22 = iArr7[vVpVRy11.ordinal()];
                if (i22 == 1) {
                    i23 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_add_a_note_cta;
                } else {
                    if (i22 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i23 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_type_a_message_cta;
                }
                str = "+ " + yse280u.JQAVH.aXYSYCVY(i23, sFMiYaMK94T, 0);
                i24 = iArr7[vVpVRy11.ordinal()];
                if (i24 == 1) {
                    i25 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_select_or_add_message;
                } else {
                    if (i24 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i25 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_select_or_type_message;
                }
                String strAXYSYCVY7 = yse280u.JQAVH.aXYSYCVY(i25, sFMiYaMK94T, 0);
                sFMiYaMK94T.rJCQt16(-988425285);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl7 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl7);
                    objSgXstV = fjjWA4NIvfTYNl7;
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-988423370);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new androidx.compose.ui.focus.LksRT6();
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                lksRT6 = (androidx.compose.ui.focus.LksRT6) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                kph7zx6 = (androidx.compose.ui.platform.KPH7ZX6) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.mTWLV());
                vVpVRy3 = (androidx.compose.ui.focus.VVpVRy) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.osx7Pl0E());
                boolean z213 = z15;
                jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0);
                float f16 = 16;
                z18 = z16;
                w7Cnq5Osx7Pl0E = r11p5ikb.GU39Hcg.osx7Pl0E(fxz8mb.GU39Hcg.qLLw0g(f16), fxz8mb.GU39Hcg.qLLw0g(f16), fxz8mb.GU39Hcg.qLLw0g(0), fxz8mb.GU39Hcg.qLLw0g(f16));
                sFMiYaMK94T.rJCQt16(-988410077);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(null, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-988407878);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                fjjWA4N3 = (androidx.compose.runtime.FjjWA4N) objSgXstV4;
                sFMiYaMK94T.uYRSwDm();
                pGzD6265ELbhX59K = androidx.compose.foundation.lazy.AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
                String strCeTXybVl7 = ceTXybVl(fjjWA4N2);
                boolean zWtGiK9b7 = wtGiK9b(fjjWA4N);
                sFMiYaMK94T.rJCQt16(-988394601);
                boolean zMTWLV10 = sFMiYaMK94T.mTWLV(strCeTXybVl7) | sFMiYaMK94T.mTWLV(list2) | sFMiYaMK94T.rtsRj(zWtGiK9b7);
                i26 = i12 & 112;
                if (i26 == 32) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                z20 = zMTWLV10 | z19;
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (z20) {
                    objSgXstV5 = Pp7Xv6vv.zPJpxWz(list2, ceTXybVl(fjjWA4N2), wtGiK9b(fjjWA4N), message);
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                } else {
                    objSgXstV5 = Pp7Xv6vv.zPJpxWz(list2, ceTXybVl(fjjWA4N2), wtGiK9b(fjjWA4N), message);
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                list3 = (List) objSgXstV5;
                sFMiYaMK94T.uYRSwDm();
                Pp7Xv6vv.eLbhX59K(list3, function2ZDWsfFRp7, sFMiYaMK94T, 0);
                sFMiYaMK94T.rJCQt16(-988379225);
                zMTWLV = sFMiYaMK94T.mTWLV(list2);
                objSgXstV6 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    if (list2 != null) {
                        strJoinToString$default = "";
                    } else {
                        strJoinToString$default = "";
                    }
                    objSgXstV6 = strJoinToString$default;
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                } else {
                    if (list2 != null) {
                        strJoinToString$default = "";
                    } else {
                        strJoinToString$default = "";
                    }
                    objSgXstV6 = strJoinToString$default;
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                }
                str2 = (String) objSgXstV6;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-988374125);
                zMTWLV2 = sFMiYaMK94T.mTWLV(str2) | sFMiYaMK94T.mTWLV(pGzD6265ELbhX59K);
                objSgXstV7 = sFMiYaMK94T.sgXstV();
                if (zMTWLV2) {
                    objSgXstV7 = new MY3jR(str2, pGzD6265ELbhX59K, null);
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                } else {
                    objSgXstV7 = new MY3jR(str2, pGzD6265ELbhX59K, null);
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(str2, (Function2) objSgXstV7, sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH jqavhOZ7qYn7 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd7 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn7 = n1vNRFSd7.oZ7qYn();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR14 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavh11 = jqavh3;
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a7 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn7, mY3jR14.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn7);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR15 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR15.eszJ2B0a();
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
                List list11 = list2;
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a7, mY3jR15.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp7, mY3jR15.dUI84());
                function2AXYSYCVY = mY3jR15.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E7, mY3jR15.osx7Pl0E());
                i27 = 250;
                androidx.compose.animation.HicDZW.zDWsfFRp(androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a, z213, null, androidx.compose.animation.Jg4Z0Io9.yxejkub(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), 0.0f, 2, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), mY3jR14.q1ORKN(), false, null, 12, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, null, 6, null), 0.0f, 2, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), mY3jR14.q1ORKN(), false, null, 12, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-2112445828, true, new AAnYcst(strAXYSYCVY7), sFMiYaMK94T, 54), sFMiYaMK94T, ((i12 >> 3) & 112) | 1572870, 18);
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.ui.JQAVH jqavhETQUrp7 = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null);
                androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd interfaceC0355N1vNRFSdMTWLV7 = n1vNRFSd7.mTWLV(fxz8mb.GU39Hcg.qLLw0g(8), mY3jR14.dUI84());
                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i7 = mY3jR14.rjljd6i();
                sFMiYa2.rJCQt16(585198429);
                if ((3670016 & i12) == 1048576) {
                    z21 = true;
                } else {
                    z21 = false;
                }
                boolean zANB31q7 = z21 | sFMiYa2.aNB31q(list3) | sFMiYa2.mTWLV(w7Cnq5Osx7Pl0E) | sFMiYa2.bsO5Vo(jUYRSwDm);
                if (i26 == 32) {
                    z22 = true;
                } else {
                    z22 = false;
                }
                zMTWLV3 = zANB31q7 | z22 | ((i12 & 7168) == 2048) | sFMiYa2.mTWLV(function1AXYSYCVY) | sFMiYa2.mTWLV(kph7zx6) | sFMiYa2.aNB31q(vVpVRy3) | sFMiYa2.mTWLV(function3ELbhX59K) | sFMiYa2.mTWLV(str) | sFMiYa2.mTWLV(function3EszJ2B0a);
                objSgXstV8 = sFMiYa2.sgXstV();
                if (zMTWLV3) {
                    z23 = z17;
                    Function1 function12 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.VI3TfJlk
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LksRT6.fk0tr(z23, list3, fjjWA4N3, fjjWA4N2, i27, w7Cnq5Osx7Pl0E, jUYRSwDm, message, fjjWA4N, z18, lksRT6, function1AXYSYCVY, kph7zx6, vVpVRy3, function3ELbhX59K, function3EszJ2B0a, str, (androidx.compose.foundation.lazy.LksRT6) obj);
                        }
                    };
                    sFMiYa2 = sFMiYa2;
                    sFMiYa2.z3luKc(function12);
                    objSgXstV8 = function12;
                } else {
                    z23 = z17;
                    Function1 function13 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.VI3TfJlk
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LksRT6.fk0tr(z23, list3, fjjWA4N3, fjjWA4N2, i27, w7Cnq5Osx7Pl0E, jUYRSwDm, message, fjjWA4N, z18, lksRT6, function1AXYSYCVY, kph7zx6, vVpVRy3, function3ELbhX59K, function3EszJ2B0a, str, (androidx.compose.foundation.lazy.LksRT6) obj);
                        }
                    };
                    sFMiYa2 = sFMiYa2;
                    sFMiYa2.z3luKc(function13);
                    objSgXstV8 = function13;
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.runtime.SFMiYa sFMiYa10 = sFMiYa2;
                androidx.compose.foundation.lazy.AAnYcst.aXYSYCVY(jqavhETQUrp7, pGzD6265ELbhX59K, null, false, interfaceC0355N1vNRFSdMTWLV7, interfaceC0503RFQ3AA8Rjljd6i7, null, false, (Function1) objSgXstV8, sFMiYa10, 221190, 204);
                sFMiYa3 = sFMiYa10;
                sFMiYa3.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                z24 = z23;
                z25 = z213;
                vVpVRy4 = vVpVRy11;
                z26 = z18;
                jqavh4 = jqavh11;
                list4 = list11;
            }
            oTtpwHNyeBEo = sFMiYa3.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Gyx10a
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return LksRT6.egsKh(jqavh4, message, z25, z26, list4, vVpVRy4, z24, callbacks, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 384;
        i13 = i11 & 8;
        if (i13 != 0) {
            if ((i10 & 3072) == 0) {
                z13 = z11;
                if (sFMiYaMK94T.rtsRj(z13)) {
                    i14 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i14 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i14;
            }
            i15 = i11 & 16;
            if (i15 != 0) {
                if ((i10 & 24576) == 0) {
                    list2 = list;
                    if (sFMiYaMK94T.aNB31q(list2)) {
                        i16 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i16 = 8192;
                    }
                    i12 |= i16;
                }
                i17 = i11 & 32;
                if (i17 != 0) {
                    i12 |= 196608;
                    vVpVRy2 = vVpVRy;
                } else {
                    vVpVRy2 = vVpVRy;
                    if ((i10 & 196608) == 0) {
                        if (sFMiYaMK94T.mTWLV(vVpVRy2)) {
                            i18 = 131072;
                        } else {
                            i18 = 65536;
                        }
                        i12 |= i18;
                    }
                }
                i19 = i11 & 64;
                if (i19 != 0) {
                    i12 |= 1572864;
                    z14 = z12;
                } else {
                    z14 = z12;
                    if ((i10 & 1572864) == 0) {
                        if (sFMiYaMK94T.rtsRj(z14)) {
                            i20 = 1048576;
                        } else {
                            i20 = 524288;
                        }
                        i12 |= i20;
                    }
                }
                if ((i11 & 128) != 0) {
                    i12 |= 12582912;
                } else if ((i10 & 12582912) == 0) {
                    if (sFMiYaMK94T.mTWLV(callbacks)) {
                        i21 = 8388608;
                    } else {
                        i21 = 4194304;
                    }
                    i12 |= i21;
                }
                if ((4793491 & i12) == 4793490) {
                    if (i28 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i29 != 0) {
                        z15 = false;
                    } else {
                        z15 = z10;
                    }
                    if (i13 != 0) {
                        z16 = true;
                    } else {
                        z16 = z13;
                    }
                    if (i15 != 0) {
                        list2 = null;
                    }
                    if (i17 != 0) {
                        vVpVRy2 = p504qf.VVpVRy.TYPE_A_MESSAGE;
                    }
                    p504qf.VVpVRy vVpVRy12 = vVpVRy2;
                    if (i19 != 0) {
                        z17 = false;
                    } else {
                        z17 = z14;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1612217974, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.AddMessageComponent (AddMessageComponent.kt:82)");
                    }
                    function3ELbhX59K = callbacks.eLbhX59K();
                    function1AXYSYCVY = callbacks.aXYSYCVY();
                    function3EszJ2B0a = callbacks.eszJ2B0a();
                    Function2 function2ZDWsfFRp8 = callbacks.zDWsfFRp();
                    int[] iArr8 = HicDZW.eszJ2B0a;
                    i22 = iArr8[vVpVRy12.ordinal()];
                    if (i22 == 1) {
                        i23 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_add_a_note_cta;
                    } else {
                        if (i22 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        i23 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_type_a_message_cta;
                    }
                    str = "+ " + yse280u.JQAVH.aXYSYCVY(i23, sFMiYaMK94T, 0);
                    i24 = iArr8[vVpVRy12.ordinal()];
                    if (i24 == 1) {
                        i25 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_select_or_add_message;
                    } else {
                        if (i24 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        i25 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_select_or_type_message;
                    }
                    String strAXYSYCVY8 = yse280u.JQAVH.aXYSYCVY(i25, sFMiYaMK94T, 0);
                    sFMiYaMK94T.rJCQt16(-988425285);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl8 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                        sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl8);
                        objSgXstV = fjjWA4NIvfTYNl8;
                    }
                    fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-988423370);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = new androidx.compose.ui.focus.LksRT6();
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    lksRT6 = (androidx.compose.ui.focus.LksRT6) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    kph7zx6 = (androidx.compose.ui.platform.KPH7ZX6) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.mTWLV());
                    vVpVRy3 = (androidx.compose.ui.focus.VVpVRy) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.osx7Pl0E());
                    boolean z214 = z15;
                    jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0);
                    float f17 = 16;
                    z18 = z16;
                    w7Cnq5Osx7Pl0E = r11p5ikb.GU39Hcg.osx7Pl0E(fxz8mb.GU39Hcg.qLLw0g(f17), fxz8mb.GU39Hcg.qLLw0g(f17), fxz8mb.GU39Hcg.qLLw0g(0), fxz8mb.GU39Hcg.qLLw0g(f17));
                    sFMiYaMK94T.rJCQt16(-988410077);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                        objSgXstV3 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(null, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-988407878);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                        objSgXstV4 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    fjjWA4N3 = (androidx.compose.runtime.FjjWA4N) objSgXstV4;
                    sFMiYaMK94T.uYRSwDm();
                    pGzD6265ELbhX59K = androidx.compose.foundation.lazy.AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
                    String strCeTXybVl8 = ceTXybVl(fjjWA4N2);
                    boolean zWtGiK9b8 = wtGiK9b(fjjWA4N);
                    sFMiYaMK94T.rJCQt16(-988394601);
                    boolean zMTWLV11 = sFMiYaMK94T.mTWLV(strCeTXybVl8) | sFMiYaMK94T.mTWLV(list2) | sFMiYaMK94T.rtsRj(zWtGiK9b8);
                    i26 = i12 & 112;
                    if (i26 == 32) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    z20 = zMTWLV11 | z19;
                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (z20) {
                        objSgXstV5 = Pp7Xv6vv.zPJpxWz(list2, ceTXybVl(fjjWA4N2), wtGiK9b(fjjWA4N), message);
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    } else {
                        objSgXstV5 = Pp7Xv6vv.zPJpxWz(list2, ceTXybVl(fjjWA4N2), wtGiK9b(fjjWA4N), message);
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    list3 = (List) objSgXstV5;
                    sFMiYaMK94T.uYRSwDm();
                    Pp7Xv6vv.eLbhX59K(list3, function2ZDWsfFRp8, sFMiYaMK94T, 0);
                    sFMiYaMK94T.rJCQt16(-988379225);
                    zMTWLV = sFMiYaMK94T.mTWLV(list2);
                    objSgXstV6 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV) {
                        if (list2 != null) {
                            strJoinToString$default = "";
                        } else {
                            strJoinToString$default = "";
                        }
                        objSgXstV6 = strJoinToString$default;
                        sFMiYaMK94T.z3luKc(objSgXstV6);
                    } else {
                        if (list2 != null) {
                            strJoinToString$default = "";
                        } else {
                            strJoinToString$default = "";
                        }
                        objSgXstV6 = strJoinToString$default;
                        sFMiYaMK94T.z3luKc(objSgXstV6);
                    }
                    str2 = (String) objSgXstV6;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-988374125);
                    zMTWLV2 = sFMiYaMK94T.mTWLV(str2) | sFMiYaMK94T.mTWLV(pGzD6265ELbhX59K);
                    objSgXstV7 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV2) {
                        objSgXstV7 = new MY3jR(str2, pGzD6265ELbhX59K, null);
                        sFMiYaMK94T.z3luKc(objSgXstV7);
                    } else {
                        objSgXstV7 = new MY3jR(str2, pGzD6265ELbhX59K, null);
                        sFMiYaMK94T.z3luKc(objSgXstV7);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.dUI84(str2, (Function2) objSgXstV7, sFMiYaMK94T, 0);
                    androidx.compose.ui.JQAVH jqavhOZ7qYn8 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
                    androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd8 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                    androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn8 = n1vNRFSd8.oZ7qYn();
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR16 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavh12 = jqavh3;
                    androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a8 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn8, mY3jR16.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp8 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E8 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn8);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR17 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR17.eszJ2B0a();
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
                    List list12 = list2;
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a8, mY3jR17.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp8, mY3jR17.dUI84());
                    function2AXYSYCVY = mY3jR17.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E8, mY3jR17.osx7Pl0E());
                    i27 = 250;
                    androidx.compose.animation.HicDZW.zDWsfFRp(androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a, z214, null, androidx.compose.animation.Jg4Z0Io9.yxejkub(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), 0.0f, 2, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), mY3jR16.q1ORKN(), false, null, 12, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, null, 6, null), 0.0f, 2, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), mY3jR16.q1ORKN(), false, null, 12, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-2112445828, true, new AAnYcst(strAXYSYCVY8), sFMiYaMK94T, 54), sFMiYaMK94T, ((i12 >> 3) & 112) | 1572870, 18);
                    sFMiYa2 = sFMiYaMK94T;
                    androidx.compose.ui.JQAVH jqavhETQUrp8 = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null);
                    androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd interfaceC0355N1vNRFSdMTWLV8 = n1vNRFSd8.mTWLV(fxz8mb.GU39Hcg.qLLw0g(8), mY3jR16.dUI84());
                    androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i8 = mY3jR16.rjljd6i();
                    sFMiYa2.rJCQt16(585198429);
                    if ((3670016 & i12) == 1048576) {
                        z21 = true;
                    } else {
                        z21 = false;
                    }
                    boolean zANB31q8 = z21 | sFMiYa2.aNB31q(list3) | sFMiYa2.mTWLV(w7Cnq5Osx7Pl0E) | sFMiYa2.bsO5Vo(jUYRSwDm);
                    if (i26 == 32) {
                        z22 = true;
                    } else {
                        z22 = false;
                    }
                    zMTWLV3 = zANB31q8 | z22 | ((i12 & 7168) == 2048) | sFMiYa2.mTWLV(function1AXYSYCVY) | sFMiYa2.mTWLV(kph7zx6) | sFMiYa2.aNB31q(vVpVRy3) | sFMiYa2.mTWLV(function3ELbhX59K) | sFMiYa2.mTWLV(str) | sFMiYa2.mTWLV(function3EszJ2B0a);
                    objSgXstV8 = sFMiYa2.sgXstV();
                    if (zMTWLV3) {
                        z23 = z17;
                        Function1 function14 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.VI3TfJlk
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return LksRT6.fk0tr(z23, list3, fjjWA4N3, fjjWA4N2, i27, w7Cnq5Osx7Pl0E, jUYRSwDm, message, fjjWA4N, z18, lksRT6, function1AXYSYCVY, kph7zx6, vVpVRy3, function3ELbhX59K, function3EszJ2B0a, str, (androidx.compose.foundation.lazy.LksRT6) obj);
                            }
                        };
                        sFMiYa2 = sFMiYa2;
                        sFMiYa2.z3luKc(function14);
                        objSgXstV8 = function14;
                    } else {
                        z23 = z17;
                        Function1 function15 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.VI3TfJlk
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return LksRT6.fk0tr(z23, list3, fjjWA4N3, fjjWA4N2, i27, w7Cnq5Osx7Pl0E, jUYRSwDm, message, fjjWA4N, z18, lksRT6, function1AXYSYCVY, kph7zx6, vVpVRy3, function3ELbhX59K, function3EszJ2B0a, str, (androidx.compose.foundation.lazy.LksRT6) obj);
                            }
                        };
                        sFMiYa2 = sFMiYa2;
                        sFMiYa2.z3luKc(function15);
                        objSgXstV8 = function15;
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.runtime.SFMiYa sFMiYa11 = sFMiYa2;
                    androidx.compose.foundation.lazy.AAnYcst.aXYSYCVY(jqavhETQUrp8, pGzD6265ELbhX59K, null, false, interfaceC0355N1vNRFSdMTWLV8, interfaceC0503RFQ3AA8Rjljd6i8, null, false, (Function1) objSgXstV8, sFMiYa11, 221190, 204);
                    sFMiYa3 = sFMiYa11;
                    sFMiYa3.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    z24 = z23;
                    z25 = z214;
                    vVpVRy4 = vVpVRy12;
                    z26 = z18;
                    jqavh4 = jqavh12;
                    list4 = list12;
                } else {
                    if (i28 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (i29 != 0) {
                        z15 = false;
                    } else {
                        z15 = z10;
                    }
                    if (i13 != 0) {
                        z16 = true;
                    } else {
                        z16 = z13;
                    }
                    if (i15 != 0) {
                        list2 = null;
                    }
                    if (i17 != 0) {
                        vVpVRy2 = p504qf.VVpVRy.TYPE_A_MESSAGE;
                    }
                    p504qf.VVpVRy vVpVRy13 = vVpVRy2;
                    if (i19 != 0) {
                        z17 = false;
                    } else {
                        z17 = z14;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-1612217974, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.AddMessageComponent (AddMessageComponent.kt:82)");
                    }
                    function3ELbhX59K = callbacks.eLbhX59K();
                    function1AXYSYCVY = callbacks.aXYSYCVY();
                    function3EszJ2B0a = callbacks.eszJ2B0a();
                    Function2 function2ZDWsfFRp9 = callbacks.zDWsfFRp();
                    int[] iArr9 = HicDZW.eszJ2B0a;
                    i22 = iArr9[vVpVRy13.ordinal()];
                    if (i22 == 1) {
                        i23 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_add_a_note_cta;
                    } else {
                        if (i22 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        i23 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_type_a_message_cta;
                    }
                    str = "+ " + yse280u.JQAVH.aXYSYCVY(i23, sFMiYaMK94T, 0);
                    i24 = iArr9[vVpVRy13.ordinal()];
                    if (i24 == 1) {
                        i25 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_select_or_add_message;
                    } else {
                        if (i24 != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        i25 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_select_or_type_message;
                    }
                    String strAXYSYCVY9 = yse280u.JQAVH.aXYSYCVY(i25, sFMiYaMK94T, 0);
                    sFMiYaMK94T.rJCQt16(-988425285);
                    objSgXstV = sFMiYaMK94T.sgXstV();
                    mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                    if (objSgXstV == mY3jR.eszJ2B0a()) {
                        androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl9 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                        sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl9);
                        objSgXstV = fjjWA4NIvfTYNl9;
                    }
                    fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-988423370);
                    objSgXstV2 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                        objSgXstV2 = new androidx.compose.ui.focus.LksRT6();
                        sFMiYaMK94T.z3luKc(objSgXstV2);
                    }
                    lksRT6 = (androidx.compose.ui.focus.LksRT6) objSgXstV2;
                    sFMiYaMK94T.uYRSwDm();
                    kph7zx6 = (androidx.compose.ui.platform.KPH7ZX6) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.mTWLV());
                    vVpVRy3 = (androidx.compose.ui.focus.VVpVRy) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.osx7Pl0E());
                    boolean z215 = z15;
                    jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0);
                    float f18 = 16;
                    z18 = z16;
                    w7Cnq5Osx7Pl0E = r11p5ikb.GU39Hcg.osx7Pl0E(fxz8mb.GU39Hcg.qLLw0g(f18), fxz8mb.GU39Hcg.qLLw0g(f18), fxz8mb.GU39Hcg.qLLw0g(0), fxz8mb.GU39Hcg.qLLw0g(f18));
                    sFMiYaMK94T.rJCQt16(-988410077);
                    objSgXstV3 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                        objSgXstV3 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(null, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV3);
                    }
                    fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-988407878);
                    objSgXstV4 = sFMiYaMK94T.sgXstV();
                    if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                        objSgXstV4 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
                        sFMiYaMK94T.z3luKc(objSgXstV4);
                    }
                    fjjWA4N3 = (androidx.compose.runtime.FjjWA4N) objSgXstV4;
                    sFMiYaMK94T.uYRSwDm();
                    pGzD6265ELbhX59K = androidx.compose.foundation.lazy.AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
                    String strCeTXybVl9 = ceTXybVl(fjjWA4N2);
                    boolean zWtGiK9b9 = wtGiK9b(fjjWA4N);
                    sFMiYaMK94T.rJCQt16(-988394601);
                    boolean zMTWLV12 = sFMiYaMK94T.mTWLV(strCeTXybVl9) | sFMiYaMK94T.mTWLV(list2) | sFMiYaMK94T.rtsRj(zWtGiK9b9);
                    i26 = i12 & 112;
                    if (i26 == 32) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    z20 = zMTWLV12 | z19;
                    objSgXstV5 = sFMiYaMK94T.sgXstV();
                    if (z20) {
                        objSgXstV5 = Pp7Xv6vv.zPJpxWz(list2, ceTXybVl(fjjWA4N2), wtGiK9b(fjjWA4N), message);
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    } else {
                        objSgXstV5 = Pp7Xv6vv.zPJpxWz(list2, ceTXybVl(fjjWA4N2), wtGiK9b(fjjWA4N), message);
                        sFMiYaMK94T.z3luKc(objSgXstV5);
                    }
                    list3 = (List) objSgXstV5;
                    sFMiYaMK94T.uYRSwDm();
                    Pp7Xv6vv.eLbhX59K(list3, function2ZDWsfFRp9, sFMiYaMK94T, 0);
                    sFMiYaMK94T.rJCQt16(-988379225);
                    zMTWLV = sFMiYaMK94T.mTWLV(list2);
                    objSgXstV6 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV) {
                        if (list2 != null) {
                            strJoinToString$default = "";
                        } else {
                            strJoinToString$default = "";
                        }
                        objSgXstV6 = strJoinToString$default;
                        sFMiYaMK94T.z3luKc(objSgXstV6);
                    } else {
                        if (list2 != null) {
                            strJoinToString$default = "";
                        } else {
                            strJoinToString$default = "";
                        }
                        objSgXstV6 = strJoinToString$default;
                        sFMiYaMK94T.z3luKc(objSgXstV6);
                    }
                    str2 = (String) objSgXstV6;
                    sFMiYaMK94T.uYRSwDm();
                    sFMiYaMK94T.rJCQt16(-988374125);
                    zMTWLV2 = sFMiYaMK94T.mTWLV(str2) | sFMiYaMK94T.mTWLV(pGzD6265ELbhX59K);
                    objSgXstV7 = sFMiYaMK94T.sgXstV();
                    if (zMTWLV2) {
                        objSgXstV7 = new MY3jR(str2, pGzD6265ELbhX59K, null);
                        sFMiYaMK94T.z3luKc(objSgXstV7);
                    } else {
                        objSgXstV7 = new MY3jR(str2, pGzD6265ELbhX59K, null);
                        sFMiYaMK94T.z3luKc(objSgXstV7);
                    }
                    sFMiYaMK94T.uYRSwDm();
                    androidx.compose.runtime.CWlPQz9u.dUI84(str2, (Function2) objSgXstV7, sFMiYaMK94T, 0);
                    androidx.compose.ui.JQAVH jqavhOZ7qYn9 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
                    androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd9 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                    androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn9 = n1vNRFSd9.oZ7qYn();
                    androidx.compose.ui.RFQ3AA8.MY3jR mY3jR18 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                    androidx.compose.ui.JQAVH jqavh13 = jqavh3;
                    androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a9 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn9, mY3jR18.qLLw0g(), sFMiYaMK94T, 0);
                    iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                    androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp9 = sFMiYaMK94T.zDWsfFRp();
                    androidx.compose.ui.JQAVH jqavhOsx7Pl0E9 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn9);
                    androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR19 = androidx.compose.ui.node.W7Cnq5.dUI84;
                    function0EszJ2B0a = mY3jR19.eszJ2B0a();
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
                    List list13 = list2;
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a9, mY3jR19.ivfTYNl());
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp9, mY3jR19.dUI84());
                    function2AXYSYCVY = mY3jR19.aXYSYCVY();
                    if (sFMiYaEszJ2B0a.eImdmIyv()) {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    } else {
                        sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                        sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                    }
                    androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E9, mY3jR19.osx7Pl0E());
                    i27 = 250;
                    androidx.compose.animation.HicDZW.zDWsfFRp(androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a, z215, null, androidx.compose.animation.Jg4Z0Io9.yxejkub(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), 0.0f, 2, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), mY3jR18.q1ORKN(), false, null, 12, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, null, 6, null), 0.0f, 2, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), mY3jR18.q1ORKN(), false, null, 12, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-2112445828, true, new AAnYcst(strAXYSYCVY9), sFMiYaMK94T, 54), sFMiYaMK94T, ((i12 >> 3) & 112) | 1572870, 18);
                    sFMiYa2 = sFMiYaMK94T;
                    androidx.compose.ui.JQAVH jqavhETQUrp9 = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null);
                    androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd interfaceC0355N1vNRFSdMTWLV9 = n1vNRFSd9.mTWLV(fxz8mb.GU39Hcg.qLLw0g(8), mY3jR18.dUI84());
                    androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i9 = mY3jR18.rjljd6i();
                    sFMiYa2.rJCQt16(585198429);
                    if ((3670016 & i12) == 1048576) {
                        z21 = true;
                    } else {
                        z21 = false;
                    }
                    boolean zANB31q9 = z21 | sFMiYa2.aNB31q(list3) | sFMiYa2.mTWLV(w7Cnq5Osx7Pl0E) | sFMiYa2.bsO5Vo(jUYRSwDm);
                    if (i26 == 32) {
                        z22 = true;
                    } else {
                        z22 = false;
                    }
                    zMTWLV3 = zANB31q9 | z22 | ((i12 & 7168) == 2048) | sFMiYa2.mTWLV(function1AXYSYCVY) | sFMiYa2.mTWLV(kph7zx6) | sFMiYa2.aNB31q(vVpVRy3) | sFMiYa2.mTWLV(function3ELbhX59K) | sFMiYa2.mTWLV(str) | sFMiYa2.mTWLV(function3EszJ2B0a);
                    objSgXstV8 = sFMiYa2.sgXstV();
                    if (zMTWLV3) {
                        z23 = z17;
                        Function1 function16 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.VI3TfJlk
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return LksRT6.fk0tr(z23, list3, fjjWA4N3, fjjWA4N2, i27, w7Cnq5Osx7Pl0E, jUYRSwDm, message, fjjWA4N, z18, lksRT6, function1AXYSYCVY, kph7zx6, vVpVRy3, function3ELbhX59K, function3EszJ2B0a, str, (androidx.compose.foundation.lazy.LksRT6) obj);
                            }
                        };
                        sFMiYa2 = sFMiYa2;
                        sFMiYa2.z3luKc(function16);
                        objSgXstV8 = function16;
                    } else {
                        z23 = z17;
                        Function1 function17 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.VI3TfJlk
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return LksRT6.fk0tr(z23, list3, fjjWA4N3, fjjWA4N2, i27, w7Cnq5Osx7Pl0E, jUYRSwDm, message, fjjWA4N, z18, lksRT6, function1AXYSYCVY, kph7zx6, vVpVRy3, function3ELbhX59K, function3EszJ2B0a, str, (androidx.compose.foundation.lazy.LksRT6) obj);
                            }
                        };
                        sFMiYa2 = sFMiYa2;
                        sFMiYa2.z3luKc(function17);
                        objSgXstV8 = function17;
                    }
                    sFMiYa2.uYRSwDm();
                    androidx.compose.runtime.SFMiYa sFMiYa12 = sFMiYa2;
                    androidx.compose.foundation.lazy.AAnYcst.aXYSYCVY(jqavhETQUrp9, pGzD6265ELbhX59K, null, false, interfaceC0355N1vNRFSdMTWLV9, interfaceC0503RFQ3AA8Rjljd6i9, null, false, (Function1) objSgXstV8, sFMiYa12, 221190, 204);
                    sFMiYa3 = sFMiYa12;
                    sFMiYa3.dUI84();
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                    z24 = z23;
                    z25 = z215;
                    vVpVRy4 = vVpVRy13;
                    z26 = z18;
                    jqavh4 = jqavh13;
                    list4 = list13;
                }
                oTtpwHNyeBEo = sFMiYa3.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Gyx10a
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return LksRT6.egsKh(jqavh4, message, z25, z26, list4, vVpVRy4, z24, callbacks, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 24576;
            list2 = list;
            i17 = i11 & 32;
            if (i17 != 0) {
                i12 |= 196608;
                vVpVRy2 = vVpVRy;
            } else {
                vVpVRy2 = vVpVRy;
                if ((i10 & 196608) == 0) {
                    if (sFMiYaMK94T.mTWLV(vVpVRy2)) {
                        i18 = 131072;
                    } else {
                        i18 = 65536;
                    }
                    i12 |= i18;
                }
            }
            i19 = i11 & 64;
            if (i19 != 0) {
                i12 |= 1572864;
                z14 = z12;
            } else {
                z14 = z12;
                if ((i10 & 1572864) == 0) {
                    if (sFMiYaMK94T.rtsRj(z14)) {
                        i20 = 1048576;
                    } else {
                        i20 = 524288;
                    }
                    i12 |= i20;
                }
            }
            if ((i11 & 128) != 0) {
                i12 |= 12582912;
            } else if ((i10 & 12582912) == 0) {
                if (sFMiYaMK94T.mTWLV(callbacks)) {
                    i21 = 8388608;
                } else {
                    i21 = 4194304;
                }
                i12 |= i21;
            }
            if ((4793491 & i12) == 4793490) {
                if (i28 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i29 != 0) {
                    z15 = false;
                } else {
                    z15 = z10;
                }
                if (i13 != 0) {
                    z16 = true;
                } else {
                    z16 = z13;
                }
                if (i15 != 0) {
                    list2 = null;
                }
                if (i17 != 0) {
                    vVpVRy2 = p504qf.VVpVRy.TYPE_A_MESSAGE;
                }
                p504qf.VVpVRy vVpVRy14 = vVpVRy2;
                if (i19 != 0) {
                    z17 = false;
                } else {
                    z17 = z14;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1612217974, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.AddMessageComponent (AddMessageComponent.kt:82)");
                }
                function3ELbhX59K = callbacks.eLbhX59K();
                function1AXYSYCVY = callbacks.aXYSYCVY();
                function3EszJ2B0a = callbacks.eszJ2B0a();
                Function2 function2ZDWsfFRp10 = callbacks.zDWsfFRp();
                int[] iArr10 = HicDZW.eszJ2B0a;
                i22 = iArr10[vVpVRy14.ordinal()];
                if (i22 == 1) {
                    i23 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_add_a_note_cta;
                } else {
                    if (i22 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i23 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_type_a_message_cta;
                }
                str = "+ " + yse280u.JQAVH.aXYSYCVY(i23, sFMiYaMK94T, 0);
                i24 = iArr10[vVpVRy14.ordinal()];
                if (i24 == 1) {
                    i25 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_select_or_add_message;
                } else {
                    if (i24 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i25 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_select_or_type_message;
                }
                String strAXYSYCVY10 = yse280u.JQAVH.aXYSYCVY(i25, sFMiYaMK94T, 0);
                sFMiYaMK94T.rJCQt16(-988425285);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl10 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl10);
                    objSgXstV = fjjWA4NIvfTYNl10;
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-988423370);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new androidx.compose.ui.focus.LksRT6();
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                lksRT6 = (androidx.compose.ui.focus.LksRT6) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                kph7zx6 = (androidx.compose.ui.platform.KPH7ZX6) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.mTWLV());
                vVpVRy3 = (androidx.compose.ui.focus.VVpVRy) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.osx7Pl0E());
                boolean z216 = z15;
                jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0);
                float f19 = 16;
                z18 = z16;
                w7Cnq5Osx7Pl0E = r11p5ikb.GU39Hcg.osx7Pl0E(fxz8mb.GU39Hcg.qLLw0g(f19), fxz8mb.GU39Hcg.qLLw0g(f19), fxz8mb.GU39Hcg.qLLw0g(0), fxz8mb.GU39Hcg.qLLw0g(f19));
                sFMiYaMK94T.rJCQt16(-988410077);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(null, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-988407878);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                fjjWA4N3 = (androidx.compose.runtime.FjjWA4N) objSgXstV4;
                sFMiYaMK94T.uYRSwDm();
                pGzD6265ELbhX59K = androidx.compose.foundation.lazy.AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
                String strCeTXybVl10 = ceTXybVl(fjjWA4N2);
                boolean zWtGiK9b10 = wtGiK9b(fjjWA4N);
                sFMiYaMK94T.rJCQt16(-988394601);
                boolean zMTWLV13 = sFMiYaMK94T.mTWLV(strCeTXybVl10) | sFMiYaMK94T.mTWLV(list2) | sFMiYaMK94T.rtsRj(zWtGiK9b10);
                i26 = i12 & 112;
                if (i26 == 32) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                z20 = zMTWLV13 | z19;
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (z20) {
                    objSgXstV5 = Pp7Xv6vv.zPJpxWz(list2, ceTXybVl(fjjWA4N2), wtGiK9b(fjjWA4N), message);
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                } else {
                    objSgXstV5 = Pp7Xv6vv.zPJpxWz(list2, ceTXybVl(fjjWA4N2), wtGiK9b(fjjWA4N), message);
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                list3 = (List) objSgXstV5;
                sFMiYaMK94T.uYRSwDm();
                Pp7Xv6vv.eLbhX59K(list3, function2ZDWsfFRp10, sFMiYaMK94T, 0);
                sFMiYaMK94T.rJCQt16(-988379225);
                zMTWLV = sFMiYaMK94T.mTWLV(list2);
                objSgXstV6 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    if (list2 != null) {
                        strJoinToString$default = "";
                    } else {
                        strJoinToString$default = "";
                    }
                    objSgXstV6 = strJoinToString$default;
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                } else {
                    if (list2 != null) {
                        strJoinToString$default = "";
                    } else {
                        strJoinToString$default = "";
                    }
                    objSgXstV6 = strJoinToString$default;
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                }
                str2 = (String) objSgXstV6;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-988374125);
                zMTWLV2 = sFMiYaMK94T.mTWLV(str2) | sFMiYaMK94T.mTWLV(pGzD6265ELbhX59K);
                objSgXstV7 = sFMiYaMK94T.sgXstV();
                if (zMTWLV2) {
                    objSgXstV7 = new MY3jR(str2, pGzD6265ELbhX59K, null);
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                } else {
                    objSgXstV7 = new MY3jR(str2, pGzD6265ELbhX59K, null);
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(str2, (Function2) objSgXstV7, sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH jqavhOZ7qYn10 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd10 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn10 = n1vNRFSd10.oZ7qYn();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR110 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavh14 = jqavh3;
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a10 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn10, mY3jR110.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp10 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E10 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn10);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR111 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR111.eszJ2B0a();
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
                List list14 = list2;
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a10, mY3jR111.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp10, mY3jR111.dUI84());
                function2AXYSYCVY = mY3jR111.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E10, mY3jR111.osx7Pl0E());
                i27 = 250;
                androidx.compose.animation.HicDZW.zDWsfFRp(androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a, z216, null, androidx.compose.animation.Jg4Z0Io9.yxejkub(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), 0.0f, 2, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), mY3jR110.q1ORKN(), false, null, 12, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, null, 6, null), 0.0f, 2, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), mY3jR110.q1ORKN(), false, null, 12, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-2112445828, true, new AAnYcst(strAXYSYCVY10), sFMiYaMK94T, 54), sFMiYaMK94T, ((i12 >> 3) & 112) | 1572870, 18);
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.ui.JQAVH jqavhETQUrp10 = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null);
                androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd interfaceC0355N1vNRFSdMTWLV10 = n1vNRFSd10.mTWLV(fxz8mb.GU39Hcg.qLLw0g(8), mY3jR110.dUI84());
                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i10 = mY3jR110.rjljd6i();
                sFMiYa2.rJCQt16(585198429);
                if ((3670016 & i12) == 1048576) {
                    z21 = true;
                } else {
                    z21 = false;
                }
                boolean zANB31q10 = z21 | sFMiYa2.aNB31q(list3) | sFMiYa2.mTWLV(w7Cnq5Osx7Pl0E) | sFMiYa2.bsO5Vo(jUYRSwDm);
                if (i26 == 32) {
                    z22 = true;
                } else {
                    z22 = false;
                }
                zMTWLV3 = zANB31q10 | z22 | ((i12 & 7168) == 2048) | sFMiYa2.mTWLV(function1AXYSYCVY) | sFMiYa2.mTWLV(kph7zx6) | sFMiYa2.aNB31q(vVpVRy3) | sFMiYa2.mTWLV(function3ELbhX59K) | sFMiYa2.mTWLV(str) | sFMiYa2.mTWLV(function3EszJ2B0a);
                objSgXstV8 = sFMiYa2.sgXstV();
                if (zMTWLV3) {
                    z23 = z17;
                    Function1 function18 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.VI3TfJlk
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LksRT6.fk0tr(z23, list3, fjjWA4N3, fjjWA4N2, i27, w7Cnq5Osx7Pl0E, jUYRSwDm, message, fjjWA4N, z18, lksRT6, function1AXYSYCVY, kph7zx6, vVpVRy3, function3ELbhX59K, function3EszJ2B0a, str, (androidx.compose.foundation.lazy.LksRT6) obj);
                        }
                    };
                    sFMiYa2 = sFMiYa2;
                    sFMiYa2.z3luKc(function18);
                    objSgXstV8 = function18;
                } else {
                    z23 = z17;
                    Function1 function19 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.VI3TfJlk
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LksRT6.fk0tr(z23, list3, fjjWA4N3, fjjWA4N2, i27, w7Cnq5Osx7Pl0E, jUYRSwDm, message, fjjWA4N, z18, lksRT6, function1AXYSYCVY, kph7zx6, vVpVRy3, function3ELbhX59K, function3EszJ2B0a, str, (androidx.compose.foundation.lazy.LksRT6) obj);
                        }
                    };
                    sFMiYa2 = sFMiYa2;
                    sFMiYa2.z3luKc(function19);
                    objSgXstV8 = function19;
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.runtime.SFMiYa sFMiYa13 = sFMiYa2;
                androidx.compose.foundation.lazy.AAnYcst.aXYSYCVY(jqavhETQUrp10, pGzD6265ELbhX59K, null, false, interfaceC0355N1vNRFSdMTWLV10, interfaceC0503RFQ3AA8Rjljd6i10, null, false, (Function1) objSgXstV8, sFMiYa13, 221190, 204);
                sFMiYa3 = sFMiYa13;
                sFMiYa3.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                z24 = z23;
                z25 = z216;
                vVpVRy4 = vVpVRy14;
                z26 = z18;
                jqavh4 = jqavh14;
                list4 = list14;
            } else {
                if (i28 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i29 != 0) {
                    z15 = false;
                } else {
                    z15 = z10;
                }
                if (i13 != 0) {
                    z16 = true;
                } else {
                    z16 = z13;
                }
                if (i15 != 0) {
                    list2 = null;
                }
                if (i17 != 0) {
                    vVpVRy2 = p504qf.VVpVRy.TYPE_A_MESSAGE;
                }
                p504qf.VVpVRy vVpVRy15 = vVpVRy2;
                if (i19 != 0) {
                    z17 = false;
                } else {
                    z17 = z14;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1612217974, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.AddMessageComponent (AddMessageComponent.kt:82)");
                }
                function3ELbhX59K = callbacks.eLbhX59K();
                function1AXYSYCVY = callbacks.aXYSYCVY();
                function3EszJ2B0a = callbacks.eszJ2B0a();
                Function2 function2ZDWsfFRp11 = callbacks.zDWsfFRp();
                int[] iArr11 = HicDZW.eszJ2B0a;
                i22 = iArr11[vVpVRy15.ordinal()];
                if (i22 == 1) {
                    i23 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_add_a_note_cta;
                } else {
                    if (i22 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i23 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_type_a_message_cta;
                }
                str = "+ " + yse280u.JQAVH.aXYSYCVY(i23, sFMiYaMK94T, 0);
                i24 = iArr11[vVpVRy15.ordinal()];
                if (i24 == 1) {
                    i25 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_select_or_add_message;
                } else {
                    if (i24 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i25 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_select_or_type_message;
                }
                String strAXYSYCVY11 = yse280u.JQAVH.aXYSYCVY(i25, sFMiYaMK94T, 0);
                sFMiYaMK94T.rJCQt16(-988425285);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl11 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl11);
                    objSgXstV = fjjWA4NIvfTYNl11;
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-988423370);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new androidx.compose.ui.focus.LksRT6();
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                lksRT6 = (androidx.compose.ui.focus.LksRT6) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                kph7zx6 = (androidx.compose.ui.platform.KPH7ZX6) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.mTWLV());
                vVpVRy3 = (androidx.compose.ui.focus.VVpVRy) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.osx7Pl0E());
                boolean z217 = z15;
                jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0);
                float f110 = 16;
                z18 = z16;
                w7Cnq5Osx7Pl0E = r11p5ikb.GU39Hcg.osx7Pl0E(fxz8mb.GU39Hcg.qLLw0g(f110), fxz8mb.GU39Hcg.qLLw0g(f110), fxz8mb.GU39Hcg.qLLw0g(0), fxz8mb.GU39Hcg.qLLw0g(f110));
                sFMiYaMK94T.rJCQt16(-988410077);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(null, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-988407878);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                fjjWA4N3 = (androidx.compose.runtime.FjjWA4N) objSgXstV4;
                sFMiYaMK94T.uYRSwDm();
                pGzD6265ELbhX59K = androidx.compose.foundation.lazy.AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
                String strCeTXybVl11 = ceTXybVl(fjjWA4N2);
                boolean zWtGiK9b11 = wtGiK9b(fjjWA4N);
                sFMiYaMK94T.rJCQt16(-988394601);
                boolean zMTWLV14 = sFMiYaMK94T.mTWLV(strCeTXybVl11) | sFMiYaMK94T.mTWLV(list2) | sFMiYaMK94T.rtsRj(zWtGiK9b11);
                i26 = i12 & 112;
                if (i26 == 32) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                z20 = zMTWLV14 | z19;
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (z20) {
                    objSgXstV5 = Pp7Xv6vv.zPJpxWz(list2, ceTXybVl(fjjWA4N2), wtGiK9b(fjjWA4N), message);
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                } else {
                    objSgXstV5 = Pp7Xv6vv.zPJpxWz(list2, ceTXybVl(fjjWA4N2), wtGiK9b(fjjWA4N), message);
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                list3 = (List) objSgXstV5;
                sFMiYaMK94T.uYRSwDm();
                Pp7Xv6vv.eLbhX59K(list3, function2ZDWsfFRp11, sFMiYaMK94T, 0);
                sFMiYaMK94T.rJCQt16(-988379225);
                zMTWLV = sFMiYaMK94T.mTWLV(list2);
                objSgXstV6 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    if (list2 != null) {
                        strJoinToString$default = "";
                    } else {
                        strJoinToString$default = "";
                    }
                    objSgXstV6 = strJoinToString$default;
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                } else {
                    if (list2 != null) {
                        strJoinToString$default = "";
                    } else {
                        strJoinToString$default = "";
                    }
                    objSgXstV6 = strJoinToString$default;
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                }
                str2 = (String) objSgXstV6;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-988374125);
                zMTWLV2 = sFMiYaMK94T.mTWLV(str2) | sFMiYaMK94T.mTWLV(pGzD6265ELbhX59K);
                objSgXstV7 = sFMiYaMK94T.sgXstV();
                if (zMTWLV2) {
                    objSgXstV7 = new MY3jR(str2, pGzD6265ELbhX59K, null);
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                } else {
                    objSgXstV7 = new MY3jR(str2, pGzD6265ELbhX59K, null);
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(str2, (Function2) objSgXstV7, sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH jqavhOZ7qYn11 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd11 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn11 = n1vNRFSd11.oZ7qYn();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR112 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavh15 = jqavh3;
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a11 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn11, mY3jR112.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp11 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E11 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn11);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR113 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR113.eszJ2B0a();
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
                List list15 = list2;
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a11, mY3jR113.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp11, mY3jR113.dUI84());
                function2AXYSYCVY = mY3jR113.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E11, mY3jR113.osx7Pl0E());
                i27 = 250;
                androidx.compose.animation.HicDZW.zDWsfFRp(androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a, z217, null, androidx.compose.animation.Jg4Z0Io9.yxejkub(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), 0.0f, 2, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), mY3jR112.q1ORKN(), false, null, 12, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, null, 6, null), 0.0f, 2, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), mY3jR112.q1ORKN(), false, null, 12, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-2112445828, true, new AAnYcst(strAXYSYCVY11), sFMiYaMK94T, 54), sFMiYaMK94T, ((i12 >> 3) & 112) | 1572870, 18);
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.ui.JQAVH jqavhETQUrp11 = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null);
                androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd interfaceC0355N1vNRFSdMTWLV11 = n1vNRFSd11.mTWLV(fxz8mb.GU39Hcg.qLLw0g(8), mY3jR112.dUI84());
                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i11 = mY3jR112.rjljd6i();
                sFMiYa2.rJCQt16(585198429);
                if ((3670016 & i12) == 1048576) {
                    z21 = true;
                } else {
                    z21 = false;
                }
                boolean zANB31q11 = z21 | sFMiYa2.aNB31q(list3) | sFMiYa2.mTWLV(w7Cnq5Osx7Pl0E) | sFMiYa2.bsO5Vo(jUYRSwDm);
                if (i26 == 32) {
                    z22 = true;
                } else {
                    z22 = false;
                }
                zMTWLV3 = zANB31q11 | z22 | ((i12 & 7168) == 2048) | sFMiYa2.mTWLV(function1AXYSYCVY) | sFMiYa2.mTWLV(kph7zx6) | sFMiYa2.aNB31q(vVpVRy3) | sFMiYa2.mTWLV(function3ELbhX59K) | sFMiYa2.mTWLV(str) | sFMiYa2.mTWLV(function3EszJ2B0a);
                objSgXstV8 = sFMiYa2.sgXstV();
                if (zMTWLV3) {
                    z23 = z17;
                    Function1 function110 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.VI3TfJlk
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LksRT6.fk0tr(z23, list3, fjjWA4N3, fjjWA4N2, i27, w7Cnq5Osx7Pl0E, jUYRSwDm, message, fjjWA4N, z18, lksRT6, function1AXYSYCVY, kph7zx6, vVpVRy3, function3ELbhX59K, function3EszJ2B0a, str, (androidx.compose.foundation.lazy.LksRT6) obj);
                        }
                    };
                    sFMiYa2 = sFMiYa2;
                    sFMiYa2.z3luKc(function110);
                    objSgXstV8 = function110;
                } else {
                    z23 = z17;
                    Function1 function111 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.VI3TfJlk
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LksRT6.fk0tr(z23, list3, fjjWA4N3, fjjWA4N2, i27, w7Cnq5Osx7Pl0E, jUYRSwDm, message, fjjWA4N, z18, lksRT6, function1AXYSYCVY, kph7zx6, vVpVRy3, function3ELbhX59K, function3EszJ2B0a, str, (androidx.compose.foundation.lazy.LksRT6) obj);
                        }
                    };
                    sFMiYa2 = sFMiYa2;
                    sFMiYa2.z3luKc(function111);
                    objSgXstV8 = function111;
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.runtime.SFMiYa sFMiYa14 = sFMiYa2;
                androidx.compose.foundation.lazy.AAnYcst.aXYSYCVY(jqavhETQUrp11, pGzD6265ELbhX59K, null, false, interfaceC0355N1vNRFSdMTWLV11, interfaceC0503RFQ3AA8Rjljd6i11, null, false, (Function1) objSgXstV8, sFMiYa14, 221190, 204);
                sFMiYa3 = sFMiYa14;
                sFMiYa3.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                z24 = z23;
                z25 = z217;
                vVpVRy4 = vVpVRy15;
                z26 = z18;
                jqavh4 = jqavh15;
                list4 = list15;
            }
            oTtpwHNyeBEo = sFMiYa3.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Gyx10a
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return LksRT6.egsKh(jqavh4, message, z25, z26, list4, vVpVRy4, z24, callbacks, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 3072;
        z13 = z11;
        i15 = i11 & 16;
        if (i15 != 0) {
            if ((i10 & 24576) == 0) {
                list2 = list;
                if (sFMiYaMK94T.aNB31q(list2)) {
                    i16 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i16 = 8192;
                }
                i12 |= i16;
            }
            i17 = i11 & 32;
            if (i17 != 0) {
                i12 |= 196608;
                vVpVRy2 = vVpVRy;
            } else {
                vVpVRy2 = vVpVRy;
                if ((i10 & 196608) == 0) {
                    if (sFMiYaMK94T.mTWLV(vVpVRy2)) {
                        i18 = 131072;
                    } else {
                        i18 = 65536;
                    }
                    i12 |= i18;
                }
            }
            i19 = i11 & 64;
            if (i19 != 0) {
                i12 |= 1572864;
                z14 = z12;
            } else {
                z14 = z12;
                if ((i10 & 1572864) == 0) {
                    if (sFMiYaMK94T.rtsRj(z14)) {
                        i20 = 1048576;
                    } else {
                        i20 = 524288;
                    }
                    i12 |= i20;
                }
            }
            if ((i11 & 128) != 0) {
                i12 |= 12582912;
            } else if ((i10 & 12582912) == 0) {
                if (sFMiYaMK94T.mTWLV(callbacks)) {
                    i21 = 8388608;
                } else {
                    i21 = 4194304;
                }
                i12 |= i21;
            }
            if ((4793491 & i12) == 4793490) {
                if (i28 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i29 != 0) {
                    z15 = false;
                } else {
                    z15 = z10;
                }
                if (i13 != 0) {
                    z16 = true;
                } else {
                    z16 = z13;
                }
                if (i15 != 0) {
                    list2 = null;
                }
                if (i17 != 0) {
                    vVpVRy2 = p504qf.VVpVRy.TYPE_A_MESSAGE;
                }
                p504qf.VVpVRy vVpVRy16 = vVpVRy2;
                if (i19 != 0) {
                    z17 = false;
                } else {
                    z17 = z14;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1612217974, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.AddMessageComponent (AddMessageComponent.kt:82)");
                }
                function3ELbhX59K = callbacks.eLbhX59K();
                function1AXYSYCVY = callbacks.aXYSYCVY();
                function3EszJ2B0a = callbacks.eszJ2B0a();
                Function2 function2ZDWsfFRp12 = callbacks.zDWsfFRp();
                int[] iArr12 = HicDZW.eszJ2B0a;
                i22 = iArr12[vVpVRy16.ordinal()];
                if (i22 == 1) {
                    i23 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_add_a_note_cta;
                } else {
                    if (i22 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i23 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_type_a_message_cta;
                }
                str = "+ " + yse280u.JQAVH.aXYSYCVY(i23, sFMiYaMK94T, 0);
                i24 = iArr12[vVpVRy16.ordinal()];
                if (i24 == 1) {
                    i25 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_select_or_add_message;
                } else {
                    if (i24 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i25 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_select_or_type_message;
                }
                String strAXYSYCVY12 = yse280u.JQAVH.aXYSYCVY(i25, sFMiYaMK94T, 0);
                sFMiYaMK94T.rJCQt16(-988425285);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl12 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl12);
                    objSgXstV = fjjWA4NIvfTYNl12;
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-988423370);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new androidx.compose.ui.focus.LksRT6();
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                lksRT6 = (androidx.compose.ui.focus.LksRT6) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                kph7zx6 = (androidx.compose.ui.platform.KPH7ZX6) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.mTWLV());
                vVpVRy3 = (androidx.compose.ui.focus.VVpVRy) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.osx7Pl0E());
                boolean z218 = z15;
                jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0);
                float f111 = 16;
                z18 = z16;
                w7Cnq5Osx7Pl0E = r11p5ikb.GU39Hcg.osx7Pl0E(fxz8mb.GU39Hcg.qLLw0g(f111), fxz8mb.GU39Hcg.qLLw0g(f111), fxz8mb.GU39Hcg.qLLw0g(0), fxz8mb.GU39Hcg.qLLw0g(f111));
                sFMiYaMK94T.rJCQt16(-988410077);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(null, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-988407878);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                fjjWA4N3 = (androidx.compose.runtime.FjjWA4N) objSgXstV4;
                sFMiYaMK94T.uYRSwDm();
                pGzD6265ELbhX59K = androidx.compose.foundation.lazy.AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
                String strCeTXybVl12 = ceTXybVl(fjjWA4N2);
                boolean zWtGiK9b12 = wtGiK9b(fjjWA4N);
                sFMiYaMK94T.rJCQt16(-988394601);
                boolean zMTWLV15 = sFMiYaMK94T.mTWLV(strCeTXybVl12) | sFMiYaMK94T.mTWLV(list2) | sFMiYaMK94T.rtsRj(zWtGiK9b12);
                i26 = i12 & 112;
                if (i26 == 32) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                z20 = zMTWLV15 | z19;
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (z20) {
                    objSgXstV5 = Pp7Xv6vv.zPJpxWz(list2, ceTXybVl(fjjWA4N2), wtGiK9b(fjjWA4N), message);
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                } else {
                    objSgXstV5 = Pp7Xv6vv.zPJpxWz(list2, ceTXybVl(fjjWA4N2), wtGiK9b(fjjWA4N), message);
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                list3 = (List) objSgXstV5;
                sFMiYaMK94T.uYRSwDm();
                Pp7Xv6vv.eLbhX59K(list3, function2ZDWsfFRp12, sFMiYaMK94T, 0);
                sFMiYaMK94T.rJCQt16(-988379225);
                zMTWLV = sFMiYaMK94T.mTWLV(list2);
                objSgXstV6 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    if (list2 != null) {
                        strJoinToString$default = "";
                    } else {
                        strJoinToString$default = "";
                    }
                    objSgXstV6 = strJoinToString$default;
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                } else {
                    if (list2 != null) {
                        strJoinToString$default = "";
                    } else {
                        strJoinToString$default = "";
                    }
                    objSgXstV6 = strJoinToString$default;
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                }
                str2 = (String) objSgXstV6;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-988374125);
                zMTWLV2 = sFMiYaMK94T.mTWLV(str2) | sFMiYaMK94T.mTWLV(pGzD6265ELbhX59K);
                objSgXstV7 = sFMiYaMK94T.sgXstV();
                if (zMTWLV2) {
                    objSgXstV7 = new MY3jR(str2, pGzD6265ELbhX59K, null);
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                } else {
                    objSgXstV7 = new MY3jR(str2, pGzD6265ELbhX59K, null);
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(str2, (Function2) objSgXstV7, sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH jqavhOZ7qYn12 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd12 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn12 = n1vNRFSd12.oZ7qYn();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR114 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavh16 = jqavh3;
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a12 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn12, mY3jR114.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp12 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E12 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn12);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR115 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR115.eszJ2B0a();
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
                List list16 = list2;
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a12, mY3jR115.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp12, mY3jR115.dUI84());
                function2AXYSYCVY = mY3jR115.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E12, mY3jR115.osx7Pl0E());
                i27 = 250;
                androidx.compose.animation.HicDZW.zDWsfFRp(androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a, z218, null, androidx.compose.animation.Jg4Z0Io9.yxejkub(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), 0.0f, 2, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), mY3jR114.q1ORKN(), false, null, 12, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, null, 6, null), 0.0f, 2, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), mY3jR114.q1ORKN(), false, null, 12, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-2112445828, true, new AAnYcst(strAXYSYCVY12), sFMiYaMK94T, 54), sFMiYaMK94T, ((i12 >> 3) & 112) | 1572870, 18);
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.ui.JQAVH jqavhETQUrp12 = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null);
                androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd interfaceC0355N1vNRFSdMTWLV12 = n1vNRFSd12.mTWLV(fxz8mb.GU39Hcg.qLLw0g(8), mY3jR114.dUI84());
                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i12 = mY3jR114.rjljd6i();
                sFMiYa2.rJCQt16(585198429);
                if ((3670016 & i12) == 1048576) {
                    z21 = true;
                } else {
                    z21 = false;
                }
                boolean zANB31q12 = z21 | sFMiYa2.aNB31q(list3) | sFMiYa2.mTWLV(w7Cnq5Osx7Pl0E) | sFMiYa2.bsO5Vo(jUYRSwDm);
                if (i26 == 32) {
                    z22 = true;
                } else {
                    z22 = false;
                }
                zMTWLV3 = zANB31q12 | z22 | ((i12 & 7168) == 2048) | sFMiYa2.mTWLV(function1AXYSYCVY) | sFMiYa2.mTWLV(kph7zx6) | sFMiYa2.aNB31q(vVpVRy3) | sFMiYa2.mTWLV(function3ELbhX59K) | sFMiYa2.mTWLV(str) | sFMiYa2.mTWLV(function3EszJ2B0a);
                objSgXstV8 = sFMiYa2.sgXstV();
                if (zMTWLV3) {
                    z23 = z17;
                    Function1 function112 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.VI3TfJlk
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LksRT6.fk0tr(z23, list3, fjjWA4N3, fjjWA4N2, i27, w7Cnq5Osx7Pl0E, jUYRSwDm, message, fjjWA4N, z18, lksRT6, function1AXYSYCVY, kph7zx6, vVpVRy3, function3ELbhX59K, function3EszJ2B0a, str, (androidx.compose.foundation.lazy.LksRT6) obj);
                        }
                    };
                    sFMiYa2 = sFMiYa2;
                    sFMiYa2.z3luKc(function112);
                    objSgXstV8 = function112;
                } else {
                    z23 = z17;
                    Function1 function113 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.VI3TfJlk
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LksRT6.fk0tr(z23, list3, fjjWA4N3, fjjWA4N2, i27, w7Cnq5Osx7Pl0E, jUYRSwDm, message, fjjWA4N, z18, lksRT6, function1AXYSYCVY, kph7zx6, vVpVRy3, function3ELbhX59K, function3EszJ2B0a, str, (androidx.compose.foundation.lazy.LksRT6) obj);
                        }
                    };
                    sFMiYa2 = sFMiYa2;
                    sFMiYa2.z3luKc(function113);
                    objSgXstV8 = function113;
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.runtime.SFMiYa sFMiYa15 = sFMiYa2;
                androidx.compose.foundation.lazy.AAnYcst.aXYSYCVY(jqavhETQUrp12, pGzD6265ELbhX59K, null, false, interfaceC0355N1vNRFSdMTWLV12, interfaceC0503RFQ3AA8Rjljd6i12, null, false, (Function1) objSgXstV8, sFMiYa15, 221190, 204);
                sFMiYa3 = sFMiYa15;
                sFMiYa3.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                z24 = z23;
                z25 = z218;
                vVpVRy4 = vVpVRy16;
                z26 = z18;
                jqavh4 = jqavh16;
                list4 = list16;
            } else {
                if (i28 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (i29 != 0) {
                    z15 = false;
                } else {
                    z15 = z10;
                }
                if (i13 != 0) {
                    z16 = true;
                } else {
                    z16 = z13;
                }
                if (i15 != 0) {
                    list2 = null;
                }
                if (i17 != 0) {
                    vVpVRy2 = p504qf.VVpVRy.TYPE_A_MESSAGE;
                }
                p504qf.VVpVRy vVpVRy17 = vVpVRy2;
                if (i19 != 0) {
                    z17 = false;
                } else {
                    z17 = z14;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1612217974, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.AddMessageComponent (AddMessageComponent.kt:82)");
                }
                function3ELbhX59K = callbacks.eLbhX59K();
                function1AXYSYCVY = callbacks.aXYSYCVY();
                function3EszJ2B0a = callbacks.eszJ2B0a();
                Function2 function2ZDWsfFRp13 = callbacks.zDWsfFRp();
                int[] iArr13 = HicDZW.eszJ2B0a;
                i22 = iArr13[vVpVRy17.ordinal()];
                if (i22 == 1) {
                    i23 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_add_a_note_cta;
                } else {
                    if (i22 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i23 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_type_a_message_cta;
                }
                str = "+ " + yse280u.JQAVH.aXYSYCVY(i23, sFMiYaMK94T, 0);
                i24 = iArr13[vVpVRy17.ordinal()];
                if (i24 == 1) {
                    i25 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_select_or_add_message;
                } else {
                    if (i24 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    i25 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_select_or_type_message;
                }
                String strAXYSYCVY13 = yse280u.JQAVH.aXYSYCVY(i25, sFMiYaMK94T, 0);
                sFMiYaMK94T.rJCQt16(-988425285);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl13 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl13);
                    objSgXstV = fjjWA4NIvfTYNl13;
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-988423370);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new androidx.compose.ui.focus.LksRT6();
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                lksRT6 = (androidx.compose.ui.focus.LksRT6) objSgXstV2;
                sFMiYaMK94T.uYRSwDm();
                kph7zx6 = (androidx.compose.ui.platform.KPH7ZX6) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.mTWLV());
                vVpVRy3 = (androidx.compose.ui.focus.VVpVRy) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.osx7Pl0E());
                boolean z219 = z15;
                jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0);
                float f112 = 16;
                z18 = z16;
                w7Cnq5Osx7Pl0E = r11p5ikb.GU39Hcg.osx7Pl0E(fxz8mb.GU39Hcg.qLLw0g(f112), fxz8mb.GU39Hcg.qLLw0g(f112), fxz8mb.GU39Hcg.qLLw0g(0), fxz8mb.GU39Hcg.qLLw0g(f112));
                sFMiYaMK94T.rJCQt16(-988410077);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(null, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-988407878);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                fjjWA4N3 = (androidx.compose.runtime.FjjWA4N) objSgXstV4;
                sFMiYaMK94T.uYRSwDm();
                pGzD6265ELbhX59K = androidx.compose.foundation.lazy.AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
                String strCeTXybVl13 = ceTXybVl(fjjWA4N2);
                boolean zWtGiK9b13 = wtGiK9b(fjjWA4N);
                sFMiYaMK94T.rJCQt16(-988394601);
                boolean zMTWLV16 = sFMiYaMK94T.mTWLV(strCeTXybVl13) | sFMiYaMK94T.mTWLV(list2) | sFMiYaMK94T.rtsRj(zWtGiK9b13);
                i26 = i12 & 112;
                if (i26 == 32) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                z20 = zMTWLV16 | z19;
                objSgXstV5 = sFMiYaMK94T.sgXstV();
                if (z20) {
                    objSgXstV5 = Pp7Xv6vv.zPJpxWz(list2, ceTXybVl(fjjWA4N2), wtGiK9b(fjjWA4N), message);
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                } else {
                    objSgXstV5 = Pp7Xv6vv.zPJpxWz(list2, ceTXybVl(fjjWA4N2), wtGiK9b(fjjWA4N), message);
                    sFMiYaMK94T.z3luKc(objSgXstV5);
                }
                list3 = (List) objSgXstV5;
                sFMiYaMK94T.uYRSwDm();
                Pp7Xv6vv.eLbhX59K(list3, function2ZDWsfFRp13, sFMiYaMK94T, 0);
                sFMiYaMK94T.rJCQt16(-988379225);
                zMTWLV = sFMiYaMK94T.mTWLV(list2);
                objSgXstV6 = sFMiYaMK94T.sgXstV();
                if (zMTWLV) {
                    if (list2 != null) {
                        strJoinToString$default = "";
                    } else {
                        strJoinToString$default = "";
                    }
                    objSgXstV6 = strJoinToString$default;
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                } else {
                    if (list2 != null) {
                        strJoinToString$default = "";
                    } else {
                        strJoinToString$default = "";
                    }
                    objSgXstV6 = strJoinToString$default;
                    sFMiYaMK94T.z3luKc(objSgXstV6);
                }
                str2 = (String) objSgXstV6;
                sFMiYaMK94T.uYRSwDm();
                sFMiYaMK94T.rJCQt16(-988374125);
                zMTWLV2 = sFMiYaMK94T.mTWLV(str2) | sFMiYaMK94T.mTWLV(pGzD6265ELbhX59K);
                objSgXstV7 = sFMiYaMK94T.sgXstV();
                if (zMTWLV2) {
                    objSgXstV7 = new MY3jR(str2, pGzD6265ELbhX59K, null);
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                } else {
                    objSgXstV7 = new MY3jR(str2, pGzD6265ELbhX59K, null);
                    sFMiYaMK94T.z3luKc(objSgXstV7);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(str2, (Function2) objSgXstV7, sFMiYaMK94T, 0);
                androidx.compose.ui.JQAVH jqavhOZ7qYn13 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd13 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn13 = n1vNRFSd13.oZ7qYn();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR116 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavh17 = jqavh3;
                androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a13 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn13, mY3jR116.qLLw0g(), sFMiYaMK94T, 0);
                iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp13 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E13 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn13);
                androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR117 = androidx.compose.ui.node.W7Cnq5.dUI84;
                function0EszJ2B0a = mY3jR117.eszJ2B0a();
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
                List list17 = list2;
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a13, mY3jR117.ivfTYNl());
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp13, mY3jR117.dUI84());
                function2AXYSYCVY = mY3jR117.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv()) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                } else {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E13, mY3jR117.osx7Pl0E());
                i27 = 250;
                androidx.compose.animation.HicDZW.zDWsfFRp(androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a, z219, null, androidx.compose.animation.Jg4Z0Io9.yxejkub(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), 0.0f, 2, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), mY3jR116.q1ORKN(), false, null, 12, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, null, 6, null), 0.0f, 2, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), mY3jR116.q1ORKN(), false, null, 12, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-2112445828, true, new AAnYcst(strAXYSYCVY13), sFMiYaMK94T, 54), sFMiYaMK94T, ((i12 >> 3) & 112) | 1572870, 18);
                sFMiYa2 = sFMiYaMK94T;
                androidx.compose.ui.JQAVH jqavhETQUrp13 = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null);
                androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd interfaceC0355N1vNRFSdMTWLV13 = n1vNRFSd13.mTWLV(fxz8mb.GU39Hcg.qLLw0g(8), mY3jR116.dUI84());
                androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i13 = mY3jR116.rjljd6i();
                sFMiYa2.rJCQt16(585198429);
                if ((3670016 & i12) == 1048576) {
                    z21 = true;
                } else {
                    z21 = false;
                }
                boolean zANB31q13 = z21 | sFMiYa2.aNB31q(list3) | sFMiYa2.mTWLV(w7Cnq5Osx7Pl0E) | sFMiYa2.bsO5Vo(jUYRSwDm);
                if (i26 == 32) {
                    z22 = true;
                } else {
                    z22 = false;
                }
                zMTWLV3 = zANB31q13 | z22 | ((i12 & 7168) == 2048) | sFMiYa2.mTWLV(function1AXYSYCVY) | sFMiYa2.mTWLV(kph7zx6) | sFMiYa2.aNB31q(vVpVRy3) | sFMiYa2.mTWLV(function3ELbhX59K) | sFMiYa2.mTWLV(str) | sFMiYa2.mTWLV(function3EszJ2B0a);
                objSgXstV8 = sFMiYa2.sgXstV();
                if (zMTWLV3) {
                    z23 = z17;
                    Function1 function114 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.VI3TfJlk
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LksRT6.fk0tr(z23, list3, fjjWA4N3, fjjWA4N2, i27, w7Cnq5Osx7Pl0E, jUYRSwDm, message, fjjWA4N, z18, lksRT6, function1AXYSYCVY, kph7zx6, vVpVRy3, function3ELbhX59K, function3EszJ2B0a, str, (androidx.compose.foundation.lazy.LksRT6) obj);
                        }
                    };
                    sFMiYa2 = sFMiYa2;
                    sFMiYa2.z3luKc(function114);
                    objSgXstV8 = function114;
                } else {
                    z23 = z17;
                    Function1 function115 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.VI3TfJlk
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LksRT6.fk0tr(z23, list3, fjjWA4N3, fjjWA4N2, i27, w7Cnq5Osx7Pl0E, jUYRSwDm, message, fjjWA4N, z18, lksRT6, function1AXYSYCVY, kph7zx6, vVpVRy3, function3ELbhX59K, function3EszJ2B0a, str, (androidx.compose.foundation.lazy.LksRT6) obj);
                        }
                    };
                    sFMiYa2 = sFMiYa2;
                    sFMiYa2.z3luKc(function115);
                    objSgXstV8 = function115;
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.runtime.SFMiYa sFMiYa16 = sFMiYa2;
                androidx.compose.foundation.lazy.AAnYcst.aXYSYCVY(jqavhETQUrp13, pGzD6265ELbhX59K, null, false, interfaceC0355N1vNRFSdMTWLV13, interfaceC0503RFQ3AA8Rjljd6i13, null, false, (Function1) objSgXstV8, sFMiYa16, 221190, 204);
                sFMiYa3 = sFMiYa16;
                sFMiYa3.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                z24 = z23;
                z25 = z219;
                vVpVRy4 = vVpVRy17;
                z26 = z18;
                jqavh4 = jqavh17;
                list4 = list17;
            }
            oTtpwHNyeBEo = sFMiYa3.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Gyx10a
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return LksRT6.egsKh(jqavh4, message, z25, z26, list4, vVpVRy4, z24, callbacks, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 24576;
        list2 = list;
        i17 = i11 & 32;
        if (i17 != 0) {
            i12 |= 196608;
            vVpVRy2 = vVpVRy;
        } else {
            vVpVRy2 = vVpVRy;
            if ((i10 & 196608) == 0) {
                if (sFMiYaMK94T.mTWLV(vVpVRy2)) {
                    i18 = 131072;
                } else {
                    i18 = 65536;
                }
                i12 |= i18;
            }
        }
        i19 = i11 & 64;
        if (i19 != 0) {
            i12 |= 1572864;
            z14 = z12;
        } else {
            z14 = z12;
            if ((i10 & 1572864) == 0) {
                if (sFMiYaMK94T.rtsRj(z14)) {
                    i20 = 1048576;
                } else {
                    i20 = 524288;
                }
                i12 |= i20;
            }
        }
        if ((i11 & 128) != 0) {
            i12 |= 12582912;
        } else if ((i10 & 12582912) == 0) {
            if (sFMiYaMK94T.mTWLV(callbacks)) {
                i21 = 8388608;
            } else {
                i21 = 4194304;
            }
            i12 |= i21;
        }
        if ((4793491 & i12) == 4793490) {
            if (i28 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i29 != 0) {
                z15 = false;
            } else {
                z15 = z10;
            }
            if (i13 != 0) {
                z16 = true;
            } else {
                z16 = z13;
            }
            if (i15 != 0) {
                list2 = null;
            }
            if (i17 != 0) {
                vVpVRy2 = p504qf.VVpVRy.TYPE_A_MESSAGE;
            }
            p504qf.VVpVRy vVpVRy18 = vVpVRy2;
            if (i19 != 0) {
                z17 = false;
            } else {
                z17 = z14;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1612217974, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.AddMessageComponent (AddMessageComponent.kt:82)");
            }
            function3ELbhX59K = callbacks.eLbhX59K();
            function1AXYSYCVY = callbacks.aXYSYCVY();
            function3EszJ2B0a = callbacks.eszJ2B0a();
            Function2 function2ZDWsfFRp14 = callbacks.zDWsfFRp();
            int[] iArr14 = HicDZW.eszJ2B0a;
            i22 = iArr14[vVpVRy18.ordinal()];
            if (i22 == 1) {
                i23 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_add_a_note_cta;
            } else {
                if (i22 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                i23 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_type_a_message_cta;
            }
            str = "+ " + yse280u.JQAVH.aXYSYCVY(i23, sFMiYaMK94T, 0);
            i24 = iArr14[vVpVRy18.ordinal()];
            if (i24 == 1) {
                i25 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_select_or_add_message;
            } else {
                if (i24 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                i25 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_select_or_type_message;
            }
            String strAXYSYCVY14 = yse280u.JQAVH.aXYSYCVY(i25, sFMiYaMK94T, 0);
            sFMiYaMK94T.rJCQt16(-988425285);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl14 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl14);
                objSgXstV = fjjWA4NIvfTYNl14;
            }
            fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-988423370);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new androidx.compose.ui.focus.LksRT6();
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            lksRT6 = (androidx.compose.ui.focus.LksRT6) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            kph7zx6 = (androidx.compose.ui.platform.KPH7ZX6) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.mTWLV());
            vVpVRy3 = (androidx.compose.ui.focus.VVpVRy) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.osx7Pl0E());
            boolean z2110 = z15;
            jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0);
            float f113 = 16;
            z18 = z16;
            w7Cnq5Osx7Pl0E = r11p5ikb.GU39Hcg.osx7Pl0E(fxz8mb.GU39Hcg.qLLw0g(f113), fxz8mb.GU39Hcg.qLLw0g(f113), fxz8mb.GU39Hcg.qLLw0g(0), fxz8mb.GU39Hcg.qLLw0g(f113));
            sFMiYaMK94T.rJCQt16(-988410077);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(null, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-988407878);
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            fjjWA4N3 = (androidx.compose.runtime.FjjWA4N) objSgXstV4;
            sFMiYaMK94T.uYRSwDm();
            pGzD6265ELbhX59K = androidx.compose.foundation.lazy.AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
            String strCeTXybVl14 = ceTXybVl(fjjWA4N2);
            boolean zWtGiK9b14 = wtGiK9b(fjjWA4N);
            sFMiYaMK94T.rJCQt16(-988394601);
            boolean zMTWLV17 = sFMiYaMK94T.mTWLV(strCeTXybVl14) | sFMiYaMK94T.mTWLV(list2) | sFMiYaMK94T.rtsRj(zWtGiK9b14);
            i26 = i12 & 112;
            if (i26 == 32) {
                z19 = true;
            } else {
                z19 = false;
            }
            z20 = zMTWLV17 | z19;
            objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (z20) {
                objSgXstV5 = Pp7Xv6vv.zPJpxWz(list2, ceTXybVl(fjjWA4N2), wtGiK9b(fjjWA4N), message);
                sFMiYaMK94T.z3luKc(objSgXstV5);
            } else {
                objSgXstV5 = Pp7Xv6vv.zPJpxWz(list2, ceTXybVl(fjjWA4N2), wtGiK9b(fjjWA4N), message);
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            list3 = (List) objSgXstV5;
            sFMiYaMK94T.uYRSwDm();
            Pp7Xv6vv.eLbhX59K(list3, function2ZDWsfFRp14, sFMiYaMK94T, 0);
            sFMiYaMK94T.rJCQt16(-988379225);
            zMTWLV = sFMiYaMK94T.mTWLV(list2);
            objSgXstV6 = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                if (list2 != null) {
                    strJoinToString$default = "";
                } else {
                    strJoinToString$default = "";
                }
                objSgXstV6 = strJoinToString$default;
                sFMiYaMK94T.z3luKc(objSgXstV6);
            } else {
                if (list2 != null) {
                    strJoinToString$default = "";
                } else {
                    strJoinToString$default = "";
                }
                objSgXstV6 = strJoinToString$default;
                sFMiYaMK94T.z3luKc(objSgXstV6);
            }
            str2 = (String) objSgXstV6;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-988374125);
            zMTWLV2 = sFMiYaMK94T.mTWLV(str2) | sFMiYaMK94T.mTWLV(pGzD6265ELbhX59K);
            objSgXstV7 = sFMiYaMK94T.sgXstV();
            if (zMTWLV2) {
                objSgXstV7 = new MY3jR(str2, pGzD6265ELbhX59K, null);
                sFMiYaMK94T.z3luKc(objSgXstV7);
            } else {
                objSgXstV7 = new MY3jR(str2, pGzD6265ELbhX59K, null);
                sFMiYaMK94T.z3luKc(objSgXstV7);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(str2, (Function2) objSgXstV7, sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH jqavhOZ7qYn14 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd14 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn14 = n1vNRFSd14.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR118 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavh18 = jqavh3;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a14 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn14, mY3jR118.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp14 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E14 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn14);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR119 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR119.eszJ2B0a();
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
            List list18 = list2;
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a14, mY3jR119.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp14, mY3jR119.dUI84());
            function2AXYSYCVY = mY3jR119.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E14, mY3jR119.osx7Pl0E());
            i27 = 250;
            androidx.compose.animation.HicDZW.zDWsfFRp(androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a, z2110, null, androidx.compose.animation.Jg4Z0Io9.yxejkub(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), 0.0f, 2, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), mY3jR118.q1ORKN(), false, null, 12, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, null, 6, null), 0.0f, 2, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), mY3jR118.q1ORKN(), false, null, 12, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-2112445828, true, new AAnYcst(strAXYSYCVY14), sFMiYaMK94T, 54), sFMiYaMK94T, ((i12 >> 3) & 112) | 1572870, 18);
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.ui.JQAVH jqavhETQUrp14 = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null);
            androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd interfaceC0355N1vNRFSdMTWLV14 = n1vNRFSd14.mTWLV(fxz8mb.GU39Hcg.qLLw0g(8), mY3jR118.dUI84());
            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i14 = mY3jR118.rjljd6i();
            sFMiYa2.rJCQt16(585198429);
            if ((3670016 & i12) == 1048576) {
                z21 = true;
            } else {
                z21 = false;
            }
            boolean zANB31q14 = z21 | sFMiYa2.aNB31q(list3) | sFMiYa2.mTWLV(w7Cnq5Osx7Pl0E) | sFMiYa2.bsO5Vo(jUYRSwDm);
            if (i26 == 32) {
                z22 = true;
            } else {
                z22 = false;
            }
            zMTWLV3 = zANB31q14 | z22 | ((i12 & 7168) == 2048) | sFMiYa2.mTWLV(function1AXYSYCVY) | sFMiYa2.mTWLV(kph7zx6) | sFMiYa2.aNB31q(vVpVRy3) | sFMiYa2.mTWLV(function3ELbhX59K) | sFMiYa2.mTWLV(str) | sFMiYa2.mTWLV(function3EszJ2B0a);
            objSgXstV8 = sFMiYa2.sgXstV();
            if (zMTWLV3) {
                z23 = z17;
                Function1 function116 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.VI3TfJlk
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LksRT6.fk0tr(z23, list3, fjjWA4N3, fjjWA4N2, i27, w7Cnq5Osx7Pl0E, jUYRSwDm, message, fjjWA4N, z18, lksRT6, function1AXYSYCVY, kph7zx6, vVpVRy3, function3ELbhX59K, function3EszJ2B0a, str, (androidx.compose.foundation.lazy.LksRT6) obj);
                    }
                };
                sFMiYa2 = sFMiYa2;
                sFMiYa2.z3luKc(function116);
                objSgXstV8 = function116;
            } else {
                z23 = z17;
                Function1 function117 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.VI3TfJlk
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LksRT6.fk0tr(z23, list3, fjjWA4N3, fjjWA4N2, i27, w7Cnq5Osx7Pl0E, jUYRSwDm, message, fjjWA4N, z18, lksRT6, function1AXYSYCVY, kph7zx6, vVpVRy3, function3ELbhX59K, function3EszJ2B0a, str, (androidx.compose.foundation.lazy.LksRT6) obj);
                    }
                };
                sFMiYa2 = sFMiYa2;
                sFMiYa2.z3luKc(function117);
                objSgXstV8 = function117;
            }
            sFMiYa2.uYRSwDm();
            androidx.compose.runtime.SFMiYa sFMiYa17 = sFMiYa2;
            androidx.compose.foundation.lazy.AAnYcst.aXYSYCVY(jqavhETQUrp14, pGzD6265ELbhX59K, null, false, interfaceC0355N1vNRFSdMTWLV14, interfaceC0503RFQ3AA8Rjljd6i14, null, false, (Function1) objSgXstV8, sFMiYa17, 221190, 204);
            sFMiYa3 = sFMiYa17;
            sFMiYa3.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            z24 = z23;
            z25 = z2110;
            vVpVRy4 = vVpVRy18;
            z26 = z18;
            jqavh4 = jqavh18;
            list4 = list18;
        } else {
            if (i28 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (i29 != 0) {
                z15 = false;
            } else {
                z15 = z10;
            }
            if (i13 != 0) {
                z16 = true;
            } else {
                z16 = z13;
            }
            if (i15 != 0) {
                list2 = null;
            }
            if (i17 != 0) {
                vVpVRy2 = p504qf.VVpVRy.TYPE_A_MESSAGE;
            }
            p504qf.VVpVRy vVpVRy19 = vVpVRy2;
            if (i19 != 0) {
                z17 = false;
            } else {
                z17 = z14;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1612217974, i12, -1, "net.one97.paytm.moneytransfer.eas_revamp.components.AddMessageComponent (AddMessageComponent.kt:82)");
            }
            function3ELbhX59K = callbacks.eLbhX59K();
            function1AXYSYCVY = callbacks.aXYSYCVY();
            function3EszJ2B0a = callbacks.eszJ2B0a();
            Function2 function2ZDWsfFRp15 = callbacks.zDWsfFRp();
            int[] iArr15 = HicDZW.eszJ2B0a;
            i22 = iArr15[vVpVRy19.ordinal()];
            if (i22 == 1) {
                i23 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_add_a_note_cta;
            } else {
                if (i22 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                i23 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_type_a_message_cta;
            }
            str = "+ " + yse280u.JQAVH.aXYSYCVY(i23, sFMiYaMK94T, 0);
            i24 = iArr15[vVpVRy19.ordinal()];
            if (i24 == 1) {
                i25 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_select_or_add_message;
            } else {
                if (i24 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                i25 = net.one97.paytm.moneytransfer.XR9Xco.money_transfer_select_or_type_message;
            }
            String strAXYSYCVY15 = yse280u.JQAVH.aXYSYCVY(i25, sFMiYaMK94T, 0);
            sFMiYaMK94T.rJCQt16(-988425285);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                androidx.compose.runtime.FjjWA4N fjjWA4NIvfTYNl15 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(fjjWA4NIvfTYNl15);
                objSgXstV = fjjWA4NIvfTYNl15;
            }
            fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-988423370);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new androidx.compose.ui.focus.LksRT6();
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            lksRT6 = (androidx.compose.ui.focus.LksRT6) objSgXstV2;
            sFMiYaMK94T.uYRSwDm();
            kph7zx6 = (androidx.compose.ui.platform.KPH7ZX6) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.mTWLV());
            vVpVRy3 = (androidx.compose.ui.focus.VVpVRy) sFMiYaMK94T.gA0EO(androidx.compose.ui.platform.CuakH3s9.osx7Pl0E());
            boolean z2111 = z15;
            jUYRSwDm = C7hy1o.uYRSwDm(Kc.AAnYcst.borderNeutralWeak, sFMiYaMK94T, 0);
            float f114 = 16;
            z18 = z16;
            w7Cnq5Osx7Pl0E = r11p5ikb.GU39Hcg.osx7Pl0E(fxz8mb.GU39Hcg.qLLw0g(f114), fxz8mb.GU39Hcg.qLLw0g(f114), fxz8mb.GU39Hcg.qLLw0g(0), fxz8mb.GU39Hcg.qLLw0g(f114));
            sFMiYaMK94T.rJCQt16(-988410077);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(null, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            fjjWA4N2 = (androidx.compose.runtime.FjjWA4N) objSgXstV3;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-988407878);
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(Boolean.TRUE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            fjjWA4N3 = (androidx.compose.runtime.FjjWA4N) objSgXstV4;
            sFMiYaMK94T.uYRSwDm();
            pGzD6265ELbhX59K = androidx.compose.foundation.lazy.AliKj1I.eLbhX59K(0, 0, sFMiYaMK94T, 0, 3);
            String strCeTXybVl15 = ceTXybVl(fjjWA4N2);
            boolean zWtGiK9b15 = wtGiK9b(fjjWA4N);
            sFMiYaMK94T.rJCQt16(-988394601);
            boolean zMTWLV18 = sFMiYaMK94T.mTWLV(strCeTXybVl15) | sFMiYaMK94T.mTWLV(list2) | sFMiYaMK94T.rtsRj(zWtGiK9b15);
            i26 = i12 & 112;
            if (i26 == 32) {
                z19 = true;
            } else {
                z19 = false;
            }
            z20 = zMTWLV18 | z19;
            objSgXstV5 = sFMiYaMK94T.sgXstV();
            if (z20) {
                objSgXstV5 = Pp7Xv6vv.zPJpxWz(list2, ceTXybVl(fjjWA4N2), wtGiK9b(fjjWA4N), message);
                sFMiYaMK94T.z3luKc(objSgXstV5);
            } else {
                objSgXstV5 = Pp7Xv6vv.zPJpxWz(list2, ceTXybVl(fjjWA4N2), wtGiK9b(fjjWA4N), message);
                sFMiYaMK94T.z3luKc(objSgXstV5);
            }
            list3 = (List) objSgXstV5;
            sFMiYaMK94T.uYRSwDm();
            Pp7Xv6vv.eLbhX59K(list3, function2ZDWsfFRp15, sFMiYaMK94T, 0);
            sFMiYaMK94T.rJCQt16(-988379225);
            zMTWLV = sFMiYaMK94T.mTWLV(list2);
            objSgXstV6 = sFMiYaMK94T.sgXstV();
            if (zMTWLV) {
                if (list2 != null) {
                    strJoinToString$default = "";
                } else {
                    strJoinToString$default = "";
                }
                objSgXstV6 = strJoinToString$default;
                sFMiYaMK94T.z3luKc(objSgXstV6);
            } else {
                if (list2 != null) {
                    strJoinToString$default = "";
                } else {
                    strJoinToString$default = "";
                }
                objSgXstV6 = strJoinToString$default;
                sFMiYaMK94T.z3luKc(objSgXstV6);
            }
            str2 = (String) objSgXstV6;
            sFMiYaMK94T.uYRSwDm();
            sFMiYaMK94T.rJCQt16(-988374125);
            zMTWLV2 = sFMiYaMK94T.mTWLV(str2) | sFMiYaMK94T.mTWLV(pGzD6265ELbhX59K);
            objSgXstV7 = sFMiYaMK94T.sgXstV();
            if (zMTWLV2) {
                objSgXstV7 = new MY3jR(str2, pGzD6265ELbhX59K, null);
                sFMiYaMK94T.z3luKc(objSgXstV7);
            } else {
                objSgXstV7 = new MY3jR(str2, pGzD6265ELbhX59K, null);
                sFMiYaMK94T.z3luKc(objSgXstV7);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(str2, (Function2) objSgXstV7, sFMiYaMK94T, 0);
            androidx.compose.ui.JQAVH jqavhOZ7qYn15 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh3, 0.0f, 1, null);
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd15 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn15 = n1vNRFSd15.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR1110 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavh19 = jqavh3;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a15 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn15, mY3jR1110.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp15 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E15 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn15);
            androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR1111 = androidx.compose.ui.node.W7Cnq5.dUI84;
            function0EszJ2B0a = mY3jR1111.eszJ2B0a();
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
            List list19 = list2;
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a15, mY3jR1111.ivfTYNl());
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp15, mY3jR1111.dUI84());
            function2AXYSYCVY = mY3jR1111.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E15, mY3jR1111.osx7Pl0E());
            i27 = 250;
            androidx.compose.animation.HicDZW.zDWsfFRp(androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a, z2111, null, androidx.compose.animation.Jg4Z0Io9.yxejkub(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), 0.0f, 2, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, androidx.compose.animation.core.ZKBAd.zDWsfFRp(), 2, null), mY3jR1110.q1ORKN(), false, null, 12, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, null, 6, null), 0.0f, 2, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(androidx.compose.animation.core.JQAVH.uYRSwDm(250, 0, androidx.compose.animation.core.ZKBAd.ivfTYNl(), 2, null), mY3jR1110.q1ORKN(), false, null, 12, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-2112445828, true, new AAnYcst(strAXYSYCVY15), sFMiYaMK94T, 54), sFMiYaMK94T, ((i12 >> 3) & 112) | 1572870, 18);
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.ui.JQAVH jqavhETQUrp15 = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null);
            androidx.compose.foundation.layout.N1vNRFSd.InterfaceC0355N1vNRFSd interfaceC0355N1vNRFSdMTWLV15 = n1vNRFSd15.mTWLV(fxz8mb.GU39Hcg.qLLw0g(8), mY3jR1110.dUI84());
            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8Rjljd6i15 = mY3jR1110.rjljd6i();
            sFMiYa2.rJCQt16(585198429);
            if ((3670016 & i12) == 1048576) {
                z21 = true;
            } else {
                z21 = false;
            }
            boolean zANB31q15 = z21 | sFMiYa2.aNB31q(list3) | sFMiYa2.mTWLV(w7Cnq5Osx7Pl0E) | sFMiYa2.bsO5Vo(jUYRSwDm);
            if (i26 == 32) {
                z22 = true;
            } else {
                z22 = false;
            }
            zMTWLV3 = zANB31q15 | z22 | ((i12 & 7168) == 2048) | sFMiYa2.mTWLV(function1AXYSYCVY) | sFMiYa2.mTWLV(kph7zx6) | sFMiYa2.aNB31q(vVpVRy3) | sFMiYa2.mTWLV(function3ELbhX59K) | sFMiYa2.mTWLV(str) | sFMiYa2.mTWLV(function3EszJ2B0a);
            objSgXstV8 = sFMiYa2.sgXstV();
            if (zMTWLV3) {
                z23 = z17;
                Function1 function118 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.VI3TfJlk
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LksRT6.fk0tr(z23, list3, fjjWA4N3, fjjWA4N2, i27, w7Cnq5Osx7Pl0E, jUYRSwDm, message, fjjWA4N, z18, lksRT6, function1AXYSYCVY, kph7zx6, vVpVRy3, function3ELbhX59K, function3EszJ2B0a, str, (androidx.compose.foundation.lazy.LksRT6) obj);
                    }
                };
                sFMiYa2 = sFMiYa2;
                sFMiYa2.z3luKc(function118);
                objSgXstV8 = function118;
            } else {
                z23 = z17;
                Function1 function119 = new Function1() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.VI3TfJlk
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LksRT6.fk0tr(z23, list3, fjjWA4N3, fjjWA4N2, i27, w7Cnq5Osx7Pl0E, jUYRSwDm, message, fjjWA4N, z18, lksRT6, function1AXYSYCVY, kph7zx6, vVpVRy3, function3ELbhX59K, function3EszJ2B0a, str, (androidx.compose.foundation.lazy.LksRT6) obj);
                    }
                };
                sFMiYa2 = sFMiYa2;
                sFMiYa2.z3luKc(function119);
                objSgXstV8 = function119;
            }
            sFMiYa2.uYRSwDm();
            androidx.compose.runtime.SFMiYa sFMiYa18 = sFMiYa2;
            androidx.compose.foundation.lazy.AAnYcst.aXYSYCVY(jqavhETQUrp15, pGzD6265ELbhX59K, null, false, interfaceC0355N1vNRFSdMTWLV15, interfaceC0503RFQ3AA8Rjljd6i15, null, false, (Function1) objSgXstV8, sFMiYa18, 221190, 204);
            sFMiYa3 = sFMiYa18;
            sFMiYa3.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            z24 = z23;
            z25 = z2111;
            vVpVRy4 = vVpVRy19;
            z26 = z18;
            jqavh4 = jqavh19;
            list4 = list19;
        }
        oTtpwHNyeBEo = sFMiYa3.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: net.one97.paytm.moneytransfer.eas_revamp.components.Gyx10a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LksRT6.egsKh(jqavh4, message, z25, z26, list4, vVpVRy4, z24, callbacks, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Object z3luKc(int i10, SuggestedTagModel item) {
        Intrinsics.checkNotNullParameter(item, "item");
        return item.getNote();
    }

    public static final Unit eTQUrp(String str, boolean z10, androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.cn2fu(semantics, androidx.compose.ui.semantics.W7Cnq5.aXYSYCVY.eszJ2B0a());
        androidx.compose.ui.semantics.AXWzg4r.akPTh9t(semantics, str);
        if (z10) {
            androidx.compose.ui.semantics.AXWzg4r.iQPti(semantics, dmEsJK.sUhoBXGBDPNFxi);
        }
        return Unit.INSTANCE;
    }
}
