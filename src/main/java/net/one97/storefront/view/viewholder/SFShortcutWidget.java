package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.databinding.LayoutComposeBinding;
import net.one97.storefront.databinding.WidgetHeaderLayoutV1BindingImpl;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.MetaLayout;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.viewbindings.CommonViewBindings;
import net.one97.storefront.view.viewholder.ui.theme.ThemeKt;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.SFListener;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\fJ\u000f\u0010\u0010\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\fJ\u000f\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\fJ\u001f\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ#\u0010 \u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0004¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\"\u0010\u001dJ\u0017\u0010#\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b#\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010(\u001a\u0004\b)\u0010*R\"\u0010,\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R/\u00108\u001a\u0004\u0018\u00010\u00122\b\u00102\u001a\u0004\u0018\u00010\u00128B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u0010\u001dR7\u0010@\u001a\b\u0012\u0004\u0012\u00020:092\f\u00102\u001a\b\u0012\u0004\u0012\u00020:098B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b;\u00104\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\u0016\u0010B\u001a\u00020A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010C¨\u0006D"}, d2 = {"Lnet/one97/storefront/view/viewholder/SFShortcutWidget;", "Lnet/one97/storefront/view/viewholder/ClickableRVChildViewHolder;", "Lnet/one97/storefront/databinding/LayoutComposeBinding;", "viewBinding", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "gaListener", "Lnet/one97/storefront/widgets/callback/CustomAction;", "customAction", "<init>", "(Lnet/one97/storefront/databinding/LayoutComposeBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "", "setupShimmerBackgrounds", "()V", "updateHeaderForV1", "hideV1Header", "hideShimmerUi", "collapseWidget", "expandWidget", "Lnet/one97/storefront/modal/sfcommon/View;", SFConstants.VIEW, "", "caller", "applyWidgetState", "(Lnet/one97/storefront/modal/sfcommon/View;Ljava/lang/String;)V", "", "visibility", "setContentVisibility", "(ILnet/one97/storefront/modal/sfcommon/View;)V", "doBinding", "(Lnet/one97/storefront/modal/sfcommon/View;)V", "Landroidx/databinding/VI3TfJlk;", "binding", "updateView", "(Lnet/one97/storefront/modal/sfcommon/View;Landroidx/databinding/VI3TfJlk;)V", "startShimmer", "stopShimmer", "Lnet/one97/storefront/databinding/LayoutComposeBinding;", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "getGaListener", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "Lnet/one97/storefront/widgets/callback/CustomAction;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "Landroidx/compose/ui/platform/ComposeView;", "composeView", "Landroidx/compose/ui/platform/ComposeView;", "getComposeView", "()Landroidx/compose/ui/platform/ComposeView;", "setComposeView", "(Landroidx/compose/ui/platform/ComposeView;)V", "<set-?>", "shortcutViewState$delegate", "Landroidx/compose/runtime/FjjWA4N;", "getShortcutViewState", "()Lnet/one97/storefront/modal/sfcommon/View;", "setShortcutViewState", "shortcutViewState", "Lcom/google/common/collect/UhFXwfhx;", "Lnet/one97/storefront/modal/sfcommon/Item;", "shortcutItemsState$delegate", "getShortcutItemsState", "()Lcom/google/common/collect/UhFXwfhx;", "setShortcutItemsState", "(Lcom/google/common/collect/UhFXwfhx;)V", "shortcutItemsState", "", "composeContentSet", "Z", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class SFShortcutWidget extends ClickableRVChildViewHolder {
    public static final int $stable = 8;
    private boolean composeContentSet;
    private ComposeView composeView;
    private final CustomAction customAction;
    private final IGAHandlerListener gaListener;

    /* JADX INFO: renamed from: shortcutItemsState$delegate, reason: from kotlin metadata */
    private final androidx.compose.runtime.FjjWA4N shortcutItemsState;

    /* JADX INFO: renamed from: shortcutViewState$delegate, reason: from kotlin metadata */
    private final androidx.compose.runtime.FjjWA4N shortcutViewState;
    private final LayoutComposeBinding viewBinding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SFShortcutWidget(LayoutComposeBinding viewBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(viewBinding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        this.viewBinding = viewBinding;
        this.gaListener = iGAHandlerListener;
        this.customAction = customAction;
        this.shortcutViewState = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(null, null, 2, null);
        this.shortcutItemsState = androidx.compose.runtime.AWBQ0Hz.ivfTYNl(com.google.common.collect.UhFXwfhx.of(), null, 2, null);
        this.composeView = viewBinding.composeView;
        this.itemView.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: net.one97.storefront.view.viewholder.SFShortcutWidget.1
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (SFShortcutWidget.this.itemView.getBackground() == null) {
                    return true;
                }
                SFShortcutWidget.this.viewBinding.llLayout.setBackground(SFShortcutWidget.this.itemView.getBackground());
                SFShortcutWidget.this.itemView.setBackground(null);
                return true;
            }
        });
        if (Intrinsics.areEqual("v1", getStorefrontUIType())) {
            WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
            ComposeView composeView = viewBinding.composeView;
            Intrinsics.checkNotNullExpressionValue(composeView, "composeView");
            widgetUtil.setWidgetContainerPadding(composeView, p497q7.LNd998w.osx7Pl0E(16), -1.0f, p497q7.LNd998w.osx7Pl0E(16), -1.0f);
            ViewGroup.LayoutParams layoutParams = viewBinding.composeViewContainer.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = p497q7.LNd998w.osx7Pl0E(16);
            }
            if (viewBinding.dividerBottom.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.LayoutParams layoutParams2 = viewBinding.dividerBottom.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                if (marginLayoutParams2 != null) {
                    marginLayoutParams2.topMargin = p497q7.LNd998w.osx7Pl0E(16);
                }
            }
        }
        setupShimmerBackgrounds();
    }

    private final void applyWidgetState(View view, String caller) {
        Object obj = view.getStateMap().get(SFConstants.SHOW_SHIMMER);
        boolean zAreEqual = Intrinsics.areEqual(obj instanceof Boolean ? (Boolean) obj : null, Boolean.TRUE);
        List<Item> items = view.getItems();
        boolean z10 = items == null || items.isEmpty();
        if (!zAreEqual) {
            hideShimmerUi();
            if (z10) {
                collapseWidget();
                return;
            } else {
                expandWidget();
                setContentVisibility(0, view);
                return;
            }
        }
        ComposeView composeView = this.viewBinding.composeView;
        Intrinsics.checkNotNullExpressionValue(composeView, "composeView");
        if (composeView.getVisibility() != 0 || getShortcutItemsState().isEmpty()) {
            expandWidget();
            setContentVisibility(8, view);
            this.viewBinding.shimmerLayout.setVisibility(0);
            setupShimmerBackgrounds();
            this.viewBinding.shimmerLayout.yxejkub();
        }
    }

    private final void collapseWidget() {
        this.viewBinding.llLayout.setVisibility(8);
    }

    private final void expandWidget() {
        this.viewBinding.llLayout.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.google.common.collect.UhFXwfhx getShortcutItemsState() {
        return (com.google.common.collect.UhFXwfhx) this.shortcutItemsState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View getShortcutViewState() {
        return (View) this.shortcutViewState.getValue();
    }

    private final void hideShimmerUi() {
        this.viewBinding.shimmerLayout.mTWLV();
        this.viewBinding.shimmerLayout.setVisibility(8);
    }

    private final void hideV1Header() {
        android.view.View viewOZ7qYn;
        if (!this.viewBinding.headerViewStubV1.zPJpxWz() || (viewOZ7qYn = this.viewBinding.headerViewStubV1.oZ7qYn()) == null) {
            return;
        }
        viewOZ7qYn.setVisibility(8);
    }

    private final void setContentVisibility(int visibility, View view) {
        android.view.View viewOZ7qYn;
        String title = view.getTitle();
        boolean z10 = title == null || title.length() == 0;
        this.viewBinding.composeView.setVisibility(visibility);
        this.viewBinding.dividerTop.setVisibility(visibility);
        this.viewBinding.dividerBottom.setVisibility(visibility);
        this.viewBinding.headerTv.setVisibility((Intrinsics.areEqual("v1", getStorefrontUIType()) || visibility != 0 || z10) ? 8 : 0);
        this.viewBinding.headerTv.setImportantForAccessibility(4);
        if (!this.viewBinding.headerViewStubV1.zPJpxWz() || (viewOZ7qYn = this.viewBinding.headerViewStubV1.oZ7qYn()) == null) {
            return;
        }
        viewOZ7qYn.setVisibility((visibility != 0 || z10) ? 8 : 0);
    }

    private final void setShortcutItemsState(com.google.common.collect.UhFXwfhx uhFXwfhx) {
        this.shortcutItemsState.setValue(uhFXwfhx);
    }

    private final void setShortcutViewState(View view) {
        this.shortcutViewState.setValue(view);
    }

    private final void setupShimmerBackgrounds() {
        this.viewBinding.shimmerLayout.setBackgroundTintList(null);
        this.viewBinding.llShimmer.setBackgroundTintList(null);
        this.viewBinding.llShimmer.setBackgroundResource(R.drawable.sf_shortcut_shimmer);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iResolveColor$default = SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.SHIMMER_PILL_COLOR_NEW, R.color.sf_white, null, getmCustomAction()), false, 4, null);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        int iResolveColor$default2 = SFPaletteUtility.resolveColor$default(context2, SFPaletteUtility.createSfBgColor(SFPalette.BG.SHIMMER_BG_COLOR_NEW, R.color.white, null, getmCustomAction()), false, 4, null);
        this.viewBinding.llShimmer.setBackgroundTintList(ColorStateList.valueOf(iResolveColor$default));
        this.viewBinding.shimmerLayout.setBackgroundTintList(ColorStateList.valueOf(iResolveColor$default2));
        this.viewBinding.shimmerLayout.yxejkub();
    }

    private final void updateHeaderForV1() {
        androidx.databinding.Gyx10a headerViewStubV1 = this.viewBinding.headerViewStubV1;
        Intrinsics.checkNotNullExpressionValue(headerViewStubV1, "headerViewStubV1");
        LogUtils.d("SFShortcutWidget", "updateHeaderForV1: viewStub null? " + (headerViewStubV1.rjljd6i() == null));
        LogUtils.d("SFShortcutWidget", "updateHeaderForV1: isInflated? " + headerViewStubV1.zPJpxWz());
        if (headerViewStubV1.rjljd6i() != null && !headerViewStubV1.zPJpxWz()) {
            try {
                ViewStub viewStubRjljd6i = headerViewStubV1.rjljd6i();
                Intrinsics.checkNotNull(viewStubRjljd6i);
                viewStubRjljd6i.inflate();
                LogUtils.d("SFShortcutWidget", "updateHeaderForV1: ViewStub inflated successfully");
            } catch (Exception e10) {
                LogUtils.e("SFShortcutWidget", "updateHeaderForV1: Error inflating ViewStub", e10);
            }
        }
        WidgetHeaderLayoutV1BindingImpl widgetHeaderLayoutV1BindingImpl = (WidgetHeaderLayoutV1BindingImpl) this.viewBinding.headerViewStubV1.dUI84();
        if (widgetHeaderLayoutV1BindingImpl != null) {
            if (widgetHeaderLayoutV1BindingImpl.getRoot().getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.LayoutParams layoutParams = widgetHeaderLayoutV1BindingImpl.getRoot().getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                if (marginLayoutParams != null) {
                    marginLayoutParams.topMargin = p497q7.LNd998w.osx7Pl0E(18);
                }
            }
            WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
            ConstraintLayout accClParent = widgetHeaderLayoutV1BindingImpl.accClParent;
            Intrinsics.checkNotNullExpressionValue(accClParent, "accClParent");
            widgetUtil.setWidgetContainerPadding(accClParent, -1.0f, -1.0f, -1.0f, p497q7.LNd998w.osx7Pl0E(2));
            if (widgetHeaderLayoutV1BindingImpl.clearText.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.LayoutParams layoutParams2 = widgetHeaderLayoutV1BindingImpl.clearText.getLayoutParams();
                ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                if (marginLayoutParams2 != null) {
                    marginLayoutParams2.setMarginEnd(0);
                }
            }
            HomeRevampV3 homeRevampV3 = HomeRevampV3.INSTANCE;
            TextView titleText = widgetHeaderLayoutV1BindingImpl.titleText;
            Intrinsics.checkNotNullExpressionValue(titleText, "titleText");
            homeRevampV3.setTitleStyle(titleText, getmCustomAction());
            TextView clearText = widgetHeaderLayoutV1BindingImpl.clearText;
            Intrinsics.checkNotNullExpressionValue(clearText, "clearText");
            homeRevampV3.setHeaderCtaStyle(clearText, getmCustomAction());
        }
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public void doBinding(View view) {
        SFListener sfListener;
        Intrinsics.checkNotNullParameter(view, "view");
        super.doBinding(view);
        view.getTitle();
        List<Item> items = view.getItems();
        if (items != null) {
            items.size();
        }
        Objects.toString(view.getExternalState());
        LogUtils.d("SFShortcutWidget", "doBinding: view type " + view.getTitle() + " item size " + view.getItems().size());
        if (view.getExternalConfig() != null && view.getExternalState().equals(View.ExternalProcessingState.PROCESSED) && view.getItems().isEmpty()) {
            LogUtils.d("SFShortcutWidget", "doBinding: removing widget due to empty items & externalState is PROCESSED");
            hideShimmerUi();
            collapseWidget();
            CustomAction customAction = this.customAction;
            if (customAction == null || (sfListener = customAction.getSfListener()) == null) {
                return;
            }
            sfListener.notifyModelRemovedWithModel(getAbsoluteAdapterPosition(), view);
            return;
        }
        this.viewBinding.setVariable(net.one97.paytm.common.widgets.RFQ3AA8.ivfTYNl, view);
        this.viewBinding.setHandler(this);
        LogUtils.d("SFShortcutWidget", "doBinding: storefrontUIType=" + getStorefrontUIType());
        LogUtils.d("SFShortcutWidget", "doBinding: UI_TYPE_V1=v1");
        if (Intrinsics.areEqual("v1", getStorefrontUIType())) {
            LogUtils.d("SFShortcutWidget", "doBinding: V1 condition met, updating header view.stateMap.get(SFConstants.SHOW_SHIMMER) " + view.getStateMap().get(SFConstants.SHOW_SHIMMER));
            this.viewBinding.headerTv.setVisibility(8);
            this.viewBinding.headerTv.setImportantForAccessibility(4);
            if (view.getStateMap().get(SFConstants.SHOW_SHIMMER) != null && Intrinsics.areEqual(view.getStateMap().get(SFConstants.SHOW_SHIMMER), Boolean.FALSE) && view.getItems() != null) {
                List<Item> items2 = view.getItems();
                Intrinsics.checkNotNullExpressionValue(items2, "getItems(...)");
                if (!items2.isEmpty()) {
                    String title = view.getTitle();
                    if (title == null || title.length() == 0) {
                        hideV1Header();
                    } else {
                        updateHeaderForV1();
                    }
                }
            }
        } else {
            LogUtils.d("SFShortcutWidget", "doBinding: V1 condition not met");
            WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
            ConstraintLayout llLayout = this.viewBinding.llLayout;
            Intrinsics.checkNotNullExpressionValue(llLayout, "llLayout");
            widgetUtil.setWidgetContainerMargin(llLayout, 0.0f, 0.0f, 0.0f, 0.0f);
            String title2 = view.getTitle();
            if (title2 == null || title2.length() == 0) {
                this.viewBinding.headerTv.setVisibility(8);
                this.viewBinding.headerTv.setImportantForAccessibility(4);
            } else {
                this.viewBinding.headerTv.setVisibility(0);
                this.viewBinding.headerTv.setText(view.getTitle());
                this.viewBinding.llLayout.setContentDescription(view.getTitle());
                CommonViewBindings.setTitleViewContentDescription(this.viewBinding.headerTv, view.getTitle());
            }
        }
        ConstraintLayout constraintLayout = this.viewBinding.llLayout;
        SFPalette.BG bg2 = SFPalette.BG.BG_TRANSPARENT;
        MetaLayout metaLayout = view.getmMetaLayout();
        String bgColor = metaLayout != null ? metaLayout.getBgColor() : null;
        int i10 = R.color.transparent;
        constraintLayout.setBackgroundColor(resolveColorInVH(bg2, bgColor, i10));
        android.view.View view2 = this.viewBinding.dividerTop;
        MetaLayout metaLayout2 = view.getmMetaLayout();
        view2.setBackgroundColor(resolveColorInVH(bg2, metaLayout2 != null ? metaLayout2.getSeparatorTop() : null, i10));
        android.view.View view3 = this.viewBinding.dividerBottom;
        MetaLayout metaLayout3 = view.getmMetaLayout();
        view3.setBackgroundColor(resolveColorInVH(bg2, metaLayout3 != null ? metaLayout3.getSeparatorBottom() : null, i10));
        if (StringsKt.equals("v1", getStorefrontUIType(), true) && view.getmMetaLayout() != null) {
            WidgetUtil widgetUtil2 = WidgetUtil.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ConstraintLayout llLayout2 = this.viewBinding.llLayout;
            Intrinsics.checkNotNullExpressionValue(llLayout2, "llLayout");
            WidgetUtil.updateContainerBackGround$default(widgetUtil2, view, context, llLayout2, R.color.sf_white, null, 16, null);
        }
        view.getItems();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(view.getItems());
        HashMap<Object, Object> stateMap = view.getStateMap();
        Object obj = stateMap != null ? stateMap.get(SFConstants.SHOW_SHIMMER) : null;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) obj).booleanValue()) {
            arrayList.clear();
        }
        setShortcutViewState(view);
        setShortcutItemsState(com.google.common.collect.UhFXwfhx.copyOf((Collection) arrayList));
        if (!this.composeContentSet) {
            this.composeContentSet = true;
            this.composeView.setContent(androidx.compose.runtime.internal.RFQ3AA8.eLbhX59K(-60007206, true, new Function2<androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.viewholder.SFShortcutWidget$doBinding$1$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.SFMiYa sFMiYa, Integer num) {
                    invoke(sFMiYa, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i11) {
                    if ((i11 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                        sFMiYa.qLLw0g();
                        return;
                    }
                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                        androidx.compose.runtime.Gyx10a.rrOpSI(-60007206, i11, -1, "net.one97.storefront.view.viewholder.SFShortcutWidget.doBinding.<anonymous>.<anonymous> (SFShortcutWidget.kt:273)");
                    }
                    final View shortcutViewState = this.this$0.getShortcutViewState();
                    if (shortcutViewState == null) {
                        if (androidx.compose.runtime.Gyx10a.d3penA()) {
                            androidx.compose.runtime.Gyx10a.m7KrVcu();
                        }
                    } else {
                        final com.google.common.collect.UhFXwfhx shortcutItemsState = this.this$0.getShortcutItemsState();
                        final SFShortcutWidget sFShortcutWidget = this.this$0;
                        ThemeKt.AndroidmodulestorefrontTheme(false, false, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(1908003749, true, new Function2<androidx.compose.runtime.SFMiYa, Integer, Unit>() { // from class: net.one97.storefront.view.viewholder.SFShortcutWidget$doBinding$1$1.1

                            /* JADX INFO: renamed from: net.one97.storefront.view.viewholder.SFShortcutWidget$doBinding$1$1$1$1, reason: invalid class name and collision with other inner class name */
                            /* JADX INFO: compiled from: Obfuscated */
                            @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
                            public static final class C21261 implements Function2<androidx.compose.runtime.SFMiYa, Integer, Unit> {
                                final /* synthetic */ com.google.common.collect.UhFXwfhx $boundItems;
                                final /* synthetic */ View $boundView;
                                final /* synthetic */ SFShortcutWidget this$0;

                                public C21261(View view, com.google.common.collect.UhFXwfhx uhFXwfhx, SFShortcutWidget sFShortcutWidget) {
                                    this.$boundView = view;
                                    this.$boundItems = uhFXwfhx;
                                    this.this$0 = sFShortcutWidget;
                                }

                                /* JADX INFO: Access modifiers changed from: private */
                                public static final Unit invoke$lambda$1$lambda$0(com.google.common.collect.UhFXwfhx uhFXwfhx, SFShortcutWidget sFShortcutWidget, Item item, int i10, String event) {
                                    Intrinsics.checkNotNullParameter(item, "item");
                                    Intrinsics.checkNotNullParameter(event, "event");
                                    if (Intrinsics.areEqual(event, "Ga")) {
                                        if (CollectionsKt.getOrNull(uhFXwfhx, i10) != null) {
                                            sFShortcutWidget.handleGAImpression((Item) uhFXwfhx.get(i10), i10);
                                        }
                                    } else if (Intrinsics.areEqual(event, SFConstants.CLICK)) {
                                        sFShortcutWidget.handleDeepLink((Item) uhFXwfhx.get(i10), i10);
                                    }
                                    return Unit.INSTANCE;
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.SFMiYa sFMiYa, Integer num) {
                                    invoke(sFMiYa, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
                                    if ((i10 & 3) == 2 && sFMiYa.aXYSYCVY()) {
                                        sFMiYa.qLLw0g();
                                        return;
                                    }
                                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                        androidx.compose.runtime.Gyx10a.rrOpSI(-1033166742, i10, -1, "net.one97.storefront.view.viewholder.SFShortcutWidget.doBinding.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SFShortcutWidget.kt:282)");
                                    }
                                    View view = this.$boundView;
                                    com.google.common.collect.UhFXwfhx uhFXwfhx = this.$boundItems;
                                    String storefrontUIType = this.this$0.getStorefrontUIType();
                                    CustomAction customAction = this.this$0.getCustomAction();
                                    sFMiYa.rJCQt16(-130593192);
                                    boolean zANB31q = sFMiYa.aNB31q(this.$boundItems) | sFMiYa.aNB31q(this.this$0);
                                    final com.google.common.collect.UhFXwfhx uhFXwfhx2 = this.$boundItems;
                                    final SFShortcutWidget sFShortcutWidget = this.this$0;
                                    Object objSgXstV = sFMiYa.sgXstV();
                                    if (zANB31q || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
                                        objSgXstV = 
                                        /*  JADX ERROR: Method code generation error
                                            jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0056: CONSTRUCTOR (r2v1 'objSgXstV' java.lang.Object) = 
                                              (r0v4 'uhFXwfhx2' com.google.common.collect.UhFXwfhx A[DONT_INLINE])
                                              (r1v1 'sFShortcutWidget' net.one97.storefront.view.viewholder.SFShortcutWidget A[DONT_INLINE])
                                             A[MD:(com.google.common.collect.UhFXwfhx, net.one97.storefront.view.viewholder.SFShortcutWidget):void (m)] (LINE:12) call: net.one97.storefront.view.viewholder.ZwLPSrZ.<init>(com.google.common.collect.UhFXwfhx, net.one97.storefront.view.viewholder.SFShortcutWidget):void type: CONSTRUCTOR in method: net.one97.storefront.view.viewholder.SFShortcutWidget.doBinding.1.1.1.1.invoke(androidx.compose.runtime.SFMiYa, int):void, file: classes5.dex
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                            	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                            	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                            	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                            	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                            Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: net.one97.storefront.view.viewholder.ZwLPSrZ, state: NOT_LOADED
                                            	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:315)
                                            	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:807)
                                            	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                            	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                            	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                            	... 25 more
                                            */
                                        /*
                                            this = this;
                                            r0 = r14 & 3
                                            r1 = 2
                                            if (r0 != r1) goto L10
                                            boolean r0 = r13.aXYSYCVY()
                                            if (r0 != 0) goto Lc
                                            goto L10
                                        Lc:
                                            r13.qLLw0g()
                                            return
                                        L10:
                                            boolean r0 = androidx.compose.runtime.Gyx10a.d3penA()
                                            if (r0 == 0) goto L1f
                                            r0 = -1
                                            java.lang.String r1 = "net.one97.storefront.view.viewholder.SFShortcutWidget.doBinding.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SFShortcutWidget.kt:282)"
                                            r2 = -1033166742(0xffffffffc26b206a, float:-58.781654)
                                            androidx.compose.runtime.Gyx10a.rrOpSI(r2, r14, r0, r1)
                                        L1f:
                                            net.one97.storefront.modal.sfcommon.View r3 = r12.$boundView
                                            com.google.common.collect.UhFXwfhx r4 = r12.$boundItems
                                            net.one97.storefront.view.viewholder.SFShortcutWidget r14 = r12.this$0
                                            java.lang.String r5 = r14.getStorefrontUIType()
                                            net.one97.storefront.view.viewholder.SFShortcutWidget r14 = r12.this$0
                                            net.one97.storefront.widgets.callback.CustomAction r7 = r14.getCustomAction()
                                            r14 = -130593192(0xfffffffff8374e58, float:-1.4871552E34)
                                            r13.rJCQt16(r14)
                                            com.google.common.collect.UhFXwfhx r14 = r12.$boundItems
                                            boolean r14 = r13.aNB31q(r14)
                                            net.one97.storefront.view.viewholder.SFShortcutWidget r0 = r12.this$0
                                            boolean r0 = r13.aNB31q(r0)
                                            r14 = r14 | r0
                                            com.google.common.collect.UhFXwfhx r0 = r12.$boundItems
                                            net.one97.storefront.view.viewholder.SFShortcutWidget r1 = r12.this$0
                                            java.lang.Object r2 = r13.sgXstV()
                                            if (r14 != 0) goto L54
                                            androidx.compose.runtime.SFMiYa$MY3jR r14 = androidx.compose.runtime.SFMiYa.eszJ2B0a
                                            java.lang.Object r14 = r14.eszJ2B0a()
                                            if (r2 != r14) goto L5c
                                        L54:
                                            net.one97.storefront.view.viewholder.ZwLPSrZ r2 = new net.one97.storefront.view.viewholder.ZwLPSrZ
                                            r2.<init>(r0, r1)
                                            r13.z3luKc(r2)
                                        L5c:
                                            r8 = r2
                                            kotlin.jvm.functions.Function3 r8 = (kotlin.jvm.functions.Function3) r8
                                            r13.uYRSwDm()
                                            int r14 = net.one97.storefront.widgets.callback.CustomAction.$stable
                                            int r14 = r14 << 12
                                            r10 = r14 | 3072(0xc00, float:4.305E-42)
                                            r11 = 0
                                            r6 = 0
                                            r9 = r13
                                            net.one97.storefront.view.viewholder.SFComposeFlexKt.FlexWrap(r3, r4, r5, r6, r7, r8, r9, r10, r11)
                                            boolean r13 = androidx.compose.runtime.Gyx10a.d3penA()
                                            if (r13 == 0) goto L77
                                            androidx.compose.runtime.Gyx10a.m7KrVcu()
                                        L77:
                                            return
                                        */
                                        throw new UnsupportedOperationException("Method not decompiled: net.one97.storefront.view.viewholder.SFShortcutWidget$doBinding$1$1.AnonymousClass1.C21261.invoke(androidx.compose.runtime.SFMiYa, int):void");
                                    }
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.SFMiYa sFMiYa2, Integer num) {
                                    invoke(sFMiYa2, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(androidx.compose.runtime.SFMiYa sFMiYa2, int i12) {
                                    if ((i12 & 3) == 2 && sFMiYa2.aXYSYCVY()) {
                                        sFMiYa2.qLLw0g();
                                        return;
                                    }
                                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                        androidx.compose.runtime.Gyx10a.rrOpSI(1908003749, i12, -1, "net.one97.storefront.view.viewholder.SFShortcutWidget.doBinding.<anonymous>.<anonymous>.<anonymous> (SFShortcutWidget.kt:276)");
                                    }
                                    androidx.compose.material3.CPitRVD.eszJ2B0a(androidx.compose.foundation.layout.Wg91SLQ.mK94T(androidx.compose.foundation.layout.Wg91SLQ.oZ7qYn(androidx.compose.ui.JQAVH.eszJ2B0a, 0.0f, 1, null), androidx.compose.ui.RFQ3AA8.eszJ2B0a.q1ORKN(), true), null, androidx.compose.ui.graphics.ANa7XE.aXYSYCVY.ivfTYNl(), 0L, 0.0f, 0.0f, null, androidx.compose.runtime.internal.RFQ3AA8.ivfTYNl(-1033166742, true, new C21261(shortcutViewState, shortcutItemsState, sFShortcutWidget), sFMiYa2, 54), sFMiYa2, 12583302, 122);
                                    if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                        androidx.compose.runtime.Gyx10a.m7KrVcu();
                                    }
                                }
                            }, sFMiYa, 54), sFMiYa, 384, 3);
                            if (androidx.compose.runtime.Gyx10a.d3penA()) {
                                androidx.compose.runtime.Gyx10a.m7KrVcu();
                            }
                        }
                    }
                }));
            }
            updateView(view, this.viewBinding);
            this.viewBinding.executePendingBindings();
            applyWidgetState(view, "doBinding");
        }

        public final ComposeView getComposeView() {
            return this.composeView;
        }

        public final CustomAction getCustomAction() {
            return this.customAction;
        }

        public final IGAHandlerListener getGaListener() {
            return this.gaListener;
        }

        public final void setComposeView(ComposeView composeView) {
            Intrinsics.checkNotNullParameter(composeView, "<set-?>");
            this.composeView = composeView;
        }

        @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
        public void startShimmer(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            Object obj = view.getStateMap().get(SFConstants.SHOW_SHIMMER);
            if (Intrinsics.areEqual(obj instanceof Boolean ? (Boolean) obj : null, Boolean.TRUE)) {
                super.startShimmer(view);
            }
            applyWidgetState(view, "startShimmer");
        }

        @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder, net.one97.storefront.common.IConfigWidget
        public void stopShimmer(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            HashMap<Object, Object> stateMap = view.getStateMap();
            Intrinsics.checkNotNullExpressionValue(stateMap, "getStateMap(...)");
            stateMap.put(SFConstants.SHOW_SHIMMER, Boolean.FALSE);
            super.stopShimmer(view);
            applyWidgetState(view, "stopShimmer");
        }

        public final void updateView(View view, androidx.databinding.VI3TfJlk binding) {
            if (binding != null) {
                binding.setVariable(net.one97.paytm.common.widgets.RFQ3AA8.ivfTYNl, view);
            }
        }
    }
