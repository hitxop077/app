package net.one97.storefront.view.viewholder;

import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.storefront.R;
import net.one97.storefront.databinding.ItemBorderCardRootRvBinding;
import net.one97.storefront.databinding.ItemBorderCardRootRvV1Binding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.ItemViewHolderFactory;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFPreInflateLayoutManager;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.adapter.SFItemRVAdapter;
import net.one97.storefront.view.adapter.SimpleCarouselWidgetAdapter;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class SimpleCarouselWidgetVH extends BaseHorizontalVH {
    private final String RECYCLER_VIEW_STATE;
    private ConstraintLayout accClParent;
    protected SFItemRVAdapter adapter;
    private CustomAction customAction;
    private IGAHandlerListener igaHandlerListener;
    private androidx.databinding.VI3TfJlk mBinding;
    private View mShimmer;
    protected RecyclerView recyclerView;
    private Parcelable recyclerViewState;
    private String storefrontUiType;

    public SimpleCarouselWidgetVH(ViewGroup viewGroup, androidx.databinding.VI3TfJlk vI3TfJlk, IGAHandlerListener iGAHandlerListener, CustomAction customAction, int i10, String str) {
        super(vI3TfJlk, iGAHandlerListener, customAction);
        this.mBinding = null;
        this.accClParent = null;
        this.recyclerViewState = null;
        this.RECYCLER_VIEW_STATE = "recyclerViewState";
        this.customAction = customAction;
        this.igaHandlerListener = iGAHandlerListener;
        this.storefrontUiType = str;
        if (!(vI3TfJlk instanceof ItemBorderCardRootRvBinding)) {
            if (vI3TfJlk instanceof ItemBorderCardRootRvV1Binding) {
                ItemBorderCardRootRvV1Binding itemBorderCardRootRvV1Binding = (ItemBorderCardRootRvV1Binding) vI3TfJlk;
                this.mBinding = itemBorderCardRootRvV1Binding;
                this.accClParent = itemBorderCardRootRvV1Binding.accClParent;
                this.recyclerView = itemBorderCardRootRvV1Binding.accRvThinBanner;
                if (i10 != ViewHolderFactory.parseViewType("smart-icon-scroll-ticker")) {
                    configRV(itemBorderCardRootRvV1Binding.accRvThinBanner, customAction, iGAHandlerListener, i10, this.storefrontUiType);
                    return;
                }
                return;
            }
            return;
        }
        ItemBorderCardRootRvBinding itemBorderCardRootRvBinding = (ItemBorderCardRootRvBinding) vI3TfJlk;
        this.mBinding = itemBorderCardRootRvBinding;
        this.accClParent = itemBorderCardRootRvBinding.accClParent;
        this.recyclerView = itemBorderCardRootRvBinding.accRvThinBanner;
        if (i10 != ViewHolderFactory.parseViewType("smart-icon-scroll-ticker")) {
            configRV(itemBorderCardRootRvBinding.accRvThinBanner, customAction, iGAHandlerListener, i10, this.storefrontUiType);
        }
        if ("v2".equalsIgnoreCase(this.storefrontUiType)) {
            if (i10 == ViewHolderFactory.parseViewType(ViewHolderFactory.TYPE_PORTRAIT_CARD_CAROUSEL)) {
                updatePortraitCarouselWidgetForV2Type(itemBorderCardRootRvBinding);
            } else if (i10 == ViewHolderFactory.parseViewType(ViewHolderFactory.TYPE_LANDSCAPE_CARD_CAROUSEL)) {
                updateLandscapeCarouselWidgetForV2Type(itemBorderCardRootRvBinding);
            }
        }
        if ("v1".equalsIgnoreCase(this.storefrontUiType) && i10 == ViewHolderFactory.parseViewType(ViewHolderFactory.TYPE_LANDSCAPE_CARD_CAROUSEL) && HomeRevampV3.isLandscapeCardCarouselV1New(ViewHolderFactory.TYPE_LANDSCAPE_CARD_CAROUSEL, this.storefrontUiType, customAction)) {
            HomeRevampV3.applyLandscapeCardCarouselRoot(itemBorderCardRootRvBinding.getRoot(), itemBorderCardRootRvBinding.accRvThinBanner, itemBorderCardRootRvBinding.viewName, customAction, null);
        }
    }

    private void updateLandscapeCarouselWidgetForV2Type(final ItemBorderCardRootRvBinding itemBorderCardRootRvBinding) {
        itemBorderCardRootRvBinding.headerViewStub.q1ORKN(new ViewStub.OnInflateListener() { // from class: net.one97.storefront.view.viewholder.O4dWSEah
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view) {
                ((ConstraintLayout.LayoutParams) itemBorderCardRootRvBinding.view.getLayoutParams()).zPJpxWz = viewStub.getId();
            }
        });
        androidx.databinding.Gyx10a gyx10a = itemBorderCardRootRvBinding.headerViewStub;
        if (gyx10a.rjljd6i() != null && !gyx10a.zPJpxWz()) {
            gyx10a.rjljd6i().inflate();
        }
        if (HomeRevampV3.isLandscapeCardCarouselV1New(ViewHolderFactory.TYPE_LANDSCAPE_CARD_CAROUSEL, this.storefrontUiType, this.customAction)) {
            HomeRevampV3.applyLandscapeCardCarouselRoot(itemBorderCardRootRvBinding.getRoot(), itemBorderCardRootRvBinding.accRvThinBanner, itemBorderCardRootRvBinding.viewName, this.customAction, null);
            return;
        }
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        widgetUtil.setWidgetContainerPadding(itemBorderCardRootRvBinding.accClParent, -1.0f, widgetUtil.getWTopBottomNonBorderedNonBannerMarginV2(), -1.0f, widgetUtil.getWTopBottomNonBorderedNonBannerMarginV2());
        itemBorderCardRootRvBinding.accRvThinBanner.setPadding((int) widgetUtil.getWLeftRightMarginV2(), itemBorderCardRootRvBinding.accRvThinBanner.getPaddingTop(), itemBorderCardRootRvBinding.accRvThinBanner.getPaddingRight(), itemBorderCardRootRvBinding.accRvThinBanner.getPaddingBottom());
    }

    private void updatePortraitCarouselWidgetForV2Type(final ItemBorderCardRootRvBinding itemBorderCardRootRvBinding) {
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        widgetUtil.setWidgetContainerPadding(itemBorderCardRootRvBinding.accClParent, -1.0f, widgetUtil.getWTopBottomNonBorderedNonBannerMarginV2(), -1.0f, widgetUtil.getWTopBottomNonBorderedNonBannerMarginV2());
        itemBorderCardRootRvBinding.view.getLayoutParams().height = (int) widgetUtil.getWTopBottomItemSpacingV2();
        itemBorderCardRootRvBinding.accRvThinBanner.setPadding((int) widgetUtil.getWLeftRightMarginV2(), itemBorderCardRootRvBinding.accRvThinBanner.getPaddingTop(), itemBorderCardRootRvBinding.accRvThinBanner.getPaddingRight(), itemBorderCardRootRvBinding.accRvThinBanner.getPaddingBottom());
        itemBorderCardRootRvBinding.headerViewStub.q1ORKN(new ViewStub.OnInflateListener() { // from class: net.one97.storefront.view.viewholder.Xz7dCg
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view) {
                ((ConstraintLayout.LayoutParams) itemBorderCardRootRvBinding.view.getLayoutParams()).zPJpxWz = viewStub.getId();
            }
        });
        androidx.databinding.Gyx10a gyx10a = itemBorderCardRootRvBinding.headerViewStub;
        if (gyx10a.rjljd6i() == null || gyx10a.zPJpxWz()) {
            return;
        }
        gyx10a.rjljd6i().inflate();
    }

    public void configRV(RecyclerView recyclerView, CustomAction customAction, IGAHandlerListener iGAHandlerListener, int i10, String str) {
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        SFItemRVAdapter itemAdapter = getItemAdapter(recyclerView, customAction, iGAHandlerListener, i10, str);
        this.adapter = itemAdapter;
        recyclerView.setAdapter(itemAdapter);
        SFUtils.INSTANCE.setScrollObserverForImpression(customAction, recyclerView, null, null);
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(net.one97.storefront.modal.sfcommon.View view) {
        super.doBinding(view);
        view.getType();
        if (view.getGaData() == null) {
            view.setGaData(getGAData());
        }
        updateAdapter(view);
        updateView(view, this.mBinding);
        boolean zIsLandscapeCardCarouselV1New = HomeRevampV3.isLandscapeCardCarouselV1New(view.getType(), this.storefrontUiType, this.customAction);
        if (this.mBinding != null && this.accClParent != null && !zIsLandscapeCardCarouselV1New) {
            if (view.getmMetaLayout() == null || TextUtils.isEmpty(view.getmMetaLayout().getBgColor())) {
                this.accClParent.setBackgroundColor(SFSColorUtils.getParsedColor(null, this.mBinding.getRoot().getContext(), getSfWidgetDefaultBgColor()));
            } else {
                this.accClParent.setBackgroundColor(SFSColorUtils.getParsedColor(view.getmMetaLayout().getBgColor(), this.mBinding.getRoot().getContext(), getSfWidgetDefaultBgColor()));
            }
        }
        updateBinding(this.mBinding);
        if (zIsLandscapeCardCarouselV1New) {
            androidx.databinding.VI3TfJlk vI3TfJlk = this.mBinding;
            if (vI3TfJlk instanceof ItemBorderCardRootRvBinding) {
                ItemBorderCardRootRvBinding itemBorderCardRootRvBinding = (ItemBorderCardRootRvBinding) vI3TfJlk;
                HomeRevampV3.applyLandscapeCardCarouselRoot(itemBorderCardRootRvBinding.getRoot(), itemBorderCardRootRvBinding.accRvThinBanner, itemBorderCardRootRvBinding.viewName, this.customAction, view);
            }
        }
    }

    public SFItemRVAdapter getItemAdapter(RecyclerView recyclerView, CustomAction customAction, IGAHandlerListener iGAHandlerListener, int i10, String str) {
        return i10 == ViewHolderFactory.parseViewType(ViewHolderFactory.TYPE_PORTRAIT_CARD_CAROUSEL) ? new SimpleCarouselWidgetAdapter(null, new ArrayList(), iGAHandlerListener, null, customAction, str) : new SFItemRVAdapter(null, new ArrayList(), iGAHandlerListener, null, customAction);
    }

    public RecyclerView getRV() {
        return this.recyclerView;
    }

    @Override // net.one97.storefront.view.viewholder.BaseHorizontalVH
    public RecyclerView getRecyclerView() {
        return this.recyclerView;
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void initiateChildPreInflation(final String str) {
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this.mBinding.getRoot().getContext(), 0, false));
        RecyclerView.JmXmcSi jmXmcSi = CustomActionHelper.INSTANCE.getPreLayoutManager(this.customAction).getPoolMap().get(str);
        if (jmXmcSi != null) {
            this.recyclerView.setRecycledViewPool(jmXmcSi);
        }
        prepareChildPool(this.recyclerView, str, new SFPreInflateLayoutManager.ItemVHListener() { // from class: net.one97.storefront.view.viewholder.SimpleCarouselWidgetVH.1
            @Override // net.one97.storefront.utils.SFPreInflateLayoutManager.ItemVHListener
            public SFBaseViewHolder getItemVH(int i10, androidx.databinding.VI3TfJlk vI3TfJlk) {
                SimpleCarouselWidgetVH simpleCarouselWidgetVH = SimpleCarouselWidgetVH.this;
                return ItemViewHolderFactory.getSFItemRVViewHolder(simpleCarouselWidgetVH.recyclerView, str, simpleCarouselWidgetVH.igaHandlerListener, SimpleCarouselWidgetVH.this.customAction, null);
            }
        });
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void onViewAttachedToWindow(SFBaseViewHolder sFBaseViewHolder, net.one97.storefront.modal.sfcommon.View view) {
        super.onViewAttachedToWindow(sFBaseViewHolder, view);
        if (this.recyclerView != null) {
            try {
                this.recyclerViewState = (Parcelable) view.getStateMap().get("recyclerViewState");
                if (this.recyclerView.getLayoutManager() == null || this.recyclerViewState == null) {
                    this.recyclerView.scrollToPosition(0);
                } else {
                    this.recyclerView.getLayoutManager().onRestoreInstanceState(this.recyclerViewState);
                }
            } catch (Exception e10) {
                LogUtils.e("SimpleCarouselWidgetVH", "onViewAttachedToWindow: " + e10);
                this.recyclerView.scrollToPosition(0);
            }
        }
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void onViewDetachedFromWindow(SFBaseViewHolder sFBaseViewHolder, net.one97.storefront.modal.sfcommon.View view) {
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null && recyclerView.getLayoutManager() != null && view != null) {
            view.getStateMap().put("recyclerViewState", this.recyclerView.getLayoutManager().onSaveInstanceState());
        }
        super.onViewDetachedFromWindow(sFBaseViewHolder, view);
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void startShimmer(net.one97.storefront.modal.sfcommon.View view) {
        super.startShimmer(view);
        androidx.databinding.VI3TfJlk vI3TfJlk = this.mBinding;
        if (vI3TfJlk == null || vI3TfJlk.getRoot() == null || !(this.mBinding.getRoot() instanceof ViewGroup)) {
            return;
        }
        if (this.mShimmer == null) {
            this.mShimmer = LayoutInflater.from(getContext()).inflate(R.layout.config_widget_generic_shimmer, (ViewGroup) null, false);
        } else {
            ((ViewGroup) this.mBinding.getRoot()).removeView(this.mShimmer);
        }
        ShimmerFrameLayout shimmerFrameLayout = (ShimmerFrameLayout) this.mShimmer.findViewById(R.id.shimmer_parent);
        if (shimmerFrameLayout != null) {
            shimmerFrameLayout.yxejkub();
            ((ViewGroup) this.mBinding.getRoot()).addView(this.mShimmer);
        }
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void stopShimmer(net.one97.storefront.modal.sfcommon.View view) {
        View view2;
        ShimmerFrameLayout shimmerFrameLayout;
        super.stopShimmer(view);
        androidx.databinding.VI3TfJlk vI3TfJlk = this.mBinding;
        if (vI3TfJlk == null || vI3TfJlk.getRoot() == null || !(this.mBinding.getRoot() instanceof ViewGroup) || (view2 = this.mShimmer) == null || (shimmerFrameLayout = (ShimmerFrameLayout) view2.findViewById(R.id.shimmer_parent)) == null) {
            return;
        }
        shimmerFrameLayout.mTWLV();
        ((ViewGroup) this.mBinding.getRoot()).removeView(this.mShimmer);
    }

    public void updateAdapter(net.one97.storefront.modal.sfcommon.View view) {
        this.adapter.setData(view, view.getItems(), view.getId());
        setGAData(view.getGaData());
    }

    public void updateBinding(androidx.databinding.VI3TfJlk vI3TfJlk) {
        if (vI3TfJlk != null) {
            vI3TfJlk.executePendingBindings();
        }
    }

    public void updateView(net.one97.storefront.modal.sfcommon.View view, androidx.databinding.VI3TfJlk vI3TfJlk) {
        if (vI3TfJlk != null) {
            vI3TfJlk.setVariable(net.one97.paytm.common.widgets.RFQ3AA8.ivfTYNl, view);
            vI3TfJlk.setVariable(net.one97.paytm.common.widgets.RFQ3AA8.aXYSYCVY, this);
        }
    }
}
