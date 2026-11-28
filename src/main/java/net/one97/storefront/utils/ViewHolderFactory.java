package net.one97.storefront.utils;

import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentManager;
import java.util.HashMap;
import java.util.Map;
import net.one97.storefront.R;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.databinding.AdsCarousel13Binding;
import net.one97.storefront.databinding.BannerFestiveBinding;
import net.one97.storefront.databinding.CarouselPortraitSmallLayoutBinding;
import net.one97.storefront.databinding.CbActiveOffersVhBinding;
import net.one97.storefront.databinding.CbParentClaimOffersBinding;
import net.one97.storefront.databinding.GenericOffersLayoutBinding;
import net.one97.storefront.databinding.Item2x2RootBinding;
import net.one97.storefront.databinding.ItemBorderCardRootRvBinding;
import net.one97.storefront.databinding.ItemBorderCardRootRvV1Binding;
import net.one97.storefront.databinding.ItemFullWidthRootRvSmallTiBinding;
import net.one97.storefront.databinding.ItemReco4xRvBinding;
import net.one97.storefront.databinding.ItemRvWithHeaderFooterBinding;
import net.one97.storefront.databinding.ItemSmartHeaderRootBinding;
import net.one97.storefront.databinding.ItemSmartIconButton2xnRootBinding;
import net.one97.storefront.databinding.ItemSmartStatusTiBinding;
import net.one97.storefront.databinding.Layout1x3Binding;
import net.one97.storefront.databinding.LayoutButton3xBinding;
import net.one97.storefront.databinding.LayoutButton3xnRvBinding;
import net.one97.storefront.databinding.LayoutComboVerticalBinding;
import net.one97.storefront.databinding.LayoutComposeBinding;
import net.one97.storefront.databinding.LayoutHorizontalListBinding;
import net.one97.storefront.databinding.LayoutSfH5WidgetBinding;
import net.one97.storefront.databinding.LayoutSmartCardCarouselBinding;
import net.one97.storefront.databinding.LayoutSquareCardCarouselBinding;
import net.one97.storefront.databinding.LayoutStackedBannerListBinding;
import net.one97.storefront.databinding.LayoutToggleButtonBinding;
import net.one97.storefront.databinding.LayoutWidgetWithSeparatorBinding;
import net.one97.storefront.databinding.LytButton2xBinding;
import net.one97.storefront.databinding.LytComboTableRootBinding;
import net.one97.storefront.databinding.LytInlineRatingBinding;
import net.one97.storefront.databinding.LytItemVideoPlayerBinding;
import net.one97.storefront.databinding.LytJourneyV2RootBinding;
import net.one97.storefront.databinding.LytLottieInlineBinding;
import net.one97.storefront.databinding.LytMarqueeBinding;
import net.one97.storefront.databinding.LytParentSmartStatus4xnBinding;
import net.one97.storefront.databinding.LytRootActionWidgetBinding;
import net.one97.storefront.databinding.LytRvBinding;
import net.one97.storefront.databinding.LytTabbed1Binding;
import net.one97.storefront.databinding.LytTravelWidgetBinding;
import net.one97.storefront.databinding.LytUrgentCommsBinding;
import net.one97.storefront.databinding.LytYoutubeVideoWidgetBinding;
import net.one97.storefront.databinding.OptimizeLytRootRvBinding;
import net.one97.storefront.databinding.ParentStandardRvBinding;
import net.one97.storefront.databinding.ParentThinBannerRvBinding;
import net.one97.storefront.databinding.SfErrorLayoutBinding;
import net.one97.storefront.databinding.SfReferralContactWidgetBinding;
import net.one97.storefront.databinding.SmartCard2xnRootV3Binding;
import net.one97.storefront.databinding.SmartCarouselCard2xnRootV1Binding;
import net.one97.storefront.databinding.SmartGrid2xnRootBinding;
import net.one97.storefront.databinding.SmartGroupGrid4xnRvBinding;
import net.one97.storefront.databinding.SmartGroupGrid4xnRvV2Binding;
import net.one97.storefront.databinding.SmartIconTickerNewBinding;
import net.one97.storefront.databinding.TextHeaderBinding;
import net.one97.storefront.listeners.IGAHandlerListener;
import net.one97.storefront.view.viewholder.ActionWidgetVH;
import net.one97.storefront.view.viewholder.ActiveOfferVH;
import net.one97.storefront.view.viewholder.AdsCarouselVH;
import net.one97.storefront.view.viewholder.BannerFestiveVH;
import net.one97.storefront.view.viewholder.BannerVHWithRV;
import net.one97.storefront.view.viewholder.BlueStripVH;
import net.one97.storefront.view.viewholder.Button2XVH;
import net.one97.storefront.view.viewholder.Button3XVH;
import net.one97.storefront.view.viewholder.Button3xnVH;
import net.one97.storefront.view.viewholder.CBOfferCardCarouselVH;
import net.one97.storefront.view.viewholder.CarouselBS3VH;
import net.one97.storefront.view.viewholder.CarouselPortraitSmallVH;
import net.one97.storefront.view.viewholder.CarouselRecoV2VH;
import net.one97.storefront.view.viewholder.ComboCarouselVHNew;
import net.one97.storefront.view.viewholder.ComboTableVH;
import net.one97.storefront.view.viewholder.ComboVerticalVH;
import net.one97.storefront.view.viewholder.ErrorVH;
import net.one97.storefront.view.viewholder.FlashSaleCarouselWidgetVH;
import net.one97.storefront.view.viewholder.GenericOfferViewHolder;
import net.one97.storefront.view.viewholder.HomeBanner3xnVHWithRV;
import net.one97.storefront.view.viewholder.HomePortraitVH;
import net.one97.storefront.view.viewholder.InfoBar2xVH;
import net.one97.storefront.view.viewholder.InfoTickerVH;
import net.one97.storefront.view.viewholder.InlineRatingVH;
import net.one97.storefront.view.viewholder.JourneyWidgetV2;
import net.one97.storefront.view.viewholder.LottieInlineVH;
import net.one97.storefront.view.viewholder.MultiLineCorouselWidgetVH;
import net.one97.storefront.view.viewholder.SF1X3Widget;
import net.one97.storefront.view.viewholder.SF2X2Root;
import net.one97.storefront.view.viewholder.SFBaseViewHolder;
import net.one97.storefront.view.viewholder.SFCTAListViewHolder;
import net.one97.storefront.view.viewholder.SFCarousel13;
import net.one97.storefront.view.viewholder.SFCraousalBS1LowDimensionImageListViewHolder;
import net.one97.storefront.view.viewholder.SFH5WidgetVH;
import net.one97.storefront.view.viewholder.SFIconTab3XN;
import net.one97.storefront.view.viewholder.SFItemVHWithRV;
import net.one97.storefront.view.viewholder.SFItemVHWithVP;
import net.one97.storefront.view.viewholder.SFItemVHWithoutRV;
import net.one97.storefront.view.viewholder.SFJourneyWidget;
import net.one97.storefront.view.viewholder.SFMarqueeVH;
import net.one97.storefront.view.viewholder.SFReferralContactWidgetVH;
import net.one97.storefront.view.viewholder.SFShortcutWidget;
import net.one97.storefront.view.viewholder.SFSmartIconButton;
import net.one97.storefront.view.viewholder.SFSmartIconButton2XN;
import net.one97.storefront.view.viewholder.SFSmartIconButtonV2;
import net.one97.storefront.view.viewholder.SFSmartIconHeader;
import net.one97.storefront.view.viewholder.SFSmartStatusTi;
import net.one97.storefront.view.viewholder.SFToggleButton;
import net.one97.storefront.view.viewholder.SFTravelWidgetVH;
import net.one97.storefront.view.viewholder.SFYouTubeVideoWidgetViewHolder;
import net.one97.storefront.view.viewholder.SfSquareCardCarouselWidget;
import net.one97.storefront.view.viewholder.SimpleCarouselVHWithIndicator;
import net.one97.storefront.view.viewholder.SimpleCarouselWidgetVH;
import net.one97.storefront.view.viewholder.SimpleCarouselWidgetVHV2;
import net.one97.storefront.view.viewholder.SmartCard2XNV3VH;
import net.one97.storefront.view.viewholder.SmartCardCarouselViewHolder;
import net.one97.storefront.view.viewholder.SmartCarouselCard2XNVHV1;
import net.one97.storefront.view.viewholder.SmartGrid2XNVH;
import net.one97.storefront.view.viewholder.SmartGroupGrid4XNVH;
import net.one97.storefront.view.viewholder.SmartGroupGrid4XNVHV2;
import net.one97.storefront.view.viewholder.SmartGroupGridScroll4xn;
import net.one97.storefront.view.viewholder.SmartGroupGridScroll4xnV2;
import net.one97.storefront.view.viewholder.SmartRemainderVH;
import net.one97.storefront.view.viewholder.SmartStatus4xnVH;
import net.one97.storefront.view.viewholder.StackedBannerListVH;
import net.one97.storefront.view.viewholder.StaticComboVH;
import net.one97.storefront.view.viewholder.StaticComboVHV2;
import net.one97.storefront.view.viewholder.Tabbed1VH;
import net.one97.storefront.view.viewholder.TextHeaderVH;
import net.one97.storefront.view.viewholder.UrgentCommsVH;
import net.one97.storefront.view.viewholder.VerticalListWidgetVH;
import net.one97.storefront.view.viewholder.VideoPlayerViewHolder;
import net.one97.storefront.widgets.callback.CustomAction;
import net.one97.storefront.widgets.callback.CustomActionHelper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@ExcludeFromJacocoGeneratedReport
public class ViewHolderFactory {
    public static final String ADS_DYNAMIC_BANNER_WIDGET = "ads_dynamic_banner_widget";
    public static final String BANNER_FESTIVE = "banner-festive-3_0";
    public static final int BANNER_HOCKEY_CURVE = 1348;
    public static final int BANNER_PROGRAMMATIC_ADS = 1349;
    public static final int BANNER_TIMER = 1347;
    public static final String CAROUSEL_PORTRAIT_SMALL = "carousel-portrait-small";
    public static final int CAROUSEL_VIDEO_ITEM = 1350;
    public static final String CASHBACK_ACTIVE_OFFER = "cashback-active-offers";
    public static final String CASHBACK_CARD_CAROUSEL = "cashback-card-carousel";
    public static final String CLASS_FULL_WIDTH_IMAGE = "full-width-image";
    public static final String CLASS_HOME = "home";
    public static final String CLASS_LARGE_ICON = "large-icon";
    public static final String CLASS_LOW_DIMENSION_IMAGE = "low-dimension-image";
    public static final String CLASS_SEARCH_TIPS = "search_tips";
    public static final String CUSTOM_ERROR_WIDGET = "custom_error_widget";
    public static final String CUSTOM_ERROR_WIDGET_POJO = "custom_error_widget_pojo";
    public static final int CUSTOM_WIDGET_POJO = -2501;
    public static final int CUSTOM_WIDGET_TYPE = -2500;
    public static final String DYNAMIC_BANNER_WIDGET = "dynamic_banner_widget";
    private static final Map<String, Integer> GRID_VIEW_TYPE_MAP;
    public static final int IGNORE_WIDGET_INDEX = -1;
    public static final String JOURNEY_WIDGET = "journey-widget";
    public static final String LARGE = "large";
    public static final String LAYOUT_1X3 = "widget-1x3";
    public static final String LAYOUT_2X2 = "2x2-widget";
    public static final String LAYOUT_CAROUSEL_3 = "carousel-3";
    public static final String LAYOUT_RECENTS = "recents-list";
    public static final String LAYOUT_SMART_CARD_4XN = "smart-card-4xn";
    public static final String LAYOUT_SMART_ICON_BUTTON = "smart-icon-button";
    public static final String LAYOUT_SMART_ICON_BUTTON_2XN = "smart-icon-button-2xn";
    public static final String LAYOUT_SMART_ICON_BUTTON_V2 = "smart-icon-button-v2";
    public static final String LAYOUT_SMART_ICON_GROUP_GRID = "smart-icon-group-grid";
    public static final String LAYOUT_SMART_ICON_GROUP_GRID_4XN = "smart-icon-grid-4xn";
    public static final String LAYOUT_SMART_ICON_GROUP_GRID_4XN_NO_BORDER = "smart-icon-grid-4xn-no-border";
    public static final String LAYOUT_SMART_ICON_GROUP_GRID_NO_BORDER = "smart-icon-group-grid-no-border";
    public static final String LAYOUT_SMART_ICON_GROUP_GRI_2_0 = "smart-icon-group-grid_2.0";
    public static final String LAYOUT_SMART_ICON_HEADER = "smart-icon-header";
    public static final String OFFER_CARD_CAROUSEL = "offer-card-carousel";
    public static final String SMART_CARD_CAROUSEL = "smart-card-carousel";
    public static final String SMART_ICON_TICKER = "smart-icon-ticker";
    public static final String SMART_REMINDER_ICON = "smart-reminder-icon";
    public static final String SMART_SCROLL_TICKER = "smart-icon-scroll-ticker";
    public static final String THIN_SMALL_V2 = "thin-small-v2";
    public static final String TYPE_ACTON_WIDGET = "action_widget";
    public static final String TYPE_BANNER_2 = "banner-2_0";
    public static final String TYPE_BANNER_2XN = "banner-2xn";
    public static final String TYPE_BANNER_2_FULL_WIDTH = "banner-2_0_full_width";
    public static final String TYPE_BANNER_3 = "banner-3_0";
    public static final String TYPE_BANNER_3XN = "banner-3xn";
    public static final String TYPE_BANNER_3XN_HOME = "banner_3xn_home";
    public static final String TYPE_BANNER_3_FULL_WIDTH = "banner-3_0_full_width";
    public static final String TYPE_BANNER_CURTAIN = "banner-curtain";
    public static final String TYPE_BANNER_CURTAIN_HOME_CLASS = "banner-curtain-home";
    public static final String TYPE_BLUE_STRIP = "sell_partner_contact_icons";
    public static final String TYPE_BUTTON_2X = "button-2x";
    public static final String TYPE_BUTTON_3X = "button-3x";
    public static final String TYPE_BUTTON_3XN = "button-3xn";
    public static final String TYPE_C1_SQUARE_BANNER = "c1-square-banner";
    public static final String TYPE_CARD_2XN_SUBVIEW = "card-2xn";
    public static final String TYPE_CAROUSEL_1 = "carousel-1";
    public static final String TYPE_CAROUSEL_2 = "carousel-2";
    public static final String TYPE_CAROUSEL_4 = "carousel-4";
    public static final String TYPE_CAROUSEL_BS1 = "carousel-bs1";
    public static final String TYPE_CAROUSEL_BS1_LOW_DIMENTION_IAMGE = "carousel-bs1-home";
    public static final String TYPE_CAROUSEL_BS3 = "carousel-bs3";
    public static final String TYPE_CAROUSEL_ICON_4X = "smart-reminder";
    public static final String TYPE_CAROUSEL_LOCKED_CARD = "carousel-locked-cards";
    public static final String TYPE_CAROUSEL_RECO_LARGE_IMAGE = "carousel-reco-large-image";
    public static final String TYPE_CAROUSEL_SCRATCH_CARD = "carousel-scratch-card";
    public static final String TYPE_CAROUSEL_TICKER = "carousel-ticker";
    public static final String TYPE_CAROUSEL_TOI = "carousel-toi";
    public static final String TYPE_CASHBACK_OFFER_WIDGET = "cashback_offer_widget";
    private static final String TYPE_COLLECTIONS = "collections";
    public static final String TYPE_COMBO_2X1 = "combo-2x1";
    public static final String TYPE_COMBO_CAROUSEL = "combo-carousel";
    public static final String TYPE_COMBO_CAROUSEL_NX2 = "combo-grid-nx2";
    public static final String TYPE_COMBO_CAROUSEL_NX2_BUTTON = "combo-button";
    public static final String TYPE_COMBO_CAROUSEL_NX2_PORTRAIT = "combo-portrait";
    public static final String TYPE_COMBO_CAROUSEL_NX2_RECT = "combo-rectangle-1";
    public static final String TYPE_COMBO_CAROUSEL_NX2_RECT_V2 = "combo-rectangle-v2";
    public static final String TYPE_COMBO_CAROUSEL_SQUARE = "combo-square";
    public static final String TYPE_COMBO_CAROUSEL_WITH_FOOTER = "combo-carousel-footer";
    public static final String TYPE_COMBO_GRID_NX2_STATIC = "grid-nx2-static";
    public static final String TYPE_COMBO_RECTANGLE_STATIC = "combo-rectangle-1-static";
    public static final String TYPE_COMBO_RECTANGLE_V2_STATIC = "combo-rectangle-v2-static";
    public static final String TYPE_COMBO_REMINDER = "combo-reminder";
    public static final String TYPE_COMBO_STATIC = "combo-static";
    public static final String TYPE_COMBO_STATIC_V2 = "combo-static-v2";
    public static final String TYPE_COMBO_TABLE = "combo-table";
    public static final String TYPE_COMBO_TABLE_LIST_TI = "combo-list-ti";
    public static final String TYPE_COMBO_THIN_BANNER = "combo-thin-banner";
    public static final String TYPE_COMBO_VERTICAL = "combo-vertical";
    public static final String TYPE_CUSTOM = "custom";
    private static final String TYPE_DEALS_GRID = "dealsgrid";
    private static final String TYPE_FOOD_LIST = "foodlist";
    private static final String TYPE_FOOD_LIST_WITH_DESCRIPTION = "foodlistwithdescription";
    private static final String TYPE_FREE_DEALS_GRID = "freedealsgrid";
    private static final String TYPE_GRID = "grid";
    private static final String TYPE_GRID_DL = "griddl";
    public static final String TYPE_GRID_PORTRAIT_3XN = "grid-portrait-3xn";
    private static final String TYPE_GRID_SL = "gridsl";
    public static final String TYPE_H1_BANNER = "h1-banner";
    public static final String TYPE_H1_BANNER_FULL_WIDTH_CLASS = "h1-banner-full-width-image";
    public static final String TYPE_H1_BANNER_HOME_BANNER = "h1-banner-home";
    public static final String TYPE_H1_FULL_BANNER = "h1-full-banner";
    public static final String TYPE_H1_FULL_BANNER_FULL_WIDTH_CLASS = "h1-full-banner-full-width-image";
    public static final String TYPE_H1_FULL_BANNER_HOME_BANNER = "h1-full-banner-home";
    public static final String TYPE_HOME_THIN_BANNER = "thin-banner-home";
    public static final String TYPE_ICON_TAB_3XN = "icon_tab_3xn";
    public static final String TYPE_IGNORE_WIDGET = "ignore_widget";
    public static final String TYPE_INFO_BAR_2X = "info-bar-2x";
    public static final String TYPE_INFO_TICKER = "info-ticker";
    public static final String TYPE_INLINE_RATING = "inline-rating";
    public static final String TYPE_ITEM_TABBED = "tabbed-1";
    public static final String TYPE_JOURNEY_WIDGET_V2 = "journey-widget-v2";
    public static final String TYPE_LANDSCAPE_CARD_CAROUSEL = "landscape-card-carousel";
    private static final String TYPE_LARGE_GRID_DL = "largegriddl";
    private static final String TYPE_LARGE_GRID_SL = "largegridsl";
    private static final String TYPE_LARGE_LIST_DL = "largelistdl";
    private static final String TYPE_LARGE_LIST_SL = "largelistsl";
    public static final String TYPE_LINE_LINK_DISPLAY = "line-link-display";
    private static final String TYPE_LIST = "list";
    public static final String TYPE_LIST_BIG = "list-big";
    private static final String TYPE_LIST_DL = "listdl";
    public static final String TYPE_LIST_FMCG = "listfmcg";
    private static final String TYPE_LIST_SL = "listsl";
    public static final String TYPE_LIST_SMALL_TI = "list-small-ti";
    public static final String TYPE_MARQUEE_STRIP = "marquee";
    public static final String TYPE_NATIVE_VIDEO_INLINE = "native-video-inline";
    public static final String TYPE_P4B_ANNOUNCEMENT = "p4b-announcement";
    public static final String TYPE_P4B_BANNER = "p4b-cashback-banner";
    public static final String TYPE_P4B_HOMETABS = "p4b-hometabs";
    public static final String TYPE_P4B_QR = "p4b-qr";
    public static final String TYPE_PORTRAIT_3XN = "portrait-3xn";
    public static final String TYPE_PORTRAIT_CARD_CAROUSEL = "portrait-card-carousel";
    public static final String TYPE_PROMO_OFFERS = "promo-offers";
    public static final String TYPE_RECO_RECHARGE = "carousel-reco-v2";
    public static final String TYPE_REFERRAL_CONTACT_WIDGET = "referral-contact-widget";
    public static final String TYPE_SCROLL_REMINDER = "scroll-reminder";
    public static final String TYPE_SEARCH_WIDGET = "search-bar";
    public static final String TYPE_SF_H5_WIDGET = "sf-h5-widget";
    public static final String TYPE_SHORTCUT_WIDGET = "shortcut-widget";
    public static final String TYPE_SMART_CARD_2XN = "smart-card-2xn";
    public static final String TYPE_SMART_CAROUSEL_CARD_2XN = "smart-carousel-card-2xn";
    public static final String TYPE_SMART_GRID_2XN = "smart-grid-2xn";
    public static final String TYPE_SMART_ICON_GRID = "smart-icon-grid";
    public static final String TYPE_SMART_ICON_INPUT_4XN = "smart-icon-input-4xn";
    public static final String TYPE_SMART_ICON_LIST = "smart-icon-list";
    public static final String TYPE_SMART_ICON_SCROLL_4XN = "smart-icon-scroll-4xn";
    public static final String TYPE_SMART_ICON_SCROLL_4XN_V2 = "smart-icon-scroll-4xn-v2";
    public static final String TYPE_SMART_LOTTIE_INLINE = "smart-lottie-inline";
    public static final String TYPE_SMART_STATUS_4XN = "smart-status-4xn";
    public static final String TYPE_SMART_STATUS_TI = "smart-status-ti";
    public static final String TYPE_SQUARE_CARD_CAROUSEL = "square-card-carousel";
    public static final String TYPE_SUBVIEW_SMART_CARD_TI = "smart-card-ti";
    public static final String TYPE_SUBVIEW_SMART_STATUS_4XN = "smart-status-row";
    public static final String TYPE_TEXT_HEADER = "heading";
    public static final String TYPE_THIN_BANNER = "thin-banner";
    public static final String TYPE_THIN_SMALL_BANNER = "thin-small";
    public static final String TYPE_TOGGLE_BUTTON = "paytm_ultra_toggle_widget";
    public static final String TYPE_TRAVEL_WIDGET = "travel-tabbed-widget";
    public static final String TYPE_URGENT_COMMS = "urgent-comms";
    public static final String TYPE_YOUTUBE_VIDEO_WIDGET = "youtube-video";
    private static final Map<Integer, Integer> VIEW_TYPE_HOLDER_MAP;
    private static final Map<String, Integer> VIEW_TYPE_MAP;
    private static final Map<Integer, Integer> VIEW_TYPE_PARENT_MAP;

