package net.one97.storefront.view.viewholder;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, d2 = {"registerReminderVHFromLongPress", "", "Lnet/one97/storefront/view/viewholder/SFReminderAdapter;", "itemVH", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "storefront_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class SFReminderHelperKt {
    public static final void registerReminderVHFromLongPress(SFReminderAdapter sFReminderAdapter, ClickableRVChildViewHolder itemVH) {
        Intrinsics.checkNotNullParameter(sFReminderAdapter, "<this>");
        Intrinsics.checkNotNullParameter(itemVH, "itemVH");
        SFReminderHelper.INSTANCE.registerReminderItemVH(itemVH, sFReminderAdapter);
    }
}
