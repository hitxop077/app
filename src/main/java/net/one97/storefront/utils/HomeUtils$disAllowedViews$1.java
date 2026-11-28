package net.one97.storefront.utils;

import java.util.HashSet;
import kotlin.Metadata;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003¨\u0006\u0004"}, d2 = {"net/one97/storefront/utils/HomeUtils$disAllowedViews$1", "Ljava/util/HashSet;", "", "Lkotlin/collections/HashSet;", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HomeUtils$disAllowedViews$1 extends HashSet<String> {
    public HomeUtils$disAllowedViews$1() {
        add(ViewHolderFactory.TYPE_ITEM_TABBED);
        add(ViewHolderFactory.LAYOUT_CAROUSEL_3);
    }

    @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof String) {
            return contains((String) obj);
        }
        return false;
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof String) {
            return remove((String) obj);
        }
        return false;
    }

    @Override // java.util.HashSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return getSize();
    }

    public /* bridge */ boolean contains(String str) {
        return super.contains((Object) str);
    }

    public /* bridge */ boolean remove(String str) {
        return super.remove((Object) str);
    }
}
