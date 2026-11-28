package net.one97.paytm.upi;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import com.google.firebase.remoteconfig.ktx.rt.DxFIWmn;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.one97.paytm.upi.databinding.ActivityMandateConfirmationFragmentBindingImpl;
import net.one97.paytm.upi.databinding.AddBankItemUpiMandateProfileAccountBindingImpl;
import net.one97.paytm.upi.databinding.CancelPaymentBottomSheetBindingImpl;
import net.one97.paytm.upi.databinding.FragmentBankRemovalConsentBindingImpl;
import net.one97.paytm.upi.databinding.FragmentDefferedMandatePosttxnBindingImpl;
import net.one97.paytm.upi.databinding.FragmentMandatePosttxnBindingImpl;
import net.one97.paytm.upi.databinding.FragmentUpiMandateMoneyRequestDialogBindingImpl;
import net.one97.paytm.upi.databinding.IpoListingFragmentBindingImpl;
import net.one97.paytm.upi.databinding.ItemMandateMainLayoutBindingImpl;
import net.one97.paytm.upi.databinding.ItemUpiMandateProfileAccountBindingImpl;
import net.one97.paytm.upi.databinding.ItemViewContactPermissionBindingImpl;
import net.one97.paytm.upi.databinding.ItemViewEmptyBindingImpl;
import net.one97.paytm.upi.databinding.ItemViewIpoHeaderBindingImpl;
import net.one97.paytm.upi.databinding.ItemViewIpoNotificationBindingImpl;
import net.one97.paytm.upi.databinding.ItemViewIpoPendingRequestBindingImpl;
import net.one97.paytm.upi.databinding.ItemViewIpoScheduledBindingImpl;
import net.one97.paytm.upi.databinding.ItemViewIpoScheduledTitleBindingImpl;
import net.one97.paytm.upi.databinding.ItemViewKnowMoreBindingImpl;
import net.one97.paytm.upi.databinding.ItemViewMandateDetailBindingImpl;
import net.one97.paytm.upi.databinding.ItemViewMandateStatusDetailBindingImpl;
import net.one97.paytm.upi.databinding.ItemViewNoNetworkBindingImpl;
import net.one97.paytm.upi.databinding.ItemViewProgressBindingImpl;
import net.one97.paytm.upi.databinding.ItemViewUpcomingScheduledBindingImpl;
import net.one97.paytm.upi.databinding.ItemviewToMobileNumberBindingImpl;
import net.one97.paytm.upi.databinding.LayoutViewIpoDetailFragmentBindingImpl;
import net.one97.paytm.upi.databinding.LayoutViewMendateDetailFragmentBindingImpl;
import net.one97.paytm.upi.databinding.MandateListingFragmentBindingImpl;
import net.one97.paytm.upi.databinding.MandateViewDetailFragmentBindingImpl;
import net.one97.paytm.upi.databinding.UpiDeeplinkResolverBindingImpl;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class DataBinderMapperImpl extends androidx.databinding.N1vNRFSd {
    private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP;
    private static final int LAYOUT_ACTIVITYMANDATECONFIRMATIONFRAGMENT = 1;
    private static final int LAYOUT_ADDBANKITEMUPIMANDATEPROFILEACCOUNT = 2;
    private static final int LAYOUT_CANCELPAYMENTBOTTOMSHEET = 3;
    private static final int LAYOUT_FRAGMENTBANKREMOVALCONSENT = 4;
    private static final int LAYOUT_FRAGMENTDEFFEREDMANDATEPOSTTXN = 5;
    private static final int LAYOUT_FRAGMENTMANDATEPOSTTXN = 6;
    private static final int LAYOUT_FRAGMENTUPIMANDATEMONEYREQUESTDIALOG = 7;
    private static final int LAYOUT_IPOLISTINGFRAGMENT = 8;
    private static final int LAYOUT_ITEMMANDATEMAINLAYOUT = 9;
    private static final int LAYOUT_ITEMUPIMANDATEPROFILEACCOUNT = 10;
    private static final int LAYOUT_ITEMVIEWCONTACTPERMISSION = 11;
    private static final int LAYOUT_ITEMVIEWEMPTY = 12;
    private static final int LAYOUT_ITEMVIEWIPOHEADER = 13;
    private static final int LAYOUT_ITEMVIEWIPONOTIFICATION = 14;
    private static final int LAYOUT_ITEMVIEWIPOPENDINGREQUEST = 15;
    private static final int LAYOUT_ITEMVIEWIPOSCHEDULED = 16;
    private static final int LAYOUT_ITEMVIEWIPOSCHEDULEDTITLE = 17;
    private static final int LAYOUT_ITEMVIEWKNOWMORE = 18;
    private static final int LAYOUT_ITEMVIEWMANDATEDETAIL = 19;
    private static final int LAYOUT_ITEMVIEWMANDATESTATUSDETAIL = 20;
    private static final int LAYOUT_ITEMVIEWNONETWORK = 21;
    private static final int LAYOUT_ITEMVIEWPROGRESS = 22;
    private static final int LAYOUT_ITEMVIEWTOMOBILENUMBER = 24;
    private static final int LAYOUT_ITEMVIEWUPCOMINGSCHEDULED = 23;
    private static final int LAYOUT_LAYOUTVIEWIPODETAILFRAGMENT = 25;
    private static final int LAYOUT_LAYOUTVIEWMENDATEDETAILFRAGMENT = 26;
    private static final int LAYOUT_MANDATELISTINGFRAGMENT = 27;
    private static final int LAYOUT_MANDATEVIEWDETAILFRAGMENT = 28;
    private static final int LAYOUT_UPIDEEPLINKRESOLVER = 29;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes4.dex */
    public static class AAnYcst {
        public static final HashMap eszJ2B0a;

        static {
            HashMap map = new HashMap(29);
            eszJ2B0a = map;
            map.put("layout/activity_mandate_confirmation_fragment_0", Integer.valueOf(SFMiYa.activity_mandate_confirmation_fragment));
            map.put("layout/add_bank_item_upi_mandate_profile_account_0", Integer.valueOf(SFMiYa.add_bank_item_upi_mandate_profile_account));
            map.put("layout/cancel_payment_bottom_sheet_0", Integer.valueOf(SFMiYa.cancel_payment_bottom_sheet));
            map.put("layout/fragment_bank_removal_consent_0", Integer.valueOf(SFMiYa.fragment_bank_removal_consent));
            map.put("layout/fragment_deffered_mandate_posttxn_0", Integer.valueOf(SFMiYa.fragment_deffered_mandate_posttxn));
            map.put("layout/fragment_mandate_posttxn_0", Integer.valueOf(SFMiYa.fragment_mandate_posttxn));
            map.put("layout/fragment_upi_mandate_money_request_dialog_0", Integer.valueOf(SFMiYa.fragment_upi_mandate_money_request_dialog));
            map.put("layout/ipo_listing_fragment_0", Integer.valueOf(SFMiYa.ipo_listing_fragment));
            map.put("layout/item_mandate_main_layout_0", Integer.valueOf(SFMiYa.item_mandate_main_layout));
            map.put("layout/item_upi_mandate_profile_account_0", Integer.valueOf(SFMiYa.item_upi_mandate_profile_account));
            map.put("layout/item_view_contact_permission_0", Integer.valueOf(SFMiYa.item_view_contact_permission));
            map.put("layout/item_view_empty_0", Integer.valueOf(SFMiYa.item_view_empty));
            map.put("layout/item_view_ipo_header_0", Integer.valueOf(SFMiYa.item_view_ipo_header));
            map.put("layout/item_view_ipo_notification_0", Integer.valueOf(SFMiYa.item_view_ipo_notification));
            map.put("layout/item_view_ipo_pending_request_0", Integer.valueOf(SFMiYa.item_view_ipo_pending_request));
            map.put("layout/item_view_ipo_scheduled_0", Integer.valueOf(SFMiYa.item_view_ipo_scheduled));
            map.put("layout/item_view_ipo_scheduled_title_0", Integer.valueOf(SFMiYa.item_view_ipo_scheduled_title));
            map.put("layout/item_view_know_more_0", Integer.valueOf(SFMiYa.item_view_know_more));
            map.put("layout/item_view_mandate_detail_0", Integer.valueOf(SFMiYa.item_view_mandate_detail));
            map.put("layout/item_view_mandate_status_detail_0", Integer.valueOf(SFMiYa.item_view_mandate_status_detail));
            map.put("layout/item_view_no_network_0", Integer.valueOf(SFMiYa.item_view_no_network));
            map.put("layout/item_view_progress_0", Integer.valueOf(SFMiYa.item_view_progress));
            map.put("layout/item_view_upcoming_scheduled_0", Integer.valueOf(SFMiYa.item_view_upcoming_scheduled));
            map.put("layout/itemview_to_mobile_number_0", Integer.valueOf(SFMiYa.itemview_to_mobile_number));
            map.put("layout/layout_view_ipo_detail_fragment_0", Integer.valueOf(SFMiYa.layout_view_ipo_detail_fragment));
            map.put("layout/layout_view_mendate_detail_fragment_0", Integer.valueOf(SFMiYa.layout_view_mendate_detail_fragment));
            map.put("layout/mandate_listing_fragment_0", Integer.valueOf(SFMiYa.mandate_listing_fragment));
            map.put("layout/mandate_view_detail_fragment_0", Integer.valueOf(SFMiYa.mandate_view_detail_fragment));
            map.put("layout/upi_deeplink_resolver_0", Integer.valueOf(SFMiYa.upi_deeplink_resolver));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes4.dex */
    public static class MY3jR {
        public static final SparseArray eszJ2B0a;

        static {
            SparseArray sparseArray = new SparseArray(109);
            eszJ2B0a = sparseArray;
            sparseArray.put(1, "CTAModel");
            sparseArray.put(0, "_all");
            sparseArray.put(2, "actionModel");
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
            sparseArray.put(13, "bottomBankUIModel");
            sparseArray.put(14, "callback");
            sparseArray.put(15, "category");
            sparseArray.put(16, "clickhandler");
            sparseArray.put(17, "customAction");
            sparseArray.put(18, "darkModeEnabled");
            sparseArray.put(19, "data");
            sparseArray.put(20, "dataModel");
            sparseArray.put(21, "defaultItemData");
            sparseArray.put(22, "dialogDataModel");
            sparseArray.put(23, "disableCTA");
            sparseArray.put(24, "disableImages");
            sparseArray.put(25, "dismissAction");
            sparseArray.put(26, "entityIdentifier");
            sparseArray.put(27, p497q7.SFMiYa.TAG_ENTITY_TYPE);
            sparseArray.put(28, "expiryTime");
            sparseArray.put(29, "following");
            sparseArray.put(30, "format");
            sparseArray.put(31, "fragment");
            sparseArray.put(32, "handle");
            sparseArray.put(33, "handler");
            sparseArray.put(34, "handlerVH");
            sparseArray.put(35, "headerWidget");
            sparseArray.put(36, "headerWidgetItem");
            sparseArray.put(37, "holder");
            sparseArray.put(38, "id");
            sparseArray.put(39, p497q7.SFMiYa.KEY_CONTACT_IMAGEURL);
            sparseArray.put(40, "initialFrom");
            sparseArray.put(41, "initialTo");
            sparseArray.put(42, "isApplied");
            sparseArray.put(43, "isCollapsed");
            sparseArray.put(44, "isComplete");
            sparseArray.put(45, SFConstants.LEVEL_UP_IS_COMPLETED);
            sparseArray.put(46, "isFirstItem");
            sparseArray.put(47, "isLastItem");
            sparseArray.put(48, "isLeftTextBold");
            sparseArray.put(49, "isRightTextBold");
            sparseArray.put(50, "isSelected");
            sparseArray.put(51, "isSubView");
            sparseArray.put(52, TooltipItemAddressModel.TYPE_ITEM);
            sparseArray.put(53, "item1Model");
            sparseArray.put(54, "item2");
            sparseArray.put(55, "item2Model");
            sparseArray.put(56, "item3Model");
            sparseArray.put(57, "item4Model");
            sparseArray.put(58, "item5Model");
            sparseArray.put(59, "item6Model");
            sparseArray.put(60, "item7Model");
            sparseArray.put(61, "item8Model");
            sparseArray.put(62, "itemData");
            sparseArray.put(63, "itemSubtitle");
            sparseArray.put(64, "label");
            sparseArray.put(65, "layoutManager");
            sparseArray.put(66, "leftText");
            sparseArray.put(67, "leftview");
            sparseArray.put(68, "levelToRateCount");
            sparseArray.put(69, "listener");
            sparseArray.put(70, "longSubtitle");
            sparseArray.put(71, "mTitle");
            sparseArray.put(72, "mainView");
            sparseArray.put(73, "mandateSource");
            sparseArray.put(74, "menuModel");
            sparseArray.put(75, "model");
            sparseArray.put(76, "name");
            sparseArray.put(77, "notificationActive");
            sparseArray.put(78, "offerTag");
            sparseArray.put(79, "pagerIndicatorVisibility");
            sparseArray.put(80, "permissionNeverAskAgain");
            sparseArray.put(81, "position");
            sparseArray.put(82, "product");
            sparseArray.put(83, "rating");
            sparseArray.put(84, "ratingData");
            sparseArray.put(85, "ratingModel");
            sparseArray.put(86, "ratingTotal");
            sparseArray.put(87, "reccoVh");
            sparseArray.put(88, "redirect");
            sparseArray.put(89, "reviewDate");
            sparseArray.put(90, "reviewDetail");
            sparseArray.put(91, "rightText");
            sparseArray.put(92, "rightview");
            sparseArray.put(93, "rippleImage");
            sparseArray.put(94, "seourl");
            sparseArray.put(95, "showMoreVisibility");
            sparseArray.put(96, "showRating");
            sparseArray.put(97, "showRatingBar");
            sparseArray.put(98, "starNumber");
            sparseArray.put(99, TooltipItemAddressModel.TYPE_SUBVIEW);
            sparseArray.put(100, "tickerText");
            sparseArray.put(101, "timerModel");
            sparseArray.put(102, "title");
            sparseArray.put(103, DxFIWmn.UtLdCNJyz);
            sparseArray.put(104, "totalReview");
            sparseArray.put(105, "type");
            sparseArray.put(106, "uiData");
            sparseArray.put(107, SFConstants.VIEW);
            sparseArray.put(108, "viewModel");
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(29);
        INTERNAL_LAYOUT_ID_LOOKUP = sparseIntArray;
        sparseIntArray.put(SFMiYa.activity_mandate_confirmation_fragment, 1);
        sparseIntArray.put(SFMiYa.add_bank_item_upi_mandate_profile_account, 2);
        sparseIntArray.put(SFMiYa.cancel_payment_bottom_sheet, 3);
        sparseIntArray.put(SFMiYa.fragment_bank_removal_consent, 4);
        sparseIntArray.put(SFMiYa.fragment_deffered_mandate_posttxn, 5);
        sparseIntArray.put(SFMiYa.fragment_mandate_posttxn, 6);
        sparseIntArray.put(SFMiYa.fragment_upi_mandate_money_request_dialog, 7);
        sparseIntArray.put(SFMiYa.ipo_listing_fragment, 8);
        sparseIntArray.put(SFMiYa.item_mandate_main_layout, 9);
        sparseIntArray.put(SFMiYa.item_upi_mandate_profile_account, 10);
        sparseIntArray.put(SFMiYa.item_view_contact_permission, 11);
        sparseIntArray.put(SFMiYa.item_view_empty, 12);
        sparseIntArray.put(SFMiYa.item_view_ipo_header, 13);
        sparseIntArray.put(SFMiYa.item_view_ipo_notification, 14);
        sparseIntArray.put(SFMiYa.item_view_ipo_pending_request, 15);
        sparseIntArray.put(SFMiYa.item_view_ipo_scheduled, 16);
        sparseIntArray.put(SFMiYa.item_view_ipo_scheduled_title, 17);
        sparseIntArray.put(SFMiYa.item_view_know_more, 18);
        sparseIntArray.put(SFMiYa.item_view_mandate_detail, 19);
        sparseIntArray.put(SFMiYa.item_view_mandate_status_detail, 20);
        sparseIntArray.put(SFMiYa.item_view_no_network, 21);
        sparseIntArray.put(SFMiYa.item_view_progress, 22);
        sparseIntArray.put(SFMiYa.item_view_upcoming_scheduled, 23);
        sparseIntArray.put(SFMiYa.itemview_to_mobile_number, 24);
        sparseIntArray.put(SFMiYa.layout_view_ipo_detail_fragment, 25);
        sparseIntArray.put(SFMiYa.layout_view_mendate_detail_fragment, 26);
        sparseIntArray.put(SFMiYa.mandate_listing_fragment, 27);
        sparseIntArray.put(SFMiYa.mandate_view_detail_fragment, 28);
        sparseIntArray.put(SFMiYa.upi_deeplink_resolver, 29);
    }

    @Override // androidx.databinding.N1vNRFSd
    public List<androidx.databinding.N1vNRFSd> collectDependencies() {
        ArrayList arrayList = new ArrayList(5);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new net.one97.paytm.common.widgets.DataBinderMapperImpl());
        arrayList.add(new net.one97.paytm.postpaymentsdk.DataBinderMapperImpl());
        arrayList.add(new net.one97.paytm.upiplugin.DataBinderMapperImpl());
        arrayList.add(new net.one97.storefront.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.N1vNRFSd
    public String convertBrIdToString(int i10) {
        return (String) MY3jR.eszJ2B0a.get(i10);
    }

    @Override // androidx.databinding.N1vNRFSd
    public androidx.databinding.VI3TfJlk getDataBinder(androidx.databinding.XbU7b xbU7b, View view, int i10) {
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
                if ("layout/activity_mandate_confirmation_fragment_0".equals(tag)) {
                    return new ActivityMandateConfirmationFragmentBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for activity_mandate_confirmation_fragment is invalid. Received: " + tag);
            case 2:
                if ("layout/add_bank_item_upi_mandate_profile_account_0".equals(tag)) {
                    return new AddBankItemUpiMandateProfileAccountBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for add_bank_item_upi_mandate_profile_account is invalid. Received: " + tag);
            case 3:
                if ("layout/cancel_payment_bottom_sheet_0".equals(tag)) {
                    return new CancelPaymentBottomSheetBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for cancel_payment_bottom_sheet is invalid. Received: " + tag);
            case 4:
                if ("layout/fragment_bank_removal_consent_0".equals(tag)) {
                    return new FragmentBankRemovalConsentBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_bank_removal_consent is invalid. Received: " + tag);
            case 5:
                if ("layout/fragment_deffered_mandate_posttxn_0".equals(tag)) {
                    return new FragmentDefferedMandatePosttxnBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_deffered_mandate_posttxn is invalid. Received: " + tag);
            case 6:
                if ("layout/fragment_mandate_posttxn_0".equals(tag)) {
                    return new FragmentMandatePosttxnBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_mandate_posttxn is invalid. Received: " + tag);
            case 7:
                if ("layout/fragment_upi_mandate_money_request_dialog_0".equals(tag)) {
                    return new FragmentUpiMandateMoneyRequestDialogBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_upi_mandate_money_request_dialog is invalid. Received: " + tag);
            case 8:
                if ("layout/ipo_listing_fragment_0".equals(tag)) {
                    return new IpoListingFragmentBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for ipo_listing_fragment is invalid. Received: " + tag);
            case 9:
                if ("layout/item_mandate_main_layout_0".equals(tag)) {
                    return new ItemMandateMainLayoutBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_mandate_main_layout is invalid. Received: " + tag);
            case 10:
                if ("layout/item_upi_mandate_profile_account_0".equals(tag)) {
                    return new ItemUpiMandateProfileAccountBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_upi_mandate_profile_account is invalid. Received: " + tag);
            case 11:
                if ("layout/item_view_contact_permission_0".equals(tag)) {
                    return new ItemViewContactPermissionBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_view_contact_permission is invalid. Received: " + tag);
            case 12:
                if ("layout/item_view_empty_0".equals(tag)) {
                    return new ItemViewEmptyBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_view_empty is invalid. Received: " + tag);
            case 13:
                if ("layout/item_view_ipo_header_0".equals(tag)) {
                    return new ItemViewIpoHeaderBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_view_ipo_header is invalid. Received: " + tag);
            case 14:
                if ("layout/item_view_ipo_notification_0".equals(tag)) {
                    return new ItemViewIpoNotificationBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_view_ipo_notification is invalid. Received: " + tag);
            case 15:
                if ("layout/item_view_ipo_pending_request_0".equals(tag)) {
                    return new ItemViewIpoPendingRequestBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_view_ipo_pending_request is invalid. Received: " + tag);
            case 16:
                if ("layout/item_view_ipo_scheduled_0".equals(tag)) {
                    return new ItemViewIpoScheduledBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_view_ipo_scheduled is invalid. Received: " + tag);
            case 17:
                if ("layout/item_view_ipo_scheduled_title_0".equals(tag)) {
                    return new ItemViewIpoScheduledTitleBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_view_ipo_scheduled_title is invalid. Received: " + tag);
            case 18:
                if ("layout/item_view_know_more_0".equals(tag)) {
                    return new ItemViewKnowMoreBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_view_know_more is invalid. Received: " + tag);
            case 19:
                if ("layout/item_view_mandate_detail_0".equals(tag)) {
                    return new ItemViewMandateDetailBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_view_mandate_detail is invalid. Received: " + tag);
            case 20:
                if ("layout/item_view_mandate_status_detail_0".equals(tag)) {
                    return new ItemViewMandateStatusDetailBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_view_mandate_status_detail is invalid. Received: " + tag);
            case 21:
                if ("layout/item_view_no_network_0".equals(tag)) {
                    return new ItemViewNoNetworkBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_view_no_network is invalid. Received: " + tag);
            case 22:
                if ("layout/item_view_progress_0".equals(tag)) {
                    return new ItemViewProgressBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_view_progress is invalid. Received: " + tag);
            case 23:
                if ("layout/item_view_upcoming_scheduled_0".equals(tag)) {
                    return new ItemViewUpcomingScheduledBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_view_upcoming_scheduled is invalid. Received: " + tag);
            case 24:
                if ("layout/itemview_to_mobile_number_0".equals(tag)) {
                    return new ItemviewToMobileNumberBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for itemview_to_mobile_number is invalid. Received: " + tag);
            case 25:
                if ("layout/layout_view_ipo_detail_fragment_0".equals(tag)) {
                    return new LayoutViewIpoDetailFragmentBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_view_ipo_detail_fragment is invalid. Received: " + tag);
            case 26:
                if ("layout/layout_view_mendate_detail_fragment_0".equals(tag)) {
                    return new LayoutViewMendateDetailFragmentBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_view_mendate_detail_fragment is invalid. Received: " + tag);
            case 27:
                if ("layout/mandate_listing_fragment_0".equals(tag)) {
                    return new MandateListingFragmentBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for mandate_listing_fragment is invalid. Received: " + tag);
            case 28:
                if ("layout/mandate_view_detail_fragment_0".equals(tag)) {
                    return new MandateViewDetailFragmentBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for mandate_view_detail_fragment is invalid. Received: " + tag);
            case 29:
                if ("layout/upi_deeplink_resolver_0".equals(tag)) {
                    return new UpiDeeplinkResolverBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for upi_deeplink_resolver is invalid. Received: " + tag);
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
    public androidx.databinding.VI3TfJlk getDataBinder(androidx.databinding.XbU7b xbU7b, View[] viewArr, int i10) {
        if (viewArr == null || viewArr.length == 0 || INTERNAL_LAYOUT_ID_LOOKUP.get(i10) <= 0 || viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }
}
