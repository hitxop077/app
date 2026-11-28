package net.one97.storefront.utils;

import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.one97.storefront.common.CartUtils;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.common.StringUtils;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.modal.cart.CJRCart;
import net.one97.storefront.modal.cart.CJRCartItem;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.wishlist.WishListProduct;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class SFWidgetUtils {
    private SFWidgetUtils() {
    }

    public static List<Item> getCartItems() {
        SFArtifact sFArtifact = SFArtifact.getInstance();
        ISFCommunicationListener communicationListener = sFArtifact.getCommunicationListener();
        if (communicationListener == null || StringUtils.isEmpty(communicationListener.getSSOToken(sFArtifact.getContext()))) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        CJRCart cartCache = CartUtils.getCartCache();
        if (cartCache == null || cartCache.getCartItems() == null || cartCache.getCartItems().isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        Iterator<CJRCartItem> it2 = cartCache.getCartItems().iterator();
        while (it2.hasNext()) {
            arrayList.add(getCartViewItem(it2.next()));
        }
        return arrayList;
    }

    private static Item getCartViewItem(CJRCartItem cJRCartItem) {
        Item item = new Item();
        item.setmImageUrl(cJRCartItem.getImageUrl());
        Long parentID = cJRCartItem.getParentID();
        if (parentID == null) {
            parentID = Long.valueOf(cJRCartItem.getProductId());
        }
        item.setmId(String.valueOf(parentID));
        item.setmUrl(cJRCartItem.getUrl());
        item.setmName(cJRCartItem.getTitle());
        item.setUrlType("product");
        return item;
    }

    public static Intent getTargetIntent(String str) {
        Intent intent = new Intent();
        intent.putExtra("url", str);
        intent.putExtra("From", "");
        intent.putExtra(p497q7.SFMiYa.MAINTENANCE, false);
        intent.putExtra(p497q7.SFMiYa.MAINTAINANCE_ERROR_503, false);
        intent.putExtra("Close", false);
        intent.putExtra("alert_title", "");
        intent.putExtra("alert_message", "");
        return intent;
    }

    public static List<Item> getWishListItems() {
        SFArtifact sFArtifact = SFArtifact.getInstance();
        ISFCommunicationListener communicationListener = sFArtifact.getCommunicationListener();
        if (communicationListener == null || StringUtils.isEmpty(communicationListener.getSSOToken(sFArtifact.getContext()))) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList();
        List<WishListProduct> wishListProductsCache = SFArtifact.getInstance().getCommunicationListener().getWishListProductsCache();
        if (wishListProductsCache == null || wishListProductsCache.isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        for (WishListProduct wishListProduct : wishListProductsCache) {
            if (wishListProduct.isInStock) {
                arrayList.add(getWishListViewItem(wishListProduct));
            }
        }
        return arrayList;
    }

    private static Item getWishListViewItem(WishListProduct wishListProduct) {
        Item item = new Item();
        String parentID = wishListProduct.getParentID();
        if (parentID == null) {
            parentID = wishListProduct.getProductId();
        }
        item.setmId(parentID);
        item.setmImageUrl(wishListProduct.getImageUrl());
        item.setmUrl(wishListProduct.getUrl());
        item.setmName(wishListProduct.getName());
        item.setUrlType("product");
        item.setInStock(wishListProduct.isInStock());
        return item;
    }

    public static List<Item> getCartItems(CJRCart cJRCart) {
        ArrayList arrayList = new ArrayList();
        if (cJRCart != null && cJRCart.getCartItems() != null) {
            Iterator<CJRCartItem> it2 = cJRCart.getCartItems().iterator();
            while (it2.hasNext()) {
                arrayList.add(getCartViewItem(it2.next()));
            }
        }
        return arrayList;
    }

    public static List<Item> getWishListItems(List<WishListProduct> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<WishListProduct> it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(getWishListViewItem(it2.next()));
        }
        return arrayList;
    }
}
