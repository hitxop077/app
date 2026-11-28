package com.paytm.sprint.sdk.sdui.theme;

import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.SFMiYa;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000f\u001a\u00020\f8G¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0013\u001a\u00020\u00108G¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/theme/SDUITheme;", "", "<init>", "()V", "Lcom/paytm/sprint/sdk/sdui/theme/SDUIColorsCompose;", "getColors", "(Landroidx/compose/runtime/SFMiYa;I)Lcom/paytm/sprint/sdk/sdui/theme/SDUIColorsCompose;", "colors", "Lcom/paytm/sprint/sdk/sdui/theme/SDUITypographyCompose;", "getTypography", "(Landroidx/compose/runtime/SFMiYa;I)Lcom/paytm/sprint/sdk/sdui/theme/SDUITypographyCompose;", "typography", "Lcom/paytm/sprint/sdk/sdui/theme/SDUISpacing;", "getSpacing", "(Landroidx/compose/runtime/SFMiYa;I)Lcom/paytm/sprint/sdk/sdui/theme/SDUISpacing;", "spacing", "Lcom/paytm/sprint/sdk/sdui/theme/SDUIBorderRadius;", "getBorderRadius", "(Landroidx/compose/runtime/SFMiYa;I)Lcom/paytm/sprint/sdk/sdui/theme/SDUIBorderRadius;", "borderRadius", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SDUITheme {
    public static final int $stable = 0;
    public static final SDUITheme INSTANCE = new SDUITheme();

    private SDUITheme() {
    }

    public final SDUIBorderRadius getBorderRadius(SFMiYa sFMiYa, int i10) {
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(-1297379800, i10, -1, "com.paytm.sprint.sdk.sdui.theme.SDUITheme.<get-borderRadius> (SDUITheme.kt:157)");
        }
        SDUIBorderRadius borderRadius = ((SDUIThemeComposeBundle) sFMiYa.gA0EO(SDUIThemeKt.getLocalSDUITheme())).getBorderRadius();
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        return borderRadius;
    }

    public final SDUIColorsCompose getColors(SFMiYa sFMiYa, int i10) {
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(647410850, i10, -1, "com.paytm.sprint.sdk.sdui.theme.SDUITheme.<get-colors> (SDUITheme.kt:142)");
        }
        SDUIColorsCompose colors = ((SDUIThemeComposeBundle) sFMiYa.gA0EO(SDUIThemeKt.getLocalSDUITheme())).getColors();
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        return colors;
    }

    public final SDUISpacing getSpacing(SFMiYa sFMiYa, int i10) {
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(-304359631, i10, -1, "com.paytm.sprint.sdk.sdui.theme.SDUITheme.<get-spacing> (SDUITheme.kt:152)");
        }
        SDUISpacing spacing = ((SDUIThemeComposeBundle) sFMiYa.gA0EO(SDUIThemeKt.getLocalSDUITheme())).getSpacing();
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        return spacing;
    }

    public final SDUITypographyCompose getTypography(SFMiYa sFMiYa, int i10) {
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(-533583999, i10, -1, "com.paytm.sprint.sdk.sdui.theme.SDUITheme.<get-typography> (SDUITheme.kt:147)");
        }
        SDUITypographyCompose typography = ((SDUIThemeComposeBundle) sFMiYa.gA0EO(SDUIThemeKt.getLocalSDUITheme())).getTypography();
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        return typography;
    }
}
