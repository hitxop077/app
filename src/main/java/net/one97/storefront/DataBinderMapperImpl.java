package net.one97.storefront;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.N1vNRFSd;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.one97.storefront.databinding.ActivityFloatingInterstetialBindingImpl;
import net.one97.storefront.databinding.ActivityInterstetialBindingImpl;
import net.one97.storefront.databinding.ActivitySfbrowseCategoryBindingImpl;
import net.one97.storefront.databinding.AdsCarousel13BindingImpl;
import net.one97.storefront.databinding.AppRatingIssueCategoryBindingImpl;
import net.one97.storefront.databinding.AppRatingStarBindingImpl;
import net.one97.storefront.databinding.BannerFestiveBindingImpl;
import net.one97.storefront.databinding.BottomSheetFragmentBindingImpl;
import net.one97.storefront.databinding.Card2xnItemBindingImpl;
import net.one97.storefront.databinding.Carousel13BindingImpl;
import net.one97.storefront.databinding.CarouselPortraitSmallItemBindingImpl;
import net.one97.storefront.databinding.CarouselPortraitSmallLayoutBindingImpl;
import net.one97.storefront.databinding.CartBottomSheetBindingImpl;
import net.one97.storefront.databinding.CbActiveOffersVhBindingImpl;
import net.one97.storefront.databinding.CbItemActiveOfferBindingImpl;
import net.one97.storefront.databinding.CbItemClaimOffersBindingImpl;
import net.one97.storefront.databinding.CbItemRedeemOffersBindingImpl;
import net.one97.storefront.databinding.CbParentClaimOffersBindingImpl;
import net.one97.storefront.databinding.CommonAnimationLayoutBindingImpl;
import net.one97.storefront.databinding.FloatingNavBottomRvBindingImpl;
import net.one97.storefront.databinding.FloatingNavRvBindingImpl;
import net.one97.storefront.databinding.FragmentHsVariantBottomSheetBindingImpl;
import net.one97.storefront.databinding.FragmentInterstitialBottomSheetBindingImpl;
import net.one97.storefront.databinding.FragmentReportBindingImpl;
import net.one97.storefront.databinding.FragmentReviewBindingImpl;
import net.one97.storefront.databinding.FragmentSecondaryBnvBindingImpl;
import net.one97.storefront.databinding.FragmentSfPopupLandingBindingImpl;
import net.one97.storefront.databinding.FragmentSfbrowseCategoryBindingImpl;
import net.one97.storefront.databinding.FragmentSmartIconListBindingImpl;
import net.one97.storefront.databinding.FragmentVsVariantBottomSheetBindingImpl;
import net.one97.storefront.databinding.GenericOffersLayoutBindingImpl;
import net.one97.storefront.databinding.GenericOffersListItemBindingImpl;
import net.one97.storefront.databinding.HsVariantBottomSheetListItemBindingImpl;
import net.one97.storefront.databinding.Item1x3BindingImpl;
import net.one97.storefront.databinding.Item2x2BindingImpl;
import net.one97.storefront.databinding.Item2x2RootBindingImpl;
import net.one97.storefront.databinding.Item2x2V3BindingImpl;
import net.one97.storefront.databinding.ItemActionModelTextBindingImpl;
import net.one97.storefront.databinding.ItemActionModelToggleBindingImpl;
import net.one97.storefront.databinding.ItemAnimatedPillBindingImpl;
import net.one97.storefront.databinding.ItemBanner3xnBindingImpl;
import net.one97.storefront.databinding.ItemBanner3xnHomeBindingImpl;
import net.one97.storefront.databinding.ItemBorderCardRootRvBindingImpl;
import net.one97.storefront.databinding.ItemBorderCardRootRvV1BindingImpl;
import net.one97.storefront.databinding.ItemButton3xnBindingImpl;
import net.one97.storefront.databinding.ItemCard2xnT1V3BindingImpl;
import net.one97.storefront.databinding.ItemCard2xnT2V3BindingImpl;
import net.one97.storefront.databinding.ItemCaroselTwoBindingImpl;
import net.one97.storefront.databinding.ItemCarousel13BindingImpl;
import net.one97.storefront.databinding.ItemCarouselBs1BindingImpl;
import net.one97.storefront.databinding.ItemCarouselBs1LowDimensionsImageClassBindingImpl;
import net.one97.storefront.databinding.ItemCarouselFourBindingImpl;
import net.one97.storefront.databinding.ItemCarouselFourTickerBindingImpl;
import net.one97.storefront.databinding.ItemCarouselOneBindingImpl;
import net.one97.storefront.databinding.ItemComboReminderBindingImpl;
import net.one97.storefront.databinding.ItemComboReminderChildBindingImpl;
import net.one97.storefront.databinding.ItemDefaultBindingImpl;
import net.one97.storefront.databinding.ItemFilterLinearRectBindingImpl;
import net.one97.storefront.databinding.ItemFilterRadioButtonBindingImpl;
import net.one97.storefront.databinding.ItemFloatingNavBottomBindingImpl;
import net.one97.storefront.databinding.ItemFloatingNavBottomCenterBindingImpl;
import net.one97.storefront.databinding.ItemFloatingNavMultiBindingImpl;
import net.one97.storefront.databinding.ItemFloatingNavScanQrBindingImpl;
import net.one97.storefront.databinding.ItemFullWidthRootRvSmallTiBindingImpl;
import net.one97.storefront.databinding.ItemH1BannerBindingImpl;
import net.one97.storefront.databinding.ItemH1BannerScrollBindingImpl;
import net.one97.storefront.databinding.ItemH1FullBannerBindingImpl;
import net.one97.storefront.databinding.ItemIconSmartRemainderBindingImpl;
import net.one97.storefront.databinding.ItemImageBannerComboBindingImpl;
import net.one97.storefront.databinding.ItemImageBannerRectComboBindingImpl;
import net.one97.storefront.databinding.ItemLandscapeCarouselBindingImpl;
import net.one97.storefront.databinding.ItemLandscapeCarouselV2BindingImpl;
import net.one97.storefront.databinding.ItemListBigBindingImpl;
import net.one97.storefront.databinding.ItemMarqueeBindingImpl;
import net.one97.storefront.databinding.ItemMarqueeSeparatorBindingImpl;
import net.one97.storefront.databinding.ItemPillBindingImpl;
import net.one97.storefront.databinding.ItemPortrait3xnBindingImpl;
import net.one97.storefront.databinding.ItemPortraitCarouselBindingImpl;
import net.one97.storefront.databinding.ItemRatingBindingImpl;
import net.one97.storefront.databinding.ItemReco4xRvBindingImpl;
import net.one97.storefront.databinding.ItemRecoDismissTextBindingImpl;
import net.one97.storefront.databinding.ItemRecoSmartRemainderBindingImpl;
import net.one97.storefront.databinding.ItemRecoSmartRemainderV2BindingImpl;
import net.one97.storefront.databinding.ItemRecommendationBannerBindingImpl;
import net.one97.storefront.databinding.ItemRecommendationBannerLargeImageBindingImpl;
import net.one97.storefront.databinding.ItemRootRvNewBindingImpl;
import net.one97.storefront.databinding.ItemRootRvV1BindingImpl;
import net.one97.storefront.databinding.ItemRootRvV2BindingImpl;
import net.one97.storefront.databinding.ItemRowBindingImpl;
import net.one97.storefront.databinding.ItemRvWithHeaderFooterBindingImpl;
import net.one97.storefront.databinding.ItemSearchWidgetBindingImpl;
import net.one97.storefront.databinding.ItemSmartCardCarouselBindingImpl;
import net.one97.storefront.databinding.ItemSmartGrpGridBindingImpl;
import net.one97.storefront.databinding.ItemSmartGrpGridComboBindingImpl;
import net.one97.storefront.databinding.ItemSmartHeaderRootBindingImpl;
import net.one97.storefront.databinding.ItemSmartIconButton2xnBindingImpl;
import net.one97.storefront.databinding.ItemSmartIconButton2xnRootBindingImpl;
import net.one97.storefront.databinding.ItemSmartIconButtonBindingImpl;
import net.one97.storefront.databinding.ItemSmartIconGridBindingImpl;
import net.one97.storefront.databinding.ItemSmartIconHeaderBindingImpl;
import net.one97.storefront.databinding.ItemSmartIconListBindingImpl;
import net.one97.storefront.databinding.ItemSmartStatus4xnBindingImpl;
import net.one97.storefront.databinding.ItemSmartStatusTiBindingImpl;
import net.one97.storefront.databinding.ItemSortfilterDetailBindingImpl;
import net.one97.storefront.databinding.ItemSquareBannerBindingImpl;
import net.one97.storefront.databinding.ItemSquareCardCarouselBindingImpl;
import net.one97.storefront.databinding.ItemStaticComboNx2BindingImpl;
import net.one97.storefront.databinding.ItemStaticComboNx3BindingImpl;
import net.one97.storefront.databinding.ItemTipSmartRemainderBindingImpl;
import net.one97.storefront.databinding.ItemVpH1BannerHomeBindingImpl;
import net.one97.storefront.databinding.Layout1x3BindingImpl;
import net.one97.storefront.databinding.LayoutAddToCartBindingImpl;
import net.one97.storefront.databinding.LayoutButton3xBindingImpl;
import net.one97.storefront.databinding.LayoutButton3xnRvBindingImpl;
import net.one97.storefront.databinding.LayoutCategoryListItemBindingImpl;
import net.one97.storefront.databinding.LayoutComboVerticalBindingImpl;
import net.one97.storefront.databinding.LayoutComposeBindingImpl;
import net.one97.storefront.databinding.LayoutEditCartBindingImpl;
import net.one97.storefront.databinding.LayoutHorizontalListBindingImpl;
import net.one97.storefront.databinding.LayoutIframeWebviewContentBindingImpl;
import net.one97.storefront.databinding.LayoutItemButton3xBindingImpl;
import net.one97.storefront.databinding.LayoutJourneyWidgetBindingImpl;
import net.one97.storefront.databinding.LayoutJourneyWidgetV2BindingImpl;
import net.one97.storefront.databinding.LayoutLineLinkDisplayItemBindingImpl;
import net.one97.storefront.databinding.LayoutLineListDisplayBindingImpl;
import net.one97.storefront.databinding.LayoutMultilineCarouselRvBindingImpl;
import net.one97.storefront.databinding.LayoutNoRatingReviewsAvailableBindingImpl;
import net.one97.storefront.databinding.LayoutRecentBindingImpl;
import net.one97.storefront.databinding.LayoutSfH5WidgetBindingImpl;
import net.one97.storefront.databinding.LayoutSfMenuItemBindingImpl;
import net.one97.storefront.databinding.LayoutSmartCardCarouselBindingImpl;
import net.one97.storefront.databinding.LayoutSmartStatusCongratsBindingImpl;
import net.one97.storefront.databinding.LayoutSquareCardCarouselBindingImpl;
import net.one97.storefront.databinding.LayoutStackedBannerListBindingImpl;
import net.one97.storefront.databinding.LayoutToggleButtonBindingImpl;
import net.one97.storefront.databinding.LayoutWidgetWithBorderBindingImpl;
import net.one97.storefront.databinding.LayoutWidgetWithSeparatorBindingImpl;
import net.one97.storefront.databinding.Lyt4xnGridBindingImpl;
import net.one97.storefront.databinding.LytAppRatingEntryV3BindingImpl;
import net.one97.storefront.databinding.LytAppRatingFeedbackV3BindingImpl;
import net.one97.storefront.databinding.LytAppRatingStarV2BindingImpl;
import net.one97.storefront.databinding.LytBannerItemBindingImpl;
import net.one97.storefront.databinding.LytButton2xBindingImpl;
import net.one97.storefront.databinding.LytCard2xnChildBindingImpl;
import net.one97.storefront.databinding.LytCategorySelectedBindingImpl;
import net.one97.storefront.databinding.LytComboFooterBindingImpl;
import net.one97.storefront.databinding.LytComboTableButtonBindingImpl;
import net.one97.storefront.databinding.LytComboTablePmlBindingImpl;
import net.one97.storefront.databinding.LytComboTableReminderBindingImpl;
import net.one97.storefront.databinding.LytComboTableRootBindingImpl;
import net.one97.storefront.databinding.LytComboTiBindingImpl;
import net.one97.storefront.databinding.LytCustomMenuViewBindingImpl;
import net.one97.storefront.databinding.LytCustomSeekbarBindingImpl;
import net.one97.storefront.databinding.LytIframeBannerBindingImpl;
import net.one97.storefront.databinding.LytInlineRatingBindingImpl;
import net.one97.storefront.databinding.LytInputCtaBindingImpl;
import net.one97.storefront.databinding.LytItemVideoPlayerBindingImpl;
import net.one97.storefront.databinding.LytJourneyV2RootBindingImpl;
import net.one97.storefront.databinding.LytJwActiveItemBindingImpl;
import net.one97.storefront.databinding.LytJwInactiveItemBindingImpl;
import net.one97.storefront.databinding.LytLottieInlineBindingImpl;
import net.one97.storefront.databinding.LytMarqueeBindingImpl;
import net.one97.storefront.databinding.LytParentSmartStatus4xnBindingImpl;
import net.one97.storefront.databinding.LytRedirectPlaystoreV2BindingImpl;
import net.one97.storefront.databinding.LytRootActionWidgetBindingImpl;
import net.one97.storefront.databinding.LytRvBindingImpl;
import net.one97.storefront.databinding.LytScroll4xnBindingImpl;
import net.one97.storefront.databinding.LytScroll4xnItemBindingImpl;
import net.one97.storefront.databinding.LytScroll4xnV2ItemBindingImpl;
import net.one97.storefront.databinding.LytScrollIndicatorBindingImpl;
import net.one97.storefront.databinding.LytTabbed1BindingImpl;
import net.one97.storefront.databinding.LytThinBannerSmallBindingImpl;
import net.one97.storefront.databinding.LytTravelWidgetBindingImpl;
import net.one97.storefront.databinding.LytTravelWidgetItemBindingImpl;
import net.one97.storefront.databinding.LytTravelWidgetItemHotelBindingImpl;
import net.one97.storefront.databinding.LytTravelWidgetItemSdBindingImpl;
import net.one97.storefront.databinding.LytUrgentCommsBindingImpl;
import net.one97.storefront.databinding.LytViewAllBottomBindingImpl;
import net.one97.storefront.databinding.LytYoutubeVideoWidgetBindingImpl;
import net.one97.storefront.databinding.NewItemSmartGrpGridBindingImpl;
import net.one97.storefront.databinding.OptimizeLytRootRvBindingImpl;
import net.one97.storefront.databinding.ParentStandardRvBindingImpl;
import net.one97.storefront.databinding.ParentThinBannerRvBindingImpl;
import net.one97.storefront.databinding.RatingReviewFragmentBindingImpl;
import net.one97.storefront.databinding.RecoBottomSheetBindingImpl;
import net.one97.storefront.databinding.RecoScrollReminderBindingImpl;
import net.one97.storefront.databinding.RedirectPlaystoreBindingImpl;
import net.one97.storefront.databinding.SfBlueStripBindingImpl;
import net.one97.storefront.databinding.SfCustomDialogBindingImpl;
import net.one97.storefront.databinding.SfErrorLayoutBindingImpl;
import net.one97.storefront.databinding.SfFragmentBindingImpl;
import net.one97.storefront.databinding.SfGridPopupLayoutBindingImpl;
import net.one97.storefront.databinding.SfItemChartBindingImpl;
import net.one97.storefront.databinding.SfItemReviewsBindingImpl;
import net.one97.storefront.databinding.SfItemSmartIconButton3xnBindingImpl;
import net.one97.storefront.databinding.SfItemTiBindingImpl;
import net.one97.storefront.databinding.SfLayoutInfoBar2xBindingImpl;
import net.one97.storefront.databinding.SfLayoutInfoTickerBindingImpl;
import net.one97.storefront.databinding.SfLayoutMenuBindingImpl;
import net.one97.storefront.databinding.SfLytTabbed1FragmentBindingImpl;
import net.one97.storefront.databinding.SfNotificationPopupBindingImpl;
import net.one97.storefront.databinding.SfPrefetchedFragmentBindingImpl;
import net.one97.storefront.databinding.SfReferralContactItemBindingImpl;
import net.one97.storefront.databinding.SfReferralContactWidgetBindingImpl;
import net.one97.storefront.databinding.SfTabed1FragmentFilterRectBindingImpl;
import net.one97.storefront.databinding.SfsItemCarouselToiBindingImpl;
import net.one97.storefront.databinding.SmartCard2xnRootV3BindingImpl;
import net.one97.storefront.databinding.SmartCarouselCard2xnRootV1BindingImpl;
import net.one97.storefront.databinding.SmartGrid2xnRootBindingImpl;
import net.one97.storefront.databinding.SmartGroupGrid4xnRvBindingImpl;
import net.one97.storefront.databinding.SmartGroupGrid4xnRvV2BindingImpl;
import net.one97.storefront.databinding.SmartIconTickerNewBindingImpl;
import net.one97.storefront.databinding.StackedBannerItemBindingImpl;
import net.one97.storefront.databinding.Tabbed1FilterActivityBindingImpl;
import net.one97.storefront.databinding.Tabbed1FilterPriceDesignBBindingImpl;
import net.one97.storefront.databinding.Tabbed1GridItemNewBindingImpl;
import net.one97.storefront.databinding.Tabbed1ItemFilterBindingImpl;
import net.one97.storefront.databinding.Tabbed1ItemFilterListBindingImpl;
import net.one97.storefront.databinding.Tabbed1ItemSortBottomsheetBindingImpl;
import net.one97.storefront.databinding.Tabbed1ItemSortfilterDetailBindingImpl;
import net.one97.storefront.databinding.Tabbed1ListItemNewBindingImpl;
import net.one97.storefront.databinding.TabviewStickyHeaderBindingImpl;
import net.one97.storefront.databinding.TextHeaderBindingImpl;
import net.one97.storefront.databinding.TooltipPopupWindowBindingImpl;
import net.one97.storefront.databinding.TooltipPopupWindowItemBindingImpl;
import net.one97.storefront.databinding.UrgentCommsItemsBindingImpl;
import net.one97.storefront.databinding.WidgetHeaderLayoutBindingImpl;
import net.one97.storefront.databinding.WidgetHeaderLayoutV1BindingImpl;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class DataBinderMapperImpl extends N1vNRFSd {
    private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP;
    private static final int LAYOUT_ACTIVITYFLOATINGINTERSTETIAL = 1;
    private static final int LAYOUT_ACTIVITYINTERSTETIAL = 2;
    private static final int LAYOUT_ACTIVITYSFBROWSECATEGORY = 3;
    private static final int LAYOUT_ADSCAROUSEL13 = 4;
    private static final int LAYOUT_APPRATINGISSUECATEGORY = 5;
    private static final int LAYOUT_APPRATINGSTAR = 6;
    private static final int LAYOUT_BANNERFESTIVE = 7;
    private static final int LAYOUT_BOTTOMSHEETFRAGMENT = 8;
    private static final int LAYOUT_CARD2XNITEM = 9;
    private static final int LAYOUT_CAROUSEL13 = 10;
    private static final int LAYOUT_CAROUSELPORTRAITSMALLITEM = 11;
    private static final int LAYOUT_CAROUSELPORTRAITSMALLLAYOUT = 12;
    private static final int LAYOUT_CARTBOTTOMSHEET = 13;
    private static final int LAYOUT_CBACTIVEOFFERSVH = 14;
    private static final int LAYOUT_CBITEMACTIVEOFFER = 15;
    private static final int LAYOUT_CBITEMCLAIMOFFERS = 16;
    private static final int LAYOUT_CBITEMREDEEMOFFERS = 17;
    private static final int LAYOUT_CBPARENTCLAIMOFFERS = 18;
    private static final int LAYOUT_COMMONANIMATIONLAYOUT = 19;
    private static final int LAYOUT_FLOATINGNAVBOTTOMRV = 20;
    private static final int LAYOUT_FLOATINGNAVRV = 21;
    private static final int LAYOUT_FRAGMENTHSVARIANTBOTTOMSHEET = 22;
    private static final int LAYOUT_FRAGMENTINTERSTITIALBOTTOMSHEET = 23;
    private static final int LAYOUT_FRAGMENTREPORT = 24;
    private static final int LAYOUT_FRAGMENTREVIEW = 25;
    private static final int LAYOUT_FRAGMENTSECONDARYBNV = 26;
    private static final int LAYOUT_FRAGMENTSFBROWSECATEGORY = 28;
    private static final int LAYOUT_FRAGMENTSFPOPUPLANDING = 27;
    private static final int LAYOUT_FRAGMENTSMARTICONLIST = 29;
    private static final int LAYOUT_FRAGMENTVSVARIANTBOTTOMSHEET = 30;
    private static final int LAYOUT_GENERICOFFERSLAYOUT = 31;
    private static final int LAYOUT_GENERICOFFERSLISTITEM = 32;
    private static final int LAYOUT_HSVARIANTBOTTOMSHEETLISTITEM = 33;
    private static final int LAYOUT_ITEM1X3 = 34;
    private static final int LAYOUT_ITEM2X2 = 35;
    private static final int LAYOUT_ITEM2X2ROOT = 36;
    private static final int LAYOUT_ITEM2X2V3 = 37;
    private static final int LAYOUT_ITEMACTIONMODELTEXT = 38;
    private static final int LAYOUT_ITEMACTIONMODELTOGGLE = 39;
    private static final int LAYOUT_ITEMANIMATEDPILL = 40;
    private static final int LAYOUT_ITEMBANNER3XN = 41;
    private static final int LAYOUT_ITEMBANNER3XNHOME = 42;
    private static final int LAYOUT_ITEMBORDERCARDROOTRV = 43;
    private static final int LAYOUT_ITEMBORDERCARDROOTRVV1 = 44;
    private static final int LAYOUT_ITEMBUTTON3XN = 45;
    private static final int LAYOUT_ITEMCARD2XNT1V3 = 46;
    private static final int LAYOUT_ITEMCARD2XNT2V3 = 47;
    private static final int LAYOUT_ITEMCAROSELTWO = 48;
    private static final int LAYOUT_ITEMCAROUSEL13 = 49;
    private static final int LAYOUT_ITEMCAROUSELBS1 = 50;
    private static final int LAYOUT_ITEMCAROUSELBS1LOWDIMENSIONSIMAGECLASS = 51;
    private static final int LAYOUT_ITEMCAROUSELFOUR = 52;
    private static final int LAYOUT_ITEMCAROUSELFOURTICKER = 53;
    private static final int LAYOUT_ITEMCAROUSELONE = 54;
    private static final int LAYOUT_ITEMCOMBOREMINDER = 55;
    private static final int LAYOUT_ITEMCOMBOREMINDERCHILD = 56;
    private static final int LAYOUT_ITEMDEFAULT = 57;
    private static final int LAYOUT_ITEMFILTERLINEARRECT = 58;
    private static final int LAYOUT_ITEMFILTERRADIOBUTTON = 59;
    private static final int LAYOUT_ITEMFLOATINGNAVBOTTOM = 60;
    private static final int LAYOUT_ITEMFLOATINGNAVBOTTOMCENTER = 61;
    private static final int LAYOUT_ITEMFLOATINGNAVMULTI = 62;
    private static final int LAYOUT_ITEMFLOATINGNAVSCANQR = 63;
    private static final int LAYOUT_ITEMFULLWIDTHROOTRVSMALLTI = 64;
    private static final int LAYOUT_ITEMH1BANNER = 65;
    private static final int LAYOUT_ITEMH1BANNERSCROLL = 66;
    private static final int LAYOUT_ITEMH1FULLBANNER = 67;
    private static final int LAYOUT_ITEMICONSMARTREMAINDER = 68;
    private static final int LAYOUT_ITEMIMAGEBANNERCOMBO = 69;
    private static final int LAYOUT_ITEMIMAGEBANNERRECTCOMBO = 70;
    private static final int LAYOUT_ITEMLANDSCAPECAROUSEL = 71;
    private static final int LAYOUT_ITEMLANDSCAPECAROUSELV2 = 72;
    private static final int LAYOUT_ITEMLISTBIG = 73;
    private static final int LAYOUT_ITEMMARQUEE = 74;
    private static final int LAYOUT_ITEMMARQUEESEPARATOR = 75;
    private static final int LAYOUT_ITEMPILL = 76;
    private static final int LAYOUT_ITEMPORTRAIT3XN = 77;
    private static final int LAYOUT_ITEMPORTRAITCAROUSEL = 78;
    private static final int LAYOUT_ITEMRATING = 79;
    private static final int LAYOUT_ITEMRECO4XRV = 80;
    private static final int LAYOUT_ITEMRECODISMISSTEXT = 81;
    private static final int LAYOUT_ITEMRECOMMENDATIONBANNER = 84;
    private static final int LAYOUT_ITEMRECOMMENDATIONBANNERLARGEIMAGE = 85;
    private static final int LAYOUT_ITEMRECOSMARTREMAINDER = 82;
    private static final int LAYOUT_ITEMRECOSMARTREMAINDERV2 = 83;
    private static final int LAYOUT_ITEMROOTRVNEW = 86;
    private static final int LAYOUT_ITEMROOTRVV1 = 87;
    private static final int LAYOUT_ITEMROOTRVV2 = 88;
    private static final int LAYOUT_ITEMROW = 89;
    private static final int LAYOUT_ITEMRVWITHHEADERFOOTER = 90;
    private static final int LAYOUT_ITEMSEARCHWIDGET = 91;
    private static final int LAYOUT_ITEMSMARTCARDCAROUSEL = 92;
    private static final int LAYOUT_ITEMSMARTGRPGRID = 93;
    private static final int LAYOUT_ITEMSMARTGRPGRIDCOMBO = 94;
    private static final int LAYOUT_ITEMSMARTHEADERROOT = 95;
    private static final int LAYOUT_ITEMSMARTICONBUTTON = 96;
    private static final int LAYOUT_ITEMSMARTICONBUTTON2XN = 97;
    private static final int LAYOUT_ITEMSMARTICONBUTTON2XNROOT = 98;
    private static final int LAYOUT_ITEMSMARTICONGRID = 99;
    private static final int LAYOUT_ITEMSMARTICONHEADER = 100;
    private static final int LAYOUT_ITEMSMARTICONLIST = 101;
    private static final int LAYOUT_ITEMSMARTSTATUS4XN = 102;
    private static final int LAYOUT_ITEMSMARTSTATUSTI = 103;
    private static final int LAYOUT_ITEMSORTFILTERDETAIL = 104;
    private static final int LAYOUT_ITEMSQUAREBANNER = 105;
    private static final int LAYOUT_ITEMSQUARECARDCAROUSEL = 106;
    private static final int LAYOUT_ITEMSTATICCOMBONX2 = 107;
    private static final int LAYOUT_ITEMSTATICCOMBONX3 = 108;
    private static final int LAYOUT_ITEMTIPSMARTREMAINDER = 109;
    private static final int LAYOUT_ITEMVPH1BANNERHOME = 110;
    private static final int LAYOUT_LAYOUT1X3 = 111;
    private static final int LAYOUT_LAYOUTADDTOCART = 112;
    private static final int LAYOUT_LAYOUTBUTTON3X = 113;
    private static final int LAYOUT_LAYOUTBUTTON3XNRV = 114;
    private static final int LAYOUT_LAYOUTCATEGORYLISTITEM = 115;
    private static final int LAYOUT_LAYOUTCOMBOVERTICAL = 116;
    private static final int LAYOUT_LAYOUTCOMPOSE = 117;
    private static final int LAYOUT_LAYOUTEDITCART = 118;
    private static final int LAYOUT_LAYOUTHORIZONTALLIST = 119;
    private static final int LAYOUT_LAYOUTIFRAMEWEBVIEWCONTENT = 120;
    private static final int LAYOUT_LAYOUTITEMBUTTON3X = 121;
    private static final int LAYOUT_LAYOUTJOURNEYWIDGET = 122;
    private static final int LAYOUT_LAYOUTJOURNEYWIDGETV2 = 123;
    private static final int LAYOUT_LAYOUTLINELINKDISPLAYITEM = 124;
    private static final int LAYOUT_LAYOUTLINELISTDISPLAY = 125;
    private static final int LAYOUT_LAYOUTMULTILINECAROUSELRV = 126;
    private static final int LAYOUT_LAYOUTNORATINGREVIEWSAVAILABLE = 127;
    private static final int LAYOUT_LAYOUTRECENT = 128;
    private static final int LAYOUT_LAYOUTSFH5WIDGET = 129;
    private static final int LAYOUT_LAYOUTSFMENUITEM = 130;
    private static final int LAYOUT_LAYOUTSMARTCARDCAROUSEL = 131;
    private static final int LAYOUT_LAYOUTSMARTSTATUSCONGRATS = 132;
    private static final int LAYOUT_LAYOUTSQUARECARDCAROUSEL = 133;
    private static final int LAYOUT_LAYOUTSTACKEDBANNERLIST = 134;
    private static final int LAYOUT_LAYOUTTOGGLEBUTTON = 135;
    private static final int LAYOUT_LAYOUTWIDGETWITHBORDER = 136;
    private static final int LAYOUT_LAYOUTWIDGETWITHSEPARATOR = 137;
    private static final int LAYOUT_LYT4XNGRID = 138;
    private static final int LAYOUT_LYTAPPRATINGENTRYV3 = 139;
    private static final int LAYOUT_LYTAPPRATINGFEEDBACKV3 = 140;
    private static final int LAYOUT_LYTAPPRATINGSTARV2 = 141;
    private static final int LAYOUT_LYTBANNERITEM = 142;
    private static final int LAYOUT_LYTBUTTON2X = 143;
    private static final int LAYOUT_LYTCARD2XNCHILD = 144;
    private static final int LAYOUT_LYTCATEGORYSELECTED = 145;
    private static final int LAYOUT_LYTCOMBOFOOTER = 146;
    private static final int LAYOUT_LYTCOMBOTABLEBUTTON = 147;
    private static final int LAYOUT_LYTCOMBOTABLEPML = 148;
    private static final int LAYOUT_LYTCOMBOTABLEREMINDER = 149;
    private static final int LAYOUT_LYTCOMBOTABLEROOT = 150;
    private static final int LAYOUT_LYTCOMBOTI = 151;
    private static final int LAYOUT_LYTCUSTOMMENUVIEW = 152;
    private static final int LAYOUT_LYTCUSTOMSEEKBAR = 153;
    private static final int LAYOUT_LYTIFRAMEBANNER = 154;
    private static final int LAYOUT_LYTINLINERATING = 155;
    private static final int LAYOUT_LYTINPUTCTA = 156;
    private static final int LAYOUT_LYTITEMVIDEOPLAYER = 157;
    private static final int LAYOUT_LYTJOURNEYV2ROOT = 158;
    private static final int LAYOUT_LYTJWACTIVEITEM = 159;
    private static final int LAYOUT_LYTJWINACTIVEITEM = 160;
    private static final int LAYOUT_LYTLOTTIEINLINE = 161;
    private static final int LAYOUT_LYTMARQUEE = 162;
    private static final int LAYOUT_LYTPARENTSMARTSTATUS4XN = 163;
    private static final int LAYOUT_LYTREDIRECTPLAYSTOREV2 = 164;
    private static final int LAYOUT_LYTROOTACTIONWIDGET = 165;
    private static final int LAYOUT_LYTRV = 166;
    private static final int LAYOUT_LYTSCROLL4XN = 167;
    private static final int LAYOUT_LYTSCROLL4XNITEM = 168;
    private static final int LAYOUT_LYTSCROLL4XNV2ITEM = 169;
    private static final int LAYOUT_LYTSCROLLINDICATOR = 170;
    private static final int LAYOUT_LYTTABBED1 = 171;
    private static final int LAYOUT_LYTTHINBANNERSMALL = 172;
    private static final int LAYOUT_LYTTRAVELWIDGET = 173;
    private static final int LAYOUT_LYTTRAVELWIDGETITEM = 174;
    private static final int LAYOUT_LYTTRAVELWIDGETITEMHOTEL = 175;
    private static final int LAYOUT_LYTTRAVELWIDGETITEMSD = 176;
    private static final int LAYOUT_LYTURGENTCOMMS = 177;
    private static final int LAYOUT_LYTVIEWALLBOTTOM = 178;
    private static final int LAYOUT_LYTYOUTUBEVIDEOWIDGET = 179;
    private static final int LAYOUT_NEWITEMSMARTGRPGRID = 180;
    private static final int LAYOUT_OPTIMIZELYTROOTRV = 181;
    private static final int LAYOUT_PARENTSTANDARDRV = 182;
    private static final int LAYOUT_PARENTTHINBANNERRV = 183;
    private static final int LAYOUT_RATINGREVIEWFRAGMENT = 184;
    private static final int LAYOUT_RECOBOTTOMSHEET = 185;
    private static final int LAYOUT_RECOSCROLLREMINDER = 186;
    private static final int LAYOUT_REDIRECTPLAYSTORE = 187;
    private static final int LAYOUT_SFBLUESTRIP = 188;
    private static final int LAYOUT_SFCUSTOMDIALOG = 189;
    private static final int LAYOUT_SFERRORLAYOUT = 190;
    private static final int LAYOUT_SFFRAGMENT = 191;
    private static final int LAYOUT_SFGRIDPOPUPLAYOUT = 192;
    private static final int LAYOUT_SFITEMCHART = 193;
    private static final int LAYOUT_SFITEMREVIEWS = 194;
    private static final int LAYOUT_SFITEMSMARTICONBUTTON3XN = 195;
    private static final int LAYOUT_SFITEMTI = 196;
    private static final int LAYOUT_SFLAYOUTINFOBAR2X = 197;
    private static final int LAYOUT_SFLAYOUTINFOTICKER = 198;
    private static final int LAYOUT_SFLAYOUTMENU = 199;
    private static final int LAYOUT_SFLYTTABBED1FRAGMENT = 200;
    private static final int LAYOUT_SFNOTIFICATIONPOPUP = 201;
    private static final int LAYOUT_SFPREFETCHEDFRAGMENT = 202;
    private static final int LAYOUT_SFREFERRALCONTACTITEM = 203;
    private static final int LAYOUT_SFREFERRALCONTACTWIDGET = 204;
    private static final int LAYOUT_SFSITEMCAROUSELTOI = 206;
    private static final int LAYOUT_SFTABED1FRAGMENTFILTERRECT = 205;
    private static final int LAYOUT_SMARTCARD2XNROOTV3 = 207;
    private static final int LAYOUT_SMARTCAROUSELCARD2XNROOTV1 = 208;
    private static final int LAYOUT_SMARTGRID2XNROOT = 209;
    private static final int LAYOUT_SMARTGROUPGRID4XNRV = 210;
    private static final int LAYOUT_SMARTGROUPGRID4XNRVV2 = 211;
    private static final int LAYOUT_SMARTICONTICKERNEW = 212;
    private static final int LAYOUT_STACKEDBANNERITEM = 213;
    private static final int LAYOUT_TABBED1FILTERACTIVITY = 214;
    private static final int LAYOUT_TABBED1FILTERPRICEDESIGNB = 215;
    private static final int LAYOUT_TABBED1GRIDITEMNEW = 216;
    private static final int LAYOUT_TABBED1ITEMFILTER = 217;
    private static final int LAYOUT_TABBED1ITEMFILTERLIST = 218;
    private static final int LAYOUT_TABBED1ITEMSORTBOTTOMSHEET = 219;
    private static final int LAYOUT_TABBED1ITEMSORTFILTERDETAIL = 220;
    private static final int LAYOUT_TABBED1LISTITEMNEW = 221;
    private static final int LAYOUT_TABVIEWSTICKYHEADER = 222;
    private static final int LAYOUT_TEXTHEADER = 223;
    private static final int LAYOUT_TOOLTIPPOPUPWINDOW = 224;
    private static final int LAYOUT_TOOLTIPPOPUPWINDOWITEM = 225;
    private static final int LAYOUT_URGENTCOMMSITEMS = 226;
    private static final int LAYOUT_WIDGETHEADERLAYOUT = 227;
    private static final int LAYOUT_WIDGETHEADERLAYOUTV1 = 228;

    /* JADX INFO: compiled from: Obfuscated */
    public static class InnerBrLookup {
        static final SparseArray<String> sKeys;

        static {
            SparseArray<String> sparseArray = new SparseArray<>(108);
            sKeys = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "actionModel");
            sparseArray.put(2, "actualPos1");
            sparseArray.put(3, "actualPos2");
            sparseArray.put(4, "actualPos3");
            sparseArray.put(5, "actualPos4");
            sparseArray.put(6, "actualPos5");
            sparseArray.put(7, "actualPos6");
            sparseArray.put(8, "actualPos7");
            sparseArray.put(9, "actualPos8");
            sparseArray.put(10, "adapter");
            sparseArray.put(11, "avgRating");
            sparseArray.put(12, "category");
            sparseArray.put(13, "clickhandler");
            sparseArray.put(14, "cornerRadius");
            sparseArray.put(15, "customAction");
            sparseArray.put(16, "darkModeEnabled");
            sparseArray.put(17, "data");
            sparseArray.put(18, "dataModel");
            sparseArray.put(19, "defaultItemData");
            sparseArray.put(20, "dialogDataModel");
            sparseArray.put(21, "disableCTA");
            sparseArray.put(22, "disableImages");
            sparseArray.put(23, "dismissAction");
            sparseArray.put(24, "entityIdentifier");
            sparseArray.put(25, SFMiYa.TAG_ENTITY_TYPE);
            sparseArray.put(26, "expiryTime");
            sparseArray.put(27, "filterApplied");
            sparseArray.put(28, "following");
            sparseArray.put(29, "format");
            sparseArray.put(30, "fragment");
            sparseArray.put(31, "handle");
            sparseArray.put(32, "handler");
            sparseArray.put(33, "handlerVH");
            sparseArray.put(34, "headerWidget");
            sparseArray.put(35, "headerWidgetItem");
            sparseArray.put(36, "holder");
            sparseArray.put(37, "id");
            sparseArray.put(38, SFMiYa.KEY_CONTACT_IMAGEURL);
            sparseArray.put(39, "initialFrom");
            sparseArray.put(40, "initialTo");
            sparseArray.put(41, "isApplied");
            sparseArray.put(42, "isCollapsed");
            sparseArray.put(43, "isComplete");
            sparseArray.put(44, SFConstants.LEVEL_UP_IS_COMPLETED);
            sparseArray.put(45, "isFirstItem");
            sparseArray.put(46, "isLastItem");
            sparseArray.put(47, "isLeftTextBold");
            sparseArray.put(48, "isRightTextBold");
            sparseArray.put(49, "isSelected");
            sparseArray.put(50, "isSubView");
            sparseArray.put(51, TooltipItemAddressModel.TYPE_ITEM);
            sparseArray.put(52, "item1Model");
            sparseArray.put(53, "item2");
            sparseArray.put(54, "item2Model");
            sparseArray.put(55, "item3Model");
            sparseArray.put(56, "item4Model");
            sparseArray.put(57, "item5Model");
            sparseArray.put(58, "item6Model");
            sparseArray.put(59, "item7Model");
            sparseArray.put(60, "item8Model");
            sparseArray.put(61, "itemData");
            sparseArray.put(62, "itemSubtitle");
            sparseArray.put(63, "label");
            sparseArray.put(64, "layoutManager");
            sparseArray.put(65, "leftText");
            sparseArray.put(66, "leftview");
            sparseArray.put(67, "levelToRateCount");
            sparseArray.put(68, "listener");
            sparseArray.put(69, "longSubtitle");
            sparseArray.put(70, "mTitle");
            sparseArray.put(71, "mainView");
            sparseArray.put(72, "menuModel");
            sparseArray.put(73, "model");
            sparseArray.put(74, "name");
            sparseArray.put(75, "notificationActive");
            sparseArray.put(76, "offerTag");
            sparseArray.put(77, "pagerIndicatorVisibility");
            sparseArray.put(78, "position");
            sparseArray.put(79, "product");
            sparseArray.put(80, "rating");
            sparseArray.put(81, "ratingData");
            sparseArray.put(82, "ratingModel");
            sparseArray.put(83, "ratingTotal");
            sparseArray.put(84, "reccoVh");
            sparseArray.put(85, "redirect");
            sparseArray.put(86, "reviewDate");
            sparseArray.put(87, "reviewDetail");
            sparseArray.put(88, "rightText");
            sparseArray.put(89, "rightview");
            sparseArray.put(90, "rippleImage");
            sparseArray.put(91, "roundedImageCornerRadius");
            sparseArray.put(92, "seourl");
            sparseArray.put(93, "showMoreVisibility");
            sparseArray.put(94, "showRating");
            sparseArray.put(95, "showRatingBar");
            sparseArray.put(96, "spannableName");
            sparseArray.put(97, "spannableTitle");
            sparseArray.put(98, "starNumber");
            sparseArray.put(99, TooltipItemAddressModel.TYPE_SUBVIEW);
            sparseArray.put(100, "tickerText");
            sparseArray.put(101, "timerModel");
            sparseArray.put(102, "title");
            sparseArray.put(103, "totalRatings");
            sparseArray.put(104, "totalReview");
            sparseArray.put(105, "type");
            sparseArray.put(106, SFConstants.VIEW);
            sparseArray.put(107, "viewModel");
        }

        private InnerBrLookup() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class InnerLayoutIdLookup {
        static final HashMap<String, Integer> sKeys;

        static {
            HashMap<String, Integer> map = new HashMap<>(DataBinderMapperImpl.LAYOUT_WIDGETHEADERLAYOUTV1);
            sKeys = map;
            map.put("layout/activity_floating_interstetial_0", Integer.valueOf(R.layout.activity_floating_interstetial));
            map.put("layout/activity_interstetial_0", Integer.valueOf(R.layout.activity_interstetial));
            map.put("layout/activity_sfbrowse_category_0", Integer.valueOf(R.layout.activity_sfbrowse_category));
            map.put("layout/ads_carousel_1_3_0", Integer.valueOf(R.layout.ads_carousel_1_3));
            map.put("layout/app_rating_issue_category_0", Integer.valueOf(R.layout.app_rating_issue_category));
            map.put("layout/app_rating_star_0", Integer.valueOf(R.layout.app_rating_star));
            map.put("layout/banner_festive_0", Integer.valueOf(R.layout.banner_festive));
            map.put("layout/bottom_sheet_fragment_0", Integer.valueOf(R.layout.bottom_sheet_fragment));
            map.put("layout/card_2xn_item_0", Integer.valueOf(R.layout.card_2xn_item));
            map.put("layout/carousel_1_3_0", Integer.valueOf(R.layout.carousel_1_3));
            map.put("layout/carousel_portrait_small_item_0", Integer.valueOf(R.layout.carousel_portrait_small_item));
            map.put("layout/carousel_portrait_small_layout_0", Integer.valueOf(R.layout.carousel_portrait_small_layout));
            map.put("layout/cart_bottom_sheet_0", Integer.valueOf(R.layout.cart_bottom_sheet));
            map.put("layout/cb_active_offers_vh_0", Integer.valueOf(R.layout.cb_active_offers_vh));
            map.put("layout/cb_item_active_offer_0", Integer.valueOf(R.layout.cb_item_active_offer));
            map.put("layout/cb_item_claim_offers_0", Integer.valueOf(R.layout.cb_item_claim_offers));
            map.put("layout/cb_item_redeem_offers_0", Integer.valueOf(R.layout.cb_item_redeem_offers));
            map.put("layout/cb_parent_claim_offers_0", Integer.valueOf(R.layout.cb_parent_claim_offers));
            map.put("layout/common_animation_layout_0", Integer.valueOf(R.layout.common_animation_layout));
            map.put("layout/floating_nav_bottom_rv_0", Integer.valueOf(R.layout.floating_nav_bottom_rv));
            map.put("layout/floating_nav_rv_0", Integer.valueOf(R.layout.floating_nav_rv));
            map.put("layout/fragment_hs_variant_bottom_sheet_0", Integer.valueOf(R.layout.fragment_hs_variant_bottom_sheet));
            map.put("layout/fragment_interstitial_bottom_sheet_0", Integer.valueOf(R.layout.fragment_interstitial_bottom_sheet));
            map.put("layout/fragment_report_0", Integer.valueOf(R.layout.fragment_report));
            map.put("layout/fragment_review_0", Integer.valueOf(R.layout.fragment_review));
            map.put("layout/fragment_secondary_bnv_0", Integer.valueOf(R.layout.fragment_secondary_bnv));
            map.put("layout/fragment_sf_popup_landing_0", Integer.valueOf(R.layout.fragment_sf_popup_landing));
            map.put("layout/fragment_sfbrowse_category_0", Integer.valueOf(R.layout.fragment_sfbrowse_category));
            map.put("layout/fragment_smart_icon_list_0", Integer.valueOf(R.layout.fragment_smart_icon_list));
            map.put("layout/fragment_vs_variant_bottom_sheet_0", Integer.valueOf(R.layout.fragment_vs_variant_bottom_sheet));
            map.put("layout/generic_offers_layout_0", Integer.valueOf(R.layout.generic_offers_layout));
            map.put("layout/generic_offers_list_item_0", Integer.valueOf(R.layout.generic_offers_list_item));
            map.put("layout/hs_variant_bottom_sheet_list_item_0", Integer.valueOf(R.layout.hs_variant_bottom_sheet_list_item));
            map.put("layout/item_1x3_0", Integer.valueOf(R.layout.item_1x3));
            map.put("layout/item_2x2_0", Integer.valueOf(R.layout.item_2x2));
            map.put("layout/item_2x2_root_0", Integer.valueOf(R.layout.item_2x2_root));
            map.put("layout/item_2x2_v3_0", Integer.valueOf(R.layout.item_2x2_v3));
            map.put("layout/item_action_model_text_0", Integer.valueOf(R.layout.item_action_model_text));
            map.put("layout/item_action_model_toggle_0", Integer.valueOf(R.layout.item_action_model_toggle));
            map.put("layout/item_animated_pill_0", Integer.valueOf(R.layout.item_animated_pill));
            map.put("layout/item_banner_3xn_0", Integer.valueOf(R.layout.item_banner_3xn));
            map.put("layout/item_banner_3xn_home_0", Integer.valueOf(R.layout.item_banner_3xn_home));
            map.put("layout/item_border_card_root_rv_0", Integer.valueOf(R.layout.item_border_card_root_rv));
            map.put("layout/item_border_card_root_rv_v1_0", Integer.valueOf(R.layout.item_border_card_root_rv_v1));
            map.put("layout/item_button_3xn_0", Integer.valueOf(R.layout.item_button_3xn));
            map.put("layout/item_card_2xn_t1_v3_0", Integer.valueOf(R.layout.item_card_2xn_t1_v3));
            map.put("layout/item_card_2xn_t2_v3_0", Integer.valueOf(R.layout.item_card_2xn_t2_v3));
            map.put("layout/item_carosel_two_0", Integer.valueOf(R.layout.item_carosel_two));
            map.put("layout/item_carousel_1_3_0", Integer.valueOf(R.layout.item_carousel_1_3));
            map.put("layout/item_carousel_bs1_0", Integer.valueOf(R.layout.item_carousel_bs1));
            map.put("layout/item_carousel_bs1_low_dimensions_image_class_0", Integer.valueOf(R.layout.item_carousel_bs1_low_dimensions_image_class));
            map.put("layout/item_carousel_four_0", Integer.valueOf(R.layout.item_carousel_four));
            map.put("layout/item_carousel_four_ticker_0", Integer.valueOf(R.layout.item_carousel_four_ticker));
            map.put("layout/item_carousel_one_0", Integer.valueOf(R.layout.item_carousel_one));
            map.put("layout/item_combo_reminder_0", Integer.valueOf(R.layout.item_combo_reminder));
            map.put("layout/item_combo_reminder_child_0", Integer.valueOf(R.layout.item_combo_reminder_child));
            map.put("layout/item_default_0", Integer.valueOf(R.layout.item_default));
            map.put("layout/item_filter_linear_rect_0", Integer.valueOf(R.layout.item_filter_linear_rect));
            map.put("layout/item_filter_radio_button_0", Integer.valueOf(R.layout.item_filter_radio_button));
            map.put("layout/item_floating_nav_bottom_0", Integer.valueOf(R.layout.item_floating_nav_bottom));
            map.put("layout/item_floating_nav_bottom_center_0", Integer.valueOf(R.layout.item_floating_nav_bottom_center));
            map.put("layout/item_floating_nav_multi_0", Integer.valueOf(R.layout.item_floating_nav_multi));
            map.put("layout/item_floating_nav_scan_qr_0", Integer.valueOf(R.layout.item_floating_nav_scan_qr));
            map.put("layout/item_full_width_root_rv_small_ti_0", Integer.valueOf(R.layout.item_full_width_root_rv_small_ti));
            map.put("layout/item_h1_banner_0", Integer.valueOf(R.layout.item_h1_banner));
            map.put("layout/item_h1_banner_scroll_0", Integer.valueOf(R.layout.item_h1_banner_scroll));
            map.put("layout/item_h1_full_banner_0", Integer.valueOf(R.layout.item_h1_full_banner));
            map.put("layout/item_icon_smart_remainder_0", Integer.valueOf(R.layout.item_icon_smart_remainder));
            map.put("layout/item_image_banner_combo_0", Integer.valueOf(R.layout.item_image_banner_combo));
            map.put("layout/item_image_banner_rect_combo_0", Integer.valueOf(R.layout.item_image_banner_rect_combo));
            map.put("layout/item_landscape_carousel_0", Integer.valueOf(R.layout.item_landscape_carousel));
            map.put("layout/item_landscape_carousel_v2_0", Integer.valueOf(R.layout.item_landscape_carousel_v2));
            map.put("layout/item_list_big_0", Integer.valueOf(R.layout.item_list_big));
            map.put("layout/item_marquee_0", Integer.valueOf(R.layout.item_marquee));
            map.put("layout/item_marquee_separator_0", Integer.valueOf(R.layout.item_marquee_separator));
            map.put("layout/item_pill_0", Integer.valueOf(R.layout.item_pill));
            map.put("layout/item_portrait_3xn_0", Integer.valueOf(R.layout.item_portrait_3xn));
            map.put("layout/item_portrait_carousel_0", Integer.valueOf(R.layout.item_portrait_carousel));
            map.put("layout/item_rating_0", Integer.valueOf(R.layout.item_rating));
            map.put("layout/item_reco_4x_rv_0", Integer.valueOf(R.layout.item_reco_4x_rv));
            map.put("layout/item_reco_dismiss_text_0", Integer.valueOf(R.layout.item_reco_dismiss_text));
            map.put("layout/item_reco_smart_remainder_0", Integer.valueOf(R.layout.item_reco_smart_remainder));
            map.put("layout/item_reco_smart_remainder_v2_0", Integer.valueOf(R.layout.item_reco_smart_remainder_v2));
            map.put("layout/item_recommendation_banner_0", Integer.valueOf(R.layout.item_recommendation_banner));
            map.put("layout/item_recommendation_banner_large_image_0", Integer.valueOf(R.layout.item_recommendation_banner_large_image));
            map.put("layout/item_root_rv_new_0", Integer.valueOf(R.layout.item_root_rv_new));
            map.put("layout/item_root_rv_v1_0", Integer.valueOf(R.layout.item_root_rv_v1));
            map.put("layout/item_root_rv_v2_0", Integer.valueOf(R.layout.item_root_rv_v2));
            map.put("layout/item_row_0", Integer.valueOf(R.layout.item_row));
            map.put("layout/item_rv_with_header_footer_0", Integer.valueOf(R.layout.item_rv_with_header_footer));
            map.put("layout/item_search_widget_0", Integer.valueOf(R.layout.item_search_widget));
            map.put("layout/item_smart_card_carousel_0", Integer.valueOf(R.layout.item_smart_card_carousel));
            map.put("layout/item_smart_grp_grid_0", Integer.valueOf(R.layout.item_smart_grp_grid));
            map.put("layout/item_smart_grp_grid_combo_0", Integer.valueOf(R.layout.item_smart_grp_grid_combo));
            map.put("layout/item_smart_header_root_0", Integer.valueOf(R.layout.item_smart_header_root));
            map.put("layout/item_smart_icon_button_0", Integer.valueOf(R.layout.item_smart_icon_button));
            map.put("layout/item_smart_icon_button_2xn_0", Integer.valueOf(R.layout.item_smart_icon_button_2xn));
            map.put("layout/item_smart_icon_button_2xn_root_0", Integer.valueOf(R.layout.item_smart_icon_button_2xn_root));
            map.put("layout/item_smart_icon_grid_0", Integer.valueOf(R.layout.item_smart_icon_grid));
            map.put("layout/item_smart_icon_header_0", Integer.valueOf(R.layout.item_smart_icon_header));
            map.put("layout/item_smart_icon_list_0", Integer.valueOf(R.layout.item_smart_icon_list));
            map.put("layout/item_smart_status_4xn_0", Integer.valueOf(R.layout.item_smart_status_4xn));
            map.put("layout/item_smart_status_ti_0", Integer.valueOf(R.layout.item_smart_status_ti));
            map.put("layout/item_sortfilter_detail_0", Integer.valueOf(R.layout.item_sortfilter_detail));
            map.put("layout/item_square_banner_0", Integer.valueOf(R.layout.item_square_banner));
            map.put("layout/item_square_card_carousel_0", Integer.valueOf(R.layout.item_square_card_carousel));
            map.put("layout/item_static_combo_nx2_0", Integer.valueOf(R.layout.item_static_combo_nx2));
            map.put("layout/item_static_combo_nx3_0", Integer.valueOf(R.layout.item_static_combo_nx3));
            map.put("layout/item_tip_smart_remainder_0", Integer.valueOf(R.layout.item_tip_smart_remainder));
            map.put("layout/item_vp_h1_banner_home_0", Integer.valueOf(R.layout.item_vp_h1_banner_home));
            map.put("layout/layout_1x3_0", Integer.valueOf(R.layout.layout_1x3));
            map.put("layout/layout_add_to_cart_0", Integer.valueOf(R.layout.layout_add_to_cart));
            map.put("layout/layout_button_3x_0", Integer.valueOf(R.layout.layout_button_3x));
            map.put("layout/layout_button_3xn_rv_0", Integer.valueOf(R.layout.layout_button_3xn_rv));
            map.put("layout/layout_category_list_item_0", Integer.valueOf(R.layout.layout_category_list_item));
            map.put("layout/layout_combo_vertical_0", Integer.valueOf(R.layout.layout_combo_vertical));
            map.put("layout/layout_compose_0", Integer.valueOf(R.layout.layout_compose));
            map.put("layout/layout_edit_cart_0", Integer.valueOf(R.layout.layout_edit_cart));
            map.put("layout/layout_horizontal_list_0", Integer.valueOf(R.layout.layout_horizontal_list));
            map.put("layout/layout_iframe_webview_content_0", Integer.valueOf(R.layout.layout_iframe_webview_content));
            map.put("layout/layout_item_button_3x_0", Integer.valueOf(R.layout.layout_item_button_3x));
            map.put("layout/layout_journey_widget_0", Integer.valueOf(R.layout.layout_journey_widget));
            map.put("layout/layout_journey_widget_v2_0", Integer.valueOf(R.layout.layout_journey_widget_v2));
            map.put("layout/layout_line_link_display_item_0", Integer.valueOf(R.layout.layout_line_link_display_item));
            map.put("layout/layout_line_list_display_0", Integer.valueOf(R.layout.layout_line_list_display));
            map.put("layout/layout_multiline_carousel_rv_0", Integer.valueOf(R.layout.layout_multiline_carousel_rv));
            map.put("layout/layout_no_rating_reviews_available_0", Integer.valueOf(R.layout.layout_no_rating_reviews_available));
            map.put("layout/layout_recent_0", Integer.valueOf(R.layout.layout_recent));
            map.put("layout/layout_sf_h5_widget_0", Integer.valueOf(R.layout.layout_sf_h5_widget));
            map.put("layout/layout_sf_menu_item__0", Integer.valueOf(R.layout.layout_sf_menu_item_));
            map.put("layout/layout_smart_card_carousel_0", Integer.valueOf(R.layout.layout_smart_card_carousel));
            map.put("layout/layout_smart_status_congrats_0", Integer.valueOf(R.layout.layout_smart_status_congrats));
            map.put("layout/layout_square_card_carousel_0", Integer.valueOf(R.layout.layout_square_card_carousel));
            map.put("layout/layout_stacked_banner_list_0", Integer.valueOf(R.layout.layout_stacked_banner_list));
            map.put("layout/layout_toggle_button_0", Integer.valueOf(R.layout.layout_toggle_button));
            map.put("layout/layout_widget_with_border_0", Integer.valueOf(R.layout.layout_widget_with_border));
            map.put("layout/layout_widget_with_separator_0", Integer.valueOf(R.layout.layout_widget_with_separator));
            map.put("layout/lyt_4xn_grid_0", Integer.valueOf(R.layout.lyt_4xn_grid));
            map.put("layout/lyt_app_rating_entry_v3_0", Integer.valueOf(R.layout.lyt_app_rating_entry_v3));
            map.put("layout/lyt_app_rating_feedback_v3_0", Integer.valueOf(R.layout.lyt_app_rating_feedback_v3));
            map.put("layout/lyt_app_rating_star_v2_0", Integer.valueOf(R.layout.lyt_app_rating_star_v2));
            map.put("layout/lyt_banner_item_0", Integer.valueOf(R.layout.lyt_banner_item));
            map.put("layout/lyt_button_2x_0", Integer.valueOf(R.layout.lyt_button_2x));
            map.put("layout/lyt_card_2xn_child_0", Integer.valueOf(R.layout.lyt_card_2xn_child));
            map.put("layout/lyt_category_selected_0", Integer.valueOf(R.layout.lyt_category_selected));
            map.put("layout/lyt_combo_footer_0", Integer.valueOf(R.layout.lyt_combo_footer));
            map.put("layout/lyt_combo_table_button_0", Integer.valueOf(R.layout.lyt_combo_table_button));
            map.put("layout/lyt_combo_table_pml_0", Integer.valueOf(R.layout.lyt_combo_table_pml));
            map.put("layout/lyt_combo_table_reminder_0", Integer.valueOf(R.layout.lyt_combo_table_reminder));
            map.put("layout/lyt_combo_table_root_0", Integer.valueOf(R.layout.lyt_combo_table_root));
            map.put("layout/lyt_combo_ti_0", Integer.valueOf(R.layout.lyt_combo_ti));
            map.put("layout/lyt_custom_menu_view_0", Integer.valueOf(R.layout.lyt_custom_menu_view));
            map.put("layout/lyt_custom_seekbar_0", Integer.valueOf(R.layout.lyt_custom_seekbar));
            map.put("layout/lyt_iframe_banner_0", Integer.valueOf(R.layout.lyt_iframe_banner));
            map.put("layout/lyt_inline_rating_0", Integer.valueOf(R.layout.lyt_inline_rating));
            map.put("layout/lyt_input_cta_0", Integer.valueOf(R.layout.lyt_input_cta));
            map.put("layout/lyt_item_video_player_0", Integer.valueOf(R.layout.lyt_item_video_player));
            map.put("layout/lyt_journey_v2_root_0", Integer.valueOf(R.layout.lyt_journey_v2_root));
            map.put("layout/lyt_jw_active_item_0", Integer.valueOf(R.layout.lyt_jw_active_item));
            map.put("layout/lyt_jw_inactive_item_0", Integer.valueOf(R.layout.lyt_jw_inactive_item));
            map.put("layout/lyt_lottie_inline_0", Integer.valueOf(R.layout.lyt_lottie_inline));
            map.put("layout/lyt_marquee_0", Integer.valueOf(R.layout.lyt_marquee));
            map.put("layout/lyt_parent_smart_status_4xn_0", Integer.valueOf(R.layout.lyt_parent_smart_status_4xn));
            map.put("layout/lyt_redirect_playstore_v2_0", Integer.valueOf(R.layout.lyt_redirect_playstore_v2));
            map.put("layout/lyt_root_action_widget_0", Integer.valueOf(R.layout.lyt_root_action_widget));
            map.put("layout/lyt_rv_0", Integer.valueOf(R.layout.lyt_rv));
            map.put("layout/lyt_scroll_4xn_0", Integer.valueOf(R.layout.lyt_scroll_4xn));
            map.put("layout/lyt_scroll_4xn_item_0", Integer.valueOf(R.layout.lyt_scroll_4xn_item));
            map.put("layout/lyt_scroll_4xn_v2_item_0", Integer.valueOf(R.layout.lyt_scroll_4xn_v2_item));
            map.put("layout/lyt_scroll_indicator_0", Integer.valueOf(R.layout.lyt_scroll_indicator));
            map.put("layout/lyt_tabbed1_0", Integer.valueOf(R.layout.lyt_tabbed1));
            map.put("layout/lyt_thin_banner_small_0", Integer.valueOf(R.layout.lyt_thin_banner_small));
            map.put("layout/lyt_travel_widget_0", Integer.valueOf(R.layout.lyt_travel_widget));
            map.put("layout/lyt_travel_widget_item_0", Integer.valueOf(R.layout.lyt_travel_widget_item));
            map.put("layout/lyt_travel_widget_item_hotel_0", Integer.valueOf(R.layout.lyt_travel_widget_item_hotel));
            map.put("layout/lyt_travel_widget_item_sd_0", Integer.valueOf(R.layout.lyt_travel_widget_item_sd));
            map.put("layout/lyt_urgent_comms_0", Integer.valueOf(R.layout.lyt_urgent_comms));
            map.put("layout/lyt_view_all_bottom_0", Integer.valueOf(R.layout.lyt_view_all_bottom));
            map.put("layout/lyt_youtube_video_widget_0", Integer.valueOf(R.layout.lyt_youtube_video_widget));
            map.put("layout/new_item_smart_grp_grid_0", Integer.valueOf(R.layout.new_item_smart_grp_grid));
            map.put("layout/optimize_lyt_root_rv_0", Integer.valueOf(R.layout.optimize_lyt_root_rv));
            map.put("layout/parent_standard_rv_0", Integer.valueOf(R.layout.parent_standard_rv));
            map.put("layout/parent_thin_banner_rv_0", Integer.valueOf(R.layout.parent_thin_banner_rv));
            map.put("layout/rating_review_fragment_0", Integer.valueOf(R.layout.rating_review_fragment));
            map.put("layout/reco_bottom_sheet_0", Integer.valueOf(R.layout.reco_bottom_sheet));
            map.put("layout/reco_scroll_reminder_0", Integer.valueOf(R.layout.reco_scroll_reminder));
            map.put("layout/redirect_playstore_0", Integer.valueOf(R.layout.redirect_playstore));
            map.put("layout/sf_blue_strip_0", Integer.valueOf(R.layout.sf_blue_strip));
            map.put("layout/sf_custom_dialog_0", Integer.valueOf(R.layout.sf_custom_dialog));
            map.put("layout/sf_error_layout_0", Integer.valueOf(R.layout.sf_error_layout));
            map.put("layout/sf_fragment_0", Integer.valueOf(R.layout.sf_fragment));
            map.put("layout/sf_grid_popup_layout_0", Integer.valueOf(R.layout.sf_grid_popup_layout));
            map.put("layout/sf_item_chart_0", Integer.valueOf(R.layout.sf_item_chart));
            map.put("layout/sf_item_reviews_0", Integer.valueOf(R.layout.sf_item_reviews));
            map.put("layout/sf_item_smart_icon_button_3xn_0", Integer.valueOf(R.layout.sf_item_smart_icon_button_3xn));
            map.put("layout/sf_item_ti_0", Integer.valueOf(R.layout.sf_item_ti));
            map.put("layout/sf_layout_info_bar_2x_0", Integer.valueOf(R.layout.sf_layout_info_bar_2x));
            map.put("layout/sf_layout_info_ticker_0", Integer.valueOf(R.layout.sf_layout_info_ticker));
            map.put("layout/sf_layout_menu_0", Integer.valueOf(R.layout.sf_layout_menu));
            map.put("layout/sf_lyt_tabbed1_fragment_0", Integer.valueOf(R.layout.sf_lyt_tabbed1_fragment));
            map.put("layout/sf_notification_popup_0", Integer.valueOf(R.layout.sf_notification_popup));
            map.put("layout/sf_prefetched_fragment_0", Integer.valueOf(R.layout.sf_prefetched_fragment));
            map.put("layout/sf_referral_contact_item_0", Integer.valueOf(R.layout.sf_referral_contact_item));
            map.put("layout/sf_referral_contact_widget_0", Integer.valueOf(R.layout.sf_referral_contact_widget));
            map.put("layout/sf_tabed1_fragment_filter_rect_0", Integer.valueOf(R.layout.sf_tabed1_fragment_filter_rect));
            map.put("layout/sfs_item_carousel_toi_0", Integer.valueOf(R.layout.sfs_item_carousel_toi));
            map.put("layout/smart_card_2xn_root_v3_0", Integer.valueOf(R.layout.smart_card_2xn_root_v3));
            map.put("layout/smart_carousel_card_2xn_root_v1_0", Integer.valueOf(R.layout.smart_carousel_card_2xn_root_v1));
            map.put("layout/smart_grid_2xn_root_0", Integer.valueOf(R.layout.smart_grid_2xn_root));
            map.put("layout/smart_group_grid_4xn_rv_0", Integer.valueOf(R.layout.smart_group_grid_4xn_rv));
            map.put("layout/smart_group_grid_4xn_rv_v2_0", Integer.valueOf(R.layout.smart_group_grid_4xn_rv_v2));
            map.put("layout/smart_icon_ticker_new_0", Integer.valueOf(R.layout.smart_icon_ticker_new));
            map.put("layout/stacked_banner_item_0", Integer.valueOf(R.layout.stacked_banner_item));
            map.put("layout/tabbed1_filter_activity_0", Integer.valueOf(R.layout.tabbed1_filter_activity));
            map.put("layout/tabbed1_filter_price_design_b_0", Integer.valueOf(R.layout.tabbed1_filter_price_design_b));
            map.put("layout/tabbed1_grid_item_new_0", Integer.valueOf(R.layout.tabbed1_grid_item_new));
            map.put("layout/tabbed1_item_filter_0", Integer.valueOf(R.layout.tabbed1_item_filter));
            map.put("layout/tabbed1_item_filter_list_0", Integer.valueOf(R.layout.tabbed1_item_filter_list));
            map.put("layout/tabbed1_item_sort_bottomsheet_0", Integer.valueOf(R.layout.tabbed1_item_sort_bottomsheet));
            map.put("layout/tabbed1_item_sortfilter_detail_0", Integer.valueOf(R.layout.tabbed1_item_sortfilter_detail));
            map.put("layout/tabbed1_list_item_new_0", Integer.valueOf(R.layout.tabbed1_list_item_new));
            map.put("layout/tabview_sticky_header_0", Integer.valueOf(R.layout.tabview_sticky_header));
            map.put("layout/text_header_0", Integer.valueOf(R.layout.text_header));
            map.put("layout/tooltip_popup_window_0", Integer.valueOf(R.layout.tooltip_popup_window));
            map.put("layout/tooltip_popup_window_item_0", Integer.valueOf(R.layout.tooltip_popup_window_item));
            map.put("layout/urgent_comms_items_0", Integer.valueOf(R.layout.urgent_comms_items));
            map.put("layout/widget_header_layout_0", Integer.valueOf(R.layout.widget_header_layout));
            map.put("layout/widget_header_layout_v1_0", Integer.valueOf(R.layout.widget_header_layout_v1));
        }

        private InnerLayoutIdLookup() {
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(LAYOUT_WIDGETHEADERLAYOUTV1);
        INTERNAL_LAYOUT_ID_LOOKUP = sparseIntArray;
        sparseIntArray.put(R.layout.activity_floating_interstetial, 1);
        sparseIntArray.put(R.layout.activity_interstetial, 2);
        sparseIntArray.put(R.layout.activity_sfbrowse_category, 3);
        sparseIntArray.put(R.layout.ads_carousel_1_3, 4);
        sparseIntArray.put(R.layout.app_rating_issue_category, 5);
        sparseIntArray.put(R.layout.app_rating_star, 6);
        sparseIntArray.put(R.layout.banner_festive, 7);
        sparseIntArray.put(R.layout.bottom_sheet_fragment, 8);
        sparseIntArray.put(R.layout.card_2xn_item, 9);
        sparseIntArray.put(R.layout.carousel_1_3, 10);
        sparseIntArray.put(R.layout.carousel_portrait_small_item, 11);
        sparseIntArray.put(R.layout.carousel_portrait_small_layout, 12);
        sparseIntArray.put(R.layout.cart_bottom_sheet, 13);
        sparseIntArray.put(R.layout.cb_active_offers_vh, 14);
        sparseIntArray.put(R.layout.cb_item_active_offer, 15);
        sparseIntArray.put(R.layout.cb_item_claim_offers, 16);
        sparseIntArray.put(R.layout.cb_item_redeem_offers, 17);
        sparseIntArray.put(R.layout.cb_parent_claim_offers, 18);
        sparseIntArray.put(R.layout.common_animation_layout, 19);
        sparseIntArray.put(R.layout.floating_nav_bottom_rv, 20);
        sparseIntArray.put(R.layout.floating_nav_rv, 21);
        sparseIntArray.put(R.layout.fragment_hs_variant_bottom_sheet, 22);
        sparseIntArray.put(R.layout.fragment_interstitial_bottom_sheet, 23);
        sparseIntArray.put(R.layout.fragment_report, 24);
        sparseIntArray.put(R.layout.fragment_review, 25);
        sparseIntArray.put(R.layout.fragment_secondary_bnv, 26);
        sparseIntArray.put(R.layout.fragment_sf_popup_landing, 27);
        sparseIntArray.put(R.layout.fragment_sfbrowse_category, 28);
        sparseIntArray.put(R.layout.fragment_smart_icon_list, 29);
        sparseIntArray.put(R.layout.fragment_vs_variant_bottom_sheet, 30);
        sparseIntArray.put(R.layout.generic_offers_layout, 31);
        sparseIntArray.put(R.layout.generic_offers_list_item, 32);
        sparseIntArray.put(R.layout.hs_variant_bottom_sheet_list_item, 33);
        sparseIntArray.put(R.layout.item_1x3, 34);
        sparseIntArray.put(R.layout.item_2x2, 35);
        sparseIntArray.put(R.layout.item_2x2_root, 36);
        sparseIntArray.put(R.layout.item_2x2_v3, 37);
        sparseIntArray.put(R.layout.item_action_model_text, 38);
        sparseIntArray.put(R.layout.item_action_model_toggle, 39);
        sparseIntArray.put(R.layout.item_animated_pill, 40);
        sparseIntArray.put(R.layout.item_banner_3xn, 41);
        sparseIntArray.put(R.layout.item_banner_3xn_home, 42);
        sparseIntArray.put(R.layout.item_border_card_root_rv, 43);
        sparseIntArray.put(R.layout.item_border_card_root_rv_v1, 44);
        sparseIntArray.put(R.layout.item_button_3xn, 45);
        sparseIntArray.put(R.layout.item_card_2xn_t1_v3, 46);
        sparseIntArray.put(R.layout.item_card_2xn_t2_v3, 47);
        sparseIntArray.put(R.layout.item_carosel_two, 48);
        sparseIntArray.put(R.layout.item_carousel_1_3, 49);
        sparseIntArray.put(R.layout.item_carousel_bs1, 50);
        sparseIntArray.put(R.layout.item_carousel_bs1_low_dimensions_image_class, 51);
        sparseIntArray.put(R.layout.item_carousel_four, 52);
        sparseIntArray.put(R.layout.item_carousel_four_ticker, 53);
        sparseIntArray.put(R.layout.item_carousel_one, 54);
        sparseIntArray.put(R.layout.item_combo_reminder, 55);
        sparseIntArray.put(R.layout.item_combo_reminder_child, 56);
        sparseIntArray.put(R.layout.item_default, 57);
        sparseIntArray.put(R.layout.item_filter_linear_rect, 58);
        sparseIntArray.put(R.layout.item_filter_radio_button, 59);
        sparseIntArray.put(R.layout.item_floating_nav_bottom, 60);
        sparseIntArray.put(R.layout.item_floating_nav_bottom_center, 61);
        sparseIntArray.put(R.layout.item_floating_nav_multi, 62);
        sparseIntArray.put(R.layout.item_floating_nav_scan_qr, 63);
        sparseIntArray.put(R.layout.item_full_width_root_rv_small_ti, 64);
        sparseIntArray.put(R.layout.item_h1_banner, 65);
        sparseIntArray.put(R.layout.item_h1_banner_scroll, 66);
        sparseIntArray.put(R.layout.item_h1_full_banner, 67);
        sparseIntArray.put(R.layout.item_icon_smart_remainder, 68);
        sparseIntArray.put(R.layout.item_image_banner_combo, 69);
        sparseIntArray.put(R.layout.item_image_banner_rect_combo, 70);
        sparseIntArray.put(R.layout.item_landscape_carousel, 71);
        sparseIntArray.put(R.layout.item_landscape_carousel_v2, 72);
        sparseIntArray.put(R.layout.item_list_big, 73);
        sparseIntArray.put(R.layout.item_marquee, 74);
        sparseIntArray.put(R.layout.item_marquee_separator, 75);
        sparseIntArray.put(R.layout.item_pill, 76);
        sparseIntArray.put(R.layout.item_portrait_3xn, 77);
        sparseIntArray.put(R.layout.item_portrait_carousel, 78);
        sparseIntArray.put(R.layout.item_rating, 79);
        sparseIntArray.put(R.layout.item_reco_4x_rv, 80);
        sparseIntArray.put(R.layout.item_reco_dismiss_text, 81);
        sparseIntArray.put(R.layout.item_reco_smart_remainder, 82);
        sparseIntArray.put(R.layout.item_reco_smart_remainder_v2, 83);
        sparseIntArray.put(R.layout.item_recommendation_banner, 84);
        sparseIntArray.put(R.layout.item_recommendation_banner_large_image, 85);
        sparseIntArray.put(R.layout.item_root_rv_new, 86);
        sparseIntArray.put(R.layout.item_root_rv_v1, 87);
        sparseIntArray.put(R.layout.item_root_rv_v2, 88);
        sparseIntArray.put(R.layout.item_row, 89);
        sparseIntArray.put(R.layout.item_rv_with_header_footer, 90);
        sparseIntArray.put(R.layout.item_search_widget, 91);
        sparseIntArray.put(R.layout.item_smart_card_carousel, 92);
        sparseIntArray.put(R.layout.item_smart_grp_grid, 93);
        sparseIntArray.put(R.layout.item_smart_grp_grid_combo, 94);
        sparseIntArray.put(R.layout.item_smart_header_root, 95);
        sparseIntArray.put(R.layout.item_smart_icon_button, 96);
        sparseIntArray.put(R.layout.item_smart_icon_button_2xn, 97);
        sparseIntArray.put(R.layout.item_smart_icon_button_2xn_root, 98);
        sparseIntArray.put(R.layout.item_smart_icon_grid, 99);
        sparseIntArray.put(R.layout.item_smart_icon_header, 100);
        sparseIntArray.put(R.layout.item_smart_icon_list, 101);
        sparseIntArray.put(R.layout.item_smart_status_4xn, 102);
        sparseIntArray.put(R.layout.item_smart_status_ti, 103);
        sparseIntArray.put(R.layout.item_sortfilter_detail, 104);
        sparseIntArray.put(R.layout.item_square_banner, 105);
        sparseIntArray.put(R.layout.item_square_card_carousel, 106);
        sparseIntArray.put(R.layout.item_static_combo_nx2, 107);
        sparseIntArray.put(R.layout.item_static_combo_nx3, 108);
        sparseIntArray.put(R.layout.item_tip_smart_remainder, 109);
        sparseIntArray.put(R.layout.item_vp_h1_banner_home, 110);
        sparseIntArray.put(R.layout.layout_1x3, 111);
        sparseIntArray.put(R.layout.layout_add_to_cart, 112);
        sparseIntArray.put(R.layout.layout_button_3x, 113);
        sparseIntArray.put(R.layout.layout_button_3xn_rv, 114);
        sparseIntArray.put(R.layout.layout_category_list_item, 115);
        sparseIntArray.put(R.layout.layout_combo_vertical, 116);
        sparseIntArray.put(R.layout.layout_compose, 117);
        sparseIntArray.put(R.layout.layout_edit_cart, 118);
        sparseIntArray.put(R.layout.layout_horizontal_list, 119);
        sparseIntArray.put(R.layout.layout_iframe_webview_content, 120);
        sparseIntArray.put(R.layout.layout_item_button_3x, 121);
        sparseIntArray.put(R.layout.layout_journey_widget, 122);
        sparseIntArray.put(R.layout.layout_journey_widget_v2, 123);
        sparseIntArray.put(R.layout.layout_line_link_display_item, 124);
        sparseIntArray.put(R.layout.layout_line_list_display, 125);
        sparseIntArray.put(R.layout.layout_multiline_carousel_rv, 126);
        sparseIntArray.put(R.layout.layout_no_rating_reviews_available, 127);
        sparseIntArray.put(R.layout.layout_recent, 128);
        sparseIntArray.put(R.layout.layout_sf_h5_widget, 129);
        sparseIntArray.put(R.layout.layout_sf_menu_item_, 130);
        sparseIntArray.put(R.layout.layout_smart_card_carousel, 131);
        sparseIntArray.put(R.layout.layout_smart_status_congrats, 132);
        sparseIntArray.put(R.layout.layout_square_card_carousel, 133);
        sparseIntArray.put(R.layout.layout_stacked_banner_list, 134);
        sparseIntArray.put(R.layout.layout_toggle_button, 135);
        sparseIntArray.put(R.layout.layout_widget_with_border, 136);
        sparseIntArray.put(R.layout.layout_widget_with_separator, 137);
        sparseIntArray.put(R.layout.lyt_4xn_grid, 138);
        sparseIntArray.put(R.layout.lyt_app_rating_entry_v3, 139);
        sparseIntArray.put(R.layout.lyt_app_rating_feedback_v3, 140);
        sparseIntArray.put(R.layout.lyt_app_rating_star_v2, 141);
        sparseIntArray.put(R.layout.lyt_banner_item, 142);
        sparseIntArray.put(R.layout.lyt_button_2x, 143);
        sparseIntArray.put(R.layout.lyt_card_2xn_child, 144);
        sparseIntArray.put(R.layout.lyt_category_selected, LAYOUT_LYTCATEGORYSELECTED);
        sparseIntArray.put(R.layout.lyt_combo_footer, LAYOUT_LYTCOMBOFOOTER);
        sparseIntArray.put(R.layout.lyt_combo_table_button, LAYOUT_LYTCOMBOTABLEBUTTON);
        sparseIntArray.put(R.layout.lyt_combo_table_pml, LAYOUT_LYTCOMBOTABLEPML);
        sparseIntArray.put(R.layout.lyt_combo_table_reminder, 149);
        sparseIntArray.put(R.layout.lyt_combo_table_root, 150);
        sparseIntArray.put(R.layout.lyt_combo_ti, 151);
        sparseIntArray.put(R.layout.lyt_custom_menu_view, 152);
        sparseIntArray.put(R.layout.lyt_custom_seekbar, 153);
        sparseIntArray.put(R.layout.lyt_iframe_banner, 154);
        sparseIntArray.put(R.layout.lyt_inline_rating, 155);
        sparseIntArray.put(R.layout.lyt_input_cta, 156);
        sparseIntArray.put(R.layout.lyt_item_video_player, 157);
        sparseIntArray.put(R.layout.lyt_journey_v2_root, 158);
        sparseIntArray.put(R.layout.lyt_jw_active_item, 159);
        sparseIntArray.put(R.layout.lyt_jw_inactive_item, 160);
        sparseIntArray.put(R.layout.lyt_lottie_inline, 161);
        sparseIntArray.put(R.layout.lyt_marquee, LAYOUT_LYTMARQUEE);
        sparseIntArray.put(R.layout.lyt_parent_smart_status_4xn, 163);
        sparseIntArray.put(R.layout.lyt_redirect_playstore_v2, 164);
        sparseIntArray.put(R.layout.lyt_root_action_widget, LAYOUT_LYTROOTACTIONWIDGET);
        sparseIntArray.put(R.layout.lyt_rv, LAYOUT_LYTRV);
        sparseIntArray.put(R.layout.lyt_scroll_4xn, LAYOUT_LYTSCROLL4XN);
        sparseIntArray.put(R.layout.lyt_scroll_4xn_item, 168);
        sparseIntArray.put(R.layout.lyt_scroll_4xn_v2_item, LAYOUT_LYTSCROLL4XNV2ITEM);
        sparseIntArray.put(R.layout.lyt_scroll_indicator, LAYOUT_LYTSCROLLINDICATOR);
        sparseIntArray.put(R.layout.lyt_tabbed1, LAYOUT_LYTTABBED1);
        sparseIntArray.put(R.layout.lyt_thin_banner_small, LAYOUT_LYTTHINBANNERSMALL);
        sparseIntArray.put(R.layout.lyt_travel_widget, LAYOUT_LYTTRAVELWIDGET);
        sparseIntArray.put(R.layout.lyt_travel_widget_item, LAYOUT_LYTTRAVELWIDGETITEM);
        sparseIntArray.put(R.layout.lyt_travel_widget_item_hotel, LAYOUT_LYTTRAVELWIDGETITEMHOTEL);
        sparseIntArray.put(R.layout.lyt_travel_widget_item_sd, 176);
        sparseIntArray.put(R.layout.lyt_urgent_comms, LAYOUT_LYTURGENTCOMMS);
        sparseIntArray.put(R.layout.lyt_view_all_bottom, LAYOUT_LYTVIEWALLBOTTOM);
        sparseIntArray.put(R.layout.lyt_youtube_video_widget, LAYOUT_LYTYOUTUBEVIDEOWIDGET);
        sparseIntArray.put(R.layout.new_item_smart_grp_grid, LAYOUT_NEWITEMSMARTGRPGRID);
        sparseIntArray.put(R.layout.optimize_lyt_root_rv, LAYOUT_OPTIMIZELYTROOTRV);
        sparseIntArray.put(R.layout.parent_standard_rv, LAYOUT_PARENTSTANDARDRV);
        sparseIntArray.put(R.layout.parent_thin_banner_rv, LAYOUT_PARENTTHINBANNERRV);
        sparseIntArray.put(R.layout.rating_review_fragment, LAYOUT_RATINGREVIEWFRAGMENT);
        sparseIntArray.put(R.layout.reco_bottom_sheet, LAYOUT_RECOBOTTOMSHEET);
        sparseIntArray.put(R.layout.reco_scroll_reminder, LAYOUT_RECOSCROLLREMINDER);
        sparseIntArray.put(R.layout.redirect_playstore, 187);
        sparseIntArray.put(R.layout.sf_blue_strip, LAYOUT_SFBLUESTRIP);
        sparseIntArray.put(R.layout.sf_custom_dialog, 189);
        sparseIntArray.put(R.layout.sf_error_layout, LAYOUT_SFERRORLAYOUT);
        sparseIntArray.put(R.layout.sf_fragment, LAYOUT_SFFRAGMENT);
        sparseIntArray.put(R.layout.sf_grid_popup_layout, 192);
        sparseIntArray.put(R.layout.sf_item_chart, LAYOUT_SFITEMCHART);
        sparseIntArray.put(R.layout.sf_item_reviews, LAYOUT_SFITEMREVIEWS);
        sparseIntArray.put(R.layout.sf_item_smart_icon_button_3xn, LAYOUT_SFITEMSMARTICONBUTTON3XN);
        sparseIntArray.put(R.layout.sf_item_ti, LAYOUT_SFITEMTI);
        sparseIntArray.put(R.layout.sf_layout_info_bar_2x, LAYOUT_SFLAYOUTINFOBAR2X);
        sparseIntArray.put(R.layout.sf_layout_info_ticker, 198);
        sparseIntArray.put(R.layout.sf_layout_menu, 199);
        sparseIntArray.put(R.layout.sf_lyt_tabbed1_fragment, 200);
        sparseIntArray.put(R.layout.sf_notification_popup, 201);
        sparseIntArray.put(R.layout.sf_prefetched_fragment, 202);
        sparseIntArray.put(R.layout.sf_referral_contact_item, 203);
        sparseIntArray.put(R.layout.sf_referral_contact_widget, 204);
        sparseIntArray.put(R.layout.sf_tabed1_fragment_filter_rect, 205);
        sparseIntArray.put(R.layout.sfs_item_carousel_toi, 206);
        sparseIntArray.put(R.layout.smart_card_2xn_root_v3, 207);
        sparseIntArray.put(R.layout.smart_carousel_card_2xn_root_v1, 208);
        sparseIntArray.put(R.layout.smart_grid_2xn_root, LAYOUT_SMARTGRID2XNROOT);
        sparseIntArray.put(R.layout.smart_group_grid_4xn_rv, 210);
        sparseIntArray.put(R.layout.smart_group_grid_4xn_rv_v2, 211);
        sparseIntArray.put(R.layout.smart_icon_ticker_new, 212);
        sparseIntArray.put(R.layout.stacked_banner_item, 213);
        sparseIntArray.put(R.layout.tabbed1_filter_activity, 214);
        sparseIntArray.put(R.layout.tabbed1_filter_price_design_b, 215);
        sparseIntArray.put(R.layout.tabbed1_grid_item_new, LAYOUT_TABBED1GRIDITEMNEW);
        sparseIntArray.put(R.layout.tabbed1_item_filter, LAYOUT_TABBED1ITEMFILTER);
        sparseIntArray.put(R.layout.tabbed1_item_filter_list, LAYOUT_TABBED1ITEMFILTERLIST);
        sparseIntArray.put(R.layout.tabbed1_item_sort_bottomsheet, LAYOUT_TABBED1ITEMSORTBOTTOMSHEET);
        sparseIntArray.put(R.layout.tabbed1_item_sortfilter_detail, 220);
        sparseIntArray.put(R.layout.tabbed1_list_item_new, 221);
        sparseIntArray.put(R.layout.tabview_sticky_header, 222);
        sparseIntArray.put(R.layout.text_header, 223);
        sparseIntArray.put(R.layout.tooltip_popup_window, 224);
        sparseIntArray.put(R.layout.tooltip_popup_window_item, 225);
        sparseIntArray.put(R.layout.urgent_comms_items, LAYOUT_URGENTCOMMSITEMS);
        sparseIntArray.put(R.layout.widget_header_layout, LAYOUT_WIDGETHEADERLAYOUT);
        sparseIntArray.put(R.layout.widget_header_layout_v1, LAYOUT_WIDGETHEADERLAYOUTV1);
    }

    private final VI3TfJlk internalGetViewDataBinding0(XbU7b xbU7b, View view, int i10, Object obj) {
        switch (i10) {
            case 1:
                if ("layout/activity_floating_interstetial_0".equals(obj)) {
                    return new ActivityFloatingInterstetialBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for activity_floating_interstetial is invalid. Received: " + obj);
            case 2:
                if ("layout/activity_interstetial_0".equals(obj)) {
                    return new ActivityInterstetialBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for activity_interstetial is invalid. Received: " + obj);
            case 3:
                if ("layout/activity_sfbrowse_category_0".equals(obj)) {
                    return new ActivitySfbrowseCategoryBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for activity_sfbrowse_category is invalid. Received: " + obj);
            case 4:
                if ("layout/ads_carousel_1_3_0".equals(obj)) {
                    return new AdsCarousel13BindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for ads_carousel_1_3 is invalid. Received: " + obj);
            case 5:
                if ("layout/app_rating_issue_category_0".equals(obj)) {
                    return new AppRatingIssueCategoryBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for app_rating_issue_category is invalid. Received: " + obj);
            case 6:
                if ("layout/app_rating_star_0".equals(obj)) {
                    return new AppRatingStarBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for app_rating_star is invalid. Received: " + obj);
            case 7:
                if ("layout/banner_festive_0".equals(obj)) {
                    return new BannerFestiveBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for banner_festive is invalid. Received: " + obj);
            case 8:
                if ("layout/bottom_sheet_fragment_0".equals(obj)) {
                    return new BottomSheetFragmentBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for bottom_sheet_fragment is invalid. Received: " + obj);
            case 9:
                if ("layout/card_2xn_item_0".equals(obj)) {
                    return new Card2xnItemBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for card_2xn_item is invalid. Received: " + obj);
            case 10:
                if ("layout/carousel_1_3_0".equals(obj)) {
                    return new Carousel13BindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for carousel_1_3 is invalid. Received: " + obj);
            case 11:
                if ("layout/carousel_portrait_small_item_0".equals(obj)) {
                    return new CarouselPortraitSmallItemBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for carousel_portrait_small_item is invalid. Received: " + obj);
            case 12:
                if ("layout/carousel_portrait_small_layout_0".equals(obj)) {
                    return new CarouselPortraitSmallLayoutBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for carousel_portrait_small_layout is invalid. Received: " + obj);
            case 13:
                if ("layout/cart_bottom_sheet_0".equals(obj)) {
                    return new CartBottomSheetBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for cart_bottom_sheet is invalid. Received: " + obj);
            case 14:
                if ("layout/cb_active_offers_vh_0".equals(obj)) {
                    return new CbActiveOffersVhBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for cb_active_offers_vh is invalid. Received: " + obj);
            case 15:
                if ("layout/cb_item_active_offer_0".equals(obj)) {
                    return new CbItemActiveOfferBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for cb_item_active_offer is invalid. Received: " + obj);
            case 16:
                if ("layout/cb_item_claim_offers_0".equals(obj)) {
                    return new CbItemClaimOffersBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for cb_item_claim_offers is invalid. Received: " + obj);
            case 17:
                if ("layout/cb_item_redeem_offers_0".equals(obj)) {
                    return new CbItemRedeemOffersBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for cb_item_redeem_offers is invalid. Received: " + obj);
            case 18:
                if ("layout/cb_parent_claim_offers_0".equals(obj)) {
                    return new CbParentClaimOffersBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for cb_parent_claim_offers is invalid. Received: " + obj);
            case 19:
                if ("layout/common_animation_layout_0".equals(obj)) {
                    return new CommonAnimationLayoutBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for common_animation_layout is invalid. Received: " + obj);
            case 20:
                if ("layout/floating_nav_bottom_rv_0".equals(obj)) {
                    return new FloatingNavBottomRvBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for floating_nav_bottom_rv is invalid. Received: " + obj);
            case 21:
                if ("layout/floating_nav_rv_0".equals(obj)) {
                    return new FloatingNavRvBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for floating_nav_rv is invalid. Received: " + obj);
            case 22:
                if ("layout/fragment_hs_variant_bottom_sheet_0".equals(obj)) {
                    return new FragmentHsVariantBottomSheetBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_hs_variant_bottom_sheet is invalid. Received: " + obj);
            case 23:
                if ("layout/fragment_interstitial_bottom_sheet_0".equals(obj)) {
                    return new FragmentInterstitialBottomSheetBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_interstitial_bottom_sheet is invalid. Received: " + obj);
            case 24:
                if ("layout/fragment_report_0".equals(obj)) {
                    return new FragmentReportBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_report is invalid. Received: " + obj);
            case 25:
                if ("layout/fragment_review_0".equals(obj)) {
                    return new FragmentReviewBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_review is invalid. Received: " + obj);
            case 26:
                if ("layout/fragment_secondary_bnv_0".equals(obj)) {
                    return new FragmentSecondaryBnvBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_secondary_bnv is invalid. Received: " + obj);
            case 27:
                if ("layout/fragment_sf_popup_landing_0".equals(obj)) {
                    return new FragmentSfPopupLandingBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_sf_popup_landing is invalid. Received: " + obj);
            case 28:
                if ("layout/fragment_sfbrowse_category_0".equals(obj)) {
                    return new FragmentSfbrowseCategoryBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_sfbrowse_category is invalid. Received: " + obj);
            case 29:
                if ("layout/fragment_smart_icon_list_0".equals(obj)) {
                    return new FragmentSmartIconListBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_smart_icon_list is invalid. Received: " + obj);
            case 30:
                if ("layout/fragment_vs_variant_bottom_sheet_0".equals(obj)) {
                    return new FragmentVsVariantBottomSheetBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_vs_variant_bottom_sheet is invalid. Received: " + obj);
            case 31:
                if ("layout/generic_offers_layout_0".equals(obj)) {
                    return new GenericOffersLayoutBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for generic_offers_layout is invalid. Received: " + obj);
            case 32:
                if ("layout/generic_offers_list_item_0".equals(obj)) {
                    return new GenericOffersListItemBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for generic_offers_list_item is invalid. Received: " + obj);
            case 33:
                if ("layout/hs_variant_bottom_sheet_list_item_0".equals(obj)) {
                    return new HsVariantBottomSheetListItemBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for hs_variant_bottom_sheet_list_item is invalid. Received: " + obj);
            case 34:
                if ("layout/item_1x3_0".equals(obj)) {
                    return new Item1x3BindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_1x3 is invalid. Received: " + obj);
            case 35:
                if ("layout/item_2x2_0".equals(obj)) {
                    return new Item2x2BindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_2x2 is invalid. Received: " + obj);
            case 36:
                if ("layout/item_2x2_root_0".equals(obj)) {
                    return new Item2x2RootBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_2x2_root is invalid. Received: " + obj);
            case 37:
                if ("layout/item_2x2_v3_0".equals(obj)) {
                    return new Item2x2V3BindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_2x2_v3 is invalid. Received: " + obj);
            case 38:
                if ("layout/item_action_model_text_0".equals(obj)) {
                    return new ItemActionModelTextBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_action_model_text is invalid. Received: " + obj);
            case 39:
                if ("layout/item_action_model_toggle_0".equals(obj)) {
                    return new ItemActionModelToggleBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_action_model_toggle is invalid. Received: " + obj);
            case 40:
                if ("layout/item_animated_pill_0".equals(obj)) {
                    return new ItemAnimatedPillBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_animated_pill is invalid. Received: " + obj);
            case 41:
                if ("layout/item_banner_3xn_0".equals(obj)) {
                    return new ItemBanner3xnBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_banner_3xn is invalid. Received: " + obj);
            case 42:
                if ("layout/item_banner_3xn_home_0".equals(obj)) {
                    return new ItemBanner3xnHomeBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_banner_3xn_home is invalid. Received: " + obj);
            case 43:
                if ("layout/item_border_card_root_rv_0".equals(obj)) {
                    return new ItemBorderCardRootRvBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_border_card_root_rv is invalid. Received: " + obj);
            case 44:
                if ("layout/item_border_card_root_rv_v1_0".equals(obj)) {
                    return new ItemBorderCardRootRvV1BindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_border_card_root_rv_v1 is invalid. Received: " + obj);
            case 45:
                if ("layout/item_button_3xn_0".equals(obj)) {
                    return new ItemButton3xnBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_button_3xn is invalid. Received: " + obj);
            case 46:
                if ("layout/item_card_2xn_t1_v3_0".equals(obj)) {
                    return new ItemCard2xnT1V3BindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_card_2xn_t1_v3 is invalid. Received: " + obj);
            case 47:
                if ("layout/item_card_2xn_t2_v3_0".equals(obj)) {
                    return new ItemCard2xnT2V3BindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_card_2xn_t2_v3 is invalid. Received: " + obj);
            case 48:
                if ("layout/item_carosel_two_0".equals(obj)) {
                    return new ItemCaroselTwoBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_carosel_two is invalid. Received: " + obj);
            case 49:
                if ("layout/item_carousel_1_3_0".equals(obj)) {
                    return new ItemCarousel13BindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_carousel_1_3 is invalid. Received: " + obj);
            case 50:
                if ("layout/item_carousel_bs1_0".equals(obj)) {
                    return new ItemCarouselBs1BindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_carousel_bs1 is invalid. Received: " + obj);
            default:
                return null;
        }
    }

    private final VI3TfJlk internalGetViewDataBinding1(XbU7b xbU7b, View view, int i10, Object obj) {
        switch (i10) {
            case 51:
                if ("layout/item_carousel_bs1_low_dimensions_image_class_0".equals(obj)) {
                    return new ItemCarouselBs1LowDimensionsImageClassBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_carousel_bs1_low_dimensions_image_class is invalid. Received: " + obj);
            case 52:
                if ("layout/item_carousel_four_0".equals(obj)) {
                    return new ItemCarouselFourBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_carousel_four is invalid. Received: " + obj);
            case 53:
                if ("layout/item_carousel_four_ticker_0".equals(obj)) {
                    return new ItemCarouselFourTickerBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_carousel_four_ticker is invalid. Received: " + obj);
            case 54:
                if ("layout/item_carousel_one_0".equals(obj)) {
                    return new ItemCarouselOneBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_carousel_one is invalid. Received: " + obj);
            case 55:
                if ("layout/item_combo_reminder_0".equals(obj)) {
                    return new ItemComboReminderBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_combo_reminder is invalid. Received: " + obj);
            case 56:
                if ("layout/item_combo_reminder_child_0".equals(obj)) {
                    return new ItemComboReminderChildBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_combo_reminder_child is invalid. Received: " + obj);
            case 57:
                if ("layout/item_default_0".equals(obj)) {
                    return new ItemDefaultBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_default is invalid. Received: " + obj);
            case 58:
                if ("layout/item_filter_linear_rect_0".equals(obj)) {
                    return new ItemFilterLinearRectBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_filter_linear_rect is invalid. Received: " + obj);
            case 59:
                if ("layout/item_filter_radio_button_0".equals(obj)) {
                    return new ItemFilterRadioButtonBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_filter_radio_button is invalid. Received: " + obj);
            case 60:
                if ("layout/item_floating_nav_bottom_0".equals(obj)) {
                    return new ItemFloatingNavBottomBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_floating_nav_bottom is invalid. Received: " + obj);
            case 61:
                if ("layout/item_floating_nav_bottom_center_0".equals(obj)) {
                    return new ItemFloatingNavBottomCenterBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_floating_nav_bottom_center is invalid. Received: " + obj);
            case 62:
                if ("layout/item_floating_nav_multi_0".equals(obj)) {
                    return new ItemFloatingNavMultiBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_floating_nav_multi is invalid. Received: " + obj);
            case 63:
                if ("layout/item_floating_nav_scan_qr_0".equals(obj)) {
                    return new ItemFloatingNavScanQrBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_floating_nav_scan_qr is invalid. Received: " + obj);
            case 64:
                if ("layout/item_full_width_root_rv_small_ti_0".equals(obj)) {
                    return new ItemFullWidthRootRvSmallTiBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_full_width_root_rv_small_ti is invalid. Received: " + obj);
            case 65:
                if ("layout/item_h1_banner_0".equals(obj)) {
                    return new ItemH1BannerBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_h1_banner is invalid. Received: " + obj);
            case 66:
                if ("layout/item_h1_banner_scroll_0".equals(obj)) {
                    return new ItemH1BannerScrollBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_h1_banner_scroll is invalid. Received: " + obj);
            case 67:
                if ("layout/item_h1_full_banner_0".equals(obj)) {
                    return new ItemH1FullBannerBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_h1_full_banner is invalid. Received: " + obj);
            case 68:
                if ("layout/item_icon_smart_remainder_0".equals(obj)) {
                    return new ItemIconSmartRemainderBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_icon_smart_remainder is invalid. Received: " + obj);
            case 69:
                if ("layout/item_image_banner_combo_0".equals(obj)) {
                    return new ItemImageBannerComboBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_image_banner_combo is invalid. Received: " + obj);
            case 70:
                if ("layout/item_image_banner_rect_combo_0".equals(obj)) {
                    return new ItemImageBannerRectComboBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_image_banner_rect_combo is invalid. Received: " + obj);
            case 71:
                if ("layout/item_landscape_carousel_0".equals(obj)) {
                    return new ItemLandscapeCarouselBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_landscape_carousel is invalid. Received: " + obj);
            case 72:
                if ("layout/item_landscape_carousel_v2_0".equals(obj)) {
                    return new ItemLandscapeCarouselV2BindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_landscape_carousel_v2 is invalid. Received: " + obj);
            case 73:
                if ("layout/item_list_big_0".equals(obj)) {
                    return new ItemListBigBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_list_big is invalid. Received: " + obj);
            case 74:
                if ("layout/item_marquee_0".equals(obj)) {
                    return new ItemMarqueeBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_marquee is invalid. Received: " + obj);
            case 75:
                if ("layout/item_marquee_separator_0".equals(obj)) {
                    return new ItemMarqueeSeparatorBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_marquee_separator is invalid. Received: " + obj);
            case 76:
                if ("layout/item_pill_0".equals(obj)) {
                    return new ItemPillBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_pill is invalid. Received: " + obj);
            case 77:
                if ("layout/item_portrait_3xn_0".equals(obj)) {
                    return new ItemPortrait3xnBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_portrait_3xn is invalid. Received: " + obj);
            case 78:
                if ("layout/item_portrait_carousel_0".equals(obj)) {
                    return new ItemPortraitCarouselBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_portrait_carousel is invalid. Received: " + obj);
            case 79:
                if ("layout/item_rating_0".equals(obj)) {
                    return new ItemRatingBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_rating is invalid. Received: " + obj);
            case 80:
                if ("layout/item_reco_4x_rv_0".equals(obj)) {
                    return new ItemReco4xRvBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_reco_4x_rv is invalid. Received: " + obj);
            case 81:
                if ("layout/item_reco_dismiss_text_0".equals(obj)) {
                    return new ItemRecoDismissTextBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_reco_dismiss_text is invalid. Received: " + obj);
            case 82:
                if ("layout/item_reco_smart_remainder_0".equals(obj)) {
                    return new ItemRecoSmartRemainderBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_reco_smart_remainder is invalid. Received: " + obj);
            case 83:
                if ("layout/item_reco_smart_remainder_v2_0".equals(obj)) {
                    return new ItemRecoSmartRemainderV2BindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_reco_smart_remainder_v2 is invalid. Received: " + obj);
            case 84:
                if ("layout/item_recommendation_banner_0".equals(obj)) {
                    return new ItemRecommendationBannerBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_recommendation_banner is invalid. Received: " + obj);
            case 85:
                if ("layout/item_recommendation_banner_large_image_0".equals(obj)) {
                    return new ItemRecommendationBannerLargeImageBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_recommendation_banner_large_image is invalid. Received: " + obj);
            case 86:
                if ("layout/item_root_rv_new_0".equals(obj)) {
                    return new ItemRootRvNewBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_root_rv_new is invalid. Received: " + obj);
            case 87:
                if ("layout/item_root_rv_v1_0".equals(obj)) {
                    return new ItemRootRvV1BindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_root_rv_v1 is invalid. Received: " + obj);
            case 88:
                if ("layout/item_root_rv_v2_0".equals(obj)) {
                    return new ItemRootRvV2BindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_root_rv_v2 is invalid. Received: " + obj);
            case 89:
                if ("layout/item_row_0".equals(obj)) {
                    return new ItemRowBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_row is invalid. Received: " + obj);
            case 90:
                if ("layout/item_rv_with_header_footer_0".equals(obj)) {
                    return new ItemRvWithHeaderFooterBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_rv_with_header_footer is invalid. Received: " + obj);
            case 91:
                if ("layout/item_search_widget_0".equals(obj)) {
                    return new ItemSearchWidgetBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_search_widget is invalid. Received: " + obj);
            case 92:
                if ("layout/item_smart_card_carousel_0".equals(obj)) {
                    return new ItemSmartCardCarouselBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_smart_card_carousel is invalid. Received: " + obj);
            case 93:
                if ("layout/item_smart_grp_grid_0".equals(obj)) {
                    return new ItemSmartGrpGridBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_smart_grp_grid is invalid. Received: " + obj);
            case 94:
                if ("layout/item_smart_grp_grid_combo_0".equals(obj)) {
                    return new ItemSmartGrpGridComboBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_smart_grp_grid_combo is invalid. Received: " + obj);
            case 95:
                if ("layout/item_smart_header_root_0".equals(obj)) {
                    return new ItemSmartHeaderRootBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_smart_header_root is invalid. Received: " + obj);
            case 96:
                if ("layout/item_smart_icon_button_0".equals(obj)) {
                    return new ItemSmartIconButtonBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_smart_icon_button is invalid. Received: " + obj);
            case 97:
                if ("layout/item_smart_icon_button_2xn_0".equals(obj)) {
                    return new ItemSmartIconButton2xnBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_smart_icon_button_2xn is invalid. Received: " + obj);
            case 98:
                if ("layout/item_smart_icon_button_2xn_root_0".equals(obj)) {
                    return new ItemSmartIconButton2xnRootBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_smart_icon_button_2xn_root is invalid. Received: " + obj);
            case 99:
                if ("layout/item_smart_icon_grid_0".equals(obj)) {
                    return new ItemSmartIconGridBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_smart_icon_grid is invalid. Received: " + obj);
            case 100:
                if ("layout/item_smart_icon_header_0".equals(obj)) {
                    return new ItemSmartIconHeaderBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_smart_icon_header is invalid. Received: " + obj);
            default:
                return null;
        }
    }

    private final VI3TfJlk internalGetViewDataBinding2(XbU7b xbU7b, View view, int i10, Object obj) {
        switch (i10) {
            case 101:
                if ("layout/item_smart_icon_list_0".equals(obj)) {
                    return new ItemSmartIconListBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_smart_icon_list is invalid. Received: " + obj);
            case 102:
                if ("layout/item_smart_status_4xn_0".equals(obj)) {
                    return new ItemSmartStatus4xnBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_smart_status_4xn is invalid. Received: " + obj);
            case 103:
                if ("layout/item_smart_status_ti_0".equals(obj)) {
                    return new ItemSmartStatusTiBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_smart_status_ti is invalid. Received: " + obj);
            case 104:
                if ("layout/item_sortfilter_detail_0".equals(obj)) {
                    return new ItemSortfilterDetailBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_sortfilter_detail is invalid. Received: " + obj);
            case 105:
                if ("layout/item_square_banner_0".equals(obj)) {
                    return new ItemSquareBannerBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_square_banner is invalid. Received: " + obj);
            case 106:
                if ("layout/item_square_card_carousel_0".equals(obj)) {
                    return new ItemSquareCardCarouselBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_square_card_carousel is invalid. Received: " + obj);
            case 107:
                if ("layout/item_static_combo_nx2_0".equals(obj)) {
                    return new ItemStaticComboNx2BindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_static_combo_nx2 is invalid. Received: " + obj);
            case 108:
                if ("layout/item_static_combo_nx3_0".equals(obj)) {
                    return new ItemStaticComboNx3BindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_static_combo_nx3 is invalid. Received: " + obj);
            case 109:
                if ("layout/item_tip_smart_remainder_0".equals(obj)) {
                    return new ItemTipSmartRemainderBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_tip_smart_remainder is invalid. Received: " + obj);
            case 110:
                if ("layout/item_vp_h1_banner_home_0".equals(obj)) {
                    return new ItemVpH1BannerHomeBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_vp_h1_banner_home is invalid. Received: " + obj);
            case 111:
                if ("layout/layout_1x3_0".equals(obj)) {
                    return new Layout1x3BindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_1x3 is invalid. Received: " + obj);
            case 112:
                if ("layout/layout_add_to_cart_0".equals(obj)) {
                    return new LayoutAddToCartBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_add_to_cart is invalid. Received: " + obj);
            case 113:
                if ("layout/layout_button_3x_0".equals(obj)) {
                    return new LayoutButton3xBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_button_3x is invalid. Received: " + obj);
            case 114:
                if ("layout/layout_button_3xn_rv_0".equals(obj)) {
                    return new LayoutButton3xnRvBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_button_3xn_rv is invalid. Received: " + obj);
            case 115:
                if ("layout/layout_category_list_item_0".equals(obj)) {
                    return new LayoutCategoryListItemBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_category_list_item is invalid. Received: " + obj);
            case 116:
                if ("layout/layout_combo_vertical_0".equals(obj)) {
                    return new LayoutComboVerticalBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_combo_vertical is invalid. Received: " + obj);
            case 117:
                if ("layout/layout_compose_0".equals(obj)) {
                    return new LayoutComposeBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_compose is invalid. Received: " + obj);
            case 118:
                if ("layout/layout_edit_cart_0".equals(obj)) {
                    return new LayoutEditCartBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_edit_cart is invalid. Received: " + obj);
            case 119:
                if ("layout/layout_horizontal_list_0".equals(obj)) {
                    return new LayoutHorizontalListBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_horizontal_list is invalid. Received: " + obj);
            case 120:
                if ("layout/layout_iframe_webview_content_0".equals(obj)) {
                    return new LayoutIframeWebviewContentBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_iframe_webview_content is invalid. Received: " + obj);
            case 121:
                if ("layout/layout_item_button_3x_0".equals(obj)) {
                    return new LayoutItemButton3xBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_item_button_3x is invalid. Received: " + obj);
            case 122:
                if ("layout/layout_journey_widget_0".equals(obj)) {
                    return new LayoutJourneyWidgetBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_journey_widget is invalid. Received: " + obj);
            case 123:
                if ("layout/layout_journey_widget_v2_0".equals(obj)) {
                    return new LayoutJourneyWidgetV2BindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_journey_widget_v2 is invalid. Received: " + obj);
            case 124:
                if ("layout/layout_line_link_display_item_0".equals(obj)) {
                    return new LayoutLineLinkDisplayItemBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_line_link_display_item is invalid. Received: " + obj);
            case 125:
                if ("layout/layout_line_list_display_0".equals(obj)) {
                    return new LayoutLineListDisplayBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_line_list_display is invalid. Received: " + obj);
            case 126:
                if ("layout/layout_multiline_carousel_rv_0".equals(obj)) {
                    return new LayoutMultilineCarouselRvBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_multiline_carousel_rv is invalid. Received: " + obj);
            case 127:
                if ("layout/layout_no_rating_reviews_available_0".equals(obj)) {
                    return new LayoutNoRatingReviewsAvailableBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_no_rating_reviews_available is invalid. Received: " + obj);
            case 128:
                if ("layout/layout_recent_0".equals(obj)) {
                    return new LayoutRecentBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_recent is invalid. Received: " + obj);
            case 129:
                if ("layout/layout_sf_h5_widget_0".equals(obj)) {
                    return new LayoutSfH5WidgetBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_sf_h5_widget is invalid. Received: " + obj);
            case 130:
                if ("layout/layout_sf_menu_item__0".equals(obj)) {
                    return new LayoutSfMenuItemBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_sf_menu_item_ is invalid. Received: " + obj);
            case 131:
                if ("layout/layout_smart_card_carousel_0".equals(obj)) {
                    return new LayoutSmartCardCarouselBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_smart_card_carousel is invalid. Received: " + obj);
            case 132:
                if ("layout/layout_smart_status_congrats_0".equals(obj)) {
                    return new LayoutSmartStatusCongratsBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_smart_status_congrats is invalid. Received: " + obj);
            case 133:
                if ("layout/layout_square_card_carousel_0".equals(obj)) {
                    return new LayoutSquareCardCarouselBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_square_card_carousel is invalid. Received: " + obj);
            case 134:
                if ("layout/layout_stacked_banner_list_0".equals(obj)) {
                    return new LayoutStackedBannerListBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_stacked_banner_list is invalid. Received: " + obj);
            case 135:
                if ("layout/layout_toggle_button_0".equals(obj)) {
                    return new LayoutToggleButtonBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_toggle_button is invalid. Received: " + obj);
            case 136:
                if ("layout/layout_widget_with_border_0".equals(obj)) {
                    return new LayoutWidgetWithBorderBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_widget_with_border is invalid. Received: " + obj);
            case 137:
                if ("layout/layout_widget_with_separator_0".equals(obj)) {
                    return new LayoutWidgetWithSeparatorBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_widget_with_separator is invalid. Received: " + obj);
            case 138:
                if ("layout/lyt_4xn_grid_0".equals(obj)) {
                    return new Lyt4xnGridBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for lyt_4xn_grid is invalid. Received: " + obj);
            case 139:
                if ("layout/lyt_app_rating_entry_v3_0".equals(obj)) {
                    return new LytAppRatingEntryV3BindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for lyt_app_rating_entry_v3 is invalid. Received: " + obj);
            case 140:
                if ("layout/lyt_app_rating_feedback_v3_0".equals(obj)) {
                    return new LytAppRatingFeedbackV3BindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for lyt_app_rating_feedback_v3 is invalid. Received: " + obj);
            case 141:
                if ("layout/lyt_app_rating_star_v2_0".equals(obj)) {
                    return new LytAppRatingStarV2BindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for lyt_app_rating_star_v2 is invalid. Received: " + obj);
            case 142:
                if ("layout/lyt_banner_item_0".equals(obj)) {
                    return new LytBannerItemBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for lyt_banner_item is invalid. Received: " + obj);
            case 143:
                if ("layout/lyt_button_2x_0".equals(obj)) {
                    return new LytButton2xBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for lyt_button_2x is invalid. Received: " + obj);
            case 144:
                if ("layout/lyt_card_2xn_child_0".equals(obj)) {
                    return new LytCard2xnChildBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for lyt_card_2xn_child is invalid. Received: " + obj);
            case LAYOUT_LYTCATEGORYSELECTED /* 145 */:
                if ("layout/lyt_category_selected_0".equals(obj)) {
                    return new LytCategorySelectedBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for lyt_category_selected is invalid. Received: " + obj);
            case LAYOUT_LYTCOMBOFOOTER /* 146 */:
                if ("layout/lyt_combo_footer_0".equals(obj)) {
                    return new LytComboFooterBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for lyt_combo_footer is invalid. Received: " + obj);
            case LAYOUT_LYTCOMBOTABLEBUTTON /* 147 */:
                if ("layout/lyt_combo_table_button_0".equals(obj)) {
                    return new LytComboTableButtonBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for lyt_combo_table_button is invalid. Received: " + obj);
            case LAYOUT_LYTCOMBOTABLEPML /* 148 */:
                if ("layout/lyt_combo_table_pml_0".equals(obj)) {
                    return new LytComboTablePmlBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for lyt_combo_table_pml is invalid. Received: " + obj);
            case 149:
                if ("layout/lyt_combo_table_reminder_0".equals(obj)) {
                    return new LytComboTableReminderBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for lyt_combo_table_reminder is invalid. Received: " + obj);
            case 150:
                if ("layout/lyt_combo_table_root_0".equals(obj)) {
                    return new LytComboTableRootBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for lyt_combo_table_root is invalid. Received: " + obj);
            default:
                return null;
        }
    }

    private final VI3TfJlk internalGetViewDataBinding3(XbU7b xbU7b, View view, int i10, Object obj) {
        switch (i10) {
            case 151:
                if ("layout/lyt_combo_ti_0".equals(obj)) {
                    return new LytComboTiBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for lyt_combo_ti is invalid. Received: " + obj);
            case 152:
                if ("layout/lyt_custom_menu_view_0".equals(obj)) {
                    return new LytCustomMenuViewBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for lyt_custom_menu_view is invalid. Received: " + obj);
            case 153:
                if ("layout/lyt_custom_seekbar_0".equals(obj)) {
                    return new LytCustomSeekbarBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for lyt_custom_seekbar is invalid. Received: " + obj);
            case 154:
                if ("layout/lyt_iframe_banner_0".equals(obj)) {
                    return new LytIframeBannerBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for lyt_iframe_banner is invalid. Received: " + obj);
            case 155:
                if ("layout/lyt_inline_rating_0".equals(obj)) {
                    return new LytInlineRatingBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for lyt_inline_rating is invalid. Received: " + obj);
            case 156:
                if ("layout/lyt_input_cta_0".equals(obj)) {
                    return new LytInputCtaBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for lyt_input_cta is invalid. Received: " + obj);
            case 157:
                if ("layout/lyt_item_video_player_0".equals(obj)) {
                    return new LytItemVideoPlayerBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for lyt_item_video_player is invalid. Received: " + obj);
            case 158:
                if ("layout/lyt_journey_v2_root_0".equals(obj)) {
                    return new LytJourneyV2RootBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for lyt_journey_v2_root is invalid. Received: " + obj);
            case 159:
                if ("layout/lyt_jw_active_item_0".equals(obj)) {
                    return new LytJwActiveItemBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for lyt_jw_active_item is invalid. Received: " + obj);
            case 160:
                if ("layout/lyt_jw_inactive_item_0".equals(obj)) {
                    return new LytJwInactiveItemBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for lyt_jw_inactive_item is invalid. Received: " + obj);
            case 161:
                if ("layout/lyt_lottie_inline_0".equals(obj)) {
                    return new LytLottieInlineBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for lyt_lottie_inline is invalid. Received: " + obj);
            case LAYOUT_LYTMARQUEE /* 162 */:
                if ("layout/lyt_marquee_0".equals(obj)) {
                    return new LytMarqueeBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for lyt_marquee is invalid. Received: " + obj);
            case 163:
                if ("layout/lyt_parent_smart_status_4xn_0".equals(obj)) {
                    return new LytParentSmartStatus4xnBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for lyt_parent_smart_status_4xn is invalid. Received: " + obj);
            case 164:
                if ("layout/lyt_redirect_playstore_v2_0".equals(obj)) {
                    return new LytRedirectPlaystoreV2BindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for lyt_redirect_playstore_v2 is invalid. Received: " + obj);
            case LAYOUT_LYTROOTACTIONWIDGET /* 165 */:
                if ("layout/lyt_root_action_widget_0".equals(obj)) {
                    return new LytRootActionWidgetBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for lyt_root_action_widget is invalid. Received: " + obj);
            case LAYOUT_LYTRV /* 166 */:
                if ("layout/lyt_rv_0".equals(obj)) {
                    return new LytRvBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for lyt_rv is invalid. Received: " + obj);
            case LAYOUT_LYTSCROLL4XN /* 167 */:
                if ("layout/lyt_scroll_4xn_0".equals(obj)) {
                    return new LytScroll4xnBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for lyt_scroll_4xn is invalid. Received: " + obj);
            case 168:
                if ("layout/lyt_scroll_4xn_item_0".equals(obj)) {
                    return new LytScroll4xnItemBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for lyt_scroll_4xn_item is invalid. Received: " + obj);
            case LAYOUT_LYTSCROLL4XNV2ITEM /* 169 */:
                if ("layout/lyt_scroll_4xn_v2_item_0".equals(obj)) {
                    return new LytScroll4xnV2ItemBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for lyt_scroll_4xn_v2_item is invalid. Received: " + obj);
            case LAYOUT_LYTSCROLLINDICATOR /* 170 */:
                if ("layout/lyt_scroll_indicator_0".equals(obj)) {
                    return new LytScrollIndicatorBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for lyt_scroll_indicator is invalid. Received: " + obj);
            case LAYOUT_LYTTABBED1 /* 171 */:
                if ("layout/lyt_tabbed1_0".equals(obj)) {
                    return new LytTabbed1BindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for lyt_tabbed1 is invalid. Received: " + obj);
            case LAYOUT_LYTTHINBANNERSMALL /* 172 */:
                if ("layout/lyt_thin_banner_small_0".equals(obj)) {
                    return new LytThinBannerSmallBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for lyt_thin_banner_small is invalid. Received: " + obj);
            case LAYOUT_LYTTRAVELWIDGET /* 173 */:
                if ("layout/lyt_travel_widget_0".equals(obj)) {
                    return new LytTravelWidgetBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for lyt_travel_widget is invalid. Received: " + obj);
            case LAYOUT_LYTTRAVELWIDGETITEM /* 174 */:
                if ("layout/lyt_travel_widget_item_0".equals(obj)) {
                    return new LytTravelWidgetItemBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for lyt_travel_widget_item is invalid. Received: " + obj);
            case LAYOUT_LYTTRAVELWIDGETITEMHOTEL /* 175 */:
                if ("layout/lyt_travel_widget_item_hotel_0".equals(obj)) {
                    return new LytTravelWidgetItemHotelBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for lyt_travel_widget_item_hotel is invalid. Received: " + obj);
            case 176:
                if ("layout/lyt_travel_widget_item_sd_0".equals(obj)) {
                    return new LytTravelWidgetItemSdBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for lyt_travel_widget_item_sd is invalid. Received: " + obj);
            case LAYOUT_LYTURGENTCOMMS /* 177 */:
                if ("layout/lyt_urgent_comms_0".equals(obj)) {
                    return new LytUrgentCommsBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for lyt_urgent_comms is invalid. Received: " + obj);
            case LAYOUT_LYTVIEWALLBOTTOM /* 178 */:
                if ("layout/lyt_view_all_bottom_0".equals(obj)) {
                    return new LytViewAllBottomBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for lyt_view_all_bottom is invalid. Received: " + obj);
            case LAYOUT_LYTYOUTUBEVIDEOWIDGET /* 179 */:
                if ("layout/lyt_youtube_video_widget_0".equals(obj)) {
                    return new LytYoutubeVideoWidgetBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for lyt_youtube_video_widget is invalid. Received: " + obj);
            case LAYOUT_NEWITEMSMARTGRPGRID /* 180 */:
                if ("layout/new_item_smart_grp_grid_0".equals(obj)) {
                    return new NewItemSmartGrpGridBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for new_item_smart_grp_grid is invalid. Received: " + obj);
            case LAYOUT_OPTIMIZELYTROOTRV /* 181 */:
                if ("layout/optimize_lyt_root_rv_0".equals(obj)) {
                    return new OptimizeLytRootRvBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for optimize_lyt_root_rv is invalid. Received: " + obj);
            case LAYOUT_PARENTSTANDARDRV /* 182 */:
                if ("layout/parent_standard_rv_0".equals(obj)) {
                    return new ParentStandardRvBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for parent_standard_rv is invalid. Received: " + obj);
            case LAYOUT_PARENTTHINBANNERRV /* 183 */:
                if ("layout/parent_thin_banner_rv_0".equals(obj)) {
                    return new ParentThinBannerRvBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for parent_thin_banner_rv is invalid. Received: " + obj);
            case LAYOUT_RATINGREVIEWFRAGMENT /* 184 */:
                if ("layout/rating_review_fragment_0".equals(obj)) {
                    return new RatingReviewFragmentBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for rating_review_fragment is invalid. Received: " + obj);
            case LAYOUT_RECOBOTTOMSHEET /* 185 */:
                if ("layout/reco_bottom_sheet_0".equals(obj)) {
                    return new RecoBottomSheetBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for reco_bottom_sheet is invalid. Received: " + obj);
            case LAYOUT_RECOSCROLLREMINDER /* 186 */:
                if ("layout/reco_scroll_reminder_0".equals(obj)) {
                    return new RecoScrollReminderBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for reco_scroll_reminder is invalid. Received: " + obj);
            case 187:
                if ("layout/redirect_playstore_0".equals(obj)) {
                    return new RedirectPlaystoreBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for redirect_playstore is invalid. Received: " + obj);
            case LAYOUT_SFBLUESTRIP /* 188 */:
                if ("layout/sf_blue_strip_0".equals(obj)) {
                    return new SfBlueStripBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for sf_blue_strip is invalid. Received: " + obj);
            case 189:
                if ("layout/sf_custom_dialog_0".equals(obj)) {
                    return new SfCustomDialogBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for sf_custom_dialog is invalid. Received: " + obj);
            case LAYOUT_SFERRORLAYOUT /* 190 */:
                if ("layout/sf_error_layout_0".equals(obj)) {
                    return new SfErrorLayoutBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for sf_error_layout is invalid. Received: " + obj);
            case LAYOUT_SFFRAGMENT /* 191 */:
                if ("layout/sf_fragment_0".equals(obj)) {
                    return new SfFragmentBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for sf_fragment is invalid. Received: " + obj);
            case 192:
                if ("layout/sf_grid_popup_layout_0".equals(obj)) {
                    return new SfGridPopupLayoutBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for sf_grid_popup_layout is invalid. Received: " + obj);
            case LAYOUT_SFITEMCHART /* 193 */:
                if ("layout/sf_item_chart_0".equals(obj)) {
                    return new SfItemChartBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for sf_item_chart is invalid. Received: " + obj);
            case LAYOUT_SFITEMREVIEWS /* 194 */:
                if ("layout/sf_item_reviews_0".equals(obj)) {
                    return new SfItemReviewsBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for sf_item_reviews is invalid. Received: " + obj);
            case LAYOUT_SFITEMSMARTICONBUTTON3XN /* 195 */:
                if ("layout/sf_item_smart_icon_button_3xn_0".equals(obj)) {
                    return new SfItemSmartIconButton3xnBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for sf_item_smart_icon_button_3xn is invalid. Received: " + obj);
            case LAYOUT_SFITEMTI /* 196 */:
                if ("layout/sf_item_ti_0".equals(obj)) {
                    return new SfItemTiBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for sf_item_ti is invalid. Received: " + obj);
            case LAYOUT_SFLAYOUTINFOBAR2X /* 197 */:
                if ("layout/sf_layout_info_bar_2x_0".equals(obj)) {
                    return new SfLayoutInfoBar2xBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for sf_layout_info_bar_2x is invalid. Received: " + obj);
            case 198:
                if ("layout/sf_layout_info_ticker_0".equals(obj)) {
                    return new SfLayoutInfoTickerBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for sf_layout_info_ticker is invalid. Received: " + obj);
            case 199:
                if ("layout/sf_layout_menu_0".equals(obj)) {
                    return new SfLayoutMenuBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for sf_layout_menu is invalid. Received: " + obj);
            case 200:
                if ("layout/sf_lyt_tabbed1_fragment_0".equals(obj)) {
                    return new SfLytTabbed1FragmentBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for sf_lyt_tabbed1_fragment is invalid. Received: " + obj);
            default:
                return null;
        }
    }

    private final VI3TfJlk internalGetViewDataBinding4(XbU7b xbU7b, View view, int i10, Object obj) {
        switch (i10) {
            case 201:
                if ("layout/sf_notification_popup_0".equals(obj)) {
                    return new SfNotificationPopupBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for sf_notification_popup is invalid. Received: " + obj);
            case 202:
                if ("layout/sf_prefetched_fragment_0".equals(obj)) {
                    return new SfPrefetchedFragmentBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for sf_prefetched_fragment is invalid. Received: " + obj);
            case 203:
                if ("layout/sf_referral_contact_item_0".equals(obj)) {
                    return new SfReferralContactItemBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for sf_referral_contact_item is invalid. Received: " + obj);
            case 204:
                if ("layout/sf_referral_contact_widget_0".equals(obj)) {
                    return new SfReferralContactWidgetBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for sf_referral_contact_widget is invalid. Received: " + obj);
            case 205:
                if ("layout/sf_tabed1_fragment_filter_rect_0".equals(obj)) {
                    return new SfTabed1FragmentFilterRectBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for sf_tabed1_fragment_filter_rect is invalid. Received: " + obj);
            case 206:
                if ("layout/sfs_item_carousel_toi_0".equals(obj)) {
                    return new SfsItemCarouselToiBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for sfs_item_carousel_toi is invalid. Received: " + obj);
            case 207:
                if ("layout/smart_card_2xn_root_v3_0".equals(obj)) {
                    return new SmartCard2xnRootV3BindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for smart_card_2xn_root_v3 is invalid. Received: " + obj);
            case 208:
                if ("layout/smart_carousel_card_2xn_root_v1_0".equals(obj)) {
                    return new SmartCarouselCard2xnRootV1BindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for smart_carousel_card_2xn_root_v1 is invalid. Received: " + obj);
            case LAYOUT_SMARTGRID2XNROOT /* 209 */:
                if ("layout/smart_grid_2xn_root_0".equals(obj)) {
                    return new SmartGrid2xnRootBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for smart_grid_2xn_root is invalid. Received: " + obj);
            case 210:
                if ("layout/smart_group_grid_4xn_rv_0".equals(obj)) {
                    return new SmartGroupGrid4xnRvBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for smart_group_grid_4xn_rv is invalid. Received: " + obj);
            case 211:
                if ("layout/smart_group_grid_4xn_rv_v2_0".equals(obj)) {
                    return new SmartGroupGrid4xnRvV2BindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for smart_group_grid_4xn_rv_v2 is invalid. Received: " + obj);
            case 212:
                if ("layout/smart_icon_ticker_new_0".equals(obj)) {
                    return new SmartIconTickerNewBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for smart_icon_ticker_new is invalid. Received: " + obj);
            case 213:
                if ("layout/stacked_banner_item_0".equals(obj)) {
                    return new StackedBannerItemBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for stacked_banner_item is invalid. Received: " + obj);
            case 214:
                if ("layout/tabbed1_filter_activity_0".equals(obj)) {
                    return new Tabbed1FilterActivityBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for tabbed1_filter_activity is invalid. Received: " + obj);
            case 215:
                if ("layout/tabbed1_filter_price_design_b_0".equals(obj)) {
                    return new Tabbed1FilterPriceDesignBBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for tabbed1_filter_price_design_b is invalid. Received: " + obj);
            case LAYOUT_TABBED1GRIDITEMNEW /* 216 */:
                if ("layout/tabbed1_grid_item_new_0".equals(obj)) {
                    return new Tabbed1GridItemNewBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for tabbed1_grid_item_new is invalid. Received: " + obj);
            case LAYOUT_TABBED1ITEMFILTER /* 217 */:
                if ("layout/tabbed1_item_filter_0".equals(obj)) {
                    return new Tabbed1ItemFilterBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for tabbed1_item_filter is invalid. Received: " + obj);
            case LAYOUT_TABBED1ITEMFILTERLIST /* 218 */:
                if ("layout/tabbed1_item_filter_list_0".equals(obj)) {
                    return new Tabbed1ItemFilterListBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for tabbed1_item_filter_list is invalid. Received: " + obj);
            case LAYOUT_TABBED1ITEMSORTBOTTOMSHEET /* 219 */:
                if ("layout/tabbed1_item_sort_bottomsheet_0".equals(obj)) {
                    return new Tabbed1ItemSortBottomsheetBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for tabbed1_item_sort_bottomsheet is invalid. Received: " + obj);
            case 220:
                if ("layout/tabbed1_item_sortfilter_detail_0".equals(obj)) {
                    return new Tabbed1ItemSortfilterDetailBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for tabbed1_item_sortfilter_detail is invalid. Received: " + obj);
            case 221:
                if ("layout/tabbed1_list_item_new_0".equals(obj)) {
                    return new Tabbed1ListItemNewBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for tabbed1_list_item_new is invalid. Received: " + obj);
            case 222:
                if ("layout/tabview_sticky_header_0".equals(obj)) {
                    return new TabviewStickyHeaderBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for tabview_sticky_header is invalid. Received: " + obj);
            case 223:
                if ("layout/text_header_0".equals(obj)) {
                    return new TextHeaderBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for text_header is invalid. Received: " + obj);
            case 224:
                if ("layout/tooltip_popup_window_0".equals(obj)) {
                    return new TooltipPopupWindowBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for tooltip_popup_window is invalid. Received: " + obj);
            case 225:
                if ("layout/tooltip_popup_window_item_0".equals(obj)) {
                    return new TooltipPopupWindowItemBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for tooltip_popup_window_item is invalid. Received: " + obj);
            case LAYOUT_URGENTCOMMSITEMS /* 226 */:
                if ("layout/urgent_comms_items_0".equals(obj)) {
                    return new UrgentCommsItemsBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for urgent_comms_items is invalid. Received: " + obj);
            case LAYOUT_WIDGETHEADERLAYOUT /* 227 */:
                if ("layout/widget_header_layout_0".equals(obj)) {
                    return new WidgetHeaderLayoutBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for widget_header_layout is invalid. Received: " + obj);
            case LAYOUT_WIDGETHEADERLAYOUTV1 /* 228 */:
                if ("layout/widget_header_layout_v1_0".equals(obj)) {
                    return new WidgetHeaderLayoutV1BindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for widget_header_layout_v1 is invalid. Received: " + obj);
            default:
                return null;
        }
    }

    @Override // androidx.databinding.N1vNRFSd
    public List<N1vNRFSd> collectDependencies() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new net.one97.paytm.common.widgets.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.N1vNRFSd
    public String convertBrIdToString(int i10) {
        return InnerBrLookup.sKeys.get(i10);
    }

    @Override // androidx.databinding.N1vNRFSd
    public VI3TfJlk getDataBinder(XbU7b xbU7b, View view, int i10) {
        int i11 = INTERNAL_LAYOUT_ID_LOOKUP.get(i10);
        if (i11 <= 0) {
            return null;
        }
        Object tag = view.getTag();
        if (tag == null) {
            throw new RuntimeException("view must have a tag");
        }
        int i12 = (i11 - 1) / 50;
        if (i12 == 0) {
            return internalGetViewDataBinding0(xbU7b, view, i11, tag);
        }
        if (i12 == 1) {
            return internalGetViewDataBinding1(xbU7b, view, i11, tag);
        }
        if (i12 == 2) {
            return internalGetViewDataBinding2(xbU7b, view, i11, tag);
        }
        if (i12 == 3) {
            return internalGetViewDataBinding3(xbU7b, view, i11, tag);
        }
        if (i12 != 4) {
            return null;
        }
        return internalGetViewDataBinding4(xbU7b, view, i11, tag);
    }

    @Override // androidx.databinding.N1vNRFSd
    public int getLayoutId(String str) {
        Integer num;
        if (str == null || (num = InnerLayoutIdLookup.sKeys.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // androidx.databinding.N1vNRFSd
    public VI3TfJlk getDataBinder(XbU7b xbU7b, View[] viewArr, int i10) {
        if (viewArr == null || viewArr.length == 0 || INTERNAL_LAYOUT_ID_LOOKUP.get(i10) <= 0 || viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }
}
