package net.one97.storefront.client;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.client.internal.SfDiffCallback;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.utils.WidgetLayoutType;
import net.one97.storefront.view.viewholder.ErrorVH;
import net.one97.storefront.view.viewholder.SFBaseViewHolder;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\f\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lnet/one97/storefront/client/SFRVAdapterV2;", "Lnet/one97/storefront/client/SFRVHybridAdapter;", "Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "Landroidx/recyclerview/widget/JQAVH$XbU7b;", "", "diffcallback", "<init>", "(Landroidx/recyclerview/widget/JQAVH$XbU7b;)V", "Landroid/view/ViewGroup;", "parent", "", "viewType", "getViewHolderFromVertical", "(Landroid/view/ViewGroup;I)Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;", "holder", "", "bindViewHolderFromVertical", "(Landroidx/recyclerview/widget/RecyclerView$GMtmhHQ;)V", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class SFRVAdapterV2 extends SFRVHybridAdapter<RecyclerView.GMtmhHQ> {
    public static final int $stable = 0;

    public SFRVAdapterV2() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // net.one97.storefront.client.SFRVHybridAdapter
    public void bindViewHolderFromVertical(RecyclerView.GMtmhHQ holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof ErrorVH) {
            ((ErrorVH) holder).bind(new View(), null);
        }
    }

    @Override // net.one97.storefront.client.SFRVHybridAdapter
    public RecyclerView.GMtmhHQ getViewHolderFromVertical(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        SFBaseViewHolder viewHolder = ViewHolderFactory.getViewHolder(parent, ViewHolderFactory.parseViewType(WidgetLayoutType.INSTANCE.getLayoutTypeNameNameFromIndex(viewType)), getFragmentManager(), getGaListener(), getCustomAction());
        Intrinsics.checkNotNullExpressionValue(viewHolder, "getViewHolder(...)");
        return viewHolder;
    }

    public /* synthetic */ SFRVAdapterV2(androidx.recyclerview.widget.JQAVH.XbU7b xbU7b, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? new SfDiffCallback() : xbU7b);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFRVAdapterV2(androidx.recyclerview.widget.JQAVH.XbU7b diffcallback) {
        super(diffcallback);
        Intrinsics.checkNotNullParameter(diffcallback, "diffcallback");
    }
}
