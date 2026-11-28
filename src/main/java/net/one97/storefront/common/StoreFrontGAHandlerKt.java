package net.one97.storefront.common;

import kotlin.Metadata;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0002H\u0002¨\u0006\u0003"}, d2 = {"getItemDetails", "", "Lnet/one97/storefront/modal/sfcommon/Item;", "storefront_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class StoreFrontGAHandlerKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String getItemDetails(Item item) {
        if (item == null) {
            return "Item is null";
        }
        return "[" + item.getmName() + "\t" + item.getmId() + "]";
    }
}
