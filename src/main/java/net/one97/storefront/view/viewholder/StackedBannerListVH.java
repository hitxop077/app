package net.one97.storefront.view.viewholder;

import android.content.Context;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.databinding.LayoutStackedBannerListBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Header;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.adapter.StackedBannerListRvAdapter;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0014J\u0010\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0015\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0016"}, d2 = {"Lnet/one97/storefront/view/viewholder/StackedBannerListVH;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "binding", "Lnet/one97/storefront/databinding/LayoutStackedBannerListBinding;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "<init>", "(Lnet/one97/storefront/databinding/LayoutStackedBannerListBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "getBinding", "()Lnet/one97/storefront/databinding/LayoutStackedBannerListBinding;", "getGaListener", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "doBinding", "", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "startShimmer", "stopShimmer", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StackedBannerListVH extends ClickableRVChildViewHolder {
    public static final int $stable = 8;
    private final LayoutStackedBannerListBinding binding;
    private final CustomAction customAction;
    private final IGAHandlerListener gaListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StackedBannerListVH(LayoutStackedBannerListBinding binding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(binding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(binding, "binding");
        this.binding = binding;
        this.gaListener = iGAHandlerListener;
        this.customAction = customAction;
        binding.rvStackedBannerRV.setLayoutManager(new LinearLayoutManager(binding.getRoot().getContext(), 1, false));
        binding.rvStackedBannerRV.setAdapter(new StackedBannerListRvAdapter(null, getIgaHandlerListener(), customAction));
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(View view) {
        String titleColor;
        if (view != null) {
            Object obj = view.getStateMap().get(SFConstants.SHOW_SHIMMER);
            if (Intrinsics.areEqual(obj instanceof Boolean ? (Boolean) obj : null, Boolean.FALSE)) {
                super.doBinding(view);
                this.binding.setView(view);
                this.binding.setHandler(this);
                setGAData(view.getGaData());
                RecyclerView.GU39Hcg adapter = this.binding.rvStackedBannerRV.getAdapter();
                Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type net.one97.storefront.view.adapter.StackedBannerListRvAdapter");
                ((StackedBannerListRvAdapter) adapter).initializeView(view);
                this.binding.setVariable(BR.view, view);
                WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                ConstraintLayout clStackedBanner = this.binding.clStackedBanner;
                Intrinsics.checkNotNullExpressionValue(clStackedBanner, "clStackedBanner");
                WidgetUtil.setBgAndRadiusV2$default(widgetUtil, view, context, clStackedBanner, null, 8, null);
                AppCompatTextView appCompatTextView = this.binding.tvStackedBannerWidgetTitle;
                Header header = view.getHeader();
                if (header == null || (titleColor = header.getTitleColor()) == null) {
                    titleColor = "";
                }
                appCompatTextView.setTextColor(SFSColorUtils.getParsedColor(titleColor, getContext(), R.color.color_ffffff));
                this.binding.executePendingBindings();
            }
        }
    }

    public final LayoutStackedBannerListBinding getBinding() {
        return this.binding;
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    public final IGAHandlerListener getGaListener() {
        return this.gaListener;
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void startShimmer(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.startShimmer(view);
        this.binding.clStackedBanner.setVisibility(4);
        this.binding.shimmerView.setVisibility(0);
        this.binding.shimmerLayout.yxejkub();
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void stopShimmer(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.stopShimmer(view);
        this.binding.clStackedBanner.setVisibility(0);
        this.binding.shimmerView.setVisibility(8);
        this.binding.shimmerLayout.mTWLV();
    }
}
