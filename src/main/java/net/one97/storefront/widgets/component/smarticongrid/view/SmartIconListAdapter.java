package net.one97.storefront.widgets.component.smarticongrid.view;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.R;
import net.one97.storefront.databinding.LayoutCategoryListItemBinding;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001!B7\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u001a\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ#\u0010\u0011\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0018\u001a\u00020\u00172\n\u0010\u0015\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR+\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005j\n\u0012\u0004\u0012\u00020\u0006\u0018\u0001`\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0016\u0010\n\u001a\u0004\u0018\u00010\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010 ¨\u0006\""}, d2 = {"Lnet/one97/storefront/widgets/component/smarticongrid/view/SmartIconListAdapter;", "Landroidx/recyclerview/widget/RecyclerView$GU39Hcg;", "Lnet/one97/storefront/widgets/component/smarticongrid/view/SmartIconListAdapter$SmartIconViewHolder;", "Landroid/content/Context;", "context", "Ljava/util/ArrayList;", "Lnet/one97/storefront/modal/sfcommon/Item;", "Lkotlin/collections/ArrayList;", "itemList", "Lnet/one97/storefront/widgets/component/smarticongrid/view/SmartIconListFragment$ItemListListner;", "itemListListner", "<init>", "(Landroid/content/Context;Ljava/util/ArrayList;Lnet/one97/storefront/widgets/component/smarticongrid/view/SmartIconListFragment$ItemListListner;)V", "Landroid/view/ViewGroup;", "parent", "", "p1", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lnet/one97/storefront/widgets/component/smarticongrid/view/SmartIconListAdapter$SmartIconViewHolder;", "getItemCount", "()I", "holder", "position", "", "onBindViewHolder", "(Lnet/one97/storefront/widgets/component/smarticongrid/view/SmartIconListAdapter$SmartIconViewHolder;I)V", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Ljava/util/ArrayList;", "getItemList", "()Ljava/util/ArrayList;", "Lnet/one97/storefront/widgets/component/smarticongrid/view/SmartIconListFragment$ItemListListner;", "SmartIconViewHolder", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SmartIconListAdapter extends RecyclerView.GU39Hcg {
    public static final int $stable = 8;
    private final Context context;
    private final ArrayList<Item> itemList;
    private final SmartIconListFragment.ItemListListner itemListListner;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lnet/one97/storefront/widgets/component/smarticongrid/view/SmartIconListAdapter$SmartIconViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "Lnet/one97/storefront/databinding/LayoutCategoryListItemBinding;", "dataBinding", "<init>", "(Lnet/one97/storefront/widgets/component/smarticongrid/view/SmartIconListAdapter;Lnet/one97/storefront/databinding/LayoutCategoryListItemBinding;)V", "Lnet/one97/storefront/databinding/LayoutCategoryListItemBinding;", "getDataBinding", "()Lnet/one97/storefront/databinding/LayoutCategoryListItemBinding;", "setDataBinding", "(Lnet/one97/storefront/databinding/LayoutCategoryListItemBinding;)V", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class SmartIconViewHolder extends RecyclerView.GMtmhHQ {
        private LayoutCategoryListItemBinding dataBinding;
        final /* synthetic */ SmartIconListAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SmartIconViewHolder(SmartIconListAdapter smartIconListAdapter, LayoutCategoryListItemBinding dataBinding) {
            super(dataBinding.getRoot());
            Intrinsics.checkNotNullParameter(dataBinding, "dataBinding");
            this.this$0 = smartIconListAdapter;
            this.dataBinding = dataBinding;
        }

        public final LayoutCategoryListItemBinding getDataBinding() {
            return this.dataBinding;
        }

        public final void setDataBinding(LayoutCategoryListItemBinding layoutCategoryListItemBinding) {
            Intrinsics.checkNotNullParameter(layoutCategoryListItemBinding, "<set-?>");
            this.dataBinding = layoutCategoryListItemBinding;
        }
    }

    public SmartIconListAdapter(Context context, ArrayList<Item> arrayList, SmartIconListFragment.ItemListListner itemListListner) {
        this.context = context;
        this.itemList = arrayList;
        this.itemListListner = itemListListner;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$2$lambda$1$lambda$0(SmartIconListAdapter smartIconListAdapter, int i10, ArrayList arrayList, View view) {
        SmartIconListFragment.ItemListListner itemListListner = smartIconListAdapter.itemListListner;
        if (itemListListner != null) {
            Object obj = arrayList.get(i10);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            itemListListner.itemClick(i10, (Item) obj, smartIconListAdapter.itemList.size());
        }
    }

    public final Context getContext() {
        return this.context;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        ArrayList<Item> arrayList = this.itemList;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    public final ArrayList<Item> getItemList() {
        return this.itemList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(SmartIconViewHolder holder, final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        final ArrayList<Item> arrayList = this.itemList;
        if (arrayList != null) {
            View view = holder.itemView;
            Item.LayoutData layout = arrayList.get(position).getLayout();
            String str = layout != null ? layout.mLabel : null;
            String str2 = arrayList.get(position).getmName();
            holder.getDataBinding().setImageUrl(arrayList.get(position).getmImageUrl());
            holder.getDataBinding().setLabel(str);
            holder.getDataBinding().setName(str2);
            holder.getDataBinding().executePendingBindings();
            view.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.widgets.component.smarticongrid.view.GU39Hcg
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    SmartIconListAdapter.onBindViewHolder$lambda$2$lambda$1$lambda$0(this.njNibPNp, position, arrayList, view2);
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public SmartIconViewHolder onCreateViewHolder(ViewGroup parent, int p10) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutCategoryListItemBinding layoutCategoryListItemBinding = (LayoutCategoryListItemBinding) androidx.databinding.W7Cnq5.oZ7qYn(LayoutInflater.from(parent.getContext()), R.layout.layout_category_list_item, parent, false);
        int dimension = (int) parent.getContext().getResources().getDimension(R.dimen.dimen_120dp);
        View root = layoutCategoryListItemBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setLayoutParams(new RecyclerView.LayoutParams(-1, dimension));
        Intrinsics.checkNotNull(layoutCategoryListItemBinding);
        return new SmartIconViewHolder(this, layoutCategoryListItemBinding);
    }
}
