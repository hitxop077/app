package p360lm;

import Ac.RFQ3AA8;
import Ql.AAnYcst;
import android.content.Context;
import android.text.TextUtils;
import com.appsflyer.AFInAppEventType;
import com.paytmbank.walletnew.utilitycommon.GAConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.common.entity.CJRRechargeCart;
import net.one97.paytm.common.entity.recharge.CJRRechargePayment;
import net.one97.paytm.common.entity.shopping.CJRCart;
import net.one97.paytm.common.entity.shopping.CJRCategoryMap;
import net.one97.paytm.common.entity.shopping.CJROrderSummary;
import net.one97.paytm.common.entity.shopping.CJROrderSummaryProductDetail;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.recharge.common.utils.JQAVH;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFConstants;
import p012a8.QSF.unxpZGuGQEiNMG;
import p298jm.Bv3FS;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class GU39Hcg implements Bv3FS {
    public String gmzPK;
    public final Context njNibPNp;
    public String vo5p9AUA;
    public boolean zYD7SXW6;
    public static final MY3jR xINpNt2d = new MY3jR(null);
    public static final String fdmP9GD = "summary";
    public static final String vskcqLTQ = "ff_checked_default";
    public static final String pz7TsV = "ff_unchecked_default";
    public static final String dNE3s = "ff_checked_manual";
    public static final String i2VlO = "ff_unchecked_manual";
    public static final String zigsCJW = "fast_forward_shown";
    public static final String ca3iT = "Default State - Toggle ";
    public static final String bBHqyf = "on";
    public static final String xnFvJEz = "off";
    public static final String cOkM2 = "with_coupon";
    public static final String sRtu3PUY = "with_promo";
    public static final String ytgMq = "with_coupon_promo";
    public static final String lw3QOa = "summary_page_loaded_payment_success";
    public static final String qLTwSRg = "summary_page_loaded_payment_failed";
    public static final String kEFka3 = "summary_page_loaded_payment_inprocess";
    public static final String nhkrxQ = "order_successful";
    public static final String gzG2nSGx = RFQ3AA8.GTM_EVENT_ACTION_ORDER_UNSUCCESSFUL;
    public static final String aunfN = "order_inprocess";
    public static final String lxTJQA = "html_botttom_sheet_cta_clicked";
    public static final String c7YX1WU9 = "view_subscription_cta_clicked";
    public static final String unpHX = "hard_refresh_cta_clicked";
    public static final String jac3rpKK = "help_text_clicked";
    public static final String egwiL = "pos_why_processing_clicked";
    public static final String hPPIn = "why_processing_bottom_sheet_closed";
    public static final String tEbMphw = "payment_not_reflecting_clicked";
    public static final String vzUOf = "payment_not_reflecting_bottom_sheet_closed";
    public static final String tsE7SX = "know_more_bottom_sheet_closed";
    public static final String rNBr2J6 = SDKConstants.CROSS_BUTTON;
    public static final String gWHlGdCk = "passive_area";
    public static final String mmRtg = "okay_got_it";
    public static final String iAc5tE = "click_bank_helpline_number";
    public static final String jjhZYMmG = "POS_TAT_loaded";
    public static final String xDFeab8G = unxpZGuGQEiNMG.MyovOfRJz;
    public static final String kTQyJgB = "Landing";
    public static final String qfNLGfG = SFMiYa.EVENT_SETTINGS;
    public static final String iKLSkMU1 = "Amount";
    public static final String pl7gz = "Chat";
    public static final String dUMDR3 = "recents_CTA_clicked";
    public static final String utI2b6 = "recents_card_CTA_crossed";
    public static final String qIFPdAS = "recents_card_CTA_action_selected";
    public static final String rIHX3 = "contact_sync_widget_visibile";
    public static final String rVVCuD = "contact_sync_permission_clicked";
    public static final String jG3Kcwxd = "contact_privacy_policy_clicked";
    public static final String pLwVUFgf = "operator_selection_screen_load";
    public static final String x7Pg0Y = "Amount";
    public static final String lMYBjm1Z = "no amount";
    public static final String fhDfH = SDKConstants.GA_YES;
    public static final String xKNXp = SDKConstants.GA_NO;
    public static final String w8CBmK = "mnp fail";
    public static final String yTL1Gt = "change operator banner";
    public static final String cYUiV = "enrich pop";
    public static final String v89owQ = "browse_plan_loaded";
    public static final String pJRO5 = "change_plan_clicked";
    public static final String t6vEnjR = GAConstants.SETTING_CLICKED;
    public static final String gCEutX = "failed";
    public static final String fuOP47Cb = "Custom entry";
    public static final String rpQQ1bZ = "plan listing";
    public static final String j22Ow9vN = "Search contact";
    public static final String e6J7pX = "scroll contact";
    public static final String n9X1Hwmn = "my number";
    public static final String fUgw8K = SFMiYa.PREF_RECENTS;
    public static final String vuQglJb = "mynumber";
    public static final String iSYsk6K = "prefilled";
    public static final String p6iT88D = "mobile_number_entered";
    public static final String wF4dOnYr = "recharge_pending_prompt_displayed";
    public static final String mMP995 = "recharge_pending_prompt_action";
    public static final String v5dmPkk = "Confirm";
    public static final String qOG2riO = "Cancel";
    public static final String b1ifR025 = "balance_shown";
    public static final String jLPNJQ = "checkbalance_cta_shown";
    public static final String x1WJE9FH = "checkbalance_cta_clicked";
    public static final String vdTItb1 = "_clicked";
    public static final String cVvgdo = "_shown";
    public static final String d2pAT = "_not_shown";
    public static final String cb8NZGY = "recents_see_all";
    public static final String kZTVc = "_prefilled";
    public static final String jMJwZ = "add_new";
    public static final String uvpAZ = "recents_payments";
    public static final String v8p4FNN = SFMiYa.PREF_RECENTS;
    public static final String xcLzV = "radio_button";
    public static final String dJso1 = "browse_plan";
    public static final String sKXAQ1t = "operator_logo";
    public static final String nQhc4EwB = RFQ3AA8.GTM_KEY_BUS_OPERATOR_NAME;
    public static final String gYrer6 = "browse_plan";
    public static final String i1TWm = "amount_screen";
    public static final String pShAnnp = GAConstants.APPLY_PROMO_CODE_CLICKED;
    public static final String pnM8H = "track_delivery_cta_clicked";
    public static final String rmtav5sj = "deeplink_cta_clicked";
    public static final String jbJcSKo = "split_bill_clicked";
    public static final String mC2esWGU = "enrich_change_operator_cross_clicked";
    public static final String s7zrvy2V = "_swipe";
    public static final String lCjgB6Qn = "_manage";
    public static final String fl0uGCpi = "phonebook";
    public static final String cVesuPTl = "mycontact";
    public static final String zmu1x = "index_tap";
    public static final String idA9qq = "Phonebook";
    public static final String jHUNSAOY = "_search_toggle";
    public static final String dq5uT66 = "_search_clicked";
    public static final String aYNvW = "numeric";
    public static final String pWVfDNv = "alphabetic";
    public static final String f6F84m = "operator_change_attempted";
    public static final String gTWZq6s = "circle_selection_screen_load";
    public static final String z8FYmQ = "user_proceeds_from_clp";
    public static final String mOqPmzTu = "circle_selection_search_clicked";
    public static final String oXeC8 = "order_failed";
    public static final String vjNfR5j = "offer_applied";
    public static final String jpIDt = "scroll";
    public static final String jm5yZfKh = "search";
    public static final String qg4zObi = jGfEYZZVjlBl.xDUPC;
    public static final String rezJjFJo = "Offer selected";
    public static final String baCZg = "applyoffers";
    public static final String bHQIPFRl = "event_label4";
    public static final String fhuc3 = "event_label5";
    public static final String ymaVJO = "event_label6";
    public static final String h8vFiYqL = "card_clicked";
    public static final String zJbzlQN = GAUtil.CTA_CLICKED;
    public static final String nZssKt = "amount_screen_loaded";
    public static final String mWpOmnr5 = "amount_autofetch";
    public static final String hbAvDA5 = "Last Recharge prefill";
    public static final String qH1ZRC = "auto";
    public static final String a3NdtE = RFQ3AA8.GTM_EVENT_GOLD_AMT_ENTRD_TYPE_MANUAL;
    public static final String ngYtJ1cC = "name";
    public static final String yfybksym = "number";
    public static final String loUCr = "recharge_this_number";
    public static final String ut8kMkOs = "10_digit_number_entered";
    public static final String rnrPz2FW = "phonebookcontact";
    public static final String ekiPo = "landing page";
    public static final String catQJwg = SFConstants.CLICK;
    public static final String fNlKEW8 = "swipe";
    public static final String k1LND7E1 = "view_plan_details_clicked";
    public static final String mEx3H = "ru_perf_recharge_click";
    public static final String lF33E = "ru_perf_recent_ready";
    public static final String wPmIc = "ru_perf_input_ready";
    public static final String dxmdhl6 = "ru_perf_ready_to_start_pg";
    public static final String oXxpXY = "ru_perf_on_checkout_response";

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String aXYSYCVY() {
            return GU39Hcg.rmtav5sj;
        }

        public final String bsO5Vo() {
            return GU39Hcg.rNBr2J6;
        }

        public final String c1pvtY() {
            return GU39Hcg.gWHlGdCk;
        }

        public final String dUI84() {
            return GU39Hcg.aunfN;
        }

        public final String eImdmIyv() {
            return GU39Hcg.xDFeab8G;
        }

        public final String eLbhX59K() {
            return GU39Hcg.unpHX;
        }

        public final String eTQUrp() {
            return GU39Hcg.fhuc3;
        }

        public final String eszJ2B0a() {
            return GU39Hcg.iAc5tE;
        }

        public final String ivfTYNl() {
            return GU39Hcg.tsE7SX;
        }

        public final String jAM6dcNA() {
            return GU39Hcg.pnM8H;
        }

        public final String mK94T() {
            return GU39Hcg.bHQIPFRl;
        }

        public final String mTWLV() {
            return GU39Hcg.jbJcSKo;
        }

        public final String n84TFkA9() {
            return GU39Hcg.hPPIn;
        }

        public final String oZ7qYn() {
            return GU39Hcg.nhkrxQ;
        }

        public final String osx7Pl0E() {
            return GU39Hcg.oXeC8;
        }

        public final String oyaOvpOs() {
            return GU39Hcg.egwiL;
        }

        public final String q1ORKN() {
            return GU39Hcg.kEFka3;
        }

        public final String qLLw0g() {
            return GU39Hcg.vzUOf;
        }

        public final String rJCQt16() {
            return GU39Hcg.jjhZYMmG;
        }

        public final String rjljd6i() {
            return GU39Hcg.gzG2nSGx;
        }

        public final String rtsRj() {
            return GU39Hcg.c7YX1WU9;
        }

        public final String sMxPLer() {
            return GU39Hcg.mmRtg;
        }

        public final String uTIfLNK0() {
            return GU39Hcg.lw3QOa;
        }

        public final String uYRSwDm() {
            return GU39Hcg.qLTwSRg;
        }

        public final String yxejkub() {
            return GU39Hcg.k1LND7E1;
        }

        public final String zDWsfFRp() {
            return GU39Hcg.lxTJQA;
        }

        public final String zPJpxWz() {
            return GU39Hcg.tEbMphw;
        }

        public MY3jR() {
        }
    }

    public GU39Hcg(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.njNibPNp = context;
        this.zYD7SXW6 = true;
    }

    public static /* synthetic */ void fk0tr(GU39Hcg gU39Hcg, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, int i10, Object obj8) {
        if ((i10 & 4) != 0) {
            obj3 = "";
        }
        if ((i10 & 8) != 0) {
            obj4 = "";
        }
        if ((i10 & 16) != 0) {
            obj5 = RFQ3AA8.POSTPAID_PREPAID_VERTICLE_NAME;
        }
        if ((i10 & 32) != 0) {
            obj6 = "";
        }
        if ((i10 & 64) != 0) {
            obj7 = "";
        }
        gU39Hcg.gA0EO(obj, obj2, obj3, obj4, obj5, obj6, obj7);
    }

    @Override // p298jm.Bv3FS
    public String fJF5ikJ(String str, String str2) {
        StringBuilder sb2 = new StringBuilder(fdmP9GD);
        if (!TextUtils.isEmpty(str)) {
            Intrinsics.checkNotNull(str);
            String lowerCase = new Regex("\\s+").replace(StringsKt.trim((CharSequence) str).toString(), "_").toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            sb2.append("_" + lowerCase);
        }
        if (!TextUtils.isEmpty(str2)) {
            Intrinsics.checkNotNull(str2);
            String lowerCase2 = new Regex("\\s+").replace(StringsKt.trim((CharSequence) str2).toString(), "_").toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            sb2.append("_" + lowerCase2);
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void gA0EO(Object eventCategory, Object eventAction, Object screenName, Object label, Object vertical, Object label2, Object label3) {
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        Intrinsics.checkNotNullParameter(eventAction, "eventAction");
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(vertical, "vertical");
        Intrinsics.checkNotNullParameter(label2, "label2");
        Intrinsics.checkNotNullParameter(label3, "label3");
        try {
            HashMap map = new HashMap();
            map.put("event_category", eventCategory);
            map.put("event_action", eventAction);
            map.put("screenName", screenName);
            map.put("event_label", label);
            if ((label2 instanceof String) && !TextUtils.isEmpty((CharSequence) label2)) {
                map.put("event_label2", label2);
            }
            if ((label3 instanceof String) && !TextUtils.isEmpty((CharSequence) label3)) {
                map.put("event_label3", label3);
            }
            map.put("user_id", Lx1jI.mdZSo(this.njNibPNp) != null ? Lx1jI.mdZSo(this.njNibPNp) : "");
            map.put("vertical_name", vertical);
            AAnYcst.eszJ2B0a.osx7Pl0E(map, this.njNibPNp);
        } catch (Throwable unused) {
        }
    }

    @Override // p298jm.Bv3FS
    public String getScreenName() {
        String str = this.vo5p9AUA;
        return str == null ? "" : str;
    }

    public final void jdF33N(CJRRechargeCart cJRRechargeCart, CJRRechargePayment cJRRechargePayment) {
        CJRCart cart;
        try {
            AAnYcst.eszJ2B0a.aXYSYCVY((cJRRechargeCart == null || (cart = cJRRechargeCart.getCart()) == null) ? null : cart.getCartItems(), this.njNibPNp, 1, RFQ3AA8.RECHARGE_ELECTRICITY_CATEGORY, false);
        } catch (Throwable unused) {
        }
    }

    @Override // p298jm.Bv3FS
    public void mK94T(String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        String lowerCase = new Regex("\\s+").replace(StringsKt.trim((CharSequence) screenName).toString(), "_").toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        this.vo5p9AUA = lowerCase;
    }

    @Override // p298jm.Bv3FS
    public void myMyVU(CJROrderSummary cJROrderSummary) {
        if (!this.zYD7SXW6 || cJROrderSummary == null) {
            return;
        }
        try {
            wtGiK9b(cJROrderSummary, AFInAppEventType.PURCHASE);
        } catch (Throwable unused) {
        }
    }

    @Override // p298jm.Bv3FS
    public void qCP0O(String str, String str2, String str3, String str4) {
        if (this.zYD7SXW6) {
            try {
                HashMap map = new HashMap();
                map.put("event_category", this.gmzPK);
                map.put("event_action", str);
                map.put("screenName", this.vo5p9AUA);
                map.put("event_label", str2);
                if (JQAVH.aXYSYCVY(str3)) {
                    map.put("event_label2", str3);
                }
                if (JQAVH.aXYSYCVY(str4)) {
                    map.put("event_label3", str4);
                }
                map.put("user_id", Lx1jI.mdZSo(this.njNibPNp) != null ? Lx1jI.mdZSo(this.njNibPNp) : "");
                map.put("vertical_name", RFQ3AA8.POSTPAID_PREPAID_VERTICLE_NAME);
                AAnYcst.eszJ2B0a.osx7Pl0E(map, this.njNibPNp);
            } catch (Throwable unused) {
            }
        }
    }

    @Override // p298jm.Bv3FS
    public void sVizei(String str, HashMap labelMap) {
        Intrinsics.checkNotNullParameter(labelMap, "labelMap");
        if (this.zYD7SXW6) {
            try {
                HashMap map = new HashMap();
                map.put("event_category", this.gmzPK);
                map.put("event_action", str);
                map.put("screenName", this.vo5p9AUA);
                map.putAll(labelMap);
                map.put("user_id", Lx1jI.mdZSo(this.njNibPNp) != null ? Lx1jI.mdZSo(this.njNibPNp) : "");
                map.put("vertical_name", RFQ3AA8.POSTPAID_PREPAID_VERTICLE_NAME);
                AAnYcst.eszJ2B0a.osx7Pl0E(map, this.njNibPNp);
            } catch (Throwable unused) {
            }
        }
    }

    @Override // p298jm.Bv3FS
    public void sendOpenScreenEvent(Context context, String screenName) {
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        if (this.zYD7SXW6) {
            try {
                AAnYcst.eszJ2B0a.zPJpxWz(context, screenName);
            } catch (Throwable unused) {
            }
        }
    }

    @Override // p298jm.Bv3FS
    public void sgCXktTD(String categoryName) {
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        String lowerCase = new Regex("\\s+").replace(StringsKt.trim((CharSequence) categoryName).toString(), "_").toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        this.gmzPK = lowerCase;
    }

    public final void wtGiK9b(CJROrderSummary cJROrderSummary, String str) {
        String string;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        Iterator<CJROrderedCart> it2 = cJROrderSummary.getOrderedCartList().iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            CJROrderedCart next = it2.next();
            if (next.getProductDetail() != null) {
                CJROrderSummaryProductDetail productDetail = next.getProductDetail();
                String strValueOf = String.valueOf(productDetail.getId());
                productDetail.setDiscountedPrice(next.getDiscountedPrice());
                ArrayList arrayList = (ArrayList) map.get(strValueOf);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    map.put(strValueOf, arrayList);
                }
                arrayList.add(productDetail);
                long merchantId = next.getMerchantId();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(merchantId);
                map2.put(strValueOf, sb2.toString());
            }
        }
        String id2 = cJROrderSummary.getId();
        ArrayList arrayList2 = new ArrayList();
        Set<String> setKeySet = map.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        String str2 = "";
        String string2 = "";
        String string3 = string2;
        String name = string3;
        for (String str3 : setKeySet) {
            ArrayList arrayList3 = (ArrayList) map.get(str3);
            if (arrayList3 == null || arrayList3.size() <= 0) {
                string = str2;
            } else {
                Object obj = arrayList3.get(0);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                CJROrderSummaryProductDetail cJROrderSummaryProductDetail = (CJROrderSummaryProductDetail) obj;
                int size = arrayList3.size();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(size);
                string2 = sb3.toString();
                long id3 = cJROrderSummaryProductDetail.getId();
                StringBuilder sb4 = new StringBuilder();
                sb4.append(id3);
                string3 = sb4.toString();
                name = cJROrderSummaryProductDetail.getName();
                double discountedPrice = cJROrderSummaryProductDetail.getDiscountedPrice();
                StringBuilder sb5 = new StringBuilder();
                sb5.append(discountedPrice);
                string = sb5.toString();
                arrayList2.clear();
                Iterator<CJRCategoryMap> it3 = cJROrderSummaryProductDetail.getCategoryMap().iterator();
                Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                while (it3.hasNext()) {
                    arrayList2.add(it3.next().getCategoryId());
                }
            }
            String str4 = string2;
            String str5 = string3;
            String str6 = name;
            Intrinsics.checkNotNull(arrayList3);
            Iterator it4 = arrayList3.iterator();
            Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
            if (it4.hasNext()) {
                Object next2 = it4.next();
                Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                AAnYcst.eszJ2B0a.eszJ2B0a(str, cJROrderSummary.getAggregateItemPrice(), string, str5, id2, arrayList2, str4, str6, (String) map2.get(str3));
            }
            str2 = string;
            string3 = str5;
            string2 = str4;
            name = str6;
        }
    }

    @Override // p298jm.Bv3FS
    public String yiLiUsMh(String str, String str2) {
        StringBuilder sb2 = new StringBuilder("/" + fdmP9GD);
        if (!TextUtils.isEmpty(str)) {
            Intrinsics.checkNotNull(str);
            String lowerCase = new Regex("\\s+").replace(StringsKt.trim((CharSequence) str).toString(), "_").toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            sb2.append("/" + lowerCase);
        }
        if (!TextUtils.isEmpty(str2)) {
            Intrinsics.checkNotNull(str2);
            String lowerCase2 = new Regex("\\s+").replace(StringsKt.trim((CharSequence) str2).toString(), "_").toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            sb2.append("/" + lowerCase2);
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
