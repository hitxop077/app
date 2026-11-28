package net.one97.paytm.recharge;

import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.one97.paytm.recharge.databinding.AlertItemBindingImpl;
import net.one97.paytm.recharge.databinding.FragmentUtilityAutomaticListBindingImpl;
import net.one97.paytm.recharge.databinding.UtilityAutomaticListItemAddNewBindingImpl;
import net.one97.paytm.recharge.databinding.UtilityAutomaticListItemDueDateBindingImpl;
import net.one97.paytm.recharge.databinding.UtilityAutomaticListItemHeaderBindingImpl;
import net.one97.paytm.recharge.databinding.UtilityAutomaticListItemLastBillPaidBindingImpl;
import net.one97.paytm.recharge.databinding.UtilityAutomaticListItemToBeGeneratedBindingImpl;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class DataBinderMapperImpl extends androidx.databinding.N1vNRFSd {
    private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP;
    private static final int LAYOUT_ALERTITEM = 1;
    private static final int LAYOUT_FRAGMENTUTILITYAUTOMATICLIST = 2;
    private static final int LAYOUT_UTILITYAUTOMATICLISTITEMADDNEW = 3;
    private static final int LAYOUT_UTILITYAUTOMATICLISTITEMDUEDATE = 4;
    private static final int LAYOUT_UTILITYAUTOMATICLISTITEMHEADER = 5;
    private static final int LAYOUT_UTILITYAUTOMATICLISTITEMLASTBILLPAID = 6;
    private static final int LAYOUT_UTILITYAUTOMATICLISTITEMTOBEGENERATED = 7;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static class AAnYcst {
        public static final HashMap eszJ2B0a;

        static {
            HashMap map = new HashMap(7);
            eszJ2B0a = map;
            map.put("layout/alert_item_0", Integer.valueOf(SFMiYa.alert_item));
            map.put("layout/fragment_utility_automatic_list_0", Integer.valueOf(SFMiYa.fragment_utility_automatic_list));
            map.put("layout/utility_automatic_list_item_add_new_0", Integer.valueOf(SFMiYa.utility_automatic_list_item_add_new));
            map.put("layout/utility_automatic_list_item_due_date_0", Integer.valueOf(SFMiYa.utility_automatic_list_item_due_date));
            map.put("layout/utility_automatic_list_item_header_0", Integer.valueOf(SFMiYa.utility_automatic_list_item_header));
            map.put("layout/utility_automatic_list_item_last_bill_paid_0", Integer.valueOf(SFMiYa.utility_automatic_list_item_last_bill_paid));
            map.put("layout/utility_automatic_list_item_to_be_generated_0", Integer.valueOf(SFMiYa.utility_automatic_list_item_to_be_generated));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes3.dex */
    public static class MY3jR {
        public static final SparseArray eszJ2B0a;

        static {
            SparseArray sparseArray = new SparseArray(106);
            eszJ2B0a = sparseArray;
            sparseArray.put(0, "_all");
            sparseArray.put(1, "actualPos1");
            sparseArray.put(2, "actualPos2");
            sparseArray.put(3, "actualPos3");
            sparseArray.put(4, "actualPos4");
            sparseArray.put(5, "actualPos5");
            sparseArray.put(6, "actualPos6");
            sparseArray.put(7, "actualPos7");
            sparseArray.put(8, "actualPos8");
            sparseArray.put(9, "adapter");
            sparseArray.put(10, "allNetBankingViewModel");
            sparseArray.put(11, "aoaWalletViewModel");
            sparseArray.put(12, "avgRating");
            sparseArray.put(13, "bankMandateIfscCodeViewModel");
            sparseArray.put(14, "bankMandateSubDetailsViewModel");
            sparseArray.put(15, "bankMandateViewModel");
            sparseArray.put(16, "bankViewModel");
            sparseArray.put(17, "category");
            sparseArray.put(18, "clickhandler");
            sparseArray.put(19, "codViewModel");
            sparseArray.put(20, "customAction");
            sparseArray.put(21, "cvvHelpModel");
            sparseArray.put(22, "data");
            sparseArray.put(23, "dataModel");
            sparseArray.put(24, "debitCardModel");
            sparseArray.put(25, "defaultItemData");
            sparseArray.put(26, "dialogDataModel");
            sparseArray.put(27, "dismissAction");
            sparseArray.put(28, "doodleItem");
            sparseArray.put(29, "emiViewModel");
            sparseArray.put(30, "entityIdentifier");
            sparseArray.put(31, p497q7.SFMiYa.TAG_ENTITY_TYPE);
            sparseArray.put(32, "following");
            sparseArray.put(33, "fragment");
            sparseArray.put(34, "handle");
            sparseArray.put(35, "handler");
            sparseArray.put(36, "handlerVH");
            sparseArray.put(37, "headerWidget");
            sparseArray.put(38, "headerWidgetItem");
            sparseArray.put(39, "holder");
            sparseArray.put(40, "id");
            sparseArray.put(41, p497q7.SFMiYa.KEY_CONTACT_IMAGEURL);
            sparseArray.put(42, "initialFrom");
            sparseArray.put(43, "initialTo");
            sparseArray.put(44, "instrumentSheetViewModel");
            sparseArray.put(45, "isApplied");
            sparseArray.put(46, "isCollapsed");
            sparseArray.put(47, "isSelected");
            sparseArray.put(48, TooltipItemAddressModel.TYPE_ITEM);
            sparseArray.put(49, "item1Model");
            sparseArray.put(50, "item2Model");
            sparseArray.put(51, "item3Model");
            sparseArray.put(52, "item4Model");
            sparseArray.put(53, "item5Model");
            sparseArray.put(54, "item6Model");
            sparseArray.put(55, "item7Model");
            sparseArray.put(56, "item8Model");
            sparseArray.put(57, "itemSubtitle");
            sparseArray.put(58, "label");
            sparseArray.put(59, "layoutManager");
            sparseArray.put(60, "leftview");
            sparseArray.put(61, "levelToRateCount");
            sparseArray.put(62, "listener");
            sparseArray.put(63, "longSubtitle");
            sparseArray.put(64, "mTitle");
            sparseArray.put(65, "model");
            sparseArray.put(66, "name");
            sparseArray.put(67, "netBankingViewModel");
            sparseArray.put(68, "notificationActive");
            sparseArray.put(69, "offerTag");
            sparseArray.put(70, "pagerIndicatorVisibility");
            sparseArray.put(71, "pincvvmodel");
            sparseArray.put(72, "position");
            sparseArray.put(73, "product");
            sparseArray.put(74, "rating");
            sparseArray.put(75, "ratingData");
            sparseArray.put(76, "ratingModel");
            sparseArray.put(77, "ratingTotal");
            sparseArray.put(78, "reccoVh");
            sparseArray.put(79, "redirect");
            sparseArray.put(80, "reviewDate");
            sparseArray.put(81, "reviewDetail");
            sparseArray.put(82, "rightview");
            sparseArray.put(83, "saveCardModel");
            sparseArray.put(84, "selectedInstrumentSheetViewModel");
            sparseArray.put(85, "seourl");
            sparseArray.put(86, "showMoreVisibility");
            sparseArray.put(87, "showRating");
            sparseArray.put(88, "showRatingBar");
            sparseArray.put(89, "starNumber");
            sparseArray.put(90, "state");
            sparseArray.put(91, "subscriptonState");
            sparseArray.put(92, "tickerText");
            sparseArray.put(93, "title");
            sparseArray.put(94, "totalRatings");
            sparseArray.put(95, "totalReview");
            sparseArray.put(96, "transcationViewModel");
            sparseArray.put(97, "type");
            sparseArray.put(98, "upiCollectModel");
            sparseArray.put(99, "upiHelpModel");
            sparseArray.put(100, "upiLimitExhaustMessage");
            sparseArray.put(101, SFConstants.VIEW);
            sparseArray.put(102, "viewController");
            sparseArray.put(103, "viewModel");
            sparseArray.put(104, "viewmodel");
            sparseArray.put(105, "walletViewModel");
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(7);
        INTERNAL_LAYOUT_ID_LOOKUP = sparseIntArray;
        sparseIntArray.put(SFMiYa.alert_item, 1);
        sparseIntArray.put(SFMiYa.fragment_utility_automatic_list, 2);
        sparseIntArray.put(SFMiYa.utility_automatic_list_item_add_new, 3);
        sparseIntArray.put(SFMiYa.utility_automatic_list_item_due_date, 4);
        sparseIntArray.put(SFMiYa.utility_automatic_list_item_header, 5);
        sparseIntArray.put(SFMiYa.utility_automatic_list_item_last_bill_paid, 6);
        sparseIntArray.put(SFMiYa.utility_automatic_list_item_to_be_generated, 7);
    }

    @Override // androidx.databinding.N1vNRFSd
    public List<androidx.databinding.N1vNRFSd> collectDependencies() {
        ArrayList arrayList = new ArrayList(5);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.paytmbank.walletnew.DataBinderMapperImpl());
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
                if ("layout/alert_item_0".equals(tag)) {
                    return new AlertItemBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for alert_item is invalid. Received: " + tag);
            case 2:
                if ("layout/fragment_utility_automatic_list_0".equals(tag)) {
                    return new FragmentUtilityAutomaticListBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for fragment_utility_automatic_list is invalid. Received: " + tag);
            case 3:
                if ("layout/utility_automatic_list_item_add_new_0".equals(tag)) {
                    return new UtilityAutomaticListItemAddNewBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for utility_automatic_list_item_add_new is invalid. Received: " + tag);
            case 4:
                if ("layout/utility_automatic_list_item_due_date_0".equals(tag)) {
                    return new UtilityAutomaticListItemDueDateBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for utility_automatic_list_item_due_date is invalid. Received: " + tag);
            case 5:
                if ("layout/utility_automatic_list_item_header_0".equals(tag)) {
                    return new UtilityAutomaticListItemHeaderBindingImpl(xbU7b, new View[]{view});
                }
                throw new IllegalArgumentException("The tag for utility_automatic_list_item_header is invalid. Received: " + tag);
            case 6:
                if ("layout/utility_automatic_list_item_last_bill_paid_0".equals(tag)) {
                    return new UtilityAutomaticListItemLastBillPaidBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for utility_automatic_list_item_last_bill_paid is invalid. Received: " + tag);
            case 7:
                if ("layout/utility_automatic_list_item_to_be_generated_0".equals(tag)) {
                    return new UtilityAutomaticListItemToBeGeneratedBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for utility_automatic_list_item_to_be_generated is invalid. Received: " + tag);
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
        int i11;
        if (viewArr != null && viewArr.length != 0 && (i11 = INTERNAL_LAYOUT_ID_LOOKUP.get(i10)) > 0) {
            Object tag = viewArr[0].getTag();
            if (tag == null) {
                throw new RuntimeException("view must have a tag");
            }
            if (i11 == 5) {
                if ("layout/utility_automatic_list_item_header_0".equals(tag)) {
                    return new UtilityAutomaticListItemHeaderBindingImpl(xbU7b, viewArr);
                }
                throw new IllegalArgumentException("The tag for utility_automatic_list_item_header is invalid. Received: " + tag);
            }
        }
        return null;
    }
}
