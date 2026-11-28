package com.paytmbank.walletnew;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p012a8.QSF.unxpZGuGQEiNMG;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public class DataBinderMapperImpl extends androidx.databinding.N1vNRFSd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f2296a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static class AAnYcst {
        public static final HashMap eszJ2B0a;

        static {
            HashMap map = new HashMap(19);
            eszJ2B0a = map;
            map.put("layout/activate_wallet_interop_0", Integer.valueOf(UpCEL.activate_wallet_interop));
            map.put("layout/activity_add_money_post_transaction_0", Integer.valueOf(UpCEL.activity_add_money_post_transaction));
            map.put("layout/am_freeze_type_card_0", Integer.valueOf(UpCEL.am_freeze_type_card));
            map.put("layout/am_item_wallet_add_money_0", Integer.valueOf(UpCEL.am_item_wallet_add_money));
            map.put("layout/am_item_wallet_transit_card_0", Integer.valueOf(UpCEL.am_item_wallet_transit_card));
            map.put("layout/am_item_wallets_0", Integer.valueOf(UpCEL.am_item_wallets));
            map.put("layout/am_sf_item_paytm_balance_0", Integer.valueOf(UpCEL.am_sf_item_paytm_balance));
            map.put("layout/am_sf_wallet_landing_default_view_0", Integer.valueOf(UpCEL.am_sf_wallet_landing_default_view));
            map.put("layout/fragment_add_money_subscription_bottom_sheet_0", Integer.valueOf(UpCEL.fragment_add_money_subscription_bottom_sheet));
            map.put("layout/fragment_add_money_to_wallet_post_detail_view_0", Integer.valueOf(UpCEL.fragment_add_money_to_wallet_post_detail_view));
            map.put("layout/fragment_sf_wallet_landing_0", Integer.valueOf(UpCEL.fragment_sf_wallet_landing));
            map.put("layout/layout_new_addmoney_selectdestination_0", Integer.valueOf(UpCEL.layout_new_addmoney_selectdestination));
            map.put("layout/layout_wallet_card_0", Integer.valueOf(UpCEL.layout_wallet_card));
            map.put("layout/layout_wallet_transit_card_0", Integer.valueOf(UpCEL.layout_wallet_transit_card));
            map.put("layout/uam_cvv_help_card_layout_0", Integer.valueOf(UpCEL.uam_cvv_help_card_layout));
            map.put("layout/uam_cvv_help_layout_0", Integer.valueOf(UpCEL.uam_cvv_help_layout));
            map.put("layout/uam_fragment_source_debit_card_layout_0", Integer.valueOf(UpCEL.uam_fragment_source_debit_card_layout));
            map.put("layout/uam_save_card_layout_0", Integer.valueOf(UpCEL.uam_save_card_layout));
            map.put("layout/wallet_pass_payment_history_item_layout_v4_0", Integer.valueOf(UpCEL.wallet_pass_payment_history_item_layout_v4));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes11.dex */
    public static class MY3jR {
        public static final SparseArray eszJ2B0a;

        static {
            SparseArray sparseArray = new SparseArray(128);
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
            sparseArray.put(11, "allNetBankingViewModel");
            sparseArray.put(12, "aoaWalletViewModel");
            sparseArray.put(13, "avgRating");
            sparseArray.put(14, "bankMandateIfscCodeViewModel");
            sparseArray.put(15, "bankMandateSubDetailsViewModel");
            sparseArray.put(16, "bankMandateViewModel");
            sparseArray.put(17, "bankViewModel");
            sparseArray.put(18, "category");
            sparseArray.put(19, "clickhandler");
            sparseArray.put(20, "codViewModel");
            sparseArray.put(21, "customAction");
            sparseArray.put(22, "cvvHelpModel");
            sparseArray.put(23, "darkModeEnabled");
            sparseArray.put(24, "data");
            sparseArray.put(25, "dataModel");
            sparseArray.put(26, "debitCardModel");
            sparseArray.put(27, "defaultItemData");
            sparseArray.put(28, "dialogDataModel");
            sparseArray.put(29, "disableCTA");
            sparseArray.put(30, "disableImages");
            sparseArray.put(31, "dismissAction");
            sparseArray.put(32, "emiViewModel");
            sparseArray.put(33, "entityIdentifier");
            sparseArray.put(34, p497q7.SFMiYa.TAG_ENTITY_TYPE);
            sparseArray.put(35, "expiryTime");
            sparseArray.put(36, "following");
            sparseArray.put(37, "format");
            sparseArray.put(38, "fragment");
            sparseArray.put(39, "handle");
            sparseArray.put(40, "handler");
            sparseArray.put(41, "handlerVH");
            sparseArray.put(42, "headerWidget");
            sparseArray.put(43, "headerWidgetItem");
            sparseArray.put(44, "holder");
            sparseArray.put(45, "id");
            sparseArray.put(46, p497q7.SFMiYa.KEY_CONTACT_IMAGEURL);
            sparseArray.put(47, "initialFrom");
            sparseArray.put(48, "initialTo");
            sparseArray.put(49, "instrumentSheetViewModel");
            sparseArray.put(50, "isApplied");
            sparseArray.put(51, "isCollapsed");
            sparseArray.put(52, "isComplete");
            sparseArray.put(53, SFConstants.LEVEL_UP_IS_COMPLETED);
            sparseArray.put(54, "isFirstItem");
            sparseArray.put(55, "isLastItem");
            sparseArray.put(56, "isLeftTextBold");
            sparseArray.put(57, "isRightTextBold");
            sparseArray.put(58, "isSelected");
            sparseArray.put(59, "isSubView");
            sparseArray.put(60, TooltipItemAddressModel.TYPE_ITEM);
            sparseArray.put(61, "item1Model");
            sparseArray.put(62, "item2");
            sparseArray.put(63, "item2Model");
            sparseArray.put(64, "item3Model");
            sparseArray.put(65, "item4Model");
            sparseArray.put(66, "item5Model");
            sparseArray.put(67, "item6Model");
            sparseArray.put(68, "item7Model");
            sparseArray.put(69, "item8Model");
            sparseArray.put(70, "itemData");
            sparseArray.put(71, "itemSubtitle");
            sparseArray.put(72, "label");
            sparseArray.put(73, "layoutManager");
            sparseArray.put(74, "leftText");
            sparseArray.put(75, "leftview");
            sparseArray.put(76, "levelToRateCount");
            sparseArray.put(77, "listener");
            sparseArray.put(78, "longSubtitle");
            sparseArray.put(79, "mTitle");
            sparseArray.put(80, "mainView");
            sparseArray.put(81, "menuModel");
            sparseArray.put(82, "model");
            sparseArray.put(83, "name");
            sparseArray.put(84, "netBankingViewModel");
            sparseArray.put(85, "notificationActive");
            sparseArray.put(86, "offerTag");
            sparseArray.put(87, "pagerIndicatorVisibility");
            sparseArray.put(88, "pincvvmodel");
            sparseArray.put(89, "position");
            sparseArray.put(90, "product");
            sparseArray.put(91, "rating");
            sparseArray.put(92, "ratingData");
            sparseArray.put(93, "ratingModel");
            sparseArray.put(94, "ratingTotal");
            sparseArray.put(95, "reccoVh");
            sparseArray.put(96, "redirect");
            sparseArray.put(97, "reviewDate");
            sparseArray.put(98, "reviewDetail");
            sparseArray.put(99, "rightText");
            sparseArray.put(100, "rightview");
            sparseArray.put(101, "rippleImage");
            sparseArray.put(102, "saveCardModel");
            sparseArray.put(103, "selectedInstrumentSheetViewModel");
            sparseArray.put(104, "seourl");
            sparseArray.put(105, "showMoreVisibility");
            sparseArray.put(106, "showRating");
            sparseArray.put(107, "showRatingBar");
            sparseArray.put(108, "starNumber");
            sparseArray.put(109, "state");
            sparseArray.put(110, "subscriptonState");
            sparseArray.put(111, TooltipItemAddressModel.TYPE_SUBVIEW);
            sparseArray.put(112, "tickerText");
            sparseArray.put(113, "timerModel");
            sparseArray.put(114, "title");
            sparseArray.put(115, "totalRatings");
            sparseArray.put(116, "totalReview");
            sparseArray.put(117, "transcationViewModel");
            sparseArray.put(118, "type");
            sparseArray.put(119, "upiCollectModel");
            sparseArray.put(120, "upiHelpModel");
            sparseArray.put(121, "upiLimitExhaustMessage");
            sparseArray.put(122, SFConstants.VIEW);
            sparseArray.put(123, "viewController");
            sparseArray.put(124, "viewModel");
            sparseArray.put(125, "viewmodel");
            sparseArray.put(126, "visibilityController");
            sparseArray.put(127, "walletViewModel");
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(19);
        f2296a = sparseIntArray;
        sparseIntArray.put(UpCEL.activate_wallet_interop, 1);
        sparseIntArray.put(UpCEL.activity_add_money_post_transaction, 2);
        sparseIntArray.put(UpCEL.am_freeze_type_card, 3);
        sparseIntArray.put(UpCEL.am_item_wallet_add_money, 4);
        sparseIntArray.put(UpCEL.am_item_wallet_transit_card, 5);
        sparseIntArray.put(UpCEL.am_item_wallets, 6);
        sparseIntArray.put(UpCEL.am_sf_item_paytm_balance, 7);
        sparseIntArray.put(UpCEL.am_sf_wallet_landing_default_view, 8);
        sparseIntArray.put(UpCEL.fragment_add_money_subscription_bottom_sheet, 9);
        sparseIntArray.put(UpCEL.fragment_add_money_to_wallet_post_detail_view, 10);
        sparseIntArray.put(UpCEL.fragment_sf_wallet_landing, 11);
        sparseIntArray.put(UpCEL.layout_new_addmoney_selectdestination, 12);
        sparseIntArray.put(UpCEL.layout_wallet_card, 13);
        sparseIntArray.put(UpCEL.layout_wallet_transit_card, 14);
        sparseIntArray.put(UpCEL.uam_cvv_help_card_layout, 15);
        sparseIntArray.put(UpCEL.uam_cvv_help_layout, 16);
        sparseIntArray.put(UpCEL.uam_fragment_source_debit_card_layout, 17);
        sparseIntArray.put(UpCEL.uam_save_card_layout, 18);
        sparseIntArray.put(UpCEL.wallet_pass_payment_history_item_layout_v4, 19);
    }

    @Override // androidx.databinding.N1vNRFSd
    public List collectDependencies() {
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new net.one97.paytm.common.widgets.DataBinderMapperImpl());
        arrayList.add(new net.one97.paytm.nativesdk.DataBinderMapperImpl());
        arrayList.add(new net.one97.storefront.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // androidx.databinding.N1vNRFSd
    public String convertBrIdToString(int i10) {
        return (String) MY3jR.eszJ2B0a.get(i10);
    }

    @Override // androidx.databinding.N1vNRFSd
    public androidx.databinding.VI3TfJlk getDataBinder(androidx.databinding.XbU7b xbU7b, View view, int i10) {
        int i11 = f2296a.get(i10);
        if (i11 <= 0) {
            return null;
        }
        Object tag = view.getTag();
        if (tag == null) {
            throw new RuntimeException("view must have a tag");
        }
        switch (i11) {
            case 1:
                if ("layout/activate_wallet_interop_0".equals(tag)) {
                    return new p(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for activate_wallet_interop is invalid. Received: " + tag);
            case 2:
                if ("layout/activity_add_money_post_transaction_0".equals(tag)) {
                    return new r(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for activity_add_money_post_transaction is invalid. Received: " + tag);
            case 3:
                if ("layout/am_freeze_type_card_0".equals(tag)) {
                    return new I0(xbU7b, view);
                }
                throw new IllegalArgumentException(unxpZGuGQEiNMG.QuNg + tag);
            case 4:
                if ("layout/am_item_wallet_add_money_0".equals(tag)) {
                    return new K0(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for am_item_wallet_add_money is invalid. Received: " + tag);
            case 5:
                if ("layout/am_item_wallet_transit_card_0".equals(tag)) {
                    return new M0(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for am_item_wallet_transit_card is invalid. Received: " + tag);
            case 6:
                if ("layout/am_item_wallets_0".equals(tag)) {
                    return new O0(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for am_item_wallets is invalid. Received: " + tag);
            case 7:
                if ("layout/am_sf_item_paytm_balance_0".equals(tag)) {
                    return new U0(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for am_sf_item_paytm_balance is invalid. Received: " + tag);
            case 8:
                if ("layout/am_sf_wallet_landing_default_view_0".equals(tag)) {
                    return new W0(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for am_sf_wallet_landing_default_view is invalid. Received: " + tag);
            case 9:
                if ("layout/fragment_add_money_subscription_bottom_sheet_0".equals(tag)) {
                    return new k3(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_add_money_subscription_bottom_sheet is invalid. Received: " + tag);
            case 10:
                if ("layout/fragment_add_money_to_wallet_post_detail_view_0".equals(tag)) {
                    return new m3(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_add_money_to_wallet_post_detail_view is invalid. Received: " + tag);
            case 11:
                if ("layout/fragment_sf_wallet_landing_0".equals(tag)) {
                    return new o3(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_sf_wallet_landing is invalid. Received: " + tag);
            case 12:
                if ("layout/layout_new_addmoney_selectdestination_0".equals(tag)) {
                    return new k4(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_new_addmoney_selectdestination is invalid. Received: " + tag);
            case 13:
                if ("layout/layout_wallet_card_0".equals(tag)) {
                    return new n4(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_wallet_card is invalid. Received: " + tag);
            case 14:
                if ("layout/layout_wallet_transit_card_0".equals(tag)) {
                    return new p4(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_wallet_transit_card is invalid. Received: " + tag);
            case 15:
                if ("layout/uam_cvv_help_card_layout_0".equals(tag)) {
                    return new u9(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for uam_cvv_help_card_layout is invalid. Received: " + tag);
            case 16:
                if ("layout/uam_cvv_help_layout_0".equals(tag)) {
                    return new w9(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for uam_cvv_help_layout is invalid. Received: " + tag);
            case 17:
                if ("layout/uam_fragment_source_debit_card_layout_0".equals(tag)) {
                    return new y9(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for uam_fragment_source_debit_card_layout is invalid. Received: " + tag);
            case 18:
                if ("layout/uam_save_card_layout_0".equals(tag)) {
                    return new A9(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for uam_save_card_layout is invalid. Received: " + tag);
            case 19:
                if ("layout/wallet_pass_payment_history_item_layout_v4_0".equals(tag)) {
                    return new ca(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for wallet_pass_payment_history_item_layout_v4 is invalid. Received: " + tag);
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
        if (viewArr == null || viewArr.length == 0 || f2296a.get(i10) <= 0 || viewArr[0].getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }
}
