package net.one97.paytm.dynamic.module.mall.communicator.module;

import aedbszp.MY3jR;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.appsflyer.AdRevenueScheme;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import net.one97.paytm.common.entity.shopping.CJROrderList;
import net.one97.paytm.dynamic.module.mall.JarvisHelper;
import net.one97.paytm.dynamic.module.mall.communicator.entity.CJRShoppingCart;
import net.one97.paytm.dynamic.module.mall.communicator.entity.StringModel;
import net.one97.paytm.dynamic.module.mall.communicator.h5.H5SDKLaucher;
import net.one97.paytm.dynamic.module.mall.communicator.helper.CJRDefaultRequestParam;
import net.one97.paytm.dynamic.module.mall.communicator.helper.MallNetworkManager;
import net.one97.paytm.dynamic.module.mall.communicator.helper.MallSendGTMTag;
import net.one97.paytm.dynamic.module.mall.communicator.helper.NetworkCallback;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRAddressProvider;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRAppUtility;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRServerUtility;
import net.one97.paytm.dynamic.module.mall.communicator.util.MallController;
import net.one97.paytm.dynamic.module.mall.communicator.util.MallKeyValueManager;
import net.one97.paytm.dynamic.module.mall.communicator.util.MallSecuredPrefUtil;
import net.one97.paytm.dynamic.module.mall.communicator.util.NativeCacheUtils;
import net.one97.paytm.dynamic.module.mall.communicator.util.ShareUtils;
import net.one97.paytm.dynamic.module.mall.communicator.util.WeexSerializer;
import net.one97.paytm.utils.PGzD6265;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class WXOAuthModule {
    private static final String FLAG_LOCATION_BRIDGE_ENABLED = "locationBridgeEnabled";
    private static final String FLAG_PAYMENT_INFO_VERSION = "payment_info_version";
    private static final String GENDER_STRING = "gender";
    public static final String OPEN_URL_PARAM_KEY_GRID_ID = "gridId";
    public static final String OPEN_URL_PARAM_KEY_LIST_ID = "listId";
    public static final String OPEN_URL_PARAM_KEY_LIST_TYPE = "listName";
    public static final String OPEN_URL_PARAM_KEY_PARENT_ID = "parent_id";
    public static final String OPEN_URL_PARAM_KEY_POSITION = "position";
    public static final String OPEN_URL_PARAM_KEY_PRODUCT = "product";
    public static final String OPEN_URL_PARAM_KEY_PRODUCT_LIST = "productList";
    public static final String OPEN_URL_PARAM_KEY_SEARCH_CATEGORY = "search_category";
    public static final String OPEN_URL_PARAM_KEY_SEARCH_INPUT_TYPE = "search_input_type";
    public static final String OPEN_URL_PARAM_KEY_SEARCH_OUTPUT_TYPE = "search_output_type";
    public static final String OPEN_URL_PARAM_KEY_SEARCH_TERM = "search_term";
    public static final String OPEN_URL_PARAM_KEY_SEO_URL = "seoUrl";
    public static final String OPEN_URL_PARAM_KEY_URL_TYPE = "urlType";
    public static final String OPEN_URL_PARAM_KEY_WIDGET_LAYOUT_TYPE = "widgetLayoutType";
    public static final String OPEN_URL_PARAM_KEY_WIDGET_POSITION = "widgetPosition";
    private static final String TAG = "WXOAuthModule";
    private static boolean isCartInitInProcess = false;
    private static ArrayList<CartFetchedListener> mCartFetchedListenerList;
    private long mLastClickedTime;

    /* JADX INFO: compiled from: Obfuscated */
    public interface CartFetchedListener {
        void onCartFetched();
    }

    private static Context getApplicationContext() {
        return JarvisHelper.getApplicationContext();
    }

    private static String getCompleteDeeplink(int i10) {
        return "paytmmp://my_orders?tab=" + i10;
    }

    public static HashMap<String, Object> getH5Flags() {
        HashMap<String, Object> map = new HashMap<>();
        map.put(FLAG_PAYMENT_INFO_VERSION, 2);
        map.put(FLAG_LOCATION_BRIDGE_ENABLED, Boolean.TRUE);
        return map;
    }

    public static String getOrderListDeepLink() {
        Uri uri = Uri.parse(H5SDKLaucher.getBaseH5Url());
        return String.valueOf(new Uri.Builder().scheme(uri.getScheme()).encodedAuthority(uri.getAuthority()).appendPath("myorders").build().normalizeScheme());
    }

    private static String getProperName(String str, String str2) {
        if (TextUtils.isEmpty(str) || str.trim().length() <= 0) {
            return (TextUtils.isEmpty(str2) || str2.trim().length() <= 0) ? "" : str2;
        }
        if (TextUtils.isEmpty(str2) || str2.trim().length() <= 0) {
            return str;
        }
        return str + " " + str2;
    }

    public static HashMap<String, Object> getSessionDetails() {
        initializeCart(getApplicationContext(), null);
        HashMap<String, Object> map = new HashMap<>();
        String buildConstant = MallController.getInstance().getBuildConstant("child_site_id".toUpperCase());
        String siteId = CJRAppUtility.getSiteId();
        map.put("child_site_id", buildConstant);
        map.put("site_id", siteId);
        String cartID = CJRServerUtility.getCartID();
        if (cartID != null) {
            map.put("cart_id", cartID);
        }
        if (CJRAppUtility.getUserId() != null) {
            map.put("user_id", CJRAppUtility.getUserId());
        }
        String properName = getProperName(Lx1jI.bJd1xA(getApplicationContext()), Lx1jI.rD35B(getApplicationContext()));
        if (TextUtils.isEmpty(properName)) {
            if (!TextUtils.isEmpty(Lx1jI.supclA(getApplicationContext()))) {
                properName = Lx1jI.dPwO8aR(Lx1jI.supclA(getApplicationContext())).trim();
            } else if (TextUtils.isEmpty(Lx1jI.jQ1un5PA(getApplicationContext()))) {
                String strIQPti = Lx1jI.iQPti(getApplicationContext());
                if (!TextUtils.isEmpty(strIQPti)) {
                    properName = strIQPti.trim();
                }
            } else {
                properName = Lx1jI.iQPti(getApplicationContext());
            }
        }
        String strBsO5Vo = MallSecuredPrefUtil.getPref(getApplicationContext()).bsO5Vo(CJRConstants.KEY_H5_KYC_DISPLAY_NAME, properName, false);
        if (CJRAppUtility.isUserSignedIn(getApplicationContext())) {
            if (!TextUtils.isEmpty(strBsO5Vo)) {
                map.put("display_name", strBsO5Vo);
            }
            String strOZuW0 = Lx1jI.oZuW0(getApplicationContext());
            String strPv6OM = Lx1jI.pv6OM(getApplicationContext());
            String str = (String) Lx1jI.kuaYnerb(getApplicationContext()).get("gender");
            if (!TextUtils.isEmpty(strOZuW0)) {
                map.put("gender", strOZuW0);
            } else if (!TextUtils.isEmpty(strPv6OM)) {
                map.put("gender", strPv6OM);
            } else if (!TextUtils.isEmpty(str)) {
                map.put("gender", str);
            }
            map.put("user_image_url", Lx1jI.k3b39g5(getApplicationContext()));
            map.put(AdRevenueScheme.COUNTRY, CJRAddressProvider.getCountry(getApplicationContext()));
            map.put("city_name", CJRAddressProvider.getCityName(getApplicationContext()));
        }
        DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
        map.put(SFMiYa.WIDTH, Integer.valueOf(displayMetrics.widthPixels));
        map.put("height", Integer.valueOf(displayMetrics.heightPixels));
        map.putAll(CJRDefaultRequestParam.getDefaultParamsAsMap(true));
        map.put("jsonContext", CJRAppUtility.postRequestBodyForV2());
        map.put("addressApiHeader", CJRServerUtility.getHeader());
        MallSendGTMTag.sendCustomEventMap(map);
        MallSendGTMTag.addDeviceInfoMap(map, getApplicationContext());
        return map;
    }

    public static String getVerticalId(CJROrderList cJROrderList) {
        try {
            return String.valueOf(cJROrderList.getOrderItems().get(0).getProduct().getVerticalLabel());
        } catch (IndexOutOfBoundsException | NullPointerException unused) {
            return "0";
        }
    }

    public static void handleNativeShare(Activity activity, HashMap<String, Object> map, String str) {
        if (activity == null || map == null) {
            return;
        }
        if (CJRAppUtility.isNetworkAvailable(activity)) {
            new ShareUtils().downloadImages(str, activity, map.get("text").toString(), map.get("url").toString());
        } else {
            Toast.makeText(activity, "Please connect to internet!", 0).show();
        }
    }

    public static void handleScanClick(Activity activity, boolean z10, int i10) {
        Intent intent = new Intent();
        intent.putExtra("scan_only", true);
        intent.putExtra("barcode_only", z10);
        intent.putExtra("nearex_scan", true);
        intent.putExtra("imei_validate", z10);
        JarvisHelper.resolveIntentByMainApp(activity, intent, CJRConstants.PAY_SEND_ACTIVITY, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void handleSucessResponse(CJRShoppingCart cJRShoppingCart) {
        if (cJRShoppingCart == null) {
            return;
        }
        if (cJRShoppingCart.getCart() != null && cJRShoppingCart.getCart().getCartItems() != null && cJRShoppingCart.getCart().getmCartId() != null) {
            CJRServerUtility.setCartId(cJRShoppingCart.getCart().getmCartId());
        }
        ArrayList<CartFetchedListener> arrayList = mCartFetchedListenerList;
        if (arrayList != null) {
            for (CartFetchedListener cartFetchedListener : arrayList) {
                if (isListenerActive(cartFetchedListener)) {
                    cartFetchedListener.onCartFetched();
                }
            }
        }
        isCartInitInProcess = false;
        mCartFetchedListenerList = null;
    }

    public static void initializeCart(final Context context, CartFetchedListener cartFetchedListener) {
        if (context == null) {
            return;
        }
        if (MallController.getShoppingCart() != null && !TextUtils.isEmpty(CJRServerUtility.getCartID())) {
            if (cartFetchedListener != null) {
                cartFetchedListener.onCartFetched();
                return;
            }
            return;
        }
        if (mCartFetchedListenerList == null) {
            mCartFetchedListenerList = new ArrayList<>();
        }
        if (cartFetchedListener != null) {
            mCartFetchedListenerList.add(cartFetchedListener);
        }
        if (isCartInitInProcess) {
            return;
        }
        isCartInitInProcess = true;
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        HashMap<String, String> mapAddSSOTokenInHeader = CJRAppUtility.addSSOTokenInHeader(map, context);
        String string = MallKeyValueManager.getInstance().getString(CJRConstants.KEY_CART_URL_V2);
        String cartID = CJRServerUtility.getCartID();
        if (cartID != null) {
            string = string + "/" + cartID;
        }
        MallNetworkManager.performNetworkCall(context, MallNetworkManager.MethodType.GET, string + CJRDefaultRequestParam.getDefaultParams(context, false), null, mapAddSSOTokenInHeader, new StringModel(), new NetworkCallback() { // from class: net.one97.paytm.dynamic.module.mall.communicator.module.WXOAuthModule.1
            @Override // net.one97.paytm.dynamic.module.mall.communicator.helper.NetworkCallback
            public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
                WXOAuthModule.isCartInitInProcess = false;
            }

            @Override // net.one97.paytm.dynamic.module.mall.communicator.helper.NetworkCallback
            public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
                String data = ((StringModel) iJRPaytmDataModel).getData();
                if (TextUtils.isEmpty(data)) {
                    return;
                }
                NativeCacheUtils.getInstance().saveCartJson(context, data);
                WXOAuthModule.handleSucessResponse((CJRShoppingCart) WeexSerializer.convertToPojo(data, CJRShoppingCart.class));
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean isListenerActive(CartFetchedListener cartFetchedListener) {
        if ((cartFetchedListener instanceof Fragment) && ((Fragment) cartFetchedListener).isAdded()) {
            return true;
        }
        return (cartFetchedListener instanceof AppCompatActivity) && !((AppCompatActivity) cartFetchedListener).isFinishing();
    }

    public static HashMap<String, String> jsonToMap(String str) throws JSONException {
        HashMap<String, String> map = new HashMap<>();
        JSONObject jSONObject = new JSONObject(str);
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, jSONObject.getString(next));
        }
        return map;
    }

    public static void launchDeeplinkForOrderDetails(Activity activity, String str) {
        int i10 = 0;
        str.getClass();
        switch (str) {
            case "Transport":
            case "Recharge":
                i10 = 1;
                break;
            case "Deals":
                i10 = 5;
                break;
        }
        PGzD6265.sMxPLer(getCompleteDeeplink(i10), activity, "");
    }

    public static void sendBroadcast(HashMap<String, Object> map, Activity activity) {
        if (!map.containsKey("broadcastKey") || activity == null) {
            return;
        }
        String strValueOf = String.valueOf(map.get("broadcastKey"));
        String strValueOf2 = map.containsKey("broadcastData") ? String.valueOf(map.get("broadcastData")) : null;
        Intent intent = new Intent(CJRConstants.WEEX_SEND_BROADCAST_NAME);
        intent.putExtra("broadcastKey", strValueOf);
        intent.putExtra("broadcastData", strValueOf2);
        MY3jR.aXYSYCVY(activity).zDWsfFRp(intent);
    }

    public static void sendCustomEventMap(HashMap map) {
        MallSendGTMTag.sendCustomEventMap(map);
    }

    public static void sendCustomEventWithMap(String str, Map map) {
        MallSendGTMTag.sendCustomEventWithMap(str, map);
    }
}
