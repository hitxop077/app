package net.one97.storefront.view.adapter;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.databinding.Tabbed1ItemFilterListBinding;
import net.one97.storefront.listeners.IOnTabbed1FilterClickListener;
import net.one97.storefront.modal.grid.CJRFilterItem;
import net.one97.storefront.utils.DataBindingUtils;
import net.one97.storefront.utils.FilterWidgetUtils;
import net.one97.storefront.view.fragment.SFTabbed1FilterDetailFragment;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001d\b\u0007\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001;BA\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0013\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0017\u001a\u00020\u00162\n\u0010\u0015\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J1\u0010\u0017\u001a\u00020\u00162\n\u0010\u0015\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0016¢\u0006\u0004\b\u0017\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\nH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\u00162\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u00162\u0006\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b#\u0010\"R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010$\u001a\u0004\b%\u0010&R*\u0010'\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R*\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010(\u001a\u0004\b-\u0010*\"\u0004\b.\u0010,R$\u0010/\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u00105\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u0010\u001e\"\u0004\b8\u00109R\u0018\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010:¨\u0006<"}, d2 = {"Lnet/one97/storefront/view/adapter/SFTabbed1FilterRecyclerViewAdapter;", "Landroidx/recyclerview/widget/RecyclerView$GU39Hcg;", "Lnet/one97/storefront/view/adapter/SFTabbed1FilterRecyclerViewAdapter$FilterListViewHolder;", "", "Lnet/one97/storefront/modal/grid/CJRFilterItem;", "filterList", "Lnet/one97/storefront/view/fragment/SFTabbed1FilterDetailFragment;", "mFilterDetailFragment", "Lnet/one97/storefront/listeners/IOnTabbed1FilterClickListener;", "filterClickListener", "", "position", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "<init>", "(Ljava/util/List;Ljava/util/List;Lnet/one97/storefront/listeners/IOnTabbed1FilterClickListener;ILnet/one97/storefront/widgets/callback/CustomAction;)V", "Landroid/view/ViewGroup;", "parent", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lnet/one97/storefront/view/adapter/SFTabbed1FilterRecyclerViewAdapter$FilterListViewHolder;", "holder", "", "onBindViewHolder", "(Lnet/one97/storefront/view/adapter/SFTabbed1FilterRecyclerViewAdapter$FilterListViewHolder;I)V", "", "", "payloads", "(Lnet/one97/storefront/view/adapter/SFTabbed1FilterRecyclerViewAdapter$FilterListViewHolder;ILjava/util/List;)V", "getItemCount", "()I", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "setRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "onAttachedToRecyclerView", "Lnet/one97/storefront/widgets/callback/CustomAction;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "mFilterList", "Ljava/util/List;", "getMFilterList", "()Ljava/util/List;", "setMFilterList", "(Ljava/util/List;)V", "getMFilterDetailFragment", "setMFilterDetailFragment", "mFilterClickListener", "Lnet/one97/storefront/listeners/IOnTabbed1FilterClickListener;", "getMFilterClickListener", "()Lnet/one97/storefront/listeners/IOnTabbed1FilterClickListener;", "setMFilterClickListener", "(Lnet/one97/storefront/listeners/IOnTabbed1FilterClickListener;)V", "mSelected", "I", "getMSelected", "setMSelected", "(I)V", "Landroidx/recyclerview/widget/RecyclerView;", "FilterListViewHolder", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFTabbed1FilterRecyclerViewAdapter extends RecyclerView.GU39Hcg {
    public static final int $stable = 8;
    private final CustomAction customAction;
    private IOnTabbed1FilterClickListener mFilterClickListener;
    private List<? extends SFTabbed1FilterDetailFragment> mFilterDetailFragment;
    private List<? extends CJRFilterItem> mFilterList;
    private int mSelected;
    private RecyclerView recyclerView;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0010R\u0014\u0010\u0012\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lnet/one97/storefront/view/adapter/SFTabbed1FilterRecyclerViewAdapter$FilterListViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "Lnet/one97/storefront/databinding/Tabbed1ItemFilterListBinding;", "itemViewDataBinding", "<init>", "(Lnet/one97/storefront/view/adapter/SFTabbed1FilterRecyclerViewAdapter;Lnet/one97/storefront/databinding/Tabbed1ItemFilterListBinding;)V", "", "position", "Lnet/one97/storefront/modal/grid/CJRFilterItem;", "filterItem", "Lnet/one97/storefront/view/fragment/SFTabbed1FilterDetailFragment;", "detailFragment", "", "bind", "(ILnet/one97/storefront/modal/grid/CJRFilterItem;Lnet/one97/storefront/view/fragment/SFTabbed1FilterDetailFragment;)V", "onCLick", "(I)V", "handleToggle", "mItemViewDataBinding", "Lnet/one97/storefront/databinding/Tabbed1ItemFilterListBinding;", "mFragment", "Lnet/one97/storefront/view/fragment/SFTabbed1FilterDetailFragment;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class FilterListViewHolder extends RecyclerView.GMtmhHQ {
        private SFTabbed1FilterDetailFragment mFragment;
        private final Tabbed1ItemFilterListBinding mItemViewDataBinding;
        final /* synthetic */ SFTabbed1FilterRecyclerViewAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FilterListViewHolder(SFTabbed1FilterRecyclerViewAdapter sFTabbed1FilterRecyclerViewAdapter, Tabbed1ItemFilterListBinding itemViewDataBinding) {
            super(itemViewDataBinding.getRoot());
            Intrinsics.checkNotNullParameter(itemViewDataBinding, "itemViewDataBinding");
            this.this$0 = sFTabbed1FilterRecyclerViewAdapter;
            this.mItemViewDataBinding = itemViewDataBinding;
            itemViewDataBinding.setCustomAction(sFTabbed1FilterRecyclerViewAdapter.getCustomAction());
            this.itemView.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.adapter.GU39Hcg
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SFTabbed1FilterRecyclerViewAdapter.FilterListViewHolder._init_$lambda$0(this.njNibPNp, view);
                }
            });
            Context context = itemViewDataBinding.getRoot().getContext();
            LinearLayout linearLayout = itemViewDataBinding.llItemBg;
            Intrinsics.checkNotNull(context);
            linearLayout.setBackgroundColor(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.BACKGROUND_OFFSET_2_MEDIUM, R.color.color_F5F5F5, null, sFTabbed1FilterRecyclerViewAdapter.getCustomAction()), false, 4, null));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(FilterListViewHolder filterListViewHolder, View view) {
            filterListViewHolder.onCLick(filterListViewHolder.getAbsoluteAdapterPosition());
        }

        public final void bind(int position, CJRFilterItem filterItem, SFTabbed1FilterDetailFragment detailFragment) {
            Intrinsics.checkNotNullParameter(filterItem, "filterItem");
            this.mFragment = detailFragment;
            this.mItemViewDataBinding.setItem(filterItem);
            this.mItemViewDataBinding.setHandler(this);
            this.mItemViewDataBinding.setPosition(Integer.valueOf(position));
            Context context = this.mItemViewDataBinding.filterTextView.getContext();
            Intrinsics.checkNotNull(context);
            int iResolveColor$default = SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.ITEM_BG_COLOR, R.color.sf_white, null, this.this$0.getCustomAction()), false, 4, null);
            int iResolveColor$default2 = SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.BACKGROUND_OFFSET_2_MEDIUM, R.color.color_F5F5F5, null, this.this$0.getCustomAction()), false, 4, null);
            LinearLayout linearLayout = this.mItemViewDataBinding.linearRectItem;
            if (!filterItem.isToggleChecked()) {
                iResolveColor$default = iResolveColor$default2;
            }
            linearLayout.setBackgroundColor(iResolveColor$default);
            this.mItemViewDataBinding.selectedView.setVisibility(filterItem.isToggleChecked() ? 0 : 4);
            this.mItemViewDataBinding.filterTextView.setTextColor(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_STRONG_TITLE_COLOR, R.color.color_282828, null, this.this$0.getCustomAction()), false, 4, null));
            SFRobotoTextView sFRobotoTextView = this.mItemViewDataBinding.filterTextView;
            sFRobotoTextView.setTypeface(sFRobotoTextView.getTypeface(), 1);
            this.itemView.setSelected(this.this$0.getMSelected() == position);
        }

        public final void handleToggle(int position) {
            CJRFilterItem cJRFilterItem;
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNull(context);
            int iResolveColor$default = SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.ITEM_BG_COLOR, R.color.sf_white, null, this.this$0.getCustomAction()), false, 4, null);
            int iResolveColor$default2 = SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.BACKGROUND_OFFSET_2_MEDIUM, R.color.color_F5F5F5, null, this.this$0.getCustomAction()), false, 4, null);
            int iResolveColor$default3 = SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfTextColor(SFPalette.TEXT.ITEM_STRONG_TITLE_COLOR, R.color.color_282828, null, this.this$0.getCustomAction()), false, 4, null);
            List<CJRFilterItem> mFilterList = this.this$0.getMFilterList();
            if (mFilterList == null || (cJRFilterItem = mFilterList.get(position)) == null || !cJRFilterItem.isToggleChecked()) {
                View viewFindViewById = this.itemView.findViewById(R.id.filterTextView);
                Intrinsics.checkNotNull(viewFindViewById);
                TextView textView = (TextView) viewFindViewById;
                ((LinearLayout) this.itemView.findViewById(R.id.linearRectItem)).setBackgroundColor(iResolveColor$default2);
                this.itemView.findViewById(R.id.selectedView).setVisibility(4);
                textView.setTextColor(iResolveColor$default3);
                textView.setTypeface(textView.getTypeface(), 1);
                return;
            }
            ((LinearLayout) this.itemView.findViewById(R.id.linearRectItem)).setBackgroundColor(iResolveColor$default);
            this.itemView.findViewById(R.id.selectedView).setVisibility(0);
            View viewFindViewById2 = this.itemView.findViewById(R.id.filterTextView);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
            TextView textView2 = (TextView) viewFindViewById2;
            textView2.setTextColor(iResolveColor$default3);
            textView2.setTypeface(textView2.getTypeface(), 1);
        }

        public final void onCLick(int position) {
            SFTabbed1FilterDetailFragment sFTabbed1FilterDetailFragment;
            if (position == this.this$0.getMSelected()) {
                return;
            }
            this.this$0.setMSelected(position);
            FilterWidgetUtils.filterToggle(position, this.this$0.getMFilterList());
            Bundle bundle = new Bundle();
            bundle.putBoolean("TOGGLE_SELECT_POS", true);
            SFTabbed1FilterRecyclerViewAdapter sFTabbed1FilterRecyclerViewAdapter = this.this$0;
            sFTabbed1FilterRecyclerViewAdapter.notifyItemRangeChanged(0, sFTabbed1FilterRecyclerViewAdapter.getItemCount(), bundle);
            if (this.this$0.getMFilterClickListener() == null || (sFTabbed1FilterDetailFragment = this.mFragment) == null) {
                return;
            }
            SFTabbed1FilterRecyclerViewAdapter sFTabbed1FilterRecyclerViewAdapter2 = this.this$0;
            IOnTabbed1FilterClickListener mFilterClickListener = sFTabbed1FilterRecyclerViewAdapter2.getMFilterClickListener();
            Intrinsics.checkNotNull(mFilterClickListener);
            List<CJRFilterItem> mFilterList = sFTabbed1FilterRecyclerViewAdapter2.getMFilterList();
            Intrinsics.checkNotNull(mFilterList);
            mFilterClickListener.onFilterItemClick(position, mFilterList.get(position), sFTabbed1FilterDetailFragment, false);
        }
    }

    public SFTabbed1FilterRecyclerViewAdapter(List<? extends CJRFilterItem> list, List<? extends SFTabbed1FilterDetailFragment> mFilterDetailFragment, IOnTabbed1FilterClickListener iOnTabbed1FilterClickListener, int i10, CustomAction customAction) {
        Intrinsics.checkNotNullParameter(mFilterDetailFragment, "mFilterDetailFragment");
        this.customAction = customAction;
        this.mFilterList = list;
        this.mFilterDetailFragment = mFilterDetailFragment;
        this.mFilterClickListener = iOnTabbed1FilterClickListener;
        this.mSelected = i10;
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        List<? extends CJRFilterItem> list = this.mFilterList;
        if (list == null) {
            return 0;
        }
        Intrinsics.checkNotNull(list);
        return list.size();
    }

    public final IOnTabbed1FilterClickListener getMFilterClickListener() {
        return this.mFilterClickListener;
    }

    public final List<SFTabbed1FilterDetailFragment> getMFilterDetailFragment() {
        return this.mFilterDetailFragment;
    }

    public final List<CJRFilterItem> getMFilterList() {
        return this.mFilterList;
    }

    public final int getMSelected() {
        return this.mSelected;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (this.mSelected != -1) {
            List<? extends CJRFilterItem> list = this.mFilterList;
            Intrinsics.checkNotNull(list);
            if (list.size() > this.mSelected) {
                IOnTabbed1FilterClickListener iOnTabbed1FilterClickListener = this.mFilterClickListener;
                Intrinsics.checkNotNull(iOnTabbed1FilterClickListener);
                int i10 = this.mSelected;
                List<? extends CJRFilterItem> list2 = this.mFilterList;
                Intrinsics.checkNotNull(list2);
                CJRFilterItem cJRFilterItem = list2.get(this.mSelected);
                List<? extends SFTabbed1FilterDetailFragment> list3 = this.mFilterDetailFragment;
                Intrinsics.checkNotNull(list3);
                iOnTabbed1FilterClickListener.onFilterItemClick(i10, cJRFilterItem, list3.get(this.mSelected), true);
            }
        }
        super.onAttachedToRecyclerView(recyclerView);
    }

    public final void setMFilterClickListener(IOnTabbed1FilterClickListener iOnTabbed1FilterClickListener) {
        this.mFilterClickListener = iOnTabbed1FilterClickListener;
    }

    public final void setMFilterDetailFragment(List<? extends SFTabbed1FilterDetailFragment> list) {
        this.mFilterDetailFragment = list;
    }

    public final void setMFilterList(List<? extends CJRFilterItem> list) {
        this.mFilterList = list;
    }

    public final void setMSelected(int i10) {
        this.mSelected = i10;
    }

    public final void setRecyclerView(RecyclerView recyclerView) {
        this.recyclerView = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.GMtmhHQ gMtmhHQ, int i10, List list) {
        onBindViewHolder((FilterListViewHolder) gMtmhHQ, i10, (List<Object>) list);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public FilterListViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        androidx.databinding.VI3TfJlk viewBinding = DataBindingUtils.getViewBinding(parent, R.layout.tabbed1_item_filter_list);
        Intrinsics.checkNotNullExpressionValue(viewBinding, "getViewBinding(...)");
        return new FilterListViewHolder(this, (Tabbed1ItemFilterListBinding) viewBinding);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(FilterListViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<? extends CJRFilterItem> list = this.mFilterList;
        Intrinsics.checkNotNull(list);
        CJRFilterItem cJRFilterItem = list.get(position);
        List<? extends SFTabbed1FilterDetailFragment> list2 = this.mFilterDetailFragment;
        Intrinsics.checkNotNull(list2);
        holder.bind(position, cJRFilterItem, list2.get(position));
    }

    public void onBindViewHolder(FilterListViewHolder holder, int position, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        List<? extends CJRFilterItem> list = this.mFilterList;
        Intrinsics.checkNotNull(list);
        CJRFilterItem cJRFilterItem = list.get(position);
        List<? extends SFTabbed1FilterDetailFragment> list2 = this.mFilterDetailFragment;
        Intrinsics.checkNotNull(list2);
        holder.bind(position, cJRFilterItem, list2.get(position));
        for (Object obj : payloads) {
            if ((obj instanceof Bundle) && ((Bundle) obj).getBoolean("TOGGLE_SELECT_POS")) {
                holder.handleToggle(position);
            }
        }
    }
}
