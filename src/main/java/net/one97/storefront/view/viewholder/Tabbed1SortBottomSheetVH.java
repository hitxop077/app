package net.one97.storefront.view.viewholder;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.databinding.Tabbed1ItemSortfilterDetailBinding;
import net.one97.storefront.listeners.IGridResponseUpdateListener;
import net.one97.storefront.modal.grid.CJRSortingKeys;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011J\u000e\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0013"}, d2 = {"Lnet/one97/storefront/view/viewholder/Tabbed1SortBottomSheetVH;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "mGridResponseUpdateListener", "Lnet/one97/storefront/listeners/IGridResponseUpdateListener;", "mViewDataBinding", "Lnet/one97/storefront/databinding/Tabbed1ItemSortfilterDetailBinding;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "<init>", "(Lnet/one97/storefront/listeners/IGridResponseUpdateListener;Lnet/one97/storefront/databinding/Tabbed1ItemSortfilterDetailBinding;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "getMGridResponseUpdateListener", "()Lnet/one97/storefront/listeners/IGridResponseUpdateListener;", "getMViewDataBinding", "()Lnet/one97/storefront/databinding/Tabbed1ItemSortfilterDetailBinding;", "bind", "", "sortingKeys", "Lnet/one97/storefront/modal/grid/CJRSortingKeys;", "handleSortItemClick", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Tabbed1SortBottomSheetVH extends ClickableRVChildViewHolder {
    public static final int $stable = 8;
    private final IGridResponseUpdateListener mGridResponseUpdateListener;
    private final Tabbed1ItemSortfilterDetailBinding mViewDataBinding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Tabbed1SortBottomSheetVH(IGridResponseUpdateListener iGridResponseUpdateListener, Tabbed1ItemSortfilterDetailBinding mViewDataBinding, CustomAction customAction) {
        super(mViewDataBinding, null, customAction);
        Intrinsics.checkNotNullParameter(mViewDataBinding, "mViewDataBinding");
        this.mGridResponseUpdateListener = iGridResponseUpdateListener;
        this.mViewDataBinding = mViewDataBinding;
    }

    public final void bind(CJRSortingKeys sortingKeys) {
        Intrinsics.checkNotNullParameter(sortingKeys, "sortingKeys");
        if (sortingKeys.isSelected()) {
            this.mViewDataBinding.sortFilterName.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), R.color.color_00B8F5));
            this.mViewDataBinding.imagSelected.setVisibility(0);
        }
        this.mViewDataBinding.setVariable(BR.item, sortingKeys);
        this.mViewDataBinding.setVariable(BR.handler, this);
        this.mViewDataBinding.executePendingBindings();
    }

    public final IGridResponseUpdateListener getMGridResponseUpdateListener() {
        return this.mGridResponseUpdateListener;
    }

    public final Tabbed1ItemSortfilterDetailBinding getMViewDataBinding() {
        return this.mViewDataBinding;
    }

    public final void handleSortItemClick(CJRSortingKeys sortingKeys) {
        Intrinsics.checkNotNullParameter(sortingKeys, "sortingKeys");
        IGridResponseUpdateListener iGridResponseUpdateListener = this.mGridResponseUpdateListener;
        Intrinsics.checkNotNull(iGridResponseUpdateListener);
        iGridResponseUpdateListener.onSortingSelected(sortingKeys);
    }
}
