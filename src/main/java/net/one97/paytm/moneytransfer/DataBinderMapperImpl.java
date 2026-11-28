package net.one97.paytm.moneytransfer;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.one97.paytm.moneytransfer.databinding.EasComposeFragmentBindingImpl;
import net.one97.paytm.moneytransfer.databinding.FragmentEasFailureBottomsheetBindingImpl;
import net.one97.paytm.moneytransfer.databinding.FragmentPtlBottomsheetBindingImpl;
import net.one97.paytm.moneytransfer.databinding.FragmentToSelfBindingImpl;
import net.one97.paytm.moneytransfer.databinding.ItemCcSimmerBindingImpl;
import net.one97.paytm.moneytransfer.databinding.ItemViewCollectRequestWidgetBindingImpl;
import net.one97.paytm.moneytransfer.databinding.ItemviewEnterCtaBindingImpl;
import net.one97.paytm.moneytransfer.databinding.LayoutCurrencyConversionBindingImpl;
import net.one97.paytm.moneytransfer.databinding.LayoutHeaderWithSwitchBindingImpl;
import net.one97.paytm.moneytransfer.databinding.LayoutPoweredByBindingImpl;
import net.one97.paytm.moneytransfer.databinding.MtAccountsBottomsheetFragmentBindingImpl;
import net.one97.paytm.moneytransfer.databinding.MtBottomPaytmLineBindingImpl;
import net.one97.paytm.moneytransfer.databinding.MtBottomRoundedCornerPaytmLineBindingImpl;
import net.one97.paytm.moneytransfer.databinding.MtEasFragmentBindingImpl;
import net.one97.paytm.moneytransfer.databinding.MtQrErrorLayoutBindingImpl;
import net.one97.paytm.moneytransfer.databinding.MtShimmerLayoutBindingImpl;
import net.one97.paytm.moneytransfer.databinding.PaymentAmountLayoutV2BindingImpl;
import net.one97.paytm.moneytransfer.databinding.PaymentInstrumentLayoutV2BindingImpl;
import net.one97.paytm.moneytransfer.databinding.PaymentRequestsShimmerFragmentBindingImpl;
import net.one97.paytm.moneytransfer.databinding.TransferToBankAccEmptyItemViewBindingImpl;
import net.one97.paytm.moneytransfer.databinding.TransferToBankAccSmallTitleItemViewBindingImpl;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class DataBinderMapperImpl extends androidx.databinding.N1vNRFSd {
    private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP;
    private static final int LAYOUT_EASCOMPOSEFRAGMENT = 1;
    private static final int LAYOUT_FRAGMENTEASFAILUREBOTTOMSHEET = 2;
    private static final int LAYOUT_FRAGMENTPTLBOTTOMSHEET = 3;
    private static final int LAYOUT_FRAGMENTTOSELF = 4;
    private static final int LAYOUT_ITEMCCSIMMER = 5;
    private static final int LAYOUT_ITEMVIEWCOLLECTREQUESTWIDGET = 6;
    private static final int LAYOUT_ITEMVIEWENTERCTA = 7;
    private static final int LAYOUT_LAYOUTCURRENCYCONVERSION = 8;
    private static final int LAYOUT_LAYOUTHEADERWITHSWITCH = 9;
    private static final int LAYOUT_LAYOUTPOWEREDBY = 10;
    private static final int LAYOUT_MTACCOUNTSBOTTOMSHEETFRAGMENT = 11;
    private static final int LAYOUT_MTBOTTOMPAYTMLINE = 12;
    private static final int LAYOUT_MTBOTTOMROUNDEDCORNERPAYTMLINE = 13;
    private static final int LAYOUT_MTEASFRAGMENT = 14;
    private static final int LAYOUT_MTQRERRORLAYOUT = 15;
    private static final int LAYOUT_MTSHIMMERLAYOUT = 16;
    private static final int LAYOUT_PAYMENTAMOUNTLAYOUTV2 = 17;
    private static final int LAYOUT_PAYMENTINSTRUMENTLAYOUTV2 = 18;
    private static final int LAYOUT_PAYMENTREQUESTSSHIMMERFRAGMENT = 19;
    private static final int LAYOUT_TRANSFERTOBANKACCEMPTYITEMVIEW = 20;
    private static final int LAYOUT_TRANSFERTOBANKACCSMALLTITLEITEMVIEW = 21;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static class AAnYcst {
        public static final HashMap eszJ2B0a;

        static {
            HashMap map = new HashMap(21);
            eszJ2B0a = map;
            map.put("layout/eas_compose_fragment_0", Integer.valueOf(AXWzg4r.eas_compose_fragment));
            map.put("layout/fragment_eas_failure_bottomsheet_0", Integer.valueOf(AXWzg4r.fragment_eas_failure_bottomsheet));
            map.put("layout/fragment_ptl_bottomsheet_0", Integer.valueOf(AXWzg4r.fragment_ptl_bottomsheet));
            map.put("layout/fragment_to_self_0", Integer.valueOf(AXWzg4r.fragment_to_self));
            map.put("layout/item_cc_simmer_0", Integer.valueOf(AXWzg4r.item_cc_simmer));
            map.put("layout/item_view_collect_request_widget_0", Integer.valueOf(AXWzg4r.item_view_collect_request_widget));
            map.put("layout/itemview_enter_cta_0", Integer.valueOf(AXWzg4r.itemview_enter_cta));
            map.put("layout/layout_currency_conversion_0", Integer.valueOf(AXWzg4r.layout_currency_conversion));
            map.put("layout/layout_header_with_switch_0", Integer.valueOf(AXWzg4r.layout_header_with_switch));
            map.put("layout/layout_powered_by_0", Integer.valueOf(AXWzg4r.layout_powered_by));
            map.put("layout/mt_accounts_bottomsheet_fragment_0", Integer.valueOf(AXWzg4r.mt_accounts_bottomsheet_fragment));
            map.put("layout/mt_bottom_paytm_line_0", Integer.valueOf(AXWzg4r.mt_bottom_paytm_line));
            map.put("layout/mt_bottom_rounded_corner_paytm_line_0", Integer.valueOf(AXWzg4r.mt_bottom_rounded_corner_paytm_line));
            map.put("layout/mt_eas_fragment_0", Integer.valueOf(AXWzg4r.mt_eas_fragment));
            map.put("layout/mt_qr_error_layout_0", Integer.valueOf(AXWzg4r.mt_qr_error_layout));
            map.put("layout/mt_shimmer_layout_0", Integer.valueOf(AXWzg4r.mt_shimmer_layout));
            map.put("layout/payment_amount_layout_v2_0", Integer.valueOf(AXWzg4r.payment_amount_layout_v2));
            map.put("layout/payment_instrument_layout_v2_0", Integer.valueOf(AXWzg4r.payment_instrument_layout_v2));
            map.put("layout/payment_requests_shimmer_fragment_0", Integer.valueOf(AXWzg4r.payment_requests_shimmer_fragment));
            map.put("layout/transfer_to_bank_acc_empty_item_view_0", Integer.valueOf(AXWzg4r.transfer_to_bank_acc_empty_item_view));
            map.put("layout/transfer_to_bank_acc_small_title_item_view_0", Integer.valueOf(AXWzg4r.transfer_to_bank_acc_small_title_item_view));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes12.dex */
    public static class MY3jR {
        public static final SparseArray eszJ2B0a;

        static {
            SparseArray sparseArray = new SparseArray(112);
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
            sparseArray.put(13, "bgColor");
            sparseArray.put(14, "bottomBankUIModel");
            sparseArray.put(15, "callback");
            sparseArray.put(16, "category");
            sparseArray.put(17, "clickhandler");
            sparseArray.put(18, "customAction");
            sparseArray.put(19, "darkModeEnabled");
            sparseArray.put(20, "data");
            sparseArray.put(21, "dataModel");
            sparseArray.put(22, "defaultItemData");
            sparseArray.put(23, "dialogDataModel");
            sparseArray.put(24, "disableCTA");
            sparseArray.put(25, "disableImages");
            sparseArray.put(26, "dismissAction");
            sparseArray.put(27, "entityIdentifier");
            sparseArray.put(28, p497q7.SFMiYa.TAG_ENTITY_TYPE);
            sparseArray.put(29, "expiryTime");
            sparseArray.put(30, "following");
            sparseArray.put(31, "format");
            sparseArray.put(32, "fragment");
            sparseArray.put(33, "handle");
            sparseArray.put(34, "handler");
            sparseArray.put(35, "handlerVH");
            sparseArray.put(36, "headerWidget");
            sparseArray.put(37, "headerWidgetItem");
            sparseArray.put(38, "holder");
            sparseArray.put(39, "id");
            sparseArray.put(40, p497q7.SFMiYa.KEY_CONTACT_IMAGEURL);
            sparseArray.put(41, "initialFrom");
            sparseArray.put(42, "initialTo");
            sparseArray.put(43, "isApplied");
            sparseArray.put(44, "isCollapsed");
            sparseArray.put(45, "isComplete");
            sparseArray.put(46, SFConstants.LEVEL_UP_IS_COMPLETED);
            sparseArray.put(47, "isFirstItem");
            sparseArray.put(48, "isHorizontal");
            sparseArray.put(49, "isLastItem");
            sparseArray.put(50, "isLeftTextBold");
            sparseArray.put(51, "isRightTextBold");
            sparseArray.put(52, "isSelected");
            sparseArray.put(53, "isSubView");
            sparseArray.put(54, TooltipItemAddressModel.TYPE_ITEM);
            sparseArray.put(55, "item1Model");
            sparseArray.put(56, "item2");
            sparseArray.put(57, "item2Model");
            sparseArray.put(58, "item3Model");
            sparseArray.put(59, "item4Model");
            sparseArray.put(60, "item5Model");
            sparseArray.put(61, "item6Model");
            sparseArray.put(62, "item7Model");
            sparseArray.put(63, "item8Model");
            sparseArray.put(64, "itemData");
            sparseArray.put(65, "itemSubtitle");
            sparseArray.put(66, "label");
            sparseArray.put(67, "layoutManager");
            sparseArray.put(68, "leftText");
            sparseArray.put(69, "leftview");
            sparseArray.put(70, "levelToRateCount");
            sparseArray.put(71, "listener");
            sparseArray.put(72, "longSubtitle");
            sparseArray.put(73, "mTitle");
            sparseArray.put(74, "mainView");
            sparseArray.put(75, "mandateSource");
            sparseArray.put(76, "menuModel");
            sparseArray.put(77, "model");
            sparseArray.put(78, "name");
            sparseArray.put(79, "notificationActive");
            sparseArray.put(80, "offerTag");
            sparseArray.put(81, "pagerIndicatorVisibility");
            sparseArray.put(82, "pendingRequests");
            sparseArray.put(83, "permissionNeverAskAgain");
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
            sparseArray.put(97, "seourl");
            sparseArray.put(98, "showMoreVisibility");
            sparseArray.put(99, "showRating");
            sparseArray.put(100, "showRatingBar");
            sparseArray.put(101, "starNumber");
            sparseArray.put(102, TooltipItemAddressModel.TYPE_SUBVIEW);
            sparseArray.put(103, "tickerText");
            sparseArray.put(104, "timerModel");
            sparseArray.put(105, "title");
            sparseArray.put(106, "totalRatings");
            sparseArray.put(107, "totalReview");
            sparseArray.put(108, "type");
            sparseArray.put(109, "uiData");
            sparseArray.put(110, SFConstants.VIEW);
            sparseArray.put(111, "viewModel");
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(21);
        INTERNAL_LAYOUT_ID_LOOKUP = sparseIntArray;
        sparseIntArray.put(AXWzg4r.eas_compose_fragment, 1);
        sparseIntArray.put(AXWzg4r.fragment_eas_failure_bottomsheet, 2);
        sparseIntArray.put(AXWzg4r.fragment_ptl_bottomsheet, 3);
        sparseIntArray.put(AXWzg4r.fragment_to_self, 4);
        sparseIntArray.put(AXWzg4r.item_cc_simmer, 5);
        sparseIntArray.put(AXWzg4r.item_view_collect_request_widget, 6);
        sparseIntArray.put(AXWzg4r.itemview_enter_cta, 7);
        sparseIntArray.put(AXWzg4r.layout_currency_conversion, 8);
        sparseIntArray.put(AXWzg4r.layout_header_with_switch, 9);
        sparseIntArray.put(AXWzg4r.layout_powered_by, 10);
        sparseIntArray.put(AXWzg4r.mt_accounts_bottomsheet_fragment, 11);
        sparseIntArray.put(AXWzg4r.mt_bottom_paytm_line, 12);
        sparseIntArray.put(AXWzg4r.mt_bottom_rounded_corner_paytm_line, 13);
        sparseIntArray.put(AXWzg4r.mt_eas_fragment, 14);
        sparseIntArray.put(AXWzg4r.mt_qr_error_layout, 15);
        sparseIntArray.put(AXWzg4r.mt_shimmer_layout, 16);
        sparseIntArray.put(AXWzg4r.payment_amount_layout_v2, 17);
        sparseIntArray.put(AXWzg4r.payment_instrument_layout_v2, 18);
        sparseIntArray.put(AXWzg4r.payment_requests_shimmer_fragment, 19);
        sparseIntArray.put(AXWzg4r.transfer_to_bank_acc_empty_item_view, 20);
        sparseIntArray.put(AXWzg4r.transfer_to_bank_acc_small_title_item_view, 21);
    }

    @Override // androidx.databinding.N1vNRFSd
    public List<androidx.databinding.N1vNRFSd> collectDependencies() {
        ArrayList arrayList = new ArrayList(6);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new net.one97.paytm.common.widgets.DataBinderMapperImpl());
        arrayList.add(new net.one97.paytm.postpaymentsdk.DataBinderMapperImpl());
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
                if ("layout/eas_compose_fragment_0".equals(tag)) {
                    return new EasComposeFragmentBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for eas_compose_fragment is invalid. Received: " + tag);
            case 2:
                if ("layout/fragment_eas_failure_bottomsheet_0".equals(tag)) {
                    return new FragmentEasFailureBottomsheetBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_eas_failure_bottomsheet is invalid. Received: " + tag);
            case 3:
                if ("layout/fragment_ptl_bottomsheet_0".equals(tag)) {
                    return new FragmentPtlBottomsheetBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_ptl_bottomsheet is invalid. Received: " + tag);
            case 4:
                if ("layout/fragment_to_self_0".equals(tag)) {
                    return new FragmentToSelfBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_to_self is invalid. Received: " + tag);
            case 5:
                if ("layout/item_cc_simmer_0".equals(tag)) {
                    return new ItemCcSimmerBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_cc_simmer is invalid. Received: " + tag);
            case 6:
                if ("layout/item_view_collect_request_widget_0".equals(tag)) {
                    return new ItemViewCollectRequestWidgetBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for item_view_collect_request_widget is invalid. Received: " + tag);
            case 7:
                if ("layout/itemview_enter_cta_0".equals(tag)) {
                    return new ItemviewEnterCtaBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for itemview_enter_cta is invalid. Received: " + tag);
            case 8:
                if ("layout/layout_currency_conversion_0".equals(tag)) {
                    return new LayoutCurrencyConversionBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_currency_conversion is invalid. Received: " + tag);
            case 9:
                if ("layout/layout_header_with_switch_0".equals(tag)) {
                    return new LayoutHeaderWithSwitchBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_header_with_switch is invalid. Received: " + tag);
            case 10:
                if ("layout/layout_powered_by_0".equals(tag)) {
                    return new LayoutPoweredByBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_powered_by is invalid. Received: " + tag);
            case 11:
                if ("layout/mt_accounts_bottomsheet_fragment_0".equals(tag)) {
                    return new MtAccountsBottomsheetFragmentBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for mt_accounts_bottomsheet_fragment is invalid. Received: " + tag);
            case 12:
                if ("layout/mt_bottom_paytm_line_0".equals(tag)) {
                    return new MtBottomPaytmLineBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for mt_bottom_paytm_line is invalid. Received: " + tag);
            case 13:
                if ("layout/mt_bottom_rounded_corner_paytm_line_0".equals(tag)) {
                    return new MtBottomRoundedCornerPaytmLineBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for mt_bottom_rounded_corner_paytm_line is invalid. Received: " + tag);
            case 14:
                if ("layout/mt_eas_fragment_0".equals(tag)) {
                    return new MtEasFragmentBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for mt_eas_fragment is invalid. Received: " + tag);
            case 15:
                if ("layout/mt_qr_error_layout_0".equals(tag)) {
                    return new MtQrErrorLayoutBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for mt_qr_error_layout is invalid. Received: " + tag);
            case 16:
                if ("layout/mt_shimmer_layout_0".equals(tag)) {
                    return new MtShimmerLayoutBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for mt_shimmer_layout is invalid. Received: " + tag);
            case 17:
                if ("layout/payment_amount_layout_v2_0".equals(tag)) {
                    return new PaymentAmountLayoutV2BindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for payment_amount_layout_v2 is invalid. Received: " + tag);
            case 18:
                if ("layout/payment_instrument_layout_v2_0".equals(tag)) {
                    return new PaymentInstrumentLayoutV2BindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for payment_instrument_layout_v2 is invalid. Received: " + tag);
            case 19:
                if ("layout/payment_requests_shimmer_fragment_0".equals(tag)) {
                    return new PaymentRequestsShimmerFragmentBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for payment_requests_shimmer_fragment is invalid. Received: " + tag);
            case 20:
                if ("layout/transfer_to_bank_acc_empty_item_view_0".equals(tag)) {
                    return new TransferToBankAccEmptyItemViewBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for transfer_to_bank_acc_empty_item_view is invalid. Received: " + tag);
            case 21:
                if ("layout/transfer_to_bank_acc_small_title_item_view_0".equals(tag)) {
                    return new TransferToBankAccSmallTitleItemViewBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for transfer_to_bank_acc_small_title_item_view is invalid. Received: " + tag);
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
