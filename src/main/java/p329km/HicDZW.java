package p329km;

import android.content.Context;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.TextUtils;
import com.paytm.utility.CustomTypefaceSpan;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.recharge.CJRAttributes;
import net.one97.paytm.common.entity.shopping.CJRFullFillmentObject;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.recharge.Gyx10a;
import net.one97.paytm.recharge.model.CJROSActionResponseV2;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import org.json.JSONObject;
import p237hm.AXWzg4r;
import p237hm.JmXmcSi;
import p298jm.Bv3FS;
import p298jm.LNd998w;
import p360lm.W7Cnq5;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class HicDZW extends LNd998w {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HicDZW(LNd998w textRepository, Bv3FS gtmEventListener) {
        super(textRepository, gtmEventListener, null, 4, null);
        Intrinsics.checkNotNullParameter(textRepository, "textRepository");
        Intrinsics.checkNotNullParameter(gtmEventListener, "gtmEventListener");
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public SpannableString asrpyB(Context context, CJROrderedCart rechargeItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        SpannableString spannableStringAsrpyB = super.asrpyB(context, rechargeItem);
        spannableStringAsrpyB.setSpan(new CustomTypefaceSpan("", Typeface.create("sans-serif-medium", 1)), 0, spannableStringAsrpyB.length(), 33);
        return spannableStringAsrpyB;
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public boolean bYzRfh(CJROrderedCart rechargeItem) {
        int i10;
        String fulfillmentResponse;
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        try {
            CJRFullFillmentObject fullFillmentOject = rechargeItem.getFullFillmentOject();
            if (fullFillmentOject == null || (fulfillmentResponse = fullFillmentOject.getFulfillmentResponse()) == null) {
                fulfillmentResponse = "";
            }
            String strOptString = new JSONObject(fulfillmentResponse).optString("in_code", "0");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            i10 = Integer.parseInt(strOptString);
        } catch (Exception unused) {
            i10 = 0;
        }
        if (i10 == 11) {
            return true;
        }
        return super.bYzRfh(rechargeItem);
    }

    @Override // p329km.LNd998w, p329km.JQAVH, p298jm.LNd998w
    public SpannableString d3penA(Context context, CJROSActionResponseV2 cJROSActionResponseV2) {
        String string;
        String strJAM6dcNA;
        CJROrderSummary orderSummary;
        String createdAt;
        String fulfillmentResponse;
        CJROSActionResponseV2 itemLevelActions;
        Intrinsics.checkNotNullParameter(context, "context");
        String str = "";
        if (cJROSActionResponseV2 == null || (itemLevelActions = cJROSActionResponseV2.getItemLevelActions()) == null || (string = itemLevelActions.getMessage()) == null) {
            string = "";
        }
        if (TextUtils.isEmpty(string)) {
            LNd998w lNd998wAXYSYCVY = aXYSYCVY();
            Intrinsics.checkNotNull(lNd998wAXYSYCVY, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.presenter.CJRFailedPendingTextSource");
            XbU7b xbU7b = (XbU7b) lNd998wAXYSYCVY;
            CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K = eLbhX59K();
            Intrinsics.checkNotNull(cJROrderSummaryViewModelELbhX59K);
            CJROrderedCart cJROrderedCartZnIff = cJROrderSummaryViewModelELbhX59K.znIff();
            Intrinsics.checkNotNull(cJROrderedCartZnIff);
            try {
                CJRFullFillmentObject fullFillmentOject = cJROrderedCartZnIff.getFullFillmentOject();
                if (fullFillmentOject == null || (fulfillmentResponse = fullFillmentOject.getFulfillmentResponse()) == null) {
                    fulfillmentResponse = "";
                }
                JSONObject jSONObject = new JSONObject(fulfillmentResponse);
                W7Cnq5.MY3jR mY3jR = W7Cnq5.eszJ2B0a;
                strJAM6dcNA = mY3jR.jAM6dcNA(jSONObject, "OPERATOR_REF_NUMBER");
                try {
                    if (TextUtils.isEmpty(strJAM6dcNA)) {
                        strJAM6dcNA = mY3jR.jAM6dcNA(jSONObject, SFMiYa.FULLFILLMENT_KEY_OPERATOR_REF_ID);
                    }
                    if (TextUtils.isEmpty(strJAM6dcNA)) {
                        strJAM6dcNA = mY3jR.jAM6dcNA(jSONObject, SFMiYa.FULLFILLMENT_KEY_OPERATOR_REF_NUMBER);
                    }
                } catch (Exception e10) {
                    e = e10;
                    e.getMessage();
                }
            } catch (Exception e11) {
                e = e11;
                strJAM6dcNA = "";
            }
            if (TextUtils.isEmpty(strJAM6dcNA)) {
                int i10 = Gyx10a.v8_os_default_post_action_smart_card;
                String strIvfTYNl = xbU7b.ivfTYNl();
                String strZPJpxWz = zPJpxWz(context, cJROrderedCartZnIff);
                String strELbhX59K = xbU7b.eLbhX59K();
                CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K2 = eLbhX59K();
                if (cJROrderSummaryViewModelELbhX59K2 != null && (orderSummary = cJROrderSummaryViewModelELbhX59K2.getOrderSummary()) != null && (createdAt = orderSummary.getCreatedAt()) != null) {
                    str = createdAt;
                }
                string = context.getString(i10, strIvfTYNl, strZPJpxWz, strELbhX59K, zDWsfFRp(str));
            } else {
                string = context.getString(Gyx10a.v8_os_ref_num_post_action_smart_card, xbU7b.ivfTYNl(), zPJpxWz(context, cJROrderedCartZnIff), xbU7b.eLbhX59K(), strJAM6dcNA);
            }
            str = strJAM6dcNA;
        }
        return W7Cnq5.eszJ2B0a.uTIfLNK0(string, str);
    }

    @Override // p329km.LNd998w, p329km.JQAVH, p298jm.HicDZW
    public String e0iijGfH() {
        String name = AXWzg4r.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // p329km.LNd998w, p329km.JQAVH, p298jm.LNd998w
    public SpannableString h50zL1N(Context context) {
        CJROrderSummaryProductDetail productDetail;
        CJRAttributes attributes;
        Intrinsics.checkNotNullParameter(context, "context");
        CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K = eLbhX59K();
        Intrinsics.checkNotNull(cJROrderSummaryViewModelELbhX59K);
        CJROrderedCart cJROrderedCartZnIff = cJROrderSummaryViewModelELbhX59K.znIff();
        String strEszJ2B0a = W7Cnq5.eszJ2B0a.eszJ2B0a((cJROrderedCartZnIff == null || (productDetail = cJROrderedCartZnIff.getProductDetail()) == null || (attributes = productDetail.getAttributes()) == null) ? null : attributes.getTicketType());
        int i10 = Gyx10a.v8_os_pre_processing_operator_received_title;
        if (strEszJ2B0a == null) {
            strEszJ2B0a = context.getString(Gyx10a.recharge);
            Intrinsics.checkNotNullExpressionValue(strEszJ2B0a, "getString(...)");
        }
        SpannableString spannableString = new SpannableString(context.getString(i10, strEszJ2B0a));
        spannableString.setSpan(new CustomTypefaceSpan("", Typeface.create("sans-serif", 0)), 0, spannableString.length(), 33);
        return spannableString;
    }

    @Override // p329km.LNd998w, p329km.JQAVH, p298jm.HicDZW
    public String k3b39g5() {
        String name = JmXmcSi.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // p329km.LNd998w, p329km.JQAVH, p298jm.LNd998w
    public String oZuW0(Context context) {
        CJROrderSummaryProductDetail productDetail;
        CJRAttributes attributes;
        Intrinsics.checkNotNullParameter(context, "context");
        CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K = eLbhX59K();
        Intrinsics.checkNotNull(cJROrderSummaryViewModelELbhX59K);
        CJROrderedCart cJROrderedCartZnIff = cJROrderSummaryViewModelELbhX59K.znIff();
        LNd998w lNd998wAXYSYCVY = aXYSYCVY();
        Intrinsics.checkNotNull(lNd998wAXYSYCVY, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.presenter.CJRFailedPendingTextSource");
        String strOZuW0 = ((XbU7b) lNd998wAXYSYCVY).oZuW0(context);
        if (!TextUtils.isEmpty((cJROrderedCartZnIff == null || (productDetail = cJROrderedCartZnIff.getProductDetail()) == null || (attributes = productDetail.getAttributes()) == null) ? null : attributes.getRechargeNumberDisplayLabel()) || TextUtils.isEmpty(strOZuW0)) {
            return super.oZuW0(context);
        }
        String string = context.getString(Gyx10a.v8_os_recharge_number_smart_card, strOZuW0);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p329km.LNd998w, p329km.JQAVH, p298jm.LNd998w
    public SpannableString sgXstV(Context context, boolean z10, CJROrderedCart rechargeItem, boolean z11) {
        CJROrderSummaryProductDetail productDetail;
        CJRAttributes attributes;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K = eLbhX59K();
        Intrinsics.checkNotNull(cJROrderSummaryViewModelELbhX59K);
        CJROrderedCart cJROrderedCartZnIff = cJROrderSummaryViewModelELbhX59K.znIff();
        Intrinsics.checkNotNull(cJROrderedCartZnIff);
        String strZPJpxWz = zPJpxWz(context, cJROrderedCartZnIff);
        String strEszJ2B0a = W7Cnq5.eszJ2B0a.eszJ2B0a((cJROrderedCartZnIff == null || (productDetail = cJROrderedCartZnIff.getProductDetail()) == null || (attributes = productDetail.getAttributes()) == null) ? null : attributes.getTicketType());
        int i10 = Gyx10a.recharge_order_status_success;
        if (strEszJ2B0a == null) {
            strEszJ2B0a = context.getString(Gyx10a.recharge);
            Intrinsics.checkNotNullExpressionValue(strEszJ2B0a, "getString(...)");
        }
        String string = context.getString(i10, strEszJ2B0a);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String upperCase = string.toUpperCase();
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return new SpannableString(upperCase + " " + strZPJpxWz);
    }
}
