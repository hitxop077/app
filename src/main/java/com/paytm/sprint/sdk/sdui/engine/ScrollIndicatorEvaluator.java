package com.paytm.sprint.sdk.sdui.engine;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tJ6\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0012¨\u0006\u0015"}, d2 = {"Lcom/paytm/sprint/sdk/sdui/engine/ScrollIndicatorEvaluator;", "", "<init>", "()V", "effectiveVariant", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyListScrollIndicatorVariant;", "config", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent$LazyListScrollIndicator;", "isPagingEnabled", "", "isHorizontalOrientation", "bindsValueWithCarouselContext", "Lcom/paytm/sprint/sdk/sdui/engine/BindsValue;", "bindValue", "currentPage", "", "pageCount", "pageOffsetFraction", "", "scrollProgress", "viewportFraction", "sprint-sdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ScrollIndicatorEvaluator {
    public static final int $stable = 0;
    public static final ScrollIndicatorEvaluator INSTANCE = new ScrollIndicatorEvaluator();

    private ScrollIndicatorEvaluator() {
    }

    public final BindsValue bindsValueWithCarouselContext(BindsValue bindValue, int currentPage, int pageCount, float pageOffsetFraction, float scrollProgress, float viewportFraction) {
        Intrinsics.checkNotNullParameter(bindValue, "bindValue");
        float fCoerceIn = RangesKt.coerceIn(viewportFraction, 0.05f, 1.0f);
        float fCoerceIn2 = RangesKt.coerceIn(scrollProgress, 0.0f, 1.0f);
        Db.AliKj1I aliKj1I = new Db.AliKj1I();
        aliKj1I.aXYSYCVY("currentPage", Db.JQAVH.aXYSYCVY(Integer.valueOf(currentPage)));
        aliKj1I.aXYSYCVY("pageCount", Db.JQAVH.aXYSYCVY(Integer.valueOf(pageCount)));
        aliKj1I.aXYSYCVY("pageOffsetFraction", Db.JQAVH.aXYSYCVY(Float.valueOf(pageOffsetFraction)));
        aliKj1I.aXYSYCVY("scrollProgress", Db.JQAVH.aXYSYCVY(Float.valueOf(fCoerceIn2)));
        aliKj1I.aXYSYCVY("scrollThumbSizeFraction", Db.JQAVH.aXYSYCVY(Float.valueOf(fCoerceIn)));
        float f10 = 1.0f - fCoerceIn;
        aliKj1I.aXYSYCVY("scrollThumbLeadingFraction", Db.JQAVH.aXYSYCVY(Float.valueOf(f10 * fCoerceIn2)));
        aliKj1I.aXYSYCVY("scrollThumbTrailingFraction", Db.JQAVH.aXYSYCVY(Float.valueOf(f10 * (1.0f - fCoerceIn2))));
        return bindValue.withCarouselContext(aliKj1I.eszJ2B0a());
    }

    public final LayoutComponent.LazyListScrollIndicatorVariant effectiveVariant(LayoutComponent.LazyListScrollIndicator config, boolean isPagingEnabled, boolean isHorizontalOrientation) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (!config.getEnabled()) {
            return LayoutComponent.LazyListScrollIndicatorVariant.None;
        }
        if (config.getContent() != null) {
            return LayoutComponent.LazyListScrollIndicatorVariant.Custom;
        }
        LayoutComponent.LazyListScrollIndicatorVariant variant = config.getVariant();
        if (variant != null) {
            return variant;
        }
        if (isPagingEnabled) {
            return LayoutComponent.LazyListScrollIndicatorVariant.Dots;
        }
        return isHorizontalOrientation ? LayoutComponent.LazyListScrollIndicatorVariant.Progress : LayoutComponent.LazyListScrollIndicatorVariant.None;
    }
}
