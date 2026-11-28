package net.one97.storefront.utils;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.modal.sfcommon.ViewTab;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u000e\u0010\fJ;\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J1\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ'\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010$\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lnet/one97/storefront/utils/SmartCarouselCard2XNPaletteResolver;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "Landroidx/compose/ui/graphics/ANa7XE;", "resolveBorderColor-XeAY9LY", "(Landroid/content/Context;Lnet/one97/storefront/modal/sfcommon/View;Lnet/one97/storefront/widgets/callback/CustomAction;)J", "resolveBorderColor", "resolveContainerBackground-XeAY9LY", "resolveContainerBackground", "Lnet/one97/storefront/color/SFPalette$TEXT;", "palette", "", "defaultRes", "", "overrideHex", "resolveTextColor-JlNiLsg", "(Landroid/content/Context;Lnet/one97/storefront/color/SFPalette$TEXT;ILjava/lang/String;Lnet/one97/storefront/widgets/callback/CustomAction;)J", "resolveTextColor", "Lnet/one97/storefront/color/SFPalette$BG;", "resolveBgColor-wmQWz5c", "(Landroid/content/Context;Lnet/one97/storefront/color/SFPalette$BG;ILnet/one97/storefront/widgets/callback/CustomAction;)J", "resolveBgColor", "Lnet/one97/storefront/utils/SmartCarouselCard2XNPalette;", "resolve", "(Landroid/content/Context;Lnet/one97/storefront/modal/sfcommon/View;Lnet/one97/storefront/widgets/callback/CustomAction;)Lnet/one97/storefront/utils/SmartCarouselCard2XNPalette;", "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "resolveItemCardBackground-XeAY9LY", "(Landroid/content/Context;Lnet/one97/storefront/modal/sfcommon/Item;Lnet/one97/storefront/widgets/callback/CustomAction;)J", "resolveItemCardBackground", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmartCarouselCard2XNPaletteResolver {
    public static final int $stable = 0;
    public static final SmartCarouselCard2XNPaletteResolver INSTANCE = new SmartCarouselCard2XNPaletteResolver();

    private SmartCarouselCard2XNPaletteResolver() {
    }

    /* JADX INFO: renamed from: resolveBgColor-wmQWz5c, reason: not valid java name */
    private final long m2050resolveBgColorwmQWz5c(Context context, SFPalette.BG palette, int defaultRes, CustomAction customAction) {
        return androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(palette, defaultRes, null, customAction), false, 4, null));
    }

    /* JADX INFO: renamed from: resolveBorderColor-XeAY9LY, reason: not valid java name */
    private final long m2051resolveBorderColorXeAY9LY(Context context, View view, CustomAction customAction) {
        SFPalette.BG bg2 = SFPalette.BG.VIEW_BG_COLOR;
        int i10 = R.color.white;
        MetaLayout metaLayout = view.getmMetaLayout();
        return androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(bg2, i10, metaLayout != null ? metaLayout.getBgColor() : null, customAction), false, 4, null));
    }

    /* JADX INFO: renamed from: resolveContainerBackground-XeAY9LY, reason: not valid java name */
    private final long m2052resolveContainerBackgroundXeAY9LY(Context context, View view, CustomAction customAction) {
        SFJsonObject propertiesMap = view.getPropertiesMap();
        return androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.PAGE_BG_COLOR, R.color.color_F5F5F5, propertiesMap != null ? propertiesMap.getString(Item.KEY_CTA_BG_COLOR) : null, customAction), false, 4, null));
    }

    /* JADX INFO: renamed from: resolveTextColor-JlNiLsg, reason: not valid java name */
    private final long m2053resolveTextColorJlNiLsg(Context context, SFPalette.TEXT palette, int defaultRes, String overrideHex, CustomAction customAction) {
        return androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfTextColor(palette, defaultRes, overrideHex, customAction), false, 4, null));
    }

    public final SmartCarouselCard2XNPalette resolve(Context context, View view, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        long jM2051resolveBorderColorXeAY9LY = m2051resolveBorderColorXeAY9LY(context, view, customAction);
        long jM2053resolveTextColorJlNiLsg = m2053resolveTextColorJlNiLsg(context, SFPalette.TEXT.VIEW_TITLE_COLOR, R.color.color_141414, null, customAction);
        SFPalette.TEXT text = SFPalette.TEXT.VIEW_TAB_COLOR;
        int i10 = R.color.color_1576DB;
        ViewTab viewTab = view.getViewTab();
        long jM2053resolveTextColorJlNiLsg2 = m2053resolveTextColorJlNiLsg(context, text, i10, viewTab != null ? viewTab.getTextColour() : null, customAction);
        long jM2053resolveTextColorJlNiLsg3 = m2053resolveTextColorJlNiLsg(context, SFPalette.TEXT.ITEM_STRONG_TITLE_COLOR, R.color.color_282828, null, customAction);
        long jM2053resolveTextColorJlNiLsg4 = m2053resolveTextColorJlNiLsg(context, SFPalette.TEXT.ITEM_SUBTITLE_COLOR, R.color.color_7E7E7E, null, customAction);
        long jM2053resolveTextColorJlNiLsg5 = m2053resolveTextColorJlNiLsg(context, SFPalette.TEXT.ITEM_TITLE_COLOR, R.color.color_414244, null, customAction);
        SFPalette.BG bg2 = SFPalette.BG.REFERRAL_ITEM_BG;
        int i11 = R.color.white;
        return new SmartCarouselCard2XNPalette(jM2051resolveBorderColorXeAY9LY, jM2053resolveTextColorJlNiLsg, jM2053resolveTextColorJlNiLsg2, jM2053resolveTextColorJlNiLsg3, jM2053resolveTextColorJlNiLsg4, jM2053resolveTextColorJlNiLsg5, androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(bg2, i11, null, customAction), false, 4, null)), androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.IMAGE_PLACEHOLDER_BG_COLOR, R.color.transparent, null, customAction), false, 4, null)), m2050resolveBgColorwmQWz5c(context, SFPalette.BG.SCROLL_INDICATOR_THUMB_COLOR, i11, customAction), m2050resolveBgColorwmQWz5c(context, SFPalette.BG.SCROLL_INDICATOR_BG_COLOR, R.color.color_D8E7F7, customAction), null);
    }

    /* JADX INFO: renamed from: resolveItemCardBackground-XeAY9LY, reason: not valid java name */
    public final long m2054resolveItemCardBackgroundXeAY9LY(Context context, Item item, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(item, "item");
        SFPalette.BG bg2 = SFPalette.BG.PAGE_BG_COLOR;
        int i10 = R.color.color_F5F5F5;
        Item.LayoutData layout = item.getLayout();
        return androidx.compose.ui.graphics.IvVqPzQ.aXYSYCVY(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(bg2, i10, layout != null ? layout.getBgColor() : null, customAction), false, 4, null));
    }
}
