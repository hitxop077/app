package net.one97.paytm.landingpage;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.N1vNRFSd;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.one97.paytm.landingpage.databinding.ActivityProfileCardBindingImpl;
import net.one97.paytm.landingpage.databinding.DialogAddWidgetBottomSheetBindingImpl;
import net.one97.paytm.landingpage.databinding.FragmentHomeDarkBindingImpl;
import net.one97.paytm.landingpage.databinding.FragmentLeftFlyoutBindingImpl;
import net.one97.paytm.landingpage.databinding.FragmentLeftFlyoutChildBindingImpl;
import net.one97.paytm.landingpage.databinding.FragmentSFHomeWithoutDoodleBindingImpl;
import net.one97.paytm.landingpage.databinding.FragmentSHomeBindingImpl;
import net.one97.paytm.landingpage.databinding.FragmentSearchV2BindingImpl;
import net.one97.paytm.landingpage.databinding.FragmentSecondaryBindingImpl;
import net.one97.paytm.landingpage.databinding.FragmentSecondaryDarkBindingImpl;
import net.one97.paytm.landingpage.databinding.HomeDebugSettingsLayoutBindingImpl;
import net.one97.paytm.landingpage.databinding.HomeUpiMandateChatPushLayoutBindingImpl;
import net.one97.paytm.landingpage.databinding.HomeUpiMandateCollectLayoutBindingImpl;
import net.one97.paytm.landingpage.databinding.HomeUpiMandateCollectMiniLayoutBindingImpl;
import net.one97.paytm.landingpage.databinding.HomeUpiMandateContainerLayoutBindingImpl;
import net.one97.paytm.landingpage.databinding.HomeUpiMandateP2pReminderBindingImpl;
import net.one97.paytm.landingpage.databinding.HomeUpiMandatePaymentLayoutBindingImpl;
import net.one97.paytm.landingpage.databinding.LayoutNoDataBindingImpl;
import net.one97.paytm.landingpage.databinding.LeftNaviFooterLayoutBindingImpl;
import net.one97.paytm.landingpage.databinding.LogoutLayoutBindingImpl;
import net.one97.paytm.landingpage.databinding.LytHomeTabFragmentBindingImpl;
import net.one97.paytm.landingpage.databinding.MuteNotificationBottomSheetBindingImpl;
import net.one97.paytm.landingpage.databinding.ProfileContainerLayoutBindingImpl;
import net.one97.paytm.landingpage.databinding.ProfileContainerLayoutShareBindingImpl;
import net.one97.paytm.landingpage.databinding.SecurityShieldLayoutBindingImpl;
import net.one97.paytm.landingpage.databinding.SfDeeplinkActivityBindingImpl;
import net.one97.paytm.landingpage.databinding.SfDeeplinkFragmentBindingImpl;
import net.one97.paytm.landingpage.databinding.SfToolBarLytBindingImpl;
import net.one97.paytm.phoenix.viewmodel.pHS.gVZkz;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p229he.GU39Hcg;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class DataBinderMapperImpl extends N1vNRFSd {
    private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP;
    private static final int LAYOUT_ACTIVITYPROFILECARD = 1;
    private static final int LAYOUT_DIALOGADDWIDGETBOTTOMSHEET = 2;
    private static final int LAYOUT_FRAGMENTHOMEDARK = 3;
    private static final int LAYOUT_FRAGMENTLEFTFLYOUT = 4;
    private static final int LAYOUT_FRAGMENTLEFTFLYOUTCHILD = 5;
    private static final int LAYOUT_FRAGMENTSEARCHV2 = 8;
    private static final int LAYOUT_FRAGMENTSECONDARY = 9;
    private static final int LAYOUT_FRAGMENTSECONDARYDARK = 10;
    private static final int LAYOUT_FRAGMENTSFHOMEWITHOUTDOODLE = 6;
    private static final int LAYOUT_FRAGMENTSHOME = 7;
    private static final int LAYOUT_HOMEDEBUGSETTINGSLAYOUT = 11;
    private static final int LAYOUT_HOMEUPIMANDATECHATPUSHLAYOUT = 12;
    private static final int LAYOUT_HOMEUPIMANDATECOLLECTLAYOUT = 13;
    private static final int LAYOUT_HOMEUPIMANDATECOLLECTMINILAYOUT = 14;
    private static final int LAYOUT_HOMEUPIMANDATECONTAINERLAYOUT = 15;
    private static final int LAYOUT_HOMEUPIMANDATEP2PREMINDER = 16;
    private static final int LAYOUT_HOMEUPIMANDATEPAYMENTLAYOUT = 17;
    private static final int LAYOUT_LAYOUTNODATA = 18;
    private static final int LAYOUT_LEFTNAVIFOOTERLAYOUT = 19;
    private static final int LAYOUT_LOGOUTLAYOUT = 20;
    private static final int LAYOUT_LYTHOMETABFRAGMENT = 21;
    private static final int LAYOUT_MUTENOTIFICATIONBOTTOMSHEET = 22;
    private static final int LAYOUT_PROFILECONTAINERLAYOUT = 23;
    private static final int LAYOUT_PROFILECONTAINERLAYOUTSHARE = 24;
    private static final int LAYOUT_SECURITYSHIELDLAYOUT = 25;
    private static final int LAYOUT_SFDEEPLINKACTIVITY = 26;
    private static final int LAYOUT_SFDEEPLINKFRAGMENT = 27;
    private static final int LAYOUT_SFTOOLBARLYT = 28;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static class AAnYcst {
        public static final HashMap eszJ2B0a;

        static {
            HashMap map = new HashMap(28);
            eszJ2B0a = map;
            map.put("layout/activity_profile_card_0", Integer.valueOf(GU39Hcg.activity_profile_card));
            map.put("layout/dialog_add_widget_bottom_sheet_0", Integer.valueOf(GU39Hcg.dialog_add_widget_bottom_sheet));
            map.put("layout/fragment_home_dark_0", Integer.valueOf(GU39Hcg.fragment_home_dark));
            map.put("layout/fragment_left_flyout_0", Integer.valueOf(GU39Hcg.fragment_left_flyout));
            map.put("layout/fragment_left_flyout_child_0", Integer.valueOf(GU39Hcg.fragment_left_flyout_child));
            map.put("layout/fragment_s_f_home_without_doodle_0", Integer.valueOf(GU39Hcg.fragment_s_f_home_without_doodle));
            map.put("layout/fragment_s_home_0", Integer.valueOf(GU39Hcg.fragment_s_home));
            map.put("layout/fragment_search_v2_0", Integer.valueOf(GU39Hcg.fragment_search_v2));
            map.put("layout/fragment_secondary_0", Integer.valueOf(GU39Hcg.fragment_secondary));
            map.put("layout/fragment_secondary_dark_0", Integer.valueOf(GU39Hcg.fragment_secondary_dark));
            map.put("layout/home_debug_settings_layout_0", Integer.valueOf(GU39Hcg.home_debug_settings_layout));
            map.put("layout/home_upi_mandate_chat_push_layout_0", Integer.valueOf(GU39Hcg.home_upi_mandate_chat_push_layout));
            map.put("layout/home_upi_mandate_collect_layout_0", Integer.valueOf(GU39Hcg.home_upi_mandate_collect_layout));
            map.put("layout/home_upi_mandate_collect_mini_layout_0", Integer.valueOf(GU39Hcg.home_upi_mandate_collect_mini_layout));
            map.put("layout/home_upi_mandate_container_layout_0", Integer.valueOf(GU39Hcg.home_upi_mandate_container_layout));
            map.put("layout/home_upi_mandate_p2p_reminder_0", Integer.valueOf(GU39Hcg.home_upi_mandate_p2p_reminder));
            map.put("layout/home_upi_mandate_payment_layout_0", Integer.valueOf(GU39Hcg.home_upi_mandate_payment_layout));
            map.put("layout/layout_no_data_0", Integer.valueOf(GU39Hcg.layout_no_data));
            map.put("layout/left_navi_footer_layout_0", Integer.valueOf(GU39Hcg.left_navi_footer_layout));
            map.put("layout/logout_layout_0", Integer.valueOf(GU39Hcg.logout_layout));
            map.put("layout/lyt_home_tab_fragment_0", Integer.valueOf(GU39Hcg.lyt_home_tab_fragment));
            map.put("layout/mute_notification_bottom_sheet_0", Integer.valueOf(GU39Hcg.mute_notification_bottom_sheet));
            map.put("layout/profile_container_layout_0", Integer.valueOf(GU39Hcg.profile_container_layout));
            map.put("layout/profile_container_layout_share_0", Integer.valueOf(GU39Hcg.profile_container_layout_share));
            map.put("layout/security_shield_layout_0", Integer.valueOf(GU39Hcg.security_shield_layout));
            map.put("layout/sf_deeplink_activity_0", Integer.valueOf(GU39Hcg.sf_deeplink_activity));
            map.put("layout/sf_deeplink_fragment_0", Integer.valueOf(GU39Hcg.sf_deeplink_fragment));
            map.put("layout/sf_tool_bar_lyt_0", Integer.valueOf(GU39Hcg.sf_tool_bar_lyt));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static class MY3jR {
        public static final SparseArray eszJ2B0a;

        static {
            SparseArray sparseArray = new SparseArray(115);
            eszJ2B0a = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "actionModel");
            sparseArray.put(2, "activity");
            sparseArray.put(3, "actualPos1");
            sparseArray.put(4, "actualPos2");
            sparseArray.put(5, "actualPos3");
            sparseArray.put(6, "actualPos4");
            sparseArray.put(7, "actualPos5");
            sparseArray.put(8, "actualPos6");
            sparseArray.put(9, "actualPos7");
            sparseArray.put(10, "actualPos8");
            sparseArray.put(11, "adapter");
            sparseArray.put(12, "avgRating");
            sparseArray.put(13, "category");
            sparseArray.put(14, "clickHandler");
            sparseArray.put(15, "clickhandler");
            sparseArray.put(16, "cornerRadius");
            sparseArray.put(17, "customAction");
            sparseArray.put(18, "darkModeEnabled");
            sparseArray.put(19, "data");
            sparseArray.put(20, "dataModel");
            sparseArray.put(21, "defaultItemData");
            sparseArray.put(22, "dialog");
            sparseArray.put(23, "dialogDataModel");
            sparseArray.put(24, "disableCTA");
            sparseArray.put(25, "disableImages");
            sparseArray.put(26, "dismissAction");
            sparseArray.put(27, "entityIdentifier");
            sparseArray.put(28, SFMiYa.TAG_ENTITY_TYPE);
            sparseArray.put(29, "expiryTime");
            sparseArray.put(30, "filterApplied");
            sparseArray.put(31, "first");
            sparseArray.put(32, "following");
            sparseArray.put(33, "format");
            sparseArray.put(34, "fragment");
            sparseArray.put(35, "handle");
            sparseArray.put(36, "handler");
            sparseArray.put(37, "handlerVH");
            sparseArray.put(38, "headerWidget");
            sparseArray.put(39, "headerWidgetItem");
            sparseArray.put(40, "holder");
            sparseArray.put(41, "id");
            sparseArray.put(42, SFMiYa.KEY_CONTACT_IMAGEURL);
            sparseArray.put(43, "initialFrom");
            sparseArray.put(44, "initialTo");
            sparseArray.put(45, "isApplied");
            sparseArray.put(46, "isCollapsed");
            sparseArray.put(47, "isComplete");
            sparseArray.put(48, SFConstants.LEVEL_UP_IS_COMPLETED);
            sparseArray.put(49, "isFirstItem");
            sparseArray.put(50, "isFromBottomTab");
            sparseArray.put(51, "isLastItem");
            sparseArray.put(52, "isLeftTextBold");
            sparseArray.put(53, "isRightTextBold");
            sparseArray.put(54, "isSelected");
            sparseArray.put(55, "isSubView");
            sparseArray.put(56, TooltipItemAddressModel.TYPE_ITEM);
            sparseArray.put(57, "item1");
            sparseArray.put(58, "item1Model");
            sparseArray.put(59, "item2");
            sparseArray.put(60, "item2Model");
            sparseArray.put(61, "item3Model");
            sparseArray.put(62, "item4Model");
            sparseArray.put(63, "item5Model");
            sparseArray.put(64, "item6Model");
            sparseArray.put(65, "item7Model");
            sparseArray.put(66, "item8Model");
            sparseArray.put(67, "itemData");
            sparseArray.put(68, "itemSubtitle");
            sparseArray.put(69, gVZkz.gAs);
            sparseArray.put(70, "layoutManager");
            sparseArray.put(71, "leftText");
            sparseArray.put(72, "leftview");
            sparseArray.put(73, "levelToRateCount");
            sparseArray.put(74, "listener");
            sparseArray.put(75, "longSubtitle");
            sparseArray.put(76, "mTitle");
            sparseArray.put(77, "mainView");
            sparseArray.put(78, "menuModel");
            sparseArray.put(79, "model");
            sparseArray.put(80, "name");
            sparseArray.put(81, "notificationActive");
            sparseArray.put(82, "offerTag");
            sparseArray.put(83, "pagerIndicatorVisibility");
            sparseArray.put(84, "position");
            sparseArray.put(85, "product");
            sparseArray.put(86, "rating");
            sparseArray.put(87, "ratingData");
            sparseArray.put(88, "ratingModel");
            sparseArray.put(89, "ratingTotal");
            sparseArray.put(90, "reccoVh");
            sparseArray.put(91, "redirect");
            sparseArray.put(92, "reviewDate");
            sparseArray.put(93, "reviewDetail");
            sparseArray.put(94, "rightText");
            sparseArray.put(95, "rightview");
            sparseArray.put(96, "rippleImage");
            sparseArray.put(97, "roundedImageCornerRadius");
            sparseArray.put(98, "seourl");
            sparseArray.put(99, "showMoreVisibility");
            sparseArray.put(100, "showRating");
            sparseArray.put(101, "showRatingBar");
            sparseArray.put(102, "spannableName");
            sparseArray.put(103, "spannableTitle");
            sparseArray.put(104, "starNumber");
            sparseArray.put(105, TooltipItemAddressModel.TYPE_SUBVIEW);
            sparseArray.put(106, "tickerText");
            sparseArray.put(107, "timerModel");
            sparseArray.put(108, "title");
            sparseArray.put(109, "totalRatings");
            sparseArray.put(110, "totalReview");
            sparseArray.put(111, "type");
            sparseArray.put(112, SFConstants.VIEW);
            sparseArray.put(113, "viewModel");
            sparseArray.put(114, "vm");
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(28);
        INTERNAL_LAYOUT_ID_LOOKUP = sparseIntArray;
        sparseIntArray.put(GU39Hcg.activity_profile_card, 1);
        sparseIntArray.put(GU39Hcg.dialog_add_widget_bottom_sheet, 2);
        sparseIntArray.put(GU39Hcg.fragment_home_dark, 3);
        sparseIntArray.put(GU39Hcg.fragment_left_flyout, 4);
        sparseIntArray.put(GU39Hcg.fragment_left_flyout_child, 5);
        sparseIntArray.put(GU39Hcg.fragment_s_f_home_without_doodle, 6);
        sparseIntArray.put(GU39Hcg.fragment_s_home, 7);
        sparseIntArray.put(GU39Hcg.fragment_search_v2, 8);
        sparseIntArray.put(GU39Hcg.fragment_secondary, 9);
        sparseIntArray.put(GU39Hcg.fragment_secondary_dark, 10);
        sparseIntArray.put(GU39Hcg.home_debug_settings_layout, 11);
        sparseIntArray.put(GU39Hcg.home_upi_mandate_chat_push_layout, 12);
        sparseIntArray.put(GU39Hcg.home_upi_mandate_collect_layout, 13);
        sparseIntArray.put(GU39Hcg.home_upi_mandate_collect_mini_layout, 14);
        sparseIntArray.put(GU39Hcg.home_upi_mandate_container_layout, 15);
        sparseIntArray.put(GU39Hcg.home_upi_mandate_p2p_reminder, 16);
        sparseIntArray.put(GU39Hcg.home_upi_mandate_payment_layout, 17);
        sparseIntArray.put(GU39Hcg.layout_no_data, 18);
        sparseIntArray.put(GU39Hcg.left_navi_footer_layout, 19);
        sparseIntArray.put(GU39Hcg.logout_layout, 20);
        sparseIntArray.put(GU39Hcg.lyt_home_tab_fragment, 21);
        sparseIntArray.put(GU39Hcg.mute_notification_bottom_sheet, 22);
        sparseIntArray.put(GU39Hcg.profile_container_layout, 23);
        sparseIntArray.put(GU39Hcg.profile_container_layout_share, 24);
        sparseIntArray.put(GU39Hcg.security_shield_layout, 25);
        sparseIntArray.put(GU39Hcg.sf_deeplink_activity, 26);
        sparseIntArray.put(GU39Hcg.sf_deeplink_fragment, 27);
        sparseIntArray.put(GU39Hcg.sf_tool_bar_lyt, 28);
    }

    @Override // androidx.databinding.N1vNRFSd
    public List<N1vNRFSd> collectDependencies() {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new net.one97.paytm.common.widgets.DataBinderMapperImpl());
        arrayList.add(new net.one97.storefront.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.N1vNRFSd
    public String convertBrIdToString(int i10) {
        return (String) MY3jR.eszJ2B0a.get(i10);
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
        switch (i11) {
            case 1:
                if ("layout/activity_profile_card_0".equals(tag)) {
                    return new ActivityProfileCardBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for activity_profile_card is invalid. Received: " + tag);
            case 2:
                if ("layout/dialog_add_widget_bottom_sheet_0".equals(tag)) {
                    return new DialogAddWidgetBottomSheetBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for dialog_add_widget_bottom_sheet is invalid. Received: " + tag);
            case 3:
                if ("layout/fragment_home_dark_0".equals(tag)) {
                    return new FragmentHomeDarkBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_home_dark is invalid. Received: " + tag);
            case 4:
                if ("layout/fragment_left_flyout_0".equals(tag)) {
                    return new FragmentLeftFlyoutBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_left_flyout is invalid. Received: " + tag);
            case 5:
                if ("layout/fragment_left_flyout_child_0".equals(tag)) {
                    return new FragmentLeftFlyoutChildBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_left_flyout_child is invalid. Received: " + tag);
            case 6:
                if ("layout/fragment_s_f_home_without_doodle_0".equals(tag)) {
                    return new FragmentSFHomeWithoutDoodleBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_s_f_home_without_doodle is invalid. Received: " + tag);
            case 7:
                if ("layout/fragment_s_home_0".equals(tag)) {
                    return new FragmentSHomeBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_s_home is invalid. Received: " + tag);
            case 8:
                if ("layout/fragment_search_v2_0".equals(tag)) {
                    return new FragmentSearchV2BindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_search_v2 is invalid. Received: " + tag);
            case 9:
                if ("layout/fragment_secondary_0".equals(tag)) {
                    return new FragmentSecondaryBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_secondary is invalid. Received: " + tag);
            case 10:
                if ("layout/fragment_secondary_dark_0".equals(tag)) {
                    return new FragmentSecondaryDarkBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_secondary_dark is invalid. Received: " + tag);
            case 11:
                if ("layout/home_debug_settings_layout_0".equals(tag)) {
                    return new HomeDebugSettingsLayoutBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for home_debug_settings_layout is invalid. Received: " + tag);
            case 12:
                if ("layout/home_upi_mandate_chat_push_layout_0".equals(tag)) {
                    return new HomeUpiMandateChatPushLayoutBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for home_upi_mandate_chat_push_layout is invalid. Received: " + tag);
            case 13:
                if ("layout/home_upi_mandate_collect_layout_0".equals(tag)) {
                    return new HomeUpiMandateCollectLayoutBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for home_upi_mandate_collect_layout is invalid. Received: " + tag);
            case 14:
                if ("layout/home_upi_mandate_collect_mini_layout_0".equals(tag)) {
                    return new HomeUpiMandateCollectMiniLayoutBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for home_upi_mandate_collect_mini_layout is invalid. Received: " + tag);
            case 15:
                if ("layout/home_upi_mandate_container_layout_0".equals(tag)) {
                    return new HomeUpiMandateContainerLayoutBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for home_upi_mandate_container_layout is invalid. Received: " + tag);
            case 16:
                if ("layout/home_upi_mandate_p2p_reminder_0".equals(tag)) {
                    return new HomeUpiMandateP2pReminderBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for home_upi_mandate_p2p_reminder is invalid. Received: " + tag);
            case 17:
                if ("layout/home_upi_mandate_payment_layout_0".equals(tag)) {
                    return new HomeUpiMandatePaymentLayoutBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for home_upi_mandate_payment_layout is invalid. Received: " + tag);
            case 18:
                if ("layout/layout_no_data_0".equals(tag)) {
                    return new LayoutNoDataBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_no_data is invalid. Received: " + tag);
            case 19:
                if ("layout/left_navi_footer_layout_0".equals(tag)) {
                    return new LeftNaviFooterLayoutBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for left_navi_footer_layout is invalid. Received: " + tag);
            case 20:
                if ("layout/logout_layout_0".equals(tag)) {
                    return new LogoutLayoutBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for logout_layout is invalid. Received: " + tag);
            case 21:
                if ("layout/lyt_home_tab_fragment_0".equals(tag)) {
                    return new LytHomeTabFragmentBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for lyt_home_tab_fragment is invalid. Received: " + tag);
            case 22:
                if ("layout/mute_notification_bottom_sheet_0".equals(tag)) {
                    return new MuteNotificationBottomSheetBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for mute_notification_bottom_sheet is invalid. Received: " + tag);
            case 23:
                if ("layout/profile_container_layout_0".equals(tag)) {
                    return new ProfileContainerLayoutBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for profile_container_layout is invalid. Received: " + tag);
            case 24:
                if ("layout/profile_container_layout_share_0".equals(tag)) {
                    return new ProfileContainerLayoutShareBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for profile_container_layout_share is invalid. Received: " + tag);
            case 25:
                if ("layout/security_shield_layout_0".equals(tag)) {
                    return new SecurityShieldLayoutBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for security_shield_layout is invalid. Received: " + tag);
            case 26:
                if ("layout/sf_deeplink_activity_0".equals(tag)) {
                    return new SfDeeplinkActivityBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for sf_deeplink_activity is invalid. Received: " + tag);
            case 27:
                if ("layout/sf_deeplink_fragment_0".equals(tag)) {
                    return new SfDeeplinkFragmentBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for sf_deeplink_fragment is invalid. Received: " + tag);
            case 28:
                if ("layout/sf_tool_bar_lyt_0".equals(tag)) {
                    return new SfToolBarLytBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for sf_tool_bar_lyt is invalid. Received: " + tag);
            default:
                return null;
        }
    }

    @Override // androidx.databinding.N1vNRFSd
    public int getLayoutId(String str) {
        Integer num;
        if (str == null || (num = (Integer) AAnYcst.eszJ2B0a.get(str)) == null) {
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
