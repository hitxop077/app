package p329km;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.RelativeSizeSpan;
import androidx.navigation.internal.BX.meAnPBps;
import com.paytm.utility.CustomTypefaceSpan;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import n6gcj6.sMYe.vCeOCsg;
import net.one97.paytm.common.entity.recharge.CJRAttributes;
import net.one97.paytm.common.entity.shopping.CJRFullFillmentObject;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.recharge.Gyx10a;
import net.one97.paytm.recharge.SFMiYa;
import net.one97.paytm.recharge.common.utils.ZQB7k;
import net.one97.paytm.recharge.model.CJROSActionResponseV2;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import org.json.JSONObject;
import p237hm.N1vNRFSd;
import p237hm.RFQ3AA8;
import p298jm.Bv3FS;
import p298jm.LNd998w;
import p360lm.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR extends JQAVH {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MY3jR(LNd998w textRepository, Bv3FS gtmEventListener) {
        super(textRepository, gtmEventListener);
        Intrinsics.checkNotNullParameter(textRepository, "textRepository");
        Intrinsics.checkNotNullParameter(gtmEventListener, "gtmEventListener");
    }

    @Override // p329km.JQAVH, p298jm.HicDZW
    public int baBvqf(boolean z10) {
        return z10 ? super.baBvqf(z10) : SFMiYa.v8_content_os_cc_status_banner;
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public SpannableString d3penA(Context context, CJROSActionResponseV2 cJROSActionResponseV2) {
        String strJAM6dcNA;
        String string;
        String lowerCase;
        CJROSActionResponseV2 itemLevelActions;
        String fulfillmentResponse;
        Intrinsics.checkNotNullParameter(context, "context");
        CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K = eLbhX59K();
        Intrinsics.checkNotNull(cJROrderSummaryViewModelELbhX59K);
        CJROrderedCart cJROrderedCartZnIff = cJROrderSummaryViewModelELbhX59K.znIff();
        Intrinsics.checkNotNull(cJROrderedCartZnIff);
        try {
            CJRFullFillmentObject fullFillmentOject = cJROrderedCartZnIff.getFullFillmentOject();
            if (fullFillmentOject == null || (fulfillmentResponse = fullFillmentOject.getFulfillmentResponse()) == null) {
                fulfillmentResponse = "";
            }
            strJAM6dcNA = W7Cnq5.eszJ2B0a.jAM6dcNA(new JSONObject(fulfillmentResponse), "paymentReferenceNumber");
        } catch (Exception unused) {
            strJAM6dcNA = "";
        }
        if (!TextUtils.isEmpty(strJAM6dcNA)) {
            W7Cnq5.MY3jR mY3jR = W7Cnq5.eszJ2B0a;
            String string2 = context.getString(Gyx10a.v8_os_cc_payment_ref_number, strJAM6dcNA);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return mY3jR.uTIfLNK0(string2, strJAM6dcNA);
        }
        if (cJROSActionResponseV2 == null || (itemLevelActions = cJROSActionResponseV2.getItemLevelActions()) == null || (string = itemLevelActions.getMessage()) == null) {
            string = "";
        }
        if (TextUtils.isEmpty(string)) {
            LNd998w lNd998wAXYSYCVY = aXYSYCVY();
            Intrinsics.checkNotNull(lNd998wAXYSYCVY, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.presenter.CJRFailedPendingTextSource");
            XbU7b xbU7b = (XbU7b) lNd998wAXYSYCVY;
            CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K2 = eLbhX59K();
            Intrinsics.checkNotNull(cJROrderSummaryViewModelELbhX59K2);
            CJROrderedCart cJROrderedCartZnIff2 = cJROrderSummaryViewModelELbhX59K2.znIff();
            Intrinsics.checkNotNull(cJROrderedCartZnIff2);
            CJROrderSummaryProductDetail productDetail = cJROrderedCartZnIff2.getProductDetail();
            if (productDetail != null) {
                productDetail.getAttributes();
            }
            int i10 = Gyx10a.v8_os_default_post_action_cc;
            String strIvfTYNl = xbU7b.ivfTYNl();
            if (strIvfTYNl != null) {
                lowerCase = strIvfTYNl.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            string = context.getString(i10, lowerCase);
        }
        return W7Cnq5.eszJ2B0a.uTIfLNK0(string, "");
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public List dhljW(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K = eLbhX59K();
        Intrinsics.checkNotNull(cJROrderSummaryViewModelELbhX59K);
        CJROrderedCart cJROrderedCartZnIff = cJROrderSummaryViewModelELbhX59K.znIff();
        Intrinsics.checkNotNull(cJROrderedCartZnIff);
        List listAsList = Arrays.asList(context.getString(Gyx10a.v8_os_cancel_bottom_sheet_message, owktvLvb(context, cJROrderedCartZnIff)));
        Intrinsics.checkNotNullExpressionValue(listAsList, "asList(...)");
        return listAsList;
    }

    @Override // p329km.JQAVH, p298jm.HicDZW
    public String e0iijGfH() {
        String name = N1vNRFSd.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // p329km.JQAVH, p298jm.HicDZW
    public Bundle eS7gMnr() {
        Bundle bundle = new Bundle();
        bundle.putString("recharge.component.name", RFQ3AA8.class.getName());
        return bundle;
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public SpannableString f4bPf(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K = eLbhX59K();
        Intrinsics.checkNotNull(cJROrderSummaryViewModelELbhX59K);
        CJROrderedCart cJROrderedCartZnIff = cJROrderSummaryViewModelELbhX59K.znIff();
        Intrinsics.checkNotNull(cJROrderedCartZnIff);
        String strZPJpxWz = zPJpxWz(context, cJROrderedCartZnIff);
        StringBuilder sb2 = new StringBuilder(context.getString(Gyx10a.v8_os_order_journey_payment_received_title));
        sb2.append("\n");
        sb2.append(strZPJpxWz);
        SpannableString spannableString = new SpannableString(sb2);
        spannableString.setSpan(new CustomTypefaceSpan("", Typeface.create("sans-serif", 0)), StringsKt.indexOf$default((CharSequence) spannableString, strZPJpxWz, 0, false, 6, (Object) null), spannableString.length(), 33);
        spannableString.setSpan(new RelativeSizeSpan(1.5f), StringsKt.indexOf$default((CharSequence) spannableString, strZPJpxWz, 0, false, 6, (Object) null), spannableString.length(), 33);
        return spannableString;
    }

    @Override // p329km.JQAVH, p298jm.HicDZW
    public Bundle fDw2PHn() {
        Bundle bundle = new Bundle();
        bundle.putString("recharge.component.name", RFQ3AA8.class.getName());
        return bundle;
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public SpannableString h50zL1N(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new SpannableString(context.getString(Gyx10a.v8_os_pre_processing_operator_received_title, context.getString(Gyx10a.v8_os_bill_payment)));
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public String iqeJCB(Context context) {
        String strReplace$default;
        String strReplace$default2;
        Intrinsics.checkNotNullParameter(context, "context");
        LNd998w lNd998wAXYSYCVY = aXYSYCVY();
        Intrinsics.checkNotNull(lNd998wAXYSYCVY, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.presenter.CJRFailedPendingTextSource");
        XbU7b xbU7b = (XbU7b) lNd998wAXYSYCVY;
        int i10 = Gyx10a.v8_os_pre_processing_operator_received_description;
        String strELbhX59K = xbU7b.eLbhX59K();
        String strJAM6dcNA = xbU7b.jAM6dcNA();
        if (strJAM6dcNA == null || (strReplace$default2 = StringsKt.replace$default(strJAM6dcNA, " ", "", false, 4, (Object) null)) == null || (strReplace$default = StringsKt.replace$default(strReplace$default2, Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, "", false, 4, (Object) null)) == null) {
            strReplace$default = "";
        }
        String string = context.getString(i10, strELbhX59K, ZQB7k.oZ7qYn(strReplace$default));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public String ksKCnVS(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(Gyx10a.v8_os_cc_header_title_pending_2);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public String oZuW0(Context context) {
        String rechargeNumberDisplayLabel;
        CJROrderSummaryProductDetail productDetail;
        CJRAttributes attributes;
        Intrinsics.checkNotNullParameter(context, "context");
        CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K = eLbhX59K();
        CJROrderedCart cJROrderedCartZnIff = cJROrderSummaryViewModelELbhX59K != null ? cJROrderSummaryViewModelELbhX59K.znIff() : null;
        if (cJROrderedCartZnIff == null || (productDetail = cJROrderedCartZnIff.getProductDetail()) == null || (attributes = productDetail.getAttributes()) == null || (rechargeNumberDisplayLabel = attributes.getRechargeNumberDisplayLabel()) == null) {
            rechargeNumberDisplayLabel = "";
        }
        if (TextUtils.isEmpty(rechargeNumberDisplayLabel)) {
            return ZQB7k.oZ7qYn(StringsKt.replace$default(StringsKt.replace$default(super.oZuW0(context), " ", "", false, 4, (Object) null), Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, "", false, 4, (Object) null));
        }
        return rechargeNumberDisplayLabel + " " + ZQB7k.oZ7qYn(StringsKt.replace$default(StringsKt.replace$default(super.oZuW0(context), " ", "", false, 4, (Object) null), Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, "", false, 4, (Object) null));
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public String owktvLvb(Context context, CJROrderedCart orderedItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        String string = context.getString(Gyx10a.bill_payment);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public String pIeOLUO0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(Gyx10a.cancel_paytype, context.getString(Gyx10a.bill_payment));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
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
        String strEszJ2B0a2 = W7Cnq5.eszJ2B0a.eszJ2B0a(attributes.getOperatorDisplayLabel());
        String str = strEszJ2B0a2 != null ? strEszJ2B0a2 : "";
        String string = context.getString(Gyx10a.automatic_payment_mode_cc);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String lowerCase = string.toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return str + " " + lowerCase;
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public String pwNLHN6(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(Gyx10a.v8_os_cc_header_title_pending_1);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String upperCase = string.toUpperCase();
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public String qTUhfZ(Context context, CJROrderedCart rechargeItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        CJROrderSummaryProductDetail productDetail = rechargeItem.getProductDetail();
        CJRAttributes attributes = productDetail != null ? productDetail.getAttributes() : null;
        String str = "";
        if (attributes == null) {
            return "";
        }
        String strEszJ2B0a = W7Cnq5.eszJ2B0a.eszJ2B0a(attributes.getOperatorDisplayLabel());
        if (strEszJ2B0a == null) {
            strEszJ2B0a = "";
        }
        String payTypeDisplayLabel = attributes.getPayTypeDisplayLabel();
        if (payTypeDisplayLabel != null) {
            String lowerCase = payTypeDisplayLabel.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase != null) {
                str = lowerCase;
            }
        }
        return strEszJ2B0a + " " + str;
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public SpannableString sgXstV(Context context, boolean z10, CJROrderedCart rechargeItem, boolean z11) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        String string = context.getString(Gyx10a.v8_os_bill_payment);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (!z10) {
            String string2 = context.getString(Gyx10a.recharge_order_status_success, string);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String upperCase = string2.toUpperCase();
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            return new SpannableString(upperCase);
        }
        CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K = eLbhX59K();
        Intrinsics.checkNotNull(cJROrderSummaryViewModelELbhX59K);
        CJROrderedCart cJROrderedCartZnIff = cJROrderSummaryViewModelELbhX59K.znIff();
        Intrinsics.checkNotNull(cJROrderedCartZnIff);
        String strZPJpxWz = zPJpxWz(context, cJROrderedCartZnIff);
        String string3 = context.getString(Gyx10a.recharge_order_status_success, string);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        String upperCase2 = string3.toUpperCase();
        Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
        return new SpannableString(upperCase2 + " " + strZPJpxWz);
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public String xAepMXB(Context context, CJROrderedCart rechargeItem) {
        String rechargeNumberDisplayLabel;
        String strReplace$default;
        String strReplace$default2;
        String strReplace$default3;
        String strReplace$default4;
        CJRAttributes attributes;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        LNd998w lNd998wAXYSYCVY = aXYSYCVY();
        Intrinsics.checkNotNull(lNd998wAXYSYCVY, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.presenter.CJRFailedPendingTextSource");
        XbU7b xbU7b = (XbU7b) lNd998wAXYSYCVY;
        CJROrderSummaryProductDetail productDetail = rechargeItem.getProductDetail();
        String str = "";
        if (productDetail == null || (attributes = productDetail.getAttributes()) == null || (rechargeNumberDisplayLabel = attributes.getRechargeNumberDisplayLabel()) == null) {
            rechargeNumberDisplayLabel = "";
        }
        if (TextUtils.isEmpty(rechargeNumberDisplayLabel)) {
            String strJAM6dcNA = xbU7b.jAM6dcNA();
            if (strJAM6dcNA != null && (strReplace$default3 = StringsKt.replace$default(strJAM6dcNA, " ", "", false, 4, (Object) null)) != null && (strReplace$default4 = StringsKt.replace$default(strReplace$default3, Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, "", false, 4, (Object) null)) != null) {
                str = strReplace$default4;
            }
            return ZQB7k.oZ7qYn(str);
        }
        String strJAM6dcNA2 = xbU7b.jAM6dcNA();
        if (strJAM6dcNA2 != null && (strReplace$default = StringsKt.replace$default(strJAM6dcNA2, " ", "", false, 4, (Object) null)) != null && (strReplace$default2 = StringsKt.replace$default(strReplace$default, Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, "", false, 4, (Object) null)) != null) {
            str = strReplace$default2;
        }
        return rechargeNumberDisplayLabel + " " + ZQB7k.oZ7qYn(str);
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public String zgyCN88q(Context context) {
        String strReplace$default;
        String strReplace$default2;
        Intrinsics.checkNotNullParameter(context, "context");
        LNd998w lNd998wAXYSYCVY = aXYSYCVY();
        Intrinsics.checkNotNull(lNd998wAXYSYCVY, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.presenter.CJRFailedPendingTextSource");
        XbU7b xbU7b = (XbU7b) lNd998wAXYSYCVY;
        int i10 = Gyx10a.operator_hyphen_number;
        String strELbhX59K = xbU7b.eLbhX59K();
        String strJAM6dcNA = xbU7b.jAM6dcNA();
        if (strJAM6dcNA == null || (strReplace$default2 = StringsKt.replace$default(strJAM6dcNA, " ", "", false, 4, (Object) null)) == null || (strReplace$default = StringsKt.replace$default(strReplace$default2, Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER, "", false, 4, (Object) null)) == null) {
            strReplace$default = "";
        }
        String string = context.getString(i10, strELbhX59K, ZQB7k.oZ7qYn(strReplace$default));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public String jQ1un5PA(Context context) {
        String strReplace$default;
        String strReplace$default2;
        Intrinsics.checkNotNullParameter(context, "context");
        LNd998w lNd998wAXYSYCVY = aXYSYCVY();
        Intrinsics.checkNotNull(lNd998wAXYSYCVY, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.presenter.CJRFailedPendingTextSource");
        XbU7b xbU7b = (XbU7b) lNd998wAXYSYCVY;
        int i10 = Gyx10a.v8_os_pre_processing_operator_processing_description;
        String strELbhX59K = xbU7b.eLbhX59K();
        String strJAM6dcNA = xbU7b.jAM6dcNA();
        if (strJAM6dcNA == null || (strReplace$default2 = StringsKt.replace$default(strJAM6dcNA, " ", "", false, 4, (Object) null)) == null || (strReplace$default = StringsKt.replace$default(strReplace$default2, meAnPBps.ODpF, "", false, 4, (Object) null)) == null) {
            strReplace$default = "";
        }
        String string = context.getString(i10, strELbhX59K, ZQB7k.oZ7qYn(strReplace$default));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003f  */
    @Override // p329km.JQAVH, p298jm.LNd998w
    public String zlPyDfl(Context context) {
        String upperCase;
        String cardNetwork;
        String cardNetwork2;
        CJRAttributes attributes;
        Intrinsics.checkNotNullParameter(context, "context");
        LNd998w lNd998wAXYSYCVY = aXYSYCVY();
        Intrinsics.checkNotNull(lNd998wAXYSYCVY, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.presenter.CJRFailedPendingTextSource");
        XbU7b xbU7b = (XbU7b) lNd998wAXYSYCVY;
        CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K = eLbhX59K();
        Intrinsics.checkNotNull(cJROrderSummaryViewModelELbhX59K);
        CJROrderedCart cJROrderedCartZnIff = cJROrderSummaryViewModelELbhX59K.znIff();
        Intrinsics.checkNotNull(cJROrderedCartZnIff);
        CJROrderSummaryProductDetail productDetail = cJROrderedCartZnIff.getProductDetail();
        String rechargeNumberDisplayLabel = null;
        CJRAttributes attributes2 = productDetail != null ? productDetail.getAttributes() : null;
        String strELbhX59K = xbU7b.eLbhX59K();
        String str = "";
        if (strELbhX59K != null) {
            upperCase = strELbhX59K.toUpperCase();
            Intrinsics.checkNotNullExpressionValue(upperCase, vCeOCsg.rDvfJsi);
            if (upperCase == null) {
                upperCase = "";
            }
        } else {
            upperCase = "";
        }
        CJROrderSummaryProductDetail productDetail2 = cJROrderedCartZnIff.getProductDetail();
        if (productDetail2 != null && (attributes = productDetail2.getAttributes()) != null) {
            rechargeNumberDisplayLabel = attributes.getRechargeNumberDisplayLabel();
        }
        if (TextUtils.isEmpty(rechargeNumberDisplayLabel)) {
            int i10 = Gyx10a.v8_os_order_storefront_cc_bill_payment_title;
            if (attributes2 != null && (cardNetwork2 = attributes2.getCardNetwork()) != null) {
                str = cardNetwork2;
            }
            String string = context.getString(i10, upperCase, str);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (attributes2 != null && (cardNetwork = attributes2.getCardNetwork()) != null) {
            str = cardNetwork;
        }
        return upperCase + " - " + str;
    }
}