    static {
        HashMap map = new HashMap();
        map.put("carousel-1", 1);
        map.put(TYPE_H1_BANNER, 2);
        map.put("thin-banner", 3);
        map.put("carousel-2", 4);
        map.put(TYPE_CAROUSEL_4, 5);
        map.put(TYPE_CAROUSEL_BS1, 6);
        map.put(TYPE_COMBO_STATIC_V2, 7);
        map.put(TYPE_ICON_TAB_3XN, 8);
        map.put(TYPE_SMART_ICON_LIST, 9);
        map.put(TYPE_SMART_ICON_GRID, 10);
        map.put(TYPE_PROMO_OFFERS, 11);
        map.put(TYPE_INFO_BAR_2X, 12);
        map.put(TYPE_C1_SQUARE_BANNER, 13);
        map.put(TYPE_BANNER_2XN, 14);
        map.put(TYPE_BANNER_3XN, 15);
        map.put(TYPE_ITEM_TABBED, 16);
        map.put(TYPE_THIN_SMALL_BANNER, 17);
        map.put(TYPE_LIST_SMALL_TI, 18);
        map.put(TYPE_H1_BANNER_FULL_WIDTH_CLASS, 19);
        map.put(TYPE_H1_FULL_BANNER_FULL_WIDTH_CLASS, 20);
        map.put(LAYOUT_SMART_ICON_BUTTON, 21);
        map.put(LAYOUT_SMART_ICON_GROUP_GRID, 22);
        map.put(TYPE_CAROUSEL_BS1_LOW_DIMENTION_IAMGE, 23);
        map.put(TYPE_H1_BANNER_HOME_BANNER, 24);
        map.put(TYPE_H1_FULL_BANNER_HOME_BANNER, 25);
        map.put(TYPE_HOME_THIN_BANNER, 26);
        map.put(TYPE_BANNER_2, 27);
        map.put(TYPE_BANNER_3, 28);
        map.put(TYPE_BANNER_3XN_HOME, 29);
        map.put(TYPE_BLUE_STRIP, 30);
        map.put(TYPE_PORTRAIT_3XN, 31);
        map.put(TYPE_BANNER_2_FULL_WIDTH, 32);
        map.put(TYPE_BANNER_3_FULL_WIDTH, 33);
        map.put(LAYOUT_SMART_ICON_GROUP_GRID_4XN, 34);
        map.put(TYPE_CAROUSEL_ICON_4X, 35);
        map.put(LAYOUT_SMART_ICON_BUTTON_2XN, 37);
        map.put(DYNAMIC_BANNER_WIDGET, 38);
        map.put(TYPE_CAROUSEL_SCRATCH_CARD, 39);
        map.put(TYPE_CAROUSEL_LOCKED_CARD, 40);
        map.put(TYPE_CAROUSEL_TOI, 41);
        map.put(TYPE_P4B_ANNOUNCEMENT, 42);
        map.put(TYPE_P4B_QR, 43);
        map.put(TYPE_P4B_HOMETABS, 44);
        map.put(TYPE_RECO_RECHARGE, 45);
        map.put(TYPE_SEARCH_WIDGET, 46);
        map.put(LAYOUT_RECENTS, 47);
        map.put(LAYOUT_2X2, 48);
        map.put(TYPE_TEXT_HEADER, 49);
        map.put(TYPE_CASHBACK_OFFER_WIDGET, 50);
        map.put(TYPE_P4B_BANNER, 51);
        map.put("custom", 52);
        map.put(TYPE_LANDSCAPE_CARD_CAROUSEL, 53);
        map.put(TYPE_PORTRAIT_CARD_CAROUSEL, 54);
        map.put(LAYOUT_SMART_ICON_GROUP_GRID_4XN_NO_BORDER, 55);
        map.put(LAYOUT_SMART_ICON_GROUP_GRID_NO_BORDER, 56);
        map.put(TYPE_SMART_ICON_INPUT_4XN, 57);
        map.put(TYPE_SMART_ICON_SCROLL_4XN, 58);
        map.put(CUSTOM_ERROR_WIDGET, Integer.valueOf(CUSTOM_WIDGET_TYPE));
        map.put(CUSTOM_ERROR_WIDGET_POJO, -2501);
        map.put(TYPE_LINE_LINK_DISPLAY, 59);
        map.put(TYPE_NATIVE_VIDEO_INLINE, 60);
        map.put(TYPE_LIST_BIG, 61);
        map.put(TYPE_COMBO_CAROUSEL, 62);
        map.put("smart-icon-scroll-ticker", 63);
        map.put(LAYOUT_1X3, 64);
        map.put(JOURNEY_WIDGET, 65);
        map.put(TYPE_GRID_PORTRAIT_3XN, 66);
        map.put(ADS_DYNAMIC_BANNER_WIDGET, 67);
        map.put(TYPE_SMART_ICON_SCROLL_4XN_V2, 68);
        map.put(TYPE_COMBO_STATIC, 69);
        map.put(TYPE_BUTTON_3XN, 70);
        map.put(TYPE_SHORTCUT_WIDGET, 71);
        map.put(LAYOUT_SMART_ICON_BUTTON_V2, 72);
        map.put(OFFER_CARD_CAROUSEL, 73);
        map.put(CASHBACK_CARD_CAROUSEL, 74);
        map.put(TYPE_SQUARE_CARD_CAROUSEL, 75);
        map.put(TYPE_COMBO_TABLE, 76);
        map.put(THIN_SMALL_V2, 77);
        map.put(TYPE_H1_FULL_BANNER, 78);
        map.put(TYPE_COMBO_CAROUSEL_WITH_FOOTER, 79);
        map.put(TYPE_REFERRAL_CONTACT_WIDGET, 80);
        map.put(TYPE_TOGGLE_BUTTON, 81);
        map.put(SMART_CARD_CAROUSEL, 82);
        map.put(TYPE_COMBO_VERTICAL, 83);
        map.put(TYPE_BUTTON_2X, 84);
        map.put(TYPE_CAROUSEL_BS3, 85);
        map.put(TYPE_BUTTON_3X, 86);
        map.put(LAYOUT_SMART_CARD_4XN, 87);
        map.put(TYPE_INFO_TICKER, 88);
        map.put(CASHBACK_ACTIVE_OFFER, 89);
        map.put(TYPE_URGENT_COMMS, 90);
        map.put(BANNER_FESTIVE, 91);
        map.put(CAROUSEL_PORTRAIT_SMALL, 92);
        map.put(TYPE_CAROUSEL_TICKER, 93);
        map.put(TYPE_JOURNEY_WIDGET_V2, 94);
        map.put(TYPE_SMART_STATUS_4XN, 95);
        map.put(TYPE_SUBVIEW_SMART_STATUS_4XN, 96);
        map.put("banner-curtain", 98);
        map.put(TYPE_TRAVEL_WIDGET, 99);
        map.put(TYPE_ACTON_WIDGET, 100);
        map.put(TYPE_SCROLL_REMINDER, 101);
        map.put(TYPE_SMART_CARD_2XN, 102);
        map.put(TYPE_SMART_STATUS_TI, 103);
        map.put(TYPE_YOUTUBE_VIDEO_WIDGET, 104);
        map.put(TYPE_MARQUEE_STRIP, 105);
        map.put(TYPE_BANNER_CURTAIN_HOME_CLASS, 106);
        map.put(TYPE_SF_H5_WIDGET, 107);
        map.put(TYPE_SMART_GRID_2XN, 108);
        map.put(TYPE_SMART_CAROUSEL_CARD_2XN, 109);
        map.put(TYPE_SMART_LOTTIE_INLINE, 110);
        map.put(TYPE_INLINE_RATING, 111);
        VIEW_TYPE_MAP = map;
        HashMap map2 = new HashMap();
        map2.put((Integer) map.get(TYPE_ITEM_TABBED), Integer.valueOf(R.layout.lyt_tabbed1));
        map2.put((Integer) map.get(TYPE_SEARCH_WIDGET), Integer.valueOf(R.layout.item_search_widget));
        VIEW_TYPE_HOLDER_MAP = map2;
        VIEW_TYPE_PARENT_MAP = new HashMap<Integer, Integer>() { // from class: net.one97.storefront.utils.ViewHolderFactory.1
            {
                Integer num = (Integer) ViewHolderFactory.VIEW_TYPE_MAP.get(ViewHolderFactory.LAYOUT_SMART_ICON_GROUP_GRID_4XN);
                int i10 = R.layout.smart_group_grid_4xn_rv;
                put(num, Integer.valueOf(i10));
                put((Integer) ViewHolderFactory.VIEW_TYPE_MAP.get(ViewHolderFactory.TYPE_SMART_ICON_SCROLL_4XN_V2), Integer.valueOf(R.layout.smart_group_grid_4xn_rv_v2));
                put((Integer) ViewHolderFactory.VIEW_TYPE_MAP.get(ViewHolderFactory.LAYOUT_SMART_ICON_GROUP_GRID), Integer.valueOf(i10));
                Integer num2 = (Integer) ViewHolderFactory.VIEW_TYPE_MAP.get(ViewHolderFactory.TYPE_BANNER_3);
                int i11 = R.layout.parent_standard_rv;
                put(num2, Integer.valueOf(i11));
                put((Integer) ViewHolderFactory.VIEW_TYPE_MAP.get(ViewHolderFactory.TYPE_BANNER_2), Integer.valueOf(i11));
                put((Integer) ViewHolderFactory.VIEW_TYPE_MAP.get(ViewHolderFactory.TYPE_LIST_SMALL_TI), Integer.valueOf(R.layout.item_full_width_root_rv_small_ti));
                put((Integer) ViewHolderFactory.VIEW_TYPE_MAP.get(ViewHolderFactory.TYPE_PORTRAIT_3XN), Integer.valueOf(R.layout.optimize_lyt_root_rv));
                put((Integer) ViewHolderFactory.VIEW_TYPE_MAP.get(ViewHolderFactory.TYPE_GRID_PORTRAIT_3XN), Integer.valueOf(R.layout.layout_widget_with_border));
                Integer num3 = (Integer) ViewHolderFactory.VIEW_TYPE_MAP.get(ViewHolderFactory.TYPE_CAROUSEL_4);
                int i12 = R.layout.item_border_card_root_rv_v1;
                put(num3, Integer.valueOf(i12));
                put((Integer) ViewHolderFactory.VIEW_TYPE_MAP.get(ViewHolderFactory.TYPE_CAROUSEL_TICKER), Integer.valueOf(i12));
                put((Integer) ViewHolderFactory.VIEW_TYPE_MAP.get(ViewHolderFactory.LAYOUT_2X2), Integer.valueOf(R.layout.item_2x2_root));
                put((Integer) ViewHolderFactory.VIEW_TYPE_MAP.get(ViewHolderFactory.TYPE_COMBO_CAROUSEL), Integer.valueOf(R.layout.item_border_card_root_rv));
                put((Integer) ViewHolderFactory.VIEW_TYPE_MAP.get(ViewHolderFactory.TYPE_CAROUSEL_BS1), Integer.valueOf(R.layout.layout_horizontal_list));
                put((Integer) ViewHolderFactory.VIEW_TYPE_MAP.get(ViewHolderFactory.LAYOUT_SMART_CARD_4XN), Integer.valueOf(i10));
                put((Integer) ViewHolderFactory.VIEW_TYPE_MAP.get(ViewHolderFactory.TYPE_SMART_CARD_2XN), Integer.valueOf(R.layout.smart_card_2xn_root_v3));
                put((Integer) ViewHolderFactory.VIEW_TYPE_MAP.get(ViewHolderFactory.TYPE_SMART_GRID_2XN), Integer.valueOf(R.layout.smart_grid_2xn_root));
                put((Integer) ViewHolderFactory.VIEW_TYPE_MAP.get(ViewHolderFactory.TYPE_SMART_STATUS_TI), Integer.valueOf(R.layout.item_smart_status_ti));
                put((Integer) ViewHolderFactory.VIEW_TYPE_MAP.get(ViewHolderFactory.TYPE_SMART_CAROUSEL_CARD_2XN), Integer.valueOf(R.layout.smart_carousel_card_2xn_root_v1));
            }
        };
        HashMap map3 = new HashMap();
        map3.put("grid", 2);
        map3.put(TYPE_LARGE_GRID_SL, 2);
        map3.put(TYPE_LARGE_GRID_DL, 2);
        map3.put(TYPE_GRID_SL, 2);
        map3.put(TYPE_GRID_DL, 2);
        map3.put("list", 1);
        map3.put(TYPE_LARGE_LIST_SL, 1);
        map3.put(TYPE_LARGE_LIST_DL, 1);
        map3.put(TYPE_LIST_SL, 1);
        map3.put(TYPE_LIST_DL, 1);
        map3.put(TYPE_LIST_FMCG, 1);
        map3.put(TYPE_COLLECTIONS, 1);
        map3.put(TYPE_FREE_DEALS_GRID, 5);
        map3.put(TYPE_DEALS_GRID, 4);
        map3.put(TYPE_FOOD_LIST_WITH_DESCRIPTION, 3);
        map3.put(TYPE_FOOD_LIST, 3);
        GRID_VIEW_TYPE_MAP = map3;
    }

