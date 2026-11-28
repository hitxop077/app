package net.one97.storefront.view.util;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ItemCTA;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tJ\u001e\u0010\u000b\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\r"}, d2 = {"Lnet/one97/storefront/view/util/UpiLiteUtils;", "", "<init>", "()V", "getTextColorBasedOnAnimationFlags", "", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "lowBalanceAnimationFlag", "", "addMoneyAnimationFlag", "updateIterationCount", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiLiteUtils {
    public static final int $stable = 0;

    public final String getTextColorBasedOnAnimationFlags(Item item, boolean lowBalanceAnimationFlag, boolean addMoneyAnimationFlag) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (lowBalanceAnimationFlag && addMoneyAnimationFlag) {
            Item.LayoutData layout = item.getLayout();
            if (layout != null) {
                return layout.getNameTextColor();
            }
            return null;
        }
        if (lowBalanceAnimationFlag) {
            Item.LayoutData layout2 = item.getLayout();
            if (layout2 != null) {
                return layout2.getNameTextColor();
            }
            return null;
        }
        if (addMoneyAnimationFlag) {
            ItemCTA cta = item.getCta();
            if (cta != null) {
                return cta.getLabelTextColor();
            }
            return null;
        }
        Item.LayoutData layout3 = item.getLayout();
        if (layout3 != null) {
            return layout3.getLabelColor();
        }
        return null;
    }

    public final int updateIterationCount(boolean addMoneyAnimationFlag, boolean lowBalanceAnimationFlag, Item item) {
        int intOrDefault;
        Intrinsics.checkNotNullParameter(item, "item");
        int i10 = 1;
        if (item.getCustomProperties().containsKey(SFConstants.ANIMATION_LOOP_COUNT) && (intOrDefault = item.getCustomProperties().getIntOrDefault(SFConstants.ANIMATION_LOOP_COUNT, 1)) >= 1) {
            i10 = 5;
            if (intOrDefault <= 5) {
                i10 = intOrDefault;
            }
        }
        if (addMoneyAnimationFlag && lowBalanceAnimationFlag) {
            return i10 * 3;
        }
        return (addMoneyAnimationFlag || lowBalanceAnimationFlag) ? i10 * 2 : i10 * 2;
    }
}
