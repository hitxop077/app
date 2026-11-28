package net.one97.storefront.view.viewholder;

import kotlin.Metadata;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.one97.storefront.modal.sfcommon.Properties;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0004\u001a\u00020\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0000\u001a\u0012\u0010\u0007\u001a\u00020\u00012\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"MIN_ICON_SIZE_DP", "", "MAX_ICON_SIZE_DP", "DEFAULT_ICON_SIZE_DP", "resolveSmartIconListContainerSizeDp", "containerSize", "", "resolveSmartIconListSpanCount", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "storefront_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SmartItemListItemVHKt {
    private static final int DEFAULT_ICON_SIZE_DP = 36;
    private static final int MAX_ICON_SIZE_DP = 52;
    private static final int MIN_ICON_SIZE_DP = 36;

    /* JADX WARN: Code duplicated, block: B:15:0x0028  */
    public static final int resolveSmartIconListContainerSizeDp(String str) {
        int iIntValue;
        if (str == null || StringsKt.isBlank(str)) {
            return 36;
        }
        Integer intOrNull = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) str).toString());
        if (intOrNull == null) {
            iIntValue = 36;
        } else {
            if (intOrNull.intValue() <= 0) {
                intOrNull = null;
            }
            if (intOrNull != null) {
                iIntValue = intOrNull.intValue();
            } else {
                iIntValue = 36;
            }
        }
        return RangesKt.coerceIn(iIntValue, 36, 52);
    }

    public static final int resolveSmartIconListSpanCount(View view) {
        Properties properties;
        int maxRows = 0;
        int maxItemsShown = view != null ? view.getMaxItemsShown() : 0;
        if (maxItemsShown >= 1) {
            return maxItemsShown;
        }
        if (view != null && (properties = view.getProperties()) != null) {
            maxRows = properties.getMaxRows();
        }
        if (maxRows > 0) {
            return maxRows;
        }
        return 1;
    }
}
