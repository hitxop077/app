package net.one97.storefront.view.viewholder;

import android.view.ViewGroup;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.ItemViewHolderFactory;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.view.adapter.SFItemRVAdapter;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lnet/one97/storefront/view/viewholder/SFCraousalBS1LowDimensionImageListViewHolder;", "Lnet/one97/storefront/view/viewholder/SFItemVHWithRV;", "Landroidx/databinding/VI3TfJlk;", "thinBannerBinding", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "<init>", "(Landroidx/databinding/VI3TfJlk;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "Lnet/one97/storefront/view/adapter/SFItemRVAdapter;", "getAdapter", "(Lnet/one97/storefront/modal/sfcommon/View;)Lnet/one97/storefront/view/adapter/SFItemRVAdapter;", "Lnet/one97/storefront/widgets/callback/CustomAction;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFCraousalBS1LowDimensionImageListViewHolder extends SFItemVHWithRV {
    public static final int $stable = CustomAction.$stable;
    private final CustomAction customAction;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFCraousalBS1LowDimensionImageListViewHolder(androidx.databinding.VI3TfJlk thinBannerBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(thinBannerBinding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(thinBannerBinding, "thinBannerBinding");
        this.customAction = customAction;
    }

    @Override // net.one97.storefront.view.viewholder.SFItemVHWithRV
    public SFItemRVAdapter getAdapter(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setGaData(getGAData());
        return new SFItemRVAdapter(view, view.getItems(), getIgaHandlerListener(), view.getId(), this.customAction) { // from class: net.one97.storefront.view.viewholder.SFCraousalBS1LowDimensionImageListViewHolder.getAdapter.1
            @Override // net.one97.storefront.view.adapter.SFItemRVAdapter, androidx.recyclerview.widget.RecyclerView.GU39Hcg
            public SFItemRVViewHolder onCreateViewHolder(ViewGroup viewGroup, int type) {
                Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
                SFItemRVViewHolder sFItemRVViewHolder = ItemViewHolderFactory.getSFItemRVViewHolder(viewGroup, ViewHolderFactory.TYPE_CAROUSEL_BS1_LOW_DIMENTION_IAMGE, this.getIgaHandlerListener(), this.getCustomAction(), "");
                Intrinsics.checkNotNullExpressionValue(sFItemRVViewHolder, "getSFItemRVViewHolder(...)");
                return sFItemRVViewHolder;
            }
        };
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }
}
