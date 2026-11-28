package net.one97.storefront.view.viewholder;

import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.databinding.LayoutLineListDisplayBinding;
import net.one97.storefront.databinding.LytViewAllBottomBinding;
import net.one97.storefront.databinding.WidgetHeaderLayoutBinding;
import net.one97.storefront.databinding.WidgetHeaderLayoutV1BindingImpl;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.ViewTab;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.BottomViewAllCtaHelper;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.adapter.VerticalListAdapter;
import net.one97.storefront.view.decoration.SimpleDividerItemDecoration;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class VerticalListWidgetVH extends ClickableRVChildViewHolder {
    private VerticalListAdapter adapter;
    private LytViewAllBottomBinding bottomViewAllBinding;
    private final CustomAction customAction;
    private final SimpleDividerItemDecoration dividerItemDecoration;
    private boolean isBorderApplied;
    private final IGAHandlerListener listener;
    private final LayoutLineListDisplayBinding mBinding;
    private final RecyclerView recyclerView;
    private WidgetHeaderLayoutBinding widgetHeaderLayoutBinding;
    private int widgetType;

    public VerticalListWidgetVH(ViewGroup viewGroup, androidx.databinding.VI3TfJlk vI3TfJlk, IGAHandlerListener iGAHandlerListener, CustomAction customAction, int i10) {
        super(vI3TfJlk, iGAHandlerListener, customAction);
        this.adapter = null;
        this.isBorderApplied = true;
        this.bottomViewAllBinding = null;
        LayoutLineListDisplayBinding layoutLineListDisplayBinding = (LayoutLineListDisplayBinding) vI3TfJlk;
        this.mBinding = layoutLineListDisplayBinding;
        this.listener = iGAHandlerListener;
        this.customAction = customAction;
        this.widgetType = i10;
        RecyclerView recyclerView = layoutLineListDisplayBinding.popularSearchRv;
        this.recyclerView = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(layoutLineListDisplayBinding.getRoot().getContext(), 1, false));
        SimpleDividerItemDecoration simpleDividerItemDecoration = new SimpleDividerItemDecoration(recyclerView.getContext(), i10, getStorefrontUIType(), customAction);
        this.dividerItemDecoration = simpleDividerItemDecoration;
        recyclerView.addItemDecoration(simpleDividerItemDecoration);
        VerticalListAdapter verticalListAdapter = new VerticalListAdapter(new ArrayList(), null, iGAHandlerListener, customAction, i10, false);
        this.adapter = verticalListAdapter;
        recyclerView.setAdapter(verticalListAdapter);
        SFUtils.INSTANCE.setScrollObserverForImpression(customAction, recyclerView, null, null);
        if (ViewHolderFactory.TYPE_LIST_BIG.equals(ViewHolderFactory.getViewType(i10)) || ViewHolderFactory.TYPE_LINE_LINK_DISPLAY.equals(ViewHolderFactory.getViewType(i10))) {
            if ("v1".equals(getStorefrontUIType())) {
                updateHeaderForV1();
                setupVHForHomeRevampV3();
            } else if ("v2".equals(getStorefrontUIType())) {
                updateWidgetForV2AndDark(layoutLineListDisplayBinding);
            }
        }
    }

    private void checkAndSetHomeExp() {
        if ("v1".equalsIgnoreCase(getStorefrontUIType())) {
            androidx.databinding.Gyx10a gyx10a = this.mBinding.headerViewStubV1;
            if (gyx10a.rjljd6i() != null && !gyx10a.zPJpxWz()) {
                gyx10a.rjljd6i().inflate();
            }
            if (this.mBinding.headerViewStubV1.dUI84() instanceof WidgetHeaderLayoutV1BindingImpl) {
                WidgetHeaderLayoutV1BindingImpl widgetHeaderLayoutV1BindingImpl = (WidgetHeaderLayoutV1BindingImpl) this.mBinding.headerViewStubV1.dUI84();
                ViewGroup.LayoutParams layoutParams = widgetHeaderLayoutV1BindingImpl.getRoot().getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = p497q7.LNd998w.osx7Pl0E(0);
                }
                WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
                widgetUtil.setWidgetContainerPadding(widgetHeaderLayoutV1BindingImpl.accClParent, -1.0f, -1.0f, -1.0f, p497q7.LNd998w.osx7Pl0E(2));
                ViewGroup.LayoutParams layoutParams2 = widgetHeaderLayoutV1BindingImpl.clearText.getLayoutParams();
                if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                    ((ViewGroup.MarginLayoutParams) layoutParams2).setMarginEnd(0);
                }
                HomeRevampV3 homeRevampV3 = HomeRevampV3.INSTANCE;
                homeRevampV3.setTitleStyle(widgetHeaderLayoutV1BindingImpl.titleText, getmCustomAction());
                if (ViewHolderFactory.TYPE_LINE_LINK_DISPLAY.equals(ViewHolderFactory.getViewType(this.widgetType))) {
                    widgetHeaderLayoutV1BindingImpl.titleText.setMinLines(1);
                    widgetHeaderLayoutV1BindingImpl.titleText.setMaxLines(2);
                }
                homeRevampV3.setHeaderCtaStyle(widgetHeaderLayoutV1BindingImpl.clearText, getmCustomAction());
                SFBaseImageView sFBaseImageView = widgetHeaderLayoutV1BindingImpl.viewTabImage;
                sFBaseImageView.setForeground(widgetUtil.setCustomForeground(sFBaseImageView.getContext(), Integer.valueOf(p497q7.LNd998w.osx7Pl0E(0)), this.customAction));
            }
        }
    }

    private ConstraintLayout getBottomViewAllContainer() {
        LytViewAllBottomBinding lytViewAllBottomBinding = this.bottomViewAllBinding;
        if (lytViewAllBottomBinding != null) {
            return lytViewAllBottomBinding.accViewAllBottomContainer;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateWidgetForV2AndDark$0(ViewStub viewStub, View view) {
        this.widgetHeaderLayoutBinding = (WidgetHeaderLayoutBinding) this.mBinding.headerViewStub.dUI84();
        ((ConstraintLayout.LayoutParams) this.mBinding.popularSearchRv.getLayoutParams()).zPJpxWz = viewStub.getId();
        WidgetHeaderLayoutBinding widgetHeaderLayoutBinding = this.widgetHeaderLayoutBinding;
        if (widgetHeaderLayoutBinding != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) widgetHeaderLayoutBinding.title.getLayoutParams();
            marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, 0);
            WidgetUtil.INSTANCE.setWidgetContainerPadding(this.widgetHeaderLayoutBinding.accClParent, -1.0f, -1.0f, -1.0f, 0.0f);
        }
    }

    private void restoreLineLinkDisplayGuidelinesForNoBorder() {
        this.mBinding.glTop.setGuidelineBegin(HomeRevampV3.INSTANCE.getSPACE_TITLE_TOP());
        int dimensionPixelSize = getContext().getResources().getDimensionPixelSize(R.dimen.wLeftRightPadding);
        this.mBinding.glStart.setGuidelineBegin(dimensionPixelSize);
        this.mBinding.glEnd.setGuidelineEnd(dimensionPixelSize);
    }

    private void setLineLinkContentUnderShimmerVisible(boolean z10) {
        int i10 = z10 ? 0 : 8;
        this.mBinding.popularSearchRv.setVisibility(i10);
        this.mBinding.dataViewGroup.setVisibility(i10);
        if (this.mBinding.headerViewStubV1.zPJpxWz() && this.mBinding.headerViewStubV1.oZ7qYn() != null) {
            this.mBinding.headerViewStubV1.oZ7qYn().setVisibility(i10);
        }
        if (!this.mBinding.headerViewStub.zPJpxWz() || this.mBinding.headerViewStub.oZ7qYn() == null) {
            return;
        }
        this.mBinding.headerViewStub.oZ7qYn().setVisibility(i10);
    }

    private void setPopularSearchRvOwnsParentBottom(boolean z10) {
        if (this.recyclerView.getLayoutParams() instanceof ConstraintLayout.LayoutParams) {
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.recyclerView.getLayoutParams();
            layoutParams.q1ORKN = z10 ? 0 : -1;
            if (z10) {
                ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = 0;
            }
            this.recyclerView.setLayoutParams(layoutParams);
        }
    }

    private void setupLineLinkShimmerPalette() {
        if (getContext() == null || this.mBinding == null) {
            return;
        }
        int iResolveColor = SFPaletteUtility.resolveColor(getContext(), SFPaletteUtility.createSfBgColor(SFPalette.BG.SHIMMER_PILL_COLOR_NEW, R.color.sf_white, null, getmCustomAction()));
        this.mBinding.shimmerLl.setBackgroundTintList(null);
        this.mBinding.shimmerLl.setBackgroundResource(R.drawable.sf_line_link_display_shimmer);
        this.mBinding.shimmerLl.setBackgroundTintList(ColorStateList.valueOf(iResolveColor));
    }

    private void updateBottomViewAllForLineLinkDisplay(net.one97.storefront.modal.sfcommon.View view) {
        if (ViewHolderFactory.TYPE_LINE_LINK_DISPLAY.equalsIgnoreCase(view.getType())) {
            ViewTab viewTab = view.getViewTab();
            if (viewTab == null || !"bottom".equalsIgnoreCase(viewTab.getPosition()) || !BottomViewAllCtaHelper.shouldShow(viewTab)) {
                BottomViewAllCtaHelper.hide(getBottomViewAllContainer());
                setPopularSearchRvOwnsParentBottom(true);
                return;
            }
            LytViewAllBottomBinding lytViewAllBottomBindingEnsureInflated = BottomViewAllCtaHelper.ensureInflated(this.mBinding.accViewAllBottomContainer, this.bottomViewAllBinding, view, this);
            if (lytViewAllBottomBindingEnsureInflated == null) {
                return;
            }
            this.bottomViewAllBinding = lytViewAllBottomBindingEnsureInflated;
            BottomViewAllCtaHelper.bind(lytViewAllBottomBindingEnsureInflated, viewTab, getContext(), this.customAction);
            setPopularSearchRvOwnsParentBottom(false);
            BottomViewAllCtaHelper.anchorBelowAndOwnParentBottom(this.bottomViewAllBinding.accViewAllBottomContainer, R.id.popular_search_rv, p497q7.LNd998w.osx7Pl0E(16));
        }
    }

    private void updateHeaderForV1() {
        LogUtils.d("VerticalListWidgetVH", "updateHeaderForV1: Starting inflation");
        androidx.databinding.Gyx10a gyx10a = this.mBinding.headerViewStubV1;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("updateHeaderForV1: viewStub null? ");
        sb2.append(gyx10a.rjljd6i() == null);
        LogUtils.d("VerticalListWidgetVH", sb2.toString());
        LogUtils.d("VerticalListWidgetVH", "updateHeaderForV1: isInflated? " + gyx10a.zPJpxWz());
        if (gyx10a.rjljd6i() == null || gyx10a.zPJpxWz()) {
            return;
        }
        try {
            gyx10a.rjljd6i().inflate();
            LogUtils.d("VerticalListWidgetVH", "updateHeaderForV1: ViewStub inflated successfully");
        } catch (Exception e10) {
            LogUtils.e("VerticalListWidgetVH", "updateHeaderForV1: Error inflating ViewStub", e10);
        }
    }

    private void updateLineLinkDisplayHeaderForBottomViewTab(net.one97.storefront.modal.sfcommon.View view) {
        ViewTab viewTab;
        if (ViewHolderFactory.TYPE_LINE_LINK_DISPLAY.equalsIgnoreCase(view.getType()) && (this.mBinding.headerViewStubV1.dUI84() instanceof WidgetHeaderLayoutV1BindingImpl) && (viewTab = view.getViewTab()) != null && "bottom".equalsIgnoreCase(viewTab.getPosition())) {
            WidgetHeaderLayoutV1BindingImpl widgetHeaderLayoutV1BindingImpl = (WidgetHeaderLayoutV1BindingImpl) this.mBinding.headerViewStubV1.dUI84();
            widgetHeaderLayoutV1BindingImpl.clearText.setVisibility(8);
            widgetHeaderLayoutV1BindingImpl.viewTabImage.setVisibility(8);
        }
    }

    private void updateLineLinkDisplayItemDivider(net.one97.storefront.modal.sfcommon.View view) {
        ViewTab viewTab;
        boolean z10 = false;
        if (view != null && ViewHolderFactory.TYPE_LINE_LINK_DISPLAY.equalsIgnoreCase(view.getType()) && (viewTab = view.getViewTab()) != null && "bottom".equalsIgnoreCase(viewTab.getPosition())) {
            z10 = true;
        }
        this.dividerItemDecoration.setShowDividerAfterLastItem(z10);
        this.recyclerView.invalidateItemDecorations();
        this.recyclerView.requestLayout();
    }

    private void updateWidgetForV2AndDark(LayoutLineListDisplayBinding layoutLineListDisplayBinding) {
        WidgetUtil.INSTANCE.setWidgetContainerMargin(layoutLineListDisplayBinding.rootView, 0.0f, 0.0f, 0.0f, 0.0f);
        layoutLineListDisplayBinding.glStart.setGuidelineBegin(0);
        layoutLineListDisplayBinding.glTop.setGuidelineBegin(0);
        layoutLineListDisplayBinding.glBottom.setGuidelineEnd(0);
        layoutLineListDisplayBinding.glEnd.setGuidelineEnd(0);
        this.mBinding.headerViewStub.q1ORKN(new ViewStub.OnInflateListener() { // from class: net.one97.storefront.view.viewholder.X7A0Z9c
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view) {
                this.eszJ2B0a.lambda$updateWidgetForV2AndDark$0(viewStub, view);
            }
        });
        androidx.databinding.Gyx10a gyx10a = this.mBinding.headerViewStub;
        if (gyx10a.rjljd6i() == null || gyx10a.zPJpxWz()) {
            return;
        }
        gyx10a.rjljd6i().inflate();
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(net.one97.storefront.modal.sfcommon.View view) {
        boolean z10;
        super.doBinding(view);
        if (ViewHolderFactory.TYPE_LIST_BIG.equals(view.getType()) || ViewHolderFactory.TYPE_LINE_LINK_DISPLAY.equals(view.getType())) {
            LogUtils.d("VerticalListWidgetVH", "Constructor: Widget type condition met");
            if ("v1".equals(getStorefrontUIType())) {
                LogUtils.d("VerticalListWidgetVH", "Constructor: UI_TYPE_V1 condition met");
                updateHeaderForV1();
            }
        }
        LogUtils.d("VerticalListWidgetVH", "doBinding: Starting with view type=" + view.getType());
        boolean z11 = Boolean.TRUE.equals(view.getStateMap().get(SFConstants.SHOW_SHIMMER)) && view.getType().equalsIgnoreCase(ViewHolderFactory.TYPE_LINE_LINK_DISPLAY);
        if (z11) {
            LogUtils.d("VerticalListWidgetVH", "doBinding: Showing shimmer");
            setupLineLinkShimmerPalette();
            this.mBinding.shimmerLayout.setVisibility(0);
            this.mBinding.shimmerLayout.yxejkub();
            setLineLinkContentUnderShimmerVisible(false);
            this.adapter.setItems(new ArrayList(), view);
            BottomViewAllCtaHelper.hide(getBottomViewAllContainer());
            setPopularSearchRvOwnsParentBottom(true);
            updateLineLinkDisplayItemDivider(null);
        } else {
            LogUtils.d("VerticalListWidgetVH", "doBinding: Hiding shimmer");
            this.mBinding.shimmerLayout.setVisibility(8);
            setLineLinkContentUnderShimmerVisible(true);
            this.mBinding.shimmerLayout.mTWLV();
            this.adapter.setItems(view.getItems(), view);
            this.mBinding.setVariable(BR.view, view);
            this.mBinding.setHandler(this);
            if (!"v2".equalsIgnoreCase(getStorefrontUIType())) {
                if (view.getmMetaLayout() != null) {
                    WidgetUtil.INSTANCE.updateContainerBackGround(view, getContext(), this.mBinding.rootView, R.color.sf_white, getmCustomAction());
                    z10 = true;
                } else {
                    this.mBinding.rootView.setBackground(null);
                    z10 = false;
                }
                WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
                boolean z12 = this.isBorderApplied;
                LayoutLineListDisplayBinding layoutLineListDisplayBinding = this.mBinding;
                widgetUtil.adjustGuideLinesForBorder(z10, z12, layoutLineListDisplayBinding.glTop, layoutLineListDisplayBinding.glBottom, layoutLineListDisplayBinding.glStart, layoutLineListDisplayBinding.glEnd);
                if (!z10 && ViewHolderFactory.TYPE_LINE_LINK_DISPLAY.equals(ViewHolderFactory.getViewType(this.widgetType))) {
                    restoreLineLinkDisplayGuidelinesForNoBorder();
                }
                boolean z13 = this.isBorderApplied;
                if (z10 != z13) {
                    this.isBorderApplied = !z13;
                }
            } else if (view.getmMetaLayout() != null) {
                if (view.getmMetaLayout().getBgColor() != null) {
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setColor(SFSColorUtils.getParsedColor(view.getmMetaLayout().getBgColor(), this.mBinding.rootView.getContext(), R.color.sf_white));
                    this.mBinding.rootView.setBackground(gradientDrawable);
                }
                if (!ViewHolderFactory.TYPE_LINE_LINK_DISPLAY.equalsIgnoreCase(view.getType()) || view.getmMetaLayout().getSeparatorTop() == null) {
                    this.mBinding.dividerTop.setVisibility(8);
                } else {
                    this.mBinding.dividerTop.setVisibility(0);
                    this.mBinding.dividerTop.setBackgroundColor(SFSColorUtils.getParsedColor(view.getmMetaLayout().getSeparatorTop(), getContext(), fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), R.color.transparent)));
                }
                if (!ViewHolderFactory.TYPE_LINE_LINK_DISPLAY.equalsIgnoreCase(view.getType()) || view.getmMetaLayout().getSeparatorBottom() == null) {
                    this.mBinding.dividerTop.setVisibility(8);
                } else {
                    this.mBinding.dividerBottom.setVisibility(0);
                    this.mBinding.dividerBottom.setBackgroundColor(SFSColorUtils.getParsedColor(view.getmMetaLayout().getSeparatorBottom(), getContext(), fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), R.color.transparent)));
                }
            }
            setGAData(view.getGaData());
            updateBottomViewAllForLineLinkDisplay(view);
            updateLineLinkDisplayItemDivider(view);
        }
        if (z11) {
            setLineLinkContentUnderShimmerVisible(false);
            return;
        }
        this.mBinding.executePendingBindings();
        checkAndSetHomeExp();
        updateLineLinkDisplayHeaderForBottomViewTab(view);
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void setupVHForHomeRevampV3() {
        super.setupVHForHomeRevampV3();
        this.mBinding.glTop.setGuidelineBegin(HomeRevampV3.INSTANCE.getSPACE_TITLE_TOP());
        if (ViewHolderFactory.TYPE_LIST_BIG.equals(ViewHolderFactory.getViewType(this.widgetType))) {
            WidgetUtil.INSTANCE.setWidgetContainerMargin(this.recyclerView, -1.0f, p497q7.LNd998w.osx7Pl0E(8), -1.0f, p497q7.LNd998w.osx7Pl0E(4));
        } else if (ViewHolderFactory.TYPE_LINE_LINK_DISPLAY.equals(ViewHolderFactory.getViewType(this.widgetType))) {
            WidgetUtil.INSTANCE.setWidgetContainerMargin(this.recyclerView, -1.0f, p497q7.LNd998w.osx7Pl0E(16), -1.0f, -1.0f);
        }
    }
}
