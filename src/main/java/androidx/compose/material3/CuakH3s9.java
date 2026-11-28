package androidx.compose.material3;

import androidx.compose.runtime.OTtpwH;
import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.io.ConstantsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class CuakH3s9 {
    public static final float eszJ2B0a = fxz8mb.GU39Hcg.qLLw0g(16);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst extends Lambda implements Function2 {
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $bottomBar;
        final /* synthetic */ Function3<androidx.compose.foundation.layout.Q5YIo, androidx.compose.runtime.SFMiYa, Integer, Unit> $content;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $floatingActionButton;
        final /* synthetic */ int $floatingActionButtonPosition;
        final /* synthetic */ androidx.compose.material3.internal.VI3TfJlk $safeInsets;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $snackbarHost;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $topBar;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public AAnYcst(int i10, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2, Function3<? super androidx.compose.foundation.layout.Q5YIo, ? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function3, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function4, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function5, androidx.compose.material3.internal.VI3TfJlk vI3TfJlk, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function6) {
            super(2);
            this.$floatingActionButtonPosition = i10;
            this.$topBar = function2;
            this.$content = function3;
            this.$snackbarHost = function4;
            this.$floatingActionButton = function5;
            this.$safeInsets = vI3TfJlk;
            this.$bottomBar = function6;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-1979205334, i10, -1, "androidx.compose.material3.Scaffold.<anonymous> (Scaffold.kt:105)");
            }
            CuakH3s9.aXYSYCVY(this.$floatingActionButtonPosition, this.$topBar, this.$content, this.$snackbarHost, this.$floatingActionButton, this.$safeInsets, this.$bottomBar, sFMiYa, 0);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w extends Lambda implements Function2 {
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $bottomBar;
        final /* synthetic */ Function3<androidx.compose.foundation.layout.Q5YIo, androidx.compose.runtime.SFMiYa, Integer, Unit> $content;
        final /* synthetic */ androidx.compose.foundation.layout.ANa7XE $contentWindowInsets;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $fab;
        final /* synthetic */ int $fabPosition;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $snackbar;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $topBar;

        /* JADX INFO: compiled from: Obfuscated */
        public static final class AAnYcst extends Lambda implements Function2 {
            final /* synthetic */ Integer $bottomBarHeight;
            final /* synthetic */ List<androidx.compose.ui.layout.CuakH3s9> $bottomBarPlaceables;
            final /* synthetic */ Function3<androidx.compose.foundation.layout.Q5YIo, androidx.compose.runtime.SFMiYa, Integer, Unit> $content;
            final /* synthetic */ androidx.compose.foundation.layout.ANa7XE $contentWindowInsets;
            final /* synthetic */ androidx.compose.ui.layout.Wg91SLQ $this_SubcomposeLayout;
            final /* synthetic */ int $topBarHeight;
            final /* synthetic */ List<androidx.compose.ui.layout.CuakH3s9> $topBarPlaceables;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public AAnYcst(androidx.compose.foundation.layout.ANa7XE aNa7XE, androidx.compose.ui.layout.Wg91SLQ wg91SLQ, List<? extends androidx.compose.ui.layout.CuakH3s9> list, int i10, List<? extends androidx.compose.ui.layout.CuakH3s9> list2, Integer num, Function3<? super androidx.compose.foundation.layout.Q5YIo, ? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function3) {
                super(2);
                this.$contentWindowInsets = aNa7XE;
                this.$this_SubcomposeLayout = wg91SLQ;
                this.$topBarPlaceables = list;
                this.$topBarHeight = i10;
                this.$bottomBarPlaceables = list2;
                this.$bottomBarHeight = num;
                this.$content = function3;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                Integer num;
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-1213360416, i10, -1, "androidx.compose.material3.ScaffoldLayout.<anonymous>.<anonymous>.<anonymous> (Scaffold.kt:238)");
                }
                androidx.compose.foundation.layout.Q5YIo q5YIoOsx7Pl0E = androidx.compose.foundation.layout.IvVqPzQ.osx7Pl0E(this.$contentWindowInsets, this.$this_SubcomposeLayout);
                this.$content.invoke(androidx.compose.foundation.layout.Db8eU7XV.zDWsfFRp(androidx.compose.foundation.layout.Db8eU7XV.oZ7qYn(q5YIoOsx7Pl0E, this.$this_SubcomposeLayout.getLayoutDirection()), this.$topBarPlaceables.isEmpty() ? q5YIoOsx7Pl0E.zDWsfFRp() : this.$this_SubcomposeLayout.n84TFkA9(this.$topBarHeight), androidx.compose.foundation.layout.Db8eU7XV.dUI84(q5YIoOsx7Pl0E, this.$this_SubcomposeLayout.getLayoutDirection()), (this.$bottomBarPlaceables.isEmpty() || (num = this.$bottomBarHeight) == null) ? q5YIoOsx7Pl0E.aXYSYCVY() : this.$this_SubcomposeLayout.n84TFkA9(num.intValue())), sFMiYa, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class MY3jR extends Lambda implements Function1 {
            final /* synthetic */ List<androidx.compose.ui.layout.CuakH3s9> $bodyContentPlaceables;
            final /* synthetic */ Integer $bottomBarHeight;
            final /* synthetic */ List<androidx.compose.ui.layout.CuakH3s9> $bottomBarPlaceables;
            final /* synthetic */ androidx.compose.foundation.layout.ANa7XE $contentWindowInsets;
            final /* synthetic */ Integer $fabOffsetFromBottom;
            final /* synthetic */ List<androidx.compose.ui.layout.CuakH3s9> $fabPlaceables;
            final /* synthetic */ AliKj1I $fabPlacement;
            final /* synthetic */ int $layoutHeight;
            final /* synthetic */ int $layoutWidth;
            final /* synthetic */ int $snackbarOffsetFromBottom;
            final /* synthetic */ List<androidx.compose.ui.layout.CuakH3s9> $snackbarPlaceables;
            final /* synthetic */ int $snackbarWidth;
            final /* synthetic */ androidx.compose.ui.layout.Wg91SLQ $this_SubcomposeLayout;
            final /* synthetic */ List<androidx.compose.ui.layout.CuakH3s9> $topBarPlaceables;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public MY3jR(List<? extends androidx.compose.ui.layout.CuakH3s9> list, List<? extends androidx.compose.ui.layout.CuakH3s9> list2, List<? extends androidx.compose.ui.layout.CuakH3s9> list3, List<? extends androidx.compose.ui.layout.CuakH3s9> list4, AliKj1I aliKj1I, int i10, int i11, androidx.compose.foundation.layout.ANa7XE aNa7XE, androidx.compose.ui.layout.Wg91SLQ wg91SLQ, int i12, int i13, Integer num, List<? extends androidx.compose.ui.layout.CuakH3s9> list5, Integer num2) {
                super(1);
                this.$bodyContentPlaceables = list;
                this.$topBarPlaceables = list2;
                this.$snackbarPlaceables = list3;
                this.$bottomBarPlaceables = list4;
                this.$fabPlacement = aliKj1I;
                this.$layoutWidth = i10;
                this.$snackbarWidth = i11;
                this.$contentWindowInsets = aNa7XE;
                this.$this_SubcomposeLayout = wg91SLQ;
                this.$layoutHeight = i12;
                this.$snackbarOffsetFromBottom = i13;
                this.$bottomBarHeight = num;
                this.$fabPlaceables = list5;
                this.$fabOffsetFromBottom = num2;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((androidx.compose.ui.layout.CuakH3s9.MY3jR) obj);
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.ui.layout.CuakH3s9.MY3jR mY3jR) {
                List<androidx.compose.ui.layout.CuakH3s9> list = this.$bodyContentPlaceables;
                int size = list.size();
                for (int i10 = 0; i10 < size; i10++) {
                    androidx.compose.ui.layout.CuakH3s9.MY3jR.rjljd6i(mY3jR, list.get(i10), 0, 0, 0.0f, 4, null);
                }
                List<androidx.compose.ui.layout.CuakH3s9> list2 = this.$topBarPlaceables;
                int size2 = list2.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    androidx.compose.ui.layout.CuakH3s9.MY3jR.rjljd6i(mY3jR, list2.get(i11), 0, 0, 0.0f, 4, null);
                }
                List<androidx.compose.ui.layout.CuakH3s9> list3 = this.$snackbarPlaceables;
                int i12 = this.$layoutWidth;
                int i13 = this.$snackbarWidth;
                androidx.compose.foundation.layout.ANa7XE aNa7XE = this.$contentWindowInsets;
                androidx.compose.ui.layout.Wg91SLQ wg91SLQ = this.$this_SubcomposeLayout;
                int i14 = this.$layoutHeight;
                int i15 = this.$snackbarOffsetFromBottom;
                int size3 = list3.size();
                for (int i16 = 0; i16 < size3; i16++) {
                    androidx.compose.ui.layout.CuakH3s9.MY3jR.rjljd6i(mY3jR, list3.get(i16), ((i12 - i13) / 2) + aNa7XE.eszJ2B0a(wg91SLQ, wg91SLQ.getLayoutDirection()), i14 - i15, 0.0f, 4, null);
                }
                List<androidx.compose.ui.layout.CuakH3s9> list4 = this.$bottomBarPlaceables;
                int i17 = this.$layoutHeight;
                Integer num = this.$bottomBarHeight;
                int size4 = list4.size();
                for (int i18 = 0; i18 < size4; i18++) {
                    androidx.compose.ui.layout.CuakH3s9.MY3jR.rjljd6i(mY3jR, list4.get(i18), 0, i17 - (num != null ? num.intValue() : 0), 0.0f, 4, null);
                }
                AliKj1I aliKj1I = this.$fabPlacement;
                if (aliKj1I != null) {
                    List<androidx.compose.ui.layout.CuakH3s9> list5 = this.$fabPlaceables;
                    int i19 = this.$layoutHeight;
                    Integer num2 = this.$fabOffsetFromBottom;
                    int size5 = list5.size();
                    for (int i20 = 0; i20 < size5; i20++) {
                        androidx.compose.ui.layout.CuakH3s9 cuakH3s9 = list5.get(i20);
                        int iAXYSYCVY = aliKj1I.aXYSYCVY();
                        Intrinsics.checkNotNull(num2);
                        androidx.compose.ui.layout.CuakH3s9.MY3jR.rjljd6i(mY3jR, cuakH3s9, iAXYSYCVY, i19 - num2.intValue(), 0.0f, 4, null);
                    }
                }
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        public static final class RFQ3AA8 extends Lambda implements Function2 {
            final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $bottomBar;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public RFQ3AA8(Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2) {
                super(2);
                this.$bottomBar = function2;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                    sFMiYa.qLLw0g();
                    return;
                }
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.rrOpSI(-2146438447, i10, -1, "androidx.compose.material3.ScaffoldLayout.<anonymous>.<anonymous>.<anonymous> (Scaffold.kt:209)");
                }
                this.$bottomBar.invoke(sFMiYa, 0);
                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                    androidx.compose.runtime.Gyx10a.m7KrVcu();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public LNd998w(Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function3, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function4, int i10, androidx.compose.foundation.layout.ANa7XE aNa7XE, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function5, Function3<? super androidx.compose.foundation.layout.Q5YIo, ? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function6) {
            super(2);
            this.$topBar = function2;
            this.$snackbar = function3;
            this.$fab = function4;
            this.$fabPosition = i10;
            this.$contentWindowInsets = aNa7XE;
            this.$bottomBar = function5;
            this.$content = function6;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return m160invoke0kLqBqw((androidx.compose.ui.layout.Wg91SLQ) obj, ((fxz8mb.AAnYcst) obj2).jAM6dcNA());
        }

        /* JADX INFO: renamed from: invoke-0kLqBqw, reason: not valid java name */
        public final androidx.compose.ui.layout.O0DWnU m160invoke0kLqBqw(androidx.compose.ui.layout.Wg91SLQ wg91SLQ, long j10) {
            Object obj;
            Object obj2;
            Object obj3;
            int i10;
            AliKj1I aliKj1I;
            Object obj4;
            Integer numValueOf;
            int iIntValue;
            int iEszJ2B0a;
            int iZDWsfFRp;
            Object obj5;
            Object obj6;
            int iE0iijGfH;
            int iE0iijGfH2;
            int iQ1ORKN = fxz8mb.AAnYcst.q1ORKN(j10);
            int iQLLw0g = fxz8mb.AAnYcst.qLLw0g(j10);
            long jZDWsfFRp = fxz8mb.AAnYcst.zDWsfFRp(j10, 0, 0, 0, 0, 10, null);
            List listTV9jQB5 = wg91SLQ.tV9jQB5(IJQvNt.TopBar, this.$topBar);
            ArrayList arrayList = new ArrayList(listTV9jQB5.size());
            int size = listTV9jQB5.size();
            for (int i11 = 0; i11 < size; i11++) {
                arrayList.add(((androidx.compose.ui.layout.QChIE25g) listTV9jQB5.get(i11)).pIeOLUO0(jZDWsfFRp));
            }
            if (!arrayList.isEmpty()) {
                obj = arrayList.get(0);
                int iSxIF4R1 = ((androidx.compose.ui.layout.CuakH3s9) obj).sxIF4R1();
                int lastIndex = CollectionsKt.getLastIndex(arrayList);
                if (1 <= lastIndex) {
                    int i12 = 1;
                    while (true) {
                        Object obj7 = arrayList.get(i12);
                        int iSxIF4R2 = ((androidx.compose.ui.layout.CuakH3s9) obj7).sxIF4R1();
                        if (iSxIF4R1 < iSxIF4R2) {
                            obj = obj7;
                            iSxIF4R1 = iSxIF4R2;
                        }
                        if (i12 == lastIndex) {
                            break;
                        }
                        i12++;
                    }
                }
            } else {
                obj = null;
            }
            androidx.compose.ui.layout.CuakH3s9 cuakH3s9 = (androidx.compose.ui.layout.CuakH3s9) obj;
            int iSxIF4R3 = cuakH3s9 != null ? cuakH3s9.sxIF4R1() : 0;
            List listTV9jQB6 = wg91SLQ.tV9jQB5(IJQvNt.Snackbar, this.$snackbar);
            androidx.compose.foundation.layout.ANa7XE aNa7XE = this.$contentWindowInsets;
            ArrayList arrayList2 = new ArrayList(listTV9jQB6.size());
            int size2 = listTV9jQB6.size();
            int i13 = 0;
            while (i13 < size2) {
                arrayList2.add(((androidx.compose.ui.layout.QChIE25g) listTV9jQB6.get(i13)).pIeOLUO0(fxz8mb.RFQ3AA8.yxejkub(jZDWsfFRp, (-aNa7XE.eszJ2B0a(wg91SLQ, wg91SLQ.getLayoutDirection())) - aNa7XE.eLbhX59K(wg91SLQ, wg91SLQ.getLayoutDirection()), -aNa7XE.zDWsfFRp(wg91SLQ))));
                i13++;
                arrayList = arrayList;
                listTV9jQB6 = listTV9jQB6;
            }
            ArrayList arrayList3 = arrayList;
            if (arrayList2.isEmpty()) {
                obj2 = null;
            } else {
                obj2 = arrayList2.get(0);
                int iSxIF4R4 = ((androidx.compose.ui.layout.CuakH3s9) obj2).sxIF4R1();
                int lastIndex2 = CollectionsKt.getLastIndex(arrayList2);
                if (1 <= lastIndex2) {
                    Object obj8 = obj2;
                    int i14 = iSxIF4R4;
                    int i15 = 1;
                    while (true) {
                        Object obj9 = arrayList2.get(i15);
                        int iSxIF4R5 = ((androidx.compose.ui.layout.CuakH3s9) obj9).sxIF4R1();
                        if (i14 < iSxIF4R5) {
                            obj8 = obj9;
                            i14 = iSxIF4R5;
                        }
                        if (i15 == lastIndex2) {
                            break;
                        }
                        i15++;
                    }
                    obj2 = obj8;
                }
            }
            androidx.compose.ui.layout.CuakH3s9 cuakH3s10 = (androidx.compose.ui.layout.CuakH3s9) obj2;
            int iSxIF4R6 = cuakH3s10 != null ? cuakH3s10.sxIF4R1() : 0;
            if (arrayList2.isEmpty()) {
                obj3 = null;
            } else {
                obj3 = arrayList2.get(0);
                int iYeAakhkZ = ((androidx.compose.ui.layout.CuakH3s9) obj3).yeAakhkZ();
                int lastIndex3 = CollectionsKt.getLastIndex(arrayList2);
                if (1 <= lastIndex3) {
                    Object obj10 = obj3;
                    int i16 = iYeAakhkZ;
                    int i17 = 1;
                    while (true) {
                        Object obj11 = arrayList2.get(i17);
                        int iYeAakhkZ2 = ((androidx.compose.ui.layout.CuakH3s9) obj11).yeAakhkZ();
                        if (i16 < iYeAakhkZ2) {
                            obj10 = obj11;
                            i16 = iYeAakhkZ2;
                        }
                        if (i17 == lastIndex3) {
                            break;
                        }
                        i17++;
                    }
                    obj3 = obj10;
                }
            }
            androidx.compose.ui.layout.CuakH3s9 cuakH3s11 = (androidx.compose.ui.layout.CuakH3s9) obj3;
            int iYeAakhkZ3 = cuakH3s11 != null ? cuakH3s11.yeAakhkZ() : 0;
            List listTV9jQB7 = wg91SLQ.tV9jQB5(IJQvNt.Fab, this.$fab);
            androidx.compose.foundation.layout.ANa7XE aNa7XE2 = this.$contentWindowInsets;
            int i18 = iYeAakhkZ3;
            ArrayList arrayList4 = new ArrayList(listTV9jQB7.size());
            int size3 = listTV9jQB7.size();
            int i19 = 0;
            while (i19 < size3) {
                int i20 = iSxIF4R6;
                List list = listTV9jQB7;
                androidx.compose.ui.layout.CuakH3s9 cuakH3s9PIeOLUO0 = ((androidx.compose.ui.layout.QChIE25g) listTV9jQB7.get(i19)).pIeOLUO0(fxz8mb.RFQ3AA8.yxejkub(jZDWsfFRp, (-aNa7XE2.eszJ2B0a(wg91SLQ, wg91SLQ.getLayoutDirection())) - aNa7XE2.eLbhX59K(wg91SLQ, wg91SLQ.getLayoutDirection()), -aNa7XE2.zDWsfFRp(wg91SLQ)));
                if (cuakH3s9PIeOLUO0.sxIF4R1() == 0 || cuakH3s9PIeOLUO0.yeAakhkZ() == 0) {
                    cuakH3s9PIeOLUO0 = null;
                }
                if (cuakH3s9PIeOLUO0 != null) {
                    arrayList4.add(cuakH3s9PIeOLUO0);
                }
                i19++;
                iSxIF4R6 = i20;
                listTV9jQB7 = list;
            }
            int i21 = iSxIF4R6;
            if (arrayList4.isEmpty()) {
                i10 = iSxIF4R3;
                aliKj1I = null;
            } else {
                if (arrayList4.isEmpty()) {
                    obj5 = null;
                } else {
                    obj5 = arrayList4.get(0);
                    int iYeAakhkZ4 = ((androidx.compose.ui.layout.CuakH3s9) obj5).yeAakhkZ();
                    int lastIndex4 = CollectionsKt.getLastIndex(arrayList4);
                    if (1 <= lastIndex4) {
                        Object obj12 = obj5;
                        int i22 = iYeAakhkZ4;
                        int i23 = 1;
                        while (true) {
                            Object obj13 = arrayList4.get(i23);
                            int iYeAakhkZ5 = ((androidx.compose.ui.layout.CuakH3s9) obj13).yeAakhkZ();
                            if (i22 < iYeAakhkZ5) {
                                obj12 = obj13;
                                i22 = iYeAakhkZ5;
                            }
                            if (i23 == lastIndex4) {
                                break;
                            }
                            i23++;
                        }
                        obj5 = obj12;
                    }
                }
                Intrinsics.checkNotNull(obj5);
                int iYeAakhkZ6 = ((androidx.compose.ui.layout.CuakH3s9) obj5).yeAakhkZ();
                if (arrayList4.isEmpty()) {
                    i10 = iSxIF4R3;
                    obj6 = null;
                } else {
                    obj6 = arrayList4.get(0);
                    int iSxIF4R7 = ((androidx.compose.ui.layout.CuakH3s9) obj6).sxIF4R1();
                    int lastIndex5 = CollectionsKt.getLastIndex(arrayList4);
                    if (1 <= lastIndex5) {
                        Object obj14 = obj6;
                        int i24 = iSxIF4R7;
                        int i25 = 1;
                        while (true) {
                            Object obj15 = arrayList4.get(i25);
                            i10 = iSxIF4R3;
                            int iSxIF4R8 = ((androidx.compose.ui.layout.CuakH3s9) obj15).sxIF4R1();
                            if (i24 < iSxIF4R8) {
                                i24 = iSxIF4R8;
                                obj14 = obj15;
                            }
                            if (i25 == lastIndex5) {
                                break;
                            }
                            i25++;
                            iSxIF4R3 = i10;
                        }
                        obj6 = obj14;
                    } else {
                        i10 = iSxIF4R3;
                    }
                }
                Intrinsics.checkNotNull(obj6);
                int iSxIF4R9 = ((androidx.compose.ui.layout.CuakH3s9) obj6).sxIF4R1();
                int i26 = this.$fabPosition;
                ItX6BnZf.MY3jR mY3jR = ItX6BnZf.eszJ2B0a;
                if (!ItX6BnZf.ivfTYNl(i26, mY3jR.eLbhX59K())) {
                    if (!(ItX6BnZf.ivfTYNl(i26, mY3jR.eszJ2B0a()) ? true : ItX6BnZf.ivfTYNl(i26, mY3jR.aXYSYCVY()))) {
                        iE0iijGfH = (iQ1ORKN - iYeAakhkZ6) / 2;
                    } else if (wg91SLQ.getLayoutDirection() == fxz8mb.AXWzg4r.Ltr) {
                        iE0iijGfH2 = wg91SLQ.e0iijGfH(CuakH3s9.eszJ2B0a);
                        iE0iijGfH = (iQ1ORKN - iE0iijGfH2) - iYeAakhkZ6;
                    } else {
                        iE0iijGfH = wg91SLQ.e0iijGfH(CuakH3s9.eszJ2B0a);
                    }
                } else if (wg91SLQ.getLayoutDirection() == fxz8mb.AXWzg4r.Ltr) {
                    iE0iijGfH = wg91SLQ.e0iijGfH(CuakH3s9.eszJ2B0a);
                } else {
                    iE0iijGfH2 = wg91SLQ.e0iijGfH(CuakH3s9.eszJ2B0a);
                    iE0iijGfH = (iQ1ORKN - iE0iijGfH2) - iYeAakhkZ6;
                }
                aliKj1I = new AliKj1I(iE0iijGfH, iYeAakhkZ6, iSxIF4R9);
            }
            List listTV9jQB8 = wg91SLQ.tV9jQB5(IJQvNt.BottomBar, androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-2146438447, true, new RFQ3AA8(this.$bottomBar)));
            ArrayList arrayList5 = new ArrayList(listTV9jQB8.size());
            int size4 = listTV9jQB8.size();
            for (int i27 = 0; i27 < size4; i27++) {
                arrayList5.add(((androidx.compose.ui.layout.QChIE25g) listTV9jQB8.get(i27)).pIeOLUO0(jZDWsfFRp));
            }
            if (!arrayList5.isEmpty()) {
                obj4 = arrayList5.get(0);
                int iSxIF4R10 = ((androidx.compose.ui.layout.CuakH3s9) obj4).sxIF4R1();
                int lastIndex6 = CollectionsKt.getLastIndex(arrayList5);
                if (1 <= lastIndex6) {
                    int i28 = 1;
                    while (true) {
                        Object obj16 = arrayList5.get(i28);
                        int iSxIF4R11 = ((androidx.compose.ui.layout.CuakH3s9) obj16).sxIF4R1();
                        if (iSxIF4R10 < iSxIF4R11) {
                            iSxIF4R10 = iSxIF4R11;
                            obj4 = obj16;
                        }
                        if (i28 == lastIndex6) {
                            break;
                        }
                        i28++;
                    }
                }
            } else {
                obj4 = null;
            }
            androidx.compose.ui.layout.CuakH3s9 cuakH3s12 = (androidx.compose.ui.layout.CuakH3s9) obj4;
            Integer numValueOf2 = cuakH3s12 != null ? Integer.valueOf(cuakH3s12.sxIF4R1()) : null;
            if (aliKj1I != null) {
                int i29 = this.$fabPosition;
                androidx.compose.foundation.layout.ANa7XE aNa7XE3 = this.$contentWindowInsets;
                if (numValueOf2 == null || ItX6BnZf.ivfTYNl(i29, ItX6BnZf.eszJ2B0a.aXYSYCVY())) {
                    iEszJ2B0a = aliKj1I.eszJ2B0a() + wg91SLQ.e0iijGfH(CuakH3s9.eszJ2B0a);
                    iZDWsfFRp = aNa7XE3.zDWsfFRp(wg91SLQ);
                } else {
                    iEszJ2B0a = numValueOf2.intValue() + aliKj1I.eszJ2B0a();
                    iZDWsfFRp = wg91SLQ.e0iijGfH(CuakH3s9.eszJ2B0a);
                }
                numValueOf = Integer.valueOf(iEszJ2B0a + iZDWsfFRp);
            } else {
                numValueOf = null;
            }
            if (i21 != 0) {
                iIntValue = i21 + (numValueOf != null ? numValueOf.intValue() : numValueOf2 != null ? numValueOf2.intValue() : this.$contentWindowInsets.zDWsfFRp(wg91SLQ));
            } else {
                iIntValue = 0;
            }
            List listTV9jQB9 = wg91SLQ.tV9jQB5(IJQvNt.MainContent, androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-1213360416, true, new AAnYcst(this.$contentWindowInsets, wg91SLQ, arrayList3, i10, arrayList5, numValueOf2, this.$content)));
            ArrayList arrayList6 = new ArrayList(listTV9jQB9.size());
            int size5 = listTV9jQB9.size();
            for (int i30 = 0; i30 < size5; i30++) {
                arrayList6.add(((androidx.compose.ui.layout.QChIE25g) listTV9jQB9.get(i30)).pIeOLUO0(jZDWsfFRp));
            }
            return androidx.compose.ui.layout.QLaNltKD.fJF5ikJ(wg91SLQ, iQ1ORKN, iQLLw0g, null, new MY3jR(arrayList6, arrayList3, arrayList2, arrayList5, aliKj1I, iQ1ORKN, i18, this.$contentWindowInsets, wg91SLQ, iQLLw0g, iIntValue, numValueOf2, arrayList4, numValueOf), 4, null);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function1 {
        final /* synthetic */ androidx.compose.foundation.layout.ANa7XE $contentWindowInsets;
        final /* synthetic */ androidx.compose.material3.internal.VI3TfJlk $safeInsets;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(androidx.compose.material3.internal.VI3TfJlk vI3TfJlk, androidx.compose.foundation.layout.ANa7XE aNa7XE) {
            super(1);
            this.$safeInsets = vI3TfJlk;
            this.$contentWindowInsets = aNa7XE;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((androidx.compose.foundation.layout.ANa7XE) obj);
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.foundation.layout.ANa7XE aNa7XE) {
            this.$safeInsets.osx7Pl0E(androidx.compose.foundation.layout.IvVqPzQ.dUI84(this.$contentWindowInsets, aNa7XE));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class N1vNRFSd extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $bottomBar;
        final /* synthetic */ Function3<androidx.compose.foundation.layout.Q5YIo, androidx.compose.runtime.SFMiYa, Integer, Unit> $content;
        final /* synthetic */ androidx.compose.foundation.layout.ANa7XE $contentWindowInsets;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $fab;
        final /* synthetic */ int $fabPosition;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $snackbar;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $topBar;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public N1vNRFSd(int i10, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2, Function3<? super androidx.compose.foundation.layout.Q5YIo, ? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function3, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function4, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function5, androidx.compose.foundation.layout.ANa7XE aNa7XE, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function6, int i11) {
            super(2);
            this.$fabPosition = i10;
            this.$topBar = function2;
            this.$content = function3;
            this.$snackbar = function4;
            this.$fab = function5;
            this.$contentWindowInsets = aNa7XE;
            this.$bottomBar = function6;
            this.$$changed = i11;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            CuakH3s9.aXYSYCVY(this.$fabPosition, this.$topBar, this.$content, this.$snackbar, this.$fab, this.$contentWindowInsets, this.$bottomBar, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(this.$$changed | 1));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 extends Lambda implements Function2 {
        final /* synthetic */ int $$changed;
        final /* synthetic */ int $$default;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $bottomBar;
        final /* synthetic */ long $containerColor;
        final /* synthetic */ Function3<androidx.compose.foundation.layout.Q5YIo, androidx.compose.runtime.SFMiYa, Integer, Unit> $content;
        final /* synthetic */ long $contentColor;
        final /* synthetic */ androidx.compose.foundation.layout.ANa7XE $contentWindowInsets;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $floatingActionButton;
        final /* synthetic */ int $floatingActionButtonPosition;
        final /* synthetic */ androidx.compose.ui.JQAVH $modifier;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $snackbarHost;
        final /* synthetic */ Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> $topBar;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public RFQ3AA8(androidx.compose.ui.JQAVH jqavh, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function2, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function3, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function4, Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function5, int i10, long j10, long j11, androidx.compose.foundation.layout.ANa7XE aNa7XE, Function3<? super androidx.compose.foundation.layout.Q5YIo, ? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> function6, int i11, int i12) {
            super(2);
            this.$modifier = jqavh;
            this.$topBar = function2;
            this.$bottomBar = function3;
            this.$snackbarHost = function4;
            this.$floatingActionButton = function5;
            this.$floatingActionButtonPosition = i10;
            this.$containerColor = j10;
            this.$contentColor = j11;
            this.$contentWindowInsets = aNa7XE;
            this.$content = function6;
            this.$$changed = i11;
            this.$$default = i12;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            invoke((androidx.compose.runtime.SFMiYa) obj, ((Number) obj2).intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            CuakH3s9.eszJ2B0a(this.$modifier, this.$topBar, this.$bottomBar, this.$snackbarHost, this.$floatingActionButton, this.$floatingActionButtonPosition, this.$containerColor, this.$contentColor, this.$contentWindowInsets, this.$content, sFMiYa, androidx.compose.runtime.FOuNY.eszJ2B0a(this.$$changed | 1), this.$$default);
        }
    }

    public static final void aXYSYCVY(int i10, Function2 function2, Function3 function3, Function2 function4, Function2 function5, androidx.compose.foundation.layout.ANa7XE aNa7XE, Function2 function6, androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
        int i12;
        Function3 function7;
        Function2 function8;
        androidx.compose.foundation.layout.ANa7XE aNa7XE2;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-975511942);
        if ((i11 & 6) == 0) {
            i12 = (sFMiYaMK94T.n84TFkA9(i10) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function2) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            function7 = function3;
            i12 |= sFMiYaMK94T.aNB31q(function7) ? 256 : 128;
        } else {
            function7 = function3;
        }
        if ((i11 & 3072) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function4) ? 2048 : RedirectTrail.MAX_SERIALIZED_LEN;
        }
        if ((i11 & 24576) == 0) {
            function8 = function5;
            i12 |= sFMiYaMK94T.aNB31q(function8) ? p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE : 8192;
        } else {
            function8 = function5;
        }
        if ((196608 & i11) == 0) {
            aNa7XE2 = aNa7XE;
            i12 |= sFMiYaMK94T.mTWLV(aNa7XE2) ? 131072 : 65536;
        } else {
            aNa7XE2 = aNa7XE;
        }
        if ((i11 & 1572864) == 0) {
            i12 |= sFMiYaMK94T.aNB31q(function6) ? 1048576 : 524288;
        }
        if ((i12 & 599187) == 599186 && sFMiYaMK94T.aXYSYCVY()) {
            sFMiYaMK94T.qLLw0g();
        } else {
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(-975511942, i12, -1, "androidx.compose.material3.ScaffoldLayout (Scaffold.kt:138)");
            }
            boolean z10 = ((i12 & 112) == 32) | ((i12 & 7168) == 2048) | ((458752 & i12) == 131072) | ((57344 & i12) == 16384) | ((i12 & 14) == 4) | ((3670016 & i12) == 1048576) | ((i12 & 896) == 256);
            Object objSgXstV = sFMiYaMK94T.sgXstV();
            if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                LNd998w lNd998w = new LNd998w(function2, function4, function8, i10, aNa7XE2, function6, function7);
                sFMiYaMK94T.z3luKc(lNd998w);
                objSgXstV = lNd998w;
            }
            androidx.compose.ui.layout.BcXKTU.eszJ2B0a(null, (Function2) objSgXstV, sFMiYaMK94T, 0, 1);
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
        OTtpwH oTtpwHNyeBEo = sFMiYaMK94T.nyeBEo();
        if (oTtpwHNyeBEo != null) {
            oTtpwHNyeBEo.eszJ2B0a(new N1vNRFSd(i10, function2, function3, function4, function5, aNa7XE, function6, i11));
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0116  */
    /* JADX WARN: Code duplicated, block: B:102:0x011b  */
    /* JADX WARN: Code duplicated, block: B:104:0x011f  */
    /* JADX WARN: Code duplicated, block: B:106:0x0127  */
    /* JADX WARN: Code duplicated, block: B:107:0x012a  */
    /* JADX WARN: Code duplicated, block: B:111:0x0138  */
    /* JADX WARN: Code duplicated, block: B:115:0x0154  */
    /* JADX WARN: Code duplicated, block: B:117:0x0164  */
    /* JADX WARN: Code duplicated, block: B:130:0x0190 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:131:0x0192  */
    /* JADX WARN: Code duplicated, block: B:132:0x0195  */
    /* JADX WARN: Code duplicated, block: B:134:0x0199  */
    /* JADX WARN: Code duplicated, block: B:135:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:137:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:138:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:140:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:141:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:143:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:144:0x01be  */
    /* JADX WARN: Code duplicated, block: B:146:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:147:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:150:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:151:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:154:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:155:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:158:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:160:0x0207  */
    /* JADX WARN: Code duplicated, block: B:163:0x0213  */
    /* JADX WARN: Code duplicated, block: B:164:0x021f  */
    /* JADX WARN: Code duplicated, block: B:167:0x022a  */
    /* JADX WARN: Code duplicated, block: B:169:0x0230  */
    /* JADX WARN: Code duplicated, block: B:175:0x023d  */
    /* JADX WARN: Code duplicated, block: B:177:0x0245  */
    /* JADX WARN: Code duplicated, block: B:180:0x0259  */
    /* JADX WARN: Code duplicated, block: B:182:0x025f  */
    /* JADX WARN: Code duplicated, block: B:188:0x026d  */
    /* JADX WARN: Code duplicated, block: B:190:0x0275  */
    /* JADX WARN: Code duplicated, block: B:193:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:197:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:199:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x004a  */
    /* JADX WARN: Code duplicated, block: B:28:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0080  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:52:0x0089  */
    /* JADX WARN: Code duplicated, block: B:54:0x0091  */
    /* JADX WARN: Code duplicated, block: B:55:0x0094  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:79:0x00db  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:84:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:91:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:94:0x0107 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:97:0x010e  */
    public static final void eszJ2B0a(androidx.compose.ui.JQAVH jqavh, Function2 function2, Function2 function3, Function2 function4, Function2 function5, int i10, long j10, long j11, androidx.compose.foundation.layout.ANa7XE aNa7XE, Function3 function6, androidx.compose.runtime.SFMiYa sFMiYa, int i11, int i12) {
        int i13;
        Function2 function7;
        int i14;
        Function2 function8;
        int i15;
        int i16;
        Function2 function9;
        int i17;
        int i18;
        Function2 function10;
        int i19;
        int i20;
        int i21;
        int i22;
        androidx.compose.ui.JQAVH jqavh2;
        Function2 function2EszJ2B0a;
        Function2 function2AXYSYCVY;
        Function2 function2ELbhX59K;
        Function2 function2ZDWsfFRp;
        int iEszJ2B0a;
        long jEszJ2B0a;
        long jELbhX59K;
        androidx.compose.foundation.layout.ANa7XE aNa7XEEszJ2B0a;
        long j12;
        boolean z10;
        Object objSgXstV;
        androidx.compose.material3.internal.VI3TfJlk vI3TfJlk;
        boolean zMTWLV;
        Object objSgXstV2;
        androidx.compose.runtime.SFMiYa sFMiYa2;
        androidx.compose.ui.JQAVH jqavh3;
        Function2 function11;
        Function2 function12;
        Function2 function13;
        Function2 function14;
        int i23;
        long j13;
        long j14;
        OTtpwH oTtpwHNyeBEo;
        int i24;
        int i25;
        androidx.compose.runtime.SFMiYa sFMiYaMK94T = sFMiYa.mK94T(-1219521777);
        int i26 = i12 & 1;
        if (i26 != 0) {
            i13 = i11 | 6;
        } else if ((i11 & 6) == 0) {
            i13 = (sFMiYaMK94T.mTWLV(jqavh) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        int i27 = i12 & 2;
        if (i27 == 0) {
            if ((i11 & 48) == 0) {
                function7 = function2;
                i13 |= sFMiYaMK94T.aNB31q(function7) ? 32 : 16;
            }
            i14 = i12 & 4;
            if (i14 != 0) {
                if ((i11 & 384) == 0) {
                    function8 = function3;
                    if (sFMiYaMK94T.aNB31q(function8)) {
                        i15 = 256;
                    } else {
                        i15 = 128;
                    }
                    i13 |= i15;
                }
                i16 = i12 & 8;
                if (i16 != 0) {
                    if ((i11 & 3072) == 0) {
                        function9 = function4;
                        if (sFMiYaMK94T.aNB31q(function9)) {
                            i17 = EmiUtil.EMI_PLAN_REQUEST_CODE;
                        } else {
                            i17 = RedirectTrail.MAX_SERIALIZED_LEN;
                        }
                        i13 |= i17;
                    }
                    i18 = i12 & 16;
                    if (i18 != 0) {
                        if ((i11 & 24576) == 0) {
                            function10 = function5;
                            if (sFMiYaMK94T.aNB31q(function10)) {
                                i19 = p497q7.SFMiYa.REQUEST_CODE_DIGITAL_CREDIT_VERIFY_PASSCODE;
                            } else {
                                i19 = 8192;
                            }
                            i13 |= i19;
                        }
                        i20 = i12 & 32;
                        if (i20 != 0) {
                            i13 |= 196608;
                        } else if ((i11 & 196608) == 0) {
                            if (sFMiYaMK94T.n84TFkA9(i10)) {
                                i21 = 131072;
                            } else {
                                i21 = 65536;
                            }
                            i13 |= i21;
                        }
                        if ((i11 & 1572864) != 0) {
                            if ((i12 & 64) == 0 || !sFMiYaMK94T.bsO5Vo(j10)) {
                                i25 = 524288;
                            } else {
                                i25 = 1048576;
                            }
                            i13 |= i25;
                        }
                        if ((i11 & 12582912) != 0) {
                            if ((i12 & 128) == 0 || !sFMiYaMK94T.bsO5Vo(j11)) {
                                i24 = 4194304;
                            } else {
                                i24 = 8388608;
                            }
                            i13 |= i24;
                        }
                        if ((i11 & 100663296) != 0) {
                            i13 |= ((i12 & 256) == 0 || !sFMiYaMK94T.mTWLV(aNa7XE)) ? 33554432 : 67108864;
                        }
                        if ((i12 & ConstantsKt.MINIMUM_BLOCK_SIZE) != 0) {
                            if ((i11 & 805306368) == 0) {
                                if (sFMiYaMK94T.aNB31q(function6)) {
                                    i22 = 536870912;
                                } else {
                                    i22 = 268435456;
                                }
                                i13 |= i22;
                            }
                            if ((i13 & 306783379) == 306783378 || !sFMiYaMK94T.aXYSYCVY()) {
                                sFMiYaMK94T.fIz14cTt();
                                if ((i11 & 1) != 0 || sFMiYaMK94T.q1ORKN()) {
                                    if (i26 != 0) {
                                        jqavh2 = androidx.compose.ui.JQAVH.eszJ2B0a;
                                    } else {
                                        jqavh2 = jqavh;
                                    }
                                    if (i27 != 0) {
                                        function2EszJ2B0a = XR9Xco.eszJ2B0a.eszJ2B0a();
                                    } else {
                                        function2EszJ2B0a = function7;
                                    }
                                    if (i14 != 0) {
                                        function2AXYSYCVY = XR9Xco.eszJ2B0a.aXYSYCVY();
                                    } else {
                                        function2AXYSYCVY = function8;
                                    }
                                    if (i16 != 0) {
                                        function2ELbhX59K = XR9Xco.eszJ2B0a.eLbhX59K();
                                    } else {
                                        function2ELbhX59K = function9;
                                    }
                                    if (i18 != 0) {
                                        function2ZDWsfFRp = XR9Xco.eszJ2B0a.zDWsfFRp();
                                    } else {
                                        function2ZDWsfFRp = function10;
                                    }
                                    if (i20 != 0) {
                                        iEszJ2B0a = ItX6BnZf.eszJ2B0a.eszJ2B0a();
                                    } else {
                                        iEszJ2B0a = i10;
                                    }
                                    if ((i12 & 64) != 0) {
                                        i13 &= -3670017;
                                        jEszJ2B0a = RNKsLmd.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6).eszJ2B0a();
                                    } else {
                                        jEszJ2B0a = j10;
                                    }
                                    if ((i12 & 128) != 0) {
                                        jELbhX59K = O5Z56VT6.eLbhX59K(jEszJ2B0a, sFMiYaMK94T, (i13 >> 18) & 14);
                                        i13 &= -29360129;
                                    } else {
                                        jELbhX59K = j11;
                                    }
                                    if ((i12 & 256) != 0) {
                                        aNa7XEEszJ2B0a = Q5YIo.eszJ2B0a.eszJ2B0a(sFMiYaMK94T, 6);
                                        i13 &= -234881025;
                                    } else {
                                        aNa7XEEszJ2B0a = aNa7XE;
                                    }
                                    j12 = jELbhX59K;
                                } else {
                                    sFMiYaMK94T.qLLw0g();
                                    if ((i12 & 64) != 0) {
                                        i13 &= -3670017;
                                    }
                                    if ((i12 & 128) != 0) {
                                        i13 &= -29360129;
                                    }
                                    if ((i12 & 256) != 0) {
                                        i13 &= -234881025;
                                    }
                                    jqavh2 = jqavh;
                                    iEszJ2B0a = i10;
                                    jEszJ2B0a = j10;
                                    aNa7XEEszJ2B0a = aNa7XE;
                                    function2EszJ2B0a = function7;
                                    function2AXYSYCVY = function8;
                                    function2ELbhX59K = function9;
                                    function2ZDWsfFRp = function10;
                                    j12 = j11;
                                }
                                sFMiYaMK94T.egsKh();
                                if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                    androidx.compose.runtime.Gyx10a.rrOpSI(-1219521777, i13, -1, "androidx.compose.material3.Scaffold (Scaffold.kt:94)");
                                }
                                int i28 = (234881024 & i13) ^ 
                                /*  JADX ERROR: Method code generation error
                                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0224: ARITH (r10v13 'i28' int) = (wrap int:0x0223: ARITH (234881024 int) & (r4v28 'i13' int) A[WRAPPED] (LINE:548)) ^ (r19v0 int) A[DECLARE_VAR] (LINE:549) in method: androidx.compose.material3.CuakH3s9.eszJ2B0a(androidx.compose.ui.JQAVH, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, int, long, long, androidx.compose.foundation.layout.ANa7XE, kotlin.jvm.functions.Function3, androidx.compose.runtime.SFMiYa, int, int):void, file: classes7.dex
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
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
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
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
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
                                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r19v0 int
                                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                                    */
                                /*
                                    Method dump skipped, instruction units count: 738
                                    To view this dump change 'Code comments level' option to 'DEBUG'
                                */
                                throw new UnsupportedOperationException("Method not decompiled: androidx.compose.material3.CuakH3s9.eszJ2B0a(androidx.compose.ui.JQAVH, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, int, long, long, androidx.compose.foundation.layout.ANa7XE, kotlin.jvm.functions.Function3, androidx.compose.runtime.SFMiYa, int, int):void");
                            }
                        }
