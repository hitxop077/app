package net.one97.storefront.view.viewholder;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.R;
import net.one97.storefront.databinding.LayoutSquareCardCarouselBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.decoration.ItemMarginDecoration;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0003H\u0002J\u0010\u0010\u001b\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u0003H\u0002J$\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0002J\u0010\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001fH\u0014J\u0010\u0010 \u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001fH\u0004J\u0010\u0010!\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\u0010\u0010\"\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u001fH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lnet/one97/storefront/view/viewholder/SfSquareCardCarouselWidget;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "viewBinding", "Lnet/one97/storefront/databinding/LayoutSquareCardCarouselBinding;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "storefrontUiType", "", "<init>", "(Lnet/one97/storefront/databinding/LayoutSquareCardCarouselBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;Ljava/lang/String;)V", "getGaListener", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "getStorefrontUiType", "()Ljava/lang/String;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "isTitleViewGone", "", "adapter", "Lnet/one97/storefront/view/viewholder/SfSquareCardCarouselWidgetAdapter;", "updateWidgetForV2Type", "", "binding", "setRecylerViewPadding", "configureRv", "doBinding", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "updateAdapter", "startShimmer", "stopShimmer", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SfSquareCardCarouselWidget extends ClickableRVChildViewHolder {
    public static final int $stable = 8;
    private SfSquareCardCarouselWidgetAdapter adapter;
    private final CustomAction customAction;
    private final IGAHandlerListener gaListener;
    private boolean isTitleViewGone;
    private final RecyclerView recyclerView;
    private final String storefrontUiType;
    private final LayoutSquareCardCarouselBinding viewBinding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SfSquareCardCarouselWidget(LayoutSquareCardCarouselBinding viewBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, String str) {
        super(viewBinding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        this.viewBinding = viewBinding;
        this.gaListener = iGAHandlerListener;
        this.customAction = customAction;
        this.storefrontUiType = str;
        RecyclerView recyclerView = viewBinding.accRv;
        this.recyclerView = recyclerView;
        configureRv(recyclerView, iGAHandlerListener, customAction);
        if (StringsKt.equals("v2", str, true)) {
            updateWidgetForV2Type(viewBinding);
        }
    }

    private final void configureRv(RecyclerView recyclerView, IGAHandlerListener gaListener, CustomAction customAction) {
        recyclerView.addItemDecoration(new ItemMarginDecoration(1, (int) WidgetUtil.INSTANCE.getItemLeftMargin()));
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        SfSquareCardCarouselWidgetAdapter sfSquareCardCarouselWidgetAdapter = new SfSquareCardCarouselWidgetAdapter(null, gaListener, customAction);
        this.adapter = sfSquareCardCarouselWidgetAdapter;
        recyclerView.setAdapter(sfSquareCardCarouselWidgetAdapter);
        SfSquareCardCarouselWidgetAdapter sfSquareCardCarouselWidgetAdapter2 = this.adapter;
        if (sfSquareCardCarouselWidgetAdapter2 != null) {
            sfSquareCardCarouselWidgetAdapter2.setStorefrontUiType(this.storefrontUiType);
        }
        recyclerView.setItemAnimator(null);
    }

    private final void setRecylerViewPadding(LayoutSquareCardCarouselBinding binding) {
        int iOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(26);
        int iOsx7Pl0E2 = p497q7.LNd998w.osx7Pl0E(16);
        int iOsx7Pl0E3 = p497q7.LNd998w.osx7Pl0E(71);
        if ("v2".equals(this.storefrontUiType)) {
            iOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(22);
            iOsx7Pl0E2 = p497q7.LNd998w.osx7Pl0E(12);
        }
        if (this.isTitleViewGone) {
            iOsx7Pl0E3 = StringsKt.equals("v2", this.storefrontUiType, true) ? p497q7.LNd998w.osx7Pl0E(12) : p497q7.LNd998w.osx7Pl0E(16);
            iOsx7Pl0E = 0;
        }
        ViewGroup.LayoutParams layoutParams = binding.accRv.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).setMarginStart(iOsx7Pl0E);
        RecyclerView recyclerView = binding.accRv;
        recyclerView.setPadding(iOsx7Pl0E3, recyclerView.getPaddingTop(), iOsx7Pl0E2, binding.accRv.getPaddingBottom());
    }

    private final void updateWidgetForV2Type(LayoutSquareCardCarouselBinding binding) {
        ViewGroup.LayoutParams layoutParams = binding.accTitleLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).setMarginStart(p497q7.LNd998w.osx7Pl0E(12));
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        RelativeLayout accLlParent = binding.accLlParent;
        Intrinsics.checkNotNullExpressionValue(accLlParent, "accLlParent");
        widgetUtil.setWidgetContainerPadding(accLlParent, -1.0f, widgetUtil.getWTopBottomNonBorderedNonBannerMarginV2(), -1.0f, widgetUtil.getWTopBottomNonBorderedNonBannerMarginV2());
        ExtensionUtils.Companion companion = ExtensionUtils.INSTANCE;
        TextView title = binding.title;
        Intrinsics.checkNotNullExpressionValue(title, "title");
        companion.setCustomFont(title, getContext(), SFConstants.INTER_BOLD);
        TextView viewAll = binding.viewAll;
        Intrinsics.checkNotNullExpressionValue(viewAll, "viewAll");
        companion.setCustomFont(viewAll, getContext(), SFConstants.INTER_SEMIBOLD);
        setRecylerViewPadding(binding);
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(final View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.doBinding(view);
        this.viewBinding.setView(view);
        this.viewBinding.setCustomAction(this.customAction);
        updateAdapter(view);
        this.viewBinding.setVariable(net.one97.paytm.common.widgets.RFQ3AA8.ivfTYNl, view);
        RelativeLayout relativeLayout = this.viewBinding.accLlParent;
        MetaLayout metaLayout = view.getmMetaLayout();
        relativeLayout.setBackgroundColor(SFSColorUtils.getParsedColor(metaLayout != null ? metaLayout.getBgColor() : null, getContext(), R.color.transparent));
        if (checkViewAllVisibility(view)) {
            this.viewBinding.viewAll.setVisibility(0);
            Drawable drawableAXYSYCVY = epklhjf.MY3jR.aXYSYCVY(getContext(), R.drawable.chevron_right);
            if (drawableAXYSYCVY != null) {
                drawableAXYSYCVY.setBounds(0, 0, p497q7.LNd998w.osx7Pl0E(16), p497q7.LNd998w.osx7Pl0E(16));
            }
            this.viewBinding.viewAll.setCompoundDrawables(null, null, drawableAXYSYCVY, null);
            this.viewBinding.viewAll.setText(getViewAllLabel(view));
            this.viewBinding.viewAll.setOnClickListener(new android.view.View.OnClickListener() { // from class: net.one97.storefront.view.viewholder.LuF0Mbnr
                @Override // android.view.View.OnClickListener
                public final void onClick(android.view.View view2) {
                    this.njNibPNp.handleViewAllClick(view);
                }
            });
        } else {
            this.viewBinding.viewAll.setVisibility(8);
        }
        Object obj = view.getStateMap().get(SFConstants.SHOW_SHIMMER);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
        if (!((Boolean) obj).booleanValue()) {
            if (TextUtils.isEmpty(view.getTitle())) {
                this.isTitleViewGone = true;
                this.viewBinding.accTitleLayout.setVisibility(8);
                setRecylerViewPadding(this.viewBinding);
            } else {
                this.viewBinding.accTitleLayout.setVisibility(0);
                if (this.isTitleViewGone) {
                    this.isTitleViewGone = false;
                    setRecylerViewPadding(this.viewBinding);
                }
            }
        }
        this.viewBinding.executePendingBindings();
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    public final IGAHandlerListener getGaListener() {
        return this.gaListener;
    }

    public final String getStorefrontUiType() {
        return this.storefrontUiType;
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void startShimmer(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Object obj = view.getStateMap().get(SFConstants.SHOW_SHIMMER);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) obj).booleanValue()) {
            super.startShimmer(view);
            this.viewBinding.accRv.setVisibility(8);
            this.viewBinding.accTitleLayout.setVisibility(8);
            this.viewBinding.shimmerLayout.setVisibility(0);
            this.viewBinding.shimmerLayout.yxejkub();
        }
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void stopShimmer(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.stopShimmer(view);
        this.viewBinding.accRv.setVisibility(0);
        this.viewBinding.shimmerLayout.setVisibility(8);
        this.viewBinding.shimmerLayout.mTWLV();
    }

    public final void updateAdapter(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        SfSquareCardCarouselWidgetAdapter sfSquareCardCarouselWidgetAdapter = this.adapter;
        if (sfSquareCardCarouselWidgetAdapter != null) {
            sfSquareCardCarouselWidgetAdapter.setData(view, view.getItems(), view.getId());
        }
        setGAData(view.getGaData());
    }
}
