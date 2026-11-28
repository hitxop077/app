package net.one97.storefront.view.viewholder;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.ValidateViewResponse;
import net.one97.storefront.view.adapter.SFItemRVAdapter;
import net.one97.storefront.view.adapter.SFItemRVV2Adapter;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0017\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u00020\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\u0012\u0010\u0011J#\u0010\u0015\u001a\u00020\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0017\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lnet/one97/storefront/view/viewholder/SFItemVHWithRVV2;", "Lnet/one97/storefront/view/viewholder/SFItemVHWithRV;", "Landroidx/databinding/VI3TfJlk;", "thinBannerBinding", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "mGAListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "mCustomAction", "<init>", "(Landroidx/databinding/VI3TfJlk;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "Lnet/one97/storefront/view/adapter/SFItemRVAdapter;", "getAdapter", "(Lnet/one97/storefront/modal/sfcommon/View;)Lnet/one97/storefront/view/adapter/SFItemRVAdapter;", "", "refreshAdapter", "(Lnet/one97/storefront/modal/sfcommon/View;)V", "setUpRecyclerAndBindingParams", "Landroidx/recyclerview/widget/RecyclerView$VI3TfJlk;", "layoutManager", "setUpAdapter", "(Lnet/one97/storefront/modal/sfcommon/View;Landroidx/recyclerview/widget/RecyclerView$VI3TfJlk;)V", "doBinding", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "getMGAListener", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class SFItemVHWithRVV2 extends SFItemVHWithRV {
    public static final int $stable = 8;
    private final IGAHandlerListener mGAListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFItemVHWithRVV2(androidx.databinding.VI3TfJlk thinBannerBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(thinBannerBinding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(thinBannerBinding, "thinBannerBinding");
        this.mGAListener = iGAHandlerListener;
        SFItemRVAdapter adapter = getAdapter(null);
        this.mAdapter = adapter;
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.setAdapter(adapter);
        }
    }

    @Override // net.one97.storefront.view.viewholder.SFItemVHWithRV, net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.doBinding(view);
        if (ValidateViewResponse.validateData(view, this.mViewDataBinding)) {
            refreshAdapter(view);
        }
    }

    @Override // net.one97.storefront.view.viewholder.SFItemVHWithRV
    public SFItemRVAdapter getAdapter(View view) {
        return new SFItemRVV2Adapter(this.mGAListener, ((SFItemVHWithRV) this).customAction);
    }

    public final IGAHandlerListener getMGAListener() {
        return this.mGAListener;
    }

    public final void refreshAdapter(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setGaData(getGAData());
        SFItemRVAdapter sFItemRVAdapter = this.mAdapter;
        if (sFItemRVAdapter != null) {
            sFItemRVAdapter.setData(view, view.getItems(), view.getId());
        }
    }

    @Override // net.one97.storefront.view.viewholder.SFItemVHWithRV
    public void setUpRecyclerAndBindingParams(View view) {
        super.setUpRecyclerAndBindingParams(view);
    }

    @Override // net.one97.storefront.view.viewholder.SFItemVHWithRV
    public void setUpAdapter(View view, RecyclerView.VI3TfJlk layoutManager) {
    }
}
