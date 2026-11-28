package net.one97.storefront.listeners;

import kotlin.Metadata;
import net.one97.storefront.modal.grid.CJRFilterItem;
import net.one97.storefront.view.fragment.SFTabbed1FilterDetailFragment;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH&J(\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000eH&¨\u0006\u0012"}, d2 = {"Lnet/one97/storefront/listeners/IOnTabbed1FilterClickListener;", "", "onFilterItemClick", "", "position", "", TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/grid/CJRFilterItem;", "detailFragment", "Lnet/one97/storefront/view/fragment/SFTabbed1FilterDetailFragment;", "isInitialLoad", "", "onCategoryFilterClick", "id", "", "parent", "isSelected", "parentId", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface IOnTabbed1FilterClickListener {
    void onCategoryFilterClick(String id2, boolean parent, boolean isSelected, String parentId);

    void onFilterItemClick(int position, CJRFilterItem item, SFTabbed1FilterDetailFragment detailFragment, boolean isInitialLoad);
}
