package net.one97.storefront.view.adapter;

import android.os.Bundle;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.one97.storefront.databinding.ItemSmartStatus4xnBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.DataBindingUtils;
import net.one97.storefront.utils.ItemViewHolderFactory;
import net.one97.storefront.utils.LevelUpUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.view.viewholder.OnItemClickListener;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.view.viewholder.SmartStatus4xnItemsVH;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001<BA\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u000e\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020 J\u0018\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020 H\u0016J\u0010\u00101\u001a\u00020%2\u0006\u00102\u001a\u000203H\u0002J\u0010\u00104\u001a\u00020%2\u0006\u00102\u001a\u000203H\u0002J\u0010\u00105\u001a\u00020%2\u0006\u00102\u001a\u000203H\u0002J\b\u00106\u001a\u00020 H\u0016J-\u00107\u001a\u00020%2\u0006\u0010\u0002\u001a\u00020\u00032\u000e\u00108\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\u00109\u001a\u0004\u0018\u00010:¢\u0006\u0002\u0010;R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u000e\u0010\u001f\u001a\u00020 X\u0082D¢\u0006\u0002\n\u0000R\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060\"¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0016R\u001a\u0010,\u001a\u00020 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u0006="}, d2 = {"Lnet/one97/storefront/view/adapter/SmartStatus4xnAdapter;", "Lnet/one97/storefront/view/adapter/SFItemRVAdapter;", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "itemList", "", "Lnet/one97/storefront/modal/sfcommon/Item;", "igaHandlerListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "itemClickListener", "Lnet/one97/storefront/view/viewholder/OnItemClickListener;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "<init>", "(Lnet/one97/storefront/modal/sfcommon/View;Ljava/util/List;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;Lnet/one97/storefront/view/viewholder/OnItemClickListener;Landroidx/recyclerview/widget/RecyclerView;)V", "getView", "()Lnet/one97/storefront/modal/sfcommon/View;", "setView", "(Lnet/one97/storefront/modal/sfcommon/View;)V", "getItemList", "()Ljava/util/List;", "getIgaHandlerListener", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "getItemClickListener", "()Lnet/one97/storefront/view/viewholder/OnItemClickListener;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "MAX_ITEMS_TO_BE_SHOWN", "", "mItems", "", "getMItems", "notifyItems", "", "newPos", "onCreateViewHolder", "Lnet/one97/storefront/view/viewholder/SFItemRVViewHolder;", "viewGroup", "Landroid/view/ViewGroup;", "type", "calculatedRVWidth", "getCalculatedRVWidth", "()I", "setCalculatedRVWidth", "(I)V", "resize", "binding", "Lnet/one97/storefront/databinding/ItemSmartStatus4xnBinding;", "getRVWidth", "updateItemLevelSize", "getItemCount", "setItems", "newItems", "id", "", "(Lnet/one97/storefront/modal/sfcommon/View;Ljava/util/List;Ljava/lang/Long;)V", "SmartStatusDiffCallback", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmartStatus4xnAdapter extends SFItemRVAdapter {
    public static final int $stable = 8;
    private final int MAX_ITEMS_TO_BE_SHOWN;
    private int calculatedRVWidth;
    private final CustomAction customAction;
    private final IGAHandlerListener igaHandlerListener;
    private final OnItemClickListener itemClickListener;
    private final List<Item> itemList;
    private final List<Item> mItems;
    private final RecyclerView recyclerView;
    private View view;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\f\b\u0017\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u001f\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0010J!\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0015\u0010\u0016R(\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR(\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001a\"\u0004\b\u001f\u0010\u001c¨\u0006 "}, d2 = {"Lnet/one97/storefront/view/adapter/SmartStatus4xnAdapter$SmartStatusDiffCallback;", "Landroidx/recyclerview/widget/JQAVH$AAnYcst;", "", "Lnet/one97/storefront/modal/sfcommon/Item;", "oldItemList", "newItemList", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "", "getOldListSize", "()I", "getNewListSize", "oldItemPosition", "newItemPosition", "", "areItemsTheSame", "(II)Z", "oldPosition", "newPosition", "areContentsTheSame", "", "getChangePayload", "(II)Ljava/lang/Object;", "oldList", "Ljava/util/List;", "getOldList", "()Ljava/util/List;", "setOldList", "(Ljava/util/List;)V", "newList", "getNewList", "setNewList", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static class SmartStatusDiffCallback extends androidx.recyclerview.widget.JQAVH.AAnYcst {
        public static final int $stable = 8;
        private List<? extends Item> newList;
        private List<? extends Item> oldList;

        public SmartStatusDiffCallback(List<? extends Item> oldItemList, List<? extends Item> newItemList) {
            Intrinsics.checkNotNullParameter(oldItemList, "oldItemList");
            Intrinsics.checkNotNullParameter(newItemList, "newItemList");
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(oldItemList);
            this.oldList = arrayList;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(newItemList);
            this.newList = arrayList2;
        }

        @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
        public boolean areContentsTheSame(int oldPosition, int newPosition) {
            Item item = (Item) CollectionsKt.getOrNull(this.oldList, oldPosition);
            Item item2 = (Item) CollectionsKt.getOrNull(this.newList, newPosition);
            Intrinsics.checkNotNull(item);
            Intrinsics.checkNotNull(item2);
            return SFUtils.areUIComponentSame(item, item2);
        }

        @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
        public boolean areItemsTheSame(int oldItemPosition, int newItemPosition) {
            Item item = (Item) CollectionsKt.getOrNull(this.oldList, oldItemPosition);
            Item item2 = (Item) CollectionsKt.getOrNull(this.newList, newItemPosition);
            StringsKt.equals$default(item != null ? item.getmId() : null, item2 != null ? item2.getmId() : null, false, 2, null);
            return StringsKt.equals$default(item != null ? item.getmId() : null, item2 != null ? item2.getmId() : null, false, 2, null);
        }

        @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
        public Object getChangePayload(int oldItemPosition, int newItemPosition) {
            Item item = (Item) CollectionsKt.getOrNull(this.oldList, oldItemPosition);
            Item item2 = (Item) CollectionsKt.getOrNull(this.newList, newItemPosition);
            Bundle bundle = new Bundle();
            Intrinsics.checkNotNull(item);
            Intrinsics.checkNotNull(item2);
            bundle.putBoolean(SFConstants.IS_GA_ONLY, SFUtils.areUIComponentSame(item, item2));
            return bundle;
        }

        public final List<Item> getNewList() {
            return this.newList;
        }

        @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
        public int getNewListSize() {
            return this.newList.size();
        }

        public final List<Item> getOldList() {
            return this.oldList;
        }

        @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
        public int getOldListSize() {
            return this.oldList.size();
        }

        public final void setNewList(List<? extends Item> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.newList = list;
        }

        public final void setOldList(List<? extends Item> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.oldList = list;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SmartStatus4xnAdapter(View view, List<? extends Item> itemList, IGAHandlerListener igaHandlerListener, CustomAction customAction, OnItemClickListener itemClickListener, RecyclerView recyclerView) {
        super(view, itemList, igaHandlerListener, view.getId(), customAction);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        Intrinsics.checkNotNullParameter(igaHandlerListener, "igaHandlerListener");
        Intrinsics.checkNotNullParameter(itemClickListener, "itemClickListener");
        this.view = view;
        this.itemList = itemList;
        this.igaHandlerListener = igaHandlerListener;
        this.customAction = customAction;
        this.itemClickListener = itemClickListener;
        this.recyclerView = recyclerView;
        this.MAX_ITEMS_TO_BE_SHOWN = 4;
        ArrayList arrayList = new ArrayList();
        this.mItems = arrayList;
        arrayList.addAll(itemList);
        this.calculatedRVWidth = -1;
    }

    private final void getRVWidth(final ItemSmartStatus4xnBinding binding) {
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.post(new Runnable() { // from class: net.one97.storefront.view.adapter.NUIvmoc
                @Override // java.lang.Runnable
                public final void run() {
                    SmartStatus4xnAdapter.getRVWidth$lambda$0(this.njNibPNp, binding);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void getRVWidth$lambda$0(SmartStatus4xnAdapter smartStatus4xnAdapter, ItemSmartStatus4xnBinding itemSmartStatus4xnBinding) {
        smartStatus4xnAdapter.calculatedRVWidth = smartStatus4xnAdapter.recyclerView.getWidth();
        smartStatus4xnAdapter.recyclerView.setItemAnimator(null);
        ViewGroup.LayoutParams layoutParams = smartStatus4xnAdapter.recyclerView.getLayoutParams();
        layoutParams.height = (int) (((double) smartStatus4xnAdapter.calculatedRVWidth) * 0.286d);
        smartStatus4xnAdapter.recyclerView.setLayoutParams(layoutParams);
        smartStatus4xnAdapter.updateItemLevelSize(itemSmartStatus4xnBinding);
    }

    private final void resize(ItemSmartStatus4xnBinding binding) {
        getRVWidth(binding);
    }

    private final void updateItemLevelSize(final ItemSmartStatus4xnBinding binding) {
        binding.ssItemContainer.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: net.one97.storefront.view.adapter.Gyx10a
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                SmartStatus4xnAdapter.updateItemLevelSize$lambda$7(this.njNibPNp, binding);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateItemLevelSize$lambda$7(SmartStatus4xnAdapter smartStatus4xnAdapter, ItemSmartStatus4xnBinding itemSmartStatus4xnBinding) {
        int i10 = smartStatus4xnAdapter.calculatedRVWidth / 4;
        if (i10 <= 0 || i10 <= 0) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = itemSmartStatus4xnBinding.ssItemContainer.getLayoutParams();
        layoutParams.width = i10;
        double d10 = i10;
        layoutParams.height = (int) (d10 / 0.99d);
        itemSmartStatus4xnBinding.ssItemContainer.setLayoutParams(layoutParams);
        int i11 = (int) (0.84d * d10);
        itemSmartStatus4xnBinding.guideline.setGuidelineBegin(i11);
        itemSmartStatus4xnBinding.rightGuidelineProgress.setGuidelineBegin((int) (0.74d * d10));
        int i12 = (int) (0.11d * d10);
        itemSmartStatus4xnBinding.leftGuidelineProgress.setGuidelineBegin(i12);
        SFBaseImageView sFBaseImageView = itemSmartStatus4xnBinding.activeItemImage;
        ViewGroup.LayoutParams layoutParams2 = sFBaseImageView.getLayoutParams();
        layoutParams2.width = i11;
        layoutParams2.height = (int) (((double) i11) / 0.83d);
        sFBaseImageView.setLayoutParams(layoutParams2);
        int i13 = (int) (0.63d * d10);
        SFBaseImageView sFBaseImageView2 = itemSmartStatus4xnBinding.inactiveItemImage;
        ViewGroup.LayoutParams layoutParams3 = sFBaseImageView2.getLayoutParams();
        layoutParams3.width = i13;
        layoutParams3.height = (int) (((double) i13) / 0.91d);
        sFBaseImageView2.setLayoutParams(layoutParams3);
        android.view.View view = itemSmartStatus4xnBinding.rightProgress;
        ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
        layoutParams4.width = (int) (0.27d * d10);
        layoutParams4.height = p497q7.LNd998w.osx7Pl0E(8);
        view.setLayoutParams(layoutParams4);
        android.view.View view2 = itemSmartStatus4xnBinding.leftProgress;
        ViewGroup.LayoutParams layoutParams5 = view2.getLayoutParams();
        layoutParams5.width = i12;
        layoutParams5.height = p497q7.LNd998w.osx7Pl0E(8);
        view2.setLayoutParams(layoutParams5);
        SFBaseImageView sFBaseImageView3 = itemSmartStatus4xnBinding.itemStepCompleted;
        ViewGroup.LayoutParams layoutParams6 = sFBaseImageView3.getLayoutParams();
        int i14 = (int) (d10 * 0.25d);
        layoutParams6.width = i14;
        layoutParams6.height = i14;
        sFBaseImageView3.setLayoutParams(layoutParams6);
        TextView textView = itemSmartStatus4xnBinding.itemStepRemaining;
        ViewGroup.LayoutParams layoutParams7 = textView.getLayoutParams();
        layoutParams7.height = i14;
        textView.setLayoutParams(layoutParams7);
    }

    public final int getCalculatedRVWidth() {
        return this.calculatedRVWidth;
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    public final IGAHandlerListener getIgaHandlerListener() {
        return this.igaHandlerListener;
    }

    public final OnItemClickListener getItemClickListener() {
        return this.itemClickListener;
    }

    @Override // net.one97.storefront.view.adapter.SFItemRVAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return RangesKt.coerceAtMost(this.MAX_ITEMS_TO_BE_SHOWN, this.mItems.size());
    }

    public final List<Item> getItemList() {
        return this.itemList;
    }

    public final List<Item> getMItems() {
        return this.mItems;
    }

    public final RecyclerView getRecyclerView() {
        return this.recyclerView;
    }

    public final View getView() {
        return this.view;
    }

    public final void notifyItems(int newPos) {
        if (newPos != -1) {
            LevelUpUtils levelUpUtils = LevelUpUtils.INSTANCE;
            int lastSelectedItemPosition = levelUpUtils.getLastSelectedItemPosition(this.view);
            if (lastSelectedItemPosition == newPos || lastSelectedItemPosition == -1) {
                if (lastSelectedItemPosition == -1) {
                    levelUpUtils.setCurrentItemPosition(this.view, newPos);
                }
            } else {
                notifyItemChanged(lastSelectedItemPosition);
                levelUpUtils.setCurrentItemPosition(this.view, newPos);
                notifyItemChanged(newPos);
            }
        }
    }

    public final void setCalculatedRVWidth(int i10) {
        this.calculatedRVWidth = i10;
    }

    public final void setItems(View view, List<? extends Item> newItems, Long id2) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (newItems != null) {
            LevelUpUtils.INSTANCE.print("setItems called inside aadpater");
            androidx.recyclerview.widget.JQAVH.N1vNRFSd n1vNRFSdAXYSYCVY = androidx.recyclerview.widget.JQAVH.aXYSYCVY(new SmartStatusDiffCallback(this.mItems, newItems));
            Intrinsics.checkNotNullExpressionValue(n1vNRFSdAXYSYCVY, "calculateDiff(...)");
            this.view = view;
            updateVariables(view, newItems, id2);
            this.mItems.clear();
            this.mItems.addAll(newItems);
            n1vNRFSdAXYSYCVY.zDWsfFRp(this);
        }
    }

    public final void setView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.view = view;
    }

    @Override // net.one97.storefront.view.adapter.SFItemRVAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public SFItemRVViewHolder onCreateViewHolder(ViewGroup viewGroup, int type) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Integer num = ItemViewHolderFactory.VIEW_TYPE_CHILD_HOLDER_MAP.get(ViewHolderFactory.TYPE_SMART_STATUS_4XN);
        Intrinsics.checkNotNull(num);
        ItemSmartStatus4xnBinding itemSmartStatus4xnBinding = (ItemSmartStatus4xnBinding) DataBindingUtils.getViewBinding(viewGroup, num.intValue());
        Intrinsics.checkNotNull(itemSmartStatus4xnBinding);
        resize(itemSmartStatus4xnBinding);
        return new SmartStatus4xnItemsVH(itemSmartStatus4xnBinding, this.igaHandlerListener, this.customAction, this.itemClickListener, getmView(), this.recyclerView);
    }
}