    private ViewHolderFactory() {
    }

    public static SFBaseViewHolder createParentViewHolder(int i10, FragmentManager fragmentManager, IGAHandlerListener iGAHandlerListener, CustomAction customAction, androidx.databinding.VI3TfJlk vI3TfJlk, ViewGroup viewGroup) {
        return getViewHolder(viewGroup, i10, fragmentManager, iGAHandlerListener, customAction, vI3TfJlk);
    }

    public static int getCustomTypeIndex() {
        return parseViewType("custom");
    }

    public static int getGridSpan(String str) {
        if (TextUtils.isEmpty(str) || !GRID_VIEW_TYPE_MAP.containsKey(str.toLowerCase())) {
            return 2;
        }
        int gridViewType = getGridViewType(str);
        return (gridViewType == 1 || gridViewType == 3 || gridViewType == 4 || gridViewType == 5) ? 1 : 2;
    }

    public static int getGridViewType(String str) {
        if (TextUtils.isEmpty(str)) {
            return 2;
        }
        Map<String, Integer> map = GRID_VIEW_TYPE_MAP;
        if (map.containsKey(str.toLowerCase())) {
            return map.get(str.toLowerCase()).intValue();
        }
        return 2;
    }

    private static SFBaseViewHolder getSFItemVHWithRV(ViewGroup viewGroup, int i10, IGAHandlerListener iGAHandlerListener, CustomAction customAction, androidx.databinding.VI3TfJlk vI3TfJlk) {
        int i11;
        boolean z10;
        androidx.databinding.VI3TfJlk viewBinding = vI3TfJlk;
        HomeUtils.d("ViewHolderFactory getSFItemVHWithRV called", false);
        String storefrontUIType = (customAction == null || customAction.getIsfContainerDataProvider() == null || customAction.getIsfContainerDataProvider().getStorefrontUIType() == null) ? "v1" : customAction.getIsfContainerDataProvider().getStorefrontUIType();
        int i12 = 3;
        if (i10 == parseViewType(LAYOUT_SMART_ICON_GROUP_GRID_NO_BORDER)) {
            z10 = false;
            i11 = 3;
        } else {
            i11 = 4;
            z10 = true;
        }
        boolean z11 = z10;
        if (i10 == parseViewType(LAYOUT_SMART_ICON_GROUP_GRID)) {
            z10 = false;
            z11 = true;
        } else {
            i12 = i11;
        }
        if (i10 == parseViewType(LAYOUT_SMART_ICON_GROUP_GRID_4XN)) {
            z10 = false;
        }
        if (i10 == parseViewType(LAYOUT_SMART_ICON_GROUP_GRID_4XN_NO_BORDER)) {
            z10 = false;
            z11 = false;
        }
        if (!z10) {
            if ("v2".equalsIgnoreCase(storefrontUIType)) {
                if (!(viewBinding instanceof SmartGroupGrid4xnRvBinding)) {
                    viewBinding = DataBindingUtils.getViewBinding(viewGroup, getWidgetLayout(TYPE_SMART_ICON_SCROLL_4XN_V2));
                }
                return new SmartGroupGrid4XNVHV2(viewGroup, (SmartGroupGrid4xnRvV2Binding) viewBinding, iGAHandlerListener, customAction, i12, z11);
            }
            int i13 = i12;
            boolean z12 = z11;
            if (!(viewBinding instanceof SmartGroupGrid4xnRvBinding)) {
                viewBinding = DataBindingUtils.getViewBinding(viewGroup, getWidgetLayout(LAYOUT_SMART_ICON_GROUP_GRID_4XN));
            }
            return new SmartGroupGrid4XNVH(viewGroup, (SmartGroupGrid4xnRvBinding) viewBinding, iGAHandlerListener, customAction, i13, z12);
        }
        if (i10 == parseViewType(TYPE_SMART_ICON_INPUT_4XN)) {
            if ("v2".equalsIgnoreCase(storefrontUIType)) {
                if (!(viewBinding instanceof SmartGroupGrid4xnRvBinding)) {
                    viewBinding = DataBindingUtils.getViewBinding(viewGroup, getWidgetLayout(TYPE_SMART_ICON_SCROLL_4XN_V2));
                }
                return new SmartGroupGrid4XNVHV2(viewGroup, (SmartGroupGrid4xnRvV2Binding) viewBinding, iGAHandlerListener, customAction, i12, z11, true, i10);
            }
            int i14 = i12;
            boolean z13 = z11;
            if (!(viewBinding instanceof SmartGroupGrid4xnRvBinding)) {
                viewBinding = DataBindingUtils.getViewBinding(viewGroup, getWidgetLayout(LAYOUT_SMART_ICON_GROUP_GRID_4XN));
            }
            return new SmartGroupGrid4XNVH(viewGroup, (SmartGroupGrid4xnRvBinding) viewBinding, iGAHandlerListener, customAction, i14, z13, true, i10);
        }
        if (i10 == parseViewType(LAYOUT_SMART_CARD_4XN)) {
            if ("v2".equalsIgnoreCase(storefrontUIType)) {
                if (!(viewBinding instanceof SmartGroupGrid4xnRvBinding)) {
                    viewBinding = DataBindingUtils.getViewBinding(viewGroup, getWidgetLayout(TYPE_SMART_ICON_SCROLL_4XN_V2));
                }
                return new SmartGroupGrid4XNVHV2(viewGroup, (SmartGroupGrid4xnRvV2Binding) viewBinding, iGAHandlerListener, customAction, 12, z11, true, i10);
            }
            boolean z14 = z11;
            if (!(viewBinding instanceof SmartGroupGrid4xnRvBinding)) {
                viewBinding = DataBindingUtils.getViewBinding(viewGroup, getWidgetLayout(LAYOUT_SMART_ICON_GROUP_GRID_4XN));
            }
            return new SmartGroupGrid4XNVH(viewGroup, (SmartGroupGrid4xnRvBinding) viewBinding, iGAHandlerListener, customAction, 12, z14, true, i10);
        }
        boolean z15 = z11;
        if (i10 == parseViewType(TYPE_SMART_CARD_2XN)) {
            return new SmartCard2XNV3VH(viewBinding instanceof SmartCard2xnRootV3Binding ? (SmartCard2xnRootV3Binding) viewBinding : (SmartCard2xnRootV3Binding) DataBindingUtils.getViewBinding(viewGroup, R.layout.smart_card_2xn_root_v3), iGAHandlerListener, customAction);
        }
        if (i10 == parseViewType(TYPE_SMART_GRID_2XN)) {
            return new SmartGrid2XNVH((SmartGrid2xnRootBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.smart_grid_2xn_root), iGAHandlerListener, customAction);
        }
        if (i10 == parseViewType(TYPE_SMART_ICON_SCROLL_4XN) || i10 == parseViewType(TYPE_SMART_ICON_SCROLL_4XN_V2)) {
            if ("v2".equalsIgnoreCase(storefrontUIType)) {
                if (!(viewBinding instanceof SmartGroupGrid4xnRvBinding)) {
                    viewBinding = DataBindingUtils.getViewBinding(viewGroup, getWidgetLayout(TYPE_SMART_ICON_SCROLL_4XN_V2));
                }
                return new SmartGroupGridScroll4xnV2(viewGroup, (SmartGroupGrid4xnRvV2Binding) viewBinding, iGAHandlerListener, customAction, i12, z15, i10);
            }
            int i15 = i12;
            if (!(viewBinding instanceof SmartGroupGrid4xnRvBinding)) {
                viewBinding = DataBindingUtils.getViewBinding(viewGroup, getWidgetLayout(LAYOUT_SMART_ICON_GROUP_GRID_4XN));
            }
            return new SmartGroupGridScroll4xn(viewGroup, (SmartGroupGrid4xnRvBinding) viewBinding, iGAHandlerListener, customAction, i15, z15, i10);
        }
        if (i10 == parseViewType(LAYOUT_SMART_ICON_BUTTON)) {
            LogUtils.e("flicker", "LAYOUT_SMART_ICON_BUTTON storefrontUiType -> " + storefrontUIType + " \t color support = " + CustomActionHelper.INSTANCE.getPaytmColorSupport(customAction));
            SFSmartIconButton sFSmartIconButton = new SFSmartIconButton((OptimizeLytRootRvBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.optimize_lyt_root_rv), iGAHandlerListener, customAction);
            HomeUtils.d("ViewHolderFactory LAYOUT_SMART_ICON_BUTTON fetched", false);
            return sFSmartIconButton;
        }
        if (i10 == parseViewType(LAYOUT_SMART_ICON_BUTTON_2XN)) {
            return new SFSmartIconButton2XN((ItemSmartIconButton2xnRootBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.item_smart_icon_button_2xn_root), iGAHandlerListener, customAction);
        }
        if (i10 == parseViewType(LAYOUT_2X2)) {
            return new SF2X2Root((Item2x2RootBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.item_2x2_root), iGAHandlerListener, customAction);
        }
        if (i10 == parseViewType(LAYOUT_1X3)) {
            SF1X3Widget sF1X3Widget = new SF1X3Widget((Layout1x3Binding) DataBindingUtils.getViewBinding(viewGroup, R.layout.layout_1x3), iGAHandlerListener, customAction);
            HomeUtils.d("ViewHolderFactory LAYOUT_1X3 fetched", false);
            return sF1X3Widget;
        }
        if (i10 == parseViewType(JOURNEY_WIDGET)) {
            SFJourneyWidget sFJourneyWidget = "v2".equalsIgnoreCase(storefrontUIType) ? new SFJourneyWidget(DataBindingUtils.getViewBinding(viewGroup, R.layout.layout_journey_widget_v2), iGAHandlerListener, customAction) : new SFJourneyWidget(DataBindingUtils.getViewBinding(viewGroup, R.layout.layout_journey_widget), iGAHandlerListener, customAction);
            HomeUtils.d("ViewHolderFactory JOURNEY widget fetched", false);
            return sFJourneyWidget;
        }
        if (i10 == parseViewType(LAYOUT_SMART_ICON_HEADER)) {
            return new SFSmartIconHeader((ItemSmartHeaderRootBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.item_smart_header_root), iGAHandlerListener, customAction);
        }
        if (i10 == parseViewType(TYPE_LIST_SMALL_TI)) {
            return viewBinding instanceof ItemFullWidthRootRvSmallTiBinding ? new SFCTAListViewHolder((ItemFullWidthRootRvSmallTiBinding) viewBinding, iGAHandlerListener, customAction) : new SFCTAListViewHolder((ItemFullWidthRootRvSmallTiBinding) DataBindingUtils.getViewBinding(viewGroup, getWidgetLayout(TYPE_LIST_SMALL_TI)), iGAHandlerListener, customAction);
        }
        if (i10 == parseViewType(TYPE_CAROUSEL_BS1_LOW_DIMENTION_IAMGE)) {
            return new SFCraousalBS1LowDimensionImageListViewHolder(DataBindingUtils.getViewBinding(viewGroup, R.layout.item_root_rv_new), iGAHandlerListener, customAction);
        }
        if (i10 == parseViewType(TYPE_BANNER_3XN_HOME)) {
            HomeUtils.d("ViewHolderFactory getSFItemVHWithRV called for TYPE_BANNER_3XN_HOME", false);
            HomeBanner3xnVHWithRV homeBanner3xnVHWithRV = new HomeBanner3xnVHWithRV((OptimizeLytRootRvBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.optimize_lyt_root_rv), iGAHandlerListener, customAction);
            HomeUtils.d("ViewHolderFactory TYPE_BANNER_3XN_HOME fetched", false);
            return homeBanner3xnVHWithRV;
        }
        if (i10 == parseViewType(TYPE_TEXT_HEADER)) {
            return new TextHeaderVH((TextHeaderBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.text_header), iGAHandlerListener, customAction);
        }
        if (i10 == parseViewType(TYPE_SF_H5_WIDGET)) {
            return new SFH5WidgetVH((LayoutSfH5WidgetBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.layout_sf_h5_widget), iGAHandlerListener, customAction);
        }
        if (i10 == parseViewType(TYPE_PORTRAIT_3XN) || i10 == parseViewType(TYPE_GRID_PORTRAIT_3XN)) {
            return new HomePortraitVH(viewBinding instanceof OptimizeLytRootRvBinding ? (OptimizeLytRootRvBinding) viewBinding : DataBindingUtils.getViewBinding(viewGroup, getWidgetLayout(getViewType(i10))), iGAHandlerListener, customAction, i10);
        }
        if (i10 == parseViewType(TYPE_CAROUSEL_ICON_4X) || i10 == parseViewType(TYPE_SCROLL_REMINDER)) {
            return new SmartRemainderVH((ItemReco4xRvBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.item_reco_4x_rv), iGAHandlerListener, customAction, i10, viewGroup, storefrontUIType);
        }
        if (i10 == parseViewType(TYPE_RECO_RECHARGE)) {
            return new CarouselRecoV2VH((ItemReco4xRvBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.item_reco_4x_rv), iGAHandlerListener, customAction, i10, viewGroup);
        }
        if (i10 == parseViewType(DYNAMIC_BANNER_WIDGET)) {
            return new SFCarousel13(DataBindingUtils.getViewBinding(viewGroup, ItemViewHolderFactory.VIEW_TYPE_CHILD_HOLDER_MAP.get(DYNAMIC_BANNER_WIDGET).intValue()), iGAHandlerListener, customAction, viewGroup, DYNAMIC_BANNER_WIDGET);
        }
        if (i10 == parseViewType("banner-curtain") || i10 == parseViewType(TYPE_BANNER_CURTAIN_HOME_CLASS)) {
            return new SFCarousel13(DataBindingUtils.getViewBinding(viewGroup, ItemViewHolderFactory.VIEW_TYPE_CHILD_HOLDER_MAP.get("banner-curtain").intValue()), iGAHandlerListener, customAction, viewGroup, getViewType(i10));
        }
        if (i10 == parseViewType(ADS_DYNAMIC_BANNER_WIDGET)) {
            return new AdsCarouselVH((AdsCarousel13Binding) DataBindingUtils.getViewBinding(viewGroup, ItemViewHolderFactory.VIEW_TYPE_CHILD_HOLDER_MAP.get(ADS_DYNAMIC_BANNER_WIDGET).intValue()), iGAHandlerListener, customAction, viewGroup);
        }
        if (i10 == parseViewType(TYPE_H1_BANNER)) {
            return new SFItemVHWithVP(DataBindingUtils.getViewBinding(viewGroup, ItemViewHolderFactory.VIEW_TYPE_CHILD_HOLDER_MAP.get(TYPE_H1_BANNER).intValue()), iGAHandlerListener, customAction);
        }
        if (i10 == parseViewType(TYPE_H1_FULL_BANNER)) {
            return new SFItemVHWithVP(DataBindingUtils.getViewBinding(viewGroup, ItemViewHolderFactory.VIEW_TYPE_CHILD_HOLDER_MAP.get(TYPE_H1_FULL_BANNER).intValue()), iGAHandlerListener, customAction);
        }
        if (i10 == parseViewType(TYPE_SHORTCUT_WIDGET)) {
            return new SFShortcutWidget((LayoutComposeBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.layout_compose), iGAHandlerListener, customAction);
        }
        if (i10 == parseViewType(TYPE_MARQUEE_STRIP)) {
            return new SFMarqueeVH((LytMarqueeBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.lyt_marquee), iGAHandlerListener, customAction);
        }
        if (i10 == parseViewType(TYPE_THIN_SMALL_BANNER)) {
            if ("v2".equalsIgnoreCase(storefrontUIType)) {
                if (!(viewBinding instanceof ParentThinBannerRvBinding)) {
                    viewBinding = DataBindingUtils.getViewBinding(viewGroup, R.layout.parent_thin_banner_rv);
                }
                return new BannerVHWithRV((ParentThinBannerRvBinding) viewBinding, iGAHandlerListener, customAction, i10);
            }
            if (!(viewBinding instanceof ParentStandardRvBinding)) {
                viewBinding = DataBindingUtils.getViewBinding(viewGroup, getWidgetLayout(TYPE_BANNER_3));
            }
            return new BannerVHWithRV((ParentStandardRvBinding) viewBinding, iGAHandlerListener, customAction, i10);
        }
        if (i10 == parseViewType(TYPE_BANNER_3) || i10 == parseViewType(TYPE_BANNER_3_FULL_WIDTH) || i10 == parseViewType(TYPE_BANNER_2) || i10 == parseViewType(TYPE_BANNER_2_FULL_WIDTH) || i10 == parseViewType(TYPE_H1_BANNER_HOME_BANNER) || i10 == parseViewType(TYPE_H1_BANNER_FULL_WIDTH_CLASS) || i10 == parseViewType(TYPE_H1_FULL_BANNER_HOME_BANNER) || i10 == parseViewType(TYPE_H1_FULL_BANNER_FULL_WIDTH_CLASS) || i10 == parseViewType(TYPE_HOME_THIN_BANNER) || i10 == parseViewType("thin-banner") || i10 == parseViewType(TYPE_C1_SQUARE_BANNER)) {
            if (!(viewBinding instanceof ParentStandardRvBinding)) {
                viewBinding = DataBindingUtils.getViewBinding(viewGroup, getWidgetLayout(TYPE_BANNER_3));
            }
            return new BannerVHWithRV((ParentStandardRvBinding) viewBinding, iGAHandlerListener, customAction, i10);
        }
        if (i10 == parseViewType(TYPE_CAROUSEL_BS1)) {
            if (!(viewBinding instanceof LayoutHorizontalListBinding)) {
                viewBinding = DataBindingUtils.getViewBinding(viewGroup, R.layout.layout_horizontal_list);
            }
            return new FlashSaleCarouselWidgetVH(viewGroup, (LayoutHorizontalListBinding) viewBinding, iGAHandlerListener, customAction, i10, storefrontUIType);
        }
        if (i10 == parseViewType(TYPE_CASHBACK_OFFER_WIDGET)) {
            return new GenericOfferViewHolder((GenericOffersLayoutBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.generic_offers_layout), iGAHandlerListener, customAction);
        }
        if (i10 == parseViewType(TYPE_LANDSCAPE_CARD_CAROUSEL) || i10 == parseViewType(TYPE_PORTRAIT_CARD_CAROUSEL)) {
            return new SimpleCarouselWidgetVH(viewGroup, DataBindingUtils.getViewBinding(viewGroup, R.layout.item_border_card_root_rv), iGAHandlerListener, customAction, i10, storefrontUIType);
        }
        if (i10 == parseViewType(TYPE_SQUARE_CARD_CAROUSEL)) {
            return new SfSquareCardCarouselWidget((LayoutSquareCardCarouselBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.layout_square_card_carousel), iGAHandlerListener, customAction, storefrontUIType);
        }
        if (i10 == parseViewType(TYPE_CAROUSEL_4) || i10 == parseViewType(TYPE_CAROUSEL_TICKER)) {
            if (!(viewBinding instanceof ItemBorderCardRootRvV1Binding)) {
                viewBinding = DataBindingUtils.getViewBinding(viewGroup, R.layout.item_border_card_root_rv_v1);
            }
            return new SimpleCarouselVHWithIndicator(viewGroup, (ItemBorderCardRootRvV1Binding) viewBinding, iGAHandlerListener, customAction, i10, storefrontUIType);
        }
        if (i10 == parseViewType("smart-icon-scroll-ticker")) {
            return new SimpleCarouselWidgetVHV2(viewGroup, (SmartIconTickerNewBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.smart_icon_ticker_new), iGAHandlerListener, customAction, i10);
        }
        if (i10 == parseViewType(TYPE_INFO_BAR_2X)) {
            return new InfoBar2xVH(DataBindingUtils.getViewBinding(viewGroup, R.layout.sf_layout_info_bar_2x), iGAHandlerListener, customAction);
        }
        if (i10 == parseViewType(TYPE_INFO_TICKER)) {
            return new InfoTickerVH(DataBindingUtils.getViewBinding(viewGroup, R.layout.sf_layout_info_ticker), iGAHandlerListener, customAction);
        }
        if (i10 == parseViewType(TYPE_SMART_ICON_LIST)) {
            return new MultiLineCorouselWidgetVH(viewGroup, DataBindingUtils.getViewBinding(viewGroup, R.layout.layout_multiline_carousel_rv), iGAHandlerListener, customAction, i10);
        }
        if (i10 == parseViewType(CUSTOM_ERROR_WIDGET) || i10 == parseViewType(CUSTOM_ERROR_WIDGET_POJO)) {
            return new ErrorVH((SfErrorLayoutBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.sf_error_layout), iGAHandlerListener, customAction, i10 == parseViewType(CUSTOM_ERROR_WIDGET));
        }
        if (i10 == parseViewType(TYPE_LINE_LINK_DISPLAY) || i10 == parseViewType(TYPE_LIST_BIG)) {
            return new VerticalListWidgetVH(viewGroup, DataBindingUtils.getViewBinding(viewGroup, R.layout.layout_line_list_display), iGAHandlerListener, customAction, i10);
        }
        if (i10 == parseViewType(TYPE_BUTTON_3XN)) {
            return new Button3xnVH((LayoutButton3xnRvBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.layout_button_3xn_rv), iGAHandlerListener, customAction, storefrontUIType);
        }
        if (i10 == parseViewType(TYPE_NATIVE_VIDEO_INLINE)) {
            return new VideoPlayerViewHolder((LytItemVideoPlayerBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.lyt_item_video_player), iGAHandlerListener, customAction, viewGroup, false);
        }
        boolean z16 = i10 == parseViewType(TYPE_COMBO_CAROUSEL_WITH_FOOTER);
        if (i10 == parseViewType(TYPE_COMBO_CAROUSEL) || i10 == parseViewType(TYPE_COMBO_CAROUSEL_WITH_FOOTER)) {
            if (!(viewBinding instanceof ItemBorderCardRootRvBinding)) {
                viewBinding = DataBindingUtils.getViewBinding(viewGroup, R.layout.item_border_card_root_rv);
            }
            return new ComboCarouselVHNew((ItemBorderCardRootRvBinding) viewBinding, iGAHandlerListener, customAction, storefrontUIType, z16);
        }
        if (i10 == parseViewType("carousel-1")) {
            return new SFItemVHWithRV(DataBindingUtils.getViewBinding(viewGroup, R.layout.item_border_card_root_rv), iGAHandlerListener, customAction);
        }
        if (i10 == parseViewType(TYPE_ICON_TAB_3XN)) {
            SFIconTab3XN sFIconTab3XN = new SFIconTab3XN((LayoutWidgetWithSeparatorBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.layout_widget_with_separator), iGAHandlerListener, customAction);
            HomeUtils.d("ViewHolderFactory sfSmartIconButton3xN fetched", false);
            return sFIconTab3XN;
        }
        if (i10 == parseViewType(TYPE_REFERRAL_CONTACT_WIDGET)) {
            SFReferralContactWidgetVH sFReferralContactWidgetVH = new SFReferralContactWidgetVH((SfReferralContactWidgetBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.sf_referral_contact_widget), iGAHandlerListener, customAction);
            HomeUtils.d("ViewHolderFactory TYPE_BANNER_NEW_ITEM fetched", false);
            return sFReferralContactWidgetVH;
        }
        if (i10 == parseViewType(TYPE_COMBO_STATIC)) {
            if (!(viewBinding instanceof ItemBorderCardRootRvBinding)) {
                viewBinding = DataBindingUtils.getViewBinding(viewGroup, R.layout.item_border_card_root_rv);
            }
            return new StaticComboVH((ItemBorderCardRootRvBinding) viewBinding, iGAHandlerListener, customAction, viewGroup);
        }
        if (i10 == parseViewType(TYPE_COMBO_STATIC_V2)) {
            if (!(viewBinding instanceof ItemRvWithHeaderFooterBinding)) {
                viewBinding = DataBindingUtils.getViewBinding(viewGroup, R.layout.item_rv_with_header_footer);
            }
            return new StaticComboVHV2((ItemRvWithHeaderFooterBinding) viewBinding, iGAHandlerListener, customAction, viewGroup);
        }
        if (i10 == parseViewType(TYPE_COMBO_TABLE)) {
            if (!(viewBinding instanceof LytComboTableRootBinding)) {
                viewBinding = DataBindingUtils.getViewBinding(viewGroup, R.layout.lyt_combo_table_root);
            }
            return new ComboTableVH((LytComboTableRootBinding) viewBinding, iGAHandlerListener, customAction);
        }
        if (i10 == parseViewType("carousel-2") || i10 == parseViewType(TYPE_CAROUSEL_TOI)) {
            return "v2".equalsIgnoreCase(storefrontUIType) ? new SFItemVHWithRV(DataBindingUtils.getViewBinding(viewGroup, R.layout.item_root_rv_v2), iGAHandlerListener, customAction) : new SFItemVHWithRV(DataBindingUtils.getViewBinding(viewGroup, R.layout.item_root_rv_v1), iGAHandlerListener, customAction);
        }
        if (i10 == parseViewType(LAYOUT_SMART_ICON_BUTTON_V2)) {
            return new SFSmartIconButtonV2((OptimizeLytRootRvBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.optimize_lyt_root_rv), iGAHandlerListener, customAction);
        }
        if (i10 == parseViewType(OFFER_CARD_CAROUSEL) || i10 == parseViewType(CASHBACK_CARD_CAROUSEL)) {
            return new CBOfferCardCarouselVH(i10, (CbParentClaimOffersBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.cb_parent_claim_offers), iGAHandlerListener, customAction);
        }
        if (i10 == parseViewType(THIN_SMALL_V2)) {
            return new StackedBannerListVH((LayoutStackedBannerListBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.layout_stacked_banner_list), iGAHandlerListener, customAction);
        }
        if (i10 == parseViewType(SMART_CARD_CAROUSEL)) {
            return new SmartCardCarouselViewHolder((LayoutSmartCardCarouselBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.layout_smart_card_carousel), iGAHandlerListener, customAction);
        }
        if (i10 == parseViewType(TYPE_COMBO_VERTICAL)) {
            return new ComboVerticalVH((LayoutComboVerticalBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.layout_combo_vertical), iGAHandlerListener, customAction);
        }
        if (i10 == parseViewType(TYPE_BUTTON_3X)) {
            return new Button3XVH((LayoutButton3xBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.layout_button_3x), iGAHandlerListener, customAction);
        }
        if (i10 == parseViewType(TYPE_BUTTON_2X)) {
            return new Button2XVH((LytButton2xBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.lyt_button_2x), iGAHandlerListener, customAction);
        }
        if (i10 == parseViewType(TYPE_CAROUSEL_BS3)) {
            return new CarouselBS3VH((LytRvBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.lyt_rv), iGAHandlerListener, customAction);
        }
        if (i10 == parseViewType(TYPE_TOGGLE_BUTTON)) {
            return new SFToggleButton((LayoutToggleButtonBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.layout_toggle_button), iGAHandlerListener, customAction);
        }
        if (i10 == parseViewType(CASHBACK_ACTIVE_OFFER)) {
            return new ActiveOfferVH(i10, (CbActiveOffersVhBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.cb_active_offers_vh), iGAHandlerListener, customAction);
        }
        if (i10 == parseViewType(TYPE_URGENT_COMMS)) {
            return new UrgentCommsVH((LytUrgentCommsBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.lyt_urgent_comms), iGAHandlerListener, customAction, i10);
        }
        if (i10 == parseViewType(BANNER_FESTIVE)) {
            return new BannerFestiveVH((BannerFestiveBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.banner_festive), iGAHandlerListener, customAction);
        }
        if (i10 == parseViewType(CAROUSEL_PORTRAIT_SMALL)) {
            return new CarouselPortraitSmallVH((CarouselPortraitSmallLayoutBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.carousel_portrait_small_layout), iGAHandlerListener, customAction, viewGroup);
        }
        if (i10 == parseViewType(TYPE_JOURNEY_WIDGET_V2)) {
            return new JourneyWidgetV2((LytJourneyV2RootBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.lyt_journey_v2_root), iGAHandlerListener, customAction);
        }
        if (i10 == parseViewType(TYPE_SMART_STATUS_4XN)) {
            return new SmartStatus4xnVH((LytParentSmartStatus4xnBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.lyt_parent_smart_status_4xn), iGAHandlerListener, customAction);
        }
        if (i10 == parseViewType(TYPE_TRAVEL_WIDGET)) {
            return new SFTravelWidgetVH((LytTravelWidgetBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.lyt_travel_widget), iGAHandlerListener, customAction, storefrontUIType);
        }
        if (i10 == parseViewType(TYPE_SMART_STATUS_TI)) {
            return new SFSmartStatusTi((ItemSmartStatusTiBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.item_smart_status_ti), iGAHandlerListener, customAction, storefrontUIType);
        }
        if (i10 == parseViewType(TYPE_YOUTUBE_VIDEO_WIDGET)) {
            return new SFYouTubeVideoWidgetViewHolder((LytYoutubeVideoWidgetBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.lyt_youtube_video_widget), iGAHandlerListener, customAction, viewGroup);
        }
        if (i10 == parseViewType(TYPE_SMART_CAROUSEL_CARD_2XN)) {
            return new SmartCarouselCard2XNVHV1((SmartCarouselCard2xnRootV1Binding) DataBindingUtils.getViewBinding(viewGroup, R.layout.smart_carousel_card_2xn_root_v1), iGAHandlerListener, customAction);
        }
        if (i10 == parseViewType(TYPE_SMART_LOTTIE_INLINE)) {
            return new LottieInlineVH((LytLottieInlineBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.lyt_lottie_inline), iGAHandlerListener, customAction);
        }
        return i10 == parseViewType(TYPE_INLINE_RATING) ? new InlineRatingVH((LytInlineRatingBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.lyt_inline_rating), iGAHandlerListener, customAction) : new SFItemVHWithRV(DataBindingUtils.getViewBinding(viewGroup, R.layout.item_root_rv_new), iGAHandlerListener, customAction);
    }

