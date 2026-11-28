package net.one97.storefront.listeners;

import net.one97.storefront.modal.grid.CJRGridProduct;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public interface InfiniteGridRVAdapterListener {
    void fireGridProductImpression(CJRGridProduct cJRGridProduct, int i10);

    String getViewType();

    void onVariantClick(CJRGridProduct cJRGridProduct);

    boolean shouldShowProductPrice();

    boolean showAddToCart();
}
