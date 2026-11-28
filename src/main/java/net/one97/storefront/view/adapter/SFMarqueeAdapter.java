package net.one97.storefront.view.adapter;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.paytm.sprint.sdk.debug.StateTabSnapshotBuilder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.storefront.databinding.ItemMarqueeBinding;
import net.one97.storefront.databinding.ItemMarqueeSeparatorBinding;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.view.viewholder.SFMarqueeItemVH;
import net.one97.storefront.view.viewholder.SFMarqueeSeparatorVH;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0016\b\u0007\u0018\u0000 ?2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005?@ABCB+\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ+\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u000bH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ+\u0010\u001e\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u001e\u0010\nJ\u001b\u0010\u001f\u001a\u00020\u001a2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020\u000e¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0013H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b&\u0010\u0016J\u001f\u0010*\u001a\u00020\u00022\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\u0013H\u0016¢\u0006\u0004\b*\u0010+J\u001f\u0010,\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b,\u0010-J-\u0010,\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180.H\u0016¢\u0006\u0004\b,\u0010\u001cJ\r\u0010/\u001a\u00020\u0013¢\u0006\u0004\b/\u0010%R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0004\u00100R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u00101R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u00102R\u001c\u00103\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u001c\u00105\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00104R\u0016\u00106\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R*\u00109\u001a\u00020\u000e2\u0006\u00108\u001a\u00020\u000e8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b9\u00107\u001a\u0004\b:\u0010;\"\u0004\b<\u0010#R\u0011\u0010>\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b=\u0010%¨\u0006D"}, d2 = {"Lnet/one97/storefront/view/adapter/SFMarqueeAdapter;", "Landroidx/recyclerview/widget/RecyclerView$GU39Hcg;", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "Lnet/one97/storefront/modal/sfcommon/View;", "parentView", "", "titleTextColor", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "<init>", "(Lnet/one97/storefront/modal/sfcommon/View;Ljava/lang/String;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "", "Lnet/one97/storefront/modal/sfcommon/Item;", "items", "", "trailingSeparator", "Lnet/one97/storefront/view/adapter/SFMarqueeAdapter$MarqueeListItem;", "buildDisplayList", "(Ljava/util/List;Z)Ljava/util/List;", "", "position", "effectiveIndex", "(I)I", "holder", "", "payloads", "", "bindAt", "(Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;ILjava/util/List;)V", SFConstants.VIEW, "setBinding", "submitList", "(Ljava/util/List;)V", "addTrailing", "setTrailingSeparator", "(Z)V", "getItemCount", "()I", "getItemViewType", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;I)V", "", "getOriginalItemCount", "Lnet/one97/storefront/modal/sfcommon/View;", "Ljava/lang/String;", "Lnet/one97/storefront/widgets/callback/CustomAction;", "displayList", "Ljava/util/List;", "lastSubmittedItems", "hasTrailingSeparator", "Z", "value", "useInfiniteScroll", "getUseInfiniteScroll", "()Z", "setUseInfiniteScroll", "getSingleSetSize", "singleSetSize", "Companion", "MarqueeListItem", "MarqueeDiffCallback", "ItemViewHolder", "SeparatorViewHolder", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFMarqueeAdapter extends RecyclerView.GU39Hcg {
    private static final String TAG = "SFMarqueeAdapter";
    public static final int VIEW_TYPE_ITEM = 0;
    public static final int VIEW_TYPE_SEPARATOR = 1;
    private CustomAction customAction;
    private List<? extends MarqueeListItem> displayList;
    private boolean hasTrailingSeparator;
    private List<? extends Item> lastSubmittedItems;
    private View parentView;
    private String titleTextColor;
    private boolean useInfiniteScroll;
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R$\u0010\u0014\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0010\"\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lnet/one97/storefront/view/adapter/SFMarqueeAdapter$ItemViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "Lnet/one97/storefront/databinding/ItemMarqueeBinding;", "binding", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "<init>", "(Lnet/one97/storefront/databinding/ItemMarqueeBinding;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "Lnet/one97/storefront/modal/sfcommon/Item;", TooltipItemAddressModel.TYPE_ITEM, "", "colorHex", "", "bind", "(Lnet/one97/storefront/modal/sfcommon/Item;Ljava/lang/String;)V", "getItemID", "()Ljava/lang/String;", "Lnet/one97/storefront/view/viewholder/SFMarqueeItemVH;", "delegate", "Lnet/one97/storefront/view/viewholder/SFMarqueeItemVH;", "itemId", "Ljava/lang/String;", "getItemId", "setItemId", "(Ljava/lang/String;)V", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class ItemViewHolder extends RecyclerView.GMtmhHQ {
        public static final int $stable = 8;
        private final SFMarqueeItemVH delegate;
        private String itemId;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ItemViewHolder(ItemMarqueeBinding binding, CustomAction customAction) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.delegate = new SFMarqueeItemVH(binding, customAction);
        }

        public final void bind(Item item, String colorHex) {
            this.itemId = item != null ? item.getmId() : null;
            this.delegate.bind(item, colorHex);
        }

        /* JADX INFO: renamed from: getItemID, reason: from getter */
        public final String getItemId() {
            return this.itemId;
        }

        public final String getItemId() {
            return this.itemId;
        }

        public final void setItemId(String str) {
            this.itemId = str;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u00020\u000b2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\n\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0015J!\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001aR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001a¨\u0006\u001b"}, d2 = {"Lnet/one97/storefront/view/adapter/SFMarqueeAdapter$MarqueeDiffCallback;", "Landroidx/recyclerview/widget/JQAVH$AAnYcst;", "", "Lnet/one97/storefront/view/adapter/SFMarqueeAdapter$MarqueeListItem;", "oldList", "newList", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "Lnet/one97/storefront/modal/sfcommon/View;", "oldView", "newView", "", "areSeparatorContentsSame", "(Lnet/one97/storefront/modal/sfcommon/View;Lnet/one97/storefront/modal/sfcommon/View;)Z", "", "getOldListSize", "()I", "getNewListSize", "oldItemPosition", "newItemPosition", "areItemsTheSame", "(II)Z", "areContentsTheSame", "", "getChangePayload", "(II)Ljava/lang/Object;", "Ljava/util/List;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class MarqueeDiffCallback extends androidx.recyclerview.widget.JQAVH.AAnYcst {
        private final List<MarqueeListItem> newList;
        private final List<MarqueeListItem> oldList;

        /* JADX WARN: Multi-variable type inference failed */
        public MarqueeDiffCallback(List<? extends MarqueeListItem> oldList, List<? extends MarqueeListItem> newList) {
            Intrinsics.checkNotNullParameter(oldList, "oldList");
            Intrinsics.checkNotNullParameter(newList, "newList");
            this.oldList = oldList;
            this.newList = newList;
        }

        private final boolean areSeparatorContentsSame(View oldView, View newView) {
            if (oldView == newView) {
                return true;
            }
            if (oldView == null || newView == null) {
                return Intrinsics.areEqual(oldView, newView);
            }
            return Intrinsics.areEqual(oldView.getImageUrl(), newView.getImageUrl()) && Intrinsics.areEqual(oldView.getVerticalName(), newView.getVerticalName());
        }

        @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
        public boolean areContentsTheSame(int oldItemPosition, int newItemPosition) {
            MarqueeListItem marqueeListItem;
            MarqueeListItem marqueeListItem2 = (MarqueeListItem) CollectionsKt.getOrNull(this.oldList, oldItemPosition);
            if (marqueeListItem2 == null || (marqueeListItem = (MarqueeListItem) CollectionsKt.getOrNull(this.newList, newItemPosition)) == null) {
                return false;
            }
            if ((marqueeListItem2 instanceof MarqueeListItem.ItemRow) && (marqueeListItem instanceof MarqueeListItem.ItemRow)) {
                return SFUtils.areItemsSame(((MarqueeListItem.ItemRow) marqueeListItem2).getItem(), ((MarqueeListItem.ItemRow) marqueeListItem).getItem());
            }
            if ((marqueeListItem2 instanceof MarqueeListItem.SeparatorRow) && (marqueeListItem instanceof MarqueeListItem.SeparatorRow)) {
                return areSeparatorContentsSame(((MarqueeListItem.SeparatorRow) marqueeListItem2).getView(), ((MarqueeListItem.SeparatorRow) marqueeListItem).getView());
            }
            return false;
        }

        @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
        public boolean areItemsTheSame(int oldItemPosition, int newItemPosition) {
            MarqueeListItem marqueeListItem;
            MarqueeListItem marqueeListItem2 = (MarqueeListItem) CollectionsKt.getOrNull(this.oldList, oldItemPosition);
            if (marqueeListItem2 == null || (marqueeListItem = (MarqueeListItem) CollectionsKt.getOrNull(this.newList, newItemPosition)) == null) {
                return false;
            }
            if ((marqueeListItem2 instanceof MarqueeListItem.ItemRow) && (marqueeListItem instanceof MarqueeListItem.ItemRow)) {
                return Intrinsics.areEqual(((MarqueeListItem.ItemRow) marqueeListItem2).getItem(), ((MarqueeListItem.ItemRow) marqueeListItem).getItem());
            }
            return (marqueeListItem2 instanceof MarqueeListItem.SeparatorRow) && (marqueeListItem instanceof MarqueeListItem.SeparatorRow) && ((MarqueeListItem.SeparatorRow) marqueeListItem2).getOriginalIndex() == ((MarqueeListItem.SeparatorRow) marqueeListItem).getOriginalIndex();
        }

        @Override // androidx.recyclerview.widget.JQAVH.AAnYcst
        public Object getChangePayload(int oldItemPosition, int newItemPosition) {
            MarqueeListItem marqueeListItem = (MarqueeListItem) CollectionsKt.getOrNull(this.oldList, oldItemPosition);
            MarqueeListItem marqueeListItem2 = (MarqueeListItem) CollectionsKt.getOrNull(this.newList, newItemPosition);
            if (!(marqueeListItem instanceof MarqueeListItem.ItemRow) || !(marqueeListItem2 instanceof MarqueeListItem.ItemRow)) {
                return null;
            }
            MarqueeListItem.ItemRow itemRow = (MarqueeListItem.ItemRow) marqueeListItem;
            MarqueeListItem.ItemRow itemRow2 = (MarqueeListItem.ItemRow) marqueeListItem2;
            boolean z10 = SFUtils.areUIComponentSame(itemRow.getItem(), itemRow2.getItem()) && SFUtils.INSTANCE.isImageDownloaded(itemRow.getItem(), itemRow2.getItem());
            String str = itemRow2.getItem().getmName();
            if (str != null) {
                StringsKt.trim((CharSequence) str).toString();
            }
            Bundle bundle = new Bundle();
            bundle.putBoolean(SFConstants.IS_GA_ONLY, z10);
            return bundle;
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

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lnet/one97/storefront/view/adapter/SFMarqueeAdapter$MarqueeListItem;", "", "<init>", "()V", "ItemRow", "SeparatorRow", "Lnet/one97/storefront/view/adapter/SFMarqueeAdapter$MarqueeListItem$ItemRow;", "Lnet/one97/storefront/view/adapter/SFMarqueeAdapter$MarqueeListItem$SeparatorRow;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static abstract class MarqueeListItem {
        public static final int $stable = 0;

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lnet/one97/storefront/view/adapter/SFMarqueeAdapter$MarqueeListItem$ItemRow;", "Lnet/one97/storefront/view/adapter/SFMarqueeAdapter$MarqueeListItem;", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "originalIndex", "", "<init>", "(Lnet/one97/storefront/modal/sfcommon/Item;I)V", "getItem", "()Lnet/one97/storefront/modal/sfcommon/Item;", "getOriginalIndex", "()I", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class ItemRow extends MarqueeListItem {
            public static final int $stable = 8;
            private final Item item;
            private final int originalIndex;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public ItemRow(Item item, int i10) {
                super(null);
                Intrinsics.checkNotNullParameter(item, "item");
                this.item = item;
                this.originalIndex = i10;
            }

            public static /* synthetic */ ItemRow copy$default(ItemRow itemRow, Item item, int i10, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    item = itemRow.item;
                }
                if ((i11 & 2) != 0) {
                    i10 = itemRow.originalIndex;
                }
                return itemRow.copy(item, i10);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final Item getItem() {
                return this.item;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final int getOriginalIndex() {
                return this.originalIndex;
            }

            public final ItemRow copy(Item item, int originalIndex) {
                Intrinsics.checkNotNullParameter(item, "item");
                return new ItemRow(item, originalIndex);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ItemRow)) {
                    return false;
                }
                ItemRow itemRow = (ItemRow) other;
                return Intrinsics.areEqual(this.item, itemRow.item) && this.originalIndex == itemRow.originalIndex;
            }

            public final Item getItem() {
                return this.item;
            }

            public final int getOriginalIndex() {
                return this.originalIndex;
            }

            public int hashCode() {
                return (this.item.hashCode() * 31) + Integer.hashCode(this.originalIndex);
            }

            public String toString() {
                return "ItemRow(item=" + this.item + ", originalIndex=" + this.originalIndex + ")";
            }
        }

        /* JADX INFO: compiled from: Obfuscated */
        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lnet/one97/storefront/view/adapter/SFMarqueeAdapter$MarqueeListItem$SeparatorRow;", "Lnet/one97/storefront/view/adapter/SFMarqueeAdapter$MarqueeListItem;", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "originalIndex", "", "<init>", "(Lnet/one97/storefront/modal/sfcommon/View;I)V", "getView", "()Lnet/one97/storefront/modal/sfcommon/View;", "getOriginalIndex", "()I", "component1", "component2", "copy", SDKConstants.POSTPAID_VERIFICATION_OPERATOR_EQUALS, "", StateTabSnapshotBuilder.GROUP_OTHER, "", "hashCode", "toString", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final /* data */ class SeparatorRow extends MarqueeListItem {
            public static final int $stable = 8;
            private final int originalIndex;
            private final View view;

            public SeparatorRow(View view, int i10) {
                super(null);
                this.view = view;
                this.originalIndex = i10;
            }

            public static /* synthetic */ SeparatorRow copy$default(SeparatorRow separatorRow, View view, int i10, int i11, Object obj) {
                if ((i11 & 1) != 0) {
                    view = separatorRow.view;
                }
                if ((i11 & 2) != 0) {
                    i10 = separatorRow.originalIndex;
                }
                return separatorRow.copy(view, i10);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final View getView() {
                return this.view;
            }

            /* JADX INFO: renamed from: component2, reason: from getter */
            public final int getOriginalIndex() {
                return this.originalIndex;
            }

            public final SeparatorRow copy(View view, int originalIndex) {
                return new SeparatorRow(view, originalIndex);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof SeparatorRow)) {
                    return false;
                }
                SeparatorRow separatorRow = (SeparatorRow) other;
                return Intrinsics.areEqual(this.view, separatorRow.view) && this.originalIndex == separatorRow.originalIndex;
            }

            public final int getOriginalIndex() {
                return this.originalIndex;
            }

            public final View getView() {
                return this.view;
            }

            public int hashCode() {
                View view = this.view;
                return ((view == null ? 0 : view.hashCode()) * 31) + Integer.hashCode(this.originalIndex);
            }

            public String toString() {
                return "SeparatorRow(view=" + this.view + ", originalIndex=" + this.originalIndex + ")";
            }
        }

        public /* synthetic */ MarqueeListItem(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private MarqueeListItem() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lnet/one97/storefront/view/adapter/SFMarqueeAdapter$SeparatorViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "Lnet/one97/storefront/databinding/ItemMarqueeSeparatorBinding;", "binding", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "<init>", "(Lnet/one97/storefront/databinding/ItemMarqueeSeparatorBinding;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "", "bind", "(Lnet/one97/storefront/modal/sfcommon/View;)V", "Lnet/one97/storefront/view/viewholder/SFMarqueeSeparatorVH;", "delegate", "Lnet/one97/storefront/view/viewholder/SFMarqueeSeparatorVH;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class SeparatorViewHolder extends RecyclerView.GMtmhHQ {
        private final SFMarqueeSeparatorVH delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SeparatorViewHolder(ItemMarqueeSeparatorBinding binding, CustomAction customAction) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.delegate = new SFMarqueeSeparatorVH(binding, customAction);
        }

        public final void bind(View view) {
            this.delegate.bind(view);
        }
    }

    public SFMarqueeAdapter() {
        this(null, null, null, 7, null);
    }

    private final void bindAt(RecyclerView.GMtmhHQ holder, int position, List<? extends Object> payloads) {
        if (getSingleSetSize() == 0) {
            return;
        }
        MarqueeListItem marqueeListItem = (MarqueeListItem) CollectionsKt.getOrNull(this.displayList, effectiveIndex(position));
        if (marqueeListItem instanceof MarqueeListItem.ItemRow) {
            MarqueeListItem.ItemRow itemRow = (MarqueeListItem.ItemRow) marqueeListItem;
            String str = itemRow.getItem().getmName();
            if (str != null) {
                StringsKt.trim((CharSequence) str).toString();
            }
            itemRow.getOriginalIndex();
            Intrinsics.checkNotNull(holder, "null cannot be cast to non-null type net.one97.storefront.view.adapter.SFMarqueeAdapter.ItemViewHolder");
            ((ItemViewHolder) holder).bind(itemRow.getItem(), this.titleTextColor);
            return;
        }
        if (!(marqueeListItem instanceof MarqueeListItem.SeparatorRow)) {
            if (marqueeListItem != null) {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            MarqueeListItem.SeparatorRow separatorRow = (MarqueeListItem.SeparatorRow) marqueeListItem;
            separatorRow.getOriginalIndex();
            Intrinsics.checkNotNull(holder, "null cannot be cast to non-null type net.one97.storefront.view.adapter.SFMarqueeAdapter.SeparatorViewHolder");
            ((SeparatorViewHolder) holder).bind(separatorRow.getView());
        }
    }

    private final List<MarqueeListItem> buildDisplayList(List<? extends Item> items, boolean trailingSeparator) {
        if (items.isEmpty()) {
            return CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        for (Object obj : items) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            CollectionsKt.addAll(arrayList, CollectionsKt.plus((Collection) CollectionsKt.listOf(new MarqueeListItem.ItemRow((Item) obj, i10)), (Iterable) (i10 < items.size() + (-1) ? CollectionsKt.listOf(new MarqueeListItem.SeparatorRow(this.parentView, i10)) : CollectionsKt.emptyList())));
            i10 = i11;
        }
        return (!trailingSeparator || items.isEmpty()) ? arrayList : CollectionsKt.plus((Collection<? extends MarqueeListItem.SeparatorRow>) arrayList, new MarqueeListItem.SeparatorRow(this.parentView, items.size()));
    }

    private final int effectiveIndex(int position) {
        int singleSetSize = getSingleSetSize();
        if (singleSetSize == 0) {
            return 0;
        }
        return this.useInfiniteScroll ? position % singleSetSize : position;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return (!this.useInfiniteScroll || getSingleSetSize() <= 0) ? getSingleSetSize() : IntCompanionObject.MAX_VALUE;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int position) {
        if (getSingleSetSize() == 0) {
            return 1;
        }
        return !(((MarqueeListItem) CollectionsKt.getOrNull(this.displayList, effectiveIndex(position))) instanceof MarqueeListItem.ItemRow) ? 1 : 0;
    }

    public final int getOriginalItemCount() {
        List<? extends MarqueeListItem> list = this.displayList;
        int i10 = 0;
        if ((list instanceof Collection) && list.isEmpty()) {
            return 0;
        }
        Iterator<T> it2 = list.iterator();
        while (it2.hasNext()) {
            if ((((MarqueeListItem) it2.next()) instanceof MarqueeListItem.ItemRow) && (i10 = i10 + 1) < 0) {
                CollectionsKt.throwCountOverflow();
            }
        }
        return i10;
    }

    public final int getSingleSetSize() {
        return this.displayList.size();
    }

    public final boolean getUseInfiniteScroll() {
        return this.useInfiniteScroll;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        bindAt(holder, position, CollectionsKt.emptyList());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (viewType == 0) {
            ItemMarqueeBinding itemMarqueeBindingInflate = ItemMarqueeBinding.inflate(layoutInflaterFrom, parent, false);
            Intrinsics.checkNotNullExpressionValue(itemMarqueeBindingInflate, "inflate(...)");
            return new ItemViewHolder(itemMarqueeBindingInflate, this.customAction);
        }
        ItemMarqueeSeparatorBinding itemMarqueeSeparatorBindingInflate = ItemMarqueeSeparatorBinding.inflate(layoutInflaterFrom, parent, false);
        Intrinsics.checkNotNullExpressionValue(itemMarqueeSeparatorBindingInflate, "inflate(...)");
        return new SeparatorViewHolder(itemMarqueeSeparatorBindingInflate, this.customAction);
    }

    public final void setBinding(View view, String titleTextColor, CustomAction customAction) {
        this.parentView = view;
        this.titleTextColor = titleTextColor;
        this.customAction = customAction;
    }

    public final void setTrailingSeparator(boolean addTrailing) {
        if (this.hasTrailingSeparator == addTrailing) {
            return;
        }
        this.hasTrailingSeparator = addTrailing;
        List<MarqueeListItem> listBuildDisplayList = buildDisplayList(this.lastSubmittedItems, addTrailing);
        List<? extends MarqueeListItem> list = this.displayList;
        list.size();
        listBuildDisplayList.size();
        androidx.recyclerview.widget.JQAVH.N1vNRFSd n1vNRFSdAXYSYCVY = androidx.recyclerview.widget.JQAVH.aXYSYCVY(new MarqueeDiffCallback(list, listBuildDisplayList));
        Intrinsics.checkNotNullExpressionValue(n1vNRFSdAXYSYCVY, "calculateDiff(...)");
        this.displayList = listBuildDisplayList;
        n1vNRFSdAXYSYCVY.zDWsfFRp(this);
        this.displayList.size();
    }

    public final void setUseInfiniteScroll(boolean z10) {
        if (this.useInfiniteScroll != z10) {
            this.useInfiniteScroll = z10;
            notifyDataSetChanged();
        }
    }

    public final void submitList(List<? extends Item> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        List<MarqueeListItem> listBuildDisplayList = buildDisplayList(items, this.hasTrailingSeparator);
        List<? extends MarqueeListItem> list = this.displayList;
        this.lastSubmittedItems = items;
        if (list.isEmpty() && listBuildDisplayList.isEmpty()) {
            this.displayList = listBuildDisplayList;
            items.size();
            return;
        }
        if (list.isEmpty() || listBuildDisplayList.isEmpty()) {
            this.displayList = listBuildDisplayList;
            notifyDataSetChanged();
            items.size();
            list.size();
            listBuildDisplayList.size();
            return;
        }
        items.size();
        list.size();
        listBuildDisplayList.size();
        androidx.recyclerview.widget.JQAVH.N1vNRFSd n1vNRFSdAXYSYCVY = androidx.recyclerview.widget.JQAVH.aXYSYCVY(new MarqueeDiffCallback(list, listBuildDisplayList));
        Intrinsics.checkNotNullExpressionValue(n1vNRFSdAXYSYCVY, "calculateDiff(...)");
        this.displayList = listBuildDisplayList;
        n1vNRFSdAXYSYCVY.zDWsfFRp(this);
        this.displayList.size();
    }

    public /* synthetic */ SFMarqueeAdapter(View view, String str, CustomAction customAction, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : view, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : customAction);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ holder, int position, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (!payloads.isEmpty()) {
            Object obj = payloads.get(0);
            if ((obj instanceof Bundle) && ((Bundle) obj).getBoolean(SFConstants.IS_GA_ONLY, false)) {
                return;
            }
        }
        bindAt(holder, position, payloads);
    }

    public SFMarqueeAdapter(View view, String str, CustomAction customAction) {
        this.parentView = view;
        this.titleTextColor = str;
        this.customAction = customAction;
        this.displayList = CollectionsKt.emptyList();
        this.lastSubmittedItems = CollectionsKt.emptyList();
    }
}
