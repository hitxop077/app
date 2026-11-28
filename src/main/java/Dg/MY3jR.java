package Dg;

import Ac.RFQ3AA8;
import android.content.Context;
import android.text.TextUtils;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.utils.PGzD6265;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public abstract class MY3jR {
    public static boolean aXYSYCVY(CJROrderSummary cJROrderSummary) {
        if (cJROrderSummary == null || cJROrderSummary.getOrderedCartList() == null || cJROrderSummary.getOrderedCartList().size() == 0) {
            return false;
        }
        for (CJROrderedCart cJROrderedCart : cJROrderSummary.getOrderedCartList()) {
            if (cJROrderedCart != null && cJROrderedCart.getProductDetail() != null) {
                CJROrderSummaryProductDetail productDetail = cJROrderedCart.getProductDetail();
                if (productDetail == null) {
                    return false;
                }
                if (!TextUtils.isEmpty(productDetail.getProductType()) && productDetail.getProductType().equalsIgnoreCase("Recharge")) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean eLbhX59K(Context context, CJROrderSummary cJROrderSummary) {
        if (cJROrderSummary == null || cJROrderSummary.getOrderedCartList() == null || cJROrderSummary.getOrderedCartList().size() == 0) {
            return false;
        }
        for (CJROrderedCart cJROrderedCart : cJROrderSummary.getOrderedCartList()) {
            if (cJROrderedCart != null && cJROrderedCart.getProductDetail() != null) {
                CJROrderSummaryProductDetail productDetail = cJROrderedCart.getProductDetail();
                if (productDetail != null && !TextUtils.isEmpty(productDetail.getProductType()) && !TextUtils.isEmpty(productDetail.getVertical()) && productDetail.getProductType().equalsIgnoreCase(SFMiYa.MARKETPLACE) && PGzD6265.zDWsfFRp(productDetail.getVertical(), context)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static String eszJ2B0a(String str, String str2, String str3) {
        Date time;
        if (str2 == null || str2.trim().length() <= 0) {
            return "";
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str);
        String str4 = null;
        try {
            time = simpleDateFormat.parse(str2);
            try {
                Calendar calendar = Calendar.getInstance();
                calendar.setTime(time);
                calendar.add(12, 330);
                time = calendar.getTime();
            } catch (ParseException e10) {
                e = e10;
                e.getMessage();
            }
        } catch (ParseException e11) {
            e = e11;
            time = null;
        }
        try {
            str4 = new SimpleDateFormat(str3).format(time);
        } catch (Exception e12) {
            e12.getMessage();
        }
        return !TextUtils.isEmpty(str4) ? str4.replace(RFQ3AA8.GTM_CONSTANTS_SEPERATER, " ") : str2;
    }

    public static boolean ivfTYNl(JSONObject jSONObject) {
        return jSONObject != null && jSONObject.has("order_data");
    }

    public static boolean zDWsfFRp(CJROrderedCart cJROrderedCart) {
        CJROrderSummaryProductDetail productDetail;
        return (cJROrderedCart == null || (productDetail = cJROrderedCart.getProductDetail()) == null || productDetail.getVertical() == null || !productDetail.getVertical().equalsIgnoreCase("tickets")) ? false : true;
    }
}
