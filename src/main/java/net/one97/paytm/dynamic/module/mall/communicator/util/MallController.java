package net.one97.paytm.dynamic.module.mall.communicator.util;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.one97.paytm.common.entity.recharge.CJRRechargePayment;
import net.one97.paytm.common.entity.shopping.CJRParcelTrackingInfo;
import net.one97.paytm.common.entity.shopping.WishListProduct;
import net.one97.paytm.dynamic.module.mall.JarvisHelper;
import net.one97.paytm.dynamic.module.mall.communicator.entity.CJRHomePageItem;
import net.one97.paytm.dynamic.module.mall.communicator.entity.CJRItem;
import net.one97.paytm.dynamic.module.mall.communicator.entity.CJRShoppingCart;
import net.one97.paytm.dynamic.module.mall.communicator.helper.PaytmH5ManagerImpl;
import net.one97.paytm.storefront.SFCommunicationListenerImpl;
import net.one97.storefront.common.SFArtifact;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class MallController {
    private static final String TAG = "net.one97.paytm.dynamic.module.mall.communicator.util.MallController";
    private static MallController mInstance;
    private static Application sAppContext;
    private Set<String> mallClasses = new HashSet();

    private MallController() {
    }

    private static String appendMGV(String str, boolean z10) {
        return (TextUtils.isEmpty(str) || !z10) ? str : Uri.parse(str).buildUpon().appendQueryParameter("isMGV", "true").toString();
    }

    public static void createInstance() {
        if (mInstance == null) {
            mInstance = new MallController();
        }
    }

    private static void createMallInstance() {
        try {
            int i10 = JarvisHelper.eszJ2B0a;
            for (Method method : JarvisHelper.class.getDeclaredMethods()) {
                if (method.getName().equalsIgnoreCase("getMallInstance")) {
                    method.invoke(null, null);
                    return;
                }
            }
        } catch (Exception e10) {
            e10.getMessage();
        }
    }

    public static Context getAppContext() {
        return sAppContext;
    }

    public static int getCartCount(Context context) {
        return CJRServerUtility.getCartCount();
    }

    public static MallController getInstance() {
        synchronized (MallController.class) {
            try {
                if (mInstance == null) {
                    createMallInstance();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return mInstance;
    }

    private Set<String> getMallClasses() {
        return this.mallClasses;
    }

    public static String getPincode(Context context) {
        return CJRAddressProvider.getPincode(context);
    }

    private static ArrayList<String> getProductUrls(ArrayList<? extends CJRItem> arrayList, boolean z10) {
        ArrayList<String> arrayList2 = new ArrayList<>();
        if (arrayList != null) {
            for (int i10 = 0; i10 < arrayList.size(); i10++) {
                if (arrayList.get(i10).getURL() != null) {
                    arrayList2.add(appendMGV(arrayList.get(i10).getURL(), z10));
                }
            }
        }
        return arrayList2;
    }

    public static CJRShoppingCart getShoppingCart() {
        return NativeCacheUtils.getInstance().getShoppingCart();
    }

    public static String getUserName(Context context) {
        return CJRAddressProvider.getUserName(context);
    }

    private static void initH5() {
        if (JarvisHelper.isMallApp()) {
            PaytmH5ManagerImpl.INSTANCE.init(sAppContext, CJRConstants.H5_PUPLIC_KEY);
        }
    }

    public static void initMallApp(Application application) {
        sAppContext = application;
        createInstance();
        getInstance().makeDeeplinkMap();
        SFArtifact.init(application, new SFCommunicationListenerImpl());
        CommonStorageUtil.getInstance().init(getAppContext(), null);
        initH5();
    }

    private static boolean is020Call(CJRHomePageItem cJRHomePageItem, String str, boolean z10) {
        return cJRHomePageItem != null && "product".equals(str) && !z10 && isVerticalIdO2O(cJRHomePageItem);
    }

    private static boolean isMGVProduct(CJRHomePageItem cJRHomePageItem) {
        if (cJRHomePageItem == null || TextUtils.isEmpty(cJRHomePageItem.getURL())) {
            return false;
        }
        return Uri.parse(cJRHomePageItem.getURL()).getBooleanQueryParameter("isMGV", false);
    }

    public static boolean isPaytmMallDeeplink(String str) {
        if ("deals".equals(str) || "nearbuy".equals(str)) {
            return true;
        }
        return getInstance().getMallClasses().contains(str);
    }

    private static boolean isVerticalIdO2O(CJRHomePageItem cJRHomePageItem) {
        return CJRConstants.VERTICAL_ID_GIFT_CARDS.equals(cJRHomePageItem.getVerticalid());
    }

    public static void loadPage(Context context, String str, CJRHomePageItem cJRHomePageItem, String str2, int i10, ArrayList<? extends CJRItem> arrayList, boolean z10, String str3) {
        if (is020Call(cJRHomePageItem, str, JarvisHelper.isMallApp())) {
            loadPaytmPage(context, str, cJRHomePageItem, str2, i10, arrayList, z10, str3);
            return;
        }
        String strModifyUrlType = modifyUrlType(cJRHomePageItem, str);
        if (!isPaytmMallDeeplink(strModifyUrlType)) {
            loadPaytmPage(context, strModifyUrlType, cJRHomePageItem, str2, i10, arrayList, z10, str3);
            return;
        }
        ArrayList<String> productUrls = getProductUrls(arrayList, isMGVProduct(cJRHomePageItem));
        HashMap map = new HashMap();
        map.put("extra_home_data", cJRHomePageItem);
        map.put("calling activity", str2);
        map.put("extra_intent_item_position", Integer.valueOf(i10));
        map.put("launched_from_catalog", Boolean.valueOf(z10));
        map.put("extra_intent_item_list", productUrls);
        map.put("From", str3);
        loadPage(context, strModifyUrlType, map);
    }

    private static void loadPaytmPage(Context context, String str, CJRHomePageItem cJRHomePageItem, String str2, int i10, ArrayList<? extends CJRItem> arrayList, boolean z10, String str3) {
        JarvisHelper.loadPage(context, str, JsonSerializer.toJson(cJRHomePageItem, CJRHomePageItem.class), str2, i10, arrayList != null ? JsonSerializer.toJson(arrayList) : null, z10, str3);
    }

    private void makeDeeplinkMap() {
        this.mallClasses.addAll(ActivityNavigator.getInstance().getmActivityUrlsMap());
        if (JarvisHelper.isMallApp()) {
            return;
        }
        this.mallClasses.removeAll(ActivityNavigator.getInstance().getmMallUrlSet());
    }

    private static String modifyUrlType(CJRHomePageItem cJRHomePageItem, String str) {
        if (cJRHomePageItem != null && !TextUtils.isEmpty(cJRHomePageItem.getName())) {
            HashSet hashSet = new HashSet();
            hashSet.add("myprofile");
            hashSet.add("wishlist");
            hashSet.add("updates");
            hashSet.add("profile");
            if (hashSet.contains(cJRHomePageItem.getName())) {
                return cJRHomePageItem.getName();
            }
        }
        return str;
    }

    public static void removeAddressListAndSavedAddress(Activity activity) {
        CJRAddressProvider.removeAddressListAndSavedAddress(activity);
    }

    public static void startCartCheckoutProcess(Context context, Intent intent, CJRRechargePayment cJRRechargePayment, CJRParcelTrackingInfo cJRParcelTrackingInfo, String str, String str2, NativeCallback nativeCallback) {
        JarvisHelper.openCheckoutActivity(context, intent, JsonSerializer.toJson(cJRRechargePayment, CJRRechargePayment.class), JsonSerializer.toJson(cJRParcelTrackingInfo, CJRParcelTrackingInfo.class), str, str2, nativeCallback);
    }

    public <T> T convertToPojo(String str, Class<T> cls) {
        return (T) WeexSerializer.convertToPojo(str, (Class) cls);
    }

    public String getBuildConstant(String str) {
        try {
            return JarvisHelper.getBuildConstant(str);
        } catch (Exception e10) {
            e10.getMessage();
            return "";
        }
    }

    public String getURL(String str, String str2) {
        return MallKeyValueManager.getInstance().getString(str, str2);
    }

    public List<WishListProduct> getWishListProductsCache() {
        return NativeCacheUtils.getInstance().getWishListProducts();
    }

    public boolean isDebugBuild() {
        return Boolean.parseBoolean(getBuildConstant(CJRConstants.IS_DEBUG));
    }

    public void setGaJSON(Context context, Map<String, Object> map) {
        NativeCacheUtils.setGAData(context, map);
    }

    public <T> T convertToPojo(String str, Type type) {
        return (T) WeexSerializer.convertToPojo(str, type);
    }

    public static void loadPage(Context context, String str, HashMap<String, Serializable> map) {
        ActivityNavigator.getInstance().loadPage(context, str, map);
    }
}
