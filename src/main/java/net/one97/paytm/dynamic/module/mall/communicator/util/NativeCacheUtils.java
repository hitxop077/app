package net.one97.paytm.dynamic.module.mall.communicator.util;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.Map;
import net.one97.paytm.common.entity.shopping.CJRAddress;
import net.one97.paytm.common.entity.shopping.CJRLocation;
import net.one97.paytm.common.entity.shopping.CJRSearchLayout;
import net.one97.paytm.common.entity.shopping.WishList;
import net.one97.paytm.common.entity.shopping.WishListProduct;
import net.one97.paytm.dynamic.module.mall.JarvisHelper;
import net.one97.paytm.dynamic.module.mall.communicator.entity.CJRCart;
import net.one97.paytm.dynamic.module.mall.communicator.entity.CJRShoppingCart;
import net.one97.paytm.dynamic.module.mall.communicator.h5.H5FireGAEventPlugin;
import net.one97.storefront.utils.LogUtils;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class NativeCacheUtils {
    public static final String KEY_ADDRESS = "address";
    public static final String KEY_CART_RESPONSE = "cartResponse";
    public static final String KEY_RECENT_PRODUCTS = "recentProducts";
    public static final String KEY_RECENT_SEARCH_STRING = "recentSearchString";
    public static final String KEY_WISHLIST_RESPONSE = "wishlistResponse";
    private static NativeCacheUtils mInstance;
    private CJRShoppingCart mCachedCart;
    private WishList mCachedWishList;
    private CommonStorageUtil mStorageUtilInstance = CommonStorageUtil.getInstance();
    private ArrayList<CJRSearchLayout> mTopSearches;

    private NativeCacheUtils() {
    }

    public static NativeCacheUtils getInstance() {
        if (mInstance == null) {
            mInstance = new NativeCacheUtils();
        }
        return mInstance;
    }

    private String getKeyFromCache(String str) {
        return this.mStorageUtilInstance.getKeyFromCache(str);
    }

    private void removeFromCache(Context context, String str) {
        this.mStorageUtilInstance.removeFromCache(context, str);
    }

    private void saveKeyInCache(Context context, String str, String str2) {
        this.mStorageUtilInstance.saveKeyInCache(context, str2, str);
    }

    public static void setGAData(Context context, Map<String, Object> map) {
        try {
            CommonStorageUtil.getInstance().saveKeyInCache(context, H5FireGAEventPlugin.KEY_GA_DATA, new Gson().toJson(map));
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    private static void setLatLong(CJRAddress cJRAddress) {
        if (cJRAddress != null) {
            try {
                CJRLocation cJRLocation = new CJRLocation();
                double latitude = cJRAddress.getLocation().getLatitude();
                double longitude = cJRAddress.getLocation().getLongitude();
                if (latitude == Double.MIN_VALUE || longitude == Double.MIN_VALUE) {
                    return;
                }
                cJRLocation.setLongitude(longitude);
                cJRLocation.setLatitude(latitude);
                cJRAddress.setLocation(cJRLocation);
            } catch (Exception e10) {
                e10.getMessage();
            }
        }
    }

    private void updateCachedCart(Context context, String str) {
        this.mCachedCart = (CJRShoppingCart) WeexSerializer.convertToPojo(str, CJRShoppingCart.class);
        JarvisHelper.setShoppingCart(str);
        CJRShoppingCart cJRShoppingCart = this.mCachedCart;
        CJRCart cart = cJRShoppingCart == null ? null : cJRShoppingCart.getCart();
        if (cart != null) {
            CJRServerUtility.setCartId(cart.getmCartId());
            if (cart.getCartItems() != null) {
                CJRServerUtility.setCartCount(cart.getCartItems().size());
            }
        }
    }

    private void updateCachedWishList(Context context, String str) {
        this.mCachedWishList = (WishList) WeexSerializer.convertToPojo(str, WishList.class);
    }

    public String getRecentlyViewedJson() {
        return getKeyFromCache(KEY_RECENT_PRODUCTS);
    }

    public CJRShoppingCart getShoppingCart() {
        return this.mCachedCart;
    }

    public ArrayList<CJRSearchLayout> getTopSearches() {
        try {
            this.mTopSearches = (ArrayList) new Gson().fromJson(getKeyFromCache(KEY_RECENT_SEARCH_STRING), new TypeToken<ArrayList<CJRSearchLayout>>() { // from class: net.one97.paytm.dynamic.module.mall.communicator.util.NativeCacheUtils.1
            }.getType());
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
        return this.mTopSearches;
    }

    public ArrayList<WishListProduct> getWishListProducts() {
        WishList wishList = this.mCachedWishList;
        if (wishList == null) {
            return null;
        }
        return wishList.getmProduct();
    }

    public void onLoggedOut(Context context) {
        removeCartResponse(context);
        removeWishListResponse(context);
    }

    public void removeCartResponse(Context context) {
        removeFromCache(context, "cartResponse");
    }

    public void removeWishListResponse(Context context) {
        removeFromCache(context, KEY_WISHLIST_RESPONSE);
    }

    public void saveCartJson(Context context, String str) {
        if (str != null) {
            saveKeyInCache(context, str, "cartResponse");
            updateCachedCart(context, str);
        }
    }

    public void saveRecentlyViewedJson(Context context, String str) {
        saveKeyInCache(context, str, KEY_RECENT_PRODUCTS);
    }

    public void saveUserAddress(Context context, String str) {
        try {
            saveKeyInCache(context, str, "address");
            CJRAddressProvider.setSavedAddress(context, (CJRAddress) WeexSerializer.convertToPojo(str, CJRAddress.class));
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    public void saveWishListJson(Context context, String str) {
        if (str != null) {
            saveKeyInCache(context, str, KEY_WISHLIST_RESPONSE);
            updateCachedWishList(context, str);
        }
    }

    public void savedAddress(Context context, String str) {
        CJRShoppingCart cJRShoppingCart;
        if (TextUtils.isEmpty(str) || (cJRShoppingCart = (CJRShoppingCart) WeexSerializer.convertToPojo(str, CJRShoppingCart.class)) == null || cJRShoppingCart.getCart() == null || cJRShoppingCart.getCart().getAddress() == null) {
            return;
        }
        CJRAddress address = cJRShoppingCart.getCart().getAddress();
        if (address != null) {
            address.setPin(!TextUtils.isEmpty(address.getPin()) ? address.getPin() : "");
        }
        setLatLong(address);
        CJRAddressProvider.setSavedAddress(context, address);
    }
}
