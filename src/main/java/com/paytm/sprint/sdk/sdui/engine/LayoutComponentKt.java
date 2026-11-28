package com.paytm.sprint.sdk.sdui.engine;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.common.viewmodel.BaseViewModel;
import net.one97.storefront.utils.ItemViewHolderFactory;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0002¨\u0006\u0005"}, d2 = {"nudgeOrNull", "Lcom/paytm/sprint/sdk/sdui/engine/NudgeConfig;", "Lcom/paytm/sprint/sdk/sdui/engine/LayoutComponent;", "componentType", "", "sprint-sdk_release"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LayoutComponentKt {
    public static final String componentType(LayoutComponent layoutComponent) {
        Intrinsics.checkNotNullParameter(layoutComponent, "<this>");
        if (layoutComponent instanceof LayoutComponent.Column) {
            return "column";
        }
        if (layoutComponent instanceof LayoutComponent.Row) {
            return "row";
        }
        if (layoutComponent instanceof LayoutComponent.Box) {
            return "box";
        }
        if (layoutComponent instanceof LayoutComponent.Text) {
            return "text";
        }
        if (layoutComponent instanceof LayoutComponent.RichText) {
            return "richText";
        }
        if (layoutComponent instanceof LayoutComponent.Button) {
            return "button";
        }
        if (layoutComponent instanceof LayoutComponent.Card) {
            return BaseViewModel.PaymentType.CARD;
        }
        if (layoutComponent instanceof LayoutComponent.Image) {
            return "image";
        }
        if (layoutComponent instanceof LayoutComponent.Rive) {
            return "rive";
        }
        if (layoutComponent instanceof LayoutComponent.Spacer) {
            return "spacer";
        }
        if (layoutComponent instanceof LayoutComponent.LazyList) {
            return "lazyList";
        }
        if (layoutComponent instanceof LayoutComponent.LazyGrid) {
            return "lazyGrid";
        }
        if (layoutComponent instanceof LayoutComponent.Divider) {
            return "divider";
        }
        if (layoutComponent instanceof LayoutComponent.Icon) {
            return ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON;
        }
        if (layoutComponent instanceof LayoutComponent.TextField) {
            return "textField";
        }
        if (layoutComponent instanceof LayoutComponent.SearchBar) {
            return "searchBar";
        }
        if (layoutComponent instanceof LayoutComponent.Checkbox) {
            return "checkbox";
        }
        if (layoutComponent instanceof LayoutComponent.Switch) {
            return "switch";
        }
        if (layoutComponent instanceof LayoutComponent.LinearProgress) {
            return "linearProgress";
        }
        if (layoutComponent instanceof LayoutComponent.CircularProgress) {
            return "circularProgress";
        }
        if (layoutComponent instanceof LayoutComponent.Custom) {
            return "custom";
        }
        if (layoutComponent instanceof LayoutComponent.RefNode) {
            return "refNode";
        }
        if (layoutComponent instanceof LayoutComponent.Dialog) {
            return "dialog";
        }
        if (layoutComponent instanceof LayoutComponent.BottomSheet) {
            return "bottomSheet";
        }
        if (layoutComponent instanceof LayoutComponent.Tabs) {
            return "tabs";
        }
        if (layoutComponent instanceof LayoutComponent.CollapsingLayout) {
            return "collapsingLayout";
        }
        if (layoutComponent instanceof LayoutComponent.TopBar) {
            return "topBar";
        }
        if (layoutComponent instanceof LayoutComponent.Lottie) {
            return "lottie";
        }
        throw new NoWhenBranchMatchedException();
    }

    public static final NudgeConfig nudgeOrNull(LayoutComponent layoutComponent) {
        Intrinsics.checkNotNullParameter(layoutComponent, "<this>");
        if (layoutComponent instanceof LayoutComponent.Column) {
            return ((LayoutComponent.Column) layoutComponent).getNudge();
        }
        if (layoutComponent instanceof LayoutComponent.Row) {
            return ((LayoutComponent.Row) layoutComponent).getNudge();
        }
        if (layoutComponent instanceof LayoutComponent.Box) {
            return ((LayoutComponent.Box) layoutComponent).getNudge();
        }
        if (layoutComponent instanceof LayoutComponent.Text) {
            return ((LayoutComponent.Text) layoutComponent).getNudge();
        }
        if (layoutComponent instanceof LayoutComponent.RichText) {
            return ((LayoutComponent.RichText) layoutComponent).getNudge();
        }
        if (layoutComponent instanceof LayoutComponent.Button) {
            return ((LayoutComponent.Button) layoutComponent).getNudge();
        }
        if (layoutComponent instanceof LayoutComponent.Card) {
            return ((LayoutComponent.Card) layoutComponent).getNudge();
        }
        if (layoutComponent instanceof LayoutComponent.Image) {
            return ((LayoutComponent.Image) layoutComponent).getNudge();
        }
        if (layoutComponent instanceof LayoutComponent.Rive) {
            return ((LayoutComponent.Rive) layoutComponent).getNudge();
        }
        if (layoutComponent instanceof LayoutComponent.Spacer) {
            return ((LayoutComponent.Spacer) layoutComponent).getNudge();
        }
        if (layoutComponent instanceof LayoutComponent.LazyList) {
            return ((LayoutComponent.LazyList) layoutComponent).getNudge();
        }
        if (layoutComponent instanceof LayoutComponent.LazyGrid) {
            return ((LayoutComponent.LazyGrid) layoutComponent).getNudge();
        }
        if (layoutComponent instanceof LayoutComponent.Divider) {
            return ((LayoutComponent.Divider) layoutComponent).getNudge();
        }
        if (layoutComponent instanceof LayoutComponent.Icon) {
            return ((LayoutComponent.Icon) layoutComponent).getNudge();
        }
        if (layoutComponent instanceof LayoutComponent.TextField) {
            return ((LayoutComponent.TextField) layoutComponent).getNudge();
        }
        if (layoutComponent instanceof LayoutComponent.SearchBar) {
            return ((LayoutComponent.SearchBar) layoutComponent).getNudge();
        }
        if (layoutComponent instanceof LayoutComponent.Checkbox) {
            return ((LayoutComponent.Checkbox) layoutComponent).getNudge();
        }
        if (layoutComponent instanceof LayoutComponent.Switch) {
            return ((LayoutComponent.Switch) layoutComponent).getNudge();
        }
        if (layoutComponent instanceof LayoutComponent.LinearProgress) {
            return ((LayoutComponent.LinearProgress) layoutComponent).getNudge();
        }
        if (layoutComponent instanceof LayoutComponent.CircularProgress) {
            return ((LayoutComponent.CircularProgress) layoutComponent).getNudge();
        }
        if (layoutComponent instanceof LayoutComponent.Custom) {
            return ((LayoutComponent.Custom) layoutComponent).getNudge();
        }
        if (layoutComponent instanceof LayoutComponent.RefNode) {
            return null;
        }
        if (layoutComponent instanceof LayoutComponent.Dialog) {
            return ((LayoutComponent.Dialog) layoutComponent).getNudge();
        }
        if (layoutComponent instanceof LayoutComponent.BottomSheet) {
            return ((LayoutComponent.BottomSheet) layoutComponent).getNudge();
        }
        if (layoutComponent instanceof LayoutComponent.Tabs) {
            return ((LayoutComponent.Tabs) layoutComponent).getNudge();
        }
        if (layoutComponent instanceof LayoutComponent.CollapsingLayout) {
            return ((LayoutComponent.CollapsingLayout) layoutComponent).getNudge();
        }
        if (layoutComponent instanceof LayoutComponent.TopBar) {
            return ((LayoutComponent.TopBar) layoutComponent).getNudge();
        }
        if (layoutComponent instanceof LayoutComponent.Lottie) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }
}
