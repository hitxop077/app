package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.R;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.common.ViewUtils;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.databinding.ItemSmartIconButtonBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.viewbindings.CommonViewBindings;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\rH\u0016J)\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0002\u0010\u001dJ\u0018\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u00192\u0006\u0010 \u001a\u00020\rH\u0002J$\u0010!\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\r2\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016J\b\u0010$\u001a\u00020%H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\rX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\rX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000f¨\u0006&"}, d2 = {"Lnet/one97/storefront/view/viewholder/SmartIconButtonItemVH;", "Lnet/one97/storefront/view/viewholder/SFItemRVViewHolder;", "viewBinding", "Lnet/one97/storefront/databinding/ItemSmartIconButtonBinding;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "smartIconCustomAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "<init>", "(Lnet/one97/storefront/databinding/ItemSmartIconButtonBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "getViewBinding", "()Lnet/one97/storefront/databinding/ItemSmartIconButtonBinding;", "SINGLE_SPAN_MAX_WIDTH", "", "getSINGLE_SPAN_MAX_WIDTH", "()I", "MULTI_SPAN_MAX_WIDTH", "getMULTI_SPAN_MAX_WIDTH", "bindItem", "", "data", "Lnet/one97/storefront/modal/sfcommon/Item;", "position", "updateIconTextSpacing", SFConstants.VIEW, "Landroid/view/View;", "spacingLeft", "", "spacingRight", "(Landroid/view/View;FLjava/lang/Float;)V", "setIconSize", "viewToResize", "containerSize", "rebindItem", "payload", "Landroid/os/Bundle;", "getChildVHImageView", "Landroid/widget/ImageView;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class SmartIconButtonItemVH extends SFItemRVViewHolder {
    public static final int $stable = 8;
    private final int MULTI_SPAN_MAX_WIDTH;
    private final int SINGLE_SPAN_MAX_WIDTH;
    private final CustomAction smartIconCustomAction;
    private final ItemSmartIconButtonBinding viewBinding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SmartIconButtonItemVH(ItemSmartIconButtonBinding viewBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(viewBinding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        this.viewBinding = viewBinding;
        this.smartIconCustomAction = customAction;
        this.SINGLE_SPAN_MAX_WIDTH = 250;
        this.MULTI_SPAN_MAX_WIDTH = 750;
        if (StringsKt.equals("v2", getStorefrontUIType(), true)) {
            ExtensionUtils.Companion companion = ExtensionUtils.INSTANCE;
            SFRobotoTextView tvName = viewBinding.tvName;
            Intrinsics.checkNotNullExpressionValue(tvName, "tvName");
            companion.setCustomFont(tvName, viewBinding.tvName.getContext(), SFConstants.INTER_MEDIUM);
            TextView tvTitle = viewBinding.tvTitle;
            Intrinsics.checkNotNullExpressionValue(tvTitle, "tvTitle");
            companion.setCustomFont(tvTitle, viewBinding.tvTitle.getContext(), SFConstants.INTER_REGULAR);
            SFRobotoTextView sFRobotoTextView = viewBinding.tvName;
            WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
            sFRobotoTextView.setTextSize(1, widgetUtil.getTitleSizeV2());
            viewBinding.tvTitle.setTextSize(1, widgetUtil.getTitleSizeV2());
            ViewGroup.LayoutParams layoutParams = viewBinding.accSmartRl.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            Resources resources = getContext().getResources();
            int i10 = R.dimen.dimen_8dp;
            marginLayoutParams.setMarginStart((int) resources.getDimension(i10));
            marginLayoutParams.setMarginEnd((int) getContext().getResources().getDimension(i10));
        }
    }

    private final void setIconSize(View viewToResize, int containerSize) {
        ViewGroup.LayoutParams layoutParams = viewToResize.getLayoutParams();
        if (layoutParams.width == containerSize && layoutParams.height == containerSize) {
            return;
        }
        layoutParams.width = containerSize;
        layoutParams.height = containerSize;
        viewToResize.setLayoutParams(layoutParams);
    }

    private final void updateIconTextSpacing(View view, float spacingLeft, Float spacingRight) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        if (marginLayoutParams.getMarginStart() != ViewUtils.convertDpToPixel(spacingLeft, getContext())) {
            marginLayoutParams.setMarginStart(ViewUtils.convertDpToPixel(spacingLeft, getContext()));
        }
        if (spacingRight == null || marginLayoutParams.getMarginEnd() == ViewUtils.convertDpToPixel(spacingRight.floatValue(), getContext())) {
            return;
        }
        marginLayoutParams.setMarginEnd(ViewUtils.convertDpToPixel(spacingRight.floatValue(), getContext()));
    }

    public static /* synthetic */ void updateIconTextSpacing$default(SmartIconButtonItemVH smartIconButtonItemVH, View view, float f10, Float f11, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateIconTextSpacing");
        }
        if ((i10 & 4) != 0) {
            f11 = null;
        }
        smartIconButtonItemVH.updateIconTextSpacing(view, f10, f11);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0020  */
    @Override // net.one97.storefront.view.viewholder.SFItemRVViewHolder
    public void bindItem(Item data, int position) {
        int i10;
        Intrinsics.checkNotNullParameter(data, "data");
        boolean z10 = false;
        if (data.getSpanCount() != 2) {
            i10 = this.MULTI_SPAN_MAX_WIDTH;
        } else {
            String str = data.getmName();
            if ((str != null ? str.length() : 0) > 20) {
                i10 = this.SINGLE_SPAN_MAX_WIDTH;
            } else {
                i10 = this.MULTI_SPAN_MAX_WIDTH;
            }
        }
        this.viewBinding.tvName.setMaxWidth(i10);
        Resources resources = getContext().getResources();
        int i11 = R.dimen.dimen_8dp;
        int dimension = (int) resources.getDimension(i11);
        Object obj = data.getStateMap().get(SFConstants.SPAN_SIZE);
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        if (num != null && num.intValue() != -1 && num.intValue() == 3) {
            z10 = true;
        }
        SFBaseImageView buttonIcon = this.viewBinding.buttonIcon;
        Intrinsics.checkNotNullExpressionValue(buttonIcon, "buttonIcon");
        setIconSize(buttonIcon, ViewUtils.convertDpToPixel(HomeRevampV3.smartIconButtonIconSizeDp(data), getContext()));
        if (!StringsKt.equals("v2", getStorefrontUIType(), true)) {
            dimension = (int) getContext().getResources().getDimension(i11);
            LinearLayout accSmartRl = this.viewBinding.accSmartRl;
            Intrinsics.checkNotNullExpressionValue(accSmartRl, "accSmartRl");
            updateIconTextSpacing(accSmartRl, 4.0f, Float.valueOf(8.0f));
        } else if (z10) {
            LinearLayout accSmartRl2 = this.viewBinding.accSmartRl;
            Intrinsics.checkNotNullExpressionValue(accSmartRl2, "accSmartRl");
            updateIconTextSpacing$default(this, accSmartRl2, 8.0f, null, 4, null);
        } else {
            LinearLayout accSmartRl3 = this.viewBinding.accSmartRl;
            Intrinsics.checkNotNullExpressionValue(accSmartRl3, "accSmartRl");
            updateIconTextSpacing(accSmartRl3, 6.0f, Float.valueOf(12.0f));
            dimension = (int) getContext().getResources().getDimension(R.dimen.dimen_12dp);
        }
        ViewGroup.LayoutParams layoutParams = this.viewBinding.buttonIcon.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).setMarginStart(dimension);
        if ("v2".equals(getStorefrontUIType())) {
            ConstraintLayout constraintLayout = this.viewBinding.accCashbackView;
            int i12 = R.color.sf_white;
            CommonViewBindings.setStrokeAndBgColor(constraintLayout, data, i12, i12, 1);
        } else if ("v1".equals(getStorefrontUIType()) && !HomeRevampV3.isSmartIconButtonV1New(getStorefrontUIType(), this.smartIconCustomAction)) {
            if (data.getLayout() == null || data.getLayout().getMBgGradient() == null) {
                SFPalette.BG bg2 = SFPalette.BG.ITEM_BG_COLOR;
                Item.LayoutData layout = data.getLayout();
                String bgColor = layout != null ? layout.getBgColor() : null;
                int i13 = R.color.sf_white;
                int iResolveColorInVH = resolveColorInVH(bg2, bgColor, i13);
                SFPalette.BORDER border = SFPalette.BORDER.REFERRAL_ITEM_BORDER;
                Item.LayoutData layout2 = data.getLayout();
                int iResolveColorInVH2 = resolveColorInVH(border, layout2 != null ? layout2.getBorderColor() : null, i13);
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(iResolveColorInVH);
                gradientDrawable.setStroke(1, iResolveColorInVH2);
                this.viewBinding.accCashbackView.setBackground(gradientDrawable);
            } else {
                WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
                Context context = this.viewBinding.getRoot().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                ConstraintLayout constraintLayout2 = this.viewBinding.accCashbackView;
                Intrinsics.checkNotNull(constraintLayout2, "null cannot be cast to non-null type android.view.ViewGroup");
                WidgetUtil.setItemBgAndRadiusV2$default(widgetUtil, data, context, constraintLayout2, Float.valueOf(8.0f), 1, SFSColorUtils.getParsedColor(data.getLayout().getBorderColor(), this.viewBinding.getRoot().getContext(), R.color.sf_white), 0, 64, null);
            }
        }
        handleTooltipForItem(data, getAbsoluteAdapterPosition());
        super.bindItem(data, position);
        if (HomeRevampV3.isSmartIconButtonV1New(getStorefrontUIType(), this.smartIconCustomAction)) {
            View root = this.viewBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            ItemSmartIconButtonBinding itemSmartIconButtonBinding = this.viewBinding;
            HomeRevampV3.applySmartIconButtonCell(root, itemSmartIconButtonBinding.buttonIcon, itemSmartIconButtonBinding.tvName, itemSmartIconButtonBinding.tvTitle, this.smartIconCustomAction, data);
        }
    }

    @Override // net.one97.storefront.view.viewholder.SFItemRVViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public ImageView getChildVHImageView() {
        SFBaseImageView buttonIcon = this.viewBinding.buttonIcon;
        Intrinsics.checkNotNullExpressionValue(buttonIcon, "buttonIcon");
        return buttonIcon;
    }

    public final int getMULTI_SPAN_MAX_WIDTH() {
        return this.MULTI_SPAN_MAX_WIDTH;
    }

    public final int getSINGLE_SPAN_MAX_WIDTH() {
        return this.SINGLE_SPAN_MAX_WIDTH;
    }

    public final ItemSmartIconButtonBinding getViewBinding() {
        return this.viewBinding;
    }

    @Override // net.one97.storefront.view.viewholder.SFItemRVViewHolder
    public void rebindItem(Item data, int position, Bundle payload) {
        setGAData(data != null ? data.getGaData() : null);
        this.viewBinding.setItem(data);
    }
}
