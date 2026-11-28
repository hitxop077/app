package net.one97.storefront.listeners;

import java.util.HashMap;
import net.one97.storefront.modal.grid.CJRGridProduct;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface IGAHandlerListener extends IGAClickListener, IClientListener, IAdListener {
    void fireImpression(Item item, int i10);

    void fireImpression(View view, int i10);

    default void fireImpressionItemCreated(View view, int i10) {
    }

    default void fireClickForCustomWidget(View view, int i10) {
    }

    default void fireCustomClickImpression(Item item, HashMap<String, Object> map) {
    }

    default void fireCustomImpression(Item item, HashMap<String, Object> map) {
    }

    default void fireImpressionForCustomWidget(View view, int i10) {
    }

    default void fireImpressionItemCreated(Item item, int i10) {
    }

    default void fireInfiniteGridProductImpression(CJRGridProduct cJRGridProduct, int i10) {
    }
}
