package p329km;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.SpannableString;
import com.paytm.utility.CustomTypefaceSpan;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.recharge.CJRAttributes;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.common.entity.shopping.CJRTransactionDetails;
import net.one97.paytm.recharge.Gyx10a;
import net.one97.paytm.recharge.metro.utils.CJRMetroUtils;
import net.one97.paytm.recharge.ordersummary.data.CJROrderSummaryViewModel;
import p237hm.NUIvmoc;
import p237hm.O5Z56VT6;
import p298jm.Bv3FS;
import p298jm.LNd998w;
import p481pm.AAnYcst;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public class GU39Hcg extends LNd998w {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GU39Hcg(LNd998w textRepository, Bv3FS gtmEventListener) {
        super(textRepository, gtmEventListener, null, 4, null);
        Intrinsics.checkNotNullParameter(textRepository, "textRepository");
        Intrinsics.checkNotNullParameter(gtmEventListener, "gtmEventListener");
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public boolean bYzRfh(CJROrderedCart rechargeItem) {
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        if (StringsKt.equals("18", rechargeItem.getItemStatus(), true) || StringsKt.equals(SFMiYa.ITEM_STATUS_235, rechargeItem.getItemStatus(), true)) {
            return true;
        }
        return aXYSYCVY().bYzRfh(rechargeItem);
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public boolean bsO5Vo(CJROrderedCart cjrOrderedCart) {
        Intrinsics.checkNotNullParameter(cjrOrderedCart, "cjrOrderedCart");
        return StringsKt.equals(SFMiYa.ITEM_STATUS_235, cjrOrderedCart.getItemStatus(), true) | aXYSYCVY().bsO5Vo(cjrOrderedCart) | StringsKt.equals("18", cjrOrderedCart.getItemStatus(), true);
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public String dSqtT(Context context, List tickets) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tickets, "tickets");
        if (CJRMetroUtils.eszJ2B0a.nyeBEo(tickets)) {
            String string = context.getString(Gyx10a.metro_ticket_type_rjt);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = context.getString(Gyx10a.metro_ticket_type_sjt);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    @Override // p329km.LNd998w, p329km.JQAVH, p298jm.HicDZW
    public String e0iijGfH() {
        String name = NUIvmoc.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public String e13FQ6(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(Gyx10a.v8_os_header_title_failed_1, context.getString(Gyx10a.v8_os_qr_ticket_failed_pending_header));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public String eImdmIyv(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(Gyx10a.v8_os_header_title_failed_1, context.getString(Gyx10a.v8_os_qr_ticket_failed_pending_header));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String upperCase = string.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    @Override // p329km.LNd998w, p329km.JQAVH, p298jm.HicDZW
    public Bundle eS7gMnr() {
        CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K = eLbhX59K();
        Intrinsics.checkNotNull(cJROrderSummaryViewModelELbhX59K);
        CJROrderedCart cJROrderedCartZnIff = cJROrderSummaryViewModelELbhX59K.znIff();
        Intrinsics.checkNotNull(cJROrderedCartZnIff);
        if (!bYzRfh(cJROrderedCartZnIff)) {
            return super.eS7gMnr();
        }
        Bundle bundle = new Bundle();
        bundle.putString("recharge.component.name", p237hm.Gyx10a.class.getName());
        return bundle;
    }

    @Override // p329km.JQAVH, p298jm.Bv3FS
    public String fJF5ikJ(String str, String str2) {
        CJROrderSummaryProductDetail productDetail;
        CJRAttributes attributes;
        String payTypeLabel;
        CJROrderSummaryProductDetail productDetail2;
        CJRAttributes attributes2;
        String operatorLabel;
        CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K = eLbhX59K();
        CJROrderedCart cJROrderedCartZnIff = cJROrderSummaryViewModelELbhX59K != null ? cJROrderSummaryViewModelELbhX59K.znIff() : null;
        if (cJROrderedCartZnIff != null && (productDetail2 = cJROrderedCartZnIff.getProductDetail()) != null && (attributes2 = productDetail2.getAttributes()) != null && (operatorLabel = attributes2.getOperatorLabel()) != null) {
            str = operatorLabel;
        }
        if (cJROrderedCartZnIff != null && (productDetail = cJROrderedCartZnIff.getProductDetail()) != null && (attributes = productDetail.getAttributes()) != null && (payTypeLabel = attributes.getPayTypeLabel()) != null) {
            str2 = payTypeLabel;
        }
        return eszJ2B0a().fJF5ikJ(str, str2);
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public SpannableString gbFHS2(Context context, CJRTransactionDetails transactionDetail) {
        String strValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(transactionDetail, "transactionDetail");
        try {
            strValueOf = AAnYcst.rJCQt16(AAnYcst.eszJ2B0a, String.valueOf(transactionDetail.getAmount()), true, 2, false, 8, null);
        } catch (Exception unused) {
            strValueOf = String.valueOf(transactionDetail.getAmount());
        }
        String str = "₹" + strValueOf;
        SpannableString spannableString = new SpannableString(context.getString(Gyx10a.v8_os_header_title_refund_amount, str, rxiMtKDl(context, transactionDetail)));
        spannableString.setSpan(new CustomTypefaceSpan("", Typeface.create("sans-serif-medium", 0)), 0, str.length(), 34);
        return spannableString;
    }

    @Override // p329km.LNd998w, p329km.JQAVH, p298jm.LNd998w
    public SpannableString h50zL1N(Context context) {
        CJROrderSummaryProductDetail productDetail;
        CJRAttributes attributes;
        Intrinsics.checkNotNullParameter(context, "context");
        CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K = eLbhX59K();
        Intrinsics.checkNotNull(cJROrderSummaryViewModelELbhX59K);
        CJROrderedCart cJROrderedCartZnIff = cJROrderSummaryViewModelELbhX59K.znIff();
        String payTypeDisplayLabel = (cJROrderedCartZnIff == null || (productDetail = cJROrderedCartZnIff.getProductDetail()) == null || (attributes = productDetail.getAttributes()) == null) ? null : attributes.getPayTypeDisplayLabel();
        int i10 = Gyx10a.v8_os_pre_processing_operator_received_title;
        if (payTypeDisplayLabel == null) {
            payTypeDisplayLabel = "";
        }
        return new SpannableString(context.getString(i10, payTypeDisplayLabel + " " + context.getString(Gyx10a.v8_os_qr_ticket_title_infix)));
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public String iQJlO(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LNd998w lNd998wAXYSYCVY = aXYSYCVY();
        Intrinsics.checkNotNull(lNd998wAXYSYCVY, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.presenter.CJRFailedPendingTextSource");
        String string = context.getString(Gyx10a.metro_fetching_vertical, ((XbU7b) lNd998wAXYSYCVY).zDWsfFRp());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p329km.LNd998w, p329km.JQAVH, p298jm.HicDZW
    public String k3b39g5() {
        String name = O5Z56VT6.class.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    @Override // p329km.LNd998w, p329km.JQAVH, p298jm.LNd998w
    public String ksKCnVS(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(Gyx10a.v8_os_header_title_pending_1, context.getString(Gyx10a.v8_os_qr_ticket_failed_pending_header));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public SpannableString pe41HzYS(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LNd998w lNd998wAXYSYCVY = aXYSYCVY();
        Intrinsics.checkNotNull(lNd998wAXYSYCVY, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.presenter.CJRFailedPendingTextSource");
        return new SpannableString(context.getString(Gyx10a.metro_pending_notify_message, ((XbU7b) lNd998wAXYSYCVY).zDWsfFRp()));
    }

    @Override // p329km.LNd998w, p329km.JQAVH, p298jm.LNd998w
    public String pwNLHN6(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(Gyx10a.v8_os_header_title_pending_1, context.getString(Gyx10a.v8_os_qr_ticket_failed_pending_header));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String upperCase = string.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public String sMxPLer(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(Gyx10a.v8_os_header_title_pending_1, context.getString(Gyx10a.v8_os_qr_ticket_failed_pending_header));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String upperCase = string.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    @Override // p329km.LNd998w, p329km.JQAVH, p298jm.LNd998w
    public SpannableString sgXstV(Context context, boolean z10, CJROrderedCart rechargeItem, boolean z11) {
        CJRAttributes attributes;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(rechargeItem, "rechargeItem");
        CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K = eLbhX59K();
        Intrinsics.checkNotNull(cJROrderSummaryViewModelELbhX59K);
        CJROrderedCart cJROrderedCartZnIff = cJROrderSummaryViewModelELbhX59K.znIff();
        Intrinsics.checkNotNull(cJROrderedCartZnIff);
        String strZPJpxWz = zPJpxWz(context, cJROrderedCartZnIff);
        CJROrderSummaryProductDetail productDetail = cJROrderedCartZnIff.getProductDetail();
        String payTypeDisplayLabel = (productDetail == null || (attributes = productDetail.getAttributes()) == null) ? null : attributes.getPayTypeDisplayLabel();
        int i10 = Gyx10a.recharge_order_status_success;
        if (payTypeDisplayLabel == null) {
            payTypeDisplayLabel = "";
        }
        String string = context.getString(i10, payTypeDisplayLabel + " " + context.getString(Gyx10a.v8_os_qr_ticket_title_infix));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String upperCase = string.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return new SpannableString(upperCase + " " + strZPJpxWz);
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public String tV9jQB5(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = context.getString(Gyx10a.v8_os_header_title_failed_1, context.getString(Gyx10a.v8_os_qr_ticket_failed_pending_header));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String upperCase = string.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return upperCase;
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public String yRR2N(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LNd998w lNd998wAXYSYCVY = aXYSYCVY();
        Intrinsics.checkNotNull(lNd998wAXYSYCVY, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.presenter.CJRFailedPendingTextSource");
        int i10 = Gyx10a.v8_os_pre_processing_operator_received_title;
        String strIvfTYNl = ((XbU7b) lNd998wAXYSYCVY).ivfTYNl();
        if (strIvfTYNl == null) {
            strIvfTYNl = "";
        }
        String string = context.getString(i10, strIvfTYNl + " " + context.getString(Gyx10a.v8_os_qr_ticket_title_infix));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // p329km.JQAVH, p298jm.Bv3FS
    public String yiLiUsMh(String str, String str2) {
        CJROrderSummaryProductDetail productDetail;
        CJRAttributes attributes;
        String payTypeLabel;
        CJROrderSummaryProductDetail productDetail2;
        CJRAttributes attributes2;
        String operatorLabel;
        CJROrderSummaryViewModel cJROrderSummaryViewModelELbhX59K = eLbhX59K();
        CJROrderedCart cJROrderedCartZnIff = cJROrderSummaryViewModelELbhX59K != null ? cJROrderSummaryViewModelELbhX59K.znIff() : null;
        if (cJROrderedCartZnIff != null && (productDetail2 = cJROrderedCartZnIff.getProductDetail()) != null && (attributes2 = productDetail2.getAttributes()) != null && (operatorLabel = attributes2.getOperatorLabel()) != null) {
            str = operatorLabel;
        }
        if (cJROrderedCartZnIff != null && (productDetail = cJROrderedCartZnIff.getProductDetail()) != null && (attributes = productDetail.getAttributes()) != null && (payTypeLabel = attributes.getPayTypeLabel()) != null) {
            str2 = payTypeLabel;
        }
        return eszJ2B0a().yiLiUsMh(str, str2);
    }

    @Override // p329km.JQAVH, p298jm.LNd998w
    public String zgyCN88q(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LNd998w lNd998wAXYSYCVY = aXYSYCVY();
        Intrinsics.checkNotNull(lNd998wAXYSYCVY, "null cannot be cast to non-null type net.one97.paytm.recharge.ordersummary.presenter.CJRFailedPendingTextSource");
        XbU7b xbU7b = (XbU7b) lNd998wAXYSYCVY;
        String string = context.getString(Gyx10a.operator_hyphen_number, xbU7b.eLbhX59K(), xbU7b.zDWsfFRp());
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
