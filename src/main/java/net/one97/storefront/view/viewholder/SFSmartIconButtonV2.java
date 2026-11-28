package net.one97.storefront.view.viewholder;

import android.widget.LinearLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.databinding.OptimizeLytRootRvBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.adapter.SFItemRVAdapter;
import net.one97.storefront.view.adapter.SmartIconButtonV2Adapter;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lnet/one97/storefront/view/viewholder/SFSmartIconButtonV2;", "Lnet/one97/storefront/view/viewholder/SFSmartIconButton;", "Lnet/one97/storefront/databinding/OptimizeLytRootRvBinding;", "smartIconButtonV2Binding", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "<init>", "(Lnet/one97/storefront/databinding/OptimizeLytRootRvBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "", "doBinding", "(Lnet/one97/storefront/modal/sfcommon/View;)V", "Lnet/one97/storefront/view/adapter/SFItemRVAdapter;", "getAdapter", "(Lnet/one97/storefront/modal/sfcommon/View;)Lnet/one97/storefront/view/adapter/SFItemRVAdapter;", "", "type", "Landroidx/recyclerview/widget/RecyclerView$VI3TfJlk;", "getLayoutManager", "(Ljava/lang/String;)Landroidx/recyclerview/widget/RecyclerView$VI3TfJlk;", "mBinding", "Lnet/one97/storefront/databinding/OptimizeLytRootRvBinding;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFSmartIconButtonV2 extends SFSmartIconButton {
    public static final int $stable = 8;
    private OptimizeLytRootRvBinding mBinding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFSmartIconButtonV2(OptimizeLytRootRvBinding smartIconButtonV2Binding, IGAHandlerListener gaListener, CustomAction customAction) {
        super(smartIconButtonV2Binding, gaListener, customAction);
        Intrinsics.checkNotNullParameter(smartIconButtonV2Binding, "smartIconButtonV2Binding");
        Intrinsics.checkNotNullParameter(gaListener, "gaListener");
        this.mBinding = smartIconButtonV2Binding;
    }

    @Override // net.one97.storefront.view.viewholder.SFSmartIconButton, net.one97.storefront.view.viewholder.SFItemVHWithRVV2, net.one97.storefront.view.viewholder.SFItemVHWithRV, net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(View view) {
        LinearLayout linearLayout;
        SFRobotoTextView sFRobotoTextView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.doBinding(view);
        OptimizeLytRootRvBinding optimizeLytRootRvBinding = this.mBinding;
        if (optimizeLytRootRvBinding != null && (sFRobotoTextView = optimizeLytRootRvBinding.viewName) != null) {
            sFRobotoTextView.setVisibility(8);
        }
        OptimizeLytRootRvBinding optimizeLytRootRvBinding2 = this.mBinding;
        if (optimizeLytRootRvBinding2 == null || (linearLayout = optimizeLytRootRvBinding2.accLlParent) == null) {
            return;
        }
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        widgetUtil.setWidgetContainerPadding(linearLayout, widgetUtil.getWLeftRightMarginV2(), widgetUtil.getWTopBottomNonBorderedNonBannerMarginV2(), widgetUtil.getWLeftRightMarginV2(), widgetUtil.getWTopBottomNonBorderedNonBannerMarginV2());
    }

    @Override // net.one97.storefront.view.viewholder.SFSmartIconButton, net.one97.storefront.view.viewholder.SFItemVHWithRVV2, net.one97.storefront.view.viewholder.SFItemVHWithRV
    public SFItemRVAdapter getAdapter(View view) {
        if (view != null) {
            view.setGaData(getGAData());
        }
        return new SmartIconButtonV2Adapter(getIgaHandlerListener(), getSFItemVHCustomAction());
    }

    @Override // net.one97.storefront.view.viewholder.SFSmartIconButton, net.one97.storefront.view.viewholder.SFItemVHWithRV
    public RecyclerView.VI3TfJlk getLayoutManager(String type) {
        return new GridLayoutManager(this.mViewDataBinding.getRoot().getContext(), 2);
    }
}
