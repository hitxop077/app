package com.paytm.android.pd;

import Jk.lHPv.dmEsJK;
import Jq.nWf.npHpAFFKC;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.N1vNRFSd;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.XbU7b;
import androidx.navigation.internal.BX.meAnPBps;
import com.paytm.android.pd.databinding.EbdConfirmBottomSheetBindingImpl;
import com.paytm.android.pd.databinding.EbdCopyPasteBottomSheetBindingImpl;
import com.paytm.android.pd.databinding.EbdLayoutBindingImpl;
import com.paytm.android.pd.databinding.EbdShimmerLayoutBindingImpl;
import com.paytm.android.pd.databinding.LayoutEbdCopiedTextBindingImpl;
import com.paytm.android.pd.databinding.LayoutEbdGetCopiedTextBindingImpl;
import com.paytm.android.pd.databinding.ProceedButtonLayoutBindingImpl;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p497q7.SFMiYa;
import p760z3.VVpVRy;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends N1vNRFSd {
    private static final SparseIntArray INTERNAL_LAYOUT_ID_LOOKUP;
    private static final int LAYOUT_EBDCONFIRMBOTTOMSHEET = 1;
    private static final int LAYOUT_EBDCOPYPASTEBOTTOMSHEET = 2;
    private static final int LAYOUT_EBDLAYOUT = 3;
    private static final int LAYOUT_EBDSHIMMERLAYOUT = 4;
    private static final int LAYOUT_LAYOUTEBDCOPIEDTEXT = 5;
    private static final int LAYOUT_LAYOUTEBDGETCOPIEDTEXT = 6;
    private static final int LAYOUT_PROCEEDBUTTONLAYOUT = 7;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static class AAnYcst {
        public static final HashMap eszJ2B0a;

        static {
            HashMap map = new HashMap(7);
            eszJ2B0a = map;
            map.put("layout/ebd_confirm_bottom_sheet_0", Integer.valueOf(VVpVRy.ebd_confirm_bottom_sheet));
            map.put("layout/ebd_copy_paste_bottom_sheet_0", Integer.valueOf(VVpVRy.ebd_copy_paste_bottom_sheet));
            map.put("layout/ebd_layout_0", Integer.valueOf(VVpVRy.ebd_layout));
            map.put("layout/ebd_shimmer_layout_0", Integer.valueOf(VVpVRy.ebd_shimmer_layout));
            map.put("layout/layout_ebd_copied_text_0", Integer.valueOf(VVpVRy.layout_ebd_copied_text));
            map.put("layout/layout_ebd_get_copied_text_0", Integer.valueOf(VVpVRy.layout_ebd_get_copied_text));
            map.put("layout/proceed_button_layout_0", Integer.valueOf(VVpVRy.proceed_button_layout));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes9.dex */
    public static class MY3jR {
        public static final SparseArray eszJ2B0a;

        static {
            SparseArray sparseArray = new SparseArray(103);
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
            sparseArray.put(15, "darkModeEnabled");
            sparseArray.put(16, "data");
            sparseArray.put(17, "dataModel");
            sparseArray.put(18, "defaultItemData");
            sparseArray.put(19, "dialogDataModel");
            sparseArray.put(20, "disableCTA");
            sparseArray.put(21, "disableImages");
            sparseArray.put(22, "dismissAction");
            sparseArray.put(23, "entityIdentifier");
            sparseArray.put(24, SFMiYa.TAG_ENTITY_TYPE);
            sparseArray.put(25, "expiryTime");
            sparseArray.put(26, "following");
            sparseArray.put(27, "format");
            sparseArray.put(28, "fragment");
            sparseArray.put(29, "handle");
            sparseArray.put(30, "handler");
            sparseArray.put(31, "handlerVH");
            sparseArray.put(32, "headerWidget");
            sparseArray.put(33, "headerWidgetItem");
            sparseArray.put(34, "holder");
            sparseArray.put(35, "id");
            sparseArray.put(36, SFMiYa.KEY_CONTACT_IMAGEURL);
            sparseArray.put(37, "initialFrom");
            sparseArray.put(38, "initialTo");
            sparseArray.put(39, "isApplied");
            sparseArray.put(40, "isCollapsed");
            sparseArray.put(41, "isComplete");
            sparseArray.put(42, SFConstants.LEVEL_UP_IS_COMPLETED);
            sparseArray.put(43, "isFirstItem");
            sparseArray.put(44, "isLastItem");
            sparseArray.put(45, "isLeftTextBold");
            sparseArray.put(46, "isRightTextBold");
            sparseArray.put(47, "isSelected");
            sparseArray.put(48, "isSubView");
            sparseArray.put(49, TooltipItemAddressModel.TYPE_ITEM);
            sparseArray.put(50, "item1Model");
            sparseArray.put(51, "item2");
            sparseArray.put(52, "item2Model");
            sparseArray.put(53, "item3Model");
            sparseArray.put(54, "item4Model");
            sparseArray.put(55, "item5Model");
            sparseArray.put(56, "item6Model");
            sparseArray.put(57, "item7Model");
            sparseArray.put(58, "item8Model");
            sparseArray.put(59, "itemData");
            sparseArray.put(60, "itemSubtitle");
            sparseArray.put(61, "label");
            sparseArray.put(62, npHpAFFKC.gNWFAPsF);
            sparseArray.put(63, "leftText");
            sparseArray.put(64, "leftview");
            sparseArray.put(65, "levelToRateCount");
            sparseArray.put(66, "listener");
            sparseArray.put(67, "longSubtitle");
            sparseArray.put(68, "mTitle");
            sparseArray.put(69, "mainView");
            sparseArray.put(70, "menuModel");
            sparseArray.put(71, "model");
            sparseArray.put(72, "name");
            sparseArray.put(73, "notificationActive");
            sparseArray.put(74, "offerTag");
            sparseArray.put(75, "pagerIndicatorVisibility");
            sparseArray.put(76, "position");
            sparseArray.put(77, "product");
            sparseArray.put(78, "rating");
            sparseArray.put(79, "ratingData");
            sparseArray.put(80, "ratingModel");
            sparseArray.put(81, dmEsJK.oyYfDXTHArwvz);
            sparseArray.put(82, "reccoVh");
            sparseArray.put(83, "redirect");
            sparseArray.put(84, "reviewDate");
            sparseArray.put(85, "reviewDetail");
            sparseArray.put(86, "rightText");
            sparseArray.put(87, "rightview");
            sparseArray.put(88, "rippleImage");
            sparseArray.put(89, "seourl");
            sparseArray.put(90, "showMoreVisibility");
            sparseArray.put(91, "showRating");
            sparseArray.put(92, "showRatingBar");
            sparseArray.put(93, "starNumber");
            sparseArray.put(94, TooltipItemAddressModel.TYPE_SUBVIEW);
            sparseArray.put(95, "tickerText");
            sparseArray.put(96, "timerModel");
            sparseArray.put(97, "title");
            sparseArray.put(98, "totalRatings");
            sparseArray.put(99, "totalReview");
            sparseArray.put(100, "type");
            sparseArray.put(101, SFConstants.VIEW);
            sparseArray.put(102, meAnPBps.OcdDK);
        }
    }

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(7);
        INTERNAL_LAYOUT_ID_LOOKUP = sparseIntArray;
        sparseIntArray.put(VVpVRy.ebd_confirm_bottom_sheet, 1);
        sparseIntArray.put(VVpVRy.ebd_copy_paste_bottom_sheet, 2);
        sparseIntArray.put(VVpVRy.ebd_layout, 3);
        sparseIntArray.put(VVpVRy.ebd_shimmer_layout, 4);
        sparseIntArray.put(VVpVRy.layout_ebd_copied_text, 5);
        sparseIntArray.put(VVpVRy.layout_ebd_get_copied_text, 6);
        sparseIntArray.put(VVpVRy.proceed_button_layout, 7);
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
                if ("layout/ebd_confirm_bottom_sheet_0".equals(tag)) {
                    return new EbdConfirmBottomSheetBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for ebd_confirm_bottom_sheet is invalid. Received: " + tag);
            case 2:
                if ("layout/ebd_copy_paste_bottom_sheet_0".equals(tag)) {
                    return new EbdCopyPasteBottomSheetBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for ebd_copy_paste_bottom_sheet is invalid. Received: " + tag);
            case 3:
                if ("layout/ebd_layout_0".equals(tag)) {
                    return new EbdLayoutBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for ebd_layout is invalid. Received: " + tag);
            case 4:
                if ("layout/ebd_shimmer_layout_0".equals(tag)) {
                    return new EbdShimmerLayoutBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for ebd_shimmer_layout is invalid. Received: " + tag);
            case 5:
                if ("layout/layout_ebd_copied_text_0".equals(tag)) {
                    return new LayoutEbdCopiedTextBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_ebd_copied_text is invalid. Received: " + tag);
            case 6:
                if ("layout/layout_ebd_get_copied_text_0".equals(tag)) {
                    return new LayoutEbdGetCopiedTextBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for layout_ebd_get_copied_text is invalid. Received: " + tag);
            case 7:
                if ("layout/proceed_button_layout_0".equals(tag)) {
                    return new ProceedButtonLayoutBindingImpl(xbU7b, view);
                }
                throw new IllegalArgumentException("The tag for proceed_button_layout is invalid. Received: " + tag);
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
