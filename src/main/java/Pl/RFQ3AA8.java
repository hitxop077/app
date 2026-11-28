package Pl;

import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import net.one97.paytm.Mxizm49z;
import net.one97.paytm.common.entity.shopping.CJRCartProduct;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.recharge.ordersummary.activity.CJRBaseOrderSummaryActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface RFQ3AA8 {
    void sendAppsFlyerPurchaseEvent(String str, String str2, String str3, String str4, String str5, ArrayList arrayList, String str6, String str7, String str8);

    void sendCheckOutGTMEvent(ArrayList arrayList, Context context, int i10, String str, boolean z10);

    void sendCreditCardEvent(Context context, String str, String str2);

    void sendCustomEventWithMap(String str, HashMap map, Context context);

    void sendCustomGTMEvents(Context context, String str, String str2, String str3, String str4, String str5, String str6);

    void sendCustomRechargeEvent(HashMap map, Context context);

    void sendGTMAddToCartTagRechargeAndBillPayment(CJRCartProduct cJRCartProduct, Context context, String str, String str2);

    void sendImpressionEventForWidgets(CJRHomePageItem cJRHomePageItem, int i10, String str, String str2, Context context, String str3, String str4);

    void sendImpsCustomEvent(Context context, String str, String str2, String str3);

    void sendOpenScreenEvent(Context context, String str);

    void sendOrderDetails(String str, boolean z10, Context context, String str2, String str3);

    void sendPaytmAssistGAEvents(CJROrderSummary cJROrderSummary, Mxizm49z mxizm49z, CJRBaseOrderSummaryActivity cJRBaseOrderSummaryActivity);

    void sendPromotionClick(CJRHomePageItem cJRHomePageItem, Context context, int i10, String str, String str2);
}
