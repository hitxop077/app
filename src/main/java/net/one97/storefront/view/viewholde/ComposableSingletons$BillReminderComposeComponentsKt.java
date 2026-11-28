package net.one97.storefront.view.viewholde;

import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.SFMiYa;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$BillReminderComposeComponentsKt {
    public static final ComposableSingletons$BillReminderComposeComponentsKt INSTANCE = new ComposableSingletons$BillReminderComposeComponentsKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function3<androidx.compose.foundation.layout.Lx1jI, SFMiYa, Integer, Unit> f32lambda1 = androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(1637551527, false, new Function3<androidx.compose.foundation.layout.Lx1jI, SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.viewholde.ComposableSingletons$BillReminderComposeComponentsKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.foundation.layout.Lx1jI lx1jI, SFMiYa sFMiYa, Integer num) {
            invoke(lx1jI, sFMiYa, num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(androidx.compose.foundation.layout.Lx1jI Default, SFMiYa sFMiYa, int i10) {
            Intrinsics.checkNotNullParameter(Default, "$this$Default");
            if ((i10 & 17) == 16 && sFMiYa.aXYSYCVY()) {
                sFMiYa.qLLw0g();
                return;
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.rrOpSI(1637551527, i10, -1, "net.one97.storefront.view.viewholde.ComposableSingletons$BillReminderComposeComponentsKt.lambda-1.<anonymous> (BillReminderComposeComponents.kt:321)");
            }
            if (Gyx10a.d3penA()) {
                Gyx10a.m7KrVcu();
            }
        }
    });

    /* JADX INFO: renamed from: lambda-2, reason: not valid java name */
    private static Function3<androidx.compose.foundation.layout.Lx1jI, SFMiYa, Integer, Unit> f33lambda2 = androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-709685336, false, ComposableSingletons$BillReminderComposeComponentsKt$lambda2$1.INSTANCE);

    /* JADX INFO: renamed from: getLambda-1$storefront_release, reason: not valid java name */
    public final Function3<androidx.compose.foundation.layout.Lx1jI, SFMiYa, Integer, Unit> m2090getLambda1$storefront_release() {
        return f32lambda1;
    }

    /* JADX INFO: renamed from: getLambda-2$storefront_release, reason: not valid java name */
    public final Function3<androidx.compose.foundation.layout.Lx1jI, SFMiYa, Integer, Unit> m2091getLambda2$storefront_release() {
        return f33lambda2;
    }
}