    public static SFBaseViewHolder getSFItemVHWithoutRV(ViewGroup viewGroup, int i10, FragmentManager fragmentManager, IGAHandlerListener iGAHandlerListener) {
        return getSFItemVHWithoutRV(viewGroup, i10, fragmentManager, iGAHandlerListener, null);
    }

    public static SFBaseViewHolder getViewHolder(ViewGroup viewGroup, int i10, FragmentManager fragmentManager) {
        return getViewHolder(viewGroup, i10, fragmentManager, null);
    }

    public static SFBaseViewHolder getViewHolderFromExtension(ViewGroup viewGroup, int i10, FragmentManager fragmentManager, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        if (SFArtifact.isSFExtensionAvailable()) {
            return SFArtifact.getInstance().getSfExtensionImpl().getViewHolder(viewGroup, i10, fragmentManager, iGAHandlerListener, customAction);
        }
        return null;
    }

    public static int getViewType(String str) {
        WidgetLayoutType.Companion companion = WidgetLayoutType.INSTANCE;
        SFPreInflateLayoutManager.Companion companion2 = SFPreInflateLayoutManager.INSTANCE;
        if (str == null) {
            str = "";
        }
        return companion.getLayoutTypeIndexfromName(companion2.getDummyView(str));
    }

    public static Map<String, Integer> getViewTypeMap() {
        return VIEW_TYPE_MAP;
    }

