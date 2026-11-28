package com.paytmbank.contactDiscovery;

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
    private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP = new SparseIntArray(0);

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    public static class AAnYcst {
        public static final HashMap eszJ2B0a = new HashMap(0);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes10.dex */
    public static class MY3jR {
        public static final SparseArray eszJ2B0a;

        static {
            SparseArray sparseArray = new SparseArray(100);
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
            sparseArray.put(10, "avgRating");
            sparseArray.put(11, "category");
            sparseArray.put(12, "clickhandler");
            sparseArray.put(13, "customAction");
            sparseArray.put(14, "cvvHelpModel");
            sparseArray.put(15, "darkModeEnabled");
            sparseArray.put(16, "data");
            sparseArray.put(17, "dataModel");
            sparseArray.put(18, "defaultItemData");
            sparseArray.put(19, "dialogDataModel");
            sparseArray.put(20, "dismissAction");
            sparseArray.put(21, "entityIdentifier");
            sparseArray.put(22, p497q7.SFMiYa.TAG_ENTITY_TYPE);
            sparseArray.put(23, "expiryTime");
            sparseArray.put(24, "following");
            sparseArray.put(25, "format");
            sparseArray.put(26, "fragment");
            sparseArray.put(27, "handle");
            sparseArray.put(28, "handler");
            sparseArray.put(29, "handlerVH");
            sparseArray.put(30, "headerWidget");
            sparseArray.put(31, "headerWidgetItem");
            sparseArray.put(32, "holder");
            sparseArray.put(33, "id");
            sparseArray.put(34, p497q7.SFMiYa.KEY_CONTACT_IMAGEURL);
            sparseArray.put(35, "initialFrom");
            sparseArray.put(36, "initialTo");
            sparseArray.put(37, "isApplied");
            sparseArray.put(38, "isCollapsed");
            sparseArray.put(39, "isComplete");
            sparseArray.put(40, SFConstants.LEVEL_UP_IS_COMPLETED);
            sparseArray.put(41, "isFirstItem");
            sparseArray.put(42, "isLastItem");
            sparseArray.put(43, "isSelected");
            sparseArray.put(44, "isSubView");
            sparseArray.put(45, TooltipItemAddressModel.TYPE_ITEM);
            sparseArray.put(46, "item1Model");
            sparseArray.put(47, "item2");
            sparseArray.put(48, "item2Model");
            sparseArray.put(49, "item3Model");
            sparseArray.put(50, "item4Model");
            sparseArray.put(51, "item5Model");
            sparseArray.put(52, "item6Model");
            sparseArray.put(53, "item7Model");
            sparseArray.put(54, "item8Model");
            sparseArray.put(55, "itemSubtitle");
            sparseArray.put(56, "label");
            sparseArray.put(57, "layoutManager");
            sparseArray.put(58, "leftText");
            sparseArray.put(59, "leftview");
            sparseArray.put(60, "levelToRateCount");
            sparseArray.put(61, "listener");
            sparseArray.put(62, "longSubtitle");
            sparseArray.put(63, "mTitle");
            sparseArray.put(64, "model");
            sparseArray.put(65, "name");
            sparseArray.put(66, "notificationActive");
            sparseArray.put(67, "offerTag");
            sparseArray.put(68, "pagerIndicatorVisibility");
            sparseArray.put(69, "position");
            sparseArray.put(70, "product");
            sparseArray.put(71, "rating");
            sparseArray.put(72, "ratingData");
            sparseArray.put(73, "ratingModel");
            sparseArray.put(74, "ratingTotal");
            sparseArray.put(75, "reccoVh");
            sparseArray.put(76, "redirect");
            sparseArray.put(77, "reviewDate");
            sparseArray.put(78, "reviewDetail");
            sparseArray.put(79, "rightText");
            sparseArray.put(80, "rightview");
            sparseArray.put(81, "rippleImage");
            sparseArray.put(82, "saveCardModel");
            sparseArray.put(83, "seourl");
            sparseArray.put(84, "showMoreVisibility");
            sparseArray.put(85, "showRating");
            sparseArray.put(86, "showRatingBar");
            sparseArray.put(87, "starNumber");
            sparseArray.put(88, "state");
            sparseArray.put(89, "subscriptonState");
            sparseArray.put(90, TooltipItemAddressModel.TYPE_SUBVIEW);
            sparseArray.put(91, "tickerText");
            sparseArray.put(92, "timerModel");
            sparseArray.put(93, "title");
            sparseArray.put(94, "totalRatings");
            sparseArray.put(95, "totalReview");
            sparseArray.put(96, "type");
            sparseArray.put(97, SFConstants.VIEW);
            sparseArray.put(98, "viewModel");
            sparseArray.put(99, "viewmodel");
        }
    }

    @Override // androidx.databinding.N1vNRFSd
    public List<androidx.databinding.N1vNRFSd> collectDependencies() {
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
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
        if (INTERNAL_LAYOUT_ID_LOOKUP.get(i10) <= 0 || view.getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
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
