package net.one97.storefront.view.adapter;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import net.one97.storefront.R;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.DataBindingUtils;
import net.one97.storefront.utils.ItemViewHolderFactory;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.view.viewholder.VerticalListItemVH;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class VerticalListAdapter extends RecyclerView.GU39Hcg {
    private final CustomAction customAction;
    private final IGAHandlerListener gaHandler;
    private boolean isRecentType;
    private final List<Item> items;
    private View mView;
    private int widgetType;

    public VerticalListAdapter(List<Item> list, View view, IGAHandlerListener iGAHandlerListener, CustomAction customAction, int i10, boolean z10) {
        this.items = list;
        this.gaHandler = iGAHandlerListener;
        this.customAction = customAction;
        this.widgetType = i10;
        this.isRecentType = z10;
    }

    private VerticalListItemVH getItemVH(androidx.databinding.VI3TfJlk vI3TfJlk) {
        return new VerticalListItemVH(vI3TfJlk, this.gaHandler, this.customAction, this.widgetType);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return this.items.size();
    }

    public void setItems(List<Item> list, View view) {
        this.mView = view;
        this.items.clear();
        List<Item> list2 = this.items;
        if (list == null) {
            list = new ArrayList<>();
        }
        list2.addAll(list);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.GMtmhHQ gMtmhHQ, int i10, List list) {
        onBindViewHolder((VerticalListItemVH) gMtmhHQ, i10, (List<Object>) list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public VerticalListItemVH onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return this.isRecentType ? new VerticalListItemVH(DataBindingUtils.getViewBinding(viewGroup, R.layout.layout_recent), this.gaHandler, this.customAction, this.widgetType) : getItemVH(DataBindingUtils.getViewBinding(viewGroup, ItemViewHolderFactory.VIEW_TYPE_CHILD_HOLDER_MAP.get(ViewHolderFactory.getViewType(this.widgetType)).intValue()));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onViewAttachedToWindow(VerticalListItemVH verticalListItemVH) {
        super.onViewAttachedToWindow((RecyclerView.GMtmhHQ) verticalListItemVH);
        verticalListItemVH.attachItem(this.items.get(verticalListItemVH.getAdapterPosition()));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(VerticalListItemVH verticalListItemVH, int i10) {
        verticalListItemVH.bindItem(this.mView, this.items.get(i10));
    }

    public void onBindViewHolder(VerticalListItemVH verticalListItemVH, int i10, List<Object> list) {
        super.onBindViewHolder((RecyclerView.GMtmhHQ) verticalListItemVH, i10, list);
        onViewAttachedToWindow(verticalListItemVH);
    }
}
