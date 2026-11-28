package Ql;

import Pl.XbU7b;
import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.Mxizm49z;
import net.one97.paytm.common.entity.shopping.CJRCartProduct;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.recharge.ordersummary.activity.CJRBaseOrderSummaryActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();

    public final void aXYSYCVY(ArrayList arrayList, Context context, int i10, String category, boolean z10) {
        Intrinsics.checkNotNullParameter(category, "category");
        XbU7b.eszJ2B0a.eLbhX59K().sendCheckOutGTMEvent(arrayList, context, i10, category, z10);
    }

    public final void dUI84(CJRCartProduct cJRCartProduct, Context mBaseActivity, String str, String gtM_KEY_SCREEN_CART_SCREEN) {
        Intrinsics.checkNotNullParameter(mBaseActivity, "mBaseActivity");
        Intrinsics.checkNotNullParameter(gtM_KEY_SCREEN_CART_SCREEN, "gtM_KEY_SCREEN_CART_SCREEN");
        XbU7b.eszJ2B0a.eLbhX59K().sendGTMAddToCartTagRechargeAndBillPayment(cJRCartProduct, mBaseActivity, str, gtM_KEY_SCREEN_CART_SCREEN);
    }

    public final void eLbhX59K(Context context, String gtM_EVENT_CREDIT_CARD_NUMBER_FILED_RE_CLICKED, String s10) {
        Intrinsics.checkNotNullParameter(gtM_EVENT_CREDIT_CARD_NUMBER_FILED_RE_CLICKED, "gtM_EVENT_CREDIT_CARD_NUMBER_FILED_RE_CLICKED");
        Intrinsics.checkNotNullParameter(s10, "s");
        XbU7b.eszJ2B0a.eLbhX59K().sendCreditCardEvent(context, gtM_EVENT_CREDIT_CARD_NUMBER_FILED_RE_CLICKED, s10);
    }

    public final void eszJ2B0a(String str, String str2, String str3, String str4, String str5, ArrayList arrayList, String str6, String str7, String str8) {
        XbU7b.eszJ2B0a.eLbhX59K().sendAppsFlyerPurchaseEvent(str, str2, str3, str4, str5, arrayList, str6, str7, str8);
    }

    public final void ivfTYNl(Context context, String category, String action, String label, String value, String screenName, String verticalId) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        XbU7b.eszJ2B0a.eLbhX59K().sendCustomGTMEvents(context, category, action, label, value, screenName, verticalId);
    }

    public final void oZ7qYn(CJRHomePageItem product, int i10, String layoutType, String mchildSiteId, Context context, String gaKey, String widgetType) {
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        Intrinsics.checkNotNullParameter(mchildSiteId, "mchildSiteId");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gaKey, "gaKey");
        Intrinsics.checkNotNullParameter(widgetType, "widgetType");
        XbU7b.eszJ2B0a.eLbhX59K().sendImpressionEventForWidgets(product, i10, layoutType, mchildSiteId, context, gaKey, widgetType);
    }

    public final void osx7Pl0E(HashMap map, Context context) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(context, "context");
        XbU7b.eszJ2B0a.eLbhX59K().sendCustomRechargeEvent(map, context);
    }

    public final void q1ORKN(CJROrderSummary cJROrderSummary, Mxizm49z mPaytmAssistGAEventsData, CJRBaseOrderSummaryActivity cjrBaseOrderSummaryActivity) {
        Intrinsics.checkNotNullParameter(mPaytmAssistGAEventsData, "mPaytmAssistGAEventsData");
        Intrinsics.checkNotNullParameter(cjrBaseOrderSummaryActivity, "cjrBaseOrderSummaryActivity");
        XbU7b.eszJ2B0a.eLbhX59K().sendPaytmAssistGAEvents(cJROrderSummary, mPaytmAssistGAEventsData, cjrBaseOrderSummaryActivity);
    }

    public final void qLLw0g(String verticalLabel, boolean z10, Context activity, String categoryIdMap, String str) {
        Intrinsics.checkNotNullParameter(verticalLabel, "verticalLabel");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(categoryIdMap, "categoryIdMap");
        XbU7b.eszJ2B0a.eLbhX59K().sendOrderDetails(verticalLabel, z10, activity, categoryIdMap, str);
    }

    public final void rjljd6i(Context context, String str, String str2, String str3) {
        XbU7b.eszJ2B0a.eLbhX59K().sendImpsCustomEvent(context, str, str2, str3);
    }

    public final void uTIfLNK0(CJRHomePageItem cJRHomePageItem, Context context, int i10, String pageType, String screenName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        XbU7b.eszJ2B0a.eLbhX59K().sendPromotionClick(cJRHomePageItem, context, i10, pageType, screenName);
    }

    public final void zDWsfFRp(String event, HashMap gaMap, Context context) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(gaMap, "gaMap");
        Intrinsics.checkNotNullParameter(context, "context");
        XbU7b.eszJ2B0a.eLbhX59K().sendCustomEventWithMap(event, gaMap, context);
    }

    public final void zPJpxWz(Context context, String gtM_EVENT_ACTION_BROWSE_PLAN) {
        Intrinsics.checkNotNullParameter(gtM_EVENT_ACTION_BROWSE_PLAN, "gtM_EVENT_ACTION_BROWSE_PLAN");
        XbU7b.eszJ2B0a.eLbhX59K().sendOpenScreenEvent(context, gtM_EVENT_ACTION_BROWSE_PLAN);
    }
}
