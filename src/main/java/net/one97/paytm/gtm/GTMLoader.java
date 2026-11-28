package net.one97.paytm.gtm;

import Ac.HicDZW;
import android.content.Context;
import android.text.TextUtils;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytm.network.utils.UrlUtils;
import com.paytmbank.walletnew.utilitycommon.AddMoneyGTMConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import net.one97.paytm.MockUrlActivity;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.scanner.utils.AXWzg4r;
import net.one97.paytm.utils.VVpVRy;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class GTMLoader {
    public static GTMLoader eszJ2B0a = new GTMLoader();
    public static String aXYSYCVY = GTMLoader.class.getSimpleName();

    public static String ouycaSm(Context context) {
        return AXWzg4r.aXYSYCVY(context.getApplicationContext()).bsO5Vo("kyc_state", "", true);
    }

    public static GTMLoader pGHyP() {
        return eszJ2B0a;
    }

    public String aB0u11() {
        return mO2eijT("leadAPIOnOrderSummary");
    }

    public String aJzbOa5L() {
        return mO2eijT("wishList");
    }

    public String aNB31q() {
        return mO2eijT("cstIssueUrlAutomaticCTAFlow");
    }

    public String aXYSYCVY() {
        return mO2eijT("AddMoneyRefundOption");
    }

    public int aaT6EaG() {
        return pIeOLUO0("trustTimeMaxErrorSec", 300);
    }

    public List ahxwvx7(String str) {
        try {
            return (List) new Gson().fromJson(kHUok5hr(str, ""), new TypeToken<List<String>>() { // from class: net.one97.paytm.gtm.GTMLoader.9
            }.getType());
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public boolean ajI4U() {
        return mK94T("isPMLiteOn", true);
    }

    public String akPTh9t() {
        return mO2eijT(SFMiYa.FIREBASE_ENRICHMENT_EVENT_NAME);
    }

    public String asrpyB() {
        return TextUtils.isEmpty(mO2eijT("insuranceOrderSummary")) ? tV9jQB5() : mO2eijT("insuranceOrderSummary");
    }

    public String ax4dV() {
        return mO2eijT("insuranceVerifyCart");
    }

    public boolean b1ka9() {
        return mK94T("enableVertical16", true);
    }

    public String bJd1xA() {
        return mO2eijT(Ac.RFQ3AA8.GTM_KEY_MOVIE_QR_CODE);
    }

    public String bYzRfh() {
        return mO2eijT("paymentLimitUpdateURl");
    }

    public String baBvqf() {
        return mO2eijT(AddMoneyGTMConstants.KEY_GV_PURCHASE_ENABLE);
    }

    public String bbHLTg0() {
        return mO2eijT("key_site_id");
    }

    public String bsO5Vo() {
        return mO2eijT(CJRConstants.GTM_KEY_WALLET);
    }

    public String bzHsCEa() {
        if (p480pl.MY3jR.mTWLV()) {
            return "https://hawkeye-staging-api.mypaytm.com";
        }
        return (p480pl.MY3jR.uTIfLNK0() || p480pl.MY3jR.oZ7qYn() || p480pl.MY3jR.rjljd6i()) ? "https://hawkeye-qa-api.paytm.com" : kHUok5hr("errorSdkUrl", "https://accounts-analyticsapp.paytm.com");
    }

    public List c1pvtY(String str) {
        try {
            return (List) new Gson().fromJson(kHUok5hr(str, ""), new TypeToken<List<String>>() { // from class: net.one97.paytm.gtm.GTMLoader.7
            }.getType());
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public boolean c8t6q() {
        return mK94T("is_true_time_enabled_new", true);
    }

    public String cNOKsX() {
        return mO2eijT("min_kyc_status_v3_url");
    }

    public int cS1hSU() {
        return pIeOLUO0("trustTimeMaxSignalAgeSec", 0);
    }

    public String cSLNcU() {
        return mO2eijT("roamingEnabled");
    }

    public Object cSo0B(String str, Object obj) {
        JSONArray jSONArrayI2VlO = MockUrlActivity.i2VlO(CJRJarvisApplication.getAppContext());
        if (jSONArrayI2VlO == null || jSONArrayI2VlO.length() <= 0) {
            return obj;
        }
        for (int i10 = 0; i10 < jSONArrayI2VlO.length(); i10++) {
            try {
                JSONObject jSONObject = jSONArrayI2VlO.getJSONObject(i10);
                boolean zEquals = jSONObject.getString("rule_type").equals(UrlUtils.RULE_TYPE_STRING_REPLACEMENT);
                String string = jSONObject.getString(CJRConstants.SEARCH_PATTERN_TAG);
                String string2 = jSONObject.getString(CJRConstants.REPLACEMENT_PATTERN_TAG);
                if (!jSONObject.getBoolean("is_muted")) {
                    if (zEquals && (obj instanceof String)) {
                        String str2 = (String) obj;
                        if (str2.contains(string)) {
                            if (jSONObject.getBoolean(CJRConstants.IS_FULL_REPLACEMENT_TAG)) {
                                return string2;
                            }
                            str = str2.replaceFirst(string, string2);
                            obj = str;
                            return obj;
                        }
                        continue;
                    } else if (str.equals(string)) {
                        if (obj instanceof String) {
                            obj = string2;
                        } else if (obj instanceof Boolean) {
                            obj = Boolean.valueOf(Boolean.parseBoolean(string2));
                        } else if (obj instanceof Integer) {
                            obj = Integer.valueOf(Integer.parseInt(string2));
                        } else if (obj instanceof Long) {
                            obj = Long.valueOf(Long.parseLong(string2));
                        } else if (obj instanceof Float) {
                            obj = Float.valueOf(Float.parseFloat(string2));
                        } else if (obj instanceof Double) {
                            obj = Double.valueOf(Double.parseDouble(string2));
                        }
                    }
                }
            } catch (JSONException e10) {
                e10.getMessage();
            }
        }
        return obj;
    }

    public String ceTXybVl() {
        return mO2eijT("check_user_balance_service");
    }

    public Map cn2fu() {
        try {
            return (Map) new Gson().fromJson(kHUok5hr("h5_vertical_ids", ""), new TypeToken<Map<String, String>>() { // from class: net.one97.paytm.gtm.GTMLoader.2
            }.getType());
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public String d3penA() {
        return mO2eijT("key_child_site_id");
    }

    public List dQccS3() {
        try {
            return (List) new Gson().fromJson(kHUok5hr(SFMiYa.TRUE_TIME_NTP_HOSTS_KEY, SFMiYa.TRUE_TIME_NTP_HOSTS_VALUE), new TypeToken<List<String>>() { // from class: net.one97.paytm.gtm.GTMLoader.12
            }.getType());
        } catch (Exception unused) {
            return new ArrayList(0);
        }
    }

    public String dSqtT() {
        return mO2eijT("promoSearchUrl");
    }

    public String dUI84() {
        return mO2eijT("app_link_replacement_url_grid");
    }

    public String dhljW() {
        return mO2eijT("forgotPassword");
    }

    public JSONObject e0iijGfH(String str) {
        try {
            return new JSONObject(mO2eijT(str));
        } catch (Exception unused) {
            return new JSONObject();
        }
    }

    public String e13FQ6() {
        return kHUok5hr("h5_partner_apps_url", "");
    }

    public boolean e6rmnLZn() {
        return mK94T("paytm_ga_enabled", true);
    }

    public List eGN7m5() {
        try {
            String strMO2eijT = mO2eijT("utilityVerticals");
            return TextUtils.isEmpty(strMO2eijT) ? new ArrayList(0) : Arrays.asList((String[]) new Gson().fromJson(strMO2eijT, String[].class));
        } catch (Exception unused) {
            return new ArrayList(0);
        }
    }

    public List eImdmIyv(String str) {
        try {
            return (List) new Gson().fromJson(kHUok5hr(str, ""), new TypeToken<List<String>>() { // from class: net.one97.paytm.gtm.GTMLoader.8
            }.getType());
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public boolean eLbhX59K() {
        return mK94T("paytmPaymentBankEnabled", false);
    }

    public String eS7gMnr(String str, String str2) {
        return mO2eijT("processTxnAddMoneyURL") + "?mid=" + str + "&orderId=" + str2;
    }

    public Integer eTQUrp() {
        return Integer.valueOf(k1RnCK1W("busOrderSummaryRoundtripVersion"));
    }

    public String eeGvX4e() {
        return mO2eijT("paymentLimitValidateTransactionURL");
    }

    public String egsKh() {
        return mO2eijT(AddMoneyGTMConstants.KEY_CART_VERIFY);
    }

    public String elpzZmY() {
        return mO2eijT("orderStatus4_2");
    }

    public String eszJ2B0a() {
        return mO2eijT("addmoneypassbookhide");
    }

    public boolean ewis9() {
        return mK94T(AddMoneyGTMConstants.KEY_ADD_MONEY_ENABLE_FOR_GV, false);
    }

    public JSONObject f4bPf(String str) {
        try {
            return new JSONObject(mO2eijT(str));
        } catch (Exception unused) {
            return new JSONObject();
        }
    }

    public String fDw2PHn(String str) {
        String strKHUok5hr = kHUok5hr("paymentHeaderText", "");
        return TextUtils.isEmpty(strKHUok5hr) ? str : strKHUok5hr;
    }

    public String fIz14cTt() {
        return mO2eijT("DeleteCard");
    }

    public String fJF5ikJ() {
        return mO2eijT("paytmcashFAQ");
    }

    public String fk0tr() {
        return mO2eijT(AddMoneyGTMConstants.KEY_CART_CHECKOUT);
    }

    public String fxjjp3L(String str, String str2) {
        return hykDcAq(str, CJRJarvisApplication.getAppContext().getAppManager().qLLw0g(str, str2));
    }

    public String g6RGH0() {
        return mO2eijT("paymentLimitDetailURL");
    }

    public String gA0EO() {
        return mO2eijT("cstGetHelpineCallingNumber");
    }

    public int gGesuy64() {
        return pIeOLUO0("location_scheduling_time_sec", 0);
    }

    public String gOqrBax() {
        return p480pl.MY3jR.oZ7qYn() ? "https://hawkeye-ite.paytmbank.com" : mO2eijT("errorSdkBankUrl");
    }

    public String gUh8W() {
        return mO2eijT("userWallet");
    }

    public String gbFHS2() {
        return kHUok5hr("google_safety_net_api_key", null);
    }

    public boolean h50zL1N() {
        return mK94T("ocl_signal_on_sf", false);
    }

    public String hFmLjv() {
        return mO2eijT("orderStatus4_22");
    }

    public boolean hLnhOuCL() {
        return mK94T("show_error_analytics_logs", false);
    }

    public long hOK23P5() {
        return r5PETn("error_sdk_batch_size", 10L);
    }

    public Map hOufK() {
        try {
            return (Map) new Gson().fromJson(mO2eijT("unknow_url_message_map"), new TypeToken<HashMap<String, HashMap<String, String>>>() { // from class: net.one97.paytm.gtm.GTMLoader.1
            }.getType());
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public String hdY4U1I() {
        return mO2eijT("roamingTitle");
    }

    public String hk3cm() {
        return mO2eijT("signout");
    }

    public String htsFy() {
        return mO2eijT("forgotPasswordOTP");
    }

    public String hykDcAq(String str, String str2) {
        if (ywA25jds()) {
            return str2 == null ? (String) cSo0B(str, "") : (String) cSo0B(str, str2);
        }
        return str2;
    }

    public String i8UtiT() {
        return mO2eijT("homescreen_quick_action_v5");
    }

    public String iH2Sq1o7() {
        return mO2eijT("resetPassword");
    }

    public String iQJlO() {
        return mO2eijT("firstCardFormFlow");
    }

    public String iQPti() {
        return kHUok5hr("h5_trustlogin_url", "");
    }

    public String iqeJCB() {
        return kHUok5hr("integrityConfigHttp3", "https://api.paytm.com/securegw/integrity/getIntegrity,https://api.paytm.com/securegw/integrity/verifyIntegrity,2,2000,30,4,10000");
    }

    public String ivfTYNl() {
        return mO2eijT("addressesV3");
    }

    public boolean ixFdeR() {
        return mK94T("p2btomoneytransfer", false);
    }

    public boolean j7Fl83() {
        return mK94T("enableEventFluxLogs", false);
    }

    public String jAM6dcNA() {
        return mO2eijT("getBank");
    }

    public String jAMNa31d() {
        return mO2eijT("resetLoginPassword");
    }

    public boolean jG8vLKI() {
        return mK94T("enableOrder4_22", true);
    }

    public String jNLC3lHE() {
        return mO2eijT("eventFluxLogEnabledUsers");
    }

    public String jQ1un5PA() {
        return mO2eijT("sellerratingFetchFromOrder");
    }

    public List jcL6PiUV(String str) {
        try {
            return (List) new Gson().fromJson(kHUok5hr(str, ""), new TypeToken<List<String>>() { // from class: net.one97.paytm.gtm.GTMLoader.10
            }.getType());
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public List jdF33N() {
        try {
            String strMO2eijT = mO2eijT("cstNveVerticals");
            return TextUtils.isEmpty(strMO2eijT) ? new ArrayList(0) : Arrays.asList((Long[]) new Gson().fromJson(strMO2eijT, Long[].class));
        } catch (Exception unused) {
            return new ArrayList(0);
        }
    }

    public String jwHWK() {
        return mO2eijT("logoutIfRequired");
    }

    public int k1RnCK1W(String str) {
        return pIeOLUO0(str, 0);
    }

    public String k3b39g5() {
        return kHUok5hr("paytmfirstinvitetext", "");
    }

    public String k85yoboL() {
        return mO2eijT("sellerratingPost");
    }

    public boolean kD6QDVn() {
        String strMO2eijT = mO2eijT("p2bLimitValidStates");
        if (strMO2eijT == null) {
            return false;
        }
        String strOuycaSm = ouycaSm(CJRJarvisApplication.getAppContext());
        for (SFMiYa.AAnYcst aAnYcst : SFMiYa.AAnYcst.values()) {
            if (strOuycaSm != null && (strOuycaSm.equalsIgnoreCase(aAnYcst.getWalletUserState()) || strOuycaSm.equalsIgnoreCase(aAnYcst.getv2UserState()))) {
                return Arrays.asList(strMO2eijT.split(",")).contains(aAnYcst.getv2UserState());
            }
        }
        return false;
    }

    public String kHUok5hr(String str, String str2) {
        return hykDcAq(str, CJRJarvisApplication.getAppContext().getAppManager().zPJpxWz(str, str2));
    }

    public Map kOOHmYh() {
        try {
            return (Map) new Gson().fromJson(mO2eijT("phoenix_features_control_android"), new TypeToken<Map<String, Boolean>>() { // from class: net.one97.paytm.gtm.GTMLoader.11
            }.getType());
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public String kYt7w() {
        return mO2eijT("categorymap");
    }

    public String ksKCnVS() {
        return mO2eijT("roamingContent");
    }

    public String kuaYnerb() {
        return kHUok5hr("paytmfirstinvitesubtext", "");
    }

    public String kwniG() {
        return mO2eijT("validatePhone");
    }

    public boolean l7N8t() {
        return mK94T("showToolbarOnCashierPage", true);
    }

    public String lAA5v0F() {
        return mO2eijT(AddMoneyGTMConstants.KEY_TOKEN);
    }

    public String lJEvO() {
        return mO2eijT("updatePhoneV3");
    }

    public String lLajV96G() {
        return mO2eijT("travelBannerType");
    }

    public List lRish(String str) {
        try {
            String strMO2eijT = mO2eijT(str + "WhiteListedUsers");
            return TextUtils.isEmpty(strMO2eijT) ? new ArrayList(0) : Arrays.asList((String[]) new Gson().fromJson(strMO2eijT, String[].class));
        } catch (Exception unused) {
            return new ArrayList(0);
        }
    }

    public String leZeY() {
        return kHUok5hr("prePaymentNotification", "");
    }

    public boolean lfkSI() {
        return mK94T("notification_sdk_enabled", true);
    }

    public Map m7KrVcu() {
        try {
            return (Map) new Gson().fromJson(kHUok5hr("dynamicUriMap", ""), new TypeToken<Map<String, List<String>>>() { // from class: net.one97.paytm.gtm.GTMLoader.5
            }.getType());
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public String m8rcW6() {
        return mO2eijT("updateEmailV3");
    }

    public boolean m9CVKvQy() {
        String strMO2eijT = mO2eijT("p2mLimitValidStates");
        if (strMO2eijT == null) {
            return false;
        }
        String strOuycaSm = ouycaSm(CJRJarvisApplication.getAppContext());
        for (SFMiYa.AAnYcst aAnYcst : SFMiYa.AAnYcst.values()) {
            if (strOuycaSm != null && (strOuycaSm.equalsIgnoreCase(aAnYcst.getWalletUserState()) || strOuycaSm.equalsIgnoreCase(aAnYcst.getv2UserState()))) {
                return Arrays.asList(strMO2eijT.split(",")).contains(aAnYcst.getv2UserState());
            }
        }
        return false;
    }

    public boolean mK94T(String str, boolean z10) {
        Boolean boolIvfTYNl = CJRJarvisApplication.getAppContext().getAppManager().ivfTYNl(str, Boolean.valueOf(z10));
        return ywA25jds() ? ((Boolean) cSo0B(str, boolIvfTYNl)).booleanValue() : boolIvfTYNl.booleanValue();
    }

    public String mO2eijT(String str) {
        return kHUok5hr(str, null);
    }

    public boolean mTWLV() {
        return mK94T("bank_signal_on_vertical", false);
    }

    public int mVdmkF() {
        return pIeOLUO0("referral_association_days", 2);
    }

    public boolean mam7B() {
        return mK94T("upi_enabled", false);
    }

    public List mbqfW(String str) {
        try {
            return (List) new Gson().fromJson(kHUok5hr(str, ""), new TypeToken<List<String>>() { // from class: net.one97.paytm.gtm.GTMLoader.4
            }.getType());
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public String mdZSo() {
        return mO2eijT(AddMoneyGTMConstants.KEY_SAVED_CARD_URL);
    }

    public List mnnFu() {
        try {
            String strMO2eijT = mO2eijT("whiteListedDeeplinkUrls");
            return TextUtils.isEmpty(strMO2eijT) ? new ArrayList(0) : Arrays.asList((String[]) new Gson().fromJson(strMO2eijT, String[].class));
        } catch (Exception unused) {
            return new ArrayList(0);
        }
    }

    public boolean mpAwBV() {
        return mK94T(AddMoneyGTMConstants.KEY_ENABLE_ADD_MONEY_TO_PPB_2, false);
    }

    public boolean mtvoSHYx() {
        return mK94T("isDeepLinkLogEnabled", false);
    }

    public String myMyVU() {
        return mO2eijT("contactUsEnabled");
    }

    public String n40GqHTQ() {
        return mO2eijT("searchurl_v2");
    }

    public String n84TFkA9() {
        return mO2eijT(CJRConstants.GTM_KEY_BASE_URL_KYC);
    }

    public String nCkWf() {
        return mO2eijT("pgCancelOrderNew");
    }

    public boolean nMgzJAb() {
        return mK94T("paytm_ga_mall_enabled", false);
    }

    public String nTsRtF9() {
        return mO2eijT("userInfoUpdation");
    }

    public String nZaGFW() {
        return mO2eijT("localisationDigitalproxyUrl");
    }

    public boolean nuVNgEgU() {
        return mK94T("notification_sdk_mall_enabled", false);
    }

    public String nyeBEo() {
        return mO2eijT(SFMiYa.STORE_FRONT_TYPE_BUS);
    }

    public String o2Yc6s8(String str, String str2, boolean z10) {
        return "https://standinginstruction.paytmbank.com/si/ext/v1/update/markAsPaid?siId=" + str + "&siType=" + str2 + "&markAsPaid=" + z10;
    }

    public String o8XBpFs() {
        return mO2eijT("verifier_do_view");
    }

    public List oFBLnx7() {
        try {
            String strZY0gbzI = zY0gbzI("goldDeeplinkWhitelist");
            if (TextUtils.isEmpty(strZY0gbzI)) {
                strZY0gbzI = mO2eijT("goldDeeplinkWhitelist");
            }
            return TextUtils.isEmpty(strZY0gbzI) ? new ArrayList(0) : Arrays.asList((String[]) new Gson().fromJson(strZY0gbzI, String[].class));
        } catch (Exception unused) {
            return new ArrayList(0);
        }
    }

    public int oG3PNj() {
        return pIeOLUO0("location_night_mode_start_hour", 0);
    }

    public String oZ7qYn() {
        return mO2eijT("app_link_replacement_url_hp");
    }

    public String oZuW0() {
        return kHUok5hr("myoder_h5page_url", "paytmmp://mini-app?aId=d03b0f5439f03985d38c15eb56bb491f25b6b12d&data=eyJzcGFyYW1zIjp7ImNhblB1bGxEb3duIjpmYWxzZSwicHVsbFJlZnJlc2giOmZhbHNlLCJzaG93VGl0bGVCYXIiOmZhbHNlfX0=&url=https://paytm.com/myorders");
    }

    public String oqgjooY() {
        String strMO2eijT = mO2eijT("flyoutCatalogUrl_v2");
        if (TextUtils.isEmpty(strMO2eijT)) {
            return null;
        }
        return strMO2eijT.trim();
    }

    public String osx7Pl0E() {
        return mO2eijT("summary_page_adwork_url");
    }

    public String owktvLvb() {
        return mO2eijT("paymentLimitResendOtpURL");
    }

    public String oyaOvpOs() {
        return mO2eijT(CJRConstants.GTM_KEY_BASE_URL_GOLDEN_GATE);
    }

    public int p5ixf7A() {
        return pIeOLUO0("signal_batch_freq", 0);
    }

    public String pCNha() {
        return mO2eijT("profileResendOTPV3");
    }

    public int pIeOLUO0(String str, int i10) {
        Integer numDUI84 = CJRJarvisApplication.getAppContext().getAppManager().dUI84(str, Integer.valueOf(i10));
        return ywA25jds() ? ((Integer) cSo0B(str, numDUI84)).intValue() : numDUI84.intValue();
    }

    public boolean pOWyalWZ() {
        return pGHyP().mK94T("enableCSTReactFlow", false);
    }

    public String pRC4y() {
        return mO2eijT("passbookISAInfoURL");
    }

    public String pXVfQS() {
        return mO2eijT("getOTP");
    }

    public String pYrsb() {
        return kHUok5hr("signalSdkUrl", "https://sig.paytm.com");
    }

    public String pe41HzYS() {
        return kHUok5hr("integrityConfig", "https://securegw.paytm.in/integrity/getIntegrity,https://securegw.paytm.in/integrity/verifyIntegrity,2,2000,30,4,10000");
    }

    public long pfHToxF(String str) {
        return r5PETn(str, 0L);
    }

    public String pjLCAo() {
        return mO2eijT("P2BBlockedStates");
    }

    public String pv6OM() {
        return mO2eijT("get_authorised_merchant");
    }

    public boolean pwNLHN6() {
        return mK94T("ocl_signal_on_vertical", false);
    }

    public String q1ORKN() {
        return mO2eijT("automaticSubscription");
    }

    public int q621agW() {
        return pIeOLUO0("same_location_iteration_threshold", 0);
    }

    public Map qCP0O() {
        try {
            return (Map) new Gson().fromJson(kHUok5hr("h5_vertical_ids_v2", ""), new TypeToken<Map<String, String>>() { // from class: net.one97.paytm.gtm.GTMLoader.3
            }.getType());
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public String qLLw0g() {
        return mO2eijT("automaticLink");
    }

    public String qTUhfZ() {
        return kHUok5hr("urlPrimeReactV3", "");
    }

    public String r1Qlf() {
        return mO2eijT(AddMoneyGTMConstants.GTM_KEY_PAYTM_GIFT_VOUCHER_PRODUCT_ID);
    }

    public long r5PETn(String str, long j10) {
        Long lRjljd6i = CJRJarvisApplication.getAppContext().getAppManager().rjljd6i(str, Long.valueOf(j10));
        return ywA25jds() ? ((Long) cSo0B(str, lRjljd6i)).longValue() : lRjljd6i.longValue();
    }

    public String rCZ0V() {
        return mO2eijT("hotelsHome");
    }

    public String rD35B() {
        return mO2eijT("pushNotificationSettingsNative");
    }

    public int rE2D9ww() {
        return pIeOLUO0("location_night_mode_end_hour", 0);
    }

    public boolean rFPiQv6() {
        try {
            return pGHyP().mK94T("networkEnableEagerInit_33", false);
        } catch (Exception e10) {
            HicDZW.eLbhX59K("isNetworkEagerInitEnabled - " + e10.getMessage());
            return false;
        }
    }

    public String rGuJugJ() {
        return mO2eijT("trustlistRegx");
    }

    public List rJCQt16() {
        try {
            String strMO2eijT = mO2eijT("bank_vertical_list_v2");
            if (TextUtils.isEmpty(strMO2eijT)) {
                return new ArrayList(0);
            }
            return Arrays.asList((String[]) new Gson().fromJson(strMO2eijT.toLowerCase(), String[].class));
        } catch (Exception unused) {
            return new ArrayList(0);
        }
    }

    public String rJZoEBN() {
        return mO2eijT("userV2AuthUrl");
    }

    public boolean rJf1uA1G() {
        return mK94T("enable_upi_pay_request_dialog_v2", true);
    }

    public int rOicYIrx() {
        return pIeOLUO0("trueTimeNtpConnectTimeOut", ModuleDescriptor.MODULE_VERSION);
    }

    public boolean rjEcYLh() {
        return mK94T("is_prime_enabled_android_v3", false);
    }

    public List rjljd6i(String str) {
        try {
            return (List) new Gson().fromJson(fxjjp3L(str, ""), new TypeToken<List<String>>() { // from class: net.one97.paytm.gtm.GTMLoader.6
            }.getType());
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public boolean roOlr() {
        return mK94T("isSetPasswordMandatory", false);
    }

    public String rrOpSI() {
        return mO2eijT("emailVerificationLink");
    }

    public String rtsRj() {
        return mO2eijT(CJRConstants.GTM_KEY_AUTH);
    }

    public String rxiMtKDl() {
        return mO2eijT("updated_auto_subscription_url");
    }

    public String sMxPLer() {
        return mO2eijT("newBillPaymentStorefront");
    }

    public String sVizei() {
        return mO2eijT("digitalcredit");
    }

    public String sgCXktTD() {
        return mO2eijT("delete_authorised_merchant");
    }

    public String sgXstV() {
        return mO2eijT("accept_payment_merchant_context");
    }

    public boolean sgsBv() {
        return mK94T("showStep2", false);
    }

    public boolean sjlceay() {
        String strMO2eijT = mO2eijT("p2pLimitValidStates");
        if (strMO2eijT == null) {
            return false;
        }
        String strOuycaSm = ouycaSm(CJRJarvisApplication.getAppContext());
        for (SFMiYa.AAnYcst aAnYcst : SFMiYa.AAnYcst.values()) {
            if (strOuycaSm != null && (strOuycaSm.equalsIgnoreCase(aAnYcst.getWalletUserState()) || strOuycaSm.equalsIgnoreCase(aAnYcst.getv2UserState()))) {
                return Arrays.asList(strMO2eijT.split(",")).contains(aAnYcst.getv2UserState());
            }
        }
        return false;
    }

    public boolean smw6jwGK() {
        return mK94T("is_homebannerclick_enabled", false);
    }

    public String supclA() {
        return kHUok5hr("v3UserAddressSv1", "https://accounts.paytm.com/v3/user/address/sv1");
    }

    public String sxIF4R1() {
        return mO2eijT("orderStatus4_15");
    }

    public String t6NhO2() {
        return kHUok5hr("sigFullUrl", "");
    }

    public String tF6en9aP() {
        return mO2eijT("postpaymentdeals");
    }

    public String tLvuDX9() {
        return mO2eijT("profileValidateOTPV3");
    }

    public String tV9jQB5() {
        return mO2eijT("orderdetail");
    }

    public long u4hrVG5i() {
        return r5PETn("langSuggestionPopupShownMinTimeIntervalAndroid", TimeUnit.DAYS.toMillis(7L));
    }

    public String uGNMI() {
        return mO2eijT("verifier_do_verify");
    }

    public String uTIfLNK0() {
        return mO2eijT("getBankList");
    }

    public String uYRSwDm() {
        return mO2eijT("bank_signal_endpoint");
    }

    public String ueK9oLv() {
        return mO2eijT("sellerRating");
    }

    public boolean um2Aw() {
        return mK94T("paytmLogoOnPaymentPage", false);
    }

    public int vBYu1() {
        return k1RnCK1W("roamingSecondTime");
    }

    public String vY04b() {
        return mO2eijT("shopSummary");
    }

    public boolean vZ7b2() {
        return mK94T("showCarousal", false);
    }

    public String vtWRdB6(String str) {
        return mO2eijT(str);
    }

    public String wZvYQ() {
        return mO2eijT("FilteredTransactionHistory");
    }

    public boolean wbdsoq() {
        return mK94T("paytm_location_enabled", true);
    }

    public String wsnPLH() {
        return mO2eijT("SavedCard_thumbnail");
    }

    public List wtGiK9b() {
        try {
            String strMO2eijT = mO2eijT("cstNveVerticals");
            return TextUtils.isEmpty(strMO2eijT) ? new ArrayList(0) : Arrays.asList((String[]) new Gson().fromJson(strMO2eijT, String[].class));
        } catch (Exception unused) {
            return new ArrayList(0);
        }
    }

    public String wzitIAJ8() {
        return mO2eijT("pg_hide_loader_url");
    }

    public int xAepMXB() {
        return k1RnCK1W("showOpenBankAccPopupFrequency");
    }

    public String xaBTL6e() {
        return mO2eijT("thank_you_page_promotion_banner_v2");
    }

    public boolean xh7Miikf() {
        return mK94T("enableOrder4_15", true);
    }

    public String xtDvlagA() {
        return mO2eijT(AddMoneyGTMConstants.KEY_PAYTM_CASH_PRODUCT_ID);
    }

    public boolean xtQACAHT() {
        return mK94T("enableOldGlideImpl", true);
    }

    public boolean yFlnvGrD() {
        return mK94T("enableOrder4_2", true);
    }

    public String yRR2N() {
        return mO2eijT("newPostOrderURL");
    }

    public String yRhi0ouT() {
        return kHUok5hr("pm_lite_app_url", "");
    }

    public String ydGaB1bU() {
        String strMO2eijT = mO2eijT("cstIssueUrl");
        if (TextUtils.isEmpty(strMO2eijT)) {
            strMO2eijT = "https://fulfillment.paytm.com/v2/issues?";
        }
        return strMO2eijT + "is_cst=1&";
    }

    public List yeAakhkZ() {
        try {
            String strMO2eijT = mO2eijT("pfa_description_text");
            return TextUtils.isEmpty(strMO2eijT) ? new ArrayList(0) : Arrays.asList((String[]) new Gson().fromJson(strMO2eijT, String[].class));
        } catch (Exception unused) {
            return new ArrayList(0);
        }
    }

    public boolean ygu2r() {
        return mK94T("isToUseDeferedFlowForAddMoney", true);
    }

    public int yiLiUsMh() {
        return pIeOLUO0("error_sdk_event_scheduling_time_sec", 0);
    }

    public boolean ytuWpJ() {
        return mK94T("enableCSTWidget", true);
    }

    public boolean ywA25jds() {
        return VVpVRy.eszJ2B0a.eszJ2B0a() || p480pl.MY3jR.oZ7qYn() || p480pl.MY3jR.rjljd6i();
    }

    public boolean yxejkub() {
        return mK94T("bank_signal_on_sf", false);
    }

    public String z3luKc() {
        return mO2eijT(CJRConstants.KEY_CART_URL_V2);
    }

    public boolean zDWsfFRp() {
        return mK94T("checkPaymentBankLead", true);
    }

    public List zPJpxWz() {
        try {
            String strMO2eijT = mO2eijT("build_verification");
            if (!TextUtils.isEmpty(strMO2eijT) && !strMO2eijT.equals("")) {
                return Arrays.asList((String[]) new Gson().fromJson(strMO2eijT, String[].class));
            }
            return new ArrayList(0);
        } catch (Exception unused) {
            return new ArrayList(0);
        }
    }

    public String zY0gbzI(String str) {
        return mO2eijT(str);
    }

    public String zgyCN88q() {
        return mO2eijT("insuranceCheckout");
    }

    public String zlPyDfl() {
        return mO2eijT(AddMoneyGTMConstants.KEY_GV_TITLE);
    }

    public boolean znIff() {
        return mK94T("stickyTimerPush", false);
    }

    public String zqwV0() {
        return mO2eijT("orderStatus16");
    }
}
