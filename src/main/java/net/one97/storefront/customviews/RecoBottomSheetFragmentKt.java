package net.one97.storefront.customviews;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0002\u001a\u00020\u0003*\u00020\u0004\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"NEGATIVE_INDEX", "", "isBillReminder", "", "Lnet/one97/storefront/modal/sfcommon/Item;", "storefront_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class RecoBottomSheetFragmentKt {
    public static final int NEGATIVE_INDEX = -1;

    public static final boolean isBillReminder(Item item) {
        Intrinsics.checkNotNullParameter(item, "<this>");
        return StringsKt.equals("mobile-prepaid", item.getUrlType(), true) || StringsKt.equals("mobile-postpaid", item.getUrlType(), true);
    }
}
