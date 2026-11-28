package net.one97.paytm.dynamic.module.mall.communicator.util;

import android.content.Context;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import net.one97.paytm.dynamic.module.mall.JarvisHelper;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class CJRServerUtility {
    private CJRServerUtility() {
    }

    public static int getCartCount() {
        return MallSecuredPrefUtil.getLaunchPrefInstance(JarvisHelper.getApplicationContext()).rJCQt16("cart_item_qty", 0, false);
    }

    public static String getCartID() {
        return MallSecuredPrefUtil.getLaunchPrefInstance(JarvisHelper.getApplicationContext()).bsO5Vo("cart_id", "", false);
    }

    public static Map<String, String> getHeader() {
        Context applicationContext = JarvisHelper.getApplicationContext();
        HashMap map = new HashMap();
        map.put("Content-Type", "application/json");
        map.put("Accept", "application/json");
        map.put("client_id", CJRAppUtility.getClientId());
        map.put("client_secret", CJRAppUtility.getClientSecret());
        map.put("session_token", getSSOToken(applicationContext));
        map.put("Authorization", CJRAppUtility.getAuthorizationValue());
        if (getCartID() != null) {
            map.put("cart_id", getCartID());
        }
        return map;
    }

    public static String getMobile(Context context) {
        return MallSecuredPrefUtil.getPref(context.getApplicationContext()).bsO5Vo("mobile", "", true);
    }

    public static String getSSOToken(Context context) {
        return MallSecuredPrefUtil.getPref(context.getApplicationContext()).bsO5Vo("sso_token=", "", true);
    }

    public static String getWalletSSOToken(Context context) {
        String strBsO5Vo = MallSecuredPrefUtil.getLaunchPrefInstance(context).bsO5Vo("wallet_sso_token=", "", false);
        if ("".equals(strBsO5Vo)) {
            return null;
        }
        return strBsO5Vo;
    }

    public static boolean isUserSignedIn(Context context) {
        return !TextUtils.isEmpty(getSSOToken(context));
    }

    public static void setCartCount(int i10) {
        MallSecuredPrefUtil.getLaunchPrefInstance(JarvisHelper.getApplicationContext()).eTQUrp("cart_item_qty", i10, false);
    }

    public static void setCartId(String str) {
        MallSecuredPrefUtil.getLaunchPrefInstance(JarvisHelper.getApplicationContext()).wtGiK9b("cart_id", str, false);
    }

    public static void setTotalPrice(String str) {
        MallSecuredPrefUtil.getPref(JarvisHelper.getApplicationContext()).wtGiK9b("order_total", str, true);
    }
}