    public static int getWidgetLayout(String str) {
        Map<Integer, Integer> map = VIEW_TYPE_PARENT_MAP;
        Map<String, Integer> map2 = VIEW_TYPE_MAP;
        if (map.containsKey(map2.get(str))) {
            return map.get(map2.get(str)).intValue();
        }
        return -1;
    }

    public static boolean isRecentCacheItemSupportedFamily(String str) {
        return !StringUtils.isEmpty(str) && SFViewUtils.INSTANCE.isSFRecentCacheItemSupportedFamily(str);
    }

    public static boolean isReminderFamilyType(String str) {
        return !StringUtils.isEmpty(str) && RecoUtils.isReminderWidget(str);
    }

    public static boolean isTiWidgetFamily(String str) {
        return TYPE_LIST_SMALL_TI.equalsIgnoreCase(str);
    }

    public static boolean isViewTypeLarge(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        return lowerCase.startsWith(LARGE) || lowerCase.equalsIgnoreCase(TYPE_LIST_FMCG);
    }

    public static int parseViewType(String str) {
        Map<String, Integer> map = VIEW_TYPE_MAP;
        if (map == null || !map.containsKey(str)) {
            return -1;
        }
        return map.get(str).intValue();
    }

    public static void triggerChildPreLayoutManager(ViewGroup viewGroup, int i10, CustomAction customAction, String str, SFPreInflateLayoutManager.ItemVHListener itemVHListener) {
        triggerChildPreLayoutManager(viewGroup, i10, customAction, str, itemVHListener, null);
    }

