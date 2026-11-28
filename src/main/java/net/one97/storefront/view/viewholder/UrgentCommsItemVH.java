package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import easypay.manager.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.client.MetaDetails;
import net.one97.storefront.color.SFPalette;
import net.one97.storefront.color.SFPaletteUtility;
import net.one97.storefront.databinding.UrgentCommsItemsBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.ItemCTA;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.ImageUtility;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.view.actions.UrgentRvClick;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0017\u0018\u0000 !2\u00020\u0001:\u0001!B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0017\u001a\u00020\u0013H\u0002J$\u0010\u0018\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u0016\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0000J\b\u0010\u001f\u001a\u00020 H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\""}, d2 = {"Lnet/one97/storefront/view/viewholder/UrgentCommsItemVH;", "Lnet/one97/storefront/view/viewholder/SFItemRVViewHolder;", "viewBinding", "Lnet/one97/storefront/databinding/UrgentCommsItemsBinding;", "gaListener", "Lnet/one97/storefront/listeners/IGAHandlerListener;", "customAction", "Lnet/one97/storefront/widgets/callback/CustomAction;", "<init>", "(Lnet/one97/storefront/databinding/UrgentCommsItemsBinding;Lnet/one97/storefront/listeners/IGAHandlerListener;Lnet/one97/storefront/widgets/callback/CustomAction;)V", "getViewBinding", "()Lnet/one97/storefront/databinding/UrgentCommsItemsBinding;", "getGaListener", "()Lnet/one97/storefront/listeners/IGAHandlerListener;", "getCustomAction", "()Lnet/one97/storefront/widgets/callback/CustomAction;", "bindItem", "", "data", "Lnet/one97/storefront/modal/sfcommon/Item;", "position", "", "updateUI", TooltipItemAddressModel.TYPE_ITEM, "rebindItem", "payload", "Landroid/os/Bundle;", "onClick", "urgentRvClick", "Lnet/one97/storefront/view/actions/UrgentRvClick;", "holder", "getChildVHImageView", "Landroid/widget/ImageView;", "Companion", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class UrgentCommsItemVH extends SFItemRVViewHolder {
    public static final int BORDER_WIDTH = 4;
    private final CustomAction customAction;
    private final IGAHandlerListener gaListener;
    private final UrgentCommsItemsBinding viewBinding;
    public static final int $stable = 8;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UrgentCommsItemVH(UrgentCommsItemsBinding viewBinding, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(viewBinding, iGAHandlerListener, customAction);
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        this.viewBinding = viewBinding;
        this.gaListener = iGAHandlerListener;
        this.customAction = customAction;
        SFUtils.getStorefrontUIType(customAction);
        ExtensionUtils.Companion companion = ExtensionUtils.INSTANCE;
        TextView titleTv = viewBinding.titleTv;
        Intrinsics.checkNotNullExpressionValue(titleTv, "titleTv");
        companion.setCustomFont(titleTv, getContext(), SFConstants.INTER_SEMIBOLD);
        TextView nameTv = viewBinding.nameTv;
        Intrinsics.checkNotNullExpressionValue(nameTv, "nameTv");
        companion.setCustomFont(nameTv, getContext(), SFConstants.INTER_REGULAR);
        TextView cta1Tv = viewBinding.cta1Tv;
        Intrinsics.checkNotNullExpressionValue(cta1Tv, "cta1Tv");
        companion.setCustomFont(cta1Tv, getContext(), SFConstants.INTER_MEDIUM);
        TextView cta2Tv = viewBinding.cta2Tv;
        Intrinsics.checkNotNullExpressionValue(cta2Tv, "cta2Tv");
        companion.setCustomFont(cta2Tv, getContext(), SFConstants.INTER_MEDIUM);
        if (StringsKt.equals("v1", SFUtils.getStorefrontUIType(customAction), true)) {
            ViewGroup.LayoutParams layoutParams = viewBinding.urgentCommsCl.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.topMargin = p497q7.LNd998w.osx7Pl0E(5);
                marginLayoutParams.bottomMargin = p497q7.LNd998w.osx7Pl0E(5);
                marginLayoutParams.leftMargin = p497q7.LNd998w.osx7Pl0E(8);
                marginLayoutParams.rightMargin = p497q7.LNd998w.osx7Pl0E(8);
                marginLayoutParams.height = p497q7.LNd998w.osx7Pl0E(Constants.ACTION_INCORRECT_OTP);
            }
            ViewGroup.LayoutParams layoutParams2 = viewBinding.iconIv.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
            if (marginLayoutParams2 != null) {
                marginLayoutParams2.topMargin = p497q7.LNd998w.osx7Pl0E(24);
                marginLayoutParams2.leftMargin = p497q7.LNd998w.osx7Pl0E(16);
                marginLayoutParams2.rightMargin = p497q7.LNd998w.osx7Pl0E(12);
            }
            ViewGroup.LayoutParams layoutParams3 = viewBinding.ivThreeOption.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams3 = layoutParams3 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams3 : null;
            if (marginLayoutParams3 != null) {
                marginLayoutParams3.topMargin = p497q7.LNd998w.osx7Pl0E(24);
                marginLayoutParams3.rightMargin = p497q7.LNd998w.osx7Pl0E(20);
            }
            ViewGroup.LayoutParams layoutParams4 = viewBinding.cta1Tv.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams4 = layoutParams4 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams4 : null;
            if (marginLayoutParams4 != null) {
                marginLayoutParams4.topMargin = p497q7.LNd998w.osx7Pl0E(18);
                marginLayoutParams4.bottomMargin = p497q7.LNd998w.osx7Pl0E(24);
            }
            ViewGroup.LayoutParams layoutParams5 = viewBinding.cta2Tv.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams5 = layoutParams5 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams5 : null;
            if (marginLayoutParams5 != null) {
                marginLayoutParams5.topMargin = p497q7.LNd998w.osx7Pl0E(18);
                marginLayoutParams5.bottomMargin = p497q7.LNd998w.osx7Pl0E(24);
            }
            TextView titleTv2 = viewBinding.titleTv;
            Intrinsics.checkNotNullExpressionValue(titleTv2, "titleTv");
            companion.setCustomFont(titleTv2, getContext(), SFConstants.INTER_SEMIBOLD);
            TextView nameTv2 = viewBinding.nameTv;
            Intrinsics.checkNotNullExpressionValue(nameTv2, "nameTv");
            companion.setCustomFont(nameTv2, getContext(), SFConstants.INTER_REGULAR);
            if (SFUtils.isDarkUIType(customAction)) {
                viewBinding.ivThreeOption.setImageResource(R.drawable.sf_menu_overflow_dark);
            }
            setBackground(viewBinding.urgentCommsCl, SFPalette.BG.VIEW_BG_COLOR, null, R.color.sf_white, SFPalette.BORDER.BORDER_NEGATIVE_STRONG, null, R.color.blue);
            TextView textView = viewBinding.cta1Tv;
            WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setForeground(widgetUtil.setCustomForeground(context, null, customAction));
            TextView textView2 = viewBinding.cta2Tv;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            textView2.setForeground(widgetUtil.setCustomForeground(context2, null, customAction));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClick$lambda$5(UrgentRvClick urgentRvClick, UrgentCommsItemVH urgentCommsItemVH, View view) {
        urgentRvClick.onThreeOptionClick(urgentCommsItemVH.getAbsoluteAdapterPosition(), urgentCommsItemVH);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClick$lambda$6(UrgentRvClick urgentRvClick, UrgentCommsItemVH urgentCommsItemVH, UrgentCommsItemVH urgentCommsItemVH2, View view) {
        TextView cta1Tv = urgentCommsItemVH.viewBinding.cta1Tv;
        Intrinsics.checkNotNullExpressionValue(cta1Tv, "cta1Tv");
        urgentRvClick.onCTA1Click(cta1Tv, urgentCommsItemVH2.getAbsoluteAdapterPosition());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClick$lambda$7(UrgentRvClick urgentRvClick, UrgentCommsItemVH urgentCommsItemVH, UrgentCommsItemVH urgentCommsItemVH2, View view) {
        TextView cta2Tv = urgentCommsItemVH.viewBinding.cta2Tv;
        Intrinsics.checkNotNullExpressionValue(cta2Tv, "cta2Tv");
        urgentRvClick.onCTA2Click(cta2Tv, urgentCommsItemVH2.getAbsoluteAdapterPosition());
    }

    private final void updateUI(Item item) {
        Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), R.drawable.sf_circle_with_grey_filled);
        Drawable drawableMutate = drawableOsx7Pl0E != null ? drawableOsx7Pl0E.mutate() : null;
        if (drawableMutate != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            drawableMutate.setColorFilter(SFPaletteUtility.resolveColor$default(context, SFPaletteUtility.createSfBgColor(SFPalette.BG.IMAGE_PLACEHOLDER_BG_COLOR, R.color.gray_background_color, null, this.customAction), false, 4, null), PorterDuff.Mode.SRC_IN);
        }
        Object obj = item.getStateMap().get(SFConstants.SF_META_DETAILS);
        ImageUtility.loadImageAsync(this.viewBinding.iconIv, getContext(), item.getmImageUrl(), item.getVerticalName(), drawableMutate, obj instanceof MetaDetails ? (MetaDetails) obj : null);
        Drawable background = this.viewBinding.urgentCommsCl.getBackground();
        GradientDrawable gradientDrawable = background instanceof GradientDrawable ? (GradientDrawable) background : null;
        if (gradientDrawable != null) {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            SFPalette.BORDER border = SFPalette.BORDER.BORDER_NEGATIVE_STRONG;
            int i10 = R.color.color_E7E7E7;
            Item.LayoutData layout = item.getLayout();
            gradientDrawable.setStroke(4, SFPaletteUtility.resolveColor$default(context2, SFPaletteUtility.createSfBorderColor(border, i10, layout != null ? layout.getBorderColor() : null, this.customAction), false, 4, null));
        }
        if (gradientDrawable != null) {
            Context context3 = getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            gradientDrawable.setColor(SFPaletteUtility.resolveColor$default(context3, SFPaletteUtility.createSfBgColor(SFPalette.BG.ITEM_BG_COLOR, R.color.sf_white, null, this.customAction), false, 4, null));
        }
        Drawable background2 = this.viewBinding.cta1Tv.getBackground();
        GradientDrawable gradientDrawable2 = background2 instanceof GradientDrawable ? (GradientDrawable) background2 : null;
        if (gradientDrawable2 != null) {
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            SFPalette.BG bg2 = SFPalette.BG.CTA_NEGATIVE_STRONG;
            int i11 = R.color.color_7E7E7E;
            ItemCTA cta = item.getCta();
            gradientDrawable2.setColor(SFPaletteUtility.resolveColor$default(context4, SFPaletteUtility.createSfBgColor(bg2, i11, cta != null ? cta.getBgColor() : null, this.customAction), false, 4, null));
        }
        setBackground(this.viewBinding.cta2Tv, SFPalette.BG.CTA_UNIVERSAL_LIGHT, null, R.color.sf_white, SFPalette.BORDER.CTA_BORDER_NEUTRAL_WEAK, null, R.color.color_101010);
        ItemCTA cta2 = item.getCta();
        String imageUrl = cta2 != null ? cta2.getImageUrl() : null;
        if (imageUrl == null || imageUrl.length() == 0) {
            this.viewBinding.cta1Tv.setCompoundDrawables(null, null, null, null);
        } else {
            com.paytm.utility.imagelib.VVpVRy.MY3jR mY3jR = com.paytm.utility.imagelib.VVpVRy.dhljW;
            Context context5 = getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR c1237MY3jREszJ2B0a = mY3jR.eszJ2B0a(context5);
            ItemCTA cta3 = item.getCta();
            com.paytm.utility.imagelib.VVpVRy.MY3jR.C1237MY3jR.u4hrVG5i(c1237MY3jREszJ2B0a, cta3 != null ? cta3.getImageUrl() : null, null, 2, null).ivfTYNl(B7.AAnYcst.ALL).gbFHS2(null, new B7.RFQ3AA8() { // from class: net.one97.storefront.view.viewholder.UrgentCommsItemVH.updateUI.1
                @Override // B7.RFQ3AA8
                public void onSuccess(Drawable drawable, B7.LNd998w dataSource) {
                    if (drawable != null) {
                        UrgentCommsItemVH urgentCommsItemVH = UrgentCommsItemVH.this;
                        Resources resources = urgentCommsItemVH.getViewBinding().getRoot().getContext().getResources();
                        int i12 = R.dimen.dimen_16dp;
                        drawable.setBounds(0, 0, resources.getDimensionPixelSize(i12), urgentCommsItemVH.getViewBinding().getRoot().getContext().getResources().getDimensionPixelSize(i12));
                    }
                    UrgentCommsItemVH.this.getViewBinding().cta1Tv.setCompoundDrawables(null, null, drawable, null);
                }

                @Override // B7.RFQ3AA8
                public void onError(Exception exception) {
                }
            });
        }
        ItemCTA cta4 = item.getCta();
        String label = cta4 != null ? cta4.getLabel() : null;
        if (label == null || label.length() == 0) {
            return;
        }
        int iOsx7Pl0E = StringsKt.equals("v1", SFUtils.getStorefrontUIType(this.customAction), true) ? p497q7.LNd998w.osx7Pl0E(12) : p497q7.LNd998w.osx7Pl0E(6);
        ViewGroup.LayoutParams layoutParams = this.viewBinding.cta2Tv.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMargins(iOsx7Pl0E, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
        this.viewBinding.cta2Tv.setLayoutParams(marginLayoutParams);
    }

    @Override // net.one97.storefront.view.viewholder.SFItemRVViewHolder
    public void bindItem(Item data, int position) {
        Intrinsics.checkNotNullParameter(data, "data");
        updateUI(data);
        this.viewBinding.setVariable(BR.listener, this.gaListener);
        data.setEventLabel2GA(data.getUniqueId());
        super.bindItem(data, position);
    }

    @Override // net.one97.storefront.view.viewholder.SFItemRVViewHolder, net.one97.storefront.view.viewholder.SFBaseViewHolder
    public ImageView getChildVHImageView() {
        SFBaseImageView iconIv = this.viewBinding.iconIv;
        Intrinsics.checkNotNullExpressionValue(iconIv, "iconIv");
        return iconIv;
    }

    public final CustomAction getCustomAction() {
        return this.customAction;
    }

    public final IGAHandlerListener getGaListener() {
        return this.gaListener;
    }

    public final UrgentCommsItemsBinding getViewBinding() {
        return this.viewBinding;
    }

    public final void onClick(final UrgentRvClick urgentRvClick, final UrgentCommsItemVH holder) {
        Intrinsics.checkNotNullParameter(urgentRvClick, "urgentRvClick");
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.viewBinding.ivThreeOption.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.viewholder.FKpFo
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UrgentCommsItemVH.onClick$lambda$5(urgentRvClick, holder, view);
            }
        });
        this.viewBinding.cta1Tv.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.viewholder.GXDtP
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UrgentCommsItemVH.onClick$lambda$6(urgentRvClick, this, holder, view);
            }
        });
        this.viewBinding.cta2Tv.setOnClickListener(new View.OnClickListener() { // from class: net.one97.storefront.view.viewholder.Eu8HaRy
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UrgentCommsItemVH.onClick$lambda$7(urgentRvClick, this, holder, view);
            }
        });
    }

    @Override // net.one97.storefront.view.viewholder.SFItemRVViewHolder
    public void rebindItem(Item data, int position, Bundle payload) {
        setGAData(data != null ? data.getGaData() : null);
        this.viewBinding.setItem(data);
    }
}
