package net.one97.storefront.view.viewholder;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$LottieInlineVHKt {
    public static final ComposableSingletons$LottieInlineVHKt INSTANCE = new ComposableSingletons$LottieInlineVHKt();

    /* JADX INFO: renamed from: lambda-1, reason: not valid java name */
    private static Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> f36lambda1 = androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(1920103608, false, new Function2<androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.viewholder.ComposableSingletons$LottieInlineVHKt$lambda-1$1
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
                androidx.compose.runtime.Gyx10a.rrOpSI(1920103608, i10, -1, "net.one97.storefront.view.viewholder.ComposableSingletons$LottieInlineVHKt.lambda-1.<anonymous> (LottieInlineVH.kt:74)");
            }
            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                androidx.compose.runtime.Gyx10a.m7KrVcu();
            }
        }
    });

    /* JADX INFO: renamed from: getLambda-1$storefront_release, reason: not valid java name */
    public final Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> m2094getLambda1$storefront_release() {
        return f36lambda1;
    }
}
