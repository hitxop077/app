package net.one97.storefront.view.viewholder;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.Objects;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.common.TimeUtils;
import net.one97.storefront.common.ViewUtils;
import net.one97.storefront.customviews.DotsIndicatorDecoration;
import net.one97.storefront.customviews.FlashSaleView;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.listeners.ISnapPositionChangeListener;
import net.one97.storefront.listeners.SnapOnScrollListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.ValidateViewResponse;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.adapter.SFItemRVAdapter;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class SFItemVHWithRV extends ClickableRVChildViewHolder {
    private boolean bannerNxnRevampApplied;
    private View colorBackground;
    protected CustomAction customAction;
    private DotsIndicatorDecoration dotsIndicator;
    private View flashSaleContainer;
    private FlashSaleView flashSaleTextView;
    private IGAHandlerListener gaListener;
    protected SFItemRVAdapter mAdapter;
    protected androidx.databinding.VI3TfJlk mViewDataBinding;
    private ConstraintLayout parentLayout;
    protected RecyclerView recyclerView;
    private SnapOnScrollListener snapOnScrollListener;
    private TextView textView;
    private TextView tvEndsIn;

    public SFItemVHWithRV(androidx.databinding.VI3TfJlk vI3TfJlk, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(vI3TfJlk, iGAHandlerListener, customAction);
        this.mViewDataBinding = vI3TfJlk;
        this.flashSaleTextView = (FlashSaleView) vI3TfJlk.getRoot().findViewById(R.id.timer_view);
        this.tvEndsIn = (TextView) this.mViewDataBinding.getRoot().findViewById(R.id.tv_ends_in);
        this.colorBackground = this.mViewDataBinding.getRoot().findViewById(R.id.color_background);
        this.parentLayout = (ConstraintLayout) this.mViewDataBinding.getRoot().findViewById(R.id.acc_cl_parent);
        this.dotsIndicator = getDotIndicator();
        this.gaListener = iGAHandlerListener;
        RecyclerView recyclerView = (RecyclerView) this.mViewDataBinding.getRoot().findViewById(R.id.acc_rvThinBanner);
        this.recyclerView = recyclerView;
        recyclerView.setNestedScrollingEnabled(false);
        this.textView = (TextView) this.mViewDataBinding.getRoot().findViewById(R.id.viewAll);
        this.customAction = customAction;
    }

    private void applyCarouselScratchCardRevampV3TitleLayout() {
        View root = this.mViewDataBinding.getRoot();
        int dimensionPixelSize = root.getResources().getDimensionPixelSize(R.dimen.dimen_12dp);
        HomeRevampV3 homeRevampV3 = HomeRevampV3.INSTANCE;
        int left_right_margin_v3 = homeRevampV3.getLEFT_RIGHT_MARGIN_V3();
        int iMax = Math.max(0, left_right_margin_v3 - p497q7.LNd998w.osx7Pl0E(8));
        int iMax2 = Math.max(0, homeRevampV3.getSPACE_TITLE_TOP() - p497q7.LNd998w.osx7Pl0E(4));
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) root.getLayoutParams();
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = homeRevampV3.getTOP_BOTTOM_MARGIN_V3();
            marginLayoutParams.bottomMargin = homeRevampV3.getTOP_BOTTOM_MARGIN_V3();
            root.setLayoutParams(marginLayoutParams);
        }
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        widgetUtil.setWidgetContainerPadding((ViewGroup) root, 0.0f, 0.0f, 0.0f, 0.0f);
        TextView textView = (TextView) root.findViewById(R.id.viewName);
        if (textView != null) {
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) textView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.setMarginStart(left_right_margin_v3 + dimensionPixelSize);
                layoutParams.setMarginEnd(p497q7.LNd998w.osx7Pl0E(8));
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = homeRevampV3.getSPACE_TITLE_TOP();
                ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = 0;
                textView.setLayoutParams(layoutParams);
            }
            textView.setPaddingRelative(0, 0, textView.getPaddingEnd(), textView.getPaddingBottom());
        }
        TextView textView2 = (TextView) root.findViewById(R.id.viewAll);
        if (textView2 != null) {
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) textView2.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.setMarginStart(dimensionPixelSize);
                layoutParams2.setMarginEnd(dimensionPixelSize + left_right_margin_v3);
                textView2.setLayoutParams(layoutParams2);
            }
            textView2.setPaddingRelative(0, 0, textView2.getPaddingEnd(), textView2.getPaddingBottom());
        }
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            widgetUtil.setWidgetContainerPadding(recyclerView, left_right_margin_v3, 0.0f, iMax, -1.0f);
            ConstraintLayout.LayoutParams layoutParams3 = (ConstraintLayout.LayoutParams) this.recyclerView.getLayoutParams();
            if (layoutParams3 != null) {
                ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = iMax2;
                this.recyclerView.setLayoutParams(layoutParams3);
            }
            this.recyclerView.setClipToPadding(false);
        }
    }

    private Item getItemsForGa(net.one97.storefront.modal.sfcommon.View view, int i10) {
        List<Item> items = view.getItems();
        if (i10 == -1 || items == null || i10 >= items.size()) {
            return null;
        }
        return items.get(i10);
    }

    private void handleGAForFirstItem(net.one97.storefront.modal.sfcommon.View view) {
        List<Item> items = getItems(view);
        if (items == null || items.size() <= 0) {
            return;
        }
        lambda$setSnapHelper$0(view, 0);
    }

    private void setBackGround(net.one97.storefront.modal.sfcommon.View view) {
        if (view == null || HomeRevampV3.shouldApplyBannerNxnV1New(getStorefrontUIType(), this.customAction, view.getType()) || view.getType() == null) {
            return;
        }
        if (view.getType().equalsIgnoreCase(ViewHolderFactory.TYPE_BANNER_2XN) || view.getType().equalsIgnoreCase(ViewHolderFactory.TYPE_BANNER_3XN) || view.getType().equalsIgnoreCase(ViewHolderFactory.LAYOUT_SMART_ICON_BUTTON_2XN) || view.getType().equalsIgnoreCase(ViewHolderFactory.TYPE_SMART_ICON_GRID) || view.getType().equalsIgnoreCase(ViewHolderFactory.TYPE_GRID_PORTRAIT_3XN)) {
            WidgetUtil.INSTANCE.setContainerBackground(view, this.itemView.getContext(), this.mViewDataBinding.getRoot().findViewById(R.id.viewName), this.parentLayout);
        }
    }

    public static boolean shouldApplyCarouselScratchCardHomeRevampV3(String str, CustomAction customAction, String str2) {
        return ViewHolderFactory.TYPE_CAROUSEL_SCRATCH_CARD.equalsIgnoreCase(str2) && "v1".equalsIgnoreCase(str) && customAction != null && HomeRevampV3.isHomeRevampV3(customAction);
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(net.one97.storefront.modal.sfcommon.View view) {
        View viewFindViewById;
        super.doBinding(view);
        if (ValidateViewResponse.validateData(view, this.mViewDataBinding)) {
            this.recyclerView.setOnFlingListener(null);
            setSnapHelper(view, this.recyclerView);
            addItemDecoration(this.recyclerView);
            view.setGaData(getGAData());
            setBackGround(view);
            if (shouldRemoveFling()) {
                this.recyclerView.setOnFlingListener(null);
            }
            setUpRecyclerAndBindingParams(view);
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.recyclerView.getLayoutManager();
            if (linearLayoutManager != null) {
                try {
                    if (linearLayoutManager.getChildCount() == getAdapterPosition() + 1 && (viewFindViewById = this.mViewDataBinding.getRoot().findViewById(R.id.separator)) != null) {
                        viewFindViewById.setVisibility(8);
                    }
                } catch (Exception e10) {
                    LogUtils.printStackTrace(e10);
                }
            }
            View view2 = this.flashSaleContainer;
            if (view2 != null) {
                view2.setVisibility(8);
                FlashSaleView flashSaleView = this.flashSaleTextView;
                if (flashSaleView != null) {
                    flashSaleView.setRemainingTime(TimeUtils.getTimeDiff(view.getEndTime()));
                }
            }
            this.mViewDataBinding.executePendingBindings();
            if (HomeRevampV3.shouldApplyBannerNxnV1New(getStorefrontUIType(), this.customAction, view.getType())) {
                HomeRevampV3.applyBannerNxnRoot(this.mViewDataBinding.getRoot(), this.parentLayout, (TextView) this.mViewDataBinding.getRoot().findViewById(R.id.viewName), this.textView, this.recyclerView, this.customAction, view);
                this.bannerNxnRevampApplied = true;
            } else {
                if (this.bannerNxnRevampApplied) {
                    HomeRevampV3.clearBannerNxnRoot(this.mViewDataBinding.getRoot(), (TextView) this.mViewDataBinding.getRoot().findViewById(R.id.viewName), this.textView, this.recyclerView, view.getType());
                    this.bannerNxnRevampApplied = false;
                }
                HomeRevampV3.clearBannerNxnItemGap(this.recyclerView);
                if (shouldApplyCarouselScratchCardHomeRevampV3(getStorefrontUIType(), this.customAction, view.getType())) {
                    applyCarouselScratchCardRevampV3TitleLayout();
                    TextView textView = (TextView) this.mViewDataBinding.getRoot().findViewById(R.id.viewName);
                    if (textView != null) {
                        HomeRevampV3.INSTANCE.setTitleStyle(textView, this.customAction);
                    }
                }
            }
            if (HomeRevampV3.isCarousel1V1New(view.getType(), getStorefrontUIType(), this.customAction)) {
                HomeRevampV3.applyCarousel1Root(this.mViewDataBinding.getRoot(), this.recyclerView, (TextView) this.mViewDataBinding.getRoot().findViewById(R.id.viewName), this.customAction, view);
            }
            if (HomeRevampV3.isCarousel2V1New(view.getType(), getStorefrontUIType(), this.customAction)) {
                HomeRevampV3.applyCarousel2Root(this.mViewDataBinding.getRoot(), this.parentLayout, this.recyclerView, (TextView) this.mViewDataBinding.getRoot().findViewById(R.id.viewName), (TextView) this.mViewDataBinding.getRoot().findViewById(R.id.viewAll), this.customAction, view);
            }
        }
        SFUtils.INSTANCE.setScrollObserverForImpression(this.customAction, this.recyclerView, null, null);
    }

    public SFItemRVAdapter getAdapter(net.one97.storefront.modal.sfcommon.View view) {
        view.setGaData(getGAData());
        return new SFItemRVAdapter(view, view.getItems(), getIgaHandlerListener(), view.getId(), this.customAction);
    }

    public DotsIndicatorDecoration getDotIndicator() {
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.radius);
        return new DotsIndicatorDecoration(dimensionPixelSize, dimensionPixelSize * 4, ViewUtils.convertDpToPixel(6.0f, this.itemView.getContext()), fc6oya3h.RFQ3AA8.eLbhX59K(this.mViewDataBinding.getRoot().getContext(), R.color.filter_gray_color), resolveColorInVH(SFPalette.BG.BANNER_INDICATOR_ACTIVE, (String) null, R.color.blue));
    }

    public List<Item> getItems(net.one97.storefront.modal.sfcommon.View view) {
        return view.getItems();
    }

    public RecyclerView.VI3TfJlk getLayoutManager(String str) {
        if (str.equals(ViewHolderFactory.TYPE_BANNER_2XN)) {
            return new GridLayoutManager(this.mViewDataBinding.getRoot().getContext(), 2);
        }
        if (str.equals(ViewHolderFactory.TYPE_BANNER_3XN) || ViewHolderFactory.TYPE_BANNER_3XN_HOME.equalsIgnoreCase(str)) {
            return new GridLayoutManager(this.mViewDataBinding.getRoot().getContext(), 3, 1, false);
        }
        if (str.equals(ViewHolderFactory.TYPE_SMART_ICON_GRID)) {
            return new GridLayoutManager(this.mViewDataBinding.getRoot().getContext(), 4, 1, false);
        }
        return str.equals(ViewHolderFactory.LAYOUT_SMART_ICON_GROUP_GRID) ? new GridLayoutManager(this.mViewDataBinding.getRoot().getContext(), 3, 1, false) : new LinearLayoutManager(this.mViewDataBinding.getRoot().getContext(), 0, false);
    }

    public final CustomAction getSFItemVHCustomAction() {
        return this.customAction;
    }

    public String getType(net.one97.storefront.modal.sfcommon.View view) {
        return view.getType();
    }

    public void handleAllClick(net.one97.storefront.modal.sfcommon.View view) {
        Item item = new Item();
        String subtitle = !TextUtils.isEmpty(view.getSubtitle()) ? view.getSubtitle() : "";
        if (!TextUtils.isEmpty(view.getSeourl())) {
            subtitle = view.getSeourl();
        }
        item.setmUrl(subtitle);
        item.setUrlType("embed");
        item.setmId(view.getId() + view.getShowMoreLabel());
        item.setParentType(ViewHolderFactory.LAYOUT_SMART_ICON_GROUP_GRID_4XN);
        item.setmName(TextUtils.isEmpty(view.getShowMoreLabel()) ? "" : view.getShowMoreLabel());
        item.setStorefrontUiType(view.getStorefrontUiType());
        item.setMore(true);
        item.setAddedtoGA(Boolean.TRUE);
        Item expIds = SFUtils.INSTANCE.setExpIds(item, view);
        SFArtifact.getInstance().getCommunicationListener().handleDeepLink(CustomActionHelper.INSTANCE.getHostActivity(this.mViewDataBinding.getRoot().getContext(), this.customAction), expIds);
        fireViewAllButtonGa(expIds, view.getTitle());
    }

    /* JADX INFO: renamed from: handleSnapForPosition, reason: merged with bridge method [inline-methods] */
    public void lambda$setSnapHelper$0(net.one97.storefront.modal.sfcommon.View view, int i10) {
        handleGAImpression(getItemsForGa(view, i10), i10);
    }

    public void setSnapHelper(final net.one97.storefront.modal.sfcommon.View view, RecyclerView recyclerView) {
        RecyclerView.U080F u080f;
        RecyclerView.U080F u080f2;
        if (view == null || view.getItems() == null || view.getItems().isEmpty() || view.getItems().size() <= 1) {
            new androidx.recyclerview.widget.VI3TfJlk().attachToRecyclerView(recyclerView);
            if (recyclerView != null && recyclerView.getItemDecorationCount() > 0 && (recyclerView.getItemDecorationAt(0) instanceof DotsIndicatorDecoration)) {
                recyclerView.removeItemDecorationAt(0);
            }
        } else {
            String type = view.getType();
            if ("thin-banner".equals(type) || ViewHolderFactory.TYPE_THIN_SMALL_BANNER.equals(type)) {
                if (recyclerView.getItemDecorationCount() == 0 && (u080f = this.dotsIndicator) != null) {
                    recyclerView.addItemDecoration(u080f);
                }
                new androidx.recyclerview.widget.Jg4Z0Io9().attachToRecyclerView(recyclerView);
            }
            if (ViewHolderFactory.TYPE_BANNER_3.equals(type) || ViewHolderFactory.TYPE_BANNER_2.equalsIgnoreCase(type) || ViewHolderFactory.TYPE_H1_BANNER.equalsIgnoreCase(type) || ViewHolderFactory.TYPE_H1_FULL_BANNER.equalsIgnoreCase(type)) {
                if (recyclerView.getItemDecorationCount() == 0 && (u080f2 = this.dotsIndicator) != null) {
                    recyclerView.addItemDecoration(u080f2);
                }
                androidx.recyclerview.widget.Jg4Z0Io9 jg4Z0Io9 = new androidx.recyclerview.widget.Jg4Z0Io9();
                jg4Z0Io9.attachToRecyclerView(recyclerView);
                ISnapPositionChangeListener iSnapPositionChangeListener = new ISnapPositionChangeListener() { // from class: net.one97.storefront.view.viewholder.O4Wup9pT
                    @Override // net.one97.storefront.listeners.ISnapPositionChangeListener
                    public final void onSnapPositionChange(int i10) {
                        this.eszJ2B0a.lambda$setSnapHelper$0(view, i10);
                    }
                };
                SnapOnScrollListener snapOnScrollListener = this.snapOnScrollListener;
                if (snapOnScrollListener == null) {
                    SnapOnScrollListener snapOnScrollListener2 = new SnapOnScrollListener(jg4Z0Io9, SnapOnScrollListener.Behavior.NOTIFY_ON_SCROLL, iSnapPositionChangeListener);
                    this.snapOnScrollListener = snapOnScrollListener2;
                    recyclerView.addOnScrollListener(snapOnScrollListener2);
                } else {
                    snapOnScrollListener.setOnSnapPositionChangeListener(iSnapPositionChangeListener);
                }
            }
        }
        handleGAForFirstItem(view);
    }

    public void setUpAdapter(net.one97.storefront.modal.sfcommon.View view, RecyclerView.VI3TfJlk vI3TfJlk) {
        SFItemRVAdapter adapter = getAdapter(view);
        this.mAdapter = adapter;
        this.recyclerView.setAdapter(adapter);
    }

    public void setUpRecyclerAndBindingParams(net.one97.storefront.modal.sfcommon.View view) {
        if (view != null) {
            Objects.toString(this.recyclerView.getLayoutManager());
            RecyclerView.VI3TfJlk layoutManager = getLayoutManager(getType(view));
            if (this.recyclerView.getLayoutManager() == null) {
                this.recyclerView.setLayoutManager(layoutManager);
            } else if ((view.getType().equals(ViewHolderFactory.LAYOUT_SMART_ICON_BUTTON) || view.getType().equals(ViewHolderFactory.TYPE_BUTTON_3X)) && (layoutManager instanceof GridLayoutManager) && (this.recyclerView.getLayoutManager() instanceof GridLayoutManager) && ((GridLayoutManager) layoutManager).getSpanCount() != ((GridLayoutManager) this.recyclerView.getLayoutManager()).getSpanCount()) {
                this.recyclerView.setLayoutManager(layoutManager);
            }
            setUpAdapter(view, layoutManager);
            Objects.toString(this.recyclerView.getLayoutManager());
            this.mViewDataBinding.setVariable(BR.layoutManager, this.recyclerView.getLayoutManager());
            this.mViewDataBinding.setVariable(BR.adapter, this.mAdapter);
            this.mViewDataBinding.setVariable(BR.view, view);
            this.mViewDataBinding.setVariable(BR.handler, getHandler());
            this.mViewDataBinding.setVariable(BR.title, Boolean.valueOf(showTitle(view)));
        }
    }

    public boolean shouldRemoveFling() {
        return true;
    }

    public boolean showTitle(net.one97.storefront.modal.sfcommon.View view) {
        return (view == null || TextUtils.isEmpty(view.getTitle()) || view.getType().equals("thin-banner") || view.getType().equals(ViewHolderFactory.TYPE_C1_SQUARE_BANNER) || view.getType().equals(ViewHolderFactory.TYPE_THIN_SMALL_BANNER) || view.getType().equals(ViewHolderFactory.LAYOUT_SMART_ICON_BUTTON) || view.getType().equals(ViewHolderFactory.TYPE_LIST_SMALL_TI) || view.getType().equals(ViewHolderFactory.LAYOUT_SMART_ICON_GROUP_GRID) || view.getType().equals(ViewHolderFactory.TYPE_BANNER_2) || view.getType().equals(ViewHolderFactory.TYPE_BANNER_3)) ? false : true;
    }

    public ClickableRVChildViewHolder getHandler() {
        return this;
    }

    public void addItemDecoration(RecyclerView recyclerView) {
    }
}
