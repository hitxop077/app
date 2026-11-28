package net.one97.storefront.view.adapter;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.client.SFRVHybridAdapter;
import net.one97.storefront.databinding.SfErrorLayoutBinding;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.DataBindingUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.utils.WidgetLayoutType;
import net.one97.storefront.view.viewholder.ErrorVH;
import net.one97.storefront.view.viewholder.SFBaseViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001%B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u001f\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010\u001f\u001a\u00020\u00062\u0016\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u001c0\u001bj\b\u0012\u0004\u0012\u00020\u001c`\u001d¢\u0006\u0004\b\u001f\u0010 R&\u0010!\u001a\u0012\u0012\u0004\u0012\u00020\u001c0\u001bj\b\u0012\u0004\u0012\u00020\u001c`\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010#\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lnet/one97/storefront/view/adapter/SFCategoryItemAdapter;", "Lnet/one97/storefront/client/SFRVHybridAdapter;", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "<init>", "()V", "holder", "", "bindViewHolderFromVertical", "(Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;)V", "", "getItemCount", "()I", "position", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;I)V", "getItemViewType", "(I)I", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "onAttachedToRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onDetachedFromRecyclerView", "Landroid/view/ViewGroup;", "parent", "viewType", "getViewHolderFromVertical", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "Ljava/util/ArrayList;", "Lnet/one97/storefront/modal/sfcommon/View;", "Lkotlin/collections/ArrayList;", "items", "updateList", "(Ljava/util/ArrayList;)V", "itemList", "Ljava/util/ArrayList;", "parentRV", "Landroidx/recyclerview/widget/RecyclerView;", "CategoryDiffCallback", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFCategoryItemAdapter extends SFRVHybridAdapter<RecyclerView.GMtmhHQ> {
    public static final int $stable = 8;
    private ArrayList<View> itemList;
    private RecyclerView parentRV;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0010R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0014R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014¨\u0006\u0015"}, d2 = {"Lnet/one97/storefront/view/adapter/SFCategoryItemAdapter$CategoryDiffCallback;", "Landroidx/recyclerview/widget/JQAVH$AAnYcst;", "", "Lnet/one97/storefront/modal/sfcommon/View;", "oldList", "newList", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "", "getOldListSize", "()I", "getNewListSize", "oldItemPosition", "newItemPosition", "", "areItemsTheSame", "(II)Z", "oldPosition", "newPosition", "areContentsTheSame", "Ljava/util/List;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class CategoryDiffCallback extends androidx.recyclerview.widget.JQAVH.AAnYcst {
        public static final int $stable = 8;
        private final List<View> newList;
        private final List<View> oldList;

        /* JADX WARN: Multi-variable type inference failed */
        public CategoryDiffCallback(List<? extends View> oldList, List<? extends View> newList) {
            Intrinsics.checkNotNullParameter(oldList, "oldList");
            Intrinsics.checkNotNullParameter(newList, "newList");
            this.oldList = oldList;
            this.newList = newList;
        }

        @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
        public boolean areContentsTheSame(int oldPosition, int newPosition) {
            if (this.oldList.size() > oldPosition && this.newList.size() > newPosition) {
                List<Item> list = this.oldList.get(oldPosition).mItems;
                if (list != null ? list.equals(this.newList.get(newPosition).mItems) : false) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
        public boolean areItemsTheSame(int oldItemPosition, int newItemPosition) {
            if (this.oldList.size() > oldItemPosition && this.newList.size() > newItemPosition) {
                Long id2 = this.oldList.get(oldItemPosition).getId();
                if (id2 != null ? id2.equals(this.newList.get(newItemPosition).getId()) : false) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
        public int getNewListSize() {
            return this.newList.size();
        }

        @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
        public int getOldListSize() {
            return this.oldList.size();
        }
    }

    public SFCategoryItemAdapter() {
        super(null, 1, null);
        this.itemList = new ArrayList<>();
    }

    @Override // net.one97.storefront.client.SFRVHybridAdapter
    public void bindViewHolderFromVertical(RecyclerView.GMtmhHQ holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    @Override // androidx.recyclerview.widget.Gyx10a, androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.itemList.size();
    }

    @Override // net.one97.storefront.client.SFRVHybridAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int position) {
        ArrayList<View> arrayList = this.itemList;
        WidgetLayoutType.Companion companion = WidgetLayoutType.INSTANCE;
        View view = arrayList.get(position);
        Intrinsics.checkNotNullExpressionValue(view, "get(...)");
        return companion.getLayoutTypeIndexfromName(view);
    }

    @Override // net.one97.storefront.client.SFRVHybridAdapter
    public RecyclerView.GMtmhHQ getViewHolderFromVertical(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        androidx.databinding.VI3TfJlk viewBinding = DataBindingUtils.getViewBinding(parent, R.layout.sf_error_layout);
        Intrinsics.checkNotNullExpressionValue(viewBinding, "getViewBinding(...)");
        return new ErrorVH((SfErrorLayoutBinding) viewBinding, getGaListener(), getCustomAction(), viewType == ViewHolderFactory.parseViewType(ViewHolderFactory.CUSTOM_ERROR_WIDGET));
    }

    @Override // net.one97.storefront.client.SFRVHybridAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.parentRV = recyclerView;
    }

    @Override // net.one97.storefront.client.SFRVHybridAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ArrayList<View> arrayList = this.itemList;
        if (position >= arrayList.size() || !(holder instanceof SFBaseViewHolder)) {
            return;
        }
        View view = arrayList.get(position);
        HashMap map = new HashMap();
        map.put(SFConstants.WIDGET_BIND_POSITION, Integer.valueOf(position));
        view.setGaData(map);
        ((SFBaseViewHolder) holder).bind(view, null);
    }

    @Override // net.one97.storefront.client.SFRVHybridAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        this.parentRV = null;
    }

    public final void updateList(ArrayList<View> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.itemList.clear();
        this.itemList.addAll(items);
        notifyDataSetChanged();
        RecyclerView recyclerView = this.parentRV;
        if (recyclerView != null) {
            recyclerView.scrollToPosition(0);
        }
    }
}
