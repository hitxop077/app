package net.one97.storefront.view.viewholder;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class SFComposeFlexKt$Child$4$2$3 implements Function3<androidx.compose.foundation.layout.Lx1jI, androidx.compose.runtime.SFMiYa, Integer, Unit> {
    final /* synthetic */ androidx.compose.ui.JQAVH $modifier;

    public SFComposeFlexKt$Child$4$2$3(androidx.compose.ui.JQAVH jqavh) {
        this.$modifier = jqavh;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(androidx.compose.ui.semantics.XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        androidx.compose.ui.semantics.AXWzg4r.c1pvtY(semantics);
        return Unit.INSTANCE;
    }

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
            androidx.compose.runtime.Gyx10a.rrOpSI(1440551297, i10, -1, "net.one97.storefront.view.viewholder.Child.<anonymous>.<anonymous>.<anonymous> (SFComposeFlex.kt:410)");
        }
        float f10 = 20;
        androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.rjljd6i(androidx.compose.foundation.layout.Wg91SLQ.sMxPLer(this.$modifier, fxz8mb.GU39Hcg.qLLw0g(f10)), fxz8mb.GU39Hcg.qLLw0g(f10)), yse280u.AAnYcst.eszJ2B0a(R.color.placeholder_color, sFMiYa, 0), r11p5ikb.GU39Hcg.eszJ2B0a(100));
        sFMiYa.rJCQt16(857101300);
        Object objSgXstV = sFMiYa.sgXstV();
        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new Function1() { // from class: net.one97.storefront.view.viewholder.DuA2vx
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SFComposeFlexKt$Child$4$2$3.invoke$lambda$1$lambda$0((androidx.compose.ui.semantics.XR9Xco) obj);
                }
            };
            sFMiYa.z3luKc(objSgXstV);
        }
        sFMiYa.uYRSwDm();
        androidx.compose.foundation.layout.HicDZW.eszJ2B0a(androidx.compose.ui.semantics.VVpVRy.zDWsfFRp(jqavhELbhX59K, false, (Function1) objSgXstV, 1, null), sFMiYa, 0);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
    }
}
