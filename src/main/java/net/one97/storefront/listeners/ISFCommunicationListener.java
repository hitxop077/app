package net.one97.storefront.listeners;

import C6.AAnYcst;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import net.one97.storefront.client.GlobalCustomWidgetHandler;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.wishlist.WishList;
import net.one97.storefront.modal.wishlist.WishListProduct;
import net.one97.storefront.network.SFNetworkService;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.view.viewmodel.HomeResponse;
import p497q7.Lx1jI;
import p497q7.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface ISFCommunicationListener extends ICartChangeListener, IVerticalDataListener {
    void addEventToQueue(Context context, List<TreeMap<String, String>> list, String str);

    void addToWishList(Context context, SFNetworkService.Callback<WishList> callback, String str, String str2, String str3);

    String appendDefaultParams(Context context, String str);

    ArrayList<Item> getActiveOrderCache();

    String getAppName();

    String getAppVersion();

    default String getAuthorizationValue(Context context) {
        return Lx1jI.m7KrVcu();
    }

    Context getBaseContext(Context context);

    String getBuildType();

    HomeResponse getBundleResponse(Context context);

    String getCartId();

    String getChannel();

    String getChildSiteId();

    String getClient();

    default String getClientRequestID() {
        String strBsO5Vo = AAnYcst.mTWLV(SFArtifact.getInstance().getContext().getApplicationContext(), CJRCommonNetworkCall.VerticalId.HOME, U080F.LAUNCH).bsO5Vo(SFConstants.ADSSDKREQUESTID, "", false);
        if (strBsO5Vo.equals("")) {
            return null;
        }
        return strBsO5Vo;
    }

    boolean getDarkModeValue(Context context);

    String getDefaultParams(Context context, String str);

    String getGAId(Context context);

    boolean getGTMBoolean(String str, boolean z10);

    int getGTMInt(String str, int i10);

    long getGTMLong(String str, long j10);

    String getGTMUrl(String str);

    default HashMap<String, GlobalCustomWidgetHandler> getGlobalCustomWidgetRegistryMap() {
        return new HashMap<>();
    }

    default Fragment getH5Fragment(Context context, Item item) {
        return null;
    }

    default String getHostScheme() {
        return "paytmmp://";
    }

    int getLangId(Context context);

    String getMoreUrl(Context context);

    int getOSVersion();

    default long getPaytmTrueTime() {
        return System.currentTimeMillis();
    }

    ArrayList<Item> getRecentlyViewedItems();

    String getSSOToken(Context context);

    Class<? extends Activity> getSearchActivity();

    String getSiteId();

    IFragmentProvider getSliderFragmentProvider(String str);

    boolean getToggleValue(Context context, String str);

    String getURL(String str, String str2);

    String getUserId(Context context);

    Object getUserTier(Context context);

    List<WishListProduct> getWishListProductsCache();

    void handleDeepLink(Activity activity, Item item);

    void handleDeepLinkopenpop(Activity activity, Item item, Item item2, Map<String, Object> map);

    void handleDeeplinkUrl(Context context, Item item);

    default boolean isDarkThemeEnabled(Context context) {
        return false;
    }

    boolean isDebug();

    boolean isKibanaResponseNeeded();

    default boolean isLoggingEnabled() {
        return false;
    }

    default boolean isMethodRegisteredForItemFormatting(String str) {
        return true;
    }

    default boolean isMethodRegisteredForViewFormatting(String str) {
        return false;
    }

    boolean isNotificationUnread();

    boolean isProductAlreadyInWishList(Context context, String str);

    boolean isSFToggleWidgetSupported();

    void logErrorResponse(int i10, HashMap<String, String> map);

    void openLoginScreen(Context context);

    void openTargetScreen(Activity activity, String str, Intent intent);

    String postRequestBodyForV2();

    void removeFromWishList(Context context, SFNetworkService.Callback<WishList> callback, String str);

    void sendCustomEventWithMap(String str, HashMap<String, Object> map, Context context);

    void sendCustomGTMEvents(Context context, String str, String str2, String str3, String str4, String str5, String str6);

    void sendCustomGTMEventsWithExpData(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9);

    void sendErrorAnalyticsLogs(String str, boolean z10);

    void sendOpenScreenWithDeviceInfo(String str, String str2, Context context);

    void sendPromotionClickForSmartIconClick(Context context, Item item, String str, String str2, String str3, String str4);

    void setActiveOrderCache(ArrayList<Item> arrayList);

    void setCartId(Context context, String str);

    void setToggleValue(Context context, String str, boolean z10);

    default void logPayloadOnKibana(String str, String str2) {
    }

    default void sendCustomEventWithMapWithPriority(Context context, String str, HashMap<String, Object> map, int i10, boolean z10) {
    }
}
