package net.one97.paytm.searchv2.utils;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final int aXYSYCVY(Map map, int i10) {
        Object obj;
        Integer intOrNull;
        if (map == null || (obj = map.get("max_items")) == null) {
            return RangesKt.coerceAtLeast(i10, 0);
        }
        if (obj instanceof Number) {
            intOrNull = Integer.valueOf(((Number) obj).intValue());
        } else {
            intOrNull = obj instanceof String ? StringsKt.toIntOrNull((String) obj) : null;
        }
        if (intOrNull != null) {
            i10 = intOrNull.intValue();
        }
        return RangesKt.coerceAtLeast(i10, 0);
    }

    public final void eszJ2B0a(View view, int i10) {
        Intrinsics.checkNotNullParameter(view, "view");
        List<Item> items = view.getItems();
        if (items == null) {
            return;
        }
        int iCoerceAtLeast = RangesKt.coerceAtLeast(i10, 0);
        if (items.size() > iCoerceAtLeast) {
            view.setItems(new ArrayList(CollectionsKt.take(items, iCoerceAtLeast)));
        } else {
            view.setViewTab(null);
        }
    }
}
