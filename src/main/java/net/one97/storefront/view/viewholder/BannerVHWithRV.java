package net.one97.storefront.view.viewholder;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.IntCompanionObject;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.common.ViewUtils;
import net.one97.storefront.customviews.DotsIndicatorDecoration;
import net.one97.storefront.databinding.LytBannerItemBinding;
import net.one97.storefront.databinding.LytBannerItemBindingImpl;
import net.one97.storefront.databinding.ParentStandardRvBinding;
import net.one97.storefront.databinding.ParentThinBannerRvBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.listeners.ITimerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.ExcludeFromJacocoGeneratedReport;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.ItemViewHolderFactory;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFHandler;
import net.one97.storefront.utils.SFPreInflateLayoutManager;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.adapter.BannerItemRVAdapter;
import net.one97.storefront.view.adapter.SFItemRVAdapter;
import net.one97.storefront.view.viewbindings.CommonViewBindings;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;
import net.one97.storefront.widgets.callback.LifeCycleModelListener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@ExcludeFromJacocoGeneratedReport
public class BannerVHWithRV extends SFItemVHWithRVV2 implements ITimerListener, androidx.lifecycle.XR9Xco {
    private static final int DEFAULT_DOTS_INDICATOR_GAP = 8;
    static HashSet<Integer> FULL_WDITH_BANNERS = new HashSet<Integer>() { // from class: net.one97.storefront.view.viewholder.BannerVHWithRV.1
        {
            add(Integer.valueOf(ViewHolderFactory.parseViewType(ViewHolderFactory.TYPE_BANNER_3_FULL_WIDTH)));
            add(Integer.valueOf(ViewHolderFactory.parseViewType(ViewHolderFactory.TYPE_BANNER_2_FULL_WIDTH)));
            add(Integer.valueOf(ViewHolderFactory.parseViewType(ViewHolderFactory.TYPE_H1_BANNER_FULL_WIDTH_CLASS)));
            add(Integer.valueOf(ViewHolderFactory.parseViewType(ViewHolderFactory.TYPE_H1_FULL_BANNER_FULL_WIDTH_CLASS)));
        }
    };
    private static final String TAG = "net.one97.storefront.view.viewholder.BannerVHWithRV";
    private static final int THIN_SMALL_V2_DOTS_INDICATOR_GAP = 14;
    private BannerItemRVAdapter adapter;
    private boolean isViewDetached;
    private int lastIndex;
    private SFHandler sfHandler;
    private int viewType;

