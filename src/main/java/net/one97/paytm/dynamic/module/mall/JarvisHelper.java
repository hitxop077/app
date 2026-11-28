package net.one97.paytm.dynamic.module.mall;

import Ac.HicDZW;
import D7.GU39Hcg;
import D7.RFQ3AA8;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytm.paymentsettings.paytmassist.view.ui.PaytmAssistSettingsActivity;
import java.io.Serializable;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.one97.paytm.AJRAppLockSettingsActivity;
import net.one97.paytm.AJRNotificationSettingsWebview;
import net.one97.paytm.AJRRechargePaymentActivity;
import net.one97.paytm.AJRUpdateMessage;
import net.one97.paytm.DuA2vx;
import net.one97.paytm.R;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.auth.activity.AJRAuthActivity;
import net.one97.paytm.common.entity.recharge.CJRRechargePayment;
import net.one97.paytm.common.entity.replacement.CJRReplacementReason;
import net.one97.paytm.common.entity.shopping.CJRDetailProduct;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.common.entity.shopping.CJROrderedCart;
import net.one97.paytm.common.entity.shopping.CJRParcelTrackingInfo;
import net.one97.paytm.common.entity.shopping.CJRUrlUtmData;
import net.one97.paytm.deeplink.AAnYcst;
import net.one97.paytm.deeplink.Gyx10a;
import net.one97.paytm.deeplink.NUIvmoc;
import net.one97.paytm.deeplink.UjGBKKw;
import net.one97.paytm.dynamic.module.mall.communicator.entity.CJRCartProduct;
import net.one97.paytm.dynamic.module.mall.communicator.entity.CJRItem;
import net.one97.paytm.dynamic.module.mall.communicator.helper.CJRDefaultRequestParam;
import net.one97.paytm.dynamic.module.mall.communicator.helper.IJRCSTProgressBarHandler;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRAppUtility;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.dynamic.module.mall.communicator.util.MallController;
import net.one97.paytm.dynamic.module.mall.communicator.util.NativeCacheUtils;
import net.one97.paytm.dynamic.module.mall.communicator.util.NativeCallback;
import net.one97.paytm.dynamic.module.mall.communicator.util.WeexSerializer;
import net.one97.paytm.dynamic.module.mall.emiSubvention.nativepghelper.MallPGHelper;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.landingpage.activity.AJRMainActivity;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.Utils.Server;
import net.one97.paytm.nativesdk.app.PaytmSDKRequestClient;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.common.model.PaymentIntent;
import net.one97.paytm.nativesdk.emiSubvention.ISubventionProvider;
import net.one97.paytm.nativesdk.emiSubvention.models.BankData;
import net.one97.paytm.nativesdk.emiSubvention.models.PlanDetail;
import net.one97.paytm.savedPaymentItem.AJRSavedPaymentActivity;
import net.one97.paytm.scanner.activity.PaySendActivityV2;
import net.one97.paytm.storefront.GMtmhHQ;
import net.one97.paytm.utils.CpUzy;
import net.one97.paytm.utils.H8UuVVi;
import net.one97.paytm.utils.KPH7ZX6;
import net.one97.paytm.utils.PGzD6265;
import net.one97.paytm.utils.PI2oT3rO;
import net.one97.paytm.utils.XbU7b;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFGsonUtils;
import net.one97.storefront.utils.UrlUtils;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.LNd998w;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public class JarvisHelper {
    private static final String TAG = "JarvisHelper";
    private static JarvisHelper _instance;
    private static MallController _mallControllerInstance;
    private static PaytmSDKRequestClient checkoutListener;
    public static final /* synthetic */ int eszJ2B0a = 0;
    private static boolean isMGV;
    private static ArrayList<CJRItem> recentlyViewedCache;
    private static ISubventionProvider subventionProvider;
    private static Map<String, Class<? extends Activity>> paytmActivityMap = new HashMap();
    static String ALIAS_CLIENT_ID_KEY_MAP = "ALIAS_CLIENT_ID_KEY_MAP";
    static String ATLAS_CLIENT_SECRET_KEY_MAP = "ATLAS_CLIENT_SECRET_KEY_MAP";
    private static HashSet<String> paytmRequiredClassSet = new HashSet<String>() { // from class: net.one97.paytm.dynamic.module.mall.JarvisHelper.1
        {
            add(CJRConstants.LOGIN_SIGNUP);
            add(CJRConstants.PAY_SEND_ACTIVITY);
            add(CJRConstants.MAIN_ACTIVITY);
            add("checkout");
            add(CJRConstants.PAYTM_ASSIST);
            add("language");
            add(CJRConstants.APP_LOCK);
            add(CJRConstants.CHANGE_PASSWORD);
            add(CJRConstants.NOTIFICATION_WEBVIEW);
            add("saved_cards");
            add(CJRConstants.EDIT_PROFILE);
            add("passbook");
            add("notification");
            add(CJRConstants.UPDATE_MESSAGE);
            add(CJRConstants.QRCODE);
        }
    };
    private static HashSet<String> buildConfigConstants = new HashSet<String>() { // from class: net.one97.paytm.dynamic.module.mall.JarvisHelper.2
        {
            add("client_id".toUpperCase());
            add(CJRConstants.CLIENT);
            add(CJRConstants.SECRET_CODE);
            add(CJRConstants.AUTHORIZATION_VALUE);
            add(CJRConstants.WEEX_VERSION_KEY);
            add(CJRConstants.WEEX_BASE_URL);
            add(CJRConstants.BUILD_TYPE);
            add(CJRConstants.SITE_ID);
            add(CJRConstants.USER_ID);
            add("child_site_id".toUpperCase());
            add(CJRConstants.APP_STAMP);
            add(CJRConstants.INVITE_LINK);
            add(CJRConstants.IS_DEBUG);
            add(CJRConstants.VERSION_NAME);
            add(CJRConstants.CONTAINER_ID);
            add(CJRConstants.SCHEMA_NAME);
            add(CJRConstants.DEEPLINK_SCHEME_ID);
            add(JarvisHelper.ALIAS_CLIENT_ID_KEY_MAP);
            add(JarvisHelper.ATLAS_CLIENT_SECRET_KEY_MAP);
        }
    };

    private JarvisHelper(Application application) {
        paytmActivityMap = getPaytmActivityMap();
        recentlyViewedCache = getCachedRecentlyViewedResponse(application);
        CJRAppUtility.setValuesInConstants(getConstantMap());
        CJRDefaultRequestParam.setValuesInConstants(getConstantMap());
    }

    private static void appendIsMGV(CJRHomePageItem cJRHomePageItem) {
        if (cJRHomePageItem == null || TextUtils.isEmpty(cJRHomePageItem.getURL())) {
            return;
        }
        cJRHomePageItem.setUrl(UrlUtils.appendQueryParameter(cJRHomePageItem.getURL(), "isMGV", String.valueOf(isMGV)));
    }

    public static void applyManualPromo(Activity activity, HashMap<String, Object> map, NativeCallback nativeCallback) {
        String strValueOf = String.valueOf(map.get("offerApplyUrl"));
        String strValueOf2 = String.valueOf(map.get("promocode"));
        boolean z10 = Boolean.parseBoolean(String.valueOf(map.get("is_payment_intent_required")));
        if (TextUtils.isEmpty(strValueOf) || TextUtils.isEmpty(strValueOf2)) {
            return;
        }
        new MallPGHelper().applyManualPromo(activity, strValueOf, strValueOf2, nativeCallback, z10);
    }

    private static String constructUrl(String str) {
        return CJRDefaultRequestParam.getDefaultParamsForProductDetailWithoutSSO("https://apiproxy.paytm.com/papi" + str, getApplicationContext());
    }

    private static <T> T convertToPojo(String str, Class<T> cls) {
        return (T) MallController.getInstance().convertToPojo(str, (Class) cls);
    }

    public static Context getApplicationContext() {
        return CJRJarvisApplication.getAppContext();
    }

    public static boolean getBooleanValue(String str, boolean z10) {
        return GTMLoader.pGHyP().mK94T(str, z10);
    }

    public static String getBuildConstant(String str) throws IllegalArgumentException {
        if (getConstantMap().containsKey(str)) {
            return getConstantMap().get(str);
        }
        throw new IllegalArgumentException(getMissingKeys(null, buildConfigConstants, getConstantMap().keySet()));
    }

    public static Class<? extends Activity> getClassFromPaytm(Activity activity, String str) throws IllegalArgumentException {
        if (isPresent(paytmActivityMap, str)) {
            return paytmActivityMap.get(str);
        }
        throw new IllegalArgumentException(getMissingKeys(activity, paytmRequiredClassSet, paytmActivityMap.keySet()));
    }

    public static Map<String, String> getConstantMap() {
        return new HashMap<String, String>() { // from class: net.one97.paytm.dynamic.module.mall.JarvisHelper.6
            {
                put("client_id", p480pl.MY3jR.zDWsfFRp());
                put(CJRConstants.CLIENT, "androidapp");
                boolean z10 = p526r6.MY3jR.eszJ2B0a;
                if (z10) {
                    put(CJRConstants.SECRET_CODE, p480pl.MY3jR.ivfTYNl());
                    put(CJRConstants.AUTHORIZATION_VALUE, p480pl.MY3jR.eszJ2B0a());
                } else {
                    put(CJRConstants.SECRET_CODE, "9a071762-a499-4bd9-914a-4361e7c3f4bc");
                    put(CJRConstants.AUTHORIZATION_VALUE, "Basic bWFya2V0LWFwcDo5YTA3MTc2Mi1hNDk5LTRiZDktOTE0YS00MzYxZTdjM2Y0YmM=");
                }
                put(CJRConstants.BUILD_TYPE, p480pl.MY3jR.eLbhX59K());
                put(CJRConstants.SITE_ID, LNd998w.fIz14cTt());
                put(CJRConstants.USER_ID, LNd998w.gOqrBax(CJRJarvisApplication.getAppContext()));
                put("child_site_id", LNd998w.uYRSwDm());
                put(CJRConstants.APP_STAMP, PGzD6265.qLLw0g());
                put(CJRConstants.INVITE_LINK, KPH7ZX6.aXYSYCVY());
                put(CJRConstants.IS_DEBUG, String.valueOf(z10));
                put(CJRConstants.VERSION_NAME, "1.1");
                put(CJRConstants.SCHEMA_NAME, "paytmmp");
                put(CJRConstants.DEEPLINK_SCHEME_ID, "paytmmp");
                put(JarvisHelper.ATLAS_CLIENT_SECRET_KEY_MAP, "5NoeOrGVfz_6EMwGKDiR2YChPdpdPumDf1YlEd6aXesuxA5dPYvIog==");
                put(JarvisHelper.ALIAS_CLIENT_ID_KEY_MAP, "gBQwdy8VRhUZwL9vOU17u4Gu-VWla8x0NN1HhdTPaXI=");
            }
        };
    }

    private static int getCount(String str) {
        try {
            return new JSONObject(str).optInt(SFMiYa.EXTRA_INTENT_ITEM_COUNT);
        } catch (JSONException e10) {
            e10.getMessage();
            return 0;
        }
    }

    private HashMap<String, Object> getH5Flags(Context context) {
        return p594te.MY3jR.dUI84(context);
    }

    public static synchronized JarvisHelper getInstance() {
        try {
            if (_instance == null) {
                CJRJarvisApplication appContext = CJRJarvisApplication.getAppContext();
                _instance = new JarvisHelper(appContext);
                MallController.initMallApp(appContext);
                _mallControllerInstance = MallController.getInstance();
                _instance.initH5();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return _instance;
    }

    public static int getInt(String str, int i10) {
        return GTMLoader.pGHyP().pIeOLUO0(str, i10);
    }

    public static synchronized void getMallInstance() {
        try {
            CJRJarvisApplication appContext = CJRJarvisApplication.getAppContext();
            if (_instance == null) {
                _instance = new JarvisHelper(appContext);
            }
            MallController.initMallApp(appContext);
            _mallControllerInstance = MallController.getInstance();
            _instance.initH5();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private static String getMissingKeys(Activity activity, Set<String> set, Set<String> set2) {
        Set<String> setSymmetricDifference = symmetricDifference(set, set2);
        String string = activity != null ? activity.getString(R.string.data_missing_text) : " KEYS Missing";
        if (setSymmetricDifference.isEmpty()) {
            return activity != null ? activity.getString(R.string.some_went_wrong) : "something went wrong";
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator<String> it2 = setSymmetricDifference.iterator();
        while (it2.hasNext()) {
            sb2.append(it2.next());
            sb2.append(" ");
        }
        sb2.append(string);
        return String.valueOf(sb2);
    }

    private static net.one97.paytm.dynamic.module.mall.communicator.entity.CJRHomePageItem getRecentlyViewItem(CJRDetailProduct cJRDetailProduct) {
        try {
            net.one97.paytm.dynamic.module.mall.communicator.entity.CJRHomePageItem cJRHomePageItem = new net.one97.paytm.dynamic.module.mall.communicator.entity.CJRHomePageItem();
            cJRHomePageItem.setName(cJRDetailProduct.getmProductName());
            String str = cJRDetailProduct.getparentID();
            if (str == null) {
                str = cJRDetailProduct.getmProductID();
            }
            cJRHomePageItem.setItemID(String.valueOf(str));
            cJRHomePageItem.setImageUrl(cJRDetailProduct.getImageUrl());
            cJRHomePageItem.setUrl(cJRDetailProduct.getmUrl());
            cJRHomePageItem.setUrlType("product");
            return cJRHomePageItem;
        } catch (Exception unused) {
            return null;
        }
    }

    public static ArrayList<CJRItem> getRecentlyViewedItems() {
        recentlyViewedCache = new ArrayList<>();
        syncRecentlyViewedCache();
        return recentlyViewedCache;
    }

    private HashMap<String, Object> getSessionDetails(Context context) {
        return p594te.MY3jR.yxejkub(context);
    }

    private static String getStringParam(HashMap<String, Object> map, String str) {
        return map.containsKey(str) ? String.valueOf(map.get(str)) : "";
    }

    public static String getStringValue(String str, String str2) {
        return GTMLoader.pGHyP().kHUok5hr(str, str2);
    }

    public static void handleDeepLink(Activity activity, Item item) {
        RFQ3AA8 rfq3aa8ELbhX59K = RFQ3AA8.rjljd6i.eLbhX59K(new GU39Hcg("deepLink", "home"));
        rfq3aa8ELbhX59K.uTIfLNK0("deepLink_home");
        if ((activity instanceof AJRMainActivity) && SFMiYa.URL_TYPE_WALLET_PAY.equalsIgnoreCase(item.getUrlType())) {
            ((AJRMainActivity) activity).bbm3Ae8Q();
            CpUzy.eszJ2B0a.eLbhX59K(activity);
        }
        SFGsonUtils sFGsonUtils = SFGsonUtils.INSTANCE;
        CJRHomePageItem cJRHomePageItem = (CJRHomePageItem) sFGsonUtils.getMGson().fromJson(sFGsonUtils.getMGson().toJson(item), CJRHomePageItem.class);
        if (cJRHomePageItem != null) {
            jarvisHandleDeeplink(activity, cJRHomePageItem, item, item.getGaData());
        }
        rfq3aa8ELbhX59K.eszJ2B0a(true);
    }

    public static void handleLink(Activity activity, String str) {
        CJRHomePageItem cJRHomePageItemIvfTYNl = XbU7b.ivfTYNl(activity, str);
        if (cJRHomePageItemIvfTYNl == null || TextUtils.isEmpty(cJRHomePageItemIvfTYNl.getDeeplink())) {
            return;
        }
        Gyx10a.eszJ2B0a.rjljd6i(activity, cJRHomePageItemIvfTYNl.getDeeplink(), NUIvmoc.eszJ2B0a.dUI84(cJRHomePageItemIvfTYNl));
    }

    private static void handleOtherDeeplink(Activity activity, CJRHomePageItem cJRHomePageItem) {
        H8UuVVi.rtsRj("", activity, cJRHomePageItem.getURLType(), cJRHomePageItem, "", 0, null, false, "");
    }

    private static boolean isBankOffer(String str) {
        return Boolean.parseBoolean(str);
    }

    public static boolean isMallApp() {
        return false;
    }

    private static boolean isPresent(Map map, String str) {
        return map.containsKey(str);
    }

    public static boolean isStagingApp() {
        return Lp.RFQ3AA8.eLbhX59K();
    }

    private static boolean isValidData(String str, String str2, String str3) {
        return (!URLUtil.isValidUrl(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) ? false : true;
    }

    public static boolean isWhiteListedURL(String str, Context context) {
        return Lx1jI.e6rmnLZn(GTMLoader.pGHyP().mnnFu(), str, context);
    }

    private static void jarvisHandleDeeplink(Activity activity, CJRHomePageItem cJRHomePageItem, Item item, Map<String, Object> map) {
        String str = "";
        if (item != null) {
            replaceHomeUrlType(item);
            cJRHomePageItem.setUrl(item.getMUrl() != null ? item.getMUrl() : "");
            appendIsMGV(cJRHomePageItem);
            cJRHomePageItem.setUrlType(item.getUrlType() != null ? item.getUrlType() : "");
            cJRHomePageItem.setName(item.getmName());
            str = "paytmmp://" + item.getUrlType() + SFMiYa.DEEPLINK_APPEND_URL + item.getMUrl();
            if (!TextUtils.isEmpty(item.getSearchQuery())) {
                cJRHomePageItem.setSearchTerm(item.getSearchQuery());
            }
        }
        if (map == null) {
            map = new HashMap<>();
        }
        if (p594te.MY3jR.oyaOvpOs(cJRHomePageItem.getURLType())) {
            map.put("extra_home_data", cJRHomePageItem);
            try {
                p594te.MY3jR.bsO5Vo(activity, cJRHomePageItem.getURLType(), updateData(map));
            } catch (Exception e10) {
                e10.getMessage();
            }
        } else if (!TextUtils.isEmpty(str) && item != null) {
            handleOtherDeeplink(activity, cJRHomePageItem);
        }
        setGAData(activity, item, map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setH5Data$0(Context context, String str, p624ud.RFQ3AA8.InterfaceC2281RFQ3AA8 interfaceC2281RFQ3AA8) {
        if (interfaceC2281RFQ3AA8 == null) {
            return;
        }
        str.getClass();
        switch (str) {
            case "mobile":
                interfaceC2281RFQ3AA8.onResult(Lx1jI.jQ1un5PA(context));
                break;
            case "email":
                interfaceC2281RFQ3AA8.onResult(Lx1jI.ajI4U(context));
                break;
            case "flags":
                interfaceC2281RFQ3AA8.onResult(getH5Flags(context));
                break;
            case "USER_SESSION":
                interfaceC2281RFQ3AA8.onResult(getSessionDetails(context));
                break;
        }
    }

    public static void loadPage(Context context, String str, String str2, String str3, int i10, String str4, boolean z10, String str5) {
        H8UuVVi.rJCQt16(context, str, (CJRHomePageItem) convertToPojo(str2, CJRHomePageItem.class), str3, i10, !TextUtils.isEmpty(str4) ? (ArrayList) convertToPojo(str4, new TypeToken<ArrayList<net.one97.paytm.common.entity.CJRItem>>() { // from class: net.one97.paytm.dynamic.module.mall.JarvisHelper.3
        }.getType()) : null, z10, str5, null);
    }

    public static void openCheckoutActivity(Context context, Intent intent, String str, String str2, String str3, String str4, NativeCallback nativeCallback) {
        CJRRechargePayment cJRRechargePayment = (CJRRechargePayment) convertToPojo(str, CJRRechargePayment.class);
        Parcelable parcelable = (CJRParcelTrackingInfo) convertToPojo(str2, CJRParcelTrackingInfo.class);
        intent.putExtra("Recharge_Payment_info", cJRRechargePayment);
        intent.putExtra("tracking_info", parcelable);
        intent.putExtra(SFMiYa.GTM_TRACKING_INFO_STRING, str2);
        intent.putExtra("intent_extra_is_from_mall", true);
        intent.putExtra(SDKConstants.IS_BANK_OFFER, isBankOffer(str3));
        int intExtra = intent.hasExtra(CJRConstants.KEY_REQUEST_CODE) ? intent.getIntExtra(CJRConstants.KEY_REQUEST_CODE, Integer.MIN_VALUE) : Integer.MIN_VALUE;
        setCheckoutListener(context, cJRRechargePayment, nativeCallback, str4);
        setSubventionListener(context, str4, nativeCallback);
        if (context instanceof Activity) {
            resolveIntentByMainApp((Activity) context, intent, "checkout", intExtra);
        }
    }

    private static void openH5CST(Activity activity, final IJRCSTProgressBarHandler iJRCSTProgressBarHandler, Bundle bundle) {
        iJRCSTProgressBarHandler.show();
        AAnYcst.aXYSYCVY(activity, bundle, new DuA2vx() { // from class: net.one97.paytm.dynamic.module.mall.JarvisHelper.4
            @Override // net.one97.paytm.DuA2vx
            public void dismiss() {
                iJRCSTProgressBarHandler.hide();
            }

            @Override // net.one97.paytm.DuA2vx
            public void show() {
                iJRCSTProgressBarHandler.show();
            }
        });
    }

    public static void openPromoListActivity(Activity activity, HashMap<String, Object> map, NativeCallback nativeCallback) {
        CJRCartProduct cJRCartProduct;
        if (map == null || map.get(TooltipItemAddressModel.TYPE_ITEM) == null || (cJRCartProduct = (CJRCartProduct) WeexSerializer.convertToPojo(map.get(TooltipItemAddressModel.TYPE_ITEM).toString(), CJRCartProduct.class)) == null) {
            return;
        }
        String strConstructUrl = constructUrl(cJRCartProduct.getOffersUrl());
        String productId = cJRCartProduct.getProductId();
        String price = cJRCartProduct.getPrice();
        String stringParam = getStringParam(map, "mid");
        boolean z10 = Boolean.parseBoolean(getStringParam(map, "is_freebie"));
        String stringParam2 = getStringParam(map, "promoData");
        String stringParam3 = getStringParam(map, "offerApplyUrl");
        int count = getCount("offerCountObject");
        if (z10 || isValidData(strConstructUrl, productId, price)) {
            new MallPGHelper().openPromoListActivity(activity, strConstructUrl, productId, Double.valueOf(price).doubleValue(), stringParam, nativeCallback, cJRCartProduct, z10, stringParam2, stringParam3, count, cJRCartProduct);
        }
    }

    public static String postRequestBodyForV2() {
        return PGzD6265.mK94T(CJRJarvisApplication.getAppContext(), null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void removePaymentIntent(String str, NativeCallback nativeCallback, PaytmSDKRequestClient.OtherPayOptionsListener otherPayOptionsListener, boolean z10) {
        new MallPGHelper().removePaymentIntent(str, nativeCallback, otherPayOptionsListener, z10);
    }

    private static void replaceHomeUrlType(Item item) {
        if ("homepage".equalsIgnoreCase(item.getUrlType())) {
            item.setUrlType("homepage_secondary");
        }
    }

    public static void resolveIntentByMainApp(Activity activity, Intent intent, String str, int i10) {
        Class<? extends Activity> classFromPaytm;
        if (activity == null || intent == null || activity.isFinishing() || (classFromPaytm = getClassFromPaytm(activity, str)) == null) {
            return;
        }
        intent.setClass(activity, classFromPaytm);
        if (i10 != Integer.MIN_VALUE) {
            activity.startActivityForResult(intent, i10);
        } else {
            activity.startActivity(intent);
        }
    }

    private void saveRecentlyViewed(Context context) {
        if (recentlyViewedCache != null) {
            NativeCacheUtils.getInstance().saveRecentlyViewedJson(context, new Gson().toJson(recentlyViewedCache));
        }
    }

    public static void sendErrorAnalyticsLogs(String str, boolean z10) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        PI2oT3rO.N1vNRFSd n1vNRFSd = (PI2oT3rO.N1vNRFSd) new Gson().fromJson(str, PI2oT3rO.N1vNRFSd.class);
        if (z10) {
            net.one97.paytm.storefront.RFQ3AA8.aXYSYCVY(n1vNRFSd, PI2oT3rO.RFQ3AA8.ApiLog);
        } else {
            net.one97.paytm.storefront.RFQ3AA8.aXYSYCVY(n1vNRFSd, PI2oT3rO.RFQ3AA8.ApiError);
        }
    }

    private static void setCheckoutListener(final Context context, final CJRRechargePayment cJRRechargePayment, final NativeCallback nativeCallback, final String str) {
        checkoutListener = new PaytmSDKRequestClient() { // from class: net.one97.paytm.dynamic.module.mall.JarvisHelper.8
            @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient
            public void applyAnotherOffer(final PaytmSDKRequestClient.ApplyAnotherOfferListener applyAnotherOfferListener) {
                JarvisHelper.removePaymentIntent(str, nativeCallback, new PaytmSDKRequestClient.OtherPayOptionsListener() { // from class: net.one97.paytm.dynamic.module.mall.JarvisHelper.8.1
                    @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient.OtherPayOptionsListener
                    public void onError(PaytmSDKRequestClient.ApiResponseError apiResponseError) {
                        PaytmSDKRequestClient.ApplyAnotherOfferListener applyAnotherOfferListener2 = applyAnotherOfferListener;
                        if (applyAnotherOfferListener2 != null) {
                            applyAnotherOfferListener2.onError(apiResponseError);
                        }
                    }

                    @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient.OtherPayOptionsListener
                    public void setFetchPayOptionsResponse(CJPayMethodResponse cJPayMethodResponse, double d10) {
                        PaytmSDKRequestClient.ApplyAnotherOfferListener applyAnotherOfferListener2 = applyAnotherOfferListener;
                        if (applyAnotherOfferListener2 != null) {
                            applyAnotherOfferListener2.onSuccess();
                        }
                    }
                }, false);
            }

            @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient
            public void doCheckout(PaytmSDKRequestClient.CallbackData callbackData, PaytmSDKRequestClient.OnCheckoutResponse onCheckoutResponse) {
                new MallPGHelper().doCheckout(context, callbackData, onCheckoutResponse, cJRRechargePayment, nativeCallback);
            }

            @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient
            public boolean isConvFeeEnabled() {
                return false;
            }

            @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient
            public void onOtherPayModeSelected(boolean z10, PaytmSDKRequestClient.OtherPayOptionsListener otherPayOptionsListener) {
                JarvisHelper.removePaymentIntent(MallPGHelper.getEMIApplyPromoUrl(str), nativeCallback, otherPayOptionsListener, true);
            }

            @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient
            public void createOrderInfoFragment(PaytmSDKRequestClient.ShowOrderInfoFragment showOrderInfoFragment, Object obj) {
            }

            @Override // net.one97.paytm.nativesdk.app.PaytmSDKRequestClient
            public void verifyCart(PaytmSDKRequestClient.CallbackData callbackData, PaytmSDKRequestClient.OnVerifyResponse onVerifyResponse) {
            }
        };
    }

    public static void setCrashlyticsEmailAndIdentifier() {
        try {
            HicDZW.osx7Pl0E(LNd998w.gOqrBax(getApplicationContext()));
        } catch (Exception unused) {
        }
    }

    private static void setGAData(Context context, Item item, Map<String, Object> map) {
        if (item == null || map == null) {
            return;
        }
        map.put(SFMiYa.LIST_POSITION, Integer.valueOf(item.getPosition()));
        map.put(GAUtil.KEY_PREV_WIDGET_NAME, TextUtils.isEmpty(item.getmTitle()) ? item.getmName() : item.getmTitle());
        p594te.MY3jR.z3luKc(context, (HashMap) map);
    }

    public static void setMGV(boolean z10) {
        isMGV = z10;
    }

    public static boolean setPaymentInstruments(String str, NativeCallback nativeCallback) {
        CJPayMethodResponse cJPayMethodResponse = (CJPayMethodResponse) new Gson().fromJson(str, CJPayMethodResponse.class);
        boolean z10 = cJPayMethodResponse != null;
        if (!z10) {
            MallPGHelper.handleInvalidInstrument(nativeCallback);
            return z10;
        }
        PaytmSDK.setServer(p480pl.MY3jR.mTWLV() ? Server.STAGING : Server.PRODUCTION);
        PaytmSDK.setResponse(cJPayMethodResponse, null);
        return z10;
    }

    public static void setShoppingCart(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        GMtmhHQ.aXYSYCVY(str);
    }

    private static void setSubventionListener(final Context context, final String str, final NativeCallback nativeCallback) {
        subventionProvider = new ISubventionProvider() { // from class: net.one97.paytm.dynamic.module.mall.JarvisHelper.7
            @Override // net.one97.paytm.nativesdk.emiSubvention.ISubventionProvider
            public void fetchTenures(BankData bankData, ArrayList<PaymentIntent> arrayList, JSONObject jSONObject, ISubventionProvider.IBankTenureListener iBankTenureListener) {
                new MallPGHelper().fetchTenures(bankData, arrayList, jSONObject, iBankTenureListener, str, context, nativeCallback);
            }

            @Override // net.one97.paytm.nativesdk.emiSubvention.ISubventionProvider
            public void getBanks(ISubventionProvider.IBankListener iBankListener) {
                new MallPGHelper().getBanks(iBankListener, str, nativeCallback);
            }

            @Override // net.one97.paytm.nativesdk.emiSubvention.ISubventionProvider
            public void showBottomSheet(Context context2, String str2, Double d10, String str3) {
                new MallPGHelper().showBottomSheet(context2, str2, d10, str3);
            }

            @Override // net.one97.paytm.nativesdk.emiSubvention.ISubventionProvider
            public void validateTenure(String str2, String str3, PlanDetail planDetail, ISubventionProvider.IBankValidator iBankValidator, ArrayList<PaymentIntent> arrayList, JSONObject jSONObject) {
                new MallPGHelper().validateTenurePlan(str2, str3, iBankValidator, arrayList, jSONObject, str, nativeCallback);
            }
        };
    }

    public static void setUTMData(Uri uri) {
        CJRUrlUtmData cJRUrlUtmData = new CJRUrlUtmData();
        if (uri.getQueryParameter("utm_source") != null) {
            cJRUrlUtmData.addToUtmSource(uri.getQueryParameter("utm_source"));
        }
        if (uri.getQueryParameter("utm_medium") != null) {
            cJRUrlUtmData.setUtmMedium(uri.getQueryParameter("utm_medium"));
        }
        if (uri.getQueryParameter("utm_term") != null) {
            cJRUrlUtmData.setUtmTerm(uri.getQueryParameter("utm_term"));
        }
        if (uri.getQueryParameter("utm_content") != null) {
            cJRUrlUtmData.setUtmContent(uri.getQueryParameter("utm_content"));
        }
        if (uri.getQueryParameter("utm_campaign") != null) {
            cJRUrlUtmData.setUtmCampaign(uri.getQueryParameter("utm_campaign"));
        }
        cJRUrlUtmData.setFromPush(true);
        CJRJarvisApplication.getAppContext().setUtmData(cJRUrlUtmData);
    }

    private static Set<String> symmetricDifference(Set<String> set, Set<String> set2) {
        for (String str : set2) {
            if (!set.add(str)) {
                set.remove(str);
            }
        }
        return set;
    }

    public static void syncRecentlyViewedCache() {
        try {
            Iterator it2 = ((ArrayList) new Gson().fromJson(NativeCacheUtils.getInstance().getRecentlyViewedJson(), new TypeToken<ArrayList<CJRDetailProduct>>() { // from class: net.one97.paytm.dynamic.module.mall.JarvisHelper.9
            }.getType())).iterator();
            while (it2.hasNext()) {
                recentlyViewedCache.add(getRecentlyViewItem((CJRDetailProduct) it2.next()));
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    private static HashMap<String, Serializable> updateData(Map<String, Object> map) {
        HashMap<String, Serializable> map2 = new HashMap<>();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (entry != null) {
                try {
                    if (entry.getValue() instanceof Serializable) {
                        map2.put(entry.getKey(), (Serializable) entry.getValue());
                    }
                } catch (Exception e10) {
                    e10.getMessage();
                }
            }
        }
        return map2;
    }

    public ArrayList<CJRItem> getCachedRecentlyViewedResponse(Context context) {
        String recentlyViewedJson = NativeCacheUtils.getInstance().getRecentlyViewedJson();
        if (TextUtils.isEmpty(recentlyViewedJson)) {
            return null;
        }
        return (ArrayList) new Gson().fromJson(recentlyViewedJson, new TypeToken<List<Item>>() { // from class: net.one97.paytm.dynamic.module.mall.JarvisHelper.10
        }.getType());
    }

    public PaytmSDKRequestClient getCheckoutListener() {
        return checkoutListener;
    }

    public MallController getMallControllerInstance() {
        getInstance();
        return _mallControllerInstance;
    }

    public Map<String, Class<? extends Activity>> getPaytmActivityMap() {
        return new HashMap<String, Class<? extends Activity>>() { // from class: net.one97.paytm.dynamic.module.mall.JarvisHelper.5
            {
                put(CJRConstants.LOGIN_SIGNUP, AJRAuthActivity.class);
                put(CJRConstants.PAY_SEND_ACTIVITY, PaySendActivityV2.class);
                put(CJRConstants.MAIN_ACTIVITY, AJRMainActivity.class);
                put("checkout", AJRRechargePaymentActivity.class);
                put(CJRConstants.PAYTM_ASSIST, PaytmAssistSettingsActivity.class);
                put(CJRConstants.APP_LOCK, AJRAppLockSettingsActivity.class);
                put(CJRConstants.NOTIFICATION_WEBVIEW, AJRNotificationSettingsWebview.class);
                put("saved_cards", AJRSavedPaymentActivity.class);
                put(CJRConstants.UPDATE_MESSAGE, AJRUpdateMessage.class);
            }
        };
    }

    public ISubventionProvider getSubventionProvider() {
        return subventionProvider;
    }

    public void initH5() {
        if (getApplicationContext() instanceof Application) {
            UjGBKKw.qLLw0g().oyaOvpOs((Application) getApplicationContext());
            if (CJRJarvisApplication.getAppContext() != null) {
                setH5Data(CJRJarvisApplication.getAppContext());
            }
        }
    }

    public void setH5Data(final Context context) {
        p624ud.RFQ3AA8.eszJ2B0a.eszJ2B0a("Mall", new ud.RFQ3AA8.AAnYcst() { // from class: net.one97.paytm.dynamic.module.mall.MY3jR
            @Override // ud.RFQ3AA8.AAnYcst
            public final void eszJ2B0a(String str, p624ud.RFQ3AA8.InterfaceC2281RFQ3AA8 interfaceC2281RFQ3AA8) {
                this.eszJ2B0a.lambda$setH5Data$0(context, str, interfaceC2281RFQ3AA8);
            }
        });
    }

    private static <T> T convertToPojo(String str, Type type) {
        return (T) MallController.getInstance().convertToPojo(str, type);
    }

    public static void openContactUs(Activity activity, String str, String str2, IJRCSTProgressBarHandler iJRCSTProgressBarHandler) {
        Bundle bundle = new Bundle();
        if (!TextUtils.isEmpty(str)) {
            bundle.putSerializable("intent_extra_cst_order_item", (Serializable) convertToPojo(str, CJROrderedCart.class));
        }
        if (!TextUtils.isEmpty(str2)) {
            bundle.putSerializable("intent_extra_cst_order_reasons", (Serializable) convertToPojo(str2, CJRReplacementReason.class));
        }
        openH5CST(activity, iJRCSTProgressBarHandler, bundle);
    }

    public static void setUTMData(String str) {
        CJRUrlUtmData utmData = CJRJarvisApplication.getAppContext().getUtmData();
        if (utmData == null) {
            utmData = new CJRUrlUtmData();
            utmData.addToUtmSource(str);
        } else if (!utmData.isFromPush()) {
            utmData.addToUtmSource(str);
        }
        CJRJarvisApplication.getAppContext().setUtmData(utmData);
    }

    public void openContactUs(Activity activity, String str) {
    }
}
