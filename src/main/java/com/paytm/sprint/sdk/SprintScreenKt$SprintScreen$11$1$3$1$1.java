package com.paytm.sprint.sdk;

import androidx.compose.runtime.QwG7ExJ;
import com.paytm.sprint.sdk.sdui.actions.ActionDispatcher;
import com.paytm.sprint.sdk.sdui.engine.BindsValue;
import com.paytm.sprint.sdk.sdui.engine.DynamicLayoutKt;
import com.paytm.sprint.sdk.sdui.engine.LayoutComponent;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class SprintScreenKt$SprintScreen$11$1$3$1$1 implements Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> {
    final /* synthetic */ ActionDispatcher $actionDispatcher;
    final /* synthetic */ Function0<Unit> $onBack;
    final /* synthetic */ QwG7ExJ $uiState$delegate;
    final /* synthetic */ SprintScreenViewModel $vm;

    public SprintScreenKt$SprintScreen$11$1$3$1$1(SprintScreenViewModel sprintScreenViewModel, Function0<Unit> function0, ActionDispatcher actionDispatcher, QwG7ExJ qwG7ExJ) {
        this.$vm = sprintScreenViewModel;
        this.$onBack = function0;
        this.$actionDispatcher = actionDispatcher;
        this.$uiState$delegate = qwG7ExJ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(Function0 function0, String clickId) {
        Intrinsics.checkNotNullParameter(clickId, "clickId");
        if (Intrinsics.areEqual(clickId, "back") || Intrinsics.areEqual(clickId, Ac.RFQ3AA8.GTM_BACK_BUTTON)) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.SFMiYa sFMiYa, Integer num) {
        invoke(sFMiYa, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
            sFMiYa.qLLw0g();
            return;
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-169129570, i10, -1, "com.paytm.sprint.sdk.SprintScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SprintScreen.kt:370)");
        }
        LayoutComponent component = SprintScreenKt.SprintScreen$lambda$5(this.$uiState$delegate).getComponent();
        BindsValue bindsValue = this.$vm.getBindsValue();
        sFMiYa.rJCQt16(42816029);
        boolean zMTWLV = sFMiYa.mTWLV(this.$onBack);
        final Function0<Unit> function0 = this.$onBack;
        Object objSgXstV = sFMiYa.sgXstV();
        if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new Function1() { // from class: com.paytm.sprint.sdk.IGmZk
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SprintScreenKt$SprintScreen$11$1$3$1$1.invoke$lambda$1$lambda$0(function0, (String) obj);
                }
            };
            sFMiYa.z3luKc(objSgXstV);
        }
        sFMiYa.uYRSwDm();
        DynamicLayoutKt.DynamicLayout(component, bindsValue, (Function1) objSgXstV, this.$actionDispatcher, null, this.$vm.getStateHolder(), this.$vm.getAnalyticsEngine(), sFMiYa, 0, 16);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
    }
}
