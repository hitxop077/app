package net.one97.storefront.view.viewholde;

import androidx.compose.foundation.layout.Wg91SLQ;
import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.ui.semantics.AXWzg4r;
import androidx.compose.ui.semantics.VVpVRy;
import androidx.compose.ui.semantics.XR9Xco;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;

/* JADX INFO: renamed from: net.one97.storefront.view.viewholde.ComposableSingletons$BillReminderComposeComponentsKt$lambda-2$1, reason: invalid class name */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class ComposableSingletons$BillReminderComposeComponentsKt$lambda2$1 implements Function3<androidx.compose.foundation.layout.Lx1jI, SFMiYa, Integer, Unit> {
    public static final ComposableSingletons$BillReminderComposeComponentsKt$lambda2$1 INSTANCE = new ComposableSingletons$BillReminderComposeComponentsKt$lambda2$1();

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(XR9Xco semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        AXWzg4r.c1pvtY(semantics);
        return Unit.INSTANCE;
    }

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
            Gyx10a.rrOpSI(-709685336, i10, -1, "net.one97.storefront.view.viewholde.ComposableSingletons$BillReminderComposeComponentsKt.lambda-2.<anonymous> (BillReminderComposeComponents.kt:326)");
        }
        float f10 = 32;
        androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(Wg91SLQ.rjljd6i(Wg91SLQ.sMxPLer(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(f10)), fxz8mb.GU39Hcg.qLLw0g(f10)), yse280u.AAnYcst.eszJ2B0a(R.color.placeholder_color, sFMiYa, 0), r11p5ikb.GU39Hcg.eszJ2B0a(100));
        sFMiYa.rJCQt16(1699474207);
        Object objSgXstV = sFMiYa.sgXstV();
        if (objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new Function1() { // from class: net.one97.storefront.view.viewholde.Bv3FS
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ComposableSingletons$BillReminderComposeComponentsKt$lambda2$1.invoke$lambda$1$lambda$0((XR9Xco) obj);
                }
            };
            sFMiYa.z3luKc(objSgXstV);
        }
        sFMiYa.uYRSwDm();
        androidx.compose.foundation.layout.HicDZW.eszJ2B0a(VVpVRy.zDWsfFRp(jqavhELbhX59K, false, (Function1) objSgXstV, 1, null), sFMiYa, 0);
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
    }
}
