package net.one97.storefront.view.viewholder;

import android.os.Bundle;
import android.view.View;
import android.view.ViewStub;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.storefront.databinding.Layout1x3Binding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.decoration.ItemMarginDecoration;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ+\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0015\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001b\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0004¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0004¢\u0006\u0004\b\u001d\u0010\u0018J\u0017\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001e\u0010\u0018J\u0017\u0010\u001f\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001f\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010 R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010$\u001a\u0004\b%\u0010&R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010'R\u0018\u0010)\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\"\u0010,\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u00062"}, d2 = {"Lnet/one97/storefront/view/viewholder/SF1X3Widget;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "Lnet/one97/storefront/databinding/Layout1x3Binding;", "viewBinding", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "<init>", "(Lnet/one97/storefront/databinding/Layout1x3Binding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "", "configureRv", "(Landroidx/recyclerview/widget/RecyclerView;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "Landroid/os/Bundle;", ScanNPayPaymentsConstants.KEY_BUNDLE, "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "Lnet/one97/storefront/view/viewholder/SFBaseViewHolder$IParentListProvider;", "parentListProvider", "doRebinding", "(Landroid/os/Bundle;Lnet/one97/storefront/modal/sfcommon/View;Lnet/one97/storefront/view/viewholder/SFBaseViewHolder$IParentListProvider;)V", "doBinding", "(Lnet/one97/storefront/modal/sfcommon/View;)V", "Landroidx/databinding/VI3TfJlk;", "binding", "updateView", "(Lnet/one97/storefront/modal/sfcommon/View;Landroidx/databinding/VI3TfJlk;)V", "updateAdapter", "startShimmer", "stopShimmer", "Lnet/one97/storefront/databinding/Layout1x3Binding;", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "getGaListener", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "Lnet/one97/storefront/widgets/callback/CustomAction;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "Landroidx/recyclerview/widget/RecyclerView;", "Lnet/one97/storefront/view/viewholder/SF1X3WidgetAdapter;", "adapter", "Lnet/one97/storefront/view/viewholder/SF1X3WidgetAdapter;", "Lnet/one97/paytm/common/views/ShimmerFrameLayout;", "shimmer", "Lnet/one97/paytm/common/views/ShimmerFrameLayout;", "getShimmer", "()Lnet/one97/paytm/common/views/ShimmerFrameLayout;", "setShimmer", "(Lnet/one97/paytm/common/views/ShimmerFrameLayout;)V", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SF1X3Widget extends ClickableRVChildViewHolder {
    public static final int $stable = 8;
    private SF1X3WidgetAdapter adapter;
    private final CustomAction customAction;
    private final IGAHandlerListener gaListener;
    private final RecyclerView recyclerView;
    private ShimmerFrameLayout shimmer;
    private final Layout1x3Binding viewBinding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SF1X3Widget(Layout1x3Binding viewBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(viewBinding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        this.viewBinding = viewBinding;
        this.gaListener = iGAHandlerListener;
        this.customAction = customAction;
        RecyclerView recyclerView = viewBinding.accRv;
        this.recyclerView = recyclerView;
        ViewStub viewStubRjljd6i = viewBinding.ShimmerView.rjljd6i();
        View viewInflate = viewStubRjljd6i != null ? viewStubRjljd6i.inflate() : null;
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type net.one97.paytm.common.views.ShimmerFrameLayout");
        this.shimmer = (ShimmerFrameLayout) viewInflate;
        configureRv(recyclerView, iGAHandlerListener, customAction);
    }

    private final void configureRv(RecyclerView recyclerView, IGAHandlerListener gaListener, CustomAction customAction) {
        recyclerView.addItemDecoration(new ItemMarginDecoration(3, (int) WidgetUtil.INSTANCE.getItemLeftMargin()));
        recyclerView.setHasFixedSize(true);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 3, 1, false));
        SF1X3WidgetAdapter sF1X3WidgetAdapter = new SF1X3WidgetAdapter(null, gaListener, customAction);
        this.adapter = sF1X3WidgetAdapter;
        recyclerView.setAdapter(sF1X3WidgetAdapter);
        recyclerView.setItemAnimator(null);
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(net.one97.storefront.modal.sfcommon.View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.doBinding(view);
        this.viewBinding.setView(view);
        updateAdapter(view);
        updateView(view, this.viewBinding);
        this.viewBinding.executePendingBindings();
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doRebinding(Bundle bundle, net.one97.storefront.modal.sfcommon.View view, SFBaseViewHolder.IParentListProvider parentListProvider) {
        super.doRebinding(bundle, view, parentListProvider);
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    public final IGAHandlerListener getGaListener() {
        return this.gaListener;
    }

    public final ShimmerFrameLayout getShimmer() {
        return this.shimmer;
    }

    public final void setShimmer(ShimmerFrameLayout shimmerFrameLayout) {
        Intrinsics.checkNotNullParameter(shimmerFrameLayout, "<set-?>");
        this.shimmer = shimmerFrameLayout;
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void startShimmer(net.one97.storefront.modal.sfcommon.View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Object obj = view.getStateMap().get(SFConstants.SHOW_SHIMMER);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) obj).booleanValue()) {
            super.startShimmer(view);
            this.viewBinding.accRv.setVisibility(8);
            this.shimmer.setVisibility(0);
            this.shimmer.yxejkub();
        }
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void stopShimmer(net.one97.storefront.modal.sfcommon.View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.stopShimmer(view);
        this.viewBinding.accRv.setVisibility(0);
        this.shimmer.setVisibility(8);
        this.shimmer.mTWLV();
    }

    public final void updateAdapter(net.one97.storefront.modal.sfcommon.View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        SF1X3WidgetAdapter sF1X3WidgetAdapter = this.adapter;
        if (sF1X3WidgetAdapter != null) {
            sF1X3WidgetAdapter.setData(view, view.getItems(), view.getId());
        }
        setGAData(view.getGaData());
    }

    public final void updateView(net.one97.storefront.modal.sfcommon.View view, androidx.databinding.VI3TfJlk binding) {
        if (binding != null) {
            binding.setVariable(net.one97.paytm.common.widgets.RFQ3AA8.ivfTYNl, view);
        }
    }
}
