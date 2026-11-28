package p329km;

import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.common.entity.recharge.CJRAttributes;
import net.one97.paytm.common.entity.shopping.CJRFullFillmentObject;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.recharge.Gyx10a;
import net.one97.paytm.recharge.model.CJROSActionResponseV2;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import org.json.JSONObject;
import p298jm.Bv3FS;
import p298jm.LNd998w;
import p360lm.GU39Hcg;
import p360lm.W7Cnq5;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst extends JQAVH {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AAnYcst(LNd998w textRepository, Bv3FS gtmEventListener) {
        super(textRepository, gtmEventListener);
        Intrinsics.checkNotNullParameter(textRepository, "textRepository");
        Intrinsics.checkNotNullParameter(gtmEventListener, "gtmEventListener");
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public SpannableString d3penA(Context context, CJROSActionResponseV2 cJROSActionResponseV2) {
        String string;
        String fulfillmentResponse;
        CJROSActionResponseV2 itemLevelActions;
        Intrinsics.checkNotNullParameter(context, "context");
        String strJAM6dcNA = "";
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
            CJROrderSummaryProductDetail productDetail = cJROrderedCartZnIff.getProductDetail();
            if (productDetail != null) {
                productDetail.getAttributes();
            }
            try {
                CJRFullFillmentObject fullFillmentOject = cJROrderedCartZnIff.getFullFillmentOject();
                if (fullFillmentOject == null || (fulfillmentResponse = fullFillmentOject.getFulfillmentResponse()) == null) {
                    fulfillmentResponse = "";
                }
                JSONObject jSONObject = new JSONObject(fulfillmentResponse);
                W7Cnq5.MY3jR mY3jR = W7Cnq5.eszJ2B0a;
                strJAM6dcNA = mY3jR.jAM6dcNA(jSONObject, SFMiYa.FULLFILLMENT_KEY_OPERATOR_REF_ID);
                if (TextUtils.isEmpty(strJAM6dcNA)) {
                    strJAM6dcNA = mY3jR.jAM6dcNA(jSONObject, SFMiYa.FULLFILLMENT_KEY_OPERATOR_REF_NUMBER);
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
            String lowerCase = null;
            if (TextUtils.isEmpty(strJAM6dcNA)) {
                int i10 = Gyx10a.v8_os_default_post_action_dth;
                String strIvfTYNl = xbU7b.ivfTYNl();
                if (strIvfTYNl != null) {
                    lowerCase = strIvfTYNl.toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                }
                string = context.getString(i10, lowerCase);
            } else {
                int i11 = Gyx10a.v8_os_ref_num_post_action_mobile_postpaid_prepaid_dth;
                String strIvfTYNl2 = xbU7b.ivfTYNl();
                if (strIvfTYNl2 != null) {
                    lowerCase = strIvfTYNl2.toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                }
                string = context.getString(i11, lowerCase, xbU7b.eLbhX59K(), strJAM6dcNA);
            }
        }
        return W7Cnq5.eszJ2B0a.uTIfLNK0(string, strJAM6dcNA);
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public String pv6OM(Context context, CJROrderedCart rechargeItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        CJROrderSummaryProductDetail productDetail = rechargeItem.getProductDetail();
        CJRAttributes attributes = productDetail != null ? productDetail.getAttributes() : null;
        if (attributes == null) {
            return "";
        }
        String rechargeNumberDisplayLabel = attributes.getRechargeNumberDisplayLabel();
        if (rechargeNumberDisplayLabel == null) {
            rechargeNumberDisplayLabel = "";
        }
        if (!TextUtils.isEmpty(rechargeNumberDisplayLabel)) {
            String strEszJ2B0a = W7Cnq5.eszJ2B0a.eszJ2B0a(attributes.getOperatorDisplayLabel());
            return strEszJ2B0a == null ? "" : strEszJ2B0a;
        }
        W7Cnq5.MY3jR mY3jR = W7Cnq5.eszJ2B0a;
        String operatorDisplayLabel = attributes.getOperatorDisplayLabel();
        if (operatorDisplayLabel == null) {
            operatorDisplayLabel = "";
        }
        String serviceDisplayLabel = attributes.getServiceDisplayLabel();
        if (serviceDisplayLabel == null) {
            serviceDisplayLabel = "";
        }
        String strEszJ2B0a2 = mY3jR.eszJ2B0a(operatorDisplayLabel + " " + serviceDisplayLabel);
        return strEszJ2B0a2 == null ? "" : strEszJ2B0a2;
    }

    @Override // p329km.JQAVH, p298jm.Bv3FS
    public void qCP0O(String str, String str2, String str3, String str4) {
        GU39Hcg.MY3jR mY3jR = GU39Hcg.xINpNt2d;
        if (Intrinsics.areEqual(mY3jR.zDWsfFRp(), str)) {
            super.qCP0O(mY3jR.eLbhX59K(), str2, null, null);
        } else {
            super.qCP0O(str, str2, null, null);
        }
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public String zlPyDfl(Context context) {
        CJROrderSummaryProductDetail productDetail;
        CJRAttributes attributes;
        Intrinsics.checkNotNullParameter(context, "context");
        LNd998w lNd998wAXYSYCVY = aXYSYCVY();
        Intrinsics.checkNotNull(lNd998wAXYSYCVY, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.presenter.CJRFailedPendingTextSource");
        XbU7b xbU7b = (XbU7b) lNd998wAXYSYCVY;
        CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K = eLbhX59K();
        String rechargeNumberDisplayLabel = null;
        CJROrderedCart cJROrderedCartZnIff = cJROrderSummaryViewModelELbhX59K != null ? cJROrderSummaryViewModelELbhX59K.znIff() : null;
        if (cJROrderedCartZnIff != null && (productDetail = cJROrderedCartZnIff.getProductDetail()) != null && (attributes = productDetail.getAttributes()) != null) {
            rechargeNumberDisplayLabel = attributes.getRechargeNumberDisplayLabel();
        }
        if (!TextUtils.isEmpty(rechargeNumberDisplayLabel)) {
            return super.zlPyDfl(context);
        }
        if (Lx1jI.nuVNgEgU(xbU7b.jAM6dcNA())) {
            String string = context.getString(Gyx10a.v8_os_order_storefront_dth_recharge_title_mobile, xbU7b.eLbhX59K());
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        String string2 = context.getString(Gyx10a.v8_os_order_storefront_dth_recharge_title_subscription, xbU7b.eLbhX59K());
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }
}
