package p329km;

import android.content.Context;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.RelativeSizeSpan;
import com.google.firebase.remoteconfig.ktx.rt.DxFIWmn;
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
import p298jm.Bv3FS;
import p298jm.LNd998w;
import p360lm.W7Cnq5;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class RFQ3AA8 extends LNd998w {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RFQ3AA8(LNd998w textRepository, Bv3FS gtmEventListener) {
        super(textRepository, gtmEventListener, null, 4, null);
        Intrinsics.checkNotNullParameter(textRepository, "textRepository");
        Intrinsics.checkNotNullParameter(gtmEventListener, "gtmEventListener");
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
                int i10 = Gyx10a.v8_os_default_post_action_donation;
                String strIvfTYNl = xbU7b.ivfTYNl();
                String strZPJpxWz = zPJpxWz(context, cJROrderedCartZnIff);
                String strELbhX59K = xbU7b.eLbhX59K();
                CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K2 = eLbhX59K();
                if (cJROrderSummaryViewModelELbhX59K2 != null && (orderSummary = cJROrderSummaryViewModelELbhX59K2.getOrderSummary()) != null && (createdAt = orderSummary.getCreatedAt()) != null) {
                    str = createdAt;
                }
                string = context.getString(i10, strIvfTYNl, strZPJpxWz, strELbhX59K, zDWsfFRp(str));
            } else {
                string = context.getString(Gyx10a.v8_os_ref_num_post_action_donation, xbU7b.ivfTYNl(), zPJpxWz(context, cJROrderedCartZnIff), xbU7b.eLbhX59K(), strJAM6dcNA);
            }
            str = strJAM6dcNA;
        }
        return W7Cnq5.eszJ2B0a.uTIfLNK0(string, str);
    }

    @Override // p329km.LNd998w, p329km.JQAVH, p298jm.LNd998w
    public SpannableString h50zL1N(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SpannableString spannableString = new SpannableString(context.getString(Gyx10a.v8_os_storefront_title_donation));
        spannableString.setSpan(new CustomTypefaceSpan("", Typeface.create("sans-serif", 1)), 0, spannableString.length(), 33);
        spannableString.setSpan(new RelativeSizeSpan(1.5f), 0, spannableString.length(), 33);
        return spannableString;
    }

    @Override // p329km.LNd998w, p329km.JQAVH, p298jm.LNd998w
    public String oZuW0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return "";
    }

    @Override // p329km.LNd998w, p329km.JQAVH, p298jm.LNd998w
    public String pv6OM(Context context, CJROrderedCart rechargeItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        CJROrderSummaryProductDetail productDetail = rechargeItem.getProductDetail();
        CJRAttributes attributes = productDetail != null ? productDetail.getAttributes() : null;
        if (attributes == null) {
            return "";
        }
        String strEszJ2B0a = W7Cnq5.eszJ2B0a.eszJ2B0a(attributes.getOperatorDisplayLabel());
        if (strEszJ2B0a == null) {
            strEszJ2B0a = "";
        }
        String payTypeDisplayLabel = attributes.getPayTypeDisplayLabel();
        return strEszJ2B0a + " " + (payTypeDisplayLabel != null ? payTypeDisplayLabel : "");
    }

    @Override // p329km.LNd998w, p329km.JQAVH, p298jm.LNd998w
    public String qTUhfZ(Context context, CJROrderedCart rechargeItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        CJROrderSummaryProductDetail productDetail = rechargeItem.getProductDetail();
        CJRAttributes attributes = productDetail != null ? productDetail.getAttributes() : null;
        if (attributes == null) {
            return "";
        }
        String strEszJ2B0a = W7Cnq5.eszJ2B0a.eszJ2B0a(attributes.getOperatorDisplayLabel());
        if (strEszJ2B0a == null) {
            strEszJ2B0a = "";
        }
        String payTypeDisplayLabel = attributes.getPayTypeDisplayLabel();
        return strEszJ2B0a + " " + (payTypeDisplayLabel != null ? payTypeDisplayLabel : "");
    }

    @Override // p329km.LNd998w, p329km.JQAVH, p298jm.LNd998w
    public String xAepMXB(Context context, CJROrderedCart rechargeItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        return "";
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public SpannableString asrpyB(Context context, CJROrderedCart rechargeItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        SpannableString spannableString = new SpannableString(context.getString(Gyx10a.v8_os_storefront_subtitle_donation, super.zPJpxWz(context, rechargeItem)));
        spannableString.setSpan(new CustomTypefaceSpan(DxFIWmn.GoaTKRGHfuZYdd, Typeface.create("sans-serif", 0)), 0, spannableString.length(), 33);
        spannableString.setSpan(new RelativeSizeSpan(0.6f), 0, spannableString.length(), 33);
        return spannableString;
    }
}
