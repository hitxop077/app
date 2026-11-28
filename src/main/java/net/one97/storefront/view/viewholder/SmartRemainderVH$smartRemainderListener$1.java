package net.one97.storefront.view.viewholder;

import java.util.ArrayList;
import java.util.function.Predicate;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.RecoUtils;
import net.one97.storefront.utils.RecoUtilsKt;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.view.actions.SmartRemainderListener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/one97/storefront/view/viewholder/SmartRemainderVH$smartRemainderListener$1", "Lnet/one97/storefront/view/actions/SmartRemainderListener;", "updateAdapter", "", "pos", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmartRemainderVH$smartRemainderListener$1 implements SmartRemainderListener {
    final /* synthetic */ SmartRemainderVH this$0;

    public SmartRemainderVH$smartRemainderListener$1(SmartRemainderVH smartRemainderVH) {
        this.this$0 = smartRemainderVH;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean updateAdapter$lambda$3$lambda$0(Item item, Item item2) {
        Intrinsics.checkNotNullParameter(item2, "item");
        return Intrinsics.areEqual(RecoUtilsKt.uniqueId(item2), RecoUtilsKt.uniqueId(item));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean updateAdapter$lambda$3$lambda$1(Function1 function1, Object obj) {
        return ((Boolean) function1.invoke(obj)).booleanValue();
    }

    @Override // net.one97.storefront.view.actions.SmartRemainderListener
    public void updateAdapter(int pos) {
        ArrayList<Item> filteredList = this.this$0.getFilteredList();
        if (filteredList != null) {
            final SmartRemainderVH smartRemainderVH = this.this$0;
            if (filteredList.size() > pos) {
                Item item = filteredList.get(pos);
                Intrinsics.checkNotNullExpressionValue(item, "get(...)");
                final Item item2 = item;
                final Function1 function1 = new Function1() { // from class: net.one97.storefront.view.viewholder.ZT9LCB5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(SmartRemainderVH$smartRemainderListener$1.updateAdapter$lambda$3$lambda$0(item2, (Item) obj));
                    }
                };
                filteredList.removeIf(new Predicate() { // from class: net.one97.storefront.view.viewholder.LDeUE
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        return SmartRemainderVH$smartRemainderListener$1.updateAdapter$lambda$3$lambda$1(function1, obj);
                    }
                });
                smartRemainderVH.postRefreshReminderEventFlux(item2);
                smartRemainderVH.closeCountText(filteredList.size());
                if (ViewHolderFactory.parseViewType(ViewHolderFactory.TYPE_SCROLL_REMINDER) == smartRemainderVH.type) {
                    smartRemainderVH.scrollIndicatorCurrentPage = pos > 0 ? pos - 1 : 0;
                    final int size = RecoUtils.Companion.getFilterItemListInternal$default(RecoUtils.INSTANCE, filteredList, false, 2, null).size();
                    if (smartRemainderVH.scrollIndicatorCurrentPage >= size && size > 0) {
                        smartRemainderVH.scrollIndicatorCurrentPage = size - 1;
                    }
                    smartRemainderVH.binding.accExpandGroup4x.post(new Runnable() { // from class: net.one97.storefront.view.viewholder.AX5tPR
                        @Override // java.lang.Runnable
                        public final void run() {
                            SmartRemainderVH.access$setupScrollIndicatorWithCount(smartRemainderVH, size);
                        }
                    });
                }
            }
        }
    }
}