    private static void triggerPreLayoutManager(final ViewGroup viewGroup, final FragmentManager fragmentManager, final IGAHandlerListener iGAHandlerListener, final CustomAction customAction) {
        SFPreInflateLayoutManager preLayoutManager = CustomActionHelper.INSTANCE.getPreLayoutManager(customAction);
        if (preLayoutManager != null) {
            preLayoutManager.prepareParentPool(viewGroup, fragmentManager, iGAHandlerListener, customAction, new SFPreInflateLayoutManager.ItemVHListener() { // from class: net.one97.storefront.utils.FtzTzIH2
                @Override // net.one97.storefront.utils.SFPreInflateLayoutManager.ItemVHListener
                public final SFBaseViewHolder getItemVH(int i10, androidx.databinding.VI3TfJlk vI3TfJlk) {
                    return ViewHolderFactory.createParentViewHolder(i10, fragmentManager, iGAHandlerListener, customAction, vI3TfJlk, viewGroup);
                }
            });
        }
    }

    public static SFBaseViewHolder getSFItemVHWithoutRV(ViewGroup viewGroup, int i10, FragmentManager fragmentManager, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        return getSFItemVHWithoutRV(viewGroup, i10, fragmentManager, iGAHandlerListener, null, null);
    }

    public static SFBaseViewHolder getViewHolder(ViewGroup viewGroup, int i10, FragmentManager fragmentManager, IGAHandlerListener iGAHandlerListener) {
        return getViewHolder(viewGroup, i10, fragmentManager, iGAHandlerListener, null);
    }

