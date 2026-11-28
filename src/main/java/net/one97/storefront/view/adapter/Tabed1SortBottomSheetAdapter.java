package net.one97.storefront.view.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.databinding.Tabbed1ItemSortfilterDetailBinding;
import net.one97.storefront.listeners.IGridResponseUpdateListener;
import net.one97.storefront.modal.grid.CJRSortingKeys;
import net.one97.storefront.view.viewholder.Tabbed1SortBottomSheetVH;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B+\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u0010\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001f\u001a\u0004\b \u0010!¨\u0006\""}, d2 = {"Lnet/one97/storefront/view/adapter/Tabed1SortBottomSheetAdapter;", "Landroidx/recyclerview/widget/RecyclerView$GU39Hcg;", "Lnet/one97/storefront/view/viewholder/Tabbed1SortBottomSheetVH;", "", "Lnet/one97/storefront/modal/grid/CJRSortingKeys;", "mSortingKeys", "Lnet/one97/storefront/listeners/IGridResponseUpdateListener;", "mGridResponseUpdateListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "<init>", "(Ljava/util/List;Lnet/one97/storefront/listeners/IGridResponseUpdateListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lnet/one97/storefront/view/viewholder/Tabbed1SortBottomSheetVH;", "holder", "position", "", "onBindViewHolder", "(Lnet/one97/storefront/view/viewholder/Tabbed1SortBottomSheetVH;I)V", "getItemCount", "()I", "Ljava/util/List;", "getMSortingKeys", "()Ljava/util/List;", "Lnet/one97/storefront/listeners/IGridResponseUpdateListener;", "getMGridResponseUpdateListener", "()Lnet/one97/storefront/listeners/IGridResponseUpdateListener;", "Lnet/one97/storefront/widgets/callback/CustomAction;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Tabed1SortBottomSheetAdapter extends RecyclerView.GU39Hcg {
    public static final int $stable = 8;
    private final CustomAction customAction;
    private final IGridResponseUpdateListener mGridResponseUpdateListener;
    private final List<CJRSortingKeys> mSortingKeys;

    /* JADX WARN: Multi-variable type inference failed */
    public Tabed1SortBottomSheetAdapter(List<? extends CJRSortingKeys> list, IGridResponseUpdateListener iGridResponseUpdateListener, CustomAction customAction) {
        this.mSortingKeys = list;
        this.mGridResponseUpdateListener = iGridResponseUpdateListener;
        this.customAction = customAction;
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        List<CJRSortingKeys> list = this.mSortingKeys;
        if (list == null) {
            return 0;
        }
        Intrinsics.checkNotNull(list);
        return list.size();
    }

    public final IGridResponseUpdateListener getMGridResponseUpdateListener() {
        return this.mGridResponseUpdateListener;
    }

    public final List<CJRSortingKeys> getMSortingKeys() {
        return this.mSortingKeys;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(Tabbed1SortBottomSheetVH holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<CJRSortingKeys> list = this.mSortingKeys;
        Intrinsics.checkNotNull(list);
        holder.bind(list.get(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public Tabbed1SortBottomSheetVH onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        IGridResponseUpdateListener iGridResponseUpdateListener = this.mGridResponseUpdateListener;
        androidx.databinding.VI3TfJlk vI3TfJlkOZ7qYn = androidx.databinding.W7Cnq5.oZ7qYn(LayoutInflater.from(parent.getContext()), R.layout.tabbed1_item_sortfilter_detail, parent, false);
        Intrinsics.checkNotNullExpressionValue(vI3TfJlkOZ7qYn, "inflate(...)");
        return new Tabbed1SortBottomSheetVH(iGridResponseUpdateListener, (Tabbed1ItemSortfilterDetailBinding) vI3TfJlkOZ7qYn, this.customAction);
    }
}
