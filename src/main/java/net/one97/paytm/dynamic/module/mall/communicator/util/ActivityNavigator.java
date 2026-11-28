package net.one97.paytm.dynamic.module.mall.communicator.util;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import net.one97.paytm.AJRWebViewActivity;
import net.one97.paytm.deeplink.Gyx10a;
import net.one97.paytm.deeplink.NUIvmoc;
import net.one97.paytm.dynamic.module.mall.JarvisHelper;
import net.one97.paytm.dynamic.module.mall.communicator.entity.CJRHomePageItem;
import net.one97.paytm.dynamic.module.mall.communicator.h5.H5SDKLaucher;
import net.one97.paytm.dynamic.module.mall.communicator.helper.CJRDefaultRequestParam;
import net.one97.paytm.searchv2.ui.AJRSearchActivityV2;
import net.one97.paytm.sflanding.activity.SFDeeplinkActivity;
import net.one97.storefront.utils.LogUtils;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class ActivityNavigator {
    private static ActivityNavigator _instance;
    private Map<String, String> mActivityUrlsNativeMaps = Collections.unmodifiableMap(getActivityNavigateMap());
    private Set<String> mActivityUrlsMap = Collections.unmodifiableSet(getActivityMap());
    private Set<String> mMallUrlSet = Collections.unmodifiableSet(getMallFlavourClasses());

    private ActivityNavigator() {
    }

    private void addDataForGrid(CJRHomePageItem cJRHomePageItem, Intent intent) {
        if (cJRHomePageItem.isFromReqDelivery()) {
            intent.putExtra("is_from_req_delivery", true);
        }
    }

    private void addDataForUTM(String str, CJRHomePageItem cJRHomePageItem, Intent intent) {
        if (str == null || !str.equalsIgnoreCase("signin_profile")) {
            return;
        }
        intent.putExtra("redirectVertical", "login_signup");
        intent.putExtra("utmsource", (cJRHomePageItem == null || TextUtils.isEmpty(cJRHomePageItem.getUtmSource())) ? null : cJRHomePageItem.getUtmSource());
    }

    private void addDataForVibe(String str, Intent intent, CJRHomePageItem cJRHomePageItem) {
        if (str == null || !str.equalsIgnoreCase("vibe")) {
            return;
        }
        intent.putExtra("resultant fragment type", "vibe");
        intent.putExtra("category", cJRHomePageItem.getmVibeCategory());
        intent.putExtra("article_id", cJRHomePageItem.getmVibeArticleId());
    }

    private void addDataForWishList(String str, Intent intent) {
        if (str == null || !str.equalsIgnoreCase("wishlist")) {
            return;
        }
        intent.putExtra("need_wishlist_open", true);
        intent.putExtra("wishlist_source", SFMiYa.WISH_LIST_SOURCE_ACCOUNT);
    }

    private void addDefaultParamsFromMap(Intent intent, HashMap<String, Serializable> map) {
        if (intent == null || map == null) {
            return;
        }
        for (String str : map.keySet()) {
            intent.putExtra(str, map.get(str));
        }
    }

    private void addParamsForHomePageLaunch(String str, Intent intent, Context context, String str2) {
        if (str != null && str.equalsIgnoreCase("mall")) {
            intent.putExtra("resultant fragment type", "mall");
        }
        if (str != null && str.equalsIgnoreCase("updates")) {
            intent.putExtra("resultant fragment type", "updates");
        }
        intent.putExtra("sf_deeplink", str2);
    }

    private HashSet<String> getActivityMap() {
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add("my_orders");
        hashSet.add("profile");
        hashSet.add("myprofile");
        hashSet.add("product");
        hashSet.add("homepage_secondary");
        hashSet.add("itemdetails");
        hashSet.add("grid");
        hashSet.add("smart_list");
        hashSet.add("list");
        hashSet.add("embed");
        hashSet.add("mpordersummary");
        hashSet.add("cart");
        hashSet.add("expresscart");
        hashSet.add("checkout");
        hashSet.add(SFMiYa.URL_TYPE_SHARE_EARN);
        return hashSet;
    }

    private Map<String, String> getActivityNavigateMap() {
        HashMap map = new HashMap();
        map.put("homepage_secondary", SFDeeplinkActivity.class.getName());
        map.put("search", AJRSearchActivityV2.class.getName());
        map.put("manage_fastag", "H5Page");
        map.put("embed", AJRWebViewActivity.class.getName());
        return map;
    }

    public static synchronized ActivityNavigator getInstance() {
        try {
            if (_instance == null) {
                _instance = new ActivityNavigator();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return _instance;
    }

    private HashSet<String> getMallFlavourClasses() {
        HashSet<String> hashSet = new HashSet<>();
        hashSet.add("my_orders");
        hashSet.add("profile");
        hashSet.add("myprofile");
        hashSet.add("embed");
        hashSet.add("search");
        return hashSet;
    }

    private void handleExternalDeeplinkType(CJRHomePageItem cJRHomePageItem, Context context) {
        String url = cJRHomePageItem.getURL();
        if (URLUtil.isValidUrl(url)) {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(CJRDefaultRequestParam.appendWebUrlParams(context, url, SFMiYa.ORDER_SUMMARY_TYPE_BROWSER, "1")));
            if (intent.resolveActivity(context.getPackageManager()) != null) {
                context.startActivity(intent);
            }
        }
    }

    private boolean isH5Launched(String str, CJRHomePageItem cJRHomePageItem) {
        String url;
        if (cJRHomePageItem != null && cJRHomePageItem.getURL().startsWith("ACTIVATE_FASTAG")) {
            return false;
        }
        if (cJRHomePageItem != null) {
            url = cJRHomePageItem.getURL();
            if (TextUtils.isEmpty(url)) {
                return false;
            }
        } else {
            url = "";
        }
        return H5SDKLaucher.openH5Page(url, str);
    }

    private void modifyData(CJRHomePageItem cJRHomePageItem, HashMap<String, Serializable> map) {
        cJRHomePageItem.setSearchType(cJRHomePageItem.getSearchType());
        cJRHomePageItem.setSearchResultType(cJRHomePageItem.getSearchResultType());
        cJRHomePageItem.setAutoSuggestMetaData(cJRHomePageItem.getAutoSuggestMetaData());
        String searchKey = cJRHomePageItem.getSearchKey();
        if (searchKey != null) {
            cJRHomePageItem.setSearchTerm(searchKey);
            cJRHomePageItem.setSearcKey(searchKey);
            cJRHomePageItem.setTitle(searchKey);
        }
        String searchCategory = cJRHomePageItem.getSearchCategory();
        if (searchCategory != null) {
            cJRHomePageItem.setSearchCategory(searchCategory);
        }
        cJRHomePageItem.setSearchUrl(cJRHomePageItem.getURL());
        map.put("is_deep_linking_data", Boolean.valueOf(cJRHomePageItem.isDeepLinking()));
        if (!TextUtils.isEmpty(cJRHomePageItem.getSearchType()) && !cJRHomePageItem.getSearchType().equalsIgnoreCase("popularsearch")) {
            map.put("is_normal_search", Boolean.TRUE);
        }
        if (cJRHomePageItem.isFromFromSearch()) {
            map.put("is_from_search", Boolean.TRUE);
        }
    }

    private void modifyDataModelForOrderDetail(CJRHomePageItem cJRHomePageItem, String str) {
        try {
            cJRHomePageItem.setCstItemId(Uri.parse(str).getQueryParameter("item_id"));
            if (str.contains("myOrders/") && str.contains("/detail")) {
                cJRHomePageItem.setCstOrderId(str.substring(str.indexOf("myOrders/") + 9, str.indexOf("/detail")));
            }
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    private void takeActionForSearch(CJRHomePageItem cJRHomePageItem, Intent intent, String str) {
        if ("deeplinking".equalsIgnoreCase(str) || cJRHomePageItem == null) {
            intent.putExtra("extra_home_data", cJRHomePageItem);
        } else {
            cJRHomePageItem.setCategoryId(null);
        }
        intent.putExtra("is_from_search", true);
    }

    public void checkDeepLinking(Activity activity, String str) {
        CJRHomePageItem cJRDataItemFromUrl = DeepLinkBeanFactory.getCJRDataItemFromUrl(activity, str, "");
        HashMap<String, Serializable> map = new HashMap<>();
        if (cJRDataItemFromUrl == null || !MallController.isPaytmMallDeeplink(cJRDataItemFromUrl.getURLType())) {
            Gyx10a.eszJ2B0a.rjljd6i(activity, str, NUIvmoc.eszJ2B0a.osx7Pl0E(str));
            return;
        }
        cJRDataItemFromUrl.getDeeplink();
        map.put("extra_home_data", cJRDataItemFromUrl);
        map.put("origin", "deeplinking");
        modifyData(cJRDataItemFromUrl, map);
        loadPage(activity, cJRDataItemFromUrl.getURLType(), map);
    }

    public Set<String> getmActivityUrlsMap() {
        return this.mActivityUrlsMap;
    }

    public Set<String> getmMallUrlSet() {
        return this.mMallUrlSet;
    }

    public void loadPage(Context context, String str, HashMap<String, Serializable> map) {
        String url;
        CJRHomePageItem cJRHomePageItem = (CJRHomePageItem) WeexSerializer.getMallModel(map.get("extra_home_data"), CJRHomePageItem.class);
        if (cJRHomePageItem == null || TextUtils.isEmpty(cJRHomePageItem.getDeeplink())) {
            url = "";
        } else {
            CJRHomePageItem cJRHomePageItemBeanMaker = DeepLinkBeanFactory.beanMaker(context, cJRHomePageItem.getDeeplink());
            if (cJRHomePageItemBeanMaker == null) {
                return;
            } else {
                url = cJRHomePageItemBeanMaker.getURL();
            }
        }
        if (cJRHomePageItem != null && cJRHomePageItem.getURL() == null) {
            cJRHomePageItem.setUrl(url);
            map.put("extra_home_data", cJRHomePageItem);
        }
        if (str.equals("deals")) {
            str = DeepLinkBeanFactory.getUrlTypeFormURL(url, str);
        }
        str.getClass();
        switch (str) {
            case "my_orders":
                H5SDKLaucher.openOrderList();
                return;
            case "wishlist":
                if (!TextUtils.isEmpty(CJRServerUtility.getSSOToken(context))) {
                    H5SDKLaucher.openH5Page(JarvisHelper.getStringValue(CJRConstants.GTM_KEY_WISHLIST_H5, ""), "product");
                    return;
                }
                Intent intent = new Intent();
                intent.putExtra("deeplink", "paytmmp://wishlist");
                if (context instanceof Activity) {
                    JarvisHelper.resolveIntentByMainApp((Activity) context, intent, CJRConstants.LOGIN_SIGNUP, 111);
                    return;
                }
                return;
            case "itemdetails":
                if (TextUtils.isEmpty(CJRServerUtility.getSSOToken(context)) || cJRHomePageItem == null) {
                    return;
                }
                modifyDataModelForOrderDetail(cJRHomePageItem, url);
                H5SDKLaucher.openOrderDetail(cJRHomePageItem.getCstOrderId(), cJRHomePageItem.getCstItemId());
                return;
            case "mpordersummary":
                H5SDKLaucher.openH5Page(url, str);
                return;
            case "product":
            case "grid":
                if (cJRHomePageItem != null && isH5Launched(str, cJRHomePageItem)) {
                    return;
                }
                break;
            case "manage_fastag":
                if (cJRHomePageItem != null && !TextUtils.isEmpty(cJRHomePageItem.getURL()) && cJRHomePageItem.getURL().startsWith("http")) {
                    H5SDKLaucher.launchH5Page(cJRHomePageItem.getURL());
                    return;
                }
                H5SDKLaucher.launchH5Page(H5SDKLaucher.getBaseH5Url() + "manage-fastag");
                return;
            case "cart":
            case "checkout":
                if (!TextUtils.isEmpty(CJRServerUtility.getSSOToken(context))) {
                    H5SDKLaucher.openCart(url);
                    return;
                }
                Intent intent2 = new Intent();
                intent2.putExtra("deeplink", "paytmmp://cart");
                if (context instanceof Activity) {
                    JarvisHelper.resolveIntentByMainApp((Activity) context, intent2, CJRConstants.LOGIN_SIGNUP, 111);
                    return;
                }
                return;
            case "expresscart":
                return;
        }
        String str2 = this.mActivityUrlsNativeMaps.get(str);
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            if ("external".equalsIgnoreCase(str) && cJRHomePageItem != null) {
                handleExternalDeeplinkType(cJRHomePageItem, context);
                return;
            }
            Intent intent3 = new Intent(context, Class.forName(str2));
            String strValueOf = String.valueOf(map.get("From"));
            addDefaultParamsFromMap(intent3, map);
            if ("grid".equalsIgnoreCase(str) || "smart_list".equalsIgnoreCase(str) || "list".equalsIgnoreCase(str)) {
                addDefaultParamsFromMap(intent3, map);
                if (cJRHomePageItem != null) {
                    addDataForGrid(cJRHomePageItem, intent3);
                }
            }
            if ("search".equals(str)) {
                takeActionForSearch(cJRHomePageItem, intent3, strValueOf);
            }
            try {
                if (!TextUtils.isEmpty(strValueOf)) {
                    intent3.putExtra("origin", URLEncoder.encode(strValueOf, "UTF-8"));
                }
            } catch (UnsupportedEncodingException unused) {
            }
            addParamsForHomePageLaunch(str, intent3, context, cJRHomePageItem.getDeeplink());
            addDataForVibe(str, intent3, cJRHomePageItem);
            addDataForWishList(str, intent3);
            addDataForUTM(str, cJRHomePageItem, intent3);
            if (!(context instanceof Activity)) {
                intent3.setFlags(268435456);
            }
            context.startActivity(intent3);
        } catch (Exception e10) {
            e10.toString();
        }
    }
}
