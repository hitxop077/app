package net.one97.storefront.view.viewholder;

import android.content.Context;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
public final class SmartIconTickerComposeComponents$TickerCtaImagePill$2$3 implements Function3<androidx.compose.foundation.layout.Lx1jI, androidx.compose.runtime.SFMiYa, Integer, Unit> {
    final /* synthetic */ Context $context;
    final /* synthetic */ CustomAction $customAction;

    public SmartIconTickerComposeComponents$TickerCtaImagePill$2$3(Context context, CustomAction customAction) {
        this.$context = context;
        this.$customAction = customAction;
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
            androidx.compose.runtime.Gyx10a.rrOpSI(-646533137, i10, -1, "net.one97.storefront.view.viewholder.SmartIconTickerComposeComponents.TickerCtaImagePill.<anonymous>.<anonymous> (SmartIconTickerComposeComponents.kt:503)");
        }
        androidx.compose.ui.JQAVH jqavhELbhX59K = androidx.compose.foundation.N1vNRFSd.eLbhX59K(androidx.compose.foundation.layout.Wg91SLQ.jAM6dcNA(androidx.compose.ui.JQAVH.eszJ2B0a, fxz8mb.GU39Hcg.qLLw0g(24)), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(this.$context, SFPaletteUtility.createSfBgColor(SFPalette.BG.IMAGE_PLACEHOLDER_BG_COLOR, R.color.transparent, null, this.$customAction), false, 4, null)), r11p5ikb.GU39Hcg.eszJ2B0a(100));
        sFMiYa.rJCQt16(-784727111);
        Object objSgXstV = sFMiYa.sgXstV();
        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new Function1() { // from class: net.one97.storefront.view.viewholder.MYv3LMK
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return SmartIconTickerComposeComponents$TickerCtaImagePill$2$3.invoke$lambda$1$lambda$0((androidx.compose.ui.semantics.XR9Xco) obj);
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
