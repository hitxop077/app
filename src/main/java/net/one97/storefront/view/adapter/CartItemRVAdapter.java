package net.one97.storefront.view.adapter;

import android.view.ViewGroup;
import java.util.List;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class CartItemRVAdapter extends SFItemRVAdapter {
    private List<Item> mCartItemList;
    private String mType;

    public CartItemRVAdapter(View view, List<Item> list, IGAHandlerListener iGAHandlerListener, Long l10, CustomAction customAction) {
        super(view, list, iGAHandlerListener, l10, customAction);
        this.mCartItemList = list;
        this.mType = view.getType();
    }

    @Override // net.one97.storefront.view.adapter.SFItemRVAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        List<Item> list = this.mCartItemList;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // net.one97.storefront.view.adapter.SFItemRVAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(SFItemRVViewHolder sFItemRVViewHolder, int i10) {
        if (sFItemRVViewHolder != null) {
            sFItemRVViewHolder.setGAData(getmGAData());
        }
        sFItemRVViewHolder.bindItem(this.mCartItemList.get(i10), i10);
    }

    @Override // net.one97.storefront.view.adapter.SFItemRVAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public SFItemRVViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return super.onCreateViewHolder(viewGroup, ViewHolderFactory.parseViewType(this.mType));
    }
}
