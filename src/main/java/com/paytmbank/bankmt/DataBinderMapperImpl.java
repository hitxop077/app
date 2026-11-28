package com.paytmbank.bankmt;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class DataBinderMapperImpl extends androidx.databinding.N1vNRFSd {
    private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP;
    private static final int LAYOUT_BANKMTALLACCOUNTSBOTTOMSHEETFRAGMENT = 1;
    private static final int LAYOUT_BANKMTBANKAMOUNTLAYOUT = 2;
    private static final int LAYOUT_BANKMTDIALOGDURINGCALLPAYMENTWARNING = 3;
    private static final int LAYOUT_BANKMTEAS = 4;
    private static final int LAYOUT_BANKMTITEMCCSIMMER = 5;
    private static final int LAYOUT_BANKMTPAYMENTINSTRUMENTLAYOUTV2 = 6;
    private static final int LAYOUT_BANKMTV4ALLACCOUNTSBOTTOMSHEETFRAGMENTV2 = 7;
    private static final int LAYOUT_BANKMTV4SHIMMERLAYOUT = 8;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    public static class AAnYcst {
        public static final HashMap eszJ2B0a;

        static {
            HashMap map = new HashMap(8);
            eszJ2B0a = map;
            map.put("layout/bank_mt_all_accounts_bottomsheet_fragment_0", Integer.valueOf(BgOcqi.bank_mt_all_accounts_bottomsheet_fragment));
            map.put("layout/bank_mt_bank_amount_layout_0", Integer.valueOf(BgOcqi.bank_mt_bank_amount_layout));
            map.put("layout/bank_mt_dialog_during_call_payment_warning_0", Integer.valueOf(BgOcqi.bank_mt_dialog_during_call_payment_warning));
            map.put("layout/bank_mt_eas_0", Integer.valueOf(BgOcqi.bank_mt_eas));
            map.put("layout/bank_mt_item_cc_simmer_0", Integer.valueOf(BgOcqi.bank_mt_item_cc_simmer));
            map.put("layout/bank_mt_payment_instrument_layout_v2_0", Integer.valueOf(BgOcqi.bank_mt_payment_instrument_layout_v2));
            map.put("layout/bank_mt_v4_all_accounts_bottomsheet_fragment_v2_0", Integer.valueOf(BgOcqi.bank_mt_v4_all_accounts_bottomsheet_fragment_v2));
            map.put("layout/bank_mt_v4_shimmer_layout_0", Integer.valueOf(BgOcqi.bank_mt_v4_shimmer_layout));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    public static class MY3jR {
        public static final SparseArray eszJ2B0a;

        static {
            SparseArray sparseArray = new SparseArray(108);
            eszJ2B0a = sparseArray;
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
            sparseArray.put(14, "customAction");
            sparseArray.put(15, "cvvHelpModel");
            sparseArray.put(16, "darkModeEnabled");
            sparseArray.put(17, "data");
            sparseArray.put(18, "dataModel");
            sparseArray.put(19, "defaultItemData");
            sparseArray.put(20, "dialogDataModel");
            sparseArray.put(21, "disableCTA");
            sparseArray.put(22, "disableImages");
            sparseArray.put(23, "dismissAction");
            sparseArray.put(24, "entityIdentifier");
            sparseArray.put(25, p497q7.SFMiYa.TAG_ENTITY_TYPE);
            sparseArray.put(26, "expiryTime");
            sparseArray.put(27, "following");
            sparseArray.put(28, "format");
            sparseArray.put(29, "fragment");
            sparseArray.put(30, "handle");
            sparseArray.put(31, "handler");
            sparseArray.put(32, "handlerVH");
            sparseArray.put(33, "headerWidget");
            sparseArray.put(34, "headerWidgetItem");
            sparseArray.put(35, "holder");
            sparseArray.put(36, "id");
            sparseArray.put(37, p497q7.SFMiYa.KEY_CONTACT_IMAGEURL);
            sparseArray.put(38, "initialFrom");
            sparseArray.put(39, "initialTo");
            sparseArray.put(40, "isApplied");
            sparseArray.put(41, "isCollapsed");
            sparseArray.put(42, "isComplete");
            sparseArray.put(43, SFConstants.LEVEL_UP_IS_COMPLETED);
            sparseArray.put(44, "isFirstItem");
            sparseArray.put(45, "isLastItem");
            sparseArray.put(46, "isLeftTextBold");
            sparseArray.put(47, "isRightTextBold");
            sparseArray.put(48, "isSelected");
            sparseArray.put(49, "isSubView");
            sparseArray.put(50, TooltipItemAddressModel.TYPE_ITEM);
            sparseArray.put(51, "item1Model");
            sparseArray.put(52, "item2");
            sparseArray.put(53, "item2Model");
            sparseArray.put(54, "item3Model");
            sparseArray.put(55, "item4Model");
            sparseArray.put(56, "item5Model");
            sparseArray.put(57, "item6Model");
            sparseArray.put(58, "item7Model");
            sparseArray.put(59, "item8Model");
            sparseArray.put(60, "itemData");
            sparseArray.put(61, "itemSubtitle");
            sparseArray.put(62, "label");
            sparseArray.put(63, "layoutManager");
            sparseArray.put(64, "leftText");
            sparseArray.put(65, "leftview");
            sparseArray.put(66, "levelToRateCount");
            sparseArray.put(67, "listener");
            sparseArray.put(68, "longSubtitle");
            sparseArray.put(69, "mTitle");
            sparseArray.put(70, "mainView");
            sparseArray.put(71, "menuModel");
            sparseArray.put(72, "model");
            sparseArray.put(73, "name");
            sparseArray.put(74, "notificationActive");
            sparseArray.put(75, "offerTag");
            sparseArray.put(76, "pagerIndicatorVisibility");
            sparseArray.put(77, "position");
            sparseArray.put(78, "product");
            sparseArray.put(79, "rating");
            sparseArray.put(80, "ratingData");
            sparseArray.put(81, "ratingModel");
            sparseArray.put(82, "ratingTotal");
            sparseArray.put(83, "reccoVh");
            sparseArray.put(84, "redirect");
            sparseArray.put(85, "reviewDate");
            sparseArray.put(86, "reviewDetail");
            sparseArray.put(87, "rightText");
            sparseArray.put(88, "rightview");
            sparseArray.put(89, "rippleImage");
            sparseArray.put(90, "saveCardModel");
            sparseArray.put(91, "seourl");
            sparseArray.put(92, "showMoreVisibility");
            sparseArray.put(93, "showRating");
            sparseArray.put(94, "showRatingBar");
            sparseArray.put(95, "starNumber");
            sparseArray.put(96, "state");
            sparseArray.put(97, "subscriptonState");
            sparseArray.put(98, TooltipItemAddressModel.TYPE_SUBVIEW);
            sparseArray.put(99, "tickerText");
            sparseArray.put(100, "timerModel");
            sparseArray.put(101, "title");
            sparseArray.put(102, "totalRatings");
            sparseArray.put(103, "totalReview");
            sparseArray.put(104, "type");
            sparseArray.put(105, SFConstants.VIEW);
            sparseArray.put(106, "viewModel");
            sparseArray.put(107, "viewmodel");
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(8);
        INTERNAL_LAYOUT_ID_LOOKUP = sparseIntArray;
        sparseIntArray.put(BgOcqi.bank_mt_all_accounts_bottomsheet_fragment, 1);
        sparseIntArray.put(BgOcqi.bank_mt_bank_amount_layout, 2);
        sparseIntArray.put(BgOcqi.bank_mt_dialog_during_call_payment_warning, 3);
        sparseIntArray.put(BgOcqi.bank_mt_eas, 4);
        sparseIntArray.put(BgOcqi.bank_mt_item_cc_simmer, 5);
        sparseIntArray.put(BgOcqi.bank_mt_payment_instrument_layout_v2, 6);
        sparseIntArray.put(BgOcqi.bank_mt_v4_all_accounts_bottomsheet_fragment_v2, 7);
        sparseIntArray.put(BgOcqi.bank_mt_v4_shimmer_layout, 8);
    }

    @Override // androidx.databinding.N1vNRFSd
    public List<androidx.databinding.N1vNRFSd> collectDependencies() {
        ArrayList arrayList = new ArrayList(5);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.paytmbank.contactDiscovery.DataBinderMapperImpl());
        arrayList.add(new com.paytmbank.walletnew.DataBinderMapperImpl());
        arrayList.add(new net.one97.paytm.common.widgets.DataBinderMapperImpl());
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
                if ("layout/bank_mt_all_accounts_bottomsheet_fragment_0".equals(tag)) {
                    return new C2545q(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for bank_mt_all_accounts_bottomsheet_fragment is invalid. Received: " + tag);
            case 2:
                if ("layout/bank_mt_bank_amount_layout_0".equals(tag)) {
                    return new w(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for bank_mt_bank_amount_layout is invalid. Received: " + tag);
            case 3:
                if ("layout/bank_mt_dialog_during_call_payment_warning_0".equals(tag)) {
                    return new B(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for bank_mt_dialog_during_call_payment_warning is invalid. Received: " + tag);
            case 4:
                if ("layout/bank_mt_eas_0".equals(tag)) {
                    return new F(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for bank_mt_eas is invalid. Received: " + tag);
            case 5:
                if ("layout/bank_mt_item_cc_simmer_0".equals(tag)) {
                    return new O(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for bank_mt_item_cc_simmer is invalid. Received: " + tag);
            case 6:
                if ("layout/bank_mt_payment_instrument_layout_v2_0".equals(tag)) {
                    return new U(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for bank_mt_payment_instrument_layout_v2 is invalid. Received: " + tag);
            case 7:
                if ("layout/bank_mt_v4_all_accounts_bottomsheet_fragment_v2_0".equals(tag)) {
                    return new f0(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for bank_mt_v4_all_accounts_bottomsheet_fragment_v2 is invalid. Received: " + tag);
            case 8:
                if ("layout/bank_mt_v4_shimmer_layout_0".equals(tag)) {
                    return new h0(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for bank_mt_v4_shimmer_layout is invalid. Received: " + tag);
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
