package net.one97.storefront.widgets.component.adapter;

import android.view.ViewGroup;
import androidx.databinding.VI3TfJlk;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.one97.storefront.R;
import net.one97.storefront.databinding.ItemFloatingNavBottomBinding;
import net.one97.storefront.databinding.ItemFloatingNavBottomCenterBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.SFJsonObject;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.DataBindingUtils;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.view.viewbindings.CommonViewBindings;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.viewholder.FabBaseVH;
import net.one97.storefront.widgets.component.viewholder.FabBottomCenterItemVH;
import net.one97.storefront.widgets.component.viewholder.FabBottomItemVH;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0010!\n\u0002\b\u0007\b\u0007\u0018\u0000 .2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001.B7\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\u0010¢\u0006\u0004\b\u0013\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0010H\u0016¢\u0006\u0004\b \u0010\u0012J#\u0010\"\u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u00032\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\"\u0010#R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0004\u0010$R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010%R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010&R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010'R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\b0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010+\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u0010-\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010,¨\u0006/"}, d2 = {"Lnet/one97/storefront/widgets/component/adapter/FloatingNavigationBottomAdapter;", "Landroidx/recyclerview/widget/RecyclerView$GU39Hcg;", "Lnet/one97/storefront/widgets/component/viewholder/FabBaseVH;", "Lnet/one97/storefront/modal/sfcommon/View;", "mView", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "listener", "", "Lnet/one97/storefront/modal/sfcommon/Item;", "mItems", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "Landroid/view/View;", "navView", "<init>", "(Lnet/one97/storefront/modal/sfcommon/View;Lnet/one97/storefront/listeners/IGAHandlerListener;Ljava/util/List;Lnet/one97/storefront/widgets/callback/CustomAction;Landroid/view/View;)V", "", "resolveHighlightedPosition", "()I", "getSelectedPosition", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lnet/one97/storefront/widgets/component/viewholder/FabBaseVH;", "position", "getItemViewType", "(I)I", "holder", "", "onBindViewHolder", "(Lnet/one97/storefront/widgets/component/viewholder/FabBaseVH;I)V", "getItemCount", SFConstants.VIEW, "updateItems", "(Lnet/one97/storefront/modal/sfcommon/View;Ljava/util/List;)V", "Lnet/one97/storefront/modal/sfcommon/View;", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "Lnet/one97/storefront/widgets/callback/CustomAction;", "Landroid/view/View;", "", "items", "Ljava/util/List;", "itemSize", "I", "selectedPosition", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FloatingNavigationBottomAdapter extends RecyclerView.GU39Hcg {
    private static final String KEY_HIGHLIGHT_POS = "highlight_pos";
    private static final int NO_HIGHLIGHT = -1;
    private static final int VIEW_TYPE_CENTER = 1;
    private static final int VIEW_TYPE_NORMAL = 0;
    private final CustomAction customAction;
    private int itemSize;
    private final List<Item> items;
    private final IGAHandlerListener listener;
    private View mView;
    private final android.view.View navView;
    private int selectedPosition;
    public static final int $stable = 8;

    public FloatingNavigationBottomAdapter(View view, IGAHandlerListener listener, List<? extends Item> mItems, CustomAction customAction, android.view.View navView) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(mItems, "mItems");
        Intrinsics.checkNotNullParameter(customAction, "customAction");
        Intrinsics.checkNotNullParameter(navView, "navView");
        this.mView = view;
        this.listener = listener;
        this.customAction = customAction;
        this.navView = navView;
        List<Item> mutableList = CollectionsKt.toMutableList((Collection) mItems);
        this.items = mutableList;
        this.itemSize = mutableList.size();
        this.selectedPosition = resolveHighlightedPosition();
    }

    private final int resolveHighlightedPosition() {
        SFJsonObject propertiesMap;
        View view = this.mView;
        if (view == null || (propertiesMap = view.getPropertiesMap()) == null) {
            return -1;
        }
        int intOrDefault = propertiesMap.getIntOrDefault(KEY_HIGHLIGHT_POS, -1);
        int iCoerceAtMost = RangesKt.coerceAtMost(this.itemSize, 5) - 1;
        if (intOrDefault < 0 || intOrDefault > iCoerceAtMost) {
            return -1;
        }
        return intOrDefault;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return RangesKt.coerceAtMost(this.itemSize, 5);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int position) {
        SFJsonObject customProperties;
        String urlType;
        View view = this.mView;
        if (view == null) {
            return 0;
        }
        List<Item> items = view.getItems();
        int size = items.size() / 2;
        Item item = (Item) CollectionsKt.getOrNull(this.items, position);
        if (item == null) {
            return 0;
        }
        return ((items.size() == 3 || items.size() == 5) && position == size && (((customProperties = item.getCustomProperties()) != null && customProperties.getBoolean("is_highlighted")) || ((urlType = item.getUrlType()) != null && StringsKt.equals(urlType, SFMiYa.URL_TYPE_HOMEPAGE_SCAN, true)))) ? 1 : 0;
    }

    public final int getSelectedPosition() {
        return this.selectedPosition;
    }

    public final void updateItems(View view, List<? extends Item> mItems) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(mItems, "mItems");
        this.mView = view;
        this.items.clear();
        this.items.addAll(mItems);
        this.itemSize = this.items.size();
        this.selectedPosition = resolveHighlightedPosition();
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(FabBaseVH holder, int position) {
        Item item;
        View view;
        Intrinsics.checkNotNullParameter(holder, "holder");
        LogUtils.d("FloatingNavBottomAdapter", "bindviewholder" + position);
        Item item2 = (Item) CollectionsKt.getOrNull(this.items, position);
        if (item2 != null && (view = this.mView) != null) {
            holder.bindItem(item2, view);
        }
        if (!(holder instanceof FabBottomCenterItemVH) || (item = (Item) CollectionsKt.getOrNull(this.items, position)) == null) {
            return;
        }
        String str = " button " + (position + 1) + " of " + this.items.size();
        CommonViewBindings.setAccessibilityItemContentDescription(holder.itemView, item, holder.itemView.getContext().getString(R.string.scan_any_qr) + str, str);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public FabBaseVH onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (viewType == 1) {
            VI3TfJlk viewBinding = DataBindingUtils.getViewBinding(parent, R.layout.item_floating_nav_bottom_center);
            Intrinsics.checkNotNullExpressionValue(viewBinding, "getViewBinding(...)");
            return new FabBottomCenterItemVH((ItemFloatingNavBottomCenterBinding) viewBinding, this.listener, this.customAction, this.navView, this);
        }
        VI3TfJlk viewBinding2 = DataBindingUtils.getViewBinding(parent, R.layout.item_floating_nav_bottom);
        Intrinsics.checkNotNullExpressionValue(viewBinding2, "getViewBinding(...)");
        return new FabBottomItemVH((ItemFloatingNavBottomBinding) viewBinding2, this.listener, this.customAction, this.navView, this);
    }
}
