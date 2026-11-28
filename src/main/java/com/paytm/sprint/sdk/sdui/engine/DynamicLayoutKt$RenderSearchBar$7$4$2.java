package com.paytm.sprint.sdk.sdui.engine;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class DynamicLayoutKt$RenderSearchBar$7$4$2 implements Function3<Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, ? extends Unit>, androidx.compose.runtime.SFMiYa, Integer, Unit> {
    final /* synthetic */ BindsValue $bindValue;
    final /* synthetic */ LayoutComponent.SearchBar $component;
    final /* synthetic */ androidx.compose.ui.text.ZTkvew3 $inputStyle;
    final /* synthetic */ long $labelColor;
    final /* synthetic */ String $placeholderLabel;
    final /* synthetic */ androidx.compose.runtime.FjjWA4N $rollerIndex$delegate;
    final /* synthetic */ String $text;

    public DynamicLayoutKt$RenderSearchBar$7$4$2(String str, LayoutComponent.SearchBar searchBar, androidx.compose.ui.text.ZTkvew3 zTkvew3, long j10, String str2, androidx.compose.runtime.FjjWA4N fjjWA4N, BindsValue bindsValue) {
        this.$text = str;
        this.$component = searchBar;
        this.$inputStyle = zTkvew3;
        this.$labelColor = j10;
        this.$placeholderLabel = str2;
        this.$rollerIndex$delegate = fjjWA4N;
        this.$bindValue = bindsValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(androidx.compose.ui.graphics.JmDWKvbs graphicsLayer) {
        Intrinsics.checkNotNullParameter(graphicsLayer, "$this$graphicsLayer");
        graphicsLayer.rJCQt16(false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.animation.NUIvmoc invoke$lambda$6$lambda$5$lambda$4(androidx.compose.animation.core.AjKBk ajKBk, androidx.compose.animation.core.AjKBk ajKBk2, androidx.compose.animation.XbU7b AnimatedContent) {
        Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
        return androidx.compose.animation.AAnYcst.ivfTYNl(androidx.compose.animation.Jg4Z0Io9.gA0EO(ajKBk, new Function1() { // from class: com.paytm.sprint.sdk.sdui.engine.WKileomV
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(DynamicLayoutKt$RenderSearchBar$7$4$2.invoke$lambda$6$lambda$5$lambda$4$lambda$2(((Integer) obj).intValue()));
            }
        }).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.yxejkub(ajKBk2, 0.0f, 2, null)), androidx.compose.animation.Jg4Z0Io9.d3penA(ajKBk, new Function1() { // from class: com.paytm.sprint.sdk.sdui.engine.M5kWDf
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Integer.valueOf(DynamicLayoutKt$RenderSearchBar$7$4$2.invoke$lambda$6$lambda$5$lambda$4$lambda$3(((Integer) obj).intValue()));
            }
        }).eLbhX59K(androidx.compose.animation.Jg4Z0Io9.rJCQt16(ajKBk2, 0.0f, 2, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int invoke$lambda$6$lambda$5$lambda$4$lambda$3(int i10) {
        return -i10;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, ? extends Unit> function2, androidx.compose.runtime.SFMiYa sFMiYa, Integer num) {
        invoke((Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit>) function2, sFMiYa, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Function2<? super androidx.compose.runtime.SFMiYa, ? super Integer, Unit> inner, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        int i11;
        int animationTransitionTimeMs;
        androidx.compose.runtime.SFMiYa sFMiYa2 = sFMiYa;
        Intrinsics.checkNotNullParameter(inner, "inner");
        if ((i10 & 6) == 0) {
            i11 = i10 | (sFMiYa2.aNB31q(inner) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i11 & 19) == 18 && sFMiYa2.aXYSYCVY()) {
            sFMiYa2.qLLw0g();
            return;
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(1051943970, i11, -1, "com.paytm.sprint.sdk.sdui.engine.RenderSearchBar.<anonymous>.<anonymous>.<anonymous> (DynamicLayout.kt:6205)");
        }
        androidx.compose.ui.JQAVH.MY3jR mY3jR = androidx.compose.ui.JQAVH.eszJ2B0a;
        androidx.compose.ui.JQAVH jqavhOZ7qYn = androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(mY3jR, 0.0f, 1, null);
        sFMiYa2.rJCQt16(489016721);
        Object objSgXstV = sFMiYa2.sgXstV();
        androidx.compose.runtime.SFMiYa.MY3jR mY3jR2 = androidx.compose.runtime.SFMiYa.eszJ2B0a;
        if (objSgXstV == mY3jR2.eszJ2B0a()) {
            objSgXstV = new Function1() { // from class: com.paytm.sprint.sdk.sdui.engine.HX5kI
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return DynamicLayoutKt$RenderSearchBar$7$4$2.invoke$lambda$1$lambda$0((androidx.compose.ui.graphics.JmDWKvbs) obj);
                }
            };
            sFMiYa2.z3luKc(objSgXstV);
        }
        sFMiYa2.uYRSwDm();
        androidx.compose.ui.JQAVH jqavhEszJ2B0a = androidx.compose.ui.graphics.WEiZIW.eszJ2B0a(jqavhOZ7qYn, (Function1) objSgXstV);
        String str = this.$text;
        LayoutComponent.SearchBar searchBar = this.$component;
        final androidx.compose.ui.text.ZTkvew3 zTkvew3 = this.$inputStyle;
        final long j10 = this.$labelColor;
        int i12 = i11;
        String str2 = this.$placeholderLabel;
        androidx.compose.runtime.FjjWA4N fjjWA4N = this.$rollerIndex$delegate;
        final BindsValue bindsValue = this.$bindValue;
        androidx.compose.ui.RFQ3AA8.MY3jR mY3jR3 = androidx.compose.ui.RFQ3AA8.eszJ2B0a;
        androidx.compose.ui.layout.UvR31Td uvR31TdOZ7qYn = androidx.compose.foundation.layout.HicDZW.oZ7qYn(mY3jR3.yxejkub(), false);
        int iEszJ2B0a = androidx.compose.runtime.Lx1jI.eszJ2B0a(sFMiYa2, 0);
        androidx.compose.runtime.RkdvoZ rkdvoZZDWsfFRp = sFMiYa2.zDWsfFRp();
        androidx.compose.ui.JQAVH jqavhOsx7Pl0E = androidx.compose.ui.GU39Hcg.osx7Pl0E(sFMiYa2, jqavhEszJ2B0a);
        androidx.compose.ui.node.W7Cnq5.MY3jR mY3jR4 = androidx.compose.ui.node.W7Cnq5.dUI84;
        Function0 function0EszJ2B0a = mY3jR4.eszJ2B0a();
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
        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, uvR31TdOZ7qYn, mY3jR4.ivfTYNl());
        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, rkdvoZZDWsfFRp, mY3jR4.dUI84());
        Function2 function2AXYSYCVY = mY3jR4.aXYSYCVY();
        if (sFMiYaEszJ2B0a.eImdmIyv() || !Intrinsics.areEqual(sFMiYaEszJ2B0a.sgXstV(), Integer.valueOf(iEszJ2B0a))) {
            sFMiYaEszJ2B0a.z3luKc(Integer.valueOf(iEszJ2B0a));
            sFMiYaEszJ2B0a.eLbhX59K(Integer.valueOf(iEszJ2B0a), function2AXYSYCVY);
        }
        androidx.compose.runtime.WEiZIW.eLbhX59K(sFMiYaEszJ2B0a, jqavhOsx7Pl0E, mY3jR4.osx7Pl0E());
        androidx.compose.foundation.layout.Bv3FS bv3FS = androidx.compose.foundation.layout.Bv3FS.eszJ2B0a;
        sFMiYa2.rJCQt16(-287162909);
        if (str.length() == 0) {
            if ((searchBar.getPlaceholder() instanceof LayoutComponent.SearchBarPlaceholder.Multiple) || (searchBar.getPlaceholder() instanceof LayoutComponent.SearchBarPlaceholder.Split)) {
                sFMiYa2.rJCQt16(-311864330);
                final LayoutComponent.SearchBarPlaceholder placeholder = searchBar.getPlaceholder();
                if (placeholder instanceof LayoutComponent.SearchBarPlaceholder.Multiple) {
                    animationTransitionTimeMs = ((LayoutComponent.SearchBarPlaceholder.Multiple) placeholder).getAnimationTransitionTimeMs();
                } else {
                    animationTransitionTimeMs = placeholder instanceof LayoutComponent.SearchBarPlaceholder.Split ? ((LayoutComponent.SearchBarPlaceholder.Split) placeholder).getAnimationTransitionTimeMs() : 300;
                }
                androidx.compose.animation.core.ItX6BnZf itX6BnZfZDWsfFRp = androidx.compose.animation.core.ZKBAd.zDWsfFRp();
                final androidx.compose.animation.core.AjKBk ajKBkUYRSwDm = androidx.compose.animation.core.JQAVH.uYRSwDm(animationTransitionTimeMs, 0, itX6BnZfZDWsfFRp, 2, null);
                final androidx.compose.animation.core.AjKBk ajKBkUYRSwDm2 = androidx.compose.animation.core.JQAVH.uYRSwDm(animationTransitionTimeMs, 0, itX6BnZfZDWsfFRp, 2, null);
                Integer numValueOf = Integer.valueOf(DynamicLayoutKt.RenderSearchBar$lambda$553(fjjWA4N));
                androidx.compose.ui.JQAVH jqavhDUI84 = bv3FS.dUI84(mY3jR, mY3jR3.oZ7qYn());
                sFMiYa2.rJCQt16(-287125970);
                boolean zMTWLV = sFMiYa2.mTWLV(ajKBkUYRSwDm) | sFMiYa2.mTWLV(ajKBkUYRSwDm2);
                Object objSgXstV2 = sFMiYa2.sgXstV();
                if (zMTWLV || objSgXstV2 == mY3jR2.eszJ2B0a()) {
                    objSgXstV2 = new Function1() { // from class: com.paytm.sprint.sdk.sdui.engine.XLs0bX
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return DynamicLayoutKt$RenderSearchBar$7$4$2.invoke$lambda$6$lambda$5$lambda$4(ajKBkUYRSwDm, ajKBkUYRSwDm2, (androidx.compose.animation.XbU7b) obj);
                        }
                    };
                    sFMiYa2.z3luKc(objSgXstV2);
                }
                sFMiYa2.uYRSwDm();
                androidx.compose.animation.AAnYcst.aXYSYCVY(numValueOf, jqavhDUI84, (Function1) objSgXstV2, null, "searchBarRoller", null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-268885604, true, new Function4<androidx.compose.animation.LNd998w, Integer, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderSearchBar$7$4$2$2$2
                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.LNd998w lNd998w, Integer num, androidx.compose.runtime.SFMiYa sFMiYa3, Integer num2) {
                        invoke(lNd998w, num.intValue(), sFMiYa3, num2.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.LNd998w AnimatedContent, int i13, androidx.compose.runtime.SFMiYa sFMiYa3, int i14) {
                        Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.rrOpSI(-268885604, i14, -1, "com.paytm.sprint.sdk.sdui.engine.RenderSearchBar.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DynamicLayout.kt:6241)");
                        }
                        LayoutComponent.SearchBarPlaceholder searchBarPlaceholder = placeholder;
                        String strRememberResolvedString = "";
                        if (searchBarPlaceholder instanceof LayoutComponent.SearchBarPlaceholder.Multiple) {
                            sFMiYa3.rJCQt16(396371565);
                            List<String> hints = ((LayoutComponent.SearchBarPlaceholder.Multiple) placeholder).getHints();
                            int iCoerceAtLeast = i13 % RangesKt.coerceAtLeast(((LayoutComponent.SearchBarPlaceholder.Multiple) placeholder).getHints().size(), 1);
                            if (iCoerceAtLeast >= 0 && iCoerceAtLeast < hints.size()) {
                                strRememberResolvedString = hints.get(iCoerceAtLeast);
                            }
                            strRememberResolvedString = DynamicLayoutKt.rememberResolvedString(strRememberResolvedString, bindsValue, sFMiYa3, 0);
                            sFMiYa3.uYRSwDm();
                        } else if (searchBarPlaceholder instanceof LayoutComponent.SearchBarPlaceholder.Split) {
                            sFMiYa3.rJCQt16(396707946);
                            List<String> suffixes = ((LayoutComponent.SearchBarPlaceholder.Split) placeholder).getSuffixes();
                            int iCoerceAtLeast2 = i13 % RangesKt.coerceAtLeast(((LayoutComponent.SearchBarPlaceholder.Split) placeholder).getSuffixes().size(), 1);
                            if (iCoerceAtLeast2 >= 0 && iCoerceAtLeast2 < suffixes.size()) {
                                strRememberResolvedString = suffixes.get(iCoerceAtLeast2);
                            }
                            strRememberResolvedString = DynamicLayoutKt.rememberResolvedString(((LayoutComponent.SearchBarPlaceholder.Split) placeholder).getPrefix(), bindsValue, sFMiYa3, 0) + DynamicLayoutKt.rememberResolvedString(strRememberResolvedString, bindsValue, sFMiYa3, 0);
                            sFMiYa3.uYRSwDm();
                        } else {
                            sFMiYa3.rJCQt16(397088159);
                            sFMiYa3.uYRSwDm();
                        }
                        String str3 = strRememberResolvedString;
                        androidx.compose.material3.IvVqPzQ.aXYSYCVY(str3, androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3, j10, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYa3, 48, 3120, 55292);
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    }
                }, sFMiYa2, 54), sFMiYa2, 1597440, 40);
                sFMiYa2.uYRSwDm();
            } else {
                sFMiYa2.rJCQt16(-308696192);
                androidx.compose.material3.IvVqPzQ.aXYSYCVY(str2, bv3FS.dUI84(mY3jR, mY3jR3.oZ7qYn()), 0L, 0L, null, null, null, 0L, null, null, 0L, androidx.compose.ui.text.style.AXWzg4r.eszJ2B0a.aXYSYCVY(), false, 1, 0, null, androidx.compose.ui.text.ZTkvew3.ivfTYNl(zTkvew3, j10, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null), sFMiYa, 0, 3120, 55292);
                sFMiYa2 = sFMiYa;
                sFMiYa2.uYRSwDm();
            }
        }
        sFMiYa2.uYRSwDm();
        inner.invoke(sFMiYa2, Integer.valueOf(i12 & 14));
        sFMiYa2.dUI84();
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int invoke$lambda$6$lambda$5$lambda$4$lambda$2(int i10) {
        return i10;
    }
}
