package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Objects;
import net.one97.storefront.R;
import net.one97.storefront.databinding.OptimizeLytRootRvBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.adapter.SFItemRVAdapter;
import net.one97.storefront.view.adapter.SmartIconButtonAdapter;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class SFSmartIconButton extends SFItemVHWithRVV2 {
    private OptimizeLytRootRvBinding mBinding;
    private int spanCount;

    /* JADX INFO: compiled from: Obfuscated */
    public class MarginItemDecoration extends RecyclerView.U080F {
        int margin;
        int topMargin;

        public MarginItemDecoration(Context context) {
            boolean zIsSmartIconButtonV1New = HomeRevampV3.isSmartIconButtonV1New(SFSmartIconButton.this.getStorefrontUIType(), SFSmartIconButton.this.getmCustomAction());
            int iOsx7Pl0E = p497q7.LNd998w.osx7Pl0E(8);
            if (SFSmartIconButton.this.spanCount == 2 || SFSmartIconButton.this.spanCount == 2) {
                if (zIsSmartIconButtonV1New) {
                    this.margin = iOsx7Pl0E / 2;
                    this.topMargin = iOsx7Pl0E;
                    return;
                } else if ("v1".equalsIgnoreCase(SFSmartIconButton.this.getStorefrontUIType())) {
                    this.margin = ((int) context.getResources().getDimension(R.dimen.wLeftRightItemSpacing)) / 2;
                    this.topMargin = (int) context.getResources().getDimension(R.dimen.dimen_12dp);
                    return;
                } else {
                    if ("v2".equalsIgnoreCase(SFSmartIconButton.this.getStorefrontUIType())) {
                        this.margin = ((int) context.getResources().getDimension(R.dimen.wLeftRightItemSpacingV2_V2)) / 2;
                        this.topMargin = (int) context.getResources().getDimension(R.dimen.dimen_12dp);
                        return;
                    }
                    return;
                }
            }
            if (SFSmartIconButton.this.spanCount == 3) {
                if (zIsSmartIconButtonV1New) {
                    this.margin = iOsx7Pl0E / 2;
                    this.topMargin = iOsx7Pl0E;
                } else if ("v1".equalsIgnoreCase(SFSmartIconButton.this.getStorefrontUIType())) {
                    this.topMargin = (int) context.getResources().getDimension(R.dimen.dimen_12dp);
                    this.margin = (int) context.getResources().getDimension(R.dimen.dimen_4dp);
                } else if ("v2".equalsIgnoreCase(SFSmartIconButton.this.getStorefrontUIType())) {
                    Resources resources = context.getResources();
                    int i10 = R.dimen.dimen_6dp;
                    this.topMargin = (int) resources.getDimension(i10);
                    this.margin = ((int) context.getResources().getDimension(i10)) / 2;
                }
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.U080F
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.IMpOqqn iMpOqqn) {
            super.getItemOffsets(rect, view, recyclerView, iMpOqqn);
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            rect.top = 0;
            if (SFSmartIconButton.this.spanCount != 3) {
                if (SFSmartIconButton.this.spanCount == 2 || SFSmartIconButton.this.spanCount == 2) {
                    if (childAdapterPosition % 2 == 0) {
                        rect.right = this.margin;
                    } else {
                        rect.left = this.margin;
                    }
                    if (childAdapterPosition > 1) {
                        rect.top = this.topMargin;
                        return;
                    }
                    return;
                }
                return;
            }
            int i10 = childAdapterPosition % 3;
            if (i10 == 0) {
                rect.right = this.margin;
            } else if (i10 == 1) {
                int i11 = this.margin;
                rect.left = i11;
                rect.right = i11;
            } else {
                rect.left = this.margin;
            }
            if (childAdapterPosition > 2) {
                rect.top = this.topMargin;
            }
        }
    }

    public SFSmartIconButton(OptimizeLytRootRvBinding optimizeLytRootRvBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(optimizeLytRootRvBinding, iGAHandlerListener, customAction);
        this.mBinding = optimizeLytRootRvBinding;
        if ("v2".equals(getStorefrontUIType())) {
            updateWidgetForV2AndDarkType(this.mBinding);
        } else {
            if (!HomeRevampV3.isSmartIconButtonV1New(getStorefrontUIType(), customAction)) {
                updateWidgetForV1(this.mBinding);
                return;
            }
            View root = this.mBinding.getRoot();
            OptimizeLytRootRvBinding optimizeLytRootRvBinding2 = this.mBinding;
            HomeRevampV3.applySmartIconButtonRoot(root, optimizeLytRootRvBinding2.accRvThinBanner, optimizeLytRootRvBinding2.viewName, customAction, null);
        }
    }

    private void updateWidgetForV1(OptimizeLytRootRvBinding optimizeLytRootRvBinding) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) optimizeLytRootRvBinding.viewName.getLayoutParams();
        marginLayoutParams.bottomMargin = (int) optimizeLytRootRvBinding.viewName.getContext().getResources().getDimension(R.dimen.dimen_12dp);
        optimizeLytRootRvBinding.viewName.setLayoutParams(marginLayoutParams);
    }

    private void updateWidgetForV2AndDarkType(OptimizeLytRootRvBinding optimizeLytRootRvBinding) {
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        widgetUtil.setWidgetContainerPadding(optimizeLytRootRvBinding.accLlParent, widgetUtil.getWLeftRightMarginV2(), widgetUtil.getWTopBottomNonBorderedNonBannerMarginV2() * 2.0f, widgetUtil.getWLeftRightMarginV2(), 2.0f * widgetUtil.getWTopBottomNonBorderedNonBannerMarginV2());
        widgetUtil.updateWidgetTitleAsV2(optimizeLytRootRvBinding.viewName, true);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) optimizeLytRootRvBinding.viewName.getLayoutParams();
        marginLayoutParams.bottomMargin = (int) widgetUtil.getWTopBottomItemSpacingV2();
        optimizeLytRootRvBinding.viewName.setLayoutParams(marginLayoutParams);
        optimizeLytRootRvBinding.accRvThinBanner.setBackgroundResource(R.drawable.sf_rounded_corner_padding);
        androidx.databinding.Gyx10a gyx10a = optimizeLytRootRvBinding.headerViewStub;
        if (gyx10a.rjljd6i() == null || gyx10a.zPJpxWz()) {
            return;
        }
        gyx10a.rjljd6i().inflate();
    }

    @Override // net.one97.storefront.view.viewholder.SFItemVHWithRV
    public void addItemDecoration(RecyclerView recyclerView) {
        if (recyclerView.getItemDecorationCount() == 0) {
            recyclerView.addItemDecoration(new MarginItemDecoration(recyclerView.getContext()));
        } else {
            if (recyclerView.getLayoutManager() == null || !(recyclerView.getLayoutManager() instanceof GridLayoutManager) || ((GridLayoutManager) recyclerView.getLayoutManager()).getSpanCount() == this.spanCount) {
                return;
            }
            recyclerView.removeItemDecorationAt(0);
            recyclerView.addItemDecoration(new MarginItemDecoration(recyclerView.getContext()));
        }
    }

    @Override // net.one97.storefront.view.viewholder.SFItemVHWithRVV2, net.one97.storefront.view.viewholder.SFItemVHWithRV, net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(net.one97.storefront.modal.sfcommon.View view) {
        this.spanCount = 2;
        if (!view.mItems.isEmpty()) {
            if (view.mItems.size() % 3 == 0) {
                this.spanCount = 3;
            } else if (view.mItems.size() % 2 == 0) {
                this.spanCount = 2;
            }
        }
        for (int i10 = 0; i10 < view.mItems.size(); i10++) {
            Item item = view.mItems.get(i10);
            Objects.toString(item);
            if (item != null) {
                item.getStateMap().put(SFConstants.SPAN_SIZE, Integer.valueOf(this.spanCount));
            }
        }
        if ("v2".equalsIgnoreCase(getStorefrontUIType())) {
            WidgetUtil.INSTANCE.setBgAndRadiusV2(view, getContext(), this.mBinding.accLlParent, null);
        }
        super.doBinding(view);
        if (HomeRevampV3.isSmartIconButtonV1New(getStorefrontUIType(), getmCustomAction())) {
            View root = this.mBinding.getRoot();
            OptimizeLytRootRvBinding optimizeLytRootRvBinding = this.mBinding;
            HomeRevampV3.applySmartIconButtonRoot(root, optimizeLytRootRvBinding.accRvThinBanner, optimizeLytRootRvBinding.viewName, getmCustomAction(), view);
        }
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doRebinding(Bundle bundle, net.one97.storefront.modal.sfcommon.View view, SFBaseViewHolder.IParentListProvider iParentListProvider) {
        super.doRebinding(bundle, view, iParentListProvider);
    }

    @Override // net.one97.storefront.view.viewholder.SFItemVHWithRVV2, net.one97.storefront.view.viewholder.SFItemVHWithRV
    public SFItemRVAdapter getAdapter(net.one97.storefront.modal.sfcommon.View view) {
        if (view != null) {
            view.setGaData(getGAData());
        }
        return new SmartIconButtonAdapter(getIgaHandlerListener(), getSFItemVHCustomAction());
    }

    @Override // net.one97.storefront.view.viewholder.SFItemVHWithRV
    public RecyclerView.VI3TfJlk getLayoutManager(String str) {
        return new GridLayoutManager(this.mViewDataBinding.getRoot().getContext(), this.spanCount);
    }
}
