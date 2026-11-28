package p329km;

import android.content.Context;
import android.graphics.Typeface;
import android.text.SpannableString;
import android.text.TextUtils;
import com.google.firebase.remoteconfig.ktx.rt.DxFIWmn;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.utility.CustomTypefaceSpan;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import fc6oya3h.RFQ3AA8;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.CJRRechargeCart;
import net.one97.paytm.common.entity.recharge.CJRAttributes;
import net.one97.paytm.common.entity.recharge.v2.CJRProductAttributes;
import net.one97.paytm.common.entity.shopping.CJRCart;
import net.one97.paytm.common.entity.shopping.CJRCartProduct;
import net.one97.paytm.common.entity.shopping.CJRCategoryMap;
import net.one97.paytm.common.entity.shopping.CJRFullFillmentObject;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryPayment;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryRefundToBank;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.common.entity.shopping.CJROrderedCartInfoObj;
import net.one97.paytm.common.entity.shopping.CJRRefund;
import net.one97.paytm.common.entity.shopping.CJRTransactionDetails;
import net.one97.paytm.recharge.Gyx10a;
import net.one97.paytm.recharge.HicDZW;
import net.one97.paytm.recharge.JQAVH;
import net.one97.paytm.recharge.common.utils.AL02fFI;
import net.one97.paytm.recharge.common.utils.Qq2TyU2J;
import net.one97.paytm.recharge.di.helper.CJRRechargeUtilities;
import net.one97.paytm.recharge.di.helper.GTMLoader;
import net.one97.paytm.recharge.model.CJRContributionData;
import net.one97.paytm.recharge.model.CJROSActionItemV2;
import net.one97.paytm.recharge.model.CJROSActionResponseV2;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import net.one97.storefront.utils.SFConstants;
import org.json.JSONException;
import org.json.JSONObject;
import p298jm.LNd998w;
import p360lm.W7Cnq5;
import p497q7.SFMiYa;
import wodoxfe.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class XbU7b implements LNd998w {
    public Object dNE3s;
    public String fdmP9GD;
    public CJROrderSummary gmzPK;
    public CJROrderSummaryViewModel njNibPNp;
    public String pz7TsV;
    public CJRRechargeCart vo5p9AUA;
    public String vskcqLTQ;
    public String xINpNt2d;
    public String zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements Ta.LNd998w {
        public static final AAnYcst njNibPNp = new AAnYcst();

        @Override // Ta.LNd998w
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable it2) {
            Intrinsics.checkNotNullParameter(it2, "it");
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR implements Ta.LNd998w {
        public MY3jR() {
        }

        @Override // Ta.LNd998w
        /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
        public final void accept(CJROrderSummary cJROrderSummary) {
            XbU7b.this.rtsRj(cJROrderSummary);
        }
    }

    @Override // p298jm.LNd998w
    public String aB0u11(Context context) {
        String brandName;
        ArrayList<CJROrderedCart> orderedCartList;
        CJROrderedCart cJROrderedCart;
        CJROrderSummaryProductDetail productDetail;
        Intrinsics.checkNotNullParameter(context, "context");
        int i10 = Gyx10a.vertical_declined_by_brand;
        String str = this.pz7TsV;
        String str2 = this.zYD7SXW6;
        if (str2 == null || str2.length() == 0) {
            CJROrderSummary cJROrderSummary = this.gmzPK;
            brandName = (cJROrderSummary == null || (orderedCartList = cJROrderSummary.getOrderedCartList()) == null || (cJROrderedCart = orderedCartList.get(0)) == null || (productDetail = cJROrderedCart.getProductDetail()) == null) ? null : productDetail.getBrandName();
        } else {
            brandName = this.zYD7SXW6;
        }
        String string = context.getString(i10, str, brandName);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p298jm.LNd998w
    public String aNB31q(Context context, CJROrderedCart rechargeItem) {
        String fulfillmentResponse;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        try {
            CJRFullFillmentObject fullFillmentOject = rechargeItem.getFullFillmentOject();
            if (fullFillmentOject == null || (fulfillmentResponse = fullFillmentOject.getFulfillmentResponse()) == null) {
                fulfillmentResponse = "";
            }
            String strELbhX59K = Qq2TyU2J.eLbhX59K(new JSONObject(fulfillmentResponse).optString("in_updation_time", "0"), "hh:mm a, dd MMM yyyy");
            Intrinsics.checkNotNullExpressionValue(strELbhX59K, "getFormattedOrderDate(...)");
            return StringsKt.replace$default(StringsKt.replace$default(strELbhX59K, "PM", "pm", false, 4, (Object) null), "AM", "am", false, 4, (Object) null);
        } catch (Exception unused) {
            return "";
        }
    }

    public final Object aXYSYCVY() {
        return this.dNE3s;
    }

    @Override // p298jm.LNd998w
    public String akPTh9t(Context context, CJROrderedCart orderedItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        String strOwktvLvb = owktvLvb(context, orderedItem);
        if (TextUtils.isEmpty(strOwktvLvb)) {
            String string = context.getString(Gyx10a.please_note);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        String string2 = context.getString(Gyx10a.v8_os_cancel_bottom_sheet_title, strOwktvLvb);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }

    @Override // p298jm.LNd998w
    public SpannableString asrpyB(Context context, CJROrderedCart rechargeItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        CJROrderSummaryViewModel cJROrderSummaryViewModel = this.njNibPNp;
        Intrinsics.checkNotNull(cJROrderSummaryViewModel);
        return cJROrderSummaryViewModel.kHUok5hr().size() == 1 ? new SpannableString(zPJpxWz(context, rechargeItem)) : new SpannableString(oqgjooY(context));
    }

    @Override // p298jm.LNd998w
    public String ax4dV(CJROSActionResponseV2 cJROSActionResponseV2) {
        String message;
        return (cJROSActionResponseV2 == null || (message = cJROSActionResponseV2.getMessage()) == null) ? "" : message;
    }

    @Override // p298jm.LNd998w
    public String bJd1xA(Context context, CJROrderedCart rechargeItem, CJROSActionResponseV2 cJROSActionResponseV2) {
        CJROSActionResponseV2 itemLevelActions;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        String message = (cJROSActionResponseV2 == null || (itemLevelActions = cJROSActionResponseV2.getItemLevelActions()) == null) ? null : itemLevelActions.getMessage();
        if (!TextUtils.isEmpty(message)) {
            Intrinsics.checkNotNull(message);
            return message;
        }
        String statusText = rechargeItem.getStatusText();
        Intrinsics.checkNotNullExpressionValue(statusText, "getStatusText(...)");
        return statusText;
    }

    @Override // p298jm.LNd998w
    public boolean bsO5Vo(CJROrderedCart cjrOrderedCart) {
        CJROrderSummary cJROrderSummary;
        Intrinsics.checkNotNullParameter(cjrOrderedCart, "cjrOrderedCart");
        CJROrderSummary cJROrderSummary2 = this.gmzPK;
        return (cJROrderSummary2 != null && cJROrderSummary2.getOrderStatus() == 4) || ((cJROrderSummary = this.gmzPK) != null && cJROrderSummary.getOrderStatus() == 8) || StringsKt.equals("6", cjrOrderedCart.getItemStatus(), true) || StringsKt.equals("34", cjrOrderedCart.getItemStatus(), true);
    }

    @Override // p298jm.LNd998w
    public String c1pvtY(Context context) {
        ArrayList arrayList;
        ArrayList<CJROrderSummaryPayment> paymentInfo;
        Intrinsics.checkNotNullParameter(context, "context");
        CJROrderSummary cJROrderSummary = this.gmzPK;
        if (cJROrderSummary == null || (paymentInfo = cJROrderSummary.getPaymentInfo()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (Object obj : paymentInfo) {
                CJROrderSummaryPayment cJROrderSummaryPayment = (CJROrderSummaryPayment) obj;
                if (!TextUtils.isEmpty(cJROrderSummaryPayment.getPaymentMethod()) && !TextUtils.isEmpty(cJROrderSummaryPayment.getPaymentBank())) {
                    arrayList.add(obj);
                }
            }
        }
        if (arrayList != null && arrayList.size() == 1) {
            String paymentBank = ((CJROrderSummaryPayment) arrayList.get(0)).getPaymentBank();
            String string = paymentBank != null ? StringsKt.trim((CharSequence) paymentBank).toString() : null;
            String string2 = context.getString(Gyx10a.v8_os_bank);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            if (!TextUtils.isEmpty(string)) {
                Intrinsics.checkNotNull(string);
                if (!StringsKt.endsWith(string, string2, true)) {
                    string = string + " " + string2;
                }
                String string3 = context.getString(Gyx10a.v8_os_order_journey_payment_confirmation_by_title, string);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                return string3;
            }
        }
        String string4 = context.getString(Gyx10a.v8_os_order_journey_payment_confirmation_only_title);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        return string4;
    }

    @Override // p298jm.LNd998w
    public void ceTXybVl(CJROrderSummaryViewModel viewModel) {
        String operatorDisplayLabel;
        String paytTypeDisplayLabel;
        String serviceDisplayLabel;
        CJRCart cart;
        ArrayList<CJRCartProduct> cartItems;
        CJRCartProduct cJRCartProduct;
        CJRCart cart2;
        ArrayList<CJRCartProduct> cartItems2;
        CJRCartProduct cJRCartProduct2;
        Map<String, String> configurationList;
        String str;
        CJRCart cart3;
        ArrayList<CJRCartProduct> cartItems3;
        CJRCartProduct cJRCartProduct3;
        CJRProductAttributes cJRProductAttributes;
        CJRCart cart4;
        ArrayList<CJRCartProduct> cartItems4;
        CJRCartProduct cJRCartProduct4;
        CJRProductAttributes cJRProductAttributes2;
        CJRCart cart5;
        ArrayList<CJRCartProduct> cartItems5;
        CJRCartProduct cJRCartProduct5;
        CJRProductAttributes cJRProductAttributes3;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.njNibPNp = viewModel;
        CJRRechargeCart rechargeCart = viewModel.getRechargeCart();
        this.vo5p9AUA = rechargeCart;
        if (rechargeCart != null) {
            String str2 = "";
            if (rechargeCart == null || (cart5 = rechargeCart.getCart()) == null || (cartItems5 = cart5.getCartItems()) == null || (cJRCartProduct5 = cartItems5.get(0)) == null || (cJRProductAttributes3 = cJRCartProduct5.getmProductAttrubutes()) == null || (operatorDisplayLabel = cJRProductAttributes3.getOperatorDisplayLabel()) == null) {
                operatorDisplayLabel = "";
            }
            this.zYD7SXW6 = operatorDisplayLabel;
            CJRRechargeCart cJRRechargeCart = this.vo5p9AUA;
            if (cJRRechargeCart == null || (cart4 = cJRRechargeCart.getCart()) == null || (cartItems4 = cart4.getCartItems()) == null || (cJRCartProduct4 = cartItems4.get(0)) == null || (cJRProductAttributes2 = cJRCartProduct4.getmProductAttrubutes()) == null || (paytTypeDisplayLabel = cJRProductAttributes2.getPaytTypeDisplayLabel()) == null) {
                paytTypeDisplayLabel = "";
            }
            this.xINpNt2d = paytTypeDisplayLabel;
            CJRRechargeCart cJRRechargeCart2 = this.vo5p9AUA;
            if (cJRRechargeCart2 == null || (cart3 = cJRRechargeCart2.getCart()) == null || (cartItems3 = cart3.getCartItems()) == null || (cJRCartProduct3 = cartItems3.get(0)) == null || (cJRProductAttributes = cJRCartProduct3.getmProductAttrubutes()) == null || (serviceDisplayLabel = cJRProductAttributes.getServiceDisplayLabel()) == null) {
                serviceDisplayLabel = "";
            }
            this.fdmP9GD = serviceDisplayLabel;
            String strYRhi0ouT = GTMLoader.eszJ2B0a.yRhi0ouT(String.valueOf(viewModel.getMOrderCategoryId()));
            CJRRechargeCart cJRRechargeCart3 = this.vo5p9AUA;
            if (cJRRechargeCart3 != null && (cart2 = cJRRechargeCart3.getCart()) != null && (cartItems2 = cart2.getCartItems()) != null && (cJRCartProduct2 = cartItems2.get(0)) != null && (configurationList = cJRCartProduct2.getConfigurationList()) != null && (str = configurationList.get(strYRhi0ouT)) != null) {
                str2 = str;
            }
            this.vskcqLTQ = str2;
            CJRRechargeCart cJRRechargeCart4 = this.vo5p9AUA;
            this.dNE3s = (cJRRechargeCart4 == null || (cart = cJRRechargeCart4.getCart()) == null || (cartItems = cart.getCartItems()) == null || (cJRCartProduct = cartItems.get(0)) == null) ? null : cJRCartProduct.getMetaDataResponse();
            this.pz7TsV = W7Cnq5.eszJ2B0a.eszJ2B0a(this.xINpNt2d);
        }
        viewModel.getOrderSummaryResObservable().jAM6dcNA(new MY3jR(), AAnYcst.njNibPNp, new Ta.MY3jR() { // from class: km.N1vNRFSd
            @Override // Ta.MY3jR
            public final void run() {
                XbU7b.mK94T();
            }
        });
    }

    @Override // p298jm.LNd998w
    public SpannableString d3penA(Context context, CJROSActionResponseV2 cJROSActionResponseV2) {
        String message;
        Intrinsics.checkNotNullParameter(context, "context");
        W7Cnq5.MY3jR mY3jR = W7Cnq5.eszJ2B0a;
        if (cJROSActionResponseV2 == null || (message = cJROSActionResponseV2.getMessage()) == null) {
            message = "";
        }
        return mY3jR.uTIfLNK0(message, "");
    }

    @Override // p298jm.LNd998w
    public String dSqtT(Context context, List tickets) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tickets, "tickets");
        return "";
    }

    @Override // p298jm.LNd998w
    public String dUI84(Context context, CJRContributionData contributionData, CJROrderedCart rechargeItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contributionData, "contributionData");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        p481pm.AAnYcst aAnYcst = p481pm.AAnYcst.eszJ2B0a;
        CJROrderSummaryProductDetail productDetail = rechargeItem.getProductDetail();
        String strOsx7Pl0E = aAnYcst.osx7Pl0E(contributionData.getTotalContributedAmount(productDetail != null ? Long.valueOf(productDetail.getId()).toString() : null));
        if (TextUtils.isEmpty(strOsx7Pl0E)) {
            return null;
        }
        return context.getString(Gyx10a.price_container_re_v8, strOsx7Pl0E);
    }

    @Override // p298jm.LNd998w
    public List dhljW(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String[] stringArray = context.getResources().getStringArray(HicDZW.recharge_summary_imps_cancel_messages);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        return ArraysKt.toList(stringArray);
    }

    @Override // p298jm.LNd998w
    public String e13FQ6(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(Gyx10a.v8_os_header_title_failed_1, this.pz7TsV);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p298jm.LNd998w
    public String eImdmIyv(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(Gyx10a.v8_os_header_title_failed_1, this.xINpNt2d);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String upperCase = string.toUpperCase();
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    public final String eLbhX59K() {
        return this.zYD7SXW6;
    }

    @Override // p298jm.LNd998w
    public String eTQUrp(Context context) {
        String finalPrice;
        CJRCart cart;
        Intrinsics.checkNotNullParameter(context, "context");
        String strQ1ORKN = q1ORKN(context);
        int i10 = Gyx10a.v8_os_pre_processing_payment_processing_description_v3;
        CJRRechargeCart cJRRechargeCart = this.vo5p9AUA;
        if (cJRRechargeCart == null || (cart = cJRRechargeCart.getCart()) == null || (finalPrice = cart.getFinalPrice()) == null) {
            finalPrice = "";
        }
        String string = context.getString(i10, AL02fFI.c1pvtY(finalPrice, true), strQ1ORKN);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p298jm.LNd998w
    public String egsKh(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(Gyx10a.v8_os_pre_processing_title_text_trimmed, this.pz7TsV);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p298jm.LNd998w
    public String elpzZmY(Context context) {
        ArrayList arrayList;
        ArrayList<CJROrderSummaryPayment> paymentInfo;
        Intrinsics.checkNotNullParameter(context, "context");
        CJROrderSummary cJROrderSummary = this.gmzPK;
        if (cJROrderSummary == null || (paymentInfo = cJROrderSummary.getPaymentInfo()) == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (Object obj : paymentInfo) {
                CJROrderSummaryPayment cJROrderSummaryPayment = (CJROrderSummaryPayment) obj;
                if (!TextUtils.isEmpty(cJROrderSummaryPayment.getPaymentMethod()) && !TextUtils.isEmpty(cJROrderSummaryPayment.getPaymentBank())) {
                    arrayList.add(obj);
                }
            }
        }
        if (arrayList != null && arrayList.size() == 1) {
            String paymentBank = ((CJROrderSummaryPayment) arrayList.get(0)).getPaymentBank();
            String string = paymentBank != null ? StringsKt.trim((CharSequence) paymentBank).toString() : null;
            String string2 = context.getString(Gyx10a.v8_os_bank);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            if (!TextUtils.isEmpty(string)) {
                Intrinsics.checkNotNull(string);
                if (!StringsKt.endsWith(string, string2, true)) {
                    string = StringsKt.equals("WALLET", string, true) ? context.getString(Gyx10a.paytm_wallet) : string + " " + string2;
                }
                String string3 = context.getString(Gyx10a.v8_os_order_journey_payment_declined_by_title, string);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                return string3;
            }
        }
        String string4 = context.getString(Gyx10a.v8_os_order_journey_payment_declined_only_title);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        return string4;
    }

    @Override // p298jm.LNd998w
    public SpannableString f4bPf(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new SpannableString(context.getString(Gyx10a.v8_os_order_journey_payment_received_title));
    }

    @Override // p298jm.LNd998w
    public String fIz14cTt() {
        String paymentText;
        CJROrderSummary cJROrderSummary = this.gmzPK;
        return (cJROrderSummary == null || (paymentText = cJROrderSummary.getPaymentText()) == null) ? "" : paymentText;
    }

    @Override // p298jm.LNd998w
    public String fk0tr(Context context, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (z10) {
            String string = context.getString(Gyx10a.v8_os_header_title_refund_initiate);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        String string2 = context.getString(Gyx10a.v8_os_header_title_refund_processing);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }

    @Override // p298jm.LNd998w
    public String gA0EO(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String str = this.pz7TsV;
        String string = context.getString(Gyx10a.recharge_order_summary_pending_backup_message, str, str, this.zYD7SXW6);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p298jm.LNd998w
    public String gGesuy64(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(Gyx10a.v8_os_pre_processing_operator_processing_title, this.pz7TsV);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p298jm.LNd998w
    public int gOqrBax(Context context, CJROrderedCart rechargeItem, boolean z10) {
        CJROrderSummaryViewModel cJROrderSummaryViewModel;
        List listKHUok5hr;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        CJROrderSummaryViewModel cJROrderSummaryViewModel2 = this.njNibPNp;
        if (cJROrderSummaryViewModel2 != null && cJROrderSummaryViewModel2.eGN7m5()) {
            return RFQ3AA8.eLbhX59K(context, JQAVH.recharge_order_pending);
        }
        CJROrderSummaryViewModel cJROrderSummaryViewModel3 = this.njNibPNp;
        if ((cJROrderSummaryViewModel3 != null && cJROrderSummaryViewModel3.getAllSuccess()) || (((cJROrderSummaryViewModel = this.njNibPNp) != null && cJROrderSummaryViewModel.kwniG()) || (z10 && Intrinsics.areEqual(rechargeItem.getItemStatus(), "7")))) {
            return RFQ3AA8.eLbhX59K(context, JQAVH.recharge_order_success);
        }
        CJROrderSummaryViewModel cJROrderSummaryViewModel4 = this.njNibPNp;
        Object obj = null;
        if (cJROrderSummaryViewModel4 != null && (listKHUok5hr = cJROrderSummaryViewModel4.kHUok5hr()) != null) {
            for (Object obj2 : listKHUok5hr) {
                CJROrderedCart cJROrderedCart = (CJROrderedCart) obj2;
                if (!Intrinsics.areEqual(cJROrderedCart.getItemStatus(), "7") && !bYzRfh(cJROrderedCart)) {
                    obj = obj2;
                    break;
                }
            }
            obj = (CJROrderedCart) obj;
        }
        return obj != null ? RFQ3AA8.eLbhX59K(context, JQAVH.recharge_order_failed) : RFQ3AA8.eLbhX59K(context, JQAVH.recharge_order_cancelled);
    }

    @Override // p298jm.LNd998w
    public SpannableString gbFHS2(Context context, CJRTransactionDetails transactionDetail) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(transactionDetail, "transactionDetail");
        try {
            strValueOf = AL02fFI.c1pvtY(String.valueOf(transactionDetail.getAmount()), true);
        } catch (Exception unused) {
            strValueOf = String.valueOf(transactionDetail.getAmount());
        }
        String str = "₹" + strValueOf;
        SpannableString spannableString = new SpannableString(context.getString(Gyx10a.v8_os_header_title_refund_amount, str, rxiMtKDl(context, transactionDetail)));
        spannableString.setSpan(new CustomTypefaceSpan("", Typeface.create("sans-serif-medium", 0)), 0, str.length(), 34);
        return spannableString;
    }

    @Override // p298jm.LNd998w
    public SpannableString h50zL1N(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        CJROrderSummaryViewModel cJROrderSummaryViewModel = this.njNibPNp;
        Intrinsics.checkNotNull(cJROrderSummaryViewModel);
        if (cJROrderSummaryViewModel.kHUok5hr().size() > 1) {
            CJROrderSummaryViewModel cJROrderSummaryViewModel2 = this.njNibPNp;
            Intrinsics.checkNotNull(cJROrderSummaryViewModel2);
            if (!cJROrderSummaryViewModel2.getAllSuccess()) {
                return new SpannableString(context.getString(Gyx10a.v8_os_order_journey_payment_received_title));
            }
        }
        return new SpannableString(context.getString(Gyx10a.v8_os_pre_processing_operator_received_title, this.pz7TsV));
    }

    @Override // p298jm.LNd998w
    public String hFmLjv(Context context) {
        String createdAt;
        Intrinsics.checkNotNullParameter(context, "context");
        CJROrderSummary cJROrderSummary = this.gmzPK;
        if (cJROrderSummary == null || (createdAt = cJROrderSummary.getCreatedAt()) == null) {
            createdAt = "";
        }
        String strELbhX59K = Qq2TyU2J.eLbhX59K(createdAt, "hh:mm a, dd MMM yyyy");
        return strELbhX59K == null ? "" : strELbhX59K;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003c  */
    @Override // p298jm.LNd998w
    public StringBuilder hOK23P5(Context context) {
        String lowerCase;
        ArrayList<CJROrderedCart> orderedCartList;
        CJROrderedCart cJROrderedCart;
        String string;
        ArrayList<CJROrderedCart> orderedCartList2;
        CJROrderedCart cJROrderedCart2;
        CJROrderSummaryProductDetail productDetail;
        CJRAttributes attributes;
        String paytype;
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb2 = new StringBuilder();
        CJROrderSummary cJROrderSummary = this.gmzPK;
        String str = "";
        if (cJROrderSummary == null || (orderedCartList2 = cJROrderSummary.getOrderedCartList()) == null || (cJROrderedCart2 = orderedCartList2.get(0)) == null || (productDetail = cJROrderedCart2.getProductDetail()) == null || (attributes = productDetail.getAttributes()) == null || (paytype = attributes.getPaytype()) == null) {
            lowerCase = "";
        } else {
            lowerCase = paytype.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase == null) {
                lowerCase = "";
            }
        }
        if (Intrinsics.areEqual(lowerCase, "prepaid")) {
            sb2.append(context.getString(Gyx10a.recharge));
            sb2.append(" ");
        } else if (Intrinsics.areEqual(lowerCase, "postpaid")) {
            sb2.append(context.getString(Gyx10a.bill));
            sb2.append(" ");
        }
        sb2.append(context.getString(Gyx10a.amount_re));
        sb2.append(" - ₹");
        CJROrderSummary cJROrderSummary2 = this.gmzPK;
        if (cJROrderSummary2 != null && (orderedCartList = cJROrderSummary2.getOrderedCartList()) != null && (cJROrderedCart = orderedCartList.get(0)) != null && (string = Double.valueOf(cJROrderedCart.getSubTotal()).toString()) != null) {
            str = string;
        }
        sb2.append(AL02fFI.c1pvtY(str, true));
        return sb2;
    }

    @Override // p298jm.LNd998w
    public String htsFy(Context context) {
        String finalPrice;
        CJRCart cart;
        Intrinsics.checkNotNullParameter(context, "context");
        String strQ1ORKN = q1ORKN(context);
        int i10 = Gyx10a.v8_os_pre_processing_payment_received_description_v3;
        CJRRechargeCart cJRRechargeCart = this.vo5p9AUA;
        if (cJRRechargeCart == null || (cart = cJRRechargeCart.getCart()) == null || (finalPrice = cart.getFinalPrice()) == null) {
            finalPrice = "";
        }
        String string = context.getString(i10, AL02fFI.c1pvtY(finalPrice, true), strQ1ORKN);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p298jm.LNd998w
    public String hykDcAq() {
        String paymentSummary;
        CJROrderSummary cJROrderSummary = this.gmzPK;
        return (cJROrderSummary == null || (paymentSummary = cJROrderSummary.getPaymentSummary()) == null) ? "" : paymentSummary;
    }

    @Override // p298jm.LNd998w
    public boolean iH2Sq1o7(CJROrderedCart rechargeItem) {
        int i10;
        String fulfillmentResponse;
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        if (Intrinsics.areEqual("34", rechargeItem.getItemStatus())) {
            return true;
        }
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
        return i10 == 3001;
    }

    @Override // p298jm.LNd998w
    public String iQJlO(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(Gyx10a.processing_vertical, this.pz7TsV);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p298jm.LNd998w
    public String iQPti(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(Gyx10a.brand_paytype_cancelled, this.zYD7SXW6, this.pz7TsV);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p298jm.LNd998w
    public String iqeJCB(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(Gyx10a.v8_os_pre_processing_operator_received_description, this.zYD7SXW6, this.vskcqLTQ);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final String ivfTYNl() {
        return this.pz7TsV;
    }

    @Override // p298jm.LNd998w
    public String ixFdeR(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(Gyx10a.confirming_your_recharge, this.pz7TsV);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final String jAM6dcNA() {
        return this.vskcqLTQ;
    }

    @Override // p298jm.LNd998w
    public List jAMNa31d(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String[] stringArray = context.getResources().getStringArray(HicDZW.recharge_summary_moeny_deducted_messages);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        return ArraysKt.toList(stringArray);
    }

    @Override // p298jm.LNd998w
    public String jNLC3lHE(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(Gyx10a.v8_os_pre_processing_status, this.pz7TsV);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p298jm.LNd998w
    public String jQ1un5PA(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(Gyx10a.v8_os_pre_processing_operator_processing_description, this.zYD7SXW6, this.vskcqLTQ);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p298jm.LNd998w
    public String jwHWK(Context context, CJROrderedCart orderedItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        String string = context.getString(Gyx10a.wait_for_paytype, this.pz7TsV);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p298jm.LNd998w
    public String k85yoboL(ArrayList arrayList) {
        CJRCategoryMap cJRCategoryMap;
        String info;
        if (arrayList != null) {
            try {
                cJRCategoryMap = (CJRCategoryMap) CollectionsKt.last((List) arrayList);
            } catch (Throwable unused) {
            }
        } else {
            cJRCategoryMap = null;
        }
        if (cJRCategoryMap == null || (info = cJRCategoryMap.getInfo()) == null) {
            info = "";
        }
        String strOptString = new JSONObject(info).optString(Ac.RFQ3AA8.GTM_KEY_GA_KEY);
        Intrinsics.checkNotNull(strOptString);
        if (StringsKt.isBlank(strOptString)) {
            return null;
        }
        return strOptString;
    }

    @Override // p298jm.LNd998w
    public Pair kOOHmYh(Context context, CJROrderedCart rechargeItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        return new Pair("", "");
    }

    @Override // p298jm.LNd998w
    public String ksKCnVS(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(Gyx10a.v8_os_header_title_pending_1, this.pz7TsV);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // p298jm.LNd998w
    public String leZeY(Context context) {
        CJROrderSummary orderSummary;
        List paymentInfo;
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = null;
        if (GTMLoader.eszJ2B0a.yeAakhkZ()) {
            CJROrderSummaryViewModel cJROrderSummaryViewModel = this.njNibPNp;
            if (cJROrderSummaryViewModel != null) {
                paymentInfo = cJROrderSummaryViewModel.zY0gbzI();
            } else {
                paymentInfo = null;
            }
        } else {
            CJROrderSummaryViewModel cJROrderSummaryViewModel2 = this.njNibPNp;
            if (cJROrderSummaryViewModel2 == null || (orderSummary = cJROrderSummaryViewModel2.getOrderSummary()) == null) {
                paymentInfo = null;
            } else {
                paymentInfo = orderSummary.getPaymentInfo();
            }
        }
        if (paymentInfo != null) {
            arrayList = new ArrayList();
            for (Object obj : paymentInfo) {
                CJROrderSummaryPayment cJROrderSummaryPayment = (CJROrderSummaryPayment) obj;
                if (cJROrderSummaryPayment.getKind() == 1 && !TextUtils.isEmpty(cJROrderSummaryPayment.getCreatedAt())) {
                    arrayList.add(obj);
                }
            }
        }
        if (arrayList == null || !(!arrayList.isEmpty())) {
            return "";
        }
        String strELbhX59K = Qq2TyU2J.eLbhX59K(((CJROrderSummaryPayment) arrayList.get(0)).getCreatedAt(), "hh:mm a, dd MMM yyyy");
        Intrinsics.checkNotNullExpressionValue(strELbhX59K, "getFormattedOrderDate(...)");
        return StringsKt.replace$default(StringsKt.replace$default(strELbhX59K, "PM", "pm", false, 4, (Object) null), "AM", "am", false, 4, (Object) null);
    }

    @Override // p298jm.LNd998w
    public String m7KrVcu(Context context, CJROrderedCart orderedItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        String string = context.getString(Gyx10a.v8_os_header_title_pending_1, this.pz7TsV);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p298jm.LNd998w
    public String mTWLV() {
        String paymentText;
        CJROrderSummary cJROrderSummary = this.gmzPK;
        return (cJROrderSummary == null || (paymentText = cJROrderSummary.getPaymentText()) == null) ? "" : paymentText;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004d  */
    @Override // p298jm.LNd998w
    public String n84TFkA9(Context context, CJROrderedCart rechargeItem) throws JSONException {
        String name;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        CJROrderSummaryProductDetail productDetail = rechargeItem.getProductDetail();
        CJRAttributes attributes = productDetail != null ? productDetail.getAttributes() : null;
        CJRFullFillmentObject fullFillmentOject = rechargeItem.getFullFillmentOject();
        if (TextUtils.isEmpty(fullFillmentOject != null ? fullFillmentOject.getFulfillmentResponse() : null)) {
            name = null;
        } else {
            CJRFullFillmentObject fullFillmentOject2 = rechargeItem.getFullFillmentOject();
            JSONObject jSONObject = new JSONObject(fullFillmentOject2 != null ? fullFillmentOject2.getFulfillmentResponse() : null);
            if (TextUtils.isEmpty(null) && jSONObject.has("CHECKBOX_LABEL")) {
                name = jSONObject.getString("CHECKBOX_LABEL");
            } else {
                name = null;
            }
        }
        if (TextUtils.isEmpty(name)) {
            name = attributes != null ? attributes.getmFeeType() : null;
        }
        if (TextUtils.isEmpty(name)) {
            name = attributes != null ? attributes.getmFeeTypeKey() : null;
        }
        if (TextUtils.isEmpty(name)) {
            name = attributes != null ? attributes.getmUtilityType() : null;
        }
        if (TextUtils.isEmpty(name)) {
            name = attributes != null ? attributes.getmChallanType() : null;
        }
        if (TextUtils.isEmpty(name)) {
            CJROrderSummaryProductDetail productDetail2 = rechargeItem.getProductDetail();
            name = productDetail2 != null ? productDetail2.getName() : null;
        }
        return name == null ? "" : name;
    }

    @Override // p298jm.LNd998w
    public String nCkWf() {
        String paymentSummary;
        CJROrderSummary cJROrderSummary = this.gmzPK;
        return (cJROrderSummary == null || (paymentSummary = cJROrderSummary.getPaymentSummary()) == null) ? "" : paymentSummary;
    }

    @Override // p298jm.LNd998w
    public boolean nZaGFW(IJRPaytmDataModel iJRPaytmDataModel, CJROrderedCart orderedItem) {
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        return (iJRPaytmDataModel instanceof CJROrderSummary) && ((CJROrderSummary) iJRPaytmDataModel).getRefund() != null;
    }

    @Override // p298jm.LNd998w
    public String o2Yc6s8(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(Gyx10a.v8_os_pre_processing_payment_received_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p298jm.LNd998w
    public String oZ7qYn(Context context) {
        String id2;
        Intrinsics.checkNotNullParameter(context, "context");
        int i10 = Gyx10a.recharge_details_orderid;
        CJROrderSummary cJROrderSummary = this.gmzPK;
        if (cJROrderSummary == null || (id2 = cJROrderSummary.getId()) == null) {
            id2 = "";
        }
        String string = context.getString(i10, id2);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p298jm.LNd998w
    public String oZuW0(Context context) {
        CJROrderSummaryProductDetail productDetail;
        CJRAttributes attributes;
        Intrinsics.checkNotNullParameter(context, "context");
        if (TextUtils.isEmpty(this.vskcqLTQ)) {
            return "";
        }
        CJROrderSummaryViewModel cJROrderSummaryViewModel = this.njNibPNp;
        Intrinsics.checkNotNull(cJROrderSummaryViewModel);
        CJROrderedCart cJROrderedCartZnIff = cJROrderSummaryViewModel.znIff();
        String rechargeNumberDisplayLabel = (cJROrderedCartZnIff == null || (productDetail = cJROrderedCartZnIff.getProductDetail()) == null || (attributes = productDetail.getAttributes()) == null) ? null : attributes.getRechargeNumberDisplayLabel();
        if (TextUtils.isEmpty(rechargeNumberDisplayLabel)) {
            String str = this.vskcqLTQ;
            Intrinsics.checkNotNull(str);
            return str;
        }
        return rechargeNumberDisplayLabel + " " + this.vskcqLTQ;
    }

    @Override // p298jm.LNd998w
    public String oqgjooY(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        CJROrderSummaryViewModel cJROrderSummaryViewModel = this.njNibPNp;
        Intrinsics.checkNotNull(cJROrderSummaryViewModel);
        if (cJROrderSummaryViewModel.kHUok5hr().size() == 1) {
            CJROrderSummaryViewModel cJROrderSummaryViewModel2 = this.njNibPNp;
            Intrinsics.checkNotNull(cJROrderSummaryViewModel2);
            CJROrderedCart cJROrderedCartZnIff = cJROrderSummaryViewModel2.znIff();
            Intrinsics.checkNotNull(cJROrderedCartZnIff);
            return zPJpxWz(context, cJROrderedCartZnIff);
        }
        CJROrderSummaryViewModel cJROrderSummaryViewModel3 = this.njNibPNp;
        Intrinsics.checkNotNull(cJROrderSummaryViewModel3);
        Iterator it2 = cJROrderSummaryViewModel3.kHUok5hr().iterator();
        double d10 = 0.0d;
        while (it2.hasNext()) {
            String aggregateItemPrice = ((CJROrderedCart) it2.next()).getAggregateItemPrice();
            Intrinsics.checkNotNullExpressionValue(aggregateItemPrice, "getAggregateItemPrice(...)");
            d10 += Double.parseDouble(aggregateItemPrice);
        }
        String string = context.getString(Gyx10a.price_container_re_v8, AL02fFI.c1pvtY(String.valueOf(d10), true));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p298jm.LNd998w
    public String osx7Pl0E(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(Gyx10a.confirming_your_payment);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p298jm.LNd998w
    public String owktvLvb(Context context, CJROrderedCart orderedItem) {
        String payTypeDisplayLabel;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        CJROrderSummaryProductDetail productDetail = orderedItem.getProductDetail();
        CJRAttributes attributes = productDetail != null ? productDetail.getAttributes() : null;
        W7Cnq5.MY3jR mY3jR = W7Cnq5.eszJ2B0a;
        if (attributes == null || (payTypeDisplayLabel = attributes.getPayTypeDisplayLabel()) == null) {
            payTypeDisplayLabel = "";
        }
        String strEszJ2B0a = mY3jR.eszJ2B0a(payTypeDisplayLabel);
        return strEszJ2B0a == null ? "" : strEszJ2B0a;
    }

    @Override // p298jm.LNd998w
    public SpannableString oyaOvpOs(Context context, CJROSActionResponseV2 cJROSActionResponseV2) {
        String categoryMassage;
        CJROSActionResponseV2 itemLevelActions;
        Intrinsics.checkNotNullParameter(context, "context");
        W7Cnq5.MY3jR mY3jR = W7Cnq5.eszJ2B0a;
        if (cJROSActionResponseV2 == null || (itemLevelActions = cJROSActionResponseV2.getItemLevelActions()) == null || (categoryMassage = itemLevelActions.getCategoryMassage()) == null) {
            categoryMassage = "";
        }
        return mY3jR.uTIfLNK0(categoryMassage, "");
    }

    @Override // p298jm.LNd998w
    public String pGHyP(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(Gyx10a.v8_os_header_title_Canceled_1, this.xINpNt2d);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String upperCase = string.toUpperCase();
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    @Override // p298jm.LNd998w
    public String pIeOLUO0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(Gyx10a.cancel_paytype, this.pz7TsV);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p298jm.LNd998w
    public SpannableString pe41HzYS(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String str = this.pz7TsV;
        return new SpannableString(context.getString(Gyx10a.we_will_notify_once_the_recharge_is_confirmed_you_can_also_check_recharge_status_in_my_orders, str, str));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002e  */
    @Override // p298jm.LNd998w
    public Pair pfHToxF(Context context) {
        double d10;
        CJROrderedCart cJROrderedCartZnIff;
        CJROrderedCart cJROrderedCartZnIff2;
        Intrinsics.checkNotNullParameter(context, "context");
        CJROrderSummaryViewModel cJROrderSummaryViewModel = this.njNibPNp;
        if (cJROrderSummaryViewModel == null || (cJROrderedCartZnIff2 = cJROrderSummaryViewModel.znIff()) == null) {
            d10 = 0.0d;
        } else {
            p481pm.AAnYcst aAnYcst = p481pm.AAnYcst.eszJ2B0a;
            Map<String, String> rechargeConfiguration = cJROrderedCartZnIff2.getRechargeConfiguration();
            double dUTIfLNK0 = aAnYcst.uTIfLNK0(rechargeConfiguration != null ? rechargeConfiguration.get("platform_fee") : null);
            if (dUTIfLNK0 >= 0.0d) {
                d10 = dUTIfLNK0 + 0.0d;
            } else {
                d10 = 0.0d;
            }
        }
        CJROrderSummaryViewModel cJROrderSummaryViewModel2 = this.njNibPNp;
        Object metaDataResponse = (cJROrderSummaryViewModel2 == null || (cJROrderedCartZnIff = cJROrderSummaryViewModel2.znIff()) == null) ? null : cJROrderedCartZnIff.getMetaDataResponse();
        Map map = metaDataResponse instanceof Map ? (Map) metaDataResponse : null;
        Object obj = map != null ? map.get("platform_fee_label_v2") : null;
        String string = obj instanceof String ? (String) obj : null;
        if (string == null || string.length() == 0) {
            string = context.getString(Gyx10a.platform_fee);
        }
        if (d10 <= 0.0d || !net.one97.paytm.recharge.common.utils.JQAVH.aXYSYCVY(string)) {
            return null;
        }
        return new Pair(string, Double.valueOf(d10));
    }

    @Override // p298jm.LNd998w
    public String pjLCAo(Context context, CJRRefund cJRRefund) {
        String status_text;
        Intrinsics.checkNotNullParameter(context, "context");
        return (cJRRefund == null || (status_text = cJRRefund.getStatus_text()) == null) ? "" : status_text;
    }

    @Override // p298jm.LNd998w
    public String pv6OM(Context context, CJROrderedCart rechargeItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        CJROrderSummaryProductDetail productDetail = rechargeItem.getProductDetail();
        CJRAttributes attributes = productDetail != null ? productDetail.getAttributes() : null;
        String str = "";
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
        if (strEszJ2B0a2 == null) {
            strEszJ2B0a2 = "";
        }
        String serviceDisplayLabel = attributes.getServiceDisplayLabel();
        if (serviceDisplayLabel != null) {
            String lowerCase = serviceDisplayLabel.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase != null) {
                str = lowerCase;
            }
        }
        return strEszJ2B0a2 + " " + str;
    }

    @Override // p298jm.LNd998w
    public String pwNLHN6(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(Gyx10a.v8_os_header_title_pending_1, this.xINpNt2d);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String upperCase = string.toUpperCase();
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    public final String q1ORKN(Context context) {
        CJROrderSummaryViewModel cJROrderSummaryViewModel = this.njNibPNp;
        List listZY0gbzI = cJROrderSummaryViewModel != null ? cJROrderSummaryViewModel.zY0gbzI() : null;
        if (listZY0gbzI == null || !(!listZY0gbzI.isEmpty())) {
            String string = context.getString(Gyx10a.bank);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listZY0gbzI) {
            CJROrderSummaryPayment cJROrderSummaryPayment = (CJROrderSummaryPayment) obj;
            if (!StringsKt.equals(SFMiYa.PPIAbrr, cJROrderSummaryPayment.getPaymentMethod(), true) && !StringsKt.equals("paytm cash", cJROrderSummaryPayment.getPaymentMethod(), true) && !StringsKt.equals(SFConstants.UPI_LITE_BALANCE, cJROrderSummaryPayment.getPaymentMethod(), true) && !StringsKt.equals("wallet", cJROrderSummaryPayment.getPaymentMethod(), true)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            String paymentBank = ((CJROrderSummaryPayment) listZY0gbzI.get(0)).getPaymentBank();
            String paymentMethod = ((CJROrderSummaryPayment) listZY0gbzI.get(0)).getPaymentMethod();
            Intrinsics.checkNotNullExpressionValue(paymentMethod, "getPaymentMethod(...)");
            return qLLw0g(paymentBank, paymentMethod, context);
        }
        String paymentBank2 = ((CJROrderSummaryPayment) arrayList.get(0)).getPaymentBank();
        String paymentMethod2 = ((CJROrderSummaryPayment) arrayList.get(0)).getPaymentMethod();
        Intrinsics.checkNotNullExpressionValue(paymentMethod2, "getPaymentMethod(...)");
        return qLLw0g(paymentBank2, paymentMethod2, context);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0030  */
    @Override // p298jm.LNd998w
    public String qLLw0g(String str, String responsePaymentMethod, Context context) {
        String str2;
        Intrinsics.checkNotNullParameter(responsePaymentMethod, "responsePaymentMethod");
        HashMap mapMK94T = AL02fFI.mK94T(context);
        if (mapMK94T != null) {
            String lowerCase = responsePaymentMethod.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (mapMK94T.containsKey(lowerCase)) {
                String lowerCase2 = responsePaymentMethod.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                N1vNRFSd n1vNRFSd = (N1vNRFSd) mapMK94T.get(lowerCase2);
                if (n1vNRFSd == null || (str2 = (String) n1vNRFSd.aXYSYCVY) == null) {
                    str2 = responsePaymentMethod;
                }
            } else {
                str2 = responsePaymentMethod;
            }
        } else {
            str2 = responsePaymentMethod;
        }
        if (str == null || str.length() == 0 || StringsKt.equals("WALLET", str, true) || StringsKt.equals("paytm_digital_credit", responsePaymentMethod, true)) {
            return str2;
        }
        String str3 = str + " " + str2;
        Intrinsics.checkNotNullExpressionValue(str3, "toString(...)");
        return str3;
    }

    @Override // p298jm.LNd998w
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

    @Override // p298jm.LNd998w
    public String r5PETn(Context context, CJRTransactionDetails transactionDetail) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(transactionDetail, "transactionDetail");
        String referenceNumber = transactionDetail.getReferenceNumber();
        if (referenceNumber == null) {
            referenceNumber = "";
        }
        if (TextUtils.isEmpty(referenceNumber)) {
            return "";
        }
        String string = context.getString(Gyx10a.colon_place_holder, context.getString(Gyx10a.os_refund_ref_number), referenceNumber);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p298jm.LNd998w
    public String rE2D9ww(Context context, CJROrderedCart orderedItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        String string = context.getString(Gyx10a.imps_cancel_recharge, this.pz7TsV);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p298jm.LNd998w
    public String rJCQt16(CJROSActionResponseV2 cJROSActionResponseV2) {
        String message;
        return (cJROSActionResponseV2 == null || (message = cJROSActionResponseV2.getMessage()) == null) ? "" : message;
    }

    @Override // p298jm.LNd998w
    public String rjljd6i(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(Gyx10a.brand_vertical_is_taking_longer_than_expected, this.zYD7SXW6, this.pz7TsV);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p298jm.LNd998w
    public String rrOpSI(Context context, CJROrderedCart rechargeItem, CJROSActionResponseV2 cJROSActionResponseV2) {
        CJROSActionResponseV2 itemLevelActions;
        List<CJROSActionItemV2> actions;
        Object next;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        String message = null;
        if (cJROSActionResponseV2 != null && (itemLevelActions = cJROSActionResponseV2.getItemLevelActions()) != null && (actions = itemLevelActions.getActions()) != null) {
            Iterator<T> it2 = actions.iterator();
            do {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
            } while (!StringsKt.equals(CJROSActionItemV2.INSTANCE.getACTION_TYPE_IMPS_REFUND(), ((CJROSActionItemV2) next).getmType(), true));
            CJROSActionItemV2 cJROSActionItemV2 = (CJROSActionItemV2) next;
            if (cJROSActionItemV2 != null) {
                message = cJROSActionItemV2.getMessage();
            }
        }
        if (!TextUtils.isEmpty(message)) {
            Intrinsics.checkNotNull(message);
            return message;
        }
        String string = context.getString(Gyx10a.v8_os_header_summary_merchant_imps_enabled);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public void rtsRj(CJROrderSummary cJROrderSummary) {
        String operatorDisplayLabel;
        String payTypeDisplayLabel;
        String serviceDisplayLabel;
        Map<String, String> rechargeConfiguration;
        String str;
        CJROrderSummaryProductDetail productDetail;
        CJROrderSummaryProductDetail productDetail2;
        CJRAttributes attributes;
        CJROrderSummaryProductDetail productDetail3;
        CJRAttributes attributes2;
        CJROrderSummaryProductDetail productDetail4;
        CJRAttributes attributes3;
        this.gmzPK = cJROrderSummary;
        if (cJROrderSummary != null) {
            CJROrderSummaryViewModel cJROrderSummaryViewModel = this.njNibPNp;
            Intrinsics.checkNotNull(cJROrderSummaryViewModel);
            CJROrderedCart cJROrderedCartZnIff = cJROrderSummaryViewModel.znIff();
            String str2 = "";
            if (cJROrderedCartZnIff == null || (productDetail4 = cJROrderedCartZnIff.getProductDetail()) == null || (attributes3 = productDetail4.getAttributes()) == null || (operatorDisplayLabel = attributes3.getOperatorDisplayLabel()) == null) {
                operatorDisplayLabel = "";
            }
            this.zYD7SXW6 = operatorDisplayLabel;
            if (cJROrderedCartZnIff == null || (productDetail3 = cJROrderedCartZnIff.getProductDetail()) == null || (attributes2 = productDetail3.getAttributes()) == null || (payTypeDisplayLabel = attributes2.getPayTypeDisplayLabel()) == null) {
                payTypeDisplayLabel = "";
            }
            this.xINpNt2d = payTypeDisplayLabel;
            if (cJROrderedCartZnIff == null || (productDetail2 = cJROrderedCartZnIff.getProductDetail()) == null || (attributes = productDetail2.getAttributes()) == null || (serviceDisplayLabel = attributes.getServiceDisplayLabel()) == null) {
                serviceDisplayLabel = "";
            }
            this.fdmP9GD = serviceDisplayLabel;
            String strYRhi0ouT = GTMLoader.eszJ2B0a.yRhi0ouT(String.valueOf((cJROrderedCartZnIff == null || (productDetail = cJROrderedCartZnIff.getProductDetail()) == null) ? null : Long.valueOf(productDetail.getCategoryId())));
            if (cJROrderedCartZnIff != null && (rechargeConfiguration = cJROrderedCartZnIff.getRechargeConfiguration()) != null && (str = rechargeConfiguration.get(strYRhi0ouT)) != null) {
                str2 = str;
            }
            this.vskcqLTQ = str2;
            this.dNE3s = cJROrderedCartZnIff != null ? cJROrderedCartZnIff.getMetaDataResponse() : null;
            this.pz7TsV = W7Cnq5.eszJ2B0a.eszJ2B0a(this.xINpNt2d);
        }
    }

    @Override // p298jm.LNd998w
    public String rxiMtKDl(Context context, CJRTransactionDetails transactionDetail) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(transactionDetail, "transactionDetail");
        String payment_mode = transactionDetail.getPayment_mode();
        if (payment_mode == null) {
            payment_mode = "";
        }
        String payMethod = transactionDetail.getPayMethod();
        HashMap mapMK94T = AL02fFI.mK94T(context);
        if (!TextUtils.isEmpty(payMethod) && mapMK94T != null) {
            Intrinsics.checkNotNull(payMethod);
            String lowerCase = payMethod.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (mapMK94T.containsKey(lowerCase)) {
                Intrinsics.checkNotNull(payMethod);
                String lowerCase2 = payMethod.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                N1vNRFSd n1vNRFSd = (N1vNRFSd) mapMK94T.get(lowerCase2);
                if (n1vNRFSd != null && (str = (String) n1vNRFSd.aXYSYCVY) != null) {
                    payment_mode = str;
                }
            }
        }
        if (!TextUtils.isEmpty(transactionDetail.getIssuingBankName()) && !TextUtils.isEmpty(transactionDetail.getMaskedBankAccountNumber())) {
            String string = context.getString(Gyx10a.v8_os_header_title_refund_account_bank, transactionDetail.getIssuingBankName(), transactionDetail.getMaskedBankAccountNumber());
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (!TextUtils.isEmpty(transactionDetail.getIssuingBankName()) && !TextUtils.isEmpty(transactionDetail.getMaskedCardNumber())) {
            return transactionDetail.getIssuingBankName() + " " + payment_mode + " " + transactionDetail.getMaskedCardNumber();
        }
        if ((StringsKt.equals("BALANCE", transactionDetail.getPayMethod(), true) || StringsKt.equals("Paytm Cash", transactionDetail.getPayMethod(), true) || StringsKt.equals(SFMiYa.PPIAbrr, transactionDetail.getPayMethod(), true)) && !TextUtils.isEmpty(transactionDetail.getUserMobileNo())) {
            String string2 = context.getString(Gyx10a.v8_os_header_title_refund_account_mobile, payment_mode, transactionDetail.getUserMobileNo());
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        if (TextUtils.isEmpty(transactionDetail.getMaskedCardNumber())) {
            if (TextUtils.isEmpty(transactionDetail.getIssuingBankName())) {
                return payment_mode;
            }
            String string3 = context.getString(Gyx10a.v8_os_header_title_refund_account_bank_only_bank_name, transactionDetail.getIssuingBankName(), payment_mode);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return string3;
        }
        return payment_mode + " " + transactionDetail.getMaskedCardNumber();
    }

    @Override // p298jm.LNd998w
    public String sMxPLer(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(Gyx10a.v8_os_header_title_pending_1, this.xINpNt2d);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String upperCase = string.toUpperCase();
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    @Override // p298jm.LNd998w
    public SpannableString sgXstV(Context context, boolean z10, CJROrderedCart rechargeItem, boolean z11) {
        String brandName;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        CJROrderSummary cJROrderSummary = this.gmzPK;
        Intrinsics.checkNotNull(cJROrderSummary);
        ArrayList<CJROrderedCart> orderedCartList = cJROrderSummary.getOrderedCartList();
        Intrinsics.checkNotNull(orderedCartList);
        CJROrderedCart cJROrderedCart = orderedCartList.get(0);
        Intrinsics.checkNotNull(cJROrderedCart);
        CJROrderSummaryProductDetail productDetail = cJROrderedCart.getProductDetail();
        int i10 = Gyx10a.recharge_order_status_banner;
        if (productDetail == null || (brandName = productDetail.getBrandName()) == null) {
            brandName = "";
        }
        String str = this.pz7TsV;
        return new SpannableString(context.getString(i10, brandName, str != null ? str : ""));
    }

    @Override // p298jm.LNd998w
    public List supclA(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String[] stringArray = context.getResources().getStringArray(HicDZW.recharge_summary_cancel_messages);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        return ArraysKt.toList(stringArray);
    }

    @Override // p298jm.LNd998w
    public String sxIF4R1(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return "";
    }

    @Override // p298jm.LNd998w
    public String tF6en9aP(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(Gyx10a.v8_os_pre_processing_payment_processing_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p298jm.LNd998w
    public String tLvuDX9(Context context, CJRTransactionDetails transactionDetail, CJRRefund refundDetail) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(transactionDetail, "transactionDetail");
        Intrinsics.checkNotNullParameter(refundDetail, "refundDetail");
        String userCreditInitiateTimestamp = refundDetail.getUserCreditInitiateTimestamp();
        if (userCreditInitiateTimestamp == null) {
            userCreditInitiateTimestamp = "";
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(CJRConstants.BANK_TIME_FORMAT_GENERIC);
        try {
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("hh:mm a, dd MMM yyyy");
            simpleDateFormat2.setTimeZone(TimeZone.getDefault());
            String str = simpleDateFormat2.format(simpleDateFormat.parse(userCreditInitiateTimestamp));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        } catch (Exception unused) {
            return userCreditInitiateTimestamp;
        }
    }

    @Override // p298jm.LNd998w
    public String tV9jQB5(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(Gyx10a.v8_os_header_title_failed_1, this.xINpNt2d);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String upperCase = string.toUpperCase();
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    @Override // p298jm.LNd998w
    public ArrayList uTIfLNK0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // p298jm.LNd998w
    public void uYRSwDm(CJROrderSummary orderSummary) {
        Intrinsics.checkNotNullParameter(orderSummary, "orderSummary");
        this.gmzPK = orderSummary;
    }

    @Override // p298jm.LNd998w
    public boolean wZvYQ() {
        boolean z10;
        String str;
        CJROrderSummaryViewModel cJROrderSummaryViewModel = this.njNibPNp;
        Intrinsics.checkNotNull(cJROrderSummaryViewModel);
        if (!cJROrderSummaryViewModel.getIsFromPostPaymentScreen()) {
            return false;
        }
        try {
            CJROrderSummaryViewModel cJROrderSummaryViewModel2 = this.njNibPNp;
            Intrinsics.checkNotNull(cJROrderSummaryViewModel2);
            CJROrderedCart cJROrderedCartZnIff = cJROrderSummaryViewModel2.znIff();
            Object metaDataResponse = cJROrderedCartZnIff != null ? cJROrderedCartZnIff.getMetaDataResponse() : null;
            Map map = metaDataResponse instanceof Map ? (Map) metaDataResponse : null;
            if (map == null || (str = (String) map.get(SFMiYa.POST_ORDER_VIEW_TYPE)) == null) {
                str = "";
            }
            z10 = StringsKt.equals("storefront_view", str, true);
        } catch (Exception e10) {
            CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
            cJRRechargeUtilities.debugLog("Unable to show store-front screen");
            cJRRechargeUtilities.debugLogExceptions(e10);
        }
        if (TextUtils.isEmpty(GTMLoader.eszJ2B0a.iQPti())) {
            return false;
        }
        return z10;
    }

    @Override // p298jm.LNd998w
    public String wzitIAJ8(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(Gyx10a.v8_os_header_title_Canceled_1, this.pz7TsV);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p298jm.LNd998w
    public String xAepMXB(Context context, CJROrderedCart rechargeItem) {
        String rechargeNumberDisplayLabel;
        String str;
        CJRAttributes attributes;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        CJROrderSummaryProductDetail productDetail = rechargeItem.getProductDetail();
        String str2 = "";
        if (productDetail == null || (attributes = productDetail.getAttributes()) == null || (rechargeNumberDisplayLabel = attributes.getRechargeNumberDisplayLabel()) == null) {
            rechargeNumberDisplayLabel = "";
        }
        GTMLoader gTMLoader = GTMLoader.eszJ2B0a;
        CJROrderSummaryProductDetail productDetail2 = rechargeItem.getProductDetail();
        String strYRhi0ouT = gTMLoader.yRhi0ouT(productDetail2 != null ? Long.valueOf(productDetail2.getCategoryId()).toString() : null);
        Map<String, String> rechargeConfiguration = rechargeItem.getRechargeConfiguration();
        if (rechargeConfiguration != null && (str = rechargeConfiguration.get(strYRhi0ouT)) != null) {
            str2 = str;
        }
        if (TextUtils.isEmpty(rechargeNumberDisplayLabel)) {
            return str2;
        }
        return rechargeNumberDisplayLabel + " " + str2;
    }

    @Override // p298jm.LNd998w
    public String yRR2N(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(Gyx10a.v8_os_pre_processing_operator_received_title, this.pz7TsV);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p298jm.LNd998w
    public boolean yRhi0ouT(Context context, CJROrderedCart orderedItem) {
        CJROrderSummaryProductDetail productDetail;
        CJRAttributes attributes;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        try {
            CJROrderSummaryProductDetail productDetail2 = orderedItem.getProductDetail();
            return GTMLoader.eszJ2B0a.pwNLHN6() && (productDetail = orderedItem.getProductDetail()) != null && (attributes = productDetail.getAttributes()) != null && attributes.isImpsEnabled() && net.one97.paytm.recharge.common.utils.JQAVH.oZ7qYn(context, String.valueOf(productDetail2 != null ? Long.valueOf(productDetail2.getCategoryId()) : null));
        } catch (Exception unused) {
        }
    }

    @Override // p298jm.LNd998w
    public String ydGaB1bU(Context context) {
        String paymentText;
        String strReplace;
        Intrinsics.checkNotNullParameter(context, "context");
        CJROrderSummary cJROrderSummary = this.gmzPK;
        return (cJROrderSummary == null || (paymentText = cJROrderSummary.getPaymentText()) == null || (strReplace = new Regex("\\s*$").replace(paymentText, "")) == null) ? "" : strReplace;
    }

    @Override // p298jm.LNd998w
    public String yeAakhkZ(Context context) {
        CJROrderSummaryRefundToBank refund;
        String message;
        Intrinsics.checkNotNullParameter(context, "context");
        CJROrderSummary cJROrderSummary = this.gmzPK;
        return (cJROrderSummary == null || (refund = cJROrderSummary.getRefund()) == null || (message = refund.getMessage()) == null) ? "" : message;
    }

    @Override // p298jm.LNd998w
    public String yxejkub(CJROrderedCart orderedItem) {
        String imageUrl;
        String thumbnail;
        Intrinsics.checkNotNullParameter(orderedItem, "orderedItem");
        CJROrderSummaryProductDetail productDetail = orderedItem.getProductDetail();
        if (productDetail == null || (imageUrl = productDetail.getImageUrl()) == null) {
            imageUrl = "";
        }
        if (!TextUtils.isEmpty(imageUrl)) {
            return imageUrl;
        }
        CJROrderSummaryProductDetail productDetail2 = orderedItem.getProductDetail();
        return (productDetail2 == null || (thumbnail = productDetail2.getThumbnail()) == null) ? "" : thumbnail;
    }

    @Override // p298jm.LNd998w
    public Pair z3luKc(Context context) {
        double d10;
        CJROrderedCart cJROrderedCartZnIff;
        List<CJROrderedCart> listKHUok5hr;
        String convFee;
        Intrinsics.checkNotNullParameter(context, "context");
        CJROrderSummaryViewModel cJROrderSummaryViewModel = this.njNibPNp;
        if (cJROrderSummaryViewModel == null || (listKHUok5hr = cJROrderSummaryViewModel.kHUok5hr()) == null) {
            d10 = 0.0d;
        } else {
            d10 = 0.0d;
            for (CJROrderedCart cJROrderedCart : listKHUok5hr) {
                p481pm.AAnYcst aAnYcst = p481pm.AAnYcst.eszJ2B0a;
                CJROrderedCartInfoObj infoObject = cJROrderedCart.getInfoObject();
                if ((infoObject == null || (convFee = infoObject.getPgCf()) == null) && (convFee = cJROrderedCart.getConvFee()) == null) {
                    convFee = "";
                }
                double dUTIfLNK0 = aAnYcst.uTIfLNK0(convFee);
                if (dUTIfLNK0 >= 0.0d) {
                    d10 += dUTIfLNK0;
                }
            }
        }
        CJROrderSummaryViewModel cJROrderSummaryViewModel2 = this.njNibPNp;
        Object metaDataResponse = (cJROrderSummaryViewModel2 == null || (cJROrderedCartZnIff = cJROrderSummaryViewModel2.znIff()) == null) ? null : cJROrderedCartZnIff.getMetaDataResponse();
        Map map = metaDataResponse instanceof Map ? (Map) metaDataResponse : null;
        Object obj = map != null ? map.get("platform_fee_additional_label") : null;
        String string = obj instanceof String ? (String) obj : null;
        if (string == null || string.length() == 0) {
            string = context.getString(Gyx10a.convenience_fee);
        }
        if (d10 <= 0.0d || !net.one97.paytm.recharge.common.utils.JQAVH.aXYSYCVY(string)) {
            return null;
        }
        return new Pair(string, Double.valueOf(d10));
    }

    public final String zDWsfFRp() {
        return this.xINpNt2d;
    }

    @Override // p298jm.LNd998w
    public String zPJpxWz(Context context, CJROrderedCart rechargeItem) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        String string = context.getString(Gyx10a.price_container_re_v8, AL02fFI.c1pvtY(rechargeItem.getAggregateItemPrice(), true));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p298jm.LNd998w
    public String zgyCN88q(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(Gyx10a.operator_hyphen_number, this.zYD7SXW6, this.vskcqLTQ);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p298jm.LNd998w
    public String zlPyDfl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return "";
    }

    @Override // p298jm.LNd998w
    public boolean bYzRfh(CJROrderedCart cJROrderedCart) {
        int i10;
        String fulfillmentResponse;
        Intrinsics.checkNotNullParameter(cJROrderedCart, DxFIWmn.uwvmEEeYYR);
        try {
            CJRFullFillmentObject fullFillmentOject = cJROrderedCart.getFullFillmentOject();
            if (fullFillmentOject == null || (fulfillmentResponse = fullFillmentOject.getFulfillmentResponse()) == null) {
                fulfillmentResponse = "";
            }
            String strOptString = new JSONObject(fulfillmentResponse).optString("in_code", "0");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            i10 = Integer.parseInt(strOptString);
        } catch (Exception unused) {
            i10 = 0;
        }
        return i10 == 10 || i10 == 17 || i10 == 2000 || i10 == 3000;
    }

    public static final void mK94T() {
    }
}
