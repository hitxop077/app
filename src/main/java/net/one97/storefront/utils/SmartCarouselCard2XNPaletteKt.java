package net.one97.storefront.utils;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.modal.sfcommon.ViewTab;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "Lnet/one97/storefront/utils/SmartCarouselCard2XNPalette;", "rememberSmartCarouselCard2XNPalette", "(Lnet/one97/storefront/modal/sfcommon/View;Lnet/one97/storefront/widgets/callback/CustomAction;Landroidx/compose/runtime/SFMiYa;I)Lnet/one97/storefront/utils/SmartCarouselCard2XNPalette;", "storefront_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SmartCarouselCard2XNPaletteKt {
    public static final SmartCarouselCard2XNPalette rememberSmartCarouselCard2XNPalette(View view, CustomAction customAction, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        Intrinsics.checkNotNullParameter(view, "view");
        sFMiYa.rJCQt16(-2020792023);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-2020792023, i10, -1, "net.one97.storefront.utils.rememberSmartCarouselCard2XNPalette (SmartCarouselCard2XNPalette.kt:204)");
        }
        Context context = (Context) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.dUI84());
        MetaLayout metaLayout = view.getmMetaLayout();
        String bgColor = metaLayout != null ? metaLayout.getBgColor() : null;
        ViewTab viewTab = view.getViewTab();
        String textColour = viewTab != null ? viewTab.getTextColour() : null;
        Long id2 = view.getId();
        sFMiYa.rJCQt16(1007189415);
        boolean zMTWLV = ((((i10 & 112) ^ 48) > 32 && sFMiYa.mTWLV(customAction)) || (i10 & 48) == 32) | sFMiYa.mTWLV(bgColor) | sFMiYa.mTWLV(id2) | sFMiYa.mTWLV(textColour);
        Object objSgXstV = sFMiYa.sgXstV();
        if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = SmartCarouselCard2XNPaletteResolver.INSTANCE.resolve(context, view, customAction);
            sFMiYa.z3luKc(objSgXstV);
        }
        SmartCarouselCard2XNPalette smartCarouselCard2XNPalette = (SmartCarouselCard2XNPalette) objSgXstV;
        sFMiYa.uYRSwDm();
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return smartCarouselCard2XNPalette;
    }
}