    public static String getViewType(int i10) {
        for (String str : VIEW_TYPE_MAP.keySet()) {
            Map<String, Integer> map = VIEW_TYPE_MAP;
            if (map.containsKey(str) && map.get(str).intValue() == i10) {
                return str;
            }
        }
        return null;
    }

    public static void triggerChildPreLayoutManager(ViewGroup viewGroup, int i10, CustomAction customAction, String str, SFPreInflateLayoutManager.ItemVHListener itemVHListener, String str2) {
        SFPreInflateLayoutManager preLayoutManager = CustomActionHelper.INSTANCE.getPreLayoutManager(customAction);
        if (preLayoutManager != null) {
            preLayoutManager.prepareChildPool(viewGroup, i10, str, itemVHListener, str2);
        }
    }

    public static SFBaseViewHolder getSFItemVHWithoutRV(ViewGroup viewGroup, int i10, FragmentManager fragmentManager, IGAHandlerListener iGAHandlerListener, CustomAction customAction, androidx.databinding.VI3TfJlk vI3TfJlk) {
        if (i10 == parseViewType(TYPE_ITEM_TABBED)) {
            return new Tabbed1VH(viewGroup, (LytTabbed1Binding) DataBindingUtils.getViewBinding(viewGroup, VIEW_TYPE_HOLDER_MAP.get(Integer.valueOf(i10)).intValue()), iGAHandlerListener, customAction, fragmentManager);
        }
        if (i10 == parseViewType(TYPE_BLUE_STRIP)) {
            return new BlueStripVH(DataBindingUtils.getViewBinding(viewGroup, R.layout.sf_blue_strip), iGAHandlerListener, customAction);
        }
        if (i10 == parseViewType(TYPE_ACTON_WIDGET)) {
            return new ActionWidgetVH((LytRootActionWidgetBinding) DataBindingUtils.getViewBinding(viewGroup, R.layout.lyt_root_action_widget), fragmentManager, iGAHandlerListener, customAction);
        }
        Map<Integer, Integer> map = VIEW_TYPE_HOLDER_MAP;
        if (map == null || !map.containsKey(Integer.valueOf(i10))) {
            return null;
        }
        return new SFItemVHWithoutRV(DataBindingUtils.getViewBinding(viewGroup, map.get(Integer.valueOf(i10)).intValue()), iGAHandlerListener, customAction);
    }

