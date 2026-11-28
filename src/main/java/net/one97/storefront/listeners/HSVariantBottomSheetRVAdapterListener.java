package net.one97.storefront.listeners;

import java.util.ArrayList;
import net.one97.storefront.modal.grid.CJRGridProduct;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public interface HSVariantBottomSheetRVAdapterListener {
    ArrayList<CJRGridProduct> getProducts();

    String getVariantLabel();

    void onProductClick(int i10);
}
