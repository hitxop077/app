package net.one97.storefront.view.viewholder;

import android.content.res.Resources;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.R;
import net.one97.storefront.databinding.ItemPortrait3xnBinding;
import net.one97.storefront.databinding.LayoutWidgetWithBorderBinding;
import net.one97.storefront.databinding.OptimizeLytRootRvBinding;
import net.one97.storefront.databinding.WidgetHeaderLayoutV1BindingImpl;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.listeners.SFHybridAdapterListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.ItemViewHolderFactory;
import net.one97.storefront.utils.SFPreInflateLayoutManager;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.adapter.SFHybridRVAdapter;
import net.one97.storefront.view.decoration.ItemMarginDecorationWithDifferentSpacing;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class HomePortraitVH extends BaseHorizontalVH {
    private static final int DEFAULT_COLUMN_COUNT = 3;
    private boolean isBorderApplied;
    private boolean portrait3xnV1LayoutApplied;
    private RecyclerView rv;
    private String type;
    private final androidx.databinding.VI3TfJlk viewDataBinding;

    /* JADX INFO: compiled from: Obfuscated */
    public static class SFHybridListenerImpl implements SFHybridAdapterListener {
        @Override // net.one97.storefront.listeners.SFHybridAdapterListener
        public void bindViewHolder(SFBaseViewHolder sFBaseViewHolder, Item item, int i10) {
            if ((sFBaseViewHolder.getmChildBinding() instanceof ItemPortrait3xnBinding) && ViewHolderFactory.parseViewType(ViewHolderFactory.TYPE_GRID_PORTRAIT_3XN) == getItemViewType(item).intValue()) {
                ((ItemPortrait3xnBinding) sFBaseViewHolder.getmChildBinding()).one.parentVH = sFBaseViewHolder;
            }
        }

        @Override // net.one97.storefront.listeners.SFHybridAdapterListener
        public void createViewHolder(SFBaseViewHolder sFBaseViewHolder, ViewGroup viewGroup, int i10) {
            if (sFBaseViewHolder.getmChildBinding() instanceof ItemPortrait3xnBinding) {
                ((ItemPortrait3xnBinding) sFBaseViewHolder.getmChildBinding()).one.parentVH = sFBaseViewHolder;
            }
        }

        @Override // net.one97.storefront.listeners.SFHybridAdapterListener
        public String getClassType() {
            return "";
        }

        @Override // net.one97.storefront.listeners.SFHybridAdapterListener
        public Integer getItemViewType(Item item) {
            return Integer.valueOf(ViewHolderFactory.getViewType(item.getParentType()));
        }

        @Override // net.one97.storefront.listeners.SFHybridAdapterListener
        public String getItemViewTypeInString(int i10) {
            return ViewHolderFactory.getViewType(i10);
        }

        private SFHybridListenerImpl() {
        }
    }

    public HomePortraitVH(androidx.databinding.VI3TfJlk vI3TfJlk, final IGAHandlerListener iGAHandlerListener, final CustomAction customAction, int i10) {
        super(vI3TfJlk, iGAHandlerListener, customAction);
        this.isBorderApplied = true;
        this.portrait3xnV1LayoutApplied = false;
        this.viewDataBinding = vI3TfJlk;
        this.type = ViewHolderFactory.getViewType(i10);
        if (vI3TfJlk instanceof OptimizeLytRootRvBinding) {
            OptimizeLytRootRvBinding optimizeLytRootRvBinding = (OptimizeLytRootRvBinding) vI3TfJlk;
            this.rv = optimizeLytRootRvBinding.accRvThinBanner;
            if ("v2".equals(getStorefrontUIType())) {
                updatePortrait3xnForV2AndDark((OptimizeLytRootRvBinding) vI3TfJlk);
            } else if (isPortrait3xnV1Layout()) {
                applyPortrait3xnHomeRevampV3(optimizeLytRootRvBinding);
            } else if (ViewHolderFactory.TYPE_GRID_PORTRAIT_3XN.equalsIgnoreCase(this.type)) {
                optimizeLytRootRvBinding.viewName.setTextSize(1, 20.0f);
                optimizeLytRootRvBinding.viewName.setTypeface(p016ad.AAnYcst.eszJ2B0a.eszJ2B0a(getContext(), p016ad.MY3jR.INTER_BOLD));
            }
        } else if (vI3TfJlk instanceof LayoutWidgetWithBorderBinding) {
            this.rv = ((LayoutWidgetWithBorderBinding) vI3TfJlk).accRv;
            updateHeaderForV1(customAction);
            setupVHForHomeRevampV3();
        }
        configureRv(this.rv, iGAHandlerListener, new SFHybridListenerImpl(), customAction);
        ViewHolderFactory.triggerChildPreLayoutManager(this.rv, i10, customAction, this.type, new SFPreInflateLayoutManager.ItemVHListener() { // from class: net.one97.storefront.view.viewholder.I1KGSb0S
            @Override // net.one97.storefront.utils.SFPreInflateLayoutManager.ItemVHListener
            public final SFBaseViewHolder getItemVH(int i11, androidx.databinding.VI3TfJlk vI3TfJlk2) {
                return this.eszJ2B0a.lambda$new$0(iGAHandlerListener, customAction, i11, vI3TfJlk2);
            }
        });
    }

    private void applyPortrait3xnHomeRevampV3(OptimizeLytRootRvBinding optimizeLytRootRvBinding) {
        HomeRevampV3.applyPortrait3xnRoot(optimizeLytRootRvBinding.getRoot(), optimizeLytRootRvBinding.accLlParent, optimizeLytRootRvBinding.headerRow, optimizeLytRootRvBinding.viewName, optimizeLytRootRvBinding.viewAll, optimizeLytRootRvBinding.accRvThinBanner, getmCustomAction(), null);
    }

    private void applyPortrait3xnInlineViewAllVisibility(OptimizeLytRootRvBinding optimizeLytRootRvBinding, View view) {
        if (!isPortrait3xnV1Layout() || view == null) {
            return;
        }
        optimizeLytRootRvBinding.viewAll.setVisibility(!checkWidgetHeaderVisibility(view) && HomeRevampV3.shouldShowInlineViewTabV3(view) ? 0 : 8);
    }

    private void configureRv(RecyclerView recyclerView, IGAHandlerListener iGAHandlerListener, SFHybridListenerImpl sFHybridListenerImpl, CustomAction customAction) {
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        int itemLeftMargin = (int) widgetUtil.getItemLeftMargin();
        int itemLeftMargin2 = (int) widgetUtil.getItemLeftMargin();
        if (ViewHolderFactory.TYPE_GRID_PORTRAIT_3XN.equalsIgnoreCase(this.type)) {
            recyclerView.addItemDecoration(new ItemMarginDecorationWithDifferentSpacing(3, (int) getContext().getResources().getDimension(R.dimen.dimen_12dp), (int) getContext().getResources().getDimension(R.dimen.dimen_24dp)));
        } else if ("v2".equalsIgnoreCase(getStorefrontUIType()) && (this.viewDataBinding instanceof OptimizeLytRootRvBinding)) {
            recyclerView.addItemDecoration(new ItemMarginDecorationWithDifferentSpacing(3, (int) widgetUtil.getWLeftRightMarginV2(), itemLeftMargin2));
        } else if (!"v1".equalsIgnoreCase(getStorefrontUIType())) {
            recyclerView.addItemDecoration(new ItemMarginDecorationWithDifferentSpacing(3, itemLeftMargin, itemLeftMargin2));
        } else if (!ViewHolderFactory.TYPE_PORTRAIT_3XN.equalsIgnoreCase(this.type)) {
            recyclerView.addItemDecoration(new ItemMarginDecorationWithDifferentSpacing(3, (int) getContext().getResources().getDimension(R.dimen.dimen_12dp), (int) getContext().getResources().getDimension(R.dimen.dimen_24dp)));
        }
        recyclerView.setNestedScrollingEnabled(false);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.viewDataBinding.getRoot().getContext(), 3, 1, false);
        CustomActionHelper.INSTANCE.configurePooling(recyclerView, gridLayoutManager, customAction, this.type, true);
        recyclerView.setLayoutManager(gridLayoutManager);
        recyclerView.setAdapter(new SFHybridRVAdapter(iGAHandlerListener, sFHybridListenerImpl, customAction));
    }

    private void inflateHeaderForV1(LayoutWidgetWithBorderBinding layoutWidgetWithBorderBinding, CustomAction customAction) {
        androidx.databinding.Gyx10a gyx10a = layoutWidgetWithBorderBinding.headerViewStubV1;
        if (gyx10a.rjljd6i() != null && !gyx10a.zPJpxWz()) {
            gyx10a.rjljd6i().inflate();
        }
        if (layoutWidgetWithBorderBinding.headerViewStubV1.dUI84() instanceof WidgetHeaderLayoutV1BindingImpl) {
            WidgetHeaderLayoutV1BindingImpl widgetHeaderLayoutV1BindingImpl = (WidgetHeaderLayoutV1BindingImpl) layoutWidgetWithBorderBinding.headerViewStubV1.dUI84();
            ViewGroup.LayoutParams layoutParams = widgetHeaderLayoutV1BindingImpl.getRoot().getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = p497q7.LNd998w.osx7Pl0E(0);
            }
            WidgetUtil.INSTANCE.setWidgetContainerPadding(widgetHeaderLayoutV1BindingImpl.accClParent, -1.0f, -1.0f, -1.0f, p497q7.LNd998w.osx7Pl0E(2));
            ViewGroup.LayoutParams layoutParams2 = widgetHeaderLayoutV1BindingImpl.clearText.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams2).setMarginEnd(0);
            }
            HomeRevampV3 homeRevampV3 = HomeRevampV3.INSTANCE;
            homeRevampV3.setTitleStyle(widgetHeaderLayoutV1BindingImpl.titleText, getmCustomAction());
            homeRevampV3.setHeaderCtaStyle(widgetHeaderLayoutV1BindingImpl.clearText, getmCustomAction());
        }
    }

    private boolean isPortrait3xnV1Layout() {
        return ViewHolderFactory.TYPE_PORTRAIT_3XN.equalsIgnoreCase(this.type) && "v1".equalsIgnoreCase(getStorefrontUIType()) && (this.viewDataBinding instanceof OptimizeLytRootRvBinding);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ SFBaseViewHolder lambda$new$0(IGAHandlerListener iGAHandlerListener, CustomAction customAction, int i10, androidx.databinding.VI3TfJlk vI3TfJlk) {
        return ItemViewHolderFactory.getSFItemRVViewHolder(this.rv, this.type, iGAHandlerListener, customAction, "", vI3TfJlk);
    }

    private void setBGColor(View view, android.view.View view2) {
        if (view.getmMetaLayout() == null || TextUtils.isEmpty(view.getmMetaLayout().getBgColor())) {
            return;
        }
        view2.setBackgroundColor(SFSColorUtils.getParsedColor(view.getmMetaLayout().getBgColor(), view2.getContext(), WidgetUtil.INSTANCE.getDefaultBGColor()));
    }

    private void setBgAndBorder(View view, LayoutWidgetWithBorderBinding layoutWidgetWithBorderBinding) {
        WidgetUtil.INSTANCE.updateContainerBackGround(view, getContext(), layoutWidgetWithBorderBinding.accLlParent, R.color.sf_white, getmCustomAction());
    }

    private void updateAdapter(RecyclerView.GU39Hcg gU39Hcg, View view) {
        if (gU39Hcg instanceof SFHybridRVAdapter) {
            ((SFHybridRVAdapter) gU39Hcg).updateData(view, view.getItems());
        }
    }

    private void updateHeaderForV1(CustomAction customAction) {
        androidx.databinding.VI3TfJlk vI3TfJlk = this.viewDataBinding;
        if (vI3TfJlk instanceof LayoutWidgetWithBorderBinding) {
            inflateHeaderForV1((LayoutWidgetWithBorderBinding) vI3TfJlk, customAction);
        }
    }

    private void updatePortrait3xnForV2AndDark(OptimizeLytRootRvBinding optimizeLytRootRvBinding) {
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        widgetUtil.setWidgetContainerPadding(optimizeLytRootRvBinding.accLlParent, widgetUtil.getWLeftRightMarginV2(), widgetUtil.getWTopBottomNonBorderedNonBannerMarginV2(), widgetUtil.getWLeftRightMarginV2(), widgetUtil.getWTopBottomNonBorderedNonBannerMarginV2());
        androidx.databinding.Gyx10a gyx10a = ((OptimizeLytRootRvBinding) this.viewDataBinding).headerViewStub;
        if (gyx10a.rjljd6i() == null || gyx10a.zPJpxWz()) {
            return;
        }
        gyx10a.rjljd6i().inflate();
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(View view) {
        WidgetHeaderLayoutV1BindingImpl widgetHeaderLayoutV1BindingImpl;
        super.doBinding(view);
        if (this.viewDataBinding != null) {
            updateAdapter(this.rv.getAdapter(), view);
            androidx.databinding.VI3TfJlk vI3TfJlk = this.viewDataBinding;
            if (vI3TfJlk instanceof OptimizeLytRootRvBinding) {
                if ("v1".equals(getStorefrontUIType())) {
                    WidgetUtil.INSTANCE.updateContainerBackGround(view, getContext(), ((OptimizeLytRootRvBinding) this.viewDataBinding).accLlParent, R.color.sf_white, getmCustomAction());
                } else {
                    setBGColor(view, ((OptimizeLytRootRvBinding) this.viewDataBinding).accLlParent);
                }
                ((OptimizeLytRootRvBinding) this.viewDataBinding).setView(view);
                ((OptimizeLytRootRvBinding) this.viewDataBinding).setHandler(this);
            } else if (vI3TfJlk instanceof LayoutWidgetWithBorderBinding) {
                setBgAndBorder(view, (LayoutWidgetWithBorderBinding) vI3TfJlk);
                ((LayoutWidgetWithBorderBinding) this.viewDataBinding).setView(view);
                ((LayoutWidgetWithBorderBinding) this.viewDataBinding).setHandler(this);
            }
            this.viewDataBinding.executePendingBindings();
            if (isPortrait3xnV1Layout()) {
                android.view.View root = ((OptimizeLytRootRvBinding) this.viewDataBinding).getRoot();
                androidx.databinding.VI3TfJlk vI3TfJlk2 = this.viewDataBinding;
                HomeRevampV3.applyPortrait3xnRoot(root, ((OptimizeLytRootRvBinding) vI3TfJlk2).accLlParent, ((OptimizeLytRootRvBinding) vI3TfJlk2).headerRow, ((OptimizeLytRootRvBinding) vI3TfJlk2).viewName, ((OptimizeLytRootRvBinding) vI3TfJlk2).viewAll, ((OptimizeLytRootRvBinding) vI3TfJlk2).accRvThinBanner, getmCustomAction(), view);
                applyPortrait3xnInlineViewAllVisibility((OptimizeLytRootRvBinding) this.viewDataBinding, view);
                this.portrait3xnV1LayoutApplied = true;
            } else if (this.portrait3xnV1LayoutApplied) {
                androidx.databinding.VI3TfJlk vI3TfJlk3 = this.viewDataBinding;
                if (vI3TfJlk3 instanceof OptimizeLytRootRvBinding) {
                    OptimizeLytRootRvBinding optimizeLytRootRvBinding = (OptimizeLytRootRvBinding) vI3TfJlk3;
                    HomeRevampV3.clearPortrait3xnRoot(optimizeLytRootRvBinding.getRoot(), optimizeLytRootRvBinding.headerRow, optimizeLytRootRvBinding.viewName, optimizeLytRootRvBinding.viewAll, optimizeLytRootRvBinding.accRvThinBanner);
                    this.portrait3xnV1LayoutApplied = false;
                }
            }
            androidx.databinding.VI3TfJlk vI3TfJlk4 = this.viewDataBinding;
            if (!(vI3TfJlk4 instanceof LayoutWidgetWithBorderBinding) || (widgetHeaderLayoutV1BindingImpl = (WidgetHeaderLayoutV1BindingImpl) ((LayoutWidgetWithBorderBinding) vI3TfJlk4).headerViewStubV1.dUI84()) == null) {
                return;
            }
            HomeRevampV3.INSTANCE.setTitleStyle(widgetHeaderLayoutV1BindingImpl.titleText, getmCustomAction());
        }
    }

    @Override // net.one97.storefront.view.viewholder.BaseHorizontalVH
    public RecyclerView getRecyclerView() {
        return this.rv;
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void setupVHForHomeRevampV3() {
        super.setupVHForHomeRevampV3();
        androidx.databinding.VI3TfJlk vI3TfJlk = this.viewDataBinding;
        if (vI3TfJlk instanceof LayoutWidgetWithBorderBinding) {
            LayoutWidgetWithBorderBinding layoutWidgetWithBorderBinding = (LayoutWidgetWithBorderBinding) vI3TfJlk;
            layoutWidgetWithBorderBinding.glTop.setGuidelineBegin(HomeRevampV3.INSTANCE.getSPACE_TITLE_TOP());
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutWidgetWithBorderBinding.accRv.getLayoutParams();
            Resources resources = getContext().getResources();
            int i10 = R.dimen.dimen_12dp;
            marginLayoutParams.leftMargin = (int) resources.getDimension(i10);
            marginLayoutParams.topMargin = (int) getContext().getResources().getDimension(i10);
            marginLayoutParams.rightMargin = (int) getContext().getResources().getDimension(i10);
            marginLayoutParams.bottomMargin = (int) getContext().getResources().getDimension(R.dimen.dimen_16dp);
        }
    }
}
