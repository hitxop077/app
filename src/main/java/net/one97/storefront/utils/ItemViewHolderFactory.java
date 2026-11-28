package net.one97.storefront.utils;

import Tm.Ulw.WLAGPlVMjw;
import android.view.ViewGroup;
import java.util.HashMap;
import java.util.Map;
import net.one97.storefront.R;
import net.one97.storefront.databinding.ItemCarouselBs1Binding;
import net.one97.storefront.databinding.ItemDefaultBinding;
import net.one97.storefront.databinding.ItemPortrait3xnBinding;
import net.one97.storefront.databinding.ItemSmartIconButton2xnBinding;
import net.one97.storefront.databinding.ItemSmartIconButtonBinding;
import net.one97.storefront.databinding.LytBannerItemBinding;
import net.one97.storefront.databinding.SfItemSmartIconButton3xnBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.view.viewholder.BannerItemVH;
import net.one97.storefront.view.viewholder.DefaultViewHolder;
import net.one97.storefront.view.viewholder.IconTab3XNItemVH;
import net.one97.storefront.view.viewholder.ItemCarouselBs1VH;
import net.one97.storefront.view.viewholder.ItemGridPortrait3xnVH;
import net.one97.storefront.view.viewholder.SF2X2ItemVH;
import net.one97.storefront.view.viewholder.SF2X2Root;
import net.one97.storefront.view.viewholder.SFItemRVViewHolder;
import net.one97.storefront.view.viewholder.SmartIconButton2XNItemVH;
import net.one97.storefront.view.viewholder.SmartIconButtonItemVH;
import net.one97.storefront.widgets.callback.CustomAction;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
@ExcludeFromJacocoGeneratedReport
public class ItemViewHolderFactory {
    public static final String ITEM_VIEW_TYPE_BG_SMART_4XN = "bg_smart_4xn";
    public static final String ITEM_VIEW_TYPE_ICON = "icon";
    public static final String ITEM_VIEW_TYPE_OTP_RECCO = "otp_recco";
    public static final String ITEM_VIEW_TYPE_RECO = "recco";
    public static final Map<String, Integer> VIEW_TYPE_CHILD_HOLDER_MAP;

