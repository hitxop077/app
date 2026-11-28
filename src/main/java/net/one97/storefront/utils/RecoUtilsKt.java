package net.one97.storefront.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"uniqueId", "", "Lnet/one97/storefront/modal/sfcommon/Item;", "storefront_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class RecoUtilsKt {
    public static final String uniqueId(Item item) {
        String label;
        Intrinsics.checkNotNullParameter(item, "<this>");
        String label2 = (item.getCta() == null || (label = item.getCta().getLabel()) == null || label.length() == 0) ? "" : item.getCta().getLabel();
        String str = item.getmTitle();
        String str2 = (str == null || str.length() == 0) ? "" : item.getmTitle();
        String uniqueId = item.getUniqueId();
        String uniqueId2 = (uniqueId == null || uniqueId.length() == 0) ? "" : item.getUniqueId();
        Object statusCode = item.getStatusCode() != null ? item.getStatusCode() : "";
        return item.getmId() + str2 + label2 + uniqueId2 + statusCode;
    }
}
