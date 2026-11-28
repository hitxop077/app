package com.paytm.sprint.sdk.sdui.engine;

import com.paytm.sprint.sdk.SprintScreenStateHolder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class DynamicLayoutKt$RenderSearchBar$7$3 implements Function3<androidx.compose.animation.JQAVH, androidx.compose.runtime.SFMiYa, Integer, Unit> {
    final /* synthetic */ BindsValue $bindValue;
    final /* synthetic */ LayoutComponent.SearchBar $component;
    final /* synthetic */ String $componentId;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ SprintScreenStateHolder $stateHolder;

    public DynamicLayoutKt$RenderSearchBar$7$3(LayoutComponent.SearchBar searchBar, BindsValue bindsValue, boolean z10, SprintScreenStateHolder sprintScreenStateHolder, String str) {
        this.$component = searchBar;
        this.$bindValue = bindsValue;
        this.$enabled = z10;
        this.$stateHolder = sprintScreenStateHolder;
        this.$componentId = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(boolean z10, SprintScreenStateHolder sprintScreenStateHolder, String str) {
        if (z10 && sprintScreenStateHolder != null) {
            sprintScreenStateHolder.requestFocus(str);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.animation.JQAVH jqavh, androidx.compose.runtime.SFMiYa sFMiYa, Integer num) {
        invoke(jqavh, sFMiYa, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(androidx.compose.animation.JQAVH AnimatedVisibility, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(800159794, i10, -1, "com.paytm.sprint.sdk.sdui.engine.RenderSearchBar.<anonymous>.<anonymous> (DynamicLayout.kt:6155)");
        }
        String leadingIconUrl = this.$component.getLeadingIconUrl();
        String leadingIconContentDescription = this.$component.getLeadingIconContentDescription();
        androidx.compose.ui.JQAVH jqavhJAM6dcNA = androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(24));
        BindsValue bindsValue = this.$bindValue;
        sFMiYa.rJCQt16(-2012287387);
        boolean zRtsRj = sFMiYa.rtsRj(this.$enabled) | sFMiYa.aNB31q(this.$stateHolder) | sFMiYa.mTWLV(this.$componentId);
        final boolean z10 = this.$enabled;
        final SprintScreenStateHolder sprintScreenStateHolder = this.$stateHolder;
        final String str = this.$componentId;
        Object objSgXstV = sFMiYa.sgXstV();
        if (zRtsRj || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new Function0() { // from class: com.paytm.sprint.sdk.sdui.engine.EKUrxa
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return DynamicLayoutKt$RenderSearchBar$7$3.invoke$lambda$1$lambda$0(z10, sprintScreenStateHolder, str);
                }
            };
            sFMiYa.z3luKc(objSgXstV);
        }
        sFMiYa.uYRSwDm();
        DynamicLayoutKt.SearchBarRemoteIcon(leadingIconUrl, leadingIconContentDescription, jqavhJAM6dcNA, bindsValue, (Function0) objSgXstV, sFMiYa, 384);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
    }
}
