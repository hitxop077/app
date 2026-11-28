package p594te;

import android.app.Activity;
import android.content.Context;
import java.util.ArrayList;
import java.util.HashMap;
import net.one97.paytm.nativesdk.app.PaytmSDKRequestClient;
import net.one97.paytm.nativesdk.emiSubvention.ISubventionProvider;
import net.one97.storefront.network.SFNetworkService;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public interface AAnYcst {
    void addToWishList(Context context, SFNetworkService.Callback callback, String str, String str2);

    String getBaseH5Url();

    PaytmSDKRequestClient getCheckoutListener();

    HashMap getH5Flags(Context context);

    HashMap getSessionDetails(Context context);

    ISubventionProvider getSubventionListenser();

    String getURL(String str, String str2);

    ArrayList getWishListProductsCache();

    boolean isProductAlreadyInWishList(Context context, String str);

    void loadMallH5Page(String str);

    void loadPage(Context context, String str, HashMap map);

    void onLogout(Context context);

    void openCart();

    boolean openH5OrderSummary(String str, boolean z10);

    boolean openOrderDetail(String str, String str2);

    void openProductPage(String str);

    void removeAddressListAndSavedAddress(Activity activity);

    void removeProductIdFromWishList(Context context, String str, SFNetworkService.Callback callback);

    void requestwishlist(Context context);

    String saveCartJson(Context context, String str);

    void setGaJSON(Context context, HashMap map);

    void updateCartCache(Context context, String str);
}
