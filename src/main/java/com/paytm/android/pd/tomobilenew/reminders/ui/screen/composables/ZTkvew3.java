package com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables;

import androidx.compose.runtime.AWBQ0Hz;
import androidx.compose.runtime.FOuNY;
import androidx.compose.runtime.HTDmd;
import androidx.compose.runtime.OTtpwH;
import androidx.compose.runtime.WEiZIW;
import androidx.compose.ui.platform.S9Hj6Bxi;
import com.paytm.android.pd.tobank.states.ComposeList;
import com.paytm.network.utils.RedirectTrail;
import java.io.IOException;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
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
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public abstract class ZTkvew3 {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Function2 {
        public final /* synthetic */ Function2 fdmP9GD;
        public final /* synthetic */ float gmzPK;
        public final /* synthetic */ androidx.compose.ui.JQAVH njNibPNp;
        public final /* synthetic */ androidx.compose.runtime.FjjWA4N pz7TsV;
        public final /* synthetic */ ComposeList vo5p9AUA;
        public final /* synthetic */ Function1 vskcqLTQ;
        public final /* synthetic */ Function2 xINpNt2d;
        public final /* synthetic */ Function0 zYD7SXW6;

        /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ZTkvew3$AAnYcst$AAnYcst, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Obfuscated */
        public static final class C1134AAnYcst implements Function1 {
            public static final C1134AAnYcst njNibPNp = new C1134AAnYcst();

            public final Integer eszJ2B0a(int i10) {
                return Integer.valueOf(i10);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return eszJ2B0a(((Number) obj).intValue());
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class LNd998w extends Lambda implements Function1 {
            final /* synthetic */ List $items;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LNd998w(List list) {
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
        public static final class MY3jR implements Function1 {
            public final /* synthetic */ int njNibPNp;

            public MY3jR(int i10) {
                this.njNibPNp = i10;
            }

            public final Integer eszJ2B0a(int i10) {
                return Integer.valueOf(this.njNibPNp == 0 ? i10 / 8 : -i10);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return eszJ2B0a(((Number) obj).intValue());
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class N1vNRFSd extends Lambda implements Function4 {
            final /* synthetic */ androidx.compose.runtime.FjjWA4N $animate$delegate$inlined;
            final /* synthetic */ androidx.compose.runtime.FjjWA4N $height$delegate$inlined;
            final /* synthetic */ List $items;
            final /* synthetic */ ComposeList $list$inlined;
            final /* synthetic */ float $maxCardWidth$inlined;
            final /* synthetic */ Function0 $onCreateNewReminderClicked$inlined;
            final /* synthetic */ Function2 $onRemoveSuggestedReminder$inlined;
            final /* synthetic */ Function2 $onSetReminderClicked$inlined;
            final /* synthetic */ Function1 $onSuggestedReminderCardClicked$inlined;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public N1vNRFSd(List list, ComposeList composeList, androidx.compose.runtime.FjjWA4N fjjWA4N, float f10, Function0 function0, Function2 function2, Function2 function3, Function1 function1, androidx.compose.runtime.FjjWA4N fjjWA4N2) {
                super(4);
                this.$items = list;
                this.$list$inlined = composeList;
                this.$animate$delegate$inlined = fjjWA4N;
                this.$maxCardWidth$inlined = f10;
                this.$onCreateNewReminderClicked$inlined = function0;
                this.$onSetReminderClicked$inlined = function2;
                this.$onRemoveSuggestedReminder$inlined = function3;
                this.$onSuggestedReminderCardClicked$inlined = function1;
                this.$height$delegate$inlined = fjjWA4N2;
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
                p674w4.XbU7b xbU7b = (p674w4.XbU7b) this.$items.get(i10);
                sFMiYa.rJCQt16(-829483343);
                androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.NUIvmoc.eszJ2B0a(androidx.compose.ui.JQAVH.eszJ2B0a, this.$list$inlined.size() - i10);
                boolean zQ1ORKN = ZTkvew3.q1ORKN(this.$animate$delegate$inlined);
                androidx.compose.animation.core.AjKBk ajKBkUYRSwDm = androidx.compose.animation.core.JQAVH.uYRSwDm(i10 == 0 ? 1000 : i10 * 500, 300, null, 4, null);
                sFMiYa.rJCQt16(1358721002);
                boolean z10 = (((i12 & 112) ^ 48) > 32 && sFMiYa.n84TFkA9(i10)) || (i12 & 48) == 32;
                Object objSgXstV = sFMiYa.sgXstV();
                if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV = new MY3jR(i10);
                    sFMiYa.z3luKc(objSgXstV);
                }
                sFMiYa.uYRSwDm();
                androidx.compose.animation.H8UuVVi h8UuVViELbhX59K = androidx.compose.animation.Jg4Z0Io9.wtGiK9b(ajKBkUYRSwDm, (Function1) objSgXstV).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.yxejkub(androidx.compose.animation.core.JQAVH.uYRSwDm(i10 != 0 ? i10 * 2000 : 300, 0, null, 6, null), 0.0f, 2, null));
                androidx.compose.animation.core.AjKBk ajKBkUYRSwDm2 = androidx.compose.animation.core.JQAVH.uYRSwDm((i10 * 1000) + 1, 0, null, 6, null);
                sFMiYa.rJCQt16(1358739405);
                Object objSgXstV2 = sFMiYa.sgXstV();
                if (objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                    objSgXstV2 = C1134AAnYcst.njNibPNp;
                    sFMiYa.z3luKc(objSgXstV2);
                }
                sFMiYa.uYRSwDm();
                androidx.compose.animation.HicDZW.osx7Pl0E(zQ1ORKN, jqavhEszJ2B0a, h8UuVViELbhX59K, androidx.compose.animation.Jg4Z0Io9.egsKh(ajKBkUYRSwDm2, (Function1) objSgXstV2), null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(38051211, true, new RFQ3AA8(xbU7b, this.$maxCardWidth$inlined, this.$onCreateNewReminderClicked$inlined, this.$onSetReminderClicked$inlined, i10, this.$onRemoveSuggestedReminder$inlined, this.$onSuggestedReminderCardClicked$inlined, this.$height$delegate$inlined), sFMiYa, 54), sFMiYa, 196608, 16);
                sFMiYa.uYRSwDm();
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 implements Function3 {
            public final /* synthetic */ Function2 fdmP9GD;
            public final /* synthetic */ Function0 gmzPK;
            public final /* synthetic */ p674w4.XbU7b njNibPNp;
            public final /* synthetic */ androidx.compose.runtime.FjjWA4N pz7TsV;
            public final /* synthetic */ float vo5p9AUA;
            public final /* synthetic */ Function1 vskcqLTQ;
            public final /* synthetic */ int xINpNt2d;
            public final /* synthetic */ Function2 zYD7SXW6;

            /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ZTkvew3$AAnYcst$RFQ3AA8$AAnYcst, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1135AAnYcst implements Function0 {
                public final /* synthetic */ int gmzPK;
                public final /* synthetic */ Function2 njNibPNp;
                public final /* synthetic */ p674w4.GU39Hcg vo5p9AUA;

                public C1135AAnYcst(Function2 function2, p674w4.GU39Hcg gU39Hcg, int i10) {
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

            /* JADX INFO: compiled from: Obfuscated */
            public static final class MY3jR implements Function1 {
                public final /* synthetic */ fxz8mb.LNd998w njNibPNp;
                public final /* synthetic */ androidx.compose.runtime.FjjWA4N vo5p9AUA;

                public MY3jR(fxz8mb.LNd998w lNd998w, androidx.compose.runtime.FjjWA4N fjjWA4N) {
                    this.njNibPNp = lNd998w;
                    this.vo5p9AUA = fjjWA4N;
                }

                public final void eszJ2B0a(androidx.compose.ui.layout.Jg4Z0Io9 it2) {
                    Intrinsics.checkNotNullParameter(it2, "it");
                    AAnYcst.osx7Pl0E(this.vo5p9AUA, this.njNibPNp.u4hrVG5i(androidx.compose.ui.layout.XR9Xco.eLbhX59K(it2).oZ7qYn()));
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    eszJ2B0a((androidx.compose.ui.layout.Jg4Z0Io9) obj);
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ZTkvew3$AAnYcst$RFQ3AA8$RFQ3AA8, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Obfuscated */
            public static final class C1136RFQ3AA8 implements Function0 {
                public final /* synthetic */ int gmzPK;
                public final /* synthetic */ Function2 njNibPNp;
                public final /* synthetic */ p674w4.GU39Hcg vo5p9AUA;

                public C1136RFQ3AA8(Function2 function2, p674w4.GU39Hcg gU39Hcg, int i10) {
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

            public RFQ3AA8(p674w4.XbU7b xbU7b, float f10, Function0 function0, Function2 function2, int i10, Function2 function3, Function1 function1, androidx.compose.runtime.FjjWA4N fjjWA4N) {
                this.njNibPNp = xbU7b;
                this.vo5p9AUA = f10;
                this.gmzPK = function0;
                this.zYD7SXW6 = function2;
                this.xINpNt2d = i10;
                this.fdmP9GD = function3;
                this.vskcqLTQ = function1;
                this.pz7TsV = fjjWA4N;
            }

            public final void eszJ2B0a(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa, int i10) throws XmlPullParserException, IOException {
                Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(38051211, i10, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.SuggestionList.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ReminderSuggestionCard.kt:124)");
                }
                int i11 = LNd998w.eszJ2B0a[this.njNibPNp.aXYSYCVY().ordinal()];
                if (i11 == 1) {
                    sFMiYa.rJCQt16(-838956969);
                    Gyx10a.ivfTYNl(this.vo5p9AUA, androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(8), 0.0f, 2, null), AAnYcst.ivfTYNl(this.pz7TsV)), this.gmzPK, sFMiYa, 0, 0);
                    sFMiYa.uYRSwDm();
                } else {
                    if (i11 != 2) {
                        sFMiYa.rJCQt16(-996895973);
                        sFMiYa.uYRSwDm();
                        throw new NoWhenBranchMatchedException();
                    }
                    sFMiYa.rJCQt16(-838507097);
                    p674w4.GU39Hcg gU39HcgEszJ2B0a = this.njNibPNp.eszJ2B0a();
                    if (gU39HcgEszJ2B0a != null) {
                        fxz8mb.LNd998w lNd998w = (fxz8mb.LNd998w) sFMiYa.gA0EO(androidx.compose.ui.platform.CuakH3s9.ivfTYNl());
                        androidx.compose.ui.JQAVH jqavhQ1ORKN = androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(8), 0.0f, 2, null);
                        sFMiYa.rJCQt16(-996869670);
                        boolean zMTWLV = sFMiYa.mTWLV(lNd998w);
                        androidx.compose.runtime.FjjWA4N fjjWA4N = this.pz7TsV;
                        Object objSgXstV = sFMiYa.sgXstV();
                        if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV = new MY3jR(lNd998w, fjjWA4N);
                            sFMiYa.z3luKc(objSgXstV);
                        }
                        sFMiYa.uYRSwDm();
                        androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.layout.AL02fFI.eszJ2B0a(jqavhQ1ORKN, (Function1) objSgXstV);
                        float f10 = this.vo5p9AUA;
                        sFMiYa.rJCQt16(-996858878);
                        boolean zMTWLV2 = sFMiYa.mTWLV(this.zYD7SXW6) | sFMiYa.mTWLV(gU39HcgEszJ2B0a) | sFMiYa.n84TFkA9(this.xINpNt2d);
                        Function2 function2 = this.zYD7SXW6;
                        int i12 = this.xINpNt2d;
                        Object objSgXstV2 = sFMiYa.sgXstV();
                        if (zMTWLV2 || objSgXstV2 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV2 = new C1135AAnYcst(function2, gU39HcgEszJ2B0a, i12);
                            sFMiYa.z3luKc(objSgXstV2);
                        }
                        Function0 function0 = (Function0) objSgXstV2;
                        sFMiYa.uYRSwDm();
                        sFMiYa.rJCQt16(-996852665);
                        boolean zMTWLV3 = sFMiYa.mTWLV(this.fdmP9GD) | sFMiYa.mTWLV(gU39HcgEszJ2B0a) | sFMiYa.n84TFkA9(this.xINpNt2d);
                        Function2 function3 = this.fdmP9GD;
                        int i13 = this.xINpNt2d;
                        Object objSgXstV3 = sFMiYa.sgXstV();
                        if (zMTWLV3 || objSgXstV3 == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                            objSgXstV3 = new C1136RFQ3AA8(function3, gU39HcgEszJ2B0a, i13);
                            sFMiYa.z3luKc(objSgXstV3);
                        }
                        sFMiYa.uYRSwDm();
                        ZTkvew3.osx7Pl0E(f10, gU39HcgEszJ2B0a, jqavhEszJ2B0a, function0, (Function0) objSgXstV3, this.vskcqLTQ, sFMiYa, 0, 0);
                    }
                    sFMiYa.uYRSwDm();
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) throws XmlPullParserException, IOException {
                eszJ2B0a((androidx.compose.animation.JQAVH) obj, (androidx.compose.runtime.SFMiYa) obj2, ((Number) obj3).intValue());
                return Unit.INSTANCE;
            }
        }

        public AAnYcst(androidx.compose.ui.JQAVH jqavh, ComposeList composeList, float f10, Function0 function0, Function2 function2, Function2 function3, Function1 function1, androidx.compose.runtime.FjjWA4N fjjWA4N) {
            this.njNibPNp = jqavh;
            this.vo5p9AUA = composeList;
            this.gmzPK = f10;
            this.zYD7SXW6 = function0;
            this.xINpNt2d = function2;
            this.fdmP9GD = function3;
            this.vskcqLTQ = function1;
            this.pz7TsV = fjjWA4N;
        }

        public static final Unit dUI84(ComposeList composeList, androidx.compose.runtime.FjjWA4N fjjWA4N, float f10, Function0 function0, Function2 function2, Function2 function3, Function1 function1, androidx.compose.runtime.FjjWA4N fjjWA4N2, androidx.compose.foundation.lazy.LksRT6 LazyRow) {
            Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
            LazyRow.rjljd6i(composeList.size(), null, new LNd998w(composeList), androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1091073711, true, new N1vNRFSd(composeList, composeList, fjjWA4N, f10, function0, function2, function3, function1, fjjWA4N2)));
            return Unit.INSTANCE;
        }

        public static final float ivfTYNl(androidx.compose.runtime.FjjWA4N fjjWA4N) {
            return ((fxz8mb.GU39Hcg) fjjWA4N.getValue()).rJCQt16();
        }

        public static final void osx7Pl0E(androidx.compose.runtime.FjjWA4N fjjWA4N, float f10) {
            fjjWA4N.setValue(fxz8mb.GU39Hcg.oZ7qYn(f10));
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            zDWsfFRp((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void zDWsfFRp(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1869414327, i10, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.SuggestionList.<anonymous> (ReminderSuggestionCard.kt:93)");
            }
            sFMiYa.rJCQt16(936754463);
            Object objSgXstV = sFMiYa.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = AWBQ0Hz.ivfTYNl(fxz8mb.GU39Hcg.oZ7qYn(fxz8mb.GU39Hcg.qLLw0g(0)), null, 2, null);
                sFMiYa.z3luKc(objSgXstV);
            }
            final androidx.compose.runtime.FjjWA4N fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYa.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhETQUrp = androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(this.njNibPNp, 0.0f, 1, null), null, false, 3, null);
            androidx.compose.foundation.layout.Q5YIo q5YIoELbhX59K = androidx.compose.foundation.layout.Db8eU7XV.eLbhX59K(fxz8mb.GU39Hcg.qLLw0g(8), 0.0f, 2, null);
            sFMiYa.rJCQt16(936765212);
            boolean zMTWLV = sFMiYa.mTWLV(this.vo5p9AUA) | sFMiYa.oyaOvpOs(this.gmzPK) | sFMiYa.mTWLV(this.zYD7SXW6) | sFMiYa.mTWLV(this.xINpNt2d) | sFMiYa.mTWLV(this.fdmP9GD) | sFMiYa.mTWLV(this.vskcqLTQ);
            final ComposeList composeList = this.vo5p9AUA;
            final androidx.compose.runtime.FjjWA4N fjjWA4N2 = this.pz7TsV;
            final float f10 = this.gmzPK;
            final Function0 function0 = this.zYD7SXW6;
            final Function2 function2 = this.xINpNt2d;
            final Function2 function3 = this.fdmP9GD;
            final Function1 function1 = this.vskcqLTQ;
            Object objSgXstV2 = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV2 == mY3jR.eszJ2B0a()) {
                Function1 function4 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ZQB7k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ZTkvew3.AAnYcst.dUI84(composeList, fjjWA4N2, f10, function0, function2, function3, function1, fjjWA4N, (androidx.compose.foundation.lazy.LksRT6) obj);
                    }
                };
                sFMiYa.z3luKc(function4);
                objSgXstV2 = function4;
            }
            sFMiYa.uYRSwDm();
            androidx.compose.foundation.lazy.AAnYcst.aXYSYCVY(jqavhETQUrp, null, q5YIoELbhX59K, false, null, null, null, false, (Function1) objSgXstV2, sFMiYa, 384, 250);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends SuspendLambda implements Function2 {
        final /* synthetic */ androidx.compose.runtime.FjjWA4N $animate$delegate;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(androidx.compose.runtime.FjjWA4N fjjWA4N, Continuation<? super MY3jR> continuation) {
            super(2, continuation);
            this.$animate$delegate = fjjWA4N;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new MY3jR(this.$animate$delegate, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i10 = this.label;
            if (i10 == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (kotlinx.coroutines.VX4rr.aXYSYCVY(1000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ZTkvew3.uTIfLNK0(this.$animate$delegate, true);
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(kotlinx.coroutines.QLaNltKD qLaNltKD, Continuation<? super Unit> continuation) {
            return ((MY3jR) create(qLaNltKD, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public static final Unit dUI84(Function0 function0) {
        function0.invoke();
        return Unit.INSTANCE;
    }

    public static final Unit oZ7qYn(float f10, p674w4.GU39Hcg gU39Hcg, androidx.compose.ui.JQAVH jqavh, Function0 function0, Function0 function1, Function1 function2, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) throws XmlPullParserException, IOException {
        osx7Pl0E(f10, gU39Hcg, jqavh, function0, function1, function2, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final void osx7Pl0E(final float f10, final p674w4.GU39Hcg data, androidx.compose.ui.JQAVH jqavh, final Function0 onSetReminderClicked, final Function0 onRemoveSuggestedReminder, final Function1 onCardClicked, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) throws XmlPullParserException, IOException {
        int i12;
        int i13;
        androidx.compose.ui.JQAVH jqavh2;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        String strELbhX59K;
        final androidx.compose.ui.JQAVH jqavh3;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onSetReminderClicked, "onSetReminderClicked");
        Intrinsics.checkNotNullParameter(onRemoveSuggestedReminder, "onRemoveSuggestedReminder");
        Intrinsics.checkNotNullParameter(onCardClicked, "onCardClicked");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1840225729);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.oyaOvpOs(f10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(data) ? 32 : 16;
        }
        int i14 = i11 & 4;
        if (i14 != 0) {
            i12 |= 384;
            jqavh2 = jqavh;
            i13 = 8;
        } else {
            i13 = 8;
            if ((i10 & 384) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? 256 : 128;
            } else {
                jqavh2 = jqavh;
            }
        }
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(onSetReminderClicked) ? EmiUtil.EMI_PLAN_REQUEST_CODE : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 16) != 0) {
            i12 |= 24576;
        } else if ((i10 & 24576) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(onRemoveSuggestedReminder) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        }
        if ((i11 & 32) != 0) {
            i12 |= 196608;
        } else if ((i10 & 196608) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(onCardClicked) ? 131072 : 65536;
        }
        int i15 = i12;
        if ((74899 & i15) == 74898 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
            jqavh3 = jqavh2;
            sFMiYa2 = sFMiYaMK94T;
        } else {
            if (i14 != 0) {
                jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1840225729, i15, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ReminderSuggestionCard (ReminderSuggestionCard.kt:169)");
            }
            androidx.compose.ui.JQAVH jqavhAXYSYCVY = androidx.compose.foundation.N1vNRFSd.aXYSYCVY(androidx.compose.ui.draw.GU39Hcg.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.eTQUrp(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(jqavh2, f10), null, false, 3, null), r11p5ikb.GU39Hcg.ivfTYNl(fxz8mb.GU39Hcg.qLLw0g(24))), androidx.compose.ui.graphics.BcXKTU.MY3jR.dUI84(androidx.compose.ui.graphics.BcXKTU.Companion, p645v4.MY3jR.aXYSYCVY(data.osx7Pl0E()), fu36n3.GU39Hcg.eszJ2B0a(Float.POSITIVE_INFINITY, 0.0f), fu36n3.GU39Hcg.eszJ2B0a(0.0f, Float.POSITIVE_INFINITY), 0, 8, null), null, 0.0f, 6, null);
            sFMiYaMK94T.rJCQt16(-1461179978);
            boolean z10 = ((i15 & 112) == 32) | ((458752 & i15) == 131072);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function0() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.BgOcqi
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ZTkvew3.rjljd6i(onCardClicked, data);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhZDWsfFRp = com.paytm.android.pd.common.compose.RkdvoZ.zDWsfFRp(jqavhAXYSYCVY, false, (Function0) objSgXstV, 1, null);
            sFMiYaMK94T.rJCQt16(-1461170415);
            Object objSgXstV2 = sFMiYaMK94T.sgXstV();
            androidx.compose.runtime.SFMiYa.MY3jR mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new Function1() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.FsJiNjAN
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ZTkvew3.zPJpxWz((androidx.compose.ui.semantics.XR9Xco) obj);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.ui.semantics.VVpVRy.eLbhX59K(jqavhZDWsfFRp, true, (Function1) objSgXstV2);
            androidx.compose.ui.RFQ3AA8.MY3jR mY3jR2 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
            androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR2.yxejkub(), false);
            int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYaMK94T, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYaMK94T.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYaMK94T, jqavhELbhX59K);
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
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a = WEiZIW.eszJ2B0a(sFMiYaMK94T);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR3.dUI84());
            Function2 function2AXYSYCVY = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
                sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
                sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
            androidx.compose.ui.graphics.vector.LNd998w lNd998wAXYSYCVY = yse280u.Lx1jI.aXYSYCVY(androidx.compose.ui.graphics.vector.LNd998w.qLLw0g, Kc.N1vNRFSd.pods_close, sFMiYaMK94T, 6);
            String strAXYSYCVY = yse280u.JQAVH.aXYSYCVY(p760z3.VI3TfJlk.pd_a11y_remove_suggested_reminder, sFMiYaMK94T, 0);
            androidx.compose.ui.graphics.CpUzy cpUzyAXYSYCVY = androidx.compose.ui.graphics.CpUzy.MY3jR.aXYSYCVY(androidx.compose.ui.graphics.CpUzy.aXYSYCVY, yse280u.AAnYcst.eszJ2B0a(com.paytm.android.pd.tomobile.W7Cnq5.ivfTYNl(Kc.AAnYcst.iconNeutralMedium, sFMiYaMK94T, 0), sFMiYaMK94T, 0), 0, 2, null);
            androidx.compose.ui.JQAVH.MY3jR mY3jR4 = androidx.compose.ui.JQAVH.eszJ2B0a;
            androidx.compose.ui.JQAVH jqavh4 = jqavh2;
            androidx.compose.ui.JQAVH jqavhAXYSYCVY2 = androidx.compose.material3.AfGFIA.aXYSYCVY(bv3FS.dUI84(mY3jR4, mY3jR2.uYRSwDm()));
            float f11 = 12;
            float f12 = 20;
            androidx.compose.ui.JQAVH jqavhJAM6dcNA = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.foundation.layout.Db8eU7XV.zPJpxWz(jqavhAXYSYCVY2, fxz8mb.GU39Hcg.qLLw0g(f11)), fxz8mb.GU39Hcg.qLLw0g(f12));
            sFMiYaMK94T.rJCQt16(-1646339603);
            boolean z11 = (57344 & i15) == 16384;
            Object objSgXstV3 = sFMiYaMK94T.sgXstV();
            if (z11 || objSgXstV3 == mY3jR.eszJ2B0a()) {
                objSgXstV3 = new Function0() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Kuh1mAB7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ZTkvew3.dUI84(onRemoveSuggestedReminder);
                    }
                };
                sFMiYaMK94T.z3luKc(objSgXstV3);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.foundation.O0DWnU.aXYSYCVY(lNd998wAXYSYCVY, strAXYSYCVY, S9Hj6Bxi.eszJ2B0a(com.paytm.android.pd.common.compose.RkdvoZ.oZ7qYn(jqavhJAM6dcNA, false, null, 0L, (Function0) objSgXstV3, 7, null), "suggestedCardDismiss"), null, null, 0.0f, cpUzyAXYSYCVY, sFMiYaMK94T, 0, 56);
            sFMiYa2 = sFMiYaMK94T;
            androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR4, 0.0f, 1, null);
            androidx.compose.ui.layout.UvR31Td uvR31TdEszJ2B0a = androidx.compose.foundation.layout.VI3TfJlk.eszJ2B0a(androidx.compose.foundation.layout.N1vNRFSd.eszJ2B0a.oZ7qYn(), mY3jR2.dUI84(), sFMiYa2, 48);
            int iEszJ2B0a2 = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
            androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp2 = sFMiYa2.zDWsfFRp();
            androidx.compose.ui.JQAVH jqavhOsx7Pl0E2 = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhOZ7qYn);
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
            androidx.compose.runtime.SFMiYa sFMiYaEszJ2B0a2 = WEiZIW.eszJ2B0a(sFMiYa2);
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, uvR31TdEszJ2B0a, mY3jR3.ivfTYNl());
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, rkdvoZZDWsfFRp2, mY3jR3.dUI84());
            Function2 function2AXYSYCVY2 = mY3jR3.aXYSYCVY();
            if (sFMiYaEszJ2B0a2.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a2.sgXstV(), Integer.valueOf(iEszJ2B0a2))) {
                sFMiYaEszJ2B0a2.z3luKc(Integer.valueOf(iEszJ2B0a2));
                sFMiYaEszJ2B0a2.eLbhX59K(Integer.valueOf(iEszJ2B0a2), function2AXYSYCVY2);
            }
            WEiZIW.eLbhX59K(sFMiYaEszJ2B0a2, jqavhOsx7Pl0E2, mY3jR3.osx7Pl0E());
            androidx.compose.foundation.layout.O5Z56VT6 o5z56vt6 = androidx.compose.foundation.layout.O5Z56VT6.eszJ2B0a;
            com.paytm.android.pd.common.compose.BgOcqi.dUI84(androidx.compose.foundation.layout.Db8eU7XV.uYRSwDm(mY3jR4, 0.0f, fxz8mb.GU39Hcg.qLLw0g(44), 0.0f, 0.0f, 13, null), data.osx7Pl0E(), data.aXYSYCVY().eLbhX59K(), data.aXYSYCVY().aXYSYCVY(), fxz8mb.GU39Hcg.qLLw0g(92), null, fxz8mb.XR9Xco.rjljd6i(24), true, null, null, sFMiYa2, 14180358, 800);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(16)), sFMiYa2, 6);
            String strOsx7Pl0E = data.osx7Pl0E();
            int iAXYSYCVY = androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY();
            androidx.compose.ui.text.ZTkvew3 zTkvew3WtGiK9b = ((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).wtGiK9b();
            int i16 = Kc.AAnYcst.textUniversalDark;
            long jDUI84 = com.paytm.android.pd.tomobile.W7Cnq5.dUI84(i16, sFMiYa2, 0);
            androidx.compose.ui.text.style.JQAVH.MY3jR mY3jR5 = androidx.compose.ui.text.style.JQAVH.aXYSYCVY;
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(strOsx7Pl0E, S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, 2, null), "suggestedCardTitle"), 0L, 0L, null, null, null, 0L, null, null, 0L, iAXYSYCVY, false, 1, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3WtGiK9b, jDUI84, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, mY3jR5.eszJ2B0a(), 0, 0L, null, null, null, 0, 0, null, 16744446, null), sFMiYa2, 48, 3120, 55292);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(i13)), sFMiYa2, 6);
            String strIvfTYNl = data.ivfTYNl();
            sFMiYa2.rJCQt16(1059154027);
            if (strIvfTYNl == null || data.eLbhX59K() == null) {
                strELbhX59K = "";
            } else {
                strELbhX59K = yse280u.JQAVH.eLbhX59K(p760z3.VI3TfJlk.pd_reminder_suggested_last_paid_text, new Object[]{String.valueOf(data.eLbhX59K()), strIvfTYNl}, sFMiYa2, 0);
            }
            String str = strELbhX59K;
            sFMiYa2.uYRSwDm();
            androidx.compose.material3.IvVqPzQ.aXYSYCVY(str, S9Hj6Bxi.eszJ2B0a(androidx.compose.foundation.layout.Db8eU7XV.q1ORKN(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(f11), 0.0f, 2, null), "suggestedCardSubtitle"), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(((Xc.W7Cnq5) sFMiYa2.gA0EO(Xc.XbU7b.uYRSwDm())).zDWsfFRp(), com.paytm.android.pd.tomobile.W7Cnq5.dUI84(i16, sFMiYa2, 0), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, mY3jR5.eszJ2B0a(), 0, 0L, null, null, null, 0, 0, null, 16744446, null), sFMiYa2, 48, 0, 65532);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(36)), sFMiYa2, 6);
            PNhZ1c.aXYSYCVY(S9Hj6Bxi.eszJ2B0a(mY3jR4, "suggestedCardSetReminder"), onSetReminderClicked, sFMiYa2, ((i15 >> 6) & 112) | 6, 0);
            androidx.compose.foundation.layout.FjjWA4N.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(mY3jR4, fxz8mb.GU39Hcg.qLLw0g(f12)), sFMiYa2, 6);
            sFMiYa2.dUI84();
            sFMiYa2.dUI84();
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh3 = jqavh4;
        }
        OTtpwH oTtpwHNyeBEo = sFMiYa2.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.ECK8f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ZTkvew3.oZ7qYn(f10, data, jqavh3, onSetReminderClicked, onRemoveSuggestedReminder, onCardClicked, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final boolean q1ORKN(androidx.compose.runtime.FjjWA4N fjjWA4N) {
        return ((Boolean) fjjWA4N.getValue()).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x007a  */
    /* JADX WARN: Code duplicated, block: B:37:0x007d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0081  */
    /* JADX WARN: Code duplicated, block: B:41:0x0087  */
    /* JADX WARN: Code duplicated, block: B:42:0x008a  */
    /* JADX WARN: Code duplicated, block: B:46:0x0091  */
    /* JADX WARN: Code duplicated, block: B:47:0x0094  */
    /* JADX WARN: Code duplicated, block: B:49:0x0098  */
    /* JADX WARN: Code duplicated, block: B:51:0x009e  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:56:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:82:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:85:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:88:0x010f  */
    /* JADX WARN: Code duplicated, block: B:91:0x012f  */
    /* JADX WARN: Code duplicated, block: B:94:0x0168  */
    /* JADX WARN: Code duplicated, block: B:98:0x0172  */
    public static final void qLLw0g(final float f10, final ComposeList list, androidx.compose.ui.JQAVH jqavh, final Function0 onCreateNewReminderClicked, final Function2 onSetReminderClicked, final Function2 onRemoveSuggestedReminder, final Function1 onSuggestedReminderCardClicked, androidx.compose.runtime.SFMiYa sFMiYa, final int i10, final int i11) {
        int i12;
        androidx.compose.ui.JQAVH jqavh2;
        int i13;
        int i14;
        int i15;
        int i16;
        androidx.compose.ui.JQAVH jqavh3;
        Object objSgXstV;
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR;
        androidx.compose.runtime.FjjWA4N fjjWA4N;
        Object objSgXstV2;
        final androidx.compose.ui.JQAVH jqavh4;
        OTtpwH oTtpwHNyeBEo;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(onCreateNewReminderClicked, "onCreateNewReminderClicked");
        Intrinsics.checkNotNullParameter(onSetReminderClicked, "onSetReminderClicked");
        Intrinsics.checkNotNullParameter(onRemoveSuggestedReminder, "onRemoveSuggestedReminder");
        Intrinsics.checkNotNullParameter(onSuggestedReminderCardClicked, "onSuggestedReminderCardClicked");
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(590101239);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (sFMiYaMK94T.oyaOvpOs(f10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else if ((i10 & 48) == 0) {
            i12 |= sFMiYaMK94T.mTWLV(list) ? 32 : 16;
        }
        int i17 = i11 & 4;
        if (i17 == 0) {
            if ((i10 & 384) == 0) {
                jqavh2 = jqavh;
                i12 |= sFMiYaMK94T.mTWLV(jqavh2) ? 256 : 128;
            }
            if ((i11 & 8) != 0) {
                i12 |= 3072;
            } else if ((i10 & 3072) == 0) {
                if (sFMiYaMK94T.aNB31q(onCreateNewReminderClicked)) {
                    i13 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                } else {
                    i13 = RedirectTrail.MAX_SERIALIZED_LEN;
                }
                i12 |= i13;
            }
            if ((i11 & 16) != 0) {
                i12 |= 24576;
            } else if ((i10 & 24576) == 0) {
                if (sFMiYaMK94T.aNB31q(onSetReminderClicked)) {
                    i14 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                } else {
                    i14 = 8192;
                }
                i12 |= i14;
            }
            if ((i11 & 32) != 0) {
                i12 |= 196608;
            } else if ((i10 & 196608) == 0) {
                if (sFMiYaMK94T.aNB31q(onRemoveSuggestedReminder)) {
                    i15 = 131072;
                } else {
                    i15 = 65536;
                }
                i12 |= i15;
            }
            if ((i11 & 64) != 0) {
                i12 |= 1572864;
            } else if ((i10 & 1572864) == 0) {
                if (sFMiYaMK94T.aNB31q(onSuggestedReminderCardClicked)) {
                    i16 = 1048576;
                } else {
                    i16 = 524288;
                }
                i12 |= i16;
            }
            if ((599187 & i12) == 599186 || !sFMiYaMK94T.aXYSYCVY()) {
                if (i17 != 0) {
                    jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
                } else {
                    jqavh3 = jqavh2;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(590101239, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.SuggestionList (ReminderSuggestionCard.kt:84)");
                }
                sFMiYaMK94T.rJCQt16(-469022771);
                objSgXstV = sFMiYaMK94T.sgXstV();
                mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
                if (objSgXstV == mY3jR.eszJ2B0a()) {
                    objSgXstV = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                    sFMiYaMK94T.z3luKc(objSgXstV);
                }
                fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
                sFMiYaMK94T.uYRSwDm();
                Unit unit = Unit.INSTANCE;
                sFMiYaMK94T.rJCQt16(-469020835);
                objSgXstV2 = sFMiYaMK94T.sgXstV();
                if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                    objSgXstV2 = new MY3jR(fjjWA4N, null);
                    sFMiYaMK94T.z3luKc(objSgXstV2);
                }
                sFMiYaMK94T.uYRSwDm();
                androidx.compose.runtime.CWlPQz9u.dUI84(unit, (Function2) objSgXstV2, sFMiYaMK94T, 6);
                androidx.compose.ui.JQAVH jqavh5 = jqavh3;
                androidx.compose.runtime.LksRT6.eszJ2B0a(androidx.compose.foundation.Db8eU7XV.eszJ2B0a().zDWsfFRp(null), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1869414327, true, new AAnYcst(jqavh5, list, f10, onCreateNewReminderClicked, onSetReminderClicked, onRemoveSuggestedReminder, onSuggestedReminderCardClicked, fjjWA4N), sFMiYaMK94T, 54), sFMiYaMK94T, HTDmd.rjljd6i | 48);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
                jqavh4 = jqavh5;
            } else {
                sFMiYaMK94T.qLLw0g();
                jqavh4 = jqavh2;
            }
            oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
            if (oTtpwHNyeBEo != null) {
                oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.CWlPQz9u
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ZTkvew3.uYRSwDm(f10, list, jqavh4, onCreateNewReminderClicked, onSetReminderClicked, onRemoveSuggestedReminder, onSuggestedReminderCardClicked, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i12 |= 384;
        jqavh2 = jqavh;
        if ((i11 & 8) != 0) {
            i12 |= 3072;
        } else if ((i10 & 3072) == 0) {
            if (sFMiYaMK94T.aNB31q(onCreateNewReminderClicked)) {
                i13 = EmiUtil.EMI_PLAN_REQUEST_CODE;
            } else {
                i13 = RedirectTrail.MAX_SERIALIZED_LEN;
            }
            i12 |= i13;
        }
        if ((i11 & 16) != 0) {
            i12 |= 24576;
        } else if ((i10 & 24576) == 0) {
            if (sFMiYaMK94T.aNB31q(onSetReminderClicked)) {
                i14 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
            } else {
                i14 = 8192;
            }
            i12 |= i14;
        }
        if ((i11 & 32) != 0) {
            i12 |= 196608;
        } else if ((i10 & 196608) == 0) {
            if (sFMiYaMK94T.aNB31q(onRemoveSuggestedReminder)) {
                i15 = 131072;
            } else {
                i15 = 65536;
            }
            i12 |= i15;
        }
        if ((i11 & 64) != 0) {
            i12 |= 1572864;
        } else if ((i10 & 1572864) == 0) {
            if (sFMiYaMK94T.aNB31q(onSuggestedReminderCardClicked)) {
                i16 = 1048576;
            } else {
                i16 = 524288;
            }
            i12 |= i16;
        }
        if ((599187 & i12) == 599186) {
            if (i17 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(590101239, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.SuggestionList (ReminderSuggestionCard.kt:84)");
            }
            sFMiYaMK94T.rJCQt16(-469022771);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            Unit unit2 = Unit.INSTANCE;
            sFMiYaMK94T.rJCQt16(-469020835);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new MY3jR(fjjWA4N, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(unit2, (Function2) objSgXstV2, sFMiYaMK94T, 6);
            androidx.compose.ui.JQAVH jqavh6 = jqavh3;
            androidx.compose.runtime.LksRT6.eszJ2B0a(androidx.compose.foundation.Db8eU7XV.eszJ2B0a().zDWsfFRp(null), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1869414327, true, new AAnYcst(jqavh6, list, f10, onCreateNewReminderClicked, onSetReminderClicked, onRemoveSuggestedReminder, onSuggestedReminderCardClicked, fjjWA4N), sFMiYaMK94T, 54), sFMiYaMK94T, HTDmd.rjljd6i | 48);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh6;
        } else {
            if (i17 != 0) {
                jqavh3 = androidx.compose.ui.JQAVH.eszJ2B0a;
            } else {
                jqavh3 = jqavh2;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(590101239, i12, -1, "com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.SuggestionList (ReminderSuggestionCard.kt:84)");
            }
            sFMiYaMK94T.rJCQt16(-469022771);
            objSgXstV = sFMiYaMK94T.sgXstV();
            mY3jR = androidx.compose.runtime.SFMiYa.eszJ2B0a;
            if (objSgXstV == mY3jR.eszJ2B0a()) {
                objSgXstV = AWBQ0Hz.ivfTYNl(Boolean.FALSE, null, 2, null);
                sFMiYaMK94T.z3luKc(objSgXstV);
            }
            fjjWA4N = (androidx.compose.runtime.FjjWA4N) objSgXstV;
            sFMiYaMK94T.uYRSwDm();
            Unit unit3 = Unit.INSTANCE;
            sFMiYaMK94T.rJCQt16(-469020835);
            objSgXstV2 = sFMiYaMK94T.sgXstV();
            if (objSgXstV2 == mY3jR.eszJ2B0a()) {
                objSgXstV2 = new MY3jR(fjjWA4N, null);
                sFMiYaMK94T.z3luKc(objSgXstV2);
            }
            sFMiYaMK94T.uYRSwDm();
            androidx.compose.runtime.CWlPQz9u.dUI84(unit3, (Function2) objSgXstV2, sFMiYaMK94T, 6);
            androidx.compose.ui.JQAVH jqavh7 = jqavh3;
            androidx.compose.runtime.LksRT6.eszJ2B0a(androidx.compose.foundation.Db8eU7XV.eszJ2B0a().zDWsfFRp(null), androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1869414327, true, new AAnYcst(jqavh7, list, f10, onCreateNewReminderClicked, onSetReminderClicked, onRemoveSuggestedReminder, onSuggestedReminderCardClicked, fjjWA4N), sFMiYaMK94T, 54), sFMiYaMK94T, HTDmd.rjljd6i | 48);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
            jqavh4 = jqavh7;
        }
        oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new Function2() { // from class: com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.CWlPQz9u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ZTkvew3.uYRSwDm(f10, list, jqavh4, onCreateNewReminderClicked, onSetReminderClicked, onRemoveSuggestedReminder, onSuggestedReminderCardClicked, i10, i11, (androidx.compose.runtime.SFMiYa) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final Unit rjljd6i(Function1 function1, p674w4.GU39Hcg gU39Hcg) {
        function1.invoke(gU39Hcg.oZ7qYn());
        return Unit.INSTANCE;
    }

    public static final void uTIfLNK0(androidx.compose.runtime.FjjWA4N fjjWA4N, boolean z10) {
        fjjWA4N.setValue(Boolean.valueOf(z10));
    }

    public static final Unit uYRSwDm(float f10, ComposeList composeList, androidx.compose.ui.JQAVH jqavh, Function0 function0, Function2 function2, Function2 function3, Function1 function1, int i10, int i11, androidx.compose.runtime.SFMiYa sFMiYa, int i12) {
        qLLw0g(f10, composeList, jqavh, function0, function2, function3, function1, sFMiYa, FOuNY.eszJ2B0a(i10 | 1), i11);
        return Unit.INSTANCE;
    }

    public static final Unit zPJpxWz(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.INSTANCE;
    }
}
