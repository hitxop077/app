package com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables;

import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.runtime.SvaBAkIt;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.platform.S9Hj6Bxi;
import com.paytm.android.pd.tobank.states.ComposeList;
import com.paytm.network.utils.RedirectTrail;
import java.io.IOException;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class FjjWA4N {
    public static final ComposeList eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function3 {
        public final /* synthetic */ ComposeList njNibPNp;

        public AAnYcst(ComposeList composeList) {
            this.njNibPNp = composeList;
        }

        public final void eszJ2B0a(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1448496170, i10, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.SuggestedRemindersOnLanding.<anonymous>.<anonymous>.<anonymous> (SuggestedListOnLanding.kt:157)");
            }
            LksRT6.aXYSYCVY(this.njNibPNp, androidx.compose.ui.JQAVH.eszJ2B0a, 3, sFMiYa, 432, 0);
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
        public final /* synthetic */ Function1 fdmP9GD;
        public final /* synthetic */ Function0 gmzPK;
        public final /* synthetic */ androidx.compose.ui.JQAVH njNibPNp;
        public final /* synthetic */ ComposeList vo5p9AUA;
        public final /* synthetic */ Function2 xINpNt2d;
        public final /* synthetic */ Function2 zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst implements Function0 {
            public final /* synthetic */ int gmzPK;
            public final /* synthetic */ Function2 njNibPNp;
            public final /* synthetic */ p674w4.GU39Hcg vo5p9AUA;

            public AAnYcst(Function2 function2, p674w4.GU39Hcg gU39Hcg, int i10) {
                this.njNibPNp = function2;
                this.vo5p9AUA = gU39Hcg;
                this.gmzPK = i10;
            }

            public final void eszJ2B0a() {
                this.njNibPNp.invoke(this.vo5p9AUA, Integer.valueOf(this.gmzPK));
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                eszJ2B0a();
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public /* synthetic */ class LNd998w {
            public static final /* synthetic */ int[] eszJ2B0a;

            static {
                int[] iArr = new int[p674w4.W7Cnq5.values().length];
                try {
                    iArr[p674w4.W7Cnq5.CREATION_CARD.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[p674w4.W7Cnq5.DATA_CARD.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                eszJ2B0a = iArr;
            }
        }

        /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.FjjWA4N$MY3jR$MY3jR, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1130MY3jR implements Function1 {
            public final /* synthetic */ fxz8mb.LNd998w njNibPNp;
            public final /* synthetic */ androidx.compose.runtime.FjjWA4N vo5p9AUA;

            public C1130MY3jR(fxz8mb.LNd998w lNd998w, androidx.compose.runtime.FjjWA4N fjjWA4N) {
                this.njNibPNp = lNd998w;
                this.vo5p9AUA = fjjWA4N;
            }

            public final void eszJ2B0a(androidx.compose.ui.layout.Jg4Z0Io9 it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                MY3jR.osx7Pl0E(this.vo5p9AUA, this.njNibPNp.u4hrVG5i(androidx.compose.ui.layout.XR9Xco.eLbhX59K(it2).oZ7qYn()));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                eszJ2B0a((androidx.compose.ui.layout.Jg4Z0Io9) obj);
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class N1vNRFSd extends Lambda implements Function1 {
            final /* synthetic */ List $items;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public N1vNRFSd(List list) {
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
        public static final class RFQ3AA8 implements Function0 {
            public final /* synthetic */ int gmzPK;
            public final /* synthetic */ Function2 njNibPNp;
            public final /* synthetic */ p674w4.GU39Hcg vo5p9AUA;

            public RFQ3AA8(Function2 function2, p674w4.GU39Hcg gU39Hcg, int i10) {
                this.njNibPNp = function2;
                this.vo5p9AUA = gU39Hcg;
                this.gmzPK = i10;
            }

            public final void eszJ2B0a() {
                this.njNibPNp.invoke(this.vo5p9AUA, Integer.valueOf(this.gmzPK));
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                eszJ2B0a();
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class XbU7b extends Lambda implements Function4 {
            final /* synthetic */ androidx.compose.runtime.FjjWA4N $height$delegate$inlined;
            final /* synthetic */ List $items;
            final /* synthetic */ float $maxWidth$inlined;
            final /* synthetic */ Function0 $onCreateNewReminderClicked$inlined;
            final /* synthetic */ Function2 $onRemoveSuggestedReminder$inlined;
            final /* synthetic */ Function2 $onSetReminderClicked$inlined;
            final /* synthetic */ Function1 $onSuggestedReminderCardClicked$inlined;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public XbU7b(List list, float f10, Function0 function0, Function2 function2, Function2 function3, Function1 function1, androidx.compose.runtime.FjjWA4N fjjWA4N) {
                super(4);
                this.$items = list;
                this.$maxWidth$inlined = f10;
                this.$onCreateNewReminderClicked$inlined = function0;
                this.$onSetReminderClicked$inlined = function2;
                this.$onRemoveSuggestedReminder$inlined = function3;
                this.$onSuggestedReminderCardClicked$inlined = function1;
                this.$height$delegate$inlined = fjjWA4N;
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) throws XmlPullParserException, IOException {
                invoke((androidx.compose.foundation.lazy.RFQ3AA8) obj, ((Number) obj2).intValue(), (androidx.compose.runtime.SFMiYa) obj3, ((Number) obj4).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.foundation.lazy.RFQ3AA8 rfq3aa8, int i10, androidx.compose.runtime.SFMiYa sFMiYa, int i11) throws XmlPullParserException, IOException {
                int i12;
                androidx.compose.runtime.SFMiYa sFMiYa2 = sFMiYa;
                if ((i11 & 6) == 0) {
                    i12 = i11 | (sFMiYa2.mTWLV(rfq3aa8) ? 4 : 2);
                } else {
                    i12 = i11;
                }
                if ((i11 & 48) == 0) {
                    i12 |= sFMiYa2.n84TFkA9(i10) ? 32 : 16;
                }
                if ((i12 & 147) == 146 && sFMiYa2.aXYSYCVY()) {
                    sFMiYa2.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1091073711, i12, -1, "androidx.compose.foundation.lazy.itemsIndexed.<anonymous> (LazyDsl.kt:188)");
                }
                p674w4.XbU7b xbU7b = (p674w4.XbU7b) this.$items.get(i10);
                sFMiYa2.rJCQt16(719460040);
                int i13 = LNd998w.eszJ2B0a[xbU7b.aXYSYCVY().ordinal()];
                boolean z10 = true;
                if (i13 == 1) {
                    sFMiYa2.rJCQt16(719509236);
                    Gyx10a.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g((float) (((double) this.$maxWidth$inlined) * 0.7d)), androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(8), 0.0f, 2, null), MY3jR.ivfTYNl(this.$height$delegate$inlined)), this.$onCreateNewReminderClicked$inlined, sFMiYa2, 0, 0);
                    sFMiYa.uYRSwDm();
                } else {
                    if (i13 != 2) {
                        sFMiYa2.rJCQt16(-1362264933);
                        sFMiYa2.uYRSwDm();
                        throw new NoWhenBranchMatchedException();
                    }
                    sFMiYa2.rJCQt16(719942740);
                    p674w4.GU39Hcg gU39HcgEszJ2B0a = xbU7b.eszJ2B0a();
                    if (gU39HcgEszJ2B0a != null) {
                        fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa2.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
                        androidx.compose.ui.JQAVH jqavhQ1ORKN = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(8), 0.0f, 2, null);
                        sFMiYa2.rJCQt16(-1362239552);
                        boolean zMTWLV = sFMiYa2.mTWLV(lNd998w);
                        Object objSgXstV = sFMiYa2.sgXstV();
                        if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new C1130MY3jR(lNd998w, this.$height$delegate$inlined);
                            sFMiYa2.z3luKc(objSgXstV);
                        }
                        sFMiYa2.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.layout.AL02fFI.eszJ2B0a(jqavhQ1ORKN, (Function1) objSgXstV);
                        float fQLLw0g = fxz8mb.GU39Hcg.qLLw0g((float) (((double) this.$maxWidth$inlined) * 0.7d));
                        sFMiYa2.rJCQt16(-1362228984);
                        int i14 = (i12 & 112) ^ 48;
                        boolean zMTWLV2 = sFMiYa2.mTWLV(this.$onSetReminderClicked$inlined) | sFMiYa2.mTWLV(gU39HcgEszJ2B0a) | ((i14 > 32 && sFMiYa2.n84TFkA9(i10)) || (i12 & 48) == 32);
                        Object objSgXstV2 = sFMiYa2.sgXstV();
                        if (zMTWLV2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new AAnYcst(this.$onSetReminderClicked$inlined, gU39HcgEszJ2B0a, i10);
                            sFMiYa2.z3luKc(objSgXstV2);
                        }
                        Function0 function0 = (Function0) objSgXstV2;
                        sFMiYa2.uYRSwDm();
                        sFMiYa2.rJCQt16(-1362223155);
                        boolean zMTWLV3 = sFMiYa2.mTWLV(this.$onRemoveSuggestedReminder$inlined) | sFMiYa2.mTWLV(gU39HcgEszJ2B0a);
                        if ((i14 <= 32 || !sFMiYa2.n84TFkA9(i10)) && (i12 & 48) != 32) {
                            z10 = false;
                        }
                        boolean z11 = zMTWLV3 | z10;
                        Object objSgXstV3 = sFMiYa2.sgXstV();
                        if (z11 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV3 = new RFQ3AA8(this.$onRemoveSuggestedReminder$inlined, gU39HcgEszJ2B0a, i10);
                            sFMiYa2.z3luKc(objSgXstV3);
                        }
                        sFMiYa2.uYRSwDm();
                        ZTkvew3.osx7Pl0E(fQLLw0g, gU39HcgEszJ2B0a, jqavhEszJ2B0a, function0, (Function0) objSgXstV3, this.$onSuggestedReminderCardClicked$inlined, sFMiYa2, 0, 0);
                        sFMiYa2 = sFMiYa2;
                    }
                    sFMiYa2.uYRSwDm();
                }
                sFMiYa.uYRSwDm();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
        }

        public MY3jR(androidx.compose.ui.JQAVH jqavh, ComposeList composeList, Function0 function0, Function2 function2, Function2 function3, Function1 function1) {
            this.njNibPNp = jqavh;
            this.vo5p9AUA = composeList;
            this.gmzPK = function0;
            this.zYD7SXW6 = function2;
            this.xINpNt2d = function3;
            this.fdmP9GD = function1;
        }

        public static final Unit dUI84(ComposeList composeList, float f10, Function0 function0, Function2 function2, Function2 function3, Function1 function1, androidx.compose.runtime.FjjWA4N fjjWA4N, androidx.compose.foundation.lazy.LksRT6 LazyRow) {
            Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
            LazyRow.rjljd6i(composeList.size(), null, new N1vNRFSd(composeList), androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1091073711, true, new XbU7b(composeList, f10, function0, function2, function3, function1, fjjWA4N)));
            return Unit.INSTANCE;
        }

        public static final float ivfTYNl(androidx.compose.runtime.FjjWA4N fjjWA4N) {
            return ((fxz8mb.GU39Hcg) fjjWA4N.getValue()).rJCQt16();
        }

        public static final void osx7Pl0E(androidx.compose.runtime.FjjWA4N fjjWA4N, float f10) {
            fjjWA4N.setValue(fxz8mb.GU39Hcg.oZ7qYn(f10));
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            zDWsfFRp((androidx.compose.foundation.layout.SFMiYa) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
            return Unit.INSTANCE;
        }

        public final void zDWsfFRp(androidx.compose.foundation.layout.SFMiYa BoxWithConstraints, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            int i11;
            int i12;
            androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8;
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((i10 & 6) == 0) {
                i11 = i10 | (sFMiYa.mTWLV(BoxWithConstraints) ? 4 : 2);
            } else {
                i11 = i10;
            }
            if ((i11 & 19) == 18 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1235458542, i11, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding.<anonymous> (SuggestedListOnLanding.kt:235)");
            }
            final float fIvfTYNl = BoxWithConstraints.ivfTYNl();
            androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.animation.Bv3FS.aXYSYCVY(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(this.njNibPNp, 0.0f, 1, null), null, false, 3, null), null, null, 3, null), 0.0f, 0.0f, 0.0f, fxz8mb.GU39Hcg.qLLw0g(16), 7, null);
            androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcstDUI84 = androidx.compose.ui.RFQ3AA8.eszJ2B0a.dUI84();
            androidx.compose.ui.JQAVH jqavh = this.njNibPNp;
            final ComposeList composeList = this.vo5p9AUA;
            final Function0 function0 = this.gmzPK;
            final Function2 function2 = this.zYD7SXW6;
            final Function2 function3 = this.xINpNt2d;
            final Function1 function1 = this.fdmP9GD;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), aAnYcstDUI84, sFMiYa, 48);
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
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYa);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR.dUI84());
            Function2 function2AXYSYCVY = mY3jR.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            sFMiYa.rJCQt16(-1127418604);
            Object objSgXstV = sFMiYa.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR2 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR2.eszJ2B0a()) {
                i12 = 2;
                interfaceC0503RFQ3AA8 = null;
                objSgXstV = AWBQ0Hz.ivfTYNl(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(0)), null, 2, null);
                sFMiYa.z3luKc(objSgXstV);
            } else {
                i12 = 2;
                interfaceC0503RFQ3AA8 = null;
            }
            final androidx.compose.runtime.FjjWA4N fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYa.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhETQUrp = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(jqavh, 0.0f, 1, interfaceC0503RFQ3AA8), interfaceC0503RFQ3AA8, false, 3, interfaceC0503RFQ3AA8);
            androidx.compose.foundation.layout.Q5YIo q5YIoELbhX59K = androidx.compose.foundation.layout.Db8eU7XV.eLbhX59K(fxz8mb.GU39Hcg.qLLw0g(8), 0.0f, i12, interfaceC0503RFQ3AA8);
            sFMiYa.rJCQt16(-1127407974);
            boolean zMTWLV = sFMiYa.mTWLV(composeList) | sFMiYa.oyaOvpOs(fIvfTYNl) | sFMiYa.mTWLV(function0) | sFMiYa.mTWLV(function2) | sFMiYa.mTWLV(function3) | sFMiYa.mTWLV(function1);
            Object objSgXstV2 = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV2 == mY3jR2.eszJ2B0a()) {
                Object obj = new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ZIAa4n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return FjjWA4N.MY3jR.dUI84(composeList, fIvfTYNl, function0, function2, function3, function1, fjjWA4N, (androidx.compose.foundation.lazy.LksRT6) obj2);
                    }
                };
                sFMiYa.z3luKc(obj);
                objSgXstV2 = obj;
            }
            sFMiYa.uYRSwDm();
            androidx.compose.foundation.lazy.AAnYcst.aXYSYCVY(jqavhETQUrp, null, q5YIoELbhX59K, false, null, null, null, false, (Function1) objSgXstV2, sFMiYa, 384, 250);
            sFMiYa.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements Function3 {
        public final /* synthetic */ Function2 gmzPK;
        public final /* synthetic */ ComposeList njNibPNp;
        public final /* synthetic */ Function0 vo5p9AUA;
        public final /* synthetic */ Function1 xINpNt2d;
        public final /* synthetic */ Function2 zYD7SXW6;

        public RFQ3AA8(ComposeList composeList, Function0 function0, Function2 function2, Function2 function3, Function1 function1) {
            this.njNibPNp = composeList;
            this.vo5p9AUA = function0;
            this.gmzPK = function2;
            this.zYD7SXW6 = function3;
            this.xINpNt2d = function1;
        }

        public final void eszJ2B0a(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1762549328, i10, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.SuggestedRemindersOnLanding.<anonymous>.<anonymous> (SuggestedListOnLanding.kt:209)");
            }
            FjjWA4N.dUI84(this.njNibPNp, androidx.compose.ui.JQAVH.eszJ2B0a, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6, this.xINpNt2d, sFMiYa, 48, 0);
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

    static {
        ComposeList.Companion companion = ComposeList.INSTANCE;
        p674w4.W7Cnq5 w7Cnq5 = p674w4.W7Cnq5.DATA_CARD;
        eszJ2B0a = companion.eszJ2B0a(CollectionsKt.listOf((Object[]) new p674w4.XbU7b[]{new p674w4.XbU7b(new p674w4.GU39Hcg(new p674w4.MY3jR(null, "", "AK", 1, null), "Amit Kumar", p497q7.SFMiYa.SERVER_ERROR_500, new p674w4.AAnYcst("123324", null, null, null, null, null, 62, null), null, "2nd Jan", null, null, 208, null), w7Cnq5), new p674w4.XbU7b(new p674w4.GU39Hcg(new p674w4.MY3jR(null, "", "VK", 1, null), "Varun Kumar", p497q7.SFMiYa.SERVER_ERROR_500, new p674w4.AAnYcst(null, "123324", null, null, null, null, 61, null), null, "2nd Jan", null, null, 208, null), w7Cnq5), new p674w4.XbU7b(new p674w4.GU39Hcg(new p674w4.MY3jR(null, "", "JD", 1, null), "John Doe", p497q7.SFMiYa.SERVER_ERROR_500, new p674w4.AAnYcst(null, null, null, null, null, "123324", 31, null), null, "2nd Jan", null, null, 208, null), w7Cnq5), new p674w4.XbU7b(null, p674w4.W7Cnq5.CREATION_CARD)}));
    }

    public static final long bsO5Vo(QwG7ExJ qwG7ExJ) {
        return ((fu36n3.W7Cnq5) qwG7ExJ.getValue()).bsO5Vo();
    }

    public static final androidx.compose.ui.graphics.BcXKTU c1pvtY(QwG7ExJ qwG7ExJ) {
        return (androidx.compose.ui.graphics.BcXKTU) qwG7ExJ.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:28:0x004a  */
    /* JADX WARN: Code duplicated, block: B:30:0x004e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:33:0x0059  */
    /* JADX WARN: Code duplicated, block: B:37:0x0060  */
    /* JADX WARN: Code duplicated, block: B:39:0x0065  */
    /* JADX WARN: Code duplicated, block: B:41:0x0069  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:44:0x0074  */
    /* JADX WARN: Code duplicated, block: B:48:0x007b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x0084  */
    /* JADX WARN: Code duplicated, block: B:54:0x008c  */
    /* JADX WARN: Code duplicated, block: B:55:0x008f  */
    /* JADX WARN: Code duplicated, block: B:59:0x0098  */
    /* JADX WARN: Code duplicated, block: B:61:0x009c  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:70:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:77:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:83:0x010b  */
    /* JADX WARN: Code duplicated, block: B:86:0x0115  */
    /* JADX WARN: Code duplicated, block: B:88:? A[RETURN, SYNTHETIC] */
    public static final void dUI84(final ComposeList composeList, androidx.compose.ui.JQAVH jqavh, final Function0 function0, final Function2 function2, final Function2 function3, final Function1 function1, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        ComposeList composeList2;
        int i12;
        androidx.compose.ui.JQAVH jqavh2;
        Function0 function4;
        int i13;
        Function2 function5;
        int i14;
        Function2 function6;
        int i15;
        Function1 function7;
        int i16;
        androidx.compose.ui.JQAVH jqavh3;
        final androidx.compose.ui.JQAVH jqavh4;
        OTtpwH oTtpwHNyeBEo;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(624670724);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            composeList2 = composeList;
        } else {
            composeList2 = composeList;
            if ((i10 & 6) == 0) {
                i12 = (sFMiYaMK94T.mTWLV(composeList2) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        int i17 = i11 & 2;
        if (i17 == 0) {
            if ((i10 & 48) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? 32 : 16;
            }
            if ((i11 & 4) != 0) {
                if ((i10 & 384) == 0) {
                    function4 = function0;
                    if (sFMiYaMK94T.aNB31q(function4)) {
                        i13 = 256;
                    } else {
                        i13 = 128;
                    }
                    i12 |= i13;
                }
                if ((i11 & 8) != 0) {
                    if ((i10 & 3072) == 0) {
                        function5 = function2;
                        if (sFMiYaMK94T.aNB31q(function5)) {
                            i14 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                        } else {
                            i14 = RedirectTrail.MAX_SERIALIZED_LEN;
                        }
                        i12 |= i14;
                    }
                    if ((i11 & 16) != 0) {
                        if ((i10 & 24576) == 0) {
                            function6 = function3;
                            if (sFMiYaMK94T.aNB31q(function6)) {
                                i15 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                            } else {
                                i15 = 8192;
                            }
                            i12 |= i15;
                        }
                        if ((i11 & 32) != 0) {
                            if ((i10 & 196608) == 0) {
                                function7 = function1;
                                if (sFMiYaMK94T.aNB31q(function7)) {
                                    i16 = 131072;
                                } else {
                                    i16 = 65536;
                                }
                                i12 |= i16;
                            }
                            if ((74899 & i12) == 74898 || !sFMiYaMK94T.aXYSYCVY()) {
                                if (i17 != 0) {
                                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                } else {
                                    jqavh3 = jqavh2;
                                }
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                                }
                                jqavh2 = jqavh3;
                                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                                }
                            } else {
                                sFMiYaMK94T.qLLw0g();
                            }
                            jqavh4 = jqavh2;
                            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                            if (oTtpwHNyeBEo != null) {
                                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Wg91SLQ
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return FjjWA4N.oZ7qYn(composeList, jqavh4, function0, function2, function3, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i12 |= 196608;
                        function7 = function1;
                        if ((74899 & i12) == 74898) {
                            if (i17 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                            }
                            jqavh2 = jqavh3;
                            androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        } else {
                            if (i17 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                            }
                            jqavh2 = jqavh3;
                            androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                        jqavh4 = jqavh2;
                        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Wg91SLQ
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return FjjWA4N.oZ7qYn(composeList, jqavh4, function0, function2, function3, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i12 |= 24576;
                    function6 = function3;
                    if ((i11 & 32) != 0) {
                        if ((i10 & 196608) == 0) {
                            function7 = function1;
                            if (sFMiYaMK94T.aNB31q(function7)) {
                                i16 = 131072;
                            } else {
                                i16 = 65536;
                            }
                            i12 |= i16;
                        }
                        if ((74899 & i12) == 74898) {
                            if (i17 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                            }
                            jqavh2 = jqavh3;
                            androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        } else {
                            if (i17 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                            }
                            jqavh2 = jqavh3;
                            androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                        jqavh4 = jqavh2;
                        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Wg91SLQ
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return FjjWA4N.oZ7qYn(composeList, jqavh4, function0, function2, function3, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i12 |= 196608;
                    function7 = function1;
                    if ((74899 & i12) == 74898) {
                        if (i17 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                        }
                        jqavh2 = jqavh3;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    } else {
                        if (i17 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                        }
                        jqavh2 = jqavh3;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                    jqavh4 = jqavh2;
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Wg91SLQ
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return FjjWA4N.oZ7qYn(composeList, jqavh4, function0, function2, function3, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i12 |= 3072;
                function5 = function2;
                if ((i11 & 16) != 0) {
                    if ((i10 & 24576) == 0) {
                        function6 = function3;
                        if (sFMiYaMK94T.aNB31q(function6)) {
                            i15 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                        } else {
                            i15 = 8192;
                        }
                        i12 |= i15;
                    }
                    if ((i11 & 32) != 0) {
                        if ((i10 & 196608) == 0) {
                            function7 = function1;
                            if (sFMiYaMK94T.aNB31q(function7)) {
                                i16 = 131072;
                            } else {
                                i16 = 65536;
                            }
                            i12 |= i16;
                        }
                        if ((74899 & i12) == 74898) {
                            if (i17 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                            }
                            jqavh2 = jqavh3;
                            androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        } else {
                            if (i17 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                            }
                            jqavh2 = jqavh3;
                            androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                        jqavh4 = jqavh2;
                        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Wg91SLQ
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return FjjWA4N.oZ7qYn(composeList, jqavh4, function0, function2, function3, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i12 |= 196608;
                    function7 = function1;
                    if ((74899 & i12) == 74898) {
                        if (i17 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                        }
                        jqavh2 = jqavh3;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    } else {
                        if (i17 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                        }
                        jqavh2 = jqavh3;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                    jqavh4 = jqavh2;
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Wg91SLQ
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return FjjWA4N.oZ7qYn(composeList, jqavh4, function0, function2, function3, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i12 |= 24576;
                function6 = function3;
                if ((i11 & 32) != 0) {
                    if ((i10 & 196608) == 0) {
                        function7 = function1;
                        if (sFMiYaMK94T.aNB31q(function7)) {
                            i16 = 131072;
                        } else {
                            i16 = 65536;
                        }
                        i12 |= i16;
                    }
                    if ((74899 & i12) == 74898) {
                        if (i17 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                        }
                        jqavh2 = jqavh3;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    } else {
                        if (i17 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                        }
                        jqavh2 = jqavh3;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                    jqavh4 = jqavh2;
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Wg91SLQ
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return FjjWA4N.oZ7qYn(composeList, jqavh4, function0, function2, function3, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i12 |= 196608;
                function7 = function1;
                if ((74899 & i12) == 74898) {
                    if (i17 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                    }
                    jqavh2 = jqavh3;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                } else {
                    if (i17 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                    }
                    jqavh2 = jqavh3;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
                jqavh4 = jqavh2;
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Wg91SLQ
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FjjWA4N.oZ7qYn(composeList, jqavh4, function0, function2, function3, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 384;
            function4 = function0;
            if ((i11 & 8) != 0) {
                if ((i10 & 3072) == 0) {
                    function5 = function2;
                    if (sFMiYaMK94T.aNB31q(function5)) {
                        i14 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i14 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i12 |= i14;
                }
                if ((i11 & 16) != 0) {
                    if ((i10 & 24576) == 0) {
                        function6 = function3;
                        if (sFMiYaMK94T.aNB31q(function6)) {
                            i15 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                        } else {
                            i15 = 8192;
                        }
                        i12 |= i15;
                    }
                    if ((i11 & 32) != 0) {
                        if ((i10 & 196608) == 0) {
                            function7 = function1;
                            if (sFMiYaMK94T.aNB31q(function7)) {
                                i16 = 131072;
                            } else {
                                i16 = 65536;
                            }
                            i12 |= i16;
                        }
                        if ((74899 & i12) == 74898) {
                            if (i17 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                            }
                            jqavh2 = jqavh3;
                            androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        } else {
                            if (i17 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                            }
                            jqavh2 = jqavh3;
                            androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                        jqavh4 = jqavh2;
                        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Wg91SLQ
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return FjjWA4N.oZ7qYn(composeList, jqavh4, function0, function2, function3, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i12 |= 196608;
                    function7 = function1;
                    if ((74899 & i12) == 74898) {
                        if (i17 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                        }
                        jqavh2 = jqavh3;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    } else {
                        if (i17 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                        }
                        jqavh2 = jqavh3;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                    jqavh4 = jqavh2;
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Wg91SLQ
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return FjjWA4N.oZ7qYn(composeList, jqavh4, function0, function2, function3, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i12 |= 24576;
                function6 = function3;
                if ((i11 & 32) != 0) {
                    if ((i10 & 196608) == 0) {
                        function7 = function1;
                        if (sFMiYaMK94T.aNB31q(function7)) {
                            i16 = 131072;
                        } else {
                            i16 = 65536;
                        }
                        i12 |= i16;
                    }
                    if ((74899 & i12) == 74898) {
                        if (i17 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                        }
                        jqavh2 = jqavh3;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    } else {
                        if (i17 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                        }
                        jqavh2 = jqavh3;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                    jqavh4 = jqavh2;
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Wg91SLQ
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return FjjWA4N.oZ7qYn(composeList, jqavh4, function0, function2, function3, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i12 |= 196608;
                function7 = function1;
                if ((74899 & i12) == 74898) {
                    if (i17 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                    }
                    jqavh2 = jqavh3;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                } else {
                    if (i17 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                    }
                    jqavh2 = jqavh3;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
                jqavh4 = jqavh2;
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Wg91SLQ
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FjjWA4N.oZ7qYn(composeList, jqavh4, function0, function2, function3, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 3072;
            function5 = function2;
            if ((i11 & 16) != 0) {
                if ((i10 & 24576) == 0) {
                    function6 = function3;
                    if (sFMiYaMK94T.aNB31q(function6)) {
                        i15 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i15 = 8192;
                    }
                    i12 |= i15;
                }
                if ((i11 & 32) != 0) {
                    if ((i10 & 196608) == 0) {
                        function7 = function1;
                        if (sFMiYaMK94T.aNB31q(function7)) {
                            i16 = 131072;
                        } else {
                            i16 = 65536;
                        }
                        i12 |= i16;
                    }
                    if ((74899 & i12) == 74898) {
                        if (i17 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                        }
                        jqavh2 = jqavh3;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    } else {
                        if (i17 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                        }
                        jqavh2 = jqavh3;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                    jqavh4 = jqavh2;
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Wg91SLQ
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return FjjWA4N.oZ7qYn(composeList, jqavh4, function0, function2, function3, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i12 |= 196608;
                function7 = function1;
                if ((74899 & i12) == 74898) {
                    if (i17 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                    }
                    jqavh2 = jqavh3;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                } else {
                    if (i17 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                    }
                    jqavh2 = jqavh3;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
                jqavh4 = jqavh2;
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Wg91SLQ
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FjjWA4N.oZ7qYn(composeList, jqavh4, function0, function2, function3, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 24576;
            function6 = function3;
            if ((i11 & 32) != 0) {
                if ((i10 & 196608) == 0) {
                    function7 = function1;
                    if (sFMiYaMK94T.aNB31q(function7)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i12 |= i16;
                }
                if ((74899 & i12) == 74898) {
                    if (i17 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                    }
                    jqavh2 = jqavh3;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                } else {
                    if (i17 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                    }
                    jqavh2 = jqavh3;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
                jqavh4 = jqavh2;
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Wg91SLQ
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FjjWA4N.oZ7qYn(composeList, jqavh4, function0, function2, function3, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 196608;
            function7 = function1;
            if ((74899 & i12) == 74898) {
                if (i17 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                }
                jqavh2 = jqavh3;
                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            } else {
                if (i17 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                }
                jqavh2 = jqavh3;
                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
            jqavh4 = jqavh2;
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Wg91SLQ
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FjjWA4N.oZ7qYn(composeList, jqavh4, function0, function2, function3, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 48;
        jqavh2 = jqavh;
        if ((i11 & 4) != 0) {
            if ((i10 & 384) == 0) {
                function4 = function0;
                if (sFMiYaMK94T.aNB31q(function4)) {
                    i13 = 256;
                } else {
                    i13 = 128;
                }
                i12 |= i13;
            }
            if ((i11 & 8) != 0) {
                if ((i10 & 3072) == 0) {
                    function5 = function2;
                    if (sFMiYaMK94T.aNB31q(function5)) {
                        i14 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                    } else {
                        i14 = RedirectTrail.MAX_SERIALIZED_LEN;
                    }
                    i12 |= i14;
                }
                if ((i11 & 16) != 0) {
                    if ((i10 & 24576) == 0) {
                        function6 = function3;
                        if (sFMiYaMK94T.aNB31q(function6)) {
                            i15 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                        } else {
                            i15 = 8192;
                        }
                        i12 |= i15;
                    }
                    if ((i11 & 32) != 0) {
                        if ((i10 & 196608) == 0) {
                            function7 = function1;
                            if (sFMiYaMK94T.aNB31q(function7)) {
                                i16 = 131072;
                            } else {
                                i16 = 65536;
                            }
                            i12 |= i16;
                        }
                        if ((74899 & i12) == 74898) {
                            if (i17 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                            }
                            jqavh2 = jqavh3;
                            androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        } else {
                            if (i17 != 0) {
                                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                            } else {
                                jqavh3 = jqavh2;
                            }
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                            }
                            jqavh2 = jqavh3;
                            androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                        jqavh4 = jqavh2;
                        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                        if (oTtpwHNyeBEo != null) {
                            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Wg91SLQ
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return FjjWA4N.oZ7qYn(composeList, jqavh4, function0, function2, function3, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i12 |= 196608;
                    function7 = function1;
                    if ((74899 & i12) == 74898) {
                        if (i17 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                        }
                        jqavh2 = jqavh3;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    } else {
                        if (i17 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                        }
                        jqavh2 = jqavh3;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                    jqavh4 = jqavh2;
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Wg91SLQ
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return FjjWA4N.oZ7qYn(composeList, jqavh4, function0, function2, function3, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i12 |= 24576;
                function6 = function3;
                if ((i11 & 32) != 0) {
                    if ((i10 & 196608) == 0) {
                        function7 = function1;
                        if (sFMiYaMK94T.aNB31q(function7)) {
                            i16 = 131072;
                        } else {
                            i16 = 65536;
                        }
                        i12 |= i16;
                    }
                    if ((74899 & i12) == 74898) {
                        if (i17 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                        }
                        jqavh2 = jqavh3;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    } else {
                        if (i17 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                        }
                        jqavh2 = jqavh3;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                    jqavh4 = jqavh2;
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Wg91SLQ
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return FjjWA4N.oZ7qYn(composeList, jqavh4, function0, function2, function3, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i12 |= 196608;
                function7 = function1;
                if ((74899 & i12) == 74898) {
                    if (i17 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                    }
                    jqavh2 = jqavh3;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                } else {
                    if (i17 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                    }
                    jqavh2 = jqavh3;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
                jqavh4 = jqavh2;
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Wg91SLQ
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FjjWA4N.oZ7qYn(composeList, jqavh4, function0, function2, function3, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 3072;
            function5 = function2;
            if ((i11 & 16) != 0) {
                if ((i10 & 24576) == 0) {
                    function6 = function3;
                    if (sFMiYaMK94T.aNB31q(function6)) {
                        i15 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i15 = 8192;
                    }
                    i12 |= i15;
                }
                if ((i11 & 32) != 0) {
                    if ((i10 & 196608) == 0) {
                        function7 = function1;
                        if (sFMiYaMK94T.aNB31q(function7)) {
                            i16 = 131072;
                        } else {
                            i16 = 65536;
                        }
                        i12 |= i16;
                    }
                    if ((74899 & i12) == 74898) {
                        if (i17 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                        }
                        jqavh2 = jqavh3;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    } else {
                        if (i17 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                        }
                        jqavh2 = jqavh3;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                    jqavh4 = jqavh2;
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Wg91SLQ
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return FjjWA4N.oZ7qYn(composeList, jqavh4, function0, function2, function3, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i12 |= 196608;
                function7 = function1;
                if ((74899 & i12) == 74898) {
                    if (i17 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                    }
                    jqavh2 = jqavh3;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                } else {
                    if (i17 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                    }
                    jqavh2 = jqavh3;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
                jqavh4 = jqavh2;
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Wg91SLQ
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FjjWA4N.oZ7qYn(composeList, jqavh4, function0, function2, function3, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 24576;
            function6 = function3;
            if ((i11 & 32) != 0) {
                if ((i10 & 196608) == 0) {
                    function7 = function1;
                    if (sFMiYaMK94T.aNB31q(function7)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i12 |= i16;
                }
                if ((74899 & i12) == 74898) {
                    if (i17 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                    }
                    jqavh2 = jqavh3;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                } else {
                    if (i17 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                    }
                    jqavh2 = jqavh3;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
                jqavh4 = jqavh2;
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Wg91SLQ
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FjjWA4N.oZ7qYn(composeList, jqavh4, function0, function2, function3, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 196608;
            function7 = function1;
            if ((74899 & i12) == 74898) {
                if (i17 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                }
                jqavh2 = jqavh3;
                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            } else {
                if (i17 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                }
                jqavh2 = jqavh3;
                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
            jqavh4 = jqavh2;
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Wg91SLQ
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FjjWA4N.oZ7qYn(composeList, jqavh4, function0, function2, function3, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 384;
        function4 = function0;
        if ((i11 & 8) != 0) {
            if ((i10 & 3072) == 0) {
                function5 = function2;
                if (sFMiYaMK94T.aNB31q(function5)) {
                    i14 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i14 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i14;
            }
            if ((i11 & 16) != 0) {
                if ((i10 & 24576) == 0) {
                    function6 = function3;
                    if (sFMiYaMK94T.aNB31q(function6)) {
                        i15 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                    } else {
                        i15 = 8192;
                    }
                    i12 |= i15;
                }
                if ((i11 & 32) != 0) {
                    if ((i10 & 196608) == 0) {
                        function7 = function1;
                        if (sFMiYaMK94T.aNB31q(function7)) {
                            i16 = 131072;
                        } else {
                            i16 = 65536;
                        }
                        i12 |= i16;
                    }
                    if ((74899 & i12) == 74898) {
                        if (i17 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                        }
                        jqavh2 = jqavh3;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    } else {
                        if (i17 != 0) {
                            jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                        } else {
                            jqavh3 = jqavh2;
                        }
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                        }
                        jqavh2 = jqavh3;
                        androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                    jqavh4 = jqavh2;
                    oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                    if (oTtpwHNyeBEo != null) {
                        oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Wg91SLQ
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return FjjWA4N.oZ7qYn(composeList, jqavh4, function0, function2, function3, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i12 |= 196608;
                function7 = function1;
                if ((74899 & i12) == 74898) {
                    if (i17 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                    }
                    jqavh2 = jqavh3;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                } else {
                    if (i17 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                    }
                    jqavh2 = jqavh3;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
                jqavh4 = jqavh2;
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Wg91SLQ
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FjjWA4N.oZ7qYn(composeList, jqavh4, function0, function2, function3, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 24576;
            function6 = function3;
            if ((i11 & 32) != 0) {
                if ((i10 & 196608) == 0) {
                    function7 = function1;
                    if (sFMiYaMK94T.aNB31q(function7)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i12 |= i16;
                }
                if ((74899 & i12) == 74898) {
                    if (i17 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                    }
                    jqavh2 = jqavh3;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                } else {
                    if (i17 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                    }
                    jqavh2 = jqavh3;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
                jqavh4 = jqavh2;
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Wg91SLQ
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FjjWA4N.oZ7qYn(composeList, jqavh4, function0, function2, function3, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 196608;
            function7 = function1;
            if ((74899 & i12) == 74898) {
                if (i17 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                }
                jqavh2 = jqavh3;
                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            } else {
                if (i17 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                }
                jqavh2 = jqavh3;
                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
            jqavh4 = jqavh2;
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Wg91SLQ
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FjjWA4N.oZ7qYn(composeList, jqavh4, function0, function2, function3, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 3072;
        function5 = function2;
        if ((i11 & 16) != 0) {
            if ((i10 & 24576) == 0) {
                function6 = function3;
                if (sFMiYaMK94T.aNB31q(function6)) {
                    i15 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i15 = 8192;
                }
                i12 |= i15;
            }
            if ((i11 & 32) != 0) {
                if ((i10 & 196608) == 0) {
                    function7 = function1;
                    if (sFMiYaMK94T.aNB31q(function7)) {
                        i16 = 131072;
                    } else {
                        i16 = 65536;
                    }
                    i12 |= i16;
                }
                if ((74899 & i12) == 74898) {
                    if (i17 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                    }
                    jqavh2 = jqavh3;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                } else {
                    if (i17 != 0) {
                        jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                    } else {
                        jqavh3 = jqavh2;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                    }
                    jqavh2 = jqavh3;
                    androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
                jqavh4 = jqavh2;
                oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
                if (oTtpwHNyeBEo != null) {
                    oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Wg91SLQ
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return FjjWA4N.oZ7qYn(composeList, jqavh4, function0, function2, function3, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i12 |= 196608;
            function7 = function1;
            if ((74899 & i12) == 74898) {
                if (i17 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                }
                jqavh2 = jqavh3;
                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            } else {
                if (i17 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                }
                jqavh2 = jqavh3;
                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
            jqavh4 = jqavh2;
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Wg91SLQ
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FjjWA4N.oZ7qYn(composeList, jqavh4, function0, function2, function3, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 24576;
        function6 = function3;
        if ((i11 & 32) != 0) {
            if ((i10 & 196608) == 0) {
                function7 = function1;
                if (sFMiYaMK94T.aNB31q(function7)) {
                    i16 = 131072;
                } else {
                    i16 = 65536;
                }
                i12 |= i16;
            }
            if ((74899 & i12) == 74898) {
                if (i17 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                }
                jqavh2 = jqavh3;
                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            } else {
                if (i17 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
                }
                jqavh2 = jqavh3;
                androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
            jqavh4 = jqavh2;
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Wg91SLQ
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FjjWA4N.oZ7qYn(composeList, jqavh4, function0, function2, function3, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 196608;
        function7 = function1;
        if ((74899 & i12) == 74898) {
            if (i17 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
            }
            jqavh2 = jqavh3;
            androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        } else {
            if (i17 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(624670724, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ExpandedSuggestedListOnLanding (SuggestedListOnLanding.kt:229)");
            }
            jqavh2 = jqavh3;
            androidx.compose.foundation.layout.VVpVRy.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), null, false, 3, null), null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1235458542, true, new MY3jR(jqavh3, composeList2, function4, function5, function6, function7), sFMiYaMK94T, 54), sFMiYaMK94T, 3078, 6);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        jqavh4 = jqavh2;
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Wg91SLQ
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FjjWA4N.oZ7qYn(composeList, jqavh4, function0, function2, function3, function1, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit jAM6dcNA(ComposeList composeList, boolean z10, androidx.compose.ui.JQAVH jqavh, Function0 function0, Function0 function1, Function2 function2, Function2 function3, Function1 function4, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        rjljd6i(composeList, z10, jqavh, function0, function1, function2, function3, function4, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final ComposeList mK94T() {
        return eszJ2B0a;
    }

    public static final int mTWLV(int i10) {
        return (-i10) * 2;
    }

    public static final long n84TFkA9(QwG7ExJ qwG7ExJ) {
        return ((androidx.compose.ui.graphics.ANa7XE) qwG7ExJ.getValue()).sMxPLer();
    }

    public static final Unit oZ7qYn(ComposeList composeList, androidx.compose.ui.JQAVH jqavh, Function0 function0, Function2 function2, Function2 function3, Function1 function1, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        dUI84(composeList, jqavh, function0, function2, function3, function1, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final long oyaOvpOs(QwG7ExJ qwG7ExJ) {
        return ((androidx.compose.ui.graphics.ANa7XE) qwG7ExJ.getValue()).sMxPLer();
    }

    public static final float q1ORKN(QwG7ExJ qwG7ExJ) {
        return ((Number) qwG7ExJ.getValue()).floatValue();
    }

    public static final long qLLw0g(QwG7ExJ qwG7ExJ) {
        return ((androidx.compose.ui.graphics.ANa7XE) qwG7ExJ.getValue()).sMxPLer();
    }

    public static final Unit rJCQt16(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x016b  */
    /* JADX WARN: Code duplicated, block: B:103:0x0176  */
    /* JADX WARN: Code duplicated, block: B:106:0x019e  */
    /* JADX WARN: Code duplicated, block: B:107:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:110:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:111:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:114:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:116:0x0203  */
    /* JADX WARN: Code duplicated, block: B:119:0x0220  */
    /* JADX WARN: Code duplicated, block: B:120:0x0223  */
    /* JADX WARN: Code duplicated, block: B:123:0x0246  */
    /* JADX WARN: Code duplicated, block: B:124:0x024b  */
    /* JADX WARN: Code duplicated, block: B:127:0x026f  */
    /* JADX WARN: Code duplicated, block: B:130:0x0289  */
    /* JADX WARN: Code duplicated, block: B:131:0x028e  */
    /* JADX WARN: Code duplicated, block: B:134:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:136:0x02c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:137:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:138:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:142:0x035b  */
    /* JADX WARN: Code duplicated, block: B:145:0x0367  */
    /* JADX WARN: Code duplicated, block: B:146:0x036b  */
    /* JADX WARN: Code duplicated, block: B:149:0x038a  */
    /* JADX WARN: Code duplicated, block: B:151:0x0398  */
    /* JADX WARN: Code duplicated, block: B:154:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:157:0x03ee  */
    /* JADX WARN: Code duplicated, block: B:158:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:161:0x0411  */
    /* JADX WARN: Code duplicated, block: B:163:0x041f  */
    /* JADX WARN: Code duplicated, block: B:166:0x0465  */
    /* JADX WARN: Code duplicated, block: B:169:0x0488  */
    /* JADX WARN: Code duplicated, block: B:172:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:175:0x051e  */
    /* JADX WARN: Code duplicated, block: B:178:0x052a  */
    /* JADX WARN: Code duplicated, block: B:179:0x052e  */
    /* JADX WARN: Code duplicated, block: B:182:0x054d  */
    /* JADX WARN: Code duplicated, block: B:184:0x055b  */
    /* JADX WARN: Code duplicated, block: B:187:0x0626  */
    /* JADX WARN: Code duplicated, block: B:189:0x062a  */
    /* JADX WARN: Code duplicated, block: B:192:0x06cb  */
    /* JADX WARN: Code duplicated, block: B:196:0x06d6  */
    /* JADX WARN: Code duplicated, block: B:198:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0086  */
    /* JADX WARN: Code duplicated, block: B:37:0x0089  */
    /* JADX WARN: Code duplicated, block: B:39:0x008d  */
    /* JADX WARN: Code duplicated, block: B:41:0x0093  */
    /* JADX WARN: Code duplicated, block: B:42:0x0096  */
    /* JADX WARN: Code duplicated, block: B:46:0x009d  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:51:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:59:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:71:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:72:0x00df  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:77:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:79:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:81:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:90:0x0113 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0115  */
    /* JADX WARN: Code duplicated, block: B:92:0x0118  */
    /* JADX WARN: Code duplicated, block: B:95:0x011f  */
    /* JADX WARN: Code duplicated, block: B:98:0x0136  */
    /* JADX WARN: Code duplicated, block: B:99:0x0141  */
    public static final void rjljd6i(final ComposeList suggestedReminders, final boolean z10, androidx.compose.ui.JQAVH jqavh, final Function0 onToggleSuggestedRemindersState, final Function0 onCreateNewReminderClicked, final Function2 onSetReminderClicked, final Function2 onRemoveSuggestedReminder, final Function1 onSuggestedReminderCardClicked, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.JQAVH jqavh2;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        androidx.compose.ui.JQAVH jqavh3;
        long jZDWsfFRp;
        final QwG7ExJ qwG7ExJEszJ2B0a;
        long jZDWsfFRp2;
        final QwG7ExJ qwG7ExJEszJ2B0a2;
        long jZDWsfFRp3;
        final QwG7ExJ qwG7ExJEszJ2B0a3;
        long jZDWsfFRp4;
        final QwG7ExJ qwG7ExJEszJ2B0a4;
        int i18;
        int i19;
        final long jEszJ2B0a;
        long jEszJ2B0a2;
        final QwG7ExJ qwG7ExJIvfTYNl;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        float f10;
        int size;
        int i20;
        float fQLLw0g;
        int iEszJ2B0a;
        Function0 function0EszJ2B0a;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a;
        Function2 function2AXYSYCVY;
        int iEszJ2B0a2;
        Function0 function0EszJ2B0a2;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2;
        Function2 function2AXYSYCVY2;
        Object objSgXstV2;
        Object objSgXstV3;
        Object objSgXstV4;
        int iEszJ2B0a3;
        Function0 function0EszJ2B0a3;
        androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a3;
        Function2 function2AXYSYCVY3;
        int i21;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        final androidx.compose.ui.JQAVH jqavh4;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(suggestedReminders, "suggestedReminders");
        Intrinsics.checkNotNullParameter(onToggleSuggestedRemindersState, "onToggleSuggestedRemindersState");
        Intrinsics.checkNotNullParameter(onCreateNewReminderClicked, "onCreateNewReminderClicked");
        Intrinsics.checkNotNullParameter(onSetReminderClicked, "onSetReminderClicked");
        Intrinsics.checkNotNullParameter(onRemoveSuggestedReminder, "onRemoveSuggestedReminder");
        Intrinsics.checkNotNullParameter(onSuggestedReminderCardClicked, "onSuggestedReminderCardClicked");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-36382590);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.mTWLV(suggestedReminders) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.rtsRj(z10) ? 32 : 16;
        }
        int i22 = i11 & 4;
        if (i22 == 0) {
            if ((i10 & 384) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? 256 : 128;
            }
            if ((i11 & 8) != 0) {
                i12 |= 3072;
            } else if ((i10 & 3072) == 0) {
                if (sFMiYaMK94T.aNB31q(onToggleSuggestedRemindersState)) {
                    i13 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i13 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i13;
            }
            if ((i11 & 16) != 0) {
                i12 |= 24576;
            } else if ((i10 & 24576) == 0) {
                if (sFMiYaMK94T.aNB31q(onCreateNewReminderClicked)) {
                    i14 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i14 = 8192;
                }
                i12 |= i14;
            }
            if ((i11 & 32) != 0) {
                i12 |= 196608;
            } else if ((i10 & 196608) == 0) {
                if (sFMiYaMK94T.aNB31q(onSetReminderClicked)) {
                    i15 = 131072;
                } else {
                    i15 = 65536;
                }
                i12 |= i15;
            }
            if ((i11 & 64) != 0) {
                i12 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (sFMiYaMK94T.aNB31q(onRemoveSuggestedReminder)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i12 |= i16;
            }
            if ((i11 & 128) != 0) {
                i12 |= 12582912;
            } else if ((i10 & 12582912) == 0) {
                if (sFMiYaMK94T.aNB31q(onSuggestedReminderCardClicked)) {
                    i17 = 8388608;
                } else {
                    i17 = 4194304;
                }
                i12 |= i17;
            }
            if ((4793491 & i12) == 4793490 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i22 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-36382590, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.SuggestedRemindersOnLanding (SuggestedListOnLanding.kt:84)");
                }
                androidx.compose.animation.core.AjKBk ajKBkUYRSwDm = androidx.compose.animation.core.JQAVH.uYRSwDm(500, 0, null, 6, null);
                sFMiYaMK94T.rJCQt16(-1064302046);
                if (z10) {
                    jZDWsfFRp = yse280u.AAnYcst.eszJ2B0a(com.paytm.android.pd.tomobile.W7Cnq5.ivfTYNl(Kc.AAnYcst.backgroundOffset1Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
                } else {
                    jZDWsfFRp = androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4293914109L);
                }
                sFMiYaMK94T.uYRSwDm();
                qwG7ExJEszJ2B0a = androidx.compose.animation.BgOcqi.eszJ2B0a(jZDWsfFRp, ajKBkUYRSwDm, null, null, sFMiYaMK94T, 48, 12);
                androidx.compose.animation.core.AjKBk ajKBkUYRSwDm2 = androidx.compose.animation.core.JQAVH.uYRSwDm(500, 0, null, 6, null);
                sFMiYaMK94T.rJCQt16(-1064294650);
                if (z10) {
                    jZDWsfFRp2 = yse280u.AAnYcst.eszJ2B0a(com.paytm.android.pd.tomobile.W7Cnq5.ivfTYNl(Kc.AAnYcst.backgroundOffset1Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
                } else {
                    jZDWsfFRp2 = androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4293653244L);
                }
                sFMiYaMK94T.uYRSwDm();
                qwG7ExJEszJ2B0a2 = androidx.compose.animation.BgOcqi.eszJ2B0a(jZDWsfFRp2, ajKBkUYRSwDm2, null, null, sFMiYaMK94T, 48, 12);
                androidx.compose.animation.core.AjKBk ajKBkUYRSwDm3 = androidx.compose.animation.core.JQAVH.uYRSwDm(500, 0, null, 6, null);
                sFMiYaMK94T.rJCQt16(-1064287130);
                if (z10) {
                    jZDWsfFRp3 = yse280u.AAnYcst.eszJ2B0a(com.paytm.android.pd.tomobile.W7Cnq5.ivfTYNl(Kc.AAnYcst.backgroundOffset1Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
                } else {
                    jZDWsfFRp3 = androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4292078591L);
                }
                sFMiYaMK94T.uYRSwDm();
                qwG7ExJEszJ2B0a3 = androidx.compose.animation.BgOcqi.eszJ2B0a(jZDWsfFRp3, ajKBkUYRSwDm3, null, null, sFMiYaMK94T, 48, 12);
                androidx.compose.animation.core.AjKBk ajKBkUYRSwDm4 = androidx.compose.animation.core.JQAVH.uYRSwDm(500, 0, null, 6, null);
                sFMiYaMK94T.rJCQt16(-1064279610);
                if (z10) {
                    jZDWsfFRp4 = yse280u.AAnYcst.eszJ2B0a(com.paytm.android.pd.tomobile.W7Cnq5.ivfTYNl(Kc.AAnYcst.backgroundOffset1Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
                } else {
                    jZDWsfFRp4 = androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4291877119L);
                }
                sFMiYaMK94T.uYRSwDm();
                qwG7ExJEszJ2B0a4 = androidx.compose.animation.BgOcqi.eszJ2B0a(jZDWsfFRp4, ajKBkUYRSwDm4, null, null, sFMiYaMK94T, 48, 12);
                androidx.compose.animation.core.AjKBk ajKBkUYRSwDm5 = androidx.compose.animation.core.JQAVH.uYRSwDm(300, 0, null, 6, null);
                if (z10) {
                    i18 = Kc.AAnYcst.textNeutralStrong;
                } else {
                    i18 = Kc.AAnYcst.textUniversalDark;
                }
                QwG7ExJ qwG7ExJEszJ2B0a5 = androidx.compose.animation.BgOcqi.eszJ2B0a(com.paytm.android.pd.tomobile.W7Cnq5.dUI84(i18, sFMiYaMK94T, 0), ajKBkUYRSwDm5, null, null, sFMiYaMK94T, 48, 12);
                androidx.compose.animation.core.AjKBk ajKBkUYRSwDm6 = androidx.compose.animation.core.JQAVH.uYRSwDm(300, 0, null, 6, null);
                if (z10) {
                    i19 = Kc.AAnYcst.iconNeutralStrong;
                } else {
                    i19 = Kc.AAnYcst.iconUniversalDark;
                }
                QwG7ExJ qwG7ExJEszJ2B0a6 = androidx.compose.animation.BgOcqi.eszJ2B0a(com.paytm.android.pd.tomobile.W7Cnq5.dUI84(i19, sFMiYaMK94T, 0), ajKBkUYRSwDm6, null, null, sFMiYaMK94T, 48, 12);
                jEszJ2B0a = fu36n3.GU39Hcg.eszJ2B0a(0.0f, 0.0f);
                androidx.compose.animation.core.AjKBk ajKBkUYRSwDm7 = androidx.compose.animation.core.JQAVH.uYRSwDm(500, 0, null, 6, null);
                if (z10) {
                    jEszJ2B0a2 = fu36n3.GU39Hcg.eszJ2B0a(0.0f, 1000.0f);
                } else {
                    jEszJ2B0a2 = fu36n3.GU39Hcg.eszJ2B0a(1000.0f, 0.0f);
                }
                qwG7ExJIvfTYNl = androidx.compose.animation.core.RFQ3AA8.ivfTYNl(jEszJ2B0a2, ajKBkUYRSwDm7, null, null, sFMiYaMK94T, 48, 12);
                sFMiYaMK94T.rJCQt16(-1064254535);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = SvaBAkIt.ivfTYNl(new Function0() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.VaiTyLF
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return FjjWA4N.sMxPLer(jEszJ2B0a, qwG7ExJEszJ2B0a, qwG7ExJEszJ2B0a2, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a4, qwG7ExJIvfTYNl);
                        }
                    });
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                QwG7ExJ qwG7ExJ = (QwG7ExJ) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.animation.core.AjKBk ajKBkUYRSwDm8 = androidx.compose.animation.core.JQAVH.uYRSwDm(500, 0, null, 6, null);
                if (z10) {
                    f10 = 180.0f;
                } else {
                    f10 = 0.0f;
                }
                QwG7ExJ qwG7ExJZDWsfFRp = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f10, ajKBkUYRSwDm8, 0.0f, null, null, sFMiYaMK94T, 48, 28);
                size = suggestedReminders.size() - 1;
                androidx.compose.animation.core.AjKBk ajKBkUYRSwDm9 = androidx.compose.animation.core.JQAVH.uYRSwDm(500, 0, null, 6, null);
                if (z10) {
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(16);
                } else {
                    if (size >= 3) {
                        i20 = 3;
                    } else {
                        i20 = size;
                    }
                    fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(24) + fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(LksRT6.zDWsfFRp() * i20) - fxz8mb.GU39Hcg.qLLw0g(LksRT6.ivfTYNl() * (i20 - 1))));
                }
                QwG7ExJ qwG7ExJELbhX59K = androidx.compose.animation.core.RFQ3AA8.eLbhX59K(fQLLw0g, ajKBkUYRSwDm9, null, null, sFMiYaMK94T, 48, 12);
                float f11 = 20;
                androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(jqavh3, r11p5ikb.GU39Hcg.dUI84(fxz8mb.GU39Hcg.qLLw0g(f11), fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, 0.0f, 12, null)), c1pvtY(qwG7ExJ), null, 0.0f, 6, null), 0.0f, 1, null);
                androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
                androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn = n1vNRFSd.oZ7qYn();
                androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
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
                sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
                function2AXYSYCVY = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                    sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                    sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
                androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
                androidx.compose.ui.JQAVH.MY3jR mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
                androidx.compose.ui.JQAVH jqavhRjljd6i = androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR4, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(52));
                androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
                iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i);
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
                sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
                function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                    sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                    sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
                float f12 = 12;
                androidx.compose.ui.JQAVH jqavhUYRSwDm = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Bv3FS.eszJ2B0a.dUI84(mY3jR4, mY3jR2.oZ7qYn()), fxz8mb.GU39Hcg.qLLw0g(f12), 0.0f, 0.0f, 0.0f, 14, null);
                boolean z11 = !z10;
                sFMiYaMK94T.rJCQt16(-1559816262);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ROakya
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(FjjWA4N.yxejkub(((Integer) obj).intValue()));
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.animation.H8UuVVi h8UuVViJdF33N = androidx.compose.animation.Jg4Z0Io9.jdF33N(null, (Function1) objSgXstV2, 1, null);
                sFMiYaMK94T.rJCQt16(-1559814438);
                objSgXstV3 = sFMiYaMK94T.sgXstV();
                if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                    objSgXstV3 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.CPitRVD
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return Integer.valueOf(FjjWA4N.mTWLV(((Integer) obj).intValue()));
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV3);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.animation.HicDZW.osx7Pl0E(z11, jqavhUYRSwDm, h8UuVViJdF33N, androidx.compose.animation.Jg4Z0Io9.ceTXybVl(null, (Function1) objSgXstV3, 1, null), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1448496170, true, new AAnYcst(suggestedReminders), sFMiYaMK94T, 54), sFMiYaMK94T, 200064, 16);
                int i23 = i12;
                androidx.compose.ui.JQAVH jqavh5 = jqavh3;
                androidx.compose.ui.JQAVH jqavhOZ7qYn2 = com.paytm.android.pd.common.compose.RkdvoZ.oZ7qYn(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR4, 0.0f, 1, null), false, null, 0L, onToggleSuggestedRemindersState, 7, null);
                sFMiYaMK94T.rJCQt16(-1559798479);
                objSgXstV4 = sFMiYaMK94T.sgXstV();
                if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                    objSgXstV4 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.BcXKTU
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return FjjWA4N.rJCQt16((androidx.compose.ui.semantics.XR9Xco) obj);
                        }
                    };
                    sFMiYaMK94T.z3luKc(objSgXstV4);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhOZ7qYn2, true, (Function1) objSgXstV4);
                androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd.dUI84(), mY3jR2.rjljd6i(), sFMiYaMK94T, 48);
                iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
                androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp3 = sFMiYaMK94T.zDWsfFRp();
                androidx.compose.ui.JQAVH jqavhOsx7Pl0E3 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhELbhX59K);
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
                sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdAXYSYCVY, mY3jR3.ivfTYNl());
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp3, mY3jR3.dUI84());
                function2AXYSYCVY3 = mY3jR3.aXYSYCVY();
                if (sFMiYaEszJ2B0a3.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a3.sgXstV(), Integer.valueOf(iEszJ2B0a3))) {
                    sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                    sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
                }
                WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E3, mY3jR3.osx7Pl0E());
                androidx.compose.foundation.layout.BcXKTU bcXKTU = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(jqavh5, uTIfLNK0(qwG7ExJELbhX59K)), sFMiYaMK94T, 0);
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.eszJ2B0a(p760z3.SFMiYa.pd_reminders_suggestions_count, size, new Object[]{Integer.valueOf(size)}, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(bcXKTU.eszJ2B0a(mY3jR4, 1.0f, true), "suggestedSectionStripText"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).zDWsfFRp(), oyaOvpOs(qwG7ExJEszJ2B0a5), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYaMK94T, 0, 0, 65532);
                androidx.compose.ui.graphics.vector.LNd998w lNd998wAXYSYCVY = yse280u.Lx1jI.aXYSYCVY(androidx.compose.ui.graphics.vector.LNd998w.qLLw0g, Kc.N1vNRFSd.arrow_up, sFMiYaMK94T, 6);
                androidx.compose.ui.graphics.CpUzy cpUzyAXYSYCVY = androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, n84TFkA9(qwG7ExJEszJ2B0a6), 0, 2, null);
                if (z10) {
                    i21 = p760z3.VI3TfJlk.pd_a11y_collapse_suggested_reminders;
                } else {
                    i21 = p760z3.VI3TfJlk.pd_a11y_expand_suggested_reminders;
                }
                androidx.compose.foundation.O0DWnU.aXYSYCVY(lNd998wAXYSYCVY, yse280u.JQAVH.aXYSYCVY(i21, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.draw.Gyx10a.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(f11)), q1ORKN(qwG7ExJZDWsfFRp)), "suggestedSectionStripChevron"), null, null, 0.0f, cpUzyAXYSYCVY, sFMiYaMK94T, 0, 56);
                androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(f12)), sFMiYaMK94T, 6);
                sFMiYaMK94T.dUI84();
                sFMiYaMK94T.dUI84();
                androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt6, z10, null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1762549328, true, new RFQ3AA8(suggestedReminders, onCreateNewReminderClicked, onSetReminderClicked, onRemoveSuggestedReminder, onSuggestedReminderCardClicked), sFMiYaMK94T, 54), sFMiYaMK94T, (i23 & 112) | 1600518, 18);
                sFMiYa2 = sFMiYaMK94T;
                sFMiYa2.dUI84();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh5;
            } else {
                sFMiYaMK94T.qLLw0g();
                sFMiYa2 = sFMiYaMK94T;
                jqavh4 = jqavh2;
            }
            oTtpwHNyeBEo = sFMiYa2.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.AjKBk
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return FjjWA4N.jAM6dcNA(suggestedReminders, z10, jqavh4, onToggleSuggestedRemindersState, onCreateNewReminderClicked, onSetReminderClicked, onRemoveSuggestedReminder, onSuggestedReminderCardClicked, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 384;
        jqavh2 = jqavh;
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            if (sFMiYaMK94T.aNB31q(onToggleSuggestedRemindersState)) {
                i13 = EmiUtil.EMI_PLAN_REQUEST_CODE;
            } else {
                i13 = RedirectTrail.MAX_SERIALIZED_LEN;
            }
            i12 |= i13;
        }
        if ((i11 & 16) != 0) {
            i12 |= 24576;
        } else if ((i10 & 24576) == 0) {
            if (sFMiYaMK94T.aNB31q(onCreateNewReminderClicked)) {
                i14 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
            } else {
                i14 = 8192;
            }
            i12 |= i14;
        }
        if ((i11 & 32) != 0) {
            i12 |= 196608;
        } else if ((i10 & 196608) == 0) {
            if (sFMiYaMK94T.aNB31q(onSetReminderClicked)) {
                i15 = 131072;
            } else {
                i15 = 65536;
            }
            i12 |= i15;
        }
        if ((i11 & 64) != 0) {
            i12 |= 1572864;
        } else if ((i10 & 1572864) == 0) {
            if (sFMiYaMK94T.aNB31q(onRemoveSuggestedReminder)) {
                i16 = 1048576;
            } else {
                i16 = 524288;
            }
            i12 |= i16;
        }
        if ((i11 & 128) != 0) {
            i12 |= 12582912;
        } else if ((i10 & 12582912) == 0) {
            if (sFMiYaMK94T.aNB31q(onSuggestedReminderCardClicked)) {
                i17 = 8388608;
            } else {
                i17 = 4194304;
            }
            i12 |= i17;
        }
        if ((4793491 & i12) == 4793490) {
            if (i22 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-36382590, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.SuggestedRemindersOnLanding (SuggestedListOnLanding.kt:84)");
            }
            androidx.compose.animation.core.AjKBk ajKBkUYRSwDm10 = androidx.compose.animation.core.JQAVH.uYRSwDm(500, 0, null, 6, null);
            sFMiYaMK94T.rJCQt16(-1064302046);
            if (z10) {
                jZDWsfFRp = yse280u.AAnYcst.eszJ2B0a(com.paytm.android.pd.tomobile.W7Cnq5.ivfTYNl(Kc.AAnYcst.backgroundOffset1Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
            } else {
                jZDWsfFRp = androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4293914109L);
            }
            sFMiYaMK94T.uYRSwDm();
            qwG7ExJEszJ2B0a = androidx.compose.animation.BgOcqi.eszJ2B0a(jZDWsfFRp, ajKBkUYRSwDm10, null, null, sFMiYaMK94T, 48, 12);
            androidx.compose.animation.core.AjKBk ajKBkUYRSwDm11 = androidx.compose.animation.core.JQAVH.uYRSwDm(500, 0, null, 6, null);
            sFMiYaMK94T.rJCQt16(-1064294650);
            if (z10) {
                jZDWsfFRp2 = yse280u.AAnYcst.eszJ2B0a(com.paytm.android.pd.tomobile.W7Cnq5.ivfTYNl(Kc.AAnYcst.backgroundOffset1Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
            } else {
                jZDWsfFRp2 = androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4293653244L);
            }
            sFMiYaMK94T.uYRSwDm();
            qwG7ExJEszJ2B0a2 = androidx.compose.animation.BgOcqi.eszJ2B0a(jZDWsfFRp2, ajKBkUYRSwDm11, null, null, sFMiYaMK94T, 48, 12);
            androidx.compose.animation.core.AjKBk ajKBkUYRSwDm12 = androidx.compose.animation.core.JQAVH.uYRSwDm(500, 0, null, 6, null);
            sFMiYaMK94T.rJCQt16(-1064287130);
            if (z10) {
                jZDWsfFRp3 = yse280u.AAnYcst.eszJ2B0a(com.paytm.android.pd.tomobile.W7Cnq5.ivfTYNl(Kc.AAnYcst.backgroundOffset1Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
            } else {
                jZDWsfFRp3 = androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4292078591L);
            }
            sFMiYaMK94T.uYRSwDm();
            qwG7ExJEszJ2B0a3 = androidx.compose.animation.BgOcqi.eszJ2B0a(jZDWsfFRp3, ajKBkUYRSwDm12, null, null, sFMiYaMK94T, 48, 12);
            androidx.compose.animation.core.AjKBk ajKBkUYRSwDm13 = androidx.compose.animation.core.JQAVH.uYRSwDm(500, 0, null, 6, null);
            sFMiYaMK94T.rJCQt16(-1064279610);
            if (z10) {
                jZDWsfFRp4 = yse280u.AAnYcst.eszJ2B0a(com.paytm.android.pd.tomobile.W7Cnq5.ivfTYNl(Kc.AAnYcst.backgroundOffset1Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
            } else {
                jZDWsfFRp4 = androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4291877119L);
            }
            sFMiYaMK94T.uYRSwDm();
            qwG7ExJEszJ2B0a4 = androidx.compose.animation.BgOcqi.eszJ2B0a(jZDWsfFRp4, ajKBkUYRSwDm13, null, null, sFMiYaMK94T, 48, 12);
            androidx.compose.animation.core.AjKBk ajKBkUYRSwDm14 = androidx.compose.animation.core.JQAVH.uYRSwDm(300, 0, null, 6, null);
            if (z10) {
                i18 = Kc.AAnYcst.textNeutralStrong;
            } else {
                i18 = Kc.AAnYcst.textUniversalDark;
            }
            QwG7ExJ qwG7ExJEszJ2B0a7 = androidx.compose.animation.BgOcqi.eszJ2B0a(com.paytm.android.pd.tomobile.W7Cnq5.dUI84(i18, sFMiYaMK94T, 0), ajKBkUYRSwDm14, null, null, sFMiYaMK94T, 48, 12);
            androidx.compose.animation.core.AjKBk ajKBkUYRSwDm15 = androidx.compose.animation.core.JQAVH.uYRSwDm(300, 0, null, 6, null);
            if (z10) {
                i19 = Kc.AAnYcst.iconNeutralStrong;
            } else {
                i19 = Kc.AAnYcst.iconUniversalDark;
            }
            QwG7ExJ qwG7ExJEszJ2B0a8 = androidx.compose.animation.BgOcqi.eszJ2B0a(com.paytm.android.pd.tomobile.W7Cnq5.dUI84(i19, sFMiYaMK94T, 0), ajKBkUYRSwDm15, null, null, sFMiYaMK94T, 48, 12);
            jEszJ2B0a = fu36n3.GU39Hcg.eszJ2B0a(0.0f, 0.0f);
            androidx.compose.animation.core.AjKBk ajKBkUYRSwDm16 = androidx.compose.animation.core.JQAVH.uYRSwDm(500, 0, null, 6, null);
            if (z10) {
                jEszJ2B0a2 = fu36n3.GU39Hcg.eszJ2B0a(0.0f, 1000.0f);
            } else {
                jEszJ2B0a2 = fu36n3.GU39Hcg.eszJ2B0a(1000.0f, 0.0f);
            }
            qwG7ExJIvfTYNl = androidx.compose.animation.core.RFQ3AA8.ivfTYNl(jEszJ2B0a2, ajKBkUYRSwDm16, null, null, sFMiYaMK94T, 48, 12);
            sFMiYaMK94T.rJCQt16(-1064254535);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = SvaBAkIt.ivfTYNl(new Function0() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.VaiTyLF
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FjjWA4N.sMxPLer(jEszJ2B0a, qwG7ExJEszJ2B0a, qwG7ExJEszJ2B0a2, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a4, qwG7ExJIvfTYNl);
                    }
                });
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            QwG7ExJ qwG7ExJ2 = (QwG7ExJ) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.animation.core.AjKBk ajKBkUYRSwDm17 = androidx.compose.animation.core.JQAVH.uYRSwDm(500, 0, null, 6, null);
            if (z10) {
                f10 = 180.0f;
            } else {
                f10 = 0.0f;
            }
            QwG7ExJ qwG7ExJZDWsfFRp2 = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f10, ajKBkUYRSwDm17, 0.0f, null, null, sFMiYaMK94T, 48, 28);
            size = suggestedReminders.size() - 1;
            androidx.compose.animation.core.AjKBk ajKBkUYRSwDm18 = androidx.compose.animation.core.JQAVH.uYRSwDm(500, 0, null, 6, null);
            if (z10) {
                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(16);
            } else {
                if (size >= 3) {
                    i20 = 3;
                } else {
                    i20 = size;
                }
                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(24) + fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(LksRT6.zDWsfFRp() * i20) - fxz8mb.GU39Hcg.qLLw0g(LksRT6.ivfTYNl() * (i20 - 1))));
            }
            QwG7ExJ qwG7ExJELbhX59K2 = androidx.compose.animation.core.RFQ3AA8.eLbhX59K(fQLLw0g, ajKBkUYRSwDm18, null, null, sFMiYaMK94T, 48, 12);
            float f13 = 20;
            androidx.compose.ui.JQAVH jqavhOZ7qYn3 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(jqavh3, r11p5ikb.GU39Hcg.dUI84(fxz8mb.GU39Hcg.qLLw0g(f13), fxz8mb.GU39Hcg.qLLw0g(f13), 0.0f, 0.0f, 12, null)), c1pvtY(qwG7ExJ2), null, 0.0f, 6, null), 0.0f, 1, null);
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd2 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn2 = n1vNRFSd2.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR5 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a2 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn2, mY3jR5.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp4 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E4 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn3);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a2, mY3jR6.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp4, mY3jR6.dUI84());
            function2AXYSYCVY = mY3jR6.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E4, mY3jR6.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt7 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH.MY3jR mY3jR7 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhRjljd6i2 = androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR7, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(52));
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn2 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR5.yxejkub(), false);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp5 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E5 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i2);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn2, mY3jR6.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp5, mY3jR6.dUI84());
            function2AXYSYCVY2 = mY3jR6.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E5, mY3jR6.osx7Pl0E());
            float f14 = 12;
            androidx.compose.ui.JQAVH jqavhUYRSwDm2 = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Bv3FS.eszJ2B0a.dUI84(mY3jR7, mY3jR5.oZ7qYn()), fxz8mb.GU39Hcg.qLLw0g(f14), 0.0f, 0.0f, 0.0f, 14, null);
            boolean z12 = !z10;
            sFMiYaMK94T.rJCQt16(-1559816262);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ROakya
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(FjjWA4N.yxejkub(((Integer) obj).intValue()));
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.animation.H8UuVVi h8UuVViJdF33N2 = androidx.compose.animation.Jg4Z0Io9.jdF33N(null, (Function1) objSgXstV2, 1, null);
            sFMiYaMK94T.rJCQt16(-1559814438);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.CPitRVD
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(FjjWA4N.mTWLV(((Integer) obj).intValue()));
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.animation.HicDZW.osx7Pl0E(z12, jqavhUYRSwDm2, h8UuVViJdF33N2, androidx.compose.animation.Jg4Z0Io9.ceTXybVl(null, (Function1) objSgXstV3, 1, null), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1448496170, true, new AAnYcst(suggestedReminders), sFMiYaMK94T, 54), sFMiYaMK94T, 200064, 16);
            int i24 = i12;
            androidx.compose.ui.JQAVH jqavh6 = jqavh3;
            androidx.compose.ui.JQAVH jqavhOZ7qYn4 = com.paytm.android.pd.common.compose.RkdvoZ.oZ7qYn(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR7, 0.0f, 1, null), false, null, 0L, onToggleSuggestedRemindersState, 7, null);
            sFMiYaMK94T.rJCQt16(-1559798479);
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.BcXKTU
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FjjWA4N.rJCQt16((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhELbhX59K2 = androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhOZ7qYn4, true, (Function1) objSgXstV4);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY2 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd2.dUI84(), mY3jR5.rjljd6i(), sFMiYaMK94T, 48);
            iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp6 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E6 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhELbhX59K2);
            function0EszJ2B0a3 = mY3jR6.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdAXYSYCVY2, mY3jR6.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp6, mY3jR6.dUI84());
            function2AXYSYCVY3 = mY3jR6.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            } else {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E6, mY3jR6.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU2 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(jqavh6, uTIfLNK0(qwG7ExJELbhX59K2)), sFMiYaMK94T, 0);
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.eszJ2B0a(p760z3.SFMiYa.pd_reminders_suggestions_count, size, new Object[]{Integer.valueOf(size)}, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(bcXKTU2.eszJ2B0a(mY3jR7, 1.0f, true), "suggestedSectionStripText"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).zDWsfFRp(), oyaOvpOs(qwG7ExJEszJ2B0a7), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYaMK94T, 0, 0, 65532);
            androidx.compose.ui.graphics.vector.LNd998w lNd998wAXYSYCVY2 = yse280u.Lx1jI.aXYSYCVY(androidx.compose.ui.graphics.vector.LNd998w.qLLw0g, Kc.N1vNRFSd.arrow_up, sFMiYaMK94T, 6);
            androidx.compose.ui.graphics.CpUzy cpUzyAXYSYCVY2 = androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, n84TFkA9(qwG7ExJEszJ2B0a8), 0, 2, null);
            if (z10) {
                i21 = p760z3.VI3TfJlk.pd_a11y_collapse_suggested_reminders;
            } else {
                i21 = p760z3.VI3TfJlk.pd_a11y_expand_suggested_reminders;
            }
            androidx.compose.foundation.O0DWnU.aXYSYCVY(lNd998wAXYSYCVY2, yse280u.JQAVH.aXYSYCVY(i21, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.draw.Gyx10a.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR7, fxz8mb.GU39Hcg.qLLw0g(f13)), q1ORKN(qwG7ExJZDWsfFRp2)), "suggestedSectionStripChevron"), null, null, 0.0f, cpUzyAXYSYCVY2, sFMiYaMK94T, 0, 56);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR7, fxz8mb.GU39Hcg.qLLw0g(f14)), sFMiYaMK94T, 6);
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.dUI84();
            androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt7, z10, null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1762549328, true, new RFQ3AA8(suggestedReminders, onCreateNewReminderClicked, onSetReminderClicked, onRemoveSuggestedReminder, onSuggestedReminderCardClicked), sFMiYaMK94T, 54), sFMiYaMK94T, (i24 & 112) | 1600518, 18);
            sFMiYa2 = sFMiYaMK94T;
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh6;
        } else {
            if (i22 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-36382590, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.SuggestedRemindersOnLanding (SuggestedListOnLanding.kt:84)");
            }
            androidx.compose.animation.core.AjKBk ajKBkUYRSwDm19 = androidx.compose.animation.core.JQAVH.uYRSwDm(500, 0, null, 6, null);
            sFMiYaMK94T.rJCQt16(-1064302046);
            if (z10) {
                jZDWsfFRp = yse280u.AAnYcst.eszJ2B0a(com.paytm.android.pd.tomobile.W7Cnq5.ivfTYNl(Kc.AAnYcst.backgroundOffset1Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
            } else {
                jZDWsfFRp = androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4293914109L);
            }
            sFMiYaMK94T.uYRSwDm();
            qwG7ExJEszJ2B0a = androidx.compose.animation.BgOcqi.eszJ2B0a(jZDWsfFRp, ajKBkUYRSwDm19, null, null, sFMiYaMK94T, 48, 12);
            androidx.compose.animation.core.AjKBk ajKBkUYRSwDm110 = androidx.compose.animation.core.JQAVH.uYRSwDm(500, 0, null, 6, null);
            sFMiYaMK94T.rJCQt16(-1064294650);
            if (z10) {
                jZDWsfFRp2 = yse280u.AAnYcst.eszJ2B0a(com.paytm.android.pd.tomobile.W7Cnq5.ivfTYNl(Kc.AAnYcst.backgroundOffset1Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
            } else {
                jZDWsfFRp2 = androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4293653244L);
            }
            sFMiYaMK94T.uYRSwDm();
            qwG7ExJEszJ2B0a2 = androidx.compose.animation.BgOcqi.eszJ2B0a(jZDWsfFRp2, ajKBkUYRSwDm110, null, null, sFMiYaMK94T, 48, 12);
            androidx.compose.animation.core.AjKBk ajKBkUYRSwDm111 = androidx.compose.animation.core.JQAVH.uYRSwDm(500, 0, null, 6, null);
            sFMiYaMK94T.rJCQt16(-1064287130);
            if (z10) {
                jZDWsfFRp3 = yse280u.AAnYcst.eszJ2B0a(com.paytm.android.pd.tomobile.W7Cnq5.ivfTYNl(Kc.AAnYcst.backgroundOffset1Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
            } else {
                jZDWsfFRp3 = androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4292078591L);
            }
            sFMiYaMK94T.uYRSwDm();
            qwG7ExJEszJ2B0a3 = androidx.compose.animation.BgOcqi.eszJ2B0a(jZDWsfFRp3, ajKBkUYRSwDm111, null, null, sFMiYaMK94T, 48, 12);
            androidx.compose.animation.core.AjKBk ajKBkUYRSwDm112 = androidx.compose.animation.core.JQAVH.uYRSwDm(500, 0, null, 6, null);
            sFMiYaMK94T.rJCQt16(-1064279610);
            if (z10) {
                jZDWsfFRp4 = yse280u.AAnYcst.eszJ2B0a(com.paytm.android.pd.tomobile.W7Cnq5.ivfTYNl(Kc.AAnYcst.backgroundOffset1Weak, sFMiYaMK94T, 0), sFMiYaMK94T, 0);
            } else {
                jZDWsfFRp4 = androidx.compose.ui.graphics.IvVqPzQ.zDWsfFRp(4291877119L);
            }
            sFMiYaMK94T.uYRSwDm();
            qwG7ExJEszJ2B0a4 = androidx.compose.animation.BgOcqi.eszJ2B0a(jZDWsfFRp4, ajKBkUYRSwDm112, null, null, sFMiYaMK94T, 48, 12);
            androidx.compose.animation.core.AjKBk ajKBkUYRSwDm113 = androidx.compose.animation.core.JQAVH.uYRSwDm(300, 0, null, 6, null);
            if (z10) {
                i18 = Kc.AAnYcst.textNeutralStrong;
            } else {
                i18 = Kc.AAnYcst.textUniversalDark;
            }
            QwG7ExJ qwG7ExJEszJ2B0a9 = androidx.compose.animation.BgOcqi.eszJ2B0a(com.paytm.android.pd.tomobile.W7Cnq5.dUI84(i18, sFMiYaMK94T, 0), ajKBkUYRSwDm113, null, null, sFMiYaMK94T, 48, 12);
            androidx.compose.animation.core.AjKBk ajKBkUYRSwDm114 = androidx.compose.animation.core.JQAVH.uYRSwDm(300, 0, null, 6, null);
            if (z10) {
                i19 = Kc.AAnYcst.iconNeutralStrong;
            } else {
                i19 = Kc.AAnYcst.iconUniversalDark;
            }
            QwG7ExJ qwG7ExJEszJ2B0a10 = androidx.compose.animation.BgOcqi.eszJ2B0a(com.paytm.android.pd.tomobile.W7Cnq5.dUI84(i19, sFMiYaMK94T, 0), ajKBkUYRSwDm114, null, null, sFMiYaMK94T, 48, 12);
            jEszJ2B0a = fu36n3.GU39Hcg.eszJ2B0a(0.0f, 0.0f);
            androidx.compose.animation.core.AjKBk ajKBkUYRSwDm115 = androidx.compose.animation.core.JQAVH.uYRSwDm(500, 0, null, 6, null);
            if (z10) {
                jEszJ2B0a2 = fu36n3.GU39Hcg.eszJ2B0a(0.0f, 1000.0f);
            } else {
                jEszJ2B0a2 = fu36n3.GU39Hcg.eszJ2B0a(1000.0f, 0.0f);
            }
            qwG7ExJIvfTYNl = androidx.compose.animation.core.RFQ3AA8.ivfTYNl(jEszJ2B0a2, ajKBkUYRSwDm115, null, null, sFMiYaMK94T, 48, 12);
            sFMiYaMK94T.rJCQt16(-1064254535);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = SvaBAkIt.ivfTYNl(new Function0() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.VaiTyLF
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return FjjWA4N.sMxPLer(jEszJ2B0a, qwG7ExJEszJ2B0a, qwG7ExJEszJ2B0a2, qwG7ExJEszJ2B0a3, qwG7ExJEszJ2B0a4, qwG7ExJIvfTYNl);
                    }
                });
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            QwG7ExJ qwG7ExJ3 = (QwG7ExJ) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.animation.core.AjKBk ajKBkUYRSwDm116 = androidx.compose.animation.core.JQAVH.uYRSwDm(500, 0, null, 6, null);
            if (z10) {
                f10 = 180.0f;
            } else {
                f10 = 0.0f;
            }
            QwG7ExJ qwG7ExJZDWsfFRp3 = androidx.compose.animation.core.RFQ3AA8.zDWsfFRp(f10, ajKBkUYRSwDm116, 0.0f, null, null, sFMiYaMK94T, 48, 28);
            size = suggestedReminders.size() - 1;
            androidx.compose.animation.core.AjKBk ajKBkUYRSwDm117 = androidx.compose.animation.core.JQAVH.uYRSwDm(500, 0, null, 6, null);
            if (z10) {
                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(16);
            } else {
                if (size >= 3) {
                    i20 = 3;
                } else {
                    i20 = size;
                }
                fQLLw0g = fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(24) + fxz8mb.GU39Hcg.qLLw0g(fxz8mb.GU39Hcg.qLLw0g(LksRT6.zDWsfFRp() * i20) - fxz8mb.GU39Hcg.qLLw0g(LksRT6.ivfTYNl() * (i20 - 1))));
            }
            QwG7ExJ qwG7ExJELbhX59K3 = androidx.compose.animation.core.RFQ3AA8.eLbhX59K(fQLLw0g, ajKBkUYRSwDm117, null, null, sFMiYaMK94T, 48, 12);
            float f15 = 20;
            androidx.compose.ui.JQAVH jqavhOZ7qYn5 = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(jqavh3, r11p5ikb.GU39Hcg.dUI84(fxz8mb.GU39Hcg.qLLw0g(f15), fxz8mb.GU39Hcg.qLLw0g(f15), 0.0f, 0.0f, 12, null)), c1pvtY(qwG7ExJ3), null, 0.0f, 6, null), 0.0f, 1, null);
            androidx.compose.foundation.layout.N1vNRFSd n1vNRFSd3 = androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a;
            androidx.compose.foundation.layout.N1vNRFSd.VVpVRy vVpVRyOZ7qYn3 = n1vNRFSd3.oZ7qYn();
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR8 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a3 = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(vVpVRyOZ7qYn3, mY3jR8.qLLw0g(), sFMiYaMK94T, 0);
            iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp7 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E7 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhOZ7qYn5);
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdEszJ2B0a3, mY3jR9.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp7, mY3jR9.dUI84());
            function2AXYSYCVY = mY3jR9.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv()) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            } else {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E7, mY3jR9.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt8 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            androidx.compose.ui.JQAVH.MY3jR mY3jR10 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavhRjljd6i3 = androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR10, 0.0f, 1, null), fxz8mb.GU39Hcg.qLLw0g(52));
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn3 = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR8.yxejkub(), false);
            iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp8 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E8 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhRjljd6i3);
            function0EszJ2B0a2 = mY3jR9.eszJ2B0a();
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
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdOZ7qYn3, mY3jR9.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp8, mY3jR9.dUI84());
            function2AXYSYCVY2 = mY3jR9.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv()) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            } else {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E8, mY3jR9.osx7Pl0E());
            float f16 = 12;
            androidx.compose.ui.JQAVH jqavhUYRSwDm3 = androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(androidx.compose.foundation.layout.Bv3FS.eszJ2B0a.dUI84(mY3jR10, mY3jR8.oZ7qYn()), fxz8mb.GU39Hcg.qLLw0g(f16), 0.0f, 0.0f, 0.0f, 14, null);
            boolean z13 = !z10;
            sFMiYaMK94T.rJCQt16(-1559816262);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ROakya
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(FjjWA4N.yxejkub(((Integer) obj).intValue()));
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.animation.H8UuVVi h8UuVViJdF33N3 = androidx.compose.animation.Jg4Z0Io9.jdF33N(null, (Function1) objSgXstV2, 1, null);
            sFMiYaMK94T.rJCQt16(-1559814438);
            objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.CPitRVD
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(FjjWA4N.mTWLV(((Integer) obj).intValue()));
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.animation.HicDZW.osx7Pl0E(z13, jqavhUYRSwDm3, h8UuVViJdF33N3, androidx.compose.animation.Jg4Z0Io9.ceTXybVl(null, (Function1) objSgXstV3, 1, null), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1448496170, true, new AAnYcst(suggestedReminders), sFMiYaMK94T, 54), sFMiYaMK94T, 200064, 16);
            int i25 = i12;
            androidx.compose.ui.JQAVH jqavh7 = jqavh3;
            androidx.compose.ui.JQAVH jqavhOZ7qYn6 = com.paytm.android.pd.common.compose.RkdvoZ.oZ7qYn(androidx.compose.foundation.layout.Wg91SLQ.osx7Pl0E(mY3jR10, 0.0f, 1, null), false, null, 0L, onToggleSuggestedRemindersState, 7, null);
            sFMiYaMK94T.rJCQt16(-1559798479);
            objSgXstV4 = sFMiYaMK94T.sgXstV();
            if (objSgXstV4 == mY3jR.eszJ2B0a()) {
                objSgXstV4 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.BcXKTU
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return FjjWA4N.rJCQt16((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV4);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhELbhX59K3 = androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhOZ7qYn6, true, (Function1) objSgXstV4);
            androidx.compose.ui.layout.UvR31Td uvR31TdAXYSYCVY3 = androidx.compose.foundation.layout.VaiTyLF.aXYSYCVY(n1vNRFSd3.dUI84(), mY3jR8.rjljd6i(), sFMiYaMK94T, 48);
            iEszJ2B0a3 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp9 = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E9 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhELbhX59K3);
            function0EszJ2B0a3 = mY3jR9.eszJ2B0a();
            if (sFMiYaMK94T.eTQUrp() == null) {
                androidx.compose.runtime.Lx1jI.eLbhX59K();
            }
            sFMiYaMK94T.rjljd6i();
            if (sFMiYaMK94T.eImdmIyv()) {
                sFMiYaMK94T.rrOpSI(function0EszJ2B0a3);
            } else {
                sFMiYaMK94T.ivfTYNl();
            }
            sFMiYaEszJ2B0a3 = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, uvR31TdAXYSYCVY3, mY3jR9.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, rkdvoZZDWsfFRp9, mY3jR9.dUI84());
            function2AXYSYCVY3 = mY3jR9.aXYSYCVY();
            if (sFMiYaEszJ2B0a3.eImdmIyv()) {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            } else {
                sFMiYaEszJ2B0a3.z3luKc(Integer.valueOf(iEszJ2B0a3));
                sFMiYaEszJ2B0a3.eLbhX59K(Integer.valueOf(iEszJ2B0a3), function2AXYSYCVY3);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a3, jqavhOsx7Pl0E9, mY3jR9.osx7Pl0E());
            androidx.compose.foundation.layout.BcXKTU bcXKTU3 = androidx.compose.foundation.layout.BcXKTU.eszJ2B0a;
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(jqavh7, uTIfLNK0(qwG7ExJELbhX59K3)), sFMiYaMK94T, 0);
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(yse280u.JQAVH.eszJ2B0a(p760z3.SFMiYa.pd_reminders_suggestions_count, size, new Object[]{Integer.valueOf(size)}, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(bcXKTU3.eszJ2B0a(mY3jR10, 1.0f, true), "suggestedSectionStripText"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYaMK94T.gA0EO(Xc.XbU7b.uYRSwDm())).zDWsfFRp(), oyaOvpOs(qwG7ExJEszJ2B0a9), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYaMK94T, 0, 0, 65532);
            androidx.compose.ui.graphics.vector.LNd998w lNd998wAXYSYCVY3 = yse280u.Lx1jI.aXYSYCVY(androidx.compose.ui.graphics.vector.LNd998w.qLLw0g, Kc.N1vNRFSd.arrow_up, sFMiYaMK94T, 6);
            androidx.compose.ui.graphics.CpUzy cpUzyAXYSYCVY3 = androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, n84TFkA9(qwG7ExJEszJ2B0a10), 0, 2, null);
            if (z10) {
                i21 = p760z3.VI3TfJlk.pd_a11y_collapse_suggested_reminders;
            } else {
                i21 = p760z3.VI3TfJlk.pd_a11y_expand_suggested_reminders;
            }
            androidx.compose.foundation.O0DWnU.aXYSYCVY(lNd998wAXYSYCVY3, yse280u.JQAVH.aXYSYCVY(i21, sFMiYaMK94T, 0), S9Hj6Bxi.eszJ2B0a(androidx.compose.ui.draw.Gyx10a.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR10, fxz8mb.GU39Hcg.qLLw0g(f15)), q1ORKN(qwG7ExJZDWsfFRp3)), "suggestedSectionStripChevron"), null, null, 0.0f, cpUzyAXYSYCVY3, sFMiYaMK94T, 0, 56);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(mY3jR10, fxz8mb.GU39Hcg.qLLw0g(f16)), sFMiYaMK94T, 6);
            sFMiYaMK94T.dUI84();
            sFMiYaMK94T.dUI84();
            androidx.compose.animation.HicDZW.zDWsfFRp(o5z56vt8, z10, null, androidx.compose.animation.Jg4Z0Io9.yxejkub(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.uTIfLNK0(null, null, false, null, 15, null)), androidx.compose.animation.Jg4Z0Io9.rJCQt16(null, 0.0f, 3, null).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.eTQUrp(null, null, false, null, 15, null)), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1762549328, true, new RFQ3AA8(suggestedReminders, onCreateNewReminderClicked, onSetReminderClicked, onRemoveSuggestedReminder, onSuggestedReminderCardClicked), sFMiYaMK94T, 54), sFMiYaMK94T, (i25 & 112) | 1600518, 18);
            sFMiYa2 = sFMiYaMK94T;
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh7;
        }
        oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.AjKBk
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return FjjWA4N.jAM6dcNA(suggestedReminders, z10, jqavh4, onToggleSuggestedRemindersState, onCreateNewReminderClicked, onSetReminderClicked, onRemoveSuggestedReminder, onSuggestedReminderCardClicked, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final long rtsRj(QwG7ExJ qwG7ExJ) {
        return ((androidx.compose.ui.graphics.ANa7XE) qwG7ExJ.getValue()).sMxPLer();
    }

    public static final androidx.compose.ui.graphics.BcXKTU sMxPLer(long j10, QwG7ExJ qwG7ExJ, QwG7ExJ qwG7ExJ2, QwG7ExJ qwG7ExJ3, QwG7ExJ qwG7ExJ4, QwG7ExJ qwG7ExJ5) {
        return androidx.compose.ui.graphics.BcXKTU.MY3jR.dUI84(androidx.compose.ui.graphics.BcXKTU.Companion, CollectionsKt.listOf((Object[]) new androidx.compose.ui.graphics.ANa7XE[]{androidx.compose.ui.graphics.ANa7XE.rjljd6i(zPJpxWz(qwG7ExJ)), androidx.compose.ui.graphics.ANa7XE.rjljd6i(qLLw0g(qwG7ExJ2)), androidx.compose.ui.graphics.ANa7XE.rjljd6i(uYRSwDm(qwG7ExJ3)), androidx.compose.ui.graphics.ANa7XE.rjljd6i(rtsRj(qwG7ExJ4))}), j10, bsO5Vo(qwG7ExJ5), 0, 8, null);
    }

    public static final float uTIfLNK0(QwG7ExJ qwG7ExJ) {
        return ((fxz8mb.GU39Hcg) qwG7ExJ.getValue()).rJCQt16();
    }

    public static final long uYRSwDm(QwG7ExJ qwG7ExJ) {
        return ((androidx.compose.ui.graphics.ANa7XE) qwG7ExJ.getValue()).sMxPLer();
    }

    public static final int yxejkub(int i10) {
        return (-i10) * 2;
    }

    public static final long zPJpxWz(QwG7ExJ qwG7ExJ) {
        return ((androidx.compose.ui.graphics.ANa7XE) qwG7ExJ.getValue()).sMxPLer();
    }
}
