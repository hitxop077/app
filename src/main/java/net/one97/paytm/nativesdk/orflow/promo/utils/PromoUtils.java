package net.one97.paytm.nativesdk.orflow.promo.utils;

import android.content.Context;
import android.text.TextUtils;
import java.util.List;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.orflow.promo.model.Gratification;
import net.one97.paytm.nativesdk.orflow.promo.model.PromoListItem;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class PromoUtils {
    public static final String BULK_ADD_DATA = "BULK_ADD_DATA";
    public static final String FREEBIE_LIST = "FREEBIE_LIST";
    private static final int GRATIFICATION_MIN_LENGTH = 2;
    public static final int IS_ADD = 102;
    public static final int ITEM = 101;
    public static final String PROMO_DATA = "PROMO_DATA";
    public static final String PROMO_FREEBIE_INDEX = "PROMO_FREEBIE_INDEX";
    public static final String VIEW_MODE = "VIEW_MODE";

    public static int convertDpToPixel(int i10, Context context) {
        return i10 * (context.getResources().getDisplayMetrics().densityDpi / easypay.manager.Constants.ACTION_NB_PREVIOUS_BTN_CLICKED);
    }

    public static String getCustomerId() {
        return "";
    }

    public static boolean isFlashSale(PromoListItem promoListItem) {
        return (promoListItem == null || !promoListItem.isFlashSale() || TextUtils.isEmpty(promoListItem.getValidUpto())) ? false : true;
    }

    public static boolean isFreebie(PromoListItem promoListItem) {
        return promoListItem.getFreebieListId() > 0 && !TextUtils.isEmpty(promoListItem.getFreebieListUrl());
    }

    public static boolean isGratification(List<Gratification> list) {
        return list != null && list.size() >= 2;
    }

    public static void log(String str) {
        LogUtility.d("Taaha", str);
    }
}
