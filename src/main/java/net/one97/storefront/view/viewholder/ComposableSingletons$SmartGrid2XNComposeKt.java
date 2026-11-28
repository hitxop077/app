package net.one97.storefront.view.viewholder;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$SmartGrid2XNComposeKt {
    public static final ComposableSingletons$SmartGrid2XNComposeKt INSTANCE = new ComposableSingletons$SmartGrid2XNComposeKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function3<androidx.compose.foundation.layout.Lx1jI, androidx.compose.runtime.SFMiYa, Integer, Unit> f42lambda1 = androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(1623326579, false, new Function3<androidx.compose.foundation.layout.Lx1jI, androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.viewholder.ComposableSingletons$SmartGrid2XNComposeKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.Lx1jI lx1jI, androidx.compose.runtime.SFMiYa sFMiYa, Integer num) {
            invoke(lx1jI, sFMiYa, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.foundation.layout.Lx1jI Default, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(Default, "$this$Default");
            if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.rrOpSI(1623326579, i10, -1, "net.one97.storefront.view.viewholder.ComposableSingletons$SmartGrid2XNComposeKt.lambda-1.<anonymous> (SmartGrid2XNCompose.kt:472)");
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda-1$storefront_release, reason: not valid java name */
    public final Function3<androidx.compose.foundation.layout.Lx1jI, androidx.compose.runtime.SFMiYa, Integer, Unit> m2100getLambda1$storefront_release() {
        return f42lambda1;
    }
}
