package net.one97.paytm.dynamic.module.mall;

import Ac.N1vNRFSd;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import net.one97.paytm.common.entity.shopping.WishListProduct;
import net.one97.paytm.dynamic.module.mall.communicator.h5.H5SDKLaucher;
import net.one97.paytm.dynamic.module.mall.communicator.module.WXOAuthModule;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRAddressProvider;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRNetworkUtils;
import net.one97.paytm.dynamic.module.mall.communicator.util.MallController;
import net.one97.paytm.dynamic.module.mall.communicator.util.NativeCacheUtils;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.app.PaytmSDKRequestClient;
import net.one97.paytm.nativesdk.emiSubvention.ISubventionProvider;
import net.one97.paytm.storefront.GMtmhHQ;
import net.one97.paytm.utils.BgOcqi;
import net.one97.storefront.modal.wishlist.WishList;
import net.one97.storefront.network.SFNetworkService;
import p594te.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class MallModuleProviderImpl implements AAnYcst {
    public MallModuleProviderImpl() {
        getMallControllerInstance();
    }

    public static MallController getMallControllerInstance() {
        return JarvisHelper.getInstance().getMallControllerInstance();
    }

    @Override // p594te.AAnYcst
    public String getBaseH5Url() {
        return H5SDKLaucher.getBaseH5Url();
    }

    public int getCartCount(Context context) {
        return MallController.getCartCount(context);
    }

    @Override // p594te.AAnYcst
    public PaytmSDKRequestClient getCheckoutListener() {
        return JarvisHelper.getInstance().getCheckoutListener();
    }

    @Override // p594te.AAnYcst
    public HashMap<String, Object> getH5Flags(Context context) {
        return WXOAuthModule.getH5Flags();
    }

    public HashMap<String, String> getLocationData(Context context) {
        if (context == null) {
            return null;
        }
        HashMap<String, String> map = new HashMap<>();
        String pincode = CJRAddressProvider.getPincode(context);
        if (!TextUtils.isEmpty(pincode)) {
            map.put("pincode", pincode);
        }
        String latitude = CJRAddressProvider.getLatitude(context);
        if (!TextUtils.isEmpty(latitude)) {
            map.put(SDKConstants.LATITUDE, latitude);
        }
        String longitude = CJRAddressProvider.getLongitude(context);
        if (!TextUtils.isEmpty(longitude)) {
            map.put("long", longitude);
        }
        return map;
    }

    public String getPincode(Context context) {
        return MallController.getPincode(context);
    }

    @Override // p594te.AAnYcst
    public HashMap<String, Object> getSessionDetails(Context context) {
        return WXOAuthModule.getSessionDetails();
    }

    @Override // p594te.AAnYcst
    public ISubventionProvider getSubventionListenser() {
        return JarvisHelper.getInstance().getSubventionProvider();
    }

    @Override // p594te.AAnYcst
    public String getURL(String str, String str2) {
        return getMallControllerInstance().getURL(str, str2);
    }

    @Override // p594te.AAnYcst
    public ArrayList<WishListProduct> getWishListProductsCache() {
        return (ArrayList) new Gson().fromJson(new Gson().toJson(getMallControllerInstance().getWishListProductsCache()), new TypeToken<List<WishListProduct>>() { // from class: net.one97.paytm.dynamic.module.mall.MallModuleProviderImpl.1
        }.getType());
    }

    public void handlePlayServicesError(Activity activity) {
        N1vNRFSd.eszJ2B0a.aXYSYCVY(activity);
    }

    @Override // p594te.AAnYcst
    public boolean isProductAlreadyInWishList(Context context, String str) {
        return false;
    }

    @Override // p594te.AAnYcst
    public void loadMallH5Page(String str) {
        H5SDKLaucher.launchH5Page(CJRNetworkUtils.applyRulesToUrl(str));
    }

    @Override // p594te.AAnYcst
    public void loadPage(Context context, String str, HashMap<String, Serializable> map) {
        getMallControllerInstance();
        MallController.loadPage(context, str, map);
    }

    @Override // p594te.AAnYcst
    public void onLogout(Context context) {
        BgOcqi.aXYSYCVY(context);
        NativeCacheUtils.getInstance().onLoggedOut(context);
    }

    @Override // p594te.AAnYcst
    public void openCart() {
        H5SDKLaucher.openCart();
    }

    @Override // p594te.AAnYcst
    public boolean openH5OrderSummary(String str, boolean z10) {
        return H5SDKLaucher.openH5OrderSummary(str, z10);
    }

    @Override // p594te.AAnYcst
    public boolean openOrderDetail(String str, String str2) {
        return H5SDKLaucher.openOrderDetail(str, str2);
    }

    @Override // p594te.AAnYcst
    public void openProductPage(String str) {
        H5SDKLaucher.openH5Page(str, "product");
    }

    @Override // p594te.AAnYcst
    public void removeAddressListAndSavedAddress(Activity activity) {
        MallController.removeAddressListAndSavedAddress(activity);
    }

    @Override // p594te.AAnYcst
    public String saveCartJson(Context context, String str) {
        NativeCacheUtils nativeCacheUtils = NativeCacheUtils.getInstance();
        nativeCacheUtils.saveCartJson(context, str);
        return new Gson().toJson(nativeCacheUtils.getShoppingCart() != null ? nativeCacheUtils.getShoppingCart().getCart() : null);
    }

    @Override // p594te.AAnYcst
    public void setGaJSON(Context context, HashMap<String, Object> map) {
        MallController.getInstance().setGaJSON(context, map);
    }

    public void setWishList(Context context) {
        p594te.MY3jR.gA0EO(context);
    }

    @Override // p594te.AAnYcst
    public void updateCartCache(Context context, String str) {
        GMtmhHQ.eLbhX59K(str);
        try {
            NativeCacheUtils.getInstance().saveCartJson(context, str);
        } catch (Exception unused) {
        }
    }

    public void initMall(Application application) {
    }

    @Override // p594te.AAnYcst
    public void requestwishlist(Context context) {
    }

    public void getDefaultAddressFromAPI(Context context, String str) {
    }

    public void setSavedAddress(Context context, String str) {
    }

    public void setSavedAddressListResponse(Context context, String str) {
    }

    @Override // p594te.AAnYcst
    public void removeProductIdFromWishList(Context context, String str, SFNetworkService.Callback<WishList> callback) {
    }

    @Override // p594te.AAnYcst
    public void addToWishList(Context context, SFNetworkService.Callback<net.one97.paytm.common.entity.shopping.WishList> callback, String str, String str2) {
    }
}
