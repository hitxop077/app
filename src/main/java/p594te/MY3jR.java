package p594te;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.HashMap;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.deeplink.Gyx10a;
import net.one97.paytm.deeplink.QLaNltKD;
import net.one97.paytm.deeplink.UvR31Td;
import net.one97.paytm.dynamic.module.mall.JarvisHelper;
import net.one97.paytm.dynamic.module.mall.MallModuleProviderImpl;
import net.one97.paytm.nativesdk.app.PaytmSDKRequestClient;
import net.one97.paytm.nativesdk.emiSubvention.ISubventionProvider;
import net.one97.paytm.searchv2.ui.AJRSearchActivityV2;
import net.one97.storefront.network.SFNetworkService;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public abstract class MY3jR {
    public static HashMap aXYSYCVY = new HashMap();
    public static AAnYcst eszJ2B0a;

    /* JADX INFO: renamed from: te.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C2261MY3jR implements SFNetworkService.Callback {
        public final /* synthetic */ SFNetworkService.Callback eszJ2B0a;

        public C2261MY3jR(SFNetworkService.Callback callback) {
            this.eszJ2B0a = callback;
        }

        @Override // net.one97.storefront.network.SFNetworkService.Callback
        public void onError() {
            SFNetworkService.Callback callback = this.eszJ2B0a;
            if (callback != null) {
                callback.onError();
            }
        }

        @Override // net.one97.storefront.network.SFNetworkService.Callback
        public void onSuccess() {
            SFNetworkService.Callback callback = this.eszJ2B0a;
            if (callback != null) {
                callback.onSuccess();
            }
        }
    }

    public static void aXYSYCVY(Context context, Intent intent, boolean z10) {
        intent.setClassName(context, rJCQt16(context, intent.getStringExtra("target_activity_tag")));
        int intExtra = intent.getIntExtra("result_code_required", Integer.MIN_VALUE);
        if (z10 && intExtra != Integer.MIN_VALUE) {
            ((Activity) context).startActivityForResult(intent, intExtra);
        } else {
            intent.setFlags(268435456);
            context.startActivity(intent);
        }
    }

    public static void bsO5Vo(Context context, String str, HashMap map) {
        AAnYcst aAnYcstRjljd6i;
        if (context == null || TextUtils.isEmpty(str) || map == null || (aAnYcstRjljd6i = rjljd6i(context)) == null) {
            return;
        }
        aAnYcstRjljd6i.loadPage(context, str, map);
    }

    public static void c1pvtY() {
        AAnYcst aAnYcstRjljd6i = rjljd6i(CJRJarvisApplication.getAppContext());
        if (aAnYcstRjljd6i != null) {
            aAnYcstRjljd6i.openCart();
        }
    }

    public static void ceTXybVl(Activity activity, Intent intent) {
        if (activity == null) {
            return;
        }
        if (intent == null) {
            intent = new Intent();
        }
        aXYSYCVY(activity, intent, true);
    }

    public static HashMap dUI84(Context context) {
        AAnYcst aAnYcstRjljd6i = rjljd6i(context);
        return (aAnYcstRjljd6i == null || context == null) ? new HashMap() : aAnYcstRjljd6i.getH5Flags(context);
    }

    public static boolean eImdmIyv(String str, boolean z10) {
        AAnYcst aAnYcstRjljd6i = rjljd6i(CJRJarvisApplication.getAppContext());
        if (aAnYcstRjljd6i != null) {
            return aAnYcstRjljd6i.openH5OrderSummary(str, z10);
        }
        return false;
    }

    public static String eLbhX59K(CJRHomePageItem cJRHomePageItem) {
        if (cJRHomePageItem == null || TextUtils.isEmpty(cJRHomePageItem.getURL())) {
            return "";
        }
        return SFMiYa.DEEPLINK_APPEND_URL + cJRHomePageItem.getURL();
    }

    public static Bundle eTQUrp(Bundle bundle, HashMap map) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putSerializable("BUNDLE_MAP_TAG", map);
        return bundle;
    }

    public static void egsKh(AAnYcst aAnYcst) {
        eszJ2B0a = aAnYcst;
    }

    public static void eszJ2B0a(Context context, SFNetworkService.Callback callback, String str, String str2, String str3) {
        AAnYcst aAnYcstRjljd6i = rjljd6i(context);
        if (aAnYcstRjljd6i == null || context == null) {
            return;
        }
        aAnYcstRjljd6i.addToWishList(context, new C2261MY3jR(callback), str2, str3);
    }

    public static String fk0tr(Context context, String str) {
        AAnYcst aAnYcstRjljd6i = rjljd6i(context);
        return (aAnYcstRjljd6i == null || context == null) ? "" : aAnYcstRjljd6i.saveCartJson(context, str);
    }

    public static void gA0EO(Context context) {
        AAnYcst aAnYcstRjljd6i = rjljd6i(context);
        if (aAnYcstRjljd6i == null || context == null) {
            return;
        }
        aAnYcstRjljd6i.requestwishlist(context);
    }

    public static PaytmSDKRequestClient ivfTYNl() {
        AAnYcst aAnYcstRjljd6i = rjljd6i(CJRJarvisApplication.getAppContext());
        if (aAnYcstRjljd6i != null) {
            return aAnYcstRjljd6i.getCheckoutListener();
        }
        return null;
    }

    public static String jAM6dcNA(String str, String str2) {
        String url;
        AAnYcst aAnYcstRjljd6i = rjljd6i(CJRJarvisApplication.getAppContext());
        return (aAnYcstRjljd6i == null || (url = aAnYcstRjljd6i.getURL(str, str2)) == null) ? "" : url;
    }

    public static void jdF33N(Context context, String str, SFNetworkService.Callback callback) {
        AAnYcst aAnYcstRjljd6i = rjljd6i(context);
        if (aAnYcstRjljd6i == null || context == null || callback == null) {
            return;
        }
        aAnYcstRjljd6i.removeProductIdFromWishList(context, str, callback);
    }

    public static void mK94T(String str) {
        AAnYcst aAnYcstRjljd6i = rjljd6i(CJRJarvisApplication.getAppContext());
        if (aAnYcstRjljd6i != null) {
            aAnYcstRjljd6i.openProductPage(str);
        }
    }

    public static ISubventionProvider mTWLV() {
        AAnYcst aAnYcstRjljd6i = rjljd6i(CJRJarvisApplication.getAppContext());
        if (aAnYcstRjljd6i != null) {
            return aAnYcstRjljd6i.getSubventionListenser();
        }
        return null;
    }

    public static boolean n84TFkA9(Context context, String str) {
        AAnYcst aAnYcstRjljd6i = rjljd6i(context);
        if (aAnYcstRjljd6i == null || context == null) {
            return false;
        }
        return aAnYcstRjljd6i.isProductAlreadyInWishList(context, str);
    }

    public static Bundle nyeBEo(HashMap map) {
        return eTQUrp(new Bundle(), map);
    }

    public static Class oZ7qYn() {
        return null;
    }

    public static String osx7Pl0E(CJRHomePageItem cJRHomePageItem, String str) {
        if (cJRHomePageItem != null && !TextUtils.isEmpty(cJRHomePageItem.getDeeplink())) {
            return cJRHomePageItem.getDeeplink();
        }
        return "paytmmp://" + str + eLbhX59K(cJRHomePageItem);
    }

    public static boolean oyaOvpOs(String str) {
        return UvR31Td.eszJ2B0a.oyaOvpOs(str);
    }

    public static void q1ORKN(String str, String str2) {
        AAnYcst aAnYcstRjljd6i = rjljd6i(CJRJarvisApplication.getAppContext());
        if (aAnYcstRjljd6i != null) {
            aAnYcstRjljd6i.openOrderDetail(str, str2);
        }
    }

    public static AAnYcst qLLw0g() {
        try {
            return (AAnYcst) MallModuleProviderImpl.class.getConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String rJCQt16(Context context, String str) {
        return "net.one97.paytm.dynamic.module.mall.MallInitActivity";
    }

    public static AAnYcst rjljd6i(Context context) {
        return zPJpxWz(context, false, new Intent());
    }

    public static ArrayList rtsRj() {
        AAnYcst aAnYcstRjljd6i = rjljd6i(CJRJarvisApplication.getAppContext());
        return aAnYcstRjljd6i != null ? aAnYcstRjljd6i.getWishListProductsCache() : new ArrayList();
    }

    public static void sMxPLer(Activity activity) {
        Gyx10a.eszJ2B0a.rjljd6i(CJRJarvisApplication.getAppContext(), UvR31Td.eszJ2B0a.eLbhX59K(QLaNltKD.ON_LOG_OUT), null);
    }

    public static String uTIfLNK0() {
        return rjljd6i(CJRJarvisApplication.getAppContext()) != null ? new Gson().toJson(JarvisHelper.getRecentlyViewedItems()) : "";
    }

    public static Class uYRSwDm() {
        return AJRSearchActivityV2.class;
    }

    public static void wtGiK9b(Activity activity) {
        Gyx10a.eszJ2B0a.rjljd6i(activity, UvR31Td.eszJ2B0a.eLbhX59K(QLaNltKD.REMOVE_ADDRESS_LIST_AND_SAVED_ADDRESS), null);
    }

    public static HashMap yxejkub(Context context) {
        AAnYcst aAnYcstRjljd6i = rjljd6i(context);
        return (aAnYcstRjljd6i == null || context == null) ? new HashMap() : aAnYcstRjljd6i.getSessionDetails(context);
    }

    public static void z3luKc(Context context, HashMap map) {
        AAnYcst aAnYcstRjljd6i;
        if (context == null || map == null || (aAnYcstRjljd6i = rjljd6i(context)) == null) {
            return;
        }
        aAnYcstRjljd6i.setGaJSON(context, map);
    }

    public static String zDWsfFRp() {
        AAnYcst aAnYcstRjljd6i = rjljd6i(CJRJarvisApplication.getAppContext());
        return aAnYcstRjljd6i != null ? aAnYcstRjljd6i.getBaseH5Url() : "";
    }

    public static AAnYcst zPJpxWz(Context context, boolean z10, Intent intent) {
        if (eszJ2B0a == null) {
            egsKh(qLLw0g());
            if (z10) {
                aXYSYCVY(context, intent, false);
            }
        }
        return eszJ2B0a;
    }
}
