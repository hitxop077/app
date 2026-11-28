package com.paytm.sprint.sdk.sdui.engine;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$DynamicLayoutKt {
    public static final ComposableSingletons$DynamicLayoutKt INSTANCE = new ComposableSingletons$DynamicLayoutKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function3<androidx.compose.foundation.layout.Lx1jI, androidx.compose.runtime.SFMiYa, Integer, Unit> f16lambda1 = androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(30624972, false, new Function3<androidx.compose.foundation.layout.Lx1jI, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: com.paytm.sprint.sdk.sdui.engine.ComposableSingletons$DynamicLayoutKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.Lx1jI lx1jI, androidx.compose.runtime.SFMiYa sFMiYa, Integer num) {
            invoke(lx1jI, sFMiYa, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.foundation.layout.Lx1jI LoadImage, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(LoadImage, "$this$LoadImage");
            if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(30624972, i10, -1, "com.paytm.sprint.sdk.sdui.engine.ComposableSingletons$DynamicLayoutKt.lambda-1.<anonymous> (DynamicLayout.kt:5840)");
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-2, reason: not valid java name */
    private static Function3<androidx.compose.foundation.layout.Lx1jI, androidx.compose.runtime.SFMiYa, Integer, Unit> f17lambda2 = androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(1080494187, false, new Function3<androidx.compose.foundation.layout.Lx1jI, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: com.paytm.sprint.sdk.sdui.engine.ComposableSingletons$DynamicLayoutKt$lambda-2$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.Lx1jI lx1jI, androidx.compose.runtime.SFMiYa sFMiYa, Integer num) {
            invoke(lx1jI, sFMiYa, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.foundation.layout.Lx1jI LoadImage, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(LoadImage, "$this$LoadImage");
            if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1080494187, i10, -1, "com.paytm.sprint.sdk.sdui.engine.ComposableSingletons$DynamicLayoutKt.lambda-2.<anonymous> (DynamicLayout.kt:5841)");
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda-1$sprint_sdk_release, reason: not valid java name */
    public final Function3<androidx.compose.foundation.layout.Lx1jI, androidx.compose.runtime.SFMiYa, Integer, Unit> m362getLambda1$sprint_sdk_release() {
        return f16lambda1;
    }

    /* JADX INFO: renamed from: getLambda-2$sprint_sdk_release, reason: not valid java name */
    public final Function3<androidx.compose.foundation.layout.Lx1jI, androidx.compose.runtime.SFMiYa, Integer, Unit> m363getLambda2$sprint_sdk_release() {
        return f17lambda2;
    }
}
