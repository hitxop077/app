package p329km;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.RelativeSizeSpan;
import com.paytm.utility.CustomTypefaceSpan;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.recharge.CJRAttributes;
import net.one97.paytm.common.entity.shopping.CJRFullFillmentObject;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.recharge.Gyx10a;
import net.one97.paytm.recharge.SFMiYa;
import net.one97.paytm.recharge.common.utils.AL02fFI;
import net.one97.paytm.recharge.common.utils.Qq2TyU2J;
import net.one97.paytm.recharge.di.helper.GTMLoader;
import net.one97.paytm.recharge.model.CJROSActionResponseV2;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import org.json.JSONObject;
import p237hm.RFQ3AA8;
import p237hm.XR9Xco;
import p237hm.XbU7b;
import p298jm.Bv3FS;
import p360lm.W7Cnq5;
import p481pm.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class LNd998w extends JQAVH {
    public final W7Cnq5.MY3jR.EnumC1550MY3jR zYD7SXW6;

    public /* synthetic */ LNd998w(p298jm.LNd998w lNd998w, Bv3FS bv3FS, W7Cnq5.MY3jR.EnumC1550MY3jR enumC1550MY3jR, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(lNd998w, bv3FS, (i10 & 4) != 0 ? null : enumC1550MY3jR);
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public String aNB31q(Context context, CJROrderedCart rechargeItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        return W7Cnq5.MY3jR.EnumC1550MY3jR.MY_PAYMENTS == this.zYD7SXW6 ? "" : super.aNB31q(context, rechargeItem);
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public String bJd1xA(Context context, CJROrderedCart rechargeItem, CJROSActionResponseV2 cJROSActionResponseV2) {
        CJROSActionResponseV2 itemLevelActions;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        if (W7Cnq5.MY3jR.EnumC1550MY3jR.MY_PAYMENTS == this.zYD7SXW6 && eLbhX59K() != null && !Intrinsics.areEqual("7", rechargeItem.getItemStatus())) {
            CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K = eLbhX59K();
            Intrinsics.checkNotNull(cJROrderSummaryViewModelELbhX59K);
            if (!cJROrderSummaryViewModelELbhX59K.bsO5Vo(rechargeItem)) {
                CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K2 = eLbhX59K();
                Intrinsics.checkNotNull(cJROrderSummaryViewModelELbhX59K2);
                if (!cJROrderSummaryViewModelELbhX59K2.bYzRfh(rechargeItem)) {
                    String message = (cJROSActionResponseV2 == null || (itemLevelActions = cJROSActionResponseV2.getItemLevelActions()) == null) ? null : itemLevelActions.getMessage();
                    if (!TextUtils.isEmpty(message)) {
                        Intrinsics.checkNotNull(message);
                        return message;
                    }
                    String string = context.getString(Gyx10a.os_my_pay_default_pseudo_post_action_msg);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    return string;
                }
            }
        }
        return super.bJd1xA(context, rechargeItem, cJROSActionResponseV2);
    }

    @Override // p329km.JQAVH, p298jm.HicDZW
    public int baBvqf(boolean z10) {
        return W7Cnq5.MY3jR.EnumC1550MY3jR.MY_PAYMENTS == this.zYD7SXW6 ? SFMiYa.v8_content_os_cc_status_banner : super.baBvqf(z10);
    }

    /* JADX WARN: Code duplicated, block: B:87:0x0182  */
    /* JADX WARN: Code duplicated, block: B:89:0x0188  */
    /* JADX WARN: Code duplicated, block: B:91:0x0190  */
    /* JADX WARN: Code duplicated, block: B:93:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:95:0x01b1  */
    @Override // p329km.JQAVH, p298jm.LNd998w
    public SpannableString d3penA(Context context, CJROSActionResponseV2 cJROSActionResponseV2) {
        String string;
        String strJAM6dcNA;
        String strIvfTYNl;
        CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K;
        CJROrderSummary orderSummary;
        String createdAt;
        String strIvfTYNl2;
        Pair pairKOOHmYh;
        CJROrderSummary orderSummary2;
        String createdAt2;
        String fulfillmentResponse;
        CJROSActionResponseV2 itemLevelActions;
        Intrinsics.checkNotNullParameter(context, "context");
        String str = "";
        if (cJROSActionResponseV2 == null || (itemLevelActions = cJROSActionResponseV2.getItemLevelActions()) == null || (string = itemLevelActions.getMessage()) == null) {
            string = "";
        }
        if (TextUtils.isEmpty(string)) {
            p298jm.LNd998w lNd998wAXYSYCVY = aXYSYCVY();
            Intrinsics.checkNotNull(lNd998wAXYSYCVY, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.presenter.CJRFailedPendingTextSource");
            XbU7b xbU7b = (XbU7b) lNd998wAXYSYCVY;
            CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K2 = eLbhX59K();
            Intrinsics.checkNotNull(cJROrderSummaryViewModelELbhX59K2);
            CJROrderedCart cJROrderedCartZnIff = cJROrderSummaryViewModelELbhX59K2.znIff();
            Intrinsics.checkNotNull(cJROrderedCartZnIff);
            CJROrderSummaryProductDetail productDetail = cJROrderedCartZnIff.getProductDetail();
            String lowerCase = null;
            CJRAttributes attributes = productDetail != null ? productDetail.getAttributes() : null;
            CJROrderSummaryProductDetail productDetail2 = cJROrderedCartZnIff.getProductDetail();
            long categoryId = productDetail2 != null ? productDetail2.getCategoryId() : -1L;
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
                        strJAM6dcNA = mY3jR.jAM6dcNA(jSONObject, p497q7.SFMiYa.FULLFILLMENT_KEY_OPERATOR_REF_ID);
                    }
                    if (TextUtils.isEmpty(strJAM6dcNA)) {
                        strJAM6dcNA = mY3jR.jAM6dcNA(jSONObject, p497q7.SFMiYa.FULLFILLMENT_KEY_OPERATOR_REF_NUMBER);
                    }
                } catch (Exception e10) {
                    e = e10;
                    e.getMessage();
                }
            } catch (Exception e11) {
                e = e11;
                strJAM6dcNA = "";
            }
            if (GTMLoader.eszJ2B0a.fIz14cTt().contains(Long.valueOf(categoryId))) {
                if (TextUtils.isEmpty(strJAM6dcNA)) {
                    int i10 = Gyx10a.recharge_details_operator_contact_customer_care;
                    String strIvfTYNl3 = xbU7b.ivfTYNl();
                    if (strIvfTYNl3 != null) {
                        lowerCase = strIvfTYNl3.toLowerCase();
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    }
                    string = context.getString(i10, lowerCase, xbU7b.eLbhX59K());
                } else {
                    int i11 = Gyx10a.recharge_details_operator_contact_referenceid;
                    String strIvfTYNl4 = xbU7b.ivfTYNl();
                    if (strIvfTYNl4 != null) {
                        lowerCase = strIvfTYNl4.toLowerCase();
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    }
                    string = context.getString(i11, lowerCase, xbU7b.eLbhX59K(), strJAM6dcNA);
                }
            } else if (AL02fFI.zDWsfFRp == categoryId || AL02fFI.ivfTYNl == categoryId || AL02fFI.osx7Pl0E == categoryId) {
                if (StringsKt.equals("prepaid", attributes != null ? attributes.getPaytype() : null, true)) {
                    CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K3 = eLbhX59K();
                    if (!TextUtils.isEmpty(String.valueOf((cJROrderSummaryViewModelELbhX59K3 == null || (pairKOOHmYh = cJROrderSummaryViewModelELbhX59K3.kOOHmYh(context, cJROrderedCartZnIff)) == null) ? null : (String) pairKOOHmYh.getFirst()))) {
                        string = context.getString(Gyx10a.v8_os_default_post_action_elec);
                    } else if (TextUtils.isEmpty(strJAM6dcNA)) {
                        int i12 = Gyx10a.v8_os_default_post_action_elec_gas_water;
                        strIvfTYNl = xbU7b.ivfTYNl();
                        if (strIvfTYNl != null) {
                            lowerCase = strIvfTYNl.toLowerCase();
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        }
                        String strZPJpxWz = zPJpxWz(context, cJROrderedCartZnIff);
                        String strELbhX59K = xbU7b.eLbhX59K();
                        cJROrderSummaryViewModelELbhX59K = eLbhX59K();
                        if (cJROrderSummaryViewModelELbhX59K != null) {
                            str = createdAt;
                        }
                        string = context.getString(i12, lowerCase, strZPJpxWz, strELbhX59K, zDWsfFRp(str));
                    } else {
                        int i13 = Gyx10a.v8_os_ref_num_post_action_elec_gas_water;
                        strIvfTYNl2 = xbU7b.ivfTYNl();
                        if (strIvfTYNl2 != null) {
                            lowerCase = strIvfTYNl2.toLowerCase();
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        }
                        string = context.getString(i13, lowerCase, zPJpxWz(context, cJROrderedCartZnIff), xbU7b.eLbhX59K(), strJAM6dcNA);
                    }
                } else if (TextUtils.isEmpty(strJAM6dcNA)) {
                    int i14 = Gyx10a.v8_os_ref_num_post_action_elec_gas_water;
                    strIvfTYNl2 = xbU7b.ivfTYNl();
                    if (strIvfTYNl2 != null) {
                        lowerCase = strIvfTYNl2.toLowerCase();
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    }
                    string = context.getString(i14, lowerCase, zPJpxWz(context, cJROrderedCartZnIff), xbU7b.eLbhX59K(), strJAM6dcNA);
                } else {
                    int i15 = Gyx10a.v8_os_default_post_action_elec_gas_water;
                    strIvfTYNl = xbU7b.ivfTYNl();
                    if (strIvfTYNl != null) {
                        lowerCase = strIvfTYNl.toLowerCase();
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    }
                    String strZPJpxWz2 = zPJpxWz(context, cJROrderedCartZnIff);
                    String strELbhX59K2 = xbU7b.eLbhX59K();
                    cJROrderSummaryViewModelELbhX59K = eLbhX59K();
                    if (cJROrderSummaryViewModelELbhX59K != null && (orderSummary = cJROrderSummaryViewModelELbhX59K.getOrderSummary()) != null && (createdAt = orderSummary.getCreatedAt()) != null) {
                        str = createdAt;
                    }
                    string = context.getString(i15, lowerCase, strZPJpxWz2, strELbhX59K2, zDWsfFRp(str));
                }
            } else if (W7Cnq5.MY3jR.EnumC1550MY3jR.MY_PAYMENTS == this.zYD7SXW6) {
                string = context.getString(Gyx10a.os_my_pay_default_success_post_action_msg);
            } else if (TextUtils.isEmpty(strJAM6dcNA)) {
                int i16 = Gyx10a.v8_os_default_post_action_elec_gas_water;
                String strIvfTYNl5 = xbU7b.ivfTYNl();
                String strZPJpxWz3 = zPJpxWz(context, cJROrderedCartZnIff);
                String strELbhX59K3 = xbU7b.eLbhX59K();
                CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K4 = eLbhX59K();
                if (cJROrderSummaryViewModelELbhX59K4 != null && (orderSummary2 = cJROrderSummaryViewModelELbhX59K4.getOrderSummary()) != null && (createdAt2 = orderSummary2.getCreatedAt()) != null) {
                    str = createdAt2;
                }
                string = context.getString(i16, strIvfTYNl5, strZPJpxWz3, strELbhX59K3, zDWsfFRp(str));
            } else {
                string = context.getString(Gyx10a.v8_os_ref_num_post_action_elec_gas_water, xbU7b.ivfTYNl(), zPJpxWz(context, cJROrderedCartZnIff), xbU7b.eLbhX59K(), strJAM6dcNA);
            }
            str = strJAM6dcNA;
        }
        return W7Cnq5.eszJ2B0a.uTIfLNK0(string, str);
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
        if (W7Cnq5.MY3jR.EnumC1550MY3jR.MY_PAYMENTS == this.zYD7SXW6) {
            String name = XR9Xco.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            return name;
        }
        String name2 = XbU7b.class.getName();
        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
        return name2;
    }

    @Override // p329km.JQAVH, p298jm.HicDZW
    public Bundle eS7gMnr() {
        if (W7Cnq5.MY3jR.EnumC1550MY3jR.MY_PAYMENTS != this.zYD7SXW6) {
            return super.eS7gMnr();
        }
        Bundle bundle = new Bundle();
        bundle.putString("recharge.component.name", RFQ3AA8.class.getName());
        return bundle;
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public SpannableString f4bPf(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (W7Cnq5.MY3jR.EnumC1550MY3jR.MY_PAYMENTS != this.zYD7SXW6) {
            return super.f4bPf(context);
        }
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
        if (W7Cnq5.MY3jR.EnumC1550MY3jR.MY_PAYMENTS != this.zYD7SXW6) {
            return super.fDw2PHn();
        }
        Bundle bundle = new Bundle();
        bundle.putString("recharge.component.name", RFQ3AA8.class.getName());
        return bundle;
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public SpannableString h50zL1N(Context context) {
        Pair pairKOOHmYh;
        Intrinsics.checkNotNullParameter(context, "context");
        CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K = eLbhX59K();
        Intrinsics.checkNotNull(cJROrderSummaryViewModelELbhX59K);
        if (cJROrderSummaryViewModelELbhX59K.kHUok5hr().size() > 1) {
            CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K2 = eLbhX59K();
            Intrinsics.checkNotNull(cJROrderSummaryViewModelELbhX59K2);
            if (!cJROrderSummaryViewModelELbhX59K2.getAllSuccess()) {
                return new SpannableString(context.getString(Gyx10a.v8_os_order_journey_payment_received_title));
            }
        }
        CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K3 = eLbhX59K();
        Intrinsics.checkNotNull(cJROrderSummaryViewModelELbhX59K3);
        CJROrderedCart cJROrderedCartZnIff = cJROrderSummaryViewModelELbhX59K3.znIff();
        Intrinsics.checkNotNull(cJROrderedCartZnIff);
        CJROrderSummaryProductDetail productDetail = cJROrderedCartZnIff.getProductDetail();
        long categoryId = productDetail != null ? productDetail.getCategoryId() : -1L;
        if (GTMLoader.eszJ2B0a.fIz14cTt().contains(Long.valueOf(categoryId))) {
            return new SpannableString(context.getString(Gyx10a.v8_os_pre_processing_operator_received_title, context.getString(Gyx10a.v8_os_lpg_payment)));
        }
        if (AL02fFI.zDWsfFRp == categoryId || AL02fFI.ivfTYNl == categoryId || AL02fFI.osx7Pl0E == categoryId) {
            CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K4 = eLbhX59K();
            return !TextUtils.isEmpty(String.valueOf((cJROrderSummaryViewModelELbhX59K4 == null || (pairKOOHmYh = cJROrderSummaryViewModelELbhX59K4.kOOHmYh(context, cJROrderedCartZnIff)) == null) ? null : (String) pairKOOHmYh.getFirst())) ? new SpannableString(context.getString(Gyx10a.v8_os_pre_processing_operator_received_title, context.getString(Gyx10a.v8_os_meter_recharge))) : new SpannableString(context.getString(Gyx10a.v8_os_pre_processing_operator_received_title, context.getString(Gyx10a.v8_os_bill_payment)));
        }
        if (W7Cnq5.MY3jR.EnumC1550MY3jR.MY_PAYMENTS == this.zYD7SXW6) {
            p298jm.LNd998w lNd998wAXYSYCVY = aXYSYCVY();
            Intrinsics.checkNotNull(lNd998wAXYSYCVY, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.presenter.CJRFailedPendingTextSource");
            int i10 = Gyx10a.os_recharge_my_pay_order_status_success;
            String strIvfTYNl = ((XbU7b) lNd998wAXYSYCVY).ivfTYNl();
            if (strIvfTYNl == null) {
                strIvfTYNl = context.getString(Gyx10a.v8_os_bill_payment);
                Intrinsics.checkNotNullExpressionValue(strIvfTYNl, "getString(...)");
            }
            return new SpannableString(context.getString(i10, strIvfTYNl));
        }
        p298jm.LNd998w lNd998wAXYSYCVY2 = aXYSYCVY();
        Intrinsics.checkNotNull(lNd998wAXYSYCVY2, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.presenter.CJRFailedPendingTextSource");
        int i11 = Gyx10a.v8_os_pre_processing_operator_received_title;
        String strIvfTYNl2 = ((XbU7b) lNd998wAXYSYCVY2).ivfTYNl();
        if (strIvfTYNl2 == null) {
            strIvfTYNl2 = context.getString(Gyx10a.v8_os_bill_payment);
            Intrinsics.checkNotNullExpressionValue(strIvfTYNl2, "getString(...)");
        }
        return new SpannableString(context.getString(i11, strIvfTYNl2));
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public String iqeJCB(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (W7Cnq5.MY3jR.EnumC1550MY3jR.MY_PAYMENTS != this.zYD7SXW6) {
            return super.iqeJCB(context);
        }
        p298jm.LNd998w lNd998wAXYSYCVY = aXYSYCVY();
        Intrinsics.checkNotNull(lNd998wAXYSYCVY, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.presenter.CJRFailedPendingTextSource");
        XbU7b xbU7b = (XbU7b) lNd998wAXYSYCVY;
        String string = context.getString(Gyx10a.v8_os_pre_processing_operator_received_description, xbU7b.eLbhX59K(), ivfTYNl(context, xbU7b.aXYSYCVY()));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0067 A[Catch: Exception -> 0x00f8, TRY_ENTER, TryCatch #2 {Exception -> 0x00f8, blocks: (B:15:0x0024, B:17:0x0028, B:31:0x005d, B:34:0x0067, B:36:0x0074, B:38:0x007a, B:40:0x008d, B:52:0x00cb, B:54:0x00d1, B:56:0x00d7, B:58:0x00ea, B:48:0x00b0, B:51:0x00b9, B:26:0x0041, B:29:0x004a, B:22:0x0030, B:43:0x009d), top: B:66:0x0024, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0074 A[Catch: Exception -> 0x00f8, TryCatch #2 {Exception -> 0x00f8, blocks: (B:15:0x0024, B:17:0x0028, B:31:0x005d, B:34:0x0067, B:36:0x0074, B:38:0x007a, B:40:0x008d, B:52:0x00cb, B:54:0x00d1, B:56:0x00d7, B:58:0x00ea, B:48:0x00b0, B:51:0x00b9, B:26:0x0041, B:29:0x004a, B:22:0x0030, B:43:0x009d), top: B:66:0x0024, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x007a A[Catch: Exception -> 0x00f8, TryCatch #2 {Exception -> 0x00f8, blocks: (B:15:0x0024, B:17:0x0028, B:31:0x005d, B:34:0x0067, B:36:0x0074, B:38:0x007a, B:40:0x008d, B:52:0x00cb, B:54:0x00d1, B:56:0x00d7, B:58:0x00ea, B:48:0x00b0, B:51:0x00b9, B:26:0x0041, B:29:0x004a, B:22:0x0030, B:43:0x009d), top: B:66:0x0024, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x008d A[Catch: Exception -> 0x00f8, TRY_LEAVE, TryCatch #2 {Exception -> 0x00f8, blocks: (B:15:0x0024, B:17:0x0028, B:31:0x005d, B:34:0x0067, B:36:0x0074, B:38:0x007a, B:40:0x008d, B:52:0x00cb, B:54:0x00d1, B:56:0x00d7, B:58:0x00ea, B:48:0x00b0, B:51:0x00b9, B:26:0x0041, B:29:0x004a, B:22:0x0030, B:43:0x009d), top: B:66:0x0024, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:46:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d1 A[Catch: Exception -> 0x00f8, TryCatch #2 {Exception -> 0x00f8, blocks: (B:15:0x0024, B:17:0x0028, B:31:0x005d, B:34:0x0067, B:36:0x0074, B:38:0x007a, B:40:0x008d, B:52:0x00cb, B:54:0x00d1, B:56:0x00d7, B:58:0x00ea, B:48:0x00b0, B:51:0x00b9, B:26:0x0041, B:29:0x004a, B:22:0x0030, B:43:0x009d), top: B:66:0x0024, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x00d7 A[Catch: Exception -> 0x00f8, TryCatch #2 {Exception -> 0x00f8, blocks: (B:15:0x0024, B:17:0x0028, B:31:0x005d, B:34:0x0067, B:36:0x0074, B:38:0x007a, B:40:0x008d, B:52:0x00cb, B:54:0x00d1, B:56:0x00d7, B:58:0x00ea, B:48:0x00b0, B:51:0x00b9, B:26:0x0041, B:29:0x004a, B:22:0x0030, B:43:0x009d), top: B:66:0x0024, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x00ea A[Catch: Exception -> 0x00f8, TRY_LEAVE, TryCatch #2 {Exception -> 0x00f8, blocks: (B:15:0x0024, B:17:0x0028, B:31:0x005d, B:34:0x0067, B:36:0x0074, B:38:0x007a, B:40:0x008d, B:52:0x00cb, B:54:0x00d1, B:56:0x00d7, B:58:0x00ea, B:48:0x00b0, B:51:0x00b9, B:26:0x0041, B:29:0x004a, B:22:0x0030, B:43:0x009d), top: B:66:0x0024, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x009d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:38:0x007a, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:56:0x00d7, please report this as an issue */
    public final String ivfTYNl(Context context, Object obj) {
        String rechargeNumberDisplayLabel;
        String str;
        String str2;
        CJROrderSummaryProductDetail productDetail;
        CJRAttributes attributes;
        CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K = eLbhX59K();
        CJROrderedCart cJROrderedCartZnIff = cJROrderSummaryViewModelELbhX59K != null ? cJROrderSummaryViewModelELbhX59K.znIff() : null;
        if (cJROrderedCartZnIff == null || (productDetail = cJROrderedCartZnIff.getProductDetail()) == null || (attributes = productDetail.getAttributes()) == null || (rechargeNumberDisplayLabel = attributes.getRechargeNumberDisplayLabel()) == null) {
            rechargeNumberDisplayLabel = "";
        }
        try {
            Map map = obj instanceof Map ? (Map) obj : null;
            if (map != null) {
                try {
                    str = (String) map.get(W7Cnq5.eszJ2B0a.oZ7qYn());
                    if (str == null) {
                        str = "";
                    }
                } catch (Exception e10) {
                    AAnYcst aAnYcst = AAnYcst.eszJ2B0a;
                    String message = e10.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    aAnYcst.dUI84("MyPayment: payment-mode not received: " + message);
                    str = null;
                }
                if (!TextUtils.isEmpty(str)) {
                    Intrinsics.checkNotNull(str);
                    if (StringsKt.contains$default((CharSequence) str, (CharSequence) "@", false, 2, (Object) null)) {
                        if (!TextUtils.isEmpty(rechargeNumberDisplayLabel)) {
                            String string = context.getString(Gyx10a.os_recharge_number_my_pay_upi, str);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            return string;
                        }
                        return rechargeNumberDisplayLabel + " " + str;
                    }
                }
                if (map != null) {
                    try {
                        str2 = (String) map.get(W7Cnq5.eszJ2B0a.osx7Pl0E());
                        if (str2 == null) {
                            str = "";
                        } else {
                            str = str2;
                        }
                    } catch (Exception e11) {
                        AAnYcst aAnYcst2 = AAnYcst.eszJ2B0a;
                        String message2 = e11.getMessage();
                        if (message2 == null) {
                            message2 = "";
                        }
                        aAnYcst2.dUI84("MyPayment: payment-mode not received: " + message2);
                    }
                }
                if (!TextUtils.isEmpty(str)) {
                    if (!TextUtils.isEmpty(rechargeNumberDisplayLabel)) {
                        String string2 = context.getString(Gyx10a.os_recharge_number_my_pay_account, str);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        return string2;
                    }
                    return rechargeNumberDisplayLabel + " " + str;
                }
            } else {
                str = null;
                if (!TextUtils.isEmpty(str)) {
                    Intrinsics.checkNotNull(str);
                    if (StringsKt.contains$default((CharSequence) str, (CharSequence) "@", false, 2, (Object) null)) {
                        if (!TextUtils.isEmpty(rechargeNumberDisplayLabel)) {
                            String string3 = context.getString(Gyx10a.os_recharge_number_my_pay_upi, str);
                            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                            return string3;
                        }
                        return rechargeNumberDisplayLabel + " " + str;
                    }
                }
                if (map != null) {
                    str2 = (String) map.get(W7Cnq5.eszJ2B0a.osx7Pl0E());
                    if (str2 == null) {
                        str = "";
                    } else {
                        str = str2;
                    }
                }
                if (!TextUtils.isEmpty(str)) {
                    if (!TextUtils.isEmpty(rechargeNumberDisplayLabel)) {
                        String string4 = context.getString(Gyx10a.os_recharge_number_my_pay_account, str);
                        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                        return string4;
                    }
                    return rechargeNumberDisplayLabel + " " + str;
                }
            }
        } catch (Exception unused) {
        }
        return "";
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public String jQ1un5PA(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (W7Cnq5.MY3jR.EnumC1550MY3jR.MY_PAYMENTS != this.zYD7SXW6) {
            return super.jQ1un5PA(context);
        }
        p298jm.LNd998w lNd998wAXYSYCVY = aXYSYCVY();
        Intrinsics.checkNotNull(lNd998wAXYSYCVY, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.presenter.CJRFailedPendingTextSource");
        XbU7b xbU7b = (XbU7b) lNd998wAXYSYCVY;
        String string = context.getString(Gyx10a.v8_os_pre_processing_operator_processing_description, xbU7b.eLbhX59K(), ivfTYNl(context, xbU7b.aXYSYCVY()));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p329km.JQAVH, p298jm.HicDZW
    public W7Cnq5.MY3jR.EnumC1550MY3jR jdF33N() {
        return this.zYD7SXW6;
    }

    @Override // p329km.JQAVH, p298jm.HicDZW
    public String k3b39g5() {
        String name = p237hm.W7Cnq5.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0052  */
    /* JADX WARN: Code duplicated, block: B:20:0x0058  */
    /* JADX WARN: Code duplicated, block: B:21:0x005d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0069  */
    /* JADX WARN: Code duplicated, block: B:29:0x0071 A[Catch: Exception -> 0x0067, TryCatch #0 {Exception -> 0x0067, blocks: (B:24:0x0062, B:27:0x006a, B:29:0x0071, B:31:0x0079, B:34:0x0080), top: B:76:0x0062 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x007f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0097 A[Catch: Exception -> 0x00c3, TryCatch #1 {Exception -> 0x00c3, blocks: (B:35:0x008b, B:37:0x0097, B:39:0x009d, B:41:0x00a9, B:43:0x00b9), top: B:78:0x008b }] */
    /* JADX WARN: Code duplicated, block: B:39:0x009d A[Catch: Exception -> 0x00c3, TryCatch #1 {Exception -> 0x00c3, blocks: (B:35:0x008b, B:37:0x0097, B:39:0x009d, B:41:0x00a9, B:43:0x00b9), top: B:78:0x008b }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:51:0x00db  */
    /* JADX WARN: Code duplicated, block: B:53:0x00de  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:59:0x010a A[LOOP:0: B:57:0x0104->B:59:0x010a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:61:0x0137  */
    /* JADX WARN: Code duplicated, block: B:65:0x014b  */
    /* JADX WARN: Code duplicated, block: B:66:0x014d  */
    /* JADX WARN: Code duplicated, block: B:69:0x0152  */
    /* JADX WARN: Code duplicated, block: B:72:0x0156  */
    /* JADX WARN: Code duplicated, block: B:76:0x0062 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // p329km.JQAVH, p298jm.LNd998w
    public Pair kOOHmYh(Context context, CJROrderedCart rechargeItem) {
        CJROrderSummaryProductDetail productDetail;
        CJRAttributes attributes;
        String paytype;
        String strJAM6dcNA;
        String strJAM6dcNA2;
        List listSplit$default;
        Integer numValueOf;
        String strReplace;
        ArrayList arrayList;
        Iterator it2;
        JSONObject jSONObject;
        CJRFullFillmentObject fullFillmentOject;
        String fulfillmentResponse;
        W7Cnq5.MY3jR mY3jR;
        String strJAM6dcNA3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        CJROrderSummaryProductDetail productDetail2 = rechargeItem.getProductDetail();
        long categoryId = productDetail2 != null ? productDetail2.getCategoryId() : -1L;
        String strJoinToString$default = null;
        if (AL02fFI.zDWsfFRp == categoryId || AL02fFI.ivfTYNl == categoryId || AL02fFI.osx7Pl0E == categoryId) {
            productDetail = rechargeItem.getProductDetail();
            if (productDetail != null) {
                attributes = productDetail.getAttributes();
            } else {
                attributes = null;
            }
            if (attributes != null) {
                try {
                    paytype = attributes.getPaytype();
                } catch (Exception unused) {
                    strJAM6dcNA2 = null;
                    strJAM6dcNA = null;
                    if (TextUtils.isEmpty(strJAM6dcNA)) {
                        strJoinToString$default = strJAM6dcNA;
                    } else {
                        if (strJAM6dcNA != null) {
                            listSplit$default = StringsKt.split$default((CharSequence) strJAM6dcNA, new String[]{","}, false, 0, 6, (Object) null);
                        } else {
                            listSplit$default = null;
                        }
                        numValueOf = listSplit$default != null ? Integer.valueOf(listSplit$default.size()) : null;
                        Intrinsics.checkNotNull(numValueOf);
                        if (numValueOf.intValue() > 0) {
                            List list = listSplit$default;
                            arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                            it2 = list.iterator();
                            while (it2.hasNext()) {
                                arrayList.add(new Regex("(.{4})").replace(StringsKt.trim((CharSequence) it2.next()).toString(), "$0 "));
                            }
                            strJoinToString$default = CollectionsKt.joinToString$default(arrayList, "\n", null, null, 0, null, null, 62, null);
                            strReplace = strJAM6dcNA;
                        } else {
                            Intrinsics.checkNotNull(strJAM6dcNA);
                            strReplace = new Regex("(.{4})").replace(strJAM6dcNA, "$0 ");
                            strJoinToString$default = "";
                        }
                        if (TextUtils.isEmpty(strJoinToString$default)) {
                            strJoinToString$default = strReplace;
                        }
                    }
                    if (strJoinToString$default == null) {
                        strJoinToString$default = "";
                    }
                    return new Pair(strJoinToString$default, strJAM6dcNA2 != null ? strJAM6dcNA2 : "");
                }
            } else {
                paytype = null;
            }
            if (StringsKt.equals("prepaid", paytype, true)) {
                fullFillmentOject = rechargeItem.getFullFillmentOject();
                if (fullFillmentOject != null || (fulfillmentResponse = fullFillmentOject.getFulfillmentResponse()) == null) {
                    fulfillmentResponse = "";
                }
                jSONObject = new JSONObject(fulfillmentResponse);
                mY3jR = W7Cnq5.eszJ2B0a;
                strJAM6dcNA2 = mY3jR.jAM6dcNA(jSONObject, "VOUCHER_LABEL");
                try {
                    strJAM6dcNA3 = mY3jR.jAM6dcNA(jSONObject, "VOUCHER_CODE_HTML");
                    if (!TextUtils.isEmpty(strJAM6dcNA3)) {
                        return new Pair(strJAM6dcNA3, strJAM6dcNA2);
                    }
                    strJAM6dcNA = mY3jR.jAM6dcNA(jSONObject, "VOUCHER_CODE");
                    if (TextUtils.isEmpty(strJAM6dcNA) && !GTMLoader.eszJ2B0a.n84TFkA9().contains(Long.valueOf(categoryId))) {
                        strJAM6dcNA = mY3jR.jAM6dcNA(jSONObject, p497q7.SFMiYa.FULLFILLMENT_KEY_OPERATOR_REF_NUMBER);
                    }
                } catch (Exception unused2) {
                    strJAM6dcNA = null;
                }
            } else {
                strJAM6dcNA2 = null;
                strJAM6dcNA = null;
            }
            if (TextUtils.isEmpty(strJAM6dcNA)) {
                if (strJAM6dcNA != null) {
                    listSplit$default = StringsKt.split$default((CharSequence) strJAM6dcNA, new String[]{","}, false, 0, 6, (Object) null);
                } else {
                    listSplit$default = null;
                }
                if (listSplit$default != null) {
                }
                Intrinsics.checkNotNull(numValueOf);
                if (numValueOf.intValue() > 0) {
                    List list2 = listSplit$default;
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                    it2 = list2.iterator();
                    while (it2.hasNext()) {
                        arrayList.add(new Regex("(.{4})").replace(StringsKt.trim((CharSequence) it2.next()).toString(), "$0 "));
                    }
                    strJoinToString$default = CollectionsKt.joinToString$default(arrayList, "\n", null, null, 0, null, null, 62, null);
                    strReplace = strJAM6dcNA;
                } else {
                    Intrinsics.checkNotNull(strJAM6dcNA);
                    strReplace = new Regex("(.{4})").replace(strJAM6dcNA, "$0 ");
                    strJoinToString$default = "";
                }
                if (TextUtils.isEmpty(strJoinToString$default)) {
                    strJoinToString$default = strReplace;
                }
            } else {
                strJoinToString$default = strJAM6dcNA;
            }
        } else {
            GTMLoader gTMLoader = GTMLoader.eszJ2B0a;
            if (gTMLoader.fIz14cTt().contains(Long.valueOf(categoryId)) || gTMLoader.cNOKsX().contains(Long.valueOf(categoryId))) {
                productDetail = rechargeItem.getProductDetail();
                if (productDetail != null) {
                    attributes = productDetail.getAttributes();
                } else {
                    attributes = null;
                }
                if (attributes != null) {
                    paytype = attributes.getPaytype();
                } else {
                    paytype = null;
                }
                if (StringsKt.equals("prepaid", paytype, true)) {
                    fullFillmentOject = rechargeItem.getFullFillmentOject();
                    if (fullFillmentOject != null) {
                        fulfillmentResponse = "";
                    } else {
                        fulfillmentResponse = "";
                    }
                    jSONObject = new JSONObject(fulfillmentResponse);
                    mY3jR = W7Cnq5.eszJ2B0a;
                    strJAM6dcNA2 = mY3jR.jAM6dcNA(jSONObject, "VOUCHER_LABEL");
                    strJAM6dcNA3 = mY3jR.jAM6dcNA(jSONObject, "VOUCHER_CODE_HTML");
                    if (!TextUtils.isEmpty(strJAM6dcNA3)) {
                        return new Pair(strJAM6dcNA3, strJAM6dcNA2);
                    }
                    strJAM6dcNA = mY3jR.jAM6dcNA(jSONObject, "VOUCHER_CODE");
                    if (TextUtils.isEmpty(strJAM6dcNA)) {
                        strJAM6dcNA = mY3jR.jAM6dcNA(jSONObject, p497q7.SFMiYa.FULLFILLMENT_KEY_OPERATOR_REF_NUMBER);
                    }
                } else {
                    strJAM6dcNA2 = null;
                    strJAM6dcNA = null;
                }
                if (TextUtils.isEmpty(strJAM6dcNA)) {
                    if (strJAM6dcNA != null) {
                        listSplit$default = StringsKt.split$default((CharSequence) strJAM6dcNA, new String[]{","}, false, 0, 6, (Object) null);
                    } else {
                        listSplit$default = null;
                    }
                    if (listSplit$default != null) {
                    }
                    Intrinsics.checkNotNull(numValueOf);
                    if (numValueOf.intValue() > 0) {
                        List list3 = listSplit$default;
                        arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list3, 10));
                        it2 = list3.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(new Regex("(.{4})").replace(StringsKt.trim((CharSequence) it2.next()).toString(), "$0 "));
                        }
                        strJoinToString$default = CollectionsKt.joinToString$default(arrayList, "\n", null, null, 0, null, null, 62, null);
                        strReplace = strJAM6dcNA;
                    } else {
                        Intrinsics.checkNotNull(strJAM6dcNA);
                        strReplace = new Regex("(.{4})").replace(strJAM6dcNA, "$0 ");
                        strJoinToString$default = "";
                    }
                    if (TextUtils.isEmpty(strJoinToString$default)) {
                        strJoinToString$default = strReplace;
                    }
                } else {
                    strJoinToString$default = strJAM6dcNA;
                }
            } else {
                strJAM6dcNA2 = null;
            }
        }
        if (strJoinToString$default == null) {
            strJoinToString$default = "";
        }
        return new Pair(strJoinToString$default, strJAM6dcNA2 != null ? strJAM6dcNA2 : "");
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public String ksKCnVS(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (W7Cnq5.MY3jR.EnumC1550MY3jR.MY_PAYMENTS != this.zYD7SXW6) {
            return super.ksKCnVS(context);
        }
        String string = context.getString(Gyx10a.os_my_pay_header_title_pending_2);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public String oZuW0(Context context) {
        CJROrderSummaryProductDetail productDetail;
        Intrinsics.checkNotNullParameter(context, "context");
        CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K = eLbhX59K();
        CJROrderedCart cJROrderedCartZnIff = cJROrderSummaryViewModelELbhX59K != null ? cJROrderSummaryViewModelELbhX59K.znIff() : null;
        long categoryId = (cJROrderedCartZnIff == null || (productDetail = cJROrderedCartZnIff.getProductDetail()) == null) ? -1L : productDetail.getCategoryId();
        if (AL02fFI.zDWsfFRp == categoryId || AL02fFI.ivfTYNl == categoryId || AL02fFI.osx7Pl0E == categoryId || GTMLoader.eszJ2B0a.fIz14cTt().contains(Long.valueOf(categoryId))) {
            return super.oZuW0(context);
        }
        if (W7Cnq5.MY3jR.EnumC1550MY3jR.MY_PAYMENTS == this.zYD7SXW6) {
            return ivfTYNl(context, cJROrderedCartZnIff != null ? cJROrderedCartZnIff.getMetaDataResponse() : null);
        }
        String strZlPyDfl = zlPyDfl(context);
        String strOZuW0 = super.oZuW0(context);
        return (StringsKt.equals(strZlPyDfl, cJROrderedCartZnIff != null ? cJROrderedCartZnIff.getTitle() : null, true) && !TextUtils.isEmpty(strOZuW0) && StringsKt.contains$default((CharSequence) strZlPyDfl, (CharSequence) strOZuW0, false, 2, (Object) null)) ? "" : super.oZuW0(context);
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public String owktvLvb(Context context, CJROrderedCart orderedItem) {
        Pair pairKOOHmYh;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K = eLbhX59K();
        Intrinsics.checkNotNull(cJROrderSummaryViewModelELbhX59K);
        CJROrderedCart cJROrderedCartZnIff = cJROrderSummaryViewModelELbhX59K.znIff();
        Intrinsics.checkNotNull(cJROrderedCartZnIff);
        CJROrderSummaryProductDetail productDetail = cJROrderedCartZnIff.getProductDetail();
        long categoryId = productDetail != null ? productDetail.getCategoryId() : -1L;
        if (AL02fFI.zDWsfFRp == categoryId || AL02fFI.ivfTYNl == categoryId || AL02fFI.osx7Pl0E == categoryId || GTMLoader.eszJ2B0a.fIz14cTt().contains(Long.valueOf(categoryId))) {
            CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K2 = eLbhX59K();
            if (TextUtils.isEmpty(String.valueOf((cJROrderSummaryViewModelELbhX59K2 == null || (pairKOOHmYh = cJROrderSummaryViewModelELbhX59K2.kOOHmYh(context, cJROrderedCartZnIff)) == null) ? null : (String) pairKOOHmYh.getFirst()))) {
                String string = context.getString(Gyx10a.bill_payment);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }
            String string2 = context.getString(Gyx10a.v8_os_meter_recharge);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        if (W7Cnq5.MY3jR.EnumC1550MY3jR.MY_PAYMENTS == this.zYD7SXW6) {
            String string3 = context.getString(Gyx10a.os_my_pay_cancel_postfix);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return string3;
        }
        p298jm.LNd998w lNd998wAXYSYCVY = aXYSYCVY();
        Intrinsics.checkNotNull(lNd998wAXYSYCVY, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.presenter.CJRFailedPendingTextSource");
        String strIvfTYNl = ((XbU7b) lNd998wAXYSYCVY).ivfTYNl();
        if (strIvfTYNl != null) {
            return strIvfTYNl;
        }
        String string4 = context.getString(Gyx10a.bill_payment);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        return string4;
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public String pIeOLUO0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i10 = Gyx10a.cancel_paytype;
        CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K = eLbhX59K();
        Intrinsics.checkNotNull(cJROrderSummaryViewModelELbhX59K);
        CJROrderedCart cJROrderedCartZnIff = cJROrderSummaryViewModelELbhX59K.znIff();
        Intrinsics.checkNotNull(cJROrderedCartZnIff);
        String string = context.getString(i10, owktvLvb(context, cJROrderedCartZnIff));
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
        CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K = eLbhX59K();
        Intrinsics.checkNotNull(cJROrderSummaryViewModelELbhX59K);
        CJROrderedCart cJROrderedCartZnIff = cJROrderSummaryViewModelELbhX59K.znIff();
        Intrinsics.checkNotNull(cJROrderedCartZnIff);
        CJROrderSummaryProductDetail productDetail2 = cJROrderedCartZnIff.getProductDetail();
        long categoryId = productDetail2 != null ? productDetail2.getCategoryId() : -1L;
        if (AL02fFI.zDWsfFRp == categoryId || AL02fFI.ivfTYNl == categoryId || AL02fFI.osx7Pl0E == categoryId || GTMLoader.eszJ2B0a.fIz14cTt().contains(Long.valueOf(categoryId))) {
            String strEszJ2B0a = W7Cnq5.eszJ2B0a.eszJ2B0a(attributes.getOperatorDisplayLabel());
            return strEszJ2B0a == null ? "" : strEszJ2B0a;
        }
        String rechargeNumberDisplayLabel = attributes.getRechargeNumberDisplayLabel();
        if (rechargeNumberDisplayLabel == null) {
            rechargeNumberDisplayLabel = "";
        }
        if (!TextUtils.isEmpty(rechargeNumberDisplayLabel)) {
            String strEszJ2B0a2 = W7Cnq5.eszJ2B0a.eszJ2B0a(attributes.getOperatorDisplayLabel());
            return strEszJ2B0a2 == null ? "" : strEszJ2B0a2;
        }
        String strEszJ2B0a3 = W7Cnq5.eszJ2B0a.eszJ2B0a(attributes.getOperatorDisplayLabel());
        if (strEszJ2B0a3 == null) {
            strEszJ2B0a3 = "";
        }
        String payTypeDisplayLabel = attributes.getPayTypeDisplayLabel();
        return strEszJ2B0a3 + " " + (payTypeDisplayLabel != null ? payTypeDisplayLabel : "");
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public String pwNLHN6(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (W7Cnq5.MY3jR.EnumC1550MY3jR.MY_PAYMENTS != this.zYD7SXW6) {
            return super.pwNLHN6(context);
        }
        p298jm.LNd998w lNd998wAXYSYCVY = aXYSYCVY();
        Intrinsics.checkNotNull(lNd998wAXYSYCVY, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.presenter.CJRFailedPendingTextSource");
        int i10 = Gyx10a.os_recharge_my_pay_order_status_success;
        String strIvfTYNl = ((XbU7b) lNd998wAXYSYCVY).ivfTYNl();
        if (strIvfTYNl == null) {
            strIvfTYNl = context.getString(Gyx10a.v8_os_bill_payment);
            Intrinsics.checkNotNullExpressionValue(strIvfTYNl, "getString(...)");
        }
        String string = context.getString(i10, strIvfTYNl);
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
        if (attributes == null) {
            return "";
        }
        CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K = eLbhX59K();
        Intrinsics.checkNotNull(cJROrderSummaryViewModelELbhX59K);
        CJROrderedCart cJROrderedCartZnIff = cJROrderSummaryViewModelELbhX59K.znIff();
        Intrinsics.checkNotNull(cJROrderedCartZnIff);
        CJROrderSummaryProductDetail productDetail2 = cJROrderedCartZnIff.getProductDetail();
        long categoryId = productDetail2 != null ? productDetail2.getCategoryId() : -1L;
        if (AL02fFI.zDWsfFRp == categoryId || AL02fFI.ivfTYNl == categoryId || AL02fFI.osx7Pl0E == categoryId || GTMLoader.eszJ2B0a.fIz14cTt().contains(Long.valueOf(categoryId))) {
            String strEszJ2B0a = W7Cnq5.eszJ2B0a.eszJ2B0a(attributes.getOperatorDisplayLabel());
            return strEszJ2B0a == null ? "" : strEszJ2B0a;
        }
        String strEszJ2B0a2 = W7Cnq5.eszJ2B0a.eszJ2B0a(attributes.getOperatorDisplayLabel());
        if (strEszJ2B0a2 == null) {
            strEszJ2B0a2 = "";
        }
        String payTypeDisplayLabel = attributes.getPayTypeDisplayLabel();
        return strEszJ2B0a2 + " " + (payTypeDisplayLabel != null ? payTypeDisplayLabel : "");
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public SpannableString sgXstV(Context context, boolean z10, CJROrderedCart rechargeItem, boolean z11) {
        String string;
        Pair pairKOOHmYh;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K = eLbhX59K();
        Intrinsics.checkNotNull(cJROrderSummaryViewModelELbhX59K);
        if (cJROrderSummaryViewModelELbhX59K.kHUok5hr().size() <= 1) {
            CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K2 = eLbhX59K();
            Intrinsics.checkNotNull(cJROrderSummaryViewModelELbhX59K2);
            CJROrderedCart cJROrderedCartZnIff = cJROrderSummaryViewModelELbhX59K2.znIff();
            Intrinsics.checkNotNull(cJROrderedCartZnIff);
            CJROrderSummaryProductDetail productDetail = cJROrderedCartZnIff.getProductDetail();
            long categoryId = productDetail != null ? productDetail.getCategoryId() : -1L;
            if (GTMLoader.eszJ2B0a.fIz14cTt().contains(Long.valueOf(categoryId))) {
                string = context.getString(Gyx10a.v8_os_lpg_payment);
            } else if (AL02fFI.zDWsfFRp == categoryId || AL02fFI.ivfTYNl == categoryId || AL02fFI.osx7Pl0E == categoryId) {
                CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K3 = eLbhX59K();
                string = !TextUtils.isEmpty(String.valueOf((cJROrderSummaryViewModelELbhX59K3 == null || (pairKOOHmYh = cJROrderSummaryViewModelELbhX59K3.kOOHmYh(context, cJROrderedCartZnIff)) == null) ? null : (String) pairKOOHmYh.getFirst())) ? context.getString(Gyx10a.recharge) : context.getString(Gyx10a.v8_os_bill_payment);
            } else {
                if (W7Cnq5.MY3jR.EnumC1550MY3jR.MY_PAYMENTS == this.zYD7SXW6) {
                    p298jm.LNd998w lNd998wAXYSYCVY = aXYSYCVY();
                    Intrinsics.checkNotNull(lNd998wAXYSYCVY, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.presenter.CJRFailedPendingTextSource");
                    int i10 = Gyx10a.os_recharge_my_pay_order_status_success;
                    String strIvfTYNl = ((XbU7b) lNd998wAXYSYCVY).ivfTYNl();
                    if (strIvfTYNl == null) {
                        strIvfTYNl = context.getString(Gyx10a.v8_os_bill_payment);
                        Intrinsics.checkNotNullExpressionValue(strIvfTYNl, "getString(...)");
                    }
                    String string2 = context.getString(i10, strIvfTYNl);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    String upperCase = string2.toUpperCase();
                    Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                    return new SpannableString(upperCase);
                }
                p298jm.LNd998w lNd998wAXYSYCVY2 = aXYSYCVY();
                Intrinsics.checkNotNull(lNd998wAXYSYCVY2, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.presenter.CJRFailedPendingTextSource");
                string = ((XbU7b) lNd998wAXYSYCVY2).ivfTYNl();
                if (string == null) {
                    string = context.getString(Gyx10a.v8_os_bill_payment);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                }
            }
            String strZPJpxWz = zPJpxWz(context, cJROrderedCartZnIff);
            String string3 = context.getString(Gyx10a.recharge_order_status_success, string);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            String upperCase2 = string3.toUpperCase();
            Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
            return new SpannableString(upperCase2 + " " + strZPJpxWz);
        }
        if (z11) {
            int i11 = Gyx10a.recharge_order_status_success;
            CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K4 = eLbhX59K();
            Intrinsics.checkNotNull(cJROrderSummaryViewModelELbhX59K4);
            String string4 = context.getString(i11, cJROrderSummaryViewModelELbhX59K4.n84TFkA9(context, rechargeItem));
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            String upperCase3 = string4.toUpperCase();
            Intrinsics.checkNotNullExpressionValue(upperCase3, "toUpperCase(...)");
            return new SpannableString(upperCase3);
        }
        String strOqgjooY = oqgjooY(context);
        p298jm.LNd998w lNd998wAXYSYCVY3 = aXYSYCVY();
        Intrinsics.checkNotNull(lNd998wAXYSYCVY3, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.presenter.CJRFailedPendingTextSource");
        String strIvfTYNl2 = ((XbU7b) lNd998wAXYSYCVY3).ivfTYNl();
        if (strIvfTYNl2 == null) {
            strIvfTYNl2 = context.getString(Gyx10a.v8_os_bill_payment);
            Intrinsics.checkNotNullExpressionValue(strIvfTYNl2, "getString(...)");
        }
        CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K5 = eLbhX59K();
        Intrinsics.checkNotNull(cJROrderSummaryViewModelELbhX59K5);
        if (cJROrderSummaryViewModelELbhX59K5.znIff() != null) {
            CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K6 = eLbhX59K();
            Intrinsics.checkNotNull(cJROrderSummaryViewModelELbhX59K6);
            CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K7 = eLbhX59K();
            Intrinsics.checkNotNull(cJROrderSummaryViewModelELbhX59K7);
            CJROrderedCart cJROrderedCartZnIff2 = cJROrderSummaryViewModelELbhX59K7.znIff();
            Intrinsics.checkNotNull(cJROrderedCartZnIff2);
            if (cJROrderSummaryViewModelELbhX59K6.bYzRfh(cJROrderedCartZnIff2)) {
                String string5 = context.getString(Gyx10a.v8_os_header_title_Canceled_1, strIvfTYNl2);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                String upperCase4 = string5.toUpperCase();
                Intrinsics.checkNotNullExpressionValue(upperCase4, "toUpperCase(...)");
                return new SpannableString(upperCase4);
            }
        }
        CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K8 = eLbhX59K();
        Intrinsics.checkNotNull(cJROrderSummaryViewModelELbhX59K8);
        if (cJROrderSummaryViewModelELbhX59K8.getAllSuccess()) {
            String string6 = context.getString(Gyx10a.recharge_order_status_success, strIvfTYNl2);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            String upperCase5 = string6.toUpperCase();
            Intrinsics.checkNotNullExpressionValue(upperCase5, "toUpperCase(...)");
            return new SpannableString(upperCase5 + " " + strOqgjooY);
        }
        String string7 = context.getString(Gyx10a.v8_os_order_journey_payment_received_title);
        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
        String upperCase6 = string7.toUpperCase();
        Intrinsics.checkNotNullExpressionValue(upperCase6, "toUpperCase(...)");
        return new SpannableString(upperCase6 + " " + strOqgjooY);
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public String sxIF4R1(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return zlPyDfl(context);
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public ArrayList uTIfLNK0(Context context) {
        List<CJROrderedCart> listKHUok5hr;
        List listKHUok5hr2;
        Intrinsics.checkNotNullParameter(context, "context");
        CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K = eLbhX59K();
        ArrayList arrayList = null;
        if (cJROrderSummaryViewModelELbhX59K == null || (listKHUok5hr2 = cJROrderSummaryViewModelELbhX59K.kHUok5hr()) == null || listKHUok5hr2.size() != 1) {
            CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K2 = eLbhX59K();
            if (cJROrderSummaryViewModelELbhX59K2 != null && (listKHUok5hr = cJROrderSummaryViewModelELbhX59K2.kHUok5hr()) != null) {
                for (CJROrderedCart cJROrderedCart : listKHUok5hr) {
                    if (Intrinsics.areEqual(cJROrderedCart.getItemStatus(), "7")) {
                        Pair pairKOOHmYh = kOOHmYh(context, cJROrderedCart);
                        if (!TextUtils.isEmpty((CharSequence) pairKOOHmYh.getFirst())) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                            }
                            if (TextUtils.isEmpty((CharSequence) pairKOOHmYh.getSecond())) {
                                Object first = pairKOOHmYh.getFirst();
                                int i10 = Gyx10a.v8_os_purchased_recharge_code;
                                CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K3 = eLbhX59K();
                                Intrinsics.checkNotNull(cJROrderSummaryViewModelELbhX59K3);
                                String string = context.getString(i10, cJROrderSummaryViewModelELbhX59K3.n84TFkA9(context, cJROrderedCart));
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                pairKOOHmYh = pairKOOHmYh.copy(first, string);
                            }
                            arrayList.add(pairKOOHmYh);
                        }
                    }
                }
            }
        } else {
            CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K4 = eLbhX59K();
            CJROrderedCart cJROrderedCartZnIff = cJROrderSummaryViewModelELbhX59K4 != null ? cJROrderSummaryViewModelELbhX59K4.znIff() : null;
            Intrinsics.checkNotNull(cJROrderedCartZnIff);
            Pair pairKOOHmYh2 = kOOHmYh(context, cJROrderedCartZnIff);
            if (!TextUtils.isEmpty((CharSequence) pairKOOHmYh2.getFirst())) {
                ArrayList arrayList2 = new ArrayList();
                if (TextUtils.isEmpty((CharSequence) pairKOOHmYh2.getSecond())) {
                    Object first2 = pairKOOHmYh2.getFirst();
                    String string2 = context.getString(Gyx10a.v8_os_meter_recharge_code);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    pairKOOHmYh2 = pairKOOHmYh2.copy(first2, string2);
                }
                arrayList2.add(pairKOOHmYh2);
                return arrayList2;
            }
        }
        return arrayList;
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public String xAepMXB(Context context, CJROrderedCart rechargeItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        return W7Cnq5.MY3jR.EnumC1550MY3jR.MY_PAYMENTS == this.zYD7SXW6 ? oZuW0(context) : super.xAepMXB(context, rechargeItem);
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public String yxejkub(CJROrderedCart orderedItem) {
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K = eLbhX59K();
        String str = null;
        CJROrderedCart cJROrderedCartZnIff = cJROrderSummaryViewModelELbhX59K != null ? cJROrderSummaryViewModelELbhX59K.znIff() : null;
        if (W7Cnq5.MY3jR.EnumC1550MY3jR.MY_PAYMENTS != this.zYD7SXW6) {
            return super.yxejkub(orderedItem);
        }
        Object metaDataResponse = cJROrderedCartZnIff != null ? cJROrderedCartZnIff.getMetaDataResponse() : null;
        Map map = metaDataResponse instanceof Map ? (Map) metaDataResponse : null;
        if (map != null) {
            try {
                String str2 = (String) map.get(W7Cnq5.eszJ2B0a.rjljd6i());
                str = str2 == null ? "" : str2;
            } catch (Exception e10) {
                AAnYcst aAnYcst = AAnYcst.eszJ2B0a;
                String message = e10.getMessage();
                if (message == null) {
                    message = "";
                }
                aAnYcst.dUI84("MyPayment: user-name not received: " + message);
            }
        }
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        Intrinsics.checkNotNull(str);
        return str;
    }

    public final String zDWsfFRp(String date) {
        Intrinsics.checkNotNullParameter(date, "date");
        String strELbhX59K = Qq2TyU2J.eLbhX59K(date, "dd.MM.yyyy");
        return strELbhX59K == null ? "" : strELbhX59K;
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public String zlPyDfl(Context context) {
        CJROrderSummaryProductDetail productDetail;
        CJRAttributes attributes;
        CJROrderedCart cJROrderedCartZnIff;
        String title;
        CJROrderSummaryProductDetail productDetail2;
        CJRAttributes attributes2;
        CJROrderSummaryProductDetail productDetail3;
        Intrinsics.checkNotNullParameter(context, "context");
        p298jm.LNd998w lNd998wAXYSYCVY = aXYSYCVY();
        Intrinsics.checkNotNull(lNd998wAXYSYCVY, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.presenter.CJRFailedPendingTextSource");
        XbU7b xbU7b = (XbU7b) lNd998wAXYSYCVY;
        CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K = eLbhX59K();
        String rechargeNumberDisplayLabel = null;
        CJROrderedCart cJROrderedCartZnIff2 = cJROrderSummaryViewModelELbhX59K != null ? cJROrderSummaryViewModelELbhX59K.znIff() : null;
        String strELbhX59K = xbU7b.eLbhX59K();
        if (strELbhX59K == null) {
            strELbhX59K = "";
        }
        long categoryId = (cJROrderedCartZnIff2 == null || (productDetail3 = cJROrderedCartZnIff2.getProductDetail()) == null) ? -1L : productDetail3.getCategoryId();
        if (AL02fFI.osx7Pl0E == categoryId) {
            if (cJROrderedCartZnIff2 != null && (productDetail2 = cJROrderedCartZnIff2.getProductDetail()) != null && (attributes2 = productDetail2.getAttributes()) != null) {
                rechargeNumberDisplayLabel = attributes2.getRechargeNumberDisplayLabel();
            }
            if (TextUtils.isEmpty(rechargeNumberDisplayLabel)) {
                String string = context.getString(Gyx10a.v8_os_water_k_no, strELbhX59K);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }
        } else if (AL02fFI.zDWsfFRp == categoryId || AL02fFI.ivfTYNl == categoryId || GTMLoader.eszJ2B0a.fIz14cTt().contains(Long.valueOf(categoryId))) {
            if (cJROrderedCartZnIff2 != null && (productDetail = cJROrderedCartZnIff2.getProductDetail()) != null && (attributes = productDetail.getAttributes()) != null) {
                rechargeNumberDisplayLabel = attributes.getRechargeNumberDisplayLabel();
            }
            if (TextUtils.isEmpty(rechargeNumberDisplayLabel)) {
                String string2 = context.getString(Gyx10a.v8_os_elec_ca_no, strELbhX59K);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                return string2;
            }
        } else if (W7Cnq5.MY3jR.EnumC1550MY3jR.MY_PAYMENTS == this.zYD7SXW6) {
            Object metaDataResponse = cJROrderedCartZnIff2 != null ? cJROrderedCartZnIff2.getMetaDataResponse() : null;
            Map map = metaDataResponse instanceof Map ? (Map) metaDataResponse : null;
            if (map != null) {
                try {
                    String str = (String) map.get(W7Cnq5.eszJ2B0a.rjljd6i());
                    rechargeNumberDisplayLabel = str == null ? "" : str;
                } catch (Exception e10) {
                    AAnYcst aAnYcst = AAnYcst.eszJ2B0a;
                    String message = e10.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    aAnYcst.dUI84("MyPayment: user-name not received: " + message);
                }
            }
            if (TextUtils.isEmpty(rechargeNumberDisplayLabel)) {
                return "";
            }
            String string3 = context.getString(Gyx10a.os_recharge_number_title_my_pay, rechargeNumberDisplayLabel);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return string3;
        }
        if (!TextUtils.isEmpty(strELbhX59K)) {
            return strELbhX59K;
        }
        CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K2 = eLbhX59K();
        return (cJROrderSummaryViewModelELbhX59K2 == null || (cJROrderedCartZnIff = cJROrderSummaryViewModelELbhX59K2.znIff()) == null || (title = cJROrderedCartZnIff.getTitle()) == null) ? "" : title;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LNd998w(p298jm.LNd998w textRepository, Bv3FS gtmEventListener, W7Cnq5.MY3jR.EnumC1550MY3jR enumC1550MY3jR) {
        super(textRepository, gtmEventListener);
        Intrinsics.checkNotNullParameter(textRepository, "textRepository");
        Intrinsics.checkNotNullParameter(gtmEventListener, "gtmEventListener");
        this.zYD7SXW6 = enumC1550MY3jR;
    }
}
