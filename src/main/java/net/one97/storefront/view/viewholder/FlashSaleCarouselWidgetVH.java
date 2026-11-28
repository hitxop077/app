package net.one97.storefront.view.viewholder;

import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.one97.storefront.R;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.databinding.LayoutHorizontalListBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.ItemViewHolderFactory;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFPreInflateLayoutManager;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00042\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001b\u0010\u0016J\u0017\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u0016J\u0017\u0010\u001e\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001e\u0010\u0016J\u0017\u0010\u001f\u001a\u00020\u00102\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017¢\u0006\u0004\b\u001f\u0010 J?\u0010$\u001a\u00020\u00142\b\u0010\"\u001a\u0004\u0018\u00010!2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\n2\b\u0010#\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b$\u0010%J\u0019\u0010&\u001a\u00020\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0014¢\u0006\u0004\b&\u0010'J#\u0010)\u001a\u00020\u00142\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0013\u001a\u0004\u0018\u00010(H\u0014¢\u0006\u0004\b)\u0010*J\u0019\u0010+\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010(H\u0014¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\u00142\u0006\u0010-\u001a\u00020\fH\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020!H\u0016¢\u0006\u0004\b0\u00101R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00102R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00103R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00104R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00105R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00106¨\u00067"}, d2 = {"Lnet/one97/storefront/view/viewholder/FlashSaleCarouselWidgetVH;", "Lnet/one97/storefront/view/viewholder/SimpleCarouselWidgetVH;", "Landroid/view/ViewGroup;", "parent", "Lnet/one97/storefront/databinding/LayoutHorizontalListBinding;", "viewDataBinding", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "", "widgetType", "", "storefrontUiTypeParam", "<init>", "(Landroid/view/ViewGroup;Lnet/one97/storefront/databinding/LayoutHorizontalListBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;ILjava/lang/String;)V", "", "isCarouselBs1WithV1Storefront", "()Z", "binding", "", "applyCarouselBs1HomeRevampV3", "(Lnet/one97/storefront/databinding/LayoutHorizontalListBinding;)V", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "applyCarouselBs1ViewAllTextStyle", "(Lnet/one97/storefront/databinding/LayoutHorizontalListBinding;Lnet/one97/storefront/modal/sfcommon/View;)V", "applyCarouselBs1RevampHeaderMargins", "applyCarouselBs1HorizontalListPaddingAndClip", "layoutHorizontalListBinding", "updateWidgetForV2Type", "checkFlashSaleInlineViewAllVisibility", "(Lnet/one97/storefront/modal/sfcommon/View;)Z", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "storefrontUiType", "configRV", "(Landroidx/recyclerview/widget/RecyclerView;Lnet/one97/storefront/widgets/callback/CustomAction;Lnet/one97/storefront/listeners/IGAHandlerListener;ILjava/lang/String;)V", "doBinding", "(Lnet/one97/storefront/modal/sfcommon/View;)V", "Landroidx/databinding/VI3TfJlk;", "updateView", "(Lnet/one97/storefront/modal/sfcommon/View;Landroidx/databinding/VI3TfJlk;)V", "updateBinding", "(Landroidx/databinding/VI3TfJlk;)V", "viewType", "initiateChildPreInflation", "(Ljava/lang/String;)V", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "Lnet/one97/storefront/databinding/LayoutHorizontalListBinding;", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "Lnet/one97/storefront/widgets/callback/CustomAction;", "I", "Ljava/lang/String;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FlashSaleCarouselWidgetVH extends SimpleCarouselWidgetVH {
    public static final int $stable = 8;
    private final CustomAction customAction;
    private final IGAHandlerListener gaListener;
    private final String storefrontUiTypeParam;
    private final LayoutHorizontalListBinding viewDataBinding;
    private final int widgetType;

    public /* synthetic */ FlashSaleCarouselWidgetVH(ViewGroup viewGroup, LayoutHorizontalListBinding layoutHorizontalListBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, int i10, String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(viewGroup, layoutHorizontalListBinding, iGAHandlerListener, customAction, i10, (i11 & 32) != 0 ? "v1" : str);
    }

    private final void applyCarouselBs1HomeRevampV3(LayoutHorizontalListBinding binding) {
        CustomAction customAction = this.customAction;
        if (customAction == null) {
            return;
        }
        Guideline glStart = binding.glStart;
        Intrinsics.checkNotNullExpressionValue(glStart, "glStart");
        ViewGroup.LayoutParams layoutParams = glStart.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        Resources resources = getContext().getResources();
        int i10 = R.dimen.dimen_0dp;
        layoutParams2.eszJ2B0a = (int) resources.getDimension(i10);
        glStart.setLayoutParams(layoutParams2);
        Guideline glEnd = binding.glEnd;
        Intrinsics.checkNotNullExpressionValue(glEnd, "glEnd");
        ViewGroup.LayoutParams layoutParams3 = glEnd.getLayoutParams();
        if (layoutParams3 == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
        layoutParams4.aXYSYCVY = (int) getContext().getResources().getDimension(i10);
        glEnd.setLayoutParams(layoutParams4);
        HomeRevampV3.updateHeaderV1ForRevampV3(binding.viewName, binding.ivFlashImage, customAction);
        applyCarouselBs1RevampHeaderMargins(binding);
        applyCarouselBs1ViewAllTextStyle(binding, null);
        applyCarouselBs1HorizontalListPaddingAndClip(binding);
        final int iCoerceAtLeast = RangesKt.coerceAtLeast(binding.getRoot().getResources().getDimensionPixelSize(R.dimen.dimen_12dp) - binding.getRoot().getResources().getDimensionPixelSize(R.dimen.wLeftRightItemSpacing), 0);
        binding.accFscRvThinBanner.addItemDecoration(new RecyclerView.U080F() { // from class: net.one97.storefront.view.viewholder.FlashSaleCarouselWidgetVH.applyCarouselBs1HomeRevampV3.3
            @Override // androidx.recyclerview.widget.RecyclerView.U080F
            public void getItemOffsets(Rect outRect, View child, RecyclerView parent, RecyclerView.IMpOqqn state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(child, "child");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childAdapterPosition = parent.getChildAdapterPosition(child);
                RecyclerView.GU39Hcg adapter = parent.getAdapter();
                int itemCount = (adapter != null ? adapter.getItemCount() : 0) - 1;
                if (childAdapterPosition == -1 || childAdapterPosition == itemCount) {
                    return;
                }
                outRect.right = iCoerceAtLeast;
            }
        });
    }

    private final void applyCarouselBs1HorizontalListPaddingAndClip(LayoutHorizontalListBinding binding) {
        HomeRevampV3 homeRevampV3 = HomeRevampV3.INSTANCE;
        float left_right_margin_v3 = homeRevampV3.getLEFT_RIGHT_MARGIN_V3();
        float fCoerceAtLeast = RangesKt.coerceAtLeast(homeRevampV3.getLEFT_RIGHT_MARGIN_V3() - p497q7.LNd998w.osx7Pl0E(8), 0);
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        ConstraintLayout accFscClParent = binding.accFscClParent;
        Intrinsics.checkNotNullExpressionValue(accFscClParent, "accFscClParent");
        widgetUtil.setWidgetContainerPadding(accFscClParent, -1.0f, homeRevampV3.getTOP_BOTTOM_MARGIN_V3(), -1.0f, homeRevampV3.getTOP_BOTTOM_MARGIN_V3());
        ViewGroup.LayoutParams layoutParams = binding.getRoot().getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.bottomMargin = 0;
            binding.getRoot().setLayoutParams(marginLayoutParams);
        }
        RecyclerView accFscRvThinBanner = binding.accFscRvThinBanner;
        Intrinsics.checkNotNullExpressionValue(accFscRvThinBanner, "accFscRvThinBanner");
        widgetUtil.setWidgetContainerPadding(accFscRvThinBanner, left_right_margin_v3, 0.0f, fCoerceAtLeast, -1.0f);
        ViewGroup.LayoutParams layoutParams2 = binding.accFscRvThinBanner.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams3 = layoutParams2 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams2 : null;
        if (layoutParams3 != null) {
            ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = FlashSaleCarouselWidgetVHKt.carouselBs1TitleToRvGapPx();
            binding.accFscRvThinBanner.setLayoutParams(layoutParams3);
        }
        binding.accFscRvThinBanner.setClipToPadding(false);
    }

    private final void applyCarouselBs1RevampHeaderMargins(LayoutHorizontalListBinding binding) {
        int dimensionPixelSize = binding.getRoot().getResources().getDimensionPixelSize(R.dimen.dimen_12dp);
        ViewGroup.LayoutParams layoutParams = binding.viewName.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            HomeRevampV3 homeRevampV3 = HomeRevampV3.INSTANCE;
            layoutParams2.setMarginStart(homeRevampV3.getLEFT_RIGHT_MARGIN_V3() + dimensionPixelSize);
            layoutParams2.setMarginEnd(p497q7.LNd998w.osx7Pl0E(8));
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = homeRevampV3.getSPACE_TITLE_TOP();
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = 0;
            binding.viewName.setLayoutParams(layoutParams2);
        }
        SFRobotoTextView sFRobotoTextView = binding.viewName;
        sFRobotoTextView.setPaddingRelative(0, 0, sFRobotoTextView.getPaddingEnd(), binding.viewName.getPaddingBottom());
        ViewGroup.LayoutParams layoutParams3 = binding.viewAll.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams4 = layoutParams3 instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams3 : null;
        if (layoutParams4 != null) {
            layoutParams4.setMarginStart(dimensionPixelSize);
            layoutParams4.setMarginEnd(HomeRevampV3.INSTANCE.getLEFT_RIGHT_MARGIN_V3() + dimensionPixelSize);
            binding.viewAll.setLayoutParams(layoutParams4);
        }
    }

    private final void applyCarouselBs1ViewAllTextStyle(LayoutHorizontalListBinding binding, net.one97.storefront.modal.sfcommon.View view) {
        TextView viewAll = binding.viewAll;
        Intrinsics.checkNotNullExpressionValue(viewAll, "viewAll");
        HomeRevampV3.bindInlineViewTabStyle(viewAll, view, this.customAction, getStorefrontUIType());
    }

    private final boolean isCarouselBs1WithV1Storefront() {
        return this.widgetType == ViewHolderFactory.parseViewType(ViewHolderFactory.TYPE_CAROUSEL_BS1) && StringsKt.equals("v1", getStorefrontUIType(), true);
    }

    private final void updateWidgetForV2Type(LayoutHorizontalListBinding layoutHorizontalListBinding) {
        ViewStub viewStubRjljd6i;
        Guideline glStart = this.viewDataBinding.glStart;
        Intrinsics.checkNotNullExpressionValue(glStart, "glStart");
        ViewGroup.LayoutParams layoutParams = glStart.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        Resources resources = getContext().getResources();
        int i10 = R.dimen.dimen_0dp;
        layoutParams2.eszJ2B0a = (int) resources.getDimension(i10);
        glStart.setLayoutParams(layoutParams2);
        Guideline glEnd = this.viewDataBinding.glEnd;
        Intrinsics.checkNotNullExpressionValue(glEnd, "glEnd");
        ViewGroup.LayoutParams layoutParams3 = glEnd.getLayoutParams();
        if (layoutParams3 == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
        layoutParams4.aXYSYCVY = (int) getContext().getResources().getDimension(i10);
        glEnd.setLayoutParams(layoutParams4);
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        RecyclerView accFscRvThinBanner = this.viewDataBinding.accFscRvThinBanner;
        Intrinsics.checkNotNullExpressionValue(accFscRvThinBanner, "accFscRvThinBanner");
        widgetUtil.setWidgetContainerPadding(accFscRvThinBanner, 0.0f, -1.0f, 0.0f, -1.0f);
        ConstraintLayout accFscClParent = layoutHorizontalListBinding.accFscClParent;
        Intrinsics.checkNotNullExpressionValue(accFscClParent, "accFscClParent");
        widgetUtil.setWidgetContainerPadding(accFscClParent, widgetUtil.getWLeftRightMarginV2(), widgetUtil.getWTopBottomMarginV2(), widgetUtil.getWLeftRightMarginV2(), widgetUtil.getWTopBottomMarginV2());
        this.viewDataBinding.headerViewStub.q1ORKN(new ViewStub.OnInflateListener() { // from class: net.one97.storefront.view.viewholder.Qq2TyU2J
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view) {
                FlashSaleCarouselWidgetVH.updateWidgetForV2Type$lambda$9(this.eszJ2B0a, viewStub, view);
            }
        });
        androidx.databinding.Gyx10a headerViewStub = this.viewDataBinding.headerViewStub;
        Intrinsics.checkNotNullExpressionValue(headerViewStub, "headerViewStub");
        if (headerViewStub.rjljd6i() == null || headerViewStub.zPJpxWz() || (viewStubRjljd6i = headerViewStub.rjljd6i()) == null) {
            return;
        }
        viewStubRjljd6i.inflate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateWidgetForV2Type$lambda$9(FlashSaleCarouselWidgetVH flashSaleCarouselWidgetVH, ViewStub viewStub, View view) {
        ViewGroup.LayoutParams layoutParams = flashSaleCarouselWidgetVH.viewDataBinding.accFscRvThinBanner.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ((ConstraintLayout.LayoutParams) layoutParams).zPJpxWz = viewStub.getId();
    }

    public final boolean checkFlashSaleInlineViewAllVisibility(net.one97.storefront.modal.sfcommon.View view) {
        if (view == null) {
            return false;
        }
        return isCarouselBs1WithV1Storefront() ? HomeRevampV3.shouldShowInlineViewTabV3(view) : checkViewAllVisibilityForCommonHeader(view);
    }

    @Override // net.one97.storefront.view.viewholder.SimpleCarouselWidgetVH
    public void configRV(RecyclerView recyclerView, CustomAction customAction, IGAHandlerListener gaListener, int widgetType, String storefrontUiType) {
        super.configRV(recyclerView, customAction, gaListener, widgetType, storefrontUiType);
        SFUtils sFUtils = SFUtils.INSTANCE;
        RecyclerView accFscRvThinBanner = this.viewDataBinding.accFscRvThinBanner;
        Intrinsics.checkNotNullExpressionValue(accFscRvThinBanner, "accFscRvThinBanner");
        SFUtils.setScrollObserverForImpression$default(sFUtils, customAction, accFscRvThinBanner, null, null, 12, null);
    }

    @Override // net.one97.storefront.view.viewholder.SimpleCarouselWidgetVH, net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(net.one97.storefront.modal.sfcommon.View view) {
        super.doBinding(view);
        if (this.widgetType == ViewHolderFactory.parseViewType(ViewHolderFactory.TYPE_CAROUSEL_BS1)) {
            if ((view != null ? view.getmMetaLayout() : null) != null) {
                this.viewDataBinding.accFscClParent.setBackgroundColor(SFSColorUtils.getParsedColor(view.getmMetaLayout().getBgColor(), getContext(), R.color.transparent));
            }
        }
        if (isCarouselBs1WithV1Storefront()) {
            CustomAction customAction = this.customAction;
            if (customAction == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            LayoutHorizontalListBinding layoutHorizontalListBinding = this.viewDataBinding;
            HomeRevampV3.updateHeaderV1ForRevampV3(layoutHorizontalListBinding.viewName, layoutHorizontalListBinding.ivFlashImage, customAction);
            applyCarouselBs1RevampHeaderMargins(this.viewDataBinding);
            applyCarouselBs1ViewAllTextStyle(this.viewDataBinding, view);
        }
    }

    @Override // net.one97.storefront.view.viewholder.SimpleCarouselWidgetVH, net.one97.storefront.view.viewholder.BaseHorizontalVH
    public RecyclerView getRecyclerView() {
        RecyclerView accFscRvThinBanner = this.viewDataBinding.accFscRvThinBanner;
        Intrinsics.checkNotNullExpressionValue(accFscRvThinBanner, "accFscRvThinBanner");
        return accFscRvThinBanner;
    }

    @Override // net.one97.storefront.view.viewholder.SimpleCarouselWidgetVH, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void initiateChildPreInflation(final String viewType) {
        HashMap<String, RecyclerView.JmXmcSi> poolMap;
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        LayoutHorizontalListBinding layoutHorizontalListBinding = this.viewDataBinding;
        layoutHorizontalListBinding.accFscRvThinBanner.setLayoutManager(new LinearLayoutManager(layoutHorizontalListBinding.getRoot().getContext(), 0, false));
        SFPreInflateLayoutManager preLayoutManager = CustomActionHelper.INSTANCE.getPreLayoutManager(this.customAction);
        RecyclerView.JmXmcSi jmXmcSi = (preLayoutManager == null || (poolMap = preLayoutManager.getPoolMap()) == null) ? null : poolMap.get(viewType);
        if (jmXmcSi != null) {
            this.viewDataBinding.accFscRvThinBanner.setRecycledViewPool(jmXmcSi);
        }
        prepareChildPool(this.viewDataBinding.accFscRvThinBanner, viewType, new SFPreInflateLayoutManager.ItemVHListener() { // from class: net.one97.storefront.view.viewholder.FlashSaleCarouselWidgetVH.initiateChildPreInflation.1
            @Override // net.one97.storefront.utils.SFPreInflateLayoutManager.ItemVHListener
            public SFBaseViewHolder getItemVH(int itemType, androidx.databinding.VI3TfJlk binding) {
                Intrinsics.checkNotNullParameter(binding, "binding");
                SFItemRVViewHolder sFItemRVViewHolder = ItemViewHolderFactory.getSFItemRVViewHolder(FlashSaleCarouselWidgetVH.this.viewDataBinding.accFscRvThinBanner, viewType, FlashSaleCarouselWidgetVH.this.getIgaHandlerListener(), FlashSaleCarouselWidgetVH.this.customAction, null);
                Intrinsics.checkNotNull(sFItemRVViewHolder);
                return sFItemRVViewHolder;
            }
        });
    }

    @Override // net.one97.storefront.view.viewholder.SimpleCarouselWidgetVH
    public void updateBinding(androidx.databinding.VI3TfJlk binding) {
        super.updateBinding(this.viewDataBinding);
        if (isCarouselBs1WithV1Storefront()) {
            applyCarouselBs1RevampHeaderMargins(this.viewDataBinding);
            applyCarouselBs1HorizontalListPaddingAndClip(this.viewDataBinding);
            LayoutHorizontalListBinding layoutHorizontalListBinding = this.viewDataBinding;
            applyCarouselBs1ViewAllTextStyle(layoutHorizontalListBinding, layoutHorizontalListBinding.getView());
        }
    }

    @Override // net.one97.storefront.view.viewholder.SimpleCarouselWidgetVH
    public void updateView(net.one97.storefront.modal.sfcommon.View view, androidx.databinding.VI3TfJlk binding) {
        super.updateView(view, this.viewDataBinding);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlashSaleCarouselWidgetVH(ViewGroup viewGroup, LayoutHorizontalListBinding viewDataBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction, int i10, String storefrontUiTypeParam) {
        super(viewGroup, viewDataBinding, iGAHandlerListener, customAction, i10, storefrontUiTypeParam);
        Intrinsics.checkNotNullParameter(viewDataBinding, "viewDataBinding");
        Intrinsics.checkNotNullParameter(storefrontUiTypeParam, "storefrontUiTypeParam");
        this.viewDataBinding = viewDataBinding;
        this.gaListener = iGAHandlerListener;
        this.customAction = customAction;
        this.widgetType = i10;
        this.storefrontUiTypeParam = storefrontUiTypeParam;
        if (i10 == ViewHolderFactory.parseViewType(ViewHolderFactory.TYPE_CAROUSEL_BS1) && StringsKt.equals("v2", getStorefrontUIType(), true)) {
            updateWidgetForV2Type(viewDataBinding);
        } else if (isCarouselBs1WithV1Storefront()) {
            applyCarouselBs1HomeRevampV3(viewDataBinding);
        } else {
            SFRobotoTextView sFRobotoTextView = viewDataBinding.viewName;
            sFRobotoTextView.setTextSize(1, 18.0f);
            sFRobotoTextView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(sFRobotoTextView.getContext(), R.color.black));
            Intrinsics.checkNotNull(sFRobotoTextView);
        }
        configRV(viewDataBinding.accFscRvThinBanner, customAction, iGAHandlerListener, i10, getStorefrontUIType());
        viewDataBinding.setVariable(net.one97.paytm.common.widgets.RFQ3AA8.aXYSYCVY, this);
        viewDataBinding.setVariable(net.one97.paytm.common.widgets.RFQ3AA8.eszJ2B0a, customAction);
    }
}
