package com.paytm.contactsSdk.api.util;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.storefront.modal.sfcommon.Item;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u001f\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010&\n\u0002\u0010\u001e\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0006\u0010\u000b\u001a\u00020\fJ\u0010\u0010\r\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003J \u0010\u000f\u001a\u001c\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00028\u0000\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00120\u00110\u0010J\u001b\u0010\u0013\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00122\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u0086\u0002J\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010J\u001b\u0010\u0015\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u0001¢\u0006\u0002\u0010\u0017J\u001b\u0010\u0018\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u0001¢\u0006\u0002\u0010\u0017J\u001b\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u0016\u001a\u00028\u0001¢\u0006\u0002\u0010\u001aJ\u0018\u0010\u0019\u001a\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00122\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003J#\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u001c\u001a\u00028\u00012\u0006\u0010\u001d\u001a\u00028\u0001¢\u0006\u0002\u0010\u001eJ\u0006\u0010\u001f\u001a\u00020 J\u0014\u0010!\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\u00120\u0012R\u0011\u0010\u0005\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0007R\"\u0010\b\u001a\u0016\u0012\u0004\u0012\u00028\u0000\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0001\u0018\u00010\n0\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/paytm/contactsSdk/api/util/MultiMap;", "K", "V", "", "()V", "isEmpty", "", "()Z", Item.CTA_URL_TYPE_MAP, "", "", "clear", "", "containsKey", "key", "entrySet", "", "", "", CJRConstants.KEY_ACTION_GET, "keySet", "put", "value", "(Ljava/lang/Object;Ljava/lang/Object;)V", "putIfAbsent", "remove", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "replace", "oldValue", "newValue", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z", "size", "", "values", "contacts-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class MultiMap<K, V> {
    private Map<K, Collection<V>> map = new HashMap();

    public final void clear() {
        this.map.clear();
    }

    public final boolean containsKey(Object key) {
        return this.map.containsKey(key);
    }

    public final Set<Map.Entry<K, Collection<V>>> entrySet() {
        return this.map.entrySet();
    }

    public final Collection<V> get(Object key) {
        return this.map.get(key);
    }

    public final boolean isEmpty() {
        return this.map.isEmpty();
    }

    public final Set<K> keySet() {
        return this.map.keySet();
    }

    public final void put(K key, V value) {
        if (this.map.get(key) == null) {
            this.map.put(key, new ArrayList());
        }
        Collection<V> collection = this.map.get(key);
        Intrinsics.checkNotNull(collection);
        collection.add(value);
    }

    public final void putIfAbsent(K key, V value) {
        if (this.map.get(key) == null) {
            this.map.put(key, new ArrayList());
        }
        Collection<V> collection = this.map.get(key);
        Intrinsics.checkNotNull(collection);
        if (collection.contains(value)) {
            return;
        }
        Collection<V> collection2 = this.map.get(key);
        Intrinsics.checkNotNull(collection2);
        collection2.add(value);
    }

    public final Collection<V> remove(Object key) {
        return (Collection) TypeIntrinsics.asMutableMap(this.map).remove(key);
    }

    public final boolean replace(K key, V oldValue, V newValue) {
        if (this.map.get(key) == null) {
            return false;
        }
        Collection<V> collection = this.map.get(key);
        Intrinsics.checkNotNull(collection);
        if (!collection.remove(oldValue)) {
            return false;
        }
        Collection<V> collection2 = this.map.get(key);
        Intrinsics.checkNotNull(collection2);
        return collection2.add(newValue);
    }

    public final int size() {
        int size = 0;
        for (Collection<V> collection : this.map.values()) {
            Intrinsics.checkNotNull(collection);
            size += collection.size();
        }
        return size;
    }

    public final Collection<Collection<V>> values() {
        return this.map.values();
    }

    public final boolean remove(K key, V value) {
        if (this.map.get(key) == null) {
            return false;
        }
        Collection<V> collection = this.map.get(key);
        Intrinsics.checkNotNull(collection);
        return collection.remove(value);
    }
}
