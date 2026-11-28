package net.one97.storefront.view.adapter;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import net.one97.storefront.R;
import net.one97.storefront.databinding.Card2xnItemBinding;
import net.one97.storefront.databinding.ItemSmartGrpGridBinding;
import net.one97.storefront.databinding.NewItemSmartGrpGridBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.DataBindingUtils;
import net.one97.storefront.utils.ItemViewHolderFactory;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFPreInflateLayoutManager;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.viewholder.NewSmartGroupItemVH;
import net.one97.storefront.view.viewholder.SFBaseViewHolder;
import net.one97.storefront.view.viewholder.SmartGroupItemVH;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class SmartGroupGridAdapter extends DiffItemAdapter<SmartGroupItemVH> {
    private final CustomAction customAction;
    private final IGAHandlerListener gaHandler;
    private final GradientState gradientState;
    private Boolean lastGradientPresent;
    private int widgetType;

    /* JADX INFO: compiled from: Obfuscated */
    public static class GradientState {
        volatile boolean changed = false;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class GridDiffCallback extends androidx.recyclerview.widget.JQAVH.XbU7b {
        private final GradientState gradientState;

        public GridDiffCallback(GradientState gradientState) {
            this.gradientState = gradientState;
        }

        private boolean areRowsHeightSame(Item item, Item item2) {
            return item.getTagRequired(item.getListPosition()) == item2.getTagRequired(item2.getListPosition());
        }

        @Override // androidx.recyclerview.widget.JQAVH.XbU7b
        public boolean areContentsTheSame(Item item, Item item2) {
            return !this.gradientState.changed && DiffItemAdapter.INSTANCE.getDIFF_CALLBACK().areContentsTheSame(item, item2) && areRowsHeightSame(item, item2);
        }

        @Override // androidx.recyclerview.widget.JQAVH.XbU7b
        public boolean areItemsTheSame(Item item, Item item2) {
            return DiffItemAdapter.INSTANCE.getDIFF_CALLBACK().areItemsTheSame(item, item2);
        }

        @Override // androidx.recyclerview.widget.JQAVH.XbU7b
        public Object getChangePayload(Item item, Item item2) {
            Object changePayload = DiffItemAdapter.INSTANCE.getDIFF_CALLBACK().getChangePayload(item, item2);
            Bundle bundle = changePayload instanceof Bundle ? (Bundle) changePayload : new Bundle();
            bundle.putBoolean(SFConstants.IS_GA_ONLY, bundle.getBoolean(SFConstants.IS_GA_ONLY) && areRowsHeightSame(item, item2));
            if (this.gradientState.changed) {
                bundle.putBoolean(SFConstants.IS_GRADIENT_CHANGED, true);
            }
            return bundle;
        }
    }

    public SmartGroupGridAdapter(List<Item> list, View view, IGAHandlerListener iGAHandlerListener, CustomAction customAction, int i10) {
        this(list, view, iGAHandlerListener, customAction, i10, new GradientState());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: getItemVH, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public SmartGroupItemVH lambda$onCreateViewHolder$2(androidx.databinding.VI3TfJlk vI3TfJlk, int i10, int i11) {
        androidx.databinding.VI3TfJlk vI3TfJlk2;
        SmartGroupItemVH newSmartGroupItemVH;
        if (!"v2".equals(SFUtils.getStorefrontUIType(this.customAction))) {
            return ((vI3TfJlk instanceof NewItemSmartGrpGridBinding) || (vI3TfJlk instanceof Card2xnItemBinding)) ? new NewSmartGroupItemVH(vI3TfJlk, this.gaHandler, this.customAction, i10, i11) : new SmartGroupItemVH(vI3TfJlk, this.gaHandler, this.customAction, i10);
        }
        if ((vI3TfJlk instanceof NewItemSmartGrpGridBinding) || (vI3TfJlk instanceof Card2xnItemBinding)) {
            vI3TfJlk2 = vI3TfJlk;
            newSmartGroupItemVH = new NewSmartGroupItemVH(vI3TfJlk2, this.gaHandler, this.customAction, i10, i11);
        } else {
            WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
            LinearLayout linearLayout = ((ItemSmartGrpGridBinding) vI3TfJlk).accClParent;
            Resources resources = vI3TfJlk.getRoot().getContext().getResources();
            int i12 = R.dimen.smart_4xn_item_vertical_margin_v2;
            widgetUtil.setWidgetContainerMargin(linearLayout, -1.0f, resources.getDimension(i12), -1.0f, vI3TfJlk.getRoot().getContext().getResources().getDimension(i12));
            newSmartGroupItemVH = new SmartGroupItemVH(vI3TfJlk, this.gaHandler, this.customAction, i10);
            vI3TfJlk2 = vI3TfJlk;
        }
        handleInteraction(vI3TfJlk2);
        return newSmartGroupItemVH;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setItems$3() {
        this.gradientState.changed = false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return getItems().size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public long getItemId(int i10) {
        Long lValueOf;
        try {
            lValueOf = Long.valueOf(Long.parseLong(getItems().get(i10).getmId()));
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
            lValueOf = null;
        }
        return lValueOf != null ? lValueOf.longValue() : super.getItemId(i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        if (getView() == null || !ViewHolderFactory.LAYOUT_SMART_CARD_4XN.equals(getView().getType())) {
            return ViewHolderFactory.parseViewType(getItems().get(i10).getParentType());
        }
        Item item = getItems().get(i10);
        SFUtils sFUtils = SFUtils.INSTANCE;
        if (sFUtils.getSpanFromStateMap(item) == null || !(sFUtils.getSpanFromStateMap(item) instanceof Integer)) {
            return SFConstants.ITEM_BG_SMART_4XN;
        }
        int iIntValue = ((Integer) sFUtils.getSpanFromStateMap(item)).intValue();
        if (iIntValue == 4) {
            return SFConstants.ITEM_BG_SMART_3XN;
        }
        if (iIntValue != 6) {
            return iIntValue != 12 ? SFConstants.ITEM_BG_SMART_4XN : SFConstants.ITEM_BG_SMART_1XN;
        }
        return SFConstants.ITEM_BG_SMART_2XN;
    }

    public void setItems(List<Item> list, View view) {
        if (list == null || list.size() <= 0) {
            return;
        }
        boolean zIsBgGradientPresent = WidgetUtil.INSTANCE.isBgGradientPresent(view);
        GradientState gradientState = this.gradientState;
        Boolean bool = this.lastGradientPresent;
        gradientState.changed = (bool == null || bool.booleanValue() == zIsBgGradientPresent) ? false : true;
        this.lastGradientPresent = Boolean.valueOf(zIsBgGradientPresent);
        updateItems(list, view, new Runnable() { // from class: net.one97.storefront.view.adapter.HicDZW
            @Override // java.lang.Runnable
            public final void run() {
                this.njNibPNp.lambda$setItems$3();
            }
        });
    }

    private SmartGroupGridAdapter(List<Item> list, View view, IGAHandlerListener iGAHandlerListener, CustomAction customAction, int i10, GradientState gradientState) {
        super(new GridDiffCallback(gradientState));
        this.lastGradientPresent = null;
        this.gradientState = gradientState;
        this.gaHandler = iGAHandlerListener;
        this.customAction = customAction;
        this.widgetType = i10;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.GMtmhHQ gMtmhHQ, int i10, List list) {
        onBindViewHolder((SmartGroupItemVH) gMtmhHQ, i10, (List<Object>) list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public SmartGroupItemVH onCreateViewHolder(ViewGroup viewGroup, final int i10) {
        String str = ItemViewHolderFactory.ITEM_VIEW_TYPE_RECO;
        if (i10 == 777 || i10 == 778) {
            ViewHolderFactory.triggerChildPreLayoutManager(viewGroup, this.widgetType, this.customAction, ViewHolderFactory.LAYOUT_SMART_CARD_4XN, new SFPreInflateLayoutManager.ItemVHListener() { // from class: net.one97.storefront.view.adapter.JQAVH
                @Override // net.one97.storefront.utils.SFPreInflateLayoutManager.ItemVHListener
                public final SFBaseViewHolder getItemVH(int i11, androidx.databinding.VI3TfJlk vI3TfJlk) {
                    return this.eszJ2B0a.lambda$onCreateViewHolder$0(i10, i11, vI3TfJlk);
                }
            });
            SFPreInflateLayoutManager.INSTANCE.logD("Creating child VH for NEW 4xn or 3xn");
            return lambda$onCreateViewHolder$2(DataBindingUtils.getViewBinding(viewGroup, R.layout.new_item_smart_grp_grid), this.widgetType, i10);
        }
        if (i10 == 779 || i10 == 780) {
            ViewHolderFactory.triggerChildPreLayoutManager(viewGroup, this.widgetType, this.customAction, ViewHolderFactory.LAYOUT_SMART_CARD_4XN, new SFPreInflateLayoutManager.ItemVHListener() { // from class: net.one97.storefront.view.adapter.Lx1jI
                @Override // net.one97.storefront.utils.SFPreInflateLayoutManager.ItemVHListener
                public final SFBaseViewHolder getItemVH(int i11, androidx.databinding.VI3TfJlk vI3TfJlk) {
                    return this.eszJ2B0a.lambda$onCreateViewHolder$1(i10, i11, vI3TfJlk);
                }
            });
            SFPreInflateLayoutManager.INSTANCE.logD("Creating child VH for NEW 2xn or 1xn");
            return lambda$onCreateViewHolder$2(DataBindingUtils.getViewBinding(viewGroup, R.layout.card_2xn_item), this.widgetType, i10);
        }
        ViewHolderFactory.triggerChildPreLayoutManager(viewGroup, this.widgetType, this.customAction, ViewHolderFactory.LAYOUT_SMART_ICON_GROUP_GRID_4XN, new SFPreInflateLayoutManager.ItemVHListener() { // from class: net.one97.storefront.view.adapter.Bv3FS
            @Override // net.one97.storefront.utils.SFPreInflateLayoutManager.ItemVHListener
            public final SFBaseViewHolder getItemVH(int i11, androidx.databinding.VI3TfJlk vI3TfJlk) {
                return this.eszJ2B0a.lambda$onCreateViewHolder$2(i10, i11, vI3TfJlk);
            }
        });
        SFPreInflateLayoutManager.INSTANCE.logD("Creating child VH for OLD 4xn");
        return lambda$onCreateViewHolder$2(DataBindingUtils.getViewBinding(viewGroup, R.layout.item_smart_grp_grid), this.widgetType, i10);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onViewAttachedToWindow(SmartGroupItemVH smartGroupItemVH) {
        super.onViewAttachedToWindow((RecyclerView.GMtmhHQ) smartGroupItemVH);
        smartGroupItemVH.attachItem();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onViewDetachedFromWindow(SmartGroupItemVH smartGroupItemVH) {
        super.onViewDetachedFromWindow((RecyclerView.GMtmhHQ) smartGroupItemVH);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(SmartGroupItemVH smartGroupItemVH, int i10) {
        smartGroupItemVH.bindItem(getItems().get(i10), getView(), i10);
    }

    public void onBindViewHolder(SmartGroupItemVH smartGroupItemVH, int i10, List<Object> list) {
        if (!list.isEmpty() && (list.get(0) instanceof Bundle)) {
            Bundle bundle = (Bundle) list.get(0);
            boolean z10 = bundle.getBoolean(SFConstants.IS_GRADIENT_CHANGED);
            boolean z11 = bundle.getBoolean(SFConstants.IS_GA_ONLY);
            if (z10 && z11) {
                smartGroupItemVH.applyTitleColor(getView());
                return;
            }
            if (z10) {
                super.onBindViewHolder((RecyclerView.GMtmhHQ) smartGroupItemVH, i10, list);
                return;
            } else if (z11) {
                smartGroupItemVH.reBind(getItems().get(i10), getView(), i10);
                return;
            } else {
                super.onBindViewHolder((RecyclerView.GMtmhHQ) smartGroupItemVH, i10, list);
                return;
            }
        }
        super.onBindViewHolder((RecyclerView.GMtmhHQ) smartGroupItemVH, i10, list);
    }

    private void handleInteraction(androidx.databinding.VI3TfJlk vI3TfJlk) {
    }
}
