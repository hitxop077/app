package net.one97.paytm.dynamic.module.mall.communicator.h5;

import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Set;
import net.one97.paytm.dynamic.module.mall.communicator.helper.MPH5EventManager;
import net.one97.paytm.dynamic.module.mall.communicator.module.WXOAuthModule;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRAppCommonUtility;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRNetworkUtils;
import net.one97.paytm.dynamic.module.mall.communicator.util.MallController;
import net.one97.paytm.dynamic.module.mall.communicator.util.MallKeyValueManager;
import net.one97.paytm.dynamic.module.mall.communicator.util.ShareUtils;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.phoenix.PhoenixManager;
import net.one97.paytm.phoenix.core.AAnYcst;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class H5SDKLaucher {
    private static final String BASE_CATALOG_MALL_STAGING_URL = "https://catalog-staging.paytmmall.com/";
    private static final String BASE_CATALOG_MALL_URL = "https://catalog.paytmmall.com/";
    private static final String BASE_CATALOG_STAGING_URL = "https://catalog-staging.paytm.com/";
    private static final String BASE_CATALOG_URL = "https://catalog.paytm.com/";
    private static final String BASE_MIDDLEWARE_STAGING_URL_MALL = "https://middleware-staging.paytmmall.com/";
    private static final String BASE_MIDDLEWARE_STAGING_URL_PAYTM = "https://middleware-staging.paytm.com/";
    private static final String BASE_MIDDLEWARE_URL_MALL = "https://middleware.paytmmall.com/";
    private static final String BASE_MIDDLEWARE_URL_PAYTM = "https://middleware.paytm.com/";
    private static final String BASE_PAYTMMALL_URL = "https://paytmmall.com/";
    private static String BASE_PAYTMSTORE_URL = "https://paytmstores.com/";
    private static final String BASE_STAGING_PAYTMMALL_URL = "https://staging.paytmmall.com/";
    private static final String PARAM_CLIENT = "framework";
    private static final String PARAM_CLIENT_VALUE = "h5App";
    private static final String PARAM_DEBUG = "debug";
    private static final String PARAM_IS_H5_INITIAL_PAGE = "isH5InitialPage";
    private static final String PARAM_NAV_BAR_HEIGHT = "navBarHeight";
    private static final String PARAM_NOTCH_HEIGHT = "notchHeight";
    private static final String PATH_SEARCH = "/search";
    private static final String PATH_SHOP = "/shop/";
    private static final String PATH_SHOP_SEARCH = "/shop/search";
    private static final String PATH_V1 = "/v1/";
    private static final String PATH_V2 = "/v2/";
    private static String TAG = "H5SDKLaucher";

    public static void PaytmStoreURL(String str) {
        BASE_PAYTMSTORE_URL = str;
    }

    private static String appendDefaultParams(String str) {
        try {
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            builderBuildUpon.appendQueryParameter(PARAM_NOTCH_HEIGHT, getNotchHeight());
            builderBuildUpon.appendQueryParameter(PARAM_CLIENT, PARAM_CLIENT_VALUE);
            builderBuildUpon.appendQueryParameter(PARAM_IS_H5_INITIAL_PAGE, "1");
            int i10 = CJRAppCommonUtility.getNavigationBarSize(MallController.getAppContext()).y;
            builderBuildUpon.appendQueryParameter(PARAM_NAV_BAR_HEIGHT, String.valueOf(i10 == 0 ? 0.0f : i10 / Resources.getSystem().getDisplayMetrics().density));
            if (MallController.getInstance().isDebugBuild()) {
                builderBuildUpon.appendQueryParameter(PARAM_DEBUG, String.valueOf(true));
            }
            return builderBuildUpon.build().toString();
        } catch (Exception e10) {
            e10.getMessage();
            return str;
        }
    }

    private static ArrayList<Object> getAvailableProvider() {
        ArrayList<Object> arrayList = new ArrayList<>();
        arrayList.add(new H5FetchValuesForKeysProvider());
        return arrayList;
    }

    public static String getBaseH5Url() {
        return MallKeyValueManager.getInstance().isStagingApp() ? CJRNetworkUtils.applyRulesToUrl(BASE_STAGING_PAYTMMALL_URL) : CJRNetworkUtils.applyRulesToUrl(BASE_PAYTMMALL_URL);
    }

    private static Bundle getH5Bundle() {
        PackageManager packageManager = MallController.getAppContext().getPackageManager();
        Bundle bundle = new Bundle();
        try {
            bundle.putString("pullRefresh", "NO");
            bundle.putString("canPullDown", "NO");
            bundle.putString(PayUtility.DEVICE_NAME, Lx1jI.oFBLnx7());
            bundle.putString("osVersion", String.valueOf(Lx1jI.wzitIAJ8()));
            bundle.putString("applicationName", "PaytmMall");
            bundle.putString("applicationId", CJRConstants.LIBRARY_PACKAGE_NAME);
            bundle.putBoolean("paytmShowTitleBar", false);
            bundle.putString("backBehavior", "back");
            bundle.putBoolean("isWhatsAppPresent", ShareUtils.isApplicationInstalled("com.whatsapp", packageManager));
            return bundle;
        } catch (Exception e10) {
            e10.getMessage();
            return bundle;
        }
    }

    private static String getNotchHeight() {
        return "0";
    }

    private static String getOrderSummaryUrl(String str) {
        return getBaseH5Url() + "shop/summary/" + str;
    }

    private static String getPaytmStoreOrderSummaryUrl(String str) {
        return BASE_PAYTMSTORE_URL + "/" + str;
    }

    public static ArrayList<AAnYcst> getPluginList() {
        ArrayList<AAnYcst> arrayList = new ArrayList<>();
        arrayList.add(new H5CartBridgePlugin());
        arrayList.add(new H5CommonKeyValuePairPlugin());
        arrayList.add(new H5BroadcastPlugin());
        arrayList.add(new H5FireGAEventPlugin());
        arrayList.add(new H5DeeplinkPlugin());
        arrayList.add(new H5GetImagePlugin());
        arrayList.add(new H5SharePlugin(new String[0]));
        arrayList.add(new H5KibanaEventPlugin());
        arrayList.add(new H5ScanActivityPlugin(new String[0]));
        arrayList.add(new H5PostOrderPlugin(new String[0]));
        arrayList.add(new H5LocationPlugin());
        arrayList.add(new H5MyStorePlugin(new String[0]));
        return arrayList;
    }

    public static boolean isH5Enabled() {
        return MallKeyValueManager.getInstance().getBoolean(CJRConstants.IS_H5_ENABLED, true);
    }

    public static void launchH5Page(String str) {
        try {
            MPH5EventManager.INSTANCE.registerCartRefreshEvent();
            PhoenixManager.loadPage(CJRConstants.H5_PUPLIC_KEY, appendDefaultParams(str), null, getH5Bundle(), "deeplink data", false, getPluginList(), getAvailableProvider(), null);
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static boolean openCart() {
        return openCart(null);
    }

    public static boolean openH5OrderSummary(String str, boolean z10) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        openH5Page(z10 ? getPaytmStoreOrderSummaryUrl(str) : getOrderSummaryUrl(str), "mpordersummary");
        return true;
    }

    public static boolean openH5Page(String str, String str2) {
        if (isH5Enabled()) {
            str2.getClass();
            switch (str2) {
                case "itemdetails":
                case "mpordersummary":
                case "product":
                case "cart":
                case "grid":
                case "order_list":
                case "order_details":
                case "checkout":
                    if (!TextUtils.isEmpty(str)) {
                        launchH5Page(parseURL(str));
                    }
                    return true;
            }
        }
        return false;
    }

    public static boolean openOrderDetail(String str, String str2) {
        Uri uri = Uri.parse(getBaseH5Url());
        return openH5Page(String.valueOf(new Uri.Builder().scheme(uri.getScheme()).encodedAuthority(uri.getAuthority()).appendPath("myorders").appendPath(str).appendQueryParameter("selectedItemId", str2).build().normalizeScheme()), CJRConstants.URL_ORDER_DETAILS);
    }

    public static boolean openOrderList() {
        return openH5Page(WXOAuthModule.getOrderListDeepLink(), CJRConstants.URL_ORDER_LIST);
    }

    public static String parseURL(String str) {
        if (str.contains(BASE_MIDDLEWARE_URL_MALL)) {
            str = str.replace(BASE_MIDDLEWARE_URL_MALL, getBaseH5Url());
        } else if (str.contains(BASE_MIDDLEWARE_URL_PAYTM)) {
            str = str.replace(BASE_MIDDLEWARE_URL_PAYTM, getBaseH5Url());
        } else if (str.contains(BASE_CATALOG_MALL_URL)) {
            str = str.replace(BASE_CATALOG_MALL_URL, getBaseH5Url());
        } else if (str.contains(BASE_CATALOG_URL)) {
            str = str.replace(BASE_CATALOG_URL, getBaseH5Url());
        } else if (str.contains(BASE_MIDDLEWARE_STAGING_URL_MALL)) {
            str = str.replace(BASE_MIDDLEWARE_STAGING_URL_MALL, getBaseH5Url());
        } else if (str.contains(BASE_MIDDLEWARE_STAGING_URL_PAYTM)) {
            str = str.replace(BASE_MIDDLEWARE_STAGING_URL_PAYTM, getBaseH5Url());
        } else if (str.contains(BASE_CATALOG_MALL_STAGING_URL)) {
            str = str.replace(BASE_CATALOG_MALL_STAGING_URL, getBaseH5Url());
        } else if (str.contains(BASE_CATALOG_STAGING_URL)) {
            str = str.replace(BASE_CATALOG_STAGING_URL, getBaseH5Url());
        }
        if (str.contains(PATH_V1)) {
            return str.replace(PATH_V1, PATH_SHOP);
        }
        if (str.contains(PATH_V2)) {
            return str.replace(PATH_V2, PATH_SHOP);
        }
        return (!str.contains("/search") || str.contains(PATH_SHOP_SEARCH)) ? str : str.replace("/search", PATH_SHOP_SEARCH);
    }

    public static boolean openCart(String str) {
        String strValueOf = getBaseH5Url() + "cart";
        if (!TextUtils.isEmpty(str)) {
            try {
                Uri uri = Uri.parse(str);
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                Uri uri2 = Uri.parse(strValueOf);
                Uri.Builder builderEncodedAuthority = new Uri.Builder().scheme(uri2.getScheme()).encodedAuthority(uri2.getAuthority());
                builderEncodedAuthority.appendEncodedPath("cart");
                for (String str2 : queryParameterNames) {
                    builderEncodedAuthority.appendQueryParameter(str2, uri.getQueryParameter(str2));
                }
                strValueOf = String.valueOf(builderEncodedAuthority.build().normalizeScheme());
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
        return openH5Page(strValueOf, "cart");
    }
}
