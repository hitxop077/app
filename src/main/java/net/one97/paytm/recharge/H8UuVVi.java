package net.one97.paytm.recharge;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.paytm.network.utils.RedirectTrail;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.Mxizm49z;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.common.entity.CJRItem;
import net.one97.paytm.common.entity.shopping.CJRCartProduct;
import net.one97.paytm.common.entity.shopping.CJRGridProduct;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJRParcelTrackingInfo;
import net.one97.paytm.recharge.model.utility.CJRUtilityVariantV2;
import net.one97.paytm.recharge.ordersummary.activity.CJRBaseOrderSummaryActivity;
import net.one97.paytm.utils.CWlPQz9u;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class H8UuVVi implements Pl.RFQ3AA8 {
    public void aXYSYCVY(String gtmEventRechargeMobileNumberEntered, String screenName, String gtmKeyMobileNum, String txtMobileNumber, Context activity) {
        Intrinsics.checkNotNullParameter(gtmEventRechargeMobileNumberEntered, "gtmEventRechargeMobileNumberEntered");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(gtmKeyMobileNum, "gtmKeyMobileNum");
        Intrinsics.checkNotNullParameter(txtMobileNumber, "txtMobileNumber");
        Intrinsics.checkNotNullParameter(activity, "activity");
        net.one97.paytm.gtm.LNd998w.oG3PNj(gtmEventRechargeMobileNumberEntered, screenName, gtmKeyMobileNum, txtMobileNumber, activity);
    }

    public void bsO5Vo(Context context, String feeCategory, String exploreCollegesClicked, String str, String str2, String str3, String feeScreenName, String feeVerticalName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(feeCategory, "feeCategory");
        Intrinsics.checkNotNullParameter(exploreCollegesClicked, "exploreCollegesClicked");
        Intrinsics.checkNotNullParameter(feeScreenName, "feeScreenName");
        Intrinsics.checkNotNullParameter(feeVerticalName, "feeVerticalName");
        net.one97.paytm.gtm.LNd998w.tLvuDX9(context, feeCategory, exploreCollegesClicked, str, str2, str3, feeScreenName, feeVerticalName);
    }

    public void c1pvtY(String str, String category, boolean z10, String amount, String referrer, Context context, ArrayList arrayList, String categoryIdMap) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(amount, "amount");
        Intrinsics.checkNotNullParameter(referrer, "referrer");
        Intrinsics.checkNotNullParameter(categoryIdMap, "categoryIdMap");
        net.one97.paytm.gtm.LNd998w.n40GqHTQ(str, category, z10, amount, referrer, context, arrayList, categoryIdMap);
    }

    public void dUI84(String gtmEventCouponProceed, String gtmKeyScreenCoupon, Activity ajrCoupons) {
        Intrinsics.checkNotNullParameter(gtmEventCouponProceed, "gtmEventCouponProceed");
        Intrinsics.checkNotNullParameter(gtmKeyScreenCoupon, "gtmKeyScreenCoupon");
        Intrinsics.checkNotNullParameter(ajrCoupons, "ajrCoupons");
        net.one97.paytm.gtm.LNd998w.pwNLHN6(gtmEventCouponProceed, gtmKeyScreenCoupon, ajrCoupons);
    }

    public void eImdmIyv(Context context, CJROrderSummary mOrderSummary) {
        Intrinsics.checkNotNullParameter(mOrderSummary, "mOrderSummary");
        net.one97.paytm.gtm.LNd998w.ueK9oLv(context, mOrderSummary);
    }

    public void eLbhX59K(String event, Map gaMap, Context context) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(gaMap, "gaMap");
        Intrinsics.checkNotNullParameter(context, "context");
        net.one97.paytm.gtm.LNd998w.jwHWK(event, gaMap, context);
    }

    public void eTQUrp(Context cjrBaseOrderSummaryActivity, CJRHomePageItem cJRHomePageItem, int i10, String str, String str2, HashMap hashMap) {
        Intrinsics.checkNotNullParameter(cjrBaseOrderSummaryActivity, "cjrBaseOrderSummaryActivity");
        Intrinsics.checkNotNullParameter(hashMap, "hashMap");
        net.one97.paytm.gtm.LNd998w.vZ7b2(cjrBaseOrderSummaryActivity, cJRHomePageItem, i10, str, str2, hashMap);
    }

    public void eszJ2B0a(Context context, String actioN_CREDIT_CARD_ENTER_SIX_DIGIT, String label, String str) {
        Intrinsics.checkNotNullParameter(actioN_CREDIT_CARD_ENTER_SIX_DIGIT, "actioN_CREDIT_CARD_ENTER_SIX_DIGIT");
        Intrinsics.checkNotNullParameter(label, "label");
        net.one97.paytm.gtm.LNd998w.nZaGFW(context, actioN_CREDIT_CARD_ENTER_SIX_DIGIT, label, str);
    }

    public void ivfTYNl(CJRItem cJRItem, Map map, String gtM_EVENT_RECHARGE_UTILITY_SCREEN_LOADED, Context context) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(gtM_EVENT_RECHARGE_UTILITY_SCREEN_LOADED, "gtM_EVENT_RECHARGE_UTILITY_SCREEN_LOADED");
        net.one97.paytm.gtm.LNd998w.o2Yc6s8(cJRItem, map, gtM_EVENT_RECHARGE_UTILITY_SCREEN_LOADED, context);
    }

    public void jAM6dcNA(Context context, CJROrderSummary cJROrderSummary, CJRParcelTrackingInfo cJRParcelTrackingInfo, String str, boolean z10, String str2, String categoryIdMap, long j10) {
        Intrinsics.checkNotNullParameter(categoryIdMap, "categoryIdMap");
        net.one97.paytm.gtm.LNd998w.iqeJCB(context, cJROrderSummary, cJRParcelTrackingInfo, str, z10, str2, categoryIdMap, j10);
    }

    public void mK94T(Context ajrCouponsActivityV8, CJRGridProduct gridProduct, int i10, String categoryName, String screenName) {
        Intrinsics.checkNotNullParameter(ajrCouponsActivityV8, "ajrCouponsActivityV8");
        Intrinsics.checkNotNullParameter(gridProduct, "gridProduct");
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        net.one97.paytm.gtm.LNd998w.i8UtiT(ajrCouponsActivityV8, gridProduct, i10, categoryName, screenName);
    }

    public void mTWLV(Activity ajrDevotionDetailTabActivity, String s10, String s11, String institutionName) {
        Intrinsics.checkNotNullParameter(ajrDevotionDetailTabActivity, "ajrDevotionDetailTabActivity");
        Intrinsics.checkNotNullParameter(s10, "s");
        Intrinsics.checkNotNullParameter(s11, "s1");
        Intrinsics.checkNotNullParameter(institutionName, "institutionName");
        net.one97.paytm.gtm.LNd998w.r1Qlf(ajrDevotionDetailTabActivity, s10, s11, institutionName);
    }

    public void n84TFkA9(Context context, boolean z10, CJROrderSummary cJROrderSummary, String str, String categoryIdMap) {
        Intrinsics.checkNotNullParameter(categoryIdMap, "categoryIdMap");
        net.one97.paytm.gtm.LNd998w.leZeY(context, z10, cJROrderSummary, str, categoryIdMap);
    }

    public void nyeBEo(boolean z10, boolean z11, String subVertical, Context context, String serviceType, String eventMessageText) {
        Intrinsics.checkNotNullParameter(subVertical, "subVertical");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(serviceType, "serviceType");
        Intrinsics.checkNotNullParameter(eventMessageText, "eventMessageText");
        net.one97.paytm.gtm.LNd998w.lLajV96G(z10, z11, subVertical, context, serviceType, eventMessageText);
    }

    public void oZ7qYn(String event, String gtM_EVENT_CREDIT_CARD_NUMBER_FILED_RE_CLICKED, Context context) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(gtM_EVENT_CREDIT_CARD_NUMBER_FILED_RE_CLICKED, "gtM_EVENT_CREDIT_CARD_NUMBER_FILED_RE_CLICKED");
        Intrinsics.checkNotNullParameter(context, "context");
        net.one97.paytm.gtm.LNd998w.xAepMXB(event, gtM_EVENT_CREDIT_CARD_NUMBER_FILED_RE_CLICKED, context);
    }

    public void osx7Pl0E(CJRItem cJRItem, Map map, String gtM_EVENT_RECHARGE_UTILITY_SCREEN_LOADED, FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(gtM_EVENT_RECHARGE_UTILITY_SCREEN_LOADED, "gtM_EVENT_RECHARGE_UTILITY_SCREEN_LOADED");
        net.one97.paytm.gtm.LNd998w.o2Yc6s8(cJRItem, map, gtM_EVENT_RECHARGE_UTILITY_SCREEN_LOADED, fragmentActivity);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void oyaOvpOs(CJRGridProduct mPopUpCoupon, int i10, Context ajrCouponsActivityV8, String screenName, Void r10, String category) {
        Intrinsics.checkNotNullParameter(mPopUpCoupon, "mPopUpCoupon");
        Intrinsics.checkNotNullParameter(ajrCouponsActivityV8, "ajrCouponsActivityV8");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(category, "category");
        net.one97.paytm.gtm.LNd998w.tF6en9aP(mPopUpCoupon, i10, ajrCouponsActivityV8, screenName, (CJRItem) r10, category);
    }

    public void q1ORKN(String gtmEventApplyClickedWallet, String gtmKeyPromoCode, String toString, String gtmKeyScreenWallet, Activity ajrCoupons) {
        Intrinsics.checkNotNullParameter(gtmEventApplyClickedWallet, "gtmEventApplyClickedWallet");
        Intrinsics.checkNotNullParameter(gtmKeyPromoCode, "gtmKeyPromoCode");
        Intrinsics.checkNotNullParameter(toString, "toString");
        Intrinsics.checkNotNullParameter(gtmKeyScreenWallet, "gtmKeyScreenWallet");
        Intrinsics.checkNotNullParameter(ajrCoupons, "ajrCoupons");
        net.one97.paytm.gtm.LNd998w.ixFdeR(gtmEventApplyClickedWallet, gtmKeyPromoCode, toString, gtmKeyScreenWallet, ajrCoupons);
    }

    public void qLLw0g(CJRUtilityVariantV2 cjrUtilityVariantV2, Context mContext, int i10) {
        Intrinsics.checkNotNullParameter(cjrUtilityVariantV2, "cjrUtilityVariantV2");
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        net.one97.paytm.gtm.LNd998w.pjLCAo(cjrUtilityVariantV2, mContext, i10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void rJCQt16(Context context, List list, String s10, String str, String screenName, int i10, String s11, String s12, Void r10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(s10, "s");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(s11, "s1");
        Intrinsics.checkNotNullParameter(s12, "s2");
        net.one97.paytm.gtm.LNd998w.pe41HzYS(context, list, s10, str, screenName, i10, s11, s12, (Map) r10);
    }

    public void rjljd6i(String gtmEventDealsImpression, HashMap map, Activity mActivity) {
        Intrinsics.checkNotNullParameter(gtmEventDealsImpression, "gtmEventDealsImpression");
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(mActivity, "mActivity");
        net.one97.paytm.gtm.LNd998w.rxiMtKDl(gtmEventDealsImpression, map, mActivity);
    }

    public void rtsRj(FragmentActivity fragmentActivity, String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        net.one97.paytm.gtm.LNd998w.yRR2N(fragmentActivity, label);
    }

    public void sMxPLer(String coupons, String str, Context context) {
        Intrinsics.checkNotNullParameter(coupons, "coupons");
        Intrinsics.checkNotNullParameter(context, "context");
        net.one97.paytm.gtm.LNd998w.wsnPLH(coupons, str, context);
    }

    @Override // Pl.RFQ3AA8
    public void sendAppsFlyerPurchaseEvent(String str, String str2, String str3, String str4, String str5, ArrayList arrayList, String str6, String str7, String str8) {
        CWlPQz9u.qLLw0g(CWlPQz9u.eszJ2B0a, CJRJarvisApplication.INSTANCE.aXYSYCVY(), str, str2, str3, str4, str5, arrayList, str6, str7, str8, null, RedirectTrail.MAX_SERIALIZED_LEN, null);
    }

    @Override // Pl.RFQ3AA8
    public void sendCheckOutGTMEvent(ArrayList arrayList, Context context, int i10, String category, boolean z10) {
        Intrinsics.checkNotNullParameter(category, "category");
        net.one97.paytm.gtm.LNd998w.pv6OM(arrayList, context, i10, category, z10);
    }

    @Override // Pl.RFQ3AA8
    public void sendCreditCardEvent(Context context, String gtM_EVENT_CREDIT_CARD_NUMBER_FILED_RE_CLICKED, String s10) {
        Intrinsics.checkNotNullParameter(gtM_EVENT_CREDIT_CARD_NUMBER_FILED_RE_CLICKED, "gtM_EVENT_CREDIT_CARD_NUMBER_FILED_RE_CLICKED");
        Intrinsics.checkNotNullParameter(s10, "s");
        net.one97.paytm.gtm.LNd998w.rE2D9ww(context, gtM_EVENT_CREDIT_CARD_NUMBER_FILED_RE_CLICKED, s10);
    }

    @Override // Pl.RFQ3AA8
    public void sendCustomEventWithMap(String event, HashMap gaMap, Context context) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(gaMap, "gaMap");
        Intrinsics.checkNotNullParameter(context, "context");
        net.one97.paytm.gtm.LNd998w.jwHWK(event, gaMap, context);
    }

    @Override // Pl.RFQ3AA8
    public void sendCustomGTMEvents(Context context, String category, String action, String label, String value, String screenName, String verticalId) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(verticalId, "verticalId");
        net.one97.paytm.gtm.LNd998w.tV9jQB5(context, category, action, label, value, screenName, verticalId);
    }

    @Override // Pl.RFQ3AA8
    public void sendCustomRechargeEvent(HashMap map, Context context) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(context, "context");
        net.one97.paytm.gtm.LNd998w.elpzZmY(map, context);
    }

    @Override // Pl.RFQ3AA8
    public void sendGTMAddToCartTagRechargeAndBillPayment(CJRCartProduct cJRCartProduct, Context mBaseActivity, String str, String gtM_KEY_SCREEN_CART_SCREEN) {
        Intrinsics.checkNotNullParameter(mBaseActivity, "mBaseActivity");
        Intrinsics.checkNotNullParameter(gtM_KEY_SCREEN_CART_SCREEN, "gtM_KEY_SCREEN_CART_SCREEN");
        net.one97.paytm.gtm.LNd998w.k3b39g5(cJRCartProduct, mBaseActivity, str, gtM_KEY_SCREEN_CART_SCREEN);
    }

    @Override // Pl.RFQ3AA8
    public void sendImpressionEventForWidgets(CJRHomePageItem product, int i10, String layoutType, String mchildSiteId, Context context, String gaKey, String widgetType) {
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        Intrinsics.checkNotNullParameter(mchildSiteId, "mchildSiteId");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(gaKey, "gaKey");
        Intrinsics.checkNotNullParameter(widgetType, "widgetType");
        net.one97.paytm.gtm.LNd998w.eS7gMnr(product, i10, layoutType, mchildSiteId, context, gaKey, widgetType);
    }

    @Override // Pl.RFQ3AA8
    public void sendImpsCustomEvent(Context context, String str, String str2, String str3) {
        net.one97.paytm.gtm.LNd998w.pCNha(context, str, str2, str3);
    }

    @Override // Pl.RFQ3AA8
    public void sendOpenScreenEvent(Context context, String gtM_EVENT_ACTION_BROWSE_PLAN) {
        Intrinsics.checkNotNullParameter(gtM_EVENT_ACTION_BROWSE_PLAN, "gtM_EVENT_ACTION_BROWSE_PLAN");
        net.one97.paytm.gtm.LNd998w.hdY4U1I(context, gtM_EVENT_ACTION_BROWSE_PLAN);
    }

    @Override // Pl.RFQ3AA8
    public void sendOrderDetails(String verticalLabel, boolean z10, Context activity, String categoryIdMap, String str) {
        Intrinsics.checkNotNullParameter(verticalLabel, "verticalLabel");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(categoryIdMap, "categoryIdMap");
        net.one97.paytm.gtm.LNd998w.pRC4y(verticalLabel, z10, activity, categoryIdMap, str);
    }

    @Override // Pl.RFQ3AA8
    public void sendPaytmAssistGAEvents(CJROrderSummary cJROrderSummary, Mxizm49z mPaytmAssistGAEventsData, CJRBaseOrderSummaryActivity cjrBaseOrderSummaryActivity) {
        Intrinsics.checkNotNullParameter(mPaytmAssistGAEventsData, "mPaytmAssistGAEventsData");
        Intrinsics.checkNotNullParameter(cjrBaseOrderSummaryActivity, "cjrBaseOrderSummaryActivity");
        net.one97.paytm.gtm.LNd998w.vY04b(cJROrderSummary, mPaytmAssistGAEventsData, cjrBaseOrderSummaryActivity);
    }

    @Override // Pl.RFQ3AA8
    public void sendPromotionClick(CJRHomePageItem cJRHomePageItem, Context cjrBaseOrderSummaryActivity, int i10, String s10, String s11) {
        Intrinsics.checkNotNullParameter(cjrBaseOrderSummaryActivity, "cjrBaseOrderSummaryActivity");
        Intrinsics.checkNotNullParameter(s10, "s");
        Intrinsics.checkNotNullParameter(s11, "s1");
        net.one97.paytm.gtm.LNd998w.p5ixf7A(cJRHomePageItem, cjrBaseOrderSummaryActivity, i10, s10, s11, "");
    }

    public void uTIfLNK0(Context ajrBrowsePlanActivity, String eventCategory, String gtmEventRechargesBrowsePlanTabClicked, String mScreenName, String toString) {
        Intrinsics.checkNotNullParameter(ajrBrowsePlanActivity, "ajrBrowsePlanActivity");
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        Intrinsics.checkNotNullParameter(gtmEventRechargesBrowsePlanTabClicked, "gtmEventRechargesBrowsePlanTabClicked");
        Intrinsics.checkNotNullParameter(mScreenName, "mScreenName");
        Intrinsics.checkNotNullParameter(toString, "toString");
        net.one97.paytm.gtm.LNd998w.yeAakhkZ(ajrBrowsePlanActivity, eventCategory, gtmEventRechargesBrowsePlanTabClicked, mScreenName, toString);
    }

    public void uYRSwDm(Context activity, String gtmRechargeCategory, String gtmEventAddNewAutomaticClicked, String s10) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(gtmRechargeCategory, "gtmRechargeCategory");
        Intrinsics.checkNotNullParameter(gtmEventAddNewAutomaticClicked, "gtmEventAddNewAutomaticClicked");
        Intrinsics.checkNotNullParameter(s10, "s");
        net.one97.paytm.gtm.LNd998w.nCkWf(activity, gtmRechargeCategory, gtmEventAddNewAutomaticClicked, s10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void yxejkub(CJRGridProduct mPopUpCoupon, int i10, Context ajrCouponsActivityV8, String screenName, Void r10, String category) {
        Intrinsics.checkNotNullParameter(mPopUpCoupon, "mPopUpCoupon");
        Intrinsics.checkNotNullParameter(ajrCouponsActivityV8, "ajrCouponsActivityV8");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(category, "category");
        net.one97.paytm.gtm.LNd998w.kuaYnerb(mPopUpCoupon, i10, ajrCouponsActivityV8, screenName, (CJRItem) r10, category);
    }

    public void zDWsfFRp(String str, Map map, String gtM_EVENT_RECHARGE_UTILITY_SCREEN_LOADED, Context context) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(gtM_EVENT_RECHARGE_UTILITY_SCREEN_LOADED, "gtM_EVENT_RECHARGE_UTILITY_SCREEN_LOADED");
        net.one97.paytm.gtm.LNd998w.pfHToxF(str, map, gtM_EVENT_RECHARGE_UTILITY_SCREEN_LOADED, context);
    }

    public void zPJpxWz(CJRUtilityVariantV2 utilityVariantV2, FragmentActivity activity, int i10, String gtmDevotionScreenName) {
        Intrinsics.checkNotNullParameter(utilityVariantV2, "utilityVariantV2");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(gtmDevotionScreenName, "gtmDevotionScreenName");
        net.one97.paytm.gtm.LNd998w.k85yoboL(utilityVariantV2, activity, i10, gtmDevotionScreenName);
    }
}
