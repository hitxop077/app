package com.paytm.sprint.sdk.sdui.engine;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class DynamicLayoutKt$RenderTabs$1$1 implements Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> {
    final /* synthetic */ BindsValue $bindValue;
    final /* synthetic */ LayoutComponent.Tabs $component;
    final /* synthetic */ Function1<Integer, Unit> $onTabSelected;
    final /* synthetic */ androidx.compose.runtime.FjjWA4N $selectedIndex$delegate;

    /* JADX WARN: Multi-variable type inference failed */
    public DynamicLayoutKt$RenderTabs$1$1(LayoutComponent.Tabs tabs, Function1<? super Integer, Unit> function1, androidx.compose.runtime.FjjWA4N fjjWA4N, BindsValue bindsValue) {
        this.$component = tabs;
        this.$onTabSelected = function1;
        this.$selectedIndex$delegate = fjjWA4N;
        this.$bindValue = bindsValue;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function1 function1, int i10) {
        function1.invoke(Integer.valueOf(i10));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.SFMiYa sFMiYa, Integer num) {
        invoke(sFMiYa, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        androidx.compose.runtime.SFMiYa sFMiYa2 = sFMiYa;
        if ((i10 & 3) == 2 && sFMiYa2.aXYSYCVY()) {
            sFMiYa2.qLLw0g();
            return;
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(1461802719, i10, -1, "com.paytm.sprint.sdk.sdui.engine.RenderTabs.<anonymous>.<anonymous> (DynamicLayout.kt:6925)");
        }
        List<String> tabs = this.$component.getTabs();
        final Function1<Integer, Unit> function1 = this.$onTabSelected;
        androidx.compose.runtime.FjjWA4N fjjWA4N = this.$selectedIndex$delegate;
        final BindsValue bindsValue = this.$bindValue;
        final int i11 = 0;
        for (Object obj : tabs) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            final String str = (String) obj;
            boolean z10 = DynamicLayoutKt.RenderTabs$lambda$653(fjjWA4N) == i11;
            sFMiYa2.rJCQt16(2065320090);
            boolean zMTWLV = sFMiYa2.mTWLV(function1) | sFMiYa2.n84TFkA9(i11);
            Object objSgXstV = sFMiYa2.sgXstV();
            if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                objSgXstV = new Function0() { // from class: com.paytm.sprint.sdk.sdui.engine.HdNpBP
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return DynamicLayoutKt$RenderTabs$1$1.invoke$lambda$2$lambda$1$lambda$0(function1, i11);
                    }
                };
                sFMiYa2.z3luKc(objSgXstV);
            }
            sFMiYa2.uYRSwDm();
            androidx.compose.material3.ZIAa4n.aXYSYCVY(z10, (Function0) objSgXstV, null, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(188512275, true, new Function2<androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt$RenderTabs$1$1$1$2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.SFMiYa sFMiYa3, Integer num) {
                    invoke(sFMiYa3, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa3, int i13) {
                    if ((i13 & 3) == 2 && sFMiYa3.aXYSYCVY()) {
                        sFMiYa3.qLLw0g();
                        return;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(188512275, i13, -1, "com.paytm.sprint.sdk.sdui.engine.RenderTabs.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DynamicLayout.kt:6929)");
                    }
                    androidx.compose.material3.IvVqPzQ.aXYSYCVY(bindsValue.resolveString(str), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, sFMiYa3, 0, 0, 131070);
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                    }
                }
            }, sFMiYa2, 54), null, 0L, 0L, null, sFMiYa2, 24576, 492);
            sFMiYa2 = sFMiYa;
            i11 = i12;
            bindsValue = bindsValue;
            fjjWA4N = fjjWA4N;
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
    }
}
