package net.one97.storefront.view.viewholder;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.customviews.SFRobotoTextView;
import net.one97.storefront.databinding.CbItemClaimOffersBinding;
import net.one97.storefront.databinding.CbItemRedeemOffersBinding;
import net.one97.storefront.databinding.Item1x3Binding;
import net.one97.storefront.databinding.ItemBanner3xnBinding;
import net.one97.storefront.databinding.ItemCaroselTwoBinding;
import net.one97.storefront.databinding.ItemCarouselBs1Binding;
import net.one97.storefront.databinding.ItemCarouselOneBinding;
import net.one97.storefront.databinding.ItemLandscapeCarouselBinding;
import net.one97.storefront.databinding.ItemLandscapeCarouselV2Binding;
import net.one97.storefront.databinding.ItemSmartIconGridBinding;
import net.one97.storefront.databinding.ItemSquareBannerBinding;
import net.one97.storefront.databinding.ItemSquareCardCarouselBinding;
import net.one97.storefront.databinding.LytBannerItemBinding;
import net.one97.storefront.databinding.LytThinBannerSmallBinding;
import net.one97.storefront.databinding.SfItemTiBinding;
import net.one97.storefront.databinding.SfsItemCarouselToiBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.utils.BannerNxnLayoutSpec;
import net.one97.storefront.utils.ExtensionUtils;
import net.one97.storefront.utils.HomeRevampV3;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.RoundedImageViewUtility;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.SFSColorUtils;
import net.one97.storefront.utils.SFUtils;
import net.one97.storefront.utils.WidgetUtil;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class SFItemRVViewHolder extends ClickableRVChildViewHolder {
    private static final float SUBTEXT_SIZE = 10.0f;
    private boolean bannerNxnCellRevampApplied;
    private CustomAction customAction;
    private androidx.databinding.VI3TfJlk mChildBinding;
    private String widgetType;

    public SFItemRVViewHolder(androidx.databinding.VI3TfJlk vI3TfJlk, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        super(vI3TfJlk, iGAHandlerListener, customAction);
        this.mChildBinding = vI3TfJlk;
        this.customAction = customAction;
        if (vI3TfJlk instanceof LytBannerItemBinding) {
            ((LytBannerItemBinding) vI3TfJlk).avatar.parentVH = this;
        } else if (vI3TfJlk instanceof LytThinBannerSmallBinding) {
            ((LytThinBannerSmallBinding) vI3TfJlk).avatar.parentVH = this;
        }
        if ("v2".equalsIgnoreCase(getStorefrontUIType())) {
            androidx.databinding.VI3TfJlk vI3TfJlk2 = this.mChildBinding;
            if (vI3TfJlk2 instanceof ItemCarouselBs1Binding) {
                updateCarouselBs1WidgetForV2Type((ItemCarouselBs1Binding) vI3TfJlk2);
            } else if (vI3TfJlk2 instanceof ItemCaroselTwoBinding) {
                updateCarouselTwoWidgetForV2Type((ItemCaroselTwoBinding) vI3TfJlk2);
            } else if (vI3TfJlk2 instanceof SfsItemCarouselToiBinding) {
                updateCarouselToiWidgetForV2Type((SfsItemCarouselToiBinding) vI3TfJlk2);
            }
        }
    }

    private void bindBannerNxnCell() {
        View root;
        SFBaseImageView sFBaseImageView;
        androidx.databinding.VI3TfJlk vI3TfJlk = this.mChildBinding;
        if (vI3TfJlk instanceof ItemBanner3xnBinding) {
            ItemBanner3xnBinding itemBanner3xnBinding = (ItemBanner3xnBinding) vI3TfJlk;
            root = itemBanner3xnBinding.getRoot();
            sFBaseImageView = itemBanner3xnBinding.avatar;
        } else if (vI3TfJlk instanceof ItemSquareBannerBinding) {
            ItemSquareBannerBinding itemSquareBannerBinding = (ItemSquareBannerBinding) vI3TfJlk;
            root = itemSquareBannerBinding.getRoot();
            sFBaseImageView = itemSquareBannerBinding.avatar;
        } else {
            root = null;
            sFBaseImageView = null;
        }
        if (root == null || sFBaseImageView == null) {
            return;
        }
        BannerNxnLayoutSpec bannerNxnLayoutSpec = HomeRevampV3.bannerNxnLayoutSpec(this.widgetType);
        if (HomeRevampV3.shouldApplyBannerNxnV1New(getStorefrontUIType(), this.customAction, this.widgetType) && bannerNxnLayoutSpec != null) {
            HomeRevampV3.applyBannerNxnCell(root, sFBaseImageView, this.widgetType);
            this.bannerNxnCellRevampApplied = true;
        } else if (this.bannerNxnCellRevampApplied) {
            HomeRevampV3.clearBannerNxnCell(root, sFBaseImageView, this.widgetType);
            this.bannerNxnCellRevampApplied = false;
        }
    }

    private boolean isWishListed(Item item) {
        if (item == null || !SFBaseViewHolder.isSfImplementationAvailable()) {
            return false;
        }
        return SFArtifact.getInstance().getCommunicationListener().isProductAlreadyInWishList(SFArtifact.getInstance().getContext(), String.valueOf(item.getmItemId()));
    }

    private void updateBgDrawable(ConstraintLayout constraintLayout, Item item) {
        try {
            constraintLayout.setBackground(WidgetUtil.getItemBorderColor(item));
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    private void updateCarouselBs1WidgetForV2Type(ItemCarouselBs1Binding itemCarouselBs1Binding) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) itemCarouselBs1Binding.accBs1LlParent.getLayoutParams();
        marginLayoutParams.topMargin = 0;
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        marginLayoutParams.rightMargin = (int) widgetUtil.getWLeftRightMarginV2();
        itemCarouselBs1Binding.accBs1LlParent.setLayoutParams(marginLayoutParams);
        itemCarouselBs1Binding.tvName.setTextSize(1, widgetUtil.getTitleSizeV2());
        ExtensionUtils.Companion companion = ExtensionUtils.INSTANCE;
        SFRobotoTextView sFRobotoTextView = itemCarouselBs1Binding.tvName;
        companion.setCustomFont(sFRobotoTextView, sFRobotoTextView.getContext(), SFConstants.INTER_MEDIUM);
    }

    private void updateCarouselToiWidgetForV2Type(SfsItemCarouselToiBinding sfsItemCarouselToiBinding) {
        SFRobotoTextView sFRobotoTextView = sfsItemCarouselToiBinding.title;
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        sFRobotoTextView.setTextSize(1, widgetUtil.getTitleSizeV2());
        ExtensionUtils.Companion companion = ExtensionUtils.INSTANCE;
        SFRobotoTextView sFRobotoTextView2 = sfsItemCarouselToiBinding.title;
        companion.setCustomFont(sFRobotoTextView2, sFRobotoTextView2.getContext(), SFConstants.INTER_SEMIBOLD);
        sfsItemCarouselToiBinding.titletxt.setTextSize(1, 10.0f);
        SFRobotoTextView sFRobotoTextView3 = sfsItemCarouselToiBinding.titletxt;
        companion.setCustomFont(sFRobotoTextView3, sFRobotoTextView3.getContext(), SFConstants.INTER_REGULAR);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) sfsItemCarouselToiBinding.iconImage.getLayoutParams();
        marginLayoutParams.topMargin = (int) widgetUtil.getWTopBottomItemSpacingV2();
        sfsItemCarouselToiBinding.iconImage.setLayoutParams(marginLayoutParams);
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) sfsItemCarouselToiBinding.titletxt.getLayoutParams();
        marginLayoutParams2.topMargin = (int) widgetUtil.getWTopBottomItemSpacingV2();
        sfsItemCarouselToiBinding.titletxt.setLayoutParams(marginLayoutParams2);
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) sfsItemCarouselToiBinding.title.getLayoutParams();
        layoutParams.zPJpxWz = -1;
        layoutParams.q1ORKN = sfsItemCarouselToiBinding.one.getId();
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = (int) widgetUtil.getWTopBottomItemSpacingV2();
        sfsItemCarouselToiBinding.titletxt.setLayoutParams(marginLayoutParams2);
    }

    private void updateCarouselTwoWidgetForV2Type(ItemCaroselTwoBinding itemCaroselTwoBinding) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) itemCaroselTwoBinding.parentView.getLayoutParams();
        WidgetUtil widgetUtil = WidgetUtil.INSTANCE;
        marginLayoutParams.setMarginEnd((int) widgetUtil.getWLeftRightMarginV2());
        itemCaroselTwoBinding.parentView.setLayoutParams(marginLayoutParams);
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) itemCaroselTwoBinding.separator.getLayoutParams();
        marginLayoutParams2.setMarginStart((int) widgetUtil.getWLeftRightMarginV2());
        itemCaroselTwoBinding.separator.setLayoutParams(marginLayoutParams2);
    }

    private void updateTextColor(Item.LayoutData layoutData) {
        Context context = this.mChildBinding.getRoot().getContext();
        int i10 = R.color.color_101010;
        int iELbhX59K = fc6oya3h.RFQ3AA8.eLbhX59K(context, i10);
        Context context2 = this.mChildBinding.getRoot().getContext();
        int i11 = R.color.color_8A101010;
        int iELbhX59K2 = fc6oya3h.RFQ3AA8.eLbhX59K(context2, i11);
        if (layoutData != null) {
            iELbhX59K = SFSColorUtils.getParsedColor(layoutData.getTitleTextColor(), this.mChildBinding.getRoot().getContext(), i10);
            iELbhX59K2 = SFSColorUtils.getParsedColor(layoutData.getNameTextColor(), this.mChildBinding.getRoot().getContext(), i11);
        }
        ((SfsItemCarouselToiBinding) this.mChildBinding).title.setTextColor(iELbhX59K);
        ((SfsItemCarouselToiBinding) this.mChildBinding).titletxt.setTextColor(iELbhX59K2);
    }

    public void attachItem(Item item) {
        if (getGAData() != null) {
            item.setParentPosition(getGAData());
            item.setGaData(getGAData());
        }
        SFUtils.logPulseJourney("attaching pos = " + getAdapterPosition(), item);
        item.setViewPortPosition(getAdapterPosition());
        handleTooltipForItem(item, getAdapterPosition());
    }

    public void bindItem(Item item, int i10) {
        RoundedImageViewUtility roundedImageViewUtility;
        if (item != null) {
            enableItemClick();
            setGAData(item.getGaData());
            this.mChildBinding.setVariable(BR.item, item);
            this.mChildBinding.setVariable(BR.handler, this);
            this.mChildBinding.setVariable(BR.position, Integer.valueOf(i10));
            this.mChildBinding.setVariable(BR.customAction, this.customAction);
            setVHToImageView();
            try {
                CustomAction customAction = this.customAction;
                if (customAction != null && customAction.getIsfContainerDataProvider() != null && this.customAction.getIsfContainerDataProvider().getPageObstructions().invoke() != null) {
                    List<View> listInvoke = this.customAction.getIsfContainerDataProvider().getPageObstructions().invoke();
                    LogUtils.d("ads-obstruction", "inside  ads-obstruction kotlinList = " + listInvoke.toString());
                    ArrayList arrayList = listInvoke instanceof ArrayList ? (ArrayList) listInvoke : new ArrayList(listInvoke);
                    LogUtils.d("ads-obstruction", "banners " + new ArrayList(arrayList));
                    androidx.databinding.VI3TfJlk vI3TfJlk = this.mChildBinding;
                    if (vI3TfJlk instanceof LytBannerItemBinding) {
                        ((LytBannerItemBinding) vI3TfJlk).avatar.parentVH = this;
                    } else if (vI3TfJlk instanceof LytThinBannerSmallBinding) {
                        ((LytThinBannerSmallBinding) vI3TfJlk).avatar.parentVH = this;
                    }
                    LogUtils.d("ads-obstruction", "inside  ads-obstruction list = " + arrayList.toString());
                }
                androidx.databinding.VI3TfJlk vI3TfJlk2 = this.mChildBinding;
                if (vI3TfJlk2 instanceof ItemLandscapeCarouselV2Binding) {
                    ItemLandscapeCarouselV2Binding itemLandscapeCarouselV2Binding = (ItemLandscapeCarouselV2Binding) vI3TfJlk2;
                    ViewGroup.LayoutParams layoutParams = itemLandscapeCarouselV2Binding.accLcItemLayout.getLayoutParams();
                    if (item.getLabelHelperSet() == null || !item.getLabelHelperSet().contains(1)) {
                        layoutParams.height = WidgetUtil.INSTANCE.getCardCarouselMinHeight().intValue();
                    } else {
                        layoutParams.height = WidgetUtil.INSTANCE.getCardCarouselMaxHeight().intValue();
                    }
                    itemLandscapeCarouselV2Binding.accLcItemLayout.setLayoutParams(layoutParams);
                }
            } catch (Exception e10) {
                LogUtils.e("ads-obstruction", "Exception in ads-obstruction e = " + e10.getMessage());
            }
            this.mChildBinding.executePendingBindings();
            bindBannerNxnCell();
            androidx.databinding.VI3TfJlk vI3TfJlk3 = this.mChildBinding;
            if (vI3TfJlk3 instanceof ItemCarouselOneBinding) {
                ItemCarouselOneBinding itemCarouselOneBinding = (ItemCarouselOneBinding) vI3TfJlk3;
                RecyclerView.GU39Hcg bindingAdapter = getBindingAdapter();
                HomeRevampV3.applyCarousel1Cell(itemCarouselOneBinding.getRoot(), itemCarouselOneBinding.avatar, this.customAction, item.getParentType(), getStorefrontUIType(), bindingAdapter != null && bindingAdapter.getItemCount() > 0 && i10 == bindingAdapter.getItemCount() - 1, item);
                if (HomeRevampV3.isCarousel1V1New(item.getParentType(), getStorefrontUIType(), this.customAction)) {
                    ClickableRVChildViewHolder.setImagePostMeasure(itemCarouselOneBinding.avatar, item, 24, false, getContext());
                }
            }
            androidx.databinding.VI3TfJlk vI3TfJlk4 = this.mChildBinding;
            if (vI3TfJlk4 instanceof ItemCaroselTwoBinding) {
                ItemCaroselTwoBinding itemCaroselTwoBinding = (ItemCaroselTwoBinding) vI3TfJlk4;
                RecyclerView.GU39Hcg bindingAdapter2 = getBindingAdapter();
                HomeRevampV3.applyCarousel2Cell(itemCaroselTwoBinding.parentView, itemCaroselTwoBinding.avatar, this.customAction, item.getParentType(), getStorefrontUIType(), bindingAdapter2 != null && bindingAdapter2.getItemCount() > 0 && i10 == bindingAdapter2.getItemCount() - 1, item, itemCaroselTwoBinding.separator);
                if (!HomeRevampV3.isCarousel2V1New(item.getParentType(), getStorefrontUIType(), this.customAction)) {
                    itemCaroselTwoBinding.separator.setVisibility(0);
                }
                if (HomeRevampV3.isCarousel2V1New(item.getParentType(), getStorefrontUIType(), this.customAction)) {
                    ClickableRVChildViewHolder.setImagePostMeasure(itemCaroselTwoBinding.avatar, item, 24, false, getContext());
                }
            }
            androidx.databinding.VI3TfJlk vI3TfJlk5 = this.mChildBinding;
            if (vI3TfJlk5 instanceof ItemLandscapeCarouselV2Binding) {
                ItemLandscapeCarouselV2Binding itemLandscapeCarouselV2Binding2 = (ItemLandscapeCarouselV2Binding) vI3TfJlk5;
                RecyclerView.GU39Hcg bindingAdapter3 = getBindingAdapter();
                HomeRevampV3.applyLandscapeCardCarouselCell(itemLandscapeCarouselV2Binding2.getRoot(), itemLandscapeCarouselV2Binding2.imgItem, this.customAction, item.getParentType(), getStorefrontUIType(), bindingAdapter3 != null && bindingAdapter3.getItemCount() > 0 && i10 == bindingAdapter3.getItemCount() - 1, item);
            } else if (vI3TfJlk5 instanceof ItemLandscapeCarouselBinding) {
                ItemLandscapeCarouselBinding itemLandscapeCarouselBinding = (ItemLandscapeCarouselBinding) vI3TfJlk5;
                RecyclerView.GU39Hcg bindingAdapter4 = getBindingAdapter();
                HomeRevampV3.applyLandscapeCardCarouselCell(itemLandscapeCarouselBinding.getRoot(), itemLandscapeCarouselBinding.imgItem, this.customAction, item.getParentType(), getStorefrontUIType(), bindingAdapter4 != null && bindingAdapter4.getItemCount() > 0 && i10 == bindingAdapter4.getItemCount() - 1, item);
            }
            if ((this.mChildBinding instanceof ItemCarouselBs1Binding) && "v1".equalsIgnoreCase(getStorefrontUIType())) {
                HomeRevampV3.INSTANCE.setItemTextStyle(((ItemCarouselBs1Binding) this.mChildBinding).tvName, this.customAction);
            }
            if ((this.mChildBinding instanceof ItemCarouselBs1Binding) && "v2".equalsIgnoreCase(getStorefrontUIType()) && (roundedImageViewUtility = ((ItemCarouselBs1Binding) this.mChildBinding).imgBs1) != null) {
                roundedImageViewUtility.setClipCornerRadiusDp(0);
            }
            if ("v2".equalsIgnoreCase(getStorefrontUIType())) {
                androidx.databinding.VI3TfJlk vI3TfJlk6 = this.mChildBinding;
                if (vI3TfJlk6 instanceof SfsItemCarouselToiBinding) {
                    ((SfsItemCarouselToiBinding) vI3TfJlk6).bgImage.setImageResource(0);
                    updateBgDrawable(((SfsItemCarouselToiBinding) this.mChildBinding).one, item);
                    updateTextColor(item.getLayout());
                }
            }
        }
    }

    public void detachItem(Item item) {
        SFUtils.logPulseJourney("De-attaching pos = " + getAdapterPosition(), item);
        item.setViewPortPosition(-1);
    }

    public String getBadgeText(Item item) {
        try {
            return item.getBadges().get(0).getmText();
        } catch (IndexOutOfBoundsException | NullPointerException unused) {
            return "";
        }
    }

    public String getBadgeUrl(Item item) {
        try {
            return item.getBadges().get(0).getmImageUrl();
        } catch (IndexOutOfBoundsException | NullPointerException unused) {
            return "";
        }
    }

    public int getCarouselBs1ItemImageCornerRadiusDp() {
        return "v1".equalsIgnoreCase(getStorefrontUIType()) ? 18 : 0;
    }

    @Override // net.one97.storefront.view.viewholder.SFBaseViewHolder
    public ImageView getChildVHImageView() {
        if (this.mChildBinding == null) {
            return null;
        }
        LogUtils.d("testing", "mChildBinding = " + this.mChildBinding);
        androidx.databinding.VI3TfJlk vI3TfJlk = this.mChildBinding;
        if (vI3TfJlk instanceof LytBannerItemBinding) {
            return ((LytBannerItemBinding) vI3TfJlk).avatar;
        }
        if (vI3TfJlk instanceof LytThinBannerSmallBinding) {
            return ((LytThinBannerSmallBinding) vI3TfJlk).avatar;
        }
        if (vI3TfJlk instanceof ItemBanner3xnBinding) {
            return ((ItemBanner3xnBinding) vI3TfJlk).avatar;
        }
        if (vI3TfJlk instanceof ItemSquareBannerBinding) {
            return ((ItemSquareBannerBinding) vI3TfJlk).avatar;
        }
        if (vI3TfJlk instanceof ItemCarouselOneBinding) {
            return ((ItemCarouselOneBinding) vI3TfJlk).avatar;
        }
        if (vI3TfJlk instanceof ItemCaroselTwoBinding) {
            return ((ItemCaroselTwoBinding) vI3TfJlk).avatar;
        }
        if (vI3TfJlk instanceof ItemCarouselBs1Binding) {
            return ((ItemCarouselBs1Binding) vI3TfJlk).imgBs1;
        }
        if (vI3TfJlk instanceof SfsItemCarouselToiBinding) {
            return ((SfsItemCarouselToiBinding) vI3TfJlk).bgImage;
        }
        if (vI3TfJlk instanceof ItemLandscapeCarouselV2Binding) {
            return ((ItemLandscapeCarouselV2Binding) vI3TfJlk).imgItem;
        }
        if (vI3TfJlk instanceof SfItemTiBinding) {
            return ((SfItemTiBinding) vI3TfJlk).icon;
        }
        if (vI3TfJlk instanceof ItemSmartIconGridBinding) {
            return ((ItemSmartIconGridBinding) vI3TfJlk).imgItem;
        }
        if (vI3TfJlk instanceof Item1x3Binding) {
            return ((Item1x3Binding) vI3TfJlk).iconIv;
        }
        if (vI3TfJlk instanceof CbItemRedeemOffersBinding) {
            return ((CbItemRedeemOffersBinding) vI3TfJlk).offerBackgroundImage;
        }
        if (vI3TfJlk instanceof CbItemClaimOffersBinding) {
            return ((CbItemClaimOffersBinding) vI3TfJlk).ivClaimOffer;
        }
        if (vI3TfJlk instanceof ItemSquareCardCarouselBinding) {
            return ((ItemSquareCardCarouselBinding) vI3TfJlk).iconIv;
        }
        return null;
    }

    @Override // net.one97.storefront.view.viewholder.ClickableRVChildViewHolder
    public View.OnClickListener getClickListener(final Item item, final int i10) {
        return new View.OnClickListener() { // from class: net.one97.storefront.view.viewholder.SFItemRVViewHolder.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SFItemRVViewHolder.this.handleDeepLink(item, i10);
            }
        };
    }

    public String getFormattedCashbackTitle(Item item) {
        String str = item.getmTitle();
        try {
            DecimalFormat decimalFormat = new DecimalFormat("0.00");
            decimalFormat.setRoundingMode(RoundingMode.HALF_DOWN);
            String str2 = str.split("\\.")[0];
            String strReplace = str2.replace(",", "").replace("₹", "");
            if (strReplace.length() <= 5) {
                return str2;
            }
            String str3 = decimalFormat.format(Double.parseDouble(strReplace) / 100000.0d);
            String[] strArrSplit = str3.split("\\.");
            if (!StringUtils.isEmpty(strArrSplit[1]) && "00".equalsIgnoreCase(strArrSplit[1])) {
                str3 = strArrSplit[0];
            }
            String string = this.mChildBinding.getRoot().getContext().getString(R.string.cashback_placeholder_lakhs, str3);
            return str.contains("₹") ? this.mChildBinding.getRoot().getContext().getString(R.string.rupee_string, string) : string;
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
            return str;
        }
    }

    public String getOfferSubText(Item item) {
        try {
            return item.getOfferData().get(0).getOfferV1().getmSubtext();
        } catch (IndexOutOfBoundsException | NullPointerException unused) {
            return "";
        }
    }

    public String getOfferText(Item item) {
        try {
            return item.getOfferData().get(0).getOfferV1().getmText();
        } catch (IndexOutOfBoundsException | NullPointerException unused) {
            return "";
        }
    }

    public int getPortrait3xnItemImageCornerRadiusDp() {
        return "v1".equalsIgnoreCase(getStorefrontUIType()) ? 18 : 0;
    }

    public int getPromoTextColor(Item item) {
        return this.itemView.getResources().getColor(isItemSingleRedemptionType(item) ? R.color.sf_notification_view_color : R.color.green_text_color);
    }

    public String getRequestId() {
        if (getIgaHandlerListener() != null) {
            return getIgaHandlerListener().getClientRequestID();
        }
        return SFArtifact.isSFListenerAvailable() ? SFArtifact.getInstance().getCommunicationListener().getClientRequestID() : "";
    }

    public boolean hasBadge(Item item) {
        return !TextUtils.isEmpty(getBadgeText(item));
    }

    public boolean hasOfferText(Item item) {
        return !TextUtils.isEmpty(getOfferText(item));
    }

    public boolean hasSubOfferText(Item item) {
        return !TextUtils.isEmpty(getOfferSubText(item));
    }

    public boolean isItemSingleRedemptionType(Item item) {
        try {
            return item.getOfferData().get(0).getOfferV1().getmType().equalsIgnoreCase(SFConstants.SINGLE_REDEMPTION);
        } catch (IndexOutOfBoundsException | NullPointerException unused) {
            return false;
        }
    }

    public void rebindItem(Item item, int i10, Bundle bundle) {
        bindItem(item, i10);
    }

    public void setWidgetType(String str) {
        this.widgetType = str;
    }

    public SFItemRVViewHolder(View view) {
        super(view);
    }
}
