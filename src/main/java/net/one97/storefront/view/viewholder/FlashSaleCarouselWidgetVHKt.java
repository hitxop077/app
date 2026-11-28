package net.one97.storefront.view.viewholder;

import kotlin.Metadata;
import kotlin.ranges.RangesKt;
import net.one97.storefront.utils.HomeRevampV3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\u001a\b\u0010\u0002\u001a\u00020\u0003H\u0002\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0004"}, d2 = {"TITLE_SIZE_V1", "", "carouselBs1TitleToRvGapPx", "", "storefront_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class FlashSaleCarouselWidgetVHKt {
    private static final float TITLE_SIZE_V1 = 18.0f;

    /* JADX INFO: Access modifiers changed from: private */
    public static final int carouselBs1TitleToRvGapPx() {
        return RangesKt.coerceAtLeast(HomeRevampV3.INSTANCE.getSPACE_TITLE_TOP() - p497q7.LNd998w.osx7Pl0E(4), 0);
    }
}