    public static SFBaseViewHolder getViewHolder(ViewGroup viewGroup, int i10, FragmentManager fragmentManager, IGAHandlerListener iGAHandlerListener, CustomAction customAction) {
        return getViewHolder(viewGroup, i10, fragmentManager, iGAHandlerListener, customAction, null);
    }

    public static SFBaseViewHolder getViewHolder(ViewGroup viewGroup, int i10, FragmentManager fragmentManager, IGAHandlerListener iGAHandlerListener, CustomAction customAction, androidx.databinding.VI3TfJlk vI3TfJlk) {
        triggerPreLayoutManager(viewGroup, fragmentManager, iGAHandlerListener, customAction);
        HomeUtils.d("ViewHolderFactory getViewHolder called ", false);
        SFBaseViewHolder sFItemVHWithoutRV = getSFItemVHWithoutRV(viewGroup, i10, fragmentManager, iGAHandlerListener, customAction, vI3TfJlk);
        if (sFItemVHWithoutRV == null) {
            sFItemVHWithoutRV = getSFItemVHWithRV(viewGroup, i10, iGAHandlerListener, customAction, vI3TfJlk);
        }
        HomeUtils.d("ViewHolderFactory getViewHolder finished", false);
        return sFItemVHWithoutRV;
    }
}
