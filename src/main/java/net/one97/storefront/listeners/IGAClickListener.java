package net.one97.storefront.listeners;

import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public interface IGAClickListener {
    default boolean IsClickEnable() {
        return false;
    }

    default void OnItemClick(Item item, int i10) {
        onItemClick(item, i10, false);
    }

    default boolean isClickEnable() {
        return false;
    }

    default void OnItemClick(Item item, int i10, boolean z10) {
        onItemClick(item, i10, z10);
    }

    default void onItemClick(Item item, int i10) {
        onItemClick(item, i10, false);
    }

    default void onItemClick(Item item, int i10, boolean z10) {
    }
}
