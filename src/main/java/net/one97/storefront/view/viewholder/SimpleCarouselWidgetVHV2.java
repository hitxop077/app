package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.views.ShimmerFrameLayout;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.databinding.SmartIconTickerNewBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.RecoUtils;
import net.one97.storefront.utils.SFCacheUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.adapter.ChipViewAdapter;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B3\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0006H\u0002J6\u0010\u001c\u001a\u00020\u001a2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020 H\u0014J\u0012\u0010!\u001a\u00020\u001a2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0014J\u0010\u0010$\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020#H\u0016J\u0010\u0010%\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020#H\u0016J\u0012\u0010&\u001a\u00020\u001a2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0014J\u0010\u0010'\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020#H\u0016J\u001a\u0010(\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020*2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\b\u0010+\u001a\u00020\u001aH\u0014R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lnet/one97/storefront/view/viewholder/SimpleCarouselWidgetVHV2;", "Lnet/one97/storefront/view/viewholder/SimpleCarouselWidgetVH;", "Lnet/one97/storefront/view/viewholder/SFReminderCapable;", "parent", "Landroid/view/ViewGroup;", "viewDataBinding", "Lnet/one97/storefront/databinding/SmartIconTickerNewBinding;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "widgetType", "", "<init>", "(Landroid/view/ViewGroup;Lnet/one97/storefront/databinding/SmartIconTickerNewBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;I)V", "getViewDataBinding", "()Lnet/one97/storefront/databinding/SmartIconTickerNewBinding;", "getWidgetType", "()I", "mAdapter", "Lnet/one97/storefront/view/adapter/ChipViewAdapter;", "isShimmer", "Landroid/view/View;", "reminderHelper", "Lnet/one97/storefront/view/viewholder/ISFReminderHelper;", "updateWidgetForV2Type", "", "binding", "configRV", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "storefrontUiType", "", "updateAdapter", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "startShimmer", "stopShimmer", "doBinding", "removeWidget", "onViewDetachedFromWindow", "holder", "Lnet/one97/storefront/view/viewholder/SFBaseViewHolder;", "setupVHForHomeRevampV3", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SimpleCarouselWidgetVHV2 extends SimpleCarouselWidgetVH implements SFReminderCapable {
    public static final int $stable = 8;
    private View isShimmer;
    private ChipViewAdapter mAdapter;
    private final ISFReminderHelper reminderHelper;
    private final SmartIconTickerNewBinding viewDataBinding;
    private final int widgetType;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleCarouselWidgetVHV2(ViewGroup parent, SmartIconTickerNewBinding viewDataBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, int i10) {
        super(parent, viewDataBinding, iGAHandlerListener, customAction, i10, "v1");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(viewDataBinding, "viewDataBinding");
        this.viewDataBinding = viewDataBinding;
        this.widgetType = i10;
        this.reminderHelper = RecoUtils.INSTANCE.getReminderHelper(this);
        if (Intrinsics.areEqual("v2", SFUtils.getStorefrontUIType(customAction))) {
            updateWidgetForV2Type(viewDataBinding);
        } else if (Intrinsics.areEqual("v1", SFUtils.getStorefrontUIType(customAction))) {
            setupVHForHomeRevampV3();
        }
        configRV(viewDataBinding.accRvThinBanner, customAction, iGAHandlerListener, i10, SFUtils.getStorefrontUIType(customAction));
    }

    private final void updateWidgetForV2Type(SmartIconTickerNewBinding binding) {
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        ConstraintLayout accClParent = binding.accClParent;
        Intrinsics.checkNotNullExpressionValue(accClParent, "accClParent");
        widgetUtil.setWidgetContainerPadding(accClParent, -1.0f, widgetUtil.getWTopBottomNonBorderedNonBannerMarginV2(), -1.0f, widgetUtil.getWTopBottomNonBorderedNonBannerMarginV2());
        ViewGroup.LayoutParams layoutParams = binding.view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        layoutParams.height = ((int) widgetUtil.getWTopBottomMarginV2()) * 2;
    }

    @Override // net.one97.storefront.view.viewholder.SimpleCarouselWidgetVH
    public void configRV(RecyclerView recyclerView, final CustomAction customAction, IGAHandlerListener gaListener, int widgetType, String storefrontUiType) {
        Intrinsics.checkNotNullParameter(storefrontUiType, "storefrontUiType");
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
            recyclerView.setAdapter(new ChipViewAdapter(null, gaListener, customAction, false));
            RecyclerView.GU39Hcg adapter = recyclerView.getAdapter();
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type net.one97.storefront.view.adapter.ChipViewAdapter");
            ChipViewAdapter chipViewAdapter = (ChipViewAdapter) adapter;
            this.reminderHelper.registerAdapter(chipViewAdapter);
            this.mAdapter = chipViewAdapter;
            recyclerView.addItemDecoration(new RecyclerView.U080F() { // from class: net.one97.storefront.view.viewholder.SimpleCarouselWidgetVHV2$configRV$1$2
                @Override // androidx.recyclerview.widget.RecyclerView.U080F
                public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.IMpOqqn state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    super.getItemOffsets(outRect, view, parent, state);
                    outRect.right = Intrinsics.areEqual("v2", SFUtils.getStorefrontUIType(customAction)) ? (int) WidgetUtil.INSTANCE.getWLeftRightMarginV2() : p497q7.LNd998w.osx7Pl0E(12);
                }
            });
            SFUtils.setScrollObserverForImpression$default(SFUtils.INSTANCE, customAction, recyclerView, null, null, 12, null);
        }
    }

    @Override // net.one97.storefront.view.viewholder.SimpleCarouselWidgetVH, net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(net.one97.storefront.modal.sfcommon.View view) {
        List<Item> items;
        super.doBinding(view);
        if (view != null && (items = view.getItems()) != null) {
            items.size();
        }
        if (view != null) {
            view.getId();
        }
        this.viewDataBinding.setVariable(BR.view, view);
        if (view != null) {
            ISFReminderHelper iSFReminderHelper = this.reminderHelper;
            iSFReminderHelper.updateView(view);
            boolean z10 = RecoUtils.INSTANCE.isLocalReminderConfig(view) && SFCacheUtils.INSTANCE.isCacheItemAvailable(view.getStorefrontId());
            if (!iSFReminderHelper.isReminderListEmpty() || z10) {
                return;
            }
            removeWidgetIfCountIsZero(0, getAbsoluteAdapterPosition(), view);
        }
    }

    public final SmartIconTickerNewBinding getViewDataBinding() {
        return this.viewDataBinding;
    }

    public final int getWidgetType() {
        return this.widgetType;
    }

    @Override // net.one97.storefront.view.viewholder.SimpleCarouselWidgetVH, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void onViewDetachedFromWindow(SFBaseViewHolder holder, net.one97.storefront.modal.sfcommon.View view) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder, view);
        this.reminderHelper.cleanup();
    }

    @Override // net.one97.storefront.view.viewholder.SFReminderCapable
    public void removeWidget(net.one97.storefront.modal.sfcommon.View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        removeWidgetIfCountIsZero(this.reminderHelper.getFilteredReminderItems().size(), getAbsoluteAdapterPosition(), view);
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void setupVHForHomeRevampV3() {
        super.setupVHForHomeRevampV3();
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        RecyclerView accRvThinBanner = this.viewDataBinding.accRvThinBanner;
        Intrinsics.checkNotNullExpressionValue(accRvThinBanner, "accRvThinBanner");
        HomeRevampV3 homeRevampV3 = HomeRevampV3.INSTANCE;
        widgetUtil.setWidgetContainerPadding(accRvThinBanner, homeRevampV3.getLEFT_RIGHT_MARGIN_V3(), 0.0f, 0.0f, 0.0f);
        ConstraintLayout accClParent = this.viewDataBinding.accClParent;
        Intrinsics.checkNotNullExpressionValue(accClParent, "accClParent");
        WidgetUtil.setWidgetContainerPadding$default(widgetUtil, accClParent, 0.0f, homeRevampV3.getTOP_BOTTOM_MARGIN_V3(), 0.0f, homeRevampV3.getTOP_BOTTOM_MARGIN_V3(), 10, null);
        SFRobotoTextView viewName = this.viewDataBinding.viewName;
        Intrinsics.checkNotNullExpressionValue(viewName, "viewName");
        homeRevampV3.setTitleStyle(viewName, getmCustomAction());
    }

    @Override // net.one97.storefront.view.viewholder.SimpleCarouselWidgetVH, net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void startShimmer(net.one97.storefront.modal.sfcommon.View view) {
        View viewFindViewById;
        View viewFindViewById2;
        ShimmerFrameLayout shimmerFrameLayout;
        Intrinsics.checkNotNullParameter(view, "view");
        HashMap<Object, Object> stateMap = view.getStateMap();
        Objects.toString(stateMap != null ? stateMap.get(SFConstants.SHOW_SHIMMER) : null);
        SmartIconTickerNewBinding smartIconTickerNewBinding = this.viewDataBinding;
        if (smartIconTickerNewBinding == null || smartIconTickerNewBinding.accClParent == null) {
            return;
        }
        HashMap<Object, Object> stateMap2 = view.getStateMap();
        Object obj = stateMap2 != null ? stateMap2.get(SFConstants.SHOW_SHIMMER) : null;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) obj).booleanValue()) {
            this.viewDataBinding.accClParent.setVisibility(0);
            if (this.isShimmer == null) {
                this.isShimmer = LayoutInflater.from(getContext()).inflate(R.layout.sf_smart_icon_scroll_ticker_shimmer, (ViewGroup) null, false);
            } else {
                ConstraintLayout constraintLayout = this.viewDataBinding.accClParent;
                Intrinsics.checkNotNull(constraintLayout, "null cannot be cast to non-null type android.view.ViewGroup");
                constraintLayout.removeView(this.isShimmer);
            }
            View view2 = this.isShimmer;
            if ((view2 != null ? (FrameLayout) view2.findViewById(R.id.shimmer_parent_frame_layout) : null) != null) {
                View view3 = this.isShimmer;
                if (view3 != null && (shimmerFrameLayout = (ShimmerFrameLayout) view3.findViewById(R.id.shimmer_frame_layout)) != null) {
                    shimmerFrameLayout.yxejkub();
                }
                View view4 = this.isShimmer;
                if (view4 != null && (viewFindViewById2 = view4.findViewById(R.id.shimmer_imageview)) != null) {
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    viewFindViewById2.setBackgroundTintList(ColorStateList.valueOf(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.SHIMMER_FG_COLOR, R.color.sf_white, null, getmCustomAction()), false, 4, null)));
                }
                View view5 = this.isShimmer;
                if (view5 != null && (viewFindViewById = view5.findViewById(R.id.shimmer_frame_layout)) != null) {
                    Context context2 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    viewFindViewById.setBackgroundTintList(ColorStateList.valueOf(SFPaletteUtility.resolveColor$default(context2, SFPaletteUtility.createSfBgColor(SFPalette.BG.SHIMMER_BG_COLOR, R.color.color_EBF2FB, null, getmCustomAction()), false, 4, null)));
                }
                ConstraintLayout constraintLayout2 = this.viewDataBinding.accClParent;
                Intrinsics.checkNotNull(constraintLayout2, "null cannot be cast to non-null type android.view.ViewGroup");
                constraintLayout2.addView(this.isShimmer);
            }
        }
    }

    @Override // net.one97.storefront.view.viewholder.SimpleCarouselWidgetVH, net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
    public void stopShimmer(net.one97.storefront.modal.sfcommon.View view) {
        ShimmerFrameLayout shimmerFrameLayout;
        Intrinsics.checkNotNullParameter(view, "view");
        HashMap<Object, Object> stateMap = view.getStateMap();
        Object obj = stateMap != null ? stateMap.get(SFConstants.SHOW_SHIMMER) : null;
        view.getType();
        Objects.toString(obj);
        HashMap<Object, Object> stateMap2 = view.getStateMap();
        Object obj2 = stateMap2 != null ? stateMap2.get(SFConstants.SHOW_SHIMMER) : null;
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) obj2).booleanValue()) {
            HashMap<Object, Object> stateMap3 = view.getStateMap();
            Object obj3 = stateMap3 != null ? stateMap3.get(SFConstants.SHOW_SHIMMER) : null;
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Boolean");
            if (((Boolean) obj3).booleanValue()) {
                HashMap<Object, Object> stateMap4 = view.getStateMap();
                Intrinsics.checkNotNullExpressionValue(stateMap4, "getStateMap(...)");
                stateMap4.put(SFConstants.SHOW_SHIMMER, Boolean.FALSE);
            }
        }
        View view2 = this.isShimmer;
        if (view2 != null) {
            if ((view2 != null ? (FrameLayout) view2.findViewById(R.id.shimmer_parent_frame_layout) : null) != null) {
                View view3 = this.isShimmer;
                if (view3 != null && (shimmerFrameLayout = (ShimmerFrameLayout) view3.findViewById(R.id.shimmer_frame_layout)) != null) {
                    shimmerFrameLayout.mTWLV();
                }
                ConstraintLayout constraintLayout = this.viewDataBinding.accClParent;
                Intrinsics.checkNotNull(constraintLayout, "null cannot be cast to non-null type android.view.ViewGroup");
                constraintLayout.removeView(this.isShimmer);
            }
        }
    }

    @Override // net.one97.storefront.view.viewholder.SimpleCarouselWidgetVH
    public void updateAdapter(net.one97.storefront.modal.sfcommon.View view) {
        if (view != null) {
            ISFReminderHelper iSFReminderHelper = this.reminderHelper;
            iSFReminderHelper.updateView(view);
            List<Item> items = view.getItems();
            Intrinsics.checkNotNullExpressionValue(items, "getItems(...)");
            if (items.isEmpty() || !Intrinsics.areEqual(view.getStateMap().get(SFConstants.SHOW_SHIMMER), Boolean.FALSE)) {
                ChipViewAdapter chipViewAdapter = this.mAdapter;
                if (chipViewAdapter != null) {
                    chipViewAdapter.setData(view, null, view.getId());
                }
                setGAData(view.getGaData());
                return;
            }
            ChipViewAdapter chipViewAdapter2 = this.mAdapter;
            if (chipViewAdapter2 != null) {
                chipViewAdapter2.setData(view, iSFReminderHelper.getFilteredReminderItems(), view.getId());
            }
            setGAData(view.getGaData());
        }
    }
}
