package net.one97.storefront.view.adapter;

import android.os.Bundle;
import android.os.Parcelable;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.one97.storefront.R;
import net.one97.storefront.customviews.RecoBottomSheetFragment;
import net.one97.storefront.databinding.ItemAnimatedPillBinding;
import net.one97.storefront.databinding.ItemPillBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.DataBindingUtils;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFPreInflateLayoutManager;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.view.actions.SmartRemainderListener;
import net.one97.storefront.view.viewholder.AnimatedPillViewHolder;
import net.one97.storefront.view.viewholder.ChipFooterItemVH;
import net.one97.storefront.view.viewholder.SFBaseViewHolder;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.view.viewholder.SFReminderAdapter;
import net.one97.storefront.view.viewholder.SFReminderHelperKt;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class ChipViewAdapter extends DiffItemAdapter<SFItemRVViewHolder> implements RecoBottomSheetFragment.OnDismissActionListener, SFReminderAdapter {
    private final int ANIMATED_PILL;
    private final int SMART_SCROLL_TICKER;
    private final int SMART_SCROLL_TICKER_REMINDER;
    private final CustomAction customAction;
    private final IGAHandlerListener gaHandler;
    private boolean isSubView;
    private ArrayList<Item> itemList;
    private final HashMap<Integer, String> itemTypeRVViewTypeMap;
    private RecyclerView recyclerView;
    private Parcelable recyclerViewState;
    private SmartRemainderListener smartRemainderListener;
    private View view;

    public ChipViewAdapter(SmartRemainderListener smartRemainderListener, IGAHandlerListener iGAHandlerListener, CustomAction customAction, boolean z10) {
        super(new androidx.recyclerview.widget.JQAVH.XbU7b() { // from class: net.one97.storefront.view.adapter.ChipViewAdapter.2
            private String getItemId(Item item) {
                String itemType = item.getItemType();
                return itemType + item.getDataType() + (SFConstants.RECCO_TYPE.equalsIgnoreCase(itemType) ? item.getUniqueId() : item.getmId());
            }

            @Override // androidx.recyclerview.widget.JQAVH.XbU7b
            public boolean areContentsTheSame(Item item, Item item2) {
                return SFUtils.areItemsSame(item, item2);
            }

            @Override // androidx.recyclerview.widget.JQAVH.XbU7b
            public boolean areItemsTheSame(Item item, Item item2) {
                return getItemId(item).equalsIgnoreCase(getItemId(item2));
            }

            @Override // androidx.recyclerview.widget.JQAVH.XbU7b
            public Object getChangePayload(Item item, Item item2) {
                Bundle bundle = new Bundle();
                bundle.putBoolean(SFConstants.IS_GA_ONLY, SFUtils.areUIComponentSame(item, item2));
                return bundle;
            }
        });
        this.SMART_SCROLL_TICKER = p497q7.SFMiYa.BENEFICIARY_REQUEST_CODE;
        this.SMART_SCROLL_TICKER_REMINDER = 2013;
        this.ANIMATED_PILL = 2014;
        this.recyclerView = null;
        this.recyclerViewState = null;
        this.isSubView = false;
        this.itemList = new ArrayList<>();
        this.itemTypeRVViewTypeMap = new HashMap<Integer, String>() { // from class: net.one97.storefront.view.adapter.ChipViewAdapter.1
            {
                put(Integer.valueOf(p497q7.SFMiYa.BENEFICIARY_REQUEST_CODE), "smart-icon-scroll-ticker");
                put(2014, "smart-icon-scroll-ticker");
                put(2013, "smart-icon-scroll-ticker");
            }
        };
        if (smartRemainderListener != null) {
            setHelper(smartRemainderListener);
        }
        this.gaHandler = iGAHandlerListener;
        this.isSubView = z10;
        this.customAction = customAction;
    }

    private SFItemRVViewHolder getItemVH(ViewGroup viewGroup, int i10) {
        return i10 == 2014 ? new AnimatedPillViewHolder((ItemAnimatedPillBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.item_animated_pill), this.gaHandler, this.customAction, "smart-icon-scroll-ticker".equalsIgnoreCase(getView().getType()), this.isSubView, getView()) : new ChipFooterItemVH((ItemPillBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.item_pill), this.gaHandler, this.customAction, "smart-icon-scroll-ticker".equalsIgnoreCase(getView().getType()), this.isSubView, getView());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ SFBaseViewHolder lambda$onCreateViewHolder$0(ViewGroup viewGroup, int i10, androidx.databinding.VI3TfJlk vI3TfJlk) {
        return getItemVH(viewGroup, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateChipItems$1() {
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null || this.recyclerViewState == null) {
            return;
        }
        try {
            recyclerView.getLayoutManager().onRestoreInstanceState(this.recyclerViewState);
        } catch (NullPointerException e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    private void onItemClosed(int i10) {
        if (i10 < 0 || i10 >= this.itemList.size()) {
            return;
        }
        this.smartRemainderListener.updateAdapter(i10);
    }

    private void updateChipItems(View view, List<Item> list) {
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            try {
                this.recyclerViewState = recyclerView.getLayoutManager().onSaveInstanceState();
            } catch (NullPointerException e10) {
                LogUtils.printStackTrace(e10);
            }
        }
        updateItems(list, view, new Runnable() { // from class: net.one97.storefront.view.adapter.MY3jR
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.lambda$updateChipItems$1();
            }
        });
    }

    @Override // net.one97.storefront.view.viewholder.SFReminderAdapter
    public List<Item> getAdapterItems() {
        return getItems();
    }

    @Override // net.one97.storefront.view.viewholder.SFReminderAdapter
    public SmartRemainderListener getHelper() {
        return this.smartRemainderListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return getItems().size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        Item item = getItems().get(i10);
        if (item == null) {
            return 2013;
        }
        int i11 = SFConstants.RECCO_TYPE.equalsIgnoreCase(item.getItemType()) ? p497q7.SFMiYa.BENEFICIARY_REQUEST_CODE : 2013;
        SFPreInflateLayoutManager.INSTANCE.logD("itemViewType for " + item.getParentViewItemViewType() + " is " + i11);
        if (SFUtils.shouldAnimateLeftSideItem(item)) {
            return 2014;
        }
        return i11;
    }

    @Override // net.one97.storefront.customviews.RecoBottomSheetFragment.OnDismissActionListener
    public void onActionPressed(int i10) {
        onItemClosed(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        this.recyclerView = recyclerView;
        super.onAttachedToRecyclerView(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        this.recyclerView = null;
        super.onDetachedFromRecyclerView(recyclerView);
    }

    public boolean setData(View view, List<Item> list, Long l10) {
        this.itemList = (ArrayList) list;
        this.view = view;
        updateChipItems(view, list);
        return false;
    }

    @Override // net.one97.storefront.view.viewholder.SFReminderAdapter
    public void setHelper(SmartRemainderListener smartRemainderListener) {
        this.smartRemainderListener = smartRemainderListener;
    }

    public void setItems(List<Item> list, View view) {
        this.itemList = (ArrayList) list;
        this.view = view;
        updateChipItems(view, list);
    }

    @Override // net.one97.storefront.view.viewholder.SFReminderAdapter
    public void updateAdapterWithItems(List<? extends Item> list) {
        updateItems(list, getView(), null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.GMtmhHQ gMtmhHQ, int i10, List list) {
        onBindViewHolder((SFItemRVViewHolder) gMtmhHQ, i10, (List<Object>) list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public SFItemRVViewHolder onCreateViewHolder(final ViewGroup viewGroup, int i10) {
        ViewHolderFactory.triggerChildPreLayoutManager(viewGroup, i10, this.customAction, getView().getType(), new SFPreInflateLayoutManager.ItemVHListener() { // from class: net.one97.storefront.view.adapter.AAnYcst
            @Override // net.one97.storefront.utils.SFPreInflateLayoutManager.ItemVHListener
            public final SFBaseViewHolder getItemVH(int i11, androidx.databinding.VI3TfJlk vI3TfJlk) {
                return this.eszJ2B0a.lambda$onCreateViewHolder$0(viewGroup, i11, vI3TfJlk);
            }
        }, this.itemTypeRVViewTypeMap.get(Integer.valueOf(i10)));
        SFPreInflateLayoutManager.INSTANCE.logD("Creating child VH for 4xn footer");
        SFItemRVViewHolder itemVH = getItemVH(viewGroup, i10);
        SFReminderHelperKt.registerReminderVHFromLongPress(this, itemVH);
        return itemVH;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onViewAttachedToWindow(SFItemRVViewHolder sFItemRVViewHolder) {
        super.onViewAttachedToWindow((RecyclerView.GMtmhHQ) sFItemRVViewHolder);
        sFItemRVViewHolder.attachItem(getItems().get(sFItemRVViewHolder.getAdapterPosition()));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(SFItemRVViewHolder sFItemRVViewHolder, int i10) {
        Item item = getItems().get(i10);
        if (item == null) {
            return;
        }
        item.setGaData(getView().getGaData());
        if (this.isSubView) {
            item.setGparentPos(getView().getParentPos());
        }
        sFItemRVViewHolder.bindItem(item, i10);
    }

    public void onBindViewHolder(SFItemRVViewHolder sFItemRVViewHolder, int i10, List<Object> list) {
        if (!list.isEmpty() && (list.get(0) instanceof Bundle) && ((Bundle) list.get(0)).getBoolean(SFConstants.IS_GA_ONLY)) {
            Item item = getItems().get(i10);
            if (item == null) {
                return;
            }
            item.setGaData(getView().getGaData());
            if (this.isSubView) {
                item.setGparentPos(getView().getParentPos());
            }
            sFItemRVViewHolder.bindItem(item, i10);
            sFItemRVViewHolder.handleGAImpression(item, i10);
            return;
        }
        super.onBindViewHolder((RecyclerView.GMtmhHQ) sFItemRVViewHolder, i10, list);
    }
}
