package p156f2;

import com.paytm.android.chat.Bv3FS;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.client.internal.SfDiffCallback;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR extends SfDiffCallback {
    public static final int eszJ2B0a = SfDiffCallback.$stable;

    @Override // net.one97.storefront.client.internal.SfDiffCallback, androidx.recyclerview.widget.JQAVH.XbU7b
    public boolean areContentsTheSame(Object oldItem, Object newItem) {
        List listEmptyList;
        List listEmptyList2;
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        if (!(oldItem instanceof View) || !(newItem instanceof View)) {
            return false;
        }
        View view = (View) oldItem;
        List<Item> items = view.getItems();
        if (items == null || items.isEmpty()) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            List<Item> items2 = view.getItems();
            Intrinsics.checkNotNullExpressionValue(items2, "getItems(...)");
            listEmptyList = new ArrayList();
            for (Item item : items2) {
                String str = item != null ? item.getmImageUrl() : null;
                if (str != null) {
                    listEmptyList.add(str);
                }
            }
        }
        View view2 = (View) newItem;
        List<Item> items3 = view2.getItems();
        if (items3 == null || items3.isEmpty()) {
            listEmptyList2 = CollectionsKt.emptyList();
        } else {
            List<Item> items4 = view2.getItems();
            Intrinsics.checkNotNullExpressionValue(items4, "getItems(...)");
            listEmptyList2 = new ArrayList();
            for (Item item2 : items4) {
                String str2 = item2 != null ? item2.getmImageUrl() : null;
                if (str2 != null) {
                    listEmptyList2.add(str2);
                }
            }
        }
        return Bv3FS.uYRSwDm(listEmptyList, listEmptyList2);
    }

    @Override // net.one97.storefront.client.internal.SfDiffCallback, androidx.recyclerview.widget.JQAVH.XbU7b
    public boolean areItemsTheSame(Object oldItem, Object newItem) {
        Intrinsics.checkNotNullParameter(oldItem, "oldItem");
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        if ((oldItem instanceof View) && (newItem instanceof View)) {
            return Intrinsics.areEqual(((View) oldItem).getId(), ((View) newItem).getId());
        }
        return false;
    }
}
