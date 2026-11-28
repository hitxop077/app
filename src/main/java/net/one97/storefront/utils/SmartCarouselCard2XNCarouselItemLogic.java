package net.one97.storefront.utils;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0018\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0007¨\u0006\u000b"}, d2 = {"Lnet/one97/storefront/utils/SmartCarouselCard2XNCarouselItemLogic;", "", "<init>", "()V", "headerLabel", "", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "buildContentDescription", "line1", "line2", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmartCarouselCard2XNCarouselItemLogic {
    public static final int $stable = 0;
    public static final SmartCarouselCard2XNCarouselItemLogic INSTANCE = new SmartCarouselCard2XNCarouselItemLogic();

    private SmartCarouselCard2XNCarouselItemLogic() {
    }

    @JvmStatic
    public static final String buildContentDescription(String line1, String line2) {
        Intrinsics.checkNotNullParameter(line1, "line1");
        Intrinsics.checkNotNullParameter(line2, "line2");
        if (StringsKt.isBlank(line1) || StringsKt.isBlank(line2)) {
            if (StringsKt.isBlank(line1)) {
                return !StringsKt.isBlank(line2) ? line2 : " ";
            }
            return line1;
        }
        return line1 + ". " + line2;
    }

    @JvmStatic
    public static final String headerLabel(Item item) {
        Intrinsics.checkNotNullParameter(item, "item");
        String str = item.getmName();
        String string = str != null ? StringsKt.trim((CharSequence) str).toString() : null;
        if (string == null) {
            string = "";
        }
        if (string.length() > 0) {
            return string;
        }
        String str2 = item.getmTitle();
        String string2 = str2 != null ? StringsKt.trim((CharSequence) str2).toString() : null;
        if (string2 == null) {
            string2 = "";
        }
        return string2.length() > 0 ? string2 : "";
    }
}
