package net.one97.storefront.common;

import com.google.gson.Gson;
import com.paytm.eventflux.sdk.HicDZW;
import com.paytm.eventflux.sdk.JQAVH;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.eventflux.model.SFEventModel;
import net.one97.paytm.eventflux.model.SFEventType;
import net.one97.storefront.modal.cart.CJRCart;
import net.one97.storefront.modal.cart.CJRCartItem;
import net.one97.storefront.modal.cart.CJRCartResponse;
import net.one97.storefront.utils.LogUtils;
import net.one97.storefront.utils.SFConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class CartUtils implements JQAVH {
    private static volatile ConcurrentHashMap<Long, CJRCartItem> cartItemMap;
    private static CartUtils instance;
    private static CJRCart mCartCache;
    private final List<EventType> pubEventTypes = an89d.W7Cnq5.aXYSYCVY(EventType.STOREFRONT_EVENT);

    private CartUtils() {
    }

    public static CJRCart getCartCache() {
        return mCartCache;
    }

    public static CartUtils getInstance() {
        if (instance == null) {
            instance = new CartUtils();
        }
        return instance;
    }

    public static CJRCartItem getItem(long j10) {
        if (hasItemWithId(j10)) {
            return cartItemMap.get(Long.valueOf(j10));
        }
        return null;
    }

    public static String getItemId(long j10) {
        return (!hasItemWithId(j10) || cartItemMap.get(Long.valueOf(j10)) == null) ? SFMiYa.ORDER_SUMMARY_STATUS_NULL : cartItemMap.get(Long.valueOf(j10)).getItemId();
    }

    public static boolean hasCartDetails() {
        return cartItemMap != null;
    }

    public static boolean hasItemWithId(long j10) {
        return !isCartEmpty() && cartItemMap.containsKey(Long.valueOf(j10));
    }

    public static boolean isCartEmpty() {
        return cartItemMap == null || cartItemMap.isEmpty();
    }

    public static int itemCountInCart(long j10) {
        if (!hasItemWithId(j10) || cartItemMap.get(Long.valueOf(j10)) == null) {
            return 0;
        }
        return cartItemMap.get(Long.valueOf(j10)).getQuantity();
    }

    @Override // com.paytm.eventflux.sdk.JQAVH
    public String getPublisherName() {
        return SFConstants.SF_PREFIX + getClass().getSimpleName();
    }

    public void postEvent(HicDZW hicDZW, SFEventModel sFEventModel) {
        registerPublisher();
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.uTIfLNK0(this, hicDZW, sFEventModel);
        unRegisterPublisher();
    }

    public void registerPublisher() {
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.yxejkub(this, this.pubEventTypes);
    }

    public void setCartItem(String str) {
        if (str == null) {
            return;
        }
        try {
            CJRCart cart = ((CJRCartResponse) new Gson().fromJson(str, CJRCartResponse.class)).getCart();
            mCartCache = cart;
            if (cartItemMap == null) {
                synchronized (CartUtils.class) {
                    try {
                        if (cartItemMap == null) {
                            cartItemMap = new ConcurrentHashMap<>();
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            cartItemMap.clear();
            if (cart != null && cart.getCartItems() != null && !cart.getCartItems().isEmpty()) {
                for (CJRCartItem cJRCartItem : cart.getCartItems()) {
                    cartItemMap.put(Long.valueOf(cJRCartItem.getProductId()), cJRCartItem);
                }
                postEvent(EventType.STOREFRONT_EVENT, new SFEventModel(SFEventType.SF_ACTION_UPDATE_CLP.INSTANCE, "", "", "", "", ""));
            }
        } catch (Exception e10) {
            LogUtils.printStackTrace(e10);
        }
    }

    public void unRegisterPublisher() {
        com.paytm.eventflux.sdk.N1vNRFSd.eszJ2B0a.bsO5Vo(this);
    }
}
