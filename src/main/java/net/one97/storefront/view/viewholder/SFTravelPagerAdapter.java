package net.one97.storefront.view.viewholder;

import android.view.ViewGroup;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.DataBindingUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.view.adapter.DiffItemAdapter;
import net.one97.storefront.widgets.callback.CustomAction;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u0018\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u000eH\u0016J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\b\u0010\u0017\u001a\u00020\u000eH\u0016J \u0010\u0018\u001a\u00020\u00152\u000e\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\f¨\u0006\u001e"}, d2 = {"Lnet/one97/storefront/view/viewholder/SFTravelPagerAdapter;", "Lnet/one97/storefront/view/adapter/DiffItemAdapter;", "Lnet/one97/storefront/view/viewholder/SFTravelWidgetItemVH;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "<init>", "(Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", RkpDetection.RKP_TAG, "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "getItemViewType", "", "position", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "onBindViewHolder", "", "holder", "getItemCount", "setItems", "newItems", "", "Lnet/one97/storefront/modal/sfcommon/Item;", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFTravelPagerAdapter extends DiffItemAdapter<SFTravelWidgetItemVH> {
    public static final int $stable = 8;
    private final String TAG;
    private final CustomAction customAction;
    private final IGAHandlerListener gaListener;

    public SFTravelPagerAdapter(IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(null, 1, null);
        this.gaListener = iGAHandlerListener;
        this.customAction = customAction;
        this.TAG = SFTravelPagerAdapter.class.getSimpleName();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        return getItems().size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int position) {
        List<Item> items;
        Item item;
        List<Item> items2;
        Item item2;
        View view = getView();
        String itemType = null;
        if (Intrinsics.areEqual((view == null || (items2 = view.getItems()) == null || (item2 = items2.get(position)) == null) ? null : item2.getItemType(), SFConstants.ITEM_TYPE_TRAVEL_SD)) {
            return R.layout.lyt_travel_widget_item_sd;
        }
        View view2 = getView();
        if (view2 != null && (items = view2.getItems()) != null && (item = items.get(position)) != null) {
            itemType = item.getItemType();
        }
        return Intrinsics.areEqual(itemType, SFConstants.ITEM_TYPE_HOTEL) ? R.layout.lyt_travel_widget_item_hotel : R.layout.lyt_travel_widget_item;
    }

    public final void setItems(List<? extends Item> newItems, View view) {
        DiffItemAdapter.updateItems$default(this, newItems, view, null, 4, null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(SFTravelWidgetItemVH holder, int position) {
        List<Item> items;
        Intrinsics.checkNotNullParameter(holder, "holder");
        View view = getView();
        Item item = (view == null || (items = view.getItems()) == null) ? null : items.get(position);
        Intrinsics.checkNotNull(item);
        holder.bindItem(item, position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public SFTravelWidgetItemVH onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        androidx.databinding.VI3TfJlk viewBinding = DataBindingUtils.getViewBinding(parent, viewType);
        Intrinsics.checkNotNullExpressionValue(viewBinding, "getViewBinding(...)");
        return new SFTravelWidgetItemVH(viewBinding, this.gaListener, this.customAction);
    }
}
