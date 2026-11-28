package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.provider.zRw.YiyAhAFssd;
import net.one97.storefront.R;
import net.one97.storefront.databinding.Item2x2RootBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.DataBindingUtils;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFPreInflateLayoutManager;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.decoration.ItemMarginDecoration;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 -2\u00020\u0001:\u0001-B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u001f\u0010\u001c\u001a\u00020\u00102\u000e\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u001e\u0010\u0017J\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001fH\u0014¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\r2\u0006\u0010$\u001a\u00020\u001fH\u0016¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010'R\u0016\u0010(\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0018\u0010+\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006."}, d2 = {"Lnet/one97/storefront/view/viewholder/SF2X2Root;", "Lnet/one97/storefront/view/viewholder/SFItemVHWithRVV2;", "Lnet/one97/storefront/databinding/Item2x2RootBinding;", "item2x2RootBinding", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "mGAListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "mCustomActionObj", "<init>", "(Lnet/one97/storefront/databinding/Item2x2RootBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "", "is2x2RootHomeRevampV3", "()Z", "", "apply2x2RootRevampV3Layout", "()V", "", "span", "apply2x2V3ItemSpacing", "(I)V", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "apply2x2RootBackground", "(Lnet/one97/storefront/modal/sfcommon/View;)V", "setBGColor", "", "Lnet/one97/storefront/modal/sfcommon/Item;", "items", "getSpanCount", "(Ljava/util/List;)I", "doBinding", "", "type", "Landroidx/recyclerview/widget/RecyclerView$VI3TfJlk;", "getLayoutManager", "(Ljava/lang/String;)Landroidx/recyclerview/widget/RecyclerView$VI3TfJlk;", "viewType", "initiateChildPreInflation", "(Ljava/lang/String;)V", "Lnet/one97/storefront/databinding/Item2x2RootBinding;", "spanCount", "I", "Landroidx/recyclerview/widget/RecyclerView$U080F;", "lastDecor", "Landroidx/recyclerview/widget/RecyclerView$U080F;", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SF2X2Root extends SFItemVHWithRVV2 {
    private final Item2x2RootBinding item2x2RootBinding;
    private RecyclerView.U080F lastDecor;
    private int spanCount;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J\u0012\u0010\b\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006\n"}, d2 = {"Lnet/one97/storefront/view/viewholder/SF2X2Root$Companion;", "", "<init>", "()V", "shouldApply2x2WidgetHomeRevampV3", "", "storefrontUiType", "", "get2x2ItemLayoutRes", "", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final int get2x2ItemLayoutRes(String storefrontUiType) {
            return StringsKt.equals("v1", storefrontUiType, true) ? R.layout.item_2x2_v3 : R.layout.item_2x2;
        }

        @JvmStatic
        public final boolean shouldApply2x2WidgetHomeRevampV3(String storefrontUiType) {
            return StringsKt.equals("v1", storefrontUiType, true);
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SF2X2Root(Item2x2RootBinding item2x2RootBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(item2x2RootBinding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(item2x2RootBinding, "item2x2RootBinding");
        this.item2x2RootBinding = item2x2RootBinding;
        this.spanCount = 1;
        if (is2x2RootHomeRevampV3()) {
            apply2x2RootRevampV3Layout();
        }
    }

    private final void apply2x2RootBackground(View view) {
        ConstraintLayout accClParent = this.item2x2RootBinding.accClParent;
        Intrinsics.checkNotNullExpressionValue(accClParent, "accClParent");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int[] gradientColorArray = WidgetUtil.getGradientColorArray(view, context);
        if (gradientColorArray != null) {
            WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            accClParent.setBackground(widgetUtil.getCustomBackground(context2, 0, 0, 0, 0, gradientColorArray, widgetUtil.getGradientOrientation(view.getmMetaLayout())));
            return;
        }
        MetaLayout metaLayout = view.getmMetaLayout();
        String bgColor = metaLayout != null ? metaLayout.getBgColor() : null;
        if (bgColor == null || bgColor.length() == 0) {
            accClParent.setBackgroundColor(0);
        } else {
            accClParent.setBackgroundColor(SFSColorUtils.getParsedColor(bgColor, getContext(), R.color.transparent));
        }
    }

    private final void apply2x2RootRevampV3Layout() {
        int dimensionPixelSize = this.item2x2RootBinding.getRoot().getResources().getDimensionPixelSize(R.dimen.dimen_4dp);
        HomeRevampV3 homeRevampV3 = HomeRevampV3.INSTANCE;
        int top_bottom_margin_v3 = homeRevampV3.getTOP_BOTTOM_MARGIN_V3();
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        ConstraintLayout accClParent = this.item2x2RootBinding.accClParent;
        Intrinsics.checkNotNullExpressionValue(accClParent, "accClParent");
        widgetUtil.setWidgetContainerPadding(accClParent, 0.0f, 0.0f, 0.0f, top_bottom_margin_v3);
        RecyclerView accRvThinBanner = this.item2x2RootBinding.accRvThinBanner;
        Intrinsics.checkNotNullExpressionValue(accRvThinBanner, "accRvThinBanner");
        widgetUtil.setWidgetContainerPadding(accRvThinBanner, homeRevampV3.getLEFT_RIGHT_MARGIN_V3(), 0.0f, homeRevampV3.getLEFT_RIGHT_MARGIN_V3(), 0.0f);
        ViewGroup.LayoutParams layoutParams = this.item2x2RootBinding.getRoot().getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = 0;
            marginLayoutParams.bottomMargin = 0;
            this.item2x2RootBinding.getRoot().setLayoutParams(marginLayoutParams);
        }
        ViewGroup.LayoutParams layoutParams2 = this.item2x2RootBinding.accRvThinBanner.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
        if (marginLayoutParams2 != null) {
            marginLayoutParams2.topMargin = dimensionPixelSize;
            this.item2x2RootBinding.accRvThinBanner.setLayoutParams(marginLayoutParams2);
        }
        this.item2x2RootBinding.accRvThinBanner.setClipToPadding(false);
    }

    private final void apply2x2V3ItemSpacing(int span) {
        RecyclerView accRvThinBanner = this.item2x2RootBinding.accRvThinBanner;
        Intrinsics.checkNotNullExpressionValue(accRvThinBanner, "accRvThinBanner");
        RecyclerView.U080F u080f = this.lastDecor;
        if (u080f != null) {
            accRvThinBanner.removeItemDecoration(u080f);
        }
        TwoByTwoV3ItemSpacingDecoration twoByTwoV3ItemSpacingDecoration = new TwoByTwoV3ItemSpacingDecoration(span, accRvThinBanner.getResources().getDimensionPixelSize(R.dimen.dimen_6dp));
        this.lastDecor = twoByTwoV3ItemSpacingDecoration;
        accRvThinBanner.addItemDecoration(twoByTwoV3ItemSpacingDecoration);
        accRvThinBanner.setClipToPadding(false);
    }

    @JvmStatic
    public static final int get2x2ItemLayoutRes(String str) {
        return INSTANCE.get2x2ItemLayoutRes(str);
    }

    private final int getSpanCount(List<Item> items) {
        if (items == null || items.size() != 1) {
            return (items == null || items.size() % 3 != 0) ? 2 : 3;
        }
        return 1;
    }

    private final boolean is2x2RootHomeRevampV3() {
        return INSTANCE.shouldApply2x2WidgetHomeRevampV3(getStorefrontUIType());
    }

    private final void setBGColor(View view) {
        if (view.getmMetaLayout() == null || TextUtils.isEmpty(view.getmMetaLayout().getBgColor())) {
            return;
        }
        this.item2x2RootBinding.accClParent.setBackgroundColor(SFSColorUtils.getParsedColor(view.getmMetaLayout().getBgColor(), getContext(), WidgetUtil.INSTANCE.getDefaultBGColor()));
    }

    @JvmStatic
    public static final boolean shouldApply2x2WidgetHomeRevampV3(String str) {
        return INSTANCE.shouldApply2x2WidgetHomeRevampV3(str);
    }

    @Override // net.one97.storefront.view.viewholder.SFItemVHWithRV
    public RecyclerView.VI3TfJlk getLayoutManager(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        LogUtils.d("jankchangesf", "getLayoutManager : type " + type + ", span : " + this.spanCount);
        return new GridLayoutManager(this.mViewDataBinding.getRoot().getContext(), this.spanCount);
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void initiateChildPreInflation(String viewType) {
        HashMap<String, RecyclerView.JmXmcSi> poolMap;
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        Objects.toString(this.recyclerView);
        this.recyclerView.setLayoutManager(new GridLayoutManager(this.mViewDataBinding.getRoot().getContext(), 3));
        SFPreInflateLayoutManager preLayoutManager = CustomActionHelper.INSTANCE.getPreLayoutManager(((SFItemVHWithRV) this).customAction);
        RecyclerView.JmXmcSi jmXmcSi = (preLayoutManager == null || (poolMap = preLayoutManager.getPoolMap()) == null) ? null : poolMap.get(ViewHolderFactory.LAYOUT_2X2);
        if (jmXmcSi != null) {
            this.recyclerView.setRecycledViewPool(jmXmcSi);
        }
        final int i10 = INSTANCE.get2x2ItemLayoutRes(getStorefrontUIType());
        prepareChildPool(this.recyclerView, viewType, new SFPreInflateLayoutManager.ItemVHListener() { // from class: net.one97.storefront.view.viewholder.SF2X2Root.initiateChildPreInflation.2
            @Override // net.one97.storefront.utils.SFPreInflateLayoutManager.ItemVHListener
            public SFBaseViewHolder getItemVH(int itemType, androidx.databinding.VI3TfJlk binding) {
                Intrinsics.checkNotNullParameter(binding, "binding");
                androidx.databinding.VI3TfJlk viewBinding = DataBindingUtils.getViewBinding(SF2X2Root.this.recyclerView, i10);
                Intrinsics.checkNotNullExpressionValue(viewBinding, "getViewBinding(...)");
                return new SF2X2ItemVH(viewBinding, SF2X2Root.this.getMGAListener(), ((SFItemVHWithRV) SF2X2Root.this).customAction);
            }
        });
    }

    @Override // net.one97.storefront.view.viewholder.SFItemVHWithRVV2, net.one97.storefront.view.viewholder.SFItemVHWithRV, net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Objects.toString(this.item2x2RootBinding.accRvThinBanner);
        int spanCount = getSpanCount(view.getItems());
        if (this.spanCount != spanCount) {
            this.spanCount = spanCount;
            RecyclerView accRvThinBanner = this.item2x2RootBinding.accRvThinBanner;
            Intrinsics.checkNotNullExpressionValue(accRvThinBanner, "accRvThinBanner");
            RecyclerView.VI3TfJlk layoutManager = accRvThinBanner.getLayoutManager();
            GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
            if (gridLayoutManager != null) {
                gridLayoutManager.setSpanCount(spanCount);
            }
            RecyclerView.U080F u080f = this.lastDecor;
            if (u080f != null) {
                accRvThinBanner.removeItemDecoration(u080f);
            }
            this.lastDecor = null;
            if (StringsKt.equals(YiyAhAFssd.pOAi, view.getStorefrontUiType(), true)) {
                WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
                ConstraintLayout accClParent = this.item2x2RootBinding.accClParent;
                Intrinsics.checkNotNullExpressionValue(accClParent, "accClParent");
                widgetUtil.setWidgetContainerPadding(accClParent, widgetUtil.getWLeftRightMarginV2(), widgetUtil.getWTopBottomMarginV2(), widgetUtil.getWLeftRightMarginV2(), widgetUtil.getWTopBottomMarginV2());
                accRvThinBanner.setClipToPadding(false);
                ItemMarginDecoration itemMarginDecoration = new ItemMarginDecoration(spanCount, (int) widgetUtil.getWTopBottomMarginV2());
                this.lastDecor = itemMarginDecoration;
                accRvThinBanner.addItemDecoration(itemMarginDecoration);
            } else if (!is2x2RootHomeRevampV3()) {
                ItemMarginDecoration itemMarginDecoration2 = new ItemMarginDecoration(spanCount, (int) getContext().getResources().getDimension(R.dimen.wLeftRightItemSpacing));
                this.lastDecor = itemMarginDecoration2;
                accRvThinBanner.addItemDecoration(itemMarginDecoration2);
            }
        }
        if (!is2x2RootHomeRevampV3()) {
            setBGColor(view);
        }
        super.doBinding(view);
        if (is2x2RootHomeRevampV3()) {
            apply2x2RootRevampV3Layout();
            apply2x2V3ItemSpacing(this.spanCount);
            apply2x2RootBackground(view);
        }
    }
}
