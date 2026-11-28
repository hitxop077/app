package net.one97.storefront.widgets.component.adapter;

import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import net.one97.storefront.R;
import net.one97.storefront.databinding.ItemFloatingNavMultiBinding;
import net.one97.storefront.databinding.ItemFloatingNavScanQrBindingImpl;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.DataBindingUtils;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.view.viewbindings.CommonViewBindings;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.viewholder.FabBaseVH;
import net.one97.storefront.widgets.component.viewholder.FabMultiItemScanQRVH;
import net.one97.storefront.widgets.component.viewholder.FabMultiItemVH;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class FloatingNavigationAdapter extends RecyclerView.GU39Hcg {
    private CustomAction customAction;
    private int itemSize;
    private final List<Item> items;
    private final IGAHandlerListener listener;
    private View mView;
    private android.view.View navView;
    private ImageView scanImageview;

    public FloatingNavigationAdapter(View view, IGAHandlerListener iGAHandlerListener, List<Item> list, CustomAction customAction, android.view.View view2) {
        this.mView = view;
        this.items = list;
        this.listener = iGAHandlerListener;
        this.itemSize = list.size();
        this.customAction = customAction;
        this.navView = view2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return Math.min(this.itemSize, 5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        View view;
        int iCeil = (int) Math.ceil(this.mView.mItems.size() / 2);
        if (!"v2".equalsIgnoreCase(this.mView.getStorefrontUiType()) || (view = this.mView) == null || view.getItems() == null) {
            return 0;
        }
        return ((this.mView.getItems().size() == 3 || this.mView.getItems().size() == 5) && i10 == iCeil && !TextUtils.isEmpty(this.items.get(i10).getUrlType()) && this.items.get(i10).getUrlType().equalsIgnoreCase(SFMiYa.URL_TYPE_HOMEPAGE_SCAN)) ? 1 : 0;
    }

    public void setScanImageView(ImageView imageView) {
        this.scanImageview = imageView;
    }

    public void updateItems(View view, List<Item> list) {
        this.mView = view;
        ArrayList arrayList = new ArrayList(list);
        this.items.clear();
        this.items.addAll(arrayList);
        this.itemSize = this.items.size();
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(FabBaseVH fabBaseVH, int i10) {
        LogUtils.d("FloatingNavigationAdapter", "bindviewholder" + i10);
        if (this.items.size() > i10) {
            fabBaseVH.bindItem(this.items.get(i10), this.mView);
        }
        if (fabBaseVH instanceof FabMultiItemScanQRVH) {
            String str = " button " + (i10 + 1) + " of " + this.items.size();
            CommonViewBindings.setAccessibilityItemContentDescription(fabBaseVH.itemView, this.items.get(i10), fabBaseVH.itemView.getContext().getString(R.string.scan_any_qr) + str, str);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public FabBaseVH onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return i10 == 1 ? new FabMultiItemScanQRVH((ItemFloatingNavScanQrBindingImpl) DataBindingUtils.getViewBinding(viewGroup, R.layout.item_floating_nav_scan_qr), this.listener, this.customAction, this.scanImageview, this.navView) : new FabMultiItemVH((ItemFloatingNavMultiBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.item_floating_nav_multi), this.listener, this.customAction, this.navView);
    }
}
