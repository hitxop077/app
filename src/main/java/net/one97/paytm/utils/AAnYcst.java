package net.one97.paytm.utils;

import com.paytm.paymentsettings.merchantSubscriptions.view.ActiveSubscriptionActivity;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import net.one97.paytm.AJREmbedWebView;
import net.one97.paytm.AJROrderSummaryActivity;
import net.one97.paytm.AJRWebViewActivity;
import net.one97.paytm.DeeplinkDeciderActivity;
import net.one97.paytm.auth.activity.AJRAuthActivity;
import net.one97.paytm.finance.FinanceInitActivity;
import net.one97.paytm.landingpage.activity.AJRMainActivity;
import net.one97.paytm.moneytransfer.collect.view.activity.PaymentReqActivity;
import net.one97.paytm.moneytransfer.eas.view.activity.MTLinkAccountActivity;
import net.one97.paytm.recharge.common.activity.AJRRechargeUtilityActivity;
import net.one97.paytm.savedPaymentItem.AJRSavedPaymentActivity;
import net.one97.paytm.scanner.activity.PaySendActivityV2;
import net.one97.paytm.upi.onboarding.registration.view.UpiLandingPageActivity;
import net.one97.paytm.upi.transaction.referral.UpiReferralActivity;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class AAnYcst {
    public static final Map aXYSYCVY;
    public static final int eLbhX59K;
    public static final AAnYcst eszJ2B0a = new AAnYcst();

    static {
        HashMap map = new HashMap();
        map.put("homepage", AJRMainActivity.class.getName());
        map.put("mobile_prepaid", AJRRechargeUtilityActivity.class.getName());
        map.put("mobile_postpaid", AJRRechargeUtilityActivity.class.getName());
        map.put(p497q7.SFMiYa.URL_TYPE_DATACARD_PREPAID_1, AJRRechargeUtilityActivity.class.getName());
        map.put(p497q7.SFMiYa.URL_TYPE_DATACARD_POSTPAID_1, AJRRechargeUtilityActivity.class.getName());
        map.put("mobile-prepaid", AJRRechargeUtilityActivity.class.getName());
        map.put("mobile-postpaid", AJRRechargeUtilityActivity.class.getName());
        map.put(p497q7.SFMiYa.URL_TYPE_DATACARD_PREPAID_2, AJRRechargeUtilityActivity.class.getName());
        map.put(p497q7.SFMiYa.URL_TYPE_DATACARD_POSTPAID_2, AJRRechargeUtilityActivity.class.getName());
        map.put("dth", AJRRechargeUtilityActivity.class.getName());
        map.put("DTH", AJRRechargeUtilityActivity.class.getName());
        map.put(p497q7.SFMiYa.URL_TYPE_TOLLCARD, AJRRechargeUtilityActivity.class.getName());
        map.put("challan", AJRRechargeUtilityActivity.class.getName());
        map.put("utility", AJRRechargeUtilityActivity.class.getName());
        map.put(p497q7.SFMiYa.URL_TYPE_CREDIT_CARD, AJRRechargeUtilityActivity.class.getName());
        map.put("embed", AJREmbedWebView.class.getName());
        map.put("ae_embed", AJREmbedWebView.class.getName());
        map.put(p497q7.SFMiYa.URL_TYPE_MP_EMBED, AJRWebViewActivity.class.getName());
        map.put("external", "");
        map.put("updates", ItX6BnZf.eszJ2B0a().getName());
        map.put("order_summary", AJROrderSummaryActivity.class.getName());
        map.put(p497q7.SFMiYa.URL_TYPE_MOVIE_ORDER_SUMMARY, HUwff.ivfTYNl());
        map.put(p497q7.SFMiYa.URL_TYPE_EVENT_ORDER_SUMMARY, HUwff.eszJ2B0a());
        map.put("cash_wallet", PaySendActivityV2.class.getName());
        map.put("mall", AJRMainActivity.class.getName());
        map.put(p497q7.SFMiYa.URL_TYPE_WXGOLD, FinanceInitActivity.class.getName());
        map.put(p497q7.SFMiYa.URL_TYPE_DIGITAL_GOLD_SIP, FinanceInitActivity.class.getName());
        map.put("gold-passbook", FinanceInitActivity.class.getName());
        map.put(p497q7.SFMiYa.URL_TYPE_GOLD_GIFT, FinanceInitActivity.class.getName());
        map.put(p497q7.SFMiYa.URL_TYPE_GOLD, FinanceInitActivity.class.getName());
        map.put("paytm-postpaid", FinanceInitActivity.class.getName());
        map.put(p497q7.SFMiYa.URL_TYPE_WEEX_URL, Wl27nX2.q1ORKN());
        map.put("saved_card", AJRSavedPaymentActivity.class.getName());
        map.put(p497q7.SFMiYa.URL_TYPE_ADD_CARD, AJRSavedPaymentActivity.class.getName());
        map.put(p497q7.SFMiYa.URL_TYPE_PRIMARY_HOMEPAGE, AJRMainActivity.class.getName());
        map.put("open", AJRMainActivity.class.getName());
        map.put(p497q7.SFMiYa.URL_TYPE_MOVIETICKET, HUwff.ivfTYNl());
        map.put(p497q7.SFMiYa.URL_TYPE_MOVIE_PASS, HUwff.ivfTYNl());
        map.put(p497q7.SFMiYa.URL_TYPE_IMAXPAGE, HUwff.ivfTYNl());
        map.put(p497q7.SFMiYa.URL_TYPE_UPCOMING_MOVIES, HUwff.ivfTYNl());
        map.put(p497q7.SFMiYa.URL_TYPE_MOVIES_SHOW_TIME, HUwff.ivfTYNl());
        map.put(p497q7.SFMiYa.URL_TYPE_MOVIES_GROUPING, HUwff.ivfTYNl());
        map.put(p497q7.SFMiYa.URL_TYPE_MOVIES_CONTENT, HUwff.ivfTYNl());
        map.put(p497q7.SFMiYa.URL_TYPE_MOVIES_SEAT_LAYOUT, HUwff.ivfTYNl());
        try {
            map.put(p497q7.SFMiYa.URL_TYPE_CONTACT_US, Class.forName(net.one97.paytm.deeplink.AAnYcst.osx7Pl0E()).getName());
        } catch (ClassNotFoundException e10) {
            e10.getMessage();
        }
        map.put("events", HUwff.eLbhX59K());
        map.put("signin_profile", AJRAuthActivity.class.getName());
        map.put(p497q7.SFMiYa.URL_TYPE_POSTORDER_FB, HUwff.ivfTYNl());
        map.put(p497q7.SFMiYa.URL_TYPE_ACTIVE_SUBSCRIPTION, ActiveSubscriptionActivity.class.getName());
        map.put(p497q7.SFMiYa.URL_TYPE_MANAGE_BENEFICIARY, DeeplinkDeciderActivity.class.getName());
        map.put("freemovie", HUwff.ivfTYNl());
        try {
            map.put("cst", Class.forName(net.one97.paytm.deeplink.AAnYcst.ivfTYNl()).getName());
            map.put(p497q7.SFMiYa.URL_TYPE_CST_ALL, Class.forName(net.one97.paytm.deeplink.AAnYcst.dUI84()).getName());
            map.put(p497q7.SFMiYa.URL_TYPE_CST_NEW_FLOW, Class.forName(net.one97.paytm.deeplink.AAnYcst.osx7Pl0E()).getName());
        } catch (ClassNotFoundException e11) {
            e11.getMessage();
        }
        map.put("video", HUwff.osx7Pl0E());
        map.put(p497q7.SFMiYa.URL_TYPE_UPI_PASSBOOK, PaymentReqActivity.class.getName());
        map.put(p497q7.SFMiYa.URL_TYPE_UPI_LANDING, UpiLandingPageActivity.class.getName());
        map.put(p497q7.SFMiYa.URL_TYPE_UPI_REFERRAL, UpiReferralActivity.class.getName());
        try {
            map.put(p497q7.SFMiYa.URL_TYPE_CST_NEW_FLOW, Class.forName(net.one97.paytm.deeplink.AAnYcst.osx7Pl0E()).getName());
        } catch (ClassNotFoundException e12) {
            e12.getMessage();
        }
        map.put("viewLinkedBanks", MTLinkAccountActivity.class.getName());
        map.put("linkBank", MTLinkAccountActivity.class.getName());
        map.put("login", AJRAuthActivity.class.getName());
        map.put(p497q7.SFMiYa.URL_TYPE_REFERRAL_SCREEN, Wl27nX2.eLbhX59K());
        map.put(p497q7.SFMiYa.URL_TYPE_TRAVEL_BUDDY, Wl27nX2.eLbhX59K());
        map.put("referral", Wl27nX2.zDWsfFRp());
        map.put("vibe", ItX6BnZf.eszJ2B0a().getName());
        try {
            map.put(p497q7.SFMiYa.URL_TYPE_NEWS_DETAILS, Class.forName("net.one97.paytm.landingpage.activity.AJRInboxNewsWebView").getName());
        } catch (ClassNotFoundException e13) {
            e13.getMessage();
        }
        aXYSYCVY = Collections.unmodifiableMap(map);
        eLbhX59K = 8;
    }

    public final Map eszJ2B0a() {
        return aXYSYCVY;
    }
}
