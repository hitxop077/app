package net.one97.storefront.view.customviews.bonusextension;

import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\"\u0014\u0010\u0004\u001a\u00020\u00038\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005\"\u0014\u0010\u0007\u001a\u00020\u00068\u0000X\u0080T¢\u0006\u0006\n\u0004\b\u0007\u0010\b\"\u0014\u0010\t\u001a\u00020\u00068\u0000X\u0080T¢\u0006\u0006\n\u0004\b\t\u0010\b¨\u0006\n"}, d2 = {"Lnet/one97/storefront/view/customviews/bonusextension/DayFlipController;", "rememberDayFlipController", "(Landroidx/compose/runtime/SFMiYa;I)Lnet/one97/storefront/view/customviews/bonusextension/DayFlipController;", "", "DAY_FLIP_HALF_DURATION_MS", "I", "", "DAY_FLIP_MID_ANGLE", "F", "DAY_FLIP_CAMERA_DISTANCE", "storefront_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class DayFlipControllerKt {
    public static final float DAY_FLIP_CAMERA_DISTANCE = 12.0f;
    public static final int DAY_FLIP_HALF_DURATION_MS = 120;
    public static final float DAY_FLIP_MID_ANGLE = 90.0f;

    public static final DayFlipController rememberDayFlipController(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        sFMiYa.rJCQt16(-530250887);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(-530250887, i10, -1, "net.one97.storefront.view.customviews.bonusextension.rememberDayFlipController (DayFlipController.kt:41)");
        }
        sFMiYa.rJCQt16(-1470799527);
        Object objSgXstV = sFMiYa.sgXstV();
        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new DayFlipController();
            sFMiYa.z3luKc(objSgXstV);
        }
        DayFlipController dayFlipController = (DayFlipController) objSgXstV;
        sFMiYa.uYRSwDm();
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return dayFlipController;
    }
}
