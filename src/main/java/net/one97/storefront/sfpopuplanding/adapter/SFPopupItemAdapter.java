package net.one97.storefront.sfpopuplanding.adapter;

import java.util.List;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.view.adapter.SmartGroupGridAdapter;
import net.one97.storefront.view.viewholder.SmartGroupItemVH;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class SFPopupItemAdapter extends SmartGroupGridAdapter {
    private List<Item> items;

    public SFPopupItemAdapter(List<Item> list, View view, IGAHandlerListener iGAHandlerListener, CustomAction customAction, int i10) {
        super(list, view, iGAHandlerListener, customAction, i10);
        this.items = list;
    }

    @Override // net.one97.storefront.view.adapter.SmartGroupGridAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(SmartGroupItemVH smartGroupItemVH, int i10) {
        super.onBindViewHolder(smartGroupItemVH, i10);
        smartGroupItemVH.makeTitle2LineAndTopMargin();
        smartGroupItemVH.makeIcon32By32();
    }
}