    static {
        HashMap map = new HashMap();
        map.put("carousel-1", Integer.valueOf(R.layout.item_carousel_one));
        int i10 = R.layout.carousel_1_3;
        map.put(ViewHolderFactory.DYNAMIC_BANNER_WIDGET, Integer.valueOf(i10));
        map.put(ViewHolderFactory.ADS_DYNAMIC_BANNER_WIDGET, Integer.valueOf(R.layout.ads_carousel_1_3));
        map.put("carousel-2", Integer.valueOf(R.layout.item_carosel_two));
        map.put(ViewHolderFactory.TYPE_CAROUSEL_4, Integer.valueOf(R.layout.item_carousel_four));
        map.put(ViewHolderFactory.TYPE_CAROUSEL_TICKER, Integer.valueOf(R.layout.item_carousel_four_ticker));
        map.put(ViewHolderFactory.TYPE_CAROUSEL_BS1, Integer.valueOf(R.layout.item_carousel_bs1));
        map.put(ViewHolderFactory.TYPE_CAROUSEL_BS1_LOW_DIMENTION_IAMGE, Integer.valueOf(R.layout.item_carousel_bs1_low_dimensions_image_class));
        map.put(ViewHolderFactory.TYPE_SMART_ICON_LIST, Integer.valueOf(R.layout.item_smart_icon_list));
        map.put(ViewHolderFactory.TYPE_SMART_ICON_GRID, Integer.valueOf(R.layout.item_smart_icon_grid));
        map.put(ViewHolderFactory.TYPE_C1_SQUARE_BANNER, Integer.valueOf(R.layout.item_square_banner));
        int i11 = R.layout.item_banner_3xn;
        map.put(ViewHolderFactory.TYPE_BANNER_2XN, Integer.valueOf(i11));
        map.put(ViewHolderFactory.TYPE_BANNER_3XN, Integer.valueOf(i11));
        map.put(ViewHolderFactory.LAYOUT_SMART_ICON_HEADER, Integer.valueOf(R.layout.item_smart_icon_header));
        map.put(ViewHolderFactory.LAYOUT_SMART_ICON_BUTTON, Integer.valueOf(R.layout.item_smart_icon_button));
        map.put(ViewHolderFactory.TYPE_LIST_SMALL_TI, Integer.valueOf(R.layout.sf_item_ti));
        map.put(ViewHolderFactory.TYPE_CAROUSEL_RECO_LARGE_IMAGE, Integer.valueOf(R.layout.item_recommendation_banner_large_image));
        map.put(ViewHolderFactory.TYPE_BANNER_3XN_HOME, Integer.valueOf(R.layout.item_banner_3xn_home));
        int i12 = R.layout.item_portrait_3xn;
        map.put(ViewHolderFactory.TYPE_PORTRAIT_3XN, Integer.valueOf(i12));
        map.put(ViewHolderFactory.TYPE_GRID_PORTRAIT_3XN, Integer.valueOf(i12));
        map.put(ViewHolderFactory.TYPE_CAROUSEL_ICON_4X, Integer.valueOf(R.layout.item_reco_smart_remainder));
        map.put(ViewHolderFactory.TYPE_SCROLL_REMINDER, Integer.valueOf(R.layout.reco_scroll_reminder));
        map.put(ViewHolderFactory.LAYOUT_SMART_ICON_BUTTON_2XN, Integer.valueOf(R.layout.item_smart_icon_button_2xn));
        map.put(ViewHolderFactory.LAYOUT_2X2, Integer.valueOf(R.layout.item_2x2));
        map.put(ViewHolderFactory.TYPE_BUTTON_3XN, Integer.valueOf(R.layout.item_button_3xn));
        map.put(ViewHolderFactory.LAYOUT_1X3, Integer.valueOf(R.layout.item_1x3));
        map.put(ViewHolderFactory.TYPE_CAROUSEL_TOI, Integer.valueOf(R.layout.sfs_item_carousel_toi));
        map.put(ViewHolderFactory.TYPE_TEXT_HEADER, Integer.valueOf(R.layout.text_header));
        map.put(ViewHolderFactory.TYPE_SQUARE_CARD_CAROUSEL, Integer.valueOf(R.layout.item_square_card_carousel));
        map.put(ViewHolderFactory.TYPE_TRAVEL_WIDGET, Integer.valueOf(R.layout.lyt_travel_widget_item));
        map.put(ViewHolderFactory.TYPE_H1_BANNER, Integer.valueOf(R.layout.item_h1_banner));
        int i13 = R.layout.lyt_banner_item;
        map.put(ViewHolderFactory.TYPE_H1_BANNER_HOME_BANNER, Integer.valueOf(i13));
        map.put(ViewHolderFactory.TYPE_H1_BANNER_FULL_WIDTH_CLASS, Integer.valueOf(i13));
        map.put(ViewHolderFactory.TYPE_H1_FULL_BANNER, Integer.valueOf(R.layout.item_h1_banner_scroll));
        map.put(ViewHolderFactory.TYPE_H1_FULL_BANNER_FULL_WIDTH_CLASS, Integer.valueOf(i13));
        map.put(ViewHolderFactory.TYPE_H1_FULL_BANNER_HOME_BANNER, Integer.valueOf(i13));
        map.put(ViewHolderFactory.TYPE_BANNER_3, Integer.valueOf(i13));
        map.put(ViewHolderFactory.TYPE_BANNER_3_FULL_WIDTH, Integer.valueOf(i13));
        map.put(ViewHolderFactory.TYPE_BANNER_2, Integer.valueOf(i13));
        map.put(ViewHolderFactory.TYPE_BANNER_2_FULL_WIDTH, Integer.valueOf(i13));
        map.put("thin-banner", Integer.valueOf(i13));
        map.put(ViewHolderFactory.TYPE_HOME_THIN_BANNER, Integer.valueOf(i13));
        map.put(ViewHolderFactory.TYPE_THIN_SMALL_BANNER, Integer.valueOf(R.layout.lyt_thin_banner_small));
        int i14 = R.layout.item_reco_smart_remainder_v2;
        map.put(SFConstants.RECCO_TYPE, Integer.valueOf(i14));
        map.put("otp_recco", Integer.valueOf(i14));
        map.put(ITEM_VIEW_TYPE_ICON, Integer.valueOf(R.layout.item_icon_smart_remainder));
        map.put(ViewHolderFactory.TYPE_LANDSCAPE_CARD_CAROUSEL, Integer.valueOf(R.layout.item_landscape_carousel));
        map.put(ViewHolderFactory.TYPE_PORTRAIT_CARD_CAROUSEL, Integer.valueOf(R.layout.item_portrait_carousel));
        map.put(ViewHolderFactory.TYPE_LINE_LINK_DISPLAY, Integer.valueOf(R.layout.layout_line_link_display_item));
        map.put(ViewHolderFactory.TYPE_LIST_BIG, Integer.valueOf(R.layout.item_list_big));
        map.put(ViewHolderFactory.TYPE_ICON_TAB_3XN, Integer.valueOf(R.layout.sf_item_smart_icon_button_3xn));
        map.put("smart-icon-scroll-ticker", Integer.valueOf(R.layout.item_pill));
        int i15 = R.layout.sf_error_layout;
        map.put(ViewHolderFactory.CUSTOM_ERROR_WIDGET, Integer.valueOf(i15));
        map.put(ViewHolderFactory.CUSTOM_ERROR_WIDGET_POJO, Integer.valueOf(i15));
        int i16 = R.layout.item_smart_grp_grid;
        map.put(ViewHolderFactory.LAYOUT_SMART_ICON_GROUP_GRID_4XN, Integer.valueOf(i16));
        map.put(ViewHolderFactory.LAYOUT_SMART_ICON_GROUP_GRID, Integer.valueOf(i16));
        map.put(ViewHolderFactory.TYPE_SMART_ICON_INPUT_4XN, Integer.valueOf(i16));
        map.put(ViewHolderFactory.OFFER_CARD_CAROUSEL, Integer.valueOf(R.layout.cb_item_claim_offers));
        map.put(ViewHolderFactory.CASHBACK_CARD_CAROUSEL, Integer.valueOf(R.layout.cb_item_redeem_offers));
        map.put(ViewHolderFactory.TYPE_REFERRAL_CONTACT_WIDGET, Integer.valueOf(R.layout.sf_referral_contact_item));
        map.put(ViewHolderFactory.SMART_CARD_CAROUSEL, Integer.valueOf(R.layout.item_smart_card_carousel));
        map.put(ViewHolderFactory.CASHBACK_ACTIVE_OFFER, Integer.valueOf(R.layout.cb_item_active_offer));
        map.put(ViewHolderFactory.TYPE_URGENT_COMMS, Integer.valueOf(R.layout.urgent_comms_items));
        map.put(ViewHolderFactory.CAROUSEL_PORTRAIT_SMALL, Integer.valueOf(R.layout.carousel_portrait_small_item));
        map.put("banner-curtain", Integer.valueOf(i10));
        map.put(ViewHolderFactory.TYPE_SMART_STATUS_4XN, Integer.valueOf(R.layout.item_smart_status_4xn));
        VIEW_TYPE_CHILD_HOLDER_MAP = map;
    }

