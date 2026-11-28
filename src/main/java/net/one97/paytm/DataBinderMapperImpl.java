package net.one97.paytm;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.one97.paytm.databinding.ActivitySfHomeDebugBindingImpl;
import net.one97.paytm.databinding.ActivityThreepwebViewBindingImpl;
import net.one97.paytm.databinding.FragmentDynamicModuleLoaderBindingImpl;
import net.one97.paytm.databinding.FragmentDynamicModuleLoaderBottomsheetBindingImpl;
import net.one97.paytm.databinding.LayoutBusBookingDetailsBindingImpl;
import net.one97.paytm.databinding.LayoutFlightBookingDetailsBindingImpl;
import net.one97.paytm.databinding.LayoutTimerViewBindingImpl;
import net.one97.paytm.databinding.LayoutTrainBookingDetailsBindingImpl;
import net.one97.paytm.databinding.MultipleItemDynamicModuleLoaderBindingImpl;
import net.one97.paytm.databinding.SingleItemDynamicModuleLoaderBindingImpl;
import net.one97.paytm.databinding.SingleItemFullscreenDynamicModuleLoaderBindingImpl;
import net.one97.paytm.databinding.ViewFlightJourneyDetailsBindingImpl;
import net.one97.paytm.scannpay.BR;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p346l8.IjfY.LwAUqfUpxBRxY;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class DataBinderMapperImpl extends androidx.databinding.N1vNRFSd {
    private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP;
    private static final int LAYOUT_ACTIVITYSFHOMEDEBUG = 1;
    private static final int LAYOUT_ACTIVITYTHREEPWEBVIEW = 2;
    private static final int LAYOUT_FRAGMENTDYNAMICMODULELOADER = 3;
    private static final int LAYOUT_FRAGMENTDYNAMICMODULELOADERBOTTOMSHEET = 4;
    private static final int LAYOUT_LAYOUTBUSBOOKINGDETAILS = 5;
    private static final int LAYOUT_LAYOUTFLIGHTBOOKINGDETAILS = 6;
    private static final int LAYOUT_LAYOUTTIMERVIEW = 7;
    private static final int LAYOUT_LAYOUTTRAINBOOKINGDETAILS = 8;
    private static final int LAYOUT_MULTIPLEITEMDYNAMICMODULELOADER = 9;
    private static final int LAYOUT_SINGLEITEMDYNAMICMODULELOADER = 10;
    private static final int LAYOUT_SINGLEITEMFULLSCREENDYNAMICMODULELOADER = 11;
    private static final int LAYOUT_VIEWFLIGHTJOURNEYDETAILS = 12;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static class AAnYcst {
        public static final HashMap eszJ2B0a;

        static {
            HashMap map = new HashMap(12);
            eszJ2B0a = map;
            map.put("layout/activity_sf_home_debug_0", Integer.valueOf(R.layout.activity_sf_home_debug));
            map.put("layout/activity_threepweb_view_0", Integer.valueOf(R.layout.activity_threepweb_view));
            map.put("layout/fragment_dynamic_module_loader_0", Integer.valueOf(R.layout.fragment_dynamic_module_loader));
            map.put("layout/fragment_dynamic_module_loader_bottomsheet_0", Integer.valueOf(R.layout.fragment_dynamic_module_loader_bottomsheet));
            map.put("layout/layout_bus_booking_details_0", Integer.valueOf(R.layout.layout_bus_booking_details));
            map.put("layout/layout_flight_booking_details_0", Integer.valueOf(R.layout.layout_flight_booking_details));
            map.put("layout/layout_timer_view_0", Integer.valueOf(R.layout.layout_timer_view));
            map.put("layout/layout_train_booking_details_0", Integer.valueOf(R.layout.layout_train_booking_details));
            map.put("layout/multiple_item_dynamic_module_loader_0", Integer.valueOf(R.layout.multiple_item_dynamic_module_loader));
            map.put("layout/single_item_dynamic_module_loader_0", Integer.valueOf(R.layout.single_item_dynamic_module_loader));
            map.put("layout/single_item_fullscreen_dynamic_module_loader_0", Integer.valueOf(R.layout.single_item_fullscreen_dynamic_module_loader));
            map.put("layout/view_flight_journey_details_0", Integer.valueOf(R.layout.view_flight_journey_details));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static class MY3jR {
        public static final SparseArray eszJ2B0a;

        static {
            SparseArray sparseArray = new SparseArray(145);
            eszJ2B0a = sparseArray;
            sparseArray.put(1, "CTAModel");
            sparseArray.put(0, "_all");
            sparseArray.put(2, "actionModel");
            sparseArray.put(3, "activity");
            sparseArray.put(4, "actualPos1");
            sparseArray.put(5, "actualPos2");
            sparseArray.put(6, "actualPos3");
            sparseArray.put(7, "actualPos4");
            sparseArray.put(8, "actualPos5");
            sparseArray.put(9, "actualPos6");
            sparseArray.put(10, "actualPos7");
            sparseArray.put(11, "actualPos8");
            sparseArray.put(12, "adapter");
            sparseArray.put(13, "allNetBankingViewModel");
            sparseArray.put(14, "aoaWalletViewModel");
            sparseArray.put(15, "avgRating");
            sparseArray.put(16, "bankMandateSubDetailsViewModel");
            sparseArray.put(17, "bankMandateViewModel");
            sparseArray.put(18, "bankViewModel");
            sparseArray.put(19, "bgColor");
            sparseArray.put(20, "bottomBankUIModel");
            sparseArray.put(21, "callback");
            sparseArray.put(22, "category");
            sparseArray.put(23, "clickHandler");
            sparseArray.put(24, "clickhandler");
            sparseArray.put(25, "cornerRadius");
            sparseArray.put(26, "customAction");
            sparseArray.put(27, "cvvHelpModel");
            sparseArray.put(28, "darkModeEnabled");
            sparseArray.put(29, "data");
            sparseArray.put(30, "dataModel");
            sparseArray.put(31, "debitCardModel");
            sparseArray.put(32, "defaultItemData");
            sparseArray.put(33, "dialog");
            sparseArray.put(34, "dialogDataModel");
            sparseArray.put(35, "disableCTA");
            sparseArray.put(36, "disableImages");
            sparseArray.put(37, "dismissAction");
            sparseArray.put(38, "emiViewModel");
            sparseArray.put(39, "entityIdentifier");
            sparseArray.put(40, p497q7.SFMiYa.TAG_ENTITY_TYPE);
            sparseArray.put(41, "expiryTime");
            sparseArray.put(42, "filterApplied");
            sparseArray.put(43, "first");
            sparseArray.put(44, "following");
            sparseArray.put(45, "format");
            sparseArray.put(46, "fragment");
            sparseArray.put(47, "handle");
            sparseArray.put(48, "handler");
            sparseArray.put(49, "handlerVH");
            sparseArray.put(50, "headerWidget");
            sparseArray.put(51, "headerWidgetItem");
            sparseArray.put(52, "holder");
            sparseArray.put(53, "id");
            sparseArray.put(54, p497q7.SFMiYa.KEY_CONTACT_IMAGEURL);
            sparseArray.put(55, "initialFrom");
            sparseArray.put(56, "initialTo");
            sparseArray.put(57, "instrumentSheetViewModel");
            sparseArray.put(58, "isApplied");
            sparseArray.put(59, "isCollapsed");
            sparseArray.put(60, "isComplete");
            sparseArray.put(61, SFConstants.LEVEL_UP_IS_COMPLETED);
            sparseArray.put(62, "isFirstItem");
            sparseArray.put(63, "isFromBottomTab");
            sparseArray.put(64, "isHorizontal");
            sparseArray.put(65, "isLastItem");
            sparseArray.put(66, "isLeftTextBold");
            sparseArray.put(67, LwAUqfUpxBRxY.iWHBlGHzio);
            sparseArray.put(68, "isSelected");
            sparseArray.put(69, "isSubView");
            sparseArray.put(70, TooltipItemAddressModel.TYPE_ITEM);
            sparseArray.put(71, "item1");
            sparseArray.put(72, "item1Model");
            sparseArray.put(73, "item2");
            sparseArray.put(74, "item2Model");
            sparseArray.put(75, "item3Model");
            sparseArray.put(76, "item4Model");
            sparseArray.put(77, "item5Model");
            sparseArray.put(78, "item6Model");
            sparseArray.put(79, "item7Model");
            sparseArray.put(80, "item8Model");
            sparseArray.put(81, "itemData");
            sparseArray.put(82, "itemSubtitle");
            sparseArray.put(83, "label");
            sparseArray.put(84, "layoutManager");
            sparseArray.put(85, "leftText");
            sparseArray.put(86, "leftview");
            sparseArray.put(87, "levelToRateCount");
            sparseArray.put(88, "listener");
            sparseArray.put(89, "longSubtitle");
            sparseArray.put(90, "mTitle");
            sparseArray.put(91, "mainView");
            sparseArray.put(92, "mandateSource");
            sparseArray.put(93, "menuModel");
            sparseArray.put(94, "model");
            sparseArray.put(95, "name");
            sparseArray.put(96, "netBankingViewModel");
            sparseArray.put(97, "notificationActive");
            sparseArray.put(98, "offerTag");
            sparseArray.put(99, "pagerIndicatorVisibility");
            sparseArray.put(100, "pendingRequests");
            sparseArray.put(101, "permissionNeverAskAgain");
            sparseArray.put(102, "position");
            sparseArray.put(103, "product");
            sparseArray.put(104, "rating");
            sparseArray.put(105, "ratingData");
            sparseArray.put(106, "ratingModel");
            sparseArray.put(107, "ratingTotal");
            sparseArray.put(108, "reccoVh");
            sparseArray.put(109, "redirect");
            sparseArray.put(110, "reviewDate");
            sparseArray.put(111, "reviewDetail");
            sparseArray.put(112, "rightText");
            sparseArray.put(113, "rightview");
            sparseArray.put(114, "rippleImage");
            sparseArray.put(115, "roundedImageCornerRadius");
            sparseArray.put(116, "saveCardModel");
            sparseArray.put(117, "selectedInstrumentSheetViewModel");
            sparseArray.put(118, "seourl");
            sparseArray.put(119, "showMoreVisibility");
            sparseArray.put(120, "showRating");
            sparseArray.put(121, "showRatingBar");
            sparseArray.put(122, "spannableName");
            sparseArray.put(123, "spannableTitle");
            sparseArray.put(124, "starNumber");
            sparseArray.put(125, "state");
            sparseArray.put(126, "subscriptonState");
            sparseArray.put(127, TooltipItemAddressModel.TYPE_SUBVIEW);
            sparseArray.put(128, "tickerText");
            sparseArray.put(129, "timerModel");
            sparseArray.put(130, "title");
            sparseArray.put(131, "totalRatings");
            sparseArray.put(132, "totalReview");
            sparseArray.put(133, "transcationViewModel");
            sparseArray.put(134, "type");
            sparseArray.put(135, "uiData");
            sparseArray.put(136, "upiCollectModel");
            sparseArray.put(137, "upiLimitExhaustMessage");
            sparseArray.put(BR.view, SFConstants.VIEW);
            sparseArray.put(139, "viewController");
            sparseArray.put(BR.viewModel, "viewModel");
            sparseArray.put(141, "viewmodel");
            sparseArray.put(142, "visibilityController");
            sparseArray.put(143, "vm");
            sparseArray.put(144, "walletViewModel");
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(12);
        INTERNAL_LAYOUT_ID_LOOKUP = sparseIntArray;
        sparseIntArray.put(R.layout.activity_sf_home_debug, 1);
        sparseIntArray.put(R.layout.activity_threepweb_view, 2);
        sparseIntArray.put(R.layout.fragment_dynamic_module_loader, 3);
        sparseIntArray.put(R.layout.fragment_dynamic_module_loader_bottomsheet, 4);
        sparseIntArray.put(R.layout.layout_bus_booking_details, 5);
        sparseIntArray.put(R.layout.layout_flight_booking_details, 6);
        sparseIntArray.put(R.layout.layout_timer_view, 7);
        sparseIntArray.put(R.layout.layout_train_booking_details, 8);
        sparseIntArray.put(R.layout.multiple_item_dynamic_module_loader, 9);
        sparseIntArray.put(R.layout.single_item_dynamic_module_loader, 10);
        sparseIntArray.put(R.layout.single_item_fullscreen_dynamic_module_loader, 11);
        sparseIntArray.put(R.layout.view_flight_journey_details, 12);
    }

    @Override // androidx.databinding.N1vNRFSd
    public List<androidx.databinding.N1vNRFSd> collectDependencies() {
        ArrayList arrayList = new ArrayList(18);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.paytm.android.pd.DataBinderMapperImpl());
        arrayList.add(new com.paytmbank.bankmt.DataBinderMapperImpl());
        arrayList.add(new com.paytmbank.contactDiscovery.DataBinderMapperImpl());
        arrayList.add(new com.paytmbank.paymentsBank.DataBinderMapperImpl());
        arrayList.add(new com.paytmbank.upgradeKyc.DataBinderMapperImpl());
        arrayList.add(new com.paytmbank.walletnew.DataBinderMapperImpl());
        arrayList.add(new com.travel.train.DataBinderMapperImpl());
        arrayList.add(new net.one97.paytm.common.widgets.DataBinderMapperImpl());
        arrayList.add(new net.one97.paytm.landingpage.DataBinderMapperImpl());
        arrayList.add(new net.one97.paytm.moneytransfer.DataBinderMapperImpl());
        arrayList.add(new net.one97.paytm.nativesdk.DataBinderMapperImpl());
        arrayList.add(new net.one97.paytm.postpaymentsdk.DataBinderMapperImpl());
        arrayList.add(new net.one97.paytm.recharge.DataBinderMapperImpl());
        arrayList.add(new net.one97.paytm.scannpay.DataBinderMapperImpl());
        arrayList.add(new net.one97.paytm.upi.DataBinderMapperImpl());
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
                if ("layout/activity_sf_home_debug_0".equals(tag)) {
                    return new ActivitySfHomeDebugBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for activity_sf_home_debug is invalid. Received: " + tag);
            case 2:
                if ("layout/activity_threepweb_view_0".equals(tag)) {
                    return new ActivityThreepwebViewBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for activity_threepweb_view is invalid. Received: " + tag);
            case 3:
                if ("layout/fragment_dynamic_module_loader_0".equals(tag)) {
                    return new FragmentDynamicModuleLoaderBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_dynamic_module_loader is invalid. Received: " + tag);
            case 4:
                if ("layout/fragment_dynamic_module_loader_bottomsheet_0".equals(tag)) {
                    return new FragmentDynamicModuleLoaderBottomsheetBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_dynamic_module_loader_bottomsheet is invalid. Received: " + tag);
            case 5:
                if ("layout/layout_bus_booking_details_0".equals(tag)) {
                    return new LayoutBusBookingDetailsBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_bus_booking_details is invalid. Received: " + tag);
            case 6:
                if ("layout/layout_flight_booking_details_0".equals(tag)) {
                    return new LayoutFlightBookingDetailsBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_flight_booking_details is invalid. Received: " + tag);
            case 7:
                if ("layout/layout_timer_view_0".equals(tag)) {
                    return new LayoutTimerViewBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_timer_view is invalid. Received: " + tag);
            case 8:
                if ("layout/layout_train_booking_details_0".equals(tag)) {
                    return new LayoutTrainBookingDetailsBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_train_booking_details is invalid. Received: " + tag);
            case 9:
                if ("layout/multiple_item_dynamic_module_loader_0".equals(tag)) {
                    return new MultipleItemDynamicModuleLoaderBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for multiple_item_dynamic_module_loader is invalid. Received: " + tag);
            case 10:
                if ("layout/single_item_dynamic_module_loader_0".equals(tag)) {
                    return new SingleItemDynamicModuleLoaderBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for single_item_dynamic_module_loader is invalid. Received: " + tag);
            case 11:
                if ("layout/single_item_fullscreen_dynamic_module_loader_0".equals(tag)) {
                    return new SingleItemFullscreenDynamicModuleLoaderBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for single_item_fullscreen_dynamic_module_loader is invalid. Received: " + tag);
            case 12:
                if ("layout/view_flight_journey_details_0".equals(tag)) {
                    return new ViewFlightJourneyDetailsBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for view_flight_journey_details is invalid. Received: " + tag);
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
