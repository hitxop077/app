package com.google.common.collect;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class MNBnd extends XaeRKn implements Map {
    @Override // java.util.Map
    public void clear() {
        delegate().clear();
    }

    public boolean containsKey(Object obj) {
        return delegate().containsKey(obj);
    }

    public boolean containsValue(Object obj) {
        return delegate().containsValue(obj);
    }

    @Override // com.google.common.collect.XaeRKn
    public abstract Map delegate();

    public Set<Map.Entry<Object, Object>> entrySet() {
        return delegate().entrySet();
    }

    public boolean equals(Object obj) {
        return obj == this || delegate().equals(obj);
    }

    public Object get(Object obj) {
        return delegate().get(obj);
    }

    public int hashCode() {
        return delegate().hashCode();
    }

    public boolean isEmpty() {
        return delegate().isEmpty();
    }

    public Set<Object> keySet() {
        return delegate().keySet();
    }

    @Override // java.util.Map
    public Object put(Object obj, Object obj2) {
        return delegate().put(obj, obj2);
    }

    @Override // java.util.Map
    public void putAll(Map<Object, Object> map) {
        delegate().putAll(map);
    }

    @Override // java.util.Map
    public Object remove(Object obj) {
        return delegate().remove(obj);
    }

    public int size() {
        return delegate().size();
    }

    public void standardClear() {
        DfHk7.eLbhX59K(entrySet().iterator());
    }

    public boolean standardContainsKey(Object obj) {
        return IWF8xU2q.aXYSYCVY(this, obj);
    }

    public boolean standardContainsValue(Object obj) {
        return IWF8xU2q.eLbhX59K(this, obj);
    }

    public boolean standardEquals(Object obj) {
        return IWF8xU2q.zDWsfFRp(this, obj);
    }

    public int standardHashCode() {
        return NrgHOGN.zDWsfFRp(entrySet());
    }

    public boolean standardIsEmpty() {
        return !entrySet().iterator().hasNext();
    }

    public void standardPutAll(Map<Object, Object> map) {
        IWF8xU2q.uTIfLNK0(this, map);
    }

    public Object standardRemove(Object obj) {
        Iterator<Map.Entry<Object, Object>> it2 = entrySet().iterator();
        while (it2.hasNext()) {
            Map.Entry<Object, Object> next = it2.next();
            if (com.google.common.base.VVpVRy.eszJ2B0a(next.getKey(), obj)) {
                Object value = next.getValue();
                it2.remove();
                return value;
            }
        }
        return null;
    }

    public String standardToString() {
        return IWF8xU2q.rJCQt16(this);
    }

    public Collection<Object> values() {
        return delegate().values();
    }
}
