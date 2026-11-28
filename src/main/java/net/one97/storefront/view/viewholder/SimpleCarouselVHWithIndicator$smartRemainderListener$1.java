package net.one97.storefront.view.viewholder;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.view.actions.SmartRemainderListener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"net/one97/storefront/view/viewholder/SimpleCarouselVHWithIndicator$smartRemainderListener$1", "Lnet/one97/storefront/view/actions/SmartRemainderListener;", "updateAdapter", "", "pos", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SimpleCarouselVHWithIndicator$smartRemainderListener$1 implements SmartRemainderListener {
    final /* synthetic */ SimpleCarouselVHWithIndicator this$0;

    public SimpleCarouselVHWithIndicator$smartRemainderListener$1(SimpleCarouselVHWithIndicator simpleCarouselVHWithIndicator) {
        this.this$0 = simpleCarouselVHWithIndicator;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateAdapter$lambda$1$lambda$0(SimpleCarouselVHWithIndicator simpleCarouselVHWithIndicator, View view) {
        RecyclerView recyclerView = simpleCarouselVHWithIndicator.recyclerView;
        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
        simpleCarouselVHWithIndicator.computeIndicator(recyclerView, view);
    }

    @Override // net.one97.storefront.view.actions.SmartRemainderListener
    public void updateAdapter(int pos) {
        ArrayList<Item> reminderItemList = this.this$0.getReminderItemList();
        if (reminderItemList == null || reminderItemList.size() <= pos) {
            return;
        }
        Item item = reminderItemList.get(pos);
        Iterator<Item> it2 = reminderItemList.iterator();
        while (it2.hasNext()) {
            if (Intrinsics.areEqual(it2.next().getUniqueId(), item.getUniqueId())) {
                it2.remove();
                break;
            }
        }
        this.this$0.postRefreshReminderEventflux(item);
        if (this.this$0.getReminderItemList().isEmpty()) {
            this.this$0.hideFooterSubView();
            final View view = this.this$0.currentView;
            if (view != null) {
                final SimpleCarouselVHWithIndicator simpleCarouselVHWithIndicator = this.this$0;
                simpleCarouselVHWithIndicator.recyclerView.post(new Runnable() { // from class: net.one97.storefront.view.viewholder.XlD7V
                    @Override // java.lang.Runnable
                    public final void run() {
                        SimpleCarouselVHWithIndicator$smartRemainderListener$1.updateAdapter$lambda$1$lambda$0(simpleCarouselVHWithIndicator, view);
                    }
                });
            }
        }
    }
}