    public BannerVHWithRV(androidx.databinding.VI3TfJlk vI3TfJlk, IGAHandlerListener iGAHandlerListener, CustomAction customAction, int i10) {
        super(vI3TfJlk, iGAHandlerListener, customAction);
        this.lastIndex = -1;
        this.isViewDetached = false;
        this.viewType = i10;
        if ("v2".equals(getStorefrontUIType())) {
            updateWidgetForV2AndDarkType();
        } else {
            setupVHForHomeRevampV3();
        }
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            SFUtils.INSTANCE.setScrollObserverForImpression(customAction, recyclerView, null, new Function2() { // from class: net.one97.storefront.view.viewholder.JQAVH
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return this.njNibPNp.lambda$new$0((RecyclerView) obj, (Integer) obj2);
                }
            });
        }
        LogUtils.d(TAG, "Constructor Created for Banner VH");
    }

    private void doRunnableWork(RecyclerView recyclerView) {
        int iFindFirstVisibleItemPosition;
        if (recyclerView != null) {
            try {
                if (!(recyclerView.getLayoutManager() instanceof LinearLayoutManager) || (iFindFirstVisibleItemPosition = ((LinearLayoutManager) recyclerView.getLayoutManager()).findFirstVisibleItemPosition()) == -1) {
                    return;
                }
                this.recyclerView.smoothScrollToPosition((iFindFirstVisibleItemPosition + 1) % (recyclerView.getAdapter() != null ? recyclerView.getAdapter().getItemCount() : IntCompanionObject.MAX_VALUE));
            } catch (Exception e10) {
                LogUtils.printStackTrace(e10);
            } catch (OutOfMemoryError e11) {
                LogUtils.printStackTrace(e11);
            }
        }
    }

    private long getSwipeDuration(View view) {
        if (view == null || view.getDwellTime() <= 0.0f) {
            return 6000L;
        }
        return ((long) view.getDwellTime()) * 1000;
    }

    private boolean isAutoSwipeEnabled(View view) {
        return getSwipeDuration(view) > 0 && isScrollRequire(view);
    }

    private boolean isLastPosInRange(int i10, List<Item> list) {
        return (list == null || i10 == -1 || i10 >= list.size()) ? false : true;
    }

    private boolean isScreenReaderOn(Context context) {
        AccessibilityManager accessibilityManager;
        return context != null && (accessibilityManager = (AccessibilityManager) context.getSystemService("accessibility")) != null && accessibilityManager.isEnabled() && accessibilityManager.isTouchExplorationEnabled();
    }

    private boolean isScrollRequire(View view) {
        return (view == null || !view.getAutoScroll() || isScreenReaderOn(this.itemView.getContext())) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$new$0(RecyclerView recyclerView, Integer num) {
        if (num.intValue() != 1) {
            return null;
        }
        LogUtils.d("SFHandler", "Disabling timer as user interacted manually.");
        stopScrolling();
        return null;
    }

    private boolean shouldTriggerPrepareChildPool(String str, SFPreInflateLayoutManager sFPreInflateLayoutManager) {
        return sFPreInflateLayoutManager != null && sFPreInflateLayoutManager.getPoolMap() != null && sFPreInflateLayoutManager.getPoolMap().containsKey(ViewHolderFactory.TYPE_BANNER_3) && str.equalsIgnoreCase(ViewHolderFactory.TYPE_BANNER_3) && getIgaHandlerListener() != null && getIgaHandlerListener().getClient() == 1006;
    }

    private void updateWidgetForV2AndDarkType() {
        androidx.databinding.VI3TfJlk vI3TfJlk = this.mViewDataBinding;
        if (vI3TfJlk instanceof ParentThinBannerRvBinding) {
            return;
        }
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        widgetUtil.setWidgetContainerPadding(((ParentStandardRvBinding) vI3TfJlk).accClParent, -1.0f, widgetUtil.getWTopBottomMarginV2(), -1.0f, widgetUtil.getWTopBottomMarginV2());
    }

    @Override // net.one97.storefront.view.viewholder.SFItemVHWithRVV2, net.one97.storefront.view.viewholder.SFItemVHWithRV, net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(View view) {
        LifeCycleModelListener lifeCycleOwnerListener;
        androidx.lifecycle.RkdvoZ lifeCycleOwner;
        if (view != null) {
            super.doBinding(view);
            if (this.mViewDataBinding instanceof ParentThinBannerRvBinding) {
                if (view.getmMetaLayout() == null || TextUtils.isEmpty(view.getmMetaLayout().getmBoundaryColor())) {
                    android.view.View view2 = ((ParentThinBannerRvBinding) this.mViewDataBinding).divider1;
                    Context context = getContext();
                    int i10 = R.color.color_E7F1F8;
                    view2.setBackgroundColor(context.getColor(i10));
                    ((ParentThinBannerRvBinding) this.mViewDataBinding).divider2.setBackgroundColor(getContext().getColor(i10));
                } else {
                    android.view.View view3 = ((ParentThinBannerRvBinding) this.mViewDataBinding).divider1;
                    String str = view.getmMetaLayout().getmBoundaryColor();
                    Context context2 = this.mViewDataBinding.getRoot().getContext();
                    int i11 = R.color.color_E7F1F8;
                    view3.setBackgroundColor(SFSColorUtils.getParsedColor(str, context2, i11));
                    ((ParentThinBannerRvBinding) this.mViewDataBinding).divider2.setBackgroundColor(SFSColorUtils.getParsedColor(view.getmMetaLayout().getmBoundaryColor(), this.mViewDataBinding.getRoot().getContext(), i11));
                }
            }
            RecyclerView.VI3TfJlk layoutManager = this.recyclerView.getLayoutManager();
            if (layoutManager != null && isLastPosInRange(view.getLastItemPosition(), getItems(view))) {
                layoutManager.scrollToPosition(view.getLastItemPosition());
            }
            LogUtils.d(TAG, "Banner VH Binding for " + view.getType() + " with pages" + view.getItems());
            view.getType();
            SFHandler sFHandlerInitAutoScrollNew = initAutoScrollNew(view, this.sfHandler, this, getSwipeDuration(view), isAutoSwipeEnabled(view));
            this.sfHandler = sFHandlerInitAutoScrollNew;
            this.isViewDetached = false;
            this.adapter.setSfHandler(sFHandlerInitAutoScrollNew);
            CustomAction customAction = ((SFItemVHWithRV) this).customAction;
            if (customAction == null || (lifeCycleOwnerListener = customAction.getLifeCycleOwnerListener()) == null || (lifeCycleOwner = lifeCycleOwnerListener.getLifeCycleOwner()) == null) {
                return;
            }
            lifeCycleOwner.getLifecycle().eszJ2B0a(this);
        }
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doRebinding(Bundle bundle, View view, SFBaseViewHolder.IParentListProvider iParentListProvider) {
        List<Item> list;
        String str = TAG;
        LogUtils.d(str, bundle.toString());
        if (!bundle.getBoolean(SFConstants.IS_GA_ONLY, false)) {
            SFConstants.logMsg("Do Rebinding called for Banner but payload is more than ga, will be rebinding full UI");
            LogUtils.d(str, "Rebind called for Banner with extra delta lastIndex -> " + this.lastIndex);
            super.doRebinding(bundle, view, iParentListProvider);
            return;
        }
        LogUtils.d(str, "Rebind called for Banner with GA only so just firing GA for " + this.lastIndex);
        int i10 = this.lastIndex;
        if (i10 == -1 || view == null || (list = view.mItems) == null || i10 < 0 || i10 >= list.size()) {
            SFConstants.logMsg("Do Rebinding called for Banner with GA only firing, impression for lastIndex = " + this.lastIndex + " not in range");
            return;
        }
        SFConstants.logMsg("Do Rebinding called for Banner with GA only firing, impression for lastIndex = " + this.lastIndex + "item detals = " + SFConstants.getItemDetails(view.mItems.get(this.lastIndex)));
        this.adapter.setData(view, view.mItems, view.getId());
        handleGAImpression(view.mItems.get(this.lastIndex), this.lastIndex);
        handleSnapForPosition(view, this.lastIndex, true);
    }

    @Override // net.one97.storefront.view.viewholder.SFItemVHWithRVV2, net.one97.storefront.view.viewholder.SFItemVHWithRV
    public SFItemRVAdapter getAdapter(View view) {
        if (view != null) {
            view.setGaData(getGAData());
            this.adapter = new BannerItemRVAdapter(view, getItems(view), getIgaHandlerListener(), view.getId(), ((SFItemVHWithRV) this).customAction);
        } else {
            this.adapter = new BannerItemRVAdapter(getMGAListener(), ((SFItemVHWithRV) this).customAction);
        }
        return this.adapter;
    }

    @Override // net.one97.storefront.view.viewholder.SFItemVHWithRV
    public DotsIndicatorDecoration getDotIndicator() {
        int dimensionPixelSize = this.mViewDataBinding.getRoot().getContext().getResources().getDimensionPixelSize(R.dimen.radius_banner);
        int dimensionPixelSize2 = this.mViewDataBinding.getRoot().getContext().getResources().getDimensionPixelSize(R.dimen.dimen_4dp);
        int iResolveColorInVH = resolveColorInVH(SFPalette.BG.BANNER_INDICATOR_ACTIVE, (String) null, R.color.blue);
        int parsedColor = SFSColorUtils.getParsedColor("", getContext(), R.color.color_66E5E5E5);
        androidx.databinding.VI3TfJlk vI3TfJlk = this.mViewDataBinding;
        return new DotsIndicatorDecoration(dimensionPixelSize, dimensionPixelSize2, 0, parsedColor, iResolveColorInVH, ViewUtils.convertDpToPixel(vI3TfJlk instanceof ParentThinBannerRvBinding ? 14 : 8, vI3TfJlk.getRoot().getContext()));
    }

    @Override // net.one97.storefront.listeners.ITimerListener
    public Activity getView() {
        CustomAction customAction = ((SFItemVHWithRV) this).customAction;
        if (customAction != null && customAction.getActivityListener() != null) {
            return ((SFItemVHWithRV) this).customAction.getActivityListener().getHostActivity();
        }
        if (this.recyclerView.getContext() instanceof Activity) {
            return (Activity) this.recyclerView.getContext();
        }
        return null;
    }

    @Override // net.one97.storefront.view.viewholder.SFItemVHWithRV
    /* JADX INFO: renamed from: handleSnapForPosition */
    public void lambda$setSnapHelper$0(View view, int i10) {
        handleSnapForPosition(view, i10, false);
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void initiateChildPreInflation(final String str) {
        this.recyclerView.setLayoutManager(new LinearLayoutManager(this.mViewDataBinding.getRoot().getContext(), 0, false));
        SFPreInflateLayoutManager preLayoutManager = CustomActionHelper.INSTANCE.getPreLayoutManager(((SFItemVHWithRV) this).customAction);
        if (shouldTriggerPrepareChildPool(str, preLayoutManager)) {
            RecyclerView.JmXmcSi jmXmcSi = preLayoutManager.getPoolMap().get(str);
            if (jmXmcSi != null) {
                this.recyclerView.setRecycledViewPool(jmXmcSi);
            }
            prepareChildPool(this.recyclerView, str, new SFPreInflateLayoutManager.ItemVHListener() { // from class: net.one97.storefront.view.viewholder.BannerVHWithRV.2
                @Override // net.one97.storefront.utils.SFPreInflateLayoutManager.ItemVHListener
                public SFBaseViewHolder getItemVH(int i10, androidx.databinding.VI3TfJlk vI3TfJlk) {
                    BannerVHWithRV bannerVHWithRV = BannerVHWithRV.this;
                    SFItemRVViewHolder sFItemRVViewHolder = ItemViewHolderFactory.getSFItemRVViewHolder(bannerVHWithRV.recyclerView, str, bannerVHWithRV.getMGAListener(), ((SFItemVHWithRV) BannerVHWithRV.this).customAction, null);
                    Objects.toString(sFItemRVViewHolder);
                    sFItemRVViewHolder.getItemViewType();
                    CommonViewBindings.setBannerDimensionRatio(((LytBannerItemBinding) sFItemRVViewHolder.getmChildBinding()).accViewPagerLayout, str);
                    CommonViewBindings.setBannerMargins(((LytBannerItemBinding) sFItemRVViewHolder.getmChildBinding()).accViewPagerLayout, null, SFUtils.getStorefrontUIType(((SFItemVHWithRV) BannerVHWithRV.this).customAction));
                    return sFItemRVViewHolder;
                }
            });
        }
    }

    @Override // androidx.lifecycle.XR9Xco
    public void onStateChanged(androidx.lifecycle.RkdvoZ rkdvoZ, androidx.lifecycle.VI3TfJlk.MY3jR mY3jR) {
        Objects.toString(mY3jR);
        if (mY3jR == androidx.lifecycle.VI3TfJlk.MY3jR.ON_DESTROY || mY3jR == androidx.lifecycle.VI3TfJlk.MY3jR.ON_PAUSE || mY3jR == androidx.lifecycle.VI3TfJlk.MY3jR.ON_STOP) {
            stopScrolling();
        } else if (mY3jR == androidx.lifecycle.VI3TfJlk.MY3jR.ON_RESUME) {
            Objects.toString(mY3jR);
            restartScrolling();
        }
    }

    @Override // net.one97.storefront.listeners.ITimerListener
    public void onTick() {
        doRunnableWork(this.recyclerView);
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void onViewDetachedFromWindow(SFBaseViewHolder sFBaseViewHolder, View view) {
        LogUtils.d("SFHandler", "Banner VH Detached to Window");
        super.onViewDetachedFromWindow(sFBaseViewHolder, view);
        this.isViewDetached = true;
        stopScrolling();
        RecyclerView.VI3TfJlk layoutManager = this.recyclerView.getLayoutManager();
        if (view == null || getItems(view) == null || getItems(view).size() <= 0 || !(layoutManager instanceof LinearLayoutManager)) {
            return;
        }
        view.setLastItemPosition(((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition() % getItems(view).size());
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void resetWidgetState() {
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null || recyclerView.getAdapter() == null || this.recyclerView.getAdapter().getItemCount() <= 0) {
            return;
        }
        resetRecyclerViewState(this.recyclerView);
    }

    public void restartScrolling() {
        SFHandler sFHandler;
        if (this.isViewDetached || (sFHandler = this.sfHandler) == null) {
            return;
        }
        sFHandler.restartHandler();
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void setupVHForHomeRevampV3() {
        androidx.databinding.VI3TfJlk vI3TfJlk = this.mViewDataBinding;
        if (vI3TfJlk instanceof ParentStandardRvBinding) {
            HomeRevampV3.applyRevampBordersForBanner(((ParentStandardRvBinding) vI3TfJlk).accClParent, ((ParentStandardRvBinding) vI3TfJlk).accRvThinBanner, FULL_WDITH_BANNERS.contains(Integer.valueOf(this.viewType)));
        }
    }

    @Override // net.one97.storefront.view.viewholder.SFItemVHWithRV
    public boolean shouldRemoveFling() {
        return false;
    }

    public void stopScrolling() {
        SFHandler sFHandler = this.sfHandler;
        if (sFHandler != null) {
            sFHandler.stopHandler();
        }
    }

    private void handleSnapForPosition(View view, int i10, boolean z10) {
        android.view.View viewFindViewByPosition;
        this.lastIndex = i10;
        LinearLayoutManager linearLayoutManager = this.recyclerView.getLayoutManager() instanceof LinearLayoutManager ? (LinearLayoutManager) this.recyclerView.getLayoutManager() : null;
        List<Item> items = getItems(view);
        if (linearLayoutManager == null || items == null || items.size() <= 0 || linearLayoutManager.getChildCount() <= 0 || (viewFindViewByPosition = linearLayoutManager.findViewByPosition(i10 % items.size())) == null) {
            return;
        }
        Item item = items.get(i10 % items.size());
        RecyclerView.GMtmhHQ childViewHolder = this.recyclerView.getChildViewHolder(viewFindViewByPosition);
        if (z10 && (childViewHolder instanceof SFItemRVViewHolder)) {
            androidx.databinding.VI3TfJlk vI3TfJlk = ((SFItemRVViewHolder) childViewHolder).getmChildBinding();
            if (vI3TfJlk instanceof LytBannerItemBindingImpl) {
                ((LytBannerItemBindingImpl) vI3TfJlk).setItem(item);
            }
        }
    }
}