    public static SFItemRVViewHolder getSFItemRVViewHolder(ViewGroup viewGroup, String str, IGAHandlerListener iGAHandlerListener, CustomAction customAction, String str2) {
        return getSFItemRVViewHolder(viewGroup, str, iGAHandlerListener, customAction, str2, null);
    }

    public static SFItemRVViewHolder getSFItemRVViewHolder(ViewGroup viewGroup, String str, IGAHandlerListener iGAHandlerListener, CustomAction customAction, String str2, androidx.databinding.VI3TfJlk vI3TfJlk) {
        return getSFItemRVViewHolder(viewGroup, str, iGAHandlerListener, customAction, str2, vI3TfJlk, -1);
    }

    public static SFItemRVViewHolder getSFItemRVViewHolder(ViewGroup viewGroup, String str, IGAHandlerListener iGAHandlerListener, CustomAction customAction, String str2, androidx.databinding.VI3TfJlk vI3TfJlk, int i10) {
        Map<String, Integer> map = VIEW_TYPE_CHILD_HOLDER_MAP;
        if (map != null && map.containsKey(str)) {
            if (ViewHolderFactory.LAYOUT_SMART_ICON_BUTTON.equalsIgnoreCase(str)) {
                return new SmartIconButtonItemVH((ItemSmartIconButtonBinding) DataBindingUtils.getViewBinding(viewGroup, map.get(str).intValue()), iGAHandlerListener, customAction);
            }
            if (ViewHolderFactory.LAYOUT_SMART_ICON_BUTTON_2XN.equalsIgnoreCase(str)) {
                return new SmartIconButton2XNItemVH((ItemSmartIconButton2xnBinding) DataBindingUtils.getViewBinding(viewGroup, map.get(str).intValue()), iGAHandlerListener, customAction);
            }
            if (ViewHolderFactory.LAYOUT_2X2.equalsIgnoreCase(str)) {
                return new SF2X2ItemVH(DataBindingUtils.getViewBinding(viewGroup, SF2X2Root.get2x2ItemLayoutRes(SFUtils.getStorefrontUIType(customAction))), iGAHandlerListener, customAction);
            }
            if (ViewHolderFactory.TYPE_ICON_TAB_3XN.equalsIgnoreCase(str)) {
                return new IconTab3XNItemVH((SfItemSmartIconButton3xnBinding) DataBindingUtils.getViewBinding(viewGroup, map.get(str).intValue()), iGAHandlerListener, customAction);
            }
            if (ViewHolderFactory.TYPE_H1_BANNER.equalsIgnoreCase(str)) {
                if (ViewHolderFactory.CLASS_FULL_WIDTH_IMAGE.equalsIgnoreCase(str2)) {
                    str = ViewHolderFactory.TYPE_H1_BANNER_FULL_WIDTH_CLASS;
                } else if ("home".equalsIgnoreCase(str2)) {
                    str = ViewHolderFactory.TYPE_H1_BANNER_HOME_BANNER;
                }
            } else if (ViewHolderFactory.TYPE_H1_FULL_BANNER.equalsIgnoreCase(str)) {
                if (ViewHolderFactory.CLASS_FULL_WIDTH_IMAGE.equalsIgnoreCase(str2)) {
                    str = ViewHolderFactory.TYPE_H1_FULL_BANNER_FULL_WIDTH_CLASS;
                } else if ("home".equalsIgnoreCase(str2)) {
                    str = ViewHolderFactory.TYPE_H1_FULL_BANNER_HOME_BANNER;
                }
            } else if (ViewHolderFactory.TYPE_BANNER_3.equalsIgnoreCase(str)) {
                if (ViewHolderFactory.CLASS_FULL_WIDTH_IMAGE.equalsIgnoreCase(str2)) {
                    str = ViewHolderFactory.TYPE_BANNER_3_FULL_WIDTH;
                } else {
                    return new BannerItemVH((LytBannerItemBinding) DataBindingUtils.getViewBinding(viewGroup, map.get(str).intValue()), iGAHandlerListener, customAction, i10);
                }
            } else if (ViewHolderFactory.TYPE_BANNER_2.equalsIgnoreCase(str) && ViewHolderFactory.CLASS_FULL_WIDTH_IMAGE.equalsIgnoreCase(str2)) {
                str = WLAGPlVMjw.awDFv;
            } else if (!ViewHolderFactory.TYPE_GRID_PORTRAIT_3XN.equalsIgnoreCase(str) && !ViewHolderFactory.TYPE_PORTRAIT_3XN.equalsIgnoreCase(str)) {
                if (ViewHolderFactory.TYPE_CAROUSEL_BS1.equalsIgnoreCase(str)) {
                    return new ItemCarouselBs1VH((ItemCarouselBs1Binding) DataBindingUtils.getViewBinding(viewGroup, map.get(str).intValue()), iGAHandlerListener, customAction);
                }
                if (ViewHolderFactory.TYPE_LANDSCAPE_CARD_CAROUSEL.equalsIgnoreCase(str)) {
                    if (SFUtils.getStorefrontUIType(customAction).equals("v2")) {
                        return new SFItemRVViewHolder(DataBindingUtils.getViewBinding(viewGroup, R.layout.item_landscape_carousel_v2), iGAHandlerListener, customAction);
                    }
                } else {
                    if (ViewHolderFactory.TYPE_BANNER_2.equalsIgnoreCase(str)) {
                        return new BannerItemVH((LytBannerItemBinding) DataBindingUtils.getViewBinding(viewGroup, map.get(str).intValue()), iGAHandlerListener, customAction, i10);
                    }
                    if ("banner-curtain".equalsIgnoreCase(str) && "home".equalsIgnoreCase(str2)) {
                        str = ViewHolderFactory.TYPE_BANNER_CURTAIN_HOME_CLASS;
                    }
                }
            } else {
                return new ItemGridPortrait3xnVH((ItemPortrait3xnBinding) DataBindingUtils.getViewBinding(viewGroup, map.get(str).intValue()), iGAHandlerListener, customAction);
            }
            SFItemRVViewHolder sFItemRVViewHolder = new SFItemRVViewHolder(DataBindingUtils.getViewBinding(viewGroup, map.get(str).intValue()), iGAHandlerListener, customAction);
            if (HomeRevampV3.bannerNxnLayoutSpec(str) != null) {
                sFItemRVViewHolder.setWidgetType(str);
            }
            return sFItemRVViewHolder;
        }
        return new DefaultViewHolder((ItemDefaultBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.item_default), iGAHandlerListener, customAction);
    }

    @Deprecated
    public static SFItemRVViewHolder getSFItemRVViewHolder(ViewGroup viewGroup, String str, IGAHandlerListener iGAHandlerListener) {
        return getSFItemRVViewHolder(viewGroup, str, iGAHandlerListener, null, "");
    }
}
