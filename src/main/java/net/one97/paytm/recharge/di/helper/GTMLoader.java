package net.one97.paytm.recharge.di.helper;

import Pl.XbU7b;
import Rl.AAnYcst;
import android.content.Context;
import android.text.TextUtils;
import com.google.firebase.remoteconfig.ktx.rt.DxFIWmn;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.recharge.common.utils.AL02fFI;
import net.one97.paytm.recharge.common.utils.JQAVH;
import net.one97.paytm.recharge.common.utils.ZQB7k;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class GTMLoader {
    public static final GTMLoader eszJ2B0a = new GTMLoader();

    public final HashSet aB0u11() {
        HashSet hashSet = new HashSet();
        try {
            Object objFromJson = new Gson().fromJson(XbU7b.eszJ2B0a.zDWsfFRp().getString("recharge_os_my_payment"), (Class<Object>) HashSet.class);
            HashSet hashSet2 = objFromJson instanceof HashSet ? (HashSet) objFromJson : null;
            if (hashSet2 != null && (!hashSet2.isEmpty())) {
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    hashSet.add((String) it2.next());
                }
            }
        } catch (Exception e10) {
            CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
            String message = e10.getMessage();
            if (message == null) {
                message = "";
            }
            cJRRechargeUtilities.debugLog("Unable to getSupportedCategoryForMyPaymentLayoutSourceV8\n " + message);
        }
        if (hashSet.isEmpty()) {
            if (StringsKt.equals("release", SDKConstants.KEY_STAGING_API, true)) {
                hashSet.add("215903");
            } else {
                hashSet.add("262072");
            }
        }
        return hashSet;
    }

    public final String aNB31q() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getString("imps_remove_bank_url", "");
    }

    public final boolean aXYSYCVY() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getBoolean("digital_catalog_cache_enable", false);
    }

    public final String ajI4U() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getString("post_order_success_shop_now");
    }

    public final String akPTh9t() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getString("orderStatus4_22");
    }

    public final HashSet asrpyB() {
        HashSet hashSet = new HashSet();
        try {
            Object objFromJson = new Gson().fromJson(XbU7b.eszJ2B0a.zDWsfFRp().getString("recharge_os_credit_card"), (Class<Object>) HashSet.class);
            HashSet hashSet2 = objFromJson instanceof HashSet ? (HashSet) objFromJson : null;
            if (hashSet2 != null && (!hashSet2.isEmpty())) {
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    hashSet.add(Long.valueOf(Long.parseLong((String) it2.next())));
                }
            }
        } catch (Exception e10) {
            CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
            String message = e10.getMessage();
            if (message == null) {
                message = "";
            }
            cJRRechargeUtilities.debugLog("Unable to getSupportedCategoryForCreditCardLayoutSourceV8\n " + message);
        }
        if (hashSet.isEmpty()) {
            hashSet.add(101975L);
            hashSet.add(156705L);
        }
        return hashSet;
    }

    public final String ax4dV(String str) {
        HashMap map;
        HashMap map2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            Object objFromJson = new Gson().fromJson(XbU7b.eszJ2B0a.zDWsfFRp().getString("support_widget_ad_category"), (Class<Object>) HashMap.class);
            map2 = objFromJson instanceof HashMap ? (HashMap) objFromJson : null;
            if (map2 != null) {
                try {
                } catch (Exception e10) {
                    map = map2;
                    e = e10;
                    CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
                    String message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    cJRRechargeUtilities.debugLog("Unable to getSupportedCategoryForAdWidget\n " + message);
                    map2 = map;
                }
            }
        } catch (Exception e11) {
            e = e11;
            map = null;
        }
        String strDUI84 = dUI84();
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(strDUI84) || map2 == null || !map2.containsKey(str)) {
            return null;
        }
        Intrinsics.checkNotNull(map2);
        return strDUI84 + "/" + map2.get(str);
    }

    public final boolean bJd1xA() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getBooleanFromContainer4("categoryMenuEnabled", false);
    }

    public final HashMap baBvqf() {
        HashMap map = null;
        try {
            Object objFromJson = new Gson().fromJson(XbU7b.eszJ2B0a.zDWsfFRp().getString("recharge_os_v8_insurance_verticalsNewKey"), (Class<Object>) HashMap.class);
            if (objFromJson instanceof HashMap) {
                map = (HashMap) objFromJson;
            }
        } catch (Exception unused) {
            CJRRechargeUtilities.INSTANCE.debugLog("GTMLoader Exception getOrderedInsuranceVerticals()");
        }
        if (map == null) {
            map = new HashMap();
        }
        if (map.isEmpty()) {
            map.put(SFMiYa.VERTICAL_ID_INSURANCE_VALUE, Lx1jI.aNB31q(CJRRechargeUtilities.INSTANCE.getApplicationContext()));
        }
        return map;
    }

    public final String bsO5Vo() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getString("order_summary_floating_widget_storefront_url", "https://storefront.paytm.com/v2/h/post-txn-page-new");
    }

    public final HashSet bzHsCEa() {
        HashSet hashSet = new HashSet();
        Integer integer = XbU7b.eszJ2B0a.zDWsfFRp().getInteger("mumbaiMetroQRTicketsProductID");
        if (integer != null) {
            hashSet.add(Long.valueOf(integer.intValue()));
        }
        if (StringsKt.equals("release", SDKConstants.KEY_STAGING_API, true)) {
            hashSet.add(1200137294L);
            return hashSet;
        }
        hashSet.add(146264314L);
        return hashSet;
    }

    public final long c1pvtY() {
        try {
            return Long.parseLong(XbU7b.eszJ2B0a.zDWsfFRp().getString("ru_recents_cache_stale_timeout", String.valueOf(300000L)));
        } catch (Throwable unused) {
            return 300000L;
        }
    }

    public final HashSet cNOKsX() {
        HashSet hashSet = new HashSet();
        try {
            Object objFromJson = new Gson().fromJson(XbU7b.eszJ2B0a.zDWsfFRp().getString("recharge_os_meter_code"), (Class<Object>) HashSet.class);
            HashSet hashSet2 = objFromJson instanceof HashSet ? (HashSet) objFromJson : null;
            if (hashSet2 != null && (!hashSet2.isEmpty())) {
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    hashSet.add(Long.valueOf(Long.parseLong((String) it2.next())));
                }
            }
        } catch (Exception e10) {
            CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
            String message = e10.getMessage();
            if (message == null) {
                message = "";
            }
            cJRRechargeUtilities.debugLog("Unable to getSupportedCategoryForMeterCode\n " + message);
        }
        if (hashSet.isEmpty()) {
            if (StringsKt.equals("release", SDKConstants.KEY_STAGING_API, true)) {
                hashSet.add(93659L);
                hashSet.add(93590L);
                hashSet.add(93645L);
                hashSet.add(46006L);
                hashSet.add(46007L);
            } else {
                hashSet.add(107730L);
                hashSet.add(101950L);
                hashSet.add(104154L);
                hashSet.add(46006L);
                hashSet.add(46007L);
            }
        }
        return hashSet;
    }

    public final boolean cSo0B(Context context, String str) {
        if (context == null) {
            return false;
        }
        try {
            Object objFromJson = new Gson().fromJson(XbU7b.eszJ2B0a.zDWsfFRp().getString("h5_category_version_map", "{'156705':'9.14.0'}"), (Class<Object>) HashMap.class);
            HashMap map = objFromJson instanceof HashMap ? (HashMap) objFromJson : null;
            if (TextUtils.isEmpty(str) || map == null) {
                return false;
            }
            Intrinsics.checkNotNull(str);
            if (!map.containsKey(str)) {
                return false;
            }
            Intrinsics.checkNotNull(str);
            return AL02fFI.nyeBEo((String) map.get(str), context);
        } catch (Throwable unused) {
            return false;
        }
    }

    public final HashSet ceTXybVl() {
        HashSet hashSet = new HashSet();
        Integer integer = XbU7b.eszJ2B0a.zDWsfFRp().getInteger("hyderabadMetroQRTicketsProductID");
        if (integer != null) {
            try {
                if (!TextUtils.isEmpty(integer.toString())) {
                    hashSet.add(Long.valueOf(integer.intValue()));
                }
            } catch (Exception unused) {
            }
        }
        if (StringsKt.equals("release", SDKConstants.KEY_STAGING_API, true)) {
            hashSet.add(1200779784L);
        } else {
            hashSet.add(309696050L);
        }
        return hashSet;
    }

    public final String cn2fu() {
        if (StringsKt.equals("release", SDKConstants.KEY_STAGING_API, true)) {
            return "";
        }
        XbU7b xbU7b = XbU7b.eszJ2B0a;
        String stringFromContainer2 = xbU7b.zDWsfFRp().getStringFromContainer2("postPaymentStorefrontUrl");
        return TextUtils.isEmpty(stringFromContainer2) ? xbU7b.zDWsfFRp().getString("postPaymentStorefrontUrl") : stringFromContainer2;
    }

    public final String d3penA() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getString("IMPSVersionMapNewKey", "");
    }

    public final String dUI84() {
        String string = XbU7b.eszJ2B0a.zDWsfFRp().getString("base_url_widget_ad");
        if (TextUtils.isEmpty(string)) {
            string = "https://storefront.paytm.com";
        }
        Intrinsics.checkNotNull(string);
        return string;
    }

    public final String dhljW() {
        String str = "https://" + (StringsKt.equals("release", SDKConstants.KEY_STAGING_API, true) ? "rechargews-staging.paytm.com" : "digitalapiproxy.paytm.com") + "/bulkActions/v1/order/getBulkActions";
        String string = XbU7b.eszJ2B0a.zDWsfFRp().getString("recharge_os_tap_action_url", str);
        return TextUtils.isEmpty(string) ? str : string;
    }

    public final String e13FQ6() {
        String string = XbU7b.eszJ2B0a.zDWsfFRp().getString("RechargeHomeV2API");
        return TextUtils.isEmpty(string) ? "https://storefront.paytm.com/v2/h/onus-categories" : string;
    }

    public final long eImdmIyv() {
        try {
            return XbU7b.eszJ2B0a.zDWsfFRp().getInteger("recharge_os_recents_delay", 180000);
        } catch (Exception unused) {
            return 180000;
        }
    }

    public final String eLbhX59K() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getString("getalltokens");
    }

    public final String eTQUrp() {
        String stringFromContainer4 = XbU7b.eszJ2B0a.zDWsfFRp().getStringFromContainer4("metroGenerateTicketUrlAuth");
        return stringFromContainer4 == null ? "https://digitalproxy-staging.paytm.com/digitaltickets/auth/v1/generatePassTicket" : stringFromContainer4;
    }

    public final String egsKh() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getString("h5_automatic_url", "https://paytm.com/automatic-subscription/v1/index.html");
    }

    public final boolean elpzZmY(Context context, String str, String str2) {
        String str3;
        if (context != null) {
            try {
                JSONObject jSONObject = new JSONObject(XbU7b.eszJ2B0a.zDWsfFRp().getString("ru_revamp_utility", eszJ2B0a.pfHToxF()));
                if (str != null && !StringsKt.isBlank(str) && jSONObject.has(str)) {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
                    String strOptString = null;
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optJSONObject("pos_to_chat") : null;
                    if (StringsKt.equals("prepaid", str2, true)) {
                        str3 = "1";
                    } else {
                        str3 = StringsKt.equals("postpaid", str2, true) ? "2" : "3";
                    }
                    if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.has(str3)) {
                        strOptString = jSONObjectOptJSONObject2.optString(str3);
                    } else if (jSONObjectOptJSONObject2 != null) {
                        strOptString = jSONObjectOptJSONObject2.optString("3");
                    }
                    if (strOptString != null && !StringsKt.isBlank(strOptString) && AL02fFI.nyeBEo(strOptString, context)) {
                        return true;
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public final boolean eszJ2B0a() {
        return !XbU7b.eszJ2B0a.zDWsfFRp().getBoolean("recharge_disable_dont_keep_activities_warning", false);
    }

    public final HashMap f4bPf() {
        HashMap map = null;
        try {
            Object objFromJson = new Gson().fromJson(XbU7b.eszJ2B0a.zDWsfFRp().getString("recharge_os_ignore_verticals"), (Class<Object>) HashMap.class);
            if (objFromJson instanceof HashMap) {
                map = (HashMap) objFromJson;
            }
        } catch (Exception unused) {
            CJRRechargeUtilities.INSTANCE.debugLog("GTMLoader Exception getOrderedInsuranceVerticals()");
        }
        if (map == null) {
            map = new HashMap();
        }
        if (map.isEmpty()) {
            map.put("175", Lx1jI.aNB31q(CJRRechargeUtilities.INSTANCE.getApplicationContext()));
        }
        return map;
    }

    public final HashSet fIz14cTt() {
        HashSet hashSet = new HashSet();
        hashSet.add(Long.valueOf(XbU7b.eszJ2B0a.zDWsfFRp().getInteger("cylinderBookingCategoryId", 0)));
        if (StringsKt.equals("release", SDKConstants.KEY_STAGING_API, true)) {
            hashSet.add(131865L);
            return hashSet;
        }
        hashSet.add(166690L);
        return hashSet;
    }

    public final String fk0tr() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getString("ru_h5_mini_automatic_aid", "c16ff022b4bd1378ca02214ec26e41250ed5b542");
    }

    public final String gA0EO() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getString("h5_automatic_version_map", "");
    }

    public final HashSet gGesuy64() {
        HashSet hashSet = new HashSet();
        try {
            Object objFromJson = new Gson().fromJson(XbU7b.eszJ2B0a.zDWsfFRp().getString("recharge_os_pmcare_fund"), (Class<Object>) HashSet.class);
            HashSet hashSet2 = objFromJson instanceof HashSet ? (HashSet) objFromJson : null;
            if (hashSet2 != null && (!hashSet2.isEmpty())) {
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    hashSet.add(Long.valueOf(Long.parseLong((String) it2.next())));
                }
            }
        } catch (Exception e10) {
            CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
            String message = e10.getMessage();
            if (message == null) {
                message = "";
            }
            cJRRechargeUtilities.debugLog("Unable to getSupportedProductForPMCareFundLayoutSourceV8\n " + message);
        }
        if (hashSet.isEmpty()) {
            if (StringsKt.equals("release", SDKConstants.KEY_STAGING_API, true)) {
                hashSet.add(1201258443L);
            } else {
                hashSet.add(252028625L);
            }
        }
        return hashSet;
    }

    public final int gOqrBax() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getInteger("ru_mnp_timeout", 6000);
    }

    public final long gbFHS2() {
        try {
            return Long.parseLong(XbU7b.eszJ2B0a.zDWsfFRp().getString("ru_pos_max_processing_time", "7000"));
        } catch (Throwable unused) {
            return Long.parseLong("7000");
        }
    }

    public final boolean h50zL1N(Long l10) {
        try {
            Object objFromJson = new Gson().fromJson(XbU7b.eszJ2B0a.zDWsfFRp().getString("recharge_os_qr_ticket_disable_revamp_v8", SFMiYa.SMS_CONSENT_LIST_V2), new TypeToken<HashSet<String>>() { // from class: net.one97.paytm.recharge.di.helper.GTMLoader$isMetroQRTicketProductSupportedForV8$1$disabledProductList$1
            }.getType());
            HashSet hashSet = objFromJson instanceof HashSet ? (HashSet) objFromJson : null;
            boolean z10 = false;
            if (hashSet != null && hashSet.contains(String.valueOf(l10))) {
                z10 = true;
            }
            return !z10;
        } catch (Throwable unused) {
            return true;
        }
    }

    public final boolean hFmLjv() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getBoolean("enableRuPOSWidget", true);
    }

    public final HashSet hOK23P5() {
        HashSet hashSet = new HashSet();
        if (StringsKt.equals("release", SDKConstants.KEY_STAGING_API, true)) {
            hashSet.add(1200138561L);
            hashSet.add(1201251940L);
        } else {
            hashSet.add(184207135L);
            hashSet.add(312505919L);
        }
        try {
            Object objFromJson = new Gson().fromJson(XbU7b.eszJ2B0a.zDWsfFRp().getString("ru_pos_metro_all_tp_product_ids", ""), new TypeToken<HashSet<Long>>() { // from class: net.one97.paytm.recharge.di.helper.GTMLoader$getMetroTripPassProductIDs$1$ids$1
            }.getType());
            HashSet hashSet2 = objFromJson instanceof HashSet ? (HashSet) objFromJson : null;
            if (hashSet2 != null) {
                hashSet.addAll(hashSet2);
            }
        } catch (Throwable unused) {
        }
        return hashSet;
    }

    public final String htsFy() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getString("updated_auto_subscription_url");
    }

    public final String iQPti() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getString("newThankYouStorefront");
    }

    public final int ivfTYNl() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getInteger("automatic_list_items", 32);
    }

    public final String ixFdeR() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getString("recharge_os_versionNewKey");
    }

    public final String jAM6dcNA() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getString("digital_catalog_base_url");
    }

    public final String jNLC3lHE() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getString("myoder_h5page_url", "paytmmp://mini-app?aId=d03b0f5439f03985d38c15eb56bb491f25b6b12d&data=eyJzcGFyYW1zIjp7ImNhblB1bGxEb3duIjpmYWxzZSwicHVsbFJlZnJlc2giOmZhbHNlLCJzaG93VGl0bGVCYXIiOmZhbHNlfX0=&url=https://paytm.com/myorders");
    }

    public final boolean jQ1un5PA() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getBoolean("ru_show_sms_consent_bottom_sheet", true);
    }

    public final String jdF33N() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getString("h5_automatic_default_params", "{'pullRefresh':false,'canPullDown':false,'showTitleBar':false}");
    }

    public final String jwHWK() {
        return StringsKt.equals("release", SDKConstants.KEY_STAGING_API, true) ? "" : XbU7b.eszJ2B0a.zDWsfFRp().getString("thank_you_page_promotion_banner_v2");
    }

    public final HashSet k1RnCK1W() {
        HashSet hashSet = new HashSet();
        try {
            Object objFromJson = new Gson().fromJson(XbU7b.eszJ2B0a.zDWsfFRp().getString("recharge_os_dth"), (Class<Object>) HashSet.class);
            HashSet hashSet2 = objFromJson instanceof HashSet ? (HashSet) objFromJson : null;
            if (hashSet2 != null && (!hashSet2.isEmpty())) {
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    hashSet.add(Long.valueOf(Long.parseLong((String) it2.next())));
                }
            }
        } catch (Exception e10) {
            CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
            String message = e10.getMessage();
            if (message == null) {
                message = "";
            }
            cJRRechargeUtilities.debugLog("Unable to getSupportedCategoryForDTHLayoutSourceV8\n " + message);
        }
        if (hashSet.isEmpty()) {
            hashSet.add(6L);
            hashSet.add(18L);
        }
        return hashSet;
    }

    public final boolean k85yoboL() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getBoolean("isStoreFrontEnabledFromGTM", false);
    }

    public final String kOOHmYh(String orderId) {
        Intrinsics.checkNotNullParameter(orderId, "orderId");
        if (StringsKt.equals("release", SDKConstants.KEY_STAGING_API, true)) {
            String string = XbU7b.eszJ2B0a.zDWsfFRp().getString("newPostOrderURL");
            if (TextUtils.isEmpty(string)) {
                string = "https://cart-staging.paytm.com/v2/myOrders/";
            }
            return string + orderId + "/detail";
        }
        String string2 = XbU7b.eszJ2B0a.zDWsfFRp().getString("newPostOrderURL");
        if (TextUtils.isEmpty(string2)) {
            string2 = "https://cart.paytm.com/v2/myOrders/";
        }
        return string2 + orderId + "/detail";
    }

    public final HashSet m7KrVcu() {
        HashSet hashSet = new HashSet();
        try {
            Object objFromJson = new Gson().fromJson(XbU7b.eszJ2B0a.zDWsfFRp().getString("ru_pos_metro_all_qr_tickets_product_ids", ""), new TypeToken<List<? extends String>>() { // from class: net.one97.paytm.recharge.di.helper.GTMLoader$getMetroQRTicketsProductIDs$1$productSet$1
            }.getType());
            List list = objFromJson instanceof List ? (List) objFromJson : null;
            if (list != null) {
                ArrayList arrayList = new ArrayList();
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    Long longOrNull = StringsKt.toLongOrNull((String) it2.next());
                    if (longOrNull != null) {
                        arrayList.add(longOrNull);
                    }
                }
                hashSet.addAll(arrayList);
            }
        } catch (Throwable unused) {
        }
        GTMLoader gTMLoader = eszJ2B0a;
        hashSet.addAll(gTMLoader.bzHsCEa());
        hashSet.addAll(gTMLoader.rJCQt16());
        hashSet.addAll(gTMLoader.ceTXybVl());
        return hashSet;
    }

    public final int mK94T() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getInteger("ru_recent_timeout", 6000);
    }

    public final String mTWLV() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getString("delete_recentAndroid");
    }

    public final HashMap myMyVU() {
        HashMap map = null;
        try {
            Object objFromJson = new Gson().fromJson(XbU7b.eszJ2B0a.zDWsfFRp().getString("category_menu_ignore_verticals"), (Class<Object>) HashMap.class);
            if (objFromJson instanceof HashMap) {
                map = (HashMap) objFromJson;
            }
        } catch (Exception unused) {
        }
        return map == null ? new HashMap() : map;
    }

    public final HashSet n84TFkA9() {
        HashSet hashSet = new HashSet();
        try {
            Object objFromJson = new Gson().fromJson(XbU7b.eszJ2B0a.zDWsfFRp().getString("recharge_os_mc_operatorRefNumber"), (Class<Object>) HashSet.class);
            HashSet hashSet2 = objFromJson instanceof HashSet ? (HashSet) objFromJson : null;
            if (hashSet2 != null && (!hashSet2.isEmpty())) {
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    hashSet.add(Long.valueOf(Long.parseLong((String) it2.next())));
                }
            }
        } catch (Exception e10) {
            CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
            String message = e10.getMessage();
            if (message == null) {
                message = "";
            }
            cJRRechargeUtilities.debugLog("Unable to getExcludedCategoryForMeterCodeFromOperatorRefNumber\n " + message);
        }
        if (hashSet.isEmpty()) {
            if (StringsKt.equals("release", SDKConstants.KEY_STAGING_API, true)) {
                hashSet.add(93590L);
            } else {
                hashSet.add(101950L);
            }
        }
        return hashSet;
    }

    public final boolean nCkWf() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getBoolean("showMetroHelpForCancelledTicketOrder", false);
    }

    public final HashSet nZaGFW() {
        HashSet hashSet = new HashSet();
        try {
            Object objFromJson = new Gson().fromJson(XbU7b.eszJ2B0a.zDWsfFRp().getString("recharge_os_utility"), (Class<Object>) HashSet.class);
            HashSet hashSet2 = objFromJson instanceof HashSet ? (HashSet) objFromJson : null;
            if (hashSet2 != null && (!hashSet2.isEmpty())) {
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    hashSet.add(Long.valueOf(Long.parseLong((String) it2.next())));
                }
            }
        } catch (Exception e10) {
            CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
            String message = e10.getMessage();
            if (message == null) {
                message = "";
            }
            cJRRechargeUtilities.debugLog("Unable to getSupportedCategoryForUtilityLayoutSourceV8\n " + message);
        }
        if (hashSet.isEmpty()) {
            hashSet.add(Long.valueOf(AL02fFI.zDWsfFRp));
            hashSet.add(Long.valueOf(AL02fFI.ivfTYNl));
            hashSet.add(Long.valueOf(AL02fFI.osx7Pl0E));
            hashSet.add(Long.valueOf(AL02fFI.oZ7qYn));
            hashSet.add(Long.valueOf(AL02fFI.dUI84));
            try {
                hashSet.addAll(fIz14cTt());
            } catch (Exception e11) {
                CJRRechargeUtilities cJRRechargeUtilities2 = CJRRechargeUtilities.INSTANCE;
                String message2 = e11.getMessage();
                cJRRechargeUtilities2.debugLog("Unable to add LPG category ID in getSupportedCategoryForUtilityLayoutSourceV8\n " + (message2 != null ? message2 : ""));
            }
        }
        return hashSet;
    }

    public final String nyeBEo() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getString("h5_automatic_aid", "109200364bd9adad098ce67c643bade349cd01d5");
    }

    public final String o2Yc6s8() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getString("orderStatus16");
    }

    public final int oFBLnx7() {
        try {
            return XbU7b.eszJ2B0a.zDWsfFRp().getInteger("ru_pos_max_processing_retry_count", 1);
        } catch (Throwable unused) {
            return 1;
        }
    }

    public final HashSet oG3PNj() {
        HashSet hashSet = new HashSet();
        try {
            String string = XbU7b.eszJ2B0a.zDWsfFRp().getString("recharge_os_ott");
            if (TextUtils.isEmpty(string)) {
                string = "['213436']";
            }
            Object objFromJson = new Gson().fromJson(string, (Class<Object>) HashSet.class);
            HashSet hashSet2 = objFromJson instanceof HashSet ? (HashSet) objFromJson : null;
            if (hashSet2 == null || !(!hashSet2.isEmpty())) {
                return hashSet;
            }
            Iterator it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                hashSet.add((String) it2.next());
            }
        } catch (Exception e10) {
            CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
            String message = e10.getMessage();
            if (message == null) {
                message = "";
            }
            cJRRechargeUtilities.debugLog("Unable to getSupportedProductForOTTLayoutSourceV8\n " + message);
        }
        return hashSet;
    }

    public final String oZ7qYn() {
        String string = XbU7b.eszJ2B0a.zDWsfFRp().getString("ru_base_url_widget_pos");
        if (TextUtils.isEmpty(string)) {
            string = "https://storefront.paytm.com";
        }
        Intrinsics.checkNotNull(string);
        return string;
    }

    public final boolean oZuW0(Context context, String str) {
        if (context == null) {
            return false;
        }
        try {
            Object objFromJson = new Gson().fromJson(XbU7b.eszJ2B0a.zDWsfFRp().getString("ru_fast_forward_with_paytm_postpaid_category_map", "{'17':'10.4.0'}"), (Class<Object>) HashMap.class);
            HashMap map = objFromJson instanceof HashMap ? (HashMap) objFromJson : null;
            if (TextUtils.isEmpty(str) || map == null) {
                return false;
            }
            Intrinsics.checkNotNull(str);
            if (!map.containsKey(str)) {
                return false;
            }
            Intrinsics.checkNotNull(str);
            return AL02fFI.nyeBEo((String) map.get(str), context);
        } catch (Throwable unused) {
            return false;
        }
    }

    public final String oqgjooY() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getString("orderStatus4_2");
    }

    public final String osx7Pl0E() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getString("ru_show_bank_offer_map", "{'ru_show_bank_offer':'9.0.0'}");
    }

    public final AAnYcst oyaOvpOs() {
        String string = XbU7b.eszJ2B0a.zDWsfFRp().getString("ru_dynamic_dependency_list", SFMiYa.SMS_CONSENT_LIST_V2);
        try {
            if (string.length() != 0 && !StringsKt.equals(string, SFMiYa.SMS_CONSENT_LIST_V2, true)) {
                AAnYcst aAnYcst = (AAnYcst) new Gson().fromJson(string, AAnYcst.class);
                if (aAnYcst.isEmpty()) {
                    return null;
                }
                return aAnYcst;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final String pGHyP() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getString("svp_min_bal");
    }

    public final HashSet pIeOLUO0() {
        HashSet hashSet = new HashSet();
        try {
            Object objFromJson = new Gson().fromJson(XbU7b.eszJ2B0a.zDWsfFRp().getString("recharge_os_donation"), (Class<Object>) HashSet.class);
            HashSet hashSet2 = objFromJson instanceof HashSet ? (HashSet) objFromJson : null;
            if (hashSet2 != null && (!hashSet2.isEmpty())) {
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    hashSet.add(Long.valueOf(Long.parseLong((String) it2.next())));
                }
            }
        } catch (Exception e10) {
            CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
            String message = e10.getMessage();
            if (message == null) {
                message = "";
            }
            cJRRechargeUtilities.debugLog("Unable to getSupportedCategoryForDonationLayoutSourceV8\n " + message);
        }
        if (hashSet.isEmpty()) {
            if (StringsKt.equals("release", SDKConstants.KEY_STAGING_API, true)) {
                hashSet.add(131651L);
                hashSet.add(106971L);
                hashSet.add(132343L);
            } else {
                hashSet.add(132935L);
                hashSet.add(127781L);
                hashSet.add(204854L);
            }
        }
        return hashSet;
    }

    public final HashMap pXVfQS() {
        HashMap map = null;
        try {
            Object objFromJson = new Gson().fromJson(XbU7b.eszJ2B0a.zDWsfFRp().getString("recharge_os_v8_deal_verticalsNewKey"), (Class<Object>) HashMap.class);
            if (objFromJson instanceof HashMap) {
                map = (HashMap) objFromJson;
            }
        } catch (Exception unused) {
            CJRRechargeUtilities.INSTANCE.debugLog("GTMLoader Exception getOrderedDealVerticals()");
        }
        if (map == null) {
            map = new HashMap();
        }
        if (map.isEmpty()) {
            map.put(SFMiYa.VERTICAL_ID_DEALS, Lx1jI.aNB31q(CJRRechargeUtilities.INSTANCE.getApplicationContext()));
        }
        return map;
    }

    public final String pfHToxF() {
        return "{'166690':{'v1':'8.13.4','preFillRecents':'12.13.4','hideRC':'8.13.4','redirectToChat':{'3':'12.13.4'}},\n'26':{'v1':'8.13.4','preFillRecents':'12.13.4','hideRC':'8.13.4','redirectToChat':{'2':'12.13.4'}} , '21':{'v5':'9.10.0','pos_to_chat':{'3':'9.8.0'}}}";
    }

    public final boolean pjLCAo() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getBoolean("enableVertical16", true);
    }

    public final HashSet pv6OM() {
        HashSet hashSet = new HashSet();
        try {
            Object objFromJson = new Gson().fromJson(XbU7b.eszJ2B0a.zDWsfFRp().getString("recharge_os_subscription_item"), (Class<Object>) HashSet.class);
            HashSet hashSet2 = objFromJson instanceof HashSet ? (HashSet) objFromJson : null;
            if (hashSet2 != null && (!hashSet2.isEmpty())) {
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    hashSet.add(Long.valueOf(Long.parseLong((String) it2.next())));
                }
            }
        } catch (Exception e10) {
            CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
            String message = e10.getMessage();
            if (message == null) {
                message = "";
            }
            cJRRechargeUtilities.debugLog("Unable to getSupportedCategoryForSubscriptionItem\n " + message);
        }
        if (hashSet.isEmpty()) {
            if (StringsKt.equals("release", SDKConstants.KEY_STAGING_API, true)) {
                hashSet.add(287693L);
            } else {
                hashSet.add(287693L);
            }
        }
        return hashSet;
    }

    public final boolean pwNLHN6() {
        if (StringsKt.equals("release", SDKConstants.KEY_STAGING_API, true)) {
            return true;
        }
        return XbU7b.eszJ2B0a.zDWsfFRp().getBoolean("imps_feature_enabled_key", true);
    }

    public final HashMap q1ORKN() {
        try {
            Object objFromJson = new Gson().fromJson(eszJ2B0a.uTIfLNK0(), new TypeToken<HashMap<String, List<? extends String>>>() { // from class: net.one97.paytm.recharge.di.helper.GTMLoader$getCategoryIDHashMap$1$1
            }.getType());
            Intrinsics.checkNotNull(objFromJson, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.collections.List<kotlin.String>>");
            return (HashMap) objFromJson;
        } catch (Throwable unused) {
            return new HashMap();
        }
    }

    public final long qCP0O() {
        try {
            return Long.parseLong(XbU7b.eszJ2B0a.zDWsfFRp().getString("ru_pos_processing_final_wait_time", "2000"));
        } catch (Throwable unused) {
            return Long.parseLong("2000");
        }
    }

    public final String qLLw0g(String str) {
        if (str == null) {
            return XbU7b.eszJ2B0a.zDWsfFRp().getString(AddMoneyGTMConstants.KEY_CART_VERIFY);
        }
        CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
        if (cJRRechargeUtilities.isBuildTypeStaging()) {
            return "https://digitalproxy-staging.paytm.com/recharges_bff/v1/expressrecharge/verify";
        }
        if (ZQB7k.oyaOvpOs(cJRRechargeUtilities.getApplicationContext(), str)) {
            return XbU7b.eszJ2B0a.zDWsfFRp().getString("s2sVerify");
        }
        return cJRRechargeUtilities.isBuildTypeStaging() ? "https://cart-staging.paytm.com/v1/expresscart/verify" : XbU7b.eszJ2B0a.zDWsfFRp().getString(AddMoneyGTMConstants.KEY_CART_VERIFY);
    }

    public final String r5PETn() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getString("categorymap");
    }

    public final String rCZ0V() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getString("s2sVersionMapNewKey");
    }

    public final boolean rD35B() {
        return XbU7b.eszJ2B0a.zDWsfFRp().isGTMContainerInitialized();
    }

    public final HashSet rJCQt16() {
        HashSet hashSet = new HashSet();
        Integer integer = XbU7b.eszJ2B0a.zDWsfFRp().getInteger("delhiMetroQRTicketsProductID");
        if (integer != null) {
            hashSet.add(Long.valueOf(integer.intValue()));
        }
        if (StringsKt.equals("release", SDKConstants.KEY_STAGING_API, true)) {
            hashSet.add(1200175682L);
            return hashSet;
        }
        hashSet.add(246795258L);
        return hashSet;
    }

    public final String rjljd6i() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getString("consentFlowUnsubscribeURL");
    }

    public final HashSet rrOpSI() {
        HashSet hashSet = new HashSet();
        if (StringsKt.equals("release", SDKConstants.KEY_STAGING_API, true)) {
            hashSet.add(1200138597L);
        } else {
            hashSet.add(184207103L);
        }
        try {
            Object objFromJson = new Gson().fromJson(XbU7b.eszJ2B0a.zDWsfFRp().getString("ru_pos_metro_all_svp_product_ids", ""), new TypeToken<HashSet<Long>>() { // from class: net.one97.paytm.recharge.di.helper.GTMLoader$getMetroSVPProductIDs$1$ids$1
            }.getType());
            HashSet hashSet2 = objFromJson instanceof HashSet ? (HashSet) objFromJson : null;
            if (hashSet2 != null) {
                hashSet.addAll(hashSet2);
            }
        } catch (Throwable unused) {
        }
        return hashSet;
    }

    public final String rtsRj() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getString("goldOnBoardingURL");
    }

    public final boolean rxiMtKDl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String string = XbU7b.eszJ2B0a.zDWsfFRp().getString("min_version_for_refresh_token_receiver");
        return JQAVH.aXYSYCVY(string) && AL02fFI.nyeBEo(string, context);
    }

    public final String sMxPLer() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getString("frequentOrdersAndroidV2", "https://digitalapiproxy.paytm.com/recharges_bff/favourite/androidapp/v2/frequentOrders");
    }

    public final String sVizei() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getString("logoutIfRequired");
    }

    public final String sgCXktTD(String str) {
        HashMap map;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            Object objFromJson = new Gson().fromJson(XbU7b.eszJ2B0a.zDWsfFRp().getString("ru_support_widget_pos_category"), (Class<Object>) HashMap.class);
            map = objFromJson instanceof HashMap ? (HashMap) objFromJson : null;
        } catch (Exception e10) {
            CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
            String message = e10.getMessage();
            if (message == null) {
                message = "";
            }
            cJRRechargeUtilities.debugLog("Unable to getSupportedCategoryForPOSWidget\n " + message);
        }
        String strOZ7qYn = oZ7qYn();
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(strOZ7qYn) || map == null || !map.containsKey(str)) {
            return null;
        }
        Intrinsics.checkNotNull(map);
        return strOZ7qYn + "/" + map.get(str);
    }

    public final String sgXstV() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getString("imps_add_bank_url", "");
    }

    public final String supclA() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getString(AddMoneyGTMConstants.KEY_PAYTM_CASH_PRODUCT_ID);
    }

    public final boolean sxIF4R1() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getBoolean("enableOrder4_2", true);
    }

    public final boolean tV9jQB5() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getBoolean("enableOrder4_22", true);
    }

    public final HashSet u4hrVG5i() {
        HashSet hashSet = new HashSet();
        try {
            Object objFromJson = new Gson().fromJson(XbU7b.eszJ2B0a.zDWsfFRp().getString("recharge_os_mobile"), (Class<Object>) HashSet.class);
            HashSet hashSet2 = objFromJson instanceof HashSet ? (HashSet) objFromJson : null;
            if (hashSet2 != null && (!hashSet2.isEmpty())) {
                Iterator it2 = hashSet2.iterator();
                while (it2.hasNext()) {
                    hashSet.add(Long.valueOf(Long.parseLong((String) it2.next())));
                }
            }
        } catch (Exception e10) {
            CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
            String message = e10.getMessage();
            if (message == null) {
                message = "";
            }
            cJRRechargeUtilities.debugLog("Unable to getSupportedCategoryForMobileLayoutSourceV8\n " + message);
        }
        if (hashSet.isEmpty()) {
            hashSet.add(5L);
            hashSet.add(17L);
            hashSet.add(9L);
            hashSet.add(21L);
            hashSet.add(7L);
            hashSet.add(19L);
            hashSet.add(11L);
            hashSet.add(23L);
        }
        return hashSet;
    }

    public final String uTIfLNK0() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getString("ru_category_id_map_h5", "{\"metro\":[\"77409\",\"28\"]}");
    }

    public final String uYRSwDm(String categoryId) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        String string = XbU7b.eszJ2B0a.zDWsfFRp().getString("recharge_os_chat_floating_url", "https://storefront.paytm.com/v2/h/mobile-recharge_cat-id-");
        if (TextUtils.isEmpty(string)) {
            return "";
        }
        return string + categoryId;
    }

    public final String wZvYQ() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getString("orderStatus4_15");
    }

    public final String wtGiK9b() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getString("h5_automatic_base_url", "https://paytm.com");
    }

    public final boolean wzitIAJ8() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getBoolean("showMetroTicketCancelOption", false);
    }

    public final boolean xAepMXB() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getBoolean("enableOrder4_15", true);
    }

    public final String yRhi0ouT(String str) {
        String str2;
        if (str == null || Intrinsics.areEqual(str, SFMiYa.ORDER_SUMMARY_STATUS_NULL) || Intrinsics.areEqual(str, "-1")) {
            return "recharge_number";
        }
        try {
            HashMap map = (HashMap) new Gson().fromJson(XbU7b.eszJ2B0a.zDWsfFRp().getString("ru_pos_recharge_number_label_map", ""), (Type) HashMap.class);
            return (map == null || (str2 = (String) map.get(str)) == null) ? "recharge_number" : str2;
        } catch (Throwable unused) {
            return "recharge_number";
        }
    }

    public final String ydGaB1bU() {
        return StringsKt.equals("release", SDKConstants.KEY_STAGING_API, true) ? "https://staging.paytm.com/api/v1/refund/consult" : XbU7b.eszJ2B0a.zDWsfFRp().getString("imps_consult_url", "");
    }

    public final boolean yeAakhkZ() {
        try {
            return XbU7b.eszJ2B0a.zDWsfFRp().getBoolean("ru_pos_require_payment_method_for_payment_timestamp", false);
        } catch (Throwable unused) {
            return false;
        }
    }

    public final int yiLiUsMh() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getInteger("default_min_bill_amount", 0);
    }

    public final String yxejkub() {
        String string = XbU7b.eszJ2B0a.zDWsfFRp().getString("contributionDetailsUrl");
        if (TextUtils.isEmpty(string)) {
            return StringsKt.equals("release", SDKConstants.KEY_STAGING_API, true) ? "https://digitalproxy-staging.paytm.com/donation/v1/donation/contributionData" : "https://digitalproxy.paytm.com/donation/v1/donation/contributionData";
        }
        return string;
    }

    public final String z3luKc() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getString("ru_h5_mini_automatic_subscription_path", "/h5subscriptionsvue/v1/index.html#/mysubscriptions");
    }

    public final String zDWsfFRp() {
        return XbU7b.eszJ2B0a.zDWsfFRp().getString("OperatorAutoDetection");
    }

    public final String zPJpxWz(JSONObject jSONObject) throws JSONException {
        ZQB7k zQB7k = ZQB7k.eszJ2B0a;
        Intrinsics.checkNotNull(jSONObject);
        String strRjljd6i = zQB7k.rjljd6i(jSONObject);
        if (strRjljd6i == null) {
            return XbU7b.eszJ2B0a.zDWsfFRp().getString(AddMoneyGTMConstants.KEY_CART_CHECKOUT);
        }
        CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
        if (ZQB7k.oyaOvpOs(cJRRechargeUtilities.getApplicationContext(), strRjljd6i)) {
            return cJRRechargeUtilities.isBuildTypeStaging() ? "https://digitalproxy-staging.paytm.com/recharges_bff/v1/expressrecharge/checkout" : XbU7b.eszJ2B0a.zDWsfFRp().getString("s2sCheckout");
        }
        return XbU7b.eszJ2B0a.zDWsfFRp().getString(AddMoneyGTMConstants.KEY_CART_CHECKOUT);
    }

    public final Boolean zgyCN88q() {
        return Boolean.valueOf(XbU7b.eszJ2B0a.zDWsfFRp().getBoolean("showBillDetails", false));
    }

    public final String zlPyDfl() {
        String string = XbU7b.eszJ2B0a.zDWsfFRp().getString("h5_ott_subscription_url", "");
        if (TextUtils.isEmpty(string)) {
            return StringsKt.equals("release", SDKConstants.KEY_STAGING_API, true) ? "https://staging.paytm.com/ott/v1/index.html" : "https://paytm.com/ott/v1/index.html";
        }
        return string;
    }

    public final HashSet rE2D9ww(Context context) {
        String str = DxFIWmn.ClyQraUcczYrp;
        HashSet hashSet = new HashSet();
        HashMap map = new HashMap();
        if (StringsKt.equals("release", SDKConstants.KEY_STAGING_API, true)) {
            map.put("63793845", "10.15.0");
            map.put("1200146452", "10.15.0");
            map.put("7226428", "10.15.0");
        } else {
            map.put("40778051", "10.15.0");
            map.put("145875304", "10.15.0");
            map.put("7226428", "10.15.0");
            map.put("340891165", "10.15.0");
        }
        if (context != null) {
            HashMap map2 = new HashMap();
            try {
                map2 = (HashMap) new Gson().fromJson(XbU7b.eszJ2B0a.zDWsfFRp().getString("ru_pos_metro_smart_card", str), (Type) HashMap.class);
            } catch (Exception e10) {
                CJRRechargeUtilities cJRRechargeUtilities = CJRRechargeUtilities.INSTANCE;
                String message = e10.getMessage();
                if (message != null) {
                    str = message;
                }
                cJRRechargeUtilities.debugLog("Unable to getSupportedProductForMetroSmartCardLayoutSourceV8\n " + str);
            }
            if (map2.isEmpty()) {
                map2.putAll(map);
            }
            for (Map.Entry entry : map2.entrySet()) {
                if (AL02fFI.nyeBEo((String) entry.getValue(), context)) {
                    hashSet.add(Long.valueOf(Long.parseLong((String) entry.getKey())));
                }
            }
        }
        return hashSet;
    }
}
