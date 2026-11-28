package net.one97.paytm.storefront;

import android.text.TextUtils;
import com.google.gson.Gson;
import java.net.URLEncoder;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.utils.O0DWnU;
import net.one97.storefront.common.CartUtils;
import net.one97.storefront.modal.cart.CJRCartResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class GMtmhHQ {
    public static void aXYSYCVY(String str) {
        CJRCartResponse cJRCartResponse;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        CartUtils.getInstance().setCartItem(str);
        try {
            cJRCartResponse = (CJRCartResponse) new Gson().fromJson(str, CJRCartResponse.class);
        } catch (Exception unused) {
            cJRCartResponse = null;
        }
        if (cJRCartResponse == null || cJRCartResponse.getCart() == null) {
            return;
        }
        O0DWnU.jAM6dcNA(CJRJarvisApplication.getAppContext(), String.valueOf(cJRCartResponse.getCart().getOrderTotal()));
    }

    public static void eLbhX59K(String str) {
        CJRCartResponse cJRCartResponse;
        if (str == null || (cJRCartResponse = (CJRCartResponse) W7Cnq5.eszJ2B0a(str, CJRCartResponse.class)) == null) {
            return;
        }
        CartUtils.getInstance().setCartItem(W7Cnq5.zDWsfFRp(cJRCartResponse.getCart()));
    }

    public static String eszJ2B0a(String str) {
        String str2;
        if (str != null && !str.contains("&site_id=")) {
            try {
                if (str.contains("?")) {
                    str2 = str + "&child_site_id=" + URLEncoder.encode("1", "UTF-8");
                } else {
                    str2 = str + "&child_site_id=".replace("&", "?") + URLEncoder.encode("1", "UTF-8");
                }
                return str2 + "&site_id=" + URLEncoder.encode("1", "UTF-8");
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
        return str;
    }
}
