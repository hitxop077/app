package net.one97.storefront.view.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.XR9Xco;
import com.paytm.network.utils.RedirectTrail;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n61oxo9k.LksRT6;
import net.one97.storefront.R;
import net.one97.storefront.customviews.PriceRangeSeekBar;
import net.one97.storefront.databinding.Tabbed1GridItemNewBinding;
import net.one97.storefront.databinding.Tabbed1ListItemNewBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.listeners.InfiniteGridRVAdapterListener;
import net.one97.storefront.modal.grid.CJRGridProduct;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.view.viewholder.Tabbed1GridItemViewHolder;
import net.one97.storefront.view.viewholder.Tabbed1ListItemViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b6\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0099\u0001\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0012\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0012\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0012\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020 ¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\u001aH\u0016¢\u0006\u0004\b&\u0010'J\u001f\u0010+\u001a\u00020\u00022\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020\u001aH\u0016¢\u0006\u0004\b+\u0010,J\u001f\u0010.\u001a\u00020 2\u0006\u0010-\u001a\u00020\u00022\u0006\u0010%\u001a\u00020\u001aH\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u001aH\u0016¢\u0006\u0004\b0\u00101R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u00102\u001a\u0004\b3\u00104R*\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R0\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010:\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u0016\u0010\u000e\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010DR\u0016\u0010\u000f\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010DR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u0011\u0010E\u001a\u0004\bF\u0010GR\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010\u0014\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010H\u001a\u0004\b\u0014\u0010J\"\u0004\bM\u0010LR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010N\u001a\u0004\bO\u0010PR\u0017\u0010\u0017\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0017\u0010H\u001a\u0004\bQ\u0010JR\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010R\u001a\u0004\bS\u0010TR\u0017\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\u001b\u0010U\u001a\u0004\bV\u00101R$\u0010W\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\"R\"\u0010\\\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010H\u001a\u0004\b\\\u0010J\"\u0004\b]\u0010L¨\u0006^"}, d2 = {"Lnet/one97/storefront/view/adapter/Tabbed1ListingAdapter;", "Landroidx/recyclerview/widget/RecyclerView$GU39Hcg;", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "Lnet/one97/storefront/modal/grid/CJRGridProduct;", "list", "", "", "", "mGAData", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "userTier", "gridViewType", "Lnet/one97/storefront/modal/sfcommon/Item;", "sfItem", "", "extraSpaceRequired", "isFloatingNavPresent", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaListener", "singleTab", "Lnet/one97/storefront/modal/sfcommon/View;", "sfView", "", "totalItemCount", "<init>", "(Landroidx/recyclerview/widget/RecyclerView;Ljava/util/List;Ljava/util/Map;Lnet/one97/storefront/widgets/callback/CustomAction;Ljava/lang/String;Ljava/lang/String;Lnet/one97/storefront/modal/sfcommon/Item;ZZLnet/one97/storefront/listeners/IGAHandlerListener;ZLnet/one97/storefront/modal/sfcommon/View;I)V", "Lnet/one97/storefront/listeners/InfiniteGridRVAdapterListener;", "listener", "", "setAdapterListener", "(Lnet/one97/storefront/listeners/InfiniteGridRVAdapterListener;)V", "setupAccessibility", "()V", "position", "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", "viewGroup", "type", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "viewHolder", "onBindViewHolder", "(Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;I)V", "getItemCount", "()I", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "Ljava/util/List;", "getList", "()Ljava/util/List;", "setList", "(Ljava/util/List;)V", "Ljava/util/Map;", "getMGAData", "()Ljava/util/Map;", "setMGAData", "(Ljava/util/Map;)V", "Lnet/one97/storefront/widgets/callback/CustomAction;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "setCustomAction", "(Lnet/one97/storefront/widgets/callback/CustomAction;)V", "Ljava/lang/String;", "Lnet/one97/storefront/modal/sfcommon/Item;", "getSfItem", "()Lnet/one97/storefront/modal/sfcommon/Item;", "Z", "getExtraSpaceRequired", "()Z", "setExtraSpaceRequired", "(Z)V", "setFloatingNavPresent", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "getGaListener", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "getSingleTab", "Lnet/one97/storefront/modal/sfcommon/View;", "getSfView", "()Lnet/one97/storefront/modal/sfcommon/View;", "I", "getTotalItemCount", "mListener", "Lnet/one97/storefront/listeners/InfiniteGridRVAdapterListener;", "getMListener", "()Lnet/one97/storefront/listeners/InfiniteGridRVAdapterListener;", "setMListener", "isOffline", "setOffline", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Tabbed1ListingAdapter extends RecyclerView.GU39Hcg {
    public static final int $stable = 8;
    private CustomAction customAction;
    private boolean extraSpaceRequired;
    private final IGAHandlerListener gaListener;
    private final String gridViewType;
    private boolean isFloatingNavPresent;
    private boolean isOffline;
    private List<? extends CJRGridProduct> list;
    private Map<String, ? extends Object> mGAData;
    private InfiniteGridRVAdapterListener mListener;
    private final RecyclerView recyclerView;
    private final Item sfItem;
    private final View sfView;
    private final boolean singleTab;
    private final int totalItemCount;
    private final String userTier;

    public /* synthetic */ Tabbed1ListingAdapter(RecyclerView recyclerView, List list, Map map, CustomAction customAction, String str, String str2, Item item, boolean z10, boolean z11, IGAHandlerListener iGAHandlerListener, boolean z12, View view, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(recyclerView, list, map, customAction, str, str2, item, (i11 & 128) != 0 ? false : z10, (i11 & 256) != 0 ? false : z11, iGAHandlerListener, (i11 & RedirectTrail.MAX_SERIALIZED_LEN) != 0 ? false : z12, view, i10);
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    public final boolean getExtraSpaceRequired() {
        return this.extraSpaceRequired;
    }

    public final IGAHandlerListener getGaListener() {
        return this.gaListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        List<? extends CJRGridProduct> list = this.list;
        if (list == null) {
            return 0;
        }
        Intrinsics.checkNotNull(list);
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int position) {
        return Intrinsics.areEqual(this.gridViewType, "GRID") ? 2 : 4;
    }

    public final List<CJRGridProduct> getList() {
        return this.list;
    }

    public final Map<String, Object> getMGAData() {
        return this.mGAData;
    }

    public final InfiniteGridRVAdapterListener getMListener() {
        return this.mListener;
    }

    public final RecyclerView getRecyclerView() {
        return this.recyclerView;
    }

    public final Item getSfItem() {
        return this.sfItem;
    }

    public final View getSfView() {
        return this.sfView;
    }

    public final boolean getSingleTab() {
        return this.singleTab;
    }

    public final int getTotalItemCount() {
        return this.totalItemCount;
    }

    /* JADX INFO: renamed from: isFloatingNavPresent, reason: from getter */
    public final boolean getIsFloatingNavPresent() {
        return this.isFloatingNavPresent;
    }

    /* JADX INFO: renamed from: isOffline, reason: from getter */
    public final boolean getIsOffline() {
        return this.isOffline;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(RecyclerView.GMtmhHQ viewHolder, int position) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        List<? extends CJRGridProduct> list = this.list;
        Intrinsics.checkNotNull(list);
        CJRGridProduct cJRGridProduct = list.get(position);
        RecyclerView recyclerView = this.recyclerView;
        int iDpToPx = PriceRangeSeekBar.dpToPx(recyclerView != null ? recyclerView.getContext() : null, 55);
        int i10 = this.totalItemCount;
        if (position == i10 - 1 && this.extraSpaceRequired && this.isFloatingNavPresent) {
            ViewGroup.LayoutParams layoutParams = viewHolder.itemView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
            RecyclerView.LayoutParams layoutParams2 = (RecyclerView.LayoutParams) layoutParams;
            RecyclerView recyclerView2 = this.recyclerView;
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = PriceRangeSeekBar.dpToPx(recyclerView2 != null ? recyclerView2.getContext() : null, 80) + iDpToPx;
            viewHolder.itemView.setLayoutParams(layoutParams2);
        } else if (position == i10 - 1 && this.extraSpaceRequired) {
            ViewGroup.LayoutParams layoutParams3 = viewHolder.itemView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
            RecyclerView.LayoutParams layoutParams4 = (RecyclerView.LayoutParams) layoutParams3;
            ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin = iDpToPx;
            viewHolder.itemView.setLayoutParams(layoutParams4);
        } else {
            ViewGroup.LayoutParams layoutParams5 = viewHolder.itemView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
            RecyclerView.LayoutParams layoutParams6 = (RecyclerView.LayoutParams) layoutParams5;
            ((ViewGroup.MarginLayoutParams) layoutParams6).bottomMargin = 0;
            viewHolder.itemView.setLayoutParams(layoutParams6);
        }
        cJRGridProduct.setGaData(this.mGAData);
        if (viewHolder instanceof Tabbed1ListItemViewHolder) {
            Tabbed1ListItemViewHolder tabbed1ListItemViewHolder = (Tabbed1ListItemViewHolder) viewHolder;
            List<? extends CJRGridProduct> list2 = this.list;
            tabbed1ListItemViewHolder.bind(cJRGridProduct, position, list2 != null ? list2.size() : 0);
        } else if (viewHolder instanceof Tabbed1GridItemViewHolder) {
            Tabbed1GridItemViewHolder tabbed1GridItemViewHolder = (Tabbed1GridItemViewHolder) viewHolder;
            String str = this.userTier;
            List<? extends CJRGridProduct> list3 = this.list;
            tabbed1GridItemViewHolder.bind(cJRGridProduct, position, str, list3 != null ? list3.size() : 0);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public RecyclerView.GMtmhHQ onCreateViewHolder(ViewGroup viewGroup, int type) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        if (type == 2) {
            Item item = this.sfItem;
            List<? extends CJRGridProduct> list = this.list;
            return new Tabbed1GridItemViewHolder(item, Integer.valueOf(list != null ? list.size() : 0), this.recyclerView, (Tabbed1GridItemNewBinding) androidx.databinding.W7Cnq5.oZ7qYn(LayoutInflater.from(viewGroup.getContext()), R.layout.tabbed1_grid_item_new, viewGroup, false), this.mListener, this.customAction, this.gaListener, this.singleTab, this.sfView);
        }
        Item item2 = this.sfItem;
        List<? extends CJRGridProduct> list2 = this.list;
        int size = list2 != null ? list2.size() : 0;
        androidx.databinding.VI3TfJlk vI3TfJlkOZ7qYn = androidx.databinding.W7Cnq5.oZ7qYn(LayoutInflater.from(viewGroup.getContext()), R.layout.tabbed1_list_item_new, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(vI3TfJlkOZ7qYn, "inflate(...)");
        return new Tabbed1ListItemViewHolder(item2, size, (Tabbed1ListItemNewBinding) vI3TfJlkOZ7qYn, this.mListener, this.customAction, this.gaListener, this.sfView);
    }

    public final void setAdapterListener(InfiniteGridRVAdapterListener listener) {
        this.mListener = listener;
    }

    public final void setCustomAction(CustomAction customAction) {
        this.customAction = customAction;
    }

    public final void setExtraSpaceRequired(boolean z10) {
        this.extraSpaceRequired = z10;
    }

    public final void setFloatingNavPresent(boolean z10) {
        this.isFloatingNavPresent = z10;
    }

    public final void setList(List<? extends CJRGridProduct> list) {
        this.list = list;
    }

    public final void setMGAData(Map<String, ? extends Object> map) {
        this.mGAData = map;
    }

    public final void setMListener(InfiniteGridRVAdapterListener infiniteGridRVAdapterListener) {
        this.mListener = infiniteGridRVAdapterListener;
    }

    public final void setOffline(boolean z10) {
        this.isOffline = z10;
    }

    public final void setupAccessibility() {
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.setAccessibilityDelegateCompat(new XR9Xco(recyclerView) { // from class: net.one97.storefront.view.adapter.Tabbed1ListingAdapter.setupAccessibility.1
                @Override // androidx.recyclerview.widget.XR9Xco
                public androidx.core.view.MY3jR getItemDelegate() {
                    return new XR9Xco.MY3jR(this) { // from class: net.one97.storefront.view.adapter.Tabbed1ListingAdapter$setupAccessibility$1$getItemDelegate$1
                        {
                            super(this);
                        }

                        @Override // androidx.recyclerview.widget.XR9Xco.MY3jR, androidx.core.view.MY3jR
                        public void onInitializeAccessibilityNodeInfo(android.view.View host, LksRT6 info) {
                            Intrinsics.checkNotNullParameter(host, "host");
                            Intrinsics.checkNotNullParameter(info, "info");
                            super.onInitializeAccessibilityNodeInfo(host, info);
                            if (info.bsO5Vo() != null) {
                                info.sgCXktTD(null);
                            }
                        }
                    };
                }

                @Override // androidx.recyclerview.widget.XR9Xco, androidx.core.view.MY3jR
                public void onInitializeAccessibilityNodeInfo(android.view.View host, LksRT6 info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    LksRT6.XbU7b xbU7bN84TFkA9 = info.n84TFkA9();
                    if (xbU7bN84TFkA9 != null) {
                        info.aB0u11(LksRT6.XbU7b.zDWsfFRp(0, 0, xbU7bN84TFkA9.aXYSYCVY(), xbU7bN84TFkA9.eszJ2B0a()));
                    }
                }
            });
        }
    }

    public Tabbed1ListingAdapter(RecyclerView recyclerView, List<? extends CJRGridProduct> list, Map<String, ? extends Object> map, CustomAction customAction, String str, String str2, Item item, boolean z10, boolean z11, IGAHandlerListener iGAHandlerListener, boolean z12, View view, int i10) {
        this.recyclerView = recyclerView;
        this.list = list;
        this.mGAData = map;
        this.customAction = customAction;
        this.userTier = str;
        this.gridViewType = str2;
        this.sfItem = item;
        this.extraSpaceRequired = z10;
        this.isFloatingNavPresent = z11;
        this.gaListener = iGAHandlerListener;
        this.singleTab = z12;
        this.sfView = view;
        this.totalItemCount = i10;
        setupAccessibility();
    }
}
